/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.PrintUserDto;



/**
 * @author shimajiri
 *
 */
public interface PrintUserDao {

	@Sql(
			  "SELECT * FROM ( "
			+ "SELECT company_cd,pus_no putNo,item_name label_cnt ,0 put_form_y ,0 put_form_x ,pus_name puName ,'2' sheetSpeciation, null AS put_type_kbn "
			+ "FROM print_user_seal pus "
			+ "LEFT OUTER JOIN (select * from hanyou_mast where hanyou_cd = '" + HmConst.HCD_LABEL_CNT + "' ) hm "
			+ "ON pus.label_cnt = hm.item_cd "
			+ "WHERE company_cd = /*companyCd*/ "
			+ "UNION ALL "
			+ "SELECT company_cd ,put_no putNo,'' label_cnt,put_form_y,put_form_x,put_name puName,'1' sheetSpeciation, put_type_kbn "
			+ "FROM print_user_type "
			+ "WHERE company_cd = /*companyCd*/ "
			+ ") AS pu "
			+ "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_PUT_NAME_ASC*/ ORDER BY puName ASC/*END*/"
			+ "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_PUT_NAME_DESC*/ ORDER BY puName DESC/*END*/"
			+ " OFFSET /*dispCntFrom*/ LIMIT /*dispCnt*/ "
			)
	@Arguments({"companyCd","sortType" ,"dispCntFrom" ,"dispCnt"})
	public List<PrintUserDto> selectByCoCd(Integer company_cd ,String sortType ,Integer dispCntFrom ,Integer dispCnt);

	/**
	 * 利用会社ごとのデータ件数取得
	 * @return
	 */
	@Sql(
			  "SELECT count(1) FROM ( "
			+ "SELECT company_cd,pus_no puNo,label_cnt ,0 put_form_y ,0 put_form_x ,pus_name puName ,'1' sheetSpeciation "
			+ "FROM print_user_seal "
			+ "WHERE company_cd = /*companyCd*/ "
			+ "UNION ALL "
			+ "SELECT company_cd ,put_no puNo,'' label_cnt,put_form_y,put_form_x,put_name puName,'2' sheetSpeciation "
			+ "FROM print_user_type "
			+ "WHERE company_cd = /*companyCd*/ "
			+ ") AS pu "
		)
	@Arguments( {"companyCd"})
	public int selCntByCo(Integer companyCd);


	/**
	 * 削除
	 * @author shimajiri;2011/02/07
	 * @return
	 */
	@Sql("DELETE FROM print_user_type WHERE company_cd = /*companyCd*/ AND put_no = /*putNo*/ ")
	@Arguments({"companyCd","putNo"})
	public int deletePut(Integer companyCd ,Integer putNo);
	/**
	 * 削除
	 * @author shimajiri;2011/02/07
	 * @return
	 */
	@Sql("DELETE FROM print_user_seal WHERE company_cd = /*companyCd*/ AND pus_no = /*pusNo*/ ")
	@Arguments({"companyCd","pusNo"})
	public int deletePus(Integer companyCd ,Integer pusNo);

}
