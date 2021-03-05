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

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.util.UploadedFile;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.PosSystemManageDao;
import jp.co.groony.hm.dao.PosTermDao;
import jp.co.groony.hm.dto.PosSystemManageDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

/**
 * レシート表示設定　ロジック
 * @author T.Anzawa
 *
 */
public class Hmma09046Logic extends Hmma090Logic {

	/**
	 * POS管理DAO
	 */
	public PosSystemManageDao psmDao;

	/**
	 * POS端末Dao
	 */
	public PosTermDao posTermDao;

	/**
	 * POS管理取得
	 */
	public PosSystemManageDto selPosSystemManageByCompanyCd(final Integer companyCd,Integer officeCd){

		PosSystemManageDto dto = new PosSystemManageDto();

		dto = this.psmDao.selectByCoOfId(companyCd,officeCd);

		return dto;
	}

	/**
	 * POS管理設定
	 */
	public int setPosSystemManage(final Hmma09046Page page) throws Exception{

		PosSystemManageDto psmDto = new PosSystemManageDto();
		int cnt;

		//ショップロゴファイルがある場合、ファイル名を設定。
		if( null != page.psmReceiptImageFile ) {
			//バリデーション
			this.hmCommonLogic.validateUploadImg(page.psmReceiptImageFile);

			page.psmReceiptImageFileName = page.psmReceiptImageFile.getName();
		}

		//元データが存在しない場合は追加、存在する場合は更新。
		if(page.psmDto == null){

			//データ設定
			psmDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
			psmDto.setOfficeCd(page.officeCd);
			psmDto.setPsmReceiptImage(page.psmReceiptImageFileName);
			psmDto.setPsmReceiptTenNm(page.psmReceiptTenNm);
			psmDto.setPsmReceiptTenTel(page.psmReceiptTenTel);
			psmDto.setPsmReceiptTenAdd(page.psmReceiptTenAdd);
			psmDto.setPsmReceiptHeader(page.psmReceiptHeader);
			psmDto.setPsmReceiptTenFooter(page.psmReceiptTenFooter);
			psmDto.setPsmReceiptTanto(Boolean.parseBoolean(page.psmReceiptTanto));
			psmDto.setPsmReceiptRegTanto(Boolean.parseBoolean(page.psmReceiptRegTanto));

			psmDto.setRegUser(page.getHansokuUserDto().getHaUserId());
			psmDto.setRegDate(GrDate.getSysTimestamp());
			psmDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
			psmDto.setTimestamp(GrDate.getSysTimestamp());
			psmDto.setTaxIncluded(page.isTaxIncluded);
			//追加
			cnt = this.psmDao.insert(psmDto);
			FacesMessageUtil.addInfoMessage("Iapp1903");

		}else{

			//元データ
			psmDto = page.psmDto;

			//データ設定
			psmDto.setPsmReceiptImage(page.psmReceiptImageFileName);
			psmDto.setPsmReceiptTenNm(page.psmReceiptTenNm);
			psmDto.setPsmReceiptTenTel(page.psmReceiptTenTel);
			psmDto.setPsmReceiptTenAdd(page.psmReceiptTenAdd);
			psmDto.setPsmReceiptHeader(page.psmReceiptHeader);
			psmDto.setPsmReceiptTenFooter(page.psmReceiptTenFooter);
			psmDto.setPsmReceiptTanto(Boolean.parseBoolean(page.psmReceiptTanto));
			psmDto.setPsmReceiptRegTanto(Boolean.parseBoolean(page.psmReceiptRegTanto));
			psmDto.setTaxIncluded(page.isTaxIncluded);
			psmDto.setUpdUser(page.getHansokuUserDto().getHaUserId());

			//更新
			try{
				cnt = this.psmDao.update(psmDto);
				FacesMessageUtil.addInfoMessage("Iapp1903");
			}catch (NotSingleRowUpdatedRuntimeException e){
				//排他エラー
				throw new SRuntimeException("Wapp0001");
			}
		}


		//ショップロゴファイルがある場合、ファイルをアップロード。
		if( null != page.psmReceiptImageFile ) {
			//ショップロゴ保存フォルダ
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
				HmConst.POS_FOLDER_NAME +
				File.separator +
				HmConst.POS_RECEIPT_FOLDER_NAME;

			//削除先パス
			String dFilePath = receiptImageDir + File.separator + page.orgImageFileName;
			//旧ファイルを削除
			GrFile.del(dFilePath);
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
		//アップロードされたショップロゴファイルがある場合、一時格納フォルダから移動
		else if(page.uplImageFileFlg){
			//ショップロゴ保存フォルダ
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
				HmConst.POS_FOLDER_NAME +
				File.separator +
				HmConst.POS_RECEIPT_FOLDER_NAME;
			//削除先パス
			String dFilePath = receiptImageDir + File.separator + page.orgImageFileName;
			//旧ファイルを削除
			GrFile.del(dFilePath);
			//移動元パス
			String mFilePath = receiptImageDir + File.separator + HmConst.TEMP_FOLDER_NAME + File.separator + page.psmReceiptImageFileName;
			//移動先パス
			String wFilePath = receiptImageDir + File.separator + page.psmReceiptImageFileName;
			//移動
			GrFile.moveFile(mFilePath,wFilePath);

			//元ファイル名を更新
			page.orgImageFileName = page.psmReceiptImageFileName;

		} else if (page.delImageFileFlg) {
			//ショップロゴ保存フォルダ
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
				HmConst.POS_FOLDER_NAME +
				File.separator +
				HmConst.POS_RECEIPT_FOLDER_NAME;
			//ファイルを削除
			GrFile.del(receiptImageDir + File.separator + page.orgImageFileName);
			if(page.androidRecommendationDisp){
				GrFile.del(receiptImageDir + File.separator + HmConst.MODEL_KBN_ANDROID + File.separator + page.orgImageFileName);
			}
		}

		//ショップロゴファイルが登録された場合のみ機種区分ごとの処理を行う
		if(null != page.psmReceiptImageFile || page.uplImageFileFlg){
			//機種区分ごとの処理
			if(page.androidRecommendationDisp){
				this.receiptImageAndroid(page.getHansokuUserDto().getCompanyCd(), page.officeCd, page.psmReceiptImageFileName);
			}
		}

		return cnt;

	}

	/**
	 * android版POSレジのレシート画像登録処理
	 * @param companyCd
	 * @param officeCd
	 * @param receiptImageFileName
	 * @throws Exception
	 */
	private void receiptImageAndroid(Integer companyCd, Integer officeCd, String receiptImageFileName)throws Exception{

		//ショップロゴ保存フォルダ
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
			HmConst.POS_FOLDER_NAME +
			File.separator +
			HmConst.POS_RECEIPT_FOLDER_NAME;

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
	 * ショップロゴファイルアップロード
	 */
	public boolean uplReceiptImageFile(final UploadedFile psmReceiptImageFile, Integer CompanyCd,Integer OfficeCd, Integer psmReceiptImageRate) throws Exception{
		boolean uplImageFileFlg = false;

		//ショップロゴファイルがある場合、ファイルをアップロード。
		if( null != psmReceiptImageFile ) {
			//バリデーション
			this.hmCommonLogic.validateUploadImg(psmReceiptImageFile);
			//ショップロゴ保存フォルダ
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
				HmConst.POS_FOLDER_NAME +
				File.separator +
				HmConst.POS_RECEIPT_FOLDER_NAME +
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
			FacesMessageUtil.addInfoMessage("Iapp1904");

		}

		return uplImageFileFlg;
	}

	/**
	 * POS端末の機種区分を取得
	 * @param compnayCd
	 * @param officeCd
	 * @return
	 */
	public List<String> selectPotModelKbn(Integer compnayCd, Integer officeCd){
		return this.posTermDao.selectPotModelKbn(compnayCd, officeCd);
	}

}
