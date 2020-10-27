/**
 *
 */
package jp.co.groony.hm.web.hmmn.hmmn001;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.CompanyGroupDao;
import jp.co.groony.hm.dao.ConsumerKbnDao;
import jp.co.groony.hm.dao.CreatePartTablesDao;
import jp.co.groony.hm.dao.GenerationDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.MailProAppDao;
import jp.co.groony.hm.dao.PosSystemManageCompanyDao;
import jp.co.groony.hm.dao.TenpoGroupDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.CompanyGroupDto;
import jp.co.groony.hm.dto.CreatePartTablesDto;
import jp.co.groony.hm.dto.GenerationDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * 担当営業新規登録
 * @author matuda
 *
 */
public class Hmmn00101Logic extends Hmmn001Logic {

	/**
	 * 販促アプリの購入会社テーブルDAO
	 */
	public CompanyDao companyDao;

	/**
	 * 販売促進アプリユーザDAO
	 */
	public HansokuUserDao hansokuUserDao;

	/**
	 * 汎用マスターDAO
	 */
	public HanyouMastDao hanyouMastDao;

	/**
	 * 登録店舗コード
	 */
	public Integer companyCd;

	/**
	 * 登録店舗グループNo
	 */
	public Integer tenpoGroupNo;

	/**
	 * メール送信処理クラス
	 */
	public HmMailSender hmMailSender;

	/**
	 * ジョイントメールアプリテーブルDAO
	 */
	public MailProAppDao mailProAppDao;

	/**
	 * 会社グループテーブルDAO
	 */
	public CompanyGroupDao companyGroupDao;

	/**
	 * 店舗グループDAO
	 */
	public TenpoGroupDao tenpoGroupDao;

	/**
	 * 会社ごとのパーティションテーブル作成
	 */
	public CreatePartTablesDao createPartTablesDao;

	/* Add start n.shinki 年代マスタの設定 */
	/**
	 * 年代マスタテーブルDAO
	 */
	public GenerationDao generationDao;

	/**
	 * 年代種別テーブルDAO
	 */
	public ConsumerKbnDao consumerKbnDao;
	/* Add end n.shinki 年代マスタの設定 */

	/**
	 * POS管理(会社単位)DAO
	 */
	public PosSystemManageCompanyDao posSystemManageCompanyDao;

	/**
	 * メール送信
	 *
	 */
	public void mailSend( final Hmmn00101Page page ) throws IOException {

		// サーバ情報設定
		this.hmMailSender.setSmtpSvrInfo();

		//会社名の取得
		CompanyDto companyDto = companyDao.selectById(this.companyCd);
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
					this.hmCommonLogic.getStrParam(null, null, "hmmn00101.ins.admin.mail.text"),
					companyDto.getCoSyaMei(), page.haUserName,
					this.companyCd, page.haUserId,
					page.haPass);
		// 送信情報を設定
		this.hmMailSender.setSendMailInfo(
				this.hmCommonLogic.getStrParam(null, null, "hmmn00101.ins.admin.mail.subject"),	// 件名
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
	 * アプリ購入会社新規登録
	 * @param  ページクラス
	 * @return 登録件数
	 */
	public Integer doInsert(final Hmmn00101Page page)
	throws SRuntimeException{

		//登録
		try{
			this.companyCd = this.companyDao.getNextvalCompanyCdSeq();
			this.tenpoGroupNo = this.tenpoGroupDao.getNextvalTgNoSeq();

			//画面アプリ購入会社情報をテーブルDTOにセット
			final CompanyDto CoDto = setCompanyDto(page);
			//画面販売促進ユーザ情報をテーブルDTOにセット
			final HansokuUserDto HauDto = setHansokuUserDto(page);
			//全店の店舗グループ情報をテーブルDTOにセット
			final TenpoGroupDto tgDto = setTenpoGroupDto(page);

			//アプリ購入会社
			this.companyDao.insert(CoDto);
			// 店舗グループに全店登録
			this.tenpoGroupDao.insert2(tgDto);
			if(!GrStr.isBlank(HauDto.getHaUserId())){
				//販売促進アプリユーザ(担当者)
				this.hansokuUserDao.insert(HauDto);
			}

			// グループ企業登録
			if (page.companyGroupItems.size() > 0) {
				this.insCompanyGroup(
				// 顧客グループリスト（グループ企業）
						page.companyGroupItems,
						// 新規登録顧客コード
						this.companyCd,
						// ログイン者ID
						page.getTantouEigyouDto().getTaEigyoCd());
			}

			// 10/10/20 ootsubo 契約情報送信先メールアドレス登録
			this.InsertKeiyakuAnnounceMailAddress( page, this.companyCd );

			/* Add start n.shinki 年代マスタの設定 */
			this.insertGeneration(page);
			/* Add end n.shinki 年代マスタの設定 */

			// 店舗グループに全店登録
			this.posSystemManageCompanyDao.insertByCompanyCd(this.companyCd, page.getTantouEigyouDto().getTaEigyoCd());

		}catch (NotSingleRowUpdatedRuntimeException e){
			//排他エラー
			throw new SRuntimeException("Wapp0001");
		}

		return this.companyCd;
	}


	/**
	 * 会社ごとのパーティションテーブル作成
	 * @param companyCd
	 * @return
	 */
	public void createCompanyPartTables(Integer companyCd) {

		//2010/12/06 ikemoto
		CreatePartTablesDto dto = new CreatePartTablesDto();
		dto.setCompanyCd(companyCd);
		this.createPartTablesDao.createCompanyPartTables(dto);
	}

	/**
	 * 店舗グループDTOに設定
	 * @param page
	 * @return
	 */
	private TenpoGroupDto setTenpoGroupDto(Hmmn00101Page page) {

		// 店舗グループに全店情報設定
		TenpoGroupDto tenpoGroupDto = new TenpoGroupDto();

		//店舗グループNO
		tenpoGroupDto.setTenpoGroupNo(this.tenpoGroupNo);
		//会社コード
		tenpoGroupDto.setCompanyCd(this.companyCd);
		//店舗グループ名
		tenpoGroupDto.setTenpoGroupName(HmConst.TENPO_GROUP_NAME_ALL);
		//店舗グループ区分（全店：0、単独：1）
		tenpoGroupDto.setTenpoGroupKbn(HmConst.TENPO_GROUP_KBN_ALL);
		//登録ユーザ
		tenpoGroupDto.setRegUser(page.getTantouEigyouDto().getTaEigyoCd());
		//登録日付
		tenpoGroupDto.setRegDate(GrDate.getSysTimestamp());
		//更新ユーザ
		tenpoGroupDto.setUpdUser(page.getTantouEigyouDto().getTaEigyoCd());
		//更新日付
		tenpoGroupDto.setTimestamp(GrDate.getSysTimestamp());

		return tenpoGroupDto;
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
	 * 画面情報をアプリ購入会社テーブルDTOに設定
	 * @param  ページクラス
	 * @return
	 */
	private CompanyDto setCompanyDto(final Hmmn00101Page page){

		CompanyDto companyDto = new CompanyDto();

		companyDto.setCompanyCd(this.companyCd);			//会社コード
		companyDto.setCoSyaMei(page.coSyaMei);				//会社名
		companyDto.setCoFurigana(page.coFurigana);			//フリガナ
		companyDto.setCoKashira(page.coKashira);			//頭文字
		companyDto.setCoKaiinSyaMei(page.coSyaMei);			//会員向け会社名
		companyDto.setCoPostNo1(page.coPostNo1);			//郵便番号1
//		companyDto.setCoPostNo2(page.coPostNo2);			//郵便番号2
		companyDto.setCoAddCd(page.coAddCd);				//都道府県コード
		companyDto.setCoAddress1(page.coAddress1);			//住所1
		companyDto.setCoAddress2(page.coAddress2);			//住所2
		companyDto.setCoAddress3(page.coAddress3);			//住所3
		companyDto.setCoGyousyuCd(page.coGyousyuCd);		//業種コード
		companyDto.setCoTel1(page.coTel1);					//電話番号(市外局番)
//		companyDto.setCoTel2(page.coTel2);					//電話番号(市内局番)
//		companyDto.setCoTel3(page.coTel3);					//電話番号(利用者番号)
		companyDto.setCoMailAddress(page.coMailAddress);	//メールアドレス
		companyDto.setCoTanTel1(page.coTanTel1);			//担当者電話番号(市外局番)
		companyDto.setCoTanTel2(page.coTanTel2);			//担当者電話番号(市内局番)
		companyDto.setCoTanTel3(page.coTanTel3);			//担当者電話番号(利用者番号)
		companyDto.setCoTanMTel1(page.coTanMTel1);			//担当者携帯番号(1～3桁)
		companyDto.setCoTanMTel2(page.coTanMTel2);			//担当者携帯番号(4～7桁)
		companyDto.setCoTanMTel3(page.coTanMTel3);			//担当者携帯番号(8～11桁)
		companyDto.setCoTanAge(page.coTanAge);				//担当者年齢
		companyDto.setCoTanSexCd(page.coTanSexCd);			//担当者性別コード
		companyDto.setCoTanYaku(page.coTanYaku);			//担当者役職
		if(!GrStr.isBlank(page.haUserId)){
			companyDto.setCoTanRegDate(GrDate.getSysDate());//担当者登録日付
		}
		companyDto.setCoKetName(page.coKetName);			//決裁者名
		companyDto.setCoKetMail(page.coKetMail);			//決裁者メールアドレス
		companyDto.setCoKetTel1(page.coKetTel1);			//決裁者電話番号(市外局番)
		companyDto.setCoKetTel2(page.coKetTel2);			//決裁者電話番号(市内局番)
		companyDto.setCoKetTel3(page.coKetTel3);			//決裁者電話番号(利用者番号)
		companyDto.setCoKetMTel1(page.coKetMTel1);			//決裁者担当者携帯番号(1～3桁)
		companyDto.setCoKetMTel2(page.coKetMTel2);			//決裁者担当者携帯番号(4～7桁)
		companyDto.setCoKetMTel3(page.coKetMTel3);			//決裁者担当者携帯番号(8～11桁)
		companyDto.setCoKetAge(page.coKetAge);				//決裁者年齢
		companyDto.setCoKetSexCd(page.coKetSexCd);			//決裁者性別コード
		companyDto.setCoKetYaku(page.coKetYaku);			//決裁者役職
		companyDto.setCoKetBikou(page.coKetBikou);			//決裁者備考
		if(!GrStr.isBlank(page.coKetName)){
			companyDto.setCoKetRegDate(GrDate.getSysDate());//決裁者登録日
		}
		if( GrStr.isBlank(page.coLoginUrl) ){				//ログインＵＲＬ
			companyDto.setCoLoginUrl( null );
		}else{
			companyDto.setCoLoginUrl( page.coLoginUrl.replace(" ", "") );
		}
		companyDto.setCoBikou(page.coBikou);				//備考
		companyDto.setCoTaEigyoCd(page.coTaEigyouCd);		//担当営業コード
		companyDto.setCoKeiyakuKbn(page.coKeiyakuKbn);		//契約区分
		companyDto.setCoMgTotalSendcnt(0);					//メルマガ総配信数初期値0セット
		companyDto.setSysInfo(
				page.getTantouEigyouDto().getTaEigyoCd(), GrDate.getSysTimestamp(), page.getTantouEigyouDto().getTaEigyoCd(), GrDate.getSysTimestamp());

		//↓↓↓↓↓↓↓アプリ初期値設定↓↓↓↓↓↓↓↓↓
		companyDto.setCoAppAccunt(
				Integer.parseInt(HmConst.APP_ACCUNT_KBN_3));//アプリケーション利用アカウント数：初期値(1～3人)
		companyDto.setCoKokyakuRecordCnt(1);				//顧客管理レコード数：初期値（5000）
		//↑↑↑↑↑↑↑アプリ初期値設定↑↑↑↑↑↑↑↑↑

		return companyDto;
	}

	/**
	 * 画面情報を販売促進ユーザテーブルDTOに設定
	 * @param  ページクラス
	 * @return
	 */
	private HansokuUserDto setHansokuUserDto(final Hmmn00101Page page){

		HansokuUserDto hansokuUserDto = new HansokuUserDto();

		hansokuUserDto.setCompanyCd(this.companyCd);							//登録店舗コード
		hansokuUserDto.setHaUserId(page.haUserId);								//ユーザＩＤ
		hansokuUserDto.setHaUserName(page.haUserName);							//ユーザ名
		hansokuUserDto.setHaPass(page.haPass);									//パスワード
		hansokuUserDto.setHaUserMail(page.haUserMail);							//メールアドレス
		hansokuUserDto.setHaUserBikou(page.haUserBikou);						//備考
		hansokuUserDto.setRoleKbn(HmConst.USER_ROLE_ADMIN);						//権限区分(管理者ユーザ)
		hansokuUserDto.setInitServiceCd(HmConst.SERVICE_CD_KOKYAKU);			//最初に表示するアプリ
		hansokuUserDto.setInitPartId(HmConst.INIT_PART_KOKYAKU);				//最初に表示するアプリ画面
		hansokuUserDto.setInitKokyakuYoutoKbn(HmConst.INIT_KOKYAKU_YOUTO_KIHON);//最初に表示する顧客用途
		hansokuUserDto.setHaAdminUserFlg(true);									//１会社につき一人の管理ユーザを示すフラグ
		hansokuUserDto.setTenpoGroupNo(this.tenpoGroupNo);						//登録店舗グループNO
		hansokuUserDto.setHaTodoTakeOverKbn( HmConst.TI_TAKE_OVER_KBN_AUTO );
		hansokuUserDto.setHaPassUpdDate(GrDate.getSysTimestamp());//パスワード更新日付
		hansokuUserDto.setHaTodoTakeOverKbn( HmConst.TI_TAKE_OVER_KBN_AUTO );

		//対応可能人数
		String reservationCapacityDefault = this.hmCommonLogic.getStrParam(this.companyCd, page.haUserId, HmConst.HMMA_RESERVATION_CAPACITY_DEFAULT);
		if(reservationCapacityDefault != null && !reservationCapacityDefault.equals("")){
			// 対応可能人数パラメータが存在する場合
			// ※ここで設定しない場合は従来通りなので、何も設定しない
			hansokuUserDto.setReservationCapacity(Integer.parseInt(reservationCapacityDefault));
		}

		//LiveMembers予約可能人数
		String reservationCapacityWebDefault = this.hmCommonLogic.getStrParam(this.companyCd, page.haUserId, HmConst.HMMA_RESERVATION_CAPACITY_WEB_DEFAULT);
		if(reservationCapacityWebDefault != null && !reservationCapacityWebDefault.equals("") && !reservationCapacityWebDefault.equals(HmConst.RESERVATION_CAPACITY_WEB_NONE)){
			// LiveMemvers予約対応可能人数パラメータが存在する場合
			// ※ここで設定しない場合は従来通りなので、何も設定しない
			// なお、LiveMemvers予約対応可能人数設定が「none」指定の場合も設定しない
			hansokuUserDto.setReservationCapacityWeb(Integer.parseInt(reservationCapacityWebDefault));
		}




		hansokuUserDto.setSysInfo(
			page.getTantouEigyouDto().getTaEigyoCd(), GrDate.getSysTimestamp(), page.getTantouEigyouDto().getTaEigyoCd(), GrDate.getSysTimestamp());


		return hansokuUserDto;

	}

	/* Add start n.shinki 年代マスタの設定 */
	/**
	 * 年代マスタテーブルDTOに設定
	 * @param  ページクラス
	 * @return
	 */
	private void insertGeneration(final Hmmn00101Page page){

		GenerationDto generationDto = new GenerationDto();

		//汎用マスタから性別データを取得する
		final List<HanyouMastDto> hanList = this.hanyouMastDao.selectByHanyouCd(HmConst.HCD_SEX_CD);
		Map<String, String> sexNameMap = new HashMap<String, String>();
		for( HanyouMastDto dto : hanList ) {
			sexNameMap.put(dto.getItemCd(),dto.getItemName());
		}

		//年齢幅マップ
		Map<String, Integer> genHabaMap = new HashMap<String, Integer>();
//		genHabaMap.put("1", 15);
//		genHabaMap.put("2", 15);
//		genHabaMap.put("3", 20);
//		genHabaMap.put("4", 30);
//		genHabaMap.put("5", 40);
//		genHabaMap.put("6", 50);
//		genHabaMap.put("7", 60);
//		genHabaMap.put("8", 70);
		genHabaMap.put("1", 15);
		genHabaMap.put("2", 15);
		genHabaMap.put("3", 20);
		genHabaMap.put("4", 30);
		genHabaMap.put("5", 46);
		genHabaMap.put("6", 66);

//		Integer[] genHabaList = {15,15,20,30,46,66};

		//汎用マスタから年代を取得する
		List<HanyouMastDto> generationConsumerKbnList = this.hanyouMastDao.selectByHanyouCd( HmConst.HCD_GENERATION_KBN );

		//会社コード
		generationDto.setCompanyCd(this.companyCd);
		generationDto.setSysInfo(
				page.getTantouEigyouDto().getTaEigyoCd(), GrDate.getSysTimestamp(), page.getTantouEigyouDto().getTaEigyoCd(), GrDate.getSysTimestamp());

		Integer consumerOrder = 0;
		for( HanyouMastDto hanyouMastDto : generationConsumerKbnList ) {

			//年代コード
			generationDto.setGenerationCd(hanyouMastDto.getItemCd());
			//年代名称
			generationDto.setGenName(hanyouMastDto.getItemName());

			//年齢幅
			if ( genHabaMap.get(hanyouMastDto.getItemCd()) != null) {
				generationDto.setGenHaba(genHabaMap.get(hanyouMastDto.getItemCd()));
			} else {
				generationDto.setGenHaba(0);
			}
			//並び順
			generationDto.setDspOrder(hanyouMastDto.getDspOrder());

			//比較演算子(未満:0、以上:1)
			if(hanyouMastDto.getItemCd().equals("1")){
				generationDto.setOperatorKbn("0");
			} else {
				generationDto.setOperatorKbn("1");
			}
			//同期日時
			generationDto.setSyncKeyDate(GrDate.getSysTimestamp());
			//同期区分（同期済:0、要インサート:1、要アップデート:2、同期処理:3）
			generationDto.setSyncKbn("0");

			generationDto.setRegUser(page.getTantouEigyouDto().getTaEigyoCd());
			generationDto.setRegDate(GrDate.getSysTimestamp());
			generationDto.setUpdUser(page.getTantouEigyouDto().getTaEigyoCd());
			generationDto.setTimestamp(GrDate.getSysTimestamp());

			generationDao.insert(generationDto);

			//==============================================
			//年代種別マスタの登録
			//==============================================
//			String[] sexNameList = {"男性","女性"};

//年代マスタをリリースするまで今までの年代種別を登録するので一時的にコメントアウト
//
//			ConsumerKbnDto consumerKbnDto = new ConsumerKbnDto();
//
//			//会社コード
//			consumerKbnDto.setCompanyCd(this.companyCd);
//
//			for (int i=0; i < 2; i++){
//
//				//年代種別番号
//				consumerKbnDto.setConsumerKbnNo(this.consumerKbnDao.getNextvalConsumerKbnNoSeq());
//
//				//年代種別コード
//				// 男性(1) + 年代コード
//				// 女性(2) + 年代コード
//				String strConsumerKbnCd = Integer.toString(i+1) +  generationDto.getGenerationCd().toString();
//				consumerKbnDto.setConsumerKbnCd(strConsumerKbnCd);
//
//				//年代種別名称
//				// 年代の名称 ＋ 半角スペース ＋ 男性（女性）
//				consumerKbnDto.setConsumerKbnName(generationDto.getGenName() + " " + sexNameMap.get(Integer.toString(i+1)));
//
//				//年代コード
//				consumerKbnDto.setGenerationCd(generationDto.getGenerationCd());
//
//				//性別
//				consumerKbnDto.setSex(Integer.toString(i+1));
//
//				//並び順
//				consumerOrder ++;
//				consumerKbnDto.setDspOrder(consumerOrder);
//
//				//同期日時
//				consumerKbnDto.setSyncKeyDate(GrDate.getSysTimestamp());
//				//同期区分（同期済:0、要インサート:1、要アップデート:2、同期処理:3）
//				consumerKbnDto.setSyncKbn("0");
//
//				consumerKbnDto.setRegUser(page.getTantouEigyouDto().getTaEigyoCd());
//				consumerKbnDto.setRegDate(GrDate.getSysTimestamp());
//				consumerKbnDto.setUpdUser(page.getTantouEigyouDto().getTaEigyoCd());
//				consumerKbnDto.setUpdDate(GrDate.getSysTimestamp());
//
//				consumerKbnDao.insert(consumerKbnDto);
//			}
		}
		
		//今までの年代種別を登録
		consumerKbnDao.selectInsConsumerKbnDefault(this.companyCd);
	}
	/* Add end n.shinki 年代マスタの設定 */

}
