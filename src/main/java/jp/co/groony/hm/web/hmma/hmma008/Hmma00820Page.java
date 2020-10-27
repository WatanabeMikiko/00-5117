package jp.co.groony.hm.web.hmma.hmma008;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.PrintUserDto;
import jp.co.groony.hm.dto.PrintUserSealDto;
import jp.co.groony.hm.dto.PrintUserTypeDto;
import jp.co.groony.util.GrStr;

/**
 * ユーザ定義用紙一覧
 * @author shirokawa
 */
public class Hmma00820Page extends Hmma008Page{

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * DMユーザ定義用紙一覧のIndex
	 */
	public int userPaperIndex;

	/**
	 * DMユーザ定義用紙一覧
	 */
	@PageScope
	public List<PrintUserDto> userPaperItems;

	/**
	 * DMユーザ定義用紙一覧項目（削除チェック）
	 */
	@PageScope
	public boolean delflg;

	/**
	 * メルマガ一覧項目（チェックボックスダミー）
	 */
	@PageScope
	public String dummyChk;

	/**
	 * DMユーザ定義用紙一覧項目（用紙名）
	 */
	@PageScope
	public String puName;

	/**
	 * DMユーザ定義用紙一覧項目（用紙サイズ縦）
	 */
	@SubapplicationScope
	@NumberConverter(pattern="###")
	public double putFormY;

	/**
	 * DMユーザ定義用紙一覧項目（用紙サイズ横）
	 */
	@SubapplicationScope
	@NumberConverter(pattern="###")
	public double putFormX;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit00820Items;

	/**
	 * １ページのデータ件数リスト インデックス
	 */
	@PageScope
	public int pageLimit00820Index;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 *
	 * @author shimajiri;2011/02/07
	 */
	public String labelCnt;
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public Hmma00820Logic hmma00820Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma008_hmma00820";

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page00820;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg00820;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum00820;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg00820;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg00820;

	/**
	 * DMユーザ定義用紙一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType00820;

	/**
	 * テンプレート一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit00820;

	/**
	 * DMユーザ定義用紙一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum00820;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 印刷の種類１
	 */
	@SubapplicationScope
	public String pRegType1;

	/**
	 * 印刷の種類２
	 */
	@SubapplicationScope
	public String pRegType2;

	/**
	 * 宛先住所テキスト開始位置
	 */
	@SubapplicationScope
	public String putAteAddTP;

	/**
	 * 宛先指名テキスト開始位置
	 */
	@SubapplicationScope
	public String putAteTP;

	/**
	 * 差出人住所テキスト開始位置
	 */
	@SubapplicationScope
	public String putSashiAddTP;

	/**
	 * 差出人氏名テキスト開始位置
	 */
	@SubapplicationScope
	public String putSashiTP;

	/**
	 * 用紙上余白
	 */
	@SubapplicationScope
	public float ueYohaku;

	/**
	 * 用紙左余白
	 */
	@SubapplicationScope
	public float hidariYohaku;

	/**
	 * シール横幅
	 */
	@SubapplicationScope
	public float sheYoko;

	/**
	 * シール縦幅
	 */
	@SubapplicationScope
	public float sheTate;

	/**
	 * 宛名シール横間隔
	 */
	@SubapplicationScope
	public float horizonSP;

	/**
	 * 宛名シール上下間隔
	 */
	@SubapplicationScope
	public float verticalSP;

	//用紙サイズ（縦）putFormY はリスト項目と兼用

	//用紙サイズ（横）putFormX はリスト項目と兼用

	/**
	 * 印刷の向き
	 */
	@SubapplicationScope
	public Boolean putPrintDest;

	/**
	 * テキストの向き
	 */
	@SubapplicationScope
	public Boolean putTextDest;

	/**
	 * 郵便番号枠
	 */
	@SubapplicationScope
	public String putAddWaku;

	/**
	 * ポストカード上部記載文字
	 */
	@SubapplicationScope
	public String putPostCardStr;

	/**
	 * 切手スペース
	 */
	@SubapplicationScope
	public Boolean putPostSp;

	/**
	 * 宛先
	 */
	@SubapplicationScope
	public Boolean putAtesaki;

	/**
	 * 差出人
	 */
	@SubapplicationScope
	public Boolean putSashi;

	/**
	 * フォント
	 */
	@SubapplicationScope
	public String putFont;

	/**
	 * 後納縦位置
	 */
	@SubapplicationScope
	public double putKouY;

	/**
	 * 後納横位置
	 */
	@SubapplicationScope
	public double putKouX;

	/**
	 * 郵便番号枠縦位置
	 */
	@SubapplicationScope
	public double putAddNoY;

	/**
	 * 郵便番号枠横位置
	 */
	@SubapplicationScope
	public double putAddNoX;

	/**
	 * 宛先縦位置
	 */
	@SubapplicationScope
	public double putAtesakiY;

	/**
	 * 宛先横位置
	 */
	@SubapplicationScope
	public double putAtesakiX;

	/**
	 * 宛先住所縦位置
	 */
	@SubapplicationScope
	public double putAtesakiAddY;

	/**
	 * 宛先住所横位置
	 */
	@SubapplicationScope
	public double putAtesakiAddX;

	/**
	 * 差出人縦位置
	 */
	@SubapplicationScope
	public double putSashiY;

	/**
	 * 差出人縦位置
	 */
	@SubapplicationScope
	public double putSashiX;

	/**
	 * 差出人住所縦位置
	 */
	@SubapplicationScope
	public double putSashiAddY;

	/**
	 * 差出人住所縦位置
	 */
	@SubapplicationScope
	public double putSashiAddX;

	/**
	 * 差出人郵便番号縦位置
	 */
	@SubapplicationScope
	public double putSashiAddNoY;

	/**
	 * 差出人郵便番号横位置
	 */
	@SubapplicationScope
	public double putSashiAddNoX;

	@SubapplicationScope
	public boolean fontStyle;

	/**
	 * 宛先郵便番号フォントサイズ
	 */
	@SubapplicationScope
	public BigDecimal putFontSizeAtePost;

	/**
	 * 宛先住所フォントサイズ
	 */
	@SubapplicationScope
	public BigDecimal putFontSizeAteAddress;

	/**
	 * 宛先氏名フォントサイズ
	 */
	@SubapplicationScope
	public BigDecimal putFontSizeAte;

	/**
	 * 差出人郵便番号フォントサイズ
	 */
	@SubapplicationScope
	public BigDecimal putFontSizeSashiPost;

	/**
	 * 差出人住所フォントサイズ
	 */
	@SubapplicationScope
	public BigDecimal putFontSizeSashiAddress;

	/**
	 * 差出人氏名フォントサイズ
	 */
	@SubapplicationScope
	public BigDecimal putFontSizeSashi;

	/**
	 * 後納縦位置
	 */
	@SubapplicationScope
	public float fputKouY;

	/**
	 * 後納横位置
	 */
	@SubapplicationScope
	public float fputKouX;

	/**
	 * 郵便番号枠縦位置
	 */
	@SubapplicationScope
	public float fputAddNoY;

	/**
	 * 郵便番号枠横位置
	 */
	@SubapplicationScope
	public float fputAddNoX;

	/**
	 * 宛先縦位置
	 */
	@SubapplicationScope
	public float fputAtesakiY;

	/**
	 * 宛先横位置
	 */
	@SubapplicationScope
	public float fputAtesakiX;

	/**
	 * 宛先住所縦位置
	 */
	@SubapplicationScope
	public float fputAtesakiAddY;

	/**
	 * 宛先住所横位置
	 */
	@SubapplicationScope
	public float fputAtesakiAddX;

	/**
	 * 差出人縦位置
	 */
	@SubapplicationScope
	public float fputSashiY;

	/**
	 * 差出人縦位置
	 */
	@SubapplicationScope
	public float fputSashiX;

	/**
	 * 差出人住所縦位置
	 */
	@SubapplicationScope
	public float fputSashiAddY;

	/**
	 * 差出人住所縦位置
	 */
	@SubapplicationScope
	public float fputSashiAddX;

	/**
	 * 差出人郵便番号縦位置
	 */
	@SubapplicationScope
	public float fputSashiAddNoY;

	/**
	 * 差出人郵便番号横位置
	 */
	@SubapplicationScope
	public float fputSashiAddNoX;

	/**
	 * 用紙サイズ（縦）
	 */
	@SubapplicationScope
	public float fputFormY;

	/**
	 * 用紙サイズ（横）
	 */
	@SubapplicationScope
	public float fputFormX;

	/**
	 * ラベルの数
	 */
	@SubapplicationScope
	public String dmLblCount;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//１ページのデータ件数リストの設定
		this.pageLimit00820Items = this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		//初期検索
		if(GrStr.isBlank(this.sortType00820)){
			//デフォルトソートは用紙名の昇順
			this.sortType00820 = HmConst.SORT_PUT_NAME_ASC;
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

		this.putSerch(false);

		//権限設定
		this.setAuthority(PAGE_ID);

		return null;
	}

	/**
	 * ユーザ定義用紙新規作成
	 * @return
	 */
	public Class<?> doHmma00821(){
		return Hmma00821Page.class;
	}

	/**
	 * DMユーザ定義用紙一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void putSerch(final boolean initPageFlg){

		//ページ遷移操作情報セット
		settingPageNumInfo();

		//全件数取得
		this.allDataCnt = this.hmma00820Logic.selectPutDataCnt(this.hansokuUserDto.getCompanyCd());

		//ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		//DMユーザ定義用紙一覧の取得（ページ単位）
		this.userPaperItems = this.hmma00820Logic.selectPutPage(this);

	}

	/**
	 * 削除ボタン処理
	 * @return
	 */
	public Class<?> doDelete() throws Exception {

		//データ削除
		int cnt = this.hmma00820Logic.deletePut(this.userPaperItems);
		List<Object> olist = new ArrayList<Object>();
		olist.add(cnt);
		FacesMessageUtil.addInfoMessage("Iapp0001", olist.toArray());

		return null;
	}

	/**
	 * デザイン編集画面へ遷移
	 * @return
	 */
	public Class<?> doEdit(){

		if("1".equals(this.userPaperItems.get(this.userPaperIndex).getSheetSpeciation())){

			PrintUserTypeDto printUserTypeDto = this.hmma00820Logic.getPrintUserType(this.hansokuUserDto.getCompanyCd(), this.userPaperItems.get(this.userPaperIndex).getPutNo());

			this.pRegType1 = HmConst.DM_USER_PAPER;
			this.pRegType2 = printUserTypeDto.getPutNo().toString();

			//裏面の場合、宛先なし、ポストカード上部記載文字をなし、切手スペースを無しに強制設定する
			if(HmConst.PRINT_USER_TYPE_PUT_TYPE_KBN_URA.equals(printUserTypeDto.getPutTypeKbn())){
				this.putAtesaki = false;
				this.putPostCardStr = "2";
				this.putPostSp = true;
			}

		}else{

			this.putAtesaki = true;
			this.putSashi = false;
			this.putPrintDest = false;
			this.putTextDest = false;
			this.putAddWaku = "2";
			this.putPostCardStr = "2";
			this.putPostSp = true;

			PrintUserSealDto printUserSealDto = this.hmma00820Logic.getPrintUserSeal(this.hansokuUserDto.getCompanyCd(), this.userPaperItems.get(this.userPaperIndex).getPutNo());

			this.pRegType1 = HmConst.DM_SHIIRU;
			this.pRegType2 = "u_" + printUserSealDto.getPusNo().toString();

		}

		this.firstFlg = true;

		return Hmma00802Page.class;
	}

	/**
	 * テンプレートデータ追加
	 * @return
	 */
	public Class<?> doInsertTtemplateData(){

		this.hmma00820Logic.insertTtemplateData(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getHaUserId());

		return null;
	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page00820 == null ? 0 : this.page00820;
		this.clkPrevFlg = this.clkPrevFlg00820 == null ? false : this.clkPrevFlg00820;
		this.clkNextFlg = this.clkNextFlg00820 == null ? false : this.clkNextFlg00820;
		this.clkLastFlg = this.clkLastFlg00820 == null ? false : this.clkLastFlg00820;
		this.lastPageNum = this.lastPageNum00820 == null ? 0 : this.lastPageNum00820;

		this.page00820 = null;
		this.clkPrevFlg00820 = null;
		this.clkNextFlg00820 = null;
		this.clkLastFlg00820 = null;
		this.lastPageNum00820 = null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit00820Items.get( this.pageLimit00820Index );

		if( null == this.pageLimit00820 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit00820 ) == Integer.parseInt( formListDto.getValue() ) ) {
			return "stay";
		} else {
			return "";
		}
	}

	/**
	 * 表示件数選択項目オンクリックイベント
	 * @return
	 */
	public String getDoSelectPageLimitLinksOnclick() {

		return 	"linkSubmit('includeChildBody:hmma00820Form:pageLimit00820Items:" + this.pageLimit00820Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit00820Items.get( this.pageLimit00820Index );

		this.pageLimit00820 = formListDto.getValue();

		//再検索
		this.putSerch(true);

		return null;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma00820Page.class;
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage008('00820','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage008('00820','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * 用紙名順序ソートボタン処理
	 * @return
	 */
	public Class<?> doPaperNameSort() {

		// データ検索
		this.sortType00820 = true == HmConst.SORT_PUT_NAME_ASC.equals( this.sortType00820 ) ? HmConst.SORT_PUT_NAME_DESC : HmConst.SORT_PUT_NAME_ASC;
		this.putSerch(true);	// ソートタイプが変更された場合は1ページ目表示

		return null;
	}

	/**
	 * 用紙名（昇順）ボタン 活性・不活性
	 * @return
	 */
	public String getDoPaperNameSortAscStyle(){

		return true == HmConst.SORT_PUT_NAME_ASC.equals( this.sortType00820 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * 用紙名（降順）ボタン 活性・不活性
	 * @return
	 */
	public String getDoPaperNameSortDescStyle(){

		return true == HmConst.SORT_PUT_NAME_DESC.equals( this.sortType00820 ) ? "display:inline;" : "display:none;";

	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * ページ番号ゲッター
	 */
	@Override
	public void setPageNum(int pageNum){
		this.pageNum00820 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
	@Override
	public int getPageNum(){
		return this.pageNum00820;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
	@Override
	public String getPageLimit() {

		return this.pageLimit00820;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
	@Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit00820 = pageLimit;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getPutrowStyleClass() {
		return (userPaperIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * 用紙種別
	 * @author shimajiri;2011/02/07
	 * @return
	 */
	public String getsheetSpeciationName(){
		String sheetSpeciation = this.userPaperItems.get(this.userPaperIndex).getSheetSpeciation();
		if(sheetSpeciation.equals("1")){
			if(HmConst.PRINT_USER_TYPE_PUT_TYPE_KBN_OMOTE.equals(this.userPaperItems.get(this.userPaperIndex).getPutTypeKbn())){
				return "宛名面（表面用）";
			}else if(HmConst.PRINT_USER_TYPE_PUT_TYPE_KBN_URA.equals(this.userPaperItems.get(this.userPaperIndex).getPutTypeKbn())){
				return "差出人面（裏面用）";
			}
			return "";
		}
		return "宛名シール";
	}

	/**
	 * 用紙サイズor枚数表示
	 * @author shimajiri;2011/02/07
	 * @return
	 */
	public boolean isputFormFlg(){
		String sheetSpeciation = this.userPaperItems.get(this.userPaperIndex).getSheetSpeciation();
		if(sheetSpeciation.equals("1")){

			return true;
		}
		return false;
	}

	/**
	 * 用紙名クリック
	 * @return
	 */
	public String getPuNameLinkOnclick(){
		return "linkSubmit('includeChildBody:hmma00820Form:userPaperItems:" + Integer.valueOf(this.userPaperIndex).toString() + ":doEdit');";
	}

	/**
	 * テーブルDTOからページ情報を設定する
	 */
	public void setPageInfo(PrintUserTypeDto dto){

		String strVar = "";

		this.putFormY = dto.getPutFormY(); 									//'用紙縦サイズ';
		strVar = String.valueOf(this.putFormY);
		this.fputFormY = Float.parseFloat(strVar);

		this.putFormX = dto.getPutFormX(); 									//'用紙横サイズ';
		strVar = String.valueOf(this.putFormX);
		this.fputFormX = Float.parseFloat(strVar);

		this.putPrintDest = dto.isPutPrintDest(); 							//'印刷向き';
		this.putTextDest = dto.isPutTextDest(); 								//'テキスト向き';
		this.putAddWaku = dto.getPutAddWaku(); 								//'郵便番号枠';
		this.putPostCardStr = dto.getPutPostCardStr(); 								//'ポストカード上部記載文字';
		this.putPostSp = dto.isPutPostSp(); 									//'切手スペース';
		this.putAtesaki = dto.isPutAtesaki(); 								//'宛先';
		this.putSashi = dto.isPutSashi(); 									//'差出人';

		this.putKouY = dto.getPutKouY(); 										//'後納縦位置';
		strVar = String.valueOf(this.putKouY);
		this.fputKouY = Float.parseFloat(strVar);

		this.putKouX = dto.getPutKouX(); 										//'後納横位置';
		strVar = String.valueOf(this.putKouX);
		this.fputKouX = Float.parseFloat(strVar);

		this.putAddNoY = dto.getPutAddNoY(); 									//'郵便番号縦位置';
		strVar = String.valueOf(this.putAddNoY);
		this.fputAddNoY = Float.parseFloat(strVar);

		this.putAddNoX = dto.getPutAddNoX(); 									//'郵便番号横位置';
		strVar = String.valueOf(this.putAddNoX);
		this.fputAddNoX = Float.parseFloat(strVar);

		this.putAtesakiY = dto.getPutAtesakiY(); 								//'宛先縦位置';
		strVar = String.valueOf(this.putAtesakiY);
		this.fputAtesakiY = Float.parseFloat(strVar);

		this.putAtesakiX = dto.getPutAtesakiX(); 								//'宛先横位置';
		strVar = String.valueOf(this.putAtesakiX);
		this.fputAtesakiX = Float.parseFloat(strVar);

		this.putAtesakiAddY = dto.getPutAtesakiAddY(); 								//'宛先住所縦位置';
		strVar = String.valueOf(this.putAtesakiAddY);
		this.fputAtesakiAddY = Float.parseFloat(strVar);

		this.putAtesakiAddX = dto.getPutAtesakiAddX(); 								//'宛先住所横位置';
		strVar = String.valueOf(this.putAtesakiAddX);
		this.fputAtesakiAddX = Float.parseFloat(strVar);

		this.putSashiY = dto.getPutSashiY(); 									//'差出人縦位置';
		strVar = String.valueOf(this.putSashiY);
		this.fputSashiY = Float.parseFloat(strVar);

		this.putSashiX = dto.getPutSashiX(); 									//'差出人横位置';
		strVar = String.valueOf(this.putSashiX);
		this.fputSashiX = Float.parseFloat(strVar);

		this.putSashiAddY = dto.getPutSashiAddY(); 									//'差出人住所縦位置';
		strVar = String.valueOf(this.putSashiAddY);
		this.fputSashiAddY = Float.parseFloat(strVar);

		this.putSashiAddX = dto.getPutSashiAddX(); 									//'差出人住所横位置';
		strVar = String.valueOf(this.putSashiAddX);
		this.fputSashiAddX = Float.parseFloat(strVar);

		this.putFont = dto.getPutFont(); 										//'フォント';
		this.putAteTP = dto.getPutAtesakiTextP(); 										//'宛名テキスト表示位置';
		this.putAteAddTP = dto.getPutAtesakiAddTextP(); 										//'宛名住所テキスト表示位置';
		this.putSashiTP = dto.getPutSashiTextP(); 										//'差出人テキスト表示位置';
		this.putSashiAddTP = dto.getPutSashiAddTextP(); 										//'差出人住所テキスト表示位置';

		this.putSashiAddNoX = dto.getPutSashiAddNoX();			//差出人郵便番号横位置
		strVar = String.valueOf(this.putSashiAddNoX);
		this.fputSashiAddNoX = Float.parseFloat(strVar);

		this.putSashiAddNoY = dto.getPutSashiAddNoY();			//差出人郵便番号横位置
		strVar = String.valueOf(this.putSashiAddNoY);
		this.fputSashiAddNoY = Float.parseFloat(strVar);

		this.putFontSizeAtePost = dto.getPutFontSizeAtePost();				//宛先郵便番号フォントサイズ
		this.putFontSizeAteAddress = dto.getPutFontSizeAteAddress();		//宛先住所フォントサイズ
		this.putFontSizeAte = dto.getPutFontSizeAte();						//宛先氏名フォントサイズ
		this.putFontSizeSashiPost = dto.getPutFontSizeSashiPost();			//差出人郵便番号フォントサイズ
		this.putFontSizeSashiAddress = dto.getPutFontSizeSashiAddress();	//差出人住所フォントサイズ
		this.putFontSizeSashi = dto.getPutFontSizeSashi();					//差出人氏名フォントサイズ
		this.fontStyle = dto.isPutFontStyle();								//フォント（太字）
	}

	/**
	 * テーブルDTOからページ情報を設定する
	 */
	public void setPageInfo(PrintUserSealDto dto){

		//用紙上余白
		this.ueYohaku = dto.getUeYohaku();
		//用紙左余白
		this.hidariYohaku = dto.getHidariYohaku();
		//シール横幅
		this.sheYoko = dto.getSheYoko();
		//シール縦幅
		this.sheTate = dto.getSheTate();
		//宛名シール横間隔
		this.horizonSP = dto.getHorizonSp();
		//宛名シール上下間隔
		this.verticalSP = dto.getVerticalSp();
		//シールレイアウト
		this.dmLblCount = dto.getLabelCnt().toString();
		//フォント
		this.putFont = dto.getPusFont();
		//フォント（太字）
		this.fontStyle = dto.isPusFontStyle();
		//宛名住所テキスト表示位置
		this.putAteAddTP = dto.getPusAtesakiAddTextP();
		//宛名テキスト表示位置
		this.putAteTP = dto.getPusAtesakiTextP();
		//宛先住所フォントサイズ
		this.putFontSizeAteAddress = dto.getPusFontSizeAteAddress();
		//宛先氏名フォントサイズ
		this.putFontSizeAte = dto.getPusFontSizeAte();
	}

}
