/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmma/hmma001/Hmma00113Page.java,v 1.7 2010/08/11 09:48:43 shimajiri Exp $
 * VERSION   : $Revision: 1.7 $
 * DATE      : $Date: 2010/08/11 09:48:43 $
 * HISTORY   :
 * COPYRIGHT : Copyright 2009 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmma.hmma001;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.teeda.extension.annotation.convert.TextareaSeparatorCharacterConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.PageMoveDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.util.GrStr;

/**
 * 店舗グループ一覧（管理者）
 * @author kakuta
 *
 */
public class Hmma00113Page extends Hmma001Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma00113Logic hmma00113Logic;

	/**
	 * 所属店舗グループNO
	 */
	@SubapplicationScope
	public Integer syozokuGroupNo;

	/**
	 * 所属店舗グループ名
	 */
	@PageScope
	public String syozokuGroupName;

	/**
	 * 上位店舗グループNO
	 */
	@SubapplicationScope
	public Integer upperGroupNo;

	/**
	 * 店舗グループ一覧のインデックス
	 */
	@PageScope
	public int tenpoGroupIndex;

	/**
	 * 店舗グループNO
	 */
	@SubapplicationScope
	public Integer tenpoGroupNo;

	/**
	 * 表示順
	 */
	@PageScope
	@Required(target="doUpdate")
	@LongRange(minimum = 0, maximum = 999, target="doUpdate")
	public Integer dspOrder;

	/**
	 * 説明
	 */
	@PageScope
	@TextareaSeparatorCharacterConverter
	public String note;

	/**
	 * 店舗グループ名
	 */
	@PageScope
	public String tenpoGroupName;

	/**
	 * １ページのデータ件数リスト
	 */
	@PageScope
	public List<FormListDto> pageLimit00113Items;

	/**
	 * １ページのデータ件数リスト value
	 */
	@PageScope
	public String value;

	/**
	 * １ページのデータ件数リストインデックス
	 */
	@PageScope
	public int pageLimit00113Index;

	/**
	 * 削除済み店舗グループ（メッセージ表示用）
	 */
	@SubapplicationScope
	public String deletedTenpoGroup;

/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	/**
	 * ページ番号リスト項目（ページ番号）
	 */
	@SubapplicationScope
	public Integer page00113;

	/**
	 * 最終ページクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkLastFlg00113;

	/**
	 * 最終ページ番号
	 */
	@SubapplicationScope
	public Integer lastPageNum00113;

	/**
	 * 前へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkPrevFlg00113;

	/**
	 * 次へクリックフラグ
	 */
	@SubapplicationScope
	public Boolean clkNextFlg00113;

	/**
	 * ページ番号
	 */
	@SubapplicationScope
	public int pageNum00113;

	/**
	 * １ページのデータ表示件数
	 */
	@SubapplicationScope
	public String pageLimit00113;

	/**
	 * 所属店舗グループNO（初期値）
	 * @author shimajiri;2010/08/10
	 */
	@SubapplicationScope
	public Integer syozokuGroupNoPara;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//１ページのデータ件数リストの設定
		this.pageLimit00113Items =
			this.hmCommonLogic.getFormList(null, HmConst.HCD_LISTNUM_CD);

		if(this.previousViewId.indexOf("hmma00100") >= 0){
			this.syozokuGroupNoPara = this.syozokuGroupNo;
		}
		TenpoGroupDto tgdto = tenpoGroupDao.selectById(this.syozokuGroupNo);

		this.syozokuGroupName = tgdto.getTenpoGroupName();

		this.serch(false);

		if(!GrStr.isBlank(this.deletedTenpoGroup)){
			List<Object> olist = new ArrayList<Object>();
			olist.add(this.deletedTenpoGroup);
			FacesMessageUtil.addInfoMessage("Iapp1014", olist.toArray());
			this.deletedTenpoGroup = null;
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

		// レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}

	/**
	 * 店舗グループ一覧取得処理
	 * @param  initPageFlg : 初期ページフラグ（1ページ目を表示する場合にtrueを指定）
	 * @return
	 */
	private void serch(final boolean initPageFlg){

		// ページ遷移操作情報セット
		this.settingPageNumInfo();

		// 全件数取得
		this.allDataCnt =
			this.tenpoGroupDao.selectGroupCntByCompanyCd(
					this.hansokuUserDto.getCompanyCd(),
					this.syozokuGroupNo);

		// ページ遷移情報を設定
		this.setPageMoveInfo(initPageFlg);

		// ユーザ一覧の取得（ページ単位）
		this.tenpoGroupItems = this.hmma00113Logic.selectTenpoGroup(this);

	}

	/**
	 * ページ遷移操作情報セット
	 *
	 */
	private void settingPageNumInfo() {

		this.page = this.page00113 == null ? 0 : this.page00113;
		this.clkPrevFlg = this.clkPrevFlg00113 == null ? false : this.clkPrevFlg00113;
		this.clkNextFlg = this.clkNextFlg00113 == null ? false : this.clkNextFlg00113;
		this.clkLastFlg = this.clkLastFlg00113 == null ? false : this.clkLastFlg00113;
		this.lastPageNum = this.lastPageNum00113 == null ? 0 : this.lastPageNum00113;

		this.page00113 = null;
		this.clkPrevFlg00113 = null;
		this.clkNextFlg00113 = null;
		this.clkLastFlg00113 = null;
		this.lastPageNum00113 = null;
	}

	/**
	 * 店舗グループ削除処理
	 * @return
	 */
	public Class<?> doDelete() throws IOException {

		if( null == this.tenpoGroupItems.get( tenpoGroupIndex ) ) {
			return null;
		}

		//削除する店舗グループ取得
		TenpoGroupDto tgDto = this.tenpoGroupItems.get( tenpoGroupIndex );

		//店舗グループ削除
		List<TenpoGroupDto> deletedList = this.tenpoGroupLogic.tenpoGroupDelete(tgDto.getTenpoGroupNo());

		//削除済み店舗グループをメッセージに設定
		String deletedTenpoGroup = "";
		for(int index = deletedList.size() - 1 ; index >= 0 ; index--){
			if(!(index == deletedList.size() - 1))deletedTenpoGroup += ",";
			deletedTenpoGroup += "［" + deletedList.get(index).getTenpoGroupName() + "］";
		}

		List<Object> olist = new ArrayList<Object>();
		olist.add(deletedTenpoGroup);
		FacesMessageUtil.addInfoMessage("Iapp1014", olist.toArray());

		// 再検索 ※削除ボタン押下時は常に1ページ目を表示。
		this.serch(true);

		return null;
	}

	/**
	 * 初期表示に戻す
	 * @author shimajiri;2010/08/09
	 * @return
	 */
	public Class<?> doAllSelect(){
		//
		this.syozokuGroupNo = this.syozokuGroupNoPara;

		TenpoGroupDto tgdto = this.tenpoGroupDao.selectById(this.syozokuGroupNo);

		this.syozokuGroupName = tgdto.getTenpoGroupName();

		this.serch(false);

		return null;
	}

	/**
	 * 親店舗グループ
	 * @author shimajiri;2010/08/10
	 * @return
	 */
	public Class<?> doPreTenGro(){

		//
		this.syozokuGroupNo = this.upperGroupNo;
		// 店舗グループ検索
		TenpoGroupDto tgdto = this.tenpoGroupDao.selectById(this.syozokuGroupNo);
		//
		this.syozokuGroupName = tgdto.getTenpoGroupName();

		this.upperGroupNo = tgdto.getOyaTenpoGroupNo();

		this.serch(false);

		return null;
	}
/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/
	/**
	 * ユーザ一覧画面への遷移
	 * @return
	 */
	public Class<?> doHmma00100() {

		return Hmma00100Page.class;
	}

	/**
	 * 上位店舗グループにより遷移先を変更する。<br/>
	 * <br/>
	 * 上位店舗グループあり：店舗グループ一覧画面への遷移<br/>
	 * 上位店舗グループなし：ユーザ一覧画面への遷移<br/>
	 * @return
	 */
	public Class<?> doBackPage() {

		if( this.upperGroupNo != null ) {

			this.syozokuGroupNo = this.upperGroupNo;

			TenpoGroupDto tgdto = tenpoGroupDao.selectById(this.syozokuGroupNo);
			this.upperGroupNo = tgdto.getOyaTenpoGroupNo();

			//店舗グループ一覧画面への遷移
			return Hmma00113Page.class;
		} else {
			//ユーザ一覧画面への遷移
			return Hmma00100Page.class;
		}
	}

	/**
	 * 登録画面への遷移
	 * @return
	 */
	public Class<?> doHmma00115() {

		this.tenpoGroupNo = null;

		return Hmma00115Page.class;
	}

	/**
	 * 編集画面への遷移
	 * @return
	 */
	public Class<?> doHmma00116() {

		if( null == this.tenpoGroupItems.get( tenpoGroupIndex ) ) {
			return null;
		}

		TenpoGroupDto tgDto =
			this.tenpoGroupItems.get( tenpoGroupIndex );

		this.tenpoGroupNo = tgDto.getTenpoGroupNo();

		// 既に存在しないユーザの場合はnullpointerをthrowする。
		// （削除後にブラウザの戻るボタン等で戻り、画面には表示されているがデータは無い場合等）
		TenpoGroupDto dto =
			this.tenpoGroupDao.selectById( this.tenpoGroupNo );
		if( null == dto ) {
			throw new NullPointerException();
		}

		return Hmma00116Page.class;
	}

	/**
	 * 自画面内ページ遷移
	 * @return
	 */
	public Class<?> doMoveSelfPage() {
		return Hmma00113Page.class;
	}

	/**
	 * 検索ボタン処理
	 */
	public Class<?> doSerch() {

		// データ検索 ※検索ボタン押下時は常に1ページ目を表示。
		this.serch(true);

		return null;
	}

	/**
	 * 表示件数選択項目 表示設定
	 * @return
	 */
	public String getPageLimitListClass() {

		FormListDto formListDto =
			this.pageLimit00113Items.get( this.pageLimit00113Index );

		if( null == this.pageLimit00113 ) {
			return "";
		}

		if( Integer.parseInt( this.pageLimit00113 ) == Integer.parseInt( formListDto.getValue() ) ) {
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

		return 	"linkSubmit('includeChildBody:hmma00113Form:pageLimit00113Items:" + this.pageLimit00113Index + ":doSelectPageLimit');";
	}

	/**
	 * 表示件数選択時処理
	 *
	 */
	public Class<?> doSelectPageLimit() throws IOException {

		FormListDto formListDto =
			this.pageLimit00113Items.get( this.pageLimit00113Index );

		this.pageLimit00113 = formListDto.getValue();

		//再検索
		this.serch(true);

		return null;
	}

	/**
	 * 更新
	 * @return
	 */
	public Class<?> doUpdate() {

		for (TenpoGroupDto tgDto: this.tenpoGroupItems) {
			if (!tgDto.getDspOrder().equals(tgDto.getDspOrderBackup())) {
				//更新
				this.hmma00113Logic.update(tgDto, this.getHansokuUserDto());
			}
		}
		this.serch(false);
		return null;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getTenpoGroupRowStyleClass() {
		return (this.tenpoGroupIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * 編集ボタンの活性・不活性
	 * @return
	 */
	public boolean getdoHmma00116Disabled() {

		TenpoGroupDto tgDto =
			 this.tenpoGroupItems.get( this.tenpoGroupIndex );

		if( tgDto.getTenpoGroupKbn() != null ) {

			return true;
		}

		return false;
	}

	/**
	 * 編集リンクボタンの活性・不活性
	 * @return
	 */
	public boolean getdoHmma00116LinkDisabled() {

		return getdoHmma00116Disabled();
	}

	/**
	 * 編集リンクボタンのオンクリックイベント
	 * @return
	 */
	public String getDoHmma00116LinkOnclick() {
		return "linkSubmit('includeChildBody:hmma00113Form:tenpoGroupItems:" + this.tenpoGroupIndex + ":doHmma00116');";
	}

	/**
	 * 削除ボタンの活性・不活性
	 * @return
	 */
	public boolean getdoDeleteDisabled() {

		TenpoGroupDto tgDto =
			 this.tenpoGroupItems.get( this.tenpoGroupIndex );

		if( tgDto.getTenpoGroupKbn() != null ) {

			return true;
		}

		return false;
	}

	/**
	 * 削除リンクボタンの活性・不活性
	 * @return
	 */
	public boolean getdoDeleteLinkDisabled() {

		return getdoDeleteDisabled();
	}

	/**
	 * 削除リンクボタンのオンクリックイベント
	 * @return
	 */
	public String getDoDeleteLinkOnclick() {
		return "linkSubmit('includeChildBody:hmma00113Form:tenpoGroupItems:" + this.tenpoGroupIndex + ":doDelete');";
	}

	/**
	 * 編集ボタンの活性・不活性
	 * @return
	 */
	public String getgoHmma00113Href() {

		TenpoGroupDto tgDto =
			 this.tenpoGroupItems.get( this.tenpoGroupIndex );

		return "hmma00113.html?syozokuGroupNo=" + tgDto.getTenpoGroupNo() + "&upperGroupNo=" + tgDto.getOyaTenpoGroupNo();
	}

	/**
	/**
	 * ページ遷移リンク(画面上部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksTopOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage001('00113','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage001('00113','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面下部) ページ番号のオンクリックイベント
	 * @return
	 */
	public String getpageNumLinksBottomOnclick() {

		if( null == this.pageItems || 0 == this.pageItems.size() ) {
			return "movePage001('00113','doMoveSelfPage',0,false,false,false,0)";
		}

		PageMoveDto pageMoveDto =
			this.pageItems.get( this.pageIndex );

		return "movePage001('00113','doMoveSelfPage'," + pageMoveDto.getPage() + ",false,false,false,0)";
	}

	/**
	 * ページ遷移リンク(画面上部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksTopOnclick() {

		return "movePage001('00113','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 * ページ遷移リンク(画面下部) 最後のページへのリンク オンクリックイベント
	 * @return
	 */
	public String getlastPageLinksBottomOnclick() {

		return "movePage001('00113','doMoveSelfPage',0,false,false,true," + this.lastPageNum + ")";
	}

	/**
	 *
	 * @author shimajiri;2010/08/11
	 * @return
	 */
	public boolean isoyaTgBtn(){
		return this.upperGroupNo == null ? false:true;
	}

/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/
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
		this.pageNum00113 = pageNum;
	}
	/**
	 * ページ番号セッター
	 */
    @Override
	public int getPageNum(){
		return this.pageNum00113;
	}

	/**
	 * １ページのデータ表示件数設定
	 * ※画面子クラスで実装する
	 */
    @Override
	public String getPageLimit() {

		return this.pageLimit00113;
	}

	/**
	 * １ページのデータ表示件数取得
	 * ※画面子クラスで実装する
	 */
    @Override
	public void setPageLimit(String pageLimit) {
		this.pageLimit00113 = pageLimit;
	}

	/**
	 * 最上位の店舗グループ
	 */
	public boolean isRootBackPage() {

		if (this.syozokuGroupNo != null && this.syozokuGroupNo.equals(this.hansokuUserDto.getTenpoGroupNo())) {
			return true;
		}
		return false;
	}

	/**
	 * 最上位の店舗グループではない
	 */
	public boolean isNotRootBackPage() {

		return !isRootBackPage();
	}
}
