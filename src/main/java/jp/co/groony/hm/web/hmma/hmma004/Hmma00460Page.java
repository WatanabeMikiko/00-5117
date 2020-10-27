/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma004;


import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.MailMagazineDto;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 購読フォーム管理－購読フォーム作成　ページ
 * @author T.Anzawa
 *
 */
public class Hmma00460Page extends Hmma004Page{

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 設置タイプ
	 */
	@PageScope
	@Required(target="doUpdate")
	public String linktype;
	/**
	 * メールアドレス表示有無
	 */
	@PageScope
	@Required(target="doUpdate")
	public boolean maddflg;
	/**
	 * 名前表示有無
	 */
	@PageScope
	@Required(target="doUpdate")
	public boolean nameflg;
	/**
	 * 電話表示有無
	 */
	@PageScope
	@Required(target="doUpdate")
	public boolean telflg;
	/**
	 * 携帯電話表示有無
	 */
	@PageScope
	@Required(target="doUpdate")
	public boolean mphoneflg;
	/**
	 * 生年月日表示有無
	 */
	@PageScope
	@Required(target="doUpdate")
	public boolean birthflg;
	/**
	 * 性別表示有無
	 */
	@PageScope
	@Required(target="doUpdate")
	public boolean sexflg;
	/**
	 * 郵便番号表示有無
	 */
	@PageScope
	@Required(target="doUpdate")
	public boolean postflg;
	/**
	 * 都道府県表示有無
	 */
	@PageScope
	@Required(target="doUpdate")
	public boolean addcdflg;
	/**
	 * 住所１表示有無
	 */
	@PageScope
	@Required(target="doUpdate")
	public boolean add1flg;
	/**
	 * 住所２表示有無
	 */
	@PageScope
	@Required(target="doUpdate")
	public boolean add2flg;
	/**
	 * 住所３表示有無
	 */
	@PageScope
	@Required(target="doUpdate")
	public boolean add3flg;
	/**
	 * 職業表示有無
	 */
	@PageScope
	@Required(target="doUpdate")
	public boolean jobflg;
	/**
	 * 備考表示有無
	 */
	@PageScope
	@Required(target="doUpdate")
	public boolean bikoflg;
	/**
	 * リンクテキスト
	 */
	@PageScope
	@Length(maximum=500, target="doUpdate")
	public String linktextstr;
	/**
	 * 空メール登録リンクテキスト
	 */
	@PageScope
	@Length(maximum=500, target="doUpdate")
	public String empMailReglinktextstr;
	/**
	 * 空メール解除リンクテキスト
	 */
	@PageScope
	@Length(maximum=500, target="doUpdate")
	public String empMailQuitlinktextstr;
	/**
	 * 背景色
	 */
	@PageScope
	@Required(target="doUpdate")
	@Length(maximum=10, target="doUpdate")
	public String bgcolfield;
	/**
	 * フォント色
	 */
	@PageScope
	@Required(target="doUpdate")
	@Length(maximum=10, target="doUpdate")
	public String fontcolfield;
	/**
	 * ボーダー色
	 */
	@PageScope
	@Required(target="doUpdate")
	@Length(maximum=10, target="doUpdate")
	public String bdcolfield;

	/**
	 * 埋め込み用お知らせテキスト
	 */
	@PageScope
	@Length(maximum=500, target="doUpdate")
	public String announceTextFrame;

	/**
	 * PCリンク用お知らせテキスト
	 */
	@PageScope
	@Length(maximum=500, target="doUpdate")
	public String announceTextPcLink;

	/**
	 * 埋め込み用お知らせテキスト
	 */
	@PageScope
	@Length(maximum=500, target="doUpdate")
	public String announceTextMoLink;

	/**
	 * 埋め込み用お知らせテキスト
	 */
	@PageScope
	@Length(maximum=500, target="doUpdate")
	public String announceTextEmpt;

	/**
	 * 備考項目名
	 */
	@PageScope
	@Length(maximum=100, target="doUpdate")
	public String bikouItemName;

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
	/**
	 * チェック用メルマガ番号（Ajaxパラメータ）
	 */
//	@PageScope
//	public Integer chkMgNo;

	/**
	 * メルマガコード
	 */
	@SubapplicationScope
	public Integer mgNo;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * メルマガリスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> mgNoPd00460Items;

	/**
	 * 空メールでのメルマガ購読登録受付アドレス
	 */
	@PageScope
	public String registMailAdd;

	/**
	 * 空メールでのメルマガ購読解除受付アドレス
	 */
	@PageScope
	public String quitMailAdd;

	/**
	 * 会社コード
	 */
	@PageScope
	public Integer companyCd;

	/**
	 * 登録、更新ボタンのラベル
	 */
	@PageScope
	public String buttonLabel;

	/**
	 * 読者グループ名
	 */
	@PageScope
	public String mgName;


/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * メルマガ番号
	 */
	@PageScope
	@Required
	public Integer mgNoPd00460;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * HMMAサーバURL　※HTMLコード生成用
	 */
	@PageScope
	public String hmmaSvurl;
	/**
	 * HMMBサーバURL　※HTMLコード生成用
	 */
	@PageScope
	public String hmmbSvurl;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * メルマガ存在フラグ
	 */
	@PageScope
	public boolean mgExistFlg;
	/**
	 * サブメニューのメルマガ管理リンクの権限フラグ
	 */
	@PageScope
	public boolean doHmma00400999AuthFlg;
	/**
	 * エラーフラグ
	 */
	@PageScope
	public boolean errFlg;

	/**
	 * 登録フォーム存在フラグ
	 */
	@SubapplicationScope
	public boolean formNotExistFlg;

	/**
	 * メルマガ内容
	 */
	@PageScope
	public MailMagazineDto mgDto;

	/**
	 * 登録フォーム存在フラグ
	 */
	@PageScope
	public boolean regMesFlg;

//	/**
//	 * その他条件の表示
//	 */
//	@PageScope
//	public boolean helpMessageOpen;

	/**
	 * 一覧からの遷移ならばtrue
	 *
	 */
	@PageScope
	public boolean fromListFlg;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00460Logic hmma00460Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma004_hmma00460";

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

		this.errFlg = false;
		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		if (this.mgNo != null) {
			this.mgNoPd00460 = this.mgNo;
		}

		//最初の一回のみ
		if (GrStr.isBlank(this.linktype)) {
    		//HMMAサーバURLの設定
    		this.hmmaSvurl = this.hmCommonLogic.getViewUrl(HmConst.ABSOLUTE_PATH);
    		//HMMBサーバURLの設定
    		this.hmmbSvurl = this.hmProp.rPropStr("hmmb.webapp.view.url");

    		this.mgDto = this.hmma00460Logic.getFormInfo(this.getHansokuUserDto().getCompanyCd(), this.mgNo);

        	//設置タイプ
    		if (GrStr.isBlank(mgDto.getMgHtmltype())) {
    			this.linktype = "1";
    		} else {
    			this.linktype = mgDto.getMgHtmltype();
    		}
        	//メールアドレス表示有無
        	this.maddflg = mgDto.isMgIMailaddress();
        	//名前表示有無
        	this.nameflg = mgDto.isMgIName();
        	//電話表示有無
        	this.telflg = mgDto.isMgITel();
        	//携帯電話表示有無
        	this.mphoneflg = mgDto.isMgICell_tel();
        	//生年月日表示有無
        	this.birthflg = mgDto.isMgIBirthday();
        	//性別表示有無
        	this.sexflg = mgDto.isMgISex();
        	//郵便番号表示有無
        	this.postflg = mgDto.isMgIPostNo();
        	//都道府県表示有無
        	this.addcdflg = mgDto.isMgIAddCd();
        	//住所１表示有無
        	this.add1flg = mgDto.isMgIAdd1();
        	//住所２表示有無
        	this.add2flg = mgDto.isMgIAdd2();
        	//住所３表示有無
        	this.add3flg = mgDto.isMgIAdd3();
        	//職業表示有無
        	this.jobflg = mgDto.isMgIJob();
        	//備考表示有無
        	this.bikoflg = mgDto.isMgINote();
        	//リンクテキスト
        	this.linktextstr = mgDto.getMgLinkText();
        	//空メール登録リンクテキスト
        	this.empMailReglinktextstr = mgDto.getMgEmpRegLinkText();
        	//空メール解除リンクテキスト
        	this.empMailQuitlinktextstr = mgDto.getMgEmpQuiLinkText();
        	//背景色
    		if (GrStr.isBlank(mgDto.getMgBackGroundColor())) {
    			this.bgcolfield = "FFFFFF";
    		} else {
    			this.bgcolfield = mgDto.getMgBackGroundColor();
    		}
        	//フォント色
    		if (GrStr.isBlank(mgDto.getMgCharColor())) {
    			this.fontcolfield = "000000";
    		} else {
    			this.fontcolfield = mgDto.getMgCharColor();
    		}
        	//ボーダー色
    		if (GrStr.isBlank(mgDto.getMgBoderColor())) {
    			this.bdcolfield = "000000";
    		} else {
    			this.bdcolfield = mgDto.getMgBoderColor();
    		}

        	//埋め込み用お知らせテキスト
        	if (GrStr.isBlank(mgDto.getAnnounceTextFrame())) {
        		this.announceTextFrame = this.hmCommonLogic.getStrParam(null, null, HmConst.PARAM_MG_ANNOUNCE_DEFULT_TEXT);
        	} else {
        		this.announceTextFrame = mgDto.getAnnounceTextFrame();
        	}
        	this.announceTextFrame = GrStr.brtagToNewline(this.announceTextFrame);
        	//PCリンク用お知らせテキスト
        	if (GrStr.isBlank(mgDto.getAnnounceTextPcLink())) {
        		this.announceTextPcLink = this.hmCommonLogic.getStrParam(null, null, HmConst.PARAM_MG_ANNOUNCE_DEFULT_TEXT);
        	} else {
        		this.announceTextPcLink = mgDto.getAnnounceTextPcLink();
        	}
        	this.announceTextPcLink = GrStr.brtagToNewline(this.announceTextPcLink);
        	//埋め込み用お知らせテキスト
        	if (GrStr.isBlank(mgDto.getAnnounceTextMoLink())) {
        		this.announceTextMoLink = this.hmCommonLogic.getStrParam(null, null, HmConst.PARAM_MG_ANNOUNCE_DEFULT_TEXT);
        	} else {
        		this.announceTextMoLink = mgDto.getAnnounceTextMoLink();
        	}
        	this.announceTextMoLink = GrStr.brtagToNewline(this.announceTextMoLink);
        	//埋め込み用お知らせテキスト
        	if (GrStr.isBlank(mgDto.getAnnounceTextEmpt())) {
        		this.announceTextEmpt = this.hmCommonLogic.getStrParam(null, null, HmConst.PARAM_MG_ANNOUNCE_DEFULT_TEXT);
        	} else {
        		this.announceTextEmpt = mgDto.getAnnounceTextEmpt();
        	}
        	this.announceTextEmpt = GrStr.brtagToNewline(this.announceTextEmpt);
        	//備考項目名
        	if (GrStr.isBlank(mgDto.getBikouItemName())) {
        		this.bikouItemName = this.hmCommonLogic.getStrParam(null, null, HmConst.PARAM_MG_BIKOU_ITEM_NAME);
        	} else {
        		this.bikouItemName = mgDto.getBikouItemName();
        	}

        	//空メールでのメルマガ購読登録受付アドレス
        	this.registMailAdd = hmmaCommonLogic.hmCommonLogic.getStrParam(null, null, HmConst.HMMA00460_EMPTY_REGIST_MAIL_ADDRESS);

        	//空メールでのメルマガ購読解除受付アドレス
        	this.quitMailAdd = hmmaCommonLogic.hmCommonLogic.getStrParam(null, null, HmConst.HMMA00460_EMPTYQUIT_MAIL_ADDRESS);

        	//会社コード
        	this.companyCd = this.hansokuUserDto.getCompanyCd();

    		//登録フォームが既に存在する
    		if (GrStr.isBlank(this.mgDto.getMgHtmltype())) {
    			this.regMesFlg = true;
    			this.buttonLabel = "登録する";
    		} else {
    			this.regMesFlg = false;
    			this.buttonLabel = "更新する";
    		}

    		//読者グループ名
    		mgName = mgDto.getMgName();

		}

		//2010/07/26 ikemoto 一覧のフォーム作成からの遷移時
		if (this.previousViewId.indexOf("hmma00410") < 0) {
			this.fromListFlg = true;
		} else {
			fromListFlg = false;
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

		//メルマガリスト（プルダウン）の設定
		this.mgNoPd00460Items = this.mailMagazineLogic.getMgFormList3(this.hansokuUserDto.getCompanyCd());
		if(null == this.mgNoPd00460Items || 0 == this.mgNoPd00460Items.size()){
			this.mgExistFlg = false;
		}else{
			this.mgExistFlg = true;
		}

    	//今月送信可能メルマガ件数
    	this.getMailSendAbleCnt();

		return null;
	}

	/**
	 * メルマガ一覧画面遷移処理（サブメニュー）
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schMgName,pageNum00400,sortType00400,pageLimit00400")
	public Class doHmma00400() {

		this.errFlg = false;
		return Hmma00400Page.class;
	}

	/**
	 * メルマガ情報の配信先区分が「顧客登録者に配信する」かどうか
	 * @return
	 */
/*
	public boolean ajaxIsTargetKbnKokyaku(){

		if(null == this.chkMgNo) throw new SRuntimeException("Eapp0001");

		//存在チェック
		MailMagazineDto mgDto = this.mailMagazineLogic.selMailMagazineById(this.chkMgNo);
		if(HmConst.MG_TARGETKBN_KOKYAKU.equals(mgDto.getMgTargetKbn())){
			return true;
		}else{
			return false;
		}
	}
*/
	/**
	 * 権限設定
	 */
	private void setAuthority(){

		this.doHmma00400999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00400-999");
		this.doHmma00405999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00405-999");
		this.doHmma00500999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00500-999");
		this.doHmma00507999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00507-999");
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
	 * 購読フォーム更新トランザクション
	 * @return
	 * @throws SRuntimeException
	 */
	public Class doUpdate() throws IOException {

		this.errFlg = false;

		//QRコードの作成
		this.createQrCode(this.getHansokuUserDto().getCompanyCd(), this.mgNoPd00460 );

   		this.mgDto = this.hmma00460Logic.getFormInfo(this.getHansokuUserDto().getCompanyCd(), this.mgNoPd00460);
		//登録
		this.hmma00460Logic.doUpdate(this);

		//登録ウイザードならばクーポン作成画面へ
		if (!this.fromListFlg && GrStr.isBlank(this.mgDto.getMgHtmltype())) {
    		return Hmma00411Page.class;
		} else {
			//html表示画面へ
    		return Hmma00472Page.class;
		}
	}

//	/**
//	 *  その他検索条件の表示
//	 * @return　cssのクラス名
//	 */
//	public String gethelpMessageStyle() {
//		if (this.helpMessageOpen) {
//			return "";
//		} else {
//			return "display:none;";
//		}
//	}

}
