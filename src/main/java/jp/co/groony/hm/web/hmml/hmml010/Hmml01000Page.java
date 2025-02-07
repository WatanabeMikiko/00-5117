/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * 予約サービス選択画面
 */
package jp.co.groony.hm.web.hmml.hmml010;

import java.io.IOException;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.apache.log4j.Logger;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmPreView;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuLoginDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.dto.RsvGoodsDto;
import jp.co.groony.hm.dto.RsvGoodsGroupDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeePaymentDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeTicketsDto;
import jp.co.groony.hm.web.hmml.HmmlLogic;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.hm.web.hmml.hmml000.Hmml00000Page;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * PC用会員ページ － 予約サービス選択画面
 *
 * @author abe
 *
 */
public class Hmml01000Page extends Hmml010Page {

	/**
	 * logger
	 */
	private static Logger clog = Logger.getLogger(Hmml01000Page.class);

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/**
	 * サービス(商品グループ) Index
	 */
	@PageScope
	public Integer goodsGroupIndex;		// Teedaが使用する変数

	/**
	 * 商品グループ
	 */
	@PageScope
	public String goodsGroup;			// Teedaが使用する変数

	/**
	 * 商品グループ名
	 */
	@PageScope
	public String goodsGroupName;		// Teedaが使用する変数

	/**
	 * LM背景色(#ffffff)
	 */
	@PageScope
	public String lmBackgroundColor;

	/**
	 * LM文字色(#ffffff)
	 */
	@PageScope
	public String lmFontColor;

	/**
	 * 商品グループチェック
	 */
	@PageScope
	public Boolean goodsGroupCheck;		// Teedaが使用する変数

	/**
	 * 作業時間
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp workingHours;		// Teedaが使用する変数

	/**
	 * 商品説明文
	 */
	@PageScope
	public String gdsSdGoodsText;		// Teedaが使用する変数

	/**
	 * 金額を会計時に入力
	 */
	@PageScope
	public boolean gddPriceInputFlg;

	/**
	 * 最終予約可能時間
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp gddLastReservationTime;

	/**
	 * 予約商品グループ単位リスト
	 */
	@PageScope
	public List<RsvGoodsDto> rsvGoodsDtoItems;
	@PageScope
	public RsvGoodsGroupDto rsvGoodsGroupDto;	// Teedaが設定
	@PageScope
	public RsvGoodsDto rsvGoodsDto;	// Teedaが設定
	@PageScope
	public String goodsName;	// Teedaが設定
	@PageScope
	@NumberConverter(pattern="#,##0")
	public int goodsPrice;	// Teedaが設定
	@PageScope
	public String goodsId;	// Teedaが設定
	@PageScope
	public int salesRoundId;


	/**
	 * サービス(商品グループ) Index
	 */
	@PageScope
	public Integer rsvGoodsGroupDtoIndex;		// Teedaが使用する変数

	/**
	 * サービス(商品グループ) Index
	 */
	@PageScope
	public Integer rsvMiteiIndex;		// Teedaが使用する変数

	/**
	 * サービス(コースチケットグループ) Index
	 */
	@PageScope
	public int rsvCourseTicketIndex;		// Teedaが使用する変数

	/**
	 * Reserved product group index
	 */
	@PageScope
	public int rsvMonthlyMembershipFeePaymentIndex;		// Teedaが設定

	/**
	 * 商品グループ
	 */
	@PageScope
	public String rsvGoodsGroup;			// Teedaが使用する変数

	/**
	 * サービス(商品) Index
	 */
	@PageScope
	public Integer rsvGoodsDtoIndex;		// Teedaが使用する変数

	/**
	 * 商品チェック
	 */
	@PageScope
	public Boolean goodsCheck;		// Teedaが使用する変数

	/**
	 * チケットチェック
	 */
	@PageScope
	public Boolean ticketsCheck;		// Teedaが使用する変数

	/**
	 * グループチェック
	 */
	@PageScope
	public Boolean groopCheck;		// Teedaが使用する変数

	//↓////////OMGカスタマイズ用追加//////////////
	/**
	 * 予約希望日時(時間)選択ボックス
	 */
	@PageScope
	public List<FormListDto> revPreDatehourItems;

	/**
	 * 予約希望日時(分)選択ボックス
	 */
	@PageScope
	public List<FormListDto> revPreDateminItems;


	/** OMGカスタマイズ
	 * 商品グループ設定用 チェックボックス
	 */

	@PageScope
	public boolean checked; //Teedaが設定
	@PageScope
	public String name;     //Teedaが設定


	// 2018/10/11
	/**
	 * 商品グループ内での商品複数選択不可フラグ
	 */
	@PageScope
	public Boolean goodsGroupDoubleNoFlg;	// Teedaが仕様する変数

	/**
	 * 総額表示（税込み価格）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public int goodsPriceIncludeTaxDisp;

	/**
	 * LiveMembers商品価格消費税区分
	 */
	@PageScope
	public String lmGoodsDispTaxKbn;



	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	// PC LiveMembers画面デザインを変更する会社対応
	@PageScope
	public boolean customizeCompany;

	// 2018/10/8 追加
	/*
	 * 同一グループの商品を予約画面で不可設定
	 * 'on' = 不可、設定なし = 可能
	 */
	public String reservationGoodsGroupNotDouble;

	/**
	 * メニューデフォルトクローズカスタマイズフラグ
	 */
	@PageScope
	public boolean customizeDefaultMenuCloseFlag = false;

	/**
	 * メンテナンスメッセージ
	 */
	@PageScope
	public String maintenanceMsg;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmml01000Logic hmml01000Logic;

	/**
	 * 画面ロジック(hmml01001スキップのため)
	 */
	public transient Hmml01001Logic hmml01001Logic;

	/**
	 * 会社Dao
	 */
	public transient CompanyDao companyDao;

	/**
	 * オフィスDao
	 */
	public transient OfficeDao officeDao;

	/**
	 * 有効開始日
	 */
	public Date effectiveStartDate;

	/**
	 * 有効期限
	 */
	public Date expirationDate;

	/**
	 * LMアプリ版切り替えフラグ
	 */
	@SubapplicationScope
	public boolean LMAppChangeFlag;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期化メソッド
	 * @return Class
	 */
	@PageScope
	public String preViewOn;

//	@PageScope
//	public Integer sCompanyCd;
//
//	@PageScope
//	public Integer sOfficeCd;

	@SubapplicationScope
	public HmPreView preViewStatus;

	public Class<? extends HmmlPage> initialize() {

		preViewStatus = HmPreView.getPreViewStatus(preViewOn);

		switch (preViewStatus) {
		case ON:
			initHmmlDataDto();
			return Hmml01004Page.class;
		case CALENDER:
			initHmmlDataDto();
			return Hmml01002Page.class;
		case CONFIRMATION:
			initHmmlDataDto();
			return Hmml01003Page.class;
		default:
			break;
		}

		if(null == this.sCompanyCd || null == this.sOfficeCd) {
			// Login Intercepter から遷移した場合は session情報が設定されている
			this.sCompanyCd = (Integer)this.session.getAttribute(SESSION_COMPANY_CD_NAME);
			this.sOfficeCd = (Integer)this.session.getAttribute(SESSION_OFFICE_CD_NAME);
			// session から 会社コード、オフィスコード削除
			this.session.removeAttribute(SESSION_COMPANY_CD_NAME);
			this.session.removeAttribute(SESSION_OFFICE_CD_NAME);

			if(null == this.sCompanyCd || null == this.sOfficeCd) {
				// URLが正しくありません。
				FacesMessageUtil.addErrorMessage("Eapp5001");
				return null;
			}
		}

		//ライブメンバーズアクセスログ登録
		try {
			if (this.getClass().getName().contains("Hmml01000Page")) {
				this.hmml01001Logic.insLmAccessLog(this.sCompanyCd, 1, request, this.getUserAgent(true));
			}
		} catch (Exception e) {
			clog.warn("ライブメンバーズアクセスログ登録失敗", e);
		}

		//OMG
		this.customizeOMGFlg = this.isCustomizeOMG();
		//ホットヨガ
		this.customizeHotyogaFlg = this.isCustomizeHotyoga();

		//TOPログインフラグ
		boolean topLoginFlg = false;

		//施術目安時間、料金の表示設定
		ReservationTextManagementDto reservationTextManagementDto = this.hmml01000Logic.getReservationTextManagementDto(this.sCompanyCd, this.sOfficeCd);
		if (reservationTextManagementDto != null) {
			this.displayServiceTimeFlg = reservationTextManagementDto.isDisplayServiceTimeFlg();
			this.displayServicePriceFlg = reservationTextManagementDto.isDisplayServicePriceFlg();
			topLoginFlg = reservationTextManagementDto.isTopLoginFlg();
		} else {
			this.displayServiceTimeFlg = false;
			this.displayServicePriceFlg = false;
		}

		// OMGカスタマイズ適用判定
		if(this.customizeOMGFlg){
			this.regGoodsGroupDtoItems = null;
			this.optGoodsGroupDtoItems = null;
			this.revPreDate = null;
			return Hmml01006Page.class;
		}

		// 予約機能使用可能判定
		this.availableReservation = this.hmml01000Logic.isAvailableReservation(this.sCompanyCd, this.sOfficeCd);
		if(true != this.availableReservation) {
			return Hmml00000Page.class;		// エラー画面へ
		}

        //会員ランク
		boolean customizeMemberRank = this.isCustomizeMemberRank();

        //ログイン画面に遷移
		boolean requiredLogin = topLoginFlg || customizeMemberRank;
        if (requiredLogin) {

        	//未ログインならログイン画面へ遷移
        	if((this.logoutStatus != null && this.logoutStatus) || (this.kokyakuLoginDto == null || this.kokyakuLoginDto.getKokyakuCd() == null)) {

				//HMML共通データ設定
				this.initHmmlDataDto();

        		return Hmml01090Page.class;
        	}
        }


		// PC LiveMembers画面デザインを変更する会社コード取得
		Integer customizeCompanyCd = null;
		try {
			customizeCompanyCd = this.hmProp.rPropInt(HmmlPage.HMML_CUSTOMIZE_COMPANY_PROPKEY);
		} catch(Exception e) {
			customizeCompanyCd = null;
		}
		if(null != customizeCompanyCd && customizeCompanyCd.equals(this.sCompanyCd)) {
			this.customizeCompany = true;	// デザイン変更対応
		} else {
			this.customizeCompany = false;	// デザイン変更なし
		}

		// 担当者未定モード [パラメータ] hmml01001.skip = "on" でスキップ
		if (GrStr.compareString(this.hmCommonLogic.getStrParam(this.sCompanyCd, null, "hmml01001.skip"), HmConst.PARAM_ON)) {
			this.hmml01001SkipFlg = true;
		} else {
			this.hmml01001SkipFlg = false;
		}

		// CMCカスタマイズ
		this.customizeCMCFlg = this.hmCommonLogic.isCustomizeCMC(this.sCompanyCd);

		// 2018/10/8 追加 (start)
		// on または OfficeCDをコンマ区切り = 同一グループの商品選択不可
		if(hmml01000Logic.getReservationGoodsDoubleFlg(this.sCompanyCd, this.sOfficeCd)){
			this.reservationGoodsGroupNotDouble = "on";
		} else {
			this.reservationGoodsGroupNotDouble = "off";
		}
		// 2018/10/8 追加 (end)

		this.lmGoodsDispTaxKbn = hmml01000Logic.getLmGoodsPriceTaxKbn(this.sOfficeCd);

		// メンテナンスメッセージ取得
		String mntMsgDispFlg = this.hmCommonLogic.getStrParam(null, null, HmConst.HMMAINTENANCEMESSAGE_DISP_FLG);
		if (HmConst.PARAM_ON.equals(mntMsgDispFlg)) {
			this.maintenanceMsg = this.hmCommonLogic.getStrParam(null, null, HmConst.HMML01000_MAINTENANCEMESSAGE);
		}

		return null;
	}

	/**
	 * 描画前メソッド
	 *
	 * @return Class
	 */
	public Class<? extends HmmlPage> prerender() throws IOException {
		Boolean logoutStatus = (Boolean) this.session.getAttribute(HmConst.LOGOUT_STATUS);
		if (null == logoutStatus) {
			// セッションタイムアウト
			this.rsvGoodsGroupDtoItems = null;

			// 予約機能使用可能判定
			if (null != this.sCompanyCd && true != this.availableReservation) {
				this.availableReservation = this.hmml01000Logic.isAvailableReservation(this.sCompanyCd, this.sOfficeCd);
				if (true != this.availableReservation) {
					return Hmml00000Page.class; // エラー画面へ
				}
			}
			this.session.setAttribute(HmConst.LOGOUT_STATUS, true);
			this.logoutStatus = true;

		}

		if (null == this.sCompanyCd || null == this.sOfficeCd) {
			// URLが正しくありません。
			FacesMessageUtil.addErrorMessage("Eapp5001");
			return null;
		}

		if (true != this.sCompanyCd.equals(this.hmmlDataDto.getCompanyCd())) {
			// 会社コードが異なる場合
			this.rsvGoodsGroupDtoItems = null;
		}

		if (this.multipleTabWindowErrorFlag) {
			FacesMessageUtil.addWarnMessage("Wapp5020");
			this.multipleTabWindowErrorFlag = false;
		}

		/**
		 * メニューデフォルトクローズカスタマイズフラグ設定
		 */
		this.customizeDefaultMenuCloseFlag = this.isCustomizeDefaultMenuClose();

		// HMML共通データ設定
		this.initHmmlDataDto();

		// 選択商品IDリスト
		List<String> selectedGoodsIdList = new ArrayList<String>();
		if (this.rsvGoodsGroupDtoItems != null) {
			selectedGoodsIdList = this.hmml01000Logic.getSelectedGoodsID(rsvGoodsGroupDtoItems); // 選択商品IDリスト取得
		}

		if (this.rsvMiteiItems == null && this.isCustomizeHotyoga() == false) {
			// 未定の商品リストを取得
			this.rsvMiteiItems = this.hmml01000Logic.getMiteiList(this.sCompanyCd);
		}

		// 商品グループ単位の商品リストを取得
		this.rsvGoodsGroupDtoItems = this.hmml01000Logic.getGoodsGroupIdList(this.sCompanyCd, this.sOfficeCd);

		this.hasMessages = FacesMessageUtil.hasMessages();

		// コースチケットの表示・非表示制御
		// ログインしていないとき、所有の未消化コースチケットがないときは表示しない
		this.courseTicketFlg = false;

		this.monthlyMembershipTicketFlg = false;

		this.logoutStatus = (Boolean) this.session.getAttribute(HmConst.LOGOUT_STATUS);
		if (this.logoutStatus != null && this.logoutStatus == false) {

			// セッションから会員番号を取得
			if (this.kokyakuLoginDto == null) {
				this.kokyakuLoginDto = (KokyakuLoginDto) this.session.getAttribute(HmConst.HMML_LOGIN_USER_SESSION_KEY);
			}
			this.kaiinNo = this.kokyakuLoginDto.getKyaKaiinNo();
			if (this.kaiinNo != null) {
				// 未使用コースチケット件数取得
				boolean rc = this.hmml01000Logic.isDispCourseTickets(this.sCompanyCd, this.kaiinNo);
				if (rc) {
					// コースチケット情報の表示
					this.courseTicketFlg = true;

					// 顧客が所有するコースチケットの取得
					salesCourseTicketsDtoItems = hmml01000Logic.getSalesCourseTicketsDtoListByKaiinNo(this.sCompanyCd,
							this.kaiinNo);

					// チケット詳細の取得
					if (salesCourseTicketsDetailsDtoItemsList == null && salesCourseTicketsDtoItems != null
							&& salesCourseTicketsDtoItems.size() > 0) {
						salesCourseTicketsDetailsDtoItemsList = new ArrayList<List<SalesCourseTicketsDetailsDto>>();

						if (LMAppChangeFlag) {
							for (SalesCourseTicketsDto sctDto : salesCourseTicketsDtoItems) {
								salesCourseTicketsDetailsDtoItems = hmml01000Logic
										.getSalesCourseTicketsDetailsDtoListApp(sctDto.getCompanyCd(),
												sctDto.getOfficeCd(), sctDto.getTermId(),
												sctDto.getSalesCourseTicketsNo());
								for (SalesCourseTicketsDetailsDto sctdDto : salesCourseTicketsDetailsDtoItems) {
									sctdDto.setLimitDate(sctDto.getLimitDate());
								}
								salesCourseTicketsDetailsDtoItemsList.add(salesCourseTicketsDetailsDtoItems);
							}
						} else {
							for (SalesCourseTicketsDto sctDto : salesCourseTicketsDtoItems) {
								salesCourseTicketsDetailsDtoItems = hmml01000Logic.getSalesCourseTicketsDetailsDtoList(
										sctDto.getCompanyCd(), sctDto.getOfficeCd(), sctDto.getTermId(),
										sctDto.getSalesCourseTicketsNo());
								for (SalesCourseTicketsDetailsDto sctdDto : salesCourseTicketsDetailsDtoItems) {
									sctdDto.setLimitDate(sctDto.getLimitDate());
								}
								salesCourseTicketsDetailsDtoItemsList.add(salesCourseTicketsDetailsDtoItems);
							}
						}
					}

					// コースチケット単位の商品リストを取得
					this.rsvCourseTicketItems = this.hmml01000Logic.getCourseTicketList(this.sCompanyCd, this.sOfficeCd,
							salesCourseTicketsDtoItems, salesCourseTicketsDetailsDtoItemsList);

				}

				// 予約可能期間を取得する
				int psmAvailableReserveTerm = hmml01000Logic.getPsmAvailableReserveTerm(this.sCompanyCd, this.sOfficeCd);

				// Get number of unused monthly membership ticket tickets
				boolean rmmfgt = this.hmml01000Logic.isDispMonthlyMembershipTickets(this.sCompanyCd, this.kaiinNo, psmAvailableReserveTerm);

				if (rmmfgt) {
					// Viewing monthly membership ticket information
					this.monthlyMembershipTicketFlg = true;

					// Get monthly membership Tickets Owned by Customer
					salesMonthlyMembershipFeePaymentDtoItems = hmml01000Logic.getSalesMonthlyMembershipFeePaymentDtoListBy(this.sCompanyCd, this.kaiinNo,
							psmAvailableReserveTerm);

					if (salesMonthlyMembershipFeePaymentDtoItems == null && salesMonthlyMembershipFeePaymentDtoItems != null
							&& salesMonthlyMembershipFeePaymentDtoItems.size() > 0) {
						// Get monthly membership Tickets Owned by Customer
						salesMonthlyMembershipFeePaymentDtoItems = new ArrayList<SalesMonthlyMembershipFeePaymentDto>();
					}

					// Get ticket details
					if (salesMonthlyMembershipFeePaymentDtoItems != null
							&& !salesMonthlyMembershipFeePaymentDtoItems.isEmpty()) {
						salesMonthlyMembershipFeeTicketsDtoItemsList = new ArrayList<List<SalesMonthlyMembershipFeeTicketsDto>>();

						if (LMAppChangeFlag) {
							for (SalesMonthlyMembershipFeePaymentDto smmfpDto : salesMonthlyMembershipFeePaymentDtoItems) {
								salesMonthlyMembershipFeeTicketsDtoItems = hmml01000Logic
										.getSalesMonthlyMembershipFeeTicketsDtoListApp(smmfpDto.getCompanyCd(),
												smmfpDto.getOfficeCd(), smmfpDto.getTermId(),
												smmfpDto.getSmmfgNo(), smmfpDto.getSmmfpNo(), smmfpDto.getRegistKbn());

								salesMonthlyMembershipFeeTicketsDtoItemsList
										.add(salesMonthlyMembershipFeeTicketsDtoItems);
							}
						} else {
							for (SalesMonthlyMembershipFeePaymentDto smmfpDto : salesMonthlyMembershipFeePaymentDtoItems) {
								salesMonthlyMembershipFeeTicketsDtoItems = hmml01000Logic
										.getSalesMonthlyMembershipFeeTicketsDtoList(smmfpDto.getCompanyCd(),
												smmfpDto.getOfficeCd(), smmfpDto.getTermId(),
												smmfpDto.getSmmfgNo(), smmfpDto.getSmmfpNo(),smmfpDto.getRegistKbn());

								salesMonthlyMembershipFeeTicketsDtoItemsList
										.add(salesMonthlyMembershipFeeTicketsDtoItems);
							}
						}
					}
					// Get product list by sales monthly membership fee payment items
					this.rsvMonthlyMembershipFeePaymentItems = this.hmml01000Logic.getMonthlyMembershipFeeList(
							this.sCompanyCd, this.sOfficeCd, salesMonthlyMembershipFeePaymentDtoItems,
							salesMonthlyMembershipFeeTicketsDtoItemsList);
				}
			}

		}

		// 選択済み商品があれば、取得した商品グループ単位の商品リストの同商品を選択済みにする。
		if (selectedGoodsIdList != null && this.rsvGoodsGroupDtoItems != null) {
			// 選択された商品IDリストを基に合致する商品を探査
			for (String selectedGoodsId : selectedGoodsIdList) {
				breakPoint: for (RsvGoodsGroupDto rGdsGrpDto : this.rsvGoodsGroupDtoItems) {
					List<RsvGoodsDto> rGdsItems = rGdsGrpDto.getRsvGoodsDtoItems();
					for (RsvGoodsDto rGdsDto : rGdsItems) {
						// 商品リストで選択済みの商品
						if (rGdsDto.getGoodsId().equals(selectedGoodsId)) {
							rGdsDto.setGoodsCheck(true);
							break breakPoint;
						}
					}
				}
			}
		}

		// 選択済みコースチケットがあれば、取得したコースチケットリストの同コースチケットを選択済みにする。
		if (this.selectedSalesCourseTicketsDetailsDtoItems != null && this.rsvCourseTicketItems != null) {
			// 選択されたコースチケットリストを基に合致するコースチケットを探査
			for (SalesCourseTicketsDetailsDto selectedSctdDto : this.selectedSalesCourseTicketsDetailsDtoItems) {
				breakPoint: for (RsvGoodsGroupDto rGdsGrpDto : this.rsvCourseTicketItems) {
					List<RsvGoodsDto> rGdsItems = rGdsGrpDto.getRsvGoodsDtoItems();
					for (RsvGoodsDto rGdsDto : rGdsItems) {
						// コースチケットリストで選択済みの商品
						if (selectedSctdDto.getSalesRoundNo().toString().equals(rGdsDto.getGoodsId()) // rGdsDto.getGoodsId()にsalesRoundNoが格納されている
								&& selectedSctdDto.getSalesCourseTicketsNo()
										.equals(rGdsDto.getSalesCourseTicketsNo())) {
							rGdsDto.setGoodsCheck(true);
							break breakPoint;
						}
					}
				}
			}
		}

		// 選択した月額チケットがあれば、取得した月額チケット一覧から同じ月額チケットを選択する。
		if (this.selectedSalesMonthlyMembershipFeeTicketsDtoItems != null && this.rsvMonthlyMembershipFeePaymentItems != null) {
			// 選択されたコースチケットリストを基に合致するコースチケットを探査
			for (SalesMonthlyMembershipFeeTicketsDto selectedSmmfDto : this.selectedSalesMonthlyMembershipFeeTicketsDtoItems) {
				breakPoint: for (RsvGoodsGroupDto rGdsGrpDto : this.rsvMonthlyMembershipFeePaymentItems) {
					List<RsvGoodsDto> rGdsItems = rGdsGrpDto.getRsvGoodsDtoItems();
					for (RsvGoodsDto rGdsDto : rGdsItems) {
						// コースチケットリストで選択済みの商品
						if (selectedSmmfDto.getRoundNo().toString().equals(rGdsDto.getGoodsId()) // rGdsDto.getGoodsId()にRoundNoが格納されている
								&& selectedSmmfDto.getSmmftNo()
										.equals(rGdsDto.getSalesRoundId())) {
							rGdsDto.setGoodsCheck(true);
							break breakPoint;
						}
					}
				}
			}
		}

		return null;
	}

	/**
	 * HMML共通データ設定
	 */
	private void initHmmlDataDto() {

		// HMML共通データ設定
		CompanyDto companyDto = companyDao.selectById(this.sCompanyCd);

		// スタイル指定
		this.hmmlDataDto.setStyleColor("reserve");
		this.hmmlDataDto.setStyleName("white");

		this.hmmlDataDto.setSyaMei(companyDto.getCoKaiinSyaMei());	// 社名
		this.hmmlDataDto.setCompanyCd(this.sCompanyCd);				// 会社コード
		this.hmmlDataDto.setSyaLogoImagePath(companyDto.getCoLogoImage());	// 会社ロゴイメージ
		this.hmmlDataDto.setCompanyUrl(null);		// 会社 URL

		OfficeDto officeDto = officeDao.selectByCompanyCdOfficeCd(this.sCompanyCd, this.sOfficeCd);
		this.hmmlDataDto.setOfficeCd(this.sOfficeCd);			// オフィスコード
		this.hmmlDataDto.setOfName(officeDto.getOfName());		// 店舗名
		this.hmmlDataDto.setOfKname(officeDto.getOfKname());		// オフィス名カナ
		this.hmmlDataDto.setOfPosNo1(officeDto.getOfPostNo1());	// 郵便番号
		this.hmmlDataDto.setOfTel1(officeDto.getOfTel1());		// 電話番号
		String ofAddr = GrStr.nullChanged(this.hmCommonLogic.getItemName(HmConst.HCD_AREA_CD, officeDto.getOfAddCd()), "") +
					GrStr.nullChanged(officeDto.getOfAddress1(), "") +
					GrStr.nullChanged(officeDto.getOfAddress2(), "") +
					GrStr.nullChanged(officeDto.getOfAddress3(), "");
		this.hmmlDataDto.setOfAddressDisp(ofAddr);				// 住所
		this.hmmlDataDto.setOfficeUrl(officeDto.getOfSiteUrl());	// 店舗 URL
		this.hmmlDataDto.setOfLogoImagePath(officeDto.getOfficeLogoImage());	// 店舗ロゴイメージ

		List<OfficeDto> ofList = officeDao.selectByCoCd(this.sCompanyCd);
		this.hmmlDataDto.setOfficeCount(ofList.size());	// 店舗数

		// HMML共通データ設定
		this.hmmlDataDto.setDisplayReservation(false);	// レイアウト予約 非表示
		this.hmmlDataDto.setGoodsGroupList(null);		// 商品グループリスト
		this.hmmlDataDto.setGoodsNameList(null);		// 商品グループ or 商品名称リスト
		this.hmmlDataDto.setGoodsIdList(null);			// 商品ID
		this.hmmlDataDto.setRsvStaffName(null);			// 担当スタッフ名
		this.hmmlDataDto.setRsvStaffImagePath(null);	// 担当スタッフ画像
		// 予約日付 時間設定
		this.hmmlDataDto.setRsvYy(null);
		this.hmmlDataDto.setRsvMm(null);
		this.hmmlDataDto.setRsvDd(null);
		this.hmmlDataDto.setRsvWeekDay(null);
		this.hmmlDataDto.setRsvStart(null);
		this.hmmlDataDto.setRsvEnd(null);
	}

	/**
	 * メニューデフォルトクローズカスタマイズ
	 * @return
	 */
	protected boolean isCustomizeDefaultMenuClose(){
		String customizeDefaultMenuClose =
				this.hmCommonLogic.getStrParam(this.sCompanyCd, null, HmConst.HMML01000_CUSTOMIZE_DEFAULT_MENU_CLOSE);
		return HmConst.PARAM_ON.equals(customizeDefaultMenuClose);
	}

	/**
	 * 自画面遷移(商品グループ絞込み)
	 * @return Class
	 */
	public Class<? extends HmmlPage> doMoveSelfPage() {
		return Hmml01000Page.class;
	}

	/**
	 * 予約担当選択画面遷移
	 * @return Class
	 */
	public Class<? extends HmmlPage> doHmml01001() {

		Boolean logoutStatus = (Boolean) this.session.getAttribute( HmConst.LOGOUT_STATUS );
		if( null == logoutStatus ) {
			return Hmml01000Page.class;		// セッションタイムアウト
		}

		// 選択チェック サービス名「未定」はデータの先頭に存在していることを前提とする
		boolean selectUndecided = false;	// 未定選択フラグ

		// 未定を選択しているか否か
		if (this.rsvMiteiItems != null) {
			for (RsvGoodsGroupDto rsvGdsGroupDto : this.rsvMiteiItems) {
				List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
				for(RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
					if(null != rsvGdsDto.getGoodsCheck() && rsvGdsDto.getGoodsCheck().booleanValue()) {
						if(rsvGdsDto.getGoodsName().equals(HmmlLogic.UNDECIDED_NAME)) {
							selectUndecided = true;	// 「未定」を選択中
						}
					}
				}
			}
		}

		// 選択されたコースチケットをセッションに格納
		this.ticketsSelectedFlg = false;
		if (this.rsvCourseTicketItems != null) {
			this.selectedSalesCourseTicketsDetailsDtoItems =
				this.hmml01000Logic.getSalesCourseTicketsDetailsDtoList(
						this.rsvCourseTicketItems, this.salesCourseTicketsDtoItems, this.salesCourseTicketsDetailsDtoItemsList);

			if (this.selectedSalesCourseTicketsDetailsDtoItems != null) {
				this.ticketsSelectedFlg = true;
			}
		}

		// Store selected sales monthly membership fee payment in session
		this.monthlyMembershipFeePaymentSelectedFlg = false;
		if(this.rsvMonthlyMembershipFeePaymentItems != null) {
			this.selectedSalesMonthlyMembershipFeeTicketsDtoItems =
					this.hmml01000Logic.getSalesMonthlyMembershipFeeTicketList(
							this.rsvMonthlyMembershipFeePaymentItems, this.salesMonthlyMembershipFeePaymentDtoItems, this.salesMonthlyMembershipFeeTicketsDtoItemsList);

			if (this.selectedSalesMonthlyMembershipFeeTicketsDtoItems != null) {
				this.monthlyMembershipFeePaymentSelectedFlg = true;
			}
		}

		boolean goodsSelectedFlg = false;
		for (RsvGoodsGroupDto rsvGdsGroupDto : this.rsvGoodsGroupDtoItems) {
			List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
			for(RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
				if(null != rsvGdsDto.getGoodsCheck() && rsvGdsDto.getGoodsCheck().booleanValue()) {
					if(!selectUndecided) {
						goodsSelectedFlg = true;
						break;
					} else {
						// 未定と他のサービスを選択することはできません。
						FacesMessageUtil.addWarnMessage("Wapp5001");
						return null;
					}
				}
			}
			if (goodsSelectedFlg) {
				break;
			}
		}

		if(!this.ticketsSelectedFlg && !this.monthlyMembershipFeePaymentSelectedFlg && !selectUndecided && !goodsSelectedFlg) {
			// なにも選択されていない
			FacesMessageUtil.addWarnMessage("Wapp5002");
			return null;
		}

		// 担当者未定モード
		if (this.hmml01001SkipFlg) {
			// 選択された商品
			List<String> goodsIdList = this.hmml01000Logic.getSelectedGoodsID(rsvGoodsGroupDtoItems); // 選択商品ID取得
			if (goodsIdList != null && goodsIdList.size() > 0) {
				this.optGoodsGroupDtoItems = this.hmml01000Logic.getOptionGoodsGroupIdList(this.sCompanyCd, this.sOfficeCd, goodsIdList);	//選択商品に対応するオプション商品取得
				if (this.optGoodsGroupDtoItems.size() != 0) { // オプション商品あり
					if (this.copyGoodsGroupDtoItems == null) { // コピー作成
						this.copyGoodsGroupDtoItems = this.rsvGoodsGroupDtoItems;
					}
				}
			}
			List<String> goodsNameList = new ArrayList<String>();
			for (RsvGoodsGroupDto rGdsGrpDto :rsvGoodsGroupDtoItems) {
				List<RsvGoodsDto> rGdsItems = rGdsGrpDto.getRsvGoodsDtoItems();
				for (RsvGoodsDto rGdsDto : rGdsItems) {
					if (rGdsDto.getGoodsCheck()) { // 商品選択でチェック済
						goodsNameList.add(rGdsDto.getGoodsName());
					}
				}
			}
			//サービスリストのコースチケット利用には商品IDが入っていない(回目が入っている)ので選択したチケット詳細から商品IDを追加
//			if (this.selectedSalesCourseTicketsDetailsDtoItems != null || this.selectedSalesMonthlyMembershipFeeTicketsDtoItems != null) {
//				for (SalesCourseTicketsDetailsDto sctdDto : this.selectedSalesCourseTicketsDetailsDtoItems) {
//					goodsIdList.add(sctdDto.getGoodsId());
//					goodsNameList.add(sctdDto.getCtdName());
//				}
//				for(SalesMonthlyMembershipFeeTicketsDto smmfp : this.selectedSalesMonthlyMembershipFeeTicketsDtoItems) {
//					goodsIdList.add(smmfp.getGoodsId());
//					goodsNameList.add(smmfp.getGoodsName());
//				}
//			}
			if (this.selectedSalesCourseTicketsDetailsDtoItems != null) {
				for (SalesCourseTicketsDetailsDto sctdDto : this.selectedSalesCourseTicketsDetailsDtoItems) {
					goodsIdList.add(sctdDto.getGoodsId());
					goodsNameList.add(sctdDto.getCtdName());
				}

			}
			if (this.selectedSalesMonthlyMembershipFeeTicketsDtoItems != null) {
				for(SalesMonthlyMembershipFeeTicketsDto smmfp : this.selectedSalesMonthlyMembershipFeeTicketsDtoItems) {
					goodsIdList.add(smmfp.getGoodsId());
					goodsNameList.add(smmfp.getGoodsName());
				}
			}
			this.hmmlDataDto.setGoodsIdList(goodsIdList);
			this.hmmlDataDto.setGoodsNameList(goodsNameList);

			// 選択されたサービスの合計料金
			this.serviceTotalPrice = hmml01001Logic.getServiceTotalPriceIncledeMitei(this.sCompanyCd, this.sOfficeCd, this.rsvMiteiItems, this.rsvGoodsGroupDtoItems);
			this.hmmlDataDto.setServiceTotalPrice(this.serviceTotalPrice);

			// 選択されたサービスの合計料金（総額表示）
			this.serviceTotalPriceIncludeTax = hmml01001Logic.getServiceTotalPriceMiteiIncludeTax(this.sCompanyCd, this.sOfficeCd, this.rsvMiteiItems, this.rsvGoodsGroupDtoItems, this.lmGoodsDispTaxKbn);
			this.hmmlDataDto.setServiceTotalPriceIncludeTax(this.serviceTotalPriceIncludeTax);

			// 選択されたサービスに要する時間
			if (this.ticketsSelectedFlg == false && this.monthlyMembershipFeePaymentSelectedFlg == false) {
				this.serviceTotalTime = hmml01001Logic.getServiceTotalTimeIncludeMitei(this.rsvMiteiItems, this.rsvGoodsGroupDtoItems);
			} else if (this.monthlyMembershipFeePaymentSelectedFlg == false){
				this.serviceTotalTime = hmml01001Logic.getServiceTotalTimeIncludeCourseTickets(this.rsvGoodsGroupDtoItems, this.rsvCourseTicketItems);
			} else if(this.ticketsSelectedFlg == false) {
				this.serviceTotalTime = hmml01001Logic.getServiceTotalTimeIncludeMonthlyMembershipFeePayment(this.rsvGoodsGroupDtoItems, this.rsvMonthlyMembershipFeePaymentItems);
			} else if (this.ticketsSelectedFlg == true && this.monthlyMembershipFeePaymentSelectedFlg == true) {
				this.serviceTotalTime = hmml01001Logic.getServiceTotalTime(this.rsvCourseTicketItems, this.rsvMonthlyMembershipFeePaymentItems, this.rsvGoodsGroupDtoItems);
			}

			// 担当者と次画面の設定
			this.tantouId = null;
			this.tantouName = "指名なし";
			return Hmml01002Page.class;
		}

		//同行者登録画面へ
		this.accompanyFlag = false;
		if(logoutStatus == false && this.isCustomizeReservationAccompanyInquiries()) {
			return Hmml01015Page.class;
		}

		return Hmml01001Page.class;
	}

	/**
	 * 予約タイムテーブル07の予約ボタンクリック時のJavScript取得
	 * @return JavaScript文字列
	 */
	public String getAncIdName(){
		return "service" + this.goodsGroupIndex.toString();
	}

	/**
	 * 作業時間を分単位で取得
	 * @return 分
	 */
	public String getWorkingMm() {
		return "0";
	}

	/**
	 * 予約タイムテーブル07の予約ボタンクリック時のJavScript取得（コースチケット）
	 * @return JavaScript文字列
	 */
	public String getAnchorIdCourseTicketsName(){
		return "svc" + "t" + String.format("%1$03d", this.rsvCourseTicketIndex) + String.format("%1$06d", 999999);
	}

	/**
	 * 予約タイムテーブル07の予約ボタンクリック時のJavScript取得（コースチケット明細）
	 * @return JavaScript文字列
	 */
	public String getAnchorIdCourseTicketsDetailName(){
		return "svc" + "t" + String.format("%1$03d", this.rsvCourseTicketIndex) + String.format("%1$03d", this.rsvGoodsDtoIndex) + String.format("%1$03d", this.salesRoundId);
	}

	/**
	 * 予約タイムテーブル07の予約ボタンクリック時のJavScript取得（Sales Monthly Membership Fee Ticket）
	 * @return JavaScript文字列
	 */
	public String getAnchorIdMonthlyMembershipTicketsName(){
		return "svc" + "m" + String.format("%1$03d", this.rsvMonthlyMembershipFeePaymentIndex) + String.format("%1$06d", 999999);
	}

	/**
	 * 予約タイムテーブル07の予約ボタンクリック時のJavScript取得（Sales Monthly Membership Fee Ticket）
	 * @return JavaScript文字列
	 */
	public String getAnchorIdMonthlyMembershipTicketsDetailName(){
		return "svc" + "m" + String.format("%1$03d", this.rsvMonthlyMembershipFeePaymentIndex) + String.format("%1$03d", this.rsvGoodsDtoIndex) + String.format("%1$03d", this.salesRoundId);
	}

	/**
	 * 予約タイムテーブル07の予約ボタンクリック時のJavScript取得
	 * @return JavaScript文字列
	 */
	public String getAnchorIdName(){
		if (this.isCustomizeHotyoga()) {
			return "svc" + String.format("%1$05d", this.rsvGoodsGroupDtoIndex) + String.format("%1$05d", this.rsvGoodsDtoIndex);
		} else {
			return "svc" + "1" + String.format("%1$04d", this.rsvGoodsGroupDtoIndex) + String.format("%1$05d", this.rsvGoodsDtoIndex);
		}
	}

	// 2018/10/10 test add
	/**
	 * 予約タイムテーブル07の予約ボタンクリック時のJavScript取得
	 * @return JavaScript文字列
	 */
	public String getAnchorIdOnClick(){
		if (this.isCustomizeHotyoga()) {
			return "checkSvc(this.name,'')";
		} else {
			// if (goodsGroup == "flg"){
			if(this.goodsGroupDoubleNoFlg){
				// 該当するフラグがtrueの場合
				// [org] return "checkSvc(this.name,'" + "svc" + "1" + String.format("%1$04d", this.rsvGoodsGroupDtoIndex) + String.format("%1$05d", this.rsvGoodsDtoIndex) + "')";
				return "checkSvc(this.name,'" + "svc" + "1" + String.format("%1$04d", this.rsvGoodsGroupDtoIndex) + String.format("%1$05d", this.rsvGoodsDtoIndex) + "')";
			} else {
				return "checkSvc(this.name,'')";
			}
		}
	}

	/**
	 * 予約タイムテーブル07の予約ボタンクリック時のJavScript取得（未定）
	 * @return JavaScript文字列
	 */
	public String getAnchorIdMiteiName(){
		return "svc" + String.format("%1$05d", this.rsvMiteiIndex) + String.format("%1$05d", this.rsvGoodsDtoIndex);
	}

	/**
	 * 作業時間を分単位で取得
	 * @return 分
	 */
	public String getWorkingMinutes() {
		RsvGoodsGroupDto rsvGdsGroupDto = this.rsvGoodsGroupDtoItems.get(this.rsvGoodsGroupDtoIndex);
		List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
		RsvGoodsDto rsvGdsDto = rsvGdsDtoItems.get(this.rsvGoodsDtoIndex);

		Integer hh = Integer.parseInt(GrDate.timestampToStr(rsvGdsDto.getWorkingHours(), "HH"));
		Integer mm = Integer.parseInt(GrDate.timestampToStr(rsvGdsDto.getWorkingHours(), "mm"));
		Integer minutes = (hh * 60) + mm;
		return minutes.toString();
	}

	/**
	 * 作業時間を分単位で取得（未定リスト）
	 * @return 分
	 */
	public String getWorkingMiteiMinutes() {
		RsvGoodsGroupDto rsvGdsGroupDto = this.rsvMiteiItems.get(0);
		List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
		RsvGoodsDto rsvGdsDto = rsvGdsDtoItems.get(0);

		Integer hh = Integer.parseInt(GrDate.timestampToStr(rsvGdsDto.getWorkingHours(), "HH"));
		Integer mm = Integer.parseInt(GrDate.timestampToStr(rsvGdsDto.getWorkingHours(), "mm"));
		Integer minutes = (hh * 60) + mm;
		return minutes.toString();
	}

	/**
	 * 作業時間を分単位で取得（コースチケット明細）
	 * @return 分
	 */
	public String getWorkingMinutesCourseTickets() {
		RsvGoodsGroupDto rsvGdsGroupDto = this.rsvCourseTicketItems.get(this.rsvCourseTicketIndex);
		List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
		RsvGoodsDto rsvGdsDto = rsvGdsDtoItems.get(this.rsvGoodsDtoIndex);

		Integer hh = Integer.parseInt(GrDate.timestampToStr(rsvGdsDto.getWorkingHours(), "HH"));
		Integer mm = Integer.parseInt(GrDate.timestampToStr(rsvGdsDto.getWorkingHours(), "mm"));
		Integer minutes = (hh * 60) + mm;
		return minutes.toString();
	}

	/**
	 * Get working hours in minutes (monthly membership ticket details)
	 * @return 分
	 */
	public String getWorkingMinutesMinutesMonthlyMembership() {
		RsvGoodsGroupDto rsvGdsGroupDto = this.rsvMonthlyMembershipFeePaymentItems.get(this.rsvMonthlyMembershipFeePaymentIndex);
		List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
		RsvGoodsDto rsvGdsDto = rsvGdsDtoItems.get(this.rsvGoodsDtoIndex);

		Integer hh = Integer.parseInt(GrDate.timestampToStr(rsvGdsDto.getWorkingHours(), "HH"));
		Integer mm = Integer.parseInt(GrDate.timestampToStr(rsvGdsDto.getWorkingHours(), "mm"));
		Integer minutes = (hh * 60) + mm;
		return minutes.toString();
	}
	/**
	 * true 最終予約可能時間の設定無し
	 * @return
	 */
	public boolean isNullGddLastReservationTime() {
		RsvGoodsGroupDto rsvGdsGroupDto = this.rsvGoodsGroupDtoItems.get(this.rsvGoodsGroupDtoIndex);
		List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
		RsvGoodsDto rsvGdsDto = rsvGdsDtoItems.get(this.rsvGoodsDtoIndex);

		if (rsvGdsDto.getGddLastReservationTime() == null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 作業時間を分単位で取得（コースチケット）
	 * @return 分
	 */
	public String getWorkingMinutesTickets() {
		return "0";
	}

	/**
	 * 希望日時 関連アイテム諸設定 (OMGカスタマイズ用)
	 * @return String
	 */
	public String getTimeNow(){
		Calendar cal = Calendar.getInstance();

		// 「分」選択ボックスの初期値設定
		// 5分刻みにする
		int i;
		int cnt;
		i=cal.get(Calendar.MINUTE);
		//繰上げ

		for(cnt=0 ; i%5 != 0; i++, cnt++);
		if(i==60){
			i=0;
		}else{
			revPreDatemin = String.valueOf(i);
		}
		if(i < 10){
			revPreDatemin = "0" + revPreDatemin;
		}

		// 時間・日付の繰上げ対応
		if(0 < cnt){
			cal.add(Calendar.MINUTE, cnt);
		}

		// 「時間」選択ボックスの初期値設定
		i=cal.get(Calendar.HOUR_OF_DAY);
		revPreDatehour = String.valueOf(i);
		if(revPreDatehour.length()==1)
			revPreDatehour = "0" + revPreDatehour;

		//日付テキスト初期値
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd");
		String strDate = sdf.format(cal.getTime());

		return strDate;
	}

	/**
	 * HMML用のレイアウトHTML指定
	 * @return String
	 */
	public String getLayout(){

		return HmConst.HMML_LAYOUT_HTML;
	}

	/**
	 * true 商品説明なし
	 * @return
	 */
	public boolean isNullGoodsText() {
		RsvGoodsGroupDto rsvGdsGroupDto = this.rsvGoodsGroupDtoItems.get(this.rsvGoodsGroupDtoIndex);
		List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
		RsvGoodsDto rsvGdsDto = rsvGdsDtoItems.get(this.rsvGoodsDtoIndex);

		if ("".equals(rsvGdsDto.getGdsSdGoodsText())) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * true コースチケット用 商品説明なし
	 * @return
	 */
	public boolean isNullCourseTicketText() {
		RsvGoodsGroupDto rsvGdsGroupDto = this.rsvCourseTicketItems.get(this.rsvCourseTicketIndex);

		if (rsvGdsGroupDto.getGdsSdGoodsText() == null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * true For Sales Monthly Membership Fee Tickets No product description
	 * @return
	 */
	public boolean isNullSalesMonthlyMembershipTicketText() {
		RsvGoodsGroupDto rsvGdsGroupDto = this.rsvMonthlyMembershipFeePaymentItems.get(this.rsvMonthlyMembershipFeePaymentIndex);

		if (rsvGdsGroupDto.getGdsSdGoodsText() == null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 商品画像有無
	 */
	public boolean isGdsImg() {
		RsvGoodsDto rsvGoodsDto = this.rsvGoodsGroupDtoItems.get(this.rsvGoodsGroupDtoIndex).getRsvGoodsDtoItems().get(this.rsvGoodsDtoIndex);

		if( rsvGoodsDto.getGoodsImage() != null ) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 商品画像有無(コースチケット)
	 */
	public boolean isGdsImgCt() {
		RsvGoodsGroupDto rsvGoodsGroupDto = this.rsvCourseTicketItems.get( this.rsvCourseTicketIndex);

		if( rsvGoodsGroupDto.getGdsGoodsImage() != null ) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * Product image availability (sales monthly membership fee payment)
	 */
	public boolean isGdsImgCtMonthlyMem() {
		RsvGoodsGroupDto rsvGoodsGroupDto = this.rsvMonthlyMembershipFeePaymentItems.get( this.rsvMonthlyMembershipFeePaymentIndex);

		if( rsvGoodsGroupDto.getGdsGoodsImage() != null ) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 商品画像取得
	 * @throws IOException
	 */
	public String getRsvGdsImgSrc() throws IOException {
		RsvGoodsDto rsvGoodsDto = rsvGoodsGroupDtoItems.get(this.rsvGoodsGroupDtoIndex).getRsvGoodsDtoItems().get(this.rsvGoodsDtoIndex);
		String imageName = rsvGoodsDto.getGoodsImage();
		String imageUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +  "/" + HmConst.COMPANY_FOLDER_NAME + "/"+ this.sCompanyCd +"/" + HmConst.GOODS_FOLDER_NAME +"/"
				+ rsvGoodsDto.getGoodsId() + "/" + HmConst.GOODS_IMG_FOLDER_NAME + "/" + imageName;
		return imageUrl;
	}

	/**
	 * 商品画像取得(コースチケット)
	 * @throws IOException
	 */
	public String getRsvGdsGrpImgSrc() throws IOException {
		RsvGoodsGroupDto rsvGoodsGroupDto = this.rsvCourseTicketItems.get( this.rsvCourseTicketIndex);
		String imageName = rsvGoodsGroupDto.getGdsGoodsImage();
		String imageUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +  "/" + HmConst.COMPANY_FOLDER_NAME + "/"+ this.sCompanyCd +"/" + HmConst.GOODS_FOLDER_NAME +"/"
				+ rsvGoodsGroupDto.getGdsGoodsId() + "/" + HmConst.GOODS_IMG_FOLDER_NAME + "/" + imageName;
		return imageUrl;
	}

	/**
	 * 商品グループ背景色
	 * @return
	 */
	public String getgoodsGroupBackgroundColorStyle() {

		RsvGoodsGroupDto rsvGoodsGroupDto = rsvGoodsGroupDtoItems.get(this.rsvGoodsGroupDtoIndex);
		if (!GrStr.isBlank(rsvGoodsGroupDto.getLmBackgroundColor())) {
			return "background-color:" + rsvGoodsGroupDto.getLmBackgroundColor() + ";";
		} else {
			return "";
		}
	}

	/**
	 * 商品グループ文字色
	 * @return
	 */
	private String getgoodsGroupFontColor() {

		RsvGoodsGroupDto rsvGoodsGroupDto = rsvGoodsGroupDtoItems.get(this.rsvGoodsGroupDtoIndex);
		if (!GrStr.isBlank(rsvGoodsGroupDto.getLmFontColor())) {
			return "color:" + rsvGoodsGroupDto.getLmFontColor() + ";";
		} else {
			return "";
		}
	}
	public String getgoodsGroupNameStyle() {
		return getgoodsGroupFontColor();
	}
	public String getprice_titleStyle() {
		return getgoodsGroupFontColor();
	}
	public String gettime_titleStyle() {
		return getgoodsGroupFontColor();
	}
	public String gettime_title_hStyle() {
		return getgoodsGroupFontColor();
	}
	/**
	 * 商品価格表示が税抜きならtrue
	 * @return
	 */
	public boolean isGoodsPriceTax() {
		if(HmConst.LM_GOODS_DISP_TAX_KBN_ZEINUKI.equals(lmGoodsDispTaxKbn)){
			return true;
		}else  {
			return false;
		}
	}

}
