/**
 * 
 */
package jp.co.groony.hm.web.hmmk.hmmk009;

import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.util.Iterator;
import java.util.Locale;

import javax.faces.context.FacesContext;
import javax.imageio.IIOImage;
import javax.imageio.ImageIO;
import javax.imageio.ImageWriteParam;
import javax.imageio.ImageWriter;
import javax.imageio.plugins.jpeg.JPEGImageWriteParam;
import javax.imageio.stream.ImageOutputStream;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.web.hmmk.HmmkPage;
import jp.co.groony.util.GrFile;

import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * 画像ファイルを適正サイズに縮小してクライアントへ転送する
 * @author shirokawa
 */
public class Hmmk00900Page extends HmmkPage {
	
	/**
	 * 出力元データのパス
	 */
	@PageScope
	public String dataPath;
	
	/**
	 * 画像の最大幅
	 */
	private static final Integer IMAGE_MAX_WIDTH = 200;
	
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() throws IOException {
		
		String imagePath = 
			this.hmProp.rPropStr( HmConst.HM_DATA_ROOTDIR_PROPKEY ) + 
			File.separator  +
			dataPath;
		
		//画像の存在チェック
		if(!GrFile.isExistFile(imagePath)){
			return null;
		}
		
		//画像を取得
		BufferedImage orgImage = ImageIO.read(new File(imagePath));
		
		//縮小後サイズ計算
		Integer width = 0;
		Integer height = 0;
		if(IMAGE_MAX_WIDTH < orgImage.getWidth()){
			//横を指定サイズにして縦を同じ倍率で縮小する
			width = IMAGE_MAX_WIDTH;
			height = new BigDecimal(orgImage.getHeight() * Double.valueOf(IMAGE_MAX_WIDTH)).divide(new BigDecimal(orgImage.getWidth()), BigDecimal.ROUND_HALF_EVEN).intValue();
		}else{
			//そのまま
			width = orgImage.getWidth();
			height = orgImage.getHeight();
		}
		
		BufferedImage resizeImage = new BufferedImage(width, height,BufferedImage.TYPE_INT_RGB);
		
		resizeImage.getGraphics().drawImage(
				orgImage.getScaledInstance(width, height, Image.SCALE_AREA_AVERAGING),
				0, 0, width, height, null);
		
		this.response.setContentType("image/jpeg");
		OutputStream out = response.getOutputStream();
		
		ImageOutputStream imageStream = ImageIO.createImageOutputStream(out);
		ImageWriter writer = null;
		Iterator it = (Iterator) ImageIO.getImageWritersByFormatName("jpeg");
		writer = (ImageWriter) it.next();
		writer.setOutput(imageStream);
		JPEGImageWriteParam jpgWriter = new JPEGImageWriteParam(Locale.getDefault());
		jpgWriter.setCompressionMode(ImageWriteParam.MODE_EXPLICIT);
		jpgWriter.setCompressionQuality(1f);
		writer.write(null, new IIOImage(resizeImage, null, null), jpgWriter);
		imageStream.flush();
		writer.dispose();
		imageStream.close();
		
		out.close();
		
		// レスポンス出力が完了したことを通知する
		final FacesContext context = FacesContext.getCurrentInstance();
		context.responseComplete();
		
		return null;
	}
	
}
