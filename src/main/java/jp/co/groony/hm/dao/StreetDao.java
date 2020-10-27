package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.StreetDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

@S2Dao(bean=StreetDto.class)
public interface StreetDao {
	/**
	 * 全件検索
	 * @return
	 */
	public StreetDto[] selectAll();

	/**
	 * ＰＫによる検索
	 * @param companyCd 会社コード
	 * @param streetId 街角ID
	 * @return
	 */
	@Arguments({"company_cd", "street_id"})
	public StreetDto selectById(Integer companyCd, Integer streetId);

	/**
	 * 街角IDを新規採番する
	 * @return
	 */
	@Sql("SELECT NEXTVAL('street_street_id_seq') AS seq")
	public Integer getNextvalGalleryIdSeq();

	/**
	 * 街角IDの現在値を取得
	 * @return
	 */
	@Sql("SELECT CURRVAL('street_street_id_seq') AS SEQ")
	public Integer getCurrvalGalleryIdSeq();

	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	public int insert(StreetDto dto);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(StreetDto dto);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(StreetDto dto);
}
