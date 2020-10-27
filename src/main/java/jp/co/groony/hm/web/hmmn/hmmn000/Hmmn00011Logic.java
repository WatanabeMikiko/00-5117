/**
 * 
 */
package jp.co.groony.hm.web.hmmn.hmmn000;

import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.CompanySKey;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.KounyuServiceDao;
import jp.co.groony.hm.dao.ServiceCategoryDao;
import jp.co.groony.hm.dao.TantouEigyouDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.web.hmmn.HmmnLogic;
import jp.co.groony.hm.web.hmmn.hmmn001.KeiyakuHoukokuExpDao;

/**
 * アプリ購入会社詳細情報
 * @author matuda
 *
 */
public class Hmmn00011Logic extends HmmnLogic {
		
	/**
	 * 販促アプリの購入会社テーブルDAO
	 */
	public CompanyDao companyDao;
	
	/**
	 * 販売促進アプリユーザDAO
	 */
	public HansokuUserDao hansokuUserDao;
	
	/**
	 * 購入サービステーブルDAO
	 */
	public KounyuServiceDao kounyuServiceDao;
	
	/**
	 * 汎用マスタ共通DAO
	 */
	public HanyouMastDao hanyouMastDao;
	
	/**
	 * 担当者テーブルDAO
	 */
	public TantouEigyouDao tantouEigyouDao;
	
	/**
	 * 購入履歴DAO
	 */
	public KeiyakuHoukokuExpDao keiyakuHoukokuExpDao;
	
	/**
	 * サービスカテゴリーテーブルDAO
	 */
	public ServiceCategoryDao serviceCategoryDao;
		
	/**
	 * 販促アプリ購入会社データを取得
	 * @param companyCd
	 * @return
	 */
	public CompanyDto companySelectById( Integer companyCd ){
		
		//販促アプリ購入会社(表示用)をDBより取得
		return this.companyDao.dipCompanyById(companyCd);
		
	}

	
	/**
	 * グループ企業取得
	 * @return
	 */
	public List<CompanyDto> companyGroup( Integer companyCd, int coSyaMeiCutSize, int coAddCutSize, int coTaNameCutSize, String sortType ){
		
		//検索キーの設定
		CompanySKey skey = new CompanySKey();
		skey.setSchCompanyCd(companyCd);
		skey.setCutCoSyaMeiSize(coSyaMeiCutSize);
		skey.setCutCoAddSize(coAddCutSize);
		skey.setCutCoTaNameSize(coTaNameCutSize);
		
		return this.companyDao.selGkigyouBySchKey(skey, sortType);
		
	}
	
	/**
	 * 販売促進アプリユーザデータを取得
	 * @param companyCd
	 * @return
	 */
	public HansokuUserDto hansokuUserSelectByCompanyCd( Integer companyCd ){
		
		List<HansokuUserDto> HansokuUsetLis = this.hansokuUserDao.selectByCompanyCd(companyCd, HmConst.USER_ROLE_ADMIN);
		
		if( HansokuUsetLis.size() > 0 ){
			return HansokuUsetLis.get(0);
		}else{
			return new HansokuUserDto();
		}
		
	}
	
	/**
	 * 画面情報をアプリ購入会社テーブルDTOに設定
	 * @param  ページクラス
	 * @return 
	 */
	public void setPageInfo(final Hmmn00011Page page,CompanyDto coDto,HansokuUserDto hauDto){

		//nullDto対応
		if( coDto == null ){
			coDto = new CompanyDto();
		}
		if( hauDto == null ){
			hauDto = new HansokuUserDto();
		}

		page.coTaName = coDto.getCoTaName();						//担当営業名
		page.coKeiyakuKbnName = coDto.getCoKeiyakuKbnName();		//契約区分		
		page.coSyaMei = coDto.getCoSyaMei();						//会社名
		page.coFurigana = coDto.getCoFurigana();					//フリガナ
		page.coKashira = coDto.getCoKashira();						//頭文字
		page.coPostNo = coDto.getCoPostNo();						//郵便番号
		page.coAddress = coDto.getCoAddress();						//住所
		page.coGyousyuName = coDto.getCoGyousyuName(); 				//業種名
		page.mCoTel = coDto.getCoTel();								//電話番号
		page.coMailAddress = coDto.getCoMailAddress(); 				//メールアドレス
		page.coBikou = coDto.getCoBikou(); 							//備考
		page.haUserName = hauDto.getHaUserName();					//担当者名
		page.coKetName = coDto.getCoKetName();						//決裁者名
		page.coTanTel = coDto.getCoTanTel();						//担当者電話番号(表示用)
		page.coTanMTel = coDto.getCoTanMTel();						//担当者携帯番号(表示用)
		page.mRegDate = coDto.getRegDate();
		
		
			
		
	}
}
