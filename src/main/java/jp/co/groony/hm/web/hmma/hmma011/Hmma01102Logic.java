/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma011;


import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.StringReader;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import javax.imageio.ImageIO;
import javax.swing.text.html.parser.ParserDelegator;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.PopDataDto;
import jp.co.groony.hm.dto.PopDataPartsDto;
import jp.co.groony.hm.web.hmma.logic.POPLineFontSizeParserCallback;
import jp.co.groony.hm.web.hmma.logic.POPTxtImgParserCallback;
import jp.co.groony.hm.web.hmma.logic.POPTxtImgSizeParserCallback;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;

/**
 * POPデザイン一覧画面
 * @author ikemoto
 *
 */
public class Hmma01102Logic extends Hmma011Logic {

	/**
	 * アップロード画像チェック
	 * @param  ページクラス
	 */
	public void validateData(final Hmma01102Page page)
	throws SRuntimeException{
		//アップロード画像ファイルのヴァリデーション
		if(null != page.uploadedFile){
			String upfileName = GrFile.getFileName(page.uploadedFile.getName());
			//アップロードファイル種別チェック
			if(!GrFile.isImageFile(upfileName, false)){
	    		Object[] args = { upfileName };
	    		throw new SRuntimeException("Wapp0004", args);
			}
		}
	}

	/**
	 * 追加画像がデザイン画像のサイズを超えているかチェックする
	 * @param pdSizeY
	 * @param pdSizeX
	 * @param pdDispRate
	 * @param wFilePath
	 * @return
	 */
	public boolean IsImageSizeOver(
			boolean textFlg, double pdSizeY, double pdSizeX, double pdDispRate, String wFilePath)
	throws Exception {

		double sizeRate = 1.0f;
		//テキストならばデザイン画像より多少大きなサイズを許す（テキストの場合は余白が大きいため）
		if (textFlg) {
			sizeRate = 0.8f;
		}
		File orgImageFile = new File( wFilePath );
		BufferedImage orgImage = ImageIO.read(orgImageFile);

    	//imgの縦幅
    	if (orgImage.getHeight()*sizeRate > pdSizeY*pdDispRate) {
    		return true;
    	}
    	//imgの横幅
    	if (orgImage.getWidth()*sizeRate > pdSizeX*pdDispRate) {
    		return true;
    	}

    	return false;
	}

	/**
	 * ファイル名に画像サイズを追加する
	 * @param wFilePath
	 * @return
	 */
	public String setSizeToFileName(String wFilePath) throws Exception {

		File orgImageFile = new File( wFilePath );
		BufferedImage orgImage = ImageIO.read(orgImageFile);

		//ファイル名
		String fname = wFilePath.substring(wFilePath.lastIndexOf("fn"), wFilePath.length());
		fname = fname.replaceAll("\\.", orgImage.getHeight() + "-" + orgImage.getWidth() + ".");

		String newPath = wFilePath.substring(0, wFilePath.lastIndexOf(File.separator)) + File.separator + fname;
		GrFile.rename(wFilePath, newPath);

    	return fname;
	}

	/**
	 * ファイル名に画像サイズを追加する
	 * @param wFilePath
	 * @return
	 */
	public String setSizeToFileNameCustom(String wFilePath) throws Exception {

		File orgImageFile = new File( wFilePath );
		BufferedImage orgImage = ImageIO.read(orgImageFile);

		//ファイル名
		String fname = wFilePath.substring(wFilePath.lastIndexOf("fn"), wFilePath.length());
		fname = fname.substring(0,fname.indexOf("image")+5) + fname.substring(fname.lastIndexOf("."),fname.length());
		fname = fname.replaceAll("\\.", orgImage.getHeight() + "-" + orgImage.getWidth() + ".");

		String newPath = wFilePath.substring(0, wFilePath.lastIndexOf(File.separator)) + File.separator + fname;
		GrFile.rename(wFilePath, newPath);

    	return fname;
	}


	/**
	 * コピー元のパス[srcPath]から、コピー先のパス[destPath]へ
	 * ファイルのコピーを行います。
	 * コピー処理にはFileChannel#transferToメソッドを利用します。
	 * 尚、コピー処理終了後、入力・出力のチャネルをクローズします。
	 * @param srcPath    コピー元のパス
	 * @param destPath    コピー先のパス
	 * @throws IOException    何らかの入出力処理例外が発生した場合
	 */
	public void copyTransfer(String srcPath, String destPath)
	    throws IOException {

	    FileChannel srcChannel = new
	        FileInputStream(srcPath).getChannel();
	    FileChannel destChannel = new
	        FileOutputStream(destPath).getChannel();
	    try {
	        srcChannel.transferTo(0, srcChannel.size(), destChannel);
	    } finally {
	        srcChannel.close();
	        destChannel.close();
	    }

	}



	/**
	 * テキスト画像の生成
	 * @param page
	 * @throws Exception
	 */
	public void createTxtImg(final Hmma01102Page page, boolean tateFlg, String wFilePath) throws Exception {

		//htmlの修正
		String popUserComment = Hmma011Util.sepStyleAttr(page.popUserComment);

        //最大のフォントサイズを取得する
		BufferedReader br = new BufferedReader(new StringReader(popUserComment));
		ParserDelegator pd = new ParserDelegator();
		POPLineFontSizeParserCallback lfcb = new POPLineFontSizeParserCallback();
		pd.parse(br, lfcb, true);
		//最大フォントサイズとテキストのレングスから画像のサイズを決定する
		br = new BufferedReader(new StringReader(popUserComment));
		pd = new ParserDelegator();
		POPTxtImgSizeParserCallback tscb = new POPTxtImgSizeParserCallback(
				lfcb.getMaxFontSize(), lfcb.getMaxFontSizeName(), lfcb.getZenkakuInLine(), tateFlg, page.putFont);
		pd.parse(br, tscb, true);

        //テキストの出力
		br = new BufferedReader(new StringReader(popUserComment));
		pd = new ParserDelegator();
		POPTxtImgParserCallback icb = new POPTxtImgParserCallback((int)tscb.getCurrentX(), (int)tscb.getCurrentY(),
				lfcb.getMaxFontSize(), lfcb.getMaxFontSizeName(), lfcb.getZenkakuInLine(), tateFlg, page.putFont);
		icb.setRequest(page.request);
		pd.parse(br, icb, true);

		icb.getGraphics().dispose();
		//テキスト出力中にエラーが発生した場合は終了
		if (icb.getExp() != null) {
			throw icb.getExp();
		}
		//ファイルの出力
        ImageIO.write(icb.getImage(), "png", new File(wFilePath));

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

	/**
	 * データ番号・パーツ番号のクリア
	 * @param  ページクラス
	 */
	public void clearPopNo(Hmma01102Page page) {

		HashMap<String, PopUpLoadImgDto> upLoadImageList = page.upLoadImageList;

		//データ番号のクリア
		page.pdtNo = null;

		//パーツ番号のクリア
		Set keys = upLoadImageList.keySet();
		Iterator iterator =  keys.iterator();

        while(iterator.hasNext()){

        	String ikey = (String)iterator.next();
        	PopUpLoadImgDto imgDto = upLoadImageList.get(ikey);

    		imgDto.setPptNo(null);
        }
	}

	/**
	 * POPデータの登録
	 * @param  ページクラス
	 */
	public void savePopData(Hmma01102Page page) throws IOException {

		HansokuUserDto haUserDto = page.getHansokuUserDto();
		HashMap<String, PopUpLoadImgDto> upLoadImageList = page.upLoadImageList2;
		HashMap<String, PopUpLoadImgDto> deleteImageList = page.deleteImageList;
		HashMap<String, PopDataPartsDto> popDataPartsList = page.popDataPartsList;
    	PopDataDto popDataDto;
    	PopDataPartsDto popDataPartsDto;

    	String ikey;
    	PopUpLoadImgDto imgDto;

		//POPデータの登録
		if (null == page.pdtNo) {

			popDataDto = new PopDataDto();

			popDataDto.setPcNo(page.pcNo);
			popDataDto.setPdNo(page.pdNo);
			popDataDto.setCompanyCd(haUserDto.getCompanyCd());
			popDataDto.setPdtName(page.pdtName);
			popDataDto.setRegUser(haUserDto.getHaUserId());
			popDataDto.setRegDate(GrDate.getSysTimestamp());
			popDataDto.setUpdUser(haUserDto.getHaUserId());
			popDataDto.setTimestamp(GrDate.getSysTimestamp());

			this.insPopData(popDataDto);

			popDataDto.setPdtNo(popDataDao.getCurrvalPdtNoSeq());
			page.pdtNo = popDataDto.getPdtNo();
			page.popDataDto = popDataDto;
		} else {
			//削除されている場合の対応
			Integer popDatacnt= popDataDao.selectCntById(page.pcNo, page.pdNo, page.pdtNo);
			if (popDatacnt == 0) {
				throw new SRuntimeException( "Eapp1113" );
			}
		}
		//ゴミ箱に捨てたPOPデータパーツの削除
		Set keys = deleteImageList.keySet();
        Iterator iterator = keys.iterator();

        while(iterator.hasNext()){

        	ikey = (String)iterator.next();
        	imgDto = deleteImageList.get(ikey);
        	popDataPartsDto = popDataPartsList.get(ikey);

    		if (!page.saveAsFlag &&
    				null != popDataPartsDto && null != popDataPartsDto.getPptNo()) {

    			this.delPopDataParts(popDataPartsDto);
        		popDataPartsList.remove(ikey);
    		}

        	//ファイル削除
    		if (imgDto != null) {
       			if (!imgDto.getImgDeskPath().equals(GrStr.nullChanged(imgDto.getImgDeskPath(),""))) {
       				if (!imgDto.getImgDeskPath().equals(GrStr.nullChanged(imgDto.getImgBaseDeskRatioPath(),""))) {
       					GrFile.del(imgDto.getImgDeskPath());
        			}
    			}
       			if (popDataPartsDto != null && popDataPartsDto.getPptNo() != null) {
       				popDataPartsDao.deleteBypptNo(popDataPartsDto.getPcNo(), popDataPartsDto.getPdNo(), popDataPartsDto.getPdtNo(), popDataPartsDto.getPptNo());
       			}
    		}
        }
        //deleteImageList.clear();

		//POPデータパーツの登録
		keys = upLoadImageList.keySet();
        iterator = keys.iterator();

        while(iterator.hasNext()){

        	ikey = (String)iterator.next();
        	imgDto = upLoadImageList.get(ikey);

        	//2010/10/05 ikemoto 更新時、upLoadImageListに入ってるDTOのpptNoがnullになっている
        	//PopUpLoadImgDto srcDto = page.upLoadImageList.get(imgDto.getImgId());
    		Set srcKeys = page.upLoadImageList.keySet();
            Iterator srcIterator = srcKeys.iterator();

            while(srcIterator.hasNext()){

            	String srcKey = (String)srcIterator.next();
            	PopUpLoadImgDto srcDto = page.upLoadImageList.get(srcKey);

    	        if (srcDto != null && srcDto.getImgBase().equals(imgDto.getImgBase())) {
    	        	imgDto.setPptNo(srcDto.getPptNo());
    	        	//更新時に試用するDTOが存在するればキーを変更
    	        	if (page.popDataPartsList.get(srcKey) != null) {
    	        		ikey = srcKey;
    	        	}
    	        	break;
    	        }
            }

    		if (null == imgDto.getPptNo()) {

	        	popDataPartsDto = new PopDataPartsDto();

	        	popDataPartsDto.setPcNo(page.pcNo);
	        	popDataPartsDto.setPdNo(page.pdNo);
	        	popDataPartsDto.setPdtNo(page.pdtNo);

	        	int sCnt = 0;
	        	int eCnt = 0;
	        	if (imgDto.getImgBaseDeskRatioPath() != null) {
		        	sCnt = imgDto.getImgBaseDeskRatioPath().lastIndexOf("fn");
		        	eCnt = imgDto.getImgBaseDeskRatioPath().length();
	        		popDataPartsDto.setFileName(imgDto.getImgBaseDeskRatioPath().substring(sCnt, eCnt));
	        	} else if (imgDto.getImgBaseDeskPath() != null) {
		        	sCnt = imgDto.getImgBaseDeskPath().lastIndexOf("fn");
		        	eCnt = imgDto.getImgBaseDeskPath().length();
	        		popDataPartsDto.setFileName(imgDto.getImgBaseDeskPath().substring(sCnt, eCnt));
	        	} else {
	        		sCnt = imgDto.getImgDeskPath().lastIndexOf("fn");
		        	eCnt = imgDto.getImgDeskPath().length();
	        		popDataPartsDto.setFileName(imgDto.getImgDeskPath().substring(sCnt, eCnt));
	        	}
	        	popDataPartsDto.setPosX(imgDto.getPosX());
	        	popDataPartsDto.setPosY(imgDto.getPosY());
	        	popDataPartsDto.setUserComment(imgDto.getUserComment());
	        	popDataPartsDto.setPutFont(imgDto.getPutFont());
	        	popDataPartsDto.setTateFlg(imgDto.isTateFlg());
	        	popDataPartsDto.setZIndex(imgDto.getZIndex());
	        	popDataPartsDto.setRegUser(haUserDto.getHaUserId());
	        	popDataPartsDto.setRegDate(GrDate.getSysTimestamp());
	        	popDataPartsDto.setUpdUser(haUserDto.getHaUserId());
	        	popDataPartsDto.setTimestamp(GrDate.getSysTimestamp());

	        	this.insPopDataParts(popDataPartsDto);

	        	popDataPartsDto.setPptNo(popDataPartsDao.getCurrvalPptNoSeq());
	        	imgDto.setPptNo(popDataPartsDto.getPptNo());
    		} else {
    			//2010/10/07 ikemoto
    			/*
        		Set tmpKeys = page.popDataPartsList.keySet();
                Iterator tmpIterator = tmpKeys.iterator();

                while(tmpIterator.hasNext()){

                	PopDataPartsDto tmpDto = page.popDataPartsList.get((String)tmpIterator.next());

        	        if (tmpDto != null && tmpDto.getImgBase().equals(imgDto.getImgBase())) {
        	        	imgDto.setPptNo(srcDto.getPptNo());
        	        	//更新時に試用するDTOが存在するればキーを変更
        	        	if (page.popDataPartsList.get(srcKey) != null) {
        	        		ikey = srcKey;
        	        	}
        	        	break;
        	        }
                }
				*/

	        	popDataPartsDto = page.popDataPartsList.get(GrFile.getNoExtencionFileName(imgDto.getImgBase()));

	        	popDataPartsDto.setPosX(imgDto.getPosX());
	        	popDataPartsDto.setPosY(imgDto.getPosY());
	        	popDataPartsDto.setUserComment(imgDto.getUserComment());
	        	popDataPartsDto.setPutFont(imgDto.getPutFont());
	        	popDataPartsDto.setTateFlg(imgDto.isTateFlg());
	        	popDataPartsDto.setZIndex(imgDto.getZIndex());
	        	popDataPartsDto.setUpdUser(haUserDto.getHaUserId());

	        	this.updPopDataParts(popDataPartsDto);
    		}
        	page.popDataPartsList.put(ikey, popDataPartsDto);
        }


        while(iterator.hasNext()){

        	ikey = (String)iterator.next();
        	imgDto = deleteImageList.get(ikey);
        	popDataPartsDto = popDataPartsList.get(ikey);

    		if (!page.saveAsFlag &&
    				null != popDataPartsDto && null != popDataPartsDto.getPptNo()) {

    			this.delPopDataParts(popDataPartsDto);
        		popDataPartsList.remove(ikey);
    		}

        	//ファイル削除
    		if (imgDto != null) {
       			if (!imgDto.getImgDeskPath().equals(GrStr.nullChanged(imgDto.getImgDeskPath(),""))) {
       				if (!imgDto.getImgDeskPath().equals(GrStr.nullChanged(imgDto.getImgBaseDeskRatioPath(),""))) {
       					GrFile.del(imgDto.getImgDeskPath());
        			}
    			}
    		}
        }
        deleteImageList.clear();

		return;

        }

	/**
	 * POPパーツファイルを保存フォルダへコピー
	 * ※保存フォルダは再作成されます。
	 * @param  ページクラス
	 * @throws IOException
	 */
	public void copyPopPartsFile(final Hmma01102Page page) throws IOException {

		HansokuUserDto haUserDto = page.getHansokuUserDto();

		//保存フォルダ再作成
		String toDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			haUserDto.getCompanyCd() + File.separator +
			HmConst.POP_IMG_FOLDER_NAME + File.separator +
			page.pdtNo.toString();
		GrFile.del(toDir);
		GrFile.makeDirectory(toDir);

		//コピー元（テンプレートの登録画像パス）
		String fromDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.POP_IMG_FOLDER_NAME + File.separator +
			page.imageTmpFolder;

		//pop.pdfファイルの削除
		GrFile.del(fromDir + File.separator + "pop.pdf");

//		int i = page.popDataPartsList.size();
//
//		List<PopDataPartsDto> popDataPartsList =
//			this.popDataPartsDao.selectByPdtNo(page.pcNo, page.pdNo, page.pdtNo);

		/*
		// 部品画像のコピー
		for( PopDataPartsDto popDataPartsDto : popDataPartsList ) {
			GrFile.copyFile(fromDir + File.separator + popDataPartsDto.getFileName(), toDir + File.separator + popDataPartsDto.getFileName());
		}
		//サムネイルのコピー
		GrFile.copyFile(fromDir + File.separator + HmConst.POP_THUMBNAIL_FILE_NAME, toDir + File.separator + HmConst.POP_THUMBNAIL_FILE_NAME);
		*/

		//コピー
		GrFile.copyDirectory(fromDir, toDir);

		return;
	}

	/**
	 * POPデータ・POPデータパーツを削除
	 * @param  ページクラス
	 * @throws IOException
	 */
	public void deletePopData(final Hmma01102Page page) {

//		HashMap<String, PopDataPartsDto> popDataPartsList = page.popDataPartsList;

		//POPデータの削除
		if (null != page.pdtNo) {

			this.delPopData(page.popDataDto);
		}

//cascadeしているので削除不用
//		//POPデータパーツの削除
//		Set keys = popDataPartsList.keySet();
//        Iterator iterator = keys.iterator();
//
//        while(iterator.hasNext()){
//
//        	String ikey = (String)iterator.next();
//        	PopDataPartsDto popDataPartsDto = popDataPartsList.get(ikey);
//
//    		if (null != popDataPartsDto.getPptNo()) {
//    			this.delPopDataParts(popDataPartsDto);
//    		}
//        }

		return;
	}

	/**
	 * POPデータフォルダを削除
	 * @param  ページクラス
	 * @throws IOException
	 */
	public void deletePopPartsFolder(final Hmma01102Page page) throws IOException {

		HansokuUserDto haUserDto = page.getHansokuUserDto();

		//保存フォルダ
		String delDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			haUserDto.getCompanyCd() + File.separator +
			HmConst.POP_IMG_FOLDER_NAME + File.separator +
			page.pdtNo.toString();
		GrFile.del(delDir);

		return;
	}

	/**
	 * POPデータの読み込み
	 * @param  ページクラス
	 * @throws IOException
	 */
	public void loadPopData(Hmma01102Page page) throws Exception {

		HansokuUserDto haUserDto = page.getHansokuUserDto();

		page.imageTmpFolder = "temp" + "/" +
			GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + "_" +
			page.getHansokuUserDto().getCompanyCd() + "_" +
			page.getHansokuUserDto().getHaUserId() + "_" +
			GrStr.getRandomStr();

		//コピー元（保存フォルダ）
		String fromDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			haUserDto.getCompanyCd() + File.separator +
			HmConst.POP_IMG_FOLDER_NAME + File.separator +
			page.pdtNo.toString();

		//コピー先（テンプレートの登録画像パス）
		String toDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.POP_IMG_FOLDER_NAME + File.separator +
			page.imageTmpFolder;

		//コピー
		GrFile.makeDirectory(toDir);
		GrFile.copyDirectory(fromDir, toDir);

		page.popDataDto = this.popDataDao.selectById(page.pcNo, page.pdNo, page.pdtNo);

		List<PopDataPartsDto> popDataPartsList =
			this.popDataPartsDao.selectByPdtNo(page.pcNo, page.pdNo, page.pdtNo);

		Iterator iterator =  popDataPartsList.iterator();

        while(iterator.hasNext()){

        	PopDataPartsDto popDataPartsDto = (PopDataPartsDto)iterator.next();

        	String upfn = popDataPartsDto.getFileName();

			//アップロード画像のデータを保存
			PopUpLoadImgDto imgDto = this.toPopUpLoadImgDto(page.imageTmpFolder, upfn, upfn);
			imgDto.setPptNo(popDataPartsDto.getPptNo());
			imgDto.setPosX(popDataPartsDto.getPosX());
			imgDto.setPosY(popDataPartsDto.getPosY());
			imgDto.setUserComment(popDataPartsDto.getUserComment());
			imgDto.setPutFont(popDataPartsDto.getPutFont());
			imgDto.setTateFlg(popDataPartsDto.isTateFlg());
			imgDto.setZIndex(popDataPartsDto.getZIndex());
			page.upLoadImageList.put(imgDto.getImgId(), imgDto);
        	page.popDataPartsList.put(imgDto.getImgId(), popDataPartsDto);
        }

		//現在までにアップロードされた画像のURLをカンマ区切りで表示
		page.arreyimageUrl = page.hmma01102Logic.getImgUrlStr(page.upLoadImageList);
		//現在までにアップロードされた画像のIDと表示位置をカンマ区切りで表示
		page.arreyimageData = page.hmma01102Logic.getImgDataStr(page.upLoadImageList);

		return;
	}

	/**
	 * サーバのフォルダサイズチェック
	 * @param  ページクラス
	 * @param  最大容量
	 * @param  別に保存フラグ（true：別に保存、false：保存）
	 * @throws IOException
	 */
	public boolean checkFolderSize(Hmma01102Page page, Integer folderMaxSize, boolean saveAsFlag) throws IOException {

		HansokuUserDto haUserDto = page.getHansokuUserDto();

		//データ保存先フォルダの容量
		String saveFolder =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			haUserDto.getCompanyCd() + File.separator +
			HmConst.POP_IMG_FOLDER_NAME;

		long saveFolderSize = GrFile.getFileSize(saveFolder);

		//既に保存されているデータの容量
		long saveDataSizeBefore = 0;
		if (saveAsFlag == false) {
			saveDataSizeBefore = GrFile.getFileSize(saveFolder + File.separator + page.pdtNo.toString());
		}

		//保存するデータの容量
		String saveDataFolder =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.POP_IMG_FOLDER_NAME + File.separator +
			page.imageTmpFolder;

		long saveDataSizeAfter = GrFile.getFileSize(saveDataFolder);

		long folderSize = saveFolderSize - saveDataSizeBefore + saveDataSizeAfter;

		if (folderSize > folderMaxSize * 1048576 ) {
			return true;
		}

		return false;
	}

	/**
	 * 画像を追加した場合、ZIndexを振り直す。
	 * @param  追加した画像のID
	 * @param  アップロード画像DTOリスト
	 * @param  文字列フラグ（true：文字列、false：画像）
	 * @throws IOException
	 */
	public void sortZIndex(String imgId, HashMap<String, PopUpLoadImgDto> upLoadImageList, boolean txtimageFlg) {

		String[] sortUpimgId = new String[upLoadImageList.size()-1];

    	String ikey;
    	PopUpLoadImgDto imgDto;
    	PopUpLoadImgDto imgDtoW;

    	upLoadImageList.get(imgId).setZIndex(upLoadImageList.size());

    	int idx = 0;
    	Set keys = upLoadImageList.keySet();
    	Iterator iterator = keys.iterator();
        while(iterator.hasNext()){
        	ikey = (String)iterator.next();
        	if (imgId.equals(ikey)) {
        		continue;
        	}
        	sortUpimgId[idx] = ikey;
        	idx++;
        }

        for (int i=0; i < sortUpimgId.length-1; i++) {

    		for (int j=sortUpimgId.length-1; j > i; j--) {
    	  	Integer zIndexA = upLoadImageList.get(sortUpimgId[j]).getZIndex();
    	  	Integer zIndexB = upLoadImageList.get(sortUpimgId[j-1]).getZIndex();

				if(zIndexA < zIndexB){
					String w = sortUpimgId[j];
					sortUpimgId[j] = sortUpimgId[j-1];
					sortUpimgId[j-1] = w;
				}
    		}
        }


	    Integer zIndex = 1;
        for (int i=0; i < sortUpimgId.length; i++) {

	    	ikey = sortUpimgId[i];
	    	imgDto = upLoadImageList.get(ikey);
	    	if (!txtimageFlg && ikey.indexOf("txtimage") != -1) {
	    		imgDtoW = upLoadImageList.get(imgId);
	    		imgDtoW.setZIndex(zIndex);
	    		zIndex++;
	    		txtimageFlg = true;
	    	}
	    	imgDto.setZIndex(zIndex);
	    	zIndex++;
	    }
	}


	/**
	 * 画像を追加した場合、ZIndexを振り直す。
	 * @param  追加した画像のID
	 * @param  アップロード画像DTOリスト
	 * @param  文字列フラグ（true：文字列、false：画像）
	 * @throws IOException
	 */
	public void sortZIndexPdf(String imgId, HashMap<String, PopUpLoadImgDto> upLoadImageList, boolean txtimageFlg) {

		String[] sortUpimgId = new String[upLoadImageList.size()-1];

    	String ikey;
    	PopUpLoadImgDto imgDto;
    	PopUpLoadImgDto imgDtoW;

    	upLoadImageList.get(imgId).setZIndex(upLoadImageList.size());

    	int idx = 0;
    	Set keys = upLoadImageList.keySet();
    	Iterator iterator = keys.iterator();
        while(iterator.hasNext()){
        	ikey = (String)iterator.next();
        	if (imgId.equals(ikey)) {
        		continue;
        	}
        	sortUpimgId[idx] = ikey;
        	idx++;
        }

        for (int i=0; i < sortUpimgId.length-1; i++) {

    		for (int j=sortUpimgId.length-1; j > i; j--) {
    	  	Integer zIndexA = upLoadImageList.get(sortUpimgId[j]).getZIndex();
    	  	Integer zIndexB = upLoadImageList.get(sortUpimgId[j-1]).getZIndex();

				if(zIndexA < zIndexB){
					String w = sortUpimgId[j];
					sortUpimgId[j] = sortUpimgId[j-1];
					sortUpimgId[j-1] = w;
				}
    		}
        }


	    Integer zIndex = 1;
        for (int i=0; i < sortUpimgId.length; i++) {

	    	ikey = sortUpimgId[i];
	    	imgDto = upLoadImageList.get(ikey);
//	    	if (!txtimageFlg && ikey.indexOf("txtimage") != -1) {
	    		imgDtoW = upLoadImageList.get(imgId);
	    		imgDtoW.setZIndex(zIndex);
	    		zIndex++;
	    		txtimageFlg = true;
//	    	}
	    	imgDto.setZIndex(zIndex);
	    	zIndex++;
	    }
	}


	/**
	 * 画像のDTO取得
	 * @param upLoadImageList
	 * @param editImageInfo
	 * @return
	 */
	public PopUpLoadImgDto getImageDto(HashMap<String, PopUpLoadImgDto> upLoadImageList, String editImageInfo) {
		PopUpLoadImgDto imgDto = null;
    	if (!GrStr.isBlank(editImageInfo)) {
    		String[] imgS = editImageInfo.split(",");
    		imgDto = upLoadImageList.get(imgS[0]);
		}
		return imgDto;
	}

	// 20100411 Hamada Add Start
	/**
	 * 画像の文字列取得
	 * @param upLoadImageList
	 * @param editImageInfo
	 * @return
	 */
	public String getTextToImage(Hmma01102Page page, HashMap<String, PopUpLoadImgDto> upLoadImageList, String editImageInfo) {
		String ret = "";
    	if (!GrStr.isBlank(editImageInfo)) {
    		String[] imgS = editImageInfo.split(",");
    		PopUpLoadImgDto imgDto = this.getImageDto(upLoadImageList, editImageInfo);
    		if (imgDto != null) {
    			// 座標保持
    			page.dblBeforPosX = (new Double(imgS[1]));
    			page.dblBeforPosY = (new Double(imgS[2]));
    			// 画像の座標更新
    			imgDto.setPosX(new Double(imgS[1]));
    			imgDto.setPosY(new Double(imgS[2]));
    			// タグ付き文字列取得
    			ret = upLoadImageList.get(imgS[0]).getUserComment();
    		}
		}
		return ret;
	}
	// 20100411 Hamada Add End

	public String getUploadFilePath(Hmma01102Page page, HashMap<String, PopUpLoadImgDto> upLoadImageList, String editImageInfo, Integer intMode) {
		String ret = "";

    	if (!GrStr.isBlank(editImageInfo)) {
    		String[] imgS = editImageInfo.split(",");

    		PopUpLoadImgDto imgDto = upLoadImageList.get(imgS[0]);
    		if (imgDto != null) {
    			// 座標保持
    			page.dblBeforPosX = (new Double(imgS[1]));
    			page.dblBeforPosY = (new Double(imgS[2]));
    			// 画像の座標更新
    			imgDto.setPosX(new Double(imgS[1]));
    			imgDto.setPosY(new Double(imgS[2]));
    			// path取得
    			if (intMode==0) {
        			ret = upLoadImageList.get(imgS[0]).getImgBaseDeskPath();
    				ret = ret.substring(ret.lastIndexOf("fn"), ret.length());
    				ret = ret.substring(0, ret.lastIndexOf("image")+5) + ret.substring(ret.lastIndexOf("."), ret.length());
    			} else if (intMode==1) {
        			ret = upLoadImageList.get(imgS[0]).getImgBaseDeskPath();
        			ret = ret.substring(ret.lastIndexOf("fn"), ret.length());
    			} else if (intMode==2) {
        			ret = upLoadImageList.get(imgS[0]).getImgDeskPath();

        			if (ret != null ) {
        				ret = ret.substring(ret.lastIndexOf("fn"), ret.length());
        			} else {
            			ret = upLoadImageList.get(imgS[0]).getImgBaseDeskPath();
            			ret = ret.substring(ret.lastIndexOf("fn"), ret.length());
        			}
    			} else {
        			ret = upLoadImageList.get(imgS[0]).getImgBase();


    			}
    		}
		}
		return ret;
	}


	public String getUploadFilePath2(Hmma01102Page page, HashMap<String, PopUpLoadImgDto> upLoadImageList, String editImageInfo, Integer intMode) {
		String ret = "";

    	if (!GrStr.isBlank(editImageInfo)) {
    		String[] imgS = editImageInfo.split(":");

    		imgS[0] = imgS[0].substring(0,imgS[0].indexOf("."));

    		PopUpLoadImgDto imgDto = upLoadImageList.get(imgS[0]);
    		if (imgDto != null) {
    			// 座標保持
    			page.dblBeforPosX = (new Double(imgS[1]));
    			page.dblBeforPosY = (new Double(imgS[2]));
    			// 画像の座標更新
    			imgDto.setPosX(new Double(imgS[1]));
    			imgDto.setPosY(new Double(imgS[2]));
    			// path取得
    			if (intMode==0) {
        			ret = upLoadImageList.get(imgS[0]).getImgBaseDeskPath();
    				ret = ret.substring(ret.lastIndexOf("fn"), ret.length());
    				ret = ret.substring(0, ret.lastIndexOf("image")+5) + ret.substring(ret.lastIndexOf("."), ret.length());
    			} else if (intMode==1) {
        			ret = upLoadImageList.get(imgS[0]).getImgBaseDeskPath();
        			ret = ret.substring(ret.lastIndexOf("fn"), ret.length());
    			} else if (intMode==2) {
        			ret = upLoadImageList.get(imgS[0]).getImgDeskPath();

        			if (ret != null ) {
        				ret = ret.substring(ret.lastIndexOf("fn"), ret.length());
        			} else {
            			ret = upLoadImageList.get(imgS[0]).getImgBaseDeskPath();
            			ret = ret.substring(ret.lastIndexOf("fn"), ret.length());
        			}
    			} else {
        			ret = upLoadImageList.get(imgS[0]).getImgBase();


    			}
    		}
		}
		return ret;
	}


	/**
	 * 画像の伸縮
	 *
	 * @param wFilePath
	 * @param scale
	 * @throws IOException
	 */
	public void RescalerByDrawImageCustom(String wFilePath, int intWidth, int intHeight) throws IOException, InterruptedException {
		int width = 1;
		int height = 1;

//		File orgImageFile = new File( wFilePath );
//		BufferedImage orgImage = ImageIO.read(orgImageFile);

        BufferedImage org = ImageIO.read(new File(wFilePath));

//		width = (int)(orgImage.getWidth()*((double)scale/100));
//		height = (int)(orgImage.getHeight()*((double)scale/100));

		width = (int)intWidth;
		height = (int)intHeight;

        BufferedImage dst = this.hmCommonLogic.rescale(org, width, height);

        GrFile.del(wFilePath);
        ImageIO.write(dst, "png", new File(wFilePath));
        Thread.sleep( 1000 );
    }
}
