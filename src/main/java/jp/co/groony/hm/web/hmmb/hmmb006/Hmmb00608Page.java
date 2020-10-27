/**
 *
 */
package jp.co.groony.hm.web.hmmb.hmmb006;

import java.sql.Timestamp;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.MailMagazineDto;
import jp.co.groony.hm.logic.MailMagazineLogic;
import jp.co.groony.hm.web.hmmb.HmmbPage;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * クーポン表示　ページ
 *
 *
 * @author ikemoto
 *
 */
public class Hmmb00608Page extends HmmbPage {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/


/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
    /**
     * 会社コード
     */
	@PageScope
    public Integer companyCd;

    /**
     * クーポンシリアルNo
     */
	@PageScope
    public String mgrbCouponSerialNo;


/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

    /**
     * クーポン利用無期限
     */
	@PageScope
    public boolean mgCouponNoLimit;

    /**
     * クーポン利用期間（from)
     */
	@PageScope
	@TimestampConverter(pattern="yyyy年MM月dd日")
    public Timestamp mgCouponLimitDateFrom;

    /**
     * クーポン利用期間（to)
     */
	@PageScope
	@TimestampConverter(pattern="yyyy年MM月dd日")
    public Timestamp mgCouponLimitDateTo;

    /**
     * クーポンHTML
     */
	@PageScope
    public String mgCouponHtml;

    /**
     * エラー表示フラグ
     */
	@PageScope
    public boolean couponErr;

    /**
     * クーポン表示フラグ
     */
	@PageScope
    public boolean couponOk;

    /**
     * シリアルNoの存在エラー表示フラグ
     */
	@PageScope
    public boolean serialNoExist;

    /**
     * クーポンの有効有無エラー表示フラグ
     */
	@PageScope
    public boolean effectiveCoupon;


/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmmb00608Logic hmmb00608Logic;
	/**
	 * メルマガ共通ロジック
	 */
	public transient MailMagazineLogic mailMagazineLogic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {

		//既に取得した場合はなにもしない
		if (GrStr.isBlank(this.mgCouponHtml)) {

			//メルマガNo
			Integer mgNo = 0;
			//顧客No
			Integer kokyakuNo = 0;

			try {
				//メルマガNo
				mgNo = new Integer(this.mgrbCouponSerialNo.substring(0, this.mgrbCouponSerialNo.indexOf("-")));
				//顧客No
				kokyakuNo = new Integer(this.mgrbCouponSerialNo.substring(
						this.mgrbCouponSerialNo.indexOf("-")+1, this.mgrbCouponSerialNo.lastIndexOf("-")));
			} catch (Exception e) {
				this.couponErr = true;
				this.serialNoExist = false;
				this.effectiveCoupon = false;
				this.couponOk = false;
				return null;
			}

			if (mgNo == null || kokyakuNo == null) {
				this.couponErr = true;
				this.serialNoExist = false;
				this.effectiveCoupon = false;
				this.couponOk = false;
				return null;
			}


			MailMagazineDto mgDto = this.hmmb00608Logic.getFormInfo(this.companyCd, mgNo);
			if (mgDto == null) {
				this.couponErr = true;
				this.serialNoExist = false;
				this.effectiveCoupon = false;
				this.couponOk = false;
				return null;
			}
            //クーポン利用無期限
            this.mgCouponNoLimit = mgDto.isMgCouponNoLimit();
            //クーポン利用期間（from)
            this.mgCouponLimitDateFrom = mgDto.getMgCouponLimitDateFrom();
            //クーポン利用期間（to)
            this.mgCouponLimitDateTo = mgDto.getMgCouponLimitDateTo();
            //クーポンHTML
            this.mgCouponHtml = mgDto.getMgCouponHtml();

            //シリアルNoの存在チェック
            this.serialNoExist = this.hmmb00608Logic.couponSerialCheck(this.companyCd, mgNo, kokyakuNo, this.mgrbCouponSerialNo);
            if (!this.serialNoExist) {
				this.couponErr = false;
				this.serialNoExist = true;
				this.effectiveCoupon = false;
				this.couponOk = false;
				return null;
            }
            //有効期限のチェック
            if (!mgDto.isMgCouponNoLimit()) {
                this.effectiveCoupon = GrDate.checkLimit(this.mgCouponLimitDateFrom, this.mgCouponLimitDateTo);
                if (!this.effectiveCoupon) {
    				this.couponErr = false;
    				this.serialNoExist = false;
    				this.effectiveCoupon = true;
    				this.couponOk = false;
    				return null;
                }
            }
            //シリアルNoの削除
            this.hmmb00608Logic.crearCouponSerialNo(this.companyCd, mgNo, kokyakuNo);
			this.couponErr = false;
			this.serialNoExist = false;
			this.effectiveCoupon = false;
			this.couponOk = true;

			//HTMLメールの場合に画像URLを絶対パスに変更
			String dataUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);
			this.mgCouponHtml = this.mgCouponHtml.replace("../../../../hm_data/", dataUrl);
			//font sizeタグがstyleで出力される
			//携帯でstyleが使えないのでstyleをfontタグに置換
    		this.mgCouponHtml = this.mgCouponHtml.replace("<span style=\"font-size: ", "<font size=\"");
    		this.mgCouponHtml = this.mgCouponHtml.replace("</span>", "</font>");

		}

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {

		return null;
	}


}
