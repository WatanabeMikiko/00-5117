/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsWorkDetailsDto;
import jp.co.groony.hm.dto.TenpoGroupDto;

/**
 * 業務商品詳細
 * @author shirokawa
 *
 */
public class Hmma02416Page extends Hmma024Page {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/

	/**
	 * 商品ID
	 */
	@SubapplicationScope
	public String gdsGoodsId;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 登録日時
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy年MM月dd日 HH時mm分")
	public Timestamp regDate;
	/**
	 * 店舗グループ名称
	 */
	@PageScope
	public String tenpoGroupName;
	/**
	 * 業務商品グループ名称
	 */
	@PageScope
	public String goodsGroupWorkName;
	/**
	 * 業務商品ID
	 */
	@PageScope
	public String goodsWorkId;
	/**
	 * 公開商品コード
	 */
	@PageScope
	public String publicGoodsCd;
	/**
	 * 業務商品名
	 */
	@PageScope
	public String goodsWorkName;
	/**
	 * 業務商品名フリガナ
	 */
	@PageScope
	public String goodsWorkNameKana;
	/**
	 * メーカー品番
	 */
	@PageScope
	public String manufacturerPartNumber;
	/**
	 * 売上区分名称
	 */
	@PageScope
	public String goodsWorkSalesKbnName;
	/**
	 * 仕入先名
	 */
	@PageScope
	public String supplierName;
	/**
	 * 同一店販商品ID
	 */
	@PageScope
	public String sameGoodsSell;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 除外店舗オフィス名一覧（更新用）
	 */
	@SubapplicationScope
	public List<String> listExcludeOfficeName;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 商品原価閲覧権限
	 */
	@PageScope
	public boolean authBrowseCost;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma02402Logic hmma02402Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma02416";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//画面入力パラメータチェック
		if(null == this.gdsGoodsId){
			throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		}

		//業務商品情報を取得し画面表示項目に設定
		if(null == this.goodsWorkDto4Upd){
			//業務商品情報の取得
			this.goodsWorkDto4Upd =
				this.goodsWorkLogic.selGoodsWorkById(this.getHansokuUserDto().getCompanyCd(), this.gdsGoodsId);
			//編集権限の設定
			this.goodsWorkDto4Upd.setEditFlg(this.isEditFlg(this.goodsWorkDto4Upd.getTenpoGroupNo()));

			this.goodsWorkDetailsItems =
				this.goodsWorkLogic.selGoodsWorkDetailsByTenpoGroup(
						goodsWorkDto4Upd.getCompanyCd(), goodsWorkDto4Upd.getGwGoodsWorkId(), goodsWorkDto4Upd.getTenpoGroupNo());
		}
		//画面情報の初期設定
		this.setInitPageInfo();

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

		return null;

	}

	/**
	 * 画面情報設定
	 */
	private void setInitPageInfo() throws IOException {

		GoodsWorkDetailsDto gwdDto = new GoodsWorkDetailsDto();

		//一括設定用に商品明細の最初のレコードの情報を設定
		if (this.goodsWorkDetailsItems != null && this.goodsWorkDetailsItems.size() > 0) {
			gwdDto = this.goodsWorkDetailsItems.get(0);
		}

		//画面表示情報
		this.regDate = this.goodsWorkDto4Upd.getRegDate();
		this.tenpoGroupName = this.goodsWorkDto4Upd.getTenpoGroupName();
		this.goodsGroupWorkName = this.goodsWorkDto4Upd.getGwGoodsGroupWorkName();
		this.goodsWorkId = this.goodsWorkDto4Upd.getGwGoodsWorkId();
		this.publicGoodsCd = this.goodsWorkDto4Upd.getGwPublicGoodsCd();
		this.goodsWorkName = this.goodsWorkDto4Upd.getGwGoodsWorkName();
		this.goodsWorkNameKana = this.goodsWorkDto4Upd.getGwGoodsWorkNameKana();
		this.manufacturerPartNumber = this.goodsWorkDto4Upd.getGwManufacturerPartNumber();

		//仕入先
		this.gwSupplierFlg = this.goodsWorkDto4Upd.getGwSupplierFlg();
		if (HmConst.REGISTER_ALL.equals(this.gwSupplierFlg)) {
			this.supplierName = gwdDto.getGwdSupplierName();
		}

		//商品原価
		this.gwGoodsCostFlg = this.goodsWorkDto4Upd.getGwGoodsCostFlg();
		if (HmConst.REGISTER_ALL.equals(this.gwGoodsCostFlg)) {
			this.gwdGoodsCost = gwdDto.getGwdGoodsCost();
		}

		//同一商品
		String goodsSellId	= gwdDto.getGwdSameGoodsSellId();
		if (null != goodsSellId && true != goodsSellId.equals(0) ) {
			GoodsDto goodsDto	= this.goodsWorkLogic.selGoodsSellById(this.getHansokuUserDto().getCompanyCd(), goodsSellId);
			if ( null != goodsDto ) {
				this.sameGoodsSell	= goodsDto.getGdsPublicGoodsCd() + "：" + goodsDto.getGdsGoodsName();
			}
		}

		if (HmConst.TENPO_GROUP_NAME_ALL.equals(this.tenpoGroupName)) {
            this.listExcludeOfficeName = new ArrayList<String>();
            List<FormListDto> tgList = this.tenpoGroupLogic.getExcludeShopNameList(this.getHansokuUserDto().getCompanyCd(), this.gdsGoodsId, "2");
			for (FormListDto dto : tgList) {
				this.listExcludeOfficeName.add(dto.getLabel());
			}
			strExcludeBusinessUseShopList = StringUtils.join((String[])this.listExcludeOfficeName.toArray(new String[0]), "／");
		}

		this.tenpoGroupWork  = this.goodsWorkDto4Upd.getTenpoGroupNo();
		this.usageCountKbn = gwdDto.getGoodsWorkUsageCountKbn();

	}

	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_02400)
	public Class doHmma02400() {

		//一覧画面に遷移
		return Hmma02400Page.class;

	}

	/**
	 * 編集画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400 + "," +
			             TAKE_OVER_PROPERTIES_024010203 + "," +
			             TAKE_OVER_PROPERTIES_02406070809
			             + ",listExcludeOfficeName")
	public Class doHmma02417() {

		this.tenpoGroupWorkNameHid = this.tenpoGroupName;

		//編集画面に遷移
		return Hmma02417Page.class;

	}

	/**
	 * 店舗グループNOから編集可能商品かを求める
	 * @param tenpoGroupNo
	 * @return
	 */
	private boolean isEditFlg(Integer tenpoGroupNo){
		//自店舗の権限内にある店舗一覧を取得する。
		List<TenpoGroupDto> childList =
			this.tenpoGroupLogic.getTenpoGroup(
					this.getHansokuUserDto().getCompanyCd(),
					this.getHansokuUserDto().getHaUserId(), true, true, true);

		for(TenpoGroupDto tgDto:childList){
			if(tgDto.getTenpoGroupNo().equals(tenpoGroupNo)) return true;
		}

		return false;
	}

	/**
	 * 使用回数算出-表示設定
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400 + "," +
			             TAKE_OVER_PROPERTIES_024010203 + "," +
			             TAKE_OVER_PROPERTIES_02406070809 + ",goodsWorkDto4Upd, usageCountKbn, tenpoGroupWork")
	public Class<?> doHmma024D5() {

		//商品価格画面に遷移
		return Hmma024D5Page.class;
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
	 * 編集ボタン 活性・不活性化によるクラス指定
	 * @return
	 * @throws IOException
	 */
	public String getDoHmma02417LinkStyleClass() throws IOException{

		if (this.getDoHmma02417Disabled()) {
			return "btn btn_5c_disabled centerAuto";
		} else {
			return "btn btn_5c centerAuto";
		}

	}

	/**
	 * 編集ボタンのdisabledダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getDoHmma02417Disabled() throws IOException{

		//権限チェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma02417")
				|| !this.goodsWorkDto4Upd.isEditFlg()){
			return true;
		}

		return false;

	}

	/**
	 * 仕入先 onclickイベントを設定
	 * @return
	 */
	public String getDoHmma02419Onclick() {

		return "callHmma02419('" + goodsWorkDto4Upd.getGwGoodsWorkId() + "'," + goodsWorkDto4Upd.getTenpoGroupNo() + "," + goodsWorkDto4Upd.getGwSalesKbn() + ");";
	}

	/**
	 * 除外店舗名(商品区分が業務の場合)
	 *
	 * @return String
	 */
	public String getexcludeBusinessUseShopNameDsp() {

		return strExcludeBusinessUseShopList;
	}

	/**
	 * 除外店舗の有無(商品区分が業務の場合)
	 *
	 * @return
	 */
	public boolean isExistsexcludeBusinessUseShopDtoItems() {

		if (strExcludeBusinessUseShopList != null && strExcludeBusinessUseShopList.length() > 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 商品金額詳細にonclickイベントを設定
	 * @return
	 */
	public String getDoHmma02410Onclick() {

		return "callHmma02410('" + goodsWorkDto4Upd.getGwGoodsWorkId() + "'," + goodsWorkDto4Upd.getTenpoGroupNo() + ");";
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){
		this.authBrowseCost = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_GOODS, HmConst.FUNC_CD_GOODS_BROWSE_COST);
	}

	/**
	 * 使用回数算出詳細にonclickイベントを設定
	 * @return
	 */
	public String getDoHmma024D7Onclick() {

		return "callHmma024D7('" + goodsWorkDto4Upd.getGwGoodsWorkId() + "'," + goodsWorkDto4Upd.getTenpoGroupNo() + ");";
	}

	/**
	 * 使用回数算出店舗設定表示区分
	 * @return
	 * @throws IOException
	 */
	public boolean isUsageCountFlag() throws IOException {

		boolean kbn = false;
		kbn = this.goodsWorkLogic.selectByTenpoFlag(goodsWorkDto4Upd.getCompanyCd(), goodsWorkDto4Upd.getGwGoodsWorkId());
		if (kbn) {
			return true;
		} else {
			return false;
		}
	}
}
