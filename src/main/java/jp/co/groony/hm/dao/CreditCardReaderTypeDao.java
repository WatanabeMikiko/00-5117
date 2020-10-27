package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.CreditCardReaderTypeDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * クレジットカードリーダー種類Dao
 * @author t.kitagawa
 */
@S2Dao(bean=CreditCardReaderTypeDto.class)
public interface CreditCardReaderTypeDao {

	/**
	 * 引数に指定されたログインユーザーが所属する店舗のクレジットカードリーダー種類を選択する
	 * @param companyCd 会社コード
	 * @param haUserId ログインユーザーＩＤ
	 * @return
	 */
	@Sql(
			 " SELECT m.company_cd"
			+      ", m.office_cd"
			+      ", COALESCE(o.of_s_name, o.of_name) AS of_name"
			+      ", COALESCE(t.credit_card_reader_type_cd, 0) AS credit_card_reader_type_cd"
			+      ", t.reg_user"
			+      ", t.reg_date"
			+  " FROM hansoku_user u"
			+ " INNER JOIN tenpo_group_mapping m"
			+    " ON m.company_cd = u.company_cd"
			+   " AND m.tenpo_group_no = u.tenpo_group_no"
			+ " INNER JOIN office o"
			+    " ON o.company_cd = m.company_cd"
			+   " AND o.office_cd = m.office_cd"
			+  " LEFT JOIN credit_card_reader_type t"
			+    " ON t.company_cd = o.company_cd"
			+   " AND t.office_cd = o.office_cd"
			+ " WHERE u.company_cd = /*companyCd*/"
			+   " AND u.ha_user_id = /*haUserId*/"
			+ " ORDER BY"
			+       " o.of_sort_no"
		)
	@Arguments({"companyCd", "haUserId"})
	public List<CreditCardReaderTypeDto> selectByStaff(Integer companyCd, String haUserId);

	/**
	 * 特定店舗のクレジットカードリーダー種類を選択する
	 * @param companyCd 会社コード
	 * @param officeCd 店舗コード
	 * @return
	 */
	@Arguments({"company_cd","office_cd"})
	public CreditCardReaderTypeDto selectByOfficeCd(Integer companyCd, Integer officeCd);

	/**
	 * クレジットカードリーダー種類を登録する
	 * @param dto クレジットカードリーダー種類
	 * @return
	 */
	public int insert(CreditCardReaderTypeDto dto);

	/**
	 * クレジットカードリーダー種類を更新する
	 * @param dto クレジットカードリーダー種類
	 * @return
	 */
	@NoPersistentProperty({"regUser", "regDate"})
	public int update(CreditCardReaderTypeDto dto);
}
