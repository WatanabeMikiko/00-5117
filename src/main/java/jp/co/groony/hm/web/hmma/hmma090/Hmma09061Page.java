/**
 * @author shimajiri;2010/12/03
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PosTermDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 端末設定
 * @author shimajiri
 *
 */
public class Hmma09061Page extends Hmma090Page{

	/*----------------------------------------------*/
	/* ページ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 * @author shimajiri:2010/12/03
	 */
	public transient Hmma09061Logic hmma09061Logic;
	/**
	 * 画面ID
	 * @author shimajiri:2010/12/03
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma09061";
	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	/**
	 * 端末リスト(変更・表示用)
	 * @author shimajiri;2010/12/03
	 */
	@SubapplicationScope
	public List<PosTermDto> posTermNewItems;
	
	/**
	 * 端末Index
	 * @author shimajiri;2010/12/03
	 */
	public int posTermNewIndex;
	
	/**
	 * 端末Id
	 * @author shimajiri;2010/12/03
	 */
	@PageScope
	@Required(target="doUpdate")
	@RegularExpression( messageId="Eapp0027",pattern = HmConst.PATTERN_HNKAKU_SUJI, target="doUpdate")
	public String potTermId;

	/**
	 * 端末名
	 * @author shimajiri;2010/12/03
	 */
	@Required(target="doUpdate")
	@Length(maximum=30,target="doUpdate")
	public String termName;

	/**
	 * ポス端末合計台数(会社)
	 * @author shimajiri:2010/12/03
	 */
	@SubapplicationScope
	public Integer ptAllCnt;
	
	/**
	 * ポス端末契約可能数
	 * @author shimajiri:2010/12/03
	 */
	@SubapplicationScope
	public Integer cPosTermCnt;

	/**
	 * 店舗名
	 * @author shimajiri:2010/12/03
	 */
	@SubapplicationScope
	public String ofName;

	/**
	 * 更新用端末ID
	 * @author shimajiri;2010/12/13
	 */
	@PageScope
	public String potTermIdPara;
	
	/**
	 * 機種区分
	 */
	@PageScope
	@Required(target="doUpdate")
	public String potModelKbn;
	
	/**
	 * 機種区分リスト
	 */
	@PageScope
	public List<FormListDto> potModelKbnItems;

	/**
	 * 端末バージョン
	 */
	@PageScope
	public String termVersion;

	/**
	 * WEB管理ページからの売掛入金取消
	 */
	@PageScope
	public boolean cancelReceivableApplyFlag;

	/*----------------------------------------------*/
	/* ページ遷移操作情報							*/
	/*----------------------------------------------*/
	/**
	 * 選択店舗
	 * @author shimajiri:2010/12/03
	 */
	@SubapplicationScope
	public Integer selectOffice;
	
	/**
	 * 端末リスト(変更前)
	 * @author shimajiri;2010/12/03
	 */
	@PageScope
	public List<PosTermDto> posTermList;

	
	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/
	
	/**
	 * 端末名(登録用)
	 * @author shimajiri;2010/12/07
	 */
	@PageScope
	@Required(target="doInsert")
	@Length(maximum=30,target="doInsert")
	public String termNameIns;
	
	/**
	 * 端末ID(登録用)
	 */
	@PageScope
	@Required(target="doInsert")
	@RegularExpression( messageId="Eapp0027",pattern = HmConst.PATTERN_HNKAKU_SUJI, target="doInsert")
	public String termIdIns;
	
	/**
	 * 機種区分(登録用)
	 */
	@PageScope
	@Required(target="doInsert")
	public String potModelKbnIns;
	
	/**
	 * 機種区分リスト(登録用)
	 */
	@PageScope
	public List<FormListDto> potModelKbnInsItems;

	/**
	 * WEB管理ページからの売掛入金取消(登録用)
	 */
	@PageScope
	@Required(target="doInsert")
	public boolean cancelReceivableApplyFlagIns;
	
	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @author shimajiri;2010/12/03
	 * @return
	 */
	public Class initialize() throws Exception{
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		
		//機種区分リスト
		this.potModelKbnInsItems = this.potModelKbnItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_MODEL_KBN);
		if(GrStr.isBlank(this.potModelKbnIns)){
			this.potModelKbnIns = HmConst.MODEL_KBN_ANDROID;
		}
		
		return null;
	}
	
	/**
	 * 描画前処理
	 * @author shimajiri;2010/12/03
	 * @return
	 */
	public Class prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		//this.setAuthority();
		
		// 初期値
		this.termIdIns = this.hmma09061Logic.getNextTermId( this.getHansokuUserDto().getCompanyCd() , this.selectOffice );
		
		// 違うリストがほしいため、別々で取得
		// （いっぺんに取得すると同じリストと判断されてしまう?）
		// 画面保持
		this.posTermList = this.hmma09061Logic.getPosTermList(this.getHansokuUserDto().getCompanyCd(),this.selectOffice );
		// 編集用
		this.posTermNewItems = this.hmma09061Logic.getPosTermList(this.getHansokuUserDto().getCompanyCd(),this.selectOffice );
		
		return null;
	}

	/**
	 * 削除
	 * @author shimajiri;2010/12/03
	 * @return
	 */
	public Class doDelete() {
		Integer index = this.posTermNewIndex;
		String posTermId = this.posTermNewItems.get(index).getPotTermId();
		
		int cnt = 
			this.hmma09061Logic.delPosTerm(this.getHansokuUserDto().getCompanyCd(),this.selectOffice,posTermId);
		List<Object> olist = new ArrayList<Object>();
		olist.add(cnt);
		FacesMessageUtil.addInfoMessage( "Iapp0001", olist.toArray() );
		// ポス端末合計台数（会社）
		this.ptAllCnt = this.hmma09061Logic.getCAllPtCnt(this.getHansokuUserDto().getCompanyCd());
		// ポス端末契約可能台数
		this.cPosTermCnt = this.hmma09061Logic.getCPosTermCnt(this.getHansokuUserDto().getCompanyCd());
		return null;
	}
	/**
	 * 登録
	 * @author shimajiri;2010/12/03
	 * @return
	 */
	public Class doInsert() {
		this.hmma09061Logic.insPosTerm(this);
		// ポス端末合計台数（会社）
		this.ptAllCnt = this.hmma09061Logic.getCAllPtCnt(this.getHansokuUserDto().getCompanyCd());
		// ポス端末契約可能台数
		this.cPosTermCnt = this.hmma09061Logic.getCPosTermCnt(this.getHansokuUserDto().getCompanyCd());

		return null;
	}

	/**
	 * 更新
	 * @author shimajiri;2010/12/03
	 * @return
	 */
	public Class doUpdate() {
		int cnt = this.hmma09061Logic.updPosTerm(this.posTermList, this.posTermNewItems,this.getHansokuUserDto().getHaUserId());
		List<Object> olist = new ArrayList<Object>();
		olist.add(cnt);
		FacesMessageUtil.addInfoMessage( "Iapp0002", olist.toArray() );
		return null;
	}

	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @author shimajiri:2010/12/03
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}
	/*----------------------------------------------*/
	/* ダイナミックプロパティ					　　*/
	/*----------------------------------------------*/
	/**
	 * Itemsの削除ボタンのonclickイベント
	 * @author shimajiri;2010/12/03
	 * @return
	 */
	public String getposTermDelLinkOnclick(){
		return "linkPosTermDelRow('"+ this.posTermNewIndex + "');";
	}
	
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @author shimajiri;2010/12/03
	 * @return　cssのクラス名
	 */
	public String getSgrowStyleClass() {
		
		String ret = "";
		
		//奇数行
		if(( this.posTermNewIndex + 1) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;
				
		return ret;
	}

	/**
	 * 登録ボタンのOnclickの設定
	 * @author shimajiri;2010/12/07
	 * @return
	 */
	public String getinsBtnOnclick(){
		if(this.ptAllCnt.equals(this.cPosTermCnt)){
			return "";
		}
		return "linkSubmit('doInsert');";
	}
	
	/**
	 * 登録数限界メッセージの表示
	 * @author shimajiri;2010/12/07
	 * @return
	 */
	public boolean isLimitTermCount(){
		if(this.ptAllCnt.equals(this.cPosTermCnt)){
			return true;
		}
		return false;
	}
	
	/**
	 * 戻るボタンフラグ
	 * @author shimajiri;2010/12/10
	 * @return
	 */
	public String getbackBtnOnclick(){
		if(this.isbackBtnFlg){
			return "linkSubmit('doHmma09000')";
		}
		return "linkSubmit('doHmma09060')";
	}
	
	

//	/**
//	 * 端末登録ない時、表示しない
//	 * @author shimajiri;2010/12/08
//	 * @return
//	 */
//	public boolean isposTermListFlg(){
//		if(this.posTermList != null && this.posTermList.size() != 0){
//			return true;
//		}
//		return false;
//		
//	}
}
