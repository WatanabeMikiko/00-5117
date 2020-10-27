/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.MailMagazineDto;
import jp.co.groony.hm.logic.MailMagazineLogic;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 顧客詳細：購読メルマガ一覧
 * @author matuda
 *
 */
public class Hmma01795Page extends Hmma017Page{


/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma017_hmma01703";

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メールマガジンリスト							*/
	/*----------------------------------------------*/
	/**
	 * メールマガジンリスト
	 */
	@PageScope
	public List<MailMagazineDto> mailMagazineItems;
	/**
	 * メールマガジンリスト
	 */
	@PageScope
	public int mailMagazineIndex;
	/**
	 * 配信先（アドレスＰＣ or 携帯）名称
	 */
	@PageScope
	public String mgTargetTaddName;
	/**
	 * セレクトフラグ
	 */
	@PageScope
	public boolean selectFlg;
	/**
	 * メルマガ名称
	 */
	@PageScope
	public String mgName;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 顧客コード
	 */
	@SubapplicationScope
	public Integer kokyakuCd;

	/**
	 * ページ番号
	 */
	@SubapplicationScope
	public int pageNum01703;

	/**
	 * ソートタイプ
	 */
	@SubapplicationScope
	public String sortType01703;

	/**
	 * データ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit01703;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 顧客編集（個人）ボタンの権限フラグ
	 */
	@PageScope
	public boolean doHmma01705999AuthFlg;
	/**
	 * ホームページリンクフラグ
	 */
	@PageScope
	public boolean goKyaHpUrlFlg;


/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page01703;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg01703;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum01703;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg01703;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg01703;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01703Logic hmma01703Logic;

	/**
	 * メルマガ共通ロジック
	 */
	public transient MailMagazineLogic mailMagazineLogic;


/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 */
	public Class initialize() throws IOException,Exception{

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//画面入力パラメータチェック
		if(null == this.kokyakuCd) throw new Exception(this.labelHelper.getLabelValue("E0000001"));

		//メールマガ購読リスト取得
		List<String> tkbnList = new ArrayList<String>();
		tkbnList.add(HmConst.MG_TARGETKBN_FORMREGIST);
		this.mailMagazineItems = this.hmma01703Logic.getMailMagazineLis(this.hansokuUserDto.getCompanyCd(), this.kokyakuCd, tkbnList);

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
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ(登録メルマガ)
	 * @return　cssのクラス名
	 */
	public String getmailRowStyleClass() {
		return (this.mailMagazineIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * 権限設定
	 */
	public void setAuthority(){

		super.setAuthority();

		//編集ボタン権限
		this.doHmma01705999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma01705-999");

	}


	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/

	/**
	 * ページ番号ゲッター
	 */
	@Override
	public void setPageNum(int pageNum){
		this.pageNum01703 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum(){
		return this.pageNum01703;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {

		return this.pageLimit01703;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit01703 = pageLimit;
	}

}

