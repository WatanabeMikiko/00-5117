/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.sql.Date;
import java.text.ParseException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.KokyakuSKey;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.util.GrDate;

import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;


/**
 * 顧客管理－グループ企業追加ウインドウ（インライン） ページ
 * @author matuda
 *
 */
public class Hmma01740IfPage extends Hmma017Page {

/*----------------------------------------------*/
/* 親画面との連携項目							*/
/*----------------------------------------------*/	

	/**
	 * 詳細検索条件設定フラグ
	 */
	@SubapplicationScope
	public boolean syousaiFlg;	

	/**
	 * 詳細画面戻りフラグ(親画面での再検索制御)
	 */
	@SubapplicationScope
	public boolean syousaiBackFlg;	
	
//	//↓↓↓↓↓ページ遷移項目↓↓↓↓↓
//
//	/**
//	 * LlitBox戻りページ項目維持DTO
//	 */
//	@PageScope
//	public PageBackUpDto pageBackUpDto;
//	/**
//	 * ページ番号リスト
//	 */
//	@SubapplicationScope
//	public List<PageMoveDto> pageItems;
//	/**
//	 * ページ番号リスト項目（ページ番号）
//	 */
//	@SubapplicationScope
//	public int page;
//	/**
//	 * ページ番号リスト項目（現在表示中のページかどうかのフラグ）
//	 */
//	@SubapplicationScope
//	public boolean nowPageFlg;
//	/**
//	 * 最終ページクリックフラグ
//	 */
//	@SubapplicationScope
//	public boolean clkLastFlg;
//	/**
//	 * 最終ページ番号
//	 */
//	@SubapplicationScope
//	public int lastPageNum;
//	/**
//	 * 前へクリックフラグ
//	 */
//	@SubapplicationScope
//	public boolean clkPrevFlg;
//	/**
//	 * 次へクリックフラグ
//	 */
//	@SubapplicationScope
//	public boolean clkNextFlg;
//	/**
//	 * 前へブロッククリックフラグ
//	 */
//	@SubapplicationScope
//	public boolean clkPrevBlockFlg;
//	/**
//	 * 次へブロッククリックフラグ
//	 */
//	@SubapplicationScope
//	public boolean clkNextBlockFlg;
//	/**
//	 * 前へ表示用フラグ
//	 */
//	@SubapplicationScope
//	public boolean dspPrevFlg;
//	/**
//	 * 次へ表示用フラグ
//	 */
//	@SubapplicationScope
//	public boolean dspNextFlg;
//	/**
//	 * 前ページブロックへ表示用フラグ
//	 */
//	@SubapplicationScope
//	public boolean dspPrevBlockFlg;
//	/**
//	 * 次ページブロックへ表示用フラグ
//	 */
//	@SubapplicationScope
//	public boolean dspNextBlockFlg;
//	/**
//	 * データ全件数
//	 */
//	@SubapplicationScope
//	public int allDataCnt;
//	/**
//	 * ページ内の表示開始データカウント
//	 */
//	@SubapplicationScope
//	public int dispCntFrom;
//	/**
//	 * ページ内の表示終了データ番カウント
//	 */
//	@SubapplicationScope
//	public int dispCntTo;
//	/**
//	 * 1ページブロックのページ数
//	 */
//	@SubapplicationScope
//	public int pageBlockLimit;
//	
	//↑↑↑↑↑ページ遷移項目↑↑↑↑↑↑
	
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/	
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

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
	/**
	 * 会員番号（検索キー）
	 */
	@PageScope
	public String schKyaKaiinNo;
	/**
	 * 誕生日/設立日（検索キー）
	 */
	@PageScope
	@DateTimeConverter(pattern="yyyy/MM/dd", target="doInsert")
	public Date schKyaBirthday;
	/**
	 * 顧客電話番号1（市外局番）（検索キー）
	 */
	@PageScope
	public String schKyaTel1;
	/**
	 * 顧客電話番号2（市内局番）（検索キー）
	 */
	@PageScope
	public String schKyaTel2;
	/**
	 * 顧客電話番号3（加入者番号）（検索キー）
	 */
	@PageScope
	public String schKyaTel3;
	/**
	 * FAX番号1（市外局番）（検索キー）
	 */
	@PageScope
	public String schKyaFax1;
	/**
	 * FAX番号2（市外局番）（検索キー）
	 */
	@PageScope
	public String schKyaFax2;
	/**
	 * FAX番号2（市外局番）（検索キー）
	 */
	@PageScope
	public String schKyaFax3;
	/**
	 * 最新来店日From（検索キー）
	 */
	@PageScope
	@DateTimeConverter(pattern="yyyy/MM/dd", target="doInsert")
	public Date schKyaLastPurchaseDateFrom;
	/**
	 * 最新来店日To（検索キー）
	 */
	@PageScope
	@DateTimeConverter(pattern="yyyy/MM/dd", target="doInsert")
	public Date schKyaLastPurchaseDateTo;
	/**
	 * 職業コード：個人（検索キー）
	 */
	@PageScope
	public String schKyaSyokugyoCd;
	/**
	 * 業種コード：企業（検索キー）
	 */
	@PageScope
	public String schKyaGyosyuCd;
	/**
	 * 郵便番号1（検索キー）
	 */
	@PageScope
	public String schKyaPostNo1;
	/**
	 * 郵便番号2（検索キー）
	 */
	@PageScope
	public String schKyaPostNo2;
	/**
	 * 血液型:個人（検索キー）
	 */
	@PageScope
	public String schKyaBType;
	
/*----------------------------------------------*/
/* 画面制御					　　				*/
/*----------------------------------------------*/	
	/**
	 * 詳細検索条件更新有無
	 */
	@SubapplicationScope
	public boolean hmma01740updFlg;
	/**
	 * 顧客区分フラグ
	 */
	@PageScope
	public boolean kojinFlg;
	
/*----------------------------------------------*/
/* 呼出し親画面維持項目							*/
/*----------------------------------------------*/	
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	
	
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() throws ParseException {
		
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		//職業リストを取得
		this.schKyaSyokugyoCdItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_JOB_CD);
		//業種リストを取得
		this.schKyaGyosyuCdItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_GYOUSYU_CD);
		//血液型リストの設定
		this.schKyaBTypeItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_BTYPE_CD);

		//表示項目をセット
		this.setPageInfo();
		
		this.hmma01740updFlg = false;
		
//		this.pageSet();
		//詳細画面からの戻りフラグtrueセット
		this.syousaiBackFlg = true;
		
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
		return null;
	}

	/**
	 * 一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_017 )
	public Class doHmma01700() {
		
		//一覧画面に遷移
		return Hmma01700Page.class;
	}
	
	
	/**
	 * 検索条件セット
	 */
	public Class doInsert() {
		//画面入力項目セット
		this.skeySet();
		
		this.hmma01740updFlg = true;
		
		this.syousaiDsp();

		//一覧画面に遷移
		return Hmma01700Page.class;
		
	}
	
	/**
	 * 検索条件のクリア
	 * @return
	 */
	public Class doClear() {
		//検索条件クルア
		this.skeyClear();
		
		this.hmma01740updFlg = true;
		
		this.syousaiFlg = false;

		//一覧画面に遷移
		return Hmma01700Page.class;
	}
	
	/**
//	 * ページ維持項目セット
//	 */
//	public void pageSet(){
//		
//		this.pageItems = this.pageBackUpDto.getPageItems();
//		this.page = this.pageBackUpDto.getPage();
//		this.nowPageFlg = this.pageBackUpDto.isNowPageFlg();
//		this.clkLastFlg = this.pageBackUpDto.isClkLastFlg();
//		this.lastPageNum = this.pageBackUpDto.getLastPageNum();
//		this.clkPrevFlg = this.pageBackUpDto.isClkPrevFlg();
//		this.clkNextFlg = this.pageBackUpDto.isClkNextFlg();
//		this.clkPrevBlockFlg = this.pageBackUpDto.isClkPrevBlockFlg();
//		this.clkNextBlockFlg = this.pageBackUpDto.isClkNextBlockFlg();
//		this.dspPrevFlg = this.pageBackUpDto.isDspPrevFlg();
//		this.dspNextFlg = this.pageBackUpDto.isDspNextFlg();
//		this.dspPrevBlockFlg = this.pageBackUpDto.isDspPrevBlockFlg();
//		this.dspNextBlockFlg = this.pageBackUpDto.isDspNextBlockFlg();
//		this.allDataCnt = this.pageBackUpDto.getAllDataCnt();
//		this.dispCntFrom = this.pageBackUpDto.getDispCntFrom();
//		this.dispCntTo = this.pageBackUpDto.getDispCntTo();
//		this.pageBlockLimit = this.pageBackUpDto.getPageBlockLimit();
//		
//	}
	
	/**
	 * 検索条件を表示項目にセット
	 */
	public void setPageInfo() throws ParseException{
		
		this.schKyaKaiinNo = this.skey.getSchKyaKaiinNo();
		this.schKyaTel1 = this.skey.getSchKyaTel1();
		this.schKyaTel2 = this.skey.getSchKyaTel2();
		this.schKyaTel3 = this.skey.getSchKyaTel3();
		this.schKyaBirthday = this.skey.getSchKyaBirthday();
		this.schKyaLastPurchaseDateFrom = GrDate.strToDate3(this.skey.getSchKyaLastPurchaseDateFrom(),"yyyy/MM/dd");
		this.schKyaLastPurchaseDateTo = GrDate.strToDate3(this.skey.getSchKyaLastPurchaseDateTo(), "yyyy/MM/dd");
		this.schKyaFax1 = this.skey.getSchKyaFax1();
		this.schKyaFax2 = this.skey.getSchKyaFax2();
		this.schKyaFax3 = this.skey.getSchKyaFax3();
		this.schKyaSyokugyoCd = this.skey.getSchKyaSyokugyoCd();
		this.schKyaGyosyuCd = this.skey.getSchKyaGyosyuCd();
		this.schKyaPostNo1 = this.skey.getSchKyaPostNo1();
		this.schKyaPostNo2 = this.skey.getSchKyaPostNo2();
		this.schKyaBType = this.skey.getSchKyaBType();
		
	}
	
	/**
	 * 画面入力項目を親画面に引き継ぐ検索キーにセット
	 */
	public void skeySet(){
		
		this.skey.setSchKyaKaiinNo(this.schKyaKaiinNo);
		this.skey.setSchKyaTel1(this.schKyaTel1);
		this.skey.setSchKyaTel2(this.schKyaTel2);
		this.skey.setSchKyaTel3(this.schKyaTel3);
		this.skey.setSchKyaBirthday(this.schKyaBirthday);
		this.skey.setSchKyaLastPurchaseDateFrom(GrDate.dateToStr(this.schKyaLastPurchaseDateFrom,"yyyy/MM/dd"));
		this.skey.setSchKyaLastPurchaseDateTo(GrDate.dateToStr(this.schKyaLastPurchaseDateTo,"yyyy/MM/dd"));
		this.skey.setSchKyaFax1(this.schKyaFax1);
		this.skey.setSchKyaFax2(this.schKyaFax2);
		this.skey.setSchKyaFax3(this.schKyaFax3);
		this.skey.setSchKyaSyokugyoCd(this.schKyaSyokugyoCd);
		this.skey.setSchKyaGyosyuCd(this.schKyaGyosyuCd);
		this.skey.setSchKyaPostNo1(this.schKyaPostNo1);
		this.skey.setSchKyaPostNo2(this.schKyaPostNo2);
		this.skey.setSchKyaBType(this.schKyaBType);
	
	}

	/**
	 * 詳細検索条件解除
	 */
	public void skeyClear(){
		
		KokyakuSKey keyCl = new KokyakuSKey();
		
		this.skey.setSchKyaKaiinNo(keyCl.getSchKyaKaiinNo());
		this.skey.setSchKyaTel1(keyCl.getSchKyaTel1());
		this.skey.setSchKyaTel2(keyCl.getSchKyaTel2());
		this.skey.setSchKyaTel3(keyCl.getSchKyaTel3());
		this.skey.setSchKyaBirthday(keyCl.getSchKyaBirthday());
		this.skey.setSchKyaLastPurchaseDateFrom(keyCl.getSchKyaLastPurchaseDateFrom());
		this.skey.setSchKyaLastPurchaseDateTo(keyCl.getSchKyaLastPurchaseDateTo());
		this.skey.setSchKyaFax1(keyCl.getSchKyaFax1());
		this.skey.setSchKyaFax2(keyCl.getSchKyaFax2());
		this.skey.setSchKyaFax3(keyCl.getSchKyaFax3());
		this.skey.setSchKyaSyokugyoCd(keyCl.getSchKyaSyokugyoCd());
		this.skey.setSchKyaGyosyuCd(keyCl.getSchKyaGyosyuCd());
		this.skey.setSchKyaPostNo1(keyCl.getSchKyaPostNo1());
		this.skey.setSchKyaPostNo2(keyCl.getSchKyaPostNo2());
		this.skey.setSchKyaBType(keyCl.getSchKyaBType());
	
	}
	
	/**
	 * 詳細検索条件表示フラグ設定
	 */
	public void syousaiDsp(){
		
		if( null != this.skey.getSchKyaKaiinNo()
			|| null != this.skey.getSchKyaTel1()
			|| null != this.skey.getSchKyaTel2()
			|| null != this.skey.getSchKyaTel3()
			|| null != this.skey.getSchKyaBirthday()
			|| null != this.skey.getSchKyaLastPurchaseDateFrom()
			|| null != this.skey.getSchKyaLastPurchaseDateTo()
			|| null != this.skey.getSchKyaFax1()
			|| null != this.skey.getSchKyaFax2()
			|| null != this.skey.getSchKyaFax3()
			|| null != this.skey.getSchKyaSyokugyoCd()
			|| null != this.skey.getSchKyaGyosyuCd()
			|| null != this.skey.getSchKyaPostNo1()
			|| null != this.skey.getSchKyaPostNo2()
			|| null != this.skey.getSchKyaBType() ){
			this.syousaiFlg = true;
		}else{
			this.syousaiFlg = false;
		}
		
	}

	
	/*----------------------------------------------*/
	/* プロパティ									*/
	/*----------------------------------------------*/	
	
	
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMA_LAYOUT_HTML;
	}
}
