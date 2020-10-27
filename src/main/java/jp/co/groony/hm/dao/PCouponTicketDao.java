/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/dao/PCouponTicketDao.java,v 1.3 2010/09/02 05:47:52 anzawa Exp $
 * VERSION   : $Revision: 1.3 $
 * DATE      : $Date: 2010/09/02 05:47:52 $
 * HISTORY   :
 * COPYRIGHT : Copyright 2010 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.dao;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CouponListDto;
import jp.co.groony.hm.dto.PCouponTicketDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.CheckSingleRowUpdate;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 発行クーポン券DAO
 * @author shirokawa
 */
@S2Dao(bean=PCouponTicketDto.class)
public interface PCouponTicketDao {

	/**
	 * 全件取得
	 * @return 発行クーポン券DTOの配列
	 */
	public PCouponTicketDto[] selectAll();

	/**
	 * 会社コード、オフィスコード、端末ID、クーポンマスタ番号、クーポンアクセスキーをキーに発行クーポン券を取得
	 *
	 * @param companyCd			会社コード
	 * @param officeCd			オフィスコード
	 * @param termId			端末ID
	 * @param pctPrintCouponNo	クーポンマスタ番号
	 * @param pctCouponKey		クーポンアクセスキー（ランダムな文字列）
	 * @return 発行クーポン券DTO
	 */
	@Arguments( { "company_cd", "office_cd", "term_id", "pct_print_coupon_no", "pct_coupon_key" })
	public PCouponTicketDto selectByPctCouponKey(Integer companyCd, Integer officeCd,
			String termId, Integer pctPrintCouponNo, String pctCouponKey);

	/**
	 * 会社コード、オフィスコード、端末ID、クーポンマスタ番号をキーに発行クーポン券を取得
	 *
	 * @param companyCd			会社コード
	 * @param officeCd			オフィスコード
	 * @param termId			端末ID
	 * @param pctPrintCouponNo	クーポンマスタ番号
	 * @return 発行クーポン券DTO
	 */
	@Arguments( { "company_cd", "office_cd", "term_id", "pct_print_coupon_no" })
	public PCouponTicketDto selectById(Integer companyCd, Integer officeCd,
			String termId, Integer pctPrintCouponNo);

	/**
	 * クーポン情報から発行クーポン券を取得
	 *
	 * @param companyCd	会社コード
	 * @param clDto		発行クーポン一覧DTO
	 * @return 発行クーポン券DTO
	 */
	@Sql("SELECT " +
			"pct.* " +
		"FROM " +
			"p_coupon_ticket pct " +
			"LEFT JOIN " +
				"goods gds " +
			"ON " +
				"pct.company_cd = gds.company_cd AND " +
				"pct.goods_id = gds.gds_goods_id AND " +
				"pct.pct_coupon_kbn = '" + HmConst.MC_COUPON_KBN_MANUAL  + "' " +
		"WHERE " +
			"pct.pct_coupon_mast_no = /*clDto.pctCouponMastNo*/ AND " +
			"pct.pct_limit_flg      = /*clDto.pctLimitFlg*/     AND " +
			"/*IF clDto.pctTitle != null*/ pct.pct_title = /*clDto.pctTitle*/ -- ELSE pct.pct_title IS NULL /*END*/ AND " +
			"/*IF clDto.pctCouponKbn != null*/ pct.pct_coupon_kbn = /*clDto.pctCouponKbn*/ -- ELSE pct.pct_coupon_kbn IS NULL /*END*/ AND " +
			"/*IF clDto.pctLimitDate != null*/ pct.pct_limit_date = /*clDto.pctLimitDate*/ -- ELSE pct.pct_limit_date IS NULL /*END*/ AND " +
			"/*IF clDto.pctWariSyu != null*/ pct.pct_wari_syu = /*clDto.pctWariSyu*/ -- ELSE pct.pct_wari_syu IS NULL /*END*/ AND " +
			"/*IF clDto.pctDiscountKbn != null*/ pct.pct_discount_kbn = /*clDto.pctDiscountKbn*/ -- ELSE pct.pct_discount_kbn IS NULL /*END*/ AND " +
			"/*IF clDto.pctDiscountPrice != null*/ pct.pct_discount_price = /*clDto.pctDiscountPrice*/ -- ELSE pct.pct_discount_price IS NULL /*END*/ AND " +
			"/*IF clDto.pctDiscountPercent != null*/ pct.pct_discount_percent = /*clDto.pctDiscountPercent*/ -- ELSE pct.pct_discount_percent IS NULL /*END*/ AND " +
			"/*IF clDto.pctNote != null*/ pct.pct_note = /*clDto.pctNote*/ -- ELSE pct.pct_note IS NULL /*END*/ AND " +
			"/*IF clDto.gdsGoodsName != null*/ gds.gds_goods_name = /*clDto.gdsGoodsName*/ -- ELSE gds.gds_goods_name IS NULL /*END*/ " +
		"LIMIT 1 ")
	@Arguments( { "companyCd" , "clDto" })
	public PCouponTicketDto selectByCouponList(Integer companyCd, CouponListDto clDto);

	/**
	 * 挿入
	 * @param dto 発行クーポン券DTO
	 * @return 件数
	 */
	@CheckSingleRowUpdate(false)
	@NoPersistentProperty("pctPrintCouponNo")
	public int insert(PCouponTicketDto dto);

	/**
	 * 更新
	 * @param dto 発行クーポン券DTO
	 * @return 件数
	 */
	public int update(PCouponTicketDto dto);

	/**
	 * 削除
	 * @param dto 発行クーポン券DTO
	 * @return 件数
	 */
	public int delete(PCouponTicketDto dto);

	/**
	 * 発行クーポン券 発行クーポン番号のCURRVAL取得
	 * @return 発行クーポン番号
	 */
	@Sql("SELECT CURRVAL('p_coupon_ticket_pct_print_coupon_no_seq') AS SEQ")
	public Integer getCurrvalPctPrintCouponNoSeq();

	/**
	 * 発行クーポン券 発行クーポン番号のNEXTVAL取得
	 * @return 発行クーポン番号
	 */
	@Sql("SELECT NEXTVAL('p_coupon_ticket_pct_print_coupon_no_seq') AS SEQ")
	public Integer getNextvalPctPrintCouponNoSeq();
}
