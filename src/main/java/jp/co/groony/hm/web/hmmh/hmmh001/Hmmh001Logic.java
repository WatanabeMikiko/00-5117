/**
 * 
 */
package jp.co.groony.hm.web.hmmh.hmmh001;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import jp.co.groony.hm.dto.OrderFormDetailsDto;
import jp.co.groony.hm.web.hmmh.HmmhLogic;

/**
 * 注文入力のスーパークラス
 * @author kakuta
 *
 */
public class Hmmh001Logic extends HmmhLogic {
	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/

	/**
	 * 注文内容を注文明細に設定
	 */
	public String setOrderFormString(List<OrderFormDetailsDto> orderFormDetailsList) {
		
		String orderFormString = "";
		
		if (orderFormDetailsList == null) {
			orderFormDetailsList =  new ArrayList<OrderFormDetailsDto>();
		}
		
		for (OrderFormDetailsDto ofdDto : orderFormDetailsList) {
			
			//注文済の場合は追加しない。
			if (Boolean.TRUE.equals(ofdDto.getPreOrderFlag())) {
				continue;
			}
			
			if (orderFormString.length() > 0) {
				orderFormString += ",";
			}
			orderFormString += 
				ofdDto.getGoodsId() + ":" + ofdDto.getGoodsName() + ":" + ofdDto.getAmount();
		}		
		
		return orderFormString;
	}
	
	/**
	 * 注文商品文字列を注文明細に設定
	 */
	public List<OrderFormDetailsDto> setOrderFormDetailsList(
			List<OrderFormDetailsDto> orderFormDetailsList, String orderFormString) {
		
		if (orderFormDetailsList == null) {
			orderFormDetailsList = new ArrayList<OrderFormDetailsDto>();
		}
		
		if (orderFormString == null || orderFormString.length() == 0) {
			return orderFormDetailsList;			
		}
		
		String[] ofsArr = orderFormString.split(",");
		List<List<String>> ofsList = new ArrayList<List<String>>();
		
		for (String ofs : ofsArr) {
			List<String> ofsl = Arrays.asList(ofs.split(":"));
			ofsList.add(ofsl);
		}
		
		for (List<String> ofsl: ofsList) {				
			
			Boolean matchFlg = Boolean.FALSE;
			for (OrderFormDetailsDto ofdDto : orderFormDetailsList) {
				
				//注文済み商品は飛ばす。
				if (Boolean.TRUE.equals(ofdDto.getPreOrderFlag())) {
					continue;
				}
				
				if (ofdDto.getGoodsId().equals(ofsl.get(0))) {
					ofdDto.setAmount(Integer.parseInt(ofsl.get(2)));
					matchFlg = Boolean.TRUE;
					break;
				}
			}
			
			//新規注文明細
			if (matchFlg.equals(Boolean.FALSE)) {
				OrderFormDetailsDto ofdDto = new OrderFormDetailsDto();
				ofdDto.setGoodsId(ofsl.get(0));
				ofdDto.setGoodsName(ofsl.get(1));
				ofdDto.setAmount(Integer.parseInt(ofsl.get(2)));
				orderFormDetailsList.add(ofdDto);
			}
		} 
		
		return orderFormDetailsList;
	}		
}
