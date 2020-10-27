/**
 * 
 */
package jp.co.groony.hm.web.hmmn.hmmn004;

import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CParamMastDto;
import jp.co.groony.hm.web.hmmn.HmmnPage;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * パラメータマスタ(会社単位)一覧
 * 
 * @author kakuta
 */
public class Hmmn00402Page extends HmmnPage {

	/*----------------------------------------------*/
	/* 画面入力項目 */
	/*----------------------------------------------*/

	/**
	 * 抽出条件 会社コード
	 */
	@PageScope
	public Integer extractCompanyCd;

	/**
	 * 会社コード
	 */
	@PageScope
	@Required(target = "doInsert")
	public Integer companyCdIns;
	/**
	 * パラメータコード
	 */
	@PageScope
	@Required(target = "doInsert")
	public String paramCdIns;
	/**
	 * パラメータ値
	 */
	@PageScope
	@Required(target = "doInsert")
	public String paramValueIns;
	/**
	 * 備考
	 */
	@PageScope
	@Required(target = "doInsert")
	public String noteIns;

	/**
	 * パラメータマスタ(会社単位)Index
	 */
	public int cpmIndex;
	/**
	 * パラメータマスタ(会社単位)リスト
	 */
	@PageScope
	public List<CParamMastDto> cpmItems;
	/**
	 * 削除チェック
	 */
	@PageScope
	public boolean delflg;
	/**
	 * 会社コード
	 */
	@PageScope
	@Required(target = "doUpdate")
	public Integer companyCd;
	/**
	 * パラメータコード
	 */
	@PageScope
	@Required(target = "doUpdate")
	public String paramCd;
	/**
	 * パラメータ値
	 */
	@PageScope
	@Required(target = "doUpdate")
	public String paramValue;
	/**
	 * 備考
	 */
	@PageScope
	@Required(target = "doUpdate")
	public String note;

	/*----------------------------------------------*/
	/* 画面表示項目 */
	/*----------------------------------------------*/
	/*----------------------------------------------*/
	/* 画面保持項目 */
	/*----------------------------------------------*/
	/*----------------------------------------------*/
	/* 画面制御項目 */
	/*----------------------------------------------*/
	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmmn00402Logic hmmn00402Logic;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/
	/**
	 * @return
	 */
	public Class<?> initialize() {

		// パラメータマスタ(会社単位)一覧取得
		this.cpmItems = this.hmmn00402Logic.selectCpmList(this.extractCompanyCd);
		this.allDataCnt = this.hmmn00402Logic.selectCpmCount(this.extractCompanyCd);

		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() {

		// レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * 登録
	 * 
	 * @return
	 */
	public Class<?> doInsert() {

		int cnt = this.hmmn00402Logic.getCParamMastCount(companyCdIns, paramCdIns);

		if (cnt > 0)
			throw new SRuntimeException("Iapp0016");

		CParamMastDto cpmDto = new CParamMastDto();

		cpmDto.setCompanyCd(companyCdIns);
		cpmDto.setParamCd(GrStr.trimHZT(paramCdIns));
		cpmDto.setParamValue(GrStr.trimHZT(paramValueIns));
		cpmDto.setNote(GrStr.trimHZT(noteIns));
		cpmDto.setRegUser(this.tantouEigyouDto.getTaEigyoCd());
		cpmDto.setRegDate(GrDate.getSysTimestamp());
		cpmDto.setUpdUser(this.tantouEigyouDto.getTaEigyoCd());
		cpmDto.setTimestamp(GrDate.getSysTimestamp());

		this.hmmn00402Logic.doInsert(cpmDto);

		// 初期表示
		this.initialize();

		return null;

	}

	/**
	 * 削除
	 * 
	 * @return
	 */
	public Class<?> doDelete() {

		int cnt = this.hmmn00402Logic.deleteCpmList(cpmItems);
		List<Object> olist = new ArrayList<Object>();
		olist.add(cnt);
		FacesMessageUtil.addInfoMessage("Iapp0001", olist.toArray());

		// 初期表示
		this.initialize();

		return null;
	}

	/**
	 * データの更新
	 * 
	 * @return
	 */
	public Class<?> doUpdate() {

		CParamMastDto cpmDto = cpmItems.get(cpmIndex);
		cpmDto.setParamCd(GrStr.trimHZT(cpmDto.getParamCd()));
		cpmDto.setParamValue(GrStr.trimHZT(cpmDto.getParamValue()));
		cpmDto.setNote(GrStr.trimHZT(cpmDto.getNote()));
		cpmDto.setUpdUser(this.tantouEigyouDto.getTaEigyoCd());
		this.hmmn00402Logic.doUpdate(cpmDto);
		// 初期表示
		this.initialize();

		return null;
	}

	/**
	 * 抽出
	 * 
	 * @return
	 */
	public Class<?> doExtract() {

		// 初期表示
		this.initialize();

		return null;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * 
	 * @return cssのクラス名
	 */
	public String getCpmRowStyleClass() {
		return (cpmIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * HMMN用のレイアウトHTML指定
	 * 
	 * @return
	 */
	public String getLayout() {

		return HmConst.HMMN_LAYOUT_HTML;
	}
}
