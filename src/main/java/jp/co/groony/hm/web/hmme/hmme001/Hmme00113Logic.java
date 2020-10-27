package jp.co.groony.hm.web.hmme.hmme001;

import java.io.IOException;

import jp.co.groony.hm.dto.EcPropertyDto;
import jp.co.groony.hm.web.hmme.HmmeLogic;

/**
 *  ECサイト － プライバシーポリシー ロジック
 *
 * @author ikemoto
 *
 */
public class Hmme00113Logic extends HmmeLogic {

	/**
	 * プライバシーポリシーの取得
	 *
	 * @param page
	 * @param companyCd
	 * @param officeCd
	 * @return
	 * @throws IOException
	 */
	public void setPagePrivacyPolicy(Hmme00113Page page, Integer companyCd, Integer officeCd) {

		EcPropertyDto ecPropertyDto = ecPropertyDao.selectById(companyCd, officeCd);

		if (ecPropertyDto == null) {
        	page.ecpPrivacyPolicy = null;
			return;
		}

    	//プライバシーポリシー
    	page.ecpPrivacyPolicy = ecPropertyDto.getEcpPrivacyPolicy();
	}

}
