/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma005;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.StepMailGoodsRankDto;
import jp.co.groony.hm.dto.TenpoGroupDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 特定商品の優先順設定
 *
 * @author ikemoto
 */
public class Hmma00563Page extends Hmma005Page {

	/*----------------------------------------------*/
	/* 画面表示									*/
	/*----------------------------------------------*/

	/**
	 * ステップメール特定商品
	 */
	@SubapplicationScope
	public List<StepMailGoodsRankDto> stepMailGoodsRankItems;
	@PageScope
	public int stepMailGoodsRankIndex;

	/**
	 * 特定商品名
	 */
	@PageScope
	public String gdsGoodsName;

	/**
	 * 優先順
	 */
	@PageScope
	public Integer stgrRankNo;


	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma005_hmma00557";

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面制御項目 */
	/*----------------------------------------------*/

	/**
	 * ステップ項目
	 */
	@SubapplicationScope
	public Integer stmgStepItemCd;

	/**
	 * ステップメールの登録店舗
	 */
	@SubapplicationScope
	public Integer stmgOfficeCd;

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/**
	 * 初期化フラグ
	 */
	@SubapplicationScope
	public boolean blnInitFlg;

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma00563Logic hmma00563Logic;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class initialize() throws IOException, Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		this.blnInitFlg = true;

		//店舗ごとの特定商品リスト
		this.stepMailGoodsRankItems = null;
		this.stepMailGoodsRankItems = this.hmma00563Logic.getStepMailGoodsRankDtoList(this.hansokuUserDto.getCompanyCd(), this.stmgOfficeCd);

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		//権限設定
		this.setAuthority();

		return null;
	}

	/**
	 * ログイン者の所属が単独店舗
	 */
	public boolean isUserBelongOffice() {

		//ログイン者の所属店舗グループ取得
		TenpoGroupDto tenpoGroupDto = this.hmma00563Logic.selectTenpoGroupById(this.hansokuUserDto.getTenpoGroupNo());

		if (tenpoGroupDto == null) {
			return false;
		}

		//全店所属ならば、所属店舗無し
		if (HmConst.TENPO_GROUP_KBN_ALL.equals(tenpoGroupDto.getTenpoGroupKbn())) {
			tenpoGroupDto = null;
			return false;

		//単独店舗
		} else if (HmConst.TENPO_GROUP_KBN_ONE.equals(tenpoGroupDto.getTenpoGroupKbn())) {

			tenpoGroupDto = null;
			return true;
		//店舗グループ
		} else {

			tenpoGroupDto = null;
			return false;
		}

	}

	/**
	 * 店舗一覧画面遷移
	 * @return
	 */
	public Class doHmma00500() {

		//一覧画面に遷移
		return Hmma00500Page.class;
	}

	/**
	 * 更新
	 * @return
	 */
	public Class doUpdate() {

		this.hmma00563Logic.updateGoodsRank(this);

		//一覧画面に遷移
		return Hmma00557Page.class;
	}


	/**
	 * 戻る
	 * @return
	 */
	public Class doHmma00558() throws IOException {

		if (this.isUserBelongOffice()) {

    		//一覧画面に遷移
    		return Hmma00557Page.class;
		} else {

			return Hmma00558Page.class;
		}
	}


	/**
	 * 権限設定
	 */
	private void setAuthority(){

		this.doHmma00500999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00500-999");
		this.doHmma00400999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00400-999");
		this.doHmma00405999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00405-999");
		this.doHmma00507999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00507-999");
		this.doHmma00600999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00600-999");
		this.doHmma00700999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00700-999");
		this.doHmma00557999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00557-999");
	}

	/*----------------------------------------------*/
	/* プロパティ */
	/*----------------------------------------------*/

	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

}
