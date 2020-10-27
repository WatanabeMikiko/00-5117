/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.AfterFollowMailTestReciverDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * アフターフォローメール作成
 * テスト送信先履歴一覧画面
 *
 * @author kakuta
 *
 */
public class Hmma02248Page extends Hmma022Page {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 送信先メールアドレス
	 */
	@SubapplicationScope
	public String afmtrMailAddress;
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 送信先リスト
	 */
	@SubapplicationScope
	public List<AfterFollowMailTestReciverDto> afmtrItems;


/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 送信元リストIndex（これは入力項目ではない）
	 */
	@PageScope
	public Integer afmtrIndex;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02248Logic hmma02248Logic;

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

		afmtrItems = hmma02248Logic.selectMailReciver(this.getHansokuUserDto().getCompanyCd());

		return null;
	}

	/**
	 * 送信元の削除
	 * @return
	 */
	public Class doDelete() throws IOException {

		hmma02248Logic.deleteMailReciver(this);
		afmtrItems = hmma02248Logic.selectMailReciver(this.getHansokuUserDto().getCompanyCd());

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
	 * メルアドリンクonclickのダイナミックプロパティ
	 * @return
	 */
	public String getAfmtrMailAddressLinkOnclick(){

		String ret = null;

		//顧客情報取得
		AfterFollowMailTestReciverDto afmtrDto = this.afmtrItems.get(this.afmtrIndex);
		//顧客詳細（個人）ウインドウの呼び出しJavaScript関数を指定
		ret = "returnSender('" + afmtrDto.getAfmtrMailAddress() + "')";

		return ret;
	}

	/**
	 * 選択ボタンonclickのダイナミックプロパティ
	 * @return
	 */
	public String getAfmtrMailAddressButtonOnclick(){

		return getAfmtrMailAddressLinkOnclick();
	}

	/**
	 * 削除ボタンonclickのダイナミックプロパティ
	 * @return
	 */
	public String getdoDeleteLinkOnclick(){
		return "msDeleteConfirm('hmma02248Form:afmtrItems:" + this.afmtrIndex + ":doDelete');";
	}

	/**
	 *  リストの偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getExpkorowStyleClass() {
		return (this.afmtrIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

}
