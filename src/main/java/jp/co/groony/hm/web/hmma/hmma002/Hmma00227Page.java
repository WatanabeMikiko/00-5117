/**
 * @author shimajiri;2011/02/07
 */
package jp.co.groony.hm.web.hmma.hmma002;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PrintUserSealDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * @author shimajiri
 *
 */
public class Hmma00227Page extends Hmma002Page{

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/	
	/**
	 * シール名
	 * @author shimajiri;2011/02/07
	 */
	@PageScope
	@Length(maximum = 50, target="doUpdate")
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
	@Required(target="doUpdate")
	public String labelCnt;

	/**
	 * 上余白
	 * @author shimajiri;2011/02/07
	 */
	@PageScope
	@Length(maximum = 9, target="doUpdate")
	public float ueYohaku;

	/**
	 * 左余白
	 * @author shimajiri;2011/02/07
	 */
	@PageScope
	@Length(maximum = 9, target="doUpdate")
	public float hidariYohaku;

	/**
	 * 横幅
	 * @author shimajiri;2011/02/07
	 */
	@PageScope
	@Length(maximum = 9, target="doUpdate")
	public float sheYoko;

	/**
	 * 縦幅
	 * @author shimajiri;2011/02/07
	 */
	@PageScope
	@Length(maximum = 9, target="doUpdate")
	public float sheTate;

	/**
	 * 横間隔
	 * @author shimajiri;2011/02/07
	 */
	@PageScope
	@Length(maximum = 9, target="doUpdate")
	public float horizonSp;

	/**
	 * 上下間隔
	 * @author shimajiri;2011/02/07
	 */
	@PageScope
	@Length(maximum = 9, target="doUpdate")
	public float verticalSp;

	/**
	 * 
	 * @author shimajiri;2011/02/07
	 */
	@PageScope
	public Integer putNo;
	
	@PageScope
	public Timestamp timestamp;
	@PageScope
	public String regUser;
	@PageScope
	public Timestamp regDate;
	@PageScope
	public String updUser;
	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/	
	/**
	 * 画面ロジック
	 * @author shimajiri;2011/02/07
	 */
	public transient Hmma00227Logic hmma00227Logic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/	
	/**
	 * 初期
	 * @author shimajiri;2011/02/07
	 * @return
	 */
	public Class initialize() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		return null;
	}
	
	/**
	 * 描画前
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
		this.setPage(this.getHansokuUserDto().getCompanyCd());
		return null;
	}
	
	/**
	 * 一覧
	 * @author shimajiri;2011/02/07
	 * @return
	 */
	public Class doHmma00208() {
		return Hmma00208Page.class;
	}

	/**
	 * 更新
	 * @author shimajiri;2011/02/07
	 * @return
	 */
	public Class doUpdate() {
		this.hmma00227Logic.updateSeal(this);
		return Hmma00208Page.class;
	}

	/**
	 * ページ情報
	 * @author shimajiri;2011/02/07
	 * @param companyCd
	 */
	public void setPage(Integer companyCd ){
		PrintUserSealDto dto = this.hmma00227Logic.getPrintUserSealDto(companyCd, this.putNo);
		
		this.ueYohaku = dto.getUeYohaku();
		this.verticalSp = dto.getVerticalSp();
		this.horizonSp = dto.getHorizonSp();
		this.hidariYohaku = dto.getHidariYohaku();
		this.sheTate = dto.getSheTate();
		this.sheYoko = dto.getSheYoko();
		this.pusName = dto.getPusName();
		this.labelCnt = dto.getLabelCnt();
		this.regUser = dto.getRegUser();
		this.regDate = dto.getRegDate();
		this.timestamp = dto.getTimestamp();
		this.updUser = dto.getUpdUser();
	}
	
	/**
	 * 
	 * @author shimajiri;2011/02/07
	 * @return
	 */
	public Class doDelete(){
		this.hmma00227Logic.deleteSeal(this);
		return Hmma00208Page.class;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

}
