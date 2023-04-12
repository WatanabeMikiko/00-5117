/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * 予約一覧画面
 */
package jp.co.groony.hm.web.hmml.hmml005;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesMonthlyMembershipFeeTicketsDto;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.hm.web.hmml.LoginKokyakuMemberRankDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 *  PC用会員ページ － 予約一覧画面
 *
 * @author abe
 *
 */
public class Hmml00500Page extends Hmml005Page {

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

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
	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmml00500Logic hmml00500Logic;

	/**
	 * 予約リスト
	 */
	@PageScope
	public List<ReservationDto> reservationItems;
	@PageScope
	public int reservationIndex;

	/**
	 * 予約表示データ Dto
	 */
	@PageScope
	public ReservationDataDto reservationData;	// Teedaが使用する変数

	/**
	 * サービス料金合計
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public int serviceTotalPrice;

	/*
	 * 店舗名
	 */
	@PageScope
	public String ofName;						// Teedaが使用する変数
	/**
	 * 予約 月
	 */
	@PageScope
	public String rsvMm;						// Teedaが使用する変数
	/**
	 * 予約 日
	 */
	@PageScope
	public String rsvDd;						// Teedaが使用する変数
	/**
	 * 予約 曜日
	 */
	@PageScope
	public String rsvWeekDay;					// Teedaが使用する変数
	/**
	 * 予約 開始時刻
	 */
	@PageScope
	public String rsvStart;						// Teedaが使用する変数
	/**
	 * 予約 終了時刻
	 */
	@PageScope
	public String rsvEnd;						// Teedaが使用する変数
	/**
	 * 担当者名
	 */
	@PageScope
	public String rsvStaffName;					// Teedaが使用する変数
	/**
	 * 担当者画像パス
	 */
	@PageScope
	public String rsvStaffImagePath;			// Teedaが使用する変数
	/**
	 * サービス名称
	 */
	@PageScope
	public String rsvServiceName;				// Teedaが使用する変数

	/**
	 * 予約 有無
	 */
	@PageScope
	public boolean existReservation;

	/**
	 * 金額会計時に入力商品有り
	 */
	@PageScope
	public boolean priceInputFlg;

	/**
	 * 予約キャンセル締切期限
	 */
	@PageScope
	public Integer cancelLimitTimeHour;

	/**
	 * 予約キャンセル締切 年
	 */
	@PageScope
	public String cancelLimitRsvYy;

	/**
	 * 予約キャンセル締切 月
	 */
	@PageScope
	public String cancelLimitRsvMm;

	/**
	 * 予約キャンセル締切 日
	 */
	@PageScope
	public String cancelLimitRsvDd;

	/**
	 * 予約キャンセル締切 曜日
	 */
	@PageScope
	public String cancelLimitRsvWeekDay;

	/**
	 * 予約キャンセル締切 時刻
	 */
	@PageScope
	public String cancelLimitRsvTime;

	/**
	 * 予約キャンセル締切フラグ
	 */
	@PageScope
	public boolean cancelLimitOver;

	/**
	 * ソート順
	 */
	@SubapplicationScope
	public String sortType;

	/**
	 * LiveMembers商品価格消費税区分
	 */
	@PageScope
	public String lmGoodsDispTaxKbn;

	/**
	 * サービス料金合計（総額表示）
	 */
	@PageScope
	@NumberConverter(pattern="#,##0")
	public int serviceTotalPriceIncludeTax;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期化メソッド
	 * @return Class
	 */
	public Class<? extends HmmlPage> initialize() {

    	//OMG
    	this.customizeOMGFlg = this.isCustomizeOMG();
    	//ホットヨガ
    	this.customizeHotyogaFlg = this.isCustomizeHotyoga();

        //会員ランク
        this.customizeMemberRankFlg = this.isCustomizeMemberRank();
        if (this.customizeMemberRankFlg) {

			LoginKokyakuMemberRankDto loginKokyakuMemberRankDto =
				this.hmml00500Logic.getLoginKokyakuMemberRankDto(this.sCompanyCd, this.kokyakuLoginDto.getKokyakuCd());
			if (loginKokyakuMemberRankDto != null) {

				this.memberRankReservationFlg = loginKokyakuMemberRankDto.isMemberRankReservationFlg();
			} else {
				//予約登録不可
				this.memberRankReservationFlg = false;
			}
        }

    	//livemembersの設定
		ReservationTextManagementDto reservationTextManagementDto = this.hmml00500Logic.getReservationTextManagementDto(this.sCompanyCd, this.sOfficeCd);

		//施術目安時間、料金の表示設定
		if (reservationTextManagementDto != null) {
			this.displayServiceTimeFlg = reservationTextManagementDto.isDisplayServiceTimeFlg();
			this.displayServicePriceFlg = reservationTextManagementDto.isDisplayServicePriceFlg();
		} else {
			this.displayServiceTimeFlg = false;
			this.displayServicePriceFlg = false;
		}

		// スタイル指定
		this.hmmlDataDto.setStyleColor("reservation");
		this.hmmlDataDto.setStyleName("white");

		this.hmmlDataDto.setDisplayReservation(false);	// レイアウト予約 非表示

		this.pointActiveFlg = this.hmml00500Logic.getPointActiveFlg(this.sCompanyCd);

		this.reservationItems = this.hmml00500Logic.getReservationList(this.sCompanyCd, this.kokyakuLoginDto.getKyaKaiinNo(),this.sortType);

		if(0 < this.reservationItems.size())
			existReservation = true;
		else
			existReservation = false;

		this.reservationDataItems = new ArrayList<ReservationDataDto>();

		for(ReservationDto reservationDto : this.reservationItems) {
			ReservationDataDto rsvDataDto = new ReservationDataDto();
			// 予約コード
			rsvDataDto.setRsvCode(reservationDto.getReservationCd());
			// 端末ID
			rsvDataDto.setTermId(reservationDto.getTermId());
			// 予約 オフィスコード
			rsvDataDto.setOfficeCd(reservationDto.getOfficeCd());
			//店舗アイキャッチ画像
			rsvDataDto.setSyoukaiEyeCatchingImgUrl(reservationDto.getSyoukaiEyeCatchingImgUrl());
			// 店舗名
			String tmpOfName = reservationDto.getOfName();
			rsvDataDto.setOfName(tmpOfName);
			if(null != tmpOfName) {
				// 全角スペースを変換
				tmpOfName = tmpOfName.replaceAll( "　", " " );
			}
			tmpOfName = GrStr.trim(tmpOfName);
			if(true == GrStr.isBlank(tmpOfName)) {
				// 店舗名が存在しない場合は社名を設定する。
				rsvDataDto.setOfName(this.hmmlDataDto.getSyaMei());
			}
			// 店舗名フリガナ
			rsvDataDto.setRsvOfKname(hmml00500Logic.officeDao.selectById(reservationDto.getOfficeCd()).getOfKname());

			// 予約日付（画面上に表示する日付は開始時間から取得しないと夜中の12時以降の日付が正しく表示されない）
			Timestamp rsvDate = reservationDto.getReservationStartTime();
			rsvDataDto.setRsvYy(GrDate.timestampToStr(rsvDate, "yyyy"));
			rsvDataDto.setRsvMm(GrDate.timestampToStr(rsvDate, "MMM"));
			rsvDataDto.setRsvDd(GrDate.timestampToStr(rsvDate, "d"));
			rsvDataDto.setRsvWeekDay("(" + GrDate.getDayOfWeek(rsvDate) + ")");
			// 予約時間
			rsvDataDto.setRsvStart(GrDate.timestampToStr(rsvDate, "HH:mm"));
			rsvDataDto.setRsvEnd(GrDate.timestampToStr(reservationDto.getReservationEndTime(), "HH:mm"));
			// 担当ID
			String tantouId = reservationDto.getTantouId();
			rsvDataDto.setRsvTantouId(tantouId);
			if(null == tantouId) {
				// 担当者
				rsvDataDto.setRsvStaffName(Hmml00500Logic.NONE_STAFF_NAME);		// 指名なし
			} else {
				// 担当者
				rsvDataDto.setRsvStaffName(reservationDto.getTantouName());
			}
			// 担当者画像パス
			HansokuUserDto hansokuUserDto = hmml00500Logic.getTantouData(this.sCompanyCd, tantouId);
			if (hansokuUserDto != null) {
    			rsvDataDto.setRsvStaffImagePath(hansokuUserDto.getHaUserImage());
    			// 担当データディレクトリ名
    			rsvDataDto.setRsvStaffDataDir(hansokuUserDto.getHaUserDataDir());
			}
			// サービス名称
			List<ReservationDetailsDto> rsvDetailsList = hmml00500Logic.getReservationService(reservationDto);

			StringBuilder dspName = new StringBuilder();
			List<String> goodsIdList = new ArrayList<String>();
			rsvDataDto.setRsvServiceName(Hmml00500Logic.UNDECIDED_NAME);	// 未定

			if(null != rsvDetailsList) {
				for(ReservationDetailsDto rsvDetailsDto : rsvDetailsList) {
					if(0 < dspName.length())
						dspName.append("　⁄　");
					if(true != GrStr.isBlank(rsvDetailsDto.getGoodsName()))
						dspName.append(rsvDetailsDto.getGoodsName());
					else
						dspName.append(rsvDetailsDto.getGoodsGroupName());

					goodsIdList.add(rsvDetailsDto.getGoodsId());
				}
			}

			if (goodsIdList.size() > 0) {
				rsvDataDto.setPriceInputFlg(this.hmml00500Logic.isCountPriceInputFlg(reservationDto.getCompanyCd(), reservationDto.getOfficeCd(), goodsIdList));
			} else {
				rsvDataDto.setPriceInputFlg(false);
			}

			// コース
			List<SalesCourseTicketsDetailsDto> lstCourseTicket = hmml00500Logic.getReservationCourseTickets(reservationDto);
			if(lstCourseTicket != null) {
				for(SalesCourseTicketsDetailsDto courseTicket : lstCourseTicket) {
					if(0 < dspName.length()) dspName.append("　⁄　");
					dspName.append(courseTicket.getCtdName());
				}

				if(0 < dspName.length())
					rsvDataDto.setRsvServiceName(new String(dspName));
			}
			
			List<SalesMonthlyMembershipFeeTicketsDto> lstMonthlyMembershipFeeTicket = hmml00500Logic.getReservationMonthlyMembershipFeeTickets(reservationDto);
			if(lstMonthlyMembershipFeeTicket != null) {
				for(SalesMonthlyMembershipFeeTicketsDto monthlyMembership : lstMonthlyMembershipFeeTicket) {
					if(0 < dspName.length()) dspName.append("　⁄　");
					dspName.append(monthlyMembership.getSmmfgName());
				}

				if(0 < dspName.length())
					rsvDataDto.setRsvServiceName(new String(dspName));
			}
			
			this.lmGoodsDispTaxKbn = hmml00500Logic.getLmGoodsPriceTaxKbn(this.sOfficeCd);
			// 合計金額
			rsvDataDto.setServiceTotalPrice(hmml00500Logic.getServiceTotalPrice(rsvDetailsList, reservationDto.getOfficeCd()));
			//合計金額（総額表示）
			rsvDataDto.setServiceTotalPriceIncludeTax(this.hmml00500Logic.getServiceTotalPriceIncludeTax(rsvDetailsList, reservationDto.getOfficeCd(), this.lmGoodsDispTaxKbn));

			//予約の取り消し締切期限
			rsvDataDto.setCancelLimitTimeHour(reservationDto.getCancelLimitTimeHour());
			if (reservationDto.getCancelLimitTimeHour() != null) {
    			Timestamp cancelLimitTime = hmml00500Logic.cancelLimitTime(reservationDto.getReservationStartTime(), reservationDto.getCancelLimitTimeHour());
    			if (cancelLimitTime != null) {

        			// 予約キャンセル締切
        			rsvDataDto.setCancelLimitRsvYy(GrDate.timestampToStr(cancelLimitTime, "yyyy"));
        			rsvDataDto.setCancelLimitRsvMm(GrDate.timestampToStr(cancelLimitTime, "MMM"));
        			rsvDataDto.setCancelLimitRsvDd(GrDate.timestampToStr(cancelLimitTime, "d"));
        			rsvDataDto.setCancelLimitRsvWeekDay("(" + GrDate.getDayOfWeek(cancelLimitTime) + ")");
        			rsvDataDto.setCancelLimitRsvTime(GrDate.timestampToStr(cancelLimitTime, "HH:mm"));

        			//締切期限切れ
        			if (GrDate.rdownTimestamp(GrDate.getSysTimestamp(), "SECOND").compareTo(GrDate.rdownTimestamp(cancelLimitTime, "SECOND")) > 0) {
        				rsvDataDto.setCancelLimitOver(true);
        			}
    			}
			}

			this.reservationDataItems.add(rsvDataDto);
		}	// End of for
		return null;
	}

	/**
	 * 描画前メソッド
	 * @return Class
	 * @throws IOException
	 */
	public Class<? extends HmmlPage> prerender() throws IOException {
		this.hasMessages = FacesMessageUtil.hasMessages();

		return null;
	}

	/**
	 * 予約取消し画面
	 * @return Class
	 */
	public Class<? extends HmmlPage> doHmml00501() {

		return Hmml00501Page.class;
	}

	/**
	 * 予約取消しボタンクリック時のJavaScript取得
	 * @return JavaScript文字列
	 */
	public String getDoHmml00501LinkOnclick(){
		return "linkSubmit('includeChildBody:hmml00500Form:reservationDataItems:" + this.reservationDataIndex + ":doHmml00501');";
	}

	/**
	 * 担当スタッフ画像なし
	 * @return 判定結果
	 */
	public boolean isDisplayStaffPicUnknown() {
		ReservationDataDto rsvDataDto = this.reservationDataItems.get(this.reservationDataIndex);
		if(null == rsvDataDto.getRsvStaffImagePath() || 0 == rsvDataDto.getRsvStaffImagePath().length())
			return true;	// 担当スタッフ画像なし
		else
			return false;	// 担当スタッフ画像あり
	}

	/**
	 * 担当スタッフ指定なし(指名なし)
	 * @return 判定結果
	 */
	public boolean isDisplayStaffPicNo() {
		ReservationDataDto rsvDataDto = this.reservationDataItems.get(this.reservationDataIndex);
		if(null == rsvDataDto.getRsvTantouId() || 0 == rsvDataDto.getRsvTantouId().length())
			return true;
		else
			return false;
	}

	/**
	 * 担当スタッフ画像 URL
	 * @return 画像URL
	 */
	public String getRsvStaffImageSrc() throws IOException {
		ReservationDataDto rsvDataDto = this.reservationDataItems.get(this.reservationDataIndex);
		String imageFileName = rsvDataDto.getRsvStaffImagePath();
		String imagePath = HmConst.COMPANY_FOLDER_NAME + File.separator + this.sCompanyCd + File.separator + HmConst.USER_FOLDER_NAME + File.separator
								+ rsvDataDto.getRsvStaffDataDir() + File.separator + HmConst.USER_IMG_FOLDER_NAME + File.separator + imageFileName;
		// 相対パス指定でなければ本番リリース前に試験ができないので相対パスを使用する
		String imageUrl = "../../hmml/hmml009/hmml00910.html?dataPath=" + imagePath + "&newwindow=true";
		return imageUrl;
	}

	/**
	 * 新規ご予約 リンク
	 * @return String
	 * @throws IOException
	 */
	public String getgoReservTopHref() throws IOException {
		// 相対パス指定でなければ本番リリース前に試験ができないので相対パスを使用する
		return "../../hmml/hmml010/hmml01000.html" + this.getUrlParam();
	}

	/**
	 * HMML用のレイアウトHTML指定
	 * @return String
	 */
	public String getLayout(){

		return HmConst.HMML_LAYOUT_HTML;
	}

	/**
	 * キャンセル有効期限有無
	 * @return
	 */
	public boolean isCancelLimit() {

		if (this.reservationItems.get(reservationIndex).getCancelLimitTimeHour() != null) {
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
