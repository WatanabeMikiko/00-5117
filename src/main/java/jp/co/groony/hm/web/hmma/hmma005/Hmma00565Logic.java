/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma005;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.MailSignatureDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.ReservationOshiraseCategoryMstDao;
import jp.co.groony.hm.dao.StepOshiraseCategoryDao;
import jp.co.groony.hm.dao.StepSendMailMagazineDao;
import jp.co.groony.hm.dao.StepSendMailMagazineHistoryDao;
import jp.co.groony.hm.dao.TenpoGroupDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.MailSignatureDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.ReservationOshiraseCategoryMstDto;
import jp.co.groony.hm.dto.StepOshiraseCategoryDto;
import jp.co.groony.hm.dto.StepSendMailMagazineDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.web.hmma.hmma090.UpLoadFileDto;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;


/**
 * 配信メルマガ編集画面
 * @author T.Anzawa
 *
 */
public class Hmma00565Logic extends Hmma005Logic {

	/**
	 * ステップメールTBL DAO
	 */
	public StepSendMailMagazineDao stepSendMailMagazineDao;

	/**
	 * メルマガ署名(DI対象)
	 */
	public MailSignatureDao mailMagazineSignatureDao;

	/**
	 * 商品TBL DAO
	 */
	public GoodsDao goodsDao;

	/**
	 * 店舗TBL DAO
	 */
	public OfficeDao officeDao;

	/**
	 * 店舗グループTBL DAO
	 */
	public TenpoGroupDao tenpoGroupDao;

	/**
	 * ステップメール履歴TBL DAO
	 */
	public StepSendMailMagazineHistoryDao stepSendMailMagazineHistoryDao;

	/**
	 * ステップメール LiveMembersお知らせのカテゴリー DAO
	 */
	public StepOshiraseCategoryDao stepOshiraseCategoryDao;

	/**
	 * 販売促進アプリユーザ
	 */
	public HansokuUserDao hansokuUserDao;

	/**
	 * カテゴリマスタ
	 */
	public ReservationOshiraseCategoryMstDao reservationOshiraseCategoryMstDao;


	/**
	 * 配信メルマガ添付画像フォルダのの画像ファイル名取得
	 * ※フォルダ内には画像が1つのみの前提
	 * @return 無い場合はNULL返却
	 * @throws IOException
	 */
	public String getSmgImage(final Integer smgNo, final HansokuUserDto huDto) throws IOException{

		//配信メルマガ添付画像フォルダ
		String smgImageDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.SMG_FOLDER_NAME + File.separator +
			smgNo.toString() + File.separator +
			HmConst.SMG_IMG_FOLDER_NAME;

		//フォルダ内から画像ファイルを取得
		List<File> imgList = GrFile.getFileListInDir(smgImageDir);
		if(null == imgList || 0 == imgList.size()){
			return null;
		}else{
			return imgList.get(0).getName();	//※フォルダ内には画像が1つのみの前提
		}
	}

	/**
	 * 配信メルマガ添付画像フォルダから配信メルマガ添付画像テンポラリフォルダに画像ファイルをコピーする
	 * ※配信メルマガ添付画像テンポラリフォルダは再作成されます。
	 *
	 * @throws IOException,SRuntimeException
	 */
	public void copySmgImage2Smgtmp(final Integer smgNo, final HansokuUserDto huDto) throws IOException{

		String td = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.SMG_FOLDER_NAME + File.separator +
			smgNo.toString() + File.separator +
			HmConst.SMG_IMG_FOLDER_NAME;

		//作業フォルダーへファイルをコピー
		//コピー元（配信メルマガ添付画像テンポラリフォルダの画像）
		String smgtmpImage =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.SMG_FOLDER_NAME + File.separator +
			HmConst.SMG_IMGTEMP_FOLDER_NAME + "_" + huDto.getHaUserId();
		GrFile.del(smgtmpImage);
		GrFile.makeDirectory(smgtmpImage);

		//コピー
		GrFile.copyDirectory(td, smgtmpImage);

	}

	/**
	 * ステップメール用
	 *
	 * 配信メルマガ添付画像フォルダから配信メルマガ添付画像テンポラリフォルダに画像ファイルをコピーする
	 * ※配信メルマガ添付画像テンポラリフォルダは再作成されます。
	 *
	 * @throws IOException,SRuntimeException
	 */
	public void copyStmgImage2Stmgtmp(final Integer smgNo, final HansokuUserDto huDto) throws IOException{

		String td = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.SMG_STEP_FOLDER_NAME + File.separator +
			smgNo.toString() + File.separator +
			HmConst.SMG_IMG_FOLDER_NAME;

		//作業フォルダーへファイルをコピー
		//コピー元（配信メルマガ添付画像テンポラリフォルダの画像）
		String smgtmpImage =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.SMG_STEP_FOLDER_NAME + File.separator +
			HmConst.SMG_IMGTEMP_FOLDER_NAME + "_" + huDto.getHaUserId();
		GrFile.del(smgtmpImage);
		GrFile.makeDirectory(smgtmpImage);

		//コピー
		GrFile.copyDirectory(td, smgtmpImage);

	}


	/**
	 * メルマガ署名の一覧を返す
	 *
	 * @param companyCd
	 * @return
	 */
	public List<FormListDto> getMgSignatureDtoList(Integer companyCd) {

		List<MailSignatureDto> list = this.mailMagazineSignatureDao.selectAllOnCompany( companyCd );
		List<FormListDto> retList = new ArrayList<FormListDto>();

       	for(MailSignatureDto dto : (List<MailSignatureDto>) list) {
       		retList.add(new FormListDto(dto.getSigName(), dto.getSigNo().toString()));
       	}

       	return retList;
	}

	/**
	 * メルマガ署名の取得
	 *
	 * @param companyCd
	 * @return
	 */
	public MailSignatureDto getMgSignatureDto(Integer companyCd, Integer mmsNo) {

		return mailMagazineSignatureDao.selectById(companyCd, mmsNo);
	}

	/**
	 * 特定商品の取得
	 *
	 * @param companyCd
	 * @param goodsId
	 * @return
	 */
	public GoodsDto getGoodsDto(final Integer companyCd, final String goodsId) {

		return this.goodsDao.selectByGoodsId(companyCd, goodsId);

	}

	/**
	 * 店舗の取得
	 *
	 * @param officeCd
	 * @return
	 */
	public OfficeDto getOfficeDto(Integer officeCd) {

		return this.officeDao.selectById(officeCd);
	}

	/**
	 * 店舗グループの取得
	 *
	 * @param tenpoGroupNo
	 * @return
	 */
	public TenpoGroupDto selectTenpoGroupById(Integer tenpoGroupNo) {

		return tenpoGroupDao.selectById(tenpoGroupNo);
	}

	/**
	 * ステップメールの取得
	 *
	 * @param companyCd
	 * @param stmgNo
	 * @return
	 */
	public StepSendMailMagazineDto getStepSendMailMagazineDto(Integer companyCd, Integer stmgNo) {

		return this.stepSendMailMagazineDao.selectById(companyCd, stmgNo);
	}

	/**
	 * ステップメール配信中ならばtrue
	 * 再送も含む
	 *
	 * @param stmgNo
	 * @return
	 */
	public boolean isExecMailSend(Integer stmgNo) {

		return this.stepSendMailMagazineHistoryDao.selectExecMailSend(stmgNo);
	}

	/**
	 * カテゴリ名リストの取得
	 *
	 * @param companyCd
	 * @param stmgNo
	 * @return
	 */
	public List<StepOshiraseCategoryDto> getCategoryDtoList(Integer companyCd, Integer stmgNo) {
		return this.stepOshiraseCategoryDao.selectByStmgNo(companyCd, stmgNo);
	}

	/**
	 * 画像の有無
	 * @param companyCd
	 * @param reservationOshiraseId
	 * @return
	 * @throws IOException
	 */
	public boolean isExistsImage(Integer companyCd, Integer stmgNo) throws IOException {
		//本番フォルダ
		String destDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_STEP_OSHIRASE_FOLDER_NAME + File.separator +
			stmgNo + File.separator;

		return GrFile.isExistDirectory(destDir);
	}

	/**
	 * 画像をテンポラリへ移動
	 *
	 * @param companyCd
	 * @param stmgNo
	 * @param tempDir
	 * @throws IOException
	 */
	public void imageToTemp(Integer companyCd, Integer stmgNo, String tempDir) throws IOException {

		//html画像

		//テンポラリフォルダ
		String destDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_STEP_OSHIRASE_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + tempDir + File.separator +
			HmConst.LM_HTML_IMG_FOLDER_NAME + File.separator ;

		//本番フォルダ
		String srcDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_STEP_OSHIRASE_FOLDER_NAME + File.separator +
			stmgNo + File.separator +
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
			companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_STEP_OSHIRASE_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + tempDir + File.separator +
			HmConst.LM_EYE_IMG_FOLDER_NAME + File.separator ;

		//本番フォルダ
		srcDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_STEP_OSHIRASE_FOLDER_NAME + File.separator +
			stmgNo + File.separator +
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
	 * @param stmgNo
	 * @param tempDir
	 * @param val ファイルパスを含む文字列
	 * @return
	 */
	public String toTempPath(Integer stmgNo, String tempDir, String val) {

		String destStr = HmConst.TEMP_FOLDER_NAME + "/" + tempDir + "/";
		String srcStr = stmgNo + "/";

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
			companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_STEP_OSHIRASE_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + tempDir + File.separator +
			HmConst.LM_HTML_IMG_FOLDER_NAME + File.separator ;

		List<File> fList = GrFile.getFileListInDir(destDir);
		if (fList != null) {

			//ファイルサイズ（MBで表示。小数点第3位で切り上げ）
			DecimalFormat numberFormat = new DecimalFormat("###,###.##");

			String fileUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
				HmConst.COMPANY_FOLDER_NAME + "/" +
				companyCd + "/" + HmConst.LM_FOLDER_NAME + "/" + HmConst.LM_STEP_OSHIRASE_FOLDER_NAME + "/" +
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

}
