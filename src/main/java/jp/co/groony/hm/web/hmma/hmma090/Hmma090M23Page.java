/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.PosSystemManageCompanyDao;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.util.UploadedFile;

/**
 * バナー作成画面
 * @author a.satou
 *
 */
public class Hmma090M23Page extends Hmma090Page  {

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
	@SubapplicationScope
	public String tempDir;

	/**
	 * バナー画像有無
	 */
	@PageScope
	public boolean attachFileImgBanerImgFlg = false;

	/**
	 * 呼び出し画面
	 */
	@SubapplicationScope
	public String sourcePage;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * オフィスグループリスト
	 */
	@SubapplicationScope
	public List<OfficeDto> officeLmUrlItems;

	/**
	 * オフィスグループ一覧のインデックス
	 */
	public int officeLmUrlIndex;

	/**
	 * オフィスコード
	 * 編集画面へ引き渡す
	 */
	@SubapplicationScope
	public Integer officeCd;

	/**
	 * オフィス名
	 */
	@SubapplicationScope
	public String ofName;

	/**
	 * 表示用オフィス名
	 */
	@SubapplicationScope
	public String ofNameDisp;

	/**
	 * TinyMCE
	 */
	@SubapplicationScope
    public String TinyMCE;

	/**
     * テキストバナー
     */
	@SubapplicationScope
    public String textBanerText;

	/**
	 * バナー画像アップロードファイル
	 */
	@SubapplicationScope
	public UploadedFile imgBanerImgFile;

	/**
     * バナー画像リンクURL
     */
	@SubapplicationScope
    public String imgBanerLinkUrl;

    /**
     * バナー画像 絶対URL
     */
	@SubapplicationScope
    public String imgBanerImgUrl;

	/**
     * バナー更新日時
     */
	@SubapplicationScope
    public Timestamp banerUpdDate;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * バナー設定 オフィスグループリスト
	 */
	@SubapplicationScope
	public int officeBanerIndex;

	/**
	 * バナー設定 オフィスグループリスト
	 */
	@SubapplicationScope
	public List<ReservationTextManagementDto> officeBanerItems;

	@SubapplicationScope
	public ReservationTextManagementDto reservationTextManagementDto;

	/**
	 * 会員ページ予約受付フラグ
	 */
	@PageScope
	public Boolean reservationFlag;

	/**
	 * 一括設定用フラグ
	 */
	@SubapplicationScope
	public boolean allSetSW;
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma090M23Logic hmma090M23Logic;

	/**
	 * POS管理(会社単位)DAO
	 */
	public transient PosSystemManageCompanyDao posSystemManageCompanyDao;

	/**
	 * 画面ID
	 */
	//private static final String PAGE_ID = "hmma_hmma090_hmma090M23";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> initialize() throws Exception{

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		//if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, null)){
		//	throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		//}

		reservationTextManagementDto = officeBanerItems.get(officeBanerIndex);
		ofNameDisp = reservationTextManagementDto.getOfName();
		officeCd = reservationTextManagementDto.getOfficeCd();

		//所属店舗グループ設定
		this.syozokuTenpoGroupName =
			this.hmma090M23Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		//店舗情報の取得
    	this.getTempInfo();

    	//LM設定の権限
    	this.hmma090M23Logic.setLMServiceFunc(this, this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd());

    	//編集権限有無
    	this.lMServiceFuncEdit = this.hmma090M23Logic.isLMServiceFunc(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd(),
    			"29", "12");


        //画像をテンポラリフォルダへ移動
		this.tempDir = GrDate.getSysDateTimeStr("yyyyMMdd") + GrStr.getRandomStr();
		this.hmma090M23Logic.imageToTemp(this.getHansokuUserDto().getCompanyCd(), this.officeCd, this.tempDir);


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

		//バナー画像有無
		if (!GrStr.isBlank(this.imgBanerImgUrl)) {
			this.attachFileImgBanerImgFlg = true;
		} else {
			this.attachFileImgBanerImgFlg = false;
		}

		return null;

	}

	/**
	 * 店舗紹介の取得
	 */
	private void getTempInfo() {

		if(!this.allSetSW) {
	        //店舗紹介取得
			ReservationTextManagementDto reservationTextManagementDto = this.hmma090M23Logic.selectTempoBaner(this.getHansokuUserDto().getCompanyCd(), officeCd);

	        if (reservationTextManagementDto != null) {

	            //バナー画像 絶対URL
	            this.imgBanerImgUrl = reservationTextManagementDto.getImgBanerImgUrl();
	          //バナー画像リンクURL
	            this.imgBanerLinkUrl = reservationTextManagementDto.getImgBanerLinkUrl();
	            //テキストバナー
	            this.TinyMCE = reservationTextManagementDto.getTextBanerText();
	            //バナー更新日時
	            this.banerUpdDate = reservationTextManagementDto.getBanerUpdDate();

	        }
		} else {

		}

        //画像をテンポラリフォルダへ移動し、画像srcをテンポラリフォルダに変更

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
	 * バナー画像アップロード
	 *
	 * @return
	 * @throws IOException
	 * @throws InterruptedException
	 */
	public Class<?> doBanerImageUpLoad() throws IOException, InterruptedException {

		if (this.imgBanerImgFile != null) {

			// アップロードファイル拡張子チェック
			if( false == GrFile.isImageFile( this.imgBanerImgFile.getName(), false ) ) {
				Object[] args = { this.imgBanerImgFile.getName() };
				throw new SRuntimeException( "Wapp0004", args );
			}

			//一時フォルダ
			if (GrStr.isBlank(this.tempDir)) {
				this.tempDir = GrDate.getSysDateTimeStr("yyyyMMdd") + GrStr.getRandomStr();
			}

			this.imgBanerImgUrl =  this.hmma090M23Logic.uploadBanerImage(this.imgBanerImgFile, this.tempDir, this.hansokuUserDto, this.allSetSW);
		} else {
			this.imgBanerImgUrl = null;
		}

		return null;
	}

	/**
	 * バナー画像削除
	 *
	 * @return
	 * @throws InterruptedException
	 * @throws IOException
	 */
	public Class<?> doBanerImageDelete() throws IOException, InterruptedException {

		this.hmma090M23Logic.deleteBanerImage(this.tempDir, this.hansokuUserDto);

		this.imgBanerImgUrl = null;

		return null;
	}

	/**
	 * バナー画像
	 *
	 * @return
	 */
	public String getimgBanerImgSrc() {
		return this.imgBanerImgUrl;
	}

	/**
	 * 更新
	 *
	 * @return
	 */
	public Class<?> doOnceFinishSave() throws IOException {

		this.hmma090M23Logic.insert(this);

		return Hmma090M22Page.class;
	}

	/**
	 * 戻る
	 * @return
	 */
	public Class<?> doHmma090M22() {

		return Hmma090M22Page.class;
	}

}
