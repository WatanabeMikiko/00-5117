/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma055;



import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.web.hmma.HmmaPage;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * ML　スーパークラス
 * @author shimajiri
 *
 */
public abstract class Hmma055Page extends HmmaPage{
	
/*----------------------------------------------*/
/* 定数											*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* ページ遷移変数等								*/
/*----------------------------------------------*/
	
	
/*----------------------------------------------*/
/* ページ遷移変数等								*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* ロジック										*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	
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
	
	
	
/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/	
}
