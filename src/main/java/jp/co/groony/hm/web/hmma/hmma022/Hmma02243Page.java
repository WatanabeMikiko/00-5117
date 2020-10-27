/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.AfterFollowMailTemplateDao;
import jp.co.groony.hm.dto.AfterFollowMailTemplateDto;
import jp.co.groony.hm.web.hmma.hmma025.Hmma02500Page;
import jp.co.groony.util.GrFile;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * テンプレート詳細画面ページクラス
 * @author kakuta
 *
 */
public class Hmma02243Page extends Hmma022Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * アフターフォローメールテンプレート番号
	 */
	@SubapplicationScope
	public Integer afmtNo;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * テンプレート名
	 */
	@PageScope
	public String afmtName;

	/**
	 * 添付ファイルフラグ
	 */
	@PageScope
	public boolean afmtFileFlag;

	/**
	 * タイトル
	 */
	@PageScope
	public String afmtTitle;

	/**
	 * 本文
	 */
	@SubapplicationScope
	public String afmtText;

	/**
	 * 登録日付
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp regDate;

	/**
	 * 添付ファイル名
	 */
	@SubapplicationScope
	public String attachFileName;

	/**
	 * 添付ファイル名リストインデックス
	 */
	public int attachFileNameIndex;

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
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 分析開始日
	 */
	@TimestampConverter(pattern="yyyy/MM/dd")
	@SubapplicationScope
	public Timestamp analyzeSta;

	/**
	 * 分析終了日
	 */
	@TimestampConverter(pattern="yyyy/MM/dd")
	@SubapplicationScope
	public Timestamp analyzeEnd;

	/**
	 * テンプレート情報（更新用）
	 */
	@SubapplicationScope
	public List<AfterFollowMailTemplateDto> afmtDtoForUpdItems;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 添付ファイル処理フラグ
	 * ※trueの場合initialize実行時に添付ファイルをダウンロードする
	 */
	public boolean attachProcFlg;

	/**
	 * 選択された添付ファイルのリスト内インデックス
	 */
	public int selAttachIdx;

	/**
	 * メール本文のPREタグ表示有無フラグ
	 * 書式がテキストならば改行を表示するためPREタグを表示する
	 */
	@PageScope
	public boolean preFlg;
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma02243Logic hmma02243Logic;

	/**
	 * アフターフォローメールテンプレートDAO
	 */
	public AfterFollowMailTemplateDao afmtDao;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma022_hmma02243";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 変更画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, 
			properties="afmtDtoForUpdItems,schAfmtName,pageNum02241,sortType02241,pageLimit02241,afmtNo")
	public Class doHmma02244() {

		//変更画面に遷移
		return Hmma02244Page.class;
	}

	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面入力パラメータチェック
		if(null == this.afmtNo) throw new Exception(this.labelHelper.getLabelValue("E0000001"));

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		// 添付ファイルダウンロード
		if( true == this.attachProcFlg ) {
			this.attachProc();
			this.attachProcFlg = false;
			return null;
		}

		//メルマガテンプレート情報の取得
		this.afmtDtoForUpdItems = new ArrayList<AfterFollowMailTemplateDto>();
		this.afmtDtoForUpdItems.add(this.afmtDao.selectById(this.afmtNo));

		//ページにセット
		this.setInitPageInfo();

		//PREタグの表示有無
		if (HmConst.AFM_FORMAT_TEXT.equals(this.afmtDtoForUpdItems.get(0).getAfmtTextFormat())) {
			this.preFlg = true;
		}

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		this.setAuthority();

		return null;
	}

	/**
	 * [RFM分析]ページ遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties = "analyzeStaRedirect,analyzeEndRedirect")
	public Class doHmma02500() {

		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);

		//分析開始・終了年月日を引き継ぐためリダイレクトスコープに入れてから遷移する
		this.analyzeStaRedirect = this.analyzeSta;
		this.analyzeEndRedirect = this.analyzeEnd;

		return Hmma02500Page.class;
	}

	/**
	 * 画面情報の初期設定
	 */
	private void setInitPageInfo() throws IOException {

		//画面情報の初期設定
		this.afmtName = this.afmtDtoForUpdItems.get(0).getAfmtName();
		this.afmtFileFlag = this.afmtDtoForUpdItems.get(0).isAfmtFileFlag();
		this.afmtTitle = this.afmtDtoForUpdItems.get(0).getAfmtTitle();
		this.afmtText = this.afmtDtoForUpdItems.get(0).getAfmtText();
		this.regDate = this.afmtDtoForUpdItems.get(0).getRegDate();

		//添付ファイルの参照
		if (this.afmtFileFlag) {

			this.attachFileNameItems = new ArrayList<String>();
			this.attachFileNameHt = new Hashtable<String, Integer>();
			String td =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.COMPANY_FOLDER_NAME + File.separator +
				this.getHansokuUserDto().getCompanyCd() + File.separator +
				HmConst.AFMT_FOLDER_NAME + File.separator + this.afmtNo.toString() +
				File.separator + HmConst.AFM_IMGTEMP_FOLDER_NAME;


			// ファイル名
			String fileName = "";

			List<File> dList = GrFile.getFileListSortByTime( td, false );
			for(File mgDir : (List<File>) dList){
				//フォルダ内のファイルを取得
				List<File> fList = GrFile.getFileListInDir( td + File.separator + mgDir.getName());
				for(File mgFile : (List<File>) fList){
					fileName = mgFile.getName();
					// 画面表示用のファイル名リスト
					this.attachFileNameItems.add( fileName );
					// ハッシュテーブルでファイル名と連番を保持(送信時に添付ファイルのパスを判断するため)
					this.attachFileNameHt.put( fileName, new Integer(mgDir.getName()) );
				}
				// リストの連番
				this.attachIdx = new Integer(mgDir.getName());
			}

		}
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 添付ファイルダウンロード処理
	 * @throws IOException
	 */
	protected void attachProc() throws IOException {

		if( null == this.attachFileNameItems ||
				0 >= this.attachFileNameItems.size() ) {
			return;
		}

		String fileName = this.attachFileNameItems.get( this.selAttachIdx );
		Integer idx = this.attachFileNameHt.get( fileName );

		String attachFilePath =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			this.getHansokuUserDto().getCompanyCd() + File.separator +
			HmConst.AFMT_FOLDER_NAME + File.separator +
			this.afmtNo.toString() + File.separator +
			HmConst.AFM_IMGTEMP_FOLDER_NAME + File.separator + idx;

		this.dlAttachFile( fileName, attachFilePath );
	}

	/**
	 * 添付ファイル一覧ダイナミックプロパティ
	 */
	public String getOpenAttachHref() throws IOException {

		return "hmma02243.html?afmtNo=" + this.afmtNo + "&attachProcFlg=true" + "&selAttachIdx=" + this.attachFileNameIndex;
	}

}
