/**
 *
 */
package jp.co.groony.hm.web.hmmn.hmmn007;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.PopDesignDto;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;

/**
 * DTPデザイン一覧画面
 * @author ikemoto
 *
 */
public class Hmmn00700Logic extends Hmmn007Logic {


	/**
	 * DTPデザイン全件数取得
	 * @return
	 */
	public int selectDeDataCnt(final Hmmn00700Page page) {

		return this.popDesignDao.selectedCategoryCount(page.popCategory);
	}

	/**
	 * DTPデザイン一覧取得
	 * @param
	 * @return
	 */
	public List<PopDesignDto> selectDePage(final Hmmn00700Page page){

		return this.popDesignDao.selPageByAll(
				page.popCategory,
				page.sortType00700,
				(page.dispCntFrom-1),
				(page.dispCntTo-page.dispCntFrom+1));
	}

	/**
	 * DTPデザイン削除
	 * @param
	 * @return
	 */
	public int deleteDesign(final List<PopDesignDto> dtpDesignItems)
	throws Exception{
		//画像削除Dtoリスト
		List<PopDesignDto> delDtpDesignItems = new ArrayList<PopDesignDto>();

		int delCnt = 0;
        for(PopDesignDto deDto : (List<PopDesignDto>) dtpDesignItems){
        	//削除チェックありなら削除
        	if(true == deDto.isDelflg()){
        		//画像ファイル存在時に画像削除Dtoリスト追加
        		if(!GrStr.isBlank(deDto.getPdImage()))delDtpDesignItems.add(deDto);
        		//DTPデザインテーブルデータ削除
        		try{
        			this.popDesignDao.delete(deDto);
        			delCnt++;
	    		}catch (NotSingleRowUpdatedRuntimeException e){
	    			//排他エラー
	    			delCnt = 9999;	//排他コード
//	    			throw new SRuntimeException("Wapp0001");
	    		}
        	}
        }

        //担当営業フォルダー削除
        deleteDesignFile(delDtpDesignItems);

		return delCnt;
	}

	/**
	 * DTPデザインファイル削除
	 * @param delDtpDesignItems
	 * @throws Exception
	 */
	public void deleteDesignFile(List<PopDesignDto> delDtpDesignItems)
	throws Exception{

		if( delDtpDesignItems.size() != 0 ){

			for(PopDesignDto deDto : (List<PopDesignDto>) delDtpDesignItems){
				String delFilePath =
					this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
					HmConst.POP_IMG_FOLDER_NAME + File.separator +
					deDto.getPcNo() + File.separator + deDto.getPdImage();

				//フォルダー削除(hm_data/manager/担当営業コード)
				GrFile.del(delFilePath);

			}

		}


	}

}
