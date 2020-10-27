/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma004;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.MailMagazineDto;
import jp.co.groony.hm.logic.GenerationLogic;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Email;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.annotation.validator.Url;

/**
 * メルマガ管理－メルマガ編集　ページ
 *
 * ※本画面ではモーダルウインドウの呼び出しを行うため、
 * メンバ変数の多くはサブアプリケーションスコープとなっている。
 *
 * @author T.Anzawa
 *
 */
public class Hmma00403Page extends Hmma004Page {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
	/**
	 * メルマガ情報（更新用）
	 */
	@SubapplicationScope
	public List<MailMagazineDto> mgDtoForUpdItems;
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 配信除外顧客リストへの追加リスト（モーダルウインドウにて編集される）
	 */
	@SubapplicationScope
	public List<KokyakuDto> mgExceptKokyakuAddItems;
	/**
	 * 配信除外顧客リストからの除外リスト（モーダルウインドウにて編集される）
	 */
	@SubapplicationScope
	public List<KokyakuDto> mgExceptKokyakuRemoveItems;
	/**
	 * メルマガ削除フラグ
	 */
	@SubapplicationScope
	public boolean mgDelflg;
	/**
	 * 配信先区分
	 */
	@SubapplicationScope
	public String mgTargetKbn;
	/**
	 * メルマガ名
	 */
	@SubapplicationScope
	@Required(target="doUpdate")
	@Length(maximum=200, target="doUpdate")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doUpdate")
	public String mgName;
	/**
	 * メルマガ送信アカウント
	 */
	@SubapplicationScope
	@Required(target="doUpdate")
	@Email(target="doUpdate", pattern=HmConst.EMAIL_VALIDATOR_PATTERN)
	@Length(maximum=100, target="doUpdate")
	public String mgFromMadd;
	/**
	 * 送信者表示名
	 */
	@SubapplicationScope
	@Required(target="doUpdate")
	@Length(maximum=100, target="doUpdate")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doUpdate")
	public String mgFromName;
	/**
	 * アドレス区分
	 */
	@SubapplicationScope
	public String mgTargetTadd;
	/**
	 * メルマガサイトURL(PC)
	 */
	@SubapplicationScope
	@Length(maximum=200, target="doInsert")
	@Url(target="doInsert")
	public String mgPcwebUrl;
	/**
	 * メルマガサイトURL(モバイル)
	 */
	@SubapplicationScope
	@Length(maximum=200, target="doInsert")
	@Url(target="doInsert")
	public String mgMbwebUrl;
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
	public String[] mgTargetArea;
	/**
	 * 配信設定（職業）
	 */
	@SubapplicationScope
	public String[] mgTargetJob;
	/**
	 * 配信設定（年代）
	 */
	@SubapplicationScope
	public String[] mgTargetGene;
	/**
	 * 備考
	 */
	@SubapplicationScope
	@Length(maximum=1000, target="doUpdate")
	public String mgNote;
	/**
	 * 購読顧客セットアップフラグ
	 */
	@SubapplicationScope
	public boolean readerSetupFlg;

	/**
	 * 購読希望者に配信フラグ
	 */
	@SubapplicationScope
	public boolean mgSubscribeFlg;

	/**
	 * 顧客グループコード
	 */
	@SubapplicationScope
	public Integer[] kyaKanriGrpCd;
	/**
	 * 顧客グループリスト
	 */
	@SubapplicationScope
	public List<FormListDto> kyaKanriGrpCdItems;

	/**
	 * ANDまたはOR
	 */
	@SubapplicationScope
	public String schAndor;

	/**
	 * キーワード
	 */
	@SubapplicationScope
	@Length(maximum=1000, target="doUpdate")
	public String schKyaKeyWord;

	/**
	 * 顧客区分（個人）
	 */
	@SubapplicationScope
	public boolean smgPersonal;

	/**
	 * 顧客区分（企業）
	 */
	@SubapplicationScope
	public boolean smgCompany;

	/**
	 * 性別（男）
	 */
	@SubapplicationScope
	public boolean smgMan;

	/**
	 * 性別（女）
	 */
	@SubapplicationScope
	public boolean smgWoman;

	/**
	 * メール種別（PC）
	 */
	@SubapplicationScope
	public boolean smgPc;

	/**
	 * メール種別（携帯）
	 */
	@SubapplicationScope
	public boolean smgMobile;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * アドレス区分リスト
	 */
	@SubapplicationScope
	public List<FormListDto> mgTargetTaddItems;
	/**
	 * 配信状態テキスト
	 */
	@SubapplicationScope
	public String mgStatusText;
	/**
	 * 配信先区分名称
	 */
	@SubapplicationScope
	public String mgTargetKbnName;
	/**
	 * 配信済件数
	 */
	@SubapplicationScope
	public Integer mgAllSendCnt;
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
	 * 配信除外者登録人数（モーダルウインドウにて編集される）
	 */
	@SubapplicationScope
	public Integer mgExceptKokyakuCnt;
	/**
	 * 個別指定人数
	 */
	@SubapplicationScope
	public Integer mgIndividualKokyakuCnt;

	/**
	 * 登録日付
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp regDate;
	/**
	 * 購読フォームからの登録者数
	 */
	@SubapplicationScope
	public Integer mgFormRegistCnt;

	/**
	 * 配信先（顧客区分）名称
	 */
	@PageScope
	public String mgTargetKokbnName;
	/**
	 * 配信先（アドレス）名称
	 */
	@PageScope
	public String mgTargetTaddName;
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

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 変更前のメルマガ名（hidden）
	 */
	@SubapplicationScope
	public String oldMgName;
	/**
	 * サブウインドウの戻り先
	 */
	@SubapplicationScope
	public Class windowRetPage;

	/**
	 * 配信除外顧客リスト（モーダルウインドウにて設定される）
	 */
	@SubapplicationScope
	public List<KokyakuDto> mgExceptKokyakuItems;


	/**
	 * メルマガコード
	 */
	@SubapplicationScope
	public Integer mgNo;
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * ウインドウ制御変数(hidden)
	 */
	@PageScope
	public String windowCtrl;
	/**
	 * 配信先区分フラグ（顧客登録者に配信する）
	 */
	@SubapplicationScope
	public boolean mgTargetKbnKokyakuFlg;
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

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00403Logic hmma00403Logic;
	/**
	 * 年代ロジック
	 */
	public transient GenerationLogic generationLogic;
	/**
	 * 画面ID
	 */
	public static final String PAGE_ID = "hmma_hmma004_hmma00403";

	/**
	 * 顧客指定
	 */
	private static final String HMMA00451IF_VIEWID = "hmma00451If.html";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * ※サブウインドウからサブミットで戻ったときもコールされます。
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面入力パラメータチェック
		if(null == this.mgDtoForUpdItems) throw new Exception(this.labelHelper.getLabelValue("E0000001"));

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//サブウインドウの戻り先ページを設定
		this.windowRetPage = Hmma00403Page.class;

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

		//画面情報の初期設定

		//顧客更新画面からの戻る時でなければ
		if(!GrFile.getFnameFromUrl(this.previousViewId).equals(HMMA00451IF_VIEWID)) {

    			this.setInitPageInfo();

    			//配信リストからテンポラリ配信リストへ登録
    			this.hmma00403Logic.regMgTmpIndividual(this.mgDtoForUpdItems.get(0).getMgNo(), this.getHansokuUserDto().getCompanyCd(),
    					this.getHansokuUserDto().getHaUserId(), this.request.getRequestedSessionId());
   		}

    	//キーワード初期値
    	if (GrStr.isBlank(this.schAndor)) {
    		this.schAndor = "AND";
    	}

		this.mgIndividualKokyakuCnt = this.mailMagazineLogic.selCntTmpIndividualBySessionId(this.request.getRequestedSessionId());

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

		//配信状態テキスト
		this.mgStatusText = this.hmma00403Logic.getMgStatusText(this.mgDtoForUpdItems.get(0).getMgNo(), this.hansokuUserDto);

		//配信除外顧客件数の設定
		if(null == this.mgExceptKokyakuCnt){
			this.mgExceptKokyakuCnt = this.mailMagazineLogic.selCntMgExceptKokyaku(this.getHansokuUserDto().getCompanyCd(), this.mgDtoForUpdItems.get(0).getMgNo());
		}

		//個別指定配信顧客件数の設定
		this.mgIndividualKokyakuCnt = this.mailMagazineLogic.selCntTmpIndividualBySessionId(this.request.getRequestedSessionId());

    	//今月送信可能メルマガ件数
    	this.getMailSendAbleCnt();

		return null;
	}

	/**
	 * 画面情報の初期設定
	 * @throws IOException
	 */
	public void setInitPageInfo() throws IOException{


		//画面情報の初期設定
		this.mgName = this.mgDtoForUpdItems.get(0).getMgName();
		this.oldMgName = this.mgDtoForUpdItems.get(0).getMgName();
		//this.mgFromMadd = this.mgDtoForUpd.getMgFromMadd();
		//this.mgFromName = this.mgDtoForUpd.getMgFromName();
		this.mgPcwebUrl = this.mgDtoForUpdItems.get(0).getMgPcwebUrl();
		this.mgMbwebUrl = this.mgDtoForUpdItems.get(0).getMgMbwebUrl();
		this.mgTargetKbn = this.mgDtoForUpdItems.get(0).getMgTargetKbn();
		this.mgTargetKokbn = this.mgDtoForUpdItems.get(0).getMgTargetKokbn();
		this.mgTargetTadd = this.mgDtoForUpdItems.get(0).getMgTargetTadd();
		this.mgTargetSex = this.mgDtoForUpdItems.get(0).getMgTargetSex();
		//this.mgTargetArea = this.mgDtoForUpdItems.get(0).getMgTargetArea();
		//this.mgTargetJob = this.mgDtoForUpdItems.get(0).getMgTargetJob();
		//this.mgTargetGene = this.mgDtoForUpdItems.get(0).getMgTargetGene();
		//this.kyaKanriGrpCd = this.mgDtoForUpdItems.get(0).getMgKyaKanriGrpCd();
		this.mgNote = this.mgDtoForUpdItems.get(0).getMgNote();
		this.mgAllSendCnt = this.mgDtoForUpdItems.get(0).getMgAllSendCnt();
		this.mgDelflg = this.mgDtoForUpdItems.get(0).isMgDelflg();
		this.regDate = this.mgDtoForUpdItems.get(0).getRegDate();

		this.schAndor = this.mgDtoForUpdItems.get(0).getMgTargetKeywordAndOr();
		this.schKyaKeyWord = this.mgDtoForUpdItems.get(0).getMgTargetKeyword();

		//画面表示項目の設定
		this.mgTargetKbnName = mgDtoForUpdItems.get(0).getMgTargetKbnName();

		/*2009/04/07 ikemoto 構成変更のため*/
		this.mgSubscribeFlg = this.mgDtoForUpdItems.get(0).isMgSubscribeFlg();

		//画面制御情報の設定
		this.mgTargetKbnKokyakuFlg = false;
		this.mgTargetKbnIndividualFlg = true;
		this.mgTargetKbnFormregistFlg = false;

	}

	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schMgName,pageNum00400,sortType00400,pageLimit00400")
	public Class doHmma00400() {

		//一覧画面に遷移
		return Hmma00400Page.class;
	}

	/**
	 * メルマガ更新トランザクション
	 * @return
	 * @throws SRuntimeException
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schMgName,pageNum00400,sortType00400,pageLimit00400")
	public Class doUpdate() {

		//登録
		this.hmma00403Logic.doUpdate(this);

		//メルマガ一覧画面に遷移
		return Hmma00400Page.class;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

		this.doHmma00405999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00405-999");
		this.doHmma00500999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00500-999");
		this.doHmma00507999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00507-999");
		this.doHmma00600999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00600-999");
		this.doHmma00700999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00700-999");
		this.doHmma00557999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00557-999");
	}

	/**
	 * 配信状態画像のダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public String getMgStatusImgSrc() throws IOException{

		String ret = this.hmma00403Logic.getMgStatusSrc(this.mgDtoForUpdItems.get(0).getMgNo(), this.hansokuUserDto);
		return ret;
	}

	/**
	 * アドレス区分プルダウンのダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getMgTargetTaddDisabled() {

		if(HmConst.MG_TARGETKBN_INDIVIDUAL.equals(this.mgTargetKbn) || HmConst.MG_TARGETKBN_FORMREGIST.equals(this.mgTargetKbn)){
			//メルマガ配信先区分が「個別指定配信」または「購読登録者に配信」の場合は無効
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 更新ボタンのダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getDoUpdateDisabled() {

		//配信メルマガの有無により編集可能かチェックする
		boolean ret = this.hmma00403Logic.isCanEditMg(this.getHansokuUserDto().getCompanyCd(), this.mgDtoForUpdItems.get(0).getMgNo());
		if(true == ret){
			return false;
		}else{
			return true;
		}
	}

	/**
	 * 個別指定配信顧客設定ウインドウの呼び出し
	 * @return
	 */
	public Class doIndividualWindow() {

		//this.windowCtrl = "INDIVIDUAL_WINDOW";

		return Hmma00451IfPage.class;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

}
