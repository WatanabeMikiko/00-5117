/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.util.UploadedFile;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CHanyouMastDao;
import jp.co.groony.hm.dao.DisKojinKokyakuItemDao;
import jp.co.groony.hm.dao.HirePurchaseDao;
import jp.co.groony.hm.dao.KokyakuKarteImagesDao;
import jp.co.groony.hm.dao.KokyakuMileageDao;
import jp.co.groony.hm.dao.KokyakuRezeptDao;
import jp.co.groony.hm.dao.SalesChargeTicketsDao;
import jp.co.groony.hm.dto.CHanyouMastDto;
import jp.co.groony.hm.dto.DisKojinKokyakuItemDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuKanriGroupLinkDto;
import jp.co.groony.hm.dto.KokyakuKarteImagesDto;
import jp.co.groony.hm.dto.KokyakuMemberRankDto;
import jp.co.groony.hm.dto.KokyakuMileageDto;
import jp.co.groony.hm.dto.KokyakuRezeptDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.PosSystemManageCompanyDto;
import jp.co.groony.hm.logic.DBTablePKColumnValueDto;
import jp.co.groony.hm.logic.DBTablePKDto;
import jp.co.groony.hm.logic.StorageLimitLogic;
import jp.co.groony.hm.logic.TenpoGroupLogic;
import jp.co.groony.util.GrCipher;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 顧客詳細画面（個人）
 * @author matuda
 *
 */
public class Hmma01703Logic extends Hmma017Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 用途別顧客情報表示項目(個人）DAO
	 */
	public DisKojinKokyakuItemDao disKojinKokyakuItemDao;

	/**
	 * 顧客カルテ画像Dao
	 */
	public KokyakuKarteImagesDao kokyakuKarteImagesDao;

	/**
	 * 分割払DAO
	 */
	public HirePurchaseDao hirePurchaseDao;

	/**
	 * 顧客マイレージDAO
	 */
	public KokyakuMileageDao kokyakuMileageDao;

	/**
	 * 汎用マスタ（会社単位）DAO
	 */
	public CHanyouMastDao cHanyouMastDao;

	/**
	 * 容量制限
	 */
	public StorageLimitLogic storageLimitLogic;

	/**
	 * 店舗グループテキスト共通ロジック
	 */
	public TenpoGroupLogic tenpoGroupLogic;

	/**
	 * チャージチケット DAO
	 */
	public SalesChargeTicketsDao salesChargeTicketsDao;

	/**
	 * 顧客 他社レセコン連携 保険情報 DAO
	 */
	public KokyakuRezeptDao kokyakuRezeptDao;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

//	/**
//	 * 顧客項目取得
//	 *
//	 * @return 新規は項目データ初期化 更新はＤＢデータ取得
//	 */
//	public KokyakuDto getKokyakuDspData(final Integer companyCd, final Integer kokyakuCd) {
//
//		return this.kokyakuDao.selectByIdDsp(companyCd, kokyakuCd);
//	}

//	/**
//	 * 用途別顧客情報表示情報取得　未使用予定2008-12-19（権限のみでタブ表示条件設定）
//	 * @param page
//	 */
//	public void getKokyakuItem( final Hmma01703Page page ){
//
//		List<DisKojinKokyakuItemDto> itemLis = this.disKojinKokyakuItemDao.selectByCompanyCd( page.getHansokuUserDto().getCompanyCd() );
//		//表示項目未登録なら共通項目Groonyの項目参照
//		if( 0 == itemLis.size() )itemLis = this.disKojinKokyakuItemDao.selectByCompanyCd( HmConst.GROONY_COMPANY_CD );
//
//		 for(DisKojinKokyakuItemDto itemDto : (List<DisKojinKokyakuItemDto>) itemLis) {
//
//			 if( HmConst.INIT_KOKYAKU_YOUTO_DM.equals(itemDto.getDkoYoutoKbn()) )page.dmDspFlg = true;			//ＤＭ用表示
//			 if( HmConst.INIT_KOKYAKU_YOUTO_MG.equals(itemDto.getDkoYoutoKbn()) )page.mgDspFlg = true;			//メルマガ用表示
//			 if( HmConst.INIT_KOKYAKU_YOUTO_ENQ.equals(itemDto.getDkoYoutoKbn()) )page.ankeitoDspFlg = true;	//アンケート用表示
//			 if( HmConst.INIT_KOKYAKU_YOUTO_PRO.equals(itemDto.getDkoYoutoKbn()) )page.mailProDspFlg = true;//メールＰＲＯ用表示
//			 if( HmConst.INIT_KOKYAKU_YOUTO_URIAGE.equals(itemDto.getDkoYoutoKbn()) )page.salesDspFlg = true;	//売上用表示
//
//		 }
//	}

	/**
	 * 全項目表示設定
	 * @param page
	 */
	public DisKojinKokyakuItemDto itemAllTrue( final Hmma01703Page page ){

		DisKojinKokyakuItemDto itemDto = new DisKojinKokyakuItemDto();

		itemDto.setDkoKokyakuGrp(true);
		itemDto.setDkoRegDate(true);
		itemDto.setDkoTantou(true);
		itemDto.setDkoName(true);
		itemDto.setDkoFurigana(true);
		itemDto.setDkoKeisyo(true);
		itemDto.setDkoSex(true);
		itemDto.setDkoBType(true);
		itemDto.setDkoPostNo(true);
		itemDto.setDkoAdd(true);
		itemDto.setDkoAddress(true);
		itemDto.setDkoBirthday(true);
		itemDto.setDkoTel(true);
		itemDto.setDkoMTel(true);
		itemDto.setDkoFax(true);
		itemDto.setDkoHpUrl(true);
		itemDto.setDkoMailAddress(true);
		itemDto.setDkoKaiinNo(true);
		itemDto.setDkoSyokugyo(true);
		itemDto.setDkoKinmuSakiMei(true);
		itemDto.setDkoBusyo(true);
		itemDto.setDkoYakus(true);
		itemDto.setDkoKinmuSakiAdd(true);
		itemDto.setDkoKinmuSakiTel(true);
		itemDto.setDkoBikou(true);

		return itemDto;

	}

//	/**
//	 * 用途別顧客情報表示情報項目取得
//	 * @param companyCd
//	 * @param dkoYoutoKbn
//	 * @return
//	 */
//	public DisKojinKokyakuItemDto getDipItem( final Integer companyCd, final String dkoYoutoKbn ){
//
//		DisKojinKokyakuItemDto disDto = this.disKojinKokyakuItemDao.selectById(companyCd, dkoYoutoKbn);
//		//表示項目未登録なら共通項目Groonyの項目条件参照
//		if( null == disDto )disDto = this.disKojinKokyakuItemDao.selectById(HmConst.GROONY_COMPANY_CD, dkoYoutoKbn);
//
//		return disDto;
//
//	}

	/**
	 * 用途別顧客情報表示情報項目取得
	 * @param companyCd
	 * @param dkoYoutoKbn
	 * @return
	 */
	public List<String> getKokyakuGropupName(List<KokyakuKanriGroupLinkDto> kkglDtoForUpd, Map kokyakuKanriGroup) {

		List<String> kokyakuGropupNameList = new ArrayList<String>();

        for(KokyakuKanriGroupLinkDto kkglDto : (List<KokyakuKanriGroupLinkDto>) kkglDtoForUpd)
        {
        	kokyakuGropupNameList.add(kokyakuKanriGroup.get(kkglDto.getKokyakuGroupCode()).toString());
        }

		return kokyakuGropupNameList;
	}

	/**
	 * 顧客のポイント取得
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	public Integer getKokyakuPoint(Integer companyCd, Integer kokyakuCd) {
		return this.kokyakuDao.selectKokyakuPoint(companyCd, kokyakuCd);
	}

	/**
	 * メールマガジンリスト件数取得
	 * @param  companyCd	会社コード	[必須]　
	 * @param  kokyakuCd	顧客コード	[任意]　条件解除null
	 * @param  tkbnList		配信先区分	[必須]　
	 */
	public int getMailMagazineLisCnt( Integer companyCd,Integer kokyakuCd, List<String> tkbnList  ){

		return this.mailMagazineDao.selectCntByKokyaku(companyCd, kokyakuCd, tkbnList);

	}

	/**
	 * 売掛金残高取得
	 * @author kakuta
	 *
	 * @param companyCd  会社コード
	 * @param kyaKaiinNo 会員番号
	 * @return
	 */
	public BigDecimal getKyaReceivableTotal(Integer companyCd, String kyaKaiinNo) {
		if (!GrStr.isBlank(kyaKaiinNo)) {
    		return this.hirePurchaseDao.selectTotalByCompanyCdSalKaiinNo(companyCd, kyaKaiinNo);
		} else {
			return null;
		}
	}

	/**
	 * クレジットカード消込使用状態取得
	 * @author t.minamikawa
	 *
	 * @param companyCd  会社コード
	 * @return
	 */
	public boolean getCardReconciliationUse(Integer companyCd) {
		PosSystemManageCompanyDto posSystemManageCompanyDto = this.posSystemManageCompanyDao.selectById(companyCd);
		if (posSystemManageCompanyDto != null && posSystemManageCompanyDto.getCardReconciliationFlag() != null) {
			return posSystemManageCompanyDto.getCardReconciliationFlag();
		} else {
			return false;
		}
	}

	//来店動機コードから来店動機名を取得する
	public String getRaitenDoukiDisp(Integer companyCd, String doukiCd) {
		String str = "";
		if (doukiCd == null) return str;

		CHanyouMastDto dto = this.cHanyouMastDao.selectById(companyCd, HmConst.HCD_RAITEN_CD, doukiCd);
		if (dto != null) {
			str = dto.getItemName();
		}
		return str;
	}

	/**
	 * 顧客カルテ画像を取得する
	 * @param kokyakuCd
	 * @return
	 */
	public List<KokyakuKarteImagesDto> getKokyakuKarteImages(Integer kokyakuCd) {
		List<KokyakuKarteImagesDto> lstTblKarteImage = kokyakuKarteImagesDao.selectListByKokyakuCdSort(kokyakuCd);

		KokyakuKarteImagesDto dtoKarte = null;
		List<KokyakuKarteImagesDto> lstKarteImage = new ArrayList<KokyakuKarteImagesDto>();
		int pos = 0;
		for(int i = 0; i < HmConst.KARTE_IMAGE_MAX_SIZE; i++) {
			if(lstTblKarteImage.size() <= pos) {
				dtoKarte = new KokyakuKarteImagesDto();
				lstKarteImage.add(dtoKarte);
				continue;
			}
			if(lstTblKarteImage.get(pos).getSortNo() == (i + 1)) {
				dtoKarte = lstTblKarteImage.get(pos);
				lstKarteImage.add(dtoKarte);
				pos++;
			} else {
				dtoKarte = new KokyakuKarteImagesDto();
				lstKarteImage.add(dtoKarte);
			}
		}
		return lstKarteImage;
	}

	/**
	 * カルテ画像をアップロードする
	 * @param upFileKarte
	 * @param folderPath
	 * @param filename
	 * @return
	 * @throws Exception
	 */
	public boolean uploadKarteImageFile(
			 final UploadedFile upFileKarte
			,String folderPath
			,String filename) throws Exception {
		if(null == upFileKarte) return false;

		//バリデーション
		this.validateUploadImg(upFileKarte);

		StringBuffer sbPath = new StringBuffer();
		sbPath.append(folderPath);
		sbPath.append(filename);

		//アップロード
		this.hmCommonLogic.uploadFile(upFileKarte, sbPath.toString());
		return true;
	}

	/**
	 * 保存するときのファイル名を取得する
	 * @param filename
	 * @param nIdx
	 * @return
	 */
	public String getSaveFileName(String filename, int nIdx) {
		StringBuffer sbFilename = new StringBuffer();
		Date dtNow = new Date();
		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmssSS");
		int point = filename.lastIndexOf(".");
		sbFilename.append(sdf.format(dtNow));
		sbFilename.append(String.format("%02d", nIdx));
		if (point != -1) {
			sbFilename.append(filename.substring(point));
		}

		return sbFilename.toString();
	}

	/**
	 * カルテ画像を登録する
	 * @param page
	 * @param tempFolderPath
	 * @param imageFolderPath
	 * @throws Exception
	 */
	public void doRegistKarteImage(
			  final Hmma01703Page page
			, String tempFolderPath
			, String imageFolderPath) throws Exception {
//		KokyakuKarteImagesDto dtoImage = null;
//		Integer kokyakuCd = page.kokyakuCd;

//		// 1枚目 ///////////////////////////////////////////////////
//		if(null != page.krtImageNo1) {
//			dtoImage = kokyakuKarteImagesDao.selectByPrimaryKey(kokyakuCd, page.krtImageNo1);
//			// ファイルの削除
//			if(page.delKarteImageFileFlg1) {
//				try {
//					GrFile.del(imageFolderPath + dtoImage.getFileName());
//				} catch (IOException e) {}
//
//				//容量制限ファイルから削除
//				this.delStorageLimit(page.getHansokuUserDto().getCompanyCd(), imageFolderPath + dtoImage.getFileName(), page.getHansokuUserDto());
//			}
//			if(!dtoImage.getImageName().equals(page.karteImageName1)
//					|| page.uplKarteImageFileFlg1) {
//
//				String preFileName = dtoImage.getFileName();
//
//				// カルテ名称が変わっている場合
//				if(!dtoImage.getImageName().equals(page.karteImageName1)) {
//					dtoImage.setImageName(null != page.karteImageName1 ? page.karteImageName1:"001");
//				}
//				// カルテ画像が変わっている場合
//				if(page.uplKarteImageFileFlg1) {
//					dtoImage.setFileName(page.karteImageFileName1);
//				}
//				dtoImage.setUpdDate(GrDate.getSysTimestamp());
//				dtoImage.setUpdUser(page.getHansokuUserDto().getHaUserId());
//				kokyakuKarteImagesDao.update(dtoImage);
//				page.karteImageName1 = dtoImage.getImageName();
//
//				//更新前のファイル削除
//				GrFile.del(imageFolderPath + preFileName);
//
//				if (!GrStr.isBlank(page.karteImageFileName1)) {
//    				//更新前のファイルを容量制限ファイルから削除
//    				this.delStorageLimit(page.getHansokuUserDto().getCompanyCd(), imageFolderPath + preFileName, page.getHansokuUserDto());
//
//    				//容量制限ファイルに追加
//    				this.regStorageLimit(page.getHansokuUserDto().getCompanyCd(),
//    						dtoImage.getKokyakuCd(), dtoImage.getKrtImageNo(),
//    						tempFolderPath, imageFolderPath, page.karteImageFileName1, page.getHansokuUserDto().getHaUserId(), page.getHansokuUserDto());
//				}
//			} else {
//				// データの削除
//				if(page.delKarteImageFileFlg1) {
//					kokyakuKarteImagesDao.delete(dtoImage);
//				}
//			}
//		} else {
//			if(page.uplKarteImageFileFlg1) {
//				// 挿入
//				dtoImage = new KokyakuKarteImagesDto();
//				dtoImage.setKokyakuCd(kokyakuCd);
//				dtoImage.setKrtImageNo(kokyakuKarteImagesDao.selectMaxKrtImageNo(kokyakuCd) + 1);
//				dtoImage.setImageName(null != page.karteImageName1 ? page.karteImageName1:"001");
//				dtoImage.setFileName(page.karteImageFileName1);
//				dtoImage.setSortNo(1);
//				dtoImage.setRegDate(GrDate.getSysTimestamp());
//				dtoImage.setRegUser(page.getHansokuUserDto().getHaUserId());
//				dtoImage.setUpdDate(GrDate.getSysTimestamp());
//				dtoImage.setUpdUser(page.getHansokuUserDto().getHaUserId());
//				dtoImage.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
//				kokyakuKarteImagesDao.insert(dtoImage);
//				page.karteImageName1 = dtoImage.getImageName();
//
//				if (!GrStr.isBlank(page.karteImageFileName1)) {
//
//    				//容量制限ファイルに追加
//    				this.regStorageLimit(page.getHansokuUserDto().getCompanyCd(),
//    						dtoImage.getKokyakuCd(), dtoImage.getKrtImageNo(),
//    						tempFolderPath, imageFolderPath, page.karteImageFileName1, page.getHansokuUserDto().getHaUserId(), page.getHansokuUserDto());
//				}
//
//			}
//		}
//		if(page.uplKarteImageFileFlg1) {
//			try {
//				GrFile.moveFile(tempFolderPath + page.karteImageFileName1, imageFolderPath + page.karteImageFileName1);
//			} catch (IOException e) {}
//		}
//
//		// 2枚目 ///////////////////////////////////////////////////
//		if(null != page.krtImageNo2) {
//			dtoImage = kokyakuKarteImagesDao.selectByPrimaryKey(kokyakuCd, page.krtImageNo2);
//			// ファイルの削除
//			if(page.delKarteImageFileFlg2) {
//				try {
//					GrFile.del(imageFolderPath + dtoImage.getFileName());
//				} catch (IOException e) {}
//
//				//容量制限ファイルから削除
//				this.delStorageLimit(page.getHansokuUserDto().getCompanyCd(), imageFolderPath + dtoImage.getFileName(), page.getHansokuUserDto());
//			}
//			if(!dtoImage.getImageName().equals(page.karteImageName2)
//					|| page.uplKarteImageFileFlg2) {
//
//				String preFileName = dtoImage.getFileName();
//
//				// カルテ名称が変わっている場合
//				if(!dtoImage.getImageName().equals(page.karteImageName2)) {
//					dtoImage.setImageName(null != page.karteImageName2 ? page.karteImageName2:"002");
//				}
//				// カルテ画像が変わっている場合
//				if(page.uplKarteImageFileFlg2) {
//					dtoImage.setFileName(page.karteImageFileName2);
//				}
//				dtoImage.setUpdDate(GrDate.getSysTimestamp());
//				dtoImage.setUpdUser(page.getHansokuUserDto().getHaUserId());
//				kokyakuKarteImagesDao.update(dtoImage);
//				page.karteImageName2 = dtoImage.getImageName();
//
//				//更新前のファイル削除
//				GrFile.del(imageFolderPath + preFileName);
//
//				if (!GrStr.isBlank(page.karteImageFileName2)) {
//    				//更新前のファイルを容量制限ファイルから削除
//    				this.delStorageLimit(page.getHansokuUserDto().getCompanyCd(), imageFolderPath + preFileName, page.getHansokuUserDto());
//
//    				//容量制限ファイルに追加
//    				this.regStorageLimit(page.getHansokuUserDto().getCompanyCd(),
//    						dtoImage.getKokyakuCd(), dtoImage.getKrtImageNo(),
//    						tempFolderPath, imageFolderPath, page.karteImageFileName2, page.getHansokuUserDto().getHaUserId(), page.getHansokuUserDto());
//				}
//			} else {
//				// データの削除
//				if(page.delKarteImageFileFlg2) {
//					kokyakuKarteImagesDao.delete(dtoImage);
//				}
//			}
//		} else {
//			if(page.uplKarteImageFileFlg2) {
//				// 挿入
//				dtoImage = new KokyakuKarteImagesDto();
//				dtoImage.setKokyakuCd(kokyakuCd);
//				dtoImage.setKrtImageNo(kokyakuKarteImagesDao.selectMaxKrtImageNo(kokyakuCd) + 2);
//				dtoImage.setImageName(null != page.karteImageName2 ? page.karteImageName2:"002");
//				dtoImage.setFileName(page.karteImageFileName2);
//				dtoImage.setSortNo(2);
//				dtoImage.setRegDate(GrDate.getSysTimestamp());
//				dtoImage.setRegUser(page.getHansokuUserDto().getHaUserId());
//				dtoImage.setUpdDate(GrDate.getSysTimestamp());
//				dtoImage.setUpdUser(page.getHansokuUserDto().getHaUserId());
//				dtoImage.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
//				kokyakuKarteImagesDao.insert(dtoImage);
//				page.karteImageName2 = dtoImage.getImageName();
//
//				if (!GrStr.isBlank(page.karteImageFileName2)) {
//
//    				//容量制限ファイルに追加
//    				this.regStorageLimit(page.getHansokuUserDto().getCompanyCd(),
//    						dtoImage.getKokyakuCd(), dtoImage.getKrtImageNo(),
//    						tempFolderPath, imageFolderPath, page.karteImageFileName2, page.getHansokuUserDto().getHaUserId(), page.getHansokuUserDto());
//				}
//			}
//		}
//		if(page.uplKarteImageFileFlg2) {
//			try {
//				GrFile.moveFile(tempFolderPath + page.karteImageFileName2, imageFolderPath + page.karteImageFileName2);
//			} catch (IOException e) {}
//		}
//
//		// 3枚目 ///////////////////////////////////////////////////
//		if(null != page.krtImageNo3) {
//			dtoImage = kokyakuKarteImagesDao.selectByPrimaryKey(kokyakuCd, page.krtImageNo3);
//			// ファイルの削除
//			if(page.delKarteImageFileFlg3) {
//				try {
//					GrFile.del(imageFolderPath + dtoImage.getFileName());
//				} catch (IOException e) {}
//
//				//容量制限ファイルから削除
//				this.delStorageLimit(page.getHansokuUserDto().getCompanyCd(), imageFolderPath + dtoImage.getFileName(), page.getHansokuUserDto());
//			}
//			if(!dtoImage.getImageName().equals(page.karteImageName3)
//					|| page.uplKarteImageFileFlg3) {
//
//				String preFileName = dtoImage.getFileName();
//
//				// カルテ名称が変わっている場合
//				if(!dtoImage.getImageName().equals(page.karteImageName3)) {
//					dtoImage.setImageName(null != page.karteImageName3 ? page.karteImageName3:"003");
//				}
//				// カルテ画像が変わっている場合
//				if(page.uplKarteImageFileFlg3) {
//					dtoImage.setFileName(page.karteImageFileName3);
//				}
//				dtoImage.setUpdDate(GrDate.getSysTimestamp());
//				dtoImage.setUpdUser(page.getHansokuUserDto().getHaUserId());
//				kokyakuKarteImagesDao.update(dtoImage);
//				page.karteImageName3 = dtoImage.getImageName();
//
//				//更新前のファイル削除
//				GrFile.del(imageFolderPath + preFileName);
//
//				if (!GrStr.isBlank(page.karteImageFileName3)) {
//    				//更新前のファイルを容量制限ファイルから削除
//    				this.delStorageLimit(page.getHansokuUserDto().getCompanyCd(), imageFolderPath + preFileName, page.getHansokuUserDto());
//
//    				//容量制限ファイルに追加
//    				this.regStorageLimit(page.getHansokuUserDto().getCompanyCd(),
//    						dtoImage.getKokyakuCd(), dtoImage.getKrtImageNo(),
//    						tempFolderPath, imageFolderPath, page.karteImageFileName3, page.getHansokuUserDto().getHaUserId(), page.getHansokuUserDto());
//				}
//			} else {
//				// データの削除
//				if(page.delKarteImageFileFlg3) {
//					kokyakuKarteImagesDao.delete(dtoImage);
//				}
//			}
//		} else {
//			if(page.uplKarteImageFileFlg3) {
//				// 挿入
//				dtoImage = new KokyakuKarteImagesDto();
//				dtoImage.setKokyakuCd(kokyakuCd);
//				dtoImage.setKrtImageNo(kokyakuKarteImagesDao.selectMaxKrtImageNo(kokyakuCd) + 3);
//				dtoImage.setImageName(null != page.karteImageName3 ? page.karteImageName3:"003");
//				dtoImage.setFileName(page.karteImageFileName3);
//				dtoImage.setSortNo(3);
//				dtoImage.setRegDate(GrDate.getSysTimestamp());
//				dtoImage.setRegUser(page.getHansokuUserDto().getHaUserId());
//				dtoImage.setUpdDate(GrDate.getSysTimestamp());
//				dtoImage.setUpdUser(page.getHansokuUserDto().getHaUserId());
//				dtoImage.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
//				kokyakuKarteImagesDao.insert(dtoImage);
//				page.karteImageName3 = dtoImage.getImageName();
//
//				if (!GrStr.isBlank(page.karteImageFileName3)) {
//
//    				//容量制限ファイルに追加
//    				this.regStorageLimit(page.getHansokuUserDto().getCompanyCd(),
//    						dtoImage.getKokyakuCd(), dtoImage.getKrtImageNo(),
//    						tempFolderPath, imageFolderPath, page.karteImageFileName3, page.getHansokuUserDto().getHaUserId(), page.getHansokuUserDto());
//				}
//			}
//		}
//		if(page.uplKarteImageFileFlg3) {
//			try {
//				GrFile.moveFile(tempFolderPath + page.karteImageFileName3, imageFolderPath + page.karteImageFileName3);
//			} catch (IOException e) {}
//		}

		// 1枚目 ///////////////////////////////////////////////////
		page.karteImageName1 = setKokyakuKarteImages(page.kokyakuCd, imageFolderPath, tempFolderPath,
				page.krtImageNo1, 1, page.karteImageName1, "001", page.karteImageFileName1,
				page.uplKarteImageFileFlg1, page.delKarteImageFileFlg1, page.getHansokuUserDto());

		// 2枚目 ////////////////////////////////////////page.kokyakuCd//////////
		page.karteImageName2 = setKokyakuKarteImages(page.kokyakuCd, imageFolderPath, tempFolderPath,
				page.krtImageNo2, 2, page.karteImageName2, "002", page.karteImageFileName2,
				page.uplKarteImageFileFlg2, page.delKarteImageFileFlg2, page.getHansokuUserDto());

		// 3枚目 ///////////////////////////////////////////////////
		page.karteImageName3 = setKokyakuKarteImages(page.kokyakuCd, imageFolderPath, tempFolderPath,
				page.krtImageNo3, 3, page.karteImageName3, "003", page.karteImageFileName3,
				page.uplKarteImageFileFlg3, page.delKarteImageFileFlg3, page.getHansokuUserDto());

		// 4枚目 ///////////////////////////////////////////////////
		page.karteImageName4 = setKokyakuKarteImages(page.kokyakuCd, imageFolderPath, tempFolderPath,
				page.krtImageNo4, 4, page.karteImageName4, "004", page.karteImageFileName4,
				page.uplKarteImageFileFlg4, page.delKarteImageFileFlg4, page.getHansokuUserDto());

		// 5枚目 ///////////////////////////////////////////////////
		page.karteImageName5 = setKokyakuKarteImages(page.kokyakuCd, imageFolderPath, tempFolderPath,
				page.krtImageNo5, 5, page.karteImageName5, "005", page.karteImageFileName5,
				page.uplKarteImageFileFlg5, page.delKarteImageFileFlg5, page.getHansokuUserDto());

		// 6枚目 ///////////////////////////////////////////////////
		page.karteImageName6 = setKokyakuKarteImages(page.kokyakuCd, imageFolderPath, tempFolderPath,
				page.krtImageNo6, 6, page.karteImageName6, "006", page.karteImageFileName6,
				page.uplKarteImageFileFlg6, page.delKarteImageFileFlg6, page.getHansokuUserDto());
	}

	/***
	 * カルテ画像登録
	 *
	 * @param kokyakuCd			顧客コード
	 * @param imageFolderPath		カルテ画像フォルダのパス
	 * @param tempFolderPath		カルテ画像フォルダの作業パス
	 * @param krtImageNo			顧客カルテ画像番号
	 * @param krtImageNoBlank		顧客カルテ画像番号ダミー
	 * @param karteImageName		顧客カルテ画像名
	 * @param karteImageNameBlank	顧客カルテ画像名ダミー
	 * @param karteImageFileName	顧客カルテ画像ファイル名
	 * @param uplKarteImageFileFlg	顧客カルテ画像アップロードフラグ
	 * @param delKarteImageFileFlg	顧客カルテ画像削除フラグ6
	 * @param hansokuUserDto		販売促進ユーザDTO
	 *
	 * @return 顧客カルテ画像名
	 * @throws Exception
	 */
	private String setKokyakuKarteImages(
			Integer kokyakuCd,
			String imageFolderPath,
			String tempFolderPath,
			Integer krtImageNo,
			Integer krtImageNoBlank,
			String karteImageName,
			String karteImageNameBlank,
			String karteImageFileName,
			boolean uplKarteImageFileFlg,
			boolean delKarteImageFileFlg,
			HansokuUserDto hansokuUserDto
		) throws Exception {

		KokyakuKarteImagesDto dtoImage = null;
		if(null != krtImageNo) {
			dtoImage = kokyakuKarteImagesDao.selectByPrimaryKey(kokyakuCd, krtImageNo);
		}
		if(null != dtoImage) {
			// ファイルの削除
			if(delKarteImageFileFlg) {
				try {
					GrFile.del(imageFolderPath + dtoImage.getFileName());
				} catch (IOException e) {}

				//容量制限ファイルから削除
				this.delStorageLimit(hansokuUserDto.getCompanyCd(), imageFolderPath + dtoImage.getFileName(), hansokuUserDto);

				// データの削除
				kokyakuKarteImagesDao.delete(dtoImage);

			} else if(uplKarteImageFileFlg) {
				String preFileName = dtoImage.getFileName();

				// カルテ名称が変わっている場合
				if(!dtoImage.getImageName().equals(karteImageName)) {
					dtoImage.setImageName(null != karteImageName ? karteImageName:karteImageNameBlank);
				}
				// カルテ画像が変わっている場合
				if(uplKarteImageFileFlg) {
					dtoImage.setFileName(karteImageFileName);
				}
				dtoImage.setUpdDate(GrDate.getSysTimestamp());
				dtoImage.setUpdUser(hansokuUserDto.getHaUserId());
				kokyakuKarteImagesDao.update(dtoImage);
				karteImageName = dtoImage.getImageName();

				//更新前のファイル削除
				GrFile.del(imageFolderPath + preFileName);

				if (!GrStr.isBlank(karteImageFileName)) {
    				//更新前のファイルを容量制限ファイルから削除
    				this.delStorageLimit(hansokuUserDto.getCompanyCd(), imageFolderPath + preFileName, hansokuUserDto);

    				//容量制限ファイルに追加
    				this.regStorageLimit(hansokuUserDto.getCompanyCd(),
    						dtoImage.getKokyakuCd(), dtoImage.getKrtImageNo(),
    						tempFolderPath, imageFolderPath, karteImageFileName, hansokuUserDto.getHaUserId(), hansokuUserDto);
				}
			} else if(!dtoImage.getImageName().equals(karteImageName)) {
				// カルテ名称が変わっている場合
				dtoImage.setImageName(null != karteImageName ? karteImageName:karteImageNameBlank);
				dtoImage.setUpdDate(GrDate.getSysTimestamp());
				dtoImage.setUpdUser(hansokuUserDto.getHaUserId());
				kokyakuKarteImagesDao.update(dtoImage);
			}
		} else {
			if(uplKarteImageFileFlg) {
				//表示順重複チェック
				if(this.kokyakuKarteImagesDao.isExistsSortNo(kokyakuCd, krtImageNoBlank)) {
					//表示順が既に存在する場合はエラーにする
					throw new SRuntimeException("Wapp0001");
				}
				// 挿入
				dtoImage = new KokyakuKarteImagesDto();
				dtoImage.setKokyakuCd(kokyakuCd);
				dtoImage.setKrtImageNo(kokyakuKarteImagesDao.selectMaxKrtImageNo(kokyakuCd) + 1);
				dtoImage.setImageName(null != karteImageName ? karteImageName:karteImageNameBlank);
				dtoImage.setFileName(karteImageFileName);
				dtoImage.setSortNo(krtImageNoBlank);
				dtoImage.setRegDate(GrDate.getSysTimestamp());
				dtoImage.setRegUser(hansokuUserDto.getHaUserId());
				dtoImage.setUpdDate(GrDate.getSysTimestamp());
				dtoImage.setUpdUser(hansokuUserDto.getHaUserId());
				dtoImage.setCompanyCd(hansokuUserDto.getCompanyCd());
				kokyakuKarteImagesDao.insert(dtoImage);
				karteImageName = dtoImage.getImageName();

				if (!GrStr.isBlank(karteImageFileName)) {

    				//容量制限ファイルに追加
    				this.regStorageLimit(hansokuUserDto.getCompanyCd(),
    						dtoImage.getKokyakuCd(), dtoImage.getKrtImageNo(),
    						tempFolderPath, imageFolderPath, karteImageFileName, hansokuUserDto.getHaUserId(), hansokuUserDto);
				}
			}
		}
		if(uplKarteImageFileFlg) {
			try {
				GrFile.moveFile(tempFolderPath + karteImageFileName, imageFolderPath + karteImageFileName);
			} catch (IOException e) {}
		}
		return karteImageName;
	}

	/**
	 * アップロード画像ファイルのヴァリデーション
	 * @param page
	 * @throws SRuntimeException
	 */
	private void validateUploadImg(final UploadedFile uploadedFile)
	throws SRuntimeException{

		if(null != uploadedFile){
			String upfileName = GrFile.getFileName(uploadedFile.getName());
			//アップロードファイル名チェック
//			if(GrFile.invalidName(upfileName)){
//	    		Object[] args = { upfileName };
//	    		throw new SRuntimeException("Wapp0003", args);
//			}
			//アップロードファイル種別チェック
			if(!GrFile.isImageFile(upfileName, false)){
	    		Object[] args = { upfileName };
	    		throw new SRuntimeException("Wapp0004", args);
			}

			// 容量オーバーのときエラー
			String upLoadMaxSize = this.hmCommonLogic.getParam(HmConst.KARTE_IMAGE_BYTE_SIZE).getParamValue();	// アップロード最大値
			// 容量判断
			if(uploadedFile.getSize() >= Integer .parseInt(upLoadMaxSize)) {
				String sSize = String.valueOf((Integer .parseInt(upLoadMaxSize) / 1000)) ;
				Object[] args = {sSize};
				throw new SRuntimeException("Eapp0044", args);
			}
		}
	}

	/**
	 * 顧客マイレージリストの取得
	 */
	public List<KokyakuMileageDto> getKmMileageItems(final Hmma01703Page page, int dispCntFrom, int dispCnt) {

		return kokyakuMileageDao.selectListByKokyakuCd(page.getHansokuUserDto()
				.getCompanyCd(), page.kokyakuCd, HmConst.SORT_STMG_OFFICE_NAME_ASC, dispCntFrom, dispCnt);
	}

	/**
	 * 容量制限ファイルから削除
	 *
	 * @param companyCd
	 * @param fpath
	 * @throws Exception
	 */
	private void delStorageLimit(Integer companyCd, String fpath, HansokuUserDto hansokuUserDto) throws Exception {

		//hm_dataから開始してファイル名で終了するパス
		fpath = fpath.substring(fpath.indexOf("hm_data"), fpath.length());
		//容量制限ファイルから削除
		this.storageLimitLogic.delFile(companyCd, fpath, hansokuUserDto);
	}

	/**
	 * 容量制限ファイルに追加
	 * @throws Exception
	 */
	private void regStorageLimit(Integer companyCd, Integer kokyakuCd, Integer krtImageNo,
			String tempFolderPath, String imageFolderPath, String karteImageFileName, String haUserId, HansokuUserDto hansokuUserDto) throws Exception {

		//ファイル関連データ
		DBTablePKDto dBTablePKDto = new DBTablePKDto();
		dBTablePKDto.setTableName("kokyaku_karte_images");
		List<DBTablePKColumnValueDto> dBTablePKColumnValueDtoList = new ArrayList<DBTablePKColumnValueDto>();

		DBTablePKColumnValueDto dBTablePKColumnValueDto = new DBTablePKColumnValueDto();
		dBTablePKColumnValueDto.setColumnName("kokyaku_cd");
		dBTablePKColumnValueDto.setColumnValue(kokyakuCd.toString());
		dBTablePKColumnValueDto.setColumnType(DBTablePKColumnValueDto.TypeOfColumn.Integer);
		dBTablePKColumnValueDtoList.add(dBTablePKColumnValueDto);

		dBTablePKColumnValueDto = new DBTablePKColumnValueDto();
		dBTablePKColumnValueDto.setColumnName("krt_image_no");
		dBTablePKColumnValueDto.setColumnValue(krtImageNo.toString());
		dBTablePKColumnValueDto.setColumnType(DBTablePKColumnValueDto.TypeOfColumn.Integer);
		dBTablePKColumnValueDtoList.add(dBTablePKColumnValueDto);

		dBTablePKDto.setdBTablePKColumnValueDtoList(dBTablePKColumnValueDtoList);

		List<DBTablePKDto> dBTablePKDtoList = new ArrayList<DBTablePKDto>();
		dBTablePKDtoList.add(dBTablePKDto);

		//ファイルサイズ
		long fsize = GrFile.fileSize(tempFolderPath + karteImageFileName);
		//ファイルパス
		String fpath = imageFolderPath + karteImageFileName;
		fpath = fpath.substring(fpath.indexOf("hm_data"), fpath.length());
		//容量制限ファイルに追加
		//（ファイルと店舗の紐付けが無いので店舗コードはnullにした）
		this.storageLimitLogic.regFile(companyCd, null, kokyakuCd, HmConst.HCD_FILE_TYPE_2, fpath, fsize, dBTablePKDtoList, haUserId, hansokuUserDto);
	}

	/**
	 * コースチケットに対する件数を取得
	 * @param companyCd
	 * @param kaiinNo
	 * @return
	 */
	public int getSalesCancelCourseTicketsCount(Integer companyCd, String kaiinNo) {

		return this.salesCourseTicketsDetailsDao.selectUseTicketCount(companyCd, kaiinNo);
	}

	/**
	 * チャージチケットの利用件数を取得
	 * @param companyCd
	 * @param kaiinNo
	 * @return
	 */
	public int getChargeTicketsCount(Integer companyCd, String kaiinNo) {return this.salesChargeTicketsDao.countTickets(companyCd, kaiinNo, false, false);}

	/**
	 * セルフ属性登録の店舗を取得する
	 * @param hansokuUserDto
	 * @param kokyakuDto
	 * @return
	 */
	public OfficeDto getSelfRegistrationOffice(HansokuUserDto hansokuUserDto, KokyakuDto kokyakuDto){

		if(hansokuUserDto == null || kokyakuDto == null) return null;

		//顧客の所属店舗一覧を取得
		List<OfficeDto> officeList = null;
		if(this.isKokyakuOfficeSearchFlag(hansokuUserDto.getCompanyCd())){
			//所属店舗利用有りの場合、その所属店舗
			officeList = this.officeDao.selectByKomKokyakuCd(hansokuUserDto.getCompanyCd(), kokyakuDto.getKokyakuCd());
		}else{
			//所属店舗利用無しの場合全店舗
			officeList = this.officeDao.selectByCoCd(hansokuUserDto.getCompanyCd());
		}
		//店舗が1件の場合、その店舗
		if(officeList != null && officeList.size() == 1){
			return officeList.get(0);
		}

		//ユーザが単独店舗の時その店舗
		if(HmConst.TENPO_GROUP_KBN_ONE.equals(hansokuUserDto.getTenpoGroupKbn())){
			Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(hansokuUserDto.getTenpoGroupNo());
			if(officeCd != null && officeCd != 0)return this.officeDao.selectByofficeCd(officeCd);
		}

		return this.officeDao.selectSelfRegistrationOffice(hansokuUserDto.getCompanyCd(), hansokuUserDto.getTenpoGroupNo(), kokyakuDto.getKyaKaiinNo());
	}

	/**
	 * 会員ランクの取得
	 *
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	public KokyakuMemberRankDto getKokyakuMemberRankDto(Integer companyCd, Integer kokyakuCd) {
		return this.kokyakuMemberRankDao.selectByKeyNoDelete(companyCd, kokyakuCd);
	}

	/**
	 * 顧客 他社レセコン連携 保険情報
	 * @param companyCd
	 * @param kokyakuCd
	 * @param outsideRezeptCd
	 * @return
	 * @throws NoSuchPaddingException
	 * @throws NoSuchAlgorithmException
	 * @throws UnsupportedEncodingException
	 * @throws BadPaddingException
	 * @throws IllegalBlockSizeException
	 * @throws InvalidKeyException
	 */
	public KokyakuRezeptDto getKokyakuRezeptDto(Integer companyCd, Integer kokyakuCd, String outsideRezeptCd) throws NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, IllegalBlockSizeException, BadPaddingException, UnsupportedEncodingException {

		KokyakuRezeptDto kokyakuRezeptDto = this.kokyakuRezeptDao.selectByKokyakuCd(companyCd, kokyakuCd);
		if (kokyakuRezeptDto != null) {

			//記号・番号の暗号化キー
			GrCipher grCipher = null;;
			if (!GrStr.isBlank(kokyakuRezeptDto.getInsSymbol()) || !GrStr.isBlank(kokyakuRezeptDto.getInsNumber())) {
				HanyouMastDto hanyouMastDto = this.hanyouMastDao.selectByPKey(HmConst.HCD_OUTSIDE_REZEPT_ENCRYPT_KEY, outsideRezeptCd);
				if (hanyouMastDto != null && !GrStr.isBlank(hanyouMastDto.getItemName())) {
					grCipher = new GrCipher(hanyouMastDto.getItemName());

					//記号（暗号化した値で保存される）
					if (!GrStr.isBlank(kokyakuRezeptDto.getInsSymbol())) {
						kokyakuRezeptDto.setInsSymbol(grCipher.decryptHexString(kokyakuRezeptDto.getInsSymbol()));
					}
					//番号（暗号化した値で保存される）
					if (!GrStr.isBlank(kokyakuRezeptDto.getInsNumber())) {
						kokyakuRezeptDto.setInsNumber(grCipher.decryptHexString(kokyakuRezeptDto.getInsNumber()));
					}
				}
			}
		}

		return kokyakuRezeptDto;

	}
}
