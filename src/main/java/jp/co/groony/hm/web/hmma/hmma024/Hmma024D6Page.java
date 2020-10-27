/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;



import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GoodsWorkDetailsDto;
import jp.co.groony.hm.logic.TenpoGroupLogic;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * 使用回数算出-表示順の並び替え
 * @author a.satou
 *
 */
public class Hmma024D6Page extends Hmma024Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 初期化フラグ
	 */
	@SubapplicationScope
	public boolean blnInitFlg;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 業務商品並び替えリスト
	 */
	@SubapplicationScope
	public List<GoodsWorkDetailsDto> goodsWorkDetailsDtoItems;

	/**
	 * 業務商品並び替えリストインデックス
	 */
	@SubapplicationScope
	public Integer goodsWorkDetailsDtoIndex;

	/**
	 * 業務商品名
	 */
	public String gwGoodsWorkName;

	/**
	 * 業務商品名
	 */
	public String gwdGoodsWorkId;

	/**
	 * 使用回数算出表示
	 */
	public boolean goodsWorkUsageCountKbn;

	/**
	 * 使用回数算出表示順
	 */
	public Integer goodsWorkUsageCountDspOrder;

	/**
	 * 商品明細リスト
	 */
	@SubapplicationScope
	public List<GoodsWorkDetailsDto> goodsWorkDetailsTempDtoItems;

	/**
	 * 業務商品一覧インデックス
	 */
	@SubapplicationScope
	public Integer goodsWorkDetailsTempDtoIndex;
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 店舗名
	 */
	@PageScope
	public String officeName;

	/**
	 * 新規設定フラグ
	 */
	@SubapplicationScope
	public boolean allFlg;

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
	public transient Hmma024D6Logic hmma024D6Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma024D6";

	/**
	 * 店舗グループロジック
	 */
	public transient TenpoGroupLogic tenpoGroupLogic;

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

		this.blnInitFlg = true;

		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		//新規追加
		if(this.goodsWorkDto4Upd == null){
			//一括
			if(this.setFlg){
				//選択中の単独店舗グループコードから店舗コード取得
				Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(this.tenpoGroupWork);

				//使用回数算出－表示設定されている商品を取得
				if(this.goodsWorkDetailsDtoItems == null) {
					this.goodsWorkDetailsDtoItems = hmma024D6Logic.selectGoodsUsageCount(this.getHansokuUserDto().getCompanyCd(), schOfficeCd);

					GoodsWorkDetailsDto wDto = new GoodsWorkDetailsDto();

					wDto.setGwGoodsWorkName(this.goodsWorkName);
					wDto.setCompanyCd(this.getHansokuUserDto().getCompanyCd());
					wDto.setGoodsWorkUsageCountDspOrder(0);
					wDto.setGoodsWorkUsageCountKbn(false);
					//一括の場合は新規追加商品のみ表示するためtrue
					if(this.setFlg){
						wDto.setAllFlg(true);
					} else {
						wDto.setAllFlg(false);
					}
					this.goodsWorkDetailsDtoItems.add(wDto);
				}

			} else {
				Integer officeCd = this.goodsWorkDetailsTempDtoItems.get(goodsWorkDetailsTempDtoIndex).getOfficeCd();

				//使用回数算出－表示設定されている商品を取得
				if(this.goodsWorkDetailsDtoItems == null) {
					this.goodsWorkDetailsDtoItems = hmma024D6Logic.selectGoodsUsageCount(this.getHansokuUserDto().getCompanyCd(), officeCd);

					GoodsWorkDetailsDto wDto = new GoodsWorkDetailsDto();

					wDto.setGwGoodsWorkName(this.goodsWorkName);
					wDto.setCompanyCd(this.getHansokuUserDto().getCompanyCd());
					wDto.setGoodsWorkUsageCountDspOrder(0);
					wDto.setGoodsWorkUsageCountKbn(false);
					wDto.setOfficeCd(officeCd);
					//一括の場合は新規追加商品のみ表示するためtrue
					if(this.setFlg){
						wDto.setAllFlg(true);
					} else {
						wDto.setAllFlg(false);
					}
					this.goodsWorkDetailsDtoItems.add(wDto);
				}
			}
		} else {
			//一括
			if(this.setFlg){
				//選択中の単独店舗グループコードから店舗コード取得
				Integer schOfficeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(this.tenpoGroupWork);

				//使用回数算出－表示設定されている商品を取得
				if(this.goodsWorkDetailsDtoItems == null) {
					this.goodsWorkDetailsDtoItems = hmma024D6Logic.selectGoodsUsageCount(this.getHansokuUserDto().getCompanyCd(), schOfficeCd);

					for(GoodsWorkDetailsDto wDto : this.goodsWorkDetailsDtoItems){
						if(this.goodsWorkDto4Upd.getGwGoodsWorkId().equals(wDto.getGwdGoodsWorkId())){
							this.goodsWorkDto4Upd.setGoodsWorkUsageCountKbn(wDto.getGoodsWorkUsageCountKbn());
							this.goodsWorkDto4Upd.setGoodsWorkUsageCountDspOrder(wDto.getGoodsWorkUsageCountDspOrder());
							if(this.setFlg){
								wDto.setAllFlg(true);
							} else {
								wDto.setAllFlg(false);
							}
							break;
						}
					}

					if(this.goodsWorkDto4Upd.getGoodsWorkUsageCountDspOrder() == null) {
						GoodsWorkDetailsDto wDto = new GoodsWorkDetailsDto();
						wDto.setGwGoodsWorkName(this.goodsWorkDto4Upd.getGwGoodsWorkName());
						wDto.setCompanyCd(this.goodsWorkDto4Upd.getCompanyCd());
						wDto.setGoodsWorkUsageCountDspOrder(0);
						wDto.setGoodsWorkUsageCountKbn(false);
						//一括の場合は新規追加商品のみ表示するためtrue
						if(this.setFlg){
							wDto.setAllFlg(true);
						} else {
							wDto.setAllFlg(false);
						}
						this.goodsWorkDetailsDtoItems.add(wDto);
					}
				}

			} else {
				Integer officeCd = this.goodsWorkDetailsTempDtoItems.get(goodsWorkDetailsTempDtoIndex).getOfficeCd();

				//使用回数算出－表示設定されている商品を取得
				if(this.goodsWorkDetailsDtoItems == null) {
					this.goodsWorkDetailsDtoItems = hmma024D6Logic.selectGoodsUsageCount(this.getHansokuUserDto().getCompanyCd(), officeCd);

					for(GoodsWorkDetailsDto wDto : this.goodsWorkDetailsDtoItems){
						if(this.goodsWorkDto4Upd.getGwGoodsWorkId().equals(wDto.getGwdGoodsWorkId())){
							this.goodsWorkDto4Upd.setGoodsWorkUsageCountKbn(wDto.getGoodsWorkUsageCountKbn());
							this.goodsWorkDto4Upd.setGoodsWorkUsageCountDspOrder(wDto.getGoodsWorkUsageCountDspOrder());
							if(this.setFlg){
								wDto.setAllFlg(true);
							} else {
								wDto.setAllFlg(false);
							}
							break;
						}
					}

					if(this.goodsWorkDto4Upd.getGoodsWorkUsageCountDspOrder() == null) {
						GoodsWorkDetailsDto wDto = new GoodsWorkDetailsDto();
						wDto.setGwGoodsWorkName(this.goodsWorkDto4Upd.getGwGoodsWorkName());
						wDto.setCompanyCd(this.goodsWorkDto4Upd.getCompanyCd());
						wDto.setOfficeCd(officeCd);
						wDto.setGwdGoodsWorkId(this.goodsWorkDto4Upd.getGwGoodsWorkId());
						wDto.setGoodsWorkUsageCountDspOrder(0);
						wDto.setGoodsWorkUsageCountKbn(false);
						//一括の場合は新規追加商品のみ表示するためtrue
						if(this.setFlg){
							wDto.setAllFlg(true);
						} else {
							wDto.setAllFlg(false);
						}
						this.goodsWorkDetailsDtoItems.add(wDto);
					}
				}
			}
		}
		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		this.setAuthority();

		return null;
	}

	/**
	 * 設定ボタン処理
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400 + "," +
			             TAKE_OVER_PROPERTIES_024010203 + "," +
			             TAKE_OVER_PROPERTIES_02406070809 + ", setFlg, goodsWorkDetailsDtoItems, goodsWorkDto4Upd")
	public Class doSetValue() {

		//遷移元画面に遷移
		Class page = null;
		if(this.editKbn == null){
			page = Hmma02417Page.class;
		} else if (this.editKbn == 0) {
			page = Hmma02401Page.class;
		} else if (this.editKbn == 1) {
			for(GoodsWorkDetailsDto wDto : this.goodsWorkDetailsDtoItems){
				if(this.goodsWorkDto4Upd.getGwGoodsWorkId().equals(wDto.getGwdGoodsWorkId())){
					this.goodsWorkDto4Upd.setGoodsWorkUsageCountKbn(wDto.getGoodsWorkUsageCountKbn());
					this.goodsWorkDto4Upd.setGoodsWorkUsageCountDspOrder(wDto.getGoodsWorkUsageCountDspOrder());
				}
			}
			page = Hmma02417Page.class;
		}

		return page;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

	}

	/*----------------------------------------------*/
	/* 画面遷移メソッド								*/
	/*----------------------------------------------*/

	/**
	 * 遷移元画面に遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			  properties=TAKE_OVER_PROPERTIES_02400 + "," +
			             TAKE_OVER_PROPERTIES_024010203 + "," +
			             TAKE_OVER_PROPERTIES_02406070809 + ",blnInitFlg")
	public Class doBack() {

		//遷移元画面に遷移
		Class page = null;
		if (this.editKbn == null) {
			page =  Hmma024D5Page.class;
		} else if (this.editKbn == 0) {
			page = Hmma024D5Page.class;
		} else if (this.editKbn == 1) {
			page =  Hmma024D5Page.class;
		}

		return page;
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getSgrowStyleClass() {
		return (this.goodsWorkDetailsDtoIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : "";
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

	/**
	 * 表示設定表示
	 * 店舗設定の場合は表示、一括の場合は新規追加商品のみ表示
	 * @return
	 */
	public boolean isNewGoodsWork(){

		if(!this.setFlg) {
			return true;
		}
		else if(this.goodsWorkDetailsDtoItems.get(goodsWorkDetailsDtoIndex).isAllFlg() == true){
			return true;
		} else {
			return false;
		}
	}
}
