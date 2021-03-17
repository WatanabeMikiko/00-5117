/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 *
 */
package jp.co.groony.hm.web.hmml;

import java.io.Serializable;
import java.util.List;

import org.seasar.framework.container.annotation.tiger.Component;
import org.seasar.framework.container.annotation.tiger.InstanceType;

/**
 * HMML共通データ クラス(Session保存)
 *
 * @author abe
 *
 */
@Component(instance = InstanceType.SESSION)
public class HmmlDataDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -3420979425731353758L;

	/*----------------------------------------------*/
	/* スタイル										*/
	/*----------------------------------------------*/
	/**
	 * スタイル色
	 */
	private String styleColor;
	/**
	 * スタイル名称
	 */
	private String styleName;

	/*----------------------------------------------*/
	/* 店舗情報										*/
	/*----------------------------------------------*/
	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 会社名
	 */
	private String syaMei;

	/**
	 * 会社ロゴ画像のパス
	 */
	private String syaLogoImagePath;

	/**
	 * 店舗ロゴ画像のパス
	 */
	private String ofLogoImagePath;

	/**
	 * 店舗数
	 */
	private Integer officeCount;

	/**
	 * オフィスコード
	 */
	private Integer officeCd;

	/**
	 * 店舗名
	 */
	private String ofName;

	/**
	 * オフィス名カナ
	 */
	private String ofKname;

	/**
	 * 郵便番号
	 */
	private String ofPosNo1;

	/**
	 * 住所
	 */
	private String ofAddressDisp;

	/**
	 * 電話番号
	 */
	private String ofTel1;

	/**
	 * 会社 URL
	 */
	private String companyUrl;

	/**
	 * 店舗 URL
	 */
	private String officeUrl;

	/**
	 * LiveMembers商品価格表示区分
	 */
	private String lmGoodsDispTaxKbn;

	/*----------------------------------------------*/
	/* Layout 予約									*/
	/*----------------------------------------------*/
	/**
	 * 予約の表示有無
	 */
	private boolean displayReservation;

	/**
	 * 予約 年
	 */
	private String rsvYy;

	/**
	 * 予約 月
	 */
	private String rsvMm;

	/**
	 * 予約 日
	 */
	private String rsvDd;
	/**
	 * 予約 曜日
	 */
	private String rsvWeekDay;
	/**
	 * 予約 開始時刻
	 */
	private String rsvStart;
	/**
	 * 予約 終了時刻
	 */
	private String rsvEnd;
	/**
	 * 予約 施術時間合計 時間
	 */
	private String rsvWorkTimeHour;
	/**
	 * 予約 施術時間合計 分
	 */
	private String rsvWorkTimeMinute;
	/**
	 * 担当スタッフID
	 */
	private String rsvTantouId;
	/**
	 * 担当スタッフ名称
	 */
	private String rsvStaffName;
	/**
	 * 担当スタッフ名称 フリガナ
	 */
	private String rsvStaffNameFurigana;
	/**
	 * 担当スタッフ画像
	 */
	private String rsvStaffImagePath;
	/**
	 * 販促ユーザデータ(担当スタッフ画像)格納ディレクトリ名
	 */
	private String rsvStaffDataDir;
	/**
	 * 予約 料金合計
	 */
	private int serviceTotalPrice;

	List<String> goodsGroupList;
	/**
	 * 選択サービス名称（商品グループ or 商品名） リスト（将来的には商品名のみとなる）
	 */
	List<String> goodsNameList;
	/**
	 * 選択サービスID（商品ID） リスト
	 */
	List<String> goodsIdList;

	/**
	 * 予約 料金合計（総額表示）
	 */
	private int serviceTotalPriceIncludeTax;


	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * スタイル色 設定
	 * @param スタイル色文字列
	 */
	public void setStyleColor(String styleColor) {
		this.styleColor = styleColor;
	}

	/**
	 * スタイル色 取得
	 * @return スタイル色文字列
	 */
	public String getStyleColor() {
		return this.styleColor;
	}

	/**
	 * スタイル名称 設定
	 * @param スタイル名称文字列
	 */
	public void setStyleName(String styleName) {
		this.styleName = styleName;
	}

	/**
	 * スタイル名称 取得
	 * @return スタイル名称文字列
	 */
	public String getStyleName() {
		return this.styleName;
	}


	/**
	 * 会社コード 設定
	 * @param 会社コード
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * 会社コード 取得
	 * @return 会社コード
	 */
	public Integer getCompanyCd() {
		return this.companyCd;
	}

	/**
	 * 会社名 設定
	 * @param 会社名
	 */
	public void setSyaMei(String syaMei) {
		this.syaMei = syaMei;
	}

	/**
	 * 会社名 取得
	 * @return 会社名
	 */
	public String getSyaMei() {
		return this.syaMei;
	}


	/**
	 * 会社ロゴ画像のパス 設定
	 * @param 会社ロゴ画像のパス
	 */
	public void setSyaLogoImagePath(String syaLogoImagePath) {
		this.syaLogoImagePath = syaLogoImagePath;
	}

	/**
	 * 会社ロゴ画像のパス 取得
	 * @return 会社ロゴ画像のパス
	 */
	public String getSyaLogoImagePath() {
		return this.syaLogoImagePath;
	}


	/**
	 * 店舗ロゴ画像のパス 設定
	 * @param 店舗ロゴ画像のパス
	 */
	public void setOfLogoImagePath(String ofLogoImagePath) {
		this.ofLogoImagePath = ofLogoImagePath;
	}

	/**
	 * 店舗ロゴ画像のパス 取得
	 * @return 店舗ロゴ画像のパス
	 */
	public String getOfLogoImagePath() {
		return this.ofLogoImagePath;
	}

	/**
	 * 店舗数 設定
	 * @param 店舗数
	 */
	public void setOfficeCount(Integer officeCount) {
		this.officeCount = officeCount;
	}

	/**
	 * 店舗数 取得
	 * @return 店舗数
	 */
	public Integer getOfficeCount() {
		return this.officeCount;
	}

	/**
	 * オフィスコード 設定
	 * @param オフィスコード
	 */
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	/**
	 * オフィスコード 取得
	 * @return オフィスコード
	 */
	public Integer getOfficeCd() {
		return this.officeCd;
	}


	/**
	 * 店舗名 設定
	 * @param 店舗名
	 */
	public void setOfName(String ofName) {
		this.ofName = ofName;
	}

	/**
	 * 店舗名 取得
	 * @return 店舗名
	 */
	public String getOfName() {
		return this.ofName;
	}


	/**
	 * 郵便番号 設定
	 * @param 郵便番号
	 */
	public void setOfPosNo1(String ofPosNo1) {
		this.ofPosNo1 = ofPosNo1;
	}

	/**
	 * 郵便番号 取得
	 * @return 郵便番号
	 */
	public String getOfPosNo1() {
		return this.ofPosNo1;
	}


	/**
	 * 住所 設定
	 * @param 住所
	 */
	public void setOfAddressDisp(String ofAddressDisp) {
		this.ofAddressDisp = ofAddressDisp;
	}

	/**
	 * 住所 取得
	 * @return 住所
	 */
	public String getOfAddressDisp() {
		return this.ofAddressDisp;
	}


	/**
	 * 電話番号 設定
	 * @param 電話番号
	 */
	public void setOfTel1(String ofTel1) {
		this.ofTel1 = ofTel1;
	}

	/**
	 * 電話番号 取得
	 * @return 電話番号
	 */
	public String getOfTel1() {
		return this.ofTel1;
	}


	/**
	 * 会社 URL 設定
	 * @param URL
	 */
	public void setCompanyUrl(String companyUrl) {
		this.companyUrl = companyUrl;
	}

	/**
	 * 会社 URL 取得
	 * @return URL
	 */
	public String getCompanyUrl() {
		return this.companyUrl;
	}


	/**
	 * 店舗 URL 設定
	 * @param URL
	 */
	public void setOfficeUrl(String officeUrl) {
		this.officeUrl = officeUrl;
	}

	/**
	 * 店舗 URL 取得
	 * @return URL
	 */
	public String getOfficeUrl() {
		return this.officeUrl;
	}

	/**
	 * @return lmGoodsDispTaxKbn
	 */
	public String getLmGoodsDispTaxKbn() {
		return lmGoodsDispTaxKbn;
	}

	/**
	 * @param lmGoodsDispTaxKbn セットする lmGoodsDispTaxKbn
	 */
	public void setLmGoodsDispTaxKbn(String lmGoodsDispTaxKbn) {
		this.lmGoodsDispTaxKbn = lmGoodsDispTaxKbn;
	}

	/**
	 * 予約の表示有無 設定
	 * @param 表示有無
	 */
	public void setDisplayReservation(boolean displayReservation) {
		this.displayReservation = displayReservation;
	}

	/**
	 * 予約の表示有無 取得
	 * @return 表示有無
	 */
	public boolean getDisplayReservation() {
		return this.displayReservation;
	}


	/**
	 * 予約 年 設定
	 * @param 年
	 */
	public void setRsvYy(String rsvYy) {
		this.rsvYy = rsvYy;
	}

	/**
	 * 予約 年 取得
	 * @return 年
	 */
	public String getRsvYy() {
		return this.rsvYy;
	}


	/**
	 * 予約 月 設定
	 * @param 月
	 */
	public void setRsvMm(String rsvMm) {
		this.rsvMm = rsvMm;
	}

	/**
	 * 予約 月 取得
	 * @return 月
	 */
	public String getRsvMm() {
		return this.rsvMm;
	}


	/**
	 * 予約 日 設定
	 * @param 日
	 */
	public void setRsvDd(String rsvDd) {
		this.rsvDd = rsvDd;
	}

	/**
	 * 予約 日 取得
	 * @return 日
	 */
	public String getRsvDd() {
		return this.rsvDd;
	}


	/**
	 * 予約 曜日 設定
	 * @param 曜日
	 */
	public void setRsvWeekDay(String rsvWeekDay) {
		this.rsvWeekDay = rsvWeekDay;
	}

	/**
	 * 予約 曜日 取得
	 * @return 曜日
	 */
	public String getRsvWeekDay() {
		return this.rsvWeekDay;
	}


	/**
	 * 予約 開始時刻 設定
	 * @param 開始時刻
	 */
	public void setRsvStart(String rsvStart) {
		this.rsvStart = rsvStart;
	}

	/**
	 * 予約 開始時刻 取得
	 * @return 開始時刻
	 */
	public String getRsvStart() {
		return this.rsvStart;
	}


	/**
	 * 予約 終了時刻 設定
	 * @param 終了時刻
	 */
	public void setRsvEnd(String rsvEnd) {
		this.rsvEnd = rsvEnd;
	}

	/**
	 * 予約 終了時刻 取得
	 * @return 終了時刻
	 */
	public String getRsvEnd() {
		return this.rsvEnd;
	}


	/**
	 * 予約 施術時間合計 時間 設定
	 * @param 施術時間合計 時間
	 */
	public void setRsvWorkTimeHour(String rsvWorkTimeHour) {
		this.rsvWorkTimeHour = rsvWorkTimeHour;
	}

	/**
	 * 予約 施術時間合計 時間 取得
	 * @return 施術時間合計 時間
	 */
	public String getRsvWorkTimeHour() {
		return this.rsvWorkTimeHour;
	}


	/**
	 * 予約 施術時間合計 分 設定
	 * @param 施術時間合計 分
	 */
	public void setRsvWorkTimeMinute(String rsvWorkTimeMinute) {
		this.rsvWorkTimeMinute = rsvWorkTimeMinute;
	}

	/**
	 * 予約 施術時間合計 分 取得
	 * @return 施術時間合計 分
	 */
	public String getRsvWorkTimeMinute() {
		return this.rsvWorkTimeMinute;
	}


	/**
	 * 担当スタッフID 設定
	 * @param tantouId
	 */
	public void setRsvTantouId(String tantouId) {
		this.rsvTantouId = tantouId;
	}

	/**
	 * 担当スタッフID 取得
	 * @return tantouId
	 */
	public String getRsvTantouId() {
		return this.rsvTantouId;
	}

	/**
	 * 担当スタッフ名称 設定
	 * @param 名称
	 */
	public void setRsvStaffName(String rsvStaffName) {
		this.rsvStaffName = rsvStaffName;
	}

	/**
	 * 担当スタッフ名称 取得
	 * @return 名称
	 */
	public String getRsvStaffName() {
		return this.rsvStaffName;
	}

	/**
	 * 担当スタッフ画像パス 設定
	 * @param 画像パス
	 */
	public void setRsvStaffImagePath(String rsvStaffImagePath) {
		this.rsvStaffImagePath = rsvStaffImagePath;
	}

	/**
	 * 担当スタッフ画像パス 取得
	 * @return 画像パス
	 */
	public String getRsvStaffImagePath() {
		return this.rsvStaffImagePath;
	}

	/**
	 * 販促ユーザデータ(担当スタッフ画像)格納ディレクトリ名 設定
	 * @param ディレクトリ名
	 */
	public void setRsvStaffDataDir(String rsvStaffDataDir) {
		this.rsvStaffDataDir = rsvStaffDataDir;
	}

	/**
	 * 販促ユーザデータ(担当スタッフ画像)格納ディレクトリ名 取得
	 * @return ディレクトリ名
	 */
	public String getRsvStaffDataDir() {
		return this.rsvStaffDataDir;
	}


	/**
	 * 選択サービス（商品グループ）リスト 設定
	 * @param リスト
	 */
	public void setGoodsGroupList(List<String> goodsGroupList) {
		this.goodsGroupList = goodsGroupList;
	}

	/**
	 * 選択サービス（商品グループ）リスト 取得
	 * @return リスト
	 */
	public List<String> getGoodsGroupList() {
		return this.goodsGroupList;
	}

	/**
	 * 選択サービス名称（商品グループ or 商品名） 設定
	 * @param リスト
	 */
	public void setGoodsNameList(List<String> goodsNameList) {
		this.goodsNameList = goodsNameList;
	}

	/**
	 * 選択サービス名称（商品グループ or 商品名） 取得
	 * @return リスト
	 */
	public List<String> getGoodsNameList() {
		return this.goodsNameList;
	}

	/**
	 * 選択サービス（商品ID）リスト 設定
	 * @param リスト
	 */
	public void setGoodsIdList(List<String> goodsIdList) {
		this.goodsIdList = goodsIdList;
	}

	/**
	 * 選択サービス（商品ID）リスト 取得
	 * @return リスト
	 */
	public List<String> getGoodsIdList() {
		return this.goodsIdList;
	}


	/**
	 * 予約 料金合計 設定
	 * @param 料金合計 時間
	 */
	public void setServiceTotalPrice(int serviceTotalPrice) {
		this.serviceTotalPrice = serviceTotalPrice;
	}

	/**
	 * 予約 施術時間合計 時間 取得
	 * @param 料金合計 時間
	 */
	public int getServiceTotalPrice() {
		return this.serviceTotalPrice;
	}

	/**
	 * @return rsvStaffNameFurigana
	 */
	public String getRsvStaffNameFurigana() {
		return rsvStaffNameFurigana;
	}

	/**
	 * @param rsvStaffNameFurigana セットする rsvStaffNameFurigana
	 */
	public void setRsvStaffNameFurigana(String rsvStaffNameFurigana) {
		this.rsvStaffNameFurigana = rsvStaffNameFurigana;
	}

	/**
	 * @return ofKname
	 */
	public String getOfKname() {
		return ofKname;
	}

	/**
	 * @param ofKname セットする ofKname
	 */
	public void setOfKname(String ofKname) {
		this.ofKname = ofKname;
	}

	/**
	 * @return serviceTotalPriceIncludeTax
	 */
	public int getServiceTotalPriceIncludeTax() {
		return serviceTotalPriceIncludeTax;
	}
	/**
	 * @param serviceTotalPriceIncludeTax セットする serviceTotalPriceIncludeTax
	 */
	public void setServiceTotalPriceIncludeTax(int serviceTotalPriceIncludeTax) {
		this.serviceTotalPriceIncludeTax = serviceTotalPriceIncludeTax;
	}


}
