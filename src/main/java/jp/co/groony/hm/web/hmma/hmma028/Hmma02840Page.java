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
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

import javax.net.ssl.HttpsURLConnection;

import org.apache.log4j.Logger;
import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CustomizeReservationReceptDao;
import jp.co.groony.hm.dto.CustomizeReservationReceptDto;
import jp.co.groony.hm.dto.CustomizeReservationReceptLogicDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesDto;
import jp.co.groony.hm.dto.SalesExpHistoryDto;
import jp.co.groony.hm.dto.SalesHistoryDto;
import jp.co.groony.hm.logic.CustomizeReservationReceptLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.hm.web.hmma.hmma090.Hmma09000Logic;
import jp.co.groony.hm.web.hmma.hmma090.Hmma090H1Logic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrLooseTrustHttpsURLConnection;
import jp.co.groony.util.GrStr;

/**
 * 予約管理-複数予約 ダイアログ
 * @author maetani
 */
public class Hmma02840Page extends AbsHmma028RegistReservationPage {

/*----------------------------------------------*/
/* デバッグ用									*/
/*----------------------------------------------*/

	/**
	 * ログ出力（trueのみ）
	 */
	final boolean dbgLogFlg = true;

	private static Logger clog = Logger.getLogger(Hmma02840Page.class);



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


	// 2019/3/29 追加(start)
	/**
	 * 検索条件店舗グループコード（ajaxパラメータ）
	 */
	@PageScope
	public String ajaxSchTenpoGroup;

	/**
	 * 検索条件担当ID（ajaxパラメータ）
	 */
	@PageScope
	public String ajaxTantouId;

	/**
	 * 選択した日付の年（ajaxパラメータ）
	 */
	@PageScope
	public String ajaxOpenDateYear;

	/**
	 * 選択した日付の月（ajaxパラメータ）
	 */
	@PageScope
	public String ajaxOpenDateMonth;

	/**
	 * 表示一覧数（ajaxパラメータ）
	 */
	@PageScope
	public Integer ajaxListLimit;

	/**
	 * 顧客HPアドレス
	 */
	@PageScope
	public String kyaHpUrl;

	/**
	 * 表示一覧月数（ajaxパラメータ）
	 */
	@PageScope
	public Integer ajaxListMonth;

	// 2019/3/29 追加(end)


	// 2019/6/3 追加(start)
	/**
	 * 商品名
	 */
//	@SubapplicationScope
//	public List<String> goodsNameItems;

	// 2019/7/12 表示用商品一覧 added(start)
	// 下記理由より、複数予約時の商品一覧を別途作成とした
	// ・商品一覧を加工しても反映されないこと
	// ・複数予約独自のため他への加工影響を最小限にするため
	/**
	 * 商品名
	 */
	@SubapplicationScope
	public List<String> prtGoodsNameItems;

	public String prtGoodsName;
	// 2019/7/12 表示用商品一覧 added(end)

	public String goodsName;


	// 2019/7/18 複数予約での商品登録用配列(start)
	/**
	 * 商品ID（複数予約）
	 */
	@SubapplicationScope
	public List<String> insGoodsIdItems;

	/**
	 * 商品グループ（複数予約）
	 */
	@SubapplicationScope
	public List<String> insGroupIdItems;

	/**
	 * 商品名（複数予約）
	 */
	@SubapplicationScope
	public List<String> insGoodsNameItems;
	// 2019/7/18 複数予約での商品登録用配列(end)



	// 2019/8/1 表示用担当者名一覧 added(start)
	// 下記理由より、複数予約時の商品一覧を別途作成とした
	// ・商品一覧を加工しても反映されないこと
	// ・複数予約独自のため他への加工影響を最小限にするため
	/**
	 * 商品名
	 */
	@SubapplicationScope
	public List<String> prtTantouNameItems;

	public String prtTantouName;
	// 2019/8/1 表示用担当者名一覧 added(end)


	/*
	 * 予約関連日時予備（処理都合）
	 */
	@SubapplicationScope
	public List<MultiReservationDateTimeDto> bak_tantouIdItems;

	/*
	 * 複数予約でのフラグ退避
	 */
	public boolean multiImpossibleReserveConfirmedFlg;
	public boolean multiConfirmedHelpMessageFlg;
	public boolean multiConfirmedHelpOutTimeMessageFlg;
	public boolean multiNoFreeStaffConfirmedFlg;
	public boolean multiNgOverLimitAllConfirmedFlg;
	public boolean multiNgOverSeatConfirmedFlg;
	public boolean multiNgServiceGoodsConfirmedFlg;
	public boolean multiEquipmentConfirmedFlg;
	public boolean multiOffHourConfirmedFlg;
	public boolean multiMedicalIntervalConfirmedFlg;

	public String multiReserveMessage;
	public String multiReserveHelpConfirmMessage;
	public String multiReserveHelpOutTimeConfirmMessage;
	public String multiNoFreeStaffConfirmMessage;
	public String multiNgOverLimitAllConfirmMessage;
	public String multiNgOverSeatConfirmMessage;
	public String multiNgServiceGoodsConfirmMessage;
	public String multiEquipmentConfirmMessage;
	public String multiOffHourConfirmMessage;
	public String multiMedicalIntervalConfirmMessage;

	@SubapplicationScope
	public String multiAlertMessage;

	public boolean multiValidateFlg;


	/*
	 * 時間関連
	 */
	@TimestampConverter(pattern="HH:mm",target="doInsertMulti,doHmma02840")
	public Timestamp multiReservationStartTime;

	@TimestampConverter(pattern="HH:mm",target="doInsertMulti,doHmma02840")
	public Timestamp multiReservationEndTime;

	@TimestampConverter(pattern="HH:mm",target="doInsertMulti,doHmma02840")
	public Timestamp oldMultiReservationEndTime;

	@TimestampConverter(pattern="yyyy/MM/dd",target="doInsertMulti,doHmma02840")
	public Timestamp multiReservationDate;

	public Integer multiReservationUnitTime;
	// 2019/6/3 追加(end)


	/*
	 * 複数予約情報 2019/5/9
	 * ******************************************** 2019//6/20 こちらに移動
	 */
	@SubapplicationScope
	public List<MultiReservationDto> multiReservationDtoItems;

	@SubapplicationScope
	public List<String> multiReservationDateTimeItems;

	public String multiReservationDateTimeString;

	public String multiReservationLastDateString;

	public String oldStrReservationStartTime;
	public String oldStrReservationEndTime;

	public Long diffLongReservationTime;

	public Integer multiReservationListLimit;

	public String workMultiReservationListLimit;

	public Integer multiReservationListMonth;

	public String workMultiReservationListMonth;

	// 2019/4/29 追加
	/**
	 * 試験用（トグル動作）
	 */
	public boolean ajaxTestFlg = false;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma028_hmma02840";		// **** 画面ID変更 2019/3/26

	/**
	 * 画面ロジック
	 */
	public transient Hmma02800Logic hmma02800Logic;		// 予約単位時間取得用
	public transient Hmma02804Logic hmma02804Logic;
	public transient Hmma02810Logic hmma02810Logic;
	public transient Hmma02840Logic hmma02840Logic;
	public transient CustomizeReservationReceptLogic hmReservationReceptLogic;
	public transient CustomizeReservationReceptDao customizeReservationReceptDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 一覧画面遷移
	 * @return
	 */
	// @TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_02400)
	public Class<?> doHmma02804() {

		//一覧画面に遷移
		return Hmma02804Page.class;
	}



	// 2019/5/10 処理を簡略したため、不要。（現時点では残すが、最終的に削除する）
	// 2019/4/29 added(start)
	/**
	 * 予約日一覧取得（複数予約用）
	 *
	 * @return
	 */
	public boolean ajaxGetMultiReservationDate() {

		if (null == this.ajaxSchTenpoGroup || this.ajaxOpenDateYear == null || this.ajaxOpenDateMonth == null)
			throw new SRuntimeException("Eapp0001");

		if(ajaxTestFlg == false){
			ajaxTestFlg = true;
		} else {
			ajaxTestFlg = false;
		}

		return ajaxTestFlg;

	}
	// 2019/4/29 added(end)



	// 2019/5/15 added(end)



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

		if(dbgLogFlg) clog.debug("[Hmma02840Page]" + "intialize:start");

		// 2019/6/10 移動（初期化）画面確認後に再処理エラー対処→戻す（ここから外す）
		// multiReservationDtoItems = new ArrayList<MultiReservationDto>();

		//Put null in mileageName
		this.mileageName = null;

		// １ヶ月表示件数（標準（設定無し）は100件
		this.workMultiReservationListLimit = this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.HMMA_RESERVATION_MULTI_LIST_LIMIT);
		if(this.workMultiReservationListLimit == null){
			this.multiReservationListLimit = HmConst.HMMA_RESERVATION_MULTI_LIST_LIMIT_DEF;
		} else {
			this.multiReservationListLimit = Integer.parseInt(this.workMultiReservationListLimit);
		}

		// 表示月数（標準（設定無し）は３ヶ月分：当月、翌月、翌々月）
		this.workMultiReservationListMonth = this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.HMMA_RESERVATION_MULTI_LIST_MONTH);
		if(this.workMultiReservationListMonth == null){
			this.multiReservationListMonth = HmConst.HMMA_RESERVATION_MULTI_LIST_MONTH_DEF;
		} else {
			this.multiReservationListMonth = Integer.parseInt(this.workMultiReservationListMonth);
		}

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
		}

		// 画面権限のチェック
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto,PAGE_ID, PAGE_ID)) {
//			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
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

		/** # 2825 ryu_noguchi add start	 */
		this.mailSendflg = this.hmma02804Logic.getReservationMailSend(this.hansokuUserDto.getCompanyCd(), this.officeCd);
		/** # 2825 ryu_noguchi add end		 */

		this.reservationDispFlg = true;
		this.tentativeFlg = false;

		//レセコン連携モードの取得
		this.rezeptLinkMode = this.hmma02804Logic.getRezeptLinkMode(this.getHansokuUserDto().getCompanyCd(), this.officeCd);

		//レセコン連携の予約登録時に保険区分のアラートを表示するか否かの取得
		this.rezeptLinkAlert = this.hmma02804Logic.getRezeptLinkAlert(this.getHansokuUserDto().getCompanyCd(), this.officeCd);

		this.insuranceKbnItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_INSURANCE_KBN);

		//閉じた後顧客情報開くフラグオフ
		this.kokyakuLinkFlag = false;

		//予約追加
		if(Hmma028Page.RESERVATION_DIALOG_KBN_NEW.equals(this.reservationDialogKbn)){
			if(dbgLogFlg) clog.debug("[Hmma02840Page]" + "intialize新規予約start");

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

   			// 2019/9/6 added(start)
   			// 新規予約でかつ初回は予約詳細画面での指定日時を１件登録
   			if( GrFile.getFnameFromUrl(this.previousViewId).equals("hmma02804.html") ){
   				// reservationDate → 日付のみ
   				// reservationStartTime → 時刻のみ
   				// reservationEndTime → 時刻のみ
   				// String a = GrDate.timestampToStr(this.reservationDate, "yyyy/MM/dd");
   				// String b = GrDate.timestampToStr(this.reservationStartTime, "HH:mm");
   				// String c = GrDate.timestampToStr(this.reservationEndTime, "HH:mm");

   				this.multiReservationDateTimeString = GrDate.timestampToStr(this.reservationDate, "yyyy/MM/dd") + "-"
   														+ GrDate.timestampToStr(this.reservationStartTime, "HH:mm") + "-"
   														+ GrDate.timestampToStr(this.reservationEndTime, "HH:mm");
   				// 初回のみ下記のように日時を１件追加する（予約詳細画面で選択済日時）
   				// 2019/09/03-14:30-15:00
   			}
   			// 2019/9/6 added(end)


   			if(dbgLogFlg) clog.debug("[Hmma02840Page]" + "intialize新規予約end");

		}
		//予約編集
		else if(Hmma028Page.RESERVATION_DIALOG_KBN_EDIT.equals(this.reservationDialogKbn)){
			if(dbgLogFlg) clog.debug("[Hmma02840Page]" + "intialize予約編集");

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
					|| GrFile.getFnameFromUrl(this.previousViewId).equals("hmma02804.html") || GrFile.getFnameFromUrl(this.previousViewId).equals("hmma02840.html")) {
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

			if(dbgLogFlg) clog.debug("[Hmma02840Page]" + "intialize予約編集");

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

		// 現在の初期時間複写（複数予約の時間差計算のため）(start)
		oldStrReservationStartTime = GrDate.timestampToStr(reservationStartTime, "HH:mm");
		oldStrReservationEndTime = GrDate.timestampToStr(reservationEndTime, "HH:mm");
		// 現在の初期時間複写（複数予約の時間差計算のため）(end)

		// 予約詳細より複数予約へ
		multiReservationStartTime = reservationStartTime;
		multiReservationEndTime = reservationEndTime;
		multiReservationDate = reservationDate;

		// 予約単位時間取得
		multiReservationUnitTime = this.hmma02800Logic.getReservationUnitTime(this.getHansokuUserDto().getCompanyCd(), this.officeCd);

		// 2019/6(start)
		// 該当しない商品についての注文不可とする
		// ReservationLogic.GOODS_CANCEL_STR（キャンセル）の設定
		// 商品名を「空欄」にする
		Integer del_cnt = 0;
		int i =0;
		int i_max;
		// 2019/7/10 goodsIdItemsがnullの時の判定追加
		/*
		if(goodsIdItems != null){
			i_max = goodsIdItems.size();
			for(i = 0 ; i < i_max ; i++){
			    if (hmma02840Logic.chkGoodsTicket(this.getHansokuUserDto().getCompanyCd(), goodsIdItems.get(i))) {
			    	goodsIdItems.set(i, ReservationLogic.GOODS_CANCEL_STR);		// 選択していない扱いとする
			    	goodsNameItems.set(i,"");	// 名前を削除
			    	del_cnt++;
			    }

			}
			goodsIdItemsCnt -= del_cnt;
			if(goodsIdItemsCnt < 0){
				goodsIdItemsCnt = 0;
			}
		}
		*/

		// 2019/7/12 変更(start)
/*
		int del_num_a = -1;
		int del_num_b = -1;

		if(goodsIdItems != null){
			i_max = goodsIdItems.size();
			for(i = 0 ; i < i_max ; i++){
			    if (hmma02840Logic.chkGoodsTicket(this.getHansokuUserDto().getCompanyCd(), goodsIdItems.get(i))) {
			    	if(del_num_a == -1){
			    		del_num_a = i;
			    	} else if(del_num_b == -1){
			    		del_num_b = i;
			    	}
			    	del_cnt++;
			    }
			}

			if(del_num_a >= 0){
				goodsIdItems.remove(del_num_a);
				groupIdItems.remove(del_num_a);
				goodsNameItems.remove(del_num_a);
			}

			if(del_num_b >= 0){
				goodsIdItems.remove(del_num_b);
				groupIdItems.remove(del_num_b);
				goodsNameItems.remove(del_num_b);
			}

			goodsIdItemsCnt -= del_cnt;
			if(goodsIdItemsCnt < 0){
				goodsIdItemsCnt = 0;
			}
		}
*/
		// prtGoodsNameItems = new;
		prtGoodsNameItems = new ArrayList<String>();
		String oneGoodsName;

		// 2019/8/16 updated
		if(goodsIdItems != null){
			i_max = goodsIdItems.size();
			for(i = 0 ; i < i_max ; i++){
			    oneGoodsName = hmma02840Logic.getGoodsNameNotTicket(this.getHansokuUserDto().getCompanyCd(), goodsIdItems.get(i));
			    if(oneGoodsName != null){
			    	prtGoodsNameItems.add(oneGoodsName);
			    }
			}
		}

		// 顧客取得
		KokyakuDto kokyakuDto = this.hmma02840Logic.selectKokyaku(this.getHansokuUserDto().getCompanyCd(),
				this.kokyakuCd);
		// 顧客取得できなかった場合（基本的にありえないはず）
		if (kokyakuDto == null) {
			// ダイアログウィンドウを閉じる
			this.windowCloseFlg = true;
			this.specificEquipmentUseFlg = false;
			return;
		}
		// 顧客のHPアドレスを保持する
		this.kyaHpUrl = kokyakuDto.getKyaHpUrl();

		// 2019/7/12 変更(end)

		// 2019/8/1 added(start)・・・追加しない
		// tantouIdItems
		// 担当IDを付与
/*
		prtTantouNameItems = new ArrayList<String>();

		if(prtTantouNameItems != null){
			i_max = tantouIdItems.size();
			for(i = 0 ; i < i_max ; i++){
				prtTantouNameItems.add(tantouIdItems.get(i).get);
			}
		}
*/
		// 2019/8/1 added(end)

		// 2019/6(end)

		// 複数予約用での確認済みフラグ初期化
		this.multiImpossibleReserveConfirmedFlg = false;
		this.multiConfirmedHelpMessageFlg = false;
		this.multiConfirmedHelpOutTimeMessageFlg = false;
		this.multiNoFreeStaffConfirmedFlg = false;
		this.multiNgOverLimitAllConfirmedFlg = false;
		this.multiNgOverSeatConfirmedFlg = false;
		this.multiNgServiceGoodsConfirmedFlg = false;
		this.multiEquipmentConfirmedFlg = false;
		this.multiOffHourConfirmedFlg = false;
		this.multiMedicalIntervalConfirmedFlg = false;

		this.multiReserveMessage = "";
		this.multiReserveHelpConfirmMessage = "";
		this.multiReserveHelpOutTimeConfirmMessage = "";
		this.multiNoFreeStaffConfirmMessage = "";
		this.multiNgOverLimitAllConfirmMessage = "";
		this.multiNgOverSeatConfirmMessage = "";
		this.multiNgServiceGoodsConfirmMessage = "";
		this.multiEquipmentConfirmMessage = "";
		this.multiOffHourConfirmMessage = "";
		this.multiMedicalIntervalConfirmMessage = "";

		this.multiAlertMessage = "";

		this.multiValidateFlg = true;

		// 下記は既存箇所
		this.rezeptLinkUrl = "";

		if(dbgLogFlg) clog.debug("[Hmma02840Page]" + "intialize:end");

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



	// *******************************************************************************************


	/*
	 * （追加）複数予約チェック（個別）
	 */
	protected boolean chkMultiFlg(boolean multiFlg, boolean validateFlg){
		boolean flg = false;		// multiFlg = falseのときはfalse

		if(multiFlg && validateFlg){
			// multiFlgとvalidateFlgの双方がtrueの時のみ
			flg = true;
		}

		return flg;
	}

	/*
	 * （追加）複数予約チェック（個別）
	 */
	protected Boolean chkMultiBooleanFlg(Boolean multiFlg, Boolean validateFlg){
		Boolean flg = null;		// multiFlg = falseのときはfalse

		if(multiFlg && validateFlg){
			// multiFlgとvalidateFlgの双方がtrueの時のみ
			flg = true;
		}

		if(multiFlg == false || validateFlg == false){
			flg = false;
		}

		return flg;
	}



	/*
	 * （追加）複数予約チェック（表示文字列）
	 */
	protected String getMsgValidateMulti(String strAllMsg, String strMsg, Integer intMode){
	//	protected String getMsgValidateMulti(String strMsg, Integer intMode){
		String retMsg = "";

		if(strMsg != null && !strMsg.isEmpty()){
		// if(strMsg != null){
			if(intMode == 1){
				if(strAllMsg != null && !strAllMsg.isEmpty()){
					retMsg += "\r\n";
					retMsg += "\r\n";
				}
				retMsg += "【予約日：";
				retMsg += GrDate.timestampToStr(this.reservationDate, "yyyy/MM/dd");
				retMsg += "について】";
				retMsg += "\r\n";
			}

			retMsg += strMsg;
		} else if(strAllMsg != null && !strAllMsg.isEmpty()){
			// 以前は無し
			retMsg = strAllMsg;
		}

		return retMsg;
	}



	/*
	 * （追加）複数予約チェック
	 */
	protected boolean validateMulti() throws Exception {
		// boolean flg = false;
		// 以前のvalidateMultiとは異なる
		boolean flg = true;		// １つでも戻り値がNG時はfalse
		boolean one_flg = false;

		Long bakReservationCd;	// 2019/8/9 added 退避用

		int i = 0;

		int i_max = multiReservationDtoItems.size();

		if(dbgLogFlg) clog.debug("[Hmma02840Page]" + "validateMulti:start");

	/*
		for(i = 0 ; i < i_max ; i++){			// **** テストは２件 添え字は0と1
		// for(i = 0 ; i < 2 ; i++){			// **** テストは２件 添え字は0と1
		// for(i = 0 ; i < 10 ; i++){

			getReservationMulti(i);

			one_flg = validate();
			if(!one_flg){
				flg = false;
			}

			setReservationMultiFlg(i);
		}
	*/

		// 2019/8/9 added 一時、予約番号を退避してnull（新規とする）
		bakReservationCd = this.reservationCd;
		this.reservationCd = null;

		one_flg = validate();

		// 2019/8/9 added 一時、予約番号を取得
		this.reservationCd = bakReservationCd;

		// 戻りフラグ処理
		this.multiImpossibleReserveConfirmedFlg = chkMultiFlg(this.multiImpossibleReserveConfirmedFlg, this.impossibleReserveConfirmedFlg);
		this.multiConfirmedHelpMessageFlg = chkMultiFlg(this.multiConfirmedHelpMessageFlg, this.confirmedHelpMessageFlg);
		this.multiConfirmedHelpOutTimeMessageFlg = chkMultiFlg(this.multiConfirmedHelpOutTimeMessageFlg, this.confirmedHelpOutTimeMessageFlg);
		this.multiNoFreeStaffConfirmedFlg = chkMultiFlg(this.multiNoFreeStaffConfirmedFlg, this.noFreeStaffConfirmedFlg);
		this.multiNgOverLimitAllConfirmedFlg = chkMultiFlg(this.multiNgOverLimitAllConfirmedFlg, this.ngOverLimitAllConfirmedFlg);
		this.multiNgOverSeatConfirmedFlg = chkMultiFlg(this.multiNgOverSeatConfirmedFlg, this.ngOverSeatConfirmedFlg);
		this.multiNgServiceGoodsConfirmedFlg = chkMultiFlg(this.multiNgServiceGoodsConfirmedFlg, this.ngServiceGoodsConfirmedFlg);
		this.multiEquipmentConfirmedFlg = chkMultiFlg(this.multiEquipmentConfirmedFlg, this.equipmentConfirmedFlg);
		this.multiOffHourConfirmedFlg = chkMultiFlg(this.multiOffHourConfirmedFlg, this.offHourConfirmedFlg);
		this.multiMedicalIntervalConfirmedFlg = chkMultiBooleanFlg(this.multiMedicalIntervalConfirmedFlg, this.medicalIntervalConfirmedFlg);

		/*
		this.multiReserveMessage += ("\r\n" + this.reserveMessage);
		this.multiReserveHelpConfirmMessage += ("\r\n" + this.reserveHelpConfirmMessage);
		this.multiReserveHelpOutTimeConfirmMessage += ("\r\n" + this.reserveHelpOutTimeConfirmMessage);
		this.multiNoFreeStaffConfirmMessage += ("\r\n" + this.noFreeStaffConfirmMessage);
		this.multiNgOverLimitAllConfirmMessage += ("\r\n" + this.ngOverLimitAllConfirmMessage);
		this.multiNgOverSeatConfirmMessage += ("\r\n" + this.ngOverSeatConfirmMessage);
		this.multiNgServiceGoodsConfirmMessage += ("\r\n" + this.ngServiceGoodsConfirmMessage);
		this.multiEquipmentConfirmMessage += ("\r\n" + this.equipmentConfirmMessage);
		this.multiOffHourConfirmMessage += ("\r\n" + this.offHourConfirmMessage);
		this.multiMedicalIntervalConfirmMessage += ("\r\n" + this.medicalIntervalConfirmMessage);
		*/
		/*
		this.multiReserveMessage += getMsgValidateMulti(this.reserveMessage, 1);
		this.multiReserveHelpConfirmMessage += getMsgValidateMulti(this.reserveHelpConfirmMessage, 1);
		this.multiReserveHelpOutTimeConfirmMessage += getMsgValidateMulti(this.reserveHelpOutTimeConfirmMessage, 1);
		this.multiNoFreeStaffConfirmMessage += getMsgValidateMulti(this.noFreeStaffConfirmMessage, 1);
		this.multiNgOverLimitAllConfirmMessage += getMsgValidateMulti(this.ngOverLimitAllConfirmMessage, 1);
		this.multiNgOverSeatConfirmMessage += getMsgValidateMulti(this.ngOverSeatConfirmMessage, 1);
		this.multiNgServiceGoodsConfirmMessage += getMsgValidateMulti(this.ngServiceGoodsConfirmMessage, 1);
		this.multiEquipmentConfirmMessage += getMsgValidateMulti(this.equipmentConfirmMessage, 1);
		this.multiOffHourConfirmMessage += getMsgValidateMulti(this.offHourConfirmMessage, 1);
		this.multiMedicalIntervalConfirmMessage += getMsgValidateMulti(this.medicalIntervalConfirmMessage, 1);

		this.multiAlertMessage += getMsgValidateMulti(this.alertMessage, 1);
		*/
		this.multiReserveMessage += getMsgValidateMulti(this.multiReserveMessage, this.reserveMessage, 1);
		this.multiReserveHelpConfirmMessage += getMsgValidateMulti(this.multiReserveHelpConfirmMessage, this.reserveHelpConfirmMessage, 1);
		this.multiReserveHelpOutTimeConfirmMessage += getMsgValidateMulti(this.multiReserveHelpOutTimeConfirmMessage, this.reserveHelpOutTimeConfirmMessage, 1);
		this.multiNoFreeStaffConfirmMessage += getMsgValidateMulti(this.multiNoFreeStaffConfirmMessage, this.noFreeStaffConfirmMessage, 1);
		this.multiNgOverLimitAllConfirmMessage += getMsgValidateMulti(this.multiNgOverLimitAllConfirmMessage, this.ngOverLimitAllConfirmMessage, 1);
		this.multiNgOverSeatConfirmMessage += getMsgValidateMulti(this.multiNgOverSeatConfirmMessage, this.ngOverSeatConfirmMessage, 1);
		this.multiNgServiceGoodsConfirmMessage += getMsgValidateMulti(this.multiNgServiceGoodsConfirmMessage, this.ngServiceGoodsConfirmMessage, 1);
		this.multiEquipmentConfirmMessage += getMsgValidateMulti(this.multiEquipmentConfirmMessage, this.equipmentConfirmMessage, 1);
		this.multiOffHourConfirmMessage += getMsgValidateMulti(this.multiOffHourConfirmMessage, this.offHourConfirmMessage, 1);
		this.multiMedicalIntervalConfirmMessage += getMsgValidateMulti(this.multiMedicalIntervalConfirmMessage, this.medicalIntervalConfirmMessage, 1);

		this.multiAlertMessage += getMsgValidateMulti(this.multiAlertMessage, this.alertMessage, 1);

		if(!one_flg){
			this.multiValidateFlg = false;
		}

		if(dbgLogFlg) clog.debug("[Hmma02840Page]" + "validateMulti:end");

		return flg;
	}


	/*
	 * （追加）複数予約チェック
	 */
	protected boolean validateMultiAll() throws Exception {
		// validateMulti処理後
		// 全てのvalidateMulti処理後に全フラグ判定を実施する
		boolean flg = this.multiValidateFlg;

		if(dbgLogFlg) clog.debug("[Hmma02840Page]" + "validateMultiAll:start");

		this.impossibleReserveConfirmedFlg = this.multiImpossibleReserveConfirmedFlg;

		this.confirmedHelpMessageFlg = this.multiConfirmedHelpMessageFlg;
		this.confirmedHelpOutTimeMessageFlg = this.multiConfirmedHelpOutTimeMessageFlg;
		this.noFreeStaffConfirmedFlg = this.multiNoFreeStaffConfirmedFlg;
		this.ngOverLimitAllConfirmedFlg = this.multiNgOverLimitAllConfirmedFlg;
		this.ngOverSeatConfirmedFlg = this.multiNgOverSeatConfirmedFlg;
		this.ngServiceGoodsConfirmedFlg = this.multiNgServiceGoodsConfirmedFlg;
		this.equipmentConfirmedFlg = this.multiEquipmentConfirmedFlg;
		this.offHourConfirmedFlg = this.multiOffHourConfirmedFlg;
		this.medicalIntervalConfirmedFlg = this.multiMedicalIntervalConfirmedFlg;

		/*
		this.multiReserveMessage += ("\r\n" + this.reserveMessage);
		this.multiReserveHelpConfirmMessage += ("\r\n" + this.reserveHelpConfirmMessage);
		this.multiReserveHelpOutTimeConfirmMessage += ("\r\n" + this.reserveHelpOutTimeConfirmMessage);
		this.multiNoFreeStaffConfirmMessage += ("\r\n" + this.noFreeStaffConfirmMessage);
		this.multiNgOverLimitAllConfirmMessage += ("\r\n" + this.ngOverLimitAllConfirmMessage);
		this.multiNgOverSeatConfirmMessage += ("\r\n" + this.ngOverSeatConfirmMessage);
		this.multiNgServiceGoodsConfirmMessage += ("\r\n" + this.ngServiceGoodsConfirmMessage);
		this.multiEquipmentConfirmMessage += ("\r\n" + this.equipmentConfirmMessage);
		this.multiOffHourConfirmMessage += ("\r\n" + this.offHourConfirmMessage);
		this.multiMedicalIntervalConfirmMessage += ("\r\n" + this.medicalIntervalConfirmMessage);
		*/

		this.alertMessage = this.multiAlertMessage;
		this.reserveMessage = this.multiReserveMessage;
		this.reserveHelpConfirmMessage = this.multiReserveHelpConfirmMessage;
		this.reserveHelpOutTimeConfirmMessage = this.multiReserveHelpOutTimeConfirmMessage;
		this.noFreeStaffConfirmMessage = this.multiNoFreeStaffConfirmMessage;
		this.ngOverLimitAllConfirmMessage = this.multiNgOverLimitAllConfirmMessage;
		this.ngOverSeatConfirmMessage = this.multiNgOverSeatConfirmMessage;
		this.ngServiceGoodsConfirmMessage = this.multiNgServiceGoodsConfirmMessage;
		this.equipmentConfirmMessage = this.multiEquipmentConfirmMessage;
		this.offHourConfirmMessage = this.multiOffHourConfirmMessage;
		this.medicalIntervalConfirmMessage = this.multiMedicalIntervalConfirmMessage;

		if(dbgLogFlg) clog.debug("[Hmma02840Page]" + "validateMultiAll:end");

		return flg;
	}



	/*
	 * （試験追加）複数予約チェック前のフラグ初期化処理
	 */
	protected void setValidateResetFlg() throws Exception{
		// validate実施前の結果フラグ初期化のため

		// **** 個別フラグの取得
		// validateメソッド処理後の結果フラグを代入する

		// **** initializeメソッドより引用(start) ****
		// この部分にてフラグ初期化（予約１件ごとの設定が必要のため）

		if(dbgLogFlg) clog.debug("[Hmma02840Page]" + "validateMultiResetFlg:start");

		// メッセージ初期化
		// 複数予約用での確認済みフラグ初期化
		this.multiImpossibleReserveConfirmedFlg = false;
		this.multiConfirmedHelpMessageFlg = false;
		this.multiConfirmedHelpOutTimeMessageFlg = false;
		this.multiNoFreeStaffConfirmedFlg = false;
		this.multiNgOverLimitAllConfirmedFlg = false;
		this.multiNgOverSeatConfirmedFlg = false;
		this.multiNgServiceGoodsConfirmedFlg = false;
		this.multiEquipmentConfirmedFlg = false;
		this.multiOffHourConfirmedFlg = false;
		this.multiMedicalIntervalConfirmedFlg = false;

		this.multiReserveMessage = "";
		this.multiReserveHelpConfirmMessage = "";
		this.multiReserveHelpOutTimeConfirmMessage = "";
		this.multiNoFreeStaffConfirmMessage = "";
		this.multiNgOverLimitAllConfirmMessage = "";
		this.multiNgOverSeatConfirmMessage = "";
		this.multiNgServiceGoodsConfirmMessage = "";
		this.multiEquipmentConfirmMessage = "";
		this.multiOffHourConfirmMessage = "";
		this.multiMedicalIntervalConfirmMessage = "";

		this.multiAlertMessage = "";

		this.multiValidateFlg = true;

/*
		// 予約不可フラグ初期化
		this.multiImpossibleReserveConfirmedFlg = false;

		//ヘルプ時間外確認済みフラグ初期化
		this.multiConfirmedHelpMessageFlg = false;
		this.multiConfirmedHelpOutTimeMessageFlg = false;

		// 指名無し予約で空きスタッフ無しフラグ初期化
		this.multiNoFreeStaffConfirmedFlg = false;
		// 全スタッフ予約対応数超過フラグ初期化
		this.multiNgOverLimitAllConfirmedFlg = false;
		// 満席フラグ初期化
		this.multiNgOverSeatConfirmedFlg = false;
		// 対応不可能商品フラグ初期化
		this.multiNgServiceGoodsConfirmedFlg = false;
		// 特定機材フラグ初期化
		this.multiEquipmentConfirmedFlg = false;
		// 営業時間外フラグ初期化
		this.multiOffHourConfirmedFlg = false;

		// メディカルのみnull（初期値null）
		this.multiMedicalIntervalConfirmedFlg = false;

		//確認メッセージ表示フラグ初期化
		this.displayConfirmFlg = false;

		// 初期化
		this.multiValidateFlg = true;
*/
		// **** initializeメソッドより引用(end) ****

		if(dbgLogFlg) clog.debug("[Hmma02840Page]" + "validateMultiResetFlg:end");
	}



	/*
	 * （試験追加）複数予約チェック用データ個別投入
	 */
	protected void setReservationMulti(int i) throws Exception{
		MultiReservationDto oneMultiReservationDto = new MultiReservationDto();

		if(dbgLogFlg) clog.debug("[Hmma02840Page]" + "setReservationMulti[" + i + "]:start");

		// 配列よりチェック前データを格納する
		oneMultiReservationDto.setAlertMessage(alertMessage);	// 設定不要
		oneMultiReservationDto.setConfirmedHelpOutTimeMessageFlg(confirmedHelpOutTimeMessageFlg);	// 設定不要
		oneMultiReservationDto.setEquipmentConfirmedFlg(equipmentConfirmedFlg);		// 設定不要
		oneMultiReservationDto.setEquipmentConfirmMessage(equipmentConfirmMessage);		// 設定不要
		oneMultiReservationDto.setDisplayConfirmFlg(displayConfirmFlg);
		oneMultiReservationDto.setFrameMissMatch(frameMissMatch);

		// 下記については、通常予約での登録時、書き換わることの有無
		oneMultiReservationDto.setGoodsIdItems(goodsIdItems);
		oneMultiReservationDto.setGoodsTantouReservationDetailsDtoItems(goodsTantouReservationDetailsDtoItems);
		// チケット購入データが存在する場合は、削除する

		// groupIdItems (doInsertのみ)
		// impossibleReserveConfirmedFlg（this～ではじまっていないので注意）
		// kaiinNo
		// kokyakuCd (doInsertのみ)

		oneMultiReservationDto.setMedicalIntervalConfirmedFlg(medicalIntervalConfirmedFlg);
		oneMultiReservationDto.setMedicalIntervalConfirmMessage(medicalIntervalConfirmMessage);
		oneMultiReservationDto.setNgOverLimitAllConfirmedFlg(ngOverLimitAllConfirmedFlg);
		oneMultiReservationDto.setNgOverSeatConfirmMessage(ngOverSeatConfirmMessage);
		oneMultiReservationDto.setNgOverSeatConfirmedFlg(ngOverSeatConfirmedFlg);
		oneMultiReservationDto.setNgServiceGoodsConfirmedFlg(ngServiceGoodsConfirmedFlg);
		oneMultiReservationDto.setNgServiceGoodsConfirmMessage(ngServiceGoodsConfirmMessage);
		oneMultiReservationDto.setNoFreeStaffConfirmedFlg(noFreeStaffConfirmedFlg);
		oneMultiReservationDto.setOffHourConfirmedFlg(noFreeStaffConfirmedFlg);
		oneMultiReservationDto.setOffHourConfirmMessage(offHourConfirmMessage);

		// ※officeCdは無関係と想定

		oneMultiReservationDto.setReservationCd(reservationCd);
		oneMultiReservationDto.setReservationDate(reservationDate);
		oneMultiReservationDto.setReservationFrameKbn(reservationFrameKbn);
		oneMultiReservationDto.setReservationStartTime(reservationStartTime);
		oneMultiReservationDto.setReservationEndTime(reservationEndTime);
		oneMultiReservationDto.setReserveHelpConfirmMessage(reserveHelpConfirmMessage);
		oneMultiReservationDto.setReserveHelpOutTimeConfirmMessage(reserveHelpOutTimeConfirmMessage);
		// selectedSalesCourseTicketsDetailsDtoItems コースチケットの選択は削除する

		oneMultiReservationDto.setSpecificEquipmentUseFlg(specificEquipmentUseFlg);	// (doInsert)

		oneMultiReservationDto.setTantouIdItems(tantouIdItems);

		oneMultiReservationDto.setDiffLongReservationTime(diffLongReservationTime);

		// termIdは変更不要だろう

		// 下記１点は未使用
		// oneMultiReservationDto.setWindowCloseFlg(windowCloseFlg);	// (doInsert)

		// CTI関係のフラグ session～等 (doInsert)

		// 変更対象メソッドなど
		// setStartEndTime
		// isReservateDateErr
		// setTimeToStuff

		multiReservationDtoItems.set(i, oneMultiReservationDto);

		if(dbgLogFlg) clog.debug("[Hmma02840Page]" + "setReservationMulti[" + i + "]:end");
	}



	/*
	 * （追加）複数予約チェック後のフラグを個別代入
	 */
	protected void setReservationMultiFlg(int i) throws Exception{
		// **** フラグのみ複数予約配列に代入する（データはそのままである）
		// validateメソッド処理後の結果フラグを代入する

		// **** initializeメソッドより引用(start) ****
		// この部分にてフラグ初期化（予約１件ごとの設定が必要のため）

		/*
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
		*/

		if(dbgLogFlg) clog.debug("[Hmma02840Page]" + "setReservationMultiFlg[" + i + "]:start");

		// 予約不可フラグ初期化
		if(!this.impossibleReserveConfirmedFlg)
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

		// **** initializeメソッドより引用(end) ****

		// multiReservationDtoItems.get(i).setAlertMessage(alertMessage);

		if(dbgLogFlg) clog.debug("[Hmma02840Page]" + "setReservationMultiFlg[" + i + "]:start");

	}



	/*
	 * （試験追加）複数予約チェック後データ個別取得
	 */
	protected void getReservationMulti(int i) throws Exception{
		// チェック後のデータを配列に格納する
		// alertMessage = multiReservationDtoItems.get(i).getAlertMessage();
		confirmedHelpOutTimeMessageFlg = multiReservationDtoItems.get(i).isConfirmedHelpOutTimeMessageFlg();
		equipmentConfirmedFlg = multiReservationDtoItems.get(i).getEquipmentConfirmedFlg();		// 設定不要
		equipmentConfirmMessage = multiReservationDtoItems.get(i).getEquipmentConfirmMessage();		// 設定不要
		// displayConfirmFlg = multiReservationDtoItems.get(i).getDisplayConfirmFlg();
		frameMissMatch = multiReservationDtoItems.get(i).isFrameMissMatch();

		// 下記については、通常予約での登録時、書き換わることの有無
		goodsIdItems = multiReservationDtoItems.get(i).getGoodsIdItems();
		goodsTantouReservationDetailsDtoItems = multiReservationDtoItems.get(i).getGoodsTantouReservationDetailsDtoItems();
		// チケット購入データが存在する場合は、削除する

		// groupIdItems (doInsertのみ)
		// impossibleReserveConfirmedFlg（this～ではじまっていないので注意）
		// kaiinNo
		// kokyakuCd (doInsertのみ)

		medicalIntervalConfirmedFlg = multiReservationDtoItems.get(i).getMedicalIntervalConfirmedFlg();
		medicalIntervalConfirmMessage = multiReservationDtoItems.get(i).getMedicalIntervalConfirmMessage();
		ngOverLimitAllConfirmedFlg = multiReservationDtoItems.get(i).getNgOverLimitAllConfirmedFlg();
		ngOverSeatConfirmMessage = multiReservationDtoItems.get(i).getNgOverSeatConfirmMessage();
		ngOverSeatConfirmedFlg = multiReservationDtoItems.get(i).getNgOverSeatConfirmedFlg();
		ngServiceGoodsConfirmedFlg = multiReservationDtoItems.get(i).getNgServiceGoodsConfirmedFlg();
		ngServiceGoodsConfirmMessage = multiReservationDtoItems.get(i).getNgServiceGoodsConfirmMessage();
		noFreeStaffConfirmedFlg = multiReservationDtoItems.get(i).getNoFreeStaffConfirmedFlg();
		noFreeStaffConfirmedFlg = multiReservationDtoItems.get(i).getOffHourConfirmedFlg();
		offHourConfirmMessage = multiReservationDtoItems.get(i).getOffHourConfirmMessage();

		// ※officeCdは無関係と想定

		reservationCd = multiReservationDtoItems.get(i).getReservationCd();
		reservationDate = multiReservationDtoItems.get(i).getReservationDate();
		reservationFrameKbn = multiReservationDtoItems.get(i).getReservationFrameKbn();
		reservationStartTime = multiReservationDtoItems.get(i).getReservationStartTime();
		reservationEndTime = multiReservationDtoItems.get(i).getReservationEndTime();
		reserveHelpConfirmMessage = multiReservationDtoItems.get(i).getReserveHelpConfirmMessage();
		reserveHelpOutTimeConfirmMessage = multiReservationDtoItems.get(i).getReserveHelpOutTimeConfirmMessage();
		// selectedSalesCourseTicketsDetailsDtoItems コースチケットの選択は削除する

		specificEquipmentUseFlg = multiReservationDtoItems.get(i).isSpecificEquipmentUseFlg();	// (doInsert)

		tantouIdItems = multiReservationDtoItems.get(i).getTantouIdItems();

		// 外す
		// diffLongReservationTime = multiReservationDtoItems.get(i).getDiffLongReservationTime();

		// termIdは変更不要だろう

		// 下記１点は未使用
		// oneMultiReservationDto.setWindowCloseFlg(windowCloseFlg);	// (doInsert)

		// CTI関係のフラグ session～等 (doInsert)

		// 変更対象メソッドなど
		// setStartEndTime
		// isReservateDateErr
		// setTimeToStuff

	}



	// 2019/5 追加
	/**
	 * 複数予約追加（複数予約用配列内容にて予約実施）
	 * @return
	 * @throws Exception
	 */
	public Class<?> doInsertMulti() throws Exception{

		// initializeに移動
		multiReservationDtoItems = new ArrayList<MultiReservationDto>();

		// initializeよりこちらに移動
		if(multiReservationDateTimeString == null || multiReservationDateTimeString == ""){
			// 予約詳細より複数予約へ
			multiReservationStartTime = reservationStartTime;
			multiReservationEndTime = reservationEndTime;
			multiReservationDate = reservationDate;
		}

		// 2019/7/31 updated
		/*
		if(multiReservationEndTime == null){
			multiReservationEndTime = oldMultiReservationEndTime;
		}
		*/
		if(multiReservationEndTime == null){
			if(oldMultiReservationEndTime == null){
				multiReservationEndTime = reservationEndTime;
			} else {
				multiReservationEndTime = oldMultiReservationEndTime;
			}
		}


		// debug
		Timestamp w_time;
		w_time = multiReservationEndTime;

		// multiReservationDateTimeItems = new ArrayList<String>();

		Integer cntReservationDateTimeMax = 0;
		Integer cntReservationDateTime = 0;

		// 変更直前の予約時刻取得（時間差計算のため）
		// long diffLongReservationTime;	// 開始時刻の差を取得
		Timestamp worktime;

		long oldLongReservationStartTime;
		long newLongReservationStartTime;
		String worka;

		// データ
		String[] aryMultiReservationDateTimeString =  multiReservationDateTimeString.split(",");

		cntReservationDateTimeMax = aryMultiReservationDateTimeString.length;


		// 2019/6 フラグリセット
		setValidateResetFlg();


		// 2019/5/27
		//選択された担当者を設定
		this.tantouId = this.haUserId;

		// 2019/5/27
		this.nominateFlg = this.hmma02804Logic.getReservationNominateFlg(this.getHansokuUserDto().getCompanyCd());

		// データ代入
		Integer i, j;

		// List<HansokuUserExpReservationDto>
		bak_tantouIdItems = new ArrayList<MultiReservationDateTimeDto>();
		String err;

		// 値をバックアップ(start)
		for(j = 0 ; j < this.tantouIdItems.size(); j++){
			MultiReservationDateTimeDto oneTantouId = new MultiReservationDateTimeDto();

			// ID登録（デバッグに備える）
			oneTantouId.setHaUserId(this.tantouIdItems.get(j).getHaUserId());

			if(tantouIdItems.get(j).getReservationStartTimeStr() != null
					&& tantouIdItems.get(j).getReservationEndTimeStr() != null
					&& tantouIdItems.get(j).getReservationStartTimeStr() != ""
					&& tantouIdItems.get(j).getReservationEndTimeStr() != ""){
				oneTantouId.setReservationDate(this.tantouIdItems.get(j).getReservationDate());
				oneTantouId.setReservationStartTimeStr(this.tantouIdItems.get(j).getReservationStartTimeStr());
				oneTantouId.setReservationEndTimeStr(this.tantouIdItems.get(j).getReservationEndTimeStr());
			}

			bak_tantouIdItems.add(oneTantouId);
		}
		// 値をバックアップ(end)

		// インスタンス化
		for(i = 0 ; i < cntReservationDateTimeMax ; i++){

			// もともとの時刻 initializeで設定
			// oldReservationStartTime = reservationStartTime;
			// oldReservationEndTime = reservationEndTime;

			String[] aryDateTimeStr = aryMultiReservationDateTimeString[i].split("-");
			// 文字列を分割する
			reservationDate = GrDate.dateToTimestamp(GrDate.strToDate2(aryDateTimeStr[0]));
			reservationStartTime = GrDate.strToTimestamp(aryDateTimeStr[0] + " " + aryDateTimeStr[1] + ":00",  "yyyy/MM/dd HH:mm:ss");
			reservationEndTime = GrDate.strToTimestamp(aryDateTimeStr[0] + " " + aryDateTimeStr[2] + ":00",  "yyyy/MM/dd HH:mm:ss");

			// 時間差
			oldLongReservationStartTime = GrDate.strToTimestamp( "1970/01/01 " + oldStrReservationStartTime + ":00", "yyyy/MM/dd HH:mm:ss").getTime();				// 変更前の時刻
			newLongReservationStartTime = GrDate.strToTimestamp( "1970/01/01 " + aryDateTimeStr[1] + ":00", "yyyy/MM/dd HH:mm:ss").getTime();	// 変更後の時刻

			diffLongReservationTime = newLongReservationStartTime - oldLongReservationStartTime;
			String w = GrDate.timestampToStr(new Timestamp(diffLongReservationTime), "HH:mm");

			// 2019/6/10 バックアップ
			// bak_tantouIdItems = tantouIdItems;	// この方法ではNG

			// バックアップは上に移動

			// 2019/6/10 (start)
			for (HansokuUserExpReservationDto hansokuUserExpReservationDto : this.tantouIdItems) {

				if(hansokuUserExpReservationDto.getReservationStartTimeStr() != null
					&& hansokuUserExpReservationDto.getReservationEndTimeStr() != null
					&& hansokuUserExpReservationDto.getReservationStartTimeStr() != ""
					&& hansokuUserExpReservationDto.getReservationEndTimeStr() != ""){
					// 時刻差設定

					hansokuUserExpReservationDto.setReservationDate(reservationDate);

					worka = hansokuUserExpReservationDto.getReservationStartTimeStr();
					oldLongReservationStartTime = GrDate.strToTimestamp( "1970/01/01 " + worka + ":00", "yyyy/MM/dd HH:mm:ss").getTime() + diffLongReservationTime;
					worka =  GrDate.timestampToStr(new Timestamp(oldLongReservationStartTime), "HH:mm");
					hansokuUserExpReservationDto.setReservationStartTimeStr(worka);

					worka = hansokuUserExpReservationDto.getReservationEndTimeStr();
					oldLongReservationStartTime = GrDate.strToTimestamp( "1970/01/01 " + worka + ":00", "yyyy/MM/dd HH:mm:ss").getTime() + diffLongReservationTime;
					worka =  GrDate.timestampToStr(new Timestamp(oldLongReservationStartTime), "HH:mm");
					hansokuUserExpReservationDto.setReservationEndTimeStr(worka);
				}
			}
			// 2019/6/10 (end)

			MultiReservationDto oneMultiReservationDto = new MultiReservationDto();
			multiReservationDtoItems.add(oneMultiReservationDto);
			w = GrDate.timestampToStr(new Timestamp(diffLongReservationTime), "HH:mm");
			setReservationMulti(i);

			// 2019/6/10 元に戻す(start)
			// tantouIdItems = bak_tantouIdItems; // この方法ではNG

			// ここで予約チェック（以前は下記箇所のものをこちらに移動）
			// チェック部
			validateMulti();

			if(this.tantouIdItems.size() != this.bak_tantouIdItems.size()){
				// サイズ合致しない
				err = "size error";
				Integer w1, w2;
				w1 = this.tantouIdItems.size();
				w2 = this.bak_tantouIdItems.size();
			}

			for(j = 0 ; j < this.tantouIdItems.size(); j++){
				if(tantouIdItems.get(j).getHaUserId() != this.bak_tantouIdItems.get(j).getHaUserId()){
					// 合致しない場合
					err = "err";
				}

				if(tantouIdItems.get(j).getReservationStartTimeStr() != null
						&& tantouIdItems.get(j).getReservationEndTimeStr() != null
						&& tantouIdItems.get(j).getReservationStartTimeStr() != ""
						&& tantouIdItems.get(j).getReservationEndTimeStr() != ""){
					tantouIdItems.get(j).setReservationDate(this.bak_tantouIdItems.get(j).getReservationDate());
					tantouIdItems.get(j).setReservationStartTimeStr(this.bak_tantouIdItems.get(j).getReservationStartTimeStr());
					tantouIdItems.get(j).setReservationEndTimeStr(this.bak_tantouIdItems.get(j).getReservationEndTimeStr());
				}
			}
			// 2019/6/10 元に戻す(end)

		}

		// ここで複数分のチェックを実施し、完了後に
		// 2019/6/19 変更
		// 上記でのチェックにて戻る必要がある場合に「return null;」で戻す
		// 【判断処理追加】と、その値により戻す部分を作成する
		// validateMultiAllメソッドを作成する
		// 複数確認後の処理に変更する
		if(!validateMultiAll()){
			// if (!GrStr.isBlank(this.alertMessage)) {
			if (!GrStr.isBlank(this.multiAlertMessage)) {
				this.alertMessageFlg = true;
			}
			return null;	// 試験で強制実行時は外す
		}

/*
		if(!validateMulti()) {
			// this.alertMessage = "テスト";
			if (!GrStr.isBlank(this.alertMessage)) {
				this.alertMessageFlg = true;
			}
			return null;	// 試験で強制実行時は外す
		}
*/
		// フォーマット定義 2018/11/20 test
//		SimpleDateFormat sdFormat = new SimpleDateFormat("yyyy/MM/dd");
//		String reservation_date = "2018/11/20";
//		this.reservationDate = new Timestamp(sdFormat.parse(reservation_date).getTime());

		//顧客DTO取得
		KokyakuDto kDto = this.hmma02804Logic.selectKokyaku(this.getHansokuUserDto().getCompanyCd(), this.kokyakuCd);
		//予約DTO作成
		// **** 下記に設定だが変数初期化のみ **** ReservationDto rDto = this.createReservation(null, kDto);
		ReservationDto rDto = new ReservationDto();

		// (追加)予約登録のデータを準備

		// ループに必要な変数定義等
		// Integer i; ****************** 上記に「i」変数定義あり

		// 現時点での予約内容をコピーする
		// 変数予定：reReservationDto（元のデータに戻せるように）

		// Hmma02800Page.java createReservationTable内 引用 (start)
		// 選択中の単独店舗グループコードから店舗コード取得
		// Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
		// Hmma02800Page.java createReservationTable内 引用 (end)

		String strOneDateTime;

		for(i = 0 ; i < cntReservationDateTimeMax ; i++){
			getReservationMulti(i);

			// 2019/6/10
			// もともとの時刻 initializeで設定
			// oldReservationStartTime = reservationStartTime;
			// oldReservationEndTime = reservationEndTime;

			String[] aryDateTimeStr = aryMultiReservationDateTimeString[i].split("-", 0);
			// 文字列を分割する
			reservationDate = GrDate.dateToTimestamp(GrDate.strToDate2(aryDateTimeStr[0]));
			reservationStartTime = GrDate.strToTimestamp(aryDateTimeStr[0] + " " + aryDateTimeStr[1] + ":00",  "yyyy/MM/dd HH:mm:ss");
			reservationEndTime = GrDate.strToTimestamp(aryDateTimeStr[0] + " " + aryDateTimeStr[2] + ":00",  "yyyy/MM/dd HH:mm:ss");

			// 【確認時】時間差計算済、上記のgetReservationMultiにて結果のみ取得
			// 時間差
			// worka = GrDate.timestampToStr(oldReservationStartTime, "HH:mm");
			// oldLongReservationStartTime = GrDate.strToTimestamp( "1970/01/01 " + worka + ":00", "yyyy/MM/dd HH:mm:ss").getTime();				// 変更前の時刻
			// newLongReservationStartTime = GrDate.strToTimestamp( "1970/01/01 " + aryDateTimeStr[1] + ":00", "yyyy/MM/dd HH:mm:ss").getTime();	// 変更後の時刻

			// 時間差
			oldLongReservationStartTime = GrDate.strToTimestamp( "1970/01/01 " + oldStrReservationStartTime + ":00", "yyyy/MM/dd HH:mm:ss").getTime();				// 変更前の時刻
			newLongReservationStartTime = GrDate.strToTimestamp( "1970/01/01 " + aryDateTimeStr[1] + ":00", "yyyy/MM/dd HH:mm:ss").getTime();	// 変更後の時刻

			diffLongReservationTime = newLongReservationStartTime - oldLongReservationStartTime;
			String w = GrDate.timestampToStr(new Timestamp(diffLongReservationTime), "HH:mm");

			// 2019/6/10 (start)
			for (HansokuUserExpReservationDto hansokuUserExpReservationDto : this.tantouIdItems) {

				if(hansokuUserExpReservationDto.getReservationStartTimeStr() != null
					&& hansokuUserExpReservationDto.getReservationEndTimeStr() != null
					&& hansokuUserExpReservationDto.getReservationStartTimeStr() != ""
					&& hansokuUserExpReservationDto.getReservationEndTimeStr() != ""){
					// 時刻差設定

					hansokuUserExpReservationDto.setReservationDate(reservationDate);

					worka = hansokuUserExpReservationDto.getReservationStartTimeStr();
					oldLongReservationStartTime = GrDate.strToTimestamp( "1970/01/01 " + worka + ":00", "yyyy/MM/dd HH:mm:ss").getTime() + diffLongReservationTime;
					worka =  GrDate.timestampToStr(new Timestamp(oldLongReservationStartTime), "HH:mm");
					hansokuUserExpReservationDto.setReservationStartTimeStr(worka);

					worka = hansokuUserExpReservationDto.getReservationEndTimeStr();
					oldLongReservationStartTime = GrDate.strToTimestamp( "1970/01/01 " + worka + ":00", "yyyy/MM/dd HH:mm:ss").getTime() + diffLongReservationTime;
					worka =  GrDate.timestampToStr(new Timestamp(oldLongReservationStartTime), "HH:mm");
					hansokuUserExpReservationDto.setReservationEndTimeStr(worka);
				}
			}
			// 2019/6/10

			// **** 2019/5/27 added(end)

			// Hmma02813Page.java doUpdate02813内 引用
			// *************************** (start)
			//予約時間開始最小値
			Timestamp minStartTime = null;
			//予約時間最終了大値
			Timestamp maxEndTime = null;

			//指名チェック数
			int nominateFlgCnt = 0;
	   		//予約対応可能人数制限チェック
			int tanCnt = 0;

			String chkTermId = null;		// 使用変数初期化
			Long chkReservationCd = null;	// 使用変数初期化

			boolean mflg = false;	// ****************************** initializeData引用箇所

			// 2019/5/27 test deleted(start)～(end) 削除箇所あり（別ファイル）
			// *************************** (end)




			// AbsHmma028RegistReservationPage.java setStartEndTime 引用 (start)
			// ※hmma02800Logic～↓
			//   hmma02804Logic～（仮変更）
			// timelyItems：変更
			//時間一覧取得
			List<TimelyDto> timelyList = null;
			timelyList = this.getLogicClass().selectTimely(this.getHansokuUserDto().getCompanyCd(), this.officeCd, this.reservationDate);

			ReservationStartEndTimeDto staEndTime = this.getLogicClass().getStartEndTime(timelyList);
			this.startTime = staEndTime.getStartTime();
			this.endTime = staEndTime.getEndTime();

			//予約開始時間と予約終了時間に日付を付けを設定する
			this.reservationStartTime = this.getLogicClass().combineReservationDateTime(this.reservationDate, this.reservationStartTime, this.startTime);
			this.reservationEndTime = this.getLogicClass().combineReservationDateTime(this.reservationDate, this.reservationEndTime, this.startTime);
			// Hmma02800Page.java createReservationTable内 引用 (end)

			// 上記にあったものを処理のみこちらに（なお変数定義はこちら）
			//予約DTO作成
			rDto = this.createReservation(null, kDto);

			// コースチケットは無いものとする ****
			this.selectedSalesCourseTicketsDetailsDtoItems = null;

			//Assign null to monthly membership tickets
			this.selectedSalesMonthlyMembershipFeeTicketsDtoItems = null;

			// 2019/7/18 added(start)
			// 商品（サービス）よりコースチケット、チャージチケット関連を削除する
			// 既存の一覧より上記チケットを除外した一覧を生成する
			// notTicketGroupIdItems
			// notTicketGoodsIdItems
			int goods_i =0;
			int goods_i_max;
			String oneGroodsGroupId;

			// insGoodsNameItems = new ArrayList<String>();
			insGroupIdItems = new ArrayList<String>();
			insGoodsIdItems = new ArrayList<String>();

			// 2019/8/16 updated
			if(goodsIdItems != null){
				goods_i_max = goodsIdItems.size();
				for(goods_i = 0 ; goods_i < goods_i_max ; goods_i++){
					oneGroodsGroupId = hmma02840Logic.getGoodsGroupIdNotTicket(this.getHansokuUserDto().getCompanyCd(), goodsIdItems.get(goods_i));
					if(oneGroodsGroupId != null){
						// insGoodsNameItems.add(goodsNameItems.get(goods_i));
						insGoodsIdItems.add(goodsIdItems.get(goods_i));
						insGroupIdItems.add(oneGroodsGroupId);
				    }
				}
			}

			// 予約内の商品より、チケット関連を削除
			ListIterator<ReservationDetailsDto> iter = goodsTantouReservationDetailsDtoItems.listIterator();
			while (iter.hasNext()) {
				if (!insGoodsIdItems.contains(iter.next().getGoodsId())) {
					iter.remove();
				}
			}

			// 2019/7/18 added(end)

			// 2019/8/16 added(start)
			// 予約内の商品より、チケット関連を削除
			// goodsTantouReservationDetailsDtoItems
			// 2019/8/16 added(end)

			// 予約登録
			//this.hmma02804Logic.insertReservation(rDto, this.groupIdItems, this.goodsIdItems, this.getHansokuUserDto(),
			//		this.tantouIdItems, this.reservationDate, this.startTime, this.selectedSalesCourseTicketsDetailsDtoItems, this.goodsTantouReservationDetailsDtoItems);

			// 予約登録（複数予約の商品グループ・商品一覧へ変更）
			//this.hmma02804Logic.insertReservation(rDto, this.insGroupIdItems, this.insGoodsIdItems, this.getHansokuUserDto(),
			//		this.tantouIdItems, this.reservationDate, this.startTime, this.selectedSalesCourseTicketsDetailsDtoItems, this.goodsTantouReservationDetailsDtoItems);

			// 2019/9/12 担当者が１人の時の調整（AbsHmma028RegistReservationPage）
			setTimeToStuff();

			// 予約登録（複数予約の商品グループ・商品一覧へ変更）→さらに「goodsTantouReservationDetailsDtoItems」よりチケット関連削除
			// 複数予約のため最後のパラメータ「true」付与
			this.hmma02804Logic.insertReservation(rDto, this.insGroupIdItems, this.insGoodsIdItems, this.getHansokuUserDto(),
					this.tantouIdItems, this.reservationDate, this.startTime, this.selectedSalesCourseTicketsDetailsDtoItems, this.goodsTantouReservationDetailsDtoItems, this.selectedSalesMonthlyMembershipFeeTicketsDtoItems,
					true, this.newRsvKarteMemo, this.reservationAccompanyItems);

			// 2019/6/10 元に戻す処理(start)
			if(this.tantouIdItems.size() != this.bak_tantouIdItems.size()){
				// サイズ合致しない
				err = "size error";
				Integer w1, w2;
				w1 = this.tantouIdItems.size();
				w2 = this.bak_tantouIdItems.size();
			}

			for(j = 0 ; j < this.tantouIdItems.size(); j++){
				if(tantouIdItems.get(j).getHaUserId() != this.bak_tantouIdItems.get(j).getHaUserId()){
					// 合致しない場合
					err = "err";
				}

				if(tantouIdItems.get(j).getReservationStartTimeStr() != null
						&& tantouIdItems.get(j).getReservationEndTimeStr() != null
						&& tantouIdItems.get(j).getReservationStartTimeStr() != ""
						&& tantouIdItems.get(j).getReservationEndTimeStr() != ""){
					tantouIdItems.get(j).setReservationDate(this.bak_tantouIdItems.get(j).getReservationDate());
					tantouIdItems.get(j).setReservationStartTimeStr(this.bak_tantouIdItems.get(j).getReservationStartTimeStr());
					tantouIdItems.get(j).setReservationEndTimeStr(this.bak_tantouIdItems.get(j).getReservationEndTimeStr());
				}
			}
			// 2019/6/10 元に戻す処理(end)

		}
		// ***** ここまでが複数予約処理

		// 上記でコピーした現時点での予約内容に戻す
		// 変数予定：reReservationDto（元のデータに戻せるように）
		// ***** ここに戻し処理を *****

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

		return null;
	}



	// **************** 下記の「予約追加」doInsertは、もともとのもの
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

		// フォーマット定義 2018/11/20 test
//		SimpleDateFormat sdFormat = new SimpleDateFormat("yyyy/MM/dd");
//		String reservation_date = "2018/11/20";
//		this.reservationDate = new Timestamp(sdFormat.parse(reservation_date).getTime());

		//顧客DTO取得
		KokyakuDto kDto = this.hmma02804Logic.selectKokyaku(this.getHansokuUserDto().getCompanyCd(), this.kokyakuCd);
		//予約DTO作成
		ReservationDto rDto = this.createReservation(null, kDto);

		// 予約登録
		this.hmma02804Logic.insertReservation(rDto, this.groupIdItems, this.goodsIdItems, this.getHansokuUserDto(),
				this.tantouIdItems, this.reservationDate, this.startTime, this.selectedSalesCourseTicketsDetailsDtoItems, this.goodsTantouReservationDetailsDtoItems, this.selectedSalesMonthlyMembershipFeeTicketsDtoItems, this.newRsvKarteMemo, this.reservationAccompanyItems);


		// 2018/11/15 テスト(start)
		// validateメソッド内と同様に日付設定を付与する
		// 予約登録
		// reservationDateパラメータのみ変更すればよい

		// フォーマット定義 2018/11/20 test(start)
		String reservation_date_2 = "2018/11/21";
		this.reservationDate = GrDate.strToTimestamp(reservation_date_2, "yyyy/MM/dd");

		Timestamp bak_startTime = this.startTime;
		this.startTime = GrDate.addDate(this.startTime, 1);		// １日加算（翌日分の予約可能時間帯にする）

		Timestamp bak_endTime = this.endTime;
		this.endTime = GrDate.addDate(this.endTime, 1);		// １日加算（翌日分の予約可能時間帯にする）

		Timestamp bak_reservationStartTime = this.reservationStartTime;
		this.reservationStartTime = GrDate.addDate(this.reservationStartTime, 1);		// １日加算（翌日分の予約可能時間帯にする）

		Timestamp bak_reservationEndTime = this.reservationEndTime;
		this.reservationEndTime = GrDate.addDate(this.reservationEndTime, 1);		// １日加算（翌日分の予約可能時間帯にする）

		//予約DTO作成
		rDto = this.createReservation(null, kDto);	// 代入のみ

		// フォーマット定義 2018/11/20 test(end)

		// 予約日のパラメータを変更することで日付変更後も既存変数に影響しない
		this.hmma02804Logic.insertReservation(rDto, this.groupIdItems, this.goodsIdItems, this.getHansokuUserDto(),
				this.tantouIdItems, this.reservationDate, this.startTime, this.selectedSalesCourseTicketsDetailsDtoItems, this.goodsTantouReservationDetailsDtoItems, this.selectedSalesMonthlyMembershipFeeTicketsDtoItems,
				this.newRsvKarteMemo, this.reservationAccompanyItems);

		this.startTime = bak_startTime;		// 予約可能開始時間を戻す
		this.endTime = bak_endTime;			// 予約可能終了時間を戻す
		this.reservationStartTime = bak_reservationStartTime;		// 予約開始日時を戻す
		this.reservationEndTime = bak_reservationEndTime;			// 予約終了日時を戻す
		// 2018/11/15 テスト(end)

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
    	/** # 2825 ryu_noguchi add start	 */
    	// 予約変更メール送信フラグ
    	rDto.setMailSendFlg(this.hmma02804Logic.getReservationMailSend(this.hansokuUserDto.getCompanyCd(), this.officeCd));
    	/** # 2825 ryu_noguchi add end		 */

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

    	/** # 2825 ryu_noguchi add start	 */
    	// 予約変更メール送信フラグ
    	oldRDto.setMailSendFlg(this.hmma02804Logic.getReservationMailSend(this.hansokuUserDto.getCompanyCd(), this.officeCd));
    	/** # 2825 ryu_noguchi add end		 */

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
		ReservationDto reservation = this.reservationItems.get(0);
		this.hmma02806OfficeCd = reservation.getOfficeCd();
		this.hmma02806TermId = reservation.getTermId();
		this.hmma02806ReservationCd = reservation.getReservationCd();
		this.hmma02806BackPage = Hmma02840Page.class;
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
		this.hmma02806BackPage = Hmma02840Page.class;
		return Hmma02806Page.class;
	}

	/**
	 * カルテ（顧客のメモ）編集
	 * @return
	 */
	public Class<?> doHmma02806Kokyaku(){
		this.hmma02806ModeKbn = Hmma02806Page.MODE_KBN_KOKYAKU_KYA_KARTE;
		this.hmma02806KokyakuCd = this.kokyakuCd;
		this.hmma02806BackPage = Hmma02840Page.class;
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
			return "btn btn_9c_disabled";
		} else {
			return "btn btn_9c";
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
	 * 予約日一覧取得(2019/8/19)
	 *
	 * @return
	 */
	public List<Integer> ajaxGetReservationDateThisMonth() {

		if (null == this.ajaxSchTenpoGroup || this.ajaxOpenDateYear == null || this.ajaxOpenDateMonth == null)
			throw new SRuntimeException("Eapp0001");

		// 選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.ajaxSchTenpoGroup));

		if(this.ajaxTantouId == null){
			// 担当IDが取得不可時は販売担当IDとする
			this.ajaxTantouId = this.getHansokuUserDto().getHaUserId();
		}

		return this.hmma02840Logic.selectReservationDateThisMonth(this.getHansokuUserDto().getCompanyCd(), officeCd,
				this.ajaxTantouId, Integer.valueOf(this.ajaxOpenDateYear), Integer.valueOf(this.ajaxOpenDateMonth));
				// this.getHansokuUserDto().getHaUserId(), Integer.valueOf(this.ajaxOpenDateYear), Integer.valueOf(this.ajaxOpenDateMonth));

	}


	/**
	 * 予約日一覧取得(2019/8/19)
	 *
	 * @return
	 */
	public List<String> ajaxGetReservationFromThisMonth() {

		if (null == this.ajaxSchTenpoGroup || this.ajaxOpenDateYear == null || this.ajaxOpenDateMonth == null)
			throw new SRuntimeException("Eapp0001");

		// 選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.ajaxSchTenpoGroup));

		if(this.ajaxTantouId == null){
			// 担当IDが取得不可時は販売担当IDとする
			this.ajaxTantouId = this.getHansokuUserDto().getHaUserId();
		}

		if(this.ajaxListMonth == null){
			this.ajaxListMonth = HmConst.HMMA_RESERVATION_MULTI_LIST_MONTH_DEF;
		}

		if(this.ajaxListLimit == null){
			this.ajaxListLimit = HmConst.HMMA_RESERVATION_MULTI_LIST_LIMIT_DEF;
		}

		return this.hmma02840Logic.selectReservationFromThisMonth(this.getHansokuUserDto().getCompanyCd(), officeCd,
				this.ajaxTantouId, Integer.valueOf(this.ajaxOpenDateYear), Integer.valueOf(this.ajaxOpenDateMonth),
				this.ajaxListMonth, this.ajaxListLimit);
				// this.getHansokuUserDto().getHaUserId(), Integer.valueOf(this.ajaxOpenDateYear), Integer.valueOf(this.ajaxOpenDateMonth), 3, 100);

	}

	/**
	 * 顧客HPアドレス取得(ダイナミックプロパティ)
	 *
	 * @return 顧客HPアドレス文字列
	 */
	public String getKyaHpUrlLinkHref() {
		return this.kyaHpUrl;
	}
}
