/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsSelectTempDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsSelectTempDto;
import jp.co.groony.hm.dto.HansokuUserDto;

/**
 * 在庫管理（商品入庫管理） ロジック
 * @author kubota
 *
 */
public class Hmma0244BLogic extends Hmma024Logic {
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 商品入出庫DAO
	 */
	public GoodsSelectTempDao goodsSelectTempDao;

	public transient Hmma02440Logic hmma02440Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * コンストラクタ
	 * @return
	 */
	Hmma0244BLogic() {
	}

	/**
	 * 注文リスト入力用の一時データを作成する
	 * @param sessionId
	 * @param huDto
	 * @param officeCd
	 * @return
	 */
	public int insertInputList(String sessionId, HansokuUserDto huDto, Integer officeCd){
		//同じセッションIDのデータが残っていた場合削除する
		this.goodsSelectTempDao.deleteAllSelect(sessionId);

		return this.goodsSelectTempDao.insertGoodsSelectFromGoodsInOutInputTemp(sessionId, false, huDto.getHaUserId());
	}

	/**
	 * 商品入出庫入力用の一時データの件数取得
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public int selectCntInputList(String sessionId, Integer companyCd, Integer officeCd, String selectSalesKbnTab, String schGoodsName, Integer schSupplierCd, String schGoodsGroup){
		String goodsSalesKbn = "";

		if(selectSalesKbnTab.equals(Hmma02440Page.SALES_KBN_TAB_ALL)){
			goodsSalesKbn = null;
		}
		else if(selectSalesKbnTab.equals(Hmma02440Page.SALES_KBN_TAB_SELL)){
			goodsSalesKbn = HmConst.GOODS_SALES_KBN_SELL;
		}
		else if(selectSalesKbnTab.equals(Hmma02440Page.SALES_KBN_TAB_WORK)){
			goodsSalesKbn = HmConst.GOODS_SALES_KBN_WORK;
		}

		return this.goodsSelectTempDao.selectCountBySessionIdOfficeCd(sessionId, companyCd, officeCd, goodsSalesKbn, schGoodsName, schSupplierCd, schGoodsGroup);
	}

	/**
	 * 商品入出庫入力用の一時データのリスト取得
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @param dispCntFrom
	 * @param dispCnt
	 * @return
	 */
	public List<GoodsSelectTempDto> selectInputList(String sessionId, Integer companyCd, Integer officeCd, String selectSalesKbnTab, String schGoodsName, Integer schSupplierCd, String schGoodsGroup, String sortType, int dispCntFrom, int dispCnt){
		String goodsSalesKbn = "";

		if(selectSalesKbnTab.equals(Hmma02440Page.SALES_KBN_TAB_ALL)){
			goodsSalesKbn = null;
		}
		else if(selectSalesKbnTab.equals(Hmma02440Page.SALES_KBN_TAB_SELL)){
			goodsSalesKbn = HmConst.GOODS_SALES_KBN_SELL;
		}
		else if(selectSalesKbnTab.equals(Hmma02440Page.SALES_KBN_TAB_WORK)){
			goodsSalesKbn = HmConst.GOODS_SALES_KBN_WORK;
		}

		//リスト取得
		List<GoodsSelectTempDto> gioitList =
			this.goodsSelectTempDao.selectBySessionIdOfficeCd(sessionId, companyCd, officeCd, goodsSalesKbn, schGoodsName, schSupplierCd, schGoodsGroup, sortType, dispCntFrom, dispCnt);

		return gioitList;
	}

	/**
	 * 商品入出庫入力用の一時データを更新する
	 * @param gioitList
	 * @param haUserId
	 * @return
	 */
	public int updateInputList(List<GoodsSelectTempDto> gioitList, String haUserId){
		int cnt = 0;

		for(GoodsSelectTempDto gioitDto : gioitList){
				// 商品オブジェクトの識別情報
				String	sessionId			= gioitDto.getSessionId() ;
				Integer companyCd			= gioitDto.getCompanyCd() ;
				Integer officeCd			= gioitDto.getOfficeCd() ;
				String goodsId				= gioitDto.getGoodsId() ;
				String goodsSalesKbn		= gioitDto.getGoodsSalesKbn() ;
				Boolean goodsSelectTarget	= gioitDto.getGoodsSelectTarget() ;
				String updUser				= haUserId ;
				cnt += this.goodsSelectTempDao.updateSetWhere(sessionId, companyCd, officeCd, goodsId, goodsSalesKbn, goodsSelectTarget, updUser);
		}

		return cnt;
	}

	/**
	 * 検索用商品グループリスト作成
	 * @param sessionId
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public ArrayList<FormListDto> getGoodsGroupList(String sessionId, Integer companyCd, Integer officeCd) {

		ArrayList<FormListDto> schGoodsGroupItems = new ArrayList<FormListDto>();

		List<GoodsSelectTempDto> goodsSelectTempList =
			this.goodsSelectTempDao.selectGoodsGroupBySessionIdOfficeCd(sessionId, companyCd, officeCd);

		for(GoodsSelectTempDto goodsSelectTemp : goodsSelectTempList) {

			String goodsGroupName = goodsSelectTemp.getGoodsGroupName();
			if(HmConst.GOODS_SALES_KBN_WORK.equals(goodsSelectTemp.getGoodsSalesKbn())) goodsGroupName += "（業務）";

			schGoodsGroupItems.add(new FormListDto(goodsGroupName, goodsSelectTemp.getGoodsGroup()));
		}

		return schGoodsGroupItems;
	}

}
