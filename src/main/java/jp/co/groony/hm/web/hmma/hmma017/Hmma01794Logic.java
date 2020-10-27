/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.text.ParseException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KokyakuGroupItemDto;
import jp.co.groony.hm.dto.KokyakuGroupItemLayoutDto;
import jp.co.groony.hm.dto.KokyakuGroupKokyakuInfoDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;

/**
 * 顧客グループ項目顧客データ登録
 * @author ikemoto
 *
 */
public class Hmma01794Logic extends Hmma01790Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * 入力チェック
	 * @param
	 * @return
	 */
	public boolean validateErr(Integer companyCd, Integer kokyakuCd, Integer kokyakuGroupCode, List<KokyakuGroupItemLayoutDto> kokyakuGroupItemLayoutDtoItems) throws SRuntimeException {

		boolean errFlg = false;

		for (KokyakuGroupItemLayoutDto kokyakuGroupItemLayoutDto : kokyakuGroupItemLayoutDtoItems) {
			for (KokyakuGroupItemDto kokyakuGroupItemDto : kokyakuGroupItemLayoutDto.getKokyakuGroupItemDtoItems()) {

				//入力チェック
				//テキスト形式
        		if (HmConst.KGI_ITEM_ATTRI_TEXT.equals(kokyakuGroupItemDto.getKgiItemAttri())) {

    				kokyakuGroupItemDto.setValidateErrFlg(GrStr.isLengthOver(kokyakuGroupItemDto.getItemColumnValue(), 500));

				//日付形式
				} else if (HmConst.KGI_ITEM_ATTRI_DATE.equals(kokyakuGroupItemDto.getKgiItemAttri())) {

					if (GrStr.isBlank(kokyakuGroupItemDto.getItemColumnValue())) {

						kokyakuGroupItemDto.setValidateErrFlg(false);
					} else {

						kokyakuGroupItemDto.setValidateErrFlg(!GrDate.isParseDate(kokyakuGroupItemDto.getItemColumnValue(), "yyyy/MM/dd"));
					}
				} else {

					kokyakuGroupItemDto.setValidateErrFlg(false);
				}

        		if (kokyakuGroupItemDto.isValidateErrFlg()) {
        			errFlg = true;
        		}
			}
		}

		return errFlg;
	}
	/**
	 * 入力項目の更新
	 * @param
	 * @return
	 */
	public void doUpdate(Integer companyCd, Integer kokyakuCd, Integer kokyakuGroupCode, List<KokyakuGroupItemLayoutDto> kokyakuGroupItemLayoutDtoItems) throws SRuntimeException, ParseException {

        kokyakuGroupKokyakuInfoDao.deleteByKokyakuCd(companyCd, kokyakuCd, kokyakuGroupCode);

		for (KokyakuGroupItemLayoutDto kokyakuGroupItemLayoutDto : kokyakuGroupItemLayoutDtoItems) {
			for (KokyakuGroupItemDto kokyakuGroupItemDto : kokyakuGroupItemLayoutDto.getKokyakuGroupItemDtoItems()) {

                KokyakuGroupKokyakuInfoDto kokyakuGroupKokyakuInfoDto = new KokyakuGroupKokyakuInfoDto();
                kokyakuGroupKokyakuInfoDto.setCompanyCd(companyCd);
                kokyakuGroupKokyakuInfoDto.setKokyakuGroupCode(kokyakuGroupCode);
                kokyakuGroupKokyakuInfoDto.setKgiItemCd(kokyakuGroupItemDto.getKgiItemCd());
                kokyakuGroupKokyakuInfoDto.setKokyakuCd(kokyakuCd);

                //日付のフォーマットを合わせる
				if (HmConst.KGI_ITEM_ATTRI_DATE.equals(kokyakuGroupItemDto.getKgiItemAttri()) && !GrStr.isBlank(kokyakuGroupItemDto.getItemColumnValue())) {

					kokyakuGroupKokyakuInfoDto.setItemValue(GrDate.dateToStr(GrDate.strToDate2(kokyakuGroupItemDto.getItemColumnValue()), "yyyy/MM/dd"));
				} else {

					kokyakuGroupKokyakuInfoDto.setItemValue(kokyakuGroupItemDto.getItemColumnValue());
				}


                kokyakuGroupKokyakuInfoDao.insert(kokyakuGroupKokyakuInfoDto);
			}
		}
	}

}
