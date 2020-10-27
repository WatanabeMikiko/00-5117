package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * 契約書発行データDTO
 * @author shirokawa
 */
@Bean(table="contract_issue")
public class ContractIssueDto implements Serializable{

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 3711385449596374786L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;
	/**
	 * 店舗コード
	 */
	private Integer officeCd;
	/**
	 * 端末ID
	 */
	private String termId;
	/**
	 * 予約コード
	 */
	private Long reservationCd;
	/**
	 * 受信日付
	 */
	private Timestamp receiveDate;
	/**
	 * 予約年月日
	 */
	private Timestamp reservationDate;
	/**
	 * 予約開始時間
	 */
	private Timestamp reservationStartTime;
	/**
	 * 会員番号
	 */
	private String kaiinNo;
	/**
	 * 受信時の顧客名
	 */
	private String receiveKyaName;
	/**
	 * 担当者ID
	 */
	private String tantouId;
	/**
	 * 受信時の担当者名
	 */
	private String receiveTantouName;
	/**
	 * 入会金合計金額
	 */
	private Integer entranceFeeTotal;
	/**
	 * 最大利用期限
	 */
	private Timestamp maxLimitDate;
	/**
	 * 契約書発行設定フラグ
	 */
	private boolean contractIssueFlag;
	/**
	 * 印字用 契約書番号
	 */
	private String ciPrintContractNo;
	/**
	 * 印字用 担当者名
	 */
	private String ciPrintTantouName;
	/**
	 * 印字用 契約日
	 */
	private Timestamp ciPrintContractDate;
	/**
	 * 印字用 顧客 公開会員番号
	 */
	private String ciPrintKyaPublicKaiinNo;
	/**
	 * 印字用 顧客 顧客名
	 */
	private String ciPrintKyaName;
	/**
	 * 印字用 顧客 顧客名印字フラグ
	 */
	private boolean ciPrintKyaNamePrintFlag;
	/**
	 * 印字用 顧客 フリガナ
	 */
	private String ciPrintKyaFurigana;
	/**
	 * 印字用 顧客 誕生日
	 */
	private Timestamp ciPrintKyaBirthday;
	/**
	 * 印字用 顧客 誕生日和暦フラグ
	 */
	private boolean ciPrintKyaBirthdayWarekiFlag;
	/**
	 * 印字用 顧客 郵便番号
	 */
	private String ciPrintKyaPostNo;
	/**
	 * 印字用 顧客 住所
	 */
	private String ciPrintKyaAddress;
	/**
	 * 印字用 顧客 電話番号
	 */
	private String ciPrintKyaTel;
	/**
	 * 印字用 顧客 職業コード
	 */
	private String ciPrintKyaSyokugyoCd;
	/**
	 * 印字用 顧客 勤務先名
	 */
	private String ciPrintKyaKinmuSakiMei;
	/**
	 * 印字用 顧客 勤務先郵便番号
	 */
	private String ciPrintKyaKinmuSakiPost;
	/**
	 * 印字用 顧客 勤務先住所
	 */
	private String ciPrintKyaKinmuSakiAdd;
	/**
	 * 印字用 入会期間（開始）
	 */
	private Timestamp ciPrintEntranceStartDate;
	/**
	 * 印字用 入会期間（終了）
	 */
	private Timestamp ciPrintEntranceEndDate;
	/**
	 * 印字用 役務提供期間（開始）
	 */
	private Timestamp ciPrintServiceStartDate;
	/**
	 * 印字用 役務提供期間（終了）
	 */
	private Timestamp ciPrintServiceEndDate;
	/**
	 * 印字用 お支払 お支払方法区分
	 */
	private String ciPrintPaymentKbn;
	/**
	 * 印字用 お支払 お支払時期
	 */
	private Timestamp ciPrintPaymentDate;
	/**
	 * 印字用 お支払 引落日
	 */
	private Integer ciPrintPaymentDebitDay;
	/**
	 * 印字用 お支払 お支払回数
	 */
	private Integer ciPrintPaymentCount;
	/**
	 * 印字用 お支払 クレジット会社名
	 */
	private String ciPrintPaymentCreditCompanyName;
	/**
	 * 印字用 お支払 金額（初回）
	 */
	private Integer ciPrintPaymentAmountFirst;
	/**
	 * 印字用 お支払 金額（最終回）
	 */
	private Integer ciPrintPaymentAmountLast;
	/**
	 * 印字用 お支払 金額（通常各回）
	 */
	private Integer ciPrintPaymentAmountUsually;
	/**
	 * 印字用 お支払 その他の中
	 */
	private String ciPrintPaymentOther;
	/**
	 * 印字用 お支払 金額
	 */
	private Integer ciPrintPaymentAmount;
	/**
	 * 印字用 お支払2 有効
	 */
	private boolean ciPrintPayment2Enable;
	/**
	 * 印字用 お支払2 お支払方法区分
	 */
	private String ciPrintPayment2Kbn;
	/**
	 * 印字用 お支払2 お支払時期
	 */
	private Timestamp ciPrintPayment2Date;
	/**
	 * 印字用 お支払2 お支払回数
	 */
	private Integer ciPrintPayment2Count;
	/**
	 * 印字用 お支払2 その他の中
	 */
	private String ciPrintPayment2Other;
	/**
	 * 印字用 お支払2 金額
	 */
	private Integer ciPrintPayment2Amount;
	/**
	 * 印字用 お支払3 有効
	 */
	private boolean ciPrintPayment3Enable;
	/**
	 * 印字用 お支払3 お支払方法区分
	 */
	private String ciPrintPayment3Kbn;
	/**
	 * 印字用 お支払3 お支払時期
	 */
	private Timestamp ciPrintPayment3Date;
	/**
	 * 印字用 お支払3 お支払回数
	 */
	private Integer ciPrintPayment3Count;
	/**
	 * 印字用 お支払3 その他の中
	 */
	private String ciPrintPayment3Other;
	/**
	 * 印字用 お支払3 金額
	 */
	private Integer ciPrintPayment3Amount;
	/**
	 * 印字用 会社情報 法人名
	 */
	private String ciPrintCorporateName;
	/**
	 * 印字用 会社情報 代表者名
	 */
	private String ciPrintCorporateRepresentativeName;
	/**
	 * 印字用 会社情報 郵便番号
	 */
	private String ciPrintCorporatePostNo;
	/**
	 * 印字用 会社情報 住所
	 */
	private String ciPrintCorporateAddress;
	/**
	 * 印字用 会社情報 電話
	 */
	private String ciPrintCorporateTel;
	/**
	 * 印字用 会社情報（販売者）設定フラグ
	 */
	private boolean ciPrintCorporateSellerFlag;
	/**
	 * 印字用 会社情報（販売者） 法人名
	 */
	private String ciPrintCorporateSellerName;
	/**
	 * 印字用 会社情報（販売者） 代表者名
	 */
	private String ciPrintCorporateSellerRepresentativeName;
	/**
	 * 印字用 会社情報（販売者） 郵便番号
	 */
	private String ciPrintCorporateSellerPostNo;
	/**
	 * 印字用 会社情報（販売者） 住所
	 */
	private String ciPrintCorporateSellerAddress;
	/**
	 * 印字用 会社情報（販売者） 電話
	 */
	private String ciPrintCorporateSellerTel;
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

	/*
	 * 表示項目
	 */
	/**
	 * 削除チェックボックスの入力値
	 */
	private boolean delflg;
	/**
	 * 顧客コード
	 */
	private Integer kokyakuCd;
	/**
	 * 公開会員番号
	 */
	private String kyaPublicKaiinNo;
	/**
	 * 顧客名
	 */
	private String kyaName;
	/**
	 * 担当者名
	 */
	private String tantouName;

	/**
	 * @return companyCd
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd セットする companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return officeCd
	 */
	@Column("office_cd")
	public Integer getOfficeCd() {
		return officeCd;
	}

	/**
	 * @param officeCd セットする officeCd
	 */
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	/**
	 * @return termId
	 */
	@Column("term_id")
	public String getTermId() {
		return termId;
	}

	/**
	 * @param termId セットする termId
	 */
	public void setTermId(String termId) {
		this.termId = termId;
	}

	/**
	 * @return reservationCd
	 */
	@Column("reservation_cd")
	public Long getReservationCd() {
		return reservationCd;
	}

	/**
	 * @param reservationCd セットする reservationCd
	 */
	public void setReservationCd(Long reservationCd) {
		this.reservationCd = reservationCd;
	}

	/**
	 * @return receiveDate
	 */
	@Column("receive_date")
	public Timestamp getReceiveDate() {
		return receiveDate;
	}

	/**
	 * @param receiveDate セットする receiveDate
	 */
	public void setReceiveDate(Timestamp receiveDate) {
		this.receiveDate = receiveDate;
	}

	/**
	 * @return reservationDate
	 */
	@Column("reservation_date")
	public Timestamp getReservationDate() {
		return reservationDate;
	}

	/**
	 * @param reservationDate セットする reservationDate
	 */
	public void setReservationDate(Timestamp reservationDate) {
		this.reservationDate = reservationDate;
	}

	/**
	 * @return reservationStartTime
	 */
	@Column("reservation_start_time")
	public Timestamp getReservationStartTime() {
		return reservationStartTime;
	}

	/**
	 * @param reservationStartTime セットする reservationStartTime
	 */
	public void setReservationStartTime(Timestamp reservationStartTime) {
		this.reservationStartTime = reservationStartTime;
	}

	/**
	 * @return kaiinNo
	 */
	@Column("kaiin_no")
	public String getKaiinNo() {
		return kaiinNo;
	}

	/**
	 * @param kaiinNo セットする kaiinNo
	 */
	public void setKaiinNo(String kaiinNo) {
		this.kaiinNo = kaiinNo;
	}

	/**
	 * @return receiveKyaName
	 */
	@Column("receive_kya_name")
	public String getReceiveKyaName() {
		return receiveKyaName;
	}

	/**
	 * @param receiveKyaName セットする receiveKyaName
	 */
	public void setReceiveKyaName(String receiveKyaName) {
		this.receiveKyaName = receiveKyaName;
	}

	/**
	 * @return tantouId
	 */
	@Column("tantou_id")
	public String getTantouId() {
		return tantouId;
	}

	/**
	 * @param tantouId セットする tantouId
	 */
	public void setTantouId(String tantouId) {
		this.tantouId = tantouId;
	}

	/**
	 * @return receiveTantouName
	 */
	@Column("receive_tantou_name")
	public String getReceiveTantouName() {
		return receiveTantouName;
	}

	/**
	 * @param receiveTantouName セットする receiveTantouName
	 */
	public void setReceiveTantouName(String receiveTantouName) {
		this.receiveTantouName = receiveTantouName;
	}

	/**
	 * @return entranceFeeTotal
	 */
	@Column("entrance_fee_total")
	public Integer getEntranceFeeTotal() {
		return entranceFeeTotal;
	}

	/**
	 * @param entranceFeeTotal セットする entranceFeeTotal
	 */
	public void setEntranceFeeTotal(Integer entranceFeeTotal) {
		this.entranceFeeTotal = entranceFeeTotal;
	}

	/**
	 * @return maxLimitDate
	 */
	@Column("max_limit_date")
	public Timestamp getMaxLimitDate() {
		return maxLimitDate;
	}

	/**
	 * @param maxLimitDate セットする maxLimitDate
	 */
	public void setMaxLimitDate(Timestamp maxLimitDate) {
		this.maxLimitDate = maxLimitDate;
	}

	/**
	 * @return contractIssueFlag
	 */
	@Column("contract_issue_flag")
	public boolean isContractIssueFlag() {
		return contractIssueFlag;
	}

	/**
	 * @param contractIssueFlag セットする contractIssueFlag
	 */
	public void setContractIssueFlag(boolean contractIssueFlag) {
		this.contractIssueFlag = contractIssueFlag;
	}

	/**
	 * @return ciPrintContractNo
	 */
	@Column("ci_print_contract_no")
	public String getCiPrintContractNo() {
		return ciPrintContractNo;
	}

	/**
	 * @param ciPrintContractNo セットする ciPrintContractNo
	 */
	public void setCiPrintContractNo(String ciPrintContractNo) {
		this.ciPrintContractNo = ciPrintContractNo;
	}

	/**
	 * @return ciPrintTantouName
	 */
	@Column("ci_print_tantou_name")
	public String getCiPrintTantouName() {
		return ciPrintTantouName;
	}

	/**
	 * @param ciPrintTantouName セットする ciPrintTantouName
	 */
	public void setCiPrintTantouName(String ciPrintTantouName) {
		this.ciPrintTantouName = ciPrintTantouName;
	}

	/**
	 * @return ciPrintContractDate
	 */
	@Column("ci_print_contract_date")
	public Timestamp getCiPrintContractDate() {
		return ciPrintContractDate;
	}

	/**
	 * @param ciPrintContractDate セットする ciPrintContractDate
	 */
	public void setCiPrintContractDate(Timestamp ciPrintContractDate) {
		this.ciPrintContractDate = ciPrintContractDate;
	}

	/**
	 * @return ciPrintKyaPublicKaiinNo
	 */
	@Column("ci_print_kya_public_kaiin_no")
	public String getCiPrintKyaPublicKaiinNo() {
		return ciPrintKyaPublicKaiinNo;
	}

	/**
	 * @param ciPrintKyaPublicKaiinNo セットする ciPrintKyaPublicKaiinNo
	 */
	public void setCiPrintKyaPublicKaiinNo(String ciPrintKyaPublicKaiinNo) {
		this.ciPrintKyaPublicKaiinNo = ciPrintKyaPublicKaiinNo;
	}

	/**
	 * @return ciPrintKyaName
	 */
	@Column("ci_print_kya_name")
	public String getCiPrintKyaName() {
		return ciPrintKyaName;
	}

	/**
	 * @param ciPrintKyaName セットする ciPrintKyaName
	 */
	public void setCiPrintKyaName(String ciPrintKyaName) {
		this.ciPrintKyaName = ciPrintKyaName;
	}

	/**
	 * @return ciPrintKyaNamePrintFlag
	 */
	@Column("ci_print_kya_name_print_flag")
	public boolean isCiPrintKyaNamePrintFlag() {
		return ciPrintKyaNamePrintFlag;
	}

	/**
	 * @param ciPrintKyaNamePrintFlag セットする ciPrintKyaNamePrintFlag
	 */
	public void setCiPrintKyaNamePrintFlag(boolean ciPrintKyaNamePrintFlag) {
		this.ciPrintKyaNamePrintFlag = ciPrintKyaNamePrintFlag;
	}

	/**
	 * @return ciPrintKyaFurigana
	 */
	@Column("ci_print_kya_furigana")
	public String getCiPrintKyaFurigana() {
		return ciPrintKyaFurigana;
	}

	/**
	 * @param ciPrintKyaFurigana セットする ciPrintKyaFurigana
	 */
	public void setCiPrintKyaFurigana(String ciPrintKyaFurigana) {
		this.ciPrintKyaFurigana = ciPrintKyaFurigana;
	}

	/**
	 * @return ciPrintKyaBirthday
	 */
	@Column("ci_print_kya_birthday")
	public Timestamp getCiPrintKyaBirthday() {
		return ciPrintKyaBirthday;
	}

	/**
	 * @param ciPrintKyaBirthday セットする ciPrintKyaBirthday
	 */
	public void setCiPrintKyaBirthday(Timestamp ciPrintKyaBirthday) {
		this.ciPrintKyaBirthday = ciPrintKyaBirthday;
	}

	/**
	 * @return ciPrintKyaBirthdayWarekiFlag
	 */
	@Column("ci_print_kya_birthday_wareki_flag")
	public boolean isCiPrintKyaBirthdayWarekiFlag() {
		return ciPrintKyaBirthdayWarekiFlag;
	}

	/**
	 * @param ciPrintKyaBirthdayWarekiFlag セットする ciPrintKyaBirthdayWarekiFlag
	 */
	public void setCiPrintKyaBirthdayWarekiFlag(
			boolean ciPrintKyaBirthdayWarekiFlag) {
		this.ciPrintKyaBirthdayWarekiFlag = ciPrintKyaBirthdayWarekiFlag;
	}

	/**
	 * @return ciPrintKyaPostNo
	 */
	@Column("ci_print_kya_post_no")
	public String getCiPrintKyaPostNo() {
		return ciPrintKyaPostNo;
	}

	/**
	 * @param ciPrintKyaPostNo セットする ciPrintKyaPostNo
	 */
	public void setCiPrintKyaPostNo(String ciPrintKyaPostNo) {
		this.ciPrintKyaPostNo = ciPrintKyaPostNo;
	}

	/**
	 * @return ciPrintKyaAddress
	 */
	@Column("ci_print_kya_address")
	public String getCiPrintKyaAddress() {
		return ciPrintKyaAddress;
	}

	/**
	 * @param ciPrintKyaAddress セットする ciPrintKyaAddress
	 */
	public void setCiPrintKyaAddress(String ciPrintKyaAddress) {
		this.ciPrintKyaAddress = ciPrintKyaAddress;
	}

	/**
	 * @return ciPrintKyaTel
	 */
	@Column("ci_print_kya_tel")
	public String getCiPrintKyaTel() {
		return ciPrintKyaTel;
	}

	/**
	 * @param ciPrintKyaTel セットする ciPrintKyaTel
	 */
	public void setCiPrintKyaTel(String ciPrintKyaTel) {
		this.ciPrintKyaTel = ciPrintKyaTel;
	}

	/**
	 * @return ciPrintKyaSyokugyoCd
	 */
	@Column("ci_print_kya_syokugyo_cd")
	public String getCiPrintKyaSyokugyoCd() {
		return ciPrintKyaSyokugyoCd;
	}

	/**
	 * @param ciPrintKyaSyokugyoCd セットする ciPrintKyaSyokugyoCd
	 */
	public void setCiPrintKyaSyokugyoCd(String ciPrintKyaSyokugyoCd) {
		this.ciPrintKyaSyokugyoCd = ciPrintKyaSyokugyoCd;
	}

	/**
	 * @return ciPrintKyaKinmuSakiMei
	 */
	@Column("ci_print_kya_kinmu_saki_mei")
	public String getCiPrintKyaKinmuSakiMei() {
		return ciPrintKyaKinmuSakiMei;
	}

	/**
	 * @param ciPrintKyaKinmuSakiMei セットする ciPrintKyaKinmuSakiMei
	 */
	public void setCiPrintKyaKinmuSakiMei(String ciPrintKyaKinmuSakiMei) {
		this.ciPrintKyaKinmuSakiMei = ciPrintKyaKinmuSakiMei;
	}

	/**
	 * @return ciPrintKyaKinmuSakiPost
	 */
	@Column("ci_print_kya_kinmu_saki_post")
	public String getCiPrintKyaKinmuSakiPost() {
		return ciPrintKyaKinmuSakiPost;
	}

	/**
	 * @param ciPrintKyaKinmuSakiPost セットする ciPrintKyaKinmuSakiPost
	 */
	public void setCiPrintKyaKinmuSakiPost(String ciPrintKyaKinmuSakiPost) {
		this.ciPrintKyaKinmuSakiPost = ciPrintKyaKinmuSakiPost;
	}

	/**
	 * @return ciPrintKyaKinmuSakiAdd
	 */
	@Column("ci_print_kya_kinmu_saki_add")
	public String getCiPrintKyaKinmuSakiAdd() {
		return ciPrintKyaKinmuSakiAdd;
	}

	/**
	 * @param ciPrintKyaKinmuSakiAdd セットする ciPrintKyaKinmuSakiAdd
	 */
	public void setCiPrintKyaKinmuSakiAdd(String ciPrintKyaKinmuSakiAdd) {
		this.ciPrintKyaKinmuSakiAdd = ciPrintKyaKinmuSakiAdd;
	}

	/**
	 * @return ciPrintEntranceStartDate
	 */
	@Column("ci_print_entrance_start_date")
	public Timestamp getCiPrintEntranceStartDate() {
		return ciPrintEntranceStartDate;
	}

	/**
	 * @param ciPrintEntranceStartDate セットする ciPrintEntranceStartDate
	 */
	public void setCiPrintEntranceStartDate(Timestamp ciPrintEntranceStartDate) {
		this.ciPrintEntranceStartDate = ciPrintEntranceStartDate;
	}

	/**
	 * @return ciPrintEntranceEndDate
	 */
	@Column("ci_print_entrance_end_date")
	public Timestamp getCiPrintEntranceEndDate() {
		return ciPrintEntranceEndDate;
	}

	/**
	 * @param ciPrintEntranceEndDate セットする ciPrintEntranceEndDate
	 */
	public void setCiPrintEntranceEndDate(Timestamp ciPrintEntranceEndDate) {
		this.ciPrintEntranceEndDate = ciPrintEntranceEndDate;
	}

	/**
	 * @return ciPrintServiceStartDate
	 */
	@Column("ci_print_service_start_date")
	public Timestamp getCiPrintServiceStartDate() {
		return ciPrintServiceStartDate;
	}

	/**
	 * @param ciPrintServiceStartDate セットする ciPrintServiceStartDate
	 */
	public void setCiPrintServiceStartDate(Timestamp ciPrintServiceStartDate) {
		this.ciPrintServiceStartDate = ciPrintServiceStartDate;
	}

	/**
	 * @return ciPrintServiceEndDate
	 */
	@Column("ci_print_service_end_date")
	public Timestamp getCiPrintServiceEndDate() {
		return ciPrintServiceEndDate;
	}

	/**
	 * @param ciPrintServiceEndDate セットする ciPrintServiceEndDate
	 */
	public void setCiPrintServiceEndDate(Timestamp ciPrintServiceEndDate) {
		this.ciPrintServiceEndDate = ciPrintServiceEndDate;
	}

	/**
	 * @return ciPrintPaymentKbn
	 */
	@Column("ci_print_payment_kbn")
	public String getCiPrintPaymentKbn() {
		return ciPrintPaymentKbn;
	}

	/**
	 * @param ciPrintPaymentKbn セットする ciPrintPaymentKbn
	 */
	public void setCiPrintPaymentKbn(String ciPrintPaymentKbn) {
		this.ciPrintPaymentKbn = ciPrintPaymentKbn;
	}

	/**
	 * @return ciPrintPaymentDate
	 */
	@Column("ci_print_payment_date")
	public Timestamp getCiPrintPaymentDate() {
		return ciPrintPaymentDate;
	}

	/**
	 * @param ciPrintPaymentDate セットする ciPrintPaymentDate
	 */
	public void setCiPrintPaymentDate(Timestamp ciPrintPaymentDate) {
		this.ciPrintPaymentDate = ciPrintPaymentDate;
	}

	/**
	 * @return ciPrintPaymentDebitDay
	 */
	@Column("ci_print_payment_debit_day")
	public Integer getCiPrintPaymentDebitDay() {
		return ciPrintPaymentDebitDay;
	}

	/**
	 * @param ciPrintPaymentDebitDay セットする ciPrintPaymentDebitDay
	 */
	public void setCiPrintPaymentDebitDay(Integer ciPrintPaymentDebitDay) {
		this.ciPrintPaymentDebitDay = ciPrintPaymentDebitDay;
	}

	/**
	 * @return ciPrintPaymentCount
	 */
	@Column("ci_print_payment_count")
	public Integer getCiPrintPaymentCount() {
		return ciPrintPaymentCount;
	}

	/**
	 * @param ciPrintPaymentCount セットする ciPrintPaymentCount
	 */
	public void setCiPrintPaymentCount(Integer ciPrintPaymentCount) {
		this.ciPrintPaymentCount = ciPrintPaymentCount;
	}

	/**
	 * @return ciPrintPaymentCreditCompanyName
	 */
	@Column("ci_print_payment_credit_company_name")
	public String getCiPrintPaymentCreditCompanyName() {
		return ciPrintPaymentCreditCompanyName;
	}

	/**
	 * @param ciPrintPaymentCreditCompanyName セットする ciPrintPaymentCreditCompanyName
	 */
	public void setCiPrintPaymentCreditCompanyName(
			String ciPrintPaymentCreditCompanyName) {
		this.ciPrintPaymentCreditCompanyName = ciPrintPaymentCreditCompanyName;
	}

	/**
	 * @return ciPrintPaymentAmountFirst
	 */
	@Column("ci_print_payment_amount_first")
	public Integer getCiPrintPaymentAmountFirst() {
		return ciPrintPaymentAmountFirst;
	}

	/**
	 * @param ciPrintPaymentAmountFirst セットする ciPrintPaymentAmountFirst
	 */
	public void setCiPrintPaymentAmountFirst(Integer ciPrintPaymentAmountFirst) {
		this.ciPrintPaymentAmountFirst = ciPrintPaymentAmountFirst;
	}

	/**
	 * @return ciPrintPaymentAmountLast
	 */
	@Column("ci_print_payment_amount_last")
	public Integer getCiPrintPaymentAmountLast() {
		return ciPrintPaymentAmountLast;
	}

	/**
	 * @param ciPrintPaymentAmountLast セットする ciPrintPaymentAmountLast
	 */
	public void setCiPrintPaymentAmountLast(Integer ciPrintPaymentAmountLast) {
		this.ciPrintPaymentAmountLast = ciPrintPaymentAmountLast;
	}

	/**
	 * @return ciPrintPaymentAmountUsually
	 */
	@Column("ci_print_payment_amount_usually")
	public Integer getCiPrintPaymentAmountUsually() {
		return ciPrintPaymentAmountUsually;
	}

	/**
	 * @param ciPrintPaymentAmountUsually セットする ciPrintPaymentAmountUsually
	 */
	public void setCiPrintPaymentAmountUsually(
			Integer ciPrintPaymentAmountUsually) {
		this.ciPrintPaymentAmountUsually = ciPrintPaymentAmountUsually;
	}

	/**
	 * @return ciPrintCorporateName
	 */
	@Column("ci_print_corporate_name")
	public String getCiPrintCorporateName() {
		return ciPrintCorporateName;
	}

	/**
	 * @param ciPrintCorporateName セットする ciPrintCorporateName
	 */
	public void setCiPrintCorporateName(String ciPrintCorporateName) {
		this.ciPrintCorporateName = ciPrintCorporateName;
	}

	/**
	 * @return ciPrintCorporateRepresentativeName
	 */
	@Column("ci_print_corporate_representative_name")
	public String getCiPrintCorporateRepresentativeName() {
		return ciPrintCorporateRepresentativeName;
	}

	/**
	 * @param ciPrintCorporateRepresentativeName セットする ciPrintCorporateRepresentativeName
	 */
	public void setCiPrintCorporateRepresentativeName(
			String ciPrintCorporateRepresentativeName) {
		this.ciPrintCorporateRepresentativeName = ciPrintCorporateRepresentativeName;
	}

	/**
	 * @return ciPrintCorporatePostNo
	 */
	@Column("ci_print_corporate_post_no")
	public String getCiPrintCorporatePostNo() {
		return ciPrintCorporatePostNo;
	}

	/**
	 * @param ciPrintCorporatePostNo セットする ciPrintCorporatePostNo
	 */
	public void setCiPrintCorporatePostNo(String ciPrintCorporatePostNo) {
		this.ciPrintCorporatePostNo = ciPrintCorporatePostNo;
	}

	/**
	 * @return ciPrintCorporateAddress
	 */
	@Column("ci_print_corporate_address")
	public String getCiPrintCorporateAddress() {
		return ciPrintCorporateAddress;
	}

	/**
	 * @param ciPrintCorporateAddress セットする ciPrintCorporateAddress
	 */
	public void setCiPrintCorporateAddress(String ciPrintCorporateAddress) {
		this.ciPrintCorporateAddress = ciPrintCorporateAddress;
	}

	/**
	 * @return ciPrintCorporateTel
	 */
	@Column("ci_print_corporate_tel")
	public String getCiPrintCorporateTel() {
		return ciPrintCorporateTel;
	}

	/**
	 * @param ciPrintCorporateTel セットする ciPrintCorporateTel
	 */
	public void setCiPrintCorporateTel(String ciPrintCorporateTel) {
		this.ciPrintCorporateTel = ciPrintCorporateTel;
	}

	/**
	 * @return ciPrintCorporateSellerFlag
	 */
	@Column("ci_print_corporate_seller_flag")
	public boolean isCiPrintCorporateSellerFlag() {
		return ciPrintCorporateSellerFlag;
	}

	/**
	 * @param ciPrintCorporateSellerFlag セットする ciPrintCorporateSellerFlag
	 */
	public void setCiPrintCorporateSellerFlag(boolean ciPrintCorporateSellerFlag) {
		this.ciPrintCorporateSellerFlag = ciPrintCorporateSellerFlag;
	}

	/**
	 * @return ciPrintCorporateSellerName
	 */
	@Column("ci_print_corporate_seller_name")
	public String getCiPrintCorporateSellerName() {
		return ciPrintCorporateSellerName;
	}

	/**
	 * @param ciPrintCorporateSellerName セットする ciPrintCorporateSellerName
	 */
	public void setCiPrintCorporateSellerName(String ciPrintCorporateSellerName) {
		this.ciPrintCorporateSellerName = ciPrintCorporateSellerName;
	}

	/**
	 * @return ciPrintCorporateSellerRepresentativeName
	 */
	@Column("ci_print_corporate_seller_representative_name")
	public String getCiPrintCorporateSellerRepresentativeName() {
		return ciPrintCorporateSellerRepresentativeName;
	}

	/**
	 * @param ciPrintCorporateSellerRepresentativeName セットする ciPrintCorporateSellerRepresentativeName
	 */
	public void setCiPrintCorporateSellerRepresentativeName(
			String ciPrintCorporateSellerRepresentativeName) {
		this.ciPrintCorporateSellerRepresentativeName = ciPrintCorporateSellerRepresentativeName;
	}

	/**
	 * @return ciPrintCorporateSellerPostNo
	 */
	@Column("ci_print_corporate_seller_post_no")
	public String getCiPrintCorporateSellerPostNo() {
		return ciPrintCorporateSellerPostNo;
	}

	/**
	 * @param ciPrintCorporateSellerPostNo セットする ciPrintCorporateSellerPostNo
	 */
	public void setCiPrintCorporateSellerPostNo(
			String ciPrintCorporateSellerPostNo) {
		this.ciPrintCorporateSellerPostNo = ciPrintCorporateSellerPostNo;
	}

	/**
	 * @return ciPrintCorporateSellerAddress
	 */
	@Column("ci_print_corporate_seller_address")
	public String getCiPrintCorporateSellerAddress() {
		return ciPrintCorporateSellerAddress;
	}

	/**
	 * @param ciPrintCorporateSellerAddress セットする ciPrintCorporateSellerAddress
	 */
	public void setCiPrintCorporateSellerAddress(
			String ciPrintCorporateSellerAddress) {
		this.ciPrintCorporateSellerAddress = ciPrintCorporateSellerAddress;
	}

	/**
	 * @return ciPrintCorporateSellerTel
	 */
	@Column("ci_print_corporate_seller_tel")
	public String getCiPrintCorporateSellerTel() {
		return ciPrintCorporateSellerTel;
	}

	/**
	 * @param ciPrintCorporateSellerTel セットする ciPrintCorporateSellerTel
	 */
	public void setCiPrintCorporateSellerTel(String ciPrintCorporateSellerTel) {
		this.ciPrintCorporateSellerTel = ciPrintCorporateSellerTel;
	}

	/**
	 * @return regUser
	 */
	@Column("reg_user")
	public String getRegUser() {
		return regUser;
	}

	/**
	 * @param regUser セットする regUser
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
	 * @param regDate セットする regDate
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
	 * @param updUser セットする updUser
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
	 * @param timestamp セットする timestamp
	 */
	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	/**
	 * @return delflg
	 */
	public boolean isDelflg() {
		return delflg;
	}

	/**
	 * @param delflg セットする delflg
	 */
	public void setDelflg(boolean delflg) {
		this.delflg = delflg;
	}

	/**
	 * @return kokyakuCd
	 */
	public Integer getKokyakuCd() {
		return kokyakuCd;
	}

	/**
	 * @param kokyakuCd セットする kokyakuCd
	 */
	public void setKokyakuCd(Integer kokyakuCd) {
		this.kokyakuCd = kokyakuCd;
	}

	/**
	 * @return kyaPublicKaiinNo
	 */
	public String getKyaPublicKaiinNo() {
		return kyaPublicKaiinNo;
	}

	/**
	 * @param kyaPublicKaiinNo セットする kyaPublicKaiinNo
	 */
	public void setKyaPublicKaiinNo(String kyaPublicKaiinNo) {
		this.kyaPublicKaiinNo = kyaPublicKaiinNo;
	}

	/**
	 * @return kyaName
	 */
	public String getKyaName() {
		return kyaName;
	}

	/**
	 * @param kyaName セットする kyaName
	 */
	public void setKyaName(String kyaName) {
		this.kyaName = kyaName;
	}

	/**
	 * @return tantouName
	 */
	public String getTantouName() {
		return tantouName;
	}

	/**
	 * @param tantouName セットする tantouName
	 */
	public void setTantouName(String tantouName) {
		this.tantouName = tantouName;
	}

	/**
	 * @return ciPrintPaymentOther
	 */
	@Column("ci_print_payment_other")
	public String getCiPrintPaymentOther() {
		return ciPrintPaymentOther;
	}

	/**
	 * @param ciPrintPaymentOther セットする ciPrintPaymentOther
	 */
	public void setCiPrintPaymentOther(String ciPrintPaymentOther) {
		this.ciPrintPaymentOther = ciPrintPaymentOther;
	}

	/**
	 * @return ciPrintPaymentAmount
	 */
	@Column("ci_print_payment_amount")
	public Integer getCiPrintPaymentAmount() {
		return ciPrintPaymentAmount;
	}

	/**
	 * @param ciPrintPaymentAmount セットする ciPrintPaymentAmount
	 */
	public void setCiPrintPaymentAmount(Integer ciPrintPaymentAmount) {
		this.ciPrintPaymentAmount = ciPrintPaymentAmount;
	}

	/**
	 * @return ciPrintPayment2Enable
	 */
	@Column("ci_print_payment2_enable")
	public boolean isCiPrintPayment2Enable() {
		return ciPrintPayment2Enable;
	}

	/**
	 * @param ciPrintPayment2Enable セットする ciPrintPayment2Enable
	 */
	public void setCiPrintPayment2Enable(boolean ciPrintPayment2Enable) {
		this.ciPrintPayment2Enable = ciPrintPayment2Enable;
	}

	/**
	 * @return ciPrintPayment2Kbn
	 */
	@Column("ci_print_payment2_kbn")
	public String getCiPrintPayment2Kbn() {
		return ciPrintPayment2Kbn;
	}

	/**
	 * @param ciPrintPayment2Kbn セットする ciPrintPayment2Kbn
	 */
	public void setCiPrintPayment2Kbn(String ciPrintPayment2Kbn) {
		this.ciPrintPayment2Kbn = ciPrintPayment2Kbn;
	}

	/**
	 * @return ciPrintPayment2Date
	 */
	@Column("ci_print_payment2_date")
	public Timestamp getCiPrintPayment2Date() {
		return ciPrintPayment2Date;
	}

	/**
	 * @param ciPrintPayment2Date セットする ciPrintPayment2Date
	 */
	public void setCiPrintPayment2Date(Timestamp ciPrintPayment2Date) {
		this.ciPrintPayment2Date = ciPrintPayment2Date;
	}

	/**
	 * @return ciPrintPayment2Count
	 */
	@Column("ci_print_payment2_count")
	public Integer getCiPrintPayment2Count() {
		return ciPrintPayment2Count;
	}

	/**
	 * @param ciPrintPayment2Count セットする ciPrintPayment2Count
	 */
	public void setCiPrintPayment2Count(Integer ciPrintPayment2Count) {
		this.ciPrintPayment2Count = ciPrintPayment2Count;
	}

	/**
	 * @return ciPrintPayment2Other
	 */
	@Column("ci_print_payment2_other")
	public String getCiPrintPayment2Other() {
		return ciPrintPayment2Other;
	}

	/**
	 * @param ciPrintPayment2Other セットする ciPrintPayment2Other
	 */
	public void setCiPrintPayment2Other(String ciPrintPayment2Other) {
		this.ciPrintPayment2Other = ciPrintPayment2Other;
	}

	/**
	 * @return ciPrintPayment2Amount
	 */
	@Column("ci_print_payment2_amount")
	public Integer getCiPrintPayment2Amount() {
		return ciPrintPayment2Amount;
	}

	/**
	 * @param ciPrintPayment2Amount セットする ciPrintPayment2Amount
	 */
	public void setCiPrintPayment2Amount(Integer ciPrintPayment2Amount) {
		this.ciPrintPayment2Amount = ciPrintPayment2Amount;
	}

	/**
	 * @return ciPrintPayment3Enable
	 */
	@Column("ci_print_payment3_enable")
	public boolean isCiPrintPayment3Enable() {
		return ciPrintPayment3Enable;
	}

	/**
	 * @param ciPrintPayment3Enable セットする ciPrintPayment3Enable
	 */
	public void setCiPrintPayment3Enable(boolean ciPrintPayment3Enable) {
		this.ciPrintPayment3Enable = ciPrintPayment3Enable;
	}

	/**
	 * @return ciPrintPayment3Kbn
	 */
	@Column("ci_print_payment3_kbn")
	public String getCiPrintPayment3Kbn() {
		return ciPrintPayment3Kbn;
	}

	/**
	 * @param ciPrintPayment3Kbn セットする ciPrintPayment3Kbn
	 */
	public void setCiPrintPayment3Kbn(String ciPrintPayment3Kbn) {
		this.ciPrintPayment3Kbn = ciPrintPayment3Kbn;
	}

	/**
	 * @return ciPrintPayment3Date
	 */
	@Column("ci_print_payment3_date")
	public Timestamp getCiPrintPayment3Date() {
		return ciPrintPayment3Date;
	}

	/**
	 * @param ciPrintPayment3Date セットする ciPrintPayment3Date
	 */
	public void setCiPrintPayment3Date(Timestamp ciPrintPayment3Date) {
		this.ciPrintPayment3Date = ciPrintPayment3Date;
	}

	/**
	 * @return ciPrintPayment3Count
	 */
	@Column("ci_print_payment3_count")
	public Integer getCiPrintPayment3Count() {
		return ciPrintPayment3Count;
	}

	/**
	 * @param ciPrintPayment3Count セットする ciPrintPayment3Count
	 */
	public void setCiPrintPayment3Count(Integer ciPrintPayment3Count) {
		this.ciPrintPayment3Count = ciPrintPayment3Count;
	}

	/**
	 * @return ciPrintPayment3Other
	 */
	@Column("ci_print_payment3_other")
	public String getCiPrintPayment3Other() {
		return ciPrintPayment3Other;
	}

	/**
	 * @param ciPrintPayment3Other セットする ciPrintPayment3Other
	 */
	public void setCiPrintPayment3Other(String ciPrintPayment3Other) {
		this.ciPrintPayment3Other = ciPrintPayment3Other;
	}

	/**
	 * @return ciPrintPayment3Amount
	 */
	@Column("ci_print_payment3_amount")
	public Integer getCiPrintPayment3Amount() {
		return ciPrintPayment3Amount;
	}

	/**
	 * @param ciPrintPayment3Amount セットする ciPrintPayment3Amount
	 */
	public void setCiPrintPayment3Amount(Integer ciPrintPayment3Amount) {
		this.ciPrintPayment3Amount = ciPrintPayment3Amount;
	}

}
