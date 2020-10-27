/**
 * 
 */
package jp.co.groony.hm.web.hmmn.hmmn001;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.ServiceCategoryDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.web.hmmn.HmmnLogic;

/**
 * 商品詳細
 * @author matuda
 *
 */
public class Hmmn00108Logic extends HmmnLogic {
	

	/**
	 * 購入履歴DAO
	 */
	public KeiyakuHoukokuExpDao keiyakuHoukokuExpDao;
	
	/**
	 * サービス利用会社DAO
	 */
	public CompanyDao companyDao;
	
	/**
	 * サービスカテゴリーテーブルDAO
	 */
	public ServiceCategoryDao serviceCategoryDao;
	
	/**
	 * 商品情報セット
	 */
	public void getServiceCat(final Hmmn00108Page page) {

		if (HmConst.SERVICE_KBN_APP.equals(page.serviceKbn)) {
			//基本項目
			KeiyakuHoukokuExpDto kounyuCatDto = this.keiyakuHoukokuExpDao.kounyuCat2(page.companyCd, page.serviceCatCd);
			
			if (null != kounyuCatDto) {

				//項目セット
				//契約報告日
				page.keiyakuRegDate = kounyuCatDto.getRegDate();
				//処理日(サービス開始日)
				page.khSyoriDate = kounyuCatDto.getSyoriYmd();
				//金額
				page.servicePrice = kounyuCatDto.getServicePrice();
				//担当
				page.taEigyoName = kounyuCatDto.getTaEigyoName();
				
				// 契約種別
				if (kounyuCatDto.getKhKeiyakuSyubetu().equals("1")) {
					page.khKeiyakuSyubetu = "本契約";
				} else {
					page.khKeiyakuSyubetu = "無料お試し";
				}
			}
		}

		if (HmConst.SERVICE_KBN_OPTION.equals(page.serviceKbn)) {
			//メルマガ追加購入（回数券方式。未使用だけど残す）
			if (HmConst.SERVICE_CAT_CD_MG_HAISIN.equals(page.serviceCatCd)) {

				//最新追加取得
				KeiyakuHoukokuExpDto kounyuCatDto = this.keiyakuHoukokuExpDao.kounyuCatMgKounyu(page.companyCd);

				if (null != kounyuCatDto) {
					//項目セット
					//商品名
					page.serviceCatName = "メルマガ配信最新追加購入数(" + kounyuCatDto.getCoMgKounyuCnt() + ")";
					//契約報告日
					page.keiyakuRegDate = kounyuCatDto.getRegDate();
					//処理日(サービス開始日)
					page.khSyoriDate = kounyuCatDto.getSyoriYmd();
					//金額
					page.servicePrice = kounyuCatDto.getServicePrice();
					//担当
					page.taEigyoName = kounyuCatDto.getTaEigyoName();
					
					// 契約種別
					if (kounyuCatDto.getKhKeiyakuSyubetu().equals("1")) {
						page.khKeiyakuSyubetu = "本契約";
					} else {
						page.khKeiyakuSyubetu = "無料お試し";
					}					
				}
					
			//メルマガ毎月追加購入(毎月）
			} else if (HmConst.SERVICE_CAT_CD_MG_ADD_HAISIN.equals(page.serviceCatCd)) {
				
				//最新追加取得
				KeiyakuHoukokuExpDto kounyuCatDto = this.keiyakuHoukokuExpDao.kounyuCatMgMonthlyAddCnt(page.companyCd);

				if (null != kounyuCatDto) {
					//項目セット
					//商品名
					page.serviceCatName = "メルマガ配信最新追加購入数(" + kounyuCatDto.getCoMgMonthlyAddCnt() + ")";
					//契約報告日
					page.keiyakuRegDate = kounyuCatDto.getRegDate();
					//処理日(サービス開始日)
					page.khSyoriDate = kounyuCatDto.getSyoriYmd();
					//金額
					page.servicePrice = kounyuCatDto.getServicePrice();
					//担当
					page.taEigyoName = kounyuCatDto.getTaEigyoName();
					
					// 契約種別
					if (kounyuCatDto.getKhKeiyakuSyubetu().equals("1")) {
						page.khKeiyakuSyubetu = "本契約";
					} else {
						page.khKeiyakuSyubetu = "無料お試し";
					}					
				}
			} else {
				//最新契約報告取得
//				//KeiyakuHoukokuExpDto kounyuCatDto = this.keiyakuHoukokuExpDao.kounyuCatOption(page.companyCd);
				//会社情報取得
				CompanyDto coDto = this.companyDao.selectById(page.companyCd);

				if (null != coDto) {
					//契約報告情報
					KeiyakuHoukokuExpDto khDto = new KeiyakuHoukokuExpDto();

					//アプリケーション利用アカウント
					if (HmConst.SERVICE_CAT_CD_APP_ACCUNT.equals(page.serviceCatCd)) {
						
						 if( 10 <= coDto.getCoAppAccunt() ){
							 //アプリ利用アカウント10人以上
							 //金額
							 page.servicePrice = this.serviceCategoryDao.selectById(HmConst.SERVICE_CAT_CD_APP_ACCUNT).getServicePrice() * 3
							 + this.serviceCategoryDao.selectById(HmConst.SERVICE_CAT_CD_APP_ACCUNT_TEN_UP).getServicePrice() * ( coDto.getCoAppAccunt() - 9 );
							 
						 }else{
							 //アプリ利用アカウント10人未満
							 //金額
							 if (coDto.getCoAppAccunt() > 2) {
								page.servicePrice = this.serviceCategoryDao.selectById(HmConst.SERVICE_CAT_CD_APP_ACCUNT).getServicePrice() * (coDto.getCoAppAccunt()-2);
							 } else {
									page.servicePrice = 0;
							 }
						 }
						//最新オプション変更契約報告取得
						khDto = this.keiyakuHoukokuExpDao.selectByAppAccunt(page.companyCd, coDto.getCoAppAccunt());
						
					}

					//メールBOXサイズ
					if (HmConst.SERVICE_CAT_CD_MAIL_BOX.equals(page.serviceCatCd)) {
						//金額
						page.servicePrice = this.serviceCategoryDao.selectById(HmConst.SERVICE_CAT_CD_MAIL_BOX).getServicePrice() * this.getCnt(coDto.getCoMailBoxSize());
						//最新オプション変更契約報告取得
						khDto = this.keiyakuHoukokuExpDao.selectByMailBoxSize(page.companyCd, coDto.getCoMailBoxSize());
					}

					//ジョイントメールアプリケーション数
					if (HmConst.SERVICE_CAT_CD_MAIL_APP.equals(page.serviceCatCd)) {
						//金額
						page.servicePrice = this.serviceCategoryDao.selectById(HmConst.SERVICE_CAT_CD_MAIL_APP).getServicePrice() * this.getCnt(coDto.getCoMailAppCnt());
						//最新オプション変更契約報告取得
						khDto = this.keiyakuHoukokuExpDao.selectByMailAppCnt(page.companyCd, coDto.getCoMailAppCnt());
					}

					//ジョイントメールフォルダ数
					//2010/09/02 ikemoto メールフォルダー数の削除
					/*
					if (HmConst.SERVICE_CAT_CD_MAIL_FOLDER.equals(page.serviceCatCd)) {
						//金額
						page.servicePrice = this.serviceCategoryDao.selectById(HmConst.SERVICE_CAT_CD_MAIL_FOLDER).getServicePrice() * this.getCnt(coDto.getCoMailFolderCnt());
						//最新オプション変更契約報告取得
						khDto = this.keiyakuHoukokuExpDao.selectByMailFolderCnt(page.companyCd, coDto.getCoMailFolderCnt());
					}
					*/
					//グループ企業用統合
					if (HmConst.SERVICE_CAT_CD_GROUP.equals(page.serviceCatCd)) {
						//金額
						page.servicePrice = this.serviceCategoryDao.selectById(HmConst.SERVICE_CAT_CD_GROUP).getServicePrice();
						//最新オプション変更契約報告取得
						khDto = this.keiyakuHoukokuExpDao.selectByAppGroup( page.companyCd, true );
					}

					//顧客管理レコード数
					if (HmConst.SERVICE_CAT_CD_KOKYAKU_RECORD.equals(page.serviceCatCd)) {
						//金額
						page.servicePrice = this.serviceCategoryDao.selectById(HmConst.SERVICE_CAT_CD_KOKYAKU_RECORD).getServicePrice() * this.getCnt(coDto.getCoKokyakuRecordCnt());
						//最新オプション変更契約報告取得
						khDto = this.keiyakuHoukokuExpDao.selectByKokyakuRecordCnt(page.companyCd, coDto.getCoKokyakuRecordCnt());
					}
					
					//店舗数
					if (HmConst.SERVICE_CAT_CD_TENPO_CNT.equals(page.serviceCatCd)) {
						//金額
						page.servicePrice = 
							this.serviceCategoryDao.selectById(HmConst.SERVICE_CAT_CD_TENPO_CNT).getServicePrice() * 
							this.getCnt(coDto.getCoTenpoCnt());
						//最新オプション変更契約報告取得
						khDto = 
							this.keiyakuHoukokuExpDao.selectByTenpoCnt(page.companyCd, coDto.getCoTenpoCnt());
					}
					
					//POS端末数
					if (HmConst.SERVICE_CAT_CD_POS_TERM_CNT.equals(page.serviceCatCd)) {
						//金額
						page.servicePrice = 
							this.serviceCategoryDao.selectById(HmConst.SERVICE_CAT_CD_POS_TERM_CNT).getServicePrice() * 
							this.getCnt(coDto.getCoPosTermCnt());
						//最新オプション変更契約報告取得
						khDto = 
							this.keiyakuHoukokuExpDao.selectByPosTermCnt(page.companyCd, coDto.getCoPosTermCnt());
					}
					
					if( null == khDto  ){
						//初期契約報告から対象のオプション契約の場合に初期契約報告情報取得
						khDto = this.keiyakuHoukokuExpDao.selectByFast(page.companyCd);
					}
					//契約報告日
					page.keiyakuRegDate = khDto.getRegDate();
					//処理日(サービス開始日)
					page.khSyoriDate = khDto.getSyoriYmd();
					//担当
					page.taEigyoName = khDto.getTaEigyoName();
					
					// 契約種別
					if (khDto.getKhKeiyakuSyubetu().equals("1")) {
						page.khKeiyakuSyubetu = "本契約";
					} else {
						page.khKeiyakuSyubetu = "無料お試し";
					}					
					
				}
			}

		}

	}
	
	/**
	 * オプション課金対象数取得
	 * @param i
	 * @return
	 */
	private Integer getCnt( Integer i ){
		
		//null処理
		 if( null == i ) i = 0;
		//初期値サービス処理
		 if( i >= 1 ) i = i - 1;
		 
		return i;
		
	}
	
}
