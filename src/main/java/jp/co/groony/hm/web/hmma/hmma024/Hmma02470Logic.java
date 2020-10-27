/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmma/hmma024/Hmma02406Logic.java,v 1.1 2010/03/10 10:07:55 anzawa Exp $
 * VERSION   : $Revision: 1.1 $
 * DATE      : $Date: 2010/03/10 10:07:55 $
 * HISTORY   :
 * COPYRIGHT : Copyright 2009 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsSpecificEquipmentDao;
import jp.co.groony.hm.dto.CourseTicketsDetailsDto;
import jp.co.groony.hm.dto.GoodsSpecificEquipmentDto;
import jp.co.groony.util.GrFile;


/**
 * チケット詳細設定　ロジック
 * @author ikemoto
 */
public class Hmma02470Logic extends Hmma024Logic {

	/**
	 * 特定機材利用商品テーブルDAO
	 */
	public GoodsSpecificEquipmentDao goodsSpecificEquipmentDao;


	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 商品に紐付く特定機材を取得
	 *
	 * @param companyCd
	 * @param goodsId
	 * @return
	 */
	public List<GoodsSpecificEquipmentDto> getGoodsSpecificEquipmentDtoList(final Integer companyCd, final String goodsId) {

		return goodsSpecificEquipmentDao.selectByGoodsId(companyCd, goodsId);

	}


	public List<CourseTicketsDetailsDto> getCourseTicketsDetailsDtoDispItems(Hmma02470Page page) {
		
		List<CourseTicketsDetailsDto> courseTicketsDetailsDtoDispItems = new ArrayList<CourseTicketsDetailsDto>();
		
		int idx = 0;
		for (CourseTicketsDetailsDto  ctdDto: page.courseTicketsDetailsDtoItems) {
			if ((page.dispCntFrom-1) <= idx) {
				courseTicketsDetailsDtoDispItems.add(ctdDto.clone());
			}
			idx++;
			if ((page.dispCntTo-1) < idx) {
				break;
			}
		}

		return courseTicketsDetailsDtoDispItems;
	}
	
	/**
	 * 画像ファイルをテンポラリにコピー
	 * @return 画像URL
	 *
	 */
	public String copyImageTotemp(Hmma02470Page page, Integer roundNo, String goodsId, String imageFileName) throws IOException {
		
		if(imageFileName == null){
			return null;
		}

		String realDir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY);

		String destPath =
				realDir + File.separator +
				HmConst.COMPANY_FOLDER_NAME + File.separator +
				page.getHansokuUserDto().getCompanyCd() + File.separator +
				HmConst.GOODS_FOLDER_NAME + File.separator +
				"temp" + File.separator + page.tempFolder2 + File.separator + HmConst.GOODS_THUMBNAIL_FOLDER_NAME;


		String wFilePath =
				realDir + File.separator +
				HmConst.COMPANY_FOLDER_NAME + File.separator +
				page.getHansokuUserDto().getCompanyCd() + File.separator +
				HmConst.GOODS_FOLDER_NAME + File.separator +
				goodsId  + File.separator +  COURCE_TIKET_FOLDER + File.separator + 
				roundNo + File.separator +
				HmConst.GOODS_IMG_FOLDER_NAME;

		//tempファイルがすでに存在する場合(ファイルを削除し、設定ボタンを押した場合)、nullを返し、以降詳細画面に入っても画像表示をさせないようにする。
		File file = new File(destPath  + File.separator + imageFileName);
		if(file.exists()){
			return null;
		}

		GrFile.copyFile(
				wFilePath + File.separator + imageFileName,
				destPath  + File.separator + imageFileName
				);
		//実フォルダからURLに変換
		String realPath = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY);
		destPath = destPath + File.separator + imageFileName;
		destPath = destPath.replace(realPath + File.separator,this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY));
		destPath = destPath.replace(File.separator,"/");
		
		return destPath;
	}

}
