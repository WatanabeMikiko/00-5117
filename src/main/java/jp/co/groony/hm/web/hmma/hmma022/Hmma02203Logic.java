/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import jp.co.groony.hm.dto.ConsumerKbnDto;
import jp.co.groony.hm.dto.TenpoGroupDto;


/**
 * レコメンド分析 ロジック
 * @author shimajiri
 *
 */
public class Hmma02203Logic extends Hmma022Logic {

	/**
	 * レコメントDAO
	 */
	public RekomentDao rekomentDao;

	/**
	 * 客層別注文ランキングデータの取得
	 * @param page				Hmma02203Pageクラス
	 * @param tenpoGroupList
	 * @param kubun
	 * @return
	 */
	private List<RekomentDto> getItemList(Hmma02203Page page, List<Integer> tenpoGroupList, String kubun){

		Integer cutGdsGoodsNameSize = this.hmCommonLogic.getIntegerParam( null, null, "hmma02203.gdsName.cutsize");
		return this.rekomentDao.selectRank(
				page.getHansokuUserDto().getCompanyCd(), page.analyzeSta, page.analyzeEnd, cutGdsGoodsNameSize,
				page.rankNo, kubun,tenpoGroupList.toArray(new Integer[0]),Integer.valueOf(page.schTenpoGroup));
	}

	/**
	 *
	 * @param page
	 * @return
	 */
	public List<Hmma02203Dto> calculate(Hmma02203Page page){

		//選択された店舗グループから親の店舗グループ一覧を取得（商品表示用）
		List<TenpoGroupDto> tgList = page.tenpoGroupLogic.getUpTenpoGroupList(Integer.valueOf(page.schTenpoGroup));

		//取得した店舗グループ一覧から店舗グループNOを取り出しリストにする
		List<Integer> tenpoGroupList = new ArrayList<Integer>();
		for(TenpoGroupDto tgDto:tgList){
			tenpoGroupList.add(tgDto.getTenpoGroupNo());
		}

		/*データ取得*/
		List<Hmma02203Dto> hmmList = new ArrayList<Hmma02203Dto>();
		// 年代種別を取得する
		List<ConsumerKbnDto> lstConsumerKbn = consumerKbnDao.selectListByCompanyCd(page.getHansokuUserDto().getCompanyCd());

		Map<String, List<Hmma02203ConsumerGoodsDto>> mapConsumerGoods = new TreeMap<String, List<Hmma02203ConsumerGoodsDto>>();

		List<Hmma02203ConsumerGoodsDto> lstGoodsDto = null;
		Hmma02203ConsumerGoodsDto dtoGoods = null;
		for(ConsumerKbnDto consumerKbnDto : lstConsumerKbn) {
			List<RekomentDto> rekoList = this.getItemList(page,tenpoGroupList, consumerKbnDto.getConsumerKbnCd());

			lstGoodsDto = new ArrayList<Hmma02203ConsumerGoodsDto>();
			for(RekomentDto dtoReko : rekoList) {
				dtoGoods = new Hmma02203ConsumerGoodsDto();
				dtoGoods.setConsumerKbnGoodsId(dtoReko.getSadGoodsId());
				dtoGoods.setCostomerKbnGoods(dtoReko.getGdsGoodsName());
				dtoGoods.setCostomerKbnGoodsCut(dtoReko.getGdsGoodsNameDsp());
				lstGoodsDto.add(dtoGoods);
			}
			mapConsumerGoods.put(consumerKbnDto.getConsumerKbnCd(), lstGoodsDto);
		}

		// 横並びにする
		int rowNo = 0;
		boolean exitLoop = false;
		Hmma02203Dto hmma02203Dto = null;
		List<Hmma02203ConsumerGoodsDto> lstConsumerGoodsDto = null;
		Hmma02203ConsumerGoodsDto dtoHmma02203ConsumerGoods = null;
		do {
			List<Boolean> lstEmpty = new ArrayList<Boolean>();
			lstConsumerGoodsDto = new ArrayList<Hmma02203ConsumerGoodsDto>();

			for(ConsumerKbnDto consumerKbnDto : lstConsumerKbn) {
				lstGoodsDto = mapConsumerGoods.get(consumerKbnDto.getConsumerKbnCd());
				if(rowNo < lstGoodsDto.size()) {
					dtoHmma02203ConsumerGoods = lstGoodsDto.get(rowNo);
					lstConsumerGoodsDto.add(dtoHmma02203ConsumerGoods);
					lstEmpty.add(false);
				} else {
					dtoHmma02203ConsumerGoods = new Hmma02203ConsumerGoodsDto();
					lstConsumerGoodsDto.add(dtoHmma02203ConsumerGoods);
					lstEmpty.add(true);
				}
			}

			// すべて空かどうかチェック
			boolean isEmpty = true;
			for(Boolean empty : lstEmpty) {
				if(!empty) {
					isEmpty = false;
					break;
				}
			}

			if(!isEmpty) {
				// 空でないとき行を追加する
				hmma02203Dto = new Hmma02203Dto();
				hmma02203Dto.setRanking(rowNo + 1);
				hmma02203Dto.setConsumerGoodsDtoItems(lstConsumerGoodsDto);
				hmmList.add(hmma02203Dto);
			} else {
				exitLoop = true;
			}
			rowNo++;
		}while(!exitLoop);

		return hmmList;
	}


}
