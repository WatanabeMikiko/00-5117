/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.RaitenDokiGroupDto;

/**
 * 来店動機グループDao
 * @author hyamada
 *
 */
@S2Dao(bean=RaitenDokiGroupDto.class)
public interface RaitenDokiGroupDao {

	/**
	 * すべて取得
	 * @return
	 */
	public RaitenDokiGroupDto[] selectAll();

	/**
	 * primary key
	 * @param raitenDokiGroupCd
	 * @param companyCd
	 * @return
	 */
	@Arguments({ "raiten_doki_group_cd", "company_cd" })
	public RaitenDokiGroupDto selectById(Integer raitenDokiGroupCd, Integer companyCd);

	/**
	 * insert
	 * @param raitenDokiGroupDto
	 * @return
	 */
	public int insert(RaitenDokiGroupDto raitenDokiGroupDto);

	/**
	 * update
	 * @param raitenDokiGroupDto
	 * @return
	 */
	public int update(RaitenDokiGroupDto raitenDokiGroupDto);

	/**
	 * delete
	 * @param raitenDokiGroupDto
	 * @return
	 */
	public int delete(RaitenDokiGroupDto raitenDokiGroupDto);

	/**
	 * 会社コードで絞り込んだリストを取得する
	 * @param companyCd
	 * @return
	 */
	@Sql(" SELECT " +
		"   * " +
		" FROM " +
		"   raiten_doki_group  " +
		" WHERE " +
		"   company_cd = /*company_cd*/  " +
		" ORDER BY " +
		"   dsp_order ASC")
	@Arguments({ "company_cd" })
	public List<RaitenDokiGroupDto> selectByCompanyCd(Integer companyCd);

	/**
	 * ネクストシーケンス取得
	 * @return
	 */
	@Sql("SELECT NEXTVAL('raiten_doki_group_raiten_doki_group_cd_seq') AS SEQ")
	public Integer getNextvalSeq();
}
