/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CourseTicketsDao;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.GoodsOptionMappingDao;
import jp.co.groony.hm.dao.GoodsSpecificEquipmentDao;
import jp.co.groony.hm.dao.GoodsTaxDao;
import jp.co.groony.hm.dao.MonthlyMembershipFeeGoodsDao;
import jp.co.groony.hm.dao.TenpoGroupDao;
import jp.co.groony.hm.dto.ApproachGoodsDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsOptionMappingDto;
import jp.co.groony.hm.dto.GoodsSpecificEquipmentDto;
import jp.co.groony.hm.dto.GoodsTaxDto;
import jp.co.groony.hm.dto.GoodsWorkLinkDto;
import jp.co.groony.hm.dto.MonthlyMembershipFeeGoodsDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.util.GrFile;

/**
 * 商品詳細　ロジック
 * @author kakuta
 *
 */
public class Hmma02402Logic extends Hmma024Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 特定機材利用商品TBL DAO
	 */
	public GoodsSpecificEquipmentDao goodsSpecificEquipmentDao;

	/**
	 * オプション商品TBL DAO
	 */
	public GoodsOptionMappingDao goodsOptionMappingDao;


	/**
	 * 店舗グループDAO
	 */
	public TenpoGroupDao tenpoGroupDao;

	/**
	 * 商品個別消費税DAO
	 */
	public GoodsTaxDao goodsTaxDao;

	/**
	 * コースチケットDAO
	 */
	public CourseTicketsDao courseTicketsDao;

	/**
	 * 商品DAO
	 */
	public GoodsDao goodsDao;
	/**
	 * 月会費商品DAO
	 */
	public MonthlyMembershipFeeGoodsDao monthlyMembershipFeeGoodsDao;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * 詳細画像リストの取得
	 */
	public List<String> getImageFileList(Integer companyCd, String goodsId) throws IOException {

		List<String> imageFileList = new ArrayList<String>();

		//商品画像
		String realDir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY);
		String rootUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);

		String wFilePath =
				realDir + File.separator +
				HmConst.COMPANY_FOLDER_NAME + File.separator +
				companyCd + File.separator +
				HmConst.GOODS_FOLDER_NAME + File.separator +
				goodsId + File.separator +
				HmConst.GOODS_IMG_FOLDER_NAME + File.separator + HmConst.GOODS_DETAIL_FOLDER_NAME;


		String imageFileUrl = wFilePath.replace(realDir + File.separator, rootUrl);
		imageFileUrl = imageFileUrl.replace(File.separator, "/");
		List<File> flist = GrFile.getFileListSortByName(wFilePath);
		for (File file : flist) {
			//ローカル環境でThumbs.dbが勝手にできる
			if (!"Thumbs.db".equals(file.getName())) {
				imageFileList.add(imageFileUrl + "/" + file.getName());
			}
		}

		return imageFileList;
	}

	/**
	 * 店舗ごとアプローチ商品リストの取得
	 *
	 * @param tenpoGroupNo
	 * @param sellGoodsId
	 *
	 * @return
	 */
	public List<ApproachGoodsDto> getApproachGoodsDtoList(Integer tenpoGroupNo, String sellGoodsId) {

		List<ApproachGoodsDto> approachGoodsDtoList = approachGoodsDao.selectByTenpoGroupNo(tenpoGroupNo, sellGoodsId);

		for (ApproachGoodsDto approachGoodsDto : approachGoodsDtoList) {

			approachGoodsDto.setOfficeApproachGoodsItems(
					approachGoodsDao.selectByOfficeCdAndSellGoodsId(approachGoodsDto.getCompanyCd(), approachGoodsDto.getOfficeCd(), sellGoodsId));

		}

		return approachGoodsDtoList;
	}

	/**
	 * 商品に紐付く特定機材を取得
	 *
	 * @param companyCd
	 * @param goodsId
	 * @return
	 */
	public List<GoodsSpecificEquipmentDto> getGoodsSpecificEquipmentDtoList(Integer companyCd, String goodsId) {

		return goodsSpecificEquipmentDao.selectByGoodsId(companyCd, goodsId);
	}
	
	/**
	 * 商品に紐付く特定機材を取得
	 *
	 * @param companyCd
	 * @param goodsId
	 * @return
	 */
	public List<GoodsSpecificEquipmentDto> getMmGoodsSpecificEquipmentDtoList(Integer companyCd, String goodsId) {

		return goodsSpecificEquipmentDao.selectByMmGoodsId(companyCd, goodsId);
	}

	/**
	 * 月会費商品材を取得
	 *
	 * @param companyCd
	 * @param goodsId
	 * @return
	 */
	public MonthlyMembershipFeeGoodsDto   getMonthlyMembershipFeeGoodsDto(Integer companyCd, String goodsId ){
		
		return monthlyMembershipFeeGoodsDao.selectById(companyCd, goodsId);
		
	}
	
	/** 
	 * オプション商品に紐付く対応商品を取得
	 *
	 * @param companyCd
	 * @param goodsId
	 * @param tenpoGroupNo
	 * @return
	 */
	public List<GoodsOptionMappingDto> getTaiouGoodsList(Integer companyCd, String goodsId, Integer tenpoGroupNo) {

		Integer[] tenpoGroupNoAry;
		boolean zentenFlg;
		TenpoGroupDto tgDto = tenpoGroupDao.selectById(tenpoGroupNo);
		if(HmConst.TENPO_GROUP_KBN_ONE.equals(tgDto.getTenpoGroupKbn())) {
			// 単独店舗の場合、全店舗グループNoも検索条件に含める
			Integer zentenpoNo = tenpoGroupDao.getAllTenpoGroupNo(companyCd);
			tenpoGroupNoAry = new Integer[2];
			tenpoGroupNoAry[0]= tenpoGroupNo;
			tenpoGroupNoAry[1]= zentenpoNo;
			zentenFlg=false;
		} else {
			tenpoGroupNoAry = new Integer[1];
			tenpoGroupNoAry[0]= tenpoGroupNo;
			zentenFlg=true;
		}
		List<GoodsOptionMappingDto> gdmDtoList = goodsOptionMappingDao.selectRltGoodsItems(companyCd, goodsId, tenpoGroupNoAry);
		List<GoodsOptionMappingDto> rtnDtoList = new ArrayList<GoodsOptionMappingDto>();
		if(zentenFlg) {
			// 全店舗の場合オプション商品のいずれか1レコードを設定する
			String rltGoodsId=null;
			for (GoodsOptionMappingDto dto : gdmDtoList) {
				if(rltGoodsId == null
						|| !rltGoodsId.equals(dto.getRltGoodsId())) {
					rtnDtoList.add(dto);
					rltGoodsId = dto.getRltGoodsId();
				}
			}
		} else {
			// 単独店舗の場合、当該店舗グループNoのレコードか、いずれか1レコードを設定する
			String rltGoodsId=null;
			for (GoodsOptionMappingDto dto : gdmDtoList) {
				if(rltGoodsId == null
						|| !rltGoodsId.equals(dto.getRltGoodsId())) {
					rtnDtoList.add(dto);
					rltGoodsId = dto.getRltGoodsId();
				}
				if(dto.getTenpoGroupNo().equals(tenpoGroupNo)) {
					rtnDtoList.set(rtnDtoList.size()-1, dto);
				}
			}
		}
		return rtnDtoList;
	}

	/**
	 * 商品個別消費税名称取得
	 */
	public String getGoodsTaxName(final Hmma02402Page page) {

		String taxCodeName = null;

		// 商品個別消費税リスト生成
		List<GoodsTaxDto> goodsTaxItems = this.goodsTaxDao.selectListByCompanyCd(page.getHansokuUserDto()
				.getCompanyCd());

		// 商品個別消費税リストから名称を取得
		for(GoodsTaxDto dto : (List<GoodsTaxDto>) goodsTaxItems) {

			// コードを比較
			if(dto.getGoodsTaxCd().equals(page.goodsDto4Upd.getGdsGoodsTaxCd())) {
				taxCodeName = dto.getGoodsTaxName();
			}
		}

		// 商品個別消費税名称を返す
		return taxCodeName;
	}

	/**
	 * コースチケットの有無
	 *
	 * @param companyCd
	 * @param goodsId
	 * @return
	 */
	public boolean isExistsCourseTicket(Integer companyCd, String goodsId) {

		if (courseTicketsDao.selectById(companyCd, goodsId) != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 商品情報の取得
	 * @throws IOException
	 */
	public GoodsDto selGoodsById(final Integer companyCd, final String goodsId) throws IOException{

		if(null == goodsId) return null;

		return this.goodsDao.selectGoodsForUpdate(companyCd, goodsId);
	}

	/**
	 * 店舗ごと業務商品リストの取得
	 *
	 * @param tenpoGroupNo
	 * @param goodsId
	 *
	 * @return
	 */
	public List<GoodsWorkLinkDto> getGoodsWorkLinkDtoList(Integer tenpoGroupNo, String goodsId) {

		List<GoodsWorkLinkDto> goodsWorkLinkDtoList = goodsWorkLinkDao.selectWorkLinkByTenpoGroupNo(tenpoGroupNo, goodsId);

		for (GoodsWorkLinkDto goodsWorkLinkDto : goodsWorkLinkDtoList) {

			goodsWorkLinkDto.setGoodsWorkDtoItems(
					goodsWorkLinkDao.selectByOfficeCdAndGoodsId(goodsWorkLinkDto.getCompanyCd(), goodsWorkLinkDto.getOfficeCd(), goodsId));

		}

		return goodsWorkLinkDtoList;
	}
}
