package jp.co.groony.hm.web.hmmn.hmmn010;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ServiceOfficeDto;
import jp.co.groony.hm.web.hmmn.HmmnPage;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * 電子カルテ契約一覧
 */
public class Hmmn01000Page extends HmmnPage {

	/**
	 * 会社リスト
	 */
	@PageScope
	public List<ServiceOfficeDto> companyItems;

	/**
	 * 会社リストインデックス
	 */
	@PageScope
	public Integer companyIndex;

	/**
	 * 検索値会社コード
	 */
	@PageScope
	public String companyCdIns;

	/**
	 * POS使用有無（電子カルテ）
	 */
	@PageScope
	public String posUsed;

	/**
	 * 権限(電子カルテ)
	 */
	@PageScope
	public Boolean isKarte;

	/**
	 * 会社コード
	 */
	@PageScope
	public Integer serviceCompanyCd;

	/**
	 * 営業所コード
	 */
	@PageScope
	public Integer officeCd;

	/**
	 * サービス営業所コード
	 */
	@PageScope
	public Integer serviceOfficeCd;

	/**
	 * 営業所名称
	 */
	@PageScope
	public String serviceOfficeName;

	/**
	 * アカウント契約数
	 */
	@PageScope
	public Integer serviceAccount;

	/**
	 * 単独契約フラグ
	 */
	@PageScope
	public Boolean simpleFlag;

	/**
	 * 利用開始日
	 */
	@PageScope
	public Timestamp startDate;

	/**
	 * 利用終了日
	 */
	@PageScope
	public Timestamp endDate;

	/**
	 * 店舗コードチェック
	 */
	@PageScope
	public boolean usedFlag;

	/**
	 * 変更チェック
	 */
	@PageScope
	public boolean change;

	/**
	 * ポストバック
	 */
	public boolean postback;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public Hmmn01000Logic hmmn01000Logic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class<?> initialize() {

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender() {

		if (!postback) {
			// データ検索
			this.search(true);
		} else {
			if (this.companyItems == null || this.companyItems.isEmpty()) {
				this.facesMessageHelper.addWarnMessage("Iapp0007");
				return null;
			}
		}

		if (this.companyItems != null && !this.companyItems.isEmpty()) {
			for (ServiceOfficeDto dto : this.companyItems) {
				if (dto.getServiceOfficeCd() > 0) {
					dto.checked = true;
				}
			}
		}

		return null;
	}

	/**
	 * 検索ボタン処理
	 */
	public Class<?> doSearch() {

		//レイアウト情報設定
		this.setInfoForLayout();

		this.search(false);

		return null;
	}

	/**
	 * 検索一覧取得処理
	 * @param initPageFlg
	 * @param skey
	 */
	private void search(final boolean initPageFlg) {

		if (initPageFlg) {
			// 初回検索
			this.companyItems = this.hmmn01000Logic.getServiceList(HmConst.SERVICE_CD_TABLET, null);
		} else {

			// 条件検索
			Integer comapny = GrStr.isNumeric(this.companyCdIns) ? Integer.parseInt(this.companyCdIns) : null;

			this.companyItems = this.hmmn01000Logic.getServiceList(HmConst.SERVICE_CD_TABLET, comapny);
		}
	}

	/**
	 * 保存ボタン
	 * @return
	 */
	public Class<?> doSave() {

		List<ServiceOfficeDto> updateList = new ArrayList<ServiceOfficeDto>();

		for (ServiceOfficeDto dto : this.companyItems) {
			// 変更あったのだけ、対象
			if (dto.change) {
				updateList.add(dto);
			}
		}

		if (updateList.isEmpty()) {
			this.facesMessageHelper.addWarnMessage("Iapp0007");
			return null;
		}

		// 入力チェック
		validate(updateList);

		if (this.facesMessageHelper.hasMessages()) {
			// 入力エラー
			return null;
		}

		// 保存
		int cnt = this.hmmn01000Logic.save(updateList, tantouEigyouDto, HmConst.SERVICE_CD_TABLET);

		// メッセージ
		this.facesMessageHelper.addInfoMessage("Iapp0002", new String[] { String.valueOf(cnt) });

		return null;
	}

	/**
	 * 入力検証
	 *
	 * @param list
	 * @return
	 */
	private List<String> validate(List<ServiceOfficeDto> list) {

		List<String> messages = new ArrayList<String>();

		for (ServiceOfficeDto dto : list) {
			if (dto.getStartDate() == null) {
				this.facesMessageHelper.addWarnMessage("Eapp1223", new String[] { "利用開始日" });
			}
			if (dto.getSimpleFlag() == null) {
				this.facesMessageHelper.addWarnMessage("Eapp1223", new String[] { "POS連携有無" });
			}
		}

		return messages;
	}

	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/

	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout() {

		return HmConst.HMMN_LAYOUT_HTML;
	}

	/**
	 * 検索結果表示有無
	 * @return
	 */
	public boolean isResult() {

		if (this.companyItems != null && !this.companyItems.isEmpty()) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getCompanyItemsRowsStyleClass() {
		return (companyIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

}
