/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma001;

import java.io.File;
import java.io.IOException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.util.UploadedFile;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.HaUserDeemedOvertimeDao;
import jp.co.groony.hm.dao.HaUserGroupDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.ServiceDao;
import jp.co.groony.hm.dao.ServiceFuncMapDao;
import jp.co.groony.hm.dao.TenpoGroupDao;
import jp.co.groony.hm.dao.TenpoGroupMappingDao;
import jp.co.groony.hm.dao.UParamMastDao;
import jp.co.groony.hm.dao.UserGrpServicePartDao;
import jp.co.groony.hm.dao.UserServiceDao;
import jp.co.groony.hm.dao.UserServicePartDao;
import jp.co.groony.hm.dao.UserSrvGroupDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HaUserDeemedOvertimeDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.ServiceFuncMapDto;
import jp.co.groony.hm.logic.HmHansokuUserLogic;
import jp.co.groony.hm.web.hmma.HmmaLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * ユーザ管理機能　スーパークラス
 * @author ootsubo
 *
 */
public class Hmma001Logic extends HmmaLogic {

	/**
	 * 販促ユーザに関する共通ロジック
	 */
	public transient HmHansokuUserLogic hmHansokuUserLogic;

	/**
	 * 会社テーブルDAO
	 */
	public CompanyDao companyDao;

	/**
	 * 販促ユーザテーブルDAO
	 */
	public HansokuUserDao hansokuUserDao;

	/**
	 * haUserDeemedOvertimeDao
	 */
	public HaUserDeemedOvertimeDao haUserDeemedOvertimeDao;

	/**
	 * サービス権限情報DAO
	 */
	public ServiceFuncInfoDao serviceFuncInfoDao;

	/**
	 * サービス管理テーブルDAO
	 */
	public ServiceFuncMapDao serviceFuncMapDao;

	/**
	 * ユーザ個別使用サービステーブルDAO
	 */
	public UserServiceDao userServiceDao;

	/**
	 * ユーザ個別使用サービスグループテーブルDAO
	 */
	public UserSrvGroupDao userSrvGroupDao;

	/**
	 * ユーザ個別使用サービス権限テーブルDAO
	 */
	public UserServicePartDao userServicePartDao;

	/**
	 * サービステーブルDAO
	 */
	public ServiceDao serviceDao;

	/**
	 * パラメータマスタ(ユーザ別)テーブルDAO
	 */
	public UParamMastDao uParamMastDao;

	/**
	 * 販促ユーザグループテーブルDAO
	 */
	public HaUserGroupDao haUserGroupDao;

	/**
	 * 販促ユーザグループ使用サービス権限テーブルDAO
	 */
	public UserGrpServicePartDao userGrpServicePartDao;

	/**
	 * 顧客テーブルDAO
	 */
	public KokyakuDao kyaDao;

	/**
	 * 店舗グループテーブルDAO
	 */
	public TenpoGroupDao tenpoGroupDao;

	/**
	 * 店舗グループマッピングテーブルDAO
	 */
	public TenpoGroupMappingDao tenpoGroupMappingDao;

	/**
	 * ユーザ情報取得
	 */
	public HansokuUserDto selectHaUser( final Integer companyCd, final String haUserId ) {

		return this.hansokuUserDao.selectById2( companyCd, haUserId );
	}

	/**
     * Select HaUserDeemed
     * @param companyCd
     * @param haUserId
     * @return
     */
	public List<HaUserDeemedOvertimeDto> selectHaUserDeemed(final Integer companyCd, final String haUserId) {
		return this.haUserDeemedOvertimeDao.selectUserById(companyCd, haUserId);
	}

	/**
	 * 権限リスト取得
	 * @param companyCd
	 * @return
	 */
	public List<ServiceFuncInfoDto> getSrvFuncList( final Integer companyCd ) {

		// 購入サービス取得
		List<ServiceFuncInfoDto> srvFuncInfoList =
			this.serviceFuncInfoDao.selectByComapnyCd( companyCd );

		// 権限リスト取得
		List<ServiceFuncMapDto> srvFuncMapList =
			this.serviceFuncMapDao.selectByCompanyCd( companyCd );

		for (ServiceFuncInfoDto funcInfoDto : srvFuncInfoList) {

			if( null == funcInfoDto.getSrvFuncMapItems() ) {
				funcInfoDto.setSrvFuncMapItems( new ArrayList<ServiceFuncMapDto>() );
			}

			for (ServiceFuncMapDto funcMapdto : srvFuncMapList) {

				if( true == funcMapdto.getServiceCd().equals( funcInfoDto.getServiceCd() ) ) {
					funcInfoDto.getSrvFuncMapItems().add( funcMapdto );
				}
			}
		}

		return srvFuncInfoList;
	}

	/**
	 * ユーザ画像テンポラリフォルダの画像ファイル名取得
	 * @return 無い場合はNULL返却
	 * @throws IOException
	 */
	public String getHaUserTempImage( final Integer companyCd, final String haUserDataDir ) throws IOException {

		// ユーザ画像テンポラリフォルダ
		String haUserTmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator +
			HmConst.USER_FOLDER_NAME + File.separator +
			haUserDataDir + File.separator +
			HmConst.USER_IMGTEMP_FOLDER_NAME;

		// フォルダ内から画像ファイルを取得
		List<File> imgList = GrFile.getImgListInDir(haUserTmpDir);
		if( null == imgList || 0 == imgList.size() ) {
			return null;
		} else {
			return imgList.get(0).getName();	//※フォルダ内には画像が1つのみの前提
		}
	}

	/**
	 * ユーザ画像テンポラリフォルダを削除する
	 * @throws IOException
	 */
	public void delHaUserTmpDir( final HansokuUserDto haUserDto ) throws IOException {

		// ユーザ画像テンポラリフォルダ
		String haUserTmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			haUserDto.getCompanyCd() + File.separator +
			HmConst.USER_FOLDER_NAME + File.separator +
			haUserDto.getHaUserDataDir() + File.separator +
			HmConst.USER_IMGTEMP_FOLDER_NAME;
		GrFile.del(haUserTmpDir);
	}

	/**
	 * ユーザ画像テンポラリフォルダに画像をアップロードする ※バリデーション含む
	 * @throws IOException、SRuntimeException
	 */
	public void uploadHaUserImageTmp( final UploadedFile uploadedFile, final Integer companyCd, final String userTempDir ) throws IOException {

		// バリデーション ※エラーであればSRuntimeExceptionを発生させます
		this.hmCommonLogic.validateUploadImg(uploadedFile);

		// ユーザ画像テンポラリフォルダ
		String haUserTmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator +
			HmConst.USER_FOLDER_NAME + File.separator +
			userTempDir + File.separator +
			HmConst.USER_IMGTEMP_FOLDER_NAME;
		GrFile.del(haUserTmpDir);
		GrFile.makeDirectory(haUserTmpDir);

		// アップロード先パス（書き込み先）
		String wFilePath = haUserTmpDir + File.separator + GrFile.getFileName(uploadedFile.getName());
		// アップロード
		this.hmCommonLogic.uploadFile(uploadedFile, wFilePath);
	}

	/**
	 * ユーザ画像テンポラリフォルダからユーザ画像フォルダに画像ファイルをコピーする
	 *
	 * @throws IOException,SRuntimeExceptionhaUserDto
	 */
	public void copyHaUserImage( final HansokuUserDto loginUserDto, final String haUserId, final String haUserDataDir ) throws IOException {

		// 画像ファイル名取得
		String haUserImageName = this.getHaUserTempImage( loginUserDto.getCompanyCd(), loginUserDto.getHaUserDataDir() );
		if( GrStr.isBlank(haUserImageName) ) {
			throw new SRuntimeException("Eapp1051");
		}

		// ユーザ画像フォルダが存在しなければ作成する
		String haUserImageDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			loginUserDto.getCompanyCd() + File.separator +
			HmConst.USER_FOLDER_NAME + File.separator +
			haUserDataDir + File.separator +
			HmConst.USER_IMG_FOLDER_NAME;
		GrFile.del(haUserImageDir);
		GrFile.makeDirectory(haUserImageDir);

		// コピー元（ユーザ画像テンポラリフォルダの画像）
		String haUserTmpImage =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			loginUserDto.getCompanyCd() + File.separator +
			HmConst.USER_FOLDER_NAME + File.separator +
			loginUserDto.getHaUserDataDir() + File.separator +
			HmConst.USER_IMGTEMP_FOLDER_NAME + File.separator +
			haUserImageName;

		// コピー先（ユーザ画像フォルダ）
		String haUserImage =
			haUserImageDir + File.separator + haUserImageName;

		// コピー
		GrFile.copyFile(haUserTmpImage, haUserImage);
	}

	/**
	 * ユーザフォルダを削除する
	 * ※DBがロールバックした際のリストア処理していない
	 * @throws IOException
	 */
	public void delHaUserFolder( final HansokuUserDto haUserDto ) throws IOException {

		// ユーザフォルダ
		String haUserDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			haUserDto.getCompanyCd() + File.separator +
			HmConst.USER_FOLDER_NAME + File.separator +
			haUserDto.getHaUserDataDir();

		GrFile.del(haUserDir);
	}

	/**
	 * ユーザフォルダ名を変更する
	 * @throws IOException
	 */
	public void changeHaUserFolderName
	( final Integer companyCd, final String haUserId , final String haUserIdOld ) throws IOException {

		// ユーザフォルダ
		String haUserDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator +
			HmConst.USER_FOLDER_NAME + File.separator ;

		// 変更前
		String srcfile = haUserDir + haUserIdOld;
		// 変更後
		String destfile = haUserDir + haUserId;

		GrFile.rename(srcfile, destfile);
	}

	/**
	 * ユーザ画像フォルダを削除する
	 * @throws IOException
	 */
	public void delHaUserImage( final HansokuUserDto loginUserDto, final String haUserDataDir ) throws IOException {

		// ユーザフォルダ
		String haUserImageDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			loginUserDto.getCompanyCd() + File.separator +
			HmConst.USER_FOLDER_NAME + File.separator +
			haUserDataDir + File.separator +
			HmConst.USER_IMG_FOLDER_NAME;

		GrFile.del(haUserImageDir);
	}

	/**
	 * ユーザIDの入力値チェック
	 */
	public void validateHaUserId( final Integer companyCd, final String haUserId ) {

		// ログインIDの重複チェック
		HansokuUserDto haUserDto =
			this.hansokuUserDao.selectById( companyCd, haUserId );
		if( null != haUserDto ) {
			throw new SRuntimeException("Iapp1011");
		}
	}

	/**
	 * ユーザIDの入力値チェック
	 */
	public void validateHaUserId( final Integer companyCd, final String haUserId, final String haUserIdOld ) {

		// ログインIDの重複チェック
		int cnt =
			this.hansokuUserDao.selectCntByOldId( companyCd, haUserId, haUserIdOld );
		if( 0 < cnt ) {
			throw new SRuntimeException("Iapp1011");
		}
	}
	/**
	 * 会社情報の取得
	 */
	public CompanyDto selCompanyById(final Integer companyCd){

		return this.companyDao.selectById(companyCd);
	}

//	/**
//	 * Getで渡せない、またはディレクトリ名として適切でない文字を
//	 * 除外して返す。
//	 * @param str
//	 * @return
//	 */
//	public String deleteNoGetParamChar( final String str ) {
//
//		String ret = str;
//		// !#$%&'()+,-.;=@[]^_`~
//		ret = ret.replace( "!", "" );
//		ret = ret.replace( "#", "" );
//		ret = ret.replace( "$", "" );
//		ret = ret.replace( "%", "" );
//		ret = ret.replace( "&", "" );
//		ret = ret.replace( "+", "" );
//		ret = ret.replace( ";", "" );
//		ret = ret.replace( "\\", "" );
//		ret = ret.replace( "?", "" );
//		ret = ret.replace( "*", "" );
//		ret = ret.replace( "<", "" );
//		ret = ret.replace( ">", "" );
//		ret = ret.replace( "\"", "" );
//		ret = ret.replace( "|", "" );
//
//		return ret;
//	}




	public List<FormListDto> getDeemedYears(){

		List<FormListDto> deemedMonthsItems = new ArrayList<FormListDto>(2);

		Calendar cal = Calendar.getInstance();
		deemedMonthsItems.add(new FormListDto(cal.get(Calendar.YEAR)+"",cal.get(Calendar.YEAR)+""));
		cal.add(Calendar.YEAR, 1);
		deemedMonthsItems.add(new FormListDto(cal.get(Calendar.YEAR)+"",cal.get(Calendar.YEAR)+""));
		return deemedMonthsItems;

	}


	public List<FormListDto> getDeemedMonths(){

		List<FormListDto> deemedMonthsItems = new ArrayList<FormListDto>(12);
		for(int i = 1; i <= 12; i++) {
			deemedMonthsItems.add(new FormListDto(""+i, ""+i));
		}

		return deemedMonthsItems;

	}

	/**
	 * Validate deemed fields
	 * @throws ParseException
	 */
	public void validateHauserDeemed(Integer yearOfApplication,Integer monthOfApplication,Integer deemedHours,Integer deemedMinutes) throws ParseException {

		if((yearOfApplication != null || monthOfApplication != null || deemedHours != null || deemedMinutes != null)
			&&	(yearOfApplication == null || monthOfApplication == null || deemedHours == null || deemedMinutes == null)) {
			throw new SRuntimeException("適用開始年月が不正です");
		}

		if (yearOfApplication != null && monthOfApplication != null) {
			String sysYyyymm = GrDate.getSysDateTimeStr("yyyyMM");
			String appYyyymm = GrDate.dateToStr(GrDate.changeDate(yearOfApplication, monthOfApplication, 1) , "yyyyMM");
			if (sysYyyymm.compareTo(appYyyymm) > 0) {
				throw new SRuntimeException("適用開始年月が不正です");
			}

		}
	}
}
