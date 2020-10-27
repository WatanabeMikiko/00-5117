/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 他社レセコン
 * 未連携顧客をレセコンへ出力 一覧
 *
 * @author ikemoto
 *
 */
public class Hmma01771Page extends Hmma017Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 店舗リスト
	 */
	@PageScope
	public List<OfficeDto> rezeptOfficeDtoItems;
	@PageScope
	public int rezeptOfficeDtoIndex;

	/**
	 * 店舗名
	 */
	@PageScope
	public String ofName;

	/**
	 * 未連携顧客数
	 */
	@PageScope
	public int noLinkKokyakuCnt;


	/**
	 * 実行中のダイナミックタスクのID
	 */
	@PageScope
	public Integer dtaskId;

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
	public transient Hmma01771Logic hmma01771Logic;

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

		//店舗の取得
		this.rezeptOfficeDtoItems = this.hmma01771Logic.getRezeptOfficeDtoList();

		return null;
	}

	/**
	 * 出力開始
	 * @return
	 * @throws IOException
	 */
	public Class<?> doRegDynamicTask() throws IOException {

		OfficeDto officeDto = this.rezeptOfficeDtoItems.get(this.rezeptOfficeDtoIndex);

		Integer dTaskId = null;
		//未実行
		if (this.hmma01771Logic.getDynamicTaskId(officeDto.getCompanyCd(), officeDto.getOfficeCd()) == null) {

			//ダイナミックタスクの登録
			dTaskId = this.hmma01771Logic.registDTask(officeDto.getCompanyCd(), officeDto.getOfficeCd(), this.getHansokuUserDto().getHaUserId(), officeDto.getNoLinkKokyakuCnt());
		}

		if (dTaskId != null) {
			//詳細画面へ遷移
			officeDto.setDtaskId(dTaskId);
			return gotoHmma01774Page(officeDto);
		} else {
			return this.doReview();
		}
	}

	/**
	 * 出力状況（現在実行中のタスク）
	 * @return
	 */
	public Class<?> doHmma01774() {

		return gotoHmma01774Page(this.rezeptOfficeDtoItems.get(this.rezeptOfficeDtoIndex));
	}

	private Class<?> gotoHmma01774Page(OfficeDto officeDto) {

		//会社コード（詳細画面への引数）
		this.param_companyCd = officeDto.getCompanyCd();
		this.param_companyName = officeDto.getCoSyaMei();
		//店舗コード（詳細画面への引数）
		this.param_officeCd = officeDto.getOfficeCd();
		this.param_officeName = officeDto.getOfName();
		//ダイナミックタスクのID（詳細画面への引数）
		this.param_dtaskId = officeDto.getDtaskId();

		return Hmma01774Page.class;
	}

    /**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getOfficeExpRowStyleClass() {
		return (rezeptOfficeDtoIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 顧客取り込みタスクの実行中有無
	 * @return
	 */
	public boolean isExecDTask() {

		OfficeDto officeDto = this.rezeptOfficeDtoItems.get(this.rezeptOfficeDtoIndex);
		if (officeDto.getDtaskId() != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 未連携顧客無し
	 * @return
	 */
	public boolean isZeroNoLink() {

		OfficeDto officeDto = this.rezeptOfficeDtoItems.get(this.rezeptOfficeDtoIndex);
		if (officeDto.getNoLinkKokyakuCnt() == 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * タスク未実行 開始する
	 *
	 * @return
	 */
	public String getdoRegDynamicTaskLinkOnclick() {
		return "linkSubmit('includeChildBody:hmma01771Form:rezeptOfficeDtoItems:" + this.rezeptOfficeDtoIndex + ":doRegDynamicTask');";
	}

	/**
	 * タスク実行中 詳細
	 *
	 * @return
	 */
	public String getdoHmma01774LinkOnclick() {
		return "linkSubmit('includeChildBody:hmma01771Form:rezeptOfficeDtoItems:" + this.rezeptOfficeDtoIndex + ":doHmma01774');";
	}
}
