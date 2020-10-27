package jp.co.groony.hm.web.hmma.hmma003;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.MailProAppDto;
import jp.co.groony.hm.logic.HmMailProAppLogic;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;


/**
 * ジョイントメール　表示の設定
 * @author ootsubo
 *
 */
public class Hmma00302Page extends Hmma003Page {
	
	/**
	 * JMメールアカウント共通ロジック
	 */
	public HmMailProAppLogic hmMailProAppLogic;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/	

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/	
	/**
	 * 管理者であることを示すフラグ
	 */
	@PageScope
	public boolean adminFlg = false;
		
	/**
	 * グループウェア権限の有無
	 */
	@PageScope
	public boolean enableGwFlg = false;	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	/**
	 * 画面ロジック
	 */
	public transient Hmma00302Logic hmma00302Logic;
	
/*----------------------------------------------*/
/* JMアカウントに関するオブジェクト				*/
/*----------------------------------------------*/	
	/**
	 * デフォルト表示アカウントリストのIndex
	 */
	@PageScope
	public int defaultMpaIndex;
	
	/**
	 * デフォルト表示アカウントリスト
	 */
	@PageScope
	public List<MailProAppDto> defaultMpaItems;
	
	/**
	 * 設定された並び順（デフォルト表示アカウント）
	 */
	@PageScope
	public String defaultMpaOrder;
	
	/**
	 * その他として表示するアカウントリストのIndex
	 */
	@PageScope
	public int etcMpaIndex;
	
	/**
	 * その他として表示するアカウントリスト
	 */
	@PageScope
	public List<MailProAppDto> etcMpaItems;
	
	/**
	 * 設定された並び順（その他として表示するアカウント）
	 */
	@PageScope
	public String etcMpaOrder;
	
	/**
	 * アカウント番号
	 */
	public Integer mpaNo;
	
	/**
	 * アカウント名(文字数カット)
	 */
	public String mpaNameLengthCut;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	

	/**
	 * @return
	 */
	public Class initialize() {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		if (HmConst.USER_ROLE_ADMIN.equals(this.hansokuUserDto.getRoleKbn())) {
			adminFlg = true;
		}
		
		// グループウェアを契約しているかチェック
		enableGwFlg = this.hmma00302Logic.isBuyGroupWare(this.hansokuUserDto.getCompanyCd(), "3");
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
		
		// 表示JMアカウントリスト取得 10/08/22 ootsubo
		this.settingMpaList();
        
		return null;
	}
	
	/**
	 * 表示JMアカウントリスト取得
	 * @param fromIndex
	 * @param cnt
	 * @return
	 */
	private void settingMpaList() {
		
		// 表示メニューアプリリスト取得
		this.defaultMpaItems = 
			this.hmMailProAppLogic.getMpaList( 
					this.hansokuUserDto.getCompanyCd(), 
					this.hansokuUserDto.getHaUserId(),
					0, 
					4 );
		this.etcMpaItems = 
			this.hmMailProAppLogic.getMpaList( 
					this.hansokuUserDto.getCompanyCd(), 
					this.hansokuUserDto.getHaUserId(),
					5, 
					null );
	}
	
	/**
	 * 表示設定の更新
	 * @throws IOException
	 * @throws SRuntimeException 
	 */
	public String doUpdate() 
	throws SRuntimeException, IOException {

		//更新
		this.hmma00302Logic.doUpdate(this);
    	
    	return "hmma_hmma016_hmma01600";
//    	return this.getHansokuUserDto().getInitPartId();
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMA_LAYOUT_HTML;
	}
	
/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * デフォルト表示アカウントリスト内で
	 * 項目に一意となるキーを設定。
	 */
	public String getDefaultMpaRowValue() {
		
		if( null != this.defaultMpaItems ) {
			MailProAppDto mailProAppDto = 
				this.defaultMpaItems.get( this.defaultMpaIndex );
			return mailProAppDto.getMpaNo().toString();
		} else {
			return "";
		}
	}
	
	/**
	 * その他表示アカウントリスト内で
	 * 項目に一意となるキーを設定。
	 */
	public String getEtcMpaRowValue() {
		
		if( null != this.etcMpaItems ) {
			MailProAppDto mailProAppDto = 
				this.etcMpaItems.get( this.etcMpaIndex );
			return mailProAppDto.getMpaNo().toString();
		} else {
			return "";
		}
	}
	
	/**
	 * デフォルト表示アカウントリスト title
	 */
	public String getDefaultMpaRowTitle() {
		
		if( null != this.defaultMpaItems ) {
			MailProAppDto mailProAppDto = 
				this.defaultMpaItems.get( this.defaultMpaIndex );
			return mailProAppDto.getMpaName();
		} else {
			return "";
		}
	}
	
	/**
	 * その他表示アカウントリスト title
	 */
	public String getEtcMpaRowTitle() {
		
		if( null != this.etcMpaItems ) {
			MailProAppDto mailProAppDto = 
				this.etcMpaItems.get( this.etcMpaIndex );
			return mailProAppDto.getMpaName();
		} else {
			return "";
		}
	}
}
