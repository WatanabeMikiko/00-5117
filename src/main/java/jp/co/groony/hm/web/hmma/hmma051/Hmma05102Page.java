/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma051;

import java.io.IOException;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;
import javax.mail.MessagingException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CHanyouMastDto;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 行動区分設定
 * @author ootsubo
 *
 */
public class Hmma05102Page extends Hmma051Page {

/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma05102Logic hmma05102Logic;

/*----------------------------------------------*/
/* 一覧表示項目 								*/
/*----------------------------------------------*/
	/**
	 * 行動区分リスト
	 */
	@PageScope
	public List<CHanyouMastDto> actionKbnItems;

	/**
	 * 行動区分リスト インデックス
	 */
	@PageScope
	public int actionKbnIndex;

	/**
	 * 行動区分名称
	 */
	@Required( target="doUpdate" )
	@Length( maximum=100, target="doUpdate" )
	public String itemName;

	/**
	 * 表示順序
	 */
	@Required( target="doUpdate" )
	@NumberConverter( pattern="#,###,##0", target="doUpdate" )
	public Integer dspOrder;

/*----------------------------------------------*/
/* 入力項目		 								*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 制御項目 									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* ajax処理パラメータ							*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 保持項目										*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() throws Exception, IOException, MessagingException {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面に表示する情報を取得
		this.settingDispData();

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() throws Exception {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * 画面に表示する情報を取得
	 *
	 */
	private void settingDispData() {

		// 行動区分リスト取得
		this.actionKbnItems =
			this.hmma05102Logic.getActionKbnList( this.getHansokuUserDto().getCompanyCd(), HmConst.CHCD_ACTION_KBN );

	}

	/**
	 * 新規追加ボタン押下時処理
	 *
	 */
	public void doAddNew() {

		this.actionKbnItems.add( this.actionKbnItems.size(), new CHanyouMastDto() );
	}

	/**
	 * 更新ボタン押下時処理
	 *
	 */
	public void doUpdate() {

		int cnt = this.hmma05102Logic.updateActionKbn( this );

		Object[] args = { cnt };
		FacesMessageUtil.addInfoMessage( "Iapp0002", args );
	}

	/**
	 * 削除ボタン押下時処理
	 *
	 */
	public void doDelete() {

		int cnt = this.hmma05102Logic.deleteActionKbn( this );

		Object[] args = { cnt };
		FacesMessageUtil.addInfoMessage( "Iapp0001", args );
	}

/*----------------------------------------------*/
/* ajax処理										*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/
	/**
	 * ToDoトップ画面へ遷移
	 */
	public Class doHmma05100() {

		return Hmma05100Page.class;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 新規追加項目かどうかの判断
	 * @return
	 */
	public boolean isNewActionKbn() {

		if( null != this.actionKbnItems && 0 < this.actionKbnItems.size() ) {

			CHanyouMastDto cHanyouMastDto =
				this.actionKbnItems.get( this.actionKbnIndex );

			if( null == cHanyouMastDto.getItemCd() ) {
				return true;
			} else {
				return false;
			}

		} else {
			return false;
		}
	}
}
