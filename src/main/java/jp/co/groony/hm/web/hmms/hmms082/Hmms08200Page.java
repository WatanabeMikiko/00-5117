package jp.co.groony.hm.web.hmms.hmms082;

import java.io.File;
import java.sql.Timestamp;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.FileItemFactory;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;
import org.apache.log4j.Logger;

import jp.co.groony.hm.HmConst;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;


/**
 * 電子カルテ 端末接続 ページクラス
 * @author shirokawa
 */
public class Hmms08200Page extends Hmms082Page {

/*----------------------------------------------*/
/* 変数		    								*/
/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms08200Page.class);

	/**
	 * 定数 カルテ保存OK
	 */
	public static final String KARTE_SAVE_OK = "1";
	/**
	 * 定数 カルテ保存排他エラー
	 */
	public static final String KARTE_SAVE_EXCLUSIVE = "2";

/*----------------------------------------------*/
/* ロジック	    								*/
/*----------------------------------------------*/
	/**
	 * ロジッククラス
	 */
	public transient Hmms08200Logic hmms08200Logic;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * POSTによりリクエストされる為、initializeではなくprerenderを開始メソッドとする。
	 *
	 * @return
	 * @throws Exception
	 */
	public Class<Hmms08200Page> prerender() throws Exception {

		try{
			// 電子カルテデータ作成
			this.karteData();
		}catch(Exception e){
			logger.error(this.getParameterLog(), e);
			throw e;
		}

		return null;
	}

	/**
	 * 電子カルテデータ作成
	 */
	private void karteData() throws Exception {

		if (!ServletFileUpload.isMultipartContent(this.request)) {
			String mode = this.request.getParameter("m");
			if(GrStr.isBlank(mode))throw new Exception("mパラメータなしエラー");

			//電子カルテ基本情報
			if("karte".equals(mode)){
				Integer companyCd = Integer.parseInt(this.request.getParameter("c"));
				Integer officeCd = Integer.parseInt(this.request.getParameter("o"));
				String termId = this.request.getParameter("t");
				Long reservationCd = Long.parseLong(this.request.getParameter("r"));

				String response = this.hmms08200Logic.karteResponse(companyCd, officeCd, termId, reservationCd);

				//処理結果出力
				this.responseWrite(response);

			}
			//ユーザ画像
			else if("userImage".equals(mode)){
				Integer companyCd = Integer.parseInt(this.request.getParameter("c"));
				String userId = this.request.getParameter("l");

				String imagePath = this.hmms08200Logic.userImagePath(companyCd, userId);

				//ファイル出力
				this.responseFile(imagePath);

			}
			//電子カルテ一覧（初回）
			else if("karteListFirst".equals(mode)){
				Integer companyCd = Integer.parseInt(this.request.getParameter("c"));
				Integer schOfficeCd = Integer.parseInt(this.request.getParameter("so"));
				String kaiinNo = this.request.getParameter("k");
				Integer year = Integer.parseInt(this.request.getParameter("year"));
				Integer limit = Integer.parseInt(this.request.getParameter("limit"));
				Integer officeCd = null;
				String termId = null;
				Long reservationCd = null;
				if(this.request.getParameter("o") != null && this.request.getParameter("t") != null && this.request.getParameter("r") != null){
					officeCd = Integer.parseInt(this.request.getParameter("o"));
					termId = this.request.getParameter("t");
					reservationCd = Long.parseLong(this.request.getParameter("r"));
				}

				String response = this.hmms08200Logic.karteListFirstResponse(companyCd, schOfficeCd, kaiinNo, year, limit, officeCd, termId, reservationCd);

				//処理結果出力
				this.responseWrite(response);

			}
			//電子カルテ一覧
			else if("karteList".equals(mode)){
				Integer companyCd = Integer.parseInt(this.request.getParameter("c"));
				Integer schOfficeCd = Integer.parseInt(this.request.getParameter("so"));
				String kaiinNo = this.request.getParameter("k");
				Integer year = Integer.parseInt(this.request.getParameter("year"));
				Integer offset = Integer.parseInt(this.request.getParameter("offset"));
				Integer limit = Integer.parseInt(this.request.getParameter("limit"));

				String response = this.hmms08200Logic.karteListResponse(companyCd, schOfficeCd, kaiinNo, year, offset, limit);

				//処理結果出力
				this.responseWrite(response);

			}
			//電子カルテ詳細
			else if("karteDetail".equals(mode)){
				Integer companyCd = Integer.parseInt(this.request.getParameter("c"));
				Integer officeCd = Integer.parseInt(this.request.getParameter("o"));
				String termId = this.request.getParameter("t");
				Long reservationCd = Long.parseLong(this.request.getParameter("r"));
				String userId = this.request.getParameter("l");

				String response = this.hmms08200Logic.karteDetailResponse(companyCd, officeCd, termId, reservationCd, userId);

				//処理結果出力
				this.responseWrite(response);

			}
			//電子カルテ画像
			else if("karteImage".equals(mode)){
				Integer companyCd = Integer.parseInt(this.request.getParameter("c"));
				Integer officeCd = Integer.parseInt(this.request.getParameter("o"));
				String path = this.request.getParameter("path");

				String imagePath = this.hmms08200Logic.karteImagePath(companyCd, officeCd, path);

				//ファイル出力
				this.responseFile(imagePath);

			}
			//エラーログ
			else if("errorLog".equals(mode)){
				Integer companyCd = Integer.parseInt(this.request.getParameter("c"));
				String log = this.request.getParameter("log");

				this.hmms08200Logic.logSave(companyCd, log);

				//処理結果出力
				this.responseWrite("");

			}
			//電子カルテ画像一覧
			else if("karteImageList".equals(mode)){
				Integer companyCd = Integer.parseInt(this.request.getParameter("c"));
				Integer schOfficeCd = Integer.parseInt(this.request.getParameter("so"));
				String kaiinNo = this.request.getParameter("k");
				Integer offset = Integer.parseInt(this.request.getParameter("offset"));
				Timestamp startDate = null;
				Timestamp endDate = null;
				if(this.request.getParameter("startDate") != null && this.request.getParameter("endDate") != null){
					startDate = new Timestamp(Long.parseLong(this.request.getParameter("startDate")));
					endDate = new Timestamp(Long.parseLong(this.request.getParameter("endDate")));
				}

				String response = this.hmms08200Logic.karteImageListResponse(companyCd, schOfficeCd, kaiinNo, startDate, endDate, offset);

				//処理結果出力
				this.responseWrite(response);

			}
			//パラメータ不正
			else throw new Exception("mパラメータ不正:" + mode);

			// レスポンス出力が完了したことを通知する。
			this.responseComplete();

		}else{

			HashMap<String, String> parameterMap = new HashMap<String, String>();
			HashMap<String, File> uploadImage = new HashMap<String, File>();

			String tempFolder =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
				File.separator +
				HmConst.PUT_TABLET_DIRECTORY +
				File.separator +
				HmConst.TEMP_FOLDER_NAME +
				File.separator +
				GrDate.timestampToStr(GrDate.getSysTimestamp(), "yyyyMMddHHmmssS") +
				File.separator;
			GrFile.makeDirectory(tempFolder);

			FileItemFactory factory = new DiskFileItemFactory();
			ServletFileUpload upload = new ServletFileUpload( factory );
			@SuppressWarnings("unchecked")
			List<FileItem> uploadItems = upload.parseRequest(this.request);
			for(FileItem uploadItem : uploadItems){
				if(uploadItem.isFormField()){
					parameterMap.put(uploadItem.getFieldName(), uploadItem.getString("UTF-8"));
				}else{
					File file = new File(tempFolder + uploadItem.getName());
					uploadItem.write(file);
					uploadImage.put(uploadItem.getFieldName(), file);
				}
			}

			String mode = parameterMap.get("m");
			if(GrStr.isBlank(mode))throw new Exception("mパラメータなしエラー");

			//電子カルテ保存
			if("karteSave".equals(mode)){
				Integer companyCd = Integer.parseInt(parameterMap.get("c"));
				Integer officeCd = Integer.parseInt(parameterMap.get("o"));
				String termId = parameterMap.get("t");
				Long reservationCd = Long.parseLong(parameterMap.get("r"));
				String userId = parameterMap.get("l");
				Timestamp timestamp = null;
				if(parameterMap.containsKey("timestamp")){
					timestamp = new Timestamp(Long.parseLong(parameterMap.get("timestamp")));
				}
				boolean serverSave = Boolean.parseBoolean(parameterMap.get("serverSave"));
				boolean imageDefault1 = Boolean.parseBoolean(parameterMap.get("imageDefault1"));
				boolean imageDefault2 = Boolean.parseBoolean(parameterMap.get("imageDefault2"));
				boolean imageDefault3 = Boolean.parseBoolean(parameterMap.get("imageDefault3"));
				boolean imageDefault4 = Boolean.parseBoolean(parameterMap.get("imageDefault4"));
				boolean image1LiveMembersDispFlag = Boolean.parseBoolean(parameterMap.get("image1LiveMembersDispFlag"));
				boolean image2LiveMembersDispFlag = Boolean.parseBoolean(parameterMap.get("image2LiveMembersDispFlag"));
				boolean image3LiveMembersDispFlag = Boolean.parseBoolean(parameterMap.get("image3LiveMembersDispFlag"));
				boolean image4LiveMembersDispFlag = Boolean.parseBoolean(parameterMap.get("image4LiveMembersDispFlag"));

				// #1345 JEPC様カスタマイズ案件(iOS版電子カルテ)
				boolean image05LiveMembersDispFlag = Boolean.parseBoolean(parameterMap.get("image05LiveMembersDispFlag"));
				boolean image06LiveMembersDispFlag = Boolean.parseBoolean(parameterMap.get("image06LiveMembersDispFlag"));
				boolean image07LiveMembersDispFlag = Boolean.parseBoolean(parameterMap.get("image07LiveMembersDispFlag"));
				boolean image08LiveMembersDispFlag = Boolean.parseBoolean(parameterMap.get("image08LiveMembersDispFlag"));
				boolean image09LiveMembersDispFlag = Boolean.parseBoolean(parameterMap.get("image09LiveMembersDispFlag"));
				boolean image10LiveMembersDispFlag = Boolean.parseBoolean(parameterMap.get("image10LiveMembersDispFlag"));
				boolean image11LiveMembersDispFlag = Boolean.parseBoolean(parameterMap.get("image11LiveMembersDispFlag"));
				boolean image12LiveMembersDispFlag = Boolean.parseBoolean(parameterMap.get("image12LiveMembersDispFlag"));
				boolean image13LiveMembersDispFlag = Boolean.parseBoolean(parameterMap.get("image13LiveMembersDispFlag"));
				boolean image14LiveMembersDispFlag = Boolean.parseBoolean(parameterMap.get("image14LiveMembersDispFlag"));
				boolean image15LiveMembersDispFlag = Boolean.parseBoolean(parameterMap.get("image15LiveMembersDispFlag"));
				boolean image16LiveMembersDispFlag = Boolean.parseBoolean(parameterMap.get("image16LiveMembersDispFlag"));
				boolean image17LiveMembersDispFlag = Boolean.parseBoolean(parameterMap.get("image17LiveMembersDispFlag"));
				boolean image18LiveMembersDispFlag = Boolean.parseBoolean(parameterMap.get("image18LiveMembersDispFlag"));
				boolean image19LiveMembersDispFlag = Boolean.parseBoolean(parameterMap.get("image19LiveMembersDispFlag"));
				boolean image20LiveMembersDispFlag = Boolean.parseBoolean(parameterMap.get("image20LiveMembersDispFlag"));
				boolean image21LiveMembersDispFlag = Boolean.parseBoolean(parameterMap.get("image21LiveMembersDispFlag"));
				boolean image22LiveMembersDispFlag = Boolean.parseBoolean(parameterMap.get("image22LiveMembersDispFlag"));
				boolean image23LiveMembersDispFlag = Boolean.parseBoolean(parameterMap.get("image23LiveMembersDispFlag"));
				boolean image24LiveMembersDispFlag = Boolean.parseBoolean(parameterMap.get("image24LiveMembersDispFlag"));
				boolean image25LiveMembersDispFlag = Boolean.parseBoolean(parameterMap.get("image25LiveMembersDispFlag"));
				boolean image26LiveMembersDispFlag = Boolean.parseBoolean(parameterMap.get("image26LiveMembersDispFlag"));
				boolean image27LiveMembersDispFlag = Boolean.parseBoolean(parameterMap.get("image27LiveMembersDispFlag"));
				boolean image28LiveMembersDispFlag = Boolean.parseBoolean(parameterMap.get("image28LiveMembersDispFlag"));
				boolean image29LiveMembersDispFlag = Boolean.parseBoolean(parameterMap.get("image29LiveMembersDispFlag"));
				boolean image30LiveMembersDispFlag = Boolean.parseBoolean(parameterMap.get("image30LiveMembersDispFlag"));
				boolean image31LiveMembersDispFlag = Boolean.parseBoolean(parameterMap.get("image31LiveMembersDispFlag"));
				boolean image32LiveMembersDispFlag = Boolean.parseBoolean(parameterMap.get("image32LiveMembersDispFlag"));
				boolean image33LiveMembersDispFlag = Boolean.parseBoolean(parameterMap.get("image33LiveMembersDispFlag"));
				boolean image34LiveMembersDispFlag = Boolean.parseBoolean(parameterMap.get("image34LiveMembersDispFlag"));
				boolean image35LiveMembersDispFlag = Boolean.parseBoolean(parameterMap.get("image35LiveMembersDispFlag"));
				boolean image36LiveMembersDispFlag = Boolean.parseBoolean(parameterMap.get("image36LiveMembersDispFlag"));
				boolean image37LiveMembersDispFlag = Boolean.parseBoolean(parameterMap.get("image37LiveMembersDispFlag"));
				boolean image38LiveMembersDispFlag = Boolean.parseBoolean(parameterMap.get("image38LiveMembersDispFlag"));
				boolean image39LiveMembersDispFlag = Boolean.parseBoolean(parameterMap.get("image39LiveMembersDispFlag"));
				boolean image40LiveMembersDispFlag = Boolean.parseBoolean(parameterMap.get("image40LiveMembersDispFlag"));
				boolean image41LiveMembersDispFlag = Boolean.parseBoolean(parameterMap.get("image41LiveMembersDispFlag"));
				boolean image42LiveMembersDispFlag = Boolean.parseBoolean(parameterMap.get("image42LiveMembersDispFlag"));
				boolean image43LiveMembersDispFlag = Boolean.parseBoolean(parameterMap.get("image43LiveMembersDispFlag"));
				boolean image44LiveMembersDispFlag = Boolean.parseBoolean(parameterMap.get("image44LiveMembersDispFlag"));
				boolean image45LiveMembersDispFlag = Boolean.parseBoolean(parameterMap.get("image45LiveMembersDispFlag"));
				boolean image46LiveMembersDispFlag = Boolean.parseBoolean(parameterMap.get("image46LiveMembersDispFlag"));
				boolean image47LiveMembersDispFlag = Boolean.parseBoolean(parameterMap.get("image47LiveMembersDispFlag"));
				boolean image48LiveMembersDispFlag = Boolean.parseBoolean(parameterMap.get("image48LiveMembersDispFlag"));
				boolean image49LiveMembersDispFlag = Boolean.parseBoolean(parameterMap.get("image49LiveMembersDispFlag"));
				boolean image50LiveMembersDispFlag = Boolean.parseBoolean(parameterMap.get("image50LiveMembersDispFlag"));

				String imagePath1 = null;
				if(parameterMap.containsKey("imagePath1")){
					imagePath1 = parameterMap.get("imagePath1");
				}
				String imagePath2 = null;
				if(parameterMap.containsKey("imagePath2")){
					imagePath2 = parameterMap.get("imagePath2");
				}
				String imagePath3 = null;
				if(parameterMap.containsKey("imagePath3")){
					imagePath3 = parameterMap.get("imagePath3");
				}
				String imagePath4 = null;
				if(parameterMap.containsKey("imagePath4")){
					imagePath4 = parameterMap.get("imagePath4");
				}

				// #1345 JEPC様カスタマイズ案件(iOS版電子カルテ)
				String imagePath05 = null;
				if(parameterMap.containsKey("imagePath05")){
					imagePath05 = parameterMap.get("imagePath05");
				}
				String imagePath06 = null;
				if(parameterMap.containsKey("imagePath06")){
					imagePath06 = parameterMap.get("imagePath06");
				}
				String imagePath07 = null;
				if(parameterMap.containsKey("imagePath07")){
					imagePath07 = parameterMap.get("imagePath07");
				}
				String imagePath08 = null;
				if(parameterMap.containsKey("imagePath08")){
					imagePath08 = parameterMap.get("imagePath08");
				}
				String imagePath09 = null;
				if(parameterMap.containsKey("imagePath09")){
					imagePath09 = parameterMap.get("imagePath09");
				}
				String imagePath10 = null;
				if(parameterMap.containsKey("imagePath10")){
					imagePath10 = parameterMap.get("imagePath10");
				}
				String imagePath11 = null;
				if(parameterMap.containsKey("imagePath11")){
					imagePath11 = parameterMap.get("imagePath11");
				}
				String imagePath12 = null;
				if(parameterMap.containsKey("imagePath12")){
					imagePath12 = parameterMap.get("imagePath12");
				}
				String imagePath13 = null;
				if(parameterMap.containsKey("imagePath13")){
					imagePath13 = parameterMap.get("imagePath13");
				}
				String imagePath14 = null;
				if(parameterMap.containsKey("imagePath14")){
					imagePath14 = parameterMap.get("imagePath14");
				}
				String imagePath15 = null;
				if(parameterMap.containsKey("imagePath15")){
					imagePath15 = parameterMap.get("imagePath15");
				}
				String imagePath16 = null;
				if(parameterMap.containsKey("imagePath16")){
					imagePath16 = parameterMap.get("imagePath16");
				}
				String imagePath17 = null;
				if(parameterMap.containsKey("imagePath17")){
					imagePath17 = parameterMap.get("imagePath17");
				}
				String imagePath18 = null;
				if(parameterMap.containsKey("imagePath18")){
					imagePath18 = parameterMap.get("imagePath18");
				}
				String imagePath19 = null;
				if(parameterMap.containsKey("imagePath19")){
					imagePath19 = parameterMap.get("imagePath19");
				}
				String imagePath20 = null;
				if(parameterMap.containsKey("imagePath20")){
					imagePath20 = parameterMap.get("imagePath20");
				}
				String imagePath21 = null;
				if(parameterMap.containsKey("imagePath21")){
					imagePath21 = parameterMap.get("imagePath21");
				}
				String imagePath22 = null;
				if(parameterMap.containsKey("imagePath22")){
					imagePath22 = parameterMap.get("imagePath22");
				}
				String imagePath23 = null;
				if(parameterMap.containsKey("imagePath23")){
					imagePath23 = parameterMap.get("imagePath23");
				}
				String imagePath24 = null;
				if(parameterMap.containsKey("imagePath24")){
					imagePath24 = parameterMap.get("imagePath24");
				}
				String imagePath25 = null;
				if(parameterMap.containsKey("imagePath25")){
					imagePath25 = parameterMap.get("imagePath25");
				}
				String imagePath26 = null;
				if(parameterMap.containsKey("imagePath26")){
					imagePath26 = parameterMap.get("imagePath26");
				}
				String imagePath27 = null;
				if(parameterMap.containsKey("imagePath27")){
					imagePath27 = parameterMap.get("imagePath27");
				}
				String imagePath28 = null;
				if(parameterMap.containsKey("imagePath28")){
					imagePath28 = parameterMap.get("imagePath28");
				}
				String imagePath29 = null;
				if(parameterMap.containsKey("imagePath29")){
					imagePath29 = parameterMap.get("imagePath29");
				}
				String imagePath30 = null;
				if(parameterMap.containsKey("imagePath30")){
					imagePath30 = parameterMap.get("imagePath30");
				}
				String imagePath31 = null;
				if(parameterMap.containsKey("imagePath31")){
					imagePath31 = parameterMap.get("imagePath31");
				}
				String imagePath32 = null;
				if(parameterMap.containsKey("imagePath32")){
					imagePath32 = parameterMap.get("imagePath32");
				}
				String imagePath33 = null;
				if(parameterMap.containsKey("imagePath33")){
					imagePath33 = parameterMap.get("imagePath33");
				}
				String imagePath34 = null;
				if(parameterMap.containsKey("imagePath34")){
					imagePath34 = parameterMap.get("imagePath34");
				}
				String imagePath35 = null;
				if(parameterMap.containsKey("imagePath35")){
					imagePath35 = parameterMap.get("imagePath35");
				}
				String imagePath36 = null;
				if(parameterMap.containsKey("imagePath36")){
					imagePath36 = parameterMap.get("imagePath36");
				}
				String imagePath37 = null;
				if(parameterMap.containsKey("imagePath37")){
					imagePath37 = parameterMap.get("imagePath37");
				}
				String imagePath38 = null;
				if(parameterMap.containsKey("imagePath38")){
					imagePath38 = parameterMap.get("imagePath38");
				}
				String imagePath39 = null;
				if(parameterMap.containsKey("imagePath39")){
					imagePath39 = parameterMap.get("imagePath39");
				}
				String imagePath40 = null;
				if(parameterMap.containsKey("imagePath40")){
					imagePath40 = parameterMap.get("imagePath40");
				}
				String imagePath41 = null;
				if(parameterMap.containsKey("imagePath41")){
					imagePath41 = parameterMap.get("imagePath41");
				}
				String imagePath42 = null;
				if(parameterMap.containsKey("imagePath42")){
					imagePath42 = parameterMap.get("imagePath42");
				}
				String imagePath43 = null;
				if(parameterMap.containsKey("imagePath43")){
					imagePath43 = parameterMap.get("imagePath43");
				}
				String imagePath44 = null;
				if(parameterMap.containsKey("imagePath44")){
					imagePath44 = parameterMap.get("imagePath44");
				}
				String imagePath45 = null;
				if(parameterMap.containsKey("imagePath45")){
					imagePath45 = parameterMap.get("imagePath45");
				}
				String imagePath46 = null;
				if(parameterMap.containsKey("imagePath46")){
					imagePath46 = parameterMap.get("imagePath46");
				}
				String imagePath47 = null;
				if(parameterMap.containsKey("imagePath47")){
					imagePath47 = parameterMap.get("imagePath47");
				}
				String imagePath48 = null;
				if(parameterMap.containsKey("imagePath48")){
					imagePath48 = parameterMap.get("imagePath48");
				}
				String imagePath49 = null;
				if(parameterMap.containsKey("imagePath49")){
					imagePath49 = parameterMap.get("imagePath49");
				}
				String imagePath50 = null;
				if(parameterMap.containsKey("imagePath50")){
					imagePath50 = parameterMap.get("imagePath50");
				}
				String videoPath01 = null;
				if(parameterMap.containsKey("videoPath01")){
					videoPath01 = parameterMap.get("videoPath01");
				}
				String videoPath02 = null;
				if(parameterMap.containsKey("videoPath02")){
					videoPath02 = parameterMap.get("videoPath02");
				}
				String videoPath03 = null;
				if(parameterMap.containsKey("videoPath03")){
					videoPath03 = parameterMap.get("videoPath03");
				}
				String videoPath04 = null;
				if(parameterMap.containsKey("videoPath04")){
					videoPath04 = parameterMap.get("videoPath04");
				}
				String videoPath05 = null;
				if(parameterMap.containsKey("videoPath05")){
					videoPath05 = parameterMap.get("videoPath05");
				}
				String videoPath06 = null;
				if(parameterMap.containsKey("videoPath06")){
					videoPath06 = parameterMap.get("videoPath06");
				}
				String videoPath07 = null;
				if(parameterMap.containsKey("videoPath07")){
					videoPath07 = parameterMap.get("videoPath07");
				}
				String videoPath08 = null;
				if(parameterMap.containsKey("videoPath08")){
					videoPath08 = parameterMap.get("videoPath08");
				}
				String videoPath09 = null;
				if(parameterMap.containsKey("videoPath09")){
					videoPath09 = parameterMap.get("videoPath09");
				}
				String videoPath10 = null;
				if(parameterMap.containsKey("videoPath10")){
					videoPath10 = parameterMap.get("videoPath10");
				}
				String videoPath11 = null;
				if(parameterMap.containsKey("videoPath11")){
					videoPath11 = parameterMap.get("videoPath11");
				}
				String videoPath12 = null;
				if(parameterMap.containsKey("videoPath12")){
					videoPath12 = parameterMap.get("videoPath12");
				}
				String videoPath13 = null;
				if(parameterMap.containsKey("videoPath13")){
					videoPath13 = parameterMap.get("videoPath13");
				}
				String videoPath14 = null;
				if(parameterMap.containsKey("videoPath14")){
					videoPath14 = parameterMap.get("videoPath14");
				}
				String videoPath15 = null;
				if(parameterMap.containsKey("videoPath15")){
					videoPath15 = parameterMap.get("videoPath15");
				}
				String videoPath16 = null;
				if(parameterMap.containsKey("videoPath16")){
					videoPath16 = parameterMap.get("videoPath16");
				}
				String videoPath17 = null;
				if(parameterMap.containsKey("videoPath17")){
					videoPath17 = parameterMap.get("videoPath17");
				}
				String videoPath18 = null;
				if(parameterMap.containsKey("videoPath18")){
					videoPath18 = parameterMap.get("videoPath18");
				}
				String videoPath19 = null;
				if(parameterMap.containsKey("videoPath19")){
					videoPath19 = parameterMap.get("videoPath19");
				}
				String videoPath20 = null;
				if(parameterMap.containsKey("videoPath20")){
					videoPath20 = parameterMap.get("videoPath20");
				}
				String videoPath21 = null;
				if(parameterMap.containsKey("videoPath21")){
					videoPath21 = parameterMap.get("videoPath21");
				}
				String videoPath22 = null;
				if(parameterMap.containsKey("videoPath22")){
					videoPath22 = parameterMap.get("videoPath22");
				}
				String videoPath23 = null;
				if(parameterMap.containsKey("videoPath23")){
					videoPath23 = parameterMap.get("videoPath23");
				}
				String videoPath24 = null;
				if(parameterMap.containsKey("videoPath24")){
					videoPath24 = parameterMap.get("videoPath24");
				}
				String videoPath25 = null;
				if(parameterMap.containsKey("videoPath25")){
					videoPath25 = parameterMap.get("videoPath25");
				}
				String videoPath26 = null;
				if(parameterMap.containsKey("videoPath26")){
					videoPath26 = parameterMap.get("videoPath26");
				}
				String videoPath27 = null;
				if(parameterMap.containsKey("videoPath27")){
					videoPath27 = parameterMap.get("videoPath27");
				}
				String videoPath28 = null;
				if(parameterMap.containsKey("videoPath28")){
					videoPath28 = parameterMap.get("videoPath28");
				}
				String videoPath29 = null;
				if(parameterMap.containsKey("videoPath29")){
					videoPath29 = parameterMap.get("videoPath29");
				}
				String videoPath30 = null;
				if(parameterMap.containsKey("videoPath30")){
					videoPath30 = parameterMap.get("videoPath30");
				}
				String videoPath31 = null;
				if(parameterMap.containsKey("videoPath31")){
					videoPath31 = parameterMap.get("videoPath31");
				}
				String videoPath32 = null;
				if(parameterMap.containsKey("videoPath32")){
					videoPath32 = parameterMap.get("videoPath32");
				}
				String videoPath33 = null;
				if(parameterMap.containsKey("videoPath33")){
					videoPath33 = parameterMap.get("videoPath33");
				}
				String videoPath34 = null;
				if(parameterMap.containsKey("videoPath34")){
					videoPath34 = parameterMap.get("videoPath34");
				}
				String videoPath35 = null;
				if(parameterMap.containsKey("videoPath35")){
					videoPath35 = parameterMap.get("videoPath35");
				}
				String videoPath36 = null;
				if(parameterMap.containsKey("videoPath36")){
					videoPath36 = parameterMap.get("videoPath36");
				}
				String videoPath37 = null;
				if(parameterMap.containsKey("videoPath37")){
					videoPath37 = parameterMap.get("videoPath37");
				}
				String videoPath38 = null;
				if(parameterMap.containsKey("videoPath38")){
					videoPath38 = parameterMap.get("videoPath38");
				}
				String videoPath39 = null;
				if(parameterMap.containsKey("videoPath39")){
					videoPath39 = parameterMap.get("videoPath39");
				}
				String videoPath40 = null;
				if(parameterMap.containsKey("videoPath40")){
					videoPath40 = parameterMap.get("videoPath40");
				}
				String videoPath41 = null;
				if(parameterMap.containsKey("videoPath41")){
					videoPath41 = parameterMap.get("videoPath41");
				}
				String videoPath42 = null;
				if(parameterMap.containsKey("videoPath42")){
					videoPath42 = parameterMap.get("videoPath42");
				}
				String videoPath43 = null;
				if(parameterMap.containsKey("videoPath43")){
					videoPath43 = parameterMap.get("videoPath43");
				}
				String videoPath44 = null;
				if(parameterMap.containsKey("videoPath44")){
					videoPath44 = parameterMap.get("videoPath44");
				}
				String videoPath45 = null;
				if(parameterMap.containsKey("videoPath45")){
					videoPath45 = parameterMap.get("videoPath45");
				}
				String videoPath46 = null;
				if(parameterMap.containsKey("videoPath46")){
					videoPath46 = parameterMap.get("videoPath46");
				}
				String videoPath47 = null;
				if(parameterMap.containsKey("videoPath47")){
					videoPath47 = parameterMap.get("videoPath47");
				}
				String videoPath48 = null;
				if(parameterMap.containsKey("videoPath48")){
					videoPath48 = parameterMap.get("videoPath48");
				}
				String videoPath49 = null;
				if(parameterMap.containsKey("videoPath49")){
					videoPath49 = parameterMap.get("videoPath49");
				}
				String videoPath50 = null;
				if(parameterMap.containsKey("videoPath50")){
					videoPath50 = parameterMap.get("videoPath50");
				}

//				// #1345 JEPC様カスタマイズ案件(iOS版電子カルテ)
//				String imagePathEx[];
//				boolean imageLiveMembersDispFlagEx[];
//				int imagesNum = this.hmms08200Logic.getImagesNum(companyCd);
//				if (imagesNum > 4) {
//					imagePathEx = new String[imagesNum - 4];
//					imageLiveMembersDispFlagEx = new boolean[imagesNum - 4];
//					for (int i = 0; i < imagesNum - 4; i++) {
//						String imagePathKeyword = "imagePath" + String.format("%02d", i + 4 + 1);
//						String imageLMDispKeyword = "image" + String.format("%02d", i + 4 + 1) + "LiveMembersDispFlag";
//						if (parameterMap.containsKey(imagePathKeyword)) {
//							imagePathEx[i] = parameterMap.get(imagePathKeyword);
//						}
//						if (parameterMap.containsKey(imageLMDispKeyword)) {
//							imageLiveMembersDispFlagEx[i] = Boolean.parseBoolean(parameterMap.get(imageLMDispKeyword));
//						}
//					}
//				} else {
//					imagePathEx = null;
//					imageLiveMembersDispFlagEx = null;
//				}
//
//				String videoPathEx[];
//				if (this.hmms08200Logic.isVideoEntry(companyCd)) {
//					videoPathEx = new String[imagesNum];
//					for (int i = 0; i < imagesNum; i++) {
//						String videoPathKeyword = "videoPath" + String.format("%02d", i + 1);
//						if (parameterMap.containsKey(videoPathKeyword)) {
//							videoPathEx[i] = parameterMap.get(videoPathKeyword);
//						}
//					}
//				} else {
//					videoPathEx = null;
//				}

				String memoText = null;
				if(parameterMap.containsKey("memoText")){
					memoText = parameterMap.get("memoText");
				}
				String featureListJson = parameterMap.get("featureList");

				String response = this.hmms08200Logic.karteSave(companyCd, officeCd, termId, reservationCd, userId, serverSave, timestamp,
						imageDefault1, imageDefault2, imageDefault3, imageDefault4,
						image1LiveMembersDispFlag, image2LiveMembersDispFlag, image3LiveMembersDispFlag, image4LiveMembersDispFlag,
						image05LiveMembersDispFlag, image06LiveMembersDispFlag, image07LiveMembersDispFlag,
						image08LiveMembersDispFlag, image09LiveMembersDispFlag, image10LiveMembersDispFlag,
						image11LiveMembersDispFlag, image12LiveMembersDispFlag, image13LiveMembersDispFlag,
						image14LiveMembersDispFlag, image15LiveMembersDispFlag, image16LiveMembersDispFlag,
						image17LiveMembersDispFlag, image18LiveMembersDispFlag, image19LiveMembersDispFlag,
						image20LiveMembersDispFlag, image21LiveMembersDispFlag, image22LiveMembersDispFlag,
						image23LiveMembersDispFlag, image24LiveMembersDispFlag, image25LiveMembersDispFlag,
						image26LiveMembersDispFlag, image27LiveMembersDispFlag, image28LiveMembersDispFlag,
						image29LiveMembersDispFlag, image30LiveMembersDispFlag, image31LiveMembersDispFlag,
						image32LiveMembersDispFlag, image33LiveMembersDispFlag, image34LiveMembersDispFlag,
						image35LiveMembersDispFlag, image36LiveMembersDispFlag, image37LiveMembersDispFlag,
						image38LiveMembersDispFlag, image39LiveMembersDispFlag, image40LiveMembersDispFlag,
						image41LiveMembersDispFlag, image42LiveMembersDispFlag, image43LiveMembersDispFlag,
						image44LiveMembersDispFlag, image45LiveMembersDispFlag, image46LiveMembersDispFlag,
						image47LiveMembersDispFlag, image48LiveMembersDispFlag, image49LiveMembersDispFlag,
						image50LiveMembersDispFlag, imagePath1, imagePath2, imagePath3, imagePath4, imagePath05,
						imagePath06, imagePath07, imagePath08, imagePath09, imagePath10, imagePath11, imagePath12,
						imagePath13, imagePath14, imagePath15, imagePath16, imagePath17, imagePath18, imagePath19,
						imagePath20, imagePath21, imagePath22, imagePath23, imagePath24, imagePath25, imagePath26,
						imagePath27, imagePath28, imagePath29, imagePath30, imagePath31, imagePath32, imagePath33,
						imagePath34, imagePath35, imagePath36, imagePath37, imagePath38, imagePath39, imagePath40,
						imagePath41, imagePath42, imagePath43, imagePath44, imagePath45, imagePath46, imagePath47,
						imagePath48, imagePath49, imagePath50, videoPath01, videoPath02, videoPath03, videoPath04,
						videoPath05, videoPath06, videoPath07, videoPath08, videoPath09, videoPath10, videoPath11,
						videoPath12, videoPath13, videoPath14, videoPath15, videoPath16, videoPath17, videoPath18,
						videoPath19, videoPath20, videoPath21, videoPath22, videoPath23, videoPath24, videoPath25,
						videoPath26, videoPath27, videoPath28, videoPath29, videoPath30, videoPath31, videoPath32,
						videoPath33, videoPath34, videoPath35, videoPath36, videoPath37, videoPath38, videoPath39,
						videoPath40, videoPath41, videoPath42, videoPath43, videoPath44, videoPath45, videoPath46,
						videoPath47, videoPath48, videoPath49, videoPath50,
						memoText, uploadImage, featureListJson/*, imagePathEx, imageLiveMembersDispFlagEx, videoPathEx*/);

				//処理結果出力
				this.responseWrite(response);
			}
			//パラメータ不正
			else throw new Exception("mパラメータ不正:" + mode);

			// レスポンス出力が完了したことを通知する。
			this.responseComplete();

		}
	}

}
