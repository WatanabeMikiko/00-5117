/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.EnqQuestionDto;
import jp.co.groony.hm.dto.EnqueteDto;
import jp.co.groony.hm.dto.ReplyAnswerDto;
import jp.co.groony.hm.dto.ReplyEnqueteDto;
import jp.co.groony.hm.logic.EnqueteLogic;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;


/**
 * アンケート回答参照ウインドウ
 * @author T.Anzawa
 *
 */
public class Hmma01354Page extends Hmma013Page {

/*----------------------------------------------*/
/* 親画面からの入力項目							*/
/*----------------------------------------------*/
	/**
	 * 返答番号
	 */
	@SubapplicationScope
	public Integer replyNo;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 氏名
	 */
	@PageScope
	public String repName;
	/**
	 * ニックネーム
	 */
	@PageScope
	public String repNick;
	/**
	 * 電話番号
	 */
	@PageScope
	public String repTel;
	/**
	 * 性別（名称）
	 */
	@PageScope
	public String repSexName;
	/**
	 * 職種（名称）
	 */
	@PageScope
	public String repJobName;
	/**
	 * メールアドレス
	 */
	@PageScope
	public String repMail;
	/**
	 * 都道府県（名称）
	 */
	@PageScope
	public String repAddCdName;
	/**
	 * 住所
	 */
	@PageScope
	public String repAddress;
	/**
	 * 年収（名称）
	 */
	@PageScope
	public String repNensyuName;
	/**
	 * 家族構成（名称）
	 */
	@PageScope
	public String repFamilyName;
	/**
	 * 年代（名称）
	 */
	@PageScope
	public String repAgeName;

	/**
	 * 回答者への備考
	 */
	@PageScope
	@Length(maximum=2000, target="doUpdate")
	public String repNote;

	/**
	 * アンケート質問リスト
	 */
	@PageScope
	public List<EnqQuestionDto> enqqItems;
	/**
	 * アンケート質問リストindex
	 */
	@PageScope
	public int enqqIndex;
	/**
	 * アンケート質問タイトル
	 */
	@PageScope
	public String enqqText;
	/**
	 * 質問ごと備考
	 */
	@PageScope
	@Length(maximum=2000, target="doUpdate")
	public String ranNote;

	// 以下、全てenqqItems(EnqQuestionDto)にネストされた項目
	/**
	 * 回答リスト
	 */
	@PageScope
	public List<ReplyAnswerDto> replyAnswerItems;

	/**
	 * 回答リストindex
	 */
	@PageScope
	public int replyAnswerIndex;
	/**
	 * 回答リスト項目（択一回答項目テキスト）
	 */
	@PageScope
	public String repAitemText;
	/**
	 * 回答リスト項目（フリー回答テキスト）
	 */
	@PageScope
	public String repFreeqAns;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * アンケート番号
	 */
	@SubapplicationScope
	public Integer enqNo4Param;
	/**
	 * １ページのデータ表示件数【検索キー】
	 */
	@SubapplicationScope
	public String pageLimit01330;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 基本項目フラグ（氏名）
	 */
	@PageScope
	public boolean nameflg;
	/**
	 * 基本項目フラグ（ニックネーム）
	 */
	@PageScope
	public boolean nickflg;
	/**
	 * 基本項目フラグ（電話番号）
	 */
	@PageScope
	public boolean telflg;
	/**
	 * 基本項目フラグ（年代）
	 */
	@PageScope
	public boolean geneflg;
	/**
	 * 基本項目フラグ（性別）
	 */
	@PageScope
	public boolean sexflg;
	/**
	 * 基本項目フラグ（職業）
	 */
	@PageScope
	public boolean jobflg;
	/**
	 * 基本項目フラグ（メールアドレス）
	 */
	@PageScope
	public boolean maddflg;
	/**
	 * 基本項目フラグ（都道府県）
	 */
	@PageScope
	public boolean addcdflg;
	/**
	 * 基本項目フラグ（住所）
	 */
	@PageScope
	public boolean addflg;
	/**
	 * 基本項目フラグ（収入）
	 */
	@PageScope
	public boolean incomeflg;
	/**
	 * 基本項目フラグ（家族構成）
	 */
	@PageScope
	public boolean familyflg;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * アンケート共通ロジック
	 */
	public transient EnqueteLogic enqueteLogic;

	public transient Hmma01354Logic hmma01354Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		ReplyEnqueteDto reDto = this.enqueteLogic.selReplyEnqueteById(this.getHansokuUserDto().getCompanyCd(), this.replyNo);
		if(null == reDto){
			return null;
		}

		//画面情報の設定
		this.repName = reDto.getRepName();
		this.repNick = reDto.getRepNick();
		this.repTel = reDto.getRepTel();
		this.repSexName = reDto.getRepSexName();
		this.repJobName = reDto.getRepJobName();
		this.repMail = reDto.getRepMail();
		this.repAddCdName = reDto.getRepAddCdName();
		this.repAddress = reDto.getRepAddress();
		this.repNensyuName = reDto.getRepNensyuName();
		this.repFamilyName = reDto.getRepFamilyName();
		this.repAgeName = reDto.getRepAgeName();
		this.repNote = reDto.getRepNote();

		//基本設問フラグの設定
		EnqueteDto enqDto = this.enqueteLogic.selEnqueteById(this.getHansokuUserDto().getCompanyCd(), reDto.getEnqNo());
		this.nameflg = enqDto.isEnqQnameFlg();
		this.nickflg = enqDto.isEnqQnickFlg();
		this.telflg = enqDto.isEnqQtelFlg();
		this.geneflg = enqDto.isEnqQageFlg();
		this.sexflg = enqDto.isEnqQsexFlg();
		this.jobflg = enqDto.isEnqQjobFlg();
		this.maddflg = enqDto.isEnqQmailFlg();
		this.addcdflg = enqDto.isEnqQaddFlg();
		this.addflg = enqDto.isEnqQaddressFlg();
		this.incomeflg = enqDto.isEnqQincomeFlg();
		this.familyflg = enqDto.isEnqQfamilyFlg();


		//回答内容を取得
		this.enqqItems = this.enqueteLogic.selReplyAnswer(this.getHansokuUserDto().getCompanyCd(), reDto.getEnqNo(), this.replyNo);

		return null;
	}

	/**
	 * 備考の更新
	 * @return
	 */
	public Class doUpdate() {

		//備考の更新
    	this.hmma01354Logic.doUpdateNote( this.getHansokuUserDto().getCompanyCd(), this.enqNo4Param, this.replyNo,
    			this.enqqItems, this.repNote, this.getHansokuUserDto().getHaUserId());

		return Hmma01330Page.class;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * 択一回答設問かどうか判定
	 * @return　
	 */
	public boolean isqkbnOne() {

		if(HmConst.ENQQ_QKBN_ONE.equals(this.enqqItems.get( this.enqqIndex ).getReplyAnswerItems().get(this.replyAnswerIndex).getEnqqKbn())){
			return true;
		}else{
			return false;
		}
	}
	/**
	 * フリー回答設問かどうか判定
	 * @return　
	 */
	public boolean isqkbnFree() {

		if(HmConst.ENQQ_QKBN_FREE.equals(this.enqqItems.get( this.enqqIndex ).getReplyAnswerItems().get(this.replyAnswerIndex).getEnqqKbn())){
			return true;
		}else{
			return false;
		}
	}
	/**
	 * 複数選択回答かどうか
	 */
	public boolean isMultiQuestion(){

		if(HmConst.ENQQ_QKBN_MULTI.equals(this.enqqItems.get( this.enqqIndex ).getReplyAnswerItems().get(this.replyAnswerIndex).getEnqqKbn())){
			return true;
		}else{
			return false;
		}
	}
	/**
	 * 戻る
	 * @return
	 */
	public Class doBackPage() {

		return Hmma01330Page.class;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 画面上部メッセージの表示・非表示
	 * @return
	 */
	public String getMessageDispStyle() {

		if( FacesMessageUtil.hasMessages() ) {
			return "display:inline;";
		} else {
			return "display:none;";
		}

	}

}
