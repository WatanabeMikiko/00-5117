package jp.co.groony.hm.web.hmma.hmma024;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.NumberLength;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ProcessRoundDto;

/**
 * コースチケット商品工数分配率設定
 * 
 * @author shrinidhi
 */
public class Hmma02406cPage extends Hmma024Page {

	/*----------------------------------------------*/
	/* 画面入力項目 */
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
	@NumberConverter(pattern = "#,###")
	@PageScope
	public Integer money;
	/**
	 * 分配率
	 */
	@NumberLength(integralMax = 3)
	@PageScope
	public Integer division;
	/**
	 * 作業ポイント
	 */
	@NumberLength(integralMax = 3)
	@PageScope
	public Integer workPoint;
	/**
	 * 削除フラグ
	 */
	@PageScope
	public Boolean deleteFlg;

	/**
	 * 金額分配率（1:円、2:%）
	 */
	@PageScope
	public Integer mdKbn;

	/*----------------------------------------------*/
	/* 画面表示項目 */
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

	/**
	 * 施術名称
	 */
	@PageScope
	public String ctdName;

	/**
	 * 利用金額
	 */
	@PageScope
	public Integer availablePrice;

	/*----------------------------------------------*/
	/* 画面保持項目 */
	/*----------------------------------------------*/
	/**
	 * 店舗コード
	 */
	@SubapplicationScope
	public Integer pdOfficeCd;

	/**
	 * 工程回目リスト
	 */
	@SubapplicationScope
	public List<ProcessRoundDto> processRoundItemsBackup;

	/*----------------------------------------------*/
	/* 画面制御項目 */
	/*----------------------------------------------*/

	/**
	 * 工程回目リスト
	 */
	@PageScope
	public List<ProcessRoundDto> processRoundItems;

	/**
	 * 工程詳細Index
	 */
	@PageScope
	public int processRoundIndex;

	/**
	 * 会計時に金額入力か金額固定か
	 */
	@PageScope
	public boolean priceInputFlg;

	/*----------------------------------------------*/
	/* メンバ変数 / */
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public Hmma02406cLogic hmma02406cLogic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma02406c";

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if (!this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)) {
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		if (0 == this.processRoundEditKbn || 2 == this.processRoundEditKbn || 3 == this.processRoundEditKbn) {
			if (null != this.courseTicketsDetailsDto) {
				this.ctdName = this.courseTicketsDetailsDto.getCtdName();
				this.availablePrice = this.courseTicketsDetailsDto.getAvailablePrice();
				this.processRoundItems = this.courseTicketsDetailsDto.getProcessRoundItems();
			}
		} else {
			if (null != this.courseTicketsDetailsDtoDispItems.get(this.courseTicketsDetailsDtoDispIndex)) {
				this.ctdName = this.courseTicketsDetailsDtoDispItems.get(this.courseTicketsDetailsDtoDispIndex).getCtdName();
				this.availablePrice = this.courseTicketsDetailsDtoDispItems.get(this.courseTicketsDetailsDtoDispIndex).getAvailablePrice();
				this.processRoundItems = this.courseTicketsDetailsDtoDispItems.get(this.courseTicketsDetailsDtoDispIndex).getProcessRoundItems();
			}
		}

		if (this.processRoundItems != null && !this.processRoundItems.isEmpty()) {
			this.mdKbn = this.processRoundItems.get(0).getMoneyDivisionKbn();
		} else {
			this.mdKbn = HmConst.MONEY_DIVISION_PRICE;
		}

		if (this.processRoundItems == null) {
			this.processRoundItems = new ArrayList<ProcessRoundDto>();
		}
		// バックアップ
		boolean updBackup = true;
		for (ProcessRoundDto prDto : this.processRoundItems) {
			if (prDto.getMoneyDivision() == null) {
				updBackup = false;
			}
		}
		if (updBackup) {
			this.processRoundItemsBackup = new ArrayList<ProcessRoundDto>(this.processRoundItems);
		}

		// 会計時に金額入力ならば分配率は％のみ入力可
		// 一括
		if (HmConst.REGISTER_ALL.equals(this.gdsCourseTicketPriceFlg)) {
			this.priceInputFlg = this.gddPriceInputFlg;
			// 店舗ごと
		}
		if (this.priceInputFlg) {
			this.mdKbn = HmConst.MONEY_DIVISION_PERCENT;
		}

		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() {
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		this.orderItems = new ArrayList<Integer>();
		int cnt = 0;
		for (ProcessRoundDto pdDto : this.processRoundItems) {
			if (pdDto.isDeleteFlg()) {
				continue;
			}
			cnt++;
			this.orderItems.add(cnt);
		}

		// レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * 設定ボタン処理
	 * 
	 * @return
	 */
	public Class<?> doSetValue() {

		if (this.processRoundItems != null && !this.processRoundItems.isEmpty()) {
			// 1つでも設定されているかチェック
			boolean settingFlg = false;
			// 削除されていない行の有無
			boolean existsFlg = false;
			for (ProcessRoundDto pdDto : this.processRoundItems) {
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
			// スコアの入力有無
			boolean existsScoreFlg = false;
			for (ProcessRoundDto pdDto : this.processRoundItems) {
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
				for (ProcessRoundDto pdDto : this.processRoundItems) {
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
					if (price != this.availablePrice) {
						// エラーメッセージ
						this.facesMessageHelper.addErrorMessage("Eapp1269");
						return null;
					}
				} else {
					if (div != 100) {
						// エラーメッセージ
						this.facesMessageHelper.addErrorMessage("Eapp1270");
						return null;
					}
				}

			} else {
				// 金額、スコアが両方とも入力されていない
				if (existsFlg && !existsScoreFlg) {
					this.facesMessageHelper.addErrorMessage("Eapp1271");
					return null;
				}
			}
			// スコアが一つでも入力されていれば、未入力は0
			if (existsScoreFlg) {
				for (ProcessRoundDto pdDto : this.processRoundItems) {
					if (pdDto.isDeleteFlg()) {
						continue;
					}
					if (pdDto.getWorkPoint() == null) {
						pdDto.setWorkPoint(0);
					}
				}
			}

			// 分配率を消したのに残る現象の対応
			for (ProcessRoundDto processRoundDto : this.processRoundItems) {
				if (processRoundDto.isDeleteFlg()) {
					continue;
				}
				// 円
				if (HmConst.MONEY_DIVISION_PRICE.equals(processRoundDto.getMoneyDivisionKbn())) {
					if (processRoundDto.getMoney() == null) {
						processRoundDto.setMoneyDivision(null);
					}
				} else {
					// %
					if (processRoundDto.getDivision() == null) {
						processRoundDto.setMoneyDivision(null);
					}
				}

			}
		}

		// 並び替え
		Collections.sort(this.processRoundItems, new ProcessRoundComparator());

		if (0 == this.processRoundEditKbn) {
			if (null != this.courseTicketsDetailsDto) {
				this.courseTicketsDetailsDto.setProcessRoundItems(this.processRoundItems);
			}

			return Hmma02470Page.class;
		} else if (1 == this.processRoundEditKbn) {
			if (null != this.courseTicketsDetailsDtoDispItems.get(this.courseTicketsDetailsDtoDispIndex)) {
				this.courseTicketsDetailsDtoDispItems.get(this.courseTicketsDetailsDtoDispIndex)
						.setProcessRoundItems(this.processRoundItems);
			}

			return Hmma02470Page.class;
		} else if (2 == this.processRoundEditKbn) {
			if (null != this.courseTicketsDetailsDto) {
				this.courseTicketsDetailsDto.setProcessRoundItems(this.processRoundItems);
			}

			return Hmma02401Page.class;
		} else if (3 == this.processRoundEditKbn) {
			if (null != this.courseTicketsDetailsDto) {
				this.courseTicketsDetailsDto.setProcessRoundItems(this.processRoundItems);
			}

			return Hmma02403Page.class;
		}

		return null;
	}

	private class ProcessRoundComparator implements Comparator<ProcessRoundDto> {
		public int compare(ProcessRoundDto pdDto1, ProcessRoundDto pdDto2) {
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
	 * 
	 * @return
	 */
	public Class<?> doBack() {

		// バックアップから戻す。
		this.processRoundItems = this.processRoundItemsBackup;

		switch (this.processRoundEditKbn) {
		case 0:
		case 2:
		case 3:
			if (null != this.courseTicketsDetailsDto) {
				this.courseTicketsDetailsDto.setProcessRoundItems(this.processRoundItems);
			}
			break;
		case 1:
			if (null != this.courseTicketsDetailsDtoDispItems.get(this.courseTicketsDetailsDtoDispIndex)) {
				this.courseTicketsDetailsDtoDispItems.get(this.courseTicketsDetailsDtoDispIndex)
						.setProcessRoundItems(this.processRoundItems);
			}
			break;

		default:
			break;
		}

		switch (this.processRoundEditKbn) {
		case 0:
		case 1:
			return Hmma02470Page.class;
		case 2:
			return Hmma02401Page.class;
		case 3:
			return Hmma02403Page.class;

		default:
			break;
		}

		return null;
	}

	/**
	 * 削除
	 * 
	 * @return
	 */
	public Class<?> doDelete() {

		if (this.processRoundItems != null && this.processRoundItems.get(processRoundIndex) != null) {

			this.processRoundItems.get(processRoundIndex).setDeleteFlg(true);
		}
		return null;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * 
	 * @return
	 */
	public String getLayout() {
		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 削除するボタンオンクリックイベント
	 * 
	 * @return
	 */
	public String getDoDeleteLinkOnclick() {
		return "linkSubmit('includeChildBody:hmma02406cForm:processRoundItems:" + this.processRoundIndex
				+ ":doDelete');";
	}

	/**
	 * 工程追加画面遷移
	 * 
	 * @return
	 */
	public Class<?> doHmma02406d() {
		return Hmma02406dPage.class;
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ */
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
