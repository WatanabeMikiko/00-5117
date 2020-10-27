package jp.co.groony.hm.web.hmma.hmma090;

import java.sql.Time;
import java.sql.Timestamp;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.Email;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.SalesCompleteEmailAddressDto;
import jp.co.groony.util.GrDate;

/**
 * 売上レポートメール設定
 * @author shirokawa
 */
public class Hmma09012Page extends Hmma090Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * メールアドレス（追加用）
	 */
	@Required(target="doInsert")
	@Length(maximum=50, target="doInsert")
	@Email(pattern=HmConst.EMAIL_VALIDATOR_PATTERN, target="doInsert")
	@PageScope
	public String emailForIns;

	/**
	 * メール送信時刻（追加用）
	 */
	@Required(target="doInsert")
	@TimestampConverter(pattern="HH:mm", target="doInsert")
	@PageScope
	public Timestamp mailSendTimeForIns;

	/**
	 * 売上レポートメール設定リスト
	 */
	@PageScope
	public List<SalesCompleteEmailAddressDto> salesCompleteEmailAddressItems;
	/**
	 * 売上レポートメール設定リストインデックス
	 */
	@PageScope
	public int salesCompleteEmailAddressIndex;
	/**
	 * 売上レポートメール設定リスト項目（メールアドレス）
	 */
	@PageScope
	public String email;
	/**
	 * 売上レポートメール設定リスト項目（メール送信時刻）
	 */
	@PageScope
	@DateTimeConverter(pattern="HH:mm")
	public Time mailSendTime;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma09012Logic hmma09012Logic;
	/**
	 * 画面ID
	 */
	//private static final String PAGE_ID = "hmma_hmma090_hmma09012";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		//if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
		//	throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		//}

		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		this.setAuthority();

		//売上レポートメール設定リストの取得
		this.salesCompleteEmailAddressItems = this.hmma09012Logic.getSalesCompleteEmailAddressList(this.getHansokuUserDto().getCompanyCd());

		return null;
	}

	/**
	 * 追加
	 */
	public Class<?> doInsert(){

		if(this.hmma09012Logic.getSalesCompleteEmailAddress(this.getHansokuUserDto().getCompanyCd(), this.emailForIns, GrDate.timestampToTime(this.mailSendTimeForIns))
				!= null) {
			Object[] args = {"追加"};
			FacesMessageUtil.addWarnMessage("Wapp1916", args);
			return null;
		}

		//登録
		this.hmma09012Logic.insertSalesCompleteEmailAddress(this.getHansokuUserDto().getCompanyCd(), this.emailForIns, GrDate.timestampToTime(this.mailSendTimeForIns), this.getHansokuUserDto().getHaUserId());

		//入力領域のクリア
		this.emailForIns = null;
		this.mailSendTimeForIns = null;

		return null;
	}

	/**
	 * 削除
	 * @return
	 */
	public Class<?> doDelete() {

		//削除
		this.hmma09012Logic.deleteSalesCompleteEmailAddress(this.salesCompleteEmailAddressItems.get(this.salesCompleteEmailAddressIndex));

		return null;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

	}

/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

	/**
	 * Itemsの削除ボタンのonclickイベント
	 * @return
	 */
	public String getSalesCompleteEmailAddressDeleteLinkOnclick(){
		return "linkSubmit('includeChildBody:hmma09012Form:salesCompleteEmailAddressItems:" + this.salesCompleteEmailAddressIndex + ":doDelete');";
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getRowStyleClass() {

		String ret = "";

		//奇数行
		if((this.salesCompleteEmailAddressIndex + 1) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

		return ret;
	}

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

}
