/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.PosSystemManageDto;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 予約チャート画面設定
 * @author ikemoto
 */
public class Hmma090B8Page extends Hmma090Page{

	/**
	 * 画面ロジック
	 */
	public Hmma090B8Logic hmma090B8Logic;

	/**
	 * 予約表の表示形式 0:通常VIEW/ 1:商品部門別VIEW/ 2:スタッフ別VIEW
	 */
	@PageScope
	@Required(target="doUpdate" )
	public String reservationViewKbn;

	/**
	 * 予約表の表示比率区分
	 */
	@PageScope
	@Required(target="doUpdate" )
	public String reserveViewRatioKbn;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() throws Exception{
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		//所属店舗グループ設定
		this.syozokuTenpoGroupName =
			this.hmma090B8Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		//店舗グループセット
		this.initTenpoGroup(false);

		// 単独店舗グループ（選択店舗がある場合、その店舗を選択状態にする）
		if(this.selectOffice != null){
			this.schTenpoGroup = this.tenpoGroupLogic.tenpoGroupNo(this.selectOffice,this.getHansokuUserDto().getCompanyCd()).toString();
		}

		return null;
	}
	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		if(this.isTenpo()){

			//選択店舗グループ名取得
			this.selectTenpoGroupName =
				this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();

			//選択中の単独店舗グループコードから店舗コード取得
			Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

			this.initVal(this.getHansokuUserDto().getCompanyCd(), officeCd);
		}

		return null;
	}

	/**
	 * 画面の値を設定
	 *
	 * @param companyCd
	 * @param officeCd
	 */
	private void initVal(Integer companyCd, Integer officeCd) {

		PosSystemManageDto posSystemManageDto = this.hmma090B8Logic.selectPosSystemManageDto(companyCd, officeCd);

		//予約表の表示形式
		if (posSystemManageDto == null) {
			this.reservationViewKbn = "0";
		} else if (posSystemManageDto.getReservationViewKbn() == null) {
			this.reservationViewKbn = "0";
		} else {
			this.reservationViewKbn = posSystemManageDto.getReservationViewKbn();
		}

		//予約表の表示比率区分
		if (posSystemManageDto == null) {
			this.reserveViewRatioKbn = "0";
		} else {
			if (posSystemManageDto.getReserveViewRatio() == 0) {
				this.reserveViewRatioKbn = "0";
			} else {
				this.reserveViewRatioKbn = "1";
			}
		}

	}

	/**
	 * 設定するボタン
	 * @return
	 * @throws Exception
	 */
	public Class doUpdate() throws Exception{

		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		PosSystemManageDto posSystemManageDto = this.hmma090B8Logic.selectPosSystemManageDto(this.getHansokuUserDto().getCompanyCd(), officeCd);
		if (posSystemManageDto == null) {
			this.hmma090B8Logic.insert(this.getHansokuUserDto().getCompanyCd(), officeCd, this.reservationViewKbn, this.reserveViewRatioKbn, this.getHansokuUserDto().getHaUserId());
		} else {
			this.hmma090B8Logic.update(posSystemManageDto, this.reservationViewKbn, this.reserveViewRatioKbn, this.getHansokuUserDto().getHaUserId());
		}

		FacesMessageUtil.addInfoMessage("Iapp000b");

		return null;
	}

	/**
	 * 選択店舗変更
	 * @return
	 */
	public Class doChangeOffice(){

		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		this.initVal(this.getHansokuUserDto().getCompanyCd(), officeCd);

		return null;
	}
	/*-----------------------------------------------*/
	/*-画面遷移										-*/
	/*-----------------------------------------------*/
	/**
	 * マスタメンテTOPに戻る
	 * @return
	 */
	public Class doHmma09000() {
		return Hmma09000Page.class;
	}

	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 店舗切り替えボタン表示可否
	 * @return 単独店舗権限以外表示
	 */
	public boolean getTenpoGroup(){

		if( !HmConst.TENPO_GROUP_KBN_ONE.equals(this.kengenTenpoGroupKbn) ){
			//表示
			return true;
		}else{
			//非表示
			return false;
		}

	}

}
