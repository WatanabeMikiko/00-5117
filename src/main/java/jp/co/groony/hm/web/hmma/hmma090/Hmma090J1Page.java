package jp.co.groony.hm.web.hmma.hmma090;

import java.io.File;
import java.io.IOException;
import java.text.ParseException;

import javax.faces.context.FacesContext;
import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ContractSettingDto;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.ByteLength;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.util.UploadedFile;

import com.lowagie.text.DocumentException;
import com.lowagie.text.pdf.PdfReader;

/**
 * 書面設定
 * @author shirokawa
 */
public class Hmma090J1Page extends Hmma090Page  {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 法人名
	 */
	@PageScope
	@ByteLength(maximum=40, maximumMessageId="Wapp0024", target="doSetting", charSet="Shift_JIS")
	public String csCorporateName;
	/**
	 * 代表者名
	 */
	@PageScope
	@ByteLength(maximum=40, maximumMessageId="Wapp0024", target="doSetting", charSet="Shift_JIS")
	public String csRepresentativeName;
	/**
	 * 郵便番号
	 */
	@PageScope
	@Length(maximum=30, target="doSetting")
	@RegularExpression(messageId="Eapp0020",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU , target="doSetting")
	public String csPostNo;
	/**
	 * 住所
	 */
	@PageScope
	@ByteLength(maximum=48, maximumMessageId="Wapp0024", target="doSetting", charSet="Shift_JIS")
	public String csAddress;
	/**
	 * 電話
	 */
	@PageScope
	@ByteLength(maximum=40, maximumMessageId="Wapp0024", target="doSetting", charSet="Shift_JIS")
	@RegularExpression(messageId="Eapp0007",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU , target="doSetting")
	public String csTel;
	/**
	 * 入会金の有無
	 */
	@PageScope
	public boolean csEntranceFeeFlag;
	/**
	 * 前受金保全措置フラグ
	 */
	@PageScope
	public boolean csAdvancesConservationFlag;
	/**
	 * 前受金保全措置の内容
	 */
	@PageScope
	@ByteLength(maximum=70, maximumMessageId="Wapp0024", target="doSetting", charSet="Shift_JIS")
	public String csAdvancesConservationContent;
	/**
	 * 概要書PDFアップロードした一時ファイル
	 */
	@PageScope
	public File csOutlinePdfUploadTempFile;
	/**
	 * 概要書PDFアップロードファイル
	 */
	@PageScope
	public UploadedFile csOutlinePdfUploadedFile;
	/**
	 * 約款のPDFアップロードした一時ファイル
	 */
	@PageScope
	public File csClausePdfUploadTempFile;
	/**
	 * 約款のPDFアップロードファイル
	 */
	@PageScope
	public UploadedFile csClausePdfUploadedFile;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 店舗名
	 */
	@PageScope
	public String officeName;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 契約書設定
	 */
	@PageScope
	public ContractSettingDto contractSettingDto;

	/**
	 * 概要書面プレビューPDFパス
	 */
	@PageScope
	public String outlinePreviewPdfPath;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 一括設定フラグ
	 */
	@PageScope
	public boolean allConfigurationFlag;

	/**
	 * 店舗コード
	 */
	@SubapplicationScope
	public Integer selectOffice;

	/**
	 * インサートフラグ
	 */
	@PageScope
	public boolean insertFlag;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma090J1";

	/**
	 * 画面ロジック
	 */
	public transient Hmma090J1Logic hmma090J1Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 */
	public Class initialize() throws Exception{
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//所属店舗グループ設定
		this.syozokuTenpoGroupName =
			this.hmma090J1Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		//有効機能の取得
		if (appFunctionCds == null) {
			appFunctionCds = hmma090J1Logic.getAppFunctionCdArray(this.getHansokuUserDto().getCompanyCd());
		}

		//一括設定フラグ設定（selectOfficeがnullのとき一括設定）
		this.allConfigurationFlag = this.selectOffice == null;

		//店舗名（一括設定じゃないとき設定）
		if(!this.allConfigurationFlag){
			this.officeName = this.hmma090J1Logic.officeDao.selectById(this.selectOffice).getOfName();
		}

		//契約書設定を取得して画面項目に設定する
		this.setContractSetting();

		//概要書面プレビューPDF作成
		this.outlinePreviewPdfPath = this.createOutlinePreviewPdf();

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() throws ParseException{
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		//this.setAuthority();

		return null;

	}

	/**
	 * 契約書設定を取得して画面項目に設定する
	 */
	private void setContractSetting(){

		if(this.allConfigurationFlag){
			this.contractSettingDto = null;
		}else{
			this.contractSettingDto = this.hmma090J1Logic.selectContractSetting(this.getHansokuUserDto().getCompanyCd(), this.selectOffice);
		}

		if(this.contractSettingDto == null){
			this.csCorporateName = null;
			this.csRepresentativeName = null;
			this.csPostNo = null;
			this.csAddress = null;
			this.csTel = null;
			this.csEntranceFeeFlag = true;
			this.csAdvancesConservationFlag = false;
			this.csAdvancesConservationContent = null;
			this.csOutlinePdfUploadTempFile = null;
			this.csOutlinePdfUploadedFile = null;
			this.csClausePdfUploadTempFile = null;
			this.csClausePdfUploadedFile = null;
			this.insertFlag = true;
		}else{
			this.csCorporateName = this.contractSettingDto.getCsCorporateName();
			this.csRepresentativeName = this.contractSettingDto.getCsRepresentativeName();
			this.csPostNo = this.contractSettingDto.getCsPostNo();
			this.csAddress = this.contractSettingDto.getCsAddress();
			this.csTel = this.contractSettingDto.getCsTel();
			this.csEntranceFeeFlag = this.contractSettingDto.isCsEntranceFeeFlag();
			this.csAdvancesConservationFlag = this.contractSettingDto.isCsAdvancesConservationFlag();
			this.csAdvancesConservationContent = this.contractSettingDto.getCsAdvancesConservationContent();
			this.csOutlinePdfUploadTempFile = null;
			this.csOutlinePdfUploadedFile = null;
			this.csClausePdfUploadTempFile = null;
			this.csClausePdfUploadedFile = null;
			this.insertFlag = false;
		}

	}

	/**
	 * プレビュー用の概要書面（2枚目）PDF作成
	 * @return
	 * @throws IOException
	 * @throws DocumentException
	 */
	private String createOutlinePreviewPdf() throws IOException, DocumentException{
		if(this.csOutlinePdfUploadTempFile != null
				&& this.csOutlinePdfUploadTempFile.exists()){
			//未保存のPDF
			return this.hmma090J1Logic.createPdfOutlinePreview(this.getHansokuUserDto().getCompanyCd(), this.csOutlinePdfUploadTempFile.getPath());
		}else if(this.contractSettingDto != null && this.contractSettingDto.isCsOutlinePdfUploadFlag()
				&& this.hmma090J1Logic.isOutlinePdfFileExists(this.getHansokuUserDto().getCompanyCd(), this.selectOffice)){
			//保存済みPDF
			return this.hmma090J1Logic.createPdfOutlinePreview(this.getHansokuUserDto().getCompanyCd(), this.hmma090J1Logic.getOutlinePdfFilePath(this.getHansokuUserDto().getCompanyCd(), this.selectOffice));
		}else{
			//雛側PDF
			return this.hmma090J1Logic.createPdfOutlinePreview(this.getHansokuUserDto().getCompanyCd(), null);
		}
	}

	/**
	 * 概要書PDFアップロード
	 * @return
	 * @throws Exception
	 */
	public Class<?> doCsOutlinePdfUpLoad() throws Exception{

		if(this.csOutlinePdfUploadedFile != null){

			//テンポラリディレクトリにアップロード
			File outlinePdfFile = this.hmma090J1Logic.uploadTempPdf(this.csOutlinePdfUploadedFile, this.getHansokuUserDto().getCompanyCd());
			if(outlinePdfFile == null)return null;

			try{
				PdfReader pdfReader = new PdfReader(outlinePdfFile.getPath());
				pdfReader.getPdfVersion();
				this.csOutlinePdfUploadTempFile = outlinePdfFile;
			}catch(NoClassDefFoundError e){
				FacesMessageUtil.addWarnComponentMessage(FacesContext.getCurrentInstance(), "includeChildBody:hmma090J1Form:csOutlinePdfUploadedFile", "Wapp1919");
			}catch(Exception e){
				FacesMessageUtil.addWarnComponentMessage(FacesContext.getCurrentInstance(), "includeChildBody:hmma090J1Form:csOutlinePdfUploadedFile", "Wapp1920");
			}

			//概要書面プレビューPDF作成
			this.outlinePreviewPdfPath = this.createOutlinePreviewPdf();

		}

		return null;
	}

	/**
	 * 約款PDFアップロード
	 * @return
	 * @throws Exception
	 */
	public Class<?> doCsClausePdfUpLoad() throws Exception{

		if(this.csClausePdfUploadedFile != null){

			//テンポラリディレクトリにアップロード
			File clausePdfFile = this.hmma090J1Logic.uploadTempPdf(this.csClausePdfUploadedFile, this.getHansokuUserDto().getCompanyCd());
			if(clausePdfFile == null)return null;

			try{
				PdfReader pdfReader = new PdfReader(clausePdfFile.getPath());
				pdfReader.getPdfVersion();
				this.csClausePdfUploadTempFile = clausePdfFile;
			}catch(NoClassDefFoundError e){
				FacesMessageUtil.addWarnComponentMessage(FacesContext.getCurrentInstance(), "includeChildBody:hmma090J1Form:csClausePdfUploadedFile", "Wapp1919");
			}catch(Exception e){
				FacesMessageUtil.addWarnComponentMessage(FacesContext.getCurrentInstance(), "includeChildBody:hmma090J1Form:csClausePdfUploadedFile", "Wapp1920");
			}

		}

		return null;
	}

	/**
	 * 設定反映ボタン
	 * @return
	 * @throws IOException
	 */
	public Class<?> doSetting() throws IOException{

		if(this.allConfigurationFlag){
			this.hmma090J1Logic.allConfigurationContractSetting(this);
		}else{
			if(this.insertFlag){
				this.hmma090J1Logic.insertContractSetting(this);
			}else{
				this.hmma090J1Logic.updateContractSetting(this);
			}
		}

		FacesMessageUtil.addInfoMessage("Iapp1975");
		return null;
	}

	/**
	 * 郵便番号から住所を設定
	 */
	public void doSetAddressByZipCode() {
		String[] address = GrStr.getaddressByZipCode(this.csPostNo);
		if (address != null) {
			this.csAddress = address[0] + address[1] + address[2];
		} else {
			this.csAddress = null;
			if (!GrStr.isBlank(this.csPostNo)) {
				throw new SRuntimeException("Eapp0047");
			}
		}
	}

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 概要書PDFの登録があるか？
	 * @return
	 */
	public boolean isOutlinePdf(){
		if(this.csOutlinePdfUploadTempFile != null){
			return true;
		}else if(this.contractSettingDto != null && this.contractSettingDto.isCsOutlinePdfUploadFlag()){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 概要書PDFのファイルが存在するか？
	 * @return
	 */
	public boolean isOutlinePdfFileExists(){
		if(this.csOutlinePdfUploadTempFile != null){
			return this.csOutlinePdfUploadTempFile.exists();
		}else if(this.contractSettingDto != null && this.contractSettingDto.isCsOutlinePdfUploadFlag()){
			return this.hmma090J1Logic.isOutlinePdfFileExists(this.getHansokuUserDto().getCompanyCd(), this.selectOffice);
		}else{
			return false;
		}
	}

	/**
	 * 約款PDFの登録があるか？
	 * @return
	 */
	public boolean isClausePdf(){
		if(this.csClausePdfUploadTempFile != null){
			return true;
		}else if(this.contractSettingDto != null && this.contractSettingDto.isCsClausePdfUploadFlag()){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 約款PDFのファイルが存在するか？
	 * @return
	 */
	public boolean isClausePdfFileExists(){
		if(this.csClausePdfUploadTempFile != null){
			return this.csClausePdfUploadTempFile.exists();
		}else if(this.contractSettingDto != null && this.contractSettingDto.isCsClausePdfUploadFlag()){
			return this.hmma090J1Logic.isClausePdfFileExists(this.getHansokuUserDto().getCompanyCd(), this.selectOffice);
		}else{
			return false;
		}
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

	/**
	 * 概要書面PDFリンク
	 */
	public String getOutlinePdfLinkHref(){
		String path;
		if(this.csOutlinePdfUploadTempFile != null){
			path =
				HmConst.CONTRACT_PDF_FOLDER_NAME +
				"/" +
				HmConst.TEMP_FOLDER_NAME +
				"/" +
				this.csOutlinePdfUploadTempFile.getParentFile().getName() +
				"/" +
				this.csOutlinePdfUploadTempFile.getName();
		}else{
			path =
				HmConst.COMPANY_FOLDER_NAME + 
				"/" +
				this.getHansokuUserDto().getCompanyCd().toString() +
				"/" +
				HmConst.OFFICE_FOLDER_NAME +
				"/" +
				this.selectOffice.toString() +
				"/" +
				HmConst.CONTRACT_PDF_FOLDER_NAME +
				"/" +
				HmConst.OUTLINE_PDF_FILE_NAME;
		}
		return  "hmma09099.html?printType=" + HmConst.PRINT_TYPE_PDF + "&dataPath=" + path + "&newwindow=true";
	}

	/**
	 * 概要書面プレビューPDFリンク
	 * @return
	 */
	public String getOutlinePreviewPdfLinkHref(){
		return  "hmma09099.html?printType=" + HmConst.PRINT_TYPE_PDF + "&dataPath=" + this.outlinePreviewPdfPath + "&newwindow=true";
	}


	/**
	 * 約款PDFリンク
	 */
	public String getClausePdfLinkHref(){
		String path;
		if(this.csClausePdfUploadTempFile != null){
			path =
				HmConst.CONTRACT_PDF_FOLDER_NAME +
				"/" +
				HmConst.TEMP_FOLDER_NAME +
				"/" +
				this.csClausePdfUploadTempFile.getParentFile().getName() +
				"/" +
				this.csClausePdfUploadTempFile.getName();
		}else{
			path =
				HmConst.COMPANY_FOLDER_NAME + 
				"/" +
				this.getHansokuUserDto().getCompanyCd().toString() +
				"/" +
				HmConst.OFFICE_FOLDER_NAME +
				"/" +
				this.selectOffice.toString() +
				"/" +
				HmConst.CONTRACT_PDF_FOLDER_NAME +
				"/" +
				HmConst.CLAUSE_PDF_FILE_NAME;
		}
		return  "hmma09099.html?printType=" + HmConst.PRINT_TYPE_PDF + "&dataPath=" + path + "&newwindow=true";
	}


}
