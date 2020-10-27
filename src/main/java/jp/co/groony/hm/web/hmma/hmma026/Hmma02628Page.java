/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma026;

import java.io.File;
import java.io.IOException;
import java.util.Hashtable;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Email;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * メルマガ作成
 * テンプレート登録画面
 *
 * @author ikemoto
 *
 */
public class Hmma02628Page extends Hmma026Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/


	/**
	 * RFMグループ
	 */
	@SubapplicationScope
	public Integer rfgCd;
	/**
	 * 配信日リンクフラグ
	 */
	@SubapplicationScope
	public boolean hmma02602Flg;
	/**
	 * 送信元リンクフラグ
	 */
	@SubapplicationScope
	public boolean hmma02603Flg;
	/**
	 * 本文リンクフラグ
	 */
	@SubapplicationScope
	public boolean hmma02604Flg;
	/**
	 * 確認リンクフラグ
	 */
	@SubapplicationScope
	public boolean hmma02608Flg;
	/**
	 * 本文作成方法
	 */
	@SubapplicationScope
	public String nlTextMethod;
	/**
	 * タイトル
	 */
	@SubapplicationScope
	public String nlTitle;
	/**
	 * 本文
	 */
	@SubapplicationScope
	public String nlText;
	/**
	 * 署名
	 */
	@SubapplicationScope
	public String nlSign;
	/**
	 * 配信日時-区分
	 */
	@SubapplicationScope
	public String nlSendKbn;
	/**
	 * 配信日時-日
	 */
	@SubapplicationScope
	public String nlSendDay;
	/**
	 * 配信日時-時
	 */
	@SubapplicationScope
	public String nlSendHour;
	/**
	 * 配信日時-分
	 */
	@SubapplicationScope
	public String nlSendMin;
	/**
	 * 送信元メールアドレス
	 */
	@SubapplicationScope
	public String nlFromMadd;
	/**
	 * 送信者名
	 */
	@SubapplicationScope
	public String nlFromName;
	/**
	 * 書式区分（ラジオボタン）
	 */
	@SubapplicationScope
	public String nlTextFormat;
	/**
	 * 一時本文内容（書式テキスト用）
	 */
	@SubapplicationScope
	public String nlTextText;
	/**
	 * 一時本文内容（書式HTML用）
	 */
	@SubapplicationScope
	public String nlTextHtml;
	/**
	 * 一時署名内容（書式テキスト用）
	 */
	@SubapplicationScope
	public String nlSignText;
	/**
	 * 一時署名内容（書式HTML用）
	 */
	@SubapplicationScope
	public String nlSignHtml;
	/**
	 * HTML使用画像の一時フォルダ
	 */
	@SubapplicationScope
	public String nlTempDir;
	/**
	 * メール画像名リスト
	 */
	@SubapplicationScope
	public List<String> attachFileHtmlImgNameItems;
	/**
	 * メール画像アップロード有無
	 */
	@SubapplicationScope
	public boolean attachFileHtmlImgFlg;
	/**
	 * メール画像アップロード有無（ロード後ページ内移動用フラグ）
	 */
	@SubapplicationScope
	public boolean attachFileHtmlImgFlgOffsetTop;
	/**
	 * メール画像アップロードURL
	 */
	@SubapplicationScope
	public String attachFileHtmlImgUrl;
	/**
	 * 添付ファイル名リスト
	 */
	@SubapplicationScope
	public List<String> attachFileNameItems;
	/**
	 * 添付ファイル名ハッシュテーブル
	 */
	@SubapplicationScope
	public Hashtable<String, Integer> attachFileNameHt;
	/**
	 * 添付ファイルリスト連番
	 */
	@SubapplicationScope
	public int attachIdx;

	/**
	 * 添付ファイル名
	 */
	@PageScope
	public String attachFileName;
	/**
	 * 添付ファイル名リストインデックス
	 */
	public int attachFileNameIndex;
	/**
	 * 選択された添付ファイルのリスト内インデックス
	 */
	public int selAttachIdx;

	/**
	 * テスト送信先メールアドレス
	 */
	@PageScope
	@Required(target="doSendTest")
	@Email(target="doSendTest", pattern=HmConst.EMAIL_VALIDATOR_PATTERN)
	public String sendTestMadd;

	/**
	 * テンプレート名
	 */
	@PageScope
	@Required(target="doTemplateReg")
	@Length(maximum=100, target="doTemplateReg")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doTemplateReg")
	public String nltName;
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 更新日-区分（画面表示用）
	 */
	@PageScope
	public String nlSendKbnDsp;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * HTML使用画像の一時フォルダ
	 */
	@PageScope
	public Integer insNlNo;


	/**
	 * ステップの確認画面用のフラグを持っていないため設定
	 */
	@SubapplicationScope
	public boolean blnStep4Flg;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/


	/**
	 * 入力チェック用 タイトル
	 */
	@Required(target="doSendTest,doInsert")
	@Length(maximum=200, target="doSendTest,doInsert")
	@SubapplicationScope
	public String title;
	/**
	 * 入力チェック用 本文
	 */
	@Required(target="doSendTest,doInsert")
	@Length(maximum=15000, target="doSendTest,doInsert")
	@SubapplicationScope
	public String text;
	/**
	 * 入力チェック用 署名
	 */
	@Length(maximum=3000, target="doSendTest,doInsert")
	@SubapplicationScope
	public String sign;
	/**
	 * 入力チェック用 配信日時-区分
	 */
	@Required(target="doInsert")
	@SubapplicationScope
	public String sendkbn;
	/**
	 * 入力チェック用 配信日時-日
	 */
	@Required(target="doInsert")
	@SubapplicationScope
	public String sendday;
	/**
	 * 入力チェック用 配信日時-時
	 */
	@Required(target="doInsert")
	@SubapplicationScope
	public String dendhour;
	/**
	 * 入力チェック用 配信日時-分
	 */
	@Required(target="doInsert")
	@SubapplicationScope
	public String sendmin;
	/**
	 * 入力チェック用 送信元メールアドレス
	 */
	@Required(target="doSendTest,doInsert")
	@Email(target="doSendTest,doInsert", pattern=HmConst.EMAIL_VALIDATOR_PATTERN)
	@Length(maximum=100, target="doSendTest,doInsert")
	@SubapplicationScope
	public String frommadd;
	/**
	 * 入力チェック用 送信者名
	 */
	@Required(target="doSendTest,doInsert")
	@Length(maximum=100, target="doSendTest,doInsert")
	@SubapplicationScope
	public String fromname;
	/**
	 * 入力チェック用 書式区分（ラジオボタン）
	 */
	@Required(target="doSendTest,doInsert")
	@SubapplicationScope
	public String textformat;

	/**
	 * 添付ファイル処理フラグ
	 * ※trueの場合initialize実行時に添付ファイルをダウンロードする
	 */
	public boolean attachProcFlg;
	/**
	 * HTMLで使用している画像ファイルの物理パス
	 */
	@PageScope
	public List<String> htmlImgFileList;
	/**
	 * メール本文のPREタグ表示有無フラグ
	 * 書式がテキストならば改行を表示するためPREタグを表示する
	 */
	@PageScope
	public boolean preFlg;
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma02628Logic hmma02628Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma026_hmma02628";

	/**
	 * 引継項目
	 */
	public static final String TAKE_OVER_PROPERTIES =
		"rfgCd,hmma02602Flg,hmma02603Flg,hmma02604Flg,hmma02608Flg," +
		"nlTextMethod,nlTitle,nlText,nlSign,nlSendKbn,nlSendDay,nlSendHour,nlSendMin,nlFromMadd,nlFromName,nlTextFormat," +
		"nlTextText,nlTextHtml,nlSignText,nlSignHtml,nlTempDir," +
		"attachFileHtmlImgNameItems,attachFileHtmlImgFlg,attachFileHtmlImgFlgOffsetTop,attachFileHtmlImgUrl," +
		"attachFileNameItems,attachFileNameHt,attachIdx," +
		"schTenpoGroup,selectTenpoGroupName,blnStep4Flg";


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
	 * メルマガテンプレート登録トランザクション
	 * @return
	 * @throws IOException
	 * @throws SRuntimeException
	 */

	public Class doTemplateReg()
	throws SRuntimeException, IOException {

		//登録
		this.hmma02628Logic.doInsert(this);
		this.insNlNo = this.hmma02628Logic.getInsMgtNo();

		//テンプレート保存のため本文の保持
		String smgTextBuf = this.nlText;
		String smgFooterBuf = this.nlSign;

		if (GrStr.isBlank(this.nlSign)) { this.nlSign = ""; }
		if (GrStr.isBlank(this.nlText)) { this.nlText = ""; }
		//本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
		this.nlText = this.nlText.replace(HmConst.RITCH_TEXT_SLUSH, "/");
		this.nlText = this.nlText.replace("\\", "/");
		this.nlSign = this.nlSign.replace(HmConst.RITCH_TEXT_SLUSH, "/");
		this.nlSign = this.nlSign.replace("\\", "/");

		//tempフォルダ名がnullならば画像なし、またはテンプレートからの本文生成
		if (!GrStr.isBlank(this.nlTempDir)) {
			//本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
			String srcStr = HmConst.SMG_FOLDER_NAME + "/" + HmConst.TEMP_FOLDER_NAME + "/" + this.nlTempDir + "/";
			String destStr = HmConst.MGT_FOLDER_NAME + "/" + insNlNo + "/";
			this.nlText = this.nlText.replace(srcStr, destStr);
			this.nlSign = this.nlSign.replace(srcStr, destStr);
		}

		//テンプレートからの作成ならば画像を配信メールフォルダにコピーして
		//URLを書き換える
		String mgtRegex = ".*company/[0-9]+/mgt/[0-9]+/mghtmlimg.*";
		if (this.nlText.matches(mgtRegex) || this.nlSign.matches(mgtRegex)) {
			//本文のsrcで使用しているURLをテンプレートフォルダから正規フォルダへ書き換える
			String srcStr = HmConst.MGT_FOLDER_NAME + "/[0-9]+/" + HmConst.MG_HTML_IMG_FOLDER_NAME;
			String destStr = HmConst.MGT_FOLDER_NAME + "/" + this.insNlNo + "/" + HmConst.MG_HTML_IMG_FOLDER_NAME;
			this.nlText = this.nlText.replaceAll(srcStr, destStr);
			this.nlSign = this.nlSign.replaceAll(srcStr, destStr);
		}

		//更新
		this.hmma02628Logic.updMgTemplate(this);

		//一時フォルダからメルマガNoフォルダへHTML画像を移動
		this.hmma02628Logic.moveMgttmp(this);

		//イメージフォルダのパス
		String imagePath =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			this.getHansokuUserDto().getCompanyCd() + File.separator + HmConst.MGT_FOLDER_NAME + File.separator + this.insNlNo + File.separator +
			HmConst.MG_HTML_IMG_FOLDER_NAME + File.separator;

		//HTMLで未使用のファイルを削除
		this.hmCommonLogic.deleteNoUseHtmlImgFile(this.nlText + this.nlSign, imagePath);

		//ファイルアップロード
		if(null != this.attachFileNameItems && this.attachFileNameItems.size() > 0){
			this.hmma02628Logic.copySmgTmpImage2Smg(this.hmma02628Logic.getInsMgtNo(), this.hansokuUserDto);
		}

		//本文を元に戻す
		this.nlText = smgTextBuf;
		this.nlSign = smgFooterBuf;
		//本文確認画面に遷移
		return Hmma02608Page.class;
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

		//リンクフラグ設定
		this.hmma02602Flg = true;
		this.hmma02603Flg = (this.nlSendKbn != null && this.nlSendDay != null && this.nlSendHour != null && this.nlSendMin != null);
		this.hmma02604Flg = (this.hmma02603Flg && this.nlFromMadd != null && this.nlFromName != null);
//		this.hmma02608Flg = (this.hmma02604Flg && this.nlTextMethod != null && this.nlTextFormat != null && this.nlTitle != null && this.nlText != null);

		this.blnStep4Flg = true;
		this.hmma02608Flg = this.blnStep4Flg;

		return null;
	}

	/**
	 * 1.配信日の入力
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES)
	public Class doHmma02602(){

		//配信日入力画面に遷移
		return Hmma02602Page.class;
	}

	/**
	 * 2.送信元情報の入力
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES)
	public Class doHmma02603(){

		//送信元入力画面に遷移
		return Hmma02603Page.class;
	}

	/**
	 * 3.本文の作成
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES)
	public Class doHmma02604(){

		//タイトル入力画面に遷移
		return Hmma02604Page.class;
	}

	/**
	 * 4.登録内容の確認
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES)
	public Class doHmma02608(){

		//確認画面に遷移
		return Hmma02608Page.class;
	}

	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class doHmma02600() {

		//自動マーケティングTOP画面に遷移
		return Hmma02600Page.class;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * step3と4の矢印画像
	 * @return　
	 */
	public String getstep3to4ImgSrc() {

		if (this.hmma02604Flg && this.hmma02608Flg) {
			return "../../../img/hmma/step/step_end_on.gif";
		} else {
			return "../../../img/hmma/step/step_on_off_.gif";
		}
	}
	/**
	 * step4のパン屑クラス
	 * @return　
	 */
	public String getstep4PanClass() {

		if (this.hmma02608Flg) {
			return "stepOn";
		} else {
			return "stepOff";
		}
	}
}
