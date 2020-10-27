/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.EnqOneqAnsitemDto;
import jp.co.groony.hm.dto.EnqQuestionExpDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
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
 * アンケート－択一回答項目設定ウインドウ（インライン） ページ
 * @author T.Anzawa
 *
 */
public class Hmma013106Page extends Hmma013Page {

/*----------------------------------------------*/
/* 親画面との連携項目							*/
/*----------------------------------------------*/	
	/**
	 * 設問リストのIndex　（親画面からもらうだけ）
	 */
	@PageScope
	public int enqQuestionIndex;
	/**
	 * 設問リスト
	 */
	@SubapplicationScope
	public List<EnqQuestionExpDto> enqQuestionItems;
	
	/**
	 * サブウインドウの戻り先
	 */
	@SubapplicationScope
	public String windowRetPage;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/	

	/**
	 * 設問テキスト
	 */
	@PageScope
	public String enqqText;
	/**
	 * 設問種類
	 */
	@PageScope
	public String enqqKbnName;
	
	/**
	 * 回答表示順序リスト
	 */
	@PageScope
	public List<FormListDto> aitemDispOrderItems;
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
	/**
	 * 回答項目リスト
	 */
	@PageScope
	public List<EnqOneqAnsitemDto> tmpEnqOneAnsItems;
	/**
	 * 回答項目リストIndex
	 */
	@PageScope
	public int tmpEnqOneAnsIndex;
	/**
	 * 回答項目リスト項目（順序）
	 */
	@Required(target="doHmma013107,doHmma013100,doHmma013101,doHmma013103,doHmma013104,doHmma013108")
	@NumberLength(integralMax=9, target="doHmma013107,doHmma013100,doHmma013101,doHmma013103,doHmma013104,doHmma013108")
	@PageScope
	public Integer aitemDispOrder;
	/**
	 * 回答項目リスト項目（回答項目テキスト）
	 */
	@Required(target="doHmma013107,doHmma013100,doHmma013101,doHmma013103,doHmma013104,doHmma013108")
	@Length(maximum=400, target="doHmma013107,doHmma013100,doHmma013101,doHmma013103,doHmma013104,doHmma013108")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doHmma013107,doHmma013100,doHmma013101,doHmma013103,doHmma013104,doHmma013108")
	@PageScope
	public String aitemText;
	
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
	 * 遷移元画面（この画面でsubmitするとthis.previousViewIdが自画面になってしまうため）
	 */
	@PageScope
	public String prePreviousViewId;
	
	
	
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/	
	/**
	 * 公開期間無期限フラグ
	 */
	@SubapplicationScope
	public boolean enqNoTermLimit;
	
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
	public String enqOpenTimeHour;
	
	/**
	 * 公開開始時間(分)
	 */
	@SubapplicationScope
	public String enqOpenTimeMin;
	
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
	@SubapplicationScope
	public String enqqKbn;
	/**
	 * アンケート番号
	 */
	@SubapplicationScope
	public Integer enqNo;
	
	/**
	 * アンケート公開タイプ
	 */
	@SubapplicationScope
	public String enqOpenType;
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	
	/**
	 * 画面ロジック
	 */
	public transient Hmma01301Logic hmma01301Logic;
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() {
		
		//遷移元画面の保持
		this.prePreviousViewId = this.previousViewId;
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		if(this.enqQuestionItems != null && null != this.enqQuestionItems.get(this.enqQuestionIndex).getEnqOneAnsItems() &&
			0 != this.enqQuestionItems.get(this.enqQuestionIndex).getEnqOneAnsItems().size() ){
			//現在設定されている回答項目リストをテンポラリ回答項目リストにコピー
			this.tmpEnqOneAnsItems = new ArrayList<EnqOneqAnsitemDto>();
			List<EnqOneqAnsitemDto> ansItems = new ArrayList<EnqOneqAnsitemDto>(this.enqQuestionItems.get(this.enqQuestionIndex).getEnqOneAnsItems());
            for(EnqOneqAnsitemDto ansDto : (List<EnqOneqAnsitemDto>) ansItems){
            	EnqOneqAnsitemDto ansCloneDto = ansDto.clone();
				this.tmpEnqOneAnsItems.add(ansCloneDto);
			}
			
		}else{
			//テンポラリ回答項目リストを作成（デフォルト2件）
			this.tmpEnqOneAnsItems = new ArrayList<EnqOneqAnsitemDto>();
			EnqOneqAnsitemDto enqoaDto = new EnqOneqAnsitemDto();
			enqoaDto.setAitemDispOrder(1);
			this.tmpEnqOneAnsItems.add(enqoaDto);
			
			enqoaDto = new EnqOneqAnsitemDto();
			enqoaDto.setAitemDispOrder(2);
			this.tmpEnqOneAnsItems.add(enqoaDto);
		}
		
		//設問種類
		this.enqqKbnName = this.hmma01301Logic.hmCommonLogic.getItemName(HmConst.HCD_ENQQ_QKBN, this.enqQuestionItems.get(this.enqQuestionIndex).getEnqqKbn());
		//設問内容
		this.enqqText = this.enqQuestionItems.get(this.enqQuestionIndex).getEnqqText();
		//回答表示順序リストの取得
		this.aitemDispOrderItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_ENQ_ANS_DISP_ORDER_COLUMN);
		
		return null;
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

	/**
	 * 削除ボタン処理
	 * @return
	 */
	public Class doDelete() {
		
		//テンポラリ回答項目リストから削除
		this.tmpEnqOneAnsItems.remove(this.tmpEnqOneAnsIndex);
		
		return null;
	}

	/**
	 * 追加ボタン
	 * @return
	 */
	public Class doAdd() {
		
		//回答項目数チェック
		Integer limitCnt = this.hmma01301Logic.hmCommonLogic.getIntegerParam(null, null, "hmma013.aitem.limitcnt");
		if(null != this.tmpEnqOneAnsItems && limitCnt.intValue() == this.tmpEnqOneAnsItems.size()){
			FacesMessageUtil.addInfoMessage("Eapp0029");
			return null;
		}
		
		EnqOneqAnsitemDto enqoaDto = new EnqOneqAnsitemDto();
		enqoaDto.setAitemDispOrder(this.tmpEnqOneAnsItems.size() + 1);

		//テンポラリ回答項目リストに追加
		this.tmpEnqOneAnsItems.add(enqoaDto);
		
		return null;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getEnqoarowStyleClass() {
		return (this.tmpEnqOneAnsIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}
	
	/**
	 * 削除ボタンのオンクリックイベント
	 * @return
	 */
	public String getdoDeleteLinkOnclick() {
		
		return 	"linkSubmit('includeChildBody:hmma013106Form:tmpEnqOneAnsItems:" + this.tmpEnqOneAnsIndex + ":doDelete');";
		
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
	 * 設問の入力へ戻る
	 * @return
	 */
	public Class doHmma013105() {
		
		//設問入力からの遷移
		if( GrFile.getFnameFromUrl( this.prePreviousViewId ).equals( "hmma013105.html" ) ){
			
			return Hmma013105Page.class;
			
		//一覧からの遷移
		} else {
			//設問種類を元に戻す
			String enqqKbnTmp = this.enqQuestionItems.get(this.enqQuestionIndex).getEnqqKbnTmp();
			this.enqQuestionItems.get(this.enqQuestionIndex).setEnqqKbn(enqqKbnTmp);
			
			return Hmma013107Page.class;
			
		}
		
	}
	
	/**
	 * 次へ
	 * @return
	 */
	public Class doHmma013107() {
		
		//回答項目数チェック
		if(null == this.tmpEnqOneAnsItems || 1 >= this.tmpEnqOneAnsItems.size()){
			FacesMessageUtil.addInfoMessage("Eapp1131");
			return null;
		}
		
		//該当設問リストの回答項目リストにテンポラリ回答項目リストを設定
		this.enqQuestionItems.get(this.enqQuestionIndex).setEnqOneAnsItems(new ArrayList<EnqOneqAnsitemDto>(this.tmpEnqOneAnsItems));
		
		//return this.windowRetPage;
		return Hmma013107Page.class;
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
	 * 設問区分入力画面遷移
	 * @return
	 */
	public Class doHmma013104() {
	
		return Hmma013104Page.class;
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
