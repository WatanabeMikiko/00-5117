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
import jp.co.groony.hm.dto.ParamMastDto;
import jp.co.groony.hm.web.hmmn.HmmnPage;
import jp.co.groony.util.GrStr;

/**
 * パラメータマスタ(環境単位)一覧
 *
 * @author sano
 */
public class Hmmn00406Page extends HmmnPage {

	/*----------------------------------------------*/
	/* 画面入力項目 */
	/*----------------------------------------------*/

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
	 * パラメータマスタ(環境単位)Index
	 */
	public int pmIndex;
	/**
	 * パラメータマスタ(環境単位)リスト
	 */
	@PageScope
	public List<ParamMastDto> pmItems;
	/**
	 * 削除チェック
	 */
	@PageScope
	public boolean delflg;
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
	public String paramValue;
	/**
	 * 備考
	 */
	@PageScope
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
	public transient Hmmn00406Logic hmmn00406Logic;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/
	/**
	 * @return
	 */
	public Class<?> initialize() {

		// パラメータマスタ(環境単位)一覧取得
		this.pmItems = this.hmmn00406Logic.selectParamMastList();
		this.allDataCnt = pmItems.size();

		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() {

		// レイアウト情報設定
		this.setInfoForLayout();

		this.clearMessages();
		return null;
	}

	/**
	 * 登録
	 *
	 * @return
	 */
	public Class<?> doInsert() {

		int cnt = this.hmmn00406Logic.getParamMastCount(paramCdIns);

		if (cnt > 0)
			throw new SRuntimeException("Iapp0016");

		ParamMastDto pmDto = new ParamMastDto();

		pmDto.setParamCd(GrStr.trimHZT(paramCdIns));
		pmDto.setParamValue(GrStr.trimHZT(paramValueIns));
		pmDto.setNote(GrStr.trimHZT(noteIns));

		this.hmmn00406Logic.doInsert(pmDto);
		FacesMessageUtil.addInfoMessage("Iapp000a");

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

		ParamMastDto pmDto = pmItems.get(pmIndex);
		this.hmmn00406Logic.doDelete(pmDto);
		List<Object> olist = new ArrayList<Object>();
		olist.add(new Integer(1));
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

		ParamMastDto pmDto = pmItems.get(pmIndex);
		pmDto.setParamCd(GrStr.trimHZT(pmDto.getParamCd()));
		// paramValue と note は空文字列は許容される。
		// GrStr.trimHZT()によってnullは空文字列に変換されるためバリデーションは不要
		pmDto.setParamValue(GrStr.trimHZT(pmDto.getParamValue()));
		pmDto.setNote(GrStr.trimHZT(pmDto.getNote()));
		this.hmmn00406Logic.doUpdate(pmDto);
		List<Object> olist = new ArrayList<Object>();
		olist.add(new Integer(1));
		FacesMessageUtil.addInfoMessage("Iapp0002", olist.toArray());
		// 初期表示
		this.initialize();

		return null;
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
