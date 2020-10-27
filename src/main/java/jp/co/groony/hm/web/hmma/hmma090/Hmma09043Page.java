/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.sql.Timestamp;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.PosSystemManageDto;
import jp.co.groony.util.GrDate;

/**
 * ポイント設定
 * @author shimajiri
 *
 */
public class Hmma09043Page extends Hmma090Page  {

	/**
	 * 画面ロジック
	 */
	public transient Hmma09043Logic hmma09043Logic;

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/
	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/**
	 * ポイントシステム
	 */
	@PageScope
	public Boolean psmPointActive;

	/**
	 * 来店ポイント
	 */
	@PageScope
	@Required(target="doUpdate")
	@NumberLength(integralMax=9, target="doUpdate")
	public Integer psmPointVisit;

	/**
	 * 消費税の扱い(0:税抜きで計算、1:税込みで計算)
	 */
	@PageScope
	public Boolean psmPointConsumptionTaxKbn;

	/**
	 * ポイント付与[現金]
	 */
	@PageScope
	public Boolean psmPointCashKbn;

	/**
	 * ポイント付与[クレジット]
	 */
	@PageScope
	public Boolean psmPointCreditKbn;

	/**
	 * ポイント付与[金券]
	 */
	@PageScope
	public Boolean psmPointTicketKbn;

	/**
	 * ポイント付与[ポイント]
	 */
	@PageScope
	public Boolean psmPointPointKbn;

	/**
	 * ポイント付与[売掛金]
	 */
	@PageScope
	public Boolean psmPointReceivableKbn;

	/**
	 * ポイント付与[割引]
	 */
	@PageScope
	public Boolean psmPointDiscountKbn;

	/**
	 * ポイント付与[クーポン]
	 */
	@PageScope
	public Boolean psmPointCouponKbn;

	/**
	 * ポイント対象除外[特定クーポン]
	 */
	@PageScope
	public Boolean psmPointSpecialDiscountKbn;

	/**
	 * ポイント対象除外[割引券]
	 */
	@PageScope
	public Boolean psmPointDiscountTicketKbn;

	/**
	 *  ポイント付与方法
	 */
	@PageScope
	public String psmPointTarget;

	/**
	 * ポイント付与単価区分
	 */
	@PageScope
	public String psmPointCreateKbn;

	/**
	 * ポイント付与単価
	 */
	@Required(target="doUpdate")
	@NumberLength(integralMax=9, target="doUpdate")
	@PageScope
	public Integer psmPointCreatePrice;

	/**
	 * システム発行期間
	 */
	@PageScope
	public Integer systemHakoukigen;

	/**
	 * システム発行開始年月日
	 */
	@TimestampConverter(pattern="yyyy/MM/dd", target="doUpdate")
	@PageScope
	public Timestamp psmPointUseTermFrom;

	/**
	 * システム発行終了年月日
	 */
	@TimestampConverter(pattern="yyyy/MM/dd", target="doUpdate")
	@PageScope
	public Timestamp psmPointUseTermTo;


	/**
	 * POS管理DTO
	 */
	@PageScope
	public PosSystemManageDto psmDto;

	/**
	 * 店舗名
	 */
	 @SubapplicationScope
	 public String ofName;

	/**
	 * オフィスグループリスト
	 */
	@PageScope
	public List<OfficeDto> officeItems;

	/**
	 * オフィスグループ一覧のインデックス
	 */
	public int officeGrpIndex;

	/**
	 * オフィスグループコード
	 * 編集画面へ引き渡す
	 */
	@SubapplicationScope
	public Integer officeCd;

	/**
	 * 一括設定用フラグ
	 */
	@SubapplicationScope
	public boolean allSetSW;

	/**
	 * ポイント対象除外[マイレージ]
	 */
	@PageScope
	public Boolean psmPointKmKbn;

	/**
	 * ポイント金種別設定フラグ(false:金種共通 true:金種別)
	 */
	@PageScope
	public boolean psmPointDenominationFlag;
	/**
	 * 金種別ポイント付与単価：金額[現金]
	 */
	@PageScope
	@Required(target="doUpdate")
	@NumberLength(integralMax=9, target="doUpdate")
	public Integer psmPointCreateCashPrice;
	/**
	 * 金種別ポイント付与単価：金額[クレジット]
	 */
	@PageScope
	@Required(target="doUpdate")
	@NumberLength(integralMax=9, target="doUpdate")
	public Integer psmPointCreateCreditPrice;
	/**
	 * 金種別ポイント付与単価：金額[金券]
	 */
	@PageScope
	@Required(target="doUpdate")
	@NumberLength(integralMax=9, target="doUpdate")
	public Integer psmPointCreateTicketPrice;
	/**
	 * 金種別ポイント付与単価：金額[ポイント]
	 */
	@PageScope
	@Required(target="doUpdate")
	@NumberLength(integralMax=9, target="doUpdate")
	public Integer psmPointCreatePointPrice;
	/**
	 * 金種別ポイント付与単価：金額[売掛金]
	 */
	@PageScope
	@Required(target="doUpdate")
	@NumberLength(integralMax=9, target="doUpdate")
	public Integer psmPointCreateReceivablePrice;

	/**
	 * 付加ポイントボタン表示(TRUE:表示する、FALSE:表示しない)
	 */
	@PageScope
	public Boolean psmAddPointBtnViewFlag;

	/**
	 * true Eサロン
	 */
	@PageScope
	public boolean customizeESALON = false;

	private static final String PAGE_ID = "hmma_hmma090_hmma09043";

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/**
	 *
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {

//		たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//所属店舗グループ設定
		this.syozokuTenpoGroupName =
			this.hmma09043Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		//有効機能の取得
		if (appFunctionCds == null) {
			appFunctionCds = hmma09043Logic.getAppFunctionCdArray(this.getHansokuUserDto().getCompanyCd());
		}

		//Eサロン
		this.customizeESALON = hmCommonLogic.isCustomizeESALON(this.getHansokuUserDto().getCompanyCd());

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		//this.setAuthority();

		//select
		if(psmDto == null){
			this.psmDto = hmma09043Logic.selectOffice(this.getHansokuUserDto().getCompanyCd(),officeCd);

				if(psmDto != null && allSetSW == false){


					//初期値設定
					this.psmPointActive = this.psmDto.isPsmPointActive();
					this.psmPointTarget = this.psmDto.getPsmPointTarget();
					this.psmPointVisit = this.psmDto.getPsmPointVisit();
					this.psmPointConsumptionTaxKbn = this.psmDto.getPsmPointConsumptionTaxKbn();
					this.psmPointCashKbn = this.psmDto.getPsmPointCashKbn();
					this.psmPointCreditKbn = this.psmDto.getPsmPointCreditKbn();
					this.psmPointTicketKbn = this.psmDto.getPsmPointTicketKbn();
					this.psmPointPointKbn = this.psmDto.getPsmPointPointKbn();
					this.psmPointReceivableKbn = this.psmDto.getPsmPointReceivableKbn();
					this.psmPointDiscountKbn = this.psmDto.getPsmPointDiscountKbn();
					this.psmPointCouponKbn = this.psmDto.getPsmPointCouponKbn();
					this.psmPointSpecialDiscountKbn = this.psmDto.isPsmPointSpecialDiscountKbn();
					this.psmPointDiscountTicketKbn = this.psmDto.isPsmPointDiscountTicketKbn();
					this.psmPointKmKbn = this.psmDto.isPsmPointKmKbn();

					if(this.psmDto.getPsmPointCreatePercent() == null){
						this.psmPointCreateKbn = HmConst.POINT_CREATE_PRICE;
					}else{
						this.psmPointCreateKbn = HmConst.POINT_CREATE_PERCENT;
					}
					if(this.psmDto.getPsmPointCreatePrice() != null){
						this.psmPointCreatePrice = this.psmDto.getPsmPointCreatePrice();
					}else{
						this.psmPointCreatePrice = this.psmDto.getPsmPointCreatePercent();
					}
					if(this.psmDto.getPsmPointUseTermFrom() != null){
						this.systemHakoukigen = 1;
					}
					this.psmPointUseTermFrom = this.psmDto.getPsmPointUseTermFrom();
					this.psmPointUseTermTo = this.psmDto.getPsmPointUseTermTo();
					this.psmPointDenominationFlag = this.psmDto.isPsmPointDenominationFlag();
					if(this.psmDto.getPsmPointCreateKbn() != null) {
						if(HmConst.POINT_CREATE_PRICE.equals(this.psmDto.getPsmPointCreateKbn())) {
							this.psmPointCreateKbn = HmConst.POINT_CREATE_PRICE;
							this.psmPointCreatePrice = this.psmDto.getPsmPointCreatePrice();
						}else if(HmConst.POINT_CREATE_PERCENT.equals(this.psmDto.getPsmPointCreateKbn())) {
							this.psmPointCreateKbn = HmConst.POINT_CREATE_PERCENT;
							this.psmPointCreatePrice = this.psmDto.getPsmPointCreatePercent();
						}
					}
					if(HmConst.POINT_CREATE_PRICE.equals(this.psmPointCreateKbn)) {
						this.psmPointCreateCashPrice = this.psmDto.getPsmPointCreateCashPrice();
						this.psmPointCreateCreditPrice = this.psmDto.getPsmPointCreateCreditPrice();
						this.psmPointCreateTicketPrice = this.psmDto.getPsmPointCreateTicketPrice();
						this.psmPointCreatePointPrice = this.psmDto.getPsmPointCreatePointPrice();
						this.psmPointCreateReceivablePrice = this.psmDto.getPsmPointCreateReceivablePrice();
					}else {
						this.psmPointCreateCashPrice = this.psmDto.getPsmPointCreateCashPercent();
						this.psmPointCreateCreditPrice = this.psmDto.getPsmPointCreateCreditPercent();
						this.psmPointCreateTicketPrice = this.psmDto.getPsmPointCreateTicketPercent();
						this.psmPointCreatePointPrice = this.psmDto.getPsmPointCreatePointPercent();
						this.psmPointCreateReceivablePrice = this.psmDto.getPsmPointCreateReceivablePercent();
					}
					this.psmAddPointBtnViewFlag = this.psmDto.isPsmAddPointBtnViewFlag();

					//初期化
					if (this.psmPointActive == null) this.psmPointActive = false;
					if (this.psmPointVisit == null) this.psmPointVisit = 0;
					if (this.psmPointConsumptionTaxKbn == null) this.psmPointConsumptionTaxKbn = true;
					if (this.psmPointCashKbn == null) this.psmPointCashKbn = false;
					if (this.psmPointCreditKbn == null) this.psmPointCreditKbn = false;
					if (this.psmPointTicketKbn == null) this.psmPointTicketKbn = false;
					if (this.psmPointPointKbn == null) this.psmPointPointKbn = false;
					if (this.psmPointReceivableKbn == null) this.psmPointReceivableKbn = false;
					if (this.psmPointDiscountKbn == null) this.psmPointDiscountKbn = false;
					if (this.psmPointCouponKbn == null) this.psmPointCouponKbn = false;
					if (this.psmPointSpecialDiscountKbn == null) this.psmPointSpecialDiscountKbn = false;
					if (this.psmPointDiscountTicketKbn == null) this.psmPointDiscountTicketKbn = false;
					if (this.psmPointKmKbn == null) this.psmPointKmKbn = false;
					if (this.psmPointTarget == null) this.psmPointTarget = HmConst.POINT_TARGET_ACCOUNT;
					if (this.psmPointCreateKbn == null) this.psmPointCreateKbn = HmConst.POINT_CREATE_PERCENT;
					if (this.systemHakoukigen == null) this.systemHakoukigen = 2;
					if (this.psmPointCreatePrice == null) this.psmPointCreatePrice = 0;
					if (this.psmPointCreateCashPrice == null) this.psmPointCreateCashPrice = 0;
					if (this.psmPointCreateCreditPrice == null) this.psmPointCreateCreditPrice = 0;
					if (this.psmPointCreateTicketPrice == null) this.psmPointCreateTicketPrice = 0;
					if (this.psmPointCreatePointPrice == null) this.psmPointCreatePointPrice = 0;
					if (this.psmPointCreateReceivablePrice == null) this.psmPointCreateReceivablePrice = 0;
				}else{
					this.psmPointActive = false;
					this.psmPointVisit = 0;
					this.psmPointConsumptionTaxKbn = true;
					this.psmPointCashKbn = false;
					this.psmPointCreditKbn = false;
					this.psmPointTicketKbn = false;
					this.psmPointPointKbn = false;
					this.psmPointReceivableKbn = false;
					this.psmPointDiscountKbn = false;
					this.psmPointCouponKbn = false;
					this.psmPointSpecialDiscountKbn = false;
					this.psmPointDiscountTicketKbn = false;
					this.psmPointKmKbn = false;
					this.psmPointTarget = HmConst.POINT_TARGET_ACCOUNT;
					this.psmPointCreateKbn = HmConst.POINT_CREATE_PERCENT;
					this.systemHakoukigen = 2;
					this.psmPointCreatePrice = 0;
					this.psmPointDenominationFlag = false;
					this.psmPointCreateCashPrice = 0;
					this.psmPointCreateCreditPrice = 0;
					this.psmPointCreateTicketPrice = 0;
					this.psmPointCreatePointPrice = 0;
					this.psmPointCreateReceivablePrice = 0;
					this.psmAddPointBtnViewFlag = false;
				}

		}
		return null;
	}



	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * ポイント設定
	 */
	public Class doUpdate() {
		//エラーの種類を判断
		//システム開始・終了年月日
		int ret = 0;
		ret = this.hmma09043Logic.isCanEditPp(this);
		if(1 == ret){
			throw new SRuntimeException("Eapp1901");
		}
		if(2 == ret){
			throw new SRuntimeException("Eapp1902");
		}
		if(3==ret){
			throw new SRuntimeException("Eapp1903");
		}

		//システム開始日がシステム終了日よりも前に入力された
		if(this.psmPointUseTermFrom != null && this.psmPointUseTermTo != null){
			boolean openSystemTime=GrDate.checkTime(this.psmPointUseTermFrom, this.psmPointUseTermTo);
			if(openSystemTime){
				throw new SRuntimeException("Eapp1905");
			}
		}

		//来店ポイントのチェック
		ret = this.hmma09043Logic.isCanEditPsmPointVisit(this.psmPointVisit);
		if(1 == ret) throw new SRuntimeException("Eapp1916");

		//ポイント付与単価のチェック
		ret = this.hmma09043Logic.isCanEditParcentPrice(this);
		if(1 == ret){
			throw new SRuntimeException("Eapp1904");
		}
		if(2 == ret){
			throw new SRuntimeException("Eapp1915");
		}

		this.hmma09043Logic.updPointMast(this);

//画面遷移するのでコメントアウト
//		//システム更新OKのときメッセージの表示
//		FacesMessageUtil.addInfoMessage("Iapp1901");

		// 商品ごとにポイント設定するとき、商品管理画面or商品グループ一覧に遷移
		if(this.psmPointTarget.equals(HmConst.POINT_TARGET_GOODS) && this.psmDto.isPsmPointActive()){
			FacesMessageUtil.addInfoMessage("Iapp1993");
		}else{
			FacesMessageUtil.addInfoMessage("Iapp1992");
		}
		return null;

	}

}


