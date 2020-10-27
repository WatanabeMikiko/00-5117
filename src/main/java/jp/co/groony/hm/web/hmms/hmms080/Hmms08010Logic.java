package jp.co.groony.hm.web.hmms.hmms080;

import java.util.LinkedHashMap;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.PosSyncDownManagementDao;
import jp.co.groony.hm.dao.PosSyncDownTempDao;
import jp.co.groony.hm.dto.PosSyncDownManagementDto;
import jp.co.groony.util.GrStr;
import net.arnx.jsonic.JSON;

import org.apache.log4j.Logger;


/**
 * android POS 同期処理（下り・終了処理） ロジッククラス
 * @author shirokawa
 */
public class Hmms08010Logic extends Hmms080Logic {
	
/*----------------------------------------------*/
/* 変数											*/
/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms08010Logic.class);
	
/*----------------------------------------------*/
/* メンバ変数（DAO）							*/
/*----------------------------------------------*/
	/**
	 * POS同期（下り）制御テーブルDAO
	 */
	public PosSyncDownManagementDao posSyncDownManagementDao;
	/**
	 * POS同期（下り）一時テーブルDAO
	 */
	public PosSyncDownTempDao posSyncDownTempDao;
	
/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	
	/**
	 * POS同期（下り）終了処理
	 */
	public String startSyncDown(final Integer companyCd, final Integer officeCd, final String termId, final String tableName) throws Exception{
		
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
		
		//POS同期（下り）制御のデータのテーブル名と要求されたテーブル名が違う場合エラーにする
		if(!tableName.equals(psdm.getTableName())){
			throw new Exception("POS同期（下り）制御のデータのテーブル名と要求されたテーブル名が違う。 要求テーブル名:" + tableName + " 制御データテーブル名:" + psdm.getTableName());
		}
		
		logger.debug("hmms08009(android POS 同期処理（下り・終了処理）)  会社コード:" + companyCd.toString() + " オフィスコード:" + officeCd.toString() + " 端末ID" + termId + " テーブル名:" + psdm.getTableName() + " 一時テーブル名:" + psdm.getTempTableName() );
		
		//同期終了フラグ設定
		psdm.setSyncEndFlg(true);
		
		//一時テーブル名が設定されている場合、テーブルを削除する
		if(!GrStr.isBlank(psdm.getTempTableName())){
			logger.info("一時テーブル[" + psdm.getTempTableName() + "]を削除します。");
			this.posSyncDownTempDao.removeTempTable(psdm.getTempTableName());
			//一時テーブル名にnullを設定する
			psdm.setTempTableName(null);
		}
		
		//登録・更新同期データにnullを設定
		psdm.setSyncDataUpdate(null);
		//削除同期データにnullを設定
		psdm.setSyncDataDelete(null);
		
		psdm.setUpdUser(HmConst.WEB_SYSTEM_USERID);
		this.posSyncDownManagementDao.update(psdm);
		
		String syncDate = this.formatTimestampStr( psdm.getSyncKeyDateEnd().toString() );
		
		LinkedHashMap<String, String> syncDownEndHashMap = new LinkedHashMap<String, String>();
		syncDownEndHashMap.put("syncDate", syncDate);
		
		return JSON.encode(syncDownEndHashMap);
		
	}
	
	/**
	 * 日時の書式を変換（time zoneを除外）して文字列として返す
	 * 
	 * @param String
	 * @return
	 */
	private String formatTimestampStr( String timestampStr ) {
		
		String[] strs  =timestampStr.split("\\+");
		
		// ミリ秒以下を3桁固定に整形する。
		String[] parts = strs[0].split( "\\." );
		if( parts.length == 1 ) {
			return strs[0] + ".000";
		} else if( parts[1].length() == 1 ) {
			return parts[0] + "." + parts[1] + "00";
		} else if( parts[1].length() == 2 ) {
			return parts[0] + "." + parts[1] + "0";
		} else {
			return parts[0] + "." + parts[1];
		}
	}
	
}
