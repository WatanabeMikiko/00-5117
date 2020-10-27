/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.MailSenderDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * アンケートメール通知
 * 送信元一覧
 *
 * @author ikemoto
 *
 */
public class Hmma01340Page extends Hmma013Page {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
	/**
	 * 一覧からの遷移ならばtrue
	 *
	 */
	@SubapplicationScope
	public boolean fromListFlg;
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 送信元メールアドレス
	 */
	@SubapplicationScope
	public String msMailAddress;
	/**
	 * 送信元名
	 */
	@SubapplicationScope
	public String msSenderName;
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 送信元リスト
	 */
	@SubapplicationScope
	public List<MailSenderDto> senderItems;


/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 送信元リストIndex（これは入力項目ではない）
	 */
	@PageScope
	public Integer senderIndex;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01340Logic hmma01340Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		senderItems = hmma01340Logic.selectMailSender(this.getHansokuUserDto().getCompanyCd());

		return null;
	}

	/**
	 * 送信元の削除
	 * @return
	 */
	public Class doDelete() throws IOException {

		hmma01340Logic.deleteMailSender(this);
		senderItems = hmma01340Logic.selectMailSender(this.getHansokuUserDto().getCompanyCd());

		return null;
	}

	/**
	 * @return
	 * @throws IOException
	 */
	public Class prerender() throws IOException {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * 選択ボタンonclickのダイナミックプロパティ
	 * @return
	 */
	public String getmsMailAddressButtonOnclick(){

		String ret = null;

		//顧客情報取得
		MailSenderDto senderDto = this.senderItems.get(this.senderIndex);
		//顧客詳細（個人）ウインドウの呼び出しJavaScript関数を指定
		ret = "returnSender('" + senderDto.getMsMailAddress() + "','" + senderDto.getMsSenderName() + "')";

		return ret;
	}

	/**
	 * 名前リンクonclickのダイナミックプロパティ
	 * @return
	 */
	public String getmsSenderNameLinkOnclick(){

		return this.getmsMailAddressButtonOnclick();
	}

	/**
	 * 削除ボタンonclickのダイナミックプロパティ
	 * @return
	 */
	public String getdoDeleteLinkOnclick(){
		return "smgDeleteConfirm('hmma01340Form:senderItems:" + this.senderIndex + ":doDelete');";
	}

	/**
	 *  リストの偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getExpkorowStyleClass() {
		return (this.senderIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * アンケート作成タブのClass
	 * @return　
	 */
	public String getcreateEnqTabClass() {
		if (this.fromListFlg) {
			return "off";
		} else {
			return "stay";
		}
	}
}
