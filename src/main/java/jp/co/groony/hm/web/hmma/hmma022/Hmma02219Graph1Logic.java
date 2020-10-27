/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.SalesSKey;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.SalesTrendTotalDto;

/**
 * 一人当たり単価 グラフ
 * @author ootsubo
 *
 */
public class Hmma02219Graph1Logic extends Hmma022Logic {

	/**
	 * 売上集計一覧
	 */
	public SalesTrendTotalExpDao salesTrendTotalExpDao;

	/**
	 * 指定期間の一人当たり単価情報取得
	 *
	 */
	public List<SalesTrendTotalDto> getSalesAdd( final SalesSKey sKey ,String[] condition,String customer) {

		//売上集計リスト取得
		return this.salesTrendTotalExpDao.selectSrFirstHeadCount(sKey, condition,customer);

	}

	/**
	 * 売上集計平均値取得
	 * @param skey
	 * @return
	 */
	public Float getAvg( final SalesSKey sKey ,String[] condition,String customer){
		//売上集計平均値取得
		return this.salesTrendTotalExpDao.selectSrFirstHeadCountAvg(sKey, condition,customer);

	}

	public String[] getList(String costomerKbn){
		if(costomerKbn == null){
			return null;
		}

		// 顧客区分リストの作成
		List<String> res = new ArrayList<String>();
		// DBから取得
		List<FormListDto> hanyouList = this.hmCommonLogic.getFormList(null, HmConst.HCD_CONSUMER_KBN);
		for(FormListDto dto: hanyouList){
			if(costomerKbn.equals("1")){
				if(dto.getLabel().indexOf("男性") > -1){
					res.add(dto.getValue());
				}
			}
			if(costomerKbn.equals("2")){
				if(dto.getLabel().indexOf("女性") > -1){
					res.add(dto.getValue());
				}
			}
			if(costomerKbn.equals("9")){
				if(dto.getLabel().indexOf("男性") > -1 || dto.getLabel().indexOf("女性") > -1){
					res.add(dto.getValue());
				}
			}
		}
		// 変換
		return (String[])res.toArray(new String[0]);

	}

}
