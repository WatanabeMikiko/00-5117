package jp.co.groony.hm.web.hmma.logic;

import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.image.AffineTransformOp;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.Iterator;
import java.util.List;

import javax.imageio.ImageIO;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.hm.web.hmma.hmma011.PopUpLoadImgDto;
import jp.co.groony.util.GrFile;

/**
 * POPサムネイル作成共通ロジック
 * @author kakuta
 *
 */
public class POPThumbnailLogic extends POPPDFLogic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
//	/**
//	 *  サーブレッドコンテキスト
//	 */
//	protected ServletContext sc;
//	/**
//	 * POPデザインテーブル共通DTO
//	 */
//	public PopDesignDto popDesignDto;
//
//	/**
//	 * 画像アップロードtempフォルダー
//	 */
//	public String imageTmpFolder;
//
//	/**
//	 * hm_dataパス
//	 */
//	public String hmDataPath;
//
//	/**
//	 * アップロード画像
//	 */
//	public HashMap<String, PopUpLoadImgDto> upLoadImageList = new HashMap<String, PopUpLoadImgDto>();

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * サムネイル出力
	 * @return
	 */
	public void exec() throws Exception {

		BufferedImage readImage = null;

        int ip = popDesignDto.getImageUrl().indexOf("img");

        HmProp hmProp = new HmProp();
		String wFilePath =
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.POP_IMG_FOLDER_NAME + File.separator +
			popDesignDto.getPcNo() + File.separator + popDesignDto.getPdImage();
		readImage = ImageIO.read(new File(wFilePath));

    	Graphics2D gr = readImage.createGraphics();

        //アップロード画像のソート
        List<String> keyList = this.sortZIndex(this.upLoadImageList);

        for (Iterator ite = keyList.iterator(); ite.hasNext();) {
        	String ikey = (String)ite.next();
        	PopUpLoadImgDto imgDto = this.upLoadImageList.get(ikey);

        	//表示位置から余白を引く
        	double posX = imgDto.getPosX();
        	double posY = imgDto.getPosY();

        	BufferedImage partsImg;
        	if (imgDto.getImgBaseDeskRatioPath() != null) {
        		partsImg = ImageIO.read(new File(imgDto.getImgBaseDeskRatioPath()));
        	} else if (imgDto.getImgBaseDeskPath() != null) {
        		partsImg = ImageIO.read(new File(imgDto.getImgBaseDeskPath()));
        	} else {
        		partsImg = ImageIO.read(new File(imgDto.getImgDeskPath()));
        	}
        	gr.drawImage(partsImg, null, (int)posX, (int)posY);
        }

        gr.dispose();

		//スケール取得
		double scale = this.getScale(readImage.getWidth(), readImage.getHeight());

		AffineTransformOp atOp = new AffineTransformOp(AffineTransform.getScaleInstance(scale, scale), null);

		//縮小
		BufferedImage writeImage = new BufferedImage(
					(int)(readImage.getWidth() * scale),
					(int)(readImage.getHeight() * scale),
					readImage.getType());

		atOp.filter(readImage, writeImage);

		String pf = hmDataPath + File.separator + "pop" + File.separator + imageTmpFolder;
		GrFile.makeDirectory(pf);
		ImageIO.write(writeImage, "png", new File(pf + File.separator + HmConst.POP_THUMBNAIL_FILE_NAME));
	}

	/**
	 * スケールを取得する。
	 * @param width
	 * @param height
	 * @return スケール
	 */
	private double getScale(int width, int height) {

		double scaleWidth = 150 / (double)width;
		double scaleHeight = 150 / (double)height;
		double scale = 0;

		if (scaleWidth < scaleHeight) {
			scale = scaleWidth;
		} else {
			scale = scaleHeight;
		}

		return scale;
	}
//
//	/**
//	 * @param sc 設定する sc
//	 */
//	public void setSc(ServletContext sc) {
//		this.sc = sc;
//	}
//
//	/**
//	 * @param imageTmpFolder 設定する imageTmpFolder
//	 */
//	public void setImageTmpFolder(String imageTmpFolder) {
//		this.imageTmpFolder = imageTmpFolder;
//	}
//
//	/**
//	 * @param popDesignDto 設定する popDesignDto
//	 */
//	public void setPopDesignDto(PopDesignDto popDesignDto) {
//		this.popDesignDto = popDesignDto;
//	}
//
//	/**
//	 * @param upLoadImageList 設定する upLoadImageList
//	 */
//	public void setUpLoadImageList(HashMap<String, PopUpLoadImgDto> upLoadImageList) {
//		this.upLoadImageList = upLoadImageList;
//	}
//
//	/**
//	 * @param hmDataPath 設定する hmDataPath
//	 */
//	public void setHmDataPath(String hmDataPath) {
//		this.hmDataPath = hmDataPath;
//	}
}
