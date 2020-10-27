/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.MgTemplateDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;
import org.seasar.dao.annotation.tiger.SqlFile;

/**
 * @author Administrator
 *
 */
@S2Dao(bean=MgTemplateDto.class)
public interface MgTemplateDao {

	/**
	 * @return
	 */
	public List<MgTemplateDto> selectAll();

	/**
	 * PKEY検索
	 * @param
	 *   mgtNo(必須)
	 *   hmDataUrl(任意)
	 * @return
	 */
	@SqlFile
	@Arguments({ "mgtNo", "hmDataUrl" })
	public MgTemplateDto selectById(Integer mgtNo, String hmDataUrl);

	/**
	 * 検索キー項目によるページデータ検索
	 * @return
	 */
	@SqlFile
	@Arguments( { "companyCd", "schMgtName", "sortType", "dispCntFrom", "dispCnt" })
	public List<MgTemplateDto> selPageBySchKey(Integer companyCd, String schMgtName, String sortType, int dispCntFrom, int dispCnt);
	
	/**
	 * 検索キー項目によるデータ件数取得
	 * @return
	 */
	@SqlFile
	@Arguments( {"companyCd", "schMgtName"})
	public int selCntBySchKey(Integer companyCd, String schMgtName);
	
	/**
	 * テンプレート名によるデータ件数取得
	 * @return
	 */
	@Sql("SELECT count(mgt_no) FROM mg_template WHERE company_cd = /*companyCd*/ AND mgt_name = /*mgtName*/")
	@Arguments( {"companyCd", "mgtName"})
	public int selCntByMgtName(Integer companyCd, String mgtName);

	/**
	 * メルマガテンプレートを登録している会社一覧の取得
	 * @return
	 */
	@Sql("SELECT DISTINCT company_cd FROM mg_template")
	public List<Integer> selCompanyCdHaveMgt();
	
	/**
	 * 会社コードによる削除
	 * @param dto
	 * @return
	 */
	@Sql(
			"DELETE FROM " +
				"mg_template " +
			"WHERE " +
				"company_cd = /*companyCd*/ " 
			)
	@Arguments( {"companyCd"})
	public int deleteByCompanyCd(Integer companyCd);
	
	/**
	 * @param dto
	 * @return
	 */
	@NoPersistentProperty("mgtNo")
	public int insert(MgTemplateDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(MgTemplateDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(MgTemplateDto dto);

	/**
	 * メルマガテンプレートコードシーケンスカレント取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('mg_template_mgt_no_seq') AS SEQ")
	public int getCurrvalMgtNoSeq();
	
	/**
	 * 検索キー項目によるページデータ検索
	 * @return
	 */
	@Sql("SELECT * FROM MG_TEMPLATE WHERE COMPANY_CD = ?")
	public List<MgTemplateDto> selByCompany(Integer companyCd);
	
	/**
	 * 検索キー項目による件数検索
	 * 
	 * @param companyCd
	 * @param mgtName
	 * @return
	 */
	@Sql("SELECT count(1) FROM MG_TEMPLATE WHERE COMPANY_CD = ? and mgt_name like ?")
	public int cntByCompanyAndNM(Integer companyCd, String mgtName);
	
	/**
	 * 検索キー項目によるページデータ検索
	 * 
	 * @param companyCd
	 * @param mgtName
	 * @return
	 */
	@Sql("SELECT * FROM MG_TEMPLATE WHERE COMPANY_CD = /*companyCd*/ and mgt_name like /*mgtName*/ order by mgt_name, mgt_no /*IF dispCnt!=0*/OFFSET /*dispCntFrom*/0 LIMIT /*dispCnt*/10/*END*/ ")
	@Arguments( {"companyCd", "mgtName", "dispCntFrom", "dispCnt"})
	public List<MgTemplateDto> selByCompanyAndNM(Integer companyCd, String mgtName, int dispCntFrom, int dispCnt);
	
	/**
	 * メルマガ本文、フッターの更新
	 * ※排他制御はかかりません。
	 * @param 
	 * @return
	 */
	@Sql("UPDATE mg_template SET mgt_text=/*mgtText*/, mgt_footer=/*mgtFooter*/ WHERE mgt_no=/*mgtNo*/")
	@Arguments( {"mgtNo", "mgtText", "mgtFooter"})
	public int updateTextAndFooter(Integer mgtNo, String mgtText, String mgtFooter);
	
}
