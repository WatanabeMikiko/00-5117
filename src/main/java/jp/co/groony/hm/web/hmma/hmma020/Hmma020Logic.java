/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma020;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.MailProAppDao;
import jp.co.groony.hm.dao.MailProDivideConditionDao;
import jp.co.groony.hm.dao.MailProDivideDao;
import jp.co.groony.hm.dao.MailProFolderDao;
import jp.co.groony.hm.dao.MailProStatDao;
import jp.co.groony.hm.dao.MailProTemplateDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.dto.MailProDivideDto;
import jp.co.groony.hm.dto.MailProDivideRowDto;
import jp.co.groony.hm.dto.MailProFolderDto;
import jp.co.groony.hm.dto.MailProFolderRowDto;
import jp.co.groony.hm.dto.MailProStatDto;
import jp.co.groony.hm.dto.MailProStatRowDto;
import jp.co.groony.hm.logic.HmMailProAppLogic;
import jp.co.groony.hm.web.hmma.HmmaLogic;
import jp.co.groony.hm.web.hmma.dto.HansokuUserRowDto;

/**
 * 各種設定-ジョイントメールの設定機能　スーパークラス
 * @author ootsubo
 *
 */
public class Hmma020Logic extends HmmaLogic {
	
	/**
	 * 状況・フォルダ・振分一覧の１行に対する表示列数
	 */
	public static int COLS = 5;
	
	/**
	 * ジョイントメールアプリ共通ロジック
	 */
	public transient HmMailProAppLogic hmMailProAppLogic; 
	
	/**
	 * ジョイントメールアプリテーブルDAO
	 */
	public MailProAppDao mailProAppDao; 
	
	/**
	 * ジョイントメールアプリテーブル拡張DAO
	 */
	public MailProAppExpDao mailProAppExpDao;
	
	/**
	 * メールテンプレートテーブルDAO
	 */
	public MailProTemplateDao mailProTemplateDao; 
	
	/**
	 * ジョイントメール状況テーブルDAO
	 */
	public MailProStatDao mailProStatDao; 
	
	/**
	 * ジョイントメールフォルダテーブルDAO
	 */
	public MailProFolderDao mailProFolderDao;
	
	/**
	 * ジョイントメール振分テーブルDAO
	 */
	public MailProDivideDao mailProDivideDao;
	
	/**
	 * ジョイントメール振分条件テーブルDAO
	 */
	public MailProDivideConditionDao mailProDivideConditionDao; 
	
	/**
	 * 会社テーブルDAO
	 */
	public CompanyDao companyDao;
	
	/**
	 * 汎用マスタテーブルDAO
	 */
	public HanyouMastDao hanyouMastDao;
	
	/**
	 * 汎用マスタからジョイントメールアプリケーション数を取得
	 * @param appAccunt
	 * @return
	 */
	public int getMailAppAccunt( final Integer mailAppAccunt ) {
		
		if( null == mailAppAccunt ) {
			return 0;
		}
		
		HanyouMastDto hmDto = 
			this.hanyouMastDao.selectById(HmConst.HCD_MAIL_APP_CNT, String.valueOf(mailAppAccunt));
		
		return hmDto.getDspOrder();
	}
	
	/**
	 * ジョイントメール状況リストを指定した表示列数で整理する
	 * @return
	 */
	public List<MailProStatRowDto> setMpsRowList( final List<MailProStatDto> mpsList ) {

		List<MailProStatRowDto> mpsRowList = new ArrayList<MailProStatRowDto>();
		MailProStatRowDto mpsRowDto = new MailProStatRowDto();
		mpsRowDto.setMpsColItems( new ArrayList<MailProStatDto>() );
		
		if( COLS <= 0 ) {
			return mpsRowList;
		}
		
		if( mpsList == null || mpsList.size() <= 0 ) {
			return mpsRowList;
		}
		
        for( int i = 0; i < mpsList.size(); i++ ) {
        	
        	if( 0 != i && 0 == ( i % COLS ) ) {
        		
        		mpsRowList.add( mpsRowDto );
        		mpsRowDto = new MailProStatRowDto();
        		mpsRowDto.setMpsColItems( new ArrayList<MailProStatDto>() );
        	}
        	
        	mpsRowDto.getMpsColItems().add( mpsList.get(i) );
        }
        
        if( mpsRowDto.getMpsColItems().size() > 0 ) {
        	mpsRowList.add( mpsRowDto );
        }
        
		return mpsRowList;
	}
	
	/**
	 * ジョイントメールフォルダリストを指定した表示列数で整理する
	 * @param companyCd
	 * @param mpaNo
	 * @return
	 */
	public List<MailProFolderRowDto> setMpfRowList( final List<MailProFolderDto> mpfList ) {
		
		List<MailProFolderRowDto> mpfRowList = new ArrayList<MailProFolderRowDto>();
		MailProFolderRowDto mpfRowDto = new MailProFolderRowDto();
		mpfRowDto.setMpfColItems( new ArrayList<MailProFolderDto>() );
		
		if( COLS <= 0 ) {
			return mpfRowList;
		}
		
		if( mpfList == null || mpfList.size() <= 0 ) {
			return mpfRowList;
		}
		
        for( int i = 0; i < mpfList.size(); i++ ) {
        	
        	if( 0 != i && 0 == ( i % COLS ) ) {
        		
        		mpfRowList.add( mpfRowDto );
        		mpfRowDto = new MailProFolderRowDto();
        		mpfRowDto.setMpfColItems( new ArrayList<MailProFolderDto>() );
        	}
        	
        	mpfRowDto.getMpfColItems().add( mpfList.get(i) );
        }
        
        if( mpfRowDto.getMpfColItems().size() > 0 ) {
        	mpfRowList.add( mpfRowDto );
        }
        
		return mpfRowList;
	}
	
	/**
	 * ジョイントメール振分リストを指定した表示列数で整理する
	 * @param companyCd
	 * @param mpaNo
	 * @return
	 */
	public List<MailProDivideRowDto> setMpdRowList( final List<MailProDivideDto> mpdList ) {
		
		List<MailProDivideRowDto> mpdRowList = new ArrayList<MailProDivideRowDto>();
		MailProDivideRowDto mpdRowDto = new MailProDivideRowDto();
		mpdRowDto.setMpdColItems( new ArrayList<MailProDivideDto>() );
		
		if( COLS <= 0 ) {
			return mpdRowList;
		}
		
		if( mpdList == null || mpdList.size() <= 0 ) {
			return mpdRowList;
		}
		
        for( int i = 0; i < mpdList.size(); i++ ) {
        	
        	if( 0 != i && 0 == ( i % COLS ) ) {
        		
        		mpdRowList.add( mpdRowDto );
        		mpdRowDto = new MailProDivideRowDto();
        		mpdRowDto.setMpdColItems( new ArrayList<MailProDivideDto>() );
        	}
        	
        	mpdRowDto.getMpdColItems().add( mpdList.get(i) );
        }
        
        if( mpdRowDto.getMpdColItems().size() > 0 ) {
        	mpdRowList.add( mpdRowDto );
        }
        
		return mpdRowList;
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
}
