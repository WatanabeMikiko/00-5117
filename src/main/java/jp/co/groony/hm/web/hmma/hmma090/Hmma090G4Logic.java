/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;
import javax.imageio.ImageIO;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.BeautyDefaultImagesDao;
import jp.co.groony.hm.dto.BeautyDefaultImagesDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.util.UploadedFile;

/**
 * カルテ画像設定　ロジック
 * @author T.Ohuchi
 *
 */
public class Hmma090G4Logic extends Hmma090Logic {

	/**
	 * カルテ画像情報DAO
	 */
	public BeautyDefaultImagesDao imagesDao;

	/**
	 * カルテ画像情報取得
	 */
	public List<BeautyDefaultImagesDto> selBeautyDefaultImagesByCoOfId(final Integer companyCd,Integer officeCd){

		return this.imagesDao.selectByCoOfId(companyCd,officeCd);
	}

	/**
	 * カルテ画像情報設定
	 */
	public int setBeautyDefaultImages(final Hmma090G4Page page, boolean procFlg) throws Exception{


		BeautyDefaultImagesDto imgDto = new BeautyDefaultImagesDto();

		int cnt = -1;

		if(procFlg){
			// 更新
			if(null == page.psmReceiptImageFileName){
				return -1;
			}
		}else{
			// 追加
			if(null == page.psmReceiptImageFileNameForIns){
				return -1;
			}
		}

		//カルテ画像ファイルがある場合、ファイルをアップロード。
		if(procFlg){
			// 更新
			if( null != page.psmReceiptImageFile ) {
				//カルテ画像保存フォルダ
				String receiptImageDir =
					this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
					HmConst.COMPANY_FOLDER_NAME +
					File.separator +
					page.getHansokuUserDto().getCompanyCd() +
					File.separator +
					HmConst.OFFICE_FOLDER_NAME +
					File.separator +
					page.officeCd +
					File.separator +
					HmConst.TABLET_KARTE_FOLDER_NAME;


				//削除先パス
				String dFilePath = receiptImageDir + File.separator + page.orgImageFileName;
				//旧ファイルを削除
				if( null !=  page.orgImageFileName ){
					GrFile.del(dFilePath);
				}
				//アップロード先パス（書き込み先）
				String wFilePath = receiptImageDir + File.separator + page.psmReceiptImageFileName;
				//アップロード
				this.hmCommonLogic.uploadFile(page.psmReceiptImageFile, wFilePath);

				//伸縮率が入力されている場合はサイズ変更
				if (page.psmReceiptImageRate != null) {
					this.hmCommonLogic.RescalerByDrawImage(wFilePath, page.psmReceiptImageRate, HmConst.RESCALER_PNG);
					page.psmReceiptImageRate = null;
				}

				//元ファイル名を更新
				page.orgImageFileName = page.psmReceiptImageFileName;

			}
			//アップロードされたカルテ画像ファイルがある場合、一時格納フォルダから移動
			else if(page.uplImageFileFlg){
				//カルテ画像保存フォルダ
				String receiptImageDir =
					this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
					HmConst.COMPANY_FOLDER_NAME +
					File.separator +
					page.getHansokuUserDto().getCompanyCd() +
					File.separator +
					HmConst.OFFICE_FOLDER_NAME +
					File.separator +
					page.officeCd +
					File.separator +
					HmConst.TABLET_KARTE_FOLDER_NAME;
				//削除先パス
				String dFilePath = receiptImageDir + File.separator + page.orgImageFileName;
				//旧ファイルを削除
				if( null !=  page.orgImageFileName ){
					GrFile.del(dFilePath);
				}
				//移動元パス
				String mFilePath = receiptImageDir + File.separator + HmConst.TEMP_FOLDER_NAME + File.separator + page.psmReceiptImageFileName;
				//移動先パス
				String wFilePath = receiptImageDir + File.separator + page.psmReceiptImageFileName;
				//移動
				GrFile.moveFile(mFilePath,wFilePath);

				//元ファイル名を更新
				page.orgImageFileName = page.psmReceiptImageFileName;

			}

			//カルテ画像ファイルが登録された場合のみ機種区分ごとの処理を行う
			if(null != page.psmReceiptImageFile || page.uplImageFileFlg){
				//機種区分ごとの処理
				this.receiptImageAndroid(page.getHansokuUserDto().getCompanyCd(), page.officeCd,
										 page.psmReceiptImageFileName);
			}

		}else{
			// 追加
			if( null != page.psmReceiptImageFileForIns ) {
				//カルテ画像保存フォルダ
				String receiptImageDir =
					this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
					HmConst.COMPANY_FOLDER_NAME +
					File.separator +
					page.getHansokuUserDto().getCompanyCd() +
					File.separator +
					HmConst.OFFICE_FOLDER_NAME +
					File.separator +
					page.officeCd +
					File.separator +
					HmConst.TABLET_KARTE_FOLDER_NAME;

				//削除先パス
				String dFilePath = receiptImageDir + File.separator + page.orgImageFileNameForIns;
				//旧ファイルを削除
				if( null !=  page.orgImageFileNameForIns ){
					GrFile.del(dFilePath);
				}
				//アップロード先パス（書き込み先）
				String wFilePath = receiptImageDir + File.separator + page.psmReceiptImageFileNameForIns;
				//アップロード
				this.hmCommonLogic.uploadFile(page.psmReceiptImageFileForIns, wFilePath);

				//伸縮率が入力されている場合はサイズ変更
				if (page.psmReceiptImageRateForIns != null) {
					this.hmCommonLogic.RescalerByDrawImage(wFilePath, page.psmReceiptImageRateForIns, HmConst.RESCALER_PNG);
					page.psmReceiptImageRateForIns = null;
				}

				page.orgImageFileNameForIns = null;

			}
			//アップロードされたカルテ画像ファイルがある場合、一時格納フォルダから移動
			else if(page.uplImageFileFlgForIns){
				//カルテ画像保存フォルダ
				String receiptImageDir =
					this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
					HmConst.COMPANY_FOLDER_NAME +
					File.separator +
					page.getHansokuUserDto().getCompanyCd() +
					File.separator +
					HmConst.OFFICE_FOLDER_NAME +
					File.separator +
					page.officeCd +
					File.separator +
					HmConst.TABLET_KARTE_FOLDER_NAME;

				//削除先パス
				String dFilePath = receiptImageDir + File.separator + page.orgImageFileNameForIns;
				//旧ファイルを削除
				if( null !=  page.orgImageFileNameForIns ){
					GrFile.del(dFilePath);
				}
				//移動元パス
				String mFilePath = receiptImageDir + File.separator + HmConst.TEMP_FOLDER_NAME + File.separator + page.psmReceiptImageFileNameForIns;
				//移動先パス
				String wFilePath = receiptImageDir + File.separator + page.psmReceiptImageFileNameForIns;
				//移動
				GrFile.moveFile(mFilePath,wFilePath);

				page.orgImageFileNameForIns = null;

			}

			//カルテ画像ファイルが登録された場合のみ機種区分ごとの処理を行う
			if(null != page.psmReceiptImageFileForIns || page.uplImageFileFlgForIns){
				//機種区分ごとの処理
				this.receiptImageAndroid(page.getHansokuUserDto().getCompanyCd(), page.officeCd,
										 page.psmReceiptImageFileNameForIns);

			}

		}

		//元データが存在しない場合は追加、存在する場合は更新。
		//更新
		try{
			if( procFlg ){

				//更新(delete & insert)
				imgDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
				imgDto.setOfficeCd(page.officeCd);
				imgDto.setImageSeq(page.defaultImagesDto.getImageSeq());

				imgDto.setRegUser(page.getHansokuUserDto().getHaUserId());
				imgDto.setRegDate(GrDate.getSysTimestamp());
				imgDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
				imgDto.setUpdDate(GrDate.getSysTimestamp());

				//削除
				cnt = this.imagesDao.delete(imgDto);

				if(1 == cnt){
					//データ設定
					// 更新
					imgDto.setFileName(page.psmReceiptImageFileName);
					imgDto.setImageName(page.defaultImagesDto.getImageName());

					imgDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
					imgDto.setOfficeCd(page.officeCd);
					imgDto.setRegUser(page.getHansokuUserDto().getHaUserId());
					imgDto.setRegDate(GrDate.getSysTimestamp());
					imgDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
					imgDto.setUpdDate(GrDate.getSysTimestamp());

					//追加
					cnt = this.imagesDao.insert(imgDto);

					if( 1 == cnt &&
						!page.defaultImagesDto.getOrgImageFileName().equals(page.defaultImagesDto.getPsmReceiptImageFileName())) {
						// 画像ファイルを差し替えた場合
						//カルテ画像保存フォルダ
						String receiptImageDir =
							this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
							HmConst.COMPANY_FOLDER_NAME +
							File.separator +
							page.getHansokuUserDto().getCompanyCd() +
							File.separator +
							HmConst.OFFICE_FOLDER_NAME +
							File.separator +
							page.officeCd +
							File.separator +
							HmConst.TABLET_KARTE_FOLDER_NAME;


						//削除先パス
						String dFilePath = receiptImageDir + File.separator + page.defaultImagesDto.getOrgImageFileName();
						//旧ファイルを削除
						if( null !=  page.defaultImagesDto.getOrgImageFileName() ){
							GrFile.del(dFilePath);
						}
					}
				}

			}else{

				//データ設定
				// 追加
				imgDto.setFileName(page.psmReceiptImageFileNameForIns);
				imgDto.setImageName(page.imageNameForIns);

				imgDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
				imgDto.setOfficeCd(page.officeCd);
				imgDto.setRegUser(page.getHansokuUserDto().getHaUserId());
				imgDto.setRegDate(GrDate.getSysTimestamp());
				imgDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
				imgDto.setUpdDate(GrDate.getSysTimestamp());

				//追加
				cnt = this.imagesDao.insert(imgDto);
			}

		}catch (NotSingleRowUpdatedRuntimeException e){
			//排他エラー
			throw new SRuntimeException("Wapp0001");
		}

		FacesMessageUtil.addInfoMessage("Iapp1952");

		return cnt;

	}

	/**
	 * タブレットのカルテ画像登録処理
	 * @param companyCd
	 * @param officeCd
	 * @param receiptImageFileName
	 * @throws Exception
	 */
	private void receiptImageAndroid(Integer companyCd, Integer officeCd, String receiptImageFileName)throws Exception{

		//カルテ画像保存フォルダ
		String receiptImageDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			companyCd +
			File.separator +
			HmConst.OFFICE_FOLDER_NAME +
			File.separator +
			officeCd +
			File.separator +
			HmConst.TABLET_KARTE_FOLDER_NAME;

		//元画像パス
		String receiptImageFilePath = receiptImageDir + File.separator + receiptImageFileName;

		//元画像
		BufferedImage orgImage = ImageIO.read(new File(receiptImageFilePath));

		int orgWidth = orgImage.getWidth();
		int orgHeight = orgImage.getHeight();

		int imgWidth;
		int imgHeight;

		//横幅と縦幅で拡縮率が小さい方に合わせ、結果のサイズを求める
		if(384d / orgWidth < 168d / orgHeight){
			//横幅に合わせる
			imgWidth = 384;
			imgHeight = orgHeight * 384 / orgWidth;
		}else{
			//縦幅に合わせる
			imgWidth = orgWidth * 168 / orgHeight;
			imgHeight = 168;
		}

		//真ん中に配置するため開始位置を求める
		int left = (384 - imgWidth) / 2;
		int top = (168 - imgHeight) / 2;

		//576×168の画像を作成する(左側384pxが印字領域)
		BufferedImage image = new BufferedImage(576, 168, BufferedImage.TYPE_INT_ARGB);
		Graphics2D g = (Graphics2D)image.getGraphics();

		//白で塗りつぶす
		g.setColor(new Color(255, 255, 255, 255));
		g.fillRect(0, 0, 576, 168);

		//576×168の画像の中の384×168の部分の真ん中に元画像を描画する
		g.drawImage(orgImage, left, top, imgWidth, imgHeight, null);
		g.dispose();

		//出力先（android版POSレジ）
		File androidReceiptImageFile = new File(receiptImageDir + File.separator + HmConst.MODEL_KBN_ANDROID + File.separator + receiptImageFileName);

		//出力先のディレクトリが存在するか
		if(androidReceiptImageFile.getParentFile().exists()){
			//出力先のディレクトリが存在する場合、中のファイルを削除する
			for(File file : androidReceiptImageFile.getParentFile().listFiles()){
				file.delete();
			}
		}else{
			//出力先のディレクトリが存在しない場合作成する
			androidReceiptImageFile.getParentFile().mkdir();
		}
		//pngで出力する
		ImageIO.write(image, "png", new File(receiptImageDir + File.separator + HmConst.MODEL_KBN_ANDROID + File.separator + receiptImageFileName));

	}

	/**
	 * カルテ画像ファイルアップロード
	 */
	public boolean uplReceiptImageFile(final UploadedFile psmReceiptImageFile, Integer CompanyCd,Integer OfficeCd, Integer psmReceiptImageRate) throws Exception{
		boolean uplImageFileFlg = false;

		//カルテ画像ファイルがある場合、ファイルをアップロード。
		if( null != psmReceiptImageFile ) {
			//バリデーション
			this.hmCommonLogic.validateUploadImg(psmReceiptImageFile);
			//カルテ画像保存フォルダ
			String receiptImageDir =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.COMPANY_FOLDER_NAME +
				File.separator +
				CompanyCd +
				File.separator +
				HmConst.OFFICE_FOLDER_NAME +
				File.separator +
				OfficeCd +
				File.separator +
				HmConst.TABLET_KARTE_FOLDER_NAME +
				File.separator +
				HmConst.TEMP_FOLDER_NAME;

			//アップロード先パス（書き込み先）
			String wFilePath = receiptImageDir + File.separator + GrFile.getFileName(psmReceiptImageFile.getName());
			//アップロード
			this.hmCommonLogic.uploadFile(psmReceiptImageFile, wFilePath);

			uplImageFileFlg = true;

			//伸縮率が入力されている場合はサイズ変更
			if (psmReceiptImageRate != null) {
				this.hmCommonLogic.RescalerByDrawImage(wFilePath, psmReceiptImageRate, HmConst.RESCALER_PNG);
				psmReceiptImageRate = null;
			}

			//完了メッセージ。
			FacesMessageUtil.addInfoMessage("Iapp1953");

		}

		return uplImageFileFlg;
	}


}
