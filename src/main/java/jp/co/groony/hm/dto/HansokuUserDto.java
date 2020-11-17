/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.HashMap;
import java.util.List;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;
import org.seasar.framework.container.annotation.tiger.Component;
import org.seasar.framework.container.annotation.tiger.InstanceType;

import jp.co.groony.util.GrStr;

/**
 * 販売促進ユーザDTO
 * ※HMMAログイン者情報として扱うため本コンポーネントはセッションスコープとする。
 *
 * @author Administrator
 *
 */
@Bean(table="hansoku_user")
@Component(instance = InstanceType.SESSION)
public class HansokuUserDto implements Serializable {


	/**
	 *
	 */
	private static final long serialVersionUID = -185938385586028076L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * ユーザID
	 */
	private String haUserId;

	/**
	 * ユーザ名
	 */
	private String haUserName;

	/**
	 * フリガナ
	 */
	private String haUserFurigana;

	/**
	 * パスワード
	 */
	private String haPass;

	/**
	 * メールアドレス
	 */
	private String haUserMail;

	/**
	 * 画像ファイル
	 */
	private String haUserImage;

	/**
	 * 性別
	 */
	private String haUserSex;

	/**
	 * 職種
	 */
	private Integer userRoleCd;

	/**
	 * 備考
	 */
	private String haUserBikou;

	/**
	 * 一般ユーザ、管理者
	 */
	private String roleKbn;

	/**
	 * 最初に表示するアプリ
	 */
	private String initServiceCd;

	/**
	 * 最初に表示するアプリ画面
	 */
	private String initPartId;

	/**
	 * 最初に表示する顧客用途
	 */
	private String initKokyakuYoutoKbn;

	/**
	 * 初期表示メールPROフォルダ番号
	 */
	private Integer initMailFolder;

	/**
	 * 初期表示メールPROアプリ番号
	 */
	private Integer initMailApp;

	/**
	 * 責任者(最高権限)を示すフラグ
	 */
	private boolean haAdminUserFlg;

	/**
	 * 販促ユーザデータ格納ディレクトリ名
	 */
	private String haUserDataDir;

	/**
	 * ログインが5回失敗したらtrue
	 */
	private boolean haLoginLockFlg;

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
	 *  更新日付
	 */
	private Timestamp timestamp;

	/**
	 * パスワード変更日時
	 */
	private Timestamp haPassUpdDate;

	/**
	 * 販促ユーザグループコード
	 */
	private Integer haUserGrpCd;

	/**
	 * 販促ユーザグループ名
	 */
	private String haUserGrpName;

	/**
	 * 役割区分名称
	 */
	private String roleKbnText;

	/**
	 * 予約担当者表示
	 */
	private Boolean reservationDisp;

	/**
	 * 画面上での選択フラグ
	 * (ジョイントメールの設定画面[hmma02000]で使用)
	 */
	private boolean userSelected;

	/**
	 * 画面上での選択フラグ(全てチェック)
	 * (ジョイントメールの設定画面[hmma02000]で使用)
	 */
	private boolean allUserCheck;

	/**
	 * ダミーのhidden値
	 * (ジョイントメールの設定画面[hmma02000]で使用)
	 */
	private int chkDumHide;

	/**
	 * 店舗グループナンバー（管轄店舗権限）
	 */
	private Integer tenpoGroupNo;

	/**
	 * RINXフィード投稿閲覧範囲（店舗グループNO）
	 */
	private Integer rinxFeedTenpoGroupNo;

	/**
	 * ジョイントメール メール内容参照画面に
	 * 直接URL指定でアクセスされたことを示すフラグ。
	 * （LoginInterceptorからメール内容参照画面に遷移した際、
	 * 　それを示す為のみに使用。使用直後に初期化(falseに)する。）
	 */
	private boolean mailDetailDirectFlg;

	/**
	 * ログイン情報保存cookie内文字列
	 */
	private String haLoginInfoCookieStr;

	/**
	 * ToDo情報繰越区分
	 */
	private String haTodoTakeOverKbn;

	/**
	 * ToDoアラート通知時間
	 */
	private BigDecimal haTodoAlertTime;

	/**
	 * 最終繰り越し確認日付
	 */
	private Timestamp haTodoTakeoverConfirmDate;

	/**
	 * ジョイントメール一覧画面表示方法区分
	 */
	private String  haJmlistDispKbn;

	/**
	 * 予約対応可能人数
	 */
	private Integer reservationCapacity;

	/**
	 * 予約対応可能人数の入力時のエラーメッセージ
	 */
	private String reservationCapacityErMsg;

	/**
	 * 公開プロフィール
	 */
	private String haUserProfile;

	/**
	 * ユーザ略名
	 */
	private String haUserNameShort;

	/**
	 * WEB予約可能人数
	 */
	private Integer reservationCapacityWeb;

	/**
	 * WEB予約可能人数の入力時のエラーメッセージ
	 */
	private String reservationCapacityWebErMsg;

	/**
	 * 店員休日時間レコードから休日を判定
	 * true:出勤、false:休日
	 */
	private boolean notImpossibleReserveDay;

	/**
	 * 当日分の出勤レコード
	 */
	private HaUserHolidayTimeDto[] workdayList;

	/**
	 * 前日分の出勤レコード
	 */
	private HaUserHolidayTimeDto[] beforeDateWorkdayList;

	/**
	 * 他店舗ヘルプ状況
	 */
	private List<HaUserHelpDto> lstOtherHelpUser;

	/**
	 * ヘルプユーザ
	 */
	private boolean isHelpUser;

	/**
	 * 自店舗ヘルプ担当者
	 */
	private List<HaUserHelpDto> lstHelpUser;

	/**
	 * true:商品部門とスタッフの紐付けで「部門全体」
	 */
	private boolean allSectionAttacheFlg;

	/**
	 * 施術可能フラグ
	 */
	private Boolean treatmentAvailableFlg;

	/**
	 * 今月の目標
	 */
	private String goalMonth;

	/**
	 * プレスリリース取得日時
	 */
	private Timestamp prGetDatetime;

	/**
	 * 幹部フラグ
	 */
	private boolean executiveFlg;

	/**
	 * Gentle表示フラグ
	 */
	private boolean gentleDispFlg;

	/**
	 * WEB予約優先順位
	 */
	private Integer reservationWebPriority;

	/**
	 * WEB予約優先順位の入力時のエラーメッセージ
	 */
	private String reservationWebPriorityErMsg;

	/**
	 * 担当者として非優先とするフラグ
	 */
	private boolean tantouNonPriorityFlag;

/*----------------------------------------------*/
/* 表示項目等									*/
/*----------------------------------------------*/
	/**
	 * 管理(hmmn)からの遷移を示すフラグ
	 * true :管理からの遷移
	 * false:ユーザ画面(hmma)からの遷移
	 */
	private boolean groonyAdminFlg;

	/**
	 * ユーザ同時接続数（会社単位)
	 *
	 */
	private int appAcount;

	/**
	 * ユーザー名文字数カット
	 */
	private String haUserCutNameDsp;
	/**
	 * 店舗グループ名（管轄店舗権限）
	 */
	private String tenpoGroupName;
	/**
	 * RINXフィード投稿閲覧範囲
	 */
	private String rinxFeedTenpoGroupName;
	/**
	 * 店舗グループ名表示用（管轄店舗権限）
	 */
	private String tenpoGroupNameDisp;
	/**
	 * 店舗グループ区分（管轄店舗権限）
	 */
	private String tenpoGroupKbn;

	/**
	 * 会社名
	 */
	private String coSyaMei;

	/**
	 * 会社別ログインURI
	 */
	private String companyKey;

	/**
	 * ユーザ職種名
	 */
	private String userRoleName;

	/**
	 * 容量制限を越えた所属店舗
	 */
	private List<Integer> limitSizeOverOfficeCd;

	/**
	 * キー情報設定
	 */
	public void setPkey(Integer companyCd, String haUserId){

		this.companyCd = companyCd;
		this.haUserId = haUserId;
	}

	/**
	 * 予約対応可能人数リスト(select option用データ)
	 *  担当者休日設定(スタッフ一覧)画面（hmma09081.html）で使用する
	 */
	private List<HashMap<String, String>> reservationCapacityItems;

	/**
	 * WEB予約可能人数リスト(select option用データ)
	 *  スタッフ一覧画面（hmma09081.html）で使用する
	 */
	private List<HashMap<String, String>> reservationCapacityWebItems;

	/**
	 * 商品部門との紐付け
	 */
	private List<GoodsSectionDto> selectedGoodsSectionItems;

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
	 * @return haUserId
	 */
	@Column("ha_user_id")
	public String getHaUserId() {
		return haUserId;
	}

	/**
	 * @param haUserId 設定する haUserId
	 */
	public void setHaUserId(String haUserId) {
		this.haUserId = haUserId;
	}

	/**
	 * @return haUserName
	 */
	@Column("ha_user_name")
	public String getHaUserName() {
		return haUserName;
	}

	/**
	 * @param haUserName 設定する haUserName
	 */
	public void setHaUserName(String haUserName) {
		this.haUserName = haUserName;
	}

	/**
	 * @return haPass
	 */
	@Column("ha_pass")
	public String getHaPass() {
		return haPass;
	}

	/**
	 * @param haPass 設定する haPass
	 */
	public void setHaPass(String haPass) {
		this.haPass = haPass;
	}

	/**
	 * @return haUserMail
	 */
	@Column("ha_user_mail")
	public String getHaUserMail() {
		return haUserMail;
	}

	/**
	 * @param haUserMail 設定する haUserMail
	 */
	public void setHaUserMail(String haUserMail) {
		this.haUserMail = haUserMail;
	}

	/**
	 * @return haUserImage
	 */
	@Column("ha_user_image")
	public String getHaUserImage() {
		return haUserImage;
	}

	/**
	 * @param haUserImage 設定する haUserImage
	 */
	public void setHaUserImage(String haUserImage) {
		this.haUserImage = haUserImage;
	}

	/**
	 * @return haUserBikou
	 */
	@Column("ha_user_bikou")
	public String getHaUserBikou() {
		return haUserBikou;
	}

	/**
	 * @param haUserBikou 設定する haUserBikou
	 */
	public void setHaUserBikou(String haUserBikou) {
		this.haUserBikou = haUserBikou;
	}

	/**
	 * @return roleKbn
	 */
	@Column("role_kbn")
	public String getRoleKbn() {
		return roleKbn;
	}

	/**
	 * @param roleKbn 設定する roleKbn
	 */
	public void setRoleKbn(String roleKbn) {
		this.roleKbn = roleKbn;
	}

	/**
	 * @return initServiceCd
	 */
	@Column("init_service_cd")
	public String getInitServiceCd() {
		return initServiceCd;
	}

	/**
	 * @param initServiceCd 設定する initServiceCd
	 */
	public void setInitServiceCd(String initServiceCd) {
		this.initServiceCd = initServiceCd;
	}

	/**
	 * @return initPartId
	 */
	@Column("init_part_id")
	public String getInitPartId() {
		return initPartId;
	}

	/**
	 * @param initPartId 設定する initPartId
	 */
	public void setInitPartId(String initPartId) {
		this.initPartId = initPartId;
	}

	/**
	 * @return initKokyakuYoutoKbn
	 */
	@Column("init_kokyaku_youto_kbn")
	public String getInitKokyakuYoutoKbn() {
		return initKokyakuYoutoKbn;
	}

	/**
	 * @param initKokyakuYoutoKbn 設定する initKokyakuYoutoKbn
	 */
	public void setInitKokyakuYoutoKbn(String initKokyakuYoutoKbn) {
		this.initKokyakuYoutoKbn = initKokyakuYoutoKbn;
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

	@Column("init_mail_app")
	public Integer getInitMailApp() {
		return initMailApp;
	}

	public void setInitMailApp(Integer initMailApp) {
		this.initMailApp = initMailApp;
	}

	@Column("init_mail_folder")
	public Integer getInitMailFolder() {
		return initMailFolder;
	}

	public void setInitMailFolder(Integer initMailFolder) {
		this.initMailFolder = initMailFolder;
	}

	/**
	 * @return groonyAdminFlg
	 */
	public boolean isGroonyAdminFlg() {
		return groonyAdminFlg;
	}

	/**
	 * @param groonyAdminFlg 設定する groonyAdminFlg
	 */
	public void setGroonyAdminFlg(boolean groonyAdminFlg) {
		this.groonyAdminFlg = groonyAdminFlg;
	}

	@Column("ha_pass_upd_date")
	public Timestamp getHaPassUpdDate() {
		return haPassUpdDate;
	}

	public void setHaPassUpdDate(Timestamp haPassUpdDate) {
		this.haPassUpdDate = haPassUpdDate;
	}

	/**
	 * @return chkDumHide
	 */
	public int getChkDumHide() {
		return chkDumHide;
	}

	/**
	 * @param chkDumHide 設定する chkDumHide
	 */
	public void setChkDumHide(int chkDumHide) {
		this.chkDumHide = chkDumHide;
	}

	/**
	 * @return userSelected
	 */
	public boolean isUserSelected() {
		return userSelected;
	}

	/**
	 * @param userSelected 設定する userSelected
	 */
	public void setUserSelected(boolean userSelected) {
		this.userSelected = userSelected;
	}

	/**
	 * @return allUserCheck
	 */
	public boolean isAllUserCheck() {
		return allUserCheck;
	}

	/**
	 * @param allUserCheck 設定する allUserCheck
	 */
	public void setAllUserCheck(boolean allUserCheck) {
		this.allUserCheck = allUserCheck;
	}

	/**
	 * @return roleKbnText
	 */
	public String getRoleKbnText() {
		return roleKbnText;
	}

	/**
	 * @param roleKbnText 設定する roleKbnText
	 */
	public void setRoleKbnText(String roleKbnText) {
		this.roleKbnText = roleKbnText;
	}

	/**
	 * @return haUserGrpCd
	 */
	@Column("ha_user_grp_cd")
	public Integer getHaUserGrpCd() {
		return haUserGrpCd;
	}

	/**
	 * @param haUserGrpCd 設定する haUserGrpCd
	 */
	public void setHaUserGrpCd(Integer haUserGrpCd) {
		this.haUserGrpCd = haUserGrpCd;
	}

	/**
	 * @return haUserGrpName
	 */
	public String getHaUserGrpName() {
		return haUserGrpName;
	}

	/**
	 * @param haUserGrpName 設定する haUserGrpName
	 */
	public void setHaUserGrpName(String haUserGrpName) {
		this.haUserGrpName = haUserGrpName;
	}

	/**
	 * @return haAdminUserFlg
	 */
	@Column("ha_admin_user_flg")
	public boolean isHaAdminUserFlg() {
		return haAdminUserFlg;
	}

	/**
	 * @param haAdminUserFlg 設定する haAdminUserFlg
	 */
	public void setHaAdminUserFlg(boolean haAdminUserFlg) {
		this.haAdminUserFlg = haAdminUserFlg;
	}

	/**
	 * @return haUserDataDir
	 */
	@Column("ha_user_data_dir")
	public String getHaUserDataDir() {

		if( true == GrStr.isBlank(haUserDataDir) ) {
			return haUserId;
		} else {
			return haUserDataDir;
		}
	}

	/**
	 * @param haUserDataDir 設定する haUserDataDir
	 */
	public void setHaUserDataDir(String haUserDataDir) {
		this.haUserDataDir = haUserDataDir;
	}

	/**
	 * @return appAcount
	 */
	public int getAppAcount() {
		return appAcount;
	}

	/**
	 * @param appAcount 設定する appAcount
	 */
	public void setAppAcount(int appAcount) {
		this.appAcount = appAcount;
	}

	@Column("ha_user_sex")
	public String getHaUserSex() {
		return haUserSex;
	}

	public void setHaUserSex(String haUserSex) {
		this.haUserSex = haUserSex;
	}

	public String getHaUserCutNameDsp() {
		return haUserCutNameDsp;
	}

	public void setHaUserCutNameDsp(String haUserCutNameDsp) {
		this.haUserCutNameDsp = haUserCutNameDsp;
	}

	@Column("tenpo_group_no")
	public Integer getTenpoGroupNo() {
		return tenpoGroupNo;
	}

	public void setTenpoGroupNo(Integer tenpoGroupNo) {
		this.tenpoGroupNo = tenpoGroupNo;
	}

	/**
	 * @return mailDetailDirectFlg
	 */
	public boolean isMailDetailDirectFlg() {
		return mailDetailDirectFlg;
	}

	/**
	 * @param mailDetailDirectFlg 設定する mailDetailDirectFlg
	 */
	public void setMailDetailDirectFlg(boolean mailDetailDirectFlg) {
		this.mailDetailDirectFlg = mailDetailDirectFlg;
	}

	/**
	 * @return tenpoGroupName
	 */
	public String getTenpoGroupName() {
		return tenpoGroupName;
	}

	/**
	 * @param tenpoGroupName 設定する tenpoGroupName
	 */
	public void setTenpoGroupName(String tenpoGroupName) {
		this.tenpoGroupName = tenpoGroupName;
	}

	/**
	 * @return tenpoGroupNameDisp
	 */
	public String getTenpoGroupNameDisp() {
		return tenpoGroupNameDisp;
	}

	/**
	 * @param tenpoGroupNameDisp 設定する tenpoGroupNameDisp
	 */
	public void setTenpoGroupNameDisp(String tenpoGroupNameDisp) {
		this.tenpoGroupNameDisp = tenpoGroupNameDisp;
	}

	/**
	 * @return tenpoGroupKbn
	 */
	public String getTenpoGroupKbn() {
		return tenpoGroupKbn;
	}

	/**
	 * @param tenpoGroupKbn 設定する tenpoGroupKbn
	 */
	public void setTenpoGroupKbn(String tenpoGroupKbn) {
		this.tenpoGroupKbn = tenpoGroupKbn;
	}

	/**
	 * @return haLoginInfoCookieStr
	 */
	@Column("ha_login_info_cookie_str")
	public String getHaLoginInfoCookieStr() {
		return haLoginInfoCookieStr;
	}

	/**
	 * @param haLoginInfoCookieStr 設定する haLoginInfoCookieStr
	 */
	public void setHaLoginInfoCookieStr(String haLoginInfoCookieStr) {
		this.haLoginInfoCookieStr = haLoginInfoCookieStr;
	}

	/**
	 * @return haTodoTakeOverKbn
	 */
	@Column("ha_todo_takeover_kbn")
	public String getHaTodoTakeOverKbn() {
		return haTodoTakeOverKbn;
	}

	/**
	 * @param haTodoTakeOverKbn 設定する haTodoTakeOverKbn
	 */
	public void setHaTodoTakeOverKbn(String haTodoTakeOverKbn) {
		this.haTodoTakeOverKbn = haTodoTakeOverKbn;
	}

	/**
	 * @return haTodoAlertTime
	 */
	@Column("ha_todo_alert_time")
	public BigDecimal getHaTodoAlertTime() {
		return haTodoAlertTime;
	}

	/**
	 * @param haTodoAlertTime 設定する haTodoAlertTime
	 */
	public void setHaTodoAlertTime(BigDecimal haTodoAlertTime) {
		this.haTodoAlertTime = haTodoAlertTime;
	}

	/**
	 * @return haTodoTakeoverConfirmDate
	 */
	@Column("ha_todo_takeover_confirm_date")
	public Timestamp getHaTodoTakeoverConfirmDate() {
		return haTodoTakeoverConfirmDate;
	}

	/**
	 * @param haTodoTakeoverConfirmDate 設定する haTodoTakeoverConfirmDate
	 */
	public void setHaTodoTakeoverConfirmDate(Timestamp haTodoTakeoverConfirmDate) {
		this.haTodoTakeoverConfirmDate = haTodoTakeoverConfirmDate;
	}

	/**
	 * @return haJmlistDispKbn
	 */
	@Column("ha_jmlist_disp_kbn")
	public String getHaJmlistDispKbn() {
		return haJmlistDispKbn;
	}

	/**
	 * @param haJmlistDispKbn 設定する haJmlistDispKbn
	 */
	public void setHaJmlistDispKbn(String haJmlistDispKbn) {
		this.haJmlistDispKbn = haJmlistDispKbn;
	}

	/**
	 * @return coSyaMei
	 */
	public String getCoSyaMei() {
		return coSyaMei;
	}

	/**
	 * @param coSyaMei 設定する coSyaMei
	 */
	public void setCoSyaMei(String coSyaMei) {
		this.coSyaMei = coSyaMei;
	}

	/**
	 * @return haLoginLockFlg
	 */
	public boolean isHaLoginLockFlg() {
		return haLoginLockFlg;
	}

	/**
	 * @param haLoginLockFlg 設定する haLoginLockFlg
	 */
	public void setHaLoginLockFlg(boolean haLoginLockFlg) {
		this.haLoginLockFlg = haLoginLockFlg;
	}

	/**
	 * @return companyKey
	 */
	public String getCompanyKey() {
		return companyKey;
	}

	/**
	 * @param companyKey セットする companyKey
	 */
	public void setCompanyKey(String companyKey) {
		this.companyKey = companyKey;
	}

	/**
	 * @return haUserFurigana
	 */
	public String getHaUserFurigana() {
		return haUserFurigana;
	}

	/**
	 * @param haUserFurigana セットする haUserFurigana
	 */
	public void setHaUserFurigana(String haUserFurigana) {
		this.haUserFurigana = haUserFurigana;
	}


	/**
	 * @return reservationCapacity
	 */
	@Column("reservation_capacity")
	public Integer getReservationCapacity() {
		return reservationCapacity;
	}

	/**
	 * @param reservationCapacity 設定する reservationCapacity
	 */
	public void setReservationCapacity(Integer reservationCapacity) {
		this.reservationCapacity = reservationCapacity;
	}

	/**
	 * @return inputErrorMessage
	 */
	public String getReservationCapacityErMsg() {
		return reservationCapacityErMsg;
	}

	/**
	 * @param inputErrorMessage 設定する inputErrorMessage
	 */
	public void setReservationCapacityErMsg(String reservationCapacityErMsg) {
		this.reservationCapacityErMsg = reservationCapacityErMsg;
	}


	/**
	 * @return haUserProfile
	 */
	@Column("ha_user_profile")
	public String getHaUserProfile() {
		return haUserProfile;
	}

	/**
	 * @param haUserProfile セットする haUserProfile
	 */
	public void setHaUserProfile(String haUserProfile) {
		this.haUserProfile = haUserProfile;
	}


	/**
	 * @return reservationCapacityItems
	 */
	public List<HashMap<String, String>> getReservationCapacityItems() {
		return reservationCapacityItems;
	}

	/**
	 * @param reservationCapacityItems セットする reservationCapacityItems
	 */
	public void setReservationCapacityItems(List<HashMap<String, String>> reservationCapacityItems) {
		this.reservationCapacityItems = reservationCapacityItems;
	}

	/**
	 * @return userRoleCd
	 */
	public Integer getUserRoleCd() {
		return userRoleCd;
	}

	/**
	 * @param userRoleCd セットする userRoleCd
	 */
	public void setUserRoleCd(Integer userRoleCd) {
		this.userRoleCd = userRoleCd;
	}

	/**
	 * @return reservationDisp
	 */
	public Boolean isReservationDisp() {
		return reservationDisp;
	}

	/**
	 * @param reservationDisp セットする reservationDisp
	 */
	public void setReservationDisp(Boolean reservationDisp) {
		this.reservationDisp = reservationDisp;
	}

	/**
	 * @return userRoleName
	 */
	public String getUserRoleName() {
		return userRoleName;
	}

	/**
	 * @param userRoleName セットする userRoleName
	 */
	public void setUserRoleName(String userRoleName) {
		this.userRoleName = userRoleName;
	}

	/**
	 * @return haUserNameShort
	 */
	public String getHaUserNameShort() {
		return haUserNameShort;
	}

	/**
	 * @param haUserNameShort セットする haUserNameShort
	 */
	@Column("ha_user_name_short")
	public void setHaUserNameShort(String haUserNameShort) {
		this.haUserNameShort = haUserNameShort;
	}

	/**
	 * @return limitSizeOverOfficeCd
	 */
	public List<Integer> getLimitSizeOverOfficeCd() {
		return limitSizeOverOfficeCd;
	}

	/**
	 * @param limitSizeOverOfficeCd セットする limitSizeOverOfficeCd
	 */
	public void setLimitSizeOverOfficeCd(List<Integer> limitSizeOverOfficeCd) {
		this.limitSizeOverOfficeCd = limitSizeOverOfficeCd;
	}

	/**
	 * @return reservationCapacityWeb
	 */
	@Column("reservation_capacity_web")
	public Integer getReservationCapacityWeb() {
		return reservationCapacityWeb;
	}

	/**
	 * @param reservationCapacityWeb セットする reservationCapacityWeb
	 */
	public void setReservationCapacityWeb(Integer reservationCapacityWeb) {
		this.reservationCapacityWeb = reservationCapacityWeb;
	}

	/**
	 * @return reservationCapacityWebErMsg
	 */
	public String getReservationCapacityWebErMsg() {
		return reservationCapacityWebErMsg;
	}

	/**
	 * @param reservationCapacityWebErMsg セットする reservationCapacityWebErMsg
	 */
	public void setReservationCapacityWebErMsg(String reservationCapacityWebErMsg) {
		this.reservationCapacityWebErMsg = reservationCapacityWebErMsg;
	}

	/**
	 * @return reservationCapacityWebItems
	 */
	public List<HashMap<String, String>> getReservationCapacityWebItems() {
		return reservationCapacityWebItems;
	}

	/**
	 * @param reservationCapacityWebItems セットする reservationCapacityWebItems
	 */
	public void setReservationCapacityWebItems(
			List<HashMap<String, String>> reservationCapacityWebItems) {
		this.reservationCapacityWebItems = reservationCapacityWebItems;
	}

	/**
	 * @return notImpossibleReserveDay
	 */
	public boolean isNotImpossibleReserveDay() {
		return notImpossibleReserveDay;
	}

	/**
	 * @param notImpossibleReserveDay セットする notImpossibleReserveDay
	 */
	public void setNotImpossibleReserveDay(boolean notImpossibleReserveDay) {
		this.notImpossibleReserveDay = notImpossibleReserveDay;
	}

	/**
	 * @return workdayList
	 */
	public HaUserHolidayTimeDto[] getWorkdayList() {
		return workdayList;
	}

	/**
	 * @param workdayList セットする workdayList
	 */
	public void setWorkdayList(HaUserHolidayTimeDto[] workdayList) {
		this.workdayList = workdayList;
	}

	/**
	 * @return beforeDateWorkdayList
	 */
	public HaUserHolidayTimeDto[] getBeforeDateWorkdayList() {
		return beforeDateWorkdayList;
	}

	/**
	 * @param beforeDateWorkdayList セットする beforeDateWorkdayList
	 */
	public void setBeforeDateWorkdayList(
			HaUserHolidayTimeDto[] beforeDateWorkdayList) {
		this.beforeDateWorkdayList = beforeDateWorkdayList;
	}

	/**
	 * @return lstOtherHelpUser
	 */
	public List<HaUserHelpDto> getLstOtherHelpUser() {
		return lstOtherHelpUser;
	}

	/**
	 * @param lstOtherHelpUser セットする lstOtherHelpUser
	 */
	public void setLstOtherHelpUser(List<HaUserHelpDto> lstOtherHelpUser) {
		this.lstOtherHelpUser = lstOtherHelpUser;
	}

	/**
	 * @return isHelpUser
	 */
	public boolean isHelpUser() {
		return isHelpUser;
	}

	/**
	 * @param isHelpUser セットする isHelpUser
	 */
	public void setHelpUser(boolean isHelpUser) {
		this.isHelpUser = isHelpUser;
	}

	/**
	 * @return lstHelpUser
	 */
	public List<HaUserHelpDto> getLstHelpUser() {
		return lstHelpUser;
	}

	/**
	 * @param lstHelpUser セットする lstHelpUser
	 */
	public void setLstHelpUser(List<HaUserHelpDto> lstHelpUser) {
		this.lstHelpUser = lstHelpUser;
	}

	/**
	 * @return selectedGoodsSectionItems
	 */
	public List<GoodsSectionDto> getSelectedGoodsSectionItems() {
		return selectedGoodsSectionItems;
	}

	/**
	 * @param selectedGoodsSectionItems セットする selectedGoodsSectionItems
	 */
	public void setSelectedGoodsSectionItems(
			List<GoodsSectionDto> selectedGoodsSectionItems) {
		this.selectedGoodsSectionItems = selectedGoodsSectionItems;
	}

	/**
	 * @return allSectionAttacheFlg
	 */
	public boolean isAllSectionAttacheFlg() {
		return allSectionAttacheFlg;
	}

	/**
	 * @param allSectionAttacheFlg セットする allSectionAttacheFlg
	 */
	public void setAllSectionAttacheFlg(boolean allSectionAttacheFlg) {
		this.allSectionAttacheFlg = allSectionAttacheFlg;
	}

	/**
	 * @return treatmentAvailableFlg
	 */
	public Boolean getTreatmentAvailableFlg() {
		return treatmentAvailableFlg;
	}

	/**
	 * @param treatmentAvailableFlg セットする treatmentAvailableFlg
	 */
	public void setTreatmentAvailableFlg(Boolean treatmentAvailableFlg) {
		this.treatmentAvailableFlg = treatmentAvailableFlg;
	}

	/**
	 * @return rinxFeedTenpoGroupNo
	 */
	public Integer getRinxFeedTenpoGroupNo() {
		return rinxFeedTenpoGroupNo;
	}

	/**
	 * @param rinxFeedTenpoGroupNo セットする rinxFeedTenpoGroupNo
	 */
	public void setRinxFeedTenpoGroupNo(Integer rinxFeedTenpoGroupNo) {
		this.rinxFeedTenpoGroupNo = rinxFeedTenpoGroupNo;
	}

	/**
	 * @return rinxFeedTenpoGroupName
	 */
	public String getRinxFeedTenpoGroupName() {
		return rinxFeedTenpoGroupName;
	}

	/**
	 * @param rinxFeedTenpoGroupName セットする rinxFeedTenpoGroupName
	 */
	public void setRinxFeedTenpoGroupName(String rinxFeedTenpoGroupName) {
		this.rinxFeedTenpoGroupName = rinxFeedTenpoGroupName;
	}

	/**
	 * @return goalMonth
	 */
	@Column("goal_month")
	public String getGoalMonth() {
		return goalMonth;
	}

	/**
	 * @param goalMonth セットする goalMonth
	 */
	public void setGoalMonth(String goalMonth) {
		this.goalMonth = goalMonth;
	}

	/**
	 * @return prGetDatetime
	 */
	@Column("pr_get_datetime")
	public Timestamp getPrGetDatetime() {
		return prGetDatetime;
	}

	/**
	 * @param prGetDatetime セットする prGetDatetime
	 */
	public void setPrGetDatetime(Timestamp prGetDatetime) {
		this.prGetDatetime = prGetDatetime;
	}

	/**
	 * @return executiveFlg
	 */
	@Column("executive_flg")
	public boolean isExecutiveFlg() {
		return executiveFlg;
	}

	/**
	 * @param executiveFlg セットする executiveFlg
	 */
	public void setExecutiveFlg(boolean executiveFlg) {
		this.executiveFlg = executiveFlg;
	}

	/**
	 * @return gentleDispFlg
	 */
	@Column("gentle_disp_flg")
	public boolean isGentleDispFlg() {
		return gentleDispFlg;
	}

	/**
	 * @param gentleDispFlg セットする gentleDispFlg
	 */
	public void setGentleDispFlg(boolean gentleDispFlg) {
		this.gentleDispFlg = gentleDispFlg;
	}

	/**
	 * @return reservationWebPriority
	 */
	@Column("reservation_web_priority")
	public Integer getReservationWebPriority() {
		return reservationWebPriority;
	}

	/**
	 * @param reservationWebPriority セットする reservationWebPriority
	 */
	public void setReservationWebPriority(Integer reservationWebPriority) {
		this.reservationWebPriority = reservationWebPriority;
	}

	/**
	 * @return reservationWebPriorityErMsg
	 */
	public String getReservationWebPriorityErMsg() {
		return reservationWebPriorityErMsg;
	}

	/**
	 * @param reservationWebPriorityErMsg セットする reservationWebPriorityErMsg
	 */
	public void setReservationWebPriorityErMsg(String reservationWebPriorityErMsg) {
		this.reservationWebPriorityErMsg = reservationWebPriorityErMsg;
	}

	/**
	 * @return tantouNonPriorityFlag
	 */
	@Column("tantou_non_priority_flag")
	public boolean isTantouNonPriorityFlag() {
		return tantouNonPriorityFlag;
	}

	/**
	 * @param tantouNonPriorityFlag セットする tantouNonPriorityFlag
	 */
	public void setTantouNonPriorityFlag(boolean tantouNonPriorityFlag) {
		this.tantouNonPriorityFlag = tantouNonPriorityFlag;
	}

}