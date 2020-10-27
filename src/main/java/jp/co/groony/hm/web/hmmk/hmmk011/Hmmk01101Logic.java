/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk011;

import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.logic.KokyakuLogic;
import jp.co.groony.hm.web.hmmk.HmmkLogic;



/**
 *
 * Mobile Live Members パスワード送信結果画面 ロジッククラス
 *
 * @author kakuta
 *
 */
public class Hmmk01101Logic extends HmmkLogic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * オフィス Dao
	 */
	public transient OfficeDao officeDao;

	/**
	 * 顧客Dao
	 */
	public KokyakuDao kokyakuDao;

	/**
	 * 顧客共通ロジック
	 */
	public transient KokyakuLogic kokyakuLogic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 顧客に対応する店舗情報の取得
	 * @author m.kayahara
	 * @param companyCd 会社コード
	 * @param kokyakuCd 顧客コード
	 * @return OfficeDto オフィスDto
	 */
	public OfficeDto getKokyakuOfficeDto( final Integer companyCd ,final Integer kokyakuCd){
		KokyakuDto kDto = this.kokyakuLogic.selectById(companyCd, kokyakuCd);
		if( kDto == null ) {
			return null;
		}
		return officeDao.selectByCompanyCdOfficeCd( companyCd , kDto.getKyaMyTenpo());
	}

}
