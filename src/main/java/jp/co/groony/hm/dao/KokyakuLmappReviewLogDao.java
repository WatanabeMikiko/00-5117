package jp.co.groony.hm.dao;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.NoPersistentProperty;
import org.seasar.dao.annotation.tiger.S2Dao;

import jp.co.groony.hm.dto.KokyakuLmappReviewLogDto;

/**
 * 顧客LiveMembersアプリレビューログDao
 * @author shirokawa
 */
@S2Dao(bean=KokyakuLmappReviewLogDto.class)
public interface KokyakuLmappReviewLogDao {

	/**
	 * @return
	 */
	public KokyakuLmappReviewLogDto[] selectAll();

	/**
	 * @param companyCd
	 * @param reviewLogCd
	 * @return
	 */
	@Arguments({ "company_cd", "review_log_cd" })
	public KokyakuLmappReviewLogDto selectById(Integer companyCd, Long reviewLogCd);

	/**
	 * @param kokyakuLmappReviewLogDto
	 * @return
	 */
	@NoPersistentProperty("reviewLogCd")
	public int insert(KokyakuLmappReviewLogDto kokyakuLmappReviewLogDto);

	/**
	 * @param kokyakuLmappReviewLogDto
	 * @return
	 */
	public int update(KokyakuLmappReviewLogDto kokyakuLmappReviewLogDto);

	/**
	 * @param kokyakuLmappReviewLogDto
	 * @return
	 */
	public int delete(KokyakuLmappReviewLogDto kokyakuLmappReviewLogDto);

}
