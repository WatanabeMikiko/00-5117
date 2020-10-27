/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma005;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Email;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.util.UploadedFile;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.StepOshiraseCategoryDto;
import jp.co.groony.hm.dto.StepSendMailMagazineDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * ステップメール詳細
 *
 * @author ikemoto
 *
 */
public class Hmma00564Page extends Hmma005Page {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
	/**
	 * 配信メルマガ番号
	 */
	@SubapplicationScope
	public Integer stmgNo;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * テスト送信先メールアドレス
	 */
	@PageScope
	@Required(target="doSendTest")
	@Email(target="doSendTest", pattern=HmConst.EMAIL_VALIDATOR_PATTERN)
	public String sendTestMadd;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * メルマガ送信アカウント
	 */
	@PageScope
	public String mgFromMadd;
	/**
	 * 送信者表示名
	 */
	@PageScope
	public String mgFromName;
	/**
	 * 配信ステータス名称
	 */
	@PageScope
	public String smgSendStatusName;
	/**
	 * 配信メルマガタイトル
	 */
	@SubapplicationScope
	public String smgTitle;
	/**
	 * 配信メルマガ本文
	 */
	@SubapplicationScope
	public String smgText;
	/**
	 * メルマガ本文(携帯プレビュー)
	 */
	@PageScope
	public String mgtTextMobPrev;
	/**
	 * 配信メルマガフッター
	 */
	@SubapplicationScope
	public String smgFooter;
	/**
	 * 添付ファイル
	 */
	@PageScope
	public UploadedFile attachFile;

	/**
	 * 添付ファイル名
	 */
	@SubapplicationScope
	public String attachFileName;

	/**
	 * 添付ファイル名リストインデックス
	 */
	public int attachFileNameIndex;

	/**
	 * 添付ファイル名リスト
	 */
	@SubapplicationScope
	public List<String> attachFileNameItems;

	/**
	 * 添付ファイル名ハッシュテーブル
	 */
	@SubapplicationScope
	public Hashtable<String, Integer> attachFileNameHt;

	/**
	 * 添付ファイルリスト連番
	 */
	@SubapplicationScope
	public int attachIdx;

	/**
	 * 書式区分（ラジオボタン）
	 */
	@PageScope
	public String smgTxtFormat;

	/**
	 * ステップ項目
	 */
	@PageScope
	public Integer stmgStepItemCd;

	/**
	 * 配信条件日数
	 */
	@PageScope
	public Integer stmgStepDay;

	/**
	 * ステップメールの登録店舗
	 */
	@PageScope
	public Integer stmgOfficeCd;

	/**
	 * 特定商品ID
	 */
	@PageScope
	public String goodsId4Param;


	/**
	 * 特定商品名
	 */
	@PageScope
	public String stepGoodsName;

	/**
	 * 店舗名
	 */
	@PageScope
	public String ofName;

	/**
	 * 配信状況
	 */
	@PageScope
	public String stmgSendStatus;

	/**
	 * お知らせタイトル
	 */
	@PageScope
	public String roTitle;

	/**
	 * お知らせ本文（本文に含まれる画像リンクは絶対URL）
	 */
	@PageScope
	public String roText;

	/**
	 * お知らせアイキャッチ画像 絶対URL
	 */
	@PageScope
	public String roEyeCatchingImgUrl;

	/**
	 * お知らせ投稿店舗名
	 */
	@PageScope
	public String roToukouOfficeName;

	/**
	 * お知らせ投稿スタッフ名
	 */
	@PageScope
	public String roToukouUserName;

	/**
	 * お知らせ投稿スタッフ性別
	 */
	@PageScope
	public String roToukouUserSex;

	/**
	 * カテゴリ名
	 */
	@PageScope
	public List<StepOshiraseCategoryDto> categoryNameItems;
	@PageScope
	public int categoryNameIndex;
	@PageScope
	public String rocCategoryName;

	/**
	 * お知らせアイキャッチアップロード画像有無
	 */
	@PageScope
	public boolean attachFileEyecatchImgFlg = false;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 配信メルマガ情報（更新用）
	 */
	@SubapplicationScope
	public List<StepSendMailMagazineDto> smgDtoForUpdItems;

	/**
	 * サブウインドウの戻り先
	 */
	@SubapplicationScope
	public Class windowRetPage;
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 配信メルマガ添付画像有無
	 */
	@PageScope
	public boolean smgImageFlg;
	/**
	 * メルマガ配信先区分が「顧客登録者に配信する」かどうかのフラグ
	 */
	@SubapplicationScope
	public boolean mgTargetkbnKokyakuFlg;
	/**
	 * メルマガ配信日時区分が「日時指定配信」かどうかのフラグ
	 */
	@PageScope
	public boolean smgSendDatetimeTimerFlg;

	/**
	 * 添付ファイル処理フラグ
	 * ※trueの場合initialize実行時に添付ファイルをダウンロードする
	 */
	public boolean attachProcFlg;

	/**
	 * 選択された添付ファイルのリスト内インデックス
	 */
	public int selAttachIdx;

	/**
	 * 配信先区分フラグ（顧客登録者から個別指定して配信する）
	 */
	@SubapplicationScope
	public boolean mgTargetKbnIndividualFlg;

	/**
	 * メール本文のPREタグ表示有無フラグ
	 * 書式がテキストならば改行を表示するためPREタグを表示する
	 */
	@PageScope
	public boolean preFlg;

	/**
	 * HTMLで使用している画像ファイルの物理パス
	 */
	@PageScope
	public List<String> htmlImgFileList;

	/**
	 * ステップメール配信中ならばtrue
	 */
	@PageScope
	public boolean execMailSend;

	/**
	 * メール有効フラグ
	 */
	@PageScope
	public boolean mailFlag;
	/**
	 * お知らせ有効フラグ
	 */
	@PageScope
	public boolean oshiraseFlag;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00564Logic hmma00564Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma005_hmma00557";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//戻る対策　添付ファイルが引き継がれてしまう不具合の対応
		this.attachFileNameItems = null;

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//サブウインドウの戻り先ページを設定
		this.windowRetPage = Hmma00564Page.class;

		//画面入力パラメータチェック
		if(null == this.stmgNo){
			throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		}

		this.mgTargetkbnKokyakuFlg = false;
		this.mgTargetKbnIndividualFlg = false;

		//配信メルマガ情報を取得し画面表示項目に設定
		//配信メルマガ情報の取得
		this.smgDtoForUpdItems = new ArrayList<StepSendMailMagazineDto>();
		this.smgDtoForUpdItems.add(this.mailMagazineLogic.selStmgById(this.getHansokuUserDto().getCompanyCd(), this.stmgNo));

		//画面情報の初期設定
		this.setInitPageInfo();

		//特定商品名
		if (this.isStepMailGoods()) {
			GoodsDto goodsDto = this.hmma00564Logic.getGoodsDto(this.hansokuUserDto.getCompanyCd(), this.goodsId4Param);
			if (goodsDto != null) {
				this.stepGoodsName = goodsDto.getGdsGoodsName();
				goodsDto = null;
			}
		}

		//店舗名取得
		OfficeDto officeDto = this.hmma00564Logic.getOfficeDto(this.stmgOfficeCd);
		this.ofName = officeDto.getOfName();
		officeDto = null;

		// 添付ファイルダウンロード
		if( true == this.attachProcFlg ) {
			this.attachProc();
			this.attachProcFlg = false;
			return null;
		}

		return null;
	}


	/**
	 * @return
	 */
	public Class prerender() throws IOException {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		this.setAuthority();

		//画面情報の初期設定
		this.setInitPageInfo();

		//PREタグの表示有無
		if (HmConst.SMG_SEND_FORMAT_TEXT.equals(this.smgDtoForUpdItems.get(0).getStmgTextFormat())) {
			this.preFlg = true;
		}

		//配信中か否か
		this.execMailSend = this.hmma00564Logic.isExecMailSend(this.stmgNo);

		if (this.execMailSend) {
			FacesMessageUtil.addInfoMessage("Wapp1058");
		}

		return null;
	}

	/**
	 * ステップメール一覧画面遷移
	 * @return
	 */
	public Class doHmma00557() {

		return Hmma00557Page.class;
	}

	/**
	 * 配信メルマガ一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo, mgNoPd00500,pageNum00500,sortType00500,pageLimit00500")
	public Class doHmma00500() {

		return Hmma00500Page.class;
	}

	/**
	 * ステップメール編集画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="stmgNo,smgDtoForUpdItems")
	public Class doHmma00565() {

		return Hmma00565Page.class;
	}


	/**
	 * 画面情報設定
	 */
	private void setInitPageInfo() throws IOException {

		if (this.smgDtoForUpdItems.get(0) == null) {
    		this.smgDtoForUpdItems = new ArrayList<StepSendMailMagazineDto>();
    		this.smgDtoForUpdItems.add(this.mailMagazineLogic.selStmgById(this.getHansokuUserDto().getCompanyCd(), this.stmgNo));
		}

		//配信メルマガ情報を画面表示項目に設定
		this.smgSendStatusName = this.smgDtoForUpdItems.get(0).getStmgSendStatusName();
		this.smgTitle = this.smgDtoForUpdItems.get(0).getStmgTitle();
		this.smgText = this.smgDtoForUpdItems.get(0).getStmgText();
		if (this.smgText != null) {
			this.mgtTextMobPrev = this.smgText.replace("\n", "<br/>");
		}
		this.smgFooter = this.smgDtoForUpdItems.get(0).getStmgFooter();

		this.mgFromMadd = this.smgDtoForUpdItems.get(0).getMgFromMadd();
		this.mgFromName = this.smgDtoForUpdItems.get(0).getMgFromName();

		this.smgTxtFormat = this.smgDtoForUpdItems.get(0).getStmgTextFormat();

		//添付ファイルの参照
		if (this.smgDtoForUpdItems.get(0).isStmgImage()) {

			this.attachFileNameItems = new ArrayList<String>();
			this.attachFileNameHt = new Hashtable<String, Integer>();
			String td = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
    			HmConst.COMPANY_FOLDER_NAME + File.separator +
    			this.getHansokuUserDto().getCompanyCd() + File.separator +
    			HmConst.SMG_STEP_FOLDER_NAME + File.separator +
    			this.stmgNo.toString() + File.separator +
    			HmConst.SMG_IMG_FOLDER_NAME;

			// ファイル名
			String fileName = "";

			List<File> dList = GrFile.getFileListSortByTime( td, false );
			for(File mgDir : (List<File>) dList){
				//フォルダ内のファイルを取得
				List<File> fList = GrFile.getFileListInDir( td + File.separator + mgDir.getName());
				for(File mgFile : (List<File>) fList){
					fileName = mgFile.getName();
        			// 画面表示用のファイル名リスト
        			this.attachFileNameItems.add( fileName );
        			// ハッシュテーブルでファイル名と連番を保持(送信時に添付ファイルのパスを判断するため)
        			this.attachFileNameHt.put( fileName, new Integer(mgDir.getName()) );
				}
    			// リストの連番
    			this.attachIdx = new Integer(mgDir.getName());
			}

		}

    	//ステップ項目
    	this.stmgStepItemCd = this.smgDtoForUpdItems.get(0).getStmgStepItemCd();
    	//配信条件日数
    	this.stmgStepDay = this.smgDtoForUpdItems.get(0).getStmgStepDay();
    	//ステップメールの登録店舗
    	this.stmgOfficeCd = this.smgDtoForUpdItems.get(0).getOfficeCd();
    	//特定商品ID
    	this.goodsId4Param = this.smgDtoForUpdItems.get(0).getStmgGoodsId();
    	//配信状況
    	this.stmgSendStatus = this.smgDtoForUpdItems.get(0).getStmgSendStatus();

		//お知らせタイトル
		this.roTitle = this.smgDtoForUpdItems.get(0).getStmgOshiraseTitle();
		//お知らせ本文（本文に含まれる画像リンクは絶対URL）
		this.roText = this.smgDtoForUpdItems.get(0).getStmgOshiraseText();
		//お知らせアイキャッチ画像 絶対URL
		this.roEyeCatchingImgUrl = this.smgDtoForUpdItems.get(0).getStmgOshiraseEyeCatchingImgUrl();
		//アイキャッチアップロード画像有無
		if (!GrStr.isBlank(this.roEyeCatchingImgUrl)) {
			this.attachFileEyecatchImgFlg = true;
		} else {
			this.attachFileEyecatchImgFlg = false;
		}
		//お知らせ投稿店舗名
		this.roToukouOfficeName = this.smgDtoForUpdItems.get(0).getStmgOshiraseToukouOfficeName();
		//お知らせ投稿スタッフ名
		this.roToukouUserName = this.smgDtoForUpdItems.get(0).getStmgOshiraseToukouUserName();
		//お知らせ投稿スタッフ性別
		this.roToukouUserSex = this.hmma00564Logic.getHaUserSex(this.getHansokuUserDto().getCompanyCd(), this.smgDtoForUpdItems.get(0).getStmgOshiraseToukouUserId());
		//お知らせカテゴリ名リストの取得
		this.categoryNameItems = this.hmma00564Logic.getCategoryDtoList(this.getHansokuUserDto().getCompanyCd(), this.smgDtoForUpdItems.get(0).getStmgNo());

		//メール有効フラグ
		this.mailFlag = this.smgDtoForUpdItems.get(0).isStmgMailFlag();
		//お知らせ有効フラグ
		this.oshiraseFlag = this.smgDtoForUpdItems.get(0).isStmgOshiraseFlag();

	}

	/**
	 * 編集ボタンのダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getdoHmma00565Disabled() {

		//配信中ならば不可
		return this.execMailSend;
	}

	/**
	 * 編集ボタンのダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public String getdoHmma00565LinkClass() throws IOException{

		if (this.getdoHmma00565Disabled()) {
			return "btn btn_15c_disabled centerAuto";
		} else {
			return "btn btn_15c centerAuto";
		}

	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

		this.doHmma00500999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00500-999");
		this.doHmma00400999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00400-999");
		this.doHmma00405999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00405-999");
		this.doHmma00507999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00507-999");
		this.doHmma00600999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00600-999");
		this.doHmma00700999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00700-999");
		this.doHmma00557999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00557-999");
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 添付ファイルダウンロード処理
	 * @throws IOException
	 */
	protected void attachProc() throws IOException {

		if( null == this.attachFileNameItems ||
				0 >= this.attachFileNameItems.size() ) {
			return;
		}

		String fileName = this.attachFileNameItems.get( this.selAttachIdx );
		Integer idx = this.attachFileNameHt.get( fileName );

		String attachFilePath =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			this.getHansokuUserDto().getCompanyCd() + File.separator +
			HmConst.SMG_STEP_FOLDER_NAME + File.separator +
			this.stmgNo.toString() + File.separator +
			HmConst.SMG_IMG_FOLDER_NAME + File.separator + idx;

		this.dlAttachFile( fileName, attachFilePath );
	}

	/**
	 * テストメール送信
	 * @throws IOException
	 */
	public Class doSendTest() throws IOException{

		//HTML内のファイルパスを取得
		this.htmlImgFileList = hmCommonLogic.getFilePathFromHtmlImg(this.smgText + this.smgFooter);

		//送信
		this.hmma00564Logic.sendTestMailMagazine(this);

		//正常送信完了メッセージ
		FacesMessageUtil.addInfoMessage("Iapp1051");

		return null;
	}

	/**
	 * 添付ファイル一覧ダイナミックプロパティ
	 */
	public String getOpenAttachHref() throws IOException {

		return "hmma00564.html?stmgNo=" + this.stmgNo + "&attachProcFlg=true" + "&selAttachIdx=" + this.attachFileNameIndex;
	}

	/**
	 * ステップメール（誕生月）否か
	 * @return
	 */
	public boolean isStepMailBirthday() {

		if (HmConst.STEP_MAIL_BIRTHDAY.equals(stmgStepItemCd)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * ステップメール（特定商品）否か
	 * @return
	 */
	public boolean isStepMailGoods() {

		if (HmConst.STEP_MAIL_GOODS.equals(stmgStepItemCd)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * ステップメール（新規来店）否か
	 * @return
	 */
	public boolean isStepMailFirstSales() {

		if (HmConst.STEP_MAIL_FIRST_SALES.equals(stmgStepItemCd)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * ステップメール（2回目来店）否か
	 * @return
	 */
	public boolean isStepMailSecondSales() {

		if (HmConst.STEP_MAIL_SECOND_SALES.equals(stmgStepItemCd)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * ステップメール（3回目来店）否か
	 * @return
	 */
	public boolean isStepMailThirdSales() {

		if (HmConst.STEP_MAIL_THIRD_SALES.equals(stmgStepItemCd)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * ステップメール（4回目来店）否か
	 * @return
	 */
	public boolean isStepMailFourthSales() {

		if (HmConst.STEP_MAIL_FOURTH_SALES.equals(stmgStepItemCd)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * ログイン者の所属が単独店舗
	 */
	public boolean isUserBelongOffice() {

		//ログイン者の所属店舗グループ取得
		TenpoGroupDto tenpoGroupDto = this.hmma00564Logic.selectTenpoGroupById(this.hansokuUserDto.getTenpoGroupNo());

		if (tenpoGroupDto == null) {
			return false;
		}

		//全店所属ならば、所属店舗無し
		if (HmConst.TENPO_GROUP_KBN_ALL.equals(tenpoGroupDto.getTenpoGroupKbn())) {
			tenpoGroupDto = null;
			return false;

		//単独店舗
		} else if (HmConst.TENPO_GROUP_KBN_ONE.equals(tenpoGroupDto.getTenpoGroupKbn())) {

			tenpoGroupDto = null;
			return true;
		//店舗グループ
		} else {

			tenpoGroupDto = null;
			return false;
		}

	}

	/**
	 * 配信ステータス画像のダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public String getSmgSendStatusImgSrc() throws IOException{

		String ret = null;
		ret = this.hmCommonLogic.getImageUrl(HmConst.RERATIVE_PATH) +
				"/hmma005/smgSendStatus_" + this.stmgSendStatus + ".gif";

		return ret;
	}

	/**
	 * アップロードアイキャッチ画像
	 *
	 * @return
	 */
	public String geteyecatchUploadImageSrc() {
		return this.roEyeCatchingImgUrl;
	}

	/**
	 * 投稿店舗名の有無
	 * @return
	 */
	public boolean isExistsRoToukouOfficeName() {

		if (GrStr.isBlank(this.roToukouOfficeName)) {
			return false;
		} else {
			return true;
		}
	}


	/**
	 * 投稿スタッフの有無
	 * @return
	 */
	public boolean isExistsRoToukouUserName() {

		if (GrStr.isBlank(this.roToukouUserName)) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * 投稿スタッフアイコン
	 * @return
	 */
	public String getroToukouUserIconSrc() {

		if (GrStr.isBlank(this.roToukouUserSex)) {
			return "../../../img/hmma/icon/bis_other.png";
		}

		if ("1".equals(this.roToukouUserSex)) {
			return "../../../img/hmma/icon/bis_man.png";
		} else if ("2".equals(this.roToukouUserSex)) {
			return "../../../img/hmma/icon/bis_women.png";
		} else {
			return "../../../img/hmma/icon/bis_other.png";
		}
	}

	/**
	 * カテゴリリスト最終行
	 * @return
	 */
	public boolean isLastIndex_CategoryNameItems() {
		if (this.categoryNameItems != null && this.categoryNameItems.size()-1 == this.categoryNameIndex) {
			return true;
		} else {
			return false;
		}
	}

}
