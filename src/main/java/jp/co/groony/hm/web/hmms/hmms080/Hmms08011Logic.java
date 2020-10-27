package jp.co.groony.hm.web.hmms.hmms080;

import java.util.HashMap;

import jp.co.groony.hm.dao.PosSyncDownManagementDao;
import jp.co.groony.hm.dto.PosSyncDownManagementDto;
import net.arnx.jsonic.JSON;


/**
 * android POS 同期処理（下り・一時テーブル作成確認） ロジッククラス
 * @author shirokawa
 */
public class Hmms08011Logic extends Hmms080Logic {
	
/*----------------------------------------------*/
/* メンバ変数（DAO）							*/
/*----------------------------------------------*/
	/**
	 * POS同期（下り）制御テーブルDAO
	 */
	public PosSyncDownManagementDao posSyncDownManagementDao;
	
/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	
	/**
	 * POS同期（下り）開始処理
	 */
	public String checkTempTableSyncDown(final Integer companyCd, final Integer officeCd, final String termId)throws Exception{
		
		//POS同期（下り）制御のデータを取得する
		PosSyncDownManagementDto psdm = this.posSyncDownManagementDao.selectById(companyCd, officeCd, termId);
		
		//POS同期（下り）制御のデータが取得できない場合はエラーにする
		if(psdm == null){
			throw new Exception("POS同期（下り）制御のデータが存在しない。");
		}
		
		//POS同期（下り）制御のデータの同期終了フラグがtrueになっている場合エラーにする
		if(psdm.isSyncEndFlg()){
			throw new Exception("POS同期（下り）制御のデータの同期終了フラグがtrue。");
		}
		
		HashMap<String,String> retData = new HashMap<String,String>();
		retData.put("tempTableReadyFlag", Boolean.toString(psdm.isTempTableReadyFlag()));
		retData.put("syncCount", psdm.getSyncCount().toString());
		
		return JSON.encode(retData);
		
	}
	
}
