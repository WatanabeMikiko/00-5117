/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;



import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.util.UploadedFile;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.PosSystemManageDto;
import jp.co.groony.util.GrFile;

/**
 * レシート表示設定
 * @author T.Anzawa
 *
 */
public class Hmma09046Page extends Hmma090Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * ショップロゴファイル
	 */
	@PageScope
	public UploadedFile psmReceiptImageFile;

	/**
	 * ショップロゴファイル名
	 */
	@SubapplicationScope
	public String psmReceiptImageFileName;

	/**
	 * ショップロゴファイルの伸縮率
	 */
	@PageScope
	@LongRange(minimum = 10, maximum = 300, target="doSetting,doPsmReceiptImageUpLoad")
	public Integer psmReceiptImageRate;

	/**
	 * ショップロゴ 元ファイル名
	 */
	@PageScope
	public String orgImageFileName;

	/**
	 * ショップロゴ アップロードフラグ
	 */
	@SubapplicationScope
	public boolean uplImageFileFlg;

	/**
	 * ショップロゴ 削除フラグ
	 */
	@SubapplicationScope
	public boolean delImageFileFlg;

	/**
	 * 店名
	 */
	@Length(maximum=100, target="doSetting,doPdf")
	@SubapplicationScope
	public String psmReceiptTenNm;
	/**
	 * 電話番号
	 */
	@Length(maximum=30, target="doSetting,doPdf")
	@SubapplicationScope
	public String psmReceiptTenTel;
	/**
	 * 住所
	 */
	@Length(maximum=100, target="doSetting,doPdf")
	@SubapplicationScope
	public String psmReceiptTenAdd;
	/**
	 * ヘッダコメント
	 */
	@Length(maximum=250, target="doSetting,doPdf")
	@SubapplicationScope
	public String psmReceiptHeader;
	/**
	 * フッタコメント
	 */
	@Length(maximum=250, target="doSetting,doPdf")
	@SubapplicationScope
	public String psmReceiptTenFooter;
	/**
	 * レシート印刷設定－施術担当
	 */
	@SubapplicationScope
	public String psmReceiptTanto;
	/**
	 * レシート印刷設定－レジ担当
	 */
	@SubapplicationScope
	public String psmReceiptRegTanto;

	/**
	 * 確認用ＰＤＦボタンフラグ
	 */
	@PageScope
	public boolean pdfButtonFlg;

	/**
	 * 確認用ＰＤＦ表示フラグ
	 */
	@PageScope
	public boolean pdfViewFlg;

	/**
	 * POS管理
	 */
	@PageScope
	public PosSystemManageDto psmDto;

	/**
	 * POS管理リスト（画面保存バックアップ用）
	 */
	@SubapplicationScope
	public List<PosSystemManageDto> psmItems;

	/**
	 * オフィス用
	 */
	@SubapplicationScope
	public String ofName;

	@SubapplicationScope
	public int officeCd;


/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 従来版POSレジの推奨コメント表示フラグ
	 */
	@PageScope
	public boolean windowsRecommendationDisp;

	/**
	 * android版POSレジの推奨コメント表示フラグ
	 */
	@PageScope
	public boolean androidRecommendationDisp;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma09046Logic hmma09046Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma09046";

	@SubapplicationScope
	public boolean isTaxIncluded;


/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//所属店舗グループ設定
		this.syozokuTenpoGroupName =
			this.hmma09046Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		//確認用ＰＤＦ表示フラグにfalseを設定
		this.pdfButtonFlg = false;
		this.pdfViewFlg = false;

		//POS管理の取得
		this.psmDto = this.hmma09046Logic.selPosSystemManageByCompanyCd(this.getHansokuUserDto().getCompanyCd(),this.officeCd);

		//POS管理バックアップ
		this.psmItems = new ArrayList<PosSystemManageDto>();
		this.psmItems.add(this.psmDto);

		//ショップロゴ アップロードフラグを初期化
		this.uplImageFileFlg = false;

		//ショップロゴ 削除フラグを初期化
		this.delImageFileFlg = false;

		if(this.psmDto == null){
			//データがない場合初期値を設定
			this.psmReceiptTenNm = null;
			this.psmReceiptTenTel = null;
			this.psmReceiptTenAdd = null;
			this.psmReceiptHeader = null;
			this.psmReceiptTenFooter = null;
			this.psmReceiptTanto = "true";
			this.psmReceiptRegTanto = "true";
			this.isTaxIncluded = false;
		}else{
			//データがある場合そのデータを設定
			this.psmReceiptTenNm = this.psmDto.getPsmReceiptTenNm();
			this.psmReceiptTenTel = this.psmDto.getPsmReceiptTenTel();
			this.psmReceiptTenAdd = this.psmDto.getPsmReceiptTenAdd();
			this.psmReceiptHeader = this.psmDto.getPsmReceiptHeader();
			this.psmReceiptTenFooter = this.psmDto.getPsmReceiptTenFooter();
			this.psmReceiptTanto = Boolean.toString(this.psmDto.isPsmReceiptTanto());
			this.psmReceiptRegTanto = Boolean.toString(this.psmDto.isPsmReceiptRegTanto());
			this.isTaxIncluded = this.psmDto.isTaxIncluded();
			//アップロードされたショップロゴファイルがない場合DBのファイル名を設定
			if(!this.uplImageFileFlg){
				this.psmReceiptImageFileName = this.psmDto.getPsmReceiptImage();
			}

			//DBの元々のショップロゴファイル名を設定（更新時ファイル削除用）
			this.orgImageFileName = this.psmDto.getPsmReceiptImage();

		}

		//機種区分ごとの推奨メッセージ表示フラグ設定
		this.windowsRecommendationDisp = false;
		this.androidRecommendationDisp = false;
		List<String> modelKbnList = this.hmma09046Logic.selectPotModelKbn(this.getHansokuUserDto().getCompanyCd(), this.officeCd);
		for(String modelKbn : modelKbnList){
			if(HmConst.MODEL_KBN_WINDOWS.equals(modelKbn)){
				//従来版POSレジ
				this.windowsRecommendationDisp = true;
			}else if(HmConst.MODEL_KBN_ANDROID.equals(modelKbn)){
				//android版POSレジ
				this.androidRecommendationDisp = true;
			}
		}

		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() throws IOException{
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		this.setAuthority();

		//PDF表示フラグ設定
		if(this.pdfButtonFlg){
			this.pdfButtonFlg = false;
			this.pdfViewFlg = true;
		}else{
			this.pdfViewFlg = false;
		}

		//画像の存在チェック
		if(this.psmReceiptImageFileName != null &&
				!GrFile.isExistFile(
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
				HmConst.POS_RECEIPT_FOLDER_NAME +
				(this.uplImageFileFlg ? (File.separator + HmConst.TEMP_FOLDER_NAME) : "") +
				File.separator +
				this.psmReceiptImageFileName)){
			//画像が無い場合、エラーメッセージを表示する
			FacesMessageUtil.addInfoMessage("Iapp1911");
		}

		return null;
	}

	/**
	 * 設定
	 * @return
	 */
	public Class<?> doSetting() throws Exception{

		//POS管理復元
		this.psmDto = this.psmItems.get(0);

		//設定
		this.hmma09046Logic.setPosSystemManage(this);

		//ショップロゴ アップロードフラグを初期化
		this.uplImageFileFlg = false;

		//ショップロゴ 削除フラグを初期化
		this.delImageFileFlg = false;

		return null;
	}

	/**
	 * 画像表示可否
	 */
	public boolean getpsmReceiptImageDisp(){
		return (this.psmReceiptImageFileName != null);
	}

	/**
	 * 画像のソース
	 */
	public String getpsmReceiptImageSrc() throws IOException{

		//画像の存在チェック
		if(!GrFile.isExistFile(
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
				HmConst.POS_RECEIPT_FOLDER_NAME +
				(this.uplImageFileFlg ? (File.separator + HmConst.TEMP_FOLDER_NAME) : "") +
				File.separator +
				this.psmReceiptImageFileName)){
			return "";
		}

		//ダウンロードパスを設定
		String psmReceiptImageFilePath =
			HmConst.COMPANY_FOLDER_NAME +
			"/" +
			this.hansokuUserDto.getCompanyCd() +
			"/" +
			HmConst.OFFICE_FOLDER_NAME +
			"/" +
			this.officeCd +
			"/" +
			HmConst.POS_FOLDER_NAME +
			"/" +
			HmConst.POS_RECEIPT_FOLDER_NAME +
			(this.uplImageFileFlg ? ("/" + HmConst.TEMP_FOLDER_NAME) : "");

		return  "hmma09099.html?printType=" + HmConst.PRINT_TYPE_BINARY + "&dataPath=" + psmReceiptImageFilePath + "/" + this.psmReceiptImageFileName;
	}

	/**
	 * ショップロゴアップロード処理
	 * @throws IOException
	 */
	public Class<?> doPsmReceiptImageUpLoad() throws Exception {
		if(this.psmReceiptImageFile != null){
			this.uplImageFileFlg = this.hmma09046Logic.uplReceiptImageFile(this.psmReceiptImageFile, this.hansokuUserDto.getCompanyCd(),this.officeCd, this.psmReceiptImageRate);
			this.psmReceiptImageFileName = GrFile.getFileName(this.psmReceiptImageFile.getName());
			this.delImageFileFlg = false;
		}

		return null;
	}

	/**
	 * ショップロゴ削除処理
	 * @throws IOException
	 */
	public Class<?> doPsmReceiptImageDelete() throws Exception {
		if(this.psmReceiptImageFileName != null){
			this.uplImageFileFlg = false;
			this.psmReceiptImageFileName = null;
			this.delImageFileFlg = true;
		}

		return null;
	}

	/**
	 * 確認用ＰＤＦ表示
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doPdf() {

		//確認用ＰＤＦボタンフラグにtrueを設定
		this.pdfButtonFlg = true;

		return null;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * レシート印刷設定－施術担当のValue
	 */
	public String getPsmReceiptTanto0Value(){

		return "true";
	}

	/**
	 * レシート印刷設定－施術担当のValue
	 */
	public String getPsmReceiptTanto1Value(){

		return "false";
	}

	/**
	 * レシート印刷設定－レジ担当のValue
	 */
	public String getPsmReceiptRegTanto0Value(){

		return "true";
	}

	/**
	 * レシート印刷設定－レジ担当のValue
	 */
	public String getPsmReceiptRegTanto1Value(){

		return "false";
	}

}
