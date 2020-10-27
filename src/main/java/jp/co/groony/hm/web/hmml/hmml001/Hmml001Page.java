/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * 新規会員登録 スーパークラス
 */
package jp.co.groony.hm.web.hmml.hmml001;

import java.io.File;
import java.io.IOException;
import java.util.List;

import javax.faces.internal.ValidatorChain;
import javax.faces.validator.Validator;

import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.validator.EmailValidator;
import org.seasar.teeda.extension.validator.TLengthValidator;
import org.seasar.teeda.extension.validator.TRegularExpressionValidator;
import org.seasar.teeda.extension.validator.TRequiredValidator;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.TemporaryReservationDetailsDto;
import jp.co.groony.hm.dto.TemporaryReservationDto;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * PC用会員ページ － 新規会員登録 スーパークラス
 *
 * @author abe
 *
 */
public abstract class Hmml001Page extends HmmlPage {

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/**
	 * 一時会員予約番号（パラメータ）
	 */
	@SubapplicationScope
	public String p1;

	/**
	 * 一時会員予約番号
	 */
	@SubapplicationScope
	public Integer tempRegistNum;

	/**
	 * 店舗名称
	 */
	@SubapplicationScope
	public String kaiinSyamei;

	/**
	 * 会社のロゴ画像のパス
	 */
	@SubapplicationScope
	public String kaiinSyaLogoImagePath;

	/**
	 * 一時予約 Dto
	 */
	@SubapplicationScope
	public TemporaryReservationDto tempReservDto;

	/**
	 * 一時予約詳細 Dto リスト
	 */
	@SubapplicationScope
	public List<TemporaryReservationDetailsDto> tempReservDetailsDto;

	/*----------------------------------------------*/
	/* 画面入力パラメータ							*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/

	/**
	 * 会社のロゴ画像
	 * @return 会社ロゴURI
	 */
	public String getkaiinSyaLogoImageSrc() throws IOException{
		// "newwindow=true"はスコープを別管理にするために必須。別管理にしないと @SubapplicationScope 変数の内容が失われる
		// 相対パス指定でなければ本番リリース前に試験ができないので相対パスを使用する
		return "../../hmml/hmml009/hmml00900.html?dataPath=" + this.kaiinSyaLogoImagePath + "&newwindow=true";
	}

	/*----------------------------------------------*/
	/* プロパティ									*/
	/*----------------------------------------------*/

	/**
	 * 会社のロゴ画像表示可否
	 * @return true:表示可能
	 */
	public boolean isKaiinSyaLogoImageDisp(){
		return !GrStr.isBlank(this.kaiinSyaLogoImagePath);
	}

	/**
	 * 会社ロゴイメージパス取得
	 * @param companyDto 会社Dto
	 * @return URI文字列 画像ファイルが存在しない場合は null
	 */
	protected String getCompanyLogoImagePath(CompanyDto companyDto)throws IOException{
		//画像の存在チェック
		if(GrFile.isExistFile(
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
				File.separator +
				HmConst.COMPANY_FOLDER_NAME +
				File.separator +
				companyDto.getCompanyCd() +
				File.separator +
				HmConst.COMPANY_LOGO_FOLDER_NAME +
				File.separator +
				companyDto.getCoLogoImage())){
			//ダウンロードパスを設定
			return
				HmConst.COMPANY_FOLDER_NAME +
				"/" +
				companyDto.getCompanyCd() +
				"/" +
				HmConst.COMPANY_LOGO_FOLDER_NAME +
				"/" +
				companyDto.getCoLogoImage();
		} else {
			return null;
		}
	}

	/**
	 * メールアドレスのバリデータ生成
	 *
	 * @param target
	 * @param maximum
	 * @param pattern
	 * @param messageId
	 * @return
	 */
	protected Validator getRequiredEMailValidator(String target, int maximum, String pattern) {

    	ValidatorChain chain = new ValidatorChain();

    	TRequiredValidator tRequiredValidator = new TRequiredValidator();
    	tRequiredValidator.setTarget(target);
        chain.add(tRequiredValidator);

    	TLengthValidator tLengthValidator = new TLengthValidator();
    	tLengthValidator.setTarget(target);
    	tLengthValidator.setMaximum(maximum);
        chain.add(tLengthValidator);

    	EmailValidator emailValidator = new EmailValidator();
    	emailValidator.setTarget(target);
    	emailValidator.setPattern(pattern);
        chain.add(emailValidator);

        return chain;

	}

	/**
	 * 必須文字列項目のバリデータ生成
	 *
	 * @param target
	 * @param maximum
	 * @param pattern
	 * @param messageId
	 * @return
	 */
	protected Validator getRequiredStringValidator(String target, int maximum, String pattern, String messageId) {

    	ValidatorChain chain = new ValidatorChain();

    	TRequiredValidator tRequiredValidator = new TRequiredValidator();
    	tRequiredValidator.setTarget(target);
        chain.add(tRequiredValidator);

        if (0 < maximum) {
        	TLengthValidator tLengthValidator = new TLengthValidator();
        	tLengthValidator.setTarget(target);
        	tLengthValidator.setMaximum(maximum);
        	chain.add(tLengthValidator);
		}

        if (null != pattern) {
        	TRegularExpressionValidator tRegularExpressionValidator = new TRegularExpressionValidator();
        	tRegularExpressionValidator.setTarget(target);
        	tRegularExpressionValidator.setMessageId(messageId);
        	tRegularExpressionValidator.setPattern(pattern);
        	chain.add(tRegularExpressionValidator);
		}

        return chain;

	}

	/**
	 * 文字列項目のバリデータ生成
	 *
	 * @param target
	 * @param maximum
	 * @param pattern
	 * @param messageId
	 * @return
	 */
	protected Validator getStringValidator(String target, int maximum, String pattern, String messageId) {

    	ValidatorChain chain = new ValidatorChain();

    	if (0 < maximum) {
    		TLengthValidator tLengthValidator = new TLengthValidator();
    		tLengthValidator.setTarget(target);
    		tLengthValidator.setMaximum(maximum);
    		chain.add(tLengthValidator);
		}

        if (null != pattern) {
        	TRegularExpressionValidator tRegularExpressionValidator = new TRegularExpressionValidator();
        	tRegularExpressionValidator.setTarget(target);
        	if (messageId != null) {
        		tRegularExpressionValidator.setMessageId(messageId);
        	}
        	tRegularExpressionValidator.setPattern(pattern);
        	chain.add(tRegularExpressionValidator);
        }

        return chain;

	}

	/**
	 * メールアドレスのバリデータ生成
	 *
	 * @param target
	 * @param maximum
	 * @param pattern
	 * @param messageId
	 * @return
	 */
	protected Validator getNotRequiredEMailValidator(String target, int maximum, String pattern) {

		ValidatorChain chain = new ValidatorChain();

		TLengthValidator tLengthValidator = new TLengthValidator();
		tLengthValidator.setTarget(target);
		tLengthValidator.setMaximum(maximum);
		chain.add(tLengthValidator);

		EmailValidator emailValidator = new EmailValidator();
		emailValidator.setTarget(target);
		emailValidator.setPattern(pattern);
		chain.add(emailValidator);

		return chain;

	}

	/**
	 * 必須文字列項目のバリデータ生成
	 *
	 * @param target
	 * @param maximum
	 * @param pattern
	 * @param messageId
	 * @return
	 */
	protected Validator getNotRequiredStringValidator(String target, int maximum, String pattern, String messageId) {

		ValidatorChain chain = new ValidatorChain();

		if (0 < maximum) {
			TLengthValidator tLengthValidator = new TLengthValidator();
			tLengthValidator.setTarget(target);
			tLengthValidator.setMaximum(maximum);
			chain.add(tLengthValidator);
		}

		if (null != pattern) {
			TRegularExpressionValidator tRegularExpressionValidator = new TRegularExpressionValidator();
			tRegularExpressionValidator.setTarget(target);
			tRegularExpressionValidator.setMessageId(messageId);
			tRegularExpressionValidator.setPattern(pattern);
			chain.add(tRegularExpressionValidator);
		}

		return chain;

	}

}
