/**
 *
 */
package jp.co.groony.hm.web.hmma;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import javax.faces.internal.FacesMessageUtil;
import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmPage;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.TenpoGroupDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.web.hmma.logic.HmmaCommonLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * ページクラスのサブシステム階層スーパークラス
 * [Hmmaサブシステム]
 * @author T.Anzawa
 *
 */
public abstract class HmmaPage extends HmPage {

	/**
	 * 販売促進ユーザ（ログイン者）
	 * ※本コンポーネントはセッションスコープです。
	 */
	protected HansokuUserDto hansokuUserDto;
	/**
	 * Hmmaサブシステム共通ロジック
	 */
	public transient HmmaCommonLogic hmmaCommonLogic;

	/**
	 * ServletContext
	 */
	public ServletContext application;

	/**
	 * HttpServletRequest
	 */
	public HttpServletRequest request;

	/**
	 * HttpSession
	 */
	public HttpSession session;

	/**
	 * HttpServletResponse
	 */
	public HttpServletResponse response;

	/**
	 * 販促ユーザ共通DAO
	 */
	public HansokuUserDao hansokuUserDao;

	/**
	 * 店舗TBL Dao
	 * @author shimajiri;2010/11/01
	 */
	public OfficeDao officeDao;

	/**
	 * 店舗グループTBL Dao
	 */
	public TenpoGroupDao tenpoGroupDao;

//	/**
//	 * メッセージ（Info）
//	 */
//	public String commonMsgInfo;
//
//	/**
//	 * メッセージ（Warn）
//	 */
//	public String commonMsgWarn;
//
//	/**
//	 * メッセージ（Error）
//	 */
//	public String commonMsgError;

	/**
	 * RAJAカスタマイズフラグ
	 */
	@SubapplicationScope
	public boolean customizeRAJAFlg;

	/**
	 * エクスパンド向けカスタマイズパラメータ値
	 */
	@PageScope
	public Boolean customizeExpandFlg;

	/**
	 * MUSE向けカスタマイズパラメータ値
	 */
	@PageScope
	public Boolean customizeMuseFlg;

	/**
	 * RINX向けカスタマイズパラメータ値
	 * このパラメータが true のとき、以下の動作を行う。
	 * ・マスタメンテ→来店動機の店舗別初回動機同期設定にて「紹介」のチェックボックスが編集可能な状態で表示される。
	 * ・日次バッチ処理で sales_rinx_summary テーブルへの集計が実施される。
	 */
	@PageScope
	public Boolean customizeRinxFlg;

	/**
	 * 顧客検索時の限定検索設定
	 * このパラメータが true の場合、顧客検索においてログインユーザーが所属する店舗グループに属する顧客のみに限定される
	 */
	@PageScope
	public Boolean limitedDisplayKokyaku1;

	/**
	 * リンクス用会社コード判定用フラグ
	 */
	@PageScope
	public Boolean companyCdRinxFlg;

	/**
	 * 最強管理者フラグメニュー有効用
	 */
	public boolean isHaAdminUserFlgMenu() {
		return this.getHansokuUserDto().isHaAdminUserFlg();
	}

	/**
	 * 最強管理者フラグメニュー無効用
	 */
	public boolean isNotHaAdminUserFlgMenu() {
		return !this.getHansokuUserDto().isHaAdminUserFlg();
	}

	/**
	 * 施術時間測定タイマー機能有無
	 */
	@PageScope
	public Boolean measureTimeModeFlg;


	/**
	 * コンストラクタ
	 */
	public HmmaPage() {
		super();
	}

	/**
	 * たまに取れないときがあるので再設定
	 *
	 */
	public void setSessionObjects() {

		//2009/08/08 ikemoto たまに取れない 複数ブラウザ起動時？セッションから取得
		if (this.hansokuUserDto == null || this.hansokuUserDto.getCompanyCd() == null) {
			if (session.getAttribute(HmConst.HMMA_LOGIN_USER_SESSION_KEY) != null) {
				this.hansokuUserDto = (HansokuUserDto)session.getAttribute(HmConst.HMMA_LOGIN_USER_SESSION_KEY);
			}
		}

		if(this.ctiKokyakuCd == null){
			if(session.getAttribute(HmConst.HMMA_CTI_KOKYAKU_CD_SESSION_KEY) != null){
				this.ctiKokyakuCd = (String)session.getAttribute(HmConst.HMMA_CTI_KOKYAKU_CD_SESSION_KEY);
			}else{
				this.ctiKokyakuCd = null;
			}
		}

		if(this.ctiTelNo == null){
			if(session.getAttribute(HmConst.HMMA_CTI_TEL_NO_SESSION_KEY) != null){
				this.ctiTelNo = (String)session.getAttribute(HmConst.HMMA_CTI_TEL_NO_SESSION_KEY);
			}else{
				this.ctiTelNo = null;
			}
		}

		// 10/05/15 ootsubo パスワード期限に関するメッセージを表示するよう改修。
		// メッセージ表示条件　１．一般ユーザである　２．設定されている有効期限までの日数以内の日付になった場合
		try {
			if( true == HmConst.USER_ROLE_NORMAL.equals( this.hansokuUserDto.getRoleKbn() ) ) {

				// 警告出力有効期限前日数
				int warnDays = this.hmCommonLogic.getIntegerParam( null, null, "pass.valid.warn.days" );

				// 既に表示メッセージとして追加されている場合は何もしない。
				for( FacesMessage facesMessage : FacesMessageUtil.getInfoMessages() ) {
					if( 0 <= facesMessage.getDetail().indexOf( "Iapp0011" )
							|| 0 <= facesMessage.getDetail().indexOf( "Iapp0012" ) ) {
						return;
					}
				}

				// 警告出力設定日数前の場合は何もしない。
				int day = this.hmmaCommonLogic.isPassValidWarning( this.hansokuUserDto ) + 1;
				if( warnDays < day ) {
					// no operation
				} else if( 0 >= day ) {
					// 既に期限切れの場合は別のメッセージを表示する。
					FacesMessageUtil.addInfoMessage( "Iapp0012" );
				} else {
					// 期限までの残り日数を表示する。
					List<Object> retMesParamList = new ArrayList<Object>();
					retMesParamList.add( day );
					FacesMessageUtil.addInfoMessage( "Iapp0011", retMesParamList.toArray() );
				}
			}

			// 10/08/10 ootsubo 未完実装・未テストの為、コメント化
			// メッセージ設定
//			this.settingCommonMsg();

		} catch( Exception e ) {
			// パスワード有効期限メッセージ出力処理で例外が発生した場合、
			// 落とさず、そのまま処理を継続させる。
		}
	}

//	/**
//	 * メッセージ設定
//	 *
//	 */
//	private void settingCommonMsg() {
//
//		// 標準メッセージ取得
//		if( null == this.commonMsgInfo ) {
//			this.commonMsgInfo = "";
//		}
//		StringBuilder sbInfo = new StringBuilder();
//		for( FacesMessage facesMessage : FacesMessageUtil.getInfoMessages() ) {
//			if( 0 > this.commonMsgInfo.indexOf( facesMessage.getDetail() )
//					&& 0 > sbInfo.toString().indexOf( facesMessage.getDetail() ) ) {
//				sbInfo.append( facesMessage.getDetail() + "<br/>" );
//			}
//		}
//		if( false == GrStr.isBlank( sbInfo.toString() ) ) {
//			this.commonMsgInfo += sbInfo.toString();
//		}
//
//		// 警告メッセージ取得
//		if( null == this.commonMsgWarn ) {
//			this.commonMsgWarn = "";
//		}
//		StringBuilder sbWarn = new StringBuilder();
//		for( FacesMessage facesMessage : FacesMessageUtil.getWarnMessages() ) {
//			if( 0 > this.commonMsgWarn.indexOf( facesMessage.getDetail() )
//					&& 0 > sbWarn.toString().indexOf( facesMessage.getDetail() ) ) {
//				sbWarn.append( facesMessage.getDetail() + "<br/>" );
//			}
//		}
//		if( false == GrStr.isBlank( sbWarn.toString() ) ) {
//			this.commonMsgWarn += sbWarn.toString();
//		}
//
//		// エラーメッセージ取得
//		if( null == this.commonMsgError ) {
//			this.commonMsgError = "";
//		}
//		StringBuilder sbError = new StringBuilder();
//		for( FacesMessage facesMessage : FacesMessageUtil.getErrorMessages() ) {
//			if( 0 > this.commonMsgError.indexOf( facesMessage.getDetail() )
//					&& 0 > sbError.toString().indexOf( facesMessage.getDetail() ) ) {
//				sbError.append( facesMessage.getDetail() + "<br/>" );
//			}
//		}
//		if( false == GrStr.isBlank( sbError.toString() ) ) {
//			this.commonMsgError += sbError.toString();
//		}
//	}

	/**
	 * １ページブロックのページ数取得
	 * ※デフォルト値以外を使用する場合は各ページクラスでオーバライドする。
	 */
	protected int getPageBlockLimit(){

		//パラメータ取得
		Integer integerParam = this.hmCommonLogic.getIntegerParam(this.hansokuUserDto.getCompanyCd(), null, "defalt.pageblock.limit");
		return integerParam.intValue();
	}
	/**
	 * １ページのデータ件数リストの初期値取得
	 * ※デフォルト値以外を使用する場合は各ページクラスでオーバライドする。
	 */
	protected int getIniPageLimit(){

		//パラメータ取得
		Integer integerParam = this.hmCommonLogic.getIntegerParam(this.hansokuUserDto.getCompanyCd(), null, "defalt.page.limit");
		return integerParam.intValue();
	}

	/**
	 * ユーザエージェントを返す
	 * @param allLength
	 * 		   false:100文字目までを返す
	 * 　　　　true :全lengthで返す
	 * @return
	 */
	protected String getUserAgent( final boolean allLength ){
		String agent = request.getHeader("user-agent");

		if (!GrStr.isBlank(agent)) {

			if( true == allLength ) {
				return agent;
			} else {
				if (agent.length() > 100) {
					return agent.substring(0, 100);
				} else {
					return agent;
				}
			}
		} else {
			return "";
		}
	}

	/**
	 * ファイルダウンロード処理
	 * @throws IOException
	 */
	protected void dlFile( final String fileName, final String pfilePath ) throws IOException {

		// 拡張子
		String ext = GrFile.getExtention( fileName );
		// ファイルパス
		String filePath = pfilePath + File.separator + fileName;
		// ダウンロード時のファイル名
		String dlFileName =
			GrDate.getSysDateTimeStr("yyMMddHHmmssSSS");

		// コンテンツタイプを"application/octet-stream"に設定
		// 09/12/01 ootsubo
		// "application/octet-stream"だとsafariはファイルの種類を判断できず、勝手に拡張子を付けてしまう。
		if( 0 <= this.getUserAgent( true ).toLowerCase().indexOf( "safari" )
				&& 0 > this.getUserAgent( true ).toLowerCase().indexOf( "chrome" ) ) {

			// Safariの場合
			this.response.setContentType( "binary/octet-stream" );
		} else {

			// その他
			this.response.setContentType( "application/octet-stream" );
		}

		// http content-disposition ヘッダーを初期化し、
		// 添付ファイルと既定のファイル名を指定
		String disHeader = "Attachment;Filename=\"" + dlFileName + "." + ext + "\"";
		String ret = this.getEncodedStringByBrowser( URLDecoder.decode( fileName, "utf-8" ) );
		if( false == GrStr.isBlank( ret ) ) {
			disHeader = "Attachment;Filename=\"" + ret + "\"";
		}
		this.response.setHeader( "Content-Disposition", disHeader );

		// ファイルをバイト単位で応答オブジェクトに転送
		File fileToDownload = new File( filePath );
		FileInputStream fileInputStream = new FileInputStream( fileToDownload );
		OutputStream out = this.response.getOutputStream();

		int i;
		IOException iOException = null;
		try {
			while( ( i = fileInputStream.read() ) != -1 ) {
				out.write(i);
			}

		} catch( IOException e ) {

			iOException = e;

		} finally {

			// 入出力ストリームを閉じる
			fileInputStream.close();
			out.close();

			if( null != iOException ) {
				throw iOException;
			}

			// レスポンス出力が完了したことを通知する
			final FacesContext context = FacesContext.getCurrentInstance();
			context.responseComplete();
		}
	}

//	/**
//	 * 画面上部メッセージ（Info）の表示・非表示
//	 * @return
//	 */
//	public String getMessageDispInfoStyle() {
//
//		if( false == GrStr.isBlank( this.commonMsgInfo ) ) {
//			return "display:inline;";
//		} else {
//			return "display:none;";
//		}
//	}
//
//	/**
//	 * 画面上部メッセージ（Warn）の表示・非表示
//	 * @return
//	 */
//	public String getMessageDispWarnStyle() {
//
//		if( false == GrStr.isBlank( this.commonMsgWarn ) ) {
//			return "display:inline;";
//		} else {
//			return "display:none;";
//		}
//	}
//
//	/**
//	 * 画面上部メッセージ（Error）の表示・非表示
//	 * @return
//	 */
//	public String getMessageDispErrorStyle() {
//
//		if( false == GrStr.isBlank( this.commonMsgError ) ) {
//			return "display:inline;";
//		} else {
//			return "display:none;";
//		}
//	}

	/**
	 * 画面上部メッセージ（旧）の表示・非表示
	 * @return
	 */
	public String getMessageDispStyle() {

//		if( true == this.hasMessageChk() ) {
//			return "display:inline;";
//		} else {
//			return "display:none;";
//		}

		// 10/11/15 ootsubo
		// hmmaLayout上のjavascriptで表示制御するよう変更。
		return "display:none;";
	}

	/**
	 * 画面上部 メッセージの表示・非表示の可否
	 * @return
	 */
	public boolean isExistMsg() {

		return this.hasMessageChk();
	}


	/**
	 * 表示メッセージの有無
	 * @return
	 */
	private boolean hasMessageChk() {

		boolean dispFlg = false;
		FacesMessage[] fmArrayAll = FacesMessageUtil.getAllMessages();
		if( null != fmArrayAll && 0 < fmArrayAll.length ) {
			for( FacesMessage fm : fmArrayAll ) {

				FacesMessageUtil.getTargetFacesMessages( fm.getSeverity() );

				if( null != fm.getSummary() && 0 < fm.getSummary().length() ) {
					if( 0 > fm.getSummary().indexOf( HmConst.FACES_MESSAGE_VALID_ERROR_SUMMARY )
							&& 0 > fm.getSummary().indexOf( HmConst.FACES_MESSAGE_CONVERT_ERROR_SUMMARY ) ) {
						dispFlg = true;
					}
				}

//				fm.setSummary( fm.getSummary().replace( "[バリデーションエラー]", "" ) );
			}
		}

		if( true == FacesMessageUtil.hasMessages() && true == dispFlg ) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * レイアウト情報設定
	 *
	 */
	protected void setInfoForLayout(){

		// 不要なメッセージを消去
		this.clearMessages();
	}

	/**
	 * IE6の判定
	 * @return
	 */
	public boolean isIE6() {

		String userAgent = this.getUserAgent( true );
		int idx = userAgent. indexOf( "MSIE" );
		if( 0 <= idx ) {

			String ver = userAgent.substring( idx + 4, idx + 8 ).replace( " ", "" );
			if( true == "6.0".equals( ver ) ) {
				return true;
			} else {
				return false;
			}
		} else {
			return false;
		}
	}

	/**
	 * Chromeか判別
	 *
	 * @return
	 */
	public boolean isChrome() {
		String userAgent = this.getUserAgent(true);

		if (GrStr.isBlank(userAgent)) {
			return false;
		}

		if (userAgent.toLowerCase().indexOf("chrome") > 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * Chrome's version above 64の判定
	 * @return
	 */
	public boolean isChromeAbove64() {

		if (this.isChrome() == false) {
			return false;
		}

		String userAgent = this.getUserAgent( true );

		if (GrStr.isBlank(userAgent)) {
			return false;
		}

        Pattern p = Pattern.compile(".*chrome/(.*?)\\..*");
        Matcher m = p.matcher(userAgent.toLowerCase());
        if (m.matches()) {
            int version = Integer.parseInt(m.group(1));
            if (version > 63){
                return true;
            } else {
                return false;
            }
        } else {
        	return false;
        }
	}

	public HansokuUserDto getHansokuUserDto() {
		return hansokuUserDto;
	}

	public void setHansokuUserDto(HansokuUserDto hansokuUserDto) {
		this.hansokuUserDto = hansokuUserDto;
	}

	/**
	 * 店舗ない時対応
	 * @author shimajiri;2010/11/01
	 * @return
	 */
	public boolean isTenpo(){

		List<OfficeDto> list = this.officeDao.selectByCoCd(this.getHansokuUserDto().getCompanyCd());

		if(list != null && list.size() != 0 ){
			return true;
		}

		return false;
	}

	/**
	 * POS区分
	 * なければfalseを返す。
	 * 理美はfalse
	 * 飲食はtrue
	 * @author shimajiri;2010/11/05
	 * @return
	 */
	public boolean isPosKbn(){
		String posKbn = this.hmCommonLogic.getPosKbn(this.getHansokuUserDto().getCompanyCd());

		if(GrStr.isBlank(posKbn)){
			return false;
		}
		if(posKbn.equals(HmConst.POS_SERVICE_RESTRANT)){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 予約受付カスタマイズ(ホットヨガ)判定
	 * @return
	 */
	public boolean isCustomizeHotyoga() {

		String hmmlCustomizeHotyoga =
			this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.HMML_CUSTOMIZE_HOTYOGA);

		if (HmConst.HM_CUSTOMIZE_ON.equals(hmmlCustomizeHotyoga)) {
			return true;
		}

		String hmmkCustomizeHotyoga =
			this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.HMMK_CUSTOMIZE_HOTYOGA);

		if (HmConst.HM_CUSTOMIZE_ON.equals(hmmkCustomizeHotyoga)) {
			return true;
		}

		return false;
	}


	/**
	 * 予約受付カスタマイズ(OMG)判定
	 * @return
	 */
	public boolean isCustomizeOMG() {

		String hmmlCustomizeOMG =
			this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.HMML_CUSTOMIZE_OMG);

		if (HmConst.HM_CUSTOMIZE_ON.equals(hmmlCustomizeOMG)) {
			return true;
		}
		String hmmkCustomizeOMG =
			this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.HMMK_CUSTOMIZE_OMG);

		if (HmConst.HM_CUSTOMIZE_ON.equals(hmmkCustomizeOMG)) {
			return true;
		}

		return false;
	}

	/**
	 * 予約受付カスタマイズ(KEIZ)判定
	 * @return
	 */
	public boolean isCustomizeKeiz() {

		String hmmaCustomizeKEIZ =
			this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.POS_CUSTOMIZE_KEIZ);

		if (HmConst.HM_CUSTOMIZE_ON.equals(hmmaCustomizeKEIZ)) {
			return true;
		}


//		String hmmlCustomizeKEIZ =
//			this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.HMML_CUSTOMIZE_KEIZ);
//
//		if (HmConst.HM_CUSTOMIZE_ON.equals(hmmlCustomizeKEIZ)) {
//			return true;
//		}
//		String hmmkCustomizeKEIZ =
//			this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.HMMK_CUSTOMIZE_KEIZ);
//
//		if (HmConst.HM_CUSTOMIZE_ON.equals(hmmkCustomizeKEIZ)) {
//			return true;
//		}

		return false;
	}

	/**
	 * ケイズ版、又は、柔整版か判定
	 * @return
	 */
	public boolean isCustomizeKeizOrJyusei() {

		String hmmaCustomizeKEIZ =
			this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.POS_CUSTOMIZE_KEIZ);

		if (HmConst.HM_CUSTOMIZE_ON.equals(hmmaCustomizeKEIZ)) {
			return true;
		}

		CompanyDto companyDto = this.hmCommonLogic.companyDao.selectById(this.getHansokuUserDto().getCompanyCd());

		String gyousyuCd = (companyDto != null) ? companyDto.getCoGyousyuCd() : "";

		if (HmConst.GYOUSYU_CD_JYUSEI.equals(gyousyuCd)) {
			return true;
		}

		return false;
	}

	/**
	 * ケイズ版じゃない、且つ、柔整版か判定
	 * @return
	 */
	public boolean isCustomizeNotKeizAndJyusei() {

		String hmmaCustomizeKEIZ =
			this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.POS_CUSTOMIZE_KEIZ);

		CompanyDto companyDto = this.hmCommonLogic.companyDao.selectById(this.getHansokuUserDto().getCompanyCd());

		String gyousyuCd = (companyDto != null) ? companyDto.getCoGyousyuCd() : "";

		if (!HmConst.HM_CUSTOMIZE_ON.equals(hmmaCustomizeKEIZ) && HmConst.GYOUSYU_CD_JYUSEI.equals(gyousyuCd)) {
			return true;
		}

		return false;
	}

	/**
	 * モックカスタマイズ判定
	 * @return
	 */
	public boolean isCustomizeMock() {

//		String hmma021CustomizeMock =
//			this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.HMMA021_CUSTOMIZE_MOCK);
//
//		if (HmConst.HM_CUSTOMIZE_ON.equals(hmma021CustomizeMock)) {
//			return true;
//		}
//
//		return false;
//		パラメータ制御を廃止し、常時有効にする。
//		↑大型店（ソニア、e-サロン、ケイズ）では負荷を考慮して非表示にしておく
		int companyCd = this.getHansokuUserDto().getCompanyCd();
		if (HmConst.HM_CUSTOMIZE_ON.equals(this.hmCommonLogic.getStrParam(companyCd, null, HmConst.POS_CUSTOMIZE_KEIZ))
		||	HmConst.HM_CUSTOMIZE_ON.equals(this.hmCommonLogic.getStrParam(companyCd, null, HmConst.HMMA021_CUSTOMIZE_SONIA))
		||	HmConst.HM_CUSTOMIZE_ON.equals(this.hmCommonLogic.getStrParam(companyCd, null, HmConst.POS_CUSTOMIZE_ESALON))) {
			return false;
		}
		return true;
	}

	/**
	 * モックカスタマイズ文言判定<br>
	 * 文言の表記のみ変更するため従来のカスタマイズ判定を文言判定として残す
	 *
	 * @return
	 */
	public boolean isCustomizeMockWord() {
		int companyCd = this.getHansokuUserDto().getCompanyCd();
		String resultParam = this.hmCommonLogic.getStrParam(companyCd, null, HmConst.HMMA021_CUSTOMIZE_MOCK);
		if (resultParam != null && HmConst.HM_CUSTOMIZE_ON.equals(resultParam)) {
			return true;
		}
		return false;
	}

	/**
	 * ヒエイカスタマイズ判定
	 * @return
	 */
	public boolean isCustomizeHiei() {

		String hmma021CustomizeHiei =
			this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.HMMA021_CUSTOMIZE_HIEI);

		if (HmConst.HM_CUSTOMIZE_ON.equals(hmma021CustomizeHiei)) {
			return true;
		}

		return false;
	}

	/**
	 * シザーズ判定
	 * @return
	 */
	public boolean isCustomizeScissors() {

		String hmma021CustomizeScissors =
			this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.HMMA021_CUSTOMIZE_SCISSORS);

		if (HmConst.HM_CUSTOMIZE_ON.equals(hmma021CustomizeScissors)) {
			return true;
		}

		return false;
	}

	/**
	 * イマジン判定
	 * @return
	 */
	public boolean isCustomizeImagine() {

		String hmma021CustomizeImagine =
			this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.HMMA021_CUSTOMIZE_IMAGINE);

		if (HmConst.HM_CUSTOMIZE_ON.equals(hmma021CustomizeImagine)) {
			return true;
		}

		return false;
	}

	/**
	 * ビューティーサポート判定
	 * @return
	 */
	public boolean isCustomizeBeautySupport() {

		String hmma021CustomizeImagine =
			this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.HMMA021_CUSTOMIZE_BEAUTYSUPPORT);

		if (HmConst.HM_CUSTOMIZE_ON.equals(hmma021CustomizeImagine)) {
			return true;
		}

		return false;
	}

	/**
	 * ソニアカスタマイズ判定
	 * @return
	 */
	public boolean isCustomizeSonia() {

		String customizeSonia =
			this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.HMMA021_CUSTOMIZE_SONIA);

		if (HmConst.HM_CUSTOMIZE_ON.equals(customizeSonia)) {
			return true;
		}

		return false;
	}

	/**
	 * 専用帳票判定
	 * @return
	 */
	public boolean isDedicatedForm() {

		String customizeHiei =
			this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.HMMA021_CUSTOMIZE_HIEI);

		if (HmConst.HM_CUSTOMIZE_ON.equals(customizeHiei)) {
			return true;
		}

		String customizeSonia =
			this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.HMMA021_CUSTOMIZE_SONIA);

		if (HmConst.HM_CUSTOMIZE_ON.equals(customizeSonia)) {
			return true;
		}

		String customizeExpand =
				this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.HMMA_CUSTOMIZE_EXPAND);

		if (HmConst.HM_CUSTOMIZE_ON.equals(customizeExpand)) {
			return true;
		}

		if (isCustomizeMuse()) {
			return true;
		}

		if (isCustomizeRinx()) {
			return true;
		}

		return false;
	}

	/**
	 * 参照専用環境かを判断する
	 *
	 * @return
	 */
	public boolean isReadOnlySite() {
		return hmCommonLogic.isReadOnlySite();
	}

	/**
	 * RAJA向けカスタマイズ判定
	 *
	 * @return
	 */
	public boolean isCustomizeRAJA() {
		String posCustomize = this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.CUSTOMIZE_RAJA);
		if(posCustomize != null && posCustomize.equals(HmConst.HM_CUSTOMIZE_ON)){
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 日本ビューティ協会かを判断する
	 *
	 * @return
	 */
	public boolean isJapanBeauty() {
		Integer companyCd = this.getHansokuUserDto().getCompanyCd();
		String customizeResult = this.hmCommonLogic.getStrParam(companyCd, null, HmConst.JAPAN_BEAUTY_COMPANYCD);
		if (customizeResult != null && HmConst.HM_CUSTOMIZE_ON.equals(customizeResult)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 店舗グループを残す会社かを判断する
	 *
	 * @return
	 */
	public boolean isTenpoGroupCompany() {
		Integer companyCd = this.getHansokuUserDto().getCompanyCd();
		String customizeResult = this.hmCommonLogic.getStrParam(companyCd, null, HmConst.HMMA_TENPOGROUP_COMPANY_PROPKEY);
		if (customizeResult != null && HmConst.HM_CUSTOMIZE_ON.equals(customizeResult)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * エクスパンド向けカスタマイズ判定を設定
	 * @return
	 */
	public boolean isCustomizeExpand() {

		if (this.customizeExpandFlg == null) {
			String hmmaCustomizeExpand = this.hmCommonLogic.getStrParam(this.hansokuUserDto.getCompanyCd(), null, HmConst.HMMA_CUSTOMIZE_EXPAND);
			if (hmmaCustomizeExpand != null && HmConst.PARAM_ON.equals(hmmaCustomizeExpand)) {
				this.customizeExpandFlg = Boolean.TRUE;
			} else {
				this.customizeExpandFlg = Boolean.FALSE;
			}
		}

		return this.customizeExpandFlg;
	}

	/**
	 * RINX向けカスタマイズ判定を設定
	 * 頻繁に変更されるパラメータではないため、ＤＢ検索は初回のみとする
	 * @return RINX向けカスタマイズ設定が有効の場合は true
	 */
	public boolean isCustomizeRinx() {
		if (this.customizeRinxFlg == null) {
			// 設定値を読み込んでいない場合は、設定値をＤＢから読み込む
			// ただし、販促ユーザーが特定できない場合は所属会社不明により設定無効とする
			// 販促ユーザーが特定され次第、設定値をＤＢから読み込み、以降の画面表示の際に利用する
			if (this.hansokuUserDto == null) return false;
			this.customizeRinxFlg = HmConst.PARAM_ON.equals(this.hmCommonLogic.getStrParam(this.hansokuUserDto.getCompanyCd(), null, HmConst.CUSTOMIZE_RINX));
		}
		return this.customizeRinxFlg;
	}

	/**
	 * MUSE向けカスタマイズ判定を設定
	 * @return
	 */
	public boolean isCustomizeMuse() {

		String hmma021CustomizeFlg =
				this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.HMMA021_CUSTOMIZE_MUSE);

		return HmConst.HM_CUSTOMIZE_ON.equals(hmma021CustomizeFlg);

	}

	/**
	 * 顧客検索時の限定検索設定
	 * 頻繁に変更されるパラメータではないため、ＤＢ検索は初回のみとする
	 * @return 顧客連作時の限定検索が有効の場合は true
	 */
	public boolean isLimitedDisplayKokyaku1() {
		if (this.limitedDisplayKokyaku1 == null) {
			// 設定値を読み込んでいない場合は、設定値をＤＢから読み込む
			// ただし、販促ユーザーが特定できない場合は所属会社不明により設定無効とする
			// 販促ユーザーが特定され次第、設定値をＤＢから読み込み、以降の画面表示の際に利用する
			if (this.hansokuUserDto == null) return false;
			this.limitedDisplayKokyaku1 = HmConst.PARAM_ON.equals(this.hmCommonLogic.getStrParam(this.hansokuUserDto.getCompanyCd(), null, HmConst.LIMITED_DISPLAY_KOKYAKU1));
		}
		return this.limitedDisplayKokyaku1;
	}

	/**
	 * 大器カスタマイズ判定
	 * @return
	 */
	public boolean isCustomizeDaiki() {

		String customize =
			this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.HMMA_CUSTOMIZE_DAIKI);

		if (HmConst.HM_CUSTOMIZE_ON.equals(customize)) {
			return true;
		}

		return false;
	}

	/**
	 * 会員ランクカスタマイズ判定
	 * @return
	 */
	public boolean isCustomizeMemberRank() {

		String customizeMemberRank =
			this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.CUSTOMIZE_MEMBER_RANK);

		if (HmConst.HM_CUSTOMIZE_ON.equals(customizeMemberRank)) {
			return true;
		}

		return false;
	}

	/**
	 * セルトリカスタマイズ判定
	 * @return
	 */
	public boolean isCustomizeCeltori() {

		String customizeCeltori =
			this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.HMMA_CUSTOMIZE_CELTORI);

		if (HmConst.HM_CUSTOMIZE_ON.equals(customizeCeltori)) {
			return true;
		}

		return false;
	}

	/**
	 * 来店動機表示判定
	 * @return true:表示、false:非表示
	 */
	public boolean isRaitenDokiVisible() {

		String customizeMemberRank =
			this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.POS_RAITEN_DOKI_VISIBLE);

		if (HmConst.HM_CUSTOMIZE_ON.equals(customizeMemberRank)) {
			return true;
		}

		return false;
	}

	/**
	 * 他社レセコン連携の種別
	 *
	 * @return
	 */
	public String getOutsideRezeptCd() {
		CompanyDto companyDto = this.hmmaCommonLogic.companyDao.selectById(this.getHansokuUserDto().getCompanyCd());
		if (companyDto != null) {
			return companyDto.getOutsideRezeptCd();
		} else {
			return null;
		}
	}

	/**
	 * 会社情報の種別
	 *
	 * @return
	 */
	public CompanyDto getCompanyDto() {
		return this.hmmaCommonLogic.companyDao.selectById(this.getHansokuUserDto().getCompanyCd());
	}

	/**
	 * LiveMembersアプリ マルチログイン対応
	 *  true:対応済
	 *  false:未対応
	 * @return
	 */
	public boolean isLmappMultiLogin() {
		return HmConst.PARAM_ON.equals(this.hmCommonLogic.getStrParam(null, null, HmConst.PARAM_LMAPP_MULTI_LOGIN));
	}


	/**
	 * 施術時間測定タイマー機能有無の判定を設定
	 * @return
	 */
	public boolean isMeasureTimeMode(){
		if (this.measureTimeModeFlg == null) {
			String measureTimeMode = this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.MEASURE_TIME_MODE);
			if (measureTimeMode != null && HmConst.PARAM_ON.equals(measureTimeMode)) {
				this.measureTimeModeFlg = Boolean.TRUE;
			} else {
				this.measureTimeModeFlg = Boolean.FALSE;
			}
		}
		return this.measureTimeModeFlg;
	}

	/**
	 * デジタル診察券カスタマイズ判定
	 *  true:デジタル診察券カスタマイズ有効
	 *  false:デジタル診察券カスタマイズ無効
	 * @return
	 */
	public boolean isCustomizePatientRegistrationCard() {
		return HmConst.PARAM_ON.equals(this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.CUSTOMIZE_PATIENT_REGISTRATION_CARD));
	}

	/**
	 * デジタル診察券ランクアップカスタマイズ判定
	 *  true:デジタル診察券ランクアップカスタマイズ有効
	 *  false:デジタル診察券ランクアップカスタマイズ無効
	 * @return
	 */
	public boolean isCustomizePatientRegistrationCardRankUp() {
		return HmConst.PARAM_ON.equals(this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.CUSTOMIZE_PATIENT_REGISTRATION_CARD_RANK_UP));
	}

	/**
	 * 葉山一色様カスタマイズ判定
	 *  true:葉山一色様カスタマイズ有効
	 *  false:葉山一色様カスタマイズ無効
	 * @return
	 */
	public boolean isCustomizeHayamaissiki() {
		return HmConst.PARAM_ON.equals(this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.CUSTOMIZE_HAYAMAISSIK));
	}

	/**
	 * 	スプレッドカスタマイズ判定
	 * @return
	 */
	public boolean isCustomizeSpread() {

		String customizeSonia =
			this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.HMMA021_CUSTOMIZE_SPREAD);

		if (HmConst.HM_CUSTOMIZE_ON.equals(customizeSonia)) {
			return true;
		}

		return false;
	}

	//スプレッド add 20201128 start
	/**
	 * 勤怠管理丸め設定カスタマイズ判定を設定
	 * @return
	 */
	public boolean isHmmaOvertimeCustomize() {
		return HmConst.HM_CUSTOMIZE_ON.equals(this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.HMMA_CUSTOMIZE_OVERTIME));
	}
	//スプレッド add 20201128 end

	/**
	 * AMサロン様カスタマイズ判定
	 *  true:AMサロン様カスタマイズ有効
	 *  false:AMサロン様カスタマイズ無効
	 * @return
	 */
	public boolean isCustomizeAmsalon() {
		return HmConst.PARAM_ON.equals(this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.CUSTOMIZE_AMSALON));
	}

	/**
	 * 請求統計表カスタマイズ判定
	 * ハートメディカル様
	 * @return
	 */
	public boolean isCustomizeSeikyuToukeiHyou() {
		return HmConst.PARAM_ON.equals(this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.HMMA021_SEIKYU_TOUKEI));
	}

	/**
	 * みなし残業カスタマイズ判定（有:on、無:on以外）
	 * スプレッド様
	 * @return
	 */
	public boolean isDeemedOvertime() {
		return HmConst.PARAM_ON.equals(this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.HMMA_DEEMED_OVERTIME));
	}

	/**
	 * 問診票回答CSVエクスポート(表示：on、非表示：on以外)
	 * シナジージャパン様
	 * @return
	 */
	public boolean isInterviewSheetAnswerCsvExportEnabled() {
		return HmConst.PARAM_ON.equals(this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.HM_INTERVIEW_ANSWER_SHEET_EXPORT));
	}

	/**
	 * 電子カルテビューティー診断情報CSVエクスポート(表示：on、非表示：on以外)
	 * シナジージャパン様
	 * @return
	 */
	public boolean isBeautyDiagnosisCsvExportEnabled() {
		return HmConst.PARAM_ON.equals(this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.HM_BEAUTY_DIAGNOSIS_SHEET_EXPORT));
	}

	/**
	 * 月会費機能 表示/非表示
	 * @return
	 */
	public boolean isMonthlyMembershipFeeGoodsDisp() {

		return HmConst.HM_CUSTOMIZE_ON.equals(this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.MONTHLY_MEMBERSHIP_FEE_GOODS_DISP));
	}

	/**
	 * 純売上表帳票カスタマイズ判定
	 * (表示：on、非表示：on以外)
	 *  M&メディカルリハ様
	 * @return
	 */
	public boolean isCustomizeNetSalesReport() {
		return HmConst.PARAM_ON.equals(this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.HMMA021_CUSTOMIZE_NET_SALES));
	}

	/**
	 * 予約同行者機能及び予約項目機能カスタマイズ
	 * @return
	 */
	public boolean isCustomizeReservationAccompanyInquiries() {
		return HmConst.PARAM_ON.equals(this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.CUSTOMIZE_RESERVATION_ACCOMPANY_INQUIRIES));
	}

}
