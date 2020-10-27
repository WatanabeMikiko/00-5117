/**
 * 
 */
package jp.co.groony.hm.web.hmmn.hmmn000;


import jp.co.groony.hm.dao.TantouEigyouDao;
import jp.co.groony.hm.dto.TantouEigyouDto;
import jp.co.groony.hm.web.hmmn.HmmnLogic;

import org.seasar.framework.exception.SRuntimeException;

/**
 * HMMAログイン画面ロジック
 * @author T.Anzawa
 *
 */
public class Hmmn00000Logic extends HmmnLogic {
	
	/**
	 * 共通DAO
	 */
	public TantouEigyouDao tantouEigyouDao;

	/**
	 * ログイン処理
	 * ※ログインに失敗した場合はメッセージ例外を返却します。
	 *  SRuntimeException("Wapp0005") : ログインID未登録
	 *  SRuntimeException("Wapp0006") : パスワードが異なる
	 * @return 
	 * 	TantouEigyouDto : ログインユーザ情報
	 */
	public TantouEigyouDto loginProc(String loginId, String passward) {

		//ログインIDでユーザ取得
		TantouEigyouDto teDto = this.tantouEigyouDao.selectById(loginId);
		if(null == teDto){
			//ログインID未登録
    		throw new SRuntimeException("Wapp0005");
		}else{
			//ログインID・パスワードでユーザ取得
			teDto = this.tantouEigyouDao.selectByIdPass(loginId, passward);
			if(null == teDto){
				//パスワードが異なる
	    		throw new SRuntimeException("Wapp0006");
			}	
		}
		
		return teDto;
	}
	
	
}
