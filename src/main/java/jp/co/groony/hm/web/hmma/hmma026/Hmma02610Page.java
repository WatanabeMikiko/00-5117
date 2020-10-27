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
import jp.co.groony.hm.dto.NewsLetterDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Email;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * ニュースレター追加画面（確認）
 * @author shirokawa
 *
 */
public class Hmma02610Page extends Hmma026Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	
	/**
	 * RFMグループ
	 */
	@SubapplicationScope
	public Integer rfgCd;
	/**
	 * ニュースレター番号
	 */
	@SubapplicationScope
	public Integer nlNo;
	/**
	 * 有効
	 */
	@SubapplicationScope
	public boolean nlActive;
	/**
	 * 有効（ラジオボタン）
	 */
	@SubapplicationScope
	public String nlActiveRadio;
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
	 * ニュースレターリスト（値保存用）
	 */
	@SubapplicationScope
	public List<NewsLetterDto> nlDtoList;
	
	/**
	 * HTMLで使用している画像ファイルの物理パス
	 */
	@PageScope
	public List<String> htmlImgFileList;
	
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
	
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	
	/**
	 * 添付ファイル処理フラグ
	 * ※trueの場合initialize実行時に添付ファイルをダウンロードする
	 */
	public boolean attachProcFlg;
	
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
	public transient Hmma02610Logic hmma02610Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma026_hmma02610";
	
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
	@TakeOver(type=TakeOverType.INCLUDE, properties="rfgCd,schTenpoGroup,selectTenpoGroupName")
	public Class doUpdate() throws IOException{
		
		//nlDtoを取得する
		NewsLetterDto nlDto = this.nlDtoList.get(0);
		
		//配信日が変更されている場合、基準日を更新する
		if(!nlDto.getNlSendKbn().equals(this.nlSendKbn) || !nlDto.getNlSendDay().equals(this.nlSendDay) || !nlDto.getNlSendHour().equals(this.nlSendHour) || !nlDto.getNlSendMin().equals(this.nlSendMin)){
			nlDto.setNlSendKbn(this.nlSendKbn);
			nlDto.setNlSendDay(this.nlSendDay);
			nlDto.setNlSendHour(this.nlSendHour);
			nlDto.setNlSendMin(this.nlSendMin);
			nlDto.setNlSendBasicDate(GrDate.getSysTimestamp());
		}
		
		//タイトルの設定
		nlDto.setNlTitle(this.nlTitle);
		
		if (GrStr.isBlank(this.nlSign)) { this.nlSign = ""; }
		if (GrStr.isBlank(this.nlText)) { this.nlText = ""; }
		//本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
		this.nlText = this.nlText.replace(HmConst.RITCH_TEXT_SLUSH, "/");
		this.nlText = this.nlText.replace("\\", "/");
		this.nlSign = this.nlSign.replace(HmConst.RITCH_TEXT_SLUSH, "/");
		this.nlSign = this.nlSign.replace("\\", "/");
		
		//本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
		String srcStr = "/" + HmConst.TEMP_FOLDER_NAME + "/" + this.nlTempDir + "/";
		String destStr = "/" + nlDto.getNlNo() + "/";
		this.nlText = this.nlText.replace(srcStr, destStr);
		this.nlSign = this.nlSign.replace(srcStr, destStr);
		
		//本文と署名の設定
		nlDto.setNlText(this.nlText);
		nlDto.setNlSign(this.nlSign);

		//送信元メールアドレス設定
		nlDto.setNlFromMadd(this.nlFromMadd);
		
		//送信者名設定
		nlDto.setNlFromName(this.nlFromName);
		
		//書式区分設定
		nlDto.setNlTextFormat(this.nlTextFormat);
		
		//有効設定
		if(this.nlActiveRadio.equals("有効")){
			nlDto.setNlActive(true);
		}else{
			nlDto.setNlActive(false);
		}
		
		//添付ファイル設定
		if(null != this.attachFileNameItems && this.attachFileNameItems.size() > 0){
			nlDto.setNlImage("true");
		}
		
		//更新ユーザ設定
		nlDto.setUpdUser(this.getHansokuUserDto().getHaUserId());
		
		//更新
		this.hmma02610Logic.updateNewsLetter(nlDto);
		
		//一時フォルダからニュースレターNoフォルダへHTML画像を移動
		this.hmma02610Logic.moveNltmp(this.getHansokuUserDto().getCompanyCd(), this.nlTempDir, nlDto.getNlNo());
		
		//イメージフォルダのパス
		String imagePath = 
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			this.getHansokuUserDto().getCompanyCd() + File.separator + 
			HmConst.NL_FOLDER_NAME + File.separator +
			nlDto.getNlNo() + File.separator + 
			HmConst.NL_HTML_IMG_FOLDER_NAME + File.separator;
		
		//HTMLで未使用のファイルを削除
		this.hmCommonLogic.deleteNoUseHtmlImgFile(this.nlText + this.nlSign, imagePath);
		
		//送信元履歴保存
		this.hmma02610Logic.insertNlMailSender(this.nlFromMadd, this.nlFromName, this.getHansokuUserDto());
		
		//ニュースレターメニュー画面に遷移
		return Hmma02601Page.class;
	}
	
	/**
	 * テストメール送信
	 * @throws IOException 
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="nlDtoList,rfgCd,nlNo,nlActive,nlActiveRadio,nlTitle,nlText,nlSign,nlSendKbn,nlSendDay,nlSendHour,nlSendMin,nlFromMadd,nlFromName,nlTextFormat,nlTextText,nlTextHtml,nlSignText,nlSignHtml,nlTempDir,attachFileHtmlImgNameItems,attachFileHtmlImgFlg,attachFileHtmlImgFlgOffsetTop,attachFileHtmlImgUrl,attachFileNameItems,attachFileNameHt,attachIdx,schTenpoGroup,selectTenpoGroupName")
	public Class doSendTest() throws IOException{
		
		//HTML内のファイルパスを取得
		this.htmlImgFileList = hmCommonLogic.getFilePathFromHtmlImg(this.nlText + this.nlSign); 
		
		//送信
		this.hmma02610Logic.sendTestNewsLetter(this);
		
		//正常送信完了メッセージ
		FacesMessageUtil.addInfoMessage("Iapp1266");
		
		return null;
	}
	
	/**
	 * 戻る
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="nlDtoList,rfgCd,nlNo,nlActive,nlActiveRadio,nlTitle,nlText,nlSign,nlSendKbn,nlSendDay,nlSendHour,nlSendMin,nlFromMadd,nlFromName,nlTextFormat,nlTextText,nlTextHtml,nlSignText,nlSignHtml,nlTempDir,attachFileHtmlImgNameItems,attachFileHtmlImgFlg,attachFileHtmlImgFlgOffsetTop,attachFileHtmlImgUrl,attachFileNameItems,attachFileNameHt,attachIdx,schTenpoGroup,selectTenpoGroupName")
	public Class doHmma02609(){
		//編集画面に遷移
		return Hmma02609Page.class;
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
		return 	"linkSubmit('includeChildBody:hmma02610Form:attachFileNameItems:" + this.attachFileNameIndex + ":doAttachProc');";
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
		
		return Hmma02610Page.class;
	}
	
}
