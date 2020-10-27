/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.IOException;
import java.sql.Time;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.web.hmma.hmma090.dto.WeekTimeDto;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 新規予約フォーム 店舗一覧
 *
 */
public class Hmma09007Page extends Hmma090I0Page {

	/*----------------------------------------------*/
	/* 画面表示項目 */
	/*----------------------------------------------*/

	/**
	 * 月曜 受付開始時間
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Time monStartTime;
	/**
	 * 月曜 受付終了時間
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Time monEndTime;

	/**
	 * 火曜 受付開始時間
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Time tueStartTime;
	/**
	 * 火曜 受付終了時間
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Time tueEndTime;

	/**
	 * 水曜 受付開始時間
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Time wedStartTime;
	/**
	 * 水曜 受付終了時間
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Time wedEndTime;

	/**
	 * 木曜 受付開始時間
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Time thursStartTime;
	/**
	 * 木曜 受付終了時間
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Time thursEndTime;

	/**
	 * 金曜 受付開始時間
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Time friStartTime;
	/**
	 * 金曜 受付終了時間
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Time friEndTime;

	/**
	 * 土曜 受付開始時間
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Time satStartTime;
	/**
	 * 土曜 受付終了時間
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Time satEndTime;

	/**
	 * 日曜 受付開始時間
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Time sunStartTime;
	/**
	 * 日曜 受付終了時間
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Time sunEndTime;


	//新規予約の有効有無
	@PageScope
	public boolean newReservationFormFlg;

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/
	/**
	 * フォーム番号
	 */
	@SubapplicationScope
	public Integer formNo;

	/**
	 * フォームタイトル
	 */
	@SubapplicationScope
	public String formTitle;
	/**
	 * 曜日ごと受付時間
	 */
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 編集権限有無
	 */
	@PageScope
	public boolean lMServiceFuncEdit;
	/*----------------------------------------------*/
	/* ページ遷移操作情報 */
	/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page09007;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg09007;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum09007;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg09007;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg09007;

	/**
	 * 店舗グループ一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum09007;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit09007Items;

	/**
	 * １ページのデータ件数リストインデックス
	 */
	@PageScope
	public int pageLimit09007Index;

	/**
	 * 店舗グループ一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit09007;

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma09007Logic hmma09007Logic;

	/**
	 * @return
	 */
	public Class<?> initialize() throws Exception {
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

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
			return Hmma09008Page.class;
		}

		// 有効機能の取得
		if (appFunctionCds == null) {
			appFunctionCds = hmma090I0Logic.getAppFunctionCdArray(this
					.getHansokuUserDto().getCompanyCd());
		}

    	//LM設定の権限
    	this.hmma090I0Logic.setLMServiceFunc(this, this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd());

    	//編集権限有無
    	//フル権限
    	this.lMServiceFuncEdit = this.hmma09007Logic.isLMServiceFunc(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd(),
    			"29", "22");
    	//フル権限が無ければ、予約受付時間のみの権限
    	if (!this.lMServiceFuncEdit) {
			this.lMServiceFuncEdit = this.hmma09007Logic.isLMServiceFunc(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd(),
				"29", "23");
    	}

		return null;
	}

	/**
	 *
	 * @author shimajiri;2010/08/12
	 * @param initPageFlg
	 */
	public void serch(final boolean initPageFlg) {

		// １ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit09007Items = this.hmCommonLogic.getFormList(null,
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

			//新規予約の有効有無
			if (this.officeItems != null) {
				//新規予約フォームフラグのリスト
				List<ReservationTextManagementDto> reservationTextManagementDtoList = this.hmma09007Logic.selectNewFormFlgListByTenpoGroupNo(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getTenpoGroupNo());
				for (OfficeDto officeDto : this.officeItems) {
					if (reservationTextManagementDtoList != null) {
						for (ReservationTextManagementDto reservationTextManagementDto : reservationTextManagementDtoList) {
							if (officeDto.getOfficeCd().equals(reservationTextManagementDto.getOfficeCd())) {
								officeDto.setNewReservationFormFlg(reservationTextManagementDto.isNewReservationFormFlg());
								break;
							}
						}
					}
				}
			}
		}

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto = this.pageLimit09007Items
				.get(this.pageLimit09007Index);

		this.pageLimit09007 = formListDto.getValue();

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
		return Hmma09007Page.class;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page09007 == null ? 0 : this.page09007;
		this.clkPrevFlg = this.clkPrevFlg09007 == null ? false
				: this.clkPrevFlg09007;
		this.clkNextFlg = this.clkNextFlg09007 == null ? false
				: this.clkNextFlg09007;
		this.clkLastFlg = this.clkLastFlg09007 == null ? false
				: this.clkLastFlg09007;
		this.lastPageNum = this.lastPageNum09007 == null ? 0
				: this.lastPageNum09007;

		this.page09007 = null;
		this.clkPrevFlg09007 = null;
		this.clkNextFlg09007 = null;
		this.clkLastFlg09007 = null;
		this.lastPageNum09007 = null;
	}


	/**
	 * 設定画面へ
	 *
	 * @return
	 */
	public Class<?> doConfiguration() {
		office = officeItems.get(officeIndex);
		return Hmma09008Page.class;
	}

	/**
	 * 設定の削除
	 *
	 * @return
	 */
	public Class<?> doDelete() {
		this.hmma09007Logic.delete(this.getHansokuUserDto().getCompanyCd(), this.formNo, officeItems.get(officeIndex).getOfficeCd());

		this.serch(false);
		return null;
	}

	/**
	 * 新規予約フォーム 商品選択
	 * @return
	 */
	public Class<?> doHmma09006() {
		return Hmma09006Page.class;
	}

	/**
	 * 予約受付時間の一括設定
	 * @return
	 */
	public Class<?> doHmma09011() {
		return Hmma09011Page.class;
	}

	/**
	 * onclickイベント：javascliptパラメータ変更ダイナミックプロパティ
	 */
	public String getdoConfigurationrowOnclick() {
		return 	"linkSubmit('includeChildBody:hmma09007Form:officeItems:" + this.officeIndex + ":doConfiguration');";
	}

	/**
	 * onclickイベント：javascliptパラメータ変更ダイナミックプロパティ
	 */
	public String getdoDeleteLinkOnclick() {
		return 	"linkSubmit('includeChildBody:hmma09007Form:officeItems:" + this.officeIndex + ":doDelete');";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 *
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if (null == this.pageItems || 0 == this.pageItems.size()) {
			return "movePage090('09007','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto = this.pageItems.get(this.pageIndex);

		return "movePage090('09007','doMoveSelfPage'," + pageMoveDto.getPage()
				+ ",false,false,false,0)";
	}

	/**
	 * 表示件数選択項目 表示設定
	 *
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto = this.pageLimit09007Items
				.get(this.pageLimit09007Index);

		if (null == this.pageLimit09007) {
			return "";
		}

		if (Integer.parseInt(this.pageLimit09007) == Integer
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

		return "linkSubmit('includeChildBody:hmma09007Form:pageLimit09007Items:"
				+ this.pageLimit09007Index + ":doSelectPageLimit');";
	}

	/*-----------ページ遷移操作-----------*/
	/**
	 * ページ番号ゲッター
	 */
	@Override
	public void setPageNum(int pageNum) {
		this.pageNum09007 = pageNum;
	}

	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum() {
		return this.pageNum09007;
	}

	/**
	 * １ページのデータ表示件数設定 ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {

		return this.pageLimit09007;
	}

	/**
	 * １ページのデータ表示件数取得 ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit09007 = pageLimit;
	}

	/**
	 * 店舗ごと予約受付時間
	 * @return
	 */
	public List<WeekTimeDto> getWeekTimeDtoItems() {

		return  this.hmma09007Logic.getWeekTimeDtoList(this.getHansokuUserDto().getCompanyCd(), this.formNo, officeItems.get(officeIndex).getOfficeCd());

	}
	public void setWeekTimeDtoItems(List<WeekTimeDto> weekTimeDtoList) {
	}

	/**
	 * 月曜の時間有無
	 * @return
	 */
	public boolean isMonTime() {
		return monStartTime != null && monEndTime != null;
	}
	/**
	 * 火曜の時間有無
	 * @return
	 */
	public boolean isTueTime() {
		return tueStartTime != null && tueEndTime != null;
	}
	/**
	 * 水曜の時間有無
	 * @return
	 */
	public boolean isWedTime() {
		return wedStartTime != null && wedEndTime != null;
	}
	/**
	 * 木曜の時間有無
	 * @return
	 */
	public boolean isThursTime() {
		return thursStartTime != null && thursEndTime != null;
	}
	/**
	 * 金曜の時間有無
	 * @return
	 */
	public boolean isFriTime() {
		return friStartTime != null && friEndTime != null;
	}
	/**
	 * 土曜の時間有無
	 * @return
	 */
	public boolean isSatTime() {
		return satStartTime != null && satEndTime != null;
	}
	/**
	 * 日曜の時間有無
	 * @return
	 */
	public boolean isSunTime() {
		return sunStartTime != null && sunEndTime != null;
	}

	/**
	 * 設定の有無
	 *
	 * @return
	 */
	public boolean isExists() {
		int cnt = this.hmma09007Logic.getCntNewReservationFormOffice(this.getHansokuUserDto().getCompanyCd(), this.formNo, officeItems.get(officeIndex).getOfficeCd());
		return cnt > 0;
	}
}
