/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.faces.context.FacesContext;
import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsWorkDetailsDto;
import jp.co.groony.hm.logic.PublicGoodsCdLogic;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.apache.commons.lang.StringUtils;
import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * 業務商品の編集
 * @author shirokawa
 *
 */
public class Hmma02417Page extends Hmma024Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 同一商品リスト
	 */
	private List<GoodsDto>		goodsSellItems;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 所属店舗グループリスト（業務商品用）
	 */
	@PageScope
	public List<FormListDto> tenpoGroupWorkItems;
	/**
	 * 業務商品グループリスト
	 */
	@PageScope
	public List<FormListDto> goodsGroupWorkItems;
	/**
	 * 仕入先リスト（業務商品用）
	 */
	@PageScope
	public List<FormListDto> gwdSupplierCdItems;
	/**
	 * 同一店販商品リスト：表示は店販画面
	 */
	@PageScope
	public List<FormListDto> sameGoodsSellItems;

	/**
	 * 初期化フラグ
	 */
	@SubapplicationScope
	public boolean blnInitFlg;

	/**
	 * 店舗が変更された際のフラグ
	 */
	@SubapplicationScope
	public boolean blnChangeTenpoFlg;

	/**
	 * 表示用公開商品コード（業務商品用）
	 */
	@PageScope
	public String gwPublicGoodsCdDisp;

	/**
	 * 除外店舗一覧インデックス
	 */
	@PageScope
	public int excludeShopDtoIndex;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 同一業務商品（変更管理用）
	 */
	@SubapplicationScope
	public String oldSameGoodsSellId;

	/**
	 * 店舗一覧
	 */
	@SubapplicationScope
	public List<FormListDto> tenpoDtoItems;

	/**
	 * 選択除外店舗一覧
	 */
	@SubapplicationScope
	public List<FormListDto> selected024B1ExcludeShopDtoItems;

	/**
	 * 除外店舗オフィスコード一覧（更新用）
	 */
	@PageScope
	public List<String> listExcludeOfficeName;

	/**
	 * 業務商品並び替えリスト
	 */
	@SubapplicationScope
	public List<GoodsWorkDetailsDto> goodsWorkDetailsDtoItems;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 選択店舗グループ（業務商品グループの追加画面用）
	 */
	@SubapplicationScope
	public String insTenpoGroup;

	/**
	 * 公開商品コードの商品グループ固定値が設定されていて、
	 * ""またはnullの商品グループ一覧（カンマ区切り）
	 */
	@PageScope
	public String goodsGroupFixedValueNotSetList;

	/**
	 * 商品原価閲覧権限
	 */
	@PageScope
	public boolean authBrowseCost;

	/**
	 * 一括設定フラグ
	 */
	@SubapplicationScope
	public boolean setFlg;
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma02417Logic hmma02417Logic;

	/**
	 * 画面ロジック
	 */
	public transient Hmma02401Logic hmma02401Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma02417";

	/**
	 * 公開会員番号ロジック
	 */
	public transient PublicGoodsCdLogic publicGoodsCdLogic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 初期処理
	 * @return pageクラス
	 * @throws Exception
	 */
	public Class initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		//画面入力パラメータチェック
		if(null == this.goodsWorkDto4Upd) throw new Exception(this.labelHelper.getLabelValue("E0000001"));

		//編集区分の設定
		this.editKbn = 1;	//編集

		//所属店舗グループリストの設定
		this.tenpoGroupWorkItems =
			this.tenpoGroupLogic.getTenpoGroupShortNameLis(
					this.getHansokuUserDto().getCompanyCd(),	//会社コード
					this.getHansokuUserDto().getHaUserId(),		//販促ユーザＩＤ
					true,										//所属権限グループ表示
					true,										//権限内店舗グループ表示
					true);										//権限内単独店舗表示

		//仕入先リストの所得
		this.gwdSupplierCdItems =
			this.hmma02417Logic.getSupplierList(this.getHansokuUserDto().getCompanyCd());

		//画面情報の初期設定
		if(GrStr.isBlank(this.goodsWorkName)){
			if (this.blnInitFlg == false) {
				this.setInitPageInfo();
			}
		}

		// 店舗ごとの設定画面から戻るとＩＤが消える為、DtoがNULLでなければ表示するように変更
		if (this.goodsWorkDto4Upd != null) {
			this.goodsWorkId = this.goodsWorkDto4Upd.getGwGoodsWorkId();
		}

		//業務商品グループリストの設定
		this.goodsGroupWorkItems =
			this.goodsGroupWorkLogic.getFormList(
					this.getHansokuUserDto().getCompanyCd(),
					this.tenpoGroupWork);

		if(GrStr.isBlank(this.goodsGroupWorkSelected)) {
			if (this.goodsGroupWorkItems != null && this.goodsGroupWorkItems.size() > 0) {
				this.goodsGroupWorkSelected = this.goodsGroupWorkItems.get(0).getValue();
			}
		}

		//商品グループ固定値の設定が""またはnullの商品グループ一覧を作成
		this.goodsGroupFixedValueNotSetList = null;
		for(FormListDto flDto : this.goodsGroupWorkItems){
			if(!this.publicGoodsCdLogic.isGoodsGroupFixedValue(this.getHansokuUserDto().getCompanyCd(), flDto.getValue())){
				if(this.goodsGroupFixedValueNotSetList == null){
					this.goodsGroupFixedValueNotSetList = flDto.getValue();
				}else{
					this.goodsGroupFixedValueNotSetList += "," + flDto.getValue();
				}
			}
		}

		FormListDto fldto ;
		//同一商品リストの設定
		ArrayList<FormListDto> formWorkList = new ArrayList<FormListDto>();
		fldto = new FormListDto("なし","0");
		formWorkList.add(fldto);
		this.goodsSellItems = this.hmma02417Logic.selectGoodsSellList(this.getHansokuUserDto().getCompanyCd(), this.goodsWorkDto4Upd.getTenpoGroupNo());
		for(GoodsDto goodsInfo : goodsSellItems) {
			if (0 != goodsInfo.getTenpoGroupNo()) {
				fldto = new FormListDto(goodsInfo.getGdsPublicGoodsCd() + "：" + goodsInfo.getGdsGoodsName(), goodsInfo.getGdsGoodsId());
				formWorkList.add(fldto);
			}
		}
		this.sameGoodsSellItems = formWorkList ;

    	// 除外店舗リスト
		if(GrFile.getFnameFromUrl(this.previousViewId).equals("hmma024B1.html")){
			if (selected024B1ExcludeShopDtoItems != null) {
				//選択された除外店舗リストを受け取る
				excludeBusinessUseShopDtoItems = null;
				excludeBusinessUseShopDtoItems = new ArrayList<FormListDto>();
                for (FormListDto formListDto : selected024B1ExcludeShopDtoItems) {
                	excludeBusinessUseShopDtoItems.add(formListDto);
        		}

                List<String> aryLabelList = new ArrayList<String>();
        		for (FormListDto formListDto : excludeBusinessUseShopDtoItems) {
        			 aryLabelList.add(formListDto.getLabel());
        		}
        		strExcludeBusinessUseShopList = StringUtils.join((String[])aryLabelList.toArray(new String[0]), "／");
        		selected024B1ExcludeShopDtoItems = null;
			}
    		if (!strExcludeBusinessUseShopList.equals(strExcludeBusinessUseShopListHid)) {
    			getSubApplicationListWork();
    			removeSubApplicationListWork();
				strExcludeBusinessUseShopListHid = strExcludeBusinessUseShopList;
			}
    	}

		return null;
	}

	/**
	 * @return
	 * @throws IOException
	 */
	public Class prerender() throws IOException {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		//権限設定
		this.setAuthority();

		//変更前の所属店舗グループを保持
		tenpoGroupWorkHid = tenpoGroupWork;

		return null;
	}

	/**
	 * 編集内容をクリアして初期表示状態に戻す
	 */
	public void doEditClear() throws IOException {

		this.setInitPageInfo();

	}

	/**
	 * 画面情報設定
	 */
	private void setInitPageInfo() {

		GoodsWorkDetailsDto gwdDto = new GoodsWorkDetailsDto();

		//一括設定用に商品明細の最初のレコードの情報を設定
		if (this.goodsWorkDetailsItems != null && this.goodsWorkDetailsItems.size() > 0) {
			gwdDto = this.goodsWorkDetailsItems.get(0);
		}

		//画面表示情報
		this.regDate = this.goodsWorkDto4Upd.getRegDate();							//登録日時
		this.tenpoGroupWork  = this.goodsWorkDto4Upd.getTenpoGroupNo();				//所属店舗グループ（プルダウン）
		this.tenpoGroupWorkHid  = this.goodsWorkDto4Upd.getTenpoGroupNo();			//所属店舗グループ（変更前の比較用）
		this.goodsGroupWork  = this.goodsWorkDto4Upd.getGwGoodsGroupWork();			//所属店舗グループ（プルダウン）
		this.goodsGroupWorkSelected  = this.goodsGroupWork;							//商品グループ（選択リストが空の場合、値がポストされないのでこちらに保存）
		this.goodsWorkId = this.goodsWorkDto4Upd.getGwGoodsWorkId();				//商品ID
		this.goodsWorkName = this.goodsWorkDto4Upd.getGwGoodsWorkName();			//商品名
		this.goodsWorkNameKana = this.goodsWorkDto4Upd.getGwGoodsWorkNameKana();	//商品名フリガナ
		this.goodsSalesKbn = this.goodsWorkDto4Upd.getGwSalesKbn();					//売上区分
		this.gwPublicGoodsCd = this.goodsWorkDto4Upd.getGwPublicGoodsCd();			//公開商品コード
		this.gwPublicGoodsCdDisp = this.goodsWorkDto4Upd.getGwPublicGoodsCd();		//表示用公開商品コード
		this.gwManufacturerPartNumber = this.goodsWorkDto4Upd.getGwManufacturerPartNumber();//メーカー品番
		this.sameGoodsSell = gwdDto.getGwdSameGoodsSellId();						//同一店販商品ID
		this.sameGoodsSellSelected	= this.sameGoodsSell ;
		this.oldSameGoodsSellId		= this.sameGoodsSell ;

		//画面保持情報の設定
		this.goodsWorkNameOld = this.goodsWorkDto4Upd.getGwGoodsWorkName();

		//仕入先
		this.gwSupplierFlg = this.goodsWorkDto4Upd.getGwSupplierFlg();	//仕入先フラグ（0：一括、1：店舗ごと）
		if (HmConst.REGISTER_ALL.equals(this.gwSupplierFlg)) {
			this.gwdSupplierCd = gwdDto.getGwdSupplierCd();				//仕入先コード
		}

		//商品原価
		this.gwGoodsCostFlg = this.goodsWorkDto4Upd.getGwGoodsCostFlg();	//商品原価フラグ（0：一括、1：店舗ごと）
		if (HmConst.REGISTER_ALL.equals(this.gwGoodsCostFlg)) {
			this.gwdGoodsCost = gwdDto.getGwdGoodsCost();				//商品原価
		}

		// 除外店舗リスト
		if (HmConst.TENPO_GROUP_NAME_ALL.equals(this.tenpoGroupWorkNameHid)) {
			excludeBusinessUseShopDtoItems = new ArrayList<FormListDto>();
	        for (FormListDto formListDto : this.tenpoGroupWorkItems) {
	        	for (String excludeOfficeName : this.listExcludeOfficeName) {
	        		if (formListDto.getLabel().equals(excludeOfficeName)) {
	        			excludeBusinessUseShopDtoItems.add(formListDto);
	        		}
	        	}
			}

	        List<String> aryLabelList = new ArrayList<String>();
			for (FormListDto formListDto : excludeBusinessUseShopDtoItems) {
				 aryLabelList.add(formListDto.getLabel());
			}
			strExcludeBusinessUseShopList = StringUtils.join((String[])aryLabelList.toArray(new String[0]), "／");
		}

	}

	/**
	 * 編集ボタン処理
	 * @throws IOException
	 * @throws SRuntimeException
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_02400)
	public Class doUpdateGoodsWork() throws SRuntimeException, IOException{

		if (this.blnChangeTenpoFlg == true) {
			this.hmma02417Logic.setNewTenpoItems(this);
			this.blnChangeTenpoFlg = false;
		}

		//自前データチェック
		if(this.myValidateGoodsWork(true)) return null;

		//商品更新
		this.hmma02417Logic.updGoodsWork(this);

		//商品明細更新
		int ret[] = this.hmma02417Logic.updGoodsWorkDetails(this);
		if ( 1 == ret[1] ) {
			throw new SRuntimeException("Eapp1297");
		}

		//一覧画面に遷移
		return Hmma02400Page.class;

	}

	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_02400)
	public Class doHmma02400() throws IOException {

		//一覧画面に遷移
		return Hmma02400Page.class;

	}

	/**
	 * 業務商品グループ画面遷移
	 * @return
	 */
	public Class<?> doHmma02426(){

		//選択中の店舗グループを設定
		if(this.tenpoGroupWork != null)this.insTenpoGroup = this.tenpoGroupWork.toString();

		//業務商品グループに遷移
		return Hmma02426Page.class;
	}

	/**
	 * 店舗ごと仕入先画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400 + "," +
			             TAKE_OVER_PROPERTIES_024010203 + "," +
			             TAKE_OVER_PROPERTIES_02406070809 + ",blnInitFlg")
	public Class<?> doHmma02418() {

		//商品価格画面に遷移
		return Hmma02418Page.class;
	}

	/**
	 * 商品価格画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400 + "," +
			             TAKE_OVER_PROPERTIES_024010203 + "," +
			             TAKE_OVER_PROPERTIES_02406070809 + ",blnInitFlg")
	public Class<?> doHmma02406() {

		//商品価格画面に遷移
		return Hmma02406Page.class;
	}

	/**
	 * 使用回数算出-表示設定
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400 + "," +
			             TAKE_OVER_PROPERTIES_024010203 + "," +
			             TAKE_OVER_PROPERTIES_02406070809 + ",goodsWorkDto4Upd, goodsWorkDetailsDtoItems")
	public Class<?> doHmma024D5() {

		//商品価格画面に遷移
		return Hmma024D5Page.class;
	}

	/**
	 * 商品コード自動発行ボタン（業務商品）
	 * @return
	 */
	public Class doGwPublicGoodsCd() throws Exception{

		try{
			//公開商品コードを発行する
			this.gwPublicGoodsCd = this.publicGoodsCdLogic.getNewPublicGoodsCd(this.getHansokuUserDto().getCompanyCd(), this.goodsGroupWork, this.getHansokuUserDto().getHaUserId(), true);
		}catch(PublicGoodsCdLogic.PublicGoodsCdLogicException e){
			int exceptionCode = e.getExceptionCode();
			if(exceptionCode == PublicGoodsCdLogic.EXCEPTION_CODE_SEQUENCE_DIGIT_OVER){
				FacesMessageUtil.addWarnComponentMessage(FacesContext.getCurrentInstance(), "includeChildBody:hmma02417Form:gwPublicGoodsCd", "Iapp0014");
			}else{
				//桁数以外のエラーはExceptionをthrowする
				throw new Exception(e);
			}
		}

		return null;
	}

	/**
	 * 同一商品(店販)候補リストの取得
	 *
	 * @return 同一商品(店販)候補リスト
	 */
	public ArrayList<FormListDto> ajaxChangeTenpoGroupSameGoodsSellList(){
		if(GrStr.isBlank(this.changeTenpoGroupNo)) {
			return null;
		}

		FormListDto fldto ;
		//同一商品リストの設定
		ArrayList<FormListDto> formSellList = new ArrayList<FormListDto>();
		fldto = new FormListDto("なし","0");
		formSellList.add(fldto);
		this.goodsSellItems = this.hmma02401Logic.selectGoodsSellList(this.getHansokuUserDto().getCompanyCd(), Integer.valueOf(this.changeTenpoGroupNo));
		for(GoodsDto goodsInfo : goodsSellItems) {
			fldto = new FormListDto(goodsInfo.getGdsPublicGoodsCd() + "：" + goodsInfo.getGdsGoodsName(), goodsInfo.getGdsGoodsId());
			formSellList.add(fldto);
		}

		return formSellList ;
	}

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;

	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

	/**
	 * 仕入先フラグのValue
	 */
	public String getGwSupplierFlg0Value(){

		return HmConst.REGISTER_ALL;
	}

	/**
	 * 仕入先フラグのValue
	 */
	public String getGwSupplierFlg1Value(){

		return HmConst.REGISTER_UNIT;
	}

	/**
	 * 商品原価（業務用）フラグのValue
	 */
	public String getGwGoodsCostFlg0Value(){

		return HmConst.REGISTER_ALL;
	}

	/**
	 * 商品原価（業務用）フラグのValue
	 */
	public String getGwGoodsCostFlg1Value(){

		return HmConst.REGISTER_UNIT;
	}

	/**
	 * 除外店舗設定画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400 + "," +
			             TAKE_OVER_PROPERTIES_024010203 + "," +
			             TAKE_OVER_PROPERTIES_02406070809 + ", tenpoDtoItems, selected024B1ExcludeShopDtoItems")
	public Class<?> doHmma024B1() {

        // 編集前情報保持
		strExcludeBusinessUseShopListHid = strExcludeBusinessUseShopList;

        // 除外店舗リストの候補
        tenpoDtoItems = new ArrayList<FormListDto>();
        // 既に選択された除外店舗リスト(初回遷移時はnull、繰り返し遷移時の前回情報)
        selected024B1ExcludeShopDtoItems = new ArrayList<FormListDto>();

        if (tenpoGroupWorkItems != null) {
        	for (int i = 0; i < tenpoGroupWorkItems.size(); i++) {
        		FormListDto formListDto = tenpoGroupWorkItems.get(i);
        		if (!HmConst.TENPO_GROUP_NAME_ALL.equals(formListDto.getLabel())) {
        			tenpoDtoItems.add(formListDto);
        		}
        	}
        }

        if (excludeBusinessUseShopDtoItems != null) {
        	for (FormListDto formListDto : excludeBusinessUseShopDtoItems) {
        		selected024B1ExcludeShopDtoItems.add(formListDto);
        	}
        }

		// 除外店舗設定画面に遷移
		return Hmma024B1Page.class;
	}

	/**
	 * 除外店舗名
	 * @return
	 */
	public String getexcludeBusinessUseShopNameDsp() {

		return strExcludeBusinessUseShopList;
	}

	/**
	 * 除外店舗の有無
	 *
	 * @return
	 */
	public boolean isExistsexcludeBusinessUseShopDtoItems() {

		if (excludeBusinessUseShopDtoItems != null && excludeBusinessUseShopDtoItems.size() > 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){
		this.authBrowseCost = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_GOODS, HmConst.FUNC_CD_GOODS_BROWSE_COST);
	}
}
