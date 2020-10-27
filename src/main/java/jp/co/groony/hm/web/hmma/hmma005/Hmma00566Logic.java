/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma005;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.GoodsSKey;
import jp.co.groony.hm.dao.GoodsWorkDao;
import jp.co.groony.hm.dao.PosSystemManageDao;
import jp.co.groony.hm.dao.StepMailGoodsRankDao;
import jp.co.groony.hm.dao.StepSendMailMagazineDao;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.StepMailGoodsRankDto;
import jp.co.groony.hm.dto.StepSendMailMagazineDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.logic.TenpoGroupLogic;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;


/**
 * 商品一覧
 * @author T.Anzawa
 *
 */
public class Hmma00566Logic extends Hmma005Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 店舗グループテキスト共通ロジック
	 */
	public transient TenpoGroupLogic tenpoGroupLogic;

	/**
	 * POS管理DAO
	 */
	public transient PosSystemManageDao posSystemManageDao;

	/**
	 * 商品TBL DAO
	 */
	public GoodsDao goodsDao;

	/**
	 * 業務商品TBL DAO
	 */
	public GoodsWorkDao goodsWorkDao;

	/**
	 * ステップメール特定商品の優先順位テーブルDAO
	 */
	public StepMailGoodsRankDao stepMailGoodsRankDao;

	/**
	 * ステップメールテーブルDAO
	 */
	public StepSendMailMagazineDao stepSendMailMagazineDao;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * 全件数取得
	 * @return
	 */
	public int selectGoodsCnt(final Hmma00566Page page, final HansokuUserDto haUserDto) {

		GoodsSKey skey = this.setGoodsSKey(page, haUserDto);

		return this.goodsDao.selCntBySchKeyNotGoodsWork(skey);
	}

	/**
	 * 商品一覧取得
	 * @param
	 * @return
	 */
	public List<GoodsDto> selectGoodsBySkey(final Hmma00566Page page, final HansokuUserDto haUserDto){

		GoodsSKey skey = this.setGoodsSKey(page, haUserDto);

		return this.goodsDao.selPageBySchKeyNotGoodsWork(
				skey, page.stmgOfficeCd,
				page.sortType00566,
				(page.dispCntFrom-1),
				(page.dispCntTo-page.dispCntFrom+1));
	}

	/**
	 * 検索キーの設定
	 */
	private GoodsSKey setGoodsSKey(final Hmma00566Page page, final HansokuUserDto haUserDto){

		GoodsSKey skey = new GoodsSKey();
		skey.setSchCompanyCd(page.getHansokuUserDto().getCompanyCd());
		//通常検索キー
		skey.setSchGoodsId(page.schGoodsId);		//商品ID
		skey.setSchGoodsName(page.schGoodsName);	//商品名
		//五十音検索キー
		skey.setSchKashira(page.schKashira);
		//絞込みキー
		skey.setSchGoodsGroup(page.schGoodsGroup);	//商品グループ

		//自分を含めた親店舗一覧を取得する。
		Integer tenpoGroupNo = this.tenpoGroupLogic.tenpoGroupNo(page.stmgOfficeCd, page.getHansokuUserDto().getCompanyCd());
		List<TenpoGroupDto> parentList = this.tenpoGroupLogic.getUpTenpoGroupList(tenpoGroupNo);

		//親店舗グループNOリスト
		List<Integer> parentTenpoGroupNoList = new ArrayList<Integer>();

		for(TenpoGroupDto tgDto:parentList){
			//自分を除いた親店舗情報を追加する。
			if (!tenpoGroupNo.equals(tgDto.getTenpoGroupNo())) {
				parentTenpoGroupNoList.add(tgDto.getTenpoGroupNo());
			}
		}

		skey.setParentTenpoGroup(parentTenpoGroupNoList);

		//子店舗グループNOリスト
		List<Integer> childTenpoGroupNoList = new ArrayList<Integer>();
		childTenpoGroupNoList.add(tenpoGroupNo);
		skey.setChildTenpoGroup(childTenpoGroupNoList);

//		List<FormListDto> flList =
//			tenpoGroupLogic.getTenpoGroupLis(haUserDto.getCompanyCd(), haUserDto.getHaUserId(), true, true, true);
//
//		List<Integer> tenpoGroupNoList = new ArrayList<Integer>();
//
//		for (FormListDto fl : flList) {
//			tenpoGroupNoList.add(Integer.valueOf(fl.getValue()));
//		}
//
//		skey.setSchTenpoGroupNoList(tenpoGroupNoList);

		//選択中タブにより売上区分のフラグを設定
		if(page.selectSalesKbnTab02400 == null || page.selectSalesKbnTab02400.equals(Hmma00566Page.SALES_KBN_TAB_ALL)){
			skey.setSchTechFlg(true);
			skey.setSchSellFlg(true);
			skey.setSchWorkFlg(true);
		}else if(page.selectSalesKbnTab02400.equals(Hmma00566Page.SALES_KBN_TAB_TECH_AND_SELL)){
			skey.setSchTechFlg(true);
			skey.setSchSellFlg(true);
			skey.setSchWorkFlg(false);
		}else if(page.selectSalesKbnTab02400.equals(Hmma00566Page.SALES_KBN_TAB_TECH)){
			skey.setSchTechFlg(true);
			skey.setSchSellFlg(false);
			skey.setSchWorkFlg(false);
		}else if(page.selectSalesKbnTab02400.equals(Hmma00566Page.SALES_KBN_TAB_SELL)){
			skey.setSchTechFlg(false);
			skey.setSchSellFlg(true);
			skey.setSchWorkFlg(false);
		}else if(page.selectSalesKbnTab02400.equals(Hmma00566Page.SALES_KBN_TAB_WORK)){
			skey.setSchTechFlg(false);
			skey.setSchSellFlg(false);
			skey.setSchWorkFlg(true);
		}

		return skey;
	}

	/**
	 * 商品削除
	 * @param
	 * @return
	 */
	public int deleteGoods(final List<GoodsDto> goodsItems){

		int delCnt = 0;
        for(GoodsDto gdDto : (List<GoodsDto>) goodsItems){
        	//編集権限と削除チェックありなら削除
        	if(gdDto.isEditFlg() && true == gdDto.isDelflg()){
        		if(!gdDto.getGdsSalesKbn().equals(HmConst.GOODS_SALES_KBN_WORK)){
            		try{
            			//DB削除
            			this.goodsDao.delete(gdDto);
            			delCnt++;
            		}catch (NotSingleRowUpdatedRuntimeException e){
    	    			//排他エラー
    	    			delCnt = 0;	//初期化
    	    			List<Object> olist = new ArrayList<Object>();
    	    			olist.add(gdDto.getGdsGoodsName() + "[商品ID=" + gdDto.getGdsGoodsId() + "]");
    	    			throw new SRuntimeException("Wapp0007", olist.toArray());
            		}
        		}
        		else{
        			try{
            			//DB削除
            			this.goodsWorkDao.deleteById(gdDto.getCompanyCd(),gdDto.getGdsGoodsId());
            			delCnt++;
        			}catch (NotSingleRowUpdatedRuntimeException e){
    	    			//排他エラー
    	    			delCnt = 0;	//初期化
    	    			List<Object> olist = new ArrayList<Object>();
    	    			olist.add(gdDto.getGdsGoodsName() + "[業務商品ID=" + gdDto.getGdsGoodsId() + "]");
    	    			throw new SRuntimeException("Wapp0007", olist.toArray());
            		}
        		}
        	}
        }

		return delCnt;
	}

	/**
	 * ポイントシステム使用区分
	 * @param companyCd 会社コード
	 * @return
	 */
	public boolean getPointSystem(Integer companyCd) {

		return (this.posSystemManageDao.selectPointSystemCountByCompanyCd(companyCd) > 0) ? true : false;
	}

	/**
	 * 店舗に紐付く特定商品の優先順を取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public List<StepMailGoodsRankDto> getStepMailGoodsRankDtoList(final Integer companyCd, final Integer officeCd, final String goodsId, final Integer stmgNo) {

		List<StepMailGoodsRankDto> stepMailGoodsRankDtoList = this.stepMailGoodsRankDao.selectNotExistsStmgNoByOfficeCd(companyCd, officeCd, stmgNo);

		//今回の追加商品
		GoodsDto goodsDto = goodsDao.selectByGoodsId(companyCd, goodsId);
		if (stepMailGoodsRankDtoList != null && goodsDto != null) {

			StepMailGoodsRankDto stepMailGoodsRankDto = new StepMailGoodsRankDto();
        	stepMailGoodsRankDto.setCompanyCd(companyCd);
        	stepMailGoodsRankDto.setOfficeCd(officeCd);
        	stepMailGoodsRankDto.setStgrRankNo(11);
        	stepMailGoodsRankDto.setStgrGoodsId(goodsId);
        	stepMailGoodsRankDto.setGdsGoodsName(goodsDto.getGdsGoodsName());
        	stepMailGoodsRankDtoList.add(stepMailGoodsRankDto);
            goodsDto = null;
		}

		return stepMailGoodsRankDtoList;

	}

	/**
	 * ステップメールの特定商品IDを取得
	 *
	 * @param companyCd
	 * @param stmgNo
	 * @return
	 */
	public String getStepGoodsId(final Integer companyCd, final Integer stmgNo) {

		StepSendMailMagazineDto stepSendMailMagazineDto = this.stepSendMailMagazineDao.selectById(companyCd, stmgNo);
		if (stepSendMailMagazineDto != null) {
			return stepSendMailMagazineDto.getStmgGoodsId();
		} else {
			return null;
		}

	}

}
