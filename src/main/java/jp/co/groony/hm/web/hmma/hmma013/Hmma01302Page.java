/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.EnqOneqAnsitemDto;
import jp.co.groony.hm.dto.EnqQuestionExpDto;
import jp.co.groony.hm.dto.EnqueteExpDto;
import jp.co.groony.hm.logic.EnqueteLogic;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * アンケート詳細
 * @author T.Anzawa
 *
 */
public class Hmma01302Page extends Hmma013Page{

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
	/**
	 * アンケート番号
	 */
	@SubapplicationScope
	public Integer enqNo;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * アンケート名
	 */
//	@PageScope
	@SubapplicationScope
	public String enqName;
	/**
	 * 公開開始日時
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp enqOpenDatetime;
	/**
	 * 公開終了日時
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp enqCloseDatetime;
	/**
	 * アンケート最終集計日時
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp enqTotalingDatetime;
	/**
	 * 公開ステータス名称
	 */
	@PageScope
	public String enqOpenStsName;
	/**
	 * 集計ステータス名称
	 */
	@PageScope
	public String enqTotalingStatusName;
	/**
	 * 配信ステータス名称
	 */
	@PageScope
	public String senqSendStatusName;
	/**
	 * 備考
	 */
//	@PageScope
	@SubapplicationScope
	public String enqNote;
	/**
	 * [表示用]アンケート設問拡張情報リストIndex
	 */
	@PageScope
	public int enqqIndex;
	/**
	 * [表示用]アンケート設問拡張情報リスト
	 */
	@PageScope
	public List<EnqQuestionExpDto> enqqItems;
	/**
	 * [表示用]アンケート設問拡張情報リスト
	 * 作成画面に渡すための変数
	 */
	@SubapplicationScope
	public List<EnqQuestionExpDto> enqQuestionItems;
	/**
	 * [表示用]アンケート設問拡張情報リスト要素DTO
	 */
	@PageScope
	public EnqQuestionExpDto enqq;
	/**
	 * [表示用]アンケート設問拡張情報リスト項目（設問順序）
	 */
	@PageScope
	public Integer enqqDispOrder;
	/**
	 * [表示用]アンケート設問拡張情報リスト項目（設問テキスト）
	 */
	@PageScope
	public String enqqText;
	/**
	 * [表示用]アンケート設問拡張情報リスト項目（設問区分名称）
	 */
	@PageScope
	public String enqqKbnName;
	/**
	 * [表示用]アンケート回答項目リスト
	 * ※アンケート設問拡張情報リストにネストされているリストです。
	 */
	@PageScope
	public List<EnqOneqAnsitemDto> enqOneAnsItems;
	/**
	 * [表示用]アンケート回答項目リスト要素DTO
	 */
	@PageScope
	public EnqOneqAnsitemDto enqOneAns;
	/**
	 * [表示用]アンケート回答項目リスト項目（回答項目順序）
	 */
	@PageScope
	public Integer aitemDispOrder;
	/**
	 * [表示用]アンケート回答項目リスト項目（回答項目テキスト）
	 */
	@PageScope
	public String aitemText;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 公開期間無期限フラグ
	 */
	@SubapplicationScope
	public boolean enqNoTermLimit;
	/**
	 * 基本設問フラグ（名前）
	 */
//	@PageScope
	@SubapplicationScope
	public boolean nameflg;
	/**
	 * 基本設問フラグ（ニックネーム）
	 */
//	@PageScope
	@SubapplicationScope
	public boolean nickflg;
	/**
	 * 基本設問フラグ（電話番号）
	 */
//	@PageScope
	@SubapplicationScope
	public boolean telflg;
	/**
	 * 基本設問フラグ（年齢）
	 */
//	@PageScope
	@SubapplicationScope
	public boolean ageflg;
	/**
	 * 基本設問フラグ（性別）
	 */
//	@PageScope
	@SubapplicationScope
	public boolean sexflg;
	/**
	 * 基本設問フラグ（職業）
	 */
//	@PageScope
	@SubapplicationScope
	public boolean jobflg;
	/**
	 * 基本設問フラグ（メルアド）
	 */
//	@PageScope
	@SubapplicationScope
	public boolean maddflg;
	/**
	 * 基本設問フラグ（都道府県）
	 */
//	@PageScope
	@SubapplicationScope
	public boolean addcdflg;
	/**
	 * 基本設問フラグ（住所）
	 */
//	@PageScope
	@SubapplicationScope
	public boolean addflg;
	/**
	 * 基本設問フラグ（年収）
	 */
//	@PageScope
	@SubapplicationScope
	public boolean incomeflg;
	/**
	 * 基本設問フラグ（家族構成）
	 */
//	@PageScope
	@SubapplicationScope
	public boolean familyflg;


/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * アンケート情報（更新用）
	 */
	@SubapplicationScope
	public EnqueteExpDto enqueteDto4Upd;
	/**
	 * アンケート設問拡張情報リスト（更新用）
	 */
	@SubapplicationScope
	public List<EnqQuestionExpDto> enqqList4Upd;
	/**
	 * アンケート番号
	 * 「複製して新規作成」時、作成画面(01301)へ渡す
	 */
	@SubapplicationScope
	public Integer enqNoTo01301;
	/**
	 * 複製フラグ
	 * 次画面が編集ならばfalse,複製画面ならばtrue
	 */
	@SubapplicationScope
	public boolean copyFlg;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * アンケート共通ロジック
	 */
	public transient EnqueteLogic enqueteLogic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma013_hmma01302";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//画面入力パラメータチェック
		if(null == this.enqNo){
			throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		}

		//アンケート情報を取得し画面表示項目に設定
		//アンケート情報の取得
		this.enqueteDto4Upd = this.enqueteLogic.selEnqueteExpById(this.getHansokuUserDto().getCompanyCd(), this.enqNo);
		//アンケート設問拡張リストの取得
		this.enqqList4Upd = this.enqueteLogic.selEnqQuestionExpList(this.getHansokuUserDto().getCompanyCd(), this.enqNo);

		//画面情報の初期設定
		this.setInitPageInfo();

		return null;
	}

	/**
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
	 * 画面情報設定
	 */
	private void setInitPageInfo() {

		//画面表示情報
		this.enqName = this.enqueteDto4Upd.getEnqName();
		this.enqNoTermLimit = this.enqueteDto4Upd.isEnqNoTermLimit();
		this.enqOpenDatetime = this.enqueteDto4Upd.getEnqOpenDatetime();
		this.enqCloseDatetime = this.enqueteDto4Upd.getEnqCloseDatetime();
		this.enqTotalingDatetime = this.enqueteDto4Upd.getEnqTotalingDatetime();
		this.enqOpenStsName = this.enqueteDto4Upd.getEnqOpenStsName();
		this.enqTotalingStatusName = this.enqueteDto4Upd.getEnqTotalingStatusName();
		this.senqSendStatusName = this.enqueteDto4Upd.getSenqSendStatusName();
		this.enqNote = this.enqueteDto4Upd.getEnqNote();

		//設問リストのコピー
		this.enqqItems = new ArrayList<EnqQuestionExpDto>();
		for(EnqQuestionExpDto enqqDto : (List<EnqQuestionExpDto>) this.enqqList4Upd){
			this.enqqItems.add(enqqDto.clone(null));
		}

		//画面制御情報
		this.nameflg = this.enqueteDto4Upd.isEnqQnameFlg();
		this.nickflg = this.enqueteDto4Upd.isEnqQnickFlg();
		this.telflg = this.enqueteDto4Upd.isEnqQtelFlg();
		this.ageflg = this.enqueteDto4Upd.isEnqQageFlg();
		this.sexflg = this.enqueteDto4Upd.isEnqQsexFlg();
		this.jobflg = this.enqueteDto4Upd.isEnqQjobFlg();
		this.maddflg = this.enqueteDto4Upd.isEnqQmailFlg();
		this.addcdflg = this.enqueteDto4Upd.isEnqQaddFlg();
		this.addflg = this.enqueteDto4Upd.isEnqQaddressFlg();
		this.incomeflg = this.enqueteDto4Upd.isEnqQincomeFlg();
		this.familyflg = this.enqueteDto4Upd.isEnqQfamilyFlg();

	}

/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/
	/**
	 * 編集画面遷移
	 * @return
	 */
	public Class doHmma01303update() throws IOException {

		if (this.isNotEditable()) {

		//変更不可ならば公開終了日のみ変更可能の画面へ
    		return Hmma013128Page.class;
		} else {

		//編集可能ならば変更画面へ
    		this.copyFlg = false;
    		return Hmma01303Page.class;
		}
	}

	/**
	 * 複製画面遷移
	 * @return
	 */
	public Class doHmma01303copy() {

		this.copyFlg = true;
		return Hmma01303Page.class;
	}

	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties="schEnqName,schEnqOpenDtFrom,schEnqOpenDtTo,schEnqCloseDtFrom,schEnqCloseDtTo,pageNum01300,sortType01300,pageLimit01300")
	public Class doHmma01300() {

		//一覧画面に遷移
		return Hmma01300Page.class;
	}

	/**
	 * 作成画面遷移
	 * @return
	 */
	/*
	public Class doHmma01301() {

		this.enqQuestionItems = this.enqqItems;

		this.enqNoTo01301 = this.enqNo;

		// 作成画面に遷移
		return Hmma01301Page.class;
	}
	*/

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * 編集ボタンのダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	//2010/07/11 ikemoto ウイザード化による権限整理により削除
//	public boolean getDoHmma01303LinkDisabled() throws IOException{
//
//		//権限チェック（アンケート管理）
//		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma01303")){
//			return true;
//		}
//
//		if( null == this.enqueteDto4Upd ) {
//			this.enqueteDto4Upd = this.enqueteLogic.selEnqueteExpById(this.enqNo);
//		}
//
//		//削除フラグチェック
//		if(this.enqueteDto4Upd.isEnqDelflg()){
//			return true;
//		}
//
//		// 20100512 hamada 要望によりいつでも編集可能に変更
///*
//		if(0 <= GrDate.getSysTimestamp().compareTo(this.enqueteDto4Upd.getEnqOpenDatetime())){
//			//現在時刻が公開開始日時を超えている場合は編集不可
//			return true;
//		}
//*/
//
///*
//		if(null != this.enqueteDto4Upd.getSenqSendStatus() &&
//			!HmConst.SENQ_SEND_STS_EXPECTED.equals(this.enqueteDto4Upd.getSenqSendStatus())){
//			//配信データがある場合は、[配信予定]以外であれば編集不可とする。
//			return true;
//		}
//*/
//		return false;
//	}

	/**
	 * 内容を複製して新規作成ボタンのダイナミックプロパティ
	 * @return
	 * @throws IOException
	 */
	//2010/07/11 ikemoto ウイザード化による権限整理により削除
//	public boolean getDoHmma01301LinkDisabled() throws IOException{
//
//		//権限チェック（アンケート管理）
//		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma01301")){
//			return true;
//		}
//
//		return false;
//	}

//	/**
//	 * 公開状態画像のダイナミックプロパティ
//	 * @return
//	 * @throws IOException
//	 */
//	public String getEnqOpenStsImgSrc() throws IOException{
//
//		String ret = this.hmCommonLogic.getImageUrl(HmConst.RERATIVE_PATH) +
//				"/hmma013/enqOpenSts_" + this.enqueteDto4Upd.getEnqOpenSts()  + ".gif";
//
//		return ret;
//	}
//	/**
//	 * 公開状態画像ツールチップのダイナミックプロパティ
//	 * @return
//	 */
//	public String getEnqOpenStsImgAlt(){
//
//		return this.enqueteDto4Upd.getEnqOpenStsName();
//	}
//	/**
//	 * 集計状態画像のダイナミックプロパティ
//	 * @return
//	 * @throws IOException
//	 */
//	public String getEnqTotalingStatusImgSrc() throws IOException{
//
//		String ret = this.hmCommonLogic.getImageUrl(HmConst.RERATIVE_PATH) +
//					"/hmma013/enqTotalingSts_" + this.enqueteDto4Upd.getEnqTotalingStatus() + ".gif";
//		return ret;
//	}
//	/**
//	 * 集計状態画像ツールチップのダイナミックプロパティ
//	 * @return
//	 */
//	public String getEnqTotalingStatusImgAlt(){
//
//		return this.enqueteDto4Upd.getEnqTotalingStatusName();
//	}
//
//	/**
//	 * 配信状態画像のダイナミックプロパティ
//	 * @return
//	 * @throws IOException
//	 */
//	public String getSenqSendStsImgSrc() throws IOException{
//
//		String ret = "";
//		if(!GrStr.isBlank(this.enqueteDto4Upd.getSenqSendStatus())){
//			ret = this.hmCommonLogic.getImageUrl(HmConst.RERATIVE_PATH) +
//					"/hmma013/senqSendSts_" + this.enqueteDto4Upd.getSenqSendStatus() + ".gif";
//		}else{
//			ret = this.hmCommonLogic.getImageUrl(HmConst.RERATIVE_PATH) +
//					"/hmma013/senqSendSts_0.gif";
//		}
//		return ret;
//	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getEnqqrowStyleClass() {
		return (this.enqqIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * 無期限アンケートの場合
	 * @return
	 */
	public boolean isEnqNoTerm() {

		if( false == this.enqNoTermLimit ) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * 期限有りアンケートの場合
	 * @return
	 */
	public boolean isNotEnqNoTerm() {

		if( false == this.enqNoTermLimit ) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 編集可能の可否
	 * @return
	 * @throws IOException
	 */
	public boolean isNotEditable() throws IOException{

		if( null != this.enqueteDto4Upd ) {

			//公開終了ＯＲ回答フォーム権限無しなら作成不可
			if(HmConst.ENQ_OPEN_STS_END.equals(this.enqueteDto4Upd.getEnqOpenSts())){
				return true;
			}

			// 09/09/06 ootsubo
			// ↓一応、配信予定または配信済みの場合は[更新する]ボタンは押下不可とする。
			// （使えたほうが良いというような要望が出たら以下をコメント化。）
			/*
			if( null != this.enqueteDto4Upd.getSenqSubject() ) {
				return true;
			}
			*/
			//2010/07/30 ikemoto 更新できなくなったので配信なしと配信予定は更新できるように変更
			if( null != this.enqueteDto4Upd.getSenqSendStatus()
					&& !HmConst.SENQ_SEND_STS_EXPECTED.equals(this.enqueteDto4Upd.getSenqSendStatus()) ) {
				return true;
			}

			//2010/07/30 ikemoto 回答が登録されている場合も更新不可
			if (enqueteLogic.isReplyEnq(this.getHansokuUserDto().getCompanyCd(), this.enqNo)) {
				return true;
			}

		}

		return false;
	}

/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/
	/**
	 * 必須回答かどうか
	 * @return
	 */
	public boolean isEnqqRequiredFlg(){

		return this.enqqItems.get(this.enqqIndex).isEnqqRequiredFlg();
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}


}
