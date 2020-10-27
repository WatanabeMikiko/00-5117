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

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.MailSenderDao;
import jp.co.groony.hm.dao.MgTestReciverDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.ReservationOshiraseCategoryMstDao;
import jp.co.groony.hm.dao.StepMailGoodsRankDao;
import jp.co.groony.hm.dao.StepOshiraseCategoryDao;
import jp.co.groony.hm.dao.StepSendMailMagazineDao;
import jp.co.groony.hm.dao.StepSendMailMagazineHistoryDao;
import jp.co.groony.hm.dao.TenpoGroupDao;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.MailSenderDto;
import jp.co.groony.hm.dto.MgTestReciverDto;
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
 * 配信メルマガ編集画面
 * @author T.Anzawa
 *
 */
public class Hmma00568Logic extends Hmma005Logic {

	/**
	 * ステップメールTBL DAO
	 */
	public StepSendMailMagazineDao stepSendMailMagazineDao;
	/**
	 * 送信元履歴TBL DAO
	 */
	public MailSenderDao mailSenderDao;
	/**
	 * メルマガテスト配信TBL DAO
	 */
	public MgTestReciverDao mgTestReciverDao;
	/**
	 * メール送信処理クラス(DI対象)
	 */
	public HmMailSender hmMailSender;

	/**
	 * 商品TBL DAO
	 */
	public GoodsDao goodsDao;

	/**
	 * 店舗TBL DAO
	 */
	public OfficeDao officeDao;

	/**
	 * 店舗グループTBL DAO
	 */
	public TenpoGroupDao tenpoGroupDao;

	/**
	 * ステップメール特定商品の優先順位テーブルDAO
	 */
	public StepMailGoodsRankDao stepMailGoodsRankDao;

	/**
	 * ステップメール履歴TBL DAO
	 */
	public StepSendMailMagazineHistoryDao stepSendMailMagazineHistoryDao;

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
	 * 配信メルマガ情報更新
	 * @throws IOException
	 */
	public void updSendMailMagazine(final Hmma00568Page page) throws IOException{

		//メルマガテンプレート番号（現在未使用のためNULL）
		page.smgDtoForUpdItems.get(0).setMmtNo(null);
		//2009/03/25 ikemoto 複数ファイル対応のため、ファイルがあった場合は文字列trueを登録
		//フォルダのパスは登録時に生成される配信番号が必要なため無理だった
		if (page.attachFileNameItems != null && page.attachFileNameItems.size() > 0) {
			page.smgDtoForUpdItems.get(0).setStmgImage(true);
		} else {
			page.smgDtoForUpdItems.get(0).setStmgImage(false);
		}
		//更新ユーザ
		page.smgDtoForUpdItems.get(0).setUpdUser(page.getHansokuUserDto().getHaUserId());

		//配信ステータス
		if (page.stopMailFlg) {
			page.smgDtoForUpdItems.get(0).setStmgSendStatus(HmConst.SMG_SEND_STATUS_STOP);

		//配信数がNULLならば「配信予定」
		} else if ((page.smgDtoForUpdItems.get(0).getStmgSendCnt() == null && page.smgDtoForUpdItems.get(0).getStmgSendErrcnt() == null)
				|| (page.smgDtoForUpdItems.get(0).getStmgSendCnt() == 0 && page.smgDtoForUpdItems.get(0).getStmgSendErrcnt() == 0)) {

			page.smgDtoForUpdItems.get(0).setStmgSendStatus(HmConst.SMG_SEND_STATUS_EXPECTED);

		//配信エラーが0ならば、「配信済み」
		} else if ((page.smgDtoForUpdItems.get(0).getStmgSendCnt() != null && page.smgDtoForUpdItems.get(0).getStmgSendCnt() >= 1) &&
				(page.smgDtoForUpdItems.get(0).getStmgSendErrcnt() != null && page.smgDtoForUpdItems.get(0).getStmgSendErrcnt() == 0)) {

			page.smgDtoForUpdItems.get(0).setStmgSendStatus(HmConst.SMG_SEND_STATUS_END);

		//配信エラーがあれば、「配信済み（エラー有り）」
		} else if (page.smgDtoForUpdItems.get(0).getStmgSendErrcnt() != null && page.smgDtoForUpdItems.get(0).getStmgSendErrcnt() > 0) {

			page.smgDtoForUpdItems.get(0).setStmgSendStatus(HmConst.SMG_SEND_STATUS_ERREND);
		}

		try{
			this.stepSendMailMagazineDao.update(page.smgDtoForUpdItems.get(0));
		}catch (NotSingleRowUpdatedRuntimeException e){
			//排他エラー
			throw new SRuntimeException("Wapp0001");
		}

		//特定商品優先順の更新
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

		//添付画像があれば、配信メルマガ添付画像テンポラリフォルダから配信メルマガ添付画像フォルダにコピーする
		if (page.attachFileNameItems != null && page.attachFileNameItems.size() > 0) {
			this.copySmgTmpImage2SmgStepMail(page.smgDtoForUpdItems.get(0).getStmgNo(), page.getHansokuUserDto());
		} else {
			//添付画像の削除
			this.deleteSmgTmpImage2SmgStepMail(page.smgDtoForUpdItems.get(0).getStmgNo(), page.getHansokuUserDto());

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

		return;
	}

	/**
	 * メルマガテスト送信
	 * @throws IOException
	 */
	public void sendTestMailMagazine(final Hmma00568Page page) throws IOException{

		//引数チェック
		if(GrStr.isBlank(page.sendTestMadd)){
			throw new SRuntimeException("Eapp0003");
		}

		//本システムのSMTPサーバ情報を設定
		if (HmConst.SMG_SEND_FORMAT_TEXT.equals(page.smgTxtFormat)) {

			//テキストメール
			this.hmMailSender.setSmtpSvrInfo();
		} else {
			//HTMLメール
    		this.hmMailSender.setSmtpSvrInfo(
        		this.hmMailSender.hmCommonLogic.getStrParam(null, null, "smtp.address"),	// SMTPサーバアドレス
        		this.hmMailSender.hmCommonLogic.getStrParam(null, null, "smtp.id"),				// サーバ認証ID
        		this.hmMailSender.hmCommonLogic.getStrParam(null, null, "smtp.pass"),			// サーバ認証パスワード
        		this.hmMailSender.hmCommonLogic.getStrParam(null, null, "mail.encode"),		// 文字エンコード
        		// 10/01/28 ootsubo ↓変更
        		this.hmCommonLogic.getStrParam(null, null, "smtp.auth"),			// 認証必要の有無
        		"false",															// デバッグの有無
        		HmConst.CONTENT_TYPE_HTML, this.hmMailSender.hmCommonLogic.getStrParam(null, null, "smtp.port"), true);
		}


		//送信先
		List<String> sendToList = new ArrayList<String>();
		sendToList.add(page.sendTestMadd);

		//本文にテスト顧客名埋め込み
		String smgText = page.smgText.replace( HmConst.MG_REPLACE_NAME, "テスト顧客名" );
		smgText = smgText.replace( HmConst.MG_REPLACE_MLM_URL, "LiveMembers 携帯版 ログインURL" );
		if(null != page.smgFooter){
			if (HmConst.SMG_SEND_FORMAT_TEXT.equals(page.smgTxtFormat)) {
				smgText = smgText + HmConst.NEW_LINE + page.smgFooter;
			} else {
				smgText = smgText + HmConst.HTML_BR_TAG + page.smgFooter;
			}
		}

		//添付画像ファイルのパス（配信メルマガ添付画像テンポラリフォルダの画像ファイル）
		List<String> attachFileList = null;
		if(null != page.attachFileNameItems && page.attachFileNameItems.size() > 0){
			String attachFile =
					this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
					HmConst.COMPANY_FOLDER_NAME + File.separator +
					page.getHansokuUserDto().getCompanyCd() + File.separator +
					HmConst.SMG_STEP_FOLDER_NAME + File.separator +
					HmConst.SMG_IMGTEMP_FOLDER_NAME + "_" + page.getHansokuUserDto().getHaUserId();

    		//添付ファイルリスト設定
   			attachFileList = new ArrayList<String>();

			// ファイル名
			String fileName = "";

			List<File> dList = GrFile.getFileListInDir( attachFile );
			for(File mgDir : (List<File>) dList){
				//フォルダ内のファイルを取得
				List<File> fList = GrFile.getFileListInDir( attachFile + File.separator + mgDir.getName());
				for(File mgFile : (List<File>) fList){
					fileName = mgFile.getName();
					attachFileList.add(attachFile + File.separator + mgDir.getName() + File.separator + fileName);
				}
			}
		}

		//HTMLメールの場合に画像URLを絶対パスに変更
		if (HmConst.SMG_SEND_FORMAT_HTML.equals(page.smgTxtFormat)) {
			smgText = smgText.replace("../../../../hm_data/", this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY));
			//font sizeタグがstyleで出力される
			//携帯でstyleが使えないのでstyleをfontタグに置換
    		smgText = smgText.replace("<span style=\"font-size: ", "<font size=\"");
    		smgText = smgText.replace("</span>", "</font>");
		}

		//本文に返信不可の文章を追加
		if (HmConst.SMG_SEND_FORMAT_TEXT.equals(page.smgTxtFormat)) {
			smgText = smgText + HmConst.NEW_LINE + this.hmMailSender.hmCommonLogic.getStrParam(null, null, HmConst.MAIL_NOT_REPLY_TEXT_BODY);
		} else {
			smgText = smgText + HmConst.HTML_BR_TAG + this.hmMailSender.hmCommonLogic.getStrParam(null, null, HmConst.MAIL_NOT_REPLY_HTML_BODY);
		}

		//送信情報設定
		this.hmMailSender.setSendMailInfo(
				page.smgTitle, smgText, sendToList, page.mgFromMadd, page.mgFromName, attachFileList, page.htmlImgFileList, null);

		//送信
		this.hmMailSender.send();

		//送信先アドレスを履歴に保存
		MgTestReciverDto sTestDto = mgTestReciverDao.selectById(page.getHansokuUserDto().getCompanyCd(), page.sendTestMadd);
		if (sTestDto == null) {
			sTestDto = new MgTestReciverDto();
			sTestDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
			sTestDto.setMgtrMailAddress(page.sendTestMadd);
			sTestDto.setRegDate(GrDate.getSysTimestamp());
			sTestDto.setRegUser(page.getHansokuUserDto().getHaUserId());
			sTestDto.setTimestamp(GrDate.getSysTimestamp());
			sTestDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
			mgTestReciverDao.insert(sTestDto);
		}
	}




	/**
	 * メール使用画像の一時フォルダを正規フォルダに移動する
	 * @throws IOException、SRuntimeException
	 */
	public void moveSmgtmp(final Hmma00568Page page) throws IOException{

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
			page.smgDtoForUpdItems.get(0).getStmgNo() + File.separator +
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
	 * 店舗の取得
	 *
	 * @param officeCd
	 * @return
	 */
	public OfficeDto getOfficeDto(Integer officeCd) {

		return this.officeDao.selectById(officeCd);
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
	 * ステップメールの取得
	 *
	 * @param companyCd
	 * @param stmgNo
	 * @return
	 */
	public StepSendMailMagazineDto getStepSendMailMagazineDto(Integer companyCd, Integer stmgNo) {

		return this.stepSendMailMagazineDao.selectById(companyCd, stmgNo);
	}

	/**
	 * ステップメール配信中ならばtrue
	 * 再送も含む
	 *
	 * @param stmgNo
	 * @return
	 */
	public boolean isExecMailSend(Integer stmgNo) {

		return this.stepSendMailMagazineHistoryDao.selectExecMailSend(stmgNo);
	}

	/**
	 * 店舗取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public OfficeDto getOfficeDto(Integer companyCd, Integer officeCd) {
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
	public void oshiraseSave(final Hmma00568Page page) throws IOException {

		Timestamp sysTimestamp = GrDate.getSysTimestamp();
		Integer companyCd = page.getHansokuUserDto().getCompanyCd();
		String haUserId = page.getHansokuUserDto().getHaUserId();

		//お知らせのカテゴリー
		this.stepOshiraseCategoryDao.deleteByStmgNo(companyCd, page.smgDtoForUpdItems.get(0).getStmgNo());
		if (page.categoryCd != null) {

			List<StepOshiraseCategoryDto> stepOshiraseCategoryDtoList = new ArrayList<StepOshiraseCategoryDto>();
			for (Integer oshiraseCategoryCd: page.categoryCd){

				StepOshiraseCategoryDto stepOshiraseCategoryDto = new StepOshiraseCategoryDto();

				//会社コード
				stepOshiraseCategoryDto.setCompanyCd(companyCd);
				//ステップメール番号
				stepOshiraseCategoryDto.setStmgNo(page.smgDtoForUpdItems.get(0).getStmgNo());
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

		String delDestDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_STEP_OSHIRASE_FOLDER_NAME + File.separator +
			page.smgDtoForUpdItems.get(0).getStmgNo() + File.separator;
		//一時フォルダの削除
		GrFile.del(delDestDir);

		//本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
		if (!GrStr.isBlank(page.roText)) {
			page.roText = page.roText.replace(HmConst.RITCH_TEXT_SLUSH, "/");
			page.roText = page.roText.replace("\\", "/");
		}

		//tempフォルダ名がnullならば画像なし、またはテンプレートからの本文生成
		if (!GrStr.isBlank(page.tempDir)) {
			//本文のsrcで使用しているURLを一時フォルダから正規フォルダへ書き換える
			String srcStr = HmConst.TEMP_FOLDER_NAME + "/" + page.tempDir + "/";
			String destStr = page.smgDtoForUpdItems.get(0).getStmgNo() + "/";
			if (!GrStr.isBlank(page.roText)) {
				page.roText = page.roText.replace(srcStr, destStr);
			}
			if (!GrStr.isBlank(page.roEyeCatchingImgUrl)) {
				page.roEyeCatchingImgUrl = page.roEyeCatchingImgUrl.replace(srcStr, destStr);
			}
		}

		this.stepSendMailMagazineDao.updateOshirase(companyCd, page.smgDtoForUpdItems.get(0).getStmgNo(),
				page.oshiraseFlag, page.roTitle, page.roText,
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
			page.smgDtoForUpdItems.get(0).getStmgNo() + File.separator +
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
				page.smgDtoForUpdItems.get(0).getStmgNo() + File.separator +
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
			page.smgDtoForUpdItems.get(0).getStmgNo() + File.separator;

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
