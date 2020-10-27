/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Date;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 簡易登録顧客削除履歴マスタ dto
 * @author m.kayahara
 */
@Bean(table="kokyaku_simple_reg_del_rireki")
public class KokyakuSimpleRegDelRirekiDto implements Serializable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -6631143483373266139L;
		
	/*----------------------------------------------*/
	/* DB項目										*/
	/*----------------------------------------------*/

	/**
	 * 顧客コード
	 */
	private Integer kokyakuCd;

	/**
	 * 会社コード
	 */	
	private Integer companyCd;
	
	/**
	 * 顧客区分
	 */
	private String kyaKbn;
	
	/**
	 * 当社担当コード(販売促進の利用者）
	 */
	private String kyaTantouCd;

	/**
	 * 顧客名
	 */	
	private String kyaName;

	/**
	 * フリガナ
	 */	
	private String kyaFurigana;

	/**
	 * 敬称
	 */
	private String kyaKeisyo;
	
	/**
	 * 性別
	 */	
	private String kyaSex;
	
	/**
	 * 血液型
	 */	
	private String kyaBType;
	
	/**
	 * 郵便番号１
	 */	
	private String kyaPostNo1;
	
	/**
	 * 都道府県コード
	 */	
	private String kyaAddCd;
	
	/**
	 * 住所１
	 */	
	private String kyaAddress1;
	
	/**
	 * 住所２
	 */	
	private String kyaAddress2;
	
	/**
	 * 誕生日（設立日）
	 */	
	private Date kyaBirthday;
	
	/**
	 * 電話番号（市外局番）
	 */	
	private String kyaTel1;
	
	/**
	 * 携帯電話番号（1～3桁）
	 */	
	private String kyaMTel1;
	
	/**
	 * FAX番号１
	 */	
	private String kyaFax1;
	
	/**
	 * ホームページURL
	 */	
	private String kyaHpUrl;
	
	/**
	 * メールアドレス
	 */	
	private String kyaMailAddress;
	
	/**
	 * 会員番号
	 */	
	private String kyaKaiinNo;
	
	/**
	 * 職業コード
	 */	
	private String kyaSyokugyoCd;
	
	/**
	 * 勤務先名
	 */	
	private String kyaKinmuSakiMei;
	
	/**
	 * 部署
	 */	
	private String kyaBsyo;
	
	/**
	 * 役職
	 */	
	private String kyaYakusyoku;
	
	/**
	 * 勤務先住所１
	 */	
	private String kyaKinmuSakiAdd1;
	
	/**
	 * 勤務先電話番号１
	 */	
	private String kyaKinmuSakiTel1;
	
	/**
	 * 備考
	 */	
	private String kyaBikou;
	
	/**
	 * 業種コード
	 */	
	private String kyaGyosyuCd;
	
	/**
	 * 連名1(姓)
	 */	
	private String kyaRenmei1Sei;
	
	/**
	 * 連名2(姓)
	 */	
	private String kyaRenmei2Sei;
	
	/**
	 * 連名3(姓)
	 */		
	private String kyaRenmei3Sei;
	
	/**
	 * 連名4(姓)
	 */			
	private String kyaRenmei4Sei;
	
	/**
	 * 担当者名
	 */	
	private String kyaTanName;
	
	/**
	 * 担当者メールアドレス
	 */	
	private String kyaTanMail;
	
	/**
	 * 担当者電話番号１
	 */	
	private String kyaTanTel1;
	
	/**
	 * 担当者携帯電話番号１
	 */	
	private String kyaTanMTel1;
	
	/**
	 * 担当者年齢
	 */	
	private Integer kyaTanAge;
	
	/**
	 * 担当者性別
	 */	
	private String kyaTanSex;
	
	/**
	 * 担当者役職
	 */	
	private String kyaTanYaku;
	
	/**
	 * 担当者備考
	 */	
	private String kyaTanBikou;
	
	/**
	 * 決裁者名
	 */	
	private String kyaKetName;
	
	/**
	 * 決裁者メールアドレス
	 */
	private String kyaKetMail;
	
	/**
	 * 決裁者電話番号１
	 */
	private String kyaKetTel1;
	
	/**
	 * 決裁者携帯電話番号１
	 */
	private String kyaKetMTel1;
	
	/**
	 * 決裁者年齢
	 */
	private Integer kyaKetAge;
	
	/**
	 * 決裁者性別
	 */
	private String kyaKetSex;
	
	/**
	 * 決裁者役職
	 */
	private String kyaKetYaku;
	
	/**
	 * 決裁者備考
	 */
	private String kyaKetBikou;
	
	/**
	 * 代表者名
	 */
	private String kyaDaiName;
	
	/**
	 * 代表者メールアドレス
	 */
	private String kyaDaiMail;
	
	/**
	 * 代表者電話番号１
	 */
	private String kyaDaiTel1;
	
	/**
	 * 代表者携帯電話番号1
	 */
	private String kyaDaiMTel1;
	
	/**
	 * 代表者性別
	 */
	private String kyaDaiSex;
	
	/**
	 * 代表者役職
	 */
	private String kyaDaiYaku;
	
	/**
	 * 代表者備考
	 */
	private String kyaDaiBikou;
	
	/**
	 * 資本金
	 */
	private String kyaShohon;
	
	/**
	 * 従業員数
	 */
	private String kyaEmp;
	
	/**
	 * 年商
	 */
	private String kyaNensyou;
	
	/**
	 * 最終購入日
	 */
	private Timestamp kyaLastPurchaseDate;
	
	/**
	 * メルマガ購読フラグ
	 */
	private boolean mgFlg;
	
	/**
	 * アンケート対象フラグ
	 */
	private boolean enqFlg;
	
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
	private Timestamp updDate;
	
	/**
	 * 電話番号（市内局番）
	 */
	private String kyaTel2;
	
	/**
	 * 電話番号（加入者番号）
	 */
	private String kyaTel3;
	
	/**
	 * 携帯電話番号（4～7桁）
	 */
	private String kyaMTel2;
	
	/**
	 * 携帯電話番号（8～11桁）
	 */
	private String kyaMTel3;
	
	/**
	 *
	 */	
	private boolean kyaBsyoDmFlg;
	
	/**
	 *
	 */	
	private boolean kyaYakusyokuDmFlg;
	
	/**
	 *
	 */	
	private String dmAddressKbn;
	
	/**
	 *
	 */
	private boolean kyaKinmuSakiDmFlg;
	
	/**
	 *  連名1(名)
	 */	
	private String kyaRenmei1Mei;
	
	/**
	 *  連名2(名)
	 */		
	private String kyaRenmei2Mei;
	
	/**
	 *  連名3(名)
	 */		
	private String kyaRenmei3Mei;
	
	/**
	 *  連名4(名)
	 */			
	private String kyaRenmei4Mei;
	
	/**
	 *  連名4(名)
	 */			
	private String kyaNameSei;
	
	/**
	 * 顧客名（名）
	 */	
	private String kyaNameMei;
	
	/**
	 * 年代
	 */		
	private String kyaNendai;
	
	/**
	 * アドレス区分
	 */	
	private String makKbn;
	
	/**
	 * 住所３
	 */	
	private String kyaAddress3;
	
	/**
	 * 頭文字
	 */	
	private String kyaKashira;
	
	/**
	 * FAX番号２
	 */	
	private String kyaFax2;
	
	/**
	 * FAX番号３
	 */	
	private String kyaFax3;
	
	/**
	 * 郵便番号２
	 */
	private String kyaPostNo2;
	
	/**
	 * 勤務先郵便番号1
	 */
	private String kyaKinmuSakiPost1;
	
	/**
	 * 勤務先郵便番号2
	 */
	private String kyaKinmuSakiPost2;
	
	/**
	 * 勤務先都道府県コード
	 */
	private String kyaKinmuSakiAddCd;
	
	/**
	 * 勤務先住所２
	 */
	private String kyaKinmuSakiAdd2;
	
	/**
	 * 勤務先住所３
	 */
	private String kyaKinmuSakiAdd3;
	
	/**
	 * 勤務先電話番号２
	 */
	private String kyaKinmuSakiTel2;
	
	/**
	 * 勤務先電話番号３
	 */
	private String kyaKinmuSakiTel3;
	
	/**
	 * 担当者電話番号２
	 */
	private String kyaTanTel2;
	
	/**
	 * 担当者電話番号３
	 */
	private String kyaTanTel3;
	
	/**
	 * 担当者携帯電話番号２
	 */
	private String kyaTanMTel2;
	
	/**
	 * 担当者携帯電話番号３
	 */
	private String kyaTanMTel3;
	
	/**
	 * 担当者部署名
	 */
	private String kyaTanBsyo;
	
	/**
	 * 担当者部課名
	 */
	private String kyaTanBuka;
	
	/**
	 * 担当者登録日付
	 */
	private Date kyaTanRegDate;
	
	/**
	 * 決裁者電話番号２
	 */
	private String kyaKetTel2;
	
	/**
	 * 決裁者電話番号３
	 */
	private String kyaKetTel3;
	
	/**
	 * 決裁者携帯電話番号２
	 */
	private String kyaKetMTel2;
	
	/**
	 * 決裁者携帯電話番号３
	 */
	private String kyaKetMTel3;
	
	/**
	 * 決裁者部課名
	 */
	private String kyaKetBuka;
	
	/**
	 * 代表者電話番号２
	 */
	private String kyaDaiTel2;
	
	/**
	 * 代表者電話番号３
	 */
	private String kyaDaiTel3;
	
	/**
	 * 代表者携帯電話番号２
	 */
	private String kyaDaiMTel2;
	
	/**
	 * 代表者携帯電話番号３
	 */
	private String kyaDaiMTel3;
	
	/**
	 * 代表者登録日付
	 */
	private Date kyaDaiRegDate;
	
	/**
	 *
	 */
	private Integer kyaMailGrpCd;
	
	/**
	 * 決裁者部署名
	 */
	private String kyaKetBsyo;
	
	/**
	 * 決裁者登録日付
	 */
	private Date kyaKetRegDate;
	
	/**
	 * 代表者年齢
	 */
	private Integer kyaDaiAge;
	
	/**
	 * 来店回数
	 */
	private Integer kyaVisitCount;
	
	/**
	 * 顧客インポート履歴検索キー
	 */
	private String kirSearchKey;
	
	/**
	 * メール配信エラー回数
	 */
	private Integer kyaMailSendErrorCount;
	
	/**
	 * 顧客担当者名
	 */	
	private String kyaTantouName;
	
	/**
	 * 初期データ不要の場合はNULL(KokyakuDto 未定義)
	 */	
	private Timestamp initKounyuDay;
	
	/**
	 * 累計ポイント
	 */	
	private Integer kyaPoint;
	
	/**
	 * 初期データ不要の場合は0(KokyakuDto 未定義)
	 */		
	private Integer initKounyuCnt;
	
	/**
	 * 客のパスワード
	 */
	private String kyaPass;
	
	/**
	 * 顧客データ格納ディレクトリ名
	 */
	private String kyaStorageFolderName;
	
	/**
	 * 予約メール事前通知日数
	 */		
	private Integer kyaReservationMailDays;
	
	/**
	 * マイ店舗（オフィスコード）
	 */	
	private Integer kyaMyTenpo;
	
	/**
	 * 来店周期
	 */	
	private Integer kyaVisitAvg;
	
	/**
	 * 会員ページ初回ログインフラグ
	 */	
	private boolean kyaKaiinFirstLoginFlg;
	
	/**
	 * 登録元サービス（0:以外、1:ライブメンバーPCサイト）
	 */	
	private String regKbn;
	
	/**
	 * カルテ
	 */	
	private String kyaKarte;
	
	/**
	 * カルテ更新ユーザ
	 */		
	private String kyaKarteUpdUser;
	
	/**
	 * カルテ更新日付
	 */			
	private Timestamp kyaKarteUpdDate;
	
	/**
	 * 顧客年齢
	 */		
	private Integer kyaAge;
	
	/**
	 * 年代による仮の生年月日
	 */	
	private Date kyaTempBirthday;
	
	/**
	 * 検索用電話番号
	 */		
	private String kyaTelSearch;
	
	/**
	 * 公開会員番号
	 */
	private Integer kyaRegOfficeCd;
	
	/**
	 * 公開会員番号
	 */
	private String kyaPublicKaiinNo;
	
	/**
	 * 削除日付
	 */	
	private Timestamp kyaDelDate;

	/**
	 * DM配信フラグ
	 */
	private boolean kyaDmFlg;

	/**
	 * @param kokyakuCd セットする kokyakuCd
	 */
	public void setKokyakuCd(Integer kokyakuCd) {
		this.kokyakuCd = kokyakuCd;
	}

	/**
	 * @return kokyakuCd
	 */
	@Column("kokyaku_cd")
	public Integer getKokyakuCd() {
		return kokyakuCd;
	}

	/**
	 * @param companyCd セットする companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return companyCd
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param kyaKbn セットする kyaKbn
	 */
	public void setKyaKbn(String kyaKbn) {
		this.kyaKbn = kyaKbn;
	}

	/**
	 * @return kyaKbn
	 */
	@Column("kya_kbn")
	public String getKyaKbn() {
		return kyaKbn;
	}

	/**
	 * @param kyaTantouCd セットする kyaTantouCd
	 */
	public void setKyaTantouCd(String kyaTantouCd) {
		this.kyaTantouCd = kyaTantouCd;
	}

	/**
	 * @return kyaTantouCd
	 */
	@Column("kya_tantou_cd")
	public String getKyaTantouCd() {
		return kyaTantouCd;
	}

	/**
	 * @param kyaName セットする kyaName
	 */
	public void setKyaName(String kyaName) {
		this.kyaName = kyaName;
	}

	/**
	 * @return kyaName
	 */
	@Column("kya_name")
	public String getKyaName() {
		return kyaName;
	}

	/**
	 * @param kyaFurigana セットする kyaFurigana
	 */
	public void setKyaFurigana(String kyaFurigana) {
		this.kyaFurigana = kyaFurigana;
	}

	/**
	 * @return kyaFurigana
	 */
	@Column("kya_furigana")
	public String getKyaFurigana() {
		return kyaFurigana;
	}

	/**
	 * @param kyaKeisyo セットする kyaKeisyo
	 */
	public void setKyaKeisyo(String kyaKeisyo) {
		this.kyaKeisyo = kyaKeisyo;
	}

	/**
	 * @return kyaKeisyo
	 */
	@Column("kya_keisyo")
	public String getKyaKeisyo() {
		return kyaKeisyo;
	}

	/**
	 * @param kyaSex セットする kyaSex
	 */
	public void setKyaSex(String kyaSex) {
		this.kyaSex = kyaSex;
	}

	/**
	 * @return kyaSex
	 */
	@Column("kya_sex")
	public String getKyaSex() {
		return kyaSex;
	}

	/**
	 * @param kyaBType セットする kyaBType
	 */
	public void setKyaBType(String kyaBType) {
		this.kyaBType = kyaBType;
	}

	/**
	 * @return kyaBType
	 */
	@Column("kya_b_type")
	public String getKyaBType() {
		return kyaBType;
	}

	/**
	 * @param kyaPostNo1 セットする kyaPostNo1
	 */
	public void setKyaPostNo1(String kyaPostNo1) {
		this.kyaPostNo1 = kyaPostNo1;
	}

	/**
	 * @return kyaPostNo1
	 */
	@Column("kya_post_no1")
	public String getKyaPostNo1() {
		return kyaPostNo1;
	}

	/**
	 * @param kyaAddCd セットする kyaAddCd
	 */
	public void setKyaAddCd(String kyaAddCd) {
		this.kyaAddCd = kyaAddCd;
	}

	/**
	 * @return kyaAddCd
	 */
	@Column("kya_add_cd")
	public String getKyaAddCd() {
		return kyaAddCd;
	}

	/**
	 * @param kyaAddress1 セットする kyaAddress1
	 */
	public void setKyaAddress1(String kyaAddress1) {
		this.kyaAddress1 = kyaAddress1;
	}

	/**
	 * @return kyaAddress1
	 */
	@Column("kya_address1")
	public String getKyaAddress1() {
		return kyaAddress1;
	}

	/**
	 * @param kyaAddress2 セットする kyaAddress2
	 */
	public void setKyaAddress2(String kyaAddress2) {
		this.kyaAddress2 = kyaAddress2;
	}

	/**
	 * @return kyaAddress2
	 */
	@Column("kya_address2")
	public String getKyaAddress2() {
		return kyaAddress2;
	}

	/**
	 * @param kyaBirthday セットする kyaBirthday
	 */
	public void setKyaBirthday(Date kyaBirthday) {
		this.kyaBirthday = kyaBirthday;
	}

	/**
	 * @return kyaBirthday
	 */
	@Column("kya_birthday")
	public Date getKyaBirthday() {
		return kyaBirthday;
	}

	/**
	 * @param kyaTel1 セットする kyaTel1
	 */
	public void setKyaTel1(String kyaTel1) {
		this.kyaTel1 = kyaTel1;
	}

	/**
	 * @return kyaTel1
	 */
	@Column("kya_tel1")
	public String getKyaTel1() {
		return kyaTel1;
	}

	/**
	 * @param kyaMTel1 セットする kyaMTel1
	 */
	public void setKyaMTel1(String kyaMTel1) {
		this.kyaMTel1 = kyaMTel1;
	}

	/**
	 * @return kyaMTel1
	 */
	@Column("kya_m_tel1")
	public String getKyaMTel1() {
		return kyaMTel1;
	}

	/**
	 * @param kyaFax1 セットする kyaFax1
	 */
	public void setKyaFax1(String kyaFax1) {
		this.kyaFax1 = kyaFax1;
	}

	/**
	 * @return kyaFax1
	 */
	@Column("kya_fax1")
	public String getKyaFax1() {
		return kyaFax1;
	}

	/**
	 * @param kyaHpUrl セットする kyaHpUrl
	 */
	public void setKyaHpUrl(String kyaHpUrl) {
		this.kyaHpUrl = kyaHpUrl;
	}

	/**
	 * @return kyaHpUrl
	 */
	@Column("kya_hp_url")
	public String getKyaHpUrl() {
		return kyaHpUrl;
	}

	/**
	 * @param kyaMailAddress セットする kyaMailAddress
	 */
	public void setKyaMailAddress(String kyaMailAddress) {
		this.kyaMailAddress = kyaMailAddress;
	}

	/**
	 * @return kyaMailAddress
	 */
	@Column("kya_mail_address")
	public String getKyaMailAddress() {
		return kyaMailAddress;
	}

	/**
	 * @param kyaKaiinNo セットする kyaKaiinNo
	 */
	public void setKyaKaiinNo(String kyaKaiinNo) {
		this.kyaKaiinNo = kyaKaiinNo;
	}

	/**
	 * @return kyaKaiinNo
	 */
	@Column("kya_kaiin_no")
	public String getKyaKaiinNo() {
		return kyaKaiinNo;
	}

	/**
	 * @param kyaSyokugyoCd セットする kyaSyokugyoCd
	 */
	public void setKyaSyokugyoCd(String kyaSyokugyoCd) {
		this.kyaSyokugyoCd = kyaSyokugyoCd;
	}

	/**
	 * @return kyaSyokugyoCd
	 */
	@Column("kya_syokugyo_cd")
	public String getKyaSyokugyoCd() {
		return kyaSyokugyoCd;
	}

	/**
	 * @param kyaKinmuSakiMei セットする kyaKinmuSakiMei
	 */
	public void setKyaKinmuSakiMei(String kyaKinmuSakiMei) {
		this.kyaKinmuSakiMei = kyaKinmuSakiMei;
	}

	/**
	 * @return kyaKinmuSakiMei
	 */
	@Column("kya_kinmu_saki_mei")
	public String getKyaKinmuSakiMei() {
		return kyaKinmuSakiMei;
	}

	/**
	 * @param kyaBsyo セットする kyaBsyo
	 */
	public void setKyaBsyo(String kyaBsyo) {
		this.kyaBsyo = kyaBsyo;
	}

	/**
	 * @return kyaBsyo
	 */
	@Column("kya_bsyo")
	public String getKyaBsyo() {
		return kyaBsyo;
	}

	/**
	 * @param kyaYakusyoku セットする kyaYakusyoku
	 */
	public void setKyaYakusyoku(String kyaYakusyoku) {
		this.kyaYakusyoku = kyaYakusyoku;
	}

	/**
	 * @return kyaYakusyoku
	 */
	@Column("kya_yakusyoku")
	public String getKyaYakusyoku() {
		return kyaYakusyoku;
	}

	/**
	 * @param kyaKinmuSakiAdd1 セットする kyaKinmuSakiAdd1
	 */
	public void setKyaKinmuSakiAdd1(String kyaKinmuSakiAdd1) {
		this.kyaKinmuSakiAdd1 = kyaKinmuSakiAdd1;
	}

	/**
	 * @return kyaKinmuSakiAdd1
	 */
	@Column("kya_kinmu_saki_add1")
	public String getKyaKinmuSakiAdd1() {
		return kyaKinmuSakiAdd1;
	}

	/**
	 * @param kyaKinmuSakiTel1 セットする kyaKinmuSakiTel1
	 */
	public void setKyaKinmuSakiTel1(String kyaKinmuSakiTel1) {
		this.kyaKinmuSakiTel1 = kyaKinmuSakiTel1;
	}

	/**
	 * @return kyaKinmuSakiTel1
	 */
	@Column("kya_kinmu_saki_tel1")
	public String getKyaKinmuSakiTel1() {
		return kyaKinmuSakiTel1;
	}

	/**
	 * @param kyaBikou セットする kyaBikou
	 */
	public void setKyaBikou(String kyaBikou) {
		this.kyaBikou = kyaBikou;
	}

	/**
	 * @return kyaBikou
	 */
	@Column("kya_bikou")
	public String getKyaBikou() {
		return kyaBikou;
	}

	/**
	 * @param kyaGyosyuCd セットする kyaGyosyuCd
	 */
	public void setKyaGyosyuCd(String kyaGyosyuCd) {
		this.kyaGyosyuCd = kyaGyosyuCd;
	}

	/**
	 * @return kyaGyosyuCd
	 */
	@Column("kya_gyosyu_cd")
	public String getKyaGyosyuCd() {
		return kyaGyosyuCd;
	}

	/**
	 * @param kyaRenmei1Sei セットする kyaRenmei1Sei
	 */
	public void setKyaRenmei1Sei(String kyaRenmei1Sei) {
		this.kyaRenmei1Sei = kyaRenmei1Sei;
	}

	/**
	 * @return kyaRenmei1Sei
	 */
	@Column("kya_renmei1_sei")
	public String getKyaRenmei1Sei() {
		return kyaRenmei1Sei;
	}

	/**
	 * @param kyaRenmei2Sei セットする kyaRenmei2Sei
	 */
	public void setKyaRenmei2Sei(String kyaRenmei2Sei) {
		this.kyaRenmei2Sei = kyaRenmei2Sei;
	}

	/**
	 * @return kyaRenmei2Sei
	 */
	@Column("kya_renmei2_sei")
	public String getKyaRenmei2Sei() {
		return kyaRenmei2Sei;
	}

	/**
	 * @param kyaRenmei3Sei セットする kyaRenmei3Sei
	 */
	public void setKyaRenmei3Sei(String kyaRenmei3Sei) {
		this.kyaRenmei3Sei = kyaRenmei3Sei;
	}

	/**
	 * @return kyaRenmei3Sei
	 */
	@Column("kya_renmei3_sei")
	public String getKyaRenmei3Sei() {
		return kyaRenmei3Sei;
	}

	/**
	 * @param kyaRenmei4Sei セットする kyaRenmei4Sei
	 */
	public void setKyaRenmei4Sei(String kyaRenmei4Sei) {
		this.kyaRenmei4Sei = kyaRenmei4Sei;
	}

	/**
	 * @return kyaRenmei4Sei
	 */
	@Column("kya_renmei4_sei")
	public String getKyaRenmei4Sei() {
		return kyaRenmei4Sei;
	}

	/**
	 * @param kyaTanName セットする kyaTanName
	 */
	public void setKyaTanName(String kyaTanName) {
		this.kyaTanName = kyaTanName;
	}

	/**
	 * @return kyaTanName
	 */
	@Column("kya_tan_name")
	public String getKyaTanName() {
		return kyaTanName;
	}

	/**
	 * @param kyaTanMail セットする kyaTanMail
	 */
	public void setKyaTanMail(String kyaTanMail) {
		this.kyaTanMail = kyaTanMail;
	}

	/**
	 * @return kyaTanMail
	 */
	@Column("kya_tan_mail")
	public String getKyaTanMail() {
		return kyaTanMail;
	}

	/**
	 * @param kyaTanTel1 セットする kyaTanTel1
	 */
	public void setKyaTanTel1(String kyaTanTel1) {
		this.kyaTanTel1 = kyaTanTel1;
	}

	/**
	 * @return kyaTanTel1
	 */
	@Column("kya_tan_tel1")
	public String getKyaTanTel1() {
		return kyaTanTel1;
	}

	/**
	 * @param kyaTanMTel1 セットする kyaTanMTel1
	 */
	public void setKyaTanMTel1(String kyaTanMTel1) {
		this.kyaTanMTel1 = kyaTanMTel1;
	}

	/**
	 * @return kyaTanMTel1
	 */
	@Column("kya_tan_m_tel1")
	public String getKyaTanMTel1() {
		return kyaTanMTel1;
	}

	/**
	 * @param kyaTanAge セットする kyaTanAge
	 */
	public void setKyaTanAge(Integer kyaTanAge) {
		this.kyaTanAge = kyaTanAge;
	}

	/**
	 * @return kyaTanAge
	 */
	@Column("kya_tan_age")
	public Integer getKyaTanAge() {
		return kyaTanAge;
	}

	/**
	 * @param kyaTanSex セットする kyaTanSex
	 */
	public void setKyaTanSex(String kyaTanSex) {
		this.kyaTanSex = kyaTanSex;
	}

	/**
	 * @return kyaTanSex
	 */
	@Column("kya_tan_sex")
	public String getKyaTanSex() {
		return kyaTanSex;
	}

	/**
	 * @param kyaTanYaku セットする kyaTanYaku
	 */
	public void setKyaTanYaku(String kyaTanYaku) {
		this.kyaTanYaku = kyaTanYaku;
	}

	/**
	 * @return kyaTanYaku
	 */
	@Column("kya_tan_yaku")
	public String getKyaTanYaku() {
		return kyaTanYaku;
	}

	/**
	 * @param kyaTanBikou セットする kyaTanBikou
	 */
	public void setKyaTanBikou(String kyaTanBikou) {
		this.kyaTanBikou = kyaTanBikou;
	}

	/**
	 * @return kyaTanBikou
	 */
	@Column("kya_tan_bikou")
	public String getKyaTanBikou() {
		return kyaTanBikou;
	}

	/**
	 * @param kyaKetName セットする kyaKetName
	 */
	public void setKyaKetName(String kyaKetName) {
		this.kyaKetName = kyaKetName;
	}

	/**
	 * @return kyaKetName
	 */
	@Column("kya_ket_name")
	public String getKyaKetName() {
		return kyaKetName;
	}

	/**
	 * @param kyaKetMail セットする kyaKetMail
	 */
	public void setKyaKetMail(String kyaKetMail) {
		this.kyaKetMail = kyaKetMail;
	}

	/**
	 * @return kyaKetMail
	 */
	@Column("kya_ket_mail")
	public String getKyaKetMail() {
		return kyaKetMail;
	}

	/**
	 * @param kyaKetTel1 セットする kyaKetTel1
	 */
	public void setKyaKetTel1(String kyaKetTel1) {
		this.kyaKetTel1 = kyaKetTel1;
	}

	/**
	 * @return kyaKetTel1
	 */
	@Column("kya_ket_tel1")
	public String getKyaKetTel1() {
		return kyaKetTel1;
	}

	/**
	 * @param kyaKetMTel1 セットする kyaKetMTel1
	 */
	public void setKyaKetMTel1(String kyaKetMTel1) {
		this.kyaKetMTel1 = kyaKetMTel1;
	}

	/**
	 * @return kyaKetMTel1
	 */
	@Column("kya_ket_m_tel1")
	public String getKyaKetMTel1() {
		return kyaKetMTel1;
	}

	/**
	 * @param kyaKetAge セットする kyaKetAge
	 */
	public void setKyaKetAge(Integer kyaKetAge) {
		this.kyaKetAge = kyaKetAge;
	}

	/**
	 * @return kyaKetAge
	 */
	@Column("kya_ket_age")
	public Integer getKyaKetAge() {
		return kyaKetAge;
	}

	/**
	 * @param kyaKetSex セットする kyaKetSex
	 */
	public void setKyaKetSex(String kyaKetSex) {
		this.kyaKetSex = kyaKetSex;
	}

	/**
	 * @return kyaKetSex
	 */
	@Column("kya_ket_sex")
	public String getKyaKetSex() {
		return kyaKetSex;
	}

	/**
	 * @param kyaKetYaku セットする kyaKetYaku
	 */
	public void setKyaKetYaku(String kyaKetYaku) {
		this.kyaKetYaku = kyaKetYaku;
	}

	/**
	 * @return kyaKetYaku
	 */
	@Column("kya_ket_yaku")
	public String getKyaKetYaku() {
		return kyaKetYaku;
	}

	/**
	 * @param kyaKetBikou セットする kyaKetBikou
	 */
	public void setKyaKetBikou(String kyaKetBikou) {
		this.kyaKetBikou = kyaKetBikou;
	}

	/**
	 * @return kyaKetBikou
	 */
	@Column("kya_ket_bikou")
	public String getKyaKetBikou() {
		return kyaKetBikou;
	}

	/**
	 * @param kyaDaiName セットする kyaDaiName
	 */
	public void setKyaDaiName(String kyaDaiName) {
		this.kyaDaiName = kyaDaiName;
	}

	/**
	 * @return kyaDaiName
	 */
	@Column("kya_dai_name")
	public String getKyaDaiName() {
		return kyaDaiName;
	}

	/**
	 * @param kyaDaiMail セットする kyaDaiMail
	 */
	public void setKyaDaiMail(String kyaDaiMail) {
		this.kyaDaiMail = kyaDaiMail;
	}

	/**
	 * @return kyaDaiMail
	 */
	@Column("kya_dai_mail")
	public String getKyaDaiMail() {
		return kyaDaiMail;
	}

	/**
	 * @param kyaDaiTel1 セットする kyaDaiTel1
	 */
	public void setKyaDaiTel1(String kyaDaiTel1) {
		this.kyaDaiTel1 = kyaDaiTel1;
	}

	/**
	 * @return kyaDaiTel1
	 */
	@Column("kya_dai_tel1")
	public String getKyaDaiTel1() {
		return kyaDaiTel1;
	}

	/**
	 * @param kyaDaiMTel1 セットする kyaDaiMTel1
	 */
	public void setKyaDaiMTel1(String kyaDaiMTel1) {
		this.kyaDaiMTel1 = kyaDaiMTel1;
	}

	/**
	 * @return kyaDaiMTel1
	 */
	@Column("kya_dai_m_tel1")
	public String getKyaDaiMTel1() {
		return kyaDaiMTel1;
	}

	/**
	 * @param kyaDaiSex セットする kyaDaiSex
	 */
	public void setKyaDaiSex(String kyaDaiSex) {
		this.kyaDaiSex = kyaDaiSex;
	}

	/**
	 * @return kyaDaiSex
	 */
	@Column("kya_dai_sex")
	public String getKyaDaiSex() {
		return kyaDaiSex;
	}

	/**
	 * @param kyaDaiYaku セットする kyaDaiYaku
	 */
	public void setKyaDaiYaku(String kyaDaiYaku) {
		this.kyaDaiYaku = kyaDaiYaku;
	}

	/**
	 * @return kyaDaiYaku
	 */
	@Column("kya_dai_yaku")
	public String getKyaDaiYaku() {
		return kyaDaiYaku;
	}

	/**
	 * @param kyaDaiBikou セットする kyaDaiBikou
	 */
	public void setKyaDaiBikou(String kyaDaiBikou) {
		this.kyaDaiBikou = kyaDaiBikou;
	}

	/**
	 * @return kyaDaiBikou
	 */
	@Column("kya_dai_bikou")
	public String getKyaDaiBikou() {
		return kyaDaiBikou;
	}

	/**
	 * @param kyaShohon セットする kyaShohon
	 */
	public void setKyaShohon(String kyaShohon) {
		this.kyaShohon = kyaShohon;
	}

	/**
	 * @return kyaShohon
	 */
	@Column("kya_shohon")
	public String getKyaShohon() {
		return kyaShohon;
	}

	/**
	 * @param kyaEmp セットする kyaEmp
	 */
	public void setKyaEmp(String kyaEmp) {
		this.kyaEmp = kyaEmp;
	}

	/**
	 * @return kyaEmp
	 */
	@Column("kya_emp")
	public String getKyaEmp() {
		return kyaEmp;
	}

	/**
	 * @param kyaNensyou セットする kyaNensyou
	 */
	public void setKyaNensyou(String kyaNensyou) {
		this.kyaNensyou = kyaNensyou;
	}

	/**
	 * @return kyaNensyou
	 */
	@Column("kya_nensyou")
	public String getKyaNensyou() {
		return kyaNensyou;
	}

	/**
	 * @param kyaLastPurchaseDate セットする kyaLastPurchaseDate
	 */
	public void setKyaLastPurchaseDate(Timestamp kyaLastPurchaseDate) {
		this.kyaLastPurchaseDate = kyaLastPurchaseDate;
	}

	/**
	 * @return kyaLastPurchaseDate
	 */
	@Column("kya_last_purchase_date")
	public Timestamp getKyaLastPurchaseDate() {
		return kyaLastPurchaseDate;
	}

	/**
	 * @param mgFlg セットする mgFlg
	 */
	public void setMgFlg(boolean mgFlg) {
		this.mgFlg = mgFlg;
	}

	/**
	 * @return mgFlg
	 */
	@Column("mg_flg")
	public boolean isMgFlg() {
		return mgFlg;
	}

	/**
	 * @param enqFlg セットする enqFlg
	 */
	public void setEnqFlg(boolean enqFlg) {
		this.enqFlg = enqFlg;
	}

	/**
	 * @return enqFlg
	 */
	@Column("enq_flg")
	public boolean isEnqFlg() {
		return enqFlg;
	}

	/**
	 * @param regUser セットする regUser
	 */
	public void setRegUser(String regUser) {
		this.regUser = regUser;
	}

	/**
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @param regDate セットする regDate
	 */
	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}

	/**
	 * @return regDate
	 */
	@Column("reg_date")
	public Timestamp getRegDate() {
		return regDate;
	}

	/**
	 * @param updUser セットする updUser
	 */
	public void setUpdUser(String updUser) {
		this.updUser = updUser;
	}

	/**
	 * @return updUser
	 */
	@Column("upd_user")
	public String getUpdUser() {
		return updUser;
	}

	/**
	 * @param updDate セットする updDate
	 */
	public void setUpdDate(Timestamp updDate) {
		this.updDate = updDate;
	}

	/**
	 * @return updDate
	 */
	@Column("upd_date")
	public Timestamp getUpdDate() {
		return updDate;
	}

	/**
	 * @param kyaTel2 セットする kyaTel2
	 */
	public void setKyaTel2(String kyaTel2) {
		this.kyaTel2 = kyaTel2;
	}

	/**
	 * @return kyaTel2
	 */
	@Column("kya_tel2")
	public String getKyaTel2() {
		return kyaTel2;
	}

	/**
	 * @param kyaTel3 セットする kyaTel3
	 */
	public void setKyaTel3(String kyaTel3) {
		this.kyaTel3 = kyaTel3;
	}

	/**
	 * @return kyaTel3
	 */
	@Column("kya_tel3")
	public String getKyaTel3() {
		return kyaTel3;
	}

	/**
	 * @param kyaMTel2 セットする kyaMTel2
	 */
	public void setKyaMTel2(String kyaMTel2) {
		this.kyaMTel2 = kyaMTel2;
	}

	/**
	 * @return kyaMTel2
	 */
	@Column("kya_m_tel2")
	public String getKyaMTel2() {
		return kyaMTel2;
	}

	/**
	 * @param kyaMTel3 セットする kyaMTel3
	 */
	public void setKyaMTel3(String kyaMTel3) {
		this.kyaMTel3 = kyaMTel3;
	}

	/**
	 * @return kyaMTel3
	 */
	@Column("kya_m_tel3")
	public String getKyaMTel3() {
		return kyaMTel3;
	}

	/**
	 * @param kyaBsyoDmFlg セットする kyaBsyoDmFlg
	 */
	public void setKyaBsyoDmFlg(boolean kyaBsyoDmFlg) {
		this.kyaBsyoDmFlg = kyaBsyoDmFlg;
	}

	/**
	 * @return kyaBsyoDmFlg
	 */
	@Column("kya_bsyo_dm_flg")
	public boolean isKyaBsyoDmFlg() {
		return kyaBsyoDmFlg;
	}

	/**
	 * @param kyaYakusyokuDmFlg セットする kyaYakusyokuDmFlg
	 */
	public void setKyaYakusyokuDmFlg(boolean kyaYakusyokuDmFlg) {
		this.kyaYakusyokuDmFlg = kyaYakusyokuDmFlg;
	}

	/**
	 * @return kyaYakusyokuDmFlg
	 */
	@Column("kya_yakusyoku_dm_flg")
	public boolean isKyaYakusyokuDmFlg() {
		return kyaYakusyokuDmFlg;
	}

	/**
	 * @param dmAddressKbn セットする dmAddressKbn
	 */
	public void setDmAddressKbn(String dmAddressKbn) {
		this.dmAddressKbn = dmAddressKbn;
	}

	/**
	 * @return dmAddressKbn
	 */
	@Column("dm_address_kbn")
	public String getDmAddressKbn() {
		return dmAddressKbn;
	}

	/**
	 * @param kyaKinmuSakiDmFlg セットする kyaKinmuSakiDmFlg
	 */
	public void setKyaKinmuSakiDmFlg(boolean kyaKinmuSakiDmFlg) {
		this.kyaKinmuSakiDmFlg = kyaKinmuSakiDmFlg;
	}

	/**
	 * @return kyaKinmuSakiDmFlg
	 */
	@Column("kya_kinmu_saki_dm_flg")
	public boolean isKyaKinmuSakiDmFlg() {
		return kyaKinmuSakiDmFlg;
	}

	/**
	 * @param kyaRenmei1Mei セットする kyaRenmei1Mei
	 */
	public void setKyaRenmei1Mei(String kyaRenmei1Mei) {
		this.kyaRenmei1Mei = kyaRenmei1Mei;
	}

	/**
	 * @return kyaRenmei1Mei
	 */
	@Column("kya_renmei1_mei")
	public String getKyaRenmei1Mei() {
		return kyaRenmei1Mei;
	}

	/**
	 * @param kyaRenmei2Mei セットする kyaRenmei2Mei
	 */
	public void setKyaRenmei2Mei(String kyaRenmei2Mei) {
		this.kyaRenmei2Mei = kyaRenmei2Mei;
	}

	/**
	 * @return kyaRenmei2Mei
	 */
	@Column("kya_renmei2_mei")
	public String getKyaRenmei2Mei() {
		return kyaRenmei2Mei;
	}

	/**
	 * @param kyaRenmei3Mei セットする kyaRenmei3Mei
	 */
	public void setKyaRenmei3Mei(String kyaRenmei3Mei) {
		this.kyaRenmei3Mei = kyaRenmei3Mei;
	}

	/**
	 * @return kyaRenmei3Mei
	 */
	@Column("kya_renmei3_mei")
	public String getKyaRenmei3Mei() {
		return kyaRenmei3Mei;
	}

	/**
	 * @param kyaRenmei4Mei セットする kyaRenmei4Mei
	 */
	public void setKyaRenmei4Mei(String kyaRenmei4Mei) {
		this.kyaRenmei4Mei = kyaRenmei4Mei;
	}

	/**
	 * @return kyaRenmei4Mei
	 */
	@Column("kya_renmei4_mei")
	public String getKyaRenmei4Mei() {
		return kyaRenmei4Mei;
	}

	/**
	 * @param kyaNameSei セットする kyaNameSei
	 */
	public void setKyaNameSei(String kyaNameSei) {
		this.kyaNameSei = kyaNameSei;
	}

	/**
	 * @return kyaNameSei
	 */
	@Column("kya_name_sei")
	public String getKyaNameSei() {
		return kyaNameSei;
	}

	/**
	 * @param kyaNameMei セットする kyaNameMei
	 */
	public void setKyaNameMei(String kyaNameMei) {
		this.kyaNameMei = kyaNameMei;
	}

	/**
	 * @return kyaNameMei
	 */
	@Column("kya_name_mei")
	public String getKyaNameMei() {
		return kyaNameMei;
	}

	/**
	 * @param kyaNendai セットする kyaNendai
	 */
	public void setKyaNendai(String kyaNendai) {
		this.kyaNendai = kyaNendai;
	}

	/**
	 * @return kyaNendai
	 */
	@Column("kya_nendai")
	public String getKyaNendai() {
		return kyaNendai;
	}

	/**
	 * @param makKbn セットする makKbn
	 */
	public void setMakKbn(String makKbn) {
		this.makKbn = makKbn;
	}

	/**
	 * @return makKbn
	 */
	@Column("mak_kbn")
	public String getMakKbn() {
		return makKbn;
	}

	/**
	 * @param kyaAddress3 セットする kyaAddress3
	 */
	public void setKyaAddress3(String kyaAddress3) {
		this.kyaAddress3 = kyaAddress3;
	}

	/**
	 * @return kyaAddress3
	 */
	@Column("kya_address3")
	public String getKyaAddress3() {
		return kyaAddress3;
	}

	/**
	 * @param kyaKashira セットする kyaKashira
	 */
	public void setKyaKashira(String kyaKashira) {
		this.kyaKashira = kyaKashira;
	}

	/**
	 * @return kyaKashira
	 */
	@Column("kya_kashira")
	public String getKyaKashira() {
		return kyaKashira;
	}

	/**
	 * @param kyaFax2 セットする kyaFax2
	 */
	public void setKyaFax2(String kyaFax2) {
		this.kyaFax2 = kyaFax2;
	}

	/**
	 * @return kyaFax2
	 */
	@Column("kya_fax2")
	public String getKyaFax2() {
		return kyaFax2;
	}

	/**
	 * @param kyaFax3 セットする kyaFax3
	 */
	public void setKyaFax3(String kyaFax3) {
		this.kyaFax3 = kyaFax3;
	}

	/**
	 * @return kyaFax3
	 */
	@Column("kya_fax3")
	public String getKyaFax3() {
		return kyaFax3;
	}

	/**
	 * @param kyaPostNo2 セットする kyaPostNo2
	 */
	public void setKyaPostNo2(String kyaPostNo2) {
		this.kyaPostNo2 = kyaPostNo2;
	}

	/**
	 * @return kyaPostNo2
	 */
	@Column("kya_post_no2")
	public String getKyaPostNo2() {
		return kyaPostNo2;
	}

	/**
	 * @param kyaKinmuSakiPost1 セットする kyaKinmuSakiPost1
	 */
	public void setKyaKinmuSakiPost1(String kyaKinmuSakiPost1) {
		this.kyaKinmuSakiPost1 = kyaKinmuSakiPost1;
	}

	/**
	 * @return kyaKinmuSakiPost1
	 */
	@Column("kya_kinmu_saki_post1")
	public String getKyaKinmuSakiPost1() {
		return kyaKinmuSakiPost1;
	}

	/**
	 * @param kyaKinmuSakiPost2 セットする kyaKinmuSakiPost2
	 */
	public void setKyaKinmuSakiPost2(String kyaKinmuSakiPost2) {
		this.kyaKinmuSakiPost2 = kyaKinmuSakiPost2;
	}

	/**
	 * @return kyaKinmuSakiPost2
	 */
	@Column("kya_kinmu_saki_post2")
	public String getKyaKinmuSakiPost2() {
		return kyaKinmuSakiPost2;
	}

	/**
	 * @param kyaKinmuSakiAddCd セットする kyaKinmuSakiAddCd
	 */
	public void setKyaKinmuSakiAddCd(String kyaKinmuSakiAddCd) {
		this.kyaKinmuSakiAddCd = kyaKinmuSakiAddCd;
	}

	/**
	 * @return kyaKinmuSakiAddCd
	 */
	@Column("kya_kinmu_saki_add_cd")
	public String getKyaKinmuSakiAddCd() {
		return kyaKinmuSakiAddCd;
	}

	/**
	 * @param kyaKinmuSakiAdd2 セットする kyaKinmuSakiAdd2
	 */
	public void setKyaKinmuSakiAdd2(String kyaKinmuSakiAdd2) {
		this.kyaKinmuSakiAdd2 = kyaKinmuSakiAdd2;
	}

	/**
	 * @return kyaKinmuSakiAdd2
	 */
	@Column("kya_kinmu_saki_add2")
	public String getKyaKinmuSakiAdd2() {
		return kyaKinmuSakiAdd2;
	}

	/**
	 * @param kyaKinmuSakiAdd3 セットする kyaKinmuSakiAdd3
	 */
	public void setKyaKinmuSakiAdd3(String kyaKinmuSakiAdd3) {
		this.kyaKinmuSakiAdd3 = kyaKinmuSakiAdd3;
	}

	/**
	 * @return kyaKinmuSakiAdd3
	 */
	@Column("kya_kinmu_saki_add3")
	public String getKyaKinmuSakiAdd3() {
		return kyaKinmuSakiAdd3;
	}

	/**
	 * @param kyaKinmuSakiTel2 セットする kyaKinmuSakiTel2
	 */
	public void setKyaKinmuSakiTel2(String kyaKinmuSakiTel2) {
		this.kyaKinmuSakiTel2 = kyaKinmuSakiTel2;
	}

	/**
	 * @return kyaKinmuSakiTel2
	 */
	@Column("kya_kinmu_saki_tel2")
	public String getKyaKinmuSakiTel2() {
		return kyaKinmuSakiTel2;
	}

	/**
	 * @param kyaKinmuSakiTel3 セットする kyaKinmuSakiTel3
	 */
	public void setKyaKinmuSakiTel3(String kyaKinmuSakiTel3) {
		this.kyaKinmuSakiTel3 = kyaKinmuSakiTel3;
	}

	/**
	 * @return kyaKinmuSakiTel3
	 */
	@Column("kya_kinmu_saki_tel3")
	public String getKyaKinmuSakiTel3() {
		return kyaKinmuSakiTel3;
	}

	/**
	 * @param kyaTanTel2 セットする kyaTanTel2
	 */
	public void setKyaTanTel2(String kyaTanTel2) {
		this.kyaTanTel2 = kyaTanTel2;
	}

	/**
	 * @return kyaTanTel2
	 */
	@Column("kya_tan_tel2")
	public String getKyaTanTel2() {
		return kyaTanTel2;
	}

	/**
	 * @param kyaTanTel3 セットする kyaTanTel3
	 */
	public void setKyaTanTel3(String kyaTanTel3) {
		this.kyaTanTel3 = kyaTanTel3;
	}

	/**
	 * @return kyaTanTel3
	 */
	@Column("kya_tan_tel3")
	public String getKyaTanTel3() {
		return kyaTanTel3;
	}

	/**
	 * @param kyaTanMTel2 セットする kyaTanMTel2
	 */
	public void setKyaTanMTel2(String kyaTanMTel2) {
		this.kyaTanMTel2 = kyaTanMTel2;
	}

	/**
	 * @return kyaTanMTel2
	 */
	@Column("kya_tan_m_tel2")
	public String getKyaTanMTel2() {
		return kyaTanMTel2;
	}

	/**
	 * @param kyaTanMTel3 セットする kyaTanMTel3
	 */
	public void setKyaTanMTel3(String kyaTanMTel3) {
		this.kyaTanMTel3 = kyaTanMTel3;
	}

	/**
	 * @return kyaTanMTel3
	 */
	@Column("kya_tan_m_tel3")
	public String getKyaTanMTel3() {
		return kyaTanMTel3;
	}

	/**
	 * @param kyaTanBsyo セットする kyaTanBsyo
	 */
	public void setKyaTanBsyo(String kyaTanBsyo) {
		this.kyaTanBsyo = kyaTanBsyo;
	}

	/**
	 * @return kyaTanBsyo
	 */
	@Column("kya_tan_bsyo")
	public String getKyaTanBsyo() {
		return kyaTanBsyo;
	}

	/**
	 * @param kyaTanBuka セットする kyaTanBuka
	 */
	public void setKyaTanBuka(String kyaTanBuka) {
		this.kyaTanBuka = kyaTanBuka;
	}

	/**
	 * @return kyaTanBuka
	 */
	@Column("kya_tan_buka")
	public String getKyaTanBuka() {
		return kyaTanBuka;
	}

	/**
	 * @param kyaTanRegDate セットする kyaTanRegDate
	 */
	public void setKyaTanRegDate(Date kyaTanRegDate) {
		this.kyaTanRegDate = kyaTanRegDate;
	}

	/**
	 * @return kyaTanRegDate
	 */
	@Column("kya_tan_reg_date")
	public Date getKyaTanRegDate() {
		return kyaTanRegDate;
	}

	/**
	 * @param kyaKetTel2 セットする kyaKetTel2
	 */
	public void setKyaKetTel2(String kyaKetTel2) {
		this.kyaKetTel2 = kyaKetTel2;
	}

	/**
	 * @return kyaKetTel2
	 */
	@Column("kya_ket_tel2")
	public String getKyaKetTel2() {
		return kyaKetTel2;
	}

	/**
	 * @param kyaKetTel3 セットする kyaKetTel3
	 */
	public void setKyaKetTel3(String kyaKetTel3) {
		this.kyaKetTel3 = kyaKetTel3;
	}

	/**
	 * @return kyaKetTel3
	 */
	@Column("kya_ket_tel3")
	public String getKyaKetTel3() {
		return kyaKetTel3;
	}

	/**
	 * @param kyaKetMTel2 セットする kyaKetMTel2
	 */
	public void setKyaKetMTel2(String kyaKetMTel2) {
		this.kyaKetMTel2 = kyaKetMTel2;
	}

	/**
	 * @return kyaKetMTel2
	 */
	@Column("kya_ket_m_tel2")
	public String getKyaKetMTel2() {
		return kyaKetMTel2;
	}

	/**
	 * @param kyaKetMTel3 セットする kyaKetMTel3
	 */
	public void setKyaKetMTel3(String kyaKetMTel3) {
		this.kyaKetMTel3 = kyaKetMTel3;
	}

	/**
	 * @return kyaKetMTel3
	 */
	@Column("kya_ket_m_tel3")
	public String getKyaKetMTel3() {
		return kyaKetMTel3;
	}

	/**
	 * @param kyaKetBuka セットする kyaKetBuka
	 */
	public void setKyaKetBuka(String kyaKetBuka) {
		this.kyaKetBuka = kyaKetBuka;
	}

	/**
	 * @return kyaKetBuka
	 */
	@Column("kya_ket_buka")
	public String getKyaKetBuka() {
		return kyaKetBuka;
	}

	/**
	 * @param kyaDaiTel2 セットする kyaDaiTel2
	 */
	public void setKyaDaiTel2(String kyaDaiTel2) {
		this.kyaDaiTel2 = kyaDaiTel2;
	}

	/**
	 * @return kyaDaiTel2
	 */
	@Column("kya_dai_tel2")
	public String getKyaDaiTel2() {
		return kyaDaiTel2;
	}

	/**
	 * @param kyaDaiTel3 セットする kyaDaiTel3
	 */
	public void setKyaDaiTel3(String kyaDaiTel3) {
		this.kyaDaiTel3 = kyaDaiTel3;
	}

	/**
	 * @return kyaDaiTel3
	 */
	@Column("kya_dai_tel3")
	public String getKyaDaiTel3() {
		return kyaDaiTel3;
	}

	/**
	 * @param kyaDaiMTel2 セットする kyaDaiMTel2
	 */
	public void setKyaDaiMTel2(String kyaDaiMTel2) {
		this.kyaDaiMTel2 = kyaDaiMTel2;
	}

	/**
	 * @return kyaDaiMTel2
	 */
	@Column("kya_dai_m_tel2")
	public String getKyaDaiMTel2() {
		return kyaDaiMTel2;
	}

	/**
	 * @param kyaDaiMTel3 セットする kyaDaiMTel3
	 */
	public void setKyaDaiMTel3(String kyaDaiMTel3) {
		this.kyaDaiMTel3 = kyaDaiMTel3;
	}

	/**
	 * @return kyaDaiMTel3
	 */
	@Column("kya_dai_m_tel3")
	public String getKyaDaiMTel3() {
		return kyaDaiMTel3;
	}

	/**
	 * @param kyaDaiRegDate セットする kyaDaiRegDate
	 */
	public void setKyaDaiRegDate(Date kyaDaiRegDate) {
		this.kyaDaiRegDate = kyaDaiRegDate;
	}

	/**
	 * @return kyaDaiRegDate
	 */
	@Column("kya_dai_reg_date")
	public Date getKyaDaiRegDate() {
		return kyaDaiRegDate;
	}

	/**
	 * @param kyaMailGrpCd セットする kyaMailGrpCd
	 */
	public void setKyaMailGrpCd(Integer kyaMailGrpCd) {
		this.kyaMailGrpCd = kyaMailGrpCd;
	}

	/**
	 * @return kyaMailGrpCd
	 */
	@Column("kya_mail_grp_cd")
	public Integer getKyaMailGrpCd() {
		return kyaMailGrpCd;
	}

	/**
	 * @param kyaKetBsyo セットする kyaKetBsyo
	 */
	public void setKyaKetBsyo(String kyaKetBsyo) {
		this.kyaKetBsyo = kyaKetBsyo;
	}

	/**
	 * @return kyaKetBsyo
	 */
	@Column("kya_ket_bsyo")
	public String getKyaKetBsyo() {
		return kyaKetBsyo;
	}

	/**
	 * @param kyaKetRegDate セットする kyaKetRegDate
	 */
	public void setKyaKetRegDate(Date kyaKetRegDate) {
		this.kyaKetRegDate = kyaKetRegDate;
	}

	/**
	 * @return kyaKetRegDate
	 */
	@Column("kya_ket_reg_date")
	public Date getKyaKetRegDate() {
		return kyaKetRegDate;
	}

	/**
	 * @param kyaDaiAge セットする kyaDaiAge
	 */
	public void setKyaDaiAge(Integer kyaDaiAge) {
		this.kyaDaiAge = kyaDaiAge;
	}

	/**
	 * @return kyaDaiAge
	 */
	@Column("kya_dai_age")
	public Integer getKyaDaiAge() {
		return kyaDaiAge;
	}

	/**
	 * @param kyaVisitCount セットする kyaVisitCount
	 */
	public void setKyaVisitCount(Integer kyaVisitCount) {
		this.kyaVisitCount = kyaVisitCount;
	}

	/**
	 * @return kyaVisitCount
	 */
	@Column("kya_visit_count")
	public Integer getKyaVisitCount() {
		return kyaVisitCount;
	}

	/**
	 * @param kirSearchKey セットする kirSearchKey
	 */
	public void setKirSearchKey(String kirSearchKey) {
		this.kirSearchKey = kirSearchKey;
	}

	/**
	 * @return kirSearchKey
	 */
	@Column("kir_search_key")
	public String getKirSearchKey() {
		return kirSearchKey;
	}

	/**
	 * @param kyaMailSendErrorCount セットする kyaMailSendErrorCount
	 */
	public void setKyaMailSendErrorCount(Integer kyaMailSendErrorCount) {
		this.kyaMailSendErrorCount = kyaMailSendErrorCount;
	}

	/**
	 * @return kyaMailSendErrorCount
	 */
	@Column("kya_mail_send_error_count")
	public Integer getKyaMailSendErrorCount() {
		return kyaMailSendErrorCount;
	}

	/**
	 * @param kyaTantouName セットする kyaTantouName
	 */
	public void setKyaTantouName(String kyaTantouName) {
		this.kyaTantouName = kyaTantouName;
	}

	/**
	 * @return kyaTantouName
	 */
	@Column("kya_tantou_name")
	public String getKyaTantouName() {
		return kyaTantouName;
	}

	/**
	 * @param initKounyuDay セットする initKounyuDay
	 */
	public void setInitKounyuDay(Timestamp initKounyuDay) {
		this.initKounyuDay = initKounyuDay;
	}

	/**
	 * @return initKounyuDay
	 */
	@Column("init_kounyu_day")
	public Timestamp getInitKounyuDay() {
		return initKounyuDay;
	}

	/**
	 * @param kyaPoint セットする kyaPoint
	 */
	public void setKyaPoint(Integer kyaPoint) {
		this.kyaPoint = kyaPoint;
	}

	/**
	 * @return kyaPoint
	 */
	@Column("kya_point")
	public Integer getKyaPoint() {
		return kyaPoint;
	}

	/**
	 * @param initKounyuCnt セットする initKounyuCnt
	 */
	public void setInitKounyuCnt(Integer initKounyuCnt) {
		this.initKounyuCnt = initKounyuCnt;
	}

	/**
	 * @return initKounyuCnt
	 */
	@Column("init_kounyu_cnt")
	public Integer getInitKounyuCnt() {
		return initKounyuCnt;
	}

	/**
	 * @param kyaPass セットする kyaPass
	 */
	public void setKyaPass(String kyaPass) {
		this.kyaPass = kyaPass;
	}

	/**
	 * @return kyaPass
	 */
	@Column("kya_pass")
	public String getKyaPass() {
		return kyaPass;
	}

	/**
	 * @param kyaStorageFolderName セットする kyaStorageFolderName
	 */
	public void setKyaStorageFolderName(String kyaStorageFolderName) {
		this.kyaStorageFolderName = kyaStorageFolderName;
	}

	/**
	 * @return kyaStorageFolderName
	 */
	@Column("kya_storage_folder_name")
	public String getKyaStorageFolderName() {
		return kyaStorageFolderName;
	}

	/**
	 * @param kyaReservationMailDays セットする kyaReservationMailDays
	 */
	public void setKyaReservationMailDays(Integer kyaReservationMailDays) {
		this.kyaReservationMailDays = kyaReservationMailDays;
	}

	/**
	 * @return kyaReservationMailDays
	 */
	@Column("kya_reservation_mail_days")
	public Integer getKyaReservationMailDays() {
		return kyaReservationMailDays;
	}

	/**
	 * @param kyaMyTenpo セットする kyaMyTenpo
	 */
	public void setKyaMyTenpo(Integer kyaMyTenpo) {
		this.kyaMyTenpo = kyaMyTenpo;
	}

	/**
	 * @return kyaMyTenpo
	 */
	@Column("kya_my_tenpo")
	public Integer getKyaMyTenpo() {
		return kyaMyTenpo;
	}

	/**
	 * @param kyaVisitAvg セットする kyaVisitAvg
	 */
	public void setKyaVisitAvg(Integer kyaVisitAvg) {
		this.kyaVisitAvg = kyaVisitAvg;
	}

	/**
	 * @return kyaVisitAvg
	 */
	@Column("kya_visit_avg")
	public Integer getKyaVisitAvg() {
		return kyaVisitAvg;
	}

	/**
	 * @param kyaKaiinFirstLoginFlg セットする kyaKaiinFirstLoginFlg
	 */
	public void setKyaKaiinFirstLoginFlg(boolean kyaKaiinFirstLoginFlg) {
		this.kyaKaiinFirstLoginFlg = kyaKaiinFirstLoginFlg;
	}

	/**
	 * @return kyaKaiinFirstLoginFlg
	 */
	@Column("kya_kaiin_first_login_flg")
	public boolean isKyaKaiinFirstLoginFlg() {
		return kyaKaiinFirstLoginFlg;
	}

	/**
	 * @param regKbn セットする regKbn
	 */
	public void setRegKbn(String regKbn) {
		this.regKbn = regKbn;
	}

	/**
	 * @return regKbn
	 */
	@Column("reg_kbn")
	public String getRegKbn() {
		return regKbn;
	}

	/**
	 * @param kyaKarte セットする kyaKarte
	 */
	public void setKyaKarte(String kyaKarte) {
		this.kyaKarte = kyaKarte;
	}

	/**
	 * @return kyaKarte
	 */
	@Column("kya_karte")
	public String getKyaKarte() {
		return kyaKarte;
	}

	/**
	 * @param kyaKarteUpdUser セットする kyaKarteUpdUser
	 */
	public void setKyaKarteUpdUser(String kyaKarteUpdUser) {
		this.kyaKarteUpdUser = kyaKarteUpdUser;
	}

	/**
	 * @return kyaKarteUpdUser
	 */
	@Column("kya_karte_upd_user")
	public String getKyaKarteUpdUser() {
		return kyaKarteUpdUser;
	}

	/**
	 * @param kyaKarteUpdDate セットする kyaKarteUpdDate
	 */
	public void setKyaKarteUpdDate(Timestamp kyaKarteUpdDate) {
		this.kyaKarteUpdDate = kyaKarteUpdDate;
	}

	/**
	 * @return kyaKarteUpdDate
	 */
	@Column("kya_karte_upd_date")
	public Timestamp getKyaKarteUpdDate() {
		return kyaKarteUpdDate;
	}

	/**
	 * @param kyaAge セットする kyaAge
	 */
	public void setKyaAge(Integer kyaAge) {
		this.kyaAge = kyaAge;
	}

	/**
	 * @return kyaAge
	 */
	@Column("kya_age")
	public Integer getKyaAge() {
		return kyaAge;
	}

	/**
	 * @param kyaTempBirthday セットする kyaTempBirthday
	 */
	public void setKyaTempBirthday(Date kyaTempBirthday) {
		this.kyaTempBirthday = kyaTempBirthday;
	}

	/**
	 * @return kyaTempBirthday
	 */
	@Column("kya_temp_birthday")
	public Date getKyaTempBirthday() {
		return kyaTempBirthday;
	}

	/**
	 * @param kyaTelSearch セットする kyaTelSearch
	 */
	public void setKyaTelSearch(String kyaTelSearch) {
		this.kyaTelSearch = kyaTelSearch;
	}

	/**
	 * @return kyaTelSearch
	 */
	@Column("kya_tel_search")
	public String getKyaTelSearch() {
		return kyaTelSearch;
	}

	/**
	 * @param kyaPublicKaiinNo セットする kyaPublicKaiinNo
	 */
	public void setKyaPublicKaiinNo(String kyaPublicKaiinNo) {
		this.kyaPublicKaiinNo = kyaPublicKaiinNo;
	}

	/**
	 * @return kyaPublicKaiinNo
	 */
	@Column("kya_public_kaiin_no")
	public String getKyaPublicKaiinNo() {
		return kyaPublicKaiinNo;
	}

	/**
	 * @param kyaRegOfficeCd セットする kyaRegOfficeCd
	 */
	public void setKyaRegOfficeCd(Integer kyaRegOfficeCd) {
		this.kyaRegOfficeCd = kyaRegOfficeCd;
	}

	/**
	 * @return kyaRegOfficeCd
	 */
	@Column("kya_reg_office_cd")
	public Integer getKyaRegOfficeCd() {
		return kyaRegOfficeCd;
	}

	/**
	 * @param kyaDelDate セットする kyaDelDate
	 */
	public void setKyaDelDate(Timestamp kyaDelDate) {
		this.kyaDelDate = kyaDelDate;
	}

	/**
	 * @return kyaDelDate
	 */
	@Column("kya_del_date")
	public Timestamp getKyaDelDate() {
		return kyaDelDate;
	}

	/**
	 * @return kyaDmFlg
	 */
	@Column("kya_dm_flg")
	public boolean isKyaDmFlg() {
		return kyaDmFlg;
	}

	/**
	 * @param kyaDmFlg セットする kyaDmFlg
	 */
	public void setKyaDmFlg(boolean kyaDmFlg) {
		this.kyaDmFlg = kyaDmFlg;
	}
}
