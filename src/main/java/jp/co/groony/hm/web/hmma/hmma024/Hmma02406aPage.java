package jp.co.groony.hm.web.hmma.hmma024;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.NumberLength;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ProcessDetailsDto;

/**
 * 商品工数分配率設定
 * @author kakuta
 */
public class Hmma02406aPage extends Hmma024Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 工程名称
	 */
	@PageScope
	public String processName;
	/**
	 * 表示順序
	 */
	@PageScope
	public Integer dispOrder;
	/**
	 * 金額
	 */
	@NumberConverter(pattern="#,###")
	@PageScope
	public Integer money;
	/**
	 * 分配率
	 */
	@NumberLength(integralMax  = 3)
	@PageScope
	public Integer division;
	/**
	 * 作業ポイント
	 */
	@NumberLength(integralMax  = 3)
	@PageScope
	public Integer workPoint;
	/**
	 * 削除フラグ
	 */
	@PageScope
	public Boolean deleteFlg;

//	/**
//	 * 商品価格
//	 */
//	@NumberConverter(pattern="#,###")
//	@SubapplicationScope
//	public Integer gddGoodsPrice;

	/**
	 * 金額分配率（1:円、2:%）
	 */
	@PageScope
	public Integer mdKbn;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 工程順リスト
	 */
	@PageScope
	public List<Integer> orderItems;
	/**
	 * 工程順
	 */
	@PageScope
	public Integer order;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 店舗コード
	 */
	@SubapplicationScope
	public Integer pdOfficeCd;

	/**
	 * 工程詳細リスト
	 */
	@SubapplicationScope
	public List<ProcessDetailsDto> processDetailsItemsBackup;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 商品明細リストIndex
	 */
	@SubapplicationScope
	public int goodsDetailsIndex;
	/**
	 * 工程詳細Index
	 */
	@PageScope
	public int processDetailsIndex;

	/**
	 * 会計時に金額入力か金額固定か
	 */
	@PageScope
	public boolean priceInputFlg;

/*----------------------------------------------*/
/* メンバ変数	/							*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma02406aLogic hmma02406aLogic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma02406a";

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

		if (this.processDetailsItems != null && this.processDetailsItems.size() > 0) {
			this.mdKbn = this.processDetailsItems.get(0).getMoneyDivisionKbn();
		} else {
			this.mdKbn = HmConst.MONEY_DIVISION_PRICE;
		}

		if (this.processDetailsItems == null) {
			this.processDetailsItems = new ArrayList<ProcessDetailsDto>();
		}
		// バックアップ
		boolean updBackup = true;
		for (ProcessDetailsDto pdDto : this.processDetailsItems) {
			if (pdDto.getMoneyDivision() == null) {
				updBackup = false;
			}
		}
		if (updBackup) {
			this.processDetailsItemsBackup = new ArrayList<ProcessDetailsDto>(this.processDetailsItems);
		}

		//会計時に金額入力ならば分配率は％のみ入力可
		//一括
		if (HmConst.REGISTER_ALL.equals(this.gdsGoodsPriceFlg)) {
			this.priceInputFlg = this.gddPriceInputFlg;
		//店舗ごと
		} else {
			this.priceInputFlg = this.goodsDetailsItems.get(this.goodsDetailsIndex).isGddPriceInputFlg();;
		}
		if (this.priceInputFlg) {
			this.mdKbn = HmConst.MONEY_DIVISION_PERCENT;
		}

		return null;
	}

	/**
	 * @return
	 * @throws IOException
	 */
	public Class<?> prerender() throws IOException {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		this.orderItems = new ArrayList<Integer>();
		int cnt = 0;
		for (ProcessDetailsDto pdDto : this.processDetailsItems) {
			if (pdDto.isDeleteFlg()) {
				continue;
			}
			cnt++;
			this.orderItems.add(cnt);
		}

		//レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * 設定ボタン処理
	 * @return
	 */
	public Class<?> doSetValue() {

		if (this.processDetailsItems != null && this.processDetailsItems.size() > 0) {
			// 1つでも設定されているかチェック
			boolean settingFlg = false;
			//削除されていない行の有無
			boolean existsFlg = false;
			for (ProcessDetailsDto pdDto : this.processDetailsItems) {
				pdDto.setMoneyDivisionKbn(this.mdKbn);
				if (pdDto.isDeleteFlg()) {
					continue;
				}
				existsFlg = true;
				if (HmConst.MONEY_DIVISION_PRICE.equals(this.mdKbn)) {
					// 金額設定の場合
					if (pdDto.getMoney() != null) {
						settingFlg = true;
						break;
					}
				} else {
					// 分配率設定の場合
					if (pdDto.getDivision() != null) {
						settingFlg = true;
						break;
					}
				}
			}
			//スコアの入力有無
			boolean existsScoreFlg = false;
			for (ProcessDetailsDto pdDto : this.processDetailsItems) {
				if (pdDto.isDeleteFlg()) {
					continue;
				}
				if (pdDto.getWorkPoint() != null) {
					existsScoreFlg = true;
				}
			}
			if (settingFlg) {

				// 1つでも設定されている場合、合計チェック
				int price = 0;
				int div = 0;
				for (ProcessDetailsDto pdDto : this.processDetailsItems) {
					if (pdDto.isDeleteFlg()) {
						continue;
					 }
					if (HmConst.MONEY_DIVISION_PRICE.equals(this.mdKbn)) {
						// 金額設定の場合
						if (pdDto.getMoney() != null) {
							price += pdDto.getMoney();
						} else {
							pdDto.setMoney(0);
						}
						pdDto.setMoneyDivision(pdDto.getMoney());
						pdDto.setMoneyDivisionKbn(HmConst.MONEY_DIVISION_PRICE);
					} else {
						// 分配率設定の場合
						if (pdDto.getDivision() != null) {
							div += pdDto.getDivision();
						} else {
							pdDto.setDivision(0);
						}
						pdDto.setMoneyDivision(pdDto.getDivision());
						pdDto.setMoneyDivisionKbn(HmConst.MONEY_DIVISION_PERCENT);
					}
				}
				if (HmConst.MONEY_DIVISION_PRICE.equals(this.mdKbn)) {
					 if (price != this.gddGoodsPrice) {
						 //エラーメッセージ
						 this.facesMessageHelper.addErrorMessage("Eapp1269");
						 return null;
					 }
				} else {
					 if (div != 100) {
						 //エラーメッセージ
						 this.facesMessageHelper.addErrorMessage("Eapp1270");
						 return null;
					 }
				}


			} else {
				//金額、スコアが両方とも入力されていない
				if (existsFlg && !existsScoreFlg) {
    				this.facesMessageHelper.addErrorMessage("Eapp1271");
    				return null;
				}
			}
			//スコアが一つでも入力されていれば、未入力は0
			if (existsScoreFlg) {
    			for (ProcessDetailsDto pdDto : this.processDetailsItems) {
    				if (pdDto.isDeleteFlg()) {
    					continue;
    				}
    				if (pdDto.getWorkPoint() == null) {
    					pdDto.setWorkPoint(0);
    				}
    			}
			}

    		//分配率を消したのに残る現象の対応
    		for (ProcessDetailsDto processDetailsDto : this.processDetailsItems) {
				if (processDetailsDto.isDeleteFlg()) {
					continue;
				}
    			//円
    			if (HmConst.MONEY_DIVISION_PRICE.equals(processDetailsDto.getMoneyDivisionKbn())) {
    				if (processDetailsDto.getMoney() == null) {
    					processDetailsDto.setMoneyDivision(null);
    				}
    			} else {
    			//%
    				if (processDetailsDto.getDivision() == null) {
    					processDetailsDto.setMoneyDivision(null);
    				}
    			}

    		}
		}


		//並び替え
		Collections.sort(this.processDetailsItems, new ProcessDetailsComparator());

		if (HmConst.REGISTER_ALL.equals(this.gdsGoodsPriceFlg)) {
			// 一括の場合
			if (this.editKbn == null) {
				// ifを抜ける。
				return null;
			} else if (this.editKbn == 0) {
				return Hmma02401Page.class;
			} else {
				return Hmma02403Page.class;
			}
		} else {
			this.goodsDetailsItems.get(this.goodsDetailsIndex).setProcessDetailsItems(this.processDetailsItems);
			this.processDetailsItems = null;
			// 店舗別設定の場合
			return Hmma02406Page.class;
		}
	}

	private class ProcessDetailsComparator implements Comparator<ProcessDetailsDto> {
		public int compare(ProcessDetailsDto pdDto1, ProcessDetailsDto pdDto2) {
	        if (pdDto1.getDispOrder() > pdDto2.getDispOrder()) {
	            return 1;

	        } else if (pdDto1.getDispOrder() == pdDto2.getDispOrder()) {
	            return 0;

	        } else {
	            return -1;

	        }
		}
	}

	/**
	 * 遷移元画面に遷移
	 * @return
	 */
	public Class<?> doBack() {

		//バックアップから戻す。
		this.processDetailsItems = this.processDetailsItemsBackup;

		if (HmConst.REGISTER_ALL.equals(this.gdsGoodsPriceFlg)) {
			// 一括の場合
			if (this.editKbn == null) {
				// ifを抜ける。
				return null;
			} else if (this.editKbn == 0) {
				return Hmma02401Page.class;
			} else {
				return Hmma02403Page.class;
			}
		} else {
			// 店舗別設定の場合
			return Hmma02406Page.class;
		}
	}

	/**
	 * 削除
	 * @return
	 */
	public Class<?> doDelete() {

		if (this.processDetailsItems != null
				&& this.processDetailsItems.get(processDetailsIndex) != null) {

			this.processDetailsItems.get(processDetailsIndex).setDeleteFlg(true);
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
	 * 削除するボタンオンクリックイベント
	 * @return
	 */
	public String getDoDeleteLinkOnclick() {
		return "linkSubmit('includeChildBody:hmma02406aForm:processDetailsItems:" + this.processDetailsIndex + ":doDelete');";
	}

	/**
	 * 工程追加画面遷移
	 * @return
	 */
	public Class<?> doHmma02406b() {
		return Hmma02406bPage.class;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

	public String getInputMoneyStyle() {
		if (HmConst.MONEY_DIVISION_PRICE.equals(this.mdKbn)) {
			return "display: inline;";
		} else {
			return "display: none;";
		}
	}

	public String getInputDivisionStyle() {
		if (HmConst.MONEY_DIVISION_PERCENT.equals(this.mdKbn)) {
			return "display: inline;";
		} else {
			return "display: none;";
		}
	}
}
