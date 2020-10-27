/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.CardBrandInfoDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author T.Ohuchi
 *
 */
@S2Dao(bean=CardBrandInfoDto.class)
public interface CardBrandInfoDao {

	/**
	 * @return
	 */
	public CardBrandInfoDto[] selectAll();


	/**
	 * クレジットカード決済を取得
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @return
	 */
	@Sql(
			"SELECT " +
				"o.company_cd, " +
				"o.office_cd, " +
				"o.of_name, " +
				"cad.card_settlement_kbn, " +
				"cad.card_ip_cd, " +
				"cad.cr_term_id, " +
				"cad.card_type_cd " +
			"FROM " +
				"office o " +
			"INNER JOIN " +
				"card_brand_info cad " +
			"ON " +
				"o.office_cd = cad.office_cd " +
			"AND " +
				"o.company_cd = cad.company_cd " +
			"WHERE " +
				"o.company_cd = /*companyCd*/ " +
			"AND " +
				"o.office_cd IN ( " +
					"SELECT office_cd FROM tenpo_group_mapping WHERE tenpo_group_no = /*tenpoGroupNo*/ ) " +
			"ORDER BY o.of_sort_no, o.office_cd")
	@Arguments( { "companyCd", "tenpoGroupNo" })
	public List<CardBrandInfoDto> selectCardBrandTenpoGroupNo(Integer companyCd, Integer tenpoGroupNo);

	/**
	 * クレジットカード決済を取得
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @return
	 */
	@Sql(
			  " SELECT DISTINCT"
			+        " o.company_cd"
			+       ", o.office_cd"
			+       ", o.of_name"
			+       ", c.cr_term_id"
			+       ", c.card_brand_cd"
			+       ", c.card_brand"
			+       ", c.card_type_cd"
			+       ", c.card_kbn"
			+       ", c.settlement_type"
			+       ", c.card_settlement_kbn"
			+       ", c.card_ip_cd"
			+       ", c.quick_charge_kbn"
			+       ", c.secure_kbn"
			+       ", c.reg_user"
			+       ", c.reg_date"
			+       ", c.upd_user"
			+       ", c.upd_date"
			+       ", c.card_settlement_from"
			+       ", c.card_settlement_to"
			+       ", o.of_sort_no"
			+   " FROM office o"
			+  " INNER JOIN ("
			+              " SELECT DISTINCT"
			+                     " u.company_cd"
			+                   " , m.office_cd"
			+                " FROM hansoku_user u"
			+               " INNER JOIN tenpo_group_mapping m"
			+                  " ON m.company_cd = u.company_cd"
			+                 " AND m.tenpo_group_no = u.tenpo_group_no"
			+               " WHERE u.company_cd = /*companyCd*/"
			+                 " AND u.ha_user_id = /*haUserId*/"
			+             " ) p"
			+     " ON p.company_cd = o.company_cd"
			+    " AND p.office_cd = o.office_cd"
			+  " INNER JOIN card_brand_info c"
			+     " ON o.office_cd = c.office_cd"
			+    " AND o.company_cd = c.company_cd"
			+  " INNER JOIN card_type t"
			+     " ON t.company_cd = c.company_cd"
			+    " AND t.card_brand = c.card_brand"
			+  " ORDER BY "
			+        " o.of_sort_no"
			+       ", o.office_cd"
			+       ", c.card_brand"
		)
	@Arguments( { "companyCd", "haUserId" })
	public List<CardBrandInfoDto> selectCardBrand(Integer companyCd, String haUserId);

	/**
	 * 会社コードとオフィスコードをキーにクレジットカード決済DTOを取得する。
	 *
	 * @param companyCd	会社コード
	 * @param officeCd	オフィスコード
	 * @return CardBrandInfoDto クレジットカード決済DTO
	 */
	@Arguments({"company_cd","office_cd"})
	public List<CardBrandInfoDto> selectAllByOfficeCd(Integer companyCd,Integer officeCd);

	@Sql(
			  " SELECT DISTINCT"
			+        " c.company_cd"
			+       ", c.office_cd"
			+       ", c.cr_term_id"
			+       ", c.card_brand_cd"
			+       ", c.card_brand"
			+       ", c.card_type_cd"
			+       ", c.card_kbn"
			+       ", c.settlement_type"
			+       ", c.card_settlement_kbn"
			+       ", c.card_ip_cd"
			+       ", c.quick_charge_kbn"
			+       ", c.secure_kbn"
			+       ", c.reg_user"
			+       ", c.reg_date"
			+       ", c.upd_user"
			+       ", c.upd_date"
			+       ", c.sync_key_date"
			+       ", c.sync_kbn"
			+       ", c.card_settlement_from"
			+       ", c.card_settlement_to"
			+   " FROM card_brand_info c"
			+  " INNER JOIN card_type t"
			+     " ON t.company_cd = c.company_cd"
			+    " AND t.card_brand = c.card_brand"
			+  " WHERE c.company_cd = /*companyCd*/"
			+    " AND c.office_cd = /*officeCd*/"
			+  " ORDER BY"
			+        " c.card_brand"
		)
	@Arguments({"companyCd","officeCd"})
	public List<CardBrandInfoDto> selectEnableBrandByOfficeCd(Integer companyCd,Integer officeCd);

	/**
	 * 会社コードとカードブランドをキーに全店舗のクレジットカード決済DTOを取得する。
	 *
	 * @param companyCd	会社コード
	 * @param officeCd	オフィスコード
	 * @return CardBrandInfoDto クレジットカード決済DTO
	 */
	@Arguments({"company_cd","card_brand"})
	public List<CardBrandInfoDto> selectByCardBrandOfAllOffice(Integer companyCd,String cardBrand);

	/**
	 * @param companyCd
	 * @param office_cd
	 * @param cr_term_id
	 * @param card_brand
	 * @param card_type_cd
	 * @param card_kbn
	 * @param card_ip_cd
	 * @return
	 */
	@Sql(
        "select count(card_type_cd) from card_brand_info where company_cd = /*companyCd*/ and office_cd = /*officeCd*/  " +
        "and cr_term_id = /*crTermId*/  and card_brand = /*cardBrand*/  and card_type_cd = /*cardTypeCd*/ and card_kbn = /*cardKbn*/ "
		)
	@Arguments({ "companyCd", "officeCd", "crTermId", "cardBrand", "cardTypeCd", "cardKbn" , "cardIpCd" })
	public Integer selectByBrandCount(Integer companyCd, Integer officeCd, String crTermId, String cardBrand, Integer cardTypeCd, String cardKbn);

	/**
	 * @param companyCd
	 * @param office_cd
	 * @param cr_term_id
	 * @param card_brand
	 * @param card_type_cd
	 * @param card_kbn
	 * @param card_settlement_kbn
	 * @param card_brand_cd
	 * @return
	 */
	@Sql(
        "select count(card_type_cd) from card_brand_info where company_cd = /*companyCd*/ and office_cd = /*officeCd*/  " +
        "and cr_term_id = /*crTermId*/  and card_brand = /*cardBrand*/  and card_type_cd = /*cardTypeCd*/ " +
        "and card_kbn = /*cardKbn*/ and card_ip_cd  = /*cardIpCd*/  and card_brand_cd != /*cardBrandCd*/ "
		)
	@Arguments({ "companyCd", "officeCd", "crTermId", "cardBrand", "cardTypeCd", "cardKbn", "cardIpCd" , "cardBrandCd" })
	public Integer selectByBrandUpdateCount(Integer companyCd, Integer officeCd,
			String crTermId, String cardBrand, Integer cardTypeCd, String cardKbn, Integer cardIpCd,  Integer cardBrandCd);

//	@Sql(
//	        "select count(card_type_cd) from card_brand_info where company_cd = /*companyCd*/ and office_cd = /*officeCd*/  " +
//	        "and cr_term_id = /*crTermId*/  and card_brand = /*cardBrand*/  and card_type_cd = /*cardTypeCd*/ " +
//	        "and card_kbn = /*cardKbn*/ and card_ip_cd  = /*cardIpCd*/  and card_settlement_kbn = /*cardStmKbn*/ and card_brand_cd != /*cardBrandCd*/ "
//			)
//		@Arguments({ "companyCd", "officeCd", "crTermId", "cardBrand", "cardTypeCd", "cardKbn", "cardIpCd" , "cardStmKbn", "cardBrandCd" })
//		public Integer selectByBrandUpdateCount(Integer companyCd, Integer officeCd,
//				String crTermId, String cardBrand, Integer cardTypeCd, String cardKbn, Integer cardIpCd, String cardStmKbn, Integer cardBrandCd);

	/**
	 * @param companyCd
	 * @param office_cd
	 * @param cr_term_id
	 * @param card_brand
	 * @param card_type_cd
	 * @param card_kbn
	 * @return
	 */
	@Sql(
        "select * from card_brand_info where company_cd = /*companyCd*/ and office_cd = /*officeCd*/  " +
        "and cr_term_id = /*crTermId*/  and card_brand = /*cardBrand*/  and card_type_cd = /*cardTypeCd*/ and card_kbn = /*cardKbn*/ "
		)
	@Arguments({ "companyCd", "officeCd", "crTermId", "cardBrand", "cardTypeCd", "cardKbn" })
	public CardBrandInfoDto selectByBrand(Integer companyCd, Integer officeCd, String crTermId, String cardBrand, Integer cardTypeCd, String cardKbn);

	/**
	 * @param companyCd
	 * @param office_cd
	 * @param cr_term_id
	 * @return
	 */
	@Sql(
		"select * from card_brand_info where company_cd = /*companyCd*/ and office_cd = /*officeCd*/ and  cr_term_id  = /*crTermId*/ order by company_cd, office_cd, cr_term_id"
			)
	@Arguments({ "companyCd", "officeCd", "crTermId" })
	public List<CardBrandInfoDto> selectByBrandInfo(Integer companyCd, Integer officeCd, String crTermId);

	/**
	 * @param cardBrandInfoDto
	 * @return
	 */
	@NoPersistentProperty("cardBrandCd")
	public int insert(CardBrandInfoDto cardBrandInfoDto);

	/**
	 * @param cardBrandInfoDto
	 * @return
	 */
	public int update(CardBrandInfoDto cardBrandInfoDto);

	/**
	 * @param cardBrandInfoDto
	 * @return
	 */
	public int delete(CardBrandInfoDto cardBrandInfoDto);
}
