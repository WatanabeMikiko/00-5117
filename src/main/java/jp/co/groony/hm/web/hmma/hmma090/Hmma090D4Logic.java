/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.util.UploadedFile;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.RinxEventDao;
import jp.co.groony.hm.dao.RinxEventGroupDao;
import jp.co.groony.hm.dao.RinxEventGroupMapDao;
import jp.co.groony.hm.dao.RinxEventPointDao;
import jp.co.groony.hm.dao.RinxEventTeamDao;
import jp.co.groony.hm.dao.RinxEventTeamGroupDao;
import jp.co.groony.hm.dao.RinxEventTeamOfficeDao;
import jp.co.groony.hm.dao.RinxEventUserRoleDao;
import jp.co.groony.hm.dao.UserRoleDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.RinxEventDto;
import jp.co.groony.hm.dto.RinxEventGroupDto;
import jp.co.groony.hm.dto.RinxEventPointDto;
import jp.co.groony.hm.dto.RinxEventTeamDto;
import jp.co.groony.hm.dto.RinxEventTeamGroupDto;
import jp.co.groony.hm.dto.RinxEventTeamOfficeDto;
import jp.co.groony.hm.dto.RinxEventUserRoleDto;
import jp.co.groony.hm.dto.UserRoleDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrImage;
import jp.co.groony.util.GrNumeric;
import jp.co.groony.util.GrStr;


/**
 * RINX イベント登録更新
 *
 * @author ikemoto
 *
 */
public class Hmma090D4Logic extends Hmma090Logic {

	/**
	 * 店舗のDAO
	 */
	public OfficeDao officeDao;

	/**
	 * リンクスイベントDAO
	 */
	public RinxEventDao rinxEventDao;

	/**
	 * イベントで付与するポイントDAO
	 */
	public RinxEventPointDao rinxEventPointDao;

	/**
	 * イベントに参加するチームDAO
	 */
	public RinxEventTeamDao rinxEventTeamDao;

	/**
	 * イベントチームに所属する店舗DAO
	 */
	public RinxEventTeamOfficeDao rinxEventTeamOfficeDao;

	/**
	 * イベントチームに所属する店舗グループDAO
	 */
	public RinxEventTeamGroupDao rinxEventTeamGroupDao;

	/**
	 * ユーザ職種テーブルDAO
	 */
	public UserRoleDao userRoleDao;

	/**
	 * イベントの対象職種DAO
	 */
	public RinxEventUserRoleDao rinxEventUserRoleDao;

	/**
	 * イベント用店舗グループDAO
	 */
	public RinxEventGroupDao rinxEventGroupDao;

	/**
	 * イベント用店舗グループに所属する店舗DAO
	 */
	public RinxEventGroupMapDao rinxEventGroupMapDao;

	/**
	 * イベント用店舗グループに所属する店舗名リスト設定
	 *
	 * @param rinxEventGroupDtoList
	 */
	public void setOfficeList(List<RinxEventGroupDto> rinxEventGroupDtoList) {

		if (rinxEventGroupDtoList != null) {
			for (RinxEventGroupDto rinxEventGroupDto : rinxEventGroupDtoList) {
				rinxEventGroupDto.setOfficeDtoItems(this.rinxEventGroupMapDao.selectOfficeList(rinxEventGroupDto.getCompanyCd(), rinxEventGroupDto.getRinxEventGroupCd()));
			}
		}
	}

	/**
	 * ユーザ職種リスト
	 *
	 * @param companyCd
	 * @return
	 */
	public List<UserRoleDto> getUserRoleDtoList(Integer companyCd) {
		return userRoleDao.selectByCompanyCd(companyCd);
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
	public String uploadEyecatchImage(final UploadedFile uploadedFile, final String tempDir, final HansokuUserDto huDto) throws IOException, InterruptedException{

		//テンポラリフォルダ作成
		String smgtmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator + HmConst.RINX_EVENT_BANNER_FOLDER_NAME + File.separator +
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
			huDto.getCompanyCd() + "/" + HmConst.RINX_EVENT_BANNER_FOLDER_NAME + "/" +
			HmConst.TEMP_FOLDER_NAME + "/" + tempDir + "/" + randomFileName;

		return fileUrl;
	}


	/**
	 * アップロードバナー画像の削除
	 *
	 * @param tempDir
	 * @param huDto
	 * @throws IOException
	 * @throws InterruptedException
	 */
	public void deleteEyecatchImage(final String tempDir, final HansokuUserDto huDto) throws IOException, InterruptedException{

		//テンポラリフォルダ削除
		String smgtmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator + HmConst.RINX_EVENT_BANNER_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + tempDir + File.separator;

		GrFile.del(smgtmpDir);
	}

	/**
	 * 画像をテンポラリへ移動
	 *
	 * @param companyCd
	 * @param eventId
	 * @param tempDir
	 * @return テンポラリファイル名
	 * @throws IOException
	 */
	public String imageToTemp(Integer companyCd, Integer eventId, String tempDir, String fileName) throws IOException {

		if (GrStr.isBlank(fileName)) {
			return null;
		}

		String randomFileName = GrStr.getRandomStr(5,5);
		randomFileName = randomFileName + "." + GrFile.getExtention(fileName);

		//テンポラリフォルダ
		String destDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator + HmConst.RINX_EVENT_BANNER_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + tempDir + File.separator;

		GrFile.del(destDir);
		GrFile.makeDirectory(destDir);

		//本番フォルダ
		String srcDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator + HmConst.RINX_EVENT_BANNER_FOLDER_NAME + File.separator + fileName;
		//コピー
		GrFile.copyFile(srcDir, destDir + randomFileName);
		
		return randomFileName;
	}

	/**
	 * 画像をテンポラリへ移動
	 *
	 * @param companyCd
	 * @param eventId
	 * @param tempDir
	 * @return テンポラリファイル名
	 * @throws IOException
	 */
	public String imageToListTemp(Integer companyCd, Integer eventId, String tempDir, String fileName) throws IOException {

		if (GrStr.isBlank(fileName)) {
			return null;
		}

		String randomFileName = GrStr.getRandomStr(5,5);
		randomFileName = randomFileName + "." + GrFile.getExtention(fileName);

		//テンポラリフォルダ
		String destDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator + HmConst.RINX_LIST_BANNER_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + tempDir + File.separator;

		GrFile.del(destDir);
		GrFile.makeDirectory(destDir);

		//本番フォルダ
		String srcDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator + HmConst.RINX_LIST_BANNER_FOLDER_NAME + File.separator + fileName;
		//コピー
		GrFile.copyFile(srcDir, destDir + randomFileName);
		
		return randomFileName;
	}

	/**
	 * テンポラリフォルダ削除
	 *
	 * @param companyCd
	 * @param tempDir
	 * @throws IOException
	 */
	public void delTempImage(Integer companyCd, String tempDir) throws IOException {

		//テンポラリフォルダ
		String srcDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator + HmConst.RINX_EVENT_BANNER_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + tempDir + File.separator;
		//一時フォルダの削除
		GrFile.del(srcDir);
	}

	/**
	 * 店舗グループリスト取得
	 *
	 * @param companyCd
	 * @return
	 */
	public List<RinxEventGroupDto> getTenpoGroupList(Integer companyCd) {
		return this.rinxEventGroupDao.selectByCompanyCd(companyCd, null, 0, 0);
	}

	/**
	 * 店舗リスト取得
	 *
	 * @param companyCd
	 * @return
	 */
	public List<OfficeDto> getOfficeList(Integer companyCd) {
		return this.officeDao.selectSimpleByCompanyCd(companyCd);
	}

	/**
	 * イベント登録
	 *
	 * @param page
	 * @throws IOException
	 */
	public void save(final Hmma090D4Page page) throws IOException {

		Timestamp sysTimestamp = GrDate.getSysTimestamp();
		Integer companyCd = page.getHansokuUserDto().getCompanyCd();
		String haUserId = page.getHansokuUserDto().getHaUserId();

		//リンクスイベント
		RinxEventDto rinxEventDto = null;
		//登録
		if (page.eventId == null) {
			rinxEventDto = new RinxEventDto();
			//会社コード
			rinxEventDto.setCompanyCd(companyCd);
		} else {
			rinxEventDto = this.getRinxEventDto(companyCd, page.eventId);
		}
		//イベントタイトル
		rinxEventDto.setEventTitle(page.eventTitle);
		//イベント開始月
		if (page.eventYYYYMM != null) {
			//イベント開始日
			rinxEventDto.setEventStartDate(page.eventYYYYMM);
			//イベント終了日
			rinxEventDto.setEventEndDate(GrDate.endMonth(page.eventYYYYMM));
		}
		//イベント概要
		rinxEventDto.setEventOverview(page.eventOverview);
		//コメント枠
		rinxEventDto.setListComment(page.listComment);
		//更新ユーザ
		rinxEventDto.setUpdUser(haUserId);
		//対象データ（1:売上、2:アビリティ、3:新規売上、4:追加売上）
		rinxEventDto.setTargetDataKbn(page.targetDataKbn);


		//登録
		if (page.eventId == null) {
			//登録ユーザ
			rinxEventDto.setRegUser(haUserId);
			//登録日付
			rinxEventDto.setRegDate(sysTimestamp);
			this.rinxEventDao.insert(rinxEventDto);
			//更新日付
			rinxEventDto.setTimestamp(sysTimestamp);
			//イベントID
			rinxEventDto.setEventId(rinxEventDao.getCurrvalRinxEventEventIdSeq());
		//更新
		} else {
			this.rinxEventDao.update(rinxEventDto);
		}

		//イベントバナー
		if (!GrStr.isBlank(page.roEyeCatchingImgUrl)) {

			String fileName = GrFile.getFnameFromUrl(page.roEyeCatchingImgUrl);

			//テンポラリファイル
			String srcDir =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.COMPANY_FOLDER_NAME + File.separator +
				companyCd + File.separator + HmConst.RINX_EVENT_BANNER_FOLDER_NAME + File.separator +
				HmConst.TEMP_FOLDER_NAME + File.separator + page.tempDir + File.separator;


			//本番ファイル
			String destDir =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.COMPANY_FOLDER_NAME + File.separator +
				companyCd + File.separator + HmConst.RINX_EVENT_BANNER_FOLDER_NAME + File.separator + rinxEventDto.getEventId() + "." +GrFile.getExtention(fileName);
			//コピー
			GrFile.copyFile(srcDir + fileName, destDir);

			rinxEventDao.updateEventBanner(companyCd, rinxEventDto.getEventId(), rinxEventDto.getEventId() + "." +GrFile.getExtention(fileName));
		} else if (page.eventId != null) {
			rinxEventDao.updateEventBanner(companyCd, rinxEventDto.getEventId(), null);
		}

		//一覧用イベントバナー
		if (!GrStr.isBlank(page.listBannerImgUrl)) {

			String fileName = GrFile.getFnameFromUrl(page.listBannerImgUrl);

			//テンポラリファイル
			String srcDir =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.COMPANY_FOLDER_NAME + File.separator +
				companyCd + File.separator + HmConst.RINX_LIST_BANNER_FOLDER_NAME + File.separator +
				HmConst.TEMP_FOLDER_NAME + File.separator + page.tempDir + File.separator;


			//本番ファイル
			String destDir =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.COMPANY_FOLDER_NAME + File.separator +
				companyCd + File.separator + HmConst.RINX_LIST_BANNER_FOLDER_NAME + File.separator + rinxEventDto.getEventId() + "." +GrFile.getExtention(fileName);
			//コピー
			GrFile.copyFile(srcDir + fileName, destDir);

			rinxEventDao.updateListBanner(companyCd, rinxEventDto.getEventId(), rinxEventDto.getEventId() + "." +GrFile.getExtention(fileName));
		} else if (page.eventId != null) {
			rinxEventDao.updateListBanner(companyCd, rinxEventDto.getEventId(), null);
		}

		//テンポラリ画像削除
		if (!GrStr.isBlank(page.tempDir)) {

			String srcDir =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.COMPANY_FOLDER_NAME + File.separator +
				companyCd + File.separator + HmConst.RINX_EVENT_BANNER_FOLDER_NAME + File.separator +
				HmConst.TEMP_FOLDER_NAME + File.separator + page.tempDir + File.separator;

			GrFile.del(srcDir);

			srcDir =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.COMPANY_FOLDER_NAME + File.separator +
				companyCd + File.separator + HmConst.RINX_LIST_BANNER_FOLDER_NAME + File.separator +
				HmConst.TEMP_FOLDER_NAME + File.separator + page.tempDir + File.separator;

			GrFile.del(srcDir);
		}

		//イベントの対象職種
		if (page.eventId != null) {
			this.rinxEventUserRoleDao.deleteByEventId(companyCd, page.eventId);
		}
		if (page.userRoleDtoItems != null) {
			List<RinxEventUserRoleDto> rinxEventUserRoleDtoList = new ArrayList<RinxEventUserRoleDto>();
			RinxEventUserRoleDto rinxEventUserRoleDto = null;
			for (UserRoleDto userRoleDto : page.userRoleDtoItems) {

				if (userRoleDto.isSelectedFlg()) {

					rinxEventUserRoleDto = new RinxEventUserRoleDto();
					//会社コード
					rinxEventUserRoleDto.setCompanyCd(companyCd);
					//イベントID
					rinxEventUserRoleDto.setEventId(rinxEventDto.getEventId());
					//ユーザ職種コード
					rinxEventUserRoleDto.setUserRoleCd(userRoleDto.getUserRoleCd());
					//登録ユーザ
					rinxEventUserRoleDto.setRegUser(haUserId);
					//登録日付
					rinxEventUserRoleDto.setRegDate(sysTimestamp);
					//更新ユーザ
					rinxEventUserRoleDto.setUpdUser(haUserId);
					//更新日付
					rinxEventUserRoleDto.setTimestamp(sysTimestamp);
					rinxEventUserRoleDtoList.add(rinxEventUserRoleDto);
				}
			}
			this.rinxEventUserRoleDao.insertBatch(rinxEventUserRoleDtoList);
		}

		//イベントで付与するポイント
		if (page.eventId != null) {
			this.rinxEventPointDao.deleteByEventId(companyCd, page.eventId);
		}
		if (page.pointItems != null) {
			List<RinxEventPointDto> rinxEventPointDtoList = new ArrayList<RinxEventPointDto>();
			RinxEventPointDto rinxEventPointDto = null;
			for (RinxEventPointDto pointDto : page.pointItems) {

				//順位
				rinxEventPointDto = new RinxEventPointDto(pointDto.getRank());
				//会社コード
				rinxEventPointDto.setCompanyCd(companyCd);
				//イベントID
				rinxEventPointDto.setEventId(rinxEventDto.getEventId());
				//ポイント
				rinxEventPointDto.setPoint(GrNumeric.n2z(pointDto.getPoint()));
				//登録ユーザ
				rinxEventPointDto.setRegUser(haUserId);
				//登録日付
				rinxEventPointDto.setRegDate(sysTimestamp);
				//更新ユーザ
				rinxEventPointDto.setUpdUser(haUserId);
				//更新日付
				rinxEventPointDto.setTimestamp(sysTimestamp);
				rinxEventPointDtoList.add(rinxEventPointDto);
			}

			this.rinxEventPointDao.insertBatch(rinxEventPointDtoList);
		}


		//イベントに参加するチーム

		//更新はdelete,insert使えない（チームごとの集計が消えるから）
		//登録済みのチームはupdateする

		//削除したチームをDeleteする。 ※イベントチームに所属する店舗・店舗グループはトリガーで削除される。
		if (page.rinxEventTeamDtoDelList != null) {
			rinxEventTeamDao.deleteBatch(page.rinxEventTeamDtoDelList);
		}

		if (page.rinxEventTeamDtoItems != null) {

			//チームのメンバー（店舗、店舗グループ）
			RinxEventTeamDto rinxEventTeamDto = null;
			List<RinxEventTeamOfficeDto> rinxEventTeamOfficeDtoList = new ArrayList<RinxEventTeamOfficeDto>();
			RinxEventTeamOfficeDto rinxEventTeamOfficeDto = null;
			List<RinxEventTeamGroupDto> rinxEventTeamGroupDtoList = new ArrayList<RinxEventTeamGroupDto>();
			RinxEventTeamGroupDto rinxEventTeamGroupDto = null;

			for (RinxEventTeamDto teamDto : page.rinxEventTeamDtoItems) {

				rinxEventTeamDto = rinxEventTeamDao.selectById(companyCd, rinxEventDto.getEventId(), teamDto.getEventTeamId());

				//新規 ※変更できる箇所がないので更新はない。
				if(rinxEventTeamDto == null) {
					rinxEventTeamDto = new RinxEventTeamDto();
	
					//会社コード
					rinxEventTeamDto.setCompanyCd(companyCd);
					//イベントID
					rinxEventTeamDto.setEventId(rinxEventDto.getEventId());
					//イベントチーム名
					rinxEventTeamDto.setEventTeamName(teamDto.getEventTeamName());
					//登録ユーザ
					rinxEventTeamDto.setRegUser(haUserId);
					//登録日付
					rinxEventTeamDto.setRegDate(sysTimestamp);
					//更新ユーザ
					rinxEventTeamDto.setUpdUser(haUserId);
					//更新日付
					rinxEventTeamDto.setTimestamp(sysTimestamp);

					rinxEventTeamDao.insert(rinxEventTeamDto);

					//イベントチームIDを設定
					rinxEventTeamDto.setEventTeamId(rinxEventTeamDao.getCurrvalRinxEventTeamEventTeamIdSeq());
					teamDto.setEventTeamId(rinxEventTeamDto.getEventTeamId());

					//イベントチームに所属する店舗
					if (teamDto.getRinxEventTeamOfficeDtoItems() != null) {
	
						for (RinxEventTeamOfficeDto officeDto : teamDto.getRinxEventTeamOfficeDtoItems()) {
		
							rinxEventTeamOfficeDto = new RinxEventTeamOfficeDto();
							//会社コード
							rinxEventTeamOfficeDto.setCompanyCd(companyCd);
							//イベントID
							rinxEventTeamOfficeDto.setEventId(rinxEventDto.getEventId());
							//イベントチームID
							rinxEventTeamOfficeDto.setEventTeamId(teamDto.getEventTeamId());
							//店舗コード
							rinxEventTeamOfficeDto.setOfficeCd(officeDto.getOfficeCd());
							//登録ユーザ
							rinxEventTeamOfficeDto.setRegUser(haUserId);
							//登録日付
							rinxEventTeamOfficeDto.setRegDate(sysTimestamp);
							//更新ユーザ
							rinxEventTeamOfficeDto.setUpdUser(haUserId);
							//更新日付
							rinxEventTeamOfficeDto.setTimestamp(sysTimestamp);
	
							rinxEventTeamOfficeDtoList.add(rinxEventTeamOfficeDto);
						}
					}
	
					//イベントチームに所属する店舗グループ
					if (teamDto.getRinxEventTeamGroupDtoItems() != null) {
		
						for (RinxEventTeamGroupDto tenpoGroupDto : teamDto.getRinxEventTeamGroupDtoItems()) {
		
							rinxEventTeamGroupDto = new RinxEventTeamGroupDto();
							//会社コード
							rinxEventTeamGroupDto.setCompanyCd(companyCd);
							//イベントID
							rinxEventTeamGroupDto.setEventId(rinxEventDto.getEventId());
							//イベントチームID
							rinxEventTeamGroupDto.setEventTeamId(teamDto.getEventTeamId());
							//店舗グループNO
							rinxEventTeamGroupDto.setRinxEventGroupCd(tenpoGroupDto.getRinxEventGroupCd());
							//登録ユーザ
							rinxEventTeamGroupDto.setRegUser(haUserId);
							//登録日付
							rinxEventTeamGroupDto.setRegDate(sysTimestamp);
							//更新ユーザ
							rinxEventTeamGroupDto.setUpdUser(haUserId);
							//更新日付
							rinxEventTeamGroupDto.setTimestamp(sysTimestamp);
	
							rinxEventTeamGroupDtoList.add(rinxEventTeamGroupDto);
						}
					}
				}
			}

			//イベントチームに所属する店舗DAO
			rinxEventTeamOfficeDao.insertBatch(rinxEventTeamOfficeDtoList);

			//イベントチームに所属する店舗グループDAO
			rinxEventTeamGroupDao.insertBatch(rinxEventTeamGroupDtoList);
		}
	}

	/**
	 * チーム追加のバリデータ
	 * 他のチームに同じ店舗が所属している
	 *
	 * @param rinxEventTeamDtoList
	 * @param addRinxEventTeamDto
	 * @return
	 */
	public boolean validateAddTeam(List<RinxEventTeamDto> rinxEventTeamDtoList, RinxEventTeamDto addRinxEventTeamDto) {

		if (addRinxEventTeamDto != null) {

			//追加チームの店舗が他チームに含まれている

			//各店舗
			if (addRinxEventTeamDto.getRinxEventTeamOfficeDtoItems() != null) {
				//チームに所属する店舗
				for (RinxEventTeamOfficeDto rinxEventTeamOfficeDto : addRinxEventTeamDto.getRinxEventTeamOfficeDtoItems()) {
					if (this.isExistsOffice(rinxEventTeamOfficeDto.getOfficeCd(), rinxEventTeamDtoList)) {
						return false;
					}
				}
			}

			//各グループ
			if (addRinxEventTeamDto.getRinxEventTeamGroupDtoItems() != null) {
				for (RinxEventTeamGroupDto rinxEventTeamGroupDto : addRinxEventTeamDto.getRinxEventTeamGroupDtoItems()) {
					if (rinxEventTeamGroupDto.getOfficeDtoItems() != null) {
						//グループに所属する店舗
						for (OfficeDto officeDto : rinxEventTeamGroupDto.getOfficeDtoItems()) {
							if (this.isExistsOffice(officeDto.getOfficeCd(), rinxEventTeamDtoList)) {
								return false;
							}
						}
					}
				}
			}
		}

		return true;
	}

	/**
	 * true 店舗コードがrinxEventTeamDtoListに存在する
	 * @param officeCd
	 * @param rinxEventTeamDtoList
	 * @return
	 */
	private boolean isExistsOffice(Integer officeCd, List<RinxEventTeamDto> rinxEventTeamDtoList) {

		if (rinxEventTeamDtoList != null) {
			for (RinxEventTeamDto rinxEventTeamDto : rinxEventTeamDtoList) {

				//各店舗
				if (rinxEventTeamDto.getRinxEventTeamOfficeDtoItems() != null) {
					for (RinxEventTeamOfficeDto rinxEventTeamOfficeDto : rinxEventTeamDto.getRinxEventTeamOfficeDtoItems()) {
						if (officeCd.equals(rinxEventTeamOfficeDto.getOfficeCd())) {
							return true;
						}
					}
				}

				//各グループ
				if (rinxEventTeamDto.getRinxEventTeamGroupDtoItems() != null) {
					for (RinxEventTeamGroupDto rinxEventTeamGroupDto : rinxEventTeamDto.getRinxEventTeamGroupDtoItems()) {
						if (rinxEventTeamGroupDto.getOfficeDtoItems() != null) {
							for (OfficeDto officeDto : rinxEventTeamGroupDto.getOfficeDtoItems()) {
								if (officeCd.equals(officeDto.getOfficeCd())) {
									return true;
								}
							}
						}

					}
				}
			}
		}
		return false;

	}

	/**
	 * 登録ボタンのバリデート
	 *
	 * @param page
	 */
	public void validateSave(final Hmma090D4Page page) {

		//当月より前のイベントは登録できない。
		if (Integer.parseInt(GrDate.getSysDateTimeStr("yyyyMM")) > Integer.parseInt(GrDate.timestampToStr(page.eventYYYYMM, "yyyyMM"))) {
			List<Object> olist = new ArrayList<Object>();
			olist.add(GrDate.timestampToStr(page.eventYYYYMM, "yyyy年MM月"));
			throw new SRuntimeException("Eapp1982", olist.toArray());
		}

//		//同年月に他のイベントが登録されている
//		List<RinxEventDto> rinxEventDtoList = rinxEventDao.selectByYYYYMM(GrDate.timestampToStr(page.eventYYYYMM, "yyyyMM"), page.getHansokuUserDto().getCompanyCd(), page.eventId);
//		if (rinxEventDtoList != null && rinxEventDtoList.size() > 0) {
//			List<Object> olist = new ArrayList<Object>();
//			olist.add(GrDate.timestampToStr(page.eventYYYYMM, "yyyy年MM月"));
//			throw new SRuntimeException("Eapp1979", olist.toArray());
//		}

//選択していない場合は、スタッフ全員が対象になる。
//		//対象職種が選択されてない
//		int userRoleCnt = 0;
//		if (page.userRoleDtoItems != null) {
//			for (UserRoleDto userRoleDto : page.userRoleDtoItems) {
//				if (userRoleDto.isSelectedFlg()) {
//					userRoleCnt++;
//				}
//			}
//		}
//		if (userRoleCnt == 0) {
//			throw new SRuntimeException("Eapp1980");
//		}

		//チームが２つ以上無い
		if (!(page.rinxEventTeamDtoItems != null && page.rinxEventTeamDtoItems.size() > 1)) {
			throw new SRuntimeException("Eapp1981");
		}

		if (!page.attachFileListBannerImgFlg) {
			throw new SRuntimeException("Eapp1984");			
		}
	}

	/**
	 * イベント取得
	 *
	 * @param companyCd
	 * @param eventId
	 * @return
	 */
	public RinxEventDto getRinxEventDto(Integer companyCd, Integer eventId) {
		return this.rinxEventDao.selectByEventId(companyCd, eventId);
	}

	/**
	 * イベントで付与するポイント
	 *
	 * @param companyCd
	 * @param eventId
	 * @return
	 */
	public List<RinxEventPointDto> getRinxEventPointDtoList(Integer companyCd, Integer eventId) {
		return this.rinxEventPointDao.selectByEventId(companyCd, eventId);
	}

	/**
	 * イベントの対象職種
	 *
	 * @param companyCd
	 * @param eventId
	 * @return
	 */
	public List<RinxEventUserRoleDto> getRinxEventUserRoleDtoList(Integer companyCd, Integer eventId) {
		return this.rinxEventUserRoleDao.selectByEventId(companyCd, eventId);
	}

	/**
	 * イベントに参加するチーム
	 *
	 * @param companyCd
	 * @param eventId
	 * @return
	 */
	public List<RinxEventTeamDto> getRinxEventTeamDtoList(Integer companyCd, Integer eventId) {

		List<RinxEventTeamDto> rinxEventTeamDtoList = this.rinxEventTeamDao.selectByEventId(companyCd, eventId);
		List<RinxEventTeamGroupDto> rinxEventTeamGroupDtoList = null;
		if (rinxEventTeamDtoList != null) {
			for (RinxEventTeamDto rinxEventTeamDto : rinxEventTeamDtoList) {

				//チームに所属するグループ
				rinxEventTeamGroupDtoList = this.rinxEventTeamGroupDao.selectByEventTeamId(rinxEventTeamDto.getCompanyCd(), rinxEventTeamDto.getEventId(), rinxEventTeamDto.getEventTeamId());
				if (rinxEventTeamGroupDtoList != null) {
					//グループの店舗
					for (RinxEventTeamGroupDto rinxEventTeamGroupDto : rinxEventTeamGroupDtoList) {
						rinxEventTeamGroupDto.setOfficeDtoItems(this.rinxEventGroupMapDao.selectOfficeList(rinxEventTeamGroupDto.getCompanyCd(), rinxEventTeamGroupDto.getRinxEventGroupCd()));
					}
				}
				rinxEventTeamDto.setRinxEventTeamGroupDtoItems(rinxEventTeamGroupDtoList);

				//チームに所属する店舗
				rinxEventTeamDto.setRinxEventTeamOfficeDtoItems(this.rinxEventTeamOfficeDao.selectByEventTeamId(rinxEventTeamDto.getCompanyCd(), rinxEventTeamDto.getEventId(), rinxEventTeamDto.getEventTeamId()));
			}
		}

		return rinxEventTeamDtoList;
	}

	/**
	 * テンポラリの画像URLを取得
	 * @author kakuta
	 * 
	 * @param 会社コード
	 * @param ファイル名
	 * @param テンポラリフォルダ名
	 * @return 画像URL
	 * @throws IOException 
	 */
	public String toTempUrl(Integer companyCd, String fileName, String tempDir) throws IOException {
		String fileUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
				HmConst.COMPANY_FOLDER_NAME + "/" +
				companyCd + "/" + HmConst.RINX_EVENT_BANNER_FOLDER_NAME + "/" +
				HmConst.TEMP_FOLDER_NAME + "/" + tempDir + "/" + fileName;
		return fileUrl;
	}

	/**
	 * テンポラリの画像URLを取得
	 * @author kakuta
	 * 
	 * @param 会社コード
	 * @param ファイル名
	 * @param テンポラリフォルダ名
	 * @return 画像URL
	 * @throws IOException 
	 */
	public String toListTempUrl(Integer companyCd, String fileName, String tempDir) throws IOException {
		String fileUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
				HmConst.COMPANY_FOLDER_NAME + "/" +
				companyCd + "/" + HmConst.RINX_LIST_BANNER_FOLDER_NAME + "/" +
				HmConst.TEMP_FOLDER_NAME + "/" + tempDir + "/" + fileName;
		return fileUrl;
	}

	/**
	 * バナー画像をアップロードする
	 * @author kakuta
	 * 
	 * @param listBannerImgFile
	 * @param tempDir
	 * @param hansokuUserDto
	 * @return
	 * @throws IOException 
	 * @throws InterruptedException 
	 */
	public String uploadListBannerImage(UploadedFile uploadedFile, String tempDir, HansokuUserDto huDto) throws IOException, InterruptedException {
		//テンポラリフォルダ作成
		String smgtmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator + HmConst.RINX_LIST_BANNER_FOLDER_NAME + File.separator +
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
			huDto.getCompanyCd() + "/" + HmConst.RINX_LIST_BANNER_FOLDER_NAME + "/" +
			HmConst.TEMP_FOLDER_NAME + "/" + tempDir + "/" + randomFileName;

		return fileUrl;
	}

	/**
	 * アップロードバナー画像の削除
	 * @author kakuta
	 * 
	 * @param tempDir
	 * @param hansokuUserDto
	 * @throws IOException 
	 */
	public void deleteListBannerImage(String tempDir, HansokuUserDto huDto) throws IOException {
		//テンポラリフォルダ削除
		String smgtmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator + HmConst.RINX_LIST_BANNER_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + tempDir + File.separator;

		GrFile.del(smgtmpDir);
	}

}
