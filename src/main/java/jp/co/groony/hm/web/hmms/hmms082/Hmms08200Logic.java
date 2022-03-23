package jp.co.groony.hm.web.hmms.hmms082;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.imageio.ImageIO;

import org.apache.log4j.Logger;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.BeautyDiagnosisDetailsDao;
import jp.co.groony.hm.dao.BeautyDiagnosisTitleDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.KarteDao;
import jp.co.groony.hm.dao.KarteFeatureBeautyDiagnosisDao;
import jp.co.groony.hm.dao.KarteSettingDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.PosSystemManageDao;
import jp.co.groony.hm.dao.ReservationDao;
import jp.co.groony.hm.dao.ReservationDetailsDao;
import jp.co.groony.hm.dao.SalesCourseTicketsDetailsDao;
import jp.co.groony.hm.dao.SalesDao;
import jp.co.groony.hm.dao.SalesDetailsDao;
import jp.co.groony.hm.dao.TenpoGroupMappingDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.KarteDto;
import jp.co.groony.hm.dto.KarteFeatureBeautyDiagnosisDto;
import jp.co.groony.hm.dto.KarteSettingDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesDetailsDto;
import jp.co.groony.hm.dto.SalesDto;
import jp.co.groony.hm.logic.StorageLimitLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;
import net.arnx.jsonic.JSON;

/**
 * android POS 公開会員番号発行 ロジッククラス
 * @author shirokawa
 */
public class Hmms08200Logic extends Hmms082Logic {

	/**
	 * 店舗 DAO
	 */
	public OfficeDao officeDao;
	/**
	 * 予約 DAO
	 */
	public ReservationDao reservationDao;
	/**
	 * 予約詳細 DAO
	 */
	public ReservationDetailsDao reservationDetailsDao;
	/**
	 * 販売済コースチケット DAO
	 */
	public SalesCourseTicketsDetailsDao salesCourseTicketsDetailsDao;
	/**
	 * POS管理 DAO
	 */
	public PosSystemManageDao posSystemManageDao;
	/**
	 * 顧客 DAO
	 */
	public KokyakuDao kokyakuDao;
	/**
	 * 販促ユーザ DAO
	 */
	public HansokuUserDao hansokuUserDao;
	/**
	 * カルテ情報 DAO
	 */
	public KarteDao karteDao;
	/**
	 * 電子カルテビューティー診断情報Dao
	 */
	public KarteFeatureBeautyDiagnosisDao karteFeatureBeautyDiagnosisDao;
	/**
	 * カルテ大項目 DAO
	 */
	public BeautyDiagnosisTitleDao beautyDiagnosisTitleDao;
	/**
	 * カルテ小項目 DAO
	 */
	public BeautyDiagnosisDetailsDao beautyDiagnosisDetailsDao;
	/**
	 * カルテ設定 DAO
	 */
	public KarteSettingDao karteSettingDao;
	/**
	 * 店舗グループマッピング DAO
	 */
	public TenpoGroupMappingDao tenpoGroupMappingDao;
	/**
	 * 売上テーブルDAO
	 */
	public SalesDao salesDao;
	/**
	 * 売上明細テーブルDAO
	 */
	public SalesDetailsDao salesDetailsDao;

	/**
	 * 容量制限 ロジック
	 */
	public StorageLimitLogic storageLimitLogic;

	//カルテ画像のサイズ
	public static final int KARTE_IMAGE_WIDTH = 847;
	public static final int KARTE_IMAGE_HEIGHT = 800;

	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms08200Logic.class);

	/**
	 * 画像バックアップフラグ
	 */
	private boolean karteImageBackupFlag = false;

	/**
	 * カルテ画像一覧取得上限
	 */
	private static final int KARTE_IMAGE_LIST_LIMIT = 30;

	/**
	 * 電子カルテ基本情報
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @return
	 */
	public String karteResponse(Integer companyCd, Integer officeCd, String termId, Long reservationCd){

		ReservationDto reservation = this.reservationDao.selectById(companyCd, officeCd, termId, reservationCd);

		KokyakuDto kokyaku = this.kokyakuDao.selectByKaiinNo(companyCd, reservation.getKaiinNo());

		boolean pointFlag = this.posSystemManageDao.selectPointActiveCount(companyCd) > 0;

		HashMap<String, Object> map = new HashMap<String, Object>();

		map.put("k", reservation.getKaiinNo());
		map.put("name", this.getKyaName(reservation, kokyaku));
		map.put("sex", this.getKyaSex(reservation, kokyaku));
		map.put("pointFlag", Boolean.valueOf(pointFlag));
		map.put("point", kokyaku.getKyaPoint());

		Calendar cal = Calendar.getInstance();
		cal.setTimeInMillis(reservation.getReservationDate().getTime());
		map.put("year", Integer.valueOf(cal.get(Calendar.YEAR)));

		List<Integer> yearList = this.reservationDao.selectReservationYearByKaiinNo(companyCd, reservation.getKaiinNo());

		map.put("yearList", yearList);

		List<OfficeDto> officeList = this.officeDao.selectByCoCd( companyCd );;

		List<HashMap<String, Object>> officeToMapList = this.officeToMapList(officeList);

		map.put("oList", officeToMapList);

		/**
		 * 最大取扱画像数を追加
		 */
		map.put("maxImages", getImagesNum(companyCd));

		/**
		 * 画像登録の変わりに動画のURL登録を許可するかを判定
		 */
		map.put("videoEntry", isVideoEntry(companyCd));

		/**
		 * 画像一覧カスタマイズ
		 */
		map.put("karteImageListFlag", this.isCustomizeImegelist(companyCd));

		return JSON.encode( map );
	}

	/**
	 * 最大取扱画像数を追加
	 *
	 * @param companyCd
	 * @return
	 */
	public int getImagesNum(Integer companyCd) {
		String retImegesCount = this.hmCommonLogic.getStrParam(companyCd, null, "karte.imeges.count");
			if (retImegesCount == null || retImegesCount.isEmpty()) {
				return 4;
			} else {
				return Integer.parseInt(retImegesCount);
			}
		}

	/**
	 * URL登録を許可するかを判定
	 *
	 * @param companyCd
	 * @return
		 */
	public boolean isVideoEntry(Integer companyCd) {
		String retVideoEntry = this.hmCommonLogic.getStrParam(companyCd, null, "karte.video.entry");
		if (retVideoEntry != null && retVideoEntry.equals(HmConst.PARAM_ON)) {
			return true;
		}
		return false;
	}

	/**
	 * 予約と顧客から顧客名を取得
	 * @param reservation
	 * @param kokyaku
	 * @return
	 */
	private String getKyaName(ReservationDto reservation, KokyakuDto kokyaku){
		if(reservation != null && kokyaku != null){
			if(kokyaku.getKyaName() != null){
				return kokyaku.getKyaName();
			}else{
				return reservation.getKyaName();
			}
		}else if(reservation != null && kokyaku == null){
			return reservation.getKyaName();
		}else if(reservation == null && kokyaku != null){
			return kokyaku.getKyaName();
		}else{
			return null;
		}
	}

	/**
	 * 予約と顧客から顧客の性別を取得
	 * @param reservation
	 * @param kokyaku
	 * @return
	 */
	private String getKyaSex(ReservationDto reservation, KokyakuDto kokyaku){
		if(reservation != null && kokyaku != null){
			if(kokyaku.getKyaSex() != null){
				return kokyaku.getKyaSex();
			}else{
				return reservation.getKyaSex();
			}
		}else if(reservation != null && kokyaku == null){
			return reservation.getKyaSex();
		}else if(reservation == null && kokyaku != null){
			return kokyaku.getKyaSex();
		}else{
			return null;
		}
	}

	/**
	 * 店舗リストをHashMapのリストに詰め替える
	 * @param officeList
	 * @return
	 */
	private List<HashMap<String, Object>> officeToMapList(List<OfficeDto> officeList){

		List<HashMap<String, Object>> officeMapList = new ArrayList<HashMap<String, Object>>();

		HashMap<String, Object> officeMap = new HashMap<String, Object>();

		officeMap.put("o", null);
		officeMap.put("name", "全店");

		officeMapList.add(officeMap);

		for(OfficeDto office : officeList){

			officeMap = new HashMap<String, Object>();

			officeMap.put("o", office.getOfficeCd());
			officeMap.put("name", office.getOfNameDisp());

			officeMapList.add(officeMap);
		}

		return officeMapList;

	}

	/**
	 * カルテ画像のパスを取得
	 * @param companyCd
	 * @param officeCd
	 * @param imagePath
	 * @return
	 * @throws IOException
	 */
	public String userImagePath(Integer companyCd, String userId) throws IOException{

		HansokuUserDto user =  this.hansokuUserDao.selectById(companyCd, userId);

		if(user == null || GrStr.isBlank(user.getHaUserDataDir()) || GrStr.isBlank(user.getHaUserImage())) return null;

		String path =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
			File.separator +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			companyCd.toString() +
			File.separator +
			HmConst.USER_FOLDER_NAME +
			File.separator +
			user.getHaUserDataDir() +
			File.separator +
			HmConst.USER_IMG_FOLDER_NAME +
			File.separator +
			user.getHaUserImage();

		return path;

	}

	/**
	 * 電子カルテ一覧（初回）
	 * @param companyCd
	 * @param officeCd
	 * @param kaiinNo
	 * @param year
	 * @param limit
	 * @param termId
	 * @param reservationCd
	 * @return
	 */
	public String karteListFirstResponse(Integer companyCd, Integer schOfficeCd, String kaiinNo, Integer year, Integer limit, Integer officeCd, String termId, Long reservationCd){

		if(schOfficeCd == 0)schOfficeCd = null;

		HashMap<String, Object> map = new HashMap<String, Object>();

		Integer count = this.reservationDao.selectCountYearKarteReservation(companyCd, schOfficeCd, kaiinNo, year);
		map.put("count", count);

		Integer order = 0;//0未選択状態 0以外選択状態
		if(officeCd != null && termId != null && reservationCd != null){
			order = this.reservationDao.selectDispOrderYearKarteReservation(companyCd, schOfficeCd, kaiinNo, year, officeCd, termId, reservationCd);
		}

		if(order == null)order = 0;

		map.put("order", order);

		order = order - (limit / 2);
		if(order < 0)order = 0;

		List<ReservationDto> karteReservationList = this.reservationDao.selectYearKarteReservation(companyCd, schOfficeCd, kaiinNo, year, order, limit);

		List<HashMap<String, Object>> karteMapList = this.reservationToMapList(karteReservationList);

		map.put("karteList", karteMapList);

		return JSON.encode( map );
	}

	/**
	 * 電子カルテ一覧
	 * @param companyCd
	 * @param officeCd
	 * @param kaiinNo
	 * @param year
	 * @param offset
	 * @param limit
	 * @return
	 */
	public String karteListResponse(Integer companyCd, Integer schOfficeCd, String kaiinNo, Integer year, Integer offset, Integer limit){

		if(schOfficeCd == 0)schOfficeCd = null;

		HashMap<String, Object> map = new HashMap<String, Object>();

		List<ReservationDto> karteReservationList = this.reservationDao.selectYearKarteReservation(companyCd, schOfficeCd, kaiinNo, year, offset, limit);

		List<HashMap<String, Object>> karteMapList = this.reservationToMapList(karteReservationList);

		map.put("karteList", karteMapList);

		return JSON.encode( map );
	}

	/**
	 * 予約リストをHashMapのリストに詰め替える
	 * @param karteReservationList
	 * @return
	 */
	private List<HashMap<String, Object>> reservationToMapList(List<ReservationDto> karteReservationList){

		List<HashMap<String, Object>> karteMapList = new ArrayList<HashMap<String, Object>>();

		Calendar cal = Calendar.getInstance();

		for(ReservationDto karteReservation : karteReservationList){

			HashMap<String, Object> karteMap = new HashMap<String, Object>();

			karteMap.put("order", karteReservation.getDispOrder());
			karteMap.put("o", karteReservation.getOfficeCd());
			karteMap.put("t", karteReservation.getTermId());
			karteMap.put("r", karteReservation.getReservationCd());
			karteMap.put("oName", karteReservation.getOfName());
			cal.setTime((Date)karteReservation.getReservationDate());
			karteMap.put("month", Integer.valueOf(cal.get(Calendar.MONTH) + 1));
			karteMap.put("day", Integer.valueOf(cal.get(Calendar.DAY_OF_MONTH)));
			karteMap.put("name", karteReservation.getAbbreviateName());
			karteMap.put("memoFlag", karteReservation.isKarteMemoFlag());
			karteMap.put("imageFlag", karteReservation.isKarteImageFlag());

			karteMapList.add(karteMap);
		}

		return karteMapList;

	}

	/**
	 * 電子カルテ詳細
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @return
	 */
	public String karteDetailResponse(Integer companyCd, Integer officeCd, String termId, Long reservationCd, String userId){

		HashMap<String, Object> map = new HashMap<String, Object>();

		KarteDto karte = this.karteDao.selectKarte(companyCd, officeCd, termId, reservationCd);

		KarteSettingDto karteSetting = this.karteSettingDao.selectKarteSetting(companyCd, officeCd);

		map.put("type", karteSetting.getKarteType());
		map.put("date", karte.getReservationDate());
		map.put("serverSave", karte.isImageServerSaveFlag());
		map.put("sex", karte.getKyaSex());
		map.put("imagePath1", karte.getImagePath1());
		map.put("imagePath2", karte.getImagePath2());
		map.put("imagePath3", karte.getImagePath3());
		map.put("imagePath4", karte.getImagePath4());
		map.put("image1LiveMembersDispFlag", karte.isImage1LiveMembersDispFlag());
		map.put("image2LiveMembersDispFlag", karte.isImage2LiveMembersDispFlag());
		map.put("image3LiveMembersDispFlag", karte.isImage3LiveMembersDispFlag());
		map.put("image4LiveMembersDispFlag", karte.isImage4LiveMembersDispFlag());
		getParamEx(companyCd, map, karte);

		map.put("memoText", karte.getMemoText());
		map.put("timestamp", karte.getTimestamp());
		map.put("oName", karte.getOfName());

		//予約明細(売上明細)・利用コースチケット
		List<HashMap<String, Object>> detailMapList = new ArrayList<HashMap<String, Object>>();
		List<HashMap<String, Object>> ticketMapList = new ArrayList<HashMap<String, Object>>();

		//売上があるか？
		SalesDto sales = this.salesDao.selectByReservationCd(companyCd, officeCd, termId, reservationCd);
		if(sales != null) {

			//売上があるときは売上明細を使用する
			List<SalesDetailsDto> detailList = this.salesDetailsDao.selectBySalesNo(companyCd, sales.getOfficeCd(), sales.getSalTermId(), sales.getSalesNo());

			for(SalesDetailsDto detail : detailList){

				HashMap<String, Object> detailMap = new HashMap<String, Object>();

				detailMap.put("name", detail.getSadGoodsName());
				detailMap.put("price", detail.getSadSaleProceeds() + detail.getSadUseCharge());

				detailMapList.add(detailMap);
			}

			map.put("detailList", detailMapList);

			//売上があるときは利用したコースチケットを使用する
			List<SalesCourseTicketsDetailsDto> ticketList = this.salesCourseTicketsDetailsDao.selectUsedBySalesNo(companyCd, sales.getOfficeCd(), sales.getSalTermId(), sales.getSalesNo());

			for(SalesCourseTicketsDetailsDto ticket : ticketList){

				HashMap<String, Object> ticketMap = new HashMap<String, Object>();

				ticketMap.put("name", ticket.getGoodsName());
				ticketMap.put("ticketName", ticket.getSalesRoundNo() + "." + ticket.getCtdName());
				ticketMap.put("price", ticket.getSaleProceeds());

				ticketMapList.add(ticketMap);
			}

			map.put("ticketList", ticketMapList);

		}else {

			//売上が無いときは予約明細を使用する
			List<ReservationDetailsDto> detailList = this.reservationDetailsDao.selectGoodsByReservation(companyCd, officeCd, termId, reservationCd, true);

			for(ReservationDetailsDto detail : detailList){

				HashMap<String, Object> detailMap = new HashMap<String, Object>();

				detailMap.put("name", detail.getGoodsName());
				detailMap.put("price", detail.getReservationGoodsPrice());

				detailMapList.add(detailMap);
			}

			map.put("detailList", detailMapList);

			//売上が無いときは予約したコースチケットを使用する
			List<SalesCourseTicketsDetailsDto> ticketList = this.salesCourseTicketsDetailsDao.selectByreservationCd(companyCd, officeCd, termId, reservationCd);

			for(SalesCourseTicketsDetailsDto ticket : ticketList){

				HashMap<String, Object> ticketMap = new HashMap<String, Object>();

				ticketMap.put("name", ticket.getGoodsName());
				ticketMap.put("ticketName", ticket.getSalesRoundNo() + "." + ticket.getCtdName());
				ticketMap.put("price", ticket.getSaleProceeds());

				ticketMapList.add(ticketMap);
			}

			map.put("ticketList", ticketMapList);

		}

		//特徴
		List<HashMap<String, Object>> featureMapList = new ArrayList<HashMap<String, Object>>();

		//電子カルテデータが存在するか？（存在しない場合過去に保存していない）
		boolean karteExists = this.karteDao.selectExistsKarte(companyCd, officeCd, termId, reservationCd);

		List<KarteFeatureBeautyDiagnosisDto> featureList = null;

		if(karteExists) {
			//電子カルテデータがある場合はそのデータからビューティー診断情報を取得する
			featureList = this.karteFeatureBeautyDiagnosisDao.selectKarteFeatureBeautyDiagnosisList(companyCd, officeCd, termId, reservationCd);
		}else {
			//電子カルテデータがない場合は予約日が一番新しい電子カルテデータを取得する
			KarteDto lastKarte = this.karteDao.selectLastKarteByKaiinNo(companyCd, officeCd, karte.getKaiinNo());
			if(lastKarte != null) {
				//予約日が一番新しい電子カルテデータからビューティー診断情報を取得する
				featureList = this.karteFeatureBeautyDiagnosisDao.selectKarteFeatureBeautyDiagnosisList(companyCd, officeCd, lastKarte.getTermId(), lastKarte.getReservationCd());
			}else {
				//予約日が一番新しい電子カルテデータもない場合は、該当する電子カルテデータでビューティー診断情報を取得する（ビューティー診断情報は初期状態）
				featureList = this.karteFeatureBeautyDiagnosisDao.selectKarteFeatureBeautyDiagnosisList(companyCd, officeCd, termId, reservationCd);
			}
		}

		for(KarteFeatureBeautyDiagnosisDto feature : featureList){

			HashMap<String, Object> featureMap = new HashMap<String, Object>();

			featureMap.put("titleCd", feature.getTitleCategoryCd());
			featureMap.put("titleName", feature.getTitleCategoryName());
			featureMap.put("titleOrder", feature.getTitleDspOrder());
			featureMap.put("titleKbn", feature.getTitleKbn());
			featureMap.put("detailsCd", feature.getDetailsCategoryCd());
			featureMap.put("detailsName", feature.getDetailsCategoryName());
			featureMap.put("detailsOrder", feature.getDetailsDspOrder());
			featureMap.put("detailsSelected", feature.isDetailsSelected());
			featureMap.put("freeAnswer", feature.getDetailsTextFreeAnswer());

			featureMapList.add(featureMap);
		}

		map.put("featureList", featureMapList);

		boolean editAuth = this.tenpoGroupMappingDao.isOfficeByUserId(companyCd, officeCd, userId);
		map.put("editAuth", editAuth);

		return JSON.encode( map );

	}

	/**
	 * 拡張分のレスポンスデータの設定
	 *
	 * @param companyCd
	 * @param map
	 * @param karte
	 */
	private void getParamEx(Integer companyCd, HashMap<String, Object> map, KarteDto karte) {
		int maxCnt = getImagesNum(companyCd);
		boolean videoMode = isVideoEntry(companyCd);
		for (int i = 0 ; i < maxCnt ; i++) {
			String pra1 = "videoPath" + String.format("%02d", i + 1);
			String pra2 = "imagePath" + String.format("%02d", i + 1);
			String pra3 = "image" + String.format("%02d", i + 1) + "LiveMembersDispFlag";
			if (map != null) {
				if (videoMode) {
					map.put(pra1, karte.getVideoPath(i + 1));
				}
				if (i >= 4) {
					map.put(pra2, karte.getImagePath(i + 1));
					map.put(pra3, karte.isImageLiveMembersDispFlag(i + 1));
				}
			}
		}
	}

	/**
	 * 電子カルテ画像一覧
	 * @param companyCd
	 * @param schOfficeCd
	 * @param kaiinNo
	 * @param offset
	 * @param startDate
	 * @param endDate
	 * @return
	 * @throws Exception
	 */
	public String karteImageListResponse(Integer companyCd, Integer schOfficeCd, String kaiinNo, Timestamp startDate, Timestamp endDate, Integer offset) throws Exception{

		if(!this.isCustomizeImegelist(companyCd)) {
			throw new Exception("電子カルテ画像一覧カスタマイズ無効状態で電子カルテ画像一覧のアクセス companyCd:" + companyCd.toString());
		}

		if(schOfficeCd == 0)schOfficeCd = null;

		HashMap<String, Object> map = new HashMap<String, Object>();

		Integer count = this.karteDao.selectCountKarteImageList(companyCd, schOfficeCd, kaiinNo, startDate, endDate);

		map.put("count", count);

		List<KarteDto> karteImageList = this.karteDao.selectKarteImageList(companyCd, schOfficeCd, kaiinNo, startDate, endDate, offset, KARTE_IMAGE_LIST_LIMIT);

		List<HashMap<String, Object>> karteImageMapList = new ArrayList<HashMap<String, Object>>();

		for(KarteDto karteDto : karteImageList) {

			HashMap<String, Object> karteImageMap = new HashMap<String, Object>();

			karteImageMap.put("order", karteDto.getDispOrder());
			karteImageMap.put("o", karteDto.getOfficeCd());
			karteImageMap.put("t", karteDto.getTermId());
			karteImageMap.put("r", karteDto.getReservationCd());
			karteImageMap.put("oName", karteDto.getOfName());
			karteImageMap.put("date", karteDto.getReservationDate());
			karteImageMap.put("serverSave", karteDto.isImageServerSaveFlag());

			if(!GrStr.isBlank(karteDto.getImagePath1()))karteImageMap.put("imagePath1", karteDto.getImagePath1());
			if(!GrStr.isBlank(karteDto.getImagePath2()))karteImageMap.put("imagePath2", karteDto.getImagePath2());
			if(!GrStr.isBlank(karteDto.getImagePath3()))karteImageMap.put("imagePath3", karteDto.getImagePath3());
			if(!GrStr.isBlank(karteDto.getImagePath4()))karteImageMap.put("imagePath4", karteDto.getImagePath4());

			int maxCnt = getImagesNum(companyCd);
			for (int i = 4 ; i < maxCnt ; i++) {
				String pra = "imagePath" + String.format("%02d", i + 1);
				if(!GrStr.isBlank(karteDto.getImagePath(i + 1)))karteImageMap.put(pra, karteDto.getImagePath(i + 1));
			}

			karteImageMapList.add(karteImageMap);

		}

		map.put("karteList", karteImageMapList);

		return JSON.encode( map );
	}

	/**
	 * カルテ画像のパスを取得
	 * @param companyCd
	 * @param officeCd
	 * @param imagePath
	 * @return
	 * @throws IOException
	 */
	public String karteImagePath(Integer companyCd, Integer officeCd, String imagePath) throws IOException{

		String path =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
			File.separator +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator  +
			companyCd.toString() +
			File.separator  +
			HmConst.OFFICE_FOLDER_NAME +
			File.separator  +
			officeCd.toString() +
			File.separator  +
			HmConst.TABLET_HISTORY_FOLDER_NAME +
			File.separator  +
			imagePath;

		return path;

	}

	/**
	 * カルテ保存
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param reservationCd
	 * @param userId
	 * @param serverSave
	 * @param timestamp
	 * @param imageDefault1
	 * @param imageDefault2
	 * @param imageDefault3
	 * @param imageDefault4
	 * @param image1LiveMembersDispFlag
	 * @param image2LiveMembersDispFlag
	 * @param image3LiveMembersDispFlag
	 * @param image4LiveMembersDispFlag
	 * @param imagePath1
	 * @param imagePath2
	 * @param imagePath3
	 * @param imagePath4
	 * @param memoText
	 * @param uploadImage
	 * @param featureListJson
	 * @param imagePathEx
	 * @param imageLiveMembersDispFlagEx
	 * @param videoPathEx
	 * @return
	 * @throws Exception
	 */
	public String karteSave(Integer companyCd, Integer officeCd, String termId, Long reservationCd, String userId, boolean serverSave, Timestamp timestamp,
			boolean imageDefault1, boolean imageDefault2, boolean imageDefault3, boolean imageDefault4,
			boolean image1LiveMembersDispFlag, boolean image2LiveMembersDispFlag, boolean image3LiveMembersDispFlag, boolean image4LiveMembersDispFlag,
			boolean image05LiveMembersDispFlag, boolean image06LiveMembersDispFlag, boolean image07LiveMembersDispFlag,
			boolean image08LiveMembersDispFlag, boolean image09LiveMembersDispFlag, boolean image10LiveMembersDispFlag,
			boolean image11LiveMembersDispFlag, boolean image12LiveMembersDispFlag, boolean image13LiveMembersDispFlag,
			boolean image14LiveMembersDispFlag, boolean image15LiveMembersDispFlag, boolean image16LiveMembersDispFlag,
			boolean image17LiveMembersDispFlag, boolean image18LiveMembersDispFlag, boolean image19LiveMembersDispFlag,
			boolean image20LiveMembersDispFlag, boolean image21LiveMembersDispFlag, boolean image22LiveMembersDispFlag,
			boolean image23LiveMembersDispFlag, boolean image24LiveMembersDispFlag, boolean image25LiveMembersDispFlag,
			boolean image26LiveMembersDispFlag, boolean image27LiveMembersDispFlag, boolean image28LiveMembersDispFlag,
			boolean image29LiveMembersDispFlag, boolean image30LiveMembersDispFlag, boolean image31LiveMembersDispFlag,
			boolean image32LiveMembersDispFlag, boolean image33LiveMembersDispFlag, boolean image34LiveMembersDispFlag,
			boolean image35LiveMembersDispFlag, boolean image36LiveMembersDispFlag, boolean image37LiveMembersDispFlag,
			boolean image38LiveMembersDispFlag, boolean image39LiveMembersDispFlag, boolean image40LiveMembersDispFlag,
			boolean image41LiveMembersDispFlag, boolean image42LiveMembersDispFlag, boolean image43LiveMembersDispFlag,
			boolean image44LiveMembersDispFlag, boolean image45LiveMembersDispFlag, boolean image46LiveMembersDispFlag,
			boolean image47LiveMembersDispFlag, boolean image48LiveMembersDispFlag, boolean image49LiveMembersDispFlag,
			boolean image50LiveMembersDispFlag,
			String imagePath1, String imagePath2, String imagePath3, String imagePath4, String imagePath05,
			String imagePath06, String imagePath07, String imagePath08, String imagePath09, String imagePath10,
			String imagePath11, String imagePath12, String imagePath13, String imagePath14, String imagePath15,
			String imagePath16, String imagePath17, String imagePath18, String imagePath19, String imagePath20,
			String imagePath21, String imagePath22, String imagePath23, String imagePath24, String imagePath25,
			String imagePath26, String imagePath27, String imagePath28, String imagePath29, String imagePath30,
			String imagePath31, String imagePath32, String imagePath33, String imagePath34, String imagePath35,
			String imagePath36, String imagePath37, String imagePath38, String imagePath39, String imagePath40,
			String imagePath41, String imagePath42, String imagePath43, String imagePath44, String imagePath45,
			String imagePath46, String imagePath47, String imagePath48, String imagePath49, String imagePath50,
			String videoPath01, String videoPath02, String videoPath03, String videoPath04, String videoPath05,
			String videoPath06, String videoPath07, String videoPath08, String videoPath09, String videoPath10,
			String videoPath11, String videoPath12, String videoPath13, String videoPath14, String videoPath15,
			String videoPath16, String videoPath17, String videoPath18, String videoPath19, String videoPath20,
			String videoPath21, String videoPath22, String videoPath23, String videoPath24, String videoPath25,
			String videoPath26, String videoPath27, String videoPath28, String videoPath29, String videoPath30,
			String videoPath31, String videoPath32, String videoPath33, String videoPath34, String videoPath35,
			String videoPath36, String videoPath37, String videoPath38, String videoPath39, String videoPath40,
			String videoPath41, String videoPath42, String videoPath43, String videoPath44, String videoPath45,
			String videoPath46, String videoPath47, String videoPath48, String videoPath49, String videoPath50,
			String memoText, HashMap<String, File> uploadImage, String featureListJson/*,
			String[] imagePathEx, boolean[] imageLiveMembersDispFlagEx, String[] videoPathEx*/) throws Exception{

//		logger.info("image1LiveMembersDispFlag:" + String.valueOf(image1LiveMembersDispFlag) +
//				" image2LiveMembersDispFlag:" + String.valueOf(image2LiveMembersDispFlag) +
//				" image3LiveMembersDispFlag:" + String.valueOf(image3LiveMembersDispFlag) +
//				" image4LiveMembersDispFlag:" + String.valueOf(image4LiveMembersDispFlag) +
//				" image05LiveMembersDispFlag:" + String.valueOf(image05LiveMembersDispFlag) +
//				" image06LiveMembersDispFlag:" + String.valueOf(image06LiveMembersDispFlag) +
//				" image07LiveMembersDispFlag:" + String.valueOf(image07LiveMembersDispFlag) +
//				" image08LiveMembersDispFlag:" + String.valueOf(image08LiveMembersDispFlag) +
//				" image09LiveMembersDispFlag:" + String.valueOf(image09LiveMembersDispFlag) +
//				" image10LiveMembersDispFlag:" + String.valueOf(image10LiveMembersDispFlag) +
//				" image11LiveMembersDispFlag:" + String.valueOf(image11LiveMembersDispFlag) +
//				" image12LiveMembersDispFlag:" + String.valueOf(image12LiveMembersDispFlag) +
//				" image13LiveMembersDispFlag:" + String.valueOf(image13LiveMembersDispFlag) +
//				" image14LiveMembersDispFlag:" + String.valueOf(image14LiveMembersDispFlag) +
//				" image15LiveMembersDispFlag:" + String.valueOf(image15LiveMembersDispFlag) +
//				" image16LiveMembersDispFlag:" + String.valueOf(image16LiveMembersDispFlag) +
//				" image17LiveMembersDispFlag:" + String.valueOf(image17LiveMembersDispFlag) +
//				" image18LiveMembersDispFlag:" + String.valueOf(image18LiveMembersDispFlag) +
//				" image19LiveMembersDispFlag:" + String.valueOf(image19LiveMembersDispFlag) +
//				" image20LiveMembersDispFlag:" + String.valueOf(image20LiveMembersDispFlag) +
//				" image21LiveMembersDispFlag:" + String.valueOf(image21LiveMembersDispFlag) +
//				" image22LiveMembersDispFlag:" + String.valueOf(image22LiveMembersDispFlag) +
//				" image23LiveMembersDispFlag:" + String.valueOf(image23LiveMembersDispFlag) +
//				" image24LiveMembersDispFlag:" + String.valueOf(image24LiveMembersDispFlag) +
//				" image25LiveMembersDispFlag:" + String.valueOf(image25LiveMembersDispFlag) +
//				" image26LiveMembersDispFlag:" + String.valueOf(image26LiveMembersDispFlag) +
//				" image27LiveMembersDispFlag:" + String.valueOf(image27LiveMembersDispFlag) +
//				" image28LiveMembersDispFlag:" + String.valueOf(image28LiveMembersDispFlag) +
//				" image29LiveMembersDispFlag:" + String.valueOf(image29LiveMembersDispFlag) +
//				" image30LiveMembersDispFlag:" + String.valueOf(image30LiveMembersDispFlag) +
//				" image31LiveMembersDispFlag:" + String.valueOf(image31LiveMembersDispFlag) +
//				" image32LiveMembersDispFlag:" + String.valueOf(image32LiveMembersDispFlag) +
//				" image33LiveMembersDispFlag:" + String.valueOf(image33LiveMembersDispFlag) +
//				" image34LiveMembersDispFlag:" + String.valueOf(image34LiveMembersDispFlag) +
//				" image35LiveMembersDispFlag:" + String.valueOf(image35LiveMembersDispFlag) +
//				" image36LiveMembersDispFlag:" + String.valueOf(image36LiveMembersDispFlag) +
//				" image37LiveMembersDispFlag:" + String.valueOf(image37LiveMembersDispFlag) +
//				" image38LiveMembersDispFlag:" + String.valueOf(image38LiveMembersDispFlag) +
//				" image39LiveMembersDispFlag:" + String.valueOf(image39LiveMembersDispFlag) +
//				" image40LiveMembersDispFlag:" + String.valueOf(image40LiveMembersDispFlag) +
//				" image41LiveMembersDispFlag:" + String.valueOf(image41LiveMembersDispFlag) +
//				" image42LiveMembersDispFlag:" + String.valueOf(image42LiveMembersDispFlag) +
//				" image43LiveMembersDispFlag:" + String.valueOf(image43LiveMembersDispFlag) +
//				" image44LiveMembersDispFlag:" + String.valueOf(image44LiveMembersDispFlag) +
//				" image45LiveMembersDispFlag:" + String.valueOf(image45LiveMembersDispFlag) +
//				" image46LiveMembersDispFlag:" + String.valueOf(image46LiveMembersDispFlag) +
//				" image47LiveMembersDispFlag:" + String.valueOf(image47LiveMembersDispFlag) +
//				" image48LiveMembersDispFlag:" + String.valueOf(image48LiveMembersDispFlag) +
//				" image49LiveMembersDispFlag:" + String.valueOf(image49LiveMembersDispFlag) +
//				" image50LiveMembersDispFlag:" + String.valueOf(image50LiveMembersDispFlag));


		if(!this.tenpoGroupMappingDao.isOfficeByUserId(companyCd, officeCd, userId)) {
			throw new Exception("所属外の電子カルテ保存 companyCd:" + companyCd.toString() + " officeCd:" + officeCd + " userId:" + userId);
		}

		this.karteImageBackupFlag = HmConst.PARAM_ON.equals(this.hmCommonLogic.getStrParam(companyCd, null, HmConst.PARAM_HMMS08200_KARTE_IMAGE_BACKUP));

		ReservationDto reservation = this.reservationDao.selectById(companyCd, officeCd, termId, reservationCd);

		if(reservation == null){
			throw new Exception("電子カルテの親の予約が存在しないエラー " +
					"companyCd:" + companyCd.toString() + " officeCd:" + officeCd.toString() + " termId:" + termId + " reservationCd:" + reservationCd.toString());
		}

		KarteDto karte = this.karteDao.selectById(companyCd, officeCd, termId, reservationCd);

		if(karte == null){
			//INSERT
			karte = new KarteDto();
			karte.setCompanyCd(companyCd);
			karte.setOfficeCd(officeCd);
			karte.setTermId(termId);
			karte.setReservationCd(reservationCd);
			karte.setImageServerSaveFlag(serverSave);
			karte.setMemoText(memoText);
			karte.setRegUser(userId);
			karte.setRegDate(GrDate.getSysTimestamp());
			karte.setUpdUser(userId);
			karte.setTimestamp(GrDate.getSysTimestamp());

			karte.setImage1LiveMembersDispFlag(image1LiveMembersDispFlag);
			karte.setImage2LiveMembersDispFlag(image2LiveMembersDispFlag);
			karte.setImage3LiveMembersDispFlag(image3LiveMembersDispFlag);
			karte.setImage4LiveMembersDispFlag(image4LiveMembersDispFlag);

			// #1345 JEPC様カスタマイズ案件(iOS版電子カルテ)
//			setImageLiveMembersDispFlagEx(companyCd, karte, imageLiveMembersDispFlagEx);
			karte.setImage05LiveMembersDispFlag(image05LiveMembersDispFlag);
			karte.setImage06LiveMembersDispFlag(image06LiveMembersDispFlag);
			karte.setImage07LiveMembersDispFlag(image07LiveMembersDispFlag);
			karte.setImage08LiveMembersDispFlag(image08LiveMembersDispFlag);
			karte.setImage09LiveMembersDispFlag(image09LiveMembersDispFlag);
			karte.setImage10LiveMembersDispFlag(image10LiveMembersDispFlag);
			karte.setImage11LiveMembersDispFlag(image11LiveMembersDispFlag);
			karte.setImage12LiveMembersDispFlag(image12LiveMembersDispFlag);
			karte.setImage13LiveMembersDispFlag(image13LiveMembersDispFlag);
			karte.setImage14LiveMembersDispFlag(image14LiveMembersDispFlag);
			karte.setImage15LiveMembersDispFlag(image15LiveMembersDispFlag);
			karte.setImage16LiveMembersDispFlag(image16LiveMembersDispFlag);
			karte.setImage17LiveMembersDispFlag(image17LiveMembersDispFlag);
			karte.setImage18LiveMembersDispFlag(image18LiveMembersDispFlag);
			karte.setImage19LiveMembersDispFlag(image19LiveMembersDispFlag);
			karte.setImage20LiveMembersDispFlag(image20LiveMembersDispFlag);
			karte.setImage21LiveMembersDispFlag(image21LiveMembersDispFlag);
			karte.setImage22LiveMembersDispFlag(image22LiveMembersDispFlag);
			karte.setImage23LiveMembersDispFlag(image23LiveMembersDispFlag);
			karte.setImage24LiveMembersDispFlag(image24LiveMembersDispFlag);
			karte.setImage25LiveMembersDispFlag(image25LiveMembersDispFlag);
			karte.setImage26LiveMembersDispFlag(image26LiveMembersDispFlag);
			karte.setImage27LiveMembersDispFlag(image27LiveMembersDispFlag);
			karte.setImage28LiveMembersDispFlag(image28LiveMembersDispFlag);
			karte.setImage29LiveMembersDispFlag(image29LiveMembersDispFlag);
			karte.setImage30LiveMembersDispFlag(image30LiveMembersDispFlag);
			karte.setImage31LiveMembersDispFlag(image31LiveMembersDispFlag);
			karte.setImage32LiveMembersDispFlag(image32LiveMembersDispFlag);
			karte.setImage33LiveMembersDispFlag(image33LiveMembersDispFlag);
			karte.setImage34LiveMembersDispFlag(image34LiveMembersDispFlag);
			karte.setImage35LiveMembersDispFlag(image35LiveMembersDispFlag);
			karte.setImage36LiveMembersDispFlag(image36LiveMembersDispFlag);
			karte.setImage37LiveMembersDispFlag(image37LiveMembersDispFlag);
			karte.setImage38LiveMembersDispFlag(image38LiveMembersDispFlag);
			karte.setImage39LiveMembersDispFlag(image39LiveMembersDispFlag);
			karte.setImage40LiveMembersDispFlag(image40LiveMembersDispFlag);
			karte.setImage41LiveMembersDispFlag(image41LiveMembersDispFlag);
			karte.setImage42LiveMembersDispFlag(image42LiveMembersDispFlag);
			karte.setImage43LiveMembersDispFlag(image43LiveMembersDispFlag);
			karte.setImage44LiveMembersDispFlag(image44LiveMembersDispFlag);
			karte.setImage45LiveMembersDispFlag(image45LiveMembersDispFlag);
			karte.setImage46LiveMembersDispFlag(image46LiveMembersDispFlag);
			karte.setImage47LiveMembersDispFlag(image47LiveMembersDispFlag);
			karte.setImage48LiveMembersDispFlag(image48LiveMembersDispFlag);
			karte.setImage49LiveMembersDispFlag(image49LiveMembersDispFlag);
			karte.setImage50LiveMembersDispFlag(image50LiveMembersDispFlag);

			karte.setImagePath1(null);
			karte.setImagePath2(null);
			karte.setImagePath3(null);
			karte.setImagePath4(null);

			// #1345 JEPC様カスタマイズ案件(iOS版電子カルテ)
//			setImagePathEx(companyCd, karte, null);
//			setVideoPathEx(companyCd, karte, null);
			karte.setImagePath05(null);
			karte.setImagePath06(null);
			karte.setImagePath07(null);
			karte.setImagePath08(null);
			karte.setImagePath09(null);
			karte.setImagePath10(null);
			karte.setImagePath11(null);
			karte.setImagePath12(null);
			karte.setImagePath13(null);
			karte.setImagePath14(null);
			karte.setImagePath15(null);
			karte.setImagePath16(null);
			karte.setImagePath17(null);
			karte.setImagePath18(null);
			karte.setImagePath19(null);
			karte.setImagePath20(null);
			karte.setImagePath21(null);
			karte.setImagePath22(null);
			karte.setImagePath23(null);
			karte.setImagePath24(null);
			karte.setImagePath25(null);
			karte.setImagePath26(null);
			karte.setImagePath27(null);
			karte.setImagePath28(null);
			karte.setImagePath29(null);
			karte.setImagePath30(null);
			karte.setImagePath31(null);
			karte.setImagePath32(null);
			karte.setImagePath33(null);
			karte.setImagePath34(null);
			karte.setImagePath35(null);
			karte.setImagePath36(null);
			karte.setImagePath37(null);
			karte.setImagePath38(null);
			karte.setImagePath39(null);
			karte.setImagePath40(null);
			karte.setImagePath41(null);
			karte.setImagePath42(null);
			karte.setImagePath43(null);
			karte.setImagePath44(null);
			karte.setImagePath45(null);
			karte.setImagePath46(null);
			karte.setImagePath47(null);
			karte.setImagePath48(null);
			karte.setImagePath49(null);
			karte.setImagePath50(null);
			karte.setVideoPath01(videoPath01);
			karte.setVideoPath02(videoPath02);
			karte.setVideoPath03(videoPath03);
			karte.setVideoPath04(videoPath04);
			karte.setVideoPath05(videoPath05);
			karte.setVideoPath06(videoPath06);
			karte.setVideoPath07(videoPath07);
			karte.setVideoPath08(videoPath08);
			karte.setVideoPath09(videoPath09);
			karte.setVideoPath10(videoPath10);
			karte.setVideoPath11(videoPath11);
			karte.setVideoPath12(videoPath12);
			karte.setVideoPath13(videoPath13);
			karte.setVideoPath14(videoPath14);
			karte.setVideoPath15(videoPath15);
			karte.setVideoPath16(videoPath16);
			karte.setVideoPath17(videoPath17);
			karte.setVideoPath18(videoPath18);
			karte.setVideoPath19(videoPath19);
			karte.setVideoPath20(videoPath20);
			karte.setVideoPath21(videoPath21);
			karte.setVideoPath22(videoPath22);
			karte.setVideoPath23(videoPath23);
			karte.setVideoPath24(videoPath24);
			karte.setVideoPath25(videoPath25);
			karte.setVideoPath26(videoPath26);
			karte.setVideoPath27(videoPath27);
			karte.setVideoPath28(videoPath28);
			karte.setVideoPath29(videoPath29);
			karte.setVideoPath30(videoPath30);
			karte.setVideoPath31(videoPath31);
			karte.setVideoPath32(videoPath32);
			karte.setVideoPath33(videoPath33);
			karte.setVideoPath34(videoPath34);
			karte.setVideoPath35(videoPath35);
			karte.setVideoPath36(videoPath36);
			karte.setVideoPath37(videoPath37);
			karte.setVideoPath38(videoPath38);
			karte.setVideoPath39(videoPath39);
			karte.setVideoPath40(videoPath40);
			karte.setVideoPath41(videoPath41);
			karte.setVideoPath42(videoPath42);
			karte.setVideoPath43(videoPath43);
			karte.setVideoPath44(videoPath44);
			karte.setVideoPath45(videoPath45);
			karte.setVideoPath46(videoPath46);
			karte.setVideoPath47(videoPath47);
			karte.setVideoPath48(videoPath48);
			karte.setVideoPath49(videoPath49);
			karte.setVideoPath50(videoPath50);

			this.saveKarteImage(karte, uploadImage, imageDefault1, imageDefault2, imageDefault3, imageDefault4, userId,
					imagePath05, imagePath06, imagePath07, imagePath08, imagePath09, imagePath10, imagePath11,
					imagePath12, imagePath13, imagePath14, imagePath15, imagePath16, imagePath17, imagePath18,
					imagePath19, imagePath20, imagePath21, imagePath22, imagePath23, imagePath24, imagePath25,
					imagePath26, imagePath27, imagePath28, imagePath29, imagePath30, imagePath31, imagePath32,
					imagePath33, imagePath34, imagePath35, imagePath36, imagePath37, imagePath38, imagePath39,
					imagePath40, imagePath41, imagePath42, imagePath43, imagePath44, imagePath45, imagePath46,
					imagePath47, imagePath48, imagePath49, imagePath50);
			if(!serverSave){
				karte.setImagePath1(imagePath1);
				karte.setImagePath2(imagePath2);
				karte.setImagePath3(imagePath3);
				karte.setImagePath4(imagePath4);
				// #1345 JEPC様カスタマイズ案件(iOS版電子カルテ)
//				setImagePathEx(companyCd, karte, imagePathEx);
//				setVideoPathEx(companyCd, karte, videoPathEx);
				karte.setImagePath05(imagePath05);
				karte.setImagePath06(imagePath06);
				karte.setImagePath07(imagePath07);
				karte.setImagePath08(imagePath08);
				karte.setImagePath09(imagePath09);
				karte.setImagePath10(imagePath10);
				karte.setImagePath11(imagePath11);
				karte.setImagePath12(imagePath12);
				karte.setImagePath13(imagePath13);
				karte.setImagePath14(imagePath14);
				karte.setImagePath15(imagePath15);
				karte.setImagePath16(imagePath16);
				karte.setImagePath17(imagePath17);
				karte.setImagePath18(imagePath18);
				karte.setImagePath19(imagePath19);
				karte.setImagePath20(imagePath20);
				karte.setImagePath21(imagePath21);
				karte.setImagePath22(imagePath22);
				karte.setImagePath23(imagePath23);
				karte.setImagePath24(imagePath24);
				karte.setImagePath25(imagePath25);
				karte.setImagePath26(imagePath26);
				karte.setImagePath27(imagePath27);
				karte.setImagePath28(imagePath28);
				karte.setImagePath29(imagePath29);
				karte.setImagePath30(imagePath30);
				karte.setImagePath31(imagePath31);
				karte.setImagePath32(imagePath32);
				karte.setImagePath33(imagePath33);
				karte.setImagePath34(imagePath34);
				karte.setImagePath35(imagePath35);
				karte.setImagePath36(imagePath36);
				karte.setImagePath37(imagePath37);
				karte.setImagePath38(imagePath38);
				karte.setImagePath39(imagePath39);
				karte.setImagePath40(imagePath40);
				karte.setImagePath41(imagePath41);
				karte.setImagePath42(imagePath42);
				karte.setImagePath43(imagePath43);
				karte.setImagePath44(imagePath44);
				karte.setImagePath45(imagePath45);
				karte.setImagePath46(imagePath46);
				karte.setImagePath47(imagePath47);
				karte.setImagePath48(imagePath48);
				karte.setImagePath49(imagePath49);
				karte.setImagePath50(imagePath50);
				karte.setVideoPath01(videoPath01);
				karte.setVideoPath02(videoPath02);
				karte.setVideoPath03(videoPath03);
				karte.setVideoPath04(videoPath04);
				karte.setVideoPath05(videoPath05);
				karte.setVideoPath06(videoPath06);
				karte.setVideoPath07(videoPath07);
				karte.setVideoPath08(videoPath08);
				karte.setVideoPath09(videoPath09);
				karte.setVideoPath10(videoPath10);
				karte.setVideoPath11(videoPath11);
				karte.setVideoPath12(videoPath12);
				karte.setVideoPath13(videoPath13);
				karte.setVideoPath14(videoPath14);
				karte.setVideoPath15(videoPath15);
				karte.setVideoPath16(videoPath16);
				karte.setVideoPath17(videoPath17);
				karte.setVideoPath18(videoPath18);
				karte.setVideoPath19(videoPath19);
				karte.setVideoPath20(videoPath20);
				karte.setVideoPath21(videoPath21);
				karte.setVideoPath22(videoPath22);
				karte.setVideoPath23(videoPath23);
				karte.setVideoPath24(videoPath24);
				karte.setVideoPath25(videoPath25);
				karte.setVideoPath26(videoPath26);
				karte.setVideoPath27(videoPath27);
				karte.setVideoPath28(videoPath28);
				karte.setVideoPath29(videoPath29);
				karte.setVideoPath30(videoPath30);
				karte.setVideoPath31(videoPath31);
				karte.setVideoPath32(videoPath32);
				karte.setVideoPath33(videoPath33);
				karte.setVideoPath34(videoPath34);
				karte.setVideoPath35(videoPath35);
				karte.setVideoPath36(videoPath36);
				karte.setVideoPath37(videoPath37);
				karte.setVideoPath38(videoPath38);
				karte.setVideoPath39(videoPath39);
				karte.setVideoPath40(videoPath40);
				karte.setVideoPath41(videoPath41);
				karte.setVideoPath42(videoPath42);
				karte.setVideoPath43(videoPath43);
				karte.setVideoPath44(videoPath44);
				karte.setVideoPath45(videoPath45);
				karte.setVideoPath46(videoPath46);
				karte.setVideoPath47(videoPath47);
				karte.setVideoPath48(videoPath48);
				karte.setVideoPath49(videoPath49);
				karte.setVideoPath50(videoPath50);
			}

			this.karteDao.insert(karte);

		}else{
			//UPDATE
			if(karte.getTimestamp().getTime() != timestamp.getTime()){
				return Hmms08200Page.KARTE_SAVE_EXCLUSIVE;
			}
			karte.setImageServerSaveFlag(serverSave);
			karte.setMemoText(memoText);

			karte.setUpdUser(userId);

			karte.setImage1LiveMembersDispFlag(image1LiveMembersDispFlag);
			karte.setImage2LiveMembersDispFlag(image2LiveMembersDispFlag);
			karte.setImage3LiveMembersDispFlag(image3LiveMembersDispFlag);
			karte.setImage4LiveMembersDispFlag(image4LiveMembersDispFlag);

			// #1345 JEPC様カスタマイズ案件(iOS版電子カルテ)
//			setImageLiveMembersDispFlagEx(companyCd, karte, imageLiveMembersDispFlagEx);
			karte.setImage05LiveMembersDispFlag(image05LiveMembersDispFlag);
			karte.setImage06LiveMembersDispFlag(image06LiveMembersDispFlag);
			karte.setImage07LiveMembersDispFlag(image07LiveMembersDispFlag);
			karte.setImage08LiveMembersDispFlag(image08LiveMembersDispFlag);
			karte.setImage09LiveMembersDispFlag(image09LiveMembersDispFlag);
			karte.setImage10LiveMembersDispFlag(image10LiveMembersDispFlag);
			karte.setImage11LiveMembersDispFlag(image11LiveMembersDispFlag);
			karte.setImage12LiveMembersDispFlag(image12LiveMembersDispFlag);
			karte.setImage13LiveMembersDispFlag(image13LiveMembersDispFlag);
			karte.setImage14LiveMembersDispFlag(image14LiveMembersDispFlag);
			karte.setImage15LiveMembersDispFlag(image15LiveMembersDispFlag);
			karte.setImage16LiveMembersDispFlag(image16LiveMembersDispFlag);
			karte.setImage17LiveMembersDispFlag(image17LiveMembersDispFlag);
			karte.setImage18LiveMembersDispFlag(image18LiveMembersDispFlag);
			karte.setImage19LiveMembersDispFlag(image19LiveMembersDispFlag);
			karte.setImage20LiveMembersDispFlag(image20LiveMembersDispFlag);
			karte.setImage21LiveMembersDispFlag(image21LiveMembersDispFlag);
			karte.setImage22LiveMembersDispFlag(image22LiveMembersDispFlag);
			karte.setImage23LiveMembersDispFlag(image23LiveMembersDispFlag);
			karte.setImage24LiveMembersDispFlag(image24LiveMembersDispFlag);
			karte.setImage25LiveMembersDispFlag(image25LiveMembersDispFlag);
			karte.setImage26LiveMembersDispFlag(image26LiveMembersDispFlag);
			karte.setImage27LiveMembersDispFlag(image27LiveMembersDispFlag);
			karte.setImage28LiveMembersDispFlag(image28LiveMembersDispFlag);
			karte.setImage29LiveMembersDispFlag(image29LiveMembersDispFlag);
			karte.setImage30LiveMembersDispFlag(image30LiveMembersDispFlag);
			karte.setImage31LiveMembersDispFlag(image31LiveMembersDispFlag);
			karte.setImage32LiveMembersDispFlag(image32LiveMembersDispFlag);
			karte.setImage33LiveMembersDispFlag(image33LiveMembersDispFlag);
			karte.setImage34LiveMembersDispFlag(image34LiveMembersDispFlag);
			karte.setImage35LiveMembersDispFlag(image35LiveMembersDispFlag);
			karte.setImage36LiveMembersDispFlag(image36LiveMembersDispFlag);
			karte.setImage37LiveMembersDispFlag(image37LiveMembersDispFlag);
			karte.setImage38LiveMembersDispFlag(image38LiveMembersDispFlag);
			karte.setImage39LiveMembersDispFlag(image39LiveMembersDispFlag);
			karte.setImage40LiveMembersDispFlag(image40LiveMembersDispFlag);
			karte.setImage41LiveMembersDispFlag(image41LiveMembersDispFlag);
			karte.setImage42LiveMembersDispFlag(image42LiveMembersDispFlag);
			karte.setImage43LiveMembersDispFlag(image43LiveMembersDispFlag);
			karte.setImage44LiveMembersDispFlag(image44LiveMembersDispFlag);
			karte.setImage45LiveMembersDispFlag(image45LiveMembersDispFlag);
			karte.setImage46LiveMembersDispFlag(image46LiveMembersDispFlag);
			karte.setImage47LiveMembersDispFlag(image47LiveMembersDispFlag);
			karte.setImage48LiveMembersDispFlag(image48LiveMembersDispFlag);
			karte.setImage49LiveMembersDispFlag(image49LiveMembersDispFlag);
			karte.setImage50LiveMembersDispFlag(image50LiveMembersDispFlag);
			karte.setVideoPath01(videoPath01);
			karte.setVideoPath02(videoPath02);
			karte.setVideoPath03(videoPath03);
			karte.setVideoPath04(videoPath04);
			karte.setVideoPath05(videoPath05);
			karte.setVideoPath06(videoPath06);
			karte.setVideoPath07(videoPath07);
			karte.setVideoPath08(videoPath08);
			karte.setVideoPath09(videoPath09);
			karte.setVideoPath10(videoPath10);
			karte.setVideoPath11(videoPath11);
			karte.setVideoPath12(videoPath12);
			karte.setVideoPath13(videoPath13);
			karte.setVideoPath14(videoPath14);
			karte.setVideoPath15(videoPath15);
			karte.setVideoPath16(videoPath16);
			karte.setVideoPath17(videoPath17);
			karte.setVideoPath18(videoPath18);
			karte.setVideoPath19(videoPath19);
			karte.setVideoPath20(videoPath20);
			karte.setVideoPath21(videoPath21);
			karte.setVideoPath22(videoPath22);
			karte.setVideoPath23(videoPath23);
			karte.setVideoPath24(videoPath24);
			karte.setVideoPath25(videoPath25);
			karte.setVideoPath26(videoPath26);
			karte.setVideoPath27(videoPath27);
			karte.setVideoPath28(videoPath28);
			karte.setVideoPath29(videoPath29);
			karte.setVideoPath30(videoPath30);
			karte.setVideoPath31(videoPath31);
			karte.setVideoPath32(videoPath32);
			karte.setVideoPath33(videoPath33);
			karte.setVideoPath34(videoPath34);
			karte.setVideoPath35(videoPath35);
			karte.setVideoPath36(videoPath36);
			karte.setVideoPath37(videoPath37);
			karte.setVideoPath38(videoPath38);
			karte.setVideoPath39(videoPath39);
			karte.setVideoPath40(videoPath40);
			karte.setVideoPath41(videoPath41);
			karte.setVideoPath42(videoPath42);
			karte.setVideoPath43(videoPath43);
			karte.setVideoPath44(videoPath44);
			karte.setVideoPath45(videoPath45);
			karte.setVideoPath46(videoPath46);
			karte.setVideoPath47(videoPath47);
			karte.setVideoPath48(videoPath48);
			karte.setVideoPath49(videoPath49);
			karte.setVideoPath50(videoPath50);

			this.saveKarteImage(karte, uploadImage, imageDefault1, imageDefault2, imageDefault3, imageDefault4, userId,
					imagePath05, imagePath06, imagePath07, imagePath08, imagePath09, imagePath10, imagePath11,
					imagePath12, imagePath13, imagePath14, imagePath15, imagePath16, imagePath17, imagePath18,
					imagePath19, imagePath20, imagePath21, imagePath22, imagePath23, imagePath24, imagePath25,
					imagePath26, imagePath27, imagePath28, imagePath29, imagePath30, imagePath31, imagePath32,
					imagePath33, imagePath34, imagePath35, imagePath36, imagePath37, imagePath38, imagePath39,
					imagePath40, imagePath41, imagePath42, imagePath43, imagePath44, imagePath45, imagePath46,
					imagePath47, imagePath48, imagePath49, imagePath50);
			if(!serverSave){
				karte.setImagePath1(imagePath1);
				karte.setImagePath2(imagePath2);
				karte.setImagePath3(imagePath3);
				karte.setImagePath4(imagePath4);
				// #1345 JEPC様カスタマイズ案件(iOS版電子カルテ)
//				setImagePathEx(companyCd, karte, imagePathEx);
//				setVideoPathEx(companyCd, karte, videoPathEx);
				karte.setImagePath05(imagePath05);
				karte.setImagePath06(imagePath06);
				karte.setImagePath07(imagePath07);
				karte.setImagePath08(imagePath08);
				karte.setImagePath09(imagePath09);
				karte.setImagePath10(imagePath10);
				karte.setImagePath11(imagePath11);
				karte.setImagePath12(imagePath12);
				karte.setImagePath13(imagePath13);
				karte.setImagePath14(imagePath14);
				karte.setImagePath15(imagePath15);
				karte.setImagePath16(imagePath16);
				karte.setImagePath17(imagePath17);
				karte.setImagePath18(imagePath18);
				karte.setImagePath19(imagePath19);
				karte.setImagePath20(imagePath20);
				karte.setImagePath21(imagePath21);
				karte.setImagePath22(imagePath22);
				karte.setImagePath23(imagePath23);
				karte.setImagePath24(imagePath24);
				karte.setImagePath25(imagePath25);
				karte.setImagePath26(imagePath26);
				karte.setImagePath27(imagePath27);
				karte.setImagePath28(imagePath28);
				karte.setImagePath29(imagePath29);
				karte.setImagePath30(imagePath30);
				karte.setImagePath31(imagePath31);
				karte.setImagePath32(imagePath32);
				karte.setImagePath33(imagePath33);
				karte.setImagePath34(imagePath34);
				karte.setImagePath35(imagePath35);
				karte.setImagePath36(imagePath36);
				karte.setImagePath37(imagePath37);
				karte.setImagePath38(imagePath38);
				karte.setImagePath39(imagePath39);
				karte.setImagePath40(imagePath40);
				karte.setImagePath41(imagePath41);
				karte.setImagePath42(imagePath42);
				karte.setImagePath43(imagePath43);
				karte.setImagePath44(imagePath44);
				karte.setImagePath45(imagePath45);
				karte.setImagePath46(imagePath46);
				karte.setImagePath47(imagePath47);
				karte.setImagePath48(imagePath48);
				karte.setImagePath49(imagePath49);
				karte.setImagePath50(imagePath50);
			}

			this.karteDao.update(karte);

		}

		this.karteFeatureBeautyDiagnosisDao.deleteByReservationCd(companyCd, officeCd, termId, reservationCd);

		@SuppressWarnings("unchecked")
		List<Map<String, Object>> featureMapList = JSON.decode(featureListJson, List.class);
		for(Map<String, Object> featureMap : featureMapList){

			Integer titleCd = Integer.parseInt(featureMap.get("titleCd").toString());

			if(featureMap.containsKey("detailsCd")){

				//単一回答
				Integer detailsCd = Integer.parseInt(featureMap.get("detailsCd").toString());

				KarteFeatureBeautyDiagnosisDto karteFeatureBeautyDiagnosis = new KarteFeatureBeautyDiagnosisDto();
				karteFeatureBeautyDiagnosis.setCompanyCd(companyCd);
				karteFeatureBeautyDiagnosis.setOfficeCd(officeCd);
				karteFeatureBeautyDiagnosis.setTermId(termId);
				karteFeatureBeautyDiagnosis.setReservationCd(reservationCd);
				karteFeatureBeautyDiagnosis.setTitleCategoryCd(titleCd);
				karteFeatureBeautyDiagnosis.setDetailsCategoryCd(detailsCd);
				karteFeatureBeautyDiagnosis.setDetailsTextFreeAnswer(null);
				karteFeatureBeautyDiagnosis.setRegUser(userId);
				karteFeatureBeautyDiagnosis.setRegDate(GrDate.getSysTimestamp());
				karteFeatureBeautyDiagnosis.setUpdUser(userId);
				karteFeatureBeautyDiagnosis.setTimestamp(GrDate.getSysTimestamp());

				this.karteFeatureBeautyDiagnosisDao.insert(karteFeatureBeautyDiagnosis);

			}else if(featureMap.containsKey("multipleDetailsCd")) {

				//複数回答
				@SuppressWarnings("unchecked")
				List<Object> multipleDetailsCd = (List<Object>)featureMap.get("multipleDetailsCd");

				for(Object detailsCdObj : multipleDetailsCd) {

					Integer detailsCd = Integer.parseInt(detailsCdObj.toString());

					KarteFeatureBeautyDiagnosisDto karteFeatureBeautyDiagnosis = new KarteFeatureBeautyDiagnosisDto();
					karteFeatureBeautyDiagnosis.setCompanyCd(companyCd);
					karteFeatureBeautyDiagnosis.setOfficeCd(officeCd);
					karteFeatureBeautyDiagnosis.setTermId(termId);
					karteFeatureBeautyDiagnosis.setReservationCd(reservationCd);
					karteFeatureBeautyDiagnosis.setTitleCategoryCd(titleCd);
					karteFeatureBeautyDiagnosis.setDetailsCategoryCd(detailsCd);
					karteFeatureBeautyDiagnosis.setDetailsTextFreeAnswer(null);
					karteFeatureBeautyDiagnosis.setRegUser(userId);
					karteFeatureBeautyDiagnosis.setRegDate(GrDate.getSysTimestamp());
					karteFeatureBeautyDiagnosis.setUpdUser(userId);
					karteFeatureBeautyDiagnosis.setTimestamp(GrDate.getSysTimestamp());

					this.karteFeatureBeautyDiagnosisDao.insert(karteFeatureBeautyDiagnosis);

				}

			}else if(featureMap.containsKey("freeAnswer")) {

				//フリー回答
				String freeAnswer = featureMap.get("freeAnswer").toString();

				KarteFeatureBeautyDiagnosisDto karteFeatureBeautyDiagnosis = new KarteFeatureBeautyDiagnosisDto();
				karteFeatureBeautyDiagnosis.setCompanyCd(companyCd);
				karteFeatureBeautyDiagnosis.setOfficeCd(officeCd);
				karteFeatureBeautyDiagnosis.setTermId(termId);
				karteFeatureBeautyDiagnosis.setReservationCd(reservationCd);
				karteFeatureBeautyDiagnosis.setTitleCategoryCd(titleCd);
				karteFeatureBeautyDiagnosis.setDetailsCategoryCd(0);
				karteFeatureBeautyDiagnosis.setDetailsTextFreeAnswer(freeAnswer);
				karteFeatureBeautyDiagnosis.setRegUser(userId);
				karteFeatureBeautyDiagnosis.setRegDate(GrDate.getSysTimestamp());
				karteFeatureBeautyDiagnosis.setUpdUser(userId);
				karteFeatureBeautyDiagnosis.setTimestamp(GrDate.getSysTimestamp());

				this.karteFeatureBeautyDiagnosisDao.insert(karteFeatureBeautyDiagnosis);

			}

		}

		return Hmms08200Page.KARTE_SAVE_OK;

	}

//	/**
//	 * imagePath の設定
//	 *
//	 * @param companyCd
//	 * @param karte
//	 * @param imagePathEx
//	 */
//	private void setImagePathEx(Integer companyCd, KarteDto karte, String[] imagePathEx) {
//		int maxCnt = getImagesNum(companyCd);
//		for (int i = 0 ; i < maxCnt ; i++) {
//			if (imagePathEx != null && imagePathEx.length > i && i >= 4) {
//				karte.setImagePath(i + 1, imagePathEx[i]);
//			} else {
//				karte.setImagePath(i + 1, null);
//			}
//		}
//	}
//
//	/**
//	 * videoPath の設定
//	 *
//	 * @param companyCd
//	 * @param karte
//	 * @param videoPathEx
//	 */
//	private void setVideoPathEx(Integer companyCd, KarteDto karte, String[] videoPathEx) {
//		int maxCnt = getImagesNum(companyCd);
//		for (int i = 0 ; i < maxCnt ; i++) {
//			if (videoPathEx != null && videoPathEx.length > i) {
//				karte.setVideoPath(i + 1, videoPathEx[i]);
//			} else {
//				karte.setVideoPath(i + 1, null);
//			}
//		}
//	}
//
//	/**
//	 * imageLiveMembersDispFlag の設定
//	 *
//	 * @param companyCd
//	 * @param karte
//	 * @param imageLiveMembersDispFlagEx
//	 */
//	private void setImageLiveMembersDispFlagEx(Integer companyCd, KarteDto karte, boolean[] imageLiveMembersDispFlagEx) {
//		int maxCnt = getImagesNum(companyCd);
//		for (int i = 0 ; i < maxCnt ; i++) {
//			if (imageLiveMembersDispFlagEx != null && imageLiveMembersDispFlagEx.length > i && i >= 4) {
//				karte.setImageLiveMembersDispFlag(i + 1, imageLiveMembersDispFlagEx[i]);
//			} else {
//				karte.setImageLiveMembersDispFlag(i + 1, false);
//			}
//		}
//	}

	/**
	 * カルテ画像の保存（一時フォルダから移動する）
	 *
	 * @param karte
	 * @param uploadImage
	 * @param imageDefault1
	 * @param imageDefault2
	 * @param imageDefault3
	 * @param imageDefault4
	 * @param userId
	 * @return
	 * @throws Exception
	 */
	private KarteDto saveKarteImage(KarteDto karte, HashMap<String, File> uploadImage,
			boolean imageDefault1, boolean imageDefault2, boolean imageDefault3, boolean imageDefault4, String userId,
			String imagePath05, String imagePath06, String imagePath07, String imagePath08, String imagePath09,
			String imagePath10, String imagePath11, String imagePath12, String imagePath13, String imagePath14,
			String imagePath15, String imagePath16, String imagePath17, String imagePath18, String imagePath19,
			String imagePath20, String imagePath21, String imagePath22, String imagePath23, String imagePath24,
			String imagePath25, String imagePath26, String imagePath27, String imagePath28, String imagePath29,
			String imagePath30, String imagePath31, String imagePath32, String imagePath33, String imagePath34,
			String imagePath35, String imagePath36, String imagePath37, String imagePath38, String imagePath39,
			String imagePath40, String imagePath41, String imagePath42, String imagePath43, String imagePath44,
			String imagePath45, String imagePath46, String imagePath47, String imagePath48, String imagePath49,
			String imagePath50) throws Exception{

		ReservationDto reservation = this.reservationDao.selectById(karte.getCompanyCd(), karte.getOfficeCd(), karte.getTermId(), karte.getReservationCd());
		KokyakuDto kokyaku = this.kokyakuDao.selectByKaiinNo(reservation.getCompanyCd(), reservation.getKaiinNo());
		Integer kokyakuCd = kokyaku.getKokyakuCd();

		String karteFolderPath =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
			File.separator +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator  +
			karte.getCompanyCd().toString() +
			File.separator  +
			HmConst.OFFICE_FOLDER_NAME +
			File.separator  +
			karte.getOfficeCd().toString() +
			File.separator  +
			HmConst.TABLET_HISTORY_FOLDER_NAME +
			File.separator;
		GrFile.makeDirectory(karteFolderPath);
		String fileNameHead = karte.getTermId() + "_" + karte.getReservationCd().toString() + "_";

		File tempFile;
		File destFile;

		if(karte.isImageServerSaveFlag() && !imageDefault1){
			if(uploadImage.containsKey("karte1Image")){
				if(!GrStr.isBlank(karte.getImagePath1())){
					GrFile.del(karteFolderPath + karte.getImagePath1());
					karte.setImagePath1(null);
				}
				tempFile = uploadImage.get("karte1Image");
				this.imageResize(tempFile);
				destFile = new File(karteFolderPath + fileNameHead + "karte1Image.jpg");
				if(destFile.exists())destFile.delete();
				if(tempFile.renameTo(destFile)){
					karte.setImagePath1(destFile.getName());
				}
				this.storageLimitRegFile(karte.getCompanyCd(), karte.getOfficeCd(), kokyakuCd, destFile, userId);
			}
		}else{
			if(!GrStr.isBlank(karte.getImagePath1())){
				GrFile.del(karteFolderPath + karte.getImagePath1());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + karte.getImagePath1()), userId);
				karte.setImagePath1(null);
			}
		}

		if(karte.isImageServerSaveFlag() && !imageDefault2){
			if(uploadImage.containsKey("karte2Image")){
				if(!GrStr.isBlank(karte.getImagePath2())){
					GrFile.del(karteFolderPath + karte.getImagePath2());
					karte.setImagePath2(null);
				}
				tempFile = uploadImage.get("karte2Image");
				this.imageResize(tempFile);
				destFile = new File(karteFolderPath + fileNameHead + "karte2Image.jpg");
				if(destFile.exists())destFile.delete();
				if(tempFile.renameTo(destFile)){
					karte.setImagePath2(destFile.getName());
				}
				this.storageLimitRegFile(karte.getCompanyCd(), karte.getOfficeCd(), kokyakuCd, destFile, userId);
			}
		}else{
			if(!GrStr.isBlank(karte.getImagePath2())){
				GrFile.del(karteFolderPath + karte.getImagePath2());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + karte.getImagePath2()), userId);
				karte.setImagePath2(null);
			}
		}

		if(karte.isImageServerSaveFlag() && !imageDefault3){
			if(uploadImage.containsKey("karte3Image")){
				if(!GrStr.isBlank(karte.getImagePath3())){
					GrFile.del(karteFolderPath + karte.getImagePath3());
					karte.setImagePath3(null);
				}
				tempFile = uploadImage.get("karte3Image");
				this.imageResize(tempFile);
				destFile = new File(karteFolderPath + fileNameHead + "karte3Image.jpg");
				if(destFile.exists())destFile.delete();
				if(tempFile.renameTo(destFile)){
					karte.setImagePath3(destFile.getName());
				}
				this.storageLimitRegFile(karte.getCompanyCd(), karte.getOfficeCd(), kokyakuCd, destFile, userId);
			}
		}else{
			if(!GrStr.isBlank(karte.getImagePath3())){
				GrFile.del(karteFolderPath + karte.getImagePath3());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + karte.getImagePath3()), userId);
				karte.setImagePath3(null);
			}
		}

		if(karte.isImageServerSaveFlag() && !imageDefault4){
			if(uploadImage.containsKey("karte4Image")){
				if(!GrStr.isBlank(karte.getImagePath4())){
					GrFile.del(karteFolderPath + karte.getImagePath4());
					karte.setImagePath4(null);
				}
				tempFile = uploadImage.get("karte4Image");
				this.imageResize(tempFile);
				destFile = new File(karteFolderPath + fileNameHead + "karte4Image.jpg");
				if(destFile.exists())destFile.delete();
				if(tempFile.renameTo(destFile)){
					karte.setImagePath4(destFile.getName());
				}
				this.storageLimitRegFile(karte.getCompanyCd(), karte.getOfficeCd(), kokyakuCd, destFile, userId);
			}
		}else{
			if(!GrStr.isBlank(karte.getImagePath4())){
				GrFile.del(karteFolderPath + karte.getImagePath4());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + karte.getImagePath4()), userId);
				karte.setImagePath4(null);
			}
		}

		// #1345 JEPC様カスタマイズ案件(iOS版電子カルテ)
		if(karte.isImageServerSaveFlag()){
			if(!GrStr.isBlank(karte.getImagePath05())){
				GrFile.del(karteFolderPath + karte.getImagePath05());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + fileNameHead + "karte05Image.jpg"), userId);
				karte.setImagePath05(null);
			}
			if(!GrStr.isBlank(karte.getImagePath06())){
				GrFile.del(karteFolderPath + karte.getImagePath06());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + fileNameHead + "karte06Image.jpg"), userId);
				karte.setImagePath06(null);
			}
			if(!GrStr.isBlank(karte.getImagePath07())){
				GrFile.del(karteFolderPath + karte.getImagePath07());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + fileNameHead + "karte07Image.jpg"), userId);
				karte.setImagePath07(null);
			}
			if(!GrStr.isBlank(karte.getImagePath08())){
				GrFile.del(karteFolderPath + karte.getImagePath08());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + fileNameHead + "karte08Image.jpg"), userId);
				karte.setImagePath08(null);
			}
			if(!GrStr.isBlank(karte.getImagePath09())){
				GrFile.del(karteFolderPath + karte.getImagePath09());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + fileNameHead + "karte09Image.jpg"), userId);
				karte.setImagePath09(null);
			}
			if(!GrStr.isBlank(karte.getImagePath10())){
				GrFile.del(karteFolderPath + karte.getImagePath10());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + fileNameHead + "karte10Image.jpg"), userId);
				karte.setImagePath10(null);
			}
			if(!GrStr.isBlank(karte.getImagePath11())){
				GrFile.del(karteFolderPath + karte.getImagePath11());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + fileNameHead + "karte11Image.jpg"), userId);
				karte.setImagePath11(null);
			}
			if(!GrStr.isBlank(karte.getImagePath12())){
				GrFile.del(karteFolderPath + karte.getImagePath12());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + fileNameHead + "karte12Image.jpg"), userId);
				karte.setImagePath12(null);
			}
			if(!GrStr.isBlank(karte.getImagePath13())){
				GrFile.del(karteFolderPath + karte.getImagePath13());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + fileNameHead + "karte13Image.jpg"), userId);
				karte.setImagePath13(null);
			}
			if(!GrStr.isBlank(karte.getImagePath14())){
				GrFile.del(karteFolderPath + karte.getImagePath14());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + fileNameHead + "karte14Image.jpg"), userId);
				karte.setImagePath14(null);
			}
			if(!GrStr.isBlank(karte.getImagePath15())){
				GrFile.del(karteFolderPath + karte.getImagePath15());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + fileNameHead + "karte15Image.jpg"), userId);
				karte.setImagePath15(null);
			}
			if(!GrStr.isBlank(karte.getImagePath16())){
				GrFile.del(karteFolderPath + karte.getImagePath16());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + fileNameHead + "karte16Image.jpg"), userId);
				karte.setImagePath16(null);
			}
			if(!GrStr.isBlank(karte.getImagePath17())){
				GrFile.del(karteFolderPath + karte.getImagePath17());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + fileNameHead + "karte17Image.jpg"), userId);
				karte.setImagePath17(null);
			}
			if(!GrStr.isBlank(karte.getImagePath18())){
				GrFile.del(karteFolderPath + karte.getImagePath18());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + fileNameHead + "karte18Image.jpg"), userId);
				karte.setImagePath18(null);
			}
			if(!GrStr.isBlank(karte.getImagePath19())){
				GrFile.del(karteFolderPath + karte.getImagePath19());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + fileNameHead + "karte19Image.jpg"), userId);
				karte.setImagePath19(null);
			}
			if(!GrStr.isBlank(karte.getImagePath20())){
				GrFile.del(karteFolderPath + karte.getImagePath20());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + fileNameHead + "karte20Image.jpg"), userId);
				karte.setImagePath20(null);
			}
			if(!GrStr.isBlank(karte.getImagePath21())){
				GrFile.del(karteFolderPath + karte.getImagePath21());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + fileNameHead + "karte21Image.jpg"), userId);
				karte.setImagePath21(null);
			}
			if(!GrStr.isBlank(karte.getImagePath22())){
				GrFile.del(karteFolderPath + karte.getImagePath22());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + fileNameHead + "karte22Image.jpg"), userId);
				karte.setImagePath22(null);
			}
			if(!GrStr.isBlank(karte.getImagePath23())){
				GrFile.del(karteFolderPath + karte.getImagePath23());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + fileNameHead + "karte23Image.jpg"), userId);
				karte.setImagePath23(null);
			}
			if(!GrStr.isBlank(karte.getImagePath24())){
				GrFile.del(karteFolderPath + karte.getImagePath24());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + fileNameHead + "karte24Image.jpg"), userId);
				karte.setImagePath24(null);
			}
			if(!GrStr.isBlank(karte.getImagePath25())){
				GrFile.del(karteFolderPath + karte.getImagePath25());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + fileNameHead + "karte25Image.jpg"), userId);
				karte.setImagePath25(null);
			}
			if(!GrStr.isBlank(karte.getImagePath26())){
				GrFile.del(karteFolderPath + karte.getImagePath26());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + fileNameHead + "karte26Image.jpg"), userId);
				karte.setImagePath26(null);
			}
			if(!GrStr.isBlank(karte.getImagePath27())){
				GrFile.del(karteFolderPath + karte.getImagePath27());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + fileNameHead + "karte27Image.jpg"), userId);
				karte.setImagePath27(null);
			}
			if(!GrStr.isBlank(karte.getImagePath28())){
				GrFile.del(karteFolderPath + karte.getImagePath28());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + fileNameHead + "karte28Image.jpg"), userId);
				karte.setImagePath28(null);
			}
			if(!GrStr.isBlank(karte.getImagePath29())){
				GrFile.del(karteFolderPath + karte.getImagePath29());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + fileNameHead + "karte29Image.jpg"), userId);
				karte.setImagePath29(null);
			}
			if(!GrStr.isBlank(karte.getImagePath30())){
				GrFile.del(karteFolderPath + karte.getImagePath30());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + fileNameHead + "karte30Image.jpg"), userId);
				karte.setImagePath30(null);
			}
			if(!GrStr.isBlank(karte.getImagePath31())){
				GrFile.del(karteFolderPath + karte.getImagePath31());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + fileNameHead + "karte31Image.jpg"), userId);
				karte.setImagePath31(null);
			}
			if(!GrStr.isBlank(karte.getImagePath32())){
				GrFile.del(karteFolderPath + karte.getImagePath32());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + fileNameHead + "karte32Image.jpg"), userId);
				karte.setImagePath32(null);
			}
			if(!GrStr.isBlank(karte.getImagePath33())){
				GrFile.del(karteFolderPath + karte.getImagePath33());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + fileNameHead + "karte33Image.jpg"), userId);
				karte.setImagePath33(null);
			}
			if(!GrStr.isBlank(karte.getImagePath34())){
				GrFile.del(karteFolderPath + karte.getImagePath34());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + fileNameHead + "karte34Image.jpg"), userId);
				karte.setImagePath34(null);
			}
			if(!GrStr.isBlank(karte.getImagePath35())){
				GrFile.del(karteFolderPath + karte.getImagePath35());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + fileNameHead + "karte35Image.jpg"), userId);
				karte.setImagePath35(null);
			}
			if(!GrStr.isBlank(karte.getImagePath36())){
				GrFile.del(karteFolderPath + karte.getImagePath36());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + fileNameHead + "karte36Image.jpg"), userId);
				karte.setImagePath36(null);
			}
			if(!GrStr.isBlank(karte.getImagePath37())){
				GrFile.del(karteFolderPath + karte.getImagePath37());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + fileNameHead + "karte37Image.jpg"), userId);
				karte.setImagePath37(null);
			}
			if(!GrStr.isBlank(karte.getImagePath38())){
				GrFile.del(karteFolderPath + karte.getImagePath38());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + fileNameHead + "karte38Image.jpg"), userId);
				karte.setImagePath38(null);
			}
			if(!GrStr.isBlank(karte.getImagePath39())){
				GrFile.del(karteFolderPath + karte.getImagePath39());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + fileNameHead + "karte39Image.jpg"), userId);
				karte.setImagePath39(null);
			}
			if(!GrStr.isBlank(karte.getImagePath40())){
				GrFile.del(karteFolderPath + karte.getImagePath40());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + fileNameHead + "karte40Image.jpg"), userId);
				karte.setImagePath40(null);
			}
			if(!GrStr.isBlank(karte.getImagePath41())){
				GrFile.del(karteFolderPath + karte.getImagePath41());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + fileNameHead + "karte41Image.jpg"), userId);
				karte.setImagePath41(null);
			}
			if(!GrStr.isBlank(karte.getImagePath42())){
				GrFile.del(karteFolderPath + karte.getImagePath42());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + fileNameHead + "karte42Image.jpg"), userId);
				karte.setImagePath42(null);
			}
			if(!GrStr.isBlank(karte.getImagePath43())){
				GrFile.del(karteFolderPath + karte.getImagePath43());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + fileNameHead + "karte43Image.jpg"), userId);
				karte.setImagePath43(null);
			}
			if(!GrStr.isBlank(karte.getImagePath44())){
				GrFile.del(karteFolderPath + karte.getImagePath44());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + fileNameHead + "karte44Image.jpg"), userId);
				karte.setImagePath44(null);
			}
			if(!GrStr.isBlank(karte.getImagePath45())){
				GrFile.del(karteFolderPath + karte.getImagePath45());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + fileNameHead + "karte45Image.jpg"), userId);
				karte.setImagePath45(null);
			}
			if(!GrStr.isBlank(karte.getImagePath46())){
				GrFile.del(karteFolderPath + karte.getImagePath46());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + fileNameHead + "karte46Image.jpg"), userId);
				karte.setImagePath46(null);
			}
			if(!GrStr.isBlank(karte.getImagePath47())){
				GrFile.del(karteFolderPath + karte.getImagePath47());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + fileNameHead + "karte47Image.jpg"), userId);
				karte.setImagePath47(null);
			}
			if(!GrStr.isBlank(karte.getImagePath48())){
				GrFile.del(karteFolderPath + karte.getImagePath48());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + fileNameHead + "karte48Image.jpg"), userId);
				karte.setImagePath48(null);
			}
			if(!GrStr.isBlank(karte.getImagePath49())){
				GrFile.del(karteFolderPath + karte.getImagePath49());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + fileNameHead + "karte49Image.jpg"), userId);
				karte.setImagePath49(null);
			}
			if(!GrStr.isBlank(karte.getImagePath50())){
				GrFile.del(karteFolderPath + karte.getImagePath50());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + fileNameHead + "karte50Image.jpg"), userId);
				karte.setImagePath50(null);
			}
			if(uploadImage.containsKey("karte05Image")){
				tempFile = uploadImage.get("karte05Image");
				destFile = new File(karteFolderPath + fileNameHead + "karte05Image.jpg");
				if(destFile.exists())destFile.delete();
				if (tempFile.length() > 0L) {
					this.imageResize(tempFile);
					if(tempFile.renameTo(destFile)){
						karte.setImagePath05(destFile.getName());
					}
					this.storageLimitRegFile(karte.getCompanyCd(), karte.getOfficeCd(), kokyakuCd, destFile, userId);
				}
			}
			if(uploadImage.containsKey("karte06Image")){
				tempFile = uploadImage.get("karte06Image");
				destFile = new File(karteFolderPath + fileNameHead + "karte06Image.jpg");
				if(destFile.exists())destFile.delete();
				if (tempFile.length() > 0L) {
					this.imageResize(tempFile);
					if(tempFile.renameTo(destFile)){
						karte.setImagePath06(destFile.getName());
					}
					this.storageLimitRegFile(karte.getCompanyCd(), karte.getOfficeCd(), kokyakuCd, destFile, userId);
				}
			}
			if(uploadImage.containsKey("karte07Image")){
				tempFile = uploadImage.get("karte07Image");
				destFile = new File(karteFolderPath + fileNameHead + "karte07Image.jpg");
				if(destFile.exists())destFile.delete();
				if (tempFile.length() > 0L) {
					this.imageResize(tempFile);
					if(tempFile.renameTo(destFile)){
						karte.setImagePath07(destFile.getName());
					}
					this.storageLimitRegFile(karte.getCompanyCd(), karte.getOfficeCd(), kokyakuCd, destFile, userId);
				}
			}
			if(uploadImage.containsKey("karte08Image")){
				tempFile = uploadImage.get("karte08Image");
				destFile = new File(karteFolderPath + fileNameHead + "karte08Image.jpg");
				if(destFile.exists())destFile.delete();
				if (tempFile.length() > 0L) {
					this.imageResize(tempFile);
					if(tempFile.renameTo(destFile)){
						karte.setImagePath08(destFile.getName());
					}
					this.storageLimitRegFile(karte.getCompanyCd(), karte.getOfficeCd(), kokyakuCd, destFile, userId);
				}
			}
			if(uploadImage.containsKey("karte09Image")){
				tempFile = uploadImage.get("karte09Image");
				destFile = new File(karteFolderPath + fileNameHead + "karte09Image.jpg");
				if(destFile.exists())destFile.delete();
				if (tempFile.length() > 0L) {
					this.imageResize(tempFile);
					if(tempFile.renameTo(destFile)){
						karte.setImagePath09(destFile.getName());
					}
					this.storageLimitRegFile(karte.getCompanyCd(), karte.getOfficeCd(), kokyakuCd, destFile, userId);
				}
			}
			if(uploadImage.containsKey("karte10Image")){
				tempFile = uploadImage.get("karte10Image");
				destFile = new File(karteFolderPath + fileNameHead + "karte10Image.jpg");
				if(destFile.exists())destFile.delete();
				if (tempFile.length() > 0L) {
					this.imageResize(tempFile);
					if(tempFile.renameTo(destFile)){
						karte.setImagePath10(destFile.getName());
					}
					this.storageLimitRegFile(karte.getCompanyCd(), karte.getOfficeCd(), kokyakuCd, destFile, userId);
				}
			}
			if(uploadImage.containsKey("karte11Image")){
				tempFile = uploadImage.get("karte11Image");
				destFile = new File(karteFolderPath + fileNameHead + "karte11Image.jpg");
				if(destFile.exists())destFile.delete();
				if (tempFile.length() > 0L) {
					this.imageResize(tempFile);
					if(tempFile.renameTo(destFile)){
						karte.setImagePath11(destFile.getName());
					}
					this.storageLimitRegFile(karte.getCompanyCd(), karte.getOfficeCd(), kokyakuCd, destFile, userId);
				}
			}
			if(uploadImage.containsKey("karte12Image")){
				tempFile = uploadImage.get("karte12Image");
				destFile = new File(karteFolderPath + fileNameHead + "karte12Image.jpg");
				if(destFile.exists())destFile.delete();
				if (tempFile.length() > 0L) {
					this.imageResize(tempFile);
					if(tempFile.renameTo(destFile)){
						karte.setImagePath12(destFile.getName());
					}
					this.storageLimitRegFile(karte.getCompanyCd(), karte.getOfficeCd(), kokyakuCd, destFile, userId);
				}
			}
			if(uploadImage.containsKey("karte13Image")){
				tempFile = uploadImage.get("karte13Image");
				destFile = new File(karteFolderPath + fileNameHead + "karte13Image.jpg");
				if(destFile.exists())destFile.delete();
				if (tempFile.length() > 0L) {
					this.imageResize(tempFile);
					if(tempFile.renameTo(destFile)){
						karte.setImagePath13(destFile.getName());
					}
					this.storageLimitRegFile(karte.getCompanyCd(), karte.getOfficeCd(), kokyakuCd, destFile, userId);
				}
			}
			if(uploadImage.containsKey("karte14Image")){
				tempFile = uploadImage.get("karte14Image");
				destFile = new File(karteFolderPath + fileNameHead + "karte14Image.jpg");
				if(destFile.exists())destFile.delete();
				if (tempFile.length() > 0L) {
					this.imageResize(tempFile);
					if(tempFile.renameTo(destFile)){
						karte.setImagePath14(destFile.getName());
					}
					this.storageLimitRegFile(karte.getCompanyCd(), karte.getOfficeCd(), kokyakuCd, destFile, userId);
				}
			}
			if(uploadImage.containsKey("karte15Image")){
				tempFile = uploadImage.get("karte15Image");
				destFile = new File(karteFolderPath + fileNameHead + "karte15Image.jpg");
				if(destFile.exists())destFile.delete();
				if (tempFile.length() > 0L) {
					this.imageResize(tempFile);
					if(tempFile.renameTo(destFile)){
						karte.setImagePath15(destFile.getName());
					}
					this.storageLimitRegFile(karte.getCompanyCd(), karte.getOfficeCd(), kokyakuCd, destFile, userId);
				}
			}
			if(uploadImage.containsKey("karte16Image")){
				tempFile = uploadImage.get("karte16Image");
				destFile = new File(karteFolderPath + fileNameHead + "karte16Image.jpg");
				if(destFile.exists())destFile.delete();
				if (tempFile.length() > 0L) {
					this.imageResize(tempFile);
					if(tempFile.renameTo(destFile)){
						karte.setImagePath16(destFile.getName());
					}
					this.storageLimitRegFile(karte.getCompanyCd(), karte.getOfficeCd(), kokyakuCd, destFile, userId);
				}
			}
			if(uploadImage.containsKey("karte17Image")){
				tempFile = uploadImage.get("karte17Image");
				destFile = new File(karteFolderPath + fileNameHead + "karte17Image.jpg");
				if(destFile.exists())destFile.delete();
				if (tempFile.length() > 0L) {
					this.imageResize(tempFile);
					if(tempFile.renameTo(destFile)){
						karte.setImagePath17(destFile.getName());
					}
					this.storageLimitRegFile(karte.getCompanyCd(), karte.getOfficeCd(), kokyakuCd, destFile, userId);
				}
			}
			if(uploadImage.containsKey("karte18Image")){
				tempFile = uploadImage.get("karte18Image");
				destFile = new File(karteFolderPath + fileNameHead + "karte18Image.jpg");
				if(destFile.exists())destFile.delete();
				if (tempFile.length() > 0L) {
					this.imageResize(tempFile);
					if(tempFile.renameTo(destFile)){
						karte.setImagePath18(destFile.getName());
					}
					this.storageLimitRegFile(karte.getCompanyCd(), karte.getOfficeCd(), kokyakuCd, destFile, userId);
				}
			}
			if(uploadImage.containsKey("karte19Image")){
				tempFile = uploadImage.get("karte19Image");
				destFile = new File(karteFolderPath + fileNameHead + "karte19Image.jpg");
				if(destFile.exists())destFile.delete();
				if (tempFile.length() > 0L) {
					this.imageResize(tempFile);
					if(tempFile.renameTo(destFile)){
						karte.setImagePath19(destFile.getName());
					}
					this.storageLimitRegFile(karte.getCompanyCd(), karte.getOfficeCd(), kokyakuCd, destFile, userId);
				}
			}
			if(uploadImage.containsKey("karte20Image")){
				tempFile = uploadImage.get("karte20Image");
				destFile = new File(karteFolderPath + fileNameHead + "karte20Image.jpg");
				if(destFile.exists())destFile.delete();
				if (tempFile.length() > 0L) {
					this.imageResize(tempFile);
					if(tempFile.renameTo(destFile)){
						karte.setImagePath20(destFile.getName());
					}
					this.storageLimitRegFile(karte.getCompanyCd(), karte.getOfficeCd(), kokyakuCd, destFile, userId);
				}
			}
			if(uploadImage.containsKey("karte21Image")){
				tempFile = uploadImage.get("karte21Image");
				destFile = new File(karteFolderPath + fileNameHead + "karte21Image.jpg");
				if(destFile.exists())destFile.delete();
				if (tempFile.length() > 0L) {
					this.imageResize(tempFile);
					if(tempFile.renameTo(destFile)){
						karte.setImagePath21(destFile.getName());
					}
					this.storageLimitRegFile(karte.getCompanyCd(), karte.getOfficeCd(), kokyakuCd, destFile, userId);
				}
			}
			if(uploadImage.containsKey("karte22Image")){
				tempFile = uploadImage.get("karte22Image");
				destFile = new File(karteFolderPath + fileNameHead + "karte22Image.jpg");
				if(destFile.exists())destFile.delete();
				if (tempFile.length() > 0L) {
					this.imageResize(tempFile);
					if(tempFile.renameTo(destFile)){
						karte.setImagePath22(destFile.getName());
					}
					this.storageLimitRegFile(karte.getCompanyCd(), karte.getOfficeCd(), kokyakuCd, destFile, userId);
				}
			}
			if(uploadImage.containsKey("karte23Image")){
				tempFile = uploadImage.get("karte23Image");
				destFile = new File(karteFolderPath + fileNameHead + "karte23Image.jpg");
				if(destFile.exists())destFile.delete();
				if (tempFile.length() > 0L) {
					this.imageResize(tempFile);
					if(tempFile.renameTo(destFile)){
						karte.setImagePath23(destFile.getName());
					}
					this.storageLimitRegFile(karte.getCompanyCd(), karte.getOfficeCd(), kokyakuCd, destFile, userId);
				}
			}
			if(uploadImage.containsKey("karte24Image")){
				tempFile = uploadImage.get("karte24Image");
				destFile = new File(karteFolderPath + fileNameHead + "karte24Image.jpg");
				if(destFile.exists())destFile.delete();
				if (tempFile.length() > 0L) {
					this.imageResize(tempFile);
					if(tempFile.renameTo(destFile)){
						karte.setImagePath24(destFile.getName());
					}
					this.storageLimitRegFile(karte.getCompanyCd(), karte.getOfficeCd(), kokyakuCd, destFile, userId);
				}
			}
			if(uploadImage.containsKey("karte25Image")){
				tempFile = uploadImage.get("karte25Image");
				destFile = new File(karteFolderPath + fileNameHead + "karte25Image.jpg");
				if(destFile.exists())destFile.delete();
				if (tempFile.length() > 0L) {
					this.imageResize(tempFile);
					if(tempFile.renameTo(destFile)){
						karte.setImagePath25(destFile.getName());
					}
					this.storageLimitRegFile(karte.getCompanyCd(), karte.getOfficeCd(), kokyakuCd, destFile, userId);
				}
			}
			if(uploadImage.containsKey("karte26Image")){
				tempFile = uploadImage.get("karte26Image");
				destFile = new File(karteFolderPath + fileNameHead + "karte26Image.jpg");
				if(destFile.exists())destFile.delete();
				if (tempFile.length() > 0L) {
					this.imageResize(tempFile);
					if(tempFile.renameTo(destFile)){
						karte.setImagePath26(destFile.getName());
					}
					this.storageLimitRegFile(karte.getCompanyCd(), karte.getOfficeCd(), kokyakuCd, destFile, userId);
				}
			}
			if(uploadImage.containsKey("karte27Image")){
				tempFile = uploadImage.get("karte27Image");
				destFile = new File(karteFolderPath + fileNameHead + "karte27Image.jpg");
				if(destFile.exists())destFile.delete();
				if (tempFile.length() > 0L) {
					this.imageResize(tempFile);
					if(tempFile.renameTo(destFile)){
						karte.setImagePath27(destFile.getName());
					}
					this.storageLimitRegFile(karte.getCompanyCd(), karte.getOfficeCd(), kokyakuCd, destFile, userId);
				}
			}
			if(uploadImage.containsKey("karte28Image")){
				tempFile = uploadImage.get("karte28Image");
				destFile = new File(karteFolderPath + fileNameHead + "karte28Image.jpg");
				if(destFile.exists())destFile.delete();
				if (tempFile.length() > 0L) {
					this.imageResize(tempFile);
					if(tempFile.renameTo(destFile)){
						karte.setImagePath28(destFile.getName());
					}
					this.storageLimitRegFile(karte.getCompanyCd(), karte.getOfficeCd(), kokyakuCd, destFile, userId);
				}
			}
			if(uploadImage.containsKey("karte29Image")){
				tempFile = uploadImage.get("karte29Image");
				destFile = new File(karteFolderPath + fileNameHead + "karte29Image.jpg");
				if(destFile.exists())destFile.delete();
				if (tempFile.length() > 0L) {
					this.imageResize(tempFile);
					if(tempFile.renameTo(destFile)){
						karte.setImagePath29(destFile.getName());
					}
					this.storageLimitRegFile(karte.getCompanyCd(), karte.getOfficeCd(), kokyakuCd, destFile, userId);
				}
			}
			if(uploadImage.containsKey("karte30Image")){
				tempFile = uploadImage.get("karte30Image");
				destFile = new File(karteFolderPath + fileNameHead + "karte30Image.jpg");
				if(destFile.exists())destFile.delete();
				if (tempFile.length() > 0L) {
					this.imageResize(tempFile);
					if(tempFile.renameTo(destFile)){
						karte.setImagePath30(destFile.getName());
					}
					this.storageLimitRegFile(karte.getCompanyCd(), karte.getOfficeCd(), kokyakuCd, destFile, userId);
				}
			}
			if(uploadImage.containsKey("karte31Image")){
				tempFile = uploadImage.get("karte31Image");
				destFile = new File(karteFolderPath + fileNameHead + "karte31Image.jpg");
				if(destFile.exists())destFile.delete();
				if (tempFile.length() > 0L) {
					this.imageResize(tempFile);
					if(tempFile.renameTo(destFile)){
						karte.setImagePath31(destFile.getName());
					}
					this.storageLimitRegFile(karte.getCompanyCd(), karte.getOfficeCd(), kokyakuCd, destFile, userId);
				}
			}
			if(uploadImage.containsKey("karte32Image")){
				tempFile = uploadImage.get("karte32Image");
				destFile = new File(karteFolderPath + fileNameHead + "karte32Image.jpg");
				if(destFile.exists())destFile.delete();
				if (tempFile.length() > 0L) {
					this.imageResize(tempFile);
					if(tempFile.renameTo(destFile)){
						karte.setImagePath32(destFile.getName());
					}
					this.storageLimitRegFile(karte.getCompanyCd(), karte.getOfficeCd(), kokyakuCd, destFile, userId);
				}
			}
			if(uploadImage.containsKey("karte33Image")){
				tempFile = uploadImage.get("karte33Image");
				destFile = new File(karteFolderPath + fileNameHead + "karte33Image.jpg");
				if(destFile.exists())destFile.delete();
				if (tempFile.length() > 0L) {
					this.imageResize(tempFile);
					if(tempFile.renameTo(destFile)){
						karte.setImagePath33(destFile.getName());
					}
					this.storageLimitRegFile(karte.getCompanyCd(), karte.getOfficeCd(), kokyakuCd, destFile, userId);
				}
			}
			if(uploadImage.containsKey("karte34Image")){
				tempFile = uploadImage.get("karte34Image");
				destFile = new File(karteFolderPath + fileNameHead + "karte34Image.jpg");
				if(destFile.exists())destFile.delete();
				if (tempFile.length() > 0L) {
					this.imageResize(tempFile);
					if(tempFile.renameTo(destFile)){
						karte.setImagePath34(destFile.getName());
					}
					this.storageLimitRegFile(karte.getCompanyCd(), karte.getOfficeCd(), kokyakuCd, destFile, userId);
				}
			}
			if(uploadImage.containsKey("karte35Image")){
				tempFile = uploadImage.get("karte35Image");
				destFile = new File(karteFolderPath + fileNameHead + "karte35Image.jpg");
				if(destFile.exists())destFile.delete();
				if (tempFile.length() > 0L) {
					this.imageResize(tempFile);
					if(tempFile.renameTo(destFile)){
						karte.setImagePath35(destFile.getName());
					}
					this.storageLimitRegFile(karte.getCompanyCd(), karte.getOfficeCd(), kokyakuCd, destFile, userId);
				}
			}
			if(uploadImage.containsKey("karte36Image")){
				tempFile = uploadImage.get("karte36Image");
				destFile = new File(karteFolderPath + fileNameHead + "karte36Image.jpg");
				if(destFile.exists())destFile.delete();
				if (tempFile.length() > 0L) {
					this.imageResize(tempFile);
					if(tempFile.renameTo(destFile)){
						karte.setImagePath36(destFile.getName());
					}
					this.storageLimitRegFile(karte.getCompanyCd(), karte.getOfficeCd(), kokyakuCd, destFile, userId);
				}
			}
			if(uploadImage.containsKey("karte37Image")){
				tempFile = uploadImage.get("karte37Image");
				destFile = new File(karteFolderPath + fileNameHead + "karte37Image.jpg");
				if(destFile.exists())destFile.delete();
				if (tempFile.length() > 0L) {
					this.imageResize(tempFile);
					if(tempFile.renameTo(destFile)){
						karte.setImagePath37(destFile.getName());
					}
					this.storageLimitRegFile(karte.getCompanyCd(), karte.getOfficeCd(), kokyakuCd, destFile, userId);
				}
			}
			if(uploadImage.containsKey("karte38Image")){
				tempFile = uploadImage.get("karte38Image");
				destFile = new File(karteFolderPath + fileNameHead + "karte38Image.jpg");
				if(destFile.exists())destFile.delete();
				if (tempFile.length() > 0L) {
					this.imageResize(tempFile);
					if(tempFile.renameTo(destFile)){
						karte.setImagePath38(destFile.getName());
					}
					this.storageLimitRegFile(karte.getCompanyCd(), karte.getOfficeCd(), kokyakuCd, destFile, userId);
				}
			}
			if(uploadImage.containsKey("karte39Image")){
				tempFile = uploadImage.get("karte39Image");
				destFile = new File(karteFolderPath + fileNameHead + "karte39Image.jpg");
				if(destFile.exists())destFile.delete();
				if (tempFile.length() > 0L) {
					this.imageResize(tempFile);
					if(tempFile.renameTo(destFile)){
						karte.setImagePath39(destFile.getName());
					}
					this.storageLimitRegFile(karte.getCompanyCd(), karte.getOfficeCd(), kokyakuCd, destFile, userId);
				}
			}
			if(uploadImage.containsKey("karte40Image")){
				tempFile = uploadImage.get("karte40Image");
				destFile = new File(karteFolderPath + fileNameHead + "karte40Image.jpg");
				if(destFile.exists())destFile.delete();
				if (tempFile.length() > 0L) {
					this.imageResize(tempFile);
					if(tempFile.renameTo(destFile)){
						karte.setImagePath40(destFile.getName());
					}
					this.storageLimitRegFile(karte.getCompanyCd(), karte.getOfficeCd(), kokyakuCd, destFile, userId);
				}
			}
			if(uploadImage.containsKey("karte41Image")){
				tempFile = uploadImage.get("karte41Image");
				destFile = new File(karteFolderPath + fileNameHead + "karte41Image.jpg");
				if(destFile.exists())destFile.delete();
				if (tempFile.length() > 0L) {
					this.imageResize(tempFile);
					if(tempFile.renameTo(destFile)){
						karte.setImagePath41(destFile.getName());
					}
					this.storageLimitRegFile(karte.getCompanyCd(), karte.getOfficeCd(), kokyakuCd, destFile, userId);
				}
			}
			if(uploadImage.containsKey("karte42Image")){
				tempFile = uploadImage.get("karte42Image");
				destFile = new File(karteFolderPath + fileNameHead + "karte42Image.jpg");
				if(destFile.exists())destFile.delete();
				if (tempFile.length() > 0L) {
					this.imageResize(tempFile);
					if(tempFile.renameTo(destFile)){
						karte.setImagePath42(destFile.getName());
					}
					this.storageLimitRegFile(karte.getCompanyCd(), karte.getOfficeCd(), kokyakuCd, destFile, userId);
				}
			}
			if(uploadImage.containsKey("karte43Image")){
				tempFile = uploadImage.get("karte43Image");
				destFile = new File(karteFolderPath + fileNameHead + "karte43Image.jpg");
				if(destFile.exists())destFile.delete();
				if (tempFile.length() > 0L) {
					this.imageResize(tempFile);
					if(tempFile.renameTo(destFile)){
						karte.setImagePath43(destFile.getName());
					}
					this.storageLimitRegFile(karte.getCompanyCd(), karte.getOfficeCd(), kokyakuCd, destFile, userId);
				}
			}
			if(uploadImage.containsKey("karte44Image")){
				tempFile = uploadImage.get("karte44Image");
				destFile = new File(karteFolderPath + fileNameHead + "karte44Image.jpg");
				if(destFile.exists())destFile.delete();
				if (tempFile.length() > 0L) {
					this.imageResize(tempFile);
					if(tempFile.renameTo(destFile)){
						karte.setImagePath44(destFile.getName());
					}
					this.storageLimitRegFile(karte.getCompanyCd(), karte.getOfficeCd(), kokyakuCd, destFile, userId);
				}
			}
			if(uploadImage.containsKey("karte45Image")){
				tempFile = uploadImage.get("karte45Image");
				destFile = new File(karteFolderPath + fileNameHead + "karte45Image.jpg");
				if(destFile.exists())destFile.delete();
				if (tempFile.length() > 0L) {
					this.imageResize(tempFile);
					if(tempFile.renameTo(destFile)){
						karte.setImagePath45(destFile.getName());
					}
					this.storageLimitRegFile(karte.getCompanyCd(), karte.getOfficeCd(), kokyakuCd, destFile, userId);
				}
			}
			if(uploadImage.containsKey("karte46Image")){
				tempFile = uploadImage.get("karte46Image");
				destFile = new File(karteFolderPath + fileNameHead + "karte46Image.jpg");
				if(destFile.exists())destFile.delete();
				if (tempFile.length() > 0L) {
					this.imageResize(tempFile);
					if(tempFile.renameTo(destFile)){
						karte.setImagePath46(destFile.getName());
					}
					this.storageLimitRegFile(karte.getCompanyCd(), karte.getOfficeCd(), kokyakuCd, destFile, userId);
				}
			}
			if(uploadImage.containsKey("karte47Image")){
				tempFile = uploadImage.get("karte47Image");
				destFile = new File(karteFolderPath + fileNameHead + "karte47Image.jpg");
				if(destFile.exists())destFile.delete();
				if (tempFile.length() > 0L) {
					this.imageResize(tempFile);
					if(tempFile.renameTo(destFile)){
						karte.setImagePath47(destFile.getName());
					}
					this.storageLimitRegFile(karte.getCompanyCd(), karte.getOfficeCd(), kokyakuCd, destFile, userId);
				}
			}
			if(uploadImage.containsKey("karte48Image")){
				tempFile = uploadImage.get("karte48Image");
				destFile = new File(karteFolderPath + fileNameHead + "karte48Image.jpg");
				if(destFile.exists())destFile.delete();
				if (tempFile.length() > 0L) {
					this.imageResize(tempFile);
					if(tempFile.renameTo(destFile)){
						karte.setImagePath48(destFile.getName());
					}
					this.storageLimitRegFile(karte.getCompanyCd(), karte.getOfficeCd(), kokyakuCd, destFile, userId);
				}
			}
			if(uploadImage.containsKey("karte49Image")){
				tempFile = uploadImage.get("karte49Image");
				destFile = new File(karteFolderPath + fileNameHead + "karte49Image.jpg");
				if(destFile.exists())destFile.delete();
				if (tempFile.length() > 0L) {
					this.imageResize(tempFile);
					if(tempFile.renameTo(destFile)){
						karte.setImagePath49(destFile.getName());
					}
					this.storageLimitRegFile(karte.getCompanyCd(), karte.getOfficeCd(), kokyakuCd, destFile, userId);
				}
			}
			if(uploadImage.containsKey("karte50Image")){
				tempFile = uploadImage.get("karte50Image");
				destFile = new File(karteFolderPath + fileNameHead + "karte50Image.jpg");
				if(destFile.exists())destFile.delete();
				if (tempFile.length() > 0L) {
					this.imageResize(tempFile);
					if(tempFile.renameTo(destFile)){
						karte.setImagePath50(destFile.getName());
					}
					this.storageLimitRegFile(karte.getCompanyCd(), karte.getOfficeCd(), kokyakuCd, destFile, userId);
				}
			}
		}else{
			if(!GrStr.isBlank(karte.getImagePath05())){
				GrFile.del(karteFolderPath + karte.getImagePath05());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + karte.getImagePath05()), userId);
				karte.setImagePath05(null);
			}
			if(!GrStr.isBlank(karte.getImagePath06())){
				GrFile.del(karteFolderPath + karte.getImagePath06());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + karte.getImagePath06()), userId);
				karte.setImagePath06(null);
			}
			if(!GrStr.isBlank(karte.getImagePath07())){
				GrFile.del(karteFolderPath + karte.getImagePath07());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + karte.getImagePath07()), userId);
				karte.setImagePath07(null);
			}
			if(!GrStr.isBlank(karte.getImagePath08())){
				GrFile.del(karteFolderPath + karte.getImagePath08());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + karte.getImagePath08()), userId);
				karte.setImagePath08(null);
			}
			if(!GrStr.isBlank(karte.getImagePath09())){
				GrFile.del(karteFolderPath + karte.getImagePath09());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + karte.getImagePath09()), userId);
				karte.setImagePath09(null);
			}
			if(!GrStr.isBlank(karte.getImagePath10())){
				GrFile.del(karteFolderPath + karte.getImagePath10());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + karte.getImagePath10()), userId);
				karte.setImagePath10(null);
			}
			if(!GrStr.isBlank(karte.getImagePath11())){
				GrFile.del(karteFolderPath + karte.getImagePath11());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + karte.getImagePath11()), userId);
				karte.setImagePath11(null);
			}
			if(!GrStr.isBlank(karte.getImagePath12())){
				GrFile.del(karteFolderPath + karte.getImagePath12());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + karte.getImagePath12()), userId);
				karte.setImagePath12(null);
			}
			if(!GrStr.isBlank(karte.getImagePath13())){
				GrFile.del(karteFolderPath + karte.getImagePath13());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + karte.getImagePath13()), userId);
				karte.setImagePath13(null);
			}
			if(!GrStr.isBlank(karte.getImagePath14())){
				GrFile.del(karteFolderPath + karte.getImagePath14());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + karte.getImagePath14()), userId);
				karte.setImagePath14(null);
			}
			if(!GrStr.isBlank(karte.getImagePath15())){
				GrFile.del(karteFolderPath + karte.getImagePath15());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + karte.getImagePath15()), userId);
				karte.setImagePath15(null);
			}
			if(!GrStr.isBlank(karte.getImagePath16())){
				GrFile.del(karteFolderPath + karte.getImagePath16());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + karte.getImagePath16()), userId);
				karte.setImagePath16(null);
			}
			if(!GrStr.isBlank(karte.getImagePath17())){
				GrFile.del(karteFolderPath + karte.getImagePath17());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + karte.getImagePath17()), userId);
				karte.setImagePath17(null);
			}
			if(!GrStr.isBlank(karte.getImagePath18())){
				GrFile.del(karteFolderPath + karte.getImagePath18());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + karte.getImagePath18()), userId);
				karte.setImagePath18(null);
			}
			if(!GrStr.isBlank(karte.getImagePath19())){
				GrFile.del(karteFolderPath + karte.getImagePath19());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + karte.getImagePath19()), userId);
				karte.setImagePath19(null);
			}
			if(!GrStr.isBlank(karte.getImagePath20())){
				GrFile.del(karteFolderPath + karte.getImagePath20());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + karte.getImagePath20()), userId);
				karte.setImagePath20(null);
			}
			if(!GrStr.isBlank(karte.getImagePath21())){
				GrFile.del(karteFolderPath + karte.getImagePath21());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + karte.getImagePath21()), userId);
				karte.setImagePath21(null);
			}
			if(!GrStr.isBlank(karte.getImagePath22())){
				GrFile.del(karteFolderPath + karte.getImagePath22());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + karte.getImagePath22()), userId);
				karte.setImagePath22(null);
			}
			if(!GrStr.isBlank(karte.getImagePath23())){
				GrFile.del(karteFolderPath + karte.getImagePath23());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + karte.getImagePath23()), userId);
				karte.setImagePath23(null);
			}
			if(!GrStr.isBlank(karte.getImagePath24())){
				GrFile.del(karteFolderPath + karte.getImagePath24());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + karte.getImagePath24()), userId);
				karte.setImagePath24(null);
			}
			if(!GrStr.isBlank(karte.getImagePath25())){
				GrFile.del(karteFolderPath + karte.getImagePath25());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + karte.getImagePath25()), userId);
				karte.setImagePath25(null);
			}
			if(!GrStr.isBlank(karte.getImagePath26())){
				GrFile.del(karteFolderPath + karte.getImagePath26());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + karte.getImagePath26()), userId);
				karte.setImagePath26(null);
			}
			if(!GrStr.isBlank(karte.getImagePath27())){
				GrFile.del(karteFolderPath + karte.getImagePath27());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + karte.getImagePath27()), userId);
				karte.setImagePath27(null);
			}
			if(!GrStr.isBlank(karte.getImagePath28())){
				GrFile.del(karteFolderPath + karte.getImagePath28());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + karte.getImagePath28()), userId);
				karte.setImagePath28(null);
			}
			if(!GrStr.isBlank(karte.getImagePath29())){
				GrFile.del(karteFolderPath + karte.getImagePath29());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + karte.getImagePath29()), userId);
				karte.setImagePath29(null);
			}
			if(!GrStr.isBlank(karte.getImagePath30())){
				GrFile.del(karteFolderPath + karte.getImagePath30());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + karte.getImagePath30()), userId);
				karte.setImagePath30(null);
			}
			if(!GrStr.isBlank(karte.getImagePath31())){
				GrFile.del(karteFolderPath + karte.getImagePath31());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + karte.getImagePath31()), userId);
				karte.setImagePath31(null);
			}
			if(!GrStr.isBlank(karte.getImagePath32())){
				GrFile.del(karteFolderPath + karte.getImagePath32());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + karte.getImagePath32()), userId);
				karte.setImagePath32(null);
			}
			if(!GrStr.isBlank(karte.getImagePath33())){
				GrFile.del(karteFolderPath + karte.getImagePath33());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + karte.getImagePath33()), userId);
				karte.setImagePath33(null);
			}
			if(!GrStr.isBlank(karte.getImagePath34())){
				GrFile.del(karteFolderPath + karte.getImagePath34());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + karte.getImagePath34()), userId);
				karte.setImagePath34(null);
			}
			if(!GrStr.isBlank(karte.getImagePath35())){
				GrFile.del(karteFolderPath + karte.getImagePath35());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + karte.getImagePath35()), userId);
				karte.setImagePath35(null);
			}
			if(!GrStr.isBlank(karte.getImagePath36())){
				GrFile.del(karteFolderPath + karte.getImagePath36());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + karte.getImagePath36()), userId);
				karte.setImagePath36(null);
			}
			if(!GrStr.isBlank(karte.getImagePath37())){
				GrFile.del(karteFolderPath + karte.getImagePath37());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + karte.getImagePath37()), userId);
				karte.setImagePath37(null);
			}
			if(!GrStr.isBlank(karte.getImagePath38())){
				GrFile.del(karteFolderPath + karte.getImagePath38());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + karte.getImagePath38()), userId);
				karte.setImagePath38(null);
			}
			if(!GrStr.isBlank(karte.getImagePath39())){
				GrFile.del(karteFolderPath + karte.getImagePath39());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + karte.getImagePath39()), userId);
				karte.setImagePath39(null);
			}
			if(!GrStr.isBlank(karte.getImagePath40())){
				GrFile.del(karteFolderPath + karte.getImagePath40());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + karte.getImagePath40()), userId);
				karte.setImagePath40(null);
			}
			if(!GrStr.isBlank(karte.getImagePath41())){
				GrFile.del(karteFolderPath + karte.getImagePath41());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + karte.getImagePath41()), userId);
				karte.setImagePath41(null);
			}
			if(!GrStr.isBlank(karte.getImagePath42())){
				GrFile.del(karteFolderPath + karte.getImagePath42());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + karte.getImagePath42()), userId);
				karte.setImagePath42(null);
			}
			if(!GrStr.isBlank(karte.getImagePath43())){
				GrFile.del(karteFolderPath + karte.getImagePath43());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + karte.getImagePath43()), userId);
				karte.setImagePath43(null);
			}
			if(!GrStr.isBlank(karte.getImagePath44())){
				GrFile.del(karteFolderPath + karte.getImagePath44());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + karte.getImagePath44()), userId);
				karte.setImagePath44(null);
			}
			if(!GrStr.isBlank(karte.getImagePath45())){
				GrFile.del(karteFolderPath + karte.getImagePath45());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + karte.getImagePath45()), userId);
				karte.setImagePath45(null);
			}
			if(!GrStr.isBlank(karte.getImagePath46())){
				GrFile.del(karteFolderPath + karte.getImagePath46());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + karte.getImagePath46()), userId);
				karte.setImagePath46(null);
			}
			if(!GrStr.isBlank(karte.getImagePath47())){
				GrFile.del(karteFolderPath + karte.getImagePath47());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + karte.getImagePath47()), userId);
				karte.setImagePath47(null);
			}
			if(!GrStr.isBlank(karte.getImagePath48())){
				GrFile.del(karteFolderPath + karte.getImagePath48());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + karte.getImagePath48()), userId);
				karte.setImagePath48(null);
			}
			if(!GrStr.isBlank(karte.getImagePath49())){
				GrFile.del(karteFolderPath + karte.getImagePath49());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + karte.getImagePath49()), userId);
				karte.setImagePath49(null);
			}
			if(!GrStr.isBlank(karte.getImagePath50())){
				GrFile.del(karteFolderPath + karte.getImagePath50());
				this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + karte.getImagePath50()), userId);
				karte.setImagePath50(null);
			}
		}

//		// #1345 JEPC様カスタマイズ案件(iOS版電子カルテ)
//		if (imagePathEx != null) {
//			int i = 0;
//			for (String rec : imagePathEx) {
//				if (rec != null) {
//					imageSetValue(karte, uploadImage, karte.isImageServerSaveFlag(), false, i + 4 + 1,
//							karteFolderPath, fileNameHead, kokyakuCd, userId);
//				}
//				i++;
//			}
//		}

		return karte;
	}

//	/**
//	 * #1345 JEPC様カスタマイズ案件(iOS版電子カルテ)
//	 * カルテ画像の保存（一時フォルダから移動する）：１単位
//	 *
//	 * @param karte
//	 * @param uploadImage
//	 * @param imageServerSave
//	 * @param imageDefault
//	 * @param imageNum
//	 * @param karteFolderPath
//	 * @param fileNameHead
//	 * @param kokyakuCd
//	 * @param userId
//	 */
//	private void imageSetValue(KarteDto karte, HashMap<String, File> uploadImage, boolean imageServerSave, boolean imageDefault,
//			int imageNum, String karteFolderPath, String fileNameHead, Integer kokyakuCd, String userId) {
//		File tempFile;
//		File destFile;
//		String imagePath = karte.getImagePath(imageNum);
//		try {
//			if (imageServerSave && !imageDefault) {
//				String imageKey = "karte" + String.format("%02d", imageNum) + "Image";
//				if (uploadImage.containsKey(imageKey)) {
//					if (!GrStr.isBlank(imagePath)) {
//						GrFile.del(karteFolderPath + imagePath);
//						karte.setImagePath(imageNum, null);
//					}
//					tempFile = uploadImage.get(imageKey);
//					this.imageResize(tempFile);
//					destFile = new File(karteFolderPath + fileNameHead + imageKey + ".jpg");
//					if (destFile.exists())
//						destFile.delete();
//					if (tempFile.renameTo(destFile)) {
//						karte.setImagePath(imageNum, destFile.getName());
//					}
//					this.storageLimitRegFile(karte.getCompanyCd(), karte.getOfficeCd(), kokyakuCd, destFile, userId);
//				}
//			} else {
//				if (!GrStr.isBlank(imagePath)) {
//					GrFile.del(karteFolderPath + imagePath);
//					this.storageLimitDelFile(karte.getCompanyCd(), new File(karteFolderPath + imagePath), userId);
//					karte.setImagePath(imageNum, null);
//				}
//			}
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//	}

	/**
	 * カルテ画像のリサイズ
	 *  想定外サイズのファイルが入ってきたときリサイズする
	 * @param imageFile
	 */
	private void imageResize(File imageFile){

		try{

			//元画像
			BufferedImage orgImage = ImageIO.read(imageFile);

			int orgWidth = orgImage.getWidth();
			int orgHeight = orgImage.getHeight();

			if(orgWidth == KARTE_IMAGE_WIDTH  && orgHeight == KARTE_IMAGE_HEIGHT){
				return;
			}

			logger.warn("電子カルテ画像リサイズ発生 Width:" + orgWidth + " Height:" + orgHeight + " File:" + imageFile.toString());

			int imgWidth;
			int imgHeight;

			//横幅と縦幅で拡縮率が小さい方に合わせ、結果のサイズを求める
			if(Integer.valueOf(KARTE_IMAGE_WIDTH).doubleValue() / orgWidth < Integer.valueOf(KARTE_IMAGE_HEIGHT).doubleValue() / orgHeight){
				//横幅に合わせる
				imgWidth = KARTE_IMAGE_WIDTH;
				imgHeight = orgHeight * KARTE_IMAGE_WIDTH / orgWidth;
			}else{
				//縦幅に合わせる
				imgWidth = orgWidth * KARTE_IMAGE_HEIGHT / orgHeight;
				imgHeight = KARTE_IMAGE_HEIGHT;
			}

			//真ん中に配置するため開始位置を求める
			int left = (KARTE_IMAGE_WIDTH - imgWidth) / 2;
			int top = (KARTE_IMAGE_HEIGHT - imgHeight) / 2;

			//画像を作成する
			BufferedImage image = new BufferedImage(KARTE_IMAGE_WIDTH, KARTE_IMAGE_HEIGHT, BufferedImage.TYPE_INT_RGB);
			Graphics2D g = (Graphics2D)image.getGraphics();

			//白で塗りつぶす
			g.setColor(new Color(255, 255, 255));
			g.fillRect(0, 0, KARTE_IMAGE_WIDTH, KARTE_IMAGE_HEIGHT);

			//真ん中に元画像を描画する
			g.drawImage(orgImage, left, top, imgWidth, imgHeight, null);
			g.dispose();

			//pngで出力する
			ImageIO.write(image, "jpeg", imageFile);

		}catch(Exception e){
			e.printStackTrace();
		}

	}

	/**
	 * 容量制限追加
	 * @param companyCd
	 * @param officeCd
	 * @param kokyakuCd
	 * @param regFile
	 * @param userId
	 * @throws Exception
	 */
	private void storageLimitRegFile(Integer companyCd, Integer officeCd, Integer kokyakuCd, File regFile, String userId) throws Exception{

		String filePath = regFile.getPath().replace(this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY), "hm_data");
		Long fileSize = regFile.length();

		HansokuUserDto user = this.hansokuUserDao.selectById(companyCd, userId);

		this.storageLimitLogic.regFile(companyCd, officeCd, kokyakuCd, HmConst.HCD_FILE_TYPE_1, filePath, fileSize, null, userId, user);

		if(this.karteImageBackupFlag) {
			this.imageBackup(companyCd, officeCd, kokyakuCd, regFile, userId);
		}

	}

	/**
	 * 画像バックアップ
	 * @param companyCd
	 * @param officeCd
	 * @param kokyakuCd
	 * @param originalFile
	 * @param userId
	 * @throws Exception
	 */
	private void imageBackup(Integer companyCd, Integer officeCd, Integer kokyakuCd, File originalFile, String userId) throws Exception {

		String backupFolderPath =
				originalFile.getParent() +
				File.separator +
				HmConst.TABLET_BACKUP_FOLDER_NAME;

		GrFile.makeDirectory(backupFolderPath);

		String originalFileName = originalFile.getName();
		String backupFilePath;
		boolean existFile;
		do{
			backupFilePath =
				backupFolderPath +
				File.separator +
				GrFile.getNoExtencionFileName(originalFileName) + GrStr.getRandomStr() + "." + GrFile.getExtention(originalFileName);
			existFile = GrFile.isExistFile(backupFilePath);
		}while (existFile);

		File backupFile = new File(backupFilePath);
		GrFile.copyFile(originalFile, backupFile);

		String filePath = backupFile.getPath().replace(this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY), "hm_data");
		Long fileSize = backupFile.length();

		HansokuUserDto user = this.hansokuUserDao.selectById(companyCd, userId);

		this.storageLimitLogic.regFile(companyCd, officeCd, kokyakuCd, HmConst.HCD_FILE_TYPE_4, filePath, fileSize, null, userId, user);

	}

	/**
	 * 容量制限削除
	 * @param companyCd
	 * @param delFile
	 * @param userId
	 * @throws Exception
	 */
	private void storageLimitDelFile(Integer companyCd, File delFile, String userId) throws Exception{

		String filePath = delFile.getPath().replace(this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY), "hm_data");

		HansokuUserDto user = this.hansokuUserDao.selectById(companyCd, userId);

		this.storageLimitLogic.delFile(companyCd, filePath, user);

	}

	/**
	 * ログの保存
	 * @param companyCd
	 * @param log
	 * @throws IOException
	 */
	public void logSave(Integer companyCd, String log) throws IOException{

		String karteLogPath =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
			File.separator +
			HmConst.KARTE_LOG_FOLDER_NAME +
			File.separator +
			companyCd.toString() + "-" + GrDate.timestampToStr(GrDate.getSysTimestamp(), "yyyyMMddHHmmssS") + ".log";

		File file = new File(karteLogPath);
		GrFile.makeDirectory(file.getParentFile());

		FileWriter fileWriter = new FileWriter(file);
		BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
		bufferedWriter.write(log);
		bufferedWriter.close();
		fileWriter.close();

	}

	/**
	 * 画像一覧カスタマイズ判定
	 *  true:画像一覧カスタマイズ有効
	 *  false:画像一覧カスタマイズ無効
	 * @return
	 */
	private boolean isCustomizeImegelist(Integer companyCd) {
		return HmConst.PARAM_ON.equals(this.hmCommonLogic.getStrParam(companyCd, null, HmConst.PARAM_KARTE_CUSTOMIZE_IMEGELIST));
	}

}
