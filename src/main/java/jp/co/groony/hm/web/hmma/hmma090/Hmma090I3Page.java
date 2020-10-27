/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.PageMoveDto;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * LMトラッキングタグ 店舗一覧
 *
 */
public class Hmma090I3Page extends Hmma090I0Page {

	/*----------------------------------------------*/
	/* 画面表示項目 */
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* ページ遷移操作情報 */
	/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page090I3;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg090I3;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum090I3;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg090I3;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg090I3;

	/**
	 * 店舗グループ一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum090I3;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit090I3Items;

	/**
	 * １ページのデータ件数リストインデックス
	 */
	@PageScope
	public int pageLimit090I3Index;

	/**
	 * 店舗グループ一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit090I3;

	/**
	 * @return
	 */
	public Class<?> initialize() throws Exception {
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		/*
		// 画面権限のチェック
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto,
				PAGE_ID, PAGE_ID)) {
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		*/

		// 店舗登録なしの時対応
		if (!this.isTenpo()) {
			throw new SRuntimeException("Wapp0015");
		}

		// 所属店舗グループ設定
		this.syozokuTenpoGroupName = this.hmma090I0Logic.getTenpoGroupName(this
				.getHansokuUserDto().getTenpoGroupNo());

		this.serch(false);

		this.isbackBtnFlg = false;
		// 店舗が1店舗しかないとき
		if (this.allDataCnt == 1) {
			this.selectOffice = this.officeItems.get(this.officeIndex)
					.getOfficeCd();

			office = officeItems.get(officeIndex);
			this.isbackBtnFlg = true;
			return Hmma090I4Page.class;
		}

		// 有効機能の取得
		if (appFunctionCds == null) {
			appFunctionCds = hmma090I0Logic.getAppFunctionCdArray(this
					.getHansokuUserDto().getCompanyCd());
		}

    	//LM設定の権限
    	this.hmma090I0Logic.setLMServiceFunc(this, this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd());

		return null;
	}

	/**
	 *
	 * @author shimajiri;2010/08/12
	 * @param initPageFlg
	 */
	public void serch(final boolean initPageFlg) {

		// １ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit090I3Items = this.hmCommonLogic.getFormList(null,
				HmConst.HCD_LISTNUM_CD);

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		List<OfficeDto> officeCnt;

		// 表示データ取得
		officeCnt = this.hmma090I0Logic.selectToOfficeCnt(this);

		// 全件数取得
		if (officeCnt != null) {
			this.allDataCnt = officeCnt.size();
		} else {
			this.allDataCnt = 0;
		}

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		if (this.getHansokuUserDto().getTenpoGroupNo() == null) {
			this.officeFlg = false;
		} else {
			this.officeFlg = true;
			this.attachName = this.hmma090I0Logic.getTenpoGroupName(this
					.getHansokuUserDto().getTenpoGroupNo());
			this.officeItems = this.hmma090I0Logic.selectToOffice(this);
		}

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto = this.pageLimit090I3Items
				.get(this.pageLimit090I3Index);

		this.pageLimit090I3 = formListDto.getValue();

		// 再検索
		this.serch(false);

		return null;
	}

	/**
	 * 自画面内ページ遷移
	 *
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma090I3Page.class;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page090I3 == null ? 0 : this.page090I3;
		this.clkPrevFlg = this.clkPrevFlg090I3 == null ? false
				: this.clkPrevFlg090I3;
		this.clkNextFlg = this.clkNextFlg090I3 == null ? false
				: this.clkNextFlg090I3;
		this.clkLastFlg = this.clkLastFlg090I3 == null ? false
				: this.clkLastFlg090I3;
		this.lastPageNum = this.lastPageNum090I3 == null ? 0
				: this.lastPageNum090I3;

		this.page090I3 = null;
		this.clkPrevFlg090I3 = null;
		this.clkNextFlg090I3 = null;
		this.clkLastFlg090I3 = null;
		this.lastPageNum090I3 = null;
	}


	/**
	 *
	 * @return
	 */
	public Class<?> doConfiguration() {
		office = officeItems.get(officeIndex);
		return Hmma090I4Page.class;
	}

	/**
	 * onclickイベント：javascliptパラメータ変更ダイナミックプロパティ
	 */
	public String getdoConfigurationrowOnclick() {
		return 	"linkSubmit('includeChildBody:hmma090I3Form:officeItems:" + this.officeIndex + ":doConfiguration');";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 *
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if (null == this.pageItems || 0 == this.pageItems.size()) {
			return "movePage090('090I3','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto = this.pageItems.get(this.pageIndex);

		return "movePage090('090I3','doMoveSelfPage'," + pageMoveDto.getPage()
				+ ",false,false,false,0)";
	}

	/**
	 * 表示件数選択項目 表示設定
	 *
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto = this.pageLimit090I3Items
				.get(this.pageLimit090I3Index);

		if (null == this.pageLimit090I3) {
			return "";
		}

		if (Integer.parseInt(this.pageLimit090I3) == Integer
				.parseInt(formListDto.getValue())) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 *
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return "linkSubmit('includeChildBody:hmma090I3Form:pageLimit090I3Items:"
				+ this.pageLimit090I3Index + ":doSelectPageLimit');";
	}

	/*-----------ページ遷移操作-----------*/
	/**
	 * ページ番号ゲッター
	 */
	@Override
	public void setPageNum(int pageNum) {
		this.pageNum090I3 = pageNum;
	}

	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum() {
		return this.pageNum090I3;
	}

	/**
	 * １ページのデータ表示件数設定 ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {

		return this.pageLimit090I3;
	}

	/**
	 * １ページのデータ表示件数取得 ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit090I3 = pageLimit;
	}
}
