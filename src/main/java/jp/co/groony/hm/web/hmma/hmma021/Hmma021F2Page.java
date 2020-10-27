/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.File;
import java.io.IOException;
import java.sql.Date;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Map;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.SalesSKey;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsGroupDto;
import jp.co.groony.hm.dto.HikakuJissekiDto;
import jp.co.groony.hm.dto.HikakuJissekiSubDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.logic.GoodsGroupLogic;
import jp.co.groony.hm.logic.HmCsvByAllStoreGoodsImpl;
import jp.co.groony.hm.logic.HmCsvInterface;
import jp.co.groony.hm.logic.HmCsvLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * 商品別売上集計表－月別
 *
 * @author T.Ohuchi
 */
public class Hmma021F2Page extends Hmma021Page {

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma021_hmma021F2";

	/*----------------------------------------------*/
	/* 画面表示項目 */
	/*----------------------------------------------*/

	/**
	 * 年リスト（売上データ初年度～現年度まで）
	 */
	@PageScope
	public List<FormListDto> yearItems;

	/**
	 * 年リスト 表示ラベル
	 */
	@PageScope
	public String label;

	/**
	 * 年リスト 表示開始位置
	 */
	@PageScope
	public Integer calendarDispIndex;

	/**
	 * 内訳選択表示月('yyyy-MM')
	 */
	@PageScope
	public String selMonthlyDsp;

	// ↓↓↓↓↓↓↓↓比較表期間↓↓↓↓↓↓↓↓
	/**
	 * 基準期間
	 */
	@PageScope
	public String hikakuDate1;
	// ↑↑↑↑↑↑↑↑比較表期間↑↑↑↑↑↑↑↑

	// ↓↓↓↓↓↓↓↓内訳一覧↓↓↓↓↓↓↓↓

	/**
	 * 検索条件項目（商品グループリスト）
	 */
	@PageScope
	public List<FormListDto> schGoodsGroupItems;

	// ↓↓↓↓↓↓↓↓内訳一覧↓↓↓↓↓↓↓↓
	/**
	 * 比較表のIndex
	 */
	@PageScope
	public int hikakuIndex;

	/**
	 * 比較表リスト
	 */
	@PageScope
	public List<HikakuJissekiDto> hikakuItems;

	@PageScope
	public HikakuJissekiDto hikaku;

	@PageScope
	public List<HikakuJissekiSubDto> srSalesTotalCntsItems;

	@PageScope
	public HikakuJissekiSubDto srSalesTotalCnts;

	/**
	 * 商品グループ売上リスト(可変） インデックス
	 */
	@PageScope
	public int srSalesTotalCntIndex;

	@PageScope
	public HikakuJissekiDto srSalesTotalCnt;

	// -----比較リスト内項目START------
	/**
	 * 売上データの有り無し（リンク判断に使用） true:データ有り false:データ無し
	 */
	@PageScope
	public boolean dataFlg;
	/**
	 * リスト区分コード（汎用マスターと商品コード共通）
	 */
	@PageScope
	public String kbnCd;

	/**
	 * リスト区分名
	 */
	@PageScope
	public String kbnName;

	/**
	 * リスト区分名（文字数カット）
	 */
	@PageScope
	public String kbnCutNameDsp;

	/**
	 * 基準１列目（販売数）
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salCnt1;

	/**
	 * 基準１列目（売上合計）
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salTotal1;

	/**
	 * ２列目（販売数）
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salCnt2;

	/**
	 * ２列目（売上合計）
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0;▲#,##0")
	public Long salTotal2;

	/**
	 * ２列目（比較割合）
	 */
	@PageScope
	public Integer salPercent2;

	// -----比較リスト内項目END------

	// ↑↑↑↑↑↑↑内訳一覧↑↑↑↑↑↑↑

	/*----------------------------------------------*/
	/* 画面制御項目 */
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面保持項目 */
	/*----------------------------------------------*/
	/**
	 * 比較月１検索キー
	 */
	@PageScope
	public SalesSKey skey1;
	/**
	 * 月間リスト選択した事を示すフラグ（年リストOR月リスト）
	 */
	@PageScope
	public boolean monthlySelected;

	/**
	 * 検索条件をリスト内から選択した事を示すフラグ(表示件数)
	 */
	@PageScope
	public boolean listSelected;

	/**
	 * 一覧絞込みキー（商品グループ）
	 */
	@SubapplicationScope
	@Required
	public String schGoodsGroup;

	/**
	 * 商品名カットサイズ
	 */
	@PageScope
	public Integer cutGdsGoodsNameSize;
	// /**
	// * 比較最大値1
	// */
	// @PageScope
	// public Long max1;
	// /**
	// * 比較最大値2
	// */
	// @PageScope
	// public Long max2;

	/*----------------------------------------------*/
	/* 検索条件 追加 20140404 T.Ohuchi */
	/*----------------------------------------------*/
	// /**
	// * 一覧タイトル（可変）販売数
	// */
	// private String thUriCnt;
	//
	// /**
	// * 一覧タイトル（可変）売上高合計
	// */
	// private String thUriTotal;

	/**
	 * 店舗グループインデックス
	 */
	@PageScope
	public Integer tenpoGroup021F2Index;

	/**
	 * 店舗グループリスト
	 */
	@PageScope
	public List<HikakuJissekiDto> tenpoGroup021F2Items;

	/**
	 * 店舗グループインデックス タイトル
	 */
	@PageScope
	public Integer title021F2Index;

	/**
	 * 店舗グループリスト タイトル
	 */
	@PageScope
	public List<HikakuJissekiDto> title021F2Items;

	/**
	 * 店舗グループ会社コード
	 */
	@PageScope
	public Integer thCompanyCdTenpo;

	/**
	 * 店舗グループオフィスコード
	 */
	@PageScope
	public Integer thOfficeCd;

	/**
	 * 店舗グループNO
	 */
	@PageScope
	public Integer thTenpoGroupNo;

	/**
	 * 店舗グループ名
	 */
	@PageScope
	public String tenpoGroupName;

	/**
	 * 店舗グループ名
	 */
	@PageScope
	public String thTenpoGroupName;

	/**
	 * 店舗グループ区分（全店：0、単独：1）
	 */
	@PageScope
	public String thTenpoGroupKbn;

	/**
	 * 商品一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum021F2;

	/**
	 * 店舗グループ単位表示フラグ
	 */
	@PageScope
	public boolean groupFlg = true;

	/*----------------------------------------------*/
	/* PDF印刷 */
	/*----------------------------------------------*/
	/**
	 * pdfのプリント時にtrue、画面のonroadでpdfを表示する（PDF印刷）
	 */
	@PageScope
	public boolean pdfPrintFlg = false;

	/**
	 * ユーザデータURL（PDF印刷）
	 */
	@PageScope
	public String hmDataUrl = "";

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma021F2Logic hmma021F2Logic;

	/**
	 * 商品グループ共通ロジック
	 */
	public GoodsGroupLogic goodsGroupLogic;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> initialize() throws IOException, Exception {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)) {
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		// 画面入力パラメータチェック
		if (null == this.hansokuUserDto.getCompanyCd())
			throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		// //戻り値セット
		// this.windowRetPage2 = Hmma02115Page.class;
		// 年リスト取得
		this.yearItems = this.hmma021F2Logic.getYearFormList(this.hansokuUserDto.getCompanyCd());
		// 初期年取得(現年)
		if (null == this.year)
			this.year = Integer.valueOf(GrDate.timestampToStr(GrDate.getSysTimestamp(), "yyyy"));
		// 初期月取得(現月)
		if (null == this.month)
			this.month = Integer.valueOf(GrDate.timestampToStr(GrDate.getSysTimestamp(), "MM"));
		if (this.isThisMonth() && GrDate.getNowDay() == 1) {
			if (this.month == 1) {
				this.month = 12;
				this.year -= 1;
			} else {
				this.month -= 1;
			}
		}

		// 店舗グループセット
		this.initTenpoGroup(true);

		// 商品グループリストの設定
		if (null == this.schGoodsGroupItems) {

			// 選択中の単独店舗グループコードから店舗コード取得
			// this.schGoodsGroupItems =
			// this.goodsGroupLogic.getFormList2(this.getHansokuUserDto().getCompanyCd(),
			// this.getHansokuUserDto().getTenpoGroupNo());
			// this.schGoodsGroupItems =
			// this.goodsGroupLogic.getFormList2(this.getHansokuUserDto().getCompanyCd(),
			// Integer.parseInt(this.schTenpoGroup));
			// 商品グループ取得（表の項目名部分で使用と月間売上実績に設定時のエラーチェックに使用）
			this.schGoodsGroupItems = this.goodsGroupLogic.convFormList(readCSVFileGoodsGroup(this.year, this.month));

		}

		if (schGoodsGroup == null && this.schGoodsGroupItems != null && this.schGoodsGroupItems.size() > 0) {
			schGoodsGroup = schGoodsGroupItems.get(0).getValue();
		}

		// テンポラリフォルダ(tmpFolder)にパスを設定
		this.setTmpFolder();

		return null;
	}

	/**
	 * 描画前処理
	 *
	 * @return
	 * @throws IOException
	 */
	public Class<?> prerender() throws IOException {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		// 2010/10/05 hamada add
		setschGoodsGroupItems();

		// //カレンダー日付選択時処理
		// if( true == this.monthlySelected ) {
		// //比較表取得
		// this.hikakuSet();
		// }

		// 表示件数リスト選択時処理
		if (true == this.listSelected) {
			this.setTenpoGroupName(); // //選択店舗グループ名取得
			// this.hikakuSet();
		}

		// 比較表項目セット
		this.hikakuSet();

		this.monthlySelected = false;
		this.listSelected = false;

		// レイアウト情報設定
		this.setInfoForLayout();

		// カレンダー初期位置設定
		this.setCalendarDispIndex();

		return null;
	}

	private void setschGoodsGroupItems() {
		// 選択中の単独店舗グループコードから店舗コード取得

		if (null != this.schTenpoGroup) {
			this.schGoodsGroupItems = this.goodsGroupLogic.getFormList2(this.getHansokuUserDto().getCompanyCd(),
					Integer.valueOf(this.schTenpoGroup));
		} else {
			this.schGoodsGroupItems = this.goodsGroupLogic.getFormList2(this.getHansokuUserDto().getCompanyCd(),
					this.getHansokuUserDto().getTenpoGroupNo());
		}
	}

	/**
	 * 店舗グループ設定
	 *
	 * @return
	 */
	public String getthTenpoGroupName() {
		if (null != this.tenpoGroup021F2Index) {
			return this.tenpoGroup021F2Items.get(this.tenpoGroup021F2Index).getThTenpoGroupName();
		} else {
			return null;
		}
	}

	/**
	 * 一覧タイトル（可変）販売数
	 *
	 * @return
	 */
	public String getthUriCnt() {
		if (null != this.title021F2Index) {
			return this.title021F2Items.get(this.title021F2Index).getThUriCnt();
		} else {
			return null;
		}
	}

	/**
	 * 一覧タイトル（可変）売上高合計
	 *
	 * @return
	 */
	public String getthUriTotal() {
		if (null != this.title021F2Index) {
			return this.title021F2Items.get(this.title021F2Index).getThUriTotal();
		} else {
			return null;
		}
	}

	/**
	 * 店舗グループ別売上のColspan数設定
	 *
	 * @return
	 */
	public String gettenpoGroupSalesColumnColspan() {
		return Integer.toString(this.tenpoGroup021F2Items.size());
	}

	/**
	 * 比較一覧をセット
	 *
	 * @throws IOException
	 */
	private void hikakuSet() throws IOException {

		// 商品別月別のリアルタイム集計
		hmma021F2Logic.goodsMonthlySalesTotal(this.getHansokuUserDto().getCompanyCd());

		// 選択店舗グループ名取得
		if (!GrStr.isBlank(this.schTenpoGroup)) {
			this.selectTenpoGroupName = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup))
					.getTenpoGroupName();
		}

		// 選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		// 選択した商品グループが商品グループリストあるかチェックしてない場合はリストの先頭を設定する。
		if (!this.hmma021F2Logic.chkSchGoodsGroup(this.schGoodsGroup, this.schGoodsGroupItems)) {
			this.schGoodsGroup = this.schGoodsGroupItems.get(0).getValue();
		}

		// 商品名カットサイズセット（比較表区分名）
		this.cutGdsGoodsNameSize = this.hmCommonLogic.getIntegerParam(null, null, "hmma021F2.KbnName.cutsize");

		// ---------基準月----------
		// 年リスト+月リストから基準月セット
		if (this.month <= 9) {
			this.selMonthlyDsp = this.hikakuDate1 = Integer.toString(this.year) + "/0" + Integer.toString(this.month);
		} else {
			this.selMonthlyDsp = this.hikakuDate1 = Integer.toString(this.year) + "/" + Integer.toString(this.month);
		}
		// 集計
		this.skey1 = this.hmma021F2Logic.getMonthlySkey(this.hansokuUserDto.getCompanyCd(), officeCd, this.hikakuDate1,
				false, false, this.dispZeinuki);

		// TODO:検証
		if (isHmma021F2CSV()) {
			Map<String, List<HikakuJissekiDto>> dtoListMap = readCSVFile(this.year, this.month);
			//CSV未集計なら
			if (dtoListMap == null) {
				throw new SRuntimeException("Eapp1219");
			}
			this.tenpoGroup021F2Items = dtoListMap.get("tenpoGroup021F2Items");
			this.title021F2Items = dtoListMap.get("title021F2Items");
			this.hikakuItems = dtoListMap.get("hikakuItems");
		} else {
			Integer tenpoGroupNo = new Integer(Integer.valueOf(this.schTenpoGroup));
			Integer compCd = this.getHansokuUserDto().getCompanyCd();

			// ---------比較表対象店舗グループ名称セット-----------
			this.tenpoGroup021F2Items = this.hmma021F2Logic.getTenpoGroup021F2Items(compCd, officeCd, schGoodsGroup,
					cutGdsGoodsNameSize, skey1, tenpoGroupNo);

			List<HikakuJissekiDto> itemsTmp = new ArrayList<HikakuJissekiDto>();
			this.hikakuItems = null;
			this.hikakuItems = new ArrayList<HikakuJissekiDto>();
			List<Long> data = new ArrayList<Long>();
			data.add(0L);

			itemsTmp = this.hmma021F2Logic.goodsHikakuListDataSet(compCd, officeCd, schGoodsGroup, cutGdsGoodsNameSize,
					skey1, tenpoGroupNo, null, this.dispZeinuki);

			int index = 0;
			int loopcount = 0;
			Long salesTotal = new Long(0L);
			Long salesCnt = new Long(0L);
			// 総計行 編集
			for (HikakuJissekiDto itDto : itemsTmp) {
				String kbnCdBase = null;
				String kbnCdNext = null;
				if (itemsTmp.size() > index) {
					// 商品コード
					kbnCdBase = itemsTmp.get(index).getKbnCd();
					if (index + 1 < itemsTmp.size())
						kbnCdNext = itemsTmp.get(index + 1).getKbnCd();
					else
						kbnCdNext = itemsTmp.get(index).getKbnCd();

					if (kbnCdBase.toString().equals(kbnCdNext.toString())) {
						if (0 == loopcount) {
							this.hikakuItems.add(itDto); // 総計行開始
							loopcount++;
						}
						// 売上総計
						salesTotal = salesTotal + itDto.getSalTotal1();
						salesCnt = salesCnt + itDto.getSalCnt1();

						if (index + 1 == itemsTmp.size()) {
							// 最終データ処理
							int i = this.hikakuItems.size();

							this.hikakuItems.get(i - 1).setSalCnt1(salesCnt);
							this.hikakuItems.get(i - 1).setSalTotal1(salesTotal);
						}
					} else {
						// 店舗選択時（単独）
						if (0 == loopcount) {
							this.hikakuItems.add(itDto); // 総計行開始
						}
						// 売上総計
						salesTotal = salesTotal + itDto.getSalTotal1();
						salesCnt = salesCnt + itDto.getSalCnt1();

						if (0 < this.hikakuItems.size()) {
							int i = this.hikakuItems.size();

							this.hikakuItems.get(i - 1).setSalCnt1(salesCnt);
							this.hikakuItems.get(i - 1).setSalTotal1(salesTotal);
						}
						loopcount = 0;
						salesTotal = new Long(0L);
						salesCnt = new Long(0L);

					}
				}
				index++;

			}

			int dataIdx = 0;
			index = 0;
			loopcount = 0;
			List<HikakuJissekiSubDto> totalSubItems = new ArrayList<HikakuJissekiSubDto>();
			HikakuJissekiSubDto totalItems = new HikakuJissekiSubDto();
			salesTotal = new Long(0L);
			salesCnt = new Long(0L);
			// 店舗行開始 編集
			for (HikakuJissekiDto itListDto : itemsTmp) {
				String kbnCdBase = null;
				String kbnCdNext = null;
				if (itemsTmp.size() > index) {
					// 商品コード
					kbnCdBase = itemsTmp.get(index).getKbnCd();
					if (index + 1 < itemsTmp.size())
						kbnCdNext = itemsTmp.get(index + 1).getKbnCd();
					else
						kbnCdNext = itemsTmp.get(index).getKbnCd();

					if (kbnCdBase.toString().equals(kbnCdNext.toString())) {
						if (0 == loopcount) {
							loopcount++;
						}
						// 商品グループ別売上設定
						totalItems.setSalCnt2(itListDto.getSalCnt2());
						totalItems.setSalTotal2(itListDto.getSalTotal2());
						totalSubItems.add(totalItems);

						if (index + 1 == itemsTmp.size()) {
							// 最終データ処理
							this.hikakuItems.get(dataIdx).setSrSalesTotalCntsItems(totalSubItems);
						}

					} else {

						// 店舗選択時（単独）
						// 商品グループ別売上設定
						totalItems.setSalCnt2(itListDto.getSalCnt2());
						totalItems.setSalTotal2(itListDto.getSalTotal2());
						totalSubItems.add(totalItems);

						if (0 < this.hikakuItems.size()) {

							if (dataIdx < this.hikakuItems.size()) {
								this.hikakuItems.get(dataIdx).setSrSalesTotalCntsItems(totalSubItems);
							}
						}
						// 商品コードが変わったタイミング
						dataIdx++;

						loopcount = 0;
						totalSubItems = null;
						totalSubItems = new ArrayList<HikakuJissekiSubDto>();

					}
					totalItems = null;
					totalItems = new HikakuJissekiSubDto();
				}
				index++;

			}

			// 重複店舗情報の削除
			if (1 < this.tenpoGroup021F2Items.size()) {
				List<Integer> indexList = new ArrayList<Integer>();
				Integer oldThOfficeCd = this.tenpoGroup021F2Items.get(0).getThOfficeCd();
				for (int i = 1; i < this.tenpoGroup021F2Items.size(); i++) {
					Integer newThOfficeCd = this.tenpoGroup021F2Items.get(i).getThOfficeCd();
					if (oldThOfficeCd.equals(newThOfficeCd)) {
						indexList.add(i);
					}
					oldThOfficeCd = newThOfficeCd;
				}

				for (int i = indexList.size() - 1; 0 <= i; i--) {
					int no = indexList.get(i);
					this.tenpoGroup021F2Items.remove(no);
					for (HikakuJissekiDto hikakuJissekiDto : this.hikakuItems) {
						Long salCnt1 = hikakuJissekiDto.getSalCnt1();
						Long salCnt2 = hikakuJissekiDto.getSrSalesTotalCntsItems().get(no).getSalCnt2();
						hikakuJissekiDto.setSalCnt1(salCnt1 - salCnt2);

						Long salTotal1 = hikakuJissekiDto.getSalTotal1();
						Long salTotal2 = hikakuJissekiDto.getSrSalesTotalCntsItems().get(no).getSalTotal2();
						hikakuJissekiDto.setSalTotal1(salTotal1 - salTotal2);

						hikakuJissekiDto.getSrSalesTotalCntsItems().remove(no);
					}
				}
			}

			// 一覧タイトル情報
			if (null != this.tenpoGroup021F2Items) {
				this.title021F2Items = new ArrayList<HikakuJissekiDto>();
				for (HikakuJissekiDto jissekiDto : this.tenpoGroup021F2Items) {
					this.title021F2Items.add(jissekiDto);
				}
			}

			// this.max1 = this.hmma021F2Logic.getMax1();
			// this.max2 = this.hmma021F2Logic.getMax2();
		}

	}

	/**
	 * CSV出力
	 *
	 * @return
	 */
	@TakeOver(type = TakeOverType.NEVER)
	public void doExport() throws Exception {

		if (this.hikakuItems != null && !this.hikakuItems.isEmpty()) {
			String kijyndate = null;
			java.sql.Date sqlDate = GrDate.getSysDate();
			if (7 == this.hikakuDate1.length()) {
				kijyndate = this.hikakuDate1 + "/01";
				java.util.Date utilDate = DateFormat.getDateInstance().parse(kijyndate);
				Calendar datetime = Calendar.getInstance();
				datetime.setTime(utilDate);
				datetime.set(Calendar.HOUR_OF_DAY, 0);
				datetime.set(Calendar.MINUTE, 0);
				datetime.set(Calendar.SECOND, 0);
				datetime.set(Calendar.MILLISECOND, 0);
				sqlDate = new java.sql.Date(datetime.getTimeInMillis());
			}

			HmCsvInterface impl = new HmCsvByAllStoreGoodsImpl(this.tenpoGroup021F2Items, this.hikakuItems,
					this.selectTenpoGroupName, HmCsvByAllStoreGoodsImpl.SelectType.TYPE_MONTH, sqlDate, this.isPosKbn(),
					this.ecSiteAble, this.dispZeinuki);
			// this.kijyunDate, this.isPosKbn(), this.ecSiteAble);

			// CSVファイル出力パスの作成
			StringBuilder builder = new StringBuilder(this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY));
			builder.append(File.separator);
			builder.append(HmConst.SALES_TOTAL_CHART_FOLDER_NAME);
			builder.append(File.separator);
			builder.append(this.tmpFolder);

			// ディレクトリパス
			String dir = builder.toString();

			builder.append(File.separator);
			builder.append(HmConst.EXPDATA_CSV_PATH);

			// ブラウザ用ファイル名
			String browser = getEncodedStringByBrowser(HmConst.EXPDATA_CSV_PATH);

			// CSV出力ロジックのインスタンス
			HmCsvLogic csvLogic = new HmCsvLogic(this.facesContext, this.response, impl);

			// CSV出力
			csvLogic.execute(dir, builder.toString(), browser);
		}

	}

	/**
	 * 店舗グループ名・区分設定処理
	 */
	protected void setTenpoGroupName() {
		// 選択店舗グループ名・区分取得
		if (!GrStr.isBlank(this.schTenpoGroup)) {
			TenpoGroupDto selTenpoGroupDto = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup));
			// 選択店舗グループ名設定
			this.selectTenpoGroupName = selTenpoGroupDto.getTenpoGroupName();
			// 選択店舗グループ区分設定
			this.selectTenpoGroupKbn = selTenpoGroupDto.getTenpoGroupKbn();
		}

	}

	/**
	 * 会計売上画面遷移
	 *
	 * @return
	 */
	// @TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma02103() {

		return Hmma02103Page.class;
	}

	// /**
	// * 担当別売上画面遷移
	// * @return
	// */
	//// @TakeOver(type=TakeOverType.NEVER)
	// public Class<?> doHmma02123() {
	//
	// return Hmma02123Page.class;
	// }
	/**
	 * 客層別売上画面遷移
	 *
	 * @return
	 */
	// @TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma02133() {

		return Hmma02133Page.class;
	}

	/**
	 * 日別画面遷移
	 *
	 * @return
	 */
	// @TakeOver(type=TakeOverType.INCLUDE, properties="schGoodsGroup")
	public Class<?> doHmma021F1() {

		return Hmma021F1Page.class;
	}

	/**
	 * 月別画面(自画面)初期表示
	 *
	 * @return
	 */
	@TakeOver(type = TakeOverType.INCLUDE, properties = "schGoodsGroup")
	public Class<?> doHmma021F2() {

		return Hmma021F2Page.class;
	}

	/**
	 * 売上実績画面遷移
	 *
	 * @return
	 */
	@TakeOver(type = TakeOverType.INCLUDE, properties = "schTenpoGroup")
	public Class<?> doHmma02180() {
		return Hmma02180Page.class;
	}

	/**
	 * 店舗比較表画面遷移
	 *
	 * @return
	 */
	@TakeOver(type = TakeOverType.NEVER)
	public Class<?> doHmma021A0() {
		return Hmma021A0Page.class;
	}

	/**
	 * カレンダーの初期表示位置
	 *
	 * @return
	 */
	private void setCalendarDispIndex() {
		if (this.yearItems.size() <= 5) {
			this.calendarDispIndex = 0;
			return;
		}
		for (int index = 0; index < this.yearItems.size(); index++) {
			if (Integer.valueOf(this.yearItems.get(index).getLabel()).equals(this.year)) {
				Integer retIndex = index - 2;
				if (retIndex < 0) {
					this.calendarDispIndex = 0;
					return;
				} else if (retIndex > this.yearItems.size() - 5) {
					this.calendarDispIndex = this.yearItems.size() - 5;
					return;
				} else {
					this.calendarDispIndex = retIndex;
					return;
				}
			}
		}
		this.calendarDispIndex = 0;
	}

	/*----------------------------------------------*/
	/* プロパティ */
	/*----------------------------------------------*/

	/**
	 * 商品名onclickのダイナミックプロパティ
	 *
	 * @return
	 */
	public String getGoHmma02135Onclick() {

		// 客層別集計ウインドウの呼び出しJavaScript関数を指定
		return HmConst.JS_CALL_CUSTOMERTYPE_MONTH + "('" + this.hikakuItems.get(this.hikakuIndex).getKbnCd()
				+ "', true, false )";

	}

	/**
	 * リンク無し（詳細）
	 *
	 * @return 売上データない場合表示
	 */
	public String getLinkoutStyle() {

		if (this.hikakuItems.get(this.hikakuIndex).isDataFlg()) {
			// 非表示
			return "display:none;";
		} else {
			// 表示
			return "";
		}

	}

	/**
	 * 比較表の項目名ツールチップのダイナミックプロパティ(詳細リンク有)
	 *
	 * @return
	 */
	public String getKbnNameTpTitle() {
		return this.hikakuItems.get(this.hikakuIndex).getKbnName();
	}

	// /**
	// * 比較項目1販売数の色を変えるダイナミックプロパティ
	// *
	// * @return cssのクラス名
	// */
	// public String getHikakusalCnt1Style() {
	//
	// //販売数が最大の場合
	// if( !new Long( 0 ).equals(this.hmma021F2Logic.getMax1()) &&
	// this.hikakuItems.get(this.hikakuIndex).getSalCnt1().equals(this.hmma021F2Logic.getMax1())
	// ){
	// return HmConst.STYLE_MAX;
	// }else{
	// return null;
	// }
	// }
	// /**
	// * 比較項目1売上高の色を変えるダイナミックプロパティ
	// *
	// * @return cssのクラス名
	// */
	// public String getHikakusalTotal1Style() {
	//
	// //販売数が最大の場合
	// if( !new Long( 0 ).equals(this.hmma021F2Logic.getMax1()) &&
	// this.hikakuItems.get(this.hikakuIndex).getSalCnt1().equals(this.hmma021F2Logic.getMax1())
	// ){
	// return HmConst.STYLE_MAX;
	// }else{
	// return null;
	// }
	// }

	// /**
	// * 比較項目2販売数の色を変えるダイナミックプロパティ
	// *
	// * @return cssのクラス名
	// */
	// public String getHikakusalCnt2Style() {
	//
	// //販売数が最大の場合
	// if( !new Long( 0 ).equals(this.hmma021F2Logic.getMax2()) &&
	// this.hikakuItems.get(this.hikakuIndex).getSalCnt2().equals(this.hmma021F2Logic.getMax2())
	// ){
	// return HmConst.STYLE_MAX;
	// }else{
	// return null;
	// }
	// }
	// /**
	// * 比較項目2売上高の色を変えるダイナミックプロパティ
	// *
	// * @return cssのクラス名
	// */
	// public String getHikakusalTotal2Style() {
	//
	// //販売数が最大の場合
	// if( !new Long( 0 ).equals(this.hmma021F2Logic.getMax2()) &&
	// this.hikakuItems.get(this.hikakuIndex).getSalCnt2().equals(this.hmma021F2Logic.getMax2())
	// ){
	// return HmConst.STYLE_MAX;
	// }else{
	// return null;
	// }
	// }
	// /**
	// * 比較項目2売上高の色を変えるダイナミックプロパティ
	// *
	// * @return cssのクラス名
	// */
	// public String getHikakusalPercent2Style() {
	//
	// //販売数が最大の場合
	// if( !new Long( 0 ).equals(this.hmma021F2Logic.getMax2()) &&
	// this.hikakuItems.get(this.hikakuIndex).getSalCnt2().equals(this.hmma021F2Logic.getMax2())
	// ){
	// return HmConst.STYLE_MAX;
	// }else{
	// return null;
	// }
	// }

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getHikakurowStyleClass() {
		return (hikakuIndex + 1) % 2 == 0 ? HmConst.CLASS_CELL_RIGHT + HmConst.CLASS_TABLE_ALT
				: HmConst.CLASS_CELL_RIGHT;
	}

	/**
	 * 店舗切り替えボタン表示可否
	 *
	 * @return 単独店舗権限以外表示
	 */
	public boolean getTenpoGroup() {

		if (!HmConst.TENPO_GROUP_KBN_ONE.equals(this.kengenTenpoGroupKbn)) {
			// 表示
			return true;
		} else {
			// 非表示
			return false;
		}

	}

	/**
	 * HMMN用のレイアウトHTML指定
	 *
	 * @return
	 */
	public String getLayout() {

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * カレンダーの年のタイトルの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarTitleStyleClass() {
		if (this.year.equals(Integer.valueOf(this.label)))
			return "titleNow";
		else
			return "title";
	}

	/**
	 * カレンダーの１月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarJanLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "01");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの２月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarFebLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "02");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの３月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarMarLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "03");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの４月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarAprLiStyleClass() {
		String ret = "clear ";
		int calMonth = Integer.valueOf(this.label + "04");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの５月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarMayLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "05");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの６月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarJunLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "06");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの７月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarJulLiStyleClass() {
		String ret = "clear ";
		int calMonth = Integer.valueOf(this.label + "07");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの８月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarAugLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "08");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの９月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarSepLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "09");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの１０月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarOctLiStyleClass() {
		String ret = "clear ";
		int calMonth = Integer.valueOf(this.label + "10");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの１１月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarNovLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "11");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの１２月のマスの色を変えるダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarDecLiStyleClass() {
		String ret = "";
		int calMonth = Integer.valueOf(this.label + "12");
		int nowMonth = Integer.valueOf(GrDate.getSysDateTimeStr("yyyyMM"));
		int selMonth = Integer.valueOf(this.year.toString() + new DecimalFormat("00").format(this.month));
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			ret += "calendarDisabled";
		else if (calMonth == nowMonth)
			ret += "nowday";
		else if (calMonth == selMonth)
			ret += "today";
		return ret;
	}

	/**
	 * カレンダーの１月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarJanAOnclick() {
		int calMonth = Integer.valueOf(this.label + "01");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma021F2Form'," + this.label + ",1)";
	}

	/**
	 * カレンダーの２月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarFebAOnclick() {
		int calMonth = Integer.valueOf(this.label + "02");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma021F2Form'," + this.label + ",2)";
	}

	/**
	 * カレンダーの３月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarMarAOnclick() {
		int calMonth = Integer.valueOf(this.label + "03");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma021F2Form'," + this.label + ",3)";
	}

	/**
	 * カレンダーの４月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarAprAOnclick() {
		int calMonth = Integer.valueOf(this.label + "04");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma021F2Form'," + this.label + ",4)";
	}

	/**
	 * カレンダーの５月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarMayAOnclick() {
		int calMonth = Integer.valueOf(this.label + "05");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma021F2Form'," + this.label + ",5)";
	}

	/**
	 * カレンダーの６月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarJunAOnclick() {
		int calMonth = Integer.valueOf(this.label + "06");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma021F2Form'," + this.label + ",6)";
	}

	/**
	 * カレンダーの７月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarJulAOnclick() {
		int calMonth = Integer.valueOf(this.label + "07");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma021F2Form'," + this.label + ",7)";
	}

	/**
	 * カレンダーの８月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarAugAOnclick() {
		int calMonth = Integer.valueOf(this.label + "08");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma021F2Form'," + this.label + ",8)";
	}

	/**
	 * カレンダーの９月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarSepAOnclick() {
		int calMonth = Integer.valueOf(this.label + "09");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma021F2Form'," + this.label + ",9)";
	}

	/**
	 * カレンダーの１０月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarOctAOnclick() {
		int calMonth = Integer.valueOf(this.label + "10");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma021F2Form'," + this.label + ",10)";
	}

	/**
	 * カレンダーの１１月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarNovAOnclick() {
		int calMonth = Integer.valueOf(this.label + "11");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma021F2Form'," + this.label + ",11)";
	}

	/**
	 * カレンダーの１２月のオンクリックダイナミックプロパティ
	 *
	 * @return
	 */
	public String getcalendarDecAOnclick() {
		int calMonth = Integer.valueOf(this.label + "12");
		int yesterdayMonth = Integer.valueOf(GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -1), "yyyyMM"));
		if (calMonth > yesterdayMonth)
			return "";
		return "selectMonthlyCalendar('hmma021F2Form'," + this.label + ",12)";
	}

	/**
	 * タブ列結合数
	 *
	 * @return
	 */
	public String getChangeTabColspan() {
		if (getTenpoGroup())
			return "4";
		return "3";
	}

	/**
	 * 前へ矢印ボタン押下
	 *
	 * @return
	 */
	public Class<?> doPrevDate() throws Exception {

		Date workDate = GrDate.changeDate(this.year, this.month - 1, 1);
		this.year = Integer.valueOf(GrDate.dateToStr(workDate, HmConst.FORMAT_YYYY));
		this.month = Integer.valueOf(GrDate.dateToStr(workDate, "MM"));
		this.monthlySelected = true;

		return null;
	}

	/**
	 * 次へ矢印ボタン押下
	 *
	 * @return
	 */
	public Class<?> doNextDate() throws Exception {

		Date workDate = GrDate.changeDate(this.year, this.month + 1, 1);
		this.year = Integer.valueOf(GrDate.dateToStr(workDate, HmConst.FORMAT_YYYY));
		this.month = Integer.valueOf(GrDate.dateToStr(workDate, "MM"));
		this.monthlySelected = true;

		return null;
	}

	/**
	 * 前へ矢印ボタンの使用可否設定
	 *
	 * @return 使用可否
	 */
	public boolean isPrevDate() {

		// Date workDate = GrDate.changeDate(this.year, this.month, 1);
		// if(GrDate.dateToStr(workDate,
		// HmConst.FORMAT_YYYYMM).compareTo(GrDate.dateToStr(this.selMinDate,
		// HmConst.FORMAT_YYYYMM)) <= 0){
		// return false;
		// }else{
		// return true;
		// }

		return true;

	}

	/**
	 * 次へ矢印ボタンの使用可否設定
	 *
	 * @return 使用可否
	 */
	public boolean isNextDate() {

		//対象日が1日の場合、前月表示になるため月に+ 1した日付
		Date nextDate = GrDate.changeDate(this.year, this.month + 1, 1);

		Date workDate = GrDate.changeDate(this.year, this.month, 1);
		//基準年月が今月か？
		if (this.isThisMonth()) {

			if (GrDate.dateToStr(workDate, HmConst.FORMAT_YYYYMM)
					.compareTo(GrDate.dateToStr(GrDate.getSysDate(), HmConst.FORMAT_YYYYMM)) >= 0) {
				return false;
			//現在日付が1日の場合次へボタン不可
			} else if(GrDate.dateToStr(workDate, HmConst.FORMAT_YYYYMMDD).equals(GrDate.dateToStr(GrDate.getSysDate(), HmConst.FORMAT_YYYYMMDD))) {
				return false;
			} else {
				return true;
			}
		} else {
			//現在日付が1日の場合次へボタン不可
			if(GrDate.dateToStr(nextDate, HmConst.FORMAT_YYYYMMDD).equals(GrDate.dateToStr(GrDate.getSysDate(), HmConst.FORMAT_YYYYMMDD))) {
				return false;
			} else {
				return true;
			}
		}

	}

	/**
	 * csvからリスト取得
	 *
	 * @param apNo
	 * @return
	 * @throws IOException
	 */
	private Map<String, List<HikakuJissekiDto>> readCSVFile(Integer year, Integer month) throws IOException {
		// CSVから取得
		return this.hmma021F2Logic.readCsvData(this.hansokuUserDto.getCompanyCd(),
				this.getBatchCsvFilePath(this.schTenpoGroup, year, month));
	}

	/**
	 * バッチで作成したCSVファイルパス
	 *
	 * @param year
	 *
	 * @return
	 * @throws IOException
	 */
	private String getBatchCsvFilePath(String tenpoGroupNo, Integer year, Integer month) throws IOException {

		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator;

		// 所属店舗グループ
		dir += HmConst.COMPANY_FOLDER_NAME + File.separator + this.hansokuUserDto.getCompanyCd() + File.separator
				+ "Hmma021F2STask" + File.separator + tenpoGroupNo + File.separator + this.schGoodsGroup;
		// String filename = dir + File.separator + "expdata_" +
		// String.format("%1$04d", this.year) + String.format("%1$02d",
		// this.month) + ".csv";
		String filename = dir + File.separator + "expdata_" + String.valueOf(year)
				+ GrStr.fixStr(String.valueOf(month), 2, "0") + "_" + (this.dispZeinuki ? "zeinuki" : "zeikomi")
				+ ".csv";

		return filename;
	}

	/**
	 * 商品別売上集計表をCSVの内容で表示する判定
	 *
	 * @return
	 */
	public boolean isHmma021F2CSV() {

		String hmma021CustomizeImagine = this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null,
				"Hmma021F2STask");

		if (!GrStr.isBlank(hmma021CustomizeImagine) && HmConst.PARAM_ON.equals(hmma021CustomizeImagine)) {
			return true;
		}

		return false;
	}

	/**
	 * csvからリスト取得
	 *
	 * @param apNo
	 * @return
	 * @throws IOException
	 */
	private List<GoodsGroupDto> readCSVFileGoodsGroup(Integer year, Integer month) throws IOException {
		// CSVから取得
		return this.hmma021F2Logic.readGoodsGroup(this.hansokuUserDto.getCompanyCd(),
				this.getBatchCsvFilePathGoodsGroup(this.schTenpoGroup, year, month));
	}

	/**
	 * バッチで作成したCSVファイルパス
	 *
	 * @param apNo
	 *
	 * @return
	 * @throws IOException
	 */
	private String getBatchCsvFilePathGoodsGroup(String tenpoGroupNo, Integer year, Integer month) throws IOException {

		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator;

		// 商品グループ
		dir += HmConst.COMPANY_FOLDER_NAME + File.separator + this.hansokuUserDto.getCompanyCd() + File.separator
				+ "Hmma021F2STask" + File.separator + tenpoGroupNo;
		String filename = dir + File.separator + "expdata_" + String.valueOf(year)
				+ GrStr.fixStr(String.valueOf(month), 2, "0") + "_" + "goodsGroup.csv";

		return filename;
	}
}
