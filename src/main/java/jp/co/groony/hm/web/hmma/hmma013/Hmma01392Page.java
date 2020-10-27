/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;

import javax.faces.context.FacesContext;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.EnqTemplateDto;
import jp.co.groony.util.GrFile;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * アンケートメールテンプレート詳細画面ページクラス
 * @author ikemoto
 *
 */
public class Hmma01392Page extends Hmma013Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
	/**
	 * テンプレートコード（必須）
	 */
	@SubapplicationScope
	public Integer enqtNo;
	
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/	
	/**
	 * テンプレート名
	 */
	@PageScope
	public String enqtName;
	/**
	 * 画像
	 */
	@PageScope
	public String enqtImage;
	/**
	 * 画像URL
	 */
	@PageScope
	public String imageUrl;
	/**
	 * タイトル
	 */
	@PageScope
	public String enqtTitle;
	/**
	 * 本文
	 */
	@SubapplicationScope
	public String enqtText;
	/**
	 * フッター
	 */
	@SubapplicationScope
	public String enqtFooter;
	/**
	 * 登録日付
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy年MM月dd日 HH時mm分ss秒")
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
	 * テンプレート情報（更新用）
	 */
	@SubapplicationScope
	public List<EnqTemplateDto> enqtDtoForUpdItems;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/	
	/**
	 * 画像の有無
	 */
	@PageScope
	public boolean enqtImageFlg;
	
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
	 * 
	 */
	public transient FacesContext facesContext;
	/**
	 * 画面ロジック
	 */
	public transient Hmma01392Logic hmma01392Logic;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	
	/**
	 * 変更画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="enqtNo,enqtDtoForUpdItems,schEnqtName,pageNum01390,sortType01390,pageLimit01390")
	public Class doHmma01393() {

		//変更画面に遷移
		return Hmma01393Page.class;
	}
	/**
	 * @return
	 * @throws Exception 
	 */
	public Class initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		//画面入力パラメータチェック
		if(null == this.enqtNo) throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		
		//テンプレート情報の取得
		this.enqtDtoForUpdItems = new ArrayList<EnqTemplateDto>();
		this.enqtDtoForUpdItems.add(this.hmma01392Logic.selEnqTemplateById(this.enqtNo));
		//ページにセット
		this.setInitPageInfo();
		
		//PREタグの表示有無
		if (HmConst.SMG_SEND_FORMAT_TEXT.equals(this.enqtDtoForUpdItems.get(0).getEnqtTextFormat())) {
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
		
		return null;
	}
	
	/**
	 * 画面情報の初期設定
	 */
	private void setInitPageInfo() throws IOException {
		
		//画面情報の初期設定
		this.enqtName = this.enqtDtoForUpdItems.get(0).getEnqtName();
		//this.mgName = this.mgtDtoForUpd.getMgtMgName();
		/* 2009/03/30 ikemoto 複数添付対応
		if(this.mgtDtoForUpd.isMgtImageFlg()){
			this.mgtImage = this.mgtDtoForUpd.getMgtImage();
			this.imageUrl = this.mgtDtoForUpd.getImageUrl() + "?newwindow=true";
		}
		*/
		this.enqtImage = this.enqtDtoForUpdItems.get(0).getEnqtImage();
		this.enqtTitle = this.enqtDtoForUpdItems.get(0).getEnqtTitle();
		this.enqtText = this.enqtDtoForUpdItems.get(0).getEnqtText();
		this.enqtFooter = this.enqtDtoForUpdItems.get(0).getEnqtFooter();
		this.regDate = this.enqtDtoForUpdItems.get(0).getRegDate();
		
		//添付ファイルの参照
		if ("true".equals(this.enqtImage)) {
			
			this.attachFileNameItems = new ArrayList<String>();
			this.attachFileNameHt = new Hashtable<String, Integer>();
			String td = 
    			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
    			HmConst.COMPANY_FOLDER_NAME + File.separator +
    			this.getHansokuUserDto().getCompanyCd() + File.separator +
    			HmConst.ENQT_FOLDER_NAME + File.separator + this.enqtNo.toString() + 
    			File.separator + HmConst.SMG_IMG_FOLDER_NAME;
			
			
			// ファイル名
			String fileName = "";
			
			List<File> dList = GrFile.getFileListSortByTime( td, false );
			for(File enqDir : (List<File>) dList){
				//フォルダ内のファイルを取得
				List<File> fList = GrFile.getFileListInDir( td + File.separator + enqDir.getName());
				for(File enqFile : (List<File>) fList){
					fileName = enqFile.getName();
        			// 画面表示用のファイル名リスト
        			this.attachFileNameItems.add( fileName );
        			// ハッシュテーブルでファイル名と連番を保持(送信時に添付ファイルのパスを判断するため)
        			this.attachFileNameHt.put( fileName, new Integer(enqDir.getName()) );
				}
    			// リストの連番
    			this.attachIdx = new Integer(enqDir.getName());
			}
			
		}
		//画面制御情報の設定
		this.enqtImageFlg = this.enqtDtoForUpdItems.get(0).isEnqtImageFlg();
	}

	/**
	 * 編集ボタンのダイナミックプロパティ
	 * @return
	 * @throws IOException 
	 */
	public boolean getDoHmma01393Disabled() throws IOException{
		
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
	
	
}
