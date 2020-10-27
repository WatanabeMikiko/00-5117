package jp.co.groony.hm.web.hmma.hmma090;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.ReservationTextManagementDao;
import jp.co.groony.hm.dao.UserServiceDao;
import jp.co.groony.hm.dto.ChangeDateTimeDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.dto.UserServiceDto;
import jp.co.groony.hm.logic.HmDynamicTaskLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrImage;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.util.UploadedFile;

/**
 * バナー作成画面 ロジック
 * @author a.satou
 *
 */
public class Hmma090M23Logic extends Hmma090Logic {

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/

	/**
	 * 店舗TBL Dao
	 */
	public OfficeDao officeDao;

	/**
	 * ユーザ個別使用サービス
	 */
	public transient UserServiceDao userServiceDao;

	public transient ReservationTextManagementDao reservationTextManagementDao;

	/**
	 * ダイナミックタスク制御用共通ロジック（API）
	 */
	public transient HmDynamicTaskLogic hmDynamicTaskLogic;

	/**
	 * ユーザ個別使用サービス取得
	 *
	 * @param companyCd
	 * @param haUserId
	 * @param serviceCd
	 * @return
	 */
	public UserServiceDto getUserServiceDto(Integer companyCd, String haUserId, String serviceCd) {
		return this.userServiceDao.selectById(haUserId, companyCd, serviceCd);
	}

	/**
	 * 店舗グループ全件数取得
	 * @return
	 */
	public int selectPosCoGrpAllCnt(final Integer tenpoGroupNo) {

		return this.tenpoGroupMappingDao.selectCntByTenpoGroupNo(tenpoGroupNo);
	}

	/**
	 *
	 * 店舗グループNoに対応する店舗グループ名を取得
	 * @param tenpoGroupNo
	 * @return
	 */
	public String selectTenpoGroup(final Integer tenpoGroupNo){
		return this.tenpoGroupDao.getTenpoGroupName(tenpoGroupNo);
	}

	/**
	 * バナー画像をアップロードする
	 *
	 * @param uploadedFile
	 * @param tempDir
	 * @param huDto
	 * @return
	 * @throws IOException
	 * @throws InterruptedException
	 */
	public String uploadBanerImage(final UploadedFile uploadedFile, final String tempDir, final HansokuUserDto huDto, boolean allSetSW) throws IOException, InterruptedException{

//		if(!allSetSW) {
			//テンポラリフォルダ作成
			String smgtmpDir =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.COMPANY_FOLDER_NAME + File.separator +
				huDto.getCompanyCd() + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_BANER_FOLDER_NAME + File.separator +
				HmConst.TEMP_FOLDER_NAME + File.separator + tempDir + File.separator;

			GrFile.del(smgtmpDir);
			GrFile.makeDirectory(smgtmpDir);

			String randomFileName = GrStr.getRandomStr(5,5);

			randomFileName = randomFileName + "." + GrFile.getExtention(uploadedFile.getName());

			//アップロード先パス（書き込み先）
			String wFilePath = smgtmpDir + File.separator + randomFileName;
			//アップロード
			this.hmCommonLogic.uploadFile(uploadedFile, wFilePath);
			GrImage.fix_size(750, wFilePath);

			String fileUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
				HmConst.COMPANY_FOLDER_NAME + "/" +
				huDto.getCompanyCd() + "/" + HmConst.LM_FOLDER_NAME + "/" + HmConst.LM_BANER_FOLDER_NAME + "/" +
				HmConst.TEMP_FOLDER_NAME + "/" + tempDir + "/" + randomFileName;

			return fileUrl;

//		} else {
//
//			List<ReservationTextManagementDto> reservationTextManagementList = new ArrayList<ReservationTextManagementDto>();
//			reservationTextManagementList = selectOfficeBanerList(huDto.getCompanyCd(), huDto.getTenpoGroupNo());
//
//			String fileUrl = null;
//			for(ReservationTextManagementDto rtmDto : reservationTextManagementList){
//
//				//テンポラリフォルダ作成
//				String smgtmpDir =
//					this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
//					HmConst.COMPANY_FOLDER_NAME + File.separator +
//					rtmDto.getCompanyCd() + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_BANER_FOLDER_NAME + File.separator +
//					HmConst.TEMP_FOLDER_NAME + File.separator + tempDir + File.separator;
//
//				GrFile.del(smgtmpDir);
//				GrFile.makeDirectory(smgtmpDir);
//
//				String randomFileName = GrStr.getRandomStr(5,5);
//
//				randomFileName = randomFileName + "." + GrFile.getExtention(uploadedFile.getName());
//
//				//アップロード先パス（書き込み先）
//				String wFilePath = smgtmpDir + File.separator + randomFileName;
//				//アップロード
//				this.hmCommonLogic.uploadFile(uploadedFile, wFilePath);
//				GrImage.fix_size(750, wFilePath);
//
//				fileUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
//					HmConst.COMPANY_FOLDER_NAME + "/" +
//					huDto.getCompanyCd() + "/" + HmConst.LM_FOLDER_NAME + "/" + HmConst.LM_BANER_FOLDER_NAME + "/" +
//					HmConst.TEMP_FOLDER_NAME + "/" + tempDir + "/" + randomFileName;
//			}
//			return fileUrl;
//		}
	}


	/**
	 * バナー画像の削除
	 *
	 * @param tempDir
	 * @param huDto
	 * @throws IOException
	 * @throws InterruptedException
	 */
	public void deleteBanerImage(final String tempDir, final HansokuUserDto huDto) throws IOException, InterruptedException{

		//テンポラリフォルダ削除
		String smgtmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_BANER_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + tempDir + File.separator ;

		GrFile.del(smgtmpDir);
	}

	/**
	 * バナー情報取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public ReservationTextManagementDto selectTempoBaner(Integer companyCd, Integer officeCd) {

		return this.reservationTextManagementDao.selectTempoBaner(companyCd, officeCd);
	}


	/**
	 * 店舗情報取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public ReservationTextManagementDto getReservationTextManagementDto(Integer companyCd, Integer officeCd) {
		return this.reservationTextManagementDao.selectTempoSyoukai(companyCd, officeCd);
	}

	/**
	 * 定休日情報取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public List<ChangeDateTimeDto> selectCdtList(Integer companyCd, Integer officeCd) {
		return this.changeDateTimeDao.selectByOfficeCd(companyCd, officeCd);
	}

	/**
	 * 登録
	 *
	 * @param page
	 * @return
	 * @throws IOException
	 */
	public void insert(final Hmma090M23Page page) throws IOException {

		//店舗設定
		if(!page.allSetSW) {
			Timestamp sysTimestamp = GrDate.getSysTimestamp();
			Integer companyCd = page.getHansokuUserDto().getCompanyCd();
			Integer officeCd = page.officeCd;
			String haUserId = page.getHansokuUserDto().getHaUserId();

			ReservationTextManagementDto rDto = this.getReservationTextManagementDto(companyCd, officeCd);

			//更新情報
			if(rDto != null) {

				ReservationTextManagementDto reservationTextManagementDto = new ReservationTextManagementDto();

				if(page.imgBanerImgUrl != null) {
					//本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
					page.imgBanerImgUrl = page.imgBanerImgUrl.replace(HmConst.RITCH_TEXT_SLUSH, "/");
					page.imgBanerImgUrl = page.imgBanerImgUrl.replace("\\", "/");

					//tempフォルダ名がnullならば画像なし、またはテンプレートからの本文生成
					if (!GrStr.isBlank(page.tempDir)) {
			    		//本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
			    		String srcStr = HmConst.TEMP_FOLDER_NAME + "/" + page.tempDir + "/";
			    		String destStr = officeCd + "/";
			    		if (!GrStr.isBlank(page.imgBanerImgUrl)) {
			    			reservationTextManagementDto.setImgBanerImgUrl(page.imgBanerImgUrl.replace(srcStr, destStr));
			    		}
					}
				}

				//バナー情報を更新
				reservationTextManagementDao.updateTempoBaner(haUserId,
						page.imgBanerLinkUrl, reservationTextManagementDto.getImgBanerImgUrl(), page.TinyMCE, companyCd, officeCd);

				//一時フォルダから本番フォルダへメイン画像を移動
				//テンポラリフォルダ
				String srcDir =
					this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
					HmConst.COMPANY_FOLDER_NAME + File.separator +
					companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_BANER_FOLDER_NAME + File.separator +
					HmConst.TEMP_FOLDER_NAME + File.separator + page.tempDir + File.separator;

				//本番フォルダ
				String destDir =
					this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
					HmConst.COMPANY_FOLDER_NAME + File.separator +
					companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_BANER_FOLDER_NAME + File.separator +
					officeCd + File.separator  ;

				//本番フォルダの削除
				GrFile.del(destDir);

				//フォルダ移動
				GrFile.moveDirectory(srcDir, destDir);
				//一時フォルダの削除
				GrFile.del(srcDir);


			} else {

				ReservationTextManagementDto reservationTextManagementDto = new ReservationTextManagementDto();

				//会社コード
				reservationTextManagementDto.setCompanyCd(companyCd);
				//店舗コード
				reservationTextManagementDto.setOfficeCd(officeCd);

				//登録ユーザ
				reservationTextManagementDto.setRegUser(haUserId);
		        //登録日付
				reservationTextManagementDto.setRegDate(sysTimestamp);
		        //更新ユーザ
				reservationTextManagementDto.setUpdUser(haUserId);
		        //更新日付
				reservationTextManagementDto.setTimestamp(sysTimestamp);

				//テキストバナー
				reservationTextManagementDto.setTextBanerText(page.TinyMCE);
		        //バナー画像リンクURL
		        reservationTextManagementDto.setImgBanerLinkUrl(page.imgBanerLinkUrl);
		        //バナー画像 絶対URL
		        reservationTextManagementDto.setImgBanerImgUrl(page.imgBanerImgUrl);
		        //バナー更新日時
		        reservationTextManagementDto.setBanerUpdDate(sysTimestamp);

				//本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
				page.imgBanerImgUrl = page.imgBanerImgUrl.replace(HmConst.RITCH_TEXT_SLUSH, "/");
				page.imgBanerImgUrl = page.imgBanerImgUrl.replace("\\", "/");

				//tempフォルダ名がnullならば画像なし、またはテンプレートからの本文生成
				if (!GrStr.isBlank(page.tempDir)) {
		    		//本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
		    		String srcStr = HmConst.TEMP_FOLDER_NAME + "/" + page.tempDir + "/";
		    		String destStr = officeCd + "/";
		    		if (!GrStr.isBlank(page.imgBanerImgUrl)) {
		    			reservationTextManagementDto.setImgBanerImgUrl(page.imgBanerImgUrl.replace(srcStr, destStr));
		    		}

				}
				//更新
				reservationTextManagementDao.insert(reservationTextManagementDto);

				//一時フォルダから本番フォルダへメイン画像を移動
				//テンポラリフォルダ
				String srcDir =
					this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
					HmConst.COMPANY_FOLDER_NAME + File.separator +
					companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_BANER_FOLDER_NAME + File.separator +
					HmConst.TEMP_FOLDER_NAME + File.separator + page.tempDir + File.separator;

				//本番フォルダ
				String destDir =
					this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
					HmConst.COMPANY_FOLDER_NAME + File.separator +
					companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_BANER_FOLDER_NAME + File.separator +
					reservationTextManagementDto.getOfficeCd() + File.separator  ;

				//フォルダ移動
				GrFile.moveDirectory(srcDir, destDir);
				//一時フォルダの削除
				GrFile.del(srcDir);

				//テンポラリフォルダ
				srcDir =
					this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
					HmConst.COMPANY_FOLDER_NAME + File.separator +
					companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_BANER_FOLDER_NAME + File.separator +
					HmConst.TEMP_FOLDER_NAME + File.separator + page.tempDir + File.separator;
				//一時フォルダの削除
				GrFile.del(srcDir);
			}

			//プッシュ通知のバナーが更新された時がONの場合に通知する。
			if (rDto != null && rDto.isPushBanerUpdateFlg()) {
	    		//push通知タスクの登録
	    		List<String> dtParamList = new ArrayList<String>();
	    		dtParamList.add(companyCd.toString());	//会社コード
	    		dtParamList.add(officeCd.toString());
	
				//即時起動
	    		Integer pushDtaskId = null;
				pushDtaskId = this.hmDynamicTaskLogic.registNonDelayDTask(
								"hmma090M7", page.getHansokuUserDto().getCompanyCd(),
								null, dtParamList, page.getHansokuUserDto().getHaUserId());
	
	    		if (pushDtaskId != null) {
	    			this.reservationTextManagementDao.updateBanerPushDtaskId(companyCd, officeCd, pushDtaskId);
	    		}
			}
		}

/* 全店舗へのpushは重いので削除
		//一括設定
		} else {

			List<ReservationTextManagementDto> reservationTextManagementList = new ArrayList<ReservationTextManagementDto>();
			reservationTextManagementList = selectOfficeBanerList(page.getHansokuUserDto().getCompanyCd(), page.getHansokuUserDto().getTenpoGroupNo());

			for(ReservationTextManagementDto rtmDto : reservationTextManagementList){
				Timestamp sysTimestamp = GrDate.getSysTimestamp();
				Integer companyCd = page.getHansokuUserDto().getCompanyCd();
				Integer officeCd = rtmDto.getOfficeCd();
				String haUserId = page.getHansokuUserDto().getHaUserId();

				//本番フォルダ
				String destDir =
					this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
					HmConst.COMPANY_FOLDER_NAME + File.separator +
					companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_BANER_FOLDER_NAME + File.separator +
					officeCd + File.separator  ;

				//本番用店舗フォルダを削除
				GrFile.del(destDir);

				ReservationTextManagementDto rDto = this.getReservationTextManagementDto(companyCd, officeCd);

				//更新情報
				if(rDto != null) {

					ReservationTextManagementDto reservationTextManagementDto = new ReservationTextManagementDto();

					//本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
					page.imgBanerImgUrl = page.imgBanerImgUrl.replace(HmConst.RITCH_TEXT_SLUSH, "/");
					page.imgBanerImgUrl = page.imgBanerImgUrl.replace("\\", "/");

					//tempフォルダ名がnullならば画像なし、またはテンプレートからの本文生成
					if (!GrStr.isBlank(page.tempDir)) {
			    		//本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
			    		String srcStr = HmConst.TEMP_FOLDER_NAME + "/" + page.tempDir + "/";
			    		String destStr = officeCd + "/";
			    		if (!GrStr.isBlank(page.imgBanerImgUrl)) {
			    			reservationTextManagementDto.setImgBanerImgUrl(page.imgBanerImgUrl.replace(srcStr, destStr));
			    		}

					}
					//バナー情報を更新
					reservationTextManagementDao.updateTempoBaner(haUserId,
							page.imgBanerLinkUrl, reservationTextManagementDto.getImgBanerImgUrl(), page.TinyMCE, companyCd, officeCd);

					//一時フォルダから本番フォルダへメイン画像を移動
					//テンポラリフォルダ
					String srcDir =
						this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
						HmConst.COMPANY_FOLDER_NAME + File.separator +
						companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_BANER_FOLDER_NAME + File.separator +
						HmConst.TEMP_FOLDER_NAME + File.separator + page.tempDir + File.separator;

					//本番フォルダ
					destDir =
						this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
						HmConst.COMPANY_FOLDER_NAME + File.separator +
						companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_BANER_FOLDER_NAME + File.separator +
						officeCd + File.separator  ;

					//フォルダコピー
					GrFile.copyDirectory(srcDir, destDir);

				} else {

					ReservationTextManagementDto reservationTextManagementDto = new ReservationTextManagementDto();

					//会社コード
					reservationTextManagementDto.setCompanyCd(companyCd);
					//店舗コード
					reservationTextManagementDto.setOfficeCd(officeCd);

					//登録ユーザ
					reservationTextManagementDto.setRegUser(haUserId);
			        //登録日付
					reservationTextManagementDto.setRegDate(sysTimestamp);
			        //更新ユーザ
					reservationTextManagementDto.setUpdUser(haUserId);
			        //更新日付
					reservationTextManagementDto.setTimestamp(sysTimestamp);

					//テキストバナー
					reservationTextManagementDto.setTextBanerText(page.TinyMCE);
			        //バナー画像リンクURL
			        reservationTextManagementDto.setImgBanerLinkUrl(page.imgBanerLinkUrl);
			        //バナー画像 絶対URL
			        reservationTextManagementDto.setImgBanerImgUrl(page.imgBanerImgUrl);
			        //バナー更新日時
			        reservationTextManagementDto.setBanerUpdDate(sysTimestamp);

					//本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
					page.imgBanerImgUrl = page.imgBanerImgUrl.replace(HmConst.RITCH_TEXT_SLUSH, "/");
					page.imgBanerImgUrl = page.imgBanerImgUrl.replace("\\", "/");

					//tempフォルダ名がnullならば画像なし、またはテンプレートからの本文生成
					if (!GrStr.isBlank(page.tempDir)) {
			    		//本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
			    		String srcStr = HmConst.TEMP_FOLDER_NAME + "/" + page.tempDir + "/";
			    		String destStr = officeCd + "/";
			    		if (!GrStr.isBlank(page.imgBanerImgUrl)) {
			    			reservationTextManagementDto.setImgBanerImgUrl(page.imgBanerImgUrl.replace(srcStr, destStr));
			    		}

					}
					//更新
					reservationTextManagementDao.insert(reservationTextManagementDto);

					//一時フォルダから本番フォルダへメイン画像を移動
					//テンポラリフォルダ
					String srcDir =
						this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
						HmConst.COMPANY_FOLDER_NAME + File.separator +
						companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_BANER_FOLDER_NAME + File.separator +
						HmConst.TEMP_FOLDER_NAME + File.separator + page.tempDir + File.separator;

					//本番フォルダ
					destDir =
						this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
						HmConst.COMPANY_FOLDER_NAME + File.separator +
						companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_BANER_FOLDER_NAME + File.separator +
						reservationTextManagementDto.getOfficeCd() + File.separator  ;

					//フォルダ移動
					GrFile.moveDirectory(srcDir, destDir);
					//一時フォルダの削除
					GrFile.del(srcDir);

					//テンポラリフォルダ
					srcDir =
						this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
						HmConst.COMPANY_FOLDER_NAME + File.separator +
						companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_BANER_FOLDER_NAME + File.separator +
						HmConst.TEMP_FOLDER_NAME + File.separator + page.tempDir + File.separator;
					//一時フォルダの削除
					GrFile.del(srcDir);
				}
			}

			//一時フォルダから本番フォルダへメイン画像を移動
			//テンポラリフォルダ
			String srcDir =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.COMPANY_FOLDER_NAME + File.separator +
				page.getHansokuUserDto().getCompanyCd() + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_BANER_FOLDER_NAME + File.separator +
				HmConst.TEMP_FOLDER_NAME + File.separator + page.tempDir + File.separator;

			//一時フォルダの削除
			GrFile.del(srcDir);

			//テンポラリフォルダ
			srcDir =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.COMPANY_FOLDER_NAME + File.separator +
				page.getHansokuUserDto().getCompanyCd() + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_BANER_FOLDER_NAME + File.separator +
				HmConst.TEMP_FOLDER_NAME + File.separator + page.tempDir + File.separator;
			//一時フォルダの削除
			GrFile.del(srcDir);
		}
*/
	}

	/**
	 * 店舗グループ一覧取得
	 * @param
	 * @return
	 */
	public List<ReservationTextManagementDto> selectOfficeBanerList(Integer companyCd, Integer tenpoGroupNo) {

		return this.reservationTextManagementDao.selectOfficeBanerList(companyCd, 	tenpoGroupNo);
	}

	/**
	 * 画像をテンポラリへ移動
	 *
	 * @param companyCd
	 * @param reservationOshiraseId
	 * @param tempDir
	 * @throws IOException
	 */
	public void imageToTemp(Integer companyCd, Integer officeCd, String tempDir) throws IOException {

		//テンポラリフォルダ
		String destDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_BANER_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + tempDir + File.separator;

		//本番フォルダ
		String srcDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_BANER_FOLDER_NAME + File.separator +
			officeCd + File.separator  ;

		//コピー
		if (GrFile.isExistDirectory(srcDir)) {
			GrFile.makeDirectory(destDir);
			GrFile.copyDirectory(srcDir, destDir);
		}
	}
}
