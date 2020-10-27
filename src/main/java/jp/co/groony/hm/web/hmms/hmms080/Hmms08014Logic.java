package jp.co.groony.hm.web.hmms.hmms080;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dto.AlohaKokyakuDto;
import jp.co.groony.hm.dto.KokyakuDto;
import net.arnx.jsonic.JSON;

/**
 * ALOHA 顧客情報取得 ロジッククラス
 *
 * @author m.utaka
 *
 */
public class Hmms08014Logic extends Hmms080Logic {

	/**
	 * 顧客マスタ
	 */
	public KokyakuDao kokyakuDao;

	/**
	 * POS端末に反映する対象データのJSONデータを生成
	 *
	 * @param companyCd
	 * @param kyaTel
	 * @return
	 * @throws Exception
	 */
	public String createJsonData(Integer companyCd, String kyaTel) throws Exception {
		List<KokyakuDto> kyaList = new ArrayList<KokyakuDto>();
		kyaList = this.kokyakuDao.selectPosDirectSearch(companyCd, null, null, kyaTel, null, false, 0, 20);
		List<AlohaKokyakuDto> retList = new ArrayList<AlohaKokyakuDto>();
		for (KokyakuDto rec : kyaList) {
			AlohaKokyakuDto alohaKokyakuDto = new AlohaKokyakuDto();
			alohaKokyakuDto.setKokyakuCd(rec.getKokyakuCd());
			alohaKokyakuDto.setCompanyCd(rec.getCompanyCd());
			alohaKokyakuDto.setKyaName(rec.getKyaName());
			retList.add(alohaKokyakuDto);
		}
		return JSON.encode(retList);
	}
}
