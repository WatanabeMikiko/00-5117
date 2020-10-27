/**
 *
 */
package jp.co.groony.hm.web.hmmb.hmmb000;


import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.HuMobileInfoDao;
import jp.co.groony.hm.dao.RolePageMappingDao;
import jp.co.groony.hm.dao.UserConnectionDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.HuMobileInfoDto;
import jp.co.groony.hm.dto.RolePageMappingDto;
import jp.co.groony.hm.dto.UserConnectionDto;
import jp.co.groony.hm.web.hmmb.HmmbLogic;
import jp.co.groony.hm.web.hmmb.logic.HmmbCommonLogic;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;

/**
 * HMMBログイン画面ロジック
 * @author shimajiri
 *
 */
public class Hmmb00000Logic extends HmmbLogic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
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
	 * ログインユーザモバイル情報
	 * @author shimajiri
	 */
	public HuMobileInfoDao huMobileInfoDao;
	/**
	 * HMMBシステム共通ロジック
	 */
	public transient HmmbCommonLogic hmmbCommonLogic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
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

			if(this.hmmbCommonLogic.isPassValidError(huDto)){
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
	 * ログインユーザモバイル情報
	 * @author shimajiri
	 * @param companyCd
	 * @param haUserId
	 * @return HuMobileInfoDto
	 */
	public HuMobileInfoDto getHuMobileInfoDto(final String hmiMobileNo){
		//
		return this.huMobileInfoDao.selectByHmiMobileNo( hmiMobileNo );
	}
	/**
	 * ユーザ情報識別cookieの文字列が変更されているかどうかを判定する。
	 * @return
	 * true:更新されている
	 * false：更新されていない
	 */
	public boolean chkChangeCookieInfo( final Integer companyCd, final String haUserId, final String newStr ) {

		if (!hmCommonLogic.isReadOnlySite()) {
			HansokuUserDto hansokuUserDto =
				this.hansokuUserDao.selectById( companyCd, haUserId );

			if( null == hansokuUserDto ) {
				return false;
			}

			if( true == GrStr.isBlank( hansokuUserDto.getHaLoginInfoCookieStr() )
					&& true == GrStr.isBlank( newStr ) ) {
				// 新旧共に空の場合は更新しない。
				return false;
			} else if( true == GrStr.isBlank( hansokuUserDto.getHaLoginInfoCookieStr() )
					&& false == GrStr.isBlank( newStr ) ) {
				return true;
			} else if( false == GrStr.isBlank( hansokuUserDto.getHaLoginInfoCookieStr() )
					&& true == GrStr.isBlank( newStr ) ) {
				return true;
			} else if( false == hansokuUserDto.getHaLoginInfoCookieStr().equals( newStr ) ) {
				return true;
			} else {
				return false;
			}
		} else {
			UserConnectionDto userConnectionDao = this.userConnectionDao.selectByCookieSaveInfo( companyCd, haUserId );
			if( null == userConnectionDao ) {
				return false;
			}
			if( true == GrStr.isBlank( userConnectionDao.getHaLoginInfoCookieStr() )
					&& true == GrStr.isBlank( newStr ) ) {
				// 新旧共に空の場合は更新しない。
				return false;
			} else if( true == GrStr.isBlank( userConnectionDao.getHaLoginInfoCookieStr() )
					&& false == GrStr.isBlank( newStr ) ) {
				return true;
			} else if( false == GrStr.isBlank( userConnectionDao.getHaLoginInfoCookieStr() )
					&& true == GrStr.isBlank( newStr ) ) {
				return true;
			} else if( false == userConnectionDao.getHaLoginInfoCookieStr().equals( newStr ) ) {
				return true;
			} else {
				return false;
			}
		}
	}
	/**
	 * 会社キーによる会社コードの取得
	 * @return
	 */
	public Integer getCompanyCdByCompanyKey( final String companyKey ) {

		return this.companyDao.selectCompanyCdByCompanyKey( companyKey );
	}

}
