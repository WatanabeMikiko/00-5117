/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma000;


import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.RolePageMappingDao;
import jp.co.groony.hm.dao.UserConnectionDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.RolePageMappingDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;
import jp.co.groony.hm.web.hmma.logic.HmmaCommonLogic;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;

/**
 * HMMAログイン画面ロジック
 * @author T.Anzawa
 *
 */
public class Hmma00001Logic extends HmmaLogic {

	/**
	 * 共通DAO
	 */
	public HansokuUserDao hansokuUserDao;

	/**
	 * 共通DAO
	 */
	public UserConnectionDao userConnectionDao;

	/**
	 * 共通DAO
	 */
	public CompanyDao companyDao;

	/**
	 * 初期表示画面DAO
	 */
	public RolePageMappingDao rolePageMappingDao;

	/**
	 * HMMAシステム共通ロジック
	 */
	public transient HmmaCommonLogic hmmaCommonLogic;

	/**
	 * ログイン処理
	 * ※ログインに失敗した場合はメッセージ例外を返却します。
	 *  SRuntimeException("Wapp0005") : ログインID未登録
	 *  SRuntimeException("Wapp0006") : パスワードが異なる
	 * @return
	 * 	HansokuUserDto : ログインユーザ情報
	 */
	public HansokuUserDto loginProc(Integer companyCd, String loginId, String passward) {

		//ログインIDでユーザ取得
		HansokuUserDto huDto = this.hansokuUserDao.selectById(companyCd, loginId);
		if(null == huDto){
			//ログインID未登録
    		throw new SRuntimeException("Wapp0005");
		}else{
			//ログインID・パスワードでユーザ取得
			huDto = this.hansokuUserDao.selectByIdPass(companyCd, loginId, passward);
			if(null == huDto){
				//パスワードが異なる
	    		throw new SRuntimeException("Wapp0006");
			}
		}

		//一般ユーザでパスワード有効期限区分=「強制」の場合、パスワード有効期限をチェックする
		CompanyDto coDto = this.companyDao.selectById(companyCd);
		if(HmConst.USER_ROLE_NORMAL.equals(huDto.getRoleKbn()) &&
			HmConst.PV_PERIODKBN_ENFORCE.equals(coDto.getCoPassvalidPeriodKbn())){

			if(this.hmmaCommonLogic.isPassValidError(huDto)){
				//パスワード有効期限が切れている
	    		throw new SRuntimeException("Wapp0011");
			}
		}

		//ユーザ同時アクセス可能数の取得
		huDto.setAppAcount(coDto.getCoAppAccunt());

		return huDto;
	}

	/**
	 * 権限のある最少の画面IDを取得
	 * @param HUserId
	 * @param companyCd
	 * @return
	 */
	public RolePageMappingDto getDefaultUserPage(String HUserId, Integer companyCd) {

		return rolePageMappingDao.selectDefaultUserPage(HUserId, companyCd);

	}

	/**
	 * 指定したIDとパスワードに該当するユーザの存在有無を返す
	 * @param companyCd
	 * @param loginId
	 * @param passward
	 * @return
	 */
	public boolean isExistHaUser( Integer companyCd, String loginId, String password ) {

		HansokuUserDto huDto = this.hansokuUserDao.selectByIdPass( companyCd, loginId, password );

		if( null == huDto ) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * ログイン情報保存cookie内文字列による販促ユーザ検索
	 * @param randomStr
	 * @return
	 */
	public HansokuUserDto getAutoLoginHaUser( final String randomStr ) {

		return this.hansokuUserDao.selectByCookieSaveInfo( randomStr );
	}

	/**
	 * 販促ユーザTBL ログイン情報保存cookie内文字列を更新する
	 * @param randomStr
	 * @return
	 */
	public int updateHaUserAutoLoginData( final String newStr, final String oldStr ) {

		if( true == GrStr.isBlank( oldStr ) ) {
			return 0;
		}

		if (hmCommonLogic.isReadOnlySite()) {
			return this.userConnectionDao.updateCookieSaveInfoByRandStrReadOnly( newStr, oldStr );
		} else {
			return this.hansokuUserDao.updateCookieSaveInfoByRandStr( newStr, oldStr );
		}
	}
}
