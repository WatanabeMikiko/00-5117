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
 * 未連携顧客をレセコンから取込 一覧
 *
 * @author ikemoto
 *
 */
public class Hmma01770Page extends Hmma017Page {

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
	 * 他社レセコン名
	 */
	@PageScope
	public String rezeptName;
	/**
	 * 店舗コード
	 */
	@PageScope
	public Integer officeCd;
	/**
	 * 店舗名
	 */
	@PageScope
	public String ofName;
	/**
	 * csv連携フォルダ
	 */
	@PageScope
	public String outsideRezeptCsvDir;
	/**
	 * データファイル数
	 */
	@PageScope
	public int rezeptKokyakuFileCnt;

	/**
	 * 実行中のダイナミックタスクのID
	 */
	@PageScope
	public Integer dtaskId;

	/**
	 * 最後に実行したダイナミックタスクのID
	 */
	@PageScope
	public Integer dtaskId2;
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

	/**
	 * 前回タスクの詳細
	 */
	@SubapplicationScope
	public boolean preFlg;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01770Logic hmma01770Logic;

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
		this.rezeptOfficeDtoItems = this.hmma01770Logic.getRezeptOfficeDtoList(this.getHansokuUserDto().getCompanyCd());

		return null;
	}

	/**
	 * 取り込み開始
	 * @return
	 * @throws IOException
	 */
	public Class<?> doRegDynamicTask() throws IOException {

		OfficeDto officeDto = this.rezeptOfficeDtoItems.get(this.rezeptOfficeDtoIndex);

		Integer dTaskId = null;
		//未実行
		if (this.hmma01770Logic.getDynamicTaskId(officeDto.getCompanyCd(), officeDto.getOfficeCd()) == null) {

			//ダイナミックタスクの登録
			dTaskId = this.hmma01770Logic.registDTask(officeDto.getCompanyCd(), officeDto.getOfficeCd(), this.getHansokuUserDto().getHaUserId());
		}

		if (dTaskId != null) {
			//詳細画面へ遷移
			officeDto.setDtaskId(dTaskId);
			return gotoHmma01772Page(officeDto);
		} else {
			return this.doReview();
		}
	}

	/**
	 * 取り込み状況（現在実行中のタスク）
	 * @return
	 */
	public Class<?> doHmma01772() {

		return gotoHmma01772Page(this.rezeptOfficeDtoItems.get(this.rezeptOfficeDtoIndex));
	}

	private Class<?> gotoHmma01772Page(OfficeDto officeDto) {

		//会社コード（詳細画面への引数）
		this.param_companyCd = officeDto.getCompanyCd();
		this.param_companyName = officeDto.getCoSyaMei();
		//店舗コード（詳細画面への引数）
		this.param_officeCd = officeDto.getOfficeCd();
		this.param_officeName = officeDto.getOfName();
		//ダイナミックタスクのID（詳細画面への引数）
		this.param_dtaskId = officeDto.getDtaskId();

		this.preFlg = false;

		return Hmma01772Page.class;
	}

	/**
	 * 取り込み状況（前回のタスク）
	 * @return
	 */
	public Class<?> doHmma01772_pre() {

		OfficeDto officeDto = this.rezeptOfficeDtoItems.get(this.rezeptOfficeDtoIndex);

		//会社コード（詳細画面への引数）
		this.param_companyCd = officeDto.getCompanyCd();
		this.param_companyName = officeDto.getCoSyaMei();
		//店舗コード（詳細画面への引数）
		this.param_officeCd = officeDto.getOfficeCd();
		this.param_officeName = officeDto.getOfName();
		//ダイナミックタスクのID（詳細画面への引数）
		this.param_dtaskId = officeDto.getDtaskId2();

		this.preFlg = true;

		return Hmma01772Page.class;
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
	 * 前回実行した顧客取り込みタスク
	 * @return
	 */
	public boolean isExecDTask2() {

		OfficeDto officeDto = this.rezeptOfficeDtoItems.get(this.rezeptOfficeDtoIndex);
		if (officeDto.getDtaskId2() != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * データファイルの有無
	 * @return
	 */
	public boolean isExistsDataFile() {

		OfficeDto officeDto = this.rezeptOfficeDtoItems.get(this.rezeptOfficeDtoIndex);
		if (officeDto.getRezeptKokyakuFileCnt() > 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 前回のタスク
	 *
	 * @return
	 */
	public String getdoHmma01772_preLinkOnclick() {
		return "linkSubmit('includeChildBody:hmma01770Form:rezeptOfficeDtoItems:" + this.rezeptOfficeDtoIndex + ":doHmma01772_pre');";
	}

	/**
	 * タスク未実行 開始する
	 *
	 * @return
	 */
	public String getdoRegDynamicTaskLinkOnclick() {
		return "linkSubmit('includeChildBody:hmma01770Form:rezeptOfficeDtoItems:" + this.rezeptOfficeDtoIndex + ":doRegDynamicTask');";
	}

	/**
	 * タスク実行中 詳細
	 *
	 * @return
	 */
	public String getdoHmma01772LinkOnclick() {
		return "linkSubmit('includeChildBody:hmma01770Form:rezeptOfficeDtoItems:" + this.rezeptOfficeDtoIndex + ":doHmma01772');";
	}
}
