/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma005;


import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.Calendar;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.KounyuServiceDao;
import jp.co.groony.hm.dao.MailMagazineDao;
import jp.co.groony.hm.dao.MgTemplateDao;
import jp.co.groony.hm.dao.MgsmSendCountDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.MgTemplateDto;
import jp.co.groony.hm.logic.MailMagazineLogic;
import jp.co.groony.hm.web.hmma.HmmaLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.util.UploadedFile;

/**
 * 配信メルマガ機能　スーパークラス
 * @author T.Anzawa
 *
 */
public class Hmma005Logic extends HmmaLogic {

	/**
	 * 購入サービス(DI対象)
	 */
	public KounyuServiceDao kounyuServiceDao;

	/**
	 * メルマガTBL DAO
	 */
	public MailMagazineDao mailMagazineDao;
	/**
	 * メルマガテンプレートTBL DAO
	 */
	public MgTemplateDao mgTemplateDao;
	/**
	 * メルマガ共通ロジック
	 */
	public transient MailMagazineLogic mailMagazineLogic;
	/**
	 * メルマガ配信タスク機能ID
	 */
	public static final String DTASK_SMG_FID = "hmma00590";

	/**
	 * 顧客TBL DAO
	 */
	public KokyakuDao kokyakuDao;

	/**
	 * 会社TBL DAO
	 */
	public CompanyDao companyDao;

	/**
	 * 月別配信総数(DI対象)
	 */
	public MgsmSendCountDao mgsmSendCountDao;

	/**
	 * 配信メルマガ添付画像テンポラリフォルダの画像ファイル名取得
	 * ※フォルダ内には画像が1つのみの前提
	 * @return 無い場合はNULL返却
	 * @throws IOException
	 */
	public String getSmgTempImage(final HansokuUserDto huDto) throws IOException{

		//配信メルマガ添付画像テンポラリフォルダ
		String smgtmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.SMG_FOLDER_NAME + File.separator +
			HmConst.SMG_IMGTEMP_FOLDER_NAME + "_" + huDto.getHaUserId();

		//フォルダ内から画像ファイルを取得
		List<File> imgList = GrFile.getFileListInDir(smgtmpDir);
		if(null == imgList || 0 == imgList.size()){
			return null;
		}else{
			return imgList.get(0).getName();	//※フォルダ内には画像が1つのみの前提
		}
	}

	/**
	 * ステップメール用
	 *
	 * 配信メルマガ添付画像テンポラリフォルダの画像ファイル名取得
	 * ※フォルダ内には画像が1つのみの前提
	 * @return 無い場合はNULL返却
	 * @throws IOException
	 */
	public String getStmgTempImage(final HansokuUserDto huDto) throws IOException{

		//配信メルマガ添付画像テンポラリフォルダ
		String smgtmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.SMG_STEP_FOLDER_NAME + File.separator +
			HmConst.SMG_IMGTEMP_FOLDER_NAME + "_" + huDto.getHaUserId();

		//フォルダ内から画像ファイルを取得
		List<File> imgList = GrFile.getFileListInDir(smgtmpDir);
		if(null == imgList || 0 == imgList.size()){
			return null;
		}else{
			return imgList.get(0).getName();	//※フォルダ内には画像が1つのみの前提
		}
	}

	/**
	 * 配信メルマガ添付画像テンポラリフォルダを削除する
	 * @throws IOException
	 */
	public void delSmgtmpDir(final HansokuUserDto huDto) throws IOException{

		//配信メルマガ添付画像テンポラリフォルダ削除
		String smgtmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.SMG_FOLDER_NAME + File.separator +
			HmConst.SMG_IMGTEMP_FOLDER_NAME + "_" + huDto.getHaUserId();
		GrFile.del(smgtmpDir);

	}

	/**
	 * ステップメール用
	 *
	 * 配信メルマガ添付画像テンポラリフォルダを削除する
	 * @throws IOException
	 */
	public void delStmgtmpDir(final HansokuUserDto huDto) throws IOException{

		//配信メルマガ添付画像テンポラリフォルダ削除
		String smgtmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.SMG_STEP_FOLDER_NAME + File.separator +
			HmConst.SMG_IMGTEMP_FOLDER_NAME + "_" + huDto.getHaUserId();
		GrFile.del(smgtmpDir);

	}

	/**
	 * 配信メルマガ添付画像テンポラリフォルダに画像をアップロードする ※バリデーション含む
	 * ※配信メルマガ添付画像テンポラリフォルダは再作成されます。
	 * @throws IOException、SRuntimeException
	 */
	public void uploadImage2Smgtmp(final UploadedFile uploadedFile, final HansokuUserDto huDto, final Integer idx ) throws IOException{

		//バリデーション ※エラーであればSRuntimeExceptionを発生させます
//		this.hmCommonLogic.validateUploadImg(uploadedFile);

		//配信メルマガ添付画像テンポラリフォルダ再作成
		String smgtmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.SMG_FOLDER_NAME + File.separator +
			HmConst.SMG_IMGTEMP_FOLDER_NAME + "_" + huDto.getHaUserId() + File.separator + idx;

		GrFile.del(smgtmpDir);
		GrFile.makeDirectory(smgtmpDir);

		//アップロード先パス（書き込み先）
		String wFilePath = smgtmpDir + File.separator + GrFile.getFileName(uploadedFile.getName());
		//アップロード
		this.hmCommonLogic.uploadFile(uploadedFile, wFilePath);

	}

	/**
	 * ステップメール用
	 *
	 * 配信メルマガ添付画像テンポラリフォルダに画像をアップロードする ※バリデーション含む
	 * ※配信メルマガ添付画像テンポラリフォルダは再作成されます。
	 * @throws IOException、SRuntimeException
	 */
	public void uploadImage2Stmgtmp(final UploadedFile uploadedFile, final HansokuUserDto huDto, final Integer idx ) throws IOException{

		//バリデーション ※エラーであればSRuntimeExceptionを発生させます
//		this.hmCommonLogic.validateUploadImg(uploadedFile);

		//配信メルマガ添付画像テンポラリフォルダ再作成
		String smgtmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.SMG_STEP_FOLDER_NAME + File.separator +
			HmConst.SMG_IMGTEMP_FOLDER_NAME + "_" + huDto.getHaUserId() + File.separator + idx;

		GrFile.del(smgtmpDir);
		GrFile.makeDirectory(smgtmpDir);

		//アップロード先パス（書き込み先）
		String wFilePath = smgtmpDir + File.separator + GrFile.getFileName(uploadedFile.getName());
		//アップロード
		this.hmCommonLogic.uploadFile(uploadedFile, wFilePath);

	}

	/**
	 * 配信メルマガ添付画像テンポラリフォルダにテンプレートの登録画像をコピーする
	 * ※配信メルマガ添付画像テンポラリフォルダは再作成されます。
	 *
	 * @throws IOException
	 */
	public void copyMgtImage2Smgtmp(final Integer mgtNo, final HansokuUserDto huDto) throws IOException{

		//テンプレート情報取得
		MgTemplateDto mgtDto = this.mgTemplateDao.selectById(mgtNo, null);

		//配信メルマガ添付画像テンポラリフォルダ再作成
		String smgtmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.SMG_FOLDER_NAME + File.separator +
			HmConst.SMG_IMGTEMP_FOLDER_NAME + "_" + huDto.getHaUserId();
		GrFile.del(smgtmpDir);
		GrFile.makeDirectory(smgtmpDir);

		//コピー元（テンプレートの登録画像パス）
		String mgtImagePath =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			mgtDto.getCompanyCd() + File.separator +
			HmConst.MGT_FOLDER_NAME + File.separator +
			mgtDto.getMgtNo().toString() + File.separator +
			HmConst.SMG_IMG_FOLDER_NAME;

		//コピー
		GrFile.copyDirectory(mgtImagePath, smgtmpDir);
	}

	/**
	 * ステップメール用
	 *
	 * 配信メルマガ添付画像テンポラリフォルダにテンプレートの登録画像をコピーする
	 * ※配信メルマガ添付画像テンポラリフォルダは再作成されます。
	 *
	 * @throws IOException
	 */
	public void copyMgtImage2Stmgtmp(final Integer mgtNo, final HansokuUserDto huDto) throws IOException{

		//テンプレート情報取得
		MgTemplateDto mgtDto = this.mgTemplateDao.selectById(mgtNo, null);

		//配信メルマガ添付画像テンポラリフォルダ再作成
		String smgtmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.SMG_STEP_FOLDER_NAME + File.separator +
			HmConst.SMG_IMGTEMP_FOLDER_NAME + "_" + huDto.getHaUserId();
		GrFile.del(smgtmpDir);
		GrFile.makeDirectory(smgtmpDir);

		//コピー元（テンプレートの登録画像パス）
		String mgtImagePath =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			mgtDto.getCompanyCd() + File.separator +
			HmConst.MGT_FOLDER_NAME + File.separator +
			mgtDto.getMgtNo().toString() + File.separator +
			HmConst.SMG_IMG_FOLDER_NAME;

		//コピー
		GrFile.copyDirectory(mgtImagePath, smgtmpDir);
	}

	/**
	 * 配信メルマガ添付画像テンポラリフォルダから配信メルマガ添付画像フォルダに画像ファイルをコピーする
	 * ※配信メルマガ添付画像フォルダは再作成されます。
	 *
	 * @throws IOException,SRuntimeException
	 */
	public void copySmgTmpImage2Smg(final Integer smgNo, final HansokuUserDto huDto) throws IOException{

		//配信メルマガ添付画像テンポラリフォルダの画像ファイル名取得
		String smgImageName = this.getSmgTempImage(huDto);
		if(GrStr.isBlank(smgImageName)){
			throw new SRuntimeException("Eapp1051");
		}

		//配信メルマガ添付画像フォルダ再作成
		String smgImageDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.SMG_FOLDER_NAME + File.separator +
			smgNo.toString() + File.separator +
			HmConst.SMG_IMG_FOLDER_NAME;
		GrFile.del(smgImageDir);
		GrFile.makeDirectory(smgImageDir);

		//コピー元（配信メルマガ添付画像テンポラリフォルダの画像）
		String smgtmpImage =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.SMG_FOLDER_NAME + File.separator +
			HmConst.SMG_IMGTEMP_FOLDER_NAME + "_" + huDto.getHaUserId();

		//コピー
		GrFile.copyDirectory(smgtmpImage, smgImageDir);

	}

	/**
	 * ステップメール用
	 *
	 * 配信メルマガ添付画像テンポラリフォルダから配信メルマガ添付画像フォルダに画像ファイルをコピーする
	 * ※配信メルマガ添付画像フォルダは再作成されます。
	 *
	 * @throws IOException,SRuntimeException
	 */
	public void copySmgTmpImage2SmgStepMail(final Integer smgNo, final HansokuUserDto huDto) throws IOException{

		//配信メルマガ添付画像テンポラリフォルダの画像ファイル名取得
		String smgImageName = this.getStmgTempImage(huDto);
		if(GrStr.isBlank(smgImageName)){
			throw new SRuntimeException("Eapp1051");
		}

		//配信メルマガ添付画像フォルダ再作成
		String smgImageDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.SMG_STEP_FOLDER_NAME + File.separator +
			smgNo.toString() + File.separator +
			HmConst.SMG_IMG_FOLDER_NAME;
		GrFile.del(smgImageDir);
		GrFile.makeDirectory(smgImageDir);

		//コピー元（配信メルマガ添付画像テンポラリフォルダの画像）
		String smgtmpImage =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.SMG_STEP_FOLDER_NAME + File.separator +
			HmConst.SMG_IMGTEMP_FOLDER_NAME + "_" + huDto.getHaUserId();

		//コピー
		GrFile.copyDirectory(smgtmpImage, smgImageDir);

	}

	/**
	 * 配信日と配信時間を結合する
	 */
	public Timestamp combineSmgDateTime(final Timestamp smgSendDate, final Timestamp smgSendTime){

		//配信日と配信時刻を結合する
		Calendar smgSendDateCal = Calendar.getInstance();
		smgSendDateCal.setTime(smgSendDate);
		Calendar smgSendTimeCal = Calendar.getInstance();
		smgSendTimeCal.setTime(smgSendTime);

		Calendar smgSendDateTimeCal = Calendar.getInstance();
		smgSendDateTimeCal.set(
				smgSendDateCal.get(Calendar.YEAR), smgSendDateCal.get(Calendar.MONTH), smgSendDateCal.get(Calendar.DATE),
				smgSendTimeCal.get(Calendar.HOUR_OF_DAY), smgSendTimeCal.get(Calendar.MINUTE), 0);

		Timestamp retTime = new Timestamp(smgSendDateTimeCal.getTimeInMillis());

		return retTime;
	}

	/**
	 * 配信日時のチェック
	 * @return NULL : OK、NULL以外(X分) : NG（現在時刻+X分以内のため）
	 */
	public Integer chkSendDateTime(Timestamp chktime, final HansokuUserDto huDto){

		Integer rangeMinute = this.hmCommonLogic.getIntegerParam(huDto.getCompanyCd(), null, "smg.sendtime.range");

		if(0 < chktime.compareTo(GrDate.dateToTimestamp(GrDate.addMinute(GrDate.getSysDate(), rangeMinute.intValue())))){
			//現在時刻+X分以上であればOK
			return null;
		}else{
			//現在時刻+X分以内であればNG
			return rangeMinute;
		}

	}

	/**
	 * 顧客検索
	 * @return
	 */
	public KokyakuDto selKokyaku(final Integer companyCd, final Integer kokyakuCd){

		return this.kokyakuDao.selectById(companyCd, kokyakuCd);
	}

	/**
	 * メルマガクーポン画像テンポラリフォルダに画像をアップロードする
	 * @throws IOException、SRuntimeException
	 */
	public String uploadHtmlImage2Smgtmp(final UploadedFile uploadedFile, final String tempDir,
			final HansokuUserDto huDto, Integer expandRate) throws IOException, InterruptedException{

		//バリデーション ※エラーであればSRuntimeExceptionを発生させます
//		this.hmCommonLogic.validateUploadImg(uploadedFile);

		//配信メルマガ添付画像テンポラリフォルダ再作成
		String smgtmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator + HmConst.SMG_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + tempDir + File.separator +
			HmConst.MG_HTML_IMG_FOLDER_NAME + File.separator ;

		GrFile.makeDirectory(smgtmpDir);

		String randomFileName = GrStr.getRandomStr(5,5);

		randomFileName = randomFileName + "." + GrFile.getExtention(uploadedFile.getName());

		//アップロード先パス（書き込み先）
		String wFilePath = smgtmpDir + File.separator + randomFileName;
		//アップロード
		this.hmCommonLogic.uploadFile(uploadedFile, wFilePath);

		//伸縮率
    	if (expandRate != null) {
    		this.hmCommonLogic.RescalerByDrawImage(wFilePath, expandRate, HmConst.RESCALER_JPG);
    	}

		return this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator + HmConst.SMG_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + tempDir + File.separator +
			HmConst.MG_HTML_IMG_FOLDER_NAME + File.separator  + randomFileName;

	}

	/**
	 * ステップメール用
	 *
	 * メルマガクーポン画像テンポラリフォルダに画像をアップロードする
	 * @throws IOException、SRuntimeException
	 */
	public String uploadHtmlImage2Stmgtmp(final UploadedFile uploadedFile, final String tempDir,
			final HansokuUserDto huDto, Integer expandRate) throws IOException, InterruptedException{

		//バリデーション ※エラーであればSRuntimeExceptionを発生させます
//		this.hmCommonLogic.validateUploadImg(uploadedFile);

		//配信メルマガ添付画像テンポラリフォルダ再作成
		String smgtmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator + HmConst.SMG_STEP_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + tempDir + File.separator +
			HmConst.MG_HTML_IMG_FOLDER_NAME + File.separator ;

		GrFile.makeDirectory(smgtmpDir);

		String randomFileName = GrStr.getRandomStr(5,5);

		randomFileName = randomFileName + "." + GrFile.getExtention(uploadedFile.getName());

		//アップロード先パス（書き込み先）
		String wFilePath = smgtmpDir + File.separator + randomFileName;
		//アップロード
		this.hmCommonLogic.uploadFile(uploadedFile, wFilePath);

		//伸縮率
    	if (expandRate != null) {
    		this.hmCommonLogic.RescalerByDrawImage(wFilePath, expandRate, HmConst.RESCALER_JPG);
    	}

		return this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator + HmConst.SMG_STEP_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + tempDir + File.separator +
			HmConst.MG_HTML_IMG_FOLDER_NAME + File.separator  + randomFileName;

	}

	/**
	 * 添付画像フォルダの削除
	 *
	 * @throws IOException,SRuntimeException
	 */
	public void deleteSmgTmpImage2Smg(final Integer smgNo, final HansokuUserDto huDto) throws IOException{

		//配信メルマガ添付画像フォルダ再作成
		String smgImageDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.SMG_FOLDER_NAME + File.separator +
			smgNo.toString() + File.separator +
			HmConst.SMG_IMG_FOLDER_NAME;

		if (GrFile.isExistDirectory(smgImageDir)) {
			GrFile.del(smgImageDir);
		}
	}

	/**
	 * ステップメール用
	 *
	 * 添付画像フォルダの削除
	 *
	 * @throws IOException,SRuntimeException
	 */
	public void deleteSmgTmpImage2SmgStepMail(final Integer smgNo, final HansokuUserDto huDto) throws IOException{

		//配信メルマガ添付画像フォルダ再作成
		String smgImageDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.SMG_STEP_FOLDER_NAME + File.separator +
			smgNo.toString() + File.separator +
			HmConst.SMG_IMG_FOLDER_NAME;
		GrFile.del(smgImageDir);

		if (GrFile.isExistDirectory(smgImageDir)) {
			GrFile.del(smgImageDir);
		}

	}


}
