/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma004;

import java.io.IOException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.MailMagazineDto;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.hm.web.hmma.hmma013.Hmma01300Page;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * リンク用HTML確認（一覧から遷移）
 * @author ikemoto
 *
 */
public class Hmma00474Page extends Hmma004Page {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
	/**
	 * メルマガコード
	 */
	@SubapplicationScope
	public Integer mgNo;


/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 登録フォームURL（埋め込み）
	 */
	@PageScope
	public String formMgUrl;
	/**
	 * QRコードURL（埋め込み）
	 */
	@PageScope
	public String formMgQrUrl;

	/**
	 * 登録フォームURL（PCリンク）
	 */
	@PageScope
	public String pcMgUrl;
	/**
	 * QRコードURL（PCリンク）
	 */
	@PageScope
	public String pcMgQrUrl;

	/**
	 * 登録フォームURL（モバイルリンク）
	 */
	@PageScope
	public String moMgUrl;
	/**
	 * QRコードURL（モバイルリンク）
	 */
	@PageScope
	public String moMgQrUrl;

	/**
	 * 登録フォームURL（空メールリンク）
	 */
	@PageScope
	public String emptMgUrl;
	/**
	 * 解約フォームURL（空メールリンク）
	 */
	@PageScope
	public String emptDelMgUrl;
	/**
	 * QRコードURL（空メール登録リンクAu/SoftBank）
	 */
	@PageScope
	public String emptMgQrUrlAuSoft;
	/**
	 * QRコードURL（空メール登録リンクDocomo）
	 */
	@PageScope
	public String emptMgQrUrlDocomo;
	/**
	 * リンクテキスト
	 */
	@PageScope
	public String linktextstr;
	/**
	 * 空メール登録リンクテキスト
	 */
	@PageScope
	public String empMailReglinktextstr;
	/**
	 * 空メール解除リンクテキスト
	 */
	@PageScope
	public String empMailQuitlinktextstr;
	/**
	 * 読者グループ名
	 */
	@PageScope
	public String mgName;
	/**
	 * クーポンリンク表示フラグ
	 */
	@PageScope
	public boolean couponDspFlg;
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * サブメニューのメルマガ管理リンクの権限フラグ
	 */
	@PageScope
	public boolean doHmma00400999AuthFlg;
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma004_hmma00460";

	/**
	 * 画面ロジック
	 */
	public transient Hmma00460Logic hmma00460Logic;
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

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//QRコードの作成
		HmProp hmProp = new HmProp();
		String hmmaSvurl = hmProp.rPropStr(HmConst.HM_LOGIN_ROOT_PROPKEY);

        // 埋め込み
       	this.formMgUrl = hmmaSvurl + "melmaga/reader_frame/pc/?companyCd=" + this.hansokuUserDto.getCompanyCd() + "&mgNo=" + this.mgNo;

    	//PCテキストリンク
       	this.pcMgUrl = hmmaSvurl + "melmaga/reader_link/pc/?companyCd=" + this.hansokuUserDto.getCompanyCd() + "&mgNo=" + this.mgNo + "&newwindow=true";

    	//モバイルテキストリンク
       	this.moMgUrl = hmmaSvurl + "melmaga/reader_link/mobile/?companyCd=" + this.hansokuUserDto.getCompanyCd() + "&mgNo=" + this.mgNo + "&newwindow=true";

    	//空メールテキストリンク
       	this.emptMgUrl = "mailto:" + this.hmCommonLogic.getStrParam(null, null, HmConst.HMMA006_EMP_REG_MAIL_RECIVER_ADDRESS) + "?subject=" + this.getHansokuUserDto().getCompanyCd() + "-" + this.mgNo;

    	//空メール解約テキストリンク
       	this.emptDelMgUrl = "mailto:" + this.hmCommonLogic.getStrParam(null, null, HmConst.HMMA006_EMP_QUIT_MAIL_RECIVER_ADDRESS) + "?subject=" + this.getHansokuUserDto().getCompanyCd() + "-" + this.mgNo;

		this.pcMgQrUrl = hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);
		this.pcMgQrUrl = this.pcMgQrUrl + HmConst.COMPANY_FOLDER_NAME + "/"
				+ this.getHansokuUserDto().getCompanyCd() + "/" + HmConst.MG_FOLDER_NAME + "/" + this.mgNo + "/" + "pc_" + HmConst.MG_QR_FILE_NAME;

		this.moMgQrUrl = hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);
		this.moMgQrUrl = this.moMgQrUrl + HmConst.COMPANY_FOLDER_NAME + "/"
				+ this.getHansokuUserDto().getCompanyCd() + "/" + HmConst.MG_FOLDER_NAME + "/" + this.mgNo + "/" + "mo_" + HmConst.MG_QR_FILE_NAME;

		this.emptMgQrUrlAuSoft = hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);
		this.emptMgQrUrlAuSoft = this.emptMgQrUrlAuSoft + HmConst.COMPANY_FOLDER_NAME + "/"
				+ this.getHansokuUserDto().getCompanyCd() + "/" + HmConst.MG_FOLDER_NAME + "/" + this.mgNo + "/" + "emptausoft_" + HmConst.MG_QR_FILE_NAME;

		this.emptMgQrUrlDocomo = hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);
		this.emptMgQrUrlDocomo = this.emptMgQrUrlDocomo + HmConst.COMPANY_FOLDER_NAME + "/"
				+ this.getHansokuUserDto().getCompanyCd() + "/" + HmConst.MG_FOLDER_NAME + "/" + this.mgNo + "/" + "emptdocomo_" + HmConst.MG_QR_FILE_NAME;

   		MailMagazineDto mgDto = this.hmma00460Logic.getFormInfo(this.getHansokuUserDto().getCompanyCd(), this.mgNo);
   		//テキストリンク
    	this.linktextstr = mgDto.getMgLinkText();
    	this.empMailReglinktextstr = mgDto.getMgEmpRegLinkText();
    	this.empMailQuitlinktextstr = mgDto.getMgEmpQuiLinkText();

    	//読者グループ名
    	this.mgName = mgDto.getMgName();

    	//クーポン登録確認画面からの遷移時のみクーポン表示リンクを表示
    	if (this.previousViewId.indexOf("hmma00471") != -1) {
    		this.couponDspFlg = true;
    	}

		//QRコードが無ければ生成
		if (!this.existQrCode(this.getHansokuUserDto().getCompanyCd(), this.mgNo)) {
			this.createQrCode(this.getHansokuUserDto().getCompanyCd(), this.mgNo);
		}

		return null;
	}

	/**
	 * @return
	 * @throws IOException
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

		return null;
	}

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

/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/
	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schEnqName,schEnqOpenDtFrom,schEnqOpenDtTo,schEnqCloseDtFrom,schEnqCloseDtTo,pageNum01300,sortType01300,pageLimit01300")
	public Class doHmma01300() {

		//一覧画面に遷移
		return Hmma01300Page.class;
	}

	/**
	 * 公開期間入力画面遷移
	 * @return
	 */
	public Class doHmma013110() {

		//return Hmma013110Page.class;
		return null;
	}


/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

	/**
	 * QRコードURL（PCリンク）
	 * @return
	 */
	public String getpcMgQrUrlSrc(){

		return this.pcMgQrUrl;
	}

	/**
	 * QRコードURL（モバイルリンク）
	 * @return
	 */
	public String getmoMgQrUrlSrc(){

		return this.moMgQrUrl;
	}

	/**
	 * QRコードURL（空メール登録AU/SoftBank）
	 * @return
	 */
	public String getemptMgQrUrlAuSoftSrc(){

		return this.emptMgQrUrlAuSoft;
	}

	/**
	 * QRコードURL（空メール登録AU/Docomo）
	 * @return
	 */
	public String getemptMgQrUrlDocomoSrc(){

		return this.emptMgQrUrlDocomo;
	}

	/**
	 * PC登録フォームリンク
	 * @return
	 */
	public String getpcMgFormHref() throws IOException {

		return this.hmProp.rPropStr("hmma.webapp.view.url") + "hmma/hmma006/hmma00601.html?companyCd=" + this.getHansokuUserDto().getCompanyCd() + "&mgNo=" + this.mgNo;
	}

	/**
	 * 携帯登録フォームリンク
	 * @return
	 */
	public String getmbMgFormHref() throws IOException {

		return this.hmProp.rPropStr("hmmb.webapp.view.url") + "hmmb/hmmb006/hmmb00603.html?companyCd=" + this.getHansokuUserDto().getCompanyCd() + "&mgNo=" + this.mgNo;
	}

	/**
	 * サンキュークーポンリンク
	 * @return
	 */
	public String getmgCouponHref() throws IOException {

		return this.hmProp.rPropStr("hmma.webapp.view.url") + "hmma/hmma004/hmma00473.html?companyCd=" + this.getHansokuUserDto().getCompanyCd() + "&mgNo=" + this.mgNo;
	}


/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}


}
