/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma056;

import java.io.File;
import java.io.IOException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.web.hmma.HmmaLogic;
import jp.co.groony.util.GrFile;

/**
 * 掲示板　スーパークラス
 * @author hamada
 *
 */
public class Hmma056Logic extends HmmaLogic {
	
/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* メンバ										*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	
	/**
	 * アップロード画像のURLを返す
	 */
	public String getUpLoadImgUrl(String imageTmpFolder, String upfn) throws IOException {
		
		return this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) + 
			HmConst.GADGET_CD_BBS + "/" +
			imageTmpFolder + "/" +
			upfn;
	}
	
	/**
	 * アップロード画像の物理パスを返す
	 */
	public String getUpLoadImgDeskPath(String imageTmpFolder, String upfn) throws IOException {

		/*
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator + 
			HmConst.BBS_DATA_TEMP_FOLDER_NAME + File.separator +
			imageTmpFolder;
		*/
		String dir = imageTmpFolder;
		
		//ディレクトリの作成
		GrFile.makeDirectory(dir);
		
		return dir + File.separator + upfn;
	}    	
	
//	/**
//	 * 画像の伸縮
//	 * 
//	 * @param wFilePath
//	 * @param scale
//	 * @throws IOException
//	 */
//	public void RescalerByDrawImage(String wFilePath, int scale) throws IOException, InterruptedException {
//		int width = 1;
//		int height = 1;
//		
//		File orgImageFile = new File( wFilePath );
//		BufferedImage orgImage = ImageIO.read(orgImageFile);
//    	
//        BufferedImage org = ImageIO.read(new File(wFilePath));
//        
//		width = (int)(orgImage.getWidth()*((double)scale/100));
//		height = (int)(orgImage.getHeight()*((double)scale/100));
//		
//        BufferedImage dst = rescale(org, width, height);
//        
//        GrFile.del(wFilePath);
//        ImageIO.write(dst, "png", new File(wFilePath));
//        Thread.sleep( 1000 );
//    }	
//	
//	/**
//	 * 画像の伸縮
//	 * 
//	 * @param org
//	 * @param width
//	 * @param height
//	 * @return
//	 */
//    public BufferedImage rescale(BufferedImage org, int width, int height) {
//        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
//        Graphics2D g = (Graphics2D)image.getGraphics();
// 
//        g.drawImage(org, 0, 0, width, height, null);
//        g.dispose();
//        return image;
//    }	
    
}
