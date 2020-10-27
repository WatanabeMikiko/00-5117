/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Hashtable;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.EnqTemplateDto;
import jp.co.groony.hm.dto.FormListDto;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * メールテンプレート詳細
 * @author ikemoto
 *
 */
public class Hmma01395Page extends Hmma013Page {

	/**
	 * アンケート番号
	 */
	@SubapplicationScope
	public Integer enqNo4Param;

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
	 * アドレス区分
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
	 * 配信日時区分（ラジオボタン）
	 */
	@SubapplicationScope
	public String senqSendKbn;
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
	 * フッター
	 */
	@SubapplicationScope
	public String senqFooter;

	/**
	 * 顧客グループコード
	 */
	@SubapplicationScope
	public String senqTargetKyaKanriGrp;
	/**
	 * 顧客グループリスト
	 */
	@SubapplicationScope
	public List<FormListDto> senqTargetKyaKanriGrpItems;

	/**
	 * ANDまたはOR
	 */
	@SubapplicationScope
	public String schAndor;

	/**
	 * キーワード
	 */
	@SubapplicationScope
	public String schKyaKeyWord;
/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01395Logic hmma01395Logic;

/*----------------------------------------------*/
/* 表示項目										*/
/*----------------------------------------------*/
	/**
	 * テンプレート名
	 */
	@PageScope
	public String enqtName;

	/**
	 * タイトル
	 */
	@PageScope
	public String enqtTitle;

	/**
	 * 添付ファイル名
	 * 画面表示用
	 */
	@PageScope
	public String refAttachFileName;

	/**
	 * 添付ファイル名リストインデックス
	 */
	public int refAttachFileNameIndex;

	/**
	 * 添付ファイル名リスト
	 * 画面表示用
	 */
	@SubapplicationScope
	public List<String> refAttachFileNameItems;

	/**
	 * 本文
	 */
	@SubapplicationScope
	public String enqtText;

	/**
	 * フッタ
	 */
	@SubapplicationScope
	public String enqtFooter;

/*----------------------------------------------*/
/* 保持・画面制御項目							*/
/*----------------------------------------------*/
	/**
	 * メールテンプレ番号
	 * ※一覧画面からGETで受け取る
	 */
	@SubapplicationScope
	public Integer enqtNo;

	/**
	 * 参照対象のテンプレDTO
	 */
	@SubapplicationScope
	public EnqTemplateDto enqtDto;

	/**
	 * 選択された添付ファイルのインデックス
	 * GETで受け取る
	 */
	@SubapplicationScope
	public Integer selAttachIdx;



	/**
	 * テンプレート情報（更新用）
	 */
	@SubapplicationScope
	public List<EnqTemplateDto> enqtDtoForUpdItems;

/*----------------------------------------------*/
/* 保持項目(送信画面01606の情報)				*/
/*----------------------------------------------*/

	/**
	 * 件名
	 */
	@SubapplicationScope
	public String subject;

	/**
	 * 本文
	 */
	@SubapplicationScope
	public String smdText;

	/**
	 * 署名
	 */
	@SubapplicationScope
	public String signature;

	/**
	 * 添付ファイル名リスト
	 */
	@SubapplicationScope
	public List<String> attachFileNameItems;

	/**
	 * 添付ファイル名ハッシュテーブル
	 */
	@SubapplicationScope
	public Hashtable<String, Integer> attachFileNameHt;

	/**
	 * 添付ファイルリスト連番
	 */
	@SubapplicationScope
	public int attachIdx;

	/**
	 * メールテンプレート番号
	 */
	@SubapplicationScope
	public Integer refEnqtNo;

	/**
	 * サブウインドウの戻り先
	 */
	@SubapplicationScope
	public String windowRetPage;
	/**
	 * 個別指定顧客ウインドウに渡すアンケート番号
	 */
	@SubapplicationScope
	public Integer enqNo4Winp;

	/**
	 * アンケート公開タイプ
	 * (01320から引き継ぎ)
	 */
	@SubapplicationScope
	public String enqOpenType;
	/**
	 * アンケート送信対象クライアント
	 * (01320から引き継ぎ)
	 */
	@SubapplicationScope
	public String enqSendClient;
	/**
	 * 背景色
	 */
	@SubapplicationScope
	public String bgcolfield;
	/**
	 * フォント色
	 */
	@SubapplicationScope
	public String fontcolfield;
	/**
	 * ボーダー色
	 */
	@SubapplicationScope
	public String bdcolfield;

	//アンケートフォームまで戻った時用の編集内容保存
	@SubapplicationScope
	public String backSenqFromMadd;
	@SubapplicationScope
	public String backSenqFromName;
	@SubapplicationScope
	public String backSenqSubject;
	@SubapplicationScope
	public Timestamp backSenqSendDate;
	@SubapplicationScope
	public Timestamp backSenqSendTime;
	@SubapplicationScope
	public String backSenqText;
	@SubapplicationScope
	public String backSenqFooter;
	@SubapplicationScope
	public String backSenqSendKbn ;
	@SubapplicationScope
	public String backSenqTargetKokbn;
	@SubapplicationScope
	public String backSenqTargetTadd;
	@SubapplicationScope
	public String backSenqTargetSex;
	@SubapplicationScope
	public String backSenqTargetArea;
	@SubapplicationScope
	public String backSenqTargetJob;
	@SubapplicationScope
	public String backSenqTargetGene;
	@SubapplicationScope
	public String backSenqTargetKyaKanriGrp;
	@SubapplicationScope
	public String backSchAndor;
	@SubapplicationScope
	public String backSchKyaKeyWord;
	@SubapplicationScope
	public String backEnqName;
	@SubapplicationScope
	public String backSenqTargetKbnName;
	@SubapplicationScope
	public String backSenqTextFormat;
	@SubapplicationScope
	public String backSenqTextText;
	@SubapplicationScope
	public String backSenqFooterText;
	@SubapplicationScope
	public String backSenqTextHtml;
	@SubapplicationScope
	public String backSenqFooterHtml;
	@SubapplicationScope
	public boolean backSenqTargetKbnKokyakuFlg;
	@SubapplicationScope
	public boolean backSenqTargetKbnIndividualFlg;

	/**
	 * テンプレートDTO
	 * ※親画面に返す
	 */
	@SubapplicationScope
	public EnqTemplateDto refEnqtDto;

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

		//テンプレート情報の取得
		this.enqtDtoForUpdItems = new ArrayList<EnqTemplateDto>();
		this.enqtDtoForUpdItems.add(this.hmma01395Logic.selectEnqt(this.enqtNo));


		// テンプレ情報取得
		this.enqtDto =
			this.hmma01395Logic.selectEnqt( this.enqtNo );

		// ページにセット
		this.setPageInfo();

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
	 * 添付ファイルダウンロード処理
	 * @throws IOException
	 */
	public Class doAttachProc() throws IOException {

		this.selAttachIdx = this.refAttachFileNameIndex;

		if( null == this.refAttachFileNameItems ||
				0 >= this.refAttachFileNameItems.size() ) {
			throw new SRuntimeException( "Iapp1168" );
		}

		if( null == this.enqtDto ) {
			this.enqtDto =
				this.hmma01395Logic.selectEnqt( this.enqtNo );
		}
		if( null == this.enqtDto ) {
			throw new SRuntimeException( "Iapp1168" );
		}

		String fileName = this.refAttachFileNameItems.get( this.selAttachIdx );

		String attachFilePath =
    		this.hmProp.rPropStr( HmConst.HM_DATA_ROOTDIR_PROPKEY ) +
    		File.separator +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			this.hansokuUserDto.getCompanyCd() +
			File.separator +
			HmConst.MAIL_FOLDER_NAME +
			File.separator +
			HmConst.MPT_FOLDER_NAME +
			File.separator +
			this.enqtDto.getEnqtNo();

		try {
			File fileToDownload = new File( attachFilePath + File.separator + fileName );
			new FileInputStream( fileToDownload );
		} catch( FileNotFoundException e ) {
			throw new SRuntimeException( "Iapp1168" );
		}

		this.dlFile( fileName, attachFilePath );

		return Hmma01395Page.class;
	}

	/**
	 * テーブルDTOからページ情報を設定する
	 */
	public void setPageInfo() throws IOException {

		this.enqtName = this.enqtDto.getEnqtName();
		this.enqtTitle = this.enqtDto.getEnqtTitle();
		if( null != this.enqtDto.getEnqtImage() ) {

			List<String> attachList =
				Arrays.asList( this.enqtDto.getEnqtImage().split(",") );
			this.refAttachFileNameItems = new ArrayList<String>();
			for( String fileName : attachList ) {
				this.refAttachFileNameItems.add( fileName );
			}
		} else {
			this.refAttachFileNameItems = null;
		}
		this.enqtText = this.enqtDto.getEnqtText();
		this.enqtFooter = this.enqtDto.getEnqtFooter();
	}

/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/
	/**
	 * 一覧画面遷移ボタン
	 * @return
	 */
	public Class goHmma01394() {

		return Hmma01394Page.class;
	}

	/**
	 * 編集画面に戻る
	 *
	 * @return
	 */
	public Class doHmma01313() {

		this.refEnqtDto = enqtDto;

		return Hmma01313Page.class;
	}


/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * 添付ファイル一覧のオンクリックイベント
	 * @return
	 */
	public String getattachProcLinksOnclick() {
		return 	"linkSubmit('hmma01395Form:refAttachFileNameItems:" + this.refAttachFileNameIndex + ":doAttachProc');";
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

	/**
	 * メール形式 text を示す
	 */
	public boolean isTextMail() throws IOException {

		if( null == this.enqtDto ) {
			this.enqtDto =
				this.hmma01395Logic.selectEnqt( this.enqtNo );
		}

		if( null == this.enqtDto ) {
			return true;
		}

		if( true == "1".equals( this.enqtDto.getEnqtTextFormat() ) ) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * メール形式 html を示す
	 */
	public boolean isHtmlMail() throws IOException {

		if( null == this.enqtDto ) {
			this.enqtDto =
				this.hmma01395Logic.selectEnqt( this.enqtNo );
		}

		if( null == this.enqtDto ) {
			return false;
		}

		if( true == "1".equals( this.enqtDto.getEnqtTextFormat() ) ) {
			return false;
		} else {
			return true;
		}
	}
}
