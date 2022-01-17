/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma001;

import java.io.IOException;
import java.text.ParseException;
import java.util.List;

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
import jp.co.groony.util.GrFile;

/**
 * ユーザ登録
 * @author ootsubo
 */
public class Hmma00101Page extends Hmma001Page {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00101Logic hmma00101Logic;

	/**
	 * 権限設定画面(ユーザ登録時)Viewid
	 */
	private static final String HMMA00102_VIEWID = "hmma00102.html";

	/**
	 * ユーザグループリスト
	 */
	@PageScope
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
	@Required(target="doHmma00102")
	public String roleKbn;

	/**
	 * ユーザ名
	 */
	@SubapplicationScope
	@Required(target="doHmma00102")
	@Length(maximum=100, target="doHmma00102")
	public String haUserName;

	/**
	 * フリガナ
	 */
	@SubapplicationScope
	@Length(maximum=100, target="doHmma00102")
	@RegularExpression( messageId="Eapp0014",pattern = HmConst.PATTERN_ZENKAKU_KATAKANA_ZENKAKKO, target="doHmma00102")
	public String haUserFurigana;

	/**
	 * 略称名
	 */
	@SubapplicationScope
	@Length(maximum=5, target="doHmma00102")
	public String haUserNameShort;

	/**
	 * ユーザID
	 */
	@SubapplicationScope
	@Required(target="doHmma00102")
	@Length(maximum=30, target="doHmma00102")
	@RegularExpression( messageId="Eapp0005",pattern = "[0-9a-zA-Z]+(-[0-9a-zA-Z]+)*", target="doHmma00102")
	public String haUserIdReg;

	/**
	 * ユーザパスワード
	 */
	@SubapplicationScope
	@Required(target="doHmma00102")
	@Length(maximum=30, target="doHmma00102")
	@RegularExpression( messageId="Wapp1014",pattern = HmConst.PATTERN_HA_USER_IDPASS, target="doHmma00102")
	public String haPassReg;

	/**
	 * ユーザメールアドレス
	 */
	@SubapplicationScope
	@Email(target="doHmma00102", pattern=HmConst.EMAIL_VALIDATOR_PATTERN)
	@Length(maximum=100, target="doHmma00102")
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
	@Length(maximum=1000, target="doHmma00102")
	public String haUserBikou;

	/**
	 * 公開プロフィール
	 */
	@SubapplicationScope
	@Length(maximum=45, target="doHmma00102")
	public String haUserProfile;

	/**
	 * ユーザデータ格納ディレクトリ名
	 */
	@SubapplicationScope
	public String haUserDataDir;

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
	@Required(target="doHmma00102")
	public Integer tenpoGroupNo;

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
	 * 葉山一色様カスタマイズ リピート率集計 担当者として非優先とするフラグ
	 */
	@SubapplicationScope
	public boolean tantouNonPriorityFlag;

	/**
	 * deemedOverTimeHours
	 */
	@SubapplicationScope
	@LongRange(minimum = 00,maximum = 99,target = "doHmma00102")
	public Integer deemedOverTimeHours;

	/**
	 * deemedOverTimeHours
	 */
	@SubapplicationScope
	@LongRange(minimum = 00,maximum = 59,target = "doHmma00102")
	public Integer deemedOverTimeMinutes;

	/**
	 * deemedYear
	 */
	@SubapplicationScope
	public Integer yearOfApplication;

    /**
     * deemedMonth
     */
	@SubapplicationScope
	public Integer monthOfApplication;

	/**
	 * deemedYearItems
	 */
	@SubapplicationScope
	public List<FormListDto> yearOfApplicationItems;

	/**
	 * deemedMonthItems
	 */
	@SubapplicationScope
	public List<FormListDto> monthOfApplicationItems;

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
	public Class<?> initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 権限設定画面からの戻り時でなければ各種初期設定を行う
		if( false == GrFile.getFnameFromUrl(this.previousViewId).equals(HMMA00102_VIEWID) ){
			// ユーザイメージ画像テンポラリフォルダの削除
			this.hmma00101Logic.delHaUserTmpDir( this.hansokuUserDto );
		}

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

		// ログインユーザが所属している店舗グループNOを設定
		this.tenpoGroupNo = this.hansokuUserDto.getTenpoGroupNo();

		this.haUserIdReg = "";
		this.haPassReg = "";

		//Added Month and year
		this.monthOfApplicationItems =hmma00101Logic.getDeemedMonths();
		this.yearOfApplicationItems = hmma00101Logic.getDeemedYears();

		//スプレッド add 20210118 start
		this.isDisplayBreakTimeFlg = HmConst.HM_CUSTOMIZE_ON.equals(
			this.hmCommonLogic.getStrParam(this.hansokuUserDto.getCompanyCd(), null, HmConst.HMMA_DEEMED_OVERTIME_HOURS));
		//スプレッド add 20210118 end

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
	 * 権限設定画面への遷移
	 * @return
	 * @throws ParseException
	 */
	public Class<?> doHmma00102() throws IOException, ParseException {

		// 入力値チェック
		this.hmma00101Logic.validateHaUserId( this.hansokuUserDto.getCompanyCd(), this.haUserIdReg );

		if (this.isDisplayBreakTimeFlg) {
			//Validate method for year and month
			this.hmma00101Logic.validateHauserDeemed(this.yearOfApplication,this.monthOfApplication,this.deemedOverTimeHours,this.deemedOverTimeMinutes);
		}

		// 画像処理
		if( null != this.uploadedFile ) {
			// ユーザ画像テンポラリフォルダに画像をアップロード
			this.hmma00101Logic.uploadHaUserImageTmp(
					this.uploadedFile, this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserDataDir() );
		} else if( null ==
			this.hmma00101Logic.getHaUserTempImage(
					this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserDataDir() ) ) {
			// ユーザ画像テンポラリフォルダを削除
			this.hmma00101Logic.delHaUserTmpDir(this.hansokuUserDto);
		}

		return Hmma00102Page.class;
	}

	/**
	 * 一覧画面への遷移
	 * @return
	 */
	@TakeOver(type=
		TakeOverType.INCLUDE,
		properties="haUserItems,pageNum00100,haUserNameSearch,haUserGrpCdSerach,roleKbnSearch,tenpoGroupNoSearch,sortType00100,pageLimit00100")
	public Class<?> doHmma00100() {

		return Hmma00100Page.class;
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
