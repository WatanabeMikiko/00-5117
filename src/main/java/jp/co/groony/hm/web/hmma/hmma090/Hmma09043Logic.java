/**
 *
 */

package jp.co.groony.hm.web.hmma.hmma090;
import java.util.List;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.PosSystemManageDto;
import jp.co.groony.hm.dto.TenpoGroupMappingDto;
import jp.co.groony.util.GrDate;

/**
 * ポイントメンテナンス　ロジック
 * @author T.Anzawa
 *
 */
public class Hmma09043Logic extends Hmma090Logic {

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/*----------------------------------*/
	/* エラーメッセージの種類を判断する */
	/*----------------------------------*/


	/**
	 * ポイント有効期限のエラーメッセージの表示
	 *
	 */
	public int isCanEditPp(Hmma09043Page page) {

		if(page.psmPointActive && page.systemHakoukigen.equals(1)){
			if (page.psmPointUseTermFrom == null & page.psmPointUseTermTo != null){
				return 1;
			}

			if(	page.psmPointUseTermTo == null & page.psmPointUseTermFrom != null) {
				return 2;
			}
			if(page.psmPointUseTermFrom == null & page.psmPointUseTermTo == null){
				return 3;
			}
		}

		return 0;
	}

	/**
	 * ポイント付与単価チェック
	 *
	 * @param page
	 * @return
	 */
	public int isCanEditParcentPrice(Hmma09043Page page) {

		int ret = 0;

		if(page.psmPointActive) {
			if(page.psmPointDenominationFlag) {
				//金種別
				//現金を対象に含める
				if(page.psmPointCashKbn) {
					//現金の付与単価をチェック
					ret = this.checkParcentPrice(page.psmPointCreateKbn, page.psmPointCreateCashPrice);
					if(ret != 0)return ret;
				}
				//クレジットを対象に含める
				if(page.psmPointCreditKbn) {
					//クレジットの付与単価をチェック
					ret = this.checkParcentPrice(page.psmPointCreateKbn, page.psmPointCreateCreditPrice);
					if(ret != 0)return ret;
				}
				//商品券を対象に含める
				if(page.psmPointTicketKbn) {
					//商品券の付与単価をチェック
					ret = this.checkParcentPrice(page.psmPointCreateKbn, page.psmPointCreateTicketPrice);
					if(ret != 0)return ret;
				}
				//ポイントを対象に含める
				if(page.psmPointPointKbn) {
					//ポイントの付与単価をチェック
					ret = this.checkParcentPrice(page.psmPointCreateKbn, page.psmPointCreatePointPrice);
					if(ret != 0)return ret;
				}
				//売掛金を対象に含める
				if(page.psmPointReceivableKbn) {
					//売掛金の付与単価をチェック
					ret = this.checkParcentPrice(page.psmPointCreateKbn, page.psmPointCreateReceivablePrice);
					if(ret != 0)return ret;
				}
			}else {
				//金種共通
				//全金種対象に含めない場合
				if(!page.psmPointCashKbn
						&& !page.psmPointCreditKbn
						&& !page.psmPointTicketKbn
						&& !page.psmPointPointKbn
						&& !page.psmPointReceivableKbn) {
					//ポイント付与基準を付与率にする
					page.psmPointCreateKbn = HmConst.POINT_CREATE_PERCENT;
					//付与率を0%にする
					page.psmPointCreatePrice = 0;
				}
				//共通用の付与単価をチェック
				ret = this.checkParcentPrice(page.psmPointCreateKbn, page.psmPointCreatePrice);
				if(ret != 0)return ret;
			}
		}

		return 0;
	}

	/**
	 * ポイント付与単価数値チェック
	 * @param psmPointCreateKbn
	 * @param value
	 * @return
	 */
	private int checkParcentPrice(String psmPointCreateKbn, Integer value) {
		//「ポイント付与基準」が「付与率」の場合
		if(psmPointCreateKbn.equals(HmConst.POINT_CREATE_PERCENT)){
			//「ポイント付与単価」が0～100以外
			if(100 < value || 0 > value){
				return 1;
			}
		//「ポイント付与基準」が「基準金額」の場合
		}else if(psmPointCreateKbn.equals(HmConst.POINT_CREATE_PRICE)){
			//「ポイント付与単価」が1以下
			if(1 > value){
				return 2;
			}
		}
		return 0;
	}

	/**
	 * 来店ポイントチェック
	 *
	 * @param psmPointVisit 来店ポイント
	 * @return 0:正常、1:
	 */
	public int isCanEditPsmPointVisit(Integer psmPointVisit) {
		if ( psmPointVisit < 0 ) return 1;
		return 0;
	}

	/**
	 * 店舗TBL Dao
	 */
	public OfficeDao officeDao;

	/**
	 * ポイントシステムをselectし、Listで受け取る
	 */
	public List<PosSystemManageDto> select(Integer companyCd,Integer officeCd){

		return this.posSystemManageDao.selectByCoOfIdList(companyCd,officeCd);
	}

	/**
	 * ポイントシステムをselect
	 */
	public PosSystemManageDto selectOffice(Integer companyCd,Integer officeCd){

		return this.posSystemManageDao.selectByCoOfId(companyCd,officeCd);
	}

	/**
	 * ポイントマスタ
	 */
	public int updPointMast(final Hmma09043Page page){

		// 所属店舗グループから店舗リスト作成
		Integer tenpoGroupNo = page.getHansokuUserDto().getTenpoGroupNo();
		List<TenpoGroupMappingDto> tenpoGroupMappingList = this.tenpoGroupMappingDao.selectByTenpoGroupNo(tenpoGroupNo);

		PosSystemManageDto psmDto = new PosSystemManageDto();

		//テーブルに更新
		int cnt=0;

		if(page.allSetSW == true){

			for(TenpoGroupMappingDto tenpoGroupMappingDto : tenpoGroupMappingList){
				Integer officeCd = tenpoGroupMappingDto.getOfficeCd();

				psmDto = selectOffice(page.getHansokuUserDto().getCompanyCd(), officeCd);

				boolean insertFlag = false;
				if(psmDto == null){
					insertFlag = true;
					psmDto = new PosSystemManageDto();
				}

				/*------------*/
				/* データ設定 */
				/*------------*/
				psmDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
				//ポイントシステム有効切り替え
				psmDto.setPsmPointActive(page.psmPointActive);
				if(page.systemHakoukigen.equals(1)){
					//ポイントシステム有効期限（開始年月日）
					psmDto.setPsmPointUseTermFrom(page.psmPointUseTermFrom);
					//ポイントシステム有効期限（終了年月日）
					psmDto.setPsmPointUseTermTo(page.psmPointUseTermTo);
				}else{
					//ポイントシステム有効期限（開始年月日）
					psmDto.setPsmPointUseTermFrom(null);
					//ポイントシステム有効期限（終了年月日）
					psmDto.setPsmPointUseTermTo(null);
				}
				//来店ポイント
				psmDto.setPsmPointVisit(page.psmPointVisit);
				//消費税の扱い
				psmDto.setPsmPointConsumptionTaxKbn(page.psmPointConsumptionTaxKbn);
				//ポイント付与基準
				psmDto.setPsmPointCreateKbn(page.psmPointCreateKbn);
				//ポイント付与単価
				if(!page.psmPointDenominationFlag) {
					if(page.psmPointCreateKbn.equals(HmConst.POINT_CREATE_PRICE)){
						psmDto.setPsmPointCreatePrice(page.psmPointCreatePrice);
						psmDto.setPsmPointCreatePercent(null);
					}else{
						psmDto.setPsmPointCreatePrice(null);
						psmDto.setPsmPointCreatePercent(page.psmPointCreatePrice);
					}
				}else {
					psmDto.setPsmPointCreatePrice(null);
					psmDto.setPsmPointCreatePercent(null);
				}
				//ポイント付与区分[現金]
				psmDto.setPsmPointCashKbn(page.psmPointCashKbn);
				//ポイント付与区分[クレジット]
				psmDto.setPsmPointCreditKbn(page.psmPointCreditKbn);
				//ポイント付与区分[金券]
				psmDto.setPsmPointTicketKbn(page.psmPointTicketKbn);
				//ポイント付与区分[ポイント]
				psmDto.setPsmPointPointKbn(page.psmPointPointKbn);
				//ポイント付与区分[売掛金]
				psmDto.setPsmPointReceivableKbn(page.psmPointReceivableKbn);
				//ポイント付与区分[割引]
				psmDto.setPsmPointDiscountKbn(page.psmPointDiscountKbn);
				//ポイント付与区分[クーポン]
				psmDto.setPsmPointCouponKbn(page.psmPointCouponKbn);
				//ポイント対象除外[特定クーポン]
				psmDto.setPsmPointSpecialDiscountKbn(page.psmPointSpecialDiscountKbn);
				//ポイント対象除外[割引券]
				psmDto.setPsmPointDiscountTicketKbn(page.psmPointDiscountTicketKbn);
				//ポイント対象所が[マイレージ]
				psmDto.setPsmPointKmKbn(page.psmPointKmKbn);

				//ポイント有効対象（商品単位 OR 会計金額）
				psmDto.setPsmPointTarget(page.psmPointTarget);
				//オフィスコードを設定
				psmDto.setOfficeCd(officeCd);

				//ポイント金種別設定フラグ
				psmDto.setPsmPointDenominationFlag(page.psmPointDenominationFlag);
				//金種別ポイント付与単価[現金]
				if(page.psmPointDenominationFlag && page.psmPointCashKbn) {
					if(page.psmPointCreateKbn.equals(HmConst.POINT_CREATE_PRICE)){
						psmDto.setPsmPointCreateCashPrice(page.psmPointCreateCashPrice);
						psmDto.setPsmPointCreateCashPercent(null);
					}else {
						psmDto.setPsmPointCreateCashPrice(null);
						psmDto.setPsmPointCreateCashPercent(page.psmPointCreateCashPrice);
					}
				}else {
					psmDto.setPsmPointCreateCashPrice(null);
					psmDto.setPsmPointCreateCashPercent(null);
				}
				//金種別ポイント付与単価[クレジット]
				if(page.psmPointDenominationFlag && page.psmPointCreditKbn) {
					if(page.psmPointCreateKbn.equals(HmConst.POINT_CREATE_PRICE)){
						psmDto.setPsmPointCreateCreditPrice(page.psmPointCreateCreditPrice);
						psmDto.setPsmPointCreateCreditPercent(null);
					}else {
						psmDto.setPsmPointCreateCreditPrice(null);
						psmDto.setPsmPointCreateCreditPercent(page.psmPointCreateCreditPrice);
					}
				}else {
					psmDto.setPsmPointCreateCreditPrice(null);
					psmDto.setPsmPointCreateCreditPercent(null);
				}
				//金種別ポイント付与単価[商品券]
				if(page.psmPointDenominationFlag && page.psmPointTicketKbn) {
					if(page.psmPointCreateKbn.equals(HmConst.POINT_CREATE_PRICE)){
						psmDto.setPsmPointCreateTicketPrice(page.psmPointCreateTicketPrice);
						psmDto.setPsmPointCreateTicketPercent(null);
					}else {
						psmDto.setPsmPointCreateTicketPrice(null);
						psmDto.setPsmPointCreateTicketPercent(page.psmPointCreateTicketPrice);
					}
				}else {
					psmDto.setPsmPointCreateTicketPrice(null);
					psmDto.setPsmPointCreateTicketPercent(null);
				}
				//金種別ポイント付与単価[ポイント]
				if(page.psmPointDenominationFlag && page.psmPointPointKbn) {
					if(page.psmPointCreateKbn.equals(HmConst.POINT_CREATE_PRICE)){
						psmDto.setPsmPointCreatePointPrice(page.psmPointCreatePointPrice);
						psmDto.setPsmPointCreatePointPercent(null);
					}else {
						psmDto.setPsmPointCreatePointPrice(null);
						psmDto.setPsmPointCreatePointPercent(page.psmPointCreatePointPrice);
					}
				}else {
					psmDto.setPsmPointCreatePointPrice(null);
					psmDto.setPsmPointCreatePointPercent(null);
				}
				//金種別ポイント付与単価[売掛金]
				if(page.psmPointDenominationFlag && page.psmPointReceivableKbn) {
					if(page.psmPointCreateKbn.equals(HmConst.POINT_CREATE_PRICE)){
						psmDto.setPsmPointCreateReceivablePrice(page.psmPointCreateReceivablePrice);
						psmDto.setPsmPointCreateReceivablePercent(null);
					}else {
						psmDto.setPsmPointCreateReceivablePrice(null);
						psmDto.setPsmPointCreateReceivablePercent(page.psmPointCreateReceivablePrice);
					}
				}else {
					psmDto.setPsmPointCreateReceivablePrice(null);
					psmDto.setPsmPointCreateReceivablePercent(null);
				}

				if(!page.customizeESALON) {
					//付加ポイントボタン表示
					psmDto.setPsmAddPointBtnViewFlag(page.psmAddPointBtnViewFlag);
				}

				if(insertFlag){
					//システム情報
					psmDto.setSysInfo(
							page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp(), page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp());

					try{
						cnt=this.posSystemManageDao.insert(psmDto);
					}catch(NotSingleRowUpdatedRuntimeException e){
						throw new SRuntimeException("Wapp0001");
					}
				}else{
					//システム情報
					psmDto.setUpdUser(page.getHansokuUserDto().getHaUserId());


					//更新
					try{
						cnt=this.posSystemManageDao.update(psmDto);
					}catch (NotSingleRowUpdatedRuntimeException e){
						//排他エラー
						throw new SRuntimeException("Wapp0001");
					}

				}

			}
		}else{
			psmDto = page.psmDto;
			boolean insertFlag = false;
			if(psmDto == null){
				insertFlag = true;
				psmDto = new PosSystemManageDto();
			}

			/*------------*/
			/* データ設定 */
			/*------------*/
			psmDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
			//ポイントシステム有効切り替え
			psmDto.setPsmPointActive(page.psmPointActive);
			if(page.systemHakoukigen.equals(1)){
				//ポイントシステム有効期限（開始年月日）
				psmDto.setPsmPointUseTermFrom(page.psmPointUseTermFrom);
				//ポイントシステム有効期限（終了年月日）
				psmDto.setPsmPointUseTermTo(page.psmPointUseTermTo);
			}else{
				//ポイントシステム有効期限（開始年月日）
				psmDto.setPsmPointUseTermFrom(null);
				//ポイントシステム有効期限（終了年月日）
				psmDto.setPsmPointUseTermTo(null);
			}
			//来店ポイント
			psmDto.setPsmPointVisit(page.psmPointVisit);
			//消費税の扱い
			psmDto.setPsmPointConsumptionTaxKbn(page.psmPointConsumptionTaxKbn);
			//ポイント付与基準
			psmDto.setPsmPointCreateKbn(page.psmPointCreateKbn);
			//ポイント付与単価
			if(!page.psmPointDenominationFlag) {
				if(page.psmPointCreateKbn.equals(HmConst.POINT_CREATE_PRICE)){
					psmDto.setPsmPointCreatePrice(page.psmPointCreatePrice);
					psmDto.setPsmPointCreatePercent(null);
				}else{
					psmDto.setPsmPointCreatePrice(null);
					psmDto.setPsmPointCreatePercent(page.psmPointCreatePrice);
				}
			}else {
				psmDto.setPsmPointCreatePrice(null);
				psmDto.setPsmPointCreatePercent(null);
			}
			//ポイント付与区分[現金]
			psmDto.setPsmPointCashKbn(page.psmPointCashKbn);
			//ポイント付与区分[クレジット]
			psmDto.setPsmPointCreditKbn(page.psmPointCreditKbn);
			//ポイント付与区分[金券]
			psmDto.setPsmPointTicketKbn(page.psmPointTicketKbn);
			//ポイント付与区分[ポイント]
			psmDto.setPsmPointPointKbn(page.psmPointPointKbn);
			//ポイント付与区分[売掛金]
			psmDto.setPsmPointReceivableKbn(page.psmPointReceivableKbn);
			//ポイント付与区分[割引]
			psmDto.setPsmPointDiscountKbn(page.psmPointDiscountKbn);
			//ポイント付与区分[クーポン]
			psmDto.setPsmPointCouponKbn(page.psmPointCouponKbn);
			//ポイント対象除外[特定クーポン]
			psmDto.setPsmPointSpecialDiscountKbn(page.psmPointSpecialDiscountKbn);
			//ポイント対象除外[割引券]
			psmDto.setPsmPointDiscountTicketKbn(page.psmPointDiscountTicketKbn);
			//ポイント対象所が[マイレージ]
			psmDto.setPsmPointKmKbn(page.psmPointKmKbn);

			//ポイント有効対象（商品単位 OR 会計金額）
			psmDto.setPsmPointTarget(page.psmPointTarget);
			//オフィスコードを設定
			psmDto.setOfficeCd(page.officeCd);

			//ポイント金種別設定フラグ
			psmDto.setPsmPointDenominationFlag(page.psmPointDenominationFlag);
			//金種別ポイント付与単価[現金]
			if(page.psmPointDenominationFlag && page.psmPointCashKbn) {
				if(page.psmPointCreateKbn.equals(HmConst.POINT_CREATE_PRICE)){
					psmDto.setPsmPointCreateCashPrice(page.psmPointCreateCashPrice);
					psmDto.setPsmPointCreateCashPercent(null);
				}else {
					psmDto.setPsmPointCreateCashPrice(null);
					psmDto.setPsmPointCreateCashPercent(page.psmPointCreateCashPrice);
				}
			}else {
				psmDto.setPsmPointCreateCashPrice(null);
				psmDto.setPsmPointCreateCashPercent(null);
			}
			//金種別ポイント付与単価[クレジット]
			if(page.psmPointDenominationFlag && page.psmPointCreditKbn) {
				if(page.psmPointCreateKbn.equals(HmConst.POINT_CREATE_PRICE)){
					psmDto.setPsmPointCreateCreditPrice(page.psmPointCreateCreditPrice);
					psmDto.setPsmPointCreateCreditPercent(null);
				}else {
					psmDto.setPsmPointCreateCreditPrice(null);
					psmDto.setPsmPointCreateCreditPercent(page.psmPointCreateCreditPrice);
				}
			}else {
				psmDto.setPsmPointCreateCreditPrice(null);
				psmDto.setPsmPointCreateCreditPercent(null);
			}
			//金種別ポイント付与単価[商品券]
			if(page.psmPointDenominationFlag && page.psmPointTicketKbn) {
				if(page.psmPointCreateKbn.equals(HmConst.POINT_CREATE_PRICE)){
					psmDto.setPsmPointCreateTicketPrice(page.psmPointCreateTicketPrice);
					psmDto.setPsmPointCreateTicketPercent(null);
				}else {
					psmDto.setPsmPointCreateTicketPrice(null);
					psmDto.setPsmPointCreateTicketPercent(page.psmPointCreateTicketPrice);
				}
			}else {
				psmDto.setPsmPointCreateTicketPrice(null);
				psmDto.setPsmPointCreateTicketPercent(null);
			}
			//金種別ポイント付与単価[ポイント]
			if(page.psmPointDenominationFlag && page.psmPointPointKbn) {
				if(page.psmPointCreateKbn.equals(HmConst.POINT_CREATE_PRICE)){
					psmDto.setPsmPointCreatePointPrice(page.psmPointCreatePointPrice);
					psmDto.setPsmPointCreatePointPercent(null);
				}else {
					psmDto.setPsmPointCreatePointPrice(null);
					psmDto.setPsmPointCreatePointPercent(page.psmPointCreatePointPrice);
				}
			}else {
				psmDto.setPsmPointCreatePointPrice(null);
				psmDto.setPsmPointCreatePointPercent(null);
			}
			//金種別ポイント付与単価[売掛金]
			if(page.psmPointDenominationFlag && page.psmPointReceivableKbn) {
				if(page.psmPointCreateKbn.equals(HmConst.POINT_CREATE_PRICE)){
					psmDto.setPsmPointCreateReceivablePrice(page.psmPointCreateReceivablePrice);
					psmDto.setPsmPointCreateReceivablePercent(null);
				}else {
					psmDto.setPsmPointCreateReceivablePrice(null);
					psmDto.setPsmPointCreateReceivablePercent(page.psmPointCreateReceivablePrice);
				}
			}else {
				psmDto.setPsmPointCreateReceivablePrice(null);
				psmDto.setPsmPointCreateReceivablePercent(null);
			}

			if(!page.customizeESALON) {
				//付加ポイントボタン表示
				psmDto.setPsmAddPointBtnViewFlag(page.psmAddPointBtnViewFlag);
			}

			if(insertFlag){
				//システム情報
				psmDto.setSysInfo(
						page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp(), page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp());

				cnt=this.posSystemManageDao.insert(psmDto);
			}else{
				//システム情報
				psmDto.setUpdUser(page.getHansokuUserDto().getHaUserId());


				//更新
				try{
					cnt=this.posSystemManageDao.update(psmDto);
				}catch (NotSingleRowUpdatedRuntimeException e){
					//排他エラー
					throw new SRuntimeException("Wapp0001");
				}

			}
		}

		//page.psmDto=null;
		return cnt;
	}

	/**
	 *
	 * @author shimajiri;2010/12/21
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @return
	 */
	public boolean isGoodsGroup(Integer companyCd,Integer officeCd){

		List<GoodsGroupDto> list = this.goodsGroupDao.selectByCoCdOfCd(companyCd, officeCd);
		if(list != null && list.size() > 0){
			return true;
		}
		return false;
	}


}
