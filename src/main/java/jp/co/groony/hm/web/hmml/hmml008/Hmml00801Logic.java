/**
 *
 */
package jp.co.groony.hm.web.hmml.hmml008;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.KarteDao;
import jp.co.groony.hm.dao.KarteSettingDao;
import jp.co.groony.hm.dao.SalesDao;
import jp.co.groony.hm.dao.SalesDetailsExpDao;
import jp.co.groony.hm.dao.SalesGroupDao;
import jp.co.groony.hm.dto.KarteDto;
import jp.co.groony.hm.dto.KarteImgDto;
import jp.co.groony.hm.dto.KarteSettingDto;
import jp.co.groony.hm.dto.SalesDetailsExpDto;
import jp.co.groony.hm.dto.SalesDto;
import jp.co.groony.hm.dto.SalesGroupDto;
import jp.co.groony.hm.web.hmml.HmmlLogic;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;



/**
 * モバイル－来店履歴詳細確認　ロジック
 * @author fukuie
 *
 */
public class Hmml00801Logic extends HmmlLogic {

	/**
	 * 売上Dao
	 */
	public SalesDao salesDao;

	/**
	 * 売上明細テーブル拡張Dao
	 */
	public SalesDetailsExpDao salesDetailsExpDao;

	/**
	 * 売上グループDao
	 */
	public SalesGroupDao salesGroupDao;

	/**
	 * カルテ設定DAO
	 */
	public KarteSettingDao karteSettingDao;

	/**
	 * カルテ情報 DAO
	 */
	public KarteDao karteDao;

	/**
	 * 売上取得
	 * @param companyCd
	 * @param officeCd
	 * @param salTermId
	 * @param salesNo
	 * @return
	 */
	public SalesDto getSales(Integer companyCd,Integer officeCd,String salTermId,Integer salesNo){
		return this.salesDao.selectById(companyCd, officeCd, salTermId, salesNo);
	}

	/**
	 * 売上明細情報リスト取得
	 * @param companyCd
	 * @param officeCd
	 * @param sadTermId
	 * @param salesNo
	 * @param cutGdsNameSize
	 * @return List<SalesDetailsExpDto>
	 */
	public List<SalesDetailsExpDto> getSalesDetailsExpList( Integer companyCd, Integer officeCd, String sadTermId, Integer salesNo, int cutGdsNameSize ){
		//売上明細情報リスト取得
		return this.salesDetailsExpDao.selectBySalesNo(companyCd, officeCd, sadTermId, salesNo, cutGdsNameSize);
	}

	/**
	 * 売上明細情報リスト取得
	 * @param companyCd
	 * @param officeCd
	 * @param sadTermId
	 * @param salesNo
	 * @param cutGdsNameSize
	 * @return List<SalesDetailsExpDto>
	 */
	public List<SalesDetailsExpDto> getSalesDetailsExpDataList( Integer companyCd, Integer officeCd, String sadTermId, Integer salesNo, int cutGdsNameSize ){
		//売上明細情報リスト取得
		return this.salesDetailsExpDao.selectSalesDetailsAndCourseTicketBySalesNo(companyCd, officeCd, sadTermId, salesNo, cutGdsNameSize);

	}

	/**
	 * 売上グループリスト取得
	 * @param companyCd
	 * @param officeCd
	 * @param sadTermId
	 * @param salesNo
	 * @return
	 */
	public List<SalesGroupDto> getSalesGroupList( Integer companyCd, Integer officeCd, String sadTermId, Integer salesNo ){
		return this.salesGroupDao.selectBySalesNo(companyCd, officeCd, sadTermId, salesNo);
	}

//	/**
//	 * 割引額合計計算
//	 * @param salDto
//	 * @param sadList
//	 * @param sagList
//	 * @return
//	 */
//	public Integer calculateSalesDiscount(SalesDto salDto, List<SalesDetailsExpDto> sadList, List<SalesGroupDto> sagList){
//		Integer totalDiscount = 0;
//
//		//会計割引
//		totalDiscount = salDto.getSalDiscountTicketSales();
//		if (totalDiscount == null) {
//			totalDiscount = 0;
//		}
//
//		//商品割引
//		for(SalesDetailsExpDto sadDto : sadList){
//			if (sadDto.getSadDiscount() != null) {
//				totalDiscount += sadDto.getSadDiscount();
//			}
//		}
//
//		//商品グループ割引
//		for(SalesGroupDto sagDto : sagList){
//			if (sagDto.getSagDiscount() != null) {
//    			totalDiscount += sagDto.getSagDiscount();
//			}
//		}
//
//		return totalDiscount;
//	}

	/**
	 * 割引額合計計算
	 * @param salDto
	 * @param sadList
	 * @param sagList
	 * @return
	 */
	public Integer calculateSalesDiscount(SalesDto salDto, List<SalesDetailsExpDto> sadList, List<SalesGroupDto> sagList){
		Integer ticketSalesDiscount = 0;
		Integer ticketGoodsDiscount = 0;
		Integer salesDiscount = 0;
		Integer discountCoupon = 0;
		Integer discountGoods = 0;
		Integer discountCountGoods = 0;
		Integer totalDiscount = 0;

		//特定クーポン（合計）割引
		ticketSalesDiscount = salDto.getSalDiscountTicketSales();
		//特定クーポン（商品）割引
		ticketGoodsDiscount = salDto.getSalDiscountTicketGoods();
		//会計割引額
		salesDiscount = salDto.getSalDiscount();
		//クーポン割引額
		discountCoupon = salDto.getSalDiscountCoupon();
		//商品割引額
		discountGoods = salDto.getSalDiscountGoods();
		//自社クーポン割引
		discountCountGoods = salDto.getSalDiscountCouponGoods();

		totalDiscount = ticketSalesDiscount + ticketGoodsDiscount + salesDiscount + discountCoupon + discountGoods + discountCountGoods;

		return totalDiscount;
	}

	/**
	 * 店舗のカルテ種別を取得する
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public Integer selectKarteType(Integer companyCd, Integer officeCd){
		KarteSettingDto karteSetting = this.karteSettingDao.selectKarteSetting(companyCd, officeCd);
		return karteSetting.getKarteType();
	}

	/**
	 * 売上から電子カルテ情報取得
	 * @param companyCd
	 * @param salOfficeCd
	 * @param salTermId
	 * @param salesNo
	 * @return
	 */
	public KarteDto getKarte(Integer companyCd, Integer salOfficeCd, String salTermId, Integer salesNo){
		return this.karteDao.selectKarteBySalesNo(companyCd, salOfficeCd, salTermId, salesNo);
	}

	/**
	 * 画像取得
	 * @param companyCd
	 * @param officeCd
	 * @param imageServerSaveFlag
	 * @param imagePath
	 * @param type
	 * @param sex
	 * @param index
	 * @return
	 */
	public String getImage(Integer companyCd, Integer officeCd, boolean imageServerSaveFlag, String imagePath, int type, String sex, int index){
		if(imageServerSaveFlag){
			//サーバ保存の場合
			if(!GrStr.isBlank(imagePath)){
				//画像が設定されている場合はその画像を表示
				return this.getKarteImage(companyCd, officeCd, imagePath);
			}else{
				//画像が設定されていない場合はデフォルト画像を表示
				return this.hmCommonLogic.getKarteDefaultImage(type, sex, index);
			}
		}else{
			//ローカル保存の場合はローカル保存用の画像を表示
			return "../../../img/karteimage/noimg_local.jpg";
		}
	}

	/**
	 * カルテ画像取得
	 * @param companyCd
	 * @param officeCd
	 * @param imagePath
	 * @return
	 */
	private String getKarteImage(Integer companyCd, Integer officeCd, String imagePath){
		try{
			String hmdataPath =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
				File.separator;
			String karteImagePath =
				HmConst.COMPANY_FOLDER_NAME +
				File.separator  +
				companyCd.toString() +
				File.separator  +
				HmConst.OFFICE_FOLDER_NAME +
				File.separator  +
				officeCd.toString() +
				File.separator  +
				HmConst.TABLET_HISTORY_FOLDER_NAME +
				File.separator +
				imagePath;
			if(GrFile.isExistFile(hmdataPath + karteImagePath)){
				return "../hmml009/hmml00999.html?printType=2&dataPath=" + karteImagePath + "&newwindow=true";
			}else{
				return "../../../img/karteimage/noimg.jpg";
			}
		}catch(Exception e){
			return "../../../img/karteimage/noimg.jpg";
		}
	}

	/**
	 * 画像パスをリスト化する。※画像05(拡張)以降
	 * @param karte
	 * @return
	 */
	public List<KarteImgDto> getKarteImgItems(KarteDto karte) {

		List<KarteImgDto> kiList = new ArrayList<KarteImgDto>();
		KarteImgDto kiDto = null;

		if (karte != null) {
			for (int i = 5; i <= 50; i++) {
				if (karte.isImageLiveMembersDispFlag(i)) {
					kiDto = new KarteImgDto();
					kiDto.setCompanyCd(karte.getCompanyCd());
					kiDto.setOfficeCd(karte.getOfficeCd());
					kiDto.setTermId(karte.getTermId());
					kiDto.setReservationCd(karte.getReservationCd());
					kiDto.setImagePath(karte.getImagePath(i));
					kiDto.setImageLiveMembersDispFlag(karte.isImageLiveMembersDispFlag(i));
					kiDto.setImageNo(i);
					kiList.add(kiDto);
				}
			}
		}

		return kiList;
	}

}