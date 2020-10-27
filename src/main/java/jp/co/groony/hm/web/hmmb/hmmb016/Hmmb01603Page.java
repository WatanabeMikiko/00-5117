/**
 * 
 * @author shimajiri;2010/09/02
 */
package jp.co.groony.hm.web.hmmb.hmmb016;

import java.io.File;
import java.io.IOException;
import java.net.URLEncoder;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.web.hmma.hmma016.MailInfoDto;
import jp.co.groony.hm.web.hmma.hmma016.MailStdDataDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;

/**
 * ジョイントメール - モバイル(メール内容)
 * @author shimajiri;2010/09/02
 *
 */
public class Hmmb01603Page extends Hmmb016Page{

	/*----------------------------------------------*/
	/* 画面遷移用									*/
	/*----------------------------------------------*/
//	/**
//	 * 前のメール番号
//	 * @author shimajiri;2010/09/03
//	 */
//	public Integer prevMailNo;
//	
//	/**
//	 * 次のメール番号
//	 * @author shimajiri;2010/09/03
//	 */
//	public Integer nextMailNo;
//	
//	/**
//	 * メールリスト
//	 * @author shimajiri;2010/09/06
//	 */
//	@PageScope
//	public List<MailDataDto> mailDataItems;

	/**
	 * 
	 * @author shimajiri;2010/09/06
	 */
	@PageScope
	public String selMpfName;
	
	/**
	 * メール一覧画面上での選択されたメールインデックス
	 */
	@SubapplicationScope
	public int dispMailIndex;
	
	/**
	 * メール一覧画面上で表示される一覧件数(全ページ分)
	 */
	@SubapplicationScope
	public int hmmb01602AllDataCnt;
	
	/**
	 * 01602(メール一覧)ページ番号
	 */
	@SubapplicationScope
	public int pageNumHmmb01602;

	/**
	 * 01602(メール一覧)ページ番号表示限度数
	 */
	@SubapplicationScope
	public String pageLimHmmb01602;

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	/**
	 * 件名
	 * @author shimajiri;2010/09/02
	 */
	@SubapplicationScope
	public String subject;

	/**
	 * 差出人名
	 * @author shimajiri;2010/09/02
	 */
	@SubapplicationScope
	public String name;

	/**
	 * 受信日付
	 * @author shimajiri;2010/09/02
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp mdDateStr;

	/**
	 * 内容
	 * @author shimajiri;2010/09/02
	 */
	@SubapplicationScope
	public String text;

	/**
	 * 状況リスト
	 * @author shimajiri;2010/09/02
	 */
	@PageScope
	public List<FormListDto> mpsNoInputItems;
	
	/**
	 * 添付ファイル名リストのインデックス
	 */
	public int attachFileNameIndex;

	/**
	 * 添付ファイル名リスト
	 */
	@SubapplicationScope
	public List<String> attachFileNameItems;

	/**
	 * 添付ファイル名
	 */
	@SubapplicationScope
	public String attachFileName;
	
	/**
	 * 添付ファイル表示フラグ（添付ファイルの有無）
	 */
	@SubapplicationScope
	public boolean appendDispFlg;
	
	/**
	 * 出力元データのパス
	 */
	@SubapplicationScope
	public String dataPath;

	/*----------------------------------------------*/
	/* 入力項目										*/
	/*----------------------------------------------*/
	/**
	 * コメント
	 */
	@SubapplicationScope
	@Length(maximum=5000, target="doUpdate")
	public String commentInput;

	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 * @author shimajiri;2010/09/02
	 */
	public transient Hmmb01603Logic hmmb01603Logic;
	
	/**
	 * 
	 */
	public String mpsNo;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @author shimajiri;2010/09/02
	 * @return
	 */
	public Class initialize() {

		// 対象フォルダ名取得
		this.selMpfName = this.hmmb01603Logic.getFolderName(this.getHansokuUserDto().getCompanyCd(), this.selMpaNo, this.selMpfNo);
		
		return null;
	}

	/**
	 * 描画前処理
	 * @author shimajiri;2010/09/02
	 * @return
	 */
	public Class prerender() {
		
		// 状況リスト取得
		this.mpsNoInputItems = this.hmmb01603Logic.getStatList(this.getHansokuUserDto().getCompanyCd() , this.selMpaNo, null);
		
		// 前後のメールへのページ遷移設定
		this.settingPrevNextInfo();
		
		try{
			// メールデータ取得
			this.getMailData();
		}catch(IOException e){
			// エラー出た場合の動作を確認する。
		}
		return null;
	}
	
	/**
	 * 前後のメールへのページ遷移設定
	 */
	private void settingPrevNextInfo() {
		
		int totalIndex = this.dispMailIndex + 1;
		
		if( 1 == totalIndex && 1 == this.hmmb01602AllDataCnt ) {
			this.dspPrevFlg = false;
			this.dspNextFlg = false;
		} else if( 1 == totalIndex && 1 < this.hmmb01602AllDataCnt ) {
			this.dspPrevFlg = false;
			this.dspNextFlg = true;
		} else if( 1 < totalIndex && totalIndex < this.hmmb01602AllDataCnt ) {
			this.dspPrevFlg = true;
			this.dspNextFlg = true;
		} else if( totalIndex == this.hmmb01602AllDataCnt ) {
			this.dspPrevFlg = true;
			this.dspNextFlg = false;
		}
	}
	
	/**
	 * メール情報取得
	 *
	 */
	protected boolean getMailData() throws IOException {
		
		// DBデータ取得
		MailStdDataDto msdDto = this.hmmb01603Logic.selectMailDataByInputCond( this, this.hansokuUserDto.getCompanyCd(), this.dispMailIndex );
		if( null == msdDto ) {
			return false;
		}
		this.mdDto = this.hmmb01603Logic.getMailData( this.hansokuUserDto.getCompanyCd(), msdDto.getMdNo(), msdDto.isSmdFlg() );
		
		if( null == this.mdDto ) {
			return false;
			// 20110128 shimajiri 仕様変更に伴いコメントアウト
//		} else {
//			// 開封状況更新
//			if( false == this.mdDto.isReadedFlg() ) {
//				this.hmmb01603Logic.updateRmdReaded( this.mdDto );
//				this.mdDto.setReadedFlg( true );
//			}
		}
		
		// 更新時の排他制御の為にhiddenでtimestampを保持
		this.mailDataUpdDate = this.mdDto.getTimestamp().toString();
		
		// 画面入力項目にデータを渡す
		if( null != mdDto.getMpsNo() ) {
			this.mpsNoInput = this.mdDto.getMpsNo().toString();
		} else {
			this.mpsNoInput = null;
		}
		if( null != mdDto.getHaUserId() ) {
			this.haUserIdInput = this.mdDto.getHaUserId();
		} else {
			this.haUserIdInput = this.hansokuUserDto.getHaUserId();
		}
		this.emgFlgInput = this.mdDto.isEmgFlg();
		if( null != this.mdDto.getComment() ) {
			this.commentInput = this.mdDto.getComment();
		} else {
			this.commentInput = null;
		}
		if( null != this.mdDto.getMpfNo() ) {
			this.mpfNoInput = this.mdDto.getMpfNo().toString();
		}
		
		// 最終更新者と日時
		this.dispUpdUser = 
			this.hmmb01603Logic.selectHaUserName( 
					this.hansokuUserDto.getCompanyCd(), this.mdDto.getUpdUser() );
		this.dispUpdDate = GrDate.timestampToStr( this.mdDto.getTimestamp(), "yyyy年MM月dd日 HH時mm分ss秒" );
		
    	// メール情報格納ディレクトリパス
    	String mailDir = 
    		this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + 
			File.separator  +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			this.hansokuUserDto.getCompanyCd() +
			File.separator + 
			HmConst.MAIL_FOLDER_NAME +
			File.separator  +
			this.mdDto.getMpaNo() +
    		File.separator +
    		this.mdDto.getMpfNo() +
    		File.separator + 
    		this.mdDto.getStorageFolderName() + 
    		File.separator + 
    		this.mdDto.getMdNo();
    	
		// メール情報格納xmlファイルからメール情報を取得
		MailInfoDto miDto = null;
		try {
			miDto = (MailInfoDto)GrFile.deserialize( mailDir + File.separator + this.mdDto.getMdNo() + ".xml" );
		} catch( Exception e ) {
			
			this.mdDateDisp = this.mdDto.getMdDateStr();					// 日時
			this.subjectDisp = GrStr.sanitizing( this.mdDto.getSubject().replace( "\r\n", "" ).replace( "\n", "" ) );	// 件名
			this.fromAddressDisp = this.mdDto.getAddress();				// 差出人アド
			this.fromNameDisp = this.mdDto.getName();						// 差出人名
			
			// アドレス帳への登録許可判断
			this.validateAddFlg = 
				this.hmmb01603Logic.validateAddressAuth( this.hansokuUserDto, this.mdDto.getAddress() );
			
			// 本文部のコンテンツタイプ
			this.bodyContentType = HmConst.CONTENT_TYPE_PLAIN;
			this.smdTxtFormat = SMD_SEND_FORMAT_TEXT;
			
			this.body = null;
			this.bodyText = null;
			this.bodyDisp = null;
			this.attachFileNameItems = null;
			this.appendDispFlg = false;

			return this.mdDto.isSmdFlg();
		}
		
		// 本文部のコンテンツタイプ
		this.bodyContentType = miDto.getBodyContentType();
		this.smdTxtFormat = SMD_SEND_FORMAT_TEXT;
		
    	// 本文内容取得
		this.body = "";
		String bodyTextFilePath = mailDir + File.separator + this.mdDto.getMdNo() + ".txt";
		if( true == GrFile.isExistFile( bodyTextFilePath ) ) {
			this.bodyText = GrFile.getTextFile( bodyTextFilePath, "windows-31j" );
			this.body = this.bodyText;
		}else{
			this.bodyText = null;
		}
		
		this.mdDateDisp = 
			miDto.getDate() != null ? miDto.getDate() : "";					// 日時
		this.subjectDisp = 
			miDto.getSubject() != null ? GrStr.sanitizing( miDto.getSubject().replace( "\r\n", "" ).replace( "\n", "" ) ) : "";	// 件名
		this.fromAddressDisp = 
			miDto.getSendAddress() != null ? miDto.getSendAddress() : "";	// 差出人アド
		this.fromNameDisp = 
			miDto.getSendName() != null ? miDto.getSendName() : "";			// 差出人名
		if( true == this.fromAddressDisp.equals( this.fromNameDisp ) ) {
			this.fromNameDisp = "";
		}
		// 宛先(TO)情報
		this.toInfoDisp = null;
		if( null != miDto.getToInfoList() ) {
			for( String str : miDto.getToInfoList() ) {
				if( null == this.toInfoDisp ) {
					this.toInfoDisp = str;
				} else {
					this.toInfoDisp += "、" + str;
				}
			}
		}
		this.toInfoDisp = this.toInfoDisp != null ? this.toInfoDisp : ""; 
		// 宛先(CC)情報
		this.ccInfoDisp = null;
		if( null != miDto.getCcInfoList() ) {
			for( String str : miDto.getCcInfoList() ) {
				if( null == this.ccInfoDisp ) {
					this.ccInfoDisp = str;
				} else {
					this.ccInfoDisp += "、" + str;
				}
			}
		}
		this.ccInfoDisp = this.ccInfoDisp != null ? this.ccInfoDisp : ""; 
		// 宛先(BCC)情報
		this.bccInfoDisp = null;
		if( null != miDto.getBccInfoList() ) {
			for( String str : miDto.getBccInfoList() ) {
				if( null == this.bccInfoDisp ) {
					this.bccInfoDisp = str;
				} else {
					this.bccInfoDisp += "、" + str;
				}
			}
		}
		this.bccInfoDisp = this.bccInfoDisp != null ? this.bccInfoDisp : ""; 
		
		// 本文
		if( false == GrFile.isExistFile( bodyTextFilePath ) ) {
			this.body = miDto.getBody();
		}
		// 
		this.bodyDisp = this.body ;

		// 遷移先の設定
		String href =
			this.hmCommonLogic.getViewUrl() + 
			"hmmb/hmmb016/hmmb01604.html"
			+ this.getUrlDefaultParamHmmb()
//			+ "&mailNo=null"
			+ "&targetAddress=";
		// 本文設定
		this.bodyDisp = GrStr.sanitizing( this.body );
		this.bodyDisp = this.bodyDisp.replaceAll("\r\n", "<br/>");
		this.bodyDisp = this.bodyDisp.replaceAll("\n", "<br/>");
		// ハイパーリンク設定
		this.bodyDisp = this.bodyDisp.replaceAll( HmConst.PATTERN_URL, "<a href='$0' target='_blank'>$0</a>");
		this.bodyDisp = this.bodyDisp.replaceAll( HmConst.PATTERN_MAIL_ADDRESS, "<a href='" + href + "$0'>$0</a>" );
		
		// アドレス帳への登録許可判断
		this.validateAddFlg = 
			this.hmmb01603Logic.validateAddressAuth( this.hansokuUserDto, this.mdDto.getAddress() );
		
		// 送信データの場合のみ、履歴を表示する対象のアドレスを選択させる
		if( true == this.smdFlg ) {
			this.histDispAddressItems = 
				this.getHistDispAddressList( miDto.getToAddressList(), miDto.getCcAddressList(), miDto.getBccAddressList() );
		}
		
		// 添付ファイル
		this.attachFileNameItems =
			GrFile.getFileNameListInDir( mailDir + File.separator + HmConst.ATTACH_FOLDER_NAME );
		// 添付ファイルの有無
		if( null != this.attachFileNameItems && 0 < this.attachFileNameItems.size() ) {
			this.appendDispFlg = true;
		} else {
			this.appendDispFlg = false;
		}
		
		return this.mdDto.isSmdFlg();
	}

	/**
	 * 状況更新
	 * @author shimajiri;2010/09/02
	 * @return
	 */
	public Class doUpdate() throws Exception {
		
		int cnt = this.hmmb01603Logic.mailStatUpdate( this , this.getHansokuUserDto() );
		
		List<Object> olist = new ArrayList<Object>();
		olist.add(cnt);
		FacesMessageUtil.addInfoMessage( "Iapp0002", olist.toArray() );
		return null;
	}

	/**
	 * 履歴表示対象のアドレスリストを取得
	 * @return
	 */
	protected List<FormListDto> getHistDispAddressList
	( final List<String> toList, final List<String> ccList, final List<String> bccList ) {
		
		Hashtable<String, String> ht = new Hashtable<String, String>();
		
		List<FormListDto> li = new ArrayList<FormListDto>();
		
		if( null != toList ) {
			for( String toAdd : toList ) {
				
				if( null == ht.get( toAdd ) ) {
					li.add( new FormListDto( toAdd, toAdd ) );
					ht.put( toAdd, toAdd );
				}
			}
		}
		if( null != ccList ) {
			for( String ccAdd : ccList ) {
				
				if( null == ht.get( ccAdd ) ) {
					li.add( new FormListDto( ccAdd, ccAdd ) );
					ht.put( ccAdd, ccAdd );
				}
			}
		}
		if( null != bccList ) {
			for( String bccAdd : bccList ) {
				
				if( null == ht.get( bccAdd ) ) {
					li.add( new FormListDto( bccAdd, bccAdd ) );
					ht.put( bccAdd, bccAdd );
				}
			}
		}
		
		return li;
	}
	
	/**
	 * 添付ファイル表示処理
	 * @return
	 */
	public Class doHmmb01607() throws IOException {
		
		if( null == this.attachFileNameItems
				|| 1 > this.attachFileNameItems.size() ) {
			throw new SRuntimeException( "Iapp1168" );
//			this.errorMsgNo = "Iapp1168";
//			return null;
		}
		
		if( null == this.mdDto ) {
			this.getMailData();
			if( null == this.mdDto ) {
				return null;
			}
		}
		
		String attachFilePath = 
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			this.hansokuUserDto.getCompanyCd() +
			File.separator + 
			HmConst.MAIL_FOLDER_NAME +
			File.separator +
			this.mdDto.getMpaNo() +
			File.separator +
			this.mdDto.getMpfNo() +
			File.separator +
			this.mdDto.getStorageFolderName() +
    		File.separator +
    		this.mdDto.getMdNo() +
    		File.separator +
    		HmConst.ATTACH_FOLDER_NAME;
		
		// ファイル名
		String fileName = URLEncoder.encode( this.attachFileNameItems.get( this.attachFileNameIndex ), "utf-8" );
		
		this.dataPath = attachFilePath + File.separator + fileName;
		
		return Hmmb01607Page.class;
	}
	
	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/
	/*-Link変更-------------------------------------*/
	/**
	 * アカウントメニューへのリンク
	 * @author shimajiri;2010/08/31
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
	 * 一覧
	 * @author shimajiri;2010/08/31
	 * @return
	 * @throws IOException
	 */
	public String getgoHmmb01602Href()throws IOException{
		
		int pageNum = 0;
		if( false == GrStr.isBlank( this.pageLimHmmb01602 ) ) {
			pageNum = ( this.dispMailIndex / Integer.parseInt( this.pageLimHmmb01602 ) + 1 );
		}

		return 
		this.hmCommonLogic.getViewUrl() + 
		"hmmb/hmmb016/hmmb01602.html"
		+ this.getUrlDefaultParamHmmb()
		+ "&selMpaNo=" + this.selMpaNo
		+ "&selMpfNo=" + this.selMpfNo
		+ "&pageNumHmmb01602=" + pageNum;
		
	}
	
	/**
	 * 前のメール
	 * @author shimajiri;2010/09/03
	 * @return
	 * @throws IOException
	 */
	public String getprevMailHref()throws IOException{

		return 
		this.hmCommonLogic.getViewUrl() + 
		"hmmb/hmmb016/hmmb01603.html"
		+ this.getUrlDefaultParamHmmb()
		+ "&selMpaNo=" + this.selMpaNo
		+ "&selMpfNo=" + this.selMpfNo
//		+ "&mailNo=" + this.prevMailNo
		+ "&dispMailIndex=" + ( this.dispMailIndex - 1 )
		+ "&hmmb01602AllDataCnt=" + this.hmmb01602AllDataCnt
		+ "&pageLimHmmb01602=" + this.pageLimHmmb01602;
	}
	
	/**
	 * 次のメール
	 * @author shimajiri;2010/09/03
	 * @return
	 * @throws IOException
	 */
	public String getnextMailHref()throws IOException{

		return 
		this.hmCommonLogic.getViewUrl() + 
		"hmmb/hmmb016/hmmb01603.html"
		+ this.getUrlDefaultParamHmmb()
		+ "&selMpaNo=" + this.selMpaNo
		+ "&selMpfNo=" + this.selMpfNo
//		+ "&mailNo=" + this.nextMailNo
		+ "&dispMailIndex=" + ( this.dispMailIndex + 1 )
		+ "&hmmb01602AllDataCnt=" + this.hmmb01602AllDataCnt
		+ "&pageLimHmmb01602=" + this.pageLimHmmb01602;
	}
	
	/**
	 * 返信
	 * @author shimajiri;2010/09/02
	 * @return
	 * @throws IOException
	 */
	public String getgoHmmb01604Href()throws IOException{

		return 
		this.hmCommonLogic.getViewUrl() + 
		"hmmb/hmmb016/hmmb01604.html"
		+ this.getUrlDefaultParamHmmb()
		+ "&selMpaNo=" + this.selMpaNo
		+ "&selMpfNo=" + this.selMpfNo
		+ "&ssmNo="
//		+ "&mailNo=" + this.mailNo
		+ "&dispMailIndex=" + this.dispMailIndex
		+ "&hmmb01602AllDataCnt=" + this.hmmb01602AllDataCnt
		+ "&pageNumHmmb01602=" + this.pageNumHmmb01602
		+ "&pageLimHmmb01602=" + this.pageLimHmmb01602;
	}
	
//	/**
//	 * メインメニュー
//	 * @author shimajiri;2010/09/02
//	 * @return
//	 * @throws IOException
//	 */
//	public String getgoHmmb00001Href()throws IOException{
//
//		return 
//		this.hmCommonLogic.getViewUrl() + 
//		"hmmb/hmmb000/hmmb00001.html"
//		+ this.getUrlDefaultParamHmmb();
//	}
	
	/**
	 * 添付ファイル一覧のボタン名(Ezweb以外)
	 * @return
	 */
	public String getDoAttachProcValue() {
		
		if( null == this.attachFileNameItems || 0 == this.attachFileNameItems.size() 
				|| this.attachFileNameItems.size() < this.attachFileNameIndex ) {
			return null;
		}
		
		return this.attachFileNameItems.get( this.attachFileNameIndex );
	}
	
	/**
	 * 添付ファイル一覧のボタン名(Ezweb)
	 * @return
	 */
	public String getDoHmmb01607Value() {
		
		if( null == this.attachFileNameItems || 0 == this.attachFileNameItems.size() 
				|| this.attachFileNameItems.size() < this.attachFileNameIndex ) {
			return null;
		}
		
		return this.attachFileNameItems.get( this.attachFileNameIndex );
	}
	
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
	 * HMMB用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMB_LAYOUT_HTML;
	}
	
	/**
	 * 添付ファイル有無
	 * @return
	 */
	public boolean isAttachFiles() {
		
		if( null != this.attachFileNameItems && 0 < this.attachFileNameItems.size() ) {
			
			return true;
			
		} else {
			
			return false;
			
		}
	}
}
