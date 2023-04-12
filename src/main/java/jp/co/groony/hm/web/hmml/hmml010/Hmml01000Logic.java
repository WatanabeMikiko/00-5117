/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * 予約サービス選択 ロジック
 */
package jp.co.groony.hm.web.hmml.hmml010;

import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;


/**
 * PC用会員ページ － 予約サービス選択 ロジック
 *
 * @author abe
 *
 */
public class Hmml01000Logic extends Hmml010Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/


	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

//	/***
//	 * @return 選択中の商品IDを取得する
//	 */
//	public List<String> getSelectedGoodsID(List<RsvGoodsGroupDto> rsvGoodsGroupDtoItems) {
//		List<String> GoodsIdList = new ArrayList<String>();
//		// 選択されている商品IDを取得する
//		for(RsvGoodsGroupDto rGdsGrpDto :rsvGoodsGroupDtoItems){
//			List<RsvGoodsDto> rGdsItems = rGdsGrpDto.getRsvGoodsDtoItems();
//			for(RsvGoodsDto rGdsDto : rGdsItems){
//				// 商品選択でチェック済
//				if(rGdsDto.getGoodsCheck())
//					GoodsIdList.add(rGdsDto.getGoodsId());
//			}
//		}
//		return GoodsIdList;
//	}


	/***
	 * @return 時間リスト
	 */
	public List<FormListDto> getHourFormList() {
		ArrayList<FormListDto> list = new ArrayList<FormListDto>();

		FormListDto dto;

		for(int i=0;i<24;i++)
		{
			String a = String.valueOf(i);
			if(a.length() == 1)
				a = "0" + a;
			dto = new FormListDto(a,a);
			list.add(dto);
		}

//		return this.hmCommonLogic.getFormList(null, HmConst.HCD_DAY_CD);
		return list;
	}

	/***
	 * @return 分リスト
	 */
	public List<FormListDto> getMinFormList() {
		ArrayList<FormListDto> list = new ArrayList<FormListDto>();

		FormListDto dto;
		for(int i=0;i<60;i=i+5)
		{
			String a = String.valueOf(i);
			if(a.length() == 1)
				a = "0" + a;
			dto = new FormListDto(a,a);
			list.add(dto);
		}
//		return this.hmCommonLogic.getFormList(null, HmConst.HCD_DAY_CD);
		return list;
	}


	/***
	 * @return 希望日
	 * @throws ParseException
	 */
	public Timestamp setPreferredDate(String inputString) throws ParseException {
		Timestamp retTimeStamp = new Timestamp(new SimpleDateFormat("yyyy/MM/dd HH:mm").parse(inputString).getTime());
		return retTimeStamp;
	}


	// 2018/10/8 追加(start)
	// 商品二重選択可否フラグ（フラグが存在する場合に二重化不可とする）
	public boolean getReservationGoodsDoubleFlg(Integer companyCd, Integer officeCd) {
		String hmReservationGoodsDoubleFlg = this.hmCommonLogic.getStrParam(companyCd, null, HmConst.HMML_RESERVATION_GOODS_GROUP_NOT_DOUBLE);
		if(hmReservationGoodsDoubleFlg != null && !hmReservationGoodsDoubleFlg.trim().equals("")){
			if(HmConst.HM_CUSTOMIZE_ON.equals(hmReservationGoodsDoubleFlg)){
				return true;
			} else {
				String[] office_list = hmReservationGoodsDoubleFlg.split("[, :;\\.]");
				for (String s : office_list) {
					if(s.equals(officeCd.toString())){
						return true;
					}
				}
			}
		}

		return false;
	}
	
	/**
	 * 予約可能期間日数
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public int getPsmAvailableReserveTerm( Integer companyCd, Integer officeCd ) {

		int ret = this.posSystemManageDao.selectPsmAvailableReserveTermById( companyCd, officeCd );
		if( ret > 0 ) {
			return ret;
		} else {
			return HmConst.PSM_AVAILABLE_RESERVE_TERM_DEFAULT;
		}

	}
	// 2018/10/8 追加(end)
}
