/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.util.List;

import jp.co.groony.hm.dao.SalesExpHistoryDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.SalesExpHistoryDto;



/**
 * カルテ確認・編集ダイアログ
 * @author shirokawa
 *
 */
public class Hmma01799Logic extends Hmma017Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	
	/**
	 * 売上 拡張DAO
	 */
	public SalesExpHistoryDao salesExpHistoryDao;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	
	/**
	 * 顧客コードで顧客取得
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	public KokyakuDto selectKokyaku(Integer companyCd, Integer kokyakuCd){
		return this.kokyakuDao.selectByIdDsp(companyCd, kokyakuCd);
	}
	
	/**
	 * 施術履歴取得
	 * @param companyCd
	 * @param officdCd
	 * @param kaiinNo
	 */
	public List<SalesExpHistoryDto> selectSalesHistoryByKaiinNo(Integer companyCd, Integer officdCd, String kaiinNo){
		Integer cutSalHuNameSize = this.hmCommonLogic.getIntegerParam( null, null, "hmma01799.HistHuName.cutsize");
		List<SalesExpHistoryDto> salList = this.salesExpHistoryDao.selectSalesHistoryByKaiinNo(companyCd,officdCd,kaiinNo,cutSalHuNameSize,20);
		for(SalesExpHistoryDto sal : salList){
			sal.setSalesDetailsItems(this.salesDetailsDao.selectBySalesNo(sal.getCompanyCd(), sal.getOfficeCd(), sal.getSalTermId(), sal.getSalesNo()));
		}
		return salList;
	}
	
	/**
	 * カルテ更新
	 * @param companyCd
	 * @param kokyakuCd
	 * @param kyaKarte
	 * @return
	 */
	public Integer updateKyaKarte(Integer companyCd, Integer kokyakuCd, String kyaKarte,HansokuUserDto huDto){
		return this.kokyakuDao.updateKyaKarte(companyCd, kokyakuCd, kyaKarte, huDto.getHaUserId());
	}
	
}
