/**
 * 
 * @author shimajiri;2010/08/31
 */
package jp.co.groony.hm.web.hmmb.hmmb016;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;
import javax.mail.MessagingException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.MailProFolderDto;
import jp.co.groony.hm.dto.SaveSendMailDto;
import jp.co.groony.hm.web.hmma.hmma016.MailDataDto;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.apache.log4j.Logger;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * ジョイントメール - モバイル（メール一覧）
 * @author shimajiri;2010/08/31
 *
 */
public class Hmmb01602Page extends Hmmb016Page{

	/*----------------------------------------------*/
	/* 画面遷移用									*/
	/*----------------------------------------------*/
	/**
	 * 表示開始メールNo
	 * @author shimajiri;2010/09/03
	 */
	@SubapplicationScope
	public Integer mlNo;

	/**
	 * 初期ページフラグ
	 * @author shimajiri;2010/09/06
	 */
	public boolean initPageFlg;

	/**
	 * ページ番号
	 * @author shimajiri;2010/09/06
	 */
	@SubapplicationScope
	public int pageNumHmmb01602;

	/**
	 * ページ番号表示限度数
	 * @author shimajiri;2010/09/06
	 */
	@SubapplicationScope
	public String pageLimHmmb01602;
	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 状況リスト
	 * @author shimajiri;2010/09/01
	 */
	public List<FormListDto> mpsNoItems;

	/**
	 * 状況No
	 * @author shimajiri;2010/09/01
	 */
	@SubapplicationScope
//	@Required(target="doSearch")
	public String mpsNo;

	/**
	 * 表示メールIndex
	 * @author shimajiri;2010/08/31
	 */
	public int mailProIndex;

	/**
	 * 表示メールリスト
	 * @author shimajiri;2010/08/31
	 */
	@PageScope
	public List<MailDataDto> mailProItems;

	/**
	 * 件名
	 * @author shimajiri;2010/08/31
	 */
	public String subject;

	/**
	 * 添付ファイル有無フラグ
	 * @author shimajiri;2010/08/31
	 */
	public boolean appendFlg;

	/**
	 * 宛先／差出人名
	 * @author shimajiri;2010/08/31
	 */
	public String name;

	/**
	 * 日時(文字列)
	 * @author shimajiri;2010/08/31
	 */
	public String mdDateStr;

	/**
	 * モバイルの日付(時間表示)
	 * 日付が今日：時間表示
	 * 日付が過去：日付表示
	 * @author shimajiri;2011/02/03
	 */
	public String mobileDateTimeStr;

	/**
	 * 開封確認要求フラグ
	 * @author shimajiri;2010/08/31
	 */
	public boolean readedFlg;

	/**
	 * ジョイントメール状態名称
	 * @author shimajiri;2010/08/31
	 */
	public String mpsName;

	/**
	 * 担当者名
	 * @author shimajiri;2010/09/01
	 */
	public String haUserName;

	/**
	 * メールNo
	 * @author shimajiri;2010/09/01
	 */
	public String mdNo;

	/**
	 * 削除フラグ
	 * @author shimajiri;2010/09/01
	 */
	public boolean chkFlgInput;

	/**
	 * 未送信メールリスト
	 * @author shimajiri;2010/09/01
	 */
	@PageScope
	public List<SaveSendMailDto> saveSendMailItems;

	/**
	 * 未送信メールIndex
	 * @author shimajiri;2010/09/01
	 */
	public int saveSendMailIndex;

	/**
	 * リスト表示変更フラグ
	 * @author shimajiri;2010/09/01
	 */
	public boolean mailListDispFlg;

	/**
	 * 未送信メール件名
	 * @author shimajiri;2010/09/01
	 */
	public String ssmSubject;

	/**
	 * 未送信メール宛先
	 * @author shimajiri;2010/09/01
	 */
	public String smtName;

	/**
	 * 未送信メール日付
	 * @author shimajiri;2010/09/01
	 */
	public String regDateStr;

	/**
	 * 未送信メールNo
	 * @author shimajiri;2010/09/01
	 */
	public Integer ssmNo;
	
	/**
	 * モバイルの日付(時間表示)
	 * 日付が今日：時間表示
	 * 日付が過去：日付表示
	 * @author shimajiri;2011/02/03
	 */
	public String regMobileDateStr;
	/**
	 * 移動対象フォルダNo
	 * @author shimajiri;2010/09/02
	 */
	@PageScope
	public String mpfNoInput;

	/**
	 * フォルダ移動または振分ルールの
	 * どちらを設定するのか判断する値
	 * 1：フォルダ移動
	 * 2：振分ルール
	 */
	@PageScope
	public String selUpdInfo;
	/**
	 * フォルダ移動または振分ルールの
	 * どちらを設定するのか判断する値
	 * (上部ラジオボタン)
	 * 1：フォルダ移動
	 * 2：振分ルール
	 */
	@PageScope
	public String selUpdInfoTop;
	/**
	 * フォルダ移動または振分ルールの
	 * どちらを設定するのか判断する値
	 * (下部ラジオボタン)
	 * 1：フォルダ移動
	 * 2：振分ルール
	 */
	@PageScope
	public String selUpdInfoBottom;
	/**
	 * 設定対象振り分けルールNo
	 */
	@PageScope
	public String mpdNoInput;

	/**
	 * フォルダ名
	 * @author shimajiri;2010/09/03
	 */
	@PageScope
	public String mpfName;
	
	/**
	 * メッセージID
	 */
	@PageScope
	public String messageId;
	
	/**
	 * 受信ボタン表示フラグ
	 * @author shimajiri;2010/09/06
	 */
	public boolean dspReceiveFlg;
	
	/**
	 * 既読・未読表示フラグ（true:どちらかだす,false：両方表示しない）
	 * @author shimajiri;2010/09/07
	 */
	public boolean readDispFlg;
	
	/**
	 * 受信フラグ（デフォルト:false,trueになるとinitializeで受信処理実行）
	 * @author shimajiri;2011/02/03
	 */
	public boolean receiveFlg;
	
	/*----------------------------------------------*/
	/* ページ遷移操作情報							*/
	/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page01602;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg01602;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum01602;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg01602;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg01602;

	
	/*----------------------------------------------*/
	/* 画面定数										*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 * @author shimajiri;2010/09/01
	 */
	public transient Hmmb01602Logic hmmb01602Logic;
	
	/**
	 * メールディスク空き容量が無くなったときのメッセージ
	 */
	public static final String NO_DISK_MESSAGE = "Iapp1162";

	/**
	 * 設定項目判断値(フォルダ移動)
	 */
	public final String MOVE_FOLDER = "1";

	/**
	 * 設定項目の項目値(状況 nullラベル)
	 */
	public final String UPD_INFO_MPS_NULL_VALUE = "mpsNull";

	/**
	 * 設定項目の項目ラベル(状況 nullラベル)
	 */
	public final String UPD_INFO_MPS_NULL_LABEL = "状況";

	/**
	 * 設定項目の項目値(担当 nullラベル)
	 */
	public final String UPD_INFO_HAUSER_NULL_VALUE = "haUserNull";

	/**
	 * 設定項目の項目ラベル(担当 nullラベル)
	 */
	public final String UPD_INFO_HAUSER_NULL_LABEL = "担当";

	/**
	 * 設定項目の項目値(緊急 nullラベル)
	 */
	public final String UPD_INFO_EMG_NULL_VALUE = "emgNull";

	/**
	 * 設定項目の項目ラベル(緊急 nullラベル)
	 */
	public final String UPD_INFO_EMG_NULL_LABEL = "緊急";

	/**
	 * 設定項目の項目値(開封状況 nullラベル)
	 */
	public final String UPD_INFO_READEDSTS_NULL_VALUE = "readedStsNull";

	/**
	 * 設定項目の項目ラベル(開封状況 nullラベル)
	 */
	public final String UPD_INFO_READEDSTS_NULL_LABEL = "開封状況";

	/**
	 * 設定項目の項目値(設定解除)
	 */
	public final String UPD_INFO_CLEAR_VALUE = "clear";

	/**
	 * 設定項目の項目ラベル(設定解除)
	 */
	public final String UPD_INFO_CLEAR_LABEL = "【設定解除】";

	/**
	 * 緊急設定選択リストの項目値(設定しない)
	 */
	public final String EMG_CLEAR_VALUE = "clear";

	/**
	 * 緊急設定選択リストの項目ラベル(設定しない)
	 */
	public final String EMG_CLEAR_LABEL = "設定解除";

	/**
	 * 緊急設定選択リストの項目値(設定する)
	 */
	public final String EMG_SET_VALUE = "emg";

	/**
	 * 緊急設定選択リストの項目ラベル(設定する)
	 */
	public final String EMG_SET_LABEL = "設定する";

	/**
	 * 添付ファイル有無での検索条件(無し)
	 */
	public static final String SEARCH_APPEND_NOT_EXSIT = "1";

	/**
	 * 添付ファイル有無での検索条件(有り)
	 */
	public static final String SEARCH_APPEND_EXSIT = "2";

	/**
	 * logger
	 */
	private static Logger clog = Logger.getLogger(Hmmb01602Page.class);

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @author shimajiri;2010/08/31
	 * @return
	 */
	public Class initialize() {

		// 20110201 shimajiri 一覧からの遷移時、mpsNoを初期化
		if(this.previousViewId.indexOf("b01601") >= 0){
			this.mpsNo = null;
		}
		if( true == this.receiveFlg){
			try {
				this.doReceive();
			} catch (Exception e) {
			}
			this.receiveFlg = false;
		}
		
		
		return null;
	}

	/**
	 * 描画前処理
	 * @author shimajiri;2010/08/31
	 * 	@return
	 */
	public Class prerender() throws IOException {
		MailProFolderDto mailProFolderDto = 
			this.hmmb01602Logic.mailProFolderDao.selectById(this.getHansokuUserDto().getCompanyCd(), this.selMpaNo, this.selMpfNo);
		this.mpfName = mailProFolderDto.getMpfName();

		// 表示メールリスト取得
		if( true == HmConst.MP_STD_FOLDER_YET_SEND.equals( this.mpfName ) ){
			
			// 未送信メール一覧取得
			this.mailListDispFlg = false;
			this.searchSaveSendMailData( this.initPageFlg );

		}else{

			// 受信・送信メール一覧取得
			this.mailListDispFlg = true;
			this.searchMailData(this.initPageFlg);
		}

		if(true == HmConst.MP_STD_FOLDER_SEND.equals(this.mpfName)
				|| true == HmConst.MP_STD_FOLDER_YET_SEND.equals(this.mpfName)
				|| true == HmConst.MP_STD_FOLDER_BOX.equals(this.mpfName)){
			this.readDispFlg = false;
			this.dspReceiveFlg = false;
		}else{
			this.readDispFlg = true;
			this.dspReceiveFlg = true;
		}
		
		// 状況リスト
		this.mpsNoItems = this.hmmb01602Logic.getStatList(this.getHansokuUserDto().getCompanyCd(), this.selMpaNo, null);

		this.mpsNoItems.add(new FormListDto(STAT_ALL_LABEL, STAT_ALL_VALUE));
		return null;
	}

	/**
	 * ゴミ箱に移動
	 * @author shimajiri;2010/09/01
	 * @return
	 */
	public Class doInsDustBox()throws Exception{

		if(true == HmConst.MP_STD_FOLDER_BOX.equals( this.mpfName )){
			this.hmmb01602Logic.doDelete( 
					this.hansokuUserDto.getCompanyCd(), 
					this.mailProItems, 
					this.selMpaNo,
					this.mpfName );
			return null;
		}
		
		if(true == HmConst.MP_STD_FOLDER_YET_SEND.equals( this.mpfName )){
			// データ削除
			int cnt = this.hmmb01602Logic.doDelete( 
					this.hansokuUserDto.getCompanyCd(), 
					this.saveSendMailItems );
			List<Object> olist = new ArrayList<Object>();
			olist.add(cnt);
			FacesMessageUtil.addInfoMessage( "Iapp0001", olist.toArray() );
			return null;
		}

		this.mpfNoInput = this.hmmb01602Logic.getDustBoxNo(this.getHansokuUserDto().getCompanyCd(), this.selMpaNo);
		this.hmmb01602Logic.mailDelBox(this.getHansokuUserDto().getCompanyCd(), this.mailProItems, this.selMpaNo, this.selMpfNo.toString());
		this.hmmb01602Logic.doMoveFolder(this);
		return null;
	}

	/**
	 * 状況で検索
	 * @author shimajiri;2010/09/01
	 * @return
	 */
	public Class doSearch() throws IOException, MessagingException {
		
		// 20110131 shimajiri 状況更新から状況で検索に変更のため、コメントアウト
//		int cnt = this.hmmb01602Logic.mailStatUpdate( this.mailProItems, this.mpsNo );
//		
//		List<Object> olist = new ArrayList<Object>();
//		olist.add(cnt);
//		FacesMessageUtil.addInfoMessage( "Iapp0002", olist.toArray() );
//		
		
		// データ検索
		this.searchMailData( true );

		
		return null;
	}

	
	/**
	 * 受信
	 * @return
	 */
	public Class doReceive() throws IOException, MessagingException {
		
		// メール受信(ディスク容量に空きがある場合のみ)
		if( false == NO_DISK_MESSAGE.equals( this.messageId ) ) {
			
			this.ReceiveMail( this.hansokuUserDto.getCompanyCd(), this.selMpaNo );
		}
		
		// データ検索
		this.searchMailData( true );
		
		return null;
	}
	
	/**
	 * 未送信メールデータ一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void searchSaveSendMailData( final boolean initPageFlg ) throws IOException {
		
		// ページ遷移操作情報セット
		this.settingPageNumInfo();
		
		// 初期検索時のソート順
		if( GrStr.isBlank( this.sortType01602 ) ) {
			// デフォルトソートは日時の降順
			this.sortType01602 = HmConst.SORT_MP_DATE_DESC;
		}
		
		// 全件数取得
		this.allDataCnt = 
			this.hmmb01602Logic.selectDraftCnt( this.getHansokuUserDto().getCompanyCd(), this.selMpaNo );
		
		// ページ遷移情報を設定
		this.setPageMoveInfo( initPageFlg );
		
		// メールデータ一覧の取得（ページ単位）
		this.saveSendMailItems = 
			this.hmmb01602Logic.getSavesendMailList(this.getHansokuUserDto().getCompanyCd(), this.selMpaNo,this.dispCntFrom - 1);
	}

	/**
	 * メールデータ一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void searchMailData( final boolean initPageFlg ) throws IOException {
		
		// ページ遷移操作情報セット
		this.settingPageNumInfo();
		
		// 初期検索時のソート順
		if( GrStr.isBlank( this.sortType01602 ) ) {
			// デフォルトソートは日時の降順
			this.sortType01602 = HmConst.SORT_MP_DATE_DESC;
		}
		
		// 全件数取得
		this.allDataCnt = 
			this.hmmb01602Logic.selectCntByInputCond( this, this.hansokuUserDto.getCompanyCd() );
		
		// ページ遷移情報を設定
		this.setPageMoveInfo( initPageFlg );

		// メールデータ一覧の取得（ページ単位）
		this.mailProItems = 
			this.hmmb01602Logic.getMpfRowList( this, 
					this.mpsNo, this.getHansokuUserDto().getCompanyCd(), this.selMpaNo, this.selMpfNo, this.getHansokuUserDto().getHaUserId(), this.mpfName, this.dispCntFrom-1);
		
		// 09/12/22 ootsubo 
		// 1.エスケープ文字に置換する。
		// ＃速度に影響があるならやめる（100件程度なので問題ないと思われるが）。
		for( MailDataDto mdDto : this.mailProItems ) {
			mdDto.setSubject( GrStr.sanitizing( mdDto.getSubject().replace( "\r\n", "" ).replace( "\n", "" ) ) );
		}
	}

	/**
	 * メール受信
	 * @param companyCd
	 * @param mpaNo
	 * @throws IOException
	 * @throws MessagingException
	 */
	public void ReceiveMail( final Integer companyCd, final Integer mpaNo ) throws IOException, MessagingException {
		
		String wbootFilePath = this.hmProp.rPropStr( "stask.mailrec.wbootfile.path" );
   		// メール受信タスクの２重起動制御ファイルの確認
		if( true == GrFile.isExistFile( wbootFilePath ) ) {
			clog.error( "[hmma01600Page]" + "会社：" + companyCd + "　アプリ：" + mpaNo +"　メール受信タスクの２重起動制御ファイル[" + wbootFilePath + "]が存在する為、受信処理を行わない" );
			return;
		}
		
		this.hmmb01602Logic.doReceiveMail( companyCd, mpaNo );
	}
	
	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page01602 == null ? 0 : this.page01602;
		this.clkPrevFlg = this.clkPrevFlg01602 == null ? false : this.clkPrevFlg01602;
		this.clkNextFlg = this.clkNextFlg01602 == null ? false : this.clkNextFlg01602;
		this.clkLastFlg = this.clkLastFlg01602 == null ? false : this.clkLastFlg01602;
		this.lastPageNum = this.lastPageNum01602 == null ? 0 : this.lastPageNum01602;
		
		this.page01602 = null;
		this.clkPrevFlg01602 = null;
		this.clkNextFlg01602 = null;
		this.clkLastFlg01602 = null;
		this.lastPageNum01602 = null;
	}
	
	/*--ページ遷移関連overrideメソッド------*/
	/**
	 * 
	 * @author shimajiri;2010/09/06
	 */
	@Override
	public void setPageNum(int pageNum){
		this.pageNumHmmb01602 = pageNum;
	}
	
	/**
	 * 
	 * @author shimajiri;2010/09/06
	 */
	@Override
	public int getPageNum(){
		return this.pageNumHmmb01602;
	}
	
	/**
	 * １ページのデータ件数リストの初期値取得
	 * ※サブシステム子クラス or 画面子クラスで実装する
	 */
	@Override
	protected int getIniPageLimit(){
		//サブシステム子クラス or 画面子クラスで実装する
		return 10;
	}
	
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {
		return this.pageLimHmmb01602;
	}
	
	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
	public void setPageLimit(String pageLimit) {
		this.pageLimHmmb01602 = pageLimit;
	}

	/**
	 * １ページブロックのページ数取得
	 * ※サブシステム子クラス or 画面子クラスで実装する
	 */
	protected int getPageBlockLimit(){
		//サブシステム子クラス or 画面子クラスで実装する
		return 5;
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/**
	 * ゴミ箱に移動ボタン表示フラグ
	 * @author shimajiri;2010/09/01
	 * @return
	 */
	public boolean isdustFlg(){
		// フォルダ名取得
		String mpfName = null;
		MailProFolderDto mailProFolderDto = 
			this.hmmb01602Logic.mailProFolderDao.selectById(this.getHansokuUserDto().getCompanyCd(), this.selMpaNo, this.selMpfNo);
		mpfName = mailProFolderDto.getMpfName();
		if( true == HmConst.MP_STD_FOLDER_BOX.equals( mpfName ) ){
			return true;
		}
		return true;

	}

	/**
	 * 状況更新ボタン表示フラグ
	 * @author shimajiri;2010/09/01
	 * @return
	 */
	public boolean ismpsUpdFlg(){
		// フォルダ名取得
		String mpfName = null;
		MailProFolderDto mailProFolderDto = 
			this.hmmb01602Logic.mailProFolderDao.selectById(this.getHansokuUserDto().getCompanyCd(), this.selMpaNo, this.selMpfNo);
		mpfName = mailProFolderDto.getMpfName();
		if( true == HmConst.MP_STD_FOLDER_REC.equals( mpfName ) ||  true == HmConst.MP_STD_FOLDER_BOX.equals( mpfName ) ){
			return true;
		}
		return false;
	}

	/**
	 * 
	 * @author shimajiri;2010/09/03
	 * @return
	 */
	public String getdoInsDustBoxValue(){
		String res = null;
		if(true == HmConst.MP_STD_FOLDER_BOX.equals(this.mpfName) || true == HmConst.MP_STD_FOLDER_YET_SEND.equals(this.mpfName)){
			res = "チェックメールしたメールを削除する";
		}else{
			res = "チェックしたメールをゴミ箱に移す";
		}
		return res;
	}

	/*-Link変更-------------------------------------*/
	/**
	 * アカウントメニュー
	 * @author shimajiri;2010/09/01
	 * @return
	 * @throws IOException
	 */
	public String getgoHmmb01601Href()throws IOException{

		return 
		this.hmCommonLogic.getViewUrl() + 
		"hmmb/hmmb016/hmmb01601.html"
		+ this.getUrlDefaultParamHmmb()
		+ "&selMpaNo=" + this.selMpaNo;

	}

	/**
	 * 前へ
	 * @author shimajiri;2010/09/03
	 * @return
	 * @throws IOException
	 */
	public String getprevHmma01602Href()throws IOException{

		return 
		this.hmCommonLogic.getViewUrl() + 
		"hmmb/hmmb016/hmmb01602.html"
		+ this.getUrlDefaultParamHmmb()
		+ "&selMpaNo=" + this.selMpaNo
		+ "&selMpfNo=" + this.selMpfNo
		+ "&initPageFlg=false" 
		+ "&clkPrevFlg01602=true"
		+ "&clkNextFlg01602=false"
		+ "&pageNumHmmb01602=" + this.pageNumHmmb01602;

	}

	/**
	 * 次へ
	 * @author shimajiri;2010/09/03
	 * @return
	 * @throws IOException
	 */
	public String getnextHmma01602Href()throws IOException{

		return 
		this.hmCommonLogic.getViewUrl() + 
		"hmmb/hmmb016/hmmb01602.html"
		+ this.getUrlDefaultParamHmmb()
		+ "&selMpaNo=" + this.selMpaNo
		+ "&selMpfNo=" + this.selMpfNo
		+ "&initPageFlg=false"
		+ "&clkPrevFlg01602=false"
		+ "&clkNextFlg01602=true"
		+ "&pageNumHmmb01602=" + this.pageNumHmmb01602;

	}

	/**
	 * ページ番号リンク
	 * @author shimajiri;2010/09/06
	 * @return
	 */
	public String getpageNumLinksHref()throws IOException{

		return 
		this.hmCommonLogic.getViewUrl() + 
		"hmmb/hmmb016/hmmb01602.html"
		+ this.getUrlDefaultParamHmmb()
		+ "&selMpaNo=" + this.selMpaNo
		+ "&selMpfNo=" + this.selMpfNo
		+ "&initPageFlg=false"
		+ "&page01602=" + this.pageItems.get(this.pageIndex).getPage();
	}
	
	/**
	 * メール内容
	 * @author shimajiri;2010/09/01
	 * @return
	 * @throws IOException
	 */
	public String getgoHmmb01603Href()throws IOException{

		// 10/12/13 ootsubo リストからDtoを取得できなかった場合は落とす。
		MailDataDto mailDataDto = this.mailProItems.get(this.mailProIndex);
		
		int dispMailIndex = this.mailProIndex;
		if( 2 <= this.pageNumHmmb01602 ) {
			dispMailIndex = dispMailIndex + ( ( this.pageNumHmmb01602 - 1 ) * Integer.parseInt( this.pageLimHmmb01602 ) );
		}
		
		String ret = 
			this.hmCommonLogic.getViewUrl() +
			"hmmb/hmmb016/hmmb01603.html"
			+ this.getUrlDefaultParamHmmb()
			+ "&selMpaNo=" + this.selMpaNo
			+ "&selMpfNo=" + this.selMpfNo
			+ "&mailNo=" + mailDataDto.getMdNo()
			+ "&ssmNo="
			+ "&smdFlg=" + mailDataDto.isSmdFlg()
			+ "&dispMailIndex=" + dispMailIndex
			+ "&hmmb01602AllDataCnt=" + this.allDataCnt 
			+ "&pageNumHmmb01602=" + this.pageNumHmmb01602
			+ "&pageLimHmmb01602=" + this.pageLimHmmb01602;

		return ret;
	}
	
	/**
	 * メール送信画面リンク先設定
	 * （未送信メールの一覧のみ、当リンクによる遷移あり。）
	 * @return
	 * @throws IOException
	 */
	public String getgoHmmb01604Href()throws IOException{

		// 10/12/13 ootsubo リストからDtoを取得できなかった場合は落とす。
		SaveSendMailDto saveSendMailDto = this.saveSendMailItems.get(this.saveSendMailIndex);

		int dispMailIndex = this.mailProIndex;
		if( 2 <= this.pageNumHmmb01602 ) {
			dispMailIndex = dispMailIndex + ( ( this.pageNumHmmb01602 - 1 ) * Integer.parseInt( this.pageLimHmmb01602 ) );
		}
		
		return 
		this.hmCommonLogic.getViewUrl() + 
		"hmmb/hmmb016/hmmb01604.html"
		+ this.getUrlDefaultParamHmmb()
		+ "&selMpaNo=" + this.selMpaNo
		+ "&selMpfNo=" + this.selMpfNo
		+ "&mailNo="
		+ "&ssmNo=" + saveSendMailDto.getSsmNo()
		+ "&smdFlg=false"
		+ "&dispMailIndex=" + dispMailIndex
		+ "&hmmb01602AllDataCnt=" + this.allDataCnt 
		+ "&pageNumHmmb01602=" + this.pageNumHmmb01602
		+ "&pageLimHmmb01602=" + this.pageLimHmmb01602;

	}
	
//	/**
//	 * メインメニュー
//	 * @author shimajiri;2010/09/01
//	 * @return
//	 * @throws IOException
//	 */
//	public String getgoHmmb00001Href()throws IOException{
//
//		return 
//		this.hmCommonLogic.getViewUrl() + 
//		"hmmb/hmmb000/hmmb00001.html"
//		+ this.getUrlDefaultParamHmmb();
//
//	}
	/**
	 * ジョイントメールtop（アカウント切り替え）
	 * @author shimajiri;2010/08/31
	 * @return
	 * @throws IOException
	 */
	public String getgoHmmb01600Href()throws IOException{
		
		return 
		this.hmCommonLogic.getViewUrl() + 
		"hmmb/hmmb016/hmmb01600.html"
		+ this.getUrlDefaultParamHmmb();
		
	}

	/**
	 * 状況名の表示色設定
	 * @return
	 */
	public String getMpsNameFontColor() {
		
		if( null != this.mailProItems && 0 < this.mailProItems.size() ) {
			
			MailDataDto mailDataDto = this.mailProItems.get( this.mailProIndex );
			
			if( null != mailDataDto.getMpsNo() ) {
				
				return this.mpsColorCode( mailDataDto.getMpsColor() );
				
			} else {
				return "";
			}
			
		} else {
			return "";
		}
	}
	
	/**
	 * 状況名の表示色コード取得
	 * ※メソッド内に直接コードを記述しているので、後で定数とかに持たすかもしれない。
	 * @return
	 */
	private String mpsColorCode( final String mpsColor ) {
		
		if( true == HmConst.MPS_COLOR_BLACK.equals( mpsColor ) ) {
			return "#000000";
		} else if( true == HmConst.MPS_COLOR_RED.equals( mpsColor ) ) {
			return "#cb1818";
		} else if( true == HmConst.MPS_COLOR_BLUE.equals( mpsColor ) ) {
			return "#255699";
		} else if( true == HmConst.MPS_COLOR_GREEN.equals( mpsColor ) ) {
			return "#588b00";
		} else if( true == HmConst.MPS_COLOR_ORANGE.equals( mpsColor ) ) {
			return "#d96100";
		} else if( true == HmConst.MPS_COLOR_YELLOW.equals( mpsColor ) ) {
			return "#ec9b00";
		} else if( true == HmConst.MPS_COLOR_GRAY.equals( mpsColor ) ) {
			return "#9C9C9C";
		} else if( true == HmConst.MPS_COLOR_BROWN.equals( mpsColor ) ) {
			return "#8f421d";
		} else {
			return "#000000";
		}
	}
	
	/**
	 * 
	 * @author shimajiri;2011/02/03
	 * @return
	 * @throws IOException 
	 */
	public String getreceiveMailHref() throws IOException{
		return 
		this.hmCommonLogic.getViewUrl() + 
		"hmmb/hmmb016/hmmb01602.html"
		+ this.getUrlDefaultParamHmmb()
		+ "&selMpaNo=" + this.selMpaNo
		+ "&selMpfNo=" + this.selMpfNo
		+ "&initPageFlg=false" 
		+ "&clkPrevFlg01602=false"
		+ "&clkNextFlg01602=false"
		+ "&pageNumHmmb01602=" + this.pageNumHmmb01602
		+ "&receiveFlg=true" ;

	}
	
	/*----------------------------------------------*/
	/* プロパティ									*/
	/*----------------------------------------------*/
	/**
	 * HMMB用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMB_LAYOUT_HTML;
	}
	
	/**
	 * 状況が登録されているかどうか
	 * @return true:登録されている false：登録されていない
	 */
	public boolean isDispMpaStat() {
		
		if( null != this.mailProItems && 0 < this.mailProItems.size() ) {
			
			MailDataDto mailDataDto = this.mailProItems.get( this.mailProIndex );
			
			if( null != mailDataDto.getMpsNo() ) {
				return true;
			} else {
				return false;
			}
			
		} else {
			return false;
		}
	}
	
	/**
	 * 緊急アイコン表示・非表示
	 * @return
	 */
	public boolean isEmgImg() {

		if( null != this.mailProItems
				&& null != this.mailProItems.get( this.mailProIndex ) ) {

			MailDataDto mailDataDto =
				this.mailProItems.get( this.mailProIndex );

			if( true == mailDataDto.isEmgFlg() ) {
				return true;
			} else {
				return false;
			}
		}

		return false;
	}
	
	/**
	 * コメントアイコン表示・非表示
	 * @return
	 */
	public boolean isCommentImg() {

		if( null != this.mailProItems
				&& null != this.mailProItems.get( this.mailProIndex ) ) {

			MailDataDto mailDataDto =
				this.mailProItems.get( this.mailProIndex );

			if( false == GrStr.isBlank( mailDataDto.getComment() ) ) {
				return true;
			} else {
				return false;
			}
		}

		return false;
	}
}
