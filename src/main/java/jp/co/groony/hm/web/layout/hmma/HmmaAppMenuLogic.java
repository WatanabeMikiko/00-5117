/**
 *
 */
package jp.co.groony.hm.web.layout.hmma;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.RoleItemMappingDao;
import jp.co.groony.hm.dao.RolePageMappingDao;
import jp.co.groony.hm.dao.UserServicePartDao;
import jp.co.groony.hm.dao.UserSrvGroupDao;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.RolePageMappingDto;
import jp.co.groony.hm.dto.UserServicePartDto;
import jp.co.groony.hm.dto.UserSrvGroupDto;
import jp.co.groony.hm.web.layout.UserServiceExpDao;
import jp.co.groony.hm.web.layout.UserServiceExpDto;

/**
 * HMMA アプリメニューロジック
 *
 * @author T.Anzawa
 *
 */
public class HmmaAppMenuLogic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * ユーザサービス拡張DAO
	 */
	public UserServiceExpDao userServiceExpDao;

	/**
	 * ユーザサービス拡張DAO
	 */
	public UserSrvGroupDao userSrvGroupDao;

	/**
	 * ユーザサービス権限DAO
	 */
	public UserServicePartDao userServicePartDao;

	/**
	 * ユーザサービス権限DAO
	 */
	public RolePageMappingDao rolePageMappingDao;

	/**
	 * 画面項目-権限マッピングTBL DAO
	 */
	public RoleItemMappingDao roleItemMappingDao;

	/**
	 * 汎用マスタ
	 */
	public HanyouMastDao hanyouMastDao;

	/**
	 * 店舗
	 */
	public OfficeDao officeDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * ユーザサービスグループの表示順序指定でユーザサービスリストを取得する
	 */
	public List<UserServiceExpDto> selectByUsgDispOrder(String HUserId, Integer companyCd, Integer usgDspOrder){

		//指定された順序のグループを取得
		UserSrvGroupDto dto = userSrvGroupDao.selectByHUserIdOffset(HUserId, companyCd, usgDspOrder-1);
		if (dto == null) {
			return new ArrayList<UserServiceExpDto>();
		}
		return this.userServiceExpDao.selectByUsgDispOrder(HUserId, companyCd, dto.getSrvGrpCd());
	}

//	/**
//	 * ユーザサービスリストを取得する
//	 * ＃全グループを検索対象とし、表示順序により取得
//	 * @author ootsubo
//	 */
//	public List<UserServiceExpDto> selectByDispOrder( final String haUserId, final Integer companyCd, final Integer targetLimit,  final Integer fromIndex, final Integer cnt ){
//
//		return this.userServiceExpDao.selectByDispOrder( haUserId, companyCd, targetLimit, fromIndex, cnt );
//	}
	/**
	 * ユーザサービスリストを取得する
	 * ＃全グループを検索対象とし、表示順序により取得
	 * @author ootsubo
	 */
	public List<UserServiceExpDto> selectByDispOrder( final String haUserId, final Integer companyCd, final String srvGrpCd, final Integer targetLimitFrom, final Integer targetLimitTo ){

		return this.userServiceExpDao.selectByDispOrder( haUserId, companyCd, srvGrpCd, targetLimitFrom, targetLimitTo );
	}

	/**
	 * 権限を持つ機能を返す
	 *
	 * @param haUserId
	 * @param companyCd
	 * @param serviceCd
	 * @param pageId
	 * @return
	 */
	public List<UserServicePartDto> getServicePages( String haUserId, Integer companyCd, String serviceCd, String pageId ) {

		return this.userServicePartDao.selectByServicePage(haUserId, companyCd, serviceCd, pageId );
	}

	/**
	 * サービスのうち権限を持つ画面を返す
	 *
	 * @param haUserId
	 * @param companyCd
	 * @param serviceCd
	 * @param pageId
	 * @return
	 */
	public RolePageMappingDto getServicePage( String haUserId, Integer companyCd, String serviceCd ) {

		return this.rolePageMappingDao.selectDefaultUserPageSv(haUserId, companyCd, serviceCd );

	}

	/**
	 * メニュー画像ファイル名取得
	 * @return
	 */
	public String selectSrvMenuImg( final String pageId ) {

		return this.roleItemMappingDao.selectSrvMenuImgByPageId( pageId );
	}

	/**
	 * ページIDによるサービス情報取得
	 * @return
	 */
	public UserServiceExpDto selectSrvMenuInfoByPageId( final String pageId, final Integer companyCd, final String haUserId ) {

		return this.roleItemMappingDao.selectSrvMenuInfoByPageId( pageId, companyCd, haUserId );
	}

	/**
	 * ECサイトの契約有無
	 * @param companyCd
	 * @return
	 */
	public boolean isEcSiteAble(Integer companyCd) {
		HanyouMastDto hanyouMastDto = hanyouMastDao.selectById(HmConst.HCD_EC_SERVICE_KEIYAKU, companyCd.toString());
		if (hanyouMastDto != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * ユーザの所属店舗
	 *
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @return
	 */
	public List<OfficeDto> getUserOffice(int companyCd, int tenpoGroupNo) {

		return officeDao.selectByTenpoGroupNo(companyCd, tenpoGroupNo);
	}

	/**
	 * サービスのうち権限を持つ画面を返す
	 *
	 * @param haUserId
	 * @param companyCd
	 * @param serviceCd
	 * @param pageId
	 * @return
	 */
	public RolePageMappingDto getNotServicePage(String haUserId, Integer companyCd, String serviceCd, String pageId ) {

		return this.rolePageMappingDao.selectNotServicePage(haUserId, companyCd, serviceCd, pageId );

	}
}
