/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma011;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

import javax.imageio.ImageIO;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.PopDataDao;
import jp.co.groony.hm.dao.PopDataPartsDao;
import jp.co.groony.hm.dao.PopDesignDao;
import jp.co.groony.hm.dto.PopDataDto;
import jp.co.groony.hm.dto.PopDataPartsDto;
import jp.co.groony.hm.dto.PopDesignDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * POP共通ロジック
 * @author ikemoto
 *
 */
public class Hmma011Logic extends HmmaLogic {

	/**
	 * POPデザインテーブル共通DAO
	 */
	public PopDesignDao popDesignDao;

	/**
	 * POPデータテーブル共通DAO
	 */
	public PopDataDao popDataDao;

	/**
	 * POPデータパーツテーブル共通DAO
	 */
	public PopDataPartsDao popDataPartsDao;

	/**
	 * POPデザイン一覧取得
	 * 指定された列数でリストをまとめる
	 * @param
	 * @return
	 */
	public PopDesignDto selectPopDesign(Integer pcNo, Integer pdNo) throws IOException {

		PopDesignDto popDesignDto =
			this.popDesignDao.selectByDesignNo(pcNo, pdNo, this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) + HmConst.POP_IMG_FOLDER_NAME + "/");

		return popDesignDto;
	}

	/**
	 * アップロード画像のURLを返す
	 */
	public String getUpLoadImgUrl(String imageTmpFolder, String upfn) throws IOException {

		return this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
			HmConst.POP_IMG_FOLDER_NAME + "/" +
			imageTmpFolder + "/" +
			upfn;
	}

	/**
	 * アップロード画像の物理パスを返す
	 */
	public String getUpLoadImgDeskPath(String imageTmpFolder, String upfn) throws IOException {

		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.POP_IMG_FOLDER_NAME + File.separator +
			imageTmpFolder;

		//ディレクトリの作成
		GrFile.makeDirectory(dir);

		return dir + File.separator + upfn;
	}

	/**
	 * アップロード画像のURLをカンマ区切りで返す
	 * @param  ページクラス
	 */
	public PopUpLoadImgDto toPopUpLoadImgDto(String imageTmpFolder, String upfn, String baseUpfn) throws IOException {

		PopUpLoadImgDto dto = new PopUpLoadImgDto();

    	//物理パス
    	dto.setImgDeskPath(this.getUpLoadImgDeskPath(imageTmpFolder, upfn));

    	dto.setImgBaseDeskRatioPath(this.getUpLoadImgDeskPath(imageTmpFolder, upfn));


    	//基本物理パス
    	dto.setimgBaseDeskPath(this.getUpLoadImgDeskPath(imageTmpFolder, baseUpfn));


    	dto.setImgBase(baseUpfn);

    	//imgタグにつけられたsrc属性
    	dto.setImgSrc(this.getUpLoadImgUrl(imageTmpFolder, upfn));
    	//HTMLのimgタグにつけられたid属性
    	dto.setImgId(upfn.substring(0, upfn.indexOf(".")));

    	//2010/08/09 ikemoto 画像追加時に枠ぴったりだと隠れて見ずらいとのことで左下に少し移動
    	//imgの横位置
    	dto.setPosX(50.0);
    	//imgの縦位置
    	dto.setPosY(50.0);

		File orgImageFile = new File( dto.getImgDeskPath() );
		BufferedImage orgImage = ImageIO.read(orgImageFile);

    	//imgの縦幅
    	dto.setHeight(orgImage.getHeight());
    	//imgの横幅
    	dto.setWidth(orgImage.getWidth());

    	//imgの縦幅
    	dto.setBaseHeight(Double.parseDouble(dto.getImgBaseDeskPath().substring(
    			dto.getImgBaseDeskPath().indexOf("image")+5,dto.getImgBaseDeskPath().lastIndexOf("-"))));
    	//imgの横幅
    	dto.setBaseWidth(Double.parseDouble(dto.getImgBaseDeskPath().substring(
    			dto.getImgBaseDeskPath().lastIndexOf("-")+1,dto.getImgBaseDeskPath().lastIndexOf("."))));


		return dto;
	}

	/**
	 * アップロード画像のURLをカンマ区切りで返す
	 * @param  ページクラス
	 */
	public PopUpLoadImgDto toPopUpLoadImgDtoPdf(
			String imageTmpFolder, String upfn, String baseUpfn , String beforName, double dRatio, HashMap<String, PopUpLoadImgDto> upLoadImageList) throws IOException {

		PopUpLoadImgDto dto = new PopUpLoadImgDto();

    	//物理パス
    	dto.setImgPdf(this.getUpLoadImgDeskPath(imageTmpFolder, upfn));

    	dto.setImgDeskPath(this.getUpLoadImgDeskPath(imageTmpFolder, beforName));

    	dto.setImgBaseDeskRatioPath(this.getUpLoadImgDeskPath(imageTmpFolder, upfn));


    	//基本物理パス
    	dto.setimgBaseDeskPath(this.getUpLoadImgDeskPath(imageTmpFolder, baseUpfn));


    	dto.setImgBase(baseUpfn);

    	//imgタグにつけられたsrc属性
    	dto.setImgSrc(this.getUpLoadImgUrl(imageTmpFolder, upfn));
    	//HTMLのimgタグにつけられたid属性
    	dto.setImgId(upfn.substring(0, upfn.indexOf(".")));

    	//コメントを取得
    	String upKey = dto.getImgBase().substring(0, dto.getImgBase().indexOf("."));
    	PopUpLoadImgDto bufDto = upLoadImageList.get(upKey);
    	if (bufDto != null) {
    		dto.setUserComment(bufDto.getUserComment());
    		dto.setTateFlg(bufDto.isTateFlg());
    		dto.setPutFont(bufDto.getPutFont());
    	}

    	//imgの横位置
    	dto.setPosX(0.0);
    	//imgの縦位置
    	dto.setPosY(0.0);

		File orgImageFile = new File( dto.getImgDeskPath() );
		BufferedImage orgImage = ImageIO.read(orgImageFile);

		// 100%倍率にするため現在の倍率分調整
    	//imgの縦幅
    	dto.setHeight(orgImage.getHeight() * dRatio);
    	//imgの横幅
    	dto.setWidth(orgImage.getWidth() * dRatio);

    	//imgの縦幅
    	dto.setBaseHeight(Double.parseDouble(dto.getImgDeskPath().substring(
    			dto.getImgDeskPath().indexOf("image")+5,dto.getImgDeskPath().lastIndexOf("-"))) * dRatio);
    	//imgの横幅
    	dto.setBaseWidth(Double.parseDouble(dto.getImgDeskPath().substring(
    			dto.getImgDeskPath().lastIndexOf("-")+1,dto.getImgDeskPath().lastIndexOf("."))) * dRatio);


		return dto;
	}


	/**
	 * アップロード画像のURLをカンマ区切りで返す
	 * @param  ページクラス
	 */
	public String getImgUrlStr(HashMap<String, PopUpLoadImgDto> upLoadImageList) {

		String ret = "";

		Set keys = upLoadImageList.keySet();
        Iterator iterator = keys.iterator();

        while(iterator.hasNext()){
        	String ikey = (String)iterator.next();
        	PopUpLoadImgDto imgDto = upLoadImageList.get(ikey);
			ret += imgDto.getImgSrc() + ",";
        }

        return ret;
	}

	/**
	 * アップロード画像のURLをカンマ区切りで返す
	 * @param  ページクラス
	 */
	public String getImgUrlStrCustom(HashMap<String, PopUpLoadImgDto> upLoadImageList) {

		String ret = "";

		Set keys = upLoadImageList.keySet();
        Iterator iterator = keys.iterator();

        while(iterator.hasNext()){
        	String ikey = (String)iterator.next();
        	PopUpLoadImgDto imgDto = upLoadImageList.get(ikey);
        	if (GrStr.isBlank(imgDto.getImgBaseDeskPath())) {
        		ret += imgDto.getImgSrc() + ",";
        	} else {
        		ret += imgDto.getImgBaseDeskPath() + ",";
        	}
        }

        return ret;
	}

	/**
	 * アップロード画像のidと表示位置をカンマ区切りで返す
	 * ファイル名:posX:posY,ファイル名:posX:posY,......
	 * @param  ページクラス
	 */
	public String getImgDataStr(HashMap<String, PopUpLoadImgDto> upLoadImageList) {

		String ret = "";

		Set keys = upLoadImageList.keySet();
        Iterator iterator = keys.iterator();

        while(iterator.hasNext()){
        	String ikey = (String)iterator.next();
        	PopUpLoadImgDto imgDto = upLoadImageList.get(ikey);
        	int sCnt = imgDto.getImgDeskPath().lastIndexOf("fn");
        	int eCnt = imgDto.getImgDeskPath().length();
			ret += imgDto.getImgDeskPath().substring(sCnt, eCnt) + ":" + imgDto.getPosX() + ":" + imgDto.getPosY() + ":" + imgDto.getZIndex() + ",";
        }

        return ret;
	}

	/**
	 * アップロード画像のidと表示位置をリストにあるDTOにセット
	 * ファイル名:posX:posY,ファイル名:posX:posY,......
	 * @param  ページクラス
	 */
	public void setImgDataStr(
			String arreyimageData, HashMap<String, PopUpLoadImgDto> upLoadImageList, String removeimage
			, HashMap<String, PopUpLoadImgDto> deleteImageList) {

		if (GrStr.isBlank(arreyimageData)) {
			return;
		}
		String[] imgS = arreyimageData.split(",");

        for(int i = 0; i < imgS.length; i++) {
        	String[] imgD = imgS[i].split(":");
        	String imgId = imgD[0].substring(0, imgD[0].lastIndexOf('.'));

        	PopUpLoadImgDto imgDto = upLoadImageList.get(imgId);
        	if (imgDto != null) {
            	//表示位置横
            	imgDto.setPosX(new Double(imgD[1]));
            	//表示位置縦
            	imgDto.setPosY(new Double(imgD[2]));
            	//重なり順
            	imgDto.setZIndex(new Integer(imgD[3]));
        	}
        }

		//削除リスト
        if (!GrStr.isBlank(removeimage)) {
    		String[] remimgS = removeimage.split(",");
        	//画像の削除
        	for (int n = 0; n < remimgS.length; n++) {
        		//削除に移動
        		deleteImageList.put(remimgS[n], upLoadImageList.get(remimgS[n]));
            	upLoadImageList.remove(remimgS[n]);
            }
        }

        return;
	}

	/**
	 * アップロード画像のidと表示位置をリストにあるDTOにセット
	 * ファイル名:posX:posY,ファイル名:posX:posY,......
	 * @param  ページクラス
	 */
	public void setImgDataStrM(
			String arreyimageData, HashMap<String, PopUpLoadImgDto> upLoadImageList, String removeimage
			, HashMap<String, PopUpLoadImgDto> deleteImageList,Integer intMPosY,Integer intMPosX) {

		if (GrStr.isBlank(arreyimageData)) {
			return;
		}
		String[] imgS = arreyimageData.split(",");

        for(int i = 0; i < imgS.length; i++) {
        	String[] imgD = imgS[i].split(":");
        	String imgId = imgD[0].substring(0, imgD[0].lastIndexOf('.'));

        	PopUpLoadImgDto imgDto = upLoadImageList.get(imgId);
        	if (imgDto != null) {
            	//表示位置横
            	imgDto.setPosX(new Double(imgD[1]) - intMPosX);
            	//表示位置縦
            	imgDto.setPosY(new Double(imgD[2]) - intMPosY);
            	//重なり順
            	imgDto.setZIndex(new Integer(imgD[3]));
        	}
        }

		//削除リスト
        if (!GrStr.isBlank(removeimage)) {
    		String[] remimgS = removeimage.split(",");
        	//画像の削除
        	for (int n = 0; n < remimgS.length; n++) {
        		//削除に移動
        		deleteImageList.put(remimgS[n], upLoadImageList.get(remimgS[n]));
            	upLoadImageList.remove(remimgS[n]);
            }
        }

        return;
	}



	/**
	 * アップロード画像のidと表示位置をリストにあるDTOにセット
	 * ファイル名:posX:posY,ファイル名:posX:posY,......
	 * @param  ページクラス
	 */
	public void setImgDataStrCustom(
			String arreyimageData, HashMap<String, PopUpLoadImgDto> upLoadImageList, String removeimage
			, HashMap<String, PopUpLoadImgDto> deleteImageList) {

		if (GrStr.isBlank(arreyimageData)) {
			return;
		}
		String[] imgS = arreyimageData.split(",");

        for(int i = 0; i < imgS.length; i++) {
        	String[] imgD = imgS[i].split(":");
        	String imgId = imgD[0].substring(0, imgD[0].lastIndexOf('.'));

        	PopUpLoadImgDto imgDto = upLoadImageList.get(imgId);
        	if (!GrStr.isBlank(imgDto.getImgBaseDeskPath())) {
        		imgDto.setImgSrc(imgDto.getImgBaseDeskPath());
        	}
        	if (imgDto != null) {
            	//表示位置横
            	imgDto.setPosX(new Double(imgD[1]));
            	//表示位置縦
            	imgDto.setPosY(new Double(imgD[2]));
            	//重なり順
            	imgDto.setZIndex(new Integer(imgD[3]));
        	}
        }

		//削除リスト
        if (!GrStr.isBlank(removeimage)) {
    		String[] remimgS = removeimage.split(",");
        	//画像の削除
        	for (int n = 0; n < remimgS.length; n++) {
        		//削除に移動
        		deleteImageList.put(remimgS[n], upLoadImageList.get(remimgS[n]));
            	upLoadImageList.remove(remimgS[n]);
            }
        }

        return;
	}



	/**
	 * クリックした画像内の文字列を取得
	 * @param upLoadImageList
	 * @param removeimage
	 */
	public String getImageInfo(HashMap<String, PopUpLoadImgDto> upLoadImageList, String activeImage) {
		String ret = "";
		if (!GrStr.isBlank(activeImage)) {
        	ret = upLoadImageList.get(activeImage).getUserComment();
			return ret;
		}
		return ret;
	}

	/**
	 * POPデータの挿入
	 * @param POPデータDTO
	 */
	protected int insPopData(final PopDataDto popDataDto) {

		int cnt = popDataDao.insert(popDataDto);

		return cnt;
	}

	/**
	 * POPデータの削除
	 * @param POPデータDTO
	 */
	protected int delPopData(final PopDataDto popDataDto) {

		int cnt = 0;
		try {

	    	cnt = popDataDao.delete(popDataDto);

		} catch ( NotSingleRowUpdatedRuntimeException e ) {

			//排他エラー
			throw new SRuntimeException("Wapp0001");
		}

		return cnt;
	}

	/**
	 * POPデータパーツの挿入
	 * @param POPデータパーツDTO
	 */
	protected int insPopDataParts(PopDataPartsDto popDataPartsDto) {

    	int cnt = popDataPartsDao.insert(popDataPartsDto);

		return cnt;
	}

	/**
	 * POPデータパーツの更新
	 * @param POPデータパーツDTO
	 */
	protected int updPopDataParts(PopDataPartsDto popDataPartsDto) {

		int cnt = 0;
		try {

			cnt = popDataPartsDao.update(popDataPartsDto);

		} catch ( NotSingleRowUpdatedRuntimeException e ) {

			//排他エラー
			throw new SRuntimeException("Wapp0001");
		}

		return cnt;
	}

	/**
	 * POPデータパーツの削除
	 * @param POPデータパーツDTO
	 */
	protected int delPopDataParts(PopDataPartsDto popDataPartsDto) {

		int cnt = 0;
		try {

	    	cnt = popDataPartsDao.delete(popDataPartsDto);

		} catch ( NotSingleRowUpdatedRuntimeException e ) {

			//排他エラー
			throw new SRuntimeException("Wapp0001");
		}

		return cnt;
	}
}
