/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma001;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.List;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.UserConnectionDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.HaUserDeemedOvertimeDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.dto.UserConnectionDto;
import jp.co.groony.hm.logic.TenpoGroupLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * ユーザ情報詳細
 * @author ootsubo
 *
 */
public class Hmma00104Page extends Hmma001Page {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00104Logic hmma00104Logic;

	/**
	 * 店舗グループテキスト共通ロジック
	 */
	public transient TenpoGroupLogic tenpoGroupLogic;

	/**
	 * ユーザグループ名
	 */
	@SubapplicationScope
	public String haUserGrpName;

	/**
	 * 名前
	 */
	@SubapplicationScope
	public String haUserName;

	/**
	 * フリガナ
	 */
	@SubapplicationScope
	public String haUserFurigana;

	/**
	 * 略称名
	 */
	@SubapplicationScope
	public String haUserNameShort;

	/**
	 * ユーザID
	 */
	@SubapplicationScope
	public String haUserIdReg;

	/**
	 * ユーザID（編集前）
	 */
	@SubapplicationScope
	public String haUserIdOld;

	/**
	 * パスワード
	 */
	@SubapplicationScope
	public String haPassReg;

	/**
	 * メールアドレス
	 */
	@SubapplicationScope
	public String haUserMail;

	/**
	 * 備考
	 */
	@SubapplicationScope
	public String haUserBikou;

	/**
	 * ログインロックフラグ
	 */
	@SubapplicationScope
	public boolean haLoginLockFlg;

	/**
	 * 公開プロフィール
	 */
	@SubapplicationScope
	public String haUserProfile;

	// 販促ユーザテーブルDTO保持項目
	/**
	 * 会社コード
	 */
	@SubapplicationScope
	public Integer companyCd;
	/**
	 * ユーザ画像ファイル名
	 */
	@SubapplicationScope
	public String haUserImage;
	/**
	 * ユーザ画像有無
	 */
	@SubapplicationScope
	public boolean haUserImgFlg;
	/**
	 * ユーザ画像URL
	 */
	@SubapplicationScope
	public String haUserImgUrl;
	/**
	 * 権限区分
	 */
	@SubapplicationScope
	public String roleKbn;
	/**
	 * 権限区分表示用
	 */
	@PageScope
	public String roleKbnDsp;
	/**
	 * 最初に表示するアプリコード
	 */
	@SubapplicationScope
	public String initServiceCd;
	/**
	 * 最初に表示する画面ID
	 */
	@SubapplicationScope
	public String initPartId;
	/**
	 * 最初に表示するジョイントメールアプリ番号
	 */
	@SubapplicationScope
	public Integer initMailApp;
	/**
	 * 最初に表示するジョイントメールフォルダ番号
	 */
	@SubapplicationScope
	public Integer initMailFolder;
	/**
	 * 最初に表示する顧客用途
	 */
	@SubapplicationScope
	public String initKokyakuYoutoKbn;
	/**
	 * ユーザグループコード
	 */
	@SubapplicationScope
	public Integer haUserGrpCd;
	/**
	 * ユーザデータ格納ディレクトリ名
	 */
	@SubapplicationScope
	public String haUserDataDir;
	/**
	 * 登録ユーザ
	 */
	@SubapplicationScope
	public String regUser;
	/**
	 * 登録日付
	 */
	@SubapplicationScope
	public Timestamp regDate;
	/**
	 * 登録日付(保持用文字列)
	 */
	@SubapplicationScope
	public String regDateStr;
	/**
	 * 更新ユーザ
	 */
	@SubapplicationScope
	public String updUser;
	/**
	 * 更新日付
	 */
	@SubapplicationScope
	public Timestamp timestamp;
	/**
	 * 更新日付(保持用文字列)
	 */
	@SubapplicationScope
	public String timestampStr;
	/**
	 * パスワード変更日時
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy年MM月dd日 HH時mm分")
	public Timestamp haPassUpdDate;
	/**
	 * パスワード有効期限日時
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy年MM月dd日")
	public Timestamp haPassValidDate;

	/**
	 * １会社につき一人のみの管理者を示すフラグ
	 */
	@SubapplicationScope
	public boolean haAdminUserFlg;

	/**
	 * 性別 09-09-29 POSで使用する為追加matuda
	 */
	@SubapplicationScope
	public String haUserSex;

	/**
	 * 性別表示用 09-09-29 POSで使用する為追加matuda
	 */
	@PageScope
	public String haUserSexDsp;

	/**
	 * 店舗グループNO
	 */
	@SubapplicationScope
	public Integer tenpoGroupNo;

	/**
	 * 店舗グループNO（編集前）
	 */
	@SubapplicationScope
	public Integer tenpoGroupNoOld;

	/**
	 * 店舗グループNO表示用
	 */
	@PageScope
	public String tenpoGroupNoDsp;

	/**
	 * RINXフィード投稿閲覧範囲（店舗グループNO）
	 */
	@SubapplicationScope
	public Integer rinxFeedTenpoGroupNo;

	/**
	 * RINXフィード投稿閲覧範囲（店舗グループNO）表示用
	 */
	@PageScope
	public String rinxFeedTenpoGroupNoDsp;

	/**
	 * 幹部フラグ
	 */
	@SubapplicationScope
	public boolean executiveFlg;
	/**
	 * 幹部フラグ(表示用)
	 */
	@PageScope
	public boolean executiveFlgDsp;

	/**
	 * Gentle表示フラグ
	 */
	@SubapplicationScope
	public boolean gentleDispFlg;
	/**
	 * Gentle表示フラグ(表示用)
	 */
	@PageScope
	public boolean gentleDispFlgDsp;

	/**
	 * ログイン情報保存cookie内文字列
	 */
	@SubapplicationScope
	public String haLoginInfoCookieStr;

	/**
	 * ToDo情報繰越区分
	 */
	@SubapplicationScope
	public String haTodoTakeOverKbn;

	/**
	 * ToDoアラート通知時間
	 */
	@SubapplicationScope
	public BigDecimal haTodoAlertTime;

	/**
	 * 最終繰り越し確認日付
	 */
	@SubapplicationScope
	public Timestamp haTodoTakeoverConfirmDate;

	/**
	 * ジョイントメール一覧画面表示方法区分
	 */
	@SubapplicationScope
	public String  haJmlistDispKbn;

	/**
	 * 葉山一色様カスタマイズ リピート率集計 担当者として非優先とするフラグ
	 */
	@SubapplicationScope
	public boolean tantouNonPriorityFlag;

	/**
	 * 共通DAO
	 */
	public UserConnectionDao userConnectionDao;

/*----------------------------------------------*/
/* 画面制御情報									*/
/*----------------------------------------------*/
	/**
	 * パスワード有効期限区分が無期限かどうかのフラグ
	 * true : 無期限
	 */
	@PageScope
	public boolean noPeriodFlg;

	/**
	 *deemedOverTimeHours
	 */
	@SubapplicationScope
	public Integer deemedOverTimeHours;

	/**
	 * deemedOverTimeMinutes
	 */
	@SubapplicationScope
	public Integer deemedOverTimeMinutes;

	/**
	 * yearOfApplication
	 */
	@SubapplicationScope
	public Integer yearOfApplication;

	/**
	 * monthOfApplication
	 */
	@SubapplicationScope
	public Integer monthOfApplication;

	/**
	 * haUserDeemedItems
	 */
	@SubapplicationScope
	public List<HaUserDeemedOvertimeDto> haUserDeemedItems;

	//スプレッド add 20210118 start
	/**
	* isDisplayBreakTimeFlg
	*/
	public boolean isDisplayBreakTimeFlg;
	//スプレッド add 20210118 end


/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// ユーザ情報取得
		HansokuUserDto dto =
			this.hmma00104Logic.selectHaUser( this.hansokuUserDto.getCompanyCd(), this.haUserIdReg );

		this.haUserDeemedItems =	this.hmma00104Logic.selectHaUserDeemed(this.hansokuUserDto.getCompanyCd(), this.haUserIdReg);

		int size = haUserDeemedItems.size();

		HaUserDeemedOvertimeDto haUserDeemedOvertimeDto = new HaUserDeemedOvertimeDto();
		if(haUserDeemedItems != null && haUserDeemedItems.size() >= 1) {
			haUserDeemedOvertimeDto =	haUserDeemedItems.get(size-1);
		}

		// ページにセット
		this.setPageInfo(dto,haUserDeemedOvertimeDto);

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		//スプレッド add 20210118 start
		this.isDisplayBreakTimeFlg = HmConst.HM_CUSTOMIZE_ON.equals(
		this.hmCommonLogic.getStrParam(this.hansokuUserDto.getCompanyCd(), null, HmConst.HMMA_DEEMED_OVERTIME_HOURS));
		//スプレッド add 20210118 end

		return null;
	}

	/**
	 * テーブルDTOからページ情報を設定する
	 */
	public void setPageInfo( final HansokuUserDto dto,final HaUserDeemedOvertimeDto deemedDto) throws IOException {

		CompanyDto coDto = this.hmma00104Logic.selCompanyById(this.hansokuUserDto.getCompanyCd());
		TenpoGroupDto tgDto = null;
		this.companyCd = dto.getCompanyCd();
		this.haUserIdReg = dto.getHaUserId();
		this.haUserIdOld = dto.getHaUserId(); 							//編集前ユーザIDを保持
		this.tenpoGroupNo = dto.getTenpoGroupNo();
		this.tenpoGroupNoOld = dto.getTenpoGroupNo();					//編集前の店舗グループNOを保持
		tgDto  = tenpoGroupLogic.getTenpoGroupDto(this.tenpoGroupNo);
		this.tenpoGroupNoDsp = tgDto.getTenpoGroupName();				//店舗グループNO表示用
		this.rinxFeedTenpoGroupNo = dto.getRinxFeedTenpoGroupNo();
		tgDto  = tenpoGroupLogic.getTenpoGroupDto(this.rinxFeedTenpoGroupNo);
		if (GrStr.isBlank(tgDto.getTenpoGroupName())) {					//RINXフィード投稿閲覧範囲（店舗グループNO）表示用
			this.rinxFeedTenpoGroupNoDsp = "未設定 ※所属店舗が投稿閲覧範囲になります。";
		} else {
			this.rinxFeedTenpoGroupNoDsp = tgDto.getTenpoGroupName();
		}
		this.executiveFlg = dto.isExecutiveFlg();
		this.executiveFlgDsp = dto.isExecutiveFlg();
		this.gentleDispFlg = dto.isGentleDispFlg();
		this.gentleDispFlgDsp = dto.isGentleDispFlg();
		this.haUserName = dto.getHaUserName();
//		this.haUserName = dto.getHaUserName();
		this.haUserFurigana = dto.getHaUserFurigana();
		this.haPassReg = dto.getHaPass();
		this.haUserMail = dto.getHaUserMail();
		this.haUserBikou = dto.getHaUserBikou();
		this.haUserImage = dto.getHaUserImage();
		if( null != dto.getHaUserImage() ) {
			this.haUserImgFlg = true;

			this.haUserImgUrl =
				hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
				HmConst.COMPANY_FOLDER_NAME + "/" +
				this.hansokuUserDto.getCompanyCd() + "/" +
				HmConst.USER_FOLDER_NAME + "/" +
				this.haUserIdReg + "/" +
				HmConst.USER_IMG_FOLDER_NAME + "/" +
				dto.getHaUserImage();
		}
		this.roleKbn = dto.getRoleKbn();
		this.roleKbnDsp = this.hmCommonLogic.getItemName(HmConst.HCD_USER_ROLE, dto.getRoleKbn());
		this.initServiceCd = dto.getInitServiceCd();
		this.initPartId = dto.getInitPartId();
		this.initMailApp = dto.getInitMailApp();
		this.initMailFolder = dto.getInitMailFolder();
		this.initKokyakuYoutoKbn = dto.getInitKokyakuYoutoKbn();
		this.regUser = dto.getRegUser();
		this.regDate = dto.getRegDate();
		this.regDateStr = dto.getRegDate().toString();
		this.updUser = dto.getUpdUser();
		this.timestamp = dto.getTimestamp();
		this.timestampStr = dto.getTimestamp().toString();
		this.haPassUpdDate = dto.getHaPassUpdDate();
		this.haUserGrpCd = dto.getHaUserGrpCd();
		this.haUserGrpName = dto.getHaUserGrpName();
		this.haAdminUserFlg = dto.isHaAdminUserFlg();
		this.haUserDataDir = dto.getHaUserDataDir();
		if( !GrStr.isBlank(dto.getHaUserSex()) ){ //09-09-29 POSで使用する為追加matuda
			this.haUserSex = dto.getHaUserSex();
			this.haUserSexDsp = this.hmCommonLogic.getItemName(HmConst.HCD_SEX_CD, dto.getHaUserSex());
		}
		if (!hmCommonLogic.isReadOnlySite()) {
			this.haLoginInfoCookieStr = dto.getHaLoginInfoCookieStr();
		} else {
			UserConnectionDto userConnectionDto = this.userConnectionDao.selectByCookieSaveInfo( companyCd, this.hansokuUserDto.getHaUserId() );
			this.haLoginInfoCookieStr = userConnectionDto.getHaLoginInfoCookieStr();
		}
		this.haTodoTakeOverKbn = dto.getHaTodoTakeOverKbn();
		this.haTodoAlertTime = dto.getHaTodoAlertTime();
		this.haTodoTakeoverConfirmDate = dto.getHaTodoTakeoverConfirmDate();
		this.haJmlistDispKbn = dto.getHaJmlistDispKbn();
		//画面制御情報の設定
		if(HmConst.PV_PERIODKBN_NO.equals(coDto.getCoPassvalidPeriodKbn())){
			this.noPeriodFlg = true;
		}else{
			this.noPeriodFlg = false;
			//パスワード有効期限日時の計算
			Integer validDays = new Integer(coDto.getCoPassvalidDays());
			this.haPassValidDate = GrDate.addDate(dto.getHaPassUpdDate(), validDays.intValue()-1);	//パスワード変更日時+X日
		}

		this.haLoginLockFlg = dto.isHaLoginLockFlg();

		this.haUserProfile = dto.getHaUserProfile();

		this.haUserNameShort = dto.getHaUserNameShort();

		this.tantouNonPriorityFlag = dto.isTantouNonPriorityFlag();

          //  Set minutes,hours,month,year
		  if(deemedDto != null) { this.deemedOverTimeHours =
		  deemedDto.getDeemedOvertimeHours();

		  this.deemedOverTimeMinutes = deemedDto.getDeemedOvertimeMinutes();

		  this.yearOfApplication = deemedDto.getYearOfApplication();

		  this.monthOfApplication = deemedDto.getMonthOfApplication();

		  }



	}

	/**
	 * 編集画面への遷移
	 * @return
	 */
	@TakeOver
	public Class doHmma00103() {

		return Hmma00103Page.class;
	}

	/**
	 * 一覧画面への遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="haUserItems,pageNum00100,haUserNameSearch,haUserGrpCdSerach,roleKbnSearch,tenpoGroupNoSearch,sortType00100,pageLimit00100")
	public Class doHmma00100() {

		return Hmma00100Page.class;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * ユーザ画像URL[ダイナミックプロパティ]
	 * @return
	 */
	public String getHaUserImgUrlLinkHref(){
		if( true == GrStr.isBlank( this.haUserImgUrl ) ) {
			return "";
		} else {
			String smdHtmlTempDir =
				HmConst.COMPANY_FOLDER_NAME +
				File.separator +
				this.getHansokuUserDto().getCompanyCd() +
				File.separator +
				HmConst.USER_FOLDER_NAME +
				File.separator +
				this.haUserDataDir +
				File.separator +
				HmConst.USER_IMG_FOLDER_NAME +
				File.separator +
				GrFile.getFnameFromUrl( this.haUserImgUrl );

			return 	"hmma00112.html" +
					"?printType=" + HmConst.PRINT_TYPE_BINARY +
					"&dataPath=" + smdHtmlTempDir;
		}
	}

	/**
	 * 一般ユーザを示す
	 * @return
	 */
	public boolean isNormalUser() {

		if( true == HmConst.USER_ROLE_NORMAL.equals( this.roleKbn ) ) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 社内管理者か否か
	 * @return
	 */
	public boolean isadminUser() {

		if( true == HmConst.USER_ROLE_ADMIN.equals( this.roleKbn )
				&& true == this.haAdminUserFlg ) {
			return true;
		} else {
			return false;
		}
	}
/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}


	//スプレッド add 20210118 start
			/**
			 *
			 * @return
			 */
			public boolean isDisplayBreakTime() {
				return this.isDisplayBreakTimeFlg;
			}
}
