/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma013;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CouponTemplateDao;
import jp.co.groony.hm.dto.CouponTemplateDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;
import jp.co.groony.util.GrFile;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * アンケートメールテンプレート一覧画面
 * @author ikemoto
 *
 */
public class Hmma01382Logic extends HmmaLogic {

	/**
	 * アンケートメールテンプレートテーブル共通DAO
	 */
	public CouponTemplateDao couponTemplateDao;

	/**
	 * アンケートメールテンプレート全件数取得
	 * @return
	 */
	public int selectCtDataCnt(Integer companyCd, String schCtName) {

		return this.couponTemplateDao.selCntBySchKey(companyCd, schCtName);
	}

	/**
	 * アンケートメールテンプレート一覧取得
	 * @param
	 * @return
	 */
	public List<CouponTemplateDto> selectCtPage(final Hmma01382Page page){

		return this.couponTemplateDao.selPageBySchKey(
				page.getHansokuUserDto().getCompanyCd(),
				page.schCtName,
				page.sortType01382,
				(page.dispCntFrom-1),
				(page.dispCntTo-page.dispCntFrom+1));
	}

	/**
	 * メルマガテンプレート削除
	 * @param
	 * @return
	 * @throws IOException
	 */
	public int deleteEnqct(final List<CouponTemplateDto> cTemplateItems) throws IOException{

		int delCnt = 0;
        for(CouponTemplateDto ctDto : (List<CouponTemplateDto>) cTemplateItems){
        	//削除チェックありなら削除
        	if(true == ctDto.isDelflg()){
        		try{
        			//DB削除
        			this.couponTemplateDao.delete(ctDto);
        			this.delFolder(ctDto);
        			delCnt++;
        		}catch (NotSingleRowUpdatedRuntimeException e){
	    			//排他エラー
	    			delCnt = 0;	//初期化
	    			List<Object> olist = new ArrayList<Object>();
	    			olist.add(ctDto.getCtName() + "[ctNo=" + ctDto.getCtNo() + "]");
	    			throw new SRuntimeException("Wapp0007", olist.toArray());
        		}
        	}
        }

		return delCnt;
	}


	/**
	 * ファイル削除
	 * @author shimajiri;2011/02/17
	 * @param ctDto
	 * @throws IOException
	 */
	public void delFolder(CouponTemplateDto ctDto) throws IOException{

		String path =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator + ctDto.getCompanyCd() +
			File.separator + HmConst.CT_FOLDER_NAME + File.separator + ctDto.getCtNo();

		GrFile.del(path);
	}
}
