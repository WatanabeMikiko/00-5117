/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma001;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HanyouMastDto;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.util.UploadedFile;

/**
 * ユーザインポート（項目選択）
 * @author ikemoto
 *
 */
public class Hmma00117Page extends Hmma001Page{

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
	
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/	
	/**
	 * 販促ユーザ項目一覧のIndex
	 */
	@PageScope
	public int usrColumnIndex;
	/**
	 * 販促ユーザ項目一覧
	 */
	@SubapplicationScope
	public List<HanyouMastDto> usrColumnItems;
	/**
	 * 販促ユーザ項目一覧項目（選択チェック）
	 */
	@PageScope
	public boolean delflg;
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
	
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
	/**
	 * メルマガ一覧項目（チェックボックスダミー）
	 */
	@PageScope
	public String dummyChk;
	
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/	
	
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/	
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma001_hmma00117";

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
		//販促ユーザ項目の設定
		if (this.usrColumnItems == null) {
    		List<FormListDto>fList = this.hmCommonLogic.getFormList(null, HmConst.HCD_HA_USER_COLUMN);
    		this.usrColumnItems = new ArrayList<HanyouMastDto>();
            for(FormListDto fDto : (List<FormListDto>) fList){
            	int idx = fDto.getLabel().indexOf("^");
            	HanyouMastDto hDto = new HanyouMastDto();
            	hDto.setItemCd(fDto.getValue());
            	hDto.setItemName(fDto.getLabel());
            	hDto.setHaNote("");
            	if (idx > 0) {
            		String buf1 = fDto.getLabel().substring(0, idx);
            		String buf2 = fDto.getLabel().substring(idx+1, fDto.getLabel().length());
            		hDto.setItemName(buf1);
            		hDto.setHaNote(buf2);
            	}
            	this.usrColumnItems.add(hDto);     	
            }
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
	 * 一覧画面遷移
	 * @return
	 */
	public Class doHmma00100() {
		
		// 一覧画面に遷移
		return Hmma00100Page.class;
	}
	
	/**
	 * 次へボタン
	 * @return
	 */
	public Class doHmma00117() {
		return null;
	}
		
	/**
	 * 次へボタン
	 * @return
	 */
	public Class doHmma00118() {
		
		HanyouMastDto hDto;
		//名前は必須
       	hDto = (HanyouMastDto)this.usrColumnItems.get(0);     	
       	hDto.setDelflg(true);
       	this.usrColumnItems.set(0, hDto);
		//ログインIDは必須
       	hDto = (HanyouMastDto)this.usrColumnItems.get(1);     	
       	hDto.setDelflg(true);
       	this.usrColumnItems.set(1, hDto);
		//パスワードは必須
       	hDto = (HanyouMastDto)this.usrColumnItems.get(2);     	
       	hDto.setDelflg(true);
       	this.usrColumnItems.set(2, hDto);
		
		//項目設定画面に遷移
		return Hmma00118Page.class;
	}
	
	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getUsrColrowStyleClass() {
		return (usrColumnIndex + 1) % 2 == 0 ? "altCellNormal" : "";
	}
	
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMA_LAYOUT_HTML;
	}

	
}
