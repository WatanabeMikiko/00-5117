/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma014;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.util.GrFile;


/**
 * ユーザ要望確認
 * @author kakuta
 *
 */
public class Hmma01401Logic extends Hmma014Logic {
	
	/**
	 * メール送信処理クラス(DI対象)
	 */
	public HmMailSender hmMailSender;

	
	/**
	 * メール送信
	 * @throws IOException 
	 */
	public void sendMail(final Hmma01401Page page) throws IOException{

		//テキストメール
		this.hmMailSender.setSmtpSvrInfo();
		
		//送信先
		List<String> sendToList = new ArrayList<String>();
		sendToList.add(page.mgSendMadd);
		
		//本文にテスト顧客名埋め込み
		String smgText = page.smgText;
		
		//添付画像ファイルのパス
		List<String> attachFileList = null;
		if(null != page.attachFileNameItems && page.attachFileNameItems.size() > 0){
			
			String attachFile = 
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.COMPANY_FOLDER_NAME + File.separator +
				page.getHansokuUserDto().getCompanyCd() + File.separator +
				HmConst.USRREQ_FOLDER_NAME + File.separator +
				HmConst.USRREQ__IMGTEMP_FOLDER_NAME + "_" + page.getHansokuUserDto().getHaUserId();
			
    		//添付ファイルリスト設定
   			attachFileList = new ArrayList<String>();
       		
			// ファイル名
			String fileName = "";
			
			List<File> dList = GrFile.getFileListInDir( attachFile );
			for(File mgDir : (List<File>) dList){
				//フォルダ内のファイルを取得
				List<File> fList = GrFile.getFileListInDir( attachFile + File.separator + mgDir.getName());
				for(File mgFile : (List<File>) fList){
					fileName = mgFile.getName();
					attachFileList.add(attachFile + File.separator + mgDir.getName() + File.separator + fileName);
				}
			}
		}
				
		//送信情報設定
		this.hmMailSender.setSendMailInfo(
				page.smgTitle, smgText, sendToList, page.mgFromMadd, page.mgFromName, attachFileList, null, null);

		//送信
		this.hmMailSender.send();
		
		//添付ファイル削除
		this.delUsrreqDir( page.getHansokuUserDto() );
	}	
}



		
