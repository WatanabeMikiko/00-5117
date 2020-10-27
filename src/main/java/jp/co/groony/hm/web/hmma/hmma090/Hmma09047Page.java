/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.File;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.web.hmma.HmmaPage;

/**
 * レシート表示設定 確認画面
 * @author ikemoto
 *
 */
public class Hmma09047Page extends HmmaPage {
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
		
	/**
	 * ショップロゴファイル名
	 */
	@PageScope
	public String psmReceiptImageFileName;	

	/**
	 * ショップロゴ アップロードフラグ
	 */
	@PageScope
	public boolean uplImageFileFlg;
	
	/**
	 * 店名
	 */
	@PageScope
	public String psmReceiptTenNm;
	/**
	 * 電話番号
	 */
	@PageScope
	public String psmReceiptTenTel;
	/**
	 * 住所
	 */
	@PageScope
	public String psmReceiptTenAdd;
	/**
	 * ヘッダコメント
	 */
	@PageScope
	public String psmReceiptHeader;
	/**
	 * フッタコメント
	 */
	@PageScope
	public String psmReceiptTenFooter;
	/**
	 * レシート印刷設定－施術担当
	 */
	@PageScope
	public String psmReceiptTanto;
	/**
	 * レシート印刷設定－レジ担当
	 */
	@PageScope
	public String psmReceiptRegTanto;
	
	/**
	 * 画面ロジック
	 */
	public transient Hmma09047Logic hmma09047Logic;
	
	/**
	 * オフィス用
	 */
	@SubapplicationScope
	public int officeCd;
	
	@PageScope
	public boolean isTaxIncluded;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	/**
	 * @return
	 */
	public Class initialize() throws Exception {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
    	
    	this.hmma09047Logic.setPsmReceiptImageFileName(this.psmReceiptImageFileName);
    	this.hmma09047Logic.setPsmReceiptTenNm(this.psmReceiptTenNm);
    	this.hmma09047Logic.setPsmReceiptTenTel(this.psmReceiptTenTel);
    	this.hmma09047Logic.setPsmReceiptTenAdd(this.psmReceiptTenAdd);
    	this.hmma09047Logic.setPsmReceiptHeader(this.psmReceiptHeader);
    	this.hmma09047Logic.setPsmReceiptTenFooter(this.psmReceiptTenFooter);
    	this.hmma09047Logic.setPsmReceiptTanto(this.psmReceiptTanto);
    	this.hmma09047Logic.setPsmReceiptRegTanto(this.psmReceiptRegTanto);
    	this.hmma09047Logic.setIsCustomizeNotKeizAndJyusei(this.isCustomizeNotKeizAndJyusei());
    	this.hmma09047Logic.setTaxIncluded(this.isTaxIncluded);
    	
		//ダウンロードパスを設定
		String psmReceiptImageFilePath = 
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
			File.separator +
			HmConst.COMPANY_FOLDER_NAME + 
			File.separator +
			this.hansokuUserDto.getCompanyCd() + 
			File.separator +
			HmConst.OFFICE_FOLDER_NAME + 
			File.separator +
			this.officeCd + 
			File.separator +
			HmConst.POS_FOLDER_NAME + 
			File.separator +
			HmConst.POS_RECEIPT_FOLDER_NAME;
		if(uplImageFileFlg){
			psmReceiptImageFilePath = 
				psmReceiptImageFilePath +
				File.separator +
				HmConst.TEMP_FOLDER_NAME;
		}
		psmReceiptImageFilePath =
			psmReceiptImageFilePath +
			File.separator +
			this.psmReceiptImageFileName;
    	
    	//PDFの出力
    	this.hmma09047Logic.exec(psmReceiptImageFilePath);
    	
		return null;
	}
	
	/**
	 * @return
	 */
	public Class prerender() {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		return null;
	}

}
