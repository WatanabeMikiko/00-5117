/**
 * 
 */
package jp.co.groony.hm.web.hmmb.hmmb000;


import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.MailProAppDao;
import jp.co.groony.hm.dao.MailProFolderDao;
import jp.co.groony.hm.dao.MpaUserDao;
import jp.co.groony.hm.dao.TodoInfoDao;
import jp.co.groony.hm.dao.UserSrvGroupDao;
import jp.co.groony.hm.dto.MpaUserDto;
import jp.co.groony.hm.dto.TodoInfoDto;
import jp.co.groony.hm.web.hmma.hmma016.MailDataDao;
import jp.co.groony.hm.web.hmma.hmma016.MailDataDto;
import jp.co.groony.hm.web.hmmb.HmmbLogic;
import jp.co.groony.util.GrDate;

/**
 * HMMBメニュー画面
 * @author shimajiri
 *
 */
public class Hmmb00001Logic extends HmmbLogic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/	
	/**
	 * ToDo情報DAO
	 */
	public TodoInfoDao todoInfoDao;
	/**
	 * ユーザ個別使用サービスグループDao
	 */
	public UserSrvGroupDao userSrvGroupDao;
	/**
	 * ユーザサービス拡張Dao(モバイル用)
	 */
	public UserServiceMenyuDao userServiceMenyuDao;
	/**
	 * 販促ユーザDao
	 */
	public HansokuUserDao hansokuUserDao;
	
	/**
	 * ジョイントメールアプリテーブル Dao
	 * @author shimajiri;2010/09/01
	 */
	public MailDataDao mailDataDao;
	/**
	 * ジョイントメールフォルダ Dao
	 * @author shimajiri2010/09/01
	 */
	public MailProFolderDao mailProFolderDao;
	/**
	 * 
	 * @author shimajiri;2010/09/01
	 */
	public MailProAppDao mailProAppDao;
	
	/**
	 * 
	 * @author shimajiri;2010/09/07
	 */
	public MpaUserDao mpaUserDao;
	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 
	 * @author shimajiri
	 * @param page
	 * @return
	 */
	public List<TodoInfoDto> getTodoList(Hmmb00001Page page){
		List<TodoInfoDto> list = new ArrayList<TodoInfoDto>();
		list = 
			this.todoInfoDao.selectByHaUserMob(
					page.getHansokuUserDto().getCompanyCd(),
					page.getHansokuUserDto().getHaUserId(),
					GrDate.getSysDateTimeStr("yyyy/MM/dd"));
		return list;
	}
	/**
	 * 
	 * @author shimajiri;2010/09/01
	 * @param companyCd
	 * @param mpaNo
	 * @param selMpfNo
	 * @return
	 */
	public List<MailDataDto> getNewMailList(Integer companyCd,String haUserId){
		Integer mpaNo = 0;
		
		MpaUserDto mpaUserDto = this.mpaUserDao.selectByCoCdAndHuId(companyCd, haUserId).get(0);
		
		mpaNo = mpaUserDto.getMpaNo();
		
		Integer mpfNo = 
			this.mailProFolderDao.selectByMpfName(companyCd, mpaNo, HmConst.MP_STD_FOLDER_REC);
		
		return
		this.mailDataDao.selectRmdByInputCond(companyCd, mpaNo, mpfNo,
				null, null, null, null,null, null, HmConst.SORT_MP_DATE_DESC, 0, 3);
	}
}
