package com.finrapt.service;

import java.io.File;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.finrapt.bindings.CoInfo;
import com.finrapt.bindings.EligInfo;
import com.finrapt.entity.AppEntity;
import com.finrapt.entity.CoEntity;
import com.finrapt.entity.EligDtlsEntity;
import com.finrapt.repo.AppRepo;
import com.finrapt.repo.CoRepo;
import com.finrapt.repo.EligDtlsRepo;
import com.finrapt.utils.EmailUtils;
import com.finrapt.utils.PdfUtils;
import com.finrapt.utils.S3Utils;

@Service
public class CoServiceImpl implements CoService {

	@Autowired
	private CoRepo coRepo;

	@Autowired
	private EligDtlsRepo eligDtlsRepo;

	@Autowired
	private PdfUtils pdfUtils;

	@Autowired
	private S3Utils s3Utils;

	@Autowired
	private EmailUtils emailUtils;

	@Autowired
	private AppRepo appRepo;

	@Override
	public List<CoInfo> getNotices(Integer caseNum, String status) {

		List<CoInfo> records = new ArrayList<>();

		/*AppEntity app = new AppEntity();
		app.setCaseNum(caseNum);

		CoEntity entity = new CoEntity();
		entity.setApp(app);
		entity.setNoticeStatus(status);

		Example<CoEntity> of = Example.of(entity);
		List<CoEntity> entities = coRepo.findAll(of);*/
		
		List<CoEntity> entities = coRepo.fetchByCaseNum(caseNum);

		for (CoEntity co : entities) {

			CoInfo info = new CoInfo();
			BeanUtils.copyProperties(co, info);
			records.add(info);
		}

		return records;
	}

	@Override
	public boolean printNotice(Integer noticeId) {

		CoEntity coEntity = coRepo.findById(noticeId).get();
		Integer caseNum = coEntity.getApp().getCaseNum();

		AppEntity appEntity = appRepo.findById(caseNum).get();

	/*	AppEntity app = new AppEntity();
		app.setCaseNum(caseNum);

		EligDtlsEntity edEntity = new EligDtlsEntity();
		edEntity.setApp(app);

		List<EligDtlsEntity> edRecords = eligDtlsRepo.findAll(Example.of(edEntity));

		EligDtlsEntity eligDtlsEntity = edRecords.get(0);*/
		
		EligDtlsEntity eligDtlsEntity = eligDtlsRepo.fetchByCaseNum(caseNum);
		EligInfo eligInfo = new EligInfo();
		BeanUtils.copyProperties(eligDtlsEntity, eligInfo);

		File generatedPdf = pdfUtils.generatePdf(eligInfo);

		String objUrl = s3Utils.uploadObject(generatedPdf);

		coEntity.setNoticeS3Url(objUrl);
		coEntity.setNoticePrintDate(LocalDate.now());
		coEntity.setNoticeStatus("History");
		
		coRepo.save(coEntity);

		String to = appEntity.getEmail();
		String sub = "";
		String body = "";

		emailUtils.sendEmail(to, sub, body, generatedPdf);

		return true;
	}

}
