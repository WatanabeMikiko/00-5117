/**
 *
 */

package jp.co.groony.hm.web.hmma.hmma090;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.KounyuOfficeFileSizeLimitDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.KounyuOfficeFileSizeLimitDto;
import jp.co.groony.hm.dto.StorageLimitFilesDelTableDto;
import jp.co.groony.hm.dto.StorageLimitFilesDto;
import jp.co.groony.hm.logic.FileTypeSizeDto;
import jp.co.groony.hm.logic.StorageLimitLogic;
import jp.co.groony.util.GrFile;


/**
 * メディア容量管理　ロジック
 * @author ikemoto
 *
 */
public class Hmma090B2Logic extends Hmma090Logic {

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	/**
	 * 販売促進アプリユーザTBL Dao
	 */
	public HansokuUserDao hansokuUserDao;

	/**
	 * 店舗ファイル容量制限（購入）TBL Dao
	 */
	public KounyuOfficeFileSizeLimitDao kounyuOfficeFileSizeLimitDao;

	/**
	 * 容量制限
	 */
	public StorageLimitLogic storageLimitLogic;

	/**
	 * 契約容量(byte)
	 *
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public long getSizeLimit(Integer companyCd, Integer officeCd) {

		KounyuOfficeFileSizeLimitDto kounyuOfficeFileSizeLimitDto = this.kounyuOfficeFileSizeLimitDao.selectByKey(companyCd, officeCd);
		if (kounyuOfficeFileSizeLimitDto == null) {
			return 0;
		}
		return kounyuOfficeFileSizeLimitDto.getSizeLimit();
	}

	/**
	 * 一覧件数
	 *
	 * @param page
	 * @param officeCd
	 * @param itemCdList
	 * @return
	 */
	public int getCountFileListByOfficeCd(final Hmma090B2Page page, final Integer officeCd, List<String> itemCdList) {
		return storageLimitLogic.storageLimitFilesDao.selectCountFileListByOfficeCd(page.getHansokuUserDto().getCompanyCd(), officeCd,
				itemCdList, page.schRegDateFrom, page.schRegDateTo, page.schKyaName, page.schSalHaUserId, false);
	}

	/**
	 * 一覧
	 *
	 * @param page
	 * @param officeCd
	 * @param itemCdList
	 * @param sortType
	 * @param dispCntFrom
	 * @param dispCnt
	 * @return
	 */
	public List<StorageLimitFilesDto> getFileListByOfficeCd(final Hmma090B2Page page, final Integer officeCd, List<String> itemCdList, String sortType, int dispCntFrom, int dispCnt) {
		return storageLimitLogic.storageLimitFilesDao.selectFileListByOfficeCd(page.getHansokuUserDto().getCompanyCd(), officeCd,
				itemCdList, page.schRegDateFrom, page.schRegDateTo, page.schKyaName, page.schSalHaUserId,
				sortType, dispCntFrom, dispCnt, false);
	}

	/**
	 * ユーザリスト
	 *
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public List<FormListDto> getUserList(Integer companyCd, Integer officeCd) {

		List<HansokuUserDto> hansokuUserDtoList = hansokuUserDao.selectByOfficeCdHoliday(companyCd, officeCd);

		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();
		for(HansokuUserDto hansokuUserDto : (List<HansokuUserDto>) hansokuUserDtoList)
		{
			final FormListDto fldto = new FormListDto(hansokuUserDto.getHaUserName(), hansokuUserDto.getHaUserId());
			formList.add(fldto);
		}

        return formList;
	}

	/**
	 * ファイル種類ごとの合計ファイルサイズ
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param itemCdList
	 * @return
	 */
	public List<FileTypeSizeDto> getFileSizeByItemCd(Integer companyCd, Integer officeCd, List<String> itemCdList) {
		return storageLimitLogic.storageLimitFilesDao.selectFileSizeByItemCd(companyCd, officeCd, itemCdList, false);
	}

	/**
	 * ファイル削除
	 *
	 * @param companyCd
	 * @param docPath
	 * @param storageLimitFilesDtoList
	 * @param hansokuUserDto
	 * @throws Exception
	 */
	public void deleteFile(Integer companyCd, String docPath, List<StorageLimitFilesDto> storageLimitFilesDtoList, HansokuUserDto hansokuUserDto) throws Exception {

		List<StorageLimitFilesDelTableDto> storageLimitFilesDelTableDtoList = null;
		for(StorageLimitFilesDto storageLimitFilesDto : storageLimitFilesDtoList) {
			if (storageLimitFilesDto.isCheckFlag()) {

        		//紐付いてるデータを削除
        		storageLimitFilesDelTableDtoList = storageLimitLogic.storageLimitFilesDelTableDao.selectByFilePath(companyCd, storageLimitFilesDto.getFilePath());
        		for (StorageLimitFilesDelTableDto storageLimitFilesDelTableDto : storageLimitFilesDelTableDtoList) {
        			storageLimitLogic.storageLimitFilesDelTableDao.deleteRelationTable(storageLimitFilesDelTableDto.getDelTableName(), storageLimitFilesDelTableDto.getWherePkStr());
        		}
        		storageLimitFilesDelTableDtoList = null;
        		//容量情報削除
        		this.storageLimitLogic.delFile(companyCd, storageLimitFilesDto.getFilePath(), null);

        		//ファイル削除
        		GrFile.delFileWithEmptyDirectory(docPath + File.separator + storageLimitFilesDto.getFilePath());

			}
		}

		//容量チェック
		this.storageLimitLogic.saveLimitSizeOverOfficeToLoginDto(hansokuUserDto);

	}
}