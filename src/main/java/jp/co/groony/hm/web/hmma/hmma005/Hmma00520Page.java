/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma005;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.MailSenderDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * メルマガ作成
 * 送信元一覧
 *
 * @author ikemoto
 *
 */
public class Hmma00520Page extends Hmma005Page {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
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
	public List<MailSenderDto> mailSenderItems;


/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 送信元リストIndex（これは入力項目ではない）
	 */
	@PageScope
	public Integer mailSenderIndex;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00520Logic hmma00520Logic;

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

		mailSenderItems = hmma00520Logic.selectMailSender(this.getHansokuUserDto().getCompanyCd());

		return null;
	}

	/**
	 * 送信元の削除
	 * @return
	 */
	public Class doDelete() throws IOException {

		hmma00520Logic.deleteMailSender(this);
		mailSenderItems = hmma00520Logic.selectMailSender(this.getHansokuUserDto().getCompanyCd());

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
	 * アドレスリンクonclickのダイナミックプロパティ
	 * @return
	 */
	public String getmsMailAddressLinkOnclick(){

		String ret = null;

		//顧客情報取得
		MailSenderDto senderDto = this.mailSenderItems.get(this.mailSenderIndex);
		//顧客詳細（個人）ウインドウの呼び出しJavaScript関数を指定
		ret = "returnSender('" + senderDto.getMsMailAddress() + "','" + senderDto.getMsSenderName() + "')";

		return ret;
	}

	/**
	 * 選択ボタンonclickのダイナミックプロパティ
	 * @return
	 */
	public String getmsMailAddressButtonOnclick(){

		String ret = null;

		//顧客情報取得
		MailSenderDto senderDto = this.mailSenderItems.get(this.mailSenderIndex);
		//顧客詳細（個人）ウインドウの呼び出しJavaScript関数を指定
		ret = "returnSender('" + senderDto.getMsMailAddress() + "','" + senderDto.getMsSenderName() + "')";

		return ret;
	}

	/**
	 * 名前リンクonclickのダイナミックプロパティ
	 * @return
	 */
	public String getmsSenderNameLinkOnclick(){

		return getmsMailAddressButtonOnclick();
	}

	/**
	 * 削除ボタンonclickのダイナミックプロパティ
	 * @return
	 */
	public String getdoDeleteLinkOnclick(){
		return "smgDeleteConfirm('hmma00520Form:mailSenderItems:" + this.mailSenderIndex + ":doDelete');";
	}

	/**
	 *  リストの偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getExpkorowStyleClass() {
		return (this.mailSenderIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

}
