package jp.co.groony.hm.dto;

import java.sql.Timestamp;

/**
 * チャージチケット履歴・チャージチケット利用履歴の共通項目入出力用インターフェース
 * @author t.kitagawa
 */
public interface SalesChargeTicketsHistoryCommonInterface {
	/**
	 * 会社コードを取得する
	 * @return 会社コード
	 */
	Integer getCompanyCd();

	/**
	 * 会社コードを設定する
	 * @param companyCd 会社コード
	 */
	void setCompanyCd(Integer companyCd);

	/**
	 * 店舗コードを取得する
	 * @return 店舗コード
	 */
	Integer getOfficeCd();

	/**
	 * 店舗コードを設定する
	 * @param officeCd 店舗コード
	 */
	void setOfficeCd(Integer officeCd);

	/**
	 * 端末ＩＤを取得する
	 * @return 端末ＩＤ
	 */
	String getTermId();

	/**
	 * 端末ＩＤを設定する
	 * @param termId 端末ＩＤ
	 */
	void setTermId(String termId);

	/**
	 * レシート番号を取得する
	 * @return レシート番号
	 */
	Integer getSalesNo();

	/**
	 * レシート番号を設定する
	 * @param salesNo レシート番号
	 */
	void setSalesNo(Integer salesNo);

	/**
	 * 販売済チャージチケット店舗コードを取得する
	 * @return 販売済チャージチケット店舗コード
	 */
	Integer getSctOfficeCd();

	/**
	 * 販売済チャージチケット店舗コードを設定する
	 * @param sctOfficeCd 販売済チャージチケット店舗コード
	 */
	void setSctOfficeCd(Integer sctOfficeCd);

	/**
	 * 販売済チャージチケット端末ＩＤを取得する
	 * @return 販売済チャージチケット端末ＩＤ
	 */
	String getSctTermId();

	/**
	 * 販売済チャージチケット端末ＩＤを設定する
	 * @param sctTermId 販売済チャージチケット端末ＩＤ
	 */
	void setSctTermId(String sctTermId);

	/**
	 * 販売済チャージチケット番号を取得する
	 * @return 販売済チャージチケット番号
	 */
	Integer getSalesChargeTicketsNo();

	/**
	 * 販売済チャージチケット番号を設定する
	 * @param salesChargeTicketsNo 販売済チャージチケット番号
	 */
	void setSalesChargeTicketsNo(Integer salesChargeTicketsNo);

	/**
	 * 会員番号を取得する
	 * @return 会員番号
	 */
	String getKaiinNo();

	/**
	 * 会員番号を設定する
	 * @param kaiinNo 会員番号
	 */
	void setKaiinNo(String kaiinNo);

	/**
	 * 商品グループを取得する
	 * @return 商品グループ
	 */
	String getGoodsGroup();

	/**
	 * 商品グループを設定する
	 * @param goodsGroup 商品グループ
	 */
	void setGoodsGroup(String goodsGroup);

	/**
	 * 商品ＩＤを取得する
	 * @return 商品ＩＤ
	 */
	String getGoodsId();

	/**
	 * 商品ＩＤを設定する
	 * @param goodsId 商品ＩＤ
	 */
	void setGoodsId(String goodsId);

	/**
	 * 商品名を取得する
	 * @return 商品名
	 */
	String getGoodsName();

	/**
	 * 商品名を設定する
	 * @param goodsName 商品名
	 */
	void setGoodsName(String goodsName);

	/**
	 * 登録ユーザを取得する
	 * @return 登録ユーザ
	 */
	String getRegUser();

	/**
	 * 登録ユーザを設定する
	 * @param regUser 登録ユーザ
	 */
	void setRegUser(String regUser);

	/**
	 * 登録日付を取得する
	 * @return 登録日付
	 */
	Timestamp getRegDate();

	/**
	 * 登録日付を設定する
	 * @param regDate 登録日付
	 */
	void setRegDate(Timestamp regDate);

	/**
	 * 更新ユーザを取得する
	 * @return 更新ユーザ
	 */
	String getUpdUser();

	/**
	 * 更新ユーザを設定する
	 * @param updUser 更新ユーザ
	 */
	void setUpdUser(String updUser);

	/**
	 * 処理済フラグを取得する
	 * @return 処理済フラグ
	 */
	Boolean getProcessedFlg();

	/**
	 * 処理済フラグを設定する
	 * @param processedFlg 処理済フラグ
	 */
	void setProcessedFlg(Boolean processedFlg);
}
