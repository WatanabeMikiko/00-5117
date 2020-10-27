package jp.co.groony.hm.dao;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dto.KarteInfoDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

@S2Dao(bean = KarteInfoDto.class)
public interface KarteInfoDao {

	/**
	 * 画像ファイル一覧取得
	 *
	 * @param companyCd
	 *            会社コード
	 * @param officeCd
	 *            店舗コード
	 * @param baseDate
	 *            基準日
	 * @return
	 */
	@Sql("select image_path1, image_path2, image_path3, memo_path1, memo_path2, memo_path3 " +
			"FROM karte_info " +
		"WHERE company_cd = /*companyCd*/ AND office_cd = /*officeCd*/ " +
 			" /*IF baseDate!=null */ AND upd_date > /*baseDate*/ /*END*/")
	@Arguments({ "companyCd", "officeCd", "baseDate" })
	public List<KarteInfoDto> selectByImage(Integer companyCd, Integer officeCd, Timestamp baseDate);

	/**
	 * @param karteInfoDto
	 * @return
	 */
	@NoPersistentProperty("karte_cd")
	public int insert(KarteInfoDto karteInfoDto);

	/**
	 * @param karteInfoDto
	 * @return
	 */
	public int update(KarteInfoDto karteInfoDto);

	/**
	 * @param karteInfoDto
	 * @return
	 */
	public int delete(KarteInfoDto karteInfoDto);

}
