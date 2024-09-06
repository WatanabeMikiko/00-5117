package jp.co.groony.hm.web.hmma.hmma024;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsSpecificEquipmentDto;
import jp.co.groony.hm.dto.MonthlyMembershipFeeGoodsDetailsDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.util.GrStr;

/**
 * 月会費詳細設定
 * 
 */
public class Hmma024E4Page extends Hmma024Page {
	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

	/**
	 * 追加行数
	 */
	@PageScope
	@Length(maximum = 2, target = "doAddRow")
	@Required(target = "doAddRow")
	public Integer addRows;
	
	/**
	 * 月会費詳細リスト
	 */
	@SubapplicationScope
	public List<MonthlyMembershipFeeGoodsDetailsDto> monthlyMembershipFeeGoodsDetailsDtoDispItems;
	/**
	 * 削除チェック
	 */
	@PageScope
	public boolean delflg;

	/**
	 * 回目
	 */
	@PageScope
	public Integer roundNo;
	
	/**
	 * 施術名称
	 */
	@PageScope
	@Length(maximum = 200, target = "doSetValue")
	@Required(target = "doSetValue")
	public String smmfgName;

	/**
	 * 施術略称
	 */
	@SubapplicationScope
	@Length(maximum = 2, target = "doSetValue")
	public String abbreviateSmmfgname;

	/**
	 * 施術時間
	 */
	@PageScope
	@LongRange(minimum = 0, maximum = 1440, target = "doSetValue")
	@Required(target = "doSetValue")
	public Integer workingMins;

	/**
	 * 利用金額
	 */
	@NumberLength(integralMax = 6, target = "doSetValue")
	@Required(target = "doSetValue")
	public Integer avalablePrice;
	
	/**
	 * 利用回数/月間
	 */
	@SubapplicationScope
	public Integer usageFrequency;

	/**
	 * 最低施術間隔（日数）
	 */
	@PageScope
	@NumberLength(integralMax = 6, target = "doSetValue")
	public Integer medicalIntervalDays;

	/**
	 * 一括入力 施術名称
	 */
	@PageScope
	@Length(maximum = 200, target = "doCopyAll")
	public String smmfgNameCopy;

	/**
	 * 一括入力 施術略称
	 */
	@PageScope
	@Length(maximum = 2, target = "doCopyAll")
	public String abbreviateSmmfgnameCopy;

	/**
	 * 一括入力 施術時間
	 */
	@PageScope
	@LongRange(minimum = 0, maximum = 1440, target = "doCopyAll")
	public Integer workingMinsCopy;

	/**
	 * 一括入力 利用金額
	 */
	@PageScope
	@NumberLength(integralMax=6, target="doCopyAll")
	public Integer avalablePriceCopy;

	/**
	 * 一括入力 最低施術間隔（日数）
	 */
	@PageScope
	@NumberLength(integralMax = 6, target = "doCopyAll")
	public Integer medicalIntervalDaysCopy;

	/**
	 * 月会費詳細リストインデックス
	 */
	@PageScope
	public int monthlyMembershipFeeGoodsDetailsDtoDispIndex;

	/**
	 * サブスクリプションフラグ
	 */
	@SubapplicationScope
	public String subscriptionFlagBackup;
	/**
	 * 月会費詳細リスト（バックアップ）
	 */
	@SubapplicationScope
	public List<MonthlyMembershipFeeGoodsDetailsDto> monthlyMembershipFeeGoodsDetailsDtoItemsBackup;

	/**
	 * 選択特定機材（バックアップ）
	 */
	@SubapplicationScope
	public List<GoodsSpecificEquipmentDto> goodsSpecificEquipmentItemsBackup;

	/**
	 * 初期化フラグ
	 */
	@SubapplicationScope
	public boolean blnInitFlg;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit024E4Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit024E4Index;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page024E4;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg024E4;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum024E4;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg024E4;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg024E4;

	/**
	 * 画面ロジック
	 */
	public transient Hmma024E4Logic hmma024E4Logic;

	/**
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		this.blnInitFlg = true;

		if (monthlyMembershipFeeGoodsDetailsDtoItems == null || monthlyMembershipFeeGoodsDetailsDtoItems.size() == 0) {
			//バックアップ(空)
			this.monthlyMembershipFeeGoodsDetailsDtoItemsBackup = new ArrayList<MonthlyMembershipFeeGoodsDetailsDto>();
			//初期値として1行表示する
			monthlyMembershipFeeGoodsDetailsDtoItems = new ArrayList<MonthlyMembershipFeeGoodsDetailsDto>();
			if(this.usageFrequency == null || this.usageFrequency == 0 ) {
				MonthlyMembershipFeeGoodsDetailsDto mmfgd= new MonthlyMembershipFeeGoodsDetailsDto();
				mmfgd.setRoundNo(1);
				monthlyMembershipFeeGoodsDetailsDtoItems.add(mmfgd);

			}
		} else {
			//バックアップ
			if (this.monthlyMembershipFeeGoodsDetailsDtoItemsBackup == null) {
				this.monthlyMembershipFeeGoodsDetailsDtoItemsBackup = new ArrayList<MonthlyMembershipFeeGoodsDetailsDto>();
				for (MonthlyMembershipFeeGoodsDetailsDto monthlyMembershipFeeGoodsDetailsDto : this.monthlyMembershipFeeGoodsDetailsDtoItems) {
					this.monthlyMembershipFeeGoodsDetailsDtoItemsBackup
							.add(monthlyMembershipFeeGoodsDetailsDto.clone());
				}

			}
		}

		this.serch(false);

		if (this.goodsSpecificEquipmentItems == null && this.goodsDto4Upd != null) {

			this.goodsSpecificEquipmentItems = hmma024E4Logic.getGoodsSpecificEquipmentDtoList(
					this.hansokuUserDto.getCompanyCd(), this.goodsDto4Upd.getGdsGoodsId());
		}

		if (subscriptionUsageCountFlag == true && this.allDataCnt != this.usageFrequency) {
			if (this.addRows == null && this.usageFrequency != null) {
				Integer backUpCnt = monthlyMembershipFeeGoodsDetailsDtoItemsBackup.size();
				if (backUpCnt < usageFrequency && this.allDataCnt < this.usageFrequency) {
					this.addRows = usageFrequency - backUpCnt;
					doAddRow();
				}
				if (backUpCnt > usageFrequency) {
					for (int i = backUpCnt - 1; i >= usageFrequency; i--) {
						monthlyMembershipFeeGoodsDetailsDtoItems.remove(i);
					}
					this.serch(false);
				}
			}

			this.addRows = 1;
		}

		if (this.addRows == null) {
			this.addRows = 1;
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

		//レイアウト情報設定
		this.setInfoForLayout();

		//１ページのデータ件数リストの設定
		if (null == this.pageLimit024E4Items) {
			this.pageLimit024E4Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
			this.pageLimit024E4Items.remove(this.pageLimit024E4Items.size() - 1); /* 100行表示を削る */
		}

		return null;
	}

	/**
	 * 設定ボタン処理
	 * @return
	 */
	@TakeOver(type = TakeOverType.INCLUDE, properties = TAKE_OVER_PROPERTIES_02400 + ","
            + TAKE_OVER_PROPERTIES_024010203 + "," + TAKE_OVER_PROPERTIES_02406070809)
    public Class<?> doSetValue() {
        saveMonthlyMembershipFeeGoodsDetailsDtoDispItems();
        String err = "";
        for (MonthlyMembershipFeeGoodsDetailsDto mmfgDto : this.monthlyMembershipFeeGoodsDetailsDtoItems) {
			if (GrStr.isBlank(mmfgDto.getSmmfgName()) || mmfgDto.getWorkingMins() == null || mmfgDto.getAvalablePrice() == null) {
                if (!"".equals(err)) {
                    err += "、";
                }
                err += mmfgDto.getRoundNo().toString();
            }
        }
        if (!"".equals(err)) {
            Object[] args = { err };
            throw new SRuntimeException("Eapp1312", args);
        }

    	//遷移元画面に遷移
        Class<?> page = null;
        if (this.editKbn == 0) {
            page = Hmma02401Page.class;
            this.usageFrequency = monthlyMembershipFeeGoodsDetailsDtoItems.size();
        } else if (this.editKbn == 1 ) {
            page = Hmma02403Page.class;
           this.usageFrequency = monthlyMembershipFeeGoodsDetailsDtoItems.size();
        }
        if(monthlyMembershipFeeGoodsDetailsDtoItems.size() == 0)
        {
        	 this.usageFrequency =1;
        }
        return page;
    }
	
	/**
	 * 遷移元画面に遷移
	 * @return
	 */
	@TakeOver(type = TakeOverType.INCLUDE, properties = TAKE_OVER_PROPERTIES_02400 + ","
			+ TAKE_OVER_PROPERTIES_024010203 + "," + TAKE_OVER_PROPERTIES_02406070809)
	public Class<?> doBack() {

		//バックアップから戻す。
		this.monthlyMembershipFeeGoodsDetailsDtoItems = null;
		this.monthlyMembershipFeeGoodsDetailsDtoItems = this.monthlyMembershipFeeGoodsDetailsDtoItemsBackup;

		if (this.goodsSpecificEquipmentItemsBackup != null) {
			this.goodsSpecificEquipmentItems = null;
			this.goodsSpecificEquipmentItems = this.goodsSpecificEquipmentItemsBackup;
		}

		//遷移元画面に遷移
		Class<?> page = null;
		if (this.editKbn == null) {

		} else if (this.editKbn == 0) {
			page = Hmma02401Page.class;
		} else if (this.editKbn == 1) {
			page = Hmma02403Page.class;
		}

		return page;
	}

	/**
	 * 範囲指定の一行削除
	 * @throws IOException
	 */
	public Class<?> doDelRow() throws IOException {

		if (monthlyMembershipFeeGoodsDetailsDtoDispItems == null) {
			return null;
		}
		MonthlyMembershipFeeGoodsDetailsDto mmfgDto = monthlyMembershipFeeGoodsDetailsDtoDispItems
				.get(monthlyMembershipFeeGoodsDetailsDtoDispIndex);
		delRow(mmfgDto);
		int idx = 1;
		for (MonthlyMembershipFeeGoodsDetailsDto mmfgDto2 : monthlyMembershipFeeGoodsDetailsDtoItems) {
			mmfgDto2.setRoundNo(idx);
			idx++;
		}
		this.serch(false);

		return null;
	}

	/**
	 * @param ctdDto
	 * @throws IOException
	 */
	private void delRow(MonthlyMembershipFeeGoodsDetailsDto mmfgDto) throws IOException {
		if (goodsSpecificEquipmentItems != null) {
			//対象の特定機材を削除
			Iterator<GoodsSpecificEquipmentDto> iterator = goodsSpecificEquipmentItems.iterator();

			GoodsSpecificEquipmentDto goodsSpecificEquipmentDto = null;
			while (iterator.hasNext()) {
				goodsSpecificEquipmentDto = (GoodsSpecificEquipmentDto) iterator.next();
				if (goodsSpecificEquipmentDto.getRoundNo() != null
						&& goodsSpecificEquipmentDto.getRoundNo() == mmfgDto.getRoundNo()) {
					iterator.remove();
				}
				goodsSpecificEquipmentDto = null;
			}

			for (GoodsSpecificEquipmentDto forGoodsSpecificEquipmentDto : this.goodsSpecificEquipmentItems) {
				//削除した施術以下の特定機材を繰り上げる
				if (forGoodsSpecificEquipmentDto.getRoundNo() > mmfgDto.getRoundNo()) {
					forGoodsSpecificEquipmentDto.setRoundNo(forGoodsSpecificEquipmentDto.getRoundNo() - 1);
				}
			}
		}

		for (MonthlyMembershipFeeGoodsDetailsDto mmfgDto2 : monthlyMembershipFeeGoodsDetailsDtoItems) {
			if (mmfgDto.getRoundNo().equals(mmfgDto2.getRoundNo())) {
				monthlyMembershipFeeGoodsDetailsDtoItems.remove(mmfgDto2);
				break;
			}
		}
		saveMonthlyMembershipFeeGoodsDetailsDtoDispItems();
	}

	/**
	 * 範囲指定の一行追加
	 * @return
	 */
	public Class<?> doAddRow() {

		if (this.addRows != null) {
			for (int i = 0; i < this.addRows; i++) {
				if (monthlyMembershipFeeGoodsDetailsDtoItems.size() >= 99) {
					FacesMessageUtil.addInfoMessage("Wapp1256");
					break;
				}
				monthlyMembershipFeeGoodsDetailsDtoItems.add(new MonthlyMembershipFeeGoodsDetailsDto());
				monthlyMembershipFeeGoodsDetailsDtoItems.get(monthlyMembershipFeeGoodsDetailsDtoItems.size() - 1)
						.setRoundNo(monthlyMembershipFeeGoodsDetailsDtoItems.size());
			}
		}
		saveMonthlyMembershipFeeGoodsDetailsDtoDispItems();
		this.serch(false);

		return null;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout() {

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 行を削除するオンクリックイベント
	 * @return
	 */
	public String getdoDelRowLinkOnclick() {

		return "linkSubmit('includeChildBody:hmma024E4Form:monthlyMembershipFeeGoodsDetailsDtoDispItems:" + monthlyMembershipFeeGoodsDetailsDtoDispIndex + ":doDelRow');";
	}

	/**
	 * 行削除可能か否か
	 * @return
	 */
	public boolean isRowDelAble() {

		//一行しかない場合は不可
		if (monthlyMembershipFeeGoodsDetailsDtoItems != null) {
			if (monthlyMembershipFeeGoodsDetailsDtoItems.size() > 1) {
				return true;
			}
		}

		return false;
	}

	/**
	 * 行追加可能か否か
	 * @return
	 */
	public boolean isRowAddAble() {

		if (monthlyMembershipFeeGoodsDetailsDtoItems != null) {
			if (monthlyMembershipFeeGoodsDetailsDtoItems.size() >= 99 ) {
				return false;
			}
		}

		return true;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		saveMonthlyMembershipFeeGoodsDetailsDtoDispItems();
		return Hmma024E4Page.class;
	}

	/**
	 * 入力項目保存
	 *
	 *
	 */
	private void saveMonthlyMembershipFeeGoodsDetailsDtoDispItems() {
		for (MonthlyMembershipFeeGoodsDetailsDto mmfgDispDto : this.monthlyMembershipFeeGoodsDetailsDtoDispItems) {
			for (MonthlyMembershipFeeGoodsDetailsDto mmfgDto : this.monthlyMembershipFeeGoodsDetailsDtoItems) {
				if (mmfgDispDto.getRoundNo().equals(mmfgDto.getRoundNo())) {
					mmfgDto.setSmmfgName(mmfgDispDto.getSmmfgName());
					mmfgDto.setAbbreviateSmmfgName(mmfgDispDto.getAbbreviateSmmfgName());
					mmfgDto.setWorkingMins(mmfgDispDto.getWorkingMins());
					mmfgDto.setAvalablePrice(mmfgDispDto.getAvalablePrice());
					mmfgDto.setMedicalIntervalDays(mmfgDispDto.getMedicalIntervalDays());
					break;
				}
			}
		}
	}

	/**
	 * ページ番号ゲッター
	 */
	@Override
	public void setPageNum(int pageNum) {
		this.pageNum024E4 = pageNum;
	}

	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum() {
		return this.pageNum024E4;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {

		return this.pageLimit024E4;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit024E4 = pageLimit;
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if (null == this.pageItems || 0 == this.pageItems.size()) {
			return "movePage024('024E4','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto = this.pageItems.get(this.pageIndex);

		return "movePage024('024E4','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if (null == this.pageItems || 0 == this.pageItems.size()) {
			return "movePage024('024E4','doMoveSelfPage',0,false,false,false,false,false,0);";
		}

		PageMoveDto pageMoveDto = this.pageItems.get(this.pageIndex);

		return "movePage024('024E4','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,false,false,0);";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage024('024E4','doMoveSelfPage',0,false,false,false,false,true," + this.lastPageNum + ");";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage024('024E4','doMoveSelfPage',0,false,false,false,false,true," + this.lastPageNum + ");";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return "linkSubmit('includeChildBody:hmma024E4Form:pageLimit024E4Items:" + this.pageLimit024E4Index
				+ ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto = this.pageLimit024E4Items.get(this.pageLimit024E4Index);

		this.pageLimit024E4 = formListDto.getValue();

		saveMonthlyMembershipFeeGoodsDetailsDtoDispItems();

		this.serch(true);

		return null;
	}

	/**
	 * 表示対象検索
	 *
	 *
	 * @param initPageFlg
	 */
	private void serch(final boolean initPageFlg) {

		// ページ遷移操作情報セット
		this.settingPageNumInfo();
		// 全件数取得
		this.allDataCnt = this.monthlyMembershipFeeGoodsDetailsDtoItems.size();

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);
		// 商品一覧の取得（ページ単位）
		this.monthlyMembershipFeeGoodsDetailsDtoDispItems = this.hmma024E4Logic
				.getMonthlyMembershipFeeGoodsDetailsDtoDispItems(this);
	}

	/**
	 * 削除ボタン処理
	 * @return
	 */
	public Class<?> doDelete() throws Exception {

		saveMonthlyMembershipFeeGoodsDetailsDtoDispItems();

		for (MonthlyMembershipFeeGoodsDetailsDto mmfgDto : this.monthlyMembershipFeeGoodsDetailsDtoDispItems) {
			if (mmfgDto.isDelflg()) {
				delRow(mmfgDto);
			}
		}
		int idx = 1;
		for (MonthlyMembershipFeeGoodsDetailsDto mmfgDto2 : monthlyMembershipFeeGoodsDetailsDtoItems) {
			mmfgDto2.setRoundNo(idx);
			idx++;
		}
		this.serch(false);

		return null;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page024E4 == null ? 0 : this.page024E4;
		this.clkPrevFlg = this.clkPrevFlg024E4 == null ? false : this.clkPrevFlg024E4;
		this.clkNextFlg = this.clkNextFlg024E4 == null ? false : this.clkNextFlg024E4;
		this.clkLastFlg = this.clkLastFlg024E4 == null ? false : this.clkLastFlg024E4;
		this.lastPageNum = this.lastPageNum024E4 == null ? 0 : this.lastPageNum024E4;

		this.page024E4 = null;
		this.clkPrevFlg024E4 = null;
		this.clkNextFlg024E4 = null;
		this.clkLastFlg024E4 = null;
		this.lastPageNum024E4 = null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto = this.pageLimit024E4Items.get(this.pageLimit024E4Index);

		if (null == this.pageLimit024E4) {
			return "";
		}

		if (Integer.parseInt(this.pageLimit024E4) == Integer.parseInt(formListDto.getValue())) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 全てコピーする
	 * @return
	 * @throws Exception
	 */
	public Class<?> doCopyAll()throws Exception {

		saveMonthlyMembershipFeeGoodsDetailsDtoDispItems();

		for (MonthlyMembershipFeeGoodsDetailsDto mmfgDto2: monthlyMembershipFeeGoodsDetailsDtoItems) {
			//施術名称
			if (!GrStr.isBlank(smmfgNameCopy)) {
				mmfgDto2.setSmmfgName(smmfgNameCopy);
			}
			//施術略称
			if (!GrStr.isBlank(abbreviateSmmfgnameCopy)) {
				mmfgDto2.setAbbreviateSmmfgName(abbreviateSmmfgnameCopy);
			}
			//施術時間（分）
			if (workingMinsCopy != null) {
				mmfgDto2.setWorkingMins(workingMinsCopy);
			}
			// 利用金額
			if (avalablePriceCopy != null) {
				mmfgDto2.setAvalablePrice(avalablePriceCopy);
			}
			// 最低施術間隔（日数）
			if (medicalIntervalDaysCopy != null) {
				mmfgDto2.setMedicalIntervalDays(medicalIntervalDaysCopy);
			}
		}
		this.serch(false);

		return null;
	}
}
