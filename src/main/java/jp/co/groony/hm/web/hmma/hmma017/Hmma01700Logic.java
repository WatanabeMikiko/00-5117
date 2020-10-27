/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.zip.ZipException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsGroupDao;
import jp.co.groony.hm.dao.HirePurchaseDao;
import jp.co.groony.hm.dao.KokyakuGroupItemDao;
import jp.co.groony.hm.dao.KokyakuGroupItemLayoutDao;
import jp.co.groony.hm.dao.KokyakuGroupItemOptionDao;
import jp.co.groony.hm.dao.KokyakuSKey;
import jp.co.groony.hm.dao.RaitenDokiGroupDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuGroupItemDto;
import jp.co.groony.hm.dto.KokyakuGroupItemOptionDto;
import jp.co.groony.hm.dto.KokyakuKanriGroupDto;
import jp.co.groony.hm.dto.KokyakuRezeptDto;
import jp.co.groony.hm.dto.RaitenDokiGroupDto;
import jp.co.groony.hm.logic.OutsideKokyakuRezeptLinkLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * 顧客一覧画面
 * @author matuda
 *
 */
public class Hmma01700Logic extends Hmma017Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 顧客グループ項目レイアウトDAO
	 */
	public KokyakuGroupItemLayoutDao kokyakuGroupItemLayoutDao;

	/**
	 * 顧客グループ項目DAO
	 */
	public KokyakuGroupItemDao kokyakuGroupItemDao;

	/**
	 * 顧客グループ項目オプション（selectのoption）DAO
	 */
	public KokyakuGroupItemOptionDao kokyakuGroupItemOptionDao;

	/**
	 * 来店動機グループDao
	 */
	public RaitenDokiGroupDao raitenDokiGroupDao;

	/**
	 * 商品グループDao
	 */
	public GoodsGroupDao goodsGroupDao;

	/**
	 * 分割払DAO
	 */
	public HirePurchaseDao hirePurchaseDao;

	/**
	 * 他社レセコン csv顧客連携ロジック
	 */
	public OutsideKokyakuRezeptLinkLogic outsideKokyakuRezeptLinkLogic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * 顧客マスター削除
	 * @param
	 * @return
	 */
	public int deleteCompany(Integer companyCd, final List<KokyakuDto> kokyakuItems)
	throws Exception{

		int delCnt = 0;
        for(KokyakuDto kyaDto : (List<KokyakuDto>) kokyakuItems){

//			// Lucene情報格納ディレクトリルート
//			String luceneRootDir =
//				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
//				File.separator  +
//				HmConst.COMPANY_FOLDER_NAME +
//				File.separator +
//				companyCd +
//				File.separator +
//				HmConst.KKANRI_FOLDER_NAME +
//				File.separator +
//				kyaDto.getKyaStorageFolderName() +
//				File.separator +
//				HmConst.LUCENE_ROOT;

        	//削除チェックありなら削除
        	if(true == kyaDto.isDelflg()){

				if(this.hirePurchaseDao.isIncompleteExistsByKaiinNo(companyCd, kyaDto.getKyaKaiinNo())){
					List<Object> olist = new ArrayList<Object>();
					if (!GrStr.isBlank(kyaDto.getKyaName())) {
						olist.add( kyaDto.getKyaName() );
					} else {
						olist.add( kyaDto.getKyaMailAddress() );
					}
					throw new SRuntimeException("Wapp117h", olist.toArray());
				}

        		//顧客マスターテーブルデータ削除
        		try{
        			//顧客マスターデータ削除
        			this.kokyakuDao.delete(kyaDto);
        			delCnt++;
        		}catch (NotSingleRowUpdatedRuntimeException e){
	    			//排他エラー
	    			List<Object> olist = new ArrayList<Object>();
	    			if (!GrStr.isBlank(kyaDto.getKyaName())) {
	    				olist.add( kyaDto.getKyaName() );
	    			} else {
	    				olist.add( kyaDto.getKyaMailAddress() );
	    			}
	    			throw new SRuntimeException("Wapp0007", olist.toArray());
	    		}
//        		//全文検索データの削除
//				String luceneIndexPath =
//					luceneRootDir +
//		    		File.separator +
//		    		HmConst.LUCENE_INDEX_FOLDER;
//				String luceneDocPath =
//					luceneRootDir +
//		    		File.separator +
//		    		HmConst.LUCENE_DATA_FOLDER;
//				this.hmMailLuceneUtil.deleteLuceneFile(
//						luceneDocPath, luceneIndexPath, kyaDto.getKokyakuCd() + ".txt" );
        	}
        }

		return delCnt;
	}

	/**
	 * 検索条件を設定している顧客グループを取得
	 */
	public List<KokyakuKanriGroupDto> getSearchAbleKokyakuKanriGroupDtoList(Integer companyCd) {

		return kokyakuKanriGroupDao.selectExistsSearchItemByCompanyCd(companyCd);

	}

	/**
	 * 顧客グループの検索条件取得
	 */
	public List<KokyakuGroupItemDto> getSearchKokyakuGroupItemDtoList(Integer companyCd, Integer kokyakuGroupCode) {

		List<KokyakuGroupItemDto> kokyakuGroupItemDtoList = kokyakuGroupItemDao.selectForSearchByKokyakuGrpCd(companyCd, kokyakuGroupCode);

		if (kokyakuGroupItemDtoList != null) {

			for (KokyakuGroupItemDto kokyakuGroupItemDto : kokyakuGroupItemDtoList) {

				//入力形式がリスト
				if (HmConst.KGI_ITEM_ATTRI_SELECT.equals(kokyakuGroupItemDto.getKgiItemAttri())) {

					List<KokyakuGroupItemOptionDto> kokyakuGroupItemOptionDtoList =
						kokyakuGroupItemOptionDao.selectByKgiItemCd(companyCd, kokyakuGroupCode, kokyakuGroupItemDto.getKgiItemCd());

					if (kokyakuGroupItemOptionDtoList != null) {
						kokyakuGroupItemDto.setKokyakuGroupItemOptionDtoItems(kokyakuGroupItemOptionDtoList);
					}
				//入力形式がチェック
				} else if (HmConst.KGI_ITEM_ATTRI_CHECK.equals(kokyakuGroupItemDto.getKgiItemAttri())) {
					//初期値「検索条件にしない」
					kokyakuGroupItemDto.setItemColumnValue("0");
				}
			}

		}

		return kokyakuGroupItemDtoList;
	}

	/**
	 * 通知設定として登録している項目を取得
	 */
	public List<FormListDto> getNoticeKokyakuGroupItemDtoList(Integer companyCd, Integer kokyakuGroupCode) {

		List<FormListDto> formListDtoList = new ArrayList<FormListDto>();
		List<KokyakuGroupItemDto> kokyakuGroupItemDtoList = kokyakuGroupItemDao.selectForNoticeByKokyakuGrpCd(companyCd, kokyakuGroupCode);
		for (KokyakuGroupItemDto kokyakuGroupItemDto : kokyakuGroupItemDtoList) {
			formListDtoList.add(new FormListDto(kokyakuGroupItemDto.getKgiItemName(), kokyakuGroupItemDto.getKgiItemCd().toString()));
		}

		return formListDtoList;

	}

	/**
	 * 検索全件数
	 * @param skey
	 * @param kokyakuGroupItemDtoItems
	 * @param noticeKgiItemCd
	 * @return
	 */
	public int getKokyakuCnt( KokyakuSKey skey, Integer kokyakuGroupCd, List<KokyakuGroupItemDto> kokyakuGroupItemDtoItems, Integer noticeKgiItemCd ){

        KokyakuGroupItemDto noticeKokyakuGroupItemDto = null;

		//通知検索
		if (noticeKgiItemCd != null) {
    		//通知項目の取得
    		noticeKokyakuGroupItemDto = getKokyakuGroupItemDto(skey.getSchCompanyCd(), kokyakuGroupCd, noticeKgiItemCd);
		}
		return this.kokyakuDao.selCntBySchKeyAndKokyakuGrpItem(skey, null,
				getKokyakuGrpItemSql(skey.getSchCompanyCd(), kokyakuGroupCd, kokyakuGroupItemDtoItems), noticeKokyakuGroupItemDto);

	}

	/**
	 * 顧客検索一覧取得処理
	 * @param skey
	 * @param sortType
	 * @param dispCntFrom
	 * @param dispCnt
	 * @param kokyakuGroupItemDtoItems
	 * @param noticeKgiItemCd
	 * @param kgiSortKbn
	 * @return
	 */
	public List<KokyakuDto> getKokyakuDtoList( KokyakuSKey skey, String sortType, int dispCntFrom, int dispCnt,
			Integer kokyakuGroupCd, List<KokyakuGroupItemDto> kokyakuGroupItemDtoItems, Integer noticeKgiItemCd, Integer noticeKgiItemDayBefore) {

        KokyakuGroupItemDto noticeKokyakuGroupItemDto = null;

		//通知検索
		if (noticeKgiItemCd != null) {
    		//通知項目の取得
    		noticeKokyakuGroupItemDto = getKokyakuGroupItemDto(skey.getSchCompanyCd(), kokyakuGroupCd, noticeKgiItemCd);

    		//画面から入力された日前
    		if (noticeKgiItemDayBefore == null) {
    			noticeKokyakuGroupItemDto.setKgiItemDayBefore(0);
    		} else {
    			noticeKokyakuGroupItemDto.setKgiItemDayBefore(noticeKgiItemDayBefore);
    		}
    		//検索日
    		Timestamp noticeSearchDate = GrDate.getSysTimestamp();
    		if (noticeKokyakuGroupItemDto.getKgiItemDayBefore() != null) {
    			noticeSearchDate = GrDate.addDate(noticeSearchDate, noticeKokyakuGroupItemDto.getKgiItemDayBefore());
    		}
    		noticeKokyakuGroupItemDto.setNoticeSearchDate(noticeSearchDate);

    		//検索日が月末か否か
    		Timestamp endMonthDate = GrDate.endMonth(noticeSearchDate);
    		if (noticeSearchDate.compareTo(endMonthDate) == 0) {
    			noticeKokyakuGroupItemDto.setNoticeSearchDateIsMonthEnd(true);
    		} else {
    			noticeKokyakuGroupItemDto.setNoticeSearchDateIsMonthEnd(false);
    		}
    		//検索日が2月末か否か
    		if (noticeKokyakuGroupItemDto.isNoticeSearchDateIsMonthEnd()) {
    			String monthStr = GrDate.timestampToStr(noticeSearchDate, "MM");
    			if ("02".equals(monthStr)) {
    				noticeKokyakuGroupItemDto.setNoticeSearchDateIsFebEnd(true);
    			} else {
    				noticeKokyakuGroupItemDto.setNoticeSearchDateIsFebEnd(false);
    			}
    		} else {
				noticeKokyakuGroupItemDto.setNoticeSearchDateIsFebEnd(false);
    		}
		}

		return this.kokyakuDao.selPageBySchKeyAndKokyakuGrpItem( skey, sortType, dispCntFrom, dispCnt, null,
				getKokyakuGrpItemSql(skey.getSchCompanyCd(), kokyakuGroupCd, kokyakuGroupItemDtoItems), noticeKokyakuGroupItemDto );
	}

	/**
	 * 顧客グループ項目の検索条件を作成
	 *
	 * @param kokyakuGroupItemDtoItems
	 * @return
	 */
	private String getKokyakuGrpItemSql(Integer companyCd, Integer kokyakuGroupCd, List<KokyakuGroupItemDto> kokyakuGroupItemDtoItems) {

		if (kokyakuGroupItemDtoItems == null || kokyakuGroupItemDtoItems.size() == 0) {
			return null;
		}

		String sql =
            "company_cd = " + companyCd + " " +
            "and kokyaku_group_code = " + kokyakuGroupCd + " " +
			"and ( ";

		int idx = 1;
		int conditionCnt = 0;
		for (KokyakuGroupItemDto kokyakuGroupItemDto : kokyakuGroupItemDtoItems) {

			//入力形式が日付
			if (HmConst.KGI_ITEM_ATTRI_DATE.equals(kokyakuGroupItemDto.getKgiItemAttri())) {

				if (!GrStr.isBlank(kokyakuGroupItemDto.getItemColumnValueFrom()) && GrStr.isBlank(kokyakuGroupItemDto.getItemColumnValueTo())) {
					sql += "(kgi_item_cd = " + kokyakuGroupItemDto.getKgiItemCd() + " and item_value >= '" + kokyakuGroupItemDto.getItemColumnValueFrom() +"')";
					sql += " or ";
				}

				if (!GrStr.isBlank(kokyakuGroupItemDto.getItemColumnValueTo()) && GrStr.isBlank(kokyakuGroupItemDto.getItemColumnValueFrom())) {
					sql += "(kgi_item_cd = " + kokyakuGroupItemDto.getKgiItemCd() + " and item_value <= '" + kokyakuGroupItemDto.getItemColumnValueTo() +"')";
					sql += " or ";
				}

				if (!GrStr.isBlank(kokyakuGroupItemDto.getItemColumnValueFrom()) && !GrStr.isBlank(kokyakuGroupItemDto.getItemColumnValueTo())) {
					sql += "(kgi_item_cd = " + kokyakuGroupItemDto.getKgiItemCd() + " and item_value between '" + kokyakuGroupItemDto.getItemColumnValueFrom() +"' and '" + kokyakuGroupItemDto.getItemColumnValueTo() +"')";
					sql += " or ";
				}

				if (!GrStr.isBlank(kokyakuGroupItemDto.getItemColumnValueFrom()) || !GrStr.isBlank(kokyakuGroupItemDto.getItemColumnValueTo())) {

					conditionCnt++;
				}

			//入力形式がチェック
			} else if (HmConst.KGI_ITEM_ATTRI_CHECK.equals(kokyakuGroupItemDto.getKgiItemAttri())) {

				if (!"0".equals(kokyakuGroupItemDto.getItemColumnValue())) {
					if ("1".equals(kokyakuGroupItemDto.getItemColumnValue())) {

						sql += "(kgi_item_cd = " + kokyakuGroupItemDto.getKgiItemCd() + " and item_value = 'true')";
						sql += " or ";
					} else if ("2".equals(kokyakuGroupItemDto.getItemColumnValue())) {

						sql += "(kgi_item_cd = " + kokyakuGroupItemDto.getKgiItemCd() + " and (item_value is null or item_value = 'false'))";
						sql += " or ";
					}
					conditionCnt++;
				}

			//入力形式がテキスト
			} else if (HmConst.KGI_ITEM_ATTRI_TEXT.equals(kokyakuGroupItemDto.getKgiItemAttri())) {

				if (!GrStr.isBlank(kokyakuGroupItemDto.getItemColumnValue())) {

    				sql += "(kgi_item_cd = " + kokyakuGroupItemDto.getKgiItemCd() + " and item_value like '%" + kokyakuGroupItemDto.getItemColumnValue() + "%')";
					sql += " or ";
					conditionCnt++;
				}

			//入力形式がリスト
			} else if (HmConst.KGI_ITEM_ATTRI_SELECT.equals(kokyakuGroupItemDto.getKgiItemAttri())) {

				if (!GrStr.isBlank(kokyakuGroupItemDto.getItemColumnValue())) {

    				sql += "(kgi_item_cd = " + kokyakuGroupItemDto.getKgiItemCd() + " and item_value = '" + kokyakuGroupItemDto.getItemColumnValue() + "')";
					sql += " or ";
					conditionCnt++;
				}
			}

			idx++;
		}

		if (conditionCnt == 0) {
			return null;
		}

		sql = sql.substring(0, sql.lastIndexOf(" or "));
		sql +=
            ") " +
            "group by kokyaku_cd " +
            "having count(1) = " + conditionCnt;

		return sql;
	}

	/**
	 * 顧客グループ項目取得
	 * * @return
	 */
	public KokyakuGroupItemDto getKokyakuGroupItemDto(Integer companyCd, Integer kokyakuGroupCode, Integer kgiItemCd) {

		return kokyakuGroupItemDao.selectByKgiItemCd(companyCd, kokyakuGroupCode, kgiItemCd);

	}

	/**
	 * 来店動機グループ取得
	 *
	 * @param companyCd
	 * @return
	 */
	public List<FormListDto> getRaitenDokiGroupList(Integer companyCd) {

		List<FormListDto> formListDtoList = new ArrayList<FormListDto>();
		List<RaitenDokiGroupDto> raitenDokiGroupDtoList = raitenDokiGroupDao.selectByCompanyCd(companyCd);
		for (RaitenDokiGroupDto raitenDokiGroupDto : raitenDokiGroupDtoList) {
			formListDtoList.add(new FormListDto(raitenDokiGroupDto.getRaitenDokiGroupNm(), raitenDokiGroupDto.getRaitenDokiGroupCd().toString()));
		}
		return formListDtoList;
	}

	/**
	 * 商品グループ取得
	 *
	 * @param companyCd
	 * @return
	 */
	public List<FormListDto> getGoodsGroupList(Integer companyCd) {

		List<FormListDto> formListDtoList = new ArrayList<FormListDto>();
		List<GoodsGroupDto> goodsGroupDtoList = goodsGroupDao.selectByCompanyCd(companyCd);
		for (GoodsGroupDto goodsGroupDto : goodsGroupDtoList) {
			formListDtoList.add(new FormListDto(goodsGroupDto.getGoodsGroupName(), goodsGroupDto.getGoodsGroup()));
		}
		return formListDtoList;
	}

	public boolean isDeletable(Integer companyCd, Integer kokyakuCd, String haUserId) {
		return (this.kokyakuDao.countOutsideOfficeOfUser(companyCd, kokyakuCd, haUserId) == 0);
	}

	/**
	 * 他社レセコン連携 顧客削除CSV作成
	 * @param page
	 * @throws IOException
	 * @throws ZipException
	 */
	public void createDeleteKokyakuCSV(final Hmma01700Page page) throws ZipException, IOException {

		List<HashMap<String, Object>> kokyaku_data_list = new ArrayList<HashMap<String, Object>>();
		HashMap<String, Object> kokyaku_data = null;
		//削除リスト
		if (page.kokyakuItems != null) {
			for (KokyakuDto kokyakuDto : page.kokyakuItems) {
				if (kokyakuDto.isDelflg()) {
					kokyaku_data = new HashMap<String, Object>();
					kokyaku_data.put("KokyakuDto", kokyakuDto);
					kokyaku_data.put("KokyakuRezeptDto", new KokyakuRezeptDto(kokyakuDto.getCompanyCd(), kokyakuDto.getKokyakuCd(), kokyakuDto.getRezeptLinkKey(), "D"));
					kokyaku_data_list.add(kokyaku_data);
				}
			}
		}

		//csvファイル出力(パスワード付きzip)
		this.outsideKokyakuRezeptLinkLogic.createKokyakuRezeptCsv(page.getHansokuUserDto().getCompanyCd(), kokyaku_data_list, page.getHansokuUserDto().getHaUserId());
	}
}
