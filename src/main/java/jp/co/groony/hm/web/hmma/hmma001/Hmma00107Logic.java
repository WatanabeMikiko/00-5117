/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma001;

import java.io.IOException;

import jp.co.groony.hm.dto.HaUserGroupDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.ServiceDto;
import jp.co.groony.hm.dto.ServiceFuncMapDto;
import jp.co.groony.hm.dto.UserGrpServicePartDto;
import jp.co.groony.util.GrDate;

import org.seasar.framework.exception.SRuntimeException;




/**
 * ユーザグループ登録
 * @author ootsubo
 *
 */
public class Hmma00107Logic extends Hmma001Logic {
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * DB登録処理
	 * @param  ページクラス
	 * @return 登録件数
	 */
	public int doInsert( final Hmma00107Page page, final HansokuUserDto haUserDto )
	throws SRuntimeException, IOException {
		
		// 販促ユーザグループテーブル登録
		int cnt = 0;
		cnt = this.insertHaUserGrp( page, haUserDto );
		
		int grpCd = this.haUserGroupDao.getCurrvalHaUserGrpCdSeq();
		
		// 販促ユーザグループ権限に関する情報登録
		this.insertHaUserGrpAboutFunc( page, haUserDto, grpCd );
		
		return cnt;
	}
	
	/**
	 * 販促ユーザグループテーブル登録
	 * @param page
	 * @param haUserDto
	 * @return
	 */
	private int insertHaUserGrp( final Hmma00107Page page, final HansokuUserDto haUserDto ) {
		
		// テーブルDTOに登録情報を設定
		HaUserGroupDto haUserGroupDto = 
			this.setHaUserGrpTableDto( page, haUserDto );
		
		// 登録
		int cnt = 
			this.haUserGroupDao.insert( haUserGroupDto );
		
		return cnt;
	}
	
	/**
	 * 画面情報を販促ユーザテーブルDTOに設定
	 * @param  ページクラス
	 * @return 販促ユーザグループテーブルDTO
	 */
	private HaUserGroupDto setHaUserGrpTableDto( final Hmma00107Page page, final HansokuUserDto haUserDto ) {
		
		HaUserGroupDto haUserGroupDto = new HaUserGroupDto();
		
		haUserGroupDto.setCompanyCd( haUserDto.getCompanyCd() );
		haUserGroupDto.setHaUserGrpName( page.haUserGrpNameInput );
		haUserGroupDto.setRegUser( haUserDto.getHaUserId() );
		haUserGroupDto.setRegDate( GrDate.getSysTimestamp() );
		haUserGroupDto.setUpdUser( haUserDto.getHaUserId() );
		haUserGroupDto.setTimestamp( GrDate.getSysTimestamp() );
		
		return haUserGroupDto;
	}
	
	/**
	 * 販促ユーザ権限に関する情報登録
	 * @param page
	 * @param haUserDto
	 * @return
	 */
	private void insertHaUserGrpAboutFunc( final Hmma00107Page page, final HansokuUserDto haUserDto, final Integer grpCd ) {
		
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
					// グループサービス権限登録
					this.insertUserGrpSrvPart( page, grpCd, haUserDto, srvFuncInfoDto.getServiceCd(), srvFuncMapDto.getFuncCd() );
				}
			}
		}
	}
	
	/**
	 * グループ使用サービス権限テーブル登録
	 * @param page
	 * @return
	 */
	private int insertUserGrpSrvPart
	( final Hmma00107Page page, final Integer grpCd, final HansokuUserDto haUserDto, final String serviceCd, final String funcCd ) {
		
		// テーブルDTOに登録情報を設定
		UserGrpServicePartDto userGrpServicePartDto =
			this.setUserGrpSrvPartTableDto( 
					page, 
					grpCd,
					haUserDto, 
					serviceCd, 
					funcCd );
		// 登録
		int cnt = //this.userServicePartDao.insert( userSrvPartDto );
			this.userGrpServicePartDao.insert( userGrpServicePartDto );
		
		return cnt;
	}
	
	/**
	 * 登録情報をグループ使用サービス権限テーブルDTOに設定
	 * @param  ページクラス
	 */
	private UserGrpServicePartDto setUserGrpSrvPartTableDto
	( final Hmma00107Page page, final Integer haUserGrpCd, final HansokuUserDto haUserDto, final String serviceCd, final String funcCd ) {
		
		UserGrpServicePartDto userGrpServicePartDto = new UserGrpServicePartDto();
		
		userGrpServicePartDto.setHaUserGrpCd( haUserGrpCd );
		userGrpServicePartDto.setCompanyCd( haUserDto.getCompanyCd() );
		userGrpServicePartDto.setServiceCd( serviceCd );
		userGrpServicePartDto.setFuncCd( funcCd );
		userGrpServicePartDto.setRegUser( haUserDto.getHaUserId() );
		userGrpServicePartDto.setRegDate( GrDate.getSysTimestamp() );
		userGrpServicePartDto.setUpdUser( haUserDto.getHaUserId() );
		userGrpServicePartDto.setTimestamp( GrDate.getSysTimestamp() );
		
		return userGrpServicePartDto;
	}
}
