/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * 予約サービス選択画面
 */
package jp.co.groony.hm.web.hmml.hmml010;

import java.io.IOException;
import java.sql.Timestamp;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.KokyakuLoginDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.dto.RsvGoodsDto;
import jp.co.groony.hm.dto.RsvGoodsGroupDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDto;
import jp.co.groony.hm.logic.GoodsLogic;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.hm.web.hmml.hmml000.Hmml00000Page;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * PC用会員ページ － OMG用 予約希望条件選択
 *
 * @author nishiki
 *
 */
public class Hmml01006Page extends Hmml010Page {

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
	@NumberConverter(pattern="#,##0")
	public int goodsPriceDisp;	// Teedaが設定
	@PageScope
	public String goodsId;	// Teedaが設定


	/**
	 * サービス(通常商品グループ) Index
	 */
	@PageScope
	public Integer rsvGoodsGroupDtoIndex;		// Teedaが使用する変数

	/**
	 * サービス(オプション商品グループ) Index
	 */
	@PageScope
	public Integer regGoodsGroupDtoIndex;		// Teedaが使用する変数

	/**
	 * サービス(オプション商品グループ) Index
	 */
	@PageScope
	public Integer optGoodsGroupDtoIndex;		// Teedaが使用する変数

	/**
	 * サービス(コースチケットグループ) Index
	 */
	@PageScope
	public Integer rsvCourseTicketIndex;		// Teedaが使用する変数

	/**
	 * 商品グループ
	 */
	@PageScope
	public String rsvGoodsGroup;			// Teedaが使用する変数

	/**
	 * サービス(通常商品) Index
	 */
	@PageScope
	public Integer rsvGoodsDtoIndex;		// Teedaが使用する変数

	/**
	 * サービス(オプション商品) Index
	 */
	@PageScope
	public Integer optGoodsDtoIndex;		// Teedaが使用する変数



	/**
	 * 商品チェック
	 */
	@PageScope
	public Boolean goodsCheck;		// Teedaが使用する変数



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

//	/**
//	 * 担当者選択ボックス
//	 */
//	@PageScope
//	public List<FormListDto> tantouStaffItems;

	/**
	 * サービス
	 */
	@PageScope
	public List<ReservationDetailsDto> serviceItems;


	@PageScope
	public boolean checked; //Teedaが設定
	@PageScope
	public String name;     //Teedaが設定


	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	// PC LiveMembers画面デザインを変更する会社対応
	@PageScope
	public boolean customizeCompany;
	/**
	 * ホットヨガカスタマイズフラグ
	 */
	@PageScope
	public boolean hycFlg;

	@PageScope
	public boolean omgFlg;

	@PageScope
	public int scrollval;
	//public String scrollval;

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
	public transient Hmml01006Logic hmml01006Logic;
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
	 * オプション商品表示フラグ
	 */
	public transient Boolean optionGoodsSpace;

	/**
	 * 商品管理共通ロジック
	 */
	public transient GoodsLogic goodsLogic;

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
	public Class<? extends HmmlPage> initialize() {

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

		// 予約機能使用可能判定
		this.availableReservation = this.hmml01006Logic.isAvailableReservation(this.sCompanyCd, this.sOfficeCd);
		if(true != this.availableReservation) {
			return Hmml00000Page.class;		// エラー画面へ
		}

        //会員ランク
        if (this.isCustomizeMemberRank()) {

        	//未ログインならログイン画面へ遷移
        	if((this.logoutStatus != null && this.logoutStatus) || (this.kokyakuLoginDto == null || this.kokyakuLoginDto.getKokyakuCd() == null)) {

				//HMML共通データ設定
				this.initHmmlDataDto();

        		return Hmml01090Page.class;
        	}
        }

		//施術目安時間、料金の表示設定
		ReservationTextManagementDto reservationTextManagementDto = this.hmml01006Logic.getReservationTextManagementDto(this.sCompanyCd, this.sOfficeCd);
		if (reservationTextManagementDto != null) {
			this.displayServiceTimeFlg = reservationTextManagementDto.isDisplayServiceTimeFlg();
			this.displayServicePriceFlg = reservationTextManagementDto.isDisplayServicePriceFlg();
		} else {
			this.displayServiceTimeFlg = false;
			this.displayServicePriceFlg = false;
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
		this.hycFlg = this.isCustomizeHotyoga();

		// OMGカスタマイズ適用判定
		this.omgFlg = this.isCustomizeOMG();

		// メンテナンスメッセージ取得
		String mntMsgDispFlg = this.hmCommonLogic.getStrParam(null, null, HmConst.HMMAINTENANCEMESSAGE_DISP_FLG);
		if (HmConst.PARAM_ON.equals(mntMsgDispFlg)) {
			this.maintenanceMsg = this.hmCommonLogic.getStrParam(null, null, HmConst.HMML01006_MAINTENANCEMESSAGE);
		}

		return null;
	}

	/**
	 * 描画前メソッド
	 * @return Class
	 */
	public Class<? extends HmmlPage> prerender() throws IOException {
		Boolean logoutStatus = (Boolean) this.session.getAttribute( HmConst.LOGOUT_STATUS );
		if( null == logoutStatus ) {
			// セッションタイムアウト

			// 予約機能使用可能判定
			if(null != this.sCompanyCd && true != this.availableReservation) {
				this.availableReservation = this.hmml01006Logic.isAvailableReservation(this.sCompanyCd, this.sOfficeCd);
				if(true != this.availableReservation) {
					return Hmml00000Page.class;		// エラー画面へ
				}
			}
			this.session.setAttribute( HmConst.LOGOUT_STATUS, true );
			this.logoutStatus = true;

		}

		if(null == this.sCompanyCd || null == this.sOfficeCd) {
			// URLが正しくありません。
			FacesMessageUtil.addErrorMessage("Eapp5001");
			return null;
		}

		if(true != this.sCompanyCd.equals(this.hmmlDataDto.getCompanyCd())) {
			// 会社コードが異なる場合
			this.regGoodsGroupDtoItems = null;
			this.optGoodsGroupDtoItems = null;
		}

		if(this.multipleTabWindowErrorFlag) {
			FacesMessageUtil.addWarnMessage("Wapp5020");
			this.multipleTabWindowErrorFlag = false;
		}

		//HMML共通データ設定
		this.initHmmlDataDto();


		// グループ絞り込み用チェックボックス要素作成
		if (null == this.checkGoodsGroupItems){
			this.checkGoodsGroupItems = this.hmml01006Logic.getGoodsGroupNameList(this.sCompanyCd, this.sOfficeCd);
		}

		// 希望日時入力フォーム設定
		if(this.revPreDate == null){
			this.revPreDate = this.getTimeNow();
		}else{
			;
		}


		if(!this.LMAppChangeFlag) {
			if(null != this.regGoodsGroupDtoItems
					&& null == this.regGoodsGroupDtoItems.get(0).getCompanyCd()
			)
			{
				return Hmml01000Page.class; // データエラー
			}
		}

		// 通常商品グループ単位の商品リストを取得
		if(null == this.regGoodsGroupDtoItems){
			this.regGoodsGroupDtoItems = this.hmml01006Logic.getOptionGoodsGroupIdList(this.sCompanyCd, this.sOfficeCd, null);
		}

		// オプション商品グループの取得
		if(null == this.optGoodsGroupDtoItems){
			// すべてのオプション商品を取得する
			List<String> goodsIdList = this.hmml01006Logic.getAllGoodsID(regGoodsGroupDtoItems);// 全ての通常商品IDを取得
			if(null!=goodsIdList && goodsIdList.size()!=0){
				this.optGoodsGroupDtoItems = this.hmml01006Logic.getOptionGoodsGroupIdList(this.sCompanyCd, this.sOfficeCd, goodsIdList);
			}
		}

		// 絞り込みによる通常商品の表示・非表示設定

		// グループチェックボックスでの絞り込み
		for(RsvGoodsGroupDto regGdsGrpDto : this.regGoodsGroupDtoItems){
			boolean dispFlag = false;

			for(SelectBoxDto sbDto: this.checkGoodsGroupItems){
				if(sbDto.getName().equals(regGdsGrpDto.getGoodsGroupName())){
					if(sbDto.isChecked()){
						dispFlag = true;
					}
					break;
				}
			}

			for(RsvGoodsDto regGdsDto: regGdsGrpDto.getRsvGoodsDtoItems()){
				regGdsDto.setGoodsDisplayFlag(dispFlag);
				// 非表示なら選択状態も解除
				if(!dispFlag){
					regGdsDto.setGoodsCheck(false);
				}
			}
		}


		// 担当者の対応不可商品による絞り込み
		List<GoodsDto> NotGoodsItems = new ArrayList<GoodsDto>();
		// 選択中の担当者の対応不可能商品取得用にIDを取得

		if(null == tantouStaffItems){
			tantouStaffItems = getTantouStaffItems();
			; // 初期表示
		}
		// 指名無しの場合
		else if((null == tantouStaffItems.get(0).getValue())
				&& null == tantouStaff	 // ※value=nullの時,label値が設定される
		){
			; // 処理なし
		}
		else{
			NotGoodsItems = this.hmml01006Logic.getHaNotGoodsList(this.sCompanyCd, this.tantouStaff);
		}

		if(null != NotGoodsItems){
			for(RsvGoodsGroupDto regGdsGrpDto : this.regGoodsGroupDtoItems){
				for(RsvGoodsDto regGdsDto: regGdsGrpDto.getRsvGoodsDtoItems()){
					for(GoodsDto gdsDto: NotGoodsItems){
						// 非表示
						if(gdsDto.getGdsGoodsId().equals(regGdsDto.getGoodsId())){
							regGdsDto.setGoodsDisplayFlag(false);
							regGdsDto.setGoodsCheck(false);
							break;
						}
					}
				}
			}
		}


		// オプション商品の表示設定

		// 選択中の通常商品IDから表示状態にするオプション商品IDを取得する。
		List<String> goodsIdList = this.hmml01006Logic.getSelectedGoodsID(regGoodsGroupDtoItems); // 選択商品ID取得
		List<RsvGoodsGroupDto> tmpItems = new ArrayList<RsvGoodsGroupDto>() ;

		if(0 == goodsIdList.size()){
			// オプション商品が存在しないのでオプション表示領域を消す
			this.optionGoodsSpace = false;
		}
		else {
			this.optionGoodsSpace = true;
			tmpItems = this.hmml01006Logic.getOptionGoodsGroupIdList(this.sCompanyCd, this.sOfficeCd, goodsIdList);
		}

		for(RsvGoodsGroupDto optGdsGrpDto : this.optGoodsGroupDtoItems){
			for(RsvGoodsDto optGdsDto : optGdsGrpDto.getRsvGoodsDtoItems()){
				Boolean dispFlg = false;
				for(RsvGoodsGroupDto tmpGdsGrpDto : tmpItems){
					for(RsvGoodsDto tmpGdsDto : tmpGdsGrpDto.getRsvGoodsDtoItems()){
						if(tmpGdsDto.getGoodsId().equals(optGdsDto.getGoodsId())){
							dispFlg = true;
							break;
						}
					}

				}
				optGdsDto.setGoodsDisplayFlag(dispFlg);
				// 非表示なら選択状態も解除
				if(!dispFlg.booleanValue()){
					optGdsDto.setGoodsCheck(false);
				}
			}
		}

		// オプション商品の対応不可商品チェック
		if(null != NotGoodsItems){
			for(RsvGoodsGroupDto optGdsGrpDto : this.optGoodsGroupDtoItems){
				for(RsvGoodsDto optGdsDto: optGdsGrpDto.getRsvGoodsDtoItems()){
					for(GoodsDto gdsDto: NotGoodsItems){
						// 非表示
						if(gdsDto.getGdsGoodsId().equals(optGdsDto.getGoodsId())){
							optGdsDto.setGoodsCheck(false);
							optGdsDto.setGoodsDisplayFlag(false);
							break;
						}
					}
				}
			}
		}

		// コースチケットの表示・非表示制御
		// ログインしていないとき、所有の未消化コースチケットがないときは表示しない
		this.courseTicketFlg = false;

		this.logoutStatus = (Boolean) this.session.getAttribute( HmConst.LOGOUT_STATUS );
		if( this.logoutStatus != null && this.logoutStatus == false) {
			// セッションから会員番号を取得
			if (this.kokyakuLoginDto == null) {
				this.kokyakuLoginDto = (KokyakuLoginDto)this.session.getAttribute(HmConst.HMML_LOGIN_USER_SESSION_KEY);
			}
			this.kaiinNo = this.kokyakuLoginDto.getKyaKaiinNo();
			if (this.kaiinNo != null) {
				// 未使用コースチケット件数取得
				boolean rc = this.hmml01006Logic.isDispCourseTickets(this.sCompanyCd, this.kaiinNo);
				if (rc) {
					// コースチケット情報の表示
					this.courseTicketFlg = true;

					if (this.rsvCourseTicketItems == null) {
						//顧客が所有するコースチケットの取得
						if (salesCourseTicketsDtoItems == null) {
							salesCourseTicketsDtoItems = hmml01006Logic.getSalesCourseTicketsDtoListByKaiinNo(this.sCompanyCd, this.kaiinNo);
						}
						//チケット詳細の取得
						if (salesCourseTicketsDetailsDtoItemsList == null &&
								salesCourseTicketsDtoItems != null && salesCourseTicketsDtoItems.size() > 0 ) {
							salesCourseTicketsDetailsDtoItemsList = new ArrayList<List<SalesCourseTicketsDetailsDto>>();

							if(LMAppChangeFlag){
								for(SalesCourseTicketsDto sctDto : salesCourseTicketsDtoItems) {
									salesCourseTicketsDetailsDtoItems = hmml01006Logic.getSalesCourseTicketsDetailsDtoListApp(
											sctDto.getCompanyCd(),sctDto.getOfficeCd(), sctDto.getTermId(), sctDto.getSalesCourseTicketsNo());

									salesCourseTicketsDetailsDtoItemsList.add(salesCourseTicketsDetailsDtoItems);
								}
							}else{
								for(SalesCourseTicketsDto sctDto : salesCourseTicketsDtoItems) {
									salesCourseTicketsDetailsDtoItems = hmml01006Logic.getSalesCourseTicketsDetailsDtoList(
											sctDto.getCompanyCd(),sctDto.getOfficeCd(), sctDto.getTermId(), sctDto.getSalesCourseTicketsNo());

									salesCourseTicketsDetailsDtoItemsList.add(salesCourseTicketsDetailsDtoItems);
								}
							}
						}

						// コースチケット単位の商品リストを取得
						this.rsvCourseTicketItems = this.hmml01006Logic.getCourseTicketList(this.sCompanyCd, this.sOfficeCd,
								salesCourseTicketsDtoItems, salesCourseTicketsDetailsDtoItemsList);
					}
				}
			}
		}



		this.hasMessages = FacesMessageUtil.hasMessages();

		// メッセージがある場合は自動スクロールしない
		if(this.hasMessages){
			this.scrollval = 0;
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
		this.hmmlDataDto.setLmGoodsDispTaxKbn(officeDto.getLmGoodsDispTaxKbn());	// LiveMembers商品価格表示区分
		String ofAddr = GrStr.nullChanged(this.hmCommonLogic.getItemName(HmConst.HCD_AREA_CD, officeDto.getOfAddCd()), "") +
					GrStr.nullChanged(officeDto.getOfAddress1(), "") +
					GrStr.nullChanged(officeDto.getOfAddress2(), "") +
					GrStr.nullChanged(officeDto.getOfAddress3(), "");
		this.hmmlDataDto.setOfAddressDisp(ofAddr);				// 住所
		this.hmmlDataDto.setOfficeUrl(officeDto.getOfSiteUrl());	// 店舗 URL
//		if(this.isCustomizeOMG()){
			// 店舗ロゴイメージ
			this.hmmlDataDto.setOfLogoImagePath(officeDto.getOfficeLogoImage());	// 店舗ロゴイメージ
//		}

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
	 * 商品グループ絞込み
	 * @return Class
	 */
	public Class<? extends HmmlPage> doMoveSelfPage() {
		Boolean logoutStatus = (Boolean) this.session.getAttribute( HmConst.LOGOUT_STATUS );
		if( null == logoutStatus ) {
			return Hmml01000Page.class;		// セッションタイムアウト
		}

		if(!this.isCheckCompanyCdOfficeCd()) {
			this.multipleTabWindowErrorFlag = true;
			return Hmml01000Page.class;
		}

		return null;
	}


	/**
	 * オプション商品領域の表示・非表示
	 * @return Class
	 */
	public Boolean isOptionDispFlg(){
		boolean ret = false;	// 非表示

		if(null == this.optGoodsGroupDtoItems){
			return ret;
		}

		// 一つでも表示するオプション商品が存在するなら表示
		for(RsvGoodsGroupDto optGdsDrpDto: this.optGoodsGroupDtoItems){
			for(RsvGoodsDto optGdsDto: optGdsDrpDto.getRsvGoodsDtoItems()){
				if(true == optGdsDto.getGoodsDisplayFlag()){
					ret = true; // 表示
					break;
				}
			}
		}
		return ret;
	}


	/**
	 * LiveMembers商品価格表示区分の税込・税抜
	 * @return true:税込、false:税抜
	 */
	public boolean isLmGoodsTaxInPrice(){
		return HmConst.LM_GOODS_DISP_TAX_KBN_ZEIKOMI.equals(this.hmmlDataDto.getLmGoodsDispTaxKbn());
	}


	/**
	 * 商品グループの表示・非表示
	 * @return style要素
	 */
	public String getRegGoodsGroupFieldStyle(){
		String retStr = "display:none";	// 非表示
		// グループ内に一つ以上表示状態のオプション商品がある場合
		for(RsvGoodsDto rsvGdsDto: this.regGoodsGroupDtoItems.get(this.regGoodsGroupDtoIndex).getRsvGoodsDtoItems()){
			if(rsvGdsDto.getGoodsDisplayFlag()){
				retStr = "";	// 表示
				break;
			}
		}

		return retStr;
	}
	/**
	 * 通常商品の表示・非表示
	 * @return Class
	 */
	public String getRegGoodsFieldStyle(){
		String retStr = "display:none";	// 非表示
		Boolean dispFlg;
		dispFlg = this.regGoodsGroupDtoItems.get(this.regGoodsGroupDtoIndex).getRsvGoodsDtoItems().get(this.rsvGoodsDtoIndex).getGoodsDisplayFlag();
		if(dispFlg){
			retStr = "";	//表示
		}
		else{ // 非表示時には商品選択状態を解除する
			//this.regGoodsGroupDtoItems.get(this.regGoodsGroupDtoIndex).getRsvGoodsDtoItems().get(this.rsvGoodsDtoIndex).setGoodsCheck(false);
		}

		return retStr;
	}

	/**
	 * オプション商品グループの表示・非表示
	 * @return Class
	 */
	public String getOptGoodsGroupFieldStyle(){
		String retStr = "display:none";	// 非表示
		// グループ内に一つ以上表示状態のオプション商品がある場合
		for(RsvGoodsDto rsvGdsDto: this.optGoodsGroupDtoItems.get(this.optGoodsGroupDtoIndex).getRsvGoodsDtoItems()){
			if(rsvGdsDto.getGoodsDisplayFlag().equals(Boolean.TRUE))
				retStr = "";	//表示
		}

		return retStr;
	}

	/**
	 * オプション商品の表示・非表示
	 * @return Class
	 */
	public String getOptGoodsFieldStyle(){
		String retStr = "display:none";	// 非表示
		Boolean dispFlg;
		dispFlg = this.optGoodsGroupDtoItems.get(this.optGoodsGroupDtoIndex).getRsvGoodsDtoItems().get(this.rsvGoodsDtoIndex).getGoodsDisplayFlag();
		if(dispFlg){
			retStr = "";	//表示
		}
		else{ // 非表示時には商品選択状態を解除する
			//this.optGoodsGroupDtoItems.get(this.optGoodsGroupDtoIndex).getRsvGoodsDtoItems().get(this.rsvGoodsDtoIndex).setGoodsCheck(false);
		}

		return retStr;
	}

	/**
	 * 通常商品選択時のリンク先
	 * @return linkSubmit
	 */
	public String getDoHmml01006LinkOnclick(){
		return "linkSubmit('includeChildBody:hmml01006Form:regGoodsGroupDtoItems:" + this.regGoodsGroupDtoIndex + ":rsvGoodsDtoItems:" + this.rsvGoodsDtoIndex + ":doHmml01006');";
	}

	/**
	 * オプション商品選択時のリンク先
	 * @return linkSubmit
	 */
	public String getDoHmml01006oLinkOnclick(){
		return "linkSubmit('includeChildBody:hmml01006Form:optGoodsGroupDtoItems:" + this.optGoodsGroupDtoIndex + ":rsvGoodsDtoItems-1:" + this.rsvGoodsDtoIndex+ ":doHmml01006o');";
	}

	/**
	 * コースチケット明細選択時のリンク先
	 * @return linkSubmit
	 */
	public String getDoHmml01006DetailLinkOnclick(){
		return "linkSubmit('includeChildBody:hmml01006Form:rsvCourseTicketItems:" + this.rsvCourseTicketIndex + ":rsvGoodsDtoItems:" + this.rsvGoodsDtoIndex+ ":doHmml01006Detail');";
	}

	/**
	 * 予約タイムテーブル07の予約ボタンクリック時のJavScript取得（コースチケット）
	 * @return JavaScript文字列
	 */
	public String getAnchorIdCourseTicketsName(){
		return "svc" + "t" + String.format("%1$03d", this.rsvCourseTicketIndex) + String.format("%1$06d", 999999);
	}

//	/**
//	 * コースチケット選択時のリンク先
//	 * @return linkSubmit
//	 */
//	public String getDoHmml01006TicketsLinkOnclick(){
//		return "svc" + "t" + String.format("%1$03d", this.rsvCourseTicketIndex) + String.format("%1$06d", 999999);
//	}

	/**
	 * 通常商品選択時の処理
	 * @return Class
	 */
	public Class<? extends HmmlPage> doHmml01006() {
		Boolean logoutStatus = (Boolean) this.session.getAttribute( HmConst.LOGOUT_STATUS );
		if( null == logoutStatus ) {
			return Hmml01000Page.class;		// セッションタイムアウト
		}
		if(!this.LMAppChangeFlag) {
			if( null == this.regGoodsGroupDtoItems
					|| null == this.regGoodsGroupDtoItems.get(0).getCompanyCd()
			)
			{
				return Hmml01000Page.class; // データエラー
			}
		}

		if(!this.isCheckCompanyCdOfficeCd()) {
			this.multipleTabWindowErrorFlag = true;
			return Hmml01000Page.class;
		}

		int ggIndex = this.regGoodsGroupDtoIndex;
		int gIndex = this.rsvGoodsDtoIndex;

		// 選択状態の変更
		// ・選択状態の切り替え

		RsvGoodsDto selectedGoods = this.regGoodsGroupDtoItems.get(ggIndex).getRsvGoodsDtoItems().get(gIndex);
		boolean getb = selectedGoods.getGoodsCheck();
		selectedGoods.setGoodsCheck(!getb);

		// 通常商品をオプション商品を統合
		List<RsvGoodsGroupDto> rsvGoodsGroupDtoItems = new ArrayList<RsvGoodsGroupDto>();
		rsvGoodsGroupDtoItems.addAll(this.hmml01006Logic.getRsvGoodsGroupDtoCopy(this.regGoodsGroupDtoItems));
		rsvGoodsGroupDtoItems.addAll(this.hmml01006Logic.getRsvGoodsGroupDtoCopy(this.optGoodsGroupDtoItems));

		// サービス選択情報設定 /////////////////////////////////////////////
		// 選択されたサービス(商品)
		// 選択されたサービスに要する時間
		if (this.rsvCourseTicketItems == null || this.rsvMonthlyMembershipFeePaymentItems == null) {
			this.serviceTotalTime = hmml01001Logic.getServiceTotalTime(null, null, rsvGoodsGroupDtoItems);
		} else {
			this.serviceTotalTime = hmml01001Logic.getServiceTotalTimeIncludeCourseTickets(rsvGoodsGroupDtoItems, this.rsvCourseTicketItems);
		}

		return null;

	}

	/**
	 * オプション商品選択時の処理
	 * @return Class
	 */
	public Class<? extends HmmlPage> doHmml01006o() {
		Boolean logoutStatus = (Boolean) this.session.getAttribute( HmConst.LOGOUT_STATUS );
		if( null == logoutStatus ) {
			return Hmml01000Page.class;		// セッションタイムアウト
		}

		if(!this.isCheckCompanyCdOfficeCd()) {
			this.multipleTabWindowErrorFlag = true;
			return Hmml01000Page.class;
		}

		int ggIndex = this.optGoodsGroupDtoIndex;
		int gIndex = this.rsvGoodsDtoIndex;

		// 選択状態の変更
		// ・選択状態の切り替え

		RsvGoodsDto selectedGoods = this.optGoodsGroupDtoItems.get(ggIndex).getRsvGoodsDtoItems().get(gIndex);
		boolean getb = selectedGoods.getGoodsCheck();
		selectedGoods.setGoodsCheck((!getb));

		// 通常商品をオプション商品を統合
		List<RsvGoodsGroupDto> rsvGoodsGroupDtoItems = new ArrayList<RsvGoodsGroupDto>();
		rsvGoodsGroupDtoItems.addAll(this.hmml01006Logic.getRsvGoodsGroupDtoCopy(this.regGoodsGroupDtoItems));
		rsvGoodsGroupDtoItems.addAll(this.hmml01006Logic.getRsvGoodsGroupDtoCopy(this.optGoodsGroupDtoItems));

		// サービス選択情報設定 /////////////////////////////////////////////
		// 選択されたサービス(商品)
		// 選択されたサービスに要する時間
		if (this.rsvCourseTicketItems == null || this.rsvMonthlyMembershipFeePaymentItems == null) {
			this.serviceTotalTime = hmml01001Logic.getServiceTotalTime(null, null, rsvGoodsGroupDtoItems);
		} else {
			this.serviceTotalTime = hmml01001Logic.getServiceTotalTimeIncludeCourseTickets(rsvGoodsGroupDtoItems, this.rsvCourseTicketItems);
		}

		return null;

	}

	/**
	 * コースチケット明細選択時の処理
	 * @return Class
	 */
	public Class<? extends HmmlPage> doHmml01006Detail() {
		Boolean logoutStatus = (Boolean) this.session.getAttribute( HmConst.LOGOUT_STATUS );
		if( null == logoutStatus ) {
			return Hmml01000Page.class;		// セッションタイムアウト
		}

		if(!this.isCheckCompanyCdOfficeCd()) {
			this.multipleTabWindowErrorFlag = true;
			return Hmml01000Page.class;
		}

		int ggIndex = this.rsvCourseTicketIndex;
		int gIndex = this.rsvGoodsDtoIndex;

		// 選択状態の変更
		// ・選択状態の切り替え

		RsvGoodsDto selectedGoods = this.rsvCourseTicketItems.get(ggIndex).getRsvGoodsDtoItems().get(gIndex);
		boolean getb = selectedGoods.getGoodsCheck();
		selectedGoods.setGoodsCheck((!getb));

		// 通常商品をオプション商品を統合
		List<RsvGoodsGroupDto> rsvGoodsGroupDtoItems = new ArrayList<RsvGoodsGroupDto>();
		rsvGoodsGroupDtoItems.addAll(this.hmml01006Logic.getRsvGoodsGroupDtoCopy(this.regGoodsGroupDtoItems));
		rsvGoodsGroupDtoItems.addAll(this.hmml01006Logic.getRsvGoodsGroupDtoCopy(this.optGoodsGroupDtoItems));

		// サービス選択情報設定 /////////////////////////////////////////////
		// 選択されたサービス(商品)
		// 選択されたサービスに要する時間
		if (this.rsvCourseTicketItems == null || this.rsvMonthlyMembershipFeePaymentItems == null) {
			this.serviceTotalTime = hmml01001Logic.getServiceTotalTime(null, null, rsvGoodsGroupDtoItems);
		} else {
			this.serviceTotalTime = hmml01001Logic.getServiceTotalTimeIncludeCourseTickets(rsvGoodsGroupDtoItems, this.rsvCourseTicketItems);
		}

		return null;
	}

	/**
	 * 日時選択画面遷移
	 * @return Class
	 */
	public Class<? extends HmmlPage> doHmml01001() {

		Boolean logoutStatus = (Boolean) this.session.getAttribute( HmConst.LOGOUT_STATUS );
		if( null == logoutStatus ) {
			return Hmml01000Page.class;		// セッションタイムアウト
		}
		if(!this.LMAppChangeFlag) {
			if( null == this.regGoodsGroupDtoItems
					|| null == this.regGoodsGroupDtoItems.get(0).getCompanyCd()
				){
					return Hmml01000Page.class; // データエラー
				}
		}

		// 希望日時の値を格納する
		if(null != this.revPreDate){
			String tmpDate;
			tmpDate = this.revPreDate + " " + revPreDatehour + ":" + revPreDatemin;
			// 日付が不正ならエラー表示
			if(!GrDate.isParseDate(tmpDate, HmConst.FORMAT_YYYYMMDD)){
				String[] args = {tmpDate};
				FacesMessageUtil.addWarnMessage("Eapp5028", args);
				return null;
			}
			else
			{
				try{
					// 希望日時格納
					this.preferredDate = this.hmml01006Logic.setPreferredDate(tmpDate);
				} catch(Exception e) {
					String[] args = {tmpDate};
					FacesMessageUtil.addWarnMessage("Eapp5028", args);
					return null;
				}
					// 現在時刻が希望日時を過ぎていたらエラー
					if(this.preferredDate.before(GrDate.getSysTimestamp())){
						FacesMessageUtil.addWarnMessage("Eapp5030");
						return null;
					}

			}
		}


		boolean selectUndecided = true;	// 未選択フラグ
		for(RsvGoodsGroupDto rsvGdsGrp : this.regGoodsGroupDtoItems){
			for(RsvGoodsDto rsvGds : rsvGdsGrp.getRsvGoodsDtoItems()){
				if(rsvGds.getGoodsCheck().booleanValue()){
					selectUndecided = false;
					break;
				}
			}
		}
//// オプション商品だけ選択はできないのでoptGoodsGroupDtoItemsはチェックしない
//		for(RsvGoodsGroupDto rsvGdsGrp : this.optGoodsGroupDtoItems){
//			for(RsvGoodsDto optGds : optGdsGrp.getRsvGoodsDtoItems()){
//				if(rsvGds.getGoodsCheck().booleanValue()){
//					selectUndecided = true;
//				}
//			}
//		}

		// 選択されたコースチケットをセッションに格納
		this.ticketsSelectedFlg = false;
		if (this.rsvCourseTicketItems != null) {
			this.selectedSalesCourseTicketsDetailsDtoItems =
				hmml01001Logic.getSalesCourseTicketsDetailsDtoList(
						this.rsvCourseTicketItems, this.salesCourseTicketsDtoItems, this.salesCourseTicketsDetailsDtoItemsList);

			if (this.selectedSalesCourseTicketsDetailsDtoItems != null) {
				this.ticketsSelectedFlg = true;
			}
		}

		if(!this.ticketsSelectedFlg && selectUndecided) {
			// 未選択エラー
			FacesMessageUtil.addWarnMessage("Wapp5002");
			return null;
		}

		// 通常商品をオプション商品を統合
		this.rsvGoodsGroupDtoItems = new ArrayList<RsvGoodsGroupDto>();
		this.rsvGoodsGroupDtoItems.addAll(this.hmml01006Logic.getRsvGoodsGroupDtoCopy(this.regGoodsGroupDtoItems));
		this.rsvGoodsGroupDtoItems.addAll(this.hmml01006Logic.getRsvGoodsGroupDtoCopy(this.optGoodsGroupDtoItems));


		// 担当者の対応不可商品選択エラー
		{
			List<GoodsDto> NotGoodsItems = new ArrayList<GoodsDto>();
			// 選択中の担当者の対応不可能商品取得用にIDを取得
			if(null == tantouStaffItems){
				tantouStaffItems = getTantouStaffItems();
				; // 初期表示
			}
			// 指名無しの場合
			else if((null == tantouStaffItems.get(0).getValue())
					&& null == tantouStaff	 // ※value=nullの時,label値が設定される
			){
				; // 処理なし
			}
			else{
				NotGoodsItems = this.hmml01006Logic.getHaNotGoodsList(this.sCompanyCd, this.tantouStaff);
			}

			// 不具合修正：担当者変更後に「絞り込む」ボタンが押されなかった場合はエラー表示
			if(null != NotGoodsItems){
				for(RsvGoodsGroupDto rsvGdsGrpDto : this.rsvGoodsGroupDtoItems){
					for(GoodsDto gdsDto: NotGoodsItems){
						for(RsvGoodsDto rsvGdsDto: rsvGdsGrpDto.getRsvGoodsDtoItems()){
							if(gdsDto.getGdsGoodsId().equals(rsvGdsDto.getGoodsId())){
								// 担当者選択不可商品選択エラー
								if(rsvGdsDto.getGoodsCheck()){
									rsvGdsDto.setGoodsDisplayFlag(false);
									rsvGdsDto.setGoodsCheck(false);
									String[] args = {rsvGdsDto.getGoodsName()};
									FacesMessageUtil.addWarnMessage("Eapp5029", args);
									return null;
								}
							}
						}
					}
				}
			}
		}


		// サービス選択情報設定 /////////////////////////////////////////////
		// 選択されたサービス(商品)
		// 選択されたサービスに要する時間
		if (this.rsvCourseTicketItems == null || this.rsvMonthlyMembershipFeePaymentItems == null) {
			this.serviceItems = hmml01001Logic.getServiceItemList(this.rsvGoodsGroupDtoItems);
			this.serviceTotalTime = hmml01001Logic.getServiceTotalTime(null, null, this.rsvGoodsGroupDtoItems);
		} else {
			this.serviceItems = hmml01001Logic.getServiceItemListIncludeCourseTickets(this.rsvGoodsGroupDtoItems, this.rsvCourseTicketItems);
			this.serviceTotalTime = hmml01001Logic.getServiceTotalTimeIncludeCourseTickets(this.rsvGoodsGroupDtoItems, this.rsvCourseTicketItems);
		}


		// 選択されたサービスの合計料金
		this.serviceTotalPrice = hmml01001Logic.getServiceTotalPrice(this.sCompanyCd, this.sOfficeCd, this.rsvGoodsGroupDtoItems);


		// 担当者選択情報設定 /////////////////////////////////////////////

		// 担当者ID設定
		// 指名無しの場合
		if(tantouStaff.equals(tantouStaffItems.get(0).getLabel())
				&& null == tantouStaffItems.get(0).getValue() // ※value=nullの時,label値が設定される
		){
			this.tantouId = null;
		}
		else{
			this.tantouId = this.tantouStaff;
		}

		List<HansokuUserDto> HnskUsrDtoItems = this.hmml01006Logic.getStaffInfo(this.sCompanyCd, this.sOfficeCd, this.tantouId);

		this.tantouName = HnskUsrDtoItems.get(0).getHaUserName();
		this.tantouImagePath =HnskUsrDtoItems.get(0).getHaUserImage();
		this.tantouDataDir = HnskUsrDtoItems.get(0).getHaUserDataDir();

		if (this.tantouId != null) {
			this.serviceTotalTime.add(Calendar.MINUTE, this.hmml01001Logic.getAdjustmentTimeTotal(this.sCompanyCd, this.tantouId, this.serviceItems));
			// 予約 施術合計時間 設定
			this.hmmlDataDto.setRsvWorkTimeHour(GrDate.timestampToStr(GrDate.calendarToTimestamp(this.serviceTotalTime), "H"));
			this.hmmlDataDto.setRsvWorkTimeMinute(GrDate.timestampToStr(GrDate.calendarToTimestamp(this.serviceTotalTime), "m"));
		}

		this.hmmlDataDto.setDisplayReservation(true);	// レイアウト予約 表示
		List<String> goodsNameList = new ArrayList<String>();
		List<String> goodsIdList = new ArrayList<String>();
		for(ReservationDetailsDto detail : this.serviceItems) {
			goodsNameList.add(detail.getGoodsGroupName());
			goodsIdList.add(detail.getGoodsId());
		}
		this.hmmlDataDto.setGoodsGroupList(null);				// 商品グループリスト
		this.hmmlDataDto.setGoodsNameList(goodsNameList);		// 商品名リスト
		this.hmmlDataDto.setGoodsIdList(goodsIdList);			// 商品ID

		// 予約 施術合計時間 設定
		this.hmmlDataDto.setRsvWorkTimeHour(GrDate.timestampToStr(GrDate.calendarToTimestamp(this.serviceTotalTime), "H"));
		this.hmmlDataDto.setRsvWorkTimeMinute(GrDate.timestampToStr(GrDate.calendarToTimestamp(this.serviceTotalTime), "m"));

		// 予約 合計料金 設定
		this.hmmlDataDto.setServiceTotalPrice(this.serviceTotalPrice);

		return Hmml01005Page.class;
	}

	/**
	 * 希望日時 関連アイテム諸設定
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

		// 時間・日付の繰上げに対応する為、繰上げ分を加算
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
	 * 合計金額を取得する
	 * @return int
	 */
	public int getServiceTotalPrice(){
		int retPrice = 0;

		// LiveMembers商品価格表示区分 取得
		String lmGoodsDispTaxKbn = officeDao.selectById(this.sOfficeCd).getLmGoodsDispTaxKbn();

		// 選択中の通常商品の価格を加算
		if(this.regGoodsGroupDtoItems != null){
			for(RsvGoodsGroupDto rsvGdsGrpDto : this.regGoodsGroupDtoItems){
				for(RsvGoodsDto rsvGdsDto : rsvGdsGrpDto.getRsvGoodsDtoItems()){
					if(rsvGdsDto.getGoodsCheck().booleanValue()){
						if (HmConst.LM_GOODS_DISP_TAX_KBN_ZEIKOMI.equals(lmGoodsDispTaxKbn)) {
							// 税込価格を取得
							retPrice += goodsLogic.getTaxInPrice(this.sCompanyCd, rsvGdsDto.getGoodsId(), this.sOfficeCd);
						}
						// 店舗.LiveMembers商品価格表示区分が税抜のとき
						else if (HmConst.LM_GOODS_DISP_TAX_KBN_ZEINUKI.equals(lmGoodsDispTaxKbn)) {
							retPrice += goodsLogic.getTaxOutPrice(this.sCompanyCd, rsvGdsDto.getGoodsId(), this.sOfficeCd);
						}
					}
				}
			}
		}

		// 選択中のオプション商品の価格を加算
		if(this.optGoodsGroupDtoItems != null){
			for(RsvGoodsGroupDto optGdsGrpDto : this.optGoodsGroupDtoItems){
				for(RsvGoodsDto optGdsDto : optGdsGrpDto.getRsvGoodsDtoItems()){
					if(optGdsDto.getGoodsCheck().booleanValue()){
						if (HmConst.LM_GOODS_DISP_TAX_KBN_ZEIKOMI.equals(lmGoodsDispTaxKbn)) {
							// 税込価格を取得
							retPrice += goodsLogic.getTaxInPrice(this.sCompanyCd, optGdsDto.getGoodsId(), this.sOfficeCd);
						}
						// 店舗.LiveMembers商品価格表示区分が税抜のとき
						else if (HmConst.LM_GOODS_DISP_TAX_KBN_ZEINUKI.equals(lmGoodsDispTaxKbn)) {
							retPrice += goodsLogic.getTaxOutPrice(this.sCompanyCd, optGdsDto.getGoodsId(), this.sOfficeCd);
						}
					}
				}
			}
		}

		return retPrice;
	}

		// 選択リスト設定
	public List<FormListDto> getRevPreDatehourItems(){
		return this.hmml01006Logic.getHourFormList();
	}
	public List<FormListDto> getRevPreDateminItems(){
		return this.hmml01006Logic.getMinFormList();
	}
	public List<FormListDto> getTantouStaffItems(){
		return this.hmml01006Logic.getStaffList(this.sCompanyCd, this.sOfficeCd, this.LMAppChangeFlag);
	}

	/**
	 * 金額をコースチケット単位で取得
	 * @return 分
	 */
	public String getAvailablePrice() {
		RsvGoodsGroupDto rsvGdsGroupDto = this.rsvCourseTicketItems.get(this.rsvCourseTicketIndex);
		List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();

		Integer calcMoney = 0;
		for(RsvGoodsDto rsvGdsDto : rsvGdsDtoItems){
			calcMoney = calcMoney + rsvGdsDto.getGoodsPrice();

		}
		NumberFormat exObject1 = NumberFormat.getNumberInstance();
		return exObject1.format(calcMoney);
	}

	/**
	 * true 最終予約可能時間の設定無し
	 * 通常商品
	 *
	 * @return
	 */
	public boolean isNullRegGoodsGddLastReservationTime() {
		RsvGoodsGroupDto rsvGdsGroupDto = this.regGoodsGroupDtoItems.get(this.regGoodsGroupDtoIndex);
		List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
		RsvGoodsDto rsvGdsDto = rsvGdsDtoItems.get(this.rsvGoodsDtoIndex);

		if (rsvGdsDto.getGddLastReservationTime() == null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * true 最終予約可能時間の設定無し
	 * オプション商品
	 *
	 * @return
	 */
	public boolean isNullOptGoodsGddLastReservationTime() {
		RsvGoodsGroupDto rsvGdsGroupDto = this.optGoodsGroupDtoItems.get(this.optGoodsGroupDtoIndex);
		List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
		RsvGoodsDto rsvGdsDto = rsvGdsDtoItems.get(this.rsvGoodsDtoIndex);

		if (rsvGdsDto.getGddLastReservationTime() == null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * HMML用のレイアウトHTML指定
	 * @return String
	 */
	public String getLayout(){

		return HmConst.HMML_LAYOUT_HTML;
	}

	/**
	 * 作業時間を分単位で取得
	 * @return 分
	 */
	public String getRegWorkingMinutes() {
		RsvGoodsGroupDto rsvGdsGroupDto = this.regGoodsGroupDtoItems.get(this.regGoodsGroupDtoIndex);
		List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
		RsvGoodsDto rsvGdsDto = rsvGdsDtoItems.get(this.rsvGoodsDtoIndex);

		Integer hh = Integer.parseInt(GrDate.timestampToStr(rsvGdsDto.getWorkingHours(), "HH"));
		Integer mm = Integer.parseInt(GrDate.timestampToStr(rsvGdsDto.getWorkingHours(), "mm"));
		Integer minutes = (hh * 60) + mm;
		return minutes.toString();
	}

	/**
	 * 作業時間を分単位で取得(オプション商品)
	 * @return 分
	 */
	public String getOptWorkingMinutes() {
		RsvGoodsGroupDto rsvGdsGroupDto = this.optGoodsGroupDtoItems.get(this.optGoodsGroupDtoIndex);
		List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
		RsvGoodsDto rsvGdsDto = rsvGdsDtoItems.get(this.rsvGoodsDtoIndex);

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
	 * 施術時間合計(時)を取得
	 * @return 時
	 */
	public String getHh() {
		return GrDate.timestampToStr(GrDate.calendarToTimestamp(this.serviceTotalTime), "H");
	}

	/**
	 * 施術時間合計(分)を取得
	 * @return 分
	 */
	public String getMm() {
		return GrDate.timestampToStr(GrDate.calendarToTimestamp(this.serviceTotalTime), "m");
	}

	/**
	 * 商品画像有無
	 */
	public boolean isGdsImg() {
		RsvGoodsDto rsvGoodsDto = this.regGoodsGroupDtoItems.get(this.regGoodsGroupDtoIndex).getRsvGoodsDtoItems().get(this.rsvGoodsDtoIndex);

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
	 * 商品画像取得
	 * @throws IOException
	 */
	public String getRsvGdsImgSrc() throws IOException {
		RsvGoodsDto rsvGoodsDto = regGoodsGroupDtoItems.get(this.regGoodsGroupDtoIndex).getRsvGoodsDtoItems().get(this.rsvGoodsDtoIndex);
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

		RsvGoodsGroupDto rsvGoodsGroupDto = regGoodsGroupDtoItems.get(this.regGoodsGroupDtoIndex);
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

		RsvGoodsGroupDto rsvGoodsGroupDto = regGoodsGroupDtoItems.get(this.regGoodsGroupDtoIndex);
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
	public String getprice_title_tStyle() {
		return getgoodsGroupFontColor();
	}
	public String gettime_titleStyle() {
		return getgoodsGroupFontColor();
	}

	/**
	 * 商品画像有無（オプション）
	 */
	public boolean isOptGdsImg() {
		RsvGoodsDto rsvGoodsDto = this.optGoodsGroupDtoItems.get(this.optGoodsGroupDtoIndex).getRsvGoodsDtoItems().get(this.rsvGoodsDtoIndex);

		if( rsvGoodsDto.getGoodsImage() != null ) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 商品画像取得（オプション）
	 * @throws IOException
	 */
	public String getOptGdsImgSrc() throws IOException {
		RsvGoodsDto rsvGoodsDto = optGoodsGroupDtoItems.get(this.optGoodsGroupDtoIndex).getRsvGoodsDtoItems().get(this.rsvGoodsDtoIndex);
		String imageName = rsvGoodsDto.getGoodsImage();
		String imageUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +  "/" + HmConst.COMPANY_FOLDER_NAME + "/"+ this.sCompanyCd +"/" + HmConst.GOODS_FOLDER_NAME +"/"
				+ rsvGoodsDto.getGoodsId() + "/" + HmConst.GOODS_IMG_FOLDER_NAME + "/" + imageName;
		return imageUrl;
	}


	/**
	 * 商品グループ背景色（オプション）
	 * @return
	 */
	public String getoptGoodsGroupBackgroundColorStyle() {

		RsvGoodsGroupDto rsvGoodsGroupDto = optGoodsGroupDtoItems.get(this.optGoodsGroupDtoIndex);
		if (!GrStr.isBlank(rsvGoodsGroupDto.getLmBackgroundColor())) {
			return "background-color:" + rsvGoodsGroupDto.getLmBackgroundColor() + ";";
		} else {
			return "";
		}
	}

	/**
	 * 商品グループ文字色（オプション）
	 * @return
	 */
	private String getOptGoodsGroupFontColor() {

		RsvGoodsGroupDto rsvGoodsGroupDto = optGoodsGroupDtoItems.get(this.optGoodsGroupDtoIndex);
		if (!GrStr.isBlank(rsvGoodsGroupDto.getLmFontColor())) {
			return "color:" + rsvGoodsGroupDto.getLmFontColor() + ";";
		} else {
			return "";
		}
	}
	public String getOptGoodsGroupNameStyle() {
		return getOptGoodsGroupFontColor();
	}
	public String getOptPrice_titleStyle() {
		return getOptGoodsGroupFontColor();
	}
	public String getOptPrice_title_tStyle() {
		return getOptGoodsGroupFontColor();
	}
	public String getOptTime_titleStyle() {
		return getOptGoodsGroupFontColor();
	}

	/**
	 * 商品グループ名（オプション）
	 * @return
	 */
	public String getoptGoodsGroupName() {

		RsvGoodsGroupDto rsvGoodsGroupDto = optGoodsGroupDtoItems.get(this.optGoodsGroupDtoIndex);
		if (!GrStr.isBlank(rsvGoodsGroupDto.getGoodsGroupName())) {
			return rsvGoodsGroupDto.getGoodsGroupName();
		} else {
			return "";
		}
	}
}
