/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;

/**
 * @author T.Ohuchi
 *
 */
@Bean(table="beauty_thumbnail_link")
public class BeautyThumbnailLinkDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 5892621462182381736L;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 店舗コード
	 */
	private Integer officeCd;

	/**
	 * 店舗名
	 */
	private String ofName;


	/**
	 * 項目コード１（追加）
	 *
	 */
	private Integer itemCd1ForIns;

	/**
	 * 項目コード２（追加）
	 *
	 */
	private Integer itemCd2ForIns;

	/**
	 * カタログコード（追加）
	 *
	 */
	private Integer catalogCdForIns;


	/**
	 * SeqNo
	 *
	 */
	private Long linkSeq;

	/**
	 * カテゴリ１(一覧）
	 */
	private String catalog1;

	/**
	 * カテゴリ２(一覧）
	 */
	private String catalog2;

	/**
	 * カテゴリ３(一覧）
	 */
	private String catalog3;

	/**
	 * カテゴリ４(一覧）
	 */
	private String catalog4;



	// 一覧////////////////////////

	/**
	 * 項目コード１（一覧）
	 *
	 */
	private Integer itemCd1;

	/**
	 * 項目コード２（一覧）
	 *
	 */
	private Integer itemCd2;

	/**
	 * カタログコード（一覧）
	 *
	 */
	private Integer catalogCd;


	/**
	 * 登録ユーザ
	 */
	private String regUser;
	/**
	 * 登録日付
	 */
	private Timestamp regDate;
	/**
	 * 更新ユーザ
	 */
	private String updUser;
	/**
	 * 更新日付
	 */
	private Timestamp updDate;


	/**
	 * 会社コードを取得します。
	 * @return 会社コード
	 */
	public Integer getCompanyCd() {
	    return companyCd;
	}
	/**
	 * 会社コードを設定します。
	 * @param companyCd 会社コード
	 */
	public void setCompanyCd(Integer companyCd) {
	    this.companyCd = companyCd;
	}
	/**
	 * 店舗コードを取得します。
	 * @return 店舗コード
	 */
	public Integer getOfficeCd() {
	    return officeCd;
	}
	/**
	 * 店舗コードを設定します。
	 * @param officeCd 店舗コード
	 */
	public void setOfficeCd(Integer officeCd) {
	    this.officeCd = officeCd;
	}
	/**
	 * 店舗名を取得します。
	 * @return 店舗名
	 */
	public String getOfName() {
	    return ofName;
	}
	/**
	 * 店舗名を設定します。
	 * @param ofName 店舗名
	 */
	public void setOfName(String ofName) {
	    this.ofName = ofName;
	}
	/**
	 * 項目コード１（追加）を取得します。
	 * @return 項目コード１（追加）
	 */
	public Integer getItemCd1ForIns() {
	    return itemCd1ForIns;
	}
	/**
	 * 項目コード１（追加）を設定します。
	 * @param itemCd1ForIns 項目コード１（追加）
	 */
	public void setItemCd1ForIns(Integer itemCd1ForIns) {
	    this.itemCd1ForIns = itemCd1ForIns;
	}
	/**
	 * 項目コード２（追加）を取得します。
	 * @return 項目コード２（追加）
	 */
	public Integer getItemCd2ForIns() {
	    return itemCd2ForIns;
	}
	/**
	 * 項目コード２（追加）を設定します。
	 * @param itemCd2ForIns 項目コード２（追加）
	 */
	public void setItemCd2ForIns(Integer itemCd2ForIns) {
	    this.itemCd2ForIns = itemCd2ForIns;
	}
	/**
	 * カタログコード（追加）を取得します。
	 * @return カタログコード（追加）
	 */
	public Integer getCatalogCdForIns() {
	    return catalogCdForIns;
	}
	/**
	 * カタログコード（追加）を設定します。
	 * @param catalogCdForIns カタログコード（追加）
	 */
	public void setCatalogCdForIns(Integer catalogCdForIns) {
	    this.catalogCdForIns = catalogCdForIns;
	}
	/**
	 * SeqNoを取得します。
	 * @return SeqNo
	 */
	public Long getLinkSeq() {
	    return linkSeq;
	}
	/**
	 * SeqNoを設定します。
	 * @param linkSeq SeqNo
	 */
	public void setLinkSeq(Long linkSeq) {
	    this.linkSeq = linkSeq;
	}
	/**
	 * カテゴリ１(一覧）を取得します。
	 * @return カテゴリ１(一覧）
	 */
	public String getCatalog1() {
	    return catalog1;
	}
	/**
	 * カテゴリ１(一覧）を設定します。
	 * @param catalog1 カテゴリ１(一覧）
	 */
	public void setCatalog1(String catalog1) {
	    this.catalog1 = catalog1;
	}
	/**
	 * カテゴリ２(一覧）を取得します。
	 * @return カテゴリ２(一覧）
	 */
	public String getCatalog2() {
	    return catalog2;
	}
	/**
	 * カテゴリ２(一覧）を設定します。
	 * @param catalog2 カテゴリ２(一覧）
	 */
	public void setCatalog2(String catalog2) {
	    this.catalog2 = catalog2;
	}
	/**
	 * カテゴリ３(一覧）を取得します。
	 * @return カテゴリ３(一覧）
	 */
	public String getCatalog3() {
	    return catalog3;
	}
	/**
	 * カテゴリ３(一覧）を設定します。
	 * @param catalog3 カテゴリ３(一覧）
	 */
	public void setCatalog3(String catalog3) {
	    this.catalog3 = catalog3;
	}
	/**
	 * カテゴリ４(一覧）を取得します。
	 * @return カテゴリ４(一覧）
	 */
	public String getCatalog4() {
	    return catalog4;
	}
	/**
	 * カテゴリ４(一覧）を設定します。
	 * @param catalog4 カテゴリ４(一覧）
	 */
	public void setCatalog4(String catalog4) {
	    this.catalog4 = catalog4;
	}
	/**
	 * 項目コード１（一覧）を取得します。
	 * @return 項目コード１（一覧）
	 */
	public Integer getItemCd1() {
	    return itemCd1;
	}
	/**
	 * 項目コード１（一覧）を設定します。
	 * @param itemCd1 項目コード１（一覧）
	 */
	public void setItemCd1(Integer itemCd1) {
	    this.itemCd1 = itemCd1;
	}
	/**
	 * 項目コード２（一覧）を取得します。
	 * @return 項目コード２（一覧）
	 */
	public Integer getItemCd2() {
	    return itemCd2;
	}
	/**
	 * 項目コード２（一覧）を設定します。
	 * @param itemCd2 項目コード２（一覧）
	 */
	public void setItemCd2(Integer itemCd2) {
	    this.itemCd2 = itemCd2;
	}
	/**
	 * カタログコード（一覧）を取得します。
	 * @return カタログコード（一覧）
	 */
	public Integer getCatalogCd() {
	    return catalogCd;
	}
	/**
	 * カタログコード（一覧）を設定します。
	 * @param catalogCd カタログコード（一覧）
	 */
	public void setCatalogCd(Integer catalogCd) {
	    this.catalogCd = catalogCd;
	}
	/**
	 * 登録ユーザを取得します。
	 * @return 登録ユーザ
	 */
	public String getRegUser() {
	    return regUser;
	}
	/**
	 * 登録ユーザを設定します。
	 * @param regUser 登録ユーザ
	 */
	public void setRegUser(String regUser) {
	    this.regUser = regUser;
	}
	/**
	 * 登録日付を取得します。
	 * @return 登録日付
	 */
	public Timestamp getRegDate() {
	    return regDate;
	}
	/**
	 * 登録日付を設定します。
	 * @param regDate 登録日付
	 */
	public void setRegDate(Timestamp regDate) {
	    this.regDate = regDate;
	}
	/**
	 * 更新ユーザを取得します。
	 * @return 更新ユーザ
	 */
	public String getUpdUser() {
	    return updUser;
	}
	/**
	 * 更新ユーザを設定します。
	 * @param updUser 更新ユーザ
	 */
	public void setUpdUser(String updUser) {
	    this.updUser = updUser;
	}
	/**
	 * 更新日付を取得します。
	 * @return 更新日付
	 */
	public Timestamp getUpdDate() {
	    return updDate;
	}
	/**
	 * 更新日付を設定します。
	 * @param updDate 更新日付
	 */
	public void setUpdDate(Timestamp updDate) {
	    this.updDate = updDate;
	}




}
