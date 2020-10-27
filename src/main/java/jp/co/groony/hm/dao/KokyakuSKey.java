/**
 *
 */
package jp.co.groony.hm.dao;

import java.io.Serializable;
import java.sql.Date;


/**
 * 顧客TBL 検索キー
 * @author T.Anzawa
 *
 */
public class KokyakuSKey implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 566644696068485394L;

	/**
	 * 会社コード
	 */
	private Integer schCompanyCd;
	/**
	 * 顧客コード（検索キー）
	 */
	private Integer schKokyakuCd;
	/**
	 * 顧客名（検索キー）
	 */
	private String schKyaName;
	/**
	 * 顧客名（表示用）のカットサイズ
	 */
	private int cutNameSize;
	/**
	 * 都道府県コード（検索キー）
	 */
	private String schKyaAddCd;
	/**
	 * 都道府県コード（複数検索キー）
	 */
	private String[] schKyaAddCdMultiple;
	/**
	 * 住所1～3（検索キー）
	 */
	private String schKyaAddress;
	/**
	 * 住所1（検索キー）
	 */
	private String schKyaAddress1;
	/**
	 * 住所2（検索キー）
	 */
	private String schKyaAddress2;
	/**
	 * 住所（表示用）のカットサイズ
	 */
	private int cutAddressSize;
	/**
	 * メルアド（検索キー）
	 */
	private String schKyaMailAddress;
	/**
	 * メルアド（表示用）のカットサイズ
	 */
	private int cutMeilSize;
	/**
	 * メルマガ購読フラグ
	 * NULL or "true" or "false"
	 */
	private String schMgFlg;
	/**
	 * メルアドNULL除外フラグ
	 * trueの場合、メルアドがNULLのデータは取得しない
	 */
	private boolean maddNullExceptFlg;
	/**
	 * アンケート配信フラグ
	 * NULL or "true" or "false"
	 */
	private String schEnqFlg;
	/**
	 * DM配信フラグ
	 */
	private boolean kyaDmFlg;
	/**
	 * 顧客区分
	 */
	private String schKyaKbn;
	/**
	 * 顧客区分（複数）
	 */
	private String[] schKyaKbnMultiple;
	/**
	 * アドレス区分
	 */
	private String schMakKbn;
	/**
	 * アドレス区分（複数）
	 */
	private String[] schMakKbnMultiple;
	/**
	 * 性別
	 */
	private String schKyaSex;
	/**
	 * 性別（複数）
	 */
	private String[] schKyaSexMultiple;
	/**
	 * 職業
	 */
	private String schKyaSyokugyoCd;
	/**
	 * 職業（複数）
	 */
	private String[] schKyaSyokugyoCdMultiple;
	/**
	 * 年代
	 */
	private String schKyaNendai;
	/**
	 * 年代（複数）
	 */
	private String[] schKyaNendaiMultiple;
	/**
	 * 頭文字
	 */
	private String schKyaKashira;
	/**
	 * 担当コード
	 */
	private String schKyaTantouCd;
	/**
	 * 除外顧客コード
	 */
	private Integer schOutKokyakuCd;
	/**
	 * 当社担当名（表示用）のカットサイズ
	 */
	private int cutHuNameSize;
	/**
	 * 顧客グループコード
	 */
	private Integer schKyaGrpCd;
	/**
	 * 顧客グループコード （複数）
	 */
	private Integer[] schKyaGrpCdMultiple;
	/**
	 * 顧客インポート履歴（検索キー）
	 */
	private String schKirSearchKey;
	/**
	 * 顧客インポート履歴（誕生月）
	 */
	private String schBirthdayMM;

	/**
	 * 読者グループコード(検索キー)
	 */
	private Integer mgNoSearchKey;
	/**
	 * 読者グループコード(複数検索キー)
	 */
	private Integer[] mgNoSearchKeyMultiple;

	/**
	 * 宛先不明メールアドレス
	 */
	private boolean unKnownMailAdd;

	/**
	 * 新規客フラグ
	 */
	private boolean newVisiterFlg;

	//-----顧客詳細条件------
	/**
	 * 電話（検索キー）
	 */
	private String schKyaTel1;
	/**
	 * 電話（検索キー）
	 */
	private String schKyaTel2;
	/**
	 * 電話（検索キー）
	 */
	private String schKyaTel3;

	/**
	 * FAX（検索キー）
	 */
	private String schKyaFax1;

	/**
	 * FAX（検索キー）
	 */
	private String schKyaFax2;

	/**
	 * FAX（検索キー）
	 */
	private String schKyaFax3;

	/**
	 * 生年月日・設立日（検索キー）
	 */
	private Date schKyaBirthday;

	/**
	 * 最新来店日from（検索キー）
	 */
	private String schKyaLastPurchaseDateFrom;

	/**
	 * 最新来店日to（検索キー）
	 */
	private String schKyaLastPurchaseDateTo;
	/**
	 * 郵便番号（検索キー）
	 */
	private String schKyaPostNo1;
	/**
	 * 郵便番号（検索キー）
	 */
	private String schKyaPostNo2;
	/**
	 * 血液型コード（検索キー）
	 */
	private String schKyaBType;
	/**
	 * 業種コード
	 */
	private String schKyaGyosyuCd;
	/**
	 * 会員番号
	 */
	private String schKyaKaiinNo;

	/**
	 * 会員番号のみ
	 */
	private boolean schKaiinFlg;

	/**
	 * 売上期間（開始）
	 */
	private String schSalesTermSta;

	/**
	 * 売上期間（終了）
	 */
	private String schSalesTermEnd;

	/**
	 * 売上合計（開始）
	 */
	private Integer schSalesTotalSta;

	/**
	 * 売上合計（(終了）
	 */
	private Integer schSalesTotalEnd;

	/**
	 * 商品グループID
	 */
	private String schGoodsGroupId;

	/**
	 * 商品ID
	 */
	private String schGoodsId;

	/**
	 * 売上店舗コード
	 */
	private String schOfficeCd;

	/**
	 * 所属店舗コード
	 */
	private String schOfficeMapCd;

	/**
	 * 売上担当者コード
	 */
	private String schSalesTantouCd;

	/**
	 * 診療詳細区分
	 */
	private String schMedicalDetailKbn;

	/**
	 * 所属店舗コード
	 */
	private Integer schKokyakuOfficeCd;

	/**
	 * 初回来店動機
	 */
	private String schKyaDouki;

	/**
	 * 初回来店動機グループ
	 */
	private String schKyaDoukiGroup;

	/**
	 * Live Members
	 */
	private boolean liveMembersFlg;

	/**
	 * コースチケットの実施を検索条件に含めるか判断する
	 */
	private boolean schCourseTicketsFlg;

	/**
	 * コースチケット複数検索フラグ
	 */
	private boolean schCourseTicketsMultiFlg;

	/**
	 * コースチケット有効期限切れ
	 */
	private Integer schCourseTicketsLimit;

	/**
	 * コースチケット残枚数
	 */
	private Integer schCourseTicketsRemnantCount;

	/**
	 * チャージチケットの実施を検索条件に含めるか判断する
	 */
	private boolean schChargeTicketsFlg;

	/**
	 * チャージチケット複数検索
	 */
	private boolean schChargeTicketsMultiFlg;

	/**
	 * チャージチケット有効期限切れ
	 */
	private Integer schChargeTicketsLimit;

	/**
	 * 限定検索設定
	 */
	private boolean limitedDisplayKokyaku1;

	/**
	 * 販促ユーザーＩＤ（ログインユーザーＩＤ）
	 */
	private String hansokuUserId;

	/**
	 * 備考（検索キー）
	 */
	public String schKyaBikou;

	/**
	 * 会員ランク有無 trueなら会員ランクも表示
	 */
	public boolean memberRankEnableFlg;
	/**
	 * 会員ランクコード
	 */
	public Integer memberRankCd;
	/**
	 * 会員ランク未設定 trueなら会員ランク未設定の顧客が対象
	 */
	public boolean memberRankUnsetFlg;
	/**
	 * 会員ランク 期限切れ間近のお知らせ
	 */
	public boolean memberRankNoticeFlg;
	/**
	 * 会員ランク 有効期間切れ間近 日後
	 */
	public Integer memberRankLimitOverDay;
	/**
	 *  診察券番号
	 */
	public String patientRegistrationCardNumber;


	public String getSchSalesTantouCd() {
		return schSalesTantouCd;
	}
	public void setSchSalesTantouCd(String schSalesTantouCd) {
		this.schSalesTantouCd = schSalesTantouCd;
	}

	public String getSchOfficeCd() {
		return schOfficeCd;
	}
	public void setSchOfficeCd(String schOfficeCd) {
		this.schOfficeCd = schOfficeCd;
	}

	public String getSchMedicalDetailKbn() {
		return schMedicalDetailKbn;
	}
	public void setSchMedicalDetailKbn(String schMedicalDetailKbn) {
		this.schMedicalDetailKbn = schMedicalDetailKbn;
	}

	public int getCutAddressSize() {
		return cutAddressSize;
	}
	public void setCutAddressSize(int cutAddressSize) {
		this.cutAddressSize = cutAddressSize;
	}
	public int getCutHuNameSize() {
		return cutHuNameSize;
	}
	public void setCutHuNameSize(int cutHuNameSize) {
		this.cutHuNameSize = cutHuNameSize;
	}
	public int getCutMeilSize() {
		return cutMeilSize;
	}
	public void setCutMeilSize(int cutMeilSize) {
		this.cutMeilSize = cutMeilSize;
	}
	public int getCutNameSize() {
		return cutNameSize;
	}
	public void setCutNameSize(int cutNameSize) {
		this.cutNameSize = cutNameSize;
	}
	public boolean isMaddNullExceptFlg() {
		return maddNullExceptFlg;
	}
	public void setMaddNullExceptFlg(boolean maddNullExceptFlg) {
		this.maddNullExceptFlg = maddNullExceptFlg;
	}
	public Integer getSchCompanyCd() {
		return schCompanyCd;
	}
	public void setSchCompanyCd(Integer schCompanyCd) {
		this.schCompanyCd = schCompanyCd;
	}
	public Integer getSchKokyakuCd() {
		return schKokyakuCd;
	}
	public void setSchKokyakuCd(Integer schKokyakuCd) {
		this.schKokyakuCd = schKokyakuCd;
	}
	public String getSchKyaAddCd() {
		return schKyaAddCd;
	}
	public void setSchKyaAddCd(String schKyaAddCd) {
		this.schKyaAddCd = schKyaAddCd;
	}
	public String getSchKyaAddress() {
		return schKyaAddress;
	}
	public void setSchKyaAddress(String schKyaAddress) {
		this.schKyaAddress = schKyaAddress;
	}
	public String getSchKyaAddress1() {
		return schKyaAddress1;
	}
	public void setSchKyaAddress1(String schKyaAddress1) {
		this.schKyaAddress1 = schKyaAddress1;
	}
	public String getSchKyaAddress2() {
		return schKyaAddress2;
	}
	public void setSchKyaAddress2(String schKyaAddress2) {
		this.schKyaAddress2 = schKyaAddress2;
	}
	public String getSchKyaKashira() {
		return schKyaKashira;
	}
	public void setSchKyaKashira(String schKyaKashira) {
		this.schKyaKashira = schKyaKashira;
	}
	public String getSchKyaKbn() {
		return schKyaKbn;
	}
	public void setSchKyaKbn(String schKyaKbn) {
		this.schKyaKbn = schKyaKbn;
	}
	public String getSchKyaMailAddress() {
		return schKyaMailAddress;
	}
	public void setSchKyaMailAddress(String schKyaMailAddress) {
		this.schKyaMailAddress = schKyaMailAddress;
	}
	public String getSchKyaName() {
		return schKyaName;
	}
	public void setSchKyaName(String schKyaName) {
		this.schKyaName = schKyaName;
	}
	public String getSchKyaNendai() {
		return schKyaNendai;
	}
	public void setSchKyaNendai(String schKyaNendai) {
		this.schKyaNendai = schKyaNendai;
	}
	public String getSchKyaSex() {
		return schKyaSex;
	}
	public void setSchKyaSex(String schKyaSex) {
		this.schKyaSex = schKyaSex;
	}
	public String getSchKyaSyokugyoCd() {
		return schKyaSyokugyoCd;
	}
	public void setSchKyaSyokugyoCd(String schKyaSyokugyoCd) {
		this.schKyaSyokugyoCd = schKyaSyokugyoCd;
	}
	public String getSchKyaTantouCd() {
		return schKyaTantouCd;
	}
	public void setSchKyaTantouCd(String schKyaTantouCd) {
		this.schKyaTantouCd = schKyaTantouCd;
	}
	public String getSchMakKbn() {
		return schMakKbn;
	}
	public void setSchMakKbn(String schMakKbn) {
		this.schMakKbn = schMakKbn;
	}
	public String getSchMgFlg() {
		return schMgFlg;
	}
	public void setSchMgFlg(String schMgFlg) {
		this.schMgFlg = schMgFlg;
	}
	public Integer getSchOutKokyakuCd() {
		return schOutKokyakuCd;
	}
	public void setSchOutKokyakuCd(Integer schOutKokyakuCd) {
		this.schOutKokyakuCd = schOutKokyakuCd;
	}
	public Date getSchKyaBirthday() {
		return schKyaBirthday;
	}
	public void setSchKyaBirthday(Date schKyaBirthday) {
		this.schKyaBirthday = schKyaBirthday;
	}
	public String getSchKyaBType() {
		return schKyaBType;
	}
	public void setSchKyaBType(String schKyaBType) {
		this.schKyaBType = schKyaBType;
	}
	public String getSchKyaLastPurchaseDateFrom() {
		return schKyaLastPurchaseDateFrom;
	}
	public void setSchKyaLastPurchaseDateFrom(String schKyaLastPurchaseDateFrom) {
		this.schKyaLastPurchaseDateFrom = schKyaLastPurchaseDateFrom;
	}
	public String getSchKyaLastPurchaseDateTo() {
		return schKyaLastPurchaseDateTo;
	}
	public void setSchKyaLastPurchaseDateTo(String schKyaLastPurchaseDateTo) {
		this.schKyaLastPurchaseDateTo = schKyaLastPurchaseDateTo;
	}
	public String getSchKyaFax1() {
		return schKyaFax1;
	}
	public void setSchKyaFax1(String schKyaFax1) {
		this.schKyaFax1 = schKyaFax1;
	}
	public String getSchKyaFax2() {
		return schKyaFax2;
	}
	public void setSchKyaFax2(String schKyaFax2) {
		this.schKyaFax2 = schKyaFax2;
	}
	public String getSchKyaFax3() {
		return schKyaFax3;
	}
	public void setSchKyaFax3(String schKyaFax3) {
		this.schKyaFax3 = schKyaFax3;
	}
	public String getSchKyaPostNo1() {
		return schKyaPostNo1;
	}
	public void setSchKyaPostNo1(String schKyaPostNo1) {
		this.schKyaPostNo1 = schKyaPostNo1;
	}
	public String getSchKyaPostNo2() {
		return schKyaPostNo2;
	}
	public void setSchKyaPostNo2(String schKyaPostNo2) {
		this.schKyaPostNo2 = schKyaPostNo2;
	}
	public String getSchKyaTel1() {
		return schKyaTel1;
	}
	public void setSchKyaTel1(String schKyaTel1) {
		this.schKyaTel1 = schKyaTel1;
	}
	public String getSchKyaTel2() {
		return schKyaTel2;
	}
	public void setSchKyaTel2(String schKyaTel2) {
		this.schKyaTel2 = schKyaTel2;
	}
	public String getSchKyaTel3() {
		return schKyaTel3;
	}
	public void setSchKyaTel3(String schKyaTel3) {
		this.schKyaTel3 = schKyaTel3;
	}
	public String getSchKyaGyosyuCd() {
		return schKyaGyosyuCd;
	}
	public void setSchKyaGyosyuCd(String schKyaGyosyuCd) {
		this.schKyaGyosyuCd = schKyaGyosyuCd;
	}
	public String getSchKyaKaiinNo() {
		return schKyaKaiinNo;
	}
	public void setSchKyaKaiinNo(String schKyaKaiinNo) {
		this.schKyaKaiinNo = schKyaKaiinNo;
	}
	/**
	 * @return schKyaGrpCd
	 */
	public Integer getSchKyaGrpCd() {
		return schKyaGrpCd;
	}
	/**
	 * @param schKyaGrpCd 設定する schKyaGrpCd
	 */
	public void setSchKyaGrpCd(Integer schKyaGrpCd) {
		this.schKyaGrpCd = schKyaGrpCd;
	}
	public String getSchKirSearchKey() {
		return schKirSearchKey;
	}
	public void setSchKirSearchKey(String schKirSearchKey) {
		this.schKirSearchKey = schKirSearchKey;
	}
	public Integer getMgNoSearchKey() {
		return mgNoSearchKey;
	}
	public void setMgNoSearchKey(Integer mgNoSearchKey) {
		this.mgNoSearchKey = mgNoSearchKey;
	}
	/**
	 * @return schEnqFlg
	 */
	public String getSchEnqFlg() {
		return schEnqFlg;
	}
	/**
	 * @param schEnqFlg 設定する schEnqFlg
	 */
	public void setSchEnqFlg(String schEnqFlg) {
		this.schEnqFlg = schEnqFlg;
	}
	/**
	 * @return kyaDmFlg
	 */
	public boolean isKyaDmFlg() {
		return kyaDmFlg;
	}
	/**
	 * @param kyaDmFlg 設定する kyaDmFlg
	 */
	public void setKyaDmFlg(boolean kyaDmFlg) {
		this.kyaDmFlg = kyaDmFlg;
	}
	/**
	 * @return unKnownMailAdd
	 */
	public boolean isUnKnownMailAdd() {
		return unKnownMailAdd;
	}
	/**
	 * @param unKnownMailAdd 設定する unKnownMailAdd
	 */
	public void setUnKnownMailAdd(boolean unKnownMailAdd) {
		this.unKnownMailAdd = unKnownMailAdd;
	}
	public boolean isNewVisiterFlg() {
		return newVisiterFlg;
	}
	public void setNewVisiterFlg(boolean newVisiterFlg) {
		this.newVisiterFlg = newVisiterFlg;
	}
	/**
	 * @return mgNoSearchKeyMultiple
	 */
	public Integer[] getMgNoSearchKeyMultiple() {
		return mgNoSearchKeyMultiple;
	}
	/**
	 * @param mgNoSearchKeyMultiple 設定する mgNoSearchKeyMultiple
	 */
	public void setMgNoSearchKeyMultiple(Integer[] mgNoSearchKeyMultiple) {
		this.mgNoSearchKeyMultiple = mgNoSearchKeyMultiple;
	}
	/**
	 * @return schKyaAddCdMultiple
	 */
	public String[] getSchKyaAddCdMultiple() {
		return schKyaAddCdMultiple;
	}
	/**
	 * @param schKyaAddCdMultiple 設定する schKyaAddCdMultiple
	 */
	public void setSchKyaAddCdMultiple(String[] schKyaAddCdMultiple) {
		this.schKyaAddCdMultiple = schKyaAddCdMultiple;
	}
	/**
	 * @return schKyaGrpCdMultiple
	 */
	public Integer[] getSchKyaGrpCdMultiple() {
		return schKyaGrpCdMultiple;
	}
	/**
	 * @param schKyaGrpCdMultiple 設定する schKyaGrpCdMultiple
	 */
	public void setSchKyaGrpCdMultiple(Integer[] schKyaGrpCdMultiple) {
		this.schKyaGrpCdMultiple = schKyaGrpCdMultiple;
	}
	/**
	 * @return schKyaKbnMultiple
	 */
	public String[] getSchKyaKbnMultiple() {
		return schKyaKbnMultiple;
	}
	/**
	 * @param schKyaKbnMultiple 設定する schKyaKbnMultiple
	 */
	public void setSchKyaKbnMultiple(String[] schKyaKbnMultiple) {
		this.schKyaKbnMultiple = schKyaKbnMultiple;
	}
	/**
	 * @return schKyaNendaiMultiple
	 */
	public String[] getSchKyaNendaiMultiple() {
		return schKyaNendaiMultiple;
	}
	/**
	 * @param schKyaNendaiMultiple 設定する schKyaNendaiMultiple
	 */
	public void setSchKyaNendaiMultiple(String[] schKyaNendaiMultiple) {
		this.schKyaNendaiMultiple = schKyaNendaiMultiple;
	}
	/**
	 * @return schKyaSexMultiple
	 */
	public String[] getSchKyaSexMultiple() {
		return schKyaSexMultiple;
	}
	/**
	 * @param schKyaSexMultiple 設定する schKyaSexMultiple
	 */
	public void setSchKyaSexMultiple(String[] schKyaSexMultiple) {
		this.schKyaSexMultiple = schKyaSexMultiple;
	}
	/**
	 * @return schKyaSyokugyoCdMultiple
	 */
	public String[] getSchKyaSyokugyoCdMultiple() {
		return schKyaSyokugyoCdMultiple;
	}
	/**
	 * @param schKyaSyokugyoCdMultiple 設定する schKyaSyokugyoCdMultiple
	 */
	public void setSchKyaSyokugyoCdMultiple(String[] schKyaSyokugyoCdMultiple) {
		this.schKyaSyokugyoCdMultiple = schKyaSyokugyoCdMultiple;
	}
	/**
	 * @return schMakKbnMultiple
	 */
	public String[] getSchMakKbnMultiple() {
		return schMakKbnMultiple;
	}
	/**
	 * @param schMakKbnMultiple 設定する schMakKbnMultiple
	 */
	public void setSchMakKbnMultiple(String[] schMakKbnMultiple) {
		this.schMakKbnMultiple = schMakKbnMultiple;
	}
	/**
	 * @return schKaiinFlg
	 */
	public boolean isSchKaiinFlg() {
		return schKaiinFlg;
	}
	/**
	 * @param schKaiinFlg セットする schKaiinFlg
	 */
	public void setSchKaiinFlg(boolean schKaiinFlg) {
		this.schKaiinFlg = schKaiinFlg;
	}

	public String getSchBirthdayMM() {
		return schBirthdayMM;
	}
	public void setSchBirthdayMM(String schBirthdayMM) {
		this.schBirthdayMM = schBirthdayMM;
	}

	public String getSchSalesTermSta() {
		return schSalesTermSta;
	}
	public void setSchSalesTermSta(String schSalesTermSta) {
		this.schSalesTermSta = schSalesTermSta;
	}

	public String getSchSalesTermEnd() {
		return schSalesTermEnd;
	}
	public void setSchSalesTermEnd(String schSalesTermEnd) {
		this.schSalesTermEnd = schSalesTermEnd;
	}

	public Integer getSchSalesTotalSta() {
		return schSalesTotalSta;
	}
	public void setSchSalesTotalSta(Integer schSalesTotalSta) {
		this.schSalesTotalSta = schSalesTotalSta;
	}

	public Integer getSchSalesTotalEnd() {
		return schSalesTotalEnd;
	}
	public void setSchSalesTotalEnd(Integer schSalesTotalEnd) {
		this.schSalesTotalEnd = schSalesTotalEnd;
	}

	public String getSchGoodsId() {
		return schGoodsId;
	}
	public void setSchGoodsId(String schGoodsId) {
		this.schGoodsId = schGoodsId;
	}

	public Integer getSchKokyakuOfficeCd() {
		return schKokyakuOfficeCd;
	}
	public void setSchKokyakuOfficeCd(Integer schKokyakuOfficeCd) {
		this.schKokyakuOfficeCd = schKokyakuOfficeCd;
	}
	/**
	 * @param schKyaDouki セットする schKyaDouki
	 */
	public void setSchKyaDouki(String schKyaDouki) {
		this.schKyaDouki = schKyaDouki;
	}
	/**
	 * @return schKyaDouki
	 */
	public String getSchKyaDouki() {
		return schKyaDouki;
	}
	/**
	 * @param liveMembersFlg セットする liveMembersFlg
	 */
	public void setLiveMembersFlg(boolean liveMembersFlg) {
		this.liveMembersFlg = liveMembersFlg;
	}
	/**
	 * @return liveMembersFlg
	 */
	public boolean isLiveMembersFlg() {
		return liveMembersFlg;
	}
	/**
	 * @param schCourseTicketsFlg セットする schCourseTicketsFlg
	 */
	public void setSchCourseTicketsFlg(boolean schCourseTicketsFlg) {
		this.schCourseTicketsFlg = schCourseTicketsFlg;
	}
	/**
	 * @return schCourseTicketsFlg
	 */
	public boolean isSchCourseTicketsFlg() {
		return schCourseTicketsFlg;
	}
	/**
	 * @param schCourseTicketsMultiFlg セットする schCourseTicketsMultiFlg
	 */
	public void setSchCourseTicketsMultiFlg(boolean schCourseTicketsMultiFlg) {
		this.schCourseTicketsMultiFlg = schCourseTicketsMultiFlg;
	}
	/**
	 * @return schCourseTicketsMultiFlg
	 */
	public boolean isSchCourseTicketsMultiFlg() {
		return schCourseTicketsMultiFlg;
	}
	/**
	 * @param schCourseTicketsLimit セットする schCourseTicketsLimit
	 */
	public void setSchCourseTicketsLimit(Integer schCourseTicketsLimit) {
		this.schCourseTicketsLimit = schCourseTicketsLimit;
	}
	/**
	 * @return schCourseTicketsLimit
	 */
	public Integer getSchCourseTicketsLimit() {
		return schCourseTicketsLimit;
	}
	/**
	 * @param schCourseTicketsRemnantCount セットする schCourseTicketsRemnantCount
	 */
	public void setSchCourseTicketsRemnantCount(
			Integer schCourseTicketsRemnantCount) {
		this.schCourseTicketsRemnantCount = schCourseTicketsRemnantCount;
	}
	/**
	 * @return schCourseTicketsRemnantCount
	 */
	public Integer getSchCourseTicketsRemnantCount() {
		return schCourseTicketsRemnantCount;
	}
	/**
	 * @param schChargeTicketsFlg セットする schChargeTicketsFlg
	 */
	public void setSchChargeTicketsFlg(boolean schChargeTicketsFlg) {
		this.schChargeTicketsFlg = schChargeTicketsFlg;
	}
	/**
	 * @return schChargeTicketsFlg
	 */
	public boolean isSchChargeTicketsFlg() {
		return schChargeTicketsFlg;
	}
	/**
	 * @param schChargeTicketsMultiFlg セットする schChargeTicketsMultiFlg
	 */
	public void setSchChargeTicketsMultiFlg(boolean schChargeTicketsMultiFlg) {
		this.schChargeTicketsMultiFlg = schChargeTicketsMultiFlg;
	}
	/**
	 * @return schChargeTicketsMultiFlg
	 */
	public boolean isSchChargeTicketsMultiFlg() {
		return schChargeTicketsMultiFlg;
	}
	/**
	 * @param schChargeTicketsLimit セットする schChargeTicketsLimit
	 */
	public void setSchChargeTicketsLimit(Integer schChargeTicketsLimit) {
		this.schChargeTicketsLimit = schChargeTicketsLimit;
	}
	/**
	 * @return schChargeTicketsLimit
	 */
	public Integer getSchChargeTicketsLimit() {
		return schChargeTicketsLimit;
	}
	/**
	 * @return schKyaDoukiGroup
	 */
	public String getSchKyaDoukiGroup() {
		return schKyaDoukiGroup;
	}
	/**
	 * @param schKyaDoukiGroup セットする schKyaDoukiGroup
	 */
	public void setSchKyaDoukiGroup(String schKyaDoukiGroup) {
		this.schKyaDoukiGroup = schKyaDoukiGroup;
	}
	/**
	 * @return schGoodsGroupId
	 */
	public String getSchGoodsGroupId() {
		return schGoodsGroupId;
	}
	/**
	 * @param schGoodsGroupId セットする schGoodsGroupId
	 */
	public void setSchGoodsGroupId(String schGoodsGroupId) {
		this.schGoodsGroupId = schGoodsGroupId;
	}
	/**
	 * @return schOfficeMapCd
	 */
	public String getSchOfficeMapCd() {
		return schOfficeMapCd;
	}
	/**
	 * @param schOfficeMapCd セットする schOfficeMapCd
	 */
	public void setSchOfficeMapCd(String schOfficeMapCd) {
		this.schOfficeMapCd = schOfficeMapCd;
	}

	/**
	 * 限定検索設定を取得する
	 * @return 限定検索設定が有効の場合は true
	 */
	public boolean isLimitedDisplayKokyaku1() {return limitedDisplayKokyaku1;}

	/**
	 * 限定検索設定を設定する
	 * @param limitedDisplayKokyaku1 限定検索設定
	 */
	public void setLimitedDisplayKokyaku1(boolean limitedDisplayKokyaku1) {this.limitedDisplayKokyaku1 = limitedDisplayKokyaku1;}

	/**
	 * 販促ユーザーＩＤを取得する
	 * @return 販促ユーザーＩＤ
	 */
	public String getHansokuUserId() {return hansokuUserId;}

	/**
	 * 販促ユーザーＩＤを設定する
	 * @param hansokuUserId 販促ユーザーＩＤ
	 */
	public void setHansokuUserId(String hansokuUserId) {this.hansokuUserId = hansokuUserId;}

	public String getSchKyaBikou() {
		return schKyaBikou;
	}
	public void setSchKyaBikou(String schKyaBikou) {
		this.schKyaBikou = schKyaBikou;
	}
	public boolean isMemberRankEnableFlg() {
		return memberRankEnableFlg;
	}
	public void setMemberRankEnableFlg(boolean memberRankEnableFlg) {
		this.memberRankEnableFlg = memberRankEnableFlg;
	}
	public Integer getMemberRankCd() {
		return memberRankCd;
	}
	public void setMemberRankCd(Integer memberRankCd) {
		this.memberRankCd = memberRankCd;
	}
	public boolean isMemberRankUnsetFlg() {
		return memberRankUnsetFlg;
	}
	public void setMemberRankUnsetFlg(boolean memberRankUnsetFlg) {
		this.memberRankUnsetFlg = memberRankUnsetFlg;
	}
	public boolean isMemberRankNoticeFlg() {
		return memberRankNoticeFlg;
	}
	public void setMemberRankNoticeFlg(boolean memberRankNoticeFlg) {
		this.memberRankNoticeFlg = memberRankNoticeFlg;
	}
	public Integer getMemberRankLimitOverDay() {
		return memberRankLimitOverDay;
	}
	public void setMemberRankLimitOverDay(Integer memberRankLimitOverDay) {
		this.memberRankLimitOverDay = memberRankLimitOverDay;
	}
	public String getPatientRegistrationCardNumber() {
		return patientRegistrationCardNumber;
	}
	public void setPatientRegistrationCardNumber(String patientRegistrationCardNumber) {
		this.patientRegistrationCardNumber = patientRegistrationCardNumber;
	}


}
