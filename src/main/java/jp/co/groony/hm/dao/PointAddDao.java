/**
 *
 */
package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.PointAddDto;

import org.seasar.dao.annotation.tiger.S2Dao;

/**
 * @author fukuie
 *
 * @deprecated このテーブルは未使用。 ポイント付与は PointAddAddDao を使う
 */
@S2Dao(bean=PointAddDto.class)
public interface PointAddDao {

}
