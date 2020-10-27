/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma001;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;

import jp.co.groony.hm.dto.HaUserGroupDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.ServiceDto;
import jp.co.groony.hm.dto.ServiceFuncMapDto;
import jp.co.groony.hm.dto.UserGrpServicePartDto;
import jp.co.groony.hm.dto.UserServiceDto;
import jp.co.groony.hm.dto.UserServicePartDto;
import jp.co.groony.hm.dto.UserSrvGroupDto;
import jp.co.groony.hm.web.hmma.dto.HansokuUserRowDto;
import jp.co.groony.util.GrDate;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;




/**
 * ユーザグループ編集
 * @author ootsubo
 *
 */
public class Hmma00108Logic extends Hmma001Logic {
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 所属ユーザ一覧の１行に対する表示列数
	 */
	public static int COLS = 5;
	
	/**
	 * 契約しているサービスの機能の
	 * 全ての権限を持つ事を示すフラグ
	 */
	private boolean allFuncAuth;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * グループ情報取得
	 */
	public HaUserGroupDto selectHaUserGrp( final Integer haUserGrpCd ) {
		
		return this.haUserGroupDao.selectById( haUserGrpCd );
	}
	
	/**
	 * グループ所属ユーザリスト取得
	 * @param companyCd
	 * @param haUserGrpCd
	 * @return
	 */
	public List<HansokuUserRowDto> getHaUserRowList( final Integer companyCd, final Integer haUserGrpCd ) {

		List<HansokuUserDto> haUserList =
			this.hansokuUserDao.selectByGrpCd( companyCd, haUserGrpCd );
		
		return this.setHaUserRowList( haUserList );
	}
	
	/**
	 * 販促ユーザリストを指定した表示列数で整理する
	 * @return
	 */
	public List<HansokuUserRowDto> setHaUserRowList( final List<HansokuUserDto> haUserList ) {

		List<HansokuUserRowDto> haUserRowList = new ArrayList<HansokuUserRowDto>();
		HansokuUserRowDto haUserRowDto = new HansokuUserRowDto();
		haUserRowDto.setHaUserColItems( new ArrayList<HansokuUserDto>() );
		
		if( COLS <= 0 ) {
			return haUserRowList;
		}
		
		if( haUserList == null || haUserList.size() <= 0 ) {
			return haUserRowList;
		}
		
        for( int i = 0; i < haUserList.size(); i++ ) {
        	
        	if( 0 != i && 0 == ( i % COLS ) ) {
        		
        		haUserRowList.add( haUserRowDto );
        		haUserRowDto = new HansokuUserRowDto();
        		haUserRowDto.setHaUserColItems( new ArrayList<HansokuUserDto>() );
        	}
        	
        	haUserRowDto.getHaUserColItems().add( haUserList.get(i) );
        }
        
        if( haUserRowDto.getHaUserColItems().size() > 0 ) {
        	haUserRowList.add( haUserRowDto );
        }
        
		return haUserRowList;
	}
	
	/**
	 * 画面初期値を設定
	 */
	public List<ServiceFuncInfoDto> setHaUserFunc( final Integer haUserGrpCd, final Integer companyCd, final List<ServiceFuncInfoDto> srvFuncInfoList ) {
		
		List<UserGrpServicePartDto> userGrpServicePartList = 
			this.userGrpServicePartDao.selectByGrpCd( haUserGrpCd );
		
		int allCnt = 0;
		int selCnt = 0;
		// サービス単位でループ
		for( ServiceFuncInfoDto srvFuncInfoDto : srvFuncInfoList ) {
			
			// 権限単位でループ
			for( ServiceFuncMapDto srvFuncMapDto : srvFuncInfoDto.getSrvFuncMapItems() ) {
				
				// 現在登録されている権限リスト
				for( UserGrpServicePartDto userGrpServicePartDto : userGrpServicePartList ) {
					
					// その権限が登録されている場合はチェックボックスを選択状態とする
					if( true == srvFuncMapDto.getServiceCd().equals( userGrpServicePartDto.getServiceCd() ) 
							&& true == srvFuncMapDto.getFuncCd().equals( userGrpServicePartDto.getFuncCd() ) ) {
						
						srvFuncMapDto.setSelected( true );
						selCnt++;
					}
				}
				allCnt++;
			}
		}
		
		// 契約しているサービスの全ての権限を保持している場合
		if( allCnt == selCnt ) {
			this.allFuncAuth = true;
		}
		
		return srvFuncInfoList;
	}
	
	/**
	 * DB登録処理
	 * @param  ページクラス
	 * @return 登録件数
	 */
	public void doUpdate( final Hmma00108Page page, final HansokuUserDto haUserDto )
	throws SRuntimeException, IOException {
		
		// 販促ユーザグループテーブル更新
		this.updateHaUserGrp( page, haUserDto );
		
		// 販促ユーザ権限に関する情報登録
		this.updateHaUserGrpAboutFunc( page, haUserDto );
		
		List<HansokuUserDto> haUserList = 
			this.hansokuUserDao.selectByGrpCd( page.companyCd, page.haUserGrpCd );
		for( HansokuUserDto huDto : haUserList ) {
			this.updateHaUserAboutFunc( page, haUserDto, huDto.getHaUserId() );
		}
	}
	
	/**
	 * 販促ユーザグループテーブル更新
	 * @param page
	 * @param haUserDto
	 * @return
	 */
	private int updateHaUserGrp( final Hmma00108Page page, final HansokuUserDto haUserDto ) {
		
		// テーブルDTOに登録情報を設定
		HaUserGroupDto haUserGroupDto = 
			this.setHaUserGrpTableDto( page, haUserDto );
		
		// 更新
		int cnt = 0;
		try {
			this.haUserGroupDao.update( haUserGroupDto );
		} catch (NotSingleRowUpdatedRuntimeException e){
			// 排他エラー
			throw new SRuntimeException("Wapp0001");
		}
		
		return cnt;
	}
	
	/**
	 * 画面情報を販促ユーザテーブルDTOに設定
	 * @param  ページクラス
	 * @return 販促ユーザグループテーブルDTO
	 */
	private HaUserGroupDto setHaUserGrpTableDto( final Hmma00108Page page, final HansokuUserDto haUserDto ) {
		
		HaUserGroupDto haUserGroupDto = new HaUserGroupDto();
		
		haUserGroupDto.setHaUserGrpCd( page.haUserGrpCd );
		haUserGroupDto.setCompanyCd( page.companyCd );
		haUserGroupDto.setHaUserGrpName( page.haUserGrpNameInput );
		haUserGroupDto.setRegUser( page.regUser );
		haUserGroupDto.setRegDate( Timestamp.valueOf( page.regDateStr ) );
		haUserGroupDto.setUpdUser( haUserDto.getHaUserId() );
		haUserGroupDto.setTimestamp( Timestamp.valueOf( page.timestampStr ) );
		
		return haUserGroupDto;
	}
	
	/**
	 * グループ権限に関する情報登録
	 * @param page
	 * @param haUserDto
	 * @return
	 */
	private void updateHaUserGrpAboutFunc( final Hmma00108Page page, final HansokuUserDto haUserDto ) {
		
		// 登録対象権限リスト
		Hashtable<String, String> htFunc = new Hashtable<String, String>();
		
		// サービス単位でループ
		for( ServiceFuncInfoDto srvFuncInfoDto : page.funcItems ) {
			
			// 権限単位でループ
			for( ServiceFuncMapDto srvFuncMapDto : srvFuncInfoDto.getSrvFuncMapItems() ) {
				
				// チェックされている権限を登録する
				if( true == srvFuncMapDto.isSelected() ) {
					
					// サービスグループ取得
					ServiceDto serviceDto =
						this.serviceDao.selectById( srvFuncInfoDto.getServiceCd() );
					if( null == serviceDto ) {
						continue;
					}
					if( null == htFunc.get( srvFuncMapDto.getFuncCd() ) ) {
						htFunc.put( srvFuncMapDto.getServiceCd() + "," + srvFuncMapDto.getFuncCd(), "" );
					}
					
					// グループサービス権限更新
					this.updateUserGrpSrvPart( page, haUserDto, srvFuncInfoDto.getServiceCd(), srvFuncMapDto.getFuncCd() );
				}
			}
		}
		
		// グループサービス権限削除
		this.deleteUserGrpSrvPart( page, haUserDto, htFunc );
	}
	
	/**
	 * グループ使用サービス権限テーブル更新
	 * @param page
	 * @return
	 */
	private int updateUserGrpSrvPart
	( final Hmma00108Page page, final HansokuUserDto haUserDto, final String serviceCd, final String funcCd ) {
		
		// テーブルDTOに登録情報を設定
		UserGrpServicePartDto userGrpServicePartDto =
			this.setUserGrpSrvPartTableDto( 
					page, 
					haUserDto, 
					serviceCd, 
					funcCd );
		
		UserGrpServicePartDto dto = 
			this.userGrpServicePartDao.selectById( page.haUserGrpCd, serviceCd, funcCd );
		// 既に登録されている場合は何もしない
		if( null != dto ) {
			return 0;
		}
		// 登録
		int cnt = this.userGrpServicePartDao.insert( userGrpServicePartDto );
		
		return cnt;
	}
	
	/**
	 * 登録情報をグループ使用サービス権限テーブルDTOに設定
	 * @param  ページクラス
	 */
	private UserGrpServicePartDto setUserGrpSrvPartTableDto
	( final Hmma00108Page page, final HansokuUserDto haUserDto, final String serviceCd, final String funcCd ) {
		
		UserGrpServicePartDto userGrpServicePartDto = new UserGrpServicePartDto();
		
		userGrpServicePartDto.setHaUserGrpCd( page.haUserGrpCd );
		userGrpServicePartDto.setCompanyCd( haUserDto.getCompanyCd() );
		userGrpServicePartDto.setServiceCd( serviceCd );
		userGrpServicePartDto.setFuncCd( funcCd );
		userGrpServicePartDto.setRegUser( haUserDto.getHaUserId() );
		userGrpServicePartDto.setRegDate( GrDate.getSysTimestamp() );
		userGrpServicePartDto.setUpdUser( haUserDto.getHaUserId() );
		userGrpServicePartDto.setTimestamp( GrDate.getSysTimestamp() );
		
		return userGrpServicePartDto;
	}
	
	/**
	 * 販促ユーザ権限に関する情報登録
	 * @param page
	 * @param haUserDto
	 * @return
	 */
	private void updateHaUserAboutFunc( final Hmma00108Page page, final HansokuUserDto haUserDto, final String haUserId ) {
		
		// 登録対象サービスグループリスト
		Hashtable<String, String> htSrvGrp = new Hashtable<String, String>();
		
		// 登録対象サービスリスト
		Hashtable<String, String> htService = new Hashtable<String, String>();
		
		// 登録対象権限リスト
		Hashtable<String, String> htFunc = new Hashtable<String, String>();
		
		// サービス単位でループ
		for( ServiceFuncInfoDto srvFuncInfoDto : page.funcItems ) {
			
			// 権限単位でループ
			for( ServiceFuncMapDto srvFuncMapDto : srvFuncInfoDto.getSrvFuncMapItems() ) {
				
				// チェックされている権限を登録する
				if( true == srvFuncMapDto.isSelected() ) {
					
					// サービスグループ取得
					ServiceDto serviceDto =
						this.serviceDao.selectById( srvFuncInfoDto.getServiceCd() );
					if( null == serviceDto ) {
						continue;
					}
					String srvGrpCd = serviceDto.getSrvGrpCd();
					
					// 選択されているサービス・サービスグループ・権限を保持
					if( null == htService.get( srvFuncInfoDto.getServiceCd() ) ) {
						htService.put( srvFuncInfoDto.getServiceCd(), srvFuncInfoDto.getServiceCd() );
					}
					if( null == htSrvGrp.get( srvGrpCd ) ) {
						htSrvGrp.put( srvGrpCd, srvGrpCd );
					}
					if( null == htFunc.get( srvFuncMapDto.getFuncCd() ) ) {
						htFunc.put( srvFuncMapDto.getServiceCd() + "," + srvFuncMapDto.getFuncCd(), "" );
					}
					
					// ユーザ個別サービス登録
					this.insertUserService( page, haUserDto, srvFuncInfoDto.getServiceCd(), srvGrpCd, haUserId );
					
					// ユーザ個別サービスグループ登録
					this.insertUserSrvGroup( page, haUserDto, srvFuncInfoDto.getServiceCd(), srvGrpCd, haUserId );
					
					// ユーザ個別サービス権限登録
					this.insertUserSrvPart( page, haUserDto, srvFuncInfoDto.getServiceCd(), srvFuncMapDto.getFuncCd(), haUserId );
				}
			}
		}
		
		// ユーザ個別サービス削除
		this.deleteUserService( page, haUserDto, htService, haUserId );
		
		// ユーザ個別サービスグループ削除
		this.deleteUserSrvGroup( page, haUserDto, htSrvGrp, haUserId );
		
		// ユーザ個別サービス権限削除
		this.deleteUserSrvPart( page, haUserDto, htFunc, haUserId );
		
		//ユーザ情報の取得
		HansokuUserDto userInfoDto = this.hansokuUserDao.selectById(page.getHansokuUserDto().getCompanyCd(), haUserId);
		List<UserServicePartDto> uspList;
		//初期表示画面の権限が外された場合は初期表示画面をNULLで更新
		uspList = this.userServicePartDao.selectByServicePage(
				userInfoDto.getHaUserId(), userInfoDto.getCompanyCd(), userInfoDto.getInitServiceCd(), userInfoDto.getInitPartId());
		if (uspList == null || uspList.size() == 0) {
			this.hansokuUserDao.updateNullInitPage(userInfoDto.getCompanyCd(), userInfoDto.getHaUserId());
		}
		//初期表示する顧客VIEWの権限が外された場合は顧客用途をNULLで更新
		uspList = this.userServicePartDao.selectByService(
				userInfoDto.getHaUserId(), userInfoDto.getCompanyCd(), userInfoDto.getInitKokyakuYoutoKbn());
		if (uspList == null || uspList.size() == 0) {
			this.hansokuUserDao.updateNullKokyakuYouto(userInfoDto.getCompanyCd(), userInfoDto.getHaUserId());
		}
	}
	
		/**
		 * ユーザ個別使用サービステーブル登録
		 * @param page
		 * @param haUserDto
		 * @return
		 */
		private int insertUserService
		( final Hmma00108Page page, final HansokuUserDto haUserDto, final String serviceCd, final String srvGrpCd, final String haUserId ) {
			
			UserServiceDto dto = 
				this.userServiceDao.selectById( haUserId, haUserDto.getCompanyCd(), serviceCd );
			// 既に登録されている場合は何もしない
			if( null != dto ) {
				return 0;
			}
			
			// 一番優先度が低い表示順序を取得
			int dispOrder = 
				this.userServiceDao.selectMaxDispOrderByCompanyCd( haUserId, haUserDto.getCompanyCd(), srvGrpCd );
			
			UserServiceDto userSrvDto = 
				this.setUserSrvTableDto( page, haUserDto, serviceCd, srvGrpCd, dispOrder, haUserId );
			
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
		( final Hmma00108Page page, final HansokuUserDto haUserDto, final String serviceCd, final String srvGrpCd, final String haUserId ) {
			
			UserSrvGroupDto dto = 
				this.userSrvGroupDao.selectById( haUserId, haUserDto.getCompanyCd(), srvGrpCd );
			// 既に登録されている場合は何もしない
			if( null != dto ) {
				return 0;
			}
			
			// 一番優先度が低い表示順序を取得
			int dispOrder = 
				this.userSrvGroupDao.selectMaxDispOrderByCompanyCd( haUserId, haUserDto.getCompanyCd() );
			
			UserSrvGroupDto userSrvGroupDto = 
				this.setUserSrvGrpTableDto( page, haUserDto, serviceCd, srvGrpCd, dispOrder, haUserId );
			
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
		( final Hmma00108Page page, final HansokuUserDto haUserDto, final String serviceCd, final String funcCd, final String haUserId ) {
			
			UserServicePartDto dto = 
				this.userServicePartDao.selectById( haUserId, haUserDto.getCompanyCd(), serviceCd, funcCd );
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
						funcCd,
						haUserId);
			// 登録
			int cnt = this.userServicePartDao.insert( userSrvPartDto );
			
			return cnt;
		}
		
		/**
		 * ユーザ個別使用サービステーブル削除
		 * @param page
		 * @param haUserDto
		 * @return
		 */
		private void deleteUserService
		( final Hmma00108Page page, final HansokuUserDto haUserDto, final Hashtable<String, String> htService, final String haUserId ) {
			
			List<UserServiceDto> usrSrvList = 
				this.userServiceDao.selectByUserIdCompnayCd( haUserId, haUserDto.getCompanyCd() );
			
			for( UserServiceDto usrSrvDto : usrSrvList ) {
				
				// 画面で選択されていないサービスを削除
				if( null == htService.get( usrSrvDto.getServiceCd() ) ) {
					
					this.userServiceDao.delete( usrSrvDto );
				}
			}
		}
		
		/**
		 * ユーザ個別使用サービスグループテーブル削除
		 * @param page
		 * @param haUserDto
		 * @return
		 */
		private void deleteUserSrvGroup
		( final Hmma00108Page page, final HansokuUserDto haUserDto, final Hashtable<String, String> htSrvGrp, final String haUserId ) {
			
			List<UserSrvGroupDto> usrSrvGrpList = 
				this.userSrvGroupDao.selectByHUserId( haUserId, haUserDto.getCompanyCd() );
			
			for( UserSrvGroupDto usrSrvGrpDto : usrSrvGrpList ) {
				
				// 画面で選択されていないサービスグループを削除
				if( null == htSrvGrp.get( usrSrvGrpDto.getSrvGrpCd() ) ) {
					
					this.userSrvGroupDao.delete( usrSrvGrpDto );
				}
			}
		}
		
		/**
		 * ユーザ個別使用サービス権限テーブル削除
		 * @param page
		 * @param haUserDto
		 * @return
		 */
		private void deleteUserSrvPart
		( final Hmma00108Page page, final HansokuUserDto haUserDto, final Hashtable<String, String> htFunc, final String haUserId ) {
			
			List<UserServicePartDto> usrSrvPartList = 
				this.userServicePartDao.selectByUserIdCompanyCd( haUserId, haUserDto.getCompanyCd() );
			
			for( UserServicePartDto usrSrvPartDto : usrSrvPartList ) {
				
				// 画面で選択されていないサービス権限を削除
				if( null == htFunc.get( usrSrvPartDto.getServiceCd() + "," + usrSrvPartDto.getFuncCd() ) ) {
					
					this.userServicePartDao.delete( usrSrvPartDto );
				}
			}
		}
	
	/**
	 * 登録情報をユーザ個別使用サービステーブルDTOに設定
	 * @param  ページクラス
	 * @return ユーザ個別使用サービステーブルDTO
	 */
	private UserServiceDto setUserSrvTableDto
	( final Hmma00108Page page, final HansokuUserDto haUserDto, final String serviceCd, final String srvGrpCd, final int dispOrder, final String haUserId ) {
		
		UserServiceDto userSrvDto = new UserServiceDto();
		
		userSrvDto.setHaUserId( haUserId );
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
	( final Hmma00108Page page, final HansokuUserDto haUserDto, final String serviceCd, final String srvGrpCd, final int dispOrder, final String haUserId ) {
		
		UserSrvGroupDto userSrvGroupDto = new UserSrvGroupDto();
		
		userSrvGroupDto.setHaUserId( haUserId );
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
	( final Hmma00108Page page, final HansokuUserDto haUserDto, final String serviceCd, final String funcCd, final String haUserId ) {
		
		UserServicePartDto userSrvPartDto = new UserServicePartDto();
		
		userSrvPartDto.setHaUserId( haUserId );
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
	 * グループ使用サービス権限テーブル削除
	 * @param page
	 * @param haUserDto
	 * @return
	 */
	private void deleteUserGrpSrvPart
	( final Hmma00108Page page, final HansokuUserDto haUserDto, final Hashtable<String, String> htFunc ) {
		
		List<UserGrpServicePartDto> usrGrpSrvPartList = 
			this.userGrpServicePartDao.selectByGrpCd( page.haUserGrpCd );
		
		for( UserGrpServicePartDto userGrpServicePartDto : usrGrpSrvPartList ) {
			
			// 画面で選択されていないサービス権限を削除
			if( null == htFunc.get( userGrpServicePartDto.getServiceCd() + "," + userGrpServicePartDto.getFuncCd() ) ) {
				
				this.userGrpServicePartDao.delete( userGrpServicePartDto );
			}
		}
	}

	/**
	 * @return allFuncAuth
	 */
	public boolean isAllFuncAuth() {
		return allFuncAuth;
	}
}
