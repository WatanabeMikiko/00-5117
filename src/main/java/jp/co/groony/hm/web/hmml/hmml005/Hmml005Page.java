/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * 予約取消し関連画面 スーパークラス
 */
package jp.co.groony.hm.web.hmml.hmml005;

import java.util.List;

import jp.co.groony.hm.web.hmml.HmmlPage;

import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * PC用会員ページ － 予約取消し関連画面 スーパークラス
 *
 * @author abe
 *
 */
public class Hmml005Page extends HmmlPage {

	/**
	 * ポイントシステム利用フラグ
	 */
	@SubapplicationScope
	public boolean pointActiveFlg;

	/**
	 * 予約表示データリスト
	 */
	@SubapplicationScope
	public List<ReservationDataDto> reservationDataItems;

	/**
	 * 予約表示データ Index
	 */
	@SubapplicationScope
	public Integer reservationDataIndex;		// Teedaが使用する変数

}

