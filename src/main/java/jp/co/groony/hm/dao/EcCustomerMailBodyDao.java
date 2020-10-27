package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.EcCustomerMailBodyDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

@S2Dao(bean=EcCustomerMailBodyDto.class)
public interface EcCustomerMailBodyDao {

	public EcCustomerMailBodyDto[] selectAll();

	@Arguments({ "company_cd", "ecm_method_cd" })
	public EcCustomerMailBodyDto selectById(Integer companyCd,
			String ecmMethodCd);

	public int insert(EcCustomerMailBodyDto ecCustomerMailBodyDto);

	public int update(EcCustomerMailBodyDto ecCustomerMailBodyDto);

	public int delete(EcCustomerMailBodyDto ecCustomerMailBodyDto);

	/**
	 * 決済方法コードでの取得
	 * @return
	 */
	@Sql(
        "select * from ec_customer_mail_body where company_cd = /*companyCd*/ and ecm_method_cd = /*ecmMethodCd*/"
		)
	@Arguments( { "companyCd", "ecmMethodCd" })
	public EcCustomerMailBodyDto selectByEcmMethodCd(Integer companyCd, String ecmMethodCd);

	/**
	 * 決済方法コードでの削除
	 * @return
	 */
	@Sql(
        "delete from ec_customer_mail_body where company_cd = /*companyCd*/ and ecm_method_cd = /*ecmMethodCd*/"
		)
	@Arguments( { "companyCd", "ecmMethodCd" })
	public void deleteByEcmMethodCd(Integer companyCd, String ecmMethodCd);

	/**
	 * 会社コードでの取得
	 * @return
	 */
	@Sql(
        "select " +
        "/*companyCd*/ as company_cd, " +
        "mast.csf_method_cd as ecm_method_cd, " +
        "mast.item_name as ecm_method_name, " +
        "mb.ecm_send_flg, " +
        "mb.ecm_body_text, " +
        "mb.ecm_title " +
        "from " +
        "(select csf.csf_method_cd, hm.item_name, hm.dsp_order " +
        "from credit_settle_fee csf, hanyou_mast hm " +
        "where csf.company_cd = /*companyCd*/ " +
        "and hm.hanyou_cd = '" + HmConst.HCD_CREDIT_SETTLE_METHOD + "' " +
        "and csf.csf_method_cd = hm.item_cd " +
        "union " +
        "select '" + HmConst.ECM_METHOD_CD_DELIVERY_COMPLETE + "' as csf_method_cd, '配送完了' as item_name, 99 as dsp_order " +
        "order by 3) as mast " +
        "left outer join ec_customer_mail_body mb on (mb.company_cd = /*companyCd*/ and mast.csf_method_cd = mb.ecm_method_cd)"
		)
	@Arguments( { "companyCd" })
	public List<EcCustomerMailBodyDto> selectByCompanyCd(Integer companyCd);
}
