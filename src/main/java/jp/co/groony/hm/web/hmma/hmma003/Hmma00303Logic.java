/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma003;


import java.sql.Timestamp;

import jp.co.groony.hm.dao.CompanyInfoMessageDao;
import jp.co.groony.hm.dao.KounyuServiceDao;
import jp.co.groony.hm.dto.CompanyInfoMessageDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;
import jp.co.groony.util.GrDate;

/**
 * 表示の設定
 * @author ikemoto
 *
 */
public class Hmma00303Logic extends HmmaLogic {

	
	/**
	 * 購入サービスDAO
	 */
	public KounyuServiceDao kounyuServiceDao;	

	/**
	 * 会社メッセージDAO
	 */
	public CompanyInfoMessageDao companyInfoMessageDao;

	/**
	 * メッセージ内容取得
	 * @param intCompanyCd
	 * @return
	 */
	public String getCimMessage(Integer intCompanyCd) {
		String strRet = "";
		
		CompanyInfoMessageDto dto = companyInfoMessageDao.selectById(intCompanyCd);
		if (dto != null) {
			strRet = dto.getCimMessage();
		}
		return strRet;
	}

	/**
	 * 登録更新処理
	 * @param haUserDto
	 * @param page
	 * @return
	 */
	public Integer updateCompanyInfoMessage(final HansokuUserDto haUserDto, Hmma00303Page page) {
		Integer intVar = 0;
		CompanyInfoMessageDto dto = companyInfoMessageDao.selectById(haUserDto.getCompanyCd());
		
		
		
		if (dto == null)
		{
			//新規登録
			dto = new CompanyInfoMessageDto();
			dto.setCompanyCd(haUserDto.getCompanyCd());
			dto.setCimMessage(page.cimMessage);
			dto.setRegDate(GrDate.getSysTimestamp());
			dto.setRegUser(haUserDto.getHaUserId());
			dto.setTimestamp(GrDate.getSysTimestamp());
			dto.setUpdUser(haUserDto.getHaUserId());
			intVar = this.companyInfoMessageDao.insert(dto);
		} else {
			
			String strRegUser = dto.getRegUser();
			Timestamp tspRegDate = dto.getRegDate();
			
			this.companyInfoMessageDao.delete(dto);
			dto = new CompanyInfoMessageDto();
			dto.setCompanyCd(haUserDto.getCompanyCd());
			dto.setCimMessage(page.cimMessage);
			dto.setRegDate(tspRegDate);
			dto.setRegUser(strRegUser);
			dto.setTimestamp(GrDate.getSysTimestamp());
			dto.setUpdUser(haUserDto.getHaUserId());

			intVar = this.companyInfoMessageDao.insert(dto);
		}
		
		return intVar;
	}
	
	/**
	 * グループウェアを契約しているか確認
	 * @param intCompanyCd
	 * @param strSrvGrpCd
	 * @return
	 */
	public boolean isBuyGroupWare(Integer intCompanyCd, String strSrvGrpCd) {
		boolean blnRet = false;
		Integer intVar = 0;
		
		intVar = this.kounyuServiceDao.selectCntByGetGroupWare(intCompanyCd, strSrvGrpCd);
		if (intVar > 0) {
			blnRet = true;
		}
		
		return blnRet;
	}
}
