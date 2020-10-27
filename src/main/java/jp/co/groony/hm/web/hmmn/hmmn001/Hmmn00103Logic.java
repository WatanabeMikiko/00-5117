/**
 *
 */
package jp.co.groony.hm.web.hmmn.hmmn001;

import java.io.File;
import java.io.IOException;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.CompanyGroupDao;
import jp.co.groony.hm.dao.DeletePartTablesDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.KounyuServiceDao;
import jp.co.groony.hm.dao.MailProAppDao;
import jp.co.groony.hm.dao.ServiceCategoryDao;
import jp.co.groony.hm.dao.TantouEigyouDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.CompanyGroupDto;
import jp.co.groony.hm.dto.CreatePartTablesDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.ServiceCategoryDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * アプリ利用会社編集
 * @author matuda
 *
 */
public class Hmmn00103Logic extends Hmmn001Logic {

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
	 * 会社グループテーブルDAO
	 */
	public CompanyGroupDao companyGroupDao;

	/**
	 * 販売促進アプリユーザ更新フラグ
	 */
	private boolean haUserUpdFlg;

//	/**
//	 * 販売促進ユーザー画像フォルダー
//	 */
//	private String IMAGE_FOLDER_NAME = "image";

	/**
	 * メール送信処理クラス
	 */
	public HmMailSender hmMailSender;

	/**
	 * ジョイントメールアプリテーブルDAO
	 */
	public MailProAppDao mailProAppDao;

	/**
	 * 会社ごとのパーティションテーブル削除
	 */
	public DeletePartTablesDao deletePartTablesDao;

	/**
	 * メール送信
	 *
	 */
	public void mailSend( final Hmmn00103Page page ) throws IOException {

		// サーバ情報設定
		this.hmMailSender.setSmtpSvrInfo();

		//会社名の取得
		CompanyDto companyDto = companyDao.selectById(page.companyCd);
		String tel = "";
		if (!GrStr.isBlank(companyDto.getCoTel1())) {
			tel = companyDto.getCoTel1();
		}
		if (!GrStr.isBlank(companyDto.getCoTel2())) {
			tel += "-" + companyDto.getCoTel2();
		}
		if (!GrStr.isBlank(companyDto.getCoTel3())) {
			tel += "-" + companyDto.getCoTel3();
		}

		List<String> mailRecList = new ArrayList<String>();
		//宛先
		mailRecList.add(page.haUserMail);
		// 本文設定
		String text =
			String.format(
					this.hmCommonLogic.getStrParam(null, null, "hmmn00103.upd.admin.mail.text"),
					companyDto.getCoSyaMei(), page.haUserName,
					page.companyCd, page.huDtoOld.getHaUserId(), page.haUserId,
					page.huDtoOld.getHaPass(), page.haPass);
		// 送信情報を設定
		this.hmMailSender.setSendMailInfo(
				this.hmCommonLogic.getStrParam(null, null, "hmmn00103.upd.admin.mail.subject"),	// 件名
				text,																				// 内容
				mailRecList, 																		// 宛先(TO)
				null,																				// 宛先(CC)
				null,																				// 宛先(BCC)
				this.hmCommonLogic.getStrParam(null, null, "webmaster.address"), 					// 送信者アドレス
				this.hmCommonLogic.getStrParam(null, null, "webmaster.address"), 					// 送信者名
				null,																				// 添付ファイル
				null,
				false,
				null,
				null
				);
		// 送信
		this.hmMailSender.send();

	}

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
	 * 購入履歴取得
	 * @param companyCd
	 * @return
	 */
	public List<MonthlyDto> getKounyuRireki( Integer companyCd ){

		List<MonthlyDto> kounyuRirekiLis = new ArrayList<MonthlyDto>();

		//最初の日付
		Date first = this.keiyakuHoukokuExpDao.minSyoriDate(companyCd);

		if( first == null )return kounyuRirekiLis;

		//現在の日付
		Date now = GrDate.getSysDate();
		//履歴最終月
		String endYm = GrDate.dateToStr(now, "yyyy-MM");

		for (Date dispDat = first ;!GrDate.dateToStr(dispDat, "yyyy-MM").equals(endYm); dispDat = GrDate.addMonth( dispDat, 1)) {
			//購入履歴リスト
			MonthlyDto monthlyDto = new MonthlyDto();
			//表示年月
			String dispMonth = GrDate.dateToStr(dispDat, "yyyy-MM");
			//合計金額取得
			//課金開始取得の今月の月末15日前取得
			String sime = dispMonth + "-" + String.valueOf(GrDate.monthEndDayByDate( dispDat) - 13 );
			//ジョイントメール取得日付
			String simeMeilPro = this.keiyakuHoukokuExpDao.getSimeMeilPro( companyCd, dispMonth, sime);
			if( GrStr.isBlank(simeMeilPro) ){
				//ジョイントメール契約が存在しない場合締め日を返す
				simeMeilPro = sime;
			}
			//購入合計金額取得(基本項目)
			Integer goukeiPrice = this.keiyakuHoukokuExpDao.getGoukeiKingaku(companyCd, dispMonth, sime);
			if( goukeiPrice == null ){
				//購入金額が存在しない場合0を返す
				goukeiPrice = 0;
			}
			Integer goukeiPriceMg = this.keiyakuHoukokuExpDao.getGoukeiKingakuMg(companyCd, dispMonth, sime, simeMeilPro);
			if( goukeiPriceMg != null ){
				goukeiPrice = goukeiPrice + goukeiPriceMg;
			}
			Integer goukeiPriceOption = this.keiyakuHoukokuExpDao.getGoukeiKingakuOption(companyCd, sime);
			if( goukeiPriceOption != null ){
				goukeiPrice = goukeiPrice + goukeiPriceOption;
			}
			Integer goukeiPriceMPro = this.keiyakuHoukokuExpDao.getGoukeiKingakuMPro(companyCd, simeMeilPro);
			if( goukeiPriceMPro != null ){
				goukeiPrice = goukeiPrice + goukeiPriceMPro;
			}
			//月間リストに表示項目セット
			monthlyDto.setDispMonth( dispMonth );
			//合計金額セット
			monthlyDto.setGoukeiPrice( goukeiPrice );

			//月刊データを購入履歴リストにセット
			kounyuRirekiLis.add( monthlyDto );

		}


		return kounyuRirekiLis;

	}

	/**
	 * 購入サービス取得
	 * @param companyCd
	 * @return
	 */
	public List<ServiceCategoryDto> getKounyuService( Integer companyCd ){


		//現在の日付
		Date now = GrDate.getSysDate();
		//当月の締め日取得
		String sime = GrDate.dateToStr( now, "yyyy-MM") + "-" + String.valueOf(GrDate.monthEndDayByDate( now ) - 14 );
		//基本サービス
		List<ServiceCategoryDto> kounyuSvLis = this.serviceCategoryDao.getKounyuService(companyCd, sime);

		//オプション取得のためアプリ購入会社テーブルデータ取得
		CompanyDto companyDto = this.companyDao.dipCompanyById(companyCd);
		if ( companyDto.getCoAppAccunt() != null && companyDto.getCoAppAccunt() != 0 ){
			ServiceCategoryDto sCateDto = new ServiceCategoryDto();
			sCateDto.setServiceCatCd(HmConst.SERVICE_CAT_CD_APP_ACCUNT);
			sCateDto.setServiceKbn(HmConst.SERVICE_KBN_OPTION);
			String appAcount;
			if( companyDto.getCoAppAccunt() <= 3 ){
				appAcount = hanyouMastDao.selectById(HmConst.HCD_APP_ACCUNT, String.valueOf( companyDto.getCoAppAccunt() ) ).getItemName();
			}else{
				appAcount = companyDto.getCoAppAccunt().toString() + "人まで";
			}
			sCateDto.setServiceCatName("アプリケーション利用アカウント(" + appAcount + ")" );
			//購入リストにセット
			kounyuSvLis.add( sCateDto );
		}
		if( companyDto.getCoMailBoxSize() != null && companyDto.getCoMailBoxSize() != 0 ){
			ServiceCategoryDto sCateDto = new ServiceCategoryDto();
			sCateDto.setServiceCatCd(HmConst.SERVICE_CAT_CD_MAIL_BOX);
			sCateDto.setServiceKbn(HmConst.SERVICE_KBN_OPTION);
			sCateDto.setServiceCatName("メールBOXサイズ(" + hanyouMastDao.selectById(HmConst.HCD_MAIL_BOX_SIZE, String.valueOf( companyDto.getCoMailBoxSize() ) ).getItemName() + ")");
			//購入リストにセット
			kounyuSvLis.add( sCateDto );
		}
		if( companyDto.getCoMailAppCnt() != null && companyDto.getCoMailAppCnt() != 0 ){
			ServiceCategoryDto sCateDto = new ServiceCategoryDto();
			sCateDto.setServiceCatCd(HmConst.SERVICE_CAT_CD_MAIL_APP);
			sCateDto.setServiceKbn(HmConst.SERVICE_KBN_OPTION);
			sCateDto.setServiceCatName("メールアプリケーション数(" + hanyouMastDao.selectById(HmConst.HCD_MAIL_APP_CNT, String.valueOf( companyDto.getCoMailAppCnt() ) ).getItemName() + ")");
			//購入リストにセット
			kounyuSvLis.add( sCateDto );

		}
		//2010/09/02 ikemoto メールフォルダー数の削除
		/*
		if( companyDto.getCoMailFolderCnt() != null && companyDto.getCoMailFolderCnt() != 0 ){
			ServiceCategoryDto sCateDto = new ServiceCategoryDto();
			sCateDto.setServiceCatCd(HmConst.SERVICE_CAT_CD_MAIL_FOLDER);
			sCateDto.setServiceKbn(HmConst.SERVICE_KBN_OPTION);
			sCateDto.setServiceCatName("メールフォルダー数(" + hanyouMastDao.selectById(HmConst.HCD_MAIL_FOLDER_CNT, String.valueOf( companyDto.getCoMailFolderCnt() ) ).getItemName() + ")");
			//購入リストにセット
			kounyuSvLis.add( sCateDto );

		}
		*/
		if( companyDto.isCoAppGroup() ){
			ServiceCategoryDto sCateDto = new ServiceCategoryDto();
			sCateDto.setServiceCatCd(HmConst.SERVICE_CAT_CD_GROUP);
			sCateDto.setServiceKbn(HmConst.SERVICE_KBN_OPTION);
			sCateDto.setServiceCatName("グループ企業用統合アプリケーション");
			//購入リストにセット
			kounyuSvLis.add( sCateDto );
		}
		if( companyDto.getCoKokyakuRecordCnt()!= null && companyDto.getCoKokyakuRecordCnt() != 0 ){
			ServiceCategoryDto sCateDto = new ServiceCategoryDto();
			sCateDto.setServiceCatCd(HmConst.SERVICE_CAT_CD_KOKYAKU_RECORD);
			sCateDto.setServiceKbn(HmConst.SERVICE_KBN_OPTION);
			sCateDto.setServiceCatName("顧客管理レコード数(" + hanyouMastDao.selectById(HmConst.HCD_KOKYAKU_RECORD_CNT, String.valueOf( companyDto.getCoKokyakuRecordCnt() ) ).getItemName() + ")");
			//購入リストにセット
			kounyuSvLis.add( sCateDto );

		}
		if( companyDto.getCoMgKounyuCnt() != null && companyDto.getCoMgKounyuCnt() != 0 ){
			ServiceCategoryDto sCateDto = new ServiceCategoryDto();
			sCateDto.setServiceCatCd(HmConst.SERVICE_CAT_CD_MG_HAISIN);
			sCateDto.setServiceKbn(HmConst.SERVICE_KBN_OPTION);
			sCateDto.setServiceCatName("メルマガ配信追加購入数(" + companyDto.getCoMgKounyuCnt() + ")");
			//購入リストにセット
			kounyuSvLis.add( sCateDto );

		}

		return kounyuSvLis;

	}


//↓↓↓↓↓↓↓↓↓↓↓↓↓↓更新作業↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓
	/**
	 * 担当営業変更
	 * @param  ページクラス
	 * @return 登録件数
	 */
	public int doUpdate(final Hmmn00103Page page) throws Exception{


		int cnt = 0;	//登録結果件数

		//引数のチェック
		if(null == page) return cnt;

		//画面情報をテーブルDTOにセット
		final CompanyDto comDto = setComTableDto(page);
		final HansokuUserDto haUDto = setHaUTableDto(page);

		//登録
		try{
			cnt = this.companyDao.update(comDto);

			// グループ企業削除
			this.companyGroupDao.deleteByCompanyCd(comDto.getCompanyCd());
			// グループ企業登録
			if (page.companyGroupItems.size() > 0) {
				this.insCompanyGroup(
				// 会社グループリスト（グループ企業）
						page.companyGroupItems,
						// 新規登録顧客コード
						comDto.getCompanyCd(),
						// ログイン営業者コード
						page.getTantouEigyouDto().getTaEigyoCd());
			}

			if(!GrStr.isBlank(haUDto.getHaUserId())){
				if(this.haUserUpdFlg){
					if(!haUDto.getHaUserId().equals(page.haUserIdOld)){
						//ユーザIDの更新
						this.updHaUserId(page);
					}
					//担当者(販売促進アプリユーザ)更新
					this.hansokuUserDao.update(haUDto);
				}else{
					//担当者(販売促進アプリユーザ)新規
					this.hansokuUserDao.insert(haUDto);
				}
			}else{
//				//担当者(販売促進アプリユーザ)指定無い場合削除
//				this.hansokuUserDao.deleteByCompanyCd(page.companyCd, HmConst.USER_ROLE_ADMIN);
//				//画像登録担当者削除時画像削除
//				if(!GrStr.isBlank(haUDto.getHaUserImage()))this.deleteFile( haUDto.getCompanyCd(), haUDto.getHaUserImage() );
			}

			// 10/10/20 ootsubo 契約情報送信先メールアドレス登録
			this.InsertKeiyakuAnnounceMailAddress( page, page.companyCd );

		}catch (NotSingleRowUpdatedRuntimeException e){
			//排他エラー
			throw new SRuntimeException("Wapp0001");
		}

		return cnt;

	}

	/**
	 * グループ企業登録
	 * @param companyGroupItems		：グループ企業リスト
	 * @param companyCd				：新規登録会社コード
	 * @param taEigyoCd				：ログイン営業者コード
	 */
	private void insCompanyGroup(List<CompanyDto> GroupItems,Integer companyCd, String taEigyoCd ){

		for (CompanyDto dto : (List<CompanyDto>) GroupItems) {

			CompanyGroupDto cgDto = new CompanyGroupDto();
			cgDto.setCompanyCd(companyCd);				//会社コード
			cgDto.setGrpCompanyCd(dto.getCompanyCd());	//グループ会社コード
			cgDto.setSysInfo(
					taEigyoCd, GrDate.getSysTimestamp(), taEigyoCd, GrDate.getSysTimestamp());

			//会社グループDB登録（グループ企業）
			this.companyGroupDao.insert(cgDto);
		}

	}


	/**
	 * ユーザIDの更新
	 * @param page
	 */
	private void updHaUserId(final Hmmn00103Page page){

			try{
				this.hansokuUserDao.updateHaUserId(page.companyCd, page.haUserId,page.haUserIdOld,page.haUserUpdDate);
			}catch (NotSingleRowUpdatedRuntimeException e){
				//排他エラー
				throw new SRuntimeException("Wapp0001");
			}
	}

//	/**
//	 * 担当画像削除(hm_data/会社コード/image/画像ファイル)
//	 * 担当削除時
//	 * @param companyCd
//	 * @param HaUserImage
//	 * @throws Exception
//	 */
//	private void deleteFile( Integer companyCd, String HaUserImage )
//	throws Exception{
//
//		String delFilePath =
//			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
//			companyCd + File.separator + this.IMAGE_FOLDER_NAME + File.separator +
//			HaUserImage ;
//
//		//画像削除(hm_data/会社コード/画像ファイル)
//		GrFile.del(delFilePath);
//	}


	/**
	 * アプリ購入会社項目セット
	 * @param page
	 * @return
	 */
	private CompanyDto setComTableDto(final Hmmn00103Page page){

		//アプリ購入会社情報最新取得
		CompanyDto comDto = companyDao.selectById(page.companyCd);

		comDto.setCompanyCd(page.companyCd);					//会社コード
		comDto.setCoSyaMei(page.coSyaMei);						//会社名
		comDto.setCoFurigana(page.coFurigana);					//フリガナ
		comDto.setCoKashira(page.coKashira);					//頭文字

		if (page.coKaiinSyaMei == null || page.coKaiinSyaMei.length() == 0) {
			comDto.setCoKaiinSyaMei(page.coSyaMei);				//会員向け会社名
		} else {
			comDto.setCoKaiinSyaMei(page.coKaiinSyaMei);		//会員向け会社名
		}

		comDto.setCoPostNo1(page.coPostNo1);					//郵便番号1
//		comDto.setCoPostNo2(page.coPostNo2);					//郵便番号2
		comDto.setCoAddCd(page.coAddCd);						//都道府県コード
		comDto.setCoAddress1(page.coAddress1);					//住所1
		comDto.setCoAddress2(page.coAddress2);					//住所2
		comDto.setCoAddress3(page.coAddress3);					//住所3
		comDto.setCoGyousyuCd(page.coGyousyuCd);				//業種コード
		comDto.setCoTel1(page.coTel1);							//電話番号(市外局番)
//		comDto.setCoTel2(page.coTel2);							//電話番号(市内局番)
//		comDto.setCoTel3(page.coTel3);							//電話番号(加入者番号)
		comDto.setCoMailAddress(page.coMailAddress);			//メールアドレス
		comDto.setCoTanTel1(page.coTanTel1);					//担当者電話番号(市外局番)
		comDto.setCoTanTel2(page.coTanTel2);					//担当者電話番号(市内局番)
		comDto.setCoTanTel3(page.coTanTel3);					//担当者電話番号(加入者番号)
		comDto.setCoTanMTel1(page.coTanMTel1);					//担当者携帯番号(1～3桁)
		comDto.setCoTanMTel2(page.coTanMTel2);					//担当者携帯番号(4～7桁)
		comDto.setCoTanMTel3(page.coTanMTel3);					//担当者携帯番号(8～11桁)
		comDto.setCoTanAge(page.coTanAge);						//担当者年齢
		comDto.setCoTanSexCd(page.coTanSexCd);					//担当者性別コード
		comDto.setCoTanYaku(page.coTanYaku);					//担当者役職
		//担当者登録日付
		if( null == page.coTanRegDate && !GrStr.isBlank(page.haUserId) ){
			comDto.setCoTanRegDate(GrDate.getSysDate());
		}else{
			comDto.setCoTanRegDate(page.coTanRegDate);
		}
		comDto.setCoKetName(page.coKetName);					//決裁者名
		comDto.setCoKetMail(page.coKetMail);					//決裁者メールアドレス
		comDto.setCoKetTel1(page.coKetTel1);					//決裁者電話番号(市外局番)
		comDto.setCoKetTel2(page.coKetTel2);					//決裁者電話番号(市内局番)
		comDto.setCoKetTel3(page.coKetTel3);					//決裁者電話番号(加入者番号)
		comDto.setCoKetMTel1(page.coKetMTel1);					//決裁者携帯番号(1～3桁)
		comDto.setCoKetMTel2(page.coKetMTel2);					//決裁者携帯番号(4～7桁)
		comDto.setCoKetMTel3(page.coKetMTel3);					//決裁者携帯番号(8～11桁)
		comDto.setCoKetAge(page.coKetAge);						//決裁者年齢
		comDto.setCoKetSexCd(page.coKetSexCd);					//決裁者性別コード
		comDto.setCoKetYaku(page.coKetYaku);					//決裁者役職
		comDto.setCoKetBikou(page.coKetBikou);					//決裁者備考
		//決裁者登録日付
		if( null == page.coKetRegDate && !GrStr.isBlank(page.coKetName) ){
			comDto.setCoKetRegDate(GrDate.getSysDate());
		}else{
			comDto.setCoKetRegDate(page.coKetRegDate);
		}
		if( GrStr.isBlank( page.coLoginUrl) ){					//ログインＵＲＬ
			comDto.setCoLoginUrl( null );
		}else{
			comDto.setCoLoginUrl( page.coLoginUrl.replace(" ", "") );
		}
		comDto.setCoBikou(page.coBikou);						//備考
		comDto.setCoAppAccunt(page.coAppAccunt);				//アプリケーション利用アカウント数
		comDto.setCoMailBoxSize(page.coMailBoxSize);			//メールＢＯＸサイズ
		comDto.setCoMailAppCnt(page.coMailAppCnt);				//メールアプリケーション数(アカウント数)

		//2010/09/02 ikemoto メールフォルダー数の削除
		//comDto.setCoMailFolderCnt(page.coMailFolderCnt);		//メールフォルダ数
		comDto.setCoAppGroup(page.coAppGroup);					//グループ
		comDto.setCoMgKounyuCnt(page.coMgKounyuCnt);			//メルマガ配信追加購入数の総購入数
		comDto.setCoMgTotalSendcnt(page.coMgTotalSendcnt);		//メルマガ総配信数
		comDto.setCoKokyakuRecordCnt(page.coKokyakuRecordCnt);	//顧客管理レコード数
		comDto.setCoTenpoCnt(page.coTenpoCnt);					//店舗数
		comDto.setCoPosTermCnt(page.coPosTermCnt);				//POS端末数
		comDto.setCoTaEigyoCd(page.coTaEigyoCd);				//担当営業コード
		comDto.setCoKeiyakuKbn(page.coKeiyakuKbn);				//契約区分
		comDto.setSysInfo(
				page.regUser, page.regDate,page.getTantouEigyouDto().getTaEigyoCd(), page.updDate);

		return comDto;
	}

	/**
	 * 販売促進アプリユーザ項目セット
	 * @param page
	 * @return
	 */
	private HansokuUserDto setHaUTableDto(final Hmmn00103Page page){

		HansokuUserDto haUDto = new HansokuUserDto();

		// 10/10/25 ootsubo 管理者ではなく責任者を取得するよう修正。
		//販売促進アプリユーザー既存データ取得
//		List<HansokuUserDto> preHaULis = this.hansokuUserDao.selectByCompanyCd( page.companyCd, HmConst.USER_ROLE_ADMIN );
//		HansokuUserDto preHaUDto = new HansokuUserDto();
//		if( preHaULis.size() > 0 ){
//			//更新データなのでtrueセット
//			this.haUserUpdFlg = true;
//			preHaUDto = preHaULis.get(0);
//			//販売促進アプリユーザ（管理者）のＤＴＯ取得。
//			haUDto = preHaUDto;
//		}else{
//			haUDto = new HansokuUserDto();
//		}
		HansokuUserDto preHaUDto =
			 this.hansokuUserDao.selectAdminUser( page.companyCd );
		if( null == preHaUDto ) {
			 haUDto = new HansokuUserDto();
		 } else {
			 this.haUserUpdFlg = true;
			 haUDto = preHaUDto;
		 }

		haUDto.setCompanyCd(page.companyCd);								//会社コード
		haUDto.setHaUserId(page.haUserId);									//ユーザID
		haUDto.setHaUserName(page.haUserName);								//ユーザ名
		haUDto.setHaPass(page.haPass);										//パスワード
		haUDto.setHaUserMail(page.haUserMail);								//メールアドレス
		haUDto.setHaUserImage(preHaUDto.getHaUserImage());					//画像ファイル
		haUDto.setHaUserBikou(page.haUserBikou);							//備考
		haUDto.setRoleKbn(HmConst.USER_ROLE_ADMIN);							//権限
		haUDto.setInitServiceCd(preHaUDto.getInitServiceCd());				//最初に表示するアプリ
		haUDto.setInitPartId(preHaUDto.getInitPartId());					//最初に表示するアプリ画面
		haUDto.setInitKokyakuYoutoKbn(preHaUDto.getInitKokyakuYoutoKbn());	//最初に表示する顧客用途
		haUDto.setInitMailFolder(preHaUDto.getInitMailFolder());			//初期表示メールＰＲＯフォルダ番号
		haUDto.setInitMailApp(preHaUDto.getInitMailApp());					//初期表示ジョイントメールアプリ番号
		haUDto.setHaAdminUserFlg(true);										//１会社につき一人の管理ユーザを示すフラグ
		if (!hmCommonLogic.isReadOnlySite()) {
			haUDto.setHaLoginInfoCookieStr( preHaUDto.getHaLoginInfoCookieStr() );
		}
		haUDto.setHaTodoTakeOverKbn( preHaUDto.getHaTodoTakeOverKbn() );
		haUDto.setHaTodoAlertTime( preHaUDto.getHaTodoAlertTime() );
		haUDto.setHaTodoTakeoverConfirmDate( preHaUDto.getHaTodoTakeoverConfirmDate() );
		haUDto.setTenpoGroupNo( preHaUDto.getTenpoGroupNo() );				//店舗グループNO
		haUDto.setHaJmlistDispKbn( preHaUDto.getHaJmlistDispKbn() );
		if(haUserUpdFlg){
			//更新登録
			haUDto.setSysInfo(
					page.haUserRegUser, page.haUserRegDate, page.getTantouEigyouDto().getTaEigyoCd(), page.haUserUpdDate);
		}else{
			//新規登録
			haUDto.setSysInfo(
					page.getTantouEigyouDto().getTaEigyoCd(), GrDate.getSysTimestamp(),page.getTantouEigyouDto().getTaEigyoCd(), GrDate.getSysTimestamp());



		}

		return haUDto;
	}
//↓↓↓↓↓↓↓↓↓↓↓↓↓↓削除処理↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓

	/**
	 * アプリ購入会社情報削除
	 * @param
	 * @return
	 */
	public int deleteById(Hmmn00103Page page)
	throws Exception{

		CompanyDto ComDto = new CompanyDto();
		ComDto.setPkey(page.companyCd);									//キー情報の設定
		ComDto.setSysInfo(null, null, page.updUser, page.updDate);		//排他情報の設定


		//購入サービスチェック
		if(this.kounyuServiceDao.selectByCompanyCd( page.companyCd ).size() > 0 ){
			List<Object> olist = new ArrayList<Object>();
			olist.add(page.coSyaMei);
			throw new SRuntimeException("Eapp2015", olist.toArray());
		}
		//削除
		int cnt = 0;
		try{
			//アプリ購入会社削除
			cnt = this.companyDao.delete(ComDto);
			//販売促進ユーザ削除
			this.hansokuUserDao.deleteByCompanyCd(page.companyCd, null);

		}catch (NotSingleRowUpdatedRuntimeException e){
    		//排他警告
			throw new SRuntimeException("Wapp0001");
    	}

		//データフォルダー削除
		this.deleteDirectory( page.companyCd );

		return cnt;
	}

	/**
	 * 会社ごとのパーティションテーブルを削除
	 * @param
	 * @return
	 */
	public void deleteCompanyPartTables(Integer companyCd)
	throws Exception{

		//2010/12/06 ikemoto
		CreatePartTablesDto dto = new CreatePartTablesDto();
		dto.setCompanyCd(companyCd);
		this.deletePartTablesDao.deleteCompanyPartTables(dto);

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
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			companyCd + File.separator  ;
			//データフォルダー削除(hm_data/会社コード/)
			GrFile.del(delFilePath);
	}
}
