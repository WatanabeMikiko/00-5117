/**
 * 
 */
package jp.co.groony.hm.web.hmmb.hmmb056;

import java.io.File;
import java.io.IOException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.BbsWriteDataDto;
import jp.co.groony.util.GrFile;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;



/**
 * 掲示板Top - モバイル
 * @author shimajiri
 *
 */
public class Hmmb05603Logic extends Hmmb056Logic{
	
	/**
	 * 投稿内容取得
	 * @author shimajiri;2010/05/28
	 * @param companyCd
	 * @param bbsCategoryCd
	 * @param bbsThreadCd
	 * @param bbsWriteDataCd
	 * @return
	 */
	public BbsWriteDataDto getWriteData(Integer companyCd,long bbsCategoryCd,long bbsThreadCd,long bbsWriteDataCd){
		BbsWriteDataDto dto = new BbsWriteDataDto();
		dto = this.bbsWriteDataDao.selectById(companyCd, bbsCategoryCd, bbsThreadCd, bbsWriteDataCd);
		return dto;
	}
	
	/**
	 * 投稿内容更新
	 * @author shimajiri;2010/05/28
	 * @param companyCd
	 * @param bbsCategoryCd
	 * @param bbsThreadCd
	 * @param bbsWriteDataCd
	 * @param bbsWriteText
	 */
	public void updBbsWriteData(Integer companyCd,long bbsCategoryCd,long bbsThreadCd,long bbsWriteDataCd,String bbsWriteText,boolean delBbsImg){
		BbsWriteDataDto dto = new BbsWriteDataDto();
		dto = this.bbsWriteDataDao.selectById(companyCd, bbsCategoryCd, bbsThreadCd, bbsWriteDataCd);
		// 本文
		dto.setBbsWriteText(bbsWriteText);
		// 画像パス削除
		if(delBbsImg){
			try{
				String bbsImgPath = 
					this.hmProp.rPropStr( "hm.data.rootdir" ) +
					File.separator +
					HmConst.COMPANY_FOLDER_NAME + 
					File.separator +
					companyCd + 
					File.separator +
					HmConst.USER_FOLDER_NAME + 
					File.separator +
					dto.getHaUserId() + 
					File.separator +
					HmConst.BBS_DATA_TEMP_FOLDER_NAME +
					File.separator +
					bbsCategoryCd + 
					File.separator +
					bbsThreadCd + File.separator + dto.getBbsUploadImgPath();
				GrFile.del(bbsImgPath);
			}catch(IOException e){}
			dto.setBbsUploadImgPath(null);
		}
		try{
			// 更新
			this.bbsWriteDataDao.update(dto);
		}catch(NotSingleRowUpdatedRuntimeException e){
			// 排他エラー
			throw new SRuntimeException("Wapp0001");
		}
	}
	/**
	 * 投稿削除
	 * @author shimajiri;2010/05/28
	 * @param companyCd
	 * @param bbsCategoryCd
	 * @param bbsThreadCd
	 * @param bbsWriteDataCd
	 */
	public void delBbsWriteData(Integer companyCd,long bbsCategoryCd,long bbsThreadCd,long bbsWriteDataCd){
		BbsWriteDataDto dto = new BbsWriteDataDto();
		dto = this.bbsWriteDataDao.selectById(companyCd, bbsCategoryCd, bbsThreadCd, bbsWriteDataCd);
		dto.setBbsWriteDelFlg(true);
		try{
			// 更新
			this.bbsWriteDataDao.update(dto);
		}catch(NotSingleRowUpdatedRuntimeException e){
			// 排他エラー
			throw new SRuntimeException("Wapp0001");
		}
	}
}