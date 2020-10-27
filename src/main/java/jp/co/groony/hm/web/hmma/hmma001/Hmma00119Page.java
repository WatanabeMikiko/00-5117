/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma001;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HanyouMastDto;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.util.UploadedFile;

/**
 * 販促ユーザインポート（項目の関れ付け）
 * @author ikemoto
 *
 */
public class Hmma00119Page extends Hmma001Page{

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
	 * 販促ユーザ項目一覧
	 */
	@SubapplicationScope
	public List<HanyouMastDto> usrColumnItems;
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/	
	/**
	 * 販促ユーザ項目一覧のIndex
	 */
	@PageScope
	public int usrSelColumnIndex;
	/**
	 * 販促ユーザ項目一覧
	 */
	@PageScope
	public List<HanyouMastDto> usrSelColumnItems;
	/**
	 * 販促ユーザ項目一覧項目（項目名）
	 */
	@PageScope
	public String itemName;
	/**
	 * 販促ユーザ項目一覧項目（備考）
	 */
	@PageScope
	public String haNote;
	
	/**
	 * データファイル項目一覧のIndex
	 */
	@PageScope
	public int usrDataIndex;
	/**
	 * データファイル一覧
	 */
	@PageScope
	public List<FormListDto> usrDataItems;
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
	 * 顧客項目一覧項目（項目番号）
	 */
	@PageScope
	public String colNum;
	/**
	 * 顧客項目一覧項目（データ内容）
	 */
	@PageScope
	public String colLab;
	
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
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
	 * 販促ユーザ項目で選択されたインデックス
	 */
	@PageScope
	public Integer usrColSelIdx;
	/**
	 * 販促ユーザ項目で取消されたインデックス
	 */
	@PageScope
	public Integer usrColDelIdx;
	/**
	 * CSVデータで選択されたインデックス
	 */
	@PageScope
	public Integer csvSelIdx;
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	/**
	 * 画面ロジック
	 */
	public transient Hmma00119Logic hmma00119Logic;
	
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma001_hmma00119";

	/**
	 * 顧客項目との関連付けのセッションキー
	 */
	public static final String HA_USR_COL_LIST_KEY = "hmma00119_ha_usr_col";
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	/**
	 * @return
	 * @throws Exception 
	 */
	public Class initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		/*
		// 画面権限のチェック
		if( false == this.hmmaCommonLogic.isHaveAuthority( this.hansokuUserDto, PAGE_ID, null ) ) {
			throw new Exception( this.labelHelper.getLabelValue("E0000002") );
		}
		*/
		//１ページのデータ件数リスト（プルダウン）の設定
		this.usrSelColumnItems = new ArrayList<HanyouMastDto>();
        for(HanyouMastDto hDto : (List<HanyouMastDto>) this.usrColumnItems){
        	if (hDto.isDelflg()) {
        		this.usrSelColumnItems.add(hDto);     	
        	}
        }
        
        //csvからデータリストを取得する。
        this.csvFPath = this.hmma00119Logic.uploadUsrImpTmp(this.uploadedFile, getHansokuUserDto().getCompanyCd(), getHansokuUserDto().getHaUserId());
        this.usrDataItems = this.hmma00119Logic.getCsvData(this.csvFPath, this.encode);
        //GrFile.del(this.csvFPath);
        
		//選択販促ユーザリストをセッションに保持
		this.session.setAttribute(Hmma00119Page.HA_USR_COL_LIST_KEY, null);
        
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
		
		this.colOrderList = (Integer[])this.session.getAttribute(Hmma00119Page.HA_USR_COL_LIST_KEY);
		if (this.colOrderList != null) {
    		for (int i = 0; i < this.usrSelColumnItems.size(); i++) {
    			if (colOrderList[i] != null) {
    				FormListDto fDto = this.usrDataItems.get(colOrderList[i]);
    				HanyouMastDto hDto = this.usrSelColumnItems.get(i);
    				hDto.setColLab("　" + fDto.getLabel());
    				hDto.setColNum(fDto.getValue());
    			} else {
    				HanyouMastDto hDto = this.usrSelColumnItems.get(i);
    				hDto.setColLab(null);
    				hDto.setColNum(null);
    			}
    		}
		}
		
		return null;
	}

	/**
	 * 一覧画面遷移
	 * @return
	 */
	public Class doHmma00100() {
		
		// 一覧画面に遷移
		return Hmma00100Page.class;
	}
	
	/**
	 * 一つ前に戻るボタン
	 * @return
	 */
	public Class doHmma00119() {
		return null;
	}
	
	/**
	 * 一つ前に戻るボタン
	 * @return
	 */
	public Class doHmma00118() {
		
		//項目設定画面に遷移
		return Hmma00118Page.class;
	}
	
	/**
	 * 一つ前に戻るボタン
	 * @return
	 */
	public Class doHmma00117() {
		
		//項目設定画面に遷移
		return Hmma00117Page.class;
	}
	
	/**
	 * インポート開始ボタン
	 * @return
	 */
	public Class doHmma00109() {
		
		this.colOrderList = (Integer[])this.session.getAttribute(Hmma00119Page.HA_USR_COL_LIST_KEY);
		
		//名前が関連付けられていない場合はエラー
		if (this.colOrderList == null || this.colOrderList[0] == null) {
			throw new SRuntimeException("Eapp1011");
		}
		//ログインIDが関連付けられていない場合はエラー
		if (this.colOrderList == null || this.colOrderList[1] == null) {
			throw new SRuntimeException("Eapp1012");
		}
		//パスワードが関連付けられていない場合はエラー
		if (this.colOrderList == null || this.colOrderList[2] == null) {
			throw new SRuntimeException("Eapp1013");
		}
		
		return Hmma00109Page.class;
	}
	
	
	/**
	 * CSVデータの選択ボタン押下処理
	 * @return
	 */
	public void ajaxSelCsvData() {
		
		this.colOrderList = (Integer[])this.session.getAttribute(Hmma00119Page.HA_USR_COL_LIST_KEY);
		if (this.colOrderList == null) {
			this.colOrderList = new Integer[100];
		}
		//顧客項目が選択されていない場合は終了
		if (this.usrColSelIdx == null) {
			return;
		}
		if (this.csvSelIdx == null) {
			return;
		}
		
		this.colOrderList[this.usrColSelIdx] = this.csvSelIdx;
		
		//選択顧客リストをセッションに保持
		this.session.setAttribute(Hmma00119Page.HA_USR_COL_LIST_KEY, this.colOrderList);
		
		return;
	}

	/**
	 * 販促ユーザ項目の取消ボタン押下処理
	 * @return
	 */
	public void ajaxCancelUsrCol() {
		
		this.colOrderList = (Integer[])this.session.getAttribute(Hmma00119Page.HA_USR_COL_LIST_KEY);
		//設定リストがなければ終了
		if (this.colOrderList == null) {
			return;
		}
		//顧客項目が選択されていない場合は終了
		if (this.usrColDelIdx == null) {
			return;
		}
		
		this.colOrderList[this.usrColDelIdx] = null;
		
		//選択顧客リストをセッションに保持
		this.session.setAttribute(Hmma00119Page.HA_USR_COL_LIST_KEY, this.colOrderList);
		
		return;
	}

	/**
	 * CSVの並び順で自動設定
	 * @return
	 */
	public Class doAutoSet() {
		
		
		this.colOrderList = (Integer[])this.session.getAttribute(Hmma00119Page.HA_USR_COL_LIST_KEY);
		if (this.colOrderList == null) {
			this.colOrderList = new Integer[100];
		}
		
        for(int i = 0; i < this.usrDataItems.size(); i++){
        	
        	if (this.usrSelColumnItems != null && this.usrSelColumnItems.size() > i) {
        		HanyouMastDto hanDto = this.usrSelColumnItems.get(i);
        		FormListDto fDto = this.usrDataItems.get(i);
        		hanDto.setColNum(fDto.getValue());
        		hanDto.setColLab(fDto.getLabel());
        	}
        	if (i >= this.colOrderList.length) {
        		break;
        	}
        	this.colOrderList[i] = i;
        } 
		
		//選択顧客リストをセッションに保持
		this.session.setAttribute(Hmma00119Page.HA_USR_COL_LIST_KEY, this.colOrderList);
		
		return null;
	}
	
	
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getUsrColrowStyleClass() {
		return (usrSelColumnIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}
	
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getUsrDatrowStyleClass() {
		return (usrDataIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}
	
	/**
	 * 販促ユーザ項目の選択ボタンのクリックダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getDoAddUsrColOnclick() {
		
		String label = usrSelColumnItems.get(usrSelColumnIndex).getItemName();
		String value = usrSelColumnItems.get(usrSelColumnIndex).getItemCd();
		
		return "onUsrColButton('" + value + "', '" + label + "', '" + usrSelColumnIndex + "');";
		
	}
	
	/**
	 * 販促ユーザ項目の取消ボタンのクリックダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getDoDelUsrColOnclick() {
		
		String label = usrSelColumnItems.get(usrSelColumnIndex).getItemName();
		String value = usrSelColumnItems.get(usrSelColumnIndex).getItemCd();
		
		return "onUsrColButtonDel('" + value + "', '" + label + "', '" + usrSelColumnIndex + "');";
	}
	
	/**
	 * CSVデータの選択ボタンのクリックダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getDoAddDataOnclick() {
		
		String label = usrDataItems.get(usrDataIndex).getLabel();
		String value = usrDataItems.get(usrDataIndex).getValue();
		
		return "onDataButton('" + value + "', '" + label + "', '" + usrDataIndex + "');";
	}
	
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMA_LAYOUT_HTML;
	}

	
}
