/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SeatCountDto;
import jp.co.groony.util.GrDate;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 座席設定
 * @author shimajiri
 */
public class Hmma09032Page extends Hmma090Page{

	/**
	 * 画面ロジック
	 */
	public Hmma09032Logic hmma09032Logic;
	/**
	 * 追加切り替え日付
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	@Required(target="doInsert" )
	public Timestamp scOpenDateIns;

	/**
	 * 追加座席数
	 */
	@PageScope
	@Required(target="doInsert" )
	public Integer scSeatCountIns;

	/**
	 * 追加予約可能席数
	 */
	@PageScope
	@Required(target="doInsert" )
	public Integer scNotNominateCapacityIns;

	/**
	 * 座席数インデックス
	 */
	@PageScope
	public Integer seatCountIndex;

	/**
	 * 座席数リスト
	 */
	@PageScope
	public List<SeatCountDto> seatCountItems;

	/**
	 * 切り替え日付
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	@Required(target="doUpdate")
	public Timestamp scOpenDate;

	/**
	 * 座席数
	 */
	@PageScope
	@Required(target="doUpdate")
	public Integer scSeatCount;

	/**
	 * 予約可能席数
	 */
	@PageScope
	@Required(target="doUpdate")
	public Integer scNotNominateCapacity;

	/**
	 * 画面タイトル
	 */
	@PageScope
	public String titleValue;

//	/**
//	 * 座席数DAO
//	 */
//	@PageScope
//	public SeatCountDao seatCountDao;
//
//	/**
//	 * 選択店舗（オフィスコード）（営業設定からの引き継ぎ用）
//	 */
//	@SubapplicationScope
//	public Integer selectOffice;
//
//	/**
//	 * 店舗リスト
//	 */
//	@PageScope
//	public List<FormListDto> officeItems;
//
//	/**
//	 * 追加店舗
//	 */
//	@PageScope
//	@Required(target="doInsert,doHmma09030")
//	public Integer office;
//
//	/**
//	 * オフィスフラグ（ture：１店舗のみ、false：一覧）
//	 */
//	@PageScope
//	public boolean officeFlg;
//
//	/**
//	 *
//	 */
//	@PageScope
//	public String officeName;
//
//	/**
//	 * 検索条件をリスト内から選択した事を示すフラグ
//	 */
//	@PageScope
//	public boolean listSelected;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 編集権限有無
	 */
	@PageScope
	public boolean lMServiceFuncEdit;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma09032";

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class<?> initialize() throws Exception{
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
/*
		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
*/

		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		//所属店舗グループ設定
		this.syozokuTenpoGroupName =
			this.hmma09032Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		//店舗グループセット
		this.initTenpoGroup(false);

		// 単独店舗グループ（選択店舗がある場合、その店舗を選択状態にする）
		if(this.selectOffice != null){
			this.schTenpoGroup = this.tenpoGroupLogic.tenpoGroupNo(this.selectOffice,this.getHansokuUserDto().getCompanyCd()).toString();
		}

		//有効機能の取得
		if (appFunctionCds == null) {
			appFunctionCds = hmma09032Logic.getAppFunctionCdArray(this.getHansokuUserDto().getCompanyCd());
		}

    	//LM設定の権限
    	this.hmma09032Logic.setLMServiceFunc(this, this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd());

    	//編集権限有無
    	this.lMServiceFuncEdit = this.hmma09032Logic.isLMServiceFunc(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd(),
    			"29", "8");

    	// 画面タイトルを変更
    	this.titleValue = (this.lmSetting) ? "LiveMembers 座席数設定" : "マスタメンテTOP > 座席数設定";

		return null;
	}
	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		if(this.isTenpo()){

			//選択中の単独店舗グループコードから店舗コード取得
			Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

			this.seatCountItems = this.hmma09032Logic.selectByCompanyCd(this.getHansokuUserDto().getCompanyCd(),officeCd);

//			this.office = officeCd;

//			if(this.getHansokuUserDto().getTenpoGroupNo() != null){
////			this.officeName = this.hmma09032Logic.officeDao.selectById(this.selectOffice).getOfName();
//				this.officeFlg = true;
////			this.officeItems = this.hmma09032Logic.getOfficeFormList(this.getHansokuUserDto().getTenpoGroupNo());
////			this.office = this.hmma09032Logic.officeDao.selectById(this.selectOffice).getOfficeCd();
//
//				if(this.selectOffice == null) this.selectOffice = this.office;
//				this.seatCountItems = this.hmma09032Logic.selectByCompanyCd(this.getHansokuUserDto().getCompanyCd(),this.selectOffice);
//			}else{
//				this.officeFlg = false;
//			}
			this.scOpenDateIns = GrDate.getSysTimestamp();

			//選択店舗グループ名取得
			this.selectTenpoGroupName =
				this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();

//			//表示件数リスト選択時処理
//			if( true == this.listSelected ){
//				this.hikakuSet();
//			}
//			this.listSelected = false;
		}


		//権限設定
		//this.setAuthority();

		return null;
	}

//
//	/**
//	 * 比較日付をセット
//	 */
//	private void hikakuSet(){
//
//		//選択店舗グループ名取得
//		if( !GrStr.isBlank(this.schTenpoGroup) )
//			this.selectTenpoGroupName =
//				this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();
//	}
//

	/**
	 * 削除ボタン
	 * @return
	 */
	public Class<?> doDelete() {
		this.hmma09032Logic.delSeat(this);
		this.seatCountItems = this.hmma09032Logic.selectByCompanyCd(this.getHansokuUserDto().getCompanyCd(),this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup)));
		return null;
	}
	/**
	 * 追加ボタン
	 * @return
	 * @throws Exception
	 */
	public Class<?> doInsert() throws Exception{

		//[座席数] < [指名無し枠数]エラー
		if(this.scSeatCountIns < this.scNotNominateCapacityIns){
			throw new SRuntimeException("Eapp1922");
		}

		this.hmma09032Logic.insSeat(this);
		this.seatCountItems = this.hmma09032Logic.selectByCompanyCd(this.getHansokuUserDto().getCompanyCd(),this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup)));
		return null;
	}

	/**
	 * 更新ボタン
	 * @return
	 * @throws Exception
	 */
	public Class<?> doUpdate() throws Exception{

		//重複チェック
		List<Date> dateList = new ArrayList<Date>();
		for(SeatCountDto seatCount : this.seatCountItems){
			//[座席数] < [指名無し枠数]エラー
			if(seatCount.getScSeatCount() < seatCount.getScNotNominateCapacity()){
				String[] olist = new String[1];
				olist[0] = GrDate.dateToStr(seatCount.getScOpenDate(), HmConst.FORMAT_YYYYMMDD);
				throw new SRuntimeException("Eapp1923", olist);
			}
			for(Date date : dateList){
				if(seatCount.getScOpenDate().equals(date)){
					//重複エラー
					throw new SRuntimeException("Wapp1905");
				}
			}
			dateList.add(seatCount.getScOpenDate());
		}

		List<SeatCountDto> tempSeatCountItems = this.hmma09032Logic.selectByCompanyCd(this.getHansokuUserDto().getCompanyCd(),this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup)));

		//変更されている場合のみ更新
		for(SeatCountDto seatCount : this.seatCountItems){
			//同一エントリを検索する
			for(SeatCountDto tempSeatCount : tempSeatCountItems){
				if(	seatCount.getScSeatCountCd().equals(tempSeatCount.getScSeatCountCd()) ){
					//変更されている場合更新する
					if(!(seatCount.getCompanyCd().equals(tempSeatCount.getCompanyCd()) &&
						seatCount.getOfficeCd().equals(tempSeatCount.getOfficeCd()) &&
						seatCount.getScOpenDate().equals(tempSeatCount.getScOpenDate()) &&
						seatCount.getScSeatCount().equals(tempSeatCount.getScSeatCount()) &&
						seatCount.getScNotNominateCapacity().equals(tempSeatCount.getScNotNominateCapacity()) &&
						seatCount.getRegUser().equals(tempSeatCount.getRegUser()) &&
						seatCount.getRegDate().equals(tempSeatCount.getRegDate()) &&
						seatCount.getUpdUser().equals(tempSeatCount.getUpdUser()) &&
						seatCount.getTimestamp().equals(tempSeatCount.getTimestamp()) ))
					{
						//更新
						this.hmma09032Logic.updSeat(seatCount,this);
					}
					break;
				}
			}
		}

		this.seatCountItems = this.hmma09032Logic.selectByCompanyCd(this.getHansokuUserDto().getCompanyCd(),this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup)));
		return null;
	}
	/**
	 * 選択店舗変更
	 * @return
	 */
	public Class<?> doChangeOffice(){
		this.seatCountItems = this.hmma09032Logic.selectByCompanyCd(this.getHansokuUserDto().getCompanyCd(),this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup)));
		return null;
	}
	/*-----------------------------------------------*/
	/*-画面遷移										-*/
	/*-----------------------------------------------*/
	/**
	 * マスタメンテTOPに戻る
	 * @return
	 */
	public Class<?> doHmma09000() {
		return Hmma09000Page.class;
	}

	/**
	 * 客席設定
	 * @author shimajiri;2010/07/27
	 * @return
	 */
	public Class<?> doHmma09031() {
		return Hmma09031Page.class;
	}

	/**
	 * RF値設定
	 * @author shimajiri;2010/07/27
	 * @return
	 */
	public Class<?> doHmma09032() {
		return Hmma09032Page.class;
	}

	/**
	 * 営業設定
	 * @author shimajiri;2010/07/27
	 * @return
	 */
	public Class<?> doHmma09033() {
		return Hmma09033Page.class;
	}

	/**
	 * 天候設定
	 * @author shimajiri;2010/07/27
	 * @return
	 */
	public Class<?> doHmma09035() {
		return Hmma09035Page.class;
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
	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/


	/**
	 * Itemsの更新ボタンのonclickイベント
	 * @author fukuie;2010/07/28
	 * @return
	 */
	public String getseatCountUpdLinkOnclick(){
		return "linkSeatCountUpdRow('"+ this.seatCountIndex +"');";
	}

	/**
	 * Itemsの削除ボタンのonclickイベント
	 * @author fukuie;2010/07/28
	 * @return
	 */
	public String getseatCountDelLinkOnclick(){
		return "linkSeatCountDelRow('"+ this.seatCountIndex +"');";
	}

	/**
	 *
	 */
	public String getSeatCountrowStyleClass(){

		return (this.seatCountIndex +1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : "" ;

	}

}
