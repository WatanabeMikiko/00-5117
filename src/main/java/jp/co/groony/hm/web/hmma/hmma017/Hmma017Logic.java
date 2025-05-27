/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.io.IOException;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailLuceneUtil;
import jp.co.groony.hm.dao.AppFunctionCtrlDao;
import jp.co.groony.hm.dao.BarCodeRelationDao;
import jp.co.groony.hm.dao.CHanyouMastDao;
import jp.co.groony.hm.dao.CParamMastDao;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.KokyakuKanriGroupDao;
import jp.co.groony.hm.dao.KokyakuKanriGroupLinkDao;
import jp.co.groony.hm.dao.KokyakuMemberRankDao;
import jp.co.groony.hm.dao.KokyakuOfficeMappingDao;
import jp.co.groony.hm.dao.KokyakuSKey;
import jp.co.groony.hm.dao.KounyuServiceDao;
import jp.co.groony.hm.dao.KyaImportRirekiDao;
import jp.co.groony.hm.dao.MailGroupDao;
import jp.co.groony.hm.dao.MailMagazineDao;
import jp.co.groony.hm.dao.MemberRankDao;
import jp.co.groony.hm.dao.MgIndividualDao;
import jp.co.groony.hm.dao.MgReaderByformDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.PosSystemManageCompanyDao;
import jp.co.groony.hm.dao.PosSystemManageDao;
import jp.co.groony.hm.dao.ReservationDao;
import jp.co.groony.hm.dao.SalesCourseTicketsDetailsDao;
import jp.co.groony.hm.dao.SalesDao;
import jp.co.groony.hm.dao.SalesDetailsDao;
import jp.co.groony.hm.dao.SalesExpDao;
import jp.co.groony.hm.dao.SalesSKey;
import jp.co.groony.hm.dao.TenpoGroupDao;
import jp.co.groony.hm.dao.TenpoGroupMappingDao;
import jp.co.groony.hm.dao.UserServiceDao;
import jp.co.groony.hm.dto.AppFunctionCtrlDto;
import jp.co.groony.hm.dto.CHanyouMastDto;
import jp.co.groony.hm.dto.CParamMastDto;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuKanriGroupDto;
import jp.co.groony.hm.dto.KokyakuKanriGroupLinkDto;
import jp.co.groony.hm.dto.KokyakuOfficeMappingDto;
import jp.co.groony.hm.dto.KyaImportRirekiDto;
import jp.co.groony.hm.dto.MailGroupDto;
import jp.co.groony.hm.dto.MailMagazineDto;
import jp.co.groony.hm.dto.MemberRankDto;
import jp.co.groony.hm.dto.MgReaderByformDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.PosSystemManageCompanyDto;
import jp.co.groony.hm.dto.PosSystemManageDto;
import jp.co.groony.hm.dto.SalesExpDto;
import jp.co.groony.hm.dto.SalesHistoryDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.hm.logic.KokyakuLogic;
import jp.co.groony.hm.web.hmma.HmmaLogic;
import jp.co.groony.hm.web.hmma.logic.OfficeLogic;
import jp.co.groony.util.GrBase64;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrDes;
import jp.co.groony.util.GrNumeric;
import jp.co.groony.util.GrStr;

/**
 * 顧客管理 スーパークラス
 *
 * @author matuda
 *
 */
public class Hmma017Logic extends HmmaLogic {

	/*----------------------------------------------*/
	/* メンバ変数 */
	/*----------------------------------------------*/
	/**
	 * 顧客マスターDAO
	 */
	public KokyakuDao kokyakuDao;

	/**
	 * 購入アプリサービステーブルDAO
	 */
	public KounyuServiceDao kounyuServiceDao;

	/**
	 * 販売促進ユーザDAO
	 */
	public HansokuUserDao hansokuUserDao;

	/**
	 * メール区分DAO
	 */
	public MailGroupDao mailGroupDao;

	/**
	 * 顧客管理グループDAO
	 */
	public KokyakuKanriGroupDao kokyakuKanriGroupDao;

	/**
	 * メールマガジンDAO
	 */
	public MailMagazineDao mailMagazineDao;

	/**
	 * メルマガ購読顧客DAO
	 */
	public MgReaderByformDao mgReaderByformDao;

	/**
	 * メルマガ購読個別顧客DAO
	 */
	public MgIndividualDao mgIndividualDao;

	/**
	 * ユーザーサービスDAO
	 */
	public UserServiceDao userServiceDao;

	/**
	 * アプリ利用会社DAO
	 */
	public CompanyDao companyDao;

	/**
	 * 売上テーブル拡張DAO
	 */
	public SalesExpDao salesExpDao;

	/**
	 * 売上DAO
	 */
	public SalesDao salesDao;

	/**
	 * 売上明細DAO
	 */
	public SalesDetailsDao salesDetailsDao;

	/**
	 * 顧客管理グループリンクDAO
	 */
	public KokyakuKanriGroupLinkDao kokyakuKanriGroupLinkDao;

	/**
	 * ＰＯＳシステム管理
	 */
	public PosSystemManageDao posSystemManageDao;

	/**
	 * POS管理（会社単位）DAO
	 */
	public PosSystemManageCompanyDao posSystemManageCompanyDao;

	/**
	 * 汎用マスタ
	 */
	public HanyouMastDao hanyouMastDao;

	/**
	 * 顧客インポート履歴DAO
	 */
	public KyaImportRirekiDao kyaImportRirekiDao;

	/**
	 * 販売済コースチケット明細DAO
	 */
	public SalesCourseTicketsDetailsDao salesCourseTicketsDetailsDao;

	/**
	 * 店舗グループマッピングDAO
	 */
	public TenpoGroupMappingDao tenpoGroupMappingDao;

	/**
	 * 有効機能TBL DAO
	 */
	public AppFunctionCtrlDao appFunctionCtrlDao;

	/**
	 * Lucene util
	 */
	public HmMailLuceneUtil hmMailLuceneUtil;

	/**
	 * 顧客共通ロジック
	 */
	public KokyakuLogic kokyakuLogic;

	/**
	 * 商品 DAO
	 */
	public transient GoodsDao goodsDao;

	/**
	 * 店舗 DAO
	 */
	public transient OfficeDao officeDao;

	/**
	 * 汎用コード DAO
	 */
	public transient CHanyouMastDao cHanyouMastDao;

	/**
	 * バーコード連携 DAO
	 */
	public BarCodeRelationDao barCodeRelationDao;

	/**
	 * 顧客所属店舗マッピング DAO
	 */
	public transient KokyakuOfficeMappingDao kokyakuOfficeMappingDao;

	/**
	 * 店舗グループ用Dao
	 */
	public TenpoGroupDao tenpoGroupDao;

	/**
	 * 予約Dao
	 */
	public ReservationDao reservationDao;

	/**
	 * 会員ランクマスタDao
	 */
	public MemberRankDao memberRankDao;

	/**
	 * 会員ランクと顧客の紐付けDao
	 */
	public KokyakuMemberRankDao kokyakuMemberRankDao;

	/*----------------------------------------------*/
	/* ロジック */
	/*----------------------------------------------*/

	/**
	 * 店舗共通ロジック
	 */
	public OfficeLogic officeLogic;

	/*----------------------------------------------*/
	/* メソッド */
	/*----------------------------------------------*/

	/**
	 * 検索キーによる売上情報件数取得
	 *
	 * @param SalesSKey
	 */
	public int getSalesExpCnt(SalesSKey skey) {
		return this.salesExpDao.selCntBySchKey(skey);
	}

	/**
	 * 検索キーによる売上情報取得
	 *
	 * @param SalesSKey
	 */
	public List<SalesExpDto> getSalesExpLis(SalesSKey skey, String sortType, int dispCntFrom, int dispCnt) {
		return this.salesExpDao.selPageBySchKey(skey, sortType, dispCntFrom, dispCnt);
	}

	/**
	 * 会員番号より施術履歴の一覧を取得する
	 *
	 * @param companyCd
	 * @param salKaiinNo
	 * @param sortType
	 * @param offset
	 * @param limit
	 * @return
	 */
	public transient HmCommonLogic hmCommonLogic;

	public List<SalesHistoryDto> getSalesHistoryList(Integer companyCd, String salKaiinNo, String sortType, int offset,
			int limit) {

		// カスタマイズ受付表を作成する場合も同様のメソッドを使う為、「HmCommonLogic」へ実装格上
		return hmCommonLogic.getSalesHistoryList(companyCd, salKaiinNo, sortType, offset, limit, true);

	}

	/**
	 * 顧客登録数取得
	 *
	 * @param companyCd
	 * @return
	 */
	public int getKokyakuCnt(Integer companyCd) {
		return this.kokyakuDao.selectByCompanyCd(companyCd);
	}

	/**
	 * アプリ利用会社情報取得
	 *
	 * @param companyCd
	 * @return
	 */
	public CompanyDto getCompany(Integer companyCd) {
		return this.companyDao.selectById(companyCd);
	}

	/**
	 * 販促ユーザ情報取得(初期表示顧客詳細タブ)
	 *
	 * @param companyCd
	 * @param haUserId
	 * @return
	 */
	public HansokuUserDto getHansokuUser(Integer companyCd, String haUserId) {

		return this.hansokuUserDao.selectById(companyCd, haUserId);
	}

	/**
	 * 用途権限（顧客詳細タブ）
	 */
	public boolean getDspRole(String haUserId, Integer companyCd, String serviceCd) {

		if (null == this.userServiceDao.selectById(haUserId, companyCd, serviceCd)) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * メールマガジンリスト取得
	 *
	 * @param companyCd
	 *            会社コード [必須]
	 * @param kokyakuCd
	 *            顧客コード [任意] 条件解除null
	 * @param tkbnList
	 *            配信先区分 [必須]
	 */
	public List<MailMagazineDto> getMailMagazineLis(Integer companyCd, Integer kokyakuCd, List<String> tkbnList) {

		return this.mailMagazineDao.selectByKokyaku(companyCd, kokyakuCd, tkbnList);

	}

	/**
	 * メルマガ購読顧客登録
	 *
	 * @param mailMagazineItems
	 *            ：メルマガリスト
	 * @param kokyakuCd
	 *            ：新規登録顧客コード
	 * @param haUserId
	 *            ：ログイン者ID
	 */
	public void insMgReaderByform(List<MailMagazineDto> mailMagazineItems, Integer kokyakuCd, String haUserId) {

		for (MailMagazineDto dto : (List<MailMagazineDto>) mailMagazineItems) {
			if (dto.isSelectFlg()) {
				MgReaderByformDto mrbDto = new MgReaderByformDto();
				mrbDto.setMgNo(dto.getMgNo()); // メルマガ番号
				mrbDto.setKokyakuCd(kokyakuCd); // 顧客コード
				mrbDto.setCompanyCd(dto.getCompanyCd()); // 会社コード
				mrbDto.setSysInfo(haUserId, GrDate.getSysTimestamp(), haUserId, GrDate.getSysTimestamp());

				// メルマガ購読顧客登録
				this.mgReaderByformDao.insert(mrbDto);
			}
		}

	}

	/**
	 * 顧客担当リスト取得
	 */
	public List<FormListDto> getTantouLis(Integer companyCd, String roleKbn) {

		// フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		// 販促ユーザ取得
		List<HansokuUserDto> haUserLis = this.hansokuUserDao.selectByCompanyCd(companyCd, roleKbn);
		for (HansokuUserDto haUdto : (List<HansokuUserDto>) haUserLis) {
			TenpoGroupDto tenpoGroupDto = tenpoGroupDao.selectById(haUdto.getTenpoGroupNo());
			if (tenpoGroupDto != null && tenpoGroupDto.getOyaTenpoGroupNo() == null) {
				final FormListDto fldto = new FormListDto(haUdto.getHaUserName(), haUdto.getHaUserId());
				formList.add(fldto);
			}
		}

		return formList;

	}

	/**
	 * 店舗グループを含めて顧客担当リスト取得
	 */
	public List<FormListDto> getAllStaffsList(Integer companyCd, String roleKbn) {

		// フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		// 販促ユーザ取得
		List<HansokuUserDto> haUserLis = this.hansokuUserDao.selectByCompanyCd(companyCd, roleKbn);
		for (HansokuUserDto haUdto : (List<HansokuUserDto>) haUserLis) {
				final FormListDto fldto = new FormListDto(haUdto.getHaUserName(), haUdto.getHaUserId());
				formList.add(fldto);
			}

		return formList;

	}

	/**
	 * 顧客インポート履歴取得
	 *
	 * @param companyCd：会社コード
	 * @return 顧客インポート履歴リスト
	 */
	public List<FormListDto> getKyaImportRirekiList(Integer companyCd) {

		// フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		// 顧客インポート履歴取得
		List<KyaImportRirekiDto> kirlist = this.kyaImportRirekiDao.selectByCompanyCd(companyCd);
		for (KyaImportRirekiDto kirDto : (List<KyaImportRirekiDto>) kirlist) {
			final FormListDto fldto = new FormListDto(kirDto.getKirDspTime(), kirDto.getKirSearchKey());
			formList.add(fldto);
		}

		return formList;
	}

	/**
	 * 複数条件検索（絞込）解除
	 */
	public void newSerchMultiple(final Hmma017Page page) {

		// 絞込検索解除（都道府県コード）
		page.kyaAddCdCond = null;
		// 絞込検索解除（担当営業コード）
		page.kyaTantouCdCond = null;
		// 絞込検索解除（顧客グループコード）
		page.kokyakuGroupCodeCond = null;
		// 絞込検索解除（顧客区分コード）
		page.kyaKbn = null;
	}

	/**
	 * 検索全件数
	 */
	public int cntBySkey(KokyakuSKey skey) {

		return this.kokyakuDao.selCntBySchKey(skey, null);

	}

	/**
	 * 顧客検索一覧取得処理
	 *
	 * @param
	 * @return
	 */
	public List<KokyakuDto> selectBySkey(KokyakuSKey skey, String sortType, int dispCntFrom, int dispCnt) {

		return this.kokyakuDao.selPageBySchKey(skey, sortType, dispCntFrom, dispCnt, null);
	}

	/**
	 * メール区分リスト取得
	 */
	public List<FormListDto> getMailGroupLis(Integer companyCd) {

		// フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		// 販促ユーザ取得
		List<MailGroupDto> MailGrpLis = this.mailGroupDao.selectByCompanyCd(companyCd);
		for (MailGroupDto maGdto : (List<MailGroupDto>) MailGrpLis) {
			final FormListDto fldto = new FormListDto(maGdto.getMailGrpMai(), maGdto.mailGrpCd.toString());
			formList.add(fldto);
		}

		return formList;

	}

	/**
	 * メール存在チェック
	 *
	 * @return
	 */
	public boolean chkKyaMailAddress(final Integer companyCd, final String chkKyaMailAddress) {

		// メールアドレスで検索
		int ret = this.kokyakuDao.selectByKyaMailAddress(companyCd, chkKyaMailAddress).size();

		if (0 == ret) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * 会員番号存在チェック
	 *
	 * @return
	 */
	public boolean chkKyaKaiinNo(final Integer companyCd, final String chkKyaKaiinNo) {

		// 会員番号で検索
		int ret = this.kokyakuDao.selectByKyaKaiinNo(companyCd, chkKyaKaiinNo).size();

		if (0 == ret) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * 顧客項目取得
	 *
	 * @return 新規は項目データ初期化 更新はＤＢデータ取得
	 */
	public KokyakuDto getKokyakuData(final Integer companyCd, final Integer kokyakuCd, final boolean upDateFlg) {

		KokyakuDto kyaDto = new KokyakuDto();
		if (upDateFlg) {
			// 更新画面からの場合顧客データ取得
			kyaDto = this.kokyakuDao.selectById(companyCd, kokyakuCd);
		}
		return kyaDto;
	}

	/**
	 * 最新購入・来店日と最新購入・来店時間を結合する
	 */
	public Timestamp combineKyaLastPurchaseDateTime(final Timestamp kyaLastPurchaseDay,
			final Timestamp kyaLastPurchaseTime) {

		// 配信日と配信時刻を結合する
		Calendar kyaLastPurchaseDateCal = Calendar.getInstance();
		kyaLastPurchaseDateCal.setTime(kyaLastPurchaseDay);
		Calendar kyaLastPurchaseTimeCal = Calendar.getInstance();
		kyaLastPurchaseTimeCal.setTime(kyaLastPurchaseTime);

		Calendar kyaLastPurchaseDateTimeCal = Calendar.getInstance();
		kyaLastPurchaseDateTimeCal.set(kyaLastPurchaseDateCal.get(Calendar.YEAR),
				kyaLastPurchaseDateCal.get(Calendar.MONTH), kyaLastPurchaseDateCal.get(Calendar.DATE),
				kyaLastPurchaseTimeCal.get(Calendar.HOUR_OF_DAY), kyaLastPurchaseTimeCal.get(Calendar.MINUTE), 0);

		Timestamp retTime = new Timestamp(kyaLastPurchaseDateTimeCal.getTimeInMillis());

		return retTime;
	}

	/**
	 * タイムスタンプから日付取得
	 *
	 * @param kyaLastPurchaseDay
	 * @return 日付のみのタイムスタンプ
	 */
	public Timestamp getDay(final Timestamp kyaLastPurchaseDay) {

		// 配信日と配信時刻を結合する
		Calendar kyaLastPurchaseDateCal = Calendar.getInstance();
		kyaLastPurchaseDateCal.setTime(kyaLastPurchaseDay);

		Calendar kyaLastPurchaseTimeCal = Calendar.getInstance();
		kyaLastPurchaseTimeCal.set(kyaLastPurchaseDateCal.get(Calendar.YEAR),
				kyaLastPurchaseDateCal.get(Calendar.MONTH), kyaLastPurchaseDateCal.get(Calendar.DATE), 0, 0, 0);

		Timestamp retTime = new Timestamp(kyaLastPurchaseTimeCal.getTimeInMillis());

		return retTime;

	}

	/**
	 * タイムスタンプから時間
	 *
	 * @param kyaLastPurchaseDay
	 * @return 時間のみのタイムスタンプ
	 */
	public Timestamp getTime(final Timestamp kyaLastPurchaseDay) {

		// 配信日と配信時刻を結合する
		Calendar kyaLastPurchaseDateCal = Calendar.getInstance();
		kyaLastPurchaseDateCal.setTime(kyaLastPurchaseDay);

		Calendar kyaLastPurchaseDayCal = Calendar.getInstance();
		kyaLastPurchaseDayCal.set(0, 0, 0, kyaLastPurchaseDateCal.get(Calendar.HOUR_OF_DAY),
				kyaLastPurchaseDateCal.get(Calendar.MINUTE), 0);

		Timestamp retTime = new Timestamp(kyaLastPurchaseDayCal.getTimeInMillis());

		return retTime;

	}

	/**
	 * メルマガ読者グループリスト取得
	 *
	 * @param companyCd：会社コード
	 * @return メルマガ読者グループリスト
	 */
	public List<FormListDto> getMgNoList(Integer companyCd) {

		// フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		// 顧客グループ取得
		List<MailMagazineDto> mmlist = this.mailMagazineDao.selectByCompanyCd2(companyCd);
		for (MailMagazineDto mmdto : (List<MailMagazineDto>) mmlist) {
			final FormListDto fldto = new FormListDto(mmdto.getMgName(), mmdto.getMgNo().toString());
			formList.add(fldto);
		}

		return formList;

	}

	/**
	 * 顧客グループリスト取得
	 *
	 * @param companyCd：会社コード
	 * @return 顧客グループリスト
	 */
	public List<FormListDto> getKokyakuGroupList(Integer companyCd) {

		// フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		// 顧客グループ取得
		List<KokyakuKanriGroupDto> kkglist = this.kokyakuKanriGroupDao.selectByCompanyCd(companyCd);
		for (KokyakuKanriGroupDto kkgdto : (List<KokyakuKanriGroupDto>) kkglist) {
			final FormListDto fldto = new FormListDto(kkgdto.getKokyakuGroupName(),
					kkgdto.getKokyakuGroupCode().toString());
			formList.add(fldto);
		}

		return formList;

	}

	/**
	 * 顧客グループ取得
	 *
	 * @param companyCd：会社コード
	 * @return 顧客グループマップ
	 */
	public Map<Integer, String> getKokyakuGroupMap(Integer companyCd) {

		// マップ生成
		Map<Integer, String> kokyakuGroupMap = new HashMap<Integer, String>();

		// 顧客グループ取得
		List<KokyakuKanriGroupDto> kkglist = this.kokyakuKanriGroupDao.selectByCompanyCd(companyCd);
		for (KokyakuKanriGroupDto kkgdto : (List<KokyakuKanriGroupDto>) kkglist) {
			kokyakuGroupMap.put(kkgdto.getKokyakuGroupCode(), kkgdto.getKokyakuGroupName());
		}

		return kokyakuGroupMap;
	}

	/**
	 * 顧客管理グループ取得
	 *
	 * @param companyCd：会社コード
	 * @return 顧客グループリスト
	 */
	public List<KokyakuKanriGroupDto> getKokyakuKanriGropupData(final Integer companyCd) {

		List<KokyakuKanriGroupDto> kkgDto = this.kokyakuKanriGroupDao.selectByCompanyCd(companyCd);

		return kkgDto;
	}

	/**
	 * 顧客管理グループ取得（チェック付き）
	 *
	 * @param companyCd：会社コード
	 * @param kokyakuCd：顧客コード
	 * @param kkglDto：顧客詳細ページで取得した所属顧客グループリスト（パラメター受け取れていない場合再取得します。）
	 * @return 顧客管理グループ取得
	 */
	public List<KokyakuKanriGroupDto> getKokyakuKanriGropupData(final Integer companyCd, final Integer kokyakuCd,
			List<KokyakuKanriGroupLinkDto> kkglDto) {
		// 顧客グループ取得
		List<KokyakuKanriGroupDto> kkgDto = this.getKokyakuKanriGropupData(companyCd);
		// 顧客詳細画面から所属している顧客グループリストを受け取れない場合再度取得 10-01-21追加matuda
		if (null == kkglDto)
			kkglDto = this.getKokyakuKanriGropupLinkData(kokyakuCd);
		// 所属している顧客グループはチェックをつける
		for (int i = 0; i < kkglDto.size(); i++) {
			for (int j = 0; j < kkgDto.size(); j++) {
				if (kkglDto.get(i).getKokyakuGroupCode().equals(kkgDto.get(j).getKokyakuGroupCode())) {
					kkgDto.get(j).setChekFlag(true);
					break;
				}
			}
		}

		return kkgDto;
	}

	/**
	 * 顧客管理グループリンク取得（顧客グループ名付き）
	 *
	 * @param companyCd：会社コード
	 * @return 顧客グループリンク（顧客グループ名付き）
	 */
	public List<KokyakuKanriGroupLinkDto> getKokyakuKanriGropupLinkData(final Integer kokyakuCd) {

		return this.kokyakuKanriGroupLinkDao.selectKokyakuGroupNameByKokyakuCd(kokyakuCd);
	}

	/**
	 * 顧客管理グループリンク登録
	 *
	 * @param kkgList
	 *            ：顧客管理グループリスト
	 * @param kokyakuCd
	 *            ：顧客コード
	 * @param haUserId
	 *            ：ログイン者ID
	 */
	public void insertKokyakuKanriGroup(List<KokyakuKanriGroupDto> kkgList, Integer kokyakuCd,
			HansokuUserDto haUserDto) {

		for (int i = 0; i < kkgList.size(); i++) {
			if (kkgList.get(i).isChekFlag()) {
				KokyakuKanriGroupLinkDto kkglDto = new KokyakuKanriGroupLinkDto();
				// 顧客グループコード
				kkglDto.setKokyakuGroupCode(kkgList.get(i).getKokyakuGroupCode());
				// 顧客コード
				kkglDto.setKokyakuCd(kokyakuCd);
				// 登録ユーザ
				kkglDto.setRegUser(haUserDto.getHaUserId());
				// 登録日付
				kkglDto.setRegDate(GrDate.getSysTimestamp());
				// 更新ユーザ
				kkglDto.setUpdUser(haUserDto.getHaUserId());
				// 更新日付
				kkglDto.setTimestamp(GrDate.getSysTimestamp());

				// 顧客管理グループリンク登録
				this.kokyakuKanriGroupLinkDao.insert(kkglDto);
			}
		}
	}

	/**
	 * 顧客管理グループリンク登録（編集用）
	 *
	 * @param kkgList
	 *            ：顧客管理グループリスト
	 * @param kkglList
	 *            ：顧客管理グループリンクリスト
	 * @param kokyakuCd
	 *            ：顧客コード
	 * @param haUserId
	 *            ：ログイン者ID
	 */
	public void insertKokyakuKanriGroup(List<KokyakuKanriGroupDto> kkgList, List<KokyakuKanriGroupLinkDto> kkglList,
			Integer kokyakuCd, HansokuUserDto haUserDto) {

		boolean insflg;
		for (int i = 0; i < kkgList.size(); i++) {
			if (kkgList.get(i).isChekFlag()) {
				insflg = true;
				for (int j = 0; j < kkglList.size(); j++) {
					if (kkgList.get(i).getKokyakuGroupCode().equals(kkglList.get(j).getKokyakuGroupCode())) {
						insflg = false;
						break;
					}
				}
				if (insflg) {
					KokyakuKanriGroupLinkDto kkglDto = new KokyakuKanriGroupLinkDto();
					// 顧客グループコード
					kkglDto.setKokyakuGroupCode(kkgList.get(i).getKokyakuGroupCode());
					// 顧客コード
					kkglDto.setKokyakuCd(kokyakuCd);
					// 登録ユーザ
					kkglDto.setRegUser(haUserDto.getHaUserId());
					// 登録日付
					kkglDto.setRegDate(GrDate.getSysTimestamp());
					// 更新ユーザ
					kkglDto.setUpdUser(haUserDto.getHaUserId());
					// 更新日付
					kkglDto.setTimestamp(GrDate.getSysTimestamp());

					// 顧客管理グループリンク登録
					this.kokyakuKanriGroupLinkDao.insert(kkglDto);
				}
			} else {
				for (int j = 0; j < kkglList.size(); j++) {
					if (kkgList.get(i).getKokyakuGroupCode().equals(kkglList.get(j).getKokyakuGroupCode())) {
						// 顧客管理グループリンク削除
						this.kokyakuKanriGroupLinkDao.delete(kkglList.get(j));
						break;
					}
				}
			}

		}
	}

	/**
	 * 顧客グループコード取得
	 *
	 * @param 顧客管理グループリンク情報
	 * @return 顧客グループコード（配列）
	 */
	public Integer[] getKokyakuGroupCode(List<KokyakuKanriGroupLinkDto> kkglDtoForUpd) {

		Integer[] kokyakuGroupCode = new Integer[kkglDtoForUpd.size()];

		for (int i = 0; i < kkglDtoForUpd.size(); i++) {
			kokyakuGroupCode[i] = kkglDtoForUpd.get(i).getKokyakuGroupCode();
		}

		return kokyakuGroupCode;
	}

	/**
	 * ＰＯＳシステム管理情報取得
	 *
	 * @param companyCd
	 * @return
	 */
	public PosSystemManageDto getPosSystemManage(Integer companyCd) {

		return this.posSystemManageDao.selectById(companyCd);
	}

	/**
	 * POSポイントシステム有効・無効
	 *
	 * @param companyCd
	 * @return
	 */
	public boolean getPointActive(Integer companyCd) {

		return this.posSystemManageDao.selectPointActiveCount(companyCd) > 0 ? true : false;
	}

	/**
	 * POSを契約しているか判別
	 *
	 * @param companyCd
	 * @return
	 */
	public boolean isPosUse(Integer companyCd) {
		Integer intResult = kounyuServiceDao.selectCntByGetPos(companyCd);
		if (intResult > 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 支払額合計取得
	 *
	 * @author kakuta
	 *
	 * @param companyCd
	 *            会社コード
	 * @param kyaKaiinNo
	 *            会員番号
	 * @return
	 */
	public BigDecimal getKyaSalesTotal(Integer companyCd, String kyaKaiinNo) {
		if (!GrStr.isBlank(kyaKaiinNo)) {
			return this.salesDao.selectTotalByCompanyCdSalKaiinNo(companyCd, kyaKaiinNo, isDbVerUnder9());
		} else {
			return null;
		}
	}

	/**
	 * 会員番号による売上件数取得
	 *
	 * @author kakuta
	 *
	 * @param companyCd
	 * @param kyaKaiinNo
	 * @return
	 */
	public int getSalesAllCount(Integer companyCd, String kyaKaiinNo) {

		if (!GrStr.isBlank(kyaKaiinNo)) {
			return this.salesDao.selectCountByCompanyCdSalKaiinNo(companyCd, kyaKaiinNo, isDbVerUnder9());
		} else {
			return 0;
		}
	}

	public boolean chkAuthorityPassword(String inputValue) {
		boolean blnChk = false;

		if (inputValue == null) {
			return blnChk;
		}

		String strValue = this.hmCommonLogic.getStrParam(null, null, "hmma01787.check.password");
		if (inputValue.equals(strValue)) {
			blnChk = true;
		}
		return blnChk;
	}

	/**
	 * 顧客グループ項目の編集が利用可能か
	 *
	 * @param companyCd
	 * @return
	 */
	public boolean isItemAble(Integer companyCd) {
		HanyouMastDto hanyouMastDto = hanyouMastDao.selectById(HmConst.HCD_EC_SERVICE_KEIYAKU, companyCd.toString());
		if (hanyouMastDto != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 顧客グループ項目が登録されている所属顧客グループを取得
	 *
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	public List<KokyakuKanriGroupDto> getKokyakuGrpTub(final Integer companyCd, final Integer kokyakuCd) {

		return kokyakuKanriGroupDao.selectExistsItemByKokyakuCd(companyCd, kokyakuCd);
	}

	/**
	 * コースチケットを利用した売上件数
	 *
	 * @param companyCd
	 * @param salKaiinNo
	 * @return
	 */
	public int getCourseTicketsSalesCnt(Integer companyCd, String salKaiinNo) {

		return this.salesCourseTicketsDetailsDao.selectCourseTicketsSalesCntByCompanyCdSalKaiinNo(companyCd,
				salKaiinNo);
	}

	/**
	 * LiveMembers 登録URLを取得
	 *
	 * @param companyCd
	 *            会社コード [必須]
	 * @param kaiinNo
	 *            会員番号 [必須]
	 * @param tenpoGroupNo
	 *            所属店舗グループ [必須]
	 * @return LiveMembers ログインURL
	 */
	public String getLiveMembersRegisterUrl(final Integer companyCd, final String kaiinNo, final Integer tenpoGroupNo) {

		Integer officeCd;
		try {
			officeCd = this.salesDao.selectOfficeCdBySalKaiinNo(companyCd, kaiinNo, isDbVerUnder9());

			if (officeCd == null) {
				// 所属店舗グループ内の一番小さいオフィスコードを取得
				officeCd = this.tenpoGroupMappingDao.selectOfficeCdByTenpoGroupNo(tenpoGroupNo);
			}
		} catch (Exception e) {
			return null;
		}

		// 携帯用会員登録 URL を生成しメール送信する
		String b64CompanyCd;
		String b64OfficeCd;
		String b64KaiinNo;
		try {
			String key = GrDes.createKey(this.hmCommonLogic.getStrParam(null, null, "des.seed.key.login.password"));

			String lineSeparator = System.getProperty("line.separator");

			// 会社コード 暗号化
			String companyCdStr = companyCd.toString();
			byte[] cryptCompanyCd = GrDes.encrypt(companyCdStr.getBytes(), key);
			b64CompanyCd = GrBase64.encryptBASE64(cryptCompanyCd);
			b64CompanyCd = b64CompanyCd.replace(lineSeparator, "");
			b64CompanyCd = URLEncoder.encode(b64CompanyCd, "utf-8");

			// オフィスコード 暗号化
			String officeCdStr = officeCd.toString();
			byte[] cryptOfficeCd = GrDes.encrypt(officeCdStr.getBytes(), key);
			b64OfficeCd = GrBase64.encryptBASE64(cryptOfficeCd);
			b64OfficeCd = b64OfficeCd.replace(lineSeparator, "");
			b64OfficeCd = URLEncoder.encode(b64OfficeCd, "utf-8");

			// 会員番号 暗号化
			byte[] cryptkaiinNo = GrDes.encrypt(kaiinNo.getBytes(), key);
			b64KaiinNo = GrBase64.encryptBASE64(cryptkaiinNo);
			b64KaiinNo = b64KaiinNo.replace(lineSeparator, "");
			b64KaiinNo = URLEncoder.encode(b64KaiinNo, "utf-8");

		} catch (Exception e) {
			return null;
		}

		String liveMembersRegisterUrl = null;
		try {
			liveMembersRegisterUrl = this.hmProp.rPropStr(HmConst.HM_LOGIN_ROOT_PROPKEY) + "reg2?p1=" + b64CompanyCd
					+ "&p2=" + b64OfficeCd + "&p3=" + b64KaiinNo;
		} catch (IOException e) {
			return null;
		}

		return liveMembersRegisterUrl;
	}

	// /**
	// * LiveMembers ログインURLを取得
	// * @param companyCd 会社コード [必須]
	// * @param kokyakuCd 顧客コード [必須]
	// * @return LiveMembers ログインURL
	// * @throws IOException
	// */
	// public String getLiveMembersLoginUrl( Integer companyCd, Integer
	// kokyakuCd) throws IOException{
	//
	// String liveMembersLoginUrl = null;
	// try {
	// if (companyCd != null && kokyakuCd != null)
	// liveMembersLoginUrl = this.hmProp.rPropStr(HmConst.HM_LOGIN_ROOT_PROPKEY)
	// + "klogin/" + companyCd + "/" + kokyakuCd + "/";
	// } catch(Exception e) {
	// return null;
	// }
	//
	// return liveMembersLoginUrl;
	// }

	/**
	 * 有効機能の取得
	 *
	 * @param companyCd
	 * @return
	 */
	public String[] getAppFunctionCdArray(Integer companyCd) {

		List<AppFunctionCtrlDto> dtoList = appFunctionCtrlDao.selectByCompanyCd(companyCd);
		List<String> list = new ArrayList<String>();

		for (AppFunctionCtrlDto dto : dtoList) {
			list.add(dto.getAppFunctionCd());
		}

		return (String[]) list.toArray(new String[0]);
	}

	// /**
	// * ECサイトの契約有無
	// * @param companyCd
	// * @return
	// */
	// public boolean isEcSiteAble(Integer companyCd) {
	// HanyouMastDto hanyouMastDto =
	// hanyouMastDao.selectById(HmConst.HCD_EC_SERVICE_KEIYAKU,
	// companyCd.toString());
	// if (hanyouMastDto != null) {
	// return true;
	// } else {
	// return false;
	// }
	// }

	/**
	 * 商品情報取得
	 *
	 * @param companyCd
	 * @param goodsId
	 * @return
	 */
	public GoodsDto getGoods(final Integer companyCd, final String goodsId) {

		return this.goodsDao.selectById2(companyCd, goodsId);
	}

	/**
	 * 店舗リスト取得
	 *
	 * @param companyCd 会社コード
	 * @param haUserId 販促ユーザーＩＤ
	 * @param isLimitadDisplayKokyaku1 限定検索設定
	 * @return 店舗リスト
	 */
	public List<FormListDto> getOfficeList(final Integer companyCd, String haUserId, boolean isLimitedDisplayKokyaku1) {

		// フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		// 販促ユーザ取得
		List<OfficeDto> officeDtoList = null;

		//[RINX] 顧客の参照範囲を店舗グループに限定
		if (isLimitedDisplayKokyaku1) {
			officeDtoList = this.officeDao.selectByUserId2(companyCd, haUserId);
		} else {
			officeDtoList = this.officeDao.selectByCoCd(companyCd);
		}

		for (OfficeDto officeDto : (List<OfficeDto>) officeDtoList) {
			if (!GrStr.isBlank(officeDto.getOfNameShort())) {
				final FormListDto fldto = new FormListDto(officeDto.getOfNameShort(),
						officeDto.getOfficeCd().toString());
				formList.add(fldto);
			} else {
				final FormListDto fldto = new FormListDto(officeDto.getOfName(), officeDto.getOfficeCd().toString());
				formList.add(fldto);
			}
		}

		return formList;
	}

	/**
	 * 指定された販促ユーザーの所属店舗グループを取得する
	 * @param companyCd 会社コード
	 * @param haUserId 販促ユーザーＩＤ
	 * @return 店舗グループ情報
	 */
	public TenpoGroupDto getUserTenpoGroup(Integer companyCd, String haUserId) {return this.tenpoGroupDao.selectSyozokuTenpoGroup(companyCd, haUserId);}

	/**
	 * 診療詳細リスト取得
	 *
	 * @param companyCd
	 * @return
	 */
	public List<FormListDto> getMedicalDetailKbnList(final Integer companyCd) {

		// フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		// 診療詳細リスト取得
		String hanyouCd = HmConst.SALES_GROUPING_CD_MEDICAL_DETAIL_KBN;
		List<CHanyouMastDto> cHanyouMastDtoList = this.cHanyouMastDao.selectByHanyouCd(companyCd, hanyouCd);
		for (CHanyouMastDto cHanyouMastDto : (List<CHanyouMastDto>) cHanyouMastDtoList) {
			final FormListDto fldto = new FormListDto(cHanyouMastDto.getItemName(), cHanyouMastDto.getItemCd());
			formList.add(fldto);
		}

		return formList;
	}

	/**
	 * 顧客所属店舗マッピング登録
	 */
	public void insertKokyakuOfficeMapping(List<OfficeDto> kokyakuOfficeItems, Integer kokyakuCd, String kaiinNo, HansokuUserDto hansokuUserDto) {

		List<KokyakuOfficeMappingDto> komList = this.kokyakuOfficeMappingDao
				.selectByKokyakuCd(hansokuUserDto.getCompanyCd(), kokyakuCd);
		boolean insflg;
		for (OfficeDto oDto : kokyakuOfficeItems) {
			if (oDto.isKomFlg()) {
				insflg = true;
				for (KokyakuOfficeMappingDto komDto : komList) {
					if (oDto.getOfficeCd().equals(komDto.getOfficeCd())) {
						insflg = false;
						break;
					}
				}
				if (insflg) {
					KokyakuOfficeMappingDto komDto = new KokyakuOfficeMappingDto();
					// 会社コード
					komDto.setCompanyCd(oDto.getCompanyCd());
					// 店舗コード
					komDto.setOfficeCd(oDto.getOfficeCd());
					// 顧客コード
					komDto.setKokyakuCd(kokyakuCd);
					// 登録ユーザ
					komDto.setRegUser(hansokuUserDto.getHaUserId());
					// 登録日付
					komDto.setRegDate(GrDate.getSysTimestamp());
					// 更新ユーザ
					komDto.setUpdUser(hansokuUserDto.getHaUserId());
					// 更新日付
					komDto.setTimestamp(GrDate.getSysTimestamp());
					// 会員番号
					komDto.setKaiinNo(kaiinNo);

					// 顧客所属店舗マッピング登録
					this.kokyakuOfficeMappingDao.insert(komDto);
				}
			} else {
				// 顧客所属店舗マッピング削除
				this.kokyakuOfficeMappingDao.deleteById(oDto.getCompanyCd(), oDto.getOfficeCd(), kokyakuCd);
			}
		}
	}

	/**
	 * 所属店舗顧客検索フラグ取得
	 *
	 * @author kakuta
	 *
	 * @param companyCd
	 * @return
	 */
	public boolean isKokyakuOfficeSearchFlag(Integer companyCd) {

		PosSystemManageCompanyDto psmcDto = this.posSystemManageCompanyDao.selectById(companyCd);

		if (psmcDto == null)
			return false;

		return psmcDto.isKokyakuOfficeSearchFlag();
	}

	/**
	 *
	 * @author kakuta
	 * @param companyCd
	 * @param kokyakuItems
	 */
	public void setKokyakuOfficeStr(Integer companyCd, List<KokyakuDto> kokyakuItems) {
//		List<Integer> kokyakuCdList = new ArrayList<Integer>();
//		for (KokyakuDto kDto : kokyakuItems) {
//			kokyakuCdList.add(kDto.getKokyakuCd());
//		}
//		if (kokyakuCdList.size() > 0) {
//			List<KokyakuOfficeMappingDto> komList = this.kokyakuOfficeMappingDao.selectOfNameDispByKokyakuCd(companyCd,
//					kokyakuCdList);
//			Integer kokyakuCd = null;
//			String kokyakuOfficeStr = "";
//			for (KokyakuOfficeMappingDto komDto : komList) {
//				if (kokyakuCd == null || !kokyakuCd.equals(komDto.getKokyakuCd())) {
//					if (kokyakuCd != null) {
//						for (KokyakuDto kDto : kokyakuItems) {
//							if (kokyakuCd.equals(kDto.getKokyakuCd())) {
//								kDto.setKokyakuOfficeStr(kokyakuOfficeStr);
//								break;
//							}
//						}
//					}
//					kokyakuCd = komDto.getKokyakuCd();
//					kokyakuOfficeStr = "";
//				}
//				if (kokyakuOfficeStr.length() > 0)
//					kokyakuOfficeStr += "/";
//				kokyakuOfficeStr += komDto.getOfNameDisp();
//			}
//			if (kokyakuCd != null) {
//				for (KokyakuDto kDto : kokyakuItems) {
//					if (kokyakuCd.equals(kDto.getKokyakuCd())) {
//						kDto.setKokyakuOfficeStr(kokyakuOfficeStr);
//						break;
//					}
//				}
//			}
//		}
		this.kokyakuLogic.setKokyakuOfficeStr(companyCd, kokyakuItems);
	}

	/**
	 * パラメータマスタ（会社単位）共通DAO
	 */
	public CParamMastDao cParamMastDao;

	/**
	 * 他店舗顧客検索フラグ取得
	 *
	 * @param companyCd
	 * @return
	 */
	public boolean getOtherOfficeSearchFlag(Integer companyCd) {

		CParamMastDto cpmdto = cParamMastDao.selectById(companyCd, "OtherOfficeSearch");
		if (null != cpmdto && cpmdto.getParamValue().equals("on")) {
			return true;
		}

		return false;
	}

	/**
	 * 会社コードとユーザーIDより所属店舗コードを取得
	 *
	 * @param companyCd
	 * @param haUserId
	 * @return
	 */
	public String getOfficeCd(Integer companyCd, String haUserId) {

		List<OfficeDto> od = officeDao.selectByUserId2(companyCd, haUserId);
		// 所属店舗が1件の場合のみ、そのコードを返す
		if (null != od && od.size() == 1) {
			return od.get(0).getOfficeCd().toString();
		}

		return null;
	}

	/**
	 * 電子カルテの場合に表示するデータ件数を取得
	 *
	 * @param companyCd
	 * @param kaiinNo
	 * @return
	 */
	public Integer getKarteCuount(Integer companyCd, String kaiinNo) {
		return this.reservationDao.countKarteReservation(companyCd, kaiinNo);
	}

	/**
	 * 電子カルテの場合に表示するデータを取得
	 *
	 * @param companyCd
	 * @param kaiinNo
	 * @param sortType
	 * @param offset
	 * @param limit
	 * @return
	 */
	public List<SalesHistoryDto> getKarteHistory(Integer companyCd, String kaiinNo, String sortType, int offset,
			int limit) {

		// 担当文字列のカット数
		int tantouStrCut = this.hmCommonLogic.getIntegerParam(null, null, "hmma01703.sal.huName.cutsize");

		List<Map<String, Object>> list = this.reservationDao.selectKarteReservation(companyCd, kaiinNo, sortType,
				offset, limit);

		List<SalesHistoryDto> outList = new ArrayList<SalesHistoryDto>();

		// 行に色を付けるインデックス
		int colorIndex = 0;

		// 改行フラグ
		boolean isBreak = true;

		for (int index = 0; index < list.size(); index++) {

			int nextIndex = index + 1;

			Map<String, Object> salesDto = list.get(index);

			long nextCode = -1;

			if (nextIndex < list.size()) {
				// 次の予約コード
				nextCode = Long.valueOf(list.get(nextIndex).get("resCode").toString());
			}

			// 今回の予約コード
			long resCode = Long.valueOf(salesDto.get("resCode").toString());

			// 売上ごとの最初の行
			SalesHistoryDto dtoCloneSalesHist = new SalesHistoryDto();
			dtoCloneSalesHist.setCompanyCd(companyCd);
			dtoCloneSalesHist.setSalSalesDate((Timestamp) salesDto.get("accTime"));
			dtoCloneSalesHist.setOfName((String) salesDto.get("ofName"));
			dtoCloneSalesHist.setSalSaleProceeds(GrNumeric.n2z(salesDto.get("sumPrice")).toString());

			// 担当者
			String tantouName = GrStr.n2b(salesDto.get("tantouName"));
			dtoCloneSalesHist.setSalHaUserName(tantouName);
			if (tantouName.codePointCount(0, tantouName.length()) > tantouStrCut) {
				tantouName = GrStr.substring(tantouName, 0, tantouStrCut);
				tantouName = StringUtils.join(new String[] { tantouName, "..." });
			}

			dtoCloneSalesHist.setCutSalHaUserName(tantouName);

			String price = salesDto.get("goodsPrice") == null ? "0" : salesDto.get("goodsPrice").toString();

			// 金額
			dtoCloneSalesHist.setFmtSalPrice(GrNumeric.convNumberFormat(Long.valueOf(price)));

			// 商品名
			dtoCloneSalesHist.setSadGoodsName((String) salesDto.get("goodsName"));

			dtoCloneSalesHist.setServiceIdx(colorIndex);

			if (isBreak) {
				dtoCloneSalesHist.setServiceFirstRow(true);
				dtoCloneSalesHist.setServiceCnt(Integer.valueOf(salesDto.get("resCount").toString()));
			} else {
				dtoCloneSalesHist.setServiceFirstRow(false);
				dtoCloneSalesHist.setServiceCnt(1);
			}

			if (resCode == nextCode) {
				isBreak = false;
			} else {
				isBreak = true;
				colorIndex++;
			}

			outList.add(dtoCloneSalesHist);
		}

		return outList;
	}

	/**
	 * 顧客項目取得
	 *
	 * @return 新規は項目データ初期化 更新はＤＢデータ取得
	 */
	public KokyakuDto getKokyakuDspData(final Integer companyCd, final Integer kokyakuCd) {

		return this.kokyakuDao.selectByIdDsp(companyCd, kokyakuCd);
	}

	/**
	 * 会員ランクリスト
	 *
	 * @param companyCd
	 * @return
	 */
	public List<FormListDto> getMemberRankDtoList(final Integer companyCd) {

		List<MemberRankDto> memberRankDtoList = this.memberRankDao.selectByCompanyCd(companyCd);
		List<FormListDto> formListDtoList = new ArrayList<FormListDto>();

		for (MemberRankDto memberRankDto : memberRankDtoList) {
			formListDtoList.add(new FormListDto(memberRankDto.getMemberRankName(), memberRankDto.getMemberRankCd().toString()));
		}

		return formListDtoList;
	}

	/**
	 * 会員ランクの取得
	 *
	 * @param companyCd
	 * @param memberRankCd
	 * @return
	 */
	public MemberRankDto getMemberRankDto(final Integer companyCd, final Integer memberRankCd) {

		return this.memberRankDao.selectByKey(companyCd, memberRankCd);
	}

	/**
	 * レシート番号を取得する
	 * @param companyCd
	 * @param officeCd
	 * @param termId
	 * @param salesNo
	 * @return
	 */
	public Integer getReceiptNo(Integer companyCd, Integer officeCd, String salTermId, Integer salesNo) {
		Integer receiptNo = this.salesDao.selectReceiptNo(companyCd, officeCd, salTermId, salesNo);
		// 見つかればその値を、見つからない場合(異常時)-1を返す
		return null == receiptNo ? -1 : receiptNo;
	}

	/**
	 * vacuum実行中チェック
	 */
	public void checkVacuum() {
		if (this.hanyouMastDao.selectVacuum()) {
			throw new SRuntimeException("Eapp0062");
		}
	}
}
