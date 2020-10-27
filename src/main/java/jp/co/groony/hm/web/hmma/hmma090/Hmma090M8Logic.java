/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.MgTmpIndividualDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.ReservationOshiraseCategoryDao;
import jp.co.groony.hm.dao.ReservationOshiraseCategoryMstDao;
import jp.co.groony.hm.dao.ReservationOshiraseDao;
import jp.co.groony.hm.dao.ReservationOshiraseKokyakuDao;
import jp.co.groony.hm.dao.ReservationOshiraseOfficeDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.ReservationOshiraseCategoryDto;
import jp.co.groony.hm.dto.ReservationOshiraseCategoryMstDto;
import jp.co.groony.hm.dto.ReservationOshiraseDto;
import jp.co.groony.hm.dto.ReservationOshiraseOfficeDto;
import jp.co.groony.hm.logic.HmDynamicTaskLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;


/**
 * LiveMembers設定
 * お知らせ作成
 *
 * @author ikemoto
 *
 */
public class Hmma090M8Logic extends Hmma090Logic {

	/**
	 * テンポラリ配信リストのDAO
	 */
	public MgTmpIndividualDao mgTmpIndividualDao;

	/**
	 * 店舗
	 */
	public OfficeDao officeDao;

	/**
	 * 販売促進アプリユーザ
	 */
	public HansokuUserDao hansokuUserDao;

	/**
	 * カテゴリマスタ
	 */
	public ReservationOshiraseCategoryMstDao reservationOshiraseCategoryMstDao;

	/**
	 * お知らせ
	 */
	public ReservationOshiraseDao reservationOshiraseDao;

	/**
	 * お知らせのカテゴリー
	 */
	public ReservationOshiraseCategoryDao reservationOshiraseCategoryDao;

	/**
	 * お知らせ 公開顧客
	 */
	public ReservationOshiraseKokyakuDao reservationOshiraseKokyakuDao;

	/**
	 * お知らせ 公開店舗
	 */
	public ReservationOshiraseOfficeDao reservationOshiraseOfficeDao;

	/**
	 * ダイナミックタスク制御用共通ロジック（API）
	 */
	public transient HmDynamicTaskLogic hmDynamicTaskLogic;

	/**
	 * 公開顧客数
	 *
	 * @param sessionId
	 * @return
	 */
	public int getKokyakuCnt(String sessionId) {
		return mgTmpIndividualDao.selectCountBySessionId(sessionId);
	}

	/**
	 * 店舗コードリストから店舗名リストの取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public List<String> getOfficeNameList(Integer companyCd, Integer[] officeCd) {

		List<String> ofNameList = new ArrayList<String>();
		List<OfficeDto> officeDtoList = this.officeDao.selectByOfficeCdList(companyCd, Arrays.asList(officeCd));
		for (OfficeDto officeDto : officeDtoList) {
			ofNameList.add(officeDto.getOfName());
		}

		return ofNameList;
	}

	/**
	 * 店舗取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public OfficeDto getOfficeDto(Integer companyCd, Integer officeCd) {
		return this.officeDao.selectByCompanyCdOfficeCd(companyCd, officeCd);
	}

	/**
	 * スタッフ取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public HansokuUserDto getHansokuUserDto(Integer companyCd, String haUserId) {
		return this.hansokuUserDao.selectById(companyCd, haUserId);
	}

	/**
	 * カテゴリコードリストからカテゴリ名リストの取得
	 *
	 * @param companyCd
	 * @param categoryCd
	 * @return
	 */
	public List<String> getCategoryNameList(Integer companyCd, Integer[] categoryCd) {

		List<String> categoryNameList = new ArrayList<String>();
		List<ReservationOshiraseCategoryMstDto> reservationOshiraseCategoryMstDtoList = this.reservationOshiraseCategoryMstDao.selectByCategoryCdList(companyCd, Arrays.asList(categoryCd));

		for (ReservationOshiraseCategoryMstDto reservationOshiraseCategoryMstDto : reservationOshiraseCategoryMstDtoList) {
			categoryNameList.add(reservationOshiraseCategoryMstDto.getRocCategoryName());
		}

		return categoryNameList;
	}

	/**
	 * 保存
	 *
	 * @param page
	 * @return
	 * @throws IOException
	 */
	public void save(final Hmma090M8Page page) throws IOException {

		Timestamp sysTimestamp = GrDate.getSysTimestamp();
		Integer companyCd = page.getHansokuUserDto().getCompanyCd();
		String haUserId = page.getHansokuUserDto().getHaUserId();

		//更新フラグ
		boolean updFlg = false;
		if (page.reservationOshiraseId != null && !GrStr.isBlank(page.opeKbn) && "1".equals(page.opeKbn)) {
			updFlg = true;
		}


		//お知らせ
		ReservationOshiraseDto reservationOshiraseDto = null;
		if (updFlg) {
			reservationOshiraseDto = this.reservationOshiraseDao.selectById(companyCd, page.reservationOshiraseId);
		} else {
			reservationOshiraseDto = new ReservationOshiraseDto();
		}

		//会社コード
        reservationOshiraseDto.setCompanyCd(companyCd);
        //タイトル
        reservationOshiraseDto.setRoTitle(page.roTitle);
        //公開日区分 1:[非公開]、2:[今すぐ公開]、3:[公開日指定]
        reservationOshiraseDto.setRoKoukaiKbn(page.roKoukaiKbn);
        //公開指定日時
        if ("1".equals(page.roKoukaiKbn)) {
        	reservationOshiraseDto.setRoKoukaiDate(null);
        } else if ("2".equals(page.roKoukaiKbn)) {
        	reservationOshiraseDto.setRoKoukaiDate(GrDate.rdownTimestamp(sysTimestamp, "SECOND"));
        } else {
        	Timestamp pTime = GrDate.strToTimestamp(GrStr.fixStr(page.releaseday_h.toString(), 2, "0") + ":" + GrStr.fixStr(page.releaseday_m.toString(), 2, "0"), "HH:mm");
        	reservationOshiraseDto.setRoKoukaiDate(GrDate.combineDateTime(page.releaseday, pTime, "SECOND"));
        }
        //投稿店舗コード
        reservationOshiraseDto.setRoToukouOfficeCd(page.roToukouOfficeCd);
        //投稿店舗名
        reservationOshiraseDto.setRoToukouOfficeName(page.roToukouOfficeName);
        //投稿スタッフID
        reservationOshiraseDto.setRoToukouUserId(page.roToukouUserId);
        //投稿スタッフ名
        reservationOshiraseDto.setRoToukouUserName(page.roToukouUserName);
        //更新ユーザ
        reservationOshiraseDto.setUpdUser(haUserId);
        //公開範囲区分
        reservationOshiraseDto.setRoRangeKbn(page.roRangeKbn);

		if (updFlg) {
    		//お知らせ 更新
    		this.reservationOshiraseDao.update(reservationOshiraseDto);
        } else {

            //登録ユーザ
            reservationOshiraseDto.setRegUser(haUserId);
            //登録日付
            reservationOshiraseDto.setRegDate(sysTimestamp);
            //更新日付
            reservationOshiraseDto.setTimestamp(sysTimestamp);

    		//お知らせ 登録
    		this.reservationOshiraseDao.insert(reservationOshiraseDto);
    		//お知らせID
    		reservationOshiraseDto.setReservationOshiraseId(this.reservationOshiraseDao.getCurrvalOshiraseIdSeq());
        }


		//お知らせのカテゴリー
		if (updFlg) {
			this.reservationOshiraseCategoryDao.deleteByOshiraseId(companyCd, page.reservationOshiraseId);
		}
		if (page.categoryCd != null) {

			List<ReservationOshiraseCategoryDto> reservationOshiraseCategoryDtoList = new ArrayList<ReservationOshiraseCategoryDto>();
			for (Integer oshiraseCategoryCd: page.categoryCd){

				ReservationOshiraseCategoryDto reservationOshiraseCategoryDto = new ReservationOshiraseCategoryDto();

        		//会社コード
        		reservationOshiraseCategoryDto.setCompanyCd(companyCd);
        		//お知らせID
        		reservationOshiraseCategoryDto.setReservationOshiraseId(reservationOshiraseDto.getReservationOshiraseId());
          		//カテゴリーコード
        		reservationOshiraseCategoryDto.setReservationOshiraseCategoryCd(oshiraseCategoryCd);
                //登録ユーザ
                reservationOshiraseCategoryDto.setRegUser(haUserId);
                //登録日付
                reservationOshiraseCategoryDto.setRegDate(sysTimestamp);
                //更新ユーザ
                reservationOshiraseCategoryDto.setUpdUser(haUserId);
                //更新日付
                reservationOshiraseCategoryDto.setTimestamp(sysTimestamp);

                reservationOshiraseCategoryDtoList.add(reservationOshiraseCategoryDto);
			}

    		//お知らせのカテゴリー 登録
            this.reservationOshiraseCategoryDao.insertBatch(reservationOshiraseCategoryDtoList);
		}


		//お知らせ 公開顧客 登録
		if (updFlg) {
			this.reservationOshiraseKokyakuDao.deleteByOshiraseId(companyCd, page.reservationOshiraseId);
		}
		if("2".equals(reservationOshiraseDto.getRoRangeKbn())) {
			this.reservationOshiraseKokyakuDao.insertByTempKokyaku(companyCd, reservationOshiraseDto.getReservationOshiraseId(), page.request.getRequestedSessionId());
		}


		//お知らせ 公開店舗
		if (updFlg) {
			this.reservationOshiraseOfficeDao.deleteByOshiraseId(companyCd, page.reservationOshiraseId);
		}
		if ("1".equals(reservationOshiraseDto.getRoRangeKbn()) && page.koukaiOfficeCd != null) {

			List<ReservationOshiraseOfficeDto> reservationOshiraseOfficeDtoList = new ArrayList<ReservationOshiraseOfficeDto>();
			for (Integer officeCd: page.koukaiOfficeCd){

				ReservationOshiraseOfficeDto reservationOshiraseOfficeDto = new ReservationOshiraseOfficeDto();

        		//会社コード
                reservationOshiraseOfficeDto.setCompanyCd(companyCd);
                //お知らせID
                reservationOshiraseOfficeDto.setReservationOshiraseId(reservationOshiraseDto.getReservationOshiraseId());
                //公開店舗コード
                reservationOshiraseOfficeDto.setOfficeCd(officeCd);
                //登録ユーザ
                reservationOshiraseOfficeDto.setRegUser(haUserId);
                //登録日付
                reservationOshiraseOfficeDto.setRegDate(sysTimestamp);
                //更新ユーザ
                reservationOshiraseOfficeDto.setUpdUser(haUserId);
                //更新日付
                reservationOshiraseOfficeDto.setTimestamp(sysTimestamp);

                reservationOshiraseOfficeDtoList.add(reservationOshiraseOfficeDto);

			}

			//お知らせ 公開店舗 登録
            reservationOshiraseOfficeDao.insertBatch(reservationOshiraseOfficeDtoList);
		}

		if (updFlg) {
    		String destDir =
    			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
    			HmConst.COMPANY_FOLDER_NAME + File.separator +
    			companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_OSHIRASE_FOLDER_NAME + File.separator +
    			reservationOshiraseDto.getReservationOshiraseId() + File.separator;
    		//一時フォルダの削除
    		GrFile.del(destDir);
		}


		//本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
		page.roText = page.roText.replace(HmConst.RITCH_TEXT_SLUSH, "/");
		page.roText = page.roText.replace("\\", "/");

		//tempフォルダ名がnullならば画像なし、またはテンプレートからの本文生成
		if (!GrStr.isBlank(page.tempDir)) {
    		//本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
    		String srcStr = HmConst.TEMP_FOLDER_NAME + "/" + page.tempDir + "/";
    		String destStr = reservationOshiraseDto.getReservationOshiraseId() + "/";
    		if (!GrStr.isBlank(page.roText)) {
    			page.roText = page.roText.replace(srcStr, destStr);
    		}
    		if (!GrStr.isBlank(page.roEyeCatchingImgUrl)) {
    			page.roEyeCatchingImgUrl = page.roEyeCatchingImgUrl.replace(srcStr, destStr);
    		}
		}

		//本文（本文に含まれる画像リンクは絶対URL）
		reservationOshiraseDto.setRoText(page.roText);
        //アイキャッチ画像 絶対URL
        reservationOshiraseDto.setRoEyeCatchingImgUrl(page.roEyeCatchingImgUrl);
		this.reservationOshiraseDao.update(reservationOshiraseDto);

		//一時フォルダから本番フォルダへHTML画像を移動
		//テンポラリフォルダ
		String srcDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_OSHIRASE_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + page.tempDir + File.separator +
			HmConst.LM_HTML_IMG_FOLDER_NAME + File.separator ;

		//本番フォルダ
		String destDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_OSHIRASE_FOLDER_NAME + File.separator +
			reservationOshiraseDto.getReservationOshiraseId() + File.separator +
			HmConst.LM_HTML_IMG_FOLDER_NAME + File.separator ;

		//フォルダ移動
		GrFile.moveDirectory(srcDir, destDir);
		//一時フォルダの削除
		GrFile.del(srcDir);
		//HTMLで未使用のファイルを削除
		this.hmCommonLogic.deleteNoUseHtmlImgFile(page.roText, destDir);

		//画像が無ければ削除
		if (GrFile.isExistDirectory(destDir)) {
			List<File> fList = GrFile.getFileListInDir(destDir);
			if (fList == null || fList.size() == 0) {
				GrFile.del(destDir);
			}
		}


		//アイキャッチ画像
		if (!GrStr.isBlank(page.roEyeCatchingImgUrl)) {

    		//一時フォルダから本番フォルダへHTML画像を移動
    		//テンポラリフォルダ
    		srcDir =
    			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
    			HmConst.COMPANY_FOLDER_NAME + File.separator +
    			companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_OSHIRASE_FOLDER_NAME + File.separator +
    			HmConst.TEMP_FOLDER_NAME + File.separator + page.tempDir + File.separator +
    			HmConst.LM_EYE_IMG_FOLDER_NAME + File.separator ;

    		//本番フォルダ
    		destDir =
    			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
    			HmConst.COMPANY_FOLDER_NAME + File.separator +
    			companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_OSHIRASE_FOLDER_NAME + File.separator +
    			reservationOshiraseDto.getReservationOshiraseId() + File.separator +
    			HmConst.LM_EYE_IMG_FOLDER_NAME + File.separator ;

    		//フォルダ移動
    		GrFile.moveDirectory(srcDir, destDir);
    		//一時フォルダの削除
    		GrFile.del(srcDir);
		}


		//本番フォルダ
		destDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_OSHIRASE_FOLDER_NAME + File.separator +
			reservationOshiraseDto.getReservationOshiraseId() + File.separator;

		//画像が無ければ削除
		if (GrFile.isExistDirectory(destDir)) {
			List<File> fList = GrFile.getFileListInDir(destDir);
			if (fList == null || fList.size() == 0) {
				GrFile.del(destDir);
			}
		}


		//テンポラリフォルダ
		srcDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_OSHIRASE_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + page.tempDir + File.separator;
		//一時フォルダの削除
		GrFile.del(srcDir);


		//push通知タスクの登録
		List<String> dtParamList = new ArrayList<String>();
		dtParamList.add(reservationOshiraseDto.getCompanyCd().toString());	//会社コード
		dtParamList.add(reservationOshiraseDto.getReservationOshiraseId().toString());

		Integer pushDtaskId = null;
		if("2".equals(reservationOshiraseDto.getRoKoukaiKbn())){
			//即時起動
			pushDtaskId = this.hmDynamicTaskLogic.registNonDelayDTask(
							"hmma090M6", page.getHansokuUserDto().getCompanyCd(),
							null, dtParamList, page.getHansokuUserDto().getHaUserId());

		}else if("3".equals(reservationOshiraseDto.getRoKoukaiKbn())){
			//日時指定起動
			pushDtaskId = this.hmDynamicTaskLogic.registTimerBootDTask(
							"hmma090M6", page.getHansokuUserDto().getCompanyCd(),
							GrDate.timestampToStr(reservationOshiraseDto.getRoKoukaiDate(), "yyyy/MM/dd HH:mm"),
							null, dtParamList, page.getHansokuUserDto().getHaUserId());
		}

		if (pushDtaskId != null) {
			this.reservationOshiraseDao.updatePushDtaskId(companyCd, reservationOshiraseDto.getReservationOshiraseId(), pushDtaskId);
		}

	}
}
