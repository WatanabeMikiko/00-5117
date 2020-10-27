/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;


/**
 * 店舗選択ウィンドウ ロジック
 * @author shirokawa
 *
 */
public class Hmma0244ELogic extends Hmma024Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 店舗DAO
	 */
	public OfficeDao officeDao;
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 移動先店舗ﾘｽﾄ取得
	 *
	 * @param companyCd	会社ｺｰﾄﾞ
	 * @param huTenpoGroupNo	ﾕｰｻﾞ所属店舗ｸﾞﾙｰﾌﾟNo
	 * @param gTenpoGroupNo		商品所属店舗ｸﾞﾙｰﾌﾟNo
	 * @param selfTenpoGroupNo	自店舗ｸﾞﾙｰﾌﾟNo
	 * @return 移動先店舗ﾘｽﾄ
	 */
	public List<TenpoGroupDto> shopSelectListExcludeSelf(Integer companyCd, Integer huTenpoGroupNo, String selfTenpoGroupNo) {

		List<TenpoGroupDto> shopSelectList = new ArrayList<TenpoGroupDto>();
		List<TenpoGroupDto> huTgmList= this.tenpoGroupDao.selectTenpoGroupKbnOne(companyCd, huTenpoGroupNo);
		Integer sTenpoGroupNo = Integer.parseInt(selfTenpoGroupNo);

		if (huTgmList == null) {
			return shopSelectList;
		}

		for (TenpoGroupDto huTgmDto: huTgmList) {
			if (huTgmDto.getTenpoGroupNo().equals(sTenpoGroupNo)) {
				continue;
			}
			shopSelectList.add(huTgmDto);
		}

		return shopSelectList;
	}


}
