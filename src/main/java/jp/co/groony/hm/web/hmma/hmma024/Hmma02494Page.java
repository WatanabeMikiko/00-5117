/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDataTransitionDto;

/**
 * 商品エクスポート
 * @author ootsubo
 *
 */
public class Hmma02494Page extends Hmma024Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 店舗グループコード
	 */
	@SubapplicationScope
	@Required
	public String schTenpoGroup;
	/**
	 * エクスポート項目フラグ（商品区分）
	 */
	@PageScope
	public boolean gdsSalesKbnChk;
	/**
	 * エクスポート項目フラグ（商品グループID）
	 */
	@PageScope
	public boolean goodsGroupChk;
	/**
	 * エクスポート項目フラグ（商品グループ名称）
	 */
	@PageScope
	public boolean goodsGroupNameChk;
	/**
	 * エクスポート項目フラグ（商品名フリガナ）
	 */
	@PageScope
	public boolean goodsNameKanaChk;
	/**
	 * エクスポート項目フラグ（商品金額）
	 */
	@PageScope
	public boolean goodsPriceChk;
	/**
	 * エクスポート項目フラグ（オフィス名）
	 */
	@PageScope
	public boolean ofNameChk;
	/**
	 * エクスポート項目フラグ（消費税率）
	 */
	@PageScope
	public boolean goodsTaxCdChk;
	/**
	 * エクスポート項目フラグ（商品原価）
	 */
	@PageScope
	public boolean goodsCostChk;
	/**
	 * エクスポート項目フラグ（LiveMembersへの表示）
	 */
	@PageScope
	public boolean liveMembersDispChk;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 店舗グループリスト
	 */
	@PageScope
	public List<FormListDto> schTenpoGroupItems;
	/**
	 * エクスポート日時
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy年MM月dd日 HH時mm分")
	public Timestamp exportDatetime;
	/**
	 * 処理ステータス名称
	 */
	@PageScope
	public String exportStatusName;
	/**
	 * エクスポート処理結果
	 */
	@PageScope
	public String exportResult;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * プログレスバー表示フラグ
	 */
	@PageScope
	public boolean expProgressDspFlg;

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
	public transient Hmma02494Logic hmma02494Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma02494";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//「LiveMembersへの表示」のチェックボックスにチェックをつける
		this.liveMembersDispChk = true;

		return null;
	}

	/**
	 * @return
	 * @throws IOException
	 */
	public Class<?> prerender() throws IOException {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		//権限設定
		this.setAuthority();

		//店舗グループリスト取得
		this.schTenpoGroupItems =
			this.tenpoGroupLogic.getTenpoGroupLis(
					this.getHansokuUserDto().getCompanyCd(),	//会社コード
					this.getHansokuUserDto().getHaUserId(),		//販促ユーザＩＤ
					true,										//所属権限グループ表示
					true, 										//権限内店舗グループ表示
					true);										//権限内単独店舗表示

		//画面表示項目を設定
		GoodsDataTransitionDto gdtDto = this.goodsLogic.selGoodsDataTransition(this.getHansokuUserDto().getCompanyCd());
		this.exportStatusName = gdtDto.getGdtExportStatusName();
		this.exportDatetime = gdtDto.getGdtExportDatetime();
		this.exportResult = gdtDto.getGdtExportResult();

		//プログレスバー表示フラグ設定
		this.expProgressDspFlg = false;
		if(null != gdtDto &&
			(HmConst.GOODS_IMPEXP_STS_IN.equals(gdtDto.getGdtExportStatus()) || HmConst.GOODS_IMPEXP_STS_INDICATE.equals(gdtDto.getGdtExportStatus()))){
			//ステータスが「処理中」または「処理指示」の場合に表示する。
			this.expProgressDspFlg = true;
		}

		return null;
	}

	/**
	 * エクスポート
	 * @throws IOException
	 */
	public Class<?> doExport() throws IOException{

		//vacuum実行中チェック
		this.hmma02494Logic.checkVacuum();

		this.hmma02494Logic.goodsExport(this);

		return null;
	}

	/**
	 * エクスポートファイルのダウンロード
	 * @throws IOException
	 * @throws IOException
	 */
	public Class<?> doDownload() throws IOException{

		//物理パスの生成
		String filePath =
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			this.getHansokuUserDto().getCompanyCd() + File.separator +
			HmConst.GOODS_FOLDER_NAME + File.separator +
			HmConst.GOODS_EXPORT_FOLDER_NAME + File.separator +
			HmConst.GOODS_EXPORT_FNAME;
		this.hmmaCommonLogic.refDownloadFile( this.response, this.facesContext, filePath );

		return null;
	}

	/**
	 * エクスポートボタン(リンク)のdisabledによるクラス指定
	 * @return
	 * @throws IOException
	 */
	public String getDoExportLinkStyleClass(){
		if(!this.expProgressDspFlg) {
			return "btn btn_6c";
		} else {
			return "btn btn_6c_disabled";
		}
	}

	/**
	 * エクスポートボタンのdisabledダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getDoExportDisabled(){
		if(!this.expProgressDspFlg) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * ダウンロードボタン(リンク)のdisabledによるクラス指定
	 * @return
	 * @throws IOException
	 */
	public String getDoDownloadLinkStyleClass() throws IOException {

		if(!this.expProgressDspFlg && this.goodsLogic.isExistGoodsExportFile(this.getHansokuUserDto().getCompanyCd())) {
			// エクスポートファイルが存在する場合に有効。
			return "btn btn_8c";
		} else {
			return "btn btn_8c_disabled";
		}
	}

	/**
	 * ダウンロードボタンのdisabledダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	public boolean getDoDownloadDisabled() throws IOException{

		if(!this.expProgressDspFlg && this.goodsLogic.isExistGoodsExportFile(this.getHansokuUserDto().getCompanyCd())){
			//エクスポートファイルが存在する場合に有効。
			return false;
		}else{
			return true;
		}
	}

	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_02400)
	public Class<?> doHmma02400() {

		//一覧画面に遷移
		return Hmma02400Page.class;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}


	/**
	 * 権限設定
	 */
	private void setAuthority(){
		// 原価閲覧権限
		this.authBrowseCost = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_GOODS, HmConst.FUNC_CD_GOODS_BROWSE_COST);
	}
}
