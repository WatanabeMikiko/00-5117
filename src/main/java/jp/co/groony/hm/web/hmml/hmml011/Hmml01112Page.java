package jp.co.groony.hm.web.hmml.hmml011;

import java.util.ArrayList;
import java.util.List;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.InterviewSheetAnswerDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * 初回訪問時の動機
 * 
 * @author Sumukha
 */
public class Hmml01112Page extends Hmml011Page {

	/*----------------------------------------------*/
	/* 画面表示項目 */
	/*----------------------------------------------*/
	List<InterviewSheetAnswerDto> allAnswersList = new ArrayList<InterviewSheetAnswerDto>();

	/**
	 * 顧客セルフ属性登録設定
	 */
	@SubapplicationScope
	public List<InterviewSheetAnswerDto> dispInterviewSheetAnswerDtoItems = new ArrayList<InterviewSheetAnswerDto>();

	/**
	 * 問診票回答インデックス
	 */
	@SubapplicationScope
	public int dispInterviewSheetAnswerDtoIndex;

	/**
	 * 必須フラグ、true:必須、false:任意
	 */
	@PageScope
	public boolean requiredFlag;

	/**
	 * 
	 */
	@PageScope
	public String questionText;

	/**
	 * 自由回答
	 */
	@PageScope
	public String choicesTextFreeAnswer;

	/*----------------------------------------------*/
	/* 画面入力項目 */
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

	/*----------------------------------------------*/
	/* ページ遷移操作情報 */
	/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page01112;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg01112;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum01112;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg01112;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg01112;

	/**
	 * 店舗グループ一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum01112;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit01112Items;

	/**
	 * １ページのデータ件数リストインデックス
	 */
	@PageScope
	public int pageLimit01112Index;

	/**
	 * 店舗グループ一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit01112;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * Current Page No.
	 */
	@PageScope
	public Integer curPageNo;

	/**
	 * Total Page Count
	 */
	@PageScope
	public Integer totalPageCnt;

	/**
	 * Multi Page Flag
	 */
	@PageScope
	public boolean multiPageFlag;

	/**
	 * 画面ロジック
	 */
	public transient Hmml01112Logic hmml01112Logic;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/

	public Class<?> initialize() {

		this.search(true);

		return null;
	}

	public Class<?> prerender() {

		if (!this.isKokyaku()) {
			throw new SRuntimeException("Eapp5001");
		}

		return null;
	}

	/**
	 *
	 * @param initPageFlg
	 */
	public void search(final boolean initPageFlg) {

		// １ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit01112Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		this.allAnswersList = this.hmml01112Logic.getQuestionsAnswers(this.interviewSheetAnswerDtoItems);
		if (this.allAnswersList != null) {
			this.allDataCnt = this.allAnswersList.size();
		} else {
			this.allDataCnt = 0;
		}

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		if (this.allDataCnt > 0) {

			this.dispInterviewSheetAnswerDtoItems = this.allAnswersList.subList(this.dispCntFrom - 1, this.dispCntTo);

			// ページ遷移情報を設定
			this.setPageMoveInfo(initPageFlg);

			this.multiPageFlag = this.allDataCnt > 10;
			this.curPageNo = this.pageNum01112;
			this.totalPageCnt = this.lastPageNum;
		}
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page01112 == null ? 0 : this.page01112;
		this.clkPrevFlg = this.clkPrevFlg01112 == null ? false : this.clkPrevFlg01112;
		this.clkNextFlg = this.clkNextFlg01112 == null ? false : this.clkNextFlg01112;
		this.clkLastFlg = this.clkLastFlg01112 == null ? false : this.clkLastFlg01112;
		this.lastPageNum = this.lastPageNum01112 == null ? 0 : this.lastPageNum01112;

		this.page01112 = null;
		this.clkPrevFlg01112 = null;
		this.clkNextFlg01112 = null;
		this.clkLastFlg01112 = null;
		this.lastPageNum01112 = null;
	}

	/**
	 * 自画面内ページ遷移
	 * 
	 * @return
	 */
	public Class<?> doMoveSelfPage() {

		this.search(false);

		return null;
	}

	/**
	 * 進む
	 * 
	 * @return
	 */
	public Class<?> doUpdate() {
		InterviewSheetAnswerDto interviewSheetAnswerDto = new InterviewSheetAnswerDto();

		// Delete multi-choice answers
		for (InterviewSheetAnswerDto answer : this.interviewSheetAnswerDtoItems) {
			if (HmConst.INTERVIEW_ANS_CHOICE_MULTIPLE.equals(answer.getQuestionKbn())) {

				interviewSheetAnswerDto = new InterviewSheetAnswerDto();
				interviewSheetAnswerDto.setCompanyCd(answer.getCompanyCd());
				interviewSheetAnswerDto.setKokyakuCd(answer.getKokyakuCd());
				interviewSheetAnswerDto.setInterviewSheetQuestionCd(answer.getInterviewSheetQuestionCd());

				// Delete answers for the question
				if (this.hmml01112Logic.getAnswerUpdateCount(answer.getCompanyCd(), answer.getKokyakuCd(),
						answer.getInterviewSheetQuestionCd()) > 0) {
					this.hmml01112Logic.delInterviewSheetAnswer(interviewSheetAnswerDto);
				}
			}
		}

		try {
			for (InterviewSheetAnswerDto answer : this.interviewSheetAnswerDtoItems) {
				if (null != answer.getInterviewSheetChoicesCd()) {

					if (!HmConst.INTERVIEW_ANS_CHOICE_MULTIPLE.equals(answer.getQuestionKbn())) {

						interviewSheetAnswerDto = new InterviewSheetAnswerDto();
						interviewSheetAnswerDto.setCompanyCd(answer.getCompanyCd());
						interviewSheetAnswerDto.setKokyakuCd(answer.getKokyakuCd());
						interviewSheetAnswerDto.setInterviewSheetQuestionCd(answer.getInterviewSheetQuestionCd());
						interviewSheetAnswerDto.setUpdUser(String.valueOf(answer.getKokyakuCd()));
						interviewSheetAnswerDto.setTimestamp(GrDate.getSysTimestamp());

						if (HmConst.INTERVIEW_ANS_CHOICE_SINGLE.equals(answer.getQuestionKbn())) {
							interviewSheetAnswerDto.setInterviewSheetChoicesCd(answer.getInterviewSheetChoicesCd());
							interviewSheetAnswerDto.setChoicesTextFreeAnswer(null);
						} else if (HmConst.INTERVIEW_ANS_CHOICE_FREE.equals(answer.getQuestionKbn())) {
							interviewSheetAnswerDto.setInterviewSheetChoicesCd(0);
							interviewSheetAnswerDto.setChoicesTextFreeAnswer(answer.getChoicesTextFreeAnswer());
						}

						// Delete if multiple answers exists for the question
						if (this.hmml01112Logic.getAnswerUpdateCount(answer.getCompanyCd(), answer.getKokyakuCd(),
								answer.getInterviewSheetQuestionCd()) > 1) {
							this.hmml01112Logic.delInterviewSheetAnswer(interviewSheetAnswerDto);
						}

						// Check if answer exists
						if (this.hmml01112Logic.getAnswerUpdateCount(answer.getCompanyCd(), answer.getKokyakuCd(),
								answer.getInterviewSheetQuestionCd()) > 0) {

							// Delete if blank free answer
							if (HmConst.INTERVIEW_ANS_CHOICE_FREE.equals(answer.getQuestionKbn())
									&& GrStr.isBlank(answer.getChoicesTextFreeAnswer())) {
								this.hmml01112Logic.delInterviewSheetAnswer(interviewSheetAnswerDto);
								continue;
							}

							// Update
							this.hmml01112Logic.updInterviewSheetAnswer(interviewSheetAnswerDto);
						} else {
							// Skip if blank free answer
							if (HmConst.INTERVIEW_ANS_CHOICE_FREE.equals(answer.getQuestionKbn())
									&& GrStr.isBlank(answer.getChoicesTextFreeAnswer())) {
								continue;
							}

							// Insert
							interviewSheetAnswerDto.setRegUser(String.valueOf(answer.getKokyakuCd()));
							interviewSheetAnswerDto.setRegDate(GrDate.getSysTimestamp());

							this.hmml01112Logic.insInterviewSheetAnswer(interviewSheetAnswerDto);
						}
					} else if (HmConst.INTERVIEW_ANS_CHOICE_MULTIPLE.equals(answer.getQuestionKbn())) {

						interviewSheetAnswerDto = new InterviewSheetAnswerDto();
						interviewSheetAnswerDto.setCompanyCd(answer.getCompanyCd());
						interviewSheetAnswerDto.setKokyakuCd(answer.getKokyakuCd());
						interviewSheetAnswerDto.setInterviewSheetQuestionCd(answer.getInterviewSheetQuestionCd());

						interviewSheetAnswerDto.setInterviewSheetChoicesCd(answer.getInterviewSheetChoicesCd());

						interviewSheetAnswerDto.setRegUser(String.valueOf(answer.getKokyakuCd()));
						interviewSheetAnswerDto.setRegDate(GrDate.getSysTimestamp());
						interviewSheetAnswerDto.setUpdUser(String.valueOf(answer.getKokyakuCd()));
						interviewSheetAnswerDto.setTimestamp(GrDate.getSysTimestamp());

						this.hmml01112Logic.insInterviewSheetAnswer(interviewSheetAnswerDto);
					}
				}
			}
		} catch (NotSingleRowUpdatedRuntimeException e) {
			throw new SRuntimeException("Wapp0001");
		}

		return Hmml01110Page.class;

	}

	/**
	 * 戻る
	 * 
	 * @return
	 */
	public Class<?> doBack() {

		this.goBackToFirstPage = false;

		return Hmml01111Page.class;
	}

	/*-----------ページ遷移操作-----------*/
	/**
	 * ページ番号ゲッター
	 */
	@Override
	public void setPageNum(int pageNum) {
		this.pageNum01112 = pageNum;
	}

	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum() {
		return this.pageNum01112;
	}

	/**
	 * １ページのデータ表示件数設定 ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {

		return this.pageLimit01112;
	}

	/**
	 * １ページのデータ表示件数取得 ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit01112 = pageLimit;
	}
}
