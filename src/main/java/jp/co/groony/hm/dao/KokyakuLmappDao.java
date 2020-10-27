package jp.co.groony.hm.dao;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.KokyakuLmappDto;

/**
 * 顧客LiveMembersアプリ追加項目Dao
 * @author shirokawa
 */
@S2Dao(bean=KokyakuLmappDto.class)
public interface KokyakuLmappDao {

	/**
	 * @return
	 */
	public KokyakuLmappDto[] selectAll();

	/**
	 * 主キーで取得
	 * @param kokyakuCd
	 * @return
	 */
	@Sql(	"SELECT " +
				"* " +
			"FROM " +
				"kokyaku_lmapp " +
			"WHERE " +
				"kokyaku_cd = /*kokyakuCd*/ ")
	@Arguments("kokyakuCd")
	public KokyakuLmappDto selectById(Integer kokyakuCd);

	/**
	 * @param kokyakuLmappDto
	 * @return
	 */
	public int insert(KokyakuLmappDto kokyakuLmappDto);

	/**
	 * @param kokyakuLmappDto
	 * @return
	 */
	public int update(KokyakuLmappDto kokyakuLmappDto);

	/**
	 * @param kokyakuLmappDto
	 * @return
	 */
	public int delete(KokyakuLmappDto kokyakuLmappDto);

}
