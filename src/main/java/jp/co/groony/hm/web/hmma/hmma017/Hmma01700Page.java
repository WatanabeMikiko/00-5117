/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.KokyakuSKey;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuGroupItemDto;
import jp.co.groony.hm.dto.KokyakuGroupItemOptionDto;
import jp.co.groony.hm.dto.KokyakuKanriGroupDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;
import net.arnx.jsonic.JSON;

/**
 * 顧客一覧
 * @author matuda
 *
 */
public class Hmma01700Page extends Hmma017Page{

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 顧客名検索KyaName
	 */
	public final int SEARCH_KYA_NAME = 1;
	/**
	 * 複数条件検索Multiple
	 */
	public final int SEARCH_MULTIPLE = 2;
	/**
	 * 頭文字検索一覧取得処理KashiraMoji
	 */
	public final int SEARCH_KASHIRA_MOJI = 3;
	/**
	 * 基本検索名(全件)
	 */
	public final String SEARCH_NAME_ALL = "全件";
	/**
	 * 基本検索名(顧客名)
	 */
	public final String SEARCH_NAME_NAME = "あいまい";
	/**
	 * 基本検索名(頭文字)
	 */
	public final String SEARCH_NAME_KASHIRA_MOJI = "五十音";
	/**
	 * 当社担当区分（null:区分条件解除）
	 */
	public final String ROLE_KBN = null;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;
	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/
	/**
	 * 検索条件項目（都道府県リスト）
	 */
	@SubapplicationScope
	public List<FormListDto> kyaAddCdCondItems;
	/**
	 * 検索条件項目（担当者リスト）
	 */
	@SubapplicationScope
	public List<FormListDto> kyaTantouCdCondItems;
	/**
	 * 検索条件項目（顧客グループリスト）
	 */
	@SubapplicationScope
	public List<FormListDto> kokyakuGroupCodeCondItems;
	/**
	 * 検索条件項目（読者グループリスト）
	 */
	@SubapplicationScope
	public List<FormListDto> mgNoCondItems;
	/**
	 * 検索条件項目（顧客区分リスト　個人:1　企業:2　）
	 */
	@SubapplicationScope
	public List<FormListDto> kyaKbnItems;
	/**
	 * 検索条件項目（顧客インポート履歴　）
	 */
	@SubapplicationScope
	public List<FormListDto> kirSearchKeyCondItems;
	/**
	 * 検索条件項目（月リスト）
	 */
	@SubapplicationScope
	public List<FormListDto> birthdayMMCondItems;
	/**
	 * 検索条件項目（売上店舗リスト）
	 */
	@SubapplicationScope
	public List<FormListDto> schSalesTantouCdItems;
	/**
	 * 検索条件項目（売上担当者リスト）
	 */
	@SubapplicationScope
	public List<FormListDto> schOfficeCdItems;
	/**
	 * 検索条件項目（診療詳細リスト）
	 */
	@SubapplicationScope
	public List<FormListDto> schMedicalDetailKbnItems;
	/**
	 * 検索条件項目（来店動機グループリスト）
	 */
	@SubapplicationScope
	public List<FormListDto> kyaDoukiGroupCdCondItems;
	/**
	 * 検索条件項目（来店動機リスト）
	 */
	@SubapplicationScope
	public List<FormListDto> kyaDoukiCdCondItems;

	/**
	 * 検索条件項目（商品グループリスト）
	 */
	@SubapplicationScope
	public List<FormListDto> schGoodsGroupItems;

	/**
	 * 検索条件項目（コースチケット有効期限切れリスト）
	 */
	@SubapplicationScope
	public List<FormListDto> schCourseTicketsLimitItems;

	/**
	 * 検索条件項目（コースチケット残枚数リスト）
	 */
	@SubapplicationScope
	public List<FormListDto> schCourseTicketsRemnantCountItems;

	/**
	 * 検索条件項目（チャージチケット有効期限切れリスト）
	 */
	@SubapplicationScope
	public List<FormListDto> schChargeTicketsLimitItems;

	/**
	 * 検索条件項目（会員ランクリスト）
	 */
	@PageScope
	public List<FormListDto> schMemberRankCdItems;

	/**
	 * 職業リスト
	 */
	@PageScope
	public List<FormListDto> schKyaSyokugyoCdItems;
	/**
	 * 業種リスト
	 */
	@PageScope
	public List<FormListDto> schKyaGyosyuCdItems;
	/**
	 * 血液型リスト
	 */
	@PageScope
	public List<FormListDto> schKyaBTypeItems;
	/**
	 * 性別リスト
	 */
	@PageScope
	public List<FormListDto> schKyaSexItems;

	/**
	 * 通知設定として使用する項目のリスト（検索キー）
	 */
	@PageScope
	public List<FormListDto> schNoticeKgiItemCdItems;

	@PageScope
	public int schNoticeKgiItemCdIndex;

	/**
	 * ajaxでの渡される会社コード
	 */
	@PageScope
	public Integer ajaxCompanyCd;

	/**
	 * ajaxでの渡される顧客グループコード
	 */
	@PageScope
	public Integer ajaxKokyakuGroupCode;

	/**
	 * ajaxでの渡される顧客グループ項目コード
	 */
	@PageScope
	public Integer ajaxKgiItemCd;

	/**
	 * 通知検索で選択された項目値
	 */
	@PageScope
	public String kgkiNoticeItemValue;

	/**
	 * 通知検索で選択された項目名
	 */
	@PageScope
	public String kgkiNoticeItemName;
	/**
	 * 所属店舗リスト
	 */
	@SubapplicationScope
	public List<FormListDto> schKokyakuOfficeCdItems;

	/**
	 * 所属店舗名（ラベル表示用）
	 */
	@PageScope
	public String schOfficeName;

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	/**
	 * 顧客一覧のIndex
	 */
	public int kokyakuIndex;
	//		/**
	//		 * 顧客一覧
	//		 */
	//		@SubapplicationScope
	//		public List<KokyakuDto> kokyakuItems;
	/**
	 * 一覧表示項目（削除チェック）
	 */
	@PageScope
	public boolean delflg;
	/**
	 * 顧客名null排除（表示用）
	 */
	@PageScope
	public String kyaNameDsp;
	//		/**
	//		 * 一覧表示項目(顧客名)
	//		 */
	//		@PageScope
	//		public String kyaName;
	/**
	 * 一覧表示項目（住所）
	 */
	@PageScope
	public String kyaCutAddressDsp;

	/**
	 * 一覧表示項目（住所）
	 */
	@PageScope
	public String kyaAddressDsp;

	/**
	 * 一覧表示項目（メールアドレス）
	 */
	@PageScope
	public String kyaCutMailAddressDsp;
	/**
	 * 一覧表示項目（メール区分）
	 */
	@PageScope
	public String makKbnDsp;
	/**
	 * 一覧表示項目(電話番号)
	 */
	@PageScope
	public String kyaTelDsp;
	/**
	 * 一覧表示項目(当社担当名)
	 */
	@PageScope
	public String kyaCutHaUserNameDsp;
	/**
	 * 一覧表示項目(公開会員番号)
	 */
	@PageScope
	public String kyaPublicKaiinNo;
	/**
	 * 一覧表示項目(所属店舗)
	 */
	@PageScope
	public String kokyakuOfficeStr;
	/**
	 * 来店動機
	 */
	@PageScope
	public String kyaDouki;
	/**
	 * 一覧表示項目(来店動機)
	 */
	@PageScope
	public String kyaDoukiDisp;
	/**
	 * 一覧表示項目(累計売上高)
	 */
	@PageScope
	public Integer total;
	/**
	 * 一覧表示項目(累計来店回数)
	 */
	@PageScope
	public Integer kviVisitCount;
	/**
	 * 一覧表示項目(診察券番号)
	 */
	@PageScope
	public String patientRegistrationCardNumber;
	/**
	 * 登録日付
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp regDate;
	/**
	 * 顧客一覧の顧客区分個人フラグ　09-06-22matuda顧客区分による画面遷移制御追加
	 */
	@SubapplicationScope
	public boolean kojinFlg;
	/**
	 * １ページのデータ件数リスト
	 */
	@SubapplicationScope
	public List<FormListDto> pageLimit01700Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit01700Index;

	/**
	 * 顧客グループ名
	 */
	@PageScope
	public String kokyakuGroupName;

	/**
	 * 所属店舗リスト内の店舗が１件の場合は true
	 */
	@PageScope
	public Boolean singleOffice;

	/**
	 * 削除可否
	 */
	@PageScope
	public boolean deletable;

	/**
	 * 全店以外所属フラグ
	 */
	@PageScope
	public Boolean affiliationNotAllOffice;

	/**
	 * 一覧表示項目(会員ランク名)
	 */
	@PageScope
	public String memberRankName;
	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/
	/**
	 * 一覧項目（顧客コード）
	 */
	@SubapplicationScope
	public Integer kokyakuCd;
	/**
	 * LlitBox戻りページ項目維持DTO
	 */
	@SubapplicationScope
	public PageBackUpDto pageBackUpDto;
	/**
	 * 削除カウント
	 */
	@SubapplicationScope
	public Integer delCnt;

	/**
	 * 一覧表示項目(他社レセコン連携 顧客連携キー)
	 */
	@PageScope
	public String rezeptLinkKey;
	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/
	/**
	 * 項目表示フラグ
	 */
	@SubapplicationScope
	public boolean delDispFlg;
	/**
	 * 詳細検索条件設定フラグ
	 */
	@SubapplicationScope
	public boolean syousaiFlg;

	/**
	 * 詳細画面戻りフラグ(true:詳細画面からのリンクの為検索しない。)
	 */
	@PageScope
	public boolean syousaiBackFlg;

	/**
	 * POSを使用しているかどうかフラグ
	 */
	@PageScope
	public boolean doPosUseFlg;

	//		/**
	//		 * ウインドウ制御変数(hidden)
	//		 */
	//		@PageScope
	//		public String windowCtrl;
	/**
	 * サブウインドウの戻り先
	 */
	@SubapplicationScope
	public Class<?> windowRetPage;

	/**
	 * 顧客グループ項目の編集有効
	 */
	@PageScope
	public boolean itemAble;

	/**
	 * 詳細検索の表示
	 */
	@PageScope
	public boolean dropDownDetailsFlg;

	/**
	 * 50音検索の表示
	 */
	@PageScope
	public boolean dropDownS50Flg;

	/**
	 * 売上に関する絞り込み検索の表示
	 */
	@PageScope
	public boolean dropDownSSalesFlg;

	/**
	 * その他絞り込み検索の表示
	 */
	@PageScope
	public boolean dropDownSOtherFlg;

	/**
	 * 顧客グループ検索の表示
	 */
	@PageScope
	public boolean dropDownSGroupFlg;

	/**
	 * 所属店舗顧客検索フラグ
	 */
	@PageScope
	public boolean kokyakuOfficeSearchFlag;

	/**
	 * 顧客情報編集権限フラグ
	 */
	@PageScope
	public boolean doHmma01701999AuthFlg;

	/**
	 * 会員ランク機能フラグ
	 */
	@PageScope
	public boolean customizeMemberRankFlg;

	/*----------------------------------------------*/
	/* ページ遷移操作情報							*/
	/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page01700;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg01700;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum01700;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg01700;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg01700;

	/*----------------------------------------------*/
	/* 選択商品情報項目								*/
	/*----------------------------------------------*/
	/**
	 * 商品ID
	 */
	@PageScope
	public String gdsGoodsId;

	/**
	 * 公開商品コード
	 */
	@PageScope
	public String gdsPublicGoodsCd;

	/**
	 * 商品名
	 */
	@PageScope
	public String gdsGoodsName;

	/**
	 * 商品グループ名称
	 */
	@PageScope
	public String gdsGoodsGroupName;

	/**
	 * 商品金額フラグ
	 */
	@PageScope
	public boolean goodsPriceFlg;

	/**
	 * 商品金額
	 */
	@NumberConverter(pattern="#,##0円")
	@PageScope
	public Integer gddGoodsPrice;

	/**
	 * 金額手動入力フラグ
	 */
	@PageScope
	public boolean gddPriceInputFlg;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public Hmma01700Logic hmma01700Logic;

	/**
	 * 売掛金管理
	 */
//	public Hmma017A0Page hmma017A0Page;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class<?> initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

        //会員ランク
        this.customizeMemberRankFlg = this.isCustomizeMemberRank();
        if (this.customizeMemberRankFlg) {
        	this.schMemberRankCdItems = this.hmma01700Logic.getMemberRankDtoList(this.getHansokuUserDto().getCompanyCd());
        	this.schMemberRankCdItems.add(new FormListDto("会員ランク未設定", HmConst.MEMBER_RANK_UNSET_CODE));
        }

		//			//サブウインドウの戻り先ページを設定
		this.windowRetPage = Hmma01700Page.class;
		//顧客区分初期値(個人)09-06-22削除
		//			if( GrStr.isBlank(this.kyaKbn) )this.kyaKbn = HmConst.KYA_KBN_KOJIN;
		//検索条件の取得
		//１ページのデータ件数リストの設定
		this.pageLimit01700Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
		//都道府県リストを取得
		this.kyaAddCdCondItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_AREA_CD);
		//顧客区分リストを取得
		this.kyaKbnItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_KOKYAKU_KBN);
		//担当者リストの取得
		this.kyaTantouCdCondItems = this.hmma01700Logic.getTantouLis(this.hansokuUserDto.getCompanyCd(), this.ROLE_KBN);
		//顧客グループリストの取得
		this.kokyakuGroupCodeCondItems =
			this.hmma01700Logic.getKokyakuGroupList(this.hansokuUserDto.getCompanyCd());
		//顧客インポート履歴リストの取得
		this.kirSearchKeyCondItems = this.hmma01700Logic.getKyaImportRirekiList(this.hansokuUserDto.getCompanyCd());
		// 月リスト取得
    	this.birthdayMMCondItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_MONTH_CD);
    	// 売上担当者リストの取得
		this.schSalesTantouCdItems = this.hmma01700Logic.getTantouLis(this.hansokuUserDto.getCompanyCd(), this.ROLE_KBN);
		// 診療詳細リストの取得
		this.schMedicalDetailKbnItems = this.hmma01700Logic.getMedicalDetailKbnList(this.hansokuUserDto.getCompanyCd());
		//職業リストを取得
		this.schKyaSyokugyoCdItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_JOB_CD);
		//業種リストを取得
		this.schKyaGyosyuCdItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_GYOUSYU_CD);
//		//血液型リストの設定
//		this.schKyaBTypeItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_BTYPE_CD);
		//性別リストの設定
		this.schKyaSexItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_SEX_CD);
		this.schKyaSexItems.add(new FormListDto("未登録", "0"));

		List<FormListDto> officeList = this.hmma01700Logic.getOfficeList(this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserId(), this.isLimitedDisplayKokyaku1());
		// 売上店舗リストの取得
		this.schOfficeCdItems = new ArrayList<FormListDto>(officeList);
		// 所属店舗リストの取得
		this.schKokyakuOfficeCdItems = new ArrayList<FormListDto>(officeList);
		// 店舗リストに含まれている店舗が１件かどうかを確認
		this.singleOffice = (officeList.size() == 1);
		// 店舗リストに含まれている店舗が１件の場合、店舗名のラベルと店舗コードを取得
		if (this.singleOffice) this.schOfficeName = officeList.get(0).getLabel();

		// ログインユーザーの所属店舗グループが単独かどうかを確認
		TenpoGroupDto dto = this.hmma01700Logic.getUserTenpoGroup(this.hansokuUserDto.getCompanyCd(), this.hansokuUserDto.getHaUserId());
		this.affiliationNotAllOffice = (dto != null && !"0".equals(dto.getTenpoGroupKbn()));

		//来店動機選択
		if (this.kyaDoukiCdCondKbn == null) {
			this.kyaDoukiCdCondKbn = "2";
		}

		// 来店動機グループリストの取得
		kyaDoukiGroupCdCondItems = this.hmma01700Logic.getRaitenDokiGroupList(this.hansokuUserDto.getCompanyCd());

		// 来店動機リストの取得
		this.kyaDoukiCdCondItems = this.hmCommonLogic.getFormList(this.hansokuUserDto.getCompanyCd(), HmConst.HCD_RAITEN_CD);

		//商品選択
		if (this.schGoodsKbn == null) {
			this.schGoodsKbn = "2";
		}

		//商品グループの取得
		this.schGoodsGroupItems = this.hmma01700Logic.getGoodsGroupList(this.hansokuUserDto.getCompanyCd());

		// コースチケット複数検索の初期状態を有効
		this.schCourseTicketsMultiFlg = true;

		// コースチケット有効期限切れリストの取得
		this.schCourseTicketsLimitItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_TICKETS_LIMIT_MONTH);

		// コースチケット残枚数リストの取得
		this.schCourseTicketsRemnantCountItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_TICKETS_REMNANT_COUNT);

		// チャージチケット複数検索の初期状態を有効
		this.schChargeTicketsMultiFlg = true;

		// チャージチケット有効期限切れリストの取得
		this.schChargeTicketsLimitItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_TICKETS_LIMIT_MONTH);

		//読者グループ（検索用）取得
		this.mgNoCondItems = this.hmma01700Logic.getMgNoList(this.hansokuUserDto.getCompanyCd());

		//システム利用会社TBL 検索キー初期化
		if( null == this.skey)this.skey = new KokyakuSKey();

		//初期検索
		if(GrStr.isBlank(this.sortType01700)){
			//詳細検索条件を隠す
			this.searchOpendFlg = true;
			//デフォルトソート登録日付の昇順
			this.sortType01700 = HmConst.SORT_REGDATE_ASC;
			//基本検索項目(全件)
			this.kihonSerchName = this.SEARCH_NAME_ALL;
			//複数条件による検索ボタン処理
			//this.doSerchByMultiple();
			this.pageLimit01700 = "10";
		}else{
			//顧客更新の場合のみ初期検索
			if (this.previousViewId.indexOf("hmma01703") >= 0 || this.previousViewId.indexOf("hmma01705") >= 0 ||
					this.previousViewId.indexOf("hmma01704") >= 0 || this.previousViewId.indexOf("hmma01706") >= 0) {
				if(!this.syousaiBackFlg)this.sortSearchType(false);
			}
		}

		//顧客登録数チェック
		CompanyDto coDto = this.hmma01700Logic.getCompany(this.hansokuUserDto.getCompanyCd());

		//2010/09/06 ikemoto 顧客数の最小単位をパラメータから取得するのをやめて汎用マスタの値を見るように変更
		//顧客管理レコード数取得
		//Integer kokyakuRecCnt = hmCommonLogic.getIntegerParam( null, null, "add.kokyaku.record.cnt" );
		/*
			if( null != coDto.getCoKokyakuRecordCnt() &&
					coDto.getCoKokyakuRecordCnt() * kokyakuRecCnt
					> this.hmma01700Logic.getKokyakuCnt(this.hansokuUserDto.getCompanyCd())){
		 */
		Integer kokyakuRecCnt = new Integer(hmCommonLogic.getItemName(HmConst.HCD_KOKYAKU_RECORD_CNT, String.valueOf(coDto.getCoKokyakuRecordCnt())));
		if( kokyakuRecCnt >= this.hmma01700Logic.getKokyakuCnt(this.hansokuUserDto.getCompanyCd())){
			//顧客登録許可
			this.kokyakuTuikaFlg = true;
		}else{
			//顧客登録数が契約顧客管理数以上の為、顧客登録不可
			this.kokyakuTuikaFlg = false;
		}

		//削除再描画の為削除メッセージ作成
		if( null != this.delCnt ){
			List<Object> olist = new ArrayList<Object>();
			olist.add(this.delCnt);
			FacesMessageUtil.addInfoMessage("Iapp0001", olist.toArray());
			this.delCnt = null;
		}

		// POSを契約しているかどうか
		this.doPosUseFlg = this.hmma01700Logic.isPosUse(this.hansokuUserDto.getCompanyCd());

		//削除項目規制未使用(いずれ使うかも知れないので)
		this.delDispFlg = true;

		//顧客グループ検索項目の取得
		if (schKokyakuKanriGroupDtoItems == null) {
            schKokyakuKanriGroupDtoItems = hmma01700Logic.getSearchAbleKokyakuKanriGroupDtoList(hansokuUserDto.getCompanyCd());
            //最初の顧客グループ検索項目
            if (schKokyakuKanriGroupDtoItems != null && schKokyakuKanriGroupDtoItems.size() > 0) {

            	if (schKokyakuGroupCode == null) {
            		schKokyakuGroupCode = schKokyakuKanriGroupDtoItems.get(0).getKokyakuGroupCode();
            	}
                schKokyakuGroupItemDtoItems = hmma01700Logic.getSearchKokyakuGroupItemDtoList(hansokuUserDto.getCompanyCd(), schKokyakuGroupCode);
            }
		}

		if (schKokyakuGroupCode != null) {
            //通知設定として登録している項目を取得
            schNoticeKgiItemCdItems = hmma01700Logic.getNoticeKokyakuGroupItemDtoList(hansokuUserDto.getCompanyCd(), schKokyakuGroupCode);
            if (schNoticeKgiItemCdItems != null && schNoticeKgiItemCdItems.size() > 0) {
            	schKgiNoticeFlg = true;
            } else {
            	schKgiNoticeFlg = false;
            }
		}

		//顧客グループ項目の編集権限（とりあえずはFEJのみで利用可、最終的には全ての会社で使う
		itemAble = this.hmma01700Logic.isItemAble(this.hansokuUserDto.getCompanyCd());

        ajaxCompanyCd = hansokuUserDto.getCompanyCd();

        // 選択商品情報取得
        this.getGoodsInfo();

        //顧客の一括操作、インポート、エクスポート機能の表示切替フラグ
        this.customersDataImportEnableFlg = this.isCustomersDataImportEnable();

        //所属店舗検索フラグ取得
        this.kokyakuOfficeSearchFlag = this.hmma01700Logic.isKokyakuOfficeSearchFlag(this.getHansokuUserDto().getCompanyCd());

        // 所属店舗検索が有効 かつ 顧客管理以外から入ってきたときに所属店舗コードを取得
        if(this.kokyakuOfficeSearchFlag && this.previousViewId.indexOf("hmma017") < 0){
			// 全店所属の場合は「所属店舗」の選択肢（初期表示）を「選択してください」にしましょう
			Integer allTenpoGroup = tenpoGroupDao.getAllTenpoGroupNo(this.getHansokuUserDto().getCompanyCd());
			Integer belTenpoGroup = this.getHansokuUserDto().getTenpoGroupNo();
			if (!allTenpoGroup.equals(belTenpoGroup)) {
				this.schKokyakuOfficeCd = this.hmma01700Logic.getOfficeCd(
						this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId());
			}
        }


		//2ページ以降の顧客一覧が表示されないのを修正
		if(this.previousViewId.indexOf("hmma01700") >= 0){
			//検索一覧取得
			this.serch(false);
		}else{
			//詳細画面・編集画面以外から戻ってきた場合、「他店舗の顧客を一覧」ボタンを非表示
			if(this.kokyakuItems == null){
				this.otherOfficeSearchFlag = false;
			}
		}

        //他社レセコン連携の有無
        this.outsideRezeptCd = this.getOutsideRezeptCd();
        if (!GrStr.isBlank(this.outsideRezeptCd)) {
        	this.outsideRezeptLinkFlg = true;
        }

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		//レイアウト情報設定
		this.setInfoForLayout();

		//権限設定
		this.setAuthority();

		this.doHmma01701999AuthFlg = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_KOKYAKU, HmConst.FUNC_CD_KOKYAKU_EDIT);

		//保存パラメータの読込み()
		this.loadParameter();

		return null;
	}


	/**
	 * 詳細条件画面遷移
	 * @return
	 */
	public Class<?> doSyousai() {

		return Hmma01740IfPage.class;
	}

	/**
	 * 権限設定
	 */
	/*
		public void setAuthority(){

			this.doHmma01701999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma01701-999");
			this.doHmma01702999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma01702-999");
			this.doOnceDelete999AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doOnceDelete-999");
			this.goHmma01763Flg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "goHmma01763-999");
			this.goHmma01764Flg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "goHmma01764-999");
			this.goHmma01780AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "goHmma01780-999");
			this.doHmma01707AuthFlg = this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, "doHmma01707-999");
		}
	 */
	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page01700 == null ? 0 : this.page01700;
		this.clkPrevFlg = this.clkPrevFlg01700 == null ? false : this.clkPrevFlg01700;
		this.clkNextFlg = this.clkNextFlg01700 == null ? false : this.clkNextFlg01700;
		this.clkLastFlg = this.clkLastFlg01700 == null ? false : this.clkLastFlg01700;
		this.lastPageNum = this.lastPageNum01700 == null ? 0 : this.lastPageNum01700;

		this.page01700 = null;
		this.clkPrevFlg01700 = null;
		this.clkNextFlg01700 = null;
		this.clkLastFlg01700 = null;
		this.lastPageNum01700 = null;
	}

	/**
	 * 検索結果をクリア
	 */
	private void clearResult() {

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		this.allDataCnt = 0;

		this.kokyakuItems = null;

		// ページ遷移情報を設定
		this.setPageMoveInfo(true);

		//ページ維持項目セット
		this.pageBackUp();
	}

	/**
	 * 売上に関する絞込みの入力チェック
	 */
	private void validateSalesCondition() {

		//売上期間の入力
		if (this.schSalesTermSta == null && this.schSalesTermEnd != null) {
			clearResult();
			throw new SRuntimeException("Wapp117d");
		}
		if (this.schSalesTermSta != null && this.schSalesTermEnd == null) {
			clearResult();
			throw new SRuntimeException("Wapp117e");
		}

		//売上期間が入力され、売上店舗が未入力
		if (this.schSalesTermSta != null && this.schSalesTermEnd != null && this.schOfficeCd == null) {
			clearResult();
			throw new SRuntimeException("Wapp117f");
		}

		// 売上期間が3ヶ月を超える → 制限月数をパラメータ化する
		int limit_month = getLimitMonth();
		if (this.schSalesTermSta != null && this.schSalesTermEnd != null) {
			Timestamp salesTermSta = GrDate.strToTimestamp(this.schSalesTermSta, "yyyy/MM/dd");
			Timestamp salesTermEnd = GrDate.strToTimestamp(this.schSalesTermEnd, "yyyy/MM/dd");
			if (salesTermSta != null && salesTermEnd != null) {
				salesTermSta = GrDate.addMonthTs(salesTermSta, limit_month);
				if (GrDate.checkTime(salesTermEnd, salesTermSta)) {
					clearResult();
					throw new SRuntimeException("Wapp117g");
				}
			}
		}
	}

	/**
	 * 複数条件による検索ボタン処理
	 */
	public Class<?> doSerchByMultiple() {
		/*
		if( this.newVisiterFlg == true ) {
			if( GrStr.isBlank( this.schSalesTermSta ) == true || GrStr.isBlank( this.schSalesTermEnd ) == true ) {
				throw new SRuntimeException("Wapp1179");
			}
		}
		*/

		//売上に関する絞込みの入力チェック
		validateSalesCondition();

		//検索タイプセット
		this.searchType = this.SEARCH_MULTIPLE;

		//2010/12/15 ikemoto 頭文字検索を検索条件に変更。ボタンを押すとsubmitではなく検索条件として追加されるようにした
		//基本検索項目
		if (!GrStr.isBlank(this.kashiraMoji)) {
			this.kihonSerchName = this.SEARCH_NAME_KASHIRA_MOJI + "「" + this.kashiraMoji.substring(1,2) + "」";
		}

		//他店舗顧客検索：非対象
		this.otherOfficeSearchFlag = false;
		//他店舗顧客検索フラグ取得
        boolean isAllOfficeSearchFlg = this.hmma01700Logic.getOtherOfficeSearchFlag(this.hansokuUserDto.getCompanyCd());
        if (isAllOfficeSearchFlg && this.schKokyakuOfficeCd != null) {
        	//他店舗顧客検索：対象
        	this.otherOfficeSearchFlag = true;
        }

		// データ検索
		this.kokyakuSerchByMultiple( true );

		return null;
	}

	/**
	 * 複数条件による検索ボタン処理(他店舗全て)
	 */
	public Class<?> doSerchByOtherOffice() {
		/*
		if( this.newVisiterFlg == true ) {
			if( GrStr.isBlank( this.schSalesTermSta ) == true || GrStr.isBlank( this.schSalesTermEnd ) == true ) {
				throw new SRuntimeException("Wapp1179");
			}
		}
		*/

		//売上に関する絞込みの入力チェック
		validateSalesCondition();

		//検索タイプセット
		this.searchType = this.SEARCH_MULTIPLE;

		//2010/12/15 ikemoto 頭文字検索を検索条件に変更。ボタンを押すとsubmitではなく検索条件として追加されるようにした
		//基本検索項目
		if (!GrStr.isBlank(this.kashiraMoji)) {
			this.kihonSerchName = this.SEARCH_NAME_KASHIRA_MOJI + "「" + this.kashiraMoji.substring(1,2) + "」";
		}

		//所属店舗コード：縛りをなくす
		this.schKokyakuOfficeCd = null;
		//他店舗顧客検索：対象
		this.otherOfficeSearchFlag = false;

		// データ検索
		this.kokyakuSerchByMultiple( true );

		return null;
	}

	/**
	 * 検索キーセット(複数検索条件検索)
	 * @return
	 */
	private void kokyakuSerchByMultiple( final boolean initPageFlg ){

		if( !this.SEARCH_NAME_NAME.equals(this.kihonSerchName) ){
			//顧客名検索実行無く絞込した場合、顧客名検索解除
			//this.kyaNameCond = null;
			//this.kyaMailAddressCond = null;
			//this.kyaAddressCond = null;
			//詳細検索条件解除
			this.skey = new KokyakuSKey();

		}else{
			//顧客名nullの場合に全件検索
			if(GrStr.isBlank(this.kyaNameCond)
					&& GrStr.isBlank(this.kyaMailAddressCond)
					&& GrStr.isBlank(this.kyaAddressCond)
					&& GrStr.isBlank(this.schKyaKaiinNo)
					&& this.schKyaBirthday == null
					&& GrStr.isBlank(this.schKyaTel1)
					&& GrStr.isBlank(this.schKyaFax1)
					&& this.schKyaLastPurchaseDateFrom == null
					&& this.schKyaLastPurchaseDateTo == null
					&& GrStr.isBlank(this.schKyaSyokugyoCd)
					&& GrStr.isBlank(this.schKyaGyosyuCd)
					&& GrStr.isBlank(this.schKyaPostNo1)
					&& GrStr.isBlank(this.schKyaBType)
					&& !this.unKnownMailAdd
					&& !this.newVisiterFlg ){
				this.kihonSerchName = this.SEARCH_NAME_ALL;
			}
		}

		//検索一覧取得
		this.serch(initPageFlg);
	}

	/**
	 * 検索一覧取得処理
	 * @param initPageFlg
	 */
	private void serch( final boolean initPageFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		//売上に関する絞込み(disabledにしても値が入ってくるので無効にする)
		//売上店舗が未入力
		if (this.schOfficeCd == null) {
			//最終来店日
			this.schKyaLastPurchaseDateFrom = null;
			this.schKyaLastPurchaseDateTo = null;
		}
		//売上期間が未入力
		if (this.schSalesTermSta == null || this.schSalesTermEnd == null) {
			//売上担当者
			this.schSalesTantouCd = null;
			//新規客
			this.newVisiterFlg = false;
			//合計金額
			this.schSalesTotalSta = null;
			this.schSalesTotalEnd = null;
			//診療詳細
			this.schMedicalDetailKbn = null;
			//商品
			this.schGoodsGroup = null;
			this.schGoodsId = null;
		}

		//住所カットサイズの取得
		Integer addCutSize = this.hmCommonLogic.getIntegerParam(this.hansokuUserDto.getCompanyCd(), null, "hmma01700.add.cutsize");
		//メールアドレスカットサイズの取得
		Integer mailCutSize = this.hmCommonLogic.getIntegerParam(this.hansokuUserDto.getCompanyCd(), null, "hmma01700.mail.cutsize");
		//当社担当者名カットサイズの取得
		Integer huNameCutSize = this.hmCommonLogic.getIntegerParam(this.hansokuUserDto.getCompanyCd(), null, "hmma01700.huName.cutsize");


		//顧客TBL 検索キー
		//ログイン者会社コードセット
		this.skey.setSchCompanyCd(this.hansokuUserDto.getCompanyCd());
		//顧客区分セット
		this.skey.setSchKyaKbn(this.kyaKbn);
		//住所表示文字数
		this.skey.setCutAddressSize(addCutSize.intValue());
		//メールアドレス表示文字数
		this.skey.setCutMeilSize(mailCutSize.intValue());
		//当社担当者名表示文字文字数
		this.skey.setCutHuNameSize(huNameCutSize.intValue());
		//顧客名セット
		String kyaName = this.kyaNameCond;
		if (kyaName != null) {
    		kyaName = kyaName.toLowerCase();
    		kyaName = kyaName.replace("　", "");
    		kyaName = kyaName.replace(" ", "");
    		kyaName = GrStr.AlphabetZenkakuToHankaku(kyaName);
		}
		this.skey.setSchKyaName(kyaName);
		//メールアドレスセット
		this.skey.setSchKyaMailAddress(this.kyaMailAddressCond);
		//住所セット
		this.skey.setSchKyaAddress(this.kyaAddressCond);
		//頭文字セット
		this.skey.setSchKyaKashira(this.kashiraMoji);
		//絞込条件（都道府県コード）セット
		this.skey.setSchKyaAddCd(this.kyaAddCdCond);
		//絞込条件（担当者コード）セット
		this.skey.setSchKyaTantouCd(this.kyaTantouCdCond);
		//絞込条件（顧客グループコード）セット
		// this.skey.setSchKyaGrpCd(this.kokyakuGroupCodeCond);
		// 2018/5/29 複数化対応
		this.skey.setSchKyaGrpCd(null);
		if(this.kokyakuGroupCodeCond == null || this.kokyakuGroupCodeCond.length == 0){
			// 選択指定無しの場合、配列自体をnullとして全体検索とする
			this.skey.setSchKyaGrpCdMultiple(null);
		} else {
			this.skey.setSchKyaGrpCdMultiple(this.kokyakuGroupCodeCond);
		}
		//絞込条件（顧客インポート履歴コード）セット
		this.skey.setSchKirSearchKey(this.kirSearchKeyCond);
		//絞込条件（誕生月）セット
		this.skey.setSchBirthdayMM(this.birthdayMMCond);
		//絞込条件（読者コード）セット
		this.skey.setMgNoSearchKey(this.mgNoCond);
		//絞込条件（売上担当者コード）セット
		this.skey.setSchSalesTantouCd(this.schSalesTantouCd);
		//絞込条件（売上店舗コード）セット
		this.skey.setSchOfficeCd(this.schOfficeCd);
		//絞込条件（診療詳細区分）セット
		if (isCustomizeKeizOrJyusei()) {
			this.skey.setSchMedicalDetailKbn(this.schMedicalDetailKbn);
		} else {
			this.skey.setSchMedicalDetailKbn(null);
		}

		//来店動機グループ
		if ("1".equals(this.kyaDoukiCdCondKbn)) {
			this.skey.setSchKyaDoukiGroup(this.kyaDoukiGroupCdCond);
			this.skey.setSchKyaDouki(null);
		//来店動機
		} else {
			this.skey.setSchKyaDoukiGroup(null);
			this.skey.setSchKyaDouki(this.kyaDoukiCdCond);
		}

		this.skey.setSchKyaKaiinNo(this.schKyaKaiinNo);

		String kyaTel = this.schKyaTel1;
		if (kyaTel != null) {
    		kyaTel = kyaTel.replaceAll("-", "");
		}
		this.skey.setSchKyaTel1(kyaTel);

		this.skey.setSchKyaBirthday(this.schKyaBirthday);
		this.skey.setSchKyaLastPurchaseDateFrom(this.schKyaLastPurchaseDateFrom);
		this.skey.setSchKyaLastPurchaseDateTo(schKyaLastPurchaseDateTo);

		String kyaFax = this.schKyaFax1;
		if (kyaFax != null) {
    		kyaFax = kyaFax.replaceAll("-", "");
		}
		this.skey.setSchKyaFax1(kyaFax);

		this.skey.setSchKyaSyokugyoCd(this.schKyaSyokugyoCd);
		this.skey.setSchKyaGyosyuCd(this.schKyaGyosyuCd);
		this.skey.setSchKyaPostNo1(this.schKyaPostNo1);
		this.skey.setSchKyaPostNo2(this.schKyaPostNo2);
//		this.skey.setSchKyaBType(this.schKyaBType);
		this.skey.setSchKyaSex(this.schKyaSex);
		this.skey.setUnKnownMailAdd(this.unKnownMailAdd);
		this.skey.setNewVisiterFlg(this.newVisiterFlg);
		this.skey.setSchSalesTermSta(this.schSalesTermSta);
		this.skey.setSchSalesTermEnd(this.schSalesTermEnd);
		this.skey.setSchSalesTotalSta(this.schSalesTotalSta);
		this.skey.setSchSalesTotalEnd(this.schSalesTotalEnd);

		//商品グループ
		if ("1".equals(this.schGoodsKbn)) {
			this.skey.setSchGoodsGroupId(this.schGoodsGroup);
			this.skey.setSchGoodsId(null);
		//商品
		} else {
			this.skey.setSchGoodsGroupId(null);
			this.skey.setSchGoodsId(this.schGoodsId);
		}

		//絞込条件（所属店舗コード）セット
		if (this.schKokyakuOfficeCd != null) {
			this.skey.setSchKokyakuOfficeCd(Integer.valueOf(this.schKokyakuOfficeCd));
		} else {
			this.skey.setSchKokyakuOfficeCd(null);
		}

		// コースチケット検索
		if( GrStr.isBlank(this.schCourseTicketsLimit) && GrStr.isBlank(this.schCourseTicketsRemnantCount) ) {
			this.skey.setSchCourseTicketsFlg(false);
		} else {
			this.skey.setSchCourseTicketsFlg(true);
		}
		this.skey.setSchCourseTicketsMultiFlg(this.schCourseTicketsMultiFlg);
		if( !GrStr.isBlank( this.schCourseTicketsLimit ) ) {
			this.skey.setSchCourseTicketsLimit(Integer.valueOf(this.schCourseTicketsLimit) );
		} else {
			this.skey.setSchCourseTicketsLimit(null);
		}
		if( !GrStr.isBlank( this.schCourseTicketsRemnantCount ) ) {
			this.skey.setSchCourseTicketsRemnantCount(Integer.valueOf(this.schCourseTicketsRemnantCount) );
		} else {
			this.skey.setSchCourseTicketsRemnantCount(null);
		}

		// チャージチケット検索
		if( GrStr.isBlank( this.schChargeTicketsLimit ) ) {
			this.skey.setSchChargeTicketsFlg(false);
		} else {
			this.skey.setSchChargeTicketsFlg(true);
		}
		this.skey.setSchChargeTicketsMultiFlg(this.schChargeTicketsMultiFlg);
		if(!GrStr.isBlank( this.schChargeTicketsLimit ) ) {
			this.skey.setSchChargeTicketsLimit( Integer.valueOf(this.schChargeTicketsLimit) );
		} else {
			this.skey.setSchChargeTicketsLimit(null);
		}

		// 限定検索設定
		// Ｃパラメータで限定検索設定されており、かつ単独店舗ユーザーの場合に限定検索を行う
		this.skey.setLimitedDisplayKokyaku1(this.isLimitedDisplayKokyaku1() && this.affiliationNotAllOffice);

		// ログイン者のユーザーＩＤ
		this.skey.setHansokuUserId(this.hansokuUserDto.getHaUserId());

		//会員ランク
		if (this.customizeMemberRankFlg) {
			this.skey.setMemberRankEnableFlg(true);

			this.skey.setMemberRankCd(null);
			this.skey.setMemberRankUnsetFlg(false);
			this.skey.setMemberRankNoticeFlg(false);
			this.skey.setMemberRankLimitOverDay(null);

			//会員ランク名
			if (this.schMemberRankCd != null) {
				//会員ランク未設定
				if (HmConst.MEMBER_RANK_UNSET_CODE.equals(this.schMemberRankCd.toString())) {

					this.skey.setMemberRankCd(null);
					this.skey.setMemberRankUnsetFlg(true);
				} else {
					this.skey.setMemberRankCd(this.schMemberRankCd);
					this.skey.setMemberRankUnsetFlg(false);
				}
			}

			//会員ランク 期限切れ間近
			if (this.schMemberRankLimitFlg) {

				//会員ランクごとに設定した日付で絞込み
				if ("1".equals(this.schMemberRankLimitNoticeKbn)) {

					this.skey.setMemberRankNoticeFlg(true);
					this.skey.setMemberRankLimitOverDay(null);

				//日後に期限切れ
				} else if ("2".equals(this.schMemberRankLimitNoticeKbn)) {

					if (this.schMemberRankLimitOverDay == null) {
						throw new SRuntimeException("Eapp117v");
					}

					this.skey.setMemberRankNoticeFlg(false);
					this.skey.setMemberRankLimitOverDay(this.schMemberRankLimitOverDay);
				}
			}

		} else {
			this.skey.setMemberRankEnableFlg(false);
		}

		if(this.isCustomizePatientRegistrationCard()) {
			this.skey.setPatientRegistrationCardNumber(this.schPatientRegistrationCardNumber);
		}

		// 全件数取得
		this.allDataCnt =
			this.hmma01700Logic.getKokyakuCnt(skey, schKokyakuGroupCode, schKokyakuGroupItemDtoItems, schNoticeKgiItemCd);

		//1000件以上ヒットした場合は終了(顧客管理の検索条件件数制限なしの場合を除く)
		if (this.allDataCnt >= 1000 && !this.isLimitNoCount()) {
			String args[] = {String.valueOf(this.allDataCnt)};
			clearResult();
			throw new SRuntimeException("Wapp117b",args);
		}

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		//通知検索をしない場合、ソートが通知検索のままならば
		if (schNoticeKgiItemCd == null &&
				(HmConst.SORT_KGKI_NOTICE_ITEM_ASC.equals(this.sortType01700) || HmConst.SORT_KGKI_NOTICE_ITEM_DESC.equals(this.sortType01700)))  {
			//デフォルトソート登録日付の昇順
			this.sortType01700 = HmConst.SORT_REGDATE_ASC;
		}

		// 顧客一覧の取得（ページ単位）
		this.kokyakuItems =
			this.hmma01700Logic.getKokyakuDtoList(
					skey,
					this.sortType01700,
					this.dispCntFrom-1,
					this.dispCntTo-this.dispCntFrom+1, schKokyakuGroupCode, schKokyakuGroupItemDtoItems, schNoticeKgiItemCd, noticeKgiItemDayBefore);


		this.hmma01700Logic.setKokyakuOfficeStr(this.hansokuUserDto.getCompanyCd(), this.kokyakuItems);

		// 限定検索設定が有効かつログインユーザーの所属店舗グループが「全店」以外の場合、顧客の削除可否を設定する
		if (this.isLimitedDisplayKokyaku1() && this.affiliationNotAllOffice) {
			for (KokyakuDto kokyaku : this.kokyakuItems) kokyaku.setDeletable(this.hmma01700Logic.isDeletable(kokyaku.getCompanyCd(), kokyaku.getKokyakuCd(), this.hansokuUserDto.getHaUserId()));
		}

		//通知検索が指定された場合に項目名を取得
		if (schNoticeKgiItemCd != null) {

			KokyakuGroupItemDto kokyakuGroupItemDto = hmma01700Logic.getKokyakuGroupItemDto(skey.getSchCompanyCd(), schKokyakuGroupCode, schNoticeKgiItemCd);
			kgkiNoticeItemName = kokyakuGroupItemDto.getKgiItemName();
		}
		//顧客一覧リンク制御　09-06-22 個人フラグリスト取得時制御に変更
		if( HmConst.KYA_KBN_KOJIN.equals(this.kyaKbn) ){
			this.kojinFlg = true;
		}else{
			this.kojinFlg = false;
		}

		//this.syousaiFlg = this.syousaiDsp();

		//ページ維持項目セット
		this.pageBackUp();

		// パラメータの保存
		this.saveParameter();

	}

	/**
	 * ページ維持項目セット
	 */
	public void pageBackUp(){

		//ページ維持項目ＤＴＯnull対策
		if( null == this.pageBackUpDto )this.pageBackUpDto = new PageBackUpDto();

		this.pageBackUpDto.setPageItems(this.pageItems);
		this.pageBackUpDto.setPage(this.page);
		this.pageBackUpDto.setNowPageFlg(this.nowPageFlg);
		this.pageBackUpDto.setClkLastFlg(this.clkLastFlg);
		this.pageBackUpDto.setLastPageNum(this.lastPageNum);
		this.pageBackUpDto.setClkPrevFlg(this.clkPrevFlg);
		this.pageBackUpDto.setClkNextFlg(this.clkNextFlg);
		this.pageBackUpDto.setClkPrevBlockFlg(this.clkPrevBlockFlg);
		this.pageBackUpDto.setClkNextBlockFlg(this.clkNextBlockFlg);
		this.pageBackUpDto.setDspPrevFlg(this.dspPrevFlg);
		this.pageBackUpDto.setDspNextFlg(this.dspNextFlg);
		this.pageBackUpDto.setDspPrevBlockFlg(this.dspPrevBlockFlg);
		this.pageBackUpDto.setDspNextBlockFlg(this.dspNextBlockFlg);
		this.pageBackUpDto.setAllDataCnt(this.allDataCnt);
		this.pageBackUpDto.setDispCntFrom(this.dispCntFrom);
		this.pageBackUpDto.setDispCntTo(this.dispCntTo);

	}

//	/**
//	 * 詳細検索条件の表示
//	 * @return
//	 */
//	public void doOpenSearch() {
//
//		this.searchOpendFlg = this.searchOpendFlg == true ? false : true;
//
//		// 検索ボックスが閉じている場合は検索条件を初期化して再検索。
//		if(this.searchOpendFlg ) {
//			this.schKyaKaiinNo = null;
//			this.schKyaTel1 = null;
//			this.schKyaTel2 = null;
//			this.schKyaTel3 = null;
//			this.schKyaBirthday = null;
//			this.schKyaLastPurchaseDateFrom = null;
//			this.schKyaLastPurchaseDateTo = null;
//			this.schKyaFax1 = null;
//			this.schKyaFax2 = null;
//			this.schKyaFax3 = null;
//			this.schKyaSyokugyoCd = null;
//			this.schKyaGyosyuCd = null;
//			this.schKyaPostNo1 = null;
//			this.schKyaPostNo2 = null;
//			this.schKyaBType = null;
//			this.unKnownMailAdd	 = false;
//			this.newVisiterFlg = false;
//			this.schSalesTermSta = null;
//			this.schSalesTermEnd = null;
//			this.schSalesTotalSta = null;
//			this.schSalesTotalEnd = null;
//			this.schMedicalDetailKbn = null;
//			this.schGoodsId = null;
//			this.schCourseTicketsMultiFlg = true;
//			this.schCourseTicketsLimit = null;
//			this.schCourseTicketsRemnantCount = null;
//			this.schChargeTicketsMultiFlg = true;
//			this.schChargeTicketsLimit = null;
//			this.kokyakuSerchByMultiple( true );
//		}
//	}

	/**
	 *顧客グループ検索条件の表示
	 * @return
	 */
	public void doKokyakuGrpOpenSearch() {

		KokyakuKanriGroupDto kokyakuKanriGroupDto = schKokyakuKanriGroupDtoItems.get(schKokyakuKanriGroupDtoIndex);

        if (kokyakuKanriGroupDto != null && schKokyakuKanriGroupDtoItems.size() > 0) {
            schKokyakuGroupItemDtoItems = hmma01700Logic.getSearchKokyakuGroupItemDtoList(hansokuUserDto.getCompanyCd(), kokyakuKanriGroupDto.getKokyakuGroupCode());
        	schKokyakuGroupCode = kokyakuKanriGroupDto.getKokyakuGroupCode();

        	schNoticeKgiItemCd = null;
            //通知設定として登録している項目を取得
            schNoticeKgiItemCdItems = hmma01700Logic.getNoticeKokyakuGroupItemDtoList(hansokuUserDto.getCompanyCd(), kokyakuKanriGroupDto.getKokyakuGroupCode());
            if (schNoticeKgiItemCdItems != null && schNoticeKgiItemCdItems.size() > 0) {
            	schKgiNoticeFlg = true;
            } else {
            	schKgiNoticeFlg = false;
            }
        }
	}

	/**
	 * 商品選択ボタン押下
	 * @return
	 */
	public Class<Hmma01700Page> doSelectGoods() {

		this.getGoodsInfo();

		return null;
	}

	/**
	 * 商品情報取得
	 */
	private void getGoodsInfo() {

		// 選択された商品情報を取得
		if( GrStr.isBlank( this.schGoodsId ) == true ) {
			this.schGoodsId = null;
		} else {
			if( this.schGoodsId != null ) {
				GoodsDto goodsDto = this.hmma01700Logic.getGoods( this.getHansokuUserDto().getCompanyCd(), this.schGoodsId );
				if( goodsDto != null ) {
					this.gdsGoodsId = goodsDto.getGdsGoodsId();
					this.gdsPublicGoodsCd = goodsDto.getGdsPublicGoodsCd();
					this.gdsGoodsGroupName = goodsDto.getGdsGoodsGroupName();
					this.gdsGoodsName = goodsDto.getGdsGoodsName();

					if( HmConst.REGISTER_ALL.equals( goodsDto.getGdsGoodsPriceFlg() ) ) {
						this.goodsPriceFlg = true;
						this.gddGoodsPrice = goodsDto.getGddGoodsPrice();
						this.gddPriceInputFlg = goodsDto.isGddPriceInputFlg();
					} else {
						this.goodsPriceFlg = false;
					}
				}
			}
		}
	}

	/**
	 * 汎用検索条件入力項目（1行目）表示・非表示
	 * @return
	 */
	public String getSyousaiRow1Style() {

		if( false == this.searchOpendFlg ) {
			return "display:'';";
		} else {
			return "display:none;";
		}
	}

	/**
	 * 汎用検索条件入力項目（1行目）表示・非表示
	 * @return
	 */
	public String getSyousaiRow2Style() {

		if( false == this.searchOpendFlg ) {
			return "display:'';";
		} else {
			return "display:none;";
		}
	}
	/**
	 * 汎用検索条件入力項目（1行目）表示・非表示
	 * @return
	 */
	public String getSyousaiRow3Style() {

		if( false == this.searchOpendFlg ) {
			return "display:'';";
		} else {
			return "display:none;";
		}
	}
	/**
	 * 汎用検索条件入力項目（1行目）表示・非表示
	 * @return
	 */
	public String getSyousaiRow4Style() {

		if( false == this.searchOpendFlg ) {
			return "display:'';";
		} else {
			return "display:none;";
		}
	}
	/**
	 * 汎用検索条件入力項目（1行目）表示・非表示
	 * @return
	 */
	public String getSyousaiRow5Style() {

		if( false == this.searchOpendFlg ) {
			return "display:'';";
		} else {
			return "display:none;";
		}
	}

	/**
	 * 登録日付ソートボタン処理
	 * @return
	 */
	public Class<?> doRegDateSort() throws Exception {

		// データ検索
		this.sortType01700 = true == HmConst.SORT_REGDATE_ASC.equals( this.sortType01700 ) ? HmConst.SORT_REGDATE_DESC : HmConst.SORT_REGDATE_ASC;
		this.sortSearchType(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 登録日付ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getRegDateSortAscStyle(){

		return true == HmConst.SORT_REGDATE_ASC.equals( this.sortType01700 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 登録日付ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getRegDateSortDescStyle(){

		return true == HmConst.SORT_REGDATE_DESC.equals( this.sortType01700 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 顧客名ソートボタン処理
	 * @return
	 */
	public Class<?> doKyaNameSort() throws Exception {

		// データ検索
		this.sortType01700 = true == HmConst.SORT_KYANAME_ASC.equals( this.sortType01700 ) ? HmConst.SORT_KYANAME_DESC : HmConst.SORT_KYANAME_ASC;
		this.sortSearchType(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 顧客名ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getKyaNameSortAscStyle(){

		return true == HmConst.SORT_KYANAME_ASC.equals( this.sortType01700 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 顧客名ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getKyaNameSortDescStyle(){

		return true == HmConst.SORT_KYANAME_DESC.equals( this.sortType01700 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 顧客住所ソートボタン処理
	 * @return
	 */
	public Class<?> doKyaAddressSort() throws Exception {

		//データ検索
		this.sortType01700 = true == HmConst.SORT_KYA_ADDRESS_ASC.equals( this.sortType01700 ) ? HmConst.SORT_KYA_ADDRESS_DESC : HmConst.SORT_KYA_ADDRESS_ASC;
		//検索タイプ分析
		this.sortSearchType(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 顧客住所ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getKyaAddressSortAscStyle(){

		return true == HmConst.SORT_KYA_ADDRESS_ASC.equals( this.sortType01700 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 顧客住所ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getKyaAddressSortDescStyle(){

		return true == HmConst.SORT_KYA_ADDRESS_DESC.equals( this.sortType01700 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 当社担当名ソートボタン処理
	 * @return
	 */
	public Class<?> doHaUserNameSort() throws Exception {

		//データ検索
		this.sortType01700 = true == HmConst.SORT_HA_USERNAME_ASC.equals( this.sortType01700 ) ? HmConst.SORT_HA_USERNAME_DESC : HmConst.SORT_HA_USERNAME_ASC;
		//検索タイプ分析
		this.sortSearchType(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 当社担当名ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getHaUserNameSortAscStyle(){

		return true == HmConst.SORT_HA_USERNAME_ASC.equals( this.sortType01700 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 当社担当名ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getHaUserNameSortDescStyle(){

		return true == HmConst.SORT_HA_USERNAME_DESC.equals( this.sortType01700 ) ? "display:inline;" : "display:none;";
	}


	/**
	 * 会員番号ソートボタン処理
	 * @return
	 */
	public Class<?> doKyakaiinNoSort() throws Exception {

		//データ検索
		this.sortType01700 = true == HmConst.SORT_KYA_KAIIN_NO_ASC.equals( this.sortType01700 ) ? HmConst.SORT_KYA_KAIIN_NO_DESC : HmConst.SORT_KYA_KAIIN_NO_ASC;
		//検索タイプ分析
		this.sortSearchType(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 会員番号ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getKyakaiinNoSortAscStyle(){

		return true == HmConst.SORT_KYA_KAIIN_NO_ASC.equals( this.sortType01700 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 会員番号ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getKyakaiinNoSortDescStyle(){

		return true == HmConst.SORT_KYA_KAIIN_NO_DESC.equals( this.sortType01700 ) ? "display:inline;" : "display:none;";
	}

	/**
	/**
	 * 会員ランク順ソートボタン処理
	 * @return
	 */
	public Class<?> doMemberRankSort() throws Exception {

		//データ検索
		this.sortType01700 = true == HmConst.SORT_MEMBER_RANK_NUMBER_ASC.equals( this.sortType01700 ) ? HmConst.SORT_MEMBER_RANK_NUMBER_DESC : HmConst.SORT_MEMBER_RANK_NUMBER_ASC;
		//検索タイプ分析
		this.sortSearchType(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 会員ランク順ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getmemberRankSortAscStyle(){

		return true == HmConst.SORT_MEMBER_RANK_NUMBER_ASC.equals( this.sortType01700 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 会員ランク順ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getmemberRankSortDescStyle(){

		return true == HmConst.SORT_MEMBER_RANK_NUMBER_DESC.equals( this.sortType01700 ) ? "display:inline;" : "display:none;";
	}



	/**
	 * Live Members 登録の有無 ソートボタン処理
	 * @return
	 */
	public Class<Hmma01700Page> doLiveMembersSort() throws Exception {

		//データ検索
		this.sortType01700 = true == HmConst.SORT_KYA_LIVE_MEMBERS_ASC.equals( this.sortType01700 ) ? HmConst.SORT_KYA_LIVE_MEMBERS_DESC : HmConst.SORT_KYA_LIVE_MEMBERS_ASC;
		//検索タイプ分析
		this.sortSearchType(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * Live Members 登録の有無 ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getLiveMembersSortAscStyle(){

		return true == HmConst.SORT_KYA_LIVE_MEMBERS_ASC.equals( this.sortType01700 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * Live Members 登録の有無 ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getLiveMembersSortDescStyle(){

		return true == HmConst.SORT_KYA_LIVE_MEMBERS_DESC.equals( this.sortType01700 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 累計売上高 ソートボタン処理
	 * @return
	 */
	public Class<Hmma01700Page> doTotalSort() throws Exception {

		//データ検索
		this.sortType01700 = true == HmConst.SORT_TOTAL_SALES_ASC.equals( this.sortType01700 ) ? HmConst.SORT_TOTAL_SALES_DESC : HmConst.SORT_TOTAL_SALES_ASC;
		//検索タイプ分析
		this.sortSearchType(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 累計売上高 ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getTotalSortAscStyle(){

		return true == HmConst.SORT_TOTAL_SALES_ASC.equals( this.sortType01700 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 累計売上高 ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getTotalSortDescStyle(){

		return true == HmConst.SORT_TOTAL_SALES_DESC.equals( this.sortType01700 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 累計来店回数 ソートボタン処理
	 * @return
	 */
	public Class<Hmma01700Page> doVisitCountSort() throws Exception {

		//データ検索
		this.sortType01700 = true == HmConst.SORT_VISIT_COUNT_ASC.equals( this.sortType01700 ) ? HmConst.SORT_VISIT_COUNT_DESC : HmConst.SORT_VISIT_COUNT_ASC;
		//検索タイプ分析
		this.sortSearchType(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 累計来店回数 ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getVisitCountSortAscStyle(){

		return true == HmConst.SORT_VISIT_COUNT_ASC.equals( this.sortType01700 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 累計来店回数 ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getVisitCountSortDescStyle(){

		return true == HmConst.SORT_VISIT_COUNT_DESC.equals( this.sortType01700 ) ? "display:inline;" : "display:none;";
	}

	/**
	 * 検索タイプ分析(ソート・ページ遷移・削除)
	 *
	 */
	private void sortSearchType( final boolean initPageFlg ) throws Exception {

		switch (this.searchType) {// searchTypeの値によって検索タイプを分岐します

		case 2:
			//複数条件検索
			this.kokyakuSerchByMultiple( initPageFlg );

			break;

		default:
			//ソートタイプ初期化
			this.sortType01700 = null;
			//初期表示
			this.initialize();

			break;
		}


	}


	/**
	 * 通知検索項目ソートボタン処理
	 * @return
	 */
	public Class<?> doKgkiNoticeItemNameSort() throws Exception {

		//データ検索
		this.sortType01700 = true == HmConst.SORT_KGKI_NOTICE_ITEM_ASC.equals( this.sortType01700 ) ? HmConst.SORT_KGKI_NOTICE_ITEM_DESC : HmConst.SORT_KGKI_NOTICE_ITEM_ASC;

		this.sortSearchType(true);//ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 通知検索項目ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getKgkiNoticeItemNameSortAscStyle(){

		return true == HmConst.SORT_KGKI_NOTICE_ITEM_ASC.equals( this.sortType01700 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 通知検索項目ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getKgkiNoticeItemNameSortDescStyle(){

		return true == HmConst.SORT_KGKI_NOTICE_ITEM_DESC.equals( this.sortType01700 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 診察券番号項目ソートボタン処理
	 * @return
	 * @throws Exception
	 */
	public Class<?> doPatientRegCardNumSort() throws Exception {

		//データ検索
		this.sortType01700 = true == HmConst.SORT_PATIENT_REG_NUM_ASC.equals( this.sortType01700 ) ? HmConst.SORT_PATIENT_REG_NUM_DESC : HmConst.SORT_PATIENT_REG_NUM_ASC;

		this.sortSearchType(true);// ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 診察券番号項目ソート（昇順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getPatientRegCardNumSortAscStyle() {

		return true == HmConst.SORT_PATIENT_REG_NUM_ASC.equals( this.sortType01700 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 診察券番号項目ソート（降順）ボタンのダイナミックプロパティ
	 * @return
	 */
	public String getpatientRegCardNumSortDescStyle() {

		return true == HmConst.SORT_PATIENT_REG_NUM_DESC.equals( this.sortType01700 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 削除ボタン処理
		@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_017)
		@TakeOver(type=TakeOverType.NEVER)
	 * @return
	 */
	public Class<?> doDelete()throws Exception {

		//データ削除
		//			int cnt = this.hmma01700Logic.deleteCompany(this.kokyakuItems);
		//			List<Object> olist = new ArrayList<Object>();
		//			olist.add(cnt);
		//			FacesMessageUtil.addInfoMessage("Iapp0001", olist.toArray());
		this.delCnt = this.hmma01700Logic.deleteCompany(this.hansokuUserDto.getCompanyCd(), this.kokyakuItems);

        //他社レセコン連携
		if (this.outsideRezeptLinkFlg) {
			if (this.delCnt != null && this.delCnt > 0) {
				//連携CSV作成
				this.hmma01700Logic.createDeleteKokyakuCSV(this);
			}
		}

		//再検索 ※削除ボタン押下時は常に1ページ目を表示。
		//検索タイプ分析(検索条件とソート維持)
		this.sortSearchType(true);

		CompanyDto coDto = this.hmma01700Logic.getCompany(this.hansokuUserDto.getCompanyCd());

		//2010/09/06 ikemoto 顧客数の最小単位をパラメータから取得するのをやめて汎用マスタの値を見るように変更
		/*
			//顧客管理レコード数取得
			Integer kokyakuRecCnt = hmCommonLogic.getIntegerParam( null, null, "add.kokyaku.record.cnt" );
			//顧客登録数チェック
			if( null != coDto.getCoKokyakuRecordCnt() &&
					coDto.getCoKokyakuRecordCnt() * kokyakuRecCnt
					> this.hmma01700Logic.getKokyakuCnt(this.hansokuUserDto.getCompanyCd())){
		 */
		Integer kokyakuRecCnt = new Integer(hmCommonLogic.getItemName(HmConst.HCD_KOKYAKU_RECORD_CNT, String.valueOf(coDto.getCoKokyakuRecordCnt())));
		//顧客登録数チェック
		if( kokyakuRecCnt >= this.hmma01700Logic.getKokyakuCnt(this.hansokuUserDto.getCompanyCd())){
			//顧客登録許可
			this.kokyakuTuikaFlg = true;
		}else{
			//顧客登録数が契約顧客管理数以上の為、顧客登録不可
			this.kokyakuTuikaFlg = false;
		}

		return Hmma01700Page.class;
	}

	/**
	 * 顧客グループ画面遷移
	 * @return
	 */
	/*
		@TakeOver(type=TakeOverType.NEVER)
		public Class doHmma01780() {

			//顧客グループ画面に遷移
			return Hmma01780Page.class;
		}
	 */

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {

		return Hmma01700Page.class;
	}

	/**
	 * 売掛金管理ページ遷移
	 * @return
	 */
//	public Class doHmma017A0() {
//		return Hmma017A0Page.class;
//	}

	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/

	/**
	 * ページ番号ゲッター
	 */
	@Override
	public void setPageNum(int pageNum){
		this.pageNum01700 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum(){
		return this.pageNum01700;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {

		return this.pageLimit01700;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit01700 = pageLimit;
	}

	/**
	 *  顧客リストの住所ツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getKyaAddTpTitle() {
		return this.kokyakuItems.get(this.kokyakuIndex).getKyaAddressDsp();
	}

	/**
	 *  顧客リストのメールアドレスツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getKyaMailTpTitle() {
		return this.kokyakuItems.get(this.kokyakuIndex).getKyaMailAddress();
	}

	/**
	 *  顧客リストのメールアドレス区分画像表示のダイナミックプロパティ
	 * @return
	 */
	public boolean iskyaMailKbnImg() {

		String makKbn = this.kokyakuItems.get(this.kokyakuIndex).getMakKbn();
		if (GrStr.isBlank(makKbn)) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 *  顧客リストのメールアドレス区分画像のダイナミックプロパティ
	 * @return
	 */
	public String getkyaMailKbnImgSrc() {

		String makKbn = this.kokyakuItems.get(this.kokyakuIndex).getMakKbn();

		//顧客メールアドレス区分のアイコン画像（PC）
		if (HmConst.MAK_KBN_PC.equals(makKbn)) {
			return HmConst.MAIL_ADDRESS_KBN_IMG_PC;
		} else {
			//顧客メールアドレス区分のアイコン画像（携帯）
			return HmConst.MAIL_ADDRESS_KBN_IMG_MOBILE;
		}
	}

	/**
	 *  顧客リストのメールアドレス区分画像ツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getkyaMailKbnImgAlt() {
		return this.kokyakuItems.get(this.kokyakuIndex).getMakKbnDsp();
	}


	/**
	 *  顧客リストの当社担当者名ツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getHuNameTpTitle() {
		return this.kokyakuItems.get(this.kokyakuIndex).getHaUserName();
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * 顧客グループ項目日付の通知
	 *
	 * @return　cssのクラス名
	 */
	public String getKokyakurowStyleClass() {

		//顧客グループ項目日付の通知
		if (this.kokyakuItems.get(this.kokyakuIndex).isNoticeEveryFlg()) {
			return "warningRow";
		}

		return (kokyakuIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}


	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}


	/**
	 * ダイナミックプロパティdelflg
	 * @return
	 */
	public String getDelflgStyle() {

		if (doHmma017DeleteAuthFlg) {
			return "display:inline;";
		} else {
			return "display:none;";
		}
	}

	/**
	 * ダイナミックプロパティdoDelete
	 * @return
	 */
	public String getDoDeleteStyle() {

		if (doHmma017DeleteAuthFlg) {
			return "display:inline;";
		} else {
			return "display:none;";
		}
	}

	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage017('01700','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage017('01700','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage017('01700','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage017('01700','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage017('01700','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage017('01700','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma01700Form:pageLimit01700Items:" + this.pageLimit01700Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit01700Items.get( this.pageLimit01700Index );

		this.pageLimit01700 = formListDto.getValue();

		//検索結果が無い場合は終了
		if (this.kokyakuItems == null || this.kokyakuItems.size() == 0) {
			return null;
		}

		//再検索
		this.serch(true);

		return null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit01700Items.get( this.pageLimit01700Index );

		if( null == this.pageLimit01700 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit01700 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 顧客名の有無
	 * @return
	 */
	public boolean isKyaNameEmpty() {
		if (GrStr.isBlank(this.kokyakuItems.get(this.kokyakuIndex).getKyaNameDsp())) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * live members の登録有無
	 * @return
	 */
	public boolean isLiveMembers() {
		if( GrStr.isBlank( this.kokyakuItems.get( this.kokyakuIndex ).getKyaPass() ) == false ) {
			return true;
		} else {
			return false;
		}
	}

	/*----------------------------------------------*/
	/* 以下、顧客グループ項目検索のプロパティ	　　*/
	/*----------------------------------------------*/

	/**
	 * @param テキスト形式の入力値をセットする
	 */
	public void setItemColumnTextValue(String itemColumnTextValue) {
		setItemColumnValue(itemColumnTextValue);
	}

	/**
	 * @param テキスト形式の入力値を返す
	 */
	public String getItemColumnTextValue() {
		return getItemColumnValue();
	}

	/**
	 * @param 日付形式の入力値をセットする itemColumnDateValue
	 */
	public void setItemColumnDateValueFrom(String itemColumnDateValue) {
		setItemColumnValueFrom(itemColumnDateValue);
	}

	/**
	 * @param 日付形式の入力値を返す
	 */
	public String getItemColumnDateValueFrom() {
		return getItemColumnValueFrom();
	}

	/**
	 * @param 日付形式の入力値をセットする itemColumnDateValue
	 */
	public void setItemColumnDateValueTo(String itemColumnDateValue) {
		setItemColumnValueTo(itemColumnDateValue);
	}

	/**
	 * @param 日付形式の入力値を返す
	 */
	public String getItemColumnDateValueTo() {
		return getItemColumnValueTo();
	}

	/**
	 * @param リスト形式の入力値をセットする itemColumnSelectValue
	 */
	public void setItemColumnSelectValue(String itemColumnCheckValue) {
		setItemColumnValue(itemColumnCheckValue);
	}

	/**
	 * @param リスト形式の入力値を返す
	 */
	public String getItemColumnSelectValue() {
		return getItemColumnValue();
	}

	/**
	 * @param チェック形式の入力値をセットする itemColumnCheckValue
	 */
	public void setItemColumnCheckValue(String itemColumnCheckValue) {
		setItemColumnValue(itemColumnCheckValue);
	}

	/**
	 * @param チェック形式の入力値を返す
	 */
	public String getItemColumnCheckValue() {
		return getItemColumnValue();
	}

	/**
	 * 画面からの値をデータ構造にセットする
	 * @param itemCloumnValue
	 */
	private void setItemColumnValue(String itemCloumnValue) {

		if (schKokyakuKanriGroupDtoItems != null && schKokyakuKanriGroupDtoItems.size() > 0) {
    		KokyakuGroupItemDto kokyakuGroupItemDto = schKokyakuGroupItemDtoItems.get(schKokyakuGroupItemDtoIndex);
    		if (kokyakuGroupItemDto != null) {
    			kokyakuGroupItemDto.setItemColumnValue(itemCloumnValue);
    		}
		}
	}

	/**
	 * 画面からの値をデータ構造にセットする
	 * @param itemCloumnValue
	 */
	private void setItemColumnValueFrom(String itemCloumnValue) {

		if (schKokyakuKanriGroupDtoItems != null && schKokyakuKanriGroupDtoItems.size() > 0) {
    		KokyakuGroupItemDto kokyakuGroupItemDto = schKokyakuGroupItemDtoItems.get(schKokyakuGroupItemDtoIndex);
    		if (kokyakuGroupItemDto != null) {
    			kokyakuGroupItemDto.setItemColumnValueFrom(itemCloumnValue);
    		}
		}
	}

	/**
	 * 画面からの値をデータ構造にセットする
	 * @param itemCloumnValue
	 */
	private void setItemColumnValueTo(String itemCloumnValue) {

		if (schKokyakuKanriGroupDtoItems != null && schKokyakuKanriGroupDtoItems.size() > 0) {
    		KokyakuGroupItemDto kokyakuGroupItemDto = schKokyakuGroupItemDtoItems.get(schKokyakuGroupItemDtoIndex);
    		if (kokyakuGroupItemDto != null) {
    			kokyakuGroupItemDto.setItemColumnValueTo(itemCloumnValue);
    		}
		}
	}

	/**
	 * データ構造から画面に出力
	 */
	private String getItemColumnValue() {

		try {
    		if (schKokyakuKanriGroupDtoItems != null && schKokyakuKanriGroupDtoItems.size() > 0) {
        		KokyakuGroupItemDto kokyakuGroupItemDto = schKokyakuGroupItemDtoItems.get(schKokyakuGroupItemDtoIndex);
        		if (kokyakuGroupItemDto != null) {
        			return kokyakuGroupItemDto.getItemColumnValue();
        		}
    		}
		}catch (IndexOutOfBoundsException e) {
			// TODO: 顧客グループのタブを切り替えて検索し、次ページをクリックするとエラーになる。listにはデータが有るが、getすると落ちる
		}
		return null;
	}

	/**
	 * データ構造から画面に出力
	 */
	private String getItemColumnValueFrom() {

		try {
    		if (schKokyakuKanriGroupDtoItems != null && schKokyakuKanriGroupDtoItems.size() > 0) {
        		KokyakuGroupItemDto kokyakuGroupItemDto = schKokyakuGroupItemDtoItems.get(schKokyakuGroupItemDtoIndex);
        		if (kokyakuGroupItemDto != null) {
        			return kokyakuGroupItemDto.getItemColumnValueFrom();
        		}
    		}
		}catch (IndexOutOfBoundsException e) {
			// TODO: 顧客グループのタブを切り替えて検索し、次ページをクリックするとエラーになる。listにはデータが有るが、getすると落ちる
		}
		return null;
	}

	/**
	 * データ構造から画面に出力
	 */
	private String getItemColumnValueTo() {

		try {
    		if (schKokyakuKanriGroupDtoItems != null && schKokyakuKanriGroupDtoItems.size() > 0) {
        		KokyakuGroupItemDto kokyakuGroupItemDto = schKokyakuGroupItemDtoItems.get(schKokyakuGroupItemDtoIndex);
        		if (kokyakuGroupItemDto != null) {
        			return kokyakuGroupItemDto.getItemColumnValueTo();
        		}
    		}
		}catch (IndexOutOfBoundsException e) {
			// TODO: 顧客グループのタブを切り替えて検索し、次ページをクリックするとエラーになる。listにはデータが有るが、getすると落ちる
		}
		return null;
	}

	/**
	 * selectのoptionを取得
	 */
	public List<KokyakuGroupItemOptionDto> getItemColumnSelectValueItems() {

		try {
    		if (schKokyakuKanriGroupDtoItems != null && schKokyakuKanriGroupDtoItems.size() > 0) {
        		KokyakuGroupItemDto kokyakuGroupItemDto = schKokyakuGroupItemDtoItems.get(schKokyakuGroupItemDtoIndex);

        		if (kokyakuGroupItemDto == null || kokyakuGroupItemDto.getKokyakuGroupItemOptionDtoItems() == null) {
        			return null;
        		}
        		return kokyakuGroupItemDto.getKokyakuGroupItemOptionDtoItems();
    		}
		}catch (IndexOutOfBoundsException e) {
			// TODO: 顧客グループのタブを切り替えて検索し、次ページをクリックするとエラーになる。listにはデータが有るが、getすると落ちる
		}
		return null;
	}

	/**
	 * 項目名を画面に出力
	 */
	public String getItemName() {

		try {
    		if (schKokyakuKanriGroupDtoItems != null && schKokyakuKanriGroupDtoItems.size() > 0) {
        		KokyakuGroupItemDto kokyakuGroupItemDto = schKokyakuGroupItemDtoItems.get(schKokyakuGroupItemDtoIndex);
        		if (kokyakuGroupItemDto != null) {
        			return kokyakuGroupItemDto.getKgiItemName();
        		}
    		}
		}catch (IndexOutOfBoundsException e) {
			// TODO: 顧客グループのタブを切り替えて検索し、次ページをクリックするとエラーになる。listにはデータが有るが、getすると落ちる
		}
		return null;
	}

	/**
	 * 項目名を画面に出力
	 */
	public boolean isNullItemName() {

		try {
    		if (schKokyakuKanriGroupDtoItems != null && schKokyakuKanriGroupDtoItems.size() > 0) {
        		KokyakuGroupItemDto kokyakuGroupItemDto = schKokyakuGroupItemDtoItems.get(schKokyakuGroupItemDtoIndex);
        		if (kokyakuGroupItemDto != null) {
        			if (!GrStr.isBlank(kokyakuGroupItemDto.getKgiItemName())) {
        				return false;
        			}
        		}
    		}
		}catch (IndexOutOfBoundsException e) {
			// TODO: 顧客グループのタブを切り替えて検索し、次ページをクリックするとエラーになる。listにはデータが有るが、getすると落ちる
		}
		return true;
	}

	/**
	 * 入力項目がテキスト形式
	 * @return
	 */
	public boolean isTextColumn() {

		return isMatchColumnType(HmConst.KGI_ITEM_ATTRI_TEXT);
	}

	/**
	 * 入力項目が日付形式
	 * @return
	 */
	public boolean isDateColumn() {

		return isMatchColumnType(HmConst.KGI_ITEM_ATTRI_DATE);
	}

	/**
	 * 入力項目がリスト形式
	 * @return
	 */
	public boolean isSelectColumn() {

		return isMatchColumnType(HmConst.KGI_ITEM_ATTRI_SELECT);
	}

	/**
	 * 入力項目がチェック形式
	 * @return
	 */
	public boolean isCheckColumn() {

		return isMatchColumnType(HmConst.KGI_ITEM_ATTRI_CHECK);
	}

	/**
	 * 入力形式の判断
	 * @param typeStr
	 * @return
	 */
	private boolean isMatchColumnType(String typeStr) {

		if (schKokyakuKanriGroupDtoItems != null && schKokyakuKanriGroupDtoItems.size() > 0) {
    		KokyakuGroupItemDto kokyakuGroupItemDto = schKokyakuGroupItemDtoItems.get(schKokyakuGroupItemDtoIndex);
    		if (kokyakuGroupItemDto != null) {
        		if (typeStr.equals(kokyakuGroupItemDto.getKgiItemAttri())) {
        			return true;
        		} else {
        			return false;
        		}
    		}
		}
		return false;
	}

	/**
	 * 顧客グループタブオンクリックイベント
	 * @return
	 */
	public String getkokyakuGroupTubOnclick() {

		if (schKokyakuKanriGroupDtoItems != null && schKokyakuKanriGroupDtoItems.size() > 0) {
        	Integer tubKGrpCd = schKokyakuKanriGroupDtoItems.get(schKokyakuKanriGroupDtoIndex).getKokyakuGroupCode();
    		if (schKokyakuGroupCode != null && tubKGrpCd.compareTo(schKokyakuGroupCode) == 0) {
    			return "";
    		}
    		return 	"linkSubmit('includeChildBody:hmma01700Form:schKokyakuKanriGroupDtoItems:" + this.schKokyakuKanriGroupDtoIndex + ":doKokyakuGrpOpenSearch');";
		}
		return "";
	}

	/**
	 * 顧客グループタブ選択の有無表示
	 * @return
	 */
	public String getkokyakuGroupTubClass() {

		//自画面の場合タブの色を変える
		if (schKokyakuKanriGroupDtoItems != null && schKokyakuKanriGroupDtoItems.size() > 0) {

        	Integer tubKGrpCd = schKokyakuKanriGroupDtoItems.get(schKokyakuKanriGroupDtoIndex).getKokyakuGroupCode();
			if (tubKGrpCd.compareTo(schKokyakuGroupCode) == 0) {
				return "stay";
			}
		}
		return "";
	}

	/**
	 * 顧客グループ項目の検索有無
	 * @return
	 */
	public boolean isDispAbleKokyakuGroupTub() {

        if (schKokyakuKanriGroupDtoItems != null && schKokyakuKanriGroupDtoItems.size() > 0) {
        	return true;
        } else {
        	return false;
        }
	}

	/**
	 *  通知検索実行中
	 * @return
	 */
	public boolean isSearchActionNotice() {

		if (schNoticeKgiItemCd != null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 商品金額詳細にonclickイベントを設定
	 * @return
	 */
	public String getDoHmma02616Onclick() {

		return "callHmma02410('" + this.gdsGoodsId + "');";
	}

	/*----------------------------------------------*/
	/* 以上、顧客グループ項目検索のプロパティ								　　*/
	/*----------------------------------------------*/

	/**
	 * 通知設定の項目選択時に属性を返す
	 *
	 * @return
	 */
	public String ajaxChangeNoticeKgiItemCd(){

		return JSON.encode(hmma01700Logic.getKokyakuGroupItemDto(ajaxCompanyCd, ajaxKokyakuGroupCode, ajaxKgiItemCd));

	}

	/**
	 * 商品情報表示フラグ
	 * @return
	 */
	public boolean isGoodsSelected() {

		if( GrStr.isBlank( this.schGoodsId ) == true ) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * @return
	 */
	public String getKokyakuOfficeStrDispCutTitle() {
		return this.kokyakuOfficeStr;
	}

	/**
	 * @return
	 */
	public String getKokyakuOfficeStrDispCut() {
		if (this.kokyakuOfficeStr != null && this.kokyakuOfficeStr.length() > 25) {
			return this.kokyakuOfficeStr.substring(0, 25) + "...";
		}
		return this.kokyakuOfficeStr;
	}

	/**
	 * 検索情報の保持<br>
	 * 2014/8/27 コースチケット・チャージチケットの複数所持フラグのみ対応<br>
	 * JavascriptでチェックボックスをDisableにしている関係により再描画時のチェックボックスが強制的に値がfalseとなってしまうことにより<br>
	 * 他の項目にて初期状態であれば有効、設定済みであれば値を保持する処理を行う<br>
	 */
	private void saveParameter() {

		if( GrStr.isBlank(this.schCourseTicketsLimit) && GrStr.isBlank(this.schCourseTicketsRemnantCount) ) {
			this.saveSchCourseTicketsMultiFlg = true;
		} else {
			this.saveSchCourseTicketsMultiFlg = this.schCourseTicketsMultiFlg;
		}

		if( GrStr.isBlank( this.schChargeTicketsLimit ) ) {
			this.saveSchChargeTicketsMultiFlg = true;
		} else {
			this.saveSchChargeTicketsMultiFlg = this.schChargeTicketsMultiFlg;
		}
	}

	/**
	 * 検索情報の読込み<br>
	 * 2014/8/27 コースチケット・チャージチケットの複数所持フラグのみ対応<br>
	 */
	private void loadParameter() {
		this.schCourseTicketsMultiFlg = this.saveSchCourseTicketsMultiFlg;
		this.schChargeTicketsMultiFlg = this.saveSchChargeTicketsMultiFlg;
	}

	/**
	 * 店舗リストの店舗が１つならtrue（所属店舗・売上店舗共用）
	 * @return
	 */
	public boolean isSingleOffice() {
		// 2018/6/8 ブラウザバック時のエラー対処
		// return this.singleOffice;

		if(this.singleOffice == null){
			return false;
		}
		return this.singleOffice;
	}

	/**
	 * 所属店舗リストの先頭店舗名（所属店舗・売上店舗共用）
	 * @return
	 */
	public String getSchOfficeName() {return this.schOfficeName;}

}