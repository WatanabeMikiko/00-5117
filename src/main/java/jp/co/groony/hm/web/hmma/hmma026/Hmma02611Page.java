/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma026;



import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.NewsLetterDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Email;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * ニュースレター詳細画面
 * @author shirokawa
 *
 */
public class Hmma02611Page extends Hmma026Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * RFMグループ
	 */
	@SubapplicationScope
	public Integer rfgCd;
	/**
	 * ニュースレターリスト（値保存用）
	 */
	@SubapplicationScope
	public List<NewsLetterDto> nlDtoList;

	/**
	 * 有効
	 */
	@PageScope
	public boolean nlActive;
	/**
	 * ニュースレター番号
	 */
	@PageScope
	public Integer nlNo;
	/**
	 * タイトル
	 */
	@PageScope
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
	@PageScope
	public String nlSendKbn;
	/**
	 * 配信日時-日
	 */
	@PageScope
	public String nlSendDay;
	/**
	 * 配信日時-時
	 */
	@PageScope
	public String nlSendHour;
	/**
	 * 配信日時-分
	 */
	@PageScope
	public String nlSendMin;
	/**
	 * 送信元メールアドレス
	 */
	@PageScope
	public String nlFromMadd;
	/**
	 * 送信者名
	 */
	@PageScope
	public String nlFromName;
	/**
	 * 書式区分（ラジオボタン）
	 */
	@PageScope
	public String nlTextFormat;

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
	 * HTMLで使用している画像ファイルの物理パス
	 */
	@PageScope
	public List<String> htmlImgFileList;

	/**
	 * テスト送信先メールアドレス
	 */
	@PageScope
	@Required(target="doSendTest")
	@Email(target="doSendTest", pattern=HmConst.EMAIL_VALIDATOR_PATTERN)
	public String sendTestMadd;

	/**
	 * HTML使用画像の一時フォルダ
	 */
	@SubapplicationScope
	public String nlTempDir;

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
	public transient Hmma02611Logic hmma02611Logic;


	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma026_hmma02611";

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

		this.setInitPageInfo();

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
	 * 画面情報の初期設定
	 */
	private void setInitPageInfo() throws IOException {

		//Dtoから画面へ設定
		this.nlNo = this.nlDtoList.get(0).getNlNo();
		this.nlSendDay = this.nlDtoList.get(0).getNlSendDay();
		this.nlSendKbn = this.nlDtoList.get(0).getNlSendKbn();
		this.nlSendHour = this.nlDtoList.get(0).getNlSendHour();
		this.nlSendMin = this.nlDtoList.get(0).getNlSendMin();
		this.nlTitle = this.nlDtoList.get(0).getNlTitle();
		this.nlText = this.nlDtoList.get(0).getNlText();
		this.nlSign = this.nlDtoList.get(0).getNlSign();
		this.nlFromMadd = this.nlDtoList.get(0).getNlFromMadd();
		this.nlFromName = this.nlDtoList.get(0).getNlFromName();
		this.nlTextFormat = this.nlDtoList.get(0).getNlTextFormat();
		this.nlActive = this.nlDtoList.get(0).isNlActive();

		//一時フォルダがなければ生成
		if (GrStr.isBlank(this.nlTempDir)) {
			this.nlTempDir = GrDate.getSysDateTimeStr("yyyyMMdd") + GrStr.getRandomStr();
		}
		//正規フォルダから、一時フォルダに画像コピー
		this.hmma02611Logic.copyNlImage2Nltmp(this.getHansokuUserDto().getCompanyCd(),this.nlTempDir,this.nlNo);

		//本文のsrcで使用しているURLを正規フォルダから一時フォルダへ書き換える
		String srcStr =
			HmConst.NL_FOLDER_NAME + "/" +
			this.nlDtoList.get(0).getNlNo() + "/";
		String destStr =
			HmConst.NL_FOLDER_NAME + "/" +
			HmConst.TEMP_FOLDER_NAME + "/" +
			this.nlTempDir + "/";
		this.nlText = this.nlText.replace(srcStr, destStr);
		this.nlSign = this.nlSign.replace(srcStr, destStr);


		//添付ファイルの参照
		if ("true".equals(this.nlDtoList.get(0).getNlImage())) {

			this.attachFileNameItems = new ArrayList<String>();
			this.attachFileNameHt = new Hashtable<String, Integer>();
			String td =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
    			HmConst.COMPANY_FOLDER_NAME + File.separator +
    			this.getHansokuUserDto().getCompanyCd() + File.separator +
    			HmConst.NL_FOLDER_NAME + File.separator +
    			this.nlDtoList.get(0).getNlNo().toString() + File.separator +
    			HmConst.NL_IMG_FOLDER_NAME + File.separator;

			// ファイル名
			String fileName = "";

			//List<File> dList = GrFile.getFileListSortByTime( td, false );
			List<File> dList = GrFile.getFileListInDir( td );
			if (dList != null ) {
				for(File nlDir : (List<File>) dList){
					//フォルダ内のファイルを取得
					List<File> fList = GrFile.getFileListInDir( td + File.separator + nlDir.getName());
					for(File nltFile : (List<File>) fList){
						fileName = nltFile.getName();
	        			// 画面表示用のファイル名リスト
	        			this.attachFileNameItems.add( fileName );
	        			// ハッシュテーブルでファイル名と連番を保持(送信時に添付ファイルのパスを判断するため)
	        			this.attachFileNameHt.put( fileName, new Integer(nlDir.getName()) );
					}
				}
			}
		}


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
			this.nlDtoList.get(0).getNlNo().toString() + File.separator +
			HmConst.NL_IMG_FOLDER_NAME + File.separator +
			idx + File.separator;

		try {
			File fileToDownload = new File( attachFilePath + File.separator + fileName );
			new FileInputStream( fileToDownload );
		} catch( FileNotFoundException e ) {
			throw new SRuntimeException( "Iapp1261" );
		}

		this.dlFile( fileName, attachFilePath );

		return Hmma02611Page.class;
	}

	/**
	 * テストメール送信
	 * @throws IOException
	 */
	public Class doSendTest() throws IOException{

		//HTML内のファイルパスを取得
		this.htmlImgFileList = hmCommonLogic.getFilePathFromHtmlImg(this.nlText + this.nlSign);

		//送信
		this.hmma02611Logic.sendTestNewsLetter(this);

		//正常送信完了メッセージ
		FacesMessageUtil.addInfoMessage("Iapp1266");

		return null;
	}


	/**
	 * 一覧画面遷移
	 * @return
	 */
//	@TakeOver(type=TakeOverType.NEVER)
	public Class doHmma02601() {

		//自動マーケティングTOP画面に遷移
		return Hmma02601Page.class;
	}

	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="rfgCd,nlDtoList,schTenpoGroup,selectTenpoGroupName")
	public Class doEdit() {

		//編集画面に遷移
		return Hmma02609Page.class;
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
		return 	"linkSubmit('includeChildBody:hmma02611Form:attachFileNameItems:" + this.attachFileNameIndex + ":doAttachProc');";
	}

	/**
	 * 編集ボタンのダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getdoEditDisabled() throws IOException{

		return false;
	}

	/**
	 * 編集ボタンのダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public String getdoEditLinkClass() throws IOException{

		if (this.getdoEditDisabled()) {
			return "btn btn_15c_disabled centerAuto";
		} else {
			return "btn btn_15c centerAuto";
		}

	}
}
