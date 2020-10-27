/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.MailSignatureDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;



/**
 * アンケート署名選択画面
 * @author ootsubo
 *
 */
public class Hmma01371Page extends Hmma013Page {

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
/* 定数		    								*/
/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma013_hmma01371";

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01371Logic hmma01371Logic;

/*----------------------------------------------*/
/* 画面制御										*/
/*----------------------------------------------*/
	/**
	 * 戻り先ページクラス
	 */
	@SubapplicationScope
	public String pageRetClass;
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

	/**
	 * 署名内容
	 */
	@PageScope
	public String sigText;

	/**
	 * 一覧から選択された署名番号
	 */
	@PageScope
	public Integer selSigNo;

	/**
	 * 一覧から選択された署名内容
	 */
	@PageScope
	public String selSigText;
	/**
	 * メール書式
	 */
	@PageScope
	public String senqTextFormat;
	/**
	 * 署名
	 */
	@SubapplicationScope
	@Length(maximum=3000, target="doDecide")
	public String senqFooter;
	/**
	 * 一時フッター内容（書式テキスト用）
	 */
	@SubapplicationScope
	public String senqFooterText;
	/**
	 * 一時フッター内容（書式HTML用）
	 */
	@SubapplicationScope
	public String senqFooterHtml;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 配信日時区分（01310）
	 */
	@SubapplicationScope
	public String senqSendKbn;
	/**
	 * アンケート番号（01310）
	 */
	@SubapplicationScope
	public Integer enqNo4Param;

	/**
	 * 配信先区分
	 */
	@SubapplicationScope
	public String senqTargetKbn;

	/**
	 * 送信元メールアドレス
	 */
	@SubapplicationScope
	public String senqFromMadd;
	/**
	 * 送信元表示名
	 */
	@SubapplicationScope
	public String senqFromName;
	/**
	 * タイトル
	 */
	@SubapplicationScope
	public String senqSubject;
	/**
	 * 配信日(yyyy/MM/dd)
	 */
	@SubapplicationScope
	public Timestamp senqSendDate;
	/**
	 * 配信時間(HH:mm)
	 */
	@SubapplicationScope
	public Timestamp senqSendTime;
	/**
	 * 配信時間(HH:mm)String
	 */
	@SubapplicationScope
	public String senqSendTimeStr;
	/**
	 * メール本文
	 */
	@SubapplicationScope
	public String senqText;
	/**
	 * メール画像アップロードURL
	 */
	@SubapplicationScope
	public String attachFileHtmlImgUrl;

	/**
	 * メール画像アップロード有無
	 */
	@SubapplicationScope
	public boolean attachFileHtmlImgFlg;

	/**
	 * 一時メール内容（書式テキスト用）
	 */
	@SubapplicationScope
	public String senqTextText;

	/**
	 * 一時メール内容（書式HTML用）
	 */
	@SubapplicationScope
	public String senqTextHtml;

	/**
	 * HTML使用画像の一時フォルダ
	 */
	@SubapplicationScope
	public String enqTempDir;

	/**
	 * 都道府県リスト
	 */
	@SubapplicationScope
	public List<FormListDto> schKyaAddCdItems;
	/**
	 * 配信設定（アドレス区分）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> senqTargetTaddItems;
	/**
	 * 配信設定（顧客区分）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> senqTargetKokbnItems;
	/**
	 * 配信設定（性別）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> senqTargetSexItems;
	/**
	 * 配信設定（エリア）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> senqTargetAreaItems;
	/**
	 * 配信設定（職業）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> senqTargetJobItems;
	/**
	 * 配信設定（年代）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> senqTargetGeneItems;
	/**
	 * 配信設定（顧客グループ）リスト
	 */
	@SubapplicationScope
	public List<FormListDto> senqTargetKyaKanriGrpItems;
	/**
	 * 配信設定（アドレス区分）
	 */
	@SubapplicationScope
	public String senqTargetTadd;
	/**
	 * 配信設定（顧客区分）
	 */
	@SubapplicationScope
	public String senqTargetKokbn;
	/**
	 * 配信設定（性別）
	 */
	@SubapplicationScope
	public String senqTargetSex;
	/**
	 * 配信設定（エリア）
	 */
	@SubapplicationScope
	public String senqTargetArea;
	/**
	 * 配信設定（職業）
	 */
	@SubapplicationScope
	public String senqTargetJob;
	/**
	 * 配信設定（年代）
	 */
	@SubapplicationScope
	public String senqTargetGene;
	/**
	 * 配信設定（顧客グループ）
	 */
	@SubapplicationScope
	public String senqTargetKyaKanriGrp;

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

		// 画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		// 署名データ検索
		this.searchSignature();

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
		this.setInfoForLayout();

		return null;
	}

	/**
	 * 署名データ一覧取得処理
	 * @return
	 */
	private void searchSignature() {

		this.signatureItems =
			this.hmma01371Logic.selectSignature( this.hansokuUserDto.getCompanyCd() );
	}
	/**
	 * 親画面に渡すメンバを設定する
	 * @author Administrator
	 *
	 */
	public Class doSelSig() {

		if( false == GrStr.isBlank( this.senqSendTimeStr ) ) {
			this.senqSendTime = GrDate.strToTimestamp( "1970/01/01 " + this.senqSendTimeStr, "yyyy/MM/dd HH:mm" );
		}

		if( null == this.signatureItems
				|| 1 > this.signatureItems.size() ) {
			return null;
		}

		MailSignatureDto mailSignatureDto =
			this.signatureItems.get( this.signatureIndex );

		if( null != mailSignatureDto ) {
			this.selSigNo = mailSignatureDto.getSigNo();
			this.selSigText = mailSignatureDto.getSigText();
		}

		if( null != this.selSigNo ) {
			this.senqFooter = this.selSigText;
			if( HmConst.SMG_SEND_FORMAT_TEXT.equals(this.senqTextFormat) ){
				this.senqFooterText = this.selSigText;
			}else{
				this.senqFooterHtml = "<br/>"+this.selSigText.replace("\n", "<br/>");
			}
		}

		if( true == HMMA01313_VIEWID.equals( this.pageRetClass ) ) {
			return Hmma01313Page.class;
		} else {
			if( true == GrFile.getFnameFromUrl( this.previousViewId ).equals( HMMA01313_VIEWID ) ) {
				return Hmma01313Page.class;
			} else {
				return null;
			}
		}
	}

	/**
	 * キャンセル
	 * @return
	 */
	public Class doCancel() {

		if( false == GrStr.isBlank( this.senqSendTimeStr ) ) {
			this.senqSendTime = GrDate.strToTimestamp( "1970/01/01 " + this.senqSendTimeStr, "yyyy/MM/dd HH:mm" );
		}

		if( true == HMMA01313_VIEWID.equals( this.pageRetClass ) ) {
			return Hmma01313Page.class;
		} else {
			if( true == GrFile.getFnameFromUrl( this.previousViewId ).equals( HMMA01313_VIEWID ) ) {
				return Hmma01313Page.class;
			} else {
				return null;
			}
		}
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * 行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getsignaturerowStyleClass() {

		return HmConst.CLASS_ODD;
	}

	/**
	 * 署名リンクonclickのダイナミックプロパティ
	 * @return
	 */
	public String getselSigOnclick(){

		String ret = null;

		//署名取得
		MailSignatureDto mailSignatureDto =
			this.signatureItems.get( this.signatureIndex );

		//署名ウインドウの呼び出しJavaScript関数を指定
		ret = "returnSignature('" + mailSignatureDto.getSigText() + "')";

		ret = ret.replace( "\r\n", "\n" );
		ret = ret.replace( "\n", "#&#" );

		return ret;
	}


	/**
	 * 署名リンクonclickのダイナミックプロパティ
	 * @return
	 */
	public String getsigNameLinkOnclick(){

		return getselSigOnclick();
	}

	/**
	 * 署名内容onclickのダイナミックプロパティ
	 * @return
	 */
	public String getSigTextOnclick(){

		return getselSigOnclick();
	}



/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/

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
