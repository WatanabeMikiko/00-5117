/**
 * 
 */
package jp.co.groony.hm.web.hmmn.hmmn001;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.KounyuServiceDao;
import jp.co.groony.hm.dao.ServiceDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KounyuServiceDto;
import jp.co.groony.hm.dto.ServiceDto;
import jp.co.groony.hm.web.hmmn.HmmnLogic;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;

/**
 * サービスの追加・変更画面
 * @author matuda
 *
 */
public class Hmmn00106Logic extends HmmnLogic {
	
	
	/**
	 * アプリサービステーブルDTO
	 */
	public ServiceDao serviceDao;
	
	/**
	 * 販促アプリの購入会社テーブルDAO
	 */
	public CompanyDao companyDao;
	
	/**
	 * 購入アプリサービステーブルDAO
	 */
	public KounyuServiceDao kounyuServiceDao;
	
	
	/**
	 * 販売促進アプリサービステーブルからフォーム用リストへ
	 * @return フォーム用リスト
	 */
	public List<FormListDto> getServiceFormList() {
		
		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

			//販売促進アプリサービス取得
			final List<ServiceDto> serviceList = this.serviceDao.selectAll();
			
	        for(ServiceDto svdto : (List<ServiceDto>) serviceList)
	        {
	    		final FormListDto fldto = new FormListDto(svdto.getServiceName(), svdto.getServiceCd());
	    		formList.add(fldto);
	        }
		
		return formList;
	}
	
	/**
	 * サービス項目取得
	 * @return　新規は項目データ初期化　更新はＤＢデータ取得
	 */
	public void getService(final Hmmn00106Page page){
		
		if( page.upDateFlg ) {	//更新
			
			//場合アプリ購入会社データ取得
			CompanyDto coDto = this.companyDao.selectById(page.companyCdOld);
		
			if (coDto.getCoAppAccunt() >= 10) {
				//アカウント区分10人以上
				page.coAppAccuntKubun = HmConst.APP_ACCUNT_KUBN_B;
				//アカウント数入力セット
				page.coAppAccuntInput = coDto.getCoAppAccunt();
			} else {
				//アカウント区分10人未満
				page.coAppAccuntKubun = HmConst.APP_ACCUNT_KUBN_S;
				//アカウントコードセット
				page.coAppAccuntCd = coDto.getCoAppAccunt();
			}

			//販売促進アプリサービス選択項目
			page.coApp = this.kounyuServiceDao.getServiceCdByCompanyCd(page.companyCdOld);
			//アプリケーション利用アカウント数セット
			page.coAppAccunt = coDto.getCoAppAccunt();
			//販売促進アプリサービスリストセット
			page.kounyuServiceItems = this.kounyuServiceDao.selectByCompanyCd(page.companyCdOld);

		}else{	//新規登録
			
			page.coAppAccuntKubun = HmConst.APP_ACCUNT_KUBN_S;			//アカウント数区分10人未満
			page.coAppAccuntCd = null;									//アカウント数選択値
			page.coAppAccuntInput = null;								//アカウント数入力値
			page.coApp = null;											//サービス選択値
			page.coMailBoxSize = null;									//メールＢＯＸ選択値
			page.kounyuServiceItems = new ArrayList<KounyuServiceDto>();//販売促進サービスリスト
			
		}
	}
	
	/**
	 * 販売促進アプリサービスリストセット(顧客登録・変更画面表示用)
	 * @param kounyuServiceItems
	 * @param coApp
	 */
	public void setKounyuServiceItems(final List<KounyuServiceDto> kounyuServiceItems, int[] coApp){
					
		if( coApp.length != 0 ){
			for (int i = 0; i < coApp.length; i++) {
				
				ServiceDto seDto = this.serviceDao.selectById(String.valueOf(coApp[i]));
				KounyuServiceDto ksedto = new KounyuServiceDto();
				
				ksedto.setServiceCd(seDto.getServiceCd());			//サービスコード
				ksedto.setServiceName(seDto.getServiceName());		//サービス名
//				ksedto.setServicePrice(seDto.getServicePrice());	//価格
				ksedto.setSrvGrpCd(seDto.getSrvGrpCd());			//サービスグループ
				
				kounyuServiceItems.add(ksedto);
			}
		}
	}
	
	/**
	 * アプリケーション利用アカウント数セット
	 * @param page
	 */
	public void setCoAppAccunt(final Hmmn00106Page page ){
		if (page.coAppAccuntKubun != HmConst.APP_ACCUNT_KUBN_S){
			page.coAppAccunt = page.coAppAccuntCd;
		}else{
			page.coAppAccunt = page.coAppAccuntInput;
		}
	}
	
	/**
	 * 担当営業登録データチェック
	 * 
	 * @param ページクラス
	 * @return 
	 */
	public void validateData(final Hmmn00106Page page) throws SRuntimeException {

		if (page.coAppAccuntKubun != HmConst.APP_ACCUNT_KUBN_S
				&& page.coAppAccuntKubun != HmConst.APP_ACCUNT_KUBN_B) {
			// アカウント数区分選択されていない
			throw new SRuntimeException("Eapp2011");
		}
		if (page.coAppAccuntKubun == HmConst.APP_ACCUNT_KUBN_S
				&& page.coAppAccuntCd == null) {
			// アカウント数区分10人未満でアカウント数選択されていない
			throw new SRuntimeException("Eapp2012");
		}
		if (page.coAppAccuntKubun == HmConst.APP_ACCUNT_KUBN_B) {
			if (page.coAppAccuntInput == null) {
				// アカウント数区分10人以上でアカウント数入力されていない
				throw new SRuntimeException("Eapp2013");
			} else {
				if (page.coAppAccuntInput < 10) {
					// アカウント数区分10人以上で入力されたアカウント数が10人以上でない
					throw new SRuntimeException("Eapp2013");
				}
			}

		}
		if (page.coApp.length != 0) {
			for (int i = 0; i < page.coApp.length; i++) {
				if (page.coApp[i] == HmConst.SERVICE_CD_MAILE_PRO
						&& GrStr.isBlank(page.coMailBoxSize)) {
					// ジョイントメール選択時にメールＢＯＸサイズを選択していない。
					throw new SRuntimeException("Eapp2014");
				}

			}
		}
	}

}
