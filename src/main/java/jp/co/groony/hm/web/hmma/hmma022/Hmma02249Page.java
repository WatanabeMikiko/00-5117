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
import jp.co.groony.hm.dto.AfterFollowMailTemplateDto;
import jp.co.groony.hm.web.hmma.hmma025.Hmma02500Page;
import jp.co.groony.util.GrFile;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * アフターフォロー分析
 * テンプレートの詳細
 *
 * @author kakuta
 *
 */
public class Hmma02249Page extends Hmma022Page {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * テンプレート名
	 */
	@PageScope
	public String afmtName;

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
	public String tempattachFileName;

	/**
	 * 添付ファイル名リストインデックス
	 */
	@SubapplicationScope
	public int tempattachFileNameIndex;

	/**
	 * 添付ファイル名リスト
	 */
	@SubapplicationScope
	public List<String> tempattachFileNameItems;

	/**
	 * 添付ファイル名ハッシュテーブル
	 */
	@SubapplicationScope
	public Hashtable<String, Integer> tempattachFileNameHt;

	/**
	 * 添付ファイルリスト連番
	 */
	@SubapplicationScope
	public int tempattachIdx;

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

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * アフターフォローメールテンプレート番号（選択）
	 */
	@SubapplicationScope
	public Integer afmtNoTemp;


	/**
	 * 添付ファイル処理フラグ
	 * ※trueの場合initialize実行時に添付ファイルをダウンロードする
	 */
	public boolean attachProcFlg;

	/**
	 * HTMLで使用している画像ファイルの物理パス
	 */
	@PageScope
	public List<String> htmlImgFileList;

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
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma022_hmma02249";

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
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		// 添付ファイルダウンロード
		if( true == this.attachProcFlg ) {
			this.attachProc();
			this.attachProcFlg = false;
			return null;
		}

		//テンプレートの取得
		AfterFollowMailTemplateDto afmtDto = this.afterFollowMailTemplateDao.selectById(this.afmtNoTemp);

		this.afmtName = afmtDto.getAfmtName();
		this.afmtTitle = afmtDto.getAfmtTitle();
		this.afmtText = afmtDto.getAfmtText();
		this.regDate = afmtDto.getRegDate();

		//添付ファイルの参照
		if (afmtDto.isAfmtFileFlag()) {

			this.tempattachFileNameItems = new ArrayList<String>();
			this.tempattachFileNameHt = new Hashtable<String, Integer>();
			String td =
    			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
    			HmConst.COMPANY_FOLDER_NAME + File.separator +
    			this.getHansokuUserDto().getCompanyCd() + File.separator +
    			HmConst.AFMT_FOLDER_NAME + File.separator + this.afmtNoTemp.toString() +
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
        			this.tempattachFileNameItems.add( fileName );
        			// ハッシュテーブルでファイル名と連番を保持(送信時に添付ファイルのパスを判断するため)
        			this.tempattachFileNameHt.put( fileName, new Integer(mgDir.getName()) );
				}
    			// リストの連番
    			this.tempattachIdx = new Integer(mgDir.getName());
			}

		}

		//PREタグの表示有無
		if (HmConst.AFM_FORMAT_TEXT.equals(afmtDto.getAfmtTextFormat())) {
			this.preFlg = true;
		}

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
		//権限設定
		this.setAuthority();
		
		return null;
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
	 * 本文入力画面への遷移
	 * @return
	 * @throws IOException
	 */
	@Override
	public Class doHmma02236() {

		this.afmtNo = this.afmtNoTemp;
		return Hmma02236Page.class;
	}

	/**
	 * 添付ファイルダウンロード処理
	 * @throws IOException
	 */
	protected void attachProc() throws IOException {

		if( null == this.tempattachFileNameItems ||
				0 >= this.tempattachFileNameItems.size() ) {
			return;
		}

		String fileName = this.tempattachFileNameItems.get( this.tempattachIdx );
		Integer idx = this.tempattachFileNameHt.get( fileName );

		String attachFilePath =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			this.getHansokuUserDto().getCompanyCd() + File.separator +
			HmConst.AFMT_FOLDER_NAME + File.separator +
			this.afmtNoTemp.toString() + File.separator +
			HmConst.AFM_IMGTEMP_FOLDER_NAME + File.separator + idx;

		this.dlAttachFile( fileName, attachFilePath );
	}

	/**
	 * 添付ファイル一覧ダイナミックプロパティ
	 */
	public String getOpenAttachHref() throws IOException {

		return "hmma02249.html?afmtNo=" + this.afmtNoTemp + "&attachProcFlg=true" + "&selAttachIdx=" + this.tempattachFileNameIndex;
	}

}
