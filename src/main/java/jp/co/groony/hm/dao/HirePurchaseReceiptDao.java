package jp.co.groony.hm.dao;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.CheckSingleRowUpdate;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.HirePurchaseReceiptDto;

/**
 * 分割払レシートDAO
 */
@S2Dao(bean = HirePurchaseReceiptDto.class)
public interface HirePurchaseReceiptDao {

	/**
	 * 全件検索
	 * 
	 * @return
	 */
	public HirePurchaseReceiptDto[] selectAll();

	/**
	 * 主キー検索
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @return
	 */
	@Sql(
		"SELECT * \r\n" +
		"FROM hire_purchase_receipt\r\n" + 
		"WHERE company_cd = /*companyCd*/ \r\n" + 
		"AND office_cd = /*officeCd*/ \r\n" + 
		"AND term_id = /*termId*/ \r\n" + 
		"AND sales_no = /*salesNo*/ "
			)
	@Arguments( { "companyCd", "officeCd", "termId", "salesNo" })
	public HirePurchaseReceiptDto selectById(Integer companyCd, Integer officeCd, String termId, Integer salesNo);

	/**
	 * 登録
	 * 
	 * @param dto
	 * @return
	 */
	@CheckSingleRowUpdate(false)
	public int insert(HirePurchaseReceiptDto dto);

	/**
	 * 更新
	 * 
	 * @param dto
	 * @return
	 */
	public int update(HirePurchaseReceiptDto dto);

	/**
	 * 削除
	 * 
	 * @param dto
	 * @return
	 */
	public int delete(HirePurchaseReceiptDto dto);
}
