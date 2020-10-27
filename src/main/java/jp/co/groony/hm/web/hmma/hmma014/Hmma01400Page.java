/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma014;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Hashtable;

import javax.faces.context.FacesContext;
import javax.faces.internal.FacesMessageUtil;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.util.GrFile;

/**
 * ユーザー要望作成
 * @author kakuta
 *
 */
public class Hmma01400Page extends Hmma014Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/	
	
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/	

	/**
	 * サブウインドウの戻り先
	 */
	@SubapplicationScope
	public Class<?> windowRetPage;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/	

	/**
	 * ウインドウ制御変数(hidden)
	 */
	@PageScope
	public String windowCtrl;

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
	public transient Hmma01400Logic hmma01400Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma014_hmma01400";
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	/**
	 * @return
	 * @throws Exception 
	 */
	public Class<?> initialize() throws Exception {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//サブウインドウの戻り先ページを設定
		this.windowRetPage = Hmma01400Page.class;
		
		this.smgAppNameItems = this.hmCommonLogic.getFormList( null, HmConst.HCD_SMG_APP_NAME );
		
		this.smgCategoryItems = this.hmCommonLogic.getFormList( null, HmConst.HCD_SMG_CATEGORY );
		
		if(successMsgFlg) {
			//正常送信完了メッセージ
			FacesMessageUtil.addInfoMessage("Iapp1141");
			successMsgFlg = false;
		}
		
		// 添付ファイルダウンロード
		if( true == this.attachProcFlg ) {
			this.attachProc();
			this.attachProcFlg = false;
			return null;
		} 
		
		if(null == this.attachFileNameItems
				|| 0 == this.attachFileNameItems.size()) {
			
			this.attachFileNameItems = null;
			//添付ファイル削除
			hmma01400Logic.delUsrreqDir( this.getHansokuUserDto() );
		}
		
		return null;
	}

	/**
	 * @return
	 * @throws IOException 
	 */
	public Class<?> prerender() throws IOException {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		//レイアウト情報設定
		this.setInfoForLayout();
		
		return null;
	}
			
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMA_LAYOUT_HTML;
	}
	
	/**
	 * 添付ファイル追加
	 * @return
	 */
	public void doAddAttachFile() throws IOException {
		
		if( null != this.attachFile ) {
			
			if( null == this.attachFileNameItems ) {
				this.attachFileNameItems = new ArrayList<String>();
			}
			if( null == this.attachFileNameHt ) {
				this.attachFileNameHt = new Hashtable<String, Integer>();
			}
			
			// リストの連番
			this.attachIdx++;
			
			// ファイル名
			String fileName = GrFile.getFileName( this.attachFile.getName() );
			// 既に同名のファイルがアップロードされている場合は、ファイル名に連番を振る。
			String newName = this.getAttachFileName( fileName, this.attachFileNameItems );
			
			// 画面表示用のファイル名リスト
			this.attachFileNameItems.add( newName );
			
			// ハッシュテーブルでファイル名と連番を保持(送信時に添付ファイルのパスを判断するため)
			this.attachFileNameHt.put( newName, this.attachIdx );
			
			//添付画像テンポラリフォルダに画像をアップロード
			this.hmma01400Logic.uploadImage2UsrreqDir(this.attachFile, this.hansokuUserDto, this.attachIdx);
			// ファイル名が変更されている場合は物理ファイルリネイム
			if( false == fileName.equals( newName ) ) {
				this.renameAttachFile( fileName, newName );
			}
		}
		
		this.attachFile = null;
	}
	
	/**
	 * ファイル名リネーム
	 * @param srcFileName
	 * @param destFileName
	 */
	private void renameAttachFile( final String srcFileName, final String destFileName ) 
	throws IOException {
		
		String filePath =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			this.hansokuUserDto.getCompanyCd() + File.separator +
			HmConst.USRREQ_FOLDER_NAME + File.separator +
			HmConst.USRREQ__IMGTEMP_FOLDER_NAME + "_" + this.hansokuUserDto.getHaUserId() + File.separator + 
			this.attachIdx + File.separator;

			GrFile.moveFile( filePath + srcFileName, filePath + destFileName );
	}
	
	/**
	 * 添付ファイル一覧ダイナミックプロパティ
	 */
	public String getOpenAttachHref() throws IOException {
		
		return "hmma01400.html?attachProcFlg=true" + "&selAttachIdx=" + this.attachFileNameIndex;
	}
	
	public String getdelAttachLinkOnclick(){	
	
		return "linkSubmit('includeChildBody:hmma01400Form:attachFileNameItems:" + this.attachFileNameIndex + ":doDelAttach')";
	}
	
	/**
	 * 添付ファイル削除
	 *
	 */
	public void doDelAttach() throws IOException {
		
		if( null != this.attachFileNameItems &&
				0 < this.attachFileNameItems.size() ) {
			
			Integer attachIdx = 
				this.attachFileNameHt.get( this.attachFileNameItems.get( this.attachFileNameIndex ) );
				
			String filePath =
    			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
    			HmConst.COMPANY_FOLDER_NAME + File.separator +
    			this.hansokuUserDto.getCompanyCd() + File.separator +
    			HmConst.USRREQ_FOLDER_NAME + File.separator +
    			HmConst.USRREQ__IMGTEMP_FOLDER_NAME + "_" + this.hansokuUserDto.getHaUserId() + File.separator + 
    			attachIdx + File.separator;
			
			// ファイル削除
			GrFile.del( filePath );

			// リストからの削除
			this.attachFileNameItems.remove( this.attachFileNameIndex );
		}
	}
	
	/**
	 * ユーザー要望確認画面遷移
	 * @return
	 */
	public Class<?> doHmma01401() {
	
		// 選択した添付ファイルを追加していない場合は追加操作を促す。
		if( null != this.attachFile ) {
			throw new SRuntimeException( "Wapp1141" );
		}
		
		return Hmma01401Page.class;
	}
}
