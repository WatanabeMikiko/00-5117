/**
 *
 */
package jp.co.groony.hm.web.hmmk;

import java.net.URI;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmLogic;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.PosSystemManageDao;
import jp.co.groony.hm.dao.ReservationTextManagementDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.util.GrBase64;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrDes;
/**
 * 画面ロジッククラスのサブシステム階層スーパークラス
 * [Hmmbサブシステム]
 * @author T.Anzawa
 *
 */
public abstract class HmmkLogic extends HmLogic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 会社DAO
	 */
	public CompanyDao companyDao;

	/**
	 * POS管理Dao
	 */
	public PosSystemManageDao posSystemManageDao;

//	/**
//	 * システム共通ロジック
//	 */
//	public transient HmCommonLogic hmCommonLogic;

	/**
	 * 予約ページ設定Dao
	 */
	public transient ReservationTextManagementDao reservationTextManagementDao;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	/**
	 * 会社取得
	 * @param companyCd
	 * @return
	 */
	public CompanyDto selectCompany(Integer companyCd){
		return this.companyDao.selectById(companyCd);
	}

	/**
	 * 複合化
	 * @param b64DesStr
	 * @return
	 * @throws Exception
	 */
	public String decrypt(String b64DesStr) throws Exception{
		String key = GrDes.createKey(this.hmCommonLogic.getStrParam(null, null, "des.seed.key.login.password"));
		return new String(GrDes.decrypt(GrBase64.decryptBASE64(b64DesStr), key));
	}

	/**
	 * byte配列を複合化
	 * @param desData
	 * @return
	 * @throws Exception
	 */
	public byte[] decryptByteArray(byte[] desData) throws Exception{
		String key = GrDes.createKey(this.hmCommonLogic.getStrParam(null, null, "des.seed.key.login.password"));
		return GrDes.decrypt(desData, key);
	}

	/**
	 * 16進数の文字列をバイト配列に変換
	 * @param hex
	 * @return
	 */
	public byte[] strToByteArray(String hex){
		byte[] bytes = new byte[hex.length() / 2];
		for(int index = 0; index < bytes.length; index++){
			bytes[index] = (byte) Integer.parseInt(hex.substring(index * 2, (index + 1) * 2), 16);
		}
		return bytes;
	}

	/***
	 * 汎用マスタから月のリストを取得
	 * @return 年リスト
	 */
	public List<FormListDto> getYearFormList() {
		List<FormListDto> result = new ArrayList<FormListDto>();
		List<FormListDto> items = this.hmCommonLogic.getFormList(null, HmConst.HCD_YEAR_CD);

		int nowYear = GrDate.getNowYear();
		for (FormListDto m : items) {
			if (Integer.valueOf(m.getValue()) > nowYear -1 )
				continue;
			result.add(m);
		}
		return result;
	}

	/***
	 * 汎用マスタから月のリストを取得
	 * @return 月リスト
	 */
	public List<FormListDto> getMonthFormList() {
		return this.hmCommonLogic.getFormList(null, HmConst.HCD_MONTH_CD);
	}

	/***
	 * 汎用マスタから日のリストを取得
	 * @return 日リスト
	 */
	public List<FormListDto> getDayFormList() {
		return this.hmCommonLogic.getFormList(null, HmConst.HCD_DAY_CD);
	}

	/**
	 * 会員ページ予約受付フラグを取得する。
	 *
	 * @param companyCd
	 * @param officeCd
	 * @return true：有効、false：無効
	 */
	public Boolean getkaiinPageReservationFlag(Integer companyCd, Integer officeCd) {

		return this.reservationTextManagementDao.selectCountByKaiinPageReservationFlag(companyCd, officeCd) > 0 ? true : false;
	}

	/**
	 * ポイントシステム利用フラグ取得
	 * @author kakuta
	 *
	 * @param companyCd 会社コード
	 * @return
	 */
	public boolean getPointActiveFlg(Integer companyCd) {

		int cnt = posSystemManageDao.selectPointActiveCount(companyCd);

		if (cnt > 0) return true;

		return false;
	}

	/**
	 * 予約ページ設定の取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public ReservationTextManagementDto getReservationTextManagementDto(Integer companyCd, Integer officeCd) {
		return this.reservationTextManagementDao.selectById(companyCd, officeCd);
	}

	/**
	 * 予約の取り消し締切期限
	 *
	 * @param reservationStartTime
	 * @param cancelLimitTimeHour
	 * @return
	 */
	public Timestamp cancelLimitTime(Timestamp reservationStartTime, Integer cancelLimitTimeHour) {

		if (reservationStartTime == null || cancelLimitTimeHour == null) {
			return null;
		} else {
			return GrDate.addHourTimestamp(reservationStartTime, -cancelLimitTimeHour);
		}
	}

	/**
	 * LiveMembersId取得
	 * @param kokyakuCd
	 * @return
	 */
	public String getLiveMembersId(Integer kokyakuCd){
		String environment = "";
		try {
			environment = new URI(this.hmProp.rPropStr( HmConst.HM_LOGIN_ROOT_PROPKEY )).getHost();
			environment = environment.replaceAll(".power-k.jp", "");
		}catch (Exception e){
		}
		return environment + "-" + kokyakuCd.toString();
	}

	/**
	 * 店舗ID取得
	 * @param companyCd
	 * @param officeCd
	 * @param kokyakuCd
	 * @return
	 */
	public String getTenpoId(Integer companyCd, Integer officeCd, Integer kokyakuCd) {
		if (companyCd != null && officeCd != null && kokyakuCd != null) {
			String environment = "";
			try {
				environment = this.hmProp.rPropStr(HmConst.HM_FQDN_NAME);
				environment = environment.replaceAll(".power-k.jp", "");
			}catch (Exception e){
				return "";
			}
			return environment + "-" + companyCd.toString() + "-" + officeCd.toString() + "-" + kokyakuCd.toString();
		} else {
			return "";
		}
	}

}
