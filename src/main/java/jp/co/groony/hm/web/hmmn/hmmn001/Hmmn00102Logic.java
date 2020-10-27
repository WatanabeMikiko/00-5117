/**
 * 
 */
package jp.co.groony.hm.web.hmmn.hmmn001;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.CompanySKey;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.KounyuServiceDao;
import jp.co.groony.hm.dao.KounyuServiceHistoryDao;
import jp.co.groony.hm.dao.ServiceCategoryDao;
import jp.co.groony.hm.dao.TantouEigyouDao;
import jp.co.groony.hm.dao.UserConnectionDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.ServiceCategoryDto;
import jp.co.groony.hm.dto.UserConnectionDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * アプリ購入会社詳細情報
 * @author matuda
 *
 */
public class Hmmn00102Logic extends Hmmn001Logic {
		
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
	
	
	public KounyuServiceHistoryDao kounyuServiceHistoryDao;
	
	
	/**
	 * サービスカテゴリーテーブルDAO
	 */
	public ServiceCategoryDao serviceCategoryDao;
	
	/**
	 * ログイン履歴情報TBL DAO
	 */
	public UserConnectionDao userConnectionDao;
	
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
		
		List<HansokuUserDto> HansokuUsetLis = this.hansokuUserDao.selectByRoleKbn(companyCd, HmConst.USER_ROLE_ADMIN, true);
		
		if( HansokuUsetLis.size() > 0 ){
			return HansokuUsetLis.get(0);
		}else{
			return new HansokuUserDto();
		}
		
	}
	
	/**
	 * 購入履歴取得
	 * @param companyCd
	 * @return
	 */
	public List<MonthlyDto> getKounyuRireki( Integer companyCd, int priceOff){
		
		List<MonthlyDto> kounyuRirekiLis = new ArrayList<MonthlyDto>();
		
		//最初の日付
		Date first = this.keiyakuHoukokuExpDao.minSyoriDate(companyCd);
		//最初の処理日付が無い場合処理無し
		if( first == null )return kounyuRirekiLis;

		//現在の日付
		Date now = GrDate.getSysDate();
		//未来日の処理日付の場合処理無し
		if( now.before(first) )return kounyuRirekiLis;
		
		//履歴最終月
		String endYm = GrDate.dateToStr(GrDate.addMonth( first, -1), "yyyy-MM");

//		for (Date dispDat = now ;!GrDate.dateToStr(dispDat, "yyyy-MM").equals(endYm); dispDat = GrDate.addMonth( dispDat, -1)) {
		
		for (Date dispDat = GrDate.addMonth( now, - 1 ) ;!GrDate.dateToStr(dispDat, "yyyy-MM").equals(endYm); dispDat = GrDate.addMonth( dispDat, -1)) {
		//購入履歴リスト
			MonthlyDto monthlyDto = new MonthlyDto();

			// 2010/11/24 hamada add
			// 現在の締め日は末日
			//表示年月
			String dispMonth = GrDate.dateToStr(dispDat, "yyyy-MM");
			//合計金額取得
//			//課金開始取得の今月の月末15日前取得
//			String sime = dispMonth + "-" + String.valueOf(GrDate.monthEndDayByDate( dispDat) - 13 );
//			String sime = GrDate.dateToStr(GrDate.addMonth(dispDat,1),"yyyy-MM") + "-" + String.valueOf("01");

			String sime = GrDate.dateToStr(dispDat,"yyyy-MM") + "-" + String.valueOf(GrDate.monthEndDayByDate( dispDat));
			
			
			
			//ジョイントメール取得日付
			String simeMeilPro = this.keiyakuHoukokuExpDao.getSimeMeilPro( companyCd, dispMonth, sime);
			if( GrStr.isBlank(simeMeilPro) ){
				//ジョイントメール契約が存在しない場合締め日を返す
				simeMeilPro = sime;
			}
			
			//POS取得日付
			String simePos = this.keiyakuHoukokuExpDao.getSimePos( companyCd, dispMonth, sime);			
			if( GrStr.isBlank(simePos) ){
				//POS契約が存在しない場合締め日を返す
				simePos = sime;
			}
			
			// 2010/11/30 hamada add
			//購入合計金額取得(基本項目)
			// 最初は顧客管理抜きの金額で取得
			Integer goukeiPrice = this.keiyakuHoukokuExpDao.getGoukeiKingaku2(companyCd, dispMonth, sime, HmConst.SERVICE_CAT_CD_KOKYAKU);
			// 顧客管理抜きで取得できなければ顧客管理ありで取得
			if (goukeiPrice == null) {
				goukeiPrice = this.keiyakuHoukokuExpDao.getGoukeiKingaku2(companyCd, dispMonth, sime, "");
			}
			
			if( goukeiPrice == null ){
				//購入金額が存在しない場合0を返す
				goukeiPrice = 0;
			}
			//メルマガ追加購入（当月のみ課金）
			Integer goukeiPriceMg = this.keiyakuHoukokuExpDao.getGoukeiKingakuMg2(companyCd, dispMonth, sime, simeMeilPro);
			if( goukeiPriceMg != null ){
				goukeiPrice = goukeiPrice + goukeiPriceMg;
			}
			
			
			
			// 2010/12/01 hamada add 
			// 課金条件が違うものをSUMしており、さらに現在使っていないグループ企業の値が取得できていないため
			// 結果がおかしい、とりあえず現在使用しているアプリケーションアカウントと顧客管理を別クエリで取得し
			// 取得結果を足す方法に変更する
			
			KeiyakuHoukokuExpDto kheDto = this.keiyakuHoukokuExpDao.getOptionAppAcountAndKokyakuRecordCnt(companyCd, sime);
			Integer goukeiPriceOption = 0;
			if (kheDto != null)	{
				// アプリケーションアカウントの金額算出
				// 3～6人以上が課金対象
				if (kheDto.getCoAppAccunt() != null && kheDto.getCoAppAccunt() > 2) {
					// 人数よって紐づくレコードが違うので注意
					// 9人以下の場合
					if (kheDto.getCoAppAccunt() <= 3) {
						goukeiPriceOption = goukeiPriceOption + ((kheDto.getCoAppAccunt()  -2)
							* this.serviceCategoryDao.selectById(HmConst.SERVICE_CAT_CD_APP_ACCUNT).getServicePrice());
					} else {
						// 10人以上の場合
						goukeiPriceOption = goukeiPriceOption + (3 * this.serviceCategoryDao.selectById(HmConst.SERVICE_CAT_CD_APP_ACCUNT).getServicePrice());
						goukeiPriceOption = goukeiPriceOption + ((kheDto.getCoAppAccunt() -9) 
							* this.serviceCategoryDao.selectById(HmConst.SERVICE_CAT_CD_APP_ACCUNT_TEN_UP).getServicePrice());
					}
				}
				// 顧客管理レコードの金額算出
				if (kheDto.getCoKokyakuRecordCnt() != null && kheDto.getCoKokyakuRecordCnt() > 0) {
					// 課金対象
					if (kheDto.getCoKokyakuRecordCnt() > 1) {
						goukeiPriceOption = goukeiPriceOption + (kheDto.getCoKokyakuRecordCnt() -1)
							* this.serviceCategoryDao.selectById(HmConst.SERVICE_CAT_CD_KOKYAKU_RECORD).getServicePrice();
					}
				}
			}
			
//			Integer goukeiPriceOption = this.keiyakuHoukokuExpDao.getGoukeiKingakuOption(companyCd, sime);
			//アプリケーション利用アカウント9人以下割引フラグ　2008-01-12初期登録必須オプションの為不要と思われるが制御
			boolean appAcPrOffFlg = false;
			if( goukeiPriceOption != null ){
				goukeiPrice = goukeiPrice + goukeiPriceOption;
				appAcPrOffFlg = true;
			}
			
			//ジョイントメールオプション金額取得
			Integer goukeiPriceMPro = this.keiyakuHoukokuExpDao.getGoukeiKingakuMPro(companyCd, simeMeilPro);
			if( goukeiPriceMPro != null ){
				goukeiPrice = goukeiPrice + goukeiPriceMPro;
			}
			
			//POSオプション金額取得
			Integer goukeiPricePOS = this.keiyakuHoukokuExpDao.getGoukeiKingakuPos(companyCd, simePos);
			if( goukeiPricePOS != null ){
				goukeiPrice = goukeiPrice + goukeiPricePOS;
			}
			
			//月間リストに表示項目セット
			monthlyDto.setDispMonth( dispMonth );
			
			//アプリ追加数取得（基本サービスの顧客管理以外）
			Integer appCnt = this.keiyakuHoukokuExpDao.getAddAppCnt(companyCd, dispMonth, sime);
			
			if( null == appCnt ) appCnt = 0;
			
			//2010/11/24 hamada add
			// 現在割引は行っていないためコメントアウト
//			if( 0 < appCnt ){
//				goukeiPrice = goukeiPrice
//				//1アプリサービス分割引（1050円）
//				- priceOff;
//			}
//				//無料オプション料金割引
////				- this.serviceCategoryDao.selectById(HmConst.SERVICE_CAT_CD_APP_ACCUNT).getServicePrice();
////				- this.serviceCategoryDao.selectById(HmConst.SERVICE_CAT_CD_KOKYAKU_RECORD).getServicePrice();Daoで初期オプション無料考慮
//				
////			}else{
////				goukeiPrice = goukeiPrice
////				//無料オプション料金割引
////				- this.serviceCategoryDao.selectById(HmConst.SERVICE_CAT_CD_APP_ACCUNT).getServicePrice();
//////				- this.serviceCategoryDao.selectById(HmConst.SERVICE_CAT_CD_KOKYAKU_RECORD).getServicePrice();Daoで初期オプション無料考慮
////			}
//			if( appAcPrOffFlg ){
//				goukeiPrice = goukeiPrice
//				//無料オプション料金割引
//				- this.serviceCategoryDao.selectById(HmConst.SERVICE_CAT_CD_APP_ACCUNT).getServicePrice();
//			}
			
			if( 0 > goukeiPrice )goukeiPrice = 0;
			monthlyDto.setGoukeiPrice( goukeiPrice );

			//月刊データを購入履歴リストにセット
			kounyuRirekiLis.add( monthlyDto );
			
		}
		
		return kounyuRirekiLis;
		
	}
	
	/**
	 * 割引フラグセット
	 * @param companyCd
	 * @param priceOff
	 * @return
	 */
	public boolean waribikiFlg( Integer companyCd ){
		
		//現在の日付
		Date now = GrDate.getSysDate();
		//当月の締め日取得
		String sime = GrDate.dateToStr( now, "yyyy-MM") + "-" + String.valueOf(GrDate.monthEndDayByDate( now ) - 14 );
		//アプリ追加数取得（基本サービスの顧客管理以外）
		Integer appCnt = this.keiyakuHoukokuExpDao.getAddAppCnt(companyCd, GrDate.dateToStr( now, "yyyy-MM"), sime);
			
		if( null == appCnt ) appCnt = 0;
		
		if( 1 <= appCnt ){
			return true;
		}else{
			return false;
		}
	}
	
	
	/**
	 * 購入サービス取得
	 * @param companyCd
	 * @return
	 */
	public List<ServiceCategoryDto> getKounyuService( Integer companyCd ){
		
		//最初の日付(利用開始日	)
		Date first = this.keiyakuHoukokuExpDao.minSyoriDate(companyCd);

		//最初の処理日付が無い場合処理無し
		if( first == null )return new ArrayList<ServiceCategoryDto>();
		
		//現在の日付
		Date now = GrDate.getSysDate();
		
		// 2010/11/24 hamada add
		// 現在の締め日は中締めではなく末締めのため変更
		//当月の締め日取得（月末から１５日前の利用日だと課金）
		String sime = GrDate.dateToStr( now, "yyyy-MM") + "-" + String.valueOf("01");
//		String sime = GrDate.dateToStr( now, "yyyy-MM") + "-" + String.valueOf(GrDate.monthEndDayByDate( now ) - 14 );
		
		//基本サービス
		List<ServiceCategoryDto> kounyuSvList = this.serviceCategoryDao.getKounyuService2(companyCd, sime);

//↓↓↓↓↓↓↓↓↓↓オプション料金↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓		
		// 当月解約項目取得
		List<KeiyakuHoukokuExpDto> kaiyakuList = 
			this.keiyakuHoukokuExpDao.kaiyaku2(companyCd, GrDate.dateToStr( now, "yyyy-MM"), sime);
		
		// 当月解約カテゴリーコードリスト作成
		List<String> outSCateCdList = new ArrayList<String>();
		
		// ジョイントメール解約フラグ
		boolean KaiyakuMeilProFlg = false;
		
		// 処理日付(YYYY-MM-DD)
		String KaiyakuMeilProSyoriYmd = null;
		
		// ジョイントメール締め日 
		// 途中解約などの場合など
		String simeMeilPro = null;
		
		// POS解約フラグ
		boolean KaiyakuPosFlg = false;
		
		// 処理日付(YYYY-MM-DD)
		String KaiyakuPosSyoriYmd = null;
		
		// POS締め日
		// 途中解約の場合など
		String simePos = null;
		
		// 解約項目処理
		if (kaiyakuList != null) {
			for (KeiyakuHoukokuExpDto kaiyakuDto : (List<KeiyakuHoukokuExpDto>) kaiyakuList) {
				// 解約カテゴリーコードセット
				outSCateCdList.add(kaiyakuDto.getServiceCatCd());
				if (kaiyakuDto.isMeilProFlg()) {
					// ジョイントメール解約の場合trueセット(解約直前のオプション取得の為)
					KaiyakuMeilProFlg = true;
					if(Integer.parseInt(sime.substring(8,10)) > Integer.parseInt(kaiyakuDto.getSyoriYmd().substring(8,10))){
						// 締め日前に解約の場合ジョイントメール解約の処理日付セット(解約直前のオプション取得の為)
						KaiyakuMeilProSyoriYmd = kaiyakuDto.getSyoriYmd();
					}else{
						// 締め日セット(末日)
						KaiyakuMeilProSyoriYmd = sime;
					}
				}
				if (kaiyakuDto.isPosFlg()) {
					// Pos解約の場合trueセット(解約直前のオプション取得の為)
					KaiyakuPosFlg = true;
					if(Integer.parseInt(sime.substring(8,10)) > 
						Integer.parseInt(kaiyakuDto.getSyoriYmd().substring(8,10))){
						
						// 締め日前に解約の場合ジョイントメール解約の処理日付セット(解約直前のオプション取得の為)
						KaiyakuPosSyoriYmd = kaiyakuDto.getSyoriYmd();
					}else{
						// 締め日セット(末日)
						KaiyakuPosSyoriYmd = sime;
					}
				}
			}
		}
		// ジョイントメールオプション締め日セット
		if( KaiyakuMeilProFlg ){
			// ジョイントメール解約の処理日付をセット
			simeMeilPro = KaiyakuMeilProSyoriYmd;
		}else{
			// 締め日(末日)をセット
			simeMeilPro = sime;
		}
		// POSオプション締め日セット
		if( KaiyakuPosFlg ){
			// POS解約の処理日付をセット
			simePos = KaiyakuPosSyoriYmd;
		}else{
			// 締め日(末日)をセット
			simePos = sime;
		}
		
		// 当月契約中取得(オプション末日締め)17
		KeiyakuHoukokuExpDto keiyakutyuOptionDto = this.keiyakuHoukokuExpDao.keiyakutyuOption(companyCd, sime);
		
		// 当月契約中取得(ジョイントメールオプション)17
		KeiyakuHoukokuExpDto keiyakutyuMProOptionDto = this.keiyakuHoukokuExpDao.keiyakutyuMProOption(companyCd, simeMeilPro);

		// 当月契約中取得(POSオプション)17
		KeiyakuHoukokuExpDto keiyakutyuPosOptionDto = this.keiyakuHoukokuExpDao.keiyakutyuPosOption(companyCd, simePos);
		
		// 当月追加メルマガ購入数情報取得
		List<KeiyakuHoukokuExpDto> tuiakList = this.keiyakuHoukokuExpDao.tuikaMgKounyuCnt(companyCd, GrDate.getSysDateTimeStr("yyyy-MM"), sime, outSCateCdList);
		int mgKounyuPr = 0;
		
		for( KeiyakuHoukokuExpDto keiDto : (List<KeiyakuHoukokuExpDto>) tuiakList ){
			// 2010/11/25 hamada add
			// 無料お試し対応
			if (keiDto.getKhKeiyakuSyubetu().equals("1")) {
				mgKounyuPr = mgKounyuPr + keiDto.getServicePrice();
			}
//			mgKounyuPr = mgKounyuPr + keiDto.getServicePrice();
		}
		// 当月追加メルマガ購入数情報取得
		List<KeiyakuHoukokuExpDto> tuiakList2 = this.keiyakuHoukokuExpDao.tuikaMgMonthlyAddCnt(companyCd, GrDate.getSysDateTimeStr("yyyy-MM"), sime, outSCateCdList);
		int mgKounyuPr2 = 0;
		
		for( KeiyakuHoukokuExpDto keiDto : (List<KeiyakuHoukokuExpDto>) tuiakList2 ){
			// 2010/11/25 hamada add
			// 無料お試し対応
			if (keiDto.getKhKeiyakuSyubetu().equals("1")) {
				mgKounyuPr2 = mgKounyuPr2 + keiDto.getServicePrice();
			}
//			mgKounyuPr2 = mgKounyuPr2 + keiDto.getServicePrice();
		}
		
//↑↑↑↑↑↑↑↑↑↑オプション料金↑↑↑↑↑↑↑↑↑↑↑↑↑			
		

		// 購入リスト
		List<ServiceCategoryDto> kounyuList = new ArrayList<ServiceCategoryDto>();
		
		// オプション取得のためアプリ購入会社テーブルデータ取得
		CompanyDto companyDto = this.companyDao.dipCompanyById(companyCd);
		
		// アカウント取得
		Integer intCoAppAccount = this.keiyakuHoukokuExpDao.getCoAppAccount(companyCd);
		
		for( ServiceCategoryDto scDto : (List<ServiceCategoryDto>)kounyuSvList ){
			// 2010/11/24 hamada add
			// 基本サービスの契約状況取得
			scDto.setKeiyakuSyubetu(this.getKeiyakuSyubetu(companyCd, scDto.getServiceCd()));
			// 契約種別がお試しの場合、金額に0をセット
			if (scDto.getKeiyakuSyubetu() != null) {
				if (scDto.getKeiyakuSyubetu().equals(HmConst.KH_KEIYAKU_SYUBETU_PRE)) {
					scDto.setServicePrice(0);
				}
			}
			
			if( HmConst.SERVICE_CAT_CD_KOKYAKU.equals(scDto.getServiceCatCd())){
				// 2010/11/24 hamada add
				// 顧客管理は他のサービスに含まれるため、顧客管理のみの場合のみ表示
				if (kounyuSvList.size() == 1) {
	//				購入リストに基本サービスセット
					kounyuList.add( scDto );
				}
////				購入リストに基本サービスセット
//				kounyuList.add( scDto );

				
				if( companyDto.getCoKokyakuRecordCnt()!= null && companyDto.getCoKokyakuRecordCnt() != 0 ){
					ServiceCategoryDto sCateDto = new ServiceCategoryDto();
					sCateDto.setServiceCatCd(HmConst.SERVICE_CAT_CD_KOKYAKU_RECORD);
					sCateDto.setServiceKbn(HmConst.SERVICE_KBN_OPTION);
					sCateDto.setServiceCatName("顧客管理レコード数(" + hanyouMastDao.selectById(HmConst.HCD_KOKYAKU_RECORD_CNT, String.valueOf( companyDto.getCoKokyakuRecordCnt() ) ).getItemName() + ")");
					
					if( null == keiyakutyuOptionDto || null == keiyakutyuOptionDto.getCoKokyakuRecordPrice()){
						//料金表示フラグセット
						sCateDto.setPriceFlg( false );
					}else{
						// 2010/11/24 hamada add
						// 割引はしない
						//オプション料金セット（初期値5000顧客管理レコード数金額割引）
						sCateDto.setServicePrice(keiyakutyuOptionDto.getCoKokyakuRecordPrice() - this.serviceCategoryDao.selectById(HmConst.SERVICE_CAT_CD_KOKYAKU_RECORD).getServicePrice());

						//割引金額が料金以上の場合0をセット
						if( 0 > sCateDto.getServicePrice() )sCateDto.setServicePrice(0);
						
						//料金表示フラグセット
						sCateDto.setPriceFlg( this.setPriceFlg(sCateDto.getServicePrice()) );
					}
//					購入リストにオプションセット
					kounyuList.add( sCateDto );
					
				}
			}
			if( HmConst.SERVICE_CAT_CD_PRO.equals(scDto.getServiceCatCd())){

//				購入リストに基本サービスセット
				kounyuList.add( scDto );
			
				if( companyDto.getCoMailBoxSize() != null && companyDto.getCoMailBoxSize() != 0 ){
					ServiceCategoryDto sCateDto = new ServiceCategoryDto();
					sCateDto.setServiceCatCd(HmConst.SERVICE_CAT_CD_MAIL_BOX);
					sCateDto.setServiceKbn(HmConst.SERVICE_KBN_OPTION);
					sCateDto.setServiceCatName("メールBOXサイズ(" + hanyouMastDao.selectById(HmConst.HCD_MAIL_BOX_SIZE, String.valueOf( companyDto.getCoMailBoxSize() ) ).getItemName() + ")");
					if( null == keiyakutyuMProOptionDto ){
						//料金表示フラグセット
						sCateDto.setPriceFlg( false );
					}else{
						//オプション料金セット
						sCateDto.setServicePrice(keiyakutyuMProOptionDto.getCoMailBoxSizePrice());
						//料金表示フラグセット
						sCateDto.setPriceFlg( this.setPriceFlg(sCateDto.getServicePrice()) );
					}
					//購入リストにオプションセット
					kounyuList.add( sCateDto );
				}
				if( companyDto.getCoMailAppCnt() != null && companyDto.getCoMailAppCnt() != 0 ){
					ServiceCategoryDto sCateDto = new ServiceCategoryDto();
					sCateDto.setServiceCatCd(HmConst.SERVICE_CAT_CD_MAIL_APP);
					sCateDto.setServiceKbn(HmConst.SERVICE_KBN_OPTION);
					sCateDto.setServiceCatName("メールアプリケーション数(" + hanyouMastDao.selectById(HmConst.HCD_MAIL_APP_CNT, String.valueOf( companyDto.getCoMailAppCnt() ) ).getItemName() + ")");
					if( null == keiyakutyuMProOptionDto ){
						//料金表示フラグセット
						sCateDto.setPriceFlg( false );
					}else{
						//オプション料金セット
						
						
						
						sCateDto.setServicePrice( keiyakutyuMProOptionDto.getCoMailAppPrice() );
						//料金表示フラグセット
						sCateDto.setPriceFlg( this.setPriceFlg(sCateDto.getServicePrice()) );
					}
					//購入リストにオプションセット
					kounyuList.add( sCateDto );
					
				}
				//2010/09/02 ikemoto メールフォルダー数の削除
				/*
				if( companyDto.getCoMailFolderCnt() != null && companyDto.getCoMailFolderCnt() != 0 ){
					ServiceCategoryDto sCateDto = new ServiceCategoryDto();
					sCateDto.setServiceCatCd(HmConst.SERVICE_CAT_CD_MAIL_FOLDER);
					sCateDto.setServiceKbn(HmConst.SERVICE_KBN_OPTION);
					sCateDto.setServiceCatName("メールフォルダー数(" + hanyouMastDao.selectById(HmConst.HCD_MAIL_FOLDER_CNT, String.valueOf( companyDto.getCoMailFolderCnt() ) ).getItemName() + ")");
					if( null == keiyakutyuMProOptionDto ){
						//料金表示フラグセット
						sCateDto.setPriceFlg( false );
					}else{
						//オプション料金セット
						sCateDto.setServicePrice(keiyakutyuMProOptionDto.getCoMailFolderPrice());
						//料金表示フラグセット
						sCateDto.setPriceFlg( this.setPriceFlg(sCateDto.getServicePrice()) );
					}
					//購入リストにオプションセット
					kounyuList.add( sCateDto );
					
				}
				*/
			}
			if( HmConst.SERVICE_CAT_CD_MM.equals(scDto.getServiceCatCd())){

//				購入リストに基本サービスセット
				kounyuList.add( scDto );
				if( companyDto.getCoMgKounyuCnt() != null && companyDto.getCoMgKounyuCnt() != 0 ){
					ServiceCategoryDto sCateDto = new ServiceCategoryDto();
					sCateDto.setServiceCatCd(HmConst.SERVICE_CAT_CD_MG_HAISIN);
					sCateDto.setServiceKbn(HmConst.SERVICE_KBN_OPTION);
					sCateDto.setServiceCatName("メルマガ配信追加購入数(" + companyDto.getCoMgKounyuCnt() + ")");
					//オプション料金セット
					sCateDto.setServicePrice( mgKounyuPr );
					//料金表示フラグセット
					sCateDto.setPriceFlg( this.setPriceFlg(sCateDto.getServicePrice()) );
					//購入リストにオプションセット
					kounyuList.add( sCateDto );
					
				}
				/* 2009/09/30 ikemoto
				 * メルマガ追加配信数を毎月に変更
				 * 前に追加したものは使用しないが残す
				 */
				if( companyDto.getCoMgMonthlyAddCnt() != null && companyDto.getCoMgMonthlyAddCnt() != 0 ){
					ServiceCategoryDto sCateDto = new ServiceCategoryDto();
					sCateDto.setServiceCatCd(HmConst.SERVICE_CAT_CD_MG_ADD_HAISIN);
					sCateDto.setServiceKbn(HmConst.SERVICE_KBN_OPTION);
					
					sCateDto.setServiceCatName("メルマガ追加配信(" + tuiakList2.size() + ")");
//					sCateDto.setServiceCatName("メルマガ追加配信(" + companyDto.getCoMgMonthlyAddCnt() + ")");
					//オプション料金セット
					sCateDto.setServicePrice( mgKounyuPr2 );
					//料金表示フラグセット
					sCateDto.setPriceFlg( this.setPriceFlg(sCateDto.getServicePrice()) );
					//購入リストにオプションセット
					kounyuList.add( sCateDto );
					
				}
			}
			
			if( HmConst.SERVICE_CAT_CD_POS.equals(scDto.getServiceCatCd())){

//				購入リストに基本サービスセット
				kounyuList.add( scDto );
			
				if( companyDto.getCoTenpoCnt() != null && companyDto.getCoTenpoCnt() != 0 ){
					ServiceCategoryDto sCateDto = new ServiceCategoryDto();
					sCateDto.setServiceCatCd(HmConst.SERVICE_CAT_CD_TENPO_CNT);
					sCateDto.setServiceKbn(HmConst.SERVICE_KBN_OPTION);
					sCateDto.setServiceCatName("店舗数(" + String.valueOf( companyDto.getCoTenpoCnt() )  + ")");
					if( null == keiyakutyuPosOptionDto ){
						//料金表示フラグセット
						sCateDto.setPriceFlg( false );
					}else{
						//オプション料金セット
						sCateDto.setServicePrice(keiyakutyuPosOptionDto.getCoTenpoCntPrice());
						//料金表示フラグセット
						sCateDto.setPriceFlg( this.setPriceFlg(sCateDto.getServicePrice()) );
					}
					//購入リストにオプションセット
					kounyuList.add( sCateDto );
				}
				if( companyDto.getCoPosTermCnt() != null && companyDto.getCoPosTermCnt() != 0 ){
					ServiceCategoryDto sCateDto = new ServiceCategoryDto();
					sCateDto.setServiceCatCd(HmConst.SERVICE_CAT_CD_POS_TERM_CNT);
					sCateDto.setServiceKbn(HmConst.SERVICE_KBN_OPTION);
					sCateDto.setServiceCatName("POS端末数(" + String.valueOf( companyDto.getCoPosTermCnt() ) + ")");
					if( null == keiyakutyuPosOptionDto ){
						//料金表示フラグセット
						sCateDto.setPriceFlg( false );
					}else{
						//オプション料金セット
						sCateDto.setServicePrice( keiyakutyuPosOptionDto.getCoPosTermCntPrice() );
						//料金表示フラグセット
						sCateDto.setPriceFlg( this.setPriceFlg(sCateDto.getServicePrice()) );
					}
					//購入リストにオプションセット
					kounyuList.add( sCateDto );
					
				}
			}				
			
			if( !HmConst.SERVICE_CAT_CD_MM.equals(scDto.getServiceCatCd())
					&& !HmConst.SERVICE_CAT_CD_PRO.equals(scDto.getServiceCatCd())
					&& !HmConst.SERVICE_CAT_CD_KOKYAKU.equals(scDto.getServiceCatCd())
					&& !HmConst.SERVICE_CAT_CD_POS.equals(scDto.getServiceCatCd())){

//				購入リストに基本サービスセット
				kounyuList.add( scDto );
				
			}
		}
		
		// 何も購入していなければアカウント数を表示しない
		if (kounyuSvList.size() > 0) {
			// アカウント数
			if (intCoAppAccount != null && intCoAppAccount != 0)
			{
				ServiceCategoryDto sCateDto = new ServiceCategoryDto();
				sCateDto.setServiceCatCd(HmConst.SERVICE_CAT_CD_APP_ACCUNT);
				sCateDto.setServiceKbn(HmConst.SERVICE_KBN_OPTION);
				String appAcount;
				if( companyDto.getCoAppAccunt() <= 3 ){
					appAcount = hanyouMastDao.selectById(HmConst.HCD_APP_ACCUNT, String.valueOf( intCoAppAccount ) ).getItemName();
				}else{
					appAcount = intCoAppAccount.toString() + "人まで";
				}
				sCateDto.setServiceCatName("アプリケーション利用アカウント(" + appAcount + ")" );
	
				if( null == keiyakutyuOptionDto ){
					//料金表示フラグセット
					sCateDto.setPriceFlg( false );
				}else{
					sCateDto.setServicePrice(keiyakutyuOptionDto.getCoAppAccuntPrice());
					
					//割引金額が料金以上の場合0をセット
					if( 0 > sCateDto.getServicePrice() )sCateDto.setServicePrice(0);
					
					// 4～6人までは非課金対象
					if (intCoAppAccount <= 2) {
						sCateDto.setServicePrice(0);
					} else if (intCoAppAccount <= 3) {
						sCateDto.setServicePrice((intCoAppAccount -2) * this.serviceCategoryDao.selectById(HmConst.SERVICE_CAT_CD_APP_ACCUNT).getServicePrice());
					} else {
						sCateDto.setServicePrice(keiyakutyuOptionDto.getCoAppAccuntPrice());
					}
					
					//料金表示フラグセット
					sCateDto.setPriceFlg( this.setPriceFlg(sCateDto.getServicePrice()) );
				}
				//購入リストにオプションセット
				kounyuList.add( sCateDto );
			}
		}
//		if ( companyDto.getCoAppAccunt() != null && companyDto.getCoAppAccunt() != 0 ){
//			ServiceCategoryDto sCateDto = new ServiceCategoryDto();
//			sCateDto.setServiceCatCd(HmConst.SERVICE_CAT_CD_APP_ACCUNT);
//			sCateDto.setServiceKbn(HmConst.SERVICE_KBN_OPTION);
//			String appAcount;
//			if( companyDto.getCoAppAccunt() <= 3 ){
//				appAcount = hanyouMastDao.selectById(HmConst.HCD_APP_ACCUNT, String.valueOf( companyDto.getCoAppAccunt() ) ).getItemName();
//			}else{
//				appAcount = companyDto.getCoAppAccunt().toString() + "人まで";
//			}
//			sCateDto.setServiceCatName("アプリケーション利用アカウント(" + appAcount + ")" );
//			if( null == keiyakutyuOptionDto ){
//				//料金表示フラグセット
//				sCateDto.setPriceFlg( false );
//			}else{
//				// 2010/11/23 hamada add
//				// 単価*アカウント利用数で算出した金額から1アカウント分引いている理由が分からないのでコメントアウト
////				//オプション料金セット（1アプリケーション利用アカウント金額割引)
////				sCateDto.setServicePrice( keiyakutyuOptionDto.getCoAppAccuntPrice() - this.serviceCategoryDao.selectById(HmConst.SERVICE_CAT_CD_APP_ACCUNT).getServicePrice());
//
//				sCateDto.setServicePrice(keiyakutyuOptionDto.getCoAppAccuntPrice());
//				
//				//割引金額が料金以上の場合0をセット
//				if( 0 > sCateDto.getServicePrice() )sCateDto.setServicePrice(0);
//				//料金表示フラグセット
//				sCateDto.setPriceFlg( this.setPriceFlg(sCateDto.getServicePrice()) );
//			}
//			//購入リストにオプションセット
//			kounyuList.add( sCateDto );
//		}
		
		//最後にグループ企業
		if( companyDto.isCoAppGroup() ){
			ServiceCategoryDto sCateDto = new ServiceCategoryDto();
			sCateDto.setServiceCatCd(HmConst.SERVICE_CAT_CD_GROUP);
			sCateDto.setServiceKbn(HmConst.SERVICE_KBN_OPTION);
			sCateDto.setServiceCatName("グループ企業用統合アプリケーション");
			if( null == keiyakutyuOptionDto ){
				//料金表示フラグセット
				sCateDto.setPriceFlg( false );
			}else{
				//オプション料金セット
				sCateDto.setServicePrice( keiyakutyuOptionDto.getCoAppGroupPrice() );
				//料金表示フラグセット
				sCateDto.setPriceFlg( this.setPriceFlg(sCateDto.getServicePrice()) );
			}
			//購入リストにオプションセット
			kounyuList.add( sCateDto );;
		}
		
		return kounyuList;	
		
	}
	
	/**
	 * 基本サービスから契約種別取得
	 * @param intCompanyCd
	 * @param strServiceCd
	 * @return
	 */
	private String getKeiyakuSyubetu(Integer intCompanyCd, String strServiceCd) {
		String strRet = "";
		strRet = this.kounyuServiceHistoryDao.getKeiyakuSyubetu(intCompanyCd, strServiceCd);
		return strRet;
	}
	
	
	
	/**
	 * 料金表示フラグセット（購入サービス取得getKounyuServiceの共通機能）
	 * @param servicePrice
	 * @return
	 */
	private boolean setPriceFlg( Integer servicePrice ){
		
		if( null == servicePrice || 0 == servicePrice ){
			return false;
		}else{
			return true;
		}
		
	}
	
	/**
	 * 契約中の合計金額取得
	 * @param kounyuSvLis
	 * @return
	 */
	public Integer sumPrice(List<ServiceCategoryDto> kounyuSvLis ){
		//合計金額取得
		int sumPrice = 0;
		for( ServiceCategoryDto dto : (List<ServiceCategoryDto>) kounyuSvLis){
			if(dto.isPriceFlg())sumPrice = sumPrice + dto.getServicePrice();
		}		
		return sumPrice;
	}
	
	/**
	 * 画面情報をアプリ購入会社テーブルDTOに設定
	 * @param  ページクラス
	 * @return 
	 */
	public void setPageInfo(final Hmmn00102Page page,CompanyDto coDto,HansokuUserDto hauDto){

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
		page.coSyaMeiOld = coDto.getCoSyaMei();						//会社名変更前
		page.coFurigana = coDto.getCoFurigana();					//フリガナ
		page.coKashira = coDto.getCoKashira();						//頭文字
		page.coKaiinSyaMei = coDto.getCoKaiinSyaMei();				//会員向け会社名
		page.coPostNo = coDto.getCoPostNo();						//郵便番号
		page.coPostNo1 = coDto.getCoPostNo1();						//郵便番号1(編集画面用)
		page.coPostNo2 = coDto.getCoPostNo2();						//郵便番号2(編集画面用)
		page.coAddress = coDto.getCoAddress();						//住所
		page.coAddCd = coDto.getCoAddCd();							//都道府県コード
		page.coAddress1 = coDto.getCoAddress1();					//住所1(編集画面用)
		page.coAddress2 = coDto.getCoAddress2();					//住所2(編集画面用)
		page.coAddress3 = coDto.getCoAddress3();					//住所3(編集画面用)
		page.coTel1 = coDto.getCoTel1();							//電話番号1(編集画面用)
		page.coTel2 = coDto.getCoTel2();							//電話番号2(編集画面用)
		page.coTel3 = coDto.getCoTel3();							//電話番号3(編集画面用)
		page.coGyousyuName = coDto.getCoGyousyuName(); 				//業種名
		page.mCoTel = coDto.getCoTel();								//電話番号
		page.coMailAddress = coDto.getCoMailAddress(); 				//メールアドレス
		page.coLoginUrl = coDto.getCoLoginUrl();					//ログインＵＲＬ
		if(!GrStr.isBlank(coDto.getCoLoginUrl()))page.goCoLoginUrlFlg = true;//ログインＵＲＬリンク表示フラグセット
		page.coBikou = coDto.getCoBikou(); 							//備考
		page.haUserName = hauDto.getHaUserName();					//担当者名
		page.coKetName = coDto.getCoKetName();						//決裁者名
		page.coTanTel = coDto.getCoTanTel();						//担当者電話番号(表示用)
		page.coTanMTel = coDto.getCoTanMTel();						//担当者携帯番号(表示用)
		page.coKeiyakuKbn = coDto.getCoKeiyakuKbn();				//契約区分
		page.coGyousyuCd = coDto.getCoGyousyuCd();					//業種コード
		page.haUserId = hauDto.getHaUserId();						//ユーザーＩＤ(担当)
		page.haUserIdOld = hauDto.getHaUserId();					//ユーザーＩＤ変更前(担当)
		page.haPass = hauDto.getHaPass();							//パスワード(担当)
		page.haUserMail = hauDto.getHaUserMail();					//メールアドレス(担当)
		page.coTanTel1	= coDto.getCoTanTel1();						//担当者電話番号(市外局番)
		page.coTanTel2	= coDto.getCoTanTel2();						//担当者電話番号(市内局番)
		page.coTanTel3	= coDto.getCoTanTel3();						//担当者電話番号(加入者番号)
		page.coTanMTel1	= coDto.getCoTanMTel1();					//担当者携帯番号(1～3桁)
		page.coTanMTel2	= coDto.getCoTanMTel2();					//担当者携帯番号(4～7桁)
		page.coTanMTel3	= coDto.getCoTanMTel3();					//担当者携帯番号(8～11桁)
		page.coTanAge = coDto.getCoTanAge();						//担当者年齢
		page.coTanSexCd	= coDto.getCoTanSexCd();					//担当者性別コード
		page.coTanSex	= coDto.getCoTanSex();						//担当者性別
		page.coTanYaku = coDto.getCoTanYaku();						//担当者役職
		page.coTanRegDate = coDto.getCoTanRegDate();				//担当者登録日付
		page.haUserBikou = hauDto.getHaUserBikou();					//備考(担当)
		page.coKetMail	= coDto.getCoKetMail();						//決裁者メールアドレス
		page.coKetTel	= coDto.getCoKetTel();						//決裁者電話番号(表示用)
		page.coKetTel1	= coDto.getCoKetTel1();						//決裁者電話番号(市外局番)
		page.coKetTel2	= coDto.getCoKetTel2();						//決裁者電話番号(市内局番)
		page.coKetTel3	= coDto.getCoKetTel3();						//決裁者電話番号(加入者番号)
		page.coKetMTel	= coDto.getCoKetMTel();						//携帯電話番号(表示用)
		page.coKetMTel1	= coDto.getCoKetMTel1();					//携帯電話番号(0から3桁)
		page.coKetMTel2	= coDto.getCoKetMTel2();					//携帯電話番号(4から7桁)
		page.coKetMTel3	= coDto.getCoKetMTel3();					//携帯電話番号(8から11桁)
		page.coKetAge	= coDto.getCoKetAge();						//決裁者年齢
		page.coKetSexCd	= coDto.getCoKetSexCd();					//性別コード
		page.coKetSex	= coDto.getCoKetSex();						//性別
		page.coKetYaku	= coDto.getCoKetYaku();						//決裁者役職
		page.coKetBikou	= coDto.getCoKetBikou();					//決裁者備考
		page.coKetRegDate = coDto.getCoKetRegDate();				//決裁者登録日付
		page.coAppAccunt = coDto.getCoAppAccunt();					//アプリケーション利用アカウント数
		page.coMailBoxSize = coDto.getCoMailBoxSize();				//メールBOXサイズ
		page.coMailAppCnt = coDto.getCoMailAppCnt();				//アプリケーション数(アカウント数)
		
		//2010/09/02 ikemoto メールフォルダー数の削除
		//page.coMailFolderCnt = coDto.getCoMailFolderCnt();			//メールフォルダ数
		page.coAppGroup = coDto.isCoAppGroup();						//グループ
		page.coMgKounyuCnt = coDto.getCoMgKounyuCnt();				//メルマガ配信追加購入の総購入数
		page.coMgTotalSendcnt = coDto.getCoMgTotalSendcnt();		//メルマガ総配信数
		page.coKokyakuRecordCnt = coDto.getCoKokyakuRecordCnt();	//顧客管理レコード数
		page.coTenpoCnt = coDto.getCoTenpoCnt();					//店舗数
		page.coPosTermCnt = coDto.getCoPosTermCnt();				//POS端末数
		page.coTaEigyoCd = coDto.getCoTaEigyoCd();					//担当営業コード
		page.delDispFlg = coDto.isDelDispFlg();						//削除表示フラグ
		page.regUser = coDto.getRegUser();
		page.mRegDate = coDto.getRegDate();
		page.updUser = coDto.getUpdUser();
		page.updDate = coDto.getTimestamp();
		page.haUserRegUser = hauDto.getRegUser();
		page.haUserRegDate = hauDto.getRegDate();
		page.haUserUpdDate = hauDto.getTimestamp();
		
		
			
		
	}
	
	/**
	 * ログイン履歴取得
	 * @return
	 */
	public List<UserConnectionDto> getUserConnectionList( final Integer companyCd ) {
		
		return this.userConnectionDao.selectNewLogByCompanyCd( companyCd );
	}
}
