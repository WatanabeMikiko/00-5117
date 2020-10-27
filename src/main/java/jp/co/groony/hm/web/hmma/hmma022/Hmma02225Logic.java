/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.util.List;

import jp.co.groony.hm.dao.CustomerPerJobDao;
import jp.co.groony.hm.dto.CustomerPerJobDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.util.GrDate;

/**
 * 必要人数の算出（設定） ロジック
 * @author shirokawa
 *
 */
public class Hmma02225Logic extends Hmma022Logic {
	
	/**
	 * 
	 */
	public CustomerPerJobDao customerPerJobDao;

	/**
	 * 職種別一人当たり客数マスタをselect
	 */
	public List<CustomerPerJobDto> selectCustomerPerJob(Integer companyCd,Integer officeCd){
		
		return this.customerPerJobDao.selectByCompanyCdOfficeCd(companyCd,officeCd);
	}

	/**
	 * 職種別一人当たり客数マスタの件数を取得
	 */
	public int selectCountCustomerPerJob(Integer companyCd,Integer officeCd){
		
		return this.customerPerJobDao.	selectCountByCompanyCdOfficeCd(companyCd,officeCd);
	}
	
	/**
	 * 職種別一人当たり客数マスタをselect（表示分）
	 * @param
	 * @return
	 */
	public List<CustomerPerJobDto> selectLimitCustomerPerJob(Integer companyCd, Integer officeCd, final Hmma02225Page page){
		return this.customerPerJobDao.selectLimitByCompanyCdOfficeCd(
				companyCd,
				officeCd,
				page.sortType02225,
				(page.dispCntFrom-1), 
				(page.dispCntTo-page.dispCntFrom+1));
	}	
	
	
	
	/**
	 * 職種別一人当たり客数マスタインサート
	 */
	public int insCustomerPerJob(
			final HansokuUserDto huDto,final Integer cpjDispOrder,final String cpjJobName,final Integer cpjLimit,final Integer officeCd){
		
		CustomerPerJobDto cpjDto = new CustomerPerJobDto();
		
		//データ設定
		cpjDto.setCompanyCd(huDto.getCompanyCd());
		cpjDto.setCpjDispOrder(cpjDispOrder);
		cpjDto.setCpjJobName(cpjJobName);
		cpjDto.setCpjLimit(cpjLimit);
		cpjDto.setOfficeCd(officeCd);
		
		cpjDto.setRegUser(huDto.getHaUserId());
		cpjDto.setRegDate(GrDate.getSysTimestamp());
		cpjDto.setUpdUser(huDto.getHaUserId());
		cpjDto.setTimestamp(GrDate.getSysTimestamp());
		
		int cnt = this.customerPerJobDao.insert(cpjDto);
		return cnt;
	}
	
	/**
	 * 職種別一人当たり客数の削除
	 */
	public int delCustomerPerJob(final CustomerPerJobDto cpjDto){

		//削除
		int cnt = this.customerPerJobDao.delete(cpjDto);

		return cnt;
	}
	
	/**
	 * 職種別一人当たり客数の更新
	 * @param customerPerJobDto
	 * @return
	 */
	public int updateCustomerPerJob(final CustomerPerJobDto cpjDto){
		
		int cnt = this.customerPerJobDao.update(cpjDto);
		
		return cnt;
	}
	
}
