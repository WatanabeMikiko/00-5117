/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma001;

import java.io.IOException;
import java.util.List;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.dto.ServiceDto;
import jp.co.groony.hm.dto.ServiceFuncMapDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.dto.UserServiceDto;
import jp.co.groony.hm.dto.UserServicePartDto;
import jp.co.groony.hm.dto.UserSrvGroupDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;


/**
 * ユーザ一覧
 * @author ootsubo
 *
 */
public class Hmma00100Logic extends Hmma001Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 汎用マスタテーブルDAO
	 */
	public HanyouMastDao hanyouMastDao;

	/**
	 * 顧客テーブルDAO
	 */
	public KokyakuDao kokyakuDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 新規ユーザ登録の許可
	 */
	public boolean validateUserInsert( final Integer companyCd ) {

		// ユーザの登録上限数
		int comAppCnt = this.getComAppCnt( companyCd );

		// 現在登録されているユーザ数
		int haUserCnt = this.getHaUserCnt( companyCd );

		// 契約アカウント数以上ユーザが登録されることはないが、念のため a <= b
		if( comAppCnt <= haUserCnt ) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * ユーザの登録上限数取得
	 * @param companyCd
	 * @return
	 */
	public int getComAppCnt( final Integer companyCd ) {

		CompanyDto comDto =
			this.companyDao.selectById( companyCd );
		if( null != comDto ) {
			if( null != comDto.getCoAppAccunt() ) {
				return	comDto.getCoAppAccunt() >= 10 ?	comDto.getCoAppAccunt() : this.getAppAccunt( comDto.getCoAppAccunt() );
			}
		}

		return 0;
	}

	/**
	 * 現在登録されているユーザ数取得
	 * @return
	 */
	public int getHaUserCnt( final Integer companyCd ) {

		return this.hansokuUserDao.selectCntByCompanyCd(companyCd, null, null, null, null, null, null);
	}

	/**
	 * 汎用マスタからアプリケーション利用アカウント数を取得
	 * @param appAccunt
	 * @return
	 */
	private int getAppAccunt( final Integer appAccunt ) {

		HanyouMastDto hmDto =
			this.hanyouMastDao.selectById(HmConst.HCD_APP_ACCUNT, String.valueOf(appAccunt));

		if( null != hmDto ) {
			if( HmConst.APP_ACCUNT_KBN_3.equals( hmDto.getItemCd() ) ) {
				return HmConst.APP_ACCUNT_LIMIT3;
			} else if( HmConst.APP_ACCUNT_KBN_6.equals( hmDto.getItemCd() ) ) {
				return HmConst.APP_ACCUNT_LIMIT6;
			} else if( HmConst.APP_ACCUNT_KBN_9.equals( hmDto.getItemCd() ) ) {
				return HmConst.APP_ACCUNT_LIMIT9;
			}
		}

		return appAccunt == null ? 0 : appAccunt;
	}

	/**
	 * ユーザ全件数取得
	 * @return
	 */
	public int selectHaUserAllCnt(final Hmma00100Page page, final Integer haUserGrpCd) {

		return this.hansokuUserDao.selectCntByCompanyCd(
				page.getHansokuUserDto().getCompanyCd(),
				// 2018/5/22 検索条件変更
				// page.haUserNameSearch,
				convHansokuUser(page.haUserNameSearch),
				haUserGrpCd,
				page.roleKbnSearch,
				page.tenpoGroupNoSearch, page.rinxFeedRenpoGroupNoSearch, page.executiveFlgSearch);
	}

	/**
	 * ユーザ一覧取得
	 * @param
	 * @return
	 */
	public List<HansokuUserDto> selectHaUser(final Hmma00100Page page, final Integer haUserGrpCd) {

		return this.hansokuUserDao.selectOnCompany(
				page.getHansokuUserDto().getCompanyCd(),
				// 2018/5/22 検索条件変更
				// page.haUserNameSearch,
				convHansokuUser(page.haUserNameSearch),
				haUserGrpCd,
				page.roleKbnSearch,
				page.tenpoGroupNoSearch,
				page.sortType00100,
				(page.dispCntFrom-1),
				(page.dispCntTo-page.dispCntFrom+1),
				null, page.rinxFeedRenpoGroupNoSearch, page.executiveFlgSearch);
	}

	/**
	 * ユーザ削除
	 * @param
	 * @return 削除件数
	 */
	public int doDelete( final HansokuUserDto haUserDto ) throws IOException {

		int tantouCnt =
			this.kokyakuDao.selCntByKyaTantouCd( haUserDto.getCompanyCd(), haUserDto.getHaUserId() );
		if( 0 < tantouCnt ) {
			Object[] args = { haUserDto.getHaUserName() };
			throw new SRuntimeException( "Wapp1011", args );
		}

		int cnt = 0;
		try {
//			// ユーザ個別サービス権限削除 [user_service]への外部参照(カスケード)により自動で削除
//			this.userServicePartDao.deleteByUserIdCompnayCd( haUserDto.getHaUserId(), haUserDto.getCompanyCd() );

			// ユーザ個別サービス削除
			this.userServiceDao.deleteByMultiple( haUserDto.getHaUserId(), haUserDto.getCompanyCd(), null );

			// ユーザ個別サービスグループ削除
			this.userSrvGroupDao.deleteByUserIdCompnayCd( haUserDto.getHaUserId(), haUserDto.getCompanyCd() );

			// パラメータマスタ(ユーザ別)削除
			this.uParamMastDao.deleteByUserIdCompnayCd( haUserDto.getHaUserId(), haUserDto.getCompanyCd() );

			// 販促ユーザ削除
			cnt = this.hansokuUserDao.delete( haUserDto );

			// ユーザフォルダ削除
			this.delHaUserFolder( haUserDto );

		} catch ( NotSingleRowUpdatedRuntimeException e ) {

			//排他エラー
			throw new SRuntimeException("Wapp0001");
		}

		return cnt;
	}

	/**
	 * 責任者更新
	 * @return
	 */
	public int updateAdministrator( final Hmma00100Page page, final HansokuUserDto haUserDto ) {

		int cnt = 0;

		try {
			// 現在の責任者を管理者として更新
			this.hansokuUserDao.updateAdminUserFlg(
					haUserDto.getCompanyCd(),
					true,
					false );

			// 対象者を責任者として更新
			haUserDto.setHaAdminUserFlg( true );
			// 責任者はユーザグループをはずす
			haUserDto.setHaUserGrpCd( null );
			cnt = this.hansokuUserDao.update( haUserDto );

			// ログイン者自身の情報が更新された場合
			if( true == page.getHansokuUserDto().isHaAdminUserFlg() ) {
				page.getHansokuUserDto().setHaAdminUserFlg( false );
			} else if( true == page.getHansokuUserDto().getHaUserId().equals( haUserDto.getHaUserId() ) ) {
				page.getHansokuUserDto().setHaAdminUserFlg( true );
			}

		} catch ( NotSingleRowUpdatedRuntimeException e ) {

			//排他エラー
			throw new SRuntimeException("Wapp0001");
		}

		return cnt;
	}

	/**
	 * 責任者に全ての権限付与
	 * @param page
	 * @param haUserDto
	 * @return
	 */
	public void updateHaUserAboutFuncAll(Hmma00100Page page, HansokuUserDto haUserDto) {

		// 権限を設定するサービスリスト取得
		List<ServiceFuncInfoDto> funcItems = this.getSrvFuncList( haUserDto.getCompanyCd() );

		// サービス単位でループ
		for( ServiceFuncInfoDto srvFuncInfoDto : funcItems ) {
			// 権限単位でループ
			for( ServiceFuncMapDto srvFuncMapDto : srvFuncInfoDto.getSrvFuncMapItems() ) {

				// サービスグループ取得
				ServiceDto serviceDto =
					this.serviceDao.selectById( srvFuncInfoDto.getServiceCd() );
				if( null == serviceDto ) {
					continue;
				}
				String srvGrpCd = serviceDto.getSrvGrpCd();

				// ユーザ個別サービス登録
				this.insertUserService( page, haUserDto, srvFuncInfoDto.getServiceCd(), srvGrpCd );

				// ユーザ個別サービスグループ登録
				this.insertUserSrvGroup( page, haUserDto, srvFuncInfoDto.getServiceCd(), srvGrpCd );

				// ユーザ個別サービス権限登録
				this.insertUserSrvPart( page, haUserDto, srvFuncInfoDto.getServiceCd(), srvFuncMapDto.getFuncCd() );
			}
		}
	}

	/**
	 * ユーザ個別使用サービステーブル登録
	 * @param page
	 * @param haUserDto
	 * @return
	 */
	private int insertUserService
	( final Hmma00100Page page, final HansokuUserDto haUserDto, final String serviceCd, final String srvGrpCd ) {

		UserServiceDto dto =
			this.userServiceDao.selectById( page.haUserIdReg, haUserDto.getCompanyCd(), serviceCd );
		// 既に登録されている場合は何もしない
		if( null != dto ) {
			return 0;
		}

		// 一番優先度が低い表示順序を取得
		int dispOrder =
			this.userServiceDao.selectMaxDispOrderByCompanyCd( page.haUserIdReg, haUserDto.getCompanyCd(), srvGrpCd );

		UserServiceDto userSrvDto =
			this.setUserSrvTableDto( page, haUserDto, serviceCd, srvGrpCd, dispOrder );

		int cnt = this.userServiceDao.insert( userSrvDto );

		return cnt;
	}

	/**
	 * ユーザ個別使用サービスグループテーブル登録
	 * @param page
	 * @param haUserDto
	 * @return
	 */
	private int insertUserSrvGroup
	( final Hmma00100Page page, final HansokuUserDto haUserDto, final String serviceCd, final String srvGrpCd ) {

		UserSrvGroupDto dto =
			this.userSrvGroupDao.selectById( page.haUserIdReg, haUserDto.getCompanyCd(), srvGrpCd );
		// 既に登録されている場合は何もしない
		if( null != dto ) {
			return 0;
		}

		// 一番優先度が低い表示順序を取得
		int dispOrder =
			this.userSrvGroupDao.selectMaxDispOrderByCompanyCd( page.haUserIdReg, haUserDto.getCompanyCd() );

		UserSrvGroupDto userSrvGroupDto =
			this.setUserSrvGrpTableDto( page, haUserDto, serviceCd, srvGrpCd, dispOrder );

		int cnt = this.userSrvGroupDao.insert( userSrvGroupDto );

		return cnt;
	}

	/**
	 * ユーザ個別使用サービス権限テーブル登録
	 * @param page
	 * @param haUserDto
	 * @return
	 */
	private int insertUserSrvPart
	( final Hmma00100Page page, final HansokuUserDto haUserDto, final String serviceCd, final String funcCd ) {

		UserServicePartDto dto =
			this.userServicePartDao.selectById( page.haUserIdReg, haUserDto.getCompanyCd(), serviceCd, funcCd );
		// 既に登録されている場合は何もしない
		if( null != dto ) {
			return 0;
		}

		// テーブルDTOに登録情報を設定
		UserServicePartDto userSrvPartDto =
			this.setUserSrvPartTableDto(
					page,
					haUserDto,
					serviceCd,
					funcCd );
		// 登録
		int cnt = this.userServicePartDao.insert( userSrvPartDto );

		return cnt;
	}

	/**
	 * 登録情報をユーザ個別使用サービステーブルDTOに設定
	 * @param  ページクラス
	 * @return ユーザ個別使用サービステーブルDTO
	 */
	private UserServiceDto setUserSrvTableDto
	( final Hmma00100Page page, final HansokuUserDto haUserDto, final String serviceCd, final String srvGrpCd, final int dispOrder ) {

		UserServiceDto userSrvDto = new UserServiceDto();

		userSrvDto.setHaUserId( page.haUserIdReg );
		userSrvDto.setCompanyCd( haUserDto.getCompanyCd() );
		userSrvDto.setServiceCd( serviceCd );
		userSrvDto.setSrvGrpCd( srvGrpCd );
		userSrvDto.setActive( true );
		userSrvDto.setUsDispOrder( dispOrder + 1 );
		userSrvDto.setRegUser( haUserDto.getHaUserId() );
		userSrvDto.setRegDate( GrDate.getSysTimestamp() );
		userSrvDto.setUpdUser( haUserDto.getHaUserId() );
		userSrvDto.setTimestamp( GrDate.getSysTimestamp() );

		return userSrvDto;
	}

	/**
	 * 登録情報をユーザ個別使用サービスグループテーブルDTOに設定
	 * @param  ページクラス
	 * @return ユーザ個別使用サービスグループテーブルDTO
	 */
	private UserSrvGroupDto setUserSrvGrpTableDto
	( final Hmma00100Page page, final HansokuUserDto haUserDto, final String serviceCd, final String srvGrpCd, final int dispOrder ) {

		UserSrvGroupDto userSrvGroupDto = new UserSrvGroupDto();

		userSrvGroupDto.setHaUserId( page.haUserIdReg );
		userSrvGroupDto.setCompanyCd( haUserDto.getCompanyCd() );
		userSrvGroupDto.setSrvGrpCd( srvGrpCd );
		userSrvGroupDto.setDispOrder( dispOrder + 1 );
		userSrvGroupDto.setRegUser( haUserDto.getHaUserId() );
		userSrvGroupDto.setRegDate( GrDate.getSysTimestamp() );
		userSrvGroupDto.setUpdUser( haUserDto.getHaUserId() );
		userSrvGroupDto.setTimestamp( GrDate.getSysTimestamp() );

		return userSrvGroupDto;
	}

	/**
	 * 登録情報をユーザ個別使用サービス権限テーブルDTOに設定
	 * @param  ページクラス
	 * @return ユーザ個別使用サービス権限テーブルDTO
	 */
	private UserServicePartDto setUserSrvPartTableDto
	( final Hmma00100Page page, final HansokuUserDto haUserDto, final String serviceCd, final String funcCd ) {

		UserServicePartDto userSrvPartDto = new UserServicePartDto();

		userSrvPartDto.setHaUserId( page.haUserIdReg );
		userSrvPartDto.setCompanyCd( haUserDto.getCompanyCd() );
		userSrvPartDto.setServiceCd( serviceCd );
		userSrvPartDto.setFuncCd( funcCd );
		userSrvPartDto.setRegUser( haUserDto.getHaUserId() );
		userSrvPartDto.setRegDate( GrDate.getSysTimestamp() );
		userSrvPartDto.setUpdUser( haUserDto.getHaUserId() );
		userSrvPartDto.setTimestamp( GrDate.getSysTimestamp() );

		return userSrvPartDto;
	}

	/**
	 * 2018/5/22 追加
	 * 検索用文字列作成
	 */
	private String convHansokuUser(String haUserName){
		String strHaUserName = haUserName;

		if(strHaUserName != null){
			strHaUserName = strHaUserName.toLowerCase();
			strHaUserName = strHaUserName.replace("　", "");
			strHaUserName = strHaUserName.replace(" ", "");
			strHaUserName = GrStr.AlphabetZenkakuToHankaku(strHaUserName);
		}

		return strHaUserName;
	}

	/**
	 * 店舗グループか単独店舗か判定する
	 * @param groupTenpoNo
	 * @return
	 */
	public boolean isTenpoGroupCheck(Integer groupTenpoNo) {
		TenpoGroupDto tenpoGroupDto = tenpoGroupDao.selectById(groupTenpoNo);
		if(HmConst.TENPO_GROUP_KBN_ONE.equals(tenpoGroupDto.getTenpoGroupKbn())){
			return false;
		}else{
			return true;
		}
	}
}
