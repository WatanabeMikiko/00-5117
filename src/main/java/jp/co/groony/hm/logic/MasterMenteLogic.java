/**
 * 
 */
package jp.co.groony.hm.logic;

import jp.co.groony.hm.dao.PosSystemManageDao;
import jp.co.groony.hm.dto.PosSystemManageDto;


/**
 * マスタメンテ共通ロジック
 * @author T.Anzawa
 *
 */
public class MasterMenteLogic{
	
	/**
	 * POS管理情報 DAO
	 */
	public PosSystemManageDao posSystemManageDao;
	
	/**
	 * POS管理情報取得
	 */
	public PosSystemManageDto getPosSystemManage(final Integer companyCd){
		
		return this.posSystemManageDao.selectById(companyCd);
	}

	
}
