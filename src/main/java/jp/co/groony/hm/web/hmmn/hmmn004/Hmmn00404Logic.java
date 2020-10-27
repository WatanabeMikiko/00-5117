/**
 * 
 */
package jp.co.groony.hm.web.hmmn.hmmn004;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CParamMastDao;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dto.CParamMastDto;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.web.hmmn.HmmnLogic;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * パラメータマスタ(会社単位)一覧
 * @author kakuta
 *
 */
public class Hmmn00404Logic extends HmmnLogic {
	
	/**
	 * パラメータマスタ(会社単位)DAO
	 */
	public CParamMastDao cParamMastDao;
	
	/**
	 * 会社マスタDAO
	 */
	public CompanyDao companyDao;
	
	/**
	 * 会社マスタDAO
	 */
	public OfficeExpDao officeExpDao;
	
	/**
	 * 会社情報取得
	 * @return
	 */
	public CompanyDto searchCompany(Integer companyCd){
		return this.companyDao.selectById(companyCd);
	}
	
	/**
	 * パラメータマスタ(会社単位)取得
	 * @return
	 */
	public String getParamValue(Integer companyCd, String paramCd){
		
		CParamMastDto dto = this.cParamMastDao.selectById(companyCd, paramCd);
		
		if(dto != null){
			return dto.getParamValue();
		}else{
			return "";
		}
	}
	
	/**
	 * 店舗情報取得
	 * @return
	 */
	public List<OfficeExpDto> selectOffice(Integer companyCd){

		List<OfficeExpDto> dto = this.officeExpDao.selectByCoCd(companyCd);
		
		if(dto != null){
			String linkMode = this.getParamValue(companyCd, HmConst.HMMA_REZEPT_LINK_MODE);
			String alertDisp = this.getParamValue(companyCd, HmConst.HMMA_REZEPT_LINK_ALERT);
			String loginId = this.getParamValue(companyCd, HmConst.HMMA_REZEPT_LINK_USER_NAME);
			String loginPassword = this.getParamValue(companyCd, HmConst.HMMA_REZEPT_LINK_USER_PASS);
			
			String[] OfficeListForLinkMode = linkMode.split("[, :;\\.]");
			String[] OfficeListForAlertDisp = alertDisp.split("[, :;\\.]");
			String[] OfficeListForLoginId = loginId.split("[, :;\\.]");
			String[] OfficeListForLoginPassword = loginPassword.split("[, :;\\.]");
			
			for(OfficeExpDto office : dto){
				// レセコン連携モードを使用する店舗か？
				for(String officeList: OfficeListForLinkMode){
					if(officeList.equals(office.getOfficeCd().toString())){
						office.setUseRezeptLink(true);
						break;
					}
				}
				
				// アラート表示を使用する店舗か？
				for(String officeList: OfficeListForAlertDisp){
					if(officeList.equals(office.getOfficeCd().toString())){
						office.setUseAlertDisp(true);
						break;
					}
				}
				
				// レセコン連携モードを使用する店舗の場合、ログインIDを取得する
				for(String officeList: OfficeListForLoginId){
					String[] keyValue = officeList.split("[\\|]");
					if(keyValue.length != 0 && keyValue[0].equals(office.getOfficeCd().toString())){
						office.setLoginId(keyValue[1]);
						break;
					}
				}
				
				// レセコン連携モードを使用する店舗の場合、ログインパスワードを取得する
				for(String officeList: OfficeListForLoginPassword){
					String[] keyValue = officeList.split("[\\|]");
					if(keyValue.length != 0 && keyValue[0].equals(office.getOfficeCd().toString())){
						office.setLoginPassword(keyValue[1]);
						break;
					}
				}
			}
		}
		
		return dto;
	}
	
	/**
	 * パラメータマスタ(会社単位)削除
	 * @param 会社コード
	 * @return 削除件数
	 */
	public int deleteCpmList(Integer companyCd) {

		int cnt = 0;
		
		try {
			cnt = this.cParamMastDao.deleteRezeptLink(companyCd);
		} catch (NotSingleRowUpdatedRuntimeException e) {
			// 排他エラー
			cnt = 0; // 初期化
			throw new SRuntimeException("Wapp0001");
		}

		return cnt;
	}

	/**
	 * パラメータマスタ(会社単位)登録
	 * @param パラメータマスタ(会社単位)
	 * @return 
	 */
	public int doInsert(final CParamMastDto cpmDto){

		int cnt = 0;

		//挿入
		try{
			cnt = this.cParamMastDao.insert(cpmDto);
		}catch (NotSingleRowUpdatedRuntimeException e){
			//排他エラー
			throw new SRuntimeException("Wapp0001");
		}

		return cnt;
	}

}
