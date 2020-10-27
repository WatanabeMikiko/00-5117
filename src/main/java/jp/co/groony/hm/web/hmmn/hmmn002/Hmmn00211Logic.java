/**
 * 
 */
package jp.co.groony.hm.web.hmmn.hmmn002;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.util.GrStr;

/**
 * 利用会社参照画面
 * @author ootsubo
 *
 */
public class Hmmn00211Logic extends Hmmn002Logic {
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	/**
	 * 利用会社DAO
	 */
	public CompanyDao companyDao;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	/**
	 * 社名検索一覧全件数取得
	 * @return
	 */
	public int selectCntByCoSyaMei( final Hmmn00211Page page ) {

		return this.companyDao.selectCntByCoSyaMei( page.coSyaMeiCond );
	}
	
	/**
	 * 社名検索一覧取得処理
	 * @param
	 * @return
	 */
	public List<CompanyDto> selectByCoSyaMei( final Hmmn00211Page page ) {
	
		return this.companyDao.selectByCoSyaMei(
				page.sortType00211,				//ソートタイプ
				page.coSyaMeiCond,
				(page.dispCntFrom-1), 
				(page.dispCntTo-page.dispCntFrom+1));
	}
	
	/**
	 * 複数条件検索一覧全件数取得
	 * @param
	 * @return
	 */
	public int selectCntByMultiple( final Hmmn00211Page page ) {
	
		String khKbnCondition = setKhKbnCondition( page );
		
		return this.companyDao.selectCntByMultiple(
				khKbnCondition,
				page.coAddCdCond,
				page.coGyousyuCdCond,
				page.coTaEigyouCdCond
				);
	}
	/**
	 * 複数条件検索一覧取得処理
	 * @param
	 * @return
	 */
	public List<CompanyDto> selectByMultiple( final Hmmn00211Page page ) {
	
		String khKbnCondition = setKhKbnCondition( page );
		
		return this.companyDao.selectByMultiple(
				page.sortType00211,				//ソートタイプ
				khKbnCondition,
				page.coAddCdCond,
				page.coGyousyuCdCond,
				page.coTaEigyouCdCond,
				(page.dispCntFrom-1), 
				(page.dispCntTo-page.dispCntFrom+1));
	}
	
	/**
	 * 契約区分に関する検索条件を作成する
	 * @param khKbn
	 * @return
	 */
	private String setKhKbnCondition( final Hmmn00211Page page ) {
		
		String khKbnCondition = null;
		
		if( page.keiyakuCompany ) {
			khKbnCondition = "( co_keiyaku_kbn = '"+HmConst.KH_KBN_KEIYAKU+"' ";
		}
		
		if( page.trialCompany ) {
			if( !GrStr.isBlank( khKbnCondition ) ) {
				khKbnCondition += "or co_keiyaku_kbn = '"+HmConst.KH_KBN_TRIAL+"' ";
			}else{
				khKbnCondition = "( co_keiyaku_kbn = '"+HmConst.KH_KBN_TRIAL+"' ";
			}
		}
		
		if( page.kaiyakuCompany ) {
			if( !GrStr.isBlank( khKbnCondition ) ) {
				khKbnCondition += "or co_keiyaku_kbn = '"+HmConst.KH_KBN_END+"' ";
			}else{
				khKbnCondition = "( co_keiyaku_kbn = '"+HmConst.KH_KBN_END+"' ";
			}
		}
		
		if( page.groonyCompany ) {
			if( !GrStr.isBlank( khKbnCondition ) ) {
				khKbnCondition += "or co_keiyaku_kbn = '"+HmConst.KH_KBN_GROONY+"' ";
			}else{
				khKbnCondition = "( co_keiyaku_kbn = '"+HmConst.KH_KBN_GROONY+"' ";
			}
		}
		
		if( !GrStr.isBlank( khKbnCondition ) ) {
			khKbnCondition += ") "; 
		}
		
		return khKbnCondition;
	}
	
	/**
	 * 頭文字検索一覧全件数取得
	 * @param
	 * @return
	 */
	public int selectCntByKashiraMoji( final String kashiraMoji ) {
	
		return this.companyDao.selectCntByKashiraMoji( kashiraMoji );
	}
	/**
	 * 頭文字検索一覧取得処理
	 * @param
	 * @return
	 */
	public List<CompanyDto> selectByKashiraMoji( final Hmmn00211Page page, final String kashiraMoji ) {
	
		return this.companyDao.selectByKashiraMoji(
				page.sortType00211,				//ソートタイプ 
				kashiraMoji,
				(page.dispCntFrom-1), 
				(page.dispCntTo-page.dispCntFrom+1));
	}
	
	/**
	 * 会社情報取得処理
	 * @param
	 * @return
	 */
	public CompanyDto getCompanyInfo( final Integer companyCd  ) {
	
		return this.companyDao.selectById( companyCd );
	}
}
