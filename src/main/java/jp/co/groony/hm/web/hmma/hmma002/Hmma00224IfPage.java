/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma002;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.framework.container.annotation.tiger.Binding;
import org.seasar.framework.container.annotation.tiger.BindingType;
import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Email;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;
import org.seasar.teeda.extension.annotation.validator.Url;
import org.seasar.teeda.extension.util.UploadedFile;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.EcSiteLayoutDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KounyuServiceDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 店舗・営業所の編集ウインドウ（インライン）
 *
 * @author h.ikemoto
 *
 */
public class Hmma00224IfPage extends Hmma002Page {

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 社名
	 */
	@PageScope
	@Required(target="doUpdate")
	@Length(maximum=200, target="doUpdate")
	@RegularExpression( messageId="Eapp0022",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doUpdate")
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
	@Required(target="doUpdate")
	public String ofBusType;

	/**
	 * フリガナ
	 */
	@PageScope
	@Required(target="doUpdate")
	@Length(maximum=200, target="doUpdate")
	@RegularExpression( messageId="Eapp0014",pattern = "^[ァ-ヶー 　０-９]*$", target="doUpdate")
	public String ofKname;

	/**
	 * 表示順
	 */
	@PageScope
	@LongRange(minimum = 0, maximum = 999, target="doUpdate")
	public Integer ofSortNo;

	/**
	 * メールアドレス
	 */
	@PageScope
	@Required(target="doUpdate")
	@Email(target="doUpdate", pattern=HmConst.EMAIL_VALIDATOR_PATTERN)
	@Length(maximum=100, target="doUpdate")
	public String ofMail;

	/**
	 * 郵便番号
	 */
	@PageScope
	@Length(maximum=30, target="doUpdate")
	@RegularExpression(messageId="Eapp0020",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU , target="doUpdate")
	public String ofPostNo1;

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
	@Length(maximum=50, target="doUpdate")
	@RegularExpression( messageId="Eapp0010",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doUpdate")
	public String ofAddress1;

	/**
	 * 住所２
	 */
	@PageScope
	@Length(maximum=50, target="doUpdate")
	@RegularExpression( messageId="Eapp0010",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doUpdate")
	public String ofAddress2;

	/**
	 * 住所３
	 */
	@PageScope
	@Length(maximum=50, target="doUpdate")
	@RegularExpression( messageId="Eapp0010",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doUpdate")
	public String ofAddress3;

	/**
	 * 電話番号
	 */
	@PageScope
	@Length(maximum=30, target="doUpdate")
	@RegularExpression(messageId="Eapp0007",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU , target="doUpdate")
	public String ofTel1;

	/**
	 * FAX番号
	 */
	@PageScope
	@Length(maximum=30, target="doUpdate")
	@RegularExpression(messageId="Eapp0038",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU , target="doUpdate")
	public String ofFax1;

	/**
	 * 備考
	 */
	@PageScope
	@Length(maximum=2000, target="doUpdate")
	public String ofBikou;

	/**
	 * 店舗サイトURL
	 */
	@PageScope
	@Url
	@Length(maximum=100, target="doUpdate")
	public String ofSiteUrl;

	/**
	 * Live Member URL
	 */
	@PageScope
	public String liveMemberUrl;

	/**

	 * ECサイト店舗
	 */
	@PageScope
	public boolean ecSiteTenpoFlg;

	/**
	 * ECサイトURL
	 */
	@PageScope
	public String ecSiteUrl;

	/**
	 * 一見様
	 */
	@PageScope
	public boolean ecpNotRegularCustomer;

	/**
	 * 販売事業者（ECサイト）
	 */
	@PageScope
	@Length(maximum=500, target="doUpdate")
	public String ecpBusinessPerson;
	/**
	 * 販売責任者（ECサイト）
	 */
	@PageScope
	@Length(maximum=500, target="doUpdate")
	public String ecpPersonInCharge;
	/**
	 * お問合せ先（ECサイト）
	 */
	@PageScope
	@Length(maximum=500, target="doUpdate")
	public String ecpContactInformation;
	/**
	 * お支払い方法（ECサイト）
	 */
	@PageScope
	@Length(maximum=500, target="doUpdate")
	public String ecpPaymentMethod;
	/**
	 * 料金説明（ECサイト）
	 */
	@PageScope
	@Length(maximum=500, target="doUpdate")
	public String ecpPrice;
	/**
	 * 返品・キャンセル（ECサイト）
	 */
	@PageScope
	@Length(maximum=500, target="doUpdate")
	public String ecpReturnedGoods;
	/**
	 * 引渡し時期（ECサイト）
	 */
	@PageScope
	@Length(maximum=500, target="doUpdate")
	public String ecpDeliveryTime;
	/**
	 * お支払時期（ECサイト）
	 */
	@PageScope
	@Length(maximum=500, target="doUpdate")
	public String ecpPaymentTime;
	/**
	 * 申込有効期限（ECサイト）
	 */
	@PageScope
	@Length(maximum=500, target="doUpdate")
	public String ecpValidityTime;
	/**
	 * プライバシーポリシー（ECサイト）
	 */
	@PageScope
	@Length(maximum=5000, target="doUpdate")
	public String ecpPrivacyPolicy;

	/**
	 * ユーザ新規登録有効
	 */
	@PageScope
	public boolean ecpUserRegAbleFlg;

	/**
	 * レイアウト番号
	 */
	@PageScope
	public Integer ecpLayoutNo;

	/**
	 * レイアウトスタイルシートファイル名
	 */
	@PageScope
	public String ecpLayoutCssFile;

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
	 * ECサイトデザインレイアウト
	 */
	@PageScope
	public List<EcSiteLayoutDto> ecSiteLayoutDtoItems;
	@PageScope
	public int ecSiteLayoutDtoIndex;

	/**
	 * レイアウトの選択
	 */
	@PageScope
	public boolean layoutSelectFlg;

	/**
	 * レイアウトタイトル
	 */
	@PageScope
	public String layoutTitle;

	/**
	 * レイアウトcss（ECサイト）
	 */
	@PageScope
	@Binding(bindingType=BindingType.MAY)
	public UploadedFile ecSiteLayoutCssFile;

	/**
	 * デザインタブのデフォルト表示
	 */
	@PageScope
	public boolean ecDesignTabDisp;

	/**
	 * cssアップロードファイル名
	 * レイアウト番号、cssファイル名
	 */
	@PageScope
	public HashMap<Integer,String> ecCssFileMap;

	/**
	 * 店舗ロゴファイル名
	 */
	@SubapplicationScope
	public String officeLogoImageFileName;

	/**
	 * 店舗ロゴ 元ファイル名
	 */
	@SubapplicationScope
	public String orgOfficeImageFileName;

	/**
	 * 店舗ロゴ アップロードフラグ
	 */
	@SubapplicationScope
	public boolean uplOfficeImageFileFlg;

	/**
	 * 店舗ロゴ 削除フラグ
	 */
	@SubapplicationScope
	public boolean delOfficeImageFileFlg;

	/**
	 * 店舗バナーファイル名
	 */
	@SubapplicationScope
	public String officeBannerFileName;

	/**
	 * 店舗バナー 元ファイル名
	 */
	@SubapplicationScope
	public String orgOfficeBannerFileName;

	/**
	 * 店舗バナー アップロードフラグ
	 */
	@SubapplicationScope
	public boolean uplOfficeBannerFileFlg;

	/**
	 * 残り在庫表示数（ECサイト）
	 */
	@PageScope
	@LongRange(minimum = 0, maximum = 999999999, target="doUpdate")
	public Integer ecpStockDisplayLimit;

	/**
	 * 店舗名略称
	 */
	@PageScope
	@Length(maximum=30, target="doUpdate")
	@RegularExpression( messageId="Eapp0045",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doUpdate")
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
	@RegularExpression(messageId="Eapp1020",pattern = HmConst.PATTERN_HNKAKU_SUJI , target="doUpdate")
	public Integer outputOfficeCd;
	/* Add end n.shinki 日本ビューティ対応 */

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
	 * 店舗DTO
	 */
	@PageScope
	public OfficeDto officeDto;

	/**
	 * 選択したタブのindex
	 */
	@PageScope
	public Integer selectedTabIndex;

	/**
	 * 店舗ロゴファイル
	 */
	@PageScope
	public UploadedFile officeLogoImageFile;

	/**
	 * 店舗ロゴファイルの伸縮率
	 */
	@PageScope
	@LongRange(minimum = 10, maximum = 300, target="doUpdate, doOfficeLogoImageUpLoad")
	public Integer officeLogoImageRate;

	/**
	 * 店舗バナーファイル
	 */
	@PageScope
	public UploadedFile officeBannerFile;

	/**
	 * 利用会社DTO
	 */
	public KounyuServiceDto kounyuServiceDto;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 会員ページ予約受付フラグ
	 */
	@PageScope
	public Boolean reservationFlag;

	/**
	 * ECサイトの契約有無
	 */
	@PageScope
	public boolean ecSiteAble;


	/**
	 * 共通ヘッダフリースペース
	 */
	@SubapplicationScope
	@Length(maximum=5000, target="doUpdate")
	public String ecpCommonHeaderFreeSpace;

	/**
	 * 共通フッタフリースペース
	 */
	@SubapplicationScope
	@Length(maximum=5000, target="doUpdate")
	public String ecpCommonFooterFreeSpace;

	/**
	 * 共通サイドフリースペース
	 */
	@SubapplicationScope
	@Length(maximum=5000, target="doUpdate")
	public String ecpCommonSidebarFreeSpace;

	/**
	 * トップヘッダフリースペース
	 */
	@SubapplicationScope
	@Length(maximum=5000, target="doUpdate")
	public String ecpTopHeaderFreeSpace;

	/**
	 * トップフッタフリーペース
	 */
	@SubapplicationScope
	@Length(maximum=5000, target="doUpdate")
	public String ecpTopFooterFreeSpace;

	/**
	 * 商品フッタフリーペース
	 */
	@SubapplicationScope
	@Length(maximum=5000, target="doUpdate")
	public String gdsFooterFreeSpace;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00224IfLogic hmma00224IfLogic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 * @throws IOException
	 */
	public Class<?> initialize() throws IOException {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		this.ofBusTypeItems = this.hmCommonLogic.getFormList( null, "0000000066" );

		//都道府県リストの設定
		this.ofAddCdItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_AREA_CD);

		//画面へ表示
		this.officeDto = this.officeItems.get(officeIndex);

		//社名
		this.ofName = this.officeDto.getOfName();
		//業種名
		this.ofBusType = this.officeDto.getOfBusType();
		//フリガナ
		this.ofKname = this.officeDto.getOfKname();
		//表示順
		this.ofSortNo = this.officeDto.getOfSortNo();
		//メールアドレス
		this.ofMail = this.officeDto.getOfMail();
		//郵便番号１
		this.ofPostNo1 = this.officeDto.getOfPostNo1();
		//都道府県コード
		this.ofAddCd = this.officeDto.getOfAddCd();
		//住所１
		this.ofAddress1 = this.officeDto.getOfAddress1();
		//住所２
		this.ofAddress2 = this.officeDto.getOfAddress2();
		//住所３
		this.ofAddress3 = this.officeDto.getOfAddress3();
		//電話番号１
		this.ofTel1 = this.officeDto.getOfTel1();
		//FAX番号１
		this.ofFax1 = this.officeDto.getOfFax1();
		//備考
		this.ofBikou = this.officeDto.getOfBikou();

		//店舗サイトURL
		this.ofSiteUrl = this.officeDto.getOfSiteUrl();
		//店舗名略称
		this.ofNameShort = this.officeDto.getOfNameShort();

		//LiveMembers商品価格表示区分
		this.lmGoodsDispTaxKbn = this.officeDto.getLmGoodsDispTaxKbn();

		/* Add start n.shinki 日本ビューティ対応 */
		//出力用店舗コード
		this.outputOfficeCd = this.officeDto.getOutputOfficeCd();
		/* Add end n.shinki 日本ビューティ対応 */

		// 会員ページ予約受付フラグ と Live Member URL 設定
		if(0 >= this.hmma00224IfLogic.getCountByKaiinPageReservationFlag(this.hansokuUserDto.getCompanyCd(), this.officeDto.getOfficeCd())) {
			this.reservationFlag = false;
			// Live Member URL
			this.liveMemberUrl = "";
		} else {
			this.reservationFlag = true;
			try {
				// Live Member URL
				this.liveMemberUrl = this.hmProp.rPropStr(HmConst.HM_LOGIN_ROOT_PROPKEY) + "llogin/" + this.hansokuUserDto.getCompanyCd().toString() + "/" + this.officeDto.getOfficeCd().toString() + "/";
			} catch (Exception e) {
				// データベースに登録されていない場合は例外が発生する。
				this.liveMemberUrl = "";
			}
		}

		//実店舗 or ECサイト
		if (officeDto.isOfUseEcSite()) {
			ecSiteTenpoFlg = true;
		} else {
			ecSiteTenpoFlg = false;
		}

		//ECサイトURL
		try {
			ecSiteUrl = this.hmProp.rPropStr(HmConst.HM_LOGIN_ROOT_PROPKEY) + "eclogin/" + this.hansokuUserDto.getCompanyCd().toString() + "/" + this.officeDto.getOfficeCd().toString() + "/";
		} catch (Exception e) {
			ecSiteUrl = "";
		}
		//ECサイトの契約有無
		ecSiteAble = hmma00224IfLogic.isEcSiteAble(this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_EC);

		//登録からの遷移ならば完了メッセージを表示
		if ("/view/hmma/hmma002/hmma00222If.html".equals(this.previousViewId)) {
			FacesMessageUtil.addInfoMessage("Iapp1028");
			FacesMessageUtil.addInfoMessage("Iapp1026");
		}

		if (tempFolder == null) {
			tempFolder = createTempDirName();
		}
		//ECサイト用属性データを取得し、ページクラスに設定
		if (ecSiteAble) {
			this.hmma00224IfLogic.setPageEcProperty(this, this.officeDto);

			//ECサイトデザインレイアウト
			this.ecSiteLayoutDtoItems = this.hmma00224IfLogic.getEcSiteLayoutDtoList(this.hansokuUserDto.getCompanyCd(), this.officeDto.getOfficeCd());
			this.ecCssFileMap = new HashMap<Integer,String>();
		}


		// 店舗ロゴ
		this.orgOfficeImageFileName = this.officeLogoImageFileName = this.officeDto.getOfficeLogoImage();
		this.uplOfficeImageFileFlg = false;
		this.delOfficeImageFileFlg = false;

		// 店舗バナー
		this.orgOfficeBannerFileName = this.officeBannerFileName = this.officeDto.getOfficeBanner();
		this.uplOfficeBannerFileFlg = false;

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

		if (ecSiteAble) {
    		//レイアウトの選択
    		if (this.ecpLayoutNo != null) {
    			for (EcSiteLayoutDto ecSiteLayoutDto : this.ecSiteLayoutDtoItems) {
    				if (ecpLayoutNo.equals(ecSiteLayoutDto.getLayoutNo())) {
    					ecSiteLayoutDto.setLayoutSelectFlg(true);
    				} else {
    					ecSiteLayoutDto.setLayoutSelectFlg(false);
    				}
    			}
    		} else {
    			this.ecSiteLayoutDtoItems.get(0).setLayoutSelectFlg(true);
    		}
		}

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
	 * 店舗の更新
	 * @throws IOException
	 */
	public Class<?> doUpdate() throws IOException {

		//ECサイトロゴファイルが登録されていない場合はエラー
		if (this.ecSiteAble && this.ecSiteTenpoFlg && !isUpedEcpLogoFile()) {
    		//画面表示で「画像」タブを表示
    		this.ecImgTabDisp = true;
			throw new SRuntimeException("Wapp1023");
		}

    	//社名
    	this.officeDto.setOfName(this.ofName);
    	//業種名
    	this.officeDto.setOfBusType(this.ofBusType);
    	//店舗名略称
    	this.officeDto.setOfNameShort(this.ofNameShort);
    	//フリガナ
    	this.officeDto.setOfKname(this.ofKname);
    	//表示順
    	this.officeDto.setOfSortNo(this.ofSortNo);
    	//メールアドレス
    	this.officeDto.setOfMail(this.ofMail);
    	//郵便番号１
    	this.officeDto.setOfPostNo1(this.ofPostNo1);
    	//都道府県コード
    	this.officeDto.setOfAddCd(this.ofAddCd);
    	//住所１
    	this.officeDto.setOfAddress1(this.ofAddress1);
    	//住所２
    	this.officeDto.setOfAddress2(this.ofAddress2);
    	//住所３
    	this.officeDto.setOfAddress3(this.ofAddress3);
    	//住所
    	String addStr = "";
    	if (!GrStr.isBlank(officeDto.getOfAddCd())) {
    		addStr += this.hmCommonLogic.	getItemName(HmConst.HCD_AREA_CD, officeDto.getOfAddCd());
    	}
    	if (!GrStr.isBlank(officeDto.getOfAddress1())) {
    		addStr += officeDto.getOfAddress1();
    	}
    	if (!GrStr.isBlank(officeDto.getOfAddress2())) {
    		addStr += "　" + officeDto.getOfAddress2();
    	}
    	if (!GrStr.isBlank(officeDto.getOfAddress3())) {
    		addStr += "　" + officeDto.getOfAddress3();
    	}
    	this.officeDto.setOfAddress(addStr);
    	//先頭20文字
    	if (!GrStr.isBlank(addStr)) {
    		this.officeDto.setOfAddressShort(GrStr.headStrings(addStr, 20));
    	}
    	//電話番号１
    	this.officeDto.setOfTel1(this.ofTel1);
    	String telStr = "";
    	if (!GrStr.isBlank(officeDto.getOfTel1())) {
    		telStr += officeDto.getOfTel1();
    	}
    	if (!GrStr.isBlank(officeDto.getOfTel2())) {
    		telStr += "-" + officeDto.getOfTel2();
    	}
    	if (!GrStr.isBlank(officeDto.getOfTel3())) {
    		telStr += "-" + officeDto.getOfTel3();
    	}
    	this.officeDto.setOfTel(telStr);
    	//FAX番号１
    	this.officeDto.setOfFax1(this.ofFax1);
    	//備考
    	this.officeDto.setOfBikou(this.ofBikou);
    	//店舗サイトURL
    	this.officeDto.setOfSiteUrl(this.ofSiteUrl);
    	//LiveMembers商品価格表示区分
    	this.officeDto.setLmGoodsDispTaxKbn(this.lmGoodsDispTaxKbn);

    	/* Add start n.shinki 日本ビューティ対応 */
    	//出力用店舗コード
    	this.officeDto.setOutputOfficeCd(this.outputOfficeCd);
    	/* Add end n.shinki 日本ビューティ対応 */

    	//更新者
    	this.officeDto.setUpdUser(this.getHansokuUserDto().getHaUserId());

    	this.officeDto.setUpdFlg(true);

    	//実店舗
    	if (!this.ecSiteTenpoFlg) {

        	//POS端末
        	this.officeDto.setOfUsePosTerm(true);
        	//ECサイト
        	this.officeDto.setOfUseEcSite(false);
    	} else {

        	//POS端末
        	this.officeDto.setOfUsePosTerm(false);
        	//ECサイト
        	this.officeDto.setOfUseEcSite(true);
    	}

		//店舗ロゴ
		officeDto.setOfficeLogoImage(this.officeLogoImageFileName);

		//店舗バナー
		officeDto.setOfficeBanner(this.officeBannerFileName);

		//店舗の更新
		this.hmma00224IfLogic.updOffice(this);

		if (ecSiteAble) {

        	//ECサイト用属性データの更新
        	this.hmma00224IfLogic.updEcProperty(this, this.officeDto);

        	//アップロードしたcssを保存
        	this.hmma00224IfLogic.updEcSiteLayoutUserCss(this, this.officeDto);

        	//テンポラリフォルダ削除
        	if (!GrStr.isBlank(this.tempFolder)) {

        		String srcPath =
        			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
        			HmConst.EC_SITE_DIR + File.separator +
        			"temp" + File.separator + this.tempFolder;
        		GrFile.del(srcPath);
        	}

        	//ECサイト用属性データを取得し、ページクラスに設定
        	this.hmma00224IfLogic.setPageEcProperty(this, this.officeDto);
        	this.ecSiteLayoutDtoItems = null;
			this.ecSiteLayoutDtoItems = this.hmma00224IfLogic.getEcSiteLayoutDtoList(this.hansokuUserDto.getCompanyCd(), this.officeDto.getOfficeCd());
			this.ecCssFileMap = null;
			this.ecCssFileMap = new HashMap<Integer,String>();
		}

		//営業所リストに設定
		this.officeItems.set(officeIndex, this.officeDto);

		FacesMessageUtil.addInfoMessage("Iapp1028");

		return null;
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
	 * ECサイトcssのアップロード
	 *
	 */
	public Class<?> doCssFileUpLoad() throws IOException, InterruptedException {

		if (tempFolder == null) {
			tempFolder = createTempDirName();
		}
		//ファイルアップロード
		if(null != this.ecSiteLayoutDtoItems.get(this.ecSiteLayoutDtoIndex).getEcSiteLayoutCssFile()){

			String fname = GrFile.getFileName(this.ecSiteLayoutDtoItems.get(this.ecSiteLayoutDtoIndex).getEcSiteLayoutCssFile().getName());

			if(GrFile.invalidName(fname)){

        		//画面表示で「デザイン」タブを表示
        		this.ecDesignTabDisp = true;

	    		Object[] args = { fname };
	    		throw new SRuntimeException("Wapp0003", args);
			}

    		// 拡張子取得
    		String extention = GrFile.getExtention(fname);

    		if( !extention.matches( "[cC][sS][sS]" ) ) {

        		//画面表示で「デザイン」タブを表示
        		this.ecDesignTabDisp = true;

    			Object object = new Object();
    			ArrayList<Object> arrayList = new ArrayList<Object>();
    			object = fname;
    			arrayList.add(object);
				throw new SRuntimeException("Wapp0022", arrayList.toArray());
    		}

			String realPath = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY);

			String wFilePath =
				realPath + File.separator +
				HmConst.EC_SITE_DIR + File.separator +
				"temp" + File.separator + tempFolder + File.separator +
				"ec_site_layout" + File.separator + this.ecSiteLayoutDtoItems.get(this.ecSiteLayoutDtoIndex).getLayoutNo();

			//アップロード済みファイルの削除
    		GrFile.del(wFilePath);
    		GrFile.makeDirectory(wFilePath);

			wFilePath = wFilePath + File.separator + fname;

			//アップロード
			this.hmCommonLogic.uploadFile(this.ecSiteLayoutDtoItems.get(this.ecSiteLayoutDtoIndex).getEcSiteLayoutCssFile(), wFilePath);

			//レイアウト番号とアップロードファイル名を保持
			this.ecCssFileMap.put(this.ecSiteLayoutDtoItems.get(this.ecSiteLayoutDtoIndex).getLayoutNo(), fname);

		}

		//画面表示で「デザイン」タブを表示
		this.ecDesignTabDisp = true;

		return null;
	}

	/**
	 * ECサイトcss初期化
	 *
	 */
	public Class<?> doInitCssFile() throws IOException, InterruptedException {

		this.ecSiteLayoutDtoItems.get(this.ecSiteLayoutDtoIndex).setLayoutCssFileTenpo(null);

		//レイアウト番号とアップロードファイル名をクリア
		this.ecCssFileMap.put(this.ecSiteLayoutDtoItems.get(this.ecSiteLayoutDtoIndex).getLayoutNo(), null);

		//画面表示で「デザイン」タブを表示
		this.ecDesignTabDisp = true;

		return null;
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
	public Class<Hmma00221Page> doBackPage() {

		return Hmma00221Page.class;
	}

	/**
	 *
	 */
	public String getGoLiveMemberTopHref() {
		return liveMemberUrl;
	}

	/**
	 * ecサイトのurl
	 * @return
	 */
	public String getGoEcSiteTopHref() {
		return ecSiteUrl;
	}


	/**
	 * 画像表示可否
	 */
	public boolean getOfficeLogoImageDisp(){
		return (this.officeLogoImageFileName != null);
	}

	/**
	 * 画像のソース
	 */
	public String getOfficeLogoImageSrc() throws IOException{

		//画像の存在チェック
		if(!GrFile.isExistFile(
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.COMPANY_FOLDER_NAME +
				File.separator +
				this.hansokuUserDto.getCompanyCd() +
				File.separator +
				HmConst.OFFICE_FOLDER_NAME +
				File.separator +
				this.officeDto.getOfficeCd() +
				File.separator +
				HmConst.OFFICE_LOGO_FOLDER_NAME +
				(this.uplOfficeImageFileFlg ? (File.separator + HmConst.TEMP_FOLDER_NAME) : "") +
				File.separator +
				this.officeLogoImageFileName)){
			return "";
		}

		//ダウンロードパスを設定
		String officeLogoImageFilePath =
			HmConst.COMPANY_FOLDER_NAME +
			"/" +
			this.hansokuUserDto.getCompanyCd() +
			"/" +
			HmConst.OFFICE_FOLDER_NAME +
			"/" +
			this.officeDto.getOfficeCd() +
			"/" +
			HmConst.OFFICE_LOGO_FOLDER_NAME +
			(this.uplOfficeImageFileFlg ? ("/" + HmConst.TEMP_FOLDER_NAME) : "");

		return  "hmma02099.html?printType=" + HmConst.PRINT_TYPE_BINARY + "&dataPath=" + officeLogoImageFilePath + "/" + this.officeLogoImageFileName + "&newwindow=true";
	}

	/**
	 * 店舗ロゴアップロード処理
	 * @throws IOException
	 */
	public Class<?> doOfficeLogoImageUpLoad() throws Exception {
		if(this.officeLogoImageFile != null){
			this.uplOfficeImageFileFlg =
				this.hmma00224IfLogic.uplOfficeLogoImageFile(
						this.officeLogoImageFile,
						this.hansokuUserDto.getCompanyCd(),
						this.officeDto.getOfficeCd(),
						this.officeLogoImageRate);
			this.officeLogoImageFileName = GrFile.getFileName(this.officeLogoImageFile.getName());
			this.delOfficeImageFileFlg = false;
		}

		return null;
	}

	/**
	 * 店舗バナー削除処理
	 * @throws IOException
	 */
	public Class<?> doOfficeLogoImageDelete() throws Exception {
		if(this.officeLogoImageFileName != null){
			this.uplOfficeImageFileFlg = false;
			this.officeLogoImageFileName = null;
			this.delOfficeImageFileFlg = true;
		}

		return null;
	}

	/**
	 * 店舗バナー画像表示可否
	 */
	public boolean getOfficeBannerDisp(){
		return (this.officeBannerFileName != null);
	}

	/**
	 * 店舗バナー画像のソース
	 */
	public String getOfficeBannerSrc() throws IOException{

		//画像の存在チェック
		if(!GrFile.isExistFile(
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.COMPANY_FOLDER_NAME +
				File.separator +
				this.hansokuUserDto.getCompanyCd() +
				File.separator +
				HmConst.OFFICE_FOLDER_NAME +
				File.separator +
				this.officeDto.getOfficeCd() +
				File.separator +
				HmConst.OFFICE_BANNER_FOLDER_NAME +
				(this.uplOfficeBannerFileFlg ? (File.separator + HmConst.TEMP_FOLDER_NAME) : "") +
				File.separator +
				this.officeBannerFileName)){
			return "";
		}

		//ダウンロードパスを設定
		String officeLogoImageFilePath =
			HmConst.COMPANY_FOLDER_NAME +
			"/" +
			this.hansokuUserDto.getCompanyCd() +
			"/" +
			HmConst.OFFICE_FOLDER_NAME +
			"/" +
			this.officeDto.getOfficeCd() +
			"/" +
			HmConst.OFFICE_BANNER_FOLDER_NAME +
			(this.uplOfficeBannerFileFlg ? ("/" + HmConst.TEMP_FOLDER_NAME) : "");

		return  "hmma02099.html?printType=" + HmConst.PRINT_TYPE_BINARY + "&dataPath=" + officeLogoImageFilePath + "/" + this.officeBannerFileName + "&newwindow=true";
	}

	/**
	 * 店舗バナーアップロード処理
	 * @throws IOException
	 */
	public Class<?> doOfficeBannerUpLoad() throws Exception {
		if(this.officeBannerFile != null){
			this.uplOfficeBannerFileFlg =
				this.hmma00224IfLogic.uplOfficeBannerImageFile(
						this.officeBannerFile,
						this.hansokuUserDto.getCompanyCd(),
						this.officeDto.getOfficeCd());
			this.officeBannerFileName = GrFile.getFileName(this.officeBannerFile.getName());
		}

		return null;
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

	/**
	 * レイアウトサムネイル画像
	 *
	 * @return
	 */
	public String getLayoutThumbnailFilePathSrc() {

		return "../../../img/hmma002/ec_site_layout_thumbnail/" + this.ecSiteLayoutDtoItems.get(this.ecSiteLayoutDtoIndex).getLayoutThumbnailFile();
	}

	/**
	 * ECサイトプレビュー
	 * @return
	 * @throws IOException
	 */
	public String getgoPreviewSiteOnclick() throws IOException {

    	//プレビューレイアウト番号
    	Integer previewLayoutNo = this.ecSiteLayoutDtoItems.get(this.ecSiteLayoutDtoIndex).getLayoutNo();

    	//プレビューレイアウトcssテンポラリフォルダ
    	String previewLayoutTmpDir = null;

    	//プレビューレイアウトcssファイル
    	String previewLayoutCssFile = null;

    	//ユーザcssフラグ
    	boolean previewLayoutUserCssFlg = false;

    	//未登録のcssアップロード有り
    	if (ecCssFileMap.get(previewLayoutNo) != null) {
    		previewLayoutTmpDir = this.tempFolder;
    		previewLayoutCssFile = ecCssFileMap.get(previewLayoutNo);
    		previewLayoutUserCssFlg = true;
    	} else {

    		//登録済みのアップロードファイル有り
    		if (!GrStr.isBlank(this.ecSiteLayoutDtoItems.get(this.ecSiteLayoutDtoIndex).getLayoutCssFileTenpo())) {
    			previewLayoutCssFile = this.ecSiteLayoutDtoItems.get(this.ecSiteLayoutDtoIndex).getLayoutCssFileTenpo();
    			previewLayoutUserCssFlg = true;
    		} else {
    			previewLayoutCssFile = this.ecSiteLayoutDtoItems.get(this.ecSiteLayoutDtoIndex).getLayoutCssFileOrg();
    			previewLayoutUserCssFlg = false;
    		}
    	}

    	String url = this.hmProp.rPropStr(HmConst.HM_WEBAPP_ROOT_PROPKEY);
    	url = url.replace("hmma", "hmml");
    	url = url + "view/hmme/hmme001/hmme00101.html?newwindow=true" +
			"&eCompanyCd=" + this.hansokuUserDto.getCompanyCd() +
			"&eOfficeCd=" + this.officeDto.getOfficeCd() +
			"&previewLayoutFlg=" + true +
			"&previewLayoutNo=" + previewLayoutNo +
			"&previewLayoutTmpDir=" + previewLayoutTmpDir +
			"&previewLayoutCssFile=" + previewLayoutCssFile +
			"&previewLayoutUserCssFlg=" + previewLayoutUserCssFlg +
			"&previewImageTmpDir=" + this.tempFolder;

		return "window.open('" + url + "', '');";
	}

	/**
	 * ECサイトcssファイル名
	 * @return
	 * @throws IOException
	 */
	public String getcssFileName() throws IOException {

		//テンポラリにアップロードファイル有り
		String tmpFile = this.ecCssFileMap.get(this.ecSiteLayoutDtoItems.get(this.ecSiteLayoutDtoIndex).getLayoutNo());
		if (!GrStr.isBlank(tmpFile)) {
			return tmpFile;

		} else {

    		//店舗からのアップロードファイル有り
    		if (this.ecSiteLayoutDtoItems.get(this.ecSiteLayoutDtoIndex).getLayoutCssFileTenpo() != null) {
    			return this.ecSiteLayoutDtoItems.get(this.ecSiteLayoutDtoIndex).getLayoutCssFileTenpo();
    		} else {
    			return this.ecSiteLayoutDtoItems.get(this.ecSiteLayoutDtoIndex).getLayoutCssFileOrg();
    		}
		}
	}

	/**
	 * ECサイトcssダウンロード
	 * @return
	 * @throws IOException
	 */
	public String getdoCssDownLoadLinkHref() throws IOException {

		return 	"./hmma00228.html?newwindow=true&companyCd=" + this.hansokuUserDto.getCompanyCd() +
			"&officeCd=" + this.officeDto.getOfficeCd() +
			"&layoutNo=" + this.ecSiteLayoutDtoItems.get(this.ecSiteLayoutDtoIndex).getLayoutNo() +
			"&layoutCssFileTenpo=" + this.ecSiteLayoutDtoItems.get(this.ecSiteLayoutDtoIndex).getLayoutCssFileTenpo() +
			"&layoutCssFileOrg=" + this.ecSiteLayoutDtoItems.get(this.ecSiteLayoutDtoIndex).getLayoutCssFileOrg() +
			"&tmpCssFile=" + this.ecCssFileMap.get(this.ecSiteLayoutDtoItems.get(this.ecSiteLayoutDtoIndex).getLayoutNo()) +
			"&tempFolder=" + tempFolder;

	}

	/**
	 * ECサイトcssアップロード
	 * @return
	 */
	public String getecSiteLayoutCssFileOnchange() {

		return 	"linkSubmit('includeChildBody:hmma00224IfForm:ecSiteLayoutDtoItems:" + this.ecSiteLayoutDtoIndex + ":doCssFileUpLoad');";

	}

	/**
	 * ECサイトcss初期化
	 * @return
	 */
	public String getdoInitCssFileLinkOnclick() {

		return 	"linkSubmit('includeChildBody:hmma00224IfForm:ecSiteLayoutDtoItems:" + this.ecSiteLayoutDtoIndex + ":doInitCssFile');";

	}
	/**
	 * ECサイトレイアウト選択
	 * @return
	 */
	public String getlayoutSelectFlgOnclick() {

		return 	"saveLayoutNo(" + this.ecSiteLayoutDtoItems.get(this.ecSiteLayoutDtoIndex).getLayoutNo().toString() + ", " + this.ecSiteLayoutDtoIndex + ");";

	}
}
