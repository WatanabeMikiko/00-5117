/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.web.hmma.hmma025.Hmma02500Page;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Email;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * アフターフォロー分析
 * 送信内容の確認
 *
 * @author kakuta
 *
 */
public class Hmma02238Page extends Hmma022Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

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
	public transient Hmma02238Logic hmma02238Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma022_hmma02238";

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
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		// 添付ファイルダウンロード
		if( true == this.attachProcFlg ) {
			this.attachProc();
			this.attachProcFlg = false;
			return null;
		}

		//PREタグの表示有無
		if (HmConst.AFM_FORMAT_TEXT.equals(this.afmTextFormat)) {
			this.preFlg = true;
		}

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		this.setAuthority();

		return null;
	}

	/**
	 * 登録
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="analyzeSta,analyzeEnd")
	public Class doInsert() throws IOException{

		//登録
		this.hmma02238Logic.doInsert(this);
		Integer insAfmNo = this.hmma02238Logic.getInsAfmNo();

		if (GrStr.isBlank(this.afmSign)) this.afmSign = "";
		if (GrStr.isBlank(this.afmText)) this.afmText = "";

		//本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
		this.afmText = this.afmText.replace(HmConst.RITCH_TEXT_SLUSH, "/");
		this.afmText = this.afmText.replace("\\", "/");
		this.afmSign = this.afmSign.replace(HmConst.RITCH_TEXT_SLUSH, "/");
		this.afmSign = this.afmSign.replace("\\", "/");

		//本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
		String srcStr = "/" + HmConst.TEMP_FOLDER_NAME + "/" + this.afmTempDir + "/";
		String destStr = "/" + insAfmNo + "/";
		this.afmText = this.afmText.replace(srcStr, destStr);
		this.afmSign = this.afmSign.replace(srcStr, destStr);

		//更新
		this.hmma02238Logic.updateAfterFollowMail(insAfmNo, this.afmText, this.afmSign);

		//一時フォルダからアフターフォローメール番号フォルダへHTML画像を移動
		this.hmma02238Logic.moveAfmtmp(this.afmTempDir, this.getHansokuUserDto(), insAfmNo);

		//イメージフォルダのパス
		String imagePath =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			this.getHansokuUserDto().getCompanyCd() + File.separator +
			HmConst.AFM_FOLDER_NAME + File.separator +
			insAfmNo + File.separator +
			HmConst.AFM_HTML_IMG_FOLDER_NAME + File.separator;

		//HTMLで未使用のファイルを削除
		this.hmCommonLogic.deleteNoUseHtmlImgFile(this.afmText + this.afmSign, imagePath);

		//添付画像があれば、添付ファイルテンポラリフォルダから添付ファイルフォルダにコピーする
		if (this.attachFileNameItems != null && this.attachFileNameItems.size() > 0) {
			this.hmma02238Logic.copyAfmTmpImage2Afm(insAfmNo, this.getHansokuUserDto());
			this.hmma02238Logic.delAfmTmpDir(this.hansokuUserDto);
		}

		//配信タスクの登録
		this.hmma02238Logic.registSendAfterFollowMail(insAfmNo, this.getHansokuUserDto());

		//送信元履歴保存
		this.hmma02238Logic.insertAfterFollowMailSender(this.afmFromMadd, this.afmFromName, this.getHansokuUserDto());

		//アフターフォロー分析画面に遷移
		return Hmma02230Page.class;
	}

	/**
	 * 添付ファイル一覧ダイナミックプロパティ
	 */
	public String getOpenAttachHref() throws IOException {

		return "hmma02238.html?attachProcFlg=true" + "&selAttachIdx=" + this.attachFileNameIndex;
	}

	/**
	 * 添付ファイルダウンロード処理
	 * @throws IOException
	 */
	protected void attachProc() throws IOException {

		if( null == this.attachFileNameItems ||
				0 >= this.attachFileNameItems.size() ) {
			return;
		}

		String fileName = this.attachFileNameItems.get( this.selAttachIdx );
		Integer idx = this.attachFileNameHt.get( fileName );

		String attachFilePath =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			this.hansokuUserDto.getCompanyCd() + File.separator +
			HmConst.AFM_FOLDER_NAME + File.separator +
			HmConst.AFM_IMGTEMP_FOLDER_NAME + "_" + this.hansokuUserDto.getHaUserId() + File.separator +
			idx;

		this.dlAttachFile( fileName, attachFilePath );
	}

	/**
	 * テストメール送信
	 * @throws IOException
	 */
	public Class doSendTest() throws IOException{

		//HTML内のファイルパスを取得
		this.htmlImgFileList = hmCommonLogic.getFilePathFromHtmlImg(this.afmText + this.afmSign);

		//送信
		this.hmma02238Logic.sendTestNewsLetter(
				null, this.sendTestMadd, this.afmFromMadd, this.afmFromName,
				this.afmTitle, this.afmTextFormat, this.afmText, this.afmSign,
				this.htmlImgFileList, this.attachFileNameItems, this.getHansokuUserDto());

		//正常送信完了メッセージ
		FacesMessageUtil.addInfoMessage("Iapp1227");

		return null;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

		this.hmma02238Flg = true;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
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
	 * 添付ファイル一覧のオンクリックイベント
	 * @return
	 */
	public String getattachProcLinksOnclick() {
		return 	"linkSubmit('includeChildBody:hmma02238Form:attachFileNameItems:" + this.attachFileNameIndex + ":doAttachProc');";
	}
}
