package jp.co.groony.hm.web.hmma.hmma017;

import java.io.IOException;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.lang.math.NumberUtils;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.RedirectScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.DisKojinKokyakuItemDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KarteDto;
import jp.co.groony.hm.dto.KarteFeatureBeautyDiagnosisDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuKanriGroupDto;
import jp.co.groony.hm.dto.KokyakuKanriGroupLinkDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.PosSystemManageCompanyDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.logic.TenpoGroupLogic;
import jp.co.groony.hm.web.hmma.hmma021.Hmma021E1Page;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * 顧客個人詳細（電子カルテ）
 * @author shirokawa
 */
public class Hmma01709Page extends Hmma017Page{

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma017_hmma01709";

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 店舗コードリスト
	 */
	@PageScope
	public List<FormListDto> schOfficeCdItems;
	/**
	 * 店舗コード
	 */
	@PageScope
	@Required(target="a")//←「選択してください」は出したくないけど、nullはゆるしたいため、適当にターゲットを指定
	public Integer schOfficeCd;

	/**
	 * 選択年リスト
	 */
	@PageScope
	public List<FormListDto> selectYearItems;
	/**
	 * 選択年
	 */
	@PageScope
	@Required
	public Integer selectYear;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * タブ用顧客グループ
	 */
	@SubapplicationScope
	public List<KokyakuKanriGroupDto> kokyakuKanriGroupDtoItems;

	@SubapplicationScope
	public int kokyakuKanriGroupDtoIndex;

	/**
	 * 顧客グループ名
	 */
	@PageScope
	public String kokyakuGroupName;

	/**
	 * 予約リスト
	 */
	@PageScope
	public List<ReservationDto> reservationItems;
	/**
	 * 予約リストインデックス
	 */
	@PageScope
	public int reservationIndex;
	/**
	 * 予約年月日
	 */
	@PageScope
	@TimestampConverter(pattern="MM月dd日")
	public Timestamp reservationDate;
	/**
	 * 店舗名
	 */
	@PageScope
	public String ofName;
	/**
	 * メモフラグ（メモが登録されている場合true 登録されていない場合false）
	 */
	@PageScope
	public boolean karteMemoFlag;
	/**
	 * イメージフラグ（画像が登録されている場合true 登録されていない場合false）
	 */
	@PageScope
	public boolean karteImageFlag;
	/**
	 * 予約詳細リスト
	 */
	@PageScope
	public List<ReservationDetailsDto> reservationDetailsItems;
	/**
	 * 商品名
	 */
	@PageScope
	public String goodsName;
	/**
	 * 予約時商品金額(税込)
	 */
	@PageScope
	@NumberConverter(pattern="#,##0;▲#,##0")
	public Integer reservationGoodsPrice;

	/**
	 * 選択中カルテのオフィスコード
	 */
	@PageScope
	public Integer selectOfficeCd;
	/**
	 * 選択中カルテの端末ID
	 */
	@PageScope
	public String selectTermId;
	/**
	 * 選択中カルテの予約コード
	 */
	@PageScope
	public Long selectReservationCd;

	/**
	 * 選択中カルテの店舗のカルテ種別
	 */
	@PageScope
	public Integer selectKarteType;
	/**
	 * 選択中カルテの予約日
	 */
	@PageScope
	public Timestamp selectReservationDate;
	/**
	 * 選択中カルテの予約日の年
	 */
	@PageScope
	public String selectReservationDateYear;
	/**
	 * 選択中カルテの予約日の月
	 */
	@PageScope
	public String selectReservationDateMonth;
	/**
	 * 選択中カルテの予約日の日
	 */
	@PageScope
	public String selectReservationDateDay;
	/**
	 * 選択中カルテの予約日の曜日
	 */
	@PageScope
	public String selectReservationDateWeek;
	/**
	 * 選択中カルテの店舗名
	 */
	@PageScope
	public String selectReservationOfName;
	/**
	 * 選択中カルテのサーバ画像保存フラグ（true：サーバ、false：ローカル）
	 */
	@PageScope
	public boolean selectImageServerSaveFlag;
	/**
	 * 選択中カルテの画像1
	 */
	@PageScope
	public String selectImagePath1;
	/**
	 * 選択中カルテの画像2
	 */
	@PageScope
	public String selectImagePath2;
	/**
	 * 選択中カルテの画像3
	 */
	@PageScope
	public String selectImagePath3;
	/**
	 * 選択中カルテの画像4
	 */
	@PageScope
	public String selectImagePath4;
	/**
	 * 選択中カルテの画像1 Live Members表示フラグ
	 */
	@PageScope
	public boolean selectImage1LiveMembersDispFlag;
	/**
	 * 選択中カルテの画像2 Live Members表示フラグ
	 */
	@PageScope
	public boolean selectImage2LiveMembersDispFlag;
	/**
	 * 選択中カルテの画像3 Live Members表示フラグ
	 */
	@PageScope
	public boolean selectImage3LiveMembersDispFlag;
	/**
	 * 選択中カルテの画像4 Live Members表示フラグ
	 */
	@PageScope
	public boolean selectImage4LiveMembersDispFlag;
	/**
	 * 選択中カルテのメモテキスト
	 */
	@PageScope
	public String selectMemoText;
	/**
	 * 選択中カルテの顧客の性別
	 */
	@PageScope
	public String selectKyaSex;
	/**
	 * 選択中カルテの特徴一覧
	 */
	@PageScope
	public List<KarteFeatureBeautyDiagnosisDto> selectKarteFeatureBeautyDiagnosisItems;
	/**
	 * 選択中カルテの特徴インデックス
	 */
	@PageScope
	public int selectKarteFeatureBeautyDiagnosisIndex;
	/**
	 * 選択中カルテの特徴一覧の大項目名称
	 */
	@PageScope
	public String titleCategoryName;
	/**
	 * 選択中カルテの特徴一覧の小項目表示用
	 */
	@PageScope
	public String detailsDisplay;
	/**
	 * 選択中カルテの画像情報一覧
	 */
	@PageScope
	ArrayList< HashMap<String, Object>> karteImgInfoList;
	/**
	 * カルテ画像一覧(親リスト)
	 */
	@PageScope
	public List<List<String>> karteImgCstItemsItems;
	/**
	 * カルテ画像一覧(子リスト)
	 */
	@PageScope
	public List<String> karteImgCstItems;
	/**
	 * カルテ画像
	 */
	@PageScope
	public String karteImgCst;
	/**
	 *カルテ画像一覧(親リスト)のインデックス
	 */
	@PageScope
	public int karteImgCstItemsIndex;
	/**
	 * カルテ画像一覧(子リスト)のインデックス
	 */
	@PageScope
	public int karteImgCstIndex;
/*----------------------------------------------*/
/* 表示のみ										*/
/*----------------------------------------------*/
	/**
	 * 年代
	 */
	@PageScope
	public String kyaNendaiDsp;
	/**
	 * 当社担当名
	 */
	@PageScope
	public String haUserName;
	/**
	 * 性別
	 */
	@PageScope
	public String kyaSexDsp;
	/**
	 * 血液型
	 */
	@PageScope
	public String kyaBtypeDsp;

/*----------------------------------------------*/
/* ＤＢ項目										*/
/*----------------------------------------------*/
	/**
	 * 顧客名
	 */
	@SubapplicationScope
	public String kyaName;
	/**
	 * フリガナ
	 */
	@SubapplicationScope
	public String kyaFurigana;
	/**
	 * 生年月日
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Date kyaBirthday;
	/**
	 * 登録日付
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp regDate;
	/**
	 * 公開会員番号
	 */
	@SubapplicationScope
	public String kyaPublicKaiinNo;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 顧客情報（更新用）
	 */
	@SubapplicationScope
	public KokyakuDto kyaDtoForUpd;

	/**
	 * 用途別顧客情報表示項目(個人）DTO
	 */
	@PageScope
	public DisKojinKokyakuItemDto itemDto;

	/**
	 * 顧客コード
	 */
	@SubapplicationScope
	public Integer kokyakuCd;

	/**
	 * 顧客管理グループリンク情報（更新用）
	 */
	@SubapplicationScope
	public List<KokyakuKanriGroupLinkDto> kkglDtoForUpd;

	/**
	 * 会員番号
	 */
	@SubapplicationScope
	public String kyaKaiinNo;

	/**
	 * 施術履歴画面の戻り先
	 */
	@SubapplicationScope
	public Class<?> hmma01797BackPage;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 顧客グループ項目の編集有効
	 */
	@PageScope
	public boolean itemAble;

	/**
	 * 購入用表示フラグ
	 */
	@PageScope
	public boolean salesDspFlg;

	/**
	 * クレジットカード消込用表示フラグ
	 */
	@PageScope
	public boolean crDspFlg;

/*----------------------------------------------*/
/* 用途別情報表示項目フラグ						*/
/*----------------------------------------------*/
	/**
	 * 登録日付表示フラグ
	 */
	@PageScope
	public boolean dkoRegDate;
	/**
	 * 氏名表示フラグ
	 */
	@PageScope
	public boolean dkoName;
	/**
	 * 性別表示フラグ
	 */
	@PageScope
	public boolean dkoSex;
	/**
	 * 血液型表示フラグ
	 */
	@PageScope
	public boolean dkoBType;
	/**
	 * 生年月日表示フラグ
	 */
	@PageScope
	public boolean dkoBirthday;
	/**
	 * 会員番号表示フラグ
	 */
	@PageScope
	public boolean dkoKaiinNo;

/*----------------------------------------------*/
/* 項目notNull表示フラグ						*/
/*----------------------------------------------*/
	/**
	 * 当社担当名
	 */
	@PageScope
	public boolean haUserNameDspFlg;
	/**
	 * フリガナ
	 */
	@PageScope
	public boolean kyaFuriganaDspFlg;
	/**
	 * 性別
	 */
	@PageScope
	public boolean kyaSexDspFlg;
	/**
	 * 血液型
	 */
	@PageScope
	public boolean kyaBtypeDspFlg;
	/**
	 * 生年月日
	 */
	@PageScope
	public boolean kyaBirthdayDspFlg;
	/**
	 * 年代
	 */
	@PageScope
	public boolean kyaNendaiDspFlg;
	/**
	 * 会員番号
	 */
	@PageScope
	public boolean kyaKaiinNoDspFlg;

	/*----------------------------------------------*/
	/* 他機能連携									*/
	/*----------------------------------------------*/
	/**
	 * クレジットカード消込引渡し会員特定ID（
	 */
	@RedirectScope
	public String kyaKokyakuCdFor021E1;
	/**
	 * POS SYSTEM MANAGE情報
	 */
	@SubapplicationScope
	public PosSystemManageCompanyDto posSystemManageCompanyDto;

	@SubapplicationScope
	public boolean posUsed;

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/

	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@PageScope
	public Integer page01709;
	/**
	 * 最終ページクリックフラグ
	 */
	@PageScope
	public Boolean clkLastFlg01709;
	/**
	 * 最終ページ番号
	 */
	@PageScope
	public Integer lastPageNum01709;
	/**
	 * 前へクリックフラグ
	 */
	@PageScope
	public Boolean clkPrevFlg01709;
	/**
	 * 次へクリックフラグ
	 */
	@PageScope
	public Boolean clkNextFlg01709;

	/**
	 * 予約一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum01709;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01709Logic hmma01709Logic;

	/**
	 * 店舗グループテキスト共通ロジック
	 */
	public transient TenpoGroupLogic tenpoGroupLogic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 *顧客詳細画面（個人）に遷移
	 * @return
	 */
	@Override
	public Class<?> doHmma01703() {

		//顧客詳細画面（個人）に遷移
		return Hmma01703Page.class;
	}

	/**
	 *顧客詳細画面（個人）に遷移
	 * @return
	 */
	@Override
	public Class<?> doHmma01710() {

		return Hmma01710Page.class;
	}
	
	/**
	 * クレジットカード消込画面遷移
	 * @return
	 */
	public Class<?> doHmma021E1() {

		this.kyaKokyakuCdFor021E1 = this.kokyakuCd.toString();

		//クレジットカード消込画面に遷移
		return Hmma021E1Page.class;
	}

	/**
	 * @return
	 */
	public Class<?> initialize() throws IOException,Exception{

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//画面入力パラメータチェック
		if(null == this.kokyakuCd) throw new Exception(this.labelHelper.getLabelValue("E0000001"));

		//顧客情報の取得
		kyaDtoForUpd = this.hmma01709Logic.getKokyakuDspData(this.getHansokuUserDto().getCompanyCd(), this.kokyakuCd);

		//顧客管理グループリンク情報の取得
		kkglDtoForUpd = this.hmma01709Logic.getKokyakuKanriGropupLinkData(this.kokyakuCd);

		//顧客グループのタブ表示用
		kokyakuKanriGroupDtoItems = this.hmma01709Logic.getKokyakuGrpTub(this.getHansokuUserDto().getCompanyCd(), this.kokyakuCd);

		//全項目表示
		this.itemDto = this.hmma01709Logic.itemAllTrue(this);

		//表示項目セット
		this.setDispFlg();

		//ページにセット
		this.setPageInfo();

		//顧客グループ項目の編集権限（とりあえずはFEJのみで利用可、最終的には全ての会社で使う
		itemAble = this.hmma01709Logic.isItemAble(this.hansokuUserDto.getCompanyCd());

		//顧客グループタブの選択を初期化
       	selKokyakuGroupCode = null;

        //顧客の一括操作、インポート、エクスポート機能の表示切替フラグ
        this.customersDataImportEnableFlg = this.isCustomersDataImportEnable();

		// 店舗コードリストの設定
		this.schOfficeCdItems = this.hmma01709Logic.getOfficeList(this.hansokuUserDto.getCompanyCd(), this.getHansokuUserDto().getHaUserId(), this.isLimitedDisplayKokyaku1());
		this.schOfficeCdItems.add(0, new FormListDto("全店", ""));

		this.selectYearItems = this.hmma01709Logic.getReservationYear(this.getHansokuUserDto().getCompanyCd(), this.kyaKaiinNo);
		if(this.selectYear == null){
			this.selectYear = Integer.parseInt(this.selectYearItems.get(0).getValue());
		}

		this.serchReservation(true);

		if(this.reservationItems != null && this.reservationItems.size() > 0){
			ReservationDto selectReservation = this.reservationItems.get(0);
			this.selectOfficeCd = selectReservation.getOfficeCd();
			this.selectTermId = selectReservation.getTermId();
			this.selectReservationCd = selectReservation.getReservationCd();
		}else{
			this.selectOfficeCd = null;
			this.selectTermId = null;
			this.selectReservationCd = null;
		}

        //他社レセコン連携の有無
        this.outsideRezeptCd = this.getOutsideRezeptCd();
        if (!GrStr.isBlank(this.outsideRezeptCd)) {
        	this.outsideRezeptLinkFlg = true;
        }


		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		//ページにセット
		this.setPageInfo();

		//権限設定
		this.setAuthority();

		//全項目表示
		this.itemDto = this.hmma01709Logic.itemAllTrue(this);

		//表示項目セット
		this.setDispFlg();

		//電子カルテ検索
		this.serchKarte();

		return null;
	}


	/**
	 * テーブルDTOからページ情報を設定する
	 */
	public void setPageInfo(){

		//顧客情報ページにセット
		this.kyaNendaiDsp = this.kyaDtoForUpd.getKyaNendaiDsp();
		this.haUserName = this.kyaDtoForUpd.getHaUserName();

		this.kyaSexDsp = this.kyaDtoForUpd.getKyaSexDsp();
		this.kyaBtypeDsp = this.kyaDtoForUpd.getKyaBtypeDsp();
		this.kyaName = this.kyaDtoForUpd.getKyaNameDsp();		//「null null」回避の為kyaNameDspをセット
		this.kyaFurigana = this.kyaDtoForUpd.getKyaFurigana();
		this.kyaBirthday = this.kyaDtoForUpd.getKyaBirthday();
		this.regDate = this.kyaDtoForUpd.getRegDate();
		this.kyaPublicKaiinNo = this.kyaDtoForUpd.getKyaPublicKaiinNo();

		//クレジットカード消込用表示
		this.crDspFlg = this.hmma01709Logic.getCardReconciliationUse(this.hansokuUserDto.getCompanyCd());

		this.kyaKaiinNo = this.kyaDtoForUpd.getKyaKaiinNo();

		//null項目チェック
		this.notNulFlgSet();
	}

	/**
	 * 項目表示フラグセット
	 */
	public void setDispFlg(){

		//項目表示フラグセット
		this.dkoRegDate = this.itemDto.isDkoRegDate();
		this.dkoName = this.itemDto.isDkoName();
		this.dkoSex = this.itemDto.isDkoSex();
		this.dkoBType = this.itemDto.isDkoBType();
		this.dkoBirthday = this.itemDto.isDkoBirthday();
		this.dkoKaiinNo = this.itemDto.isDkoKaiinNo();

	}

	/**
	 * 予約一覧取得
	 * @param initPageFlg
	 */
	private void serchReservation(final boolean initPageFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		if(this.kyaKaiinNo != null || this.selectYear != null){
			this.allDataCnt = this.hmma01709Logic.selectCountReservationList(this.getHansokuUserDto().getCompanyCd(), this.schOfficeCd, this.kyaKaiinNo, this.selectYear);
		}else{
			this.allDataCnt = 0;
		}

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 予約一覧の取得（ページ単位）
		if(this.kyaKaiinNo != null || this.selectYear != null){
			this.reservationItems = this.hmma01709Logic.selectReservationList(this.getHansokuUserDto().getCompanyCd(), this.schOfficeCd, this.kyaKaiinNo, this.selectYear, this.dispCntFrom-1, this.dispCntTo-this.dispCntFrom+1);
		}

	}

	/**
	 * 電子カルテのデータを取得する
	 */
	private void serchKarte(){

		this.selectKarteType = null;
		this.selectReservationDateYear = null;
		this.selectReservationDateMonth = null;
		this.selectReservationDateDay = null;
		this.selectReservationDateWeek = null;
		this.selectReservationOfName = null;
		this.selectImageServerSaveFlag = true;
		this.selectImagePath1 = null;
		this.selectImagePath2 = null;
		this.selectImagePath3 = null;
		this.selectImagePath4 = null;
		this.selectImage1LiveMembersDispFlag = false;
		this.selectImage2LiveMembersDispFlag = false;
		this.selectImage3LiveMembersDispFlag = false;
		this.selectImage4LiveMembersDispFlag = false;
		this.selectMemoText = null;
		this.selectKyaSex =null;
		this.karteImgInfoList = null;

		if(this.selectOfficeCd != null){
			this.selectKarteType = this.hmma01709Logic.selectKarteType(this.getHansokuUserDto().getCompanyCd(), this.selectOfficeCd);
		}

		if(this.selectOfficeCd != null && this.selectTermId != null && this.selectReservationCd != null){
			KarteDto karte = this.hmma01709Logic.selectKarte(this.getHansokuUserDto().getCompanyCd(), this.selectOfficeCd, this.selectTermId, this.selectReservationCd);
			if(karte == null)return;
			this.selectReservationDate = karte.getReservationDate();
			this.selectReservationDateYear = GrDate.timestampToStr(this.selectReservationDate, "yyyy");
			this.selectReservationDateMonth = GrDate.timestampToStr(this.selectReservationDate, "MM");
			this.selectReservationDateDay = GrDate.timestampToStr(this.selectReservationDate, "dd");
			this.selectReservationDateWeek = GrDate.getDayOfWeek(this.selectReservationDate);
			this.selectReservationOfName = karte.getOfName();
			this.selectImageServerSaveFlag = karte.isImageServerSaveFlag();
			this.selectImagePath1 = karte.getImagePath1();
			this.selectImagePath2 = karte.getImagePath2();
			this.selectImagePath3 = karte.getImagePath3();
			this.selectImagePath4 = karte.getImagePath4();
			this.selectImage1LiveMembersDispFlag = karte.isImage1LiveMembersDispFlag();
			this.selectImage2LiveMembersDispFlag = karte.isImage2LiveMembersDispFlag();
			this.selectImage3LiveMembersDispFlag = karte.isImage3LiveMembersDispFlag();
			this.selectImage4LiveMembersDispFlag = karte.isImage4LiveMembersDispFlag();
			this.selectMemoText = this.hmma01709Logic.replaceNewLineToBrTag(karte.getMemoText());
			this.selectKyaSex  = karte.getKyaSex();
			this.selectKarteFeatureBeautyDiagnosisItems = this.hmma01709Logic.selectKarteFeatureBeautyDiagnosis(this.getHansokuUserDto().getCompanyCd(), this.selectOfficeCd, this.selectTermId, this.selectReservationCd);
			//カスタマイズ有りのときカルテパス取得
			if(isKarteDispCountFlag()){
				//カルテ画像一覧情報をリストで取得
				this.karteImgInfoList = hmma01709Logic.getKarteImgInfo(karte, this.hansokuUserDto.getCompanyCd());
				//カルテ画像のパスの一覧を取得
				this.karteImgCstItemsItems = hmma01709Logic.getKarteImgPathList(karteImgInfoList);
			}
		}

	}

	/**
	 * ページ遷移操作情報セット
	 */
	private void settingPageNumInfo() {
		this.page = this.page01709 == null ? 0 : this.page01709;
		this.clkPrevFlg = this.clkPrevFlg01709 == null ? false : this.clkPrevFlg01709;
		this.clkNextFlg = this.clkNextFlg01709 == null ? false : this.clkNextFlg01709;
		this.clkLastFlg = this.clkLastFlg01709 == null ? false : this.clkLastFlg01709;
		this.lastPageNum = this.lastPageNum01709 == null ? 0 : this.lastPageNum01709;

		this.page01709 = null;
		this.clkPrevFlg01709 = null;
		this.clkNextFlg01709 = null;
		this.clkLastFlg01709 = null;
		this.lastPageNum01709 = null;
	}
	/**
	 * ページ番号ゲッター
	 */
	@Override
	public void setPageNum(int pageNum){
		this.pageNum01709 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum(){
		return this.pageNum01709;
	}
	/**
	 * １ページのデータ表示件数設定
	 */
	@Override
	public String getPageLimit() {
		return "30";
	}

	/**
	 * 顧客グループタブ項目
	 * @return
	 */
	public Class<?> doHmma01793() {

		if (kokyakuKanriGroupDtoItems != null && kokyakuKanriGroupDtoItems.size() > 0) {
        	selKokyakuGroupCode = kokyakuKanriGroupDtoItems.get(kokyakuKanriGroupDtoIndex).getKokyakuGroupCode();
    		return Hmma01793Page.class;
		} else {
			return null;
		}
	}

	/**
	 * 施術履歴画面へ遷移
	 * @return
	 */
	public Class<?> doHmma01797() {

		this.hmma01797BackPage = Hmma01709Page.class;
		return Hmma01797Page.class;
	}

	/**
	 * notNullフラグセット
	 */
	public void notNulFlgSet(){

		//当社担当名
		if(!GrStr.isBlank(this.haUserName)){
			this.haUserNameDspFlg = true;
		}else{
			this.haUserNameDspFlg = false;
		}
		//フリガナ
		if(!GrStr.isBlank(this.kyaFurigana)){
			this.kyaFuriganaDspFlg = true;
		}else{
			this.kyaFuriganaDspFlg = false;
		}
		//性別
		if(!GrStr.isBlank(this.kyaSexDsp)){
			this.kyaSexDspFlg = true;
		}else{
			this.kyaSexDspFlg = false;
		}
		//血液型
		if(!GrStr.isBlank(this.kyaBtypeDsp)){
			this.kyaBtypeDspFlg = true;
		}else{
			this.kyaBtypeDspFlg = false;
		}
		//生年月日
		if(null != this.kyaBirthday){
			this.kyaBirthdayDspFlg = true;
		}else{
			this.kyaBirthdayDspFlg = false;
		}
		//年代
		if(!GrStr.isBlank(this.kyaNendaiDsp)){
			this.kyaNendaiDspFlg = true;
		}else{
			this.kyaNendaiDspFlg = false;
		}
		//会員番号
		if(!GrStr.isBlank(this.kyaPublicKaiinNo)){
			this.kyaKaiinNoDspFlg = true;
		}else{
			this.kyaKaiinNoDspFlg = false;
		}
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		this.serchReservation(false);
		return null;
	}

	/**
	 * 年が変更されたとき
	 * @return
	 */
	public Class<?> doYearChange() {
		this.serchReservation(true);
		return null;
	}

	/**
	 * 店舗が変更されたとき
	 * @return
	 */
	public Class<?> doOfficeChange() {
		this.serchReservation(true);
		return null;
	}

	/**
	 * 予約が選択されたとき
	 * @return
	 */
	public Class<?> doSelectReservation(){
		ReservationDto selectReservation = this.reservationItems.get(this.reservationIndex);
		this.selectOfficeCd = selectReservation.getOfficeCd();
		this.selectTermId = selectReservation.getTermId();
		this.selectReservationCd = selectReservation.getReservationCd();
		this.serchKarte();
		return null;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 権限設定
	 */
	public void setAuthority(){

		super.setAuthority();

		this.salesDspFlg = true;

		this.posUsed = true;

		if (this.posUsed) {
			// 全件数取得
			int salesCnt = this.hmma01709Logic.getSalesAllCount(this.hansokuUserDto.getCompanyCd(), this.kyaDtoForUpd
					.getKyaKaiinNo());
			if (salesCnt == 0) {
				this.salesDspFlg = false;
			}

		} else {

			// 件数が0の場合は出さない
			int count = this.hmma01709Logic.getKarteCuount(this.hansokuUserDto.getCompanyCd(), this.kyaDtoForUpd
					.getKyaKaiinNo());

			if (count == 0) {
				this.salesDspFlg = false;
			}
		}

	}

	/*----------------------------------------------*/
	/* プロパティ								　　*/
	/*----------------------------------------------*/

	/**
	 * 顧客グループタブオンクリックイベント
	 * @return
	 */
	public String getkokyakuGroupTubOnclick() {

		//自画面以外はオンクリック可能
		if (selKokyakuGroupCode != null && kokyakuKanriGroupDtoItems != null && kokyakuKanriGroupDtoItems.size() > 0) {

        	Integer tubKGrpCd = kokyakuKanriGroupDtoItems.get(kokyakuKanriGroupDtoIndex).getKokyakuGroupCode();
			if (tubKGrpCd.compareTo(selKokyakuGroupCode) == 0) {
				return "";
			}
		}
		return 	"linkSubmit('includeChildBody:hmma01709Form:kokyakuKanriGroupDtoItems:" + this.kokyakuKanriGroupDtoIndex + ":doHmma01793');";
	}

	/**
	 * 顧客グループタブ選択の有無表示
	 * @return
	 */
	public String getkokyakuGroupTubClass() {

		//自画面の場合タブの色を変える
		if (selKokyakuGroupCode != null && kokyakuKanriGroupDtoItems != null && kokyakuKanriGroupDtoItems.size() > 0) {

        	Integer tubKGrpCd = kokyakuKanriGroupDtoItems.get(kokyakuKanriGroupDtoIndex).getKokyakuGroupCode();
			if (tubKGrpCd.compareTo(selKokyakuGroupCode) == 0) {
				return "stay";
			}
		}
		return "";
	}

	/**
	 * 顧客名の有無
	 * @return
	 */
	public boolean isNullNameValue() {

		if (GrStr.isBlank(kyaName)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 会員番号の有無
	 * @return
	 */
	public boolean isBlankKyaKaiinNo() {

		if (GrStr.isBlank(this.kyaPublicKaiinNo)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * ページ一覧があるか
	 * @return
	 */
	public boolean isPageTransition(){
		return this.pageItems != null && this.pageItems.size() > 0;
	}

	/**
	 * カルテが選択されているか？（予約が一件も無い人がこの画面にくると開くものが無い）
	 * @return
	 */
	public boolean isSelectKarte(){
		return this.selectOfficeCd != null && this.selectTermId != null && this.selectReservationCd != null;
	}

	/**
	 * 特徴のtr開始タグ
	 * @return
	 */
	public String getSelectKarteFeatureTrOpenTag(){
		//奇数行の場合はtrの開始タグを表示する
		if((this.selectKarteFeatureBeautyDiagnosisIndex + 1) % 2 == 0){
			return "";
		}else{
			return "<tr>";
		}
	}

	/**
	 * 特徴のtr終了タグ
	 * @return
	 */
	public String getSelectKarteFeatureTrCloseTag(){
		//最後の場合か偶数行の場合はtr終了タグを表示する
		if(this.selectKarteFeatureBeautyDiagnosisIndex == this.selectKarteFeatureBeautyDiagnosisItems.size() - 1){
			return "</tr>";
		}else if((this.selectKarteFeatureBeautyDiagnosisIndex + 1) % 2 == 0){
			return "</tr>";
		}else{
			return "";
		}
	}

	/**
	 * 電子カルテ(iOS版)のカスタマイズが入っているか
	 * カスタマイズが入っている場合true
	 *
	 */
	public boolean isKarteDispCountFlag(){
		//パラメータの有無と数値チェック
		String karteImgCtPrm = this.hmCommonLogic.getStrParam(this.hansokuUserDto.getCompanyCd(), null, "karte.imeges.count");
		if(karteImgCtPrm != null || NumberUtils.isNumber(karteImgCtPrm)){
			return true;
		}else{
			return false;
		}
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getReservationRowStyleClass() {

		ReservationDto reservation = this.reservationItems.get(this.reservationIndex);
		if(reservation.getOfficeCd().equals(this.selectOfficeCd)
				&& reservation.getTermId().equals(this.selectTermId)
				&& reservation.getReservationCd().equals(this.selectReservationCd)){
			return "apit_list_box_stay";
		}

		return (this.reservationIndex + 1) % 2 == 0 ? "apit_list_box_gray" : "apit_list_box_wihte";
	}

	/**
	 * 予約一覧のオンクリック
	 * @return
	 */
	public String getReservationRowOnclick(){
		return "linkSubmit('includeChildBody:hmma01709Form:reservationItems:" + Integer.valueOf(this.reservationIndex).toString() + ":doSelectReservation');";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage017('01709','doMoveSelfPage',0,false,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage017('01709','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0);";
	}

	/**
	 * カルテ画像1
	 * @return
	 */
	public String getSelectImage1Src(){

		if(!(this.selectOfficeCd != null && this.selectTermId != null && this.selectReservationCd != null))return "";

		return this.hmma01709Logic.getImage(this.getHansokuUserDto().getCompanyCd(), this.selectOfficeCd, this.selectImageServerSaveFlag, this.selectImagePath1, this.selectKarteType, this.selectKyaSex, 1);

	}

	/**
	 * カルテ画像2
	 * @return
	 */
	public String getSelectImage2Src(){

		if(!(this.selectOfficeCd != null && this.selectTermId != null && this.selectReservationCd != null))return "";

		return this.hmma01709Logic.getImage(this.getHansokuUserDto().getCompanyCd(), this.selectOfficeCd, this.selectImageServerSaveFlag, this.selectImagePath2, this.selectKarteType, this.selectKyaSex, 2);

	}

	/**
	 * カルテ画像3
	 * @return
	 */
	public String getSelectImage3Src(){

		if(!(this.selectOfficeCd != null && this.selectTermId != null && this.selectReservationCd != null))return "";

		return this.hmma01709Logic.getImage(this.getHansokuUserDto().getCompanyCd(), this.selectOfficeCd, this.selectImageServerSaveFlag, this.selectImagePath3, this.selectKarteType, this.selectKyaSex, 3);

	}

	/**
	 * カルテ画像4
	 * @return
	 */
	public String getSelectImage4Src(){

		if(!(this.selectOfficeCd != null && this.selectTermId != null && this.selectReservationCd != null))return "";

		return this.hmma01709Logic.getImage(this.getHansokuUserDto().getCompanyCd(), this.selectOfficeCd, this.selectImageServerSaveFlag, this.selectImagePath4, this.selectKarteType, this.selectKyaSex, 4);

	}

	/**
	 * カルテ画像取得(カスタマイズ有り)
	 * @return
	 */
	public String getSelectKarteImgCstSrc(){
		if(!(this.selectOfficeCd != null && this.selectTermId != null && this.selectReservationCd != null))return "";
		return this.hmma01709Logic.getImage(this.getHansokuUserDto().getCompanyCd(), this.selectOfficeCd, this.selectImageServerSaveFlag,
				karteImgCstItemsItems.get(karteImgCstItemsIndex).get(karteImgCstIndex), this.selectKarteType, this.selectKyaSex, 4*(karteImgCstItemsIndex+1)-(4-(karteImgCstIndex+1)));
	}

	/**
	 * LM表示フラグにより、share画像の表示可否
	 * @return
	 */
	public boolean isSelectImageCstLiveMembersDispFlag(){
		HashMap<String, Object> map = karteImgInfoList.get(4*(karteImgCstItemsIndex+1)-(4-(karteImgCstIndex+1))-1);
		return (Boolean) map.get("dispFlag");
	}


}

