/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma031;

import jp.co.groony.hm.dao.AppFunctionCtrlDao;
import jp.co.groony.hm.dao.CashbookSettingDao;
import jp.co.groony.hm.dao.TenpoGroupDao;
import jp.co.groony.hm.dto.CashbookSettingDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;
import jp.co.groony.util.GrDate;

/**
 * 小口精算の機能スーパークラス
 * 
 * @author S.Kubota
 * 
 */
public class Hmma031Logic extends HmmaLogic {

	protected static final String AMOUNT_KBN_IN = "1";
	protected static final String AMOUNT_KBN_OUT = "2";
	protected static final String JOURNAL_TYPE_TRANSFER = "現金移動";
	protected static final String REMARKS_TYPE_DRAWER_BALANCE = "ドロア残高登録";
	protected static final String REMARKS_TYPE_TRANSFER = "繰越";
	protected static final String NOTE_AUTOMATIC = "auto";
	protected static final Boolean FLAG_OFF = false;

	/**
	 * 店舗グループDAO
	 */
	public TenpoGroupDao tenpoGroupDao;

	/**
	 * TODO こちらの機能についての要否について確認 有効機能TBL DAO
	 */
	public AppFunctionCtrlDao appFunctionCtrlDao;

	/**
	 * 出納簿設定DAO
	 */
	public transient CashbookSettingDao cashbookSettingDao;

	/**
	 * 店舗グループ名取得
	 * 
	 * @param tenpoGroupNo 店舗グループNO
	 * @return 店舗グループ名
	 */
	public String getTenpoGroupName(Integer tenpoGroupNo) {
		if (tenpoGroupNo == null) {
			return null;
		}
		return this.tenpoGroupDao.selectById(tenpoGroupNo).getTenpoGroupName();
	}

	/**
	 * 出納簿設定-管理方法取得
	 * 
	 * @param companyCd 会社コード
	 * @return 出納簿設定-管理方法(未設定の場合は1:ドロア在高管理を返却)
	 */
	public Integer getManagementType(Integer companyCd) {
	
		// 会社コードが空の場合
		if (companyCd == null) {
			
			// 1:ドロア在高管理を返却
			return Integer.valueOf(1);
		}
	
		// DBより出納簿設定を取得
		CashbookSettingDto cashbookSettingDto
				= this.cashbookSettingDao.selectById(companyCd);
	
		// 出納簿設定が取得できなかった場合
		if (cashbookSettingDto == null
				|| cashbookSettingDto.getManagementType() == null) {
	
			// 1:ドロア在高管理を返却
			return Integer.valueOf(1);
		}
	
		// 取得した出納簿設定を返却
		return cashbookSettingDto.getManagementType();
	}

	/**
	 * 出納簿設定-現在の設定が有効かどうか
	 * 翌日から有効になる場合はfalseを返す
	 * 
	 * @param companyCd
	 * @return
	 */
	public boolean isAvailableManagementType(Integer companyCd) {
		boolean flag = true;
		// DBより出納簿設定を取得
		CashbookSettingDto cashbookSettingDto
				= this.cashbookSettingDao.selectById(companyCd);
		
		// 取得できなかったらデフォルト設定なので有効
		if (cashbookSettingDto == null) return flag;
	
		// falseを返す条件
		// mt_upd_date が今日もしくは未来
		String strMtUpdDate = GrDate.dateToStr(cashbookSettingDto.getMtUpdDate(), "yyyyMMdd");
		String strNowDate = GrDate.getSysDateTimeStr("yyyyMMdd");
		if (strMtUpdDate.compareTo(strNowDate) >= 0) {
			flag = false;
		}
		return flag;
	}
}
