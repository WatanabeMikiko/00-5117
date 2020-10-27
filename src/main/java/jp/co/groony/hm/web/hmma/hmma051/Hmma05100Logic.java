/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma051;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.TodoInfoDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.TodoInfoDto;
import jp.co.groony.hm.dto.TodoInfoJsonDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;




/**
 * ToDo ロジック
 * @author ootsubo
 *
 */
public class Hmma05100Logic extends Hmma051Logic {
	
/*----------------------------------------------*/
/* 定数											*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * ToDo情報TBL DAO
	 */
	public TodoInfoDao todoInfoDao;
	
	/**
	 * 販促ユーザTBL DAO
	 */
	public HansokuUserDao hansokuUserDao;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * ToDoリスト取得
	 */
	public List<TodoInfoDto> getToDoInfoList( final Hmma05100Page page ) {
		
		Date targetDate = GrDate.getSysDate();
		
		// 対象となる日付が指定されている場合
		if( false == GrStr.isBlank( page.selectedDate ) ) {
			String strDateArray[] = page.selectedDate.split( "," );
			if( 3 <= strDateArray.length ) {
				String strDate = strDateArray[0] + "/" + strDateArray[1] + "/" + strDateArray[2];
				try {
					targetDate = GrDate.strToDate3( strDate, "yyyy/MM/dd" );
				} catch( ParseException e ) {
					// 例外処理は何もせず、現在日付のスケジュールを取得させる。
				}
			}
		}
		
		return this.todoInfoDao.selectByTiDate(
				page.getHansokuUserDto().getCompanyCd(),
				page.getHansokuUserDto().getHaUserId(),
				targetDate );
	}
	
	/**
	 * ToDoリスト取得（JSONで使用できる形式でデータを持つ）
	 */
	public List<TodoInfoJsonDto> getToDoInfoJsonList( final Hmma05100Page page ) {
		
		Date targetDate = GrDate.getSysDate();
		
		// 対象となる日付が指定されている場合
		if( false == GrStr.isBlank( page.selectedDate ) ) {
			String strDateArray[] = page.selectedDate.split( "," );
			if( 3 <= strDateArray.length ) {
				String strDate = strDateArray[0] + "/" + strDateArray[1] + "/" + strDateArray[2];
				try {
					targetDate = GrDate.strToDate3( strDate, "yyyy/MM/dd" );
				} catch( ParseException e ) {
					// 例外処理は何もせず、現在日付のスケジュールを取得させる。
				}
			}
		}
		
		String haUserId = page.getHansokuUserDto().getHaUserId();
		String tiOpenKbn = null;
		if( false == GrStr.isBlank( page.targetHaUserIdAjaxParam ) 
				&& false == haUserId.equals( page.targetHaUserIdAjaxParam ) ) {
			haUserId = page.targetHaUserIdAjaxParam;
			tiOpenKbn = HmConst.OPEN_KBN_YES;
		}
		
		return this.todoInfoDao.selectByTiDateOnJsonFormat(
				page.getHansokuUserDto().getCompanyCd(),
				haUserId,
				targetDate,
				false,
				tiOpenKbn );
	}
	
	/**
	 * ToDo取得（JSONで使用できる形式でデータを持つ）
	 */
	public TodoInfoJsonDto getToDoInfoJsonDto( final Hmma05100Page page ) {
		
		return this.todoInfoDao.selectByTiIdOnJsonFormat(
				page.getHansokuUserDto().getCompanyCd(),
				page.targetTiIdAjaxParam );
	}
	
	/**
	 * 販促ユーザリスト取得
	 * @param page
	 * @return
	 */
	public List<HansokuUserDto> getHaUserList( final Hmma05100Page page ) {
		
		return this.hansokuUserDao.selectByHaUserNameGrpCd( 
				page.getHansokuUserDto().getCompanyCd(), 
				page.haUserGrpCdAjaxParam, 
				page.haUserNameAjaxParam,
				page.getHansokuUserDto().getHaUserId() );
	}
	
	/**
	 * 処理区分更新処理
	 * @param tiList
	 * @return
	 */
	public int updateDisposeKbn( final List tiList, final boolean disposeKbn ) {
		
		// 更新件数
		int cnt = 0;
		
		for( int i=0; i<tiList.size(); i++ ) {
			
			TodoInfoJsonDto todoInfoJsonDto = (TodoInfoJsonDto)tiList.get(i);
			
			if( true == todoInfoJsonDto.isSelectedFlg() ) {
			
				try {
					int ret = 
						this.todoInfoDao.updateDisposeKbn(
								todoInfoJsonDto.getCompanyCd(),
								todoInfoJsonDto.getHaUserId(),
								todoInfoJsonDto.getTiId(),
								disposeKbn,
								todoInfoJsonDto.getTimestamp() );
				
				// 排他エラー
				if( 0 == ret ) {
					throw new SRuntimeException( "Wapp0001" );
				}
				} catch( Exception e ) {
					System.out.println(e);
				}
				
				cnt++;
			}
		}
		
		return cnt;	
	}
	
	/**
	 * 削除処理
	 * @param tiList
	 * @return
	 */
	public int deleteToDoInfo( final List tiList ) {
		
		// 更新件数
		int cnt = 0;
		
		for( int i=0; i<tiList.size(); i++ ) {
			
			TodoInfoJsonDto todoInfoJsonDto = (TodoInfoJsonDto)tiList.get(i);
			
			if( true == todoInfoJsonDto.isSelectedFlg() ) {
			
				try {
					int ret = 
						this.todoInfoDao.deleteToDoInfo(
								todoInfoJsonDto.getCompanyCd(),
								todoInfoJsonDto.getHaUserId(),
								todoInfoJsonDto.getTiId(),
								todoInfoJsonDto.getTimestamp() );
				
				// 排他エラー
				if( 0 == ret ) {
					throw new SRuntimeException( "Wapp0001" );
				}
				} catch( Exception e ) {
					System.out.println(e);
				}
				
				cnt++;
			}
		}
		
		return cnt;	
	}
	
	/**
	 * ToDo情報登録
	 * @param page
	 */
	public void insertToDoInfo( final Hmma05100Page page ) {
		
		// 会う人顧客コード
		Integer kokyakuCd = null;
		if( true == HmConst.MEETING_PERSON_INPUT_KBN_KOKYAKU.equals( page.tiMeetingKbnInput ) ) {
			if( null == page.tiMeetingKokyakuCd ) {
				page.tiMeetingKbnInput = null;
			} else {
				kokyakuCd = page.tiMeetingKokyakuCd;
			}
		} else {
			kokyakuCd = null;
		}
		
		// 会う人フリー入力
		String tiMeetingPersonFree = null;
		if( true == HmConst.MEETING_PERSON_INPUT_KBN_FREE.equals( page.tiMeetingKbnInput ) ) {
			tiMeetingPersonFree = page.tiMeetingPersonInput;
		} else {
			tiMeetingPersonFree = null;
		}
		
		TodoInfoDto todoInfoDto = new TodoInfoDto();
		todoInfoDto.setCompanyCd( page.getHansokuUserDto().getCompanyCd() );
		todoInfoDto.setHaUserId( page.getHansokuUserDto().getHaUserId() );
		int tiUnityCd = this.todoInfoDao.getNextvalToDoScheduleUnityCdSeq();
		todoInfoDto.setTiUnityCd( BigDecimal.valueOf( tiUnityCd ) );
		todoInfoDto.setTiMutualKbn( HmConst.TI_SCH_MUTUAL_KBN_NO );
		Timestamp targetDate = GrDate.strToTimestamp( page.nowDispDate, "yyyy,MM,dd" );
		todoInfoDto.setTiDate( targetDate );
		todoInfoDto.setTiImportantKbn( page.tiImportantKbnInput );
		todoInfoDto.setTiText( page.tiTextInput );
		todoInfoDto.setTiActionKbn( page.tiActionKbnInput );
		todoInfoDto.setTiMeetingPersonKbn( page.tiMeetingKbnInput );
		todoInfoDto.setTiMeetingKokyakuCd( kokyakuCd );
		todoInfoDto.setTiMeetingPerson( tiMeetingPersonFree );
		todoInfoDto.setTiAlertKbn( page.tiAlertKbnInput );
		todoInfoDto.setTiOpenKbn( page.tiOpenKbnInput );
		todoInfoDto.setTiDisposeKbn( false );
		int maxDisporder = 
			this.todoInfoDao.selectMaxDispOrderByHaUserIdOnTargetDate( 
					page.getHansokuUserDto().getCompanyCd(), page.getHansokuUserDto().getHaUserId(), targetDate );
		todoInfoDto.setTiDispOrder( maxDisporder + 1 );
		todoInfoDto.setRegUser( page.getHansokuUserDto().getHaUserId() );
		todoInfoDto.setRegDate( GrDate.getSysTimestamp() );
		todoInfoDto.setUpdUser( page.getHansokuUserDto().getHaUserId() );
		todoInfoDto.setTimestamp( GrDate.getSysTimestamp() );
		
		this.todoInfoDao.insert( todoInfoDto );
	}
	
	/**
	 * ToDo情報更新
	 * @param page
	 */
	public void updateToDoInfo( final Hmma05100Page page ) {
		
		// 会う人顧客コード
		Integer kokyakuCd = null;
		if( true == HmConst.MEETING_PERSON_INPUT_KBN_KOKYAKU.equals( page.tiMeetingKbnInput ) ) {
			if( null == page.tiMeetingKokyakuCd ) {
				page.tiMeetingKbnInput = null;
			} else {
				kokyakuCd = page.tiMeetingKokyakuCd;
			}
		} else {
			kokyakuCd = null;
		}
		
		// 会う人フリー入力
		String tiMeetingPersonFree = null;
		if( true == HmConst.MEETING_PERSON_INPUT_KBN_FREE.equals( page.tiMeetingKbnInput ) ) {
			tiMeetingPersonFree = page.tiMeetingPersonInput;
		} else {
			tiMeetingPersonFree = null;
		}
		
		int cnt = this.todoInfoDao.updateByInputData(
				page.getHansokuUserDto().getCompanyCd(), 
				page.getHansokuUserDto().getHaUserId(), 
				page.tiId, 
				page.tiImportantKbnInput, 
				page.tiTextInput,
				page.tiActionKbnInput,
				page.tiMeetingKbnInput,
				kokyakuCd,
				tiMeetingPersonFree,
				page.tiOpenKbnInput,
				page.tiAlertKbnInput,
				page.getHansokuUserDto().getHaUserId(),
				GrDate.getSysTimestamp(),
				GrDate.strToTimestamp( page.timestampStr, "yyyy/MM/dd HH:mm:ss.SSS" ) );
		
		if( 0 == cnt ) {
			throw new SRuntimeException( "Wapp0001" );
		}
	}
	
	/**
	 * 最終繰り越し確認日付更新
	 *
	 */
	public void updateTakeoverConfirmDate( final Hmma05100Page page ) throws ParseException {
		
		// 現在日時から時刻を省く(yyyy/MM/dd)
		Date nowDate = GrDate.timestampToDate(GrDate.getSysTimestamp());
		Timestamp nowTimestamp = GrDate.dateToTimestamp( nowDate );
		
		this.hansokuUserDao.updateTodoTakeoverConfirmDate(
				nowTimestamp, 
				page.getHansokuUserDto().getCompanyCd(), 
				page.getHansokuUserDto().getHaUserId() );
		
		// セッションで保持するログイン者情報に変更を反映
		page.getHansokuUserDto().setHaTodoTakeoverConfirmDate( nowTimestamp );
	}
	
	/**
	 * ToDo情報繰り越し処理
	 *
	 */
	public void takeoverToDoInfo( final Hmma05100Page page, final String lastConfirmDate, final String nowDate ) {
		
		// 最終繰り越し確認日付からシステム日付の前日までのデータを繰り越し対象とする。
		Timestamp lastConfirmTimestamp = GrDate.strToTimestamp( lastConfirmDate, "yyyyMMdd" );
		Timestamp beforeTimestamp = GrDate.strToTimestamp( nowDate, "yyyyMMdd" );
		
		List<TodoInfoDto> yetDisposeList = 
			this.todoInfoDao.selectByTiDateTerm(
					page.getHansokuUserDto().getCompanyCd(),
					page.getHansokuUserDto().getHaUserId(),
					lastConfirmTimestamp,
					beforeTimestamp,
					false,
					false );
		
		String timestampStr = GrDate.timestampToStr( GrDate.getSysTimestamp(), "yyyyMMdd" );
		Timestamp timestamp = GrDate.strToTimestamp( timestampStr, "yyyyMMdd" );
		for( TodoInfoDto todoInfoDto : yetDisposeList ) {
			
			// 繰り越し元データに繰り越し済みフラグを立てて更新
			todoInfoDto.setTiTakeoverFlg( true );
			this.todoInfoDao.update( todoInfoDto );
			
			// 繰り越し先データ登録
			todoInfoDto.setTiTakeoverFlg( false );
			todoInfoDto.setTiDate( timestamp );
			todoInfoDto.setTiId( null );
			todoInfoDto.setRegUser( page.getHansokuUserDto().getHaUserId() );
			todoInfoDto.setRegDate( GrDate.getSysTimestamp() );
			todoInfoDto.setUpdUser( page.getHansokuUserDto().getHaUserId() );
			todoInfoDto.setTimestamp( GrDate.getSysTimestamp() );
			this.todoInfoDao.insert( todoInfoDto );
		}
	}
	
	/**
	 * 繰り越し対象のToDo数を取得
	 *
	 */
	public int getTakeoverToDoInfoCnt( final Hmma05100Page page, final String lastConfirmDate, final String nowDate ) {
		
		// 最終繰り越し確認日付からシステム日付の前日までのデータを繰り越し対象とする。
		Timestamp lastConfirmTimestamp = GrDate.strToTimestamp( lastConfirmDate, "yyyyMMdd" );
		Timestamp beforeTimestamp = GrDate.strToTimestamp( nowDate, "yyyyMMdd" );
		
		return this.todoInfoDao.selectCntByTiDateTerm(
				page.getHansokuUserDto().getCompanyCd(),
				page.getHansokuUserDto().getHaUserId(),
				lastConfirmTimestamp,
				beforeTimestamp,
				false,
				false );
	}
}
