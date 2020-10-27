/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma028;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.util.GrStr;



/**
 * 予約管理-会員選択ダイアログ ロジック
 * @author shirokawa
 *
 */
public class Hmma02802Logic extends Hmma028Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 顧客マスタDao
	 */
	public KokyakuDao kokyakuDao;

	/**
	 * 販促ユーザテーブルDAO
	 */
	public HansokuUserDao hansokuUserDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 担当者リストの取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public List<FormListDto> getTantouLis(Integer companyCd, Integer officeCd){
		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();//リスト取得
		//販促ユーザ取得
//		List<HansokuUserDto> haUserLis = this.hansokuUserDao.selectPosTermTantou(companyCd, officeCd, null);
		List<HansokuUserDto> haUserLis = this.hansokuUserDao.selectPosTermTantouOrderDsp(companyCd, officeCd, null);
		for(HansokuUserDto haUdto : (List<HansokuUserDto>) haUserLis){
			final FormListDto fldto = new FormListDto(haUdto.getHaUserName(), haUdto.getHaUserId());
			formList.add(fldto);
		}
		return formList;
	}

	/**
	 * 顧客リストの取得
	 * @param companyCd
	 * @param kyaName
	 * @param kyaSex
	 * @param kyaKaiinNo
	 * @param kyaTel
	 * @param kyaTantouCd
	 * @return
	 */
	public List<KokyakuDto> selectKokyaku(Integer companyCd,String kyaName,String kyaSex,String kyaKaiinNo,String kyaTel,String kyaTantouCd){
		if(null != kyaName) {
			// スペースをあいまい検索にする
			kyaName = kyaName.replace(" ","");
			kyaName = kyaName.replace("　","");
    		kyaName = kyaName.toLowerCase();
    		kyaName = GrStr.AlphabetZenkakuToHankaku(kyaName);
		}

		if (kyaTel != null) {
			kyaTel = kyaTel.replaceAll("-","");
		}

		// 顧客一覧の取得（ページ単位）
		return this.kokyakuDao.selectReservationSearch(companyCd, kyaName, kyaSex, kyaKaiinNo, kyaTel, kyaTantouCd);
	}
}
