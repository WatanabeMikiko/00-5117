/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma026;

import java.io.File;
import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.NewsLetterDao;
import jp.co.groony.hm.dto.NewsLetterDto;
import jp.co.groony.util.GrFile;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * ニュースレターメニュー　ロジック
 * @author shirokawa
 *
 */
public class Hmma02601Logic extends Hmma026Logic {
	

	/**
	 * ニュースレターDAO
	 */
	public NewsLetterDao newsLetterDao;	
	
	/**
	 * ニュースレター（会社、店舗グループ、RFMグループ単位）リスト取得
	 */
	public List<NewsLetterDto> selNewsLetterByCompanyCdRfgCd(final Integer companyCd, final Integer tenpoGroupNo, final Integer rfgCd){
		
		return this.newsLetterDao.selectByCompanyCdTenpoGroupNoRfgCd(companyCd,tenpoGroupNo,rfgCd);
		
	}
	
	/**
	 * ニュースレター削除
	 * @param
	 * @return
	 */
	public int deleteNl(final List<NewsLetterDto> nlItems) throws IOException{
	
		int delCnt = 0;
		for(NewsLetterDto nlDto : (List<NewsLetterDto>) nlItems){
			//削除チェックありなら削除
			if(true == nlDto.isDelflg()){
				try{
					this.newsLetterDao.delete(nlDto);
					this.deleteNlFolder(nlDto.getCompanyCd(), nlDto.getNlNo());
					
					delCnt++;
				}catch (NotSingleRowUpdatedRuntimeException e){
					//排他エラー
					delCnt = 0;	//初期化
					throw new SRuntimeException("Wapp0001");
				}
			}
		}

		return delCnt;
	}
	
	/**
	 * ニュースレターのフォルダを削除する
	 * @throws IOException、SRuntimeException
	 */
	public void deleteNlFolder(final Integer companyCd, final Integer nlNo) throws IOException{
		
		//ニュースレターフォルダ
		String delDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator + companyCd + File.separator +
			HmConst.NL_FOLDER_NAME + File.separator + nlNo + File.separator;
		
		//フォルダ削除
		GrFile.del(delDir);
		
	}
	
}
