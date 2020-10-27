/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.CouponTemplateDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 共通クーポンテンプレート
 *
 * @author h.ikemoto
 *
 */
@S2Dao(bean=CouponTemplateDto.class)
public interface CouponTemplateDao {

	/**
	 * @return
	 */
	public CouponTemplateDto[] selectAll();

	/**
	 *
	 * 検索キー項目によるページデータ検索
	 * @return
	 */
	@Sql(
        "SELECT " +
        "ct.*, " +
        "us.ha_user_name as upd_user_name, " +
    	"CASE " +
    	    "WHEN 30 < CHAR_LENGTH( ct_name ) " +
        	"THEN SUBSTR( ct_name, 1, 30 ) || '...' " +
        	"ELSE ct_name " +
        	"END AS ctNameCut " +
        "FROM " +
        "	(coupon_template ct left outer join hansoku_user us " +
        "	on ct.company_cd = us.company_cd and ct.upd_user = us.ha_user_id) " +
        "/*BEGIN*/ " +
        "WHERE " +
        "/*IF companyCd!=null*/ct.company_cd = /*companyCd*/1/*END*/ " +
        "/*IF schMgctName!=null*/AND ct.ct_name LIKE '%' || /*schMgctName*/'テスト' || '%'/*END*/ " +
        "/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_REGDATE_ASC*/ ORDER BY ct.reg_date ASC, ct.ct_name ASC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_REGDATE_DESC*/ ORDER BY ct.reg_date DESC, ct.ct_name ASC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_CTNAME_ASC*/ ORDER BY ct.ct_name ASC, ct.reg_date DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_CTNAME_DESC*/ ORDER BY ct.ct_name DESC, ct.reg_date DESC/*END*/ " +
        "OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10"
        )
	@Arguments( { "companyCd", "schMgctName", "sortType", "dispCntFrom", "dispCnt" })
	public List<CouponTemplateDto> selPageBySchKey(Integer companyCd, String schMgctName, String sortType, int dispCntFrom, int dispCnt);

	/**
	 * 検索キー項目によるデータ件数取得
	 * @return
	 */
	@Sql(
        "SELECT " +
        "	count(ct_no) " +
        "FROM " +
        "	coupon_template " +
        "WHERE " +
        "company_cd = /*companyCd*/1 " +
        "/*IF schMgctName!=null*/AND ct_name LIKE '%' || /*schMgctName*/'ctname1' || '%'/*END*/"
	)
	@Arguments( {"companyCd", "schMgctName"})
	public int selCntBySchKey(Integer companyCd, String schMgctName);

	/**
	 * テンプレート名によるデータ件数取得
	 * @return
	 */
	@Sql("SELECT count(ct_no) FROM coupon_template WHERE company_cd = /*companyCd*/ AND ct_name = /*ctName*/")
	@Arguments( {"companyCd", "ctName"})
	public int selCntByMgctName(Integer companyCd, String ctName);

	/**
	 * テンプレートを登録している会社一覧の取得
	 * @return
	 */
	@Sql("SELECT DISTINCT company_cd FROM coupon_template")
	public List<Integer> selCompanyCdHaveMgct();

	/**
	 * 会社コードによる削除
	 * @param dto
	 * @return
	 */
	@Sql(
			"DELETE FROM " +
				"coupon_template " +
			"WHERE " +
				"company_cd = /*companyCd*/ "
			)
	@Arguments( {"companyCd"})
	public int deleteByCompanyCd(Integer companyCd);

	/**
	 * テンプレートコードシーケンスカレント取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('coupon_template_ct_no_seq') AS SEQ")
	public int getCurrvalCtNoSeq();

	/**
	 * 検索キー項目によるページデータ検索
	 * @return
	 */
	@Sql("SELECT * FROM COUPON_TEMPLATE WHERE COMPANY_CD = ?")
	public List<CouponTemplateDto> selByCompany(Integer companyCd);

	/**
	 * 本文の更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql("UPDATE coupon_template SET ct_coupon_html=/*ctCouponHtml*/ WHERE ct_no=/*ctNo*/")
	@Arguments( {"ctNo", "ctCouponHtml"})
	public int updateTextAndFooter(Integer ctNo, String ctCouponHtml);
	/**
	 * @param ctNo
	 * @param companyCd
	 * @return
	 */
	@Arguments({ "ct_no", "company_cd" })
	public CouponTemplateDto selectById(Integer ctNo, Integer companyCd);

	/**
	 * @param couponTemplateDto
	 * @return
	 */
	@NoPersistentProperty("ctNo")
	public int insert(CouponTemplateDto couponTemplateDto);

	/**
	 * @param couponTemplateDto
	 * @return
	 */
	public int update(CouponTemplateDto couponTemplateDto);

	/**
	 * @param couponTemplateDto
	 * @return
	 */
	public int delete(CouponTemplateDto couponTemplateDto);

}
