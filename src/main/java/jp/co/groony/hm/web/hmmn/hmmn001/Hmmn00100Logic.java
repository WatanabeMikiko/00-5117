/**
 *
 */
package jp.co.groony.hm.web.hmmn.hmmn001;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.CompanySKey;
import jp.co.groony.hm.dao.DeleteCompanyRecDao;
import jp.co.groony.hm.dao.DeleteCompanyTablesDao;
import jp.co.groony.hm.dao.DeletePartTablesDao;
import jp.co.groony.hm.dao.DynamicTaskDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.KounyuServiceDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.CreatePartTablesDto;
import jp.co.groony.hm.dto.DeleteCompanyOfficeRecDto;
import jp.co.groony.hm.dto.DeleteCompanyRecDto;
import jp.co.groony.hm.dto.DeleteCompanyTablesDto;
import jp.co.groony.hm.dto.DynamicTaskDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.logic.HmDynamicTaskLogic;
import jp.co.groony.hm.logic.OutsideKokyakuRezeptLinkLogic;
import jp.co.groony.hm.web.hmmn.HmmnLogic;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 顧客一覧画面(アプリ購入会社)
 * @author matuda
 *
 */
public class Hmmn00100Logic extends HmmnLogic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 利用会社DAO
	 */
	public CompanyDao companyDao;

	/**
	 * 購入アプリサービステーブルDAO
	 */
	public KounyuServiceDao kounyuServiceDao;

	/**
	 * 販売促進ユーザDAO
	 */
	public HansokuUserDao hansokuUserDao;

	public DynamicTaskDao dynamicTaskDao;

	/**
	 * 契約区分Where句
	 */
	private String khKbnCondition;

	/**
	 * ダイナミックタスク制御用共通ロジック（API）
	 */
	public transient HmDynamicTaskLogic hmDynamicTaskLogic;

	/**
	 * 会社ごとのパーティションテーブル削除
	 */
	public DeletePartTablesDao deletePartTablesDao;

	/**
	 * 他社レセコン csv顧客連携ロジック
	 */
	public OutsideKokyakuRezeptLinkLogic outsideKokyakuRezeptLinkLogic;

	/**
	 * 店舗テーブルDAO
	 */
	public OfficeDao officeDao;

	/**
	 * 会社削除時にレコードを削除するテーブルDAO
	 */
	public DeleteCompanyTablesDao deleteCompanyTablesDao;

	/**
	 * 店舗単位でレコードを削除DAO
	 */
	public DeleteCompanyRecDao deleteCompanyOfficeRecDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/


	/**
	 * 条件タスクチェック
	 * @param fId
	 * @param dtSts
	 * @return
	 */
	public boolean taskCheck( String fId, String dtSts ){
		//条件に合うバッチ指示を取得
		List<DynamicTaskDto> dtlis = this.dynamicTaskDao.selectByFidDsts( fId, dtSts );

		if( null == dtlis || dtlis.size() == 0){
			//存在しない
			return false;
		}else{
			//存在する
			return true;
		}
	}


	/**
	 * 複数条件検索（絞込）解除
	 */
	public void newSerchMultiple( final Hmmn00100Page page ){

		//絞込検索解除（都道府県コード）
		page.coAddCdCond = null;
		//絞込検索解除（業種コード）
		page.coGyousyuCdCond = null;
		//絞込検索解除（担当営業コード）
		page.coTaEigyouCdCond = null;
		//絞込検索解除（契約済み会社）
		page.keiyakuCompany = false;
		//絞込検索解除（試用期間会社）
		page.trialCompany = false;
		//絞込検索解除（解約済み会社）
		page.kaiyakuCompany = false;
		//絞込検索解除（Groony社内用会社）
		page.groonyCompany = false;
		//絞込検索解除（デモ用会社）
		page.demoCompany = false;
	}

	/**
	 * 契約区分に関する検索条件を作成する
	 * @param khKbn
	 * @return
	 */
	public void setKhKbnCondition( final Hmmn00100Page page ) {

		//初期化
		this.khKbnCondition = null;

		if( page.keiyakuCompany ) {
			this.khKbnCondition = "( co_keiyaku_kbn = '"+HmConst.KH_KBN_KEIYAKU+"' ";
		}

		if( page.trialCompany ) {
			if( !GrStr.isBlank( this.khKbnCondition ) ) {
				this.khKbnCondition += "or co_keiyaku_kbn = '"+HmConst.KH_KBN_TRIAL+"' ";
			}else{
				this.khKbnCondition = "( co_keiyaku_kbn = '"+HmConst.KH_KBN_TRIAL+"' ";
			}
		}

		if( page.kaiyakuCompany ) {
			if( !GrStr.isBlank( this.khKbnCondition ) ) {
				this.khKbnCondition += "or co_keiyaku_kbn = '"+HmConst.KH_KBN_END+"' ";
			}else{
				this.khKbnCondition = "( co_keiyaku_kbn = '"+HmConst.KH_KBN_END+"' ";
			}
		}

		if( page.groonyCompany ) {
			if( !GrStr.isBlank( this.khKbnCondition ) ) {
				this.khKbnCondition += "or co_keiyaku_kbn = '"+HmConst.KH_KBN_GROONY+"' ";
			}else{
				this.khKbnCondition = "( co_keiyaku_kbn = '"+HmConst.KH_KBN_GROONY+"' ";
			}
		}

		if( page.demoCompany ) {
			if( !GrStr.isBlank( this.khKbnCondition ) ) {
				this.khKbnCondition += "or co_keiyaku_kbn = '"+HmConst.KH_KBN_DEMO+"' ";
			}else{
				this.khKbnCondition = "( co_keiyaku_kbn = '"+HmConst.KH_KBN_DEMO+"' ";
			}
		}

		if( !GrStr.isBlank( this.khKbnCondition ) ) {
			this.khKbnCondition += ") ";
		}

	}

	/**
	 * 検索全件数
	 */
	public int cntBySkey( CompanySKey skey ){

		skey.setKhKbnCondition(this.khKbnCondition);

		return this.companyDao.selCntBySchKey(skey);

	}

	/**
	 * 顧客検索一覧取得処理
	 * @param
	 * @return
	 */
	public List<CompanyDto> selectBySkey( CompanySKey skey, String sortType, int dispCntFrom, int dispCnt ) {

		skey.setKhKbnCondition(this.khKbnCondition);

		return this.companyDao.selPageBySchKey( skey, sortType, dispCntFrom, dispCnt);
	}


	/**
	 * アプリ購入会社削除
	 * @param
	 * @return
	 */
	public int deleteCompany(final List<CompanyDto> companyItems)
	throws Exception{

		int delCnt = 0;
        for(CompanyDto coDto : (List<CompanyDto>) companyItems){
        	//削除チェックありなら削除
        	if(true == coDto.isDelflg()){
        		//購入サービスチェック
        		if(this.kounyuServiceDao.selectByCompanyCd( coDto.getCompanyCd()).size() > 0 ){
					List<Object> olist = new ArrayList<Object>();
					olist.add(coDto.getCoSyaMei());
					throw new SRuntimeException("Eapp2015", olist.toArray());
        		}

	    		//他社レセコン連携
	    		if (!GrStr.isBlank(coDto.getOutsideRezeptCd())) {

					//他社レセコン連携 csv連携フォルダ
					String OUTSIDE_REZEPT_DATA = this.outsideKokyakuRezeptLinkLogic.getOutsideRezeptCsvFolder(coDto.getOutsideRezeptCd());
					if (!GrStr.isBlank(OUTSIDE_REZEPT_DATA)) {

						List<OfficeDto> officeDtoList = this.officeDao.selectSimpleOutsideRezeptByCompanyCd(coDto.getCompanyCd());
						if (officeDtoList != null) {
							for (OfficeDto officeDto : officeDtoList) {
								//フォルダ有
								if (!GrStr.isBlank(officeDto.getOutsideRezeptCsvDir())) {
									//csv連携フォルダ削除
									GrFile.del(OUTSIDE_REZEPT_DATA + File.separator  + officeDto.getOutsideRezeptCsvDir());
								}
							}
						}
					}
	    		}


        		//アプリ購入会社テーブルデータ削除
        		try{
        			//販売促進アプリ購入会社データ削除
        			this.companyDao.delete(coDto);
        			//販売促進ユーザ削除
        			this.hansokuUserDao.deleteByCompanyCd(coDto.getCompanyCd(), null);

        			// 11/01/31 ootsubo リライトによる運用を廃止。
//        			if( !GrStr.isBlank( coDto.getCoLoginUrl() ) ){
//        				//外部コマンド削除
//        				String[] args = {"/etc/httpd/vhosts/comdel.sh", coDto.getCoLoginUrl() };
//        				//外部コマンド実行
//        				String[] re = Hmmn001Logic.execCommand( args );
//        				//ログインＵＲＬ設定エラー
//        				if( !GrStr.isBlank(re[1]) )throw new SRuntimeException("Eapp2018");
//        			}

        			delCnt++;
	    		}catch (NotSingleRowUpdatedRuntimeException e){
	    			//排他エラー
	    			delCnt = 9999;	//排他コード
//	    			throw new SRuntimeException("Wapp0001");
	    		}
	    		//データフォルダー削除
	    		this.deleteDirectory(coDto.getCompanyCd());

        	}
        }

		return delCnt;
	}

	/**
	 * 会社ごとのパーティションテーブルを削除
	 * @param
	 * @return
	 */
	public void deleteCompanyPartTables(final List<CompanyDto> companyItems)
	throws Exception{

        for(CompanyDto coDto : (List<CompanyDto>) companyItems){
        	//削除チェックありなら削除
        	if(true == coDto.isDelflg()){
        		//2010/12/06 ikemoto
        		CreatePartTablesDto dto = new CreatePartTablesDto();
        		dto.setCompanyCd(coDto.getCompanyCd());
        		this.deletePartTablesDao.deleteCompanyPartTables(dto);
        	}
        }

	}

	/**
	 * アプリ購入会社データフォルダー削除(hm_data/会社コード/)
	 * @param companyCd
	 * @param HaUserImage
	 * @throws Exception
	 */
	private void deleteDirectory( Integer companyCd )
	throws Exception{

		String delFilePath =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
			File.separator +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			companyCd ;

			//データフォルダー削除(hm_data/会社コード/)
			GrFile.del(delFilePath);
	}


	/**
	 * 店舗毎に削除対象の会社のレコードを削除
	 * @param page
	 * @param companyItems
	 * @throws Exception
	 */
	public void deleteCompanyOfficeRec(Hmmn00100Page page, List<CompanyDto> companyItems) throws Exception {

		List<DeleteCompanyTablesDto> dctCompanyFlagList = this.deleteCompanyTablesDao.selectByCompanyFlag();
		List<DeleteCompanyTablesDto> dctOfficeFlagList = this.deleteCompanyTablesDao.selectByOfficeFlag();
		DeleteCompanyRecDto dcrDto = new DeleteCompanyRecDto();
		DeleteCompanyOfficeRecDto dcorDto = new DeleteCompanyOfficeRecDto();

		for(CompanyDto cDto : (List<CompanyDto>) companyItems){
			//削除チェックありなら削除
        	if(true == cDto.isDelflg()){
				List<OfficeDto> oList = this.officeDao.readOfficeByCompanyCode(cDto.getCompanyCd());
				for (OfficeDto oDto : oList) {
					for (DeleteCompanyTablesDto dctOfficeFlagDto : dctOfficeFlagList) {
						dcorDto.setTableName(dctOfficeFlagDto.getTableName());
						dcorDto.setCompanyCd(cDto.getCompanyCd());
						dcorDto.setOfficeCd(oDto.getOfficeCd());
						this.deleteCompanyOfficeRecDao.deleteCompanyOfficeRec(dcorDto);
						page.userTransaction.commit();
						page.userTransaction.begin();
					}
				}
				for (DeleteCompanyTablesDto dctCompanyFlagDto : dctCompanyFlagList) {
					dcrDto.setTableName(dctCompanyFlagDto.getTableName());
					dcrDto.setCompanyCd(cDto.getCompanyCd());
					this.deleteCompanyOfficeRecDao.deleteCompanyRec(dcrDto);
					page.userTransaction.commit();
					page.userTransaction.begin();
				}
			}
		}
	}
}
