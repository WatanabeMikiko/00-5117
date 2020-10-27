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

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;


/**
 * アンケート－複数選択回答項目設定ウインドウ（インライン） ページ
 * @author T.Anzawa - ootsubo
 *
 */
public class Hmma01363Page extends Hmma013Page {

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
	@Required(target="doDecide")
	@NumberLength(integralMax=9, target="doDecide")
	@PageScope
	public Integer aitemDispOrder;
	/**
	 * 回答項目リスト項目（回答項目テキスト）
	 */
	@Required(target="doDecide")
	@Length(maximum=400, target="doDecide")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doDecide")
	@PageScope
	public String aitemText;
	
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/	
	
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
	public Timestamp enqCloseTime;
	/**
	 * 備考
	 */
	@SubapplicationScope
	public String enqNote;

	/**
	 * 基本設問フラグ（名前）
	 */
	@SubapplicationScope
	public boolean nameflg;
	/**
	 * 基本設問フラグ（ニックネーム）
	 */
	@SubapplicationScope
	public boolean nickflg;
	/**
	 * 基本設問フラグ（電話番号）
	 */
	@SubapplicationScope
	public boolean telflg;
	/**
	 * 基本設問フラグ（年齢）
	 */
	@SubapplicationScope
	public boolean ageflg;
	/**
	 * 基本設問フラグ（性別）
	 */
	@SubapplicationScope
	public boolean sexflg;
	/**
	 * 基本設問フラグ（職業）
	 */
	@SubapplicationScope
	public boolean jobflg;
	/**
	 * 基本設問フラグ（メルアド）
	 */
	@SubapplicationScope
	public boolean maddflg;
	/**
	 * 基本設問フラグ（都道府県）
	 */
	@SubapplicationScope
	public boolean addcdflg;
	/**
	 * 基本設問フラグ（住所）
	 */
	@SubapplicationScope
	public boolean addflg;
	/**
	 * 基本設問フラグ（年収）
	 */
	@SubapplicationScope
	public boolean incomeflg;
	/**
	 * 基本設問フラグ（家族構成）
	 */
	@SubapplicationScope
	public boolean familyflg;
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
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
			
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
		
		if(null != this.enqQuestionItems.get(this.enqQuestionIndex).getEnqOneAnsItems() &&
			0 != this.enqQuestionItems.get(this.enqQuestionIndex).getEnqOneAnsItems().size() ){
			//現在設定されている回答項目リストをテンポラリ回答項目リストにコピー
			this.tmpEnqOneAnsItems = new ArrayList<EnqOneqAnsitemDto>(this.enqQuestionItems.get(this.enqQuestionIndex).getEnqOneAnsItems());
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
		Integer limitCnt = this.hmCommonLogic.getIntegerParam(null, null, "hmma013.aitem.limitcnt");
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
	 * 決定ボタン
	 * @return
	 */
	public String doDecide() {
		
		//回答項目数チェック
		if(null == this.tmpEnqOneAnsItems || 1 >= this.tmpEnqOneAnsItems.size()){
			FacesMessageUtil.addInfoMessage("Eapp1131");
			return null;
		}
		
		//該当設問リストの回答項目リストにテンポラリ回答項目リストを設定
		this.enqQuestionItems.get(this.enqQuestionIndex).setEnqOneAnsItems(new ArrayList<EnqOneqAnsitemDto>(this.tmpEnqOneAnsItems));
		
		return this.windowRetPage;
	}
	
	/**
	 * キャンセルボタン
	 * @return
	 */
	public String doCancel() {
		
		return this.windowRetPage;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getEnqoarowStyleClass() {
		return (this.tmpEnqOneAnsIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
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
}
