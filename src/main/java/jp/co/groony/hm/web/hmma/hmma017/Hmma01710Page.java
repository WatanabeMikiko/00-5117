/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.io.IOException;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.List;
import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.RedirectScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.DisKojinKokyakuItemDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.InterviewSheetAnswerDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.web.hmma.hmma021.Hmma021E1Page;
import jp.co.groony.util.GrStr;

/**
 * 
 * インタビューシート回答
 * 
 * @author Sumukha
 *
 */
public class Hmma01710Page extends Hmma017Page {

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma017_hmma01710";

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;
	/**
	 * 
	 */
	@PageScope
	public String questionText;
	/**
	 * 
	 */
	@PageScope
	public String choicesTextFreeAnswer;
	/**
	 * 問診票回答リスト
	 */
	@SubapplicationScope
	public List<InterviewSheetAnswerDto> interviewSheetAnswerDtoItems;

	/**
	 * 問診票回答インデックス
	 */
	@SubapplicationScope
	public int interviewSheetAnswerDtoIndex;

	/*----------------------------------------------*/
	/* 表示のみ */
	/*----------------------------------------------*/

	/**
	 * １ページのデータ件数リスト
	 */
	@SubapplicationScope
	public List<FormListDto> pageLimit01710Items;
	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit01710Index;

	/*----------------------------------------------*/
	/* ページ遷移操作情報 */
	/*----------------------------------------------*/

	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page01710;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg01710;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum01710;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg01710;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg01710;
	/**
	 * テンプレート一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit01710;
	/**
	 * LlitBox戻りページ項目維持DTO
	 */
	@SubapplicationScope
	public PageBackUpDto pageBackUpDto;

	/**
	 * 店舗グループ一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum01710;

	/**
	 * 年代
	 */
	@PageScope
	public String kyaNendaiDsp;
	/**
	 * 当社担当名
	 */
	@PageScope
	public String haUserName;
	/**
	 * 性別
	 */
	@PageScope
	public String kyaSexDsp;
	/**
	 * 血液型
	 */
	@PageScope
	public String kyaBtypeDsp;
	/**
	 * 顧客名
	 */
	@PageScope
	public String kyaNameDsp;
	/**
	 * 顧客名
	 */
	@SubapplicationScope
	public String kyaName;
	/**
	 * フリガナ
	 */
	@SubapplicationScope
	public String kyaFurigana;
	/**
	 * 生年月日
	 */
	@SubapplicationScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Date kyaBirthday;
	/**
	 * 会員番号
	 */
	@SubapplicationScope
	public String kyaKaiinNo;

	/**
	 * 登録日付
	 */
	@SubapplicationScope
	@TimestampConverter(pattern = "yyyy/MM/dd HH:mm")
	public Timestamp regDate;
	/**
	 * 公開会員番号
	 */
	@SubapplicationScope
	public String kyaPublicKaiinNo;

	/*----------------------------------------------*/
	/* 画面保持項目 */
	/*----------------------------------------------*/
	/**
	 * 顧客情報（更新用）
	 */
	@SubapplicationScope
	public KokyakuDto kyaDtoForUpd;
	/**
	 * 用途別顧客情報表示項目(個人）DTO
	 */
	@PageScope
	public DisKojinKokyakuItemDto itemDto;
	/**
	 * 顧客コード
	 */
	@SubapplicationScope
	public Integer kokyakuCd;
	/**
	 * 施術履歴画面の戻り先
	 */
	@SubapplicationScope
	public Class<?> hmma01797BackPage;
	/**
	 * Live Membersアプリ利用状況確認画面の戻り先
	 */
	@SubapplicationScope
	public Class<?> hmma01713BackPage;
	/**
	 * コースチケット履歴画面
	 */
	@SubapplicationScope
	public Class<?> hmma01711BackPage;

	/**
	 * チャージチケット履歴画面
	 */
	@SubapplicationScope
	public Class<?> hmma017D1BackPage;

	// ビューティーラッシュ add 2020/12/21 end
	/*----------------------------------------------*/
	/* 画面制御項目 */
	/*----------------------------------------------*/
	/**
	 * 顧客編集（個人）ボタンの権限フラグ
	 */
	@PageScope
	public boolean doHmma01705999AuthFlg;

	/*----------------------------------------------*/
	/* 用途別情報表示項目フラグ */
	/*----------------------------------------------*/

	/**
	 * 登録日付表示フラグ
	 */
	@PageScope
	public boolean dkoRegDate;
	/**
	 * 氏名表示フラグ
	 */
	@PageScope
	public boolean dkoName;
	/**
	 * フリガナ表示フラグ
	 */
	@PageScope
	public boolean dkoFurigana;
	/**
	 * 性別表示フラグ
	 */
	@PageScope
	public boolean dkoSex;
	/**
	 * 血液型表示フラグ
	 */
	@PageScope
	public boolean dkoBType;
	/**
	 * 生年月日表示フラグ
	 */
	@PageScope
	public boolean dkoBirthday;
	/**
	 * 会員番号表示フラグ
	 */
	@PageScope
	public boolean dkoKaiinNo;

	/*----------------------------------------------*/
	/* 項目notNull表示フラグ */
	/*----------------------------------------------*/
	/**
	 * 当社担当名
	 */
	@PageScope
	public boolean haUserNameDspFlg;
	/**
	 * フリガナ
	 */
	@PageScope
	public boolean kyaFuriganaDspFlg;
	/**
	 * 性別
	 */
	@PageScope
	public boolean kyaSexDspFlg;
	/**
	 * 血液型
	 */
	@PageScope
	public boolean kyaBtypeDspFlg;
	/**
	 * 生年月日
	 */
	@PageScope
	public boolean kyaBirthdayDspFlg;
	/**
	 * 年代
	 */
	@PageScope
	public boolean kyaNendaiDspFlg;
	/**
	 * 会員番号
	 */
	@PageScope
	public boolean kyaKaiinNoDspFlg;
	/*----------------------------------------------*/
	/* 他機能連携 */
	/*----------------------------------------------*/
	/**
	 * クレジットカード消込引渡し会員特定ID（
	 */
	@RedirectScope
	public String kyaKokyakuCdFor021E1;

	@SubapplicationScope
	public boolean posUsed;

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01710Logic hmma01710Logic;

	// ビューティーラッシュ add 2021/02/08 start
	@PageScope
	public boolean isvisible;

	// ビューティーラッシュ add 2021/02/08 end
	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/
	/**
	 * 一覧画面遷移
	 * 
	 * @return
	 */
	@TakeOver(type = TakeOverType.INCLUDE, properties = TAKE_OVER_PROPERTIES_017)
	public Class<?> doHmma01700() {

		// 一覧画面に遷移
		return Hmma01700Page.class;
	}

	/**
	 * 変更画面遷移
	 * 
	 * @return
	 */
	public Class<?> doHmma01705() {

		// 変更画面に遷移
		return Hmma01705Page.class;
	}

	/**
	 * 電子カルテ画面遷移
	 * 
	 * @return
	 */
	public Class<?> doHmma01709() {
		return Hmma01709Page.class;
	}

	// t.minamikawa
	/**
	 * クレジットカード消込画面遷移
	 * 
	 * @return
	 */
	public Class<?> doHmma021E1() {

		this.kyaKokyakuCdFor021E1 = this.kokyakuCd.toString();

		// クレジットカード消込画面に遷移
		return Hmma021E1Page.class;
	}

	/**
	 * Live Members利用状況確認画面
	 * 
	 * @return
	 */
	public Class<?> doHmma01713() {
		this.hmma01713BackPage = Hmma01710Page.class;
		// Live Members利用状況確認画面に遷移
		return Hmma01713Page.class;
	}

	/**
	 * ページ番号ゲッター
	 */
	@Override
	public void setPageNum(int pageNum) {
		this.pageNum01710 = pageNum;
	}

	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum() {
		return this.pageNum01710;
	}

	/**
	 * １ページのデータ表示件数設定 ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {

		return this.pageLimit01710;
	}

	/**
	 * １ページのデータ表示件数取得 ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit01710 = pageLimit;
	}

	/**
	 * @return
	 */
	public Class<?> initialize() throws IOException, Exception {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)) {
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		// 画面入力パラメータチェック
		if (null == this.kokyakuCd)
			throw new Exception(this.labelHelper.getLabelValue("E0000001"));

		// 顧客情報の取得
		kyaDtoForUpd = this.hmma01710Logic.getKokyakuDspData(this.getHansokuUserDto().getCompanyCd(), this.kokyakuCd);

		// 初期表示基本情報
		this.doKihon();

		// ページにセット
		this.setPageInfo();

		// 顧客グループタブの選択を初期化
		selKokyakuGroupCode = null;

		// 顧客の一括操作、インポート、エクスポート機能の表示切替フラグ
		this.customersDataImportEnableFlg = this.isCustomersDataImportEnable();

		this.searchInterviewSheetAnswer(false);

		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		// ページにセット
		this.setPageInfo();

		// 権限設定
		this.setAuthority();

		return null;
	}

	/**
	 * 複数条件による検索ボタン処理(他店舗全て)
	 */
	public Class<?> doSerchByOtherOffice() {

		if (this.newVisiterFlg == true) {
			if (GrStr.isBlank(this.schSalesTermSta) == true || GrStr.isBlank(this.schSalesTermEnd) == true) {
				throw new SRuntimeException("Wapp1179");
			}
		}
		return null;
	}

	/**
	 * 顧客グループ一覧取得処理
	 * 
	 * @param initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void searchInterviewSheetAnswer(final boolean initPageFlg) {
		// １ページのデータ件数リストの設定
		this.pageLimit01710Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		// ページ遷移操作情報セット
		this.settingPageNumInfo();
		// 全件数取得
		this.allDataCnt = this.hmma01710Logic.selectInterviewSheetAnswerCnt(this.hansokuUserDto.getCompanyCd(), this.kokyakuCd);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		this.interviewSheetAnswerDtoItems = this.hmma01710Logic.selectInterviewSheetAnswer(this,
				this.hansokuUserDto.getCompanyCd(), this.kokyakuCd);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * 
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return "linkSubmit('includeChildBody:hmma01710Form:pageLimit01710Items:" + this.pageLimit01710Index
				+ ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択項目 表示設定
	 * 
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto = this.pageLimit01710Items.get(this.pageLimit01710Index);

		if (null == this.pageLimit01710) {
			return "";
		}

		if (Integer.parseInt(this.pageLimit01710) == Integer.parseInt(formListDto.getValue())) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto = this.pageLimit01710Items.get(this.pageLimit01710Index);

		this.pageLimit01710 = formListDto.getValue();

		this.searchInterviewSheetAnswer(false);

		return null;
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * 
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if (null == this.pageItems || 0 == this.pageItems.size()) {
			return "movePage017('01710','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto = this.pageItems.get(this.pageIndex);

		return "movePage017('01710','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * 
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if (null == this.pageItems || 0 == this.pageItems.size()) {
			return "movePage017('01710','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto = this.pageItems.get(this.pageIndex);

		return "movePage017('01710','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page01710 == null ? 0 : this.page01710;
		this.clkPrevFlg = this.clkPrevFlg01710 == null ? false : this.clkPrevFlg01710;
		this.clkNextFlg = this.clkNextFlg01710 == null ? false : this.clkNextFlg01710;
		this.clkLastFlg = this.clkLastFlg01710 == null ? false : this.clkLastFlg01710;
		this.lastPageNum = this.lastPageNum01710 == null ? 0 : this.lastPageNum01710;
		this.page01710 = null;
		this.clkPrevFlg01710 = null;
		this.clkNextFlg01710 = null;
		this.clkLastFlg01710 = null;
		this.lastPageNum01710 = null;
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * 
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage017('01710','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * 
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage017('01710','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * テーブルDTOからページ情報を設定する
	 */
	public void setPageInfo() {

		// 顧客情報ページにセット
		this.kyaNendaiDsp = this.kyaDtoForUpd.getKyaNendaiDsp();
		this.haUserName = this.kyaDtoForUpd.getHaUserName();
		this.kyaSexDsp = this.kyaDtoForUpd.getKyaSexDsp();
		this.kyaBtypeDsp = this.kyaDtoForUpd.getKyaBtypeDsp();
		this.kyaNameDsp = this.kyaDtoForUpd.getKyaNameDsp();
		this.kyaName = this.kyaDtoForUpd.getKyaNameDsp(); // 「null null」回避の為kyaNameDspをセット
		this.kyaFurigana = this.kyaDtoForUpd.getKyaFurigana();
		this.kyaBirthday = this.kyaDtoForUpd.getKyaBirthday();
		this.kyaKaiinNo = this.kyaDtoForUpd.getKyaKaiinNo();
		this.regDate = this.kyaDtoForUpd.getRegDate();
		this.kyaPublicKaiinNo = this.kyaDtoForUpd.getKyaPublicKaiinNo();

		// null項目チェック
		this.notNulFlgSet();
		// ビューティーラッシュ add 2020/12/21 start
		// ビューティーラッシュ add 2020/12/21 end
		// ビューティーラッシュ add 2021/02/08 start
		this.isvisible = this.isCustomerBeautyRashi();
		// ビューティーラッシュ add 2021/02/08 end
	}

	/**
	 * ページ維持項目セット
	 */
	public void pageBackUp() {

		// ページ維持項目ＤＴＯnull対策
		if (null == this.pageBackUpDto)
			this.pageBackUpDto = new PageBackUpDto();

		this.pageBackUpDto.setPageItems(this.pageItems);
		this.pageBackUpDto.setPage(this.page);
		this.pageBackUpDto.setNowPageFlg(this.nowPageFlg);
		this.pageBackUpDto.setClkLastFlg(this.clkLastFlg);
		this.pageBackUpDto.setLastPageNum(this.lastPageNum);
		this.pageBackUpDto.setClkPrevFlg(this.clkPrevFlg);
		this.pageBackUpDto.setClkNextFlg(this.clkNextFlg);
		this.pageBackUpDto.setClkPrevBlockFlg(this.clkPrevBlockFlg);
		this.pageBackUpDto.setClkNextBlockFlg(this.clkNextBlockFlg);
		this.pageBackUpDto.setDspPrevFlg(this.dspPrevFlg);
		this.pageBackUpDto.setDspNextFlg(this.dspNextFlg);
		this.pageBackUpDto.setDspPrevBlockFlg(this.dspPrevBlockFlg);
		this.pageBackUpDto.setDspNextBlockFlg(this.dspNextBlockFlg);
		this.pageBackUpDto.setAllDataCnt(this.allDataCnt);
		this.pageBackUpDto.setDispCntFrom(this.dispCntFrom);
		this.pageBackUpDto.setDispCntTo(this.dispCntTo);

	}

	/**
	 * 項目表示フラグセット
	 */
	public void setDispFlg() {

		// 項目表示フラグセット
		this.dkoRegDate = this.itemDto.isDkoRegDate();
		this.dkoName = this.itemDto.isDkoName();
		this.dkoFurigana = this.itemDto.isDkoFurigana();
		this.dkoSex = this.itemDto.isDkoSex();
		this.dkoBType = this.itemDto.isDkoBType();
		this.dkoBirthday = this.itemDto.isDkoBirthday();
		this.dkoKaiinNo = this.itemDto.isDkoKaiinNo();

	}

	/**
	 * 基本情報表示
	 * 
	 * @return
	 */
	public Class<?> doKihon() {

		// ページにセット
		this.setPageInfo();

		// 全項目表示
		this.itemDto = this.hmma01710Logic.itemAllTrue(this);

		// 表示項目セット
		this.setDispFlg();

		return null;
	}

	/**
	 * 顧客グループタブ項目
	 * 
	 * @return
	 */
	public Class<?> doHmma01793() {

		return Hmma01793Page.class;
	}

	/**
	 * 顧客グループタブ項目
	 * 
	 * @return
	 */
	public Class<?> doHmma01703() {
		return Hmma01703Page.class;
	}

	/**
	 * 施術履歴画面へ遷移
	 * 
	 * @return
	 */
	public Class<?> doHmma01797() {
		this.hmma01797BackPage = Hmma01710Page.class;
		return Hmma01797Page.class;
	}

	/**
	 * コースチケット履歴画面遷移
	 * 
	 * @return
	 */
	public Class<?> doHmma01711() {
		this.hmma01711BackPage = Hmma01710Page.class;
		return Hmma01711Page.class;
	}

	/**
	 * チャージチケット履歴画面遷移
	 * 
	 * @return
	 */
	public Class<?> doHmma017D1() {
		this.hmma017D1BackPage = Hmma01710Page.class;
		return Hmma017D1Page.class;
	}

	/**
	 * notNullフラグセット
	 */
	public void notNulFlgSet() {

		// 当社担当名
		if (!GrStr.isBlank(this.haUserName)) {
			this.haUserNameDspFlg = true;
		} else {
			this.haUserNameDspFlg = false;
		}
		// フリガナ
		if (!GrStr.isBlank(this.kyaFurigana)) {
			this.kyaFuriganaDspFlg = true;
		} else {
			this.kyaFuriganaDspFlg = false;
		}
		// 性別
		if (!GrStr.isBlank(this.kyaSexDsp)) {
			this.kyaSexDspFlg = true;
		} else {
			this.kyaSexDspFlg = false;
		}
		// 血液型
		if (!GrStr.isBlank(this.kyaBtypeDsp)) {
			this.kyaBtypeDspFlg = true;
		} else {
			this.kyaBtypeDspFlg = false;
		}
		// 生年月日
		if (null != this.kyaBirthday) {
			this.kyaBirthdayDspFlg = true;
		} else {
			this.kyaBirthdayDspFlg = false;
		}
		// 年代
		if (!GrStr.isBlank(this.kyaNendaiDsp)) {
			this.kyaNendaiDspFlg = true;
		} else {
			this.kyaNendaiDspFlg = false;
		}
		// 会員番号
		if (!GrStr.isBlank(this.kyaPublicKaiinNo)) {
			this.kyaKaiinNoDspFlg = true;
		} else {
			this.kyaKaiinNoDspFlg = false;
		}
	}

	/**
	 * 自画面内ページ遷移
	 * 
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma01710Page.class;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * 
	 * @return
	 */
	public String getLayout() {

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 権限設定
	 */
	public void setAuthority() {

		super.setAuthority();

		// 編集ボタン権限
		this.doHmma01705999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID,
				"doHmma01705-999");

		this.posUsed = true;
	}

	/**
	 * 顧客名の有無
	 * 
	 * @return
	 */
	public boolean isNullNameValue() {

		if (GrStr.isBlank(kyaName)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 会員番号の有無
	 * 
	 * @return
	 */
	public boolean isBlankKyaKaiinNo() {

		if (GrStr.isBlank(this.kyaPublicKaiinNo)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * 
	 * @return cssのクラス名
	 */
	public String getSgrowStyleClass() {

		String ret = HmConst.CLASS_CELL_RIGHT;

		// 奇数行
		if ((interviewSheetAnswerDtoIndex + 1) % 2 == 0)
			ret += HmConst.CLASS_TABLE_ALT;

		return ret;
	}
}
