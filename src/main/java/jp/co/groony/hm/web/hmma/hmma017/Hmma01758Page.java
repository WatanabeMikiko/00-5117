/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.util.Date;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TextareaSeparatorCharacterConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * 代表者編集
 * @author matuda
 *
 */
public class Hmma01758Page extends Hmma017Page{
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 代表者登録日付
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Date kyaDaiRegDate;
	/**
	 * 顧客名（社名）
	 */
	@PageScope
	public String kyaName;
	/**
	 * 代表者名
	 */
	@PageScope
	public String kyaDaiName;
	/**
	 * メールアドレス
	 */
	@PageScope
	public String kyaDaiMail;
	/**
	 * 代表者電話番号
	 */
	@PageScope
	public String kyaDaiTelDsp;
	/**
	 * 代表者携帯番号
	 */
	@PageScope
	public String kyaDaiMTelDsp;
	/**
	 * 代表者年齢
	 */
	@PageScope
	public Integer kyaDaiAge;
	/**
	 * 代表者性別
	 */
	@PageScope
	public String kyaDaiSexDsp;
	/**
	 * 代表者役職名
	 */
	@PageScope
	public String kyaDaiYaku;
	/**
	 * 代表者備考
	 */
	@PageScope
	@TextareaSeparatorCharacterConverter
	public String kyaDaiBikou;
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 顧客情報（担当者・決裁者・代表者）
	 */
	@PageScope
	public KokyakuDto kyaDtoFor;
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * POSを使用しているかどうかフラグ
	 */
	@PageScope
	public boolean doPosUseFlg;
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01751Logic hmma01751Logic;
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/


	/**
	 * @return
	 */
	public Class initialize() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//ページにセット
		this.setPageInfo();

		// POSを契約しているかどうか
		this.doPosUseFlg = this.hmma01751Logic.isPosUse(this.hansokuUserDto.getCompanyCd());

        //顧客の一括操作、インポート、エクスポート機能の表示切替フラグ
        this.customersDataImportEnableFlg = this.isCustomersDataImportEnable();

        //他社レセコン連携の有無
        this.outsideRezeptCd = this.getOutsideRezeptCd();
        if (!GrStr.isBlank(this.outsideRezeptCd)) {
        	this.outsideRezeptLinkFlg = true;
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

		return null;
	}

	/**
	 * テーブルDTOからページ情報を設定する
	 */
	public void setPageInfo(){

		//顧客代表者情報ページにセット
		this.kyaDaiRegDate = this.kyaDtoFor.getKyaDaiRegDate();
		this.kyaDaiMail = this.kyaDtoFor.getKyaDaiMail();
		this.kyaDaiTelDsp = this.kyaDtoFor.getKyaDaiTelDsp();
		this.kyaDaiMTelDsp = this.kyaDtoFor.getKyaDaiMTelDsp();
		this.kyaDaiAge = this.kyaDtoFor.getKyaDaiAge();
		this.kyaDaiSexDsp = this.kyaDtoFor.getKyaDaiSexDsp();
		this.kyaDaiYaku = this.kyaDtoFor.getKyaDaiYaku();
		this.kyaDaiBikou = this.kyaDtoFor.getKyaDaiBikou();
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

}
