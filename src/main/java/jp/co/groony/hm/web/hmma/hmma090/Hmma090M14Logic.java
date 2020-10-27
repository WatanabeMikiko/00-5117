package jp.co.groony.hm.web.hmma.hmma090;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.util.UploadedFile;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.ReservationTextManagementDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * LiveMembers設定
 * デジタル診察券設定 ロジック
 * @author shirokawa
 */
public class Hmma090M14Logic extends Hmma090Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 予約ページ設定Dao
	 */
	public transient ReservationTextManagementDao reservationTextManagementDao;

	/**
	 * 営業所・店舗などDAO
	 */
	public transient OfficeDao officeDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 店舗数
	 *
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @return
	 */
	public int getOfficeCnt(Integer companyCd, Integer tenpoGroupNo) {
		return this.officeDao.selectCountByTenpoGroupNo2(companyCd, tenpoGroupNo);
	}

	/**
	 * 店舗ごとデジタル診察券設定を取得
	 */
	public List<ReservationTextManagementDto> getReservationTextManagementDtoList(Integer companyCd, Integer tenpoGroupNo, int fromCnt, int toCnt){

		List<ReservationTextManagementDto> rtmList = this.reservationTextManagementDao.selectPatientRegistrationCardByTenpoGroupNo(companyCd, tenpoGroupNo, fromCnt, toCnt);

		if(rtmList != null) {
			for(ReservationTextManagementDto rtm : rtmList) {
				rtm.setAttachPatientRegistrationCardImgFlg(!GrStr.isBlank(rtm.getPatientRegistrationCardImgUrl()));
			}
		}

		return rtmList;
	}

	/**
	 * 診察券画像をアップロードする
	 * @param uploadedFile
	 * @param tempDir
	 * @param huDto
	 * @return
	 * @throws IOException
	 * @throws InterruptedException
	 */
	public void uploadPatientRegistrationCardImage(ReservationTextManagementDto rtm, String tempDir, HansokuUserDto huDto) throws IOException, InterruptedException{

		UploadedFile prcImgFile = rtm.getPatientRegistrationCardImgFile();
		if(prcImgFile == null)return;

		//テンポラリフォルダ作成
		String prctmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator + huDto.getCompanyCd() + File.separator +
			HmConst.LM_FOLDER_NAME + File.separator +
			HmConst.LM_PATIENT_REGISTRATION_CARD_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + tempDir + File.separator;

		GrFile.makeDirectory(prctmpDir);

		String randomFileName = GrStr.getRandomStr(5,5);

		randomFileName = randomFileName + "." + GrFile.getExtention(prcImgFile.getName());

		//アップロード先パス（書き込み先）
		String wFilePath = prctmpDir + File.separator + randomFileName;
		//アップロード
		this.hmCommonLogic.uploadFile(prcImgFile, wFilePath);

		String fileUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
			HmConst.COMPANY_FOLDER_NAME + "/" +
			huDto.getCompanyCd() + "/" + HmConst.LM_FOLDER_NAME + "/" +
			HmConst.LM_PATIENT_REGISTRATION_CARD_FOLDER_NAME + "/" +
			HmConst.TEMP_FOLDER_NAME + "/" + tempDir + "/" +
			randomFileName;

		rtm.setAttachPatientRegistrationCardImgFlg(true);
		rtm.setPatientRegistrationCardImgTempPath(wFilePath);
		rtm.setPatientRegistrationCardImgUrl(fileUrl);

	}

	/**
	 * 一括反映 更新
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param enable
	 * @param attachImgFlg
	 * @param imgTempPath
	 * @param haUserId
	 * @throws IOException
	 */
	public void ikkatuUpdate(Integer companyCd, Integer tenpoGroupNo, boolean enable, boolean attachImgFlg, String imgTempPath, String haUserId ) throws IOException {

		//対象の店舗グループNOでリストを取得する
		List<ReservationTextManagementDto> rtmList = this.reservationTextManagementDao.selectPatientRegistrationCardByTenpoGroupNo(companyCd, tenpoGroupNo, 0, 0);

		//リストに設定値を設定する
		for(ReservationTextManagementDto rtm : rtmList) {
			rtm.setPatientRegistrationCardEnable(enable);
			rtm.setAttachPatientRegistrationCardImgFlg(attachImgFlg);
			rtm.setPatientRegistrationCardImgTempPath(imgTempPath);
		}

		//アップデート
		this.update(rtmList, haUserId, true);

		//一時ファイルを削除する
		GrFile.del(imgTempPath);
	}

	/**
	 * 更新
	 * @param reservationTextManagementItems
	 * @param haUserId
	 * @param ikkatuMode
	 * @throws IOException
	 */
	public void update(List<ReservationTextManagementDto> reservationTextManagementItems, String haUserId, boolean ikkatuMode ) throws IOException {

		for(ReservationTextManagementDto dto:reservationTextManagementItems){

			//画像がアップロードされている場合、一時フォルダから本番フォルダへ画像を移動
			if(!GrStr.isBlank(dto.getPatientRegistrationCardImgTempPath()) && dto.isAttachPatientRegistrationCardImgFlg()) {

				//画像ファイル
				File srcFile = new File(dto.getPatientRegistrationCardImgTempPath());

				//本番フォルダ
				String destDir =
					this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
					HmConst.COMPANY_FOLDER_NAME + File.separator + dto.getCompanyCd() + File.separator +
					HmConst.LM_FOLDER_NAME + File.separator +
					HmConst.LM_PATIENT_REGISTRATION_CARD_FOLDER_NAME + File.separator +
					dto.getOfficeCd() + File.separator;

				GrFile.makeDirectory(destDir);

				File destFile = new File(destDir + srcFile.getName());

				if(destFile.exists()) {
					destFile.delete();
				}

				if(ikkatuMode) {
					//一括反映時はコピーする
					GrFile.copyFile(srcFile, destFile);
				}else {
					//通常時は移動する
					GrFile.moveFile(srcFile, destFile);
				}

				String fileUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
						HmConst.COMPANY_FOLDER_NAME + "/" +
						dto.getCompanyCd() + "/" + HmConst.LM_FOLDER_NAME + "/" +
						HmConst.LM_PATIENT_REGISTRATION_CARD_FOLDER_NAME + "/" +
						dto.getOfficeCd() + "/" + destFile.getName();

				dto.setPatientRegistrationCardImgUrl(fileUrl);
				dto.setPatientRegistrationCardImgTempPath(null);
			}

			ReservationTextManagementDto reservationTextManagementDto =
				this.reservationTextManagementDao.selectById(dto.getCompanyCd(), dto.getOfficeCd());

			if(reservationTextManagementDto == null){
				reservationTextManagementDto = new ReservationTextManagementDto();
				reservationTextManagementDto.setCompanyCd(dto.getCompanyCd());
				reservationTextManagementDto.setOfficeCd(dto.getOfficeCd());

				//診察券有効
				reservationTextManagementDto.setPatientRegistrationCardEnable(dto.isPatientRegistrationCardEnable());
				//診察券画像絶対URL
				reservationTextManagementDto.setPatientRegistrationCardImgUrl(dto.getPatientRegistrationCardImgUrl());

				reservationTextManagementDto.setRegUser(haUserId);
				reservationTextManagementDto.setRegDate(GrDate.getSysTimestamp());
				reservationTextManagementDto.setUpdUser(haUserId);
				reservationTextManagementDto.setTimestamp(GrDate.getSysTimestamp());

				try{
					this.reservationTextManagementDao.insert(reservationTextManagementDto);
				}catch (NotSingleRowUpdatedRuntimeException e){
					//排他エラー
					throw new SRuntimeException("Wapp0001");
				}
			}else{

				//診察券有効
				reservationTextManagementDto.setPatientRegistrationCardEnable(dto.isPatientRegistrationCardEnable());
				//診察券画像絶対URL
				reservationTextManagementDto.setPatientRegistrationCardImgUrl(dto.getPatientRegistrationCardImgUrl());

				reservationTextManagementDto.setUpdUser(haUserId);
				try{
					this.reservationTextManagementDao.update(reservationTextManagementDto);
				}catch (NotSingleRowUpdatedRuntimeException e){
					//排他エラー
					throw new SRuntimeException("Wapp0001");
				}
			}

		}
	}

}
