/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.KokyakuGroupExpDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
 * 顧客グループ拡張DAO
 * @author Administrator
 *
 */
@S2Dao(bean=KokyakuGroupExpDto.class)
public interface KokyakuGroupExpDao {


	/**
	 * グループ企業顧客コード取得（購入履歴で使用）
	 * @author matuda
	 * @param kokyakuCd
	 * @return List<Integer>グループ企業顧客コード
	 */
	@Sql(
			"SELECT " +
				"kg.grp_kokyaku_cd " +
			"FROM " +
				"kokyaku_group kg " +
			"WHERE " +
				"company_cd = /*companyCd*/ and kg.kokyaku_cd = /*kokyakuCd*/ "
			)
	@Arguments( {"companyCd", "kokyakuCd"})
	public List<Integer> selKokyakuCdByKokyakuCd(Integer companyCd, Integer kokyakuCd);

	/**
	 * グループ企業取得（購入履歴で使用）
	 * @author matuda
	 * @param kokyakuCd
	 * @return List<KokyakuGroupExpDto>
	 */
	@Sql(
			"SELECT " +
				"ko.kya_name, " +
				"kg.grp_kokyaku_cd " +
			"FROM " +
				"kokyaku_group kg INNER JOIN kokyaku ko ON kg.grp_kokyaku_cd = ko.kokyaku_cd " +
			"WHERE " +
				"kg.company_cd = /*companyCd*/ and kg.kokyaku_cd = /*kokyakuCd*/ "

			)
	@Arguments( {"companyCd", "kokyakuCd"})
	public List<KokyakuGroupExpDto> selGrpByKokyakuCd(Integer companyCd, Integer kokyakuCd);

}
