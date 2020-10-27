/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import jp.co.groony.hm.dao.KokyakuKanriGroupDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.KokyakuKanriGroupDto;
import jp.co.groony.util.GrDate;

/**
 * 顧客グループ登録
 * @author kakuta
 *
 */
public class Hmma01781Logic extends Hmma017Logic {

/*----------------------------------------------*/
/* メンバ										*/
/*----------------------------------------------*/
	/**
	 * メールグループテーブルDAO
	 */
	public KokyakuKanriGroupDao kokyakuKanriGroupDao;

	/**
	 * DB登録処理
	 * @param  ページクラス
	 * @return 登録件数
	 */
	public int insertKokyakuKanriGroup( final Hmma01781Page page, final HansokuUserDto haUserDto ) {

		// テーブルDTOに登録情報を設定
		KokyakuKanriGroupDto kokyakuKanriGroupDto =
			this.setKokyakuKanriGroupDto( page, haUserDto );

		int cnt = this.kokyakuKanriGroupDao.insert( kokyakuKanriGroupDto );

		return cnt;
	}

	/**
	 * 画面情報を顧客グループテーブルDTOに設定
	 * @param  ページクラス
	 * @return メールグループテーブルDTO
	 */
	private KokyakuKanriGroupDto setKokyakuKanriGroupDto( final Hmma01781Page page, final HansokuUserDto haUserDto ) {

		KokyakuKanriGroupDto kokyakuKanriGroupDto = new KokyakuKanriGroupDto();

		kokyakuKanriGroupDto.setCompanyCd( haUserDto.getCompanyCd() );
		kokyakuKanriGroupDto.setKokyakuGroupName( page.kokyakuGroupName );
		kokyakuKanriGroupDto.setDspOrder( page.dspOrder );
		kokyakuKanriGroupDto.setRegUser( haUserDto.getHaUserId() );
		kokyakuKanriGroupDto.setRegDate( GrDate.getSysTimestamp() );
		kokyakuKanriGroupDto.setUpdUser( haUserDto.getHaUserId() );
		kokyakuKanriGroupDto.setTimestamp( GrDate.getSysTimestamp() );
		kokyakuKanriGroupDto.setEcNewKokyakuAttacheFlg(page.ecNewKokyakuAttacheFlg);

		return kokyakuKanriGroupDto;
	}


	/**
	 * ECサイトから登録された顧客の所属グループフラグを全てfalseに更新
	 * @param  companyCd
	 */
	public void allFalseEcNewKokyakuAttacheFlg(Integer companyCd) {

		this.kokyakuKanriGroupDao.updateAllFalseEcNewKokyakuAttacheFlg(companyCd);
	}
}
