/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma055;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;

import org.seasar.framework.exception.SRuntimeException;

import ch.ethz.ssh2.Connection;
import ch.ethz.ssh2.Session;



/**
 * ML編集
 * @author shimajiri;2010/06/21
 *
 */
public class Hmma05503Logic extends Hmma055Logic{

	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * ログ一覧取得
	 * @author shimajiri;2010/06/21
	 * @param companyCd
	 * @param mlName
	 * @param day
	 * @param searchContributor
	 * @param searchSubject
	 * @param prevPageId
	 * @return
	 */
	public List<MailLogDto> getMailLogList(String mlName,String day,String searchContributor,String searchSubject,String prevPageId){
		List<MailLogDto> list = new ArrayList<MailLogDto>();
		// データ取得用各メソッド呼び出し
		String subject = this.getSubject(mlName,day);
		/*---仕様勘違いのためコメントアウト：2010/07/01----*/
//		String date = author;

		List<String> sub = new ArrayList<String>();
		/*---仕様勘違いのためコメントアウト：2010/07/01----*/
//		List<String> days = new ArrayList<String>();
		List<String> contributor = new ArrayList<String>();
		List<String> pageName = new ArrayList<String>();

		// 件名
		if(subject != null){
			String num = null;
			for(int cnt = 0;cnt < subject.split("\n").length;cnt++){
				String s = subject.split("\n")[cnt];
				//
				if(s.matches("<!--.*")){

					String[] len = s.substring(s.indexOf("<!--") + 5, s.indexOf(" -->")).split("-");
					Integer number = len.length - 1;
					num = number.toString();
				}
				if(s.matches(".*<A HREF=.*html.*")){
					String su = s.substring(s.indexOf("l\">[")+3);
					String supe = "";
					//
					for(int i = 0;i < Integer.parseInt(num);i++){
						supe += "&nbsp;&nbsp;&nbsp;&nbsp;";
					}

					pageName.add(s.substring(s.indexOf("F=\"")+3,s.indexOf("l")+1));
					sub.add( supe + su );
				}
			}
			/*---仕様勘違いのためコメントアウト：2010/07/01----*/
//			sub = this.sort(sub);
//			Collections.sort(pageName);
		}
		// 投稿者
		if(subject != null){
			String[] au = subject.split("\n");

			for(int cnt = 0;cnt < au.length;cnt++){
				String con = au[cnt].replace(" ", "");

				if(con.matches(".* <I>.*")){
					continue;
				}
				if(con.matches("<I>.*")){

					contributor.add(con.replace("<I>", ""));
				}
				/*---仕様勘違いのためコメントアウト：2010/07/01----*/
//				String d = date.split("\n")[cnt];
//
//				if(d.matches("From .*")){
//					String[] date2 = d.split(" ");
//					String date3 = GrDate.getMonthNumeric(date2[6]);
//
//					if(!date2[7].equals("")){
//						days.add( date2[9] + "/" + date3 + "/" + date2[7] + "(" + this.getDayOfWeekJpn(date2[5].toLowerCase()) + ")" + date2[8] );
//					}else{
//						days.add( date2[10] + "/" + date3 + "/" + date2[8] + "(" + this.getDayOfWeekJpn(date2[5].toLowerCase()) + ")" + date2[9] );
//					}
//				}
			}
		}
		// リスト作成
		for(int cnt = 0;cnt < sub.size() ;cnt++){
			MailLogDto dto = new MailLogDto();
			dto.setContributor(contributor.get(cnt));

			/*---仕様勘違いのためコメントアウト：2010/07/01----*/
//			dto.setDate(days.get(cnt));

			dto.setSubject(sub.get(cnt));
			dto.setPageName(pageName.get(cnt));
			list.add(dto);
		}
		// 検索結果用リスト
		List<MailLogDto> list2 = new ArrayList<MailLogDto>();
		// 検索
		for(MailLogDto dto :list){

			if(searchContributor != null && dto.getContributor().indexOf(searchContributor) > -1){
				// 差出人が入っている
				if(searchSubject != null && dto.getSubject().replace("&nbsp;", "").indexOf(searchSubject) > -1){
					list2.add(dto);
				}else if(searchSubject == null){
					list2.add(dto);
				}
			}else if(searchSubject != null && dto.getSubject().indexOf(searchSubject) > -1){
				// 件名が入っている
				if(searchContributor != null && dto.getContributor().indexOf(searchContributor) > -1){

					list2.add(dto);
				}else if( searchContributor == null ){
					list2.add(dto);
				}
			}else if(searchContributor == null && searchSubject == null){

				list2.add(dto);
			}
		}
		// 検索結果リストが０件だったらエラー
		if(list2.size() == 0 && prevPageId.equals("hmma05503.html")){
			throw new SRuntimeException("Eapp1555");
		}

		if( list2.size() != 0 ){
			return list2;
		}else{
			return list;
		}
	}

	/**
	 * 件名取得
	 * @author shimajiri;2010/06/21
	 * @param mlName
	 * @param date
	 */
	public String getSubject(String mlName,String date){
		String res = null;

		String[] date2 =  date.split("/");
		try{
			res = this.doProc("cat /var/lib/mailman/archives/private/" + mlName + "/"+date2[0]+"-"+this.getMonthString(date2[1])+"/thread.html");
		}catch(IOException e){
			e.printStackTrace();
		}
		return res;

	}

	/*---仕様勘違いのためコメントアウト：2010/07/01----*/
//	/**
//	 * 投稿者取得
//	 * @author shimajiri;2010/06/21
//	 * @param mlName
//	 */
//	public String getAuthor(String mlName,String date){
//		String res = null;
//
//		String[] date2 =  date.split("/");
//		try{
//			res = this.doProc("cat /var/lib/mailman/archives/private/" + mlName + "/"+date2[0]+"-"+this.getMonthString(date2[1])+"/thread.html");
//		}catch(IOException e){
//			e.printStackTrace();
//		}
//		return res;
//
//	}

	/**
	 * 仮想PCのコマンドを実行
	 * @author shimajiri;2010/06/21
	 * @param command
	 * @throws IOException
	 */
	public String doProc(String command) throws IOException {
		// connect & login
		// ホスト名設定
		Connection conn = new Connection(this.hmCommonLogic.getStrParam(null,null, HmConst.HMMA_ML_LIST_HOST ) );
		String res = null;
		try{
			// ホストに接続
			conn.connect();
			// ユーザ名とパスワードで接続確認
			boolean result = conn.authenticateWithPassword(this.hmCommonLogic.getStrParam(null,null, HmConst.HMMA_ML_LIST_USER ) , this.hmCommonLogic.getStrParam(null,null, HmConst.HMMA_ML_LIST_PASSWORD ) );

			if (result) {
				// exec "ls -l"
				Session session = conn.openSession();
				// コマンド実行
				session.execCommand( command );

				// コマンド内で戻り値ある時
				res = this.streamToString( session.getStdout() );
				if(res == null ){
					res = this.streamToString(session.getStderr());
				}
				session.close();
			}
			conn.close();
		}catch(IOException e){
			e.printStackTrace();
		}finally{

			conn.close();
		}
		return res;
	}

	/**
	 * 年リスト
	 * @author shimajiri;2010/06/22
	 * @param farstYear
	 * @return
	 */
	public List<FormListDto> getYear(String farstYear){
		List<FormListDto> list = new ArrayList<FormListDto>();
		Integer year = Integer.parseInt(farstYear);
		for(Integer cnt = year;cnt <= year + 10;cnt++){
			FormListDto formListDto = new FormListDto(cnt.toString(),cnt.toString());
			list.add(formListDto);
		}
		return list;
	}

	/**
	 * 月リスト
	 * @author shimajiri;2010/06/22
	 * @return
	 */
	public List<FormListDto> getDay(){
		List<FormListDto> list = new ArrayList<FormListDto>();
		for(Integer cnt = 1;cnt <= 12;cnt++){
			String day = cnt.toString();
			// 0埋め
			day = cnt < 10 ? "0" + day:day;
			FormListDto formListDto = new FormListDto(day,day);
			list.add(formListDto);
		}
		return list;
	}

	/**
	 * 数値から月の略称を取得する
	 * @author shimajiri;2010/06/22
	 * @param month
	 * @return
	 */
	public String getMonthString( String month ) {

		if( null == month ) {
			return null;
		}
		String res = null;
		if( "01".equals( month ) ) {
			res =  "January";
		} else if( "02".equals( month ) ) {
			res =  "February";
		} else if( "03".equals( month ) ) {
			res =  "March";
		} else if( "04".equals( month ) ) {
			res =  "April";
		} else if( "05".equals( month ) ) {
			res =  "May";
		} else if( "06".equals( month ) ) {
			res =  "June";
		} else if( "07".equals( month ) ) {
			res =  "July";
		} else if( "08".equals( month ) ) {
			res =  "August";
		} else if( "09".equals( month ) ) {
			res =  "September";
		} else if( "10".equals( month ) ) {
			res =  "October";
		} else if( "11".equals( month ) ) {
			res =  "November";
		} else if( "12".equals( month ) ) {
			res =  "December";
		}
		return res;
	}

	/**
	 * 英語曜日(省略表示)から日本語曜日に変換
	 * @author shimajiri;2010/07/01
	 * @param dowe:英語曜日(省略表示:doweはDay Of Week Englishの略)
	 * @return
	 */
	public String getDayOfWeekJpn(String dowe){
		if( null == dowe ) {
			return null;
		}

		String res = null;
		if ( dowe.equals("sun") ) {
			res =  "日";
		}else if ( dowe.equals("mon") ) {
			res =  "月";
		}else if ( dowe.equals("tue") ) {
			res =  "火";
		}else if ( dowe.equals("wed") ) {
			res =  "水";
		}else if ( dowe.equals("thu") ) {
			res =  "木";
		}else if ( dowe.equals("fri") ) {
			res =  "金";
		}else if ( dowe.equals("sat") ) {
			res =  "土";
		}
		return res;
	}

	/*---仕様勘違いのためコメントアウト：2010/07/01----*/
//	/**
//	 * 件名並び替え
//	 * @author shimajiri;2010/06/23
//	 * @param list
//	 * @return
//	 */
//	public List<String> sort(List<String> list){
//		// 戻り値用リスト
//		List<String> resList = new ArrayList<String>();
//
//		// 並び替えようリスト
//		List<Integer> numList = new ArrayList<Integer>();
//
//		// 数値の取得(ML番号)
//		for(String str : list){
//			numList.add(Integer.parseInt(str.substring(str.indexOf(":")+1,str.indexOf("]"))));
//		}
//		// 数値を辞書的に並び替え
//		Collections.sort(numList);
//
//		// 並び替えた数値とML番号の同じものを戻り値用リストに追加していく。
//		for(Integer num :numList){
//			for(String str:list){
//
//				if(Integer.parseInt(str.substring(str.indexOf(":")+1,str.indexOf("]"))) == num){
//
//					resList.add(str);
//				}
//			}
//		}
//		return resList;
//	}
}
