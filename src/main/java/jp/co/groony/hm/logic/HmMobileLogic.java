/**
 *
 */
package jp.co.groony.hm.logic;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.servlet.http.HttpServletRequest;




/**
 * 携帯用ロジック
 * @author shirokawa
 */
public class HmMobileLogic{
	
	/**
	 * 定数 携帯電話事業者 判別不可
	 */
	public static final String MOBILE_CARRIER_UNKNOWN = "0";
	
	/**
	 * 定数 携帯電話事業者 docomo
	 */
	public static final String MOBILE_CARRIER_DOCOMO = "1";
	
	/**
	 * 定数 携帯電話事業者 au
	 */
	public static final String MOBILE_CARRIER_AU = "2";
	
	/**
	 * 定数 携帯電話事業者 SoftBank
	 */
	public static final String MOBILE_CARRIER_SOFTBANK = "3";
	
	
	/**
	 * 携帯電話事業者判別（ユーザエージェント文字列）
	 * @param userAgent
	 * @return
	 */
	public String getMobileCarrier(final String userAgent){
		// docomo
		if( userAgent.matches( ".*DoCoMo.*" ) ) return MOBILE_CARRIER_DOCOMO;
		// au
		else if( userAgent.matches( ".*KDDI.*|.*UP\\.Browser.*" ) )return MOBILE_CARRIER_AU;
		// j-phone・vodafone・softbank
		else if( userAgent.matches( ".*J-PHONE.*|.*SoftBank.*|.*Vodafone.*" ) )return MOBILE_CARRIER_SOFTBANK;
		//判別不可
		else return MOBILE_CARRIER_UNKNOWN;
	}
	
	/**
	 * 携帯電話事業者判別（リクエスト）
	 * @param userAgent
	 * @return
	 */
	public String getMobileCarrier(final HttpServletRequest request){
		return this.getMobileCarrier(request.getHeader("user-agent"));
	}
	
	/**
	 * 個体識別情報の取得
	 * @param request
	 * @return
	 */
	public String getMobileSerialNo(final HttpServletRequest request){
		String mobileCarrier = this.getMobileCarrier(request);
		if(MOBILE_CARRIER_DOCOMO.equals(mobileCarrier)){
			return this.getDocomoSerialNo(request);
		}
		if(MOBILE_CARRIER_AU.equals(mobileCarrier)){
			return this.getAuSerialNo(request);
		}
		if(MOBILE_CARRIER_SOFTBANK.equals(mobileCarrier)){
			return this.getSoftBankSerialNo(request);
		}
		return null;
	}
	
	/**
	 * 個体識別情報の取得ができなかった時のエラーメッセージ取得
	 * @param request
	 * @return
	 */
	public String getMobileSerialNoErrorMessage(final HttpServletRequest request){
		String mobileCarrier = this.getMobileCarrier(request);
		if(MOBILE_CARRIER_DOCOMO.equals(mobileCarrier)){
			return "Wapp0017";
		}
		if(MOBILE_CARRIER_AU.equals(mobileCarrier)){
			return "Wapp0018";
		}
		if(MOBILE_CARRIER_SOFTBANK.equals(mobileCarrier)){
			return "Wapp0019";
		}
		return "Wapp0020";
	}
	
/*
 * 各会社の個体識別情報の取得
 */
	
	/**
	 * docomoの個体識別情報の取得
	 * @param request
	 * @return
	 */
	private String getDocomoSerialNo(final HttpServletRequest request){
		try{
			// ユーザエージェント
			String userAgent = request.getHeader("user-agent");
			
			Matcher matcherIcc = Pattern.compile("icc[0-9a-zA-Z]+").matcher(userAgent);
			Matcher matcherSer = Pattern.compile("ser[0-9a-zA-Z]+").matcher(userAgent);
			//iccがあった場合、iccの値を返す
			if(matcherIcc.find()){
				return matcherIcc.group().substring(3);
			}
			//serがあった場合、serの値を返す
			else if(matcherSer.find()){
				return matcherSer.group().substring(3);
			}
			// 個体識別番号が取得できない
			else{
				return null;
			}
		}catch(Exception e){
			return null;
		}
	}
	
	/**
	 * auの個体識別情報の取得
	 * @param request
	 * @return
	 */
	private String getAuSerialNo(final HttpServletRequest request){
		try{
			return request.getHeader("X-Up-Subno");
		}catch(Exception e){
			return null;
		}
		
	}
	
	/**
	 * SoftBankの個体識別情報の取得
	 * @param request
	 * @return
	 */
	private String getSoftBankSerialNo(final HttpServletRequest request){
		try{
			// ユーザエージェント
			String userAgent = request.getHeader("user-agent");
			
			Matcher matcherSn = Pattern.compile("SN[0-9a-zA-Z]+").matcher(userAgent);
			//iccがあった場合、iccの値を返す
			if(matcherSn.find()){
				return matcherSn.group().substring(2);
			}
			// 個体識別番号が取得できない
			else{
				return null;
			}
		}catch(Exception e){
			return null;
		}
	}
}
