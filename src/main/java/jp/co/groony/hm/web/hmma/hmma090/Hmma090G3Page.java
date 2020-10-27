/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;



import java.io.File;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.BeautyDiagnosisDetailsDto;
import jp.co.groony.hm.dto.BeautyDiagnosisTitleDto;
import jp.co.groony.hm.dto.BeautyThumbnailCatalogDto;
import jp.co.groony.hm.dto.BeautyThumbnailLinkDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.util.GrFile;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.util.UploadedFile;

/**
 * サムネイル画像設定
 * @author T.Ohuchi
 *
 */
public class Hmma090G3Page extends Hmma090Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * サムネイル画像ファイル（追加）
	 */
	@SubapplicationScope
	public UploadedFile psmReceiptImageFileForIns;

	/**
	 * サムネイル画像ロゴファイル名（追加）
	 */
	@SubapplicationScope
	public String psmReceiptImageFileNameForIns;

	/**
	 * サムネイル画像ファイルの伸縮率（追加）
	 */
	@PageScope
	@LongRange(minimum = 10, maximum = 300, target="doInsert,doPsmReceiptImageForInsUpLoad")

	public Integer psmReceiptImageRateForIns;

	/**
	 * サムネイル画像ファイル（一覧）
	 */
	@PageScope
	public UploadedFile psmReceiptImageFile;

	/**
	 * サムネイル画像ロゴファイル名（一覧）
	 */
	@SubapplicationScope
	public String psmReceiptImageFileName;

	/**
	 * サムネイル画像ファイルの伸縮率（一覧）
	 */
	@PageScope
	@LongRange(minimum = 10, maximum = 300, target="doSetting,doPsmReceiptImageUpLoad")
	public Integer psmReceiptImageRate;

	/**
	 * サムネイル画像 元ファイル名（追加）
	 */
	@PageScope
	public String orgImageFileNameForIns;

	/**
	 * サムネイル画像 元ファイル名（一覧）
	 */
	@PageScope
	public String orgImageFileName;

	/**
	 * サムネイル画像 アップロードフラグ（追加）
	 */
	@SubapplicationScope
	public boolean uplImageFileFlgForIns;

	/**
	 * サムネイル画像 アップロードフラグ（一覧）
	 */
	@SubapplicationScope
	public boolean uplImageFileFlg;

	/**
	 * タイトル(大項目)コード（追加用）
	 */
	@SubapplicationScope
	public Integer titleCategoryCdForIns;

	/**
	 * タイトル(大項目)コード（一覧用）
	 */
	@SubapplicationScope
	public Integer titleCategoryCd;

	/**
	 * 項目(小項目)コード（一覧用）
	 */
	public Integer detailsCategoryCd;


	/**
	 * 画像ファイルパス（一覧）
	 */
	public String catalogPath;

	/**
	 * 画像ファイルパス（追加）
	 */
	public String catalogPathForIns;


	/**
	 * Beauty診断タイトル情報リスト
	 */
	@SubapplicationScope
	public List<BeautyDiagnosisTitleDto> beautyDiagnosisTitleDtoItems;

	/**
	 * カテゴリ１リスト(Beauty診断項目情報)（追加）
	 */
	@PageScope
	public List<FormListDto> catalog1ForInsItems;

	/**
	 * カテゴリ１（追加）
	 */
	@SubapplicationScope
	public String catalog1ForIns;

	/**
	 * カテゴリ１　タイトル（追加）
	 */
	@SubapplicationScope
	public String catalog1ForInsTitle;

	/**
	 * カテゴリ１　タイトルコード（追加）
	 */
	@SubapplicationScope
	public Integer catalog1ForInsTitleCd;

	/**
	 * カテゴリ２リスト(Beauty診断項目情報)（追加）
	 */
	@PageScope
	public List<FormListDto> catalog2ForInsItems;

	/**
	 * カテゴリ２（追加）
	 */
	@SubapplicationScope
	public String catalog2ForIns;

	/**
	 * カテゴリ２　タイトル（追加）
	 */
	@SubapplicationScope
	public String catalog2ForInsTitle;

	/**
	 * カテゴリ２　タイトルコード（追加）
	 */
	@SubapplicationScope
	public Integer catalog2ForInsTitleCd;

	/**
	 * カテゴリ３リスト(Beauty診断項目情報)（追加）
	 */
	@PageScope
	public List<FormListDto> catalog3ForInsItems;

	/**
	 * カテゴリ３（追加）
	 */
	@SubapplicationScope
	public String catalog3ForIns;

	/**
	 * カテゴリ３　タイトル（追加）
	 */
	@SubapplicationScope
	public String catalog3ForInsTitle;

	/**
	 * カテゴリ３　タイトルコード（追加）
	 */
	@SubapplicationScope
	public Integer catalog3ForInsTitleCd;

	/**
	 * カテゴリ４リスト(Beauty診断項目情報)（追加）
	 */
	@PageScope
	public List<FormListDto> catalog4ForInsItems;

	/**
	 * カテゴリ４（追加）
	 */
	@SubapplicationScope
	public String catalog4ForIns;

	/**
	 * カテゴリ４　タイトル（追加）
	 */
	@SubapplicationScope
	public String catalog4ForInsTitle;

	/**
	 * カテゴリ４　タイトルコード（追加）
	 */
	@SubapplicationScope
	public Integer catalog4ForInsTitleCd;

	/**
	 * サムネイル画像情報DTO
	 */
	@SubapplicationScope
	public BeautyThumbnailCatalogDto thumbnailCatalogDto;

	/**
	 * カテゴリ１リスト(Beauty診断項目情報)（一覧）
	 */
	@PageScope
	public List<FormListDto> catalog1Items;

	/**
	 * カテゴリ１（一覧）
	 */
	@SubapplicationScope
	public String catalog1;

	/**
	 * カテゴリ１　タイトル（一覧）
	 */
	@SubapplicationScope
	public String catalog1Title;

	/**
	 * カテゴリ１　タイトルコード（一覧）
	 */
	@SubapplicationScope
	public Integer catalog1TitleCd;

	/**
	 * カテゴリ２リスト(Beauty診断項目情報)（一覧）
	 */
	@PageScope
	public List<FormListDto> catalog2Items;

	/**
	 * カテゴリ２（一覧）
	 */
	@SubapplicationScope
	public String catalog2;

	/**
	 * カテゴリ２　タイトル（一覧）
	 */
	@SubapplicationScope
	public String catalog2Title;

	/**
	 * カテゴリ２　タイトルコード（一覧）
	 */
	@SubapplicationScope
	public Integer catalog2TitleCd;

	/**
	 * カテゴリ３リスト(Beauty診断項目情報)（一覧）
	 */
	@PageScope
	public List<FormListDto> catalog3Items;

	/**
	 * カテゴリ３（一覧）
	 */
	@SubapplicationScope
	public String catalog3;

	/**
	 * カテゴリ３　タイトル（一覧）
	 */
	@SubapplicationScope
	public String catalog3Title;

	/**
	 * カテゴリ３　タイトルコード（一覧）
	 */
	@SubapplicationScope
	public Integer catalog3TitleCd;

	/**
	 * カテゴリ４リスト(Beauty診断項目情報)（一覧）
	 */
	@PageScope
	public List<FormListDto> catalog4Items;

	/**
	 * カテゴリ４（一覧）
	 */
	@SubapplicationScope
	public String catalog4;

	/**
	 * カテゴリ４　タイトル（一覧）
	 */
	@SubapplicationScope
	public String catalog4Title;

	/**
	 * カテゴリ４　タイトルコード（一覧）
	 */
	@SubapplicationScope
	public Integer catalog4TitleCd;

	/**
	 * カタログコード（一覧）
	 */
	@PageScope
	public Integer catalogCd;

	/**
	 * サムネイル画像情報リスト（画面保存バックアップ用）
	 */
	@SubapplicationScope
	public List<BeautyThumbnailCatalogDto> catalogDtoItems;

	public String[] catalogDto;

	/**
	 * りスト インデックス
	 */
	@SubapplicationScope
	public int catalogDtoIndex;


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

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma090G3Logic hmma090G3Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma090G3";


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
			this.hmma090G3Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		//サムネイル アップロードフラグを初期化
		this.uplImageFileFlgForIns = false;
		this.uplImageFileFlg = false;

		// Beauty診断タイトル情報(サムネイル画像を使用)を最大４件
		this.beautyDiagnosisTitleDtoItems = this.hmma090G3Logic.getBeautyDiagnosisTitleDtoList(this.getHansokuUserDto().getCompanyCd(),this.officeCd);

		if( null != this.beautyDiagnosisTitleDtoItems && 0 < this.beautyDiagnosisTitleDtoItems.size()){
			int foridx = 0;
			for(BeautyDiagnosisTitleDto titleDto : (List<BeautyDiagnosisTitleDto>) this.beautyDiagnosisTitleDtoItems ){

				//カテゴリ１
				if( 0 == foridx && 1 <= this.beautyDiagnosisTitleDtoItems.size() ){
					int categoryCd1 = this.beautyDiagnosisTitleDtoItems.get(foridx).getTitleCategoryCd().intValue();
					//カテゴリ１情報取得
					// this.catalog1ForInsItems= getCatalogList( this.getHansokuUserDto().getCompanyCd(),this.officeCd, categoryCd1, foridx ) ;
					this.catalog1Items= getCatalogList( this.getHansokuUserDto().getCompanyCd(),this.officeCd, categoryCd1, foridx ) ;
					this.catalog1ForInsItems= this.catalog1Items;
				}

				//カテゴリ２
				if( 1 == foridx && 2 <= this.beautyDiagnosisTitleDtoItems.size() ){
					int categoryCd2 = this.beautyDiagnosisTitleDtoItems.get(foridx).getTitleCategoryCd().intValue();
					//カテゴリ２情報取得
					// this.catalog2ForInsItems= getCatalogList( this.getHansokuUserDto().getCompanyCd(),this.officeCd, categoryCd2, foridx ) ;
					this.catalog2Items= getCatalogList( this.getHansokuUserDto().getCompanyCd(),this.officeCd, categoryCd2, foridx ) ;
					this.catalog2ForInsItems= this.catalog2Items;
				}

				//カテゴリ３
				if( 2 == foridx && 3 <= this.beautyDiagnosisTitleDtoItems.size() ){
					int categoryCd3 = this.beautyDiagnosisTitleDtoItems.get(foridx).getTitleCategoryCd().intValue();
					//カテゴリ３情報取得
					// this.catalog3ForInsItems= getCatalogList( this.getHansokuUserDto().getCompanyCd(),this.officeCd, categoryCd3, foridx ) ;
					this.catalog3Items= getCatalogList( this.getHansokuUserDto().getCompanyCd(),this.officeCd, categoryCd3, foridx ) ;
					this.catalog3ForInsItems = this.catalog3Items;
				}

				//カテゴリ４
				if( 3 == foridx && 4 <= this.beautyDiagnosisTitleDtoItems.size() ){
					int categoryCd4 = this.beautyDiagnosisTitleDtoItems.get(foridx).getTitleCategoryCd().intValue();
					//カテゴリ４情報取得
					// this.catalog4ForInsItems= getCatalogList( this.getHansokuUserDto().getCompanyCd(),this.officeCd, categoryCd4, foridx ) ;
					this.catalog4Items= getCatalogList( this.getHansokuUserDto().getCompanyCd(),this.officeCd, categoryCd4, foridx ) ;
					this.catalog4ForInsItems = this.catalog4Items;
				}
				foridx ++;
			}
		}

		if (catalog1ForIns == null) {
			catalog1ForIns = "0";
		}
		if (catalog2ForIns == null) {
			catalog2ForIns = "0";
		}
		if (catalog3ForIns == null) {
			catalog3ForIns = "0";
		}
		if (catalog4ForIns == null) {
			catalog4ForIns = "0";
		}
		if (catalog1 == null) {
			catalog1 = "0";
		}
		if (catalog2 == null) {
			catalog2 = "0";
		}
		if (catalog3 == null) {
			catalog3 = "0";
		}
		if (catalog4 == null) {
			catalog4 = "0";
		}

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

		//サムネイル画像情報の取得

		//追加用のファイル名
		// ファイル拡張子確認
		String wkFileName = null;

		if( null !=  this.psmReceiptImageFileNameForIns){
			wkFileName = this.psmReceiptImageFileNameForIns;
		}else if( null !=  this.psmReceiptImageFileName){
			wkFileName = this.psmReceiptImageFileName;
		}

		if( null ==  wkFileName){
			this.catalogDtoItems = this.hmma090G3Logic.selBeautyThumbnailCatalogByCompanyCd(this.getHansokuUserDto().getCompanyCd(),this.officeCd);
			if( null != this.catalogDtoItems && 0 < this.catalogDtoItems.size() ){
				//データがある場合そのデータを設定
				for(BeautyThumbnailCatalogDto thCatalogDto : this.catalogDtoItems){
					thCatalogDto.setCatalogPath(thCatalogDto.getCatalogPath() );
					this.catalogCd  = thCatalogDto.getCatalogCd();
					thCatalogDto.setCatalogCd( this.catalogCd );

					//サムネイル画像LINK情報の取得
					List<BeautyThumbnailLinkDto> linkDto = this.hmma090G3Logic.selBeautyThumbnailLinkByCompanyCd(this.getHansokuUserDto().getCompanyCd(),this.officeCd, this.catalogCd);
					if( null != linkDto && 0 < linkDto.size()){

						for(BeautyThumbnailLinkDto lkDto : linkDto){

							if( lkDto.getCompanyCd().intValue() == thCatalogDto.getCompanyCd().intValue() &&
								lkDto.getOfficeCd().intValue() == thCatalogDto.getOfficeCd().intValue()   &&
								lkDto.getCatalogCd().intValue() == thCatalogDto.getCatalogCd().intValue()
							){

								int idx = 0;
								if(null != this.catalog1Items && 0 < this.catalog1Items.size()){
									for(FormListDto cat1Dto : this.catalog1Items){
										if(this.catalog1Items.get(idx).getValue().equals(lkDto.getItemCd2().toString()) ){
											thCatalogDto.setCatalog1(lkDto.getItemCd2().toString());
											thCatalogDto.setTitleCategoryCd( this.catalog1TitleCd );
											thCatalogDto.setLinkSeq( lkDto.getLinkSeq());
											break;
										}
										idx ++;
									}
								}
								idx = 0;
								if(null != this.catalog2Items && 0 < this.catalog2Items.size()){
									for(FormListDto cat2Dto : this.catalog2Items){
										if(this.catalog2Items.get(idx).getValue().equals(lkDto.getItemCd2().toString()) ){
											thCatalogDto.setCatalog2(lkDto.getItemCd2().toString());
											thCatalogDto.setTitleCategoryCd( this.catalog2TitleCd );
											thCatalogDto.setLinkSeq( lkDto.getLinkSeq());
											break;
										}
										idx ++;
									}
								}
								idx = 0;
								if(null != this.catalog3Items && 0 < this.catalog3Items.size()){
									for(FormListDto cat3Dto : this.catalog3Items){
										if(this.catalog3Items.get(idx).getValue().equals(lkDto.getItemCd2().toString()) ){
											thCatalogDto.setCatalog3(lkDto.getItemCd2().toString());
											thCatalogDto.setTitleCategoryCd( this.catalog3TitleCd );
											thCatalogDto.setLinkSeq( lkDto.getLinkSeq());
											break;
										}
										idx ++;
									}
								}
								idx = 0;
								if(null != this.catalog4Items && 0 < this.catalog4Items.size()){
									for(FormListDto cat4Dto : this.catalog4Items){
										if(this.catalog4Items.get(idx).getValue().equals(lkDto.getItemCd2().toString()) ){
											thCatalogDto.setCatalog4(lkDto.getItemCd2().toString());
											thCatalogDto.setTitleCategoryCd( this.catalog4TitleCd );
											thCatalogDto.setLinkSeq( lkDto.getLinkSeq());
											break;
										}
										idx ++;
									}
								}
							}
							//アップロードされたサムネイルファイルがない場合DBのファイル名を設定
							if(! thCatalogDto.isUplImageFileFlg()){
								thCatalogDto.setPsmReceiptImageFileName(thCatalogDto.getCatalogName() );
							}
							//DBの元々のサムネイル画像ファイル名を設定（更新時ファイル削除用）
							thCatalogDto.setOrgImageFileName(thCatalogDto.getCatalogName());
						}
					}

				}
			}
		}else{
			int point = wkFileName.lastIndexOf(".");
		    if (point != -1) {
				//サムネイル画像保存フォルダ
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
					HmConst.TABLET_THUMBNAIL_FOLDER_NAME;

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

		if( null != this.catalogDtoItems && 0 < this.catalogDtoItems.size() ){
			//データがある場合そのデータを設定
			for(BeautyThumbnailCatalogDto thCatalogDto : catalogDtoItems){
				//画像の存在チェック
				if( null != thCatalogDto.getPsmReceiptImageFileName()  &&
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
						HmConst.TABLET_THUMBNAIL_FOLDER_NAME +
						(  thCatalogDto.isUplImageFileFlg() ? (File.separator + HmConst.TEMP_FOLDER_NAME) : "") +
						File.separator +
						thCatalogDto.getPsmReceiptImageFileName()))
				{
					//画像が無い場合、エラーメッセージを表示する
					FacesMessageUtil.addInfoMessage("Iapp1951");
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
					HmConst.TABLET_THUMBNAIL_FOLDER_NAME +
					(  this.uplImageFileFlg ? (File.separator + HmConst.TEMP_FOLDER_NAME) : "") +
					File.separator +
					this.psmReceiptImageFileName ))
			{
				//画像が無い場合、エラーメッセージを表示する
				FacesMessageUtil.addInfoMessage("Iapp1951");
			}else{
				//データがある場合そのデータを設定
				if( null != this.psmReceiptImageFileName){
					this.catalogDtoItems.get(this.catalogDtoIndex).setPsmReceiptImageFileName(this.psmReceiptImageFileName);
					this.catalogDtoItems.get(this.catalogDtoIndex).setUplImageFileFlg(true);
				}
			}
		}

		return null;
	}

	/**
	 * カテゴリリスト
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param categoryCd
	 * @return
	 */
	private List<FormListDto> getCatalogList(Integer companyCd, Integer officeCd, int categoryCd, int categoryIdx ) {

		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();
		//カテゴリ情報取得
		List<BeautyDiagnosisDetailsDto> caDtoItems = this.hmma090G3Logic.getBeautyDiagnosisDetailsDtoList( this.getHansokuUserDto().getCompanyCd(),this.officeCd, categoryCd );

		if( null != caDtoItems && 0 < caDtoItems.size()){
			if(0 == categoryIdx){
				this.catalog1ForInsTitle = caDtoItems.get(0).getTitleCategoryName();
				this.catalog1Title = caDtoItems.get(0).getTitleCategoryName();
				this.catalog1TitleCd = caDtoItems.get(0).getTitleCategoryCd();
				this.catalog1ForInsTitleCd = caDtoItems.get(0).getTitleCategoryCd();
			}
			if(1 == categoryIdx){
				this.catalog2ForInsTitle = caDtoItems.get(0).getTitleCategoryName();
				this.catalog2Title = caDtoItems.get(0).getTitleCategoryName();
				this.catalog2TitleCd = caDtoItems.get(0).getTitleCategoryCd();
				this.catalog2ForInsTitleCd = caDtoItems.get(0).getTitleCategoryCd();
			}
			if(2 == categoryIdx){
				this.catalog3ForInsTitle = caDtoItems.get(0).getTitleCategoryName();
				this.catalog3Title = caDtoItems.get(0).getTitleCategoryName();
				this.catalog3TitleCd = caDtoItems.get(0).getTitleCategoryCd();
				this.catalog3ForInsTitleCd = caDtoItems.get(0).getTitleCategoryCd();
			}
			if(3 == categoryIdx){
				this.catalog4ForInsTitle = caDtoItems.get(0).getTitleCategoryName();
				this.catalog4Title = caDtoItems.get(0).getTitleCategoryName();
				this.catalog4TitleCd = caDtoItems.get(0).getTitleCategoryCd();
				this.catalog4ForInsTitleCd = caDtoItems.get(0).getTitleCategoryCd();
			}
			for(BeautyDiagnosisDetailsDto detailsDto : (List<BeautyDiagnosisDetailsDto>) caDtoItems )
			{
				final FormListDto fldto = new FormListDto(detailsDto.getDetailsCategoryName(), detailsDto.getDetailsCategoryCd().toString());
				formList.add(fldto);
			}

		}
		return formList;
	}

	/**
	 * 追加
	 * @return
	 */
	public Class doInsert() throws Exception{

		//追加
		if( null == this.psmReceiptImageFileNameForIns || 0 >= this.psmReceiptImageFileNameForIns.length()){
			//画像が無い場合、エラーメッセージを表示する
			FacesMessageUtil.addInfoMessage("Iapp1964"); // 画像ファイルを選択してください。
			return null;
		}

		if((null == this.catalog1ForIns && null == this.catalog2ForIns &&
			null == this.catalog3ForIns && null == this.catalog4ForIns) ||
		   ( (null != this.catalog1ForIns && this.catalog1ForIns.equals("0") ) &&
			 (null != this.catalog2ForIns && this.catalog2ForIns.equals("0") ) &&
			 (null != this.catalog3ForIns && this.catalog3ForIns.equals("0") ) &&
			 (null != this.catalog4ForIns && this.catalog4ForIns.equals("0") ) )){
			//カテゴリが選択されていない場合、エラーメッセージを表示する
			Object[] args = { ""};
			throw new SRuntimeException( "Eapp1941", args ); //カテゴリは最低１つ選択してください。]
		}

		this.hmma090G3Logic.setBeautyThumbnailCatalog(this, false);

		FacesMessageUtil.addInfoMessage("Iapp1949");

		//サムネイル画像 アップロードフラグを初期化
		this.uplImageFileFlgForIns = false;
		this.psmReceiptImageFileNameForIns = null;
		this.catalogPathForIns = null;
		this.titleCategoryCdForIns = null;

		this.catalog1ForIns = "0";
		this.catalog2ForIns = "0";
		this.catalog3ForIns = "0";
		this.catalog4ForIns = "0";

		return null;
	}


	/**
	 * 設定（変更）
	 * @return
	 */
	public Class doSetting() throws Exception{

		//変更
//		if( null == this.psmReceiptImageFileName || 0 >= this.psmReceiptImageFileName.length()){
//			//画像が無い場合、エラーメッセージを表示する
//			FacesMessageUtil.addInfoMessage("Iapp1964"); // 画像ファイルを選択してください。
//			return null;
//		}

//		if((null == this.catalog1 && null == this.catalog2 &&
//			null == this.catalog3 && null == this.catalog4) ||
//		   (this.catalog1.equals("0") && this.catalog2.equals("0") &&
//			this.catalog3.equals("0") && this.catalog4.equals("0")) ){
//			//カテゴリが選択されていない場合、エラーメッセージを表示する
//			Object[] args = {"画像情報は削除されます。"};
//			throw new SRuntimeException( "Eapp1941", args ); //カテゴリは最低１つ選択してください。]
//		}


		int ret = 0;
		//変更対象　サムネイル画像情報
		if( null != this.catalogDtoItems && 0 < this.catalogDtoItems.size()){

			for(BeautyThumbnailCatalogDto detailsDto : this.catalogDtoItems )
			{
				this.ofName =  detailsDto.getOfName();
				this.psmReceiptImageFile = detailsDto.getPsmReceiptImageFile();
				this.psmReceiptImageFileName = detailsDto.getPsmReceiptImageFileName();
				this.psmReceiptImageRate = detailsDto.getPsmReceiptImageRate();
				this.thumbnailCatalogDto = detailsDto;

				//変更
				ret = this.hmma090G3Logic.setBeautyThumbnailCatalog(this, true);

				//サムネイル画像 アップロードフラグを初期化
				this.uplImageFileFlg = false;
				this.psmReceiptImageFileName = null;
				this.catalogPath = null;
				this.titleCategoryCd = null;
				this.thumbnailCatalogDto = null;
			}
			if( 1 == ret ){
				FacesMessageUtil.addInfoMessage("Iapp1966");
			}

		}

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

		//サムネイル画像情報が存在する場合　活性
		if( null != this.catalogDtoItems && 0 < this.catalogDtoItems.size()){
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
				HmConst.TABLET_THUMBNAIL_FOLDER_NAME +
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
			HmConst.TABLET_THUMBNAIL_FOLDER_NAME +
			(this.uplImageFileFlgForIns ? ("/" + HmConst.TEMP_FOLDER_NAME) : "");

		return  "hmma09099.html?printType=" + HmConst.PRINT_TYPE_BINARY + "&dataPath=" + psmReceiptImageFilePath + "/" + this.psmReceiptImageFileNameForIns;
	}

	/**
	 * 画像のソース
	 */
	public String getpsmReceiptImageSrc() throws IOException{

		if( null != this.catalogDtoItems && 0 < this.catalogDtoItems.size() ){
			//データがある場合そのデータを設定
			//画像の存在チェック
			if( null != this.catalogDtoItems.get(this.catalogDtoIndex).getPsmReceiptImageFileName()  &&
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
					HmConst.TABLET_THUMBNAIL_FOLDER_NAME +
					( this.catalogDtoItems.get(this.catalogDtoIndex).isUplImageFileFlg() ? (File.separator + HmConst.TEMP_FOLDER_NAME) : "") +
					File.separator +
					this.catalogDtoItems.get(this.catalogDtoIndex).getPsmReceiptImageFileName() )){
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
				HmConst.TABLET_THUMBNAIL_FOLDER_NAME +
				( this.catalogDtoItems.get(this.catalogDtoIndex).isUplImageFileFlg() ? ("/" + HmConst.TEMP_FOLDER_NAME) : "");

			return  "hmma09099.html?printType=" + HmConst.PRINT_TYPE_BINARY + "&dataPath=" + psmReceiptImageFilePath + "/" +  this.catalogDtoItems.get(this.catalogDtoIndex).getPsmReceiptImageFileName();

		}
		return "";
	}


	/**
	 * サムネイル画像アップロード処理（追加）
	 * @throws IOException
	 */
	public Class doPsmReceiptImageForInsUpLoad() throws Exception {
		if(this.psmReceiptImageFileForIns != null){
			this.uplImageFileFlgForIns = this.hmma090G3Logic.uplReceiptImageFile(this.psmReceiptImageFileForIns, this.hansokuUserDto.getCompanyCd(),this.officeCd, this.psmReceiptImageRateForIns);
			this.psmReceiptImageFileNameForIns = GrFile.getFileName(this.psmReceiptImageFileForIns.getName());
		}

		return null;
	}

	/**
	 * サムネイル画像アップロード処理（一覧）
	 * @throws IOException
	 */
	public Class doPsmReceiptImageUpLoad() throws Exception {
		if( null != this.catalogDtoItems && 0 < this.catalogDtoItems.size()){
			if( this.catalogDtoItems.get(this.catalogDtoIndex).getPsmReceiptImageFile() != null){
				this.psmReceiptImageFile = this.catalogDtoItems.get(this.catalogDtoIndex).getPsmReceiptImageFile() ;
				this.uplImageFileFlg = this.hmma090G3Logic.uplReceiptImageFile(this.psmReceiptImageFile, this.hansokuUserDto.getCompanyCd(),this.officeCd, this.psmReceiptImageRate);
				this.psmReceiptImageFileName = GrFile.getFileName(this.psmReceiptImageFile.getName());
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
