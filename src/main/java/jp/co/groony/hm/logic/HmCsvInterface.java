package jp.co.groony.hm.logic;

import java.util.List;

/**
 * CSV出力に使用するインタフェース
 */
public interface HmCsvInterface {

	/**
	 * ヘッダ部印字情報作成
	 *
	 * @return 出力文字
	 */
	public String[] printHeader();

	/**
	 * ボディ部印字情報作成
	 *
	 * @return 出力文字
	 */
	public List<String[]> printBody();

	/**
	 * フッタ部印字情報作成
	 *
	 * @return 出力文字
	 */
	public String[] printFooter();

}
