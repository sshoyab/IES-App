package com.finrapt.service;

import java.util.List;

import com.finrapt.bindings.CoInfo;

public interface CoService {

	public List<CoInfo> getNotices(Integer caseNum, String status);

	public boolean printNotice(Integer noticeId);

}
