/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma007;

import java.io.IOException;
import java.sql.Timestamp;

import jp.co.groony.hm.dto.MailSignatureDto;
import jp.co.groony.util.GrDate;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;



/**
 * メルマガ署名選択画面
 * @author ikemoto
 *
 */
public class Hmma00705Page extends Hmma007Page {

/*----------------------------------------------*/
/* パラメータ		    								*/
/*----------------------------------------------*/

	/**
	 * 選択された署名番号
	 */
	@SubapplicationScope
	public Integer selectedMmsNo;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00705Logic hmma00705logic;

/*----------------------------------------------*/
/* 検索条件項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面項目										*/
/*----------------------------------------------*/
	/**
	 * 署名名称
	 */
	@PageScope
	@Required(target="doRegSig")
	@Length(maximum=100, target="doRegSig")
	public String mmsName;

	/**
	 * 署名内容
	 */
	@PageScope
	@Required(target="doRegSig")
	@Length(maximum=4000, target="doRegSig")
	public String mmsText;

/*----------------------------------------------*/
/* 保持項目
/*----------------------------------------------*/
	/**
	 * 更新日付
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm:ss.SSS")
	public Timestamp updDate;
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

		//編集
		if (selectedMmsNo != null) {
			MailSignatureDto dto =
				hmma00705logic.getSig( this.getHansokuUserDto().getCompanyCd(), selectedMmsNo);
			this.mmsName = dto.getSigName();
			this.mmsText = dto.getSigText();
			this.updDate = dto.getTimestamp();
		} else {
			this.updDate = GrDate.getSysTimestamp();
		}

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
//		super.prerender();
		this.clearMessages();

		return null;
	}


	/**
	 * 登録
	 * @return
	 */
	public Class doRegSig() throws IOException {
		hmma00705logic.regSig(this);

		return Hmma00704Page.class;
	}

	/**
	 * 戻る
	 * @return
	 */
	public Class doCancel() throws IOException {

		return Hmma00704Page.class;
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

		return null;
	}
}
