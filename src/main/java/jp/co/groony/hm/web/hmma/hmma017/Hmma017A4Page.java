/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.io.IOException;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.faces.context.FacesContext;
import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.SalesDetailsDto;
import jp.co.groony.hm.dto.SalesDto;
import jp.co.groony.hm.web.hmma.HmmaPage;
import jp.co.groony.util.GrNumeric;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * メモ確認・編集ダイアログ
 * @author yamada
 */
public class Hmma017A4Page extends HmmaPage {
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * メモ
	 */
	@PageScope
	public String memo;

	/**
	 * 編集前のメモ
	 */
	@PageScope
	public String readMemo;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 顧客名
	 */
	public String kokyakuName;

	/**
	 * 店舗名
	 */
	@PageScope
	public String ofName;

	/**
	 * 売上営業日の年
	 */
	@PageScope
	public Integer salOpenDateYear;

	/**
	 * 売上営業日の月
	 */
	@PageScope
	public Integer salOpenDateMonth;

	/**
	 * 売上営業日の日
	 */
	@PageScope
	public Integer salOpenDateDay;

	/**
	 * 担当スタイリスト（文字数カット）
	 */
	@PageScope
	public String cutSalHaUserName;

	/**
	 * 売上合計
	 */
	@PageScope
	@NumberConverter(pattern = "#,##0")
	public Integer salTotal;

	/**
	 * 売上明細
	 */
	@PageScope
	public List<SalesDetailsDto> salesDetailsItems;

	/**
	 * 売上明細インデックス
	 */
	@PageScope
	public Integer salesDetailsIndex;

	/**
	 * 商品名
	 */
	@PageScope
	public String sadGoodsName;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 会社コード
	 */
	@SubapplicationScope
	public Integer companyCd;

	/**
	 * 店舗コード
	 */
	@SubapplicationScope
	public Integer officeCd;

	/**
	 * 端末ID
	 */
	@SubapplicationScope
	public String termId;

	/**
	 * レシート番号
	 */
	@SubapplicationScope
	public Integer salesNo;

	/**
	 * 顧客コード
	 */
	@SubapplicationScope
	public Integer kokyakuCd;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * ダイアログウィンドウ閉じるフラグ
	 */
	@PageScope
	public boolean windowCloseFlg;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma017A4Logic hmma017A4Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class initialize() throws IOException, Exception {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		this.windowCloseFlg = false;

		// 売上を取得する
		SalesDto salesDto = this.hmma017A4Logic.selectSales(
			this.companyCd, this.officeCd, this.termId, this.salesNo
		);
		// 顧客を取得する
		KokyakuDto kokyakuDto = this.hmma017A4Logic.selectKokyaku(companyCd, kokyakuCd);

		// 顧客・売上を取得できなかった場合（基本的にありえないはず）
		if(salesDto == null || kokyakuDto == null){
			//ダイアログウィンドウを閉じる
			this.windowCloseFlg = true;
			return null;
		}

		//メモ設定
		this.readMemo = salesDto.getSalMemo();
		this.memo = this.readMemo;

		this.kokyakuName = kokyakuDto.getKyaName();
		if(GrStr.isBlank(this.kokyakuName)) this.kokyakuName = kokyakuDto.getKyaMailAddress();

		//施術履歴設定
		Date dOpenDate = salesDto.getSalOpenDate();
		Calendar cal = Calendar.getInstance();
		cal.setLenient(false);
		cal.setTime(dOpenDate);
		this.salOpenDateYear = cal.get(Calendar.YEAR);
		this.salOpenDateMonth = cal.get(Calendar.MONTH) + 1;
		this.salOpenDateDay = cal.get(Calendar.DAY_OF_MONTH);
		HansokuUserDto dtoSalUser = this.hmma017A4Logic.selectSalHaUser(salesDto.getCompanyCd(), salesDto.getSalHaUserId());
		if(dtoSalUser != null && null != dtoSalUser.getHaUserName()) {
			this.cutSalHaUserName = dtoSalUser.getHaUserName();
		} else {
			this.cutSalHaUserName = salesDto.getSalHaUserName();
		}
		Integer cutSalHuNameSize = this.hmCommonLogic.getIntegerParam( null, null, "hmma017A4.HistHuName.cutsize");
		if(this.cutSalHaUserName.codePointCount(0, this.cutSalHaUserName.length()) > cutSalHuNameSize) {
			this.cutSalHaUserName = GrStr.substring(this.cutSalHaUserName, 0, cutSalHuNameSize);
		}

		this.salesDetailsItems = this.hmma017A4Logic.selectSalesDetails(
				this.companyCd, this.officeCd, this.termId, this.salesNo
				);

		// 合計
		Integer total = GrNumeric.n2z(salesDto.getSalTotal());
		total +=  GrNumeric.n2z(salesDto.getUsedChargePrice());
		this.salTotal = total;

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * メモ更新
	 * @return
	 */
	public Class doUpdateMemo(){
		if(this.memo != null){
			//Androidで入力するため改行コードを\nに統一させる
			this.memo = this.memo.replace("\r\n", "\n").replace("\r", "\n");
			if(this.memo.length() > 1000){
				Object[] args = {this.memo.length(), "施術メモ", 1000};
				FacesMessageUtil.addWarnComponentMessage(FacesContext.getCurrentInstance(), "hmma01799Form:memo", "Wapp0023", args);
				return null;
			}
		}
		this.readMemo = this.memo;
		Integer rc = this.hmma017A4Logic.updateMemo(
				this.companyCd, this.officeCd, this.termId, this.salesNo, this.memo, this.getHansokuUserDto().getHaUserId());
		this.windowCloseFlg = true;
		return null;
	}

}
