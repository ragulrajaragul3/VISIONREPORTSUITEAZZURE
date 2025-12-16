package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.jsoup.select.Evaluator.IsEmpty;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.UncategorizedSQLException;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import com.vision.authentication.CustomContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.Constants;
import com.vision.vb.AmlCflDetailsVb;

@Component
public class AmlCflDetailsDao extends AbstractDao<AmlCflDetailsVb> {

	@Autowired
	private CommonApiDao commonApiDao;

	@Override
	protected List<AmlCflDetailsVb> selectApprovedRecord(AmlCflDetailsVb vObject) {
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}

	@Override
	public List<AmlCflDetailsVb> doSelectPendingRecord(AmlCflDetailsVb vObject) {
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}

	public List<AmlCflDetailsVb> doSelectRecordReview(AmlCflDetailsVb vObject) {
		return getQueryResultsReview(vObject, Constants.STATUS_PENDING);
	}

	protected void setStatus(AmlCflDetailsVb vObject, int status) {
		vObject.setDetailStatus(status);
	}

	protected int getStatus(AmlCflDetailsVb records) {
		return records.getDetailStatus();
	}
	
	@Value("${app.databaseType}")
	private String databaseType;

	@Override
	protected void setServiceDefaults() {
		serviceName = "Annual Assessment";
		serviceDesc = "Annual Assessment";
		tableName = "AMLCFL_DETAILS";
		childTableName = "AMLCFL_DETAILS";
		intCurrentUserId = CustomContextHolder.getContext().getVisionId();
	}



	protected RowMapper getAmlcflDetailsMapper() {
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AmlCflDetailsVb amlcflDetailsVb = new AmlCflDetailsVb();
				amlcflDetailsVb.setCountry(rs.getString("COUNTRY"));
				amlcflDetailsVb.setLeBook(rs.getString("LE_BOOK"));
				amlcflDetailsVb.setReferenceId(rs.getString("REFERENCE_ID"));
				amlcflDetailsVb.setCategoryId(rs.getString("CATEGORY_ID"));
				amlcflDetailsVb.setAssessmentId(rs.getString("ASSESSMENT_ID"));
				amlcflDetailsVb.setAssessFlag(rs.getString("ASSESS_FLAG"));
				amlcflDetailsVb.setSfiDescription(rs.getString("SFI_DESCRIPTION"));
				amlcflDetailsVb.setSfiRating(rs.getString("SFI_RATING").equals("0") ? "":rs.getString("SFI_RATING"));
				amlcflDetailsVb.setDetailStatusNt(rs.getInt("DETAIL_STATUS_NT"));
				amlcflDetailsVb.setDetailStatus(rs.getInt("DETAIL_STATUS"));
				amlcflDetailsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				amlcflDetailsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				amlcflDetailsVb.setMaker(rs.getInt("MAKER"));
				amlcflDetailsVb.setVerifier(rs.getInt("VERIFIER"));
				amlcflDetailsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				amlcflDetailsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				amlcflDetailsVb.setDateCreation(rs.getString("DATE_CREATION"));
				// amlcflDetailsVb.setQuestion(rs.getString("ASSESSMENT_DESCRIPTION"));
				return amlcflDetailsVb;
			}
		};
		return mapper;
	}

	protected RowMapper getAmlcflDetailsMapperForInsert() {
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AmlCflDetailsVb amlcflDetailsVb = new AmlCflDetailsVb();
				amlcflDetailsVb.setCountry(rs.getString("COUNTRY"));
				amlcflDetailsVb.setLeBook(rs.getString("LE_BOOK"));
				amlcflDetailsVb.setReferenceId(rs.getString("REFERENCE_ID"));
				amlcflDetailsVb.setCategoryId(rs.getString("CATEGORY_ID"));
				amlcflDetailsVb.setAssessmentId(rs.getString("ASSESSMENT_ID"));
				amlcflDetailsVb.setAssessFlag(rs.getString("ASSESS_FLAG"));
				amlcflDetailsVb.setSfiDescription(rs.getString("SFI_DESCRIPTION"));
				//amlcflDetailsVb.setSfiRating(rs.getString("SFI_RATING"));
				amlcflDetailsVb.setSfiRating(rs.getString("SFI_RATING").equals("0") ? "":rs.getString("SFI_RATING"));
				amlcflDetailsVb.setDetailStatusNt(rs.getInt("DETAIL_STATUS_NT"));
				amlcflDetailsVb.setDetailStatus(rs.getInt("DETAIL_STATUS"));
				amlcflDetailsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				amlcflDetailsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				amlcflDetailsVb.setMaker(rs.getInt("MAKER"));
				amlcflDetailsVb.setVerifier(rs.getInt("VERIFIER"));
				amlcflDetailsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				amlcflDetailsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				amlcflDetailsVb.setDateCreation(rs.getString("DATE_CREATION"));
				return amlcflDetailsVb;
			}
		};
		return mapper;
	}

	public List<AmlCflDetailsVb> getQueryResults(AmlCflDetailsVb vObject, int intStatus) {
		List<AmlCflDetailsVb> collTemp = null;
		String strQueryAppr = null;
		String strQueryPend = null;
		strQueryAppr = new String(" SELECT TAPPR.COUNTRY ," + " TAPPR.LE_BOOK ," + " TAPPR.REFERENCE_ID ,"
				+ " TAPPR.CATEGORY_ID ," + " TAPPR.ASSESSMENT_ID ," + " TAPPR.ASSESS_FLAG ,"
				+ " TAPPR.SFI_DESCRIPTION ," + " TAPPR.SFI_RATING ," + " TAPPR.DETAIL_STATUS_NT ,"
				+ " TAPPR.DETAIL_STATUS ," + " TAPPR.RECORD_INDICATOR_NT ," + " TAPPR.RECORD_INDICATOR ,"
				+ " TAPPR.MAKER ," + " TAPPR.VERIFIER ," + " TAPPR.INTERNAL_STATUS ," + " TAPPR.DATE_LAST_MODIFIED ,"
				+ " TAPPR.DATE_CREATION " + " FROM AMLCFL_DETAILS TAPPR WHERE" + " TAPPR.COUNTRY = ? and "
				+ " TAPPR.LE_BOOK = ? and " + " TAPPR.REFERENCE_ID = ? ");

		strQueryPend = new String(" SELECT TPEND.COUNTRY ," + " TPEND.LE_BOOK ," + " TPEND.REFERENCE_ID ,"
				+ " TPEND.CATEGORY_ID ," + " TPEND.ASSESSMENT_ID ," + " TPEND.ASSESS_FLAG ,"
				+ " TPEND.SFI_DESCRIPTION ," + " TPEND.SFI_RATING ," + " TPEND.DETAIL_STATUS_NT ,"
				+ " TPEND.DETAIL_STATUS ," + " TPEND.RECORD_INDICATOR_NT ," + " TPEND.RECORD_INDICATOR ,"
				+ " TPEND.MAKER ," + " TPEND.VERIFIER ," + " TPEND.INTERNAL_STATUS ," + " TPEND.DATE_LAST_MODIFIED ,"
				+ " TPEND.DATE_CREATION " + " FROM AMLCFL_DETAILS_PEND TPEND WHERE" + " TPEND.COUNTRY = ? and "
				+ " TPEND.LE_BOOK = ? and " + " TPEND.REFERENCE_ID = ? ");

		Object[] args = { vObject.getCountry(), vObject.getLeBook(), vObject.getReferenceId() };

		try {
			if (intStatus == 0) {
				logger.info("Executing approved query");
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(), args, getAmlcflDetailsMapper());
			} else {
				logger.info("Executing pending query");
				collTemp = getJdbcTemplate().query(strQueryPend.toString(), args, getAmlcflDetailsMapper());
			}
			return collTemp;
		} catch (Exception ex) {
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			if (intStatus == 0)
				logger.error(((strQueryAppr == null) ? "strQueryAppr is Null" : strQueryAppr.toString()));
			else
				logger.error(((strQueryPend == null) ? "strQueryPend is Null" : strQueryPend.toString()));

			if (args != null)
				for (int i = 0; i < args.length; i++)
					logger.error("objParams[" + i + "]" + args[i].toString());
			return null;
		}
	}

	public List<AmlCflDetailsVb> getQueryResultsReview(AmlCflDetailsVb vObject, int intStatus) {
		List<AmlCflDetailsVb> collTemp = null;
		String strQueryAppr = null;
		String strQueryPend = null;
		

		strQueryAppr = new String(" SELECT TAPPR.COUNTRY ," + " TAPPR.LE_BOOK ," + " TAPPR.REFERENCE_ID ,"
				+ " TAPPR.CATEGORY_ID ," + " TAPPR.ASSESSMENT_ID ," + " TAPPR.ASSESS_FLAG ,"
				+ " TAPPR.SFI_DESCRIPTION ," + " TAPPR.SFI_RATING ," + " TAPPR.DETAIL_STATUS_NT ,"
				+ " TAPPR.DETAIL_STATUS ," + " TAPPR.RECORD_INDICATOR_NT ," + " TAPPR.RECORD_INDICATOR ,"
				+ " TAPPR.MAKER ," + " TAPPR.VERIFIER ," + " TAPPR.INTERNAL_STATUS ," + " TAPPR.DATE_LAST_MODIFIED ,"
				+ " TAPPR.DATE_CREATION " + " FROM AMLCFL_DETAILS TAPPR WHERE" + " TAPPR.COUNTRY = ? and "
				+ " TAPPR.LE_BOOK = ? and " + " TAPPR.REFERENCE_ID = ? and " + " TAPPR.CATEGORY_ID = ? and "
				+ " TAPPR.ASSESSMENT_ID = ? ");

		strQueryPend = new String(" SELECT TPEND.COUNTRY ," + " TPEND.LE_BOOK ," + " TPEND.REFERENCE_ID ,"
				+ " TPEND.CATEGORY_ID ," + " TPEND.ASSESSMENT_ID ," + " TPEND.ASSESS_FLAG ,"
				+ " TPEND.SFI_DESCRIPTION ," + " TPEND.SFI_RATING ," + " TPEND.DETAIL_STATUS_NT ,"
				+ " TPEND.DETAIL_STATUS ," + " TPEND.RECORD_INDICATOR_NT ," + " TPEND.RECORD_INDICATOR ,"
				+ " TPEND.MAKER ," + " TPEND.VERIFIER ," + " TPEND.INTERNAL_STATUS ," + " TPEND.DATE_LAST_MODIFIED ,"
				+ " TPEND.DATE_CREATION " + " FROM AMLCFL_DETAILS_PEND TPEND WHERE" + " TPEND.COUNTRY = ? and "
				+ " TPEND.LE_BOOK = ? and " + " TPEND.REFERENCE_ID = ? and " + " TPEND.CATEGORY_ID = ? and "
				+ " TPEND.ASSESSMENT_ID = ? ");

	

		Object[] args = { vObject.getCountry(), vObject.getLeBook(), vObject.getReferenceId(), vObject.getCategoryId(),
				vObject.getAssessmentId() };

		try {
			if (intStatus == 0) {
				logger.info("Executing approved query");
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(), args, getAmlcflDetailsMapper());
			} else {
				logger.info("Executing pending query");
				collTemp = getJdbcTemplate().query(strQueryPend.toString(), args, getAmlcflDetailsMapper());
			}
			return collTemp;
		} catch (Exception ex) {
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			if (intStatus == 0)
				logger.error(((strQueryAppr == null) ? "strQueryAppr is Null" : strQueryAppr.toString()));
			else
				logger.error(((strQueryPend == null) ? "strQueryPend is Null" : strQueryPend.toString()));

			if (args != null)
				for (int i = 0; i < args.length; i++)
					logger.error("objParams[" + i + "]" + args[i].toString());
			return null;
		}
	}

	public List<AmlCflDetailsVb> getQueryResultsForInsert(AmlCflDetailsVb vObject, int intStatus) {
		List<AmlCflDetailsVb> collTemp = null;
		String strQueryAppr = null;
		String strQueryPend = null;
		strQueryAppr = new String(" SELECT TAPPR.COUNTRY ," + " TAPPR.LE_BOOK ," + " TAPPR.REFERENCE_ID ,"
				+ " TAPPR.CATEGORY_ID ," + " TAPPR.ASSESSMENT_ID ," + " TAPPR.ASSESS_FLAG ,"
				+ " TAPPR.SFI_DESCRIPTION ," + " TAPPR.SFI_RATING ," + " TAPPR.DETAIL_STATUS_NT ,"
				+ " TAPPR.DETAIL_STATUS ," + " TAPPR.RECORD_INDICATOR_NT ," + " TAPPR.RECORD_INDICATOR ,"
				+ " TAPPR.MAKER ," + " TAPPR.VERIFIER ," + " TAPPR.INTERNAL_STATUS ," + " TAPPR.DATE_LAST_MODIFIED ,"
				+ " TAPPR.DATE_CREATION " + " FROM AMLCFL_DETAILS TAPPR WHERE" + " TAPPR.COUNTRY = ? and "
				+ " TAPPR.LE_BOOK = ? and " + " TAPPR.REFERENCE_ID = ? and" + " TAPPR.CATEGORY_ID = ? and"
				+ " TAPPR.ASSESSMENT_ID = ? ");

		strQueryPend = new String(" SELECT TPEND.COUNTRY ," + " TPEND.LE_BOOK ," + " TPEND.REFERENCE_ID ,"
				+ " TPEND.CATEGORY_ID ," + " TPEND.ASSESSMENT_ID ," + " TPEND.ASSESS_FLAG ,"
				+ " TPEND.SFI_DESCRIPTION ," + " TPEND.SFI_RATING ," + " TPEND.DETAIL_STATUS_NT ,"
				+ " TPEND.DETAIL_STATUS ," + " TPEND.RECORD_INDICATOR_NT ," + " TPEND.RECORD_INDICATOR ,"
				+ " TPEND.MAKER ," + " TPEND.VERIFIER ," + " TPEND.INTERNAL_STATUS ," + " TPEND.DATE_LAST_MODIFIED ,"
				+ " TPEND.DATE_CREATION " + " FROM AMLCFL_DETAILS_PEND TPEND WHERE" + " TPEND.COUNTRY = ? and "
				+ " TPEND.LE_BOOK = ? and " + " TPEND.REFERENCE_ID = ? and" + " TPEND.CATEGORY_ID = ? and"
				+ " TPEND.ASSESSMENT_ID = ? ");

		Object[] args = { vObject.getCountry(), vObject.getLeBook(), vObject.getReferenceId(), vObject.getCategoryId(),
				vObject.getAssessmentId() };

		try {
			if (intStatus == 0) {
				logger.info("Executing approved query");
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(), args, getAmlcflDetailsMapperForInsert());
			} else {
				logger.info("Executing pending query");
				collTemp = getJdbcTemplate().query(strQueryPend.toString(), args, getAmlcflDetailsMapperForInsert());
			}
			return collTemp;
		} catch (Exception ex) {
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			if (intStatus == 0)
				logger.error(((strQueryAppr == null) ? "strQueryAppr is Null" : strQueryAppr.toString()));
			else
				logger.error(((strQueryPend == null) ? "strQueryPend is Null" : strQueryPend.toString()));

			if (args != null)
				for (int i = 0; i < args.length; i++)
					logger.error("objParams[" + i + "]" + args[i].toString());
			return null;
		}
	}

	protected int doInsertionAppr(AmlCflDetailsVb vObject) {
		try {
			String query = " INSERT INTO AMLCFL_DETAILS ( COUNTRY ," + " LE_BOOK ," + " REFERENCE_ID ,"
					+ " CATEGORY_ID ," + " ASSESSMENT_ID ," + " ASSESS_FLAG ," + " SFI_DESCRIPTION ," + " SFI_RATING ,"
					+ " DETAIL_STATUS_NT ," + " DETAIL_STATUS ," + " RECORD_INDICATOR_NT ," + " RECORD_INDICATOR ,"
					+ " MAKER ," + " VERIFIER ," + " INTERNAL_STATUS ," + " DATE_LAST_MODIFIED ," + " DATE_CREATION)"
					+ " VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,"+getDbFunction("SYSDATE")+","+getDbFunction("SYSDATE")+")";

			Object[] args = { vObject.getCountry(), vObject.getLeBook(), vObject.getReferenceId(),
					vObject.getCategoryId(), vObject.getAssessmentId(), vObject.getAssessFlag(),
					vObject.getSfiDescription(), vObject.getSfiRating().isEmpty()?"0":vObject.getSfiRating(), vObject.getDetailStatusNt(),
					vObject.getDetailStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
					vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus() };

			return getJdbcTemplate().update(query, args);

		} catch (Exception e) {
			e.printStackTrace();
			return 0;
		}

	}

	protected int doInsertionPend(AmlCflDetailsVb vObject) {

		try {
			String query = " INSERT INTO AMLCFL_DETAILS_PEND ( COUNTRY ," + " LE_BOOK ," + " REFERENCE_ID ,"
					+ " CATEGORY_ID ," + " ASSESSMENT_ID ," + " ASSESS_FLAG ," + " SFI_DESCRIPTION ," + " SFI_RATING ,"
					+ " DETAIL_STATUS_NT ," + " DETAIL_STATUS ," + " RECORD_INDICATOR_NT ," + " RECORD_INDICATOR ,"
					+ " MAKER ," + " VERIFIER ," + " INTERNAL_STATUS ," + " DATE_LAST_MODIFIED ," + " DATE_CREATION)"
					+ " VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?," + getDbFunction("SYSDATE") + ","
					+ getDbFunction("SYSDATE") + ")";

			Object[] args = { vObject.getCountry(), vObject.getLeBook(), vObject.getReferenceId(),
					vObject.getCategoryId(), vObject.getAssessmentId(), vObject.getAssessFlag(),
					vObject.getSfiDescription(),vObject.getSfiRating().isEmpty()?"0":vObject.getSfiRating(), vObject.getDetailStatusNt(),
					vObject.getDetailStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
					vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus() };

			return getJdbcTemplate().update(query, args);
		} catch (Exception e) {
			e.printStackTrace();
			return 0;
		}

	}

	protected int doInsertionPendDc(AmlCflDetailsVb vObject) {
		
		
		String submissionDate = "?";
		
		if(databaseType.equalsIgnoreCase("ORACLE")) {
			
			submissionDate = "TO_DATE(?,'DD-Mon-RRRR HH24:MI:SS')";
		}

		String query = " INSERT INTO AMLCFL_DETAILS_PEND ( COUNTRY ," + " LE_BOOK ," + " REFERENCE_ID ,"
				+ " CATEGORY_ID ," + " ASSESSMENT_ID ," + " ASSESS_FLAG ," + " SFI_DESCRIPTION ," + " SFI_RATING ,"
				+ " DETAIL_STATUS_NT ," + " DETAIL_STATUS ," + " RECORD_INDICATOR_NT ," + " RECORD_INDICATOR ,"
				+ " MAKER ," + " VERIFIER ," + " INTERNAL_STATUS ," + " DATE_LAST_MODIFIED ," + " DATE_CREATION)"
				+ " VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?," + getDbFunction("SYSDATE") + ","
				+   submissionDate +")";

		Object[] args = { vObject.getCountry(), vObject.getLeBook(), vObject.getReferenceId(), vObject.getCategoryId(),
				vObject.getAssessmentId(), vObject.getAssessFlag(), vObject.getSfiDescription(), vObject.getSfiRating().isEmpty()?"0":vObject.getSfiRating(),
				vObject.getDetailStatusNt(), vObject.getDetailStatus(), vObject.getRecordIndicatorNt(),
				vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(),
				 vObject.getDateCreation()};

		return getJdbcTemplate().update(query, args);

	}

	protected int doDeleteAppr(AmlCflDetailsVb vObject) {
		String query = "DELETE FROM AMLCFL_DETAILS  WHERE " + " COUNTRY = ? and " + " LE_BOOK = ? and "
				+ " REFERENCE_ID = ? and " + " CATEGORY_ID = ? ";
		Object[] args = { vObject.getCountry(), vObject.getLeBook(), vObject.getReferenceId(),vObject.getCategoryId()};
		return getJdbcTemplate().update(query, args);
	}

	protected int doDeletePend(AmlCflDetailsVb vObject) {
		String query = "DELETE FROM AMLCFL_DETAILS_PEND  WHERE " + " COUNTRY = ? and " + " LE_BOOK = ? and "
				+ " REFERENCE_ID = ? and " + " CATEGORY_ID = ? ";
		Object[] args = { vObject.getCountry(), vObject.getLeBook(), vObject.getReferenceId(),vObject.getCategoryId() };
		return getJdbcTemplate().update(query, args);
	}

	
	protected int doDeleteApprOnReferenceId(AmlCflDetailsVb vObject) {
		String query = "DELETE FROM AMLCFL_DETAILS  WHERE " + " COUNTRY = ? and " + " LE_BOOK = ? and "
				+ " REFERENCE_ID = ?";
		Object[] args = { vObject.getCountry(), vObject.getLeBook(), vObject.getReferenceId()};
		return getJdbcTemplate().update(query, args);
	}

	protected int doDeletePendOnReferenceId(AmlCflDetailsVb vObject) {
		String query = "DELETE FROM AMLCFL_DETAILS_PEND  WHERE " + " COUNTRY = ? and " + " LE_BOOK = ? and "
				+ " REFERENCE_ID = ? and " + " CATEGORY_ID = ?  ";
		Object[] args = { vObject.getCountry(), vObject.getLeBook(), vObject.getReferenceId(), vObject.getCategoryId() };
		return getJdbcTemplate().update(query, args);
	}
	
	public ExceptionCode doInsertRecordForNonTrans(AmlCflDetailsVb vObject) throws RuntimeCustomException {
		List<AmlCflDetailsVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strCurrentOperation = Constants.ADD;
		strApproveOperation = Constants.ADD;
		setServiceDefaults();

		collTemp = selectApprovedRecord(vObject);
		if (collTemp != null && collTemp.size() > 0) {
			int activeStatus = collTemp.get(0).getDetailStatus();
			if (activeStatus == Constants.STATUS_ZERO) {
				logger.error("!!");
				exceptionCode = getResultObject(Constants.DUPLICATE_KEY_INSERTION);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}

		collTemp = getQueryResultsForInsert(vObject, Constants.STATUS_PENDING);
		if (collTemp != null && collTemp.size() > 0) {
			logger.error("!!");
			exceptionCode = getResultObject(Constants.DUPLICATE_KEY_INSERTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		vObject.setRecordIndicator(Constants.STATUS_INSERT);
		vObject.setDetailStatus(Constants.STATUS_ZERO);
		vObject.setMaker(intCurrentUserId);
		vObject.setVerifier(0);

		retVal = doInsertionPend(vObject);
		if (retVal != Constants.SUCCESSFUL_OPERATION) {
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		} else {
			exceptionCode = getResultObject(Constants.SUCCESSFUL_OPERATION);
		}

		exceptionCode = getResultObject(Constants.SUCCESSFUL_OPERATION);
		return exceptionCode;
	}

	public ExceptionCode doInsertApprRecordForNonTrans(AmlCflDetailsVb vObject) throws RuntimeCustomException {
		List<AmlCflDetailsVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strCurrentOperation = Constants.ADD;
		strApproveOperation = Constants.ADD;
		setServiceDefaults();

		collTemp = selectApprovedRecord(vObject);
		if (collTemp != null && collTemp.size() > 0) {
			exceptionCode = getResultObject(Constants.DUPLICATE_KEY_INSERTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		vObject.setRecordIndicator(Constants.STATUS_ZERO);
		vObject.setDetailStatus(Constants.STATUS_ZERO);
		vObject.setMaker(intCurrentUserId);
		vObject.setVerifier(intCurrentUserId);

		retVal = doInsertionAppr(vObject);
		if (retVal != Constants.SUCCESSFUL_OPERATION) {
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		} else {
			exceptionCode = getResultObject(Constants.SUCCESSFUL_OPERATION);
		}

		exceptionCode = writeAuditLog(vObject, null);
		if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION) {
			exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
			throw buildRuntimeCustomException(exceptionCode);
		}
		return exceptionCode;
	}

	protected ExceptionCode doDeleteApprRecordForNonTrans(AmlCflDetailsVb vObject) throws RuntimeCustomException {
		List<AmlCflDetailsVb> collTemp = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		strApproveOperation = Constants.DELETE;
		strErrorDesc = "";
		strCurrentOperation = Constants.DELETE;
		setServiceDefaults();
		AmlCflDetailsVb vObjectlocal = null;
		vObject.setMaker(getIntCurrentUserId());
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null) {
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		// If record already exists in the approved table, reject the addition
		if (collTemp.size() > 0) {
			int intStaticDeletionFlag = getStatus(((ArrayList<AmlCflDetailsVb>) collTemp).get(0));
			if (intStaticDeletionFlag == Constants.PASSIVATE) {
				exceptionCode = getResultObject(Constants.CANNOT_DELETE_AN_INACTIVE_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
		} else {
			exceptionCode = getResultObject(Constants.ATTEMPT_TO_DELETE_UNEXISTING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);
		}
		vObjectlocal = ((ArrayList<AmlCflDetailsVb>) collTemp).get(0);
		vObject.setDateCreation(vObjectlocal.getDateCreation());
		if (vObject.isChecked()) {
			if (vObject.isStaticDelete()) {
				vObjectlocal.setMaker(getIntCurrentUserId());
				vObject.setVerifier(getIntCurrentUserId());
				vObject.setRecordIndicator(Constants.STATUS_ZERO);
//				setStatus(vObject, Constants.PASSIVATE);
				setStatus(vObjectlocal, Constants.PASSIVATE);
				vObjectlocal.setVerifier(getIntCurrentUserId());
				vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
				retVal = doUpdateAppr(vObjectlocal);
				String systemDate = getSystemDate();
				vObject.setDateLastModified(systemDate);
			} else {
				// delete the record from the Approve Table
				retVal = doDeleteAppr(vObject);
//				vObject.setRecordIndicator(-1);
				String systemDate = getSystemDate();
				vObject.setDateLastModified(systemDate);
			}
			if (retVal != Constants.SUCCESSFUL_OPERATION) {
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}

		}

		if (vObject.isStaticDelete()) {
			setStatus(vObjectlocal, Constants.STATUS_ZERO);
			setStatus(vObject, Constants.PASSIVATE);
			exceptionCode = writeAuditLog(vObject, vObjectlocal);
		} else {
			exceptionCode = writeAuditLog(null, vObject);
			vObject.setRecordIndicator(-1);
		}
		if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION) {
			exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
			throw buildRuntimeCustomException(exceptionCode);
		}
		return exceptionCode;
	}

	protected ExceptionCode doDeleteRecordForNonTrans(AmlCflDetailsVb vObject) throws RuntimeCustomException {
		AmlCflDetailsVb vObjectlocal = null;
		List<AmlCflDetailsVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strApproveOperation = Constants.DELETE;
		strErrorDesc = "";
		strCurrentOperation = Constants.DELETE;
		setServiceDefaults();
		collTemp = selectApprovedRecord(vObject);

		if (collTemp == null) {
			logger.error("Collection is null");
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		// If record already exists in the approved table, reject the addition
		if (collTemp.size() > 0) {
			vObjectlocal = ((ArrayList<AmlCflDetailsVb>) collTemp).get(0);
			int intStaticDeletionFlag = getStatus(vObjectlocal);
			if (intStaticDeletionFlag == Constants.PASSIVATE) {
				exceptionCode = getResultObject(Constants.CANNOT_DELETE_AN_INACTIVE_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
		} else {
			exceptionCode = getResultObject(Constants.ATTEMPT_TO_DELETE_UNEXISTING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);
		}

		// check to see if the record already exists in the pending table
		collTemp = doSelectRecordReview(vObject);
		if (collTemp == null) {
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}

		// If records are there, check for the status and decide what error to return
		// back
		if (collTemp.size() > 0) {
			exceptionCode = getResultObject(Constants.TRYING_TO_DELETE_APPROVAL_PENDING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);
		}

		// insert the record into pending table with status 3 - deletion
		if (vObjectlocal == null) {
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if (collTemp.size() > 0) {
			vObjectlocal = ((ArrayList<AmlCflDetailsVb>) collTemp).get(0);
			vObjectlocal.setDateCreation(vObject.getDateCreation());
		}
		// vObjectlocal.setDateCreation(vObject.getDateCreation());
		vObjectlocal.setMaker(getIntCurrentUserId());
		setStatus(vObjectlocal, Constants.PASSIVATE);
		vObjectlocal.setVerifier(0);
		retVal = doInsertionPendDc(vObjectlocal);
		if (retVal != Constants.SUCCESSFUL_OPERATION) {
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		vObject.setRecordIndicator(Constants.STATUS_DELETE);
		vObject.setVerifier(0);
		

		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}

	public ExceptionCode insertDetailRecord(AmlCflDetailsVb vObject) throws RuntimeCustomException {
		ExceptionCode exceptionCode = new ExceptionCode();
		retVal = doInsertionAppr(vObject);
		if (retVal != Constants.SUCCESSFUL_OPERATION) {
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		exceptionCode = getResultObject(Constants.SUCCESSFUL_OPERATION);
		return exceptionCode;
	}

	public ExceptionCode deleteAndInsertPendFilter(AmlCflDetailsVb vObject) throws RuntimeCustomException {
		ExceptionCode exceptionCode = new ExceptionCode();
		List<AmlCflDetailsVb> collTemp = null;
		collTemp = getQueryResults(vObject, 1);
		if (collTemp != null && collTemp.size() > 0) {
			int delCnt = doDeletePend(vObject);
		}
		retVal = doInsertionPend(vObject);
//		writeAuditLog(concessionFilterVb, null);
		if (retVal != Constants.SUCCESSFUL_OPERATION) {
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}

		exceptionCode = getResultObject(Constants.SUCCESSFUL_OPERATION);
		return exceptionCode;
	}

	public ExceptionCode doApproveRecord(AmlCflDetailsVb vObject, boolean staticDelete) throws RuntimeCustomException {
		AmlCflDetailsVb oldContents = null;
		AmlCflDetailsVb vObjectlocal = null;
		List<AmlCflDetailsVb> collTemp = null;

		// List<TemplateMappingVb> collTempMapping = null;
		ExceptionCode exceptionCode = null;
		strCurrentOperation = Constants.APPROVE;
		setServiceDefaults();
		try {
			if ("RUNNING".equalsIgnoreCase(getBuildStatus(vObject))) {
				exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING_APPROVE);
				throw buildRuntimeCustomException(exceptionCode);
			}
			// See if such a pending request exists in the pending table
			vObject.setVerifier(getIntCurrentUserId());
			vObject.setRecordIndicator(Constants.STATUS_ZERO);
			collTemp = doSelectRecordReview(vObject);
			if (collTemp == null) {
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}

			if (collTemp.size() == 0) {
				exceptionCode = getResultObject(Constants.NO_SUCH_PENDING_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}

			vObjectlocal = ((ArrayList<AmlCflDetailsVb>) collTemp).get(0);
			//vObjectlocal = vObject;

			if (vObjectlocal.getMaker() == getIntCurrentUserId()) {
				exceptionCode = getResultObject(Constants.MAKER_CANNOT_APPROVE);
				throw buildRuntimeCustomException(exceptionCode);
			}

			// If it's NOT addition, collect the existing record contents from the
			// Approved table and keep it aside, for writing audit information later.
			if (vObjectlocal.getRecordIndicator() != Constants.STATUS_INSERT) {
				collTemp = selectApprovedRecord(vObject);
				if (collTemp == null || collTemp.isEmpty()) {
					exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				oldContents = ((ArrayList<AmlCflDetailsVb>) collTemp).get(0);
			}

			if (vObjectlocal.getRecordIndicator() == Constants.STATUS_INSERT) { // Add authorization
				// Write the contents of the Pending table record to the Approved table
				vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
				vObjectlocal.setVerifier(getIntCurrentUserId());
				retVal = doInsertionAppr(vObjectlocal);
				if (retVal != Constants.SUCCESSFUL_OPERATION) {
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}

				String systemDate = getSystemDate();
				vObject.setDateLastModified(systemDate);
				vObject.setDateCreation(systemDate);
				strApproveOperation = Constants.ADD;
			} else if (vObjectlocal.getRecordIndicator() == Constants.STATUS_UPDATE) { // Modify authorization

				collTemp = selectApprovedRecord(vObject);
				if (collTemp == null || collTemp.isEmpty()) {
					exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
					throw buildRuntimeCustomException(exceptionCode);
				}

				// If record already exists in the approved table, reject the addition
				if (collTemp.size() > 0) {
					// retVal = doUpdateAppr(vObjectlocal, MISConstants.ACTIVATE);
					vObjectlocal.setVerifier(getIntCurrentUserId());
					vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
					retVal = doUpdateAppr(vObjectlocal);
				}
				// Modify the existing contents of the record in Approved table
				if (retVal != Constants.SUCCESSFUL_OPERATION) {
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
				String systemDate = getSystemDate();
				vObject.setDateLastModified(systemDate);
				// Set the current operation to write to audit log
				strApproveOperation = Constants.MODIFY;
			} else if (vObjectlocal.getRecordIndicator() == Constants.STATUS_DELETE) { // Delete authorization
				if (staticDelete) {
					// Update the existing record status in the Approved table to delete
					setStatus(vObjectlocal, Constants.PASSIVATE);
					vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
					vObjectlocal.setVerifier(getIntCurrentUserId());
					retVal = doUpdateAppr(vObjectlocal);
					if (retVal != Constants.SUCCESSFUL_OPERATION) {
						exceptionCode = getResultObject(retVal);
						throw buildRuntimeCustomException(exceptionCode);
					}
					setStatus(vObject, Constants.PASSIVATE);
					String systemDate = getSystemDate();
					vObject.setDateLastModified(systemDate);

				} else {
					// Delete the existing record from the Approved table
					retVal = doDeleteAppr(vObjectlocal);
					if (retVal != Constants.SUCCESSFUL_OPERATION) {
						exceptionCode = getResultObject(retVal);
						throw buildRuntimeCustomException(exceptionCode);
					}
					String systemDate = getSystemDate();
					vObject.setDateLastModified(systemDate);
				}
				// Set the current operation to write to audit log
				strApproveOperation = Constants.DELETE;
			} else {
				exceptionCode = getResultObject(Constants.INVALID_STATUS_FLAG_IN_DATABASE);
				throw buildRuntimeCustomException(exceptionCode);
			}

			// Delete the record from the Pending table
			retVal = doDeletePend(vObjectlocal);

			if (retVal != Constants.SUCCESSFUL_OPERATION) {
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}

			// Set the internal status to Approved
			vObject.setInternalStatus(0);
			vObject.setRecordIndicator(Constants.STATUS_ZERO);
			if (vObjectlocal.getRecordIndicator() == Constants.STATUS_DELETE && !staticDelete) {
				exceptionCode = writeAuditLog(null, oldContents);
				vObject.setRecordIndicator(-1);
			} else
				exceptionCode = writeAuditLog(vObjectlocal, oldContents);

			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION) {
				exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
				throw buildRuntimeCustomException(exceptionCode);
			}
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		} catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		} catch (Exception ex) {
			logger.error("Error in Approve.", ex);
			logger.error(((vObject == null) ? "vObject is Null" : vObject.toString()));
			strErrorDesc = ex.getMessage();
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}

	@Override
	public ExceptionCode doRejectRecord(AmlCflDetailsVb vObject) throws RuntimeCustomException {
		AmlCflDetailsVb amlcflHeadersVb = null;
		List<AmlCflDetailsVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		List<AmlCflDetailsVb> collTempDeatils = null;
		setServiceDefaults();
		strErrorDesc = "";
		strCurrentOperation = Constants.REJECT;
		vObject.setMaker(getIntCurrentUserId());
		try {
			if (vObject.getRecordIndicator() == 1 || vObject.getRecordIndicator() == 3)
				vObject.setRecordIndicator(0);
			else
				vObject.setRecordIndicator(-1);
			// See if such a pending request exists in the pending table
			collTemp = doSelectPendingRecord(vObject);
			if (collTemp == null) {
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			if (collTemp.size() == 0) {
				exceptionCode = getResultObject(Constants.NO_SUCH_PENDING_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
			amlcflHeadersVb = ((ArrayList<AmlCflDetailsVb>) collTemp).get(0);
			retVal = deletePendingRecord(vObject);

			exceptionCode = getResultObject(Constants.SUCCESSFUL_OPERATION);
			return exceptionCode;
		} catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		} catch (Exception ex) {
			logger.error("Error in Reject.", ex);
			logger.error(((vObject == null) ? "vObject is Null" : vObject.toString()));
			strErrorDesc = ex.getMessage();
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}

}
