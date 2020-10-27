package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.KokyakuSimpleRegDelRirekiDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;

@S2Dao(bean=KokyakuSimpleRegDelRirekiDto.class)
public interface KokyakuSimpleRegDelRirekiDao {

	public KokyakuSimpleRegDelRirekiDao[] selectAll();

	@Arguments("kokyaku_cd")
	public KokyakuSimpleRegDelRirekiDao selectById(Integer kokyakuCd);

	public int insert(KokyakuSimpleRegDelRirekiDto kokyakuSimpleRegDelRirekiDto);

	public int update(KokyakuSimpleRegDelRirekiDto kokyakuSimpleRegDelRirekiDto);

	public int delete(KokyakuSimpleRegDelRirekiDto kokyakuSimpleRegDelRirekiDto);

}
