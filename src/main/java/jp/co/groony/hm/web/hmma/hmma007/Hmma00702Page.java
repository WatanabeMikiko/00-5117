/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma007;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.MgTemplateDto;
import jp.co.groony.util.GrFile;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * メルマガテンプレート詳細画面ページクラス
 * @author T.Anzawa
 *
 */
public class Hmma00702Page extends Hmma007Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * メルマガテンプレートコード（必須）
	 */
	@SubapplicationScope
	public Integer mgtNo;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * メルマガテンプレート名
	 */
	@PageScope
	public String mgtName;
	/**
	 * メルマガ画像
	 */
	@PageScope
	public String mgtImage;
	/**
	 * メルマガ画像URL
	 */
	@PageScope
	public String imageUrl;
	/**
	 * メルマガタイトル
	 */
	@PageScope
	public String mgtTitle;
	/**
	 * メルマガ本文
	 */
	@SubapplicationScope
	public String mgtText;
	/**
	 * メルマガ本文(携帯プレビュー)
	 */
	@PageScope
	public String mgtTextMobPrev;
	/**
	 * メルマガフッター
	 */
	@PageScope
	public String mgtFooter;
	/**
	 * 登録日付
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp regDate;

	/**
	 * 添付ファイル名
	 */
	@SubapplicationScope
	public String attachFileName;

	/**
	 * 添付ファイル名リストインデックス
	 */
	public int attachFileNameIndex;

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
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * メルマガテンプレート情報（更新用）
	 */
	@SubapplicationScope
	public List<MgTemplateDto> mgtDtoForUpdItems;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 画像の有無
	 */
	@PageScope
	public boolean mgtImageFlg;

	/**
	 * 添付ファイル処理フラグ
	 * ※trueの場合initialize実行時に添付ファイルをダウンロードする
	 */
	public boolean attachProcFlg;

	/**
	 * 選択された添付ファイルのリスト内インデックス
	 */
	public int selAttachIdx;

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
	public transient Hmma00702Logic hmma00702Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma007_hmma00702";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schMgtName,pageNum00700,sortType00700,pageLimit00700")
	public Class doHmma00700() {

		//一覧画面に遷移
		return Hmma00700Page.class;
	}

	/**
	 * 変更画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="mgtDtoForUpdItems,schMgtName,pageNum00700,sortType00700,pageLimit00700,mgtNo")
	public Class doHmma00703() {

		//変更画面に遷移
		return Hmma00703Page.class;
	}
	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面入力パラメータチェック
		if(null == this.mgtNo) throw new Exception(this.labelHelper.getLabelValue("E0000001"));

		/*
		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		*/

		// 添付ファイルダウンロード
		if( true == this.attachProcFlg ) {
			this.attachProc();
			this.attachProcFlg = false;
			return null;
		}

		//メルマガテンプレート情報の取得
		this.mgtDtoForUpdItems = new ArrayList<MgTemplateDto>();
		this.mgtDtoForUpdItems.add(this.mailMagazineLogic.selMgTemplateById(this.mgtNo));
		//ページにセット
		this.setInitPageInfo();

		//PREタグの表示有無
		if (HmConst.SMG_SEND_FORMAT_TEXT.equals(this.mgtDtoForUpdItems.get(0).getMgtTextFormat())) {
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
	 * 画面情報の初期設定
	 */
	private void setInitPageInfo() throws IOException {

		//画面情報の初期設定
		this.mgtName = this.mgtDtoForUpdItems.get(0).getMgtName();
		//this.mgName = this.mgtDtoForUpd.getMgtMgName();
		/* 2009/03/30 ikemoto 複数添付対応
		if(this.mgtDtoForUpd.isMgtImageFlg()){
			this.mgtImage = this.mgtDtoForUpd.getMgtImage();
			this.imageUrl = this.mgtDtoForUpd.getImageUrl() + "?newwindow=true";
		}
		*/
		this.mgtImage = this.mgtDtoForUpdItems.get(0).getMgtImage();
		this.mgtTitle = this.mgtDtoForUpdItems.get(0).getMgtTitle();
		this.mgtText = this.mgtDtoForUpdItems.get(0).getMgtText();
		if (this.mgtText != null) {
			this.mgtTextMobPrev = this.mgtText.replace("\n", "<br/>");
		}
		this.mgtFooter = this.mgtDtoForUpdItems.get(0).getMgtFooter();
		this.regDate = this.mgtDtoForUpdItems.get(0).getRegDate();

		//添付ファイルの参照
		if ("true".equals(this.mgtImage)) {

			this.attachFileNameItems = new ArrayList<String>();
			this.attachFileNameHt = new Hashtable<String, Integer>();
			String td =
    			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
    			HmConst.COMPANY_FOLDER_NAME + File.separator +
    			this.getHansokuUserDto().getCompanyCd() + File.separator +
    			HmConst.MGT_FOLDER_NAME + File.separator + this.mgtNo.toString() +
    			File.separator + HmConst.SMG_IMG_FOLDER_NAME;


			// ファイル名
			String fileName = "";

			List<File> dList = GrFile.getFileListSortByTime( td, false );
			for(File mgDir : (List<File>) dList){
				//フォルダ内のファイルを取得
				List<File> fList = GrFile.getFileListInDir( td + File.separator + mgDir.getName());
				for(File mgFile : (List<File>) fList){
					fileName = mgFile.getName();
        			// 画面表示用のファイル名リスト
        			this.attachFileNameItems.add( fileName );
        			// ハッシュテーブルでファイル名と連番を保持(送信時に添付ファイルのパスを判断するため)
        			this.attachFileNameHt.put( fileName, new Integer(mgDir.getName()) );
				}
    			// リストの連番
    			this.attachIdx = new Integer(mgDir.getName());
			}

		}
		//画面制御情報の設定
		this.mgtImageFlg = this.mgtDtoForUpdItems.get(0).isMgtImageFlg();
	}

	/**
	 * 添付ファイル参照ボタン
	 * @return
	 * @throws IOException
	 */
	public Class doRefAttachFile() throws IOException{

		//物理パスの生成
		String filePath =
    		this.hmProp.rPropStr( HmConst.HM_DATA_ROOTDIR_PROPKEY ) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			this.hansokuUserDto.getCompanyCd() + File.separator +
			HmConst.MGT_FOLDER_NAME + File.separator +
			this.mgtDtoForUpdItems.get(0).getMgtNo() + File.separator +
			this.mgtDtoForUpdItems.get(0).getMgtImage();

		this.hmmaCommonLogic.refDownloadFile( this.response, this.facesContext, filePath );

		return null;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

		this.doHmma00400999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00400-999");
		this.doHmma00405999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00405-999");
		this.doHmma00500999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00500-999");
		this.doHmma00507999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00507-999");
		this.doHmma00600999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00600-999");
		this.doHmma00557999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00557-999");
	}

	/**
	 * 編集ボタンのダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getDoHmma00703Disabled() throws IOException{

		/*2009/04/09 ikemoto 構成変更
		//削除フラグ=falseの場合のみ編集可能
		if(	false == this.mailMagazineLogic.selMailMagazineById(this.mgtDtoForUpd.getMgNo()).isMgDelflg() ){
			return false;
		}else{
			return true;
		}
		*/
		return false;
	}

	/**
	 * 画像URL[ダイナミックプロパティ]
	 * @return
	 */
	public String getImageUrlHref(){
		return this.imageUrl;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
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
			this.getHansokuUserDto().getCompanyCd() + File.separator +
			HmConst.MGT_FOLDER_NAME + File.separator +
			this.mgtNo.toString() + File.separator +
			HmConst.SMG_IMG_FOLDER_NAME + File.separator + idx;

		this.dlAttachFile( fileName, attachFilePath );
	}

	/**
	 * 添付ファイル一覧ダイナミックプロパティ
	 */
	public String getOpenAttachHref() throws IOException {

		return "hmma00702.html?mgtNo=" + this.mgtNo + "&attachProcFlg=true" + "&selAttachIdx=" + this.attachFileNameIndex;
	}

}
