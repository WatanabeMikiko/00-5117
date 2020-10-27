/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma052;

import java.io.IOException;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.dao.ScheduleDao;
import jp.co.groony.util.GrDate;

import org.seasar.framework.exception.SRuntimeException;

/**
 * @author shimajiri
 *
 */
public class Hmma05203Logic extends Hmma052Logic{
	/**
	 * 販促ユーザDao(スケジュール空き選択)
	 */
	public RestrictionHaUserDao restrictionHaUserDao;
	/**
	 * スケジュールDao
	 */
	public ScheduleDao scheduleDao;

	/**
	 * メール送信処理クラス
	 */
	public HmMailSender hmMailSender;
	/**
	 * 販促ユーザ名を取得
	 * @param page
	 * @return
	 */
	public List<RestrictionHaUserDto> getHaUserList(Hmma05203Page page){
		List<RestrictionHaUserDto> list = null;
		list =
			this.restrictionHaUserDao.selectHaUserList(
					page.getHansokuUserDto().getCompanyCd());
		return list;
	}
	/**
	 * 空き時間候補作成
	 * @return
	 */
	public List<RestrictionHaUserDto> getRestrictionList( Hmma05203Page page )throws Exception{
		// 拘束したいユーザリスト作成(各ユーザのスケジュールの取得)
		List<String> list = new ArrayList<String>();
		for( RestrictionHaUserDto dto :page.haUserItems ){
			// 拘束フラグがtrueのユーザのスケジュールを抽出・
			if( dto.isRestrictionFlg() ){
				list.add( dto.getHaUserId() );
			}
		}
		// 拘束したい人いなかったらエラー
		if( list.size() == 0 ){
			page.candidatureItems = null;
			throw new SRuntimeException( "Wapp1524" );
		}
		String[] strings = ( String[] )list.toArray( new String[0] );
		// 拘束したい時間
		Integer restrictionTime = Integer.parseInt( page.restrictionTime );
		Integer time = 0;
		if( restrictionTime == Integer.parseInt( HmConst.SCH_RESTRICTION_TIME_30  ) )	time = 30;		// 30分
		if( restrictionTime == Integer.parseInt( HmConst.SCH_RESTRICTION_TIME_60  ) )	time = 60;		// 1時間
		if( restrictionTime == Integer.parseInt( HmConst.SCH_RESTRICTION_TIME_90  ) )	time = 90;		// 1時間30分
		if( restrictionTime == Integer.parseInt( HmConst.SCH_RESTRICTION_TIME_120 ) )	time = 120;		// 2時間
		if( restrictionTime == Integer.parseInt( HmConst.SCH_RESTRICTION_TIME_150 ) )	time = 150;		// 2時間30分
		if( restrictionTime == Integer.parseInt( HmConst.SCH_RESTRICTION_TIME_180 ) )	time = 180;		// 3時間
		if( restrictionTime == Integer.parseInt( HmConst.SCH_RESTRICTION_TIME_210 ) )	time = 210;		// 3時間30分
		if( restrictionTime == Integer.parseInt( HmConst.SCH_RESTRICTION_TIME_240 ) )	time = 240;		// 4時間
		if( restrictionTime == Integer.parseInt( HmConst.SCH_RESTRICTION_TIME_270 ) )	time = 270;		// 4時間30分
		if( restrictionTime == Integer.parseInt( HmConst.SCH_RESTRICTION_TIME_300 ) )	time = 300;		// 5時間

		// 空き時間抽出
		String startHour = GrDate.getSysDateTimeStr( "yyyy/MM/dd" ) + " "+ page.hour + ":" + page.minutes;
		Timestamp startTime = GrDate.strToTimestamp( startHour,"yyyy/MM/dd HH:mm" );					// 開始時間

		// 拘束開始時間がnullになった場合、エラー
		if( startTime == null ){
			page.candidatureItems = null;
			throw new SRuntimeException( "Wapp1525" );
		}

		// 候補時間リスト作成
		long stTime = 0;
		String date = GrDate.getSysDateTimeStr("yyyy/MM/dd");
		List<RestrictionHaUserDto> candidaturelist = new ArrayList<RestrictionHaUserDto>();
		//
		for( int i = 0;i < 4;i++ ){
			RestrictionHaUserDto dto = new RestrictionHaUserDto();
			dto.setCandidatureNo( i + 1 );
			// 時間生成
			Time sTime = new Time( this.getTime( page, time, startTime, strings ).getTime());			// 拘束開始予定時間検索
			Time eTime = new Time( sTime.getTime() + time * 1000 * 60 );								// 拘束開始予定時間から終了時間算出
			// 拘束予定時間を文字列にして代入
			dto.setCandidatureTime( GrDate.timeToStr( sTime, "HH:mm" ) + "～" + GrDate.timeToStr( eTime, "HH:mm" ));
			// 最初の開始時間
			if(i == 0){
				stTime = sTime.getTime();
			}
			// 最初の開始時間より開始時間が前になったら日付に1日プラスする。
			if(Integer.parseInt( GrDate.timeToStr( new Time( sTime.getTime() ),"HHmm" ) ) <
					Integer.parseInt(GrDate.timeToStr( new Time( stTime ),"HHmm" ) ) ){
				date = GrDate.dateToStr( GrDate.addDate( GrDate.getSysDate(), 1 ), "yyyy/MM/dd" );
			}
			// 日付セット
			dto.setCandidatureDate( date );
			//
			dto.setCandidatureCheck( false );
			// リストに追加
			candidaturelist.add( dto );
			// 開始時間より終了時間が早ければ検索条件の日付に+1する。
			if(Integer.parseInt(GrDate.timeToStr( sTime, "HHmm" )) > Integer.parseInt(GrDate.timeToStr( eTime, "HHmm" ))){
				//
				startTime = GrDate.strToTimestamp(GrDate.dateToStr(GrDate.addDate(GrDate.strToDate2(date),1),"yyyy/MM/dd") + " " + eTime, "yyyy/MM/dd HH:mm");
			}else{
				//
				startTime = GrDate.strToTimestamp(date + " " + eTime, "yyyy/MM/dd HH:mm");
			}
		}
		return candidaturelist;
	}
	/**
	 * メール送信
	 * @param page
	 * @throws IOException
	 */
	public void mailSend( final Hmma05203Page page ) throws IOException {
		// サーバ情報設定
		this.hmMailSender.setSmtpSvrInfo();
		// 宛先となるアドレスを取得
		List<String> mailRecList = new ArrayList<String>();
		for(RestrictionHaUserDto dto:page.haUserItems){
			if(dto.isRestrictionFlg()){
				mailRecList.add(dto.getHaUserMail());
			}
		}
		// 拘束したいユーザがいなかったらエラー
		if(mailRecList.size() == 0){
			throw new SRuntimeException( "Wapp1524" );
		}
		// 本文生成
		StringBuilder sb = new StringBuilder();
		// 空き時間の検索をしていなかったらエラー
		if(page.candidatureItems.size() == 0){
			throw new SRuntimeException( "Eapp1523" );
		}
		for(RestrictionHaUserDto dto:page.candidatureItems){
			sb.append( "第" + dto.getCandidatureNo() + "候補:" + dto.getCandidatureDate() + "  " + dto.getCandidatureTime() + "\n" );
		}
		// 本文設定
		String text =
			String.format(
					this.hmCommonLogic.getStrParam(null, null, "schedule.invitation.body"),
					sb.toString()
			) ;
		// 送信情報を設定
		this.hmMailSender.setSendMailInfo(
				this.hmCommonLogic.getStrParam(null, null, "schedule.invitation.title"),	// 件名
				text,																		// 内容
				mailRecList, 																// 宛先(TO)
				null,																		// 宛先(CC)
				null,																		// 宛先(BCC)
				hmCommonLogic.getStrParam(null, null, "webmaster.address"),						 			// 送信者アドレス
				page.getHansokuUserDto().getHaUserName(), 									// 送信者名
				null,																		// 添付ファイル
				null,
				false,
				null,
				null
		);
		// 送信
		this.hmMailSender.send();
		// 完了メッセージ
		FacesMessageUtil.addInfoMessage("Iapp1521");
	}
	/**
	 * スケジュール空き時間検索
	 * @param page
	 * @param time
	 * @param startTime
	 * @param strings
	 * @return
	 */
	public Timestamp getTime( Hmma05203Page page,Integer time,Timestamp startTime,String[] strings ){
		// 時間
		Timestamp cnt = null;
		Timestamp startTimestamp = startTime;
		Timestamp endTimestamp = null;
		// スケジュール検索
		while ( true ){
			endTimestamp = new Timestamp( startTimestamp.getTime() + ( time - 1 ) * 1000 * 60 );
			cnt = this.scheduleDao.selectRestriction(
					page.getHansokuUserDto().getCompanyCd(),
					strings,
					startTimestamp,
					endTimestamp );
			// 検索結果がnullならループを抜ける
			if( cnt == null ){
				break;
			}else{
				startTimestamp = cnt;
			}
		}
		return startTimestamp;
	}
}
