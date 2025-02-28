/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma028;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import javax.net.ssl.HttpsURLConnection;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.RedirectScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CustomizeReservationReceptDao;
import jp.co.groony.hm.dto.CustomizeReservationReceptDto;
import jp.co.groony.hm.dto.CustomizeReservationReceptLogicDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.ReservationAccompanyDto;
import jp.co.groony.hm.dto.ReservationAccompanyLmDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesDto;
import jp.co.groony.hm.dto.SalesExpHistoryDto;
import jp.co.groony.hm.dto.SalesHistoryDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeTicketsDto;
import jp.co.groony.hm.logic.CustomizeReservationReceptLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.hm.web.hmma.hmma090.Hmma09000Logic;
import jp.co.groony.hm.web.hmma.hmma090.Hmma090H1Logic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrLooseTrustHttpsURLConnection;
import jp.co.groony.util.GrStr;

/**
 * 予約管理-予約確認・編集ダイアログ
 * @author shirokawa
 */
public class Hmma02804Page extends AbsHmma028RegistReservationPage {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 会計済みフラグ
	 */
	@SubapplicationScope
	public boolean completedFlag;

	/**
	 * 予約メモ（電子カルテのメモ）
	 */
	@PageScope
	public String reservationKarteMemo;

	/**
	 * 施術メモ（売上のメモ）
	 */
	@PageScope
	public String salesSalMemo;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 予約
	 */
	@PageScope
	public List<ReservationDto> reservationItems;

	/**
	 * 保険区分
	 */
	@PageScope
	public String insuranceKbnName;

	/**
	 * カルテメモ(新しい予約)
	 */
	@SubapplicationScope
	public String newRsvKarteMemo;

	/**
	 * 編集中の同行者リスト
	 */
	@SubapplicationScope
	public List<ReservationAccompanyDto> reservationAccompanyEditItems;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 新規予約フラグ
	 */
	@PageScope
	public boolean newReservationFlg;

	/*
	 * PDF表示関連変数
	 */
	public boolean pdfPrintFlg;
	public String hmDataUrl;
	public String tmpFolder;

	/**
	 * 電子カルテ Chromeバージョンによってボタンの対応
	 */
	@PageScope
	public boolean chromeAbove64;

	/**
	 * 電子カルテリンク表示フラグ
	 */
	@PageScope
	public boolean karteLinkDispFlag;

	/**
	 * 電子カルテリンク表示フラグ(iOS)
	 */
	@PageScope
	public boolean karteLinkDispFlagiOS;

	/**
	 * 電子カルテURI(iOSにて使用)
	 */
	@PageScope
	public String electronicChartURI;

	/**
	 * 閉じた後電子カルテ開くフラグ
	 */
	@PageScope
	public boolean karteOpenFlag;
	/**
	 * 電子カルテURL（閉じた後電子カルテ開くのに使う）
	 */
	@PageScope
	public String karteLink;

	/**
	 * メモ編集画面のモード区分
	 */
	@SubapplicationScope
	public String hmma02806ModeKbn;
	/**
	 * 編集するメモの予約又は売上のオフィスコード
	 */
	@SubapplicationScope
	public Integer hmma02806OfficeCd;
	/**
	 * 編集するメモの予約又は売上の端末ID
	 */
	@SubapplicationScope
	public String hmma02806TermId;
	/**
	 * 編集するメモの予約の予約コード
	 */
	@SubapplicationScope
	public Long hmma02806ReservationCd;
	/**
	 * 編集するメモの売上の売上番号
	 */
	@SubapplicationScope
	public Integer hmma02806SalesNo;
	/**
	 * 編集するメモの顧客の顧客コード
	 */
	@SubapplicationScope
	public Integer hmma02806KokyakuCd;
	/**
	 * メモ編集画面の戻り先
	 */
	@SubapplicationScope
	public Class<?> hmma02806BackPage;

	/**
	 * レセコン連携モード
	 */
	@PageScope
	public boolean rezeptLinkMode;

	/**
	 * レセコン連携の予約登録時に保険区分のアラートを表示するか否か
	 */
	@PageScope
	public boolean rezeptLinkAlert;

	/**
	 * 閉じた後顧客情報開くフラグ
	 */
	@PageScope
	public boolean kokyakuLinkFlag;

	/**
	 * 終了時間操作不可（開始時間+サービス時間=終了時間で連動して動く）
	 */
	@PageScope
	public boolean endTimeBlock;

	/**
	 * 予約表の日時変更フラグ
	 */
	@PageScope
	public boolean rsvTblChgDateFlg;

	/**
	 * 複数予約使用可否フラグ 2019/8/22
	 */
	@SubapplicationScope
	public boolean multiReservationBtnFlg;

	/**
	 * 顧客HPアドレス
	 */
	@PageScope
	public String kyaHpUrl;

	/**
	 * Mリハ予約メモカスタマイズフラグ
	 */
	@SubapplicationScope
	public boolean mrihaRsvMemoCustomizeFlg;

	/**
	 * hmma02823とhmma02824で使用する戻りがhmma02825のフラグ
	 */
	@RedirectScope
	public boolean hmma02823Hmma02824BackHmma02825Flag;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma028_hmma02804";

	/**
	 * 画面ロジック
	 */
	public transient Hmma02804Logic hmma02804Logic;
	public transient Hmma02810Logic hmma02810Logic;
	public transient CustomizeReservationReceptLogic hmReservationReceptLogic;
	public transient CustomizeReservationReceptDao customizeReservationReceptDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	public Class<?> doPdfPrint() throws Exception {

		// 顧客コードより会員番号、公開会員番号、顧客名をPDF作成する際に項目を使用する
		KokyakuDto kokyakuDto = this.hmma02804Logic.selectKokyaku(this.getHansokuUserDto()
				.getCompanyCd(), this.kokyakuCd);

		// PDF作成
		CustomizeReservationReceptLogic customizeReservationReceptLogic = createCustomizeReservationReceptTag(
				this.hansokuUserDto.getCompanyCd(), this.officeCd,
				kokyakuDto);
		String fileName = customizeReservationReceptLogic.execute();

		// 画面でPDFを表示する際に必要な項目「javascript側でwindow.openで使用する項目」
		tmpFolder = tmpFolder+"/"+fileName;
		this.pdfPrintFlg = true;
		this.hmDataUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);
		return null;

	}
	public transient Hmma090H1Logic hmma090H1Logic;
	private CustomizeReservationReceptLogic createCustomizeReservationReceptTag(Integer companyCd,
			Integer officeCd, KokyakuDto kokyakuDto) throws Exception {
		this.tmpFolder = "temp" + "/" + GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + "_"
				+ String.valueOf(companyCd) + "_" + GrStr.getRandomStr();
		HmProp hmProp = new HmProp();
		String dir =  hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator
				+ HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;

		// 通し番号を取得（会社コード毎）
		CustomizeReservationReceptDto customizeReservationRecept = customizeReservationReceptDao.selectById(companyCd);
		if(customizeReservationRecept == null) {
			customizeReservationRecept = new CustomizeReservationReceptDto();
			customizeReservationRecept.setCompanyCd(companyCd);
			customizeReservationRecept.setSeqNo(0);
		}
		this.hmma090H1Logic.update(companyCd, customizeReservationRecept.getSeqNo()+1);

		// オフィスコードからオフィス名を取得
		OfficeDto officeDto = this.officeDao.selectByCompanyCdOfficeCd(companyCd, officeCd);

		// 科目（商品グループ）
		List<FormListDto> goodsItems = this.hmCommonLogic.getFormList(
				null, HmConst.HCD_CUSTOMIZE_RESRVATION_RECEPT_GOODS);

		// 会計伝票_売上履歴 自店舗のみ
		List<SalesExpHistoryDto> salesItems = this.hmma02804Logic.selectSalesHistoryByKaiinNo(
				companyCd, officeCd, kokyakuDto.getKyaKaiinNo(), false);

		// 会計伝票_使用薬品  同一会社内全て
		List<SalesHistoryDto> SalesHistoryItems = this.hmCommonLogic.getSalesHistoryList(companyCd,
				kokyakuDto.getKyaKaiinNo(), "SALES_DATE_DESC", 0, 0, false);

		CustomizeReservationReceptLogicDto customizeReservationReceptLogicDto = new CustomizeReservationReceptLogicDto();
		customizeReservationReceptLogicDto.setDenNo(customizeReservationRecept.getSeqNo());
		customizeReservationReceptLogicDto.setPublicKaiinNo(publicKaiinNo);
		customizeReservationReceptLogicDto.setKyaName(kyaName);
		customizeReservationReceptLogicDto.setKyaNote(kokyakuDto.getKyaKarte());
		customizeReservationReceptLogicDto.setDir(dir);
		customizeReservationReceptLogicDto.setOffice(officeDto);
		customizeReservationReceptLogicDto.setDataOfBody1(goodsItems);
		customizeReservationReceptLogicDto.setDataOfBody2(salesItems);
		customizeReservationReceptLogicDto.setDataOfBody3(SalesHistoryItems);
		return new CustomizeReservationReceptLogic(customizeReservationReceptLogicDto);

	}
	@SubapplicationScope
	public boolean customDispON;
	public transient Hmma09000Logic hmma09000Logic;

	@Override
	protected void initializeData() throws IOException, Exception {

		// 2019/08/22追加 Chromeバージョンは64以後の確認
		this.chromeAbove64 = this.isChromeAbove64();

		//Put null in mileageName
		this.mileageName = null;

		// 2019/8/22 設定追加
		this.multiReservationBtnFlg = GrStr.compareString(this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.HMMA_RESERVATION_MULTI_USE), HmConst.HM_CUSTOMIZE_ON);

		//終了時間操作不可（開始時間+サービス時間=終了時間で連動して動く）
		this.endTimeBlock = GrStr.compareString(this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, "resevation.endtime.block"), HmConst.HM_CUSTOMIZE_ON);

		this.defaultMinute = this.getResevationDefaultMinute();

		//顧客選択から来た場合、予約担当者を初期化
		if( GrFile.getFnameFromUrl(this.previousViewId).equals("hmma02802.html")
				|| GrFile.getFnameFromUrl(this.previousViewId).equals("hmma02801.html") ){
			this.tantouIdItems = null;
			this.goodsIdItems = null;
			this.goodsIdItemsCnt = null;
			selectedSalesCourseTicketsDetailsDtoItems = null;
			this.reservationAccompanyItems = null;
		}

		//顧客選択から来た場合、予約担当者を初期化
				if( GrFile.getFnameFromUrl(this.previousViewId).equals("hmma02802.html")
						|| GrFile.getFnameFromUrl(this.previousViewId).equals("hmma02801.html") ){
					this.tantouIdItems = null;
					this.goodsIdItems = null;
					this.goodsIdItemsCnt = null;
					selectedSalesMonthlyMembershipFeeTicketsDtoItems = null;
				}

//		// 画面権限のチェック
//		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto,PAGE_ID, PAGE_ID)) {
////			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
//		}

		if (this.haUserId != null && !"".equals(this.haUserId)) {
			//文字化けすることがあるので再取得する。
			HansokuUserDto huDto = hansokuUserDao.selectById(this.hansokuUserDto.getCompanyCd(), this.haUserId);
			//過去のスタッフのとき、ユーザが取得できないので再設定しない。
			if (huDto != null) {
				this.haUserName = huDto.getHaUserName();
			}
		}

		//カルテ編集権限があるか
		this.doKarteEditFlg = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_POS, HmConst.FUNC_CD_KARTE_EDIT);

		//電子カルテリンク表示フラグ設定（Androidかつ電子カルテの契約がある）
		this.karteLinkDispFlag = this.isAndroid() && this.hmma02804Logic.isKarteAuth(this.hansokuUserDto.getCompanyCd(), this.officeCd);

		// iPad版の使用許可確認<br>
		// ・user_agent が「iPad」であること。<br>
		// ・電子カルテの契約があること。<br>
		// ・会社パラメータ設定（c_param_mast）の「electronic_chart.iPad.license」が「on」になってること。【廃止】
		this.karteLinkDispFlagiOS = false;
		if (this.isMacOriPad() == true) {
		//	String ret_str = this.hmCommonLogic.getStrParam(this.hansokuUserDto.getCompanyCd(), null, "electronic_chart.iPad.license");
			String ret_str = "on"; // こちらのパラメータは廃止しました。
			if (this.hmma02804Logic.isKarteAuth(this.hansokuUserDto.getCompanyCd(), this.officeCd) == true && ret_str != null && ret_str.equals("on") == true) {
				this.karteLinkDispFlagiOS = true;
				//予約編集の時だけURLを生成する
				if(!Hmma028Page.RESERVATION_DIALOG_KBN_NEW.equals(this.reservationDialogKbn)){
					this.electronicChartURI = this.hmma02804Logic.getKarteAppLinkUrl(
							this.hansokuUserDto.getCompanyCd(), this.officeCd, this.termId, this.reservationCd, this.hansokuUserDto.getHaUserId());
				}
			}
		}

		//閉じた後電子カルテ開くフラグオフ
		this.karteOpenFlag = false;
		//電子カルテURLにnull入れる
		this.karteLink = null;

		this.reservationDispFlg = true;
		this.tentativeFlg = false;

		//レセコン連携モードの取得
		this.rezeptLinkMode = this.hmma02804Logic.getRezeptLinkMode(this.getHansokuUserDto().getCompanyCd(), this.officeCd);

		//レセコン連携の予約登録時に保険区分のアラートを表示するか否かの取得
		this.rezeptLinkAlert = this.hmma02804Logic.getRezeptLinkAlert(this.getHansokuUserDto().getCompanyCd(), this.officeCd);

		this.insuranceKbnItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_INSURANCE_KBN);

		//閉じた後顧客情報開くフラグオフ
		this.kokyakuLinkFlag = false;

		//Mリハ予約メモカスタマイズフラグ取得
		this.mrihaRsvMemoCustomizeFlg = this.hmCommonLogic.isMrihaRsvMemoCustomize(this.getHansokuUserDto().getCompanyCd());

		//予約追加
		if(Hmma028Page.RESERVATION_DIALOG_KBN_NEW.equals(this.reservationDialogKbn)){
			//予約追加の場合、オフィスコード、日付、時間、顧客コードが必要
			if(this.officeCd == null || this.openDate == null || this.selectTime == null || this.kokyakuCd == null){
				//ダイアログウィンドウを閉じる
				this.windowCloseFlg = true;
				this.specificEquipmentUseFlg = false;
				return;
			}
			this.reservationCd = null;

			//顧客取得
			KokyakuDto kokyakuDto = this.hmma02804Logic.selectKokyaku(this.getHansokuUserDto().getCompanyCd(), this.kokyakuCd);
			//顧客取得できなかった場合（基本的にありえないはず）
			if(kokyakuDto == null){
				//ダイアログウィンドウを閉じる
				this.windowCloseFlg = true;
				this.specificEquipmentUseFlg = false;
				return;
			}

			//担当者を選択しない場合開始時間がnullになるので再設定
			if( GrFile.getFnameFromUrl(this.previousViewId).equals("hmma02802.html") || this.reservationStartTime == null){
    			//予約日時は選択された部分から設定
    			//予約年月日
    			this.reservationDate = this.openDate;
    			//開始時間
    			this.reservationStartTime = GrDate.strToTimestamp(this.selectTime, "HH:mm");
    			//終了時間（選択時間+30分）
    			this.reservationEndTime = GrDate.addMinuteTimestamp(GrDate.strToTimestamp(this.selectTime, "HH:mm"), this.defaultMinute);

    			//指名フラグ
    			this.nominateFlg = this.hmma02804Logic.getReservationNominateFlg(this.getHansokuUserDto().getCompanyCd());
			}

			//選択された担当者を設定
			this.tantouId = this.haUserId;

			//携帯電話番号が設定されていれば携帯電話番号、設定されていなければ電話番号を設定
			String kyaTel = !GrStr.isBlank(kokyakuDto.getKyaMTel1()) ? kokyakuDto.getKyaMTel1() : kokyakuDto.getKyaTel1();
			//会員情報編集
			this.kaiinInfoDisp(kokyakuDto.getKyaKaiinNo(), kokyakuDto.getKyaName(), kokyakuDto.getKyaSexDsp(), kyaTel, kokyakuDto.getKyaSex(), kokyakuDto.getKyaPublicKaiinNo());

			/** #3235 ryu_noguchi add start	 */
			String milName = this.hmma02804Logic.selectKokyakuMileage(kokyakuDto.getKokyakuCd(), this.officeCd);
			if(milName != null) {
				// 円弧の付与
				this.mileageName = "(" +  milName + ")";
			}
			/** #3235 ryu_noguchi add end	 */

			//予約可能時間、予約開始終了時間設定
			this.setStartEndTime();

			//カルテ設定
			this.originalKyaKarte = kokyakuDto.getKyaKarte();
			this.kyaKarte = this.originalKyaKarte;

			//施術履歴設定
			this.salesItems = this.hmma02804Logic.selectSalesHistoryByKaiinNo(this.getHansokuUserDto().getCompanyCd(), this.officeCd, kokyakuDto.getKyaKaiinNo(), true);

			//予約追加
			this.newReservationFlg = true;

			//会計済みフラグ
			completedFlag = false;

			//選択された担当者を設定
			//販促ユーザリストとその予約を取得
			if (this.tantouIdItems == null) {
    			this.tantouIdItems = this.hmma02804Logic.selectTantouForInsert(this.getHansokuUserDto().getCompanyCd(), this.officeCd, null, null, this.reservationDate);
    			//選択した担当者に予約時間を設定
    			if (haUserId != null) {
        			for (HansokuUserExpReservationDto hansokuUserExpReservationDto : this.tantouIdItems) {
        				if (haUserId.equals(hansokuUserExpReservationDto.getHaUserId())) {

        					hansokuUserExpReservationDto.setReservationStartTimeStr(GrDate.timestampToStr(this.reservationStartTime, "HH:mm"));
        					hansokuUserExpReservationDto.setReservationEndTimeStr(GrDate.timestampToStr(this.reservationEndTime, "HH:mm"));

        					//顧客施術担当フラグ
        					hansokuUserExpReservationDto.setSelectedPowerFlg(true);

        					break;
        				}
    				}
    			}
			}

    		if (Hmma028Page.RESERVATION_FRAME_KBN_WEB.equals(this.reservationFrameKbn)) {
    			this.frameWebRegFlg = true;
    		} else {
    			this.frameWebRegFlg = false;
    		}

   			this.frameMissMatch = false;

   			// レセコン連携モードONの場合、以下を処理する
   			if(this.rezeptLinkMode){
   				if(this.insuranceKbn == null){
		   			this.insuranceKbn = HmConst.INSURANCE_KBN_NORMAL;
   				}
   				//レセコン連携用顧客コードがNULLの場合、顧客マスタを更新する
   				if(kokyakuDto.getKyaPrimaryKokyakuCd() == null){
   					this.hmma02804Logic.updateForKyaPrimaryKokyakuCd(this.getHansokuUserDto().getCompanyCd(), kokyakuDto.getKokyakuCd());
   				}
   			}else{
   				this.insuranceKbn = "0";
   			}

   			// 顧客のHPアドレスを保持する
   			this.kyaHpUrl = kokyakuDto.getKyaHpUrl();

   			//予約メモ（電子カルテメモ）
   			if(this.mrihaRsvMemoCustomizeFlg && newRsvKarteMemo != null) {
   				this.reservationKarteMemo = newRsvKarteMemo;
   			}
		}
		//予約編集
		else if(Hmma028Page.RESERVATION_DIALOG_KBN_EDIT.equals(this.reservationDialogKbn)){
			//予約編集の場合、オフィスコード、端末ID、予約コードが設定されていた場合、
			if(this.officeCd == null || this.termId == null || this.reservationCd == null){
				//ダイアログウィンドウを閉じる
				this.windowCloseFlg = true;
				this.specificEquipmentUseFlg = false;
				return;
			}

			//予約取得
			ReservationDto reservationDto = this.hmma02804Logic.selectReservation(this.getHansokuUserDto().getCompanyCd(), this.officeCd, this.termId, this.reservationCd);
			//予約取得できなかった場合
			if(reservationDto == null){
				//ダイアログウィンドウを閉じる
				this.windowCloseFlg = true;
				this.specificEquipmentUseFlg = false;
				return;
			}

			//画面保存するためリスト化しておく
			this.reservationItems = new ArrayList<ReservationDto>();
			this.reservationItems.add(reservationDto);

			//担当者を選択しない場合開始時間がnullになるので再設定
			if( GrFile.getFnameFromUrl(this.previousViewId).equals("hmma02801.html") || this.reservationStartTime == null){
    			//予約年月日
    			this.reservationDate = reservationDto.getReservationDate();
    			//開始時間
    			this.reservationStartTime = reservationDto.getReservationStartTime();
    			//終了時間
    			this.reservationEndTime = reservationDto.getReservationEndTime();

    			//指名フラグ
    			this.nominateFlg = reservationDto.isNominateFlg();

    			this.haUserId = reservationDto.getTantouId();
				this.tantouId = this.haUserId;
			} else if (GrFile.getFnameFromUrl(this.previousViewId).equals("hmma02813.html") || GrFile.getFnameFromUrl(this.previousViewId).equals("hmma02814.html")
					|| GrFile.getFnameFromUrl(this.previousViewId).equals("hmma02816.html") || GrFile.getFnameFromUrl(this.previousViewId).equals("hmma02816a.html")
					|| GrFile.getFnameFromUrl(this.previousViewId).equals("hmma02805.html") || GrFile.getFnameFromUrl(this.previousViewId).equals("hmma02806.html")
					|| GrFile.getFnameFromUrl(this.previousViewId).equals("hmma02821.html") || GrFile.getFnameFromUrl(this.previousViewId).equals("hmma02840.html")
					|| GrFile.getFnameFromUrl(this.previousViewId).equals("hmma02822.html") || GrFile.getFnameFromUrl(this.previousViewId).equals("hmma02823.html")
					|| GrFile.getFnameFromUrl(this.previousViewId).equals("hmma02824.html") || GrFile.getFnameFromUrl(this.previousViewId).equals("hmma02825.html")) {
					// 2019/5 上記へ更新（１行）
					// || GrFile.getFnameFromUrl(this.previousViewId).equals("hmma02821.html")) {

				//選択した担当者の先頭の人
				this.tantouId = this.haUserId;
			}

			KokyakuDto kDto = this.hmma02804Logic.getKokyakuByKaiinNo(this.getHansokuUserDto().getCompanyCd(), reservationDto.getKaiinNo());
			String publicKaiinNo = null;
			if (kDto != null) {
				publicKaiinNo = kDto.getKyaPublicKaiinNo();
			}

			//会員情報編集
			this.kaiinInfoDisp(reservationDto.getKaiinNo(), reservationDto.getKyaName(), reservationDto.getKyaSexDisp(), reservationDto.getKyaTel(), reservationDto.getKyaSex(), publicKaiinNo);
			if (kDto != null) {
				/** #3235 ryu_noguchi add start	 */
				String milName = this.hmma02804Logic.selectKokyakuMileage(kDto.getKokyakuCd(), this.officeCd);
				if(milName != null) {
					// 円弧の付与
					this.mileageName = "(" +  milName + ")";
				}
				/** #3235 ryu_noguchi add end	 */
			}
			else {
                // 顧客削除済みの予約編集では複数予約ボタンを使用不可にする
				this.multiReservationBtnFlg = false;
			}

			//予約可能時間、予約開始終了時間設定
			this.setStartEndTime();

			//顧客コード、カルテ設定
			KokyakuDto kokyakuDto = this.hmma02804Logic.getKokyakuByKaiinNo(this.getHansokuUserDto().getCompanyCd(), reservationDto.getKaiinNo());
			if(kokyakuDto != null){
				this.kokyakuCd = kokyakuDto.getKokyakuCd();
				this.originalKyaKarte = kokyakuDto.getKyaKarte();
				this.kyaKarte = this.originalKyaKarte;
			}else{
				this.kokyakuCd = null;
				this.originalKyaKarte = "";
				this.kyaKarte = this.originalKyaKarte;
			}

			// 顧客のHPアドレスを保持する
			this.kyaHpUrl = kokyakuDto.getKyaHpUrl();

			//施術履歴設定
			this.salesItems = this.hmma02804Logic.selectSalesHistoryByKaiinNo(this.getHansokuUserDto().getCompanyCd(), this.officeCd, reservationDto.getKaiinNo(), true);

			//予約編集
			this.newReservationFlg = false;

			//会計済みフラグ
			completedFlag = reservationDto.isCompletedFlag();
			if (completedFlag && reservationDto.getSalOfficeCd() != null
					&& reservationDto.getSalTermId() != null && reservationDto.getSalesNo() != null) {
				this.receiptNoDisp =
					reservationDto.getSalOfficeCd().toString() + "-" + reservationDto.getSalTermId()
					+ "-" + reservationDto.getSalesNo().toString();
			}

			//選択された担当者を設定
			//販促ユーザリストとその予約を取得
			if (this.tantouIdItems == null) {
    			this.tantouIdItems = this.hmma02804Logic.selectTantouForUpdate(this.getHansokuUserDto().getCompanyCd(), this.officeCd, reservationDto.getTantouId(), reservationDto.getTantouName(),
    					reservationDto.getReservationDate(), this.termId, this.reservationCd);

//				boolean mflg = false;
//				String tId = null;
//				String tName = "未設定";
//				boolean nflg = false;
//				for (HansokuUserExpReservationDto huerDto : this.tantouIdItems) {
//					if (!GrStr.isBlank(huerDto.getReservationStartTimeStr())) {
//						tId = huerDto.getHaUserId();
//						tName = huerDto.getHaUserName();
//						nflg = huerDto.isNominateFlg();
//					}
//					if (huerDto.getHaUserId().equals(reservationDto.getTantouId())) {
//						mflg = true;
//
//            			//顧客施術担当フラグ
//						huerDto.setSelectedPowerFlg(true);
//
//						break;
//					}
//				}
//				//対応可能人数「0」・過去の担当者の場合
//				if (!mflg) {
//					//施術担当
//					reservationDto.setTantouId(tId);
//	    			this.haUserId = reservationDto.getTantouId();
//					this.tantouId = this.haUserId;
//	    			this.haUserName = tName;
//					//指名フラグ
//					this.nominateFlg = nflg;
//				}
				boolean mflg = false;
				for (HansokuUserExpReservationDto huerDto : this.tantouIdItems) {
					if (huerDto.getHaUserId().equals(reservationDto.getTantouId())) {
						//顧客施術担当フラグ
						huerDto.setSelectedPowerFlg(true);
						mflg = true;
						break;
					}
				}
				//対応可能人数「0」・過去の担当者の場合
				if (!mflg) {
					//施術担当
					reservationDto.setTantouId(null);
    				this.haUserId = null;
					this.tantouId = null;
    				this.haUserName = null;
					//指名フラグ
					this.nominateFlg = false;
					for (HansokuUserExpReservationDto huerDto : this.tantouIdItems) {
						huerDto.setReservationStartTimeStr(null);
						huerDto.setReservationEndTimeStr(null);
					}
				}
			}

			//予約詳細があれば、商品担当設定ボタンを表示
			if (this.hmma02804Logic.getReservationDetailsCnt(this.getHansokuUserDto().getCompanyCd(), this.officeCd, this.termId, this.reservationCd) > 0) {
				this.updateGoodsTantouLinkFlg = true;
				this.updateGoodsTantouBtnFlg = true;
			} else {
				this.updateGoodsTantouLinkFlg = false;
				this.updateGoodsTantouBtnFlg = false;
			}

    		//予約枠
    		if (reservationDto.isWebRegFlg()) {
    			this.reservationFrameKbn = Hmma028Page.RESERVATION_FRAME_KBN_WEB;
    		} else {
    			this.reservationFrameKbn = Hmma028Page.RESERVATION_FRAME_KBN_MANAGER;
    		}

			//予約メモ（電子カルテメモ）取得
			this.reservationKarteMemo =
				this.hmma02804Logic.getReservationKarteMemo(reservationDto.getCompanyCd(), reservationDto.getOfficeCd(), reservationDto.getTermId(), reservationDto.getReservationCd());

			//施術メモ（売上メモ）取得
			if(reservationDto.isCompletedFlag() && reservationDto.getSalOfficeCd() != null && reservationDto.getSalTermId() != null && reservationDto.getSalesNo() != null){
				this.salesSalMemo =
					this.hmma02804Logic.getSalesSalMemo(reservationDto.getCompanyCd(), reservationDto.getSalOfficeCd(), reservationDto.getSalTermId(), reservationDto.getSalesNo());
			}

			// レセコン連携用保険区分
			this.insuranceKbn = reservationDto.getInsuranceKbn();

			//同行者取得
			if(this.isCustomizeReservationAccompanyInquiries() && this.reservationAccompanyItems == null ) {
				this.reservationAccompanyItems = this.hmma02804Logic.getReservationAccompany(reservationDto.getCompanyCd(), reservationDto.getOfficeCd(), reservationDto.getTermId(), reservationDto.getReservationCd());
			}

		}
		// 予約不可フラグ初期化
		this.impossibleReserveConfirmedFlg = false;

		//ヘルプ時間外確認済みフラグ初期化
		this.confirmedHelpMessageFlg = false;
		this.confirmedHelpOutTimeMessageFlg = false;

		// 指名無し予約で空きスタッフ無しフラグ初期化
		this.noFreeStaffConfirmedFlg = false;
		// 全スタッフ予約対応数超過フラグ初期化
		this.ngOverLimitAllConfirmedFlg = false;
		// 満席フラグ初期化
		this.ngOverSeatConfirmedFlg = false;
		// 対応不可能商品フラグ初期化
		this.ngServiceGoodsConfirmedFlg = false;
		// 特定機材フラグ初期化
		this.equipmentConfirmedFlg = false;
		// 営業時間外フラグ初期化
		this.offHourConfirmedFlg = false;

		//確認メッセージ表示フラグ初期化
		this.displayConfirmFlg = false;

		//メイン担当者名
		if (!GrStr.isBlank(this.tantouId)) {
    		this.tantouName = hmma02804Logic.getReservatedStuffName(this.getHansokuUserDto().getCompanyCd(), this.tantouId, this.reservationDate);
    		if (!GrStr.isBlank(this.tantouName)) {
    			if (this.tantouName.length() > 8) {
    				this.tantouNameDsp = this.tantouName.substring(0, 8);
    			} else {
    				this.tantouNameDsp = this.tantouName;
    			}
    		}
		}

		this.rezeptLinkUrl = "";

		//同行者リストがnullの場合作成
		if(this.reservationAccompanyItems == null) {
			this.reservationAccompanyItems = new ArrayList<ReservationAccompanyDto>();
		}

	}

	/**
	 * 会員情報設定
	 * @param kaiinNo
	 * @param kyaName
	 * @param kyaSexDisp
	 * @param kyaTel
	 */
	protected void kaiinInfoDisp(String kaiinNo, String kyaName, String kyaSexDisp, String kyaTel, String kyaSex, String publicKaiinNo){


    	// カスタマイズ受付票番号設定ボタン表示設定
		CustomizeReservationReceptFunction customizeReservationReceptFunction = this.hmma09000Logic
				.isCustomizeReservationReceptDisplay(this.getHansokuUserDto().getCompanyCd());
    	this.customDispON = customizeReservationReceptFunction.getCustomDispON();

		//会員番号
		this.kaiinNo = kaiinNo;
		//公開会員番号
		this.publicKaiinNo = publicKaiinNo;
		//顧客名
		this.kyaName = kyaName;
		//性別（表示用）
		this.kyaSexDisp = kyaSexDisp;
		//電話番号
		this.kyaTel = kyaTel;
		//性別
		this.kyaSex = kyaSex;

		//担当スタッフ 性別
		this.haUserSex = this.hmma02804Logic.getHaUserSex(this.getHansokuUserDto().getCompanyCd(), this.tantouId);


		//前回と前々回の売上取得
		List<SalesDto> lastSalList = this.hmma02804Logic.selectLastSales(this.getHansokuUserDto().getCompanyCd(), this.officeCd, kaiinNo);
		if(lastSalList != null && lastSalList.size() >= 1){
			//前回担当
			this.tantouNameLastTime = lastSalList.get(0).getSalHaUserName();
			//前回の注文内容
			this.salesGroupLastTimeItems = this.hmma02804Logic.selectLastOrder(this.getHansokuUserDto().getCompanyCd(), this.officeCd, lastSalList.get(0).getSalTermId(), lastSalList.get(0).getSalGroupNo(),lastSalList.get(0).getSalKaiinNo());
			//前回のコース利用
			lastSalesCourseTicketsDetailsDtoItems = hmma02804Logic.getUsedCourseTicketsList(this.getHansokuUserDto().getCompanyCd(), this.officeCd, lastSalList.get(0).getSalTermId(), lastSalList.get(0).getSalesNo());

			//過去の注文合計（前回の売上合計）
			this.salTotalLastTime = lastSalList.get(0).getSalTotal();
		}else{
			//前回担当
			this.tantouNameLastTime = null;
			//前回の注文内容
			this.salesGroupLastTimeItems = null;
			//過去の注文合計（前回の売上合計）
			this.salTotalLastTime = null;
		}
		if(lastSalList != null && lastSalList.size() >= 2){
			//前々回担当
			this.tantouNameLastButOne = lastSalList.get(1).getSalHaUserName();
		}else{
			//前々回担当
			this.tantouNameLastButOne = null;
		}
	}



	// 2019/3 追加(start)
	// 複数予約へ移動処理

	public Class<?> doHmma02840() {
		// public Class<?> doMultiInsert() throws Exception{
		return Hmma02840Page.class;
	}

	// 2019/3 追加(end)



	/**
	 * 予約追加
	 * @return
	 * @throws Exception
	 */
	public Class<?> doInsert() throws Exception{
		// validate
		if(!validate()) {
			if (!GrStr.isBlank(this.alertMessage)) {
				this.alertMessageFlg = true;
			}
			return null;
		}

		//顧客DTO取得
		KokyakuDto kDto = this.hmma02804Logic.selectKokyaku(this.getHansokuUserDto().getCompanyCd(), this.kokyakuCd);
		//予約DTO作成
		ReservationDto rDto = this.createReservation(null, kDto);

		// 予約登録
		this.hmma02804Logic.insertReservation(rDto, this.groupIdItems, this.goodsIdItems, this.getHansokuUserDto(),
				this.tantouIdItems, this.reservationDate, this.startTime, this.selectedSalesCourseTicketsDetailsDtoItems, this.goodsTantouReservationDetailsDtoItems, this.selectedSalesMonthlyMembershipFeeTicketsDtoItems, this.newRsvKarteMemo, this.reservationAccompanyItems);

		//ダイアログウィンドウを閉じる
		this.windowCloseFlg = true;

		this.specificEquipmentUseFlg = false;

		if (this.hmma02804Logic.isGoodsUseEquipment(this.getHansokuUserDto().getCompanyCd(), this.officeCd, goodsIdItems)) {
			this.specificEquipmentUseFlg = true;
		}
		if (!this.specificEquipmentUseFlg) {
			if (this.hmma02804Logic.isSalesCourseTicketUseEquipment(this.getHansokuUserDto().getCompanyCd(), this.officeCd, this.selectedSalesCourseTicketsDetailsDtoItems)) {
				this.specificEquipmentUseFlg = true;
			}
		}
		if (!this.specificEquipmentUseFlg) {
			if (this.hmma02804Logic.isSalesMonthlyTicketUseEquipment(this.getHansokuUserDto().getCompanyCd(), this.officeCd, this.selectedSalesMonthlyMembershipFeeTicketsDtoItems)) {
				this.specificEquipmentUseFlg = true;
			}
		}

		this.session.setAttribute( HmConst.HMMA_CTI_TEL_NO_SESSION_KEY, null );
		this.session.setAttribute( HmConst.HMMA_CTI_KOKYAKU_CD_SESSION_KEY, null );

		this.ctiTelNo = null;
		this.ctiKokyakuCd = null;

		//変更後の予約日時で予約表を表示する
		this.rsvTblChgDateFlg = true;

		if(this.karteOpenFlag){

			this.karteOpenFlag = false;

			//Androidの場合
			if(this.isAndroid()){
				this.karteLink = this.hmma02804Logic.getKarteAppLinkUrl(rDto.getCompanyCd(), rDto.getOfficeCd(), rDto.getTermId(), rDto.getReservationCd(), this.getHansokuUserDto().getHaUserId());
			}

			//iPadの場合
			if(this.isMacOriPad()){
				//クッションページに遷移
				this.officeCd = rDto.getOfficeCd();
				this.termId = rDto.getTermId();
				this.reservationCd = rDto.getReservationCd();
				return Hmma02807Page.class;
			}

		}
		this.newRsvKarteMemo = null;

		return null;
	}

	/**
	 * 予約更新
	 * @return
	 * @throws Exception
	 */
	public Class<?> doUpdate() throws Exception{

		// validate
		if(!validate()) {
			if (!GrStr.isBlank(this.alertMessage)) {
				this.alertMessageFlg = true;
			}
			return null;
		}

		//画面保存用リストから予約を取得
		ReservationDto oldRDto = this.reservationItems.get(0);

		//顧客DTO取得
		KokyakuDto kDto = this.hmma02804Logic.selectKokyakuByKaiinNo(this.getHansokuUserDto().getCompanyCd(), oldRDto.getKaiinNo());

		this.specificEquipmentUseFlg = false;

		//今回追加された商品のみ
		ArrayList<String> goodsIdList = new ArrayList<String>();
		for (ReservationDetailsDto reservationDetailsDto : this.goodsTantouReservationDetailsDtoItems) {
			if (reservationDetailsDto.getReservationDetailsCd() == null) {
				goodsIdList.add(reservationDetailsDto.getGoodsId());
			}
		}
		if (goodsIdList.size() > 0) {
    		if (this.hmma02804Logic.isGoodsUseEquipment(this.getHansokuUserDto().getCompanyCd(), this.officeCd, goodsIdList)) {
    			this.specificEquipmentUseFlg = true;
    		}
		}
		goodsIdList = null;
		//今回追加されたコースチケットのみ
		List<SalesCourseTicketsDetailsDto> salesCourseTicketsDetailsDtoList = new ArrayList<SalesCourseTicketsDetailsDto>();
		for (SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto : this.selectedSalesCourseTicketsDetailsDtoItems) {
			if (salesCourseTicketsDetailsDto.getReservationCd() == null) {
				salesCourseTicketsDetailsDtoList.add(salesCourseTicketsDetailsDto);
			}
		}
		if (salesCourseTicketsDetailsDtoList.size() > 0) {
    		if (!this.specificEquipmentUseFlg) {
    			if (this.hmma02804Logic.isSalesCourseTicketUseEquipment(this.getHansokuUserDto().getCompanyCd(), this.officeCd, salesCourseTicketsDetailsDtoList)) {
    				this.specificEquipmentUseFlg = true;
    			}
    		}
		}
		salesCourseTicketsDetailsDtoList = null;

		// Only the Monthly Membership added this time
		List<SalesMonthlyMembershipFeeTicketsDto> salesMonthlyMembershipFeeTicketsDtoList = new ArrayList<SalesMonthlyMembershipFeeTicketsDto>();
		for (SalesMonthlyMembershipFeeTicketsDto salesMonthlyMembershipFeeTicketsDto : this.selectedSalesMonthlyMembershipFeeTicketsDtoItems) {
			if (salesMonthlyMembershipFeeTicketsDto.getReservationCd() == null) {
				salesMonthlyMembershipFeeTicketsDtoList.add(salesMonthlyMembershipFeeTicketsDto);
			}
		}
		if (salesMonthlyMembershipFeeTicketsDtoList.size() > 0) {
			if (!this.specificEquipmentUseFlg) {
				if (this.hmma02804Logic.isSalesMonthlyTicketUseEquipment(this.getHansokuUserDto().getCompanyCd(),
						this.officeCd, salesMonthlyMembershipFeeTicketsDtoList)) {
					this.specificEquipmentUseFlg = true;
				}
			}
		}
		salesMonthlyMembershipFeeTicketsDtoList = null;

		/*
		//予約更新は予約削除→予約追加で行う（自分の端末IDで登録しないとシーケンスが狂うため）※バックエンドの端末IDは0
		this.hmma02804Logic.deleteReservation(oldRDto);
		//予約DTO作成
		ReservationDto rDto = this.createReservation(oldRDto, kDto);
		// 予約登録
		this.hmma02804Logic.insertReservation(rDto, this.groupIdItems, this.goodsIdItems, this.getHansokuUserDto(),
				this.tantouIdItems, this.reservationDate, this.startTime, this.selectedSalesCourseTicketsDetailsDtoItems, this.goodsTantouReservationDetailsDtoItems);
		*/

		//予約DTO作成
		oldRDto = createReservationForUpdate(oldRDto, kDto);

//		// 予約可能枠がLiveMembers予約枠のみの場合
//		HansokuUserDto hansokuUser = hansokuUserDao.selectById(oldRDto.getCompanyCd(), oldRDto.getTantouId());
//		if (hansokuUser != null
//				&& hansokuUser.getReservationCapacityWeb() != null
//				&& hansokuUser.getReservationCapacityWeb() > 0
//				&& hansokuUser.getReservationCapacityWeb() >= hansokuUser.getReservationCapacity()) {
//			oldRDto.setWebRegFlg(true);
//		}

		// 予約登録
		this.hmma02804Logic.updateReservation(oldRDto, this.groupIdItems, this.goodsIdItems, this.getHansokuUserDto(),
				this.tantouIdItems, this.reservationDate, this.startTime, this.selectedSalesCourseTicketsDetailsDtoItems,
				this.selectedSalesMonthlyMembershipFeeTicketsDtoItems, this.goodsTantouReservationDetailsDtoItems, this.reservationAccompanyItems);

		//ダイアログウィンドウを閉じる
		this.windowCloseFlg = true;

		this.session.setAttribute( HmConst.HMMA_CTI_TEL_NO_SESSION_KEY, null );
		this.session.setAttribute( HmConst.HMMA_CTI_KOKYAKU_CD_SESSION_KEY, null );

		this.ctiTelNo = null;
		this.ctiKokyakuCd = null;

		//変更後の予約日時で予約表を表示する
		this.rsvTblChgDateFlg = true;

		return null;
	}

	/**
	 * 予約削除
	 * @return
	 */
	public Class<?> doDelete(){
		//画面保存用リストから予約を取得
		ReservationDto reservationDto = this.reservationItems.get(0);
		//予約削除
		this.hmma02804Logic.deleteReservation(reservationDto, this.getHansokuUserDto());
		//ダイアログウィンドウを閉じる
		this.windowCloseFlg = true;
		this.specificEquipmentUseFlg = false;
		return null;
	}

	/**
	 * 閉じる
	 * @return
	 */
	public Class<?> doClose(){
		//ダイアログウィンドウを閉じる
		this.windowCloseFlg = true;
		this.specificEquipmentUseFlg = false;

		return null;
	}

	/**
	 * 画面内容から予約DTO作成
	 * @param reservationDto
	 * @param kokyakuDto
	 * @return
	 */
	private ReservationDto createReservation(ReservationDto oldRDto, KokyakuDto kDto){

		ReservationDto rDto = oldRDto != null ? oldRDto : new ReservationDto();

		//会社コード
		rDto.setCompanyCd(this.getHansokuUserDto().getCompanyCd());
		//オフィスコード
		rDto.setOfficeCd(this.officeCd);
		//端末ID
		rDto.setTermId(HmConst.POS_SERVER_TERM_ID);
		//予約コード
		rDto.setReservationCd(null);

		//予約年月日
		rDto.setReservationDate(this.reservationDate);
		//開始時間
		rDto.setReservationStartTime(this.reservationStartTime);
		//終了時間
		rDto.setReservationEndTime(this.reservationEndTime);
		//担当者ID
		rDto.setTantouId(this.tantouId);

		//会員番号
		rDto.setKaiinNo(kDto.getKyaKaiinNo());
		//顧客名
		rDto.setKyaName(kDto.getKyaName());
		//顧客名（姓）
		rDto.setKyaNameSei(kDto.getKyaNameSei());
		//顧客名（名）
		rDto.setKyaNameMei(kDto.getKyaNameMei());
		//性別
		rDto.setKyaSex(kDto.getKyaSex());
		//電話番号
		rDto.setKyaTel( !GrStr.isBlank(kDto.getKyaMTel1()) ? kDto.getKyaMTel1() : kDto.getKyaTel1() );

		//登録ユーザ
		rDto.setRegUser(this.getHansokuUserDto().getHaUserId());
		//登録日付
		rDto.setRegDate(GrDate.getSysTimestamp());
		//更新ユーザ
		rDto.setUpdUser(this.getHansokuUserDto().getHaUserId());
		//更新日付
		rDto.setTimestamp(GrDate.getSysTimestamp());

		//指名フラグ
		if (GrStr.isBlank(this.tantouId)) {
			rDto.setNominateFlg(false);
		} else {
			rDto.setNominateFlg(this.nominateFlg);
		}

    	//予約管理登録フラグ
    	rDto.setManagerRegFlg(true);

    	//予約枠
    	if (RESERVATION_FRAME_KBN_WEB.equals(this.reservationFrameKbn)) {
    		rDto.setWebRegFlg(true);
    	} else {
    		rDto.setWebRegFlg(false);
    	}

    	//予約管理からの登録なのでliveMemversフラグと外部予約フラグはtrue
    	rDto.setLivememResFlg(true);
    	rDto.setGaibuResFlg(true);

    	//レセコン連携用保険区分
    	if (this.rezeptLinkMode) {
    		rDto.setInsuranceKbn(this.insuranceKbn);
    	} else {
    		rDto.setInsuranceKbn(null);
    	}

		return rDto;
	}

	/**
	 * 画面内容から予約DTO作成
	 * @param reservationDto
	 * @param kokyakuDto
	 * @return
	 */
	private ReservationDto createReservationForUpdate(ReservationDto oldRDto, KokyakuDto kDto){

		//予約年月日
		oldRDto.setReservationDate(this.reservationDate);
		//開始時間
		oldRDto.setReservationStartTime(this.reservationStartTime);
		//終了時間
		oldRDto.setReservationEndTime(this.reservationEndTime);
		//担当者ID
		oldRDto.setTantouId(this.tantouId);

		if (kDto != null) {
			//会員番号
			oldRDto.setKaiinNo(kDto.getKyaKaiinNo());
			//顧客名
			oldRDto.setKyaName(kDto.getKyaName());
			//顧客名（姓）
			oldRDto.setKyaNameSei(kDto.getKyaNameSei());
			//顧客名（名）
			oldRDto.setKyaNameMei(kDto.getKyaNameMei());
			//性別
			oldRDto.setKyaSex(kDto.getKyaSex());
			//電話番号
			oldRDto.setKyaTel( !GrStr.isBlank(kDto.getKyaMTel1()) ? kDto.getKyaMTel1() : kDto.getKyaTel1() );
		}

		//更新ユーザ
		oldRDto.setUpdUser(this.getHansokuUserDto().getHaUserId());

		//指名フラグ
		if (GrStr.isBlank(this.tantouId)) {
			oldRDto.setNominateFlg(false);
		} else {
			oldRDto.setNominateFlg(this.nominateFlg);
		}

    	//予約管理登録フラグ
    	oldRDto.setManagerRegFlg(true);

    	//レセコン連携用保険区分
    	if (this.rezeptLinkMode) {
    		oldRDto.setInsuranceKbn(this.insuranceKbn);
    	} else {
    		oldRDto.setInsuranceKbn(null);
    	}

		return oldRDto;
	}

	/**
	 * 施術履歴
	 * @return
	 */
	public Class<?> doHmma02805(){
		return Hmma02805Page.class;
	}

	/**
	 * 予約メモ（電子カルテのメモ）編集
	 * @return
	 */
	public Class<?> doHmma02806Reservation(){
		this.hmma02806ModeKbn = Hmma02806Page.MODE_KBN_RESERVATION_KARTE_MEMO;
		if(this.reservationItems != null) {
			ReservationDto reservation = this.reservationItems.get(0);
			this.hmma02806OfficeCd = reservation.getOfficeCd();
			this.hmma02806TermId = reservation.getTermId();
			this.hmma02806ReservationCd = reservation.getReservationCd();
		}
		this.hmma02806BackPage = Hmma02804Page.class;
		return Hmma02806Page.class;
	}

	/**
	 * 施術メモ（売上のメモ）編集
	 * @return
	 */
	public Class<?> doHmma02806Sales(){
		this.hmma02806ModeKbn = Hmma02806Page.MODE_KBN_SALES_SAL_MEMO;
		ReservationDto reservation = this.reservationItems.get(0);
		this.hmma02806OfficeCd = reservation.getSalOfficeCd();
		this.hmma02806TermId = reservation.getSalTermId();
		this.hmma02806SalesNo = reservation.getSalesNo();
		this.hmma02806BackPage = Hmma02804Page.class;
		return Hmma02806Page.class;
	}

	/**
	 * カルテ（顧客のメモ）編集
	 * @return
	 */
	public Class<?> doHmma02806Kokyaku(){
		this.hmma02806ModeKbn = Hmma02806Page.MODE_KBN_KOKYAKU_KYA_KARTE;
		this.hmma02806KokyakuCd = this.kokyakuCd;
		this.hmma02806BackPage = Hmma02804Page.class;
		return Hmma02806Page.class;
	}

	/**
	 * レセコン連携画面遷移
	 * @return
	 * @throws Exception
	 */
	public Class<?> doOpenRezeptLink() throws Exception{

		this.rezeptLinkUrl = "";

		//予約可能時間、予約開始終了時間設定
		this.setStartEndTime();

		//予約日付チェック
		if (isReservateDateErr()) {
			return null;
		}

		//担当者が一人の場合は画面から入力した予約時間を設定
		setTimeToStuff();

		//顧客取得
		KokyakuDto kokyakuDto = this.hmma02804Logic.selectKokyaku(this.getHansokuUserDto().getCompanyCd(), this.kokyakuCd);

		// レセコン連携患者IDチェックURLの取得
		String url = this.hmma02804Logic.getRezeptLinkEcalIdCheckUrl(this.getHansokuUserDto().getCompanyCd(), kokyakuDto.getKyaPrimaryKokyakuCd(), this.insuranceKbn);

		// GETリクエスト送信し、結果を取得
		//HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
		HttpsURLConnection conn = GrLooseTrustHttpsURLConnection.makeConnection(new URL(url));
		InputStream in = conn.getInputStream();
		BufferedReader reader = new BufferedReader(new InputStreamReader(in));
		StringBuilder out = new StringBuilder();
		String line;
		while ((line = reader.readLine()) != null) {
			out.append(line);
		}
		reader.close();

		// 戻り値で分岐
		if(out.toString().equals("null") || out.toString().equals("") || Integer.valueOf(out.toString()) == 0){
			// レセコン新規患者登録画面を開く
			this.rezeptLinkUrl = this.hmma02804Logic.getRezeptLinkAddNewUrl(
					this.getHansokuUserDto().getCompanyCd(),
					this.officeCd,
					kokyakuDto,
					this.insuranceKbn);
		}else{
			// レセコン来院入力画面を開く
			this.rezeptLinkUrl = this.hmma02804Logic.getRezeptLinkEcalLoginUrl(
					this.getHansokuUserDto().getCompanyCd(), this.officeCd, kokyakuDto.getKyaPrimaryKokyakuCd(), this.insuranceKbn);
		}

		if(this.newReservationFlg){
			doInsert();
		}else{
			doUpdate();
		}

		return null;
	}

	/**
	 * レセコン画面へ遷移可能か否か
	 * @return
	 */
	public boolean isOpenRezeptLink(){
		return this.rezeptLinkUrl == null || this.rezeptLinkUrl.equals("") ? false : true;
	}

	/**
	 * 新規顧客登録からの遷移か否か
	 * @return
	 */
	public boolean isAddKokyakuInsert(){
		if(GrFile.getFnameFromUrl(this.previousViewId).equals("hmma02803.html") && !this.kokyakuRegistLinkFlag){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 同行者追加
	 * @return
	 */
	public Class<?> doHmma02823() throws ParseException{

		if(!this.isCustomizeReservationAccompanyInquiries()) {
			return null;
		}

		//予約可能時間、予約開始終了時間設定
		this.setStartEndTime();

		//予約日付チェック
		if (isReservateDateErr()) {
			return null;
		}

		//担当者が一人の場合は画面から入力した予約時間を設定
		setTimeToStuff();

		this.selectTime = GrDate.timestampToStr(this.reservationStartTime, "HH:mm");

		//編集用に同行者リストを複製する
		this.reservationAccompanyEditItems = new ArrayList<ReservationAccompanyDto>(this.reservationAccompanyItems);

		this.hmma02823Hmma02824BackHmma02825Flag = false;

		return Hmma02823Page.class;
	}

	/**
	 * 同行者編集
	 * @return
	 */
	public Class<?> doHmma02825() throws ParseException{

		if(!this.isCustomizeReservationAccompanyInquiries()) {
			return null;
		}

		//予約可能時間、予約開始終了時間設定
		this.setStartEndTime();

		//予約日付チェック
		if (isReservateDateErr()) {
			return null;
		}

		//担当者が一人の場合は画面から入力した予約時間を設定
		setTimeToStuff();

		this.selectTime = GrDate.timestampToStr(this.reservationStartTime, "HH:mm");

		//編集用に同行者リストを複製する
		this.reservationAccompanyEditItems = new ArrayList<ReservationAccompanyDto>(this.reservationAccompanyItems);

		return Hmma02825Page.class;
	}

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/

//	/**
//	 * HMMA用のレイアウトHTML指定
//	 * @return
//	 */
//	public String getLayout(){
//
//		return HmConst.HMMA_LAYOUT_HTML;
//	}

	/**
	 * 同行者編集ボタンが有効か？
	 * @return
	 */
	public boolean isDoHmma02825LinkEnabled() {

		//同行者とLM同行者の件数
		int accompanyCount = 0;

		//同行者の件数
		if(this.reservationAccompanyItems != null) {
			accompanyCount += this.reservationAccompanyItems.size();
		}

		//編集時のみ予約同行者LMを取得する（追加時はLMからの予約ではないためデータは存在しない）
		if(Hmma028Page.RESERVATION_DIALOG_KBN_EDIT.equals(this.reservationDialogKbn)) {
			//LM同行者の件数
			List<ReservationAccompanyLmDto> reservationAccompanyLmList = this.hmma02804Logic.getReservationAccompanyLm(this.getHansokuUserDto().getCompanyCd(), this.officeCd, this.termId, this.reservationCd);
			if(reservationAccompanyLmList != null) {
				accompanyCount += reservationAccompanyLmList.size();
			}
		}

		//同行者かLM同行者が1件以上ある場合
		if(accompanyCount > 0) {
			return true;
		}else {
			return false;
		}
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * 会計済み
	 * @return
	 */
	public boolean iscompleted() {

		if(Hmma028Page.RESERVATION_DIALOG_KBN_EDIT.equals(this.reservationDialogKbn) && completedFlag){
			return true;
		}

		return false;
	}

	/**
	 * 削除ボタン
	 * @return
	 */
	public String getdoDeleteLnkClass() {

		if (iscompleted()) {
			// return "btn btn_9c_disabled";
			return "btn btn_5c_disabled";
		} else {
			// return "btn btn_9c";
			return "btn btn_5c";
		}
	}

	/**
	 * 削除ボタン
	 * @return
	 */
	public String getdoDeleteLnkOnclick() {

		if (iscompleted()) {
			return "";
		} else {
			return "if(window.confirm('予約を取り消します。よろしいですか？'))linkSubmit('doDelete');";
		}
	}

	/**
	 * 変更ボタン
	 * @return
	 */
	public String getdoUpdateLnkClass() {

		if (iscompleted()) {
			return "btn btn_large1_disabled bold";
		} else {
			return "btn btn_large1 bold";
		}
	}

	/**
	 * 変更ボタン
	 * @return
	 */
	public String getdoUpdateLnkOnclick() {

		if (iscompleted()) {
			return "";
		} else {
			return "registUpdate();";
		}
	}

	/**
	 * 商品グループ iFrame Src
	 * @return URL
	 */
	public String getgroupFrameSrc() {
		return "./hmma02810.html";

	}

	/**
	 * 商品 iFrame Src
	 * @return URL
	 */
	public String getgoodsFrameSrc() {
		return "./hmma02811.html";

	}

	/**
	 * ロジッククラスを取得する
	 */
	@Override
	protected Hmma028RegistReservationLogic getLogicClass() {
		return hmma02804Logic;
	}

	/**
	 * 電子カルテアプリ起動用リンク
	 * @return
	 */
	public String getKarteLinkHref(){
		try {
			HansokuUserDto huDto = this.getHansokuUserDto();
			return this.hmma02804Logic.getKarteAppLinkUrl(huDto.getCompanyCd(), this.officeCd, this.termId, this.reservationCd, huDto.getHaUserId());
		} catch (IOException e) {
			return null;
		}
	}

	public String getSelectFrameHeight(){
		if(this.rezeptLinkMode){
			return "75";
		}else{
			return "117";
		}
	}

	/**
	 * 顧客情報へボタンのクラス
	 * @return
	 */
	public String getDoKokyakuLinkStyleClass(){
		if(this.kokyakuCd != null){
			return "btn btn_5c";
		}else{
			return "btn btn_5c_disabled";
		}
	}

	/**
	 * 顧客情報へボタンのオンクリック
	 * @return
	 */
	public String getDoKokyakuLinkOnclick(){
		if(this.kokyakuCd != null){
			if(this.newReservationFlg){
				return "registInsertAndKokyaku();";
			}else{
				if(iscompleted()){
					return "kokyakuLink();";
				}else{
					return "registUpdateAndKokyaku();";
				}
			}
		}else{
			return null;
		}
	}

	/**
	 * 顧客HPアドレスが設定されているか否か
	 * @return
	 */
	public boolean isKyaHpUrl() {
		if (null == this.kyaHpUrl) {
			return false;
		} else if (0 == this.kyaHpUrl.length() ) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * 顧客HPアドレス取得(ダイナミックプロパティ)
	 * @return 顧客HPアドレス文字列
	 */
	public String getKyaHpUrlLinkHref() {
		return this.kyaHpUrl;
	}

	/**
	 * 同行者編集ボタンのアイコンのスタイル
	 * @return
	 */
	public String getDoHmma02825EditiconStyle() {

		//同行者の件数
		int accompanyCount = 0;
		if(this.reservationAccompanyItems != null) {
			accompanyCount += this.reservationAccompanyItems.size();
		}

		//LM同行者の件数
		int accompanyLmCount = 0;
		//編集時のみ予約同行者LMを取得する（追加時はLMからの予約ではないためデータは存在しない）
		if(Hmma028Page.RESERVATION_DIALOG_KBN_EDIT.equals(this.reservationDialogKbn)) {
			//LM同行者の件数
			List<ReservationAccompanyLmDto> reservationAccompanyLmList = this.hmma02804Logic.getReservationAccompanyLm(this.getHansokuUserDto().getCompanyCd(), this.officeCd, this.termId, this.reservationCd);
			if(reservationAccompanyLmList != null) {
				accompanyLmCount += reservationAccompanyLmList.size();
			}
		}

		//LM同行者の件数より同行者の件数が少ない場合にのみ表示する
		if(accompanyCount < accompanyLmCount) {
			return "";
		}else {
			return "display:none;";
		}

	}

}
