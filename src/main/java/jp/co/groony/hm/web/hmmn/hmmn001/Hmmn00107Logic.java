/**
 *
 */
package jp.co.groony.hm.web.hmmn.hmmn001;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.ServiceCategoryDao;
import jp.co.groony.hm.web.hmmn.HmmnLogic;
import jp.co.groony.util.GrDate;


/**
 * 購入履歴詳細
 * @author matuda
 *
 */
public class Hmmn00107Logic extends HmmnLogic {


	/**
	 * 購入履歴DAO
	 */
	public KeiyakuHoukokuExpDao keiyakuHoukokuExpDao;

	/**
	 * サービスカテゴリーテーブルDAO
	 */
	public ServiceCategoryDao serviceCategoryDao;

	/**
	 * 汎用マスタ共通DAO
	 */
	public HanyouMastDao hanyouMastDao;

	/**
	 * 販促アプリの購入会社テーブルDAO
	 */
	public CompanyDao companyDao;


	/**
	 * 割引フラグセット
	 * @param companyCd
	 * @param priceOff
	 * @return
	 */
	public boolean waribikiFlg( final Hmmn00107Page page ){
		//締め日取得
		String sime = page.dispMonth + "-" + ( GrDate.monthEndDayByString(page.dispMonth) - 14 );
		//アプリ追加数取得（基本サービスの顧客管理以外）
		Integer appCnt = this.keiyakuHoukokuExpDao.getAddAppCnt(page.companyCd, page.dispMonth, sime);

		if( null == appCnt ) appCnt = 0;

		if( 1 <= appCnt ){
			return true;
		}else{
			return false;
		}
	}

	/**
	 * 購入履歴詳細取得
	 * @param
	 * @param dispMonth
	 * @return
	 */
	public List<MonthlyKounyuCatDto> getKounyuCatLis( final Hmmn00107Page page) throws Exception {

		//最大リストサイズ
		int maxLisSize = 0;
		//当月購入履歴リスト
		List<MonthlyKounyuCatDto> monthlyKounyuLis = new ArrayList<MonthlyKounyuCatDto>();

		//締め日取得
		
		String sime = page.dispMonth + "-" + ( GrDate.monthEndDayByString(page.dispMonth));
//		String sime = page.dispMonth + "-" + ( GrDate.monthEndDayByString(page.dispMonth) - 14 );

		//当月解約項目取得
		List<KeiyakuHoukokuExpDto> kaiyakuLis = this.keiyakuHoukokuExpDao.kaiyaku2(page.companyCd, page.dispMonth, sime);
		//当月解約カテゴリーコードリスト作成
		List<String> outSCateCdLis = new ArrayList<String>();
		//解約項目処理
		if (kaiyakuLis != null) {
			for (KeiyakuHoukokuExpDto kaiyakuDto : (List<KeiyakuHoukokuExpDto>) kaiyakuLis) {
				//解約カテゴリーコードセット
				outSCateCdLis.add(kaiyakuDto.getServiceCatCd());
			}
		}
		
		// 2010/11/30 hamada add
		// 顧客管理は最初取得しない
		//当月契約中取得(基本項目)
		List<KeiyakuHoukokuExpDto> keiyakutyuLis =
			this.keiyakuHoukokuExpDao.keiyakutyu2(page.companyCd, page.dispMonth, outSCateCdLis, HmConst.SERVICE_CAT_CD_KOKYAKU);
		
		// 値が取得できなかった場合、顧客管理を含む形式で取得
		if (keiyakutyuLis == null || keiyakutyuLis.size() == 0) {
			keiyakutyuLis =
				this.keiyakuHoukokuExpDao.keiyakutyu2(page.companyCd, page.dispMonth, outSCateCdLis, "");
		}
		
		//当月契約中取得(オプション15日締め)
		//[現在課金対象 基本サービスオプションにより最後に初期オプション料金マイナス済みこれを前月までの契約にする]
		//(新規オプション時編集)
		KeiyakuHoukokuExpDto keiyakutyuOptionDto =
			this.keiyakuHoukokuExpDao.keiyakutyuOptionRireki(page.companyCd, page.dispMonth);

		//当月契約中取得(ジョイントメールオプション)[ＤＡＯ内で初期オプションマイナス済み]
		KeiyakuHoukokuExpDto keiyakutyuMProOptionDto =
			this.keiyakuHoukokuExpDao.keiyakutyuMProOptionRireki(page.companyCd, page.dispMonth);

		//当月契約中取得(POSオプション)[ＤＡＯ内で初期オプションマイナス済み]
		KeiyakuHoukokuExpDto keiyakutyuPosOptionDto =
			this.keiyakuHoukokuExpDao.keiyakutyuPosOptionRireki(page.companyCd, page.dispMonth);

		//メルマガ最新解約日取得
		String kaiyakuDate = this.keiyakuHoukokuExpDao.kaiyakuMg2(page.companyCd, page.dispMonth);

		//当月契約中(メルマガ配信追加購入数)[変更なし]

		Integer coMgKounyuCnt =
			this.keiyakuHoukokuExpDao.keiyakutyuCoMgKounyuCnt2(page.companyCd, page.dispMonth, kaiyakuDate);
		if( coMgKounyuCnt == null ){
			coMgKounyuCnt = 0;
		}
		//当月契約中セット
		setKeiyakutyuLis(
				keiyakutyuLis,
				keiyakutyuOptionDto,
				keiyakutyuMProOptionDto,
				keiyakutyuPosOptionDto,
				coMgKounyuCnt);

		// 2010/11/30 hamada add
		// 最初は顧客管理抜きで取得
		//当月追加基本項目取得（アプリ+メルマガ追加配信）
		List<KeiyakuHoukokuExpDto> tuiakLis =
			this.keiyakuHoukokuExpDao.tuika2(page.companyCd, page.dispMonth, sime, outSCateCdLis, HmConst.SERVICE_CAT_CD_KOKYAKU);
		// 取得できなかった場合に顧客管理を含む形で取得
		if (tuiakLis == null) {
			tuiakLis =
				this.keiyakuHoukokuExpDao.tuika2(page.companyCd, page.dispMonth, sime, outSCateCdLis, "");			
		}
		
		
		//当月契約報告(オプション)
		List<KeiyakuHoukokuExpDto> khLis =
			this.keiyakuHoukokuExpDao.tuikaOption(page.companyCd, page.dispMonth);

		//契約中（前月以前の最新）
		//比較アプリケーション利用アカウント数リスト
		Integer coAppAccuntOld = 0;
		//比較顧客管理レコード数
		Integer coKokyakuRecordCntOld = 0;
		//比較グループ企業用統合アプリケーション利用フラグ
		boolean coAppGroupOld = false;
		//比較メールBOXサイズ
		Integer coMailBoxSizOld = 0;
		//比較メールアプリケーション数(アカウント数)
		Integer coMailAppCntOld = 0;
		//比較メールフォルダ数
		Integer coMailFolderCntOld =0;
		//比較メルマガ毎月配信追加
		Integer coMgMonthlyAddCntOld =0;
		//比較店舗数
		Integer coTenpoCntOld =0;
		//比較POS端末数
		Integer coPosTermCntOld =0;

		//契約中セット（前月以前の最新）
		if( null != keiyakutyuOptionDto ){
			coAppAccuntOld = this.nullCheck( keiyakutyuOptionDto.getCoAppAccunt() );
			coKokyakuRecordCntOld = this.nullCheck( keiyakutyuOptionDto.getCoKokyakuRecordCnt() );
			coAppGroupOld = keiyakutyuOptionDto.isCoAppGroup();
			//(新規オプション時編集)追加
		}
		if( null != keiyakutyuMProOptionDto ){
			coMailBoxSizOld = this.nullCheck( keiyakutyuMProOptionDto.getCoMailBoxSize() );
			coMailAppCntOld = this.nullCheck( keiyakutyuMProOptionDto.getCoMailAppCnt() );

			//2010/09/02 ikemoto メールフォルダー数の削除
			//coMailFolderCntOld = this.nullCheck( keiyakutyuMProOptionDto.getCoMailFolderCnt() );
			coMgMonthlyAddCntOld = this.nullCheck( keiyakutyuMProOptionDto.getCoMgMonthlyAddCnt() );
		}
		if( null != keiyakutyuPosOptionDto ){
			coTenpoCntOld = this.nullCheck( keiyakutyuMProOptionDto.getCoTenpoCnt() );
			coPosTermCntOld = this.nullCheck( keiyakutyuMProOptionDto.getCoPosTermCnt() );
		}
		
		// 締め日は月末
		int simeDay = GrDate.monthEndDayByString(page.dispMonth);
		
//		int simeDay = GrDate.monthEndDayByString(page.dispMonth) - 14;

		//当月追加リストに追加するオプションリスト
		List<KeiyakuHoukokuExpDto> tuikaOpLis = new ArrayList<KeiyakuHoukokuExpDto>();
		//比較項目契約中追加
		for( KeiyakuHoukokuExpDto khDto : (List<KeiyakuHoukokuExpDto>)khLis ){
			//処理の日付
			int syoriDay = Integer.parseInt(GrDate.timestampToStr(khDto.getKhSyoriDate(), "d"));
			coAppAccuntOld = this.nullCheck(coAppAccuntOld);
			Integer coAppAccuntNew = this.nullCheck(khDto.getCoAppAccunt());
			//アプリケーション利用アカウント数が変更の場合
			if( !coAppAccuntOld.equals(coAppAccuntNew) ){
				KeiyakuHoukokuExpDto khExDto = new KeiyakuHoukokuExpDto();
				//オプション名登録
				String appAcount;
				//以前のアカウント料金
				Integer servicePriceOld = 0;
				//新規のアカウント料金
				Integer servicePriceNew = 0;
				//以前のアカウント料金取得
				if( coAppAccuntOld <= 3 ){
					//利用アカウント10人未満
					if( coAppAccuntOld == 0 || coAppAccuntOld == 1 ){
						servicePriceOld = 0;
					}else{
						// 2010/11/26 hamada add
						// 無料お試し対応
						if (khDto.getKhKeiyakuSyubetu().equals("1")) {
							servicePriceOld = this.serviceCategoryDao.selectById(HmConst.SERVICE_CAT_CD_APP_ACCUNT).getServicePrice() * ( coAppAccuntOld - 2 )  ;
						} else {
							servicePriceOld = 0;
						}
//						servicePriceOld = this.serviceCategoryDao.selectById(HmConst.SERVICE_CAT_CD_APP_ACCUNT).getServicePrice() * ( coAppAccuntOld - 1 )  ;
					}
				}else{
					// 2010/11/26 hamada add
					// 無料お試し対応
					if (khDto.getKhKeiyakuSyubetu().equals("1")) {
						//利用アカウント10人以上(利用アカウント7～9人使用料+利用アカウント10人以上使用料)
						servicePriceOld = ( this.serviceCategoryDao.selectById(HmConst.SERVICE_CAT_CD_APP_ACCUNT).getServicePrice() * 3 )
						+ ( this.serviceCategoryDao.selectById(HmConst.SERVICE_CAT_CD_APP_ACCUNT_TEN_UP).getServicePrice() * ( coAppAccuntOld - 9 ));
					} else {
						servicePriceOld = 0;
					}
				}
				if( coAppAccuntNew <= 3 ){
					//利用アカウント10人未満
					//アカウント人数取得
					appAcount = hanyouMastDao.selectById(HmConst.HCD_APP_ACCUNT, String.valueOf( coAppAccuntNew ) ).getItemName();
					//料金取得締め日以前
					if( simeDay > syoriDay ){
						//新規料金取得
						if( coAppAccuntNew == 1 ){
							servicePriceNew = 0;
						}else{
							// 2010/11/26 hamada add
							// 無料お試し対応
							if (khDto.getKhKeiyakuSyubetu().equals("1")) {
								servicePriceNew = this.serviceCategoryDao.selectById(HmConst.SERVICE_CAT_CD_APP_ACCUNT).getServicePrice() * ( coAppAccuntNew - 2 ) ;
							} else {
								servicePriceNew = 0;
							}
//							servicePriceNew = this.serviceCategoryDao.selectById(HmConst.SERVICE_CAT_CD_APP_ACCUNT).getServicePrice() * ( coAppAccuntNew - 1 ) ;
						}
					}
				}else{
					//利用アカウント10人以上
					//アカウント人数取得
					appAcount = coAppAccuntNew.toString() + "人まで";
//					料金取得締め日以前
					if( simeDay > syoriDay ){
						// 2010/11/26 hamada add
						// 無料お試し対応
						//新規料金取得
						if (khDto.getKhKeiyakuSyubetu().equals("1")) {
							servicePriceNew = (this.serviceCategoryDao.selectById(HmConst.SERVICE_CAT_CD_APP_ACCUNT).getServicePrice() * 3)
							+ ( this.serviceCategoryDao.selectById(HmConst.SERVICE_CAT_CD_APP_ACCUNT_TEN_UP).getServicePrice() * ( coAppAccuntNew - 9 ) );
						} else {
							servicePriceNew = 0;
						}
//						servicePriceNew = (this.serviceCategoryDao.selectById(HmConst.SERVICE_CAT_CD_APP_ACCUNT).getServicePrice() * 2)
//						+ ( this.serviceCategoryDao.selectById(HmConst.SERVICE_CAT_CD_APP_ACCUNT_TEN_UP).getServicePrice() * ( coAppAccuntNew - 9 ) );
					}
				}
				khExDto.setServiceCatName(  "アプリケーション利用アカウント(" + appAcount +")" );
				if( simeDay > syoriDay ){
					// 2010/11/26 hamada add
					// 無料お試し対応
					if (khDto.getKhKeiyakuSyubetu().equals("1")) {
						//追加分オプション料金セット(追加オプション使用料-以前オプション料金)
						khExDto.setServicePrice( nullCheck(servicePriceNew) - nullCheck(servicePriceOld) );
					} else {
						khExDto.setServicePrice(0);
					}
				}else{
					//締め日以降で料金の変動が無い場合追加オプション料金0をセット
					khExDto.setServicePrice( 0 );
				}

				//変更後の位セット
				coAppAccuntOld = coAppAccuntNew;

				if( null == coAppAccuntNew || 0 == coAppAccuntNew ){
					//オプション解約は当月まで課金の為サービスの差額無しセット
					khExDto.setServicePrice( 0 );
					//解約リストにセット
					kaiyakuLis.add(khExDto);
				}else{
					//追加リストにセット
					tuikaOpLis.add(khExDto);
				}
			}

			if( coAppGroupOld != khDto.isCoAppGroup() ){
				//契約履歴リストセットDTO
				KeiyakuHoukokuExpDto khExDto = new KeiyakuHoukokuExpDto();
				khExDto.setServiceCatName(  "グループ企業用統合アプリケーション" );
				if( simeDay > syoriDay  ){
					//締め日前
					if( khDto.isCoAppGroup() ){
						// 2010/11/26 hamada add
						// 無料お試し対応
						//契約時
						if (khDto.getKhKeiyakuSyubetu().equals("1")) {
							khExDto.setServicePrice(  this.serviceCategoryDao.selectById(HmConst.SERVICE_CAT_CD_GROUP).getServicePrice() );
						} else {
							khExDto.setServicePrice(0);
						}
//						khExDto.setServicePrice(  this.serviceCategoryDao.selectById(HmConst.SERVICE_CAT_CD_GROUP).getServicePrice() );
					}else{
						//解約時
						khExDto.setServicePrice( - this.serviceCategoryDao.selectById(HmConst.SERVICE_CAT_CD_GROUP).getServicePrice() );
					}
				}else{
					//締め日以降課金無し
					khExDto.setServicePrice(0);
				}

//				変更後の位セット
				coAppGroupOld = khDto.isCoAppGroup();

				if( khDto.isCoAppGroup() ){
					//追加リストにセット
					tuikaOpLis.add(khExDto);
				}else{
					//解約リストにセット
					kaiyakuLis.add(khExDto);
				}
			}
			//nullチェック
			Integer coKokyakuRecordCntNew = this.nullCheck(khDto.getCoKokyakuRecordCnt());
			if( !coKokyakuRecordCntOld.equals(coKokyakuRecordCntNew) ){
				KeiyakuHoukokuExpDto khExDto = new KeiyakuHoukokuExpDto();
				khExDto.setServiceCatName(  "顧客管理レコード(" + this.getItemName(HmConst.HCD_KOKYAKU_RECORD_CNT, coKokyakuRecordCntNew) +")" );
				// 2010/11/26 hamada add
				// 無料お試し対応
				//オプション変更分料金取得
				if (khDto.getKhKeiyakuSyubetu().equals("1")) {
					khExDto.setServicePrice( this.getServicePrice(HmConst.SERVICE_CAT_CD_KOKYAKU_RECORD, coKokyakuRecordCntOld, coKokyakuRecordCntNew,simeDay ,syoriDay ) );
				} else {
					khExDto.setServicePrice(0);
				}
//				khExDto.setServicePrice( this.getServicePrice(HmConst.SERVICE_CAT_CD_KOKYAKU_RECORD, coKokyakuRecordCntOld, coKokyakuRecordCntNew,simeDay ,syoriDay ) );
				
				//変更後の位セット
				coKokyakuRecordCntOld = coKokyakuRecordCntNew;
				if( 0 == coKokyakuRecordCntNew ){
					khExDto.setServicePrice( 0 );
					kaiyakuLis.add(khExDto);
				}else{
					tuikaOpLis.add(khExDto);
				}
			}
			Integer coMailBoxSizNew = this.nullCheck(khDto.getCoMailBoxSize());
			if( !coMailBoxSizOld.equals( coMailBoxSizNew )){
				KeiyakuHoukokuExpDto khExDto = new KeiyakuHoukokuExpDto();
				khExDto.setServiceCatName(  "メールBOXサイズ(" + this.getItemName(HmConst.HCD_MAIL_BOX_SIZE, coMailBoxSizNew) +")" );
				
				/// 2010/11/26 hamada add
				// 無料お試し対応
				if (khDto.getKhKeiyakuSyubetu().equals("1")) {
					khExDto.setServicePrice( this.getServicePrice(HmConst.SERVICE_CAT_CD_MAIL_BOX, coMailBoxSizOld, coMailBoxSizNew, simeDay , syoriDay ) );
				} else {
					khExDto.setServicePrice(0);
				}
//				khExDto.setServicePrice( this.getServicePrice(HmConst.SERVICE_CAT_CD_MAIL_BOX, coMailBoxSizOld, coMailBoxSizNew, simeDay , syoriDay ) );
				
				// 2010/11/23 hamada add 
				// nullの場合があるのでnullcheck追加
				//coMailBoxSizOld = khDto.getCoMailBoxSize();
				coMailBoxSizOld = this.nullCheck(khDto.getCoMailBoxSize());

				if(  0 == coMailBoxSizNew ){
					khExDto.setServicePrice( 0 );
					kaiyakuLis.add(khExDto);
				}else{
					tuikaOpLis.add(khExDto);
				}
			}
			Integer coMailAppCntNew = this.nullCheck(khDto.getCoMailAppCnt());
			if( !coMailAppCntOld.equals( coMailAppCntNew )){
				KeiyakuHoukokuExpDto khExDto = new KeiyakuHoukokuExpDto();
				khExDto.setServiceCatName(  "メールアプリケーション数(" + this.getItemName(HmConst.HCD_MAIL_APP_CNT, coMailAppCntNew) + ")" );

				// 2010/11/26 hamada add
				// 無料お試し対応
				if (khDto.getKhKeiyakuSyubetu().equals("1")) {
					khExDto.setServicePrice( this.getServicePrice(HmConst.SERVICE_CAT_CD_MAIL_APP, coMailAppCntOld, coMailAppCntNew, simeDay , syoriDay ) );
				} else {
					khExDto.setServicePrice(0);
				}
//				khExDto.setServicePrice( this.getServicePrice(HmConst.SERVICE_CAT_CD_MAIL_APP, coMailAppCntOld, coMailAppCntNew, simeDay , syoriDay ) );
				
				coMailAppCntOld = coMailAppCntNew;
				if(  0 == coMailAppCntNew ){
					khExDto.setServicePrice( 0 );
					kaiyakuLis.add(khExDto);
				}else{
					tuikaOpLis.add(khExDto);
				}
			}

			//2010/09/02 ikemoto メールフォルダー数の削除
			/*
			Integer coMailFolderCntNew = this.nullCheck(khDto.getCoMailFolderCnt());
			if( !coMailFolderCntOld.equals( coMailFolderCntNew )){
				KeiyakuHoukokuExpDto khExDto = new KeiyakuHoukokuExpDto();
				khExDto.setServiceCatName(  "メールフォルダー数(" + this.getItemName(HmConst.HCD_MAIL_FOLDER_CNT, coMailFolderCntNew) +")" );
				khExDto.setServicePrice( this.getServicePrice(HmConst.SERVICE_CAT_CD_MAIL_FOLDER, coMailFolderCntOld, coMailFolderCntNew, simeDay , syoriDay ) );
				coMailFolderCntOld = coMailFolderCntNew;
				if(  0 == coMailFolderCntNew ){
					khExDto.setServicePrice( 0 );
					kaiyakuLis.add(khExDto);
				}else{
					tuikaOpLis.add(khExDto);
				}
			}
			*/

			//メルマガ毎月配信追加
			Integer coMgMonthlyAddCntNew = this.nullCheck(khDto.getCoMgMonthlyAddCnt());
			if( !coMgMonthlyAddCntOld.equals( coMgMonthlyAddCntNew )){
				KeiyakuHoukokuExpDto khExDto = new KeiyakuHoukokuExpDto();
				khExDto.setServiceCatName(  "メルマガ配信追加購入数(" + coMgMonthlyAddCntNew +")" );
				// 2010/11/26 hamada add
				// 無料お試し対応
				if (khDto.getKhKeiyakuSyubetu().equals("1")) {
					khExDto.setServicePrice( this.getServicePrice(HmConst.SERVICE_CAT_CD_MG_ADD_HAISIN, coMgMonthlyAddCntOld, coMgMonthlyAddCntNew, simeDay , syoriDay ) );
				} else {
					khExDto.setServicePrice(0);
				}
//				khExDto.setServicePrice( this.getServicePrice(HmConst.SERVICE_CAT_CD_MG_ADD_HAISIN, coMgMonthlyAddCntOld, coMgMonthlyAddCntNew, simeDay , syoriDay ) );
				
				coMgMonthlyAddCntOld = khDto.getCoMgMonthlyAddCnt();
				if(  0 == coMgMonthlyAddCntNew ){
					khExDto.setServicePrice( 0 );
					kaiyakuLis.add(khExDto);
				}else{
					tuikaOpLis.add(khExDto);
				}
			}

			Integer coTenpoCntNew = this.nullCheck(khDto.getCoTenpoCnt());
			if( !coTenpoCntOld.equals( coTenpoCntNew )){
				KeiyakuHoukokuExpDto khExDto = new KeiyakuHoukokuExpDto();
				khExDto.setServiceCatName(
						"店舗数(" + coTenpoCntNew +")" );
				khExDto.setServicePrice( this.getServicePrice(
						HmConst.SERVICE_CAT_CD_TENPO_CNT, coTenpoCntOld, coTenpoCntNew, simeDay , syoriDay ) );
				coTenpoCntOld = coTenpoCntNew;
				if(  0 == coTenpoCntNew ){
					khExDto.setServicePrice( 0 );
					kaiyakuLis.add(khExDto);
				}else{
					tuikaOpLis.add(khExDto);
				}
			}

			Integer coPosTermCntNew = this.nullCheck(khDto.getCoPosTermCnt());
			if( !coPosTermCntOld.equals( coPosTermCntNew )){
				KeiyakuHoukokuExpDto khExDto = new KeiyakuHoukokuExpDto();
				khExDto.setServiceCatName(
						"POS端末数(" + coPosTermCntNew +")" );
				khExDto.setServicePrice( this.getServicePrice(
						HmConst.SERVICE_CAT_CD_POS_TERM_CNT, coPosTermCntOld, coPosTermCntNew, simeDay , syoriDay ) );
				coPosTermCntOld = coPosTermCntNew;
				if(  0 == coPosTermCntNew ){
					khExDto.setServicePrice( 0 );
					kaiyakuLis.add(khExDto);
				}else{
					tuikaOpLis.add(khExDto);
				}
			}
		}


		if( null != keiyakutyuLis){
			//契約中リストサイズをセット
			maxLisSize = keiyakutyuLis.size();
		}
		if( null != kaiyakuLis ){
			if( maxLisSize < kaiyakuLis.size() ){
				//解約リストが大きい場合解約サイズセットを代入
				maxLisSize = kaiyakuLis.size();
			}
		}
		if( tuiakLis == null){
			//追加項目が無い場合リスト初期化
			tuiakLis = new ArrayList<KeiyakuHoukokuExpDto>();
		}
		if( tuikaOpLis != null ){
			//追加オプション項目が有る場合追加リストに追加オプションリストを追加
			tuiakLis.addAll( tuikaOpLis );
		}
		if( maxLisSize < tuiakLis.size() ){
			//追加リストが大きい場合に追加リストサイズを代入
			maxLisSize = tuiakLis.size();
		}


		//購入リストセット
		page.goukeiPrice = 0;
		Integer keiyakutyuPrice = 0;
		Integer tuikaPrice = 0;
		Integer kaiyakuPrice = 0;

		for( int i = 0 ; i <= maxLisSize ; i++ ){
			MonthlyKounyuCatDto monthKounyuDto = new MonthlyKounyuCatDto();
			if( keiyakutyuLis.size() > i ){
				//契約中項目セット
				
				// 基本サービスが顧客管理だけの場合
				if (keiyakutyuLis.size() == 1 && keiyakutyuLis.get(i).getServiceCatName().equals("顧客管理")) {
					monthKounyuDto.setKeiyakutyu(keiyakutyuLis.get(i).getServiceCatName());
					if( keiyakutyuLis.get(i).getServicePrice() != null &&  keiyakutyuLis.get(i).getServicePrice() != 0){
						page.goukeiPrice = page.goukeiPrice + keiyakutyuLis.get(i).getServicePrice();
						keiyakutyuPrice = keiyakutyuPrice + keiyakutyuLis.get(i).getServicePrice();
						monthKounyuDto.setKeiyakutyuPrFlg(true);
					}else{
						monthKounyuDto.setKeiyakutyuPrFlg(false);
					}
				} else {
					if (!keiyakutyuLis.get(i).getServiceCatName().equals("顧客管理")) {
						monthKounyuDto.setKeiyakutyu(keiyakutyuLis.get(i).getServiceCatName());
					}
					if( keiyakutyuLis.get(i).getServicePrice() != null &&  keiyakutyuLis.get(i).getServicePrice() != 0){
						if (!keiyakutyuLis.get(i).getServiceCatName().equals("顧客管理")) {
							page.goukeiPrice = page.goukeiPrice + keiyakutyuLis.get(i).getServicePrice();
							keiyakutyuPrice = keiyakutyuPrice + keiyakutyuLis.get(i).getServicePrice();
							monthKounyuDto.setKeiyakutyuPrFlg(true);
						} else {
							monthKounyuDto.setKeiyakutyuPrFlg(false);
						}
					}else{
						monthKounyuDto.setKeiyakutyuPrFlg(false);
					}
				}
				
//				monthKounyuDto.setKeiyakutyu(keiyakutyuLis.get(i).getServiceCatName());
//				if( keiyakutyuLis.get(i).getServicePrice() != null &&  keiyakutyuLis.get(i).getServicePrice() != 0){
//					page.goukeiPrice = page.goukeiPrice + keiyakutyuLis.get(i).getServicePrice();
//					keiyakutyuPrice = keiyakutyuPrice + keiyakutyuLis.get(i).getServicePrice();
//					monthKounyuDto.setKeiyakutyuPrFlg(true);
//				}else{
//					monthKounyuDto.setKeiyakutyuPrFlg(false);
//				}
				
			}else{
				if( i < maxLisSize ){
					monthKounyuDto.setKeiyakutyu("　");
				}
			}
			if( tuiakLis.size() > i ){
				//追加項目セット
				monthKounyuDto.setTuika(tuiakLis.get(i).getServiceCatName());
				if( tuiakLis.get(i).getServicePrice() != null && tuiakLis.get(i).getServicePrice() != 0 ){
					page.goukeiPrice = page.goukeiPrice + tuiakLis.get(i).getServicePrice();
					tuikaPrice = tuikaPrice + tuiakLis.get(i).getServicePrice();
					if( tuiakLis.get(i).getServicePrice() < 0 ){
						monthKounyuDto.setTuikaPrDwnFlg(true);
					}else{
						monthKounyuDto.setTuikaPrDwnFlg(false);
					}
					monthKounyuDto.setTuikaPrFlg(true);
				}else{
					monthKounyuDto.setTuikaPrFlg(false);
				}
			}else{
				if( i < maxLisSize ){
					monthKounyuDto.setTuika("　");
				}
			}
			if( kaiyakuLis.size() > i ){
				//解約項目セット
				monthKounyuDto.setKaiyaku(kaiyakuLis.get(i).getServiceCatName());
				if( kaiyakuLis.get(i).getServicePrice() != null && kaiyakuLis.get(i).getServicePrice() != 0 ){
					page.goukeiPrice = page.goukeiPrice + kaiyakuLis.get(i).getServicePrice();
					kaiyakuPrice = kaiyakuPrice + kaiyakuLis.get(i).getServicePrice();
					monthKounyuDto.setKaiyakuPrFlg(true);
				}else{
					monthKounyuDto.setKaiyakuPrFlg(false);
				}
			}else{
				if( i < maxLisSize ){
					monthKounyuDto.setKaiyaku("　");
				}
			}
			if( i == maxLisSize ){
				//合計列セット
				monthKounyuDto.setKoumoku( "合計" );
				monthKounyuDto.setKeiyakutyu( String.format("￥%1$,3d",  keiyakutyuPrice ));
				monthKounyuDto.setTuika( String.format("￥%1$,3d",  tuikaPrice ) );
				monthKounyuDto.setKaiyaku( String.format("￥%1$,3d",  kaiyakuPrice  ) );
				monthKounyuDto.setTuikaPrFlg(true);
				monthKounyuDto.setTuikaPrDwnFlg(false);
				monthKounyuDto.setKeiyakutyuPrFlg(true);
				monthKounyuDto.setKaiyakuPrFlg(true);
			}else{
				monthKounyuDto.setKoumoku( "　" );
			}
			//購入リストに追加
			monthlyKounyuLis.add(monthKounyuDto);

		}

		return monthlyKounyuLis;

	}

	/**
	 * Integer nullの場合0を返す
	 * @param i
	 * @return
	 */
	private Integer nullCheck( Integer i ){

		if( null == i ) i = 0;

		return i;
	}


	/**
	 * 当月契約中セット
	 * @param keiyakutyuLis
	 * @param keiyakutyuOptionDto
	 * @param keiyakutyuMProOptionDto
	 */
	private void setKeiyakutyuLis(
			List<KeiyakuHoukokuExpDto> keiyakutyuLis,
			KeiyakuHoukokuExpDto keiyakutyuOptionDto,
			KeiyakuHoukokuExpDto keiyakutyuMProOptionDto,
			KeiyakuHoukokuExpDto keiyakutyuPosOptionDto,
			Integer coMgKounyuCnt){

		if( keiyakutyuLis == null ){
			//契約中の基本項目が無い場合リスト初期化
			keiyakutyuLis = new ArrayList<KeiyakuHoukokuExpDto>();
		}
		if( keiyakutyuOptionDto != null ){
			//オプション15日締めをセット
			if( null !=keiyakutyuOptionDto.getCoAppAccunt() && keiyakutyuOptionDto.getCoAppAccunt() > 0 ){
				//契約履歴リストセットDTO
				KeiyakuHoukokuExpDto keiRirekiDto = new KeiyakuHoukokuExpDto();
				String appAcount;
				if( keiyakutyuOptionDto.getCoAppAccunt() <= 3 ){
					appAcount = hanyouMastDao.selectById(HmConst.HCD_APP_ACCUNT, String.valueOf( keiyakutyuOptionDto.getCoAppAccunt() ) ).getItemName();
				}else{
					appAcount = keiyakutyuOptionDto.getCoAppAccunt().toString() + "人まで";
				}
				
				keiRirekiDto.setServiceCatName(  "アプリケーション利用アカウント(" + appAcount +")" );

				// 2010/11/29 hamada add
				// 現在割引処理は行っていないのでコメントアウト
				keiRirekiDto.setServicePrice( keiyakutyuOptionDto.getCoAppAccuntPrice());
//				//オプション料金セット（1アプリケーション利用アカウント金額割引）
//				keiRirekiDto.setServicePrice( keiyakutyuOptionDto.getCoAppAccuntPrice() - this.serviceCategoryDao.selectById(HmConst.SERVICE_CAT_CD_APP_ACCUNT).getServicePrice());
//				割引金額が料金以上の場合0をセット
				if( 0 > keiRirekiDto.getServicePrice() )keiRirekiDto.setServicePrice(0);
				
				// 4～6人までは非課金対象
				if (keiyakutyuOptionDto.getCoAppAccunt() <= 2) {
					keiRirekiDto.setServicePrice(0);
				}
				
				keiyakutyuLis.add( keiRirekiDto );
			}
			if( keiyakutyuOptionDto.isCoAppGroup() ){
				//契約履歴リストセットDTO
				KeiyakuHoukokuExpDto keiRirekiDto = new KeiyakuHoukokuExpDto();
				keiRirekiDto.setServiceCatName(  "グループ企業用統合アプリケーション" );
				keiRirekiDto.setServicePrice( keiyakutyuOptionDto.getCoAppGroupPrice() );
				keiyakutyuLis.add( keiRirekiDto );
			}
			if( null != keiyakutyuOptionDto.getCoKokyakuRecordCnt() && keiyakutyuOptionDto.getCoKokyakuRecordCnt() > 0 ){
				
				
				
				//契約履歴リストセットDTO
				KeiyakuHoukokuExpDto keiRirekiDto = new KeiyakuHoukokuExpDto();
				keiRirekiDto.setServiceCatName(  "顧客管理レコード(" + hanyouMastDao.selectById(HmConst.HCD_KOKYAKU_RECORD_CNT, String.valueOf( keiyakutyuOptionDto.getCoKokyakuRecordCnt() ) ).getItemName() +")" );
				keiRirekiDto.setServicePrice( keiyakutyuOptionDto.getCoKokyakuRecordPrice() - this.serviceCategoryDao.selectById(HmConst.SERVICE_CAT_CD_KOKYAKU_RECORD).getServicePrice() );
//				割引金額が料金以上の場合0をセット
				if( 0 > keiRirekiDto.getServicePrice() )keiRirekiDto.setServicePrice(0);
				
				keiyakutyuLis.add( keiRirekiDto );
			}
			//(新規オプション時編集)追加
		}
		if( keiyakutyuMProOptionDto != null ){
			if( null != keiyakutyuMProOptionDto.getCoMailBoxSize() && keiyakutyuMProOptionDto.getCoMailBoxSize() > 0 ){
				//契約履歴リストセットDTO
				KeiyakuHoukokuExpDto keiRirekiDto = new KeiyakuHoukokuExpDto();
				keiRirekiDto.setServiceCatName(  "メールBOXサイズ(" + hanyouMastDao.selectById(HmConst.HCD_MAIL_BOX_SIZE, String.valueOf( keiyakutyuMProOptionDto.getCoMailBoxSize() ) ).getItemName() +")" );
				keiRirekiDto.setServicePrice( keiyakutyuMProOptionDto.getCoMailBoxSizePrice() );
				keiyakutyuLis.add( keiRirekiDto );
			}
			if( null != keiyakutyuMProOptionDto.getCoMailAppCnt() && keiyakutyuMProOptionDto.getCoMailAppCnt() > 0 ){
				//契約履歴リストセットDTO
				KeiyakuHoukokuExpDto keiRirekiDto = new KeiyakuHoukokuExpDto();
				keiRirekiDto.setServiceCatName(  "メールアプリケーション数(" + hanyouMastDao.selectById(HmConst.HCD_MAIL_APP_CNT, String.valueOf( keiyakutyuMProOptionDto.getCoMailAppCnt() ) ).getItemName() +")" );
				keiRirekiDto.setServicePrice( keiyakutyuMProOptionDto.getCoMailAppPrice() );
				keiyakutyuLis.add( keiRirekiDto );
			}

			//2010/09/02 ikemoto メールフォルダー数の削除
			/*
			if( null != keiyakutyuMProOptionDto.getCoMailFolderCnt() && keiyakutyuMProOptionDto.getCoMailFolderCnt() > 0 ){
				//契約履歴リストセットDTO
				KeiyakuHoukokuExpDto keiRirekiDto = new KeiyakuHoukokuExpDto();
				keiRirekiDto.setServiceCatName(  "メールフォルダー数(" + hanyouMastDao.selectById(HmConst.HCD_MAIL_FOLDER_CNT, String.valueOf( keiyakutyuMProOptionDto.getCoMailFolderCnt() ) ).getItemName() +")" );
				keiRirekiDto.setServicePrice( keiyakutyuMProOptionDto.getCoMailFolderPrice() );
				keiyakutyuLis.add( keiRirekiDto );
			}
			*/
		}

		if( keiyakutyuPosOptionDto != null ){

			if( null != keiyakutyuPosOptionDto.getCoTenpoCnt()
					&& keiyakutyuPosOptionDto.getCoTenpoCnt() > 0 ){

				//契約履歴リストセットDTO
				KeiyakuHoukokuExpDto keiRirekiDto = new KeiyakuHoukokuExpDto();
				keiRirekiDto.setServiceCatName(
						"店舗数(" + String.valueOf( keiyakutyuMProOptionDto.getCoTenpoCnt() ) +")" );
				keiRirekiDto.setServicePrice( keiyakutyuMProOptionDto.getCoTenpoCntPrice() );
				keiyakutyuLis.add( keiRirekiDto );
			}

			if( null != keiyakutyuPosOptionDto.getCoPosTermCnt()
					&& keiyakutyuPosOptionDto.getCoPosTermCnt() > 0 ){

				//契約履歴リストセットDTO
				KeiyakuHoukokuExpDto keiRirekiDto = new KeiyakuHoukokuExpDto();
				keiRirekiDto.setServiceCatName(
						"POS端末数(" + String.valueOf( keiyakutyuMProOptionDto.getCoPosTermCnt() ) +")" );
				keiRirekiDto.setServicePrice( keiyakutyuMProOptionDto.getCoPosTermCntPrice() );
				keiyakutyuLis.add( keiRirekiDto );
			}
		}

		if( coMgKounyuCnt > 0 ){
			//契約履歴リストセットDTO
			KeiyakuHoukokuExpDto keiRirekiDto = new KeiyakuHoukokuExpDto();
			keiRirekiDto.setServiceCatName(  "メルマガ配信追加購入数(" + coMgKounyuCnt +")" );

//			keiRirekiDto.setServicePrice( 0 );
			keiRirekiDto.setServicePrice(coMgKounyuCnt * this.serviceCategoryDao.selectById(HmConst.SERVICE_CAT_CD_MG_ADD_HAISIN).getServicePrice());
			keiyakutyuLis.add( keiRirekiDto );

		}

	}

	/**
	 * オプション追加セービス料金取得
	 * @param ServiceCatCd
	 * @param cntOld
	 * @param cntNew
	 * @return
	 */
	private Integer getServicePrice( String ServiceCatCd, Integer cntOld, Integer cntNew, int simeDay, int syoriDay ){


		if( simeDay > syoriDay ){
			//オプション単価取得
			Integer servicePrice = this.serviceCategoryDao.selectById(ServiceCatCd).getServicePrice();
			//締め日以前のオプション変更は変更分の料金を返す。
			if( 0 == cntOld ){
				//新規オプションの場合初期オプション無料考慮
				return servicePrice * ( cntNew - 1 );
			}else{
				if( 1 == cntOld ){
					if( 0 == cntNew ){
						//初期オプション料無料の為オプション解約後も差分無し
						return 0 ;
					}else{
						//オプション追加の場合前回のカウント考慮
						return servicePrice * ( cntNew - cntOld );
					}
				}else{
					//上記条件以外前回のカウント考慮
					return servicePrice * ( cntNew - cntOld );
				}
			}
		}else{
			//締め日を過ぎた変更オプションは変更料金未課金の為、0を返す。
			return 0;
		}


	}

	/**
	 * オプション容量名取得
	 * @param hanyouCd
	 * @param itemCd
	 * @return
	 */
	private String getItemName( String hanyouCd, Integer itemCd ){

		if( null == itemCd || 0 == itemCd){
			return "解除";
		}else{
			return hanyouMastDao.selectById(hanyouCd, String.valueOf( itemCd ) ).getItemName();
		}
	}

}
