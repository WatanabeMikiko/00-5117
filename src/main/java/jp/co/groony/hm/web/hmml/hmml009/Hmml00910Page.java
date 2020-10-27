/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * 担当スタッフ画像ファイル転送
 */
package jp.co.groony.hm.web.hmml.hmml009;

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
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.util.GrFile;

import org.seasar.teeda.extension.annotation.scope.PageScope;

/**
 * 担当スタッフ画像ファイルを指定サイズ以下に縮小して転送
 * 担当スタッフ画像：73 x 110 以下
 *
 * @author abe
 */
public class Hmml00910Page extends HmmlPage {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 出力元データのパス
	 */
	@PageScope
	public String dataPath;

	/**
	 * 画像の最大幅
	 */
	private static final Integer MAX_WIDTH_IMAGE_PIXEL = 73;
	private static final Integer MAX_HEIGHT_IMAGE_PIXEL = 110;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return Class
	 * @throws IOException
	 */
	public Class<?> initialize() throws IOException {

		String imagePath = this.hmProp.rPropStr( HmConst.HM_DATA_ROOTDIR_PROPKEY ) + File.separator  + dataPath;

		// 画像の存在チェック
		if(!GrFile.isExistFile(imagePath)){
			return null;
		}

		// 画像を取得
		BufferedImage orgImage = ImageIO.read(new File(imagePath));
		Integer orgWidth = orgImage.getWidth();
		Integer orgHeight = orgImage.getHeight();

		Integer width = orgWidth;
		Integer height = orgHeight;
		if(MAX_WIDTH_IMAGE_PIXEL < orgWidth || MAX_HEIGHT_IMAGE_PIXEL < orgHeight) {
			if((orgWidth - MAX_WIDTH_IMAGE_PIXEL) < (orgHeight - MAX_HEIGHT_IMAGE_PIXEL)) {
				height = MAX_HEIGHT_IMAGE_PIXEL;
				width = (MAX_HEIGHT_IMAGE_PIXEL  * orgWidth) / orgHeight;
			} else {
				height = (MAX_WIDTH_IMAGE_PIXEL * orgHeight) / orgWidth;
				width = MAX_WIDTH_IMAGE_PIXEL;
			}
		}

		BufferedImage resizeImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

		resizeImage.getGraphics().drawImage(orgImage.getScaledInstance(width, height, Image.SCALE_AREA_AVERAGING), 0, 0, width, height, null);

		this.response.setContentType("image/jpeg");
		OutputStream out = response.getOutputStream();

		ImageOutputStream imageStream = ImageIO.createImageOutputStream(out);
		ImageWriter writer = null;
		Iterator<ImageWriter> it = ImageIO.getImageWritersByFormatName("jpeg");
		writer = it.next();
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
