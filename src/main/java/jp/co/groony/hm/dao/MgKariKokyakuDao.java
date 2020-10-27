/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.MgKariKokyakuDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;
import org.seasar.dao.annotation.tiger.SqlFile;

/**
 * @author Administrator
 *
 */
@S2Dao(bean=MgKariKokyakuDto.class)
public interface MgKariKokyakuDao {

	/**
	 * @return
	 */
	public List<MgKariKokyakuDto> selectAll();

	/**
	 * @param companyCd
	 * @param mgNo
	 * @param mkkMailAddress
	 * @return
	 */
	@Sql("SELECT * FROM mg_kari_kokyaku WHERE company_cd=/*companyCd*/ and mg_no =/*mgNo*/ and mkk_mail_address=/*mkkMailAddress*/")
	@Arguments( { "companyCd", "mgNo", "mkkMailAddress" })
	public MgKariKokyakuDto selectById(Integer companyCd, Integer mgNo, String mkkMailAddress);

	/**
	 * ランダムキーで検索
	 * @return
	 */
	@Sql("SELECT * FROM mg_kari_kokyaku WHERE company_cd=/*companyCd*/ and mkk_random_key =/*mkkRandomKey*/")
	@Arguments( {"companyCd", "mkkRandomKey"})
	public List<MgKariKokyakuDto> selectByRandomkey(Integer companyCd, String mkkRandomKey);

	/**
	 * @param dto
	 * @return
	 */
	public int insert(MgKariKokyakuDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int update(MgKariKokyakuDto dto);

	/**
	 * @param dto
	 * @return
	 */
	public int delete(MgKariKokyakuDto dto);

	/**
	 * 終了タスクのクリーン
	 */
	@SqlFile
	public int deleteClean();

}
