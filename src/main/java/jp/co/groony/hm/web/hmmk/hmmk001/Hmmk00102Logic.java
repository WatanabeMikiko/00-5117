/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk001;

import java.io.UnsupportedEncodingException;

import jp.co.groony.hm.dao.KokyakuLoginDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.KokyakuLoginDto;
import jp.co.groony.hm.web.hmmk.HmmkLogic;
import jp.co.groony.util.GrDate;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;



/**
 * 会員ページ 初回ログイン ロジック
 * @author shirokawa
 *
 */
public class Hmmk00102Logic extends HmmkLogic {

	/**
	 * 顧客マスタDao
	 */
	public KokyakuLoginDao kokyakuLoginDao;

	/**
	 * オフィスDAO
	 */
	public OfficeDao officeDao;

	/**
	 * 顧客情報取得
	 * @param kokyakuCd
	 * @return
	 */
	public KokyakuLoginDto getKokyakuData(Integer kokyakuCd){

		return this.kokyakuLoginDao.selectByKokyakuCd(kokyakuCd);
	}

	/**
	 * 顧客テーブル更新
	 * @throws UnsupportedEncodingException
	 */
	public Class updKokyaku(final Hmmk00102Page page) throws UnsupportedEncodingException{

		KokyakuLoginDto kokyakuDto = new KokyakuLoginDto();

		kokyakuDto = this.getKokyakuData(page.getKokyakuLoginDto().getKokyakuCd());

		kokyakuDto.setKyaTel1(page.kyaTel1);
		kokyakuDto.setKyaMTel1(page.kyaMTel1);
		kokyakuDto.setKyaSex(page.kyaSex);

		//生年月日
		if (page.kyaBirthdayYear != 0 && page.kyaBirthdayMonth != 0 && page.kyaBirthdayDay != 0) {
			kokyakuDto.setKyaBirthday(GrDate.changeDate(page.kyaBirthdayYear, page.kyaBirthdayMonth, page.kyaBirthdayDay));
		} else {
			kokyakuDto.setKyaBirthday(null);
		}

		kokyakuDto.setKyaKaiinFirstLoginFlg(false);

		try {
			this.kokyakuLoginDao.update(kokyakuDto);
		} catch (NotSingleRowUpdatedRuntimeException e) {
			// 排他エラー
			throw new SRuntimeException("Wapp0001");
		}

		page.getKokyakuLoginDto().setKyaMailAddress(kokyakuDto.getKyaMailAddress());
		page.getKokyakuLoginDto().setKyaName(kokyakuDto.getKyaName());
		page.getKokyakuLoginDto().setKyaMyTenpo(kokyakuDto.getKyaMyTenpo());
		page.getKokyakuLoginDto().setKyaKaiinFirstLoginFlg(kokyakuDto.isKyaKaiinFirstLoginFlg());

		return Hmmk00101Page.class;
	}
}
