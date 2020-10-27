/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.File;
import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.NewReservationFormDao;
import jp.co.groony.hm.dao.NewReservationFormGoodsDao;
import jp.co.groony.hm.dao.NewReservationFormOfficeDao;
import jp.co.groony.hm.dto.NewReservationFormDto;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 新規予約フォーム
 * 一覧
 *
 * @author ikemoto
 *
 */
public class Hmma09005Logic extends Hmma090Logic {



	/**
	 * 新規予約フォームDAO
	 */
	public NewReservationFormDao newReservationFormDao;

	/**
	 * 新規予約フォーム 店舗DAO
	 */
	public NewReservationFormOfficeDao newReservationFormOfficeDao;

	/**
	 * 新規予約フォーム 商品DAO
	 */
	public NewReservationFormGoodsDao newReservationFormGoodsDao;




	/**
	 * 一覧件数
	 *
	 * @param companyCd
	 * @param formTitle
	 * @param dispCntFrom
	 * @param dispCntTo
	 * @return
	 */
	public int getListCnt(Integer companyCd, String formTitle) {
		return newReservationFormDao.selectListCnt(companyCd, formTitle);
	}

	/**
	 * 一覧
	 *
	 * @param companyCd
	 * @param formTitle
	 * @param dispCntFrom
	 * @param dispCntTo
	 * @return
	 */
	public List<NewReservationFormDto> getList(Integer companyCd, String formTitle, int dispCntFrom, int dispCntTo) {

		List<NewReservationFormDto> newReservationFormDtoList = newReservationFormDao.selectList(companyCd, formTitle, dispCntFrom-1, dispCntTo-dispCntFrom+1);
		//商品名の取得
		List<String> goodsNameList = null;
		String goodsNames = "";
		boolean strLimitFlg = false;
		for (NewReservationFormDto newReservationFormDto : newReservationFormDtoList) {
			goodsNames = "";
			goodsNameList = this.newReservationFormGoodsDao.selectGoodsNameByFormNo(companyCd, newReservationFormDto.getFormNo());
			if (goodsNameList != null) {
				for (String goodsName : goodsNameList) {
					//20文字まで
					if (goodsNames.length() <= 20) {
						goodsNames += goodsName+"／";
					} else {
						break;
					}
				}
				//最後の文字／を削除
				if (!GrStr.isBlank(goodsNames)) {
					goodsNames = goodsNames.substring(0, goodsNames.length()-1);
				}
				//20文字オーバー
				if (goodsNames.length() > 20) {
					goodsNames = goodsNames.substring(0, 20);
					goodsNames += "...";
				}
			}
			newReservationFormDto.setGoodsNames(goodsNames);
		}

		return newReservationFormDtoList;
	}


	/**
	 * 削除
	 * @param
	 * @return 削除件数
	 */
	public int delete(final List<NewReservationFormDto> newReservationFormDtoItems) throws IOException {

		int cnt = 0;

        for(NewReservationFormDto dto : newReservationFormDtoItems){

        	if(dto.isDelflg()) {
        		this.newReservationFormDao.deleteById(dto.getCompanyCd(), dto.getFormNo());

        		//タイトル画像の削除
        		if (!GrStr.isBlank(dto.getFormTitleImage())) {

					//本番フォルダ
					String destDir =
						this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
						HmConst.COMPANY_FOLDER_NAME + File.separator +
						dto.getCompanyCd() + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_NEW_FORM_FOLDER_NAME + File.separator +
						dto.getFormNo() + File.separator;
					GrFile.del(destDir);
        		}

        		cnt++;
        	}
        }

        return cnt;
	}

	/**
	 * フォーム登録済の店舗数
	 *
	 * @param companyCd
	 * @param formNo
	 * @param tenpoGroupNo
	 * @return
	 */
	public int getCntFormOffice(Integer companyCd, Integer formNo, Integer tenpoGroupNo) {
		return this.newReservationFormOfficeDao.selectCntByFormNoTenpoGroupNo(companyCd, formNo, tenpoGroupNo);
	}

}
