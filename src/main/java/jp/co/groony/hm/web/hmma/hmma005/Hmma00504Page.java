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

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Email;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.util.UploadedFile;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuKanriGroupDto;
import jp.co.groony.hm.dto.MailMagazineDto;
import jp.co.groony.hm.dto.MailSignatureDto;
import jp.co.groony.hm.dto.MgTemplateDto;
import jp.co.groony.hm.dto.SendMailMagazineDto;
import jp.co.groony.hm.logic.GenerationLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 配信メルマガ編集
 * @author T.Anzawa
 *
 */
public class Hmma00504Page extends Hmma005Page {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
	/**
	 * 配信メルマガ情報（更新用）
	 * ※編集確認画面への出力情報でもある。
	 */
	@SubapplicationScope
	public List<SendMailMagazineDto> smgDtoForUpdItems;

	/**
	 * メルマガDTO
	 */
	@SubapplicationScope
	public List<MailMagazineDto> mgDtoItems;

	/**
	 * 配信メルマガ番号
	 */
	@SubapplicationScope
	public Integer smgNo;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 配信先区分
	 */
	@SubapplicationScope
	public String mgTargetKbn;
	/**
	 * アドレス区分
	 */
	@SubapplicationScope
	public String mgTargetTadd;
	/**
	 * メルマガ送信アカウント
	 */
	@SubapplicationScope
	@Required(target="doHmma00505")
	@Email(target="doHmma00505", pattern=HmConst.EMAIL_VALIDATOR_PATTERN)
	@Length(maximum=100, target="doHmma00505")
	public String mgFromMadd;
	/**
	 * 送信者表示名
	 */
	@SubapplicationScope
	@Required(target="doHmma00505")
	@Length(maximum=100, target="doHmma00505")
	public String mgFromName;
	/**
	 * 配信日時区分（ラジオボタン）
	 */
	@SubapplicationScope
	@Required(target="doHmma00505")
	public String smgSendKbn;
	/**
	 * メルマガ番号（プルダウン）
	 */
	@SubapplicationScope
	public Integer mgNoPd;
	/**
	 * メルマガテンプレート番号（プルダウン）
	 */
	@SubapplicationScope
	public Integer mgtNoPd;
	/**
	 * 配信メルマガタイトル
	 */
	@SubapplicationScope
	@Required(target="doHmma00505")
	@Length(maximum=200, target="doHmma00505")
	public String smgTitle;
	/**
	 * 配信区分名称
	 */
	@SubapplicationScope
	public String smgSendKbnName;
	/**
	 * 配信日(yyyy/MM/dd)
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd", target="doHmma00505,doExceptionWindow,doIndividualWindow")
	public Timestamp smgSendDate;
	/**
	 * 配信時間(HH:mm)
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp smgSendTime;

	/**
	 * 入力用配信時間(HH:mm)
	 */
	@PageScope
	@Required(target="doHmma00505")
	@TimestampConverter(pattern="HH:mm", target="doHmma00505")
	public Timestamp smgSendTimeInput;

	/**
	 * 添付画像（アップロードファイル）
	 */
	@SubapplicationScope
	public UploadedFile uploadedFile;
	/**
	 * 配信メルマガ本文
	 */
	@SubapplicationScope
	@Required(target="doHmma00505")
	@Length(maximum=18000, target="doHmma00505")
	public String smgText;
	/**
	 * 配信メルマガフッター
	 */
	@SubapplicationScope
	@Length(maximum=3000, target="doHmma00505")
	public String smgFooter;

	/**
	 * 添付ファイル
	 */
	@SubapplicationScope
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
	 * 配信設定（顧客区分）
	 */
	@SubapplicationScope
	public String mgTargetKokbn;
	/**
	 * 配信設定（性別）
	 */
	@SubapplicationScope
	public String mgTargetSex;
	/**
	 * 配信設定（エリア）
	 */
	@SubapplicationScope
	public String mgTargetArea;
	/**
	 * 配信設定（職業）
	 */
	@SubapplicationScope
	public String mgTargetJob;
	/**
	 * 配信設定（年代）
	 */
	@SubapplicationScope
	public String mgTargetGene;

	/**
	 * 配信設定（顧客グループ）
	 */
	@SubapplicationScope
	public Integer kyaKanriGrpCd;

	/**
	 * 書式区分（ラジオボタン）
	 */
	@SubapplicationScope
	@Required(target="doHmma00505")
	public String smgTxtFormat;

	/**
	 * メール画像
	 */
	@PageScope
	public UploadedFile attachFileHtmlImg;

	/**
	 * メール画像アップロードURL
	 */
	@SubapplicationScope
	public String attachFileHtmlImgUrl;

	/**
	 * メール画像アップロード有無
	 */
	@SubapplicationScope
	public boolean attachFileHtmlImgFlg = false;

	/**
	 * 一時メール内容（書式テキスト用）
	 */
	@SubapplicationScope
	public String smgTextText;

	/**
	 * 一時メール内容（書式HTML用）
	 */
	@SubapplicationScope
	public String smgTextHtml;

	/**
	 * 一時フッター内容（書式テキスト用）
	 */
	@SubapplicationScope
	public String smgFooterText;

	/**
	 * 一時フッター内容（書式HTML用）
	 */
	@SubapplicationScope
	public String smgFooterHtml;

	/**
	 * HTML使用画像の一時フォルダ
	 */
	@SubapplicationScope
	public String smgTempDir;

	/**
	 * メール画像アップロード有無（ロード後ページ内移動用フラグ）
	 */
	@PageScope
	public boolean attachFileHtmlImgFlgOffsetTop = false;

	/**
	 * ANDまたはOR
	 */
	@SubapplicationScope
	public String schAndor;

	/**
	 * キーワード
	 */
	@SubapplicationScope
	@Length(maximum=1000, target="doHmma00505")
	public String schKyaKeyWord;

	/**
	 * 解除リンク有無
	 */
	@SubapplicationScope
	public boolean smgQuitLink;

	/**
	 * アップロード画像の伸縮率
	 */
	@PageScope
	@LongRange(minimum = 10, maximum = 300, target="doAddAttachFileHtmlImg")
	public Integer expandRate;

	/**
	 * 署名コード
	 */
	@PageScope
	public Integer mgSignatureCd;
	/**
	 * 署名リスト
	 */
	@PageScope
	public List<FormListDto> mgSignatureCdItems;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * アドレス区分名称
	 */
	@PageScope
	public String mgTargetTaddName;
	/**
	 * アドレス区分リスト
	 */
	@SubapplicationScope
	public List<FormListDto> mgTargetTaddItems;
	/**
	 * メルマガリスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> mgNoPdItems;
	/**
	 * メルマガテンプレートリスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> mgtNoPdItems;
	/**
	 * 配信ステータス名称
	 */
	@PageScope
	public String smgSendStatusName;
	/**
	 * 配信メルマガ添付画像テンポラリフォルダの添付画像URL
	 */
	@PageScope
	public String smgTempImageUrl;
	/**
	 * 配信メルマガ添付画像テンポラリフォルダの添付画像
	 */
	@PageScope
	public String smgTempImage;

	/**
	 * 配信設定（顧客区分）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> mgTargetKokbnItems;
	/**
	 * 配信設定（性別）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> mgTargetSexItems;
	/**
	 * 配信設定（エリア）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> mgTargetAreaItems;
	/**
	 * 配信設定（職業）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> mgTargetJobItems;
	/**
	 * 配信設定（年代）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> mgTargetGeneItems;
	/**
	 * 配信設定（顧客グループ）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> kyaKanriGrpCdItems;
	/**
	 * 配信除外者登録人数
	 */
	@SubapplicationScope
	public Integer mgExceptKokyakuCnt;
	/**
	 * 個別指定人数
	 */
	@SubapplicationScope
	public Integer mgIndividualKokyakuCnt;

	/**
	 * 配信顧客数
	 */
	@SubapplicationScope
	public Integer mgSendKokyakuCnt;

	/**
	 * 配信先（顧客グループ名）
	 */
	@PageScope
	public String kyaKanriGrpName;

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


/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 配信メルマガタイトル（更新前）
	 */
	@PageScope
	public String smgTitleOld;

	/**
	 * サブウインドウの戻り先
	 */
	@SubapplicationScope
	public Class<?> windowRetPage;

	/**
	 * メルマガDTO（更新前）
	 */
	@SubapplicationScope
	public List<MailMagazineDto> preMgDtoItems;

	/**
	 * 配信先区分（更新前）
	 */
	@SubapplicationScope
	public String preMgTargetKbn;
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 配信先区分フラグ（顧客登録者から個別指定して配信する）
	 */
	@SubapplicationScope
	public boolean mgTargetKbnIndividualFlg;
	/**
	 * 配信先区分フラグ（購読登録フォームからの登録者のみに配信する）
	 */
	@SubapplicationScope
	public boolean mgTargetKbnFormregistFlg;
	/**
	 * 配信メルマガ添付画像テンポラリフォルダに添付画像が登録されているか
	 */
	@PageScope
	public boolean smgTempImageFlg;
	/**
	 * メルマガ配信日時区分が「日時指定配信」かどうかのフラグ
	 */
//	@PageScope
//	public boolean smgSendDatetimeTimerFlg;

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
	 * ウインドウ制御変数(hidden)
	 */
	@PageScope
	public String windowCtrl;

	/**
	 * メルマガ配信先区分が「顧客登録者に配信する」かどうかのフラグ
	 */
	@SubapplicationScope
	public boolean mgTargetkbnKokyakuFlg;

	/**
	 * 会社情報（回数券利用数の更新で使う）
	 */
	@SubapplicationScope
	public List<CompanyDto> coDtoItems;

	/**
	 * 更新前配信顧客数
	 */
	@SubapplicationScope
	public int initSendCnt;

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

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00504Logic hmma00504Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma005_hmma00504";
	/**
	 * メルマガ編集確認画面Viewid
	 */
	private static final String HMMA00505_VIEWID = "hmma00505.html";

	/**
	 * 顧客除外
	 */
	private static final String HMMA00554IF_VIEWID = "hmma00554If.html";
	/**
	 * 顧客指定
	 */
	private static final String HMMA00551IF_VIEWID = "hmma00551If.html";

	/**
	 * 顧客指定
	 */
	private static final String HMMA00550IF_VIEWID = "hmma00550If.html";

	/**
	 * 会社TBL DAO
	 */
	public CompanyDao companyDao;

	/**
	 * 年代ロジック
	 */
	public transient GenerationLogic generationLogic;

	/**
	 * 限定検索設定
	 */
	@PageScope
	public boolean isLimitedDisplayKokyaku1;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {

		this.mgTargetKbn = HmConst.MG_TARGETKBN_INDIVIDUAL;

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面入力パラメータチェック
		if(null == this.smgDtoForUpdItems) throw new Exception(this.labelHelper.getLabelValue("E0000001"));

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		// 限定検索設定を取得する
		this.isLimitedDisplayKokyaku1 = super.isLimitedDisplayKokyaku1() & !isAllTenpoUser(this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserId());

		//サブウインドウの戻り先ページを設定
		this.windowRetPage = Hmma00504Page.class;

		//テンプレート適応
		if (this.mgtNoPd != null) {
			this.doApplyTemplate();
			this.mgtNoPd = null;
			return null;
		}

		//編集確認画面からの戻る時でなければ
		if(!GrFile.getFnameFromUrl(this.previousViewId).equals(HMMA00505_VIEWID)
				&& !GrFile.getFnameFromUrl(this.previousViewId).equals(HMMA00550IF_VIEWID)
				&& !GrFile.getFnameFromUrl(this.previousViewId).equals(HMMA00551IF_VIEWID)){

    		//画面情報の初期設定
    		if(GrStr.isBlank(this.smgTitle)){

    			//配信リストからテンポラリ配信リストへ登録
   				this.hmma00504Logic.regMgTmpIndividual(this.smgDtoForUpdItems.get(0).getMgNo(), this.getHansokuUserDto().getCompanyCd(),
   						this.getHansokuUserDto().getHaUserId(), this.request.getRequestedSessionId());

    			if(null != this.smgDtoForUpdItems.get(0).getSmgImage()){
    				if (this.attachFileNameItems == null || this.attachFileNameItems.size() == 0) {
        				//配信メルマガ添付画像フォルダから、配信メルマガ添付画像テンポラリフォルダに画像コピー
        				this.hmma00504Logic.copySmgImage2Smgtmp(this.smgDtoForUpdItems.get(0).getSmgNo(), this.getHansokuUserDto());
    				}
    			}else{
    				if (this.attachFileNameItems == null || this.attachFileNameItems.size() == 0) {
        				//配信メルマガ添付画像テンポラリフォルダを削除
        				this.hmma00504Logic.delSmgtmpDir(this.hansokuUserDto);
    				}
    			}

    			//更新前配信顧客数
        		this.initSendCnt = this.mailMagazineLogic.selMgKokyakuCount(this.getHansokuUserDto().getCompanyCd(), this.mgDtoItems.get(0).getMgNo());

    			//会社情報の取得
        		this.coDtoItems = new ArrayList<CompanyDto>();
    			this.coDtoItems.add(this.companyDao.selectById(hansokuUserDto.getCompanyCd()));

    		}

    		// 添付ファイルダウンロード
    		if( true == this.attachProcFlg ) {
    			this.attachProc();
    			this.attachProcFlg = false;
    			return null;
    		}

    		//画面情報の初期設定
    		if(GrStr.isBlank(this.smgTitle)){
       			this.setInitPageInfo();
    		}

		}

    	//キーワード初期値
    	if (GrStr.isBlank(this.schAndor)) {
    		this.schAndor = "AND";
    	}

		return null;
	}

	/**
	 * @return
	 * @throws IOException
	 */
	public Class<?> prerender() throws IOException {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		this.setAuthority();

    	//今月送信可能メルマガ件数
    	this.getMailSendAbleCnt();

		//メルマガテンプレートリスト（プルダウン）の設定　※Ajaxで変えられるのでprerenderで設定
		this.mgtNoPdItems = this.mailMagazineLogic.getMgtFormList(this.getHansokuUserDto().getCompanyCd());

    	//メルマガ署名の一覧を返す
    	this.mgSignatureCdItems = hmma00504Logic.getMgSignatureDtoList(this.hansokuUserDto.getCompanyCd());

		//配信メルマガ添付画像テンポラリフォルダの添付画像の設定
		if(null != (this.smgTempImage = this.hmma00504Logic.getSmgTempImage(this.hansokuUserDto))){
			//画像あり
			this.smgTempImageFlg = true;
			this.smgTempImageUrl =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
				HmConst.COMPANY_FOLDER_NAME + "/" +
				this.hansokuUserDto.getCompanyCd() + "/" +
				HmConst.SMG_FOLDER_NAME + "/" +
				HmConst.SMG_IMGTEMP_FOLDER_NAME + "_" + this.hansokuUserDto.getHaUserId() + "/" +
				this.smgTempImage;
		}else{
			//画像なし
			this.smgTempImageFlg = false;
			this.smgTempImage = null;
			this.smgTempImageUrl = null;
		}

		//メルマガリスト（プルダウン）の初期設定
		this.mgNoPdItems = this.mailMagazineLogic.getMgFormList2(this.hansokuUserDto.getCompanyCd());
		this.mgNoPd = this.smgDtoForUpdItems.get(0).getMgNo();

		//アドレス区分リストの設定
		if(null == this.mgTargetTaddItems) this.mgTargetTaddItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_TARGET_KBN);

		//配信設定（顧客区分）リストの設定
		if(null == this.mgTargetKokbnItems) this.mgTargetKokbnItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_KOKYAKU_KBN);
		//配信設定（性別）リストの設定
		if(null == this.mgTargetSexItems) this.mgTargetSexItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_SEX_CD);
		//配信設定（エリア）リストの設定
		if(null == this.mgTargetAreaItems) this.mgTargetAreaItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_AREA_CD);
		//配信設定（職業）リストの設定
		if(null == this.mgTargetJobItems) this.mgTargetJobItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_JOB_CD);
		//配信設定（年代）リストの設定
		if(null == this.mgTargetGeneItems) this.mgTargetGeneItems = this.generationLogic.getFormList(this.hansokuUserDto.getCompanyCd());

		// 顧客グループリスト
		this.kyaKanriGrpCdItems =
			this.hmKokyakuKanriGroupLogic.getKyaKanrilGrpFormList( this.hansokuUserDto.getCompanyCd() );

		//テンポラリ配信リスト件数
		this.mgIndividualKokyakuCnt = mailMagazineLogic.selCntTmpIndividualBySessionId(this.request.getRequestedSessionId());

		//配信日時の表示
		if (this.smgSendTime != null) {
			this.smgSendTimeInput = this.smgSendTime;
		}

		//絞り込み条件の名称取得
		if (GrStr.isBlank(this.mgTargetKokbn)) {
			this.mgTargetKokbnName = HmConst.NO_CHOICE;
		} else {
			this.mgTargetKokbnName = this.hmCommonLogic.getItemName(HmConst.HCD_KOKYAKU_KBN, this.mgTargetKokbn);
		}
		if (GrStr.isBlank(this.mgTargetSex)) {
			this.mgTargetSexName = HmConst.NO_CHOICE;
		} else {
			this.mgTargetSexName = this.hmCommonLogic.getItemName(HmConst.HCD_SEX_CD, this.mgTargetSex);
		}
		if (GrStr.isBlank(this.mgTargetArea)) {
			this.mgTargetAreaName = HmConst.NO_CHOICE;
		} else {
			this.mgTargetAreaName = this.hmCommonLogic.getItemName(HmConst.HCD_AREA_CD, this.mgTargetArea);
		}
		if (GrStr.isBlank(this.mgTargetJob)) {
			this.mgTargetJobName = HmConst.NO_CHOICE;
		} else {
			this.mgTargetJobName = this.hmCommonLogic.getItemName(HmConst.HCD_JOB_CD, this.mgTargetJob);
		}
		if (GrStr.isBlank(this.mgTargetGene)) {
			this.mgTargetGeneName = HmConst.NO_CHOICE;
		} else {
			this.mgTargetGeneName = this.generationLogic.getGenerationName(this.hansokuUserDto.getCompanyCd(), this.mgTargetGene);
		}
		if (GrStr.isBlank(this.mgTargetTadd)) {
			this.mgTargetTaddName = HmConst.NO_CHOICE;
		} else {
			this.mgTargetTaddName = this.hmCommonLogic.getItemName(HmConst.HCD_TARGET_KBN, this.mgTargetTadd);
		}
		KokyakuKanriGroupDto kgDto = this.hmKokyakuKanriGroupLogic.getKyaKanrilGrp(this.kyaKanriGrpCd);
		this.kyaKanriGrpName = kgDto.getKokyakuGroupName();
		if (GrStr.isBlank(this.kyaKanriGrpName)) this.kyaKanriGrpName = HmConst.NO_CHOICE;

		//キーワード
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

		return null;
	}

	/**
	 * 編集確認画面遷移
	 * @return
	 * @throws IOException
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="smgNo,smgDtoForUpdItems,mgDtoItems,schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo,mgNoPd00500,pageNum00500,sortType00500,pageLimit00500,attachFileNameItems,attachFileNameHt,attachIdx,mgTargetKbn,mgTargetTadd,mgFromMadd,mgFromName,mgTargetKokbn,mgTargetSex,mgTargetArea,mgTargetJob,mgTargetGene,mgTargetKbnKokyakuFlg,mgTargetKbnIndividualFlg,mgTargetKbnFormregistFlg,coDtoItems,initSendCnt,preMgTargetKbn,preMgDtoItems,kyaKanriGrpCd,,smgTxtFormat,attachFileHtmlImgUrl,attachFileHtmlImgFlg,smgTextText,smgTextHtml,smgFooterText,smgFooterHtml,smgTempDir,schAndor,schKyaKeyWord,smgQuitLink,mgSendKokyakuCnt")
	public Class<?> doHmma00505() throws IOException, java.text.ParseException {

//編集確認時の排他制御でいいか・・。画面情報をとりなおさなければいけないので・・
//		//現時点での配信ステータスをチェック
//		final SendMailMagazineDto smgDto = this.mailMagazineLogic.selSmgById(this.smgDtoForUpd.getSmgNo());
//		if(!HmConst.SMG_SEND_STATUS_EXPECTED.equals(smgDto.getSmgSendStatus())){
//			//「配信予定」でなければ、警告メッセージを設定して自画面遷移。
//			FacesMessageUtil.addWarnMessage("Wapp1054");
//			return null;
//		}

		//HTMLの場合、画像ファイルがアップロードされているかチェック
		if (HmConst.MG_FORMAT_HTML.equals(smgTxtFormat)) {

			this.smgTextHtml = this.smgText;
			this.smgFooterHtml = this.smgFooter;

    		if (!this.hmCommonLogic.isExistHtmlImg(this.smgText+this.smgFooter)) {
    			FacesMessageUtil.addInfoMessage("Eapp0041");
    			return null;
    		}
		}
		//配信時間の生成
		if (this.smgSendTimeInput != null) {
			this.smgSendTime = GrDate.strToTimestamp("1970-01-01 " + GrDate.timestampToStr(this.smgSendTimeInput, "HH:mm") + ":00", "yyyy-MM-dd HH:mm:ss");
		}

		//日時指定配信が選択されていた場合、配信日・配信時間の必須バリデーションを行う
		if(HmConst.SMG_SEND_DATETIME_TIMER.equals(this.smgSendKbn)){
			boolean valflg = false;
			if(null == this.smgSendDate){
				//配信日未設定
	    		this.facesMessageHelper.addWarnMessage("includeChildBody:hmma00504Form:smgSendDate", "Wapp1051");
	    		this.attachFileHtmlImgFlgOffsetTop = false;	//フラグ戻さないと画像にスクロールされる
	    		valflg = true;
			}
			if(null == this.smgSendTime){
				//配信時間未設定
	    		this.facesMessageHelper.addWarnMessage("includeChildBody:hmma00504Form:smgSendTime", "Wapp1052");
	    		this.attachFileHtmlImgFlgOffsetTop = false;	//フラグ戻さないと画像にスクロールされる
	    		valflg = true;
			}
			if(valflg) return null;	//バリデーションに引っかかったのでリターン
		}

		//配信日時のチェック
		if(HmConst.SMG_SEND_DATETIME_TIMER.equals(this.smgSendKbn)){
			Integer minute;
			final Timestamp smdSendDatetime = this.hmma00504Logic.combineSmgDateTime(this.smgSendDate, this.smgSendTime);
			if(null != (minute = this.hmma00504Logic.chkSendDateTime(smdSendDatetime, this.getHansokuUserDto()))){
				//配信日時が「現在日時+X分」以内であれば、警告メッセージを設定して自画面遷移。
				List<Object> olist = new ArrayList<Object>();
				olist.add(minute);
				FacesMessageUtil.addInfoMessage("Wapp1055", olist.toArray());
				this.attachFileHtmlImgFlgOffsetTop = false;	//フラグ戻さないと画像にスクロールされる
				return null;
			}
		}
		/*
		2009/03/25 ikemoto 複数ファイル対応のためここではアップしない。
		//添付画像処理
		if(null != this.uploadedFile){
			//配信メルマガ添付画像テンポラリフォルダに画像をアップロード
			this.hmma00504Logic.uploadImage2Smgtmp(this.uploadedFile, this.hansokuUserDto);
		}else if(null == this.hmma00504Logic.getSmgTempImage(this.hansokuUserDto)){
			//配信メルマガ添付画像テンポラリフォルダを削除
			this.hmma00504Logic.delSmgtmpDir(this.hansokuUserDto);
		}
		*/

		//選択されたメルマガについて、メルマガを送信した場合にメルマガ配信数が上限を超えないかチェックする。
		if(this.hmma00504Logic.isOverMaxMgSendCnt(this)){
			//警告メッセージを設定して自画面遷移。
			FacesMessageUtil.addWarnMessage("Wapp1053");
   			this.attachFileHtmlImgFlgOffsetTop = false;	//フラグ戻さないと画像にスクロールされる
			return null;
		}

		//画面入力情報を配信メルマガ情報（更新用）に設定
		this.setSmgDtoForUpd();

		return Hmma00505Page.class;
	}

	/**
	 * 配信メルマガ詳細画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="smgNo,smgDtoForUpdItems,mgDtoItems,schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo, mgNoPd00500,pageNum00500,sortType00500,pageLimit00500,mgExceptKokyakuCnt")
	public Class<?> doHmma00503() {

		return Hmma00503Page.class;
	}

	/**
	 * 署名リストからの選択で署名の更新
	 * @return
	 * @throws IOException
	 */
	public Class<?> doChangeSignature() throws IOException {

		MailSignatureDto dto = hmma00504Logic.getMgSignatureDto(this.hansokuUserDto.getCompanyCd(), this.mgSignatureCd);

    	//テキスト
    	if ("1".equals(this.smgTxtFormat)) {
		    smgFooterText = dto.getSigText();
    	}	else {
		    smgFooterHtml = dto.getSigText().replaceAll("\n", "<br/>");
		    smgFooterHtml = dto.getSigText().replaceAll("\r\n", "<br/>");
    	}

		return null;
	}

	/**
	 * 添付ファイル参照ボタン
	 * @return
	 * @throws IOException
	 */
	public Class<?> doRefAttachFile() throws IOException{

		//物理パスの生成
		String attachFilePath =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			this.hansokuUserDto.getCompanyCd() + File.separator +
			HmConst.SMG_FOLDER_NAME + File.separator +
			HmConst.SMG_IMGTEMP_FOLDER_NAME + "_" + this.hansokuUserDto.getHaUserId() + File.separator +
			this.smgTempImage;

		this.hmmaCommonLogic.refDownloadFile( this.response, this.facesContext, attachFilePath );

		return null;
	}

	/**
	 * 添付画像解除
	 * @return
	 * @throws IOException
	 */
	public Class<?> doCancelImage() throws IOException {

		this.hmma00504Logic.delSmgtmpDir(this.hansokuUserDto);

		return null;
	}

	/**
	 * 画面情報設定
	 */
	private void setInitPageInfo() throws IOException {

		//配信メルマガ情報を画面表示項目に設定
		//2010/11/01 ikemoto テンプレート番号を持っていると配信顧客の選択画面から戻った時にテンプレート番号を参照して
		//本文をテンプレートで上書いてしまうためテンプレート番号は取得しない。
		//this.mgtNoPd = this.smgDtoForUpdItems.get(0).getMmtNo();
		this.smgSendStatusName = this.smgDtoForUpdItems.get(0).getSmgSendStatusName();
		this.smgTitle = this.smgDtoForUpdItems.get(0).getSmgTitle();
		this.smgSendKbn = this.smgDtoForUpdItems.get(0).getSmgSendKbn();
		this.smgSendKbnName = this.smgDtoForUpdItems.get(0).getSmgSendKbnName();
		this.smgSendDate = this.smgDtoForUpdItems.get(0).getSmgSendDatetime();
		this.smgSendTime = this.smgDtoForUpdItems.get(0).getSmgSendDatetime();
		this.smgText = this.smgDtoForUpdItems.get(0).getSmgText();
		this.smgFooter = this.smgDtoForUpdItems.get(0).getSmgFooter();

		this.mgFromMadd = this.smgDtoForUpdItems.get(0).getMgFromMadd();
		this.mgFromName = this.smgDtoForUpdItems.get(0).getMgFromName();
		this.smgTxtFormat = this.smgDtoForUpdItems.get(0).getSmgTextFormat();
		this.smgQuitLink = this.smgDtoForUpdItems.get(0).isSmgQuitLink();

		//テキストの画面表示
		if (HmConst.SMG_SEND_FORMAT_TEXT.equals(this.smgTxtFormat)) {
    		this.smgTextText = this.smgText;
    		this.smgFooterText = this.smgFooter;
		} else {
        	this.smgTextHtml = this.smgText;
        	this.smgFooterHtml = this.smgFooter;
		}

		//添付ファイルの参照
		if ("true".equals(this.smgDtoForUpdItems.get(0).getSmgImage()) && this.attachFileNameItems == null) {

			this.attachFileNameItems = new ArrayList<String>();
			this.attachFileNameHt = new Hashtable<String, Integer>();
			String td = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
    			HmConst.COMPANY_FOLDER_NAME + File.separator +
    			this.getHansokuUserDto().getCompanyCd() + File.separator +
    			HmConst.SMG_FOLDER_NAME + File.separator +
    			this.smgDtoForUpdItems.get(0).getSmgNo().toString() + File.separator +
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

		//読者グループの場合
		if (this.mgDtoItems.get(0).isMgSendGrp()) {
			this.mgTargetKbn = "3";
   			this.mgTargetkbnKokyakuFlg = false;
   			this.mgTargetKbnIndividualFlg = false;
		} else {
    		//メルマガ基本情報を取得し画面表示項目に設定
    		this.mgTargetKbn = mgDtoItems.get(0).getMgTargetKbn();

			this.mgTargetkbnKokyakuFlg = false;
			//テンポラリ配信リスト件数
			this.mgIndividualKokyakuCnt = mailMagazineLogic.selCntTmpIndividualBySessionId(this.request.getRequestedSessionId());

			this.mgTargetKbnIndividualFlg = true;
		}

		//mailMagazineDto.setMgNote(page.mgNote);
/*
		//画面制御項目の設定
		if(HmConst.SMG_SEND_DATETIME_TIMER.equals(this.smgDtoForUpd.getSmgSendKbn())){
			this.smgSendDatetimeTimerFlg = true;
		}else{
			this.smgSendDatetimeTimerFlg = false;
		}
*/
		//画面保持情報の設定
		this.smgTitleOld = this.smgDtoForUpdItems.get(0).getSmgTitle();

		//更新前配信区分の保持
		this.preMgTargetKbn = this.mgTargetKbn;
		//更新前メルマガDTOの保持
		this.preMgDtoItems = new ArrayList<MailMagazineDto>();
		this.preMgDtoItems.add(this.mailMagazineLogic.selMailMagazineById(this.getHansokuUserDto().getCompanyCd(), this.smgDtoForUpdItems.get(0).getMgNo()));
	}

	/**
	 * 画面入力情報を配信メルマガ情報（更新用）に設定
	 */
	private void setSmgDtoForUpd() {

		this.smgDtoForUpdItems.get(0).setMgFromMadd(this.mgFromMadd);
		this.smgDtoForUpdItems.get(0).setMgFromName(this.mgFromName);
		this.smgDtoForUpdItems.get(0).setMgNo(this.mgNoPd);
		this.smgDtoForUpdItems.get(0).setMmtNo(this.mgtNoPd);	//状態維持のために。
		this.smgDtoForUpdItems.get(0).setSmgTitle(this.smgTitle);
		this.smgDtoForUpdItems.get(0).setSmgSendKbn(this.smgSendKbn);
		if(HmConst.SMG_SEND_DATETIME_NONDELAY.equals(this.smgSendKbn)){
			//とりあえずNULLクリアしないで残しておく。
		}else if(HmConst.SMG_SEND_DATETIME_TIMER.equals(this.smgSendKbn)){
			Timestamp smgSendDateTime = this.hmma00504Logic.combineSmgDateTime(this.smgSendDate,this.smgSendTime);
			this.smgDtoForUpdItems.get(0).setSmgSendDatetime(smgSendDateTime);
		}else{
			throw new SRuntimeException("Eapp0003");
		}

		this.smgDtoForUpdItems.get(0).setSmgText(this.smgText);
		this.smgDtoForUpdItems.get(0).setSmgFooter(this.smgFooter);


		mgDtoItems.get(0).setMgTargetKbn(this.mgTargetKbn);
		mgDtoItems.get(0).setMgTargetKbnName(this.hmCommonLogic.getItemName(HmConst.HCD_MG_TARGET_KBN, this.mgTargetKbn));


		if(HmConst.MG_TARGETKBN_KOKYAKU.equals(this.mgTargetKbn)){
			mgDtoItems.get(0).setMgTargetTadd(this.mgTargetTadd);
			mgDtoItems.get(0).setMgTargetKokbn(this.mgTargetKokbn);
			mgDtoItems.get(0).setMgTargetSex(this.mgTargetSex);
			mgDtoItems.get(0).setMgTargetArea(this.mgTargetArea);
			mgDtoItems.get(0).setMgTargetJob(this.mgTargetJob);
			mgDtoItems.get(0).setMgTargetGene(this.mgTargetGene);
			mgDtoItems.get(0).setMgDelflg(false);
			mgDtoItems.get(0).setMgSendGrp(false);
			mgDtoItems.get(0).setMgSubscribeFlg(false);
			mgDtoItems.get(0).setMgKyaKanriGrpCd(this.kyaKanriGrpCd);
		//配信グループ
		}else if(HmConst.MG_TARGETKBN_FORMREGIST.equals(this.mgTargetKbn)){
			this.mgDtoItems = new ArrayList<MailMagazineDto>();
			this.mgDtoItems.add(this.mailMagazineLogic.selMailMagazineById(this.getHansokuUserDto().getCompanyCd(), this.mgNoPd));
			this.mgDtoItems.get(0).setMgTargetKbnName(this.mgDtoItems.get(0).getMgName());
			this.smgDtoForUpdItems.get(0).setMgNo(this.mgNoPd);
			this.smgDtoForUpdItems.get(0).setSmgQuitLink(this.smgQuitLink);
		}
	}
	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom,schSmgSendDatetimeTo, mgNoPd00500,pageNum00500,sortType00500,pageLimit00500")
	public Class<?> doHmma00500() {

		//一覧画面に遷移
		return Hmma00500Page.class;
	}

	/**
	 * テンプレート一覧画面へ遷移
	 *
	 * @return
	 */
	public Class<?> doHmma00526() {

		//テンプレート一覧画面に遷移
		return Hmma00526Page.class;
	}

	/**
	 * テンプレート適用ボタン押下
	 * @return
	 * @throws IOException
	 */
	public Class<?> doApplyTemplate() throws IOException {

		if(null == this.mgtNoPd){
			return null;
		}

		//テンプレート情報の取得
		final MgTemplateDto mgtDto = this.mailMagazineLogic.selMgTemplateById(this.mgtNoPd);

		//画面項目に適用する。
		this.smgTitle = mgtDto.getMgtTitle();
		this.smgText = mgtDto.getMgtText();
		//this.smgFooter = mgtDto.getMgtFooter();
		this.smgTxtFormat = mgtDto.getMgtTextFormat();

		//テキストの画面表示
		if (HmConst.SMG_SEND_FORMAT_TEXT.equals(this.smgTxtFormat)) {
    		this.smgTextText = this.smgText;
    		//this.smgFooterText = this.smgFooter;
		} else {
        	this.smgTextHtml = this.smgText;
        	//this.smgFooterHtml = this.smgFooter;
		}

		this.attachFileNameItems = new ArrayList<String>();
		this.attachFileNameHt = new Hashtable<String, Integer>();
		//配信メルマガ添付画像テンポラリフォルダにテンプレートの登録画像をコピー
		if("true".equals(mgtDto.getMgtImage())){
			this.hmma00504Logic.copyMgtImage2Smgtmp(this.mgtNoPd, this.hansokuUserDto);

    		//添付ファイルの参照
			String td =
    			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
    			HmConst.COMPANY_FOLDER_NAME + File.separator +
    			this.hansokuUserDto.getCompanyCd() + File.separator +
    			HmConst.SMG_FOLDER_NAME + File.separator +
    			HmConst.SMG_IMGTEMP_FOLDER_NAME + "_" + this.hansokuUserDto.getHaUserId();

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

		//HTMLメール画像が存在すればtempフォルダにコピーする
		String mgtHtmlImg =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			this.hansokuUserDto.getCompanyCd() + File.separator +
			HmConst.MGT_FOLDER_NAME + File.separator +
			this.mgtNoPd + File.separator + HmConst.MG_HTML_IMG_FOLDER_NAME;
		if (GrFile.isExistDirectory(mgtHtmlImg)) {
			//添付フォルダがなければ生成
			if (GrStr.isBlank(this.smgTempDir)) {
				this.smgTempDir = GrDate.getSysDateTimeStr("yyyyMMdd") + GrStr.getRandomStr();
			}

    		String smgtmpDir =
    			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
    			HmConst.COMPANY_FOLDER_NAME + File.separator +
    			this.hansokuUserDto.getCompanyCd() + File.separator + HmConst.SMG_FOLDER_NAME + File.separator +
    			HmConst.TEMP_FOLDER_NAME + File.separator + this.smgTempDir + File.separator +
    			HmConst.MG_HTML_IMG_FOLDER_NAME + File.separator ;

    		GrFile.copyDirectory(mgtHtmlImg, smgtmpDir);
		}

		return null;
	}

	/**
	 * 配信メルマガ添付画像URL[ダイナミックプロパティ]
	 * @return
	 */
	public String getSmgTempImageUrlHref(){
		//prerenderでセットされた値を返却
		return this.smgTempImageUrl;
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
	 * 添付ファイル追加
	 * @return
	 */
	public void doAddAttachFile() throws IOException {

		if( null != this.attachFile ) {

			if( null == this.attachFileNameItems ) {
				this.attachFileNameItems = new ArrayList<String>();
			}
			if( null == this.attachFileNameHt ) {
				this.attachFileNameHt = new Hashtable<String, Integer>();
			}

			// リストの連番
			this.attachIdx++;

			// ファイル名
			String fileName = GrFile.getFileName( this.attachFile.getName() );
			// 既に同名のファイルがアップロードされている場合は、ファイル名に連番を振る。
			String newName = this.getAttachFileName( fileName, this.attachFileNameItems );

			// 画面表示用のファイル名リスト
			this.attachFileNameItems.add( newName );

			// ハッシュテーブルでファイル名と連番を保持(送信時に添付ファイルのパスを判断するため)
			this.attachFileNameHt.put( newName, this.attachIdx );

			//配信メルマガ添付画像テンポラリフォルダに画像をアップロード
			this.hmma00504Logic.uploadImage2Smgtmp(this.attachFile, this.hansokuUserDto, this.attachIdx);
			// ファイル名が変更されている場合は物理ファイルリネイム
			if( false == fileName.equals( newName ) ) {
				this.renameAttachFile( fileName, newName );
			}
		}

		this.attachFile = null;
	}

	/**
	 * ファイル名リネーム
	 * @param srcFileName
	 * @param destFileName
	 */
	private void renameAttachFile( final String srcFileName, final String destFileName )
	throws IOException {

		String filePath =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			this.hansokuUserDto.getCompanyCd() + File.separator +
			HmConst.SMG_FOLDER_NAME + File.separator +
			HmConst.SMG_IMGTEMP_FOLDER_NAME + "_" + this.hansokuUserDto.getHaUserId() + File.separator +
			this.attachIdx + File.separator;

			GrFile.moveFile( filePath + srcFileName, filePath + destFileName );
	}

	/**
	 * 添付ファイル一覧ダイナミックプロパティ
	 */
	public String getOpenAttachHref() throws IOException {

		return "hmma00504.html?attachProcFlg=true" + "&selAttachIdx=" + this.attachFileNameIndex;
	}

	/**
	 * 添付ファイル削除
	 *
	 */
	public void doDelAttach() throws IOException {

		if( null != this.attachFileNameItems &&
				0 < this.attachFileNameItems.size() ) {

			Integer attachIdx =
				this.attachFileNameHt.get( this.attachFileNameItems.get( this.attachFileNameIndex ) );

			String filePath =
    			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
    			HmConst.COMPANY_FOLDER_NAME + File.separator +
    			this.hansokuUserDto.getCompanyCd() + File.separator +
    			HmConst.SMG_FOLDER_NAME + File.separator +
    			HmConst.SMG_IMGTEMP_FOLDER_NAME + "_" + this.hansokuUserDto.getHaUserId() + File.separator +
    			attachIdx + File.separator;

			// ファイル削除
			GrFile.del( filePath );

			// リストからの削除
			this.attachFileNameItems.remove( this.attachFileNameIndex );
		}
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
			this.hansokuUserDto.getCompanyCd() + File.separator +
			HmConst.SMG_FOLDER_NAME + File.separator +
			HmConst.SMG_IMGTEMP_FOLDER_NAME + "_" + this.hansokuUserDto.getHaUserId() + File.separator +
			idx;

		this.dlAttachFile( fileName, attachFilePath );
	}

	/**
	 * 個別指定配信顧客設定ウインドウの呼び出し
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties="smgDtoForUpdItems,mgDtoItems,schSmgTitle,schSmgSendStatus,schSmgSendDatetimeFrom," +
					   "schSmgSendDatetimeTo,mgNoPd00500,pageNum00500,sortType00500,pageLimit00500," +
					   "attachFileNameItems,attachFileNameHt,attachIdx,mgTargetKbn," +
//					   "mgTargetTadd," +
					   "mgFromMadd,mgFromName," +
//					   "mgTargetKokbn,mgTargetSex,mgTargetArea,mgTargetJob," +
//					   "mgTargetGene," +
					   "mgTargetKbnKokyakuFlg," +
					   "mgTargetKbnIndividualFlg,mgTargetKbnFormregistFlg,coDtoItems," +
					   "initSendCnt,windowRetPage,mgtNoPd,smgTitle,smgSendKbn,smgSendDate,smgSendTime," +
					   "smgText,smgFooter,mgExceptKokyakuCnt,mgIndividualKokyakuCnt,preMgTargetKbn," +
					   "preMgDtoItems," +
//					   "kyaKanriGrpCd," +
					   "mgTargetKokbnItems,mgTargetSexItems,mgTargetAreaItems,mgTargetJobItems," +
					   "mgTargetGeneItems,mgTargetTaddItems,kyaKanriGrpCdItems," +
				   	   "smgTxtFormat,attachFileHtmlImgUrl,attachFileHtmlImgFlg,smgTextText," +
				   	   "smgTextHtml,smgFooterText,smgFooterHtml,smgTempDir,schAndor,schKyaKeyWord,smgQuitLink")
	public Class<?> doIndividualWindow() {

		//this.windowCtrl = "INDIVIDUAL_WINDOW";

		return Hmma00551IfPage.class;
	}

	/**
	 * アップロード画像のソース
	 * @return
	 * @throws IOException
	 */
	public String getAttachFileHtmlImgUrlSrc() throws IOException{
		if (GrStr.isBlank(this.attachFileHtmlImgUrl)) {
			return "";
		} else {
			return this.attachFileHtmlImgUrl;
		}
	}

	/**
	 * メール画像アップロード
	 * @return
	 */
	public void doAddAttachFileHtmlImg() throws IOException, InterruptedException {

		if( null != this.attachFileHtmlImg ) {

//			// アップロードファイル名チェック
//			if( true == GrFile.invalidName( GrFile.getFileName( this.attachFileHtmlImg.getName() ) ) ) {
//	    		Object[] args = { this.attachFileHtmlImg.getName() };
//	    		throw new SRuntimeException( "Wapp0003", args );
//			}
			// アップロードファイル拡張子チェック
			if( false == GrFile.isImageFile( this.attachFileHtmlImg.getName(), false ) ) {
				Object[] args = { this.attachFileHtmlImg.getName() };
				throw new SRuntimeException( "Wapp0004", args );
			}

			//添付フォルダがなければ生成
			if (GrStr.isBlank(this.smgTempDir)) {
				this.smgTempDir = GrDate.getSysDateTimeStr("yyyyMMdd") + GrStr.getRandomStr();
			}
			// ファイル名
			//配信メルマガ添付画像テンポラリフォルダに画像をアップロード
			this.attachFileHtmlImgUrl = this.hmma00504Logic.uploadHtmlImage2Smgtmp(this.attachFileHtmlImg, this.smgTempDir, this.hansokuUserDto, this.expandRate);
			this.expandRate = null;
			this.attachFileHtmlImgFlg = true;
			this.attachFileHtmlImgFlgOffsetTop = true;

    		//htmlで使用している画像の合計サイズチェック
    		String buf = this.hmCommonLogic.getStrParam(null, null, "html.mail.total.image.size");
    		long limSizeNum = new Long(buf.substring(0, buf.indexOf("-")));
    		String limSizeStr = buf.substring(buf.indexOf("-")+1, buf.length());
    		List<String> fList = this.hmCommonLogic.getFilePathFromHtmlImg(this.smgText + this.smgFooter);

    		long fSize = 0;
        	for(String fpath : (List<String>) fList) {
        		File f = new File(fpath);
        		if (f != null) {
        			fSize += f.length();
        		}
        	}
    		if (fSize > limSizeNum) {
    			this.attachFileHtmlImgUrl = "";
    			this.attachFileHtmlImgFlg = false;
    			this.attachFileHtmlImgFlgOffsetTop = false;	//フラグ戻さないと画像にスクロールされる
    			Object[] args = { "メルマガ本文", limSizeStr };
    			throw new SRuntimeException("Eapp0035",args);
    		}
		}
		this.attachFile = null;
	}
}
