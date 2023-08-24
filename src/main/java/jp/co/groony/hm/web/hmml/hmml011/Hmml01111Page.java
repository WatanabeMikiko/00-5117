package jp.co.groony.hm.web.hmml.hmml011;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.InterviewSheetAnswerDto;
import jp.co.groony.hm.dto.InterviewSheetChoicesAnswersDto;
import jp.co.groony.hm.dto.InterviewSheetQuestionChoicesDto;
import jp.co.groony.util.GrStr;

/**
 * セルフ属性登録 顧客メールアドレス編集
 * 
 * @author nidhi
 */
public class Hmml01111Page extends Hmml011Page {

	/*----------------------------------------------*/
	/* 画面表示項目 */
	/*----------------------------------------------*/

	/**
	 * 問診票設問一覧インデックス
	 */
	@SubapplicationScope
	public int questionIndex;

	/**
	 * 問診票設問一覧
	 */
	@SubapplicationScope
	public List<InterviewSheetQuestionChoicesDto> questionItems;

	/**
	 * 問診票設問一覧インデックス
	 */
	@SubapplicationScope
	public int choiceIndex;

	/**
	 * 問診票設問一覧
	 */
	@SubapplicationScope
	public List<InterviewSheetChoicesAnswersDto> choiceItems;

	/*----------------------------------------------*/
	/* 画面入力項目 */
	/*----------------------------------------------*/

	/**
	 * 必須フラグ、true:必須、false:任意
	 */
	@PageScope
	public boolean requiredFlag;

	/**
	 * Error Flag
	 */
	@PageScope
	public boolean errorFlag;

	/**
	 * 設問
	 */
	@PageScope
	public String questionText;

	/**
	 * 選択肢
	 */
	@PageScope
	public String choicesText;

	/**
	 * 問診票選択肢コード
	 */
	@PageScope
	public Integer interviewSheetChoicesCd;

	/**
	 * 問診票設問コード
	 */
	@PageScope
	public Integer interviewSheetQuestionCd;

	/**
	 * 問診票選択肢コード(問診票選択肢コード:0は自由回答)
	 */
	@PageScope
	public Integer choice;

	/**
	 * 自由回答
	 */
	@PageScope
	public String choicesTextFreeAnswer;
	
	/**
	 *  ファイルタイトル
	 */
	@PageScope
	public String fileTitle;

	/**
	 * 回答区分、0:単一回答、1:複数回答、2:自由回答
	 */
	@PageScope
	public boolean questionKbnSingleFlag;
	/**
	 * 回答区分、0:単一回答、1:複数回答、2:自由回答
	 */
	@PageScope
	public boolean questionKbnMultipleFlag;
	/**
	 * 回答区分、0:単一回答、1:複数回答、2:自由回答
	 */
	@PageScope
	public boolean questionKbnFreeFlag;

	/**
	 * 複数回答
	 */
	@PageScope
	public boolean answerMultiChoiceChecked;

	/**
	 * 自由回答
	 */
	@PageScope
	public Integer rdoBtn;

	/**
	 * 問診票選択肢コード
	 */
	@PageScope
	public Integer rdoBtnValue;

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

	/*----------------------------------------------*/
	/* ページ遷移操作情報 */
	/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page01111;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg01111;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum01111;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg01111;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg01111;

	/**
	 * 店舗グループ一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum01111;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit01111Items;

	/**
	 * １ページのデータ件数リストインデックス
	 */
	@PageScope
	public int pageLimit01111Index;

	/**
	 * 店舗グループ一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit01111;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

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
	public transient Hmml01111Logic hmml01111Logic;
	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/

	public Class<?> initialize() {
		if (this.goBackToFirstPage)
			this.search(true);
		else
			this.search(false);

		this.goBackToFirstPage = true;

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
		this.pageLimit01111Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		this.allDataCnt = this.hmml01111Logic.getQuestionsCount(this.kokyakuDto.getCompanyCd(),
				this.kokyakuDto.getKokyakuCd());

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		this.questionItems = this.hmml01111Logic.getQuestions(this.kokyakuDto.getCompanyCd(),
				this.kokyakuDto.getKokyakuCd(), this);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		this.multiPageFlag = this.allDataCnt > 10;
		this.curPageNo = this.pageNum01111;
		if (multiPageFlag) {
			this.totalPageCnt = this.pageItems.get(pageItems.size() - 1).getPage();
		}
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page01111 == null ? 0 : this.page01111;
		this.clkPrevFlg = this.clkPrevFlg01111 == null ? false : this.clkPrevFlg01111;
		this.clkNextFlg = this.clkNextFlg01111 == null ? false : this.clkNextFlg01111;
		this.clkLastFlg = this.clkLastFlg01111 == null ? false : this.clkLastFlg01111;
		this.lastPageNum = this.lastPageNum01111 == null ? 0 : this.lastPageNum01111;

		this.page01111 = null;
		this.clkPrevFlg01111 = null;
		this.clkNextFlg01111 = null;
		this.clkLastFlg01111 = null;
		this.lastPageNum01111 = null;
	}

	/**
	 * Save Answers
	 *
	 */
	private boolean saveAnswers() {

		List<InterviewSheetAnswerDto> isaDtoItems = new ArrayList<InterviewSheetAnswerDto>();
		InterviewSheetAnswerDto interviewSheetAnswerDto = new InterviewSheetAnswerDto();
		int tickCnt = 0, errorCnt = 0;
		for (int i = 0; i < this.questionItems.size(); i++) {

			this.questionItems.get(i).setErrorFlag(false);

			if (!HmConst.INTERVIEW_ANS_CHOICE_MULTIPLE.equals(this.questionItems.get(i).getQuestionKbn())) {

				interviewSheetAnswerDto = new InterviewSheetAnswerDto();
				interviewSheetAnswerDto.setCompanyCd(this.questionItems.get(i).getCompanyCd());
				interviewSheetAnswerDto.setKokyakuCd(this.kokyakuDto.getKokyakuCd());
				interviewSheetAnswerDto
						.setInterviewSheetQuestionCd(this.questionItems.get(i).getInterviewSheetQuestionCd());
				interviewSheetAnswerDto.setQuestionText(this.questionItems.get(i).getQuestionText());
				interviewSheetAnswerDto.setQuestionKbn(this.questionItems.get(i).getQuestionKbn());
				interviewSheetAnswerDto.setDspOrder(this.questionItems.get(i).getDspOrder());
				interviewSheetAnswerDto.setRequiredFlag(this.questionItems.get(i).isRequiredFlag());

				if (HmConst.INTERVIEW_ANS_CHOICE_SINGLE.equals(this.questionItems.get(i).getQuestionKbn())) {
					if (this.questionItems.get(i).isRequiredFlag() && (null == this.questionItems.get(i).getChoice()
							|| this.questionItems.get(i).getChoice() <= 0)) {
						this.questionItems.get(i).setErrorFlag(true);
						errorCnt++;
						continue;
					}

					interviewSheetAnswerDto.setInterviewSheetChoicesCd(this.questionItems.get(i).getChoice());

				} else if (HmConst.INTERVIEW_ANS_CHOICE_FREE.equals(this.questionItems.get(i).getQuestionKbn())) {

					if (this.questionItems.get(i).isRequiredFlag()
							&& GrStr.isBlank(this.questionItems.get(i).getChoicesTextFreeAnswer())) {
						this.questionItems.get(i).setErrorFlag(true);
						errorCnt++;
						continue;
					}

					interviewSheetAnswerDto.setInterviewSheetChoicesCd(0);
					interviewSheetAnswerDto
							.setChoicesTextFreeAnswer(this.questionItems.get(i).getChoicesTextFreeAnswer());
				}

				isaDtoItems.add(interviewSheetAnswerDto);
			} else if (HmConst.INTERVIEW_ANS_CHOICE_MULTIPLE.equals(this.questionItems.get(i).getQuestionKbn())) {

				tickCnt = 0;

				for (InterviewSheetChoicesAnswersDto choice : this.questionItems.get(i).getChoiceItems()) {

					if (choice.isAnswerMultiChoiceChecked()) {
						tickCnt++;
						interviewSheetAnswerDto = new InterviewSheetAnswerDto();

						interviewSheetAnswerDto.setCompanyCd(this.questionItems.get(i).getCompanyCd());
						interviewSheetAnswerDto.setKokyakuCd(this.kokyakuDto.getKokyakuCd());
						interviewSheetAnswerDto
								.setInterviewSheetQuestionCd(this.questionItems.get(i).getInterviewSheetQuestionCd());
						interviewSheetAnswerDto.setQuestionText(this.questionItems.get(i).getQuestionText());
						interviewSheetAnswerDto.setInterviewSheetChoicesCd(choice.getInterviewSheetChoicesCd());
						interviewSheetAnswerDto.setQuestionKbn(this.questionItems.get(i).getQuestionKbn());
						interviewSheetAnswerDto.setDspOrder(this.questionItems.get(i).getDspOrder());
						interviewSheetAnswerDto.setRequiredFlag(this.questionItems.get(i).isRequiredFlag());
						interviewSheetAnswerDto.setChoicesTextFreeAnswer(choice.getChoicesText());

						isaDtoItems.add(interviewSheetAnswerDto);
					}
				}

				if (tickCnt <= 0) {
					interviewSheetAnswerDto = new InterviewSheetAnswerDto();

					interviewSheetAnswerDto.setCompanyCd(this.questionItems.get(i).getCompanyCd());
					interviewSheetAnswerDto.setKokyakuCd(this.kokyakuDto.getKokyakuCd());
					interviewSheetAnswerDto
							.setInterviewSheetQuestionCd(this.questionItems.get(i).getInterviewSheetQuestionCd());
					interviewSheetAnswerDto.setQuestionText(this.questionItems.get(i).getQuestionText());
					interviewSheetAnswerDto.setQuestionKbn(this.questionItems.get(i).getQuestionKbn());
					interviewSheetAnswerDto.setDspOrder(this.questionItems.get(i).getDspOrder());
					interviewSheetAnswerDto.setRequiredFlag(this.questionItems.get(i).isRequiredFlag());

					isaDtoItems.add(interviewSheetAnswerDto);
				}

				if (this.questionItems.get(i).isRequiredFlag() && tickCnt <= 0) {
					this.questionItems.get(i).setErrorFlag(true);
					errorCnt++;
					continue;
				}
			}
		}

		// Remove existing answers
		Iterator<InterviewSheetAnswerDto> userAns = isaDtoItems.iterator();
		while (userAns.hasNext()) {
			InterviewSheetAnswerDto ans = userAns.next();

			Iterator<InterviewSheetAnswerDto> oldUserAns = interviewSheetAnswerDtoItems.iterator();
			while (oldUserAns.hasNext()) {
				InterviewSheetAnswerDto oldAns = oldUserAns.next();
				if (ans.getCompanyCd().equals(oldAns.getCompanyCd()) && ans.getKokyakuCd().equals(oldAns.getKokyakuCd())
						&& ans.getInterviewSheetQuestionCd().equals(oldAns.getInterviewSheetQuestionCd())) {

					oldUserAns.remove();
				}
			}
		}

		// Replace with user answers
		this.interviewSheetAnswerDtoItems.addAll(isaDtoItems);

		// Update question list
		for (int i = 0; i < this.questionItems.size(); i++) {
			if (!HmConst.INTERVIEW_ANS_CHOICE_FREE.equals(this.questionItems.get(i).getQuestionKbn())) {
				// Choices
				List<InterviewSheetChoicesAnswersDto> choices = this.hmml01111Logic.getChoicesByQuestion(
						this.questionItems.get(i).getCompanyCd(),
						this.questionItems.get(i).getInterviewSheetQuestionCd());

				// Answers
				for (InterviewSheetAnswerDto answer : this.interviewSheetAnswerDtoItems) {

					for (int j = 0; j < choices.size(); j++) {
						if (answer.getCompanyCd().equals(choices.get(j).getCompanyCd())
								&& answer.getKokyakuCd().equals(this.kokyakuDto.getKokyakuCd())
								&& answer.getInterviewSheetQuestionCd()
										.equals(choices.get(j).getInterviewSheetQuestionCd())
								&& choices.get(j).getInterviewSheetChoicesCd()
										.equals(answer.getInterviewSheetChoicesCd())) {

							InterviewSheetChoicesAnswersDto choiceAns = new InterviewSheetChoicesAnswersDto();

							choiceAns.setCompanyCd(choices.get(j).getCompanyCd());
							choiceAns.setKokyakuCd(choices.get(j).getKokyakuCd());
							choiceAns.setInterviewSheetQuestionCd(choices.get(j).getInterviewSheetQuestionCd());
							choiceAns.setInterviewSheetChoicesCd(choices.get(j).getInterviewSheetChoicesCd());
							choiceAns.setRdoBtnValue(choices.get(j).getRdoBtnValue());
							choiceAns.setChoicesText(choices.get(j).getChoicesText());
							choiceAns.setChoice(answer.getInterviewSheetChoicesCd());
							choiceAns.setAnswerMultiChoiceChecked(true);

							choices.set(j, choiceAns);
						}
					}
				}

				this.questionItems.get(i).setChoiceItems(choices);
			}
		}

		if (errorCnt > 0) {
			throw new SRuntimeException("Wapp5023");
		}

		return true;
	}

	/**
	 * 自画面内ページ遷移
	 * 
	 * @return
	 */
	public Class<?> doMoveSelfPage() {

		if (clkNextFlg01111) {
			this.saveAnswers();
		}

		this.search(false);

		return null;
	}

	/**
	 * 登録内容確認
	 * 
	 * @return
	 */
	public Class<?> doConfirm() {

		if (!this.saveAnswers()) {
			return Hmml01111Page.class;
		}

		return Hmml01112Page.class;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * 
	 * @return cssのクラス名
	 */
	public String getSectionQnAStyleClass() {

		String ret = "";
		if (this.questionItems.get(questionIndex).isErrorFlag()) {
			ret = "group_alert";
		}

		return ret;
	}

	/*-----------ページ遷移操作-----------*/
	/**
	 * ページ番号ゲッター
	 */
	@Override
	public void setPageNum(int pageNum) {
		this.pageNum01111 = pageNum;
	}

	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum() {
		return this.pageNum01111;
	}

	/**
	 * １ページのデータ表示件数設定 ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {

		return this.pageLimit01111;
	}

	/**
	 * １ページのデータ表示件数取得 ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit01111 = pageLimit;
	}
	
	/**
	 *質問ファイル Href オンクリック Onclick。
	 * 
	 * @return
	 * @throws IOException
	 */
	public String getUploadedFileHref() throws IOException {
		InterviewSheetQuestionChoicesDto isq = this.questionItems.get(this.questionIndex);
		return this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY)
				+ HmConst.COMPANY_FOLDER_NAME + "/" + isq.getCompanyCd() + "/" + HmConst.INTERVIEW_SHEET_FOLDER_NAME
				+ "/" + HmConst.QUESTIONERY_FOLDER_NAME + "/" + isq.fileName + "?newwindow=true";
	}

	/**
	 * FileNameのnullチェック
	 * 
	 * @return
	 */
	public boolean getFileNameNull() {
		return null != this.questionItems.get(this.questionIndex).getFileName();
	}
}
