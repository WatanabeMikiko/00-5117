/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma003;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Email;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.util.UploadedFile;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.logic.HmHaUserGroupLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 個人設定-ユーザ情報の編集
 *
 * @author h.ikemoto
 *
 */
public class Hmma00301Page extends Hmma003Page {

	/**
	 * 販促ユーザグループに関する共通ロジック
	 */
	public transient HmHaUserGroupLogic hmHaUserGroupLogic;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * メールアドレス
	 */
	@SubapplicationScope
	@Email(target="doUpdate2", pattern=HmConst.EMAIL_VALIDATOR_PATTERN)
	@Length(maximum=100, target="doUpdate2")
	public String haUserMail;

	/**
	 * 備考
	 */
	@SubapplicationScope
	@Length(maximum=1000, target="doUpdate2")
	public String haUserBikou;

	/**
	 * パスワード変更日時
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy年MM月dd日 HH時mm分")
	public Timestamp haPassUpdDate;
	/**
	 * パスワード有効期限日時
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy年MM月dd日")
	public Timestamp haPassValidDate;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * パスワード（更新用）
	 */
	@PageScope
	@Length(maximum=30, target="doUpdate2")
	@RegularExpression( messageId="Eapp0006",pattern = "[0-9a-zA-Z]+(-[0-9a-zA-Z]+)*", target="doUpdate2")
	public String haPassForUpd;
	/**
	 * パスワード（確認用）
	 */
	@PageScope
	@Length(maximum=30, target="doUpdate2")
	@RegularExpression( messageId="Eapp0006",pattern = "[0-9a-zA-Z]+(-[0-9a-zA-Z]+)*", target="doUpdate2")
	public String haPassConfirm;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * パスワード有効期限区分が無期限かどうかのフラグ
	 * true : 無期限
	 */
	@PageScope
	public boolean noPeriodFlg;
/*----------------------------------------------*/
/* その他										*/
/*----------------------------------------------*/
	/**
	 * 画面に表示するメッセージID
	 */
	public String messageId;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00301Logic hmma00301Logic;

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
	@Required(target="doUpdate2")
	public String roleKbn;

	/**
	 * 名前
	 */
	@SubapplicationScope
	@Required(target="doUpdate2")
	@Length(maximum=100, target="doUpdate2")
	public String haUserName;

	/**
	 * ユーザID
	 */
	@SubapplicationScope
	@Required(target="doUpdate2")
	@Length(maximum=30, target="doUpdate2")
	@RegularExpression( messageId="Wapp1013",pattern = HmConst.PATTERN_HA_USER_IDPASS, target="doUpdate2")
	public String haUserId;

	/**
	 * ユーザID（編集前）
	 */
	@SubapplicationScope
	public String haUserIdOld;


	/**
	 * フリガナ
	 */
	@SubapplicationScope
	@Length(maximum=100, target="doUpdate2")
	@RegularExpression( messageId="Eapp0014",pattern = HmConst.PATTERN_ZENKAKU_KATAKANA_ZENKAKKO, target="doUpdate2")
	public String haUserFurigana;

	/**
	 * 略称名
	 */
	@SubapplicationScope
	@Length(maximum=5, target="doUpdate2")
	public String haUserNameShort;

	/**
	 * パスワード
	 */
	@SubapplicationScope
	@Required(target="doUpdate2")
	@Length(maximum=30, target="doUpdate2")
	@RegularExpression( messageId="Wapp1014",pattern = HmConst.PATTERN_HA_USER_IDPASS, target="doUpdate2")
	public String haPass;


	/**
	 * アップロードファイル
	 */
	@SubapplicationScope
	public UploadedFile uploadedFile;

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


/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 */
	public Class<?> initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 設定・削除後のメッセージ表示
		if( null != this.messageId ) {
			FacesMessageUtil.addInfoMessage( this.messageId );
		}
		this.messageId = null;

		companyCd = this.getHansokuUserDto().getCompanyCd();
    	//名前
    	haUserName = this.getHansokuUserDto().getHaUserName();
    	//フリガナ
    	haUserFurigana = this.getHansokuUserDto().getHaUserFurigana();
    	//略称名
    	haUserNameShort = this.getHansokuUserDto().getHaUserNameShort();
    	//ユーザID
    	haUserId = this.getHansokuUserDto().getHaUserId();
    	haUserIdOld = this.getHansokuUserDto().getHaUserId();
    	//ユーザパスワード
    	haPass = this.getHansokuUserDto().getHaPass();
    	this.oldPassword = this.getHansokuUserDto().getHaPass();
    	//メールアドレス
    	haUserMail = this.getHansokuUserDto().getHaUserMail();
    	//画像
		if( null != this.getHansokuUserDto().getHaUserImage() ) {
			this.haUserImgFlg = true;
			this.haUserImgUrl =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) + "/" +
				HmConst.COMPANY_FOLDER_NAME + "/" +
				this.hansokuUserDto.getCompanyCd() + "/" +
				HmConst.USER_FOLDER_NAME + "/" +
				this.haUserId + "/" +
				HmConst.USER_IMG_FOLDER_NAME + "/" +
				this.getHansokuUserDto().getHaUserImage();
		}
		haUserImage = this.getHansokuUserDto().getHaUserImage();
		if (!GrStr.isBlank(haUserImage)) {
			this.haUserImgFlg = true;
		} else {
			this.haUserImgFlg = false;
		}
    	//備考
    	haUserBikou = this.getHansokuUserDto().getHaUserBikou();

    	//権限区分
    	roleKbn = this.getHansokuUserDto().getRoleKbn();
    	//最初に表示するアプリコード
    	initServiceCd = this.getHansokuUserDto().getInitServiceCd();
    	//最初に表示する画面ID
    	initPartId = this.getHansokuUserDto().getInitPartId();
    	//最初に表示する顧客用途
    	initKokyakuYoutoKbn = this.getHansokuUserDto().getInitKokyakuYoutoKbn();
    	//最初に表示するジョイントメールのアプリ番号
    	initMailApp = this.getHansokuUserDto().getInitMailApp();
    	//最初に表示するジョイントメールのフォルダ番号
		initMailFolder = this.getHansokuUserDto().getInitMailFolder();
    	//登録ユーザ
    	regUser = this.getHansokuUserDto().getRegUser();
    	//登録日付
    	regDate = this.getHansokuUserDto().getRegDate();
    	//更新ユーザ
    	updUser = this.getHansokuUserDto().getUpdUser();
    	//更新日付
    	timestamp = this.getHansokuUserDto().getTimestamp();
    	//パスワード変更日時
    	this.haPassUpdDate = this.getHansokuUserDto().getHaPassUpdDate();
		//画面制御情報の設定
		CompanyDto coDto = this.hmma00301Logic.selCompanyById(this.hansokuUserDto.getCompanyCd());
		if(HmConst.PV_PERIODKBN_NO.equals(coDto.getCoPassvalidPeriodKbn())){
			this.noPeriodFlg = true;
		}else{
			this.noPeriodFlg = false;
			//パスワード有効期限日時の計算
			Integer validDays = new Integer(coDto.getCoPassvalidDays());
			this.haPassValidDate = GrDate.dateToTimestamp(GrDate.addDate(this.getHansokuUserDto().getHaPassUpdDate(), validDays.intValue()-1));	//パスワード変更日時+X日
		}

    	//super.initialize();

		// ユーザイメージ画像テンポラリフォルダの削除
		this.hmma00301Logic.delHaUserTmpDir( this.hansokuUserDto );

		//現パスワードの保存
		this.oldPassword = haPass;

		// ユーザグループリストを取得
		this.haUserGrpCdItems =
			this.hmHaUserGroupLogic.getHaUserGrpList( this.hansokuUserDto.getCompanyCd() );
		// 役割リストを取得
		this.roleKbnItems =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_USER_ROLE );

		this.timestampStr = this.timestamp.toString();

		return null;

	}

	/**
	 * 更新
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="messageId")
	public Class<?> doUpdate2() throws IOException {

		//2010/07/10 ikemoto 再入力パスワードを削除
		this.haPass = this.haPassForUpd;
		/*
		//パスワード変更時の処理
		if(!GrStr.isBlank(this.haPassForUpd)){
			if(GrStr.isBlank(this.haPassConfirm)){
				//再入力パスワードが未入力
	    		this.facesMessageHelper.addWarnMessage("includeChildBody:hmma00301Form:haPassConfirm", "Wapp1031");
				return null;
			}else{
				if(!this.haPassForUpd.equals(this.haPassConfirm)){
					//変更パスワードと再入力パスワードが異なっている
		    		this.facesMessageHelper.addWarnMessage("includeChildBody:hmma00301Form:haPassForUpd", "Wapp1032");
					return null;
				}else{
					//変更用パスワードを設定
					this.haPass = this.haPassForUpd;
				}
			}
		}
		*/

		//メールアドレス
		//super.haUserMail = this.haUserMail;
		//備考
		//super.haUserBikou = this.haUserBikou;

		//super.doUpdate();

		// 入力値チェック
		this.hmma00301Logic.validateHaUserId( this.hansokuUserDto.getCompanyCd(), this.haUserId, this.haUserIdOld );

		// 画像処理
		if( null != this.uploadedFile ) {
			// ユーザ画像テンポラリフォルダに画像をアップロード
			this.hmma00301Logic.uploadHaUserImageTmp(
					this.uploadedFile, this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserDataDir() );
		} else if( null == this.hmma00301Logic.getHaUserTempImage( this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserDataDir() ) ) {
			// ユーザ画像テンポラリフォルダを削除
			this.hmma00301Logic.delHaUserTmpDir(this.hansokuUserDto);
		}

		// ユーザ画像テンポラリフォルダの画像の設定
		this.haUserTempImage =
			this.hmma00301Logic.getHaUserTempImage( this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserDataDir() );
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
		this.hmma00301Logic.doUpdate( this, this.hansokuUserDto );


//		//ログイン情報の更新
//		HansokuUserDto dto = hmma00301Logic.getUserInfo(this.companyCd, this.haUserId);
//		//氏名
//		this.hansokuUserDto.setHaUserName(dto.getHaUserName());
//		//ユーザID
//		this.hansokuUserDto.setHaUserId(dto.getHaUserId());
//		//パスワード
//		this.hansokuUserDto.setHaPass(dto.getHaPass());
//		//メールアドレス
//		this.hansokuUserDto.setHaUserMail(dto.getHaUserMail());
//		//画像
//		this.hansokuUserDto.setHaUserImage(dto.getHaUserImage());
//    	//備考
//    	this.hansokuUserDto.setHaUserBikou(dto.getHaUserBikou());
//    	//更新ユーザ
//    	this.hansokuUserDto.setUpdUser(dto.getUpdUser());
//    	//更新日付
//    	this.hansokuUserDto.setTimestamp(dto.getTimestamp());
//    	//パスワード変更日時
//    	this.hansokuUserDto.setHaPassUpdDate(dto.getHaPassUpdDate());
		//画面制御情報の設定
		CompanyDto coDto = this.hmma00301Logic.selCompanyById(this.hansokuUserDto.getCompanyCd());
		if(HmConst.PV_PERIODKBN_NO.equals(coDto.getCoPassvalidPeriodKbn())){
			this.noPeriodFlg = true;
		}else{
			this.noPeriodFlg = false;
			//パスワード有効期限日時の計算
			Integer validDays = new Integer(coDto.getCoPassvalidDays());
			this.haPassValidDate = GrDate.dateToTimestamp(GrDate.addDate(this.getHansokuUserDto().getHaPassUpdDate(), validDays.intValue()-1));	//パスワード変更日時+X日
		}

		// 削除後の表示メッセージ設定
		this.messageId = "Iapp1031";

		// 初期画面に遷移
		return Hmma00301Page.class;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * ユーザ画像URL[ダイナミックプロパティ]
	 * @return
	 */
	public String getHaUserImgUrlHref(){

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

			return 	"hmma00312.html" +
					"?printType=" + HmConst.PRINT_TYPE_BINARY +
					"&dataPath=" + smdHtmlTempDir;
		}
	}

	/**
	 * ユーザ情報の編集画面遷移処理（サブメニュー）
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public String doCancel() {

		// 初期画面に遷移
		return this.getHansokuUserDto().getInitPartId();
	}


	/**
	 * ユーザ情報の編集画面遷移処理（サブメニュー）
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma00301() {

		return Hmma00301Page.class;
	}

	/**
	 * 表示の設定画面遷移処理（サブメニュー）
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma00300() {

		return Hmma00300Page.class;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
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

		this.haUserDataDir = this.haUserId;

		return null;
	}

}
