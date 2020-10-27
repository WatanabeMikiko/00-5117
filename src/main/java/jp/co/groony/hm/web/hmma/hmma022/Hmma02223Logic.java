/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dto.ConsumerKbnDto;
import jp.co.groony.hm.dto.TenpoGroupDto;


/**
 * レコメンド分析（客層別詳細） ロジック
 * @author shimajiri
 *
 */
public class Hmma02223Logic extends Hmma022Logic {

	/**
	 * レコメントDAO
	 */
	public RekomentDao rekomentDao;

	/**
	 *
	 * @param page
	 * @param kubun
	 * @return
	 */
	public List<RekomentDto> getItemList(Hmma02223Page page,List<Integer> tenpoGroupList){
		return this.rekomentDao.selectRank(page.getHansokuUserDto().getCompanyCd(), page.analyzeSta, page.analyzeEnd, 10,null, page.customerKbn,tenpoGroupList.toArray(new Integer[0]),Integer.valueOf(page.schTenpoGroup));
	}

	/**
	 *
	 * @param page
	 * @return
	 */
	public List<RekomentDto> calculate(Hmma02223Page page){

		//選択された店舗グループから親の店舗グループ一覧を取得（商品表示用）
		List<TenpoGroupDto> tgList = page.tenpoGroupLogic.getUpTenpoGroupList(Integer.valueOf(page.schTenpoGroup));

		//取得した店舗グループ一覧から店舗グループNOを取り出しリストにする
		List<Integer> tenpoGroupList = new ArrayList<Integer>();
		for(TenpoGroupDto tgDto:tgList){
			tenpoGroupList.add(tgDto.getTenpoGroupNo());
		}

		//データ取得
		List<RekomentDto> rekoList = this.getItemList(page,tenpoGroupList);

		return rekoList;
	}

	public String search(Hmma02223Page page){

		ConsumerKbnDto consumerKbnDto = consumerKbnDao.selectByConsumerKbnCd(page.getHansokuUserDto().getCompanyCd(), page.customerKbn);

		if(consumerKbnDto == null) return "区分なし";

		return consumerKbnDto.getConsumerKbnName();
	}

}
