package jp.co.groony.hm.batch.statical.hmma.hmma000;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.mail.internet.ParseException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.mail.MailUtility;
import jp.co.groony.util.GrStr;

import org.apache.log4j.Logger;


/**
 * ログインロックの解除タスク
 * 
 * ログイン画面からroot@hm-dev.groony.jpへメール送信すると実行される
 * DBのロックフラグを解除し、送信ユーザへアカウント情報へメールする 
 * 
 * @author ikemoto
*/
public class Hmma00003STask extends HmSTask{
	
	/**
	 * 子クラス用のロガー
	 */
    private static Logger clog = Logger.getLogger(Hmma00003STask.class);

	/**
	 * ユーザテーブルDAO
	 */
	public HansokuUserDao hansokuUserDao;
	
	/**
	 * メール送信処理クラス
	 */
	public HmMailSender hmMailSender;
	
	/**
	 * タスクメイン処理
	 * 
	 */
	public void executeTask() throws IOException, ParseException {
		
		clog.info("[executeTask]TASK MAIN START");
		
		String line;
		//line = "Subject: LOGIN_LOCK_CANCEL_SUBJECT[93:h.ikemoto@groony.co.jp]";
		//line = "Received: from digital-w.com (ns.groony.jp [124.34.250.34])";
		
		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
   		Pattern p = Pattern.compile(".*" + HmConst.LOGIN_LOCK_CANCEL_SUBJECT + ".*");
		while((line = in.readLine()) != null) {
			
			line = MailUtility.decodeText(line);
            Matcher m = p.matcher(line);
    		
   			//clog.info("line=" + line);
   			
    		if (m.matches()) {
    			
    			int sIdx = line.indexOf("[");
    			int eIdx = line.lastIndexOf("]");
    			String buf = line.substring(sIdx+1, eIdx);
    			String companyCd = buf.substring(0, buf.indexOf(":"));
    			String mailAdress = buf.substring(buf.indexOf(":")+1, buf.length());
    			
    			//clog.info("companyCd=" + companyCd);
    			//clog.info("mailAdress=" + mailAdress);
    				
    			//会社コードがなければ終了
    			if (GrStr.isBlank(companyCd)) {
    				clog.info("[executeTask]NO COMPANY_CD TASK END");
    				in.close();
    				return;
    			}
        		// サーバ情報設定
        		this.hmMailSender.setSmtpSvrInfo();
        		
        		//利用会社担当者への送信
        		List<String> mailRecList = new ArrayList<String>();
        		//宛先
        		mailRecList.add(mailAdress);
        		String mfText = this.hmMailSender.hmCommonLogic.getStrParam(null, null, "hmma00003.login.lock.text");
        		
    			List<HansokuUserDto> userList = hansokuUserDao.selectAdminUserByMailAdress(new Integer(companyCd), mailAdress);
    			for( HansokuUserDto uDto : userList ) {
        			//ロック解除
        			userUnLock(new Integer(companyCd), uDto.getHaUserId());
        			
        			String mt = String.format(mfText, uDto.getHaUserName(), uDto.getHaUserMail(), uDto.getHaUserId(), uDto.getHaPass());
        			//アカウント情報の返信
            		// 送信情報を設定
            		this.hmMailSender.setSendMailInfo(
            				this.hmMailSender.hmCommonLogic.getStrParam(null, null, "hmma00003.login.lock.subject") ,	// 件名
            				mt,																				// 内容
            				mailRecList, 																		// 宛先
            				this.hmMailSender.hmCommonLogic.getStrParam(null, null, "webmaster.address"), 					// 送信者アドレス
            				this.hmMailSender.hmCommonLogic.getStrParam(null, null, "webmaster.address"), 	// 送信者名
            				null,																				// 添付ファイル
            				null, null);
            		// 送信
            		this.hmMailSender.send();
    			}
    			clog.info("[executeTask]UN LOCK TASK END");
    			in.close();
    			return;
    		}	
		
        }
        
		clog.info("[executeTask]NO MATCHES TASK END");
		in.close();
		
	}
	
	/**
	 * ロック解除処理
	 *
	 */
	public void userUnLock(Integer companyCd, String haUserId) throws IOException {
		
		clog.info("■■■■■ユーザロック解除START■■■■■");
		
		
		hansokuUserDao.updateHaLoginLockFlg( companyCd, haUserId, false );
		
		clog.info("■■■■■ユーザロック解除END■■■■■");
	}
	
    /**
     * 例外ログ出力
     */
    protected void exceptionPrint( Exception e ){
    	clog.error("############################################################");
    	clog.error(e);
        StackTraceElement elements[] = e.getStackTrace();
        for (int i=0, n=elements.length; i<n; i++) {
        	clog.error(elements[i].getFileName() + ":" + elements[i].getLineNumber() + " ==> " +
                elements[i].getMethodName()+"()");
        }
        clog.error("############################################################");
    }
}