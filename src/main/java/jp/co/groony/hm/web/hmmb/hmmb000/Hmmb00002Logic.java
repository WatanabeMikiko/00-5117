/**
 * 
 */
package jp.co.groony.hm.web.hmmb.hmmb000;


import javax.servlet.http.HttpServletRequest;

import jp.co.groony.hm.dao.HuMobileInfoDao;
import jp.co.groony.hm.dto.HuMobileInfoDto;
import jp.co.groony.hm.web.hmmb.HmmbLogic;
import jp.co.groony.util.GrDate;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * 簡単ログイン設定画面＞mobil
 * @author shimajiri
 *
 */
public class Hmmb00002Logic extends HmmbLogic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/	

	/**
	 * ログインユーザモバイル情報
	 * @author shimajiri
	 */
	public HuMobileInfoDao huMobileInfoDao;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 登録
	 * @author shimajiri
	 * @param page
	 */
	public void insMobNo(Hmmb00002Page page){
		
		// 同端末の旧簡易ログイン情報を削除する。
		this.delMobNo(page);

		String userAgent = this.getMobileSerialNo(page.request);
		HuMobileInfoDto dto = new HuMobileInfoDto();
		// DTOにセット
		dto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		dto.setHaUserId(page.getHansokuUserDto().getHaUserId());
		dto.setHmiMobileNo(userAgent);
		dto.setRegUser(page.getHansokuUserDto().getHaUserId());
		dto.setRegDate(GrDate.getSysTimestamp());
		dto.setUpdUser(page.getHansokuUserDto().getHaUserId());
		dto.setTimestamp(GrDate.getSysTimestamp());

		// 登録
		this.huMobileInfoDao.insert(dto);

	}
	
	/**
	 * 簡単ログイン設定登録あるなし判断
	 * @author shimajiri
	 * @param haUserId
	 * @param companyCd
	 * @return
	 */
	public boolean simpleLoginFlg(final HttpServletRequest request, final String haUserId,final Integer companyCd){
		
		// 端末番号取得
		String hmiMobileNo = this.getMobileSerialNo(request);

		// 簡単ログイン設定取得
		HuMobileInfoDto dto =
			this.huMobileInfoDao.selectByHaUserIdAndMobileNo( companyCd, haUserId, hmiMobileNo );
		// 
		if(dto != null){
			// 
			return false;
		}else{
			// 
			return true;
		}
	}
	/**
	 * 削除
	 * @author shimajiri
	 * @param page
	 */
	public void delMobNo(Hmmb00002Page page){

		// 端末番号取得
		String hmiMobileNo = this.getMobileSerialNo(page.request);
		try{
			// 削除
			this.huMobileInfoDao.deleteByHaUserIdOrMobileNo( 
					page.getHansokuUserDto().getCompanyCd(), 
					page.getHansokuUserDto().getHaUserId(), 
					hmiMobileNo );
		}catch(NotSingleRowUpdatedRuntimeException e){
			// 排他エラー
			throw new SRuntimeException("Wapp0001");
		}
	}

}
