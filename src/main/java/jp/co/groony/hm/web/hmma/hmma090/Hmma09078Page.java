/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;


/**
 * 送料編集 都道府県別
 * @author ikemoto
 *
 */
public class Hmma09078Page extends Hmma09076Page {

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

    /*----------------------------------------------*/
    /* 画面保持項目									*/
    /*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 登録
	 * @return
	 */
	public Class doUpdate() {

    	//0:送料区分「都道府県別」からの呼び出し
		if ("0".equals(callHmma09076PageKbn)) {

			creditSettlePostageAreaItems = postageAreaHmma09076Items;
    	//1:送料区分「商品合計金額別」の「0円から」からの呼び出し
		} else if ("1".equals(callHmma09076PageKbn)) {

			creditSettlePostageAreaDtoListFirst = postageAreaHmma09076Items;
    	//2:送料区分「商品合計金額別」の「上記金額から」からの呼び出し
		} else if ("2".equals(callHmma09076PageKbn)) {

			creditSettlePostageRangeItems.get(creditSettlePostageRangeIndex).setCreditSettlePostageAreaDtoList(postageAreaHmma09076Items);
    	//3:送料区分「商品合計金額別」の「上記金額以上」からの呼び出し
		} else if ("3".equals(callHmma09076PageKbn)) {

			creditSettlePostageAreaDtoListOverMoney = postageAreaHmma09076Items;
		}

		backCreditSettlePostageAreaItems = null;

		return Hmma09077Page.class;
	}

	/**
	 * 戻る
	 * @return
	 */
	public Class doHmma09077() {

    	//0:送料区分「都道府県別」からの呼び出し
		if ("0".equals(callHmma09076PageKbn)) {

			creditSettlePostageAreaItems = backCreditSettlePostageAreaItems;
    	//1:送料区分「商品合計金額別」の「0円から」からの呼び出し
		} else if ("1".equals(callHmma09076PageKbn)) {

			creditSettlePostageAreaDtoListFirst = backCreditSettlePostageAreaItems;
    	//2:送料区分「商品合計金額別」の「上記金額から」からの呼び出し
		} else if ("2".equals(callHmma09076PageKbn)) {

			creditSettlePostageRangeItems.get(creditSettlePostageRangeIndex).setCreditSettlePostageAreaDtoList(backCreditSettlePostageAreaItems);
    	//3:送料区分「商品合計金額別」の「上記金額以上」からの呼び出し
		} else if ("3".equals(callHmma09076PageKbn)) {

			creditSettlePostageAreaDtoListOverMoney = backCreditSettlePostageAreaItems;
		}

		return Hmma09077Page.class;
	}

	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/
	/*----------------------------------------------*/
	/* ダイナミックプロパティ					　　*/
	/*----------------------------------------------*/


}
