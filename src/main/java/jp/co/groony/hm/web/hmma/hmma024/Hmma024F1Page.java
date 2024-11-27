package jp.co.groony.hm.web.hmma.hmma024;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.RedirectScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.ConsumptionTaxRateDao;
import jp.co.groony.hm.dao.SalesMonthlyMembershipFeeGoodsDao;
import jp.co.groony.hm.dao.SalesMonthlyMembershipFeeGoodsDetailsDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.MonthlyMembershipFeeGoodsDetailsDto;
import jp.co.groony.hm.dto.MonthlyMembershipFeeGoodsDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeGoodsDetailsDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeGoodsDto;
import jp.co.groony.hm.logic.GoodsLogic;
import jp.co.groony.hm.web.hmma.hmma090.Hmma090A3Page;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * 月会費制-購入一覧
 */
public class Hmma024F1Page extends Hmma024Page {
	/**
	 * 登録日
	 */
	@SubapplicationScope
	@DateTimeConverter(pattern = "yyyy/MM/dd HH:mm:ss")
	public Timestamp registDate;
	/**
	 * 顧客コード
	 */
	@SubapplicationScope
	@Required(target = "doInsert,doUpdate")
	public Integer kokyakuCd;
	/**
	 * 顧客
	 */
	@PageScope
	public String kyaName;
	/**
	 * 選択したチケットの商品ID
	 */
	@SubapplicationScope
	@Required(target = "doHmma024E6,doInsert")
	public String ticketGoodsId;
	/**
	 * 登録人
	 */
	@SubapplicationScope
	public String registeredPerson;

	/**
	 * 登録者項目
	 */
	@SubapplicationScope
	public List<FormListDto> registeredPersonItems;

	/**
	 * 最終修正日
	 */
	@SubapplicationScope
	@DateTimeConverter(pattern = "yyyy/MM/dd HH:mm:ss")
	public Timestamp updateDate;

	/**
	 * 最終更新ユーザ
	 */
	@SubapplicationScope
	public String lastUpdatedByUsers;

	/**
	 * 最終更新ユーザアイテム
	 */
	@SubapplicationScope
	public List<FormListDto> lastUpdatedByUsersItems;

	/**
	 * 契約日
	 */
	@SubapplicationScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	@Required(target = "doInsert")
	public Date contractDate;

	/**
	 * 契約担当者
	 */
	@SubapplicationScope
	@Required(target = "doInsert")
	public String contracterName;

	/**
	 * 契約担当者
	 */
	@SubapplicationScope
	public List<FormListDto> contracterNameItems;


	/**
	 * 商品
	 */
	@SubapplicationScope
	public List<FormListDto> officeCdItems;

	/**
	 * 決済方法
	 */
	@SubapplicationScope
	@Required(target = "doInsert")
	public Integer methodOfPayment;

	/**
	 * 決済方法
	 */
	@PageScope
	public List<FormListDto> methodOfPaymentItems;

	/**
	 * 利用開始日
	 */
	@SubapplicationScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	@Required(target = "doInsert")
	public Date usageStartDate;

	/**
	 * 次回売上計上日
	 */
	@SubapplicationScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	@Required(target = "doInsert")
	public Date dateOfNextSalesRecord;

	/**
	 * 有効期限
	 */
	@SubapplicationScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	@Required(target = "doInsert")
	public Date dateOfExpire;

	/**
	 * ステータス
	 */
	@SubapplicationScope
	@Required(target = "doInsert")
	public Integer status;

	/**
	 * ステータス
	 */
	@PageScope
	public List<FormListDto> statusItems;

	/**
	 * 退会日
	 */
	@SubapplicationScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	@Required(target = "doInsert")
	public Date dateOfResignation;


	/**
	 * SalesMonthlyGoodsDetailsDao
	 */
	public SalesMonthlyMembershipFeeGoodsDetailsDao salesMonthlyGoodsDetailsDao;

	/**
	 * 消費税率DAO
	 */
	public ConsumptionTaxRateDao consumptionTaxRateDao;

	/**
	 * Sales posting dates list
	 */
	@SubapplicationScope
	public List<FormListDto> salesPostingDateItems;

	/**
	 * 期限日
	 */
	@SubapplicationScope
	public List<FormListDto> deadlineItems;

	/**
	 * 会員番号
	 */
	@PageScope
	public String publicKaiinNo;

	/**
	 * 休会
	 */
	@SubapplicationScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	@Required(target = "doInsert, doUpdate")
	public Date pausePeriod;

	/**
	 * termId
	 */
	@PageScope
	@Required(target = "doInsert")
	public String termId;
	/**
	 * updUser
	 */
	@SubapplicationScope
	@Required(target = "doInsert")
	public String updUser;

	/**
	 * ofName
	 */
	@SubapplicationScope
	public String ofName;

	/**
	 * updDate
	 */
	@PageScope
	@DateTimeConverter(pattern = "yyyy/MM/dd")
	public Timestamp updDate;

	/**
	 * isEditPage flag
	 */
	@PageScope
	public boolean isEditPage;

	/**
	 * SalesMonthlyGoodsDao
	 */
	public SalesMonthlyMembershipFeeGoodsDao salesMonthlyGoodsDao;

	/**
	 * MembershipFeeGoodsDtoItems
	 */
	@SubapplicationScope
	public List<MonthlyMembershipFeeGoodsDto> membershipFeeGoodsDtoItems;

	/**
	 * round number passed to E6 screen
	 */
	@RedirectScope
	public Integer roundNoParam;

	/**
	 * goodsId passed to E6 screen
	 */
	@RedirectScope
	public String goodsIdParam;
	/**
	 * KokyakuDtoItems
	 */
	public List<KokyakuDto> kokyakuDtoItems;

	/**
	 * hmma024F1Logic
	 */
	public Hmma024F1Logic hmma024F1Logic;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg024F1;


	/**
	 * 合計施術時間(分)
	 */
	@SubapplicationScope
	public Integer totalTreatmentTimeMinutes;

	/**
	 * 店舗コード
	 */
	@SubapplicationScope
	@Required(target = "doInsert")
	public Integer officeCd;

	/**
	 * 合計回数
	 */
	@SubapplicationScope
	public Integer totalNoOfTickets;

	/**
	 * 売上金額(
	 */
	@SubapplicationScope
	@NumberConverter(pattern = "#,###")
	public Integer totalAmountSpents;

	/**
	 * 商品名
	 */
	@SubapplicationScope
	public String gdsGoodsName;

	/**
	 * 合計利用金額
	 */
	@SubapplicationScope
	@Required(target = "doInsert")
	@NumberConverter(pattern="#,###")
	public Integer totalAvailablePrice;

	/**
	 * 月会費No
	 */
	@PageScope
	public Integer smmfgNo;
	
	/**
	 * 商品管理共通ロジック
	 */
	public GoodsLogic goodsLogic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma024F1";

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		return null;
	}

	public Class<?> prerender() {
		this.setSessionObjects();
		/* レイアウト情報設定 */
		this.setInfoForLayout();

		this.statusItems = this.getStatusList();
		this.methodOfPaymentItems = this.getPaymentList();
		this.contracterNameItems = hmma024F1Logic.getTantouList(this.hansokuUserDto.getCompanyCd());
		this.lastUpdatedByUsersItems = hmma024F1Logic.getTantouList(this.hansokuUserDto.getCompanyCd());
		this.registeredPersonItems = hmma024F1Logic.getTantouList(this.hansokuUserDto.getCompanyCd());
		this.kokyakuDtoItems = hmma024F1Logic.GetAllUserNamesByCompnayCd(this.getCompanyDto().getCompanyCd());
		this.officeCdItems = hmma024F1Logic.getSalesStoreList(this);
		this.membershipFeeGoodsDtoItems = hmma024F1Logic.GetAllGoodsNames(this.getCompanyDto().getCompanyCd());
		this.salesPostingDateItems=hmma024F1Logic.setSalesPostingDateList(this);
		this.deadlineItems=hmma024F1Logic.setDeadlineList(this);
		this.gdsGoodsName = goodsName;

		// 編集の場合
		if (this.targetSalesMonthlyMembershipFeeGoodsDto != null) {
			this.officeCd = this.targetSalesMonthlyMembershipFeeGoodsDto.getOfficeCd();
			this.termId = this.targetSalesMonthlyMembershipFeeGoodsDto.getTermId();
			this.smmfgNo = this.targetSalesMonthlyMembershipFeeGoodsDto.getSmmfgNo();
		}
		if (this.smmfgNo == null && !isEditEnabled && this.officeCd == null) {
			this.removeStoredValues();
		}
		Integer editSaleProceeds = 0;

		// 登録の場合
		if (this.smmfgNo != null && !isEditEnabled && this.officeCd != null) {

			this.isEditPage = true;
			// salesMonthlyMembershipFeeGoodsDetailsItemsデータがテーブルから取得する場合
			SalesMonthlyMembershipFeeGoodsDto salesInfo = salesMonthlyGoodsDao
					.selectMonthlyGoods(this.getHansokuUserDto().getCompanyCd(), officeCd, termId, smmfgNo);
			if (salesInfo != null) {
				this.registDate = this.registDate != null && !this.registDate.equals(salesInfo.getRegDate())
						? this.registDate
						: salesInfo.getRegDate();
				this.registeredPerson =  this.registeredPerson != null
						&& !this.registeredPerson.equalsIgnoreCase(salesInfo.getRegUser()) ? this.registeredPerson
								:hmma024F1Logic.getHansokuUserName(this.hansokuUserDto.getCompanyCd(), salesInfo.getRegUser());

				this.updateDate = this.updateDate != null
						&& !this.updateDate.equals(salesInfo.getTimestamp()) ? this.updateDate
								: salesInfo.getTimestamp();
				this.lastUpdatedByUsers =  this.lastUpdatedByUsers != null
						&& !this.lastUpdatedByUsers.equalsIgnoreCase(salesInfo.getUpdUser()) ? this.lastUpdatedByUsers
								:hmma024F1Logic.getHansokuUserName(this.hansokuUserDto.getCompanyCd(), salesInfo.getUpdUser());

				this.contractDate = this.contractDate != null
						&& !this.contractDate.equals(new Date(salesInfo.getContractDate().getTime()))
								? this.contractDate
								: new Date(salesInfo.getContractDate().getTime());
				this.contracterName = this.contracterName != null
						&& !this.contracterName.equalsIgnoreCase(salesInfo.getContractPersonnel()) ? this.contracterName
								: salesInfo.getContractPersonnel();
				this.methodOfPayment = this.methodOfPayment != null
						&& this.methodOfPayment != salesInfo.getPaymentMethod() ? this.methodOfPayment
								: salesInfo.getPaymentMethod();
				this.usageStartDate = this.usageStartDate != null
						&& !this.usageStartDate.equals(new Date(salesInfo.getUseStartDate().getTime()))
								? this.usageStartDate
								: new Date(salesInfo.getUseStartDate().getTime());
				this.dateOfNextSalesRecord = this.dateOfNextSalesRecord != null
						&& !this.dateOfNextSalesRecord.equals(new Date(salesInfo.getNextSalesPostingDate().getTime()))
								? this.dateOfNextSalesRecord
								: new Date(salesInfo.getNextSalesPostingDate().getTime());
				this.dateOfExpire = this.dateOfExpire != null
						&& !this.dateOfExpire.equals(new Date(salesInfo.getExpirationDate().getTime()))
								? this.dateOfExpire
								: new Date(salesInfo.getExpirationDate().getTime());
				this.status = this.status != null && this.status != salesInfo.getStatus() ? this.status
						: salesInfo.getStatus();

				if (salesInfo.getWithdrawalDate() != null) {
					this.dateOfResignation = this.dateOfResignation != null
							&& !this.dateOfResignation.equals(new Date(salesInfo.getWithdrawalDate().getTime()))
									? this.dateOfResignation
									: new Date(salesInfo.getWithdrawalDate().getTime());
				}
				if (salesInfo.getRecessUntilDate() != null) {
					this.pausePeriod = this.pausePeriod != null
							&& !this.pausePeriod.equals(new Date(salesInfo.getRecessUntilDate().getTime()))
									? this.pausePeriod
									: new Date(salesInfo.getRecessUntilDate().getTime());
				}

				this.kyaName = this.kyaName != null && !this.kyaName.equalsIgnoreCase(salesInfo.getKyaName())
						? this.kyaName
						: salesInfo.getKyaName();

				this.publicKaiinNo = this.publicKaiinNo != null && this.publicKaiinNo != (hmma024F1Logic
						.getKokyaku(this.getHansokuUserDto().getCompanyCd(), salesInfo.getKokyakuCd())
						.getKyaPublicKaiinNo())
								? this.publicKaiinNo
								: (hmma024F1Logic
										.getKokyaku(this.getHansokuUserDto().getCompanyCd(), salesInfo.getKokyakuCd())
										.getKyaPublicKaiinNo());

				this.kokyakuCd = this.kokyakuCd != null && this.kokyakuCd != (hmma024F1Logic
						.getKokyaku(this.getHansokuUserDto().getCompanyCd(), salesInfo.getKokyakuCd()).getKokyakuCd())
								? this.kokyakuCd
								: (hmma024F1Logic
										.getKokyaku(this.getHansokuUserDto().getCompanyCd(), salesInfo.getKokyakuCd())
										.getKokyakuCd());

				this.gdsGoodsName = this.gdsGoodsName != null
						&& !this.gdsGoodsName.equalsIgnoreCase(salesInfo.getGoodsName()) ? this.gdsGoodsName
								: salesInfo.getGoodsName();
				this.goodsName = this.goodsName != null && !this.goodsName.equalsIgnoreCase(salesInfo.getGoodsName())
						? this.goodsName
						: salesInfo.getGoodsName();
				this.salesPostingDate = this.salesPostingDate != null ? this.salesPostingDate
						: salesInfo.getSalesPostingDay();
				this.deadLine = this.deadLine != null && this.deadLine != 0 ? this.deadLine : salesInfo.getDeadline();

				List<SalesMonthlyMembershipFeeGoodsDetailsDto> usageFrequencySales=hmma024F1Logic.selectSalesGoodsDetailById(this);
				this.usageFrequency = this.usageFrequency != null
						&& this.usageFrequency != usageFrequencySales.size() ? this.usageFrequency
								: usageFrequencySales.size();

				this.smmfgNo = this.smmfgNo != null && this.smmfgNo != salesInfo.getSmmfgNo() ? this.smmfgNo
						: salesInfo.getSmmfgNo();
				this.termId = this.termId != null && this.termId != salesInfo.getTermId() ? this.termId
						: salesInfo.getTermId();
				this.officeCd = this.officeCd != null && this.officeCd != salesInfo.getOfficeCd() ? this.officeCd
						: salesInfo.getOfficeCd();
				this.updUser = this.updUser != null && !this.updUser.equalsIgnoreCase(salesInfo.getUpdUser())
						? this.updUser
						: salesInfo.getUpdUser();

				this.ofName = this.ofName != null && !this.ofName.equalsIgnoreCase(salesInfo.getOfName()) ? this.ofName
						: salesInfo.getOfName();

				this.ticketGoodsId = this.ticketGoodsId != null
						&& !this.ticketGoodsId.equalsIgnoreCase(salesInfo.getGoodsId()) ? this.ticketGoodsId
								: salesInfo.getGoodsId();

				if (this.usageFrequency > 0) {
					this.totalAvailablePrice = this.totalAvailablePrice != null && this.totalAvailablePrice != 0
							&& this.totalAvailablePrice != salesInfo.getSaleProceeds() ? this.totalAvailablePrice
									: salesInfo.getSaleProceeds();
				} else {
					this.totalAvailablePrice = salesInfo.getSaleProceeds();
				}
				this.salesPostingDate = salesInfo.getSalesPostingDay();
			}

			// salesMonthlyMembershipFeeGoodsDetailsItemsデータがテーブルから取得する場合
			if (null == this.salesMonthlyMembershipFeeGoodsDetailsDtoItems) {
				this.salesMonthlyMembershipFeeGoodsDetailsDtoItems = salesMonthlyGoodsDetailsDao
						.selectUnusedDetailsById(this.getHansokuUserDto().getCompanyCd(), this.officeCd, this.termId,
								this.smmfgNo);
				//利用回数/月間を固定 に設定
				if (salesInfo.getUsageFrequency() != 0 && !this.subscriptionUsageCountFlag) {
					this.subscriptionUsageCountFlag = true;
		    	} else if (salesInfo.getUsageFrequency() == 0 && this.subscriptionUsageCountFlag)
		    		this.subscriptionUsageCountFlag = false;
			}
			if (this.salesMonthlyMembershipFeeGoodsDetailsDtoItems != null) {
				// salesMonthlyMembershipFeeGoodsDetailsItemsデータがHMMA024E6pageから取得する場合
				this.totalNoOfTickets = salesMonthlyMembershipFeeGoodsDetailsDtoItems.size();
				this.totalTreatmentTimeMinutes = 0;
				for (SalesMonthlyMembershipFeeGoodsDetailsDto smmfgdObj : salesMonthlyMembershipFeeGoodsDetailsDtoItems) {
					editSaleProceeds += smmfgdObj.getSaleProceeds();
					this.totalTreatmentTimeMinutes += smmfgdObj.getWorkingMins();
				}
				this.totalAmountSpents = editSaleProceeds;
				this.totalAvailablePrice = this.totalAmountSpents;
			}
		} else {
			this.registDate = GrDate.getSysTimestamp();
			this.updateDate = GrDate.getSysTimestamp();
			this.registeredPerson = this.getHansokuUserDto().getHaUserName();
			this.lastUpdatedByUsers = this.getHansokuUserDto().getHaUserName();
			// 登録の場合
			if (!isEditEnabled && totalAvailablePrice!=null) {
				if (goodsName == null) {
					this.removeStoredValues();
				}
				if (this.salesMonthlyMembershipFeeGoodsDetailsDtoItems != null) {

					this.totalNoOfTickets = salesMonthlyMembershipFeeGoodsDetailsDtoItems.size();
					this.totalTreatmentTimeMinutes = 0;
					for (SalesMonthlyMembershipFeeGoodsDetailsDto smmfgdObj : salesMonthlyMembershipFeeGoodsDetailsDtoItems) {
						editSaleProceeds += smmfgdObj.getSaleProceeds();
						this.totalTreatmentTimeMinutes += smmfgdObj.getWorkingMins();
					}
					this.totalAmountSpents = editSaleProceeds;
					this.totalAvailablePrice = this.totalAmountSpents;
				}
			}
		}

		// 顧客コードが登録中に更新された場合顧客名と会員番号も更新されます。
		if (this.kokyakuCd != null && this.kokyakuCd != hmma024F1Logic
				.getKokyaku(this.getHansokuUserDto().getCompanyCd(), this.kokyakuCd).getKokyakuCd()) {

			// 顧客名
			this.kyaName = this.kyaName != null && this.kyaName.equalsIgnoreCase(
					hmma024F1Logic.getKokyaku(this.getHansokuUserDto().getCompanyCd(), this.kokyakuCd).getKyaName())
							? this.kyaName
							: hmma024F1Logic.getKokyaku(this.getHansokuUserDto().getCompanyCd(), this.kokyakuCd)
									.getKyaName();

			// 会員番号
			this.publicKaiinNo = this.publicKaiinNo != null && this.publicKaiinNo == hmma024F1Logic
					.getKokyaku(this.getHansokuUserDto().getCompanyCd(), this.kokyakuCd).getKyaPublicKaiinNo()
							? this.publicKaiinNo
							: hmma024F1Logic.getKokyaku(this.getHansokuUserDto().getCompanyCd(), this.kokyakuCd)
									.getKyaPublicKaiinNo();

		}

		return null;
	}

	/**
	 * 月会費制-購入一覧-編集-更新履歴
	 * 
	 * @return
	 */
	public String getDoHmma024F2Onclick() {

		// 会計別集計ウインドウの呼び出しJavaScript関数を指定
		if (null != this.targetSalesMonthlyMembershipFeeGoodsDto) {
			return "return " + HmConst.JS_CALL_MM_SALES_UPDATE_HISTORY + "("
					+ this.targetSalesMonthlyMembershipFeeGoodsDto.getOfficeCd() + ", "
					+ this.targetSalesMonthlyMembershipFeeGoodsDto.getTermId() + ", "
					+ this.targetSalesMonthlyMembershipFeeGoodsDto.getSmmfgNo() + ");";
		}

		return "#";
	}

	/**
	 * 商品一覧
	 * @return Class
	 */
	public Class<?> doHmma02400() {
		removeStoredValues();
		return Hmma02400Page.class;
	}

	/**
	 * 商品グループ
	 * @return
	 */
	public Class<?> doHmma02420(){
		removeStoredValues();
		return Hmma02420Page.class;
	}

	/**
	 * 在庫管理
	 * @return
	 */
	public Class<?> doHmma02440(){
		removeStoredValues();
		return Hmma02440Page.class;
	}

	/**
	 * チケット管理（コース）
	 * @return
	 */
	public Class<?> doHmma02474(){
		removeStoredValues();
		return Hmma02474Page.class;
	}

	/**
	 * 特定機材管理
	 * @return
	 */
	public Class<?> doHmma02495(){
		removeStoredValues();
		return Hmma02495Page.class;
	}

	/**
	 * 商品工程設定
	 * @return
	 */
	public Class<?> doHmma090A3(){
		removeStoredValues();
		return Hmma090A3Page.class;
	}

	/*
	 * データ登録処理
	 */
	public Class<?> doInsert() {

		if(this.status != 3) {
			this.dateOfResignation = null;
		}

		if(dateOfExpire == null || dateOfNextSalesRecord == null) {
			//有効な値を入力してください。
			throw new SRuntimeException("Eapp1326");
		} else if(Integer.parseInt(usageStartDate.toString().split("-")[2]) > Integer.parseInt(dateOfExpire.toString().split("-")[2])) {
			//利用開始日が有効期限を過ぎています。
			throw new SRuntimeException("Eapp1327");
//		} else if(usageStartDate.compareTo(GrDate.getSysDate()) < 0) {
//			//利用開始日に過去日は設定できません。
//			throw new SRuntimeException("Eapp1328");
//		} else if(dateOfNextSalesRecord.compareTo(GrDate.getSysDate()) <= 0) {
//			//次回売上計上日に過去日は設定できません。
//			throw new SRuntimeException("Eapp1329");
		} else {
			hmma024F1Logic.insertOfficeCd(this, this.hansokuUserDto.getCompanyCd());
			if (this.smmfgNo != null) {
				hmma024F1Logic.updateData(this);
			} else {
				hmma024F1Logic.insertData(this);
			}
			removeStoredValues();
			return Hmma024E5Page.class;
		}
	}

	public Class<?> doHmma024E6() {
		this.goodsIdParam = this.ticketGoodsId;
		this.roundNoParam = this.usageFrequency;

		return Hmma024E6Page.class;
	}

	public Class<?> doHmma024E5() {
		removeStoredValues();
		isEditPage=false;
		return Hmma024E5Page.class;
	}

	public String getLayout() {
		return HmConst.HMMA_LAYOUT_HTML;
	}

	public Class<?> doMoveSelfPage() {
		return Hmma024F1Page.class;
	}

	/**
	 * 商品の選択後に実行
	 *
	 * @return
	 */
	public Class<?> doSelectGoods() {

		if (GrStr.isBlank(ticketGoodsId)) {

			return null;
		}

		// 商品の取得
		GoodsDto goodsDto = hmma024F1Logic.getGoodsIdDto(getHansokuUserDto().getCompanyCd(), ticketGoodsId);

		// 商品明細 dto
		GoodsDetailsDto goodsDetailsDto = goodsDetailsDao.selectByGoodsId(getHansokuUserDto().getCompanyCd(), officeCd,
				ticketGoodsId);

		// 月会費の取得
		MonthlyMembershipFeeGoodsDto monthlyGoods = hmma024F1Logic.GetAllGoodsData(getHansokuUserDto().getCompanyCd(),
				ticketGoodsId);

		// 月会費明細の取得
		List<MonthlyMembershipFeeGoodsDetailsDto> monthlyTicketsDetailsDtoList = hmma024F1Logic
				.getMonthlyTicketsDetailsDtoList(getHansokuUserDto().getCompanyCd(), ticketGoodsId);
		// チケット名
		goodsName = goodsDto.getGdsGoodsName();
		gdsGoodsName = goodsDto.getGdsGoodsName();
		totalAvailablePrice = monthlyGoods.getTotalAvailablePrice();
		salesPostingDate = monthlyGoods.getSalesPostingDates();
		deadLine = monthlyGoods.getDeadLine();
		if (monthlyGoods.getUsageFrequency() != 0) {
			subscriptionUsageCountFlag = true;
			usageFrequency = monthlyGoods.getUsageFrequency();

		} else {
			subscriptionUsageCountFlag = false;
			usageFrequency = monthlyTicketsDetailsDtoList.size();
		}

		if (this.salesMonthlyMembershipFeeGoodsDetailsDtoItems == null) {
			this.salesMonthlyMembershipFeeGoodsDetailsDtoItems = new ArrayList<SalesMonthlyMembershipFeeGoodsDetailsDto>();
		}

		Float taxRate = 0f;
		if (null != goodsDetailsDto && null != goodsDetailsDto.getGddGoodsPriceTaxRate()) {
			taxRate = goodsDetailsDto.getGddGoodsPriceTaxRate().floatValue();
		} else {
			Float ctrRate = consumptionTaxRateDao.selectCtrRate(getHansokuUserDto().getCompanyCd());
			if (null != ctrRate) {
				taxRate = ctrRate;
			}
		}
		Integer ticketsTotal = 0;

		// 消費税の扱いが税抜のばあい、商品金額に消費税を加算する
		if (HmConst.TAX_KBN_ZEINUKI
				.equals(goodsLogic.getTaxKbn(getHansokuUserDto().getCompanyCd(), ticketGoodsId, officeCd))) {
			// 月会費商品
			BigDecimal totalPrice = new BigDecimal(monthlyGoods.getTotalAvailablePrice());
			BigDecimal tax = new BigDecimal(100 + taxRate);
			tax = tax.divide(new BigDecimal(100));
			totalPrice = totalPrice.multiply(tax);
			totalPrice.setScale(0, BigDecimal.ROUND_DOWN);
			monthlyGoods.setTotalAvailablePrice(totalPrice.intValue());
			for (MonthlyMembershipFeeGoodsDetailsDto mmfgd : monthlyTicketsDetailsDtoList) {
				// 月会費商品明細
				BigDecimal availablePrice = new BigDecimal(mmfgd.getAvalablePrice());
				availablePrice = availablePrice.multiply(tax);
				availablePrice.setScale(0, BigDecimal.ROUND_DOWN);
				mmfgd.setAvalablePrice(availablePrice.intValue());

				ticketsTotal = ticketsTotal + mmfgd.getAvalablePrice();
			}

			Integer diff = monthlyGoods.getTotalAvailablePrice() - ticketsTotal;

			int pos = 0;
			int plus = 1;
			while (0 != diff) {
				if (diff < 0)
					plus = -1;
				monthlyTicketsDetailsDtoList.get(pos)
						.setAvalablePrice(monthlyTicketsDetailsDtoList.get(pos).getAvalablePrice() + plus);

				diff -= plus;
				pos++;
				if (pos >= monthlyTicketsDetailsDtoList.size())
					pos = 0;
			}
		}

		this.salesMonthlyMembershipFeeGoodsDetailsDtoItems.clear();
		for (MonthlyMembershipFeeGoodsDetailsDto monthlyTicketsDetailsDto : monthlyTicketsDetailsDtoList) {
			SalesMonthlyMembershipFeeGoodsDetailsDto smmfgdDto = new SalesMonthlyMembershipFeeGoodsDetailsDto();
			smmfgdDto.setCompanyCd(monthlyTicketsDetailsDto.getCompanyCd());
			smmfgdDto.setRoundNo(monthlyTicketsDetailsDto.getRoundNo());
			smmfgdDto.setSmmfgName(monthlyTicketsDetailsDto.getSmmfgName());
			smmfgdDto.setAbbreviateSmmfgName(monthlyTicketsDetailsDto.getAbbreviateSmmfgName());
			smmfgdDto.setWorkingMins(monthlyTicketsDetailsDto.getWorkingMins());
			smmfgdDto.setSaleProceeds(monthlyTicketsDetailsDto.getAvalablePrice());
			smmfgdDto.setMedicalIntervalDays(monthlyTicketsDetailsDto.getMedicalIntervalDays());
			this.salesMonthlyMembershipFeeGoodsDetailsDtoItems.add(smmfgdDto);
		}

		return null;
	}

	/**
	 * 売上店舗選択
	 * @return Class
	 */
	public Class<?> doSelectOffice() {
		return null;
	}

	/**
	 * ストアードバリューの削除
	 */
	public void removeStoredValues() {
		this.kyaName = null;
		this.publicKaiinNo = null;
		this.registDate = null;
		this.registeredPerson = null;
		this.updateDate = null;
		this.lastUpdatedByUsers = null;
		this.contractDate = null;
		this.contracterName = null;
		this.methodOfPayment = null;
		this.usageStartDate = null;
		this.dateOfNextSalesRecord = null;
		this.dateOfExpire = null;
		this.status = null;
		this.dateOfResignation = null;
		this.gdsGoodsName = null;
		this.totalAvailablePrice = null;
		this.salesPostingDate = null;
		this.deadLine = null;
		this.usageFrequency = null;
		this.totalNoOfTickets = null;
		this.totalAmountSpents = null;
		this.ofName = null;
		this.salesMonthlyMembershipFeeGoodsDetailsDtoItems = null;
		this.totalTreatmentTimeMinutes = null;
		this.pausePeriod = null;
		this.kokyakuCd = null;
		this.ticketGoodsId = null;
		this.isEditEnabled=false;
		this.goodsName=null;
		this.officeCd=null;
		this.smmfgNo=null;

		this.targetSalesMonthlyMembershipFeeGoodsDto=null;
	}

	/**
	 * 顧客名の表示
	 *
	 * @return
	 */
	public String getkokyakuDspStyle() {

		if (isExistsKokyaku()) {
			return "display:block;";
		} else {
			return "display:none;";
		}
	}

	/**
	 * 更新履歴ボタンの表示
	 *
	 * @return
	 */
	public String getsmmfgDspStyle() {

		if (isExistsSmmfg()) {
			return "display:block;";
		} else {
			return "display:none;";
		}
	}

	/**
	 * 顧客が無い場合の表示
	 *
	 * @return
	 */
	public String getnoKokyakuDspStyle() {

		if (isExistsKokyaku()) {
			return "display:none;";
		} else {
			return "display:block;";
		}
	}

	/**
	 * 顧客の選択有無
	 *
	 * @return
	 */
	public boolean isExistsKokyaku() {

		if (GrStr.isBlank(kyaName) && GrStr.isBlank(publicKaiinNo)) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * 編集の選択有無
	 *
	 * @return
	 */
	public boolean isExistsSmmfg() {

		if (!isEditPage) {
			return false;
		} else {
			return true;
		}
	}
	/**
	 * チケットの選択有無
	 *
	 * @return
	 */
	public boolean isExistsGoodsId() {

		if (GrStr.isBlank(ticketGoodsId)) {
			return false;
		} else {
			return true;
		}
	}
	/**
	 *  売上店舗を編集できません。
	 * @return
	 */
	public boolean isDisableOfficeList() {
		if(isEditPage) {
			return true;
		}
		return false;
	}

	/**
	 *  売上店舗を編集できます。
	 * @return
	 */
	public boolean isEnableOfficeList() {
		if(isEditPage) {
			return false;
		}
		return true;
	}

}
