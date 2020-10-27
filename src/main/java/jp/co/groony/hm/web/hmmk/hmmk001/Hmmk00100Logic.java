/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk001;

import jp.co.groony.hm.dao.KokyakuLoginDao;
import jp.co.groony.hm.dao.KyaMobileInfoDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuLoginDto;
import jp.co.groony.hm.dto.KyaMobileInfoDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.logic.KokyakuLogic;
import jp.co.groony.hm.web.hmmk.HmmkLogic;

import org.seasar.framework.exception.SRuntimeException;



/**
 * モバイル－ログイン画面　ロジック
 *
 * @author fukuie
 *
 */
public class Hmmk00100Logic extends HmmkLogic {

	public KokyakuLoginDao kokyakuLoginDao;

	public KyaMobileInfoDao kyaMobileInfoDao;

	/**
	 * 顧客共通ロジック
	 */
	public transient KokyakuLogic kokyakuLogic;

	/**
	 * オフィスDao
	 */
	public transient OfficeDao officeDao;


	/**
	 * ログイン処理
	 * ※ログインに失敗した場合はメッセージ例外を返却します。
	 *  SRuntimeException("Wapp0005") : ログインID未登録
	 *  SRuntimeException("Wapp0006") : パスワードが異なる
	 * @return
	 * 	HansokuUserDto : ログインユーザ情報
	 */
	public KokyakuLoginDto loginProc(Integer companyCd, Integer kokyakuCd, String passward) {

		//会社コード・顧客コードチェック
		if(null == companyCd || null == kokyakuCd){
			throw new SRuntimeException("Eapp4011");
		}
		//パスワード入力必須チェック
		if(null == passward){
			throw new SRuntimeException("Wapp0009");
		}

		//ログインIDでユーザ取得
		KokyakuLoginDto koDto = this.kokyakuLoginDao.selectByCoKyaNo(companyCd, kokyakuCd);

		if(null == koDto){
			//ログインID未登録
    		throw new SRuntimeException("Wapp0005");
		}else{
			//ログインID・パスワードでユーザ取得
			koDto = this.kokyakuLoginDao.selectByCoKyaPass(companyCd, kokyakuCd, passward);
			if(null == koDto){
				//パスワードが異なる
	    		throw new SRuntimeException("Wapp0006");
			}
		}

		return koDto;
	}

//	/**
//	 * ユーザエージェントの取得
//	 * @author shimajiri
//	 * @param page
//	 * @return 製造番号
//	 */
//	public String getUserAgent(Hmmk00100Page page){
//		// ユーザエージェント
//		String agent = page.request.getHeader("user-agent");
//		// 製造番号
//		String res = null;
//		// docomo
//		if( agent.matches( ".*DoCoMo.*" ) )
//		{
//			int idx = agent.indexOf( "icc" );
//
//			if( idx < 0 )
//			{
//				idx = agent.indexOf( "ser" );
//			}
//
//			if( idx > -1 )
//			{
//				String[] agents = agent.substring( idx + 3 ).split( "[;/)]" );
//				res = agents[0];
//			}
//		}
//		// au
//		else if( agent.matches( ".*KDDI.*|.*UP\\.Browser.*" ) )
//		{
//			res = page.request.getHeader("X-Up-Subno");
//		}
//		// j-phone・vodafone・softbank
//		else if( agent.matches( ".*J-PHONE.*|.*SoftBank.*|.*Vodafone.*" ) )
//		{
//			int idx = agent.indexOf( "/SN" );
//			String[] agents = agent.substring( idx + 3 ).split( "[ ]" );
//			res = agents[0];
//		}
//		return res;
//	}

	/**
	 * ログインユーザモバイル情報
	 * @author fukuie
	 * @param companyCd
	 * @param kmiMobileNo
	 * @return HuMobileInfoDto
	 */
	public KyaMobileInfoDto getKyaMobileInfoDto(final Integer companyCd ,final Integer kokyakuCd){
		//
		return this.kyaMobileInfoDao.selectByCompanyCdKokyakuCd(companyCd, kokyakuCd);
	}

	/**
	 * 顧客に対応する店舗情報の取得
	 * @author m.kayahara
	 * @param companyCd 会社コード
	 * @param kokyakuCd 顧客コード
	 * @return OfficeDto オフィスDto
	 */
	public OfficeDto getKokyakuOfficeDto( final Integer companyCd ,final Integer kokyakuCd){
		KokyakuDto kDto = this.kokyakuLogic.selectById(companyCd, kokyakuCd);
		if( kDto == null || kDto.getKyaMyTenpo() == null) {
			return null;
		}
		return officeDao.selectByCompanyCdOfficeCd( companyCd , kDto.getKyaMyTenpo());
	}
}
