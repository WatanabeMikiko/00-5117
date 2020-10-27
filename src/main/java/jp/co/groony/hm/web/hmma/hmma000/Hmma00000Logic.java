/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma000;


import java.io.IOException;
import java.net.URLDecoder;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.List;

import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.RolePageMappingDao;
import jp.co.groony.hm.dao.ServiceDao;
import jp.co.groony.hm.dao.UserConnectionDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.RolePageMappingDto;
import jp.co.groony.hm.dto.ServiceDto;
import jp.co.groony.hm.dto.UserConnectionDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;
import jp.co.groony.hm.web.hmma.logic.HmmaCommonLogic;
import jp.co.groony.util.GrBase64;
import jp.co.groony.util.GrDes;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;

/**
 * HMMAログイン画面ロジック
 * @author T.Anzawa
 *
 */
public class Hmma00000Logic extends HmmaLogic {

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
	 * サービスDAO
	 */
	public ServiceDao serviceDao;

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
	 * @throws IOException
	 * @throws IllegalBlockSizeException
	 * @throws NoSuchPaddingException
	 * @throws NoSuchAlgorithmException
	 * @throws InvalidKeyException
	 */
	public HansokuUserDto loginProc(Integer companyCd, String loginId, String passward)
	throws BadPaddingException, InvalidKeyException, NoSuchAlgorithmException, NoSuchPaddingException, IllegalBlockSizeException, IOException {
		//ログインIDでユーザ取得
		HansokuUserDto huDto = this.hansokuUserDao.selectById(companyCd, loginId);
		if(null == huDto){
			//ログインID未登録
    		throw new SRuntimeException("Wapp0005");
		}else{
			//ログインID・パスワードでユーザ取得
			huDto = this.hansokuUserDao.selectByIdPass(companyCd, loginId, passward);
			if(null == huDto){
//				//2010/11/25 ikemoto パスワードが暗号化されている場合、複合化して再取得
//				try {
//    				String key = GrDes.createKey(this.hmCommonLogic.getStrParam(null, null, "des.seed.key.login.password"));
//    				byte[] decryptBytes = GrDes.decrypt(passward.getBytes(), key);
//    				String decryptPass = new String(decryptBytes);
//        			huDto = this.hansokuUserDao.selectByIdPass(companyCd, loginId, decryptPass);
//        			if(null == huDto){
//        				throw new SRuntimeException("Wapp0006");
//        			}
//				} catch (Exception e) {
//       				throw new SRuntimeException("Wapp0006");
//				}
				//2010/12/10 shirokawa Base64とURLエンコードを使用して文字列データとして暗号化パスワードを受け取れるように変更
				String decryptPass = null;
				try {
					String key = GrDes.createKey(this.hmCommonLogic.getStrParam(null, null, "des.seed.key.login.password"));
					byte[] decryptBytes = GrDes.decrypt(GrBase64.decryptBASE64(URLDecoder.decode(passward,"utf-8")), key);
					decryptPass = new String(decryptBytes);
					huDto = this.hansokuUserDao.selectByIdPass(companyCd, loginId, decryptPass);
					if(null == huDto){
						throw new SRuntimeException("Wapp0006");
					}
				} catch (Exception e1) {
					//ローカルテスト環境対策
					//ローカルで動かすとURLデコード済みの値が入ってくるため失敗したらもう一度、URLデコードしないで設定する
					try{
						String key = GrDes.createKey(this.hmCommonLogic.getStrParam(null, null, "des.seed.key.login.password"));
						byte[] decryptBytes = GrDes.decrypt(GrBase64.decryptBASE64(passward), key);
						decryptPass = new String(decryptBytes);
						huDto = this.hansokuUserDao.selectByIdPass(companyCd, loginId, decryptPass);
						if(null == huDto){
							throw new SRuntimeException("Wapp0006");
						}
					}catch(Exception e2){
						throw new SRuntimeException("Wapp0006");
					}
				}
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

		// 会社別ログインURI
		huDto.setCompanyKey( coDto.getCoLoginUrl() );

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
	public int updateHaUserAutoLoginData( final HansokuUserDto hansokuUserDto, final String newStr, final String oldStr ) {

		if( true == GrStr.isBlank( oldStr ) ) {
			return 0;
		}

		boolean updFlg =
	    	this.chkChangeCookieInfo(
	    			hansokuUserDto.getCompanyCd(),
	    			hansokuUserDto.getHaUserId(),
	    			newStr);
	    if( true == updFlg ) {
	    	if (!hmCommonLogic.isReadOnlySite()) {
	    		return this.hansokuUserDao.updateCookieSaveInfoByRandStr( newStr, oldStr );
	    	} else {
	    		return this.userConnectionDao.updateCookieSaveInfoByRandStrReadOnly( newStr, oldStr );
	    	}
	    } else {
	    	return 0;
	    }
	}

	/**
	 * ログインロックフラグを更新
	 * @param companyCd
	 * @param loginId
	 */
	public void updateLoginLock( final Integer companyCd, final String loginId, final boolean flg) {

		this.hansokuUserDao.updateHaLoginLockFlg( companyCd, loginId, flg );
	}

	/**
	 * 責任者ユーザの情報を取得する
	 * @param companyCd
	 * @return ユーザDTO
	 */
	public HansokuUserDto getAdminUserDto( final Integer companyCd) {

		return this.hansokuUserDao.selectAdminUser( companyCd );
	}

	/**
	 * ユーザの情報を取得する
	 * @param companyCd
	 * @param loginId
	 * @return ユーザDTO
	 */
	public HansokuUserDto getUserDto( final Integer companyCd, final String loginId) {

		//ログインIDでユーザ取得
		return this.hansokuUserDao.selectById(companyCd, loginId);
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

	/**
	 * 最初にヒットした権限をもつ画面
	 * @param companyCd
	 * @param hUserId
	 */
	public ServiceDto getInitService(Integer companyCd, String hUserId) {


		final List<ServiceDto> srvList = serviceDao.selectInitService(hUserId, companyCd);
		if (srvList == null || srvList.size() == 0) {
			return null;
		}

		return srvList.get(0);

	}
}
