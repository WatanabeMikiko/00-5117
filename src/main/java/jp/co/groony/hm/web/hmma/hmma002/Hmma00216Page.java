/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma002;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletResponse;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.DmSenderDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.web.hmma.logic.DMPDFLogic;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * PDFプレビュー
 * 
 * @author ikemoto
 *
 */
public class Hmma00216Page extends Hmma002Page {
	
/*----------------------------------------------*/
/* 画面入力項目									*/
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
	 * ポストカード上部記載文字 
	 */
	@SubapplicationScope
	public String putPostCardStr;

	/**
	 * 郵便番号枠 
	 */
	@SubapplicationScope
// 20100401 Hamada Add Start	
//	public Boolean putAddWaku;
	public String putAddWaku;
// 20100401 Hamada Add End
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
	// 20100401 Hamada Add Start
	/**
	 *  表裏判別
	 */
	@PageScope
	public Integer omoteUra;
	// 20100401 Hamada Add End
	/**
	 * すべて印刷フラグ
	 */
	@PageScope
	public boolean allPrint;
	
	@SubapplicationScope
	public boolean fontStyle;
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
    
	/**
	 *  サーブレッドコンテキスト
	 */
	private ServletContext sc;
	
	/**
	 *  PDF生成ロジック
	 */
	public DMPDFLogic dmPdfLogic;
	
    
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	/**
	 * @return
	 */
	public Class initialize() {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
    	this.dmPdfLogic.setSc(this.sc);
    	this.dmPdfLogic.setResponse(this.response);
    	
    	//用紙の属性
    	this.dmPdfLogic.setPutAddNoX(this.putAddNoX);
    	this.dmPdfLogic.setPutAddNoY(this.putAddNoY);
    	this.dmPdfLogic.setPutAddWaku(this.putAddWaku);
    	this.dmPdfLogic.setPutPostCardStr(this.putPostCardStr);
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
    	this.dmPdfLogic.setPutPostSp(this.putPostSp);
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
    	this.dmPdfLogic.setPutAteAddTP(this.putAteAddTP);
    	this.dmPdfLogic.setPutAteTP(this.putAteTP);
    	this.dmPdfLogic.setPutSashiAddTP(this.putSashiAddTP);
    	this.dmPdfLogic.setPutSashiTP(this.putSashiTP);
    	this.dmPdfLogic.setPutSashiAddNoY(this.putSashiAddNoY);
    	this.dmPdfLogic.setPutSashiAddNoX(this.putSashiAddNoX);
    	this.dmPdfLogic.setPutSashiPostHeight(this.putSashiPostHeight);
    	this.dmPdfLogic.setPutSashiPostWidth(this.putSashiPostWidth);
    	// 20100401 Hamada Add Start
    	this.dmPdfLogic.setOmoteUra(this.omoteUra);
    	// 20100401 Hamada Add End
    	this.dmPdfLogic.setFontStyle(this.fontStyle);
    	
    	//宛先
    	List<KokyakuDto> atesakiDataList = new ArrayList<KokyakuDto>();
    	KokyakuDto kokyakuDto = new KokyakuDto();
    	kokyakuDto.setKyaKbn(HmConst.KYA_KBN_KOJIN);
    	kokyakuDto.setKyaName("販促花子");
    	kokyakuDto.setKyaNameSei("販促");
    	kokyakuDto.setKyaNameMei("花子");
    	/*
    	kokyakuDto.setKyaRenmei1Sei("");
    	kokyakuDto.setKyaRenmei1Mei("１子");
    	kokyakuDto.setKyaRenmei2Sei("");
    	kokyakuDto.setKyaRenmei2Mei("２子");
    	kokyakuDto.setKyaRenmei3Sei("");
    	kokyakuDto.setKyaRenmei3Mei("３子");
    	kokyakuDto.setKyaRenmei4Sei("");
    	kokyakuDto.setKyaRenmei4Mei("４子");
    	*/
    	kokyakuDto.setKyaKeisyo("様");
    	kokyakuDto.setKyaAddCd("14");
    	kokyakuDto.setKyaPostNo("221-0057");
    	kokyakuDto.setKyaAddress1("横浜市神奈川区青木町４―２５");
    	kokyakuDto.setKyaAddress2("サンポーマンション９９９号");
    	atesakiDataList.add(kokyakuDto);
    	dmPdfLogic.setAtesakiDataList(atesakiDataList);
    	//差出人
    	DmSenderDto dmSenderDto = new DmSenderDto();
    	dmSenderDto.setDmsNameFlg(true);
    	dmSenderDto.setDmsName("販促 太郎");
    	dmSenderDto.setDmsAddressFlg(true);
    	dmSenderDto.setDmsAddCd("13");
    	dmSenderDto.setDmsPostNo("123-4567");
    	dmSenderDto.setDmsAddress1("東京都足立区中川１―６");
    	dmSenderDto.setDmsAddress2("ベルハイツ９９９号");
    	dmPdfLogic.setDmSenderDto(dmSenderDto);
    	
    	//PDFの出力
    	dmPdfLogic.exec();
    	
		return null;
	}
	
	/**
	 * @return
	 */
	public Class prerender() {
		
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
