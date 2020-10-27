/**
 * 
 */
package jp.co.groony.hm.web.hmmb;

import javax.servlet.http.HttpServletRequest;

import jp.co.groony.hm.HmLogic;

/**
 * 画面ロジッククラスのサブシステム階層スーパークラス
 * [Hmmbサブシステム]
 * @author T.Anzawa
 *
 */
public abstract class HmmbLogic extends HmLogic {

	/**
	 * 携帯 個体識別番号の取得
	 * @param page
	 * @return 個体識別番号
	 */
	public String getMobileSerialNo(final HttpServletRequest request){
		// ユーザエージェント
		String agent = request.getHeader("user-agent");
		// 
		String res = null;
		// docomo
		if( agent.matches( ".*DoCoMo.*" ) )
		{
			try{
				int idx = agent.indexOf( "icc" );

				if( idx < 0 )
				{
					idx = agent.indexOf( "ser" );
				}
	
				if( idx > -1 )
				{
					String[] agents = agent.substring( idx + 3 ).split( "[;/)]" );
					res = agents[0];
				}
				// 個体識別番号が取得できない
				else{
					res = agent;
				}
				
			}catch(Exception e){
				res = agent;
			}
			
		}
		// au
		else if( agent.matches( ".*KDDI.*|.*UP\\.Browser.*" ) )
		{
			res = request.getHeader("X-Up-Subno");
		}
		// j-phone・vodafone・softbank
		else if( agent.matches( ".*J-PHONE.*|.*SoftBank.*|.*Vodafone.*" ) )
		{
			int idx = agent.indexOf( "/SN" );
			String[] agents = agent.substring( idx + 3 ).split( "[ ]" );
			res = agents[0];
		}
		return res;
	}
}
