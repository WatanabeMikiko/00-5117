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
 * 担当者詳細
 * @author matuda
 *
 */
public class Hmma01752Page extends Hmma017Page{
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 担当者登録日付
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Date kyaTanRegDate;
	/**
	 * 顧客名（社名）
	 */
	@PageScope
	public String kyaName;
	/**
	 * 担当者名
	 */
	@PageScope
	public String kyaTanName;
	/**
	 * メールアドレス
	 */
	@PageScope
	public String kyaTanMail;
	/**
	 * 担当者電話番号
	 */
	@PageScope
	public String kyaTanTelDsp;
	/**
	 * 担当者携帯番号
	 */
	@PageScope
	public String kyaTanMTelDsp;
	/**
	 * 担当者年齢
	 */
	@PageScope
	public Integer kyaTanAge;
	/**
	 * 担当者性別
	 */
	@PageScope
	public String kyaTanSexDsp;
	/**
	 * 担当者部署名
	 */
	@PageScope
	public String kyaTanBsyo;
	/**
	 * 担当者部課名
	 */
	@PageScope
	public String kyaTanBuka;
	/**
	 * 担当者役職名
	 */
	@PageScope
	public String kyaTanYaku;
	/**
	 * 担当者備考
	 */
	@PageScope
	@TextareaSeparatorCharacterConverter
	public String kyaTanBikou;
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 顧客情報（担当者・決裁者・代表者）
	 */
	@PageScope
	public KokyakuDto kyaDtoFor;

	/**
	 * POSを使用しているかどうかフラグ
	 */
	@PageScope
	public boolean doPosUseFlg;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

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

		//顧客担当者情報ページにセット
		this.kyaTanRegDate = this.kyaDtoFor.getKyaTanRegDate();
		this.kyaTanMail = this.kyaDtoFor.getKyaTanMail();
		this.kyaTanTelDsp = this.kyaDtoFor.getKyaTanTelDsp();
		this.kyaTanMTelDsp = this.kyaDtoFor.getKyaTanMTelDsp();
		this.kyaTanAge = this.kyaDtoFor.getKyaTanAge();
		this.kyaTanSexDsp = this.kyaDtoFor.getKyaTanSexDsp();
		this.kyaTanBsyo = this.kyaDtoFor.getKyaTanBsyo();
		this.kyaTanBuka = this.kyaDtoFor.getKyaTanBuka();
		this.kyaTanYaku = this.kyaDtoFor.getKyaTanYaku();
		this.kyaTanBikou = this.kyaDtoFor.getKyaTanBikou();
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

}
