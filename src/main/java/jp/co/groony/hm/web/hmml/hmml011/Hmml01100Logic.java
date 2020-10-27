package jp.co.groony.hm.web.hmml.hmml011;

import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.PosSystemManageDto;


/**
 * セルフ属性登録 LiveMembers登録選択 ロジック
 * @author shirokawa
 */
public class Hmml01100Logic extends Hmml011Logic {

	/**
	 * 顧客DAO
	 */
	public KokyakuDao kokyakuDao;

	/**
	 * 顧客取得
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	public KokyakuDto getKokyaku(Integer companyCd, Integer kokyakuCd){

		KokyakuDto kokyaku = this.kokyakuDao.selectById(companyCd, kokyakuCd);

		//簡易登録の場合は名前消す
		if(kokyaku.isKyaSimpleRegFlg()){
			kokyaku.setKyaNameSei(null);
			kokyaku.setKyaNameMei(null);
			kokyaku.setKyaName(null);
			kokyaku.setKyaFurigana(null);
		}

		return kokyaku;
	}

	/**
	 * 会員募集設定取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public boolean isKaiinRecruit(Integer companyCd, Integer officeCd){
		PosSystemManageDto  psm = this.posSystemManageDao.selectById2(companyCd, officeCd);
		if(psm != null) return psm.isPsmKaiinRecruitKbn();
		else return false;
	}

}
