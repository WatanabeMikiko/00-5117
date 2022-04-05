/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.InterviewSheetQuestionDto;

/**
 * 問診票設問のメンテナンス
 * 
 * @author Nidhi
 *
 */
public class Hmma090O0Page extends Hmma090Page {

	/*----------------------------------------------*/
	/* 画面入力項目 */
	/*----------------------------------------------*/

	/**
	 * 順序（追加用）
	 */
	@Required(target = "doInsert")
	@Length(maximum = 3, target = "doInsert")
	@NumberLength(integralMax = 9, target = "doInsert")
	@PageScope
	public Integer dspOrderForIns;

	/**
	 * 設問（追加用）
	 */
	@Required(target = "doInsert")
	@Length(maximum = 30, target = "doInsert")
	@RegularExpression(messageId = "Wapp0008", pattern = "[^｡-ﾟ]*", target = "doInsert")
	@PageScope
	public String questionTextForIns;

	/**
	 * 設問表示する/表示しない（追加用）
	 */
	@Required(target = "doInsert")
	@PageScope
	public String dspKbnForIns;

	/**
	 * 回答区分、0:単一回答、1:複数回答、2:自由回答（追加用）
	 */
	@Required(target = "doInsert")
	@PageScope
	public String questionKbnForIns;

	/**
	 * 必須フラグ、true:必須、false:任意（追加用）
	 */
	@Required(target = "doInsert")
	@PageScope
	public boolean requiredFlagForIns;

////一覧/////

	/**
	 * 順序（一覧用）
	 */
	@Required(target = "doUpdate")
	@Length(maximum = 3, target = "doUpdate")
	@NumberLength(integralMax = 9, target = "doUpdate")
	@PageScope
	public Integer dspOrder;

	/**
	 * 設問（一覧用）
	 */
	@Required(target = "doUpdate")
	@Length(maximum = 50, target = "doUpdate")
	@RegularExpression(messageId = "Wapp0008", pattern = "[^｡-ﾟ]*", target = "doUpdate")
	@PageScope
	public String questionText;

	/**
	 * 表示（一覧用）
	 */
	@Required(target = "doUpdate")
	@PageScope
	public String dspKbn;

	/**
	 * 回答区分（一覧用）
	 */
	@Required(target = "doUpdate")
	@PageScope
	public String questionKbn;

	/**
	 * 必須（一覧用）
	 */
	@Required(target = "doUpdate")
	@PageScope
	public boolean requiredFlag;

	/**
	 * 問診票設問リスト
	 */
	@SubapplicationScope
	public List<InterviewSheetQuestionDto> interviewSheetQuestionDtoItems;

	/**
	 * 問診票設問リストインデックス
	 */
	@SubapplicationScope
	public int interviewSheetQuestionDtoIndex;

	/*----------------------------------------------*/
	/* 画面表示項目 */
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面保持項目 */
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面制御項目 */
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma090O0Logic hmma090O0Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma090O0";

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)) {
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		// 有効機能の取得
		if (appFunctionCds == null) {
			appFunctionCds = hmma090O0Logic.getAppFunctionCdArray(this.getHansokuUserDto().getCompanyCd());
		}

		// 問診票設問リストの取得
		search();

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
		// 権限設定
		this.setAuthority();

		return null;
	}

	public void search() {
		// 問診票設問リストの取得
		this.interviewSheetQuestionDtoItems = this.hmma090O0Logic
				.getInterviewSheetQuestionDtoList(this.getHansokuUserDto().getCompanyCd());
	}

	/**
	 * 設定
	 *
	 * @return
	 */
	@TakeOver(type = TakeOverType.INCLUDE, properties = "")
	public Class<?> doHmma090O1() {

		if (null == this.interviewSheetQuestionDtoItems.get(interviewSheetQuestionDtoIndex)) {
			return null;
		}

		this.dspOrderForIns = null;
		this.questionTextForIns = null;
		this.dspKbnForIns = "0";
		this.questionKbnForIns = "0";
		this.requiredFlagForIns = false;

		return Hmma090O1Page.class;
	}

	/**
	 * 編集ボタンのオンクリックイベント
	 * 
	 * @return
	 */
	public String getdoHmma090O1LinkOnclick() {

		return "linkSubmit('includeChildBody:hmma090O0Form:interviewSheetQuestionDtoItems:"
				+ this.interviewSheetQuestionDtoIndex + ":doHmma090O1');";

	}

	/**
	 * 追加
	 */
	public Class<?> doInsert() {

		// データ チェック
		Integer countData = this.hmma090O0Logic.interviewSheetQuestionDao
				.selectByQuestionCount(this.getHansokuUserDto().getCompanyCd(), this.dspOrderForIns);

		if (0 < countData) {
			Object[] args = { "重複した表示順の問診票設問情報は追加" };
			throw new SRuntimeException("Wapp1916", args);
		}

		// 登録
		this.hmma090O0Logic.insInterviewSheetQuestion(this);

		FacesMessageUtil.addInfoMessage("Iapp1995"); // [問診票設問情報を追加しました]

		// 入力領域のクリア
		this.dspOrderForIns = null;
		this.questionTextForIns = null;
		this.dspKbnForIns = "0";
		this.questionKbnForIns = "0";
		this.requiredFlagForIns = false;

		// 問診票設問リストの取得
		search();

		return null;
	}

	/**
	 * 更新
	 * 
	 * @return
	 */
	public Class<?> doUpdate() {

		// 既存問診票設問情報を取得
		List<InterviewSheetQuestionDto> wkInterviewSheetQuestionItems = this.hmma090O0Logic
				.getInterviewSheetQuestionDtoList(this.getHansokuUserDto().getCompanyCd());

		// 変更されている場合のみ更新
		if (null != wkInterviewSheetQuestionItems) {

			// 同一表示順データ チェック
			List<Integer> dspOrderList = new ArrayList<Integer>();
			for (InterviewSheetQuestionDto isqDto : this.interviewSheetQuestionDtoItems) {
				if (dspOrderList.contains(isqDto.getDspOrder())) {
					Object[] args = { "重複した表示順の問診票設問情報は変更" };
					throw new SRuntimeException("Wapp1916", args);
				}
				dspOrderList.add(isqDto.getDspOrder());
			}

			for (InterviewSheetQuestionDto wkInterviewSheetQuestionDto : wkInterviewSheetQuestionItems) {

				for (InterviewSheetQuestionDto interviewSheetQuestionDto : this.interviewSheetQuestionDtoItems) {

					if (wkInterviewSheetQuestionDto.getCompanyCd().equals(interviewSheetQuestionDto.getCompanyCd())
							&& wkInterviewSheetQuestionDto.getInterviewSheetQuestionCd()
									.equals(interviewSheetQuestionDto.getInterviewSheetQuestionCd())
							&& (!wkInterviewSheetQuestionDto.getQuestionText()
									.equals(interviewSheetQuestionDto.getQuestionText())
									|| !wkInterviewSheetQuestionDto.getDspOrder()
											.equals(interviewSheetQuestionDto.getDspOrder())
									|| !wkInterviewSheetQuestionDto.getDspKbn()
											.equals(interviewSheetQuestionDto.getDspKbn())
									|| !wkInterviewSheetQuestionDto.getQuestionKbn()
											.equals(interviewSheetQuestionDto.getQuestionKbn())
									|| wkInterviewSheetQuestionDto.isRequiredFlag() != interviewSheetQuestionDto
											.isRequiredFlag())) {

						// 更新
						this.hmma090O0Logic.updInterviewSheetQuestion(interviewSheetQuestionDto,
								this.getHansokuUserDto().getHaUserId());
					}
				}
			}
		}

		FacesMessageUtil.addInfoMessage("Iapp1996"); // [問診票設問情報を保存しました]

		// 問診票設問リストの取得
		search();

		return null;

	}

	/**
	 * 削除
	 * 
	 * @return
	 */
	public Class<?> doDelete() {

		// 問診票設問情報削除時、設問項目情報存在チェック
		// データ チェック
		Integer countData = this.hmma090O0Logic.interviewSheetQuestionDao.selectByQuestionUpdateCount(
				this.interviewSheetQuestionDtoItems.get(this.interviewSheetQuestionDtoIndex).getCompanyCd(),
				this.interviewSheetQuestionDtoItems.get(this.interviewSheetQuestionDtoIndex)
						.getInterviewSheetQuestionCd());

		if (0 >= countData) {
			Object[] args = { "問診票設問" };
			throw new SRuntimeException("Wapp1925", args); // [削除できません。問診票設問項目情報が登録されていません。]
		}

		// 削除
		this.hmma090O0Logic.delInterviewSheetQuestion(
				this.interviewSheetQuestionDtoItems.get(this.interviewSheetQuestionDtoIndex).getCompanyCd(),
				this.interviewSheetQuestionDtoItems.get(this.interviewSheetQuestionDtoIndex)
						.getInterviewSheetQuestionCd(),
				true, this.getHansokuUserDto().getHaUserId());

		FacesMessageUtil.addInfoMessage("Iapp1997"); // [問診票設問情報を削除しました]

		// 問診票設問リストの取得
		search();

		return null;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority() {

	}

	/*----------------------------------------------*/
	/* ページ遷移メソッド */
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* ダイナミックプロパティ */
	/*----------------------------------------------*/

	/**
	 * Itemsの削除ボタンのonclickイベント
	 * 
	 * @return
	 */
	public String getQuestionDelLinkOnclick() {
		return "linkQuestionDelRow('" + this.interviewSheetQuestionDtoIndex + "');";
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * 
	 * @return cssのクラス名
	 */
	public String getSgrowStyleClass() {

		String ret = HmConst.CLASS_CELL_RIGHT;

		// 奇数行
		if ((interviewSheetQuestionDtoIndex + 1) % 2 == 0)
			ret += HmConst.CLASS_TABLE_ALT;

		return ret;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * 
	 * @return cssのクラス名
	 */
	public String getDoHmma090O1LinkClass() {

		String clss = "btn btn_6c mr10";

		if (interviewSheetQuestionDtoItems.get(interviewSheetQuestionDtoIndex).getQuestionKbn()
				.equals(HmConst.INTERVIEW_ANS_CHOICE_FREE)) {
			clss = "btn btn_6c mr10 disabled ";
		}

		return clss;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * 
	 * @return cssのクラス名
	 */
	public boolean getdoHmma090O1Disabled() {

		if (interviewSheetQuestionDtoItems.get(interviewSheetQuestionDtoIndex).getQuestionKbn()
				.equals(HmConst.INTERVIEW_ANS_CHOICE_FREE)) {
			return true;
		} else {
			return false;
		}

	}

	/**
	 * 空サブミット用のダミー
	 * 
	 * @return
	 */
	public Class<?> doReflesh() {
		return null;
	}

	/*----------------------------------------------*/
	/* プロパティ */
	/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * 
	 * @return
	 */
	public String getLayout() {

		return HmConst.HMMA_LAYOUT_HTML;
	}

}
