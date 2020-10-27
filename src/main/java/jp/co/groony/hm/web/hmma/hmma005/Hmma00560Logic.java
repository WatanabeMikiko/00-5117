/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma005;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.MailSenderDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.ReservationOshiraseCategoryMstDao;
import jp.co.groony.hm.dao.StepMailGoodsRankDao;
import jp.co.groony.hm.dao.StepOshiraseCategoryDao;
import jp.co.groony.hm.dao.StepSendMailMagazineDao;
import jp.co.groony.hm.dao.TenpoGroupDao;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.MailSenderDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.ReservationOshiraseCategoryMstDto;
import jp.co.groony.hm.dto.StepMailGoodsRankDto;
import jp.co.groony.hm.dto.StepOshiraseCategoryDto;
import jp.co.groony.hm.dto.StepSendMailMagazineDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;


/**
 * ステップメール作成画面
 *
 * @author ikemoto
 *
 */

public class Hmma00560Logic extends Hmma005Logic {

	/**
	 * ステップメールTBL DAO
	 */
	public StepSendMailMagazineDao stepSendMailMagazineDao;

	/**
	 * 共通メールの送信元TBL DAO
	 */
	public MailSenderDao mailSenderDao;

	/**
	 * 商品TBL DAO
	 */
	public GoodsDao goodsDao;

	/**
	 * ステップメール特定商品の優先順位TBL DAO
	 */
	public StepMailGoodsRankDao stepMailGoodsRankDao;

	/**
	 * 店舗グループTBL DAO
	 */
	public TenpoGroupDao tenpoGroupDao;

	/**
	 * 店舗TBL DAO
	 */
	public OfficeDao officeDao;

	/**
	 * 販売促進アプリユーザ
	 */
	public HansokuUserDao hansokuUserDao;

	/**
	 * カテゴリマスタ
	 */
	public ReservationOshiraseCategoryMstDao reservationOshiraseCategoryMstDao;

	/**
	 * ステップメール LiveMembersお知らせのカテゴリー DAO
	 */
	public StepOshiraseCategoryDao stepOshiraseCategoryDao;

	/**
	 * ステップメール登録
	 * @return 配信メルマガNo
	 * @throws IOException
	 */
	public int registSendMailMagazine(final Hmma00560Page page) throws IOException{

		StepSendMailMagazineDto stepSendMailMagazineDto = new StepSendMailMagazineDto();

		//会社コード
    	stepSendMailMagazineDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
    	//店舗コード
    	stepSendMailMagazineDto.setOfficeCd(page.stmgOfficeCd);
    	//ステップ項目
    	stepSendMailMagazineDto.setStmgStepItemCd(page.stmgStepItemCd);
    	//配信メルマガタイトル（Subject）
    	stepSendMailMagazineDto.setStmgTitle(page.smgTitle);
    	//配信メルマガ本文
    	stepSendMailMagazineDto.setStmgText(page.smgText);
    	//添付ファイル有無
		if (page.attachFileNameItems != null && page.attachFileNameItems.size() > 0) {
        	stepSendMailMagazineDto.setStmgImage(true);
		} else {
        	stepSendMailMagazineDto.setStmgImage(false);
		}
    	//配信メルマガフッター
    	stepSendMailMagazineDto.setStmgFooter(page.smgFooter);
    	//配信条件日数（何日後）
    	stepSendMailMagazineDto.setStmgStepDay(page.stmgStepDay);
    	//配信日
    	stepSendMailMagazineDto.setStmgSendDatetime(null);
    	//配信ステータス
    	stepSendMailMagazineDto.setStmgSendStatus(HmConst.SMG_SEND_STATUS_EXPECTED);
    	//配信済み件数
    	stepSendMailMagazineDto.setStmgSendCnt(0);
    	//配信エラー件数
    	stepSendMailMagazineDto.setStmgSendErrcnt(0);
    	//メールマガジンテンプレート番号
    	stepSendMailMagazineDto.setMmtNo(page.mgtNoPd);
    	//登録ユーザ
    	stepSendMailMagazineDto.setRegUser(page.getHansokuUserDto().getHaUserId());
    	//登録日付
    	stepSendMailMagazineDto.setRegDate(GrDate.getSysTimestamp());
    	//更新ユーザ
    	stepSendMailMagazineDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
    	//更新日付
    	stepSendMailMagazineDto.setTimestamp(GrDate.getSysTimestamp());
    	//配信元メールアドレス
    	stepSendMailMagazineDto.setMgFromMadd(page.mgFromMadd);
    	//配信元名
    	stepSendMailMagazineDto.setMgFromName(page.mgFromName);
    	//メール形式（1:テキスト、2：html）
    	stepSendMailMagazineDto.setStmgTextFormat(page.smgTxtFormat);
    	//特定商品コード
    	if (HmConst.STEP_MAIL_GOODS.equals(page.stmgStepItemCd)) {

    		stepSendMailMagazineDto.setStmgGoodsId(page.goodsId4Param);
    	} else {

    		stepSendMailMagazineDto.setStmgGoodsId(null);
    	}

    	stepSendMailMagazineDto.setStmgDelflg(false);

		stepSendMailMagazineDto.setStmgMailFlag(true);

    	this.stepSendMailMagazineDao.insert(stepSendMailMagazineDto);

    	//特定商品の優先順
    	if (HmConst.STEP_MAIL_GOODS.equals(page.stmgStepItemCd)) {

    		if (page.stepMailGoodsRankItems != null) {

    			//追加した商品の登録日付を設定
		        for(StepMailGoodsRankDto stepMailGoodsRankDto : page.stepMailGoodsRankItems){
		        	if (GrStr.isBlank(stepMailGoodsRankDto.getRegUser())) {
                    	stepMailGoodsRankDto.setRegUser(page.getHansokuUserDto().getHaUserId());
                    	stepMailGoodsRankDto.setRegDate(GrDate.getSysTimestamp());
                    	stepMailGoodsRankDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
                    	stepMailGoodsRankDto.setTimestamp(GrDate.getSysTimestamp());
		        	}
		        }

        		this.stepMailGoodsRankDao.deleteByOfficeCd(page.getHansokuUserDto().getCompanyCd(), page.stmgOfficeCd);
        		this.stepMailGoodsRankDao.insertBatch(page.stepMailGoodsRankItems);
    		}
    	}


		//配信メルマガ番号取得
		Integer currentSmgNo = this.stepSendMailMagazineDao.getCurrvalStmgNoSeq();

		//添付画像があれば、配信メルマガ添付画像テンポラリフォルダから配信メルマガ添付画像フォルダにコピーする
		if (page.attachFileNameItems != null && page.attachFileNameItems.size() > 0) {
			this.copySmgTmpImage2SmgStepMail(currentSmgNo, page.getHansokuUserDto());
		}

		//送信元アドレスを履歴テーブルに保存する
		//入力項目と一致するデータがなければ登録
		List<MailSenderDto> senderList = mailSenderDao.selectByAddressAndName(
				page.getHansokuUserDto().getCompanyCd(), page.mgFromMadd, page.mgFromName);
		if (senderList == null || senderList.size() == 0) {
			MailSenderDto senderDto = new MailSenderDto();
			senderDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
			senderDto.setMsMailAddress(page.mgFromMadd);
			senderDto.setMsSenderName(page.mgFromName);
			senderDto.setRegDate(GrDate.getSysTimestamp());
			senderDto.setRegUser(page.getHansokuUserDto().getHaUserId());
			senderDto.setTimestamp(GrDate.getSysTimestamp());
			senderDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
			mailSenderDao.insert(senderDto);
		}

		return currentSmgNo;
	}

	/**
	 * 配信メルマガ情報更新
	 * @throws IOException
	 */
	public void updSendMailMagazine(final Hmma00560Page page) throws IOException{

		this.stepSendMailMagazineDao.updateTextAndFooter(page.getHansokuUserDto().getCompanyCd(), page.smgMgNo, page.smgText, page.smgFooter);

	}

	/**
	 * メール使用画像の一時フォルダを正規フォルダに移動する
	 * @throws IOException、SRuntimeException
	 */
	public void moveSmgtmp(final Hmma00560Page page) throws IOException{

		//テンポラリフォルダ再作成
		String srcDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			page.getHansokuUserDto().getCompanyCd() + File.separator + HmConst.SMG_STEP_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + page.smgTempDir + File.separator +
			HmConst.MG_HTML_IMG_FOLDER_NAME + File.separator;

		//メルマガフォルダ
		String destDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			page.getHansokuUserDto().getCompanyCd() + File.separator + HmConst.SMG_STEP_FOLDER_NAME + File.separator +
			page.smgMgNo + File.separator +
			HmConst.MG_HTML_IMG_FOLDER_NAME + File.separator;

		//フォルダ移動
		GrFile.moveDirectory(srcDir, destDir);
		//一時フォルダの削除
		GrFile.del(srcDir);

	}

	/**
	 * 特定商品の取得
	 *
	 * @param companyCd
	 * @param goodsId
	 * @return
	 */
	public GoodsDto getGoodsDto(final Integer companyCd, final String goodsId) {

		return this.goodsDao.selectByGoodsId(companyCd, goodsId);

	}

	/**
	 * 店舗グループの取得
	 *
	 * @param tenpoGroupNo
	 * @return
	 */
	public TenpoGroupDto selectTenpoGroupById(Integer tenpoGroupNo) {

		return tenpoGroupDao.selectById(tenpoGroupNo);
	}

	/**
	 * 店舗の取得
	 *
	 * @param officeCd
	 * @return
	 */
	public OfficeDto getOfficeDto(Integer officeCd) {

		return this.officeDao.selectById(officeCd);
	}

	/**
	 * 店舗取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public OfficeDto getOfficeDto2(Integer companyCd, Integer officeCd) {
		return this.officeDao.selectByCompanyCdOfficeCd(companyCd, officeCd);
	}

	/**
	 * スタッフ取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public HansokuUserDto getHansokuUserDto(Integer companyCd, String haUserId) {
		return this.hansokuUserDao.selectById(companyCd, haUserId);
	}

	/**
	 * カテゴリコードリストからカテゴリ名リストの取得
	 *
	 * @param companyCd
	 * @param categoryCd
	 * @return
	 */
	public List<String> getCategoryNameList(Integer companyCd, Integer[] categoryCd) {

		List<String> categoryNameList = new ArrayList<String>();
		List<ReservationOshiraseCategoryMstDto> reservationOshiraseCategoryMstDtoList = this.reservationOshiraseCategoryMstDao.selectByCategoryCdList(companyCd, Arrays.asList(categoryCd));

		for (ReservationOshiraseCategoryMstDto reservationOshiraseCategoryMstDto : reservationOshiraseCategoryMstDtoList) {
			categoryNameList.add(reservationOshiraseCategoryMstDto.getRocCategoryName());
		}

		return categoryNameList;
	}

	/**
	 * お知らせ保存
	 *
	 * @param page
	 * @return
	 * @throws IOException
	 */
	public void oshiraseSave(final Hmma00560Page page) throws IOException {

		Timestamp sysTimestamp = GrDate.getSysTimestamp();
		Integer companyCd = page.getHansokuUserDto().getCompanyCd();
		String haUserId = page.getHansokuUserDto().getHaUserId();

		//お知らせのカテゴリー
		if (page.categoryCd != null) {

			List<StepOshiraseCategoryDto> stepOshiraseCategoryDtoList = new ArrayList<StepOshiraseCategoryDto>();
			for (Integer oshiraseCategoryCd: page.categoryCd){

				StepOshiraseCategoryDto stepOshiraseCategoryDto = new StepOshiraseCategoryDto();

				//会社コード
				stepOshiraseCategoryDto.setCompanyCd(companyCd);
				//ステップメール番号
				stepOshiraseCategoryDto.setStmgNo(page.smgMgNo);
				//カテゴリーコード
				stepOshiraseCategoryDto.setReservationOshiraseCategoryCd(oshiraseCategoryCd);
				//登録ユーザ
				stepOshiraseCategoryDto.setRegUser(haUserId);
				//登録日付
				stepOshiraseCategoryDto.setRegDate(sysTimestamp);
				//更新ユーザ
				stepOshiraseCategoryDto.setUpdUser(haUserId);
				//更新日付
				stepOshiraseCategoryDto.setTimestamp(sysTimestamp);

				stepOshiraseCategoryDtoList.add(stepOshiraseCategoryDto);
			}

			//お知らせのカテゴリー 登録
			this.stepOshiraseCategoryDao.insertBatch(stepOshiraseCategoryDtoList);
		}

		//本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
		page.roText = page.roText.replace(HmConst.RITCH_TEXT_SLUSH, "/");
		page.roText = page.roText.replace("\\", "/");

		//tempフォルダ名がnullならば画像なし、またはテンプレートからの本文生成
		if (!GrStr.isBlank(page.tempDir)) {
			//本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
			String srcStr = HmConst.TEMP_FOLDER_NAME + "/" + page.tempDir + "/";
			String destStr = page.smgMgNo + "/";
			if (!GrStr.isBlank(page.roText)) {
				page.roText = page.roText.replace(srcStr, destStr);
			}
			if (!GrStr.isBlank(page.roEyeCatchingImgUrl)) {
				page.roEyeCatchingImgUrl = page.roEyeCatchingImgUrl.replace(srcStr, destStr);
			}
		}

		this.stepSendMailMagazineDao.updateOshirase(companyCd, page.smgMgNo,
				true, page.roTitle, page.roText,
				page.roToukouOfficeCd, page.roToukouOfficeName,
				page.roToukouUserId, page.roToukouUserName, page.roEyeCatchingImgUrl);

		//一時フォルダから本番フォルダへHTML画像を移動
		//テンポラリフォルダ
		String srcDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_STEP_OSHIRASE_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + page.tempDir + File.separator +
			HmConst.LM_HTML_IMG_FOLDER_NAME + File.separator ;

		//本番フォルダ
		String destDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_STEP_OSHIRASE_FOLDER_NAME + File.separator +
			page.smgMgNo + File.separator +
			HmConst.LM_HTML_IMG_FOLDER_NAME + File.separator ;

		//フォルダ移動
		GrFile.moveDirectory(srcDir, destDir);
		//一時フォルダの削除
		GrFile.del(srcDir);
		//HTMLで未使用のファイルを削除
		this.hmCommonLogic.deleteNoUseHtmlImgFile(page.roText, destDir);

		//画像が無ければ削除
		if (GrFile.isExistDirectory(destDir)) {
			List<File> fList = GrFile.getFileListInDir(destDir);
			if (fList == null || fList.size() == 0) {
				GrFile.del(destDir);
			}
		}

		//アイキャッチ画像
		if (!GrStr.isBlank(page.roEyeCatchingImgUrl)) {

			//一時フォルダから本番フォルダへHTML画像を移動
			//テンポラリフォルダ
			srcDir =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.COMPANY_FOLDER_NAME + File.separator +
				companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_STEP_OSHIRASE_FOLDER_NAME + File.separator +
				HmConst.TEMP_FOLDER_NAME + File.separator + page.tempDir + File.separator +
				HmConst.LM_EYE_IMG_FOLDER_NAME + File.separator ;

			//本番フォルダ
			destDir =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.COMPANY_FOLDER_NAME + File.separator +
				companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_STEP_OSHIRASE_FOLDER_NAME + File.separator +
				page.smgMgNo + File.separator +
				HmConst.LM_EYE_IMG_FOLDER_NAME + File.separator ;

			//フォルダ移動
			GrFile.moveDirectory(srcDir, destDir);
			//一時フォルダの削除
			GrFile.del(srcDir);
		}


		//本番フォルダ
		destDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_STEP_OSHIRASE_FOLDER_NAME + File.separator +
			page.smgMgNo + File.separator;

		//画像が無ければ削除
		if (GrFile.isExistDirectory(destDir)) {
			List<File> fList = GrFile.getFileListInDir(destDir);
			if (fList == null || fList.size() == 0) {
				GrFile.del(destDir);
			}
		}

		//テンポラリフォルダ
		srcDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_STEP_OSHIRASE_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + page.tempDir + File.separator;
		//一時フォルダの削除
		GrFile.del(srcDir);

	}

}




