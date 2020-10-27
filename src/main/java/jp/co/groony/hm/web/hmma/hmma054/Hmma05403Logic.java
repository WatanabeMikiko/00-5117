/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma054;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.DailyReportDao;
import jp.co.groony.hm.dao.DailyReportTaskDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dto.DailyReportDto;
import jp.co.groony.hm.dto.DailyReportTaskJsonDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.HeaderFooter;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.BaseFont;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;





/**
 * 日報情報PDF出力 ロジック
 * @author ootsubo
 *
 */
public class Hmma05403Logic extends Hmma054Logic {
	
/*----------------------------------------------*/
/* 定数											*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 日報（日単位情報）TBL DAO
	 */
	public DailyReportDao dailyReportDao;
	
	/**
	 * 日報（報告タスク単位情報）TBL DAO
	 */
	public DailyReportTaskDao dailyReportTaskDao;
	
	/**
	 * 販促ユーザTBL DAO
	 */
	public HansokuUserDao hansokuUserDao;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 日報情報PDF出力
	 *
	 */
	public void outputReportPdf( final Hmma05403Page page ) throws DocumentException, IOException, ParseException {
		
		// 出力用のStreamをインスタンス化
		ByteArrayOutputStream byteout = new ByteArrayOutputStream();

		// 文書オブジェクトを生成
		// ページサイズを設定
		Document doc = new Document( PageSize.A4, 50, 50, 50, 50 );

		// アウトプットストリームをPDFWriterに設定
		PdfWriter pdfwriter = PdfWriter.getInstance( doc, byteout );
		pdfwriter.isPaused();

		/* フォント設定部 */
		// (ゴシック15pt(太字)
		Font font_header =
			new Font( BaseFont.createFont( "HeiseiKakuGo-W5", "UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED ), 15, Font.BOLD );
		// ゴシック11pt
		Font font_g11 =
			new Font( BaseFont.createFont( "HeiseiKakuGo-W5", "UniJIS-UCS2-H", BaseFont.NOT_EMBEDDED ), 11 );

		// 出力するPDFに説明を付与
		doc.addAuthor( page.getHansokuUserDto().getHaUserName() ); 
		doc.addSubject( "日報" );

		// ヘッダー設定
		Timestamp timestamp = GrDate.strToTimestamp( page.selectedDate, "yyyy,MM,dd" );
		String[] dates = page.selectedDate.split( "," );
		StringBuffer sb = new StringBuffer();
		sb.append( dates[0] + "年" );
		sb.append( dates[1] + "月" );
		sb.append( dates[2] + "日" );
		sb.append( "(" + GrDate.getDayOfWeek( timestamp ) + ")" );
		HeaderFooter header = 
			new HeaderFooter( new Phrase( sb.toString(), font_header ), false );
		header.setAlignment( Element.ALIGN_CENTER );
		doc.setHeader( header );
		// フッター設定
		HeaderFooter footer = 
			new HeaderFooter( new Phrase( "--" ), new Phrase( "--" ) );
		footer.setAlignment( Element.ALIGN_CENTER );
		footer.setBorder( Rectangle.NO_BORDER );
		doc.setFooter( footer );

		// 文章の出力を開始
		doc.open(); 
		
		// 日報情報取得
		DailyReportDto dailyReportDto = this.getDailyReport( page );
		List<DailyReportTaskJsonDto> drtJsonList = new ArrayList<DailyReportTaskJsonDto>();
		if( null != dailyReportDto ) {
			drtJsonList = this.getDailyReportTaskList( page, dailyReportDto.getReportCd() );
		}
		// ユーザ情報取得
		HansokuUserDto targetUserDto = this.getTargetUserDto( page );

		// ユーザ情報
		StringBuffer sbName = new StringBuffer();
		if( false == GrStr.isBlank( targetUserDto.getHaUserGrpName() ) ) {
			sbName.append( targetUserDto.getHaUserGrpName() + "：" );
		}
		sbName.append( targetUserDto.getHaUserName() );
		Paragraph para_1 = new Paragraph( sbName.toString(), font_g11 );
		para_1.setAlignment( Element.ALIGN_RIGHT );
		doc.add( para_1 );
		doc.add( new Paragraph( "\n" ) );
		
		String attendanceTime = GrDate.timeToStr( dailyReportDto.getDrAttendanceTime(), "HH時mm分" );
		String goHomeTime = GrDate.timeToStr( dailyReportDto.getDrGoHomeTime(), "HH時mm分" );
		attendanceTime = attendanceTime == null ? "" : attendanceTime;
		goHomeTime = goHomeTime == null ? "" : goHomeTime;
		Paragraph para_2 = new Paragraph( "出勤時間：" + attendanceTime + "  " + "退勤時間：" + goHomeTime, font_g11 );
		para_2.setAlignment( Element.ALIGN_RIGHT );
		doc.add( para_2 );
		doc.add( new Paragraph( "\n" ) );
		
		// 日報タスク一覧
		PdfPTable tableReportTask = new PdfPTable ( 4 );
		tableReportTask.setWidthPercentage( 100 );
		int table_width_task[] = { 15, 20, 20, 45 };
		tableReportTask.setWidths( table_width_task );
		PdfPCell hcellHead1 = new PdfPCell( new Phrase( "時間", font_g11 ) );
		hcellHead1.setBackgroundColor( new Color( 180, 180, 180 ) );
		PdfPCell hcellHead2 = new PdfPCell( new Phrase( "行動区分", font_g11 ) );
		hcellHead2.setBackgroundColor( new Color( 180, 180, 180 ) );
		PdfPCell hcellHead3 = new PdfPCell( new Phrase( "会った人", font_g11 ) );
		hcellHead3.setBackgroundColor( new Color( 180, 180, 180 ) );
		PdfPCell hcellHead4 = new PdfPCell( new Phrase( "内容", font_g11 ) );
		hcellHead4.setBackgroundColor( new Color( 180, 180, 180 ) );
		tableReportTask.addCell( hcellHead1 );
		tableReportTask.addCell( hcellHead2 );
		tableReportTask.addCell( hcellHead3 );
		tableReportTask.addCell( hcellHead4 );
		for( DailyReportTaskJsonDto dailyReportTaskJsonDto : drtJsonList ) {
			
			PdfPCell hcellTime = 
				new PdfPCell( new Phrase( dailyReportTaskJsonDto.getDrtTaskTimeStrHour() + "時間 " + dailyReportTaskJsonDto.getDrtTaskTimeStrMinute() + "分", font_g11 ) );
			PdfPCell hcellActionKbn = 
				new PdfPCell( new Phrase( dailyReportTaskJsonDto.getDrtActionKbnStr(), font_g11 ) );
			
			String meetingPerson = "";
			if( null != dailyReportTaskJsonDto.getDrtMeetingKokyakuCd() ) {
				meetingPerson = dailyReportTaskJsonDto.getDrtMeetingKokyakuStr();
			} else if( false == GrStr.isBlank( dailyReportTaskJsonDto.getDrtMeetingPerson() ) ) {
				meetingPerson = dailyReportTaskJsonDto.getDrtMeetingPerson();
			}
			PdfPCell hcellMeetingPerson = 
				new PdfPCell( new Phrase( meetingPerson, font_g11 ) );
			
			PdfPCell hcellText = 
				new PdfPCell( new Phrase( dailyReportTaskJsonDto.getDrtText(), font_g11 ) );
			
			tableReportTask.addCell( hcellTime );
			tableReportTask.addCell( hcellActionKbn );
			tableReportTask.addCell( hcellMeetingPerson );
			tableReportTask.addCell( hcellText );
		}
		doc.add( tableReportTask );
		
		doc.add( new Paragraph( "\n" ) );
		
		// 報告事項・フィードバック
		PdfPTable tableReport = new PdfPTable ( 1 );
		tableReport.setWidthPercentage( 100 );
		// 報告事項
		PdfPCell hcellTextHead = new PdfPCell( new Phrase( "報告事項", font_g11 ) );
		hcellTextHead.setHorizontalAlignment( Element.ALIGN_CENTER );
		hcellTextHead.setBackgroundColor( new Color( 180, 180, 180 ) );
		tableReport.addCell( hcellTextHead );
		PdfPCell hcellText = new PdfPCell( new Phrase( dailyReportDto.getDrText(), font_g11 ) );
		tableReport.addCell( hcellText );
		// フィードバック
		PdfPCell hcellResponseHead = new PdfPCell( new Phrase( "フィードバック", font_g11 ) );
		hcellResponseHead.setHorizontalAlignment( Element.ALIGN_CENTER );
		hcellResponseHead.setBackgroundColor( new Color( 180, 180, 180 ) );
		tableReport.addCell( hcellResponseHead );
		PdfPCell hcellResponse = new PdfPCell( new Phrase( dailyReportDto.getDrResponse(), font_g11 ) );
		tableReport.addCell( hcellResponse );
		doc.add( tableReport );

		// 文章の出力を終了
		doc.close();

		// ブラウザへのデータを送信
		// (出力するコンテキストタイプにPDFを指定)
		this.response.setContentType( "application/pdf; name=hmma05403.pdf" );
		response.setHeader("Content-Disposition", "inline; filename=hmma05403.pdf"); 
		this.response.setContentLength( byteout.size() );
		OutputStream out = this.response.getOutputStream();
		out.write( byteout.toByteArray() );
		out.close();
	}
	
	/**
	 * 日報情報取得
	 * @return
	 */
	private DailyReportDto getDailyReport( final Hmma05403Page page ) {
		
		return this.dailyReportDao.selectByDrDate(
				page.getHansokuUserDto().getCompanyCd(), 
				page.targetHaUserId, 
				GrDate.strToTimestamp( page.selectedDate, "yyyy,M,d" ) );
	}
	
	/**
	 * 日報タスク情報取得
	 * @return
	 */
	private List<DailyReportTaskJsonDto> getDailyReportTaskList( final Hmma05403Page page, final BigDecimal reportCd ) {
		
		return this.dailyReportTaskDao.selectByReportCd(
				page.getHansokuUserDto().getCompanyCd(), 
				page.targetHaUserId, 
				reportCd );
	}
	
	/**
	 * 日報タスク情報取得
	 * @return
	 */
	private HansokuUserDto getTargetUserDto( final Hmma05403Page page ) {
		
		return this.hansokuUserDao.selectById2( 
				page.getHansokuUserDto().getCompanyCd(), 
				page.targetHaUserId );
	}
}
