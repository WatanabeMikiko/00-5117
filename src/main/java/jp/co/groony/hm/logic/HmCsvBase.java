package jp.co.groony.hm.logic;

import java.math.BigDecimal;
import java.sql.Date;

import jp.co.groony.util.GrStr;

/**
 * CSV出力基本情報保持クラス
 */
public class HmCsvBase {

	/**
	 * 改行コード
	 */
	public static final String CRLF = "\r\n";

	/**
	 * POS使用有無固定部
	 */
	public static final String[] POS_COLUM = { "組数", "組単価" };

	/**
	 * ECサイト契約有無固定部
	 */
	public static final String[] EC_COLUM = { "送料", "手数料" };

	/**
	 * CSV出力区分
	 */
	public static enum SelectType {
		/**
		 * 区分：指定無し
		 */
		TYPE_NONE,
		/**
		 * 区分：現金
		 */
		TYPE_CASH,
		/**
		 * 区分：クレジットカード
		 */
		TYPE_CARD,
		/**
		 * 区分：商品券
		 */
		TYPE_CERTIFICATE,
		/**
		 * 区分：日付単位
		 */
		TYPE_DATE,
		/**
		 * 区分：月単位
		 */
		TYPE_MONTH,
		/**
		 * 区分：月単位（日別追加）
		 */
		TYPE_MONTH_ADD_DAILY,
		/**
		 * 区分：期間単位
		 */
		TYPE_TERM,
		/**
		 * 区分：日付単位（客層別）
		 */
		TYPE_DATE_CUSTOMER,
		/**
		 * 区分：月単位（客層別）
		 */
		TYPE_MONTH_CUSTOMER,
		/**
		 * 区分：期間単位（客層別）
		 */
		TYPE_TERM_CUSTOMER,
	}

	/**
	 * ヘッダ基準日
	 */
	private Date baseDate;

	/**
	 * POS端末使用有無
	 */
	private boolean isPosTerm;

	/**
	 * ECサイト契約有無
	 */
	private boolean isEcsite;

	/**
	 * 設定タイプ
	 */
	private SelectType selectType = SelectType.TYPE_NONE;

	/**
	 * コンストラクタ
	 *
	 * @param selectType
	 * @param baseDate
	 * @param isPosTerm
	 * @param isEcsite
	 */
	public HmCsvBase(SelectType selectType, Date baseDate, boolean isPosTerm,
			boolean isEcsite) {
		this.selectType = selectType;
		this.baseDate = baseDate;
		this.isPosTerm = isPosTerm;
		this.isEcsite = isEcsite;
	}

	/**
	 * 比較割合出力変換 空文字は[-] それ以外は後ろに[%]を付与
	 *
	 * @param conv
	 * @return
	 */
	public static String FormatPercent(BigDecimal conv) {
		if (conv == null || conv == BigDecimal.ZERO || conv.toString().equals("0")) {
			return "-";
		} else {
			return String.valueOf(conv.toString()) + "%";
		}
	}

	/**
	 * 比較割合出力変換 空文字は[-] それ以外は後ろに[%]を付与
	 *
	 * @param conv
	 * @return
	 */
	public static String FormatPercent(Integer conv) {
		if (conv == null || conv == 0) {
			return "-";
		} else {
			return String.valueOf(conv) + "%";
		}
	}

	/**
	 * CSV出力する際に前方に空白を付与する。
	 * ※日付項目がExcel形式により英語表示になってしまう為
	 * @param conv
	 * @return
	 */
	public static String FormatCsvDateFormat(String conv) {
		return " " + conv;
	}

	/**
	 * 小数点第2位を四捨五入して丸める。
	 * 例：変換前 1.45 ⇒ 1.5
	 *
	 * @param conv
	 * @return
	 */
	protected static String RoundOne(String conv) {
		return GrStr.fractionSpace(conv, 1, "", false);
	}

	public Date getBaseDate() {
		return baseDate;
	}

	public boolean isPosTerm() {
		return isPosTerm;
	}

	public boolean isEcsite() {
		return isEcsite;
	}

	public SelectType getSelectType() {
		return selectType;
	}

}
