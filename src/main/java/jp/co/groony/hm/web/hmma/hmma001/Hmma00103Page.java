/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma001;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.Calendar;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Email;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.util.UploadedFile;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.logic.HaUserAttendanceAgrregateLogic;
import jp.co.groony.hm.logic.TenpoGroupLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * ユーザ情報編集
 * @author ootsubo
 *
 */
public class Hmma00103Page extends Hmma001Page {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00103Logic hmma00103Logic;

	/**
	 * 店舗グループテキスト共通ロジック
	 */
	public transient TenpoGroupLogic tenpoGroupLogic;

	/**
	 * ユーザグループリスト
	 */
	@SubapplicationScope
	public List<FormListDto> haUserGrpCdItems;

	/**
	 * ユーザグループコード
	 */
	@SubapplicationScope
	public String haUserGrpCd;

	/**
	 * 役割リスト
	 */
	@PageScope
	public List<FormListDto> roleKbnItems;

	/**
	 * 役割区分
	 */
	@SubapplicationScope
	@Required(target="doUpdate")
	public String roleKbn;

	/**
	 * 名前
	 */
	@SubapplicationScope
	@Required(target="doUpdate")
	@Length(maximum=100, target="doUpdate")
	public String haUserName;

	/**
	 * フリガナ
	 */
	@SubapplicationScope
	@Length(maximum=100, target="doUpdate")
	@RegularExpression( messageId="Eapp0014",pattern = HmConst.PATTERN_ZENKAKU_KATAKANA_ZENKAKKO, target="doUpdate")
	public String haUserFurigana;

	/**
	 * 略称名
	 */
	@SubapplicationScope
	@Length(maximum=5, target="doUpdate")
	public String haUserNameShort;

	/**
	 * ユーザID
	 */
	@SubapplicationScope
	@Required(target="doUpdate")
	@Length(maximum=30, target="doUpdate")
	@RegularExpression( messageId="Wapp1013",pattern = HmConst.PATTERN_HA_USER_IDPASS, target="doUpdate")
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
	@Required(target="doUpdate")
	@Length(maximum=30, target="doUpdate")
	@RegularExpression( messageId="Wapp1014",pattern = HmConst.PATTERN_HA_USER_IDPASS, target="doUpdate")
	public String haPassReg;

	/**
	 * メールアドレス
	 */
	@SubapplicationScope
	@Email(target="doUpdate", pattern=HmConst.EMAIL_VALIDATOR_PATTERN)
	@Length(maximum=100, target="doUpdate")
	public String haUserMail;

	/**
	 * アップロードファイル
	 */
	@SubapplicationScope
	public UploadedFile uploadedFile;

	/**
	 * 備考
	 */
	@SubapplicationScope
	@Length(maximum=1000, target="doUpdate")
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
	@Length(maximum=45, target="doUpdate")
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
	 * ユーザ画像削除有無
	 */
	@PageScope
	public boolean haUserImgDel;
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
	 * １会社につき一人のみの管理者を示すフラグ
	 */
	@SubapplicationScope
	public boolean haAdminUserFlg;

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
	@TimestampConverter(pattern="yyyy-MM-dd HH:mm:ss")
	public Timestamp haPassUpdDate;

	/**
	 * ユーザ画像テンポラリフォルダの画像URL
	 */
	@PageScope
	public String haUserTempImageUrl;

	/**
	 * ユーザ画像テンポラリフォルダの画像
	 */
	@PageScope
	public String haUserTempImage;

	/**
	 *ユーザ画像テンポラリフォルダに画像が登録されているか
	 */
	@PageScope
	public boolean haUserTempImageFlg;

	/**
	 * 現パスワード
	 */
	@SubapplicationScope
	public String oldPassword;

	/**
	 * 性別リスト　09-09-29 POSで使用する為追加matuda
	 */
	@PageScope
	public List<FormListDto> haUserSexItems;

	/**
	 * 性別 09-09-29 POSで使用する為追加matuda
	 */
	@SubapplicationScope
	public String haUserSex;

	/**
	 * 店舗グループNOリスト
	 */
	@PageScope
	public List<FormListDto> tenpoGroupNoItems;

	/**
	 * 店舗グループNO
	 */
	@SubapplicationScope
	@Required(target="doUpdate")
	public Integer tenpoGroupNo;

	/**
	 * 店舗グループNO（編集前）
	 */
	@SubapplicationScope
	public Integer tenpoGroupNoOld;

	/**
	 * RINXフィード投稿閲覧範囲（店舗グループNO）リスト
	 */
	@PageScope
	public List<FormListDto> rinxFeedTenpoGroupNoItems;

	/**
	 * RINXフィード投稿閲覧範囲（店舗グループNO）
	 */
	@SubapplicationScope
	public Integer rinxFeedTenpoGroupNo;

	/**
	 * 幹部フラグ
	 */
	@SubapplicationScope
	public boolean executiveFlg;

	/**
	 * Gentle表示フラグ
	 */
	@SubapplicationScope
	public boolean gentleDispFlg;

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
	 * 店員休日時間存在フラグ
	 */
	@PageScope
	public boolean haUserHolidayTimeExistsFlag;

	/**
	 * 葉山一色様カスタマイズ リピート率集計 担当者として非優先とするフラグ
	 */
	@SubapplicationScope
	public boolean tantouNonPriorityFlag;

	/**
	 * deemedOverTimeHours
	 */
	@SubapplicationScope
	@LongRange(minimum = 00,maximum = 99,target = "doUpdate")
	public Integer deemedOverTimeHours;

	/**
	 * deemedOverTimeMinutes
	 */
	@SubapplicationScope
	@LongRange(minimum = 00,maximum = 59,target = "doUpdate")
	@NumberConverter(pattern="00")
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
	 * yearOfApplicationItems
	 */
	@SubapplicationScope
	public List<FormListDto> yearOfApplicationItems;

	/**
	 *monthOfApplicationItems
	 */
	@SubapplicationScope
	public List<FormListDto> monthOfApplicationItems;

	//スプレッド add 20210118 start
	/**
	 * isDisplayBreakTimeFlg
	 */
	@PageScope
	public boolean isDisplayBreakTimeFlg;

	public HaUserAttendanceAgrregateLogic haUserAttendanceAgrregateLogic;

	//スプレッド add 20210118 end

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class<?> initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// ユーザイメージ画像テンポラリフォルダの削除
		this.hmma00103Logic.delHaUserTmpDir( this.hansokuUserDto );

		//現パスワードの保存
		this.oldPassword = haPassReg;

		// ユーザグループリストを取得
		this.haUserGrpCdItems =
			this.hmHaUserGroupLogic.getHaUserGrpList( this.hansokuUserDto.getCompanyCd() );

		// 役割リストを取得
		this.roleKbnItems =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_USER_ROLE );

		// 性別リスト取得 09-09-29 POSで使用する為追加matuda
		this.haUserSexItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_SEX_CD);

		// 店舗グループNOリスト取得
		this.tenpoGroupNoItems =
			tenpoGroupLogic.getTenpoGroupLis(
					this.hansokuUserDto.getCompanyCd(),
					this.hansokuUserDto.getHaUserId(), true, true, true);

		this.rinxFeedTenpoGroupNoItems = this.tenpoGroupNoItems;

//		this.timestampStr = this.timestamp.toString();

		this.haUserHolidayTimeExistsFlag = this.hmma00103Logic.isHaUserHolidayTimeExists(this.hansokuUserDto.getCompanyCd(), this.haUserIdOld);

		//Added Deemed Month of appliction
		this.monthOfApplicationItems =hmma00103Logic.getDeemedMonths();

		//Added Deemed Year of application
		this.yearOfApplicationItems = hmma00103Logic.getDeemedYears();

		//スプレッド add 20210122 start
		this.isDisplayBreakTimeFlg = HmConst.HM_CUSTOMIZE_ON.equals(
			this.hmCommonLogic.getStrParam(this.hansokuUserDto.getCompanyCd(), null, HmConst.HMMA_DEEMED_OVERTIME_HOURS));
		//スプレッド add 20210122 end

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * 更新
	 * @return
	 * @throws ParseException
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="haUserNameSearch,haUserGrpCdSerach,roleKbnSearch,tenpoGroupNoSearch,pageNum00100,sortType00100,pageLimit00100")
	public Class<?> doUpdate() throws IOException, ParseException {

		// 入力値チェック
		this.hmma00103Logic.validateHaUserId( this.hansokuUserDto.getCompanyCd(), this.haUserIdReg, this.haUserIdOld );

		//店舗グループが変更された場合、ユーザの店員休日時間を削除する
		if(!this.tenpoGroupNo.equals(this.tenpoGroupNoOld)){
			if(this.haUserHolidayTimeExistsFlag){
				//ユーザの店員休日時間を全て削除
				this.hmma00103Logic.deleteHaUserHolidayTimeByUserId(this.hansokuUserDto.getCompanyCd(), this.haUserIdOld);
			}else{
				this.haUserHolidayTimeExistsFlag = this.hmma00103Logic.isHaUserHolidayTimeExists(this.hansokuUserDto.getCompanyCd(), this.haUserIdOld);
				if(this.haUserHolidayTimeExistsFlag){
					//ユーザ情報編集中にシフトが登録された
					FacesMessageUtil.addWarnMessage("Wapp1018");
					return null;
				}
			}
		}

		// 画像処理
		if( null != this.uploadedFile ) {
			// ユーザ画像テンポラリフォルダに画像をアップロード
			this.hmma00103Logic.uploadHaUserImageTmp(
					this.uploadedFile, this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserDataDir() );
		} else if( null == this.hmma00103Logic.getHaUserTempImage( this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserDataDir() ) ) {
			// ユーザ画像テンポラリフォルダを削除
			this.hmma00103Logic.delHaUserTmpDir(this.hansokuUserDto);
		}

		// ユーザ画像テンポラリフォルダの画像の設定
		this.haUserTempImage =
			this.hmma00103Logic.getHaUserTempImage( this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserDataDir() );
		if( null != this.haUserTempImage ) {
			// 画像あり
			this.haUserTempImageFlg = true;
			this.haUserTempImageUrl =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
				HmConst.COMPANY_FOLDER_NAME + "/" +
				this.hansokuUserDto.getCompanyCd() + "/" +
				HmConst.USER_IMG_FOLDER_NAME + "/" +
				HmConst.USER_IMGTEMP_FOLDER_NAME + "_" + this.hansokuUserDto.getHaUserId() + "/" +
				this.haUserTempImage;
		} else {
			// 画像なし
			this.haUserTempImageFlg = false;
			this.haUserTempImage = null;
			this.haUserTempImageUrl = null;
		}

		// 更新
		this.hmma00103Logic.doUpdate( this, this.hansokuUserDto );

		if (this.isDisplayBreakTimeFlg) {
			//Update HauserDeemedOverTimeDto
			this.hmma00103Logic.updateHaUserDeemedOvertime(this);
		}


		//初期年取得(現年)
		Integer year = Integer.valueOf(GrDate.timestampToStr(GrDate.getSysTimestamp(), "yyyy"));
		//初期月取得(現月)
		Integer month = Integer.valueOf(GrDate.timestampToStr(GrDate.getSysTimestamp(), "MM"));
		//集計月作成
		Timestamp startDate=GrDate.getSysTimestamp();
		try {
			startDate = GrDate
					.dateToTimestamp(GrDate.strToDate3(year + "/" + month + "/1", "yyyy/MM/dd"));
		} catch (ParseException e) {
			// TODO 自動生成された catch ブロック
			e.printStackTrace();
		}
		Calendar cal = Calendar.getInstance();
		cal.set(year, month - 1, 1);
		int last = cal.getActualMaximum(Calendar.DATE);
		cal.set(year, month - 1, last);
		Timestamp endDate = new Timestamp(cal.getTimeInMillis());

		Timestamp fromDate = GrDate.rdownTimestamp(GrDate.dateToTimestamp(startDate), "HOUR");
		Timestamp toDate = GrDate.rdownTimestamp(GrDate.dateToTimestamp(endDate), "HOUR");
		haUserAttendanceAgrregateLogic.processAttendance(this.hansokuUserDto.getCompanyCd().toString(),	 this.haUserIdReg,
				fromDate.toString(),toDate.toString());


		// 一覧画面に遷移
		return Hmma00100Page.class;
	}

	/**
	 * ユーザ詳細画面への遷移(戻る)
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="haUserIdReg,haUserNameSearch,haUserGrpCdSerach,roleKbnSearch,tenpoGroupNoSearch,pageNum00100,sortType00100,pageLimit00100")
	public Class<?> doHmma00104() {

		this.haUserIdReg = this.haUserIdOld;

		return Hmma00104Page.class;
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
	 * グループ選択オブジェクト 活性・不活性
	 * @return
	 */
	public boolean gethaUserGrpCdDisabled(){

		return isadminUser();
	}

	/**
	 * 役割選択オブジェクト 活性・不活性
	 * @return
	 */
	public boolean getroleKbnDisabled(){

		return isadminUser();
	}

	/**
	 * 所属店舗グループオブジェクト 活性・不活性
	 * @return
	 */
	public boolean gettenpoGroupNoDisabled(){

		return isadminUser();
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
