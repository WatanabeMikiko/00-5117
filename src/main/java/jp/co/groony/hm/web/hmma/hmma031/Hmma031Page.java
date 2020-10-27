/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma031;

import java.sql.Timestamp;
import java.util.Calendar;
import java.util.GregorianCalendar;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.web.hmma.HmmaPage;
import jp.co.groony.util.GrDate;

/**
 * 小口精算の機能階層スーパークラス
 * 
 * @author S.Kubota
 * 
 */
public abstract class Hmma031Page extends HmmaPage {

	/*----------------------------------------------*/
	/* 画面表示項目                                 */
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面保持項目                                 */
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面制御項目                                 */
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メンバ変数                                   */
	/*----------------------------------------------*/
	/**
	 * 所属グループ名
	 */
	@SubapplicationScope
	public String syozokuTenpoGroupName;

	/**
	 * TODO こちらの機能についての要否について確認 有効機能
	 */
	@PageScope
	public String[] appFunctionCds;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma031_hmma03100";

	/*----------------------------------------------*/
	/* 画面遷移メソッド                             */
	/*----------------------------------------------*/

	/**
	 * 小口精算画面遷移
	 * 
	 * @return
	 */
	public Class<?> doHmma03100() {

		return Hmma03100Page.class;
	}

	/**
	 * 小口精算-管理方法設定画面遷移
	 * 
	 * @return
	 */
	public Class<?> doHmma03102() {

		return Hmma03102Page.class;
	}

	/**
	 * 小口精算-仕訳科目マスタメンテナンス画面遷移
	 * 
	 * @return
	 */
	public Class<?> doHmma03103() {

		return Hmma03103Page.class;
	}

	/**
	 * 小口精算-取引先マスタメンテナンス画面遷移
	 * 
	 * @return
	 */
	public Class<?> doHmma03104() {
		return Hmma03104Page.class;
	}

	/**
	 * 小口精算-摘要項目マスタメンテナンス画面遷移
	 * 
	 * @return
	 */
	public Class<?> doHmma03105() {
		return Hmma03105Page.class;
	}

	/*----------------------------------------------*/
	/* メソッド                                     */
	/*----------------------------------------------*/

	/**
	 * 出納管理の画面閲覧権限が割り当たっているか確認する。
	 * 
	 * @throws Exception
	 */
	public void isHaveAuthority() throws Exception {

		// 画面権限のチェック
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)) {
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

	}

	/**
	 * 現在日付設定処理
	 * @param isMonth 月指定フラグ
	 * @return
	 */
	protected Timestamp setCurrentDate(boolean isMonth) {
	
		// タイムスタンプから時刻部分を除外して返却する。
		Calendar cal = new GregorianCalendar();
		cal.setTime(GrDate.getSysDate());
		cal.clear(Calendar.AM_PM);
		cal.clear(Calendar.HOUR);
		cal.clear(Calendar.HOUR_OF_DAY);
		cal.clear(Calendar.MINUTE);
		cal.clear(Calendar.SECOND);
		cal.clear(Calendar.MILLISECOND);
	
		return GrDate.dateToTimestamp(cal.getTime());
	}
}
