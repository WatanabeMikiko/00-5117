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
import jp.co.groony.hm.dao.BeautyThumbnailCatalogDao;
import jp.co.groony.hm.dao.BeautyThumbnailLinkDao;
import jp.co.groony.hm.dto.BeautyDiagnosisDetailsDto;
import jp.co.groony.hm.dto.BeautyDiagnosisTitleDto;
import jp.co.groony.hm.dto.BeautyThumbnailCatalogDto;
import jp.co.groony.hm.dto.BeautyThumbnailLinkDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

import org.seasar.teeda.extension.util.UploadedFile;

/**
 * サムネイル画像設定　ロジック
 * @author T.Ohuchi
 *
 */
public class Hmma090G3Logic extends Hmma090Logic {


	/**
	 * サムネイル画像情報DAO
	 */
	public BeautyThumbnailCatalogDao beautyThumbnailCatalogDao;

	/**
	 * サムネイル画像情報リンクDAO
	 */
	public BeautyThumbnailLinkDao linkDao;

	/**
	 * サムネイル画像情報DAO
	 */
	public BeautyThumbnailCatalogDao catalogDao;

	/**
	 * サムネイル画像情報取得
	 */
	public List<BeautyThumbnailCatalogDto> selBeautyThumbnailCatalogByCompanyCd(final Integer companyCd,Integer officeCd){

		return this.catalogDao.selectByCoOfId(companyCd,officeCd);
	}

	/**
	 * サムネイル画像情報取得
	 */
	public BeautyThumbnailCatalogDto selBeautyThumbnailCatalogCd(final Integer companyCd,Integer officeCd, Integer catalogCd){

		return this.catalogDao.selectByCoOfCaId(companyCd,officeCd, catalogCd);
	}

	/**
	 * サムネイル画像Link情報取得
	 */
	public  List<BeautyThumbnailLinkDto>  selBeautyThumbnailLinkByCompanyCd(final Integer companyCd,Integer officeCd, Integer catalogCd){

		return this.linkDao.selectByCoOfLinkId(companyCd,officeCd, catalogCd );
	}
	/**
	 * サムネイル画像情報設定
	 */
	public int setBeautyThumbnailCatalog(final Hmma090G3Page page, boolean procFlg) throws Exception{

		BeautyThumbnailCatalogDto catDto = new BeautyThumbnailCatalogDto();
		BeautyThumbnailLinkDto linkDto = new BeautyThumbnailLinkDto();

		int cnt = -1;
		int cntCata = -1;
		int cntCataDel = -1;
		int cntLinkDel = -1;
		int cntLink = -1;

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

		//サムネイル画像ファイルがある場合、ファイルをアップロード。
		if(procFlg){
			// 更新
			if( null != page.psmReceiptImageFile ) {
				//サムネイル画像保存フォルダ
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
					HmConst.TABLET_THUMBNAIL_FOLDER_NAME;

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
			//アップロードされたサムネイル画像ファイルがある場合、一時格納フォルダから移動
			else if(page.uplImageFileFlg){
				//サムネイル画像保存フォルダ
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
					HmConst.TABLET_THUMBNAIL_FOLDER_NAME;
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

			//サムネイル画像ファイルが登録された場合のみ機種区分ごとの処理を行う
			if(null != page.psmReceiptImageFile || page.uplImageFileFlg){
				//機種区分ごとの処理
				this.receiptImageTablet(page.getHansokuUserDto().getCompanyCd(), page.officeCd,
										 page.psmReceiptImageFileName);
			}

		}else{
			// 追加
			if( null != page.psmReceiptImageFileForIns ) {
				//サムネイル画像保存フォルダ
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
					HmConst.TABLET_THUMBNAIL_FOLDER_NAME;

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

				//元ファイル名を更新
				// page.orgImageFileNameForIns = page.psmReceiptImageFileNameForIns;
				page.orgImageFileNameForIns = null;

			}
			//アップロードされたサムネイル画像ファイルがある場合、一時格納フォルダから移動
			else if(page.uplImageFileFlgForIns){
				//サムネイル画像保存フォルダ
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
					HmConst.TABLET_THUMBNAIL_FOLDER_NAME;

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

				//元ファイル名を更新
				// page.orgImageFileNameForIns = page.psmReceiptImageFileNameForIns;
				page.orgImageFileNameForIns = null;

			}

			//サムネイル画像ファイルが登録された場合のみ機種区分ごとの処理を行う
			if(null != page.psmReceiptImageFileForIns || page.uplImageFileFlgForIns){
				//機種区分ごとの処理
				this.receiptImageTablet(page.getHansokuUserDto().getCompanyCd(), page.officeCd,
										 page.psmReceiptImageFileNameForIns);
			}

		}

		//更新時もDELETE INSERT
		if( null != page.thumbnailCatalogDto  && procFlg ){

			//更新
			catDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
			catDto.setOfficeCd(page.officeCd);
			catDto.setCatalogName(page.psmReceiptImageFileName);
			catDto.setCatalogCd(page.thumbnailCatalogDto.getCatalogCd());

			// サムネイル画像情報 削除
			cntCataDel = this.catalogDao.delete(catDto);

			// サムネイル画像情報 追加項目セット
			catDto.setRegUser(page.getHansokuUserDto().getHaUserId());
			catDto.setRegDate(GrDate.getSysTimestamp());
			catDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
			catDto.setUpdDate(GrDate.getSysTimestamp());

			// サムネイル画像情報 追加
			cntCata = this.catalogDao.insert(catDto);

			//カタログコードSeqの取得
			Integer caCd = this.linkDao.getCurrvalcatalogCdSeq();
			linkDto.setCatalogCd(caCd);

			linkDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
			linkDto.setOfficeCd(page.officeCd);
			linkDto.setRegUser(page.getHansokuUserDto().getHaUserId());
			linkDto.setRegDate(GrDate.getSysTimestamp());
			linkDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
			linkDto.setUpdDate(GrDate.getSysTimestamp());


			// サムネイル画像LINK情報 削除項目セット
			//BeautyThumbnailLinkDto wkLinkDto = new BeautyThumbnailLinkDto();
			Integer catalogCd = page.thumbnailCatalogDto.getCatalogCd();
			Integer companyCd = page.getHansokuUserDto().getCompanyCd();
			Integer officeCd = page.officeCd;
			// サムネイル画像LINK情報 削除
			cntLinkDel = this.linkDao.deleteByCoOfLink( companyCd, officeCd,  catalogCd);

			Integer itemCd1[] = new Integer[4];
			Integer itemCd2[] = new Integer[4];
			for(int i = 0; i < 4; i++){
				if( 0 == i ){
					if( null != page.catalog1TitleCd && page.catalog1TitleCd.toString().matches("^[0-9]*$") ){
						itemCd1[i]= page.catalog1TitleCd;
						if(null !=	page.thumbnailCatalogDto.getCatalog1() && page.thumbnailCatalogDto.getCatalog1().toString().matches("^[0-9]*$")){
							itemCd2[i]= Integer.parseInt(page.thumbnailCatalogDto.getCatalog1());
	//					}else if( null == page.thumbnailCatalogDto.getDetailsCategoryCd() ){
	//						// 選択項目の取消時
	//						itemCd2[i]= 0;
						}
					}
				}


				if( 1 == i ){
					if( null != page.catalog2TitleCd && page.catalog2TitleCd.toString().matches("^[0-9]*$") ){
						itemCd1[i]= page.catalog2TitleCd;
						if(	null !=	page.thumbnailCatalogDto.getCatalog2() && page.thumbnailCatalogDto.getCatalog2().toString().matches("^[0-9]*$")){
							itemCd2[i]= Integer.parseInt(page.thumbnailCatalogDto.getCatalog2());
	//					}else if( null == page.thumbnailCatalogDto.getDetailsCategoryCd() ){
	//						// 選択項目の取消時
	//						itemCd2[i]= 0;
						}
					}
				}
				if( 2 == i ){
					if( null != page.catalog3TitleCd && page.catalog3TitleCd.toString().matches("^[0-9]*$") ){
						itemCd1[i]= page.catalog3TitleCd;
						if(	null !=	page.thumbnailCatalogDto.getCatalog3() && page.thumbnailCatalogDto.getCatalog3().toString().matches("^[0-9]*$")){
							itemCd2[i]= Integer.parseInt(page.thumbnailCatalogDto.getCatalog3());
	//					}else if( null == page.thumbnailCatalogDto.getDetailsCategoryCd() ){
	//						// 選択項目の取消時
	//						itemCd2[i]= 0;
						}
					}
				}
				if( 3 == i ){
					if( null != page.catalog4TitleCd && page.catalog4TitleCd.toString().matches("^[0-9]*$") ){
						itemCd1[i]= page.catalog4TitleCd;
						if(	null !=	page.thumbnailCatalogDto.getCatalog4() && page.thumbnailCatalogDto.getCatalog4().toString().matches("^[0-9]*$")){
							itemCd2[i]= Integer.parseInt(page.thumbnailCatalogDto.getCatalog4());
	//					}else if( null == page.thumbnailCatalogDto.getDetailsCategoryCd() ){
	//						// 選択項目の取消時
	//						itemCd2[i]= 0;
						}
					}
				}

				if( null != itemCd1[i] && 0 <itemCd1[i].SIZE  &&  null != itemCd2[i] && 0 <itemCd2[i].SIZE){
					linkDto.setItemCd1(itemCd1[i]);
					linkDto.setItemCd2(itemCd2[i]);
					cntLink = this.linkDao.insert(linkDto);
				}

				if(	null ==	page.thumbnailCatalogDto.getCatalog1() && null == page.thumbnailCatalogDto.getCatalog2() &&
					null ==	page.thumbnailCatalogDto.getCatalog3() && null == page.thumbnailCatalogDto.getCatalog4() ){
					// 全カテゴリが「選択してください」のときは、対象データ削除する
					if(-1 == cntLink && 1 <= cntLinkDel && 1 <= cntCata ){
						// サムネイル画像LINK情報　追加未実施
						// サムネイル画像LINK情報　削除実施
						// サムネイル画像情報　追加実施
						// データ非同期となるため、サムネイル画像情報を再度削除
						// サムネイル画像情報 削除
						BeautyThumbnailCatalogDto catDtoDel = new BeautyThumbnailCatalogDto();
						//カタログコードSeqの取得
						Integer cCd = this.linkDao.getCurrvalcatalogCdSeq();
						// 登録済サムネイル画像情報を削除するため再取得
						catDtoDel =  selBeautyThumbnailCatalogCd(page.getHansokuUserDto().getCompanyCd(), page.officeCd, cCd );
						cntCataDel = this.catalogDao.delete(catDtoDel);

						//サムネイル画像保存フォルダ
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
							HmConst.TABLET_THUMBNAIL_FOLDER_NAME;

						//削除先パス
						String dFilePath = receiptImageDir + File.separator + catDtoDel.getCatalogName();
						//旧ファイルを削除
						if( null !=  catDtoDel.getCatalogName() ){
							GrFile.del(dFilePath);
							FacesMessageUtil.addInfoMessage("Iapp1966"); // [サムネイル画像情報を削除しました。]
						}
						// サムネイル画像情報 削除済
						cntLink = 0;
					}
				}
			}

			// FacesMessageUtil.addInfoMessage("Iapp1949");
		}else{


			//データ設定
			catDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
			catDto.setOfficeCd(page.officeCd);
			catDto.setCatalogName(page.psmReceiptImageFileNameForIns);

			catDto.setRegUser(page.getHansokuUserDto().getHaUserId());
			catDto.setRegDate(GrDate.getSysTimestamp());
			catDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
			catDto.setUpdDate(GrDate.getSysTimestamp());

			//追加
			cntCata = this.catalogDao.insert(catDto);

			//カタログコードSeqの取得
			Integer caCd = this.linkDao.getCurrvalcatalogCdSeq();
			linkDto.setCatalogCd(caCd);

			linkDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
			linkDto.setOfficeCd(page.officeCd);
			linkDto.setRegUser(page.getHansokuUserDto().getHaUserId());
			linkDto.setRegDate(GrDate.getSysTimestamp());
			linkDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
			linkDto.setUpdDate(GrDate.getSysTimestamp());
			Integer itemCd1[] = new Integer[4];
			Integer itemCd2[] = new Integer[4];
			for(int i = 0; i < 4; i++){
				if( 0 == i ){
					if( null != page.catalog1ForInsTitleCd && page.catalog1ForInsTitleCd.toString().matches("^[0-9]*$") &&
						null !=	page.catalog1ForIns && page.catalog1ForIns.matches("^[0-9]*$")){
						itemCd1[i]= page.catalog1ForInsTitleCd;
						itemCd2[i]= Integer.parseInt(page.catalog1ForIns);
					}
				}
				if( 1 == i ){
					if( null != page.catalog2ForInsTitleCd && page.catalog2ForInsTitleCd.toString().matches("^[0-9]*$") &&
							null !=	page.catalog2ForIns && page.catalog2ForIns.matches("^[0-9]*$")){
						itemCd1[i]= page.catalog2ForInsTitleCd;
						itemCd2[i]= Integer.parseInt(page.catalog2ForIns);
					}
				}
				if( 2 == i ){
					if( null != page.catalog3ForInsTitleCd && page.catalog3ForInsTitleCd.toString().matches("^[0-9]*$") &&
							null !=	page.catalog3ForIns && page.catalog3ForIns.matches("^[0-9]*$")){
						itemCd1[i]= page.catalog3ForInsTitleCd;
						itemCd2[i]= Integer.parseInt(page.catalog3ForIns);
					}
				}
				if( 3 == i ){
					if( null != page.catalog4ForInsTitleCd && page.catalog4ForInsTitleCd.toString().matches("^[0-9]*$") &&
							null !=	page.catalog4ForIns && page.catalog4ForIns.matches("^[0-9]*$")){
						itemCd1[i]= page.catalog4ForInsTitleCd;
						itemCd2[i]= Integer.parseInt(page.catalog4ForIns);
					}
				}

				if( null != itemCd1[i] && 0 <itemCd1[i].SIZE  &&  null != itemCd2[i] && 0 <itemCd2[i].SIZE){
					linkDto.setItemCd1(itemCd1[i]);
					linkDto.setItemCd2(itemCd2[i]);
					cntLink = this.linkDao.insert(linkDto);
				}

			}

		}

		if( 1 != cntLink){
			cnt = cntLink;
		}else{
			cnt = cntCata;
		}

		return cnt;

	}

	/**
	 * タブレットのサムネイル画像登録処理
	 * @param companyCd
	 * @param officeCd
	 * @param receiptImageFileName
	 * @throws Exception
	 */
	private void receiptImageTablet(Integer companyCd, Integer officeCd, String receiptImageFileName)throws Exception{

		//サムネイル画像保存フォルダ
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
			HmConst.TABLET_THUMBNAIL_FOLDER_NAME;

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
	 * サムネイル画像ファイルアップロード
	 */
	public boolean uplReceiptImageFile(final UploadedFile psmReceiptImageFile, Integer CompanyCd,Integer OfficeCd, Integer psmReceiptImageRate) throws Exception{
		boolean uplImageFileFlg = false;

		//サムネイル画像ファイルがある場合、ファイルをアップロード。
		if( null != psmReceiptImageFile ) {
			//バリデーション
			this.hmCommonLogic.validateUploadImg(psmReceiptImageFile);
			//サムネイル画像保存フォルダ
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
				HmConst.TABLET_THUMBNAIL_FOLDER_NAME +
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
			FacesMessageUtil.addInfoMessage("Iapp1950");

		}

		return uplImageFileFlg;
	}

	/**
	 * Beauty診断タイトルリストの取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public List<BeautyDiagnosisTitleDto> getBeautyDiagnosisTitleDtoList(Integer companyCd, Integer officeCd) {

		return beautyThumbnailCatalogDao.selectBeautyDiagnosisTitleDto(companyCd, officeCd);

	}

	/**
	 * Beauty診断項目リストの取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param titleCategoryCd
	 * @return
	 */
	public List<BeautyDiagnosisDetailsDto> getBeautyDiagnosisDetailsDtoList(Integer companyCd, Integer officeCd, Integer titleCategoryCd) {

		return beautyThumbnailCatalogDao.selectBeautyDiagnosisDetailsDto(companyCd, officeCd, titleCategoryCd);

	}


}
