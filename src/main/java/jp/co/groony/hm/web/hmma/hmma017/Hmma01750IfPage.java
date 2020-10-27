/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.SimpleKokyakuDto;
import jp.co.groony.util.GrStr;
import net.arnx.jsonic.JSON;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;


/**
 * 顧客管理－グループ企業追加ウインドウ（インライン） ページ
 * @author matuda
 *
 */
public class Hmma01750IfPage extends Hmma017Page {

/*----------------------------------------------*/
/* 親画面との連携項目							*/
/*----------------------------------------------*/
	/**
	 * 顧客グループリスト（グループ企業）
	 */
	@SubapplicationScope
	public List<KokyakuDto> kokyakuGroupItems;
	/**
	 * 顧客グループリスト（グループ企業）Index
	 * （連携項目ではない）
	 */
	@PageScope
	public int kokyakuGroupIndex;
	/**
	 * 顧客コード(選択中の顧客コード)
	 */
	@SubapplicationScope
	public Integer kokyakuCd;
	/**
	 * 顧客コード(選択中の会社コード)
	 */
	@SubapplicationScope
	public Integer companyCd;
	/**
	 * サブウインドウの戻り先
	 */
	@SubapplicationScope
	public Class windowRetPage;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 顧客一覧Index
	 */
	@PageScope
	public int kigyouIndex;
	/**
	 * 顧客一覧
	 */
	@SubapplicationScope
	public List<KokyakuDto> kigyouItems;
	/**
	 * 登録日付
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd HH:mm")
	public Timestamp regDate;
	/**
	 * 一覧表示項目（顧客名表示用）
	 */
	@PageScope
	public String kyaCutNameDsp;
	/**
	 * 一覧表示項目（住所表示用）
	 */
	@PageScope
	public String kyaCutAddressDsp;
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
	 * 都道府県リスト
	 */
	@PageScope
	public List<FormListDto> schKyaAddCdItems;
	/**
	 * 担当者リスト
	 */
	@PageScope
	public List<FormListDto> schKyaTantouCdItems;


	/**
	 * 検索顧客数
	 */
	@PageScope
	public Integer kigyouCnt;

	/**
	 * 選択顧客数
	 */
	@PageScope
	public Integer selectedKigyouCnt;

	/**
	 * 選択顧客リスト
	 */
	@PageScope
	public List<KokyakuDto> selectedKigyouList;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 社名（検索キー）
	 */
	@SubapplicationScope
	public String schKyaName;
	/**
	 * 都道府県コード（検索キー）
	 */
	@SubapplicationScope
	public String schKyaAddCd;
	/**
	 * 当社担当コード（検索キー）
	 */
	@SubapplicationScope
	public String schKyaTantouCd;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * POSを使用しているかどうかフラグ
	 */
	@PageScope
	public boolean doPosUseFlg;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma01750IfLogic hmma01750IfLogic;
	/**
	 * 顧客グループリスト（グループ企業）
	 * （バックアップ）
	 */
	@SubapplicationScope
	public List<KokyakuDto> backKokyakuGroupItems;
	/**
	 * 当社担当区分（null:区分条件解除）
	 */
	public final String ROLE_KBN = null;

/*----------------------------------------------*/
/* 顧客詳細										*/
/*----------------------------------------------*/

	/**
	 * ビュー区分（メルマガビュー、DMビューなど）
	 */
	@SubapplicationScope
	public Integer viewKbn;
//	/**
//	 * 詳細表示フラグ
//	 */
//	@PageScope
//	public boolean kigyouDataFlg;
	/**
	 * サブウインドウ＞サブウインドウの戻り先
	 */
	@SubapplicationScope
	public Class windowRetPage2;
	/**
	 * 表示選択顧客コード（kokyakuCd重複対応用）
	 */
	@SubapplicationScope
	public Integer hmma00012kokyakuCd;
	/**
	 * バックアップデータ[true:データあり　：false：データなし]
	 */
	@SubapplicationScope
	public boolean backUpDataFlg;

	/**
	 * 選択した顧客のセッションキー
	 */
	public static final String SELECTED_KOKYAKU_LIST_KEY = "hmma01750If_selected_kokyaku";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//顧客グループリストのバックアップ
		if( !backUpDataFlg){
			this.backupList();
		}
		//企業リストをクリア
		if( null != this.kigyouItems )this.kigyouItems.clear();
		//都道府県リストの設定
		this.schKyaAddCdItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_AREA_CD);
		//当社担当リストの設定
		this.schKyaTantouCdItems = this.hmma01750IfLogic.getTantouLis(this.hansokuUserDto.getCompanyCd(), this.ROLE_KBN);
		//企業詳細画面の戻り値をセット
		this.windowRetPage2 = Hmma01750IfPage.class;

		// POSを契約しているかどうか
		this.doPosUseFlg = this.hmma01750IfLogic.isPosUse(this.hansokuUserDto.getCompanyCd());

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
	public Class prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

//		if( this.kigyouDataFlg ){
//			//ビュー区分セット
//			this.viewKbn = Integer.valueOf(HmConst.KOKYAKU_VIEWKBN_KIHON);
//			//企業詳細画面へ
//			return Hmma017KokyakuDetailKigyoPage.class;
//		}


    	//選択顧客数
        if (this.kokyakuGroupItems != null) {
        	this.selectedKigyouCnt = this.kokyakuGroupItems.size();
        } else {
        	this.selectedKigyouCnt = 0;
        }

		//レイアウト情報設定
		this.setInfoForLayout();

		return null;
	}


	/**
	 * 決定ボタン処理
	 */
	public Class doDecide() {

		//選択顧客リストをセッションから取得
		this.kokyakuGroupItems = (List<KokyakuDto>)this.session.getAttribute(Hmma01750IfPage.SELECTED_KOKYAKU_LIST_KEY);

		//２階層目の戻り値をクリア
		this.windowRetPage2 = null;
		//企業リストをクリア
	//	this.kigyouItems.clear();
		//バックアップリストクリア
		this.backKokyakuGroupItems.clear();
		//バックアップデータフラグfalseセット
        this.backUpDataFlg = false;
		//検索キークリア
		this.schKyaName = null;
		this.schKyaAddCd = null;
		this.schKyaTantouCd = null;
		//呼出し元に戻る
		return this.windowRetPage;
	}

	/**
	 * 顧客検索処理(企業)
	 * @return
	 */
	public Class doSerch() {

		//検索結果リミットの取得
		Integer dispCnt = this.hmCommonLogic.getIntegerParam(this.hansokuUserDto.getCompanyCd(), null, "default.win.result.limit");
		if(null == dispCnt){
    		throw new SRuntimeException("Eapp0013");
		}

		//該当件数取得
		int cnt = this.hmma01750IfLogic.selKokyakuCnt(this.hansokuUserDto.getCompanyCd(), this);
		if(dispCnt.intValue() < cnt){
			//メッセージをセット
			List<Object> olist = new ArrayList<Object>();
			olist.add(dispCnt);
			FacesMessageUtil.addInfoMessage("Iapp0006",olist.toArray());
		}else if(0 == cnt){
			//メッセージをセット
			FacesMessageUtil.addInfoMessage("Iapp0007");
		}

		//顧客検索
		this.kigyouItems = this.hmma01750IfLogic.selKokyakuPage(this.hansokuUserDto.getCompanyCd(), this, dispCnt.intValue());
		this.kigyouCnt = this.kigyouItems.size();

		//既に追加されている場合はボタンを押せなくする
        for(KokyakuDto kDto : (List<KokyakuDto>) this.kigyouItems){
   			kDto.setAddFlg(false);
        	for(KokyakuDto kgDto : (List<KokyakuDto>) this.kokyakuGroupItems){
        		if (kDto.getKokyakuCd().equals(kgDto.getKokyakuCd())) {
        			kDto.setAddFlg(true);
        			break;
        		}
        	}
        }

		return null;
	}



	/**
	 * 顧客検索結果のクリア(企業)
	 * @return
	 */
	public Class doClear() {

		this.kigyouItems.clear();

		return null;
	}

	/**
	 * 顧客グループリスト（グループ企業）編集内容を初期状態に戻す
	 * @return
	 */
	public Class doEditClear() {

		//バックアップからリストア
		if(null != this.backKokyakuGroupItems){
			this.restoreList();
		}else{
			this.kokyakuGroupItems.clear();
		}


		//呼出し元に戻る
		return this.windowRetPage;
	}
	/**
	 * 顧客グループリスト（グループ企業）からの除外処理
	 * @return
	 */
	public Class doException() {

		Integer kokyakuCd = this.kokyakuGroupItems.get(this.kokyakuGroupIndex).getKokyakuCd();
		//顧客グループリスト（グループ企業）から除外
		this.kokyakuGroupItems.remove(this.kokyakuGroupIndex);

		//追加ボタンを使用可能にする
        for(KokyakuDto kDto : (List<KokyakuDto>) this.kigyouItems){
        	if (kokyakuCd.equals(kDto.getKokyakuCd())) {
        		kDto.setAddFlg(false);
        		break;
        	}
        }

		return null;
	}

	/**
	 * 顧客グループリスト（グループ企業）への追加処理
	 * @return
	 */
/*
	public Class doAdd() {

		//顧客グループリスト（グループ企業）にいるかチェック
		if(this.hmma01750IfLogic.isExistExceptKokyaku(this.kokyakuGroupItems, this.kigyouItems.get(this.kigyouIndex).getKokyakuCd())){
			//メッセージ
			List<Object> olist = new ArrayList<Object>();
			olist.add(this.kigyouItems.get(this.kigyouIndex).getKyaName());
			FacesMessageUtil.addInfoMessage("Wapp1171",olist.toArray());
			return null;
		}
//グループ企業リミット未使用
//		Integer limitCnt = this.hmCommonLogic.getIntegerParam(this.hansokuUserDto.getCompanyCd(), null, "group.kigyou.limit");
//		if(limitCnt.intValue() > this.kokyakuGroupItems.size()){
//			//顧客グループリスト（グループ企業）に追加
//			this.kokyakuGroupItems.add(this.kokyakuItems.get(this.kokyakuIndex));
//		}else{
//			//メッセージ
//			FacesMessageUtil.addInfoMessage("Wapp1172");
//		}
		//顧客グループリスト（グループ企業）に追加
		this.kokyakuGroupItems.add(this.kigyouItems.get(this.kigyouIndex));
		//追加ボタンを使用不可にする
		this.kigyouItems.get(this.kigyouIndex).setAddFlg(true);


		return null;
	}
*/

	/**
	 * 個別指定顧客リストの初期化
	 * @return
	 */
	public String ajaxInitSelectedList() {

		List<SimpleKokyakuDto> list = new ArrayList<SimpleKokyakuDto>();

		this.kokyakuGroupItems = (List<KokyakuDto>)this.session.getAttribute(Hmma01750IfPage.SELECTED_KOKYAKU_LIST_KEY);
		if (this.kokyakuGroupItems == null) {
			return null;
		}

        for(KokyakuDto kDto : (List<KokyakuDto>) kokyakuGroupItems){

        	SimpleKokyakuDto skDto = new SimpleKokyakuDto();

    		skDto.setKokyakuCd(kDto.getKokyakuCd());
    		skDto.setMgFlg(kDto.isMgFlg());
    		skDto.setKyaMailAddress(kDto.getKyaMailAddress());
    		skDto.setHaUserName(kDto.getHaUserName());
    		skDto.setKyaName(kDto.getKyaName());
    		skDto.setKyaNameGrp(kDto.getKyaName());
    		skDto.setKyaAddressDsp(kDto.getKyaAddressDsp());
    		skDto.setKyaCutAddressDsp(kDto.getKyaCutAddressDsp());

    		list.add(skDto);
        }

//		return JSONSerializer.serialize(list);
		return JSON.encode(list);
	}

	/**
	 * 個別指定顧客リストからの除外処理
	 * @return
	 */
	public SimpleKokyakuDto ajaxDelSelectedList() {

		SimpleKokyakuDto skDto = new SimpleKokyakuDto();

		//選択顧客リストをセッションから取得
		this.kokyakuGroupItems = (List<KokyakuDto>)this.session.getAttribute(Hmma01750IfPage.SELECTED_KOKYAKU_LIST_KEY);
		if (this.kokyakuGroupItems == null) {
			return null;
		}

		Integer idx = this.hmma01750IfLogic.getCntExistIndividualKokyaku(this.kokyakuGroupItems, this.kokyakuCd);
		KokyakuDto kDto  = this.kokyakuGroupItems.get(idx);

		skDto.setKokyakuCd(this.kokyakuCd);
		skDto.setMgFlg(kDto.isMgFlg());
		skDto.setKyaMailAddress(kDto.getKyaMailAddress());
   		skDto.setHaUserName(kDto.getHaUserName());
		skDto.setKyaName(kDto.getKyaName());
   		skDto.setKyaNameGrp(kDto.getKyaName());
		skDto.setKyaAddressDsp(kDto.getKyaAddressDsp());
		skDto.setKyaCutAddressDsp(kDto.getKyaCutAddressDsp());

		this.kokyakuGroupItems.remove(kDto);
		//選択顧客リストをセッションに保持
		this.session.setAttribute(Hmma01750IfPage.SELECTED_KOKYAKU_LIST_KEY, this.kokyakuGroupItems);

		return skDto;
	}

	/**
	 * 個別指定顧客リストへの追加処理
	 * @return
	 */
	public SimpleKokyakuDto ajaxAddSelectedList() {

		SimpleKokyakuDto skDto = new SimpleKokyakuDto();

		//選択顧客リストをセッションから取得
		this.kokyakuGroupItems = (List<KokyakuDto>)this.session.getAttribute(Hmma01750IfPage.SELECTED_KOKYAKU_LIST_KEY);
		if (this.kokyakuGroupItems == null) {
			this.kokyakuGroupItems = new ArrayList<KokyakuDto>();
		}

		//個別指定顧客リストにいるかチェック
		if(this.hmma01750IfLogic.isExistIndividualKokyaku(this.kokyakuGroupItems, this.kokyakuCd)){
			return null;
		}

		//選択リストに追加
		KokyakuDto kDto = this.hmma01750IfLogic.selKokyaku(this.companyCd, this.kokyakuCd);
		this.kokyakuGroupItems.add(kDto);

		//選択顧客リストをセッションに保持
		this.session.setAttribute(Hmma01750IfPage.SELECTED_KOKYAKU_LIST_KEY, this.kokyakuGroupItems);

		skDto.setKokyakuCd(this.kokyakuCd);
		skDto.setMgFlg(kDto.isMgFlg());
		skDto.setKyaMailAddress(kDto.getKyaMailAddress());
   		skDto.setHaUserName(kDto.getHaUserName());
		skDto.setKyaName(kDto.getKyaName());
   		skDto.setKyaNameGrp(kDto.getKyaName());
		skDto.setKyaAddressDsp(kDto.getKyaAddressDsp());
		skDto.setKyaCutAddressDsp(kDto.getKyaCutAddressDsp());

		return skDto;

	}

	/**
	 * すべて取消ボタン
	 * @return
	 */
	public Class doAllDelButton() {

		//選択顧客リストをセッションから取得
		this.kokyakuGroupItems = (List<KokyakuDto>)this.session.getAttribute(Hmma01750IfPage.SELECTED_KOKYAKU_LIST_KEY);
		if (this.kokyakuGroupItems == null) {
			return null;
		}

		//現在検索結果に表示されている顧客をすべて未選択に設定
		if (this.kigyouItems != null) {
			for(KokyakuDto kDto : (List<KokyakuDto>) this.kigyouItems){
				kDto.setAddFlg(false);
			}
		}

        //すべて取り消す
		this.kokyakuGroupItems.removeAll(kokyakuGroupItems);

		//選択顧客リストをセッションに保持
		this.session.setAttribute(Hmma01750IfPage.SELECTED_KOKYAKU_LIST_KEY, this.kokyakuGroupItems);

		return null;
	}

	/**
	 * すべて追加ボタン
	 * @return
	 */
	public Class doAllAddButton() {

		//選択顧客リストをセッションから取得
		this.kokyakuGroupItems = (List<KokyakuDto>)this.session.getAttribute(Hmma01750IfPage.SELECTED_KOKYAKU_LIST_KEY);
		if (this.kokyakuGroupItems == null) {
			this.kokyakuGroupItems = new ArrayList<KokyakuDto>();
		}

        for(KokyakuDto kDto : (List<KokyakuDto>) this.kigyouItems){
            	boolean addtedFlg = false;
            	for(KokyakuDto skDto : (List<KokyakuDto>) this.kokyakuGroupItems){
            		if (kDto.getKokyakuCd().equals(skDto.getKokyakuCd())) {
            			addtedFlg = true;
            			break;
            		}
            	}
            	//既に選択されている場合は追加しない
            	if (!addtedFlg) {
            		//選択リストに追加
            		this.kokyakuGroupItems.add(kDto);
            	}
       			kDto.setAddFlg(true);
        }
        this.kigyouCnt = 0;

		//選択顧客リストをセッションに保持
		this.session.setAttribute(Hmma01750IfPage.SELECTED_KOKYAKU_LIST_KEY, this.kokyakuGroupItems);

		return null;
	}

	/**
	 * すべて追加ボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getdoAllAddButtonDisabled() {
		if (this.kigyouCnt == 0) {
			return true;
		} else {
			return false;
		}
	}



	/**
	 * すべて取り消しボタンのダイナミックプロパティ
	 * @return
	 */
	public boolean getdoAllDelButtonDisabled() {
		if (this.selectedKigyouCnt == 0) {
			return true;
		} else {
			return false;
		}

	}


	/**
	 *  追加ボタンのラベルのダイナミックプロパティ
	 * @return　function名
	 */

	public boolean getdoAddDisabled() {
		if (this.kigyouItems.get(this.kigyouIndex).isAddFlg()) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 *  追加ボタンのラベルのダイナミックプロパティ
	 * @return　function名
	 */

	public String getdoAddClass() {
		if (this.kigyouItems.get(this.kigyouIndex).isAddFlg()) {
			//return "btn5_on";
			return "addButtonMG_off";
		} else {
			//return "btn5";
			return "addButtonMG";
		}
	}

	/**
	 *  追加ボタンの名のダイナミックプロパティ
	 * @return　function名
	 */
	public String getdoAddName() {
		return "addButton"+this.kigyouItems.get(this.kigyouIndex).getKokyakuCd();
	}

	/**
	 *  追加ボタンの押下ダイナミックプロパティ
	 * @return　function名
	 */
	public String getdoAddOnclick() {
		return "addTableRow(" + this.kigyouItems.get(this.kigyouIndex).getCompanyCd() + "," + this.kigyouItems.get(this.kigyouIndex).getKokyakuCd() + ");";
	}


	/**
	 * 企業名onclickのダイナミックプロパティ
	 * @return
	 */
	public String getKyaNameLinkOnclick(){

		String ret = null;

		//顧客詳細（企業）ウインドウの呼び出しJavaScript関数を指定
			ret = HmConst.JS_CALL_KIGYO + "(" + this.kigyouItems.get(this.kigyouIndex).getKokyakuCd() + "," + HmConst.KOKYAKU_VIEWKBN_KIHON + ")";

		return ret;
	}

	/**
	 * 企業名onclickのダイナミックプロパティ
	 * @return
	 */
	public String getGkKyaNameLinkOnclick(){

		String ret = null;

		//顧客詳細（企業）ウインドウの呼び出しJavaScript関数を指定
		ret = HmConst.JS_CALL_KIGYO + "(" + this.kokyakuGroupItems.get(this.kokyakuGroupIndex).getKokyakuCd() + "," + HmConst.KOKYAKU_VIEWKBN_KIHON + ")";

		return ret;
	}


	/**
	 *  顧客（社名）ツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getKyaNameTp1Title() {
		return this.kigyouItems.get(this.kigyouIndex).getKyaName();
	}

	/**
	 *  顧客（住所）ツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getKyaAddTp1Title() {
		return this.kigyouItems.get(this.kigyouIndex).getKyaAddressDsp();
	}

	/**
	 *  顧客（当社担当者名)ツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getHuNameTpTitle() {
		return this.kigyouItems.get(this.kigyouIndex).getHaUserName();
	}

	/**
	 *  グループ企業（社名）ツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getKyaNameTp2Title() {
		return this.kokyakuGroupItems.get(this.kokyakuGroupIndex).getKyaName();
	}

	/**
	 *  グループ企業（住所）ツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getKyaAddTp2Title() {
		return this.kokyakuGroupItems.get(this.kokyakuGroupIndex).getKyaAddressDsp();
	}


	/**
	 *  グループ企業（当社担当者名)ツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getHuNameTp2Title() {
		return this.kokyakuGroupItems.get(this.kokyakuGroupIndex).getHaUserName();
	}

	/**
	 * 顧客一覧の偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getKigyourowStyleClass() {
		return (this.kigyouIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 *  配信除外顧客リストの偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getKokyakuGrouprowStyleClass() {
		return (this.kokyakuGroupIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * 顧客グループリストのバックアップ
	 * @return　
	 */
	private void backupList() {


		//バックアップリストのクリア
		this.backKokyakuGroupItems = new ArrayList<KokyakuDto>();
		//バックアップデータフラグセット
        this.backUpDataFlg = true;
        //グループ企業が無い場合は処理しない
        if( null == this.kokyakuGroupItems )return;
        for(KokyakuDto koDto : (List<KokyakuDto>) this.kokyakuGroupItems){
        	//クローンしてバックアップリストにADD
        	KokyakuDto backKoDto = koDto.clone();
        	this.backKokyakuGroupItems.add(backKoDto);
        }
	}

	/**
	 * 顧客グループリストのリストア
	 * @return　
	 */
	private void restoreList() {

		//顧客グループリストのクリア
		this.kokyakuGroupItems.clear();

        for(KokyakuDto backkoDto : (List<KokyakuDto>) this.backKokyakuGroupItems){
        	//クローンして顧客グループリストリストにADD
        	KokyakuDto koDto = backkoDto.clone();
        	this.kokyakuGroupItems.add(koDto);
        }
	}

	/**
	 * 顧客検索結果の有無
	 * @return　
	 */
	public boolean isableKokyakuList() {

    	//検索顧客数
        if (this.kigyouItems != null && this.kigyouItems.size() > 0) {
        	return true;
        } else {
        	return false;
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
