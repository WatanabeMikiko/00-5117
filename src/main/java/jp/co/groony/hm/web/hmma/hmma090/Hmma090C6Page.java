/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HanyouMastDto;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.util.UploadedFile;

/**
 * シフトパターンインポート（項目の関連付け）
 * @author ube
 *
 */
public class Hmma090C6Page extends Hmma090Page{

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
	/**
	 * オフィスコード
	 */
	@SubapplicationScope
	public Integer officeCd;

	/**
	 * 店舗名
	 */
	@SubapplicationScope
	public String ofName;

	/**
	 * 年
	 */
	@SubapplicationScope
	public String year;

	/**
	 * 月
	 */
	@SubapplicationScope
	public String month;

	/**
	 * 担当者名リスト
	 */
	@SubapplicationScope
	public List<FormListDto> targetStaffNames;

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

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * シフト項目一覧のIndex
	 */
	@PageScope
	public int shiftSelColumnIndex;
	/**
	 * シフト項目一覧
	 */
	@PageScope
	public List<HanyouMastDto> shiftSelColumnItems;
	/**
	 * シフト項目一覧項目（スタッフ名）
	 */
	@PageScope
	public String itemName;
	/**
	 * シフト項目一覧項目（項目番号）
	 */
	@PageScope
	public String colNum;
	/**
	 * シフト項目一覧項目（データ内容）
	 */
	@PageScope
	public String colLab;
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
	 * シフト項目で選択されたインデックス
	 */
	@PageScope
	public Integer shiftColSelIdx;
	/**
	 * シフト項目で取消されたインデックス
	 */
	@PageScope
	public Integer shiftColDelIdx;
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
	public transient Hmma090C6Logic hmma090C6Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma090C6";

	/**
	 * 商品項目との関連付けのセッションキー
	 */
	public static final String SHIFT_COL_LIST_KEY = "hmma090C6_shift_col";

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
		this.shiftSelColumnItems = new ArrayList<HanyouMastDto>();
        for(FormListDto fDto : (List<FormListDto>) this.targetStaffNames){
        	HanyouMastDto hDto = new HanyouMastDto();
        	hDto.setItemName(fDto.getLabel());
        	Integer itemCd = this.shiftSelColumnItems.size() + 1;
        	hDto.setItemCd(itemCd.toString());
        	this.shiftSelColumnItems.add(hDto);
        }

        //csvからデータリストを取得する。
        this.csvFPath = this.hmma090C6Logic.uploadGoodsImpTmp(this.uploadedFile, getHansokuUserDto().getCompanyCd(), getHansokuUserDto().getHaUserId());
        this.goodsDataItems = this.hmma090C6Logic.getCsvData(this.csvFPath, this.encode);
        //GrFile.del(this.csvFPath);

		//選択商品リストをセッションに保持
		this.session.setAttribute(SHIFT_COL_LIST_KEY, null);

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

		this.colOrderList = (Integer[])this.session.getAttribute(SHIFT_COL_LIST_KEY);
		if (this.colOrderList != null) {
    		for (int i = 0; i < this.shiftSelColumnItems.size(); i++) {
    			if (colOrderList[i] != null) {
    				FormListDto fDto = this.goodsDataItems.get(colOrderList[i]);
    				HanyouMastDto hDto = this.shiftSelColumnItems.get(i);
    				hDto.setColLab("　" + fDto.getLabel());
    				hDto.setColNum(fDto.getValue());
    			} else {
    				HanyouMastDto hDto = this.shiftSelColumnItems.get(i);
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
	@TakeOver(type=TakeOverType.INCLUDE, properties="encode,importType,uploadedFile,"+TAKE_OVER_PROPERTIES_09000)
	public Class<?> doHmma090C4() {

		//項目設定画面に遷移
		return Hmma090C4Page.class;
	}

	/**
	 * インポート開始ボタン
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="encode,importType,uploadedFile,colOrderList,"+TAKE_OVER_PROPERTIES_09000)
	public Class<?> doHmma090C7() {

		//関連付けがなにもされていない場合はエラー
		this.colOrderList = (Integer[])this.session.getAttribute(SHIFT_COL_LIST_KEY);
		if (this.colOrderList == null) {
			throw new SRuntimeException("Eapp1264");
		}

		// 選択されていない項目をチェックする
		for( int i = 0; i < this.targetStaffNames.size(); i++ ) {
			if( this.colOrderList[i] == null ) {
				throw new SRuntimeException("Eapp1264");
			}
		}
		return Hmma090C7Page.class;
	}

	/**
	 * CSVデータの選択ボタン押下処理
	 * @return
	 */
	public void ajaxSelCsvData() {

		this.colOrderList = (Integer[])this.session.getAttribute(SHIFT_COL_LIST_KEY);
		if (this.colOrderList == null) {
			this.colOrderList = new Integer[100];
		}
		//商品項目が選択されていない場合は終了
		if (this.shiftColSelIdx == null) {
			return;
		}
		if (this.csvSelIdx == null) {
			return;
		}

		this.colOrderList[this.shiftColSelIdx] = this.csvSelIdx;

		//選択商品リストをセッションに保持
		this.session.setAttribute(SHIFT_COL_LIST_KEY, this.colOrderList);

		return;
	}

	/**
	 * 商品項目の取消ボタン押下処理
	 * @return
	 */
	public void ajaxCancelShiftCol() {

		this.colOrderList = (Integer[])this.session.getAttribute(SHIFT_COL_LIST_KEY);
		//設定リストがなければ終了
		if (this.colOrderList == null) {
			return;
		}
		//商品項目が選択されていない場合は終了
		if (this.shiftColDelIdx == null) {
			return;
		}

		this.colOrderList[this.shiftColDelIdx] = null;

		//選択商品リストをセッションに保持
		this.session.setAttribute(SHIFT_COL_LIST_KEY, this.colOrderList);

		return;
	}

	/**
	 * CSVの並び順で自動設定
	 * @return
	 */
	public Class<?> doAutoSet() {


		this.colOrderList = (Integer[])this.session.getAttribute(SHIFT_COL_LIST_KEY);
		if (this.colOrderList == null) {
			this.colOrderList = new Integer[100];
		}

		for(int i = 0; i < this.goodsDataItems.size(); i++){

			if (this.shiftSelColumnItems != null && this.shiftSelColumnItems.size() > i) {
				HanyouMastDto hanDto = this.shiftSelColumnItems.get(i);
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
		this.session.setAttribute(SHIFT_COL_LIST_KEY, this.colOrderList);

		return null;
	}


/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getShiftColrowStyleClass() {
		return (shiftSelColumnIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getShiftDatrowStyleClass() {
		return (goodsDataIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * 商品項目の選択ボタンのクリックダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getDoAddShiftColOnclick() {

		String label = shiftSelColumnItems.get(shiftSelColumnIndex).getItemName();
		String value = shiftSelColumnItems.get(shiftSelColumnIndex).getItemCd();

		return "onShiftColButton('" + value + "', '" + label + "', '" + shiftSelColumnIndex + "');";

	}

	/**
	 * 商品項目の取消ボタンのクリックダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getDoDelShiftColOnclick() {

		String label = shiftSelColumnItems.get(shiftSelColumnIndex).getItemName();
		String value = shiftSelColumnItems.get(shiftSelColumnIndex).getItemCd();

		return "onShiftColButtonDel('" + value + "', '" + label + "', '" + shiftSelColumnIndex + "');";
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
