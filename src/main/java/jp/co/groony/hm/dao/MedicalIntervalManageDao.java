package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.MedicalIntervalManageDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;

/**
 * 施術間隔管理DAO
 * @author t.kitagawa
 */
@S2Dao(bean=MedicalIntervalManageDto.class)
public interface MedicalIntervalManageDao {

	/**
	 * 単一レコードの取得
	 * @param companyCd 会社コード
	 * @param kaiinNo 会員番号
	 * @param goodsId 商品ID
	 * @return
	 */
	@Arguments({"company_cd", "kaiin_no", "goods_id"})
	public MedicalIntervalManageDto selectById(Integer companyCd, String kaiinNo, String goodsId);

	/**
	 * 単一レコードの登録
	 * @param dto
	 */
	public int insert(MedicalIntervalManageDto dto);

	/**
	 * 単一レコードの更新
	 * @param dto
	 */
	public int update(MedicalIntervalManageDto dto);
}
