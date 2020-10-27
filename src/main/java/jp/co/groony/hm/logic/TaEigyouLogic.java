/**
 * 
 */
package jp.co.groony.hm.logic;

import jp.co.groony.hm.dao.TantouEigyouDao;
import jp.co.groony.hm.dto.TantouEigyouDto;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;



/**
 * 担当営業共通ロジック
 * @author matuda
 *
 */
public class TaEigyouLogic{
	/**
	 * 担当営業テーブル共通DAO
	 */
	public TantouEigyouDao tantouEigyouDao;	
	
	/**
	 * 名前存在チェック
	 * @return
	 */
	public boolean chkTaName(final String chkTaName){
		
		//引数チェック
		if( GrStr.isBlank(chkTaName)){
			throw new SRuntimeException("Eapp0003");
		}
		
		//名前で検索
//		int ret = this.tantouEigyouDao.selectByName(GrStr.getZenkaku(chkTaName)).size();2008-08-22仕様変更により全角変換無し
		int ret = this.tantouEigyouDao.selectByName(chkTaName).size();
		
		if(0==ret){
			return false;
		}else{
			return true;
		}
	}
	
	/**
	 * 担当営業コード存在チェック
	 * @return
	 */
	public boolean chkTaEigyoCd(final String chkTaEigyoCd){
		
		//引数チェック
		if( GrStr.isBlank(chkTaEigyoCd)){
			throw new SRuntimeException("Eapp0003");
		}
		
		//担当営業コードで検索
			TantouEigyouDto taEigyouDto = this.tantouEigyouDao.selectById(chkTaEigyoCd);
		
		if( taEigyouDto == null ){
			return false;
		}else{
			return true;
		}
	}

}
