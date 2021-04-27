/**
 *
 */
package jp.co.groony.hm.web.hmml.hmml028;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dto.KarteImgDto;
import jp.co.groony.hm.web.hmml.HmmlAppLogic;



/**
 * LMアプリ用会員ページ － 来店履歴表示画面　ロジック
 *
 * @author ikemoto
 *
 */
public class Hmml02801Logic extends HmmlAppLogic {

	/*
	 *
	 */
	public List<List<KarteImgDto>> getKarteImgTblItemsItems(List<KarteImgDto> karteImgItems) {

		List<List<KarteImgDto>> karteImgTblItemsItems = new ArrayList<List<KarteImgDto>>();
		List<KarteImgDto> karteImgTblItems = null;
		int cnt = 0;

		for (KarteImgDto kiDto: karteImgItems) {
			if (cnt == 0) {
				karteImgTblItems = new ArrayList<KarteImgDto>();
				karteImgTblItemsItems.add(karteImgTblItems);
			}
			karteImgTblItems.add(kiDto);
			cnt++;
			if (cnt == 2) {
				cnt = 0;
			}
		}

		return karteImgTblItemsItems;
	}


}