package jp.co.groony.hm.web.hmmk.hmmk009;

import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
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
 * 画像ファイルを212×200に縮小してクライアントへ転送する（電子カルテ画像用）
 * @author shirokawa
 */
public class Hmmk00910Page extends HmmkPage {
	
	/**
	 * 出力元データのパス
	 */
	@PageScope
	public String dataPath;
	
	/**
	 * 画像の幅
	 */
	private static final Integer IMAGE_WIDTH = 212;
	/**
	 * 画像の最大幅
	 */
	private static final Integer IMAGE_HEIGHT = 200;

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
		
		BufferedImage resizeImage = new BufferedImage(IMAGE_WIDTH, IMAGE_HEIGHT,BufferedImage.TYPE_INT_RGB);
		
		resizeImage.getGraphics().drawImage(
				orgImage.getScaledInstance(IMAGE_WIDTH, IMAGE_HEIGHT, Image.SCALE_AREA_AVERAGING),
				0, 0, IMAGE_WIDTH, IMAGE_HEIGHT, null);
		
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
