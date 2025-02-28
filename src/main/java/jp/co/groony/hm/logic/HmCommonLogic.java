/**
 *
 */
package jp.co.groony.hm.logic;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

import javax.imageio.IIOImage;
import javax.imageio.ImageIO;
import javax.imageio.ImageWriteParam;
import javax.imageio.ImageWriter;
import javax.imageio.plugins.jpeg.JPEGImageWriteParam;
import javax.imageio.stream.ImageOutputStream;

import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;
import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.util.UploadedFile;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CHanyouMastDao;
import jp.co.groony.hm.dao.CParamMastDao;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.ParamMastDao;
import jp.co.groony.hm.dao.SalesCourseTicketsDetailsDao;
import jp.co.groony.hm.dao.SalesDao;
import jp.co.groony.hm.dao.SalesDetailsDao;
import jp.co.groony.hm.dao.UParamMastDao;
import jp.co.groony.hm.dto.CHanyouMastDto;
import jp.co.groony.hm.dto.CParamMastDto;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.dto.ParamMastDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesDetailsDto;
import jp.co.groony.hm.dto.SalesDto;
import jp.co.groony.hm.dto.SalesHistoryDto;
import jp.co.groony.hm.dto.UParamMastDto;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrNumeric;
import jp.co.groony.util.GrStr;

/**
 * システム共通ロジック
 * @author Administrator
 *
 */
public class HmCommonLogic {

	private static Logger clog = Logger.getLogger(HmCommonLogic.class);

	/**
	 * 汎用マスタ共通DAO
	 */
	public HanyouMastDao hanyouMastDao;
	/**
	 * 汎用マスタ（会社単位）共通DAO
	 */
	public CHanyouMastDao cHanyouMastDao;
	/**
	 * パラメータマスタ共通DAO
	 */
	public ParamMastDao paramMastDao;
	/**
	 * パラメータマスタ（会社単位）共通DAO
	 */
	public CParamMastDao cParamMastDao;
	/**
	 * パラメータマスタ（ユーザ単位）共通DAO
	 */
	public UParamMastDao uParamMastDao;
	/**
	 * 会社TBL DAO
	 */
	public CompanyDao companyDao;
	/**
	 * 売上テーブルDAO
	 */
	public SalesDao salesDao;
	/**
	 * 売上明細テーブルDAO
	 */
	public SalesDetailsDao salesDetailsDao;
	/**
	 * 販売済コースチケット明細DAO
	 */
	public SalesCourseTicketsDetailsDao salesCourseTicketsDetailsDao;

	/**
	 * 診療詳細区分リスト<br>
	 * ケイズだと [0]新患 [1]再診 [2]再来 ※これを既定値にする
	 */
	private String[] medicalDetailKbnList = new String[3];

	/**
	 * 汎用マスタコード名称取得
	 * @throws IOException
	 */
	public String getItemName(final String hanyouCd, final String itemCd){

		if(GrStr.isBlank(itemCd)){
			return null;
		}

		HanyouMastDto hmDto = this.hanyouMastDao.selectById(hanyouCd, itemCd);
		return hmDto.getItemName();
	}

	/**
	 * 汎用マスタコード名称取得（会社別汎用マスタ）
	 * @throws IOException
	 */
	public String getItemNameCHanyouMast(final Integer companyCd, final String hanyouCd, final String itemCd){

		if(GrStr.isBlank(itemCd)){
			return null;
		}

		CHanyouMastDto chmDto = this.cHanyouMastDao.selectById(companyCd, hanyouCd, itemCd);

		if( null == chmDto ) {
			return null;
		}

		return chmDto.getItemName();
	}

	/**
	 * ビューURLルート取得（絶対パス）
	 * @throws IOException
	 */
	public String getViewUrl() throws IOException{

		HmProp hmProp = new HmProp();
		return hmProp.rPropStr(HmConst.HM_WEBAPP_ROOT_PROPKEY) + HmConst.VIEW_FOLDER__NAME + "/";
	}
	/**
	 * 共通画像URLルート取得（絶対パス）
	 * @throws IOException
	 */
	public String getImageUrl() throws IOException{

		HmProp hmProp = new HmProp();
		return hmProp.rPropStr(HmConst.HM_WEBAPP_ROOT_PROPKEY) + HmConst.IMAGE_FOLDER__NAME + "/";
	}
	/**
	 * ビューURLルート取得（パスタイプ指定）
	 * @param
	 * 		type : ABSOLUTE_PATH(絶対)、RERATIVE_PATH(相対)
	 * @throws IOException
	 */
	public String getViewUrl(String type) throws IOException{

		if(HmConst.ABSOLUTE_PATH.equals(type)){
			return getViewUrl();
		}else if(HmConst.RERATIVE_PATH.equals(type)){
			return "../../../" + HmConst.VIEW_FOLDER__NAME;
		}else{
			return null;
		}
	}
	/**
	 * 共通画像URLルート取得（パスタイプ指定）
	 * @param
	 * 		type : ABSOLUTE_PATH(絶対)、RERATIVE_PATH(相対)
	 * @throws IOException
	 */
	public String getImageUrl(String type) throws IOException{

		if(HmConst.ABSOLUTE_PATH.equals(type)){
			return getImageUrl();
		}else if(HmConst.RERATIVE_PATH.equals(type)){
			return "../../../" + HmConst.IMAGE_FOLDER__NAME;
		}else{
			return null;
		}
	}

	/**
	 * 汎用マスタリストからフォーム用リストへ
	 * @author T.Anzawa
	 * @param companyCd ：会社コード（システム共通の汎用マスタを取得する場合はNULL指定）
	 * @param hanyouCd　：汎用コード（必須）
	 * @return フォーム用リスト
	 */
	public List<FormListDto> getFormList(final Integer companyCd, final String hanyouCd) {

		if(GrStr.isBlank(hanyouCd)){
			return null;
		}

		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		if(null == companyCd){
			//汎用マスタ取得
			final List<HanyouMastDto> hanList = this.hanyouMastDao.selectByHanyouCd(hanyouCd);

	        for(HanyouMastDto hmdto : (List<HanyouMastDto>) hanList)
	        {
	    		final FormListDto fldto = new FormListDto(hmdto.getItemName(), hmdto.getItemCd());
	    		formList.add(fldto);
	        }
		}else{
			//汎用マスタ（会社単位）取得
			final List<CHanyouMastDto> hanList = this.cHanyouMastDao.selectByHanyouCd(companyCd, hanyouCd);

	        for(CHanyouMastDto chmdto : (List<CHanyouMastDto>) hanList)
	        {
	    		final FormListDto fldto = new FormListDto(chmdto.getItemName(), chmdto.getItemCd());
	    		formList.add(fldto);
	        }
		}

		return formList;
	}

	/**
	 * パラメータ取得（文字列）
	 *
	 * ユーザパラメータ→会社パラメータ→システムパラメータの順に探します。
	 *
	 * @param companyCd ：会社コード（システム共通パラメータを取得する場合はNULL指定）
	 * @param hUserId   ：ユーザID（システム共通パラメータ、会社単位のパラメータを取得する場合はNULL指定）
	 * @param paramCd　 ：パラメータコード（必須）
	 * @author T.Anzawa
	 */
	public String getStrParam(final Integer companyCd, final String hUserId, final String paramCd) {

		if(GrStr.isBlank(paramCd)){
			return null;
		}

		String paramValue = null;

		if(null == companyCd && null == hUserId){
			//システム共通パラメータを取得
			final ParamMastDto pdto = this.paramMastDao.selectById(paramCd);
			if(null != pdto){
				paramValue = pdto.getParamValue();
			}
		}else if(null != companyCd && null == hUserId){
			//会社単位のパラメータを取得
			final CParamMastDto cpdto = this.cParamMastDao.selectById(companyCd, paramCd);
			if(null != cpdto){
				paramValue = cpdto.getParamValue();
			}else{
				//システム共通パラメータを取得
				final ParamMastDto pdto = this.paramMastDao.selectById(paramCd);
				if(null != pdto){
					paramValue = pdto.getParamValue();
				}
			}
		}else if(null != companyCd && null != hUserId){
			//ユーザ単位のパラメータを取得
			final UParamMastDto updto = this.uParamMastDao.selectById(companyCd, hUserId, paramCd);
			if(null != updto){
				paramValue = updto.getParamValue();
			}else{
				//会社単位のパラメータを取得
				final CParamMastDto cpdto = this.cParamMastDao.selectById(companyCd, paramCd);
				if(null != cpdto){
					paramValue = cpdto.getParamValue();
				}else{
					//システム共通パラメータを取得
					final ParamMastDto pdto = this.paramMastDao.selectById(paramCd);
					if(null != pdto){
						paramValue = pdto.getParamValue();
					}
				}
			}
		}else{
			paramValue = null;
		}

		return paramValue;
	}

	/**
	 * 共通パラメータDTO取得
	 * @param paramCd　 ：パラメータコード（必須）
	 * @author matuda
	 */
	public ParamMastDto getParam( final String paramCd) {

		if(GrStr.isBlank(paramCd)){
			return null;
		}
		return this.paramMastDao.selectById(paramCd);

	}

	/**
	 * パラメータ取得（数値）
	 *
	 * ユーザパラメータ→会社パラメータ→システムパラメータの順に探します。
	 *
	 * @param companyCd ：会社コード（システム共通パラメータを取得する場合はNULL指定）
	 * @param hUserId   ：ユーザID（システム共通パラメータ、会社単位のパラメータを取得する場合はNULL指定）
	 * @param paramCd　 ：パラメータコード（必須）
	 * @author T.Anzawa
	 */
	public Integer getIntegerParam(final Integer companyCd, final String hUserId, final String paramCd) {

		if(GrStr.isBlank(paramCd)){
			return null;
		}

		Integer paramValue = null;

		if(null == companyCd && null == hUserId){
			//システム共通パラメータを取得
			paramValue = Integer.parseInt(this.getStrParam(null, null, paramCd));
		}else if(null != companyCd && null == hUserId){
			//会社単位のパラメータを取得
			paramValue = Integer.parseInt(this.getStrParam(companyCd, null, paramCd));
		}else if(null != companyCd && null != hUserId){
			//ユーザ単位のパラメータを取得
			paramValue = Integer.parseInt(this.getStrParam(companyCd, hUserId, paramCd));

		}else{
			paramValue = null;
		}

		return paramValue;
	}

	/**
	 * アップロード画像ファイルのヴァリデーション
	 * @param page
	 * @throws SRuntimeException
	 */
	public void validateUploadImg(final UploadedFile uploadedFile)
	throws SRuntimeException{

		if(null != uploadedFile){
			String upfileName = GrFile.getFileName(uploadedFile.getName());
			//アップロードファイル名チェック
			if(GrFile.invalidName(upfileName)){
	    		Object[] args = { upfileName };
	    		throw new SRuntimeException("Wapp0003", args);
			}
			//アップロードファイル種別チェック
			if(!GrFile.isImageFile(upfileName, false)){
	    		Object[] args = { upfileName };
	    		throw new SRuntimeException("Wapp0004", args);
			}
		}
	}

	/**
	 * ファイルアップロード
	 * @author T.Anzawa
	 * @param UploadedFile uploadedFile ：アップロードファイルオブジェクト
	 * @param String wFilePath ：書き込み先ファイル(ファイル名を含む絶対パス)
	 * @throws IOException
	 * @throws SRuntimeException
	 */
	public void uploadFile(final UploadedFile uploadedFile, final String wFilePath)
	throws SRuntimeException, IOException{

		//引数チェック
		if(null == uploadedFile || GrStr.isBlank(wFilePath)){
			throw new SRuntimeException("Eapp0001");
		}

		// shimajiri追加;2010/11/04
		// 容量オーバーのときエラー
		String upLoadMaxSize = this.getParam(HmConst.UPLOAD_FILE_SIZE_MAX).getParamValue();	// アップロード最大値
		// 容量判断
		if(uploadedFile.getSize() >= Integer .parseInt(upLoadMaxSize)){
			// オーバー
			Object object = new Object();
			ArrayList<Object> arrayList = new ArrayList<Object>();
			object = 10;
			arrayList.add(object);
			throw new SRuntimeException("Eapp0042",arrayList.toArray());
		}

		this.uploadFile(uploadedFile, new File(wFilePath));
	}

	/**
	 * ファイルアップロード
	 * @author T.Anzawa
	 * @param UploadedFile uploadedFile ：アップロードファイルオブジェクト
	 * @param File wFile ：書き込み先ファイル
	 * @throws IOException
	 */
	public void uploadFile(final UploadedFile uploadedFile, final File wFile)
	throws IOException, SRuntimeException{

		//引数チェック
		if(null == uploadedFile || null == wFile){
			throw new SRuntimeException("Eapp0001");
		}

		//フォルダの作成
		if( !GrFile.makeDirectory(GrFile.getFolderPath(wFile.getPath())) ){
			throw new SRuntimeException("Eapp0001");
		}

		//添付画像のアップロード
		try {
			uploadedFile.write(wFile);
		} catch (Exception e) {
			System.out.println(e);
			throw new SRuntimeException("Eapp0002");
		}
/*
		//ファイルのアップロード後にファイル名のエンコーディングを変換する
		boolean encflg = true;
		ParamMastDto paramMastDto = paramMastDao.selectById("no.exec.uploadFile.convmv");
		if (paramMastDto != null && paramMastDto.getParamValue().equals("ON")) {
			encflg = false;
		}
		if (encflg) {
			try {
				HmProp hmProp = new HmProp();
				// ホスト名設定
				Connection conn = new Connection(hmProp.rPropStr( HmConst.HMMA_IMAGEMAGICK_HOST ), Integer.valueOf( hmProp.rPropStr( HmConst.HMMA_IMAGEMAGICK_PORT )));
				// ホストに接続
				conn.connect();
				// ユーザ名とパスワードで接続確認
				boolean result = conn.authenticateWithPassword(hmProp.rPropStr( HmConst.HMMA_IMAGEMAGICK_USER ) , hmProp.rPropStr( HmConst.HMMA_IMAGEMAGICK_PASS ) );

				if (result) {
					Session session = conn.openSession();
					session.execCommand("convmv -f eucjp -t utf8 " + wFile.getAbsolutePath() + " --notest");
					session.close();
				}
				conn.close();
			} catch (Exception e) {
				clog.error("ファイルアップロード：" + e.getMessage());
			}
		}
*/
	}

	/**
	 * HTMLで未使用のファイルをフォルダから削除する
	 * @return
	 * 	true : 出す
	 */
	public void deleteNoUseHtmlImgFile(String htmlString, String imagePath)
		throws IOException {

		String[] htmlImgFiles = new String[0];

		if (!GrStr.isBlank(htmlString)) {
			htmlImgFiles = htmlString.split("src");
		}

		List<File> fList = GrFile.getFileListInDir(imagePath);
		if (fList != null) {
    		for (int i=0; i<fList.size(); i++) {
    			File imgFile = fList.get(i);
    			String fName = imgFile.getName();
    			boolean existFlg = false;
    			for (int n=0; n<htmlImgFiles.length; n++) {
    				String htmlImgFile = "";
    				//HTMLからファイル名の取得
    				if (htmlImgFiles[n].indexOf("\" ") != -1) {
    					htmlImgFile = htmlImgFiles[n].substring(0, htmlImgFiles[n].indexOf("\" "));
    				}
    				if (htmlImgFile.lastIndexOf("/") != -1) {
    					htmlImgFile = htmlImgFile.substring(htmlImgFile.lastIndexOf("/")+1, htmlImgFile.length());
    				}
    				//HTML使用ファイル名とアップロードされたファイル名を比較
    				if (htmlImgFile.equals(fName)) {
    					existFlg = true;
    					break;
    				}
    			}
    			//HTMLで未使用ならば削除
    			if (!existFlg) {
    				GrFile.del(imagePath + File.separator + fName);
    			}
    		}
		}
	}

	/**
	 * htmlで参照しているimgタグsrcの物理ファイルパスを返す
	 * @param htmlString
	 * @return
	 */
	public List<String> getFilePathFromHtmlImg(String htmlString) throws IOException {

		String[] htmlImgFiles = new String[0];
		Set<String> fList = new HashSet<String>();

		if (!GrStr.isBlank(htmlString)) {
			htmlImgFiles = htmlString.split("src");
		}

		HmProp hmProp = new HmProp();
		String rootDir = hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY);

		for (int n=0; n<htmlImgFiles.length; n++) {
			String htmlImgFile = "";
			//HTMLからファイル名の取得
			if (htmlImgFiles[n].indexOf("\" ") != -1) {
				htmlImgFile = htmlImgFiles[n].substring(0, htmlImgFiles[n].indexOf("\" "));
			}
			if (htmlImgFile.indexOf("hm_data") != -1) {
				htmlImgFile = htmlImgFile.substring(htmlImgFile.indexOf("hm_data")+7, htmlImgFile.length());
				htmlImgFile = htmlImgFile.replaceAll(HmConst.RITCH_TEXT_SLUSH, "/");
				fList.add(rootDir + htmlImgFile);
			}
		}

		return new ArrayList<String>(fList);
	}

	/**
	 * HTMLファイル内の画像ファイル存在チェック
	 *
	 * @param htmlString
	 * @return
	 * @throws IOException
	 */
	public boolean isExistHtmlImg(String htmlString) throws IOException {

		List<String> fList = getFilePathFromHtmlImg(htmlString);

		if (fList == null || fList.size() == 0) {
			return true;
		}

		for (int i = 0; i < fList.size(); i++) {
			if (!GrFile.isExistFile(fList.get(i))) {
				return false;
			}
		}

		return true;
	}

	/**
	 * htmlで参照しているimgタグsrcの物理ファイルパスを返す（メーラー用）
	 * @param htmlString
	 * @return
	 */
	public List<String> getFilePathFromHtmlImg2(String htmlString) throws IOException {

		String[] htmlImgFiles = new String[0];
		Set<String> fList = new HashSet<String>();

		if (!GrStr.isBlank(htmlString)) {
			htmlImgFiles = htmlString.split("src");
		}

		HmProp hmProp = new HmProp();
		String rootDir = hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY);

		for (int n=0; n<htmlImgFiles.length; n++) {
			String htmlImgFile = "";
			//HTMLからファイル名の取得
			if (htmlImgFiles[n].indexOf("\" ") != -1) {
				htmlImgFile = htmlImgFiles[n].substring(0, htmlImgFiles[n].indexOf("\" "));
			}
			if (htmlImgFile.indexOf("dataPath") != -1) {
				htmlImgFile = htmlImgFile.substring(htmlImgFile.indexOf("dataPath")+9, htmlImgFile.length());
				htmlImgFile = htmlImgFile.replaceAll(HmConst.RITCH_TEXT_SLUSH, "/");
				fList.add(rootDir + File.separator + htmlImgFile);
			}
		}

		return new ArrayList<String>(fList);
	}

	/**
	 * 接続情報の管理可否を判断するために使用
	 * javascriptのunloadイベントでajax呼び出し可能なのはieとfirefoxのみ
	 *
	 * @param agent
	 * @return
	 */
	public boolean userCheckAble(String agent) {

		boolean userCheck = false;
		//ie
		if (agent.indexOf("MSIE") != -1 && agent.indexOf("Opera") == -1) {
			userCheck = true;
		}
		//firefox
		if (agent.indexOf("Firefox") != -1) {
			userCheck = true;
		}

		return userCheck;
	}

	/**
	 * POS区分の取得
	 * @return POS区分を返す
	 */
	public String getPosKbn( final Integer companyCd ) {

		CompanyDto companyDto =
			this.companyDao.selectById( companyCd );

		if( null != companyDto ) {
			return companyDto.getCoPosKbn();
		}

		return null;
	}

	/**
	 * 画像の伸縮
	 *
	 * @param wFilePath	ファイルパス
	 * @param scale		倍率
	 * @param fileType	0:jpg 1:png
	 * @throws IOException
	 */
	public void RescalerByDrawImage(String wFilePath, int scale, int fileType) throws IOException, InterruptedException {
		int width = 1;
		int height = 1;

		File orgImageFile = new File( wFilePath );
		BufferedImage orgImage = ImageIO.read(orgImageFile);

		width = (int)(orgImage.getWidth()*((double)scale/100));
		height = (int)(orgImage.getHeight()*((double)scale/100));

		if (fileType == 0) {

			BufferedImage resizeImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

			resizeImage.getGraphics().drawImage(
	                  orgImage.getScaledInstance(width, height, Image.SCALE_AREA_AVERAGING),
	                    0, 0, width, height, null);

			ImageOutputStream imageStream = ImageIO.createImageOutputStream(new File(wFilePath));
			ImageWriter writer = null;
			Iterator it = (Iterator) ImageIO.getImageWritersByFormatName("jpg");
			writer = (ImageWriter) it.next();
			writer.setOutput(imageStream);
			JPEGImageWriteParam jpgWriter = new JPEGImageWriteParam(Locale.getDefault());
			jpgWriter.setCompressionMode(ImageWriteParam.MODE_EXPLICIT);
			jpgWriter.setCompressionQuality(1f);
			writer.write(null, new IIOImage(resizeImage, null, null), jpgWriter);
			imageStream.flush();
			writer.dispose();
			imageStream.close();

		} else if (fileType == 1) {

			BufferedImage org = ImageIO.read(new File(wFilePath));
			BufferedImage dst = rescale(org, width, height);

			GrFile.del(wFilePath);
			ImageIO.write(dst, "png", new File(wFilePath));
			Thread.sleep( 1000 );

		}
	}

	/**
	 * 画像の伸縮
	 *
	 * @param org
	 * @param width
	 * @param height
	 * @return
	 */
	public BufferedImage rescale(BufferedImage org, int width, int height) {
		BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
		Graphics2D g = (Graphics2D)image.getGraphics();

		g.drawImage(org, 0, 0, width, height, null);
		g.dispose();
		return image;
	}

	/**
	 * 画像の伸縮
	 *
	 * @param org
	 * @param width
	 * @param height
	 * @return
	 */
	public BufferedImage rescaleSmooth(BufferedImage org, int width, int height) {
		BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
		Graphics2D g = (Graphics2D)image.getGraphics();

		g.setRenderingHint(RenderingHints.KEY_ALPHA_INTERPOLATION,
        RenderingHints.VALUE_ALPHA_INTERPOLATION_QUALITY);
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
        RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_COLOR_RENDERING,
        RenderingHints.VALUE_COLOR_RENDER_QUALITY);
        g.setRenderingHint(RenderingHints.KEY_DITHERING,
        RenderingHints.VALUE_DITHER_ENABLE);
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
        RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_RENDERING,
        RenderingHints.VALUE_RENDER_QUALITY);
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION,
        RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS,
        RenderingHints.VALUE_FRACTIONALMETRICS_ON);
        g.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL,
        RenderingHints.VALUE_STROKE_NORMALIZE);

		g.drawImage(org, 0, 0, width, height, null);
		g.dispose();
		return image;
	}

	/**
	 * 汎用マスタからパラメータのアイテムを取得
	 * @param hanyouCd　：汎用コード（必須）
	 * @param itemCd　：アイテムコードの配列（必須）
	 * @return フォーム用リスト
	 */
	public List<FormListDto> getFormListByItemCdArray(final String hanyouCd, final String[] itemCds) {

		if(GrStr.isBlank(hanyouCd)){
			return null;
		}

		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		//汎用マスタ取得
		final List<HanyouMastDto> hanList = this.hanyouMastDao.selectByItemCdArray(hanyouCd, itemCds);

        for(HanyouMastDto hmdto : (List<HanyouMastDto>) hanList)
        {
    		final FormListDto fldto = new FormListDto(hmdto.getItemName(), hmdto.getItemCd());
    		formList.add(fldto);
        }

		return formList;
	}

	/**
	 * エラー内容格納
	 * 画面に表示
	 * @param t
	 * @return
	 */
	public String buildStackTrace(Throwable t) {
		if (t == null) {
			return "";
		}
		final StringBuffer buf = new StringBuffer();
		buf.append("<div style=\"font-size: x-small;"
				+ " font-family: monospace;\">");

		Throwable current = t;
		do {
			buf.append("<span style=\"color: red;\">");
			buf.append(current.toString());
			buf.append("</span><br/>");
			final StackTraceElement[] traces = current.getStackTrace();
			for (int i = 0; i < traces.length; i++) {
				final StackTraceElement elm = traces[i];
				if (elm.getClassName().startsWith("javax.faces.webapp.FacesServlet")) {
					// Servlet ���O�͕s�v
					break;
				}
				buf.append("&nbsp;&nbsp;at ");
				buf.append(elm.getClassName());
				buf.append("#");
				buf.append(elm.getMethodName());
				buf.append(" (");
				buf.append(elm.getFileName());
				buf.append(lineString(elm.getLineNumber()));
				buf.append(")<br/>");
			}
			buf.append("<br/>");
		} while ((current = current.getCause()) != null);
		buf.append("</div>");

		return buf.toString();
	}

	/**
	 * エラー内容格納
	 * 画面非表示(html内にコメントとして表示)
	 * @param t
	 * @return
	 */
	public String buildStackTrace2(Throwable t) {
		if (t == null) {
			return "";
		}
		final StringBuffer buf = new StringBuffer();

		Throwable current = t;
		do {
			buf.append(current.toString());
			buf.append("\n");
			final StackTraceElement[] traces = current.getStackTrace();
			for (int i = 0; i < traces.length; i++) {
				final StackTraceElement elm = traces[i];
				if (elm.getClassName().startsWith("javax.faces.webapp.FacesServlet")) {
					// Servlet
					break;
				}
				buf.append("  at ");
				buf.append(elm.getClassName());
				buf.append("#");
				buf.append(elm.getMethodName());
				buf.append(" (");
				buf.append(elm.getFileName());
				buf.append(lineString(elm.getLineNumber()));
				buf.append(")\n");
			}
			buf.append("\n");
		} while ((current = current.getCause()) != null);

		return buf.toString();
	}
	private String lineString(int lineNumber) {
		if (lineNumber >= 0) {
			return "#" + Integer.toString(lineNumber);
		}
		return "";
	}

	/**
     * 売上情報 消費者種別を取得
     * @param nendai
     * @param sex
     * @return
     */
    public String getConsumerKbn( final String nendai, final String sex ) {

        String consumerKbn = null;

        if( "1".equals( sex ) ) {
            consumerKbn = "0";
        } else if( "2".equals( sex ) ) {
            consumerKbn = "1";
        }

        if( consumerKbn == null ) {
            return null;
        }

        if( "1".equals( nendai ) ) {
        	// 14歳以下
            consumerKbn = "21";
        } else if( "2".equals( nendai ) ) {
        	// 15歳～19歳
            consumerKbn = consumerKbn + "1";
        } else if( "3".equals( nendai ) ) {
        	// 20歳～29歳
            consumerKbn = consumerKbn + "2";
        } else if( "4".equals( nendai ) ) {
        	// 30歳～45歳
            consumerKbn = consumerKbn + "3";
        } else if( "5".equals( nendai ) ) {
        	// 46歳～65歳
            consumerKbn = consumerKbn + "4";
        } else if( "6".equals( nendai ) ) {
        	// 66歳以上
            consumerKbn = "22";
        }

        if( consumerKbn.length() < 2 ) {
            return null;
        }

        return consumerKbn;

    }

    /**
     * デプロイ環境がwindowsPOS用（login環境）
     *
     * @return
     * @throws IOException
     */
    public boolean isWindows() {

		HmProp hmProp = new HmProp();
		String hmWebappRoot;
		try {
			hmWebappRoot = hmProp.rPropStr(HmConst.HM_WEBAPP_ROOT_PROPKEY);
		} catch (IOException e) {
			return false;
		}
		hmProp = null;

		if (hmWebappRoot != null && hmWebappRoot.indexOf("login") > 0) {
			return true;
		} else {
			return false;
		}
    }

	/**
	 * LiveMembers ログインURLを取得
	 * @param  companyCd	会社コード	[必須]
	 * @param  kokyakuCd	顧客コード	[必須]
	 * @return LiveMembers ログインURL
	 * @throws IOException
	 */
	public String getLiveMembersLoginUrl( Integer companyCd, Integer kokyakuCd) throws IOException{

		HmProp hmProp = new HmProp();
		String liveMembersLoginUrl = null;
		try {
			if (companyCd != null && kokyakuCd != null)
				liveMembersLoginUrl = hmProp.rPropStr(HmConst.HM_LOGIN_ROOT_PROPKEY) + "klogin/" + companyCd + "/" + kokyakuCd + "/";
		} catch(Exception e) {
			return null;
		}

		return liveMembersLoginUrl;
	}

	/**
	 * 会員番号より施術履歴の一覧を取得する
	 * @param companyCd
	 * @param salKaiinNo
	 * @param sortType
	 * @param offset
	 * @param limit
	 * @return
	 */
	public List<SalesHistoryDto> getSalesHistoryList(
			  Integer companyCd
			, String salKaiinNo
			, String sortType
			, int offset
			, int limit, boolean memoStrCutOn) {
		List<SalesHistoryDto> lstSalesHistDto = new ArrayList<SalesHistoryDto>();

		// 担当文字列のカット数
		int tantouStrCut = getIntegerParam( null, null, "hmma01703.sal.huName.cutsize");
		// 備考文字列のカット数
		int memoStrCut = getIntegerParam( null, null, "hmma01797.sal.memo.cutsize");

		// 会員番号より売上を取得する
		List<SalesDto> salesList =
			this.salesDao.selectListBySalKaiinNo(companyCd, salKaiinNo, sortType, offset, limit, isDbVerUnder9());

		List<SalesDetailsDto> lstSalesDtlDto = null;
		List<SalesCourseTicketsDetailsDto> lstSalesTicketDto = null;

		SalesHistoryDto dtoSalesHist = null;
		int nServiceIdx = 0;
		for (SalesDto salesDto : salesList) {
			int nCount = 0;

			// 売上明細を取得する
			lstSalesDtlDto = this.salesDetailsDao.selectListBySalesNo(
					 salesDto.getCompanyCd()
					,salesDto.getOfficeCd()
					,salesDto.getSalTermId()
					,salesDto.getSalesNo());

			// 使用済みチケットを取得する（スタッフ売上と結合して施術担当を取得）
			lstSalesTicketDto = this.salesCourseTicketsDetailsDao.selectListUseTicketSalesStaff(
					 salesDto.getCompanyCd()
					,salesDto.getOfficeCd()
					,salesDto.getSalTermId()
					,salesDto.getSalesNo());


			if(lstSalesDtlDto != null) {
				ArrayList<SalesDetailsDto> tmpList = new ArrayList<SalesDetailsDto>();

				SalesDetailsDto preDto = null;
				for(SalesDetailsDto dto : lstSalesDtlDto) {
					String tantouName = dto.getSalesGoodsTantouName();

					if (preDto == null || !dto.getSalesNo().equals(preDto.getSalesNo()) || !dto.getSalesDetailsNo().equals(preDto.getSalesDetailsNo())) {
        				dto.setSalesGoodsTantouId(null);
        				dto.setSalesGoodsTantouName(null);
						tmpList.add(dto);
					}
					preDto = dto;

					//施術担当をリストに追加
    				if (tmpList.get(tmpList.size()-1).getStaffList() == null) {
    					tmpList.get(tmpList.size()-1).setStaffList(new ArrayList<HashMap<String, String>>());
    				}

    				// 担当者
    				HashMap<String, String> staff = new HashMap<String, String>();
    				staff.put("tantouName", GrStr.n2b(tantouName));

    				if(tantouName != null && tantouName.codePointCount(0, tantouName.length()) > tantouStrCut) {
    					tantouName = GrStr.substring(tantouName, 0, tantouStrCut);
    					tantouName = StringUtils.join(new String[]{tantouName, "..."});
    				}
    				staff.put("tantouNameCut", GrStr.n2b(tantouName));

    				tmpList.get(tmpList.size()-1).getStaffList().add(staff);
				}

				lstSalesDtlDto.clear();
				lstSalesDtlDto = null;
				lstSalesDtlDto = tmpList;
			}

    		//コースチケット利用の施術担当をスタッフ売上から取得するようにした
        	//分配で複数レコード作れるので、コースチケット１つに対して施術担当を配列で保持する
    		if (lstSalesTicketDto != null) {

    			ArrayList<SalesCourseTicketsDetailsDto> tmpList = new ArrayList<SalesCourseTicketsDetailsDto>();

    			SalesCourseTicketsDetailsDto preDto = null;
    			for (SalesCourseTicketsDetailsDto dto : lstSalesTicketDto) {

    				String tantouName = dto.getSalesGoodsTantouName();

					if (preDto == null || !dto.getSalesCourseTicketsNo().equals(preDto.getSalesCourseTicketsNo()) || !dto.getSalesRoundNo().equals(preDto.getSalesRoundNo())) {
        				dto.setSalesGoodsTantouSex(null);
        				dto.setSalesGoodsTantouId(null);
        				dto.setSalesGoodsTantouName(null);
						tmpList.add(dto);
					}
					preDto = dto;

    				//施術担当をリストに追加
    				if (tmpList.get(tmpList.size()-1).getStaffList() == null) {
    					tmpList.get(tmpList.size()-1).setStaffList(new ArrayList<HashMap<String, String>>());
    				}

    				// 担当者
    				HashMap<String, String> staff = new HashMap<String, String>();
    				staff.put("tantouName", GrStr.n2b(tantouName));

    				if(tantouName != null && tantouName.codePointCount(0, tantouName.length()) > tantouStrCut) {
    					tantouName = GrStr.substring(tantouName, 0, tantouStrCut);
    					tantouName = StringUtils.join(new String[]{tantouName, "..."});
    				}
    				staff.put("tantouNameCut", GrStr.n2b(tantouName));

    				tmpList.get(tmpList.size()-1).getStaffList().add(staff);
    			}

    			lstSalesTicketDto.clear();
    			lstSalesTicketDto = null;
    			lstSalesTicketDto = tmpList;
    		}

			// 売上の行数
			int nSalesRowNum = lstSalesDtlDto.size() + lstSalesTicketDto.size();

			// 売上ごとの最初の行
			SalesHistoryDto dtoCloneSalesHist = new SalesHistoryDto();
			dtoCloneSalesHist.setCompanyCd(salesDto.getCompanyCd());
			dtoCloneSalesHist.setOfficeCd(salesDto.getOfficeCd());
			dtoCloneSalesHist.setTermId(salesDto.getSalTermId());
			dtoCloneSalesHist.setSalesNo(salesDto.getSalesNo());
			dtoCloneSalesHist.setSalSalesDate(salesDto.getSalSalesDate());
			dtoCloneSalesHist.setSalOpenDate(salesDto.getSalOpenDate());
			dtoCloneSalesHist.setOfName(salesDto.getOfName());
			dtoCloneSalesHist.setServiceFirstRow(true);
			dtoCloneSalesHist.setServiceCnt(nSalesRowNum);
			dtoCloneSalesHist.setUsedChargePrice(salesDto.getUsedChargePrice());
			// レシート番号
			if(null != salesDto.getOfficeCd()
					&& null != salesDto.getSalTermId()
					&& null != salesDto.getSalesNo()) {
				if (salesDto.getSal_group_sales_no() == null) {
					dtoCloneSalesHist.setReceiptNo(StringUtils.join(
							new String[]{salesDto.getOfficeCd().toString(), "-", salesDto.getSalTermId(), "-", salesDto.getSalesNo().toString()}));
				} else {
					dtoCloneSalesHist.setReceiptNo(StringUtils.join(
							new String[]{salesDto.getOfficeCd().toString(), "-", salesDto.getSalTermId(), "-", salesDto.getSal_group_sales_no().toString()}));
				}
			}
			// メモ
			String memo = GrStr.n2b(salesDto.getSalMemo());
			if(memo.codePointCount(0, memo.length()) > memoStrCut) {
				memo = GrStr.substring(memo, 0, memoStrCut);
				memo = StringUtils.join(new String[]{memo, "..."});
			}
			if(!memoStrCutOn) {
				memo = GrStr.n2b(salesDto.getSalMemo());
			}
			dtoCloneSalesHist.setSalMemo(memo);
			// 合計金額
			Integer total = GrNumeric.n2z(salesDto.getSalSaleProceeds());
			total += GrNumeric.n2z(salesDto.getUsedChargePrice());
			dtoCloneSalesHist.setSalSaleProceeds(GrNumeric.convNumberFormat(new Long(total)));

			// 明細
			for(SalesDetailsDto dtoSaleDtl : lstSalesDtlDto) {
				// 最初の行ならクローンから生成
				if(0 == nCount) {
					dtoSalesHist = dtoCloneSalesHist.clone();
				} else {
					dtoSalesHist = new SalesHistoryDto();
				}
				// サービス名
				dtoSalesHist.setSadGoodsName(dtoSaleDtl.getSadGoodsName());
				// サービスごとに+1
				dtoSalesHist.setServiceIdx(nServiceIdx);
				// サービス詳細ごとに+1
				dtoSalesHist.setServiceDtlIdx(nCount);
				// 担当者
				String tantouName = GrStr.n2b(dtoSaleDtl.getSalesGoodsTantouName());
				dtoSalesHist.setSalHaUserName(tantouName);
				if(tantouName.codePointCount(0, tantouName.length()) > tantouStrCut) {
					tantouName = GrStr.substring(tantouName, 0, tantouStrCut);
					tantouName = StringUtils.join(new String[]{tantouName, "..."});
				}
				dtoSalesHist.setCutSalHaUserName(tantouName);

				//施術担当リスト
				dtoSalesHist.setStaffList(dtoSaleDtl.getStaffList());


				// 金額
				//Integer price = dtoSaleDtl.getSadGoodsPrice() * dtoSaleDtl.getSadAmount();
				dtoSalesHist.setSalPrice(dtoSaleDtl.getSadSaleProceeds() + dtoSaleDtl.getSadUseCharge());
				dtoSalesHist.setFmtSalPrice(GrNumeric.convNumberFormat(new Long(dtoSalesHist.getSalPrice())));
				dtoSalesHist.setDiscountPrice(dtoSaleDtl.getSadDiscountAll());
				dtoSalesHist.setFmtDiscountPrice(GrNumeric.convNumberFormat(new Long(dtoSaleDtl.getSadDiscountAll())));
				lstSalesHistDto.add(dtoSalesHist);
				nCount++;
			}

			// 使用済チケット
			for(SalesCourseTicketsDetailsDto dtoSctd : lstSalesTicketDto) {
				// 最初の行ならクローンから生成
				if(0 == nCount) {
					dtoSalesHist = dtoCloneSalesHist.clone();
				} else {
					dtoSalesHist = new SalesHistoryDto();
				}
				// サービス
				StringBuffer sbCtd = new StringBuffer();
	    		sbCtd.append(dtoSctd.getGoodsName());
	    		sbCtd.append(" ");
	    		sbCtd.append(dtoSctd.getSalesRoundNo());
	    		sbCtd.append(".");
	    		sbCtd.append(dtoSctd.getCtdName());
	    		dtoSalesHist.setSadGoodsName(sbCtd.toString());
				// サービス詳細ごとに+1
				dtoSalesHist.setServiceDtlIdx(nCount);
				// サービスごとに+1
				dtoSalesHist.setServiceIdx(nServiceIdx);
				// 金額
				dtoSalesHist.setSalPrice(0);
				dtoSalesHist.setFmtSalPrice("0");

				//施術担当リスト
				dtoSalesHist.setStaffList(dtoSctd.getStaffList());

				lstSalesHistDto.add(dtoSalesHist);
				nCount++;
			}
			nServiceIdx++;
		}

		return lstSalesHistDto;
	}
	/**
	 * 会社コードから会員向け会社名(店舗名称)
	 *
	 * @param companyCd
	 * @return 会員向け会社名（未設定の場合は会社名）
	 */
	public String getKaiinSyaMei(Integer companyCd) {

		CompanyDto companyDto = this.companyDao.selectById(companyCd);

		return (companyDto == null || GrStr.isBlank(companyDto.getCoKaiinSyaMei()) ) ? companyDto.getCoSyaMei() : companyDto.getCoKaiinSyaMei();
	}

	/**
	 * 予約受付カスタマイズ(OMG)判定
	 *
	 * @return
	 */
	public boolean isCustomizeOMG(Integer companyCd) {

		String hmmlCustomizeOMG = getStrParam(companyCd, null, HmConst.HMML_CUSTOMIZE_OMG);

		if (HmConst.HM_CUSTOMIZE_ON.equals(hmmlCustomizeOMG)) {
			return true;
		}
		String hmmkCustomizeOMG = getStrParam(companyCd, null, HmConst.HMMK_CUSTOMIZE_OMG);

		if (HmConst.HM_CUSTOMIZE_ON.equals(hmmkCustomizeOMG)) {
			return true;
		}

		return false;
	}

	/**
	 * 都道府県名からコードを取得
	 * 複数有る場合はコード順で最初の値
	 * @param areaName
	 * @return
	 */
	public String getAreaCode(String areaName) {

		List<HanyouMastDto> hanyouMastDtoList = this.hanyouMastDao.selectItemCdByItemName(HmConst.HCD_AREA_CD, areaName);

		if (hanyouMastDtoList != null && hanyouMastDtoList.size() > 0) {
			return hanyouMastDtoList.get(0).getItemCd();
		} else {
			return null;
		}
	}

	/**
	 * 参照専用環境かを判断する true:参照専用環境
	 *
	 * @return
	 */
	public boolean isReadOnlySite() {
		ParamMastDto paramMastDto = paramMastDao.selectById("read.only.site");
		if (paramMastDto != null && "on".equals(paramMastDto.getParamValue())) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * イーサロン向けカスタマイズ判定
	 *
	 * @param companyCd
	 * @return
	 */
	public boolean isCustomizeESALON(Integer companyCd) {

		String posCustomizeEsalon = getStrParam(companyCd, null, HmConst.POS_CUSTOMIZE_ESALON);

		if(posCustomizeEsalon != null && posCustomizeEsalon.equals(HmConst.HM_CUSTOMIZE_ON)){
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 過去日シフト変更可否判定 enable or not modify past work shift
	 *
	 * @param companyCd
	 * @return
	 */
	public boolean isEnableModifyPastWorkShift(Integer companyCd) {

		String enablePastWorkShift = getStrParam(companyCd, null, HmConst.CUSTOMIZE_ENABLE_MODIFY_PAST_WORK_SHIFT);

		if(enablePastWorkShift != null && enablePastWorkShift.equals(HmConst.HM_CUSTOMIZE_ON)){
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 予約変更履歴カスタマイズ判定
	 *
	 * @param companyCd
	 * @return
	 */
	public boolean isCustomizeReservationChangeLog(Integer companyCd) {

		String posCustomize = getStrParam(companyCd, null, HmConst.CUSTOMIZE_RESERVATION_CHANGE_LOG);

		if(posCustomize != null && posCustomize.equals(HmConst.PARAM_ON)){
			return true;
		} else {
			return false;
		}
	}

	/**
	 * LiveMembersで指名なしの場合の受付可能数の基準（[false]通常：席数、[true]attendance_staff：出勤スタッフ）
	 *
	 * @param companyCd
	 * @return
	 */
	public boolean isStandardValueNotNominateCapcityStaff(Integer companyCd) {
		String standardValueNotNominateCapcity = getStrParam(companyCd, null, HmConst.HMML_STANDARD_VALUE_NOT_NOMINATE_CAPACITY);
		if(standardValueNotNominateCapcity != null && standardValueNotNominateCapcity.equals("attendance_staff")){
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 診療詳細区分リストの設定
	 *
	 * @param companyCd
	 */
	public void setMedicalDetailKbnList(Integer companyCd) {
		// 既定値（ケイズモデル）
		medicalDetailKbnList[0] = "新患";
		medicalDetailKbnList[1] = "再診";
		medicalDetailKbnList[2] = "再来";

		// 汎用マスタ（会社単位）取得
		final List<CHanyouMastDto> hanList =
				this.cHanyouMastDao.selectByHanyouCd(companyCd, HmConst.SALES_GROUPING_CD_MEDICAL_DETAIL_KBN);
		for (CHanyouMastDto chmdto : (List<CHanyouMastDto>) hanList) {
			if (1 <= chmdto.getDspOrder() && chmdto.getDspOrder() <= 3) {
				medicalDetailKbnList[chmdto.getDspOrder() - 1] = chmdto.getItemName();
			}
        }
	}

	/**
	 * 診療詳細区分リストの取得（添字）
	 *
	 * @param indexNum
	 * @return
	 */
	public String getMedicalDetailKbnList(Integer indexNum) {
		return medicalDetailKbnList[indexNum];
	}

	/**
	 * 診療詳細区分リストの取得①
	 *
	 * @return
	 */
	public String getMedicalDetailKbn1() {
		return getMedicalDetailKbnList(0);
	}

	/**
	 * 診療詳細区分リストの取得②
	 *
	 * @return
	 */
	public String getMedicalDetailKbn2() {
		return getMedicalDetailKbnList(1);
	}

	/**
	 * 診療詳細区分リストの取得③
	 *
	 * @return
	 */
	public String getMedicalDetailKbn3() {
		return getMedicalDetailKbnList(2);
	}

	/**
	 * CMC向けカスタマイズ判定
	 *
	 * @param companyCd
	 * @return
	 */
	public boolean isCustomizeCMC(Integer companyCd) {
		String posCustomize = getStrParam(companyCd, null, HmConst.CUSTOMIZE_CMC);
		if(posCustomize != null && posCustomize.equals(HmConst.HM_CUSTOMIZE_ON)){
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 電子カルテのデフォルト画像取得（KarteLogicから移植）
	 * @param type
	 * @param sex
	 * @param index
	 * @return
	 */
	public String getKarteDefaultImage(int type, String sex, int index){
		//カルテ画像
		if(HmConst.KARTE_TYPE_SALON == type){
			//理容室／美容室
			if(HmConst.KARTE_1 == index){
				return "../../../img/karteimage/mr_salon_face_front.jpg";
			}else if(HmConst.KARTE_2 == index){
				return "../../../img/karteimage/mr_salon_face_yoko.jpg";
			}else if(HmConst.KARTE_3 == index){
				return "../../../img/karteimage/mr_salon_face_back.jpg";
			}
		}else if(HmConst.KARTE_TYPE_ESTE == type){
			//エステ
			if(HmConst.SEX_MAN.equals(sex)){
				//エステ（男）
				if(HmConst.KARTE_1 == index){
					return "../../../img/karteimage/mr_esthetic_man_face_front_02.jpg";
				}else if(HmConst.KARTE_2 == index){
					return "../../../img/karteimage/mr_esthetic_man_face_back_02.jpg";
				}else if(HmConst.KARTE_3 == index){
					return "../../../img/karteimage/mr_esthetic_man_body_front_02.jpg";
				}else if(HmConst.KARTE_4 == index){
					return "../../../img/karteimage/mr_esthetic_man_body_back_02.jpg";
				}
			}else{
				//エステ（女） 未設定は女性扱い
				if(HmConst.KARTE_1 == index){
					return "../../../img/karteimage/mr_esthetic_woman_face_front_02.jpg";
				}else if(HmConst.KARTE_2 == index){
					return "../../../img/karteimage/mr_esthetic_woman_face_back_02.jpg";
				}else if(HmConst.KARTE_3 == index){
					return "../../../img/karteimage/mr_esthetic_woman_body_front_02.jpg";
				}else if(HmConst.KARTE_4 == index){
					return "../../../img/karteimage/mr_esthetic_woman_body_back_02.jpg";
				}
			}
		}else if(HmConst.KARTE_TYPE_RELAX == type){
			//リラクゼーション
			if(HmConst.SEX_MAN.equals(sex)){
				//リラクゼーション（男）
				if(HmConst.KARTE_1 == index){
					return "../../../img/karteimage/mr_esthetic_man_face_front_02.jpg";
				}else if(HmConst.KARTE_2 == index){
					return "../../../img/karteimage/mr_esthetic_man_face_back_02.jpg";
				}else if(HmConst.KARTE_3 == index){
					return "../../../img/karteimage/mr_esthetic_man_body_front_02.jpg";
				}else if(HmConst.KARTE_4 == index){
					return "../../../img/karteimage/mr_esthetic_man_body_back_02.jpg";
				}
			}else{
				//リラクゼーション（女） 未設定は女性扱い
				if(HmConst.KARTE_1 == index){
					return "../../../img/karteimage/mr_esthetic_woman_face_front_02.jpg";
				}else if(HmConst.KARTE_2 == index){
					return "../../../img/karteimage/mr_esthetic_woman_face_back_02.jpg";
				}else if(HmConst.KARTE_3 == index){
					return "../../../img/karteimage/mr_esthetic_woman_body_front_02.jpg";
				}else if(HmConst.KARTE_4 == index){
					return "../../../img/karteimage/mr_esthetic_woman_body_back_02.jpg";
				}
			}
		}else if(HmConst.KARTE_TYPE_REZEPT == type){
			//レセコン
			if(HmConst.SEX_WOMAN.equals(sex)){
				//レセコン（女）
				if(HmConst.KARTE_1 == index){
					return "../../../img/karteimage/mr_humanbody_woman_front.jpg";
				}else if(HmConst.KARTE_2 == index){
					return "../../../img/karteimage/mr_humanbody_woman_back.jpg";
				}
			}else{
				//レセコン（男） 未設定は男性扱い
				if(HmConst.KARTE_1 == index){
					return "../../../img/karteimage/mr_humanbody_man_front.jpg";
				}else if(HmConst.KARTE_2 == index){
					return "../../../img/karteimage/mr_humanbody_man_back.jpg";
				}
			}
		}else if(HmConst.KARTE_TYPE_NAIL == type){
			//ネイル
			if(HmConst.KARTE_1 == index){
				return "../../../img/karteimage/mr_nail_hand02.png";
			}else if(HmConst.KARTE_2 == index){
				return "../../../img/karteimage/mr_nail_hand02.png";
			}
		}else if(HmConst.KARTE_TYPE_DATSUMOU == type){
			//脱毛
			if(HmConst.SEX_MAN.equals(sex)){
				//脱毛（男）
				if(HmConst.KARTE_1 == index){
					return "../../../img/karteimage/mr_esthetic_man_face_front_02.jpg";
				}else if(HmConst.KARTE_2 == index){
					return "../../../img/karteimage/mr_hairremoval_man.png";
				}else if(HmConst.KARTE_3 == index){
					return "../../../img/karteimage/mr_esthetic_man_body_front_02.jpg";
				}else if(HmConst.KARTE_4 == index){
					return "../../../img/karteimage/mr_esthetic_man_body_back_02.jpg";
				}
			}else{
				//脱毛（女） 未設定は女性扱い
				if(HmConst.KARTE_1 == index){
					return "../../../img/karteimage/mr_esthetic_woman_face_front_02.jpg";
				}else if(HmConst.KARTE_2 == index){
					return "../../../img/karteimage/mr_hairremoval_woman.png";
				}else if(HmConst.KARTE_3 == index){
					return "../../../img/karteimage/mr_esthetic_woman_body_front_02.jpg";
				}else if(HmConst.KARTE_4 == index){
					return "../../../img/karteimage/mr_esthetic_woman_body_back_02.jpg";
				}
			}
		}else if(HmConst.KARTE_TYPE_OZAKI_CLINIC == type) {
			//オザキクリニック
			if(HmConst.KARTE_1 == index){
				return "../../../img/karteimage/ozakiclinic_01.png";
			}else if(HmConst.KARTE_2 == index){
				return "../../../img/karteimage/ozakiclinic_02.png";
			}else if(HmConst.KARTE_3 == index){
				return "../../../img/karteimage/ozakiclinic_03.png";
			}
		}else if(HmConst.KARTE_TYPE_SPRED == type) {
			//スプレッド
			if(HmConst.KARTE_1 == index){
				return "../../../img/karteimage/spred_01.png";
			}else if(HmConst.KARTE_2 == index){
				return "../../../img/karteimage/spred_01.png";
			}else if(HmConst.KARTE_3 == index){
				return "../../../img/karteimage/spred_02.png";
			}else if(HmConst.KARTE_4 == index){
				return "../../../img/karteimage/spred_02.png";
			}
		}
		return "../../../img/karteimage/bg_white.jpg";
	}

	/**
	 * PostgreSQLのメジャーバージョンを返す
	 *
	 * @param hmProp
	 * @return
	 */
	public int getPostgreSqlVersion(HmProp hmProp) {
		try {
			String resultString = hmProp.rPropStr(HmConst.DB_VERSION);
			if (resultString == null) {
				return 8;
			} else {
				return Integer.parseInt(resultString);
			}
		} catch (Exception e) {
			return 0;
		}
	}

	/**
	 * データベースのバージョンが9未満(8.x)であるかを判断 [事実上8.xの場合のみtrue]
	 *
	 * @return
	 */
	public boolean isDbVerUnder9() {
		int resultVar = this.getPostgreSqlVersion(new HmProp());
		if (resultVar < 8) {
			return false;
		} else {
			if (resultVar < 9) {
				return true;
			}
		}
		return false;
	}

	/**
	 * 他社レセコン連携
	 * 保険種別により続柄リストを返す
	 *
	 * @param outsideRezeptCd
	 * @param relationshipKbnItems
	 * @param insuranceNumber
	 * @return
	 */
	public List<FormListDto> getRelationshipKbnList(String outsideRezeptCd, List<FormListDto> relationshipKbnItems, String insuranceNumber) {

		String insuranceType = this.getInsuranceType(outsideRezeptCd, insuranceNumber);

		List<FormListDto> clone_relationshipKbnItems = new ArrayList<FormListDto>();
		for (FormListDto formListDto : relationshipKbnItems) {
			clone_relationshipKbnItems.add(formListDto.clone());
		}

		Iterator<FormListDto> itr = clone_relationshipKbnItems.iterator();
		FormListDto formListDto = null;

		//協会、日雇、船員、共済、組合
		if ("01".equals(insuranceType) || "02".equals(insuranceType) || "03".equals(insuranceType) || "04".equals(insuranceType)|| "06".equals(insuranceType)) {
			//本人：1、家族：2
			while(itr.hasNext()){
			    formListDto = (FormListDto)itr.next();
				if (!("1".equals(formListDto.getValue()) || "2".equals(formListDto.getValue()))) {
					itr.remove();
				}
			}

		//自衛隊、後期、生活保護
		} else if ("05".equals(insuranceType) || "10".equals(insuranceType) || "12".equals(insuranceType)) {
			//本人：1
			while(itr.hasNext()){
			    formListDto = (FormListDto)itr.next();
				if (!("1".equals(formListDto.getValue()))) {
					itr.remove();
				}
			}

		//国保、国組、退職
		} else if ("07".equals(insuranceType) || "08".equals(insuranceType) || "09".equals(insuranceType)) {
		}

		return clone_relationshipKbnItems;
	}

	/**
	 * 他社レセコン連携
	 * 保険種別により負担割合リストを返す
	 *
	 * @param outsideRezeptCd
	 * @param burdenRatioKbnItems
	 * @param insuranceNumber
	 * @return
	 */
	public List<FormListDto> getBurdenRatioKbnList(String outsideRezeptCd, List<FormListDto> burdenRatioKbnItems, String insuranceNumber) {

		String insuranceType = this.getInsuranceType(outsideRezeptCd, insuranceNumber);

		List<FormListDto> clone_burdenRatioKbnItems = new ArrayList<FormListDto>();
		for (FormListDto formListDto : burdenRatioKbnItems) {
			clone_burdenRatioKbnItems.add(formListDto.clone());
		}

		Iterator<FormListDto> itr = clone_burdenRatioKbnItems.iterator();
		FormListDto formListDto = null;

		//協会、日雇、共済、組合
		if ("01".equals(insuranceType) || "02".equals(insuranceType) || "04".equals(insuranceType)|| "06".equals(insuranceType)) {
			//3割：1、就学前2割：3、前期高齢1割：4、前期高齢2割：5、前期高齢3割：6
			while(itr.hasNext()){
			    formListDto = (FormListDto)itr.next();
				if (!("1".equals(formListDto.getValue()) || "3".equals(formListDto.getValue())
						|| "4".equals(formListDto.getValue()) || "5".equals(formListDto.getValue()) || "6".equals(formListDto.getValue()))) {
					itr.remove();
				}
			}

		//船員
		} else if ("03".equals(insuranceType)) {
			//3割：1、就学前2割：3、前期高齢1割：4、前期高齢2割：5、前期高齢3割：6、船員0割：11
			while(itr.hasNext()){
			    formListDto = (FormListDto)itr.next();
				if (!("1".equals(formListDto.getValue()) || "3".equals(formListDto.getValue())
						|| "4".equals(formListDto.getValue()) || "5".equals(formListDto.getValue()) || "6".equals(formListDto.getValue())
						|| "11".equals(formListDto.getValue()))) {
					itr.remove();
				}
			}

		//自衛隊
		} else if ("05".equals(insuranceType)) {
			//3割：1、前期高齢1割：4、前期高齢2割：5、前期高齢3割：6、
			while(itr.hasNext()){
			    formListDto = (FormListDto)itr.next();
				if (!("1".equals(formListDto.getValue())
						|| "4".equals(formListDto.getValue()) || "5".equals(formListDto.getValue()) || "6".equals(formListDto.getValue()))) {
					itr.remove();
				}
			}

		//後期
		} else if ("10".equals(insuranceType)) {
			//後期高齢1割：7、後期高齢3割：8、後期高齢2割：10
			while(itr.hasNext()){
			    formListDto = (FormListDto)itr.next();
				if (!("7".equals(formListDto.getValue()) || "8".equals(formListDto.getValue()) || "10".equals(formListDto.getValue()))) {
					itr.remove();
				}
			}

		//生活保護
		} else if ("12".equals(insuranceType)) {
			//生活保護0割：9
			while(itr.hasNext()){
			    formListDto = (FormListDto)itr.next();
				if (!("9".equals(formListDto.getValue()))) {
					itr.remove();
				}
			}

		//国保、国組、退職
		} else if ("07".equals(insuranceType) || "08".equals(insuranceType) || "09".equals(insuranceType)) {
			//3割：1、未収10割：2、就学前2割：3、前期高齢1割：4、前期高齢2割：5、前期高齢3割：6
			while(itr.hasNext()){
			    formListDto = (FormListDto)itr.next();
				if (!("1".equals(formListDto.getValue()) || "2".equals(formListDto.getValue()) || "3".equals(formListDto.getValue())
						|| "4".equals(formListDto.getValue()) || "5".equals(formListDto.getValue()) || "6".equals(formListDto.getValue()))) {
					itr.remove();
				}
			}
		}

		return clone_burdenRatioKbnItems;
	}

	/**
	 * 他社レセコン連携
	 * 保険者番号により種別を返す
	 * 01:協会
	 * 02:日雇
	 * 03:船員
	 * 04:共済
	 * 05:自衛隊
	 * 06:組合
	 * 07:国保
	 * 08:国組
	 * 09:退職
	 * 10:後期
	 * 12:生活保護
	 *
	 * @param outsideRezeptCd
	 * @param insuranceNumber
	 * @return
	 */
	public String getInsuranceType(String outsideRezeptCd, String insuranceNumber) {

		String insuranceType = null;


		if (insuranceNumber == null || insuranceNumber.length() < 6) {

			//HONET
			if (HmConst.HCD_OUTSIDE_REZEPT_CD_HONET.equals(outsideRezeptCd)) {
				//仮登録用の保険者番号
				HashMap<String, Object> map = this.getHonetOriginInsuranceNumber(insuranceNumber);
				if (map != null) {
					return (String)map.get("type_cd");
				}
			}

			return null;
		}


		//先頭2桁
		String ch2 = insuranceNumber.substring(0, 2);

		//01:協会
		//8桁かつ、先頭2桁 01
		if (insuranceNumber.length() == 8 && "01".equals(ch2)) {
			insuranceType = "01";

		//02:日雇
		//8桁かつ、先頭2桁 03,04
		} else if (insuranceNumber.length() == 8 && ("03".equals(ch2) || "04".equals(ch2))) {
			insuranceType = "02";

		//03:船員
		//8桁かつ、先頭2桁 02
		} else if (insuranceNumber.length() == 8 && "02".equals(ch2)) {
			insuranceType = "03";

		//04:共済
		//8桁かつ、先頭2桁 31,32,33,34,37
		} else if (insuranceNumber.length() == 8 &&
				("31".equals(ch2) || "32".equals(ch2) || "33".equals(ch2) || "34".equals(ch2) || "37".equals(ch2))) {
			insuranceType = "04";

		//05:自衛隊
		//8桁かつ、先頭2桁 07
		} else if (insuranceNumber.length() == 8 && "07".equals(ch2)) {
			insuranceType = "05";

		//06:組合
		//8桁かつ、先頭2桁 06,63
		} else if (insuranceNumber.length() == 8 && ("06".equals(ch2) || "63".equals(ch2))) {
			insuranceType = "06";

		//6桁
		} else if (insuranceNumber.length() == 6) {

			//3桁目 3なら08:国組
			String ch3 = insuranceNumber.substring(2, 3);
			if ("3".equals(ch3)) {
				insuranceType = "08";
			//07:国保
			} else {
				insuranceType = "07";
			}

		//09:退職
		//8桁かつ、先頭2桁 67
		} else if (insuranceNumber.length() == 8 && "67".equals(ch2)) {
			insuranceType = "09";

		//10:後期
		//8桁かつ、先頭2桁 39
		} else if (insuranceNumber.length() == 8 && "39".equals(ch2)) {
			insuranceType = "10";

		//12:生活保護
		//8桁かつ、先頭2桁 12
		} else if (insuranceNumber.length() == 8 && "12".equals(ch2)) {
			insuranceType = "12";
		}

		return insuranceType;
	}

	/**
	 * 他社レセコン連携
	 * 就学前のチェック
	 *
	 * @param relationshipKbn
	 * @param burdenRatioKbn
	 * @param insuranceNumber
	 * @param birthday
	 * @param medicalDate
	 * @return
	 * @throws ParseException
	 */
	public List<HashMap<String, String>> checkKodomo(String relationshipKbn, String burdenRatioKbn, String insuranceNumber, Date birthday, Timestamp medicalDate) throws ParseException {

		final String WARNING = "w";
		final String ERROR = "e";
		final String MSG_checkKodomo_01 = "就学前ですが負担割合が就学前2割ではありません。よろしいですか？";
		final String MSG_checkKodomo_02 = "就学前2割で続柄を本人、世帯主には出来ません。";
		final String MSG_checkKodomo_03 = "入力された生年月日、施術開始では、就学前2割には出来ません。";

		List<HashMap<String, String>> msgMapList = new ArrayList<HashMap<String, String>>();

		//就学前年齢（現在日付から参照）
		double age = GrDate.differenceDays(GrDate.getSysDate(), birthday);
		age = age / 365;

		//就学前
		if (age <= 6L) {

			//続柄が本人または世帯主かつ、就学前2割
			if (("1".equals(relationshipKbn) || "3".equals(relationshipKbn)) && "3".equals(burdenRatioKbn)) {

				HashMap<String, String> msgMap = new HashMap<String, String>();
				msgMap.put("kbn", ERROR);
				msgMap.put("code", "MSG_checkKodomo_02");
				msgMap.put("msg", MSG_checkKodomo_02);
				msgMapList.add(msgMap);

			} else {
				//就学前2割でない
				if (!"3".equals(burdenRatioKbn)) {
					HashMap<String, String> msgMap = new HashMap<String, String>();
					msgMap.put("kbn", WARNING);
					msgMap.put("code", "MSG_checkKodomo_01");
					msgMap.put("msg", MSG_checkKodomo_01);
					msgMapList.add(msgMap);
				}
			}
		}

		//就学前年齢（施術開始日から参照）
		age = GrDate.differenceDays(GrDate.timestampToDate(medicalDate), birthday);
		age = age / 365;

		//就学前でないかつ、就学前2割
		if (age > 6L && "3".equals(burdenRatioKbn)) {

			HashMap<String, String> msgMap = new HashMap<String, String>();
			msgMap.put("kbn", ERROR);
			msgMap.put("code", "MSG_checkKodomo_03");
			msgMap.put("msg", MSG_checkKodomo_03);
			msgMapList.add(msgMap);
		}

		return msgMapList;
	}

	/**
	 * 他社レセコン連携
	 * 高齢者のチェック
	 *
	 * @param outsideRezeptCd
	 * @param relationshipKbn
	 * @param burdenRatioKbn
	 * @param insuranceNumber
	 * @param birthday
	 * @return
	 * @throws ParseException
	 */
	public List<HashMap<String, String>> checkRoujin(String outsideRezeptCd, String relationshipKbn, String burdenRatioKbn, String insuranceNumber, Date birthday) throws ParseException {

		final String WARNING = "w";
		final String ERROR = "e";
		final String MSG_checkRoujin_02 = "75歳以上ですが、保険種別が後期高齢者ではありません。よろしいですか？";
		final String MSG_checkRoujin_03 = "74歳以下は2割または3割が通常です。前期高齢1割でよろしいですか？";
		final String MSG_checkRoujin_04 = "70歳未満前期高齢者ですがよろしいですか？";
		final String MSG_checkRoujin_05 = "75歳未満ですが後期高齢者でよろしいですか？";

		List<HashMap<String, String>> msgMapList = new ArrayList<HashMap<String, String>>();

		//高齢者年齢（現在日付から参照）
		double age = GrDate.differenceDays(GrDate.getSysDate(), birthday);
		age = age / 365;

		String insuranceType = this.getInsuranceType(outsideRezeptCd, insuranceNumber);

		//後期高齢
		if ("10".equals(insuranceType)) {

			//75歳未満
			if (age < 75L) {

				//保険種別が後期高齢者で無い
				HashMap<String, String> msgMap = new HashMap<String, String>();
				msgMap.put("kbn", WARNING);
				msgMap.put("code", "MSG_checkRoujin_05");
				msgMap.put("msg", MSG_checkRoujin_05);
				msgMapList.add(msgMap);
			}
		} else {

			//70歳未満
			if (age < 70L) {

				//3割
				if ("1".equals(burdenRatioKbn)) {
					//無し
				//前期高齢1割
				} else if ("4".equals(burdenRatioKbn)) {

					HashMap<String, String> msgMap = new HashMap<String, String>();
					msgMap.put("kbn", WARNING);
					msgMap.put("code", "MSG_checkRoujin_03");
					msgMap.put("msg", MSG_checkRoujin_03);
					msgMapList.add(msgMap);

				//前期高齢2割、前期高齢3割
				} else if ("5".equals(burdenRatioKbn) || "6".equals(burdenRatioKbn)) {

					HashMap<String, String> msgMap = new HashMap<String, String>();
					msgMap.put("kbn", WARNING);
					msgMap.put("code", "MSG_checkRoujin_04");
					msgMap.put("msg", MSG_checkRoujin_04);
					msgMapList.add(msgMap);
				}


			//70歳以上74歳以下
			} else if (70L <= age && age <= 74L) {

				//3割
				if ("1".equals(burdenRatioKbn)) {
					//無し
				//前期高齢1割
				} else if ("4".equals(burdenRatioKbn)) {

					HashMap<String, String> msgMap = new HashMap<String, String>();
					msgMap.put("kbn", WARNING);
					msgMap.put("code", "MSG_checkRoujin_03");
					msgMap.put("msg", MSG_checkRoujin_03);
					msgMapList.add(msgMap);

				//前期高齢2割
				} else if ("5".equals(burdenRatioKbn)) {
					//無し
				//前期高齢3割
				} else if ("6".equals(burdenRatioKbn)) {
					//無し
				}

			//75歳以上
			} else if (age >= 75L) {

				//保険種別が後期高齢者で無い
				HashMap<String, String> msgMap = new HashMap<String, String>();
				msgMap.put("kbn", WARNING);
				msgMap.put("code", "MSG_checkRoujin_02");
				msgMap.put("msg", MSG_checkRoujin_02);
				msgMapList.add(msgMap);
			}

		}

		return msgMapList;
	}

	/**
	 * 他社レセコン連携
	 * HONET 仮患者登録で使用している保険者番号
	 * 10生活保護(仮)、11協会(仮)、12日雇(仮)、13船員(仮)、14共済(仮)、15自衛(仮)、16組合(仮)、17国保(仮)、18国組(仮)、19退職(仮)、20後期(仮)
	 *
	 * @param insuranceNumber
	 * @return
	 */
	public HashMap<String, Object> getHonetOriginInsuranceNumber(String insuranceNumber){

		HashMap<String, Object> map = new HashMap<String, Object>();

	 	//10生活保護(仮)
	 	if ("10".equals(insuranceNumber)) {
			map.put("name", "生活保護(仮)");
			map.put("type", "生活保護");
			map.put("type_cd", "12");
	 	//11協会(仮)
	 	} else if ("11".equals(insuranceNumber)) {
			map.put("name", "協会(仮)");
			map.put("type", "協会");
			map.put("type_cd", "01");
	 	//12日雇(仮)
	 	} else if ("12".equals(insuranceNumber)) {
			map.put("name", "日雇(仮)");
			map.put("type", "日雇");
			map.put("type_cd", "02");
	 	//13船員(仮)
	 	} else if ("13".equals(insuranceNumber)) {
			map.put("name", "船員(仮)");
			map.put("type", "船員");
			map.put("type_cd", "03");
	 	//14共済(仮)
	 	} else if ("14".equals(insuranceNumber)) {
			map.put("name", "共済(仮)");
			map.put("type", "共済");
			map.put("type_cd", "04");
	 	//15自衛(仮)
	 	} else if ("15".equals(insuranceNumber)) {
			map.put("name", "自衛官(仮)");
			map.put("type", "自衛官");
			map.put("type_cd", "05");
	 	//16組合(仮)
	 	} else if ("16".equals(insuranceNumber)) {
			map.put("name", "組合(仮)");
			map.put("type", "組合");
			map.put("type_cd", "06");
	 	//17国保(仮)
	 	} else if ("17".equals(insuranceNumber)) {
			map.put("name", "国保(仮)");
			map.put("type", "国保");
			map.put("type_cd", "07");
	 	//18国組(仮)
	 	} else if ("18".equals(insuranceNumber)) {
			map.put("name", "国組(仮)");
			map.put("type", "国組");
			map.put("type_cd", "08");
	 	//19退職(仮)
	 	} else if ("19".equals(insuranceNumber)) {
			map.put("name", "退職(仮)");
			map.put("type", "退職");
			map.put("type_cd", "09");
	 	//20後期(仮)
	 	} else if ("20".equals(insuranceNumber)) {
			map.put("name", "後期(仮)");
			map.put("type", "後期");
			map.put("type_cd", "10");
	 	} else {
	 		return null;
	 	}

		return map;

	}

	/**
	 * 他社レセコン連携
	 * 保険者番号から保険者名、保険者種別を返す
	 *
	 * @param outsideRezeptCd 他社連携レセコン種別　（汎用マスタ0000000157）
	 * @param insuranceNumber
	 * @return [0]：保険者名、[1]：保険者種別
	 */
	public String[] getInsuranceName(String outsideRezeptCd, String insuranceNumber) {

		//保険者名
		String insuranceName = "";
		//保険者種別
		String insuranceType = "";

		//HONET 仮番号
		if (HmConst.HCD_OUTSIDE_REZEPT_CD_HONET.equals(outsideRezeptCd) && insuranceNumber.length() == 2) {

			HashMap<String, Object> map = this.getHonetOriginInsuranceNumber(insuranceNumber);
			if (map != null) {
				//保険者名
				insuranceName = (String)map.get("name");
				//保険者種別
				insuranceType = (String)map.get("type");
			}

		} else {

			String[] ref = GrStr.getInsuranceName(insuranceNumber);
			if (ref != null) {
				insuranceName = ref[0];
				insuranceType = ref[1];
			}
		}

		if (!GrStr.isBlank(insuranceName) && !GrStr.isBlank(insuranceType)) {
			String[] ret = {insuranceName, insuranceType};
			return ret;
		}

		return null;
	}

	/**
	 * FiNCFit向けカスタマイズ判定
	 *
	 * @param companyCd
	 * @return
	 */
	public boolean isCustomizeFiNCFit(Integer companyCd) {
		String posCustomize = getStrParam(companyCd, null, HmConst.CUSTOMIZE_FINCFIT);
		if(posCustomize != null && posCustomize.equals(HmConst.HM_CUSTOMIZE_ON)){
			return true;
		} else {
			return false;
		}
	}

	/**
	 * #4583 【FiNC Fit様】LMアプリパフォーマンスチューニング
	 * LMアプリ 来店時間画面の表示高速化
	 * [CP]*ParamMastテーブルを、当日の全予約×予約タイムリスト数×2 回アクセスしているので
	 * 1回にまとめる対処
	 */
	private HashMap<String, CParamMastDto> cParamMastDtoCache = null;
	private HashMap<String, ParamMastDto> paramMastDtoCache = null;

	/**
	 * CParamMastDtoキャッシュリスト初期化
	 * 未初期化の場合にだけDB読み出しを行う
	 *
	 * @param
	 * @return
	 */
	public void initCParamMastDtoCache() {
		if (null == this.cParamMastDtoCache) {
			List<CParamMastDto> lst = this.cParamMastDao.selectAll();
			this.cParamMastDtoCache = new HashMap<String, CParamMastDto>();
			for (CParamMastDto e : lst) {
				this.cParamMastDtoCache.put(
						e.getCompanyCd().toString() + "_" + e.getParamCd(),
						e);
			}
		}
	}

	/**
	 * ParamMastDtoキャッシュリスト初期化
	 * 未初期化の場合にだけDB読み出しを行う
	 *
	 * @param
	 * @return
	 */
	public void initParamMastDtoCache() {
		if (null == this.paramMastDtoCache) {
			List<ParamMastDto> lst = this.paramMastDao.selectAll();
			this.paramMastDtoCache = new HashMap<String, ParamMastDto>();
			for (ParamMastDto e : lst) {
				this.paramMastDtoCache.put(
						e.getParamCd(),
						e);
			}
		}
	}

	/**
	 * CParamMastDtoキャッシュリストから検索する
	 *
	 * @param companyCd
	 * @param paramCd
	 * @return CParamMastDto
	 */
	public CParamMastDto selectByIdCParamMast(Integer companyCd, String paramCd) {
		this.initCParamMastDtoCache();
		CParamMastDto dto = this.cParamMastDtoCache.get(companyCd.toString() + "_" + paramCd);
		return dto;
	}

	/**
	 * ParamMastDtoキャッシュリストから検索する
	 *
	 * @param paramCd
	 * @return ParamMastDto
	 */
	public ParamMastDto selectByIdParamMast(String paramCd) {
		this.initParamMastDtoCache();
		ParamMastDto dto = this.paramMastDtoCache.get(paramCd);
		return dto;
	}

	/**
	 * getStrParam関数と同じ処理をキャッシュデータを用いて行う
	 *
	 * @param companyCd
	 * @param hUserId
	 * @param paramCd
	 * @return String
	 */
	public String getStrParamFromCached(final Integer companyCd, final String hUserId, final String paramCd) {

		if(GrStr.isBlank(paramCd)){
			return null;
		}

		String paramValue = null;

		if(null == companyCd && null == hUserId){
			//システム共通パラメータを取得
			final ParamMastDto pdto = this.selectByIdParamMast(paramCd);
			if(null != pdto){
				paramValue = pdto.getParamValue();
			}
		}else if(null != companyCd && null == hUserId){
			//会社単位のパラメータを取得
			final CParamMastDto cpdto = this.selectByIdCParamMast(companyCd, paramCd);
			if(null != cpdto){
				paramValue = cpdto.getParamValue();
			}else{
				//システム共通パラメータを取得
				final ParamMastDto pdto = this.selectByIdParamMast(paramCd);
				if(null != pdto){
					paramValue = pdto.getParamValue();
				}
			}
		}else if(null != companyCd && null != hUserId){
			//ユーザ単位のパラメータを取得
			final UParamMastDto updto = this.uParamMastDao.selectById(companyCd, hUserId, paramCd);
			if(null != updto){
				paramValue = updto.getParamValue();
			}else{
				//会社単位のパラメータを取得
				final CParamMastDto cpdto = this.selectByIdCParamMast(companyCd, paramCd);
				if(null != cpdto){
					paramValue = cpdto.getParamValue();
				}else{
					//システム共通パラメータを取得
					final ParamMastDto pdto = this.selectByIdParamMast(paramCd);
					if(null != pdto){
						paramValue = pdto.getParamValue();
					}
				}
			}
		}else{
			paramValue = null;
		}

		return paramValue;
	}
	/**
	 * LiveMembersで指名なしの場合の受付可能数の基準（[false]通常：席数、[true]attendance_staff：出勤スタッフ）
	 * キャッシュデータを用いて検索する
	 *
	 * @param companyCd
	 * @return
	 */
	public boolean isStandardValueNotNominateCapcityStaffCached(Integer companyCd) {
		String standardValueNotNominateCapcity = getStrParamFromCached(companyCd, null, HmConst.HMML_STANDARD_VALUE_NOT_NOMINATE_CAPACITY);
		if(standardValueNotNominateCapcity != null && standardValueNotNominateCapcity.equals("attendance_staff")){
			return true;
		} else {
			return false;
		}
	}

	/**
	 * イーサロン向けカスタマイズ判定
	 * キャッシュデータを用いて検索する
	 *
	 * @param companyCd
	 * @return
	 */
	public boolean isCustomizeESALONCached(Integer companyCd) {

		String posCustomizeEsalon = getStrParamFromCached(companyCd, null, HmConst.POS_CUSTOMIZE_ESALON);

		if(posCustomizeEsalon != null && posCustomizeEsalon.equals(HmConst.HM_CUSTOMIZE_ON)){
			return true;
		} else {
			return false;
		}
	}

	/**
	 * Mリハ予約メモカスタマイズ有無
	 * 新規予約時に予約メモの編集を開放し、予約編集画面のレイアウトを変更する。
	 * @return カスタマイズ設定有無
	 */
	public boolean isMrihaRsvMemoCustomize(Integer companyCd) {
		String param_value = this.getStrParam(companyCd, null, HmConst.MRIHA_RSV_MEMO_CUSTOMIZE);
		if (HmConst.PARAM_ON.equals(param_value)) {
			return true;
		}
		return false;
	}

	/**
	 * List-Unsubscribeメールヘッダー文字列作成
	 * メルマガ等のマーケティングメールに付与するList-Unsubscribeメールヘッダー文字列を作成する
	 * 出力イメージ "<https://FQDN/mmagdel?ckm=ENCODEDPARAMETER>"
	 * @param encParam 暗号化済みの個人特定用データ
	 * @return List-Unsubscribeヘッダー文字列
	 * @throws IOException
	 */
	public String buildListUnsubscribeHeaderString(final String encParam) throws IOException {
		if (null == encParam) {
			return null;
		}
		HmProp hmProp = new HmProp();
		StringBuilder sb = new StringBuilder(128);
		sb.append("<");
		sb.append(hmProp.rPropStr(HmConst.HM_LOGIN_ROOT_PROPKEY));
		sb.append("mmagdel?ckm=");
		sb.append(encParam);
		sb.append(">");
		return sb.toString();
	}

	/**
	 * 予約同行者機能及び予約項目機能カスタマイズ
	 * @return
	 */
	public boolean isCustomizeReservationAccompanyInquiries(Integer companyCd) {
		return HmConst.PARAM_ON.equals(this.getStrParam(companyCd, null, HmConst.CUSTOMIZE_RESERVATION_ACCOMPANY_INQUIRIES));
	}
}
