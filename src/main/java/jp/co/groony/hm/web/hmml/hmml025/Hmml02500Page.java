package jp.co.groony.hm.web.hmml.hmml025;

import java.io.IOException;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.hm.web.hmml.hmml005.Hmml00500Page;
import jp.co.groony.hm.web.hmml.hmml020.Hmml02003Page;
import jp.co.groony.hm.web.hmml.hmml020.Hmml02004Page;
import jp.co.groony.util.GrStr;

/**
 * LMアプリ用会員ページ － 予約一覧画面
 *
 */
public class Hmml02500Page extends Hmml00500Page{

	/**
	 * 予約 年
	 */
	@PageScope
	public String rsvYy;						// Teedaが使用する変数

	/**
	 * 直接開く予約の店舗コード
	 */
	@PageScope
	public Integer openOfficeCd;
	/**
	 * 直接開く予約の端末ID
	 */
	@PageScope
	public String openTermId;
	/**
	 * 直接開く予約の予約コード
	 */
	@PageScope
	public Long openReservationCd;

	/**
	 * 直接開くフラグ
	 */
	@SubapplicationScope
	public boolean openFlag;

	/**
	 * 画面ロジック
	 */
	public transient Hmml02500Logic hmml02500Logic;

	/**
	 * @return
	 * @throws Exception
	 */
	@Override
	public Class<? extends HmmlPage> initialize() {

		if(this.sKokyakuCd == null){
			this.sKokyakuCd = (Integer)this.session.getAttribute(SESSION_KOKYAKU_CD_NAME);
		}
		if(this.sCompanyCd == null){
			this.sCompanyCd = (Integer)this.session.getAttribute(SESSION_COMPANY_CD_NAME);
		}

		if(sortType==null){
			this.sortType = HmConst.SORT_RESERVATION_START_TIME_DESC;
		}

		super.initialize();
		// 全件数取得
		 this.allDataCnt = this.reservationDataItems.size();

		this.openFlag = false;
		if(this.openOfficeCd != null && this.openTermId != null && this.openReservationCd != null){
			for(ReservationDto res : this.reservationItems){
				if(this.openOfficeCd.equals(res.getOfficeCd())
						&& this.openTermId.equals(res.getTermId())
						&& this.openReservationCd.equals(res.getReservationCd())){
					this.reservationDataIndex = this.reservationItems.indexOf(res);
					this.openFlag = true;
					break;
				}
			}
		}
		if(this.openFlag){
			return Hmml02501Page.class;
		}else{
			this.openOfficeCd = null;
			this.openTermId = null;
			this.openReservationCd = null;
		}

		 return null;

	}

	/**
	 * 描画前メソッド
	 * @return Class
	 * @throws IOException
	 */
	@Override
	public Class<? extends HmmlPage> prerender() throws IOException{

		//必要項目の設定等を行う
		this.lmappSetSessionStatus(true, hmml02500Logic);
		super.prerender();

		return null;
	}

	/**
	 * 自画面内ページ遷移
	 *
	 * @return
	 */
	public Class<? extends HmmlPage> doMoveSelfPage() {
		return Hmml02500Page.class;
	}

	/**
	 * 予約確認画面へ
	 * @return Class
	 */
	public Class<? extends HmmlPage> doHmml02501() {
		return Hmml02501Page.class;
	}

	/**
	 * 「詳細へ」のJavaScript取得
	 *
	 * @return JavaScript文字列
	 */
	public String getDoHmml02501LinkOnclick(){
		return "linkSubmit('includeChildBody:hmml02500Form:reservationDataItems:" + this.reservationDataIndex + ":doHmml02501');";
	}

	/**
	 * 戻る処理
	 * @return Class
	 */
	public Class<? extends HmmlPage> doPrevious() {

		if(this.sOfficeCd != null){
			return Hmml02004Page.class;
		} else {
			return Hmml02003Page.class;
		}
	}

	/**
	 * ソート切り替えフラグ
	 * @return
	 */
	public boolean isReservationTimeSort() {
		if(HmConst.SORT_RESERVATION_START_TIME_DESC.equals(sortType)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * LMアプリ用のレイアウトHTML指定
	 * @return String
	 */
	public String getLayout() {
		return HmConst.HMML_APP_LAYOUT_HTML;
	}

	/**
	 * 店舗画像の有無
	 *
	 * @return
	 */
	public boolean isExistssyoukaiEyeCatchingImg() {
		return !GrStr.isBlank(this.reservationDataItems.get(this.reservationDataIndex).getSyoukaiEyeCatchingImgUrl());
	}

	/**
	 * 店舗画像
	 *
	 * @return
	 */
	public String getsyoukaiEyeCatchingImgSrc() {
		return this.reservationDataItems.get(this.reservationDataIndex).getSyoukaiEyeCatchingImgUrl();
	}

	/**
	 * 戻り先がホーム画面か？（マルチログイン対応後）
	 * @return
	 */
	public boolean isPreviousHome() {
		return this.isLmappMultiLogin() && this.openFlag;
	}

}
