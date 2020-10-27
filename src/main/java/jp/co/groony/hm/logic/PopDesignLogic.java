/**
 *
 */
package jp.co.groony.hm.logic;

import jp.co.groony.hm.dao.PopDesignDao;
import jp.co.groony.hm.dto.PopDesignDto;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;



/**
 * DTPデザイン共通ロジック
 * @author ikemoto
 *
 */
public class PopDesignLogic{
	/**
	 * DTPデザインテーブル共通DAO
	 */
	public PopDesignDao popDesignDao;

	/**
	 * 名前存在チェック
	 * @return
	 */
	public boolean chkDeName(final String chkDeName){

		//引数チェック
		if( GrStr.isBlank(chkDeName)){
			throw new SRuntimeException("Eapp0003");
		}

		//名前で検索
		int ret = this.popDesignDao.selectByName(chkDeName).size();

		if(0==ret){
			return false;
		}else{
			return true;
		}
	}

	/**
	 * デザイン番号存在チェック
	 * @return
	 */
	public boolean chkDeCd(final Integer chkCaCd, final Integer chkDeCd){

		//デザイン番号で検索
			PopDesignDto popDesignDto = this.popDesignDao.selectById(chkCaCd, chkDeCd);

		if( popDesignDto == null ){
			return false;
		}else{
			return true;
		}
	}

}
