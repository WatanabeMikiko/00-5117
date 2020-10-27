/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.IOException;
import java.util.ArrayList;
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
 * 店舗情報設定-店舗編集画面
 * @author a.satou
 *
 */
public class Hmma090M21Page extends Hmma090Page  {

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * 編集権限有無
	 */
	@PageScope
	public boolean lMServiceFuncEdit;

	/**
	 * 店舗紹介 外観内観画像_1有無
	 */
	@PageScope
	public boolean attachFileEyecatchImgFlg = false;

	/**
	 * 画像の一時フォルダ
	 */
	@SubapplicationScope
	public String tempDir;

	/**
	 * メインアップロード画像有無
	 */
	@PageScope
	public boolean attachFileMainImgFlg = false;

	/**
	 * 呼び出し画面
	 */
	@SubapplicationScope
	public String sourcePage;

	/**
	 * サブ画像最大フラグ
	 */
	@SubapplicationScope
	public boolean subImg5Flag;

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
	 * プッシュ通知 予約メール事前通知 true
	 */
	@PageScope
	public boolean pushJizenTuuchiFlg = false;

	/**
	 * プッシュ通知 お知らせ更新 true
	 */
	@PageScope
	public boolean pushOshiraseUpdateFlg = false;

	/**
	 * プッシュ通知 バナー更新 true
	 */
	@PageScope
	public boolean pushBanerUpdateFlg = false;

	/**
	 * 店舗紹介タイトル
	 */
	@SubapplicationScope
	public String syoukaiTitle;

	/**
	 * 店舗紹介文
	 */
	@SubapplicationScope
	public String syoukaiText;

	/**
	 * 店舗紹介 定休日
	 */
	@SubapplicationScope
	public String syoukaiTeikilyuubiText;

	/**
	 * 店舗紹介 営業時間
	 */
	@SubapplicationScope
	public String syoukaiEigiyouJikanText;

	/**
	 * 店舗紹介 最寄り駅
	 */
	@SubapplicationScope
	public String syoukaiMoyoriEkiText;

	/**
	 * 店舗紹介 地図
	 */
	@SubapplicationScope
	public String syoukaiMapUrl;

	/**
	 * 店舗紹介 アクセス
	 */
	@SubapplicationScope
	public String syoukaiAccessText;

	/**
	 * Live Member URL
	 */
	@PageScope
	public String liveMemberUrl;

	/**
	 * アイキャッチ画像アップロードファイル
	 */
	@PageScope
	public UploadedFile syoukaiEyeCatchingImgFile;

    /**
     * 店舗紹介 外観内観画像_1 絶対URL
     */
	@SubapplicationScope
    public String syoukaiSubImgUrl1;

	 /**
     * 店舗紹介 外観内観画像_2 絶対URL
     */
	@SubapplicationScope
    public String syoukaiSubImgUrl2;

	 /**
     * 店舗紹介 外観内観画像_3 絶対URL
     */
	@SubapplicationScope
    public String syoukaiSubImgUrl3;

	 /**
     * 店舗紹介 外観内観画像_4 絶対URL
     */
	@SubapplicationScope
    public String syoukaiSubImgUrl4;

	 /**
     * 店舗紹介 外観内観画像_5 絶対URL
     */
	@SubapplicationScope
    public String syoukaiSubImgUrl5;

	/**
	 * メイン画像アップロードファイル
	 */
	@PageScope
	public UploadedFile syoukaiMainImgFile;

    /**
     * メイン画像 絶対URL
     */
	@SubapplicationScope
    public String syoukaiMainImgUrl;

	/**
	 * アイキャッチ使用フラグ
	 */
	@SubapplicationScope
	public Integer eyeCatchingImgUsedFlg;

	/**
	 * アイキャッチ使用確認フラグ
	 */
	@SubapplicationScope
	public Integer eyeCathingUsedFlg;

/*----------------------------------------------*/
/* 定数											*/
/*----------------------------------------------*/

	/**
	 * 非表示スタイル
	 */
	private static final String SUB_DEL = "Sub_del_icon";

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * オフィスグループ一覧のインデックス
	 */
	@SubapplicationScope
	public int officeIndex;

	/**
	 * 店舗一覧 前画面（hmma090I0から遷移で対象データを特定する為）
	 */
	@SubapplicationScope
	public List<OfficeDto> officeItems;

	@SubapplicationScope
	public OfficeDto office;

	/**
	 * 会員ページ予約受付フラグ
	 */
	@PageScope
	public Boolean reservationFlag;

	/**
	 * サブ画像リスト
	 */
	@SubapplicationScope
	public List<SubImgDto> subImgItems;

	public String subImg;

	public int subImgIndex;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma090M21Logic hmma090M21Logic;

	/**
	 * POS管理(会社単位)DAO
	 */
	public transient PosSystemManageCompanyDao posSystemManageCompanyDao;

	/**
	 * 画面ID
	 */
	//private static final String PAGE_ID = "hmma_hmma090_hmma090M21";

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

		office = officeItems.get(officeLmUrlIndex);
		ofNameDisp = office.getOfName();
		officeCd = office.getOfficeCd();

    	this.officeLmUrlItems = new ArrayList<OfficeDto>();
    	// 会員ページ予約受付フラグ と Live Member URL 設定
    	if(0 >= this.hmma090M21Logic.getCountByKaiinPageReservationFlag(this.hansokuUserDto.getCompanyCd(), office.getOfficeCd())) {
			this.reservationFlag = false;
			// Live Member URL
			this.liveMemberUrl = "";
		} else {
			this.reservationFlag = true;
			try {
				// Live Member URL
				this.liveMemberUrl = this.hmProp.rPropStr(HmConst.HM_LOGIN_ROOT_PROPKEY) + "llogin/" + this.hansokuUserDto.getCompanyCd().toString() + "/" + office.getOfficeCd().toString() + "/";

			} catch (Exception e) {
				// データベースに登録されていない場合は例外が発生する。
				this.liveMemberUrl = "";
			}
		}

		this.subImgItems = new ArrayList<SubImgDto>();

		//店舗情報の取得
    	this.getTempInfo();

    	//LM設定の権限
    	this.hmma090M21Logic.setLMServiceFunc(this, this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd());

    	//編集権限有無
    	this.lMServiceFuncEdit = this.hmma090M21Logic.isLMServiceFunc(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.getHansokuUserDto().getHaUserGrpCd(),
    			"29", "4");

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

		//メインアップロード画像有無
		if (!GrStr.isBlank(this.syoukaiMainImgUrl)) {
			this.attachFileMainImgFlg = true;
		} else {
			this.attachFileMainImgFlg = false;
		}

		if(this.subImgItems.size() != 0) {
			for(int i=0; i < this.subImgItems.size(); i++) {
				//店舗紹介 外観内観画像_1 絶対URL有無
				if (!GrStr.isBlank(this.subImgItems.get(i).getSubImgUrl())) {
					this.attachFileEyecatchImgFlg = true;
				} else {
					this.attachFileEyecatchImgFlg = false;
				}
			}
		}

		return null;

	}

	/**
	 * 店舗紹介の取得
	 */
	private void getTempInfo() {

        //店舗紹介取得
		ReservationTextManagementDto reservationTextManagementDto = this.hmma090M21Logic.getReservationTextManagementDto(this.getHansokuUserDto().getCompanyCd(), officeCd);

        if (reservationTextManagementDto != null) {

        	//プッシュ通知 予約メール事前通知 true
        	this.pushJizenTuuchiFlg = reservationTextManagementDto.isPushJizenTuuchiFlg();
        	//プッシュ通知 お知らせ更新 true
        	this.pushOshiraseUpdateFlg = reservationTextManagementDto.isPushOshiraseUpdateFlg();
        	//プッシュ通知 バナー更新 true
        	this.pushBanerUpdateFlg = reservationTextManagementDto.isPushBanerUpdateFlg();
            //店舗紹介タイトル
            this.syoukaiTitle = reservationTextManagementDto.getSyoukaiTitle();
            //店舗紹介文
            this.syoukaiText = reservationTextManagementDto.getSyoukaiText();
            //店舗紹介 定休日
            this.syoukaiTeikilyuubiText = reservationTextManagementDto.getSyoukaiTeikilyuubiText();
            //店舗紹介 営業時間
            this.syoukaiEigiyouJikanText = reservationTextManagementDto.getSyoukaiEigiyouJikanText();
            //店舗紹介 最寄り駅
            this.syoukaiMoyoriEkiText = reservationTextManagementDto.getSyoukaiMoyoriEkiText();
            //店舗紹介 地図
            this.syoukaiMapUrl = reservationTextManagementDto.getSyoukaiMapUrl();
            //店舗紹介 アクセス
            this.syoukaiAccessText = reservationTextManagementDto.getSyoukaiAccessText();
            //メイン画像 絶対URL
            this.syoukaiMainImgUrl = reservationTextManagementDto.getSyoukaiMainImgUrl();

            //アイキャッチ画像1 絶対URL
            if(reservationTextManagementDto.getSyoukaiSubImgUrl1() != null) {
            	SubImgDto sDto = new SubImgDto();
            	sDto.setSubImgUrl(reservationTextManagementDto.getSyoukaiSubImgUrl1());
            	if(sDto.getSubImgUrl().equals(reservationTextManagementDto.getSyoukaiEyeCatchingImgUrl())) {
            		this.subImgItems.add(sDto);
            		this.subImg = "0";
            	} else {
            		this.subImgItems.add(sDto);
            	}
            }
            if(reservationTextManagementDto.getSyoukaiSubImgUrl2() != null) {
            	SubImgDto sDto = new SubImgDto();
            	sDto.setSubImgUrl(reservationTextManagementDto.getSyoukaiSubImgUrl2());
            	if(sDto.getSubImgUrl().equals(reservationTextManagementDto.getSyoukaiEyeCatchingImgUrl())) {
            		this.subImgItems.add(sDto);
            		this.subImg = "1";
            	} else {
            		this.subImgItems.add(sDto);
            	}
            }
            if(reservationTextManagementDto.getSyoukaiSubImgUrl3() != null) {
            	SubImgDto sDto = new SubImgDto();
            	sDto.setSubImgUrl(reservationTextManagementDto.getSyoukaiSubImgUrl3());
            	if(sDto.getSubImgUrl().equals(reservationTextManagementDto.getSyoukaiEyeCatchingImgUrl())) {
            		this.subImgItems.add(sDto);
            		this.subImg = "2";
            	} else {
            		this.subImgItems.add(sDto);
            	}
            }
            if(reservationTextManagementDto.getSyoukaiSubImgUrl4() != null) {
            	SubImgDto sDto = new SubImgDto();
            	sDto.setSubImgUrl(reservationTextManagementDto.getSyoukaiSubImgUrl4());
            	if(sDto.getSubImgUrl().equals(reservationTextManagementDto.getSyoukaiEyeCatchingImgUrl())) {
            		this.subImgItems.add(sDto);
            		this.subImg = "3";
            	} else {
            		this.subImgItems.add(sDto);
            	}
            }
            if(reservationTextManagementDto.getSyoukaiSubImgUrl5() != null) {
            	SubImgDto sDto = new SubImgDto();
            	sDto.setSubImgUrl(reservationTextManagementDto.getSyoukaiSubImgUrl5());
            	if(sDto.getSubImgUrl().equals(reservationTextManagementDto.getSyoukaiEyeCatchingImgUrl())) {
            		this.subImgItems.add(sDto);
            		this.subImg = "4";
            	} else {
            		this.subImgItems.add(sDto);
            	}
            }

            if (this.subImgItems.size() >= 5) {
				this.subImg5Flag = true;
			} else {
				this.subImg5Flag = false;
			}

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
	 * メイン画像アップロード
	 *
	 * @return
	 * @throws IOException
	 * @throws InterruptedException
	 */
	public Class<?> doMainImageUpLoad() throws IOException, InterruptedException {

		if (this.syoukaiMainImgFile != null) {

			// アップロードファイル拡張子チェック
			if( false == GrFile.isImageFile( this.syoukaiMainImgFile.getName(), false ) ) {
				Object[] args = { this.syoukaiMainImgFile.getName() };
				throw new SRuntimeException( "Wapp0004", args );
			}

			//一時フォルダ
			if (GrStr.isBlank(this.tempDir)) {
				this.tempDir = GrDate.getSysDateTimeStr("yyyyMMdd") + GrStr.getRandomStr();
			}

			this.syoukaiMainImgUrl =  this.hmma090M21Logic.uploadMainImage(this.syoukaiMainImgFile, this.tempDir, this.hansokuUserDto);
		} else {
			this.syoukaiMainImgUrl = null;
		}

		return null;
	}

	/**
	 * メイン画像削除
	 *
	 * @return
	 * @throws InterruptedException
	 * @throws IOException
	 */
	public Class<?> doMainImageDelete() throws IOException, InterruptedException {

		this.hmma090M21Logic.deleteMainImage(this.tempDir, this.hansokuUserDto);

		this.syoukaiMainImgUrl = null;

		return null;
	}


	/**
	 * アップロードメイン画像
	 *
	 * @return
	 */
	public String getmainUploadImageSrc() {
		return this.syoukaiMainImgUrl;
	}

	/**
	 * サブ画像削除
	 *
	 * @return
	 */
	public Class<?> doSubImgDelete() {

		this.subImgItems.remove(this.subImgIndex);
		if(this.subImg != null) {
			//アイキャッチに使用チェックの画像を作事した場合、一番上にチェックが入る
			if(this.subImg.equals(String.valueOf(this.subImgIndex))) {
				this.subImg = "0";
			}
			if (this.subImgItems.size() >= 5) {
				this.subImg5Flag = true;
			} else {
				this.subImg5Flag = false;
			}
		}

		return null;
	}
	/**
	 * 店舗紹介 外観内観画像 アップロード
	 *
	 * @return
	 * @throws IOException
	 * @throws InterruptedException
	 */
	public Class<?> doEyecatchImageUpLoad() throws IOException, InterruptedException {

		SubImgDto sDto = new SubImgDto();
		//店舗紹介 外観内観画像_1 アップロードファイル
		if (this.syoukaiEyeCatchingImgFile != null) {

			// アップロードファイル拡張子チェック
			if( false == GrFile.isImageFile( this.syoukaiEyeCatchingImgFile.getName(), false ) ) {
				Object[] args = { this.syoukaiEyeCatchingImgFile.getName() };
				throw new SRuntimeException( "Wapp0004", args );
			}

			//一時フォルダ
			if (GrStr.isBlank(this.tempDir)) {
				this.tempDir = GrDate.getSysDateTimeStr("yyyyMMdd") + GrStr.getRandomStr();
			}

			sDto.setSubImgUrl(this.hmma090M21Logic.uploadSubImage(this.syoukaiEyeCatchingImgFile, this.tempDir, this.hansokuUserDto));

			if (this.subImg == null) this.subImg = String.valueOf(this.subImgIndex);
			this.subImgItems.add(sDto);

			if (this.subImgItems.size() >= 5) {
					subImg5Flag = true;
			}

		} else {
			this.syoukaiSubImgUrl1 = null;
		}

		return null;
	}

	/**
	 * サブ画像削除
	 *
	 * @return
	 */
	public String getdoSubImgDeleteLinkOnclick() {
		return "linkSubmit('includeChildBody:hmma090M21Form:subImgItems:" + this.subImgIndex + ":doSubImgDelete');";
	}

	/**
	 * サブ画像削除ボタン非表示VIEW
	 *
	 * @return
	 */
	public String getsubDelStyleClass() {
		if (lMServiceFuncEdit) {
			return null;
		} else {
			return SUB_DEL;
		}
	}

	/**
	 * アップロード 店舗紹介 外観内観画像
	 *
	 * @return
	 */
	public String geteyecatchUploadImageSrc() {
		return this.subImgItems.get(subImgIndex).getSubImgUrl();
	}

	/**
	 * アップロード 店舗紹介 外観内観画像
	 *
	 * @return
	 */
	public int getEyeCatchingImgUsedFlgValue() {
		return this.subImgIndex;
	}

	/**
	 *
	 */
	public String getGoLiveMemberTopHref() {
		return liveMemberUrl;
	}

	/**
	 * 更新
	 *
	 * @return
	 */
	public Class<?> doOnceFinishSave() throws IOException {

		this.hmma090M21Logic.insert(this);

		return Hmma090M20Page.class;
	}

	/**
	 * 戻る
	 * @return
	 */
	public Class<?> doHmma090M20() {

		return Hmma090M20Page.class;
	}

	/**
	 * サブ画像最大登録数
	 *
	 * @return
	 */
	public boolean isSubImgMax5() {
		if (!this.subImg5Flag) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * サブ画像リストの有無
	 *
	 * @return
	 */
	public boolean isSubImgNotFlag() {
		if (this.subImgItems.size() != 0 && this.subImgItems != null) {
			return true;
		} else {
			return false;
		}
	}

	 /**
	 * LM URLの有無
	 *
	 * @return
	 */
	public boolean isLmNotFlag() {
		if(liveMemberUrl.equals("")){
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 営業時間
	 * @return
	 */
	@Override
	public Class<?> doHmma09021() {
		this.selectOffice = officeCd;
		return Hmma09021Page.class;
	}
}
