/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma003;


import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.KounyuServiceDao;
import jp.co.groony.hm.dao.MailProAppDao;
import jp.co.groony.hm.dao.MailProFolderDao;
import jp.co.groony.hm.dao.MpaUserDao;
import jp.co.groony.hm.dao.RolePageMappingDao;
import jp.co.groony.hm.dao.ServiceDao;
import jp.co.groony.hm.dao.UserServiceDao;
import jp.co.groony.hm.dao.UserSrvGroupDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.dto.KounyuServiceDto;
import jp.co.groony.hm.dto.MailProFolderDto;
import jp.co.groony.hm.dto.RolePageMappingDto;
import jp.co.groony.hm.dto.ServiceDto;
import jp.co.groony.hm.dto.UserServiceDto;
import jp.co.groony.hm.dto.UserSrvGroupDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;
import jp.co.groony.hm.web.layout.UserServiceExpDto;
import jp.co.groony.util.GrStr;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * 表示の設定
 * @author ikemoto
 *
 */
public class Hmma00300Logic extends HmmaLogic {

	/**
	 * 汎用マスタテーブル共通DAO
	 */
	public HanyouMastDao hanyouMastDao;

	/**
	 * ユーザ個別サービスグループテーブル共通DAO
	 */
	public UserSrvGroupDao userSrvGroupDao;

	/**
	 * ログインユーザ使用可能サービスDAO
	 */
	public ServiceDao serviceDao;

	/**
	 * ログインユーザ使用可能サービスDAO
	 */
	public UserServiceDao userServiceDao;

	/**
	 * 使用可能サービスに紐づく初期画面DAO
	 */
	public RolePageMappingDao rolePageMappingDao;

	/**
	 * ジョイントメールアプリケーションDAO
	 */
	public MailProAppDao mailProAppDao;

	/**
	 * ジョイントメールフォルダDAO
	 */
	public MailProFolderDao mailProFolderDao;

	/**
	 * ジョイントメールアプリケーション参照権限DAO
	 */
	public MpaUserDao mpaUserDao;

	/**
	 * ユーザテーブルDAO
	 */
	public HansokuUserDao hansokuUserDao;

	/**
	 * 購入サービスDAO
	 */
	public KounyuServiceDao kounyuServiceDao;


	/**
	 * ユーザ情報の取得
	 *
	 * @param companyCd
	 * @param hUserId
	 * @return
	 */
	public HansokuUserDto getUserInfo(Integer companyCd, String hUserId) {
		return hansokuUserDao.selectById(companyCd, hUserId);
	}

	/**
	 * ユーザ使用可能サービスの取得
	 * @param companyCd
	 * @param hUserId
	 * @return
	 */
	public List<UserSrvGroupDto> getUerServiceGropList(Integer companyCd, String hUserId) {

		//ユーザ使用可能グループ
		List<UserSrvGroupDto> groupList = userSrvGroupDao.selectHoldSrvByHUserId(hUserId, companyCd);

        for(UserSrvGroupDto grpDto : (List<UserSrvGroupDto>) groupList)
        {
        	grpDto.setUserServiceItems(
        			this.getUserServiceList(companyCd, hUserId, grpDto.getSrvGrpCd()));
        }
		return groupList;
	}

	/**
	 * グループのアプリケーション取得
	 * @param companyCd
	 * @param hUserId
	 * @param srvGrpCd
	 */
	private List<UserServiceDto> getUserServiceList(Integer companyCd, String hUserId, String srvGrpCd) {

		return userServiceDao.selectUserService(hUserId, companyCd, srvGrpCd);

	}

	/**
	 * 最初に表示するアプリのリスト
	 * @param companyCd
	 * @param hUserId
	 */
	public List<FormListDto> getInitServiceList(Integer companyCd, String hUserId) {

		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		final List<ServiceDto> srvList = serviceDao.selectInitService(hUserId, companyCd);

		//表示アプリ除外リスト
		final List<FormListDto> removeServiceCdList = this.hmCommonLogic.getFormList(null, HmConst.HCD_REMOVE_SERVICE_CD);

        for(ServiceDto srvDto : (List<ServiceDto>) srvList)
        {
        	boolean addflg = true;
            for(FormListDto removeServiceCdDto : (List<FormListDto>) removeServiceCdList) {
            	if ( removeServiceCdDto.getValue().equals( srvDto.getServiceCd() ) ) {
            		addflg = false;
            		break;
            	}
            }
            if (addflg) {
	    		final FormListDto fldto = new FormListDto(srvDto.getServiceName(), srvDto.getServiceCd());
	    		formList.add(fldto);
            }
        }

		return formList;

	}

	/**
	 * 最初に表示する画面のリスト
	 * @param companyCd
	 * @param hUserId
	 * @param serviceCd
	 */
	public List<FormListDto> getInitPageList(Integer companyCd, String hUserId, String serviceCd) {

		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();
		//ジョイントメールならば
		if (HmConst.SERVICE_CD_PRO.equals(serviceCd)) {
            //各アプリのフォルダ
    		final List<MailProFolderDto> mfList = mailProFolderDao.selectByCompany(companyCd, hUserId);
            for(MailProFolderDto mfDto : (List<MailProFolderDto>) mfList)
            {
        		final FormListDto fldto = new FormListDto(mfDto.getMpaName() + "-" + mfDto.getMpfName(),
        				mfDto.getMpaNo().toString() + "-" + mfDto.getMpfNo().toString());
        		formList.add(fldto);
            }
		} else {
    		final List<RolePageMappingDto> pageList = rolePageMappingDao.selectUserService(hUserId, companyCd, serviceCd);


    		//POSの契約が無く、メルマガが対象
    		boolean posNotUseServiceMailMag = false;
    		if (!this.isPosUse(companyCd) && HmConst.SERVICE_CAT_CD_MM.equals(serviceCd)) {
    			posNotUseServiceMailMag = true;
    		}
            for(RolePageMappingDto pageDto : (List<RolePageMappingDto>) pageList)
            {
            	//POSの契約が無ければ、ステップメールを無効
            	if (!(posNotUseServiceMailMag && "hmma_hmma005_hmma00557".equals(pageDto.getPageId()))) {
            		final FormListDto fldto = new FormListDto(pageDto.getRmPageName(), pageDto.getPageId());
            		formList.add(fldto);
            	}
            }
		}

		return formList;

	}

	/**
	 * 顧客VIEW区分リストの取得
	 * @param companyCd
	 * @param hUserId
	 * @return
	 */
	public List<FormListDto> getkokyakuKbnList(Integer companyCd, String hUserId) {

		List<FormListDto> kokyakuKbnList = this.hmCommonLogic.getFormList(null, HmConst.HCD_INIT_KOKYAKU_VIEW);

		List<FormListDto> userSrvList =  this.getInitServiceList(companyCd, hUserId);

		List<FormListDto> retList = new ArrayList<FormListDto>();

		//基本情報
		retList.add(kokyakuKbnList.get(0));
		//権限がない顧客VIEW区分をリストから削除する。
        for(FormListDto kokyakuKbnDto : (List<FormListDto>) kokyakuKbnList)
        {
            for(FormListDto userSrvDto : (List<FormListDto>) userSrvList)
            {
            	if (kokyakuKbnDto.getValue().equals(userSrvDto.getValue())) {
            		retList.add(userSrvDto);
            		break;
            	}
            }
        }

		return retList;
	}

	/**
	 * 表示の設定変更
	 * @param  ページクラス
	 * @return 更新データ件数
	 */
	public int doUpdate(final Hmma00300Page page){

		int cnt = 0;	//登録結果件数

		//引数のチェック
		if(null == page) return cnt;

		//最初に表示されるアプリケーションが選択されていなければエラー
		if (GrStr.isBlank(page.initPartId)) {
   			throw new SRuntimeException("Eapp1032");
		}

        //[販売促進アプリユーザ]テーブルを更新する。
    	HansokuUserDto userDto = page.userInfoDto;
    	try{

    		// 表示メニュー設定
    		this.updateAppMenuInfo( page );

    		//最初に表示するアプリ
    		userDto.setInitServiceCd(page.initServiceCd);
    		//最初に表示する画面
    		//ジョイントメールの場合
    		if (HmConst.SERVICE_CD_PRO.equals(page.initServiceCd)) {
    			userDto.setInitPartId("hmma_hmma016_hmma01600");
    			int hIdx = page.initPartId.indexOf("-");
    			if (hIdx > 0) {
    				userDto.setInitMailApp(new Integer(page.initPartId.substring(0, hIdx)));
    				userDto.setInitMailFolder(new Integer(page.initPartId.substring(hIdx+1, page.initPartId.length())));
    			}
    		} else {
        		//最初に表示する画面
        		userDto.setInitPartId(page.initPartId);
    		}

    		//顧客情報で最初に表示する情報
    		userDto.setInitKokyakuYoutoKbn(page.initKokyakuYoutoKbn);
    		//ジョイントメール最初に表示するアプリ
    		//ジョイントメール最初に表示するフォルダ

        	// ToDoに関する情報更新
        	BigDecimal alertTime = null;
    		if( true == GrStr.isNumeric( page.alertTime ) ) {
    			alertTime = new BigDecimal( page.alertTime );
    		}
        	userDto.setHaTodoTakeOverKbn( page.takeoverKbn );
        	userDto.setHaTodoAlertTime( alertTime );

    		//更新ユーザ
    		userDto.setUpdUser(userDto.getHaUserId());
    		hansokuUserDao.update(userDto);
    	}catch (NotSingleRowUpdatedRuntimeException e){
    		//排他エラー
    		throw new SRuntimeException("Wapp0001");
    	}

    	//ユーザセッション情報の更新
    	page.getHansokuUserDto().setInitServiceCd(userDto.getInitServiceCd());
    	page.getHansokuUserDto().setInitPartId(userDto.getInitPartId());
    	page.getHansokuUserDto().setInitMailApp(userDto.getInitMailApp());
    	page.getHansokuUserDto().setInitMailFolder(userDto.getInitMailFolder());
    	page.getHansokuUserDto().setInitKokyakuYoutoKbn(userDto.getInitKokyakuYoutoKbn());
    	page.getHansokuUserDto().setHaTodoTakeOverKbn( userDto.getHaTodoTakeOverKbn()  );
		page.getHansokuUserDto().setHaTodoAlertTime( userDto.getHaTodoAlertTime()  );

		return cnt;
	}

	/**
	 * 表示メニュー設定
	 * @param page
	 */
	private void updateAppMenuInfo( final Hmma00300Page page ) {

		// デフォルト表示メニュー設定
		List<UserServiceExpDto> userServiceExpList = new ArrayList<UserServiceExpDto>();
		userServiceExpList.addAll( page.defaultAppMenuItems );
		userServiceExpList.addAll( page.etcAppMenuItems );
		if( null != page.defaultAppMenuOrder ) {
			String[] defApps = page.defaultAppMenuOrder.split(",");
			if( 5 < defApps.length  ) {
				page.defaultAppMenuOrder = "";
				page.etcAppMenuOrder = "";
				throw new SRuntimeException("Wapp1033");
			}
			int dispOrder = 1;
			for( String serviceCd : defApps ) {
				for( UserServiceExpDto userServiceExpDto : userServiceExpList ) {
					if( true == serviceCd.equals( userServiceExpDto.getServiceCd() ) ) {
						userServiceExpDto.setUsDispOrder( dispOrder );
						userServiceExpDto.setTimestamp( userServiceExpDto.getTimestampSave() );
						this.userServiceDao.update( userServiceExpDto );
						dispOrder++;
						break;
					}
				}
			}
		}
		// その他表示メニュー設定
		if( null != page.etcAppMenuOrder ) {
			String[] etcApps = page.etcAppMenuOrder.split(",");
			int dispOrder = 6;
			for( String serviceCd : etcApps ) {
				for( UserServiceExpDto userServiceExpDto : userServiceExpList ) {
					if( true == serviceCd.equals( userServiceExpDto.getServiceCd() ) ) {
						userServiceExpDto.setUsDispOrder( dispOrder );
						userServiceExpDto.setTimestamp( userServiceExpDto.getTimestampSave() );
						this.userServiceDao.update( userServiceExpDto );
						dispOrder++;
						break;
					}
				}
			}
		}
	}

	/**
	 * 引数で渡されたserviceCdのアプリが契約されているかどうか判断
	 * @return
	 */
	public boolean isJmKeiyaku( final Integer companyCd, final String serviceCd ) {

		KounyuServiceDto kounyuServiceDto =
			this.kounyuServiceDao.selectById(companyCd, serviceCd);

		if( null == kounyuServiceDto ) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * ジョイントメール一覧画面にて最初に参照する設定項目タブリスト取得
	 * @param hanyouCd　：汎用コード（必須）
	 * @return フォーム用リスト
	 */
	public List<FormListDto> getFormList(final String hanyouCd, final HansokuUserDto hansokuUserDto) {

		if(GrStr.isBlank(hanyouCd)){
			return null;
		}

		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		//汎用マスタ取得
		final List<HanyouMastDto> hanList = this.hanyouMastDao.selectByHanyouCd(hanyouCd);

        for(HanyouMastDto hmdto : (List<HanyouMastDto>) hanList) {

        	if( true == HmConst.USER_ROLE_NORMAL.equals( hansokuUserDto.getRoleKbn() )
        			&& true == HmConst.MAIL_SETTING_KBN_ADMIN.equals( hmdto.getItemCd() ) ) {
        		continue;
        	}

    		final FormListDto fldto = new FormListDto(hmdto.getItemName(), hmdto.getItemCd());
    		formList.add(fldto);
        }

		return formList;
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

	/**
	 * POSを契約しているか判別
	 * @param companyCd
	 * @return
	 */
	public boolean isPosUse(Integer companyCd) {
		Integer intResult = kounyuServiceDao.selectCntByGetPos(companyCd);
		if (intResult > 0) {
			return true;
		} else {
			return false;
		}
	}
}
