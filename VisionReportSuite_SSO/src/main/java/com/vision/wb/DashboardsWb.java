package com.vision.wb;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletContext;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.ClientAnchor;
import org.apache.poi.ss.usermodel.Drawing;
import org.apache.poi.ss.usermodel.Picture;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.util.IOUtils;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFClientAnchor;
import org.json.JSONObject;
import org.json.XML;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.context.ServletContextAware;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.vision.authentication.CustomContextHolder;
import com.vision.dao.AbstractDao;
import com.vision.dao.AlphaSubTabDao;
import com.vision.dao.CommonApiDao;
import com.vision.dao.CommonDao;
import com.vision.dao.DashboardsDao;
import com.vision.dao.ReportsDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.Constants;
import com.vision.util.ExcelExportUtil;
import com.vision.util.PDFExportUtil;
import com.vision.util.ValidationUtil;
import com.vision.vb.ChartResultVb;
import com.vision.vb.ColumnHeadersVb;
import com.vision.vb.DashboarUserDefVb;
import com.vision.vb.DashboardTabVb;
import com.vision.vb.DashboardTilesVb;
import com.vision.vb.DashboardVb;
import com.vision.vb.DrillDownDetailVb;
import com.vision.vb.ExportVb;
import com.vision.vb.GridResultVb;
import com.vision.vb.ReportsVb;
import com.vision.vb.SingletonResultVb;
import com.vision.vb.VisionUsersVb;

import io.jsonwebtoken.io.IOException;

@Component
public class DashboardsWb extends AbstractWorkerBean<DashboardVb> implements ServletContextAware {
	@Autowired
	private DashboardsDao dashboardsDao;
	@Autowired
	private AlphaSubTabDao alphaSubTabDao;
	@Autowired
	private PDFExportUtil pdfExportUtil;
	@Autowired
	CommonApiDao commonApiDao;
	@Autowired
	ReportsDao reportsDao;
	@Autowired
	ReportsWb reportsWb;
	@Autowired
	CommonDao commonDao;
	@Autowired
	private ExcelExportUtil excelExportUtil;

	private ServletContext servletContext;

	public void setServletContext(ServletContext arg0) {
		servletContext = arg0;
	}

	public static Logger logger = LoggerFactory.getLogger(DashboardsWb.class);

	// Component 1 - Dashboard Detail and Tab Detail
	public ExceptionCode getDashboardDetail(DashboardVb dObj) {
		ExceptionCode exceptionCode = new ExceptionCode();
		try {
			DashboardVb mdmDashboardVb = dashboardsDao.getDashboardDetail(dObj);
			if (dashboardsDao.savedThemeExists(mdmDashboardVb.getDashboardId()) > 0) {
				mdmDashboardVb.setSavedDashboardTheme(dashboardsDao.getSavedTheme(dObj.getDashboardId()));
			}
			List<DashboardTabVb> tabslst = dashboardsDao.getDashboardTabDetails(dObj);
			// filters are taken from the Api -- /getReportFilter
			/*
			 * if("Y".equalsIgnoreCase(mdmDashboardVb.getFilterFlag())) {
			 * List<DashboardFilterVb> dashboardFilterlst =
			 * dashboardFilterProcess(mdmDashboardVb.getFilterRefCode());
			 * mdmDashboardVb.setDashboardFilterlst(dashboardFilterlst); }
			 */
			ArrayList<DashboardTabVb> tabDetails = new ArrayList<DashboardTabVb>();
			ArrayList<DashboardTilesVb> tileslstAll = new ArrayList<DashboardTilesVb>();
			tabslst.forEach(tabsVb -> {
				tabsVb.setDashboardId(dObj.getDashboardId());
				List<DashboardTilesVb> Tileslst = dashboardsDao.getDashboardTileDetails(tabsVb, false);
				for (DashboardTilesVb dashboardTilesVb : Tileslst) {
					if (dashboardTilesVb.getDrillDownFlag()) {
						List<DashboardTilesVb> drillDowntabTileslst = dashboardsDao.getTileDrillDownDetails(
								dashboardTilesVb.getDashboardId(), dashboardTilesVb.getTabId(),
								dashboardTilesVb.getTileSequence(),false);
						dashboardTilesVb.setDrillDownlst(drillDowntabTileslst);
					}
				}
				tabsVb.setTileDetails(Tileslst);
				tabDetails.add(tabsVb);
			});
			mdmDashboardVb.setDashboardTabs(tabDetails);
			exceptionCode.setResponse(mdmDashboardVb);
			exceptionCode.setErrorCode(Constants.SUCCESSFUL_OPERATION);
			return exceptionCode;
		} catch (Exception ex) {
			exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
			exceptionCode.setErrorMsg(ex.getMessage());
			return exceptionCode;
		}
	}

	// Component 2 - Get the Tab result by passing Tab Id and Dashboard Id
	/*
	 * public ExceptionCode getTabResultData(MdmDashboardTabVb dObj){ ExceptionCode
	 * exceptionCode = new ExceptionCode(); try{ promptCheck(dObj);
	 * List<MdmDashboardTilesVb> resultlst = getTileResults(dObj);
	 * exceptionCode.setResponse(resultlst); exceptionCode.setOtherInfo(dObj);
	 * exceptionCode.setErrorCode(Constants.SUCCESSFUL_OPERATION); return
	 * exceptionCode; }catch(Exception ex){
	 * exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
	 * exceptionCode.setErrorMsg(ex.getMessage()); return exceptionCode; } }
	 */
	/*
	 * public List<MdmDashboardTilesVb> getTileResults(MdmDashboardTabVb dObj)
	 * throws SQLException{ List<MdmDashboardTilesVb> tabTileslst =
	 * dashboardsDao.getDashboardTileDetails(dObj); ArrayList<MdmDashboardTilesVb>
	 * resultlst = new ArrayList<>(); if(tabTileslst != null && tabTileslst.size() >
	 * 0) { List<DataFetcher> threads = new
	 * ArrayList<DataFetcher>(tabTileslst.size());
	 * tabTileslst.forEach(dashboardTilesVb -> { DataFetcher fetcher = new
	 * DataFetcher(dashboardTilesVb,dObj); fetcher.setDaemon(true); fetcher.start();
	 * try { fetcher.join(); } catch (InterruptedException e) { // TODO
	 * Auto-generated catch block e.printStackTrace(); } threads.add(fetcher); });
	 * for(DataFetcher df:threads){ while(!df.dataFetched){ try { Thread.sleep(150);
	 * } catch (InterruptedException e) { e.printStackTrace(); } }
	 * resultlst.add(df.dashboardTilesVb); }
	 * 
	 * for(DataFetcher df:threads){ int count = 0; if(!df.dataFetched){ try {
	 * Thread.sleep(2000); } catch (InterruptedException e) { e.printStackTrace(); }
	 * count++; if(count > 150){ count = 0;
	 * //logger.info("Data fetch in progress for the report :"+ df.toString());
	 * continue; } } resultlst.add(df.dashboardTilesVb); } for(MdmDashboardTilesVb
	 * dashboardTilesVb : tabTileslst) { resultlst.add(dashboardTilesVb); } } return
	 * resultlst; }
	 */
	@Override
	protected void setAtNtValues(DashboardVb vObject) {
	}

	@Override
	protected void setVerifReqDeleteType(DashboardVb vObject) {
		vObject.setStaticDelete(false);
		vObject.setVerificationRequired(false);
	}

	@Override
	protected AbstractDao<DashboardVb> getScreenDao() {
		return dashboardsDao;
	}
	public ExceptionCode getSingletonResult(DashboardTilesVb vObject) {
		ExceptionCode exceptionCode = new ExceptionCode();
		SingletonResultVb dObj = new SingletonResultVb();
		JsonNode jsonNode = null;
		try {
			exceptionCode = dashboardsDao.getTilesReportData(vObject);
			if (exceptionCode.getErrorCode() == Constants.SUCCESSFUL_OPERATION) {
				jsonNode = StringToJsonConversion((String) exceptionCode.getResponse());
				dObj.setTileDataSet(jsonNode);

			}
			List<DrillDownDetailVb> drillDowntabTileslst = dashboardsDao.getTileDrillDownDetail(
					vObject.getDashboardId(), vObject.getTabId(), vObject.getTileSequence(), false);
			dObj.setDrillDownlst(drillDowntabTileslst);
			dObj.setTabId(vObject.getTabId());
			dObj.setTileId(vObject.getTileId());
			dObj.setTileSequence(vObject.getTileSequence());
			dObj.setDashboardId(vObject.getDashboardId());
			dObj.setTileCaption(vObject.getTileCaption());
			dObj.setTileType(vObject.getTileType());
			dObj.setDrillDownKey0(vObject.getDrillDownKey0());
			if(drillDowntabTileslst.size()>0 && !drillDowntabTileslst.isEmpty()) {
				dObj.setDrillDownFlag(true);
			}else if (vObject.getParentSequence() != 0) {
				List<DrillDownDetailVb> drillDowntabTilesSeq = dashboardsDao
						.getTileDrillDownDetailSeq(vObject.getDashboardId(), vObject.getTabId(),vObject.getTileSequence());
				if(drillDowntabTilesSeq !=null && drillDowntabTilesSeq.size() > 1) {
					dObj.setDrillDownFlag(true);
				}else {
					dObj.setDrillDownFlag(false);
				}
				}
			exceptionCode.setResponse(dObj);
		} catch (Exception e) {
			exceptionCode.setErrorMsg(e.getMessage());
			exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
		}
		return exceptionCode;
	}

	private JsonNode StringToJsonConversion(String str) {
		JsonNode jsonNode = null;
		try {
			ObjectMapper objectMapper = new ObjectMapper();
			jsonNode = objectMapper.readTree(str);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return jsonNode;
	}

	public ExceptionCode getTileResultData(DashboardTilesVb vObject) {
		ExceptionCode exceptionCode = new ExceptionCode();
		try {
			Connection con = null;
			DashboardTilesVb childTileObj = new DashboardTilesVb();
			ArrayList<DashboardTilesVb> childTilelst = new ArrayList<DashboardTilesVb>();
			int parentSeq = vObject.getParentSequence();
			if ("T".equalsIgnoreCase(vObject.getTileType()) || "S".equalsIgnoreCase(vObject.getTileType())
					|| "SC".equalsIgnoreCase(vObject.getTileType())) {
				exceptionCode = getSingletonResult(vObject);
				return exceptionCode;
			} else if ("C".equalsIgnoreCase(vObject.getTileType())) {
				ChartResultVb dObj = new ChartResultVb();
				String chartType = vObject.getChartType();
				exceptionCode = dashboardsDao.getChartReportData(vObject);
				if (!ValidationUtil.isValid(exceptionCode.getResponse())
						&& exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION) {
					exceptionCode.setErrorCode(exceptionCode.getErrorCode());
					exceptionCode.setErrorMsg(exceptionCode.getErrorMsg());
				}
				if (exceptionCode.getErrorCode() == Constants.SUCCESSFUL_OPERATION) {
					dObj.setChartDataSet(exceptionCode.getResponse().toString());
				}
				List<DrillDownDetailVb> drillDowntabTileslst = dashboardsDao.getTileDrillDownDetail(
						vObject.getDashboardId(), vObject.getTabId(), vObject.getTileSequence(),false);
				dObj.setDrillDownlst(drillDowntabTileslst);
				if (con != null) {
					con.close();
				}
				dObj.setTabId(vObject.getTabId());
				dObj.setTileId(vObject.getTileId());
				dObj.setTileSequence(vObject.getTileSequence());
				dObj.setDashboardId(vObject.getDashboardId());
				dObj.setTileCaption(vObject.getTileCaption());
				dObj.setTileType(vObject.getTileType());
				dObj.setChartType(vObject.getChartType());
				dObj.setChartList(reportsDao.getChartList(chartType,0));
				dObj.setDrillDownKey0(vObject.getDrillDownKey0());
				if (dashboardsDao.saveDashboardUserSefExists(vObject,false) > 0) {
					dObj.setSavedChart(dashboardsDao.getSavedChart(vObject,false));
				}
				if (drillDowntabTileslst.size() > 0 && !drillDowntabTileslst.isEmpty()) {
					dObj.setDrillDownFlag(true);
				} else if (vObject.getParentSequence() != 0) {
					List<DrillDownDetailVb> drillDowntabTilesSeq = dashboardsDao.getTileDrillDownDetailSeq(
							vObject.getDashboardId(), vObject.getTabId(), vObject.getTileSequence());
					if (drillDowntabTilesSeq !=null&&drillDowntabTilesSeq.size() > 1) {
						dObj.setDrillDownFlag(true);
					} else {
						dObj.setDrillDownFlag(false);
					}
				}
				exceptionCode.setResponse(dObj);
				return exceptionCode;
			} else if ("G".equalsIgnoreCase(vObject.getTileType())) {
				GridResultVb gridResultVb = new GridResultVb();
				List gridDatalst = new ArrayList<>();
				exceptionCode = dashboardsDao.getGridData(vObject);
				if (exceptionCode.getErrorCode() == Constants.ERRONEOUS_OPERATION) {
					return exceptionCode;
				}
				if (exceptionCode.getErrorCode() == Constants.SUCCESSFUL_OPERATION
						&& exceptionCode.getResponse() != null) {
					gridDatalst = (List) exceptionCode.getResponse();
				}
				if (gridDatalst.size() > 0 && gridDatalst != null)
					gridResultVb.setGridColumnSet((List) gridDatalst.get(0));
				gridResultVb.setGridDataSet((List) gridDatalst.get(1));
				if (gridResultVb.getGridDataSet() == null || gridResultVb.getGridDataSet().isEmpty()) {
					exceptionCode.setErrorCode(Constants.NO_RECORDS_FOUND);
					exceptionCode.setErrorMsg("No Data Found!");
				}
				List<DrillDownDetailVb> drillDowntabTileslst = dashboardsDao.getTileDrillDownDetail(
						vObject.getDashboardId(), vObject.getTabId(), vObject.getTileSequence(),false);
				gridResultVb.setDrillDownlst(drillDowntabTileslst);
				gridResultVb.setTabId(vObject.getTabId());
				gridResultVb.setTileId(vObject.getTileId());
				gridResultVb.setTileSequence(vObject.getTileSequence());
				gridResultVb.setDashboardId(vObject.getDashboardId());
				gridResultVb.setTileCaption(vObject.getTileCaption());
				gridResultVb.setTileType(vObject.getTileType());
				gridResultVb.setTransitionEffect(vObject.getTransitionEffect());
				gridResultVb.setDrillDownKey0(vObject.getDrillDownKey0());
				if(drillDowntabTileslst.size()>0 && !drillDowntabTileslst.isEmpty()) {
					gridResultVb.setDrillDownFlag(true);
				}else if (vObject.getParentSequence() != 0) {
				List<DrillDownDetailVb> drillDowntabTilesSeq = dashboardsDao
						.getTileDrillDownDetailSeq(vObject.getDashboardId(), vObject.getTabId(),vObject.getTileSequence());
				if(drillDowntabTilesSeq !=null&&drillDowntabTilesSeq.size() > 1) {
					gridResultVb.setDrillDownFlag(true);
				}else {
					gridResultVb.setDrillDownFlag(false);
				}
				}
				exceptionCode.setResponse(gridResultVb);
				if (!ValidationUtil.isValid(exceptionCode.getErrorCode())) {
					exceptionCode.setErrorCode(Constants.SUCCESSFUL_OPERATION);
				}
				return exceptionCode;
			}
			return exceptionCode;
		} catch (Exception ex) {
			exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
			exceptionCode.setErrorMsg(ex.getMessage());
			return exceptionCode;
		} finally {
			if (vObject.getTileSequence() == 1) {
				ReportsVb reportsVb = new ReportsVb();
				reportsVb = setPromptValues(vObject);
				dashboardsDao.insertReportsAudit(reportsVb, exceptionCode.getErrorMsg(), "GENERATION");
			}
		}
	}

	public ExceptionCode getDrillDownData(List<DashboardTilesVb> drillDownlst) {
		ExceptionCode exceptionCode = new ExceptionCode();
		DashboardTilesVb dashboardTilesVb = new DashboardTilesVb();
		try {
			ChartResultVb chartResultVb = new ChartResultVb(); 
			GridResultVb gridResultVb = new GridResultVb();
			if (drillDownlst != null && drillDownlst.size() > 0) {
				for (DashboardTilesVb dObj : drillDownlst) {
					dObj.setIsDrillDown(true);
					if ("C".equalsIgnoreCase(dObj.getTileType())) {
						String chartType = dObj.getChartType();
						exceptionCode = dashboardsDao.getChartReportData(dObj);
						if (!ValidationUtil.isValid(exceptionCode.getResponse())) {
							exceptionCode.setErrorCode(exceptionCode.getErrorCode());
							exceptionCode.setErrorMsg(exceptionCode.getErrorMsg());
						}
						if (exceptionCode.getErrorCode() == Constants.SUCCESSFUL_OPERATION) {
							chartResultVb.setChartDataSet(exceptionCode.getResponse().toString());
						}
						chartResultVb.setChartList(reportsDao.getChartList(chartType,0));
						chartResultVb.setTileCaption(dObj.getTileCaption());
						chartResultVb.setTileType(dObj.getTileType());
						chartResultVb.setChartType(dObj.getChartType());
						exceptionCode.setResponse(chartResultVb);
						return exceptionCode;
					} else if ("G".equalsIgnoreCase(dObj.getTileType())) {
						 gridResultVb = new GridResultVb();
						List gridDatalst = new ArrayList<>();
						exceptionCode = dashboardsDao.getGridData(dObj);
						if (exceptionCode.getErrorCode() == Constants.ERRONEOUS_OPERATION) {
							return exceptionCode;
						}
						if (exceptionCode.getResponse() != null) {
							gridDatalst = (List) exceptionCode.getResponse();
							if (gridDatalst == null || gridDatalst.size() == 0) {
								exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
								exceptionCode.setErrorMsg("Empty Result set...");
							}
						}

						gridResultVb.setGridColumnSet((List) gridDatalst.get(0));
						if (!ValidationUtil.isValid(gridResultVb.getGridColumnSet())) {
							exceptionCode.setErrorCode(Constants.NO_RECORDS_FOUND);
							exceptionCode.setErrorMsg("Column are not Configured !! ");
						}
						
						gridResultVb.setGridDataSet((List) gridDatalst.get(1));
						gridResultVb.setTileCaption(dObj.getTileCaption());
						gridResultVb.setTileType(dObj.getTileType());
						gridResultVb.setChartType(dObj.getChartType());
						exceptionCode.setResponse(gridResultVb);
						return exceptionCode;
					}
				}
			}
			if (!ValidationUtil.isValid(exceptionCode.getErrorCode())) {
				exceptionCode.setErrorCode(Constants.SUCCESSFUL_OPERATION);
			}
			return exceptionCode;
		} catch (Exception e) {
			e.printStackTrace();
			exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
			exceptionCode.setErrorMsg("" + e.getMessage());
		}
		return exceptionCode;
	}

	public ExceptionCode getDashboardList() {
		ExceptionCode exceptionCode = new ExceptionCode();
		try {
			List<ReportsVb> reportTree = null;
			List<ReportsVb> lResult = new ArrayList<ReportsVb>(0);
			reportTree = dashboardsDao.getDashboardFolderStructure();
			lResult = reportsWb.createPraentChildReportsTree(reportTree, null);
			exceptionCode.setResponse(lResult);
			if (lResult != null && lResult.size() > 0) {
				exceptionCode.setErrorCode(Constants.SUCCESSFUL_OPERATION);
			} else {
				exceptionCode.setErrorCode(Constants.NO_RECORDS_FOUND);
			}
		} catch (Exception e) {
			exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
			exceptionCode.setErrorMsg(e.getMessage());
		}
		return exceptionCode;
	}

	/*
	 * public ExceptionCode getDashboardList() { ExceptionCode exceptionCode = new
	 * ExceptionCode(); try { ArrayList<AlphaSubTabVb> applicationlst =
	 * (ArrayList<AlphaSubTabVb>) dashboardsDao.findDashboardApplicationCategory();
	 * for(AlphaSubTabVb alphaSubTabVb : applicationlst) { ArrayList<AlphaSubTabVb>
	 * dashboardGrplst = (ArrayList<AlphaSubTabVb>)
	 * dashboardsDao.findDashboardCategory(alphaSubTabVb.getAlphaSubTab());
	 * ArrayList<AlphaSubTabVb> dashboardlst = new ArrayList<AlphaSubTabVb>();
	 * for(AlphaSubTabVb dashboardGrp : dashboardGrplst) { ArrayList dashboards =
	 * (ArrayList<AlphaSubTabVb>)dashboardsDao.getDashboadList(dashboardGrp.
	 * getAlphaSubTab(),alphaSubTabVb.getAlphaSubTab());
	 * dashboardGrp.setChildren(dashboards); dashboardlst.add(dashboardGrp); }
	 * alphaSubTabVb.setChildren(dashboardlst); }
	 * exceptionCode.setResponse(applicationlst); }catch(Exception e) {
	 * exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
	 * exceptionCode.setErrorMsg(e.getMessage()); } return exceptionCode; }
	 */
	public ExceptionCode exportToExcel(MultipartFile[] files, ReportsVb vObject) {
		ExceptionCode exceptionCode = new ExceptionCode();
		try {
			DashboardVb dashboardVb = new DashboardVb();
			dashboardVb.setActionType(vObject.getActionType());
			exceptionCode = doValidate(dashboardVb);
			if (exceptionCode != null && exceptionCode.getErrorMsg() != "") {
				return exceptionCode;
			}
			String assetFolderUrl = servletContext.getRealPath("/WEB-INF/classes/images");
			SXSSFWorkbook workBook = new SXSSFWorkbook(500);
			SXSSFSheet sheet = (SXSSFSheet) workBook.createSheet("Report");
			Map<Integer, XSSFCellStyle> styls = ExcelExportUtil.createStyles(workBook, "");
			ExcelExportUtil.createPromptsPage(vObject, sheet, workBook, assetFolderUrl, styls, 0);
			for (MultipartFile file : files) {
				String fileName = file.getOriginalFilename();
				String sheetName = fileName.substring(0, fileName.lastIndexOf("."));
				sheet = (SXSSFSheet) workBook.createSheet(sheetName);
				InputStream is = file.getInputStream();
				byte[] bytes = IOUtils.toByteArray(is);
				int pictureIdx = workBook.addPicture(bytes, Workbook.PICTURE_TYPE_PNG);
				is.close();
				Drawing drawing = sheet.createDrawingPatriarch();
				XSSFClientAnchor anchor = new XSSFClientAnchor();
				anchor.setAnchorType(ClientAnchor.MOVE_DONT_RESIZE);
				anchor.setCol1(0);
				anchor.setRow1(0);
				Picture pict = drawing.createPicture(anchor, pictureIdx);
				if (pict != null)
					pict.resize(1);
			}
			String filePath = System.getProperty("java.io.tmpdir");
			if (!ValidationUtil.isValid(filePath)) {
				filePath = System.getenv("TMP");
			}
			if (ValidationUtil.isValid(filePath)) {
				filePath = filePath + File.separator;
			}
			File lFile = new File(filePath + ValidationUtil.encode("Dashboard") + "_" + vObject.getMaker() + ".xlsx");
			if (lFile.exists()) {
				lFile.delete();
			}
			lFile.createNewFile();
			FileOutputStream fileOS = new FileOutputStream(lFile);
			workBook.write(fileOS);
			fileOS.flush();
			fileOS.close();
			exceptionCode.setResponse(filePath);
			exceptionCode.setOtherInfo("Dashboard_" + vObject.getMaker());
			exceptionCode.setErrorCode(Constants.SUCCESSFUL_OPERATION);
		} catch (Exception e) {
			exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
			exceptionCode.setErrorMsg(e.getMessage());
		}
		return exceptionCode;
	}

	public ExceptionCode exportToPdf(MultipartFile[] files, ReportsVb reportsVb) {
		ExceptionCode exceptionCode = new ExceptionCode();
		try {
			String assetFolderUrl = servletContext.getRealPath("/WEB-INF/classes/images");
			// exceptionCode =
			// pdfExportUtil.dashboardExportToPdf(files,reportsVb,assetFolderUrl);
		} catch (Exception e) {
			exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
			exceptionCode.setErrorMsg(e.getMessage());
		}
		return exceptionCode;
	}

	public ExceptionCode exportToXls(DashboardTilesVb vObject, DashboardVb dashboardVb, int currentUserId,
			String workBookCnt) {
		ExceptionCode exceptionCode = new ExceptionCode();
		ReportsVb reportsVb = new ReportsVb();
		GridResultVb gridResultVb = new GridResultVb();
		int rowNum = 0;
		try {
//			exceptionCode = doValidate(dashboardVb);
			if (exceptionCode != null && exceptionCode.getErrorMsg() != "") {
				return exceptionCode;
			}
			ArrayList<GridResultVb> tileHeaderData = new ArrayList<GridResultVb>();
			vObject.setMaxRecords(20000);
			exceptionCode = getTileResultData(vObject);
			if (exceptionCode.getErrorCode() == Constants.ERRONEOUS_OPERATION) {
				return exceptionCode;
			} else {
				if (exceptionCode.getResponse() != null) {
					 gridResultVb = (GridResultVb) exceptionCode.getResponse();
//					DashboardTilesVb dashboardTilesVb = (DashboardTilesVb) exceptionCode.getResponse();
//					tileHeaderData = (ArrayList) dashboardTilesVb.getChildTileslst();
//					if (tileHeaderData != null && tileHeaderData.size() > 0) {
//						vObject.setGridColumnSet(tileHeaderData.get(0).getGridColumnSet());
//						vObject.setGridDataSet(tileHeaderData.get(0).getGridDataSet());
//					}
				}
			}
			String tileCaption = "";
			tileCaption = vObject.getTileCaption().trim();
			vObject.setTileCaption(tileCaption);
			reportsVb.setReportTitle(tileCaption);
			List<ColumnHeadersVb> colHeaderslst = gridResultVb.getGridColumnSet();
			List<HashMap<String, String>> dataLst = gridResultVb.getGridDataSet();
			List<String> colTypes = new ArrayList<String>();
			Map<Integer, Integer> columnWidths = new HashMap<Integer, Integer>(colHeaderslst.size());
			int maxHeaderRow = colHeaderslst.stream().mapToInt(ColumnHeadersVb::getLabelRowNum).max().orElse(0);
			for (int loopCnt = 0; loopCnt < colHeaderslst.size(); loopCnt++) {
				int lrNum = 0;
				columnWidths.put(Integer.valueOf(loopCnt), Integer.valueOf(-1));
				ColumnHeadersVb colHVb = colHeaderslst.get(loopCnt);
				if (colHVb.getRowspan() == 1)
					colHVb.setRowspan(0);
				if (colHVb.getLabelRowNum() < maxHeaderRow)
					lrNum = colHVb.getLabelRowNum() - 1;
				else
					lrNum = colHVb.getLabelRowNum();
				int labelRowNum = lrNum + colHVb.getRowspan();
				if (labelRowNum == maxHeaderRow && colHVb.getNumericColumnNo() != 99) {
					colTypes.add(colHVb.getColType());
				}
			}
			/*
			 * for(int loopCnt= 0; loopCnt < colHeaderslst.size(); loopCnt++){
			 * columnWidths.put(Integer.valueOf(loopCnt), Integer.valueOf(-1)); }
			 */
			int headerCnt = 0;
			String assetFolderUrl = servletContext.getRealPath("/WEB-INF/classes/images");
			dashboardVb.setMaker(currentUserId);
			getScreenDao().fetchMakerVerifierNames(dashboardVb);
			reportsVb.setMakerName(dashboardVb.getMakerName());
			reportsVb.setPromptLabel(vObject.getPromptLabel());
			reportsVb.setApplicationTheme(vObject.getApplicationTheme());
			boolean createHeadersAndFooters = true;
			// Excel Report Header
			// logger.info("Excel Export Data Write Begin["+
			// vObject.getDashboardId()+":"+vObject.getTabId()+"]");
			SXSSFWorkbook workBook = new SXSSFWorkbook(500);
			SXSSFSheet sheet = (SXSSFSheet) workBook.createSheet("Summary");
			Map<Integer, XSSFCellStyle> styls = ExcelExportUtil.createStyles(workBook, vObject.getApplicationTheme());
			ExcelExportUtil.createPromptsPage(reportsVb, sheet, workBook, assetFolderUrl, styls, headerCnt);
			sheet = (SXSSFSheet) workBook.createSheet("Report");

			if (createHeadersAndFooters)
				rowNum = ExcelExportUtil.writeHeadersRA(reportsVb, colHeaderslst, rowNum, sheet, styls, colTypes,
						columnWidths);

			// ++rowNum;
			if (createHeadersAndFooters)
				rowNum = ExcelExportUtil.writeReportDataRA(workBook, reportsVb, colHeaderslst, dataLst, sheet, rowNum,
						styls, colTypes, columnWidths, false, assetFolderUrl);

			headerCnt = colTypes.size();
			int noOfSheets = workBook.getNumberOfSheets();
			for (int a = 1; a < noOfSheets; a++) {
				sheet = (SXSSFSheet) workBook.getSheetAt(a);
				int loopCount = 0;
				for (loopCount = 0; loopCount < headerCnt; loopCount++) {
					sheet.setColumnWidth(loopCount, columnWidths.get(loopCount));
				}
			}
			String filePath = System.getProperty("java.io.tmpdir");
			if (!ValidationUtil.isValid(filePath)) {
				filePath = System.getenv("TMP");
			}
			if (ValidationUtil.isValid(filePath)) {
				filePath = filePath + File.separator;
			}
			File lFile = new File(filePath + ValidationUtil.encode(tileCaption) + "_" + currentUserId + ".xlsx");
			if (lFile.exists()) {
				lFile.delete();
			}
			lFile.createNewFile();
			FileOutputStream fileOS = new FileOutputStream(lFile);
			workBook.write(fileOS);
			fileOS.flush();
			fileOS.close();
			// logger.info("Excel Export Data Write
			// End["+vObject.getDashboardId()+":"+vObject.getTabId()+"]");
			exceptionCode.setResponse(filePath);
			exceptionCode.setOtherInfo(vObject.getTileCaption() + "_" + currentUserId);
			exceptionCode.setErrorCode(Constants.SUCCESSFUL_OPERATION);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error(
					"Report Export Excel Exception at: " + vObject.getDashboardId() + " : " + vObject.getTileCaption());
			exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
		}
		return exceptionCode;
	}

	public ExceptionCode exportToPdf(int currentUserId, DashboardTilesVb vObject) {
		ExceptionCode exceptionCode = new ExceptionCode();
		ReportsVb reportsVb = new ReportsVb();
		try {
			vObject.setMaxRecords(20000);
			DashboardVb dashboardVb = new DashboardVb();
			dashboardVb.setActionType(vObject.getActionType());
			exceptionCode = doValidate(dashboardVb);
			if (exceptionCode != null && exceptionCode.getErrorMsg() != "") {
				return exceptionCode;
			}
			exceptionCode = dashboardsDao.getGridData(vObject);
			List gridDatalst = new ArrayList<>();
			if (exceptionCode.getErrorCode() == Constants.SUCCESSFUL_OPERATION && exceptionCode.getResponse() != null) {
				gridDatalst = (List) exceptionCode.getResponse();
			} else {
				return exceptionCode;
			}
			if (gridDatalst.size() > 0 && gridDatalst != null) {
				vObject.setGridColumnSet((List) gridDatalst.get(0));
				if (!ValidationUtil.isValid(vObject.getGridColumnSet())) {
					exceptionCode.setErrorCode(Constants.NO_RECORDS_FOUND);
					exceptionCode.setErrorMsg("Columns not configured!");
				}
				vObject.setGridDataSet((List) gridDatalst.get(1));
				if (!ValidationUtil.isValid(vObject.getGridDataSet())) {
					exceptionCode.setErrorCode(Constants.NO_RECORDS_FOUND);
					exceptionCode.setErrorMsg("No Data Found!");
				}
			}

			String tileCaption = "";
			tileCaption = vObject.getTileCaption().trim();
			vObject.setTileCaption(tileCaption);
			reportsVb.setReportTitle(tileCaption);
			List<ColumnHeadersVb> colHeaderslst = vObject.getGridColumnSet();
			List<HashMap<String, String>> dataLst = vObject.getGridDataSet();

			List<String> colTypes = new ArrayList<String>();
			Map<Integer, Integer> columnWidths = new HashMap<Integer, Integer>(colHeaderslst.size());
			int maxHeaderRow = colHeaderslst.stream().mapToInt(ColumnHeadersVb::getLabelRowNum).max().orElse(0);
			/*
			 * for(int loopCnt= 0; loopCnt < colHeaderslst.size(); loopCnt++){
			 * columnWidths.put(Integer.valueOf(loopCnt), Integer.valueOf(-1));
			 * ColumnHeadersVb colHVb = colHeaderslst.get(loopCnt); if(colHVb.getColspan()
			 * <= 1 && colHVb.getNumericColumnNo() != 99) {
			 * colTypes.add(colHVb.getColType()); } }
			 */
			String assetFolderUrl = servletContext.getRealPath("/WEB-INF/classes/images");
			dashboardVb.setMaker(currentUserId);
			getScreenDao().fetchMakerVerifierNames(dashboardVb);
			reportsVb.setMakerName(dashboardVb.getMakerName());
			// getScreenDao().fetchMakerVerifierNames(vObject);
			reportsVb.setPromptLabel(vObject.getPromptLabel());
			reportsVb.setApplicationTheme(vObject.getApplicationTheme());

			List<HashMap<String, String>> totalLst = new ArrayList<HashMap<String, String>>();
			/*
			 * ReportsVb resultVb = new ReportsVb(); if (exceptionCode.getErrorCode() ==
			 * Constants.SUCCESSFUL_OPERATION) { if
			 * (ValidationUtil.isValid(exceptionCode.getResponse())) { resultVb =
			 * (ReportsVb) exceptionCode.getResponse(); dataLst = resultVb.getGridDataSet();
			 * totalLst = resultVb.getTotal(); } }
			 */
			// logger.info("Pdf Export Data Write
			// Begin["+reportsVb.getReportId()+":"+reportsVb.getSubReportId()+"]");
			/*
			 * if(!reportOrientation.equalsIgnoreCase(reportsVb.getReportOrientation())) {
			 * reportsVb.setPdfGrwthPercent(0); }
			 */
			ArrayList<ColumnHeadersVb> columnHeadersFinallst = new ArrayList<ColumnHeadersVb>();
			colHeaderslst.forEach(colHeadersVb -> {
				int lrNum = 0;
				if (colHeadersVb.getRowspan() == 1)
					colHeadersVb.setRowspan(0);
				if (colHeadersVb.getLabelRowNum() < maxHeaderRow)
					lrNum = colHeadersVb.getLabelRowNum() - 1;
				else
					lrNum = colHeadersVb.getLabelRowNum();
				int labelRowNum = lrNum + colHeadersVb.getRowspan();
				if (labelRowNum == maxHeaderRow && colHeadersVb.getNumericColumnNo() != 99) {
					columnHeadersFinallst.add(colHeadersVb);
					colTypes.add(colHeadersVb.getColType());

				}
			});
			exceptionCode = pdfExportUtil.exportToPdfDashboard(colHeaderslst, dataLst, reportsVb, assetFolderUrl,
					colTypes, currentUserId, totalLst, columnHeadersFinallst);
			// logger.info("Pdf Export Data Write
			// End["+reportsVb.getReportId()+":"+reportsVb.getSubReportId()+"]");
		} catch (Exception e) {
			e.printStackTrace();
			exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
			exceptionCode.setErrorMsg(e.getMessage());
		}
		return exceptionCode;
	}

	public ExceptionCode saveDashboardTheme(DashboarUserDefVb vObject) {
		ExceptionCode exceptionCode = new ExceptionCode();
		try {
			DashboardVb dashboardVb = new DashboardVb();
			dashboardVb.setActionType(vObject.getActionType());
			exceptionCode = doValidate(dashboardVb);
			if (exceptionCode != null && exceptionCode.getErrorMsg() != "") {
				return exceptionCode;
			}
			exceptionCode = deleteDashboardTheme(vObject);
			int retVal = dashboardsDao.saveDashboardTheme(vObject);
			if (retVal == Constants.ERRONEOUS_OPERATION) {
				exceptionCode.setErrorCode(Constants.ATTEMPT_TO_DELETE_UNEXISTING_RECORD);
				exceptionCode.setErrorMsg("Unable to save user defined settings!!");
			} else {
				exceptionCode.setErrorCode(Constants.SUCCESSFUL_OPERATION);
				exceptionCode.setErrorMsg("User defined settings saved successfully");
			}
		} catch (Exception e) {
			exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
			exceptionCode.setErrorMsg(e.getMessage());
		}
		return exceptionCode;
	}

	public ExceptionCode deleteDashboardTheme(DashboarUserDefVb vObject) {
		ExceptionCode exceptionCode = new ExceptionCode();
		int retVal = 0;
		try {
			DashboardVb dashboardVb = new DashboardVb();
			dashboardVb.setActionType(vObject.getActionType());
			if (dashboardsDao.savedThemeExists(vObject.getDashboardId()) > 0) {
				retVal = dashboardsDao.deleteDashboardThemeExists(vObject);
				if (retVal == Constants.SUCCESSFUL_OPERATION) {
					exceptionCode.setErrorCode(Constants.SUCCESSFUL_OPERATION);
					exceptionCode.setErrorMsg("Dashboard theme deleted successfully");
				} else {
					exceptionCode.setErrorCode(Constants.ATTEMPT_TO_DELETE_UNEXISTING_RECORD);
					exceptionCode.setErrorMsg("No settings found to delete");
				}
			} else {
				exceptionCode.setErrorCode(Constants.ATTEMPT_TO_DELETE_UNEXISTING_RECORD);
				exceptionCode.setErrorMsg("No settings found to delete");
			}
		} catch (Exception e) {
			exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
			exceptionCode.setErrorMsg(e.getMessage());
		}
		return exceptionCode;
	}

	public ExceptionCode deleteDashboardUserSettings(DashboarUserDefVb vObject, Boolean flag) {
		ExceptionCode exceptionCode = new ExceptionCode();
		int retVal = 0;
		try {
			if (flag) {
				retVal = dashboardsDao.deleteDashboardUserSettingExists(vObject.getDashboardId());
			} else {
				if (vObject.getDashboardUserDefLst() != null && vObject.getDashboardUserDefLst().size() > 0) {
					for (DashboardTilesVb dObj : vObject.getDashboardUserDefLst()) {
						if (dashboardsDao.saveDashboardUserSefExists(dObj, true) > 0) {
							retVal = dashboardsDao.deleteDashboardUserSettingExists(dObj);
						}
					}
				}
			}

			exceptionCode.setErrorCode(Constants.SUCCESSFUL_OPERATION);
			exceptionCode.setErrorMsg("Dashboard User Settings deleted Successfully");
			exceptionCode.setOtherInfo(vObject);
		} catch (Exception e) {
			exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
			exceptionCode.setErrorMsg(e.getMessage());
		}
		return exceptionCode;
	}

	public ExceptionCode saveDashboardUserSettings(DashboarUserDefVb vObject) {
		ExceptionCode exceptionCode = new ExceptionCode();
		try {
			deleteDashboardUserSettings(vObject, false);
			if (vObject.getDashboardUserDefLst() != null && !vObject.getDashboardUserDefLst().isEmpty()) {
				vObject.getDashboardUserDefLst().forEach(userDefVb -> {
					int retVal = dashboardsDao.saveDashboardUserSettings(userDefVb);
				});
			}
			exceptionCode.setErrorCode(Constants.SUCCESSFUL_OPERATION);
			exceptionCode.setErrorMsg("Dashboard - User defined setting saved successfully!!");
		} catch (Exception e) {
			exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
			exceptionCode.setErrorMsg(e.getMessage());
		}
		exceptionCode.setOtherInfo(vObject);
		return exceptionCode;
	}

	/**
	 * @param userId
	 * @param exportVb
	 * @return
	 */
	public ExceptionCode dashboardExport(int userId, ExportVb exportVb) {
		ExceptionCode exceptionCode = new ExceptionCode();
		try {
			DashboardVb dashboardVb = new DashboardVb();
			dashboardVb.setActionType(exportVb.getActionType());
			exceptionCode = doValidate(dashboardVb);
			if (exceptionCode != null && exceptionCode.getErrorMsg() != "") {
				return exceptionCode;
			}
			String assetFolderUrl = servletContext.getRealPath("/WEB-INF/classes/images");
			dashboardVb.setMaker(userId);
			getScreenDao().fetchMakerVerifierNames(dashboardVb);
			exportVb.setMakerName(dashboardVb.getMakerName());

			if (exportVb.getExportTabDetailsLst() != null && exportVb.getExportTabDetailsLst().size() > 0) {
				exportVb.setTabId(exportVb.getExportTabDetailsLst().get(0).getTabId());
				String pdfGrwthWidth = dashboardsDao.getPdfGrwthWidth(exportVb);
				exportVb.setPdfGrwthWidth(pdfGrwthWidth);
			}
			exceptionCode = pdfExportUtil.dashboardExportNewforPdf(exportVb, assetFolderUrl, userId);
			exceptionCode.setErrorCode(Constants.SUCCESSFUL_OPERATION);
			exceptionCode.setErrorMsg("Sucess");
		} catch (Exception e) {
			exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
			exceptionCode.setErrorMsg(e.getMessage());
		}
		return exceptionCode;
	}

	public ExceptionCode dashboardExportForExcel(ExportVb vObject) {
		ExceptionCode exceptionCode = new ExceptionCode();
		try {
			VisionUsersVb visionUsersVb = CustomContextHolder.getContext();
			// int currentUserId = visionUsersVb.getVisionId();
			DashboardVb dashboardVb = new DashboardVb();
			dashboardVb.setActionType(vObject.getActionType());
			exceptionCode = doValidate(dashboardVb);
			if (exceptionCode != null && exceptionCode.getErrorMsg() != "") {
				return exceptionCode;
			}
			ReportsVb reportsVb = new ReportsVb();
			int headerCnt = 0;
			String assetFolderUrl = servletContext.getRealPath("/WEB-INF/classes/images");
			dashboardVb.setMaker(visionUsersVb.getVisionId());
			// getScreenDao().fetchMakerVerifierNames(dashboardVb);
			reportsVb.setMakerName(visionUsersVb.getUserName());
			reportsVb.setPromptLabel(vObject.getPromptLabel());
			reportsVb.setApplicationTheme(vObject.getApplicationTheme());
			reportsVb.setReportTitle(vObject.getDashboardName());
			SXSSFWorkbook workBook = new SXSSFWorkbook(500);
			SXSSFSheet sheet = (SXSSFSheet) workBook.createSheet("Summary");
			Map<Integer, XSSFCellStyle> styls = ExcelExportUtil.createStyles(workBook, vObject.getApplicationTheme());
			ExcelExportUtil.createPromptsPage(reportsVb, sheet, workBook, assetFolderUrl, styls, headerCnt);
			sheet = (SXSSFSheet) workBook.createSheet("Report");

			String screenCapturedImgPath = commonDao.findVisionVariableValue("PRD_EXPORT_PATH");

			DashboardTabVb dashboardTabVb = new DashboardTabVb();
			dashboardTabVb.setDashboardId(vObject.getDashboardId());
			dashboardTabVb.setTabId(vObject.getTabId());
			dashboardTabVb.setTileDetails(vObject.getExportTilesDetLst());
//			 List<DashboardTilesVb> tileslst =
//			 dashboardsDao.getDashboardTileDetails(dashboardTabVb,false);

			ArrayList<DashboardTilesVb> singleTonList = new ArrayList<>();
			List<DashboardTilesVb> tileslst = dashboardsDao.getDashboardTileDetailsPdf(dashboardTabVb, true, "'G','T'");// G
																														// T

			if (vObject.getExportFlag()) {
				String[] tileSeqArr = String.valueOf(vObject.getTileSequence()).split("!@#");
				for (int i = 0; i < tileSeqArr.length; i++) {
					DashboardTilesVb dashboardTileVb = new DashboardTilesVb();
					dashboardTileVb.setDashboardId(vObject.getDashboardId());
					dashboardTileVb.setTabId(vObject.getTabId());
					dashboardTileVb.setTileSequence(Integer.parseInt(tileSeqArr[i]));
					tileslst.add(dashboardTileVb);
				}
			}

			List<DashboardTilesVb> tileLstNew = new ArrayList<>();
			if (tileslst != null && tileslst.size() > 0) {
				for (DashboardTilesVb tileVb : tileslst) {
					if ("G".equalsIgnoreCase(tileVb.getTileType())) {
						tileLstNew.add(tileVb);
						continue;
					}

					List singletonChildLst = dashboardsDao.getTileDrillDownDetailsforExport(tileVb.getDashboardId(),
							tileVb.getTabId(), tileVb.getTileSequence(),false);
					DashboardTilesVb tilesVbDrillDown = new DashboardTilesVb();
					if (singletonChildLst != null && singletonChildLst.size() > 0) {
						tilesVbDrillDown = (DashboardTilesVb) singletonChildLst.get(0);
						tilesVbDrillDown.setIsDrillDown(true);
						if (tilesVbDrillDown.getIsDrillDown())
							tilesVbDrillDown.setTileCaption(tilesVbDrillDown.getTileCaption() + " (Drill Down)");
						tileLstNew.add(tilesVbDrillDown);
					}
				}
			}

			int rowNum = 0;

			Collections.sort(vObject.getExportTilesDetLst(), Comparator.comparing(DashboardTilesVb::getTileSequence));

			for (DashboardTilesVb tilesVb : vObject.getExportTilesDetLst()) {
				 rowNum = excelExportUtil.writeTileCaption(tilesVb.getTileCaption(), rowNum,
				 sheet,styls);
				ExceptionCode excepCodeSingleton = excelExportUtil.writeSingleTonData(tilesVb.getPlaceHolderLst(),
						tilesVb.getTileCaption(), rowNum, sheet, styls);
				if (ValidationUtil.isValid(tilesVb.getExportImage())) {
					ExcelExportUtil.createImagesinBase64(sheet, screenCapturedImgPath, tilesVb.getExportImage());
					ExcelExportUtil.drawImageToSheet(workBook, sheet, "IMG.png", 6, 10, rowNum + 1, rowNum + 6, true,
							screenCapturedImgPath);
					ExcelExportUtil.deleteExportImage(screenCapturedImgPath + "IMG.png");
				}
				if (excepCodeSingleton.getErrorCode() == Constants.SUCCESSFUL_OPERATION) {
					rowNum = (int) excepCodeSingleton.getResponse();
					rowNum = rowNum + 2;
				} else {
					return excepCodeSingleton;
				}
			}
			if (vObject.getFiles() != null && vObject.getFiles().length > 0) {
				for (String imageStr : vObject.getFiles()) {
					String[] imagCaption = imageStr.split("!@#");
					ExcelExportUtil.createImagesinBase64(sheet, screenCapturedImgPath, imagCaption[0]);
					rowNum = excelExportUtil.writeTileCaption(imagCaption[1], rowNum, sheet, styls);
					rowNum = rowNum + 1;
					int endRow = rowNum + 11;
					ExcelExportUtil.drawImageToSheet(workBook, sheet, "IMG.png", 0, 6, rowNum, endRow, true,
							screenCapturedImgPath);
					ExcelExportUtil.deleteExportImage(screenCapturedImgPath + "IMG.png");
					rowNum = endRow + 1;
				}
			}

			if (tileLstNew != null && tileLstNew.size() > 0) {
				for (DashboardTilesVb tilesVb : tileLstNew) {
					tilesVb.setPromptValue1(vObject.getPromptValue1());
					tilesVb.setPromptValue2(vObject.getPromptValue2());
					tilesVb.setPromptValue3(vObject.getPromptValue3());
					tilesVb.setPromptValue4(vObject.getPromptValue4());
					tilesVb.setPromptValue5(vObject.getPromptValue5());
					tilesVb.setPromptValue6(vObject.getPromptValue6());
					tilesVb.setPromptValue7(vObject.getPromptValue7());
					tilesVb.setPromptValue8(vObject.getPromptValue8());
					tilesVb.setPromptValue9(vObject.getPromptValue9());
					tilesVb.setPromptValue10(vObject.getPromptValue10());
					tilesVb.setDrillDownKey0(vObject.getDrillDownKey0());
					ArrayList<DashboardTilesVb> tileHeaderData = new ArrayList<DashboardTilesVb>();
					GridResultVb gridResultVb = new GridResultVb();
					exceptionCode = getTileResultData(tilesVb);
					if (exceptionCode.getErrorCode() == Constants.ERRONEOUS_OPERATION) {
						return exceptionCode;
					} else {
						if (exceptionCode.getResponse() != null) {
							gridResultVb = (GridResultVb) exceptionCode.getResponse();
							tilesVb.setGridColumnSet(gridResultVb.getGridColumnSet());
							tilesVb.setGridDataSet(gridResultVb.getGridDataSet());
						}
					}
					String tileCaption = "";
					tileCaption = gridResultVb.getTileCaption().trim();
					tilesVb.setTileCaption(tileCaption);
					reportsVb.setReportTitle(tileCaption);
					reportsVb.setScreenName(tileCaption);
					if (tilesVb.getIsDrillDown()) {
						reportsVb.setChecked(true);
						sheet = (SXSSFSheet) workBook.createSheet(gridResultVb.getTileCaption());
						rowNum = 0;
					}

					List<ColumnHeadersVb> colHeaderslst = tilesVb.getGridColumnSet();
					List<HashMap<String, String>> dataLst = tilesVb.getGridDataSet();

					List<String> colTypes = new ArrayList<String>();
					Map<Integer, Integer> columnWidths = new HashMap<Integer, Integer>(colHeaderslst.size());
					int maxHeaderRow = colHeaderslst.stream().mapToInt(ColumnHeadersVb::getLabelRowNum).max().orElse(0);

					for (int loopCnt = 0; loopCnt < colHeaderslst.size(); loopCnt++) {
						int lrNum = 0;
						columnWidths.put(Integer.valueOf(loopCnt), Integer.valueOf(-1));
						ColumnHeadersVb colHVb = colHeaderslst.get(loopCnt);
						if (colHVb.getRowspan() == 1)
							colHVb.setRowspan(0);
						if (colHVb.getLabelRowNum() < maxHeaderRow)
							lrNum = colHVb.getLabelRowNum() - 1;
						else
							lrNum = colHVb.getLabelRowNum();
						int labelRowNum = lrNum + colHVb.getRowspan();
						if (labelRowNum == maxHeaderRow && colHVb.getNumericColumnNo() != 99) {
							colTypes.add(colHVb.getColType());
						}
					}
//					 rowNum = rowNum+2;
//					 rowNum = excelExportUtil.writeTileCaption("CHART", rowNum, sheet,styls);
					boolean createHeadersAndFooters = true;
					if (createHeadersAndFooters)
						if (!tilesVb.getIsDrillDown())
							rowNum = rowNum + 1;
					rowNum = ExcelExportUtil.writeHeadersRA(reportsVb, colHeaderslst, rowNum, sheet, styls, colTypes,
							columnWidths);
					headerCnt = rowNum;

					// ++rowNum;
					if (createHeadersAndFooters)
						rowNum = ExcelExportUtil.writeReportDataRA(workBook, reportsVb, colHeaderslst, dataLst, sheet,
								rowNum, styls, colTypes, columnWidths, false, assetFolderUrl);

					for (int i = 0; i < colTypes.size(); i++) {
						Row row = sheet.getRow(rowNum);
						if (row != null) {
							Cell cell = row.getCell(i);
							if (cell != null) {
								sheet.autoSizeColumn(i);
							}
						} else {
							sheet.autoSizeColumn(i);
						}
					}
				}
			}

			String filePath = System.getProperty("java.io.tmpdir");
			if (!ValidationUtil.isValid(filePath)) {
				filePath = System.getenv("TMP");
			}
			if (ValidationUtil.isValid(filePath)) {
				filePath = filePath + File.separator;
			}
			File lFile = new File(
					filePath + ValidationUtil.encode("Dashboard_Export") + "_" + visionUsersVb.getVisionId() + ".xlsx");
			if (lFile.exists()) {
				lFile.delete();
			}
			lFile.createNewFile();
			FileOutputStream fileOS = new FileOutputStream(lFile);
			workBook.write(fileOS);
			fileOS.flush();
			fileOS.close();
			exceptionCode.setResponse(filePath);
			exceptionCode.setOtherInfo("Dashboard_Export" + "_" + visionUsersVb.getVisionId());
			exceptionCode.setErrorCode(Constants.SUCCESSFUL_OPERATION);
			exceptionCode.setErrorMsg("Success");
		} catch (Exception e) {
			exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
			exceptionCode.setErrorMsg(e.getMessage());
		}
		return exceptionCode;
	}

	protected ExceptionCode doValidate(DashboardVb vObject) {
		ExceptionCode exceptionCode = new ExceptionCode();
		String operation = vObject.getActionType();
		String srtRestrion = commonDao.getRestrictionsByUsers("9999", operation);
		if (!"Y".equalsIgnoreCase(srtRestrion)) {
			exceptionCode = new ExceptionCode();
			exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
			exceptionCode.setErrorMsg(operation + " " + Constants.userRestrictionMsg);
			return exceptionCode;
		}
		return exceptionCode;
	}

	public ReportsVb setPromptValues(DashboardTilesVb dashboardVb) {
		ReportsVb reportsVb = new ReportsVb();
		try {
			reportsVb.setReportId(dashboardVb.getDashboardId());
			reportsVb.setPromptValue1(dashboardVb.getPromptValue1());
			reportsVb.setPromptValue2(dashboardVb.getPromptValue2());
			reportsVb.setPromptValue3(dashboardVb.getPromptValue3());
			reportsVb.setPromptValue4(dashboardVb.getPromptValue4());
			reportsVb.setPromptValue5(dashboardVb.getPromptValue5());
			reportsVb.setPromptValue6(dashboardVb.getPromptValue6());
			reportsVb.setPromptValue7(dashboardVb.getPromptValue7());
			reportsVb.setPromptValue8(dashboardVb.getPromptValue8());
			reportsVb.setPromptValue9(dashboardVb.getPromptValue9());
			reportsVb.setPromptValue10(dashboardVb.getPromptValue10());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reportsVb;
	}

	public void insertReportsAudit(ReportsVb reportsVb, String errorMsg, String string) {
		dashboardsDao.insertReportsAudit(reportsVb, errorMsg, string);
	};
	
}
