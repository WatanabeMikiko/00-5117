package jp.co.groony.hm.web.hmma.hmma090;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import org.seasar.teeda.extension.util.UploadedFile;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.ReservationTextManagementDao;
import jp.co.groony.hm.dao.UserServiceDao;
import jp.co.groony.hm.dto.ChangeDateTimeDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.dto.UserServiceDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrImage;
import jp.co.groony.util.GrStr;

/**
 * 店舗情報設定-店舗編集画面 ロジック
 * @author a.satou
 *
 */
public class Hmma090M21Logic extends Hmma090Logic {

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/

	/**
	 * 店舗TBL Dao
	 */
	public OfficeDao officeDao;

	/**
	 * ユーザ個別使用サービス
	 */
	public transient UserServiceDao userServiceDao;

	public transient ReservationTextManagementDao reservationTextManagementDao;
	/**
	 * ユーザ個別使用サービス取得
	 *
	 * @param companyCd
	 * @param haUserId
	 * @param serviceCd
	 * @return
	 */
	public UserServiceDto getUserServiceDto(Integer companyCd, String haUserId, String serviceCd) {
		return this.userServiceDao.selectById(haUserId, companyCd, serviceCd);
	}

	/**
	 * 店舗グループ全件数取得
	 * @return
	 */
	public int selectPosCoGrpAllCnt(final Integer tenpoGroupNo) {

		return this.tenpoGroupMappingDao.selectCntByTenpoGroupNo(tenpoGroupNo);
	}

	/**
	 *
	 * 店舗グループNoに対応する店舗グループ名を取得
	 * @param tenpoGroupNo
	 * @return
	 */
	public String selectTenpoGroup(final Integer tenpoGroupNo){
		return this.tenpoGroupDao.getTenpoGroupName(tenpoGroupNo);
	}

	/**
	 * メイン画像をアップロードする
	 *
	 * @param uploadedFile
	 * @param tempDir
	 * @param huDto
	 * @return
	 * @throws IOException
	 * @throws InterruptedException
	 */
	public String uploadMainImage(final UploadedFile uploadedFile, final String tempDir, final HansokuUserDto huDto) throws IOException, InterruptedException{

		//テンポラリフォルダ作成
		String smgtmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_SYOUKAI_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + tempDir + File.separator +
			HmConst.LM_SYOUKAI_MAIN_IMG_FOLDER_NAME + File.separator ;

		GrFile.del(smgtmpDir);
		GrFile.makeDirectory(smgtmpDir);

		String randomFileName = GrStr.getRandomStr(5,5);

		randomFileName = randomFileName + "." + GrFile.getExtention(uploadedFile.getName());

		//アップロード先パス（書き込み先）
		String wFilePath = smgtmpDir + File.separator + randomFileName;
		//アップロード
		this.hmCommonLogic.uploadFile(uploadedFile, wFilePath);
		GrImage.fix_size(750, wFilePath);

		String fileUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
			HmConst.COMPANY_FOLDER_NAME + "/" +
			huDto.getCompanyCd() + "/" + HmConst.LM_FOLDER_NAME + "/" + HmConst.LM_SYOUKAI_FOLDER_NAME + "/" +
			HmConst.TEMP_FOLDER_NAME + "/" + tempDir + "/" +
			HmConst.LM_SYOUKAI_MAIN_IMG_FOLDER_NAME + "/"  + randomFileName;

		return fileUrl;
	}


	/**
	 * アップロードメイン画像の削除
	 *
	 * @param tempDir
	 * @param huDto
	 * @throws IOException
	 * @throws InterruptedException
	 */
	public void deleteMainImage(final String tempDir, final HansokuUserDto huDto) throws IOException, InterruptedException{

		//テンポラリフォルダ削除
		String smgtmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_SYOUKAI_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + tempDir + File.separator +
			HmConst.LM_SYOUKAI_MAIN_IMG_FOLDER_NAME + File.separator ;

		GrFile.del(smgtmpDir);
	}

	/**
	 * アイキャッチ画像をアップロードする
	 *
	 * @param uploadedFile
	 * @param tempDir
	 * @param huDto
	 * @return
	 * @throws IOException
	 * @throws InterruptedException
	 */
	public String uploadSubImage(final UploadedFile uploadedFile, final String tempDir, final HansokuUserDto huDto) throws IOException, InterruptedException{

		//テンポラリフォルダ作成
		String smgtmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_SYOUKAI_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + tempDir + File.separator +
			HmConst.LM_SYOUKAI_SUB_IMG_FOLDER_NAME + File.separator ;

		GrFile.makeDirectory(smgtmpDir);

		String randomFileName = GrStr.getRandomStr(5,5);

		randomFileName = randomFileName + "." + GrFile.getExtention(uploadedFile.getName());

		//アップロード先パス（書き込み先）
		String wFilePath = smgtmpDir + File.separator + randomFileName;
		//アップロード
		this.hmCommonLogic.uploadFile(uploadedFile, wFilePath);
		GrImage.fix_size(750, wFilePath);

		String fileUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
			HmConst.COMPANY_FOLDER_NAME + "/" +
			huDto.getCompanyCd() + "/" + HmConst.LM_FOLDER_NAME + "/" + HmConst.LM_SYOUKAI_FOLDER_NAME + "/" +
			HmConst.TEMP_FOLDER_NAME + "/" + tempDir + "/" +
			HmConst.LM_SYOUKAI_SUB_IMG_FOLDER_NAME + "/"  + randomFileName;

		return fileUrl;
	}

	/**
	 * 店舗情報取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public ReservationTextManagementDto getReservationTextManagementDto(Integer companyCd, Integer officeCd) {
		return this.reservationTextManagementDao.selectTempoSyoukai(companyCd, officeCd);
	}

	/**
	 * 定休日情報取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public List<ChangeDateTimeDto> selectCdtList(Integer companyCd, Integer officeCd) {
		return this.changeDateTimeDao.selectByOfficeCd(companyCd, officeCd);
	}

	/**
	 * 登録
	 *
	 * @param page
	 * @return
	 * @throws IOException
	 */
	public void insert(final Hmma090M21Page page) throws IOException {

		Timestamp sysTimestamp = GrDate.getSysTimestamp();
		Integer companyCd = page.getHansokuUserDto().getCompanyCd();
		Integer officeCd = page.officeCd;
		String haUserId = page.getHansokuUserDto().getHaUserId();

		ReservationTextManagementDto rDto = this.getReservationTextManagementDto(companyCd, officeCd);

		if(rDto != null) {

			ReservationTextManagementDto reservationTextManagementDto = rDto;

			//店舗メイン画像を設定していない場合はnullにする。
    		if (GrStr.isBlank(page.syoukaiMainImgUrl)) {
    			reservationTextManagementDto.setSyoukaiMainImgUrl(null);
    		}
			
	        //サブ画像
			reservationTextManagementDto.setSyoukaiSubImgUrl1(null);					
			reservationTextManagementDto.setSyoukaiSubImgUrl2(null);					
			reservationTextManagementDto.setSyoukaiSubImgUrl3(null);					
			reservationTextManagementDto.setSyoukaiSubImgUrl4(null);					
			reservationTextManagementDto.setSyoukaiSubImgUrl5(null);					
			for(int i=0; i < page.subImgItems.size(); i++) {
				switch (i) {
				case 0:
					reservationTextManagementDto.setSyoukaiSubImgUrl1(page.subImgItems.get(i).getSubImgUrl());					
					break;
				case 1:
					reservationTextManagementDto.setSyoukaiSubImgUrl2(page.subImgItems.get(i).getSubImgUrl());					
					break;
				case 2:
					reservationTextManagementDto.setSyoukaiSubImgUrl3(page.subImgItems.get(i).getSubImgUrl());					
					break;
				case 3:
					reservationTextManagementDto.setSyoukaiSubImgUrl4(page.subImgItems.get(i).getSubImgUrl());					
					break;
				case 4:
					reservationTextManagementDto.setSyoukaiSubImgUrl5(page.subImgItems.get(i).getSubImgUrl());					
					break;
				default:
					break;
				}
				if(page.subImg.equals(String.valueOf(i))){
					reservationTextManagementDto.setSyoukaiEyeCatchingImgUrl(page.subImgItems.get(i).getSubImgUrl());
				}
			}

			if(page.syoukaiMainImgUrl != null && page.syoukaiMainImgFile != null){
				//本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
				page.syoukaiMainImgUrl = page.syoukaiMainImgUrl.replace(HmConst.RITCH_TEXT_SLUSH, "/");
				page.syoukaiMainImgUrl = page.syoukaiMainImgUrl.replace("\\", "/");

				//tempフォルダ名がnullならば画像なし、またはテンプレートからの本文生成
				if (!GrStr.isBlank(page.tempDir)) {
		    		//本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
		    		String srcStr = HmConst.TEMP_FOLDER_NAME + "/" + page.tempDir + "/";
		    		String destStr = officeCd + "/";
		    		if (!GrStr.isBlank(page.syoukaiMainImgUrl)) {
		    			reservationTextManagementDto.setSyoukaiMainImgUrl(page.syoukaiMainImgUrl.replace(srcStr, destStr));
		    		}
				}
			}

			if(page.subImgItems.size() != 0 && page.subImgItems != null) {
				//tempフォルダ名がnullならば画像なし、またはテンプレートからの本文生成
				if (!GrStr.isBlank(page.tempDir)) {
		    		//本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
		    		String srcStr = HmConst.TEMP_FOLDER_NAME + "/" + page.tempDir + "/";
		    		String destStr = officeCd + "/";
					for(int i=0; i < page.subImgItems.size(); i++) {
	    				if (!GrStr.isBlank(page.subImgItems.get(i).getSubImgUrl())) {
	    					switch (i) {
							case 0:
		        				reservationTextManagementDto.setSyoukaiSubImgUrl1(page.subImgItems.get(i).getSubImgUrl().replace(srcStr, destStr));								
								break;
							case 1:
		        				reservationTextManagementDto.setSyoukaiSubImgUrl2(page.subImgItems.get(i).getSubImgUrl().replace(srcStr, destStr));								
								break;
							case 2:
		        				reservationTextManagementDto.setSyoukaiSubImgUrl3(page.subImgItems.get(i).getSubImgUrl().replace(srcStr, destStr));								
								break;
							case 3:
		        				reservationTextManagementDto.setSyoukaiSubImgUrl4(page.subImgItems.get(i).getSubImgUrl().replace(srcStr, destStr));								
								break;
							case 4:
		        				reservationTextManagementDto.setSyoukaiSubImgUrl5(page.subImgItems.get(i).getSubImgUrl().replace(srcStr, destStr));								
								break;
							default:
								break;
							}
	        				if(page.subImg.equals(String.valueOf(i))){
	        					reservationTextManagementDto.setSyoukaiEyeCatchingImgUrl(page.subImgItems.get(i).getSubImgUrl().replace(srcStr, destStr));
	        				}
	        			}
					}
				}
			}

			//店舗情報を更新
			reservationTextManagementDao.updateTempoSyoukai(haUserId,
					page.pushJizenTuuchiFlg, page.pushOshiraseUpdateFlg, page.pushBanerUpdateFlg,
					reservationTextManagementDto.getSyoukaiMainImgUrl(), reservationTextManagementDto.getSyoukaiSubImgUrl1(), reservationTextManagementDto.getSyoukaiSubImgUrl2(),
					reservationTextManagementDto.getSyoukaiSubImgUrl3(), reservationTextManagementDto.getSyoukaiSubImgUrl4(),
					reservationTextManagementDto.getSyoukaiSubImgUrl5(), reservationTextManagementDto.getSyoukaiEyeCatchingImgUrl(),
					page.syoukaiTitle, page.syoukaiText, page.syoukaiTeikilyuubiText, page.syoukaiEigiyouJikanText,
					page.syoukaiMoyoriEkiText, page.syoukaiMapUrl, page.syoukaiAccessText, companyCd, officeCd);

			//一時フォルダから本番フォルダへメイン画像を移動
			//テンポラリフォルダ
			String srcDir =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.COMPANY_FOLDER_NAME + File.separator +
				companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_SYOUKAI_FOLDER_NAME + File.separator +
				HmConst.TEMP_FOLDER_NAME + File.separator + page.tempDir + File.separator +
				HmConst.LM_SYOUKAI_MAIN_IMG_FOLDER_NAME + File.separator ;

			//本番フォルダ
			String destDir =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.COMPANY_FOLDER_NAME + File.separator +
				companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_SYOUKAI_FOLDER_NAME + File.separator +
				officeCd + File.separator +
				HmConst.LM_SYOUKAI_MAIN_IMG_FOLDER_NAME + File.separator ;

			//フォルダ移動
			GrFile.moveDirectory(srcDir, destDir);
			//一時フォルダの削除
			GrFile.del(srcDir);

			//サブ画像
			for(int i=0; i < page.subImgItems.size(); i++) {
				if (!GrStr.isBlank(page.subImgItems.get(page.subImgIndex).getSubImgUrl())) {

		    		//一時フォルダから本番フォルダへHTML画像を移動
		    		//テンポラリフォルダ
		    		srcDir =
		    			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
		    			HmConst.COMPANY_FOLDER_NAME + File.separator +
		    			companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_SYOUKAI_FOLDER_NAME + File.separator +
		    			HmConst.TEMP_FOLDER_NAME + File.separator + page.tempDir + File.separator +
		    			HmConst.LM_SYOUKAI_SUB_IMG_FOLDER_NAME + File.separator ;

		    		//本番フォルダ
		    		destDir =
		    			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
		    			HmConst.COMPANY_FOLDER_NAME + File.separator +
		    			companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_SYOUKAI_FOLDER_NAME + File.separator +
		    			officeCd + File.separator +
		    			HmConst.LM_SYOUKAI_SUB_IMG_FOLDER_NAME + File.separator ;

		    		//フォルダ移動
		    		GrFile.moveDirectory(srcDir, destDir);
		    		//一時フォルダの削除
		    		GrFile.del(srcDir);
				}
			}

			//テンポラリフォルダ
			srcDir =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.COMPANY_FOLDER_NAME + File.separator +
				companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_SYOUKAI_FOLDER_NAME + File.separator +
				HmConst.TEMP_FOLDER_NAME + File.separator + page.tempDir + File.separator;
			//一時フォルダの削除
			GrFile.del(srcDir);

		} else {

			ReservationTextManagementDto reservationTextManagementDto = new ReservationTextManagementDto();

			//会社コード
			reservationTextManagementDto.setCompanyCd(companyCd);
			//店舗コード
			reservationTextManagementDto.setOfficeCd(officeCd);

			//登録ユーザ
			reservationTextManagementDto.setRegUser(haUserId);
	        //登録日付
			reservationTextManagementDto.setRegDate(sysTimestamp);
	        //更新ユーザ
			reservationTextManagementDto.setUpdUser(haUserId);
	        //更新日付
			reservationTextManagementDto.setTimestamp(sysTimestamp);

			//プッシュ通知 予約メール事前通知 true
	    	reservationTextManagementDto.setPushJizenTuuchiFlg(page.pushJizenTuuchiFlg);
	    	//プッシュ通知 お知らせ更新 true
	    	reservationTextManagementDto.setPushOshiraseUpdateFlg(page.pushOshiraseUpdateFlg);
	    	//プッシュ通知 バナー更新 true
	    	reservationTextManagementDto.setPushBanerUpdateFlg(page.pushBanerUpdateFlg);
	        //店舗紹介タイトル
	        reservationTextManagementDto.setSyoukaiTitle(page.syoukaiTitle);
	        //店舗紹介文
	        reservationTextManagementDto.setSyoukaiText(page.syoukaiText);
	        //店舗紹介 定休日
	        reservationTextManagementDto.setSyoukaiTeikilyuubiText(page.syoukaiTeikilyuubiText);
	        //店舗紹介 営業時間
	        reservationTextManagementDto.setSyoukaiEigiyouJikanText(page.syoukaiEigiyouJikanText);
	        //店舗紹介 最寄り駅
	        reservationTextManagementDto.setSyoukaiMoyoriEkiText(page.syoukaiMoyoriEkiText);
	        //店舗紹介 地図
	        reservationTextManagementDto.setSyoukaiMapUrl(page.syoukaiMapUrl);
	        //店舗紹介 アクセス
	        reservationTextManagementDto.setSyoukaiAccessText(page.syoukaiAccessText);
	        //メイン画像 絶対URL
	        reservationTextManagementDto.setSyoukaiMainImgUrl(page.syoukaiMainImgUrl);

	        //サブ画像
			for(int i=0; i < page.subImgItems.size(); i++) {
				switch (i) {
				case 0:
					reservationTextManagementDto.setSyoukaiSubImgUrl1(page.subImgItems.get(i).getSubImgUrl());
					break;
				case 1:
					reservationTextManagementDto.setSyoukaiSubImgUrl2(page.subImgItems.get(i).getSubImgUrl());
					break;
				case 2:
					reservationTextManagementDto.setSyoukaiSubImgUrl3(page.subImgItems.get(i).getSubImgUrl());
					break;
				case 3:
					reservationTextManagementDto.setSyoukaiSubImgUrl4(page.subImgItems.get(i).getSubImgUrl());
					break;
				case 4:
					reservationTextManagementDto.setSyoukaiSubImgUrl5(page.subImgItems.get(i).getSubImgUrl());
					break;
				default:
					break;
				}
				if(page.subImg.equals(String.valueOf(i))){
					reservationTextManagementDto.setSyoukaiEyeCatchingImgUrl(page.subImgItems.get(i).getSubImgUrl());
				}
			}

			//本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
			page.syoukaiMainImgUrl = page.syoukaiMainImgUrl.replace(HmConst.RITCH_TEXT_SLUSH, "/");
			page.syoukaiMainImgUrl = page.syoukaiMainImgUrl.replace("\\", "/");

			//tempフォルダ名がnullならば画像なし、またはテンプレートからの本文生成
			if (!GrStr.isBlank(page.tempDir)) {
	    		//本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
	    		String srcStr = HmConst.TEMP_FOLDER_NAME + "/" + page.tempDir + "/";
	    		String destStr = officeCd + "/";
	    		if (!GrStr.isBlank(page.syoukaiMainImgUrl)) {
	    			reservationTextManagementDto.setSyoukaiMainImgUrl(page.syoukaiMainImgUrl.replace(srcStr, destStr));
	    		}

	    		for(int i=0; i < page.subImgItems.size(); i++) {
    				if (!GrStr.isBlank(page.subImgItems.get(i).getSubImgUrl())) {
						switch (i) {
						case 0:
	        				reservationTextManagementDto.setSyoukaiSubImgUrl1(page.subImgItems.get(i).getSubImgUrl().replace(srcStr, destStr));
						case 1:
	        				reservationTextManagementDto.setSyoukaiSubImgUrl2(page.subImgItems.get(i).getSubImgUrl().replace(srcStr, destStr));
						case 2:
	        				reservationTextManagementDto.setSyoukaiSubImgUrl3(page.subImgItems.get(i).getSubImgUrl().replace(srcStr, destStr));
						case 3:
	        				reservationTextManagementDto.setSyoukaiSubImgUrl4(page.subImgItems.get(i).getSubImgUrl().replace(srcStr, destStr));
						case 4:
	        				reservationTextManagementDto.setSyoukaiSubImgUrl5(page.subImgItems.get(i).getSubImgUrl().replace(srcStr, destStr));
						default:
							break;
						}
    				}
    				if(page.subImg.equals(String.valueOf(i))){
    					reservationTextManagementDto.setSyoukaiEyeCatchingImgUrl(page.subImgItems.get(i).getSubImgUrl().replace(srcStr, destStr));
    				}
	    		}
			}

			//店舗情報を登録
			reservationTextManagementDao.insert(reservationTextManagementDto);

			//一時フォルダから本番フォルダへメイン画像を移動
			//テンポラリフォルダ
			String srcDir =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.COMPANY_FOLDER_NAME + File.separator +
				companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_SYOUKAI_FOLDER_NAME + File.separator +
				HmConst.TEMP_FOLDER_NAME + File.separator + page.tempDir + File.separator +
				HmConst.LM_SYOUKAI_MAIN_IMG_FOLDER_NAME + File.separator ;

			//本番フォルダ
			String destDir =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.COMPANY_FOLDER_NAME + File.separator +
				companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_SYOUKAI_FOLDER_NAME + File.separator +
				reservationTextManagementDto.getOfficeCd() + File.separator +
				HmConst.LM_SYOUKAI_MAIN_IMG_FOLDER_NAME + File.separator ;

			//フォルダ移動
			GrFile.moveDirectory(srcDir, destDir);
			//一時フォルダの削除
			GrFile.del(srcDir);

			//サブ画像
			for(int i=0; i < page.subImgItems.size(); i++) {
				if (!GrStr.isBlank(page.subImgItems.get(page.subImgIndex).getSubImgUrl())) {

		    		//一時フォルダから本番フォルダへHTML画像を移動
		    		//テンポラリフォルダ
		    		srcDir =
		    			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
		    			HmConst.COMPANY_FOLDER_NAME + File.separator +
		    			companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_SYOUKAI_FOLDER_NAME + File.separator +
		    			HmConst.TEMP_FOLDER_NAME + File.separator + page.tempDir + File.separator +
		    			HmConst.LM_SYOUKAI_SUB_IMG_FOLDER_NAME + File.separator ;

		    		//本番フォルダ
		    		destDir =
		    			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
		    			HmConst.COMPANY_FOLDER_NAME + File.separator +
		    			companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_SYOUKAI_FOLDER_NAME + File.separator +
		    			reservationTextManagementDto.getOfficeCd() + File.separator +
		    			HmConst.LM_SYOUKAI_SUB_IMG_FOLDER_NAME + File.separator ;

		    		//フォルダ移動
		    		GrFile.moveDirectory(srcDir, destDir);
		    		//一時フォルダの削除
		    		GrFile.del(srcDir);
				}
			}

			//テンポラリフォルダ
			srcDir =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.COMPANY_FOLDER_NAME + File.separator +
				companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_SYOUKAI_FOLDER_NAME + File.separator +
				HmConst.TEMP_FOLDER_NAME + File.separator + page.tempDir + File.separator;
			//一時フォルダの削除
			GrFile.del(srcDir);
		}

	}

	/**
	 * 会員ページ予約受付フラグがtrueの件数を取得する。
	 *
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public int getCountByKaiinPageReservationFlag(Integer companyCd, Integer officeCd) {
		return reservationTextManagementDao.selectCountByKaiinPageReservationFlag(companyCd, officeCd);
	}
}
