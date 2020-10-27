/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;



import java.io.File;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.BeautyDefaultImagesDto;
import jp.co.groony.util.GrFile;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.util.UploadedFile;

/**
 * カルテ画像設定
 * @author T.Ohuchi
 *
 */
public class Hmma090G4Page extends Hmma090Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * カルテ画像ファイル（追加）
	 */
	@SubapplicationScope
	public UploadedFile psmReceiptImageFileForIns;

	/**
	 * カルテ画像ロゴファイル名（追加）
	 */
	@SubapplicationScope
	public String psmReceiptImageFileNameForIns;

	/**
	 * カルテ画像ファイルの伸縮率（追加）
	 */
	@PageScope
	@LongRange(minimum = 10, maximum = 300, target="doInsert,doPsmReceiptImageForInsUpLoad")

	public Integer psmReceiptImageRateForIns;

	/**
	 * カルテ画像ファイル（一覧）
	 */
	@PageScope
	public UploadedFile psmReceiptImageFile;

	/**
	 * カルテ画像ロゴファイル名（一覧）
	 */
	@SubapplicationScope
	public String psmReceiptImageFileName;

	/**
	 * カルテ画像ファイルの伸縮率（一覧）
	 */
	@PageScope
	@LongRange(minimum = 10, maximum = 300, target="doSetting,doPsmReceiptImageUpLoad")
	public Integer psmReceiptImageRate;

	/**
	 * カルテ画像 元ファイル名（追加）
	 */
	@PageScope
	public String orgImageFileNameForIns;

	/**
	 * カルテ画像 元ファイル名（一覧）
	 */
	@PageScope
	public String orgImageFileName;

	/**
	 * カルテ画像 アップロードフラグ（追加）
	 */
	@SubapplicationScope
	public boolean uplImageFileFlgForIns;

	/**
	 * カルテ画像 アップロードフラグ（一覧）
	 */
	@SubapplicationScope
	public boolean uplImageFileFlg;

	/**
	 * 画像ファイルパス（一覧）
	 */
	public String imagePath;

	/**
	 * 画像ファイルパス（追加）
	 */
	public String imagePathForIns;

	/**
	 * 画像ファイル名（追加）
	 */
	@Length(maximum=20, target="doInsert")
	@SubapplicationScope
	public String imageNameForIns;

	/**
	 * 画像ファイル名（一覧）
	 */
	@Length(maximum=20, target="doSetting")
	@SubapplicationScope
	public String imageName;

	/**
	 * カルテ画像情報DTO
	 */
	@SubapplicationScope
	public BeautyDefaultImagesDto defaultImagesDto;

	/**
	 * カルテ画像情報リスト（画面保存バックアップ用）
	 */
	@SubapplicationScope
	public List<BeautyDefaultImagesDto> imageDtoItems;

	public String[] imageDto;

	/**
	 * りスト インデックス
	 */
	@PageScope
	public int imageDtoIndex;


	/**
	 * オフィス用
	 */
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

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma090G4Logic hmma090G4Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma090G4";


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

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//所属店舗グループ設定
		this.syozokuTenpoGroupName =
			this.hmma090G4Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		//画像 アップロードフラグを初期化
		this.uplImageFileFlgForIns = false;
		this.uplImageFileFlg = false;

		String receiptImageDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			this.getHansokuUserDto().getCompanyCd() +
			File.separator +
			HmConst.OFFICE_FOLDER_NAME +
			File.separator +
			this.officeCd +
			File.separator +
			HmConst.TABLET_KARTE_FOLDER_NAME +
			File.separator +
			HmConst.TEMP_FOLDER_NAME;

		// ディレクトリ作成
		GrFile.makeDirectory(new File(receiptImageDir));

		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() throws IOException{
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		this.setAuthority();

		//カルテ画像情報の取得
		this.imageDtoItems = this.hmma090G4Logic.selBeautyDefaultImagesByCoOfId(this.getHansokuUserDto().getCompanyCd(),this.officeCd);
		if( null != this.imageDtoItems && 0 < this.imageDtoItems.size() ){
			//データがある場合そのデータを設定
			for(BeautyDefaultImagesDto thImageDto : this.imageDtoItems){

				//アップロードされたカルテファイルがない場合DBのファイル名を設定
				if(! thImageDto.isUplImageFileFlg()){
					thImageDto.setPsmReceiptImageFileName(thImageDto.getFileName() );
				}
				//DBの元々のカルテ画像ファイル名を設定（更新時ファイル削除用）
				thImageDto.setOrgImageFileName(thImageDto.getFileName());
			}
		}

		//追加用のファイル名
		// ファイル拡張子確認
		String wkFileName = null;

		if( null !=  this.psmReceiptImageFileNameForIns){
			wkFileName = this.psmReceiptImageFileNameForIns;
		}else if( null !=  this.psmReceiptImageFileName){
			wkFileName = this.psmReceiptImageFileName;
		}

		if( null !=  wkFileName){
			int point = wkFileName.lastIndexOf(".");
		    if (point != -1) {
				//カルテ画像保存フォルダ
				String receiptImageDir =
					this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
					HmConst.COMPANY_FOLDER_NAME +
					File.separator +
					this.getHansokuUserDto().getCompanyCd() +
					File.separator +
					HmConst.OFFICE_FOLDER_NAME +
					File.separator +
					this.officeCd +
					File.separator +
					HmConst.TABLET_KARTE_FOLDER_NAME;

		    	String filePoint = wkFileName.substring(point + 1);
		    	Calendar fCal = Calendar.getInstance();
		    	DateFormat fFormat = new SimpleDateFormat("yyMMddHHmmss");
		    	String newName = fFormat.format(fCal.getTime()) + "." + filePoint;
		    	File newImageFile = new File(receiptImageDir + File.separator + HmConst.TEMP_FOLDER_NAME + File.separator + newName );
				//出力先
				File orgImageFile = new File(receiptImageDir + File.separator + HmConst.TEMP_FOLDER_NAME + File.separator + wkFileName);
				orgImageFile.renameTo(newImageFile);

				if( null !=  this.psmReceiptImageFileNameForIns){
					this.psmReceiptImageFileNameForIns = newImageFile.getName();
				}else if( null !=  this.psmReceiptImageFileName){
					this.psmReceiptImageFileName = newImageFile.getName();
				}
		    }
		}

		if( null != this.imageDtoItems && 0 < this.imageDtoItems.size() ){
			//データがある場合そのデータを設定
			for(BeautyDefaultImagesDto thImageDto : imageDtoItems){
				//画像の存在チェック
				if( null != thImageDto.getPsmReceiptImageFileName()  &&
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
						HmConst.TABLET_KARTE_FOLDER_NAME +
						(  thImageDto.isUplImageFileFlg() ? (File.separator + HmConst.TEMP_FOLDER_NAME) : "") +
						File.separator +
						thImageDto.getPsmReceiptImageFileName()))
				{
					//画像が無い場合、エラーメッセージを表示する
					FacesMessageUtil.addInfoMessage("Iapp1954");
				}
			}

			//画像の存在チェック
			if( null != this.psmReceiptImageFileName  &&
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
					HmConst.TABLET_KARTE_FOLDER_NAME +
					(  this.uplImageFileFlg ? (File.separator + HmConst.TEMP_FOLDER_NAME) : "") +
					File.separator +
					this.psmReceiptImageFileName ))
			{
				//画像が無い場合、エラーメッセージを表示する
				FacesMessageUtil.addInfoMessage("Iapp1954");
			}else{
				//データがある場合そのデータを設定
				if( null != this.psmReceiptImageFileName){
					this.imageDtoItems.get(this.imageDtoIndex).setPsmReceiptImageFileName(this.psmReceiptImageFileName);
					this.imageDtoItems.get(this.imageDtoIndex).setUplImageFileFlg(true);
				}
			}
		}

		return null;
	}

	/**
	 * 追加
	 * @return
	 */
	public Class doInsert() throws Exception{

		//追加

		// 最大件数チェック(３画像まで)
		Integer imagesCnt =  this.hmma090G4Logic.imagesDao.selectByImagesCount(this.getHansokuUserDto().getCompanyCd(),this.officeCd );
		if( 3 <= imagesCnt){
			Object[] args = { "３件"};
			throw new SRuntimeException( "Iapp1955", args );
		}

		this.hmma090G4Logic.setBeautyDefaultImages(this, false);

		//カルテ画像 アップロードフラグを初期化
		this.uplImageFileFlgForIns = false;
		this.psmReceiptImageFileNameForIns = null;
		this.imagePathForIns = null;
		this.imageNameForIns = null;

		return null;
	}


	/**
	 * 設定（変更）
	 * @return
	 */
	public Class doSetting() throws Exception{

		//カルテ画像復元
		if( null != this.imageDtoItems && 0 < this.imageDtoItems.size()){

				this.psmReceiptImageFile = imageDtoItems.get( this.imageDtoIndex).getPsmReceiptImageFile();
				this.psmReceiptImageFileName = imageDtoItems.get( this.imageDtoIndex).getPsmReceiptImageFileName();
				this.psmReceiptImageRate = imageDtoItems.get( this.imageDtoIndex).getPsmReceiptImageRate();
				this.defaultImagesDto = imageDtoItems.get( this.imageDtoIndex);
		}

		//変更
		this.hmma090G4Logic.setBeautyDefaultImages(this, true);

		//カルテ画像 アップロードフラグを初期化
		this.uplImageFileFlg = false;
		this.psmReceiptImageFileName = null;
		this.imagePath = null;
		this.defaultImagesDto = null;

		return null;
	}

	/**
	 * 画像表示可否（追加）
	 */
	public boolean getpsmReceiptImageDispForIns(){
		return (this.psmReceiptImageFileNameForIns != null);
	}

	/**
	 * 画像表示可否（一覧）
	 */
	public boolean getpsmReceiptImageDisp(){
		return (this.psmReceiptImageFileName != null);
	}

	/**
	 * 保存 活性・不活性化指定
	 * @return
	 * @throws IOException
	 */
	public boolean getdoSettingDisabled() throws IOException{

		//カルテ画像情報が存在する場合　活性
		if( null != this.imageDtoItems && 0 < this.imageDtoItems.size()){
			return false;
		}

		return true;
	}

	/**
	 * 画像のソース
	 */
	public String getpsmReceiptImageForInsSrc() throws IOException{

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
				HmConst.TABLET_KARTE_FOLDER_NAME +
				(this.uplImageFileFlgForIns ? (File.separator + HmConst.TEMP_FOLDER_NAME) : "") +
				File.separator +
				this.psmReceiptImageFileNameForIns)){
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
			HmConst.TABLET_KARTE_FOLDER_NAME +
			(this.uplImageFileFlgForIns ? ("/" + HmConst.TEMP_FOLDER_NAME) : "");

		return  "hmma09099.html?printType=" + HmConst.PRINT_TYPE_BINARY + "&dataPath=" + psmReceiptImageFilePath + "/" + this.psmReceiptImageFileNameForIns;
	}

	/**
	 * 画像のソース
	 */
	public String getpsmReceiptImageSrc() throws IOException{

		if( null != this.imageDtoItems && 0 < this.imageDtoItems.size() ){
			//データがある場合そのデータを設定
			//画像の存在チェック
			if( null != this.imageDtoItems.get(this.imageDtoIndex).getPsmReceiptImageFileName()  &&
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
					HmConst.TABLET_KARTE_FOLDER_NAME +
					( this.imageDtoItems.get(this.imageDtoIndex).isUplImageFileFlg() ? (File.separator + HmConst.TEMP_FOLDER_NAME) : "") +
					File.separator +
					this.imageDtoItems.get(this.imageDtoIndex).getPsmReceiptImageFileName() )){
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
				HmConst.TABLET_KARTE_FOLDER_NAME +
				( this.imageDtoItems.get(this.imageDtoIndex).isUplImageFileFlg() ? ("/" + HmConst.TEMP_FOLDER_NAME) : "");

			return  "hmma09099.html?printType=" + HmConst.PRINT_TYPE_BINARY + "&dataPath=" + psmReceiptImageFilePath + "/" +  this.imageDtoItems.get(this.imageDtoIndex).getPsmReceiptImageFileName();

		}
		return "";
	}


	/**
	 * カルテ画像アップロード処理（追加）
	 * @throws IOException
	 */
	public Class doPsmReceiptImageForInsUpLoad() throws Exception {
		if(this.psmReceiptImageFileForIns != null){
			this.uplImageFileFlgForIns = this.hmma090G4Logic.uplReceiptImageFile(this.psmReceiptImageFileForIns, this.hansokuUserDto.getCompanyCd(),this.officeCd, this.psmReceiptImageRateForIns);
			this.psmReceiptImageFileNameForIns = GrFile.getFileName(this.psmReceiptImageFileForIns.getName());
		}

		return null;
	}

	/**
	 * カルテ画像アップロード処理（一覧）
	 * @throws IOException
	 */
	public Class doPsmReceiptImageUpLoad() throws Exception {
		if( null != this.imageDtoItems && 0 < this.imageDtoItems.size()){
			if( this.imageDtoItems.get(this.imageDtoIndex).getPsmReceiptImageFile() != null){
				this.psmReceiptImageFile = this.imageDtoItems.get(this.imageDtoIndex).getPsmReceiptImageFile() ;
				this.uplImageFileFlg = this.hmma090G4Logic.uplReceiptImageFile(this.psmReceiptImageFile, this.hansokuUserDto.getCompanyCd(),this.officeCd, this.psmReceiptImageRate);
				this.psmReceiptImageFileName = GrFile.getFileName(this.psmReceiptImageFile.getName());
				this.imageName = this.imageDtoItems.get(this.imageDtoIndex).getPsmReceiptImageFileName() ;
			}
		}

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

}
