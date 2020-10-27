/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma004;

import java.io.File;
import java.io.IOException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.MailMagazineDao;
import jp.co.groony.hm.dao.SendMailMagazineDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.util.UploadedFile;

/**
 * メルマガ管理機能　スーパークラス
 * @author T.Anzawa
 *
 */
public class Hmma004Logic extends HmmaLogic {

	/**
	 * メルマガTBL DAO
	 */
	public MailMagazineDao mailMagazineDao;
	/**
	 * 配信メルマガTBL DAO
	 */
	public SendMailMagazineDao sendMailMagazineDao;
	/**
	 * 顧客TBL DAO
	 */
	public KokyakuDao kokyakuDao;

	/**
	 * メルマガ配信状態画像SRC取得
	 * ※削除フラグが立っている配信メルマガデータは対象となりません。
	 * @param
	 * @return
	 *  ・編集不可アイコンSRC（[配信中]または[エラー再配信中]または[配信済み（エラーあり）]の配信メルマガがある場合）
	 *  ・編集警告アイコンSRC（warntime以内に[配信予定]の配信メルマガがある場合）
	 *  ・編集可能アイコンSRC（上記２パターンに当てはまらない場合）
	 * @throws IOException
	 */
	public String getMgStatusSrc(final Integer mgNo, final HansokuUserDto huDto) throws IOException{

		String retSrc = null;
		String warntime = this.hmCommonLogic.getStrParam(huDto.getCompanyCd(), null, "mg.status.warn.time");

		//該当メルマガに紐づく配信データのうち、”配信中”または”エラー再配信中”の件数を取得
		int cnt = this.sendMailMagazineDao.selCntInDeliver(huDto.getCompanyCd(), mgNo);

		if(0 < cnt){
			return this.hmCommonLogic.getImageUrl(HmConst.RERATIVE_PATH) + "/hmma004/cannot_edit.gif";		//編集不可アイコン
		}else{
			//該当メルマガに紐づく配信データのうち、指定時間以内に”配信予定”のものがあるか
			int cnt2 = this.sendMailMagazineDao.selCntExpectedDeliver(huDto.getCompanyCd(), mgNo, warntime);

			if(0 < cnt2){
				retSrc = this.hmCommonLogic.getImageUrl(HmConst.RERATIVE_PATH) + "/hmma004/warn_edit.gif";		//編集警告アイコン
			}else{
				retSrc = this.hmCommonLogic.getImageUrl(HmConst.RERATIVE_PATH) + "/hmma004/can_edit.gif";		//編集可能アイコン
			}
		}

		return retSrc;

	}

	/**
	 * メルマガ配信状態テキスト取得
	 * ※削除フラグが立っている配信メルマガデータは対象となりません。
	 * @param
	 * @return
	 *  ・編集不可メッセージ（[配信中]または[エラー再配信中]または[配信済み（エラーあり）]の配信メルマガがある場合）
	 *  ・編集警告メッセージ（warntime以内に[配信予定]の配信メルマガがある場合）
	 *  ・編集可能メッセージ（上記２パターンに当てはまらない場合）
	 */
	public String getMgStatusText(Integer mgNo, final HansokuUserDto huDto){

		String retText = null;
		String warntime = this.hmCommonLogic.getStrParam(huDto.getCompanyCd(), null, "mg.status.warn.time");	//※"10 minutes"形式

		//該当メルマガに紐づく配信データのうち、”配信中”または”エラー再配信中”または”配信済み（エラーあり）”の件数を取得
		int cnt = this.sendMailMagazineDao.selCntInDeliver(huDto.getCompanyCd(), mgNo);

		if(0 < cnt){
			return this.labelHelper.getLabelValue("mgStatusCannotEdit");	//編集不可
		}else{
			//該当メルマガに紐づく配信データのうち、指定時間以内に”配信予定”のものがあるか
			int cnt2 = this.sendMailMagazineDao.selCntExpectedDeliver(huDto.getCompanyCd(), mgNo, warntime);

			if(0 < cnt2){
				int index = warntime.indexOf(" ");
				retText = warntime.substring(0, index) + this.labelHelper.getLabelValue("mgStatusWarnEdit");	//編集警告
			}else{
				retText = this.labelHelper.getLabelValue("mgStatusCanEdit");;	//編集可能
			}
		}

		return retText;

	}

	/**
	 * メルマガデータが編集可能かどうか
	 * ※削除フラグが立っている配信メルマガデータは対象となりません。
	 * @param mgNo
	 * @return
	 */
	public boolean isCanEditMg(Integer companyCd, Integer mgNo) {

		//該当メルマガに紐づく配信データのうち、”配信中”または”エラー再配信中”または”配信済み（エラーあり）”の件数を取得
		int cnt = this.sendMailMagazineDao.selCntInDeliver(companyCd, mgNo);

		if(0 < cnt){
			return false;
		}else{
			return true;
		}
	}

	/**
	 * 添付画像テンポラリフォルダを削除する（クーポンテンプレート）
	 * @throws IOException
	 */
	public void delMgctmpDir(final HansokuUserDto huDto) throws IOException{

		//配信メルマガ添付画像テンポラリフォルダ削除
		String enqctmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.CT_FOLDER_NAME + File.separator +
			HmConst.SMG_IMGTEMP_FOLDER_NAME + "_" + huDto.getHaUserId();
		GrFile.del(enqctmpDir);

	}

	/**
	 * 画像テンポラリフォルダに画像をアップロードする（クーポンテンプレート用）
	 * @throws IOException、SRuntimeException
	 */
	public String uploadHtmlImage2Mgctmp(final UploadedFile uploadedFile, final String tempDir,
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

	/**
	 * 顧客検索
	 * @return
	 */
	public KokyakuDto selKokyaku(final Integer companyCd, final Integer kokyakuCd){

		return this.kokyakuDao.selectById(companyCd, kokyakuCd);
	}


}
