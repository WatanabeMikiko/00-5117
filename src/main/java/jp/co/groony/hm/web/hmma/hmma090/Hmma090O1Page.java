package jp.co.groony.hm.web.hmma.hmma090;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.util.UploadedFile;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.InterviewSheetChoicesDto;
import jp.co.groony.hm.dto.InterviewSheetQuestionDto;
import jp.co.groony.util.GrFile;

/**
 * 問診票選択肢設定
 * 
 * @author T.Ohuchi
 */
public class Hmma090O1Page extends Hmma090Page {

	/*-----------------------------------------------*/
	/*-画面入力項目									-*/
	/*-----------------------------------------------*/

	/**
	 * 問診票設問コード
	 */
	@PageScope
	public Integer interviewSheetQuestionCd;

	/**
	 * 設問
	 */
	@PageScope
	public String questionTextForDsp;

	/**
	 * 表示順序（追加用）
	 */
	@Required(target = "doInsert")
	@Length(maximum = 3, target = "doInsert")
	@NumberLength(integralMax = 9, target = "doInsert")
	@PageScope
	public Integer dspOrderForIns;

	/**
	 * 選択肢（追加用）
	 */
	@Required(target = "doInsert")
	@Length(maximum = 50, target = "doInsert")
	@RegularExpression(messageId = "Wapp0008", pattern = "[^｡-ﾟ]*", target = "doInsert")
	@PageScope
	public String choicesTextForIns;

	/**
	 * 表示区分、0:表示、1:非表示（追加用）
	 */
	@Required(target = "doInsert")
	@PageScope
	public String dspKbnForIns;

////一覧/////

	/**
	 * 表示順序（順序:一覧）
	 */
	@Required(target = "doUpdate")
	@Length(maximum = 3, target = "doUpdate")
	@NumberLength(integralMax = 9, target = "doUpdate")
	@PageScope
	public Integer dspOrder;

	/**
	 * 選択肢（項目名:一覧）
	 */
	@Required(target = "doUpdate")
	@Length(maximum = 50, target = "doUpdate")
	@RegularExpression(messageId = "Wapp0008", pattern = "[^｡-ﾟ]*", target = "doUpdate")
	@PageScope
	public String choicesText;

	/**
	 * 表示区分、0:表示、1:非表示（一覧用）
	 */
	@Required(target = "doUpdate")
	@PageScope
	public String dspKbn;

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

	/**
	 * 問診票選択肢リスト
	 */
	@PageScope
	public List<InterviewSheetChoicesDto> interviewSheetChoicesDtoItems;

	/**
	 * 問診票選択肢リストインデックス
	 */
	@PageScope
	public int interviewSheetChoicesDtoIndex;

	/**
	 * ファイル名
	 */
	@PageScope
	public String fileName;

	/**
	 * ファイルタイトル
	 */
	@PageScope
	@Required(target = "doQuestionnaireFileUpLoad")
	@Length(maximum = 30, target = "doQuestionnaireFileUpLoad")
	public String fileTitle;

	/**
	 * アンケートファイル。
	 */
	@PageScope
	@Required(target = "doQuestionnaireFileUpLoad")
	public UploadedFile questionnaireFile;

	/*-----------------------------------------------*/
	/*-画面メンバ									-*/
	/*-----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma090O1";

	/**
	 * 画面ロジック
	 */
	public Hmma090O1Logic hmma090O1Logic;

	/*-----------------------------------------------*/
	/*-メソッド										-*/
	/*-----------------------------------------------*/
	/**
	 * 初期処理
	 * 
	 * @return
	 */
	public Class<?> initialize() throws Exception {
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)) {
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

// // 編集対象の問診票設問リストから問診票選択肢情報を取得する
// if (null != this.interviewSheetQuestionDtoItems && 0 < this.interviewSheetQuestionDtoItems.size()) {
// 	int idx = this.interviewSheetQuestionDtoIndex;
// 	if (0 <= idx) {
// 		// 一覧項目初期値
// 		this.interviewSheetQuestionCd = this.interviewSheetQuestionDtoItems.get(idx)
// 				.getInterviewSheetQuestionCd();
// 		Integer datcnt = this.hmma090O1Logic.getSelectCount(this.getHansokuUserDto().getCompanyCd(),
// 				this.interviewSheetQuestionCd);
// 
// 		if (0 < datcnt) {
// 			this.interviewSheetChoicesDtoItems = this.hmma090O1Logic.getInterviewSheetChoiceDtoList(
// 					this.getHansokuUserDto().getCompanyCd(), this.interviewSheetQuestionCd);
// 		}
// 	}
// }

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

		// 問診票選択肢リストの取得
		// 編集対象の問診票設問リストから問診票選択肢情報を取得する
		if (null != this.interviewSheetQuestionDtoItems && 0 < this.interviewSheetQuestionDtoItems.size()) {
			int idx = this.interviewSheetQuestionDtoIndex;
			this.choicesTextForIns = "";
			this.dspKbnForIns = "0";
			if (0 <= idx) {
				this.questionTextForDsp = this.interviewSheetQuestionDtoItems.get(idx).getQuestionText();

				this.fileName = this.interviewSheetQuestionDtoItems.get(idx).getFileName();
				this.fileTitle = this.interviewSheetQuestionDtoItems.get(idx).getFileTitle();

				// 一覧項目初期値
				this.interviewSheetQuestionCd = this.interviewSheetQuestionDtoItems.get(idx)
						.getInterviewSheetQuestionCd();
				Integer datcnt = this.hmma090O1Logic.getSelectCount(this.getHansokuUserDto().getCompanyCd(),
						this.interviewSheetQuestionCd);

				if (0 < datcnt) {
					this.interviewSheetChoicesDtoItems = this.hmma090O1Logic.getInterviewSheetChoiceDtoList(
							this.getHansokuUserDto().getCompanyCd(), this.interviewSheetQuestionCd);
				} else {
					this.interviewSheetChoicesDtoItems = null;
				}
			} else {
				// データがない場合初期値を設定
				this.questionTextForDsp = null;
			}
		}
	}

	/**
	 * 追加
	 */
	public Class<?> doInsert() {

		// 登録
		if (null != this.interviewSheetQuestionCd) {

			for (InterviewSheetChoicesDto interviewSheetChoicesDto : this.interviewSheetChoicesDtoItems) {

				// データ チェック
				Integer countData = this.hmma090O1Logic.getSelectChoiceUpdateCount(
						interviewSheetChoicesDto.getCompanyCd(), interviewSheetChoicesDto.getInterviewSheetQuestionCd(),
						this.dspOrderForIns);
				if (0 < countData) {
					Object[] args = { "重複した表示順の問診票選択肢情報は追加" };
					throw new SRuntimeException("Wapp1916", args);
				}
			}

			this.hmma090O1Logic.insInterviewSheetChoices(this);

			FacesMessageUtil.addInfoMessage("Iapp1998"); // [問診票選択肢情報を追加しました]
		}

		// 入力領域のクリア
		this.dspOrderForIns = null;
		this.choicesTextForIns = null;
		this.dspOrderForIns = null;

		search();

		return null;
	}

	/**
	 * 更新
	 * 
	 * @return
	 */
	public Class<?> doUpdate() {

		// 同一表示順データ チェック
		List<Integer> dspOrderList = new ArrayList<Integer>();
		for (InterviewSheetChoicesDto iscDto : this.interviewSheetChoicesDtoItems) {
			if (dspOrderList.contains(iscDto.getDspOrder())) {
				Object[] args = { "重複した表示順の問診票設問情報は変更" };
				throw new SRuntimeException("Wapp1916", args);
			}
			dspOrderList.add(iscDto.getDspOrder());
		}

		// 既存問診票設問情報を取得
		List<InterviewSheetChoicesDto> wkInterviewSheetChoicesItems = this.hmma090O1Logic
				.getInterviewSheetChoiceDtoList(this.getHansokuUserDto().getCompanyCd(), this.interviewSheetQuestionCd);

		// 変更されている場合のみ更新
		if (null != wkInterviewSheetChoicesItems) {

			for (InterviewSheetChoicesDto wkInterviewSheetChoicesDto : wkInterviewSheetChoicesItems) {
				for (InterviewSheetChoicesDto interviewSheetChoicesDto : this.interviewSheetChoicesDtoItems) {

					if (wkInterviewSheetChoicesDto.getCompanyCd().equals(interviewSheetChoicesDto.getCompanyCd())
							&& wkInterviewSheetChoicesDto.getInterviewSheetQuestionCd()
									.equals(interviewSheetChoicesDto.getInterviewSheetQuestionCd())
							&& wkInterviewSheetChoicesDto.getInterviewSheetChoicesCd()
									.equals(interviewSheetChoicesDto.getInterviewSheetChoicesCd())
							&& (!wkInterviewSheetChoicesDto.getChoicesText()
									.equals(interviewSheetChoicesDto.getChoicesText())
									|| !wkInterviewSheetChoicesDto.getDspOrder()
											.equals(interviewSheetChoicesDto.getDspOrder())
									|| !wkInterviewSheetChoicesDto.getDspKbn()
											.equals(interviewSheetChoicesDto.getDspKbn()))) {

						// 更新
						this.hmma090O1Logic.updInterviewSheetChoices(interviewSheetChoicesDto,
								this.getHansokuUserDto().getHaUserId());
					}
				}
			}
		}

		FacesMessageUtil.addInfoMessage("Iapp2000"); // [問診票選択肢情報を保存しました]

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
		Integer countData = this.hmma090O1Logic.interviewSheetChoicesDao.selectByChoiceUpdateCount(
				this.interviewSheetChoicesDtoItems.get(this.interviewSheetChoicesDtoIndex).getCompanyCd(),
				this.interviewSheetChoicesDtoItems.get(this.interviewSheetChoicesDtoIndex)
						.getInterviewSheetQuestionCd(),
				this.interviewSheetChoicesDtoItems.get(this.interviewSheetChoicesDtoIndex)
						.getInterviewSheetChoicesCd());

		if (0 >= countData) {
			Object[] args = { "問診票選択肢" };
			throw new SRuntimeException("Wapp1925", args); // [削除できません。問診票選択肢情報が登録されていません。]
		}

		// 削除
		this.hmma090O1Logic.delInterviewSheetChoices(
				this.interviewSheetChoicesDtoItems.get(this.interviewSheetChoicesDtoIndex).getCompanyCd(),
				this.interviewSheetChoicesDtoItems.get(this.interviewSheetChoicesDtoIndex)
						.getInterviewSheetQuestionCd(),
				this.interviewSheetChoicesDtoItems.get(this.interviewSheetChoicesDtoIndex).getInterviewSheetChoicesCd(),
				true, this.getHansokuUserDto().getHaUserId());

		FacesMessageUtil.addInfoMessage("Iapp1999"); // [問診票選択肢情報を削除しました]

		search();

		return null;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority() {

	}

	/**
	 * 設問ファイルのアップロード。
	 * 
	 * @throws IOException
	 * @throws SRuntimeException
	 */
	public Class<?> doQuestionnaireFileUpLoad() throws SRuntimeException, IOException {

		// アップロードファイル拡張子チェック
		if (false == (GrFile.isImageFile(this.questionnaireFile.getName(), false)
				|| GrFile.ispdfFile(this.questionnaireFile.getName()))) {
			Object[] args = { this.questionnaireFile.getName() };
			// Wapp0029=アップロードファイル（{0}）は無効なファイルです。<br/>jpg・gif・png・
			// pdfいずれかの形式のファイルをアップロードして下さい。
			throw new SRuntimeException("Wapp0029", args);
		}

		// 更新前に既存のファイルを削除します。
		if (null != this.fileName) {
			File delFile = new File(getQuestionnaireFileFolderPath(), fileName);
			delFile.delete();
		}

		this.fileName = this.interviewSheetQuestionCd.toString() + "."
				+ GrFile.getExtention(questionnaireFile.getName());

		boolean uplQuestionnaireFile = this.hmma090O1Logic.uploadQuestioneryImageFile(this.questionnaireFile,
				getQuestionnaireFileFolderPath(), this.fileName);
		if (uplQuestionnaireFile) {
			InterviewSheetQuestionDto isq = this.interviewSheetQuestionDtoItems
					.get(this.interviewSheetQuestionDtoIndex);
			isq.setFileName(fileName);
			isq.setFileTitle(fileTitle);
			isq.setUpdUser(this.getHansokuUserDto().getHaUserId());
			// 更新
			this.hmma090O1Logic.updInterviewSheetQuestion(isq);
		}

		return null;
	}

	/**
	 * 設問ファイルの削除。
	 */
	public Class<?> doQuestionnaireFileDelete() throws IOException {

		if (null != this.fileName) {
			File delFile = new File(getQuestionnaireFileFolderPath(), this.fileName);
			delFile.delete();
		}

		InterviewSheetQuestionDto isq = this.interviewSheetQuestionDtoItems.get(this.interviewSheetQuestionDtoIndex);
		isq.setFileName(null);
		isq.setFileTitle(null);
		isq.setUpdUser(this.getHansokuUserDto().getHaUserId());

		// 更新
		this.hmma090O1Logic.updInterviewSheetQuestion(isq);
		search();

		return null;
	}

	/**
	 *  設問ファイルのフォルダーパスを取得します。
	 * 
	 * @return
	 * @throws IOException
	 */
	private String getQuestionnaireFileFolderPath() throws IOException {
		StringBuffer sbFullPath = new StringBuffer();
		sbFullPath.append(this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY));
		sbFullPath.append(File.separator);
		sbFullPath.append(HmConst.COMPANY_FOLDER_NAME);
		sbFullPath.append(File.separator);
		sbFullPath.append(this.getHansokuUserDto().getCompanyCd());
		sbFullPath.append(File.separator);
		sbFullPath.append(HmConst.INTERVIEW_SHEET_FOLDER_NAME);
		sbFullPath.append(File.separator);
		sbFullPath.append(HmConst.QUESTIONERY_FOLDER_NAME);
		sbFullPath.append(File.separator);

		return sbFullPath.toString();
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
	public String getChoiceDelLinkOnclick() {
		return "linkChoiceDelRow('" + this.interviewSheetChoicesDtoIndex + "');";
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * 
	 * @return cssのクラス名
	 */
	public String getSgrowStyleClass() {

		String ret = HmConst.CLASS_CELL_RIGHT;

		// 奇数行
		if ((interviewSheetChoicesDtoIndex + 1) % 2 == 0)
			ret += HmConst.CLASS_TABLE_ALT;

		return ret;
	}

	/**
	 * 空サブミット用のダミー
	 * 
	 * @return
	 */
	public Class<?> doReflesh() {
		return null;
	}

	/**
	 * 質問ファイル Href オンクリック Onclick。
	 * 
	 * @return
	 * @throws IOException
	 */
	public String getUploadedFileHref() throws IOException {
		InterviewSheetQuestionDto isq = this.interviewSheetQuestionDtoItems.get(this.interviewSheetQuestionDtoIndex);
		return this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) + HmConst.COMPANY_FOLDER_NAME + "/"
				+ isq.getCompanyCd() + "/" + HmConst.INTERVIEW_SHEET_FOLDER_NAME + "/" + HmConst.QUESTIONERY_FOLDER_NAME
				+ "/" + isq.fileName + "?newwindow=true";
	}

	/**
	 * Hide if free answer
	 *
	 * @return
	 */
	public String getnonFreeAnswerStyle() {
		String style = "";
		if (interviewSheetQuestionDtoItems.get(interviewSheetQuestionDtoIndex).getQuestionKbn()
				.equals(HmConst.INTERVIEW_ANS_CHOICE_FREE)) {
			style = "display: none;";
		}

		return style;
	}
	/*-----------------------------------------------*/
	/*-画面遷移										-*/
	/*-----------------------------------------------*/

	/**
	 * 戻る処理
	 */
	public Class<?> doHmma090O0() {

		return Hmma090O0Page.class;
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
