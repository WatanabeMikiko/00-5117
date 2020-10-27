/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KokyakuGroupItemDto;
import jp.co.groony.hm.dto.KokyakuGroupItemLayoutDto;
import jp.co.groony.hm.dto.KokyakuGroupItemOptionDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;

/**
 * 顧客グループ項目編集
 * @author ikemoto
 *
 */
public class Hmma01791Logic extends Hmma01790Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * 入力項目の更新
	 * @param
	 * @return
	 */
	public void doUpdate(Integer companyCd, Integer kokyakuGroupCode, List<KokyakuGroupItemLayoutDto> kokyakuGroupItemLayoutDtoItems, List<Integer> kgiItemCdItems) throws SRuntimeException {

		//画面から削除された入力項目
		if (kgiItemCdItems != null) {
			for (Integer kgiItemCd : kgiItemCdItems) {
				KokyakuGroupItemDto kokyakuGroupItemDto = new KokyakuGroupItemDto();
				kokyakuGroupItemDto.setCompanyCd(companyCd);
				kokyakuGroupItemDto.setKokyakuGroupCode(kokyakuGroupCode);
				kokyakuGroupItemDto.setKgiItemCd(kgiItemCd);
				kokyakuGroupItemDao.delete(kokyakuGroupItemDto);
			}
		}
		//行を作り直すため削除（kokyaku_group_itemとの外部キーは貼っていない）
		kokyakuGroupItemLayoutDao.deleteByKGrpCd(companyCd, kokyakuGroupCode);

		int rowNo = 1;
		Integer kgiItemCd = kokyakuGroupItemDao.selectNextKgiItemCd(companyCd, kokyakuGroupCode);
		if (kgiItemCd == null) {
			kgiItemCd = 1;
		}

		for (KokyakuGroupItemLayoutDto kokyakuGroupItemLayoutDto : kokyakuGroupItemLayoutDtoItems) {

			kokyakuGroupItemLayoutDto.setRegDate(GrDate.getSysTimestamp());
			kokyakuGroupItemLayoutDto.setRowNo(rowNo);

			kokyakuGroupItemLayoutDao.insert(kokyakuGroupItemLayoutDto);

			int colNo = 1;
			for (KokyakuGroupItemDto kokyakuGroupItemDto : kokyakuGroupItemLayoutDto.getKokyakuGroupItemDtoItems()) {

				Integer currentKgiItemCd;
				//項目名が設定されていない場合はエラー
				if (GrStr.isBlank(kokyakuGroupItemDto.getKgiItemName())) {
					throw new SRuntimeException("Eapp117d");
				}
                kokyakuGroupItemDto.setRowNo(rowNo);
                kokyakuGroupItemDto.setColNo(colNo);
                if (kokyakuGroupItemDto.getKgiItemCd() == null || kokyakuGroupItemDto.getKgiItemCd() == 0) {
                	//新規か否かの判断をkgiItemCdの有無で行うため、ItemsのDTOにkgiItemCdをセットすると新規の判断が狂うのでクローンを使う
                	KokyakuGroupItemDto insDto = kokyakuGroupItemDto.clone();
                	insDto.setKgiItemCd(kgiItemCd);
                	kokyakuGroupItemDao.insert(insDto);
                	currentKgiItemCd = insDto.getKgiItemCd();
                } else {

                	//入力形式が日付以外ならば、通知設定は無し
    				if (!HmConst.KGI_ITEM_ATTRI_DATE.equals(kokyakuGroupItemDto.getKgiItemAttri())) {
                		kokyakuGroupItemDto.setKgiItemNoticeKbn(null);
                		kokyakuGroupItemDto.setKgiItemNoticeEvery(null);
                		kokyakuGroupItemDto.setKgiItemDayBefore(null);
                	} else {
                		//通知設定しないならば通知毎、日前はnull
                		if (kokyakuGroupItemDto.getKgiItemNoticeKbn() != null && kokyakuGroupItemDto.getKgiItemNoticeKbn() == 0) {
                			kokyakuGroupItemDto.setKgiItemNoticeEvery(null);
                			kokyakuGroupItemDto.setKgiItemDayBefore(null);
                		}
                	}
                	kokyakuGroupItemDao.update(kokyakuGroupItemDto);
                	//selectのoptionを削除
    				kokyakuGroupItemOptionDao.deleteByKgiItemCd(companyCd, kokyakuGroupCode, kokyakuGroupItemDto.getKgiItemCd());
                	currentKgiItemCd = kokyakuGroupItemDto.getKgiItemCd();
                }

				//入力形式がリスト
				if (HmConst.KGI_ITEM_ATTRI_SELECT.equals(kokyakuGroupItemDto.getKgiItemAttri())) {
					for (KokyakuGroupItemOptionDto kokyakuGroupItemOptionDto : kokyakuGroupItemDto.getKokyakuGroupItemOptionDtoItems()) {
						kokyakuGroupItemOptionDto.setKgiItemCd(currentKgiItemCd);
						kokyakuGroupItemOptionDao.insert(kokyakuGroupItemOptionDto);
					}
				}

                if (currentKgiItemCd.compareTo(kgiItemCd) == 0) {
                	kgiItemCd++;
				}

				colNo++;

			}

			rowNo++;
		}
	}

	/**
	 * 顧客グループ項目の削除
	 */
	public void itemDelete(Integer companyCd, Integer kokyakuGroupCode) {

		kokyakuGroupItemLayoutDao.deleteByKGrpCd(companyCd, kokyakuGroupCode);
		//kokyaku_group_item_layoutとの外部キーは貼っていないので、このテーブルも削除
		kokyakuGroupItemDao.deleteByKokyakuGrpCd(companyCd, kokyakuGroupCode);
	}

}
