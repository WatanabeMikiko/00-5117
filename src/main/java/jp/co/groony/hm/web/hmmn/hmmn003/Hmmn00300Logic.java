/**
 * 
 */
package jp.co.groony.hm.web.hmmn.hmmn003;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.TantouEigyouDao;
import jp.co.groony.hm.dto.TantouEigyouDto;
import jp.co.groony.hm.web.hmmn.HmmnLogic;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;

/**
 * 担当営業一覧画面
 * @author matuda
 *
 */
public class Hmmn00300Logic extends HmmnLogic {
	
	/**
	 * 担当営業テーブル共通DAO
	 */
	public TantouEigyouDao tantouEigyouDao;
	
	/**
	 * 担当営業全件数取得
	 * @return
	 */
	public int selectTaeDataCnt() {

		return this.tantouEigyouDao.selectAll().size();
	}

	/**
	 * 担当営業一覧取得
	 * @param
	 * @return
	 */
	public List<TantouEigyouDto> selectTaePage(final Hmmn00300Page page){
	
		return this.tantouEigyouDao.selPageByAll(
				page.sortType00300,
				(page.dispCntFrom-1), 
				(page.dispCntTo-page.dispCntFrom+1));
	}
	
	/**
	 * 担当営業削除
	 * @param
	 * @return
	 */
	public int deleteTaE(final List<TantouEigyouDto> taEigyouItems)
	throws Exception{
		//画像削除Dtoリスト
		List<TantouEigyouDto> delTaEigyouImageLis = new ArrayList<TantouEigyouDto>();
		
		int delCnt = 0;
        for(TantouEigyouDto taeDto : (List<TantouEigyouDto>) taEigyouItems){
        	//削除チェックありなら削除
        	if(true == taeDto.isDelflg()){
        		//画像ファイル存在時に画像削除Dtoリスト追加
        		if(!GrStr.isBlank(taeDto.getTaImage()))delTaEigyouImageLis.add(taeDto);
        		//担当営業テーブルデータ削除
        		try{
        			this.tantouEigyouDao.delete(taeDto);
        			delCnt++;
	    		}catch (NotSingleRowUpdatedRuntimeException e){
	    			//排他エラー
	    			delCnt = 9999;	//排他コード
//	    			throw new SRuntimeException("Wapp0001");
	    		}
        	}
        }
        
        //担当営業フォルダー削除
        deleteDirectory(delTaEigyouImageLis);
        
		return delCnt;
	}
	
	/**
	 * 担当営業フォルダー(hm_data/manager/担当営業コード)削除
	 * @param delTaEigyouImageLis
	 * @throws Exception
	 */
	public void deleteDirectory(List<TantouEigyouDto> delTaEigyouImageLis)
	throws Exception{
		
		if( delTaEigyouImageLis.size() != 0 ){
			
			for(TantouEigyouDto taeDto : (List<TantouEigyouDto>) delTaEigyouImageLis){
				String delFilePath = 
					this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
					HmConst.TANTOU_EIGYOU_FOLDER__NAME + File.separator +
					taeDto.getTaEigyoCd() + File.separator  ;
				
				//フォルダー削除(hm_data/manager/担当営業コード)
				GrFile.del(delFilePath);
				
			}
			
		}
		
		
	}
	
}
