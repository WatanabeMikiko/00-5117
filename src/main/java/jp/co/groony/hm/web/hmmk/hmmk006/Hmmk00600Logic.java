/**
 * 
 */
package jp.co.groony.hm.web.hmmk.hmmk006;

import jp.co.groony.hm.dao.KyaMobileInfoDao;
import jp.co.groony.hm.dto.KyaMobileInfoDto;
import jp.co.groony.hm.web.hmmk.HmmkLogic;
import jp.co.groony.util.GrDate;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;



/**
 * モバイル-　簡単ログイン設定　ロジック
 * @author fukuie
 *
 */
public class Hmmk00600Logic extends HmmkLogic {
	
	/**
	 * ログインユーザモバイル情報
	 * @author shimajiri
	 */
	public KyaMobileInfoDao kyaMobileInfoDao;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	
	/**
	 * 簡単ログイン設定登録あるなし判断
	 * @author shimajiri
	 * @param haUserId
	 * @param companyCd
	 * @return
	 */
	public boolean simpleLoginFlg(final Integer kokyakuCd){

		// 簡単ログイン設定取得
		KyaMobileInfoDto dto =
			this.kyaMobileInfoDao.selectById(kokyakuCd);
		// 
		if(dto != null){
			// 
			return false;
		}else{
			// 
			return true;
		}
	}
	
	/**
	 * 登録
	 * @author shimajiri
	 * @param page
	 */
	public void insMobNo(Integer compnayCd, Integer kokyakuCd,String mobileNo){
		
		KyaMobileInfoDto dto = new KyaMobileInfoDto();
		// DTOにセット
		dto.setCompanyCd(compnayCd);
		dto.setKokyakuCd(kokyakuCd);
		dto.setKmiMobileNo(mobileNo);
		dto.setRegUser(kokyakuCd.toString());
		dto.setRegDate(GrDate.getSysTimestamp());
		dto.setUpdUser(kokyakuCd.toString());
		dto.setTimestamp(GrDate.getSysTimestamp());

		try{
			// 登録
			this.kyaMobileInfoDao.insert(dto);
		}catch(NotSingleRowUpdatedRuntimeException e){
			// 排他エラー
			throw new SRuntimeException("Wapp0001"); 
		}

	}
//	/**
//	 * ユーザエージェントの取得
//	 * @author shimajiri
//	 * @param page
//	 * @return ユーザエージェント番号
//	 */
//	public String getUserAgent(Hmmk00600Page page){
//		// ユーザエージェント
//		String agent = page.request.getHeader("user-agent");
//		// 
//		String res = null;
//		// docomo
//		if( agent.matches( ".*DoCoMo.*" ) )
//		{
//			try{
//				int idx = agent.indexOf( "icc" );
//
//				if( idx < 0 )
//				{
//					idx = agent.indexOf( "ser" );
//				}
//	
//				if( idx > -1 )
//				{
//					String[] agents = agent.substring( idx + 3 ).split( "[;/)]" );
//					res = agents[0];
//				}
//				// 個体識別番号が取得できない
//				else{
//					res = agent;
//				}
//				
//			}catch(Exception e){
//				res = agent;
//			}
//			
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
	 * 削除
	 * @author shimajiri
	 * @param page
	 */
	public void delMobNo(Integer kokyakuCd){

		KyaMobileInfoDto dto = new KyaMobileInfoDto();
		// 販促ユーザIDで取得
		dto = this.kyaMobileInfoDao.selectById(kokyakuCd);
		if(dto != null){
			try{
			// 削除
				this.kyaMobileInfoDao.delete(dto);
			}catch(NotSingleRowUpdatedRuntimeException e){
				// 排他エラー
				throw new SRuntimeException("Wapp0001");
			}
		}
	}
	
}
