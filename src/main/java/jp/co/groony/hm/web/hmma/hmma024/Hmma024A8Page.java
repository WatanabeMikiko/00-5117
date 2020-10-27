package jp.co.groony.hm.web.hmma.hmma024;

import java.io.IOException;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.GoodsReservationDatetimeTempDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 商品予約可能日時登録 Pageクラス
 * @author kakuta
 */
public class Hmma024A8Page extends Hmma024Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	
	/*----------------------------------------------*/
	/* 追加項目										*/
	/*----------------------------------------------*/
	/**
	 * 商品Id
	 */
	@PageScope
	@Required(target="doInsert")
	public String insGoodsId;
	/**
	 * 店舗グループ(単独店舗)
	 */
	@PageScope
	@Required
	public Integer insTenpoGroup;
	/**
	 * 店舗グループリスト
	 */
	@PageScope
	@Required
	public List<FormListDto> insTenpoGroupItems;
	/**
	 * 毎週
	 */
	@PageScope
	public boolean insWeeklyFlg;
	/**
	 * 第1週
	 */
	@PageScope
	public boolean insFirstFlg;
	/**
	 * 第2週
	 */
	@PageScope
	public boolean insSecondFlg;
	/**
	 * 第3週
	 */
	@PageScope
	public boolean insThirdFlg;
	/**
	 * 第4週
	 */
	@PageScope
	public boolean insFourthFlg;
	/**
	 * 第5週
	 */
	@PageScope
	public boolean insFifthFlg;
	/**
	 * 月曜
	 */
	@PageScope
	public boolean insMonday;
	/**
	 * 火曜
	 */
	@PageScope
	public boolean insTuesday;
	/**
	 * 水曜
	 */
	@PageScope
	public boolean insWednesday;
	/**
	 * 木曜
	 */
	@PageScope
	public boolean insThursday;
	/**
	 * 金曜
	 */
	@PageScope
	public boolean insFriday;
	/**
	 * 土曜
	 */
	@PageScope
	public boolean insSaturday;
	/**
	 * 日曜
	 */
	@PageScope
	public boolean insSunday;
	/**
	 * 開始時刻(時)
	 */
	@PageScope
	@Required(target="doInsert")
	public String insStartHour;
	/**
	 * 開始時刻(分)
	 */
	@PageScope
	@Required(target="doInsert")
	public String insStartMinute;
	/**
	 * 終了時刻(時)
	 */
	@PageScope
	@Required(target="doInsert")
	public String insEndHour;
	/**
	 * 終了時刻(分)
	 */
	@PageScope
	@Required(target="doInsert")
	public String insEndMinute;
	/**
	 * 期間(開始日付)
	 */
	@PageScope
	@Required(target="doInsert")
	public Timestamp insGrdDateStart;
	/**
	 * 期間(終了日付)
	 */
	@PageScope
	@Required(target="doInsert")
	public Timestamp insGrdDateEnd;

	/*----------------------------------------------*/
	/* 検索項目										*/
	/*----------------------------------------------*/
	/**
	 * 商品Id
	 */
	@PageScope
	public String schGoodsName;
	/**
	 * 店舗コード
	 */
	@PageScope
	public Integer schOfficeCd;
	/**
	 * 店舗コードリスト
	 */
	@PageScope
	public List<FormListDto> schOfficeCdItems;
	
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 一覧											*/
	/*----------------------------------------------*/
	/**
	 * 削除チェック
	 */
	@PageScope
	public boolean delchk;
	/**
	 * 商品予約可能日時No
	 */
	@PageScope
	public Integer grdNo;
	/**
	 * 店舗
	 */
	@PageScope
	public String ofName;
	/**
	 * 表示用店舗
	 */
	@PageScope
	public String ofNameDisp;
	/**
	 * 日付
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Timestamp grdDate;
	/**
	 * 開始時刻
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp grdStartTime;
	/**
	 * 終了時刻
	 */
	@PageScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp grdEndTime;
	/**
	 * 商品グループ
	 */
	@PageScope
	public String goodsGroupName;
	/**
	 * 商品
	 */
	@PageScope
	public String gdsGoodsName;
	/*----------------------------------------------*/
	/* 選択商品										*/
	/*----------------------------------------------*/
	/**
	 * 公開商品コード
	 */
	@PageScope
	public String insPublicGoodsCd;
	/**
	 * 商品グループ
	 */
	@PageScope
	public String insGoodsGroupName;
	/**
	 * 商品名
	 */
	@PageScope
	public String insGoodsName;
	/**
	 * 価格
	 */
	@NumberConverter(pattern="#,##0;▲#,##0")
	@PageScope
	public Integer insGoodsPrice;
	/**
	 * 商品金額フラグ（true：一括、false：店舗ごと）
	 */
	@PageScope
	public boolean insGoodsPriceFlg;
	/**
	 * 金額手動入力フラグ（ture：入力、false：固定）
	 */
	@PageScope
	public boolean insPriceInputFlg;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 開始時刻(時)リスト
	 */
	@PageScope
	public List<FormListDto> insStartHourItems;
	/**
	 * 開始時刻(分)リスト
	 */
	@PageScope
	public List<FormListDto> insStartMinuteItems;
	/**
	 * 終了時刻(時)リスト
	 */
	@PageScope
	public List<FormListDto> insEndHourItems;
	/**
	 * 終了時刻(分)リスト
	 */
	@PageScope
	public List<FormListDto> insEndMinuteItems;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 商品予約可能日時テンポラリリスト
	 */
	@PageScope
	public List<GoodsReservationDatetimeTempDto> goodsReservationDatetimeTempItems;
	/**
	 * 商品予約可能日時テンポラリインデックス
	 */
	@PageScope
	public int goodsReservationDatetimeTempIndex;
	/**
	 * 開始時刻・終了時刻リスト
	 */
	@PageScope
	public List<GrdTimeDto> grdTimeItems;
	/**
	 * 開始時刻・終了時刻インデックス
	 */
	@PageScope
	public int grdTimeIndex;

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号
	 */
	@SubapplicationScope
	public int pageNum024A8;
	/**
	 * １ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit024A8;
	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit024A8Items;
	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit024A8Index;
	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page024A8;
	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg024A8;
	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum024A8;
	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg024A8;
	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg024A8;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma024A8Logic hmma024A8Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma024A8";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class initialize() throws Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		//商品予約可能日時テンポラリ作成
		this.hmma024A8Logic.makeGoodsReservationDatetimeTemp(this);
		
		this.grdTimeItems = new ArrayList<GrdTimeDto>();
		this.grdTimeItems.add(new GrdTimeDto());
		
		this.insStartHourItems = this.hmma024A8Logic.getHourList();
		this.insStartMinuteItems = this.hmma024A8Logic.getMinList();
		this.insEndHourItems = this.hmma024A8Logic.getHourList();
		this.insEndMinuteItems = this.hmma024A8Logic.getMinList();

		return null;
	}

	/**
	 * @return
	 * @throws IOException
	 */
	public Class prerender() throws IOException {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();

		//１ページのデータ件数リストの設定
		if(null == this.pageLimit024A8Items){
			this.pageLimit024A8Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);
		}

		//店舗リストの設定
		if(null == this.insTenpoGroupItems){
			//店舗の取得
			this.insTenpoGroupItems = 
				this.tenpoGroupLogic.getTenpoGroupLis(
						this.getHansokuUserDto().getCompanyCd(),	//会社コード
						this.getHansokuUserDto().getHaUserId(),		//販促ユーザＩＤ
						false,										//所属権限グループ表示
						false, 										//権限内店舗グループ表示
						true);										//権限内単独店舗表示
			this.insTenpoGroupItems.add(0, new FormListDto("一括", "0"));
		}

		//店舗リストの設定
		if(null == this.schOfficeCdItems){
			//店舗の取得
			this.schOfficeCdItems = 
				this.hmma024A8Logic.getSchOfficeList(this.getHansokuUserDto().getCompanyCd());
		}

		if(null == this.goodsReservationDatetimeTempItems){
			//商品予約可能日時検索
			this.serch(false);
		}

		return null;
	}

	/**
	 * 検索一覧取得処理
	 * @author kakuta
	 * 
	 * @param initPageFlg
	 */
	private void serch(boolean initPageFlg) {

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		this.allDataCnt = this.hmma024A8Logic.selectGoodsReservationDatetimeTempCount(this);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// 一覧の取得（ページ単位）
		this.goodsReservationDatetimeTempItems = this.hmma024A8Logic.selectGoodsReservationDatetimeTempList(this);
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page024A8 == null ? 0 : this.page024A8;
		this.clkPrevFlg = this.clkPrevFlg024A8 == null ? false : this.clkPrevFlg024A8;
		this.clkNextFlg = this.clkNextFlg024A8 == null ? false : this.clkNextFlg024A8;
		this.clkLastFlg = this.clkLastFlg024A8 == null ? false : this.clkLastFlg024A8;
		this.lastPageNum = this.lastPageNum024A8 == null ? 0 : this.lastPageNum024A8;

		this.page024A8 = null;
		this.clkPrevFlg024A8 = null;
		this.clkNextFlg024A8 = null;
		this.clkLastFlg024A8 = null;
		this.lastPageNum024A8 = null;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class doMoveSelfPage() {
		
		//検索
		this.serch(false);
		
		return null;
	}

	/**
	 * 追加
	 * @return
	 * @throws ParseException 
	 */
	public Class doInsert() throws ParseException {
		
		this.hmma024A8Logic.addGoodsReservationDatetimeTemp(this);
		
		//商品予約可能日時検索
		this.serch(true);
		
		return null;
	}

	/**
	 * 削除
	 * @return
	 */
	public Class doDelete() {

		this.hmma024A8Logic.deleteGoodsReservationDatetimeTemp(this);
		
		//商品予約可能日時検索
		this.serch(true);
		
		return null;
	}

	/**
	 * 検索
	 * @return
	 */
	public Class doSerch() {

		//商品予約可能日時検索
		this.serch(true);
		
		return null;
	}

	/**
	 * 保存
	 * @return
	 */
	public Class doSave() {

		this.hmma024A8Logic.saveGoodsReservationDatetime(this);
		
		//商品予約可能日時検索
		this.serch(true);
		
		return null;
	}
	
	/**
	 * 開始・終了時刻 追加
	 * @return
	 */
	public Class doAddTime() {

		this.grdTimeItems.add(new GrdTimeDto());

		return null;
	}
	
	/**
	 * 開始・終了時刻 削除
	 * @return
	 */
	public Class doDelTime() {

		this.grdTimeItems.remove(this.grdTimeIndex);

		return null;
	}
	
	/**
	 * 選択した商品の商品コード・商品グループ・商品名・価格を設定
	 * @return
	 */
	public Class doInsGoodsSet() {

		if(!GrStr.isBlank(this.insGoodsId)){
			GoodsDto gDto = this.hmma024A8Logic.selectGoods(this.getHansokuUserDto().getCompanyCd(), this.insGoodsId);
			if(gDto != null){
				this.insGoodsId = gDto.getGdsGoodsId();
				this.insPublicGoodsCd = gDto.getGdsPublicGoodsCd();
				this.insGoodsGroupName = gDto.getGdsGoodsGroupName();
				this.insGoodsName = gDto.getGdsGoodsName();

				if(HmConst.REGISTER_ALL.equals(gDto.getGdsGoodsPriceFlg())){
					this.insGoodsPriceFlg = true;
					this.insGoodsPrice = gDto.getGddGoodsPrice();
					this.insPriceInputFlg = gDto.isGddPriceInputFlg();
				}else{
					this.insGoodsPriceFlg = false;
				}
			}
		}

		return null;
	}

	/**
	 * 商品金額詳細にonclickイベントを設定
	 * @return
	 */
	public String getDoHmma02616Onclick() {

		return "callHmma02616('" + this.insGoodsId+ "');";
	}

	/**
	 * ページ番号ゲッター
	 */
    @Override
	public void setPageNum(int pageNum){
		this.pageNum024A8 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum024A8;
	}
	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit024A8;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit024A8 = pageLimit;
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma024A8Form:pageLimit024A8Items:" + this.pageLimit024A8Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit024A8Items.get( this.pageLimit024A8Index );

		this.pageLimit024A8 = formListDto.getValue();

		//再検索
		this.serch(true);

		return null;
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage024A8('024A8','doMoveSelfPage',0,false,false,0);";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage024A8('024A8','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,0);";
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit024A8Items.get( this.pageLimit024A8Index );

		if( null == this.pageLimit024A8 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit024A8 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}
	
	/**
	 * 
	 * @author kakuta
	 * 
	 * @return
	 */
	public String getGoodsReservationDatetimeTempRowClass() {
		return (goodsReservationDatetimeTempIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
	}
	
	/**
	 * 
	 * @author kakuta
	 * 
	 * @return
	 */
	public String getSelectGoodsStyle() {
		return (GrStr.isBlank(insGoodsId)) ? "display: none;" : "display: table-cell;";
	}
}
