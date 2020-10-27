/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk008;

import jp.co.groony.hm.dao.KaiinMailRegisterDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dto.KaiinMailRegisterDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.web.hmmk.HmmkLogic;



/**
 * モバイル－既存会員用会員情報入力　ロジック
 * @author fukuie
 *
 */
public class Hmmk00801Logic extends HmmkLogic {
	
	/**
	 * 顧客Dao
	 */
	public KokyakuDao kokyakuDao;
	
	/**
	 * 会員メール登録Dao
	 */
	public KaiinMailRegisterDao kaiinMailRegisterDao;
	
	/**
	 * 会員番号から顧客取得
	 * @param companyCd
	 * @param kyaKaiinNo
	 * @return
	 */
	public KokyakuDto selectKokyakuByKaiinNo(Integer companyCd,String kyaKaiinNo){
		return this.kokyakuDao.selectByKaiinNo(companyCd, kyaKaiinNo);
	}
	
	/**
	 * 会員メール登録追加
	 * @param kmrDto
	 * @return
	 */
	public int insertKaiinMailRegister(KaiinMailRegisterDto kmrDto){
		return this.kaiinMailRegisterDao.insert(kmrDto);
	}
	
	/**
	 * 会員メール登録番号取得
	 * @return
	 */
	public Integer getCurrvalKaiinMailRegisterNo(){
		return this.kaiinMailRegisterDao.getCurrvalKaiinMailRegisterNoSeq();
	}
}
