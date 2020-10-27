/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma000;


import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;
import jp.co.groony.hm.web.hmma.logic.HmmaCommonLogic;

import org.seasar.framework.exception.SRuntimeException;

/**
 * ログインロック解除メール送信ロジック
 * @author ikemoto
 *
 */
public class Hmma00002Logic extends HmmaLogic {
	
	/**
	 * メール送信処理クラス
	 */
	public HmMailSender hmMailSender;
	
	/**
	 * 共通DAO
	 */
	public HansokuUserDao hansokuUserDao;

	/**
	 * HMMAシステム共通ロジック
	 */
	public transient HmmaCommonLogic hmmaCommonLogic;
	
	/**
	 * メール送信
	 */
	public void mailSend(Integer companyCd, String haUserMail) {
		
		//メールアドレスが登録されているものか確認
		List<HansokuUserDto> huDto = hansokuUserDao.selectAdminUserByMailAdress(companyCd, haUserMail);
		if (huDto == null || huDto.size() == 0) {
    		throw new SRuntimeException("Eapp1001");
		}
		
		// サーバ情報設定
		this.hmMailSender.setSmtpSvrInfo();
		
		//利用会社担当者への送信
		List<String> mailRecList = new ArrayList<String>();
		//宛先
		mailRecList.add(this.hmCommonLogic.getStrParam(null, null, "hmma00000.login.lock.cancel.mail.address"));
		// 送信情報を設定
		this.hmMailSender.setSendMailInfo(
				HmConst.LOGIN_LOCK_CANCEL_SUBJECT + "[" + companyCd + ":" + haUserMail + "]" ,	// 件名
				"",																				// 内容
				mailRecList, 																		// 宛先
				this.hmCommonLogic.getStrParam(null, null, "webmaster.address"), 					// 送信者アドレス
				this.hmCommonLogic.getStrParam(null, null, "webmaster.address"), 	// 送信者名
				null,																				// 添付ファイル
				null, null);
		// 送信
		this.hmMailSender.send();
		
	}
}
