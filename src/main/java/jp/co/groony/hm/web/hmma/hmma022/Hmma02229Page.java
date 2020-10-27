/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.logic.MailMagazineLogic;
import jp.co.groony.hm.web.hmma.hmma005.Hmma00554IfPage;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.RedirectScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * 商品別購買層分析　メルマガ送信顧客一覧
 * @author shirokawa
 */
public class Hmma02229Page extends Hmma022Page{
	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/**
	 * 顧客リスト
	 */
	@PageScope
	public List<KokyakuDto> kokyakuItems;

	/**
	 * 顧客リストインデックス
	 */
	@PageScope
	public Integer kokyakuIndex;

	/**
	 * 顧客名
	 */
	@PageScope
	public String kyaName;

	/**
	 * 顧客メールアドレス
	 */
	@PageScope
	public String kyaMailAddress;

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/**
	 * 消費者種別
	 */
	@SubapplicationScope
	public String consumerKbn;

	/**
	 * 消費者種別名
	 */
	@SubapplicationScope
	public String consumerKbnName;

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/

	/**
	 * 顧客ありフラグ
	 */
	@PageScope
	public boolean kokyakuFlg;

	/**
	 * メルマガを送るリンクの権限フラグ
	 */
	@PageScope
	public boolean doHmma00554999AuthFlg;

	/*----------------------------------------------*/
	/* 他サブアプリケーションへ受け渡す項目			*/
	/*----------------------------------------------*/

	/**
	 * 配信先区分(hmma00554If)
	 */
	@RedirectScope
	public String mgTargetKbn;
//	/**
//	 * 個別指定顧客リスト（モーダルウインドウにて設定される）(hmma00554If)
//	 */
//	@RedirectScope
//	public List<KokyakuDto> mgIndividualKokyakuItems;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma022_hmma02229";
	/**
	 * 画面ロジック
	 */
	public Hmma02229Logic hmma02229Logic;

	/**
	 * メルマガ共通ロジック
	 */
	public transient MailMagazineLogic mailMagazineLogic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() throws Exception{
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

//		// 画面権限のチェック
//		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)) {
//			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
//		}

		//データ取得
		this.kokyakuItems = this.hmma02229Logic.selectKokyaku(this.hansokuUserDto.getCompanyCd(),this.consumerKbn);

		if(this.kokyakuItems.size() == 0){
			this.kokyakuFlg = false;
		}else{
			this.kokyakuFlg = true;
		}

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() throws Exception{

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		//権限設定
		this.setAuthority();

		return null;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

		this.doHmma00554999AuthFlg = true;//this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma00554-999");

	}

	/*----------------------------------------------*/
	/* ページ遷移								　　*/
	/*----------------------------------------------*/

	/**
	 * メルマガを送る
	 * @return
	 */
//	@TakeOver(type=TakeOverType.INCLUDE,properties="mgTargetKbn,mgIndividualKokyakuItems")
	@TakeOver(type=TakeOverType.INCLUDE,properties="mgTargetKbn")
	public Class doHmma00554If() throws IOException {

//		//配信顧客の選択方法を「顧客を選択して配信する。」の状態にするための項目
//		this.mgTargetKbn = "2";

//		//hmma00554Ifの選択顧客に選択された消費者種別の顧客を設定する（メルマガ購読フラグがtrueの顧客のみ）
//		this.mgIndividualKokyakuItems = this.kokyakuItems;

		//メルマガ登録画面の共通初期処理
		mailMagazineLogic.regMailMagazineInit(hansokuUserDto.getCompanyCd(), hansokuUserDto.getHaUserId(), this.request.getRequestedSessionId(), this.hmProp);

		//hmma00554Ifの選択顧客にこの画面(hmma02501)の表示顧客を設定する（メルマガ購読フラグがtrueの顧客のみ）
		for(KokyakuDto kokyakuDto : (List<KokyakuDto>) this.kokyakuItems){
			if(kokyakuDto.isMgFlg()){
				mailMagazineLogic.insTmpIndividualBySessionId(
						this.request.getRequestedSessionId(), kokyakuDto.getKokyakuCd(), hansokuUserDto.getHaUserId());
			}
		}
		
		return Hmma00554IfPage.class;
	}

	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

//		return HmConst.HMMA_LAYOUT_HTML;
		return null;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return cssのクラス名
	 */
	public String getkokyakuItemsrowStyleClass() {

		return ( this.kokyakuIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT :"";

	}
}
