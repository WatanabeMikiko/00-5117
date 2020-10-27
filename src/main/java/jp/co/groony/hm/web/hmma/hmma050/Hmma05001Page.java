/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma050;

import java.io.IOException;
import java.util.List;

import javax.mail.MessagingException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GadgetDto;
import jp.co.groony.hm.logic.HmMailProAppLogic;

import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * ガジェット追加
 * @author ootsubo
 *
 */
public class Hmma05001Page extends Hmma050Page {

/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma05001Logic hmma05001Logic;

	/**
	 * ジョイントメールアプリに関する共通ロジック
	 */
	public transient HmMailProAppLogic hmMailProAppLogic;

/*----------------------------------------------*/
/* 表示項目 									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 一覧表示項目 								*/
/*----------------------------------------------*/
	/**
	 * ガジェットリスト
	 */
	@SubapplicationScope
	public List<GadgetDto> gadgetItems;

	/**
	 * ガジェットリスト連番
	 */
	public int gadgetIndex;

	/**
	 * ガジェットコード
	 */
	public String gadgetCd;

	/**
	 * ガジェット名称
	 */
	public String gadgetName;

	/**
	 * ガジェット備考
	 */
	public String gadgetNote;

/*----------------------------------------------*/
/* 制御項目 									*/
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

		// 画面に表示する情報を取得
		this.settingDispData();

		return null;
	}

	/**
	 * 画面に表示する情報を取得
	 *
	 */
	public void settingDispData() {

		// ガジェットリストを取得
		this.gadgetItems =
			this.hmma05001Logic.getGadgetList(
					this.getHansokuUserDto().getCompanyCd(),
					this.getHansokuUserDto().getHaUserId()
					);
	}

	/**
	 * ガジェット追加処理
	 *
	 */
	public void doAddGadget() {

		if( null != this.gadgetItems
				&& 0 < this.gadgetItems.size() ) {

			GadgetDto gadgetDto =
				this.gadgetItems.get( this.gadgetIndex );

			this.hmma05001Logic.doAddGadget( this, gadgetDto );
		}
	}




/*----------------------------------------------*/
/* ajax処理										*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/
	/**
	 * ポータルへの遷移
	 */
	public Class doHmma05000() {

		return Hmma05000Page.class;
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
	 * ガジェット追加済み・未追加による表示項目の切り替え
	 */
	public boolean isAdded() {

		if( null != this.gadgetItems
				&& 0 < this.gadgetItems.size() ) {

			GadgetDto gadgetDto =
				this.gadgetItems.get( this.gadgetIndex );

			return gadgetDto.isAdd_flg();

		} else {

			return false;
		}
	}

	/**
	 * 新着メールガジェットの設定
	 */
	public boolean isNewMailGadget() {

		if( null != this.gadgetItems
				&& 0 < this.gadgetItems.size() ) {

			GadgetDto gadgetDto =
				this.gadgetItems.get( this.gadgetIndex );

			if( true == HmConst.GADGET_CD_NEWMAIL.equals( gadgetDto.getGadgetCd() ) ) {
				return true;
			}
		}

		return false;
	}

	/**
	 * ジョイントメールアカウントが登録されているかどうか
	 * @return
	 */
	public boolean isAddedMailAccount() {

		List<FormListDto> list =
			this.hmMailProAppLogic.getMpaList( this.hansokuUserDto.getCompanyCd() );

		if( 0 < list.size() ) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * RSSガジェットの設定
	 */
	public boolean isRssGadget() {

		if( null != this.gadgetItems
				&& 0 < this.gadgetItems.size() ) {

			GadgetDto gadgetDto =
				this.gadgetItems.get( this.gadgetIndex );

			if( true == HmConst.GADGET_CD_RSS.equals( gadgetDto.getGadgetCd() ) ) {
				return true;
			}
		}

		return false;
	}
}
