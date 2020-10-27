/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.io.IOException;
import java.util.List;

import javax.faces.context.FacesContext;
import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.SalesDetailsDto;
import jp.co.groony.hm.dto.SalesExpHistoryDto;
import jp.co.groony.hm.web.hmma.HmmaPage;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * カルテ確認・編集ダイアログ
 * @author shirokawa
 */
public class Hmma01799Page extends HmmaPage {
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * カルテ
	 */
	@PageScope
	public String kyaKarte;

	/**
	 * 編集前のカルテ
	 */
	@PageScope
	public String originalKyaKarte;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	//施術履歴
	/**
	 * 売上（施術履歴）リスト
	 */
	@PageScope
	public List<SalesExpHistoryDto> salesItems;

	/**
	 * 売上（施術履歴）インデックス
	 */
	@PageScope
	public Integer salesIndex;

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

	/**
	 * カルテ編集の権限フラグ
	 */
	@PageScope
	public boolean doKarteEditFlg;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma01799Logic hmma01799Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class initialize() throws IOException, Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

//		// 画面権限のチェック
//		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto,PAGE_ID, PAGE_ID)) {
//			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
//		}

		//カルテ編集権限があるか
		this.doKarteEditFlg = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_KOKYAKU, HmConst.FUNC_CD_KOKYAKU_EDIT);

		this.windowCloseFlg = false;

		//顧客取得
		KokyakuDto kokyakuDto = this.hmma01799Logic.selectKokyaku(this.getHansokuUserDto().getCompanyCd(), this.kokyakuCd);
		//顧客取得できなかった場合（基本的にありえないはず）
		if(kokyakuDto == null){
			//ダイアログウィンドウを閉じる
			this.windowCloseFlg = true;
			return null;
		}

		//カルテ設定
		this.originalKyaKarte = kokyakuDto.getKyaKarte();
		this.kyaKarte = this.originalKyaKarte;

		//施術履歴設定
		this.salesItems = this.hmma01799Logic.selectSalesHistoryByKaiinNo(this.getHansokuUserDto().getCompanyCd(), null, kokyakuDto.getKyaKaiinNo());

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
	 *
	 * @return
	 */
	public Class doKarteUpdate(){
		//カルテ編集権限があるか
		this.doKarteEditFlg = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_KOKYAKU, HmConst.FUNC_CD_KOKYAKU_EDIT);
		if(this.doKarteEditFlg){
			if(this.kyaKarte != null){
				//Androidで入力するため改行コードを\nに統一させる
				this.kyaKarte = this.kyaKarte.replace("\r\n", "\n").replace("\r", "\n");
				if(this.kyaKarte.length() > 3000){
					Object[] args = {this.kyaKarte.length(), "カルテ", 3000};
					FacesMessageUtil.addWarnComponentMessage(FacesContext.getCurrentInstance(), "hmma01799Form:kyaKarte", "Wapp0023", args);
					return null;
				}
			}
			this.originalKyaKarte = this.kyaKarte;
			this.hmma01799Logic.updateKyaKarte(this.getHansokuUserDto().getCompanyCd(),this.kokyakuCd,this.kyaKarte,this.getHansokuUserDto());
		}
		this.windowCloseFlg = true;
		return null;
	}

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/

//	/**
//	 * HMMA用のレイアウトHTML指定
//	 * @return
//	 */
//	public String getLayout(){
//
//		return HmConst.HMMA_LAYOUT_HTML;
//	}

	/**
	 * 売上明細の商品名の区切りの／を最後以外表示する
	 * @return
	 */
	public boolean isSadGoodsNameSlash(){
		return (this.salesDetailsIndex + 1) != this.salesDetailsItems.size();
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

	/**
	 * カルテのリードオンリーの可否（権限が無いときリードオンリーにする）
	 * @return
	 */
	public boolean getKyaKarteReadonly(){
		return !this.doKarteEditFlg;
	}

	/**
	 * 施術履歴のクラス
	 * @return
	 */
	public String getHistoryBoxDivStyleClass(){
		String ret = "historyBox ";
		if(( this.salesIndex + 1) % 2 == 0)ret += "historyBoxWhite ";
		return ret;
	}

}
