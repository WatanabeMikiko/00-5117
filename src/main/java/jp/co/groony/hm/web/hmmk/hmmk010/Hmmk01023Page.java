/**
 *
 */
package jp.co.groony.hm.web.hmmk.hmmk010;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.web.hmmk.HmmkPage;
import jp.co.groony.util.GrDate;

import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * ご予約 希望日時 年月の選択 (OMG用)ページクラス
 *
 * @author ootsubo
 *
 */
public class Hmmk01023Page extends Hmmk010Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 予約年月日リスト
	 */
	@PageScope
	public List<FormListDto> reservationDateYMItems;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmmk01023Logic hmmk01023Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期化メソッド
	 * @return
	 * @throws Exception
	 */
	public Class<Hmmk01020Page> initialize() throws Exception {

		if( "".equals( this.tantouId ) ) {
			this.tantouId = null;
		}

		// 予約対象年月リストを設定
		if( this.reservationDateYMItems == null ) {
			this.reservationDateYMItems = this.hmmk01023Logic.getReservationDateFormList( this.kokyakuLoginDto.getCompanyCd(), this.officeCd, GrDate.rdownTimestamp(GrDate.getSysTimestamp(), "HOUR") );
		}

		// 予約日にリストの一番上の日付を設定
		if( this.reservationDateYM == null ) {
			if (this.reservationDateYMItems != null && this.reservationDateYMItems.size() > 0) {
				this.reservationDateYM = GrDate.cnvStr2Timestamp(this.reservationDateYMItems.get(0).getValue(), "yyyy/MM");
			}
		}

		return null;
	}

	/**
	 * 描画前メソッド
	 * @return
	 */
	public Class<Hmmk01023Page> prerender() {

		this.JudgmentCustomizeCompany();

		this.addUrlParam();

		return null;
	}

	/**
	 * 希望 日時選択ページへ遷移
	 * @return
	 */
	public Class<? extends HmmkPage> doSearch() {
		return Hmmk01024Page.class;
	}

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/
	/**
	 * HMMK用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMK_LAYOUT_HTML;
	}
}
