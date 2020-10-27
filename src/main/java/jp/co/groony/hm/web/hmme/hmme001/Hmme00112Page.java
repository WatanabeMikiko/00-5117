package jp.co.groony.hm.web.hmme.hmme001;

import java.io.IOException;

import jp.co.groony.hm.web.hmme.HmmePage;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TextareaSeparatorCharacterConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * ECサイト － 特定商取引法に基づく表記
 *
 *  @author ikemoto
 *
 */
public class Hmme00112Page extends HmmePage {

	/**
	 * タイトル
	 */
	@PageScope
	public String titleValue;

	/**
	 * 販売事業者
	 */
	@PageScope
	@TextareaSeparatorCharacterConverter
	public String ecpBusinessPerson;
	/**
	 * 販売責任者
	 */
	@PageScope
	@TextareaSeparatorCharacterConverter
	public String ecpPersonInCharge;
	/**
	 * お問合せ先
	 */
	@PageScope
	@TextareaSeparatorCharacterConverter
	public String ecpContactInformation;
	/**
	 * お支払い方法
	 */
	@PageScope
	@TextareaSeparatorCharacterConverter
	public String ecpPaymentMethod;
	/**
	 * 料金説明
	 */
	@PageScope
	@TextareaSeparatorCharacterConverter
	public String ecpPrice;
	/**
	 * 返品・キャンセル
	 */
	@PageScope
	@TextareaSeparatorCharacterConverter
	public String ecpReturnedGoods;
	/**
	 * 引渡し時期
	 */
	@PageScope
	@TextareaSeparatorCharacterConverter
	public String ecpDeliveryTime;
	/**
	 * お支払時期
	 */
	@PageScope
	@TextareaSeparatorCharacterConverter
	public String ecpPaymentTime;
	/**
	 * 申込有効期限
	 */
	@PageScope
	@TextareaSeparatorCharacterConverter
	public String ecpValidityTime;

	/**
	 * 商取引法の登録有無
	 */
	@PageScope
	public boolean regTradeLawFlg;

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面入力パラメータ							*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmme00112Logic hmme00112Logic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return Class
	 * @throws IOException
	 */
	public Class<? extends HmmePage> initialize() throws IOException {

    	//会社コード、オフィスコードをセッションから取得
    	getCompanyParamFromSession();

		officeName = hmme00112Logic.getOfficeName(eOfficeCd);

    	//タイトル
    	titleValue = "特定商取引法に基づく表記│" + officeName;

    	//特定商取引法の取得
    	hmme00112Logic.setPageTradeLaw(this, eCompanyCd, eOfficeCd);

    	//商取引法の登録有無
    	regTradeLawFlg = false;
    	if (this.isRegEcpBusinessPerson() ||
        	this.isRegEcpPersonInCharge() ||
        	this.isRegEcpContactInformation() ||
        	this.isRegEcpPaymentMethod() ||
        	this.isRegEcpPrice() ||
        	this.isRegEcpReturnedGoods() ||
        	this.isRegEcpDeliveryTime() ||
        	this.isRegEcpPaymentTime() ||
        	this.isRegEcpValidityTime()) {

    		regTradeLawFlg = true;
    	}

		return null;
	}

	/**
	 * 描画前処理
	 * @return Class
	 * @throws IOException
	 */
	public Class<? extends HmmePage> prerender() throws IOException {

    	//カテゴリリスト
    	goodsGroupDtoItems = hmme00112Logic.getGoodsGroupDtoList(this);

    	//ログインユーザ名
    	if (ecKokyakuLoginDto.getKyaName() != null) {
        	loginUserName = ecKokyakuLoginDto.getKyaName();
    	} else {
        	loginUserName = ecKokyakuLoginDto.getKyaMailAddress();
    	}

		//レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * 販売事業者の有無
	 * @return
	 */
	public boolean isRegEcpBusinessPerson(){

		if (GrStr.isBlank(ecpBusinessPerson)) {
			return false;
		} else {
			return true;
		}
	}
	/**
	 * 販売責任者の有無
	 * @return
	 */
	public boolean isRegEcpPersonInCharge(){

		if (GrStr.isBlank(ecpPersonInCharge)) {
			return false;
		} else {
			return true;
		}
	}
	/**
	 * お問合せ先の有無
	 * @return
	 */
	public boolean isRegEcpContactInformation(){

		if (GrStr.isBlank(ecpContactInformation)) {
			return false;
		} else {
			return true;
		}
	}
	/**
	 * お支払い方法の有無
	 * @return
	 */
	public boolean isRegEcpPaymentMethod(){

		if (GrStr.isBlank(ecpPaymentMethod)) {
			return false;
		} else {
			return true;
		}
	}
	/**
	 * 料金説明の有無
	 * @return
	 */
	public boolean isRegEcpPrice(){

		if (GrStr.isBlank(ecpPrice)) {
			return false;
		} else {
			return true;
		}
	}
	/**
	 * 返品・キャンセルの有無
	 * @return
	 */
	public boolean isRegEcpReturnedGoods(){

		if (GrStr.isBlank(ecpReturnedGoods)) {
			return false;
		} else {
			return true;
		}
	}
	/**
	 * 引渡し時期の有無
	 * @return
	 */
	public boolean isRegEcpDeliveryTime(){

		if (GrStr.isBlank(ecpDeliveryTime)) {
			return false;
		} else {
			return true;
		}
	}
	/**
	 * お支払時期の有無
	 * @return
	 */
	public boolean isRegEcpPaymentTime(){

		if (GrStr.isBlank(ecpPaymentTime)) {
			return false;
		} else {
			return true;
		}
	}
	/**
	 * 申込有効期限の有無
	 * @return
	 */
	public boolean isRegEcpValidityTime(){

		if (GrStr.isBlank(ecpValidityTime)) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * HMML用のレイアウトHTML指定
	 * @return String
	 */
	public String getLayout(){

		super.getLayout();

		if (this.isLayoutTemplate1()) {

			return HMME_LAYOUT_1_HTML;

		} else if (this.isLayoutTemplate2()) {

			return HMME_LAYOUT_2_HTML;

		} else if (this.isLayoutTemplate3()) {

			return HMME_LAYOUT_3_HTML;

		} else {

			return null;
		}

	}
}

