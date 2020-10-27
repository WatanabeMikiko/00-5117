/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.EnqQuestionExpDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * アンケート作成（アンケート名の入力）
 * @author ikemoto
 *
 */
public class Hmma013100Page extends Hmma013Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
	/**
	 * アンケート名
	 * ※半角カナ入力不可
	 */
	@SubapplicationScope
	@Required(target="doHmma013101")
	@Length(maximum=200, target="doHmma013101")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doInsert")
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
	
	/**
	 * 一覧からの遷移ならばtrue
	 * 
	 */
	@SubapplicationScope
	public boolean fromListFlg;	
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
		
		this.fromListFlg = false;
		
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
	
	/**
	 * 設問追加画面遷移
	 * @return
	 */
	public Class doHmma013107() {
	
		return Hmma013107Page.class;
	}
	
	/**
	 * レイアウト設定
	 * @return
	 */
	public Class doHmma013108() {

		//一覧画面に遷移
		return Hmma013108Page.class;
	}
	
/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	
	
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
	 * step1と2の矢印画像
	 * @return　
	 */
	public String getstep1to2ImgSrc() {
		
        if (this.pan2Flg) {
        	return "../../../img/hmma/step/step_on_end.gif";
        } else {
        	return "../../../img/hmma/step/step_on_off_.gif";
        }
	}
	/**
	 * step2のパン屑クラス
	 * @return　
	 */
	public String getstep2PanClass() {
		
        if (this.pan2Flg) {
        	return "stepEnd";
        } else {
        	return "stepOff";
        }
	}
	
	/**
	 * step2と3の矢印画像
	 * @return　
	 */
	public String getstep2to3ImgSrc() {
		
        if (this.pan2Flg && this.pan3Flg) {
        	return "../../../img/hmma/step/step_end_end.gif";
        } else if (this.pan2Flg && !this.pan3Flg) {
        	return "../../../img/hmma/step/step_end_off.gif";
        } else {
        	return "../../../img/hmma/step/step_off_off_.gif";
        }
	}
	
	/**
	 * step3のパン屑クラス
	 * @return　
	 */
	public String getstep3PanClass() {
		
        if (this.pan3Flg) {
        	return "stepEnd";
        } else {
        	return "stepOff";
        }
	}
	
	/**
	 * step3と4の矢印画像
	 * @return　
	 */
	public String getstep3to4ImgSrc() {
		
        if (this.pan3Flg && this.pan4Flg) {
        	return "../../../img/hmma/step/step_end_end.gif";
        } else if (this.pan3Flg && !this.pan4Flg) {
        	return "../../../img/hmma/step/step_end_off.gif";
        } else {
        	return "../../../img/hmma/step/step_off_off_.gif";
        }
	}
	/**
	 * step4のパン屑クラス
	 * @return　
	 */
	public String getstep4PanClass() {
		
        if (this.pan4Flg) {
        	return "stepEnd";
        } else {
        	return "stepOff";
        }
	}
	
	/**
	 * step4と5の矢印画像
	 * @return　
	 */
	public String getstep4to5ImgSrc() {
		
        if (this.pan4Flg && this.pan5Flg) {
        	return "../../../img/hmma/step/step_end_end.gif";
        } else if (this.pan4Flg && !this.pan5Flg) {
        	return "../../../img/hmma/step/step_end_off.gif";
        } else {
        	return "../../../img/hmma/step/step_off_off_.gif";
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
