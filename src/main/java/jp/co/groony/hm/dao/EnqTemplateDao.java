/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.EnqTemplateDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * @author Administrator
 *
 */
@S2Dao(bean=EnqTemplateDto.class)
public interface EnqTemplateDao {

	/**
	 * @return
	 */
	public List<EnqTemplateDto> selectAll();

	/**
	 * PKEY検索
	 * @param
	 *   enqtNo(必須)
	 *   hmDataUrl(任意)
	 * @return
	 */
	@Sql(
        "SELECT " +
        "enqt.*, " +
        "/*hmDataUrl*/'http://aaa/' || /* HmConst.COMPANY_FOLDER_NAME*/'company/' || enqt.company_cd || /* HmConst.ENQT_FOLDER_NAME*/'/enqt/' || enqt.enqt_no || '/' || enqt.enqt_image AS imageUrl, " +        "CASE WHEN enqt.enqt_image IS NULL THEN false ELSE true END AS enqtImageFlg " +
        "FROM " +
        "enq_template enqt " +
        "WHERE " +
        "enqt.enqt_no = /*enqtNo*/"
	)
	@Arguments({ "enqtNo", "hmDataUrl" })
	public EnqTemplateDto selectById(Integer enqtNo, String hmDataUrl);
	
	/**
	 * 検索キー項目によるページデータ検索
	 * @return
	 */
	@Sql(
        "SELECT " +
        "enqt.*, " +
        "us.ha_user_name as upd_user_name, " +
        "/*hmDataUrl*/'http://aaa/' || /* HmConst.COMPANY_FOLDER_NAME*/'company/' || enqt.company_cd || /* HmConst.ENQT_FOLDER_NAME*/'/enqt/' || enqt.enqt_no || '/' || enqt.enqt_image AS imageUrl, " +
        "CASE WHEN enqt.enqt_image IS NULL THEN false ELSE true END AS enqtImageFlg, " +
    	"CASE " +
    	    "WHEN 30 < CHAR_LENGTH( enqt_name ) " +
        	"THEN SUBSTR( enqt_name, 1, 30 ) || '...' " +
        	"ELSE enqt_name " +
        	"END AS enqtNameCut " +
        "FROM " +
        "	(enq_template enqt left outer join hansoku_user us " + 
        "	on enqt.company_cd = us.company_cd and enqt.upd_user = us.ha_user_id) " +
        "/*BEGIN*/ " +
        "WHERE " +
        "/*IF companyCd!=null*/enqt.company_cd = /*companyCd*/1/*END*/ " +
        "/*IF schEnqtName!=null*/AND enqt.enqt_name LIKE '%' || /*schEnqtName*/'テスト' || '%'/*END*/ " +
        "/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_REGDATE_ASC*/ ORDER BY enqt.reg_date ASC, enqt.enqt_name ASC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_REGDATE_DESC*/ ORDER BY enqt.reg_date DESC, enqt.enqt_name ASC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_ENQTNAME_ASC*/ ORDER BY enqt.enqt_name ASC, enqt.reg_date DESC/*END*/ " +
        "/*IF sortType==@jp.co.groony.hm.HmConst@SORT_ENQTNAME_DESC*/ ORDER BY enqt.enqt_name DESC, enqt.reg_date DESC/*END*/ " +
        "OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10"
        )
	@Arguments( { "companyCd", "schEnqtName", "sortType", "dispCntFrom", "dispCnt" })
	public List<EnqTemplateDto> selPageBySchKey(Integer companyCd, String schEnqtName, String sortType, int dispCntFrom, int dispCnt);
	
	/**
	 * 検索キー項目によるデータ件数取得
	 * @return
	 */
	@Sql(
        "SELECT " +
        "	count(enqt_no) " +
        "FROM " + 
        "	enq_template " + 
        "WHERE " +
        "company_cd = /*companyCd*/1 " +
        "/*IF schEnqtName!=null*/AND enqt_name LIKE '%' || /*schEnqtName*/'enqtname1' || '%'/*END*/"
	)
	@Arguments( {"companyCd", "schEnqtName"})
	public int selCntBySchKey(Integer companyCd, String schEnqtName);
	
	/**
	 * テンプレート名によるデータ件数取得
	 * @return
	 */
	@Sql("SELECT count(enqt_no) FROM enq_template WHERE company_cd = /*companyCd*/ AND enqt_name = /*enqtName*/")
	@Arguments( {"companyCd", "enqtName"})
	public int selCntByEnqtName(Integer companyCd, String enqtName);

	/**
	 * テンプレートを登録している会社一覧の取得
	 * @return
	 */
	@Sql("SELECT DISTINCT company_cd FROM enq_template")
	public List<Integer> selCompanyCdHaveEnqt();
	
	/**
	 * 会社コードによる削除
	 * @param dto
	 * @return
	 */
	@Sql(
			"DELETE FROM " +
				"enq_template " +
			"WHERE " +
				"company_cd = /*companyCd*/ " 
			)
	@Arguments( {"companyCd"})
	public int deleteByCompanyCd(Integer companyCd);
	
	/**
	 * @param dto
	 * @return
	 */
	@NoPersistentProperty("enqtNo")
	public int insert(EnqTemplateDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(EnqTemplateDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(EnqTemplateDto dto);

	/**
	 * テンプレートコードシーケンスカレント取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('enq_template_enqt_no_seq') AS SEQ")
	public int getCurrvalEnqtNoSeq();
	
	/**
	 * 検索キー項目によるページデータ検索
	 * @return
	 */
	@Sql("SELECT * FROM ENQ_TEMPLATE WHERE COMPANY_CD = ?")
	public List<EnqTemplateDto> selByCompany(Integer companyCd);
	
	/**
	 * 本文、フッターの更新
	 * ※排他制御はかかりません。
	 * @param 
	 * @return
	 */
	@Sql("UPDATE enq_template SET enqt_text=/*enqtText*/, enqt_footer=/*enqtFooter*/ WHERE enqt_no=/*enqtNo*/")
	@Arguments( {"enqtNo", "enqtText", "enqtFooter"})
	public int updateTextAndFooter(Integer enqtNo, String enqtText, String enqtFooter);
}
