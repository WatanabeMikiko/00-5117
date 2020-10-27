/**
 *
 */
package jp.co.groony.hm.web.hmma.logic;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import javax.swing.text.html.parser.ParserDelegator;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.PopDesignDto;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.hm.web.hmma.hmma011.Hmma011Util;
import jp.co.groony.hm.web.hmma.hmma011.PopUpLoadImgDto;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Image;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.PdfWriter;



/**
 * POP作成共通ロジック
 * @author ikemoto
 *
 */
public class POPPDFLogic extends PDFLogic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * POPデザインテーブル共通DTO
	 */
	public PopDesignDto popDesignDto;

	/**
	 * 画像アップロードtempフォルダー
	 */
	public String imageTmpFolder;

	/**
	 * hm_dataパス
	 */
	public String hmDataPath;

	/**
	 * アップロード画像
	 */
	public HashMap<String, PopUpLoadImgDto> upLoadImageList = new HashMap<String, PopUpLoadImgDto>();

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * PDFへの出力
	 * @return
	 */
	public void exec() throws Exception {

		//
		this.imgRate = 64.0f / 96.0f;

//        //出力用のStreamをインスタンス化
//        ByteArrayOutputStream byteout = new ByteArrayOutputStream();

    	//画像縦サイズ
    	wakuY = toPdfScale(this.popDesignDto.getPdSizeY().floatValue());
    	//画像横サイズ
    	wakuX = toPdfScale(this.popDesignDto.getPdSizeX().floatValue());
		Document doc = new Document(new Rectangle(0, 0, wakuX, wakuY), 0, 0, 0, 0);

        //アウトプットストリームをPDFWriterに設定。
        //PdfWriter pdfwriter = PdfWriter.getInstance(doc, byteout);
		String pf = hmDataPath + File.separator + "pop" + File.separator + imageTmpFolder;
		GrFile.makeDirectory(pf);
        PdfWriter pdfwriter = PdfWriter.getInstance(doc, new FileOutputStream(pf + File.separator + "pop.pdf"));

        // 2010/06/30 hamada add
		// pdfをブラウザに表示する時に1ページを全体表示するようにパラメーター指定
        pdfwriter.setViewerPreferences(PdfWriter.PageLayoutSinglePage);

        //文章の出力を開始。
        doc.open();

        HmProp hmProp = new HmProp();
		String wFilePath =
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.POP_IMG_FOLDER_NAME + File.separator +
			popDesignDto.getPcNo() + File.separator + popDesignDto.getPdImage();
        Image backImg = Image.getInstance(wFilePath);
        backImg.scalePercent(imgRate*100f);
        backImg.setAlignment(Element.ALIGN_MIDDLE);
        //画像の場合、移動すると移動距離に比例して右下へずれが大きくなるので-mmToPxX(putKouX)/imageDifで補正
        backImg.setAbsolutePosition(0, 0);
        doc.add(backImg);

        /*
        PdfContentByte cb = pdfwriter.getDirectContent();
        ColumnText col = new ColumnText(cb);
    	Font jpFont = new Font(BaseFont.createFont("KozMinPro-Regular", "UniJIS-UCS2-HW-H", BaseFont.NOT_EMBEDDED));
        jpFont.setSize(13);
        //テキスト表示位置
        float range[] = new float[4];
        range = xyToRange(toPdfScale(0), toPdfScale(0));
        col.setSimpleColumn(range[0], range[1], range[2], range[3],
       					0, Element.ALIGN_TOP);
        col.addText(new Chunk("A", jpFont));
        col.go();
		*/

        //アップロード画像のソート
        List<String> keyList = this.sortZIndex(this.upLoadImageList);

        for (Iterator ite = keyList.iterator(); ite.hasNext();) {
        	String ikey = (String)ite.next();
        	PopUpLoadImgDto imgDto = this.upLoadImageList.get(ikey);

        	//表示位置から余白を引く
        	/*
        	imgDto.setPosX(imgDto.getPosX()-HmConst.POP_PAPER_POS_X);
        	imgDto.setPosY(imgDto.getPosY()-HmConst.POP_PAPER_POS_Y);
        	*/
        	//画像
        	if (GrStr.isBlank(imgDto.getUserComment())) {

        		int up;
        		Image upImg;
        		float floHeight = 0f;

        		if (imgDto.getImgBaseDeskRatioPath() != null) {
        			up = imgDto.getImgBaseDeskRatioPath().indexOf("hm_data");
        			upImg = Image.getInstance(
        					hmDataPath +
        					imgDto.getImgBaseDeskRatioPath().substring(up+7, imgDto.getImgBaseDeskRatioPath().length()));
        			floHeight = (float)(imgDto.getHeight());

        		} else if (imgDto.getImgBaseDeskPath() != null) {
        			up = imgDto.getImgBaseDeskPath().indexOf("hm_data");
        			upImg = Image.getInstance(
        					hmDataPath +
        					imgDto.getImgBaseDeskPath().substring(up+7, imgDto.getImgBaseDeskPath().length()));
        			floHeight = (float)(imgDto.getBaseHeight());
        		} else {
        			up = imgDto.getImgSrc().indexOf("hm_data");
        			upImg = Image.getInstance(
        					hmDataPath +
        					imgDto.getImgSrc().substring(up+7, imgDto.getImgSrc().length()));
        			floHeight = (float)(imgDto.getHeight());
        		}
                upImg.scalePercent(imgRate*100f);
                upImg.setAlignment(Element.ALIGN_MIDDLE);
                //画像の場合、移動すると移動距離に比例して右下へずれが大きくなるので-mmToPxX(putKouX)/imageDifで補正
               	upImg.setAbsolutePosition(toPdfScale((float)imgDto.getPosX()-2), wakuY-toPdfScale((float)(floHeight+imgDto.getPosY()-4f)));
                doc.add(upImg);
        	} else {
        	//テキスト

        		//htmlの修正
        		String popUserComment = Hmma011Util.sepStyleAttr(imgDto.getUserComment());

                //最大のフォントサイズを取得する
        		BufferedReader br = new BufferedReader(new StringReader(popUserComment));
        		ParserDelegator pd = new ParserDelegator();
        		POPLineFontSizeParserCallback lfcb = new POPLineFontSizeParserCallback();
        		pd.parse(br, lfcb, true);
        		//最大フォントサイズとテキストのレングスから画像のサイズを決定する
        		br = new BufferedReader(new StringReader(popUserComment));
        		pd = new ParserDelegator();
        		POPTxtImgSizeParserCallback tscb = new POPTxtImgSizeParserCallback(
        				lfcb.getMaxFontSize(), lfcb.getMaxFontSizeName(), lfcb.getZenkakuInLine(), imgDto.isTateFlg(),
        				imgDto.getPutFont());
        		tscb.setRequest(this.request);
        		pd.parse(br, tscb, true);

                //テキストの出力
        		br = new BufferedReader(new StringReader(popUserComment));
        		pd = new ParserDelegator();
        		POPTxtOutPutParserCallback icb = new POPTxtOutPutParserCallback(pdfwriter, wakuX, wakuY,
        				(int)toPdfScale((float)tscb.getCurrentX()), (int)toPdfScale((float)tscb.getCurrentY()),
        				toPdfScale((float)imgDto.getPosX()), toPdfScale((float)imgDto.getPosY()),
        				lfcb.getMaxFontSize(), lfcb.getMaxFontSizeName(), lfcb.getZenkakuInLine(), imgDto.isTateFlg(),
        				imgDto.getPutFont());
        		icb.setRequest(this.request);
        		pd.parse(br, icb, true);
//        		icb.go();

        		//テキスト出力中にエラーが発生した場合は終了
        		if (icb.getExp() != null) {
        			throw icb.getExp();
        		}
        	}
        }

        // 出力を終了します。
        doc.close();

        // ブラウザへのデータを送信
        //(出力するコンテキストタイプにPDFを指定)。
        //response.setContentType("application/pdf");
        //response.setContentLength(byteout.size());
        //OutputStream out = response.getOutputStream();
        //out.write(byteout.toByteArray());
        //out.close();
	}

	/**
	 * zIndexで並び替えたキーを返す
	 * @param val
	 * @return
	 */
	protected List<String> sortZIndex(HashMap<String, PopUpLoadImgDto> upLoadImageList) {

		List<String> keyList = new ArrayList<String>();

		Set keys = upLoadImageList.keySet();
        Iterator iterator = keys.iterator();

        while(iterator.hasNext()){
        	String ikey = (String)iterator.next();
        	keyList.add(ikey);
        }

        for (int i=0; i < keyList.size()-1; i++) {

    		for (int j=keyList.size()-1; j > i; j--) {

    			Integer zIndexA = upLoadImageList.get(keyList.get(j)).getZIndex();
    			Integer zIndexB = upLoadImageList.get(keyList.get(j-1)).getZIndex();

    			if(zIndexA < zIndexB){
    			  String w = (String)keyList.get(j);
    			  keyList.set(j, (String)keyList.get(j-1));
    			  keyList.set(j-1, w);
    			}
    		}
        }

		return keyList;
	}

	/**
	 * 画面サイズの調整
	 * @param val
	 * @return
	 */
	public float toPdfScale(float val) {

		return val*this.imgRate;
	}

	/**
	 * @param imageTmpFolder 設定する imageTmpFolder
	 */
	public void setImageTmpFolder(String imageTmpFolder) {
		this.imageTmpFolder = imageTmpFolder;
	}

	/**
	 * @param popDesignDto 設定する popDesignDto
	 */
	public void setPopDesignDto(PopDesignDto popDesignDto) {
		this.popDesignDto = popDesignDto;
	}

	/**
	 * @param upLoadImageList 設定する upLoadImageList
	 */
	public void setUpLoadImageList(HashMap<String, PopUpLoadImgDto> upLoadImageList) {
		this.upLoadImageList = upLoadImageList;
	}

	/**
	 * @param hmDataPath 設定する hmDataPath
	 */
	public void setHmDataPath(String hmDataPath) {
		this.hmDataPath = hmDataPath;
	}

}
