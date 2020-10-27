/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.dao.GoodsGroupDao;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.GoodsGroupExpDto;



/**
 * 商品グループ別購買層分析 ロジック
 * @author shirokawa
 *
 */
public class Hmma02226Logic extends Hmma022Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 商品グループ別（商品別）購買層分析Dao
	 */
	public GoodsGroupConsumerAnalyzeDao goodsGroupConsumerAnalyzeDao;

	/**
	 * 商品グループDAO
	 */
	public GoodsGroupDao goodsGroupDao;

	/**
	 * 商品グループ 拡張DAO
	 */
	public GoodsGroupExpDao goodsGroupExpDao;

	/**
	 * ソート　売上合計　昇順
	 */
	public final String SORT_GGCA_TOTAL_ASC = "SORT_GGCA_TOTAL_ASC";

	/**
	 * ソート　売上合計　降順
	 */
	public final String SORT_GGCA_TOTAL_DESC = "SORT_GGCA_TOTAL_DESC";

	// 2018/7/24 追加
	/**
	 * ソート　売上合計　昇順
	 */
	public final String SORT_GGCA_AMOUNT_TOTAL_ASC = "SORT_GGCA_AMOUNT_TOTAL_ASC";

	// 2018/7/24 追加
	/**
	 * ソート　売上合計　降順
	 */
	public final String SORT_GGCA_AMOUNT_TOTAL_DESC = "SORT_GGCA_AMOUNT_TOTAL_DESC";

	/**
	 * ソート　消費者種別（表示順）　昇順
	 */
	public final String SORT_GGCA_DISP_ORDER_ASC = "SORT_GGCA_DISP_ORDER_ASC";

	/**
	 * ソート　消費者種別（表示順）　降順
	 */
	public final String SORT_GGCA_DISP_ORDER_DESC = "SORT_GGCA_DISP_ORDER_DESC";

	/**
	 * ソート　商品別売上　昇順
	 */
	public final String SORT_GGCA_GOODS_GROUP_TOTAL_ASC = "SORT_GGCA_GOODS_GROUP_TOTAL_ASC";

	/**
	 * ソート　商品別売上　降順
	 */
	public final String SORT_GGCA_GOODS_GROUP_TOTAL_DESC = "SORT_GGCA_GOODS_GROUP_TOTAL_DESC";

	// 2018/7/18 追加
	/**
	 * ソート　商品別売上数量　昇順
	 */
	public final String SORT_GGCA_GOODS_GROUP_AMOUNT_TOTAL_ASC = "SORT_GGCA_GOODS_GROUP_AMOUNT_TOTAL_ASC";

	// 2018/7/18 追加
	/**
	 * ソート　商品別売上数量　降順
	 */
	public final String SORT_GGCA_GOODS_GROUP_AMOUNT_TOTAL_DESC = "SORT_GGCA_GOODS_GROUP_AMOUNT_TOTAL_DESC";


/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 商品グループ取得
	 */
	public List<GoodsGroupDto> selectGoodsGroup(Integer companyCd, Integer officeCd){
		return this.goodsGroupDao.selectByOfficeCd2(companyCd, officeCd, null);
	}

	/**
	 * 商品グループ別購買層分析表取得
	 */
	public List<GoodsGroupConsumerAnalyzeDto> selectGoodsGroupConsumerAnalyze(Integer companyCd,Integer officeCd,Timestamp staTime,Timestamp endTime,List<GoodsGroupDto> ggItems) throws Exception{

		//商品グループ別購買層分析表取得
		List<GoodsGroupConsumerAnalyzeDto> ggcaItems = this.goodsGroupConsumerAnalyzeDao.selectGoodsGroupConsumerAnalyze(companyCd,officeCd,staTime,endTime);

		//商品グループ別売上取得
		List<GoodsGroupExpDto> ggeItems = this.goodsGroupExpDao.selectGoodsGroupConsumerAnalyze(companyCd,officeCd,staTime,endTime);

		//商品グループ別売上インデックス
		int ggeItemsIndex = 0;

		//商品グループ別購買層分析表のリストに商品グループ別売上を設定
		for(GoodsGroupConsumerAnalyzeDto ggcaDto : ggcaItems){
			// 2018/7/16 変更
			// List<Integer> ggcaGoodsGroupTotalItems = new ArrayList<Integer>();
			List<GoodsGroupConsumerAnalyzeInternalDto> ggcaGoodsGroupConsumerAnalyzeInternalDtoList = new ArrayList<GoodsGroupConsumerAnalyzeInternalDto>();

			for(GoodsGroupDto ggDto : ggItems){
				if(this.compareString(ggcaDto.getGgcaConsumerKbn(),ggeItems.get(ggeItemsIndex).getGgeConsumerKbn())
						&& ggDto.getGoodsGroup().equals(ggeItems.get(ggeItemsIndex).getGoodsGroup()) ) {
					// 2018/7/16 変更
					// ggcaGoodsGroupTotalItems.add(ggeItems.get(ggeItemsIndex).getGgeSalTotal());
					GoodsGroupConsumerAnalyzeInternalDto ggcaGoodsGroupConsumerAnalyzeInternalDto = new GoodsGroupConsumerAnalyzeInternalDto();
					ggcaGoodsGroupConsumerAnalyzeInternalDto.setGgcaGoodsGroupTotal(ggeItems.get(ggeItemsIndex).getGgeSalTotal());
					ggcaGoodsGroupConsumerAnalyzeInternalDto.setGgcaGoodsGroupAmountTotal(ggeItems.get(ggeItemsIndex).getGgeSalAmountTotal());
					ggcaGoodsGroupConsumerAnalyzeInternalDtoList.add(ggcaGoodsGroupConsumerAnalyzeInternalDto);
					ggeItemsIndex++;
				}else{
					//エラー
					throw new SRuntimeException("Eapp0001");
				}
			}
			// 2018/7/16 変更
			// ggcaDto.setGgcaGoodsGroupTotalItems(ggcaGoodsGroupTotalItems);
			ggcaDto.setGgcaGoodsGroupTotalItems(ggcaGoodsGroupConsumerAnalyzeInternalDtoList);
		}

		return ggcaItems;
	}

	/**
	 * 商品グループ別購買層分析表合計行取得
	 */
	public GoodsGroupConsumerAnalyzeDto selectTotalGoodsGroupConsumerAnalyze(Integer companyCd,Integer officeCd,Timestamp staTime,Timestamp endTime,List<GoodsGroupDto> ggItems) throws Exception{

		//商品グループ別購買層分析表合計行取得
		GoodsGroupConsumerAnalyzeDto totalGgcaDto = this.goodsGroupConsumerAnalyzeDao.selectTotalGoodsGroupConsumerAnalyze(companyCd,officeCd,staTime,endTime);

		//商品グループ別売上取得
		List<GoodsGroupExpDto> ggeItems = this.goodsGroupExpDao.selectTotalGoodsGroupConsumerAnalyze(companyCd,officeCd,staTime,endTime);
		//商品グループ別売上インデックス
		int ggeItemsIndex = 0;

		//商品グループ別購買層分析表合計行に商品グループ別売上を設定
		// 2018/7/16 変更
		// List<Integer> ggcaGoodsGroupTotalItems = new ArrayList<Integer>();
		List<GoodsGroupConsumerAnalyzeInternalDto> ggcaGoodsGroupConsumerAnalyzeInternalDtoList = new ArrayList<GoodsGroupConsumerAnalyzeInternalDto>();

		for(GoodsGroupDto ggDto : ggItems){
			if(ggDto.getGoodsGroup().equals(ggeItems.get(ggeItemsIndex).getGoodsGroup()) ) {
				// 2018/7/16 変更
				// ggcaGoodsGroupTotalItems.add(ggeItems.get(ggeItemsIndex).getGgeSalTotal());
				GoodsGroupConsumerAnalyzeInternalDto ggcaGoodsGroupConsumerAnalyzeInternalDto = new GoodsGroupConsumerAnalyzeInternalDto();
				ggcaGoodsGroupConsumerAnalyzeInternalDto.setGgcaGoodsGroupTotal(ggeItems.get(ggeItemsIndex).getGgeSalTotal());
				ggcaGoodsGroupConsumerAnalyzeInternalDto.setGgcaGoodsGroupAmountTotal(ggeItems.get(ggeItemsIndex).getGgeSalAmountTotal());
				ggcaGoodsGroupConsumerAnalyzeInternalDtoList.add(ggcaGoodsGroupConsumerAnalyzeInternalDto);

				ggeItemsIndex++;
			}else{
				//エラー
				throw new SRuntimeException("Eapp0001");
			}
		}
		// 2018/7/16 変更
		// totalGgcaDto.setGgcaGoodsGroupTotalItems(ggcaGoodsGroupTotalItems);
		totalGgcaDto.setGgcaGoodsGroupTotalItems(ggcaGoodsGroupConsumerAnalyzeInternalDtoList);

		return totalGgcaDto;
	}

	/**
	 * 文字列比較
	 */
	public boolean compareString (String val1, String val2){

		try{
			if(val1.equals(val2)){
				return true;
			}else{
				return false;
			}
		}catch(NullPointerException e){
			//NULL同士の場合、同じ値とする
			if(val1 == null && val2 == null){
				return true;
			}else{
				return false;
			}
		}
	}

	/**
	 * 商品グループ別（商品別）購買層分析表ソート（表では左記２種：一番左端の消費者種別、一番右端の売上合計）
	 */
	public List<GoodsGroupConsumerAnalyzeDto> ggcaSort(List<GoodsGroupConsumerAnalyzeDto> ggcaList,String sort){

		if(SORT_GGCA_TOTAL_ASC.equals(sort)){
			//売上合計昇順
			Collections.sort(ggcaList, new Comparator<GoodsGroupConsumerAnalyzeDto>() {
	            public int compare(GoodsGroupConsumerAnalyzeDto arg0, GoodsGroupConsumerAnalyzeDto arg1) {
	            	return arg0.getGgcaTotal().compareTo(arg1.getGgcaTotal());
	            }
			});
		}else if(SORT_GGCA_TOTAL_DESC.equals(sort)){
			//売上合計降順
			Collections.sort(ggcaList, new Comparator<GoodsGroupConsumerAnalyzeDto>() {
	            public int compare(GoodsGroupConsumerAnalyzeDto arg0, GoodsGroupConsumerAnalyzeDto arg1) {
	            	return arg1.getGgcaTotal().compareTo(arg0.getGgcaTotal());
	            }
			});
		}else if(SORT_GGCA_AMOUNT_TOTAL_ASC.equals(sort)){
			// 2018/7/24 追加
			//売上数量合計昇順
			Collections.sort(ggcaList, new Comparator<GoodsGroupConsumerAnalyzeDto>() {
	            public int compare(GoodsGroupConsumerAnalyzeDto arg0, GoodsGroupConsumerAnalyzeDto arg1) {
	            	return arg0.getGgcaAmountTotal().compareTo(arg1.getGgcaAmountTotal());
	            }
			});
		}else if(SORT_GGCA_AMOUNT_TOTAL_DESC.equals(sort)){
			// 2018/7/24 追加
			//売上数量合計降順
			Collections.sort(ggcaList, new Comparator<GoodsGroupConsumerAnalyzeDto>() {
	            public int compare(GoodsGroupConsumerAnalyzeDto arg0, GoodsGroupConsumerAnalyzeDto arg1) {
	            	return arg1.getGgcaAmountTotal().compareTo(arg0.getGgcaAmountTotal());
	            }
			});

		}else if(SORT_GGCA_DISP_ORDER_ASC.equals(sort)){
			//消費者種別（表示順）昇順
			Collections.sort(ggcaList, new Comparator<GoodsGroupConsumerAnalyzeDto>() {
	            public int compare(GoodsGroupConsumerAnalyzeDto arg0, GoodsGroupConsumerAnalyzeDto arg1) {
	            	return arg0.getGgcaDispOrder().compareTo(arg1.getGgcaDispOrder());
	            }
			});
		}else if(SORT_GGCA_DISP_ORDER_DESC.equals(sort)){
			//消費者種別（表示順）降順
			Collections.sort(ggcaList, new Comparator<GoodsGroupConsumerAnalyzeDto>() {
	            public int compare(GoodsGroupConsumerAnalyzeDto arg0, GoodsGroupConsumerAnalyzeDto arg1) {
	            	return arg1.getGgcaDispOrder().compareTo(arg0.getGgcaDispOrder());
	            }
			});
		}

		return ggcaList;
	}

	/**
	 * 商品グループ別（商品別）購買層分析表商品ソート
	 */
	public List<GoodsGroupConsumerAnalyzeDto> ggcaGoodsSort(List<GoodsGroupConsumerAnalyzeDto> ggcaList,final String sort,final Integer index){

		if(sort.indexOf(SORT_GGCA_GOODS_GROUP_TOTAL_ASC) >= 0){
			//売上合計昇順
			Collections.sort(ggcaList, new Comparator<GoodsGroupConsumerAnalyzeDto>() {
	            public int compare(GoodsGroupConsumerAnalyzeDto arg0, GoodsGroupConsumerAnalyzeDto arg1) {
	            	// 2018/7/16 変更
	            	// return arg0.getGgcaGoodsGroupTotalItems().get(index).compareTo(arg1.getGgcaGoodsGroupTotalItems().get(index));
	            	return arg0.getGgcaGoodsGroupTotalItems().get(index).getGgcaGoodsGroupTotal().compareTo(arg1.getGgcaGoodsGroupTotalItems().get(index).getGgcaGoodsGroupTotal());
	            }
			});
		}else if(sort.indexOf(SORT_GGCA_GOODS_GROUP_TOTAL_DESC) >= 0){
			//売上合計降順
			Collections.sort(ggcaList, new Comparator<GoodsGroupConsumerAnalyzeDto>() {
	            public int compare(GoodsGroupConsumerAnalyzeDto arg0, GoodsGroupConsumerAnalyzeDto arg1) {
	            	// 2018/7/16 変更
 	            	// return arg1.getGgcaGoodsGroupTotalItems().get(index).compareTo(arg0.getGgcaGoodsGroupTotalItems().get(index));
 	            	return arg1.getGgcaGoodsGroupTotalItems().get(index).getGgcaGoodsGroupTotal().compareTo(arg0.getGgcaGoodsGroupTotalItems().get(index).getGgcaGoodsGroupTotal());
	            }
			});
		// 2018/7/18 追加(start)
		}else if(sort.indexOf(SORT_GGCA_GOODS_GROUP_AMOUNT_TOTAL_ASC ) >= 0){
			//売上合計数量昇順
			Collections.sort(ggcaList, new Comparator<GoodsGroupConsumerAnalyzeDto>() {
	            public int compare(GoodsGroupConsumerAnalyzeDto arg0, GoodsGroupConsumerAnalyzeDto arg1) {
	            	return arg0.getGgcaGoodsGroupTotalItems().get(index).getGgcaGoodsGroupAmountTotal().compareTo(arg1.getGgcaGoodsGroupTotalItems().get(index).getGgcaGoodsGroupAmountTotal());
	            }
			});
		}else if(sort.indexOf(SORT_GGCA_GOODS_GROUP_AMOUNT_TOTAL_DESC ) >= 0){
			//売上合計数量降順
			Collections.sort(ggcaList, new Comparator<GoodsGroupConsumerAnalyzeDto>() {
	            public int compare(GoodsGroupConsumerAnalyzeDto arg0, GoodsGroupConsumerAnalyzeDto arg1) {
 	            	return arg1.getGgcaGoodsGroupTotalItems().get(index).getGgcaGoodsGroupAmountTotal().compareTo(arg0.getGgcaGoodsGroupTotalItems().get(index).getGgcaGoodsGroupAmountTotal());
	            }
			});
		// 2018/7/18 追加(end)
		}

		return ggcaList;
	}
}
