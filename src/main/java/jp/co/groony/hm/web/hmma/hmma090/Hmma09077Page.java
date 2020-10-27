/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CreditSettlePostageAreaDto;
import jp.co.groony.hm.dto.CreditSettlePostageDto;
import jp.co.groony.hm.dto.CreditSettlePostageRangeDto;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 送料編集
 * @author ikemoto
 *
 */
public class Hmma09077Page extends Hmma090Page {

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

	/**
	 * 一覧から渡される送料コード
	 */
	@SubapplicationScope
	public Integer paramCspPostageCd;

	/**
	 * 配送会社
	 */
	@SubapplicationScope
	@Required(target="doUpdate")
	@Length(maximum=200, target="doUpdate")
	public String cspDeliveryCompanyName;

	/**
	 * 送料種別
	 */
	@SubapplicationScope
	@Required(target="doUpdate")
	public Integer cspPostageKbn;

	/**
	 * 一律料金
	 */
	@SubapplicationScope
	@NumberLength(integralMax=6, target="doUpdate")
	@NumberConverter(pattern="#,###")
	@LongRange(minimum = 0)
	public Integer cspUniformlyPostage;


	/**
	 * 商品合計金額別の範囲指定
	 */
	@SubapplicationScope
	public List<CreditSettlePostageRangeDto> creditSettlePostageRangeItems;
	@SubapplicationScope
	public int creditSettlePostageRangeIndex;

	/**
	 * 範囲指定終了金額（未満）最初の1行
	 */
	@SubapplicationScope
	@NumberLength(integralMax=8, target="doUpdate")
	@NumberConverter(pattern="#,###")
	@LongRange(minimum = 0)
	public Integer csprToMoneyFirst;

	/**
	 * 範囲指定送料最初の1行
	 */
	@SubapplicationScope
	@NumberLength(integralMax=6, target="doUpdate")
	@NumberConverter(pattern="#,###")
	@LongRange(minimum = 0)
	public Integer csprPostageFirst;

	/**
	 * 範囲指定終了金額（未満）
	 */
	@SubapplicationScope
	@NumberLength(integralMax=8, target="doUpdate")
	@NumberConverter(pattern="#,###")
	@LongRange(minimum = 0)
	public Integer csprToMoney;

	/**
	 * 範囲指定送料
	 */
	@SubapplicationScope
	@NumberLength(integralMax=6, target="doUpdate")
	@NumberConverter(pattern="#,###")
	@LongRange(minimum = 0)
	public Integer csprPostage;

	/**
	 * 範囲指定上記金額以上
	 */
	@SubapplicationScope
	@NumberLength(integralMax=6, target="doUpdate")
	@NumberConverter(pattern="#,###")
	@LongRange(minimum = 0)
	public Integer postageRangeOverMoney;

	/**
	 * 一部地域の送料説明有り
	 */
	@SubapplicationScope
	@Required(target="doUpdate")
	public boolean cspExceptionFlg;

	/**
	 * 送料説明
	 */
	@SubapplicationScope
	@Length(maximum=1000, target="doUpdate")
	public String cspExceptionText;

	/**
	 * 商品合計金額別の一律or都道府県別 最初の1行（0:一律、1:都道府県別）
	 */
	@SubapplicationScope
	@Required(target="doInsert")
	public String csprPostageKbnFirst;

	/**
	 * 商品合計金額別の一律or都道府県別
	 */
	@PageScope
	public String csprPostageKbn;

	/**
	 * 商品合計金額別の一律or都道府県別 上記金額以上
	 */
	@SubapplicationScope
	@Required(target="doInsert")
	public String csprPostageKbnOverMoney;

	/**
	 * 商品合計金額別の都道府県別送料 最初の1行
	 */
	@SubapplicationScope
	public List<CreditSettlePostageAreaDto> creditSettlePostageAreaDtoListFirst;

	/**
	 * 商品合計金額別の都道府県別送料 上記金額以上
	 */
	@SubapplicationScope
	public List<CreditSettlePostageAreaDto> creditSettlePostageAreaDtoListOverMoney;

	/**
	 * 都道府県別送料画面の呼び出し元
	 *
	 * 0:送料区分「都道府県別」からの呼び出し
	 * 1:送料区分「商品合計金額別」の「0円から」からの呼び出し
	 * 2:送料区分「商品合計金額別」の「上記金額から」からの呼び出し
	 * 3:送料区分「商品合計金額別」の「上記金額以上」からの呼び出し
	 */
	@SubapplicationScope
	public String callHmma09076PageKbn;

    /*----------------------------------------------*/
    /* 画面保持項目									*/
    /*----------------------------------------------*/
	/**
	 * 都道府県別の送料
	 */
	@SubapplicationScope
	public List<CreditSettlePostageAreaDto> creditSettlePostageAreaItems;
	@SubapplicationScope
	public int creditSettlePostageAreaIndex;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma09077Logic hmma09077Logic;
	/**
	 * 画面ID
	 */
	//private static final String PAGE_ID = "hmma_hmma090_hmma09033";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class initialize() throws Exception{
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		//if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
		//	throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		//}

        //一覧から来た場合は編集対象の取得
        if (this.previousViewId.indexOf("hmma09074") > 0) {

        	CreditSettlePostageDto creditSettlePostageDto = hmma09077Logic.getCreditSettlePostageDto(getHansokuUserDto().getCompanyCd(), paramCspPostageCd);

            //配送会社
            cspDeliveryCompanyName = creditSettlePostageDto.getCspDeliveryCompanyName();
            //送料種別
            cspPostageKbn = creditSettlePostageDto.getCspPostageKbn();
            //一律料金
            cspUniformlyPostage = creditSettlePostageDto.getCspUniformlyPostage();

            //商品合計金額別
            if (HmConst.BYGOODSPRICE_POSTAGE.equals(cspPostageKbn)) {

            	List<CreditSettlePostageRangeDto> creditSettlePostageRangeDtoList = hmma09077Logic.getCreditSettlePostageRangeDtoList(getHansokuUserDto().getCompanyCd(), paramCspPostageCd);
            	if (creditSettlePostageRangeDtoList != null && creditSettlePostageRangeDtoList.size() > 0) {

                    //範囲指定終了金額（未満）最初の1行
                    csprToMoneyFirst = creditSettlePostageRangeDtoList.get(0).getCsprToMoney();
                    //範囲指定送料最初の1行
                    csprPostageFirst = creditSettlePostageRangeDtoList.get(0).getCsprPostage();
                	//一律or都道府県別 最初の1行
                	csprPostageKbnFirst = creditSettlePostageRangeDtoList.get(0).getCsprPostageKbn();
                	//都道府県別送料
                	if ("1".equals(csprPostageKbnFirst)) {
                		creditSettlePostageAreaDtoListFirst = creditSettlePostageRangeDtoList.get(0).getCreditSettlePostageAreaDtoList();
                	}

                    creditSettlePostageRangeItems = new ArrayList<CreditSettlePostageRangeDto>();
                    if (creditSettlePostageRangeDtoList.size() > 2) {
                        for (int i = 1; i < creditSettlePostageRangeDtoList.size()-1; i++ ) {
                        	creditSettlePostageRangeItems.add(creditSettlePostageRangeDtoList.get(i));
                        }
                    }

                    //範囲指定上記金額以上
                    postageRangeOverMoney = creditSettlePostageRangeDtoList.get(creditSettlePostageRangeDtoList.size()-1).getCsprPostage();
                	//一律or都道府県別 上記金額以上
                    csprPostageKbnOverMoney = creditSettlePostageRangeDtoList.get(creditSettlePostageRangeDtoList.size()-1).getCsprPostageKbn();
                	//都道府県別送料
                	if ("1".equals(csprPostageKbnOverMoney)) {
                		creditSettlePostageAreaDtoListOverMoney = creditSettlePostageRangeDtoList.get(creditSettlePostageRangeDtoList.size()-1).getCreditSettlePostageAreaDtoList();
                	}

            	}
            } else {
                //範囲指定終了金額（未満）最初の1行
                csprToMoneyFirst = null;
                //範囲指定送料最初の1行
                csprPostageFirst = null;
        		//初期値として3行表示する
        		creditSettlePostageRangeItems = new ArrayList<CreditSettlePostageRangeDto>();
        		for (int i = 0; i < 2; i++) {
        			creditSettlePostageRangeItems.add(new CreditSettlePostageRangeDto());
        		}

            	//商品合計金額別 送料区分の初期化
        		csprPostageKbnFirst = "0";
        		csprPostageKbnOverMoney = "0";

                //範囲指定上記金額以上
                postageRangeOverMoney = null;
            }

            //都道府県別の送料
            if (HmConst.BYADDRESS_POSTAGE.equals(cspPostageKbn)) {
            	creditSettlePostageAreaItems = hmma09077Logic.getCreditSettlePostageAreaDtoList(getHansokuUserDto().getCompanyCd(), paramCspPostageCd);
            } else {
                creditSettlePostageAreaItems = null;
            }

            //一部地域の送料説明有り
            cspExceptionFlg = creditSettlePostageDto.isCspExceptionFlg();
            //送料説明
            cspExceptionText = creditSettlePostageDto.getCspExceptionText();

        }

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {
//		たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		this.setAuthority();

		return null;
	}

	/**
	 * 範囲指定の一行削除
	 */
	public Class doDelRow() {

		if (creditSettlePostageRangeItems == null) {
			return null;
		}
		creditSettlePostageRangeItems.remove(creditSettlePostageRangeIndex);

		return null;
	}

	/**
	 * 範囲指定の一行追加
	 * @return
	 */
	public Class doAddRow() {

		creditSettlePostageRangeItems.add(new CreditSettlePostageRangeDto());
		return null;
	}

	/**
	 * 都道府県別
	 * 送料区分「都道府県別」からの呼び出し
	 *
	 * @return
	 */
	public Class doHmma09078Area() {

		callHmma09076PageKbn = "0";

		return Hmma09078Page.class;
	}

	/**
	 * 都道府県別
	 * 送料区分「商品合計金額別」の「0円から」からの呼び出し
	 *
	 * @return
	 */
	public Class doHmma09078RangeFirst() {

		callHmma09076PageKbn = "1";

		return Hmma09078Page.class;
	}

	/**
	 * 都道府県別
	 * 送料区分「商品合計金額別」の「上記金額から」からの呼び出し
	 *
	 * @return
	 */
	public Class doHmma09078Range() {

		callHmma09076PageKbn = "2";

		return Hmma09078Page.class;
	}

	/**
	 * 都道府県別
	 * 送料区分「商品合計金額別」の「上記金額以上」からの呼び出し
	 *
	 * @return
	 */
	public Class doHmma09078RangeOverMoney() {

		callHmma09076PageKbn = "3";

		return Hmma09078Page.class;
	}

	/**
	 * 更新
	 * @return
	 */
	public Class doUpdate() {

		hmma09077Logic.doUpdate(this);

		for (CreditSettlePostageRangeDto creditSettlePostageRangeDto: creditSettlePostageRangeItems) {
			creditSettlePostageRangeDto.setCreditSettlePostageAreaDtoList(null);
		}
		creditSettlePostageAreaDtoListFirst = null;
		creditSettlePostageAreaDtoListOverMoney = null;

		return Hmma09074Page.class;
	}
	/**
	 * 権限設定
	 */
	private void setAuthority(){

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
	/*----------------------------------------------*/
	/* ダイナミックプロパティ					　　*/
	/*----------------------------------------------*/

	/**
	 * 行を削除するオンクリックイベント
	 * @return
	 */
	public String getdoDelRowLinkOnclick() {

		return 	"linkSubmit('includeChildBody:hmma09077Form:creditSettlePostageRangeItems:" + creditSettlePostageRangeIndex + ":doDelRow');";
	}

	/**
	 * 行追加可能か否か
	 * @return
	 */
	public boolean isRowAddAble() {

		if (creditSettlePostageRangeItems != null) {
			if (creditSettlePostageRangeItems.size() >= 49) {
				return false;
			}
		}

		return true;
	}

	/**
	 * 都道府県別
	 * 送料区分「都道府県別」
	 * 料金設定ボタンのオンクリックイベント
	 * @return
	 */
	public String getdoHmma09078RangeLinkOnclick() {

		return 	"linkSubmit('includeChildBody:hmma09077Form:creditSettlePostageRangeItems:" + creditSettlePostageRangeIndex + ":doHmma09078Range');";

	}


}
