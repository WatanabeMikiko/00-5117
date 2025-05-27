/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.util.ArrayList;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.util.UploadedFile;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HanyouMastDto;

/**
 * 商品インポート（項目の関連付け）
 * @author ootsubo
 *
 */
public class Hmma02491Page extends Hmma024Page{

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
	/**
	 * 文字コード
	 */
	@SubapplicationScope
	public String encode;

	/**
	 * インポートタイプ
	 */
	@SubapplicationScope
	public String importType;

	/**
	 * アップロードファイル
	 */
	@SubapplicationScope
	public UploadedFile uploadedFile;

	/**
	 * 商品項目一覧
	 */
	@SubapplicationScope
	public List<HanyouMastDto> goodsColumnItems;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 商品項目一覧のIndex
	 */
	@PageScope
	public int goodsSelColumnIndex;
	/**
	 * 商品項目一覧
	 */
	@PageScope
	public List<HanyouMastDto> goodsSelColumnItems;
	/**
	 * 商品項目一覧項目（項目名）
	 */
	@PageScope
	public String itemName;
	/**
	 * 商品項目一覧項目（備考）
	 */
	@PageScope
	public String haNote;

	/**
	 * データファイル項目一覧のIndex
	 */
	@PageScope
	public int goodsDataIndex;
	/**
	 * データファイル一覧
	 */
	@PageScope
	public List<FormListDto> goodsDataItems;
	/**
	 * データファイル一覧項目（項目番号）
	 */
	@PageScope
	public String value;
	/**
	 * データファイル一覧項目（データ内容）
	 */
	@PageScope
	public String label;

	/**
	 * 商品項目一覧項目（項目番号）
	 */
	@PageScope
	public String colNum;
	/**
	 * 商品項目一覧項目（データ内容）
	 */
	@PageScope
	public String colLab;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * csv保存先ファイル名
	 */
	@SubapplicationScope
	public String csvFPath;

	/**
	 * csvファイル項目対応付け
	 */
	@SubapplicationScope
	public Integer[] colOrderList;
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 商品項目で選択されたインデックス
	 */
	@PageScope
	public Integer goodsColSelIdx;
	/**
	 * 商品項目で取消されたインデックス
	 */
	@PageScope
	public Integer goodsColDelIdx;
	/**
	 * CSVデータで選択されたインデックス
	 */
	@PageScope
	public Integer csvSelIdx;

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
	public transient Hmma02491Logic hmma02491Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma02491";

	/**
	 * 商品項目との関連付けのセッションキー
	 */
	public static final String GOODS_COL_LIST_KEY = "hmma02491_goods_col";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * initialize
	 *
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		if( false == this.hmmaCommonLogic.isHaveAuthority( this.hansokuUserDto, PAGE_ID, null ) ) {
			throw new Exception( this.labelHelper.getLabelValue("E0000002") );
		}

		//１ページのデータ件数リスト（プルダウン）の設定
		this.goodsSelColumnItems = new ArrayList<HanyouMastDto>();
        for(HanyouMastDto hDto : (List<HanyouMastDto>) this.goodsColumnItems){
        	if (hDto.isDelflg()) {
        		this.goodsSelColumnItems.add(hDto);
        	}
        }

        //csvからデータリストを取得する。
        this.csvFPath = this.hmma02491Logic.uploadGoodsImpTmp(this.uploadedFile, getHansokuUserDto().getCompanyCd(), getHansokuUserDto().getHaUserId());
        this.goodsDataItems = this.hmma02491Logic.getCsvData(this.csvFPath, this.encode);
        //GrFile.del(this.csvFPath);

		//選択商品リストをセッションに保持
		this.session.setAttribute(GOODS_COL_LIST_KEY, null);



		return null;
	}

	/**
	 * prerender
	 *
	 * @return
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		this.colOrderList = (Integer[])this.session.getAttribute(GOODS_COL_LIST_KEY);
		if (this.colOrderList != null) {
    		for (int i = 0; i < this.goodsSelColumnItems.size(); i++) {
    			if (colOrderList[i] != null) {
    				FormListDto fDto = this.goodsDataItems.get(colOrderList[i]);
    				HanyouMastDto hDto = this.goodsSelColumnItems.get(i);
    				hDto.setColLab("　" + fDto.getLabel());
    				hDto.setColNum(fDto.getValue());
    			} else {
    				HanyouMastDto hDto = this.goodsSelColumnItems.get(i);
    				hDto.setColLab(null);
    				hDto.setColNum(null);
    			}
    		}
		}

		return null;
	}

	/**
	 * [前のステップへ]ボタン
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="goodsColumnItems,encode,importType,uploadedFile,"+TAKE_OVER_PROPERTIES_02400)
	public Class<?> doHmma02490() {

		//項目設定画面に遷移
		return Hmma02490Page.class;
	}

	/**
	 * インポート開始ボタン
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="goodsColumnItems,encode,importType,uploadedFile,colOrderList,"+TAKE_OVER_PROPERTIES_02400)
	public Class<?> doHmma02492() {

		//vacuum実行中チェック
		this.hmma02491Logic.checkVacuum();

		//関連付けがなにもされていない場合はエラー
		this.colOrderList = (Integer[])this.session.getAttribute(GOODS_COL_LIST_KEY);
		if (this.colOrderList == null) {
			throw new SRuntimeException("Eapp1264");
		}

		// 必須項目の関連付けをチェックする
		for( int i = 0; i < this.goodsSelColumnItems.size(); i++ ) {
			HanyouMastDto hanyouMastDto = (HanyouMastDto) this.goodsSelColumnItems.get(i);

			if( hanyouMastDto.getItemName().equals("商品区分") || hanyouMastDto.getItemName().equals("商品名")
					|| hanyouMastDto.getItemName().equals("商品グループID") || hanyouMastDto.getItemName().equals("商品金額")
					|| hanyouMastDto.getItemName().equals("帳票区分") || hanyouMastDto.getItemName().equals("LiveMembersへの表示")) {

				if( this.colOrderList[i] == null ) {
					throw new SRuntimeException("Eapp1264");
		        }
			}
		}

		return Hmma02492Page.class;
	}

	/**
	 * CSVデータの選択ボタン押下処理
	 * @return
	 */
	public void ajaxSelCsvData() {

		this.colOrderList = (Integer[])this.session.getAttribute(GOODS_COL_LIST_KEY);
		if (this.colOrderList == null) {
			this.colOrderList = new Integer[100];
		}
		//商品項目が選択されていない場合は終了
		if (this.goodsColSelIdx == null) {
			return;
		}
		if (this.csvSelIdx == null) {
			return;
		}

		this.colOrderList[this.goodsColSelIdx] = this.csvSelIdx;

		//選択商品リストをセッションに保持
		this.session.setAttribute(GOODS_COL_LIST_KEY, this.colOrderList);

		return;
	}

	/**
	 * 商品項目の取消ボタン押下処理
	 * @return
	 */
	public void ajaxCancelGoodsCol() {

		this.colOrderList = (Integer[])this.session.getAttribute(GOODS_COL_LIST_KEY);
		//設定リストがなければ終了
		if (this.colOrderList == null) {
			return;
		}
		//商品項目が選択されていない場合は終了
		if (this.goodsColDelIdx == null) {
			return;
		}

		this.colOrderList[this.goodsColDelIdx] = null;

		//選択商品リストをセッションに保持
		this.session.setAttribute(GOODS_COL_LIST_KEY, this.colOrderList);

		return;
	}

	/**
	 * CSVの並び順で自動設定
	 * @return
	 */
	public Class<?> doAutoSet() {


		this.colOrderList = (Integer[])this.session.getAttribute(GOODS_COL_LIST_KEY);
		if (this.colOrderList == null) {
			this.colOrderList = new Integer[100];
		}

        for(int i = 0; i < this.goodsDataItems.size(); i++){

        	if (this.goodsSelColumnItems != null && this.goodsSelColumnItems.size() > i) {
        		HanyouMastDto hanDto = this.goodsSelColumnItems.get(i);
        		FormListDto fDto = this.goodsDataItems.get(i);
        		hanDto.setColNum(fDto.getValue());
        		hanDto.setColLab(fDto.getLabel());
        	}
        	if (i >= this.colOrderList.length) {
        		break;
        	}
        	this.colOrderList[i] = i;
        }

		//選択商品リストをセッションに保持
		this.session.setAttribute(GOODS_COL_LIST_KEY, this.colOrderList);

		return null;
	}


/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getGoodsColrowStyleClass() {
		return (goodsSelColumnIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getGoodsDatrowStyleClass() {
		return (goodsDataIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * 商品項目の選択ボタンのクリックダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getDoAddGoodsColOnclick() {

		String label = goodsSelColumnItems.get(goodsSelColumnIndex).getItemName();
		String value = goodsSelColumnItems.get(goodsSelColumnIndex).getItemCd();

		return "onGoodsColButton('" + value + "', '" + label + "', '" + goodsSelColumnIndex + "');";

	}

	/**
	 * 商品項目の取消ボタンのクリックダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getDoDelGoodsColOnclick() {

		String label = goodsSelColumnItems.get(goodsSelColumnIndex).getItemName();
		String value = goodsSelColumnItems.get(goodsSelColumnIndex).getItemCd();

		return "onGoodsColButtonDel('" + value + "', '" + label + "', '" + goodsSelColumnIndex + "');";
	}

	/**
	 * CSVデータの選択ボタンのクリックダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getDoAddDataOnclick() {

		String label = goodsDataItems.get(goodsDataIndex).getLabel();
		String value = goodsDataItems.get(goodsDataIndex).getValue();

		return "onDataButton('" + value + "', '" + label + "', '" + goodsDataIndex + "');";
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}


}
