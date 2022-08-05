package jp.co.groony.hm.web.hmml.hmml011;

import jp.co.groony.hm.HmConst;

/**
 * セルフ属性登録 顧客住所編集 ロジック
 * 
 * @author shirokawa
 */
public class Hmml01106Logic extends Hmml011Logic {

	public boolean isHmml01106AdditionalMessage(Integer companyCd) {
		return HmConst.PARAM_ON.equals(
				this.hmCommonLogic.getStrParam(companyCd, null, HmConst.SYNERGYJAPAN_HMML01106_ADDITIONAL_MESSAGE));
	}

}
