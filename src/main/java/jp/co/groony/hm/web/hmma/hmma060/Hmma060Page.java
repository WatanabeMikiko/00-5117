/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma060;

import java.sql.Date;

import jp.co.groony.hm.logic.TenpoGroupLogic;
import jp.co.groony.hm.web.hmma.HmmaPage;

import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 勤怠管理の機能階層スーパークラス
 * @author y.katou
 *
 */
public abstract class Hmma060Page extends HmmaPage{

/*----------------------------------------------*/
/* ロジック										*/
/*----------------------------------------------*/

	/**
	 *　店舗グループ共通ロジック
	 */
	public TenpoGroupLogic tenpoGroupLogic;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 勤怠管理一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum06000;

	/**
	 * 勤怠管理一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit06000;


/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 基準日
	 */
	@SubapplicationScope
	@DateTimeConverter(pattern="yyyy/MM/dd")
	public Date kijyunDate;

	/**
	 * 年(基準年)
	 */
	@SubapplicationScope
	public Integer year;

	/**
	 * 月(基準月)
	 */
	@SubapplicationScope
	public Integer month;

	/**
	 * 販促ユーザID
	 */
	@SubapplicationScope
	public String haUserId;


	/**
	 * カレンダー開閉フラグ
	 */
	@PageScope
	public boolean calendarOpenFlag = false;

	/**
	 * 店舗コード
	 */
	@SubapplicationScope
	public Integer tenpoGroup;

	/**
	 * 勤怠管理画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType06000;

}