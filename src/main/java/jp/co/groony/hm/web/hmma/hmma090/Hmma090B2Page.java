/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.StorageLimitFilesDto;
import jp.co.groony.hm.logic.FileTypeSizeDto;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * メディア容量管理
 * @author ikemoto
 */
public class Hmma090B2Page extends Hmma090Page{

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma090B2";

	/**
	 * 画面ロジック
	 */
	public Hmma090B2Logic hmma090B2Logic;

	/**
	 * 選択店舗（オフィスコード）（営業設定からの引き継ぎ用）
	 */
	@SubapplicationScope
	public Integer selectOffice;

	/**
	 * ファイル一覧リスト
	 */
	@SubapplicationScope
	public List<StorageLimitFilesDto> storageLimitFilesDtoItems;
	public int storageLimitFilesDtoIndex;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit090B2Index;

	/**
	 * hm_dataのurl
	 * hm_dataは含まない
	 */
	@PageScope
	public String hmDataUrl;

	/**
	 * hm_dataのパス
	 * hm_dataは含まない
	 */
	@PageScope
	public String hmDataPath;

	/**
	 * 検索条件 メディア登録日付from
	 */
	@SubapplicationScope
	public String schRegDateFrom;

	/**
	 * 検索条件 メディア登録日付to
	 */
	@SubapplicationScope
	public String schRegDateTo;

	/**
	 * 検索条件 顧客名
	 */
	@SubapplicationScope
	public String schKyaName;

	/**
	 * 検索条件 主担当者
	 */
	@PageScope
	public List<FormListDto> schSalHaUserIdItems;
	@SubapplicationScope
	public String schSalHaUserId;

	/**
	 * 検索条件 アップロード先
	 */
	@SubapplicationScope
	public List<FormListDto> schFileTypeItems;
	/**
	 * 表示ラベル
	 */
	@PageScope
	public String label;

	/**
	 * アップロード先
	 */
	@PageScope
	public List<FormListDto> fileTypeList;

	/**
	 * ファイル容量制限サイズ(byte)
	 */
	@PageScope
	public long sizeLimit;

	/**
	 * 利用サイズ(byte)
	 */
	@PageScope
	public List<FileTypeSizeDto> useSizeItems;
	public int useSizeIndex;

	/**
	 * 空き容量
	 */
	@PageScope
	public String emptySize;

	/**
	 * webapp
	 */
	@PageScope
	public String hmWebappRootUrl;

	/*----------------------------------------------*/
	/* ページ遷移操作情報							*/
	/*----------------------------------------------*/

	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page090B2;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg090B2;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum090B2;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg090B2;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg090B2;

	/**
	 *一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum090B2;
	/**
	 * 一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType090B2;
	/**
	 * 一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit090B2;

	/**
	 * １ページのデータ件数リスト
	 */
	@SubapplicationScope
	public List<FormListDto> pageLimit090B2Items;

	/*----------------------------------------------*/
	/* 一覧項目										*/
	/*----------------------------------------------*/

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * 一覧表示項目（削除チェック）
	 */
	@PageScope
	public boolean checkFlag;

	/**
	 * 一覧表示項目（登録日付）
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp regDate;
	/**
	 * 一覧表示項目（容量）
	 */
	@PageScope
	public Long fileSize;
	/**
	 * 一覧表示項目（顧客名）
	 */
	@PageScope
	public String kyaName;
	/**
	 * 一覧表示項目（主担当者）
	 */
	@PageScope
	public String salHaUserName;
	/**
	 * 一覧表示項目（アップロード先）
	 */
	@PageScope
	public String itemName;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() throws Exception{
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		/*
		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		*/
		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		//所属店舗グループ設定
		this.syozokuTenpoGroupName =
			this.hmma090B2Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		//店舗グループセット
		this.initTenpoGroup(false);

		// 単独店舗グループ（選択店舗がある場合、その店舗を選択状態にする）
		if(this.selectOffice != null){
			this.schTenpoGroup = this.tenpoGroupLogic.tenpoGroupNo(this.selectOffice,this.getHansokuUserDto().getCompanyCd()).toString();
		}

		//１ページのデータ件数リストの設定
		this.pageLimit090B2Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//デフォルトソート登録日付の昇順
		if (GrStr.isBlank(this.sortType090B2)) {
			this.sortType090B2 = HmConst.SORT_REGDATE_ASC;
		}

		//検索条件主担当者
		this.schSalHaUserIdItems = this.hmma090B2Logic.getUserList(this.getHansokuUserDto().getCompanyCd(), this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup)));

		//職業リストを取得
		if (this.schFileTypeItems == null) {
			this.schFileTypeItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_FILE_TYPE);
		}
		if (this.fileTypeList == null) {
			this.fileTypeList = this.hmCommonLogic.getFormList(null, HmConst.HCD_FILE_TYPE);
		}

		if(this.isTenpo()){

    		// 初期検索時のソート順
    		if( GrStr.isBlank( this.sortType090B2 ) ) {
    			// デフォルトソートは表示順序の昇順
    			this.sortType090B2 = HmConst.SORT_KOKYAKU_GROUP_DISPORDER_ASC;
    		}

			this.search( false );

			//選択店舗グループ名取得
			this.selectTenpoGroupName =
				this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();

		}

		hmDataUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);
		hmDataUrl = hmDataUrl.substring(0, hmDataUrl.indexOf("hm_data"));

		hmDataPath = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY);
		hmDataPath = hmDataPath.substring(0, hmDataPath.indexOf("hm_data"));

		hmWebappRootUrl = this.hmProp.rPropStr(HmConst.HM_WEBAPP_ROOT_PROPKEY);

		return null;
	}
	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		//契約容量
		this.sizeLimit = this.hmma090B2Logic.getSizeLimit(this.getHansokuUserDto().getCompanyCd(), this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup)));

		//利用サイズ
		List<String> itemCdList = new ArrayList<String>();
		for (FormListDto listDto : this.fileTypeList) {
			itemCdList.add(listDto.getValue());
		}
		this.useSizeItems = this.hmma090B2Logic.getFileSizeByItemCd(this.getHansokuUserDto().getCompanyCd(),
				this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup)), itemCdList);

		//契約容量に対するパーセンテージ
		long percentSum = 0;
		long useSizeSum = 0;

		for (FileTypeSizeDto fileTypeSizeDto1 : this.useSizeItems) {
			useSizeSum += fileTypeSizeDto1.getUseSize();
		}

		for (FileTypeSizeDto fileTypeSizeDto1 : this.useSizeItems) {
			if (this.sizeLimit > 0) {
				fileTypeSizeDto1.setPercentage((int) (Math.ceil((double)fileTypeSizeDto1.getUseSize()*100L / (double)this.sizeLimit)));
			} else {
				fileTypeSizeDto1.setPercentage((int) (Math.ceil((double)fileTypeSizeDto1.getUseSize()*100L / (double)useSizeSum)));
			}
			percentSum += fileTypeSizeDto1.getPercentage();
		}
		//容量を超えている場合は合計サイズに対するパーセンテージ
		if (percentSum > 100) {
			int percentage = 0;
			FileTypeSizeDto maxfileTypeSizeDto = null;
			for (FileTypeSizeDto fileTypeSizeDto1 : this.useSizeItems) {
				fileTypeSizeDto1.setPercentage((int) (fileTypeSizeDto1.getPercentage()*100L / percentSum));
				percentage += fileTypeSizeDto1.getPercentage();
				//一番多い
				if (maxfileTypeSizeDto == null) {
					maxfileTypeSizeDto = fileTypeSizeDto1;
				} else {
					if (maxfileTypeSizeDto.getPercentage() < fileTypeSizeDto1.getPercentage()) {
						maxfileTypeSizeDto = fileTypeSizeDto1;
					}
				}
			}
			//切捨てで出た不足分は一番多いものに足す
			if (100 - percentage > 0) {
				maxfileTypeSizeDto.setPercentage(maxfileTypeSizeDto.getPercentage() + 100 - percentage);
			}
		}

		//空き容量
		if (this.sizeLimit-useSizeSum <= 0) {
			this.emptySize = "0 B";
		} else {
			this.emptySize = GrFile.byteLengthToStr(this.sizeLimit-useSizeSum);
		}

		return null;
	}

	/**
	 * 一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void search( final boolean initPageFlg ) {

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		//検索条件で選択されたアップロード先
		List<String> itemCdList = tfItemCdList();

		// 全件数取得
		this.allDataCnt = this.hmma090B2Logic.getCountFileListByOfficeCd(this, this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup)), itemCdList);

		// ページ遷移情報を設定
		this.setPageMoveInfo( initPageFlg );

		// 一覧の取得（ページ単位）
		this.storageLimitFilesDtoItems = this.hmma090B2Logic.getFileListByOfficeCd(this, this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup)), itemCdList,
					this.sortType090B2,
					this.dispCntFrom-1,
					this.dispCntTo-this.dispCntFrom+1);

	}

	/**
	 * 検索ボタン処理
	 */
	public Class doSearch() {
		// データ検索
		this.search( true );

		return null;
	}

	/**
	 * 選択店舗変更
	 * @return
	 */
	public Class doChangeOffice(){

		//選択店舗グループ名取得
		this.selectTenpoGroupName = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();

		//職業リストを取得
		this.schFileTypeItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_FILE_TYPE);

		this.search( true );

		return null;
	}

	/**
	 * 削除ボタン処理
	 * @return
	 */
	public Class doDelete()throws Exception {

		//最後の\取る
		String docPath = hmDataPath.substring(0, hmDataPath.length()-1);
		this.hmma090B2Logic.deleteFile(this.getHansokuUserDto().getCompanyCd(), docPath, this.storageLimitFilesDtoItems, this.getHansokuUserDto());

		return Hmma090B2Page.class;
	}

	/**
	 * 登録日付ソートボタン処理
	 * @return
	 */
	public Class doRegDateSort() throws Exception {

		// データ検索
		this.sortType090B2 = true == HmConst.SORT_REGDATE_ASC.equals( this.sortType090B2 ) ? HmConst.SORT_REGDATE_DESC : HmConst.SORT_REGDATE_ASC;
		this.search(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 登録日付ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getRegDateSortAscStyle(){

		return true == HmConst.SORT_REGDATE_ASC.equals( this.sortType090B2 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 登録日付ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getRegDateSortDescStyle(){

		return true == HmConst.SORT_REGDATE_DESC.equals( this.sortType090B2 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 容量ソートボタン処理
	 * @return
	 */
	public Class doFileSizeSort() throws Exception {

		// データ検索
		this.sortType090B2 = true == HmConst.SORT_FILE_SIZE_ASC.equals( this.sortType090B2 ) ? HmConst.SORT_FILE_SIZE_DESC : HmConst.SORT_FILE_SIZE_ASC;
		this.search(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 容量ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getFileSizeSortAscStyle(){

		return true == HmConst.SORT_FILE_SIZE_ASC.equals( this.sortType090B2 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 容量ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getFileSizeSortDescStyle(){

		return true == HmConst.SORT_FILE_SIZE_DESC.equals( this.sortType090B2 ) ? "display:inline;" : "display:none;";

	}
	/**
	 * 顧客名ソートボタン処理
	 * @return
	 */
	public Class doKokyakuNameSort() throws Exception {

		// データ検索
		this.sortType090B2 = true == HmConst.SORT_KYANAME_ASC.equals( this.sortType090B2 ) ? HmConst.SORT_KYANAME_DESC : HmConst.SORT_KYANAME_ASC;
		this.search(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 顧客名ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getKokyakuNameSortAscStyle(){

		return true == HmConst.SORT_KYANAME_ASC.equals( this.sortType090B2 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 顧客名ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getKokyakuNameSortDescStyle(){

		return true == HmConst.SORT_KYANAME_DESC.equals( this.sortType090B2 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 主担当者ソートボタン処理
	 * @return
	 */
	public Class doSalHaUserNameSort() throws Exception {

		// データ検索
		this.sortType090B2 = true == HmConst.SORT_KYA_TAN_NAME_ASC.equals( this.sortType090B2 ) ? HmConst.SORT_KYA_TAN_NAME_DESC : HmConst.SORT_KYA_TAN_NAME_ASC;
		this.search(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 主担当者ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getSalHaUserNameSortAscStyle(){

		return true == HmConst.SORT_KYA_TAN_NAME_ASC.equals( this.sortType090B2 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 主担当者ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getSalHaUserNameSortDescStyle(){

		return true == HmConst.SORT_KYA_TAN_NAME_DESC.equals( this.sortType090B2 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * アップロード先ソートボタン処理
	 * @return
	 */
	public Class doItemNameSort() throws Exception {

		// データ検索
		this.sortType090B2 = true == HmConst.SORT_ITEM_CD_ASC.equals( this.sortType090B2 ) ? HmConst.SORT_ITEM_CD_DESC : HmConst.SORT_ITEM_CD_ASC;
		this.search(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * アップロード先ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getItemNameSortAscStyle(){

		return true == HmConst.SORT_ITEM_CD_ASC.equals( this.sortType090B2 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * アップロード先ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getItemNameSortDescStyle(){

		return true == HmConst.SORT_ITEM_CD_DESC.equals( this.sortType090B2 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma090B2Form:pageLimit090B2Items:" + this.pageLimit090B2Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit090B2Items.get( this.pageLimit090B2Index );

		this.pageLimit090B2 = formListDto.getValue();

		//再検索
		this.search(true);

		return null;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma090B2Page.class;
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage090('090B2','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage090('090B2','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page090B2 == null ? 0 : this.page090B2;
		this.clkPrevFlg = this.clkPrevFlg090B2 == null ? false : this.clkPrevFlg090B2;
		this.clkNextFlg = this.clkNextFlg090B2 == null ? false : this.clkNextFlg090B2;
		this.clkLastFlg = this.clkLastFlg090B2 == null ? false : this.clkLastFlg090B2;
		this.lastPageNum = this.lastPageNum090B2 == null ? 0 : this.lastPageNum090B2;

		this.page090B2 = null;
		this.clkPrevFlg090B2 = null;
		this.clkNextFlg090B2 = null;
		this.clkLastFlg090B2 = null;
		this.lastPageNum090B2 = null;
	}


	/*-----------------------------------------------*/
	/*-画面遷移										-*/
	/*-----------------------------------------------*/
	/**
	 * マスタメンテTOPに戻る
	 * @return
	 */
	public Class doHmma09000() {
		return Hmma09000Page.class;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {
		return this.pageLimit090B2;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit090B2 = pageLimit;
	}
	/**
	 * 店舗切り替えボタン表示可否
	 * @return 単独店舗権限以外表示
	 */
	public boolean getTenpoGroup(){

		if( !HmConst.TENPO_GROUP_KBN_ONE.equals(this.kengenTenpoGroupKbn) ){
			//表示
			return true;
		}else{
			//非表示
			return false;
		}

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

	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum090B2 = pageNum;
	}

	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum090B2;
	}

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/

	/**
	 *
	 */
	public String getRowStyleClass(){

		return (this.storageLimitFilesDtoIndex +1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : "" ;

	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit090B2Items.get( this.pageLimit090B2Index );

		if( null == this.pageLimit090B2 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit090B2 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 契約容量
	 *
	 * @return
	 */
	public String getSizeLimitDsp() {

		return GrFile.byteLengthToStr(this.sizeLimit);
	}

	/**
	 * ファイルサイズ
	 *
	 * @return
	 */
	public String getfileSizeDsp() {
		return GrFile.byteLengthToStr(this.storageLimitFilesDtoItems.get(this.storageLimitFilesDtoIndex).getFileSize());
	}

	/**
	 * 画像ファイル表示
	 *
	 * @return
	 */
	public String getmediaFileImgSrc() {
		return  "./hmma09099.html?printType=" + HmConst.PRINT_TYPE_BINARY + "&dataPath=" + hmDataPath + this.storageLimitFilesDtoItems.get(this.storageLimitFilesDtoIndex).getFilePath();
	}

	/**
	 * 画像ファイル表示
	 *
	 * @return
	 */
	public String getmediaFileImgExpandSrc() {
		return  "./hmma09099.html?printType=" + HmConst.PRINT_TYPE_BINARY + "&dataPath=" + hmDataPath + this.storageLimitFilesDtoItems.get(this.storageLimitFilesDtoIndex).getFilePath();
	}

	/**
	 * PDFファイル
	 * @return
	 */
	public boolean isPdfFile() {

		String ext = GrFile.getExtention(this.storageLimitFilesDtoItems.get(this.storageLimitFilesDtoIndex).getFilePath()).toLowerCase();

		if ("pdf".equals(ext)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * PDFファイルを開く
	 *
	 * @return
	 */
	public String getmediaFileWindowOpenHref() {

		return hmWebappRootUrl + "view/hmma/hmma090/hmma09099.html?newwindow=true&printType=" + HmConst.PRINT_TYPE_PDF + "&dataPath=" + hmDataPath + this.storageLimitFilesDtoItems.get(this.storageLimitFilesDtoIndex).getFilePath();
	}

	/**
	 * ファイルの存在チェック
	 *
	 * @return
	 */
	public boolean isExistsFile() {
		return GrFile.isExistFile(hmDataPath + this.storageLimitFilesDtoItems.get(this.storageLimitFilesDtoIndex).getFilePath());
	}

	/**
	 * 顧客なし
	 * @return
	 */
	public boolean isNullKyaName() {

		if (GrStr.isBlank(this.storageLimitFilesDtoItems.get(this.storageLimitFilesDtoIndex).getKyaName())) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 個人
	 * @return
	 */
	public boolean isPersonal() {

		if (HmConst.KYA_KBN_KOJIN.equals(this.storageLimitFilesDtoItems.get(this.storageLimitFilesDtoIndex).getKyaKbn())) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 顧客名オンクリックイベント
	 * @return
	 */
	public String getgoHmma00011LinkOnclick() {

		String ret = null;

		//顧客情報取得
		if (HmConst.KYA_KBN_KOJIN.equals(this.storageLimitFilesDtoItems.get(this.storageLimitFilesDtoIndex).getKyaKbn())) {
			//顧客詳細（個人）ウインドウの呼び出しJavaScript関数を指定
			ret = HmConst.JS_CALL_KOKYAKUKJ + "(" + this.storageLimitFilesDtoItems.get(this.storageLimitFilesDtoIndex).getKokyakuCd() + "," + HmConst.KOKYAKU_VIEWKBN_KIHON + ")";
		}else{
			//顧客詳細（企業）ウインドウの呼び出しJavaScript関数を指定
			ret = HmConst.JS_CALL_KIGYO + "(" + this.storageLimitFilesDtoItems.get(this.storageLimitFilesDtoIndex).getKokyakuCd() + "," + HmConst.KOKYAKU_VIEWKBN_KIHON + ")";
		}

		return ret;
	}

	/**
	 * 顧客アイコン
	 * @return
	 */
	public String getkokyakuIconSrc() {

		if (HmConst.SEX_MAN.equals(this.storageLimitFilesDtoItems.get(this.storageLimitFilesDtoIndex).getKyaSex())) {
			return "../../../img/hmma/icon/bis_man.png";
		} else if (HmConst.SEX_WOMAN.equals(this.storageLimitFilesDtoItems.get(this.storageLimitFilesDtoIndex).getKyaSex())) {
			return "../../../img/hmma/icon/bis_women.png";
		} else {
			return "../../../img/hmma/icon/othersex.png";
		}
	}

	/**
	 * 主担当者アイコン
	 * @return
	 */
	public String getsalHaUserIconSrc() {

		if (HmConst.SEX_MAN.equals(this.storageLimitFilesDtoItems.get(this.storageLimitFilesDtoIndex).getSalHaUserSex())) {
			return "../../../img/hmma/icon/bis_man.png";
		} else if (HmConst.SEX_WOMAN.equals(this.storageLimitFilesDtoItems.get(this.storageLimitFilesDtoIndex).getSalHaUserSex())) {
			return "../../../img/hmma/icon/bis_women.png";
		} else {
			return "../../../img/hmma/icon/othersex.png";
		}
	}

	/**
	 * 検索条件で選択されたアップロード先のitemCdリスト
	 * @return
	 */
	private List<String> tfItemCdList() {

		List<String> itemCdList = new ArrayList<String>();

		for (FormListDto listDto : this.fileTypeList) {

			for (FormListDto itemsDto : this.schFileTypeItems) {

				if (listDto.getLabel().equals(itemsDto.getLabel()) && "true".equals(itemsDto.getValue())) {
					itemCdList.add(listDto.getValue());
				}
			}
		}

		if (itemCdList.size() > 0) {
			return itemCdList;
		} else {
			return null;
		}
	}

	/**
	 * 容量メータClass
	 * @return
	 */
	public String getmeterSizeClass() {

		//現時点で汎用マスタ"0000000118"は4以降は定義されていないので4以降は1を返す
		if (useSizeIndex > 2) {
			return "m01";
		} else {
			return "m0" + useSizeItems.get(useSizeIndex).getItemCd();
		}
	}

	/**
	 * 容量メータStyle
	 * @return
	 */
	public String getmeterSizeStyle() {
		return "width:" + useSizeItems.get(useSizeIndex).getPercentage() + "%;";
	}

	/**
	 * アップロード先の利用サイズ
	 * @return
	 */
	public String getsumFileSizeDsp() {
		return GrFile.byteLengthToStr(useSizeItems.get(useSizeIndex).getUseSize());
	}

	/**
	 * アップロード先アイコン
	 * @return
	 */
	public String getitemIconSrc() {

		//現時点で汎用マスタ"0000000118"は4以降は定義されていないので4以降は1を返す
		if ("1".equals(useSizeItems.get(useSizeIndex).getItemCd())) {
			return "../../../img/hmma090/hmma090B2/meter_category_maru_blue.png";
		} else if ("2".equals(useSizeItems.get(useSizeIndex).getItemCd())) {
			return "../../../img/hmma090/hmma090B2/meter_category_maru_green.png";
		} else if ("3".equals(useSizeItems.get(useSizeIndex).getItemCd())) {
			return "../../../img/hmma090/hmma090B2/meter_category_maru_orange.png";
		} else {
			return "../../../img/hmma090/hmma090B2/meter_category_maru_blue.png";
		}
	}

	/**
	 * ファイルダウンロード
	 * @return
	 * @throws IOException
	 */
	public String getdoDownLoadLinkHref() throws IOException {

		return 	"./hmma090B3.html?newwindow=true&filePath=" + hmDataPath + this.storageLimitFilesDtoItems.get(this.storageLimitFilesDtoIndex).getFilePath();
	}

	/**
	 * ログインユーザが管理者権限を持つ
	 * @param roleKbn
	 */
	public boolean isAdminFlg() {

		if( HmConst.USER_ROLE_ADMIN.equals( this.hansokuUserDto.getRoleKbn() ) ) {
			return true;
		} else {
			return false;
		}
	}
}
