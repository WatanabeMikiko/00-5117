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
 * 決裁者詳細
 * @author matuda
 *
 */
public class Hmma01755Page extends Hmma017Page{
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 決裁者登録日付
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Date kyaKetRegDate;
	/**
	 * 顧客名（社名）
	 */
	@PageScope
	public String kyaName;
	/**
	 * 決裁者名
	 */
	@PageScope
	public String kyaKetName;
	/**
	 * メールアドレス
	 */
	@PageScope
	public String kyaKetMail;
	/**
	 * 決裁者電話番号
	 */
	@PageScope
	public String kyaKetTelDsp;
	/**
	 * 決裁者携帯番号
	 */
	@PageScope
	public String kyaKetMTelDsp;
	/**
	 * 決裁者年齢
	 */
	@PageScope
	public Integer kyaKetAge;
	/**
	 * 決裁者性別
	 */
	@PageScope
	public String kyaKetSexDsp;
	/**
	 * 決裁者部署名
	 */
	@PageScope
	public String kyaKetBsyo;
	/**
	 * 決裁者部課名
	 */
	@PageScope
	public String kyaKetBuka;
	/**
	 * 決裁者役職名
	 */
	@PageScope
	public String kyaKetYaku;
	/**
	 * 決裁者備考
	 */
	@PageScope
	@TextareaSeparatorCharacterConverter
	public String kyaKetBikou;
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

		//顧客決裁者情報ページにセット
		this.kyaKetRegDate = this.kyaDtoFor.getKyaKetRegDate();
		this.kyaKetMail = this.kyaDtoFor.getKyaKetMail();
		this.kyaKetTelDsp = this.kyaDtoFor.getKyaKetTelDsp();
		this.kyaKetMTelDsp = this.kyaDtoFor.getKyaKetMTelDsp();
		this.kyaKetAge = this.kyaDtoFor.getKyaKetAge();
		this.kyaKetSexDsp = this.kyaDtoFor.getKyaKetSexDsp();
		this.kyaKetBsyo = this.kyaDtoFor.getKyaKetBsyo();
		this.kyaKetBuka = this.kyaDtoFor.getKyaKetBuka();
		this.kyaKetYaku = this.kyaDtoFor.getKyaKetYaku();
		this.kyaKetBikou = this.kyaDtoFor.getKyaKetBikou();
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

}
