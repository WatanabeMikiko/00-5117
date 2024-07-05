/**
 *
 */
package jp.co.groony.hm.logic;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.KounyuServiceDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.KounyuServiceDto;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;



/**
 * 担当営業共通ロジック
 * @author matuda
 *
 */
public class CompanyLogic{
	/**
	 * 担当営業テーブル共通DAO
	 */
	public CompanyDao companyDao;
	/**
	 * 販売促進ユーザーDAO
	 */
	public HansokuUserDao hansokuUserDao;
	/**
	 * 購入アプリサービステーブルDAO
	 */
	public transient KounyuServiceDao kounyuServiceDao;

	/**
	 * システム共通ロジック
	 */
	public transient HmCommonLogic hmCommonLogic;
	/**
	 * 名前存在チェック
	 * @return
	 */
	public boolean chkTaName(final String chkCoSyaMei){

		//引数チェック
		if( GrStr.isBlank(chkCoSyaMei)){
			throw new SRuntimeException("Eapp0003");
		}

		//社名で検索
		int ret = this.companyDao.chkCoSyaMei(chkCoSyaMei).size();

		if(0==ret){
			return false;
		}else{
			return true;
		}
	}

	/**
	 * 存在チェック用ユーザーＩＤ
	 * @return
	 */
	public boolean chkHaUserId(final Integer keyCompanyCd, final String chkHaUserId ){

		//引数チェック
		if( GrStr.isBlank(chkHaUserId)){
			throw new SRuntimeException("Eapp0003");
		}

		if( null == this.hansokuUserDao.selectById(keyCompanyCd, chkHaUserId)){
			return false;
		}else{
			return true;
		}
	}

	/**
	 * ログインＵＲＬ存在チェック
	 * @return
	 */
	public boolean chkCoLoginUrl(final String chkCoLoginUrl){

		//引数チェック
		if( GrStr.isBlank(chkCoLoginUrl)){
			throw new SRuntimeException("Eapp0003");
		}

		//社名で検索
		int ret = this.companyDao.chkCoLoginUrl(chkCoLoginUrl).size();

		if(0==ret){
			return false;
		}else{
			return true;
		}
	}


	/**
	 * アプリ利用会社取得
	 */
	public CompanyDto getCompanyById( final Integer companyCd ){

		return this.companyDao.selectById(companyCd);

	}

	/**
	 * サービスの契約状況を取得
	 * @companyCd	会社コード
	 * @serviceCd	サービスコード
	 * @return true:契約している、false：契約していない
	 */
	public boolean isKeiyakuService(Integer companyCd, String serviceCd) {

		KounyuServiceDto kounyuServiceDto = kounyuServiceDao.selectById(companyCd, serviceCd);

		if (kounyuServiceDto != null) {
			return true;
		}

		return false;
	}

	/**
	 * Pkドメインのメールアドレスを取得
	 * メルマガなどの送信元アドレスとして使用
	 * @param companyCd
	 * @return
	 */
	public String getPkDomainMailAddress(Integer companyCd) {

		String coLoginUrl = companyDao.getCoLoginUrl(companyCd);
		String pkMailDomain = this.hmCommonLogic.getStrParam(null, null, HmConst.PK_MAIL_DOMAIN);
		if (GrStr.isBlank(coLoginUrl) || GrStr.isBlank(pkMailDomain)) {
			return this.hmCommonLogic.getStrParam(null, null, "webmaster.address");
		}

		return coLoginUrl + pkMailDomain;
	}
}
