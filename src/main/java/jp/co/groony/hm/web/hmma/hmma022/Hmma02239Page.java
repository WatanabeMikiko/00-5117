/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.web.hmma.hmma025.Hmma02500Page;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * アフターフォロー分析
 * テンプレート登録画面
 *
 * @author kakuta
 *
 */
public class Hmma02239Page extends Hmma022Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * テンプレート名
	 */
	@PageScope
	@Required(target="doTemplateReg")
	@Length(maximum=100, target="doTemplateReg")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doTemplateReg")
	public String afmtName;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 分析開始日
	 */
	@TimestampConverter(pattern="yyyy/MM/dd")
	@SubapplicationScope
	public Timestamp analyzeSta;

	/**
	 * 分析終了日
	 */
	@TimestampConverter(pattern="yyyy/MM/dd")
	@SubapplicationScope
	public Timestamp analyzeEnd;

	/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma022_hmma02239";

	/**
	 * 画面ロジック
	 */
	public transient Hmma02239Logic hmma02239Logic;
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}


		return null;
	}

	/**
	 * テンプレート登録
	 * @return
	 * @throws IOException
	 * @throws SRuntimeException
	 */
	public Class doTemplateReg()
	throws SRuntimeException, IOException {

		//登録
		this.hmma02239Logic.doInsert(this);
		Integer insAfmtNo = this.hmma02239Logic.getInsAfmtNo();

		//テンプレート保存のため本文の保持
		String afmTextBuf = this.afmText;

		if (GrStr.isBlank(this.afmText)) this.afmText = "";
		if (GrStr.isBlank(this.afmSign)) this.afmSign = "";

		//本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
		this.afmText = this.afmText.replace(HmConst.RITCH_TEXT_SLUSH, "/");
		this.afmText = this.afmText.replace("\\", "/");

		//tempフォルダ名がnullならば画像なし、またはテンプレートからの本文生成
		if (!GrStr.isBlank(this.afmTempDir)) {
			//本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
			String srcStr =  HmConst.AFM_FOLDER_NAME + "/" + HmConst.TEMP_FOLDER_NAME + "/" + this.afmTempDir + "/";
			String destStr = HmConst.AFMT_FOLDER_NAME + "/" + insAfmtNo + "/";
			this.afmText = this.afmText.replace(srcStr, destStr);
		}

		//テンプレートからの作成ならば画像を配信メールフォルダにコピーして
		//URLを書き換える
		String mgtRegex = ".*company/[0-9]+/afmt/[0-9]+/mghtmlimg.*";
		if (this.afmText.matches(mgtRegex) || this.afmSign.matches(mgtRegex)) {
    		//本文のsrcで使用しているURLをテンプレートフォルダから正規フォルダへ書き換える
    		String srcStr = HmConst.AFMT_FOLDER_NAME + "/[0-9]+/" + HmConst.AFM_HTML_IMG_FOLDER_NAME;
    		String destStr = HmConst.AFMT_FOLDER_NAME + "/" + insAfmtNo + "/" + HmConst.AFM_HTML_IMG_FOLDER_NAME;
    		this.afmText = this.afmText.replaceAll(srcStr, destStr);
		}

		//更新
		this.hmma02239Logic.updAfterFollowMailTemplate(insAfmtNo, this.afmText);

		//一時フォルダからアフターフォローメールテンプレート番号フォルダへHTML画像を移動
		this.hmma02239Logic.moveAfmttmp(insAfmtNo, this.afmTempDir, this.getHansokuUserDto());

		//イメージフォルダのパス
		String imagePath =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			this.getHansokuUserDto().getCompanyCd() + File.separator + 
			HmConst.AFMT_FOLDER_NAME + File.separator + insAfmtNo + File.separator +
			HmConst.AFM_HTML_IMG_FOLDER_NAME + File.separator;

		//HTMLで未使用のファイルを削除
		this.hmCommonLogic.deleteNoUseHtmlImgFile(this.afmText, imagePath);

		//ファイルアップロード
		if(null != this.attachFileNameItems && this.attachFileNameItems.size() > 0){
			this.hmma02239Logic.copyAfmTmpImage2Afmt(this.hmma02239Logic.getInsAfmtNo(), this.hansokuUserDto);
		}

		//本文を元に戻す
		this.afmText = afmTextBuf;

		//本文確認画面に遷移
		return Hmma02238Page.class;
	}

	/**
	 * @return
	 * @throws IOException
	 */
	public Class prerender() throws IOException {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		this.setAuthority();

		return null;
	}

	/**
	 * [RFM分析]ページ遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties = "analyzeStaRedirect,analyzeEndRedirect")
	public Class doHmma02500() {

		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);

		//分析開始・終了年月日を引き継ぐためリダイレクトスコープに入れてから遷移する
		this.analyzeStaRedirect = this.analyzeSta;
		this.analyzeEndRedirect = this.analyzeEnd;

		return Hmma02500Page.class;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

}
