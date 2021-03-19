/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * 予約取消し画面
 */
package jp.co.groony.hm.web.hmml.hmml005;

import java.io.File;
import java.io.IOException;

import javax.annotation.Resource;
import javax.faces.internal.FacesMessageUtil;
import javax.transaction.UserTransaction;

import org.apache.log4j.Logger;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.RedirectScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.hm.web.hmml.hmml010.Hmml01004Page;

/**
 *  PC用会員ページ － 予約取消し画面
 *
 * @author abe
 *
 */
public class Hmml00501Page extends Hmml005Page {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmml00501Logic hmml00501Logic;

	/**
	 * 予約コード
	 */
	@PageScope
	public Long rsvCode;

	/**
	 * 端末ID
	 */
	@PageScope
	public String termId;

	/**
	 * 予約 オフィスコード
	 */
	@PageScope
	public Integer rsvOfficeCd;

	/**
	 * サービス料金合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public int serviceTotalPrice;

	/*
	 * 店舗名
	 */
	@PageScope
	public String rsvOfName;

	/**
	 * 予約 月
	 */
	@PageScope
	public String rsvMm;

	/**
	 * 予約 日
	 */
	@PageScope
	public String rsvDd;

	/**
	 * 予約 曜日
	 */
	@PageScope
	public String rsvWeekDay;

	/**
	 * 予約 開始時刻
	 */
	@PageScope
	public String rsvStart;

	/**
	 * 予約 終了時刻
	 */
	@PageScope
	public String rsvEnd;

	/**
	 * 担当者名
	 */
	@PageScope
	public String rsvStaffName;

	/**
	 * 担当者画像パス
	 */
	@PageScope
	public String rsvStaffImagePath;

	/**
	 * 担当者データディレクトリ名
	 */
	@PageScope
	public String rsvStaffDataDir;

	/**
	 * サービス名称
	 */
	@PageScope
	public String rsvServiceName;

	/**
	 * 担当スタッフ指定なし
	 */
	@PageScope
	public boolean displayStaffPicNo;

	/**
	 * 担当スタッフ画像なし
	 */
	@PageScope
	public boolean displayStaffPicUnknown;

	/**
	 * 予約表示用クラス
	 */
	@PageScope
	public ReservationDataDto rsvDataDto;

	/**
	 * ユーザートランザクション
	 */
	@Resource
	public UserTransaction userTransaction;

	/**
	 * logger
	 */
	public static Logger clog = Logger.getLogger(Hmml00501Page.class);

	/**
	 * 金額会計時に入力商品有り
	 */
	@PageScope
	public boolean priceInputFlg;

	/**
	 * 予約登録後、メール送信中の例外発生通知フラグ
	 */
	@RedirectScope
	public boolean mailSendFailFlg;

	/**
	 * LiveMembers商品価格消費税区分
	 */
	@PageScope
	public String lmGoodsDispTaxKbn;

	/**
	 * サービス料金合計（総額表示）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public int serviceTotalPriceIncludeTax;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期化メソッド
	 * @return Class
	 */
	public Class<? extends HmmlPage> initialize() {

    	//OMG
    	this.customizeOMGFlg = this.isCustomizeOMG();
    	//ホットヨガ
    	this.customizeHotyogaFlg = this.isCustomizeHotyoga();

    	//LiveMembers 予約確認画面 要望欄非表示
    	this.rsvBikouDisabledFlg = this.isRsvBikouDisabled();

		//施術目安時間、料金の表示設定
		ReservationTextManagementDto reservationTextManagementDto = this.hmml00501Logic.getReservationTextManagementDto(this.sCompanyCd, this.sOfficeCd);
		if (reservationTextManagementDto != null) {
			this.displayServiceTimeFlg = reservationTextManagementDto.isDisplayServiceTimeFlg();
			this.displayServicePriceFlg = reservationTextManagementDto.isDisplayServicePriceFlg();
		} else {
			this.displayServiceTimeFlg = false;
			this.displayServicePriceFlg = false;
		}

		// スタイル指定
		this.hmmlDataDto.setStyleColor("reservation");
		this.hmmlDataDto.setStyleName("white");

		this.hmmlDataDto.setDisplayReservation(false);	// レイアウト予約 非表示

		this.rsvDataDto = this.reservationDataItems.get(this.reservationDataIndex);

		// 予約コード
		this.rsvCode = rsvDataDto.getRsvCode();
		// 端末ID
		this.termId = rsvDataDto.getTermId();
		// 予約 オフィスコード
		this.rsvOfficeCd = rsvDataDto.getOfficeCd();
		// 店舗名
		this.rsvOfName = rsvDataDto.getOfName();
		// 予約 月
		this.rsvMm = rsvDataDto.getRsvMm();
		// 予約 日
		this.rsvDd = rsvDataDto.getRsvDd();
		// 予約 曜日
		this.rsvWeekDay = rsvDataDto.getRsvWeekDay();
		// 予約 開始時刻
		this.rsvStart = rsvDataDto.getRsvStart();
		// 予約 終了時刻
		this.rsvEnd = rsvDataDto.getRsvEnd();
		// 担当者名
		this.rsvStaffName = rsvDataDto.getRsvStaffName();
		// 担当者画像パス
		this.rsvStaffImagePath = rsvDataDto.getRsvStaffImagePath();
		// 担当データディレクトリ名
		this.rsvStaffDataDir = rsvDataDto.getRsvStaffDataDir();
		// サービス名称
		this.rsvServiceName = rsvDataDto.getRsvServiceName();
		//金額会計時に入力商品有り
		this.priceInputFlg = rsvDataDto.isPriceInputFlg();

		this.lmGoodsDispTaxKbn = hmml00501Logic.getLmGoodsPriceTaxKbn(this.sOfficeCd);
		// 金額
		this.serviceTotalPrice = rsvDataDto.getServiceTotalPrice();
		// 金額（総額表示）
		this.serviceTotalPriceIncludeTax = rsvDataDto.getServiceTotalPriceIncludeTax();

		if(null == rsvDataDto.getRsvTantouId() || 0 == rsvDataDto.getRsvTantouId().length())
			this.displayStaffPicNo = true;		// 担当スタッフ指名なし
		else
			this.displayStaffPicNo = false;		// 担当スタッフ指名あり

		if(null == rsvDataDto.getRsvStaffImagePath() || 0 == rsvDataDto.getRsvStaffImagePath().length())
			this.displayStaffPicUnknown = true;		// 担当スタッフ画像なし
		else
			this.displayStaffPicUnknown = false;	// 担当スタッフ画像あり

		return null;
	}

	/**
	 * 描画前メソッド
	 * @return Class
	 * @throws IOException
	 */
	public Class<? extends HmmlPage> prerender() throws IOException {
		this.hasMessages = FacesMessageUtil.hasMessages();

		return null;
	}

	/**
	 * 戻る
	 * @return Class
	 */
	public Class<? extends HmmlPage> doHmml00500() {

		return Hmml00500Page.class;
	}

	/**
	 * 取消し
	 * @return Class
	 */
	public Class<? extends HmmlPage> doHmml00502() throws Exception {

		// 予約取消し
		try {
			hmml00501Logic.cancelReservation(this, this.kokyakuLoginDto);
			this.mailSendFailFlg = false;
		} catch(Exception ex) {
			this.mailSendFailFlg = true;
			return Hmml01004Page.class;
		}

		return Hmml00502Page.class;
	}

	/**
	 * 担当スタッフ画像 URL
	 * @return 画像URL
	 */
	public String getRsvStaffImageSrc() throws IOException {
		String imagePath = HmConst.COMPANY_FOLDER_NAME + File.separator + this.sCompanyCd + File.separator + HmConst.USER_FOLDER_NAME + File.separator
								+ this.rsvStaffDataDir + File.separator + HmConst.USER_IMG_FOLDER_NAME + File.separator + this.rsvStaffImagePath;
		// 相対パス指定でなければ本番リリース前に試験ができないので相対パスを使用する
		String imageUrl = "../../hmml/hmml009/hmml00910.html?dataPath=" + imagePath + "&newwindow=true";

		return imageUrl;
	}

	/**
	 * HMML用のレイアウトHTML指定
	 * @return String
	 */
	public String getLayout(){

		return HmConst.HMML_LAYOUT_HTML;
	}

	/**
	 * 商品価格表示が税抜きならtrue
	 * @return
	 */
	public boolean isGoodsPriceTax() {
		if(HmConst.LM_GOODS_DISP_TAX_KBN_ZEINUKI.equals(lmGoodsDispTaxKbn)){
			return true;
		}else  {
			return false;
		}
	}
}
