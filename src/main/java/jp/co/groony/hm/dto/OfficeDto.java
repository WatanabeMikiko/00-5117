/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 営業所テーブル
 *
 * @author h.ikemoto
 *
 */
@Bean(table="office")
public class OfficeDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 669244994755245280L;

/*----------------------------------------------*/
/* DB項目										*/
/*----------------------------------------------*/
	/**
	 * 営業所コード
	 */
	private Integer officeCd;

	/**
	 * 会社コード
	 */
	private int companyCd;

	/**
	 * 業種コード
	 */
	private String ofBusType;

	/**
	 * 営業所名
	 */
	private String ofName;

	/**
	 * 店舗名略称
	 */
	private String ofNameShort;

	/**
	 * フリガナ
	 */
	private String ofKname;

	/**
	 * 頭文字
	 */
	private String ofKashira;

	/**
	 * 郵便番号１
	 */
	private String ofPostNo1;

	/**
	 * 都道府県コード
	 */
	private String ofAddCd;

	/**
	 * 住所１
	 */
	private String ofAddress1;

	/**
	 * 住所２
	 */
	private String ofAddress2;

	/**
	 * 電話番号１
	 */
	private String ofTel1;

	/**
	 * メールアドレス
	 */
	private String ofMail;

	/**
	 * 備考
	 */
	private String ofBikou;

	/**
	 * 登録ユーザ
	 */
	private String regUser;

	/**
	 * 登録日付
	 */
	private Timestamp regDate;

	/**
	 * 更新ユーザ
	 */
	private String updUser;

	/**
	 * 更新日付
	 */
	private Timestamp timestamp;

	/**
	 * 住所３
	 */
	private String ofAddress3;

	/**
	 * 郵便番号２
	 */
	private String ofPostNo2;

	/**
	 * 電話番号２
	 */
	private String ofTel2;

	/**
	 * 電話番号３
	 */
	private String ofTel3;

	/**
	 * FAX番号１
	 */
	private String ofFax1;

	/**
	 * FAX番号２
	 */
	private String ofFax2;

	/**
	 * FAX番号３
	 */
	private String ofFax3;

	/**
	 * 店舗サイトURL
	 */
	private String ofSiteUrl;

	/**
	 * 住所
	 */
	private String ofAddress;

	/**
	 * 住所
	 */
	private String ofAddressShort;

	/**
	 * 住所（先頭２０文字まで）
	 */
	private String ofShortAddress;

	/**
	 * 電話番号
	 */
	private String ofTel;

	/**
	 * FAX番号
	 */
	private String ofFax;

	/**
	 * 郵便番号
	 */
	private String ofPostNo;

	/**
	 * アップデートフラグ
	 */
	private boolean updFlg;

	/**
	 * 店舗名（デザイン対応）
	 * @author shimajiri;2010/08/06
	 */
	private String officeLeft;

	/**
	 * 店舗名（デザイン対応）
	 * @author shimajiri;2010/08/06
	 */
	private String officeRight;

	/**
	 * ポス端末台数（店舗ごと）
	 * @author shimajiri:2010/12/03
	 */
	private  Integer ptCnt;

	/**
	 * 追加フラグ
	 * @author shimajiri;2010/08/06
	 */
	private boolean addFlg;

	/**
	 * POS端末有り
	 */
	private boolean ofUsePosTerm;

	/**
	 * ECサイト有り
	 */
	private boolean ofUseEcSite;

	/**
	 * ポイントシステム
	 */
	private boolean psmPointActive;

	/**
	 * ポイント付与方法
	 */
	private String psmPointTarget;

	/**
	 * 初回来店動機入力設定
	 */
	private boolean psmRaitenDouki;

	/**
	 * 店舗ロゴ
	 */
	private String officeLogoImage;

	/**
	 * 表示順
	 */
	private Integer ofSortNo;

	/**
	 * LiveMembers商品価格表示区分(0:税込 1:税抜)
	 */
	private String lmGoodsDispTaxKbn;

	/**
	 * 他社レセコン連携 会社、店舗の識別子（csv格納フォルダ名）
	 */
	private String outsideRezeptCsvDir;

	/**
	 * 他社レセコン連携 csvZIPパスワード
	 */
	private String outsideRezeptCsvPass;


	//以下、DB項目以外

	/**
	 * ステップ項目別ステップメール登録数
	 */
	private Integer stemMailRegCount;

	/**
	 * 表示用店舗名
	 * 略称有り：略称表示/略称無し：店舗名表示
	 */
	private String ofNameDisp;

	/**
	 * 営業所名（短縮）
	 */
	private String ofNameSubstr;

	/**
	 * 所属店舗フラグ
	 */
	private boolean komFlg;

	/**
	 * 所属店舗の変更可フラグ
	 * true 変更不可
	 */
	private boolean komDisableFlg;

	/* Add start n.shinki 日本ビューティ対応 */
	/**
	 * 出力用店舗コード
	 */
	private Integer outputOfficeCd;
	/* Add end n.shinki 日本ビューティ対応 */

	/**
	 * 端末上限数
	 */
	private Integer serviceAccount;

	/**
	 * オフィスバナー
	 */
	private String officeBanner;
	/**
	 * エリア名
	 */
	private String areaName;
	/**
	 * 店舗位置情報
	 */
	private String syoukaiMapUrl;
	/**
	 * 予約可能数
	 */
	private Integer possibleCount;

	/**
	 * true 選択
	 */
	private boolean selectedFlg;

	/**
	 * 会社名
	 */
	private String coSyaMei;
	/**
	 * 他社レセコン名
	 */
	private String rezeptName;
	/**
	 * 他社レセコン連携 顧客連携データファイル数
	 */
	private int rezeptKokyakuFileCnt;

	/**
	 * ダイナミックタスクのID
	 */
	private Integer dtaskId;

	/**
	 * ダイナミックタスクのID
	 */
	private Integer dtaskId2;

	/**
	 * 他社レセコン連携 未連携顧客数
	 */
	private int noLinkKokyakuCnt;

	/**
	 * 新規予約フォームフラグ（true：有効、false：無効）
	 */
	private boolean newReservationFormFlg;

	/**
	 * @author shimajiri;2010/08/06
	 * @return addFlg
	 */
	public boolean isAddFlg() {
		return addFlg;
	}

	/**
	 * @author shimajiri;2010/08/06
	 * @param addFlg 設定する addFlg
	 */
	public void setAddFlg(boolean addFlg) {
		this.addFlg = addFlg;
	}

	/**
	 * Live Member URL
	 */
	private String liveMemberUrl;

	public OfficeDto clone() {
		OfficeDto dto = new OfficeDto();

    	//営業所コード
    	dto.setOfficeCd(this.officeCd);
    	//会社コード
    	dto.setCompanyCd(this.companyCd);
    	//営業所名
    	dto.setOfName(this.ofName);
    	//業種名
    	dto.setOfBusType(this.ofBusType);
    	//フリガナ
    	dto.setOfKname(this.ofKname);
    	//頭文字
    	dto.setOfKashira(this.ofKashira);
    	//郵便番号１
    	dto.setOfPostNo1(this.ofPostNo1);
    	//都道府県コード
    	dto.setOfAddCd(this.ofAddCd);
    	//住所１
    	dto.setOfAddress1(this.ofAddress1);
    	//住所２
    	dto.setOfAddress2(this.ofAddress2);
    	//電話番号１
    	dto.setOfTel1(this.ofTel1);
    	//メールアドレス
    	dto.setOfMail(this.ofMail);
    	//備考
    	dto.setOfBikou(this.ofBikou);
    	//登録ユーザ
    	dto.setRegUser(this.regUser);
    	//登録日付
    	dto.setRegDate(this.regDate);
    	//更新ユーザ
    	dto.setUpdUser(this.updUser);
    	//更新日付
    	dto.setTimestamp(this.timestamp);
    	//住所３
    	dto.setOfAddress3(this.ofAddress3);
    	//郵便番号２
    	dto.setOfPostNo2(this.ofPostNo2);
    	//電話番号２
    	dto.setOfTel2(this.ofTel2);
    	//電話番号３
    	dto.setOfTel3(this.ofTel3);
    	//FAX番号１
    	dto.setOfFax1(this.ofFax1);
    	//FAX番号２
    	dto.setOfFax2(this.ofFax2);
    	//FAX番号３
    	dto.setOfFax3(this.ofFax3);
    	//店舗サイトURL
    	dto.setOfSiteUrl(this.ofSiteUrl);
    	//住所
    	dto.setOfAddress(this.ofAddress);
    	//住所（先頭２０文字まで）
    	dto.setOfShortAddress(this.ofShortAddress);
    	//電話番号
    	dto.setOfTel(this.ofTel);
    	//FAX番号
    	dto.setOfFax(this.ofFax);
    	//郵便番号
    	dto.setOfPostNo(this.ofPostNo);
    	// 店舗ロゴ
    	dto.setOfficeLogoImage(this.officeLogoImage);
    	// 営業署名（短縮）
    	dto.setOfNameSubstr(this.ofNameSubstr);
    	// 店舗略称
    	dto.setOfNameShort(this.ofNameShort);
    	// 表示順
    	dto.setOfSortNo(this.ofSortNo);
    	// LiveMembers商品価格表示区分
    	dto.setLmGoodsDispTaxKbn(lmGoodsDispTaxKbn);
    	// 表示用店舗名
    	dto.setOfNameDisp(this.ofNameDisp);
    	//所属店舗フラグ
    	dto.setKomFlg(this.isKomFlg());
    	/* Add start n.shinki 日本ビューティ対応 */
    	//出力用店舗コード
    	dto.setOutputOfficeCd(this.outputOfficeCd);
    	/* Add end n.shinki 日本ビューティ対応 */

		return dto;
	}

	/**
	 * システム設定
	 */
	public void setSysInfo(String regUser, Timestamp regDate, String updUser, Timestamp timestamp){

		//登録者
		if(null != regUser){
			this.regUser = regUser;
		}
		//登録日付
		if(null != regDate){
			this.regDate = regDate;
		}
		//更新者
		if(null != updUser){
			this.updUser = updUser;
		}
		//更新日付
		if(null != timestamp){
			this.timestamp = timestamp;
		}
	}

	/**
	 * @return officeCd
	 */
	@Column("office_cd")
	public Integer getOfficeCd() {
		return officeCd;
	}

	/**
	 * @param officeCd 設定する officeCd
	 */
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	/**
	 * @return companyCd
	 */
	@Column("company_cd")
	public int getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd 設定する companyCd
	 */
	public void setCompanyCd(int companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return ofName
	 */
	@Column("of_name")
	public String getOfName() {
		return ofName;
	}

	/**
	 * @param ofName 設定する ofName
	 */
	public void setOfName(String ofName) {
		this.ofName = ofName;
	}

	/**
	 * @return ofKname
	 */
	@Column("of_kname")
	public String getOfKname() {
		return ofKname;
	}

	/**
	 * @param ofKname 設定する ofKname
	 */
	public void setOfKname(String ofKname) {
		this.ofKname = ofKname;
	}

	/**
	 * @return ofKashira
	 */
	@Column("of_kashira")
	public String getOfKashira() {
		return ofKashira;
	}

	/**
	 * @param ofKashira 設定する ofKashira
	 */
	public void setOfKashira(String ofKashira) {
		this.ofKashira = ofKashira;
	}

	/**
	 * @return ofPostNo1
	 */
	@Column("of_post_no1")
	public String getOfPostNo1() {
		return ofPostNo1;
	}

	/**
	 * @param ofPostNo1 設定する ofPostNo1
	 */
	public void setOfPostNo1(String ofPostNo1) {
		this.ofPostNo1 = ofPostNo1;
	}

	/**
	 * @return ofAddCd
	 */
	@Column("of_add_cd")
	public String getOfAddCd() {
		return ofAddCd;
	}

	/**
	 * @param ofAddCd 設定する ofAddCd
	 */
	public void setOfAddCd(String ofAddCd) {
		this.ofAddCd = ofAddCd;
	}

	/**
	 * @return ofAddress1
	 */
	@Column("of_address1")
	public String getOfAddress1() {
		return ofAddress1;
	}

	/**
	 * @param ofAddress1 設定する ofAddress1
	 */
	public void setOfAddress1(String ofAddress1) {
		this.ofAddress1 = ofAddress1;
	}

	/**
	 * @return ofAddress2
	 */
	@Column("of_address2")
	public String getOfAddress2() {
		return ofAddress2;
	}

	/**
	 * @param ofAddress2 設定する ofAddress2
	 */
	public void setOfAddress2(String ofAddress2) {
		this.ofAddress2 = ofAddress2;
	}

	/**
	 * @return ofTel1
	 */
	@Column("of_tel1")
	public String getOfTel1() {
		return ofTel1;
	}

	/**
	 * @param ofTel1 設定する ofTel1
	 */
	public void setOfTel1(String ofTel1) {
		this.ofTel1 = ofTel1;
	}

	/**
	 * @return ofMail
	 */
	@Column("of_mail")
	public String getOfMail() {
		return ofMail;
	}

	/**
	 * @param ofMail 設定する ofMail
	 */
	public void setOfMail(String ofMail) {
		this.ofMail = ofMail;
	}

	/**
	 * @return ofBikou
	 */
	@Column("of_bikou")
	public String getOfBikou() {
		return ofBikou;
	}

	/**
	 * @param ofBikou 設定する ofBikou
	 */
	public void setOfBikou(String ofBikou) {
		this.ofBikou = ofBikou;
	}

	/**
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @param regUser 設定する regUser
	 */
	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}

	/**
	 * @return regDate
	 */
	@Column("reg_date")
	public Timestamp getRegDate() {
		return regDate;
	}

	/**
	 * @param regDate 設定する regDate
	 */
	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}

	/**
	 * @return updUser
	 */
	@Column("upd_user")
	public String getUpdUser() {
		return updUser;
	}

	/**
	 * @param updUser 設定する updUser
	 */
	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}


	/**
	 * @return timestamp
	 */
	@Column("upd_date")
	public Timestamp getTimestamp() {
		return timestamp;
	}

	/**
	 * @param timestamp 設定する timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * @return ofAddress3
	 */
	@Column("of_address3")
	public String getOfAddress3() {
		return ofAddress3;
	}

	/**
	 * @param ofAddress3 設定する ofAddress3
	 */
	public void setOfAddress3(String ofAddress3) {
		this.ofAddress3 = ofAddress3;
	}

	/**
	 * @return ofPostNo2
	 */
	@Column("of_post_no2")
	public String getOfPostNo2() {
		return ofPostNo2;
	}

	/**
	 * @param ofPostNo2 設定する ofPostNo2
	 */
	public void setOfPostNo2(String ofPostNo2) {
		this.ofPostNo2 = ofPostNo2;
	}

	/**
	 * @return ofTel2
	 */
	@Column("of_tel2")
	public String getOfTel2() {
		return ofTel2;
	}

	/**
	 * @param ofTel2 設定する ofTel2
	 */
	public void setOfTel2(String ofTel2) {
		this.ofTel2 = ofTel2;
	}

	/**
	 * @return ofTel3
	 */
	@Column("of_tel3")
	public String getOfTel3() {
		return ofTel3;
	}

	/**
	 * @param ofTel3 設定する ofTel3
	 */
	public void setOfTel3(String ofTel3) {
		this.ofTel3 = ofTel3;
	}

	/**
	 * @return ofFax1
	 */
	@Column("of_fax1")
	public String getOfFax1() {
		return ofFax1;
	}

	/**
	 * @param ofFax1 設定する ofFax1
	 */
	public void setOfFax1(String ofFax1) {
		this.ofFax1 = ofFax1;
	}

	/**
	 * @return ofFax2
	 */
	@Column("of_fax2")
	public String getOfFax2() {
		return ofFax2;
	}

	/**
	 * @param ofFax2 設定する ofFax2
	 */
	public void setOfFax2(String ofFax2) {
		this.ofFax2 = ofFax2;
	}

	/**
	 * @return ofFax3
	 */
	@Column("of_fax3")
	public String getOfFax3() {
		return ofFax3;
	}

	/**
	 * @param ofFax3 設定する ofFax3
	 */
	public void setOfFax3(String ofFax3) {
		this.ofFax3 = ofFax3;
	}

	/**
	 * @return ofSiteUrl
	 */
	@Column("of_site_url")
	public String getOfSiteUrl() {
		return ofSiteUrl;
	}

	/**
	 * @param ofSiteUrl 設定する ofSiteUrl
	 */
	public void setOfSiteUrl(String ofSiteUrl) {
		this.ofSiteUrl = ofSiteUrl;
	}

	/**
	 * @return ofAddress
	 */
	public String getOfAddress() {
		return ofAddress;
	}

	/**
	 * @param ofAddress 設定する ofAddress
	 */
	public void setOfAddress(String ofAddress) {
		this.ofAddress = ofAddress;
	}

	/**
	 * @return ofFax
	 */
	public String getOfFax() {
		return ofFax;
	}

	/**
	 * @param ofFax 設定する ofFax
	 */
	public void setOfFax(String ofFax) {
		this.ofFax = ofFax;
	}

	/**
	 * @return ofShortAddress
	 */
	public String getOfShortAddress() {
		return ofShortAddress;
	}

	/**
	 * @param ofShortAddress 設定する ofShortAddress
	 */
	public void setOfShortAddress(String ofShortAddress) {
		this.ofShortAddress = ofShortAddress;
	}

	/**
	 * @return ofTel
	 */
	public String getOfTel() {
		return ofTel;
	}

	/**
	 * @param ofTel 設定する ofTel
	 */
	public void setOfTel(String ofTel) {
		this.ofTel = ofTel;
	}

	/**
	 * @return ofPostNo
	 */
	public String getOfPostNo() {
		return ofPostNo;
	}

	/**
	 * @param ofPostNo 設定する ofPostNo
	 */
	public void setOfPostNo(String ofPostNo) {
		this.ofPostNo = ofPostNo;
	}

	/**
	 * @return ofNameShort
	 */
	@Column("of_s_name")
	public String getOfNameShort() {
		return ofNameShort;
	}

	/**
	 * @param ofNameShort 設定する ofNameShort
	 */
	public void setOfNameShort(String ofNameShort) {
		this.ofNameShort = ofNameShort;
	}

	/**
	 * @return ofNameSubstr
	 */
	public String getOfNameSubstr() {
		return ofNameSubstr;
	}

	/**
	 * @param ofNameSubstr 設定する ofNameSubstr
	 */
	public void setOfNameSubstr(String ofNameSubstr) {
		this.ofNameSubstr = ofNameSubstr;
	}

	/**
	 * @return ofAddressShort
	 */
	public String getOfAddressShort() {
		return ofAddressShort;
	}

	/**
	 * @param ofAddressShort 設定する ofAddressShort
	 */
	public void setOfAddressShort(String ofAddressShort) {
		this.ofAddressShort = ofAddressShort;
	}

	/**
	 *
	 * @return ofGyousyuCd
	 */
	@Column("of_bus_type")
	public String getOfBusType() {
		return ofBusType;
	}

	/**
	 *
	 * @param ofGyousyuCd 設定する
	 */
	public void setOfBusType(String ofBusType) {
		this.ofBusType = ofBusType;
	}

	/**
	 * @return updFlg
	 */
	public boolean isUpdFlg() {
		return updFlg;
	}

	/**
	 * @param updFlg 設定する updFlg
	 */
	public void setUpdFlg(boolean updFlg) {
		this.updFlg = updFlg;
	}

	/**
	 * @author shimajiri;2010/08/06
	 * @return officeLeft
	 */
	public String getOfficeLeft() {
		return officeLeft;
	}

	/**
	 * @author shimajiri;2010/08/06
	 * @param officeLeft 設定する officeLeft
	 */
	public void setOfficeLeft(String officeLeft) {
		this.officeLeft = officeLeft;
	}

	/**
	 * @author shimajiri;2010/08/06
	 * @return officeRight
	 */
	public String getOfficeRight() {
		return officeRight;
	}

	/**
	 * @author shimajiri;2010/08/06
	 * @param officeRight 設定する officeRight
	 */
	public void setOfficeRight(String officeRight) {
		this.officeRight = officeRight;
	}


	/**
	 * @author shimajiri;2010/12/03
	 * @return ptCnt
	 */
	public Integer getPtCnt() {
		return ptCnt;
	}

	/**
	 * @author shimajiri;2010/12/03
	 * @param ptCnt セットする ptCnt
	 */
	public void setPtCnt(Integer ptCnt) {
		this.ptCnt = ptCnt;
	}

	/**
	 * @return ofUsePosTerm
	 */
	public boolean isOfUsePosTerm() {
		return ofUsePosTerm;
	}

	/**
	 * @param ofUsePosTerm セットする ofUsePosTerm
	 */
	public void setOfUsePosTerm(boolean ofUsePosTerm) {
		this.ofUsePosTerm = ofUsePosTerm;
	}

	/**
	 * @return ofUseEcSite
	 */
	public boolean isOfUseEcSite() {
		return ofUseEcSite;
	}

	/**
	 * @param ofUseEcSite セットする ofUseEcSite
	 */
	public void setOfUseEcSite(boolean ofUseEcSite) {
		this.ofUseEcSite = ofUseEcSite;
	}

	/**
	 * @return psmPointActive
	 */
	@Column("psm_point_active")
	public boolean isPsmPointActive() {
		return psmPointActive;
	}

	/**
	 * @param psmPointActive セットする psmPointActive
	 */
	public void setPsmPointActive(boolean psmPointActive) {
		this.psmPointActive = psmPointActive;
	}

	/**
	 * @return psmPointTarget
	 */
	@Column("psm_point_target")
	public String getPsmPointTarget() {
		return psmPointTarget;
	}

	/**
	 * @param psmPointTarget セットする psmPointTarget
	 */
	public void setPsmPointTarget(String psmPointTarget) {
		this.psmPointTarget = psmPointTarget;
	}

	/**
	 * @return officeLogoImage
	 */
	@Column("of_logo_image")
	public String getOfficeLogoImage() {
		return officeLogoImage;
	}

	/**
	 * @param officeLogoImage セットする officeLogoImage
	 */
	public void setOfficeLogoImage(String officeLogoImage) {
		this.officeLogoImage = officeLogoImage;
	}

	/**
	 * @return ofSortNo
	 */
	@Column("of_sort_no")
	public Integer getOfSortNo() {
		return ofSortNo;
	}

	/**
	 * @param ofSortNo セットする ofSortNo
	 */
	public void setOfSortNo(Integer ofSortNo) {
		this.ofSortNo = ofSortNo;
	}

	/**
	 * @return stemMailRegCount
	 */
	public Integer getStemMailRegCount() {
		return stemMailRegCount;
	}

	/**
	 * @param stemMailRegCount セットする stemMailRegCount
	 */
	public void setStemMailRegCount(Integer stemMailRegCount) {
		this.stemMailRegCount = stemMailRegCount;
	}

	/**
	 * @return ofNameDisp
	 */
	@Column("of_name_disp")
	public String getOfNameDisp() {
		return ofNameDisp;
	}

	/**
	 * @param ofNameDisp セットする ofNameDisp
	 */
	public void setOfNameDisp(String ofNameDisp) {
		this.ofNameDisp = ofNameDisp;
	}

	/**
	 * @param komFlg セットする komFlg
	 */
	public void setKomFlg(boolean komFlg) {
		this.komFlg = komFlg;
	}

	/**
	 * @return komFlg
	 */
	public boolean isKomFlg() {
		return komFlg;
	}

	/* Add start n.shinki 日本ビューティ対応 */
	/**
	 * @return outputOfficeCd
	 */
	@Column("output_office_cd")
	public Integer getOutputOfficeCd() {
		return outputOfficeCd;
	}

	/**
	 * @param officeCd 設定する officeCd
	 */
	public void setOutputOfficeCd(Integer outputOfficeCd) {
		this.outputOfficeCd = outputOfficeCd;
	}
	/* Add end n.shinki 日本ビューティ対応 */

	/**
	 * @param psmRaitenDouki セットする psmRaitenDouki
	 */
	@Column("psm_raiten_douki")
	public void setPsmRaitenDouki(boolean psmRaitenDouki) {
		this.psmRaitenDouki = psmRaitenDouki;
	}

	/**
	 * @return psmRaitenDouki
	 */
	public boolean isPsmRaitenDouki() {
		return psmRaitenDouki;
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

	public Integer getServiceAccount() {
		return serviceAccount;
	}

	public void setServiceAccount(Integer serviceAccount) {
		this.serviceAccount = serviceAccount;
	}

	/**
	 * @return komDisableFlg
	 */
	public boolean isKomDisableFlg() {
		return komDisableFlg;
	}

	/**
	 * @param komDisableFlg セットする komDisableFlg
	 */
	public void setKomDisableFlg(boolean komDisableFlg) {
		this.komDisableFlg = komDisableFlg;
	}

	@Column("office_banner")
	public String getOfficeBanner() {
		return officeBanner;
	}

	public void setOfficeBanner(String officeBanner) {
		this.officeBanner = officeBanner;
	}

	public String getAreaName() {
		return areaName;
	}

	public void setAreaName(String areaName) {
		this.areaName = areaName;
	}

	public String getSyoukaiMapUrl() {
		return syoukaiMapUrl;
	}

	public void setSyoukaiMapUrl(String syoukaiMapUrl) {
		this.syoukaiMapUrl = syoukaiMapUrl;
	}

	public String getLiveMemberUrl() {
		return liveMemberUrl;
	}

	public void setLiveMemberUrl(String liveMemberUrl) {
		this.liveMemberUrl = liveMemberUrl;
	}

	public Integer getPossibleCount() {
		return possibleCount;
	}

	public void setPossibleCount(Integer possibleCount) {
		this.possibleCount = possibleCount;
	}

	public boolean isSelectedFlg() {
		return selectedFlg;
	}

	public void setSelectedFlg(boolean selectedFlg) {
		this.selectedFlg = selectedFlg;
	}

	public String getOutsideRezeptCsvDir() {
		return outsideRezeptCsvDir;
	}

	public void setOutsideRezeptCsvDir(String outsideRezeptCsvDir) {
		this.outsideRezeptCsvDir = outsideRezeptCsvDir;
	}

	public String getOutsideRezeptCsvPass() {
		return outsideRezeptCsvPass;
	}

	public void setOutsideRezeptCsvPass(String outsideRezeptCsvPass) {
		this.outsideRezeptCsvPass = outsideRezeptCsvPass;
	}

	public String getCoSyaMei() {
		return coSyaMei;
	}

	public void setCoSyaMei(String coSyaMei) {
		this.coSyaMei = coSyaMei;
	}

	public String getRezeptName() {
		return rezeptName;
	}

	public void setRezeptName(String rezeptName) {
		this.rezeptName = rezeptName;
	}

	public int getRezeptKokyakuFileCnt() {
		return rezeptKokyakuFileCnt;
	}

	public void setRezeptKokyakuFileCnt(int rezeptKokyakuFileCnt) {
		this.rezeptKokyakuFileCnt = rezeptKokyakuFileCnt;
	}

	public Integer getDtaskId() {
		return dtaskId;
	}

	public void setDtaskId(Integer dtaskId) {
		this.dtaskId = dtaskId;
	}

	public Integer getDtaskId2() {
		return dtaskId2;
	}

	public void setDtaskId2(Integer dtaskId2) {
		this.dtaskId2 = dtaskId2;
	}

	public int getNoLinkKokyakuCnt() {
		return noLinkKokyakuCnt;
	}

	public void setNoLinkKokyakuCnt(int noLinkKokyakuCnt) {
		this.noLinkKokyakuCnt = noLinkKokyakuCnt;
	}

	public boolean isNewReservationFormFlg() {
		return newReservationFormFlg;
	}

	public void setNewReservationFormFlg(boolean newReservationFormFlg) {
		this.newReservationFormFlg = newReservationFormFlg;
	}


}
