/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.sql.Timestamp;
import java.util.List;

import org.seasar.dao.annotation.tiger.Bean;
import org.seasar.dao.annotation.tiger.Column;

/**
 * @author h.ikemoto
 *
 */
@Bean(table="kokyaku_group_item")
public class KokyakuGroupItemDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 8271261756394247771L;
	/**
	 *
	 */
	private Integer companyCd;
	/**
	 *
	 */
	private Integer kokyakuGroupCode;
	/**
	 *
	 */
	private Integer rowNo;
	/**
	 *
	 */
	private Integer colNo;
	/**
	 *
	 */
	private String kgiItemName;
	/**
	 *
	 */
	private String kgiItemAttri;
	/**
	 *
	 */
	private Boolean kgiItemSearchFlg;
	/**
	 *
	 */
	private Integer kgiItemNoticeKbn;
	/**
	 *
	 */
	private Integer kgiItemNoticeEvery;
	/**
	 *
	 */
	private Integer kgiItemDayBefore;

	/**
	 *
	 */
	private Integer kgiItemCd;

	/**
	 * 通信毎文字列
	 */
	private String kgiItemNoticeEveryStr;


	/**
	 * 画面からの入力がここに入る。テーブルのカラムではない
	 */
	private String itemColumnValue;

	/**
	 * 日付検索用from入力がここに入る。テーブルのカラムではない
	 */
	private String itemColumnValueFrom;

	/**
	 * 日付検索用to入力がここに入る。テーブルのカラムではない
	 */
	private String itemColumnValueTo;

	/**
	 * リスト項目のDTOリスト
	 */
	private List<KokyakuGroupItemOptionDto> kokyakuGroupItemOptionDtoItems;

	/**
	 * 検索日（現在日にkgiItemDayBeforeを加算した日付）
	 */
	private Timestamp noticeSearchDate;

	/**
	 * 検索日が2月末か否か
	 */
	private boolean noticeSearchDateIsFebEnd;

	/**
	 * 検索日が月末か否か
	 */
	private boolean noticeSearchDateIsMonthEnd;

	/**
	 * 入力チェックエラー
	 */
	private boolean validateErrFlg;

	/**
	 * コンストラクタ
	 */
	public KokyakuGroupItemDto() {
		super();
	}

	/**
	 * コンストラクタ
	 * @param companyCd
	 * @param kokyakuGroupCode
	 * @param rowNo
	 * @param kokyakuGroupItemDtoItems
	 */
	public KokyakuGroupItemDto(Integer companyCd, Integer kokyakuGroupCode, Integer rowNo, Integer colNo, String kgiItemAttri) {
		super();
		this.companyCd = companyCd;
		this.kokyakuGroupCode = kokyakuGroupCode;
		this.rowNo = rowNo;
		this.colNo = colNo;
		this.kgiItemAttri = kgiItemAttri;
	}

	/**
	 * コンストラクタ
	 * @param companyCd
	 * @param kokyakuGroupCode
	 * @param rowNo
	 * @param kokyakuGroupItemDtoItems
	 */
	public KokyakuGroupItemDto(Integer companyCd, Integer kokyakuGroupCode, Integer rowNo, Integer colNo, String kgiItemAttri, List<KokyakuGroupItemOptionDto> kokyakuGroupItemOptionDtoItems) {
		super();
		this.companyCd = companyCd;
		this.kokyakuGroupCode = kokyakuGroupCode;
		this.rowNo = rowNo;
		this.colNo = colNo;
		this.kgiItemAttri = kgiItemAttri;
		this.kokyakuGroupItemOptionDtoItems = kokyakuGroupItemOptionDtoItems;
	}

	/**
	 * クローン
	 */
	public KokyakuGroupItemDto clone() {

		KokyakuGroupItemDto cloneDto = new KokyakuGroupItemDto();

    	cloneDto.companyCd = this.companyCd;
    	cloneDto.kokyakuGroupCode = this.kokyakuGroupCode;
    	cloneDto.rowNo = this.rowNo;
    	cloneDto.colNo = this.colNo;
    	cloneDto.kgiItemName = this.kgiItemName;
    	cloneDto.kgiItemAttri = this.kgiItemAttri;
    	cloneDto.kgiItemSearchFlg = this.kgiItemSearchFlg;
    	cloneDto.kgiItemNoticeKbn = this.kgiItemNoticeKbn;
    	cloneDto.kgiItemNoticeEvery = this.kgiItemNoticeEvery;
    	cloneDto.kgiItemDayBefore = this.kgiItemDayBefore;
    	cloneDto.kgiItemCd = this.kgiItemCd;
    	cloneDto.kgiItemNoticeEveryStr = this.kgiItemNoticeEveryStr;
    	cloneDto.itemColumnValue = this.itemColumnValue;
    	cloneDto.itemColumnValueFrom = this.itemColumnValueFrom;
    	cloneDto.itemColumnValueTo = this.itemColumnValueTo;
    	//これだけ参照渡し。現在、値渡しの必要ないから
    	cloneDto.kokyakuGroupItemOptionDtoItems = this.kokyakuGroupItemOptionDtoItems;
    	cloneDto.noticeSearchDate = this.noticeSearchDate;
    	cloneDto.noticeSearchDateIsFebEnd = this.noticeSearchDateIsFebEnd;
    	cloneDto.noticeSearchDateIsMonthEnd = this.noticeSearchDateIsMonthEnd;
    	cloneDto.validateErrFlg = this.validateErrFlg;

		return cloneDto;
	}

	/**
	 * @return companyCd
	 */
	@Column("company_cd")
	public Integer getCompanyCd() {
		return companyCd;
	}

	/**
	 * @param companyCd セットする companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @return kokyakuGroupCode
	 */
	@Column("kokyaku_group_code")
	public Integer getKokyakuGroupCode() {
		return kokyakuGroupCode;
	}

	/**
	 * @param kokyakuGroupCode セットする kokyakuGroupCode
	 */
	public void setKokyakuGroupCode(Integer kokyakuGroupCode) {
		this.kokyakuGroupCode = kokyakuGroupCode;
	}

	/**
	 * @return rowNo
	 */
	@Column("row_no")
	public Integer getRowNo() {
		return rowNo;
	}

	/**
	 * @param rowNo セットする rowNo
	 */
	public void setRowNo(Integer rowNo) {
		this.rowNo = rowNo;
	}

	/**
	 * @return colNo
	 */
	@Column("col_no")
	public Integer getColNo() {
		return colNo;
	}

	/**
	 * @param colNo セットする colNo
	 */
	public void setColNo(Integer colNo) {
		this.colNo = colNo;
	}

	/**
	 * @return kgiItemName
	 */
	@Column("kgi_item_name")
	public String getKgiItemName() {
		return kgiItemName;
	}

	/**
	 * @param kgiItemName セットする kgiItemName
	 */
	public void setKgiItemName(String kgiItemName) {
		this.kgiItemName = kgiItemName;
	}

	/**
	 * @return kgiItemAttri
	 */
	@Column("kgi_item_attri")
	public String getKgiItemAttri() {
		return kgiItemAttri;
	}

	/**
	 * @param kgiItemAttri セットする kgiItemAttri
	 */
	public void setKgiItemAttri(String kgiItemAttri) {
		this.kgiItemAttri = kgiItemAttri;
	}

	/**
	 * @return kgiItemSearchFlg
	 */
	@Column("kgi_item_search_flg")
	public Boolean getKgiItemSearchFlg() {
		return kgiItemSearchFlg;
	}

	/**
	 * @param kgiItemSearchFlg セットする kgiItemSearchFlg
	 */
	public void setKgiItemSearchFlg(Boolean kgiItemSearchFlg) {
		this.kgiItemSearchFlg = kgiItemSearchFlg;
	}

	/**
	 * @return kgiItemNoticeKbn
	 */
	@Column("kgi_item_notice_kbn")
	public Integer getKgiItemNoticeKbn() {
		return kgiItemNoticeKbn;
	}

	/**
	 * @param kgiItemNoticeKbn セットする kgiItemNoticeKbn
	 */
	public void setKgiItemNoticeKbn(Integer kgiItemNoticeKbn) {
		this.kgiItemNoticeKbn = kgiItemNoticeKbn;
	}

	/**
	 * @return kgiItemNoticeEvery
	 */
	@Column("kgi_item_notice_every")
	public Integer getKgiItemNoticeEvery() {
		return kgiItemNoticeEvery;
	}

	/**
	 * @param kgiItemNoticeEvery セットする kgiItemNoticeEvery
	 */
	public void setKgiItemNoticeEvery(Integer kgiItemNoticeEvery) {
		this.kgiItemNoticeEvery = kgiItemNoticeEvery;
	}

	/**
	 * @return kgiItemDayBefore
	 */
	@Column("kgi_item_day_before")
	public Integer getKgiItemDayBefore() {
		return kgiItemDayBefore;
	}

	/**
	 * @param kgiItemDayBefore セットする kgiItemDayBefore
	 */
	public void setKgiItemDayBefore(Integer kgiItemDayBefore) {
		this.kgiItemDayBefore = kgiItemDayBefore;
	}

	/**
	 * @return kokyakuGroupItemOptionDtoItems
	 */
	public List<KokyakuGroupItemOptionDto> getKokyakuGroupItemOptionDtoItems() {
		return kokyakuGroupItemOptionDtoItems;
	}

	/**
	 * @param kokyakuGroupItemOptionDtoItems セットする kokyakuGroupItemOptionDtoItems
	 */
	public void setKokyakuGroupItemOptionDtoItems(
			List<KokyakuGroupItemOptionDto> kokyakuGroupItemOptionDtoItems) {
		this.kokyakuGroupItemOptionDtoItems = kokyakuGroupItemOptionDtoItems;
	}

	/**
	 * @return itemColumnValue
	 */
	public String getItemColumnValue() {
		return itemColumnValue;
	}

	/**
	 * @param itemColumnValue セットする itemColumnValue
	 */
	public void setItemColumnValue(String itemColumnValue) {
		this.itemColumnValue = itemColumnValue;
	}

	/**
	 * @return itemColumnValueFrom
	 */
	public String getItemColumnValueFrom() {
		return itemColumnValueFrom;
	}

	/**
	 * @param itemColumnValueFrom セットする itemColumnValueFrom
	 */
	public void setItemColumnValueFrom(String itemColumnValueFrom) {
		this.itemColumnValueFrom = itemColumnValueFrom;
	}

	/**
	 * @return itemColumnValueTo
	 */
	public String getItemColumnValueTo() {
		return itemColumnValueTo;
	}

	/**
	 * @param itemColumnValueTo セットする itemColumnValueTo
	 */
	public void setItemColumnValueTo(String itemColumnValueTo) {
		this.itemColumnValueTo = itemColumnValueTo;
	}

	/**
	 * @return kgiItemCd
	 */
	public Integer getKgiItemCd() {
		return kgiItemCd;
	}

	/**
	 * @param kgiItemCd セットする kgiItemCd
	 */
	public void setKgiItemCd(Integer kgiItemCd) {
		this.kgiItemCd = kgiItemCd;
	}

	/**
	 * @return kgiItemNoticeEveryStr
	 */
	public String getKgiItemNoticeEveryStr() {
		return kgiItemNoticeEveryStr;
	}

	/**
	 * @param kgiItemNoticeEveryStr セットする kgiItemNoticeEveryStr
	 */
	public void setKgiItemNoticeEveryStr(String kgiItemNoticeEveryStr) {
		this.kgiItemNoticeEveryStr = kgiItemNoticeEveryStr;
	}

	/**
	 * @return noticeSearchDate
	 */
	public Timestamp getNoticeSearchDate() {
		return noticeSearchDate;
	}

	/**
	 * @param noticeSearchDate セットする noticeSearchDate
	 */
	public void setNoticeSearchDate(Timestamp noticeSearchDate) {
		this.noticeSearchDate = noticeSearchDate;
	}

	/**
	 * @return noticeSearchDateIsFebEnd
	 */
	public boolean isNoticeSearchDateIsFebEnd() {
		return noticeSearchDateIsFebEnd;
	}

	/**
	 * @param noticeSearchDateIsFebEnd セットする noticeSearchDateIsFebEnd
	 */
	public void setNoticeSearchDateIsFebEnd(boolean noticeSearchDateIsFebEnd) {
		this.noticeSearchDateIsFebEnd = noticeSearchDateIsFebEnd;
	}

	/**
	 * @return noticeSearchDateIsMonthEnd
	 */
	public boolean isNoticeSearchDateIsMonthEnd() {
		return noticeSearchDateIsMonthEnd;
	}

	/**
	 * @param noticeSearchDateIsMonthEnd セットする noticeSearchDateIsMonthEnd
	 */
	public void setNoticeSearchDateIsMonthEnd(boolean noticeSearchDateIsMonthEnd) {
		this.noticeSearchDateIsMonthEnd = noticeSearchDateIsMonthEnd;
	}

	/**
	 * @return validateErrFlg
	 */
	public boolean isValidateErrFlg() {
		return validateErrFlg;
	}

	/**
	 * @param validateErrFlg セットする validateErrFlg
	 */
	public void setValidateErrFlg(boolean validateErrFlg) {
		this.validateErrFlg = validateErrFlg;
	}



}
