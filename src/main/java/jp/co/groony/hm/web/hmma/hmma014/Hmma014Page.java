/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma014;

import java.io.File;
import java.io.IOException;
import java.util.Hashtable;
import java.util.List;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Email;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.util.UploadedFile;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.web.hmma.HmmaPage;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * ページクラスの機能階層スーパークラス
 * [DTPメーカー ユーザー要望機能]
 * @author kakuta
 *
 */
public abstract class Hmma014Page extends HmmaPage{

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	
	/**
	 * タイトル
	 */
	@SubapplicationScope
	public String smgTitle;

	/**
	 * アプリ名
	 */
	@SubapplicationScope
	@Required(target="doHmma01401")
	public String smgAppName;
	
	/**
	 * アプリ名ラベル
	 */
	@SubapplicationScope
	public String smgAppNameLabel;
	
	/**
	 * アプリ名リスト
	 */
	@PageScope
	public List<FormListDto> smgAppNameItems;
	
	/**
	 * カテゴリ
	 */
	@SubapplicationScope
	@Required(target="doHmma01401")
	public String smgCategory;
	
	/**
	 * カテゴリラベル
	 */
	@SubapplicationScope
	public String smgCategoryLabel;
	
	/**
	 * カテゴリリスト
	 */
	@PageScope
	public List<FormListDto> smgCategoryItems;
	
	/**
	 * 本文
	 */
	@SubapplicationScope
	@Required(target="doHmma01401")
	@Length(maximum=18000, target="doHmma01401")
	public String smgText;

	/**
	 * 添付ファイル
	 */
	@PageScope
	public UploadedFile attachFile;
	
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
	
	/**
	 * ご連絡先メールアドレス
	 */
	@SubapplicationScope
	@Email(target="doHmma01401", pattern=HmConst.EMAIL_VALIDATOR_PATTERN)
	@Length(maximum=100, target="doHmma01401")
	@Required(target="doHmma01401")
	public String conMadd;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 送信完了メッセージフラグ
	 */
	@SubapplicationScope
	public boolean successMsgFlg;
	
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/	
	
	/**
	 * 添付ファイル処理フラグ
	 * ※trueの場合initialize実行時に添付ファイルをダウンロードする
	 */
	public boolean attachProcFlg;
	
	/**
	 * 選択された添付ファイルのリスト内インデックス
	 */
	public int selAttachIdx;
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	/**
	 * 受信アカウント
	 */
	public String mgSendMadd;

	/**
	 * 送信アカウント
	 */
	public String mgFromMadd;
	
	/**
	 * 送信者表示名
	 */
	public String mgFromName;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	
	/**
	 * 一意の添付ファイル名を返す
	 * ※ファイル名が重複した場合は末尾に連番を振る
	 * @param fileName
	 * @return
	 */
	protected String getAttachFileName( final String fileName, final List<String> attachFileNameList ) 
	throws IOException {
		
		String extNew = GrFile.getExtention( fileName );
		String noExtNameNew = GrFile.getNoExtencionFileName( fileName );
		
		Integer max = null;
		for( String oldFileName : attachFileNameList ) {
			
			String extOld = GrFile.getExtention( oldFileName );
			String noExtNameOld = GrFile.getNoExtencionFileName( oldFileName );
			
			if( -1 < noExtNameOld.indexOf( noExtNameNew ) 
					&& extNew.equals( extOld ) ) {
				
				String numStr = 
					noExtNameOld.substring( noExtNameNew.length() );
				
				if( GrStr.isBlank( numStr ) ) {
					max = 0;
					continue;
				}
				
				// 末尾の文字が数値以外の場合は、無視する。
				// (マイナスや少数以下も無視)
				if( true == GrStr.isMatchRegularExpression( numStr, "^[0-9]+$" ) ) {
					
					if( null == max || max < Integer.valueOf( numStr ) ) {
						max = Integer.valueOf( numStr );
					}
				}
			}
		}
		
		if( null != max ) {
			max++;
			String retName = noExtNameNew + max.toString() + "." + extNew;
			return retName;
		} else {
			return fileName;
		}
	}
	
	/**
	 * 添付ファイルダウンロード処理
	 * @throws IOException
	 */
	protected void dlAttachFile( final String fileName, final String attachFilePath ) throws IOException {
		
		this.dlFile( fileName, attachFilePath );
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
			HmConst.USRREQ_FOLDER_NAME + File.separator +
			HmConst.USRREQ__IMGTEMP_FOLDER_NAME + "_" + this.hansokuUserDto.getHaUserId() + File.separator + 
			idx;
			
		this.dlAttachFile( fileName, attachFilePath );
	}
}
