/**
 *
 */
package jp.co.groony.hm.dao;

import java.util.List;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

import jp.co.groony.hm.dto.HpbWatchdogDto;
import jp.co.groony.hm.HmConst;

/**
 * HpbWatchdog Dao
 * @author Sumukha
 *
 */
@S2Dao(bean=HpbWatchdogDto.class)
public interface HpbWatchdogDao {

	/*----------------------------------------------*/
	/* insert */
	/*----------------------------------------------*/
	/**
	 * @param dto
	 * @return
	 */
	public int insert(HpbWatchdogDto dto);

	/*----------------------------------------------*/
	/* update */
	/*----------------------------------------------*/
	/**
	 * @param dto
	 * @return
	 */
	public int update(HpbWatchdogDto dto);
		
		/**
		 * Fetching data from Hpb Watchdog table
		 * @return
		 */
		@Sql(
				"SELECT " +
						"o.of_name, c.co_sya_mei, hw.* FROM hpb_watchdog hw " +
			     "INNER JOIN c_param_mast cpm1 ON " + 
			     	"hw.company_cd = cpm1.company_cd " +
			      	"AND cpm1.param_cd= '" + HmConst.HPB_EXTENSION_PING_INACTIVITY_MINS + "' " +
			      	"AND cpm1.param_value != '0' " +
			     "INNER JOIN c_param_mast cpm2 ON " +
			     	"hw.company_cd = cpm2.company_cd " +
			     	"AND cpm2.param_cd = '" + HmConst.HPB_RESEND_MAIL_AFTER_X_HOURS + "' " +
			     	"AND cpm2.param_value != '0' " +
			     "INNER JOIN c_param_mast cpm3 ON " +
			     	"hw.company_cd = cpm3.company_cd " +
			     	"AND cpm3.param_cd = '" + HmConst.HPB_SYNC_ENANBLE_FLAG + "' " +
			     	"AND cpm3.param_value = '" + HmConst.PARAM_ON + "' " +
			     "INNER JOIN company c ON " +
			     	"hw.company_cd = c.company_cd " +
			     "INNER JOIN office o ON " +
			     	"hw.company_cd = o.company_cd " +
			     	"AND hw.office_cd = o.office_cd " +
			      "WHERE " +
			    	"hw.last_ping_date < (current_timestamp - (COALESCE(cpm1.param_value, '0') ||' minutes')::interval) " +
			    	"AND (hw.mail_sent_date < (current_timestamp - (COALESCE(cpm2.param_value, '0') ||' hour')::interval) or hw.mail_sent_date is null ) " +
			    	"AND (hw.mail_send_status != '" + HmConst.HPB_WATCHDOG_MAIL_SEND_STATUS_SENDING + "' or hw.mail_send_status is null) "
		)
		public List<HpbWatchdogDto> selectHpbWatchdogData();
		
		/**
		 * Selecting data from hpbWatchdog table
		 * @param companyCd
		 * @param officeCd
		 * @return
		 */
		@Sql( " SELECT * " +
					"FROM " +
						"hpb_watchdog hw " +
					"WHERE " +
						"hw.company_cd = /*companyCd*/ " +
						"AND hw.office_cd =/*officeCd*/ "
				)	
		@Arguments({ "companyCd", "officeCd"})
		public  HpbWatchdogDto selectByCompanyCdOfficeCd(Integer companyCd, Integer officeCd);

}
