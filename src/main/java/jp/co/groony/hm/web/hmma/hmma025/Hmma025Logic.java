/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma025;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.TenpoGroupDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;

/**
 * RFM分析TOP ロジック
 * @author shirokawa
 *
 */
public class Hmma025Logic extends HmmaLogic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 販売促進ユーザDAO
	 */
	public HansokuUserDao hansokuUserDao;

	/**
	 * 店舗グループ用Dao
	 */
	public TenpoGroupDao tenpoGroupDao;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * 顧客担当リスト取得
	 */
	public List<FormListDto> getTantouLis( Integer companyCd, Integer officeCd){

		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		//販促ユーザ取得
//		List<HansokuUserDto> haUserLis = this.hansokuUserDao.selectByCompanyCd( companyCd, roleKbn);
		List<HansokuUserDto> haUserLis = this.hansokuUserDao.selectByOfficeCdSort( companyCd, officeCd);
		for(HansokuUserDto haUdto : (List<HansokuUserDto>) haUserLis) {
			TenpoGroupDto tenpoGroupDto = tenpoGroupDao.selectById(haUdto.getTenpoGroupNo());
			if(tenpoGroupDto != null && tenpoGroupDto.getOyaTenpoGroupNo() == null) {
				final FormListDto fldto = new FormListDto(haUdto.getHaUserName(), haUdto.getHaUserId());
				formList.add(fldto);
			}
		}
		return formList;
	}

	/**
	 * 顧客担当名取得
	 */
	public String getTantouName(Integer companyCd,String haUserId){
		return this.hansokuUserDao.selectById(companyCd, haUserId).getHaUserName();
	}

}
