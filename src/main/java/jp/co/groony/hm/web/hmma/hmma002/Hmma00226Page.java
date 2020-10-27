/**
 * @author shimajiri;2011/02/07
 */
package jp.co.groony.hm.web.hmma.hmma002;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * ユーザ定義シールPage
 * @author shimajiri
 *
 */
public class Hmma00226Page extends Hmma002Page{

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/	
	/**
	 * シール名
	 * @author shimajiri;2011/02/07
	 */
	@PageScope
	@Length(maximum = 50, target="doInsert")
	@Required(target="doInsert")
	public String pusName;

	/**
	 * 枚数リスト
	 * @author shimajiri;2011/02/07
	 */
	@PageScope
	public List<FormListDto> labelCntItems;
	
	/**
	 * 枚数
	 * @author shimajiri;2011/02/07
	 */
	@PageScope
	@Required(target="doInsert")
	public String labelCnt;

	/**
	 * 上余白
	 * @author shimajiri;2011/02/07
	 */
	@PageScope
	@Length(maximum = 9, target="doInsert")
	public float ueYohaku;

	/**
	 * 左余白
	 * @author shimajiri;2011/02/07
	 */
	@PageScope
	@Length(maximum = 9, target="doInsert")
	public float hidariYohaku;

	/**
	 * 横幅
	 * @author shimajiri;2011/02/07
	 */
	@PageScope
	@Length(maximum = 9, target="doInsert")
	public float sheYoko;

	/**
	 * 縦幅
	 * @author shimajiri;2011/02/07
	 */
	@PageScope
	@Length(maximum = 9, target="doInsert")
	public float sheTate;

	/**
	 * 横間隔
	 * @author shimajiri;2011/02/07
	 */
	@PageScope
	@Length(maximum = 9, target="doInsert")
	public float horizonSp;

	/**
	 * 上下間隔
	 * @author shimajiri;2011/02/07
	 */
	@PageScope
	@Length(maximum = 9, target="doInsert")
	public float verticalSp;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/	
	/**
	 * 画面ロジック
	 * @author shimajiri;2011/02/07
	 */
	public transient Hmma00226Logic hmma00226Logic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/	
	/**
	 * @author shimajiri;2011/02/07
	 * @return
	 */
	public Class initialize() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		return null;
	}

	/**
	 * @author shimajiri;2011/02/07
	 * @return
	 */
	public Class prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		//ラベル枚数リストの設定
		if(null == this.labelCntItems) this.labelCntItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_LABEL_CNT);


		return null;
	}

	/**
	 * DMユーザ定義用紙一覧へ戻る
	 * @return
	 * @throws IOException 
	 * @throws SRuntimeException 
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class doHmma00208() {
		//一覧画面に遷移
		return Hmma00208Page.class;
	}
	
	/**
	 * シールリスト追加
	 * @author shimajiri;2011/02/07
	 * @return
	 */
	public Class doInsert() {
		
		this.hmma00226Logic.insert(this);
		return Hmma00208Page.class;
		
	}
	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/	

	/*----------------------------------------------*/
	/* プロパティ									*/
	/*----------------------------------------------*/	
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

}
