/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CreditSettlePostageAreaDto;
import jp.co.groony.hm.dto.CreditSettlePostageRangeDto;
import jp.co.groony.hm.dto.FormListDto;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 送料新規追加 都道府県別
 *
 * 都道府県別送料、商品合計金額別の都道府県別送料の両方でこの画面を使う
 *
 * @author ikemoto
 *
 */
public class Hmma09076Page extends Hmma090Page {

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/**
	 * 東北、関東、信越などのエリア名
	 */
	public String cspaLocalAreaName;

	/**
	 * 都道府県名
	 */
	@PageScope
	public String cspaAddName;

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

	/**
	 * 都道府県別の送料
	 *
	 * 都道府県別送料、商品合計金額別の都道府県別送料の両方でこの画面を使うため
	 * この画面が呼び出される前に呼び出し元で値を設定する
	 */
	@SubapplicationScope
	public List<CreditSettlePostageAreaDto> postageAreaHmma09076Items;
	@SubapplicationScope
	public int postageAreaHmma09076Index;

	/**
	 * 送料
	 */
	@PageScope
	@Required(target="doUpdate")
	@NumberLength(integralMax=6, target="doUpdate")
	@NumberConverter(pattern="#,###")
	@LongRange(minimum = 0)
	public Integer cspaPostage;


	/**
	 * 東北、関東、信越などのエリア名
	 */
	@PageScope
	public List<FormListDto> localAreaSettingItems;

	@PageScope
	@Required(target="doLocalAreaSetting")
	public String localAreaSetting;

	/**
	 * 一括して設定の料金
	 */
	@PageScope
	@Required(target="doLocalAreaSetting")
	@NumberLength(integralMax=6, target="doLocalAreaSetting")
	@NumberConverter(pattern="#,###")
	@LongRange(minimum = 0)
	public Integer localAreaSettingPostage;

    /*----------------------------------------------*/
    /* 画面保持項目									*/
    /*----------------------------------------------*/
	/**
	 * 配送会社
	 */
	@SubapplicationScope
	public String cspDeliveryCompanyName;

	/**
	 * 送料種別
	 */
	@SubapplicationScope
	public Integer cspPostageKbn;

	/**
	 * 一律料金
	 */
	@SubapplicationScope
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
	public Integer csprToMoneyFirst;

	/**
	 * 範囲指定送料最初の1行
	 */
	@SubapplicationScope
	public Integer csprPostageFirst;

	/**
	 * 範囲指定上記金額以上
	 */
	@SubapplicationScope
	public Integer postageRangeOverMoney;

	/**
	 * 一部地域の送料説明有り
	 */
	@SubapplicationScope
	public boolean cspExceptionFlg;

	/**
	 * 送料説明
	 */
	@SubapplicationScope
	public String cspExceptionText;

	/**
	 * 商品合計金額別の一律or都道府県別 最初の1行
	 */
	@SubapplicationScope
	public String csprPostageKbnFirst;

	/**
	 * 商品合計金額別の一律or都道府県別 上記金額以上
	 */
	@SubapplicationScope
	public String csprPostageKbnOverMoney;

	/**
	 * 都道府県別の送料
	 */
	@SubapplicationScope
	public List<CreditSettlePostageAreaDto> creditSettlePostageAreaItems;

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
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 都道府県別の送料（保持用）
	 */
	@PageScope
	public List<CreditSettlePostageAreaDto> backCreditSettlePostageAreaItems;

	/**
	 * 画面ロジック
	 */
	public transient Hmma09076Logic hmma09076Logic;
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


    	//0:送料区分「都道府県別」からの呼び出し
		if ("0".equals(callHmma09076PageKbn)) {

			postageAreaHmma09076Items = creditSettlePostageAreaItems;
    	//1:送料区分「商品合計金額別」の「0円から」からの呼び出し
		} else if ("1".equals(callHmma09076PageKbn)) {

			postageAreaHmma09076Items = creditSettlePostageAreaDtoListFirst;
    	//2:送料区分「商品合計金額別」の「上記金額から」からの呼び出し
		} else if ("2".equals(callHmma09076PageKbn)) {

			postageAreaHmma09076Items = creditSettlePostageRangeItems.get(creditSettlePostageRangeIndex).getCreditSettlePostageAreaDtoList();
    	//3:送料区分「商品合計金額別」の「上記金額以上」からの呼び出し
		} else if ("3".equals(callHmma09076PageKbn)) {

			postageAreaHmma09076Items = creditSettlePostageAreaDtoListOverMoney;
		}


		//都道府県リストの取得
		if (postageAreaHmma09076Items == null) {
			postageAreaHmma09076Items = hmma09076Logic.getEmptyList();
		}

		localAreaSettingItems = hmma09076Logic.getLocalAreaList();

		//戻る用にリストを保持
		backCreditSettlePostageAreaItems = hmma09076Logic.copyCreditSettlePostageAreaDtoList(postageAreaHmma09076Items);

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

		return Hmma09075Page.class;
	}

	/**
	 * 戻る
	 * @return
	 */
	public Class doHmma09075() {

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

		return Hmma09075Page.class;
	}

	/**
	 * 一括入力
	 * @return
	 */
	public Class doLocalAreaSetting() {

		for (CreditSettlePostageAreaDto creditSettlePostageAreaDto : postageAreaHmma09076Items) {

			//全ての地域
			if ("999999".equals(localAreaSetting)) {
				creditSettlePostageAreaDto.setCspaPostage(localAreaSettingPostage);

			} else if (localAreaSetting.equals(creditSettlePostageAreaDto.getCspaLocalAreaCd().toString())) {

				creditSettlePostageAreaDto.setCspaPostage(localAreaSettingPostage);
			}
		}

		return null;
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

	public boolean isCspaLocalArea() {
        //最初の行なら<td>を表示する
        if (postageAreaHmma09076Index == 0) {
            return true;
        }
        //現在のカテゴリ名が直前の行と異なる場合は<td>を表示する
        return !cspaLocalAreaName.equals(postageAreaHmma09076Items.get(postageAreaHmma09076Index-1).getCspaLocalAreaName());
    }

    public int getCspaLocalAreaRowspan() {
        //現在のカテゴリ名と同じカテゴリ名が連続する行数を返す
        int rowspan = 1;
        for (int i = postageAreaHmma09076Index + 1; i < postageAreaHmma09076Items.size(); ++i) {
            if (!cspaLocalAreaName.equals(postageAreaHmma09076Items.get(i).getCspaLocalAreaName())) {
                break;
            }
            ++rowspan;
        }
        return rowspan;
    }

}
