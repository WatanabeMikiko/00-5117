/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma002;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KounyuServiceDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.container.annotation.tiger.Binding;
import org.seasar.framework.container.annotation.tiger.BindingType;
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
import org.seasar.teeda.extension.annotation.validator.Url;
import org.seasar.teeda.extension.util.UploadedFile;

/**
 * 店舗・営業所の登録ウインドウ（インライン）
 *
 * @author h.ikemoto
 *
 */
public class Hmma00222IfPage extends Hmma002Page {

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 社名
	 */
	@PageScope
	@Required(target="doInsert")
	@Length(maximum=200, target="doInsert")
	@RegularExpression( messageId="Eapp0022",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doInsert")
	public String ofName;

	/**
	 * 業種リスト
	 */
	@SubapplicationScope
	public List<FormListDto> ofBusTypeItems;

	/**
	 * 業種
	 */
	@SubapplicationScope
	@Required(target="doInsert")
	public String ofBusType;

	/**
	 * フリガナ
	 */
	@PageScope
	@Required(target="doInsert")
	@Length(maximum=200, target="doInsert")
	@RegularExpression( messageId="Eapp0014",pattern = "^[ァ-ヶー 　０-９]*$", target="doInsert")
	public String ofKname;

	/**
	 * 表示順
	 */
	@PageScope
	@LongRange(minimum = 0, maximum = 999, target="doInsert")
	public Integer ofSortNo;

	/**
	 * メールアドレス
	 */
	@PageScope
	@Required(target="doInsert")
	@Email(target="doInsert", pattern=HmConst.EMAIL_VALIDATOR_PATTERN)
	@Length(maximum=100, target="doInsert")
	public String ofMail;

	/**
	 * 郵便番号
	 */
	@PageScope
	@Length(maximum=30, target="doInsert")
	@RegularExpression(messageId="Eapp0020",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU , target="doInsert")
	public String ofPostNo1;

//	/**
//	 * 郵便番号２
//	 */
//	@PageScope
//	@Length(maximum=4, target="doInsert")
//	@RegularExpression(messageId="Eapp0020",pattern = "[0-9]+" , target="doInsert")
//	public String ofPostNo2;

	/**
	 * 都道府県コード
	 */
	@PageScope
	public String ofAddCd;

	/**
	 * 都道府県リスト
	 */
	@PageScope
	public List<FormListDto>  ofAddCdItems;

	/**
	 * 住所１
	 */
	@PageScope
	@Length(maximum=50, target="doInsert")
	@RegularExpression( messageId="Eapp0010",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doInsert")
	public String ofAddress1;

	/**
	 * 住所２
	 */
	@PageScope
	@Length(maximum=50, target="doInsert")
	@RegularExpression( messageId="Eapp0010",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doInsert")
	public String ofAddress2;

	/**
	 * 住所３
	 */
	@PageScope
	@Length(maximum=50, target="doInsert")
	@RegularExpression( messageId="Eapp0010",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doInsert")
	public String ofAddress3;

	/**
	 * 電話番号
	 */
	@PageScope
	@Length(maximum=30, target="doInsert")
	@RegularExpression(messageId="Eapp0007",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU , target="doInsert")
	public String ofTel1;

//	/**
//	 * 電話番号２
//	 */
//	@PageScope
//	@Length(maximum=4, target="doInsert")
//	@RegularExpression(messageId="Eapp0007",pattern = "[0-9]+" , target="doInsert")
//	public String ofTel2;
//
//	/**
//	 * 電話番号３
//	 */
//	@PageScope
//	@Length(maximum=4, target="doInsert")
//	@RegularExpression(messageId="Eapp0007",pattern = "[0-9]+" , target="doInsert")
//	public String ofTel3;

	/**
	 * FAX番号
	 */
	@PageScope
	@Length(maximum=30, target="doInsert")
	@RegularExpression(messageId="Eapp0038",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU , target="doInsert")
	public String ofFax1;

//	/**
//	 * FAX番号２
//	 */
//	@PageScope
//	@Length(maximum=4, target="doInsert")
//	@RegularExpression(messageId="Eapp0038",pattern = "[0-9]+" , target="doInsert")
//	public String ofFax2;
//
//	/**
//	 * FAX番号３
//	 */
//	@PageScope
//	@Length(maximum=4, target="doInsert")
//	@RegularExpression(messageId="Eapp0038",pattern = "[0-9]+" , target="doInsert")
//	public String ofFax3;

	/**
	 * 備考
	 */
	@PageScope
	@Length(maximum=2000, target="doInsert")
	public String ofBikou;

	/**
	 * 店舗サイトURL
	 */
	@PageScope
	@Url
	@Length(maximum=100, target="doInsert")
	public String ofSiteUrl;

	/**
	 * ECサイト店舗
	 */
	@PageScope
	public boolean ecSiteTenpoFlg;

	/**
	 * 一見様
	 */
	@PageScope
	public boolean ecpNotRegularCustomer;

	/**
	 * 店舗追加メッセージフラグ
	 */
	public boolean addTenpoFlag = false;

	/**
	 * 販売事業者（ECサイト）
	 */
	@PageScope
	@Length(maximum=500, target="doInsert")
	public String ecpBusinessPerson;
	/**
	 * 販売責任者（ECサイト）
	 */
	@PageScope
	@Length(maximum=500, target="doInsert")
	public String ecpPersonInCharge;
	/**
	 * お問合せ先（ECサイト）
	 */
	@PageScope
	@Length(maximum=500, target="doInsert")
	public String ecpContactInformation;
	/**
	 * お支払い方法（ECサイト）
	 */
	@PageScope
	@Length(maximum=500, target="doInsert")
	public String ecpPaymentMethod;
	/**
	 * 料金説明（ECサイト）
	 */
	@PageScope
	@Length(maximum=500, target="doInsert")
	public String ecpPrice;
	/**
	 * 返品・キャンセル（ECサイト）
	 */
	@PageScope
	@Length(maximum=500, target="doInsert")
	public String ecpReturnedGoods;
	/**
	 * 引渡し時期（ECサイト）
	 */
	@PageScope
	@Length(maximum=500, target="doInsert")
	public String ecpDeliveryTime;
	/**
	 * お支払時期（ECサイト）
	 */
	@PageScope
	@Length(maximum=500, target="doInsert")
	public String ecpPaymentTime;
	/**
	 * 申込有効期限（ECサイト）
	 */
	@PageScope
	@Length(maximum=500, target="doInsert")
	public String ecpValidityTime;
	/**
	 * プライバシーポリシー（ECサイト）
	 */
	@PageScope
	@Length(maximum=5000, target="doInsert")
	public String ecpPrivacyPolicy;

	/**
	 * ユーザ新規登録有効
	 */
	@PageScope
	public boolean ecpUserRegAbleFlg;

	/**
	 * ロゴ画像ファイル名（ECサイト）
	 */
	@PageScope
	@Binding(bindingType=BindingType.MAY)
	public UploadedFile ecpLogoFile;
	/**
	 * メイン画像ファイル名（ECサイト）
	 */
	@PageScope
	@Binding(bindingType=BindingType.MAY)
	public UploadedFile ecpMainimgFile;
	/**
	 * 商品ノーイメージ画像ファイル名（ECサイト）
	 */
	@PageScope
	@Binding(bindingType=BindingType.MAY)
	public UploadedFile ecpNoimageFile;
	/**
	 * 商品ノーイメージサムネイル画像ファイル名（ECサイト）
	 */
	@PageScope
	@Binding(bindingType=BindingType.MAY)
	public UploadedFile ecpNoimageSFile;

	/**
	 * ロゴ画像URL（ECサイト）
	 */
	@PageScope
	public String ecpLogoFileImage;
	/**
	 * メイン画像URL（ECサイト）
	 */
	@PageScope
	public String ecpMainimgFileImage;
	/**
	 * 商品ノーイメージ画像URL（ECサイト）
	 */
	@PageScope
	public String ecpNoimageFileImage;
	/**
	 * 商品ノーイメージサムネイル画像URL（ECサイト）
	 */
	@PageScope
	public String ecpNoimageSFileImage;

	/**
	 * 画像のテンポラリフォルダ名（ECサイト）
	 */
	@PageScope
	public String tempFolder;

	/**
	 * 画像タブのデフォルト表示
	 */
	@PageScope
	public boolean ecImgTabDisp;

	/**
	 * 残り在庫表示数（ECサイト）
	 */
	@PageScope
	@LongRange(minimum = 0, maximum = 999999999, target="doInsert")
	public Integer ecpStockDisplayLimit;

	/**
	 * 店舗名略称
	 */
	@PageScope
	@Length(maximum=30, target="doInsert")
	@RegularExpression( messageId="Eapp0045",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doInsert")
	public String ofNameShort;

	/**
	 * LiveMembers商品価格表示区分
	 */
	@PageScope
	public String lmGoodsDispTaxKbn;

	/* Add start n.shinki 日本ビューティ対応 */
	/**
	 * 出力用店舗コード
	 */
	@PageScope
	@RegularExpression(messageId="Eapp1020",pattern = HmConst.PATTERN_HNKAKU_SUJI , target="doInsert")
	public Integer outputOfficeCd;
	/* Add end n.shinki 日本ビューティ対応 */

	/**
	 * 利用会社DTO
	 */
	public KounyuServiceDto kounyuServiceDto;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/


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
	 * 選択したタブのindex
	 */
	@PageScope
	public Integer selectedTabIndex;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * ECサイトの契約有無
	 */
	@PageScope
	public boolean ecSiteAble;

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
	public transient Hmma00222IfLogic hmma00222IfLogic;


/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class initialize() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		this.ofBusTypeItems = this.hmCommonLogic.getFormList( null, "0000000066" );

		//都道府県リストの設定
		this.ofAddCdItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_AREA_CD);

    	//デフォルト実店舗
    	ecSiteTenpoFlg = false;
    	//ECサイトの契約有無
    	ecSiteAble = hmma00222IfLogic.isEcSiteAble(this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_EC);


    	//LiveMembers商品価格表示区分
    	this.lmGoodsDispTaxKbn = "0";

        //他社レセコン連携の有無
        if (!GrStr.isBlank(this.getOutsideRezeptCd())) {
        	this.outsideRezeptLinkFlg = true;
        }


		return null;
	}

	/**
	 * @return
	 */
	public Class prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * 郵便番号から住所を設定
	 */
	public void doSetAddressByZipCode() {

		String[] address = GrStr.getaddressByZipCode(this.ofPostNo1);
		if (address != null) {
    		//都道府県
			this.ofAddCd = this.hmmaCommonLogic.hmCommonLogic.getAreaCode(address[0]);
    		//市・区
    		this.ofAddress1 = address[1] + address[2];
		} else {
			this.ofAddCd = null;
    		this.ofAddress1 = null;
    		if (!GrStr.isBlank(this.ofPostNo1)) {
    			throw new SRuntimeException("Eapp0047");
    		}
		}
	}

	/**
	 * 店舗の登録
	 * @throws InterruptedException
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="officeItems,officeIndex")
	public Class doInsert() throws IOException, InterruptedException {

		//ECサイトロゴファイルが登録されていない場合はエラー
		if (this.ecSiteAble && this.ecSiteTenpoFlg && !isUpedEcpLogoFile()) {
    		//画面表示で「画像」タブを表示
    		this.ecImgTabDisp = true;
			throw new SRuntimeException("Wapp1023");
		}

		//DTOを作成しリストへ追加する
		OfficeDto dto = new OfficeDto();
		//会社コード
		dto.setCompanyCd(this.getHansokuUserDto().getCompanyCd());
    	//社名
    	dto.setOfName(this.ofName);
    	//業種コード
    	dto.setOfBusType(this.ofBusType);
    	//店舗名略称
    	dto.setOfNameShort(this.ofNameShort);
    	//フリガナ
    	dto.setOfKname(this.ofKname);
    	//表示順
    	dto.setOfSortNo(this.ofSortNo);
    	//メールアドレス
    	dto.setOfMail(this.ofMail);
    	//郵便番号１
    	dto.setOfPostNo1(this.ofPostNo1);
//    	//郵便番号２
//    	dto.setOfPostNo2(this.ofPostNo2);
    	//都道府県コード
    	dto.setOfAddCd(this.ofAddCd);
    	//住所１
    	dto.setOfAddress1(this.ofAddress1);
    	//住所２
    	dto.setOfAddress2(this.ofAddress2);
    	//住所３
    	dto.setOfAddress3(this.ofAddress3);
    	//住所
    	String addStr = "";
    	if (!GrStr.isBlank(dto.getOfAddCd())) {
    		addStr += this.hmCommonLogic.getItemName(HmConst.HCD_AREA_CD, dto.getOfAddCd());
    	}
    	if (!GrStr.isBlank(dto.getOfAddress1())) {
    		addStr += dto.getOfAddress1();
    	}
    	if (!GrStr.isBlank(dto.getOfAddress2())) {
    		addStr += "　" + dto.getOfAddress2();
    	}
    	if (!GrStr.isBlank(dto.getOfAddress3())) {
    		addStr += "　" + dto.getOfAddress3();
    	}
    	dto.setOfAddress(addStr);
    	//先頭20文字
    	if (!GrStr.isBlank(addStr)) {
    		dto.setOfAddressShort(GrStr.headStrings(addStr, 20));
    	}
    	//電話番号１
    	dto.setOfTel1(this.ofTel1);
//    	//電話番号２
//    	dto.setOfTel2(this.ofTel2);
//    	//電話番号３
//    	dto.setOfTel3(this.ofTel3);
    	String telStr = "";
    	if (!GrStr.isBlank(dto.getOfTel1())) {
    		telStr += dto.getOfTel1();
    	}
    	if (!GrStr.isBlank(dto.getOfTel2())) {
    		telStr += "-" + dto.getOfTel2();
    	}
    	if (!GrStr.isBlank(dto.getOfTel3())) {
    		telStr += "-" + dto.getOfTel3();
    	}
    	dto.setOfTel(telStr);
    	//FAX番号１
    	dto.setOfFax1(this.ofFax1);
//    	//FAX番号２
//    	dto.setOfFax2(this.ofFax2);
//    	//FAX番号３
//    	dto.setOfFax3(this.ofFax3);
    	//備考
    	dto.setOfBikou(this.ofBikou);
    	//店舗サイトURL
    	dto.setOfSiteUrl(this.ofSiteUrl);
    	//LiveMembers商品価格表示区分
    	dto.setLmGoodsDispTaxKbn(this.lmGoodsDispTaxKbn);

    	/* Add start n.shinki 日本ビューティ対応 */
    	//出力用店舗コード
    	dto.setOutputOfficeCd(this.outputOfficeCd);
    	/* Add end n.shinki 日本ビューティ対応 */

    	dto.setUpdFlg(true);

    	//実店舗
    	if (!this.ecSiteTenpoFlg) {

        	//POS端末
        	dto.setOfUsePosTerm(true);
        	//ECサイト
        	dto.setOfUseEcSite(false);
    	} else {

        	//POS端末
        	dto.setOfUsePosTerm(false);
        	//ECサイト
        	dto.setOfUseEcSite(true);
    	}

    	//店舗の登録
    	this.hmma00222IfLogic.insOffice(this, dto);

    	//ECサイト用属性データの登録
    	if (ecSiteAble) {

    		this.hmma00222IfLogic.insEcProperty(this, dto);

    	}

		officeItems.add(dto);
		officeIndex = officeItems.size()-1;

		//更新画面へ遷移
		return Hmma00224IfPage.class;
	}

	/**
	 * ロゴ画像のアップロード
	 * @return
	 * @throws IOException
	 */
	public Class<?> doEcpLogoFileUpLoad() throws IOException, InterruptedException {

		this.ecpLogoFileImage = this.doImageFileUpLoad(this.ecpLogoFile, 100, HmConst.EC_TEMP_LOGO_DIR);
		return null;
	}

	/**
	 * メイン画像のアップロード
	 * @return
	 * @throws IOException
	 */
	public Class<?> doEcpMainimgFileUpLoad() throws IOException, InterruptedException {

		this.ecpMainimgFileImage = this.doImageFileUpLoad(this.ecpMainimgFile, 500, HmConst.EC_TEMP_MAINIMG_DIR);
		return null;
	}

	/**
	 * 商品ノーイメージ画像のアップロード
	 * @return
	 * @throws IOException
	 */
	public Class<?> doEcpNoimageFileUpLoad() throws IOException, InterruptedException {

		this.ecpNoimageFileImage = this.doImageFileUpLoad(this.ecpNoimageFile, 100, HmConst.EC_TEMP_NOIMAGE_DIR);
		return null;
	}

	/**
	 * 商品ノーイメージ（サムネイル）画像のアップロード
	 * @return
	 * @throws IOException
	 */
	public Class<?> doEcpNoimageSFileUpLoad() throws IOException, InterruptedException {

		this.ecpNoimageSFileImage = this.doImageFileUpLoad(this.ecpNoimageSFile, 100, HmConst.EC_TEMP_NOIMAGE_S_DIR);
		return null;
	}

	/**
	 * EC関連画像のアップロード
	 *
	 * @param imageFile
	 * @param fKBSize 最大サイズ（KB）
	 * @param tempDir 格納テンポラリディレクトリ
	 *
	 * @return 画像のURL
	 * @throws IOException
	 */
	private String doImageFileUpLoad(UploadedFile imageFile, int fKBSize, String tempDir) throws IOException, InterruptedException {

		String fileImageUrl = null;

		if (tempFolder == null) {
			tempFolder = createTempDirName();
		}
		//ファイルアップロード
		if(null != imageFile){

			//画像ファイルの拡張子チェック
			if (!GrFile.isImageFile(imageFile.getName(), false)) {
        		//画面表示で「画像」タブを表示
        		this.ecImgTabDisp = true;

    			Object object = new Object();
    			ArrayList<Object> arrayList = new ArrayList<Object>();
    			object = imageFile.getName();
    			arrayList.add(object);
				throw new SRuntimeException("Wapp0004", arrayList.toArray());
			}
			//画像ファイルのサイズチェック
			if (imageFile.getSize() > fKBSize*1000) {
        		//画面表示で「画像」タブを表示
        		this.ecImgTabDisp = true;

    			Object object = new Object();
    			ArrayList<Object> arrayList = new ArrayList<Object>();
    			object = fKBSize;
    			arrayList.add(object);
				throw new SRuntimeException("Eapp0044", arrayList.toArray());
			}

			String realPath = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY);

			String wFilePath =
				realPath + File.separator +
				HmConst.EC_SITE_DIR + File.separator +
				"temp" + File.separator + tempFolder + File.separator +
				tempDir;

			//アップロード済みファイルの削除
    		GrFile.del(wFilePath);
    		GrFile.makeDirectory(wFilePath);

    		//他画像で同じファイルがアップロードされる可能性があるのでファイル名を変更してアップロード
			wFilePath = wFilePath + File.separator +
				GrStr.getRandomStr() + "." + GrFile.getExtention(imageFile.getName());

			//アップロード
			this.hmCommonLogic.uploadFile(imageFile, wFilePath);

			fileImageUrl = wFilePath.replace(realPath + File.separator, this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY));
			fileImageUrl = fileImageUrl.replace(File.separator, "/");

		}

		//画面表示で「画像」タブを表示
		this.ecImgTabDisp = true;

		return fileImageUrl;
	}

	/**
	 * テンポラリフォルダ名の作成
	 * @return
	 */
	private String createTempDirName() {
		return GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + "_" + GrStr.getRandomStr();
	}

	/**
	 * ロゴ画像の削除
	 * @return
	 * @throws IOException
	 */
	public Class<?> doEcpLogoFileDel() throws IOException {

		this.doImageFileDel(HmConst.EC_TEMP_LOGO_DIR, this.ecpLogoFileImage);
		this.ecpLogoFileImage = null;
		return null;
	}

	/**
	 * メイン画像の削除
	 * @return
	 * @throws IOException
	 */
	public Class<?> doEcpMainimgFileDel() throws IOException {

		this.doImageFileDel(HmConst.EC_TEMP_MAINIMG_DIR, this.ecpMainimgFileImage);
		this.ecpMainimgFileImage = null;

		return null;
	}

	/**
	 * 商品ノーイメージ画像の削除
	 * @return
	 * @throws IOException
	 */
	public Class<?> doEcpNoimageFileDel() throws IOException {

		this.doImageFileDel(HmConst.EC_TEMP_NOIMAGE_DIR, this.ecpNoimageFileImage);
		this.ecpNoimageFileImage = null;

		return null;
	}

	/**
	 * 商品ノーイメージ（サムネイル）画像の削除
	 * @return
	 * @throws IOException
	 */
	public Class<?> doEcpNoimageSFileDel() throws IOException {

		this.doImageFileDel(HmConst.EC_TEMP_NOIMAGE_S_DIR, this.ecpNoimageSFileImage);
		this.ecpNoimageSFileImage = null;

		return null;
	}

	/**
	 * EC関連画像の削除
	 * @throws IOException
	 */
	private void doImageFileDel(String tempDir, String imageUrl) throws IOException {

		String wFilePath =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.EC_SITE_DIR + File.separator +
			"temp" + File.separator + tempFolder + File.separator +
			tempDir + File.separator +
			GrFile.getFnameFromUrl(imageUrl);

		//アップロード済みファイルの削除
		GrFile.del(wFilePath);

		//画面表示で「画像」タブを表示
		this.ecImgTabDisp = true;

	}


	/**
	 * 戻るボタン処理
	 */
	public Class doBackPage() {

		return Hmma00221Page.class;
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
	 * ロゴ画像の有無
	 * @return
	 */
	public boolean isUpedEcpLogoFile(){

		if (GrStr.isBlank(ecpLogoFileImage)) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * ロゴ画像のURL
	 * @return
	 */
	public String getecpLogoFileImageSrc(){

		return ecpLogoFileImage;
	}

	/**
	 * メイン画像の有無
	 * @return
	 */
	public boolean isUpedEcpMainimgFile(){

		if (GrStr.isBlank(ecpMainimgFileImage)) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * メイン画像のURL
	 * @return
	 */
	public String getecpMainimgFileImageSrc(){

		return ecpMainimgFileImage;
	}

	/**
	 * 商品ノーイメージ画像の有無
	 * @return
	 */
	public boolean isUpedEcpNoimageFile(){

		if (GrStr.isBlank(ecpNoimageFileImage)) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * 商品ノーイメージ画像のURL
	 * @return
	 */
	public String getecpNoimageFileImageSrc(){

		return ecpNoimageFileImage;
	}

	/**
	 * 商品ノーイメージ（サムネイル）画像の有無
	 * @return
	 */
	public boolean isUpedEcpNoimageSFile(){

		if (GrStr.isBlank(ecpNoimageSFileImage)) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * 商品ノーイメージ（サムネイル）画像のURL
	 * @return
	 */
	public String getecpNoimageSFileImageSrc(){

		return ecpNoimageSFileImage;
	}

//	/* Add start n.shinki 日本ビューティ対応 */
//	/**
//	 * 日本ビューティ協会か
//	 * @return
//	 */
//	public boolean isJapanBeauty() {
//
//		try {
//			if( this.hmProp.rPropStr(HmConst.JAPAN_BEAUTY_COMPANYCD).equals(this.hansokuUserDto.getCompanyCd().toString()) ) {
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
