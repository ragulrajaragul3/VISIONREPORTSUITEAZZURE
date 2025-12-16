	package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.UncategorizedSQLException;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import com.vision.authentication.CustomContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.AmlCflCategoriesVb;
import com.vision.vb.AmlCflDetailsVb;
import com.vision.vb.AmlCflHeadersVb;
import com.vision.vb.AmlCflQuestionairesVb;
import com.vision.vb.SmartSearchVb;

@Component
public class AmlCflHeadersDao extends AbstractDao<AmlCflHeadersVb> {

	@Autowired
	private CommonApiDao commonApiDao;

	@Override
	protected List<AmlCflHeadersVb> selectApprovedRecord(AmlCflHeadersVb vObject) {
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<AmlCflHeadersVb> doSelectPendingRecord(AmlCflHeadersVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}

	protected void setStatus(AmlCflHeadersVb vObject, int status) {
		vObject.setHeaderStatus(status);
	}

	protected int getStatus(AmlCflHeadersVb records) {
		return records.getHeaderStatus();
	}
	
	@Override
	protected void setServiceDefaults() {
		serviceName = "Annual Assessment";
		serviceDesc = "Annual Assessment";
		tableName = "AMLCFL_HEADERS";
		childTableName = "AMLCFL_HEADERS";
		intCurrentUserId = CustomContextHolder.getContext().getVisionId();
	}
	
	@Value("${app.databaseType}")
	private String databaseType;
	
	@Value("${amlcfl.referenceId}")
	private int referenceId;


	@Autowired
	AmlCflDetailsDao amlCflDetailsDao;



	@Override
	protected RowMapper getMapper() {
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AmlCflHeadersVb amlCflHeadersVb = new AmlCflHeadersVb();
				amlCflHeadersVb.setCountry(rs.getString("COUNTRY"));
				amlCflHeadersVb.setLeBook(rs.getString("LE_BOOK"));
				amlCflHeadersVb.setReferenceId(rs.getString("REFERENCE_ID"));
				amlCflHeadersVb.setReportingSfiName(rs.getString("REPORTING_SFI_NAME"));
				amlCflHeadersVb.setReferencePeriodFromDate(rs.getString("REFERENCE_PERIOD_FROM"));
				amlCflHeadersVb.setReferencePeriodToDate(rs.getString("REFERENCE_PERIOD_TO"));
				amlCflHeadersVb.setSubmissionDate(rs.getString("SUBMISSION_DATE"));
				amlCflHeadersVb.setMakerName(rs.getString("MAKER_NAME"));
				amlCflHeadersVb.setMakerDepartment(rs.getString("MAKER_DEPARTMENT"));
				amlCflHeadersVb.setMakerTitle(rs.getString("MAKER_TITLE"));
				amlCflHeadersVb.setMakerEmail(rs.getString("MAKER_EMAIL"));
				amlCflHeadersVb.setMakerPhone(rs.getString("MAKER_PHONE"));
				amlCflHeadersVb.setMakerDesignation(rs.getString("MAKER_DESIGNATION"));
				amlCflHeadersVb.setVerifierName(rs.getString("VERIFIER_NAME"));
				amlCflHeadersVb.setVerifierTitle(rs.getString("VERIFIER_TITLE"));
				amlCflHeadersVb.setVerifierEmail(rs.getString("VERIFIER_EMAIL"));
				amlCflHeadersVb.setVerifierDesignation(rs.getString("VERIFIER_DESIGNATION"));
				amlCflHeadersVb.setBouContactNumber(rs.getString("BOU_CONTACT_NUMBER"));
				amlCflHeadersVb.setBouName(rs.getString("BOU_NAME"));
				amlCflHeadersVb.setBouTitle(rs.getString("BOU_TITLE"));
				amlCflHeadersVb.setBouPhone(rs.getString("BOU_PHONE"));
				amlCflHeadersVb.setBouEmail(rs.getString("BOU_EMAIL"));
				amlCflHeadersVb.setBouDesignation(rs.getString("BOU_DESIGNATION"));
				amlCflHeadersVb.setVerifier(rs.getInt("VERIFIER"));
				amlCflHeadersVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				amlCflHeadersVb.setDateCreation(rs.getString("DATE_CREATION"));
				amlCflHeadersVb.setRecordIndicatorDesc(rs.getString("RECORD_INDICATOR_DESC"));
				amlCflHeadersVb.setStatusDesc(rs.getString("STATUS_DESC"));
				amlCflHeadersVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				amlCflHeadersVb.setHeaderStatus(rs.getInt("HEADER_STATUS"));
				return amlCflHeadersVb;
			}
		};
		return mapper;
	}

	
	protected RowMapper getAmlcflHeaderMapper() {
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AmlCflHeadersVb amlCflHeadersVb = new AmlCflHeadersVb();
				amlCflHeadersVb.setCountry(rs.getString("COUNTRY"));
				amlCflHeadersVb.setLeBook(rs.getString("LE_BOOK"));
				amlCflHeadersVb.setReferenceId(rs.getString("REFERENCE_ID"));
				amlCflHeadersVb.setReportingSfiName(rs.getString("REPORTING_SFI_NAME"));
				amlCflHeadersVb.setReferencePeriodFromDate(rs.getString("REFERENCE_PERIOD_FROM"));
				amlCflHeadersVb.setReferencePeriodToDate(rs.getString("REFERENCE_PERIOD_TO"));
				amlCflHeadersVb.setSubmissionDate(rs.getString("SUBMISSION_DATE"));
				amlCflHeadersVb.setMakerName(rs.getString("MAKER_NAME"));
				amlCflHeadersVb.setMakerDepartment(rs.getString("MAKER_DEPARTMENT"));
				amlCflHeadersVb.setMakerTitle(rs.getString("MAKER_TITLE"));
				amlCflHeadersVb.setMakerEmail(rs.getString("MAKER_EMAIL"));
				amlCflHeadersVb.setMakerPhone(rs.getString("MAKER_PHONE"));
				amlCflHeadersVb.setMakerDesignation(rs.getString("MAKER_DESIGNATION"));
				amlCflHeadersVb.setVerifierName(rs.getString("VERIFIER_NAME"));
				amlCflHeadersVb.setVerifierTitle(rs.getString("VERIFIER_TITLE"));
				amlCflHeadersVb.setVerifierEmail(rs.getString("VERIFIER_EMAIL"));
				amlCflHeadersVb.setVerifierDesignation(rs.getString("VERIFIER_DESIGNATION"));
				amlCflHeadersVb.setBouContactNumber(rs.getString("BOU_CONTACT_NUMBER"));
				amlCflHeadersVb.setBouName(rs.getString("BOU_NAME"));
				amlCflHeadersVb.setBouTitle(rs.getString("BOU_TITLE"));
				amlCflHeadersVb.setBouPhone(rs.getString("BOU_PHONE"));
				amlCflHeadersVb.setBouEmail(rs.getString("BOU_EMAIL"));
				amlCflHeadersVb.setBouDesignation(rs.getString("BOU_DESIGNATION"));
				amlCflHeadersVb.setVerifier(rs.getInt("VERIFIER"));
				amlCflHeadersVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				amlCflHeadersVb.setDateCreation(rs.getString("DATE_CREATION"));
				amlCflHeadersVb.setMaker(rs.getLong("MAKER"));
				amlCflHeadersVb.setRecordIndicatorDesc(rs.getString("RECORD_INDICATOR_DESC"));
				amlCflHeadersVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				amlCflHeadersVb.setStatusDesc(rs.getString("STATUS_DESC"));
				amlCflHeadersVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				amlCflHeadersVb.setHeaderStatus(rs.getInt("HEADER_STATUS"));
				return amlCflHeadersVb;
			}
		};
		return mapper;
	}
	
	public List<AmlCflCategoriesVb> getCategoryId() {

		String sqlquery = "select Country as COUNTRY ,LE_Book AS LE_BOOK, CATEGORY_ID as ID ,CATEGORY_DESCRIPTION as DESCRIPTION from AMLCFL_CATEGORIES";
		return getJdbcTemplate().query(sqlquery, getCategoryList());
	}

	protected RowMapper getCategoryList() {
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AmlCflCategoriesVb amlcflCategoriesVb = new AmlCflCategoriesVb();
				amlcflCategoriesVb.setCategoryId(rs.getString("ID"));
				amlcflCategoriesVb.setCategoryDescription(rs.getString("DESCRIPTION"));
				amlcflCategoriesVb.setCountry(rs.getString("COUNTRY"));
				amlcflCategoriesVb.setLeBook(rs.getString("LE_BOOK"));
				return amlcflCategoriesVb;
			}
		};
		return mapper;
	}

	
public List<AmlCflCategoriesVb> getReferenceId() {
	
	String sqlquery = "";
	
	StringBuffer baseQuery = new StringBuffer();
	
	if(databaseType.equalsIgnoreCase("ORACLE")) {
		baseQuery.append(" Select * from (Select To_Number(Value) ID,To_Number(Value) DESCRIPTION from Vision_Variables where variable = 'CURRENT_YEAR'  ");
	}else {
		baseQuery.append(" SELECT * FROM (SELECT CAST(Value AS INT) AS ID, CAST(Value AS INT) AS DESCRIPTION  FROM Vision_Variables  WHERE variable = 'CURRENT_YEAR'  ");
	}
	
	for (int i=1; i < referenceId ;i++) {
		if(databaseType.equalsIgnoreCase("ORACLE")) {
		 baseQuery.append(" Union all Select Value-"+i+" ID,Value-"+i+" DESCRIPTION from Vision_Variables where variable = 'CURRENT_YEAR'  ");
		}else {
			baseQuery.append(" UNION ALL SELECT Value - "+i+" AS ID, Value - "+i+" AS DESCRIPTION FROM Vision_Variables WHERE variable = 'CURRENT_YEAR' ");
		}
	}
	
	if(databaseType.equalsIgnoreCase("ORACLE")) {
		baseQuery.append(" ) ORDER BY ID DESC");
	}else {
		baseQuery.append(" ) AS Result ORDER BY ID DESC");
	}
		
		sqlquery = baseQuery.toString();
		return getJdbcTemplate().query(sqlquery, getReferenceList());
	}

	public RowMapper getReferenceList() {
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AlphaSubTabVb vObject = new AlphaSubTabVb();
				vObject.setAlphaSubTab(rs.getString("ID"));
				vObject.setDescription(rs.getString("DESCRIPTION"));
				return vObject;
			}
		};
		return mapper;
	}
	
	
	public List<AmlCflHeadersVb> getQueryPopupResults(AmlCflHeadersVb dObj) {
		
		String selectReferencePeriodFrom = " FORMAT(CAST('1900-' + TAPPR.REFERENCE_PERIOD_FROM + '-01' AS DATETIME), 'MMM') AS REFERENCE_PERIOD_FROM, ";
		String selectReferencePeriodTo = " FORMAT(CAST('1900-' + TAPPR.REFERENCE_PERIOD_TO + '-01' AS DATETIME), 'MMM') AS REFERENCE_PERIOD_TO, ";
		String selectReferencePeriodFromPend = " FORMAT(CAST('1900-' + TPEND.REFERENCE_PERIOD_FROM + '-01' AS DATETIME), 'MMM') AS REFERENCE_PERIOD_FROM, ";
		String selectReferencePeriodToPend = " FORMAT(CAST('1900-' + TPEND.REFERENCE_PERIOD_TO + '-01' AS DATETIME), 'MMM') AS REFERENCE_PERIOD_TO, ";
		
		if(databaseType.equalsIgnoreCase("ORACLE")) {
			selectReferencePeriodFrom = " TO_CHAR(TO_DATE(TAPPR.REFERENCE_PERIOD_FROM,'MM'),'Mon') AS REFERENCE_PERIOD_FROM, ";
			selectReferencePeriodTo = " TO_CHAR(TO_DATE(TAPPR.REFERENCE_PERIOD_TO,'MM'),'Mon') AS REFERENCE_PERIOD_TO, ";
			selectReferencePeriodFromPend = " TO_CHAR(TO_DATE(TPEND.REFERENCE_PERIOD_FROM,'MM'),'Mon') AS REFERENCE_PERIOD_FROM, ";
			selectReferencePeriodToPend = " TO_CHAR(TO_DATE(TPEND.REFERENCE_PERIOD_TO,'MM'),'Mon') AS REFERENCE_PERIOD_TO, ";
		}
		
		StringBuffer strBufApprove = null;
		StringBuffer strBufPending = null;
		String strWhereNotExists = null;
		Vector<Object> params = new Vector<Object>();
		strBufApprove = new StringBuffer(             " SELECT "
	            + " TAPPR.COUNTRY, "
	            + " TAPPR.LE_BOOK, "
	            + " TAPPR.REFERENCE_ID, "
	            + " TAPPR.REPORTING_SFI_NAME, "
	            + selectReferencePeriodFrom
	            + selectReferencePeriodTo
	            + dbFunctionFormats("TAPPR.SUBMISSION_DATE", "DATE_FORMAT", null)+ " AS SUBMISSION_DATE,"
	            + " TAPPR.MAKER_NAME, "
	            + " TAPPR.MAKER_DEPARTMENT, "
	            + " TAPPR.MAKER_TITLE, "
	            + " TAPPR.MAKER_EMAIL, "
	            + " TAPPR.MAKER_PHONE, "
	            + " TAPPR.MAKER_DESIGNATION, "
	            + " TAPPR.VERIFIER_NAME, "
	            + " TAPPR.VERIFIER_TITLE, "
	            + " TAPPR.VERIFIER_EMAIL, "
	            + " TAPPR.VERIFIER_DESIGNATION, "
	            + " TAPPR.BOU_CONTACT_NUMBER, "
	            + " TAPPR.BOU_NAME, "
	            + " TAPPR.BOU_TITLE, "
	            + " TAPPR.BOU_PHONE, "
	            + " TAPPR.BOU_EMAIL, "
	            + " TAPPR.BOU_DESIGNATION, "
	            + " TAPPR.VERIFIER, "
	            + dbFunctionFormats("TAPPR.DATE_LAST_MODIFIED", "DATETIME_FORMAT", null)+ " AS DATE_LAST_MODIFIED,"
	            + dbFunctionFormats("TAPPR.DATE_CREATION", "DATETIME_FORMAT", null)+ " AS DATE_CREATION,"
	            + " ( "
	            + "     SELECT nsto.NUM_SUBTAB_DESCRIPTION "
	            + "     FROM NUM_SUB_TAB nsto "
	            + "     WHERE nsto.NUM_TAB = '7' AND nsto.NUM_SUB_TAB = TAPPR.RECORD_INDICATOR "
	            + " ) RECORD_INDICATOR_DESC, "
	            + " TAPPR.RECORD_INDICATOR, "
	            + " ( "
	            + "     SELECT nst.NUM_SUBTAB_DESCRIPTION "
	            + "     FROM NUM_SUB_TAB nst "
	            + "     WHERE nst.NUM_TAB = '1' AND nst.NUM_SUB_TAB = TAPPR.HEADER_STATUS "
	            + " ) STATUS_DESC, "
	            + " TAPPR.HEADER_STATUS"
	            + " FROM AMLCFL_HEADERS TAPPR ");

		strWhereNotExists = new String(
				" NOT EXISTS (SELECT 'X' FROM AMLCFL_HEADERS_PEND TPEND WHERE TAPPR.COUNTRY = TPEND.COUNTRY "
						+ " AND TAPPR.LE_BOOK = TPEND.LE_BOOK" + " AND TAPPR.REFERENCE_ID =TPEND.REFERENCE_ID )");

		strBufPending = new StringBuffer(             " SELECT "
	            + " TPEND.COUNTRY, "
	            + " TPEND.LE_BOOK, "
	            + " TPEND.REFERENCE_ID, "
	            + " TPEND.REPORTING_SFI_NAME, "
	            + selectReferencePeriodFromPend
	            + selectReferencePeriodToPend
	            + dbFunctionFormats("TPEND.SUBMISSION_DATE", "DATE_FORMAT", null)+ " AS SUBMISSION_DATE,"
	            + " TPEND.MAKER_NAME, "
	            + " TPEND.MAKER_DEPARTMENT, "
	            + " TPEND.MAKER_TITLE, "
	            + " TPEND.MAKER_EMAIL, "
	            + " TPEND.MAKER_PHONE, "
	            + " TPEND.MAKER_DESIGNATION, "
	            + " TPEND.VERIFIER_NAME, "
	            + " TPEND.VERIFIER_TITLE, "
	            + " TPEND.VERIFIER_EMAIL, "
	            + " TPEND.VERIFIER_DESIGNATION, "
	            + " TPEND.BOU_CONTACT_NUMBER, "
	            + " TPEND.BOU_NAME, "
	            + " TPEND.BOU_TITLE, "
	            + " TPEND.BOU_PHONE, "
	            + " TPEND.BOU_EMAIL, "
	            + " TPEND.BOU_DESIGNATION, "
	            + " TPEND.VERIFIER, "
	            + dbFunctionFormats("TPEND.DATE_LAST_MODIFIED", "DATETIME_FORMAT", null)+ " AS DATE_LAST_MODIFIED,"
	            + dbFunctionFormats("TPEND.DATE_CREATION", "DATETIME_FORMAT", null)+ " AS DATE_CREATION,"
	            + " ( "
	            + "     SELECT nsto.NUM_SUBTAB_DESCRIPTION "
	            + "     FROM NUM_SUB_TAB nsto "
	            + "     WHERE nsto.NUM_TAB = '7' AND nsto.NUM_SUB_TAB = TPEND.RECORD_INDICATOR "
	            + " ) RECORD_INDICATOR_DESC, "
	            + " TPEND.RECORD_INDICATOR, "
	            + " ( "
	            + "     SELECT nst.NUM_SUBTAB_DESCRIPTION "
	            + "     FROM NUM_SUB_TAB nst "
	            + "     WHERE nst.NUM_TAB = '1' AND nst.NUM_SUB_TAB = TPEND.HEADER_STATUS "
	            + " ) STATUS_DESC, "
	            + " TPEND.HEADER_STATUS"
	            + " FROM AMLCFL_HEADERS_PEND TPEND ");

		try {

			if (dObj.getSmartSearchOpt() != null && dObj.getSmartSearchOpt().size() > 0) {
				int count = 1;
				for (SmartSearchVb data : dObj.getSmartSearchOpt()) {
					if (count == dObj.getSmartSearchOpt().size()) {
						data.setJoinType("");
					} else {
						if (!ValidationUtil.isValid(data.getJoinType()) && !("AND".equalsIgnoreCase(data.getJoinType())
								|| "OR".equalsIgnoreCase(data.getJoinType()))) {
							data.setJoinType("AND");
						}
					}
					String val = CommonUtils.criteriaBasedVal(data.getCriteria(), data.getValue());
					switch (data.getObject()) {
					case "referenceId":
						CommonUtils.addToQuerySearch(" upper(TAPPR.REFERENCE_ID) " + val, strBufApprove,data.getJoinType());
						CommonUtils.addToQuerySearch(" upper(TPEND.REFERENCE_ID) " + val, strBufPending,data.getJoinType());
						break;

					case "reportingSfiName":
						CommonUtils.addToQuerySearch(" upper(TAPPR.REPORTING_SFI_NAME) " + val, strBufApprove,data.getJoinType());
						CommonUtils.addToQuerySearch(" upper(TPEND.REFERENCE_ID) " + val, strBufPending,data.getJoinType());
						break;
						
					case "country":
						CommonUtils.addToQuerySearch(" upper(TAppr.COUNTRY) " + val, strBufApprove, data.getJoinType());
						CommonUtils.addToQuerySearch(" upper(TPEND.COUNTRY) " + val, strBufPending, data.getJoinType());
						break;

					case "leBook":
						CommonUtils.addToQuerySearch(" upper(TAPPR.LE_BOOK) " + val, strBufApprove,data.getJoinType());
						CommonUtils.addToQuerySearch(" upper(TPEND.LE_BOOK) " + val, strBufPending,data.getJoinType());
						break;

					case "referencePeriodFromDate":
						if(databaseType.equalsIgnoreCase("ORACLE")) {
							CommonUtils.addToQuerySearch(" TO_CHAR(TO_DATE(TAPPR.REFERENCE_PERIOD_FROM, 'MM'), 'MON') " + val, strBufApprove,data.getJoinType());
							CommonUtils.addToQuerySearch(" TO_CHAR(TO_DATE(TPEND.REFERENCE_PERIOD_FROM, 'MM'), 'MON') " + val, strBufPending,data.getJoinType());
						}else {
							CommonUtils.addToQuerySearch(" UPPER(FORMAT(CAST('1900-' + TAPPR.REFERENCE_PERIOD_FROM + '-01' AS DATETIME), 'MMM'))  " + val, strBufApprove,data.getJoinType());
							CommonUtils.addToQuerySearch(" UPPER(FORMAT(CAST('1900-' + TPEND.REFERENCE_PERIOD_FROM + '-01' AS DATETIME), 'MMM'))  " + val, strBufPending,data.getJoinType());
						}
						break;

					case "referencePeriodToDate":
						if(databaseType.equalsIgnoreCase("ORACLE")) {
							CommonUtils.addToQuerySearch(" TO_CHAR(TO_DATE(TAPPR.REFERENCE_PERIOD_TO, 'MM'), 'MON') " + val, strBufApprove,data.getJoinType());
							CommonUtils.addToQuerySearch(" TO_CHAR(TO_DATE(TPEND.REFERENCE_PERIOD_TO, 'MM'), 'MON') " + val, strBufPending,data.getJoinType());
						}else {
							CommonUtils.addToQuerySearch(" UPPER(FORMAT(CAST('1900-' + TAPPR.REFERENCE_PERIOD_TO + '-01' AS DATETIME), 'MMM'))  " + val, strBufApprove,data.getJoinType());
							CommonUtils.addToQuerySearch(" UPPER(FORMAT(CAST('1900-' + TPEND.REFERENCE_PERIOD_TO + '-01' AS DATETIME), 'MMM'))  " + val, strBufPending,data.getJoinType());
						}
						break;
						
						case "submissionDate":
							if(databaseType.equalsIgnoreCase("ORACLE")) {
								CommonUtils.addToQuerySearch(" TO_CHAR(TAPPR.SUBMISSION_DATE,'DD-MON-RRRR') " + val, strBufApprove,data.getJoinType());
								CommonUtils.addToQuerySearch(" TO_CHAR(TPEND.SUBMISSION_DATE,'DD-MON-RRRR') " + val, strBufPending,data.getJoinType());
							}else {
								CommonUtils.addToQuerySearch(" UPPER(Format(TAPPR.SUBMISSION_DATE, 'dd-MMM-yyyy')) " + val, strBufApprove,data.getJoinType());
								CommonUtils.addToQuerySearch(" UPPER(Format(TPEND.SUBMISSION_DATE, 'dd-MMM-yyyy')) " + val, strBufPending,data.getJoinType());
							}
						break;

					case "recordIndicatorDesc":
						CommonUtils.addToQuerySearch(" upper(TAPPR.RECORD_INDICATOR_DESC) " + val, strBufApprove,data.getJoinType());
						CommonUtils.addToQuerySearch(" upper(TPEND.RECORD_INDICATOR_DESC) " + val, strBufPending,data.getJoinType());
						break;

					case "statusDesc":
						CommonUtils.addToQuerySearch(" upper(TAPPR.STATUS_DESC) " + val, strBufApprove,data.getJoinType());
						CommonUtils.addToQuerySearch(" upper(TPEND.STATUS_DESC) " + val, strBufPending,data.getJoinType());
						break;
						
					default:
					}
					count++;
				}
			}
			String orderBy = " Order by DATE_LAST_MODIFIED DESC ";
			return getQueryPopupResults(dObj, strBufPending, strBufApprove, strWhereNotExists, orderBy, params);

		} catch (Exception ex) {

			ex.printStackTrace();
			logger.error(((strBufApprove == null) ? "strBufApprove is Null" : strBufApprove.toString()));
			if (params != null)
				for (int i = 0; i < params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;
		}

	}

	public List<AmlCflHeadersVb> getQueryResults(AmlCflHeadersVb vObject, int intStatus) {
		List<AmlCflHeadersVb> collTemp = null;
		String strQueryAppr = null;
		String strQueryPend = null;
		strQueryAppr = new String(" SELECT TAPPR.COUNTRY, " + " TAPPR.LE_BOOK, " + " TAPPR.REFERENCE_ID,"
				+ " TAPPR.REPORTING_SFI_NAME, "  + " TAPPR.REFERENCE_PERIOD_FROM AS REFERENCE_PERIOD_FROM, " + " TAPPR.REFERENCE_PERIOD_TO AS REFERENCE_PERIOD_TO, "
				+ dbFunctionFormats("TAPPR.SUBMISSION_DATE", "DATE_FORMAT", null)+" AS SUBMISSION_DATE, " + " TAPPR.MAKER_NAME, " + " TAPPR.MAKER_DEPARTMENT, "
				+ " TAPPR.MAKER_TITLE, " + " TAPPR.MAKER_EMAIL, " + " TAPPR.MAKER_PHONE, " + " TAPPR.MAKER_DESIGNATION, " + " TAPPR.VERIFIER_NAME, "
				+ " TAPPR.VERIFIER_TITLE, " + " TAPPR.VERIFIER_EMAIL, " + " TAPPR.VERIFIER_DESIGNATION, " +  " TAPPR.BOU_CONTACT_NUMBER, "
				+ " TAPPR.BOU_NAME, " + " TAPPR.BOU_TITLE, " + " TAPPR.BOU_PHONE, " + " TAPPR.BOU_EMAIL, " + " TAPPR.BOU_DESIGNATION, "
				+ " TAPPR.VERIFIER, " + " TAPPR.INTERNAL_STATUS, "  + dbFunctionFormats("TAPPR.DATE_LAST_MODIFIED", "DATETIME_FORMAT", null)+ " AS DATE_LAST_MODIFIED ," 
				+ dbFunctionFormats("TAPPR.DATE_CREATION", "DATETIME_FORMAT", null)+ " AS DATE_CREATION,"
				+ " TAPPR.MAKER , TAPPR.RECORD_INDICATOR_NT ,TAPPR.RECORD_INDICATOR ,TAPPR.HEADER_STATUS ,"
				+ " (SELECT NUM_SUBTAB_DESCRIPTION  FROM NUM_SUB_TAB nst WHERE NUM_TAB = '7' AND NUM_SUB_TAB  = TAPPR.RECORD_INDICATOR) RECORD_INDICATOR_DESC , "
				+ " (SELECT NUM_SUBTAB_DESCRIPTION  FROM NUM_SUB_TAB nst WHERE NUM_TAB = '1' AND NUM_SUB_TAB  = TAPPR.HEADER_STATUS) STATUS_DESC  "
				+ " FROM AMLCFL_HEADERS TAPPR WHERE" + " TAPPR.COUNTRY= ? AND "
				+ " TAPPR.LE_BOOK= ? AND " + " TAPPR.REFERENCE_ID= ? ");
		strQueryPend = new String(" SELECT TPEND.COUNTRY, " + " TPEND.LE_BOOK, " + " TPEND.REFERENCE_ID,"
				+ " TPEND.REPORTING_SFI_NAME, " + "TPEND.REFERENCE_PERIOD_FROM AS REFERENCE_PERIOD_FROM, " + " TPEND.REFERENCE_PERIOD_TO AS REFERENCE_PERIOD_TO, "
				+ dbFunctionFormats("TPEND.SUBMISSION_DATE", "DATE_FORMAT", null)+" AS SUBMISSION_DATE, "+ " TPEND.MAKER_NAME, " + " TPEND.MAKER_DEPARTMENT, "
				+ " TPEND.MAKER_TITLE, " + " TPEND.MAKER_EMAIL, " + " TPEND.MAKER_PHONE, " + " TPEND.MAKER_DESIGNATION, " + " TPEND.VERIFIER_NAME, "
				+ " TPEND.VERIFIER_TITLE, " + " TPEND.VERIFIER_EMAIL, " + " TPEND.VERIFIER_DESIGNATION, " + " TPEND.BOU_CONTACT_NUMBER, "
				+ " TPEND.BOU_NAME, " + " TPEND.BOU_TITLE, " + " TPEND.BOU_PHONE, " + " TPEND.BOU_EMAIL, " + " TPEND.BOU_DESIGNATION, "
				+ " TPEND.VERIFIER, " + " TPEND.INTERNAL_STATUS, " + dbFunctionFormats("TPEND.DATE_LAST_MODIFIED", "DATETIME_FORMAT", null)+ " AS DATE_LAST_MODIFIED ,"
				+ dbFunctionFormats("TPEND.DATE_CREATION", "DATETIME_FORMAT", null)+ " AS DATE_CREATION, "
				+ " TPEND.MAKER ,TPEND.RECORD_INDICATOR_NT ,TPEND.RECORD_INDICATOR , TPEND.HEADER_STATUS ,"
				+ " (SELECT NUM_SUBTAB_DESCRIPTION  FROM NUM_SUB_TAB nst WHERE NUM_TAB = '7' AND NUM_SUB_TAB  = TPEND.RECORD_INDICATOR) RECORD_INDICATOR_DESC , "
				+ " (SELECT NUM_SUBTAB_DESCRIPTION  FROM NUM_SUB_TAB nst WHERE NUM_TAB = '1' AND NUM_SUB_TAB  = TPEND.HEADER_STATUS) STATUS_DESC  "
				+ " FROM AMLCFL_HEADERS_PEND TPEND WHERE" + " TPEND.COUNTRY= ? AND "
				+ " TPEND.LE_BOOK= ? AND " + " TPEND.REFERENCE_ID= ? ");

		Object[] args = { vObject.getCountry(), vObject.getLeBook(), vObject.getReferenceId() };

		try {
			if (intStatus == 0) {
				logger.info("Executing approved query");
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(), args, getAmlcflHeaderMapper());
			} else {
				logger.info("Executing pending query");
				collTemp = getJdbcTemplate().query(strQueryPend.toString(), args, getAmlcflHeaderMapper());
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
	
	private int getMaxSequence(){
	    //StringBuffer strBufApprove = new StringBuffer("Select MAX(TAppr.REFERENCE_ID) From AMLCFL_HEADERS TAppr ");
		StringBuffer strBufApprove = new StringBuffer (" SELECT MAX(TO_NUMBER(REGEXP_SUBSTR(REFERENCE_ID, '\\d+'))) AS max_number "
				+" FROM (SELECT REFERENCE_ID FROM AMLCFL_HEADERS "
				+" UNION "
				+" SELECT REFERENCE_ID FROM AMLCFL_HEADERS_PEND) T1 "
				+" WHERE REFERENCE_ID IS NOT NULL ");
	    try{
	      int max = getJdbcTemplate().queryForObject(strBufApprove.toString(), Integer.class);
	      if(max <= 0)
	        max = 1;
	      else
	        max++;
	      return max;
	    }catch(Exception ex){
//	      ex.printStackTrace();
	      return 1;
	    }
	  }

	protected int doInsertionAppr(AmlCflHeadersVb vObject) {
		String submissionDate = "?,";
		if(databaseType.equalsIgnoreCase("ORACLE")) {
			submissionDate = "TO_DATE(?,'DD-Mon-RRRR HH24:MI:SS'),";
		}
		try {
			String query = " INSERT INTO AMLCFL_HEADERS ( " + " COUNTRY, " + " LE_BOOK, " + " REFERENCE_ID, "
					+ " REPORTING_SFI_NAME, " + " REFERENCE_PERIOD_FROM, " + " REFERENCE_PERIOD_TO, " + " SUBMISSION_DATE, "
					+ " MAKER_NAME, " + " MAKER_DEPARTMENT, " + " MAKER_TITLE, " + " MAKER_EMAIL, " + " MAKER_PHONE, " + " MAKER_DESIGNATION, "
					+ " VERIFIER_NAME, " + " VERIFIER_TITLE, " + " VERIFIER_EMAIL, " + " VERIFIER_DESIGNATION, " + " BOU_CONTACT_NUMBER, "
					+ " BOU_NAME, " + " BOU_TITLE, " + " BOU_PHONE, " + " BOU_EMAIL, " + " BOU_DESIGNATION, " + " VERIFIER, " + " MAKER, "
					+ " INTERNAL_STATUS, " + " RECORD_INDICATOR ," +" DATE_LAST_MODIFIED, " + " DATE_CREATION "
					+ " ) VALUES (?,?,?,?,?,?,"+submissionDate+"?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,"
					+ getDbFunction("SYSDATE") + "," + getDbFunction("SYSDATE") + ") ";

			Object[] args = { vObject.getCountry(), vObject.getLeBook(), vObject.getReferenceId(),
					vObject.getReportingSfiName(), vObject.getReferencePeriodFromDate(), vObject.getReferencePeriodToDate(),
					vObject.getSubmissionDate(), vObject.getMakerName(), vObject.getMakerDepartment(),
					vObject.getMakerTitle(), vObject.getMakerEmail(), vObject.getMakerPhone(), vObject.getMakerDesignation(),vObject.getVerifierName(),
					vObject.getVerifierTitle(), vObject.getVerifierEmail(), vObject.getVerifierDesignation(), vObject.getBouContactNumber(),
					vObject.getBouName(), vObject.getBouTitle(), vObject.getBouPhone(), vObject.getBouEmail(), vObject.getBouDesignation(),
					vObject.getVerifier(), vObject.getMaker() ,vObject.getInternalStatus() , vObject.getRecordIndicator()};

			return getJdbcTemplate().update(query, args);

		}catch(Exception e) {
			e.printStackTrace();
			return 0;
		}
	}
	
	protected int doInsertionPend(AmlCflHeadersVb vObject) {
		
		
		String referencePeriodFrom = "?,";
		String referencePeriodTo = "?,";
		String submissionDate = "?,";
		
		if(databaseType.equalsIgnoreCase("ORACLE")) {
			referencePeriodFrom = "TO_DATE(?,'DD-Mon-RRRR HH24:MI:SS'),";
			referencePeriodTo = "TO_DATE(?,'DD-Mon-RRRR HH24:MI:SS'),";
			submissionDate = "TO_DATE(?,'DD-Mon-RRRR HH24:MI:SS'),";
		}
		
		try {
			String query = " INSERT INTO AMLCFL_HEADERS_PEND ( " + " COUNTRY, " + " LE_BOOK, " + " REFERENCE_ID, "
					+ " REPORTING_SFI_NAME, " + " REFERENCE_PERIOD_FROM, " + " REFERENCE_PERIOD_TO, " + " SUBMISSION_DATE, "
					+ " MAKER_NAME, " + " MAKER_DEPARTMENT, " + " MAKER_TITLE, " + " MAKER_EMAIL, " + " MAKER_PHONE, " + " MAKER_DESIGNATION, "
					+ " VERIFIER_NAME, " + " VERIFIER_TITLE, " + " VERIFIER_EMAIL, " + " VERIFIER_DESIGNATION, " + " BOU_CONTACT_NUMBER, "
					+ " BOU_NAME, " + " BOU_TITLE, " + " BOU_PHONE, " + " BOU_EMAIL, " + " BOU_DESIGNATION, " + " VERIFIER, " + " MAKER, "
					+ " INTERNAL_STATUS, " + " RECORD_INDICATOR ," +" DATE_LAST_MODIFIED, " + " DATE_CREATION "
					+ " ) VALUES (?,?,?,?,?,?,"+submissionDate+"?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,"
					+ getDbFunction("SYSDATE") + "," + getDbFunction("SYSDATE") + ") ";
			
			Object[] args = { vObject.getCountry(), vObject.getLeBook(), vObject.getReferenceId(),
					vObject.getReportingSfiName(), vObject.getReferencePeriodFromDate(), vObject.getReferencePeriodToDate(),
					vObject.getSubmissionDate(), vObject.getMakerName(), vObject.getMakerDepartment(),
					vObject.getMakerTitle(), vObject.getMakerEmail(), vObject.getMakerPhone(),vObject.getMakerDesignation(), vObject.getVerifierName(),
					vObject.getVerifierTitle(), vObject.getVerifierEmail(), vObject.getVerifierDesignation(), vObject.getBouContactNumber(),
					vObject.getBouName(), vObject.getBouTitle(), vObject.getBouPhone(), vObject.getBouEmail(), vObject.getBouDesignation(),
					vObject.getVerifier(), vObject.getMaker() ,vObject.getInternalStatus() , vObject.getRecordIndicator()};

			return getJdbcTemplate().update(query, args);

		}catch(Exception e) {
			e.printStackTrace();
			return 0;
		}

		
	}

	protected int doInsertionPendDc(AmlCflHeadersVb vObject) {
		
		String referencePeriodFrom = "?,";
		String referencePeriodTo = "?,";
		String submissionDate = "?,";
		String dateCreated = "?";
		
		if(databaseType.equalsIgnoreCase("ORACLE")) {
			referencePeriodFrom = "TO_DATE(?,'DD-Mon-RRRR HH24:MI:SS'),";
			referencePeriodTo = "TO_DATE(?,'DD-Mon-RRRR HH24:MI:SS'),";
			submissionDate = "TO_DATE(?,'DD-Mon-RRRR HH24:MI:SS'),";
			dateCreated = "TO_DATE(?,'DD-Mon-RRRR HH24:MI:SS')";
		}
		
		
		try {
			String query = " INSERT INTO AMLCFL_HEADERS_PEND ( " + " COUNTRY, " + " LE_BOOK, " + " REFERENCE_ID, "
					+ " REPORTING_SFI_NAME, " + " REFERENCE_PERIOD_FROM, " + " REFERENCE_PERIOD_TO, " + " SUBMISSION_DATE, "
					+ " MAKER_NAME, " + " MAKER_DEPARTMENT, " + " MAKER_TITLE, " + " MAKER_EMAIL, " + " MAKER_PHONE, " + " MAKER_DESIGNATION, "
					+ " VERIFIER_NAME, " + " VERIFIER_TITLE, " + " VERIFIER_EMAIL, " + " VERIFIER_DESIGNATION, " + " BOU_CONTACT_NUMBER, "
					+ " BOU_NAME, " + " BOU_TITLE, " + " BOU_PHONE, " + " BOU_EMAIL, " + " BOU_DESIGNATION, " + " VERIFIER, "  + " MAKER, "
					+ " INTERNAL_STATUS, "  + " RECORD_INDICATOR ," + " DATE_LAST_MODIFIED, " + " DATE_CREATION "
					+ " ) VALUES (?,?,?,?,"+referencePeriodFrom+referencePeriodTo+submissionDate+"?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,"
					+ getDbFunction("SYSDATE") + ","+dateCreated+") ";

			Object[] args = { vObject.getCountry(), vObject.getLeBook(), vObject.getReferenceId(),
					vObject.getReportingSfiName(), vObject.getReferencePeriodFromDate(), vObject.getReferencePeriodToDate(),
					vObject.getSubmissionDate(), vObject.getMakerName(), vObject.getMakerDepartment(),
					vObject.getMakerTitle(), vObject.getMakerEmail(), vObject.getMakerPhone(), vObject.getMakerDesignation(), vObject.getVerifierName(),
					vObject.getVerifierTitle(), vObject.getVerifierEmail(), vObject.getVerifierDesignation(), vObject.getBouContactNumber(),
					vObject.getBouName(), vObject.getBouTitle(), vObject.getBouPhone(), vObject.getBouEmail(), vObject.getBouDesignation(),
					vObject.getVerifier(), vObject.getMaker(), vObject.getInternalStatus() , vObject.getRecordIndicator() ,vObject.getDateCreation(), };

			return getJdbcTemplate().update(query, args);
		}catch(Exception e) {
			e.printStackTrace();
			return 0;
		}

		

	}

	protected int doDeleteAppr(AmlCflHeadersVb vObject) {
		String query = "DELETE FROM AMLCFL_HEADERS  WHERE " + " COUNTRY= ? AND " + " LE_BOOK= ? AND "
				+ " REFERENCE_ID= ? ";
		Object[] args = { vObject.getCountry(), vObject.getLeBook(), vObject.getReferenceId() };
		return getJdbcTemplate().update(query, args);
	}

	protected int doDeletePend(AmlCflHeadersVb vObject) {
		String query = "DELETE FROM AMLCFL_HEADERS_PEND  WHERE " + " COUNTRY= ? AND " + " LE_BOOK= ? AND "
				+ " REFERENCE_ID= ? ";
		Object[] args = { vObject.getCountry(), vObject.getLeBook(), vObject.getReferenceId() };
		return getJdbcTemplate().update(query, args);
	}

	public ExceptionCode doInsertRecordForNonTrans(AmlCflHeadersVb vObject) throws RuntimeCustomException {
		List<AmlCflHeadersVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strCurrentOperation = Constants.ADD;
		strApproveOperation = Constants.ADD;
		setServiceDefaults();

		collTemp = selectApprovedRecord(vObject);
		if (collTemp != null && collTemp.size() > 0) {
			int activeStatus = collTemp.get(0).getHeaderStatus();
			if (activeStatus == Constants.STATUS_ZERO) {
				logger.error("!!");
				exceptionCode = getResultObject(Constants.DUPLICATE_KEY_INSERTION);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}

		collTemp = doSelectPendingRecord(vObject);
		if (collTemp != null && collTemp.size() > 0) {
			logger.error("!!");
			exceptionCode = getResultObject(Constants.DUPLICATE_KEY_INSERTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		vObject.setRecordIndicator(Constants.STATUS_INSERT);
		vObject.setHeaderStatus(Constants.STATUS_ZERO);
		vObject.setMaker(intCurrentUserId);
		vObject.setVerifier(0);
		vObject.setReferenceId(String.valueOf(getMaxSequence()));

		retVal = doInsertionPend(vObject);
		if (retVal != Constants.SUCCESSFUL_OPERATION) {
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		} else {
			exceptionCode = getResultObject(Constants.SUCCESSFUL_OPERATION);
		}

		List<AmlCflDetailsVb> amlCflDetailsLst = vObject.getAlmCflDetailsList();
		List<AmlCflQuestionairesVb> amlCflQuestionairesLst = vObject.getAmlCflQuestionairesList();
		List<AmlCflCategoriesVb> amlCflCategoriesLst = vObject.getAmlCflCategoriesList();

		for (AmlCflDetailsVb amlcfldDetailVb : amlCflDetailsLst) {
			amlcfldDetailVb.setReferenceId(vObject.getReferenceId());
			exceptionCode = amlCflDetailsDao.doInsertRecordForNonTrans(amlcfldDetailVb);
		}

		/*
		 * for (AmlcflQuestionairesVb amlcflQuestionairesVb : amlcflQuestionairesLst) {
		 * exceptionCode =
		 * amlcflQuestionairesDao.doInsertRecordForNonTrans(amlcflQuestionairesVb); }
		 * 
		 * for (AmlcflCategoriesVb AmlcflCategoriesVb : amlcflCategoriesLst) {
		 * exceptionCode =
		 * amlcftCategoriesDao.doInsertRecordForNonTrans(AmlcflCategoriesVb); }
		 */

		exceptionCode = getResultObject(Constants.SUCCESSFUL_OPERATION);
		return exceptionCode;
	}
	
	
	
	
	

	public ExceptionCode doInsertApprRecordForNonTrans(AmlCflHeadersVb vObject) throws RuntimeCustomException {
		List<AmlCflHeadersVb> collTemp = null;
		List<AmlCflDetailsVb> collTempDetails = null;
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
		vObject.setHeaderStatus(Constants.STATUS_ZERO);
		vObject.setMaker(intCurrentUserId);
		vObject.setVerifier(intCurrentUserId);

		retVal = doInsertionAppr(vObject);

		if (retVal != Constants.SUCCESSFUL_OPERATION) {
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		} else {
			exceptionCode = getResultObject(Constants.SUCCESSFUL_OPERATION);
		}
		
		try {
			if (vObject.getAlmCflDetailsList() != null && vObject.getAlmCflDetailsList().size() > 0) {
				for (AmlCflDetailsVb amlcflDetailsVb : vObject.getAlmCflDetailsList()) {
					amlcflDetailsVb.setReferenceId(vObject.getReferenceId());
					amlcflDetailsVb.setRecordIndicator(vObject.getRecordIndicator());
					amlcflDetailsVb.setDetailStatus(vObject.getHeaderStatus());
					int approveCnt = amlCflDetailsDao.doInsertionAppr(amlcflDetailsVb);
				}
			} else {
				exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
				exceptionCode.setErrorMsg("Assessment Object is NULL");
				throw buildRuntimeCustomException(exceptionCode);
			}
		} catch (Exception e) {
			logger.error("Error in Add.", e);
			logger.error(((vObject == null) ? "vObject is Null" : vObject.toString()));
			strErrorDesc = e.getMessage();
			throw buildRuntimeCustomException(exceptionCode);
		}
		
		exceptionCode = writeAuditLog(vObject, null);
		if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION) {
			exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
			throw buildRuntimeCustomException(exceptionCode);
		}
		return exceptionCode;
	}
	

	
	public List<AmlCflQuestionairesVb> getAssessmentList(String categoryId) {
		try {
			String sqlquery = "select Country,LE_Book,Category_Id,Assessment_ID,Assessment_Description "
					+ " from AMLCFL_QUESTIONAIRES where Detail_Status = 0 and Category_ID= ? ";

			Object args[] = { categoryId };
			return getJdbcTemplate().query(sqlquery, args, getAssessMapper());
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	
	public List<com.vision.vb.AmlCflDetailsVb> getCategoryQuestionList(AmlCflDetailsVb vObject) {
		
	    List<AmlCflDetailsVb> collTempDetails = null;
		String sqlQueryQustion = "SELECT Country, LE_Book, Category_Id, Assessment_ID, Assessment_Description,AVARAGE_FLAG " +
	                        " FROM AMLCFL_QUESTIONAIRES WHERE Detail_Status = 0 AND Category_ID = ? ";
	    if (StringUtils.isEmpty(vObject.getReferenceId())) {
	        try {
	            Object args1[] = {vObject.getCategoryId()};
	            return getJdbcTemplate().query(sqlQueryQustion, args1, getAssessMapper());
	        } catch (Exception e) {
	            e.printStackTrace();
	            return null;
	        }
	    } else {
	        try {
	        	String sqlquery = "";
	    		if(databaseType.equalsIgnoreCase("ORACLE")) {
	    			sqlquery = "SELECT DETAIL.COUNTRY, DETAIL.LE_BOOK, DETAIL.REFERENCE_ID, DETAIL.CATEGORY_ID, " +
		                    " DETAIL.ASSESSMENT_ID, DETAIL.SFI_DESCRIPTION, DETAIL.ASSESS_FLAG, DETAIL.SFI_RATING, " +
		                    " Q.AVARAGE_FLAG, Q.ASSESSMENT_DESCRIPTION FROM " +
		                    " (SELECT COUNTRY, LE_BOOK, REFERENCE_ID, CATEGORY_ID, ASSESSMENT_ID, SFI_DESCRIPTION, " +
		                    " ASSESS_FLAG, SFI_RATING FROM AMLCFL_DETAILS " +
		                    " UNION " +
		                    " SELECT COUNTRY, LE_BOOK, REFERENCE_ID, CATEGORY_ID, ASSESSMENT_ID, SFI_DESCRIPTION, " +
		                    " ASSESS_FLAG, SFI_RATING FROM AMLCFL_DETAILS_PEND) DETAIL " +
		                    " JOIN AMLCFL_QUESTIONAIRES Q ON DETAIL.CATEGORY_ID = Q.CATEGORY_ID AND " +
		                    " DETAIL.ASSESSMENT_ID = Q.ASSESSMENT_ID " +
		                    " WHERE DETAIL.COUNTRY = ? AND DETAIL.LE_BOOK = ? AND DETAIL.REFERENCE_ID = ? " +
		                    " AND DETAIL.CATEGORY_ID = ? ";	
	    		}else {
	    			  sqlquery = "SELECT DETAIL.COUNTRY, DETAIL.LE_BOOK, DETAIL.REFERENCE_ID, DETAIL.CATEGORY_ID, " +
	  	                    " DETAIL.ASSESSMENT_ID, DETAIL.SFI_DESCRIPTION, DETAIL.ASSESS_FLAG, LTRIM(RTRIM(STR(DETAIL.SFI_RATING))) AS SFI_RATING, " +
	  	                    " Q.AVARAGE_FLAG, Q.ASSESSMENT_DESCRIPTION FROM " +
	  	                    " (SELECT COUNTRY, LE_BOOK, REFERENCE_ID, CATEGORY_ID, ASSESSMENT_ID, SFI_DESCRIPTION, " +
	  	                    " ASSESS_FLAG, SFI_RATING FROM AMLCFL_DETAILS " +
	  	                    " UNION " +
	  	                    " SELECT COUNTRY, LE_BOOK, REFERENCE_ID, CATEGORY_ID, ASSESSMENT_ID, SFI_DESCRIPTION, " +
	  	                    " ASSESS_FLAG, SFI_RATING FROM AMLCFL_DETAILS_PEND) DETAIL " +
	  	                    " JOIN AMLCFL_QUESTIONAIRES Q ON DETAIL.CATEGORY_ID = Q.CATEGORY_ID AND " +
	  	                    " DETAIL.ASSESSMENT_ID = Q.ASSESSMENT_ID " +
	  	                    " WHERE DETAIL.COUNTRY = ? AND DETAIL.LE_BOOK = ? AND DETAIL.REFERENCE_ID = ? " +
	  	                    " AND DETAIL.CATEGORY_ID = ? ";
	    		}
	           
	            
	            Object args[] = {vObject.getCountry(), vObject.getLeBook(),
	                    vObject.getReferenceId(), vObject.getCategoryId()};

	            collTempDetails = getJdbcTemplate().query(sqlquery, args, getCategoryMapper());
	           
	            if (collTempDetails == null || collTempDetails.isEmpty()) {
	                Object args2[] = {vObject.getCategoryId()};
	                return getJdbcTemplate().query(sqlQueryQustion, args2, getAssessMapper());
	            } else {
	                return collTempDetails;
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	            return null;
	        }
	    }
	}
	
	protected RowMapper getAssessMapper() {
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AmlCflQuestionairesVb vObject = new AmlCflQuestionairesVb();
				vObject.setCountry(rs.getString("Country"));
				vObject.setLeBook(rs.getString("LE_Book"));
				vObject.setCategoryId(rs.getString("Category_Id"));
				vObject.setAssessmentId(rs.getString("Assessment_ID"));
				vObject.setAssessmentDescription(rs.getString("Assessment_Description"));
				vObject.setAvarageFlag(rs.getString("AVARAGE_FLAG"));
				return vObject;
			}
		};
		return mapper;
	}

	
	protected RowMapper getCategoryMapper() {
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AmlCflDetailsVb vObject = new AmlCflDetailsVb();
				vObject.setCountry(rs.getString("COUNTRY"));
				vObject.setLeBook(rs.getString("LE_BOOK"));
				vObject.setReferenceId(rs.getString("REFERENCE_ID"));
				vObject.setCategoryId(rs.getString("CATEGORY_ID"));
				vObject.setAssessmentId(rs.getString("ASSESSMENT_ID"));
				vObject.setSfiDescription(rs.getString("SFI_DESCRIPTION"));
				vObject.setAssessFlag(rs.getString("ASSESS_FLAG"));
				vObject.setSfiRating(rs.getString("SFI_RATING").equals("0") ? "":rs.getString("SFI_RATING"));
				vObject.setAvarageFlag(rs.getString("AVARAGE_FLAG"));
				vObject.setAssessmentDescription(rs.getString("ASSESSMENT_DESCRIPTION"));
				return vObject;
			}
		};
		return mapper;
	}
	
	protected RowMapper getCategoryMapperQustion() {
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AmlCflDetailsVb vObject = new AmlCflDetailsVb();
				vObject.setCountry(rs.getString("COUNTRY"));
				vObject.setLeBook(rs.getString("LE_BOOK"));
				vObject.setCategoryId(rs.getString("CATEGORY_ID"));
				vObject.setAssessmentId(rs.getString("ASSESSMENT_ID"));
				vObject.setAssessmentDescription(rs.getString("ASSESSMENT_DESCRIPTION"));
				return vObject;
			}
		};
		return mapper;
	}
	
	public int doUpdateAppr(AmlCflHeadersVb vObject) {
		String submissionDate = "?,";
		if(databaseType.equalsIgnoreCase("ORACLE")) {
			submissionDate = "TO_DATE(?,'DD-Mon-RRRR HH24:MI:SS'),";
		}
		try {
			String query =  " UPDATE AMLCFL_HEADERS "
					+" SET "
					+" REPORTING_SFI_NAME = ?, "
					+" REFERENCE_PERIOD_FROM = ?, "
					+" REFERENCE_PERIOD_TO = ?, "
					+" SUBMISSION_DATE =  "+submissionDate
					+" MAKER_NAME = ?, "
					+" MAKER_DEPARTMENT = ?, "
					+" MAKER_TITLE = ?, "
					+" MAKER_EMAIL = ?, "
					+" MAKER_PHONE = ?, "
					+" MAKER_DESIGNATION = ?, "
					+" VERIFIER_NAME = ?, "
					+" VERIFIER_TITLE = ?, "
					+" VERIFIER_EMAIL = ?, "
					+" VERIFIER_DESIGNATION = ?, "
					+" BOU_CONTACT_NUMBER = ?, "
					+" BOU_NAME = ?, "
					+" BOU_TITLE = ?, "
					+" BOU_PHONE = ?, "
					+" BOU_EMAIL = ?, "
					+" BOU_DESIGNATION = ?, "
					+" HEADER_STATUS_NT = ?, "
					+" HEADER_STATUS = ?, "
					+" RECORD_INDICATOR = ?, "
					+" MAKER = ?, "
					+" VERIFIER = ?, "
					+" INTERNAL_STATUS = ?, "
					+" DATE_LAST_MODIFIED = "+getDbFunction("SYSDATE")
					+" WHERE COUNTRY = ? AND LE_BOOK = ? AND REFERENCE_ID = ? ";
			Object args[] = { vObject.getReportingSfiName(), vObject.getReferencePeriodFromDate(),
					vObject.getReferencePeriodToDate(), vObject.getSubmissionDate(), vObject.getMakerName(),
					vObject.getMakerDepartment(), vObject.getMakerTitle(), vObject.getMakerEmail(), vObject.getMakerPhone(), vObject.getMakerDesignation(),
					vObject.getVerifierName(), vObject.getVerifierTitle(), vObject.getVerifierEmail(), vObject.getVerifierDesignation(),
					vObject.getBouContactNumber(), vObject.getBouName(), vObject.getBouTitle(), vObject.getBouPhone(),
					vObject.getBouEmail(), vObject.getBouDesignation(), vObject.getHeaderStatusNt(),vObject.getHeaderStatus(),vObject.getRecordIndicator(),vObject.getMaker(),
					vObject.getVerifier(),vObject.getInternalStatus(),  vObject.getCountry(),
					vObject.getLeBook(), vObject.getReferenceId() };
			return getJdbcTemplate().update(query, args);
		}catch(Exception e) {
			e.printStackTrace();
			return 0;
		}
		
	}

	@Override
	protected int doUpdatePend(AmlCflHeadersVb vObject) {
		String submissionDate = "?,";
		if(databaseType.equalsIgnoreCase("ORACLE")) {
			submissionDate = "TO_DATE(?,'DD-Mon-RRRR HH24:MI:SS'),";
		}
		String query = " UPDATE AMLCFL_HEADERS_PEND "
				+" SET "
				+" REPORTING_SFI_NAME = ?, "
				+" REFERENCE_PERIOD_FROM = ?, "
				+" REFERENCE_PERIOD_TO = ?, "
				+" SUBMISSION_DATE =  " +submissionDate
				+" MAKER_NAME = ?, "
				+" MAKER_DEPARTMENT = ?, "
				+" MAKER_TITLE = ?, "
				+" MAKER_EMAIL = ?, "
				+" MAKER_PHONE = ?, "
				+" MAKER_DESIGNATION = ?, "
				+" VERIFIER_NAME = ?, "
				+" VERIFIER_TITLE = ?, "
				+" VERIFIER_EMAIL = ?, "
				+" VERIFIER_DESIGNATION = ?, "
				+" BOU_CONTACT_NUMBER = ?, "
				+" BOU_NAME = ?, "
				+" BOU_TITLE = ?, "
				+" BOU_PHONE = ?, "
				+" BOU_EMAIL = ?, "
				+" BOU_DESIGNATION = ?, "
				+" HEADER_STATUS_NT = ?, "
				+" HEADER_STATUS = ?, "
				+" RECORD_INDICATOR = ?, "
				+" MAKER = ?, "
				+" VERIFIER = ?, "
				+" INTERNAL_STATUS = ?, "
				+" DATE_LAST_MODIFIED = "+getDbFunction("SYSDATE")
				+" WHERE COUNTRY = ? AND LE_BOOK = ? AND REFERENCE_ID = ? ";

		Object args[] = { vObject.getReportingSfiName(), vObject.getReferencePeriodFromDate(),
				vObject.getReferencePeriodToDate(), vObject.getSubmissionDate(), vObject.getMakerName(),
				vObject.getMakerDepartment(), vObject.getMakerTitle(), vObject.getMakerEmail(), vObject.getMakerPhone(), vObject.getMakerDesignation(),
				vObject.getVerifierName(), vObject.getVerifierTitle(), vObject.getVerifierEmail(), vObject.getVerifierDesignation(),
				vObject.getBouContactNumber(), vObject.getBouName(), vObject.getBouTitle(), vObject.getBouPhone(),
				vObject.getBouEmail(), vObject.getBouDesignation(), vObject.getHeaderStatusNt(),vObject.getHeaderStatus(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(),vObject.getInternalStatus(),  vObject.getCountry(),
				vObject.getLeBook(), vObject.getReferenceId() };
		try {
			return getJdbcTemplate().update(query, args);
		}catch (Exception e) {
			e.printStackTrace();
			return 0;
		}
	}

	@SuppressWarnings("unused")
	public ExceptionCode doUpdateApprRecordForNonTrans(AmlCflHeadersVb vObject) throws RuntimeCustomException {
		List<AmlCflHeadersVb> collTemp = null;
		AmlCflHeadersVb vObjectlocal = null;
		AmlCflDetailsVb collTempDetailsResult = null;
		List<AmlCflDetailsVb> collTempDetails = null;
		ExceptionCode exceptionCode = null;
		strApproveOperation = Constants.MODIFY;
		strErrorDesc = "";
		strCurrentOperation = Constants.MODIFY;
		setServiceDefaults();
		vObject.setMaker(getIntCurrentUserId());
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null) {
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		vObjectlocal = ((ArrayList<AmlCflHeadersVb>) collTemp).get(0);
		if (collTemp.size() == 0) {
			exceptionCode = getResultObject(Constants.ATTEMPT_TO_MODIFY_UNEXISTING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);
		}
		vObject.setRecordIndicator(Constants.STATUS_ZERO);
		vObject.setVerifier(getIntCurrentUserId());
		vObject.setDateCreation(vObjectlocal.getDateCreation());
		retVal = doUpdateAppr(vObject);
		if (retVal != Constants.SUCCESSFUL_OPERATION) {
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		} else {
			exceptionCode = getResultObject(Constants.SUCCESSFUL_OPERATION);
		}
		collTempDetailsResult = new AmlCflDetailsVb();
		collTempDetailsResult.setCountry(vObject.getCountry());
		collTempDetailsResult.setLeBook(vObject.getLeBook());
		collTempDetailsResult.setReferenceId(vObject.getReferenceId());
		collTempDetails = amlCflDetailsDao.selectApprovedRecord(collTempDetailsResult);
		for (int ctr = 0;ctr < vObject.getAlmCflDetailsList().size();ctr++) {
			AmlCflDetailsVb amlCflDetailsVb = vObject.getAlmCflDetailsList().get(ctr);
			if(ctr == 0)
				amlCflDetailsDao.doDeleteAppr(amlCflDetailsVb);
			amlCflDetailsVb.setRecordIndicator(vObject.getRecordIndicator());
			amlCflDetailsVb.setDetailStatus(vObject.getHeaderStatus());
			exceptionCode = amlCflDetailsDao.insertDetailRecord(amlCflDetailsVb);
		}
		if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION) {
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		} else {
			exceptionCode = getResultObject(Constants.SUCCESSFUL_OPERATION);
		}
		String systemDate = getSystemDate();
		vObject.setDateLastModified(systemDate);
		exceptionCode = writeAuditLog(vObject, vObjectlocal);
		if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION) {
			exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
			throw buildRuntimeCustomException(exceptionCode);
		}
		exceptionCode = getResultObject(Constants.SUCCESSFUL_OPERATION);
		return exceptionCode;
	}

	

	public ExceptionCode doUpdateRecordForNonTrans(AmlCflHeadersVb vObject) throws RuntimeCustomException {
		List<AmlCflHeadersVb> collTemp = null;
		AmlCflHeadersVb vObjectlocal = null;
		ExceptionCode exceptionCode = null;
		strApproveOperation = Constants.MODIFY;
		strErrorDesc = "";
		strCurrentOperation = Constants.MODIFY;
		setServiceDefaults();
		
		vObject.setMaker(getIntCurrentUserId());
		collTemp = doSelectPendingRecord(vObject);
		if (collTemp == null) {
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if (collTemp.size() > 0) {
			vObjectlocal = ((ArrayList<AmlCflHeadersVb>) collTemp).get(0);
			vObject.setDateCreation(vObjectlocal.getDateCreation());

			if (vObjectlocal.getRecordIndicator() == Constants.STATUS_INSERT) {
				vObject.setVerifier(0);
				vObject.setRecordIndicator(Constants.STATUS_INSERT);
				retVal = doUpdatePend(vObject);
			} else {
				vObject.setVerifier(0);
				vObject.setRecordIndicator(Constants.STATUS_UPDATE);
				retVal =  doUpdatePend(vObject);
			}
			if (retVal != Constants.SUCCESSFUL_OPERATION) {
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
			
			
			for (AmlCflDetailsVb amlcflDetailsVb : vObject.getAlmCflDetailsList()) {
				amlcflDetailsVb.setCountry(vObject.getCountry());
				amlcflDetailsVb.setLeBook(vObject.getLeBook());
				exceptionCode = amlCflDetailsDao.deleteAndInsertPendFilter(amlcflDetailsVb);
			}
			
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION) {
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		} else {
			collTemp = null;
			collTemp = selectApprovedRecord(vObject);

			if (collTemp == null) {
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			// Even if record is not there in Appr. table reject the record
			if (collTemp.size() == 0) {
				exceptionCode = getResultObject(Constants.ATTEMPT_TO_MODIFY_UNEXISTING_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
			// This is required for Audit Trail.
			if (collTemp.size() > 0) {
				vObjectlocal = ((ArrayList<AmlCflHeadersVb>) collTemp).get(0);
				vObject.setDateCreation(vObjectlocal.getDateCreation());
			}
			vObject.setDateCreation(vObjectlocal.getDateCreation());
			// Record is there in approved, but not in pending. So add it to pending
			vObject.setVerifier(0);
			vObject.setRecordIndicator(Constants.STATUS_UPDATE);
//			retVal = doInsertionPendTemplateConfigHeadersDc(vObject);
//			if (retVal != Constants.SUCCESSFUL_OPERATION) {
//				exceptionCode = getResultObject(retVal);
//				throw buildRuntimeCustomException(exceptionCode);
//			}
			

			for (AmlCflDetailsVb amlcflDetailsVb : vObject.getAlmCflDetailsList()) {
				amlcflDetailsVb.setCountry(vObject.getCountry());
				amlcflDetailsVb.setLeBook(vObject.getLeBook());
				exceptionCode = amlCflDetailsDao.deleteAndInsertPendFilter(amlcflDetailsVb);
			}
			
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION) {
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}
	}

	
	
	
	
	
	
	
	
	
	public ExceptionCode doApproveRecord(AmlCflHeadersVb vObject, boolean staticDelete) throws RuntimeCustomException {
		AmlCflHeadersVb oldContents = null;
		AmlCflHeadersVb vObjectlocal = null;
		List<AmlCflHeadersVb> collTemp = null;
		List<AmlCflDetailsVb> collTempDeatils = null;
		  
		//List<TemplateMappingVb> collTempMapping = null;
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
			collTemp = doSelectPendingRecord(vObject);
			if (collTemp == null) {
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}

			if (collTemp.size() == 0) {
				exceptionCode = getResultObject(Constants.NO_SUCH_PENDING_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}

			vObjectlocal = ((ArrayList<AmlCflHeadersVb>) collTemp).get(0);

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
				oldContents = ((ArrayList<AmlCflHeadersVb>) collTemp).get(0);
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
			} else {
				
				
					
					collTempDeatils = vObject.getAlmCflDetailsList();
					AmlCflDetailsVb amlcflDetailsVb = new AmlCflDetailsVb();
					amlcflDetailsVb.setCountry(vObject.getCountry());
					amlcflDetailsVb.setLeBook(vObject.getLeBook());
					amlcflDetailsVb.setReferenceId(vObject.getReferenceId());
					collTempDeatils = amlCflDetailsDao.getQueryResults(amlcflDetailsVb, Constants.STATUS_PENDING);
				
					
				if (collTempDeatils != null && collTempDeatils.size() > 0) {
					for ( AmlCflDetailsVb amlcflDetailsVbinsert : collTempDeatils) {
						exceptionCode = amlCflDetailsDao.doApproveRecord(amlcflDetailsVbinsert, staticDelete);
					}
				}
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
	public ExceptionCode doRejectRecord(AmlCflHeadersVb vObject) throws RuntimeCustomException {
		AmlCflHeadersVb amlcflHeadersVb = null;
		List<AmlCflHeadersVb> collTemp = null;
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
			amlcflHeadersVb = ((ArrayList<AmlCflHeadersVb>) collTemp).get(0);
			retVal = deletePendingRecord(vObject);

			List<AmlCflDetailsVb> collTempMapping = new ArrayList<>();
			if (vObject.getAlmCflDetailsList() != null && !vObject.getAlmCflDetailsList().isEmpty())
				collTempMapping = vObject.getAlmCflDetailsList();
			else {

				AmlCflDetailsVb amlcflDetailsVb = new AmlCflDetailsVb();
	
				
				amlcflDetailsVb.setCountry(vObject.getCountry());
				amlcflDetailsVb.setLeBook(vObject.getLeBook());
				amlcflDetailsVb.setReferenceId(vObject.getReferenceId());
				amlcflDetailsVb.setCategoryId(vObject.getCategoryId());
				amlcflDetailsVb.setAssessmentId(vObject.getAssessmentId());
				
				collTempDeatils = amlCflDetailsDao.getQueryResults(amlcflDetailsVb, Constants.STATUS_PENDING);
			}
		
			if (collTempMapping != null && collTempMapping.size() > 0) {
				for (AmlCflDetailsVb amlcflDetailsVb : collTempMapping) {
					exceptionCode = amlCflDetailsDao.doRejectRecord(amlcflDetailsVb);
				}
			}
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
	
	
	
	protected ExceptionCode doDeleteApprRecordForNonTrans(AmlCflHeadersVb vObject) throws RuntimeCustomException {
		List<AmlCflHeadersVb> collTemp = null;
		AmlCflDetailsVb collTempDetail = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		strApproveOperation = Constants.DELETE;
		strErrorDesc = "";
		strCurrentOperation = Constants.DELETE;
		setServiceDefaults();
		AmlCflHeadersVb vObjectlocal = null;
		vObject.setMaker(getIntCurrentUserId());
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null) {
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		// If record already exists in the approved table, reject the addition
		if (collTemp.size() > 0) {
			int intStaticDeletionFlag = getStatus(((ArrayList<AmlCflHeadersVb>) collTemp).get(0));
			if (intStaticDeletionFlag == Constants.PASSIVATE) {
				exceptionCode = getResultObject(Constants.CANNOT_DELETE_AN_INACTIVE_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
		} else {
			exceptionCode = getResultObject(Constants.ATTEMPT_TO_DELETE_UNEXISTING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);
		}
		vObjectlocal = ((ArrayList<AmlCflHeadersVb>) collTemp).get(0);
		vObject.setDateCreation(vObjectlocal.getDateCreation());
		
		//insert into history table
		int insertHistory = createHistoryForHeader(vObject);
		
		if(insertHistory > 0) {
			if (vObject.isChecked()) {
				if (vObject.isStaticDelete()) {
					vObjectlocal.setMaker(getIntCurrentUserId());
					vObject.setVerifier(getIntCurrentUserId());
					vObject.setRecordIndicator(Constants.STATUS_ZERO);
//					setStatus(vObject, Constants.PASSIVATE);
					setStatus(vObjectlocal, Constants.PASSIVATE);
					vObjectlocal.setVerifier(getIntCurrentUserId());
					vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
					retVal = doUpdateAppr(vObjectlocal);
					String systemDate = getSystemDate();
					vObject.setDateLastModified(systemDate);
				} else {
					// delete the record from the Approve Table
					retVal = doDeleteAppr(vObject);
//					vObject.setRecordIndicator(-1);
					String systemDate = getSystemDate();
					vObject.setDateLastModified(systemDate);
					collTempDetail = new AmlCflDetailsVb();
					collTempDetail.setCountry(vObject.getCountry());
					collTempDetail.setLeBook(vObject.getLeBook());
					collTempDetail.setReferenceId(vObject.getReferenceId());
					int delCnt = amlCflDetailsDao.doDeleteApprOnReferenceId(collTempDetail);
				}
				if (retVal != Constants.SUCCESSFUL_OPERATION) {
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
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

	protected ExceptionCode doDeleteRecordForNonTrans(AmlCflHeadersVb vObject) throws RuntimeCustomException {
		AmlCflHeadersVb vObjectlocal = null;
		List<AmlCflHeadersVb> collTemp = null;
		List<AmlCflDetailsVb> collTempDetail = null;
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
			vObjectlocal = ((ArrayList<AmlCflHeadersVb>) collTemp).get(0);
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
		collTemp = doSelectPendingRecord(vObject);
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
			vObjectlocal = ((ArrayList<AmlCflHeadersVb>) collTemp).get(0);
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
		
		
		for(AmlCflDetailsVb DetailsVb : vObject.getAlmCflDetailsList()) {
			collTempDetail = amlCflDetailsDao.getQueryResultsReview(DetailsVb, Constants.STATUS_ZERO);
		}
		
		for( AmlCflDetailsVb amlcflDetailsVb : vObject.getAlmCflDetailsList() ) {
			exceptionCode=amlCflDetailsDao.doDeleteRecordForNonTrans(amlcflDetailsVb);
		}
		 

		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	
	
	
	
	public ExceptionCode doCopyInsertApprRecordForNonTrans(AmlCflHeadersVb vObject) throws RuntimeCustomException, ParseException {
		List<AmlCflHeadersVb> collTemp = null;
		AmlCflHeadersVb collTempCopy = null;
		AmlCflDetailsVb collTempDetails = null;
		List<AmlCflHeadersVb> collTempDuplicateEntry = null;
		List<AmlCflDetailsVb> collTempCopyDetails = null;
		ExceptionCode exceptionCode = null;
		

		strCurrentOperation = Constants.ADD;
		strApproveOperation = Constants.ADD;
		setServiceDefaults();

		collTemp = selectApprovedRecord(vObject);
		if (collTemp != null && collTemp.size() > 0) {
			collTempCopy = collTemp.get(0);
			collTempCopy.setRecordIndicator(Constants.STATUS_ZERO);
			collTempCopy.setHeaderStatus(Constants.STATUS_ZERO);
			collTempCopy.setMaker(intCurrentUserId);
			collTempCopy.setVerifier(intCurrentUserId);
			
			if (collTempCopy.getReferenceId().equalsIgnoreCase(vObject.getTargetReferenceId()) &&
					collTempCopy.getCountry().equalsIgnoreCase(vObject.getTargetCountry()) && 
					collTempCopy.getLeBook().equalsIgnoreCase(vObject.getTargetLeBook())) {
				collTemp = selectApprovedRecord(vObject);
				exceptionCode = getResultObject(Constants.DUPLICATE_KEY_INSERTION);
				exceptionCode.setErrorMsg("Duplicate record: Copy operation not allowed - "+vObject.getTargetReferenceId());
				throw buildRuntimeCustomException(exceptionCode);
			} else {
				collTempCopy.setCountry(vObject.getTargetCountry());
				collTempCopy.setLeBook(vObject.getTargetLeBook());
				collTempCopy.setReferenceId(vObject.getTargetReferenceId());
				collTempCopy.setReportingSfiName(vObject.getTargetReportingSfiName());
				
				collTempDuplicateEntry = selectApprovedRecord(collTempCopy);
				if (collTempDuplicateEntry != null && collTempDuplicateEntry.size() > 0) {
						exceptionCode = getResultObject(Constants.DUPLICATE_KEY_INSERTION);
						throw buildRuntimeCustomException(exceptionCode);
					}else {
						retVal = doInsertionAppr(collTempCopy);
					}
			}
		}
		if (retVal != Constants.SUCCESSFUL_OPERATION) {
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		} else {
			exceptionCode = getResultObject(Constants.SUCCESSFUL_OPERATION);
		}

		try {
			collTempDetails = new AmlCflDetailsVb();
			collTempDetails.setCountry(vObject.getCountry());
			collTempDetails.setLeBook(vObject.getLeBook());
			collTempDetails.setReferenceId(vObject.getReferenceId());
			collTempCopyDetails = amlCflDetailsDao.selectApprovedRecord(collTempDetails);

			if (collTempCopyDetails != null && collTempCopyDetails.size() > 0) {
				for (AmlCflDetailsVb amlcflDetailsVb : collTempCopyDetails) {
					amlcflDetailsVb.setCountry(vObject.getTargetCountry());
					amlcflDetailsVb.setLeBook(vObject.getTargetLeBook());
					amlcflDetailsVb.setReferenceId(vObject.getTargetReferenceId());
					amlcflDetailsVb.setRecordIndicator(vObject.getRecordIndicator());
					amlcflDetailsVb.setDetailStatus(vObject.getHeaderStatus());
					int approveCnt = amlCflDetailsDao.doInsertionAppr(amlcflDetailsVb);
				}
			} else {
				exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
				exceptionCode.setErrorMsg("Assessment Object is NULL");
				throw buildRuntimeCustomException(exceptionCode);
			}
		} catch (Exception e) {
			logger.error("Error in Add.", e);
			logger.error(((vObject == null) ? "vObject is Null" : vObject.toString()));
			strErrorDesc = e.getMessage();
			throw buildRuntimeCustomException(exceptionCode);
		}

		exceptionCode = writeAuditLog(vObject, null);
		if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION) {
			exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
			throw buildRuntimeCustomException(exceptionCode);
		}
		return exceptionCode;
	}
	
	
	
	public int createHistoryForHeader(AmlCflHeadersVb dObj) {
		int maxRef = getMaxReference();
		try {
			String query = "";
			String queryDetails = "";
			if(databaseType.equalsIgnoreCase("ORACLE")) {
				 query = "INSERT INTO AMLCFL_HEADERS_AD "+ 
						"SELECT " +maxRef+",SYSDATE,"+intCurrentUserId+", T1.* FROM AMLCFL_HEADERS T1 WHERE COUNTRY = ? AND LE_BOOK = ? AND REFERENCE_ID  = ?";
				 queryDetails = "INSERT INTO AMLCFL_DETAILS_AD "+ 
						"SELECT " +maxRef+",SYSDATE,"+intCurrentUserId+", T1.* FROM AMLCFL_DETAILS T1 WHERE COUNTRY = ? AND LE_BOOK = ? AND REFERENCE_ID  = ?";
			}else {
				query = "INSERT INTO AMLCFL_HEADERS_AD "+ 
						"SELECT " +maxRef+",GETDATE(),"+intCurrentUserId+", T1.* FROM AMLCFL_HEADERS T1 WHERE COUNTRY = ? AND LE_BOOK = ? AND REFERENCE_ID  = ?";
				queryDetails = "INSERT INTO AMLCFL_DETAILS_AD "+ 
						"SELECT " +maxRef+",GETDATE(),"+intCurrentUserId+", T1.* FROM AMLCFL_DETAILS T1 WHERE COUNTRY = ? AND LE_BOOK = ? AND REFERENCE_ID  = ?";
			}
			
			
			Object args[] = { dObj.getCountry(),dObj.getLeBook(),dObj.getReferenceId() };
			
			int insertHeader =  getJdbcTemplate().update(query, args);
			int insertdetails =  getJdbcTemplate().update(queryDetails, args);
			
			return insertHeader+insertdetails;
		}catch(Exception e) {
			e.printStackTrace();
			return 0;
		}
		
		
		
	}
	private int getMaxReference() {
		try {
			String query = "SELECT "+getDbFunction("NVL")+"(max(History_ref),0)+1 FROM  AMLCFL_HEADERS_AD";
			return getJdbcTemplate().queryForObject(query, Integer.class);	
		}catch(Exception e) {
			logger.error("Error while getting Max Reference no.");
			logger.error(e.getMessage());
			return 999;	
		}
	}
}