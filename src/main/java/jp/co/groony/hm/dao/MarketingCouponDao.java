/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/dao/MarketingCouponDao.java,v 1.6 2010/09/02 05:47:52 anzawa Exp $
 * VERSION   : $Revision: 1.6 $
 * DATE      : $Date: 2010/09/02 05:47:52 $
 * HISTORY   :
 * COPYRIGHT : Copyright 2010 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.MarketingCouponDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.Query;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * マーケティングクーポンマスタTBL DAO
 * @author matsuda
 */
@S2Dao(bean=MarketingCouponDto.class)
public interface MarketingCouponDao {

	/**
	 * 全件取得
	 * @return マーケティングクーポンDTOのリスト
	 */
	public List<MarketingCouponDto> selectAll();

	/**
	 * 会社コード、クーポンマスタ番号をキーにレコードを取得
	 *
	 * @param companyCd			会社コード
	 * @param mcCouponMastNo	クーポンマスタ番号
	 * @return マーケティングクーポンDTO
	 */
	@Arguments( { "company_cd", "mc_coupon_mast_no" })
	public MarketingCouponDto selectById(int companyCd, Integer mcCouponMastNo);

	/**
	 * 挿入
	 * @param dto マーケティングクーポンマスタDTO
	 * @return 件数
	 */
	@NoPersistentProperty("mcCouponMastNo")
	public int insert(MarketingCouponDto dto);

	/**
	 * 更新
	 * @param dto マーケティングクーポンマスタDTO
	 * @return 件数
	 */
	public int update(MarketingCouponDto dto);

	/**
	 * 削除
	 * @param dto マーケティングクーポンマスタDTO
	 * @return 件数
	 */
	public int delete(MarketingCouponDto dto);

	/**
	 * @param companyCd
	 * @param mcCouponKbn
	 * @return
	 */
	@Query("ORDER BY mc_coupon_mast_no")
	@Arguments({ "company_cd", "mc_coupon_kbn" })
	public List<MarketingCouponDto> selectByCompanyCdMcCouponKbn(int companyCd, String mcCouponKbn);

	/**
	 * @param companyCd
	 * @param mcCouponKbn
	 * @param tenpoGroupNo
	 * @return
	 */
	@Arguments( { "company_cd", "mc_coupon_kbn","tenpo_group_no" })
	public List<MarketingCouponDto> selectByCompanyCdMcCouponKbntnpGrpNo(int companyCd, String mcCouponKbn,int tenpoGroupNo);

//	/**
//	 * @param companyCd
//	 * @return
//	 */
//	@Sql(
//			"SELECT " +
//				"* " +
//			"FROM " +
//				"marketing_coupon " +
//			"WHERE " +
//				"marketing_coupon.company_cd = /*companyCd*/ AND " +
//				"marketing_coupon.mc_coupon_kbn = '0'" +
//			"LIMIT " +
//				"1"
//			)
//	@Arguments( { "companyCd" })
//	public MarketingCouponDto selectMcCouponAutoByCompanyCd(int companyCd);


	/**
	 * @param companyCd
	 * @return
	 */
	@Sql(
			"SELECT " +
				"* " +
			"FROM " +
				"marketing_coupon " +
			"WHERE " +
				"marketing_coupon.company_cd = /*companyCd*/ AND " +
				"marketing_coupon.tenpo_group_no = /*tenpoGroupNo*/ AND " +
				"marketing_coupon.mc_coupon_kbn = '" + HmConst.MC_COUPON_KBN_AUTO  + "'" +
			"LIMIT " +
				"1"
			)
	@Arguments( { "companyCd","tenpoGroupNo" })
	public MarketingCouponDto selectMcCouponAutoByCoTnpNo(int companyCd,int tenpoGroupNo);

	/**
	 * マーケティングクーポンマスタ シーケンスカレント取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('marketing_coupon_mc_coupon_mast_no_seq') AS SEQ")
	public Integer getCurrvalMcCouponMastNoSeq();

	/**
	 * クーポン内容（新規会員用）の更新
	 * ※排他制御はかかりません。
	 * @param
	 * @return
	 */
	@Sql(
			"UPDATE " +
				"marketing_coupon " +
			"SET " +
				"mc_text_html = /*mcTextHtml*/ " +
			"WHERE " +
				"company_cd = /*companyCd*/ " +
			"AND " +
				"mc_coupon_mast_no = /*mcCouponMastNo*/ "
			)
	@Arguments( {"companyCd", "mcCouponMastNo", "mcTextHtml"})
	public int updateMcTextHtml(Integer companyCd, Integer mcCouponMastNo, String mcTextHtml);

	/**
	 * 指定商品が設定されているクーポン取得
	 * @author shimajiri;2010/10/26
	 * @param companyCd
	 * @param officeCd
	 * @param goodsId
	 * @return
	 */
	@Sql(
			"SELECT * " +
			"FROM marketing_coupon mc " +
			"LEFT OUTER JOIN tenpo_group_mapping tgm " +
			"ON mc.company_cd = tgm.company_cd " +
			"AND mc.tenpo_group_no = tgm.tenpo_group_no " +
			"WHERE mc.company_cd = /*companyCd*/ " +
			"AND mc.mc_goods_id = /*goodsId*/ "

	)
	@Arguments({"companyCd","goodsId"})
	public List<MarketingCouponDto> selectMkGoodsByCoCdAndGdId(Integer companyCd,String goodsId);


}
