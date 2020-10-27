/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma055;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.util.UploadedFile;

import ch.ethz.ssh2.Connection;
import ch.ethz.ssh2.Session;




/**
 * メールログ詳細
 * @author shimajiri;2010/06/22
 *
 */
public class Hmma05505Logic extends Hmma055Logic{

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
	 * References取得
	 * @author shimajiri;2010/07/11
	 */
	public String getReferences(Hmma05505Page page){
		String res = null;

		String yaer = page.year;
		String dayStr = this.getMonthString(Integer.parseInt(page.month) > 9 ? page.month:"0" + page.month);
		// リナックスコマンド発行
		try{
			res = this.doProc("cat /var/lib/mailman/archives/private/" + page.mailListName.toLowerCase() + "/" + yaer + "-" + dayStr + ".txt");
		}catch(Exception e){
			e.printStackTrace();
		}
		String[] spRes = res.split("\n");
		List<String> list = new ArrayList<String>();
		String r = "";
		for(String e :spRes){
			if(e.indexOf("From ") > -1 && GrStr.isBlank(r)==false){
				list.add(r);
				r = "";
			}
			r += e + "\n";
		}
		list.add(r);
		String references = null;
		String messageId = null;
		for(String pri :list ){
			if(page.inReplyTo != null && pri.indexOf(page.inReplyTo) > -1){
				references = pri;
				break;
			}
		}
		// メッセージID取得（referencesに付ける）
		if(references.indexOf("Message-ID: <") > -1){

			String[] temp = references.split("\n");
			for(String meId:temp){
				if(meId.indexOf("Message-ID: <") > -1){

					messageId = meId.substring(meId.indexOf("Message-ID: <") + 12,meId.indexOf(">")+1);
					break;
				}
			}
		}
		// References取得
		if(references.indexOf("References:") > -1){

			String[] temp = references.split("\n");
			for(String refe:temp){
				if(refe.indexOf("References: <") > -1){

					references = refe.substring(refe.indexOf("References: <") + 12,refe.length());
				}

				if(refe.indexOf("\t<") == 0 && refe.indexOf("Message") == -1){
					references += " " + refe.substring(refe.indexOf("<"),refe.length());
				}
			}
		}


		//
		if(references != null && references.indexOf("From") > -1 && GrStr.isBlank(messageId) == false){
			references = messageId;
			return references;
		}else if(references != null && references.indexOf("From") > -1 && GrStr.isBlank(messageId) == true){
			return null;
		}else{
			return references + " " + messageId;
		}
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
	 * html形式メール画像をテンポラリフォルダにアップロードする
	 * @throws IOException、SRuntimeException
	 */
	public String uploadHtmlImage2Smgtmp( final UploadedFile uploadedFile, final String tempDir, final HansokuUserDto huDto ) throws IOException{

		// html画像テンポラリフォルダ作成
		String smdHtmlTempDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
			File.separator +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			huDto.getCompanyCd() +
			File.separator +
			HmConst.MAIL_FOLDER_NAME +
			File.separator +
			HmConst.TEMP_FOLDER_NAME +
			File.separator +
			tempDir +
			File.separator +
			HmConst.MAIL_HTML_IMG_FOLDER_NAME ;

		GrFile.makeDirectory( smdHtmlTempDir );

		String fileName = GrFile.getNoExtencionFileName( uploadedFile.getName() );
		String fileExt = GrFile.getExtention( uploadedFile.getName() );
		String uploadFileName = uploadedFile.getName();
		// 既に同名のファイルが存在する場合は別名でアップロードする。
		int idx = 1;
		while( true == GrFile.isExistFile( smdHtmlTempDir + File.separator + uploadFileName ) ) {
			uploadFileName = fileName + "_" + String.valueOf( idx ) + "." + fileExt;
			idx++;
		}
		// アップロード先パス（書き込み先）
		String wFilePath =
			smdHtmlTempDir +
			File.separator +
			uploadFileName;
		// アップロード
		this.hmCommonLogic.uploadFile( uploadedFile, wFilePath );

		String ret =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			huDto.getCompanyCd() +
			File.separator +
			HmConst.MAIL_FOLDER_NAME +
			File.separator +
			HmConst.TEMP_FOLDER_NAME +
			File.separator +
			tempDir +
			File.separator +
			HmConst.MAIL_HTML_IMG_FOLDER_NAME +
			File.separator +
			GrFile.getFileName( uploadFileName );

		return ret;

	}

}
