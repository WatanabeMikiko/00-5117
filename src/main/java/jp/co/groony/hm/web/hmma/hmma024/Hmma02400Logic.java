/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.dao.GoodsSKey;
import jp.co.groony.hm.dao.GoodsSectionDao;
import jp.co.groony.hm.dao.GoodsWorkDao;
import jp.co.groony.hm.dao.GoodsWorkDetailsDao;
import jp.co.groony.hm.dao.TenpoGroupMappingDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsSectionDto;
import jp.co.groony.hm.dto.GoodsWorkDetailsDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.logic.TenpoGroupLogic;
import jp.co.groony.util.GrFile;


/**
 * 商品一覧
 * @author T.Anzawa
 *
 */
public class Hmma02400Logic extends Hmma024Logic {

	/**
	 * 店舗グループテキスト共通ロジック
	 */
	public transient TenpoGroupLogic tenpoGroupLogic;

	/**
	 * 商品TBL DAO
	 */
	public GoodsDao goodsDao;

	/**
	 * 商品明細TBL DAO
	 */
	public GoodsDetailsDao goodsDetailsDao;

	/**
	 * 業務商品TBL DAO
	 */
	public GoodsWorkDao goodsWorkDao;

	/**
	 * 業務商品明細TBL DAO
	 */
	public GoodsWorkDetailsDao goodsWorkDetailsDao;

	/**
	 * 店舗グループマッピング DAO
	 */
	public TenpoGroupMappingDao tenpoGroupMappingDao;

	/**
	 * 商品部門DAO
	 */
	public GoodsSectionDao goodsSectionDao;

	/**
	 * 全件数取得
	 * @return
	 */
	public int selectGoodsCnt(final Hmma02400Page page, final HansokuUserDto haUserDto) {

		GoodsSKey skey = this.setGoodsSKey(page, haUserDto);

		return this.goodsDao.selCntBySchKey(skey);
	}

	/**
	 * 商品一覧取得
	 * @param
	 * @return
	 */
	public List<GoodsDto> selectGoodsBySkey(final Hmma02400Page page, final HansokuUserDto haUserDto){

		GoodsSKey skey = this.setGoodsSKey(page, haUserDto);

		return this.goodsDao.selPageBySchKey(
				skey,
				page.sortType02400,
				(page.dispCntFrom-1),
				(page.dispCntTo-page.dispCntFrom+1));
	}

	/**
	 * 検索キーの設定
	 */
	private GoodsSKey setGoodsSKey(final Hmma02400Page page, final HansokuUserDto haUserDto){

		GoodsSKey skey = new GoodsSKey();
		skey.setSchCompanyCd(page.getHansokuUserDto().getCompanyCd());
		//通常検索キー
		skey.setSchGoodsId(page.schGoodsId);		//商品ID
		skey.setSchGoodsName(page.schGoodsName);	//商品名
		skey.setSchMakerCd(page.schMakerCd);		//メーカ番号
		//五十音検索キー
		skey.setSchKashira(page.schKashira);
		//絞込みキー
		skey.setSchGoodsGroup(page.schGoodsGroup);	//商品グループ
		skey.setSchMaterialGroup(page.schMaterialGroup);	//原材料コード

		//自分を含めた親店舗一覧を取得する。
		List<TenpoGroupDto> parentList = this.tenpoGroupLogic.getUpTenpoGroupList(page.getHansokuUserDto().getTenpoGroupNo());

		//親店舗グループNOリスト
		List<Integer> parentTenpoGroupNoList = new ArrayList<Integer>();

		for(TenpoGroupDto tgDto:parentList){
			//自分を除いた親店舗情報を追加する。
			if(!tgDto.getTenpoGroupNo().equals(page.getHansokuUserDto().getTenpoGroupNo())){
				parentTenpoGroupNoList.add(tgDto.getTenpoGroupNo());
			}
		}

		skey.setParentTenpoGroup(parentTenpoGroupNoList);

		//自店舗の権限内にある店舗一覧を取得する。
		List<TenpoGroupDto> childList =
			this.tenpoGroupLogic.getTenpoGroup(
					page.getHansokuUserDto().getCompanyCd(),
					page.getHansokuUserDto().getHaUserId(), true, true, true);

		//子店舗グループNOリスト
		List<Integer> childTenpoGroupNoList = new ArrayList<Integer>();

		for(TenpoGroupDto tgDto:childList){
			childTenpoGroupNoList.add(tgDto.getTenpoGroupNo());
		}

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

		if (page.schOfficeCd != null) {
			skey.setSchTenpoGroupNo(tenpoGroupMappingDao.selectTenpoGroupNoByOfficeCd(page.getHansokuUserDto().getCompanyCd(), page.schOfficeCd));
		} else {
			skey.setSchTenpoGroupNo(new ArrayList<Integer>());
		}

		//選択中タブにより売上区分のフラグを設定
		if(page.selectSalesKbnTab02400 == null || page.selectSalesKbnTab02400.equals(Hmma02400Page.SALES_KBN_TAB_ALL)){
			skey.setSchTechFlg(true);
			skey.setSchSellFlg(true);
			skey.setSchWorkFlg(true);
			skey.setTicketsTab(true);
			skey.setTicketsTabAll(true);
			skey.setSchCourse(true);
			skey.setSchCharge(true);
			skey.setSchMonthly(true);
		}else if(page.selectSalesKbnTab02400.equals(Hmma02400Page.SALES_KBN_TAB_TECH_AND_SELL)){
			skey.setSchTechFlg(true);
			skey.setSchSellFlg(true);
			skey.setSchWorkFlg(false);
			skey.setTicketsTab(false);
		}else if(page.selectSalesKbnTab02400.equals(Hmma02400Page.SALES_KBN_TAB_TECH)){
			skey.setSchTechFlg(true);
			skey.setSchSellFlg(false);
			skey.setSchWorkFlg(false);
			skey.setTicketsTab(false);
		}else if(page.selectSalesKbnTab02400.equals(Hmma02400Page.SALES_KBN_TAB_SELL)){
			skey.setSchTechFlg(false);
			skey.setSchSellFlg(true);
			skey.setSchWorkFlg(false);
			skey.setTicketsTab(false);
		}else if(page.selectSalesKbnTab02400.equals(Hmma02400Page.SALES_KBN_TAB_WORK)){
			skey.setSchTechFlg(false);
			skey.setSchSellFlg(false);
			skey.setSchWorkFlg(true);
			skey.setTicketsTab(false);
		}else if(page.selectSalesKbnTab02400.equals(Hmma02400Page.SALES_KBN_TAB_TICKETS)) {
			skey.setTicketsTab(true);
			skey.setTicketsTabAll(false);
	 		skey.setSchCourse(true);
	 		skey.setSchCharge(false);
	 		skey.setSchMonthly(false);
		}else if(page.selectSalesKbnTab02400.equals(Hmma02400Page.SALES_KBN_TAB_CHARGE)){
			skey.setTicketsTab(true);
			skey.setTicketsTabAll(false);
	 		skey.setSchCourse(false);
	 		skey.setSchCharge(true);
	 		skey.setSchMonthly(false);
		}else if(page.selectSalesKbnTab02400.equals(Hmma02400Page.SALES_KBN_TAB_MONTHLY)){
			skey.setTicketsTab(true);
			skey.setTicketsTabAll(false);
	 		skey.setSchCourse(false);
	 		skey.setSchCharge(false);
	 		skey.setSchMonthly(true);
		}

		//部門コード
		skey.setSchSectionCd(page.schSectionCd);

		//診療区分
		skey.setSchMedicalKbn(page.schMedicalKbn);

		//店舗グループNO
		skey.setSchTenpoGroupNoSingle(page.schTenpoGroupNoSingle);

		return skey;
	}

	/**
	 * 商品削除
	 * @param
	 * @return
	 * @throws IOException
	 */
	public int deleteGoods(final Hmma02400Page page, final List<GoodsDto> goodsItems) throws IOException{

		int delCnt = 0;
        for(GoodsDto gdDto : (List<GoodsDto>) goodsItems){
        	//編集権限と削除チェックありなら削除
        	if(gdDto.isEditFlg() && true == gdDto.isDelflg()){
        		if(!gdDto.getGdsSalesKbn().equals(HmConst.GOODS_SALES_KBN_WORK)){
            		try{
            			if ( true == gdDto.getGdsSalesKbn().equals(HmConst.GOODS_SALES_KBN_SELL) ) {
            				// 削除対象商品に対向する同一定義商品の同一商品情報をクリアーする
            				this.clearSameGoodsSellInfo(gdDto.getCompanyCd(),gdDto.getGdsGoodsId()) ;
            			}

            			//DB削除
            			this.goodsDao.delete(gdDto);

            			//部位アイコン削除(RINX用)
            	    	if(page.isCustomizeRinx()){
            				//アップロードフォルダ削除
            	        	String realDir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY);
            	        	String wFilePath =
            	    				realDir + File.separator +
            	    				HmConst.COMPANY_FOLDER_NAME + File.separator +
            	    				gdDto.getCompanyCd() + File.separator +
            	    				HmConst.GOODS_FOLDER_NAME + File.separator +
            	    				gdDto.getGdsGoodsId()  + File.separator +  COURCE_TIKET_FOLDER ;

            	        	if(new File(wFilePath).exists()){
            	        		GrFile.del(wFilePath);
            	        	}

            	        	//商品フォルダが空であれば削除
            	        	String goodsFolder =
            	        			realDir + File.separator +
            	        			HmConst.COMPANY_FOLDER_NAME + File.separator +
            	        			gdDto.getCompanyCd() + File.separator +
            	        			HmConst.GOODS_FOLDER_NAME + File.separator +
            	        			gdDto.getGdsGoodsId();
            	        	File dir = new File(goodsFolder);
            				File[] files = dir.listFiles();

            				if (files != null && files.length == 0) {
            					GrFile.del(goodsFolder);
            				}
            			}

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
        				// 削除対象商品に対向する同一定義商品の同一商品情報をクリアーする
            			this.clearSameGoodsWorkInfo(gdDto.getCompanyCd(),gdDto.getGdsGoodsId()) ;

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
	 * 業務商品に対向する店販商品の同一商品(業務)情報クリアー
	 * @param
	 * @return
	 */
	public int clearSameGoodsSellInfo(Integer companyCd, String goodsId){
		// 編集対象商品に同一商品が定義されている場合に対向商品の同一商品をクリアーする

		// 現在の同一商品情報を取得する
		Map<Integer, String> nowGoodsWorkIdListMap	= new HashMap<Integer, String>();
		List<GoodsDetailsDto> nowGoodDetailsList	= this.goodsDetailsDao.selectByCompanyCdId(companyCd, goodsId);
		for (GoodsDetailsDto nowGoodDetails : nowGoodDetailsList) {
			String nowGoodsWorkId = nowGoodDetails.getGddSameGoodsWorkId() ;
			if ( null != nowGoodsWorkId && false == nowGoodsWorkId.equals("") ) {
				nowGoodsWorkIdListMap.put(nowGoodDetails.getOfficeCd(), nowGoodsWorkId) ;
			}
		}

		// 対向商品の同一商品情報をクリアーする
		for ( Integer officeCd : nowGoodsWorkIdListMap.keySet() ) {
			String goodsWorkId = nowGoodsWorkIdListMap.get( officeCd );
			this.goodsWorkDetailsDao.updateSameGoodsSellId(companyCd, goodsWorkId, officeCd , null) ;
		}

		return 0 ;
	}

	/**
	 * 店販商品に対向する業務商品のの同一商品(店販)情報クリアー
	 * @param
	 * @return
	 */
	public int clearSameGoodsWorkInfo(Integer companyCd, String goodsId){
		// 編集対象商品に同一商品が定義されている場合に対向商品の同一商品をクリアーする

		// 現在の同一商品情報を取得する
		Map<Integer, String> nowGoodsSellIdListMap			= new HashMap<Integer, String>();
		List<GoodsWorkDetailsDto> nowGoodWorkDetailsList	= this.goodsWorkDetailsDao.selectByCompanyCdId(companyCd, goodsId);
		for (GoodsWorkDetailsDto nowGoodWorkDetails : nowGoodWorkDetailsList) {
			String nowGoodsSellId = nowGoodWorkDetails.getGwdSameGoodsSellId() ;
			if ( null != nowGoodsSellId && false == nowGoodsSellId.equals("") ) {
				nowGoodsSellIdListMap.put(nowGoodWorkDetails.getOfficeCd(), nowGoodsSellId) ;
			}
		}

		// 対向商品の同一商品情報をクリアーする
		for ( Integer officeCd : nowGoodsSellIdListMap.keySet() ) {
			String goodsSellId = nowGoodsSellIdListMap.get( officeCd );
			this.goodsDetailsDao.updateSameGoodsWorkId(companyCd, goodsSellId, officeCd , null) ;
		}

		return 0 ;
	}

	/**
	 * 部門リスト
	 *
	 * @param companyCd
	 * @return
	 */
	public List<FormListDto> getListByExistGoodsGroup(Integer companyCd) {

		List<GoodsSectionDto> goodsSectionDtoList = this.goodsSectionDao.selectListByExistGoodsGroup(companyCd);
		List<FormListDto> formListDtoList = new ArrayList<FormListDto>();
		for (GoodsSectionDto goodsSectionDto : goodsSectionDtoList) {
			formListDtoList.add(new FormListDto(goodsSectionDto.getSectionName(), goodsSectionDto.getSectionCd().toString()));
		}

		return formListDtoList;
	}

}
