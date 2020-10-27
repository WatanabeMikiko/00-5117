/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma004;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dto.MailMagazineDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * メルマガ管理－購読登録完了クーポン登録　ページ
 *
 *
 * @author ikemoto
 *
 */
public class Hmma00473Page extends Hmma004Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/

    /**
     * クーポン適応
     */
	@SubapplicationScope
    public boolean mgCouponUse;

    /**
     * 既存顧客クーポン送信なし
     */
	@SubapplicationScope
    public boolean mgCostmCouponSend;

    /**
     * クーポン利用無期限
     */
	@SubapplicationScope
    public boolean mgCouponNoLimit;

    /**
     * クーポン利用期間（from)
     */
	@SubapplicationScope
    public Timestamp mgCouponLimitDateFrom;

    /**
     * クーポン利用期間（to)
     */
	@SubapplicationScope
    public Timestamp mgCouponLimitDateTo;

    /**
     * クーポンHTML
     */
	@SubapplicationScope
    public String mgCouponHtml;

	/**
	 * メルマガコード
	 */
	@SubapplicationScope
	public Integer mgNo;

	/**
	 * メルマガ名
	 */
	@SubapplicationScope
	public String mgName;

	/**
	 * アップロード画像URL
	 */
	@SubapplicationScope
	public String attachFileUrl;

	/**
	 * アップロード画像有無
	 */
	@SubapplicationScope
	public boolean attachFileFlg = false;

	/**
	 * HTML使用画像の一時フォルダ
	 */
	@SubapplicationScope
	public String mgTempDir;

	/**
	 * 登録フォーム存在フラグ
	 */
	@SubapplicationScope
	public boolean formNotExistFlg;

	/**
	 * 登録フォーム存在フラグ
	 */
	@PageScope
	public boolean regMesFlg;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 会社コード
	 */
	@PageScope
	public Integer companyCd;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * メルマガ情報
	 */
	@SubapplicationScope
	public List<MailMagazineDto> mgDtoItems;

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

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00470Logic hmma00470Logic;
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

		//既に取得した場合はなにもしない
		if (this.mgDtoItems == null || (this.mgDtoItems != null && !this.mgDtoItems.get(0).getMgNo().equals(this.mgNo)) ) {
			this.mgDtoItems = new ArrayList<MailMagazineDto>();
			this.mgDtoItems.add(this.hmma00470Logic.getFormInfo(this.getHansokuUserDto().getCompanyCd(), this.mgNo));

            //クーポン適応
            this.mgCouponUse = this.mgDtoItems.get(0).isMgCouponUse();
            //既存顧客クーポン送信なし
            this.mgCostmCouponSend = this.mgDtoItems.get(0).isMgCostmCouponSend();
            //クーポン利用無期限
            this.mgCouponNoLimit = this.mgDtoItems.get(0).isMgCouponNoLimit();
            //クーポン利用期間（from)
            this.mgCouponLimitDateFrom = this.mgDtoItems.get(0).getMgCouponLimitDateFrom();
            //クーポン利用期間（to)
            this.mgCouponLimitDateTo = this.mgDtoItems.get(0).getMgCouponLimitDateTo();
            //クーポンHTML
            this.mgCouponHtml = this.mgDtoItems.get(0).getMgCouponHtml();

    		//読者グループ名
    		mgName = this.mgDtoItems.get(0).getMgName();

		}
		/*
		//登録フォームが既に存在する
		if (GrStr.isBlank(this.mgDtoItems.get(0).getMgCouponHtml())) {
			this.regMesFlg = true;
		} else {
			this.regMesFlg = false;
		}
		*/
		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}


}
