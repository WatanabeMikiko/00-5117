/**
 * 
 */
package jp.co.groony.hm.web.hmmn.hmmn001;


import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.CompanySKey;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.web.hmmn.HmmnLogic;

/**
 * 顧客管理－グループ企業追加ウインドウ（インライン） ロジック
 * @author matuda
 *
 */
public class Hmmn00150IfLogic extends HmmnLogic {
	


	/**
	 * アプリ利用会社DAO
	 */
	public CompanyDao companyDao;
	

	/**
	 * 会社件数取得
	 * @return
	 */
	public int selCompanyCnt( final Hmmn00150IfPage page) {

		//検索キーの設定
		CompanySKey skey = new CompanySKey();
		skey.setSchCoSyaMei(page.schCoSyaMei);
		skey.setSchCoAddCd(page.schCoAddCd);
		skey.setSchCoTaEigyouCd(page.schCoTaEigyoCd);
		
		return this.companyDao.selCntBySchKey(skey);
	}
	
	/**
	 * 会社検索
	 * @return 
	 */
	/**
	 * @param page
	 * @param dispCnt
	 * @return
	 */
	public List<CompanyDto> selCompanyPage( final Hmmn00150IfPage page, int dispCnt){

		//社名カットサイズの取得
		Integer coSyaMeiCutSize = this.hmCommonLogic.getIntegerParam(null, null, "hmmn00150If.coSyaMei.cutsize");
		//住所カットサイズの取得
		Integer coAddCutSize = this.hmCommonLogic.getIntegerParam(null, null, "hmmn00150If.coAdd.cutsize");
		//営業当者名カットサイズの取得
		Integer coTaNameCutSize = this.hmCommonLogic.getIntegerParam(null, null, "hmmn00150If.coTaEigyoName.cutsize");

		//検索キーの設定
		CompanySKey skey = new CompanySKey();
		skey.setSchCoSyaMei(page.schCoSyaMei);
		skey.setSchCoAddCd(page.schCoAddCd);
		skey.setSchCoTaEigyouCd(page.schCoTaEigyoCd);
		skey.setSchOutCompanyCd(page.companyCd);		//自社データの排除
		skey.setCutCoSyaMeiSize(coSyaMeiCutSize);
		skey.setCutCoAddSize(coAddCutSize);
		skey.setCutCoTaNameSize(coTaNameCutSize);
		
		return this.companyDao.selPageBySchKey(skey, HmConst.SORT_CO_SYAMEI_ASC, 0, dispCnt);
	}

	/**
	 * 会社グループリスト（グループ企業）にいるかチェック
	 * @return true : いる
	 */
	public boolean isExistExceptCompany(final List<CompanyDto> companyGroupItems, final Integer companyCd){
		
		//リスト内を走査
        for(CompanyDto coDto : (List<CompanyDto>) companyGroupItems){
        	if(coDto.getCompanyCd().equals(companyCd)){
        		return true;
        	}
        }
		
		return false;
	}

}
