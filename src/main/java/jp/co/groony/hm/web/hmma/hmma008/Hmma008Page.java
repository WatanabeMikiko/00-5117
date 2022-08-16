/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma008;



import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.logic.HmKokyakuDataIOLogic;
import jp.co.groony.hm.logic.HmKokyakuKanriGroupLogic;
import jp.co.groony.hm.web.hmma.HmmaPage;
import jp.co.groony.hm.web.hmma.hmma009.Hmma00900Page;
import jp.co.groony.hm.web.hmma.hmma012.Hmma01202Page;

/**
 * ページクラスの機能階層スーパークラス
 * [DM差出人機能]
 * @author ikemoto
 *
 */
public abstract class Hmma008Page extends HmmaPage{


	/**
	 * 顧客グループテーブル共通ロジック
	 */
	public transient HmKokyakuKanriGroupLogic hmKokyakuKanriGroupLogic;

	/**
	 * 顧客移行処理共通ロジック
	 */
	public transient HmKokyakuDataIOLogic hmKokyakuDataIOLogic;

	/**
	 * 一覧から呼び出された
	 */
	@SubapplicationScope
	public boolean firstFlg = true;

	/**
	 * 用紙サイズ初期化
	 */
	@SubapplicationScope
	public boolean initFormFlg = true;

	/**
	 * falseでjavascriptでのプレビュー画像作成
	 */
	@SubapplicationScope
	public boolean initFlg = true;

	@SubapplicationScope
	public boolean blnConf;

	/**
	 * 用紙サイズ設定済み
	 * trueなら表示位置を初期化しない
	 */
	@SubapplicationScope
	public boolean setXYFlg = false;


/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * サブメニューの表面印刷リンクの権限フラグ
	 */
	@PageScope
	public boolean goHmma00800999AuthFlg;
	/**
	 * サブメニューの裏面印刷リンクの権限フラグ
	 */
	@PageScope
	public boolean goHmma00803999AuthFlg;
	/**
	 * サブメニューの差出人の登録リンクの権限フラグ
	 */
	@PageScope
	public boolean goHmma00900999AuthFlg;
	/**
	 * サブメニューのユーザ定義用紙の登録リンクの権限フラグ
	 */
	@PageScope
	public boolean goHmma00820999AuthFlg;

	/**
	 * ImageMagickをAPサーバで動作させるフラグ
	 */
	@PageScope
	public boolean imageMagickRunOnApsrvFlg;

	/**
	 *
	 */
	protected boolean getImageMagickRunOnApsvrFlg() {
		// ImageMagickを動かすサーバの設定パラメータ取得
		return HmConst.PARAM_ON.equals(this.hmCommonLogic.getStrParam(null, null, HmConst.HMMA_IMAGEMAGICK_RUN_ON_APSVR));
	}

	/**
	 * 権限設定
	 */
	protected void setAuthority(String pageId){
		this.goHmma00800999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, pageId, "doHmma00800-999");
		this.goHmma00803999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, pageId, "doHmma00803-999");
		this.goHmma00900999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, pageId, "doHmma00900-999");
		this.goHmma00820999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, pageId, "doHmma00820-999");
	}


	/**
	 * 表面印刷画面遷移処理（サブメニュー）
	 * @return
	 */
	public Class<?> doHmma00800() {

		return Hmma00800Page.class;
	}

	/**
	 * 裏面印刷画面遷移処理（サブメニュー）
	 * @return
	 */
	public Class<?> doHmma00803() {

		return Hmma00803Page.class;
	}

	/**
	 * 差出人の登録画面遷移処理（サブメニュー）
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma00900() {

		return Hmma00900Page.class;
	}

	/**
	 * 業者検索画面遷移処理（サブメニュー）
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma01202() {

		return Hmma01202Page.class;
	}

}
