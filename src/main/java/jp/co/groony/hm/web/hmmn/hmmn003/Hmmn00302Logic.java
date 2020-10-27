/**
 * 
 */
package jp.co.groony.hm.web.hmmn.hmmn003;



import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.ReceiptMailDao;
import jp.co.groony.hm.dao.TantouEigyouDao;
import jp.co.groony.hm.dto.TantouEigyouDto;
import jp.co.groony.hm.web.hmmn.HmmnLogic;

/**
 * 担当営業詳細画面ロジッククラス
 * @author matuda
 *
 */
public class Hmmn00302Logic extends HmmnLogic {
	
	/**
	 * 担当営業共通DAO
	 */
	public TantouEigyouDao tantouEigyouDao;
	
	/**
	 * メール受信設定Dao
	 */
	public ReceiptMailDao receiptMailDao;

	/**
	 * 担当営業情報取得
	 * @param
	 * @return
	 */
	public TantouEigyouDto imageSelectById(String taEigyoCd)
	throws IOException {
	
		//担当営業情報をDBより取得
		return this.tantouEigyouDao.imageSelectById( taEigyoCd, this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY));
	}

	/**
	 * メール受信区分取得
	 * @param taEigyoCd
	 * @return
	 */
	public List<String> getTaMailKbnList( String taEigyoCd ){
		
		return this.receiptMailDao.recMailAppNameByTaEigyoCd(taEigyoCd);
		
	}

}
