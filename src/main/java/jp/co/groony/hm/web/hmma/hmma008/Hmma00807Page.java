/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma008;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletResponse;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.DmSenderDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.web.hmma.HmmaPage;
import jp.co.groony.hm.web.hmma.logic.DMPDFLogic;
import jp.co.groony.util.GrStr;

/**
 * DM裏面のプレビュー
 *
 * @author ikemoto
 *
 */
public class Hmma00807Page extends HmmaPage {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 宛名住所 テキスト開始位置
	 */
	@SubapplicationScope
	public String putAteAddTP;

	/**
	 * 宛名氏名 テキスト開始位置
	 */
	@SubapplicationScope
	public String putAteTP;

	/**
	 * 差出人住所 テキスト開始位置
	 */
	@SubapplicationScope
	public String putSashiAddTP;

	/**
	 * 差出人氏名 テキスト開始位置
	 */
	@SubapplicationScope
	public String putSashiTP;

	/**
	 * 用紙上余白
	 */
	@SubapplicationScope
	public float ueYohaku;

	/**
	 * 用紙下余白
	 */
	@SubapplicationScope
	public float shitaYohaku;

	/**
	 * 用紙左余白
	 */
	@SubapplicationScope
	public float hidariYohaku;

	/**
	 * 用紙右余白
	 */
	@SubapplicationScope
	public float migiYohaku;

	/**
	 * シール横幅
	 */
	@SubapplicationScope
	public float sheYoko;

	/**
	 * シール縦幅
	 */
	@SubapplicationScope
	public float sheTate;
	/**
	 * 宛名シール横間隔
	 */
	@SubapplicationScope
	public float horizonSP;

	/**
	 * 宛名シール上下間隔
	 */
	@SubapplicationScope
	public float verticalSP;

	/**
	 * 印刷の種類①
	 */
	@SubapplicationScope
	public String pRegType1;

	/**
	 * 印刷の種類②
	 */
	@SubapplicationScope
	public String pRegType2;

	/**
	 * ラベルの数
	 */
	@SubapplicationScope
	public String dmLblCount;

	/**
	 * 用紙サイズ（縦）
	 */
	@SubapplicationScope
	public float putFormY;

	/**
	 * 用紙サイズ（横）
	 */
	@SubapplicationScope
	public float putFormX;

	/**
	 * 印刷の向き
	 */
	@SubapplicationScope
	public Boolean putPrintDest;

	/**
	 * テキストの向き
	 */
	@SubapplicationScope
	public Boolean putTextDest;

	/**
	 * 郵便番号枠
	 */
	@SubapplicationScope
	public String putAddWaku;

	/**
	 * 切手スペース
	 */
	@SubapplicationScope
	public Boolean putPostSp;

	/**
	 * 宛先
	 */
	@SubapplicationScope
	public Boolean putAtesaki;

	/**
	 * 差出人
	 */
	@SubapplicationScope
	public Boolean putSashi;

	/**
	 * 後納縦位置
	 */
	@PageScope
	public float putKouY;

	/**
	 * 後納横位置
	 */
	@PageScope
	public float putKouX;

	/**
	 * 郵便番号枠縦位置
	 */
	@PageScope
	public float putAddNoY;

	/**
	 * 郵便番号枠横位置
	 */
	@PageScope
	public float putAddNoX;

	/**
	 * 宛先縦位置
	 */
	@PageScope
	public float putAtesakiY;

	/**
	 * 宛先横位置
	 */
	@PageScope
	public float putAtesakiX;

	/**
	 * 宛先住所縦位置
	 */
	@PageScope
	public float putAtesakiAddY;

	/**
	 * 宛先住所横位置
	 */
	@PageScope
	public float putAtesakiAddX;

	/**
	 * 差出人縦位置
	 */
	@PageScope
	public float putSashiY;

	/**
	 * 差出人縦位置
	 */
	@PageScope
	public float putSashiX;

	/**
	 * 差出人住所縦位置
	 */
	@PageScope
	public float putSashiAddY;

	/**
	 * 差出人住所縦位置
	 */
	@PageScope
	public float putSashiAddX;

	/**
	 * フォント
	 */
	@PageScope
	public String putFont;

	/**
	 * 太字
	 */
	@SubapplicationScope
	public boolean fontStyle;

	/**
	 * 差出人郵便番号フォントサイズ
	 */
	@SubapplicationScope
	public BigDecimal putFontSizeSashiPost;

	/**
	 * 差出人住所フォントサイズ
	 */
	@SubapplicationScope
	public BigDecimal putFontSizeSashiAddress;

	/**
	 * 差出人氏名フォントサイズ
	 */
	@SubapplicationScope
	public BigDecimal putFontSizeSashi;

	/**
	 * 差出人住所改行入力領域
	 */
	@SubapplicationScope
	public String putTextSashiAddress;

	/**
	 * 差出人住所改行入力領域
	 */
	@SubapplicationScope
	public String putTextSashi;

	/**
	 * 後納マーク横幅
	 */
	@PageScope
	public float putKouWidth;
	/**
	 * 後納マーク縦幅
	 */
	@PageScope
	public float putKouHeight;
	/**
	 * 郵便番号枠横幅
	 */
	@PageScope
	public float putPostWidth;
	/**
	 * 郵便番号枠縦幅
	 */
	@PageScope
	public float putPostHeight;

	/**
	 * 宛先横幅
	 */
	@PageScope
	public float putAteWidth;
	/**
	 * 宛先縦幅
	 */
	@PageScope
	public float putAteHeight;
	/**
	 * 宛先住所横幅
	 */
	@PageScope
	public float putAteAddWidth;
	/**
	 * 宛先住所縦幅
	 */
	@PageScope
	public float putAteAddHeight;

	/**
	 * 差出人横幅
	 */
	@PageScope
	public float putSashiWidth;
	/**
	 * 差出人縦幅
	 */
	@PageScope
	public float putSashiHeight;
	/**
	 * 差出人住所横幅
	 */
	@PageScope
	public float putSashiAddWidth;
	/**
	 * 差出人住所縦幅
	 */
	@PageScope
	public float putSashiAddHeight;

	/**
	 * 差出人郵便番号縦位置
	 */
	@PageScope
	public float putSashiAddNoY;
	/**
	 * 差出人郵便番号横位置
	 */
	@PageScope
	public float putSashiAddNoX;
	/**
	 * 差出人郵便番号縦幅
	 */
	@PageScope
	public float putSashiPostHeight;
	/**
	 * 差出人郵便番号横幅
	 */
	@PageScope
	public float putSashiPostWidth;

	/**
	 * すべて印刷フラグ
	 */
	@PageScope
	public boolean allPrint;

	/**
	 * 差出人
	 */
	@SubapplicationScope
	public Integer pDmSender;

	/**
	 * 配信先区分
	 */
	@SubapplicationScope
	public String mgTargetKbn;
	/**
	 * 配信設定（顧客区分）
	 */
	@SubapplicationScope
	public String mgTargetKokbn;
	/**
	 * 配信設定（アドレス）
	 */
	@SubapplicationScope
	public String mgTargetTadd;
	/**
	 * 配信設定（性別）
	 */
	@SubapplicationScope
	public String mgTargetSex;
	/**
	 * 配信設定（エリア）
	 */
	@SubapplicationScope
	public String mgTargetArea;
	/**
	 * 配信設定（職業）
	 */
	@SubapplicationScope
	public String mgTargetJob;
	/**
	 * 配信設定（年代）
	 */
	@SubapplicationScope
	public String mgTargetGene;

	/**
	 * 配信除外顧客リスト（モーダルウインドウにて設定される）
	 */
	@SubapplicationScope
	public List<KokyakuDto> mgExceptKokyakuItems;
	/**
	 * 個別指定顧客リスト（モーダルウインドウにて設定される）
	 */
	@SubapplicationScope
	public List<KokyakuDto> mgIndividualKokyakuItems;

	/**
	 *  サーブレッドコンテキスト
	 */
	private ServletContext sc;

	/**
	 *  表裏判別
	 */
	@SubapplicationScope
	public Integer omoteUra;

	/**
	 *  表裏判別
	 */
	@SubapplicationScope
	public boolean blnOutPut;

	/**
	 * 差出人編集（会社名）
	 */
	@SubapplicationScope
	public String dmsCoName;

	/**
	 * 差出人編集（部署）
	 */
	@SubapplicationScope
	public String dmsBusyo;

	/**
	 * 差出人編集（部課名）
	 */
	@SubapplicationScope
	public String dmsBuka;

	/**
	 * 差出人編集（名前）
	 */
	@SubapplicationScope
	public String dmsName;

	/**
	 * 差出人編集（郵便番号）
	 */
	@SubapplicationScope
	public String dmsPostNo1;

	/**
	 * 差出人編集（都道府県）
	 */
	@SubapplicationScope
	public String dmsAddcd;

	/**
	 * 差出人編集（市・区）
	 */
	@SubapplicationScope
	public String dmsAddress1;

	/**
	 * 差出人編集（番地）
	 */
	@SubapplicationScope
	public String dmsAddress2;

	/**
	 * 差出人編集（アパート・マンション）
	 */
	@SubapplicationScope
	public String dmsAddress3;

	/**
	 * 差出人編集（電話番号）
	 */
	@SubapplicationScope
	public String dmsTel1;

	/**
	 *  PDF生成ロジック
	 */
	public transient DMPDFLogic dmPdfLogic;

	/**
	 * 画面ロジック
	 */
	public transient Hmma00806Logic hmma00806Logic;

	/**
	 * 宛名、差出人ダミーフラグ
	 */
	@PageScope
	public boolean dummyFlag;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 */
	public Class<?> initialize() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

    	this.dmPdfLogic.setSc(this.sc);
    	this.dmPdfLogic.setResponse(this.response);

    	//用紙の属性
    	this.dmPdfLogic.setPutAddNoX(this.putAddNoX);
    	this.dmPdfLogic.setPutAddNoY(this.putAddNoY);
    	this.dmPdfLogic.setPutAddWaku(this.putAddWaku);
    	this.dmPdfLogic.setPutPostCardStr("2");
    	this.dmPdfLogic.setPutAteAddHeight(this.putAteAddHeight);
    	this.dmPdfLogic.setPutAteAddWidth(this.putAteAddWidth);
    	this.dmPdfLogic.setPutAteHeight(this.putAteHeight);
    	this.dmPdfLogic.setPutAtesaki(this.putAtesaki);
    	this.dmPdfLogic.setPutAtesakiAddX(this.putAtesakiAddX);
    	this.dmPdfLogic.setPutAtesakiAddY(this.putAtesakiAddY);
    	this.dmPdfLogic.setPutAtesakiX(this.putAtesakiX);
    	this.dmPdfLogic.setPutAtesakiY(this.putAtesakiY);
    	this.dmPdfLogic.setPutAteWidth(this.putAteWidth);
    	this.dmPdfLogic.setPutFont(this.putFont);
    	this.dmPdfLogic.setPutFormX(this.putFormX);
    	this.dmPdfLogic.setPutFormY(this.putFormY);
    	this.dmPdfLogic.setPutKouHeight(this.putKouHeight);
    	this.dmPdfLogic.setPutKouWidth(this.putKouWidth);
    	this.dmPdfLogic.setPutKouX(this.putKouX);
    	this.dmPdfLogic.setPutKouY(this.putKouY);
    	this.dmPdfLogic.setPutPostHeight(this.putPostHeight);
    	this.dmPdfLogic.setPutPostSp(true);
    	this.dmPdfLogic.setPutPostWidth(this.putPostWidth);
    	this.dmPdfLogic.setPutPrintDest(this.putPrintDest);
    	this.dmPdfLogic.setPutSashi(this.putSashi);
    	this.dmPdfLogic.setPutSashiAddHeight(this.putSashiAddHeight);
    	this.dmPdfLogic.setPutSashiAddWidth(this.putSashiAddWidth);
    	this.dmPdfLogic.setPutSashiAddX(this.putSashiAddX);
    	this.dmPdfLogic.setPutSashiAddY(this.putSashiAddY);
    	this.dmPdfLogic.setPutSashiHeight(this.putSashiHeight);
    	this.dmPdfLogic.setPutSashiWidth(this.putSashiWidth);
    	this.dmPdfLogic.setPutSashiX(this.putSashiX);
    	this.dmPdfLogic.setPutSashiY(this.putSashiY);
    	this.dmPdfLogic.setPutTextDest(this.putTextDest);
    	this.dmPdfLogic.setAllPrint(this.allPrint);
    	this.dmPdfLogic.setPRegType1(this.pRegType1);
    	this.dmPdfLogic.setPRegType2(this.pRegType2);
    	this.dmPdfLogic.setDmLblCount(this.dmLblCount);

    	this.dmPdfLogic.setUeYohaku(this.ueYohaku);
    	this.dmPdfLogic.setShitaYohaku(this.shitaYohaku);
    	this.dmPdfLogic.setHidariYohaku(this.hidariYohaku);
    	this.dmPdfLogic.setMigiYohaku(this.migiYohaku);
    	this.dmPdfLogic.setSheYoko(this.sheYoko);
    	this.dmPdfLogic.setSheTate(this.sheTate);
    	this.dmPdfLogic.setHorizonSP(this.horizonSP);
    	this.dmPdfLogic.setVerticalSP(this.verticalSP);
    	this.dmPdfLogic.setPutAteAddTP(this.putAteAddTP);
    	this.dmPdfLogic.setPutAteTP(this.putAteTP);
    	this.dmPdfLogic.setPutSashiAddTP(this.putSashiAddTP);
    	this.dmPdfLogic.setPutSashiTP(this.putSashiTP);
    	this.dmPdfLogic.setPutSashiAddNoY(this.putSashiAddNoY);
    	this.dmPdfLogic.setPutSashiAddNoX(this.putSashiAddNoX);
    	this.dmPdfLogic.setPutSashiPostHeight(this.putSashiPostHeight);
    	this.dmPdfLogic.setPutSashiPostWidth(this.putSashiPostWidth);
		this.dmPdfLogic.setOmoteUra(1);
		this.dmPdfLogic.setFontStyle(this.fontStyle);
		//this.dmPdfLogic.setBlnOutPut(this.blnOutPut);

    	// #602 宛名印刷改修 Add
    	this.dmPdfLogic.setPutFontSizeSashiPost(this.putFontSizeSashiPost);
    	this.dmPdfLogic.setPutFontSizeSashiAddress(this.putFontSizeSashiAddress);
    	this.dmPdfLogic.setPutFontSizeSashi(this.putFontSizeSashi);
    	this.dmPdfLogic.setPutTextSashiAddress(this.putTextSashiAddress);
    	this.dmPdfLogic.setPutTextSashi(this.putTextSashi);

    	//空白の顧客
    	KokyakuDto kokyakuDto = new KokyakuDto();
    	List<KokyakuDto> kList = new ArrayList<KokyakuDto>();

    	//１ページ１０面
    	if (HmConst.DM_SHIIRU_10MEN.equals(this.dmLblCount)) {
    		//10枚出力
    		for (int i = 0; i < 10; i++) {
    			kList.add(kokyakuDto);
    		}
    	//１ページ１２面
    	} else if (HmConst.DM_SHIIRU_12MEN.equals(this.dmLblCount)) {
    		//12枚出力
    		for (int i = 0; i < 12; i++) {
    			kList.add(kokyakuDto);
    		}
    	//１ページ14面
    	} else if (HmConst.DM_SHIIRU_14MEN.equals(this.dmLblCount)) {
    		//14枚出力
    		for (int i = 0; i < 14; i++) {
    			kList.add(kokyakuDto);
    		}
    	//１ページ16面
    	} else if (HmConst.DM_SHIIRU_16MEN.equals(this.dmLblCount)) {
    		//16枚出力
    		for (int i = 0; i < 16; i++) {
    			kList.add(kokyakuDto);
    		}
    	//１ページ15面
    	} else if (HmConst.DM_SHIIRU_15MEN_THREE.equals(this.dmLblCount)) {
    		//15枚出力
    		for (int i = 0; i < 15; i++) {
    			kList.add(kokyakuDto);
    		}
    	//１ページ18面
    	} else if (HmConst.DM_SHIIRU_18MEN_THREE.equals(this.dmLblCount)) {
    		//18枚出力
    		for (int i = 0; i < 18; i++) {
    			kList.add(kokyakuDto);
    		}
    	//１ページ21面
    	} else if (HmConst.DM_SHIIRU_21MEN_THREE.equals(this.dmLblCount)) {
    		//21枚出力
    		for (int i = 0; i < 21; i++) {
    			kList.add(kokyakuDto);
    		}
    	//１ページ24面
    	} else if (HmConst.DM_SHIIRU_24MEN_THREE.equals(this.dmLblCount)) {
    		//24枚出力
    		for (int i = 0; i < 24; i++) {
    			kList.add(kokyakuDto);
    		}
    	} else {
    	//その他用紙は1枚出力
   			kList.add(kokyakuDto);
    	}
    	dmPdfLogic.setAtesakiDataList(kList);

    	if(this.dummyFlag){
    		//Hmma00806Page.javaにもあるので注意
    		this.dmsCoName = "印刷美容室";
    		this.dmsName = "印刷　試太郎";
    		this.dmsPostNo1 = "0600001";
    		this.dmsAddcd = "1";
    		this.dmsAddress1 = "札幌市中央区北一条西１－１－１";
    		this.dmsTel1 = "0112238833";
    	}

    	//差出人
        //編集内容が有る場合はそちらを表示
        DmSenderDto dmSenderDto;
		if (!GrStr.isBlank(dmsCoName) || !GrStr.isBlank(dmsBusyo) ||
        	!GrStr.isBlank(dmsBuka) || !GrStr.isBlank(dmsName) || !GrStr.isBlank(dmsPostNo1) ||
        	!GrStr.isBlank(dmsAddcd) || !GrStr.isBlank(dmsAddress1) || !GrStr.isBlank(dmsAddress2) ||
        	!GrStr.isBlank(dmsAddress3) || !GrStr.isBlank(dmsTel1)) {
            dmSenderDto = new DmSenderDto();
            dmSenderDto.setCompanyCd(this.hansokuUserDto.getCompanyCd());
            dmSenderDto.setDmsNo(this.pDmSender);
        	//会社名
			if (!GrStr.isBlank(this.dmsCoName)) {
				dmSenderDto.setDmsCoName(this.dmsCoName);
				dmSenderDto.setDmsCoNameFlg(true);
			}
        	//部署
			if (!GrStr.isBlank(this.dmsBusyo)) {
				dmSenderDto.setDmsBusyo(this.dmsBusyo);
				dmSenderDto.setDmsBusyoFlg(true);
			}
        	//部課名
			if (!GrStr.isBlank(this.dmsBuka)) {
				dmSenderDto.setDmsBuka(this.dmsBuka);
				dmSenderDto.setDmsBusyoFlg(true);
			}
        	//名前
			if (!GrStr.isBlank(this.dmsName)) {
				dmSenderDto.setDmsName(this.dmsName);
				dmSenderDto.setDmsNameFlg(true);
			}
        	//郵便番号
			if (!GrStr.isBlank(this.dmsPostNo1)) {
				dmSenderDto.setDmsPostNo1(this.dmsPostNo1);
				dmSenderDto.setDmsPostNo(this.dmsPostNo1);
				dmSenderDto.setDmsAddressFlg(true);
			}
        	//都道府県
			if (!GrStr.isBlank(this.dmsAddcd)) {
				dmSenderDto.setDmsAddCd(this.dmsAddcd);
				dmSenderDto.setDmsAddressFlg(true);
			}
        	//市・区
			if (!GrStr.isBlank(this.dmsAddress1)) {
				dmSenderDto.setDmsAddress1(this.dmsAddress1);
				dmSenderDto.setDmsAddressFlg(true);
			}
        	//番地
			if (!GrStr.isBlank(this.dmsAddress2)) {
				dmSenderDto.setDmsAddress2(this.dmsAddress2);
				dmSenderDto.setDmsAddressFlg(true);
			}
        	//アパート・マンション
			if (!GrStr.isBlank(this.dmsAddress3)) {
				dmSenderDto.setDmsAddress3(this.dmsAddress3);
				dmSenderDto.setDmsAddressFlg(true);
			}
        	//電話番号
			if (!GrStr.isBlank(this.dmsTel1)) {
				dmSenderDto.setDmsTel1(this.dmsTel1);
				dmSenderDto.setDmsTel(this.dmsTel1);
				dmSenderDto.setDmsTelFlg(true);
			}
		} else {
			dmSenderDto = this.hmma00806Logic.getDmSender(this.getHansokuUserDto().getCompanyCd(), pDmSender);
		}

    	dmPdfLogic.setDmSenderDto(dmSenderDto);

    	//PDFの出力
    	dmPdfLogic.exec();

		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		return null;
	}

	/**
	 *
	 * @param response
	 */
	public void setResponse(HttpServletResponse response) {
		this.response = response;
	}

	public void setSc(ServletContext sc) {
		this.sc = sc;
	}

}
