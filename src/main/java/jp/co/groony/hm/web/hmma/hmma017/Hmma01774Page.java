/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.io.IOException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.DynamicTaskDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 他社レセコン
 * 未連携顧客をレセコンへ出力 詳細
 *
 * @author ikemoto
 *
 */
public class Hmma01774Page extends Hmma017Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * ステータス
	 */
	@PageScope
	public String status;

	/**
	 * データ件数
	 */
	public Integer allCnt;

	/**
	 * 処理済件数
	 */
	public Integer commitCnt;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 会社コード（詳細画面への引数）
	 */
	@SubapplicationScope
	public Integer param_companyCd;
	/**
	 * 会社名（詳細画面への引数）
	 */
	@SubapplicationScope
	public String param_companyName;

	/**
	 * 店舗コード（詳細画面への引数）
	 */
	@SubapplicationScope
	public Integer param_officeCd;
	/**
	 * 店舗名（詳細画面への引数）
	 */
	@SubapplicationScope
	public String param_officeName;

	/**
	 * ダイナミックタスクのID（詳細画面への引数）
	 */
	@SubapplicationScope
	public Integer param_dtaskId;
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01774Logic hmma01774Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws IOException
	 */
	public Class<?> initialize() throws IOException {

        //顧客の一括操作、インポート、エクスポート機能の表示切替フラグ
        this.customersDataImportEnableFlg = this.isCustomersDataImportEnable();

        //他社レセコン連携の有無
        this.outsideRezeptCd = this.getOutsideRezeptCd();
        if (!GrStr.isBlank(this.outsideRezeptCd)) {
        	this.outsideRezeptLinkFlg = true;
        }

		//店舗の取得
		return doReview();
	}

	/**
	 * @return
	 */
	public Class<?> prerender() {

		//レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * 再描画
	 * @return
	 * @throws IOException
	 */
	public Class<?> doReview() throws IOException {

		//処理済件数の取得
		DynamicTaskDto dynamicTaskDto = this.hmma01774Logic.getDynamicTaskDto(this.param_dtaskId);
		if (dynamicTaskDto != null) {

			//ステータス
			// [タスクステータス]初期状態
			if (HmConst.TK_STS_INIT.equals(dynamicTaskDto.getDtStatus())) {
				this.status = "出力準備中";

			//[タスクステータス]時間指定起動中 即時起動中
			} else if (HmConst.TK_STS_TIMER_BOOT.equals(dynamicTaskDto.getDtStatus()) || HmConst.TK_STS_NONDELAY_BOOT.equals(dynamicTaskDto.getDtStatus())) {
				this.status = "処理中";

			// [タスクステータス]終了(正常)
			} else if (HmConst.TK_STS_END.equals(dynamicTaskDto.getDtStatus())) {
				this.status = "終了";

			// [タスクステータス]終了(停止指示) 終了(エラー)
			} else {
				this.status = "エラー";
			}

			//データ件数
			this.allCnt = Integer.parseInt(dynamicTaskDto.getDtParam3());

			//処理済件数
			this.commitCnt = Integer.parseInt(dynamicTaskDto.getDtParam4());
		}


		return null;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}
}
