/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;


import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dto.EnqQuestionExpDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.util.UploadedFile;

/**
 * アンケート機能　スーパークラス
 * @author T.Anzawa
 *
 */
public class Hmma013Logic extends HmmaLogic {

	/**
	 * 顧客DAO
	 */
	public KokyakuDao kokyakuDao;
	/**
	 * アンケート通知メール配信タスク機能ID
	 */
	public static final String DTASK_SENQ_FID = "hmma01390";

	/**
	 * 配信日時のチェック
	 * @return NULL : OK、NULL以外(X分) : NG（現在時刻+X分以内のため）
	 */
	public Integer chkSendDateTime(Timestamp chktime, final HansokuUserDto huDto){

		Integer rangeMinute = this.hmCommonLogic.getIntegerParam(huDto.getCompanyCd(), null, "senq.sendtime.range");

		if(0 < chktime.compareTo(GrDate.dateToTimestamp(GrDate.addMinute(GrDate.getSysDate(), rangeMinute.intValue())))){
			//現在時刻+X分以上であればOK
			return null;
		}else{
			//現在時刻+X分以内であればNG
			return rangeMinute;
		}
	}

	/**
	 * 択一回答設問の回答項目数チェック
	 * @throws SRuntimeException
	 */
	public void chkOneAnsItems(List<EnqQuestionExpDto> enqQuestionItems){

		for(EnqQuestionExpDto enqEDto : (List<EnqQuestionExpDto>) enqQuestionItems){
			//2010/07/11 ikemoto 複数選択設問もチェックする
			//if(HmConst.ENQQ_QKBN_ONE.equals(enqEDto.getEnqqKbn())){
			if(!HmConst.ENQQ_QKBN_FREE.equals(enqEDto.getEnqqKbn())){
				if(null == enqEDto.getEnqOneAnsItems() || 0 == enqEDto.getEnqOneAnsItems().size()){
					throw new SRuntimeException("Wapp1137");
				}
			}
		}
	}

	/**
	 * 公開開始・終了日付の相関チェック
	 * @throws SRuntimeException
	 */
	public void chkEnqOpenCloseTime( final Timestamp enqOpenDatetime, final Timestamp enqCloseDatetime, final boolean enqNoTermLimit ){

		//20100512 hamada 要望により公開開始日がなくなるためコメントアウト
		/*
		if( 0 < GrDate.getSysTimestamp().compareTo( enqOpenDatetime ) ){
			throw new SRuntimeException("Wapp1138");
		}
		*/

		//20100208 ike 無期限ならば終了のチェックはしないように変更
		//if( null == enqCloseDatetime || false == enqNoTermLimit ) {
		if(enqNoTermLimit) {
			return;
		}

		//20100512 hamada 現在日時と公開終了日のチェックがなかったので追加
		if( 0 < GrDate.getSysTimestamp().compareTo( enqCloseDatetime ) ){
			throw new SRuntimeException("Wapp113a");
		}

		if( 0 < enqOpenDatetime.compareTo( enqCloseDatetime ) ){
				throw new SRuntimeException("Wapp1139");
		}

	}

	/**
	 * アンケート通知メール画像テンポラリフォルダに画像をアップロードする
	 * @throws IOException
	 * @author matuda
	 */
	public String uploadHtmlImage2Senqtmp(final UploadedFile uploadedFile, final String tempDir, final HansokuUserDto huDto) throws IOException{

		//通知メール添付画像テンポラリフォルダ再作成
		String smgtmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator + HmConst.ENQ_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + tempDir + File.separator +
			HmConst.ENQ_SENQ_FOLDER_NAME + File.separator;

		GrFile.makeDirectory(smgtmpDir);

		String randomFileName = GrStr.getRandomStr(5,5);

		randomFileName = randomFileName + "." + GrFile.getExtention(uploadedFile.getName());

		//アップロード先パス（書き込み先）
		String wFilePath = smgtmpDir + File.separator + randomFileName;
		//アップロード
		this.hmCommonLogic.uploadFile(uploadedFile, wFilePath);

		return this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator + HmConst.ENQ_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + tempDir + File.separator +
			HmConst.ENQ_SENQ_FOLDER_NAME + File.separator
			+ randomFileName;

	}

	/**
	 * アンケート回答クーポン画像テンポラリフォルダに画像をアップロードする
	 * 伸縮率追加ver
	 * @throws IOException
	 * @author matuda
	 */
	public String uploadHtmlImage2Senqtmp(final UploadedFile uploadedFile,
			final String tempDir, final HansokuUserDto huDto, Integer expandRate) throws IOException, InterruptedException{

		//回答クーポン添付画像テンポラリフォルダ再作成
		String smgtmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator + HmConst.ENQ_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + tempDir + File.separator +
			HmConst.ENQ_SENQ_FOLDER_NAME + File.separator;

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
			huDto.getCompanyCd() + File.separator + HmConst.ENQ_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + tempDir + File.separator +
			HmConst.ENQ_SENQ_FOLDER_NAME + File.separator
			+ randomFileName;

	}

	/**
	 * 添付画像テンポラリフォルダの画像ファイル名取得
	 * ※フォルダ内には画像が1つのみの前提
	 * @return 無い場合はNULL返却
	 * @throws IOException
	 */
	public String getEnqTempImage(final HansokuUserDto huDto) throws IOException{

		//配信メルマガ添付画像テンポラリフォルダ
		String smgtmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.ENQT_FOLDER_NAME + File.separator +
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
	 * 添付画像テンポラリフォルダを削除する
	 * @throws IOException
	 */
	public void delEnqtmpDir(final HansokuUserDto huDto) throws IOException{

		//配信メルマガ添付画像テンポラリフォルダ削除
		String enqtmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.ENQT_FOLDER_NAME + File.separator +
			HmConst.SMG_IMGTEMP_FOLDER_NAME + "_" + huDto.getHaUserId();
		GrFile.del(enqtmpDir);

	}

	/**
	 * 添付画像テンポラリフォルダを削除する（クーポンテンプレート）
	 * @throws IOException
	 */
	public void delEnqctmpDir(final HansokuUserDto huDto) throws IOException{

		//配信メルマガ添付画像テンポラリフォルダ削除
		String enqctmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.CT_FOLDER_NAME + File.separator +
			HmConst.IMAGE_FOLDER__NAME + "_" + huDto.getHaUserId();
		GrFile.del(enqctmpDir);

	}

	/**
	 * 画像テンポラリフォルダに画像をアップロードする（クーポンテンプレート用）
	 * @throws IOException、SRuntimeException
	 */
	public String uploadHtmlImage2Enqctmp(final UploadedFile uploadedFile, final String tempDir,
			final HansokuUserDto huDto, Integer expandRate) throws IOException, InterruptedException {

		//バリデーション ※エラーであればSRuntimeExceptionを発生させます
//		this.hmCommonLogic.validateUploadImg(uploadedFile);

		//配信メルマガ添付画像テンポラリフォルダ再作成
		String enqtmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator + HmConst.ENQT_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + tempDir + File.separator +
			HmConst.ENQ_HTML_IMG_FOLDER_NAME + File.separator ;

		GrFile.makeDirectory(enqtmpDir);

		String randomFileName = GrStr.getRandomStr(5,5);

		randomFileName = randomFileName + "." + GrFile.getExtention(uploadedFile.getName());

		//アップロード先パス（書き込み先）
		String wFilePath = enqtmpDir + File.separator + randomFileName;
		//アップロード
		this.hmCommonLogic.uploadFile(uploadedFile, wFilePath);

		//伸縮率
    	if (expandRate != null) {
    		this.hmCommonLogic.RescalerByDrawImage(wFilePath, expandRate, HmConst.RESCALER_JPG);
    	}

		return this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator + HmConst.ENQT_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + tempDir + File.separator +
			HmConst.ENQ_HTML_IMG_FOLDER_NAME + File.separator  + randomFileName;

	}

	/**
	 * 画像テンポラリフォルダに画像をアップロードする（クーポンテンプレート用）
	 * @throws IOException、SRuntimeException
	 */
	public String uploadHtmlImage2Enqcptmp(final UploadedFile uploadedFile, final String tempDir,
			final HansokuUserDto huDto, Integer expandRate) throws IOException, InterruptedException {

		//バリデーション ※エラーであればSRuntimeExceptionを発生させます
//		this.hmCommonLogic.validateUploadImg(uploadedFile);

		//配信メルマガ添付画像テンポラリフォルダ再作成
		String enqtmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator + HmConst.CT_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + tempDir + File.separator +
			HmConst.IMAGE_FOLDER__NAME + File.separator ;

		GrFile.makeDirectory(enqtmpDir);

		String randomFileName = GrStr.getRandomStr(5,5);

		randomFileName = randomFileName + "." + GrFile.getExtention(uploadedFile.getName());

		//アップロード先パス（書き込み先）
		String wFilePath = enqtmpDir + File.separator + randomFileName;
		//アップロード
		this.hmCommonLogic.uploadFile(uploadedFile, wFilePath);

		//伸縮率
    	if (expandRate != null) {
    		this.hmCommonLogic.RescalerByDrawImage(wFilePath, expandRate, HmConst.RESCALER_JPG);
    	}

		return this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator + HmConst.CT_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + tempDir + File.separator +
			HmConst.IMAGE_FOLDER__NAME + File.separator  + randomFileName;

	}

//	/**
//	 * 画像の伸縮
//	 *
//	 * @param wFilePath
//	 * @param scale
//	 * @throws IOException
//	 */
//	public void RescalerByDrawImage(String wFilePath, int scale) throws IOException, InterruptedException {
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
//
//    }
//
//	/**
//	 * 画像の伸縮
//	 *
//	 * @param org
//	 * @param width
//	 * @param height
//	 * @return
//	 */
//    public BufferedImage rescale(BufferedImage org, int width, int height) {
//        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
//        Graphics2D g = (Graphics2D)image.getGraphics();
//
//        g.drawImage(org, 0, 0, width, height, null);
//        g.dispose();
//        return image;
//    }
}
