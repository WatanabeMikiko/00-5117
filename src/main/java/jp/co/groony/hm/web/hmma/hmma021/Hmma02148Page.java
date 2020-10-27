/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma021;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.HashMap;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 予約変更履歴
 *
 * @author ikemoto
 */
public class Hmma02148Page extends Hmma021Page{

	/**
	 * 画面ロジック
	 */
	public Hmma02148Logic hmma02148Logic;
	/**
	 * 検索条件 予約日
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp scOpenDateIns;

	/**
	 * 予約日 表示用
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp labelreservationDate;

	/**
	 * 所属グループ名
	 */
	@SubapplicationScope
	public String syozokuTenpoGroupName;

	/**
	 * 選択店舗（オフィスコード）（営業設定からの引き継ぎ用）
	 */
	@SubapplicationScope
	public Integer selectOffice;


	/**
	 * 予約変更履歴リスト
	 */
	@PageScope
	public List<UpdHistoryDto> updHistoryDtoItems;
	@PageScope
	public int updHistoryDtoIndex;


	/**
	 * 更新日時
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp updDate;

	/**
	 * 更新ユーザ名
	 */
	@PageScope
	public String updUserName;

	/**
	 * 予約番号
	 */
	@PageScope
	public Long reservationCd;

	/**
	 * 操作端末
	 */
	@PageScope
	public String operationTermId;

	/**
	 * 予約日時
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy年M月d日")
	public Timestamp reservationDate;
	@PageScope
	@TimestampConverter(pattern="H時mm分")
	public Timestamp reservationStartTime;
	@PageScope
	@TimestampConverter(pattern="H時mm分")
	public Timestamp reservationEndTime;

	/**
	 * 変更予約日時 変更前
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy年M月d日")
	public Timestamp reservationDatePre;
	@PageScope
	@TimestampConverter(pattern="H時mm分")
	public Timestamp reservationStartTimePre;
	@PageScope
	@TimestampConverter(pattern="H時mm分")
	public Timestamp reservationEndTimePre;

	/**
	 * 顧客名
	 */
	@PageScope
	public String kyaName;

	/**
	 * 施術担当者
	 */
	@PageScope
	public String tantouName;
	/* #2825 予約変更履歴のデフォルト表示化 ryu_noguchi add start */
	/**
	 * 施術担当者　変更前
	 */
	@PageScope
	public String tantouNamePre;

	/* #2825 予約変更履歴のデフォルト表示化 ryu_noguchi add end   */

	/**
	 * 予約サービス
	 * goods
	 * price
	 * amount
	 */
	@PageScope
	public List<HashMap<String, String>> serviceMapItems;
	@PageScope
	public int serviceMapIndex;

	/**
	 * 予約コースチケット
	 * goods
	 * ope
	 */
	@PageScope
	public List<HashMap<String, String>> courceMapItems;
	@PageScope
	public int courceMapIndex;


	/**
	 * 追加 予約サービス
	 * goods
	 * price
	 * amount
	 */
	@PageScope
	public List<HashMap<String, String>> addServiceMapItems;
	@PageScope
	public int addServiceMapIndex;

	/**
	 * 削除 予約サービス
	 * goods
	 * price
	 * amount
	 */
	@PageScope
	public List<HashMap<String, String>> delServiceMapItems;
	@PageScope
	public int delServiceMapIndex;

	/**
	 * 変更 予約サービス
	 * goods_pre
	 * price_pre
	 * amount_pre
	 * goods
	 * price
	 * amount
	 */
	@PageScope
	public List<HashMap<String, String>> updServiceMapItems;
	@PageScope
	public int updServiceMapIndex;

	/**
	 * 追加 予約コースチケット
	 * goods
	 * ope
	 */
	@PageScope
	public List<HashMap<String, String>> addCourceMapItems;
	@PageScope
	public int addCourceMapIndex;

	/**
	 * 削除 予約コースチケット
	 * goods
	 * ope
	 */
	@PageScope
	public List<HashMap<String, String>> delCourceMapItems;
	@PageScope
	public int delCourceMapIndex;

	/**
	 * 検索条件 スタッフリスト
	 */
	@PageScope
	public List<FormListDto> scTantouItems;
	@SubapplicationScope
	public String scTantou;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 会社コード 検索条件 スタッフ取得用
	 */
	@PageScope
	public Integer ajaxCompanyCd;

	/**
	 * 店舗コード 検索条件 スタッフ取得用
	 */
	@PageScope
	public Integer ajaxOfficeCd;

	/**
	 * 予約日 検索条件 スタッフ取得用 YYYYMMDD
	 */
	@PageScope
	public String ajaxReservationDate;

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page02148;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg02148;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum02148;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg02148;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg02148;

	/**
	 * 店舗グループ一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum02148;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit02148Items;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * １ページのデータ件数リストインデックス
	 */
	@PageScope
	public int pageLimit02148Index;

	/**
	 * 店舗グループ一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit02148;

	/**
	 * 一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType02148;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() throws Exception{
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		//所属店舗グループ設定
		this.syozokuTenpoGroupName =
			this.hmma02148Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		//店舗グループセット
		this.initTenpoGroup(false);

		// 単独店舗グループ（選択店舗がある場合、その店舗を選択状態にする）
		if(this.selectOffice != null){
			this.schTenpoGroup = this.tenpoGroupLogic.tenpoGroupNo(this.selectOffice,this.getHansokuUserDto().getCompanyCd()).toString();
		}

		//予約日の初期値
		if (this.scOpenDateIns == null) {
			this.scOpenDateIns = GrDate.getSysTimestamp();
		}

		//ソート初期値
		if (this.sortType02148 == null) {
			this.sortType02148 = HmConst.SORT_REGDATE_DESC;
		}

		this.search(false);

		return null;
	}
	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		if(this.isTenpo()){

			//選択店舗グループ名取得
			this.selectTenpoGroupName =
				this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup)).getTenpoGroupName();

		}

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
	 * 店舗切り替えボタン表示可否
	 * @return 単独店舗権限以外表示
	 */
	public boolean getTenpoGroup(){

		if( !HmConst.TENPO_GROUP_KBN_ONE.equals(this.kengenTenpoGroupKbn) ){
			//表示
			return true;
		}else{
			//非表示
			return false;
		}

	}

	/**
	 * 検索
	 *
	 * @return
	 */
	public Class doSearch() {

		//検索日付がなければエラー
		if (this.scOpenDateIns == null) {
			throw new SRuntimeException("Iapp1237");
		}

		this.search(true);

		return null;
	}

	private void search(final boolean initPageFlg) {

		if (GrStr.isBlank(this.scTantou)) {
			this.scTantou = null;
		}

		//１ページのデータ件数リスト（プルダウン）の設定
		this.pageLimit02148Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		this.ajaxCompanyCd = this.getHansokuUserDto().getCompanyCd();
		this.ajaxOfficeCd = officeCd;
		this.ajaxReservationDate = GrDate.timestampToStr(this.scOpenDateIns, "yyyyMMdd");

		//履歴件数
		this.allDataCnt = this.hmma02148Logic.getgetReservationChangeLogCnt(this.getHansokuUserDto().getCompanyCd(),officeCd, this.scOpenDateIns, this.scTantou);

		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		//履歴取得
		this.updHistoryDtoItems = this.hmma02148Logic.getReservationChangeLog(this.getHansokuUserDto().getCompanyCd(),officeCd, this.scOpenDateIns, this.scTantou,
				this.dispCntFrom-1, this.dispCntTo-this.dispCntFrom+1, this.sortType02148);

		//検索条件 スタッフ
		this.scTantouItems = this.ajaxChangeTantouList();

		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		if (this.scOpenDateIns != null) {
			this.labelreservationDate = this.scOpenDateIns;
		} else {
			this.labelreservationDate = null;
		}
	}

	/**
	 * 選択店舗変更
	 * @return
	 */
	public Class doChangeOffice(){

		return this.doSearch();
	}

	/**
	 * 変更日の新しい順
	 * @return
	 */
	public Class<?> doSortDateDesc() throws Exception {

		this.sortType02148 = HmConst.SORT_REGDATE_DESC;
		return this.doSearch();
	}

	/**
	 * 古い順
	 * @return
	 */
	public Class<?> doSortDateAsc() throws Exception {

		this.sortType02148 = HmConst.SORT_REGDATE_ASC;
		return this.doSearch();
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		return Hmma02148Page.class;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page02148 == null ? 0 : this.page02148;
		this.clkPrevFlg = this.clkPrevFlg02148 == null ? false : this.clkPrevFlg02148;
		this.clkNextFlg = this.clkNextFlg02148 == null ? false : this.clkNextFlg02148;
		this.clkLastFlg = this.clkLastFlg02148 == null ? false : this.clkLastFlg02148;
		this.lastPageNum = this.lastPageNum02148 == null ? 0 : this.lastPageNum02148;

		this.page02148 = null;
		this.clkPrevFlg02148 = null;
		this.clkNextFlg02148 = null;
		this.clkLastFlg02148 = null;
		this.lastPageNum02148 = null;
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage021('02148','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage021('02148','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}


	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit02148Items.get( this.pageLimit02148Index );

		if( null == this.pageLimit02148 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit02148 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit02148Items.get( this.pageLimit02148Index );

		this.pageLimit02148 = formListDto.getValue();

		//再検索
		this.search(true);

		return null;
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma02148Form:pageLimit02148Items:" + this.pageLimit02148Index + ":doSelectPageLimit');";
	}

	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum02148 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum02148;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit02148;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit02148 = pageLimit;
	}

	/**
	 * 新規登録
	 * @return
	 */
	public boolean isNew() {
		return (1 == this.updHistoryDtoItems.get(this.updHistoryDtoIndex).getOperationKbn());
	}

	/**
	 * 変更
	 * @return
	 */
	public boolean isUpdate() {
		return (2 == this.updHistoryDtoItems.get(this.updHistoryDtoIndex).getOperationKbn());
	}

	/**
	 * 削除
	 * @return
	 */
	public boolean isDelete() {
		return (3 == this.updHistoryDtoItems.get(this.updHistoryDtoIndex).getOperationKbn());
	}

	/**
	 * 変更者アイコン
	 *
	 * @return
	 */
	public String getupdUserGenIconSrc() {
		if (HmConst.SEX_MAN.equals(this.updHistoryDtoItems.get(this.updHistoryDtoIndex).getUpdUserGen())) {
			return "../../../img/hmma/icon/bis_man.png";
		} else if (HmConst.SEX_WOMAN.equals(this.updHistoryDtoItems.get(this.updHistoryDtoIndex).getUpdUserGen())) {
			return "../../../img/hmma/icon/bis_women.png";
		} else {
			return "../../../img/hmma/icon/bis_other.png";
		}
	}

	/**
	 * 予約サービス 商品
	 */
	public String getserviceMapGoods() {
		return this.serviceMapItems.get(this.serviceMapIndex).get(UpdHistoryDto.GOODS);
	}

	/**
	 * 予約サービス 金額
	 */
	public String getserviceMapPrice() {
		return this.serviceMapItems.get(this.serviceMapIndex).get(UpdHistoryDto.PRICE);
	}
	public boolean isNumericServiceMapPrice() {
		return GrStr.isNumeric(this.getserviceMapPrice().replaceAll(",", ""));
	}

	/**
	 * 予約サービス 数量
	 */
	public String getserviceMapAmount() {
		return this.serviceMapItems.get(this.serviceMapIndex).get(UpdHistoryDto.AMOUNT);
	}

	/**
	 * 予約コースチケット 商品
	 */
	public String getcourceMapGoods() {
		return this.courceMapItems.get(this.courceMapIndex).get(UpdHistoryDto.GOODS);
	}

	/**
	 * 予約コースチケット 施術
	 */
	public String getcourceMapOpe() {
		return this.courceMapItems.get(this.courceMapIndex).get(UpdHistoryDto.OPE);
	}

	/**
	 * 予約日時の変更あり
	 *
	 * @return
	 */
	public boolean isChangeDateTime() {
		UpdHistoryDto updHistoryDto = this.updHistoryDtoItems.get(this.updHistoryDtoIndex);
		return (updHistoryDto.getReservationDatePre() != null && updHistoryDto.getReservationStartTimePre() != null && updHistoryDto.getReservationEndTimePre() != null);
	}
	/* #2825 予約変更履歴のデフォルト表示化 ryu_noguchi add start */
	/**
	 * 予約担当者変更あり
	 */
	public boolean isChangeTantou() {

		return this.updHistoryDtoItems.get(this.updHistoryDtoIndex).isChange_tantou_flg();
		//return (this.updHistoryDtoItems.get(this.updHistoryDtoIndex).getTantouNamePre() != null);
	}
	/* #2825 予約変更履歴のデフォルト表示化 ryu_noguchi add end   */
	/**
	 * 追加サービスあり
	 *
	 * @return
	 */
	public boolean isAddSrv() {
		return (this.updHistoryDtoItems.get(this.updHistoryDtoIndex).getAddServiceMapItems() != null && this.updHistoryDtoItems.get(this.updHistoryDtoIndex).getAddServiceMapItems().size() > 0);
	}

	/**
	 * 削除サービスあり
	 *
	 * @return
	 */
	public boolean isDelSrv() {
		return (this.updHistoryDtoItems.get(this.updHistoryDtoIndex).getDelServiceMapItems() != null && this.updHistoryDtoItems.get(this.updHistoryDtoIndex).getDelServiceMapItems().size() > 0);
	}

	/**
	 * 変更サービスあり
	 *
	 * @return
	 */
	public boolean isUpdSrv() {
		return (this.updHistoryDtoItems.get(this.updHistoryDtoIndex).getUpdServiceMapItems() != null && this.updHistoryDtoItems.get(this.updHistoryDtoIndex).getUpdServiceMapItems().size() > 0);
	}

	/**
	 * 予約サービス 追加 商品
	 */
	public String getaddServiceMapGoods() {
		return this.addServiceMapItems.get(this.addServiceMapIndex).get(UpdHistoryDto.GOODS);
	}

	/**
	 * 予約サービス 追加 金額
	 */
	public String getaddServiceMapPrice() {
		return this.addServiceMapItems.get(this.addServiceMapIndex).get(UpdHistoryDto.PRICE);
	}
	public boolean isNumericAddServiceMapPrice() {
		return GrStr.isNumeric(this.getaddServiceMapPrice().replaceAll(",", ""));
	}

	/**
	 * 予約サービス 追加 数量
	 */
	public String getaddServiceMapAmount() {
		return this.addServiceMapItems.get(this.addServiceMapIndex).get(UpdHistoryDto.AMOUNT);
	}

	/**
	 * 予約サービス 削除 商品
	 */
	public String getdelServiceMapGoods() {
		return this.delServiceMapItems.get(this.delServiceMapIndex).get(UpdHistoryDto.GOODS);
	}

	/**
	 * 予約サービス 削除 金額
	 */
	public String getdelServiceMapPrice() {
		return this.delServiceMapItems.get(this.delServiceMapIndex).get(UpdHistoryDto.PRICE);
	}
	public boolean isNumericDelServiceMapPrice() {
		return GrStr.isNumeric(this.getdelServiceMapPrice().replaceAll(",", ""));
	}

	/**
	 * 予約サービス 削除 数量
	 */
	public String getdelServiceMapAmount() {
		return this.delServiceMapItems.get(this.delServiceMapIndex).get(UpdHistoryDto.AMOUNT);
	}

	/**
	 * 予約サービス 変更前 商品
	 */
	public String getupdPreServiceMapGoods() {
		return this.updServiceMapItems.get(this.updServiceMapIndex).get(UpdHistoryDto.GOODS_PRE);
	}

	/**
	 * 予約サービス 変更前 金額
	 */
	public String getupdPreServiceMapPrice() {
		return this.updServiceMapItems.get(this.updServiceMapIndex).get(UpdHistoryDto.PRICE_PRE);
	}
	public boolean isNumericUpdPreServiceMapPrice() {
		return GrStr.isNumeric(this.getupdPreServiceMapPrice().replaceAll(",", ""));
	}

	/**
	 * 予約サービス 削除前 数量
	 */
	public String getupdPreServiceMapAmount() {
		return this.updServiceMapItems.get(this.updServiceMapIndex).get(UpdHistoryDto.AMOUNT_PRE);
	}

	/**
	 * 予約サービス 変更後 商品
	 */
	public String getupdServiceMapGoods() {
		return this.updServiceMapItems.get(this.updServiceMapIndex).get(UpdHistoryDto.GOODS);
	}

	/**
	 * 予約サービス 変更後 金額
	 */
	public String getupdServiceMapPrice() {
		return this.updServiceMapItems.get(this.updServiceMapIndex).get(UpdHistoryDto.PRICE);
	}
	public boolean isNumericUpdServiceMapPrice() {
		return GrStr.isNumeric(this.getupdServiceMapPrice().replaceAll(",", ""));
	}

	/**
	 * 予約サービス 削除後 数量
	 */
	public String getupdServiceMapAmount() {
		return this.updServiceMapItems.get(this.updServiceMapIndex).get(UpdHistoryDto.AMOUNT);
	}

	/**
	 * 追加コースチケットあり
	 *
	 * @return
	 */
	public boolean isAddCource() {
		return (this.updHistoryDtoItems.get(this.updHistoryDtoIndex).getAddCourceMapItems() != null && this.updHistoryDtoItems.get(this.updHistoryDtoIndex).getAddCourceMapItems().size() > 0);
	}

	/**
	 * 削除コースチケットあり
	 *
	 * @return
	 */
	public boolean isDelCource() {
		return (this.updHistoryDtoItems.get(this.updHistoryDtoIndex).getDelCourceMapItems() != null && this.updHistoryDtoItems.get(this.updHistoryDtoIndex).getDelCourceMapItems().size() > 0);
	}

	/**
	 * 予約コースチケット 追加 商品
	 */
	public String getaddCourceMapGoods() {
		return this.addCourceMapItems.get(this.addCourceMapIndex).get(UpdHistoryDto.GOODS);
	}

	/**
	 * 予約コースチケット 追加 施術
	 */
	public String getaddCourceMapOpe() {
		return this.addCourceMapItems.get(this.addCourceMapIndex).get(UpdHistoryDto.OPE);
	}

	/**
	 * 予約コースチケット 削除 商品
	 */
	public String getdelCourceMapGoods() {
		return this.delCourceMapItems.get(this.delCourceMapIndex).get(UpdHistoryDto.GOODS);
	}

	/**
	 * 予約コースチケット 削除 施術
	 */
	public String getdelCourceMapOpe() {
		return this.delCourceMapItems.get(this.delCourceMapIndex).get(UpdHistoryDto.OPE);
	}

	/**
	 * 店舗、当時の担当者リストを取得
	 *
	 * @return
	 */
	public List<FormListDto> ajaxChangeTantouList() {
		return this.hmma02148Logic.getTantouList(this.ajaxCompanyCd, this.ajaxOfficeCd, this.ajaxReservationDate);
	}

	/**
	 * 結果の有無
	 * @return
	 */
	public boolean isExistresult() {
		return (this.allDataCnt > 0);
	}

	/**
	 * 新しい順選択表示
	 *
	 * @return
	 */
	public String getdoSortDateDescLinkClass() {
		if (HmConst.SORT_REGDATE_DESC.equals(this.sortType02148)) {
			return "selected";
		} else {
			return "";
		}
	}

	/**
	 * 古い順選択表示
	 *
	 * @return
	 */
	public String getdoSortDateAscLinkClass() {
		if (HmConst.SORT_REGDATE_ASC.equals(this.sortType02148)) {
			return "selected";
		} else {
			return "";
		}
	}
}
