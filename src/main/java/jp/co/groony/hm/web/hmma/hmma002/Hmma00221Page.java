/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma002;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Email;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.util.UploadedFile;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.KounyuServiceDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.logic.TenpoGroupLogic;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 自社情報の編集ウインドウ（インライン）
 * @author h.ikemoto
 *
 */
public class Hmma00221Page extends Hmma002Page {

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 会社コード
	 */
	@PageScope
	public Integer companyCd;

	/**
	 * 社名
	 */
	@PageScope
	@Required(target="doUpdate")
	@Length(maximum=200, target="doUpdate")
	@RegularExpression( messageId="Eapp0022",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doUpdate")
	public String coSyaMei;

	/**
	 * 頭文字
	 */
	@PageScope
	public String coKashira;

	/**
	 * 会員向け表示社名
	 */
	@PageScope
	@Required(target="doUpdate")
	@Length(maximum=50, target="doUpdate")
	public String coKaiinSyaMei;

	/**
	 * フリガナ
	 */
	@PageScope
	@Required(target="doUpdate")
	@Length(maximum=200, target="doUpdate")
	@RegularExpression( messageId="Eapp0014",pattern = "^[ァ-ヶー 　]*$", target="doUpdate")
	public String coFurigana;

	/**
	 * メールアドレス
	 */
	@PageScope
	@Required(target="doUpdate")
	@Email(target="doUpdate", pattern=HmConst.EMAIL_VALIDATOR_PATTERN)
	@Length(maximum=100, target="doUpdate")
	public String coMailAddress;

	/**
	 * 郵便番号
	 */
	@PageScope
	@Length(maximum=30, target="doUpdate")
	@RegularExpression(messageId="Eapp0020",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU , target="doUpdate")
	public String coPostNo1;

	/**
	 * 都道府県コード
	 */
	@PageScope
	public String coAddCd;

	/**
	 * 都道府県リスト
	 */
	@PageScope
	public List<FormListDto> coAddCdItems;

	/**
	 * 住所１
	 */
	@PageScope
	@Length(maximum=50, target="doUpdate")
	@RegularExpression( messageId="Eapp0010",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doUpdate")
	public String coAddress1;

	/**
	 * 住所２
	 */
	@PageScope
	@Length(maximum=50, target="doUpdate")
	@RegularExpression( messageId="Eapp0010",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doUpdate")
	public String coAddress2;

	/**
	 * 住所３
	 */
	@PageScope
	@Length(maximum=50, target="doUpdate")
	@RegularExpression( messageId="Eapp0010",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doUpdate")
	public String coAddress3;

	/**
	 * 電話番号
	 */
	@PageScope
	@Length(maximum=30, target="doUpdate")
	@RegularExpression(messageId="Eapp0007",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU , target="doUpdate")
	public String coTel1;

	/**
	 * FAX番号
	 */
	@PageScope
	@Length(maximum=30, target="doUpdate")
	@RegularExpression(messageId="Eapp0038",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU , target="doUpdate")
	public String coFax1;

	/**
	 * 備考
	 */
	@PageScope
	@Length(maximum=2000, target="doUpdate")
	public String coBikou;

	/**
	 * 営業所リスト
	 */
	@SubapplicationScope
	public List<OfficeDto> officeItems;

	/**
	 * 営業所リストのIndex
	 */
	@SubapplicationScope
	public int officeIndex;

	/**
	 * 店舗コード
	 */
	 @PageScope
	public Integer officeCd;

	/**
	 * 営業所名(短縮)
	 */
	 @PageScope
	public String ofNameSubstr;

	/**
	 * 営業所名郵便番号
	 */
	 @PageScope
	public String ofPostNo;

	/**
	 * 営業所住所
	 */
	 @PageScope
	public String ofAddressShort;

	/**
	 * 営業所名電話番号
	 */
	 @PageScope
	public String ofTel;

	/**
	 * 出力用店舗コード
	 */
	 @PageScope
	public Integer outputOfficeCd;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 更新前自社情報（画面にない項目の保持用）
	 */
	@PageScope
	public CompanyDto coDto;

	/**
	 * 会社ロゴファイル
	 */
	@PageScope
	public UploadedFile coLogoImageFile;

	/**
	 * 会社ロゴファイルの伸縮率
	 */
	@PageScope
	@LongRange(minimum = 10, maximum = 300, target="doUpdate, doCoLogoImageUpLoad")
	public Integer coLogoImageRate;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * ウインドウ制御変数(hidden)
	 */
	@PageScope
	public String windowCtrl;

	/**
	 * 営業所削除リスト
	 */
	@PageScope
	public List<OfficeDto> delOfficeItems;

	/**
	 * POSサービスを購入しているかどうかのフラグ
	 */
	@PageScope
	public boolean havePosFlg;

	/**
	 * 最強管理者フラグ
	 */
	@PageScope
	public boolean haAdminUserFlgMenu;

	/**
	 * 店舗グループ削除ありフラグ
	 */
	@PageScope
	public boolean tenpoGroupDelFlg;

	/**
	 * 他社レセコン連携の有無
	 */
	@PageScope
	public boolean outsideRezeptLinkFlg;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma00221Logic hmma00221Logic;

	/**
	 * 店舗グループ共通ロジック
	 */
	public transient TenpoGroupLogic tenpoGroupLogic;
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 */
	public Class<?> initialize() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

    	//最強管理者フラグ
    	this.haAdminUserFlgMenu = this.getHansokuUserDto().isHaAdminUserFlg();

		//都道府県リストの設定
		this.coAddCdItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_AREA_CD);

    	//会社情報の取得
		this.coDto = null;
    	this.coDto = hmma00221Logic.getCoInfo(this.getHansokuUserDto().getCompanyCd());

    	KounyuServiceDto kounyuServiceDto = new KounyuServiceDto();

    	kounyuServiceDto = this.hmma00221Logic.getBuyPosService(this.getHansokuUserDto().getCompanyCd());

    	//会社コード
    	this.companyCd = this.coDto.getCompanyCd();

    	if(kounyuServiceDto!=null){

    		//会員向け会社名
			this.coKaiinSyaMei = this.coDto.getCoKaiinSyaMei();
    		//会社ロゴ
    		this.coLogoImageFileName = this.coDto.getCoLogoImage();
    		//DBの元々の会社ロゴファイル名を設定（更新時・削除時ファイル削除用）
    		this.orgImageFileName = this.coDto.getCoLogoImage();

    		this.havePosFlg = true;
    	}
    	this.uplImageFileFlg = false;
		this.delImageFileFlg = false;

    	//社名
    	this.coSyaMei = this.coDto.getCoSyaMei();
    	//フリガナ
    	this.coFurigana = this.coDto.getCoFurigana();
    	//メールアドレス
    	this.coMailAddress = this.coDto.getCoMailAddress();
    	//郵便番号１
    	this.coPostNo1 = this.coDto.getCoPostNo1();
//        	//郵便番号２
//        	this.coPostNo2 = this.coDto.getCoPostNo2();
    	//都道府県コード
    	this.coAddCd = this.coDto.getCoAddCd();
    	//住所１
    	this.coAddress1 = this.coDto.getCoAddress1();
    	//住所２
    	this.coAddress2 = this.coDto.getCoAddress2();
    	//住所３
    	this.coAddress3 = this.coDto.getCoAddress3();
    	//電話番号１
    	this.coTel1 = this.coDto.getCoTel1();
//        	//電話番号２
//        	this.coTel2 = this.coDto.getCoTel2();
//        	//電話番号３
//        	this.coTel3 = this.coDto.getCoTel3();
    	//FAX番号１
    	this.coFax1 = this.coDto.getCoFax1();
//        	//FAX番号２
//        	this.coFax2 = this.coDto.getCoFax2();
//        	//FAX番号３
//        	this.coFax3 = this.coDto.getCoFax3();
    	//備考
    	this.coBikou = this.coDto.getCoBikou();

    	this.officeItems = null;
		this.officeItems = hmma00221Logic.getOfficeInfo(this.getHansokuUserDto().getCompanyCd());
		this.delOfficeItems = new ArrayList<OfficeDto>();
		this.tenpoGroupDelFlg = false;

        //他社レセコン連携の有無
        if (!GrStr.isBlank(this.getOutsideRezeptCd())) {
        	this.outsideRezeptLinkFlg = true;
        }

		return null;
	}

	/**
	 * 郵便番号から住所を設定
	 */
	public void doSetAddressByZipCode() {

		String[] address = GrStr.getaddressByZipCode(this.coPostNo1);
		if (address != null) {
    		//都道府県
			this.coAddCd= this.hmmaCommonLogic.hmCommonLogic.getAreaCode(address[0]);
    		//市・区
    		this.coAddress1 = address[1] + address[2];
		} else {
			this.coAddCd = null;
    		this.coAddress1 = null;
    		if (!GrStr.isBlank(this.coPostNo1)) {
    			throw new SRuntimeException("Eapp0047");
    		}
		}
	}

	/**
	 * 更新
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doUpdate() throws IOException {

		//更新処理
		hmma00221Logic.update(this);

		// 初期画面に遷移
		//return this.getHansokuUserDto().getInitPartId();

		FacesMessageUtil.addInfoMessage("Iapp1025");

		//会社ロゴ アップロードフラグを初期化
		this.uplImageFileFlg = false;

		//会社ロゴ 削除フラグを初期化
		this.delImageFileFlg = false;

		return null;

	}

	/**
	 * 店舗・営業所の登録画面へ遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="officeItems")
	public Class<?> doHmma00222If() {

		return Hmma00222IfPage.class;
	}

	/**
	 * 店舗・営業所の編集画面へ遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="officeItems,officeIndex")
	public Class<?> doHmma00224If() {

		return Hmma00224IfPage.class;
	}

	/**
	 * 店舗・営業所の削除
	 * @return
	 */
	public Class<?> doDeleteOffice() {

		//削除オフィス取得
		OfficeDto coDto = this.officeItems.get(this.officeIndex);

		//登録前の店舗の場合チェックしない。
		if (coDto != null && coDto.getOfficeCd() != null) {

			//削除オフィスの店舗グループNO取得
			Integer delTenpoGroupNo = this.tenpoGroupLogic.tenpoGroupNo(coDto.getOfficeCd(),this.getHansokuUserDto().getCompanyCd());

			//削除する店舗の所属ユーザを取得
			List<HansokuUserDto> delOfficeUserItems = this.hansokuUserDao.selectTenpoGroupUser(this.getHansokuUserDto().getCompanyCd(),delTenpoGroupNo);

			//削除する店舗に所属しているユーザがいる場合は削除しない
			if(delOfficeUserItems != null && delOfficeUserItems.size() > 0){
				String userNameList = "";
				for(HansokuUserDto dto:delOfficeUserItems){
					userNameList += ("［" + dto.getHaUserName() + "］");
				}
				List<Object> olist = new ArrayList<Object>();
				olist.add(coDto.getOfName());
				olist.add(userNameList);
				FacesMessageUtil.addInfoMessage("Wapp1022", olist.toArray());
				return null;
			}
		}

		//削除リストに追加
		if (!this.delOfficeItems.contains(coDto)) {
			this.delOfficeItems.add(coDto);
		}

		//登録前の店舗の場合チェックしない。
		if (coDto != null && coDto.getOfficeCd() != null) {
			//削除する店舗・営業所を削除した場合に削除される店舗グループ一覧を取得
			List<TenpoGroupDto> delTenpoItems = this.hmma00221Logic.selectDeleteTenpoGroup(this.getHansokuUserDto().getCompanyCd(),this.delOfficeItems);

			//削除される店舗グループの有無により店舗グループ削除フラグを設定する
			if(delTenpoItems != null && delTenpoItems.size() > 0){
				//削除される店舗グループがある時、その店舗グループに所属しているユーザがいないかチェックする
				for(TenpoGroupDto delTenpoDto:delTenpoItems){
					//削除する店舗に所属しているユーザがいる場合は削除しない
					List<HansokuUserDto> delTenpoUserItems = this.hansokuUserDao.selectTenpoGroupUser(delTenpoDto.getCompanyCd(),delTenpoDto.getTenpoGroupNo());
					if(delTenpoUserItems != null && delTenpoUserItems.size() > 0){
						//削除リストから外す
						this.delOfficeItems.remove(coDto);

						String userNameList = "";
						for(HansokuUserDto dto:delTenpoUserItems){
							userNameList += ("［" + dto.getHaUserName() + "］");
						}
						List<Object> olist = new ArrayList<Object>();
						olist.add(coDto.getOfName());
						olist.add(userNameList);
						olist.add(delTenpoDto.getTenpoGroupName());
						FacesMessageUtil.addInfoMessage("Wapp1021", olist.toArray());
						return null;
					}
				}
				//店舗グループ削除あり
				this.tenpoGroupDelFlg = true;
			}else{
				//店舗グループ削除なし
				this.tenpoGroupDelFlg = false;
			}
		}

		this.officeItems.remove(this.officeIndex);

		return null;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ(購入履歴)
	 * @return　cssのクラス名
	 */
	public String getOfficerow_1StyleClass() {
		return (this.officeIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}
	public String getOfficerow_2StyleClass() {
		return (this.officeIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}
	public String getOfficerow_3StyleClass() {
		return (this.officeIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}
	public String getOfficerow_4StyleClass() {
		return (this.officeIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * 住所が未登録か
	 * @return
	 */
	public boolean isNullAddress() {
    	return GrStr.isBlank(this.officeItems.get(this.officeIndex).getOfAddress());
	}

	/**
	 * 電話番号が未登録か
	 * @return
	 */
	public boolean isNullTel() {
    	return GrStr.isBlank(this.officeItems.get(this.officeIndex).getOfTel());
	}

	/**
	 *  営業所名のツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getOfNameTpTitle() {
		return this.officeItems.get(this.officeIndex).getOfName();
	}

	/**
	 *  営業所住所のツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getOfAddressTpTitle() {
		return this.officeItems.get(this.officeIndex).getOfAddress();
	}


	/**
	 * @return
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

        //レイアウト情報設定
        this.setInfoForLayout();

		return null;
	}

	/**
	 * 画像表示可否
	 */
	public boolean getcoLogoImageDisp(){
		return (this.coLogoImageFileName != null);
	}

	/**
	 * 画像のソース
	 */
	public String getcoLogoImageSrc() throws IOException{

		//画像の存在チェック
		if(!GrFile.isExistFile(
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
				File.separator +
				HmConst.COMPANY_FOLDER_NAME +
				File.separator +
				this.hansokuUserDto.getCompanyCd() +
				File.separator +
				HmConst.COMPANY_LOGO_FOLDER_NAME +
				(this.uplImageFileFlg ? (File.separator + HmConst.TEMP_FOLDER_NAME) : "") +
				File.separator +
				this.coLogoImageFileName)){
			return "";
		}

		//ダウンロードパスを設定
		String coLogoImageFilePath =
			HmConst.COMPANY_FOLDER_NAME +
			"/" +
			this.hansokuUserDto.getCompanyCd() +
			"/" +
			HmConst.COMPANY_LOGO_FOLDER_NAME +
			(this.uplImageFileFlg ? ("/" + HmConst.TEMP_FOLDER_NAME) : "");

		return  "hmma02099.html?printType=" + HmConst.PRINT_TYPE_BINARY + "&dataPath=" + coLogoImageFilePath + "/" + this.coLogoImageFileName + "&newwindow=true";
	}

	/**
	 * 店舗ロゴアップロード処理
	 * @throws IOException
	 */
	public Class<?> doCoLogoImageUpLoad() throws Exception {
		if(this.coLogoImageFile != null){
			this.uplImageFileFlg =
				this.hmma00221Logic.uplCoLogoImageFile(
						this.coLogoImageFile,
						this.hansokuUserDto.getCompanyCd(),
						this.coLogoImageRate);
			this.coLogoImageFileName = GrFile.getFileName(this.coLogoImageFile.getName());
			this.delImageFileFlg = false;
		}

		return null;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 編集／確認ボタンのオンクリックイベント
	 * @return
	 */
	public String getdoHmma00224IfLinkOnclick() {

		return 	"linkSubmit('includeChildBody:hmma00221Form:officeItems:" + this.officeIndex + ":doHmma00224If');";

	}

	/**
	 * 編集／確認ボタンのオンクリックイベント
	 * @return
	 */
	public String getdoDeleteOfficeLinkOnclick() {

		return 	"linkSubmit('includeChildBody:hmma00221Form:officeItems:" + this.officeIndex + ":doDeleteOffice');";

	}

	/**
	 * 会社ロゴ削除処理
	 * @throws IOException
	 */
	public Class<?> doCoLogoImageDelete() throws Exception {
		if(this.coLogoImageFileName != null){
			this.uplImageFileFlg = false;
			this.coLogoImageFileName = null;
			this.delImageFileFlg = true;
		}

		return null;
	}

//	/* Add start n.shinki 日本ビューティ対応 */
//	/**
//	 * 日本ビューティ協会か
//	 * @return
//	 */
//	public boolean isJapanBeauty() {
//
//		try {
//			if( this.hmProp.rPropStr(HmConst.JAPAN_BEAUTY_COMPANYCD).equals(this.companyCd.toString()) ) {
//				return true;
//			}
//		} catch (IOException e) {
//			return false;
//		}
//		return false;
//	}
//	/* Add end n.shinki 日本ビューティ対応 */
//
}
