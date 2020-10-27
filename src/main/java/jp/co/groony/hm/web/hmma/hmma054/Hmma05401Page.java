/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma054;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import javax.mail.MessagingException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.DailyReportDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.RedirectScope;

/**
 * 報告内容一覧
 * @author ootsubo
 *
 */
public class Hmma05401Page extends Hmma054Page {

/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma05401Logic hmma05401Logic;
	
/*----------------------------------------------*/
/* 表示項目 									*/
/*----------------------------------------------*/
	/**
	 * 日報表示対象のユーザ名
	 */
	@PageScope
	public String targetHaUserName;
	
/*----------------------------------------------*/
/* 報告/返信一覧表示項目 						*/
/*----------------------------------------------*/
	/**
	 * 報告/返信一覧インデックス
	 */
	public int drIndex;
	
	/**
	 * 報告/返信一覧リスト
	 */
	@PageScope
	public List<DailyReportDto> drItems;
	
	/**
	 * 日付(文字列)
	 */
	public String drDateStr;
	
	/**
	 * 報告内容
	 */
	public String drText;
	
	/**
	 * フィードバック
	 */
	public String drResponse;
	
	/**
	 * 日報（日単位情報）TBL DTOリスト インデックス
	 */
	public int drDtoChildIndex;
	
	/**
	 * 日報（日単位情報）TBL DTOリスト
	 */
	public List<DailyReportDto> drDtoChildItems;
	
	/**
	 * ユーザ一覧
	 */
	public List<HansokuUserDto> haUserItems;
	
	/**
	 * ユーザ名
	 */
	public String haUserName;
	
/*----------------------------------------------*/
/* 検索項目 									*/
/*----------------------------------------------*/
	/**
	 * 開始年月日
	 */
	@PageScope
	@TimestampConverter(
			pattern="yyyy/MM/dd", 
			target="doSearch")
	public Timestamp drDateStartCond;
	
	/**
	 * 終了年月日
	 */
	@PageScope
	@TimestampConverter(
			pattern="yyyy/MM/dd", 
			target="doSearch")
	public Timestamp drDateEndCond;
	
/*----------------------------------------------*/
/* 入力項目		 								*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* 制御項目 									*/
/*----------------------------------------------*/
	/**
	 * 一覧からクリックされた日付
	 */
	@PageScope
	public String clickDate;
	
/*----------------------------------------------*/
/* ajax処理パラメータ							*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* 保持項目										*/
/*----------------------------------------------*/
	/**
	 * カレンダーにより選択された日付
	 */
	@PageScope
	public String selectedDate;
	
	/**
	 * 日報表示対象のユーザID
	 */
	@PageScope
	public String targetHaUserId;
	
/*----------------------------------------------*/
/* リダイレクトスコープ							*/
/*----------------------------------------------*/
	/**
	 * カレンダーにより選択された日付
	 * 05400←→05401 リダイレクト時
	 */
	@RedirectScope
	public String selectedDate05400;
	
	/**
	 * 日報表示対象のユーザID
	 * 05400←→05401 リダイレクト時
	 */
	@RedirectScope
	public String targetHaUserId05400;
	
/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() throws Exception, IOException, MessagingException {
		
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		// 各初期値等設定
		this.settingInitData();
		
		return null;
	}
	
	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() throws Exception {
		
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		// レイアウト情報設定
		this.setInfoForLayout();
		
		// 画面に表示する情報を取得
		this.settingDispData();
		
		return null;
	}
	
	/**
	 * 各初期値等設定
	 *
	 */
	private void settingInitData() {
		
		// リダイレクトスコープをページスコープに格納
		this.selectedDate = this.selectedDate05400;
		this.targetHaUserId = this.targetHaUserId05400;
		
		// 検索条件日付初期値
		if( null == this.drDateStartCond ) {
			this.drDateStartCond = 
				GrDate.strToTimestamp( GrDate.timestampToStr( 
						GrDate.addDate( GrDate.getSysTimestamp(), -7 ), "yyyy/MM/dd 00:00:00" ), "yyyy/MM/dd 00:00:00" );
		}
		if( null == this.drDateEndCond ) {
			this.drDateEndCond = 
				GrDate.strToTimestamp( GrDate.timestampToStr( 
						GrDate.addDate( GrDate.getSysTimestamp(), -1 ), "yyyy/MM/dd 23:59:59" ), "yyyy/MM/dd 23:59:59" );
		}
		
		// 対象ユーザ名セット
		HansokuUserDto hansokuUserDto = 
			this.hmma05401Logic.getHansokuUserDto( this );
		if( null != hansokuUserDto ) {
			this.targetHaUserName = hansokuUserDto.getHaUserName();
		}
		
		// 検索
		this.doSearch();
	}
	
	/**
	 * 画面に表示する情報を取得
	 *
	 */
	private void settingDispData() {
		
	}
	
	/**
	 * 検索
	 *
	 */
	public void doSearch() {
		
		if( true == this.getHansokuUserDto().getHaUserId().equals( this.targetHaUserId ) ) {
			this.drItems = this.hmma05401Logic.getDailyReportTextOneUser( this );
		} else {
			this.haUserItems = this.hmma05401Logic.getHansokuUserDtoList( this );
			this.drItems = this.hmma05401Logic.getDailyReportTextManyUser( this );
		}
	}
	
/*----------------------------------------------*/
/* ajax処理										*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/
	/**
	 * 日報画面へ遷移
	 */
	public Class doHmma05400() {
		
		// 対象日付とユーザIDをリダイレクトスコープに格納
		if( false == GrStr.isBlank( this.clickDate ) ) {
			this.selectedDate05400 = this.clickDate;
		} else {
			this.selectedDate05400 = this.selectedDate;
		}
		this.targetHaUserId05400 = this.targetHaUserId;
		
		return Hmma05400Page.class;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getDrrowStyleClass() {
		return (this.drIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}
	
	/**
	 * 日付リンククリックイベント
	 * @return
	 */
	public String getDoHmma05400LinkOnclick() {
		
		if( null != this.drItems && 0 < this.drItems.size() ) {
			
			DailyReportDto dailyReportDto = 
				this.drItems.get( this.drIndex );
			
			String date = dailyReportDto.getDrDateStr().replace( "-", "," );
			
			return "linkSubmit05401( '#doHmma05400', '"+date+"' )";
			
		} else {
			
			String date = GrDate.timestampToStr( GrDate.getSysTimestamp(), "yyyy,MM,dd" );
			
			return "linkSubmit05401( '#doHmma05400', '"+date+"' )";
		}
	}
	
	/**
	 * 個人単位で表示する一覧 表示・非表示
	 * @return
	 */
	public String getOneReportListDomStyle() {
		
		if( false == this.getHansokuUserDto().getHaUserId().equals( this.targetHaUserId ) ) {
			return "display:none;";
		} else {
			return "display:inline;";
		}
	}
	
	/**
	 * 複数人を表示する一覧 表示・非表示
	 * @return
	 */
	public String getManyReportListDomStyle() {
		
		if( false == this.getHansokuUserDto().getHaUserId().equals( this.targetHaUserId ) ) {
			return "display:inline;";
		} else {
			return "display:none;";
		}
	}
	
	/**
	 * 複数人を表示する一覧TBLの横幅
	 * @return
	 */
	public String getManyReportTblWidth() {
		
		if( true == this.getHansokuUserDto().getHaUserId().equals( this.targetHaUserId ) ) {
			return "";
		}
		
		int width = this.haUserItems.size() * 500;
		return String.valueOf( width ) + "px";
	}
	
	/**
	 * 複数人を表示する一覧TBL セルのツールチップ
	 * @return
	 */
	public String getManyReportTblTrTitle() {
		
		if( true == this.getHansokuUserDto().getHaUserId().equals( this.targetHaUserId ) ) {
			return "";
		}
		
		if( null != this.drItems && 0 < this.drItems.size() ) {
			
			DailyReportDto drDto = this.drItems.get( this.drIndex );
			
			if( null != drDto.getDrDtoChildItems() && 0 < drDto.getDrDtoChildItems().size() ) {
				
				DailyReportDto drDtoChild = drDto.getDrDtoChildItems().get( this.drDtoChildIndex );
				return drDto.getDrDateStr() + " " + drDtoChild.getHaUserName();
			}
			
			return drDto.getDrDateStr();
		}
		
		return "";
	}
	
/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMA_LAYOUT_HTML;
	}
}
