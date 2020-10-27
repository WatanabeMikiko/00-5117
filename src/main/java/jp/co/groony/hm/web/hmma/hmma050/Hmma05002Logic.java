/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma050;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.MailProAppDao;
import jp.co.groony.hm.dao.MailProFolderDao;
import jp.co.groony.hm.dao.MpfGadgetDispDao;
import jp.co.groony.hm.dto.MailProAppDto;
import jp.co.groony.hm.dto.MailProFolderDto;
import jp.co.groony.hm.dto.MailProFolderRowDto;
import jp.co.groony.hm.dto.MpfGadgetDispDto;
import jp.co.groony.util.GrDate;





/**
 * 新着メール表示ガジェット設定 ロジック
 * @author ootsubo
 *
 */
public class Hmma05002Logic extends Hmma050Logic {
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * ジョイントメールアプリTBL DAO
	 */
	public MailProAppDao mailProAppDao;
	
	/**
	 * ジョイントメールフォルダTBL DAO
	 */
	public MailProFolderDao mailProFolderDao;
	
	/**
	 * ガジェット上で表示するメールフォルダTBL DAO
	 */
	public MpfGadgetDispDao mpfGadgetDispDao;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * フォルダリスト取得
	 */
	public List<MailProAppDto> getMpfList( final Integer companyCd, final String haUserId ) {
		
		List<MailProAppDto> mpaList = 
			this.mailProAppDao.selectByUserAuth( companyCd, haUserId, null, null );
		
		for( MailProAppDto mpaDto : mpaList ) {
			
			List<MailProFolderRowDto> mpfRowList = 
				this.getMpfRowList( companyCd, haUserId, mpaDto.getMpaNo() );
			
			mpaDto.setMpfRowItems( mpfRowList );
		}
		
		return mpaList;
	}
	
	/**
	 * ジョイントメールフォルダリスト取得
	 * @param companyCd
	 * @param mpaNo
	 * @return
	 */
	public List<MailProFolderRowDto> getMpfRowList
	( final Integer companyCd, final String haUserId, final Integer mpaNo ) {
		
		List<String> mpfNameList = new ArrayList<String>();
		mpfNameList.add( HmConst.MP_STD_FOLDER_SEND );
		mpfNameList.add( HmConst.MP_STD_FOLDER_BOX );
		mpfNameList.add( HmConst.MP_STD_FOLDER_YET_SEND );
		
		List<MailProFolderDto> mpfList =
			this.mailProFolderDao.selectExMpfNameList( companyCd, mpaNo, mpfNameList );
		
		return this.setMpfRowList( companyCd, haUserId, mpaNo, mpfList );
	}
	
	/**
	 * ジョイントメールフォルダリストを指定した表示列数で整理する
	 * @param companyCd
	 * @return
	 */
	public List<MailProFolderRowDto> setMpfRowList
	( final Integer companyCd, final String haUserId, final Integer mpaNo, final List<MailProFolderDto> mpfList ) {
		
		List<MailProFolderRowDto> mpfRowList = new ArrayList<MailProFolderRowDto>();
		MailProFolderRowDto mpfRowDto = new MailProFolderRowDto();
		mpfRowDto.setMpfColItems( new ArrayList<MailProFolderDto>() );
		
		final Integer MPF_COLS = this.hmCommonLogic.getIntegerParam( null, null, "hmma05002.disp.mpfrow.cnt" );
		
		if( MPF_COLS <= 0 ) {
			return mpfRowList;
		}
		
		if( mpfList == null || mpfList.size() <= 0 ) {
			return mpfRowList;
		}
		
        for( int i = 0; i < mpfList.size(); i++ ) {
        	
        	if( 0 != i && 0 == ( i % MPF_COLS ) ) {
        		
        		mpfRowList.add( mpfRowDto );
        		mpfRowDto = new MailProFolderRowDto();
        		mpfRowDto.setMpfColItems( new ArrayList<MailProFolderDto>() );
        	}
        	
        	MailProFolderDto mpfDto = mpfList.get(i);
        	MpfGadgetDispDto mpfGadgetDispDto = 
        		this.mpfGadgetDispDao.selectById( companyCd, haUserId, mpaNo, mpfDto.getMpfNo() );
        	if( null != mpfGadgetDispDto ) {
        		mpfDto.setSelectFlg( true );
        		mpfDto.setPdgDispOrder( mpfGadgetDispDto.getPdgDispOrder() );
        	}
        	
        	mpfRowDto.getMpfColItems().add( mpfDto );
        }
        
        if( mpfRowDto.getMpfColItems().size() > 0 ) {
        	mpfRowList.add( mpfRowDto );
        }
        
		return mpfRowList;
	}
	
	/**
	 * ガジェット表示メール対象フォルダ更新
	 *
	 */
	public void updateMpfGadgetDisp( final Integer companyCd, final String haUserId, final List<MailProAppDto> mpaList ) {
		
		// 1度全て削除
		this.mpfGadgetDispDao.deleteByHaUserId( companyCd, haUserId );
		
		for( MailProAppDto mpaDto : mpaList ) {
			
			for( MailProFolderRowDto mpfRowDto : mpaDto.getMpfRowItems() ) {
				
				for( MailProFolderDto mpfColDto : mpfRowDto.getMpfColItems() ) {
					
					if( false == mpfColDto.isSelectFlg() ) {
						continue;
					}
					
					MpfGadgetDispDto mpfGadgetDispDto = new MpfGadgetDispDto();
					mpfGadgetDispDto.setCompanyCd( companyCd );
					mpfGadgetDispDto.setHaUserId( haUserId );
					mpfGadgetDispDto.setMpaNo( mpfColDto.getMpaNo() );
					mpfGadgetDispDto.setMpfNo( mpfColDto.getMpfNo() );
					mpfGadgetDispDto.setPdgDispOrder( mpfColDto.getPdgDispOrder() );
					mpfGadgetDispDto.setRegUser( haUserId );
					mpfGadgetDispDto.setRegDate( GrDate.getSysTimestamp() );
					mpfGadgetDispDto.setUpdUser( haUserId );
					mpfGadgetDispDto.setTimestamp( GrDate.getSysTimestamp() );
					
					this.mpfGadgetDispDao.insert( mpfGadgetDispDto );
				}
			}
		}
	}
}
