/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma026;



import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.NewsLetterTemplateDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * ニュースレター登録（テンプレート選択）
 * @author shirokawa
 *
 */
public class Hmma02624Page extends Hmma026Page {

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
	 * ニュースレターテンプレート一覧のIndex
	 */
	@PageScope
	public int nlTemplateIndex;
	/**
	 * ニュースレターテンプレート一覧
	 */
	@PageScope
	public List<NewsLetterTemplateDto> nlTemplateItems;
	/**
	 * ニュースレターテンプレート一覧項目（ニュースレター名）
	 */
	@PageScope
	public String nltNlName;
	/**
	 * ニュースレターテンプレート一覧項目（ニュースレターテンプレート名）
	 */
	@PageScope
	public String nltName;
	/**
	 * ニュースレターテンプレート一覧項目（登録日時）
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp regDate;
	/**
	 * １ページのデータ件数リスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> pageLimit02624Items;

	/**
	 * 最終更新者
	 */
	@PageScope
	public String updUserName;
	
	/**
	 * 最終更新日
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy年MM月dd日 HH時mm分ss秒")
	public Timestamp timestamp;

	/**
	 * １ページのデータ件数リスト value
	 */
	@SubapplicationScope
	public String value;	
	
	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@SubapplicationScope
	public int pageLimit02624Index;
	
	/**
	 * 「2. 送信元情報の入力」のリンクを有効にするか否か
	 */
	@PageScope
	public boolean pan2Flg = false;
	/**
	 * 「3. 本文の作成」のリンクを有効にするか否か
	 */
	@PageScope
	public boolean pan3Flg = false;
	/**
	 * 「4. 登録内容の確認」のリンクを有効にするか否か
	 */
	@PageScope
	public boolean pan4Flg = false;
	
	
	@SubapplicationScope
	public String strNextPage;
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/	
	/**
	 * ニュースレターテンプレート一覧項目（テンプレートコード）
	 */
	@SubapplicationScope
	public Integer nltNo;
	
	/**
	 * ステップの確認画面用のフラグを持っていないため設定
	 */
	@SubapplicationScope
	public boolean blnStep4Flg;	
/*----------------------------------------------*/
/* 画面保持項目	Hmma02624						*/
/*----------------------------------------------*/		
	/**
	 * テンプレート一覧画面のテンプレート名【検索キー】
	 */
	@SubapplicationScope
	public String schNltName;
	/**
	 * テンプレート一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum02624;
	/**
	 * テンプレート一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType02624;
	/**
	 * テンプレート一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit02624;
	
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/	

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page02624;
	
	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg02624;
	
	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum02624;
	
	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg02624;
	
	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg02624;
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02624Logic hmma02624Logic;
	
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma026_hmma02624";
	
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
	public Class initialize() throws Exception{
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		
		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit02624Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
		
		//初期検索
		if(GrStr.isBlank(this.sortType02624)){
			//デフォルトソートはテンプレート名の昇順
			this.sortType02624 = HmConst.SORT_NLT_NAME_ASC;
		}
		this.nltSerch(false);
		
		//リンクフラグ設定
		this.hmma02602Flg = true;
		this.hmma02603Flg = (this.nlSendKbn != null && this.nlSendDay != null && this.nlSendHour != null && this.nlSendMin != null);
		this.hmma02604Flg = (this.hmma02603Flg && this.nlFromMadd != null && this.nlFromName != null);
//		this.hmma02608Flg = (this.hmma02604Flg && this.nlTextMethod != null && this.nlTextFormat != null && this.nlTitle != null && this.nlText != null);
		
		this.hmma02608Flg = this.blnStep4Flg;
		
		return null;
	}

	/**
	 * @return
	 */
	public Class prerender(){
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		this.setAuthority();
		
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
	 * 選択しないで次へ
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES)
	public Class doHmma02606() throws IOException{
		
		//本文画面に遷移
		return Hmma02606Page.class;
	}
	
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES + " ,nltNo,strNextPage" )
	public Class doHmma02626() throws IOException {
		NewsLetterTemplateDto nltDto = this.nlTemplateItems.get(this.nlTemplateIndex);
		
		//フォルダがなければ生成
		if (GrStr.isBlank(this.nlTempDir)) {
			this.nlTempDir = GrDate.getSysDateTimeStr("yyyyMMdd") + GrStr.getRandomStr();
		}
		//ニュースレターテンプレートフォルダから、ニュースレター一時フォルダに画像コピー
		this.hmma02624Logic.copyNltImage2Nltmp(this.getHansokuUserDto().getCompanyCd(),this.nlTempDir,nltDto.getNltNo());

		this.nlTitle = nltDto.getNltTitle();
		this.nlText = nltDto.getNltText();
		this.nlSign = nltDto.getNltSign();
		this.nlTextFormat = nltDto.getNltTextFormat();
		
		//本文のsrcで使用しているURLをニュースレターテンプレート正規フォルダからニュースレター一時フォルダへ書き換える
		String srcStr = 
			HmConst.NLT_FOLDER_NAME + "/" +
			nltDto.getNltNo() + "/";
		String destStr = 
			HmConst.NL_FOLDER_NAME + "/" +
			HmConst.TEMP_FOLDER_NAME + "/" +
			this.nlTempDir + "/";
		this.nlText = this.nlText.replace(srcStr, destStr);
		this.nlSign = this.nlSign.replace(srcStr, destStr);
		
		//テキストの画面表示
		if (HmConst.SMG_SEND_FORMAT_TEXT.equals(this.nlTextFormat)) {
    		this.nlTextText = this.nlText;	
    		this.nlSignText = this.nlSign;
		} else {
        	this.nlTextHtml = this.nlText;
        	this.nlSignHtml = this.nlSign;
		}
		
		//添付ファイルの参照
		if ("true".equals(nltDto.getNltImage())) {
			
			this.attachFileNameItems = new ArrayList<String>();
			this.attachFileNameHt = new Hashtable<String, Integer>();
			String td =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
    			HmConst.COMPANY_FOLDER_NAME + File.separator +
    			this.getHansokuUserDto().getCompanyCd() + File.separator +
    			HmConst.NLT_FOLDER_NAME + File.separator +
    			nltDto.getNltNo().toString() + File.separator +
    			HmConst.NL_IMG_FOLDER_NAME + File.separator;
			
			// ファイル名
			String fileName = "";
			
			//List<File> dList = GrFile.getFileListSortByTime( td, false );
			List<File> dList = GrFile.getFileListInDir( td );
			if (dList != null) {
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
	    			//リストの連番
	    			this.attachIdx = new Integer(nlDir.getName());
				}
			}
		}else{
			this.attachFileNameItems = null;
			this.attachFileNameHt = null;
		}
		
		//HTML画像ファイルの参照
		if(HmConst.SMG_SEND_FORMAT_HTML.equals(this.nlTextFormat)){
			
			this.attachFileHtmlImgNameItems = new ArrayList<String>();
			String td =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
    			HmConst.COMPANY_FOLDER_NAME + File.separator +
    			this.getHansokuUserDto().getCompanyCd() + File.separator +
    			HmConst.NLT_FOLDER_NAME + File.separator +
    			nltDto.getNltNo().toString() + File.separator +
				HmConst.NL_HTML_IMG_FOLDER_NAME + File.separator;
			
			//フォルダ内のファイルを取得
			List<File> fList = GrFile.getFileListInDir( td );
			if(fList != null){
				for(File nltFile : (List<File>) fList){
					// 画面表示用のファイル名リスト
					this.attachFileHtmlImgNameItems.add( nltFile.getName() );
				}
			}
		}		
		
		this.strNextPage = "Hmma02606";
		return Hmma02626Page.class;
	}
	
	
	/**
	 * 選択して次へ
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES)
	public Class doSelNlt() throws IOException{
		
		NewsLetterTemplateDto nltDto = this.nlTemplateItems.get(this.nlTemplateIndex);
		
		//フォルダがなければ生成
		if (GrStr.isBlank(this.nlTempDir)) {
			this.nlTempDir = GrDate.getSysDateTimeStr("yyyyMMdd") + GrStr.getRandomStr();
		}
		//ニュースレターテンプレートフォルダから、ニュースレター一時フォルダに画像コピー
		this.hmma02624Logic.copyNltImage2Nltmp(this.getHansokuUserDto().getCompanyCd(),this.nlTempDir,nltDto.getNltNo());

		this.nlTitle = nltDto.getNltTitle();
		this.nlText = nltDto.getNltText();
		this.nlSign = nltDto.getNltSign();
		this.nlTextFormat = nltDto.getNltTextFormat();
		
		//本文のsrcで使用しているURLをニュースレターテンプレート正規フォルダからニュースレター一時フォルダへ書き換える
		String srcStr = 
			HmConst.NLT_FOLDER_NAME + "/" +
			nltDto.getNltNo() + "/";
		String destStr = 
			HmConst.NL_FOLDER_NAME + "/" +
			HmConst.TEMP_FOLDER_NAME + "/" +
			this.nlTempDir + "/";
		this.nlText = this.nlText.replace(srcStr, destStr);
		this.nlSign = this.nlSign.replace(srcStr, destStr);
		
		//テキストの画面表示
		if (HmConst.SMG_SEND_FORMAT_TEXT.equals(this.nlTextFormat)) {
    		this.nlTextText = this.nlText;	
    		this.nlSignText = this.nlSign;
		} else {
        	this.nlTextHtml = this.nlText;
        	this.nlSignHtml = this.nlSign;
		}
		
		//添付ファイルの参照
		if ("true".equals(nltDto.getNltImage())) {
			
			this.attachFileNameItems = new ArrayList<String>();
			this.attachFileNameHt = new Hashtable<String, Integer>();
			String td =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
    			HmConst.COMPANY_FOLDER_NAME + File.separator +
    			this.getHansokuUserDto().getCompanyCd() + File.separator +
    			HmConst.NLT_FOLDER_NAME + File.separator +
    			nltDto.getNltNo().toString() + File.separator +
    			HmConst.NL_IMG_FOLDER_NAME + File.separator;
			
			// ファイル名
			String fileName = "";
			
			//List<File> dList = GrFile.getFileListSortByTime( td, false );
			List<File> dList = GrFile.getFileListInDir( td );
			if (dList != null) {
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
	    			//リストの連番
	    			this.attachIdx = new Integer(nlDir.getName());
				}
			}
		}else{
			this.attachFileNameItems = null;
			this.attachFileNameHt = null;
		}
		
		//HTML画像ファイルの参照
		if(HmConst.SMG_SEND_FORMAT_HTML.equals(this.nlTextFormat)){
			
			this.attachFileHtmlImgNameItems = new ArrayList<String>();
			String td =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
    			HmConst.COMPANY_FOLDER_NAME + File.separator +
    			this.getHansokuUserDto().getCompanyCd() + File.separator +
    			HmConst.NLT_FOLDER_NAME + File.separator +
    			nltDto.getNltNo().toString() + File.separator +
				HmConst.NL_HTML_IMG_FOLDER_NAME + File.separator;
			
			//フォルダ内のファイルを取得
			List<File> fList = GrFile.getFileListInDir( td );
			if(fList != null){
				for(File nltFile : (List<File>) fList){
					// 画面表示用のファイル名リスト
					this.attachFileHtmlImgNameItems.add( nltFile.getName() );
				}
			}
		}
		
		//本文画面に遷移
		return Hmma02606Page.class;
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
	 * 検索ボタン処理
	 * @return
	 */
	public Class doSerch() {
		
		//データ検索 ※検索ボタン押下時は常に1ページ目を表示。
		this.nltSerch(true);
		
		return null;
	}

	/**
	 * 登録日付ソートボタン▲（昇順）処理
	 * @return
	 */
	public Class doRegDateSortAsc() {

		//データ検索
		this.sortType02624 = HmConst.SORT_REGDATE_ASC;
		this.nltSerch(true);	//ソートタイプが変更された場合は1ページ目表示
		
		return null;
	}

	/**
	 * 登録日付ソートボタン▼処理
	 * @return
	 */
	public Class doRegDateSortDesc() {

		//データ検索
		this.sortType02624 = HmConst.SORT_REGDATE_DESC;
		this.nltSerch(true);	//ソートタイプが変更された場合は1ページ目表示
		
		return null;
	}
	
	/**
	 * テンプレート名ソートボタン▲（昇順）処理
	 * @return
	 */
	public Class doNltNameSortAsc() {

		//データ検索
		this.sortType02624 = HmConst.SORT_NLT_NAME_ASC;
		this.nltSerch(true);	//ソートタイプが変更された場合は1ページ目表示
		
		return null;
	}

	/**
	 * テンプレート名ソートボタン▼処理
	 * @return
	 */
	public Class doNltNameSortDesc() {

		//データ検索
		this.sortType02624 = HmConst.SORT_NLT_NAME_DESC;
		this.nltSerch(true);	//ソートタイプが変更された場合は1ページ目表示
		
		return null;
	}
	
	/**
	 * ニュースレターテンプレート一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void nltSerch(final boolean initPageFlg){
		
		// ページ遷移操作情報セット
		this.settingPageNumInfo();
		
		//全件数取得
		this.allDataCnt = this.hmma02624Logic.selectNltDataCnt(this.hansokuUserDto.getCompanyCd(), this.schNltName);
		
		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		//ニュースレターテンプレート名一覧の取得（ページ単位）
		this.nlTemplateItems = this.hmma02624Logic.selectNltPage(this);
		
	}
	
	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page02624 == null ? 0 : this.page02624;
		this.clkPrevFlg = this.clkPrevFlg02624 == null ? false : this.clkPrevFlg02624;
		this.clkNextFlg = this.clkNextFlg02624 == null ? false : this.clkNextFlg02624;
		this.clkLastFlg = this.clkLastFlg02624 == null ? false : this.clkLastFlg02624;
		this.lastPageNum = this.lastPageNum02624 == null ? 0 : this.lastPageNum02624;
		
		this.page02624 = null;
		this.clkPrevFlg02624 = null;
		this.clkNextFlg02624 = null;
		this.clkLastFlg02624 = null;
		this.lastPageNum02624 = null;
	}
	
	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma02624Page.class;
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
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum02624 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum02624;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {
		
		return this.pageLimit02624;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit02624 = pageLimit;
	}
    
	/**
	 * 登録日付ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoRegDateSortAscDisabled(){

		if(HmConst.SORT_REGDATE_ASC.equals(this.sortType02624)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 登録日付ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoRegDateSortDescDisabled(){

		if(HmConst.SORT_REGDATE_DESC.equals(this.sortType02624)){
			return true;
		}else{
			return false;
		}
	}
	
	/**
	 * テンプレート名ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoNltNameSortAscDisabled(){

		if(HmConst.SORT_NLT_NAME_ASC.equals(this.sortType02624)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * テンプレート名ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getDoNltNameSortDescDisabled(){

		if(HmConst.SORT_NLT_NAME_DESC.equals(this.sortType02624)){
			return true;
		}else{
			return false;
		}
	}
	
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getNltrowStyleClass() {
		return (nlTemplateIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}
	
	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {
		
		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage026('02624','doMoveSelfPage',0,false,false,false,0)"; 
		}
		
		PageMoveDto pageMoveDto = 
			this.pageItems.get( this.pageIndex );
		
		return "movePage026('02624','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}
	
	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {
		
		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage026('02624','doMoveSelfPage',0,false,false,false,0)"; 
		}
		
		PageMoveDto pageMoveDto = 
			this.pageItems.get( this.pageIndex );
		
		return "movePage026('02624','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}
	
	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {
		
		return "movePage026('02624','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}
	
	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {
		
		return "movePage026('02624','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}
	

	/**
	 * テンプレート名のオンクリックイベント
	 * @return
	 */
	public String getdoHmma02626LinkOnclick() {
		
		String strVar = "";
		strVar = "gotoHmma02626('" + this.nlTemplateItems.get(this.nlTemplateIndex).getNltNo() + "'";
		strVar = strVar + ",'includeChildBody:hmma02624Form:nlTemplateItems:" + this.nlTemplateIndex + ":doHmma02626";
		strVar = strVar + "');";
		return 	strVar;
	}
	
	/**
	 * 選択ボタンのオンクリックイベント
	 * @return
	 */
	public String getdoSelNltLinkOnclick() {

		String strVar = "";
		strVar = "gotoHmma02606('" + this.nlTemplateItems.get(this.nlTemplateIndex).getNltNo() + "'";
		strVar = strVar + ",'includeChildBody:hmma02624Form:nlTemplateItems:" + this.nlTemplateIndex + ":doSelNlt";
		strVar = strVar + "');";
		
		return 	strVar;
	}	
	
	
	/**
	 * 選択しないで次へボタン表示可否設定
	 */
	public boolean getnextButton(){
		
		if(this.nlTitle == null && this.nlText == null){
			return false;
		}else{
			return true;
		}
		
	}
	
	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {
		
		FormListDto formListDto = 
			this.pageLimit02624Items.get( this.pageLimit02624Index );
		
		this.pageLimit02624 = formListDto.getValue();
		
		//再検索
		this.nltSerch(false);
		
		return null;
	}	
	
	
	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {
		
		return 	"linkSubmit('includeChildBody:hmma02624Form:pageLimit02624Items:" + this.pageLimit02624Index + ":doSelectPageLimit');";
	}
	

		
	/**
	 * step3と4の矢印画像
	 * @return　
	 */
	public String getstep3to4ImgSrc() {
		
        if (this.hmma02604Flg && this.hmma02608Flg) {
        	return "../../../img/hmma/step/step_on_end.gif";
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
        	return "stepEnd";
        } else {
        	return "stepOff";
        }
	}
	
	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {
		
		FormListDto formListDto = 
			this.pageLimit02624Items.get( this.pageLimit02624Index );
		
		if( null == this.pageLimit02624 ) {
			return "";
		}
		
		if( Integer.parseInt( this.pageLimit02624 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}
		
	
	
}
