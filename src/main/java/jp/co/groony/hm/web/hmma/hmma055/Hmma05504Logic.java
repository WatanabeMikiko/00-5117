/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma055;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import ch.ethz.ssh2.Connection;
import ch.ethz.ssh2.Session;



/**
 * メールログ詳細
 * @author shimajiri;2010/06/22
 *
 */
public class Hmma05504Logic extends Hmma055Logic{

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
	 * メールログ詳細取得
	 * @author shimajiri;2010/06/22
	 * @param mailListName
	 * @param year
	 * @param month
	 * @param pageName
	 * @return
	 */
	public String getMailDetails(String mailListName,String year,String month,String pageName){
		String res = new String();
		try{
			res = this.doProc(
					"cat /var/lib/mailman/archives/private/" +
					mailListName.toLowerCase() + "/" + year + "-" + this.getMonthString(month) + "/" + pageName);
		}catch(IOException e){
			e.printStackTrace();
		}
		return res;
	}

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
				if(!command.matches(".*jpg")){
					res = this.streamToString( session.getStdout() );
					if(res == null ){
						res = this.streamToString(session.getStderr());
					}
				}else{

				}
				session.close();
			}
		}catch(IOException e){
			e.printStackTrace();
		}finally{

			conn.close();
		}
		return res;
	}

	/**
	 * メール本文
	 * @author shimajiri;2010/06/22
	 * @param stringHtml
	 * @return
	 */
	public String getMailBody(String stringHtml){
		String[] body = stringHtml.split("\n");
		int num = 0;
		// 本文開始位置検索
		for(int cnt = 0;cnt < body.length;cnt++){
			if(body[cnt].indexOf("<PRE>") >= 0){
				num = cnt;
				break;
			}
		}
		String res = "";
		// 添付データありのとき
		boolean breFlg = false;
		// 本文生成
		for(int cnt = num;cnt < body.length;cnt++){
			// 電話番号＆メールアドレスのリンクはずし
			if(body[cnt].indexOf("<A HREF=") >= 0){
				String b = body[cnt];

				body[cnt] =
					b.substring( 0, b.indexOf("<A") ) +
					b.substring( b.indexOf("\">") + 2, b.indexOf("</A") ).replace("＠", "@").replace(" @ ", "@") +
					b.substring( b.indexOf("/A>") + 3,b.length() );
			}

			// mailmanの編集画面に行かないようにURLにリンクを付加
			if(body[cnt].indexOf("mailman") == -1){
				res += body[cnt].replaceAll( HmConst.PATTERN_URL, "<a href='$0' target='_blank'>$0</a>") + "\n";
			}else{
				res += body[cnt] + "\n";
			}

			// 本文終了
			if(body[cnt].indexOf("</PRE>")>=0){
				break;
			}
		}
		if(breFlg){
			res += "</PRE>";
		}
		return res;
	}

	/**
	 * 投稿者
	 * @author shimajiri;2010/06/23
	 * @param stringHtml
	 * @return
	 */
	public String getMailContributor(String stringHtml){
		String[] contributor = stringHtml.split("\n");
		String res = "";
		for(String con:contributor){
			// 送信者名
			if(con.indexOf("<B>") >= 0){

				res += con.substring(con.indexOf("B>") + 2,con.indexOf("</B>"));
			}
			// メールアドレス
			if(con.indexOf("TITLE=\"[") >= 0){

				res += "<" + con.substring(con.indexOf("\">") + 2).replace(" ", "").replace("＠", "@") + ">";
				break;
			}
		}
		return res.replace("<", "&lt;").replace(">", "&gt;");
	}

	/**
	 * 投稿日付
	 * @author shimajiri;2010/06/23
	 * @param stringHtml
	 * @return
	 */
	public String getMailPostingDate(String stringHtml){
		String[] postingDate = stringHtml.split("\n");
		String res = null;
		for(String posD:postingDate){
			if( posD.indexOf( "<I>" ) >= 0 ){

				res = posD.substring( posD.indexOf( "<I>" ) + 3,posD.indexOf( "JST</I>" ) ).replace(" ", "");
				break;
			}
		}
		return res;
	}

	/**
	 * 件名
	 * @author shimajiri;2010/06/23
	 * @param stringHtml
	 * @return
	 */
	public String getMailSubject(String stringHtml){
		String[] subject = stringHtml.split("\n");
		String res = null;
		for(String sub:subject){
			if(sub.indexOf("<TITLE>") >= 0){

				res = sub.substring(sub.indexOf("E>") + 2);
				break;
			}
		}
		return res;
	}

	/*-2010/07/06 添付データURLを別表示にする必要がないためコメントアウト-*/
	//	/**
	//	 * 添付データ
	//	 * @author shimajiri;2010/06/23
	//	 * @param stringHtml
	//	 * @return
	//	 */
	//	public String getMailImg(String stringHtml){
	//		String[] imgPass = stringHtml.split("\n");
	//		String res = null;
	//		int cnt = 0;
	//		for(int i = 0; i < imgPass.length;i++){
	//			if( imgPass[i].indexOf("next part") >= 0 ){
	//				cnt = i;
	//				break;
	//			}
	//		}
	//		if(cnt != 0){
	//			for(int i = cnt;i < imgPass.length;i++){
	//				String img = imgPass[i];
	//				if(imgPass[i].indexOf("URL") >= 0){
	//
	//					res = img.substring(img.indexOf("\">")+2,img.indexOf("</A"));
	//					break;
	//				}
	//			}
	//		}
	//		// 添付データの種類がテキストor画像以外のとき
	//		if(		res != null &&
	//				!res.matches(".*jpg") &&
	//				!res.matches(".*txt") &&
	//				!res.matches(".*bmp") &&
	//				!res.matches(".*gif") &&
	//				!res.matches(".*png")){
	//			res = "あり(種類不明なデータ)";
	//		}
	//		return res;
	//	}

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

		if( "01".equals( month ) ) {
			return "January";
		} else if( "02".equals( month ) ) {
			return "February";
		} else if( "03".equals( month ) ) {
			return "March";
		} else if( "04".equals( month ) ) {
			return "April";
		} else if( "05".equals( month ) ) {
			return "May";
		} else if( "06".equals( month ) ) {
			return "June";
		} else if( "07".equals( month ) ) {
			return "July";
		} else if( "08".equals( month ) ) {
			return "August";
		} else if( "09".equals( month ) ) {
			return "September";
		} else if( "10".equals( month ) ) {
			return "October";
		} else if( "11".equals( month ) ) {
			return "November";
		} else if( "12".equals( month ) ) {
			return "December";
		} else {
			return null;
		}
	}

	/**
	 * 次のページIdと件名を取得
	 * @author shimajiri;2010/07/02
	 * @param mailLogList
	 * @param subject
	 * @return
	 */
	public MailLogDto getNextLog(List<MailLogDto> mailLogList,String subject){
		MailLogDto dto = new MailLogDto();
		int index = 0;
		for(MailLogDto logDto:mailLogList){
			String sub = logDto.getPageName();
			index++;
			if(sub.equals(subject)){
				break;
			}
		}
		try{
			dto = mailLogList.get(index + 1);
		}catch(IndexOutOfBoundsException e){
			dto = null;
		}
		return dto;
	}
	/**
	 * 前のページIdと件名を取得
	 * @author shimajiri;2010/07/02
	 * @param mailLogList
	 * @param subject
	 * @return
	 */
	public MailLogDto getPrevLog(List<MailLogDto> mailLogList,String subject){
		MailLogDto dto = new MailLogDto();
		int index = 0;
		for(MailLogDto logDto:mailLogList){
			String sub = logDto.getPageName();
			if(sub.equals(subject)){
				index--;
				break;
			}
			index++;
		}
		try{
			dto = mailLogList.get(index - 1);
		}catch(IndexOutOfBoundsException e){
			dto = null;
		}
		return dto;
	}

	/**
	 * メールの送信先取得
	 * @author shimajiri;2010/07/08
	 * @param mail
	 * @return
	 */
	public String getMailReply(String mail){
		String[] subject = mail.split("\n");
		String res = null;
		for(String sub:subject){
			if(sub.indexOf("mailto:") >= 0){

				res = sub.substring(sub.indexOf("o:") + 2,sub.indexOf("?") );
				break;
			}
		}
		return res;
	}

	/**
	 * 返信元のMessageId取得（In-Reply-To）
	 * @author shimajiri;2010/07/08
	 * @param mail
	 * @return
	 */
	public String getInReplyTo(String mail){
		String[] replyTo = mail.split("\n");
		String res = null;
		for(String repTo:replyTo){
			if(repTo.indexOf("In-Reply-To") >= 0){

				res = repTo.substring(repTo.indexOf("To=") + 3,repTo.indexOf("\">") );
				break;
			}
		}
		return res.replace("%3C", "<").replace("%40", "@").replace("%3E", ">");
	}

}
