/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.MailSignatureDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 署名選択画面
 * @author kakukta
 *
 */
public class Hmma02247Page extends Hmma022Page {

/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02247Logic hmma02247Logic;

/*----------------------------------------------*/
/* 検索条件項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 一覧項目										*/
/*----------------------------------------------*/
	/**
	 * 署名一覧のインデックス
	 */
	public int signatureIndex;

	/**
	 * 署名一覧リスト
	 */
	@PageScope
	public List<MailSignatureDto> signatureItems;

	/**
	 * 署名名称
	 */
	@PageScope
	public String sigName;

	/** /**
	 * 署名内容
	 */
	@PageScope
	public String sigText;

	/**
	 * 署名内容（画面表示用）
	 */
	@PageScope
	public String mmsTextView;

	/**
	 * 選択された署名番号
	 */
	@SubapplicationScope
	public Integer selectedSigNo;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 署名データ検索
		this.signatureItems =
			this.hmma02247Logic.selectSignature( this.hansokuUserDto.getCompanyCd() );

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.clearMessages();

		return null;
	}

	/**
	 * 署名の削除
	 * @return
	 */
	public Class doDelete() throws IOException {

		MailSignatureDto mmsDto = this.signatureItems.get(this.signatureIndex);

		hmma02247Logic.deleteSignature(this.getHansokuUserDto().getCompanyCd(), mmsDto.getSigNo());

		// 署名データ検索
		this.signatureItems =
			this.hmma02247Logic.selectSignature( this.hansokuUserDto.getCompanyCd() );

		return null;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

	/**
	 * 署名リンクonclickのダイナミックプロパティ
	 * @return
	 */
	public String getsigNameLinkOnclick(){

		String ret = null;

		//署名取得
		MailSignatureDto mmsDto = this.signatureItems.get(this.signatureIndex);
		//署名ウインドウの呼び出しJavaScript関数を指定
		ret = "returnSignature('" + mmsDto.getSigText() + "')";

		ret = ret.replace( "\r\n", "\n" );
		ret = ret.replace( "\n", "#&#" );

		return ret;
	}

	/**
	 * 選択ボタンonclickのダイナミックプロパティ
	 * @return
	 */
	public String getsigNameButtonOnclick(){

		return this.getsigNameLinkOnclick();
	}

	/**
	 * 署名内容onclickのダイナミックプロパティ
	 * @return
	 */
	public String getsigTextOnclick(){

		return this.getsigNameLinkOnclick();
	}

	/**
	 *  リストの偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getExpkorowStyleClass() {
		return (this.signatureIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return null;
	}
}
