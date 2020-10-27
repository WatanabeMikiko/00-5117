/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dao.ConsumptionTaxRateDao;
import jp.co.groony.hm.dto.ConsumptionTaxRateDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.util.GrDate;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * 消費税率メンテナンス　ロジック
 * @author T.Anzawa
 *
 */
public class Hmma09040Logic extends Hmma090Logic {

	/**
	 * 消費税率DAO
	 */
	public ConsumptionTaxRateDao ctrDao;

	/**
	 * 消費税率（会社単位）リスト取得
	 */
	public List<ConsumptionTaxRateDto> selConsumptionTaxRateByCompanyCd(final Integer companyCd){

		return this.ctrDao.selectByCompanyCd(companyCd);
	}

	/**
	 * 消費税率インサート
	 */
	public int insConsumptionTaxRate(final Hmma09040Page page){

		ConsumptionTaxRateDto ctrDto = new ConsumptionTaxRateDto();

		//チェック用
		Timestamp ctrStartDate = page.ctrStartDateForIns;
		Timestamp ctrEndData = page.ctrEndDateForIns;

		//終了年月日が未入力の場合9999/12/31を設定
		if(ctrEndData == null){
			ctrEndData = GrDate.strToTimestamp( "9999/12/31 23:59:59", "yyyy/MM/dd hh:mm:ss" );
		}

		//開始年月日と終了年月日の大小チェック
		if(ctrStartDate.compareTo(ctrEndData) > 0){
			throw new SRuntimeException("Wapp1904");
		}

		//開始年月日と終了年月日が重複していないかチェック
		List<ConsumptionTaxRateDto> ctrItems = selConsumptionTaxRateByCompanyCd(page.getHansokuUserDto().getCompanyCd());
		for(int ctrIndex = 0 ; ctrIndex < ctrItems.size() ; ctrIndex++){

			//参照した終了年月日が未入力の場合9999/12/31を設定
			if(ctrItems.get(ctrIndex).getCtrEndDate() == null){
				ctrItems.get(ctrIndex).setCtrEndDate(GrDate.strToTimestamp( "9999/12/31 23:59:59", "yyyy/MM/dd hh:mm:ss" ));
			}

			//追加用開始年月日 <= 参照終了年月日 && 追加用終了年月日 >= 参照開始年月日　の時エラー
			if((ctrStartDate.compareTo(ctrItems.get(ctrIndex).getCtrEndDate()) <= 0) && (ctrEndData.compareTo(ctrItems.get(ctrIndex).getCtrStartDate()) >= 0)){
				throw new SRuntimeException("Wapp1905");
			}
		}

		//データ設定
		ctrDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		ctrDto.setCtrStartDate(ctrStartDate);
		ctrDto.setCtrEndDate(ctrEndData);
		ctrDto.setCtrRate(page.ctrRateForIns);
		ctrDto.setRegUser(page.getHansokuUserDto().getHaUserId());
		ctrDto.setRegDate(GrDate.getSysTimestamp());
		ctrDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
		ctrDto.setTimestamp(GrDate.getSysTimestamp());

		int cnt = this.ctrDao.insert(ctrDto);

		return cnt;
	}

	/**
	 * 消費税率更新
	 */
	public int updConsumptionTaxRate(final ConsumptionTaxRateDto ctrDto, final HansokuUserDto huDto ){

		//データ設定
		ctrDto.setUpdUser(huDto.getHaUserId());

		int updcnt = 0;

		//更新
		try{
			updcnt = this.ctrDao.update(ctrDto);
		}catch (NotSingleRowUpdatedRuntimeException e){
			//排他エラー
			throw new SRuntimeException("Wapp0001");
		}

		return updcnt;
	}

	/**
	 * 消費税率の削除
	 */
	public int delConsumptionTaxRate(final ConsumptionTaxRateDto ctrDto){

		//削除
		int delcnt = this.ctrDao.delete(ctrDto);

		return delcnt;
	}

}
