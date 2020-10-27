/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.teeda.extension.util.UploadedFile;

/**
 * @author T.Ohuchi
 *
 */
@Bean(table="beauty_thumbnail_catalog")
public class BeautyThumbnailCatalogDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -5759763732939788458L;

	/**
	 * 会社コード
	 */
	public Integer companyCd;

	/**
	 * 店舗コード
	 */
	public Integer officeCd;

	/**
	 * 店舗名
	 */
	public String ofName;


	/**
	 * カタログコードSeqNo
	 */
	private Integer catalogCd;

	/**
	 * 画像ファイル名称
	 */
	private String catalogName;

	/**
	 * 画像ファイルパス
	 */
	private String catalogPath;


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

	//////////////////////////////////////
	//サムネイル情報　LINK

	/**
	 * SeqNo
	 *
	 */
	private Long linkSeq;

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

	//////////////////////////////////////


	/**
	 * カテゴリ１(追加）
	 */
	private String catalog1ForIns;

	/**
	 * カテゴリ２(追加）
	 */
	private String catalog2ForIns;

	/**
	 * カテゴリ３(追加）
	 */
	private String catalog3ForIns;

	/**
	 * カテゴリ４(追加）
	 */
	private String catalog4ForIns;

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

////////////////////////////////////////////////////
////////////////////////////////////////////////////

	/**
	 * サムネイル画像ファイル（一覧）
	 */
	public UploadedFile psmReceiptImageFile;

	/**
	 * サムネイル画像ファイル名（一覧）
	 */
	public String psmReceiptImageFileName;

	/**
	 * サムネイル画像ファイルの伸縮率（一覧）
	 */
	public Integer psmReceiptImageRate;

	/**
	 * サムネイル画像 元ファイル名（一覧）
	 */
	public String orgImageFileName;

	/**
	 * サムネイル画像 アップロードフラグ（一覧）
	 */
	public boolean uplImageFileFlg;

	/**
	 * タイトル(大項目)コード（一覧用）
	 */
	private Integer titleCategoryCd;

	/**
	 * 項目(小項目)コード（一覧用）
	 */
	private Integer detailsCategoryCd;

////////////////////////////////////////////////////
////////////////////////////////////////////////////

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
	 * カタログコード（一覧用）を取得します。
	 * @return カタログコード（一覧用）
	 */
	public Integer getCatalogCd() {
	    return catalogCd;
	}
	/**
	 * タイトル(大項目)コード（一覧用）を設定します。
	 * @param catalogCd タイトル(大項目)コード（一覧用）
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

	/**
	 * サムネイル画像
	 * @return catalogName
	 */
	public String getCatalogName() {
		return catalogName;
	}

	/**
	 * @param catalogName 設定する catalogName
	 */
	public void setCatalogName(String catalogName) {
		this.catalogName = catalogName;
	}

	/**
	 * サムネイル画像ファイルパス
	 * @return catalogPath
	 */
	public String getCatalogPath() {
		return catalogPath;
	}

	/**
	 * @param catalogPath 設定する catalogPath
	 */
	public void setCatalogPath(String catalogPath) {
		this.catalogPath = catalogPath;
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
	 * カテゴリ１(追加）を取得します。
	 * @return カテゴリ１(追加）
	 */
	public String getCatalog1ForIns() {
	    return catalog1ForIns;
	}
	/**
	 * カテゴリ１(追加）を設定します。
	 * @param catalog1ForIns カテゴリ１(追加）
	 */
	public void setCatalog1ForIns(String catalog1ForIns) {
	    this.catalog1ForIns = catalog1ForIns;
	}
	/**
	 * カテゴリ２(追加）を取得します。
	 * @return カテゴリ２(追加）
	 */
	public String getCatalog2ForIns() {
	    return catalog2ForIns;
	}
	/**
	 * カテゴリ２(追加）を設定します。
	 * @param catalog2ForIns カテゴリ２(追加）
	 */
	public void setCatalog2ForIns(String catalog2ForIns) {
	    this.catalog2ForIns = catalog2ForIns;
	}
	/**
	 * カテゴリ３(追加）を取得します。
	 * @return カテゴリ３(追加）
	 */
	public String getCatalog3ForIns() {
	    return catalog3ForIns;
	}
	/**
	 * カテゴリ３(追加）を設定します。
	 * @param catalog3ForIns カテゴリ３(追加）
	 */
	public void setCatalog3ForIns(String catalog3ForIns) {
	    this.catalog3ForIns = catalog3ForIns;
	}
	/**
	 * カテゴリ４(追加）を取得します。
	 * @return カテゴリ４(追加）
	 */
	public String getCatalog4ForIns() {
	    return catalog4ForIns;
	}
	/**
	 * カテゴリ４(追加）を設定します。
	 * @param catalog4ForIns カテゴリ４(追加）
	 */
	public void setCatalog4ForIns(String catalog4ForIns) {
	    this.catalog4ForIns = catalog4ForIns;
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
	 * サムネイル画像ファイル（一覧）を取得します。
	 * @return サムネイル画像ファイル（一覧）
	 */
	public UploadedFile getPsmReceiptImageFile() {
	    return psmReceiptImageFile;
	}
	/**
	 * サムネイル画像ファイル（一覧）を設定します。
	 * @param psmReceiptImageFile サムネイル画像ファイル（一覧）
	 */
	public void setPsmReceiptImageFile(UploadedFile psmReceiptImageFile) {
	    this.psmReceiptImageFile = psmReceiptImageFile;
	}
	/**
	 * サムネイル画像ファイル名（一覧）を取得します。
	 * @return ショップロゴファイル名（一覧）
	 */
	public String getPsmReceiptImageFileName() {
	    return psmReceiptImageFileName;
	}
	/**
	 * サムネイル画像ファイル名（一覧）を設定します。
	 * @param psmReceiptImageFileName ショップロゴファイル名（一覧）
	 */
	public void setPsmReceiptImageFileName(String psmReceiptImageFileName) {
	    this.psmReceiptImageFileName = psmReceiptImageFileName;
	}
	/**
	 * サムネイル画像ファイルの伸縮率（一覧）を取得します。
	 * @return サムネイル画像ファイルの伸縮率（一覧）
	 */
	public Integer getPsmReceiptImageRate() {
	    return psmReceiptImageRate;
	}
	/**
	 * サムネイル画像ファイルの伸縮率（一覧）を設定します。
	 * @param psmReceiptImageRate サムネイル画像ファイルの伸縮率（一覧）
	 */
	public void setPsmReceiptImageRate(Integer psmReceiptImageRate) {
	    this.psmReceiptImageRate = psmReceiptImageRate;
	}
	/**
	 * サムネイル画像 元ファイル名（一覧）を取得します。
	 * @return サムネイル画像 元ファイル名（一覧）
	 */
	public String getOrgImageFileName() {
	    return orgImageFileName;
	}
	/**
	 * サムネイル画像 元ファイル名（一覧）を設定します。
	 * @param orgImageFileName サムネイル画像 元ファイル名（一覧）
	 */
	public void setOrgImageFileName(String orgImageFileName) {
	    this.orgImageFileName = orgImageFileName;
	}
	/**
	 * サムネイル画像 アップロードフラグ（一覧）を取得します。
	 * @return サムネイル画像 アップロードフラグ（一覧）
	 */
	public boolean isUplImageFileFlg() {
	    return uplImageFileFlg;
	}
	/**
	 * サムネイル画像 アップロードフラグ（一覧）を設定します。
	 * @param uplImageFileFlg サムネイル画像 アップロードフラグ（一覧）
	 */
	public void setUplImageFileFlg(boolean uplImageFileFlg) {
	    this.uplImageFileFlg = uplImageFileFlg;
	}
	/**
	 * タイトル(大項目)コード（一覧用）を取得します。
	 * @return タイトル(大項目)コード（一覧用）
	 */
	public Integer getTitleCategoryCd() {
	    return titleCategoryCd;
	}
	/**
	 * タイトル(大項目)コード（一覧用）を設定します。
	 * @param titleCategoryCd タイトル(大項目)コード（一覧用）
	 */
	public void setTitleCategoryCd(Integer titleCategoryCd) {
	    this.titleCategoryCd = titleCategoryCd;
	}
	/**
	 * 項目(小項目)コード（一覧用）を取得します。
	 * @return 項目(小項目)コード（一覧用）
	 */
	public Integer getDetailsCategoryCd() {
	    return detailsCategoryCd;
	}
	/**
	 * 項目(小項目)コード（一覧用）を設定します。
	 * @param detailsCategoryCd 項目(小項目)コード（一覧用）
	 */
	public void setDetailsCategoryCd(Integer detailsCategoryCd) {
	    this.detailsCategoryCd = detailsCategoryCd;
	}

}
