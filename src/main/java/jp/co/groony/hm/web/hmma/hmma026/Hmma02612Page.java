/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma026;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.NewsLetterSenderDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * ニュースレター
 * 送信元一覧
 *
 * @author shirokawa
 *
 */
public class Hmma02612Page extends Hmma026Page {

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
	public String nlsMailAddress;
	/**
	 * 送信元名
	 */
	@SubapplicationScope
	public String nlsSenderName;
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 送信元リスト
	 */
	@SubapplicationScope
	public List<NewsLetterSenderDto> nlmailSenderItems;


/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 送信元リストIndex（これは入力項目ではない）
	 */
	@PageScope
	public Integer nlmailSenderIndex;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02612Logic hmma02612Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma026_hmma02612";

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

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		nlmailSenderItems = hmma02612Logic.selectMailSender(this.getHansokuUserDto().getCompanyCd());

		return null;
	}

	/**
	 * 送信元の削除
	 * @return
	 */
	public Class doDelete() throws IOException {

		hmma02612Logic.deleteMailSender(this);
		nlmailSenderItems = hmma02612Logic.selectMailSender(this.getHansokuUserDto().getCompanyCd());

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
	 *  リストの偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getExpkorowStyleClass() {
		if (nlmailSenderIndex != null) {
			return (this.nlmailSenderIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
		} else {
			return "";
		}
	}

	/**
	 * 選択ボタンonclickのダイナミックプロパティ
	 * @return
	 */
	public String getnlsMailAddressButtonOnclick(){

		String ret = null;

		//顧客情報取得
		NewsLetterSenderDto senderDto = this.nlmailSenderItems.get(this.nlmailSenderIndex);
		//顧客詳細（個人）ウインドウの呼び出しJavaScript関数を指定
		ret = "returnSender('" + senderDto.getNlsMailAddress() + "','" + senderDto.getNlsSenderName() + "')";

		return ret;
	}

	/**
	 * 送信者名onclickのダイナミックプロパティ
	 * @return
	 */
	public String getnlsSenderNameLinkOnclick() {
		return getnlsMailAddressButtonOnclick();
	}



	/**
	 * 削除ボタンonclickのダイナミックプロパティ
	 * @return
	 */
	public String getdoDeleteLinkOnclick(){
		return "nlDeleteConfirm('hmma02612Form:nlmailSenderItems:" + this.nlmailSenderIndex + ":doDelete');";
	}

}
