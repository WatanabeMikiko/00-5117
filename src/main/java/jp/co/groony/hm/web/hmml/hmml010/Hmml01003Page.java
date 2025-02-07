/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * 予約登録確認画面
 */
package jp.co.groony.hm.web.hmml.hmml010;

import java.io.File;
import java.io.IOException;
import java.sql.Time;
import java.sql.Timestamp;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import javax.annotation.Resource;
import javax.faces.internal.FacesMessageUtil;
import javax.transaction.UserTransaction;

import org.apache.log4j.Logger;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.RedirectScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmPreView;
import jp.co.groony.hm.dao.ChangeDateTimeDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.dto.RsvGoodsDto;
import jp.co.groony.hm.dto.RsvGoodsGroupDto;
import jp.co.groony.hm.dto.TemporaryReservationDetailsDto;
import jp.co.groony.hm.dto.TemporaryReservationDto;
import jp.co.groony.hm.web.hmml.HmmlDataDto;
import jp.co.groony.hm.web.hmml.HmmlLogic;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.hm.web.hmml.LoginKokyakuMemberRankDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * PC用会員ページ － 予約登録確認画面
 *
 * @author abe
 *
 */
public class Hmml01003Page extends Hmml010Page {

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/**
	 * 一時会員予約番号(新規会員登録から遷移した場合のみ設定される)
	 */
	@PageScope
	public Integer tempRegistNum;


	/**
	 * 予約内容確認画面テキスト
	 */
	@PageScope
	public String reservationConfirmationPageText;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 一時予約 Dto
	 */
	@PageScope
	public transient TemporaryReservationDto tempReservDto;

	/**
	 * 一時予約詳細 Dto リスト
	 */
	@PageScope
	public transient List<TemporaryReservationDetailsDto> tempReservDetailsList;

	/**
	 * 営業時間 Dao
	 */
	public transient ChangeDateTimeDao changeDateTimeDao;

	/**
	 * オフィスDao
	 */
	public transient OfficeDao officeDao;

	/**
	 * 画面ロジック
	 */
	public transient Hmml01003Logic hmml01003Logic;

	/**
	 * ユーザートランザクション
	 */
	@Resource
	public UserTransaction userTransaction;

	/**
	 * logger
	 */
	public static Logger clog = Logger.getLogger(Hmml01003Page.class);

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/**
	 * 社名
	 */
	@PageScope
	public String syaMei;

	/**
	 * 会社ロゴ画像のパス
	 */
	@PageScope
	public String syaLogoImagePath;

	/**
	 * 会社ロゴ画像 表示有無
	 */
	@PageScope
	public boolean displayLogoImage;

	/**
	 * 店舗ロゴ画像のパス
	 */
	@PageScope
	public String ofLogoImagePath;

	/**
	 * 店舗ロゴ画像 表示有無
	 */
	@PageScope
	public boolean displayOfLogoImage;

	/**
	 * 店舗数
	 */
	@PageScope
	public Integer officeCount;

	/**
	 * 店舗選択 表示有無
	 */
	@PageScope
	public boolean displayOfficeSelect;

	/**
	 * 店舗名
	 */
	@PageScope
	public String ofName;

	/**
	 * オフィス名カナ
	 */
	@PageScope
	public String ofKname;

	/**
	 * 住所（表示）
	 */
	@PageScope
	public String ofAddressDisp;

	/**
	 * 電話番号
	 */
	@PageScope
	public String ofTel1;

	/**
	 * 郵便番号
	 */
	@PageScope
	public String ofPosNo1;

	/**
	 * 郵便番号 表示有無
	 */
	@PageScope
	public boolean displayOfPosNo;

	/**
	 * 店舗 URL
	 */
	@PageScope
	private String officeUrl;

	/**
	 * 店舗 URL 表示有無
	 */
	@PageScope
	public boolean displayOfficeUrl;

	/**
	 * 顧客名称
	 */
	@PageScope
	public String kyaName;

	/**
	 * 会員番号
	 */
	@PageScope
	public String kyaKaiinNo;

	/**
	 * 会員番号
	 */
	@PageScope
	public String kyaPublicKaiinNo;

	/**
	 * 累計ポイント
	 */
	@PageScope
	public String kyaPoint;

	/**
	 * 備考
	 */
	@PageScope
	@Length(maximum=400, target="doHmml01004")
	public String rsvBikou;

	/**
	 * 金額会計時に入力商品有り
	 */
	@PageScope
	public boolean priceInputFlg;
	/*----------------------------------------------*/
	/* Layout 予約									*/
	/*----------------------------------------------*/
	/**
	 * 予約 月
	 */
	@PageScope
	public String rsvMm;
	/**
	 * 予約 日
	 */
	@PageScope
	public String rsvDd;
	/**
	 * 予約 曜日
	 */
	@PageScope
	public String rsvWeek;
	/**
	 * 予約 開始時刻
	 */
	@PageScope
	public String rsvStartTime;
	/**
	 * 予約 終了時刻
	 */
	@PageScope
	public String rsvEndTime;
	/**
	 * 予約 担当スタッフ名
	 */
	@PageScope
	public String rsvStaffName;
	/**
	 * 予約 担当スタッフ名 ふりがな
	 */
	@PageScope
	public String rsvStaffNameFurigana;
	/**
	 * 予約 選択サービス
	 */
	@PageScope
	public String rsvServiceList;

	/**
	 * 予約 担当スタッフ 未定
	 */
	@PageScope
	public boolean displayStaffPicNo;
	/**
	 * 予約 担当スタッフ 画像無し
	 */
	@PageScope
	public boolean displayStaffPicUnknown;
	/**
	 * 商品グループによる予約
	 */
	@PageScope
	public boolean groupReservation = false;

	/**
	 * 販促ユーザー Dao
	 */
	public transient HansokuUserDao hansokuUserDao;

	@SubapplicationScope
	public HmPreView preViewStatus;

	/**
	 * 登録した予約オフィスコード
	 */
	@SubapplicationScope
	public Integer registReservationOfficeCd;
	/**
	 * 登録した予約端末ID
	 */
	@SubapplicationScope
	public String registReservationTermId;
	/**
	 * 登録した予約予約コード
	 */
	@SubapplicationScope
	public Long registReservationReservationCd;

	/**
	 * 会員ランク機能フラグ
	 */
	@PageScope
	public boolean customizeMemberRankFlg;

	/**
	 * LiveMembersからの予約を許可（true:予約を許可）
	 */
	@PageScope
	public boolean memberRankReservationFlg;

	/**
	 * 予約登録後、メール送信中の例外発生通知フラグ
	 */
	@RedirectScope
	public boolean mailSendFailFlg;

	/**
	 * LiveMembers商品価格消費税区分
	 */
	@PageScope
	public String lmGoodsDispTaxKbn;
	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期化メソッド
	 * @return Class
	 */
	public Class<? extends HmmlPage> initialize() {

		if(HmPreView.CONFIRMATION == preViewStatus) {
			this.session.setAttribute( HmConst.LOGOUT_STATUS, false );
			this.rsvGoodsGroupDtoItems = new ArrayList<RsvGoodsGroupDto>();
		}

    	//OMG
    	this.customizeOMGFlg = this.isCustomizeOMG();
    	//ホットヨガ
    	this.customizeHotyogaFlg = this.isCustomizeHotyoga();

    	this.logoutStatus = (Boolean) this.session.getAttribute( HmConst.LOGOUT_STATUS );

        //会員ランク
        this.customizeMemberRankFlg = this.isCustomizeMemberRank();
        //会員ランク 予約登録の可否
        if (this.customizeMemberRankFlg) {

        	//ログイン済み
        	if((this.logoutStatus == null || false == this.logoutStatus) && this.kokyakuLoginDto != null) {

				LoginKokyakuMemberRankDto loginKokyakuMemberRankDto =
					this.hmml01003Logic.getLoginKokyakuMemberRankDto(this.sCompanyCd, this.kokyakuLoginDto.getKokyakuCd());
				if (loginKokyakuMemberRankDto != null) {

					this.memberRankReservationFlg = loginKokyakuMemberRankDto.isMemberRankReservationFlg();
				} else {
					//予約登録不可
					this.memberRankReservationFlg = false;
				}
        	} else {
				this.memberRankReservationFlg = false;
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

		//施術目安時間、料金の表示設定
		ReservationTextManagementDto reservationTextManagementDto = this.hmml01003Logic.getReservationTextManagementDto(this.sCompanyCd, this.sOfficeCd);
		if (reservationTextManagementDto != null) {
			this.displayServiceTimeFlg = reservationTextManagementDto.isDisplayServiceTimeFlg();
			this.displayServicePriceFlg = reservationTextManagementDto.isDisplayServicePriceFlg();

        	//予約内容確認画面テキスト
        	if (reservationTextManagementDto.getReservationConfirmationPageText() != null) {
        		this.reservationConfirmationPageText = reservationTextManagementDto.getReservationConfirmationPageText();
        	}

		} else {
			this.displayServiceTimeFlg = false;
			this.displayServicePriceFlg = false;
		}

		if(null != this.tempRegistNum) {
			// 新規会員登録からの遷移では予約関係のパラメータを作成し直す。

			// 一時会員予約が登録されているかチェック
			int cnt = this.hmml01003Logic.selectTempReservCount(this.tempRegistNum);
			if(0 == cnt){
				return null;
			}

			// 一時予約取得
			this.tempReservDto = hmml01003Logic.selectTempReserv(this.tempRegistNum);

			this.sCompanyCd = tempReservDto.getCompanyCd();
			this.sOfficeCd = tempReservDto.getOfficeCd();
			this.reservationDate = tempReservDto.getReservationDate();
			this.reservationStartTime = tempReservDto.getReservationStartTime();
			this.reservationEndTime = tempReservDto.getReservationEndTime();
			this.serviceTotalTime = GrDate.cnvTimestamp2Calendar(tempReservDto.getReservationWorkTime());
			this.tantouId = tempReservDto.getTantouId();
			this.tantouName = tempReservDto.getTantouName();
			if(null != tantouId) {
				HansokuUserDto hansokuUserDto = hansokuUserDao.selectById(this.sCompanyCd, this.tantouId);
				this.tantouImagePath = hansokuUserDto.getHaUserImage();
				this.tantouDataDir = hansokuUserDto.getHaUserDataDir();
			} else {
				this.tantouImagePath = null;
				this.tantouDataDir = null;
			}

			// 一時予約詳細取得
			this.tempReservDetailsList = hmml01003Logic.selectTempReservDetails(this.tempRegistNum);

	    	//OMG
	    	this.customizeOMGFlg = this.isCustomizeOMG();
	    	//ホットヨガ
	    	this.customizeHotyogaFlg = this.isCustomizeHotyoga();

			// 商品グループリスト設定
			this.groupReservation = false;
			List<String> goodsGroupList = null;
			List<String> goodsIdList = new ArrayList<String>();
			List<String> goodsNameList = new ArrayList<String>();
			if(this.customizeOMGFlg){
				// Option以外の商品グループ単位の商品リストを取得(毎回取得する)
				this.rsvGoodsGroupDtoItems = this.hmml01003Logic.getOptionGoodsGroupIdList(this.sCompanyCd, this.sOfficeCd, null);
			} else {
				this.rsvGoodsGroupDtoItems = this.hmml01003Logic.getGoodsGroupIdList(this.sCompanyCd, this.sOfficeCd);
			}

			for (RsvGoodsGroupDto rsvGdsGroupDto : this.rsvGoodsGroupDtoItems) {
				List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
				if(true == this.groupReservation)
					break;	// 商品グループ予約の場合

				for(RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
					if(true == this.groupReservation)
						break;	// 商品グループ予約の場合

					for(TemporaryReservationDetailsDto tmpDto : this.tempReservDetailsList) {
						if(true != GrStr.isBlank(tmpDto.getGoodsGroup())) {
							// 商品グループによる予約
							this.groupReservation = true;
							break;
						}
						//// 「未定」には商品IDが存在しないため 商品名 で比較
						//if(tmpDto.getGoodsName().equals(rsvGdsDto.getGoodsName())) {
						//	rsvGdsDto.setGoodsCheck(true);
						//	goodsIdList.add(rsvGdsDto.getGoodsId());
						//	goodsNameList.add(rsvGdsDto.getGoodsName());
						//}
						//「未定」が使用されなくなったため商品IDでの比較に戻す
						if(tmpDto.getGoodsId().equals(rsvGdsDto.getGoodsId())) {
							rsvGdsDto.setGoodsCheck(true);
							goodsIdList.add(rsvGdsDto.getGoodsId());
							goodsNameList.add(rsvGdsDto.getGoodsName());
						}
					}
				}
			}

			if(this.customizeOMGFlg){
				List<String> goodsIdList2 = this.hmml01003Logic.getSelectedGoodsID(rsvGoodsGroupDtoItems); // 選択商品ID取得
				this.optGoodsGroupDtoItems = this.hmml01003Logic.getOptionGoodsGroupIdList(this.sCompanyCd, this.sOfficeCd, goodsIdList2);	//選択商品に対応するオプション商品取得
				for (RsvGoodsGroupDto rsvGdsGroupDto : this.optGoodsGroupDtoItems) {
					List<RsvGoodsDto> rsvGdsDtoItems = rsvGdsGroupDto.getRsvGoodsDtoItems();
					if(true == this.groupReservation)
						break;	// 商品グループ予約の場合

					for(RsvGoodsDto rsvGdsDto : rsvGdsDtoItems) {
						if(true == this.groupReservation)
							break;	// 商品グループ予約の場合

						for(TemporaryReservationDetailsDto tmpDto : this.tempReservDetailsList) {
							if(true != GrStr.isBlank(tmpDto.getGoodsGroup())) {
								// 商品グループによる予約
								this.groupReservation = true;
								break;
							}
							//// 「未定」には商品IDが存在しないため 商品名 で比較
							//if(tmpDto.getGoodsName().equals(rsvGdsDto.getGoodsName())) {
							//	rsvGdsDto.setGoodsCheck(true);
							//	goodsIdList.add(rsvGdsDto.getGoodsId());
							//	goodsNameList.add(rsvGdsDto.getGoodsName());
							//}
							//「未定」が使用されなくなったため商品IDでの比較に戻す
							if(tmpDto.getGoodsId().equals(rsvGdsDto.getGoodsId())) {
								rsvGdsDto.setGoodsCheck(true);
								goodsIdList.add(rsvGdsDto.getGoodsId());
								goodsNameList.add(rsvGdsDto.getGoodsName());
							}
						}
					}
				}
				this.rsvGoodsGroupDtoItems.addAll(this.optGoodsGroupDtoItems);
			}

			if(true == this.groupReservation) {
				// 古いデータ（商品グループによる予約） 将来的には不要となる処理
				goodsIdList = null;
				goodsGroupList = new ArrayList<String>();

				for (RsvGoodsGroupDto rsvGdsGroupDto : this.rsvGoodsGroupDtoItems) {
					for(TemporaryReservationDetailsDto tmpDto : this.tempReservDetailsList) {
						// 「未定」には商品IDが存在しないため 商品名 で比較
						if(tmpDto.getGoodsName().equals(rsvGdsGroupDto.getGoodsGroupName())) {
							goodsGroupList.add(rsvGdsGroupDto.getGoodsGroup());
							goodsNameList.add(rsvGdsGroupDto.getGoodsGroupName());
						}
					}
				}
			}

			// 担当者未定モード [パラメータ] hmml01001.skip = "on" でスキップ
			if (GrStr.compareString(this.hmCommonLogic.getStrParam(this.sCompanyCd, null, "hmml01001.skip"), HmConst.PARAM_ON)) {
				this.hmml01001SkipFlg = true;
			} else {
				this.hmml01001SkipFlg = false;
			}

			// HMML共通データ設定
			if(null == this.hmmlDataDto)
				this.hmmlDataDto = new HmmlDataDto();

			// スタイル指定
			this.hmmlDataDto.setStyleColor("reserve");
			this.hmmlDataDto.setStyleName("white");

			this.hmmlDataDto.setDisplayReservation(true);	// レイアウト予約 表示

			this.hmmlDataDto.setGoodsNameList(goodsNameList);	// 商品グループ or 商品名称リスト
			this.hmmlDataDto.setGoodsGroupList(goodsGroupList);	// 商品グループリスト
			this.hmmlDataDto.setGoodsIdList(goodsIdList);		// 商品ID

			this.hmmlDataDto.setRsvTantouId(this.tantouId);	// 担当スタッフID
			this.hmmlDataDto.setRsvStaffName(this.tantouName);	// 担当スタッフ名
			this.hmmlDataDto.setRsvStaffImagePath(this.tantouImagePath);	// 担当スタッフ画像
			this.hmmlDataDto.setRsvStaffDataDir(this.tantouDataDir);	// 担当スタッフデータディレクトリ
			// 予約日付 時間設定
			this.hmmlDataDto.setRsvYy(GrDate.timestampToStr(this.reservationStartTime, "yyyy"));
			this.hmmlDataDto.setRsvMm(GrDate.timestampToStr(this.reservationStartTime, "MMM"));
			this.hmmlDataDto.setRsvDd(GrDate.timestampToStr(this.reservationStartTime, "d"));
			this.hmmlDataDto.setRsvWeekDay("(" + GrDate.getDayOfWeek(this.reservationStartTime) + ")");
			this.hmmlDataDto.setRsvStart(GrDate.timestampToStr(this.reservationStartTime, "HH:mm"));
			this.hmmlDataDto.setRsvEnd(GrDate.timestampToStr(this.reservationEndTime, "HH:mm"));
			// 予約 施術合計時間 設定
			this.hmmlDataDto.setRsvWorkTimeHour(GrDate.timestampToStr(GrDate.calendarToTimestamp(this.serviceTotalTime), "H"));
			this.hmmlDataDto.setRsvWorkTimeMinute(GrDate.timestampToStr(GrDate.calendarToTimestamp(this.serviceTotalTime), "m"));

			// 予約 合計料金
//			if(this.customizeOMGFlg){
//				// 選択されたサービスの合計料金
//				this.serviceTotalPrice = hmml01003Logic.getServiceTotalPrice(this.rsvGoodsGroupDtoItems);
//				this.hmmlDataDto.setServiceTotalPrice(this.serviceTotalPrice);

//			}
			this.serviceTotalPrice = hmml01003Logic.getServiceTotalPrice(this.sCompanyCd, this.sOfficeCd, this.rsvGoodsGroupDtoItems);
			this.hmmlDataDto.setServiceTotalPrice(this.serviceTotalPrice);

			// 一時会員予約と詳細データを削除する。
			this.hmml01003Logic.deleteTempReserv(this.tempReservDto);
			this.hmml01003Logic.deleteTempReservDetails(this.tempReservDto.getTemporaryNo());

			// 古いデータを削除(30日より前のデータ)
			Timestamp currentTs = GrDate.getSysTimestamp();
			Timestamp deleteTs = GrDate.addDate(currentTs, -30);
			this.hmml01003Logic.deleteOldTempReserv(deleteTs);
			this.hmml01003Logic.deleteOldTempReservDetails(deleteTs);

		}

    	//LiveMembers 予約確認画面 要望欄非表示
    	this.rsvBikouDisabledFlg = this.isRsvBikouDisabled();

		if(null == this.sCompanyCd || null == this.sOfficeCd || null == this.rsvGoodsGroupDtoItems) {
			// 不正アクセス
			return Hmml01000Page.class;
		}

		if(!this.isCheckCompanyCdOfficeCd()) {
			this.multipleTabWindowErrorFlag = true;
			return Hmml01000Page.class;
		}

		// 一番早い予約可能開始時刻と一番遅い予約可能終了時刻を取得
		this.fastOpenTime = this.changeDateTimeDao.selFastRsvTimeByCompanyCdOfficeCd(this.sCompanyCd, this.sOfficeCd);
		this.lateCloseTime = this.changeDateTimeDao.selEndRsvTimeByCompanyCdOfficeCd(this.sCompanyCd, this.sOfficeCd);

		// 予約可能終了時間が翌日となるデータを検索し、存在すれば一番遅い予約可能終了時間とする
		Time nextDayEdTime = this.changeDateTimeDao.selEndRsvTimeNextDayByCompanyCdOfficeCd(this.sCompanyCd, this.sOfficeCd);
		if(null != nextDayEdTime)
			this.lateCloseTime = nextDayEdTime;

		 // 一番早い営業開始時刻
		this.calFastOpenTime = GrDate.cnvTimestampTime2Calendar(this.reservationDate, this.fastOpenTime);
		 // 一番遅い営業終了時刻 (翌日を考慮)
		this.calLateCloseTime = GrDate.cnvTimestampTime2Calendar(this.reservationDate, this.lateCloseTime);
		if (this.calFastOpenTime != null && this.calLateCloseTime != null) {
    		// 終了時刻が開始時刻より前の場合は翌日にする
    		if (this.calFastOpenTime.after(this.calLateCloseTime))
    			this.calLateCloseTime.add(Calendar.DATE, 1);
		}

		this.kyaName = this.kokyakuLoginDto.getKyaName();
		this.kyaKaiinNo = this.kokyakuLoginDto.getKyaKaiinNo();
		this.kyaPublicKaiinNo = this.kokyakuLoginDto.getKyaPublicKaiinNo();

		Integer tmpVal = this.kokyakuLoginDto.getKyaPoint();
		if(null == tmpVal)
			this.kyaPoint = "0";
		else {
			NumberFormat format = NumberFormat.getNumberInstance();
			this.kyaPoint = format.format(this.kokyakuLoginDto.getKyaPoint());
		}

		// 会社 店舗 情報
		this.syaMei = this.hmmlDataDto.getSyaMei();
		this.ofName = this.hmmlDataDto.getOfName();
		this.ofKname = this.hmmlDataDto.getOfKname();
		this.ofAddressDisp = this.hmmlDataDto.getOfAddressDisp();
		this.ofPosNo1 = this.hmmlDataDto.getOfPosNo1();
		if(GrStr.isBlank(this.ofPosNo1))
			this.displayOfPosNo = false;		// 郵便番号 非表示
		else
			this.displayOfPosNo = true;		// 郵便番号 表示
		this.ofTel1 = this.hmmlDataDto.getOfTel1();
		this.officeUrl = this.hmmlDataDto.getOfficeUrl();
		if(GrStr.isBlank(this.officeUrl))
			this.officeUrl = this.hmmlDataDto.getCompanyUrl();	// 店舗 URL が存在しない場合は 会社 URL

		if(GrStr.isBlank(this.officeUrl))
			this.displayOfficeUrl = false;	// URL  非表示
		else
			this.displayOfficeUrl = true;

		this.syaLogoImagePath = this.hmmlDataDto.getSyaLogoImagePath();
		if(GrStr.isBlank(this.syaLogoImagePath))
			this.displayLogoImage = false;	// 会社ロゴ  非表示
		else
			this.displayLogoImage = true;


//		if(this.customizeOMGFlg){
			this.ofLogoImagePath =this.hmmlDataDto.getOfLogoImagePath();
			if(GrStr.isBlank(this.ofLogoImagePath)){
				this.displayOfLogoImage = false;	// 店舗ロゴ  非表示
			}else{
				this.displayLogoImage = true;
				this.displayOfLogoImage = true;
			}
//		}


		this.officeCount = this.hmmlDataDto.getOfficeCount();
		if(null != this.officeCount && 1 < this.officeCount)
			this.displayOfficeSelect = true;	// 店舗選択 表示
		else
			this.displayOfficeSelect = false;	// 店舗選択 非表示

		this.rsvMm = this.hmmlDataDto.getRsvMm();
		this.rsvDd = this.hmmlDataDto.getRsvDd();
		this.rsvWeek = this.hmmlDataDto.getRsvWeekDay();
		this.rsvStartTime = this.hmmlDataDto.getRsvStart();
		this.rsvEndTime = this.hmmlDataDto.getRsvEnd();

		this.rsvStaffName = this.hmmlDataDto.getRsvStaffName();
		this.rsvStaffNameFurigana = this.hmmlDataDto.getRsvStaffNameFurigana();

		if(null == this.hmmlDataDto.getRsvTantouId())
			this.displayStaffPicNo = true;			// 担当スタッフ 未定 のため画像無し
		else
			this.displayStaffPicNo = false;

		if(null == this.hmmlDataDto.getRsvStaffImagePath())
			this.displayStaffPicUnknown = true;		// 担当スタッフ画像未登録
		else
			this.displayStaffPicUnknown = false;

		// 選択した商品名
		List<String> goodsNameList = this.hmmlDataDto.getGoodsNameList();
		if(null != goodsNameList) {
			StringBuilder dspName = new StringBuilder();
			for(String goodsName : goodsNameList) {
				if(0 < dspName.length())
					dspName.append("　⁄　");

				//未定なら英訳追記
				if (HmmlLogic.UNDECIDED_NAME.equals(goodsName)) {
					dspName.append(goodsName + " [Pending]");
				} else {
					dspName.append(goodsName);
				}
			}
			this.rsvServiceList = new String(dspName);
		}

    	if (this.hmmlDataDto.getGoodsIdList() != null && this.hmmlDataDto.getGoodsIdList().size() > 0) {
    		this.priceInputFlg = this.hmml01003Logic.isCountPriceInputFlg(this.hmmlDataDto.getCompanyCd(), this.hmmlDataDto.getOfficeCd(), this.hmmlDataDto.getGoodsIdList());
    	} else {
    		this.priceInputFlg = false;
    	}

		//プレビュー用
		if(HmPreView.CONFIRMATION == preViewStatus) {

			this.kyaName = preViewStatus.kyaName;
			this.kyaKaiinNo = preViewStatus.kyaKaiinNo;
			this.kyaPublicKaiinNo = preViewStatus.kyaPublicKaiinNo;

			// 会社 店舗 情報
			this.syaMei = preViewStatus.syaMei;
			this.ofName = preViewStatus.ofName;

			// 住所
			this.ofAddressDisp = preViewStatus.ofAddressDisp;
			// 郵便番号
			this.displayOfPosNo = true;
			this.ofPosNo1 = preViewStatus.ofPosNo1;

			// 電話番号
			this.ofTel1 = preViewStatus.ofTel1;

			// 予約情報
			//this.displayReservation = true;
			this.rsvMm = preViewStatus.rsvMm;
			this.rsvDd = preViewStatus.rsvDd;
			this.rsvWeek = preViewStatus.rsvWeek;
			this.rsvStartTime = preViewStatus.rsvStartTime;
			this.rsvEndTime = preViewStatus.rsvEndTime;
			//this.displayReservationDate = true;
			this.rsvServiceList = preViewStatus.rsvServiceList;
			//this.rsvWorkTimeHour = preViewStatus.rsvWorkTimeHour;
			//this.rsvWorkTimeMinute = preViewStatus.rsvWorkTimeMinute;
			//this.displayWorkTime = true;
		}

		this.lmGoodsDispTaxKbn = hmml01003Logic.getLmGoodsPriceTaxKbn(this.sOfficeCd);
		// 選択されたサービスの合計料金（総額表示）
		this.serviceTotalPriceIncludeTax = hmml01003Logic.getServiceTotalPriceIncludeTax(this.sCompanyCd, this.sOfficeCd, this.rsvGoodsGroupDtoItems, this.lmGoodsDispTaxKbn);
		this.hmmlDataDto.setServiceTotalPriceIncludeTax(this.serviceTotalPriceIncludeTax);

		return null;
	}

	/**
	 * 描画前メソッド
	 * @return Class
	 */
	public Class<? extends HmmlPage> prerender() throws IOException {

		// 予約開始時間で過去となっていないかチェック
		Timestamp currentTime = GrDate.getSysTimestamp();
		if(this.reservationStartTime != null && this.reservationStartTime.before(currentTime)) {
			// 予約開始時間が過去
			FacesMessageUtil.addErrorMessage("Eapp5002");
		}

		//トラッキングタグ
		ReservationTextManagementDto reservationTextManagementDto = this.hmml01003Logic.getReservationTextManagementDto(this.sCompanyCd, this.sOfficeCd);
		if (reservationTextManagementDto != null) {
			this.truckingHeadTag = reservationTextManagementDto.getTruckingHeadTag();
		} else {
			this.truckingHeadTag = "";
		}

		this.hasMessages = FacesMessageUtil.hasMessages();

		return null;
	}

	/**
	 * 予約日時選択画面遷移
	 * @return Class
	 */
	public Class<? extends HmmlPage> doHmml01002() {

		if(HmPreView.CONFIRMATION == preViewStatus) return null;

		if( this.customizeHotyogaFlg || this.customizeOMGFlg) {
			return Hmml01005Page.class;
		}

		return Hmml01002Page.class;
	}

	/**
	 * 予約登録完了画面遷移
	 * @return Class
	 */
	public Class<? extends HmmlPage> doHmml01004() throws Exception {

		if(HmPreView.CONFIRMATION == preViewStatus) return null;

		if(!this.isCheckCompanyCdOfficeCd()) {
			this.multipleTabWindowErrorFlag = true;
			return Hmml01000Page.class;
		}

		// 選択されたサービス(商品)
		// 選択されたサービスに要する時間
		List<ReservationDetailsDto> serviceItems = null;
		List<ReservationDetailsDto> serviceMonthlyMembershipItems = null;
		if (this.ticketsSelectedFlg == false && this.monthlyMembershipFeePaymentSelectedFlg == false) {
			serviceItems = hmml01003Logic.getServiceItemListIncludeMitei(this.rsvMiteiItems, this.rsvGoodsGroupDtoItems);
		} else if(this.monthlyMembershipFeePaymentSelectedFlg == false) {
			serviceItems = hmml01003Logic.getServiceItemListIncludeCourseTickets(this.rsvGoodsGroupDtoItems, this.rsvCourseTicketItems);
		} else if(this.ticketsSelectedFlg == false) {
			serviceMonthlyMembershipItems = hmml01003Logic.getServiceItemListIncludeCourseTickets(this.rsvGoodsGroupDtoItems, this.rsvMonthlyMembershipFeePaymentItems);
		} else if(this.ticketsSelectedFlg == true && this.monthlyMembershipFeePaymentSelectedFlg == true) {
			serviceItems = hmml01003Logic.getServiceItemListIncludeCourseTickets(this.rsvGoodsGroupDtoItems, this.rsvCourseTicketItems);
			serviceMonthlyMembershipItems = hmml01003Logic.getServiceItemListIncludeCourseTickets(this.rsvGoodsGroupDtoItems, this.rsvMonthlyMembershipFeePaymentItems);
		}

		List<String> goodsIdList = new ArrayList<String>();
		if(serviceItems != null) {
			for (ReservationDetailsDto rdDto : serviceItems) {
				goodsIdList.add((String)rdDto.getGoodsId());
			}
		}

		if(serviceMonthlyMembershipItems != null) {
			for (ReservationDetailsDto rdDto : serviceMonthlyMembershipItems) {
				goodsIdList.add((String)rdDto.getGoodsId());
			}
		}

		serviceItems = null;
		serviceMonthlyMembershipItems = null;

		boolean nomination = !GrStr.isBlank(this.tantouId);//指名
		boolean autoStaffAssignFlg = false;//担当者自動振り分けフラグ
		ReservationTextManagementDto reservationTextManagementDto = this.hmml01003Logic.getReservationTextManagementDto(this.sCompanyCd, this.sOfficeCd);
		if(reservationTextManagementDto != null) {
			autoStaffAssignFlg = reservationTextManagementDto.isAutoStaffAssignFlg();
		}
		// 担当者自動振分設定フラグ
		if (!HmConst.PARAM_ON
				.equals(this.hmCommonLogic.getStrParam(this.sCompanyCd, null, HmConst.HMMA090_AUTO_STAFF_ASSIGN_SETTING))) {
			autoStaffAssignFlg = false;
		}

		//複数対応時の担当者を取得
		List<HansokuUserDto> multipleHansokuUserList = null;
		if(this.multipleTantouItems != null && this.multipleTantouItems.size() > 0) {
			multipleHansokuUserList = new ArrayList<HansokuUserDto>();
			for(StaffColDto multipleTantou : this.multipleTantouItems) {
				if(!GrStr.isBlank(multipleTantou.getHaUserId())) {
					HansokuUserDto multipleHansokuUser = this.hansokuUserDao.selectById2(this.sCompanyCd, multipleTantou.getHaUserId());
					multipleHansokuUserList.add(multipleHansokuUser);
				}
			}
			//担当者1人の場合は複数扱いにしない
			if(multipleHansokuUserList.size() <= 1) {
				multipleHansokuUserList = null;
			}
		}

		if(!nomination && autoStaffAssignFlg) {
			//指名なし 担当者自動振り分けあり

			//ヘルプを含む担当者を予約優先順で取得する
			List<HansokuUserDto> tantouList = this.hmml01003Logic.getHansokuUserDtoList(this.sCompanyCd, this.sOfficeCd, goodsIdList);

			//エラーメッセージ
			ErrorMessageDto errorMessage = null;
			//予約可能な担当者
			HansokuUserDto reservationTantou = null;

			for(HansokuUserDto tantou : tantouList) {

				ErrorMessageDto errorMessageTemp = new ErrorMessageDto();

				// 予約可能判定処理
				if(this.hmml01003Logic.isReservationCheck(this.sCompanyCd, this.sOfficeCd, tantou.getHaUserId(), this.reservationDate,
								this.reservationStartTime, this.serviceTotalTime, this.calFastOpenTime, this.calLateCloseTime, this.rsvGoodsGroupDtoItems,
								goodsIdList, this.selectedSalesCourseTicketsDetailsDtoItems, this.selectedSalesMonthlyMembershipFeeTicketsDtoItems, this.kyaKaiinNo, null, errorMessageTemp)) {
					// 予約可能
					reservationTantou = tantou;
					break;
				}else {
					// 予約不可能
					errorMessage = errorMessageTemp;
				}

			}

			//予約可能な担当者が存在しない場合エラーにする
			if(reservationTantou == null) {

				if(!nomination && autoStaffAssignFlg) {
					//指名なし 担当者自動振り分けありの場合担当者未設定状態でのエラーメッセージを取得する
					ErrorMessageDto errorMessageTemp = new ErrorMessageDto();
					if(!this.hmml01003Logic.isReservationCheck(this.sCompanyCd, this.sOfficeCd, null, this.reservationDate,
								this.reservationStartTime, this.serviceTotalTime, this.calFastOpenTime, this.calLateCloseTime, this.rsvGoodsGroupDtoItems,
								goodsIdList, this.selectedSalesCourseTicketsDetailsDtoItems, this.selectedSalesMonthlyMembershipFeeTicketsDtoItems, this.kyaKaiinNo, null, errorMessageTemp)) {
						errorMessage = errorMessageTemp;
					}

				}

				if(errorMessage != null) {
					FacesMessageUtil.addErrorMessage(errorMessage.getMessageId(), errorMessage.getArgs());
				}else {
					FacesMessageUtil.addErrorMessage("Eapp5010");
				}
				return null;
			}

			this.tantouId = reservationTantou.getHaUserId();
			this.tantouName = reservationTantou.getHaUserName();

		}else if(multipleHansokuUserList != null){
			//複数担当者
			for(HansokuUserDto tantou : multipleHansokuUserList) {
				//エラーメッセージ
				ErrorMessageDto errorMessage = new ErrorMessageDto();
				// 予約可能判定処理
				if(!this.hmml01003Logic.isReservationCheck(this.sCompanyCd, this.sOfficeCd, tantou.getHaUserId(), this.reservationDate,
								this.reservationStartTime, this.serviceTotalTime, this.calFastOpenTime, this.calLateCloseTime, this.rsvGoodsGroupDtoItems,
								goodsIdList, this.selectedSalesCourseTicketsDetailsDtoItems, this.selectedSalesMonthlyMembershipFeeTicketsDtoItems, this.kyaKaiinNo, null, errorMessage)) {
					//予約不可
					FacesMessageUtil.addErrorMessage(errorMessage.getMessageId(), errorMessage.getArgs());
					return null;
				}
			}

		}else {
			//指名あり
			//指名なし 担当者自動振り分けなし

			//エラーメッセージ
			ErrorMessageDto errorMessage = new ErrorMessageDto();

			// 予約可能判定処理
			if(!this.hmml01003Logic.isReservationCheck(this.sCompanyCd, this.sOfficeCd, this.tantouId, this.reservationDate,
							this.reservationStartTime, this.serviceTotalTime, this.calFastOpenTime, this.calLateCloseTime, this.rsvGoodsGroupDtoItems,
							goodsIdList, this.selectedSalesCourseTicketsDetailsDtoItems, this.selectedSalesMonthlyMembershipFeeTicketsDtoItems, this.kyaKaiinNo, null, errorMessage)) {
				//予約不可
				FacesMessageUtil.addErrorMessage(errorMessage.getMessageId(), errorMessage.getArgs());
				return null;
			}

			if(!nomination) {
				//指名無しの場合は、予約開始から作業終了までの予約を一人のスタッフが対応できるか確認
				if(!this.hmml01003Logic.isHansokuUserReservationCheck(this.sCompanyCd, this.sOfficeCd, this.reservationDate,
						this.reservationStartTime, this.serviceTotalTime, this.calFastOpenTime, this.calLateCloseTime, this.rsvGoodsGroupDtoItems,
						goodsIdList, this.selectedSalesCourseTicketsDetailsDtoItems,
						this.selectedSalesMonthlyMembershipFeeTicketsDtoItems, kyaKaiinNo,
						GrDate.cnvTimestamp2Calendar(this.reservationStartTime), GrDate.cnvTimestamp2Calendar(this.reservationEndTime))) {
					//予約不可
					FacesMessageUtil.addErrorMessage("Eapp5010");
					return null;
				}
			}

		}

		// 予約登録・メール送信
		try {
			this.hmml01003Logic.registReservation(this, this.kokyakuLoginDto, this.selectedSalesCourseTicketsDetailsDtoItems, this.selectedSalesMonthlyMembershipFeeTicketsDtoItems, nomination, multipleHansokuUserList);
			this.mailSendFailFlg = false;
		} catch (Exception ex) {
			// 予約完了メール送信エラー時の処理をここに書く
			this.mailSendFailFlg = true;
		}

		return Hmml01004Page.class;
	}

	/**
	 * 会社ロゴ画像 リンク
	 * @return String
	 * @throws IOException
	 */
	public String getcompanyLogoImageSrc() throws IOException {
		//OMGカスタマイズ
//		if(this.customizeOMGFlg){
			if(this.displayOfLogoImage){
				String imagePath =  HmConst.COMPANY_FOLDER_NAME + File.separator + this.sCompanyCd + File.separator +
										HmConst.OFFICE_FOLDER_NAME + File.separator +this.sOfficeCd + File.separator + HmConst.OFFICE_LOGO_FOLDER_NAME
				+ File.separator + this.hmmlDataDto.getOfLogoImagePath();
				// 相対パス指定でなければ本番リリース前に試験ができないので相対パスを使用する
				return "../../hmml/hmml009/hmml00900.html?dataPath=" + imagePath + "&newwindow=true";
			}
//		}

		String imagePath =  HmConst.COMPANY_FOLDER_NAME + File.separator + this.sCompanyCd + File.separator + HmConst.COMPANY_LOGO_FOLDER_NAME
			+ File.separator + this.hmmlDataDto.getSyaLogoImagePath();
		// 相対パス指定でなければ本番リリース前に試験ができないので相対パスを使用する
		return "../../hmml/hmml009/hmml00900.html?dataPath=" + imagePath + "&newwindow=true";
	}

	/**
	 * 担当スタッフ画像 リンク
	 * @return String
	 * @throws IOException
	 */
	public String getrsvStaffImageSrc() throws IOException {
		String imageFileName = this.hmmlDataDto.getRsvStaffImagePath();
		String imagePath = HmConst.COMPANY_FOLDER_NAME + File.separator + this.sCompanyCd + File.separator + HmConst.USER_FOLDER_NAME + File.separator
								+ this.hmmlDataDto.getRsvStaffDataDir() + File.separator + HmConst.USER_IMG_FOLDER_NAME + File.separator + imageFileName;
		// 相対パス指定でなければ本番リリース前に試験ができないので相対パスを使用する
		String imageUrl = "../../hmml/hmml009/hmml00910.html?dataPath=" + imagePath + "&newwindow=true";

		return imageUrl;
	}

	/**
	 * 前回からの経過日数
	 * @return
	 */
	public String getElapsedDays(){
		if(this.kokyakuLoginDto.getKyaLastPurchaseDate() == null){
//		if(this.kokyakuDao.getKyaLastComingDate(this.sCompanyCd, this.kyaKaiinNo) == null){
			return "-";
		}else{
			return Integer.valueOf( GrDate.getBetweenDaysTS(
					this.kokyakuLoginDto.getKyaLastPurchaseDate(),
//					GrDate.dateToTimestamp(this.kokyakuDao.getKyaLastComingDate(this.sCompanyCd, this.kyaKaiinNo)),
					GrDate.getSysTimestamp()) ).toString();
		}
	}

	/**
	 * 新規ご予約 リンク
	 * @return String
	 * @throws IOException
	 */
	public String getgoNewReservHref() throws IOException {
		if(HmPreView.CONFIRMATION == preViewStatus) return preViewStatus.getMySelfHref();
		// 相対パス指定でなければ本番リリース前に試験ができないので相対パスを使用する
		return "../../hmml/hmml010/hmml01000.html" + this.getUrlParam();
	}

	/**
	 * ご予約確認 リンク
	 * @return String
	 * @throws IOException
	 */
	public String getgoCheckReservHref() throws IOException {
		if(HmPreView.CONFIRMATION == preViewStatus) return preViewStatus.getMySelfHref();
		// 相対パス指定でなければ本番リリース前に試験ができないので相対パスを使用する
		return "../../hmml/hmml005/hmml00500.html" + this.getUrlParam();
	}

	/**
	 * Myプロフィール リンク
	 * @return String
	 * @throws IOException
	 */
	public String getgoMyProfileHref() throws IOException {
		if(HmPreView.CONFIRMATION == preViewStatus) return preViewStatus.getMySelfHref();
		// 相対パス指定でなければ本番リリース前に試験ができないので相対パスを使用する
		return "../../hmml/hmml010/hmml01070.html" + this.getUrlParam();
	}

	/**
	 * 携帯から予約システム利用 リンク
	 * @return String
	 * @throws IOException
	 */
	public String getgoMobileHref() throws IOException {
		if(HmPreView.CONFIRMATION == preViewStatus) return preViewStatus.getMySelfHref();
		// 相対パス指定でなければ本番リリース前に試験ができないので相対パスを使用する
		return "../../hmml/hmml003/hmml00300.html" + this.getUrlParam();
	}

	/**
	 * プライバシーポリシー リンク
	 * @return String
	 * @throws IOException
	 */
	public String getgoPrivacyHref() throws IOException {
		if(HmPreView.CONFIRMATION == preViewStatus) return preViewStatus.getMySelfHref();
		// 相対パス指定でなければ本番リリース前に試験ができないので相対パスを使用する
		return "../../hmml/hmml002/hmml00200.html" + this.getUrlParam();
	}

	/**
	 * 店舗変更 リンク
	 * @return String
	 * @throws IOException
	 */
	public String getgoChangeShopHref() throws IOException {
		if(HmPreView.CONFIRMATION == preViewStatus) return preViewStatus.getMySelfHref();
		// 相対パス指定でなければ本番リリース前に試験ができないので相対パスを使用する
		return "../../hmml/hmml002/hmml00210.html" + this.getUrlParam();
	}

	/**
	 * ログアウト リンク
	 * @return String
	 * @throws IOException
	 */
	public String getgoLogoutHref() throws IOException {
		if(HmPreView.CONFIRMATION == preViewStatus) return preViewStatus.getMySelfHref();
		// 相対パス指定でなければ本番リリース前に試験ができないので相対パスを使用する
		return "../../hmml/hmml002/hmml00230.html" + this.getUrlParam();
	}

	/**
	 * 予約TOPページ リンク
	 * @return String
	 * @throws IOException
	 */
	public String getgoTopPageHref() throws IOException {
		if(HmPreView.CONFIRMATION == preViewStatus) return preViewStatus.getMySelfHref();
		// 相対パス指定でなければ本番リリース前に試験ができないので相対パスを使用する
		return "../../hmml/hmml010/hmml01000.html" + this.getUrlParam();
	}

	/**
	 * 店舗ページ リンク
	 * @return String
	 * @throws IOException
	 */
	public String getgoShopHomeHref() throws IOException {
		if(HmPreView.CONFIRMATION == preViewStatus) return preViewStatus.getMySelfHref();
		return this.officeUrl;
	}

// 本画面はレイアウトを使用するとデザインが崩れるため使用しない
//	/**
//	 * HMML用のレイアウトHTML指定
//	 * @return String
//	 */
//	public String getLayout(){
//
//		return HmConst.HMML_LAYOUT_HTML;
//	}

	/**
	 * 担当者の指名なし
	 *
	 * @return
	 */
	public boolean isNoName() {

		if (HmmlLogic.NONE_STAFF_NAME.equals(this.rsvStaffName)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 予約内容確認画面テキスト無し
	 *
	 * @return
	 */
	public boolean isNullreservationConfirmationPageText() {
		if (GrStr.isBlank(this.reservationConfirmationPageText)) {
			return true;
		} else {
			return false;
		}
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
