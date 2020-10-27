/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.ArrayList;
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
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.ReservationOshiraseCategoryDto;
import jp.co.groony.hm.dto.ReservationOshiraseCategoryMstDto;
import jp.co.groony.hm.dto.ReservationOshiraseDto;
import jp.co.groony.hm.dto.ReservationOshiraseOfficeDto;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrImage;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.util.UploadedFile;


/**
 * LiveMembers設定
 * お知らせ作成
 *
 * @author ikemoto
 *
 */
public class Hmma090M7Logic extends Hmma090Logic {

	/**
	 * テンポラリ配信リストのDAO
	 */
	public MgTmpIndividualDao mgTmpIndividualDao;

	/**
	 * 店舗
	 */
	public OfficeDao officeDao;

	/**
	 * カテゴリ
	 */
	public ReservationOshiraseCategoryMstDao reservationOshiraseCategoryMstDao;

	/**
	 * 販売促進アプリユーザ
	 */
	public HansokuUserDao hansokuUserDao;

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
	 * 公開顧客数
	 *
	 * @param sessionId
	 * @return
	 */
	public int getKokyakuCnt(String sessionId) {
		return mgTmpIndividualDao.selectCountBySessionId(sessionId);
	}

	/**
	 * html画像をアップロードする
	 *
	 * @param uploadedFile
	 * @param tempDir
	 * @param huDto
	 * @return
	 * @throws IOException
	 * @throws InterruptedException
	 */
	public UpLoadFileDto uploadHtmlImage(final UploadedFile uploadedFile, final String tempDir, final HansokuUserDto huDto) throws IOException, InterruptedException{

		//テンポラリフォルダ作成
		String smgtmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_OSHIRASE_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + tempDir + File.separator +
			HmConst.LM_HTML_IMG_FOLDER_NAME + File.separator ;

		GrFile.makeDirectory(smgtmpDir);

		String randomFileName = GrStr.getRandomStr(5,5);

		randomFileName = randomFileName + "." + GrFile.getExtention(uploadedFile.getName());

		//アップロード先パス（書き込み先）
		String wFilePath = smgtmpDir + File.separator + randomFileName;
		//アップロード
		this.hmCommonLogic.uploadFile(uploadedFile, wFilePath);
		GrImage.fix_size(750, wFilePath);

		//ファイルサイズ（MBで表示。小数点第3位で切り上げ）
		DecimalFormat numberFormat = new DecimalFormat("###,###.##");
		double workByteLength = GrFile.fileSize(wFilePath);
		workByteLength = workByteLength / 1024;
		workByteLength = workByteLength / 1024;
		BigDecimal bd = new BigDecimal(workByteLength);
		String fileSize = numberFormat.format(bd.setScale(2, BigDecimal.ROUND_UP)) + " MB";;

		String fileUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
			HmConst.COMPANY_FOLDER_NAME + "/" +
			huDto.getCompanyCd() + "/" + HmConst.LM_FOLDER_NAME + "/" + HmConst.LM_OSHIRASE_FOLDER_NAME + "/" +
			HmConst.TEMP_FOLDER_NAME + "/" + tempDir + "/" +
			HmConst.LM_HTML_IMG_FOLDER_NAME + "/"  + randomFileName;

		UpLoadFileDto upLoadFileDto = new UpLoadFileDto();
		upLoadFileDto.setFileUrl(fileUrl);
		upLoadFileDto.setFileSize(fileSize);

		return upLoadFileDto;
	}

	/**
	 * アイキャッチ画像をアップロードする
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
			huDto.getCompanyCd() + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_OSHIRASE_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + tempDir + File.separator +
			HmConst.LM_EYE_IMG_FOLDER_NAME + File.separator ;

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
			huDto.getCompanyCd() + "/" + HmConst.LM_FOLDER_NAME + "/" + HmConst.LM_OSHIRASE_FOLDER_NAME + "/" +
			HmConst.TEMP_FOLDER_NAME + "/" + tempDir + "/" +
			HmConst.LM_EYE_IMG_FOLDER_NAME + "/"  + randomFileName;

		return fileUrl;
	}


	/**
	 * アップロードアイキャッチ画像の削除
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
			huDto.getCompanyCd() + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_OSHIRASE_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + tempDir + File.separator +
			HmConst.LM_EYE_IMG_FOLDER_NAME + File.separator ;

		GrFile.del(smgtmpDir);
	}

	/**
	 * 所属店舗リスト
	 *
	 * @param companyCd
	 * @param haUserId
	 * @return
	 */
	public List<OfficeDto> getOfficeDtoList(Integer companyCd, String haUserId) {

		return this.officeDao.selectByUserId2(companyCd, haUserId);
	}

	/**
	 * カテゴリリストの取得
	 *
	 * @param companyCd
	 * @return
	 */
	public List<FormListDto> getCategoryMstDtoList(Integer companyCd) {

		List<FormListDto> list = new ArrayList<FormListDto>();

		List<ReservationOshiraseCategoryMstDto> reservationOshiraseCategoryMstDtoList = this.reservationOshiraseCategoryMstDao.selectByCompanyCd(companyCd);
		if (reservationOshiraseCategoryMstDtoList != null) {

			for (ReservationOshiraseCategoryMstDto reservationOshiraseCategoryMstDto : reservationOshiraseCategoryMstDtoList) {
				list.add(new FormListDto(reservationOshiraseCategoryMstDto.getRocCategoryName(),reservationOshiraseCategoryMstDto.getReservationOshiraseCategoryCd().toString()));
			}
		}

		return list;

	}

	/**
	 * 投稿スタッフリストの取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public List<FormListDto> getHansokuUserDtoList(Integer companyCd, Integer officeCd) {

		List<FormListDto> list = new ArrayList<FormListDto>();

		List<HansokuUserDto> hansokuUserDtoList = this.hansokuUserDao.selectAllowUserByOfficeCd(companyCd,officeCd, "29", "10");
		if (hansokuUserDtoList != null) {

			for (HansokuUserDto hansokuUserDto : hansokuUserDtoList) {
				list.add(new FormListDto(hansokuUserDto.getHaUserName(),hansokuUserDto.getHaUserId()));
			}
		}

		return list;
	}


	/**
	 * お知らせ取得
	 *
	 * @param companyCd
	 * @param reservationOshiraseId
	 * @return
	 */
	public ReservationOshiraseDto getReservationOshiraseDto(Integer companyCd, Integer reservationOshiraseId) {
		return this.reservationOshiraseDao.selectById(companyCd, reservationOshiraseId);
	}

	/**
	 * 公開店舗名リストの取得
	 *
	 * @param companyCd
	 * @param reservationOshiraseId
	 * @return
	 */
	public List<ReservationOshiraseOfficeDto> getOfficeDtoList(Integer companyCd, Integer reservationOshiraseId) {
		return this.reservationOshiraseOfficeDao.selectByOshiraseId(companyCd, reservationOshiraseId, null);
	}

	/**
	 * カテゴリ名リストの取得
	 *
	 * @param companyCd
	 * @param reservationOshiraseId
	 * @return
	 */
	public List<ReservationOshiraseCategoryDto> getCategoryDtoList(Integer companyCd, Integer reservationOshiraseId) {
		return this.reservationOshiraseCategoryDao.selectByOshiraseId(companyCd, reservationOshiraseId);
	}

	/**
	 * 公開顧客をテンポラリへ移動
	 *
	 * @param companyCd
	 * @param reservationOshiraseId
	 * @param sessionId
	 * @param haUserId
	 */
	public void moveToTemp(Integer companyCd, Integer reservationOshiraseId, String sessionId, String haUserId) {
		this.mgTmpIndividualDao.insertByOshiraseKokyaku(companyCd, reservationOshiraseId, sessionId, haUserId);
	}

	/**
	 * 画像の有無
	 * @param companyCd
	 * @param reservationOshiraseId
	 * @return
	 * @throws IOException
	 */
	public boolean isExistsImage(Integer companyCd, Integer reservationOshiraseId) throws IOException {

		//本番フォルダ
		String destDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_OSHIRASE_FOLDER_NAME + File.separator +
			reservationOshiraseId + File.separator;

		return GrFile.isExistDirectory(destDir);
	}

	/**
	 * 画像をテンポラリへ移動
	 *
	 * @param companyCd
	 * @param reservationOshiraseId
	 * @param tempDir
	 * @throws IOException
	 */
	public void imageToTemp(Integer companyCd, Integer reservationOshiraseId, String tempDir) throws IOException {

		//html画像

		//テンポラリフォルダ
		String destDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_OSHIRASE_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + tempDir + File.separator +
			HmConst.LM_HTML_IMG_FOLDER_NAME + File.separator ;

		//本番フォルダ
		String srcDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_OSHIRASE_FOLDER_NAME + File.separator +
			reservationOshiraseId + File.separator +
			HmConst.LM_HTML_IMG_FOLDER_NAME + File.separator ;

		//コピー
		if (GrFile.isExistDirectory(srcDir)) {
			GrFile.makeDirectory(destDir);
			GrFile.copyDirectory(srcDir, destDir);
		}

		//アイキャッチ画像

		//テンポラリフォルダ
		destDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_OSHIRASE_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + tempDir + File.separator +
			HmConst.LM_EYE_IMG_FOLDER_NAME + File.separator ;

		//本番フォルダ
		srcDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_OSHIRASE_FOLDER_NAME + File.separator +
			reservationOshiraseId + File.separator +
			HmConst.LM_EYE_IMG_FOLDER_NAME + File.separator ;

		//コピー
		if (GrFile.isExistDirectory(srcDir)) {
			GrFile.makeDirectory(destDir);
			GrFile.copyDirectory(srcDir, destDir);
		}
	}

	/**
	 * valに含まれるファイルパスをテンポラリフォルダに置換
	 *
	 * @param reservationOshiraseId
	 * @param tempDir
	 * @param val ファイルパスを含む文字列
	 * @return
	 */
	public String toTempPath(Integer reservationOshiraseId, String tempDir, String val) {

		String destStr = HmConst.TEMP_FOLDER_NAME + "/" + tempDir + "/";
		String srcStr = reservationOshiraseId + "/";

		String ret = val;
		if (!GrStr.isBlank(ret)) {
			ret = ret.replace(srcStr, destStr);
		}
		return ret;
	}

	/**
	 * テンポラリのhtml画像リスト
	 *
	 * @param companyCd
	 * @param tempDir
	 * @return
	 * @throws IOException
	 */
	public List<UpLoadFileDto> getTempHtmlImageFileDtoList(Integer companyCd, String tempDir) throws IOException {

        List<UpLoadFileDto> dtolist = null;

		//テンポラリフォルダ
		String destDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_OSHIRASE_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + tempDir + File.separator +
			HmConst.LM_HTML_IMG_FOLDER_NAME + File.separator ;


		List<File> fList = GrFile.getFileListInDir(destDir);
		if (fList != null) {

    		//ファイルサイズ（MBで表示。小数点第3位で切り上げ）
    		DecimalFormat numberFormat = new DecimalFormat("###,###.##");

    		String fileUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
    			HmConst.COMPANY_FOLDER_NAME + "/" +
    			companyCd + "/" + HmConst.LM_FOLDER_NAME + "/" + HmConst.LM_OSHIRASE_FOLDER_NAME + "/" +
    			HmConst.TEMP_FOLDER_NAME + "/" + tempDir + "/" +
    			HmConst.LM_HTML_IMG_FOLDER_NAME + "/";

			dtolist = new ArrayList<UpLoadFileDto>();
       		double workByteLength = 0;
			for (File file : fList) {

				workByteLength = file.length();
        		workByteLength = workByteLength / 1024;
        		workByteLength = workByteLength / 1024;
        		BigDecimal bd = new BigDecimal(workByteLength);
        		String fileSize = numberFormat.format(bd.setScale(2, BigDecimal.ROUND_UP)) + " MB";;

        		UpLoadFileDto upLoadFileDto = new UpLoadFileDto();
        		upLoadFileDto.setFileUrl(fileUrl + file.getName());
        		upLoadFileDto.setFileSize(fileSize);
				dtolist.add(upLoadFileDto);
			}
		}

		return dtolist;
	}

	/**
	 * テンポラリ配信リストの削除
	 *
	 * @param sessionId
	 * @return
	 */
    public void delTmpIndividualBySessionId(String sessionId) {

		this.mgTmpIndividualDao.deleteBySessionId(sessionId);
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
			companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_OSHIRASE_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + tempDir + File.separator;
		//一時フォルダの削除
		GrFile.del(srcDir);
	}
}
