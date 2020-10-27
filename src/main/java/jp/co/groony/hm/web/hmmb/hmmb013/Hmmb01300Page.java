/**
 *
 */
package jp.co.groony.hm.web.hmmb.hmmb013;

import java.sql.Timestamp;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.EnqueteDto;
import jp.co.groony.hm.logic.EnqueteLogic;
import jp.co.groony.hm.web.hmmb.HmmbPage;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * 回答クーポン表示　ページ
 *
 *
 * @author matuda
 *
 */
public class Hmmb01300Page extends HmmbPage {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/


/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
    /**
     * クーポンシリアルNo
     */
	@PageScope
    public String enqCouponSerialNo;

    /**
     * 会社コード
     */
	@PageScope
    public Integer companyCd;


/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

    /**
     * クーポン利用無期限
     */
	@PageScope
    public boolean enqCouponNoLimit;

    /**
     * クーポン利用期間（from)
     */
	@PageScope
	@TimestampConverter(pattern="yyyy年MM月dd日")
    public Timestamp enqCouponLimitDateFrom;

    /**
     * クーポン利用期間（to)
     */
	@PageScope
	@TimestampConverter(pattern="yyyy年MM月dd日")
    public Timestamp enqCouponLimitDateTo;

    /**
     * クーポンHTML
     */
	@PageScope
    public String enqCouponHtml;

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
	public transient Hmmb01300Logic hmmb01300Logic;
	/**
	 * アンケート共通ロジック
	 */
	public transient EnqueteLogic enqueteLogic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {

		//既に取得した場合はなにもしない
		if (GrStr.isBlank(this.enqCouponHtml)) {


			//回答番号No
			Integer replyNo = 0;
			//アンケートNo
			Integer enqNo = 0;

			try {
				//回答番号No
				replyNo = new Integer(this.enqCouponSerialNo.substring(0, this.enqCouponSerialNo.indexOf("-")));
				//アンケートNo
				enqNo = new Integer(this.enqCouponSerialNo.substring(
						this.enqCouponSerialNo.indexOf("-")+1, this.enqCouponSerialNo.lastIndexOf("-")));
			} catch (Exception e) {
				this.couponErr = true;
				this.serialNoExist = false;
				this.effectiveCoupon = false;
				this.couponOk = false;
				return null;
			}

			if (enqNo == null || replyNo == null) {
				this.couponErr = true;
				this.serialNoExist = false;
				this.effectiveCoupon = false;
				this.couponOk = false;
				return null;
			}

			EnqueteDto enqDto = this.enqueteLogic.selEnqueteById(this.companyCd, enqNo);
			if (enqDto == null) {
				this.couponErr = true;
				this.serialNoExist = false;
				this.effectiveCoupon = false;
				this.couponOk = false;
				return null;
			}
            //クーポン利用無期限
            this.enqCouponNoLimit = enqDto.isEnqCouponNoLimit();
            //クーポン利用期間（from)
            this.enqCouponLimitDateFrom = enqDto.getEnqCouponLimitDateFrom();
            //クーポン利用期間（to)
            this.enqCouponLimitDateTo = enqDto.getEnqCouponLimitDateTo();
            //クーポンHTML
            this.enqCouponHtml = enqDto.getEnqCouponHtml();

            //シリアルNoの存在チェック
            this.serialNoExist = this.hmmb01300Logic.couponSerialCheck( this.companyCd, enqNo, this.enqCouponSerialNo);
            if (!this.serialNoExist) {
				this.couponErr = false;
				this.serialNoExist = true;
				this.effectiveCoupon = false;
				this.couponOk = false;
				return null;
            }
            //有効期限のチェック
            if (!enqDto.isEnqCouponNoLimit()) {
                this.effectiveCoupon = GrDate.checkLimit(this.enqCouponLimitDateFrom, this.enqCouponLimitDateTo);
                if (!this.effectiveCoupon) {
    				this.couponErr = false;
    				this.serialNoExist = false;
    				this.effectiveCoupon = true;
    				this.couponOk = false;
    				return null;
                }
            }
            //シリアルNoの削除
            this.hmmb01300Logic.crearCouponSerialNo( this.companyCd, replyNo );
			this.couponErr = false;
			this.serialNoExist = false;
			this.effectiveCoupon = false;
			this.couponOk = true;

			//HTMLメールの場合に画像URLを絶対パスに変更
			String dataUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);
			this.enqCouponHtml = this.enqCouponHtml.replace("../../../../hm_data/", dataUrl);
			//font sizeタグがstyleで出力される
			//携帯でstyleが使えないのでstyleをfontタグに置換
    		this.enqCouponHtml = this.enqCouponHtml.replace("<span style=\"font-size: ", "<font size=\"");
    		this.enqCouponHtml = this.enqCouponHtml.replace("</span>", "</font>");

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
