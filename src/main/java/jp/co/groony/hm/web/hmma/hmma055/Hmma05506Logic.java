/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma055;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.dto.HansokuUserDto;

import org.seasar.framework.exception.SRuntimeException;




/**
 * メール内容確認画面
 * @author shimajiri;2010/07/08
 *
 */
public class Hmma05506Logic extends Hmma055Logic{

	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/
	/**
	 * メール送信処理クラス
	 */
	public HmMailSender hmMailSender;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 送信：テキスト形式
	 * @author shimajiri;2010/07/08
	 * @param page
	 */
	public void senderMailText(Hmma05506Page page) throws IOException{
		// 宛先
		List<String> goToMail = new ArrayList<String>();
		goToMail.add(page.mailSenderAdd);
//		goToMail.add("shimajiri@groony.co.jp");
		// cc
		List<String> goCcToMail = new ArrayList<String>();
		if(page.carbonCopyAdd != null){
			String[] ccAdd = page.carbonCopyAdd.split(";");
			for(String add:ccAdd){
				goCcToMail.add(add);
			}
		}
		// bcc
		List<String> goBccToMail = new ArrayList<String>();
		if(page.brankCarbonCopyAdd != null){
			String[] bccAdd = page.brankCarbonCopyAdd.split(";");
			for(String add:bccAdd){
				goBccToMail.add(add);
			}
		}

		// サーバ情報設定
//		this.hmMailSender.setSmtpSvrInfo();
		// 2010/07/15 送信エラーのためコメントアウト;shimajiri
		// サーバ情報設定/
		this.hmMailSender.setSmtpSvrInfo(
		page.hmProp.rPropStr(HmConst.HMMA_ML_LIST_HOST),
		page.hmProp.rPropStr(HmConst.HMMA_ML_LIST_USER),
		page.hmProp.rPropStr(HmConst.HMMA_ML_LIST_PASSWORD),
		"25",
		"false",
		HmConst.CONTENT_TYPE_PLAIN,
		true);
		// 添付ファイル設定
		List<String> attaList = new ArrayList<String>();
		if( null != page.attachFileNameItems ) {
			for( String fileName : page.attachFileNameItems ) {

				String filePath = this.getAttachFilePath( page.attachFileNameHt, fileName ,page.getHansokuUserDto());
				if( null == filePath ) {
					continue;
				}
				attaList.add( filePath );
			}
		}

		// メール情報
		this.hmMailSender.setSendMailInfo(
				(page.sendSubject == null ? "(無題)" :page.sendSubject),					// 件名
				page.smdBodyText.replace("<pre>", "").replace("</pre>", "") ,				// 内容
				goToMail,				 													// 宛先(TO)
				goCcToMail,																	// 宛先(CC)
				goBccToMail,																// 宛先(BCC)
				hmCommonLogic.getStrParam(null, null, "webmaster.address"),								 	// 送信者アドレス
				page.getHansokuUserDto().getHaUserName(),									// 送信者名
				attaList,																	// 添付ファイル
				null,
				false,
				page.inReplyTo,																//
				page.referencesId															//
		);
		// 送信
		try {
			this.hmMailSender.send();
		} catch( Exception e ) {
			page.closeFlg = false;
			e.printStackTrace();
			throw new SRuntimeException("Eapp1556");
		}
	}

	/**
	 * 送信：HTML形式
	 * @author shimajiri;2010/07/08
	 * @param page
	 */
	public void senderMailHtml(Hmma05506Page page) throws IOException{
		// 宛先
		List<String> goToMail = new ArrayList<String>();
//		goToMail.add(page.mailSenderAdd);
		goToMail.add("shimajiri@groony.co.jp");
		// cc
		List<String> goCcToMail = new ArrayList<String>();
		if(page.carbonCopyAdd != null){
			String[] ccAdd = page.carbonCopyAdd.split(";");
			for(String add:ccAdd){
				goCcToMail.add(add);
			}
		}
		// bcc
		List<String> goBccToMail = new ArrayList<String>();
		if(page.brankCarbonCopyAdd != null){
			String[] bccAdd = page.brankCarbonCopyAdd.split(";");
			for(String add:bccAdd){
				goBccToMail.add(add);
			}
		}

		// サーバ情報設定
//		this.hmMailSender.setSmtpSvrInfo();
		// 2010/07/15 送信エラーのためコメントアウト;shimajiri
		this.hmMailSender.setSmtpSvrInfo(
//				page.hmProp.rPropStr(HmConst.HMMA_ML_LIST_HOST),
//				page.hmProp.rPropStr(HmConst.HMMA_ML_LIST_USER),
//				page.hmProp.rPropStr(HmConst.HMMA_ML_LIST_PASSWORD),
//				"25",
//				"false",
				"mail.groony.co.jp","shimajiri.groony.co.jp","shimajiri123","25","false",
				HmConst.CONTENT_TYPE_HTML,
				true
		);

		// 添付ファイル設定
		List<String> attaList = new ArrayList<String>();
		if( null != page.attachFileNameItems ) {
			for( String fileName : page.attachFileNameItems ) {

				String filePath = this.getAttachFilePath( page.attachFileNameHt, fileName ,page.getHansokuUserDto());
				if( null == filePath ) {
					continue;
				}
				attaList.add( filePath );
			}
		}

		String sendText = page.smdBodyHtml == null ? "" : page.smdBodyHtml;
		// HTML内のファイルパスを取得(html内の画像の物理パス)
		page.htmlImgFileList = this.hmCommonLogic.getFilePathFromHtmlImg2( sendText );
		// &amp以下はずす
//		List<String > htmlImg = new ArrayList<String>();
//		for(String res:page.htmlImgFileList){
//			htmlImg.add(res.split("&amp")[0]);
//		}
		sendText = sendText.replace( "../../../../hm_data/", this.hmProp.rPropStr( HmConst.HM_DATA_ROOTURL_PROPKEY ) );

		String imgSrcPath =
			this.hmProp.rPropStr( HmConst.HM_WEBAPP_ROOT_PROPKEY ) +
			"view/hmma/hmma055/hmma05599.html";
		sendText = sendText.replace( imgSrcPath, "hmma05599.html" );
		sendText = sendText.replace( "hmma05599.html?printType=2&amp;dataPath=", this.hmProp.rPropStr( HmConst.HM_DATA_ROOTURL_PROPKEY ) );
		// ２．
		imgSrcPath =
			"/hm/view/hmma/hmma055/hmma05599.html";
		sendText = sendText.replace( imgSrcPath, "hmma05599.html" );
		sendText = sendText.replace( "hmma05599.html?printType=2&dataPath=", this.hmProp.rPropStr( HmConst.HM_DATA_ROOTURL_PROPKEY ) );

//		sendText = this.getHtmlImgPass(sendText);


		// メール情報
		this.hmMailSender.setSendMailInfo(
				(page.sendSubject == null ? "(無題)" :page.sendSubject),					// 件名
				(sendText == null ? "" : sendText),											// 内容
				goToMail,				 													// 宛先(TO)
				goCcToMail,																	// 宛先(CC)
				goBccToMail,																// 宛先(BCC)
//				null,null,
				hmCommonLogic.getStrParam(null, null, "webmaster.address"),								 	// 送信者アドレス
				page.getHansokuUserDto().getHaUserName(),									// 送信者名
				attaList,																	// 添付ファイル
				page.htmlImgFileList,
				false,
				page.inReplyTo,
				page.referencesId
		);

		// 送信
		try {
			this.hmMailSender.send();
		} catch( Exception e ) {
			page.closeFlg = false;
			e.printStackTrace();
			throw new SRuntimeException("Eapp1556");
		}
	}
	/**
	 * 添付ファイルのパスを取得
	 * @param ht
	 * @param fileName
	 * @param haUserDto
	 * @return
	 */
	private String getAttachFilePath( final Hashtable<String, Integer> ht, final String fileName, final HansokuUserDto haUserDto ) {

		try {
			Integer idx = ht.get( fileName );

			String attachFilePath =
				this.hmProp.rPropStr( HmConst.HM_DATA_ROOTDIR_PROPKEY ) + File.separator +
				HmConst.COMPANY_FOLDER_NAME +
				File.separator +
				haUserDto.getCompanyCd() +
				File.separator +
				HmConst.USER_FOLDER_NAME +
				File.separator +
				haUserDto.getHaUserDataDir() +
				File.separator +
				HmConst.SMD_TEMP_FOLDER_NAME +
				File.separator +
				idx +
				File.separator +
				fileName;

			return attachFilePath;

		} catch( Exception ex ) {
			return null;
		}
	}

	/**
	 * htmlメールのImgの&amp以下を外す
	 * @author shimajiri;2010/07/16
	 * @param src
	 * @return
	 */
	private String getHtmlImgPass(String src){
		String[] src2 = src.split(">");
		String res="";
		for(String sendText:src2){

			if(sendText.indexOf("&amp") > -1){
				res += sendText.substring(0,sendText.indexOf("&amp")) + sendText.substring(sendText.indexOf("\" a")) + ">";
			}else{
				res += sendText + ">";
			}
		}
		return res;
	}

}
