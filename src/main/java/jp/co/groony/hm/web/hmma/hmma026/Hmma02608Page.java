/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma026;



import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Hashtable;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Email;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * ニュースレター追加画面（確認）
 * @author shirokawa
 *
 */
public class Hmma02608Page extends Hmma026Page {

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
	 * 検索条件店舗グループコード　［詳細（会計）以外］
	 */
	@SubapplicationScope
	public String schTenpoGroup;	
	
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
	public transient Hmma02608Logic hmma02608Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma026_hmma02608";
	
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
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		
		//PREタグの表示有無
		if (HmConst.SMG_SEND_FORMAT_TEXT.equals(this.nlTextFormat)) {
			this.preFlg = true;
		}
		
		this.title = this.nlTitle;
		this.text = this.nlText;
		this.sign = this.nlSign;
		this.sendkbn = 	this.nlSendKbn;
		this.sendday = 	this.nlSendDay;
		this.dendhour = this.nlSendHour;
		this.sendmin = 	this.nlSendMin;
		this.frommadd = this.nlFromMadd;
		this.fromname = this.nlFromName;
		this.textformat = this.nlTextFormat;
		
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
	 * @return
	 */
	public Class prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		this.setAuthority();
		
		this.nlSendKbnDsp = this.hmCommonLogic.getItemName(HmConst.HCD_NEWS_LETTER_SEND_KBN, this.nlSendKbn);
		
		return null;
	}
	
	/**
	 * 登録
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="rfgCd,schTenpoGroup")
	public Class doInsert() throws IOException{
		
		//登録
		this.hmma02608Logic.doInsert(this);
		this.insNlNo = this.hmma02608Logic.getInsNlNo();
		
		if (GrStr.isBlank(this.nlSign)) { this.nlSign = ""; }
		if (GrStr.isBlank(this.nlText)) { this.nlText = ""; }
		//本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
		this.nlText = this.nlText.replace(HmConst.RITCH_TEXT_SLUSH, "/");
		this.nlText = this.nlText.replace("\\", "/");
		this.nlSign = this.nlSign.replace(HmConst.RITCH_TEXT_SLUSH, "/");
		this.nlSign = this.nlSign.replace("\\", "/");
		
		//本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
		String srcStr = "/" + HmConst.TEMP_FOLDER_NAME + "/" + this.nlTempDir + "/";
		String destStr = "/" + insNlNo + "/";
		this.nlText = this.nlText.replace(srcStr, destStr);
		this.nlSign = this.nlSign.replace(srcStr, destStr);
		
		//更新
		this.hmma02608Logic.updNlTemplate(this);
		
		//一時フォルダからメルマガNoフォルダへHTML画像を移動
		this.hmma02608Logic.moveNltmp(this.getHansokuUserDto().getCompanyCd(), this.nlTempDir, this.insNlNo);
		
		//イメージフォルダのパス
		String imagePath = 
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			this.getHansokuUserDto().getCompanyCd() + File.separator + 
			HmConst.NL_FOLDER_NAME + File.separator +
			this.insNlNo + File.separator + 
			HmConst.NL_HTML_IMG_FOLDER_NAME + File.separator;
		
		//HTMLで未使用のファイルを削除
		this.hmCommonLogic.deleteNoUseHtmlImgFile(this.nlText + this.nlSign, imagePath);
		
		//送信元履歴保存
		this.hmma02608Logic.insertNlMailSender(this.nlFromMadd, this.nlFromName, this.getHansokuUserDto());
		
		//ニュースレターメニュー画面に遷移
		return Hmma02601Page.class;
		
	}
	
	/**
	 * 添付ファイルダウンロード処理
	 * @throws IOException
	 */
	public Class doAttachProc() throws IOException {
		
		this.selAttachIdx = this.attachFileNameIndex;
		
		if( null == this.attachFileNameItems ||
				0 >= this.attachFileNameItems.size() ) {
			throw new SRuntimeException( "Iapp1261" );
		}
		
		String fileName = this.attachFileNameItems.get( this.selAttachIdx );
		
		if( null == this.attachFileNameHt || 0 == this.attachFileNameHt.size() ) {
			throw new SRuntimeException( "Iapp1261" );
		}
		
		Integer idx = this.attachFileNameHt.get( fileName );
		
		String attachFilePath = 
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			this.hansokuUserDto.getCompanyCd() + File.separator +
			HmConst.NL_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + 
			this.nlTempDir + File.separator +
			HmConst.NL_IMG_FOLDER_NAME + File.separator +
			idx + File.separator;
		
		try {
			File fileToDownload = new File( attachFilePath + File.separator + fileName );
			new FileInputStream( fileToDownload );
		} catch( FileNotFoundException e ) {
			throw new SRuntimeException( "Iapp1261" );
		}
		
		this.dlFile( fileName, attachFilePath );
		
		return Hmma02608Page.class;
	}

	/**
	 * ニュースレターテンプレート一覧遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES)
	public Class doHmma02601() {

		return Hmma02601Page.class;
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
	 * 戻る
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES)
	public Class doHmma02607(){
		//確認画面に遷移
		return Hmma02607Page.class;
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
	 * テンプレート登録
	 * @return
	 */
	public Class doHmma02628() {
		return Hmma02628Page.class;
	}
	
	/**
	 * テストメール送信
	 * @throws IOException 
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES)
	public Class doSendTest() throws IOException{
		
		//HTML内のファイルパスを取得
		this.htmlImgFileList = hmCommonLogic.getFilePathFromHtmlImg(this.nlText + this.nlSign); 
		
		//送信
		this.hmma02608Logic.sendTestNewsLetter(this);
		
		//正常送信完了メッセージ
		FacesMessageUtil.addInfoMessage("Iapp1266");
		
		return null;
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
	
	/**
	 * 添付ファイル一覧のオンクリックイベント
	 * @return
	 */
	public String getattachProcLinksOnclick() {
		return 	"linkSubmit('includeChildBody:hmma02608Form:attachFileNameItems:" + this.attachFileNameIndex + ":doAttachProc');";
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
