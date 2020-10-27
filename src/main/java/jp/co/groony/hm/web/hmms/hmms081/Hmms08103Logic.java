package jp.co.groony.hm.web.hmms.hmms081;

import java.sql.Timestamp;
import java.util.LinkedHashMap;
import java.util.List;

import org.apache.log4j.Logger;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HirePurchaseDao;
import jp.co.groony.hm.dao.HirePurchaseImportDao;
import net.arnx.jsonic.JSON;

/**
 * android POS 売掛金同期済み判定 ロジッククラス
 * @author kakuta
 */
public class Hmms08103Logic extends Hmms081Logic {
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms08103Logic.class);

	/**
	 * 分割払DAO
	 */
	public HirePurchaseDao hirePurchaseDao;

	/**
	 * インポート売掛金DAO
	 */
	public HirePurchaseImportDao hirePurchaseImportDao;

	/**
	 * HTTPレスポンスOK
	 */
	private static final String HTTP_RESPONSE_OK = "0";

	/**
	 * HTTPレスポンス会員なしNG
	 */
	private static final String HTTP_RESPONSE_NG = "1";

	/**
	 * 売掛金同期済み判定
	 * @param parameter
	 * @return
	 */
	public String parameterToResponse(String parameter) {

		try {
			final List<LinkedHashMap<String, Object>> hpSyncChkList = JSON.decode(parameter);
			for (LinkedHashMap<String, Object> hpSyncChkMap: hpSyncChkList) {
				String registKbn = objectToString(hpSyncChkMap.get("registKbn"));
				Integer companyCd = objectToInteger(hpSyncChkMap.get("companyCd"));
				Integer officeCd = objectToInteger(hpSyncChkMap.get("officeCd"));
				String termId = objectToString(hpSyncChkMap.get("termId"));
				Integer salesNo = objectToInteger(hpSyncChkMap.get("salesNo"));
				Integer salesDetailsNo = objectToInteger(hpSyncChkMap.get("salesDetailsNo"));
				Integer hirePurchaseImportNo = objectToInteger(hpSyncChkMap.get("hirePurchaseImportNo"));
				Timestamp hpSyncKeyDate = objectToTimestamp(hpSyncChkMap.get("hpSyncKeyDate"));
				Timestamp hpdSyncKeyDate = objectToTimestamp(hpSyncChkMap.get("hpdSyncKeyDate"));
				Timestamp hpiSyncKeyDate = objectToTimestamp(hpSyncChkMap.get("hpiSyncKeyDate"));
				Timestamp hpidSyncKeyDate = objectToTimestamp(hpSyncChkMap.get("hpidSyncKeyDate"));
				if(HmConst.HP_REGIST_KBN_ACCOUNT.equals(registKbn)) {
					if(hpSyncKeyDate == null) {
						hpSyncKeyDate = Timestamp.valueOf("1970-01-01 00:00:00");
					}
					if(hpdSyncKeyDate == null) {
						hpdSyncKeyDate = Timestamp.valueOf("1970-01-01 00:00:00");
					}
					if(hirePurchaseDao.isExistsBySyncKeyDate(companyCd, officeCd, termId, salesNo, salesDetailsNo, hpSyncKeyDate, hpdSyncKeyDate)) {
						return HTTP_RESPONSE_NG;
					}
				} else {
					if(hpiSyncKeyDate == null) {
						hpiSyncKeyDate = Timestamp.valueOf("1970-01-01 00:00:00");
					}
					if(hpidSyncKeyDate == null) {
						hpidSyncKeyDate = Timestamp.valueOf("1970-01-01 00:00:00");
					}
					if(hirePurchaseImportDao.isExistsBySyncKeyDate(companyCd, officeCd, hirePurchaseImportNo, hpiSyncKeyDate, hpidSyncKeyDate)) {
						return HTTP_RESPONSE_NG;
					}
				}
			}
			return HTTP_RESPONSE_OK;
		} catch (Exception e) {
			logger.error("parameterToResponse", e);
			return HTTP_RESPONSE_NG;
		}
	}
}
