/**
 *
 */
package jp.co.groony.hm.web.hmmn.hmmn007;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.util.UploadedFile;

/**
 * DTPデザイン新規登録
 * @author ikemoto
 *
 */
public class Hmmn00701Page extends Hmmn007Page{

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 添付画像
	 */
	@PageScope
	@Required(target="doInsert")
	public UploadedFile uploadedFile;
	/**
	 * 縦画像フラグ
	 */
	@PageScope
	@Required(target="doInsert")
	public boolean pdTateFlg;

	/**
	 * 表示順序
	 */
	@PageScope
	public Integer pdDispOrder;

	/**
	 * 検索条件項目（DTPカテゴリ）
	 */
	@PageScope
	@Required(target="doInsert")
	public Integer pcNo;
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 検索条件項目（DTPカテゴリリスト）
	 */
	@PageScope
	public List<FormListDto> pcNoItems;

	/**
	 * 縦横フラグリスト
	 */
	@PageScope
	public List<FormListDto> pdTateFlgItems;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmmn00701Logic hmmn00701Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class initialize() {

		//カテゴリリストを取得
		this.pcNoItems = this.hmmn00701Logic.selectCategory();

		this.pdTateFlgItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_DTP_DESINE_TATE);

		this.pdTateFlg = true;

		return null;
	}


	/**
	 * @return
	 */
	public Class prerender() {

		//レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}


	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_007)
	public Class doHmmn00700() {

		//一覧画面に遷移
		return Hmmn00700Page.class;
	}


	/**
	 * DTPデザイン登録トランザクション
	 * @return
	 * @throws IOException
	 * @throws SRuntimeException
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class doInsert()
	throws InterruptedException, SRuntimeException, IOException {

		//データチェック
		this.hmmn00701Logic.validateData(this.uploadedFile);

		//登録
		this.hmmn00701Logic.doInsert(this);

		//一覧画面に遷移
		return Hmmn00700Page.class;
	}

	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMN_LAYOUT_HTML;
	}

}
