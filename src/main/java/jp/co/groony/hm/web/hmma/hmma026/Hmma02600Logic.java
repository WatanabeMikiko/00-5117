/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma026;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.dao.MarketingCouponDao;
import jp.co.groony.hm.dto.AutoMarketingDto;
import jp.co.groony.util.GrDate;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;



/**
 * 自動マーケティングTOP　ロジック
 * @author shirokawa
 *
 */
public class Hmma02600Logic extends Hmma026Logic {
	
	
	/**
	 * マーケティングクーポンマスタTBL DAO
	 */
	public MarketingCouponDao marketingCouponDao;
	
	/**
	 * 自動ーポン設定可否取得
	 */
	public boolean isMcCouponAuto(Integer companyCd,Integer tenpoGroupNo){
		return this.marketingCouponDao.selectMcCouponAutoByCoTnpNo(companyCd,tenpoGroupNo) != null;
	}
	
	/**
	 * 自動マーケティング設定
	 */
	public int setPosSystemManage(final Hmma02600Page page) throws Exception{
		
		//開始年月日と終了年月日の大小チェック
		if(page.psmAutoMarketingPFromForReg.compareTo(page.psmAutoMarketingPToForReg) > 0){
			throw new SRuntimeException("Wapp1261");
		}
	
		AutoMarketingDto amDto = new AutoMarketingDto();
		int cnt;
		
		//元データが存在しない場合は追加、存在する場合は更新。
		if(page.amDto == null){
			
			//データ設定
			amDto.setTenpoGroupNo(Integer.valueOf(page.schTenpoGroup));
			amDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
			amDto.setPsmAutoMarketingPFrom(page.psmAutoMarketingPFromForReg);
			amDto.setPsmAutoMarketingPTo(page.psmAutoMarketingPToForReg);
			amDto.setRegUser(page.getHansokuUserDto().getHaUserId());
			amDto.setRegDate(GrDate.getSysTimestamp());
			amDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
			amDto.setTimestamp(GrDate.getSysTimestamp());
			
			//追加
			cnt = this.autoMarketingDao.insert(amDto);
			FacesMessageUtil.addInfoMessage("Iapp1262");
			
		}else{
			
			//元データ
			amDto = page.amDto;
			
			//データ設定
			amDto.setPsmAutoMarketingPFrom(page.psmAutoMarketingPFromForReg);
			amDto.setPsmAutoMarketingPTo(page.psmAutoMarketingPToForReg);
			
			amDto.setUpdUser(page.getHansokuUserDto().getHaUserId());

			//更新
			try{
				cnt = this.autoMarketingDao.update(amDto);
				FacesMessageUtil.addInfoMessage("Iapp1262");
			}catch (NotSingleRowUpdatedRuntimeException e){
				//排他エラー
				throw new SRuntimeException("Wapp0001");
			}
		}
		
		return cnt;

	}
	
}
