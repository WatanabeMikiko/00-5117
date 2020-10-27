package jp.co.groony.hm.web.hmma.hmma090;



import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.NewReservationFormDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.util.UploadedFile;

/**
 * 新規予約フォーム
 * 商品選択
 *
 * @author ikemoto
 */
public class Hmma09006Page extends Hmma09085Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * フォームタイトル
	 */
	@SubapplicationScope
	public String formTitle;

	/**
	 * タイトル画像アップロード
	 */
	@PageScope
	public UploadedFile titleImageFile;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

    /**
     * タイトル画像 URL
     */
	@SubapplicationScope
    public String titleImageUrl;

	/**
	 * 選択済み商品（バックアップ）
	 */
	@SubapplicationScope
	public List<GoodsDto> selectedGoodsItems_back;
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * フォーム番号
	 */
	@SubapplicationScope
	public Integer formNo;

	/**
	 * 同意文タイトル
	 */
	@SubapplicationScope
	public String agreementTitle;

	/**
	 * 同意文
	 */
	@SubapplicationScope
	public String agreementText;

	/**
	 * 同意書ファイルURL
	 */
	@SubapplicationScope
	public String agreementUrl;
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
	 * 選択した商品グループ（バックアップ）
	 */
	@SubapplicationScope
	public String selectedGoodsGroup_back;

	/**
	 * 商品グループのスクロール位置（バックアップ）
	 */
	@SubapplicationScope
	public Integer goodsGroupScroll_back;

	/**
	 * 商品のスクロール位置（バックアップ）
	 */
	@SubapplicationScope
	public Integer goodsScroll_back;

	/**
	 * 選択済み商品のスクロール位置（バックアップ）
	 */
	@SubapplicationScope
	public Integer selectedGoodsScroll_back;

	/**
	 * 選択済み商品追加フラグ（最下部にスクロールするために使用する）（バックアップ）
	 */
	@SubapplicationScope
	public boolean selectedGoodsAddFlg_back;
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma09006Logic hmma09006Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma09085";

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

    	//LM設定の権限
    	this.hmma09006Logic.setLMServiceFunc(this, this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd());

    	//編集権限有無
    	this.lMServiceFuncEdit = this.hmma09006Logic.isLMServiceFunc(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd(),
    			"29", "22");

		//同意書の設定からの戻りならバックアップを戻す
		if (this.previousViewId.indexOf("hmma09009") > 0) {

			this.selectedGoodsItems = this.selectedGoodsItems_back;
			this.selectedGoodsGroup = this.selectedGoodsGroup_back;
			this.goodsGroupScroll = this.goodsGroupScroll_back;
			this.goodsScroll = this.goodsScroll_back;
			this.selectedGoodsScroll = this.selectedGoodsScroll_back;
			this.selectedGoodsAddFlg = this.selectedGoodsAddFlg_back;


		//同意書の設定以外からの遷移なら初期処理
		} else {

			this.selectedGoodsItems_back = null;
			this.tempDir = null;
			this.selectedGoodsGroup_back = null;
			this.goodsGroupScroll_back = null;
			this.goodsScroll_back = null;
			this.selectedGoodsScroll_back = null;
			this.selectedGoodsAddFlg_back = false;
			this.titleImageUrl = null;
			this.formTitle = null;
			this.agreementTitle = null;
			this.agreementText = null;
			this.agreementUrl = null;

			//フォーム商品リストの取得
			if (this.formNo != null) {

				//フォームタイトル
				NewReservationFormDto newReservationFormDto = this.hmma09006Logic.getNewReservationFormDto(this.hansokuUserDto.getCompanyCd(), this.formNo);
				if (newReservationFormDto != null) {
					//フォームタイトル
					this.formTitle = newReservationFormDto.getFormTitle();
					//タイトル画像
					if (!GrStr.isBlank(newReservationFormDto.getFormTitleImage())) {

						//更新権限有り
						if (this.lMServiceFuncEdit) {

							//一時フォルダ
							if (GrStr.isBlank(this.tempDir)) {
								this.tempDir = GrDate.getSysDateTimeStr("yyyyMMdd") + GrStr.getRandomStr();
							}
							//画像ファイルを一時フォルダにコピー
							this.titleImageUrl = this.hmma09006Logic.copyImageTemp(this.hansokuUserDto.getCompanyCd(), this.formNo, this.tempDir, newReservationFormDto.getFormTitleImage());

						//更新権限無し
						} else {

							//画像URL
							this.titleImageUrl =
								this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) + "/" +
								HmConst.COMPANY_FOLDER_NAME + "/" +
								this.hansokuUserDto.getCompanyCd() + "/" + HmConst.LM_FOLDER_NAME + "/" + HmConst.LM_NEW_FORM_FOLDER_NAME + "/" +
								this.formNo + "/" + newReservationFormDto.getFormTitleImage();
						}
					}

					//同意文タイトル
					this.agreementTitle = newReservationFormDto.getAgreementTitle();
					//同意文
					this.agreementText = newReservationFormDto.getAgreementText();
					//同意書ファイルURL
					this.agreementUrl = newReservationFormDto.getAgreementUrl();

				}

				this.selectedGoodsItems = this.hmma09006Logic.getFormGoodsList(this.hansokuUserDto.getCompanyCd(), this.formNo);
			} else {
				this.selectedGoodsItems = new ArrayList<GoodsDto>();
			}

			//商品グループのスクロール位置の初期化
			this.goodsGroupScroll = 0;
			//商品のスクロール位置の初期化
			this.goodsScroll = 0;
			//選択済み商品のスクロール位置の初期化
			this.selectedGoodsScroll = 0;
			//選択済み商品追加フラグオフ
			this.selectedGoodsAddFlg = false;

		}

		//商品グループ取得
		this.goodsGroupItems = this.hmma09006Logic.getGoodsGroupList(this.hansokuUserDto.getCompanyCd());

		if (GrStr.isBlank(this.selectedGoodsGroup) && this.goodsGroupItems != null && this.goodsGroupItems.size() > 0) {
			//最初の商品グループを選択状態にする
			this.selectedGoodsGroup = this.goodsGroupItems.get(0).getGoodsGroup();
		}

		//最初の商品グループの商品を取得する
		this.goodsItems = this.hmma09006Logic.getGoodsList(this.hansokuUserDto.getCompanyCd(), this.selectedGoodsGroup, this.selectedGoodsItems);
		if (this.goodsItems == null) {
			this.goodsItems = new ArrayList<GoodsDto>();
		}


		return null;
	}

	/**
	 * タイトル画像アップロード
	 *
	 * @return
	 * @throws IOException
	 * @throws InterruptedException
	 */
	public Class<?> doTitleImageFileUpload() throws IOException, InterruptedException {

		if (this.titleImageFile != null) {

			// アップロードファイル拡張子チェック
			if( false == GrFile.isImageFile( this.titleImageFile.getName(), false ) ) {
				Object[] args = { this.titleImageFile.getName() };
				throw new SRuntimeException( "Wapp0004", args );
			}

			//一時フォルダ
			if (GrStr.isBlank(this.tempDir)) {
				this.tempDir = GrDate.getSysDateTimeStr("yyyyMMdd") + GrStr.getRandomStr();
			}

			this.titleImageUrl =  this.hmma09006Logic.uploadTitleImage(this.titleImageFile, this.tempDir, this.hansokuUserDto.getCompanyCd());
		} else {
			this.titleImageUrl = null;
		}

		return null;
	}


	/**
	 * タイトル画像削除
	 *
	 * @return
	 * @throws InterruptedException
	 * @throws IOException
	 */
	public Class<?> doDeleteTitleImageFile() throws IOException, InterruptedException {

		this.hmma09006Logic.deleteTitleImage(this.tempDir, this.hansokuUserDto.getCompanyCd());

		this.titleImageUrl = null;

		return null;
	}


	/**
	 * 商品選択
	 * @return
	 */
	public Class<?> doSelectGoods(){
		super.doSelectGoods();

		//最初に選択した商品をタイトルのデフォルト値にする
		if (GrStr.isBlank(this.formTitle) && this.selectedGoodsItems.size() == 1) {
			this.formTitle = this.selectedGoodsItems.get(0).getGdsGoodsName();
		}

		return null;
	}

	/**
	 * 商品グループ選択
	 * @return
	 */
	public Class<?> doSelectGoodsGroup(){

		//選択された商品グループを取得する
		this.selectedGoodsGroup = this.goodsGroupItems.get(this.goodsGroupIndex).getGoodsGroup();

		//商品一覧を取得
		this.goodsItems = this.hmma09006Logic.getGoodsList(this.hansokuUserDto.getCompanyCd(), this.selectedGoodsGroup, this.selectedGoodsItems);

		//商品スクロール位置を初期化
		this.goodsScroll = 0;

		return null;
	}

	/**
	 * 予約受付時間へ
	 * @return
	 * @throws IOException
	 */
	public Class<?> doHmma09007() throws IOException{

		//登録、更新
		this.update();

		return Hmma09007Page.class;
	}

	/**
	 * 保存して一覧へ
	 * @return
	 * @throws IOException
	 */
	public Class<?> doUpdateHmma09005() throws IOException{

		//登録、更新
		this.update();

		return Hmma09005Page.class;
	}

	/**
	 * 登録、更新
	 * @throws IOException
	 */
	private void update() throws IOException {

		//更新権限有り
		if (this.lMServiceFuncEdit) {

			if(this.selectedGoodsItems == null || this.selectedGoodsItems.size() == 0) {
				Object[] args = {"商品を選択してください。"};
				throw new SRuntimeException("Eapp0051", args);
			}

			if(GrStr.isBlank(this.formTitle)) {
				Object[] args = {"フォームタイトルを入力してください。"};
				throw new SRuntimeException("Eapp0051", args);
			} else if (this.formTitle.length() > 100) {
				Object[] args = {"フォームタイトルは100文字以内で入力してください。"};
				throw new SRuntimeException("Eapp0051", args);
			}

			//商品の更新
			this.formNo = this.hmma09006Logic.update(this.hansokuUserDto.getCompanyCd(), this.formNo, this.formTitle, this.tempDir, GrFile.getFnameFromUrl(this.titleImageUrl),
					this.selectedGoodsItems, this.getHansokuUserDto().getHaUserId(), this.agreementTitle, this.agreementText, this.agreementUrl);

			if (this.formNo == null) {
				Object[] args = {"保存に失敗しました。最初から入力をやり直してください。"};
				throw new SRuntimeException("Eapp0051", args);
			}
		}

	}

	/**
	 * 同意書へ
	 * @return
	 */
	public Class<?> doHmma09009(){

		//選択商品をバックアップ
		this.selectedGoodsItems_back = this.selectedGoodsItems;
		this.selectedGoodsGroup_back = this.selectedGoodsGroup;
		this.goodsGroupScroll_back = this.goodsGroupScroll;
		this.goodsScroll_back = this.goodsScroll;
		this.selectedGoodsScroll_back = this.selectedGoodsScroll;
		this.selectedGoodsAddFlg_back = this.selectedGoodsAddFlg;

		return Hmma09009Page.class;
	}

	/**
	 * 新規予約フォーム一覧
	 * @return
	 */
	public Class<?> doHmma09005() {

		//テンポラリフォルダを削除
		try {
			this.hmma09006Logic.delImageTemp(this.hansokuUserDto.getCompanyCd(), this.tempDir);
		} catch (IOException e) {
		}

		return Hmma09005Page.class;
	}

	/*----------------------------------------------*/
	/* ページ遷移メソッド							*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/

	/**
	 * タイトル画像の有無
	 * @return
	 */
	public boolean isattachFileTitleImg() {
		return !GrStr.isBlank(this.titleImageUrl);
	}

	/**
	 * 商品グループの選択
	 */
	public String getdoSelectGoodsGroupLinkOnclick() {

		return "linkSubmit('includeChildBody:hmma09006Form:goodsGroupItems:" + this.goodsGroupIndex + ":doSelectGoodsGroup')";
	}

	/**
	 * 商品の選択
	 */
	public String getdoSelectGoodsLinkOnclick(){

		//編集権限無し
		if (!this.lMServiceFuncEdit) {
			return null;
		}

		//選択済みの商品は押せないようにする（削除フラグを代用）
		if(this.goodsItems.get(this.goodsIndex).isDelflg()) return null;

		return "linkSubmit('includeChildBody:hmma09006Form:goodsItems:" + this.goodsIndex + ":doSelectGoods')";
	}


	/**
	 * 選択済み商品の選択
	 */
	public String getdoDeleteGoodsLinkOnclick(){

		return "linkSubmit('includeChildBody:hmma09006Form:selectedGoodsItems:" + this.selectedGoodsIndex + ":doDeleteGoods')";
	}

	/**
	 * アップロードアイキャッチ画像
	 *
	 * @return
	 */
	public String gettitleImageSrc() {
		return this.titleImageUrl;
	}
	/*----------------------------------------------*/
	/* プロパティ									*/
	/*----------------------------------------------*/

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	public boolean isNullFormNo() {
		return (this.formNo == null);
	}
}
