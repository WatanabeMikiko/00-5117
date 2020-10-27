package jp.co.groony.hm.web.hmms.hmms081;

import java.sql.Timestamp;
import java.util.LinkedHashMap;
import java.util.Map;

import org.apache.log4j.Logger;

import jp.co.groony.hm.dao.HirePurchaseDetailsDao;
import jp.co.groony.util.GrDate;
import net.arnx.jsonic.JSON;

/**
 * android POS 売掛入金取消金額を取得 ロジッククラス
 * @author kakuta
 */
public class Hmms08105Logic extends Hmms081Logic {
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms08105Logic.class);

	/**
	 * 売掛金支払履歴DAO
	 */
	public HirePurchaseDetailsDao hirePurchaseDetailsDao;

	/**
	 * 売掛入金取消金額を取得
	 * @param parameter
	 * @return
	 */
	public String parameterToResponse(String parameter) {
		try {
			final LinkedHashMap<String, Object> paraMap = JSON.decode(parameter);
			Integer companyCd = objectToInteger(paraMap.get("companyCd"));
			Integer officeCd = objectToInteger(paraMap.get("officeCd"));
			Timestamp startDate = objectToTimestamp(paraMap.get("startDate"));
			Timestamp endDate = GrDate.getSysTimestamp();
			Map<String, Integer> retMap = hirePurchaseDetailsDao.getTotalCancelReceivable(companyCd, officeCd, startDate, endDate);
			return JSON.encode(retMap);
		} catch (Exception e) {
			logger.error("parameterToResponse", e);
			return null;
		}
	}
}
