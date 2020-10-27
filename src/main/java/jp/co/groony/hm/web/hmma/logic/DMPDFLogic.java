/**
 *
 */
package jp.co.groony.hm.web.hmma.logic;

import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.util.List;

import javax.faces.context.FacesContext;

import org.seasar.framework.exception.SRuntimeException;

import com.lowagie.text.Chunk;
import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.Image;
import com.lowagie.text.PageSize;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.BaseFont;
import com.lowagie.text.pdf.ColumnText;
import com.lowagie.text.pdf.PdfBoolean;
import com.lowagie.text.pdf.PdfContentByte;
import com.lowagie.text.pdf.PdfName;
import com.lowagie.text.pdf.PdfWriter;
import com.lowagie.text.pdf.VerticalText;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dto.DmSenderDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrStr;



/**
 * DM共通ロジック
 * @author ikemoto
 *
 */
public class DMPDFLogic extends PDFLogic {

//	/**
//	 * フォント設定範囲
//	 */
//	public String fontSettingScope;

	/**
	 * 宛先郵便番号フォントサイズ
	 */
	public BigDecimal putFontSizeAtePost;

	/**
	 * 宛先住所フォントサイズ
	 */
	public BigDecimal putFontSizeAteAddress;

	/**
	 * 宛先氏名フォントサイズ
	 */
	public BigDecimal putFontSizeAte;

	/**
	 * 差出人郵便番号フォントサイズ
	 */
	public BigDecimal putFontSizeSashiPost;

	/**
	 * 差出人住所フォントサイズ
	 */
	public BigDecimal putFontSizeSashiAddress;

	/**
	 * 差出人氏名フォントサイズ
	 */
	public BigDecimal putFontSizeSashi;

	/**
	 * 宛先住所改行入力領域
	 */
	public String putTextAteAddress;

	/**
	 * 宛先氏名改行入力領域
	 */
	public String putTextAte;

	/**
	 * 差出人住所改行入力領域
	 */
	public String putTextSashiAddress;

	/**
	 * 差出人住所改行入力領域
	 */
	public String putTextSashi;

	/**
	 * 宛名住所 テキスト横位置
	 */
	public String putAteAddTP;

	/**
	 * 宛名氏名 テキスト横位置
	 */
	public String putAteTP;

	/**
	 * 差出人住所 テキスト横位置
	 */
	public String putSashiAddTP;

	/**
	 * 差出人氏名 テキスト横位置
	 */
	public String putSashiTP;

	/**
	 * 用紙上余白
	 */
	public float ueYohaku;

	/**
	 * 用紙下余白
	 */
	public float shitaYohaku;

	/**
	 * 用紙左余白
	 */
	public float hidariYohaku;

	/**
	 * 用紙右余白
	 */
	public float migiYohaku;

	/**
	 * シール横幅
	 */
	public float sheYoko;

	/**
	 * シール縦幅
	 */
	public float sheTate;

	/**
	 * 宛名シール横間隔
	 */
	public float horizonSP;

	/**
	 * 宛名シール上下間隔
	 */
	public float verticalSP;

	/**
	 * 印刷の種類①
	 */
	private String pRegType1;

	/**
	 * 印刷の種類②
	 */
	@SuppressWarnings("unused")
	private String pRegType2;

	/**
	 * ラベルレイアウト
	 */
	private String dmLblCount;

	/**
	 * 用紙サイズ（縦）
	 */
	private float putFormY;

	/**
	 * 用紙サイズ（横）
	 */
	private float putFormX;

	/**
	 * 印刷の向き
	 */
	private Boolean putPrintDest;

	/**
	 * テキストの向き
	 */
	private Boolean putTextDest;

	/**
	 * 郵便番号枠
	 */
// 20100401 Hamada Add Start
//	private Boolean putAddWaku;
	private String putAddWaku;
// 20100401 Hamada Add End
	/**
	 * ポストカード上部記載文字
	 */
	private String putPostCardStr;
	/**
	 * 切手スペース
	 */
	private Boolean putPostSp;

	/**
	 * 宛先
	 */
	private Boolean putAtesaki;

	/**
	 * 差出人
	 */
	private Boolean putSashi;

	/**
	 * 後納縦位置
	 */
	private float putKouY;

	/**
	 * 後納横位置
	 */
	private float putKouX;

	/**
	 * 郵便番号枠縦位置
	 */
	private float putAddNoY;

	/**
	 * 郵便番号枠横位置
	 */
	private float putAddNoX;

	/**
	 * 宛先縦位置
	 */
	private float putAtesakiY;

	/**
	 * 宛先横位置
	 */
	private float putAtesakiX;

	/**
	 * 宛先住所縦位置
	 */
	private float putAtesakiAddY;

	/**
	 * 宛先住所横位置
	 */
	private float putAtesakiAddX;

	/**
	 * 差出人縦位置
	 */
	private float putSashiY;

	/**
	 * 差出人縦位置
	 */
	private float putSashiX;

	/**
	 * 差出人住所縦位置
	 */
	private float putSashiAddY;

	/**
	 * 差出人住所縦位置
	 */
	private float putSashiAddX;

	/**
	 * フォント
	 */
	private String putFont;

	/**
	 * 後納マーク横幅
	 */
	@SuppressWarnings("unused")
	private float putKouWidth;
	/**
	 * 後納マーク縦幅
	 */
	private float putKouHeight;
	/**
	 * 郵便番号枠横幅
	 */
	private float putPostWidth;
	/**
	 * 郵便番号枠縦幅
	 */
	private float putPostHeight;

	/**
	 * 宛先横幅
	 */
	private float putAteWidth;
	/**
	 * 宛先縦幅
	 */
	private float putAteHeight;
	/**
	 * 宛先住所横幅
	 */
	private float putAteAddWidth;
	/**
	 * 宛先住所縦幅
	 */
	private float putAteAddHeight;

	/**
	 * 差出人横幅
	 */
	private float putSashiWidth;
	/**
	 * 差出人縦幅
	 */
	private float putSashiHeight;
	/**
	 * 差出人住所横幅
	 */
	private float putSashiAddWidth;
	/**
	 * 差出人住所縦幅
	 */
	private float putSashiAddHeight;

	/**
	 * 差出人郵便番号縦位置
	 */
	public float putSashiAddNoY;
	/**
	 * 差出人郵便番号横位置
	 */
	public float putSashiAddNoX;
	/**
	 * 差出人郵便番号縦幅
	 */
	public float putSashiPostHeight;
	/**
	 * 差出人郵便番号横幅
	 */
	public float putSashiPostWidth;
	// 20100401 Hamada Add Start
	/**
	 *  表裏判別
	 */
	public Integer omoteUra;
	// 2010401 Hamada Add End
	/**
	 * すべて印刷フラグ
	 */
	private boolean allPrint;

	/**
	 * 宛先データのリスト
	 */
	private List<KokyakuDto> atesakiDataList;

	/**
	 * 配信除外顧客リスト
	 */
	public List<KokyakuDto> mgExceptKokyakuItems;

	/**
	 * 差出人データ
	 */
	private DmSenderDto dmSenderDto;

	/**
	 *  DM宛先ロジック
	 */
	public DMAtesakiLogic dMAtesakiLogic;

	/**
	 *  DM差出人ロジック
	 */
	public DMSashidashiLogic dMSashidashiLogic;

	/**
	 *  顧客DAO
	 */
	public KokyakuDao kokyakuDao;

	/**
	 * ファイル出力フラグ
	 */
	public boolean blnOutPut;


	/**
	 * 太字
	 */
	public boolean fontStyle;

	/**
	 * pdfファイルpath
	 */
	public String strPdfFilePath;

	/**
	 * 出力回数
	 */
	public Integer intOutPutIndex;

	/**
	 * 出力基準Index
	 */
	public Integer intIndex;

	/**
     * 0:1枚に単一顧客を印刷,1:1枚に複数顧客を印刷
	 */
	public String putSheeruKyaku;

	/**
	 * 個人呼称
     * 0:様,1:殿
	 */
	public String putKojinSyo;

	/**
	 * 企業呼称
     * 0:担当者抜き(御中),1:担当者(様),2:担当者＋代表者(様)※2部印刷
	 */
	public String putKigyoSyo;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * PDFへの出力
	 * @return
	 */
	public void exec() {

		//画面とPDFの誤差修正（単位mm）
    	//後納縦位置
    	this.putKouY += 0;
    	//後納横位置
    	this.putKouX += 0;
    	//郵便番号枠縦位置
    	this.putAddNoY += 0;
    	//郵便番号枠横位置
    	this.putAddNoX += 0;

    	if (GrStr.isBlank(this.putPostCardStr)) {
    		this.putPostCardStr = "";
    	}

    	//2010/07/29 ikemoto プレビュー画像の追加のためjavascriptでやっていた調整をここに移動
		if (pRegType1 != null && HmConst.DM_SHIIRU.equals(pRegType1)) {
			//宛先表示位置
    	    putAtesakiY -= 15;
   			//宛先住所表示位置
    	    putAtesakiAddY -= 15;
    	    //差出人表示位置
    	    putSashiY -= 15;
    	    //差出人住所表示位置
    	    putSashiAddY -= 15;

    	    //シールの時右端がはみ出すことがあるので10%縮める
        	this.putAteAddWidth *= 0.9;
        	this.putAteWidth *= 0.9;
		} else {
            //縦テキスト
            if (this.putTextDest) {
            	putAtesakiY -= 7;
            	putAtesakiAddY -= 7;
            	putSashiY -= 0;
            	putSashiAddY -= 0;
            } else {
            	putAtesakiY -= 3;
            	putAtesakiAddY -= 2;
            	putSashiY -= 2;
            	putSashiAddY -= 2;
            }
		}
    	if (putTextDest == null) {
    		putTextDest = false;
    	}
    	//宛先縦位置
    	if (putTextDest && HmConst.TEXT_DOWN.equals(this.putAteTP)) {
    		this.putAtesakiY += 0;
    	}
    	//宛先横位置
    	if (!putTextDest && HmConst.TEXT_RIGHT.equals(this.putAteTP)) {
    		if (putPrintDest) {
    			this.putAtesakiX += -this.putFormX*0.11f;
    		} else {
    			this.putAtesakiX += -this.putFormX*0.18f;
    		}
    	}
    	//宛先住所縦位置
    	if (putTextDest && HmConst.TEXT_DOWN.equals(this.putAteAddTP)) {
    		this.putAtesakiAddY += 0;
    	}
    	//宛先住所横位置
    	if (!putTextDest && HmConst.TEXT_RIGHT.equals(this.putAteAddTP)) {
    		if (putPrintDest) {
    			this.putAtesakiAddX += -this.putFormX*0.10f;
    		} else {
    			this.putAtesakiAddX += -this.putFormX*0.22f;
    		}
    	}
    	//差出人縦位置
    	if (putTextDest && HmConst.TEXT_DOWN.equals(this.putSashiTP)) {
    		//this.putSashiY += 10;
    	}
    	//差出人縦位置
    	if (!putTextDest && HmConst.TEXT_RIGHT.equals(this.putSashiTP)) {
    		if (putPrintDest) {
    			this.putSashiX += -this.putFormX*0.10f;
    		} else {
    			this.putSashiX += -this.putFormX*0.18f;
    		}
    	}
    	//差出人住所縦位置
    	if (putTextDest && HmConst.TEXT_DOWN.equals(this.putSashiAddTP)) {
    		//this.putSashiAddY += -10;
    	}
    	//差出人住所縦位置
    	if (!putTextDest && HmConst.TEXT_RIGHT.equals(this.putSashiAddTP)) {
    		if (putPrintDest) {
    			this.putSashiAddX += -this.putFormX*0.16f;
    		} else {
    			this.putSashiAddX += -this.putFormX*0.32f;
    		}
    	}
        //出力用のStreamをインスタンス化
        ByteArrayOutputStream byteout = new ByteArrayOutputStream();

        //文書オブジェクトを生成
        //ページサイズを設定します。
		//印刷の向き縦
        if (putPrintDest == null) {
        	putPrintDest = false;
        }
		if (putPrintDest) {
			wakuY = mmToPx(putFormY);
			wakuX = mmToPx(putFormX);
		} else {
		//印刷の向き横
			wakuY = mmToPx(putFormX);
			wakuX = mmToPx(putFormY);
		}
		Document doc;
   		FileOutputStream fos = null;;
    	//印刷の種類①が宛名シール
    	if (HmConst.DM_SHIIRU.equals(this.pRegType1)) {
    		//A4 上下左右のマージン21,21,20,20
    		//doc = new Document(PageSize.A4, 21, 21, 20, 20);
    		doc = new Document(PageSize.A4, 0, 0, 0, 0);
			wakuY = mmToPx(297);
			wakuX = mmToPx(210);
    	} else {
    		Rectangle rec = new Rectangle(0, 0, wakuX, wakuY);
    		rec.setBorderWidth(0);
    		rec.setBorderWidthBottom(0);
    		rec.setBorderWidthLeft(0);
    		rec.setBorderWidthRight(0);
    		rec.setBorderWidthTop(0);
    		rec.setUseVariableBorders(false);
    		doc = new Document(rec, 0, 0, 0, 0);
    	}
        try {
            //アウトプットストリームをPDFWriterに設定。

    		PdfWriter pdfwriter;
        	if (!this.blnOutPut) {
        		pdfwriter = PdfWriter.getInstance(doc, byteout);
        		// 2010/06/25 hamada add
        		// pdfをブラウザに表示する時に1ページを全体表示するようにパラメーター指定
        		pdfwriter.setViewerPreferences(PdfWriter.PageLayoutSinglePage);
        	} else {
        		fos = new FileOutputStream(strPdfFilePath);
        		pdfwriter = PdfWriter.getInstance(doc, fos);
        	}

        	//ページの拡大/縮小 なし
        	pdfwriter.addViewerPreference(PdfName.PRINTSCALING, PdfName.NONE);
        	//ページサイズに合わせて用紙を選択 true
        	pdfwriter.addViewerPreference(PdfName.PICKTRAYBYPDFSIZE, PdfBoolean.PDFTRUE);

            //文章の出力を開始。
            doc.open();

            //テキストの向き
            String orien;
            if (putTextDest) {
            //縦
            	orien = "UniJIS-UCS2-HW-V";
            } else {
            //横
            	orien = "UniJIS-UCS2-HW-H";
            }

            //宛先、差出人フォント
            Font jpFont;
            //郵便番号フォント
            Font postFont;

            //フォントの倍率
            //wakuY＝140で倍率１になる
            float fontRateY = 1;
            float fontRateX = 1;
            float fontRate = 1;
            if (putPrintDest) {
            //印刷方向縦
           		fontRateX = (float)wakuX/mmToPx(90f);
            	fontRateY = (float)wakuY/mmToPx(140f);

            } else {
            //印刷方向横
           		fontRateY = (float)wakuY/mmToPx(90f);
            	fontRateX = (float)wakuX/mmToPx(140f);
            }
            //(印刷向き横、縦長
            if ((!putPrintDest && putFormY < putFormX )
            		&& ((!putPrintDest && putTextDest) || (putPrintDest && !putTextDest))) {
            	fontRate = (fontRateY*fontRateX)*0.59f;
            } else {
            	if (HmConst.DM_SHIIRU.equals(this.pRegType1)) {
            		fontRate = (fontRateY*fontRateX)*0.05f;
            	} else {
            		fontRate = (fontRateY*fontRateX)*0.35f;
            	}
            }
            fontRate = fontRate*fontRate*fontRate*fontRate;

            HmProp hmProp = new HmProp();
    		String fontsPath = hmProp.rPropStr("fonts.path");

    		// 10/11/18 ikemoto フォント格納フォルダを実URLに合わせる
    		try {
    			String[] path = this.request.getRequestURI().split( "/" );
    			fontsPath = fontsPath.replaceAll("hm-hmma", path[1]);
    		} catch( Exception e ) {
    		}


    		if (this.putFont == null) {
    			this.putFont = HmConst.DM_FONT_HEISEI_GO;
    		} else if (this.putFont == "") {
    			this.putFont = HmConst.DM_FONT_HEISEI_GO;
    		}

            if (HmConst.DM_FONT_MIN.equals(putFont)) {
			//明朝体
            	if (!this.blnOutPut) {
            		jpFont = new Font(BaseFont.createFont("KozMinPro-Regular", orien, BaseFont.NOT_EMBEDDED));
            		postFont = new Font(BaseFont.createFont("KozMinPro-Regular", "UniJIS-UCS2-HW-H", BaseFont.NOT_EMBEDDED));
//          		} else if (HmConst.DM_FONT_HEISEI_MIN.equals(putFont)) {
//          		//平成明朝体W3
//          		jpFont = new Font(BaseFont.createFont("HeiseiMin-W3", orien, BaseFont.NOT_EMBEDDED));
//            		postFont = new Font(BaseFont.createFont("HeiseiMin-W3", "UniJIS-UCS2-HW-H", BaseFont.NOT_EMBEDDED));
            	} else {
            		// iTextの平成明朝体ではGhostScriptで変換した時に文字化けする。
            		BaseFont bf;
                    if (putTextDest) {
                    //縦
                    	bf = BaseFont.createFont(hmProp.rPropStr(HmConst.HMMA_DM_MINCHOFONT), BaseFont.IDENTITY_V, BaseFont.EMBEDDED);
                    } else {
                    //横
                    	bf = BaseFont.createFont(hmProp.rPropStr(HmConst.HMMA_DM_MINCHOFONT), BaseFont.IDENTITY_H, BaseFont.EMBEDDED);
                    }
                    jpFont = new Font(bf, 18, Font.NORMAL);

                    BaseFont pf = BaseFont.createFont(hmProp.rPropStr(HmConst.HMMA_DM_MINCHOFONT), BaseFont.IDENTITY_H, BaseFont.EMBEDDED);
                    postFont = new Font(pf, 18, Font.NORMAL);
            	}

            } else if (HmConst.DM_FONT_HEISEI_GO.equals(putFont)) {
            //平成角ゴシック体W5
            	if (!this.blnOutPut) {
	            	jpFont = new Font(BaseFont.createFont("HeiseiKakuGo-W5", orien, BaseFont.NOT_EMBEDDED));
    	        	postFont = new Font(BaseFont.createFont("HeiseiKakuGo-W5", "UniJIS-UCS2-HW-H", BaseFont.NOT_EMBEDDED));
            	} else {
            		// iTextの平成角ゴシック体ではGhostScriptで変換した時に文字化けする。
            		BaseFont bf;
                    if (putTextDest) {
                    //縦
                    	bf = BaseFont.createFont(hmProp.rPropStr(HmConst.HMMA_DM_GOTHICFONT), BaseFont.IDENTITY_V, BaseFont.EMBEDDED);
                    } else {
                    //横
                    	bf = BaseFont.createFont(hmProp.rPropStr(HmConst.HMMA_DM_GOTHICFONT), BaseFont.IDENTITY_H, BaseFont.EMBEDDED);
                    }
                    jpFont = new Font(bf, 18, Font.NORMAL);

                    BaseFont pf = BaseFont.createFont(hmProp.rPropStr(HmConst.HMMA_DM_GOTHICFONT), BaseFont.IDENTITY_H, BaseFont.EMBEDDED);
                    postFont = new Font(pf, 18, Font.NORMAL);
            	}
        	//その他フォント
        	} else {
        		if (!this.blnOutPut) {
        			BaseFont bf;
        			if (putTextDest) {
        				//縦
        				bf = BaseFont.createFont(fontsPath + "/" + this.putFont, BaseFont.IDENTITY_V, BaseFont.NOT_EMBEDDED);
        			} else {
        				//横
        				bf = BaseFont.createFont(fontsPath + "/" + this.putFont, BaseFont.IDENTITY_H, BaseFont.NOT_EMBEDDED);
        			}
        			jpFont = new Font(bf, 18, Font.NORMAL);

        			BaseFont pf = BaseFont.createFont(fontsPath + "/" + this.putFont, BaseFont.IDENTITY_H, BaseFont.NOT_EMBEDDED);
        			postFont = new Font(pf, 18, Font.NORMAL);
        		} else {
        			BaseFont bf;
        			if (putTextDest) {
        				//縦
        				bf = BaseFont.createFont(fontsPath + "/" + this.putFont, BaseFont.IDENTITY_V, BaseFont.EMBEDDED);
        			} else {
        				//横
        				bf = BaseFont.createFont(fontsPath + "/" + this.putFont, BaseFont.IDENTITY_H, BaseFont.EMBEDDED);
        			}
        			jpFont = new Font(bf, 18, Font.NORMAL);

        			BaseFont pf = BaseFont.createFont(fontsPath + "/" + this.putFont, BaseFont.IDENTITY_H, BaseFont.EMBEDDED);
        			postFont = new Font(pf, 18, Font.NORMAL);
        		}
        	}

   /*
http://www.ujihara.jp/iTextdotNET/ja/tutorial/fonts/getting/index.html

http://coliss.com/articles/build-websites/operation/design/free-fonts-for-japanese.html

http://www.atmarkit.co.jp/flinux/rensai/linuxtips/614freemfont.html

            */

            //差出人の情報
            //テキスト向きが縦の場合電話番号の区切り文字をlに変更する。
            if (putTextDest) {
            	String buf = GrStr.trim(dmSenderDto.getDmsTel1());

            	if (!GrStr.isBlank(buf) && !GrStr.isBlank(dmSenderDto.getDmsTel2())) {
            		buf += "l" + GrStr.trim(dmSenderDto.getDmsTel2());
            	} else if (!GrStr.isBlank(dmSenderDto.getDmsTel2())) {
            		buf += GrStr.trim(dmSenderDto.getDmsTel2());
            	}
            	if (!GrStr.isBlank(buf) && !GrStr.isBlank(dmSenderDto.getDmsTel3())) {
            		buf += "l" + GrStr.trim(dmSenderDto.getDmsTel3());
            	} else if (!GrStr.isBlank(dmSenderDto.getDmsTel3())) {
            		buf += GrStr.trim(dmSenderDto.getDmsTel3());
            	}
            	dmSenderDto.setDmsTel(buf);
            }
            this.dMSashidashiLogic.setDmSenderDto(this.dmSenderDto);
            this.dMSashidashiLogic.setPutPrintDest(this.putPrintDest);
            this.dMSashidashiLogic.setPutTextDest(this.putTextDest);
            this.dMSashidashiLogic.setPRegType1(this.pRegType1);
            this.dMSashidashiLogic.setPutFormX(this.putFormX);
            this.dMSashidashiLogic.setPutFormY(this.putFormY);
            this.dMSashidashiLogic.setFontRate(fontRate);
            this.dMSashidashiLogic.setPutSashiAddHeight(this.putSashiAddHeight);
            this.dMSashidashiLogic.setPutSashiAddWidth(this.putSashiAddWidth);
            this.dMSashidashiLogic.setPutSashiHeight(this.putSashiHeight);
            this.dMSashidashiLogic.setPutSashiWidth(this.putSashiWidth);
            this.dMSashidashiLogic.setPutFont(this.putFont);

        	// #602 宛名印刷改修 Add
//        	this.dMSashidashiLogic.setFontSettingScope(this.fontSettingScope);
        	this.dMSashidashiLogic.setPutFontSizeSashiAddress(this.putFontSizeSashiAddress);
        	this.dMSashidashiLogic.setPutFontSizeSashi(this.putFontSizeSashi);
        	this.dMSashidashiLogic.setPutTextSashiAddress(this.putTextSashiAddress);
        	this.dMSashidashiLogic.setPutTextSashi(this.putTextSashi);

            //宛先のレコード分繰り返す
            int kCnt = 0;

           	int sheerCnt = 1;
           	//シールで1ページに単一顧客
            if (HmConst.DM_SHIIRU.equals(this.pRegType1) && "0".equals(this.putSheeruKyaku)) {
            	//１ページ１0面
            	if (HmConst.DM_SHIIRU_10MEN.equals(this.dmLblCount)) {
            		sheerCnt = 10;
            	//１ページ１２面
            	} else if (HmConst.DM_SHIIRU_12MEN.equals(this.dmLblCount)) {
            		sheerCnt = 12;
            	//１ページ14面
            	} else if (HmConst.DM_SHIIRU_14MEN.equals(this.dmLblCount)) {
            		sheerCnt = 14;
            	//１ページ16面
            	} else if (HmConst.DM_SHIIRU_16MEN.equals(this.dmLblCount)) {
            		sheerCnt = 16;
            	//１ページ15面
            	} else if (HmConst.DM_SHIIRU_15MEN_THREE.equals(this.dmLblCount)) {
            		sheerCnt = 15;
            	//１ページ18面
            	} else if (HmConst.DM_SHIIRU_18MEN_THREE.equals(this.dmLblCount)) {
            		sheerCnt = 18;
            	//１ページ21面
            	} else if (HmConst.DM_SHIIRU_21MEN_THREE.equals(this.dmLblCount)) {
            		sheerCnt = 21;
            	//１ページ24面
            	} else if (HmConst.DM_SHIIRU_24MEN_THREE.equals(this.dmLblCount)) {
            		sheerCnt = 24;
            	}
            }

            this.intOutPutIndex = 1;
            KokyakuDto preKokyakuDto = new KokyakuDto();
            preKokyakuDto.setKokyakuCd(0);
            for(KokyakuDto kokyakuDto : (List<KokyakuDto>) atesakiDataList) {

            	for (int outIdx = 0; outIdx< sheerCnt; outIdx++) {

                	//指定ページのみ表示
                	if (this.intIndex != null) {
                		if (this.intOutPutIndex <= this.intIndex) {
                			this.intOutPutIndex ++;
                			continue;
                		}
                	}

                	//顧客情報の取得
                	if (kokyakuDto.getKokyakuCd() != null) {
            			//DBには無い項目[企業宛名区分]の保持
            			String kigyoAtenaKbn = kokyakuDto.getKigyoAtenaKbn();

                		//前レコードと同じ顧客コードならばselectしない
                		if (kokyakuDto.getKokyakuCd().compareTo(preKokyakuDto.getKokyakuCd()) != 0) {
                    		kokyakuDto = kokyakuDao.selectByIdDsp(kokyakuDto.getCompanyCd(), kokyakuDto.getKokyakuCd());
                		} else {
                			kokyakuDto = preKokyakuDto.clone();
                		}
            			//DBには無い項目[企業宛名区分]戻す
                   		kokyakuDto.setKigyoAtenaKbn(kigyoAtenaKbn);
                		preKokyakuDto = kokyakuDto;
                	}

                    PdfContentByte cb = pdfwriter.getDirectContent();

                    if (this.fontStyle == true) {
                		// 文字の縁に線を引き擬似的に太字にする為、線のサイズを設定
                		cb.setLineWidth(0.6f);
                		// 太字
                		cb.setTextRenderingMode(PdfContentByte.TEXT_RENDER_MODE_FILL_STROKE);
                	} else {
                		// 通常　
                		cb.setTextRenderingMode(PdfContentByte.TEXT_RENDER_MODE_FILL);
                	}

                    //画像の場合、移動すると移動距離に比例して右下へずれが大きくなるので座標値/22fで補正
                    float imageDifX = 10f;
                    float imageDifY = 16f;

                    //後納マーク
            		if (!putPostSp) {
                        Image kouImg = Image.getInstance(sc.getRealPath("/img/dm/kounou_pdf.bmp"));
                        kouImg.scalePercent(imgRate*100f);
                        kouImg.setAlignment(Element.ALIGN_MIDDLE);
                        //画像の場合、移動すると移動距離に比例して右下へずれが大きくなるので-mmToPx(putKouX)/imageDifで補正
                        kouImg.setAbsolutePosition(mmToPx(putKouX)-mmToPx(putKouX)/imageDifX, wakuY-mmToPx(putKouHeight)-mmToPx(putKouY)+0+mmToPx(putKouY)/imageDifY);
                        doc.add(kouImg);
            		}

            		if (HmConst.DM_SHIIRU.equals(this.pRegType1)) {
            			putAddWaku = "2";
            		}

                    //郵便番号枠 印刷の種類①が宛名シール以外ならば郵便番号枠を表示
            		// 20100401 Hamada Add Start
                    if ((putAddWaku.equals("0") || putAddWaku.equals("1") || putAddWaku.equals("3"))  && !HmConst.DM_SHIIRU.equals(this.pRegType1)) {
                    // 20100401 Hamada Add End
                    	//宛先
                    	if(this.putAtesaki){
	                    	// 20100401 Hamada Add Start
	                    	//Image postImg= Image.getInstance(sc.getRealPath("/img/dm/waku_ari_post_pdf.bmp"));
	                    	Image postImg;
	                    	if (omoteUra.equals(0)) {
	                    		//表面の処理
	                    		if (putAddWaku.equals("0")) {
	                    			postImg= Image.getInstance(sc.getRealPath("/img/dm/waku_ari_post_pdf.bmp"));
	                    		} else if (putAddWaku.equals("3")) {
	                    			postImg= Image.getInstance(sc.getRealPath("/img/dm/waku_nashi_postmark_pdf.bmp"));
	                    		} else {
	                    			postImg= Image.getInstance(sc.getRealPath("/img/dm/waku_ari_postmark_pdf.bmp"));
	                    		}
	                    	} else {
	                    		//裏面の処理
	                    		postImg = Image.getInstance(sc.getRealPath("/img/dm/white.bmp"));;
	                    	}
	                    	postImg.scalePercent((imgRate*0.90f)*100f);
	                        postImg.setAlignment(Element.ALIGN_MIDDLE);
	                        //画像の場合、移動すると移動距離に比例して右下へずれが大きくなるので-mmToPx(putKouX)/imageDifで補正
	                        // 20100401 Hamada Add Start
	                        //postImg.setAbsolutePosition((mmToPx(putAddNoX)-mmToPx(putAddNoX)/imageDifX)+15, wakuY-postImg.getHeight()*imgRate*0.90f-mmToPx(putAddNoY)+mmToPx(putAddNoY)/imageDifY);
	                        if (putAddWaku.equals("0")) {
	                        	postImg.setAbsolutePosition((mmToPx(putAddNoX)-mmToPx(putAddNoX)/imageDifX)+15, wakuY-postImg.getHeight()*imgRate*0.90f-mmToPx(putAddNoY)+mmToPx(putAddNoY)/imageDifY);
	                        } else {
	                        	postImg.setAbsolutePosition((mmToPx(putAddNoX)-mmToPx(putAddNoX)/imageDifX)-11, wakuY-postImg.getHeight()*imgRate*0.90f-mmToPx(putAddNoY)+mmToPx(putAddNoY)/imageDifY);
	                        }
	                        // 20100401 Hamada Add End
	                        doc.add(postImg);
                    	}
                        //差出人
                        if (this.putSashi && this.dmSenderDto.isDmsAddressFlg()) {
                        	// 20100401 Hamada Add Start
                        	//Image sPostImg= Image.getInstance(sc.getRealPath("/img/dm/sashi_waku_ari_post_pdf.bmp"));
                        	Image sPostImg;
                        	if (putAddWaku.equals("0")) {
                        		sPostImg= Image.getInstance(sc.getRealPath("/img/dm/sashi_waku_ari_post_pdf.bmp"));
                        	} else if (putAddWaku.equals("3")) {
                        		sPostImg= Image.getInstance(sc.getRealPath("/img/dm/sashi_waku_nashi_postmark_pdf.bmp"));
                        	} else {
                        		sPostImg= Image.getInstance(sc.getRealPath("/img/dm/sashi_waku_ari_postmark_pdf.bmp"));
                        	}
                        	// 20100401 Hamada Add End
                            sPostImg.scalePercent(imgRate*1.2f*100f);
                            sPostImg.setAlignment(Element.ALIGN_MIDDLE);
                            //画像の場合、移動すると移動距離に比例して右下へずれが大きくなるので-mmToPx(putKouX)/imageDifで補正
                            // 20100401 Hamada Add Start
                            //sPostImg.setAbsolutePosition((mmToPx(putSashiAddNoX)-mmToPx(putSashiAddNoX)/imageDifX)+6, (wakuY-sPostImg.getHeight()*imgRate-mmToPx(putSashiAddNoY)+mmToPx(putSashiAddNoY)/imageDifY)+3);
                            if (putAddWaku.equals("0")) {
                            	sPostImg.setAbsolutePosition((mmToPx(putSashiAddNoX)-mmToPx(putSashiAddNoX)/imageDifX)+6, (wakuY-sPostImg.getHeight()*imgRate-mmToPx(putSashiAddNoY)+mmToPx(putSashiAddNoY)/imageDifY)+3);
                            } else {
                            	sPostImg.setAbsolutePosition((mmToPx(putSashiAddNoX)-mmToPx(putSashiAddNoX)/imageDifX)-6, (wakuY-sPostImg.getHeight()*imgRate-mmToPx(putSashiAddNoY)+mmToPx(putSashiAddNoY)/imageDifY)+3);
                            }

                            // 20100401 Hamada Add End
                            doc.add(sPostImg);
                        }
                    }
                    //宛先有りかつ、印刷の種類①が宛名シール以外ならば郵便番号を表示
                    if (!HmConst.DM_SHIIRU.equals(this.pRegType1)) {
                        //宛先郵便番号出力
                    	if (putAtesaki && !GrStr.isBlank(kokyakuDto.getKyaPostNo())) {
                    		String postNo = "";
                        	//個人の住所
                    		if (kokyakuDto.getDmAddressKbn() == null ||
                    				kokyakuDto.getDmAddressKbn().equals(HmConst.DM_KYA_ADD_KBN_KOJIN)) {
                    			postNo = kokyakuDto.getKyaPostNo();
                    		} else {
                    		//勤務先の住所
                    			postNo = kokyakuDto.getKyaKinmuSakiPostDsp();
                    		}
                    		//郵便番号は固定7桁
                    		//4桁目を-にする
                    		if (!GrStr.isBlank(postNo)) {
                    			if (postNo.indexOf("-") != 3) {
                    				if (postNo.length() > 3) {
                    					String aaa = postNo.substring(0, 3) + "-" + postNo.substring(3, postNo.length());
                    					postNo = aaa;
                    				}
                    			}
                    		}
//                            postFont.setSize(22);
//                            if ("1".equals(this.fontSettingScope) && this.putFontSizeAtePost != null) {
                            	postFont.setSize(this.putFontSizeAtePost.floatValue());
//                            }
                            ColumnText col = new ColumnText(cb);
                            //(posX, posY, width, height)
                            float range[] = new float[4];
                            //画像の場合、移動すると移動距離に比例して右下へずれが大きくなるので座標値/10.3fで補正
                            float postNoDifX = 6.3f;
                            float postNoDifY = 81.4f;
                            if (!GrStr.isBlank(postNo)) {
                            	if (putAddWaku.equals("0") || putAddWaku.equals("3")) {
    	                            //1桁
    	                            //画像に合わせて文字を出力する場合、移動すると移動距離に比例して右下へずれが大きくなるので補正が必要
    	                        	try {
    	                                range = xyToRange((putAddNoX-putAddNoX/postNoDifX)+6.8f, (putAddNoY-putAddNoY/postNoDifY)+8.3f, putPostWidth*imgRate, putPostHeight*imgRate, HmConst.DM_SHIIRU.equals(this.pRegType1));
    	                                col.setSimpleColumn(range[0], range[1], range[2], range[3] ,0, Element.ALIGN_MIDDLE);
    	                                col.addText(new Chunk(postNo.substring(0, 1), postFont));
    	                                col.go();
    	                        	} catch (Exception e){}
    	                            //2桁
    	                        	try {
    	                                range = xyToRange((putAddNoX-putAddNoX/postNoDifX)+13.4f, (putAddNoY-putAddNoY/postNoDifY)+8.3f, putPostWidth*imgRate, putPostHeight*imgRate, HmConst.DM_SHIIRU.equals(this.pRegType1));
    	                                col.setSimpleColumn(range[0], range[1], range[2], range[3] ,0, Element.ALIGN_MIDDLE);
    	                                col.addText(new Chunk(postNo.substring(1, 2), postFont));
    	                                col.go();
    	                        	} catch (Exception e){}
    	                            //3桁
    	                        	try {
    	                                range = xyToRange((putAddNoX-putAddNoX/postNoDifX)+19.8f, (putAddNoY-putAddNoY/postNoDifY)+8.3f, putPostWidth*imgRate, putPostHeight*imgRate, HmConst.DM_SHIIRU.equals(this.pRegType1));
    	                                col.setSimpleColumn(range[0], range[1], range[2], range[3] ,0, Element.ALIGN_MIDDLE);
    	                                col.addText(new Chunk(postNo.substring(2, 3), postFont));
    	                                col.go();
    	                        	} catch (Exception e){}
    	                            //4桁
    	                        	try {
    	                                range = xyToRange((putAddNoX-putAddNoX/postNoDifX)+26.8f, (putAddNoY-putAddNoY/postNoDifY)+8.3f, putPostWidth*imgRate, putPostHeight*imgRate, HmConst.DM_SHIIRU.equals(this.pRegType1));
    	                                col.setSimpleColumn(range[0], range[1], range[2], range[3] ,0, Element.ALIGN_MIDDLE);
    	                                col.addText(new Chunk(postNo.substring(4, 5), postFont));
    	                                col.go();
    	                        	} catch (Exception e){}
    	                            //5桁
    	                        	try {
    	                                range = xyToRange((putAddNoX-putAddNoX/postNoDifX)+33.0f, (putAddNoY-putAddNoY/postNoDifY)+8.3f, putPostWidth*imgRate, putPostHeight*imgRate, HmConst.DM_SHIIRU.equals(this.pRegType1));
    	                                col.setSimpleColumn(range[0], range[1], range[2], range[3] ,0, Element.ALIGN_MIDDLE);
    	                                col.addText(new Chunk(postNo.substring(5, 6), postFont));
    	                                col.go();
    	                        	} catch (Exception e){}
    	                            //6桁
    	                        	try {
    	                                range = xyToRange((putAddNoX-putAddNoX/postNoDifX)+39.4f, (putAddNoY-putAddNoY/postNoDifY)+8.3f, putPostWidth*imgRate, putPostHeight*imgRate, HmConst.DM_SHIIRU.equals(this.pRegType1));
    	                                col.setSimpleColumn(range[0], range[1], range[2], range[3] ,0, Element.ALIGN_MIDDLE);
    	                                col.addText(new Chunk(postNo.substring(6, 7), postFont));
    	                                col.go();
    	                        	} catch (Exception e){}
    	                            //7桁
    	                        	try {
    	                                range = xyToRange((putAddNoX-putAddNoX/postNoDifX)+45.5f, (putAddNoY-putAddNoY/postNoDifY)+8.3f, putPostWidth*imgRate, putPostHeight*imgRate, HmConst.DM_SHIIRU.equals(this.pRegType1));
    	                                col.setSimpleColumn(range[0], range[1], range[2], range[3] ,0, Element.ALIGN_MIDDLE);
    	                                col.addText(new Chunk(postNo.substring(7, 8), postFont));
    	                                col.go();
    	                        	} catch (Exception e){}
                            	} else if (putAddWaku.equals("1")) {
    	                            //1桁
    	                            //画像に合わせて文字を出力する場合、移動すると移動距離に比例して右下へずれが大きくなるので補正が必要
    	                        	try {
    	                                range = xyToRange((putAddNoX-putAddNoX/postNoDifX)+6.8f, (putAddNoY-putAddNoY/postNoDifY)+8.3f, putPostWidth*imgRate, putPostHeight*imgRate, HmConst.DM_SHIIRU.equals(this.pRegType1));
    	                                col.setSimpleColumn(range[0], range[1], range[2], range[3] ,0, Element.ALIGN_MIDDLE);
    	                                col.addText(new Chunk(postNo.substring(0, 1), postFont));
    	                                col.go();
    	                        	} catch (Exception e){}
    	                            //2桁
    	                        	try {
    	                                range = xyToRange((putAddNoX-putAddNoX/postNoDifX)+13.4f, (putAddNoY-putAddNoY/postNoDifY)+8.3f, putPostWidth*imgRate, putPostHeight*imgRate, HmConst.DM_SHIIRU.equals(this.pRegType1));
    	                                col.setSimpleColumn(range[0], range[1], range[2], range[3] ,0, Element.ALIGN_MIDDLE);
    	                                col.addText(new Chunk(postNo.substring(1, 2), postFont));
    	                                col.go();
    	                        	} catch (Exception e){}
    	                            //3桁
    	                        	try {
    	                                range = xyToRange((putAddNoX-putAddNoX/postNoDifX)+19.8f, (putAddNoY-putAddNoY/postNoDifY)+8.3f, putPostWidth*imgRate, putPostHeight*imgRate, HmConst.DM_SHIIRU.equals(this.pRegType1));
    	                                col.setSimpleColumn(range[0], range[1], range[2], range[3] ,0, Element.ALIGN_MIDDLE);
    	                                col.addText(new Chunk(postNo.substring(2, 3), postFont));
    	                                col.go();
    	                        	} catch (Exception e){}

    	                        	// ハイフン
    	                        	try {
    	                                range = xyToRange((putAddNoX-putAddNoX/postNoDifX)+24.3f, (putAddNoY-putAddNoY/postNoDifY)+8.3f, putPostWidth*imgRate, putPostHeight*imgRate, HmConst.DM_SHIIRU.equals(this.pRegType1));
    	                                col.setSimpleColumn(range[0], range[1], range[2], range[3] ,0, Element.ALIGN_MIDDLE);
    	                                col.addText(new Chunk(postNo.substring(3, 4), postFont));
    	                                col.go();
    	                        	} catch (Exception e){}

    	                            //4桁
    	                        	try {
    	                                range = xyToRange((putAddNoX-putAddNoX/postNoDifX)+29.0f, (putAddNoY-putAddNoY/postNoDifY)+8.3f, putPostWidth*imgRate, putPostHeight*imgRate, HmConst.DM_SHIIRU.equals(this.pRegType1));
    	                                col.setSimpleColumn(range[0], range[1], range[2], range[3] ,0, Element.ALIGN_MIDDLE);
    	                                col.addText(new Chunk(postNo.substring(4, 5), postFont));
    	                                col.go();
    	                        	} catch (Exception e){}
    	                            //5桁
    	                        	try {
    	                                range = xyToRange((putAddNoX-putAddNoX/postNoDifX)+35.4f, (putAddNoY-putAddNoY/postNoDifY)+8.3f, putPostWidth*imgRate, putPostHeight*imgRate, HmConst.DM_SHIIRU.equals(this.pRegType1));
    	                                col.setSimpleColumn(range[0], range[1], range[2], range[3] ,0, Element.ALIGN_MIDDLE);
    	                                col.addText(new Chunk(postNo.substring(5, 6), postFont));
    	                                col.go();
    	                        	} catch (Exception e){}
    	                            //6桁
    	                        	try {
    	                                range = xyToRange((putAddNoX-putAddNoX/postNoDifX)+41.5f, (putAddNoY-putAddNoY/postNoDifY)+8.3f, putPostWidth*imgRate, putPostHeight*imgRate, HmConst.DM_SHIIRU.equals(this.pRegType1));
    	                                col.setSimpleColumn(range[0], range[1], range[2], range[3] ,0, Element.ALIGN_MIDDLE);
    	                                col.addText(new Chunk(postNo.substring(6, 7), postFont));
    	                                col.go();
    	                        	} catch (Exception e){}
    	                            //7桁
    	                        	try {
    	                                range = xyToRange((putAddNoX-putAddNoX/postNoDifX)+47.6f, (putAddNoY-putAddNoY/postNoDifY)+8.3f, putPostWidth*imgRate, putPostHeight*imgRate, HmConst.DM_SHIIRU.equals(this.pRegType1));
    	                                col.setSimpleColumn(range[0], range[1], range[2], range[3] ,0, Element.ALIGN_MIDDLE);
    	                                col.addText(new Chunk(postNo.substring(7, 8), postFont));
    	                                col.go();
    	                        	} catch (Exception e){}
                            	}
                            }
                    	}
                        //差出人郵便番号出力
                    	if (putSashi && dmSenderDto.isDmsAddressFlg() && !GrStr.isBlank(dmSenderDto.getDmsPostNo())) {
//                            postFont.setSize(11);
//                            if ("1".equals(this.fontSettingScope) && this.putFontSizeSashiPost != null) {
                            	postFont.setSize(this.putFontSizeSashiPost.floatValue());
//                            }
                            ColumnText col = new ColumnText(cb);
                            //(posX, posY, width, height)
                            float range[] = new float[4];
                            //画像の場合、移動すると移動距離に比例して右下へずれが大きくなるので座標値/10.3fで補正
                            float postNoDifX = 7.0f;
                            float postNoDifY = 110.5f;
                            String sashPostNo = dmSenderDto.getDmsPostNo();
                    		//郵便番号は固定7桁
                    		//4桁目を-にする
                    		if (!GrStr.isBlank(sashPostNo)) {
                    			if (sashPostNo.indexOf("-") != 3) {
                    				if (sashPostNo.length() > 3) {
                    					String aaa = sashPostNo.substring(0, 3) + "-" + sashPostNo.substring(3, sashPostNo.length());
                    					sashPostNo = aaa;
                    				}
                    			}
                    		}
                    		if (putAddWaku.equals("0") || putAddWaku.equals("3")) {
    	                        //1桁
    	                        try {
    	                            //画像に合わせて文字を出力する場合、移動すると移動距離に比例して右下へずれが大きくなるので補正が必要
    	                            range = xyToRange((putSashiAddNoX-putSashiAddNoX/postNoDifX)+2.9f, (putSashiAddNoY-putSashiAddNoY/postNoDifY)+2.5f, putSashiPostWidth*imgRate, putSashiPostHeight*imgRate, HmConst.DM_SHIIRU.equals(this.pRegType1));
    	                            col.setSimpleColumn(range[0], range[1], range[2], range[3] ,0, Element.ALIGN_MIDDLE);
    	                            col.addText(new Chunk(sashPostNo.substring(0, 1), postFont));
    	                            col.go();
    	                       	} catch (Exception e){}
    	                        //2桁
    	                        try {
    	                            range = xyToRange((putSashiAddNoX-putSashiAddNoX/postNoDifX)+6.3f, (putSashiAddNoY-putSashiAddNoY/postNoDifY)+2.5f, putSashiPostWidth*imgRate, putSashiPostHeight*imgRate, HmConst.DM_SHIIRU.equals(this.pRegType1));
    	                            col.setSimpleColumn(range[0], range[1], range[2], range[3] ,0, Element.ALIGN_MIDDLE);
    	                            col.addText(new Chunk(sashPostNo.substring(1, 2), postFont));
    	                            col.go();
    	                       	} catch (Exception e){}
    	                        //3桁
    	                        try {
    	                            range = xyToRange((putSashiAddNoX-putSashiAddNoX/postNoDifX)+10.3f, (putSashiAddNoY-putSashiAddNoY/postNoDifY)+2.5f, putSashiPostWidth*imgRate, putSashiPostHeight*imgRate, HmConst.DM_SHIIRU.equals(this.pRegType1));
    	                            col.setSimpleColumn(range[0], range[1], range[2], range[3] ,0, Element.ALIGN_MIDDLE);
    	                            col.addText(new Chunk(sashPostNo.substring(2, 3), postFont));
    	                            col.go();
    	                       	} catch (Exception e){}
    	                        //4桁
    	                        try {
    	                            range = xyToRange((putSashiAddNoX-putSashiAddNoX/postNoDifX)+14.3f, (putSashiAddNoY-putSashiAddNoY/postNoDifY)+2.5f, putSashiPostWidth*imgRate, putSashiPostHeight*imgRate, HmConst.DM_SHIIRU.equals(this.pRegType1));
    	                            col.setSimpleColumn(range[0], range[1], range[2], range[3] ,0, Element.ALIGN_MIDDLE);
    	                            col.addText(new Chunk(sashPostNo.substring(4, 5), postFont));
    	                            col.go();
    	                       	} catch (Exception e){}
    	                        //5桁
    	                        try {
    	                            range = xyToRange((putSashiAddNoX-putSashiAddNoX/postNoDifX)+18.0f, (putSashiAddNoY-putSashiAddNoY/postNoDifY)+2.5f, putSashiPostWidth*imgRate, putSashiPostHeight*imgRate, HmConst.DM_SHIIRU.equals(this.pRegType1));
    	                            col.setSimpleColumn(range[0], range[1], range[2], range[3] ,0, Element.ALIGN_MIDDLE);
    	                            col.addText(new Chunk(sashPostNo.substring(5, 6), postFont));
    	                            col.go();
    	                       	} catch (Exception e){}
    	                        //6桁
    	                        try {
    	                            range = xyToRange((putSashiAddNoX-putSashiAddNoX/postNoDifX)+21.7f, (putSashiAddNoY-putSashiAddNoY/postNoDifY)+2.5f, putSashiPostWidth*imgRate, putSashiPostHeight*imgRate, HmConst.DM_SHIIRU.equals(this.pRegType1));
    	                            col.setSimpleColumn(range[0], range[1], range[2], range[3] ,0, Element.ALIGN_MIDDLE);
    	                            col.addText(new Chunk(sashPostNo.substring(6, 7), postFont));
    	                            col.go();
    	                       	} catch (Exception e){}
    	                        //7桁
    	                        try {
    	                            range = xyToRange((putSashiAddNoX-putSashiAddNoX/postNoDifX)+25.2f, (putSashiAddNoY-putSashiAddNoY/postNoDifY)+2.5f, putSashiPostWidth*imgRate, putSashiPostHeight*imgRate, HmConst.DM_SHIIRU.equals(this.pRegType1));
    	                            col.setSimpleColumn(range[0], range[1], range[2], range[3] ,0, Element.ALIGN_MIDDLE);
    	                            col.addText(new Chunk(sashPostNo.substring(7, 8), postFont));
    	                            col.go();
    	                       	} catch (Exception e){}
                    		} else if (putAddWaku.equals("1")) {

    	                        //1桁
    	                        try {
    	                            //画像に合わせて文字を出力する場合、移動すると移動距離に比例して右下へずれが大きくなるので補正が必要
    	                            range = xyToRange((putSashiAddNoX-putSashiAddNoX/postNoDifX)+2.9f, (putSashiAddNoY-putSashiAddNoY/postNoDifY)+2.5f, putSashiPostWidth*imgRate, putSashiPostHeight*imgRate, HmConst.DM_SHIIRU.equals(this.pRegType1));
    	                            col.setSimpleColumn(range[0], range[1], range[2], range[3] ,0, Element.ALIGN_MIDDLE);
    	                            col.addText(new Chunk(sashPostNo.substring(0, 1), postFont));
    	                            col.go();
    	                       	} catch (Exception e){}
    	                        //2桁
    	                        try {
    	                            range = xyToRange((putSashiAddNoX-putSashiAddNoX/postNoDifX)+6.3f, (putSashiAddNoY-putSashiAddNoY/postNoDifY)+2.5f, putSashiPostWidth*imgRate, putSashiPostHeight*imgRate, HmConst.DM_SHIIRU.equals(this.pRegType1));
    	                            col.setSimpleColumn(range[0], range[1], range[2], range[3] ,0, Element.ALIGN_MIDDLE);
    	                            col.addText(new Chunk(sashPostNo.substring(1, 2), postFont));
    	                            col.go();
    	                       	} catch (Exception e){}
    	                        //3桁
    	                        try {
    	                            range = xyToRange((putSashiAddNoX-putSashiAddNoX/postNoDifX)+10.3f, (putSashiAddNoY-putSashiAddNoY/postNoDifY)+2.5f, putSashiPostWidth*imgRate, putSashiPostHeight*imgRate, HmConst.DM_SHIIRU.equals(this.pRegType1));
    	                            col.setSimpleColumn(range[0], range[1], range[2], range[3] ,0, Element.ALIGN_MIDDLE);
    	                            col.addText(new Chunk(sashPostNo.substring(2, 3), postFont));
    	                            col.go();
    	                       	} catch (Exception e){}

    	                        //ハイフン
    	                        try {
    	                            range = xyToRange((putSashiAddNoX-putSashiAddNoX/postNoDifX)+12.3f, (putSashiAddNoY-putSashiAddNoY/postNoDifY)+2.5f, putSashiPostWidth*imgRate, putSashiPostHeight*imgRate, HmConst.DM_SHIIRU.equals(this.pRegType1));
    	                            col.setSimpleColumn(range[0], range[1], range[2], range[3] ,0, Element.ALIGN_MIDDLE);
    	                            col.addText(new Chunk(sashPostNo.substring(3, 4), postFont));
    	                            col.go();
    	                       	} catch (Exception e){}

    	                        //4桁
    	                        try {
    	                            range = xyToRange((putSashiAddNoX-putSashiAddNoX/postNoDifX)+15.0f, (putSashiAddNoY-putSashiAddNoY/postNoDifY)+2.5f, putSashiPostWidth*imgRate, putSashiPostHeight*imgRate, HmConst.DM_SHIIRU.equals(this.pRegType1));
    	                            col.setSimpleColumn(range[0], range[1], range[2], range[3] ,0, Element.ALIGN_MIDDLE);
    	                            col.addText(new Chunk(sashPostNo.substring(4, 5), postFont));
    	                            col.go();
    	                       	} catch (Exception e){}
    	                        //5桁
    	                        try {
    	                            range = xyToRange((putSashiAddNoX-putSashiAddNoX/postNoDifX)+18.7f, (putSashiAddNoY-putSashiAddNoY/postNoDifY)+2.5f, putSashiPostWidth*imgRate, putSashiPostHeight*imgRate, HmConst.DM_SHIIRU.equals(this.pRegType1));
    	                            col.setSimpleColumn(range[0], range[1], range[2], range[3] ,0, Element.ALIGN_MIDDLE);
    	                            col.addText(new Chunk(sashPostNo.substring(5, 6), postFont));
    	                            col.go();
    	                       	} catch (Exception e){}
    	                        //6桁
    	                        try {
    	                            range = xyToRange((putSashiAddNoX-putSashiAddNoX/postNoDifX)+22.2f, (putSashiAddNoY-putSashiAddNoY/postNoDifY)+2.5f, putSashiPostWidth*imgRate, putSashiPostHeight*imgRate, HmConst.DM_SHIIRU.equals(this.pRegType1));
    	                            col.setSimpleColumn(range[0], range[1], range[2], range[3] ,0, Element.ALIGN_MIDDLE);
    	                            col.addText(new Chunk(sashPostNo.substring(6, 7), postFont));
    	                            col.go();
    	                       	} catch (Exception e){}
    	                        //7桁
    	                        try {
    	                            range = xyToRange((putSashiAddNoX-putSashiAddNoX/postNoDifX)+25.4f, (putSashiAddNoY-putSashiAddNoY/postNoDifY)+2.5f, putSashiPostWidth*imgRate, putSashiPostHeight*imgRate, HmConst.DM_SHIIRU.equals(this.pRegType1));
    	                            col.setSimpleColumn(range[0], range[1], range[2], range[3] ,0, Element.ALIGN_MIDDLE);
    	                            col.addText(new Chunk(sashPostNo.substring(7, 8), postFont));
    	                            col.go();
    	                       	} catch (Exception e){}

                    		}

                    	}
                    }
                    //ポストカード上部記載文字
                    if (!"2".equals(this.putPostCardStr)) {

                		// 太字をキャンセル　
                		cb.setTextRenderingMode(PdfContentByte.TEXT_RENDER_MODE_FILL);

                        BaseFont pf = BaseFont.createFont(hmProp.rPropStr(HmConst.HMMA_DM_GOTHICFONT), BaseFont.IDENTITY_H, BaseFont.EMBEDDED);
            			Font postCardFont = new Font(pf, 11, Font.NORMAL);
                        ColumnText col = new ColumnText(cb);
                        //(posX, posY, width, height)
                        float range[] = new float[4];
                        //横
                        if (!this.putPrintDest) {
                        	range = xyToRange((putFormY/2)-14, 6, 50, 10, HmConst.DM_SHIIRU.equals(this.pRegType1));
                        } else {
                        //縦
                        	range = xyToRange((putFormX/2)-14, 6, 50, 10, HmConst.DM_SHIIRU.equals(this.pRegType1));
                        }
                        col.setSimpleColumn(range[0], range[1], range[2], range[3] ,0, Element.ALIGN_MIDDLE);
                       	//「郵便はがき」
                        if ("0".equals(this.putPostCardStr)) {
                        	postCardFont.setColor(255, 0, 0);
                            col.addText(new Chunk("郵　便　は　が　き", postCardFont));
                       	//「Post Card」
                        } else if ("1".equals(this.putPostCardStr)) {
                            col.addText(new Chunk("ＰＯＳＴ ＣＡＲＤ", postCardFont));
                        }
                        col.go();
                        //太字を戻してやる
                        if (this.fontStyle == true) {
                    		// 文字の縁に線を引き擬似的に太字にする為、線のサイズを設定
                    		cb.setLineWidth(0.6f);
                    		// 太字
                    		cb.setTextRenderingMode(PdfContentByte.TEXT_RENDER_MODE_FILL_STROKE);
                    	} else {
                    		// 通常　
                    		cb.setTextRenderingMode(PdfContentByte.TEXT_RENDER_MODE_FILL);
                    	}
                    }

                    //テキストの出力
                    this.dMAtesakiLogic.setKokyakuDto(kokyakuDto);
                    this.dMAtesakiLogic.setPutTextDest(this.putTextDest);
                    this.dMAtesakiLogic.setPutPrintDest(this.putPrintDest);
                    this.dMAtesakiLogic.setPRegType1(this.pRegType1);
                    this.dMAtesakiLogic.setPutFormX(this.putFormX);
                    this.dMAtesakiLogic.setPutFormY(this.putFormY);
                    this.dMAtesakiLogic.setFontRate(fontRate);
                    this.dMAtesakiLogic.setPutAteAddHeight(this.putAteAddHeight);
                    this.dMAtesakiLogic.setPutAteAddWidth(this.putAteAddWidth);
                    this.dMAtesakiLogic.setPutAteHeight(this.putAteHeight);
                    this.dMAtesakiLogic.setPutAteWidth(this.putAteWidth);
                    this.dMAtesakiLogic.setPutFont(this.putFont);
                    this.dMAtesakiLogic.setPutKojinSyo(this.putKojinSyo);
                    this.dMAtesakiLogic.setPutKigyoSyo(this.putKigyoSyo);

                	// #602 宛名印刷改修 Add
//                	this.dMAtesakiLogic.setFontSettingScope(this.fontSettingScope);
                	this.dMAtesakiLogic.setPutFontSizeAteAddress(this.putFontSizeAteAddress);
                	this.dMAtesakiLogic.setPutFontSizeAte(this.putFontSizeAte);
                	this.dMAtesakiLogic.setPutTextAteAddress(this.putTextAteAddress);
                	this.dMAtesakiLogic.setPutTextAte(this.putTextAte);

                    if (putTextDest) {
                    //縦
                    	this.verticalTextForm(doc, cb, jpFont);
                    } else {
                    //横
                    	//印刷の種類①が宛名シール
                    	if (HmConst.DM_SHIIRU.equals(this.pRegType1)) {
                    		this.horizontalTextForm(doc, cb, jpFont, kCnt);
                    		kCnt++;
                    	} else {
                    		this.horizontalTextForm(doc, cb, jpFont, 0);
                    	}
                    }


            		//1ページに表示する顧客数
            		int page1KyaCnt = 1;
            		if (HmConst.DM_SHIIRU_10MEN.equals(this.dmLblCount)) {
            			// 1P 10件の場合
            			page1KyaCnt = 10;
            		} else if (HmConst.DM_SHIIRU_12MEN.equals(this.dmLblCount)) {
            			// 1P 12件の場合
            			page1KyaCnt = 12;
            		} else if (HmConst.DM_SHIIRU_14MEN.equals(this.dmLblCount)) {
            			// 1P 14件の場合
            			page1KyaCnt = 14;
            		} else if (HmConst.DM_SHIIRU_16MEN.equals(this.dmLblCount)) {
            			// 1P 16件の場合
            			page1KyaCnt = 16;
            		} else if (HmConst.DM_SHIIRU_15MEN_THREE.equals(this.dmLblCount)) {
            			// 1P 15件の場合
            			page1KyaCnt = 15;
            		} else if (HmConst.DM_SHIIRU_18MEN_THREE.equals(this.dmLblCount)) {
            			// 1P 18件の場合
            			page1KyaCnt = 18;
            		} else if (HmConst.DM_SHIIRU_21MEN_THREE.equals(this.dmLblCount)) {
            			// 1P 21件の場合
            			page1KyaCnt = 21;
            		} else if (HmConst.DM_SHIIRU_24MEN_THREE.equals(this.dmLblCount)) {
            			// 1P 24件の場合
            			page1KyaCnt = 24;
            		}

                    //改ページ
                    //印刷の種類①が宛名シールの場合は選択された枚数が印字されてから改ページ
                    if (HmConst.DM_SHIIRU.equals(this.pRegType1)) {
                    	if (kCnt == page1KyaCnt) {
                            //全件印刷しない場合はここで終了
                            if (!allPrint) {
                            	break;
                            }
                    		doc.newPage();
                    		kCnt = 0;
                    	}
                    } else {
                        //全件印刷しない場合はここで終了
                        if (!allPrint) {
                        	break;
                        }
                    	doc.newPage();
                    }
            	}
            }

            //ストリームに出力する前にdoc閉じないとpdfがエラーになる
        	if (doc != null) {
        		doc.close();
        	}

        	if (!this.blnOutPut) {
            	// ブラウザへのデータを送信
            	//(出力するコンテキストタイプにPDFを指定)。
            	response.setContentType("application/pdf");
            	response.setContentLength(byteout.size());
            	OutputStream out = response.getOutputStream();
            	out.write(byteout.toByteArray());
            	out.close();
            	// レスポンス出力が完了したことを通知する
            	final FacesContext context = FacesContext.getCurrentInstance();
            	context.responseComplete();
        	}

        } catch (Exception e){
	    	throw new SRuntimeException("Eapp0001", null, e);
        } finally {

        	try {
                if (fos != null) {
                	fos.close();
                }
        	} catch (IOException e) {
				// TODO: handle exception
			}
        }
	}

//	/**
//	 * 引数の顧客が除外対象ならばtrue
//	 * @param kokyakuDto
//	 * @return
//	 */
//	private boolean isExceptKokyaku(KokyakuDto kokyakuDto) {
//
//		if (this.mgExceptKokyakuItems == null) {
//			return false;
//		}
//        //宛先のレコード分繰り返す
//        for(KokyakuDto expKokyakuDto : (List<KokyakuDto>) this.mgExceptKokyakuItems) {
//        	if (expKokyakuDto.getKokyakuCd().equals(kokyakuDto.getKokyakuCd())) {
//        		return true;
//        	}
//        }
//        return false;
//	}
	/**
	 * テキスト縦の出力
	 *
	 * @param doc
	 * @param cb
	 * @param jpFont
	 * @param fontRate
	 * @param dmAtesaki
	 * @param dmSashidashinin
	 * @throws Exception
	 */
	private void verticalTextForm(Document doc, PdfContentByte cb, Font jpFont) throws Exception {

		VerticalText vt = new VerticalText(cb);
        float a = 1.0f;
        float aligin = 0;

        //X座標は左0、Y座標は下0
        if (putAtesaki) {
            //宛名出力
            jpFont.setSize(dMAtesakiLogic.getNameFontSize());
            //連名がある場合は表示位置を左にずらす
            float renPoint = 0;
            if (dMAtesakiLogic.getRenmeiCnt() > 0) {
            	renPoint = (dMAtesakiLogic.getRenmeiCnt()*(dMAtesakiLogic.getNameFontSize())) / 1.8f;
            }

            //テキスト表示位置
            aligin = dMAtesakiLogic.getNameStPoint(this.putAteTP, this.putAtesakiY, this.putAteHeight);
    		vt.setVerticalLayout(mmToPx(putAtesakiX+putAteWidth/2)+renPoint, mmToPx(aligin)-10, mmToPx(putAteHeight*a),
    				dMAtesakiLogic.getNameCol(), dMAtesakiLogic.getNameColSpace());
    		vt.addText(new Chunk(dMAtesakiLogic.getName(), jpFont));
    		vt.go();

            //宛先住所出力
            jpFont.setSize(dMAtesakiLogic.getAddressFontSize());
            //テキスト表示位置
            aligin = dMAtesakiLogic.getAddressStPoint(this.putAteAddTP, this.putAtesakiAddY, this.putAteAddHeight);
    		vt.setVerticalLayout(mmToPx(putAtesakiAddX+putAteAddWidth/2), mmToPx(aligin)-10, mmToPx(putAteAddHeight*a),
    				dMAtesakiLogic.getAddressCol(), dMAtesakiLogic.getAddressColSpace());
    		vt.addText(new Chunk(dMAtesakiLogic.getAddress(), jpFont));
    		vt.go();
        }

        if (putSashi) {



            //差出人出力
            jpFont.setSize(dMSashidashiLogic.getNameFontSize());
            //テキスト表示位置
            aligin = dMSashidashiLogic.getNameStPoint(this.putSashiTP, this.putSashiY, this.putSashiHeight);
    		vt.setVerticalLayout(mmToPx(putSashiX+putSashiWidth/2), mmToPx(aligin), mmToPx(putSashiHeight*a),
    				dMSashidashiLogic.getNameCol(), dMSashidashiLogic.getNameColSpace());
    		vt.addText(new Chunk(dMSashidashiLogic.getName(), jpFont));
    		vt.go();

            //差出人住所出力
            jpFont.setSize(dMSashidashiLogic.getAddressFontSize());
            //テキスト表示位置
            aligin = dMSashidashiLogic.getAddressStPoint(this.putSashiAddTP, this.putSashiAddY, this.putSashiAddHeight);
    		vt.setVerticalLayout(mmToPx(putSashiAddX+putSashiAddWidth/2), mmToPx(aligin), mmToPx(putSashiAddHeight*a),
    				dMSashidashiLogic.getAddressCol(), dMSashidashiLogic.getAddressColSpace());
    		vt.addText(new Chunk(dMSashidashiLogic.getAddress(), jpFont));
    		vt.go();
        }
	}

	/**
	 * テキスト横の出力
	 *
	 * @param doc
	 * @param cb
	 * @param jpFont
	 * @param labelp シールの印刷位置
	 * @param dmAtesaki
	 * @param dmSashidashinin
	 * @throws Exception
	 */
	private void horizontalTextForm(Document doc, PdfContentByte cb, Font jpFont,
			int labelp) throws Exception {

        ColumnText col = new ColumnText(cb);
        //(posX, posY, width, height)
        float range[] = new float[4];
        float a = 2.5f;
        float b = 2.0f;
        float aligin = 0;

    	float sheeruPosX = 0;
    	float sheeruPosY = 0;

    	//印刷の種類①が宛名シール場合、座標移動
    	if (HmConst.DM_SHIIRU.equals(this.pRegType1)) {

    		//総列数
    		int totalColumn = 2;
    		if(HmConst.DM_SHIIRU_15MEN_THREE.equals(this.dmLblCount)
    				|| HmConst.DM_SHIIRU_18MEN_THREE.equals(this.dmLblCount)
    				|| HmConst.DM_SHIIRU_21MEN_THREE.equals(this.dmLblCount)
    				|| HmConst.DM_SHIIRU_24MEN_THREE.equals(this.dmLblCount)){
    			totalColumn = 3;
    		}

    		//現在の列(1列目は0)
    		int column = labelp % totalColumn;
    		//現在の行(1行目は0)
    		int row = (labelp - column) / totalColumn;

    		//横座標の計算　左余白 + ( (シール横幅 + シール横間隔) * 現在の列)　※現在の列は0スタートなので1列目の場合0になるため、(シール横幅 + シール横間隔)は消える
    		sheeruPosX = this.hidariYohaku + ( (this.sheYoko + this.horizonSP) * column );
    		//縦座標の計算　上余白 + ( (シール縦幅 + シール縦間隔) * 現在の行)　※現在の行は0スタートなので1行目の場合0になるため、(シール縦幅 + シール縦間隔)は消える
    		sheeruPosY = this.ueYohaku + ( (this.sheTate + this.verticalSP) * row ) + 3;//全体的に3ミリくらい上にずれるので調整

    	}

        //X座標は左0、Y座標は下0
        if (putAtesaki) {

            //宛先住所出力
            jpFont.setSize(dMAtesakiLogic.getAddressFontSize());
            //テキスト表示位置
            aligin = dMAtesakiLogic.getAddressStPoint(this.putAteAddTP, this.putAtesakiAddX,this.putAteAddWidth);
            range = xyToRange(aligin+sheeruPosX, putAtesakiAddY+sheeruPosY, putAteAddWidth*b, putAteAddHeight*a, HmConst.DM_SHIIRU.equals(this.pRegType1));
            col.setSimpleColumn(range[0], range[1], range[2], range[3],
                                dMAtesakiLogic.getAddressColSpace(), Element.ALIGN_LEFT);
            col.addText(new Chunk(dMAtesakiLogic.getAddress(), jpFont));
            col.go();

            //宛名出力
            jpFont.setSize(dMAtesakiLogic.getNameFontSize());
            //連名がある場合は表示位置を上にずらす
            float renPoint = 0;

            // 2014/06/17 DEL hanzawa START
            // 連名がある場合と連名がない場合の混在パターンではやはり住所にかぶるため、基本連名有りの座標にて出力する。
//            if (dMAtesakiLogic.getRenmeiCnt() > 0) {
            // 2014/06/17 DEL hanzawa END
            	//2010/07/29 ikemoto 連名が3段になると住所にかぶるので幅を増やす
            	//renPoint = (dMAtesakiLogic.getRenmeiCnt()*(dMAtesakiLogic.getNameFontSize())) / 5.3f;
//            	renPoint = (dMAtesakiLogic.getRenmeiCnt()*(dMAtesakiLogic.getNameFontSize())) / 9.0f;
            	renPoint = (dMAtesakiLogic.getRenmeiCnt()*(dMAtesakiLogic.getNameFontSize())) / 12.0f;
                // 2014/06/17 DEL hanzawa START
//            }
                // 2014/06/17 DEL hanzawa END

            //2010/07/29 ikemoto シールかつ、住所が複数行有る場合は宛名の開始位置を下げる
            float addPoint = 0;
            if (HmConst.DM_SHIIRU.equals(this.pRegType1) && dMAtesakiLogic.getAddressCol() > 2) {
//            	addPoint = (dMAtesakiLogic.getAddressCol()*(dMAtesakiLogic.getAddressFontSize())) / 12.0f;
            	addPoint = (dMAtesakiLogic.getAddressCol()*(dMAtesakiLogic.getAddressFontSize())) / 9.0f;
            }

            //テキスト表示位置
            aligin = dMAtesakiLogic.getNameStPoint(this.putAteTP, this.putAtesakiX, this.putAteWidth);
            //mmで渡すとPxで返る。
            range = xyToRange(aligin+sheeruPosX, putAtesakiY-renPoint+addPoint+sheeruPosY, putAteWidth*b, (putAteHeight+renPoint)*a, HmConst.DM_SHIIRU.equals(this.pRegType1));

            col.setSimpleColumn(range[0], range[1], range[2], range[3],
                                dMAtesakiLogic.getNameColSpace(), Element.ALIGN_LEFT);

            col.addText(new Chunk(dMAtesakiLogic.getName(), jpFont));
            col.go();

        }
        if (putSashi) {
            //差出人出力
            jpFont.setSize(dMSashidashiLogic.getNameFontSize());
            //テキスト表示位置
            aligin = dMSashidashiLogic.getNameStPoint(this.putSashiTP, this.putSashiX, this.putSashiWidth);
            range = xyToRange(aligin+sheeruPosX, putSashiY+sheeruPosY, putSashiWidth*b, putSashiHeight*a, HmConst.DM_SHIIRU.equals(this.pRegType1));
            col.setSimpleColumn(range[0], range[1], range[2], range[3],
            					dMSashidashiLogic.getNameFontSize(), Element.ALIGN_LEFT);
            col.addText(new Chunk(dMSashidashiLogic.getName(), jpFont));
            col.go();
            //差出人住所出力
            jpFont.setSize(dMSashidashiLogic.getAddressFontSize());
            //テキスト表示位置
            aligin = dMSashidashiLogic.getAddressStPoint(this.putSashiAddTP, this.putSashiAddX, this.putSashiAddWidth);
            range = xyToRange(aligin+sheeruPosX, putSashiAddY+sheeruPosY, putSashiAddWidth*b, putSashiAddHeight*a, HmConst.DM_SHIIRU.equals(this.pRegType1));
            col.setSimpleColumn(range[0], range[1], range[2], range[3],
            					dMSashidashiLogic.getAddressColSpace(), Element.ALIGN_LEFT);
            col.addText(new Chunk(dMSashidashiLogic.getAddress(), jpFont));
            col.go();
        }
	}


	/**
	 * @param putAddNoX 設定する putAddNoX
	 */
	public void setPutAddNoX(float putAddNoX) {
		this.putAddNoX = putAddNoX;
	}

	/**
	 * @param putAddNoY 設定する putAddNoY
	 */
	public void setPutAddNoY(float putAddNoY) {
		this.putAddNoY = putAddNoY;
	}

	/**
	 * @param putAddWaku 設定する putAddWaku
	 */
// 20100401 Hamada Add Start
//	public void setPutAddWaku(Boolean putAddWaku) {
//		this.putAddWaku = putAddWaku;
//	}
	public void setPutAddWaku(String putAddWaku) {
		this.putAddWaku = putAddWaku;
	}
// 20100401 Hamada Add End
	/**
	 * @param putAteAddHeight 設定する putAteAddHeight
	 */
	public void setPutAteAddHeight(float putAteAddHeight) {
		this.putAteAddHeight = putAteAddHeight;
	}

	/**
	 * @param putAteAddWidth 設定する putAteAddWidth
	 */
	public void setPutAteAddWidth(float putAteAddWidth) {
		this.putAteAddWidth = putAteAddWidth;
	}

	/**
	 * @param putAteHeight 設定する putAteHeight
	 */
	public void setPutAteHeight(float putAteHeight) {
		this.putAteHeight = putAteHeight;
	}

	/**
	 * @param putAtesaki 設定する putAtesaki
	 */
	public void setPutAtesaki(Boolean putAtesaki) {
		this.putAtesaki = putAtesaki;
	}

	/**
	 * @param putAtesakiAddX 設定する putAtesakiAddX
	 */
	public void setPutAtesakiAddX(float putAtesakiAddX) {
		this.putAtesakiAddX = putAtesakiAddX;
	}

	/**
	 * @param putAtesakiAddY 設定する putAtesakiAddY
	 */
	public void setPutAtesakiAddY(float putAtesakiAddY) {
		this.putAtesakiAddY = putAtesakiAddY;
	}

	/**
	 * @param putAtesakiX 設定する putAtesakiX
	 */
	public void setPutAtesakiX(float putAtesakiX) {
		this.putAtesakiX = putAtesakiX;
	}

	/**
	 * @param putAtesakiY 設定する putAtesakiY
	 */
	public void setPutAtesakiY(float putAtesakiY) {
		this.putAtesakiY = putAtesakiY;
	}

	/**
	 * @param putAteWidth 設定する putAteWidth
	 */
	public void setPutAteWidth(float putAteWidth) {
		this.putAteWidth = putAteWidth;
	}

	/**
	 * @param putFont 設定する putFont
	 */
	public void setPutFont(String putFont) {
		this.putFont = putFont;
	}

	/**
	 * @param putFormX 設定する putFormX
	 */
	public void setPutFormX(float putFormX) {
		this.putFormX = putFormX;
	}

	/**
	 * @param putFormY 設定する putFormY
	 */
	public void setPutFormY(float putFormY) {
		this.putFormY = putFormY;
	}

	/**
	 * @param putKouHeight 設定する putKouHeight
	 */
	public void setPutKouHeight(float putKouHeight) {
		this.putKouHeight = putKouHeight;
	}

	/**
	 * @param putKouWidth 設定する putKouWidth
	 */
	public void setPutKouWidth(float putKouWidth) {
		this.putKouWidth = putKouWidth;
	}

	/**
	 * @param putKouX 設定する putKouX
	 */
	public void setPutKouX(float putKouX) {
		this.putKouX = putKouX;
	}

	/**
	 * @param putKouY 設定する putKouY
	 */
	public void setPutKouY(float putKouY) {
		this.putKouY = putKouY;
	}

	/**
	 * @param putPostHeight 設定する putPostHeight
	 */
	public void setPutPostHeight(float putPostHeight) {
		this.putPostHeight = putPostHeight;
	}

	/**
	 * @param putPostSp 設定する putPostSp
	 */
	public void setPutPostSp(Boolean putPostSp) {
		this.putPostSp = putPostSp;
	}

	/**
	 * @param putPostWidth 設定する putPostWidth
	 */
	public void setPutPostWidth(float putPostWidth) {
		this.putPostWidth = putPostWidth;
	}

	/**
	 * @param putPrintDest 設定する putPrintDest
	 */
	public void setPutPrintDest(Boolean putPrintDest) {
		this.putPrintDest = putPrintDest;
	}

	/**
	 * @param putSashi 設定する putSashi
	 */
	public void setPutSashi(Boolean putSashi) {
		this.putSashi = putSashi;
	}

	/**
	 * @param putSashiAddHeight 設定する putSashiAddHeight
	 */
	public void setPutSashiAddHeight(float putSashiAddHeight) {
		this.putSashiAddHeight = putSashiAddHeight;
	}

	/**
	 * @param putSashiAddWidth 設定する putSashiAddWidth
	 */
	public void setPutSashiAddWidth(float putSashiAddWidth) {
		this.putSashiAddWidth = putSashiAddWidth;
	}

	/**
	 * @param putSashiAddX 設定する putSashiAddX
	 */
	public void setPutSashiAddX(float putSashiAddX) {
		this.putSashiAddX = putSashiAddX;
	}

	/**
	 * @param putSashiAddY 設定する putSashiAddY
	 */
	public void setPutSashiAddY(float putSashiAddY) {
		this.putSashiAddY = putSashiAddY;
	}

	/**
	 * @param putSashiHeight 設定する putSashiHeight
	 */
	public void setPutSashiHeight(float putSashiHeight) {
		this.putSashiHeight = putSashiHeight;
	}

	/**
	 * @param putSashiWidth 設定する putSashiWidth
	 */
	public void setPutSashiWidth(float putSashiWidth) {
		this.putSashiWidth = putSashiWidth;
	}

	/**
	 * @param putSashiX 設定する putSashiX
	 */
	public void setPutSashiX(float putSashiX) {
		this.putSashiX = putSashiX;
	}

	/**
	 * @param putSashiY 設定する putSashiY
	 */
	public void setPutSashiY(float putSashiY) {
		this.putSashiY = putSashiY;
	}

	/**
	 * @param putTextDest 設定する putTextDest
	 */
	public void setPutTextDest(Boolean putTextDest) {
		this.putTextDest = putTextDest;
	}

	/**
	 * @param atesakiDataList 設定する atesakiDataList
	 */
	public void setAtesakiDataList(List<KokyakuDto> atesakiDataList) {
		this.atesakiDataList = atesakiDataList;
	}

	/**
	 * @param dmSenderDto 設定する dmSenderDto
	 */
	public void setDmSenderDto(DmSenderDto dmSenderDto) {
		this.dmSenderDto = dmSenderDto;
	}

	/**
	 * @param mgExceptKokyakuItems 設定する mgExceptKokyakuItems
	 */
	public void setMgExceptKokyakuItems(List<KokyakuDto> mgExceptKokyakuItems) {
		this.mgExceptKokyakuItems = mgExceptKokyakuItems;
	}

	/**
	 * @param allPrint 設定する allPrint
	 */
	public void setAllPrint(boolean allPrint) {
		this.allPrint = allPrint;
	}

	/**
	 * @param regType1 設定する pRegType1
	 */
	public void setPRegType1(String regType1) {
		pRegType1 = regType1;
	}

	/**
	 * @param regType2 設定する pRegType2
	 */
	public void setPRegType2(String regType2) {
		pRegType2 = regType2;
	}

	/**
	 * @param strLblCount 設定する strLblCount
	 */
	public void setDmLblCount(String strLblCount) {
		dmLblCount = strLblCount;
	}


	/**
	 * @param horizonSP 設定する horizonSP
	 */
	public void setHorizonSP(float horizonSP) {
		this.horizonSP = horizonSP;
	}

	/**
	 * @param verticalSP 設定する verticalSP
	 */
	public void setVerticalSP(float verticalSP) {
		this.verticalSP = verticalSP;
	}

//	/**
//	 * @param fontSettingScope 設定する fontSettingScope
//	 */
//	public void setFontSettingScope(String fontSettingScope) {
//		this.fontSettingScope = fontSettingScope;
//	}

	/**
	 * @param putFontSizeAtePost 設定する putFontSizeAtePost
	 */
	public void setPutFontSizeAtePost(BigDecimal putFontSizeAtePost) {
		this.putFontSizeAtePost = putFontSizeAtePost;
	}

	/**
	 * @param putFontSizeAteAddress 設定する putFontSizeAteAddress
	 */
	public void setPutFontSizeAteAddress(BigDecimal putFontSizeAteAddress) {
		this.putFontSizeAteAddress = putFontSizeAteAddress;
	}

	/**
	 * @param putTextAteAddress 設定する putTextAteAddress
	 */
	public void setPutTextAteAddress(String putTextAteAddress) {
		this.putTextAteAddress = putTextAteAddress;
	}

	/**
	 * @param putTextAte 設定する putTextAte
	 */
	public void setPutTextAte(String putTextAte) {
		this.putTextAte = putTextAte;
	}

	/**
	 * @param putTextSashiAddress 設定する putTextSashiAddress
	 */
	public void setPutTextSashiAddress(String putTextSashiAddress) {
		this.putTextSashiAddress = putTextSashiAddress;
	}

	/**
	 * @param putTextSashi 設定する putTextSashi
	 */
	public void setPutTextSashi(String putTextSashi) {
		this.putTextSashi = putTextSashi;
	}

	/**
	 * @param putFontSizeAte 設定する putFontSizeAte
	 */
	public void setPutFontSizeAte(BigDecimal putFontSizeAte) {
		this.putFontSizeAte = putFontSizeAte;
	}

	/**
	 * @param putFontSizeSashiPost 設定する putFontSizeSashiPost
	 */
	public void setPutFontSizeSashiPost(BigDecimal putFontSizeSashiPost) {
		this.putFontSizeSashiPost = putFontSizeSashiPost;
	}

	/**
	 * @param putFontSizeSashiAddress 設定する putFontSizeSashiAddress
	 */
	public void setPutFontSizeSashiAddress(BigDecimal putFontSizeSashiAddress) {
		this.putFontSizeSashiAddress = putFontSizeSashiAddress;
	}

	/**
	 * @param putFontSizeSashi 設定する putFontSizeSashi
	 */
	public void setPutFontSizeSashi(BigDecimal putFontSizeSashi) {
		this.putFontSizeSashi = putFontSizeSashi;
	}

	/**
	 * @param putAteAddTP 設定する putAteAddTP
	 */
	public void setPutAteAddTP(String putAteAddTP) {
		this.putAteAddTP = putAteAddTP;
	}

	/**
	 * @param putAteTP 設定する putAteTP
	 */
	public void setPutAteTP(String putAteTP) {
		this.putAteTP = putAteTP;
	}

	/**
	 * @param hidariYohaku 設定する hidariYohaku
	 */
	public void setHidariYohaku(float hidariYohaku) {
		this.hidariYohaku = hidariYohaku;
	}

	/**
	 * @param migiYohaku 設定する migiYohaku
	 */
	public void setMigiYohaku(float migiYohaku) {
		this.migiYohaku = migiYohaku;
	}

	/**
	 * @param sheTate 設定する sheTate
	 */
	public void setSheTate(float sheTate) {
		this.sheTate = sheTate;
	}

	/**
	 * @param sheYoko 設定する sheYoko
	 */
	public void setSheYoko(float sheYoko) {
		this.sheYoko = sheYoko;
	}

	/**
	 * @param shitaYohaku 設定する shitaYohaku
	 */
	public void setShitaYohaku(float shitaYohaku) {
		this.shitaYohaku = shitaYohaku;
	}

	/**
	 * @param ueYohaku 設定する ueYohaku
	 */
	public void setUeYohaku(float ueYohaku) {
		this.ueYohaku = ueYohaku;
	}

	/**
	 * @param putSashiTP 設定する putSashiTP
	 */
	public void setPutSashiTP(String putSashiTP) {
		this.putSashiTP = putSashiTP;
	}

	/**
	 * @param putSashiAddTP 設定する putSashiAddTP
	 */
	public void setPutSashiAddTP(String putSashiAddTP) {
		this.putSashiAddTP = putSashiAddTP;
	}

	/**
	 * @param putSashiAddNoX 設定する putSashiAddNoX
	 */
	public void setPutSashiAddNoX(float putSashiAddNoX) {
		this.putSashiAddNoX = putSashiAddNoX;
	}

	/**
	 * @param putSashiAddNoY 設定する putSashiAddNoY
	 */
	public void setPutSashiAddNoY(float putSashiAddNoY) {
		this.putSashiAddNoY = putSashiAddNoY;
	}

	/**
	 * @param putSashiPostHeight 設定する putSashiPostHeight
	 */
	public void setPutSashiPostHeight(float putSashiPostHeight) {
		this.putSashiPostHeight = putSashiPostHeight;
	}

	/**
	 * @param putSashiPostWidth 設定する putSashiPostWidth
	 */
	public void setPutSashiPostWidth(float putSashiPostWidth) {
		this.putSashiPostWidth = putSashiPostWidth;
	}
// 20100401 Hamada Add Start
	/**
	 * @param omoteUra 設定する omoteUra
	 */
	public void setOmoteUra(Integer omoteUra) {
		this.omoteUra = omoteUra;
	}
// 20100401 Hamada Add End

	/**
	 * @param fontStyle 設定する fontStyle
	 */
	public void setFontStyle(boolean fontStyle) {
		this.fontStyle = fontStyle;
	}


	/**
	 * @param blnOutPut 設定する blnOutPut
	 */
	public void setBlnOutPut(boolean blnOutPut) {
		this.blnOutPut = blnOutPut;
	}

	/**
	 * @param strPdfFilePath 設定する strPdfFilePath
	 */
	public void setStrPdfFilePath(String strPdfFilePath) {
		this.strPdfFilePath = strPdfFilePath;
	}

	/**
	 * @param setIntIndex 設定する setIntIndex
	 */
	public void setIntIndex(Integer intIndex) {
		this.intIndex = intIndex;
	}

	/**
	 * @return putPostCardStr
	 */
	public String getPutPostCardStr() {
		return putPostCardStr;
	}

	/**
	 * @param putPostCardStr 設定する putPostCardStr
	 */
	public void setPutPostCardStr(String putPostCardStr) {
		this.putPostCardStr = putPostCardStr;
	}

	/**
	 * @return putSheeruKyaku
	 */
	public String getPutSheeruKyaku() {
		return putSheeruKyaku;
	}

	/**
	 * @param putSheeruKyaku 設定する putSheeruKyaku
	 */
	public void setPutSheeruKyaku(String putSheeruKyaku) {
		this.putSheeruKyaku = putSheeruKyaku;
	}

	/**
	 * @param putKigyoSyo 設定する putKigyoSyo
	 */
	public void setPutKigyoSyo(String putKigyoSyo) {
		this.putKigyoSyo = putKigyoSyo;
	}

	/**
	 * @param putKojinSyo 設定する putKojinSyo
	 */
	public void setPutKojinSyo(String putKojinSyo) {
		this.putKojinSyo = putKojinSyo;
	}

}
