/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

import jp.co.groony.util.GrDate;

/**
 * 予約Dto
 * @author shirokawa
 *
 */
@Bean(table="reservation")
public class ReservationDto implements Serializable, Cloneable {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = -8689056963616428059L;

	/*-------------------------------------------------------*/
	/*-	メンバ変数											-*/
	/*-------------------------------------------------------*/

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * オフィスコード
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
	 * 予約年月日
	 */
	private Timestamp reservationDate;

	/**
	 * 開始時間
	 */
	private Timestamp reservationStartTime;

	/**
	 * 終了時間
	 */
	private Timestamp reservationEndTime;

	/**
	 * 会員番号
	 */
	private String kaiinNo;

	/**
	 * 顧客名
	 */
	private String kyaName;

	/**
	 * 顧客名（姓）
	 */
	private String kyaNameSei;

	/**
	 * 顧客名（名）
	 */
	private String kyaNameMei;

	/**
	 * 性別
	 */
	private String kyaSex;

	/**
	 * 電話番号
	 */
	private String kyaTel;

	/**
	 * 担当者ID
	 */
	private String tantouId;

	/**
	 * テーブルNO
	 */
	private String tableNo;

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
	 * 変更通知フラグ
	 */
	private boolean updateFlag;

	/**
	 * 変更前の担当者ID（最後に顧客へ通知した担当者）
	 */
	private String originalTantouId;

	/**
	 * 会計済みフラグ（済:true、false:未）
	 */
	private boolean completedFlag;

	/**
	 * 会計したオフィスコード
	 */
	private Integer salOfficeCd;

	/**
	 * 会計した端末ID
	 */
	private String salTermId;

	/**
	 * 会計したレシート番号
	 */
	private Integer salesNo;

	/**
	 * 変更前の担当者名
	 */
	private String originalTantouName;

	/**
	 * 指名フラグ（true：有、false：無）
	 */
	private boolean nominateFlg;

	/**
	 * 予約管理登録フラグ（true：予約管理からの登録、false：LiveMembersからの登録）
	 */
	private boolean managerRegFlg;

	/**
	 * サービスの略称(予約バー表示用)
	 */
	private String abbreviateName;

	/**
	 * 外部取込データ区分
	 */
	private String tentativeDataKbn;

	/**
	 * 仮予約コード
	 */
	private Long tReservationCd;

	/**
	 * キャンセル待ち予約コード
	 */
	private Long wReservationCd;

	/**
	 * キャンセルフラグ
	 */
	private boolean cancelFlag;

	/**
	 * WEB予約（liveMembers、外部予約）からの登録でtrue。カラムmanager_reg_flgは予約をPOSで更新するとtrueになるからweb_reg_flgとは別物
	 */
	private boolean webRegFlg;

	/**
	 * liveMemversからの登録でfalsu、trueの場合は他で登録。
	 */
	private boolean livememResFlg;

	/**
	 * 外部予約からの登録でfalsu、trueの場合は他で登録。
	 */
	private boolean gaibuResFlg;

	/**
	 * レセコン連携用保険区分
	 */
	private String insuranceKbn;

	/**
	 * リマインダーのpush通知結果
	 */
	private String reminderPushResults;

	/**
	 * リマインダーのpush通知日時
	 */
	private Timestamp reminderPushDate;

	/** # 2825 ryu_noguchi add start	 */
	/**
	 * 予約時の設定でメール送信対象判断するフラグ
	 * reservation.change.log.send_mail　がonの場合 true
	 * reservation.change.log.send_mail　がoffまたは設定されていない場合 false
	 */
	private boolean mailSendFlg;
	/** # 2825 ryu_noguchi add end		 */

	/**
	 * 新規予約フォームフラグ（新規予約フォームからの予約の場合true）
	 */
	private boolean newReservationFormFlag;

	/*-------------------------------------------------------*/
	/*-	予約表で使用する項目								-*/
	/*-------------------------------------------------------*/
	/**
	 * 表示ライン
	 */
	private Integer dispLine;

	/**
	 * 担当者名
	 */
	private String tantouName;

	/**
	 * 担当者性別
	 */
	private String tantouSex;

	/**
	 * 性別（表示用）
	 */
	private String kyaSexDisp;

	/**
	 * 予約時間（開始から終了までの時間（分単位で設定））
	 */
	private Integer reservationMinute;

	/**
	 * 営業開始時間を基準にした相対予約開始時間（分単位で設定）
	 */
	private Integer relativeStartMinute;

	/**
	 * 予約詳細リスト
	 */
	private List<ReservationDetailsDto> reservationDetailsItems;

	/**
	 * オフィス来店回数
	 */
	private Integer kviVisitCount;

	/**
	 * 仮予約フラグ
	 */
	private boolean tentativeFlg;

	/**
	 * 割引設定済みフラグ
	 */
	private boolean settingDiscountFlg;

	/**
	 * 割引あり／なしフラグ
	 */
	private boolean discountFlg;

	/*-------------------------------------------------------*/
	/*-	表示項目											-*/
	/*-------------------------------------------------------*/
	/**
	 * 会員向け会社名
	 */
	private String coKaiinSyaMei;

	/**
	 * 店舗名
	 */
	private String ofName;

	/**
	 * 店舗メールアドレス
	 */
	private String ofMail;

	/**
	 * 顧客メールアドレス
	 */
	private String kyaMailAddress;

	/**
	 * 最大空き時間
	 */
	private Timestamp maxEndTime;

	/*-------------------------------------------------------*/
	/*-	Live Members 携帯版で使用する項目					-*/
	/*-------------------------------------------------------*/
	/**
	 * 予約状態
	 */
	private String reservStatus;

	/**
	 * 予約Tel表示区分
	 * 0:Tel,1:-
	 */
	private String reserveTelDispKbn;

	/*-------------------------------------------------------*/
	/*-	Live Members -*/
	/*-------------------------------------------------------*/
	/**
	 * 備考
	 */
	private String reservBikou;

	/**
	 * 予約キャンセル締切期限（予約時間の○時間前までキャンセル可能）
	 */
	private Integer cancelLimitTimeHour;

	/*-------------------------------------------------------*/
	/*-	電子カルテで使用する項目							-*/
	/*-------------------------------------------------------*/
	/**
	 * メモフラグ（メモが登録されている場合true 登録されていない場合false）
	 */
	private boolean karteMemoFlag;
	/**
	 * イメージフラグ（画像が登録されている場合true 登録されていない場合false）
	 */
	private boolean karteImageFlag;

	/*-------------------------------------------------------*/
	/*-	その他項目											-*/
	/*-------------------------------------------------------*/
	/**
	 * 表示順番
	 */
	private Integer dispOrder;

	/**
	 * reservation_staffと結合した際、メイン担当、指名無しならtrue
	 * 予約数と座席数のチェックで使用
	 */
	private boolean mainReservationFlg;

	/**
	 * reservation_staffと結合した際に設定する
	 * スタッフごとの施術開始時間
	 * 指名無しの場合は予約開始時間
	 */
	private Timestamp staffStartTime;

	/**
	 * reservation_staffと結合した際に設定する
	 * スタッフごとの施術終了時間
	 * 指名無しの場合は予約終了時間
	 */
	private Timestamp staffEndTime;

	/**
	 * 総割引額
	 * 会計済み予約ならsales、未会計予約ならsales_tmpを参照
	 * 未会計かつ、会計の保存が無い場合はNULL
	 */
	private Integer rDiscountAll;

	/**
	 * 使用割引券の有無
	 * 会計済み予約ならp_discount_ticket、未会計予約ならp_discount_ticket_tmpを参照
	 */
	private boolean pDiscountTicketExistsFlg;

	/**
	 * 顧客名 ※顧客から取得
	 */
	private String kokyakuKyaName;

	/**
	 * 顧客名(姓) ※顧客から取得
	 */
	private String kokyakuKyaNameSei;

	/**
	 * 顧客名(名)  ※顧客から取得
	 */
	private String kokyakuKyaNameMei;

	/**
	 * 性別 ※顧客から取得
	 */
	private String kokyakuKyaSex;

	/**
	 * 電話番号(携帯) ※顧客から取得
	 */
	private String kokyakuKyaMTel1;

	/**
	 * 電話番号(固定) ※顧客から取得
	 */
	private String kokyakuKyaTel1;

	/**
	 * Firebase Cloud Messaging トークン
	 */
	private String fcmToken;

	/**
	 * 店舗アイキャッチ画像URL
	 */
	private String syoukaiEyeCatchingImgUrl;

	/**
	 * 顧客コード
	 */
	private Integer kokyakuCd;

	private String officeCds;

	private String officeNames;

	private String diagnosisAnswerJSON;

	private String lastInputDateString;

	private String reservationDateString;

	/*-------------------------------------------------------*/
	/*-	メソッド											-*/
	/*-------------------------------------------------------*/

	@Override
	public ReservationDto clone() {

		ReservationDto result = null;

		try {
			result = (ReservationDto) super.clone();
        } catch (CloneNotSupportedException cnse) {
        	//
        }
        return result;
	}


	/**
	 * @return companyCd
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd 設定する companyCd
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
	 * @param officeCd 設定する officeCd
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
	 * @param termId 設定する termId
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
	 * @param reservationCd 設定する reservationCd
	 */
	public void setReservationCd(Long reservationCd) {
		this.reservationCd = reservationCd;
	}

	/**
	 * @return reservationDate
	 */
	@Column("reservation_date")
	public Timestamp getReservationDate() {
		return reservationDate;
	}

	/**
	 * @param reservationDate 設定する reservationDate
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
	 * @param reservationStartTime 設定する reservationStartTime
	 */
	public void setReservationStartTime(Timestamp reservationStartTime) {
		this.reservationStartTime = reservationStartTime;
	}

	/**
	 * @return reservationEndTime
	 */
	@Column("reservation_end_time")
	public Timestamp getReservationEndTime() {
		return reservationEndTime;
	}

	/**
	 * @param reservationEndTime 設定する reservationEndTime
	 */
	public void setReservationEndTime(Timestamp reservationEndTime) {
		this.reservationEndTime = reservationEndTime;
	}

	/**
	 * @return kaiinNo
	 */
	@Column("kaiin_no")
	public String getKaiinNo() {
		return kaiinNo;
	}

	/**
	 * @param kaiinNo 設定する kaiinNo
	 */
	public void setKaiinNo(String kaiinNo) {
		this.kaiinNo = kaiinNo;
	}

	/**
	 * @return kyaName
	 */
	@Column("kya_name")
	public String getKyaName() {
		return kyaName;
	}

	/**
	 * @param kyaName 設定する kyaName
	 */
	public void setKyaName(String kyaName) {
		this.kyaName = kyaName;
	}

	/**
	 * @return kyaNameSei
	 */
	@Column("kya_name_sei")
	public String getKyaNameSei() {
		return kyaNameSei;
	}

	/**
	 * @param kyaNameSei 設定する kyaNameSei
	 */
	public void setKyaNameSei(String kyaNameSei) {
		this.kyaNameSei = kyaNameSei;
	}

	/**
	 * @return kyaNameMei
	 */
	@Column("kya_name_mei")
	public String getKyaNameMei() {
		return kyaNameMei;
	}

	/**
	 * @param kyaNameMei 設定する kyaNameMei
	 */
	public void setKyaNameMei(String kyaNameMei) {
		this.kyaNameMei = kyaNameMei;
	}

	/**
	 * @return kyaSex
	 */
	@Column("kya_sex")
	public String getKyaSex() {
		return kyaSex;
	}

	/**
	 * @param kyaSex 設定する kyaSex
	 */
	public void setKyaSex(String kyaSex) {
		this.kyaSex = kyaSex;
	}

	/**
	 * @return kyaTel
	 */
	@Column("kya_tel")
	public String getKyaTel() {
		return kyaTel;
	}

	/**
	 * @param kyaTel 設定する kyaTel
	 */
	public void setKyaTel(String kyaTel) {
		this.kyaTel = kyaTel;
	}

	/**
	 * @return tantouId
	 */
	@Column("tantou_id")
	public String getTantouId() {
		return tantouId;
	}

	/**
	 * @param tantouId 設定する tantouId
	 */
	public void setTantouId(String tantouId) {
		this.tantouId = tantouId;
	}

	/**
	 * @return tableNo
	 */
	@Column("table_no")
	public String getTableNo() {
		return tableNo;
	}

	/**
	 * @param tableNo 設定する tableNo
	 */
	public void setTableNo(String tableNo) {
		this.tableNo = tableNo;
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
	 * @return relativeStartMinute
	 */
	public Integer getRelativeStartMinute() {
		return relativeStartMinute;
	}

	/**
	 * @param relativeStartMinute 設定する relativeStartMinute
	 */
	public void setRelativeStartMinute(Integer relativeStartMinute) {
		this.relativeStartMinute = relativeStartMinute;
	}

	/**
	 * @return reservationDetailsItems
	 */
	public List<ReservationDetailsDto> getReservationDetailsItems() {
		return reservationDetailsItems;
	}

	/**
	 * @param reservationDetailsItems 設定する reservationDetailsItems
	 */
	public void setReservationDetailsItems(
			List<ReservationDetailsDto> reservationDetailsItems) {
		this.reservationDetailsItems = reservationDetailsItems;
	}

	/**
	 * @return reservationMinute
	 */
	public Integer getReservationMinute() {
		return reservationMinute;
	}

	/**
	 * @param reservationMinute 設定する reservationMinute
	 */
	public void setReservationMinute(Integer reservationMinute) {
		this.reservationMinute = reservationMinute;
	}

	/**
	 * @return dispLine
	 */
	public Integer getDispLine() {
		return dispLine;
	}

	/**
	 * @param dispLine 設定する dispLine
	 */
	public void setDispLine(Integer dispLine) {
		this.dispLine = dispLine;
	}

	/**
	 * @return tantouName
	 */
	public String getTantouName() {
		return tantouName;
	}

	/**
	 * @param tantouName 設定する tantouName
	 */
	public void setTantouName(String tantouName) {
		this.tantouName = tantouName;
	}

	/**
	 * @return tantouSex
	 */
	public String getTantouSex() {
		return tantouSex;
	}

	/**
	 * @param tantouSex 設定する tantouSex
	 */
	public void setTantouSex(String tantouSex) {
		this.tantouSex = tantouSex;
	}

	/**
	 * @return kyaSexDisp
	 */
	public String getKyaSexDisp() {
		return kyaSexDisp;
	}

	/**
	 * @param kyaSexDisp 設定する kyaSexDisp
	 */
	public void setKyaSexDisp(String kyaSexDisp) {
		this.kyaSexDisp = kyaSexDisp;
	}

	/**
	 * @return ofName
	 */
	public String getOfName() {
		return ofName;
	}

	/**
	 * @param ofName セットする ofName
	 */
	public void setOfName(String ofName) {
		this.ofName = ofName;
	}

	/**
	 * @return getReservationStartDateTimeDisp
	 */
	public String getReservationStartDateTimeDisp() {
		return this.reservationStartTime != null ? GrDate.timestampToStr(this.reservationStartTime, "yyyy/MM/dd") + "(" + GrDate.getDayOfWeek(this.reservationStartTime) + ") " + GrDate.timestampToStr(this.reservationStartTime, "HH:mm"): "";
	}

	/**
	 * @return getReservationStartDateDisp
	 */
	public String getReservationStartDateDisp() {
		return this.reservationStartTime != null ? GrDate.timestampToStr(this.reservationStartTime, "yyyy/MM/dd") + "(" + GrDate.getDayOfWeek(this.reservationStartTime) + ") ": "";
	}

	/**
	 * @return ReservationStartTimeDisp
	 */
	public String getReservationStartTimeDisp() {
		return this.reservationStartTime != null ? GrDate.timestampToStr(this.reservationStartTime, "HH:mm") + " から": "";
	}

	/**
	 * @return ofMail
	 */
	public String getOfMail() {
		return ofMail;
	}

	/**
	 * @param ofMail セットする ofMail
	 */
	public void setOfMail(String ofMail) {
		this.ofMail = ofMail;
	}

	/**
	 * @return kyaMailAddress
	 */
	public String getKyaMailAddress() {
		return kyaMailAddress;
	}

	/**
	 * @param kyaMailAddress セットする kyaMailAaddress
	 */
	public void setKyaMailAddress(String kyaMailAddress) {
		this.kyaMailAddress = kyaMailAddress;
	}

	/**
	 * @return coKaiinSyaMei
	 */
	public String getCoKaiinSyaMei() {
		return coKaiinSyaMei;
	}

	/**
	 * @param coKaiinSyaMei セットする coKaiinSyaMei
	 */
	public void setCoKaiinSyaMei(String coKaiinSyaMei) {
		this.coKaiinSyaMei = coKaiinSyaMei;
	}

	/**
	 * @return maxEndTime
	 */
	public Timestamp getMaxEndTime() {
		return maxEndTime;
	}

	/**
	 * @param maxEndTime セットする maxEndTime
	 */
	public void setMaxEndTime(Timestamp maxEndTime) {
		this.maxEndTime = maxEndTime;
	}

	/**
	 * @return originalTantouId
	 */
	public String getOriginalTantouId() {
		return originalTantouId;
	}

	/**
	 * @param originalTantouId 設定する originalTantouId
	 */
	public void setOriginalTantouId(String originalTantouId) {
		this.originalTantouId = originalTantouId;
	}

	/**
	 * @return originalTantouName
	 */
	public String getOriginalTantouName() {
		return originalTantouName;
	}

	/**
	 * @param originalTantouName 設定する originalTantouName
	 */
	public void setOriginalTantouName(String originalTantouName) {
		this.originalTantouName = originalTantouName;
	}

	/**
	 * @return updateFlag
	 */
	public boolean isUpdateFlag() {
		return updateFlag;
	}

	/**
	 * @param updateFlag セットする updateFlag
	 */
	public void setUpdateFlag(boolean update_flag) {
		this.updateFlag = update_flag;
	}

	/**
	 * @return completedFlag
	 */
	public boolean isCompletedFlag() {
		return completedFlag;
	}

	/**
	 * @return completedFlag
	 */
	public boolean isNonCompletedFlag() {
		return !completedFlag;
	}

	/**
	 * @param completedFlag セットする completedFlag
	 */
	public void setCompletedFlag(boolean completedFlag) {
		this.completedFlag = completedFlag;
	}

	/**
	 * @return salOfficeCd
	 */
	public Integer getSalOfficeCd() {
		return salOfficeCd;
	}

	/**
	 * @param salOfficeCd セットする salOfficeCd
	 */
	public void setSalOfficeCd(Integer salOfficeCd) {
		this.salOfficeCd = salOfficeCd;
	}

	/**
	 * @return salTermId
	 */
	public String getSalTermId() {
		return salTermId;
	}

	/**
	 * @param salTermId セットする salTermId
	 */
	public void setSalTermId(String salTermId) {
		this.salTermId = salTermId;
	}

	/**
	 * @return salesNo
	 */
	public Integer getSalesNo() {
		return salesNo;
	}

	/**
	 * @param salesNo セットする salesNo
	 */
	public void setSalesNo(Integer salesNo) {
		this.salesNo = salesNo;
	}

	/**
	 * @return kviVisitCount
	 */
	public Integer getKviVisitCount() {
		return kviVisitCount;
	}

	/**
	 * @param kviVisitCount セットする kviVisitCount
	 */
	public void setKviVisitCount(Integer kviVisitCount) {
		this.kviVisitCount = kviVisitCount;
	}

	/**
	 * @return nominateFlg
	 */
	@Column("nominate_flg")
	public boolean isNominateFlg() {
		return nominateFlg;
	}

	/**
	 * @param nominateFlg セットする nominateFlg
	 */
	public void setNominateFlg(boolean nominateFlg) {
		this.nominateFlg = nominateFlg;
	}

	/**
	 * 予約詳細リストの商品グループを[、]で区切って返す
	 * @return
	 */
//	public String getReservationDetailsDisp(){
//		if(this.reservationDetailsItems == null)return null;
//		String ret = "";
//		if (abbreviateName != null) {
//			ret = abbreviateName;
//		} else {
//			for(Integer index = 0 ; index < this.reservationDetailsItems.size() ; index++){
//				ret += this.reservationDetailsItems.get(index).getGoodsGroupName();
//				if(index < this.reservationDetailsItems.size() -1)ret += "、";
//			}
//		}
//		return ret;
//	}

	/**
	 * @return reservStatus
	 */
	public String getReservStatus() {
		return reservStatus;
	}

	/**
	 * @param reservStatus セットする reservStatus
	 */
	public void setReservStatus(String reservStatus) {
		this.reservStatus = reservStatus;
	}

	/**
	 * @return managerRegFlg
	 */
	public boolean isManagerRegFlg() {
		return managerRegFlg;
	}

	/**
	 * @param managerRegFlg セットする managerRegFlg
	 */
	public void setManagerRegFlg(boolean managerRegFlg) {
		this.managerRegFlg = managerRegFlg;
	}

	/**
	 * @return reservBikou
	 */
	public String getReservBikou() {
		return reservBikou;
	}

	/**
	 * @param reservBikou セットする reservBikou
	 */
	@Column("reserv_bikou")
	public void setReservBikou(String reservBikou) {
		this.reservBikou = reservBikou;
	}


	/**
	 * @return abbreviateName
	 */
	public String getAbbreviateName() {
		return abbreviateName;
	}

	/**
	 * @param abbreviateName セットする abbreviateName
	 */
	public void setAbbreviateName(String abbreviateName) {
		this.abbreviateName = abbreviateName;
	}

	/**
	 * @return tentativeDataKbn
	 */
	public String getTentativeDataKbn() {
		return tentativeDataKbn;
	}

	/**
	 * @param tentativeDataKbn セットする tentativeDataKbn
	 */
	@Column("tentative_data_kbn")
	public void setTentativeDataKbn(String tentativeDataKbn) {
		this.tentativeDataKbn = tentativeDataKbn;
	}

	/**
	 * @return tentativeFlg
	 */
	public boolean isTentativeFlg() {
		return tentativeFlg;
	}

	/**
	 * @param tentativeFlg セットする tentativeFlg
	 */
	public void setTentativeFlg(boolean tentativeFlg) {
		this.tentativeFlg = tentativeFlg;
	}

	/**
	 * @return tReservationCd
	 */
	@Column("t_reservation_cd")
	public Long gettReservationCd() {
		return tReservationCd;
	}

	/**
	 * @param tReservationCd セットする tReservationCd
	 */
	public void settReservationCd(Long tReservationCd) {
		this.tReservationCd = tReservationCd;
	}

	/**
	 * @return wReservationCd
	 */
	@Column("w_reservation_cd")
	public Long getwReservationCd() {
		return wReservationCd;
	}


	/**
	 * @param wReservationCd セットする wReservationCd
	 */
	public void setwReservationCd(Long wReservationCd) {
		this.wReservationCd = wReservationCd;
	}


	/**
	 * @return cancelFlag
	 */
	@Column("cancel_flag")
	public boolean isCancelFlag() {
		return cancelFlag;
	}

	/**
	 * @param cancelFlag セットする cancelFlag
	 */
	public void setCancelFlag(boolean cancelFlag) {
		this.cancelFlag = cancelFlag;
	}

	/**
	 * @return webRegFlg
	 */
	public boolean isWebRegFlg() {
		return webRegFlg;
	}

	/**
	 * @param webRegFlg セットする webRegFlg
	 */
	public void setWebRegFlg(boolean webRegFlg) {
		this.webRegFlg = webRegFlg;
	}

	/**
	 * @return livememResFlg
	 */
	public boolean isLivememResFlg() {
		return livememResFlg;
	}

	/**
	 * @param livememResFlg セットする livememResFlg
	 */
	public void setLivememResFlg(boolean livememResFlg) {
		this.livememResFlg = livememResFlg;
	}

	/**
	 * @return gaibuResFlg
	 */
	public boolean isGaibuResFlg() {
		return gaibuResFlg;
	}

	/**
	 * @param gaibuResFlg セットする gaibuResFlg
	 */
	public void setGaibuResFlg(boolean gaibuResFlg) {
		this.gaibuResFlg = gaibuResFlg;
	}

	/**
	 * @return reserveTelDispKbn
	 */
	public String getReserveTelDispKbn() {
		return reserveTelDispKbn;
	}


	/**
	 * @param reserveTelDispKbn セットする reserveTelDispKbn
	 */
	public void setReserveTelDispKbn(String reserveTelDispKbn) {
		this.reserveTelDispKbn = reserveTelDispKbn;
	}

	/**
	 * @return dispOrder
	 */
	public Integer getDispOrder() {
		return dispOrder;
	}

	/**
	 * @param dispOrder セットする dispOrder
	 */
	public void setDispOrder(Integer dispOrder) {
		this.dispOrder = dispOrder;
	}

	/**
	 * @return karteMemoFlag
	 */
	public boolean isKarteMemoFlag() {
		return karteMemoFlag;
	}

	/**
	 * @param karteMemoFlag セットする karteMemoFlag
	 */
	public void setKarteMemoFlag(boolean karteMemoFlag) {
		this.karteMemoFlag = karteMemoFlag;
	}

	/**
	 * @return karteImageFlag
	 */
	public boolean isKarteImageFlag() {
		return karteImageFlag;
	}

	/**
	 * @param karteImageFlag セットする karteImageFlag
	 */
	public void setKarteImageFlag(boolean karteImageFlag) {
		this.karteImageFlag = karteImageFlag;
	}

	/**
	 * @return mainReservationFlg
	 */
	public boolean isMainReservationFlg() {
		return mainReservationFlg;
	}


	/**
	 * @param mainReservationFlg セットする mainReservationFlg
	 */
	public void setMainReservationFlg(boolean mainReservationFlg) {
		this.mainReservationFlg = mainReservationFlg;
	}


	/**
	 * @return staffStartTime
	 */
	public Timestamp getStaffStartTime() {
		return staffStartTime;
	}


	/**
	 * @param staffStartTime セットする staffStartTime
	 */
	public void setStaffStartTime(Timestamp staffStartTime) {
		this.staffStartTime = staffStartTime;
	}


	/**
	 * @return staffEndTime
	 */
	public Timestamp getStaffEndTime() {
		return staffEndTime;
	}


	/**
	 * @param staffEndTime セットする staffEndTime
	 */
	public void setStaffEndTime(Timestamp staffEndTime) {
		this.staffEndTime = staffEndTime;
	}

	/**
	 * @return insuranceKbn
	 */
	@Column("insurance_kbn")
	public String getInsuranceKbn() {
		return insuranceKbn;
	}

	/**
	 * @param insuranceKbn セットする insuranceKbn
	 */
	public void setInsuranceKbn(String insuranceKbn) {
		this.insuranceKbn = insuranceKbn;
	}


	/**
	 * @param settingDiscountFlg セットする settingDiscountFlg
	 */
	public void setSettingDiscountFlg(boolean settingDiscountFlg) {
		this.settingDiscountFlg = settingDiscountFlg;
	}


	/**
	 * @return settingDiscountFlg
	 */
	public boolean isSettingDiscountFlg() {
		return settingDiscountFlg;
	}


	/**
	 * @return settingDiscountFlg
	 */
	public boolean isNonSettingDiscountFlg() {
		return !settingDiscountFlg;
	}


	/**
	 * @param discountFlg セットする discountFlg
	 */
	public void setDiscountFlg(boolean discountFlg) {
		this.discountFlg = discountFlg;
	}


	/**
	 * @return discountFlg
	 */
	public boolean isDiscountFlg() {
		return discountFlg;
	}


	/**
	 * @return discountFlg
	 */
	public boolean isNonDiscountFlg() {
		return !discountFlg;
	}


	/**
	 * @return rDiscountAll
	 */
	public Integer getrDiscountAll() {
		return rDiscountAll;
	}


	/**
	 * @param rDiscountAll セットする rDiscountAll
	 */
	public void setrDiscountAll(Integer rDiscountAll) {
		this.rDiscountAll = rDiscountAll;
	}


	/**
	 * @return pDiscountTicketExistsFlg
	 */
	public boolean ispDiscountTicketExistsFlg() {
		return pDiscountTicketExistsFlg;
	}


	/**
	 * @param pDiscountTicketExistsFlg セットする pDiscountTicketExistsFlg
	 */
	public void setpDiscountTicketExistsFlg(boolean pDiscountTicketExistsFlg) {
		this.pDiscountTicketExistsFlg = pDiscountTicketExistsFlg;
	}


	/**
	 * @return kokyakuKyaName
	 */
	public String getKokyakuKyaName() {
		return kokyakuKyaName;
	}


	/**
	 * @param kokyakuKyaName セットする kokyakuKyaName
	 */
	public void setKokyakuKyaName(String kokyakuKyaName) {
		this.kokyakuKyaName = kokyakuKyaName;
	}


	/**
	 * @return kokyakuKyaNameSei
	 */
	public String getKokyakuKyaNameSei() {
		return kokyakuKyaNameSei;
	}


	/**
	 * @param kokyakuKyaNameSei セットする kokyakuKyaNameSei
	 */
	public void setKokyakuKyaNameSei(String kokyakuKyaNameSei) {
		this.kokyakuKyaNameSei = kokyakuKyaNameSei;
	}


	/**
	 * @return kokyakuKyaNameMei
	 */
	public String getKokyakuKyaNameMei() {
		return kokyakuKyaNameMei;
	}


	/**
	 * @param kokyakuKyaNameMei セットする kokyakuKyaNameMei
	 */
	public void setKokyakuKyaNameMei(String kokyakuKyaNameMei) {
		this.kokyakuKyaNameMei = kokyakuKyaNameMei;
	}


	/**
	 * @return kokyakuKyaSex
	 */
	public String getKokyakuKyaSex() {
		return kokyakuKyaSex;
	}


	/**
	 * @param kokyakuKyaSex セットする kokyakuKyaSex
	 */
	public void setKokyakuKyaSex(String kokyakuKyaSex) {
		this.kokyakuKyaSex = kokyakuKyaSex;
	}


	/**
	 * @return kokyakuKyaMTel1
	 */
	public String getKokyakuKyaMTel1() {
		return kokyakuKyaMTel1;
	}


	/**
	 * @param kokyakuKyaMTel1 セットする kokyakuKyaMTel1
	 */
	public void setKokyakuKyaMTel1(String kokyakuKyaMTel1) {
		this.kokyakuKyaMTel1 = kokyakuKyaMTel1;
	}


	/**
	 * @return kokyakuKyaTel1
	 */
	public String getKokyakuKyaTel1() {
		return kokyakuKyaTel1;
	}


	/**
	 * @param kokyakuKyaTel1 セットする kokyakuKyaTel1
	 */
	public void setKokyakuKyaTel1(String kokyakuKyaTel1) {
		this.kokyakuKyaTel1 = kokyakuKyaTel1;
	}


	/**
	 * @return reminderPushResults
	 */
	public String getReminderPushResults() {
		return reminderPushResults;
	}


	/**
	 * @param reminderPushResults セットする reminderPushResults
	 */
	public void setReminderPushResults(String reminderPushResults) {
		this.reminderPushResults = reminderPushResults;
	}


	/**
	 * @return reminderPushDate
	 */
	public Timestamp getReminderPushDate() {
		return reminderPushDate;
	}


	/**
	 * @param reminderPushDate セットする reminderPushDate
	 */
	public void setReminderPushDate(Timestamp reminderPushDate) {
		this.reminderPushDate = reminderPushDate;
	}

	/** # 2825 ryu_noguchi add start	 */
	/**
	 * @return mailSendFlg
	 */
	public boolean getMailSendFlg() {
		return mailSendFlg;
	}

	/**
	 * @param mailSendFlg セットする　mailSendFlg
	 */
	public void setMailSendFlg(boolean mailSendFlg) {
		this.mailSendFlg = mailSendFlg;
	}

	/** # 2825 ryu_noguchi add end		 */

	/**
	 * @return fcmToken
	 */
	public String getFcmToken() {
		return fcmToken;
	}


	/**
	 * @param fcmToken セットする fcmToken
	 */
	public void setFcmToken(String fcmToken) {
		this.fcmToken = fcmToken;
	}


	public String getSyoukaiEyeCatchingImgUrl() {
		return syoukaiEyeCatchingImgUrl;
	}


	public void setSyoukaiEyeCatchingImgUrl(String syoukaiEyeCatchingImgUrl) {
		this.syoukaiEyeCatchingImgUrl = syoukaiEyeCatchingImgUrl;
	}


	public Integer getCancelLimitTimeHour() {
		return cancelLimitTimeHour;
	}


	public void setCancelLimitTimeHour(Integer cancelLimitTimeHour) {
		this.cancelLimitTimeHour = cancelLimitTimeHour;
	}

	/**
	 * @return kokyakuCd
	 */
	public Integer getKokyakuCd() {
		return kokyakuCd;
	}

	/**
	 * @param kokyakuCd 設定する kokyakuCd
	 */
	public void setKokyakuCd(Integer kokyakuCd) {
		this.kokyakuCd = kokyakuCd;
	}

	/**
	 * @return newReservationFormFlag
	 */
	@Column("new_reservation_form_flag")
	public boolean isNewReservationFormFlag() {
		return newReservationFormFlag;
	}

	/**
	 * @param newReservationFormFlag セットする newReservationFormFlag
	 */
	public void setNewReservationFormFlag(boolean newReservationFormFlag) {
		this.newReservationFormFlag = newReservationFormFlag;
	}
	
	
	
	//added by amit for interview sheet questions customer data export
	/**
	 *
	 * @return grpOfficeCds
	 */
	public String getOfficeCds() {
		return officeCds;
	}

	/**
	 *
	 * @param grpOfficeCds
	 */
	public void setOfficeCds(String officeCds) {
		this.officeCds = officeCds;
	}
	
	/**
	 *
	 * @return grpOfficeNames
	 */
	public String getOfficeNames() {
		return officeNames;
	}

	/**
	 *
	 * @param grpOfficeNames
	 */
	public void setOfficeNames(String officeNames) {
		this.officeNames = officeNames;
	}
	
	/**
	 *
	 * @return grpOfficeCds
	 */
	public String getDiagnosisAnswerJSON() {
		return diagnosisAnswerJSON;
	}

	/**
	 *
	 * @param grpOfficeCds
	 */
	public void setDiagnosisAnswerJSON(String diagnosisAnswerJSON) {
		this.diagnosisAnswerJSON = diagnosisAnswerJSON;
	}
	
	/**
	 *
	 * @return last update date time
	 */
	public String getLastInputDateString() {
		return lastInputDateString;
	}

	/**
	 *
	 * @param last update date time
	 */
	public void setLastInputDateString(String lastInputDateString) {
		this.lastInputDateString = lastInputDateString;
	}
	
	/**
	 *
	 * @return last update date time
	 */
	public String getReservationDateString() {
		return reservationDateString;
	}

	/**
	 *
	 * @param last update date time
	 */
	public void setReservationDateString(String reservationDateString) {
		this.reservationDateString = reservationDateString;
	}
	
	//added by amit for interview sheet questions customer data export
	
	

}
