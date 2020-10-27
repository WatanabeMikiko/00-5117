package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GoodsDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;

/**
 * 新規予約フォーム
 * 同意書の入力
 *
 */
public class Hmma09009Page extends Hmma090Page {

	/*----------------------------------------------*/
	/* 画面入力項目 */
	/*----------------------------------------------*/

	/**
	 * 同意文タイトル
	 */
	@PageScope
	@Length(maximum = 100, target="doHmma09006")
	public String agreementTitle09;

	/**
	 * 同意文
	 */
	@PageScope
	@Length(maximum = 500, target="doHmma09006")
	public String agreementText09;

	/**
	 * 同意書ファイルURL
	 */
	@PageScope
	@Length(maximum = 200, target="doHmma09006")
	public String agreementUrl09;


	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/
	/**
	 * フォーム番号
	 */
	@SubapplicationScope
	public Integer formNo;

	/**
	 * フォームタイトル
	 */
	@SubapplicationScope
	public String formTitle;

    /**
     * タイトル画像 URL
     */
	@SubapplicationScope
    public String titleImageUrl;

	/**
	 * 選択済み商品
	 */
	@SubapplicationScope
	public List<GoodsDto> selectedGoodsItems_back;

	/**
	 * 画像の一時フォルダ
	 */
	@SubapplicationScope
	public String tempDir;

	/**
	 * 選択した商品グループ
	 */
	@SubapplicationScope
	public String selectedGoodsGroup_back;

	/**
	 * 商品グループのスクロール位置
	 */
	@SubapplicationScope
	public Integer goodsGroupScroll_back;

	/**
	 * 商品のスクロール位置
	 */
	@SubapplicationScope
	public Integer goodsScroll_back;

	/**
	 * 選択済み商品のスクロール位置
	 */
	@SubapplicationScope
	public Integer selectedGoodsScroll_back;

	/**
	 * 選択済み商品追加フラグ（最下部にスクロールするために使用する）
	 */
	@SubapplicationScope
	public boolean selectedGoodsAddFlg_back;

	/**
	 * 同意文タイトル
	 */
	@SubapplicationScope
	public String agreementTitle;

	/**
	 * 同意文
	 */
	@SubapplicationScope
	public String agreementText;

	/**
	 * 同意書ファイルURL
	 */
	@SubapplicationScope
	public String agreementUrl;
	/*----------------------------------------------*/
	/* 画面制御項目 */
	/*----------------------------------------------*/

	/**
	 * 編集権限有無
	 */
	@PageScope
	public boolean lMServiceFuncEdit;
	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma09009Logic hmma09009Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma090I1";

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		this.agreementTitle09 = this.agreementTitle;
		this.agreementText09 = this.agreementText;
		this.agreementUrl09 = this.agreementUrl;


    	//LM設定の権限
    	this.hmma09009Logic.setLMServiceFunc(this, this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd());

    	//編集権限有無
    	//フル権限
    	this.lMServiceFuncEdit = this.hmma09009Logic.isLMServiceFunc(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd(),
    			"29", "22");

		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * 設定ボタン
	 *
	 * @return
	 * @throws Exception
	 */
	public Class<?> doHmma09006() throws Exception {

		this.agreementTitle = this.agreementTitle09;
		this.agreementText = this.agreementText09;
		this.agreementUrl = this.agreementUrl09;

		return Hmma09006Page.class;
	}

	/*----------------------------------------------*/
	/* プロパティ */
	/*----------------------------------------------*/

	/**
	 * HMMA用のレイアウトHTML指定
	 *
	 * @return
	 */
	public String getLayout() {

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ */
	/*----------------------------------------------*/

	/**
	 * @return 自動送信メール内容 プレビュー画面遷移
	 */
	public Class<?> doBack() {

		return Hmma09006Page.class;
	}
}
