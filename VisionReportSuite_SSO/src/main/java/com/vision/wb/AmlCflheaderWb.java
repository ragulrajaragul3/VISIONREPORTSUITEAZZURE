package com.vision.wb;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.vision.dao.AbstractDao;
import com.vision.dao.AmlCflDetailsDao;
import com.vision.dao.AmlCflHeadersDao;
import com.vision.dao.CommonDao;
import com.vision.exception.ExceptionCode;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.AmlCflDetailsVb;
import com.vision.vb.AmlCflCategoriesVb;
import com.vision.vb.AmlCflHeadersVb;
import com.vision.vb.AmlCflQuestionairesVb;
import com.vision.vb.CommonVb;

@Component
public class AmlCflheaderWb extends AbstractDynaWorkerBean<AmlCflHeadersVb> {


	@Autowired
	CommonDao commonDao;
	
	@Autowired
	AmlCflHeadersDao amlCflheadersDao;
	
	
	
	@Autowired
	AmlCflDetailsDao amlCflDetailsDao;
	
	

	public ExceptionCode getPageLoadValues() {
		List collTemp = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try {
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			ArrayList<AlphaSubTabVb> countryLst = (ArrayList<AlphaSubTabVb>)commonDao.getCountry();
			ArrayList ctryLeBookLst = new ArrayList();
			for(AlphaSubTabVb ctryLeBook : countryLst) {
				ArrayList<AlphaSubTabVb> leBookLst = (ArrayList<AlphaSubTabVb>)commonDao.getLeBook(ctryLeBook.getAlphaSubTab());
				ctryLeBook.setChildren(leBookLst);
				ctryLeBookLst.add(ctryLeBook);
			}
			arrListLocal.add(ctryLeBookLst);
			collTemp = amlCflheadersDao.getCategoryId();
			arrListLocal.add(collTemp);
			collTemp = amlCflheadersDao.getReferenceId();
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(8008);
			arrListLocal.add(collTemp);
			exceptionCode.setResponse(arrListLocal);
		} catch (Exception ex) {
			ex.printStackTrace();
			exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
			exceptionCode.setErrorMsg(ex.getMessage());
		}
		return exceptionCode;
	}
	
	
	

	@Override
	protected AbstractDao<AmlCflHeadersVb> getScreenDao() {
		return amlCflheadersDao;
	}

	@Override
	protected void setAtNtValues(AmlCflHeadersVb vObject) {
		// TODO Auto-generated method stub

	}

	@Override
	protected void setVerifReqDeleteType(AmlCflHeadersVb vObject) {
		ArrayList<CommonVb> lCommVbList = (ArrayList<CommonVb>) commonDao
				.findVerificationRequiredAndStaticDelete("AMLCFL_HEADERS");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());

	}
	
	
	public ExceptionCode getQueryResults(AmlCflHeadersVb vObject) {
		int intStatus = 1;
		ExceptionCode exceptionCode = new ExceptionCode();
		setVerifReqDeleteType(vObject);
		List<AmlCflDetailsVb> amlCflDetailsList = new ArrayList<AmlCflDetailsVb>();
		
//		vObject.setReview(false);
		List<AmlCflHeadersVb> collTemp = amlCflheadersDao.getQueryResults(vObject, intStatus);
		if (collTemp == null || collTemp.size() == 0) {
			intStatus = 0;
			collTemp = amlCflheadersDao.getQueryResults(vObject, intStatus);
		}
		if (collTemp == null || collTemp.size() == 0) {
			exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), 16, "Query", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		} else {
			AmlCflDetailsVb amlCflDetailsVb = new AmlCflDetailsVb();
			
			
			amlCflDetailsVb.setCountry(vObject.getCountry());
			amlCflDetailsVb.setLeBook(vObject.getLeBook());
			amlCflDetailsVb.setReferenceId(vObject.getReferenceId());

			
			amlCflDetailsList = amlCflDetailsDao.getQueryResults(amlCflDetailsVb,intStatus);
			if (amlCflDetailsList != null && !amlCflDetailsList.isEmpty()) {
				collTemp.get(0).setAlmCflDetailsList(amlCflDetailsList);
			}
			
			exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), Constants.SUCCESSFUL_OPERATION,
					"Query", "");
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}
	
	public ExceptionCode getAsessmentDetail(String categoryId) {
		ExceptionCode exceptionCode = new ExceptionCode();
		try {
			List<AmlCflQuestionairesVb> assesslst = amlCflheadersDao.getAssessmentList(categoryId);
			if(assesslst == null || assesslst.size() == 0) {
				exceptionCode.setErrorCode(Constants.NO_RECORDS_FOUND);
				exceptionCode.setErrorMsg("Questionaires not configured for this Category");
			}else {
				exceptionCode.setErrorCode(Constants.SUCCESSFUL_OPERATION);
				exceptionCode.setResponse(assesslst);	
			}
		}catch(Exception e) {
			exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
			exceptionCode.setErrorMsg(e.getMessage());
		}
		return exceptionCode;
	}
	
	
	public ExceptionCode getCategoryQuestionDetail(AmlCflDetailsVb vObject) {
		ExceptionCode exceptionCode = new ExceptionCode();
		try {
			List<AmlCflDetailsVb> assesslst = amlCflheadersDao.getCategoryQuestionList(vObject);
			if(assesslst == null || assesslst.size() == 0) {
				exceptionCode.setErrorCode(Constants.NO_RECORDS_FOUND);
			}else {
				exceptionCode.setErrorCode(Constants.SUCCESSFUL_OPERATION);
				exceptionCode.setResponse(assesslst);	
			}
		}catch(Exception e) {
			exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
			exceptionCode.setErrorMsg(e.getMessage());
		}
		return exceptionCode;
	}
	
	
	public ExceptionCode insertcopyRecord(AmlCflHeadersVb vObject) {
		ExceptionCode exceptionCode = new ExceptionCode();
		setVerifReqDeleteType(vObject);
		try {
			
			ExceptionCode collTemp = amlCflheadersDao.doCopyInsertApprRecordForNonTrans(vObject);
				exceptionCode.setErrorCode(Constants.SUCCESSFUL_OPERATION);
				exceptionCode.setErrorMsg("Annual Assessment Copied Successfully");
				exceptionCode.setResponse(collTemp);	
		}catch(Exception e) {
			exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
			exceptionCode.setErrorMsg(e.getMessage());
		}
		return exceptionCode;
	}
	
}
