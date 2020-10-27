/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.EnqQuestionExpDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * アンケート作成（設問一覧）
 * @author ikemoto
 *
 */
public class Hmma013107Page extends Hmma013Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
	/**
	 * アンケート名
	 * ※半角カナ入力不可
	 */
	@SubapplicationScope
	public String enqName;
	/**
	 * 公開開始日(yyyy/MM/dd)
	 */
	@SubapplicationScope
	public Timestamp enqOpenDate;
	/**
	 * 公開開始時間(HH:mm)
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy-MM-dd HH:mm")
	public Timestamp enqOpenTime;
	
	/**
	 * 公開開始時間(時)
	 */
	@SubapplicationScope
	public String enqOpenTimeHour;
	
	/**
	 * 公開開始時間(分)
	 */
	@SubapplicationScope
	public String enqOpenTimeMin;
	
	/**
	 * 公開終了日(yyyy/MM/dd)
	 */
	@SubapplicationScope
	public Timestamp enqCloseDate;
	/**
	 * 公開終了時間(HH:mm)
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy-MM-dd HH:mm")
	public Timestamp enqCloseTime;
	
	/**
	 * 公開開始時間(時)
	 */
	@SubapplicationScope
	public String enqCloseTimeHour;
	
	/**
	 * 公開開始時間(分)
	 */
	@SubapplicationScope
	public String enqCloseTimeMin;
	
	/**
	 * 公開期間無期限フラグ
	 */
	@SubapplicationScope
	public boolean enqNoTermLimit;
	/**
	 * 備考
	 */
	@SubapplicationScope
	public String enqNote;

	/**
	 * 基本設問フラグ（名前）
	 */
	@SubapplicationScope
	public Boolean nameflg;
	/**
	 * 基本設問フラグ（ニックネーム）
	 */
	@SubapplicationScope
	public Boolean nickflg;
	/**
	 * 基本設問フラグ（電話番号）
	 */
	@SubapplicationScope
	public Boolean telflg;
	/**
	 * 基本設問フラグ（年齢）
	 */
	@SubapplicationScope
	public Boolean ageflg;
	/**
	 * 基本設問フラグ（性別）
	 */
	@SubapplicationScope
	public Boolean sexflg;
	/**
	 * 基本設問フラグ（職業）
	 */
	@SubapplicationScope
	public Boolean jobflg;
	/**
	 * 基本設問フラグ（メルアド）
	 */
	@SubapplicationScope
	public Boolean maddflg;
	/**
	 * 基本設問フラグ（都道府県）
	 */
	@SubapplicationScope
	public Boolean addcdflg;
	/**
	 * 基本設問フラグ（住所）
	 */
	@SubapplicationScope
	public Boolean addflg;
	/**
	 * 基本設問フラグ（年収）
	 */
	@SubapplicationScope
	public Boolean incomeflg;
	/**
	 * 基本設問フラグ（家族構成）
	 */
	@SubapplicationScope
	public Boolean familyflg;

	/**
	 * 設問区分
	 */
	@Required
	@SubapplicationScope
	public String enqqKbn;
	/**
	 * 設問区分リスト（プルダウン用）
	 */
	@PageScope
	public List<FormListDto> enqqKbnItems;
	/**
	 * 設問区分リストのindex（プルダウン用）
	 */
	@PageScope
	public int enqqKbnIndex;
	
	/**
	 * 設問一覧のIndex
	 */
	@SubapplicationScope
	public int enqQuestionIndex;
	/**
	 * 設問一覧
	 */
	@SubapplicationScope
	public List<EnqQuestionExpDto> enqQuestionItems;
	/**
	 * 設問一覧の項目（順序）
	 */
	@Required(target="doHmma013108,doHmma013104")
	@NumberLength(integralMax=9, target="doHmma013108,doHmma013104")
	@SubapplicationScope
	public Integer enqqDispOrder;
	/**
	 * 設問一覧の項目（設問テキスト）
	 */
	@Required(target="doHmma013108,doHmma013104")
	@Length(maximum=400, target="doHmma013108,doHmma013104")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doHmma013108,doHmma013104")
	@SubapplicationScope
	public String enqqText;
	/**
	 * 設問一覧の項目（必須フラグ）
	 */
	@SubapplicationScope
	public boolean enqqRequiredFlg;
	
	/**
	 * 変更後の設問種類
	 */
	@PageScope
	public String selEnqqKbn;
	
	/**
	 * アンケート公開タイプ
	 */
	@SubapplicationScope
	public String enqOpenType;
	
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/	
	
	/**
	 * 設問一覧の項目（設問区分名称）
	 */
	@SubapplicationScope
	public String enqqKbnName;
	
	/**
	 * 質問表示順序リスト
	 */
	@PageScope
	public List<FormListDto> enqqDispOrderItems;
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/	
	/**
	 * サブウインドウの戻り先
	 */
	@SubapplicationScope
	public String windowRetPage = "hmma_hmma013_hmma01301";
	
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/	

	/**
	 * 「2. 公開期間の入力」のリンクを有効にするか否か
	 */
	@PageScope
	public boolean pan2Flg = false;
	/**
	 * 「3. 基本設問の選択」のリンクを有効にするか否か
	 */
	@PageScope
	public boolean pan3Flg = false;
	/**
	 * 「4. 設問の追加」のリンクを有効にするか否か
	 */
	@PageScope
	public boolean pan4Flg = false;
	/**
	 * 「5. レイアウトの設定」のリンクを有効にするか否か
	 */
	@PageScope
	public boolean pan5Flg = false;
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	/**
	 * 画面ロジック
	 */
	public transient Hmma01301Logic hmma01301Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma013_hmma01301";
	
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

		return null;
	}

	/**
	 * @return
	 * @throws IOException 
	 */
	public Class prerender() throws IOException {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		//レイアウト情報設定
		this.setInfoForLayout();

        //前画面での情報が入力されていればリンクを有効にする
    	//「2. 公開期間の入力」のリンクを有効にするか否か
        if (!GrStr.isBlank(this.enqName)
        		&& this.enqOpenDate != null && this.enqOpenTime != null
        		&& ((this.enqCloseDate != null && this.enqCloseDate != null) || this.enqNoTermLimit))  {
        	this.pan2Flg = true;
        } else {
        	this.pan2Flg = false;
        }
        
    	//「3. 基本設問の選択」のリンクを有効にするか否か
        if (this.pan2Flg && this.enqOpenDate != null && this.enqOpenTime != null 
        	&& this.nameflg != null && this.nickflg != null && this.telflg != null && this.ageflg != null 
        	&& this.sexflg != null && this.jobflg != null && this.maddflg != null && this.addcdflg != null 
        	&& this.addflg != null && this.incomeflg != null && this.familyflg != null
        ) {
        	this.pan3Flg = true;
        } else {
        	this.pan3Flg = false;
        }
    	//「4. 設問の追加」のリンクを有効にするか否か
        if (this.pan3Flg && this.enqQuestionItems != null && this.enqQuestionItems.size() > 0) {
        	this.pan4Flg = true;
        } else {
        	this.pan4Flg = false;
        }
    	//「5. レイアウトの設定」のリンクを有効にするか否か
        if (this.pan4Flg && !GrStr.isBlank(this.enqOpenType)) {
        	this.pan5Flg = true;
        } else {
        	this.pan5Flg = false;
        }
        
		//設問区分リストの取得
		this.enqqKbnItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_ENQQ_QKBN);
		//質問表示順序リストの取得
		this.enqqDispOrderItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_ENQ_QES_DISP_ORDER_COLUMN);
		
		return null;
	}

	/**
	 * 質問削除
	 * @return
	 */
	public Class doDelQuestion() {

		this.enqQuestionItems.remove(this.enqQuestionIndex);
		enqQuestionIndex-=1;
		
		if(this.enqQuestionItems == null || this.enqQuestionItems.size() == 0 ){
			this.enqOpenType = "";
		}
		return null;
	}

/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/
	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="schEnqName,schEnqOpenDtFrom,schEnqOpenDtTo,schEnqCloseDtFrom,schEnqCloseDtTo,pageNum01300,sortType01300,pageLimit01300")
	public Class doHmma01300() {

		//一覧画面に遷移
		return Hmma01300Page.class;
	}
	
	/**
	 * 次へ
	 * @return
	 */
	public Class doHmma013108() {
		
		//設問が一つ以上無ければエラー
		if (this.enqQuestionItems == null || this.enqQuestionItems.size() == 0) {
			FacesMessageUtil.addInfoMessage("Wapp1131");
			return null;
		}
		//回答が設定されていないフリー以外の設問があればエラー
        for(EnqQuestionExpDto questDto : (List<EnqQuestionExpDto>) this.enqQuestionItems){
        	if (!HmConst.ENQQ_QKBN_FREE.equals(questDto.getEnqqKbn())) {
        		if (questDto.getEnqOneAnsItems() == null || questDto.getEnqOneAnsItems().size() == 0) {
        			
            		List<Object> olist = new ArrayList<Object>();
            		olist.add(questDto.getEnqqText());
            		FacesMessageUtil.addInfoMessage("Wapp113b", olist.toArray());
        			return null;
        		}
        	}
        }
		
		//一覧画面に遷移
		return Hmma013108Page.class;
	}
	
	/**
	 * 回答設定画面への遷移
	 * @return
	 */
	public Class doHmma013106() {

		return Hmma013106Page.class;
	}
	
	/**
	 * 回答追加画面への遷移
	 * @return
	 */
	public Class doHmma013107() {

		return Hmma013107Page.class;
	}
	
	/**
	 * 設問追加画面への遷移
	 * @return
	 */
	public Class doHmma013104() {
		
		//回答項目数チェック
		Integer limitCnt = this.hmma01301Logic.hmCommonLogic.getIntegerParam(null, null, "hmma013.qitem.limitcnt");
		if(null != this.enqQuestionItems && limitCnt.intValue() == this.enqQuestionItems.size()){
			FacesMessageUtil.addInfoMessage("Eapp0029");
			return null;
		}
		
		//設問テキストをクリアする
		this.enqqText = "";
		
		return Hmma013104Page.class;
	}
	
	/**
	 * 設問種類の変更（択一）
	 * @return
	 */
	public Class doUpdateSimpleEnqqKbn() {
		
		this.selEnqqKbn = HmConst.ENQQ_QKBN_ONE;
		return this.doUpdateEnqqKbn();
	}
	/**
	 * 設問種類の変更（複数）
	 * @return
	 */
	public Class doUpdateMultiEnqqKbn() {
		
		this.selEnqqKbn = HmConst.ENQQ_QKBN_MULTI;
		return this.doUpdateEnqqKbn();
	}
	/**
	 * 設問種類の変更（フリー）
	 * @return
	 */
	public Class doUpdateFreeEnqqKbn() {
		
		this.selEnqqKbn = HmConst.ENQQ_QKBN_FREE;
		return this.doUpdateEnqqKbn();
	}
		
	/**
	 * 設問種類の変更
	 * @return
	 */
	public Class doUpdateEnqqKbn() {
		EnqQuestionExpDto enqqDto = this.enqQuestionItems.get(this.enqQuestionIndex);
		enqqDto.setEnqqKbn(this.selEnqqKbn);
		
		//フリー回答ならば回答を削除してこの画面を表示
		if (HmConst.ENQQ_QKBN_FREE.equals(this.selEnqqKbn)) {
			//tmpも合わせて変更
			enqqDto.setEnqqKbnTmp(this.selEnqqKbn);
			enqqDto.setEnqOneAnsItems(null);
			return null;
		} else {
		//フリー以外ならば回答入力画面へ遷移
			return Hmma013106Page.class;
		}
	}
	
	/**
	 * 戻る
	 * @return
	 */
	public Class doHmma013105() {
		
		if(this.enqQuestionItems != null && this.enqQuestionItems.size() >=1 ){
			
			
			EnqQuestionExpDto enqqDto = this.enqQuestionItems.get(this.enqQuestionIndex);
			enqqDto.setEnqqText(this.enqqText);
			//フリー回答
			if (HmConst.ENQQ_QKBN_FREE.equals(this.enqqKbn)) {
				
				return Hmma013105Page.class;
				//択一回答、複数選択
			} else {
				
				return Hmma013106Page.class;
			}
		}else{
			// 20110211 shimajiri
			// 設問がない時「設問の追加 - 形式選択」に移動
			return Hmma013104Page.class;
		}
		
	}
	
	/**
	 * アンケート名入力画面遷移
	 * @return
	 */
	public Class doHmma013100() {
	
		return Hmma013100Page.class;
	}
	
	/**
	 * 公開期間入力画面遷移
	 * @return
	 */
	public Class doHmma013101() {
	
		return Hmma013101Page.class;
	}
	
	/**
	 * 基本設問選択画面遷移
	 * @return
	 */
	public Class doHmma013103() {
	
		//開始時間の生成
		if (!GrStr.isBlank(this.enqOpenTimeHour) && !GrStr.isBlank(this.enqOpenTimeMin)) {
			this.enqOpenTime = GrDate.strToTimestamp("1970-01-01 " + this.enqOpenTimeHour + ":" + this.enqOpenTimeMin + ":00", "yyyy-MM-dd HH:mm:ss");
		}
		//終了時間の生成
		if (!GrStr.isBlank(this.enqCloseTimeHour) && !GrStr.isBlank(this.enqCloseTimeMin)) {
			this.enqCloseTime = GrDate.strToTimestamp("1970-01-01 " + this.enqCloseTimeHour + ":" + this.enqCloseTimeMin + ":00", "yyyy-MM-dd HH:mm:ss");
		}

		//公開開始・終了日付の相関チェック
		this.hmma01301Logic.chkEnqOpenCloseTime(
				GrDate.combineDateTime(this.enqOpenDate, this.enqOpenTime, "SECOND"),
				GrDate.combineDateTime(this.enqCloseDate, this.enqCloseTime, "SECOND"),
				this.enqNoTermLimit);
		
		return Hmma013103Page.class;
	}
	
/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getEnqqrowStyleClass() {
		return (this.enqQuestionIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}
	
	/**
	 * 種類変更ボタンのオンクリックイベント
	 * @return
	 */
	public String getdoUpdateEnqqKbnLinkOnclick() {
		
		return 	"linkSubmit('includeChildBody:hmma01307Form:enqQuestionItems:" + this.enqQuestionIndex + ":doUpdateEnqqKbn');";
		
	}
	
	
	/**
	 * 編集ボタンのオンクリックイベント（択一）
	 * @return
	 */
	public String getdoHmma013106LinkOneOnclick() {
		
		return 	"linkSubmit('includeChildBody:hmma01307Form:enqQuestionItems:" + this.enqQuestionIndex + ":doHmma013106');";
		
	}
	
	/**
	 * 編集ボタンのオンクリックイベント（複数）
	 * @return
	 */
	public String getdoHmma013106LinkMultiOnclick() {
		
		return 	"linkSubmit('includeChildBody:hmma01307Form:enqQuestionItems:" + this.enqQuestionIndex + ":doHmma013106');";
		
	}
	
	/**
	 * 削除ボタンのオンクリックイベント
	 * @return
	 */
	public String getdoDelQuestionLinkOnclick() {
		
		return 	"linkSubmit('includeChildBody:hmma01307Form:enqQuestionItems:" + this.enqQuestionIndex + ":doDelQuestion');";
		
	}
	
/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/		
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMA_LAYOUT_HTML;
	}
	
	/**
	 * 択一回答かどうか
	 */
	public String getdispOneQuestionStyle(){
		
		if( null == this.enqQuestionItems || 0 == this.enqQuestionItems.size() ) { 
			return "display:none;";
		}
		
		if(HmConst.ENQQ_QKBN_ONE.equals(this.enqQuestionItems.get(this.enqQuestionIndex).getEnqqKbn())){
			return "display:inline;";
		}else{
			return "display:none;";
		}
	}

	/**
	 * フリー回答かどうか
	 */
	public String getdispFreeQuestionStyle(){
		
		if( null == this.enqQuestionItems || 0 == this.enqQuestionItems.size() ) { 
			return "display:none;";
		}
		
		if(HmConst.ENQQ_QKBN_FREE.equals(this.enqQuestionItems.get(this.enqQuestionIndex).getEnqqKbn())){
			return "display:inline;";
		}else{
			return "display:none;";
		}
	}
	
	/**
	 * 複数選択回答かどうか
	 */
	public String getdispMultiQuestionStyle(){
		
		if( null == this.enqQuestionItems || 0 == this.enqQuestionItems.size() ) { 
			return "display:none;";
		}
		
		if(HmConst.ENQQ_QKBN_MULTI.equals(this.enqQuestionItems.get(this.enqQuestionIndex).getEnqqKbn())){
			return "display:inline;";
		}else{
			return "display:none;";
		}
	}
	
	/**
	 * step4と5の矢印画像
	 * @return　
	 */
	public String getstep4to5ImgSrc() {
		
        if (this.pan4Flg && this.pan5Flg) {
        	return "../../../img/hmma/step/step_on_end.gif";
        } else if (this.pan4Flg && !this.pan5Flg) {
        	return "../../../img/hmma/step/step_on_off.gif";
        } else {
        	return "../../../img/hmma/step/step_on_off_.gif";
        }
	}
	
	/**
	 * step5のパン屑クラス
	 * @return　
	 */
	public String getstep5PanClass() {
		
        if (this.pan5Flg) {
        	return "stepEnd";
        } else {
        	return "stepOff";
        }
	}
	
}
