package jp.co.groony.hm.web.hmma.hmma005;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

import org.seasar.teeda.extension.util.UploadedFile;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.ReservationOshiraseCategoryMstDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.ReservationOshiraseCategoryMstDto;
import jp.co.groony.hm.web.hmma.hmma090.UpLoadFileDto;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrImage;
import jp.co.groony.util.GrStr;

/**
 * ステップメール LiveMembersお知らせ
 * @author shirokawa
 */
public class Hmma00570Logic extends Hmma005Logic {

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
			huDto.getCompanyCd() + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_STEP_OSHIRASE_FOLDER_NAME + File.separator +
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
			huDto.getCompanyCd() + "/" + HmConst.LM_FOLDER_NAME + "/" + HmConst.LM_STEP_OSHIRASE_FOLDER_NAME + "/" +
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
			huDto.getCompanyCd() + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_STEP_OSHIRASE_FOLDER_NAME + File.separator +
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
			huDto.getCompanyCd() + "/" + HmConst.LM_FOLDER_NAME + "/" + HmConst.LM_STEP_OSHIRASE_FOLDER_NAME + "/" +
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

}
