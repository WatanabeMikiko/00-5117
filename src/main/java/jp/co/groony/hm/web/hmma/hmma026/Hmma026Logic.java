/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma026;

import java.io.File;
import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.AutoMarketingDao;
import jp.co.groony.hm.dao.ConsumerKbnDao;
import jp.co.groony.hm.dao.NewsLetterPeriodDao;
import jp.co.groony.hm.dto.AutoMarketingDto;
import jp.co.groony.hm.dto.ConsumerKbnDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.NewsLetterPeriodDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;
import jp.co.groony.util.GrFile;

import org.seasar.teeda.extension.util.UploadedFile;



/**
 * 自動マーケティング　スーパークラス
 * @author shirokawa
 *
 */
public class Hmma026Logic extends HmmaLogic {

	/**
	 * 自動マーケティングDAO
	 */
	public AutoMarketingDao autoMarketingDao;

	/**
	 * ニュースレター配信期間 Dao
	 * @author shimajiri;2010/12/16
	 */
	public NewsLetterPeriodDao newsLetterPeriodDao;

	/**
	 * 消費者種別Dao
	 */
	public ConsumerKbnDao consumerKbnDao;

/*----------------------------------------------*/
/* 自動マーケティングテーブル処理				*/
/*----------------------------------------------*/

	/**
	 * 自動マーケティング取得
	 */
	public AutoMarketingDto selAutoMarketingByTenpoGroupNo(final Integer tenpoGroupNo){

		AutoMarketingDto dto = new AutoMarketingDto();

		dto = this.autoMarketingDao.selectById(tenpoGroupNo);

		return dto;
	}

	/**
	 * ニュースレター配信期間
	 * @author shimajiri;2010/12/16
	 * @param tenpoGroupNo
	 * @return
	 */
	public NewsLetterPeriodDto selNewsLetterPiriodByTenpoGroupNo(final Integer tenpoGroupNo){

		NewsLetterPeriodDto dto = new NewsLetterPeriodDto();

		dto = this.newsLetterPeriodDao.selectById(tenpoGroupNo);

		return dto;
	}

/*----------------------------------------------*/
/* ニュースレターファイル処理					*/
/*----------------------------------------------*/
	/**
	 * ニュースレター添付画像テンポラリフォルダに画像をアップロードする ※バリデーション含む
	 * @throws IOException、SRuntimeException
	 */
	public void uploadImage2Nltmp(final UploadedFile uploadedFile, final HansokuUserDto huDto, final Integer idx, final String tempDir, final String newName ) throws IOException{

		//バリデーション ※エラーであればSRuntimeExceptionを発生させます
//		this.hmCommonLogic.validateUploadImg(uploadedFile);

		//ニュースレター添付画像テンポラリフォルダ再作成
		String nltmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.NL_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator +
			tempDir + File.separator +
			HmConst.NL_IMG_FOLDER_NAME + File.separator +
			idx + File.separator;

		GrFile.del(nltmpDir);
		GrFile.makeDirectory(nltmpDir);

		//ファイル名
		String fileName;
		if(newName != null){
			//newNameが設定されている場合その名前を設定
			fileName = newName;
		}else{
			//newNameが設定されていない場合アップロードされたファイル名を設定
			fileName = GrFile.getFileName(uploadedFile.getName());
		}

		//アップロード先パス（書き込み先）
		String wFilePath = nltmpDir + fileName;
		//アップロード
		this.hmCommonLogic.uploadFile(uploadedFile, wFilePath);

	}

	/**
	 * ニュースレターHTML画像テンポラリフォルダに画像をアップロードする
	 * @throws IOException、SRuntimeException
	 */
	public String uploadHtmlImage2Nltmp(final UploadedFile uploadedFile, final String tempDir,
			final HansokuUserDto huDto, Integer expandRate, final String newName) throws IOException, InterruptedException {

		//バリデーション ※エラーであればSRuntimeExceptionを発生させます
//		this.hmCommonLogic.validateUploadImg(uploadedFile);

		//ニュースレターHTML画像テンポラリフォルダ再作成
		String nltmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.NL_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator +
			tempDir + File.separator +
			HmConst.NL_HTML_IMG_FOLDER_NAME + File.separator;

		GrFile.makeDirectory(nltmpDir);

		//ファイル名
		String fileName;
		if(newName != null){
			//newNameが設定されている場合その名前を設定
			fileName = newName;
		}else{
			//newNameが設定されていない場合アップロードされたファイル名を設定
			fileName = GrFile.getFileName(uploadedFile.getName());
		}

		//アップロード先パス（書き込み先）
		String wFilePath = nltmpDir + fileName;
		//アップロード
		this.hmCommonLogic.uploadFile(uploadedFile, wFilePath);

		//伸縮率
    	if (expandRate != null) {
    		this.hmCommonLogic.RescalerByDrawImage(wFilePath, expandRate, HmConst.RESCALER_JPG);
    	}

		return this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.NL_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator +
			tempDir + File.separator +
			HmConst.NL_HTML_IMG_FOLDER_NAME +
			File.separator  + fileName;

	}

	/**
	 * ニュースレターの一時フォルダを正規フォルダに移動する
	 * @throws IOException、SRuntimeException
	 */
	public void moveNltmp(final Integer companyCd,final String tempDir,final Integer nlNo) throws IOException{

		//テンポラリフォルダ再作成
		String srcDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator +
			HmConst.NL_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator +
			tempDir + File.separator;

		//ニュースレターテンプレートフォルダ
		String destDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator +
			HmConst.NL_FOLDER_NAME + File.separator +
			nlNo + File.separator;

		//移動前に移動先を削除
		GrFile.del(destDir);
		//フォルダ移動
		GrFile.moveDirectory(srcDir, destDir);
		//一時フォルダの削除
		GrFile.del(srcDir);

	}

	/**
	 * ニュースレターの正規フォルダを一時フォルダにコピーする
	 * @throws IOException,SRuntimeException
	 */
	public void copyNlImage2Nltmp(final Integer companyCd,final String nlTempDir,final Integer nlNo) throws IOException{

		//ニュースレターフォルダ
		String srcDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator +
			HmConst.NL_FOLDER_NAME + File.separator +
			nlNo + File.separator;

		//テンポラリフォルダ
		String tmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator +
			HmConst.NL_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator +
			nlTempDir + File.separator;

		//一時フォルダの再作成
		GrFile.del(tmpDir);
		GrFile.makeDirectory(tmpDir);

		//コピー
		GrFile.copyDirectory(srcDir, tmpDir);

	}

/*----------------------------------------------*/
/* ニュースレターテンプレートファイル処理		*/
/*----------------------------------------------*/
	/**
	 * ニュースレターテンプレート添付画像テンポラリフォルダに画像をアップロードする ※バリデーション含む
	 * @throws IOException、SRuntimeException
	 */
	public void uploadImage2Nlttmp(final UploadedFile uploadedFile, final HansokuUserDto huDto, final Integer idx, final String tempDir, final String newName ) throws IOException{

		//バリデーション ※エラーであればSRuntimeExceptionを発生させます
//		this.hmCommonLogic.validateUploadImg(uploadedFile);

		//ニュースレターテンプレート添付画像テンポラリフォルダ再作成
		String nlttmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.NLT_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator +
			tempDir + File.separator +
			HmConst.NL_IMG_FOLDER_NAME + File.separator +
			idx + File.separator;

		GrFile.del(nlttmpDir);
		GrFile.makeDirectory(nlttmpDir);

		//ファイル名
		String fileName;
		if(newName != null){
			//newNameが設定されている場合その名前を設定
			fileName = newName;
		}else{
			//newNameが設定されていない場合アップロードされたファイル名を設定
			fileName = GrFile.getFileName(uploadedFile.getName());
		}

		//アップロード先パス（書き込み先）
		String wFilePath = nlttmpDir + fileName;
		//アップロード
		this.hmCommonLogic.uploadFile(uploadedFile, wFilePath);

	}

	/**
	 * ニュースレターテンプレートHTML画像テンポラリフォルダに画像をアップロードする
	 * @throws IOException、SRuntimeException
	 */
	public String uploadHtmlImage2Nlttmp(final UploadedFile uploadedFile, final String tempDir,
			final HansokuUserDto huDto, Integer expandRate, final String newName) throws IOException, InterruptedException {

		//バリデーション ※エラーであればSRuntimeExceptionを発生させます
//		this.hmCommonLogic.validateUploadImg(uploadedFile);

		//ニュースレターHTML画像テンポラリフォルダ再作成
		String nlttmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.NLT_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator +
			tempDir + File.separator +
			HmConst.NL_HTML_IMG_FOLDER_NAME + File.separator;

		GrFile.makeDirectory(nlttmpDir);

		//ファイル名
		String fileName;
		if(newName != null){
			//newNameが設定されている場合その名前を設定
			fileName = newName;
		}else{
			//newNameが設定されていない場合アップロードされたファイル名を設定
			fileName = GrFile.getFileName(uploadedFile.getName());
		}

		//アップロード先パス（書き込み先）
		String wFilePath = nlttmpDir + fileName;
		//アップロード
		this.hmCommonLogic.uploadFile(uploadedFile, wFilePath);

		//伸縮率
    	if (expandRate != null) {
    		this.hmCommonLogic.RescalerByDrawImage(wFilePath, expandRate, HmConst.RESCALER_JPG);
    	}

		return this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.NLT_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator +
			tempDir + File.separator +
			HmConst.NL_HTML_IMG_FOLDER_NAME +
			File.separator  + fileName;

	}

	/**
	 * ニュースレターテンプレートの一時フォルダを正規フォルダに移動する
	 * @throws IOException、SRuntimeException
	 */
	public void moveNlttmp(final Integer companyCd,final String nltTempDir,final Integer nltNo) throws IOException{

		//テンポラリフォルダ再作成
		String srcDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator +
			HmConst.NLT_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator +
			nltTempDir + File.separator;

		//ニュースレターテンプレートフォルダ
		String destDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator +
			HmConst.NLT_FOLDER_NAME + File.separator +
			nltNo + File.separator;

		//移動前に移動先を削除
		GrFile.del(destDir);
		//フォルダ移動
		GrFile.moveDirectory(srcDir, destDir);
		//一時フォルダの削除
		GrFile.del(srcDir);
	}

	/**
	 * ニュースレターテンプレートの正規フォルダを一時フォルダにコピーする
	 * @throws IOException,SRuntimeException
	 */
	public void copyNltImage2Nlttmp(final Integer companyCd,final String nltTempDir,final Integer nltNo) throws IOException{

		//ニュースレターテンプレートフォルダ
		String srcDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator +
			HmConst.NLT_FOLDER_NAME + File.separator +
			nltNo + File.separator;

		//テンポラリフォルダ
		String tmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator +
			HmConst.NLT_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator +
			nltTempDir + File.separator;

		//一時フォルダの再作成
		GrFile.del(tmpDir);
		GrFile.makeDirectory(tmpDir);

		//コピー
		GrFile.copyDirectory(srcDir, tmpDir);

	}

//	/**
//	 * ニュースレターテンプレートテンポラリフォルダを削除する
//	 * @throws IOException
//	 */
//	public void delNlttmpDir(final Integer companyCd,final String nltTempDir) throws IOException{
//
//		//ニュースレターテンプレートテンポラリフォルダ削除
//		String delDir =
//			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
//			HmConst.COMPANY_FOLDER_NAME + File.separator +
//			companyCd + File.separator +
//			HmConst.NLT_FOLDER_NAME + File.separator +
//			HmConst.TEMP_FOLDER_NAME + File.separator +
//			nltTempDir + File.separator;
//		GrFile.del(delDir);
//
//	}

/*----------------------------------------------------------*/
/* ニュースレターテンプレート→ニュースレターファイル処理	*/
/*----------------------------------------------------------*/
	/**
	 * ニュースレターテンプレートの正規フォルダをニュースレターの一時フォルダにコピーする
	 * @throws IOException,SRuntimeException
	 */
	public void copyNltImage2Nltmp(final Integer companyCd,final String nlTempDir,final Integer nltNo) throws IOException{

		//ニュースレターテンプレートフォルダ
		String srcDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator +
			HmConst.NLT_FOLDER_NAME + File.separator +
			nltNo + File.separator;

		//テンポラリフォルダ
		String tmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator +
			HmConst.NL_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator +
			nlTempDir + File.separator;

		//一時フォルダの再作成
		GrFile.del(tmpDir);
		GrFile.makeDirectory(tmpDir);

		//コピー
		GrFile.copyDirectory(srcDir, tmpDir);

	}

	/**
	 * 年代種別を取得する
	 * @param companyCd
	 * @return
	 */
	public List<ConsumerKbnDto> selectListConsumerKbn(Integer companyCd) {
		List<ConsumerKbnDto> lstConsumerKbnDto = consumerKbnDao.selectListByCompanyCd(companyCd);
		return lstConsumerKbnDto;
	}


/*----------------------------------------------*/
/* その他共通処理								*/
/*----------------------------------------------*/
//	/**
//	 * 画像の伸縮
//	 *
//	 * @param wFilePath
//	 * @param scale
//	 * @throws IOException
//	 */
//	private void RescalerByDrawImage(String wFilePath, int scale) throws IOException, InterruptedException {
//		int width = 1;
//		int height = 1;
//
//		File orgImageFile = new File( wFilePath );
//		BufferedImage orgImage = ImageIO.read(orgImageFile);
//
//		width = (int)(orgImage.getWidth()*((double)scale/100));
//		height = (int)(orgImage.getHeight()*((double)scale/100));
//
//		BufferedImage resizeImage = new BufferedImage(width, height, orgImage.getType());
//
//		resizeImage.getGraphics().drawImage(
//                  orgImage.getScaledInstance(width, height, Image.SCALE_AREA_AVERAGING),
//                    0, 0, width, height, null);
//
//		ImageOutputStream imageStream = ImageIO.createImageOutputStream(new File(wFilePath));
//		ImageWriter writer = null;
//		Iterator it = (Iterator) ImageIO.getImageWritersByFormatName("jpg");
//		writer = (ImageWriter) it.next();
//		writer.setOutput(imageStream);
//		JPEGImageWriteParam jpgWriter = new JPEGImageWriteParam(Locale.getDefault());
//		jpgWriter.setCompressionMode(ImageWriteParam.MODE_EXPLICIT);
//		jpgWriter.setCompressionQuality(1f);
//		writer.write(null, new IIOImage(resizeImage, null, null), jpgWriter);
//		imageStream.flush();
//		writer.dispose();
//		imageStream.close();
//    }

}
