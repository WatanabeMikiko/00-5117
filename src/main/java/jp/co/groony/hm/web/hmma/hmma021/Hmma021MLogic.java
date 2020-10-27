package jp.co.groony.hm.web.hmma.hmma021;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.text.FieldPosition;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.RinxReportDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.RinxReportDto;
import jp.co.groony.util.GrDate;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.pdf.ColumnText;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfPageEventHelper;
import com.itextpdf.text.pdf.PdfWriter;

/**
 * RINX様向け専用帳票画面用基底クラス
 * @author t.kitagawa
 */
public class Hmma021MLogic extends Hmma021Logic {

	protected static final float DOC_A4_WIDTH = 595f; // A4用紙 幅
	protected static final float DOC_A4_HEIGHT = 842f; // A4用紙 高さ
	protected static final float DOC_MARGIN_LEFT = 50f; // Document Margin Left
	protected static final float DOC_MARGIN_RIGHT = 50f; // Document Margin Right
	protected static final float DOC_MARGIN_TOP = 50f; // Document Margin Top
	protected static final float DOC_MARGIN_BOTTOM = 50f; // Document Margin
														// Bottom
//	private static final float REPORT_TABLE_WIDTH = 240f; // Table幅
	protected static final float REPORT_TABLE_WIDTH = 495f; // Table幅
	protected static final float HEADER_HEIGTH = 22f; // Header 高さ
	protected static final float COVER_TITLE_WIDTH = 500f; // 表紙 テーブル幅
	protected static final float TABLE_SPACING_AFTER = 5f; // TABLE後のスペースサイズ
//	private static final float TABLE_COLUMN_WIDTH = 245f; // TABLEの折り返し 列幅
	protected static final float TABLE_COLUMN_WIDTH = 495f; // TABLEの折り返し 列幅

	protected static final String UNIT_PERSON = "人";
	protected static final String UNIT_YEN = "円";
	protected static final String UNIT_KEN = "件";

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/
	/**
	 * ゴシック25pt(太字)
	 */
	protected Font font_title;
	/**
	 * ゴシック15pt(太字)
	 */
	protected Font font_header;
	/**
	 * ゴシック8pt
	 */
	protected Font font_gm;
	/**
	 * ゴシック15pt
	 */
	protected Font font_g15;
	/**
	 * 明朝15pt
	 */
	protected Font font_m15;

	/*----------------------------------------------*/
	/* DAO */
	/*----------------------------------------------*/
	/**
	 * RINX帳票用Dao
	 */
	public RinxReportDao rinxReportDao;

	/**
	 * HeaderFooter
	 *
	 */
	class HeaderFooter extends PdfPageEventHelper {

		int pagenumber = -1;
		Phrase header = null;

		public void setHeader(String h) {
			pagenumber = -1;
			header = new Phrase(h, font_header);
		}

		@Override
		public void onEndPage(PdfWriter writer, Document document) {

			pagenumber++;

			if (pagenumber < 1)
				return;

			PdfPTable table = new PdfPTable(1);
			table.setTotalWidth(DOC_A4_WIDTH - DOC_MARGIN_LEFT - DOC_MARGIN_RIGHT);
			table.setLockedWidth(true);
			table.getDefaultCell().setFixedHeight(HEADER_HEIGTH);
			table.getDefaultCell().setBorder(Rectangle.TOP + Rectangle.BOTTOM);
			table.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
			table.addCell(header);
			table.writeSelectedRows(0, -1, DOC_MARGIN_LEFT, DOC_A4_HEIGHT - (DOC_MARGIN_TOP / 2),
					writer.getDirectContent());

			Phrase page = new Phrase(String.format("-- %d --", writer.getPageNumber()));

			ColumnText.showTextAligned(writer.getDirectContent(), Element.ALIGN_CENTER, page, DOC_A4_WIDTH / 2,
					DOC_MARGIN_BOTTOM / 2, 0);
		}
	}

	/**
	 * 小数点以下の指定桁数で四捨五入し文字列変換する
	 *
	 * @param val
	 *            数値
	 * @param fraction
	 *            表示する小数点以下の桁数
	 * @return
	 */
	protected String roundHalfUp(String val, int fraction) {

		String pattern;

		pattern = "0.0";

		double dblVar = Double.parseDouble(val);

		StringBuffer sb = new StringBuffer();
		FieldPosition fp = new FieldPosition(DecimalFormat.INTEGER_FIELD);
		DecimalFormat df = new DecimalFormat(pattern);
		df.setMaximumFractionDigits(fraction);

		// 四捨五入
		dblVar = new BigDecimal(String.valueOf(dblVar)).setScale(fraction, BigDecimal.ROUND_HALF_UP).floatValue();

		sb = df.format(dblVar, sb, fp);

		return sb.toString();
	}

	/**
	 * 小数点以下第2位で四捨五入し文字列へ変換
	 *
	 * @param val
	 * @return
	 */
	protected String floatRoundHalfUp(Float val) {

		return val != null ? roundHalfUp(val.toString(), 1) : roundHalfUp("0.0", 1);
	}

	/**
	 * データ項目セル(件数)作成(createPdfにてPdfWriterが作成されていること)
	 *
	 * @param 出力数値
	 * @return PdfPCell
	 */
	protected PdfPCell createDataCountCell(Integer num) {
		Integer outputNum = num;
		if (null == outputNum) outputNum = 0;
		String outputStr = convNumberFormat(outputNum) + UNIT_KEN;
		PdfPCell cell = createDataCell(outputStr);
		return cell;
	}

	/**
	 * 数値フォーマット(負数記号は▲を使用)
	 *
	 * @param 変換元数値
	 * @return フォーマット後の文字列
	 */
	protected String convNumberFormat(Long val) {
		if (val == null) val = 0L;
		boolean minusFlg = false;
		if (0 > val) {
			minusFlg = true;
			val = val * -1;
		}
		NumberFormat numFormat = NumberFormat.getNumberInstance();
		String outputStr;
		if (minusFlg) {
			outputStr = "▲" + numFormat.format(val);
		} else {
			outputStr = numFormat.format(val);
		}
		return outputStr;
	}

	/**
	 * 数値フォーマット(負数記号は▲を使用)
	 *
	 * @param 変換元数値
	 * @return フォーマット後の文字列
	 */
	protected String convNumberFormat(Integer val) {
		if (val == null) val = 0;
		return convNumberFormat(val.longValue());
	}

	/**
	 * 表タイトル用セル作成(createPdfにてPdfWriterが作成されていること)
	 *
	 * @param 出力文字列
	 * @return PdfPCell
	 */
	protected PdfPCell createTitleCell(String outputStr) {
		PdfPCell cell = new PdfPCell(new Phrase(outputStr, font_gm));
		// BaseColor fieldColor = new BaseColor(255,204,153);
		BaseColor fieldColor = new BaseColor(0xd5, 0xd5, 0xd5);
		cell.setBackgroundColor(fieldColor);
		cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		return cell;
	}

	/**
	 * データ項目タイトル用セル作成(createPdfにてPdfWriterが作成されていること)
	 *
	 * @param 出力文字列
	 * @return PdfPCell
	 */
	protected PdfPCell createDataFieldCell(String outputStr) {
		PdfPCell cell = new PdfPCell(new Phrase(outputStr, font_gm));
		return cell;
	}

	/**
	 * 出力対象外データ項目セル作成(createPdfにてPdfWriterが作成されていること)
	 *
	 * @param 出力文字列
	 * @return PdfPCell
	 */
	protected PdfPCell createDataNoOutputCell() {
		PdfPCell cell = new PdfPCell(new Phrase("－", font_gm));
		cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		return cell;
	}

	/**
	 * データ項目セル作成(createPdfにてPdfWriterが作成されていること)
	 *
	 * @param 出力文字列
	 * @return PdfPCell
	 */
	protected PdfPCell createDataCell(String outputStr) {
		PdfPCell cell = new PdfPCell(new Phrase(outputStr, font_gm));
		cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		return cell;
	}

	/**
	 * データ項目セル(数値)作成(createPdfにてPdfWriterが作成されていること)
	 *
	 * @param 出力数値
	 * @return PdfPCell
	 */
	protected PdfPCell createDataNumberCell(Long num) {
		Long outputNum = num;
		if (null == outputNum) outputNum = 0L;
		String outputStr = convNumberFormat(outputNum);
		PdfPCell cell = createDataCell(outputStr);
		cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		return cell;
	}

	/**
	 * データ項目セル(数値)作成(createPdfにてPdfWriterが作成されていること)
	 *
	 * @param 出力数値
	 * @return PdfPCell
	 */
	protected PdfPCell createDataNumberCell(Integer num) {
		if (null == num) num = 0;
		Long outputNum = num.longValue();
		String outputStr = convNumberFormat(outputNum);
		PdfPCell cell = createDataCell(outputStr);
		cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		return cell;
	}

	/**
	 * データ項目セル(浮動小数)作成(createPdfにてPdfWriterが作成されていること)
	 *
	 * @param 出力数値
	 * @return PdfPCell
	 */
	protected PdfPCell createDataFloatCell(Float num) {
		Float outputFloat = num;
		if (null == outputFloat) outputFloat = 0f;
		String outputStr = floatRoundHalfUp(outputFloat);
		PdfPCell cell = createDataCell(outputStr);
		return cell;
	}

	/**
	 * データ項目セル(単価)作成(createPdfにてPdfWriterが作成されていること)
	 *
	 * @param 出力数値
	 * @return PdfPCell
	 */
	protected PdfPCell createDataUnitPriceCell(Float num) {
		Float outputFloat = num;
		if (null == outputFloat) outputFloat = 0f;
		String outputStr = floatRoundHalfUp(outputFloat) + UNIT_YEN;
		PdfPCell cell = createDataCell(outputStr);
		cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		return cell;
	}

	/**
	 * データ項目セル(金額)作成(createPdfにてPdfWriterが作成されていること)
	 *
	 * @param 出力数値
	 * @return PdfPCell
	 */
	protected PdfPCell createDataAmountCell(Long num) {
		Long outputNum = num;
		if (null == outputNum) outputNum = 0L;
		String outputStr = convNumberFormat(outputNum) + UNIT_YEN;
		PdfPCell cell = createDataCell(outputStr);
		cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		return cell;
	}

	/**
	 * データ項目セル(金額)作成(createPdfにてPdfWriterが作成されていること)
	 *
	 * @param 出力数値
	 * @return PdfPCell
	 */
	protected PdfPCell createDataAmountCell(Integer num) {
		Integer outputNum = num;
		if (null == outputNum) outputNum = 0;
		return createDataAmountCell(outputNum.longValue());
	}

	/**
	 * データ項目セル(パーセント)作成(createPdfにてPdfWriterが作成されていること)
	 *
	 * @param 出力数値
	 * @return PdfPCell
	 */
	protected PdfPCell createDataPercentCell(Float num) {
		Float outputFloat = num;
		if (null == outputFloat) outputFloat = 0f;
		String outputStr = floatRoundHalfUp(outputFloat) + "%";
		PdfPCell cell = createDataCell(outputStr);
		cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		return cell;
	}

	/**
	 * データ項目セル(人数)作成(createPdfにてPdfWriterが作成されていること)
	 *
	 * @param 出力数値
	 * @return PdfPCell
	 */
	protected PdfPCell createDataPersonCell(Long num) {
		Long outputNum = num;
		if (null == outputNum) outputNum = 0L;
		String outputStr = convNumberFormat(outputNum) + UNIT_PERSON;
		PdfPCell cell = createDataCell(outputStr);
		cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		return cell;
	}

	/**
	 * データ項目セル(件数)作成(createPdfにてPdfWriterが作成されていること)
	 *
	 * @param 出力数値
	 * @return PdfPCell
	 */
	protected PdfPCell createDataCounterCell(Long num) {
		Long outputNum = num;
		if (null == outputNum) outputNum = 0L;
		String outputStr = convNumberFormat(outputNum) + "件";
		PdfPCell cell = createDataCell(outputStr);
		return cell;
	}

	/**
	 * データ項目セル(分数)作成(createPdfにてPdfWriterが作成されていること)
	 *
	 * @param 出力数値
	 * @return PdfPCell
	 */
	protected PdfPCell createDataMinutesCell(String outputStr) {
		PdfPCell cell = new PdfPCell(new Phrase(outputStr + "分", font_gm));
		cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		return cell;
	}

	/**
	 * 【日報・月報】検索結果を氏名・項目区分・入金種別・入金区分ごとに集計する
	 * @param list
	 * @return
	 */
	protected List<RinxReportDto> summaryList(List<RinxReportDto> list) {
		List<RinxReportDto> result = new ArrayList<RinxReportDto>();

		if (list != null) {
			// 金額計算の最終結果
			Map<RinxReportDto, Integer> tmp = new TreeMap<RinxReportDto, Integer>();
			// 金額の再計算が必要なレコードを保存するMap
			Map<String, SaleProceedsRecalculator> recalculateMap = new HashMap<String, SaleProceedsRecalculator>();

			// 金額計算の要否を判断して篩い分けを行う
			for (RinxReportDto row : list) {
				// 同一集計単位の計算結果が存在しない場合は初期化を行う
				if (!tmp.containsKey(row)) tmp.put(row.cloneBaseInfo(), 0);

				// 使用したカード枚数または商品券枚数が１の場合はＤＢに設定された売上金額をそのまま加算する
				if (row.getTypeCount() == 1) tmp.put(row, tmp.get(row) + row.getSaleProceeds());
				// 使用したカード枚数または商品券枚数が１でない場合、売上金額をカード（または商品券）の利用金額の割合で按分するためレシート番号ごとにまとめる
				else {
					String  termId       = row.getTermId();
					Integer salesNo      = row.getSalesNo();
					Integer paymentStyle = row.getDispOrder();
					String key = termId + ":" + salesNo.toString() + ":" + paymentStyle.toString();
					if (!recalculateMap.containsKey(key)) recalculateMap.put(key, new SaleProceedsRecalculator());
					recalculateMap.get(key).add(row);
				}
			}

			// 金額の按分処理を実行後、金額の加算を行う
			if (recalculateMap.size() > 0) {
				for (SaleProceedsRecalculator cal : recalculateMap.values()) {
					List<RinxReportDto> recalculatedList = cal.getRecalculateList();
					for (RinxReportDto row : recalculatedList) tmp.put(row, tmp.get(row) + row.getSaleProceeds());
				}
			}

			// 算出した金額を DTO に設定する
			for (Map.Entry<RinxReportDto, Integer> e : tmp.entrySet()) e.getKey().setSaleProceeds(e.getValue());
			// 返却値に DTO 全件を設定する
			for (RinxReportDto row : tmp.keySet()) if (row.getSaleProceeds() != 0) result.add(row);
		}

		return result;
	}

	/**
	 * 日報・月報の返品一覧ソート用Comparator
	 */
	private static final Comparator<RinxReportDto> RETURN_LIST_COMPALATOR = new Comparator<RinxReportDto>(){
		public int compare(RinxReportDto o1, RinxReportDto o2) {
			// 1.営業日
			if (!o1.getOpenDate().equals(o2.getOpenDate())) return o1.getOpenDate().compareTo(o2.getOpenDate());
			// 2.顧客名
			if (o1.getKyaName() != null || o2.getKyaName() != null) {
				if (o1.getKyaName() != null && o2.getKyaName() == null) return 1;
				if (o1.getKyaName() == null && o2.getKyaName() != null) return -1;
				if (!o1.getKyaName().equals(o2.getKyaName()))     return o1.getKyaName().compareTo(o2.getKyaName());
			}
			// 3.金種(0:現金, 1:クレジット, 2:商品券)
			if (!o1.getDispOrder().equals(o2.getDispOrder())) return o1.getDispOrder().compareTo(o2.getDispOrder());
			// 4.金種ごとの表示順
			if (!o1.getTypeOrder().equals(o2.getTypeOrder())) return o1.getTypeOrder().compareTo(o2.getTypeOrder());
			// 5.カードタイプコードor商品券タイプコード
			if (!o1.getPaymentKbn().equals(o2.getPaymentKbn())) return o1.getPaymentKbn().compareTo(o2.getPaymentKbn());
			// 6.商品コード
			if (!o1.getGoodsId().equals(o2.getGoodsId())) return o1.getGoodsId().compareTo(o2.getGoodsId());
			// 7.売上明細番号
			return o1.getSalesDetailsNo().compareTo(o2.getSalesDetailsNo());
		}
	};

	/**
	 * 【日報・月報】検索結果を契約日・氏名・商品・入金種別・入金区分ごとに集計する
	 * @param list
	 * @return
	 */
	protected List<RinxReportDto> returnList(List<RinxReportDto> list) {
		List<RinxReportDto> result = new ArrayList<RinxReportDto>();

		if (list != null) {
			// 金額計算の最終結果
			Map<RinxReportDto, Integer> tmp = new TreeMap<RinxReportDto, Integer>(RETURN_LIST_COMPALATOR);
			// 金額の再計算が必要なレコードを保存するMap
			Map<String, SaleProceedsRecalculator> recalculateMap = new HashMap<String, SaleProceedsRecalculator>();

			// 金額計算の要否を判断して篩い分けを行う
			for (RinxReportDto row : list) {
				// 使用したカード枚数または商品券枚数が１の場合は按分を行わない
				if (row.getTypeCount() == 1) tmp.put(row, row.getSaleProceeds());
				// 使用したカード枚数または商品券枚数が１でない場合、売上金額をカード（または商品券）の利用金額の割合で按分するためレシート番号ごとにまとめる
				else {
					String  termId       = row.getTermId();
					Integer salesNo      = row.getSalesNo();
					Integer paymentStyle = row.getDispOrder();
					String key = termId + ":" + salesNo.toString() + ":" + paymentStyle.toString();
					if (!recalculateMap.containsKey(key)) recalculateMap.put(key, new SaleProceedsRecalculator());
					recalculateMap.get(key).add(row);
				}
			}

			// 金額の按分処理を実行後、金額の加算を行う
			if (recalculateMap.size() > 0) {
				for (SaleProceedsRecalculator cal : recalculateMap.values()) {
					List<RinxReportDto> recalculatedList = cal.getRecalculateList();
					for (RinxReportDto row : recalculatedList) tmp.put(row, row.getSaleProceeds());
				}
			}

			// 算出した金額を DTO に設定する
			for (Map.Entry<RinxReportDto, Integer> e : tmp.entrySet()) e.getKey().setSaleProceeds(e.getValue());
			// 返却値に DTO 全件を設定する
			for (RinxReportDto row : tmp.keySet()) if (row.getSaleProceeds() != 0) result.add(row);
		}

		return result;
	}

	/**
	 * 年リストをフォーム用リストで作成
	 * @author matuda
	 * @param companyCd ：会社コード(必須）
	 * @return フォーム用リスト
	 */
	public List<FormListDto> getYearFormList(final Integer companyCd) throws ParseException {

		if( null == companyCd ){
			return null;
		}

		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		//初回売上データ取得
		Timestamp salesDate = this.salesExpDao.selectBySalSalesDateFirst(companyCd);
		//初回売上データの1日を取得
		int fastYear;
		if( null == salesDate ){
			//売上ない場合現在のデータ
			fastYear = Integer.parseInt(GrDate.getSysDateTimeStr(HmConst.FORMAT_YYYY));
		}else{
			fastYear = Integer.parseInt(GrDate.timestampToStr( salesDate, HmConst.FORMAT_YYYY));
		}
		//実行日当日の「年」を取得
		int thisYear = Integer.valueOf(GrDate.dateToStr( GrDate.getSysDate(), HmConst.FORMAT_YYYY));//Integer.parseInt(GrDate.getSysDateTimeStr(HmConst.FORMAT_YYYY));

		for( int year = fastYear ; year <= thisYear ; year ++ ){
			//初回～現年までの年リスト取得
    		final FormListDto fldto = new FormListDto(Integer.toString(year), Integer.toString(year));
    		formList.add(fldto);

	     }

		return formList;
	}

	/**
	 * 【日報・月報】金額按分用インナークラス
	 * @author t.kitagawa
	 */
	private class SaleProceedsRecalculator {

		/** カード種類コードまたは商品券種類コードごとの利用金額(key:カード種類コードまたは商品券種類コード, value:カード利用額または商品券利用額) */
		private final Map<String, BigDecimal> paymentAmountMap = new HashMap<String, BigDecimal>();
		/** 商品ごとの利用金額(key:按分用キー情報(カード種類コードまたは商品券種類コードは空文字を設定), value:カード利用額または商品券利用額) */
		private final Map<RecalculateKey, BigDecimal> goodsAmountMap = new HashMap<RecalculateKey, BigDecimal>();
		/** 商品ＩＤごとの商品代金(key:按分用キー情報, value:商品代金) */
		private final Map<RecalculateKey, BigDecimal> saleProceedsMap = new HashMap<RecalculateKey, BigDecimal>();

		/** 再計算が必要なデータのリスト */
		private final List<RinxReportDto> recalculateItemList = new ArrayList<RinxReportDto>();

		/**
		 * 金額の再計算を行うレコードを追加する
		 * @param dto
		 */
		public void add(RinxReportDto dto) {
			if (dto == null) return;

			Integer salesNo        = dto.getSalesNo();
			Integer salesDetailsNo = dto.getSalesDetailsNo();
			String  goodsId        = dto.getGoodsId();
			Integer saleProceeds   = dto.getSaleProceeds();
			String  paymentTypeCd  = dto.getPaymentType();
			Integer paymentAmount  = dto.getTotalSaleProceeds();

			this.paymentAmountMap.put(paymentTypeCd, new BigDecimal(paymentAmount));
			this.goodsAmountMap.put(new RecalculateKey(salesNo, salesDetailsNo, goodsId, ""), new BigDecimal(saleProceeds));
			this.saleProceedsMap.put(new RecalculateKey(salesNo, salesDetailsNo, goodsId, paymentTypeCd), new BigDecimal(saleProceeds));

			this.recalculateItemList.add(dto);

			return;
		}

		/**
		 * add() メソッドによって追加されたレコードの金額を再計算し、結果を返却する
		 * @return
		 */
		public List<RinxReportDto> getRecalculateList() {
			if (this.recalculateItemList == null || this.recalculateItemList.size() == 0) return new ArrayList<RinxReportDto>();

			if (this.paymentAmountMap.size() > 1) { // 利用したカードまたは商品券が複数存在する場合のみ按分を行う
				// ① 利用したカードまたは商品券の利用金額合計を算出する
				BigDecimal sumPaymentAmount = BigDecimal.ZERO;
				for (BigDecimal paymentAmount : this.paymentAmountMap.values()) sumPaymentAmount = sumPaymentAmount.add(paymentAmount);

				// ② 利用したカードごとまたは商品券ごとの利用率を算出する（利用したカードごとまたは商品券ごとの利用額 ÷ ①）
				Map<String, BigDecimal> paymentAmountRateMap = new HashMap<String, BigDecimal>();
				for (String paymentTypeCd : this.paymentAmountMap.keySet()) paymentAmountRateMap.put(paymentTypeCd, this.paymentAmountMap.get(paymentTypeCd).divide(sumPaymentAmount, 5, BigDecimal.ROUND_HALF_UP));

				// ③ 全商品の支払金額を再計算する（商品代金 × ②）
				Map<String, BigDecimal> newSalesProceedsSummaryUnitPaymentTypeMap = new HashMap<String, BigDecimal>();
				Map<RecalculateKey, BigDecimal> newSaleProceedsMap = new HashMap<RecalculateKey, BigDecimal>();
				for (RecalculateKey key : this.saleProceedsMap.keySet()) {
					// ③-1 支払い金額の再計算を実施
					String     paymentTypeCd   = key.getPaymentTypeCd();
					BigDecimal saleProceeds    = this.saleProceedsMap.get(key);
					BigDecimal newSaleProceeds = saleProceeds.multiply(paymentAmountRateMap.get(paymentTypeCd)).setScale(0, BigDecimal.ROUND_HALF_UP);
					newSaleProceedsMap.put(key, newSaleProceeds);

					// ③-2 クレジットカードまたは商品券ごとに支払い金額を合計する
					if (!newSalesProceedsSummaryUnitPaymentTypeMap.containsKey(paymentTypeCd)) newSalesProceedsSummaryUnitPaymentTypeMap.put(paymentTypeCd, BigDecimal.ZERO);
					newSalesProceedsSummaryUnitPaymentTypeMap.put(paymentTypeCd, newSalesProceedsSummaryUnitPaymentTypeMap.get(paymentTypeCd).add(newSaleProceeds));
				}

				// ④ ③-2で合算した按分後の売上金額と利用したクレジットカードまたは商品券ごとの利用金額のチェックを行う
				Map<String, BigDecimal> checkNgPaymentMap = new HashMap<String, BigDecimal>();
				for (String paymentTypeCd : this.paymentAmountMap.keySet()) {
					BigDecimal paymentAmount = this.paymentAmountMap.get(paymentTypeCd);
					BigDecimal newPaymentAmount = newSalesProceedsSummaryUnitPaymentTypeMap.get(paymentTypeCd);
					if (paymentAmount.compareTo(newPaymentAmount) != 0) checkNgPaymentMap.put(paymentTypeCd, paymentAmount.subtract(newPaymentAmount));
				}

				// ⑤ ④のチェックによってＮＧが見つかった場合は金額の調整を行う
				if (checkNgPaymentMap.size() > 0) {
					String targetGoodsId = null;
					Integer targetSalesDetailsNo = null;
					for (RecalculateKey key : newSaleProceedsMap.keySet()) {
						// 特定の商品に着目して支払い金額の調整を行う（商品単位で見た場合、合計金額が変化しないようにするため）
						if (targetGoodsId != null && !key.getGoodsId().equals(targetGoodsId)) continue;
						if (targetSalesDetailsNo != null && !key.getSalesDetailsNo().equals(targetSalesDetailsNo)) continue;
						if (targetGoodsId == null) targetGoodsId = key.getGoodsId();
						if (targetSalesDetailsNo == null) targetSalesDetailsNo = key.getSalesDetailsNo();

						String paymentTypeCd = key.getPaymentTypeCd();
						if (checkNgPaymentMap.containsKey(paymentTypeCd)) {
							BigDecimal newSaleProceeds = newSaleProceedsMap.get(key);
							newSaleProceeds = newSaleProceeds.add(checkNgPaymentMap.remove(paymentTypeCd));
							newSaleProceedsMap.put(key, newSaleProceeds);
						}

						// チェックＮＧが全て解消されたらループから強制的に抜ける
						if (checkNgPaymentMap.size() == 0) break;
					}
				}

				// ⑥ ⑤による金額調整後、商品ごとの金額を合計する
				Map<RecalculateKey, BigDecimal> newSalesProceedsSummaryUnitGoodsIdMap = new HashMap<RecalculateKey, BigDecimal>();
				for (Map.Entry<RecalculateKey, BigDecimal> entry : newSaleProceedsMap.entrySet()) {
					BigDecimal newSaleProceeds = entry.getValue();
					RecalculateKey summaryKey = new RecalculateKey(entry.getKey().getSalesNo(), entry.getKey().getSalesDetailsNo(), entry.getKey().getGoodsId(), "");
					if (!newSalesProceedsSummaryUnitGoodsIdMap.containsKey(summaryKey)) newSalesProceedsSummaryUnitGoodsIdMap.put(summaryKey, BigDecimal.ZERO);
					newSalesProceedsSummaryUnitGoodsIdMap.put(summaryKey, newSalesProceedsSummaryUnitGoodsIdMap.get(summaryKey).add(newSaleProceeds));
				}

				// ⑦ ⑥で合算した按分後の売上金額と商品ごとの売上金額のチェックを行う
				Map<RecalculateKey, BigDecimal> checkNgGoodsMap = new HashMap<RecalculateKey, BigDecimal>();
				for (RecalculateKey key : this.goodsAmountMap.keySet()) {
					BigDecimal goodsAmount = this.goodsAmountMap.get(key);
					BigDecimal newGoodsAmount = newSalesProceedsSummaryUnitGoodsIdMap.get(key);
					if (goodsAmount.compareTo(newGoodsAmount) != 0) checkNgGoodsMap.put(key, goodsAmount.subtract(newGoodsAmount));
				}

				// ⑧ ⑦のチェックによってＮＧが見つかった場合は金額の調整を行う
				if (checkNgGoodsMap.size() > 0) {
					String paymentTypeCd = null;
					for (RecalculateKey key : newSaleProceedsMap.keySet()) {
						// 特定のクレジットカードまたは商品券に着目して支払い金額の調整を行う（クレジットカードまたは商品券単位で見た場合、合計金額が変化しないようにするため）
						if (paymentTypeCd != null && !key.getPaymentTypeCd().equals(paymentTypeCd)) continue;
						if (paymentTypeCd == null) paymentTypeCd = key.getPaymentTypeCd();

						RecalculateKey ckeckNgKey = new RecalculateKey(key.getSalesNo(), key.getSalesDetailsNo(), key.getGoodsId(), "");
						if (checkNgGoodsMap.containsKey(ckeckNgKey)) {
							BigDecimal newSaleProceeds = newSaleProceedsMap.get(key);
							newSaleProceeds = newSaleProceeds.add(checkNgGoodsMap.remove(ckeckNgKey));
							newSaleProceedsMap.put(key, newSaleProceeds);
						}

						// チェックＮＧが全て解消されたらループから強制的に抜ける
						if (checkNgGoodsMap.size() == 0) break;
					}
				}

				// ⑨ 再計算後の商品代金を元のオブジェクトに設定する
				for (RinxReportDto dto : this.recalculateItemList) {
					RecalculateKey key             = new RecalculateKey(dto.getSalesNo(), dto.getSalesDetailsNo(), dto.getGoodsId(), dto.getPaymentType());
					BigDecimal     newSaleProceeds = newSaleProceedsMap.get(key);
					dto.setSaleProceeds(newSaleProceeds.intValue());
				}
			}

			return this.recalculateItemList;
		}
	}

	/**
	 * クレジットカードまたは商品券での支払いを商品ごとに按分するためのキー情報
	 * @author t.kitagawa
	 */
	private class RecalculateKey implements Comparable<RecalculateKey> {
		/** レシート番号 */
		private final Integer salesNo;
		/** 売上明細番号 */
		private final Integer salesDetailsNo;
		/** 商品ID */
		private final String goodsId;
		/** クレジットカード種類コード または 商品券種類コード */
		private final String paymentTypeCd;

		/**
		 * コンストラクタ
		 * プライベートクラスのため非公開とする
		 * @param salesNo レシート番号
		 * @param salesDetailsNo 売上明細番号
		 * @param goodsId 商品ID
		 * @param paymentTypeCd クレジットカード種類コード または 商品券種類コード
		 */
		RecalculateKey(Integer salesNo, Integer salesDetailsNo, String goodsId, String paymentTypeCd) {
			this.salesNo = salesNo;
			this.salesDetailsNo = salesDetailsNo;
			this.goodsId = goodsId;
			this.paymentTypeCd = paymentTypeCd;
			return;
		}

		/**
		 * レシート番号を取得する
		 * @return レシート番号
		 */
		Integer getSalesNo() {return this.salesNo;}
		/**
		 * 売上明細番号を取得する
		 * @return 売上明細番号
		 */
		Integer getSalesDetailsNo() {return this.salesDetailsNo;}
		/**
		 * 商品IDを取得する
		 * @return 商品ID
		 */
		String getGoodsId() {return this.goodsId;}
		/**
		 * クレジットカード種類コード または 商品券種類コード を取得する
		 * @return クレジットカード種類コード または 商品券種類コード
		 */
		String getPaymentTypeCd() {return this.paymentTypeCd;}

		/**
		 * 引数に指定されたオブジェクトとの順序を比較する
		 * @return 判定された順序（このインスタンスが先順：負数、同順：0、引数のオブジェクトが先順：正数）
		 */
		public int compareTo(RecalculateKey o) {
			// 1.レシート番号
			if (this.getSalesNo().compareTo(o.getSalesNo()) != 0) return this.getSalesNo().compareTo(o.getSalesNo());
			// 2.売上明細番号
			if (this.getSalesDetailsNo().compareTo(o.getSalesDetailsNo()) != 0) return this.getSalesDetailsNo().compareTo(o.getSalesDetailsNo());
			// 3.商品ID
			if (this.getGoodsId().compareTo(o.getGoodsId()) != 0) return this.getGoodsId().compareTo(o.getGoodsId());
			// 4.支払金種
			if (this.getPaymentTypeCd().compareTo(o.getPaymentTypeCd()) != 0) return this.getPaymentTypeCd().compareTo(o.getPaymentTypeCd());
			return 0;
		}

		/**
		 * 引数に指定されたオブジェクトが自身と一致しているかを確認する
		 * @return 引数のオブジェクトがこのインスタンスと一致している場合 true
		 */
		public boolean equals(Object o) {
			if (!(o instanceof RecalculateKey)) return false;
			return (compareTo((RecalculateKey) o) == 0);
		}

		/**
		 * このインスタンスのハッシュ値を取得する
		 * （Map クラスで一致する key を探索するために使用する）
		 * @return ハッシュ値
		 */
		public int hashCode() {return (this.salesNo.toString() + ":" + this.salesDetailsNo.toString() + ":" + this.goodsId + ":" + this.paymentTypeCd).hashCode();}
	}
}
