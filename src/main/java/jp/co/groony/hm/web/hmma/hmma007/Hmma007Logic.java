/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma007;


import java.io.File;
import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.MgTemplateDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.logic.MailMagazineLogic;
import jp.co.groony.hm.web.hmma.HmmaLogic;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.util.UploadedFile;

/**
 * 配信メルマガ機能　スーパークラス
 * @author T.Anzawa
 *
 */
public class Hmma007Logic extends HmmaLogic {

	/**
	 * メルマガテンプレートTBL DAO
	 */
	public MgTemplateDao mgTemplateDao;
	/**
	 * メルマガ共通ロジック
	 */
	public transient MailMagazineLogic mailMagazineLogic;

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
			HmConst.MGT_FOLDER_NAME + File.separator +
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
			HmConst.MGT_FOLDER_NAME + File.separator +
			HmConst.SMG_IMGTEMP_FOLDER_NAME + "_" + huDto.getHaUserId();
		GrFile.del(smgtmpDir);

	}

	/**
	 * メルマガクーポン画像テンポラリフォルダに画像をアップロードする
	 * @throws IOException、SRuntimeException
	 */
	public String uploadHtmlImage2Smgtmp(final UploadedFile uploadedFile, final String tempDir,
			final HansokuUserDto huDto, Integer expandRate) throws IOException, InterruptedException {

		//バリデーション ※エラーであればSRuntimeExceptionを発生させます
//		this.hmCommonLogic.validateUploadImg(uploadedFile);

		//配信メルマガ添付画像テンポラリフォルダ再作成
		String smgtmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator + HmConst.MGT_FOLDER_NAME + File.separator +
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
			huDto.getCompanyCd() + File.separator + HmConst.MGT_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + tempDir + File.separator +
			HmConst.MG_HTML_IMG_FOLDER_NAME + File.separator  + randomFileName;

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
