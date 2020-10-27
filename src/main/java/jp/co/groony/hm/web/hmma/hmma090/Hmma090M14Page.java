package jp.co.groony.hm.web.hmma.hmma090;

import java.io.IOException;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.util.UploadedFile;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * LiveMembers設定
 * デジタル診察券設定
 * @author shirokawa
 */
public class Hmma090M14Page extends Hmma090Page{

	/**
	 * 画面ロジック
	 */
	public transient Hmma090M14Logic hmma090M14Logic;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 一括反映表示フラグ
	 */
	@PageScope
	public boolean ikkatuDispFlag;

	/**
	 * 一括反映店舗グループリスト
	 */
	@PageScope
	public List<FormListDto> ikkatuTenpoGroupItems;

	/**
	 * 一括反映店舗グループ（プルダウン）
	 */
	@PageScope
	@Required
	public Integer ikkatuTenpoGroup;

	/**
	 * 一括反映 診察券有効
	 */
	@PageScope
	public boolean ikkatuPatientRegistrationCardEnable;
	/**
	 * 一括反映 診察券画像絶対URL
	 */
	@PageScope
	public String ikkatuPatientRegistrationCardImgUrl;
	/**
	 * 一括反映 診察券画像有無
	 */
	@PageScope
	public boolean ikkatuAttachPatientRegistrationCardImgFlg;
	/**
	 * 一括反映 診察券画像アップロードファイル
	 */
	@PageScope
	public UploadedFile ikkatuPatientRegistrationCardImgFile;
	/**
	 * 一括反映 診察券画像一時パス
	 */
	@PageScope
	public String ikkatuPatientRegistrationCardImgTempPath;

	/**
	 * 予約ページ設定リスト インデックス
	 */
	@PageScope
	public int reservationTextManagementIndex;

	/**
	 * 予約ページ設定リスト
	 */
	@PageScope
	public List<ReservationTextManagementDto> reservationTextManagementItems;

	/**
	 * 表示用店舗名
	 */
	@PageScope
	public String ofNameDisp;

	/**
	 * 店舗コード
	 */
	@PageScope
	public Integer officeCd;

	/**
	 * 会員ページ予約受付
	 */
	@PageScope
	@Required(target="doUpdate")
	public boolean patientRegistrationCardEnable;

	/**
	 * 診察券画像絶対URL
	 */
	@PageScope
	public String patientRegistrationCardImgUrl;

	/**
	 * 診察券画像有無
	 */
	@PageScope
	public boolean attachPatientRegistrationCardImgFlg;

	/**
	 * 診察券画像アップロードファイル
	 */
	@PageScope
	public UploadedFile patientRegistrationCardImgFile;

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page090M14;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg090M14;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum090M14;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg090M14;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg090M14;

	/**
	 * 店舗グループ一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum090M14;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit090M14Items;

	/**
	 * １ページのデータ件数リストインデックス
	 */
	@PageScope
	public int pageLimit090M14Index;

	/**
	 * 店舗グループ一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit090M14;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 編集権限有無
	 */
	@PageScope
	public boolean lMServiceFuncEdit;

	/**
	 * 画像の一時フォルダ
	 */
	@PageScope
	public String tempDir;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> initialize() throws Exception{

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		this.search(false);

		TenpoGroupDto tenpoGroupDto = this.tenpoGroupLogic.getTenpoGroupDto(this.getHansokuUserDto().getTenpoGroupNo());
		//単独店舗所属ではない場合一括反映を表示
		this.ikkatuDispFlag = !HmConst.TENPO_GROUP_KBN_ONE.equals(tenpoGroupDto.getTenpoGroupKbn());

		//所属店舗グループリストの設定
		this.ikkatuTenpoGroupItems =
			this.tenpoGroupLogic.getTenpoGroupShortNameLis(
					this.getHansokuUserDto().getCompanyCd(),	//会社コード
					this.getHansokuUserDto().getHaUserId(),		//販促ユーザＩＤ
					true,										//所属権限グループ表示
					true,										//権限内店舗グループ表示
					false);										//権限内単独店舗表示

		//一括反映 店舗グループ
		this.ikkatuTenpoGroup = this.getHansokuUserDto().getTenpoGroupNo();

		//一括反映 診察券有効
		this.ikkatuPatientRegistrationCardEnable = false;

		//一括反映 診察券画像絶対URL
		this.ikkatuPatientRegistrationCardImgUrl = null;

		//一括反映 診察券画像有無
		this.ikkatuAttachPatientRegistrationCardImgFlg = false;

		//一括反映 診察券画像一時パス
		this.ikkatuPatientRegistrationCardImgTempPath = null;

		//LM設定の権限
		this.hmma090M14Logic.setLMServiceFunc(this, this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd());

		//編集権限有無
		this.lMServiceFuncEdit = this.hmma090M14Logic.isLMServiceFunc(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd(),
				"29", "25");

		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		//権限設定
		this.setAuthority();

		return null;

	}

	/**
	 *
	 * @param initPageFlg
	 */
	public void search(final boolean initPageFlg) {

		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit090M14Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 表示データ件数取得
		this.allDataCnt = this.hmma090M14Logic.getOfficeCnt(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getTenpoGroupNo());

		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		//リストの取得
		this.reservationTextManagementItems = this.hmma090M14Logic.getReservationTextManagementDtoList(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getTenpoGroupNo(),
				this.dispCntFrom-1, this.dispCntTo-this.dispCntFrom+1);

		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit090M14Items.get( this.pageLimit090M14Index );

		this.pageLimit090M14 = formListDto.getValue();

		//再検索
		this.search(true);

		return null;
	}


	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma090M14Page.class;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page090M14 == null ? 0 : this.page090M14;
		this.clkPrevFlg = this.clkPrevFlg090M14 == null ? false : this.clkPrevFlg090M14;
		this.clkNextFlg = this.clkNextFlg090M14 == null ? false : this.clkNextFlg090M14;
		this.clkLastFlg = this.clkLastFlg090M14 == null ? false : this.clkLastFlg090M14;
		this.lastPageNum = this.lastPageNum090M14 == null ? 0 : this.lastPageNum090M14;

		this.page090M14 = null;
		this.clkPrevFlg090M14 = null;
		this.clkNextFlg090M14 = null;
		this.clkLastFlg090M14 = null;
		this.lastPageNum090M14 = null;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

	}

	/**
	 * 一括反映 診察券画像アップロード
	 * @return
	 * @throws IOException
	 * @throws InterruptedException
	 */
	public Class<?> doIkkatuPatientRegistrationCardImgUpLoad() throws IOException, InterruptedException{

		if(this.ikkatuPatientRegistrationCardImgFile != null) {

			// アップロードファイル拡張子チェック
			if( false == GrFile.isImageFile( this.ikkatuPatientRegistrationCardImgFile.getName(), false ) ) {
				Object[] args = { this.ikkatuPatientRegistrationCardImgFile.getName() };
				throw new SRuntimeException( "Wapp0004", args );
			}

			//一時フォルダ
			if (GrStr.isBlank(this.tempDir)) {
				this.tempDir = GrDate.getSysDateTimeStr("yyyyMMdd") + GrStr.getRandomStr();
			}

			ReservationTextManagementDto rtm = new ReservationTextManagementDto();
			rtm.setPatientRegistrationCardImgFile(ikkatuPatientRegistrationCardImgFile);

			this.hmma090M14Logic.uploadPatientRegistrationCardImage(rtm, this.tempDir, this.hansokuUserDto);

			this.ikkatuAttachPatientRegistrationCardImgFlg = rtm.isAttachPatientRegistrationCardImgFlg();
			this.ikkatuPatientRegistrationCardImgTempPath = rtm.getPatientRegistrationCardImgTempPath();
			this.ikkatuPatientRegistrationCardImgUrl = rtm.getPatientRegistrationCardImgUrl();

		}

		return null;
	}

	/**
	 * 一括反映 診察券画像削除
	 * @return
	 */
	public Class<?> doIkkatuPatientRegistrationCardImgDelete(){

		this.ikkatuAttachPatientRegistrationCardImgFlg = false;
		this.ikkatuPatientRegistrationCardImgTempPath = null;
		this.ikkatuPatientRegistrationCardImgUrl = null;

		return null;
	}

	/**
	 * 一括反映 更新
	 * @return
	 */
	public String doIkkatuUpdate() throws IOException {

		//一括反映 更新
		this.hmma090M14Logic.ikkatuUpdate(this.hansokuUserDto.getCompanyCd(), this.ikkatuTenpoGroup,
				this.ikkatuPatientRegistrationCardEnable, this.ikkatuAttachPatientRegistrationCardImgFlg,
				this.ikkatuPatientRegistrationCardImgTempPath, this.hansokuUserDto.getHaUserId());

		//一括反映 店舗グループ
		this.ikkatuTenpoGroup = this.getHansokuUserDto().getTenpoGroupNo();

		//一括反映 診察券有効
		this.ikkatuPatientRegistrationCardEnable = false;

		//一括反映 診察券画像絶対URL
		this.ikkatuPatientRegistrationCardImgUrl = null;

		//一括反映 診察券画像有無
		this.ikkatuAttachPatientRegistrationCardImgFlg = false;

		//一括反映 診察券画像一時パス
		this.ikkatuPatientRegistrationCardImgTempPath = null;

		//リストの再取得
		this.search(false);

		FacesMessageUtil.addInfoMessage("Iapp000e");

		return null;
	}

	/**
	 * 診察券画像アップロード
	 * @return
	 */
	public Class<?> doPatientRegistrationCardImgUpLoad() throws IOException, InterruptedException{

		ReservationTextManagementDto rtm = this.reservationTextManagementItems.get(this.reservationTextManagementIndex);

		UploadedFile prcImgFile = rtm.getPatientRegistrationCardImgFile();

		if (prcImgFile != null) {

			// アップロードファイル拡張子チェック
			if( false == GrFile.isImageFile( prcImgFile.getName(), false ) ) {
				Object[] args = { prcImgFile.getName() };
				throw new SRuntimeException( "Wapp0004", args );
			}

			//一時フォルダ
			if (GrStr.isBlank(this.tempDir)) {
				this.tempDir = GrDate.getSysDateTimeStr("yyyyMMdd") + GrStr.getRandomStr();
			}

			this.hmma090M14Logic.uploadPatientRegistrationCardImage(rtm, this.tempDir, this.hansokuUserDto);

		}

		return null;
	}

	/**
	 * 診察券画像削除
	 * @return
	 */
	public Class<?> doPatientRegistrationCardImgDelete(){

		ReservationTextManagementDto rtm = this.reservationTextManagementItems.get(this.reservationTextManagementIndex);

		rtm.setAttachPatientRegistrationCardImgFlg(false);
		rtm.setPatientRegistrationCardImgTempPath(null);
		rtm.setPatientRegistrationCardImgUrl(null);

		return null;
	}

	/**
	 * 更新
	 * @return
	 */
	public String doUpdate() throws IOException {

		//更新処理
		this.hmma090M14Logic.update(this.reservationTextManagementItems, this.hansokuUserDto.getHaUserId(), false);

		FacesMessageUtil.addInfoMessage("Iapp000e");

		return null;
	}


/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

	/**
	 * 一括反映 診察券画像src
	 * @return
	 */
	public String getIkkatuPatientRegistrationCardImgSrc() {
		return this.ikkatuPatientRegistrationCardImgUrl;
	}

	/**
	 * 一括反映 診察券画像サンプルOnclick
	 * @return
	 * @throws IOException
	 */
	public String getIkkatuPatientRegistrationCardSampleOnclick() throws IOException {
		String lroot = this.hmProp.rPropStr(HmConst.HMML_WEBAPP_ROOT_PROPKEY);
		return "callHmml02090('" + lroot + "','" + this.getHansokuUserDto().getCompanyCd() + "','" + this.ikkatuPatientRegistrationCardImgUrl + "');";
	}

	/**
	 * 診察券画像アップロードOnchange
	 * @return
	 */
	public String getPatientRegistrationCardImgFileOnchange() {
		return "linkSubmit('includeChildBody:hmma090M14Form:reservationTextManagementItems:" + this.reservationTextManagementIndex + ":doPatientRegistrationCardImgUpLoad');";
	}

	/**
	 * 診察券画像削除Onclick
	 * @return
	 */
	public String getPatientRegistrationCardImgDeleteOnclick() {
		return "linkSubmit('includeChildBody:hmma090M14Form:reservationTextManagementItems:" + this.reservationTextManagementIndex + ":doPatientRegistrationCardImgDelete');";
	}

	/**
	 * 診察券画像src
	 * @return
	 */
	public String getPatientRegistrationCardImgSrc() {
		ReservationTextManagementDto rtm = this.reservationTextManagementItems.get(this.reservationTextManagementIndex);
		return rtm.getPatientRegistrationCardImgUrl();
	}

	/**
	 * 診察券画像サンプルOnclick
	 * @return
	 * @throws IOException
	 */
	public String getPatientRegistrationCardSampleOnclick() throws IOException {
		ReservationTextManagementDto rtm = this.reservationTextManagementItems.get(this.reservationTextManagementIndex);
		String lroot = this.hmProp.rPropStr(HmConst.HMML_WEBAPP_ROOT_PROPKEY);
		return "callHmml02090('" + lroot + "','" + rtm.getCompanyCd() + "','" + rtm.getPatientRegistrationCardImgUrl() + "');";
	}

	/**
	 * 色変え
	 */
	public String getReservationTextManagementRowStyleClass(){

		String ret = "";

		//奇数行
		if((this.reservationTextManagementIndex) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

		return ret;
	}
	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage090('090M14','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage090('090M14','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}


	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit090M14Items.get( this.pageLimit090M14Index );

		if( null == this.pageLimit090M14 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit090M14 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

/*----------------------------------------------*/
/* ページ遷移									*/
/*----------------------------------------------*/
	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {
		return 	"linkSubmit('includeChildBody:hmma090M14Form:pageLimit090M14Items:" + this.pageLimit090M14Index + ":doSelectPageLimit');";
	}
	/*-----------ページ遷移操作-----------*/
	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum090M14 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum090M14;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {
		return this.pageLimit090M14;
	}
	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit090M14 = pageLimit;
	}

}
