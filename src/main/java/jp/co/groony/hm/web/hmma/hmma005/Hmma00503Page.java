/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma005;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KokyakuKanriGroupDto;
import jp.co.groony.hm.dto.MailMagazineDto;
import jp.co.groony.hm.dto.SendMailMagazineDto;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Email;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.util.UploadedFile;

/**
 * 配信メルマガ詳細
 * @author T.Anzawa
 *
 */
public class Hmma00503Page extends Hmma005Page {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
	/**
	 * 配信メルマガ番号
	 */
	@SubapplicationScope
	public Integer smgNo;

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
	 * メルマガ名
	 */
	@PageScope
	public String mgName;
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
	 * アドレス区分名称
	 */
	@PageScope
	public String mgTargetTaddName;
	/**
	 * 配信先区分名称
	 */
	@PageScope
	public String mgTargetKbnName;
	/**
	 * 配信先（顧客区分）名称
	 */
	@PageScope
	public String mgTargetKokbnName;
	/**
	 * 配信先（性別）名称
	 */
	@PageScope
	public String mgTargetSexName;
	/**
	 * 配信先（エリア）名称
	 */
	@PageScope
	public String mgTargetAreaName;
	/**
	 * 配信先（職業）名称
	 */
	@PageScope
	public String mgTargetJobName;
	/**
	 * 配信先（年代）名称
	 */
	@PageScope
	public String mgTargetGeneName;
	/**
	 * 配信ステータス名称
	 */
	@PageScope
	public String smgSendStatusName;
	/**
	 * 配信メルマガ削除フラグ
	 */
	@PageScope
	public boolean smgDelflg;
	/**
	 * 配信メルマガタイトル
	 */
	@SubapplicationScope
	public String smgTitle;
	/**
	 * 配信区分名称
	 */
	@PageScope
	public String smgSendKbnName;
	/**
	 * 配信日(yyyy/MM/dd)
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp smgSendDate;
	/**
	 * 配信時間(HH:mm)
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp smgSendTime;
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
	 * 配信メルマガ添付画像URL
	 */
	@PageScope
	public String smgImageUrl;
	/**
	 * 配信メルマガ添付画像
	 */
	@PageScope
	public String smgImage;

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
	 * 配信除外顧客登録人数
	 */
	@SubapplicationScope
	public Integer mgExceptKokyakuCnt;
	/**
	 * 個別指定顧客登録人数
	 */
	@SubapplicationScope
	public Integer mgIndividualKokyakuCnt;

	/**
	 * 配信顧客数
	 */
	@PageScope
	public Integer mgSendKokyakuCnt;

	/**
	 * 配信先（顧客グループ名）
	 */
	@PageScope
	public String kyaKanriGrpName;

	/**
	 * ANDまたはOR
	 */
	@PageScope
	public boolean schAndorFlg;

	/**
	 * キーワード
	 */
	@PageScope
	public boolean schKyaKeyWordFlg;

	/**
	 * ANDまたはOR
	 */
	@PageScope
	public String schAndor;

	/**
	 * キーワード
	 */
	@PageScope
	public String schKyaKeyWord;

	/**
	 * 解除リンク有無
	 */
	@PageScope
	public boolean smgQuitLink;

	/**
	 * 書式区分（ラジオボタン）
	 */
	@PageScope
	public String smgTxtFormat;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 配信メルマガ情報（更新用）
	 */
	@SubapplicationScope
	public List<SendMailMagazineDto> smgDtoForUpdItems;

	/**
	 * メルマガDTO
	 */
	@SubapplicationScope
	public List<MailMagazineDto> mgDtoItems;

	/**
	 * メルマガコード
	 */
	@SubapplicationScope
	public Integer mgNo;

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

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00503Logic hmma00503Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma005_hmma00503";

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
		this.windowRetPage = Hmma00503Page.class;

		//画面入力パラメータチェック
		if(null == this.smgNo){
			throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		}

		this.mgTargetkbnKokyakuFlg = false;
		this.mgTargetKbnIndividualFlg = false;

		//配信メルマガ情報を取得し画面表示項目に設定
		//配信メルマガ情報の取得
		this.smgDtoForUpdItems = new ArrayList<SendMailMagazineDto>();
		this.smgDtoForUpdItems.add(this.mailMagazineLogic.selSmgById(this.getHansokuUserDto().getCompanyCd(), this.smgNo));

		//画面情報の初期設定
		this.setInitPageInfo();

		//配信除外顧客リストの取得（サブウインドウでの表示用）
		if(HmConst.MG_TARGETKBN_KOKYAKU.equals(this.mgDtoItems.get(0).getMgTargetKbn())){
			this.mgExceptKokyakuCnt = this.mailMagazineLogic.selCntMgExceptKokyaku(this.getHansokuUserDto().getCompanyCd(), this.smgDtoForUpdItems.get(0).getMgNo());
		}

		//個別指定顧客リストの取得（サブウインドウでの表示用）
		if(HmConst.MG_TARGETKBN_INDIVIDUAL.equals(this.mgDtoItems.get(0).getMgTargetKbn())){
			Integer addDspSize = this.hmCommonLogic.getIntegerParam(this.hansokuUserDto.getCompanyCd(), null, "hmma00453.add.cutsize");
			//※ユーザが登録したリストをそのまま表示したいため、アドレス=NULL、メルマガ購読フラグ="false"の顧客情報も取得する。
			this.mgIndividualKokyakuCnt = this.mailMagazineLogic.selMgIndividualKokyakuCnt(this.getHansokuUserDto().getCompanyCd(), this.smgDtoForUpdItems.get(0).getMgNo(), true, "true");
		}

		//顧客絞り込み件数
		this.mgSendKokyakuCnt = this.mailMagazineLogic.selMgKokyakuCount(this.getHansokuUserDto().getCompanyCd(), this.smgDtoForUpdItems.get(0).getMgNo());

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

    	//今月送信可能メルマガ件数
    	this.getMailSendAbleCnt();

		//画面情報の初期設定
		this.setInitPageInfo();

		//PREタグの表示有無
		if (HmConst.SMG_SEND_FORMAT_TEXT.equals(this.smgDtoForUpdItems.get(0).getSmgTextFormat())) {
			this.preFlg = true;
		}


		return null;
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
	 * 配信メルマガ編集画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="smgNo,smgDtoForUpdItems,mgDtoItems,schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo, mgNoPd00500,pageNum00500,sortType00500,pageLimit00500,mgExceptKokyakuCnt")
	public Class doHmma00504() {

		return Hmma00504Page.class;
	}


	/**
	 * 画面情報設定
	 */
	private void setInitPageInfo() throws IOException {

		if (this.smgDtoForUpdItems.get(0) == null) {
    		this.smgDtoForUpdItems = new ArrayList<SendMailMagazineDto>();
    		this.smgDtoForUpdItems.add(this.mailMagazineLogic.selSmgById(this.getHansokuUserDto().getCompanyCd(), this.smgNo));
		}

		//配信メルマガ情報を画面表示項目に設定
		this.smgDelflg = this.smgDtoForUpdItems.get(0).isSmgDelflg();
		this.smgSendStatusName = this.smgDtoForUpdItems.get(0).getSmgSendStatusName();
		this.smgTitle = this.smgDtoForUpdItems.get(0).getSmgTitle();
		this.smgSendKbnName = this.smgDtoForUpdItems.get(0).getSmgSendKbnName();
		this.smgSendDate = this.smgDtoForUpdItems.get(0).getSmgSendDatetime();
		this.smgSendTime = this.smgDtoForUpdItems.get(0).getSmgSendDatetime();
		this.smgText = this.smgDtoForUpdItems.get(0).getSmgText();
		if (this.smgText != null) {
			this.mgtTextMobPrev = this.smgText.replace("\n", "<br/>");
		}
		this.smgFooter = this.smgDtoForUpdItems.get(0).getSmgFooter();
		this.smgImageUrl = this.smgDtoForUpdItems.get(0).getSmgImageUrl();
		this.smgImage = this.smgDtoForUpdItems.get(0).getSmgImage();

		this.mgFromMadd = this.smgDtoForUpdItems.get(0).getMgFromMadd();
		this.mgFromName = this.smgDtoForUpdItems.get(0).getMgFromName();

		this.smgQuitLink = this.smgDtoForUpdItems.get(0).isSmgQuitLink();

		this.smgTxtFormat = this.smgDtoForUpdItems.get(0).getSmgTextFormat();

		//添付ファイルの参照
		if ("true".equals(this.smgImage)) {

			this.attachFileNameItems = new ArrayList<String>();
			this.attachFileNameHt = new Hashtable<String, Integer>();
			String td = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
    			HmConst.COMPANY_FOLDER_NAME + File.separator +
    			this.getHansokuUserDto().getCompanyCd() + File.separator +
    			HmConst.SMG_FOLDER_NAME + File.separator +
    			this.smgNo.toString() + File.separator +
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
		//メルマガ基本情報を取得し画面表示項目に設定
		this.mgDtoItems = new ArrayList<MailMagazineDto>();
		this.mgDtoItems.add(this.mailMagazineLogic.selMailMagazineById(this.getHansokuUserDto().getCompanyCd(), this.smgDtoForUpdItems.get(0).getMgNo()));
		this.mgNo = this.mgDtoItems.get(0).getMgNo();

		//読者グループの場合
		if (this.mgDtoItems.get(0).isMgSendGrp()) {
			this.mgTargetKbnName = this.mgDtoItems.get(0).getMgName();
   			this.mgTargetkbnKokyakuFlg = false;
		} else {
    		this.mgTargetKbnName = this.mgDtoItems.get(0).getMgTargetKbnName();
    		if(HmConst.MG_TARGETKBN_KOKYAKU.equals(this.mgDtoItems.get(0).getMgTargetKbn())){
    			this.mgTargetkbnKokyakuFlg = true;
    			//配信先絞込み設定
    			this.mgTargetKokbnName = this.mgDtoItems.get(0).getMgTargetKokbnName();
    			this.mgTargetSexName =this. mgDtoItems.get(0).getMgTargetSexName();
    			this.mgTargetAreaName = this.mgDtoItems.get(0).getMgTargetAreaName();
    			this.mgTargetJobName = this.mgDtoItems.get(0).getMgTargetJobName();
    			this.mgTargetGeneName = this.mgDtoItems.get(0).getMgTargetGeneName();
    			this.mgTargetTaddName = this.mgDtoItems.get(0).getMgTargetTaddName();
    			KokyakuKanriGroupDto kgDto = this.hmKokyakuKanriGroupLogic.getKyaKanrilGrp(mgDtoItems.get(0).getMgKyaKanriGrpCd());
    			this.kyaKanriGrpName = kgDto.getKokyakuGroupName();
    			if (GrStr.isBlank(this.kyaKanriGrpName)) this.kyaKanriGrpName = HmConst.NO_CHOICE;

    			//キーワード
    			this.schAndor = this.mgDtoItems.get(0).getMgTargetKeywordAndOr();
    			this.schKyaKeyWord = this.mgDtoItems.get(0).getMgTargetKeyword();
    			if ("AND".equals(this.schAndor)) {
    				this.schAndorFlg = true;
    			} else {
    				this.schAndorFlg = false;
    			}
    			if (GrStr.isBlank(this.schKyaKeyWord)) {
    				schKyaKeyWordFlg = false;
    			} else {
    				schKyaKeyWordFlg = true;
    			}


    		}else{
    			this.mgTargetkbnKokyakuFlg = false;
    		}

    		if(HmConst.MG_TARGETKBN_INDIVIDUAL.equals(this.mgDtoItems.get(0).getMgTargetKbn())){
    			this.mgTargetKbnIndividualFlg = true;
    		} else {
    			this.mgTargetKbnIndividualFlg = false;
    		}
		}

		//画面制御項目の設定
		this.smgImageFlg = this.smgDtoForUpdItems.get(0).isSmgImageFlg();
		if(HmConst.SMG_SEND_DATETIME_TIMER.equals(this.smgDtoForUpdItems.get(0).getSmgSendKbn())){
			this.smgSendDatetimeTimerFlg = true;
		}else{
			this.smgSendDatetimeTimerFlg = false;
		}

	}

	/**
	 * 添付ファイル参照ボタン
	 * @return
	 * @throws IOException
	 */
	public Class doRefAttachFile() throws IOException{

		//物理パスの生成
		String attachFilePath =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			this.getHansokuUserDto().getCompanyCd() + File.separator +
			HmConst.SMG_FOLDER_NAME + File.separator +
			this.smgDtoForUpdItems.get(0).getSmgNo() + File.separator +
			HmConst.SMG_IMG_FOLDER_NAME + File.separator +
			this.smgImage;

		this.hmmaCommonLogic.refDownloadFile( this.response, this.facesContext, attachFilePath );

		return null;
	}

	/**
	 * 配信ステータス画像のダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public String getSmgSendStatusImgSrc() throws IOException{

		String ret = null;
		ret = this.hmCommonLogic.getImageUrl(HmConst.RERATIVE_PATH) +
				"/hmma005/smgSendStatus_" + this.smgDtoForUpdItems.get(0).getSmgSendStatus() + ".gif";

		return ret;
	}

	/**
	 * 配信メルマガ添付画像URL[ダイナミックプロパティ]
	 * @return
	 */
	public String getSmgImageUrlHref(){
		return this.smgImageUrl;
	}

	/**
	 * 編集ボタンのダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getdoHmma00504Disabled() throws IOException{

		//削除フラグ=falseかつ配信区分が「日時指定配信」かつ配信ステータスが「配信予定」の場合のみ編集可能
		if(	false == this.mailMagazineLogic.selMailMagazineById(this.getHansokuUserDto().getCompanyCd(), this.smgDtoForUpdItems.get(0).getMgNo()).isMgDelflg() &&
			false == this.smgDtoForUpdItems.get(0).isSmgDelflg() &&
			HmConst.SMG_SEND_DATETIME_TIMER.equals(this.smgDtoForUpdItems.get(0).getSmgSendKbn()) &&
			HmConst.SMG_SEND_STATUS_EXPECTED.equals(this.smgDtoForUpdItems.get(0).getSmgSendStatus())){
			return false;
		}else{
			return true;
		}
	}

	/**
	 * 編集ボタンのダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public String getdoHmma00504LinkClass() throws IOException{

		if (this.getdoHmma00504Disabled()) {
			return "btn btn_15c_disabled centerAuto";
		} else {
			return "btn btn_15c centerAuto";
		}

	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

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
			HmConst.SMG_FOLDER_NAME + File.separator +
			this.smgNo.toString() + File.separator +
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
		this.hmma00503Logic.sendTestMailMagazine(this);

		//正常送信完了メッセージ
		FacesMessageUtil.addInfoMessage("Iapp1051");

		return null;
	}

	/**
	 * 添付ファイル一覧ダイナミックプロパティ
	 */
	public String getOpenAttachHref() throws IOException {

		return "hmma00503.html?smgNo=" + this.smgNo + "&attachProcFlg=true" + "&selAttachIdx=" + this.attachFileNameIndex;
	}

	/**
	 * 個別指定ウインドウの呼び出し
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="smgDtoForUpdItems,mgDtoItems,schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo, mgNoPd00500,pageNum00500,sortType00500,pageLimit00500,mgExceptKokyakuCnt,windowRetPage,smgNo,mgNo,smgTitle")
	public Class doIndividualWindow() {

		return Hmma00556Page.class;
	}

}
