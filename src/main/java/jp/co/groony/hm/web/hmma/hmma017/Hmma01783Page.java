/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.util.UploadedFile;

/**
 * 顧客インポート（項目選択）
 * @author ikemoto
 *
 */
public class Hmma01783Page extends Hmma017Page{

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/

	/**
	 * 文字コード
	 */
	@SubapplicationScope
	public String encode;

	/**
	 * インポートタイプ
	 */
	@SubapplicationScope
	public String importType;

	/**
	 * アップロードファイル
	 */
	@SubapplicationScope
	public UploadedFile uploadedFile;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 顧客項目一覧のIndex
	 */
	@PageScope
	public int kyaColumnIndex;
	/**
	 * 顧客項目一覧
	 */
	@SubapplicationScope
	public List<HanyouMastDto> kyaColumnItems;
	/**
	 * 顧客項目一覧項目（選択チェック）
	 */
	@PageScope
	public boolean delflg;
	/**
	 * 顧客項目一覧項目（項目名）
	 */
	@PageScope
	public String itemName;
	/**
	 * 顧客項目一覧項目（備考）
	 */
	@PageScope
	public String haNote;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * メルマガ一覧項目（チェックボックスダミー）
	 */
	@PageScope
	public String dummyChk;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * POSを使用しているかどうかフラグ
	 */
	@PageScope
	public boolean doPosUseFlg;

	/**
	 * 他社レセコン連携の有無
	 */
	@PageScope
	public boolean outsideRezeptLinkFlg;
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma017_hmma01764";

	/**
	 * 画面ロジック
	 */
	public transient Hmma01783Logic hmma01783Logic;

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

		// 画面権限のチェック
		if( false == this.hmmaCommonLogic.isHaveAuthority( this.hansokuUserDto, PAGE_ID, null ) ) {
			throw new Exception( this.labelHelper.getLabelValue("E0000002") );
		}

		//権限設定
		this.setAuthority();

		// POSを契約しているかどうか
		this.doPosUseFlg = this.hmma01783Logic.isPosUse(this.hansokuUserDto.getCompanyCd());

        //他社レセコン連携の有無
        if (!GrStr.isBlank(this.getOutsideRezeptCd())) {
        	this.outsideRezeptLinkFlg = true;
        }

//		//ＰＯＳシステム管理取得
//		PosSystemManageDto posSysDto = this.hmma01783Logic.getPosSystemManage(this.hansokuUserDto.getCompanyCd());
//		boolean kyaPointDspFlg = false;
//		//累計ポイント (ＰＯＳ管理TBLのポイントシステム有効を確認)
//		if(  null != posSysDto && posSysDto.isPsmPointActive()){
//			kyaPointDspFlg = true;
//		}else{
//			kyaPointDspFlg = false;
//		}
		boolean kyaPointDspFlg = this.hmma01783Logic.getPointActive(this.hansokuUserDto.getCompanyCd());

		//顧客項目の設定
		if (this.kyaColumnItems == null) {
    		List<FormListDto>fList = this.hmCommonLogic.getFormList(null, HmConst.HCD_KOKYAKU_COLUMN);
    		this.kyaColumnItems = new ArrayList<HanyouMastDto>();
            for(FormListDto fDto : (List<FormListDto>) fList){

            	//他社レセコン連携の項目41から65まで
            	//他社レセコン連携でなければ非表示
            	if (!this.outsideRezeptLinkFlg && Integer.parseInt(fDto.getValue()) >= 41 && Integer.parseInt(fDto.getValue()) <= 65) {
            		continue;
            	}

            	int idx = fDto.getLabel().indexOf("^");
            	HanyouMastDto hDto = new HanyouMastDto();
            	hDto.setItemCd(fDto.getValue());
            	hDto.setItemName(fDto.getLabel());
            	hDto.setHaNote("");
            	if (idx > 0) {
            		String buf1 = fDto.getLabel().substring(0, idx);
            		String buf2 = fDto.getLabel().substring(idx+1, fDto.getLabel().length());
            		hDto.setItemName(buf1);
            		hDto.setHaNote(buf2);
            	}

//            	//POS契約有効ならばポイント残高の項目を表示
//            	if ("35".equals(hDto.getItemCd())) {
//            		if (kyaPointDspFlg) {
//            			this.kyaColumnItems.add(hDto);
//            		}
//            	} else {
//            		this.kyaColumnItems.add(hDto);
//            	}
            	this.kyaColumnItems.add(hDto);
            }
		}

		return null;
	}

	/**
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
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_017)
	public Class doHmma01700() {

		// 一覧画面に遷移
		return Hmma01700Page.class;
	}

	/**
	 * 次へボタン
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="kyaColumnItems,encode,importType,uploadedFile,"+TAKE_OVER_PROPERTIES_017)
	public Class doHmma01783() {
		return null;
	}

	/**
	 * 次へボタン
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="kyaColumnItems,encode,importType,uploadedFile,"+TAKE_OVER_PROPERTIES_017)
	public Class doHmma01784() {

		//2010/09/15 ikemoto 画面の方で必須にしたから、ここではチェックしない
		/*
		//何も選択されていない場合はエラー
		boolean selFlg = false;
        //顧客名かメールアドレスの選択有無。どちらも選択されていない場合はエラー
        if (this.kyaColumnItems.get(2).isDelflg() && this.kyaColumnItems.get(3).isDelflg()) {
        	selFlg = true;
        }
        if (this.kyaColumnItems.get(18).isDelflg()) {
        	selFlg = true;
        }
        if (!selFlg) {
			throw new SRuntimeException("Eapp1179");
        }
        */

       	HanyouMastDto hDto;
		//顧客コードは必須なため選択する
       	hDto = (HanyouMastDto)this.kyaColumnItems.get(0);
       	hDto.setDelflg(true);
       	this.kyaColumnItems.set(0, hDto);
		//顧客区分は必須なため選択する
       	hDto = (HanyouMastDto)this.kyaColumnItems.get(1);
       	hDto.setDelflg(true);
       	this.kyaColumnItems.set(1, hDto);
		//顧客名（姓）は必須なため選択する
       	hDto = (HanyouMastDto)this.kyaColumnItems.get(4);
       	hDto.setDelflg(true);
       	this.kyaColumnItems.set(4, hDto);
		//顧客名（名）は必須なため選択する
       	hDto = (HanyouMastDto)this.kyaColumnItems.get(5);
       	hDto.setDelflg(true);
       	this.kyaColumnItems.set(5, hDto);
       	//顧客名（フリガナ）は必須なため選択する
       	hDto = (HanyouMastDto)this.kyaColumnItems.get(6);
       	hDto.setDelflg(true);
       	this.kyaColumnItems.set(6, hDto);

       	//他社レセコン連携（すべてが必須ではないが、よく使われるものを選択済み）
       	if (this.outsideRezeptLinkFlg ) {

			//顧客 性別
			hDto = (HanyouMastDto)this.kyaColumnItems.get(7);
			hDto.setDelflg(true);
			this.kyaColumnItems.set(7, hDto);
			//顧客 都道府県
			hDto = (HanyouMastDto)this.kyaColumnItems.get(10);
			hDto.setDelflg(true);
			this.kyaColumnItems.set(10, hDto);
			//顧客 住所１
			hDto = (HanyouMastDto)this.kyaColumnItems.get(11);
			hDto.setDelflg(true);
			this.kyaColumnItems.set(11, hDto);
			//顧客 誕生日
			hDto = (HanyouMastDto)this.kyaColumnItems.get(15);
			hDto.setDelflg(true);
			this.kyaColumnItems.set(15, hDto);
			//施術開始日
			hDto = (HanyouMastDto)this.kyaColumnItems.get(39);
			hDto.setDelflg(true);
			this.kyaColumnItems.set(39, hDto);
			//保険者情報の有無
			hDto = (HanyouMastDto)this.kyaColumnItems.get(40);
			hDto.setDelflg(true);
			this.kyaColumnItems.set(40, hDto);
			//保険者番号
			hDto = (HanyouMastDto)this.kyaColumnItems.get(42);
			hDto.setDelflg(true);
			this.kyaColumnItems.set(42, hDto);
			//保険者種別
			hDto = (HanyouMastDto)this.kyaColumnItems.get(43);
			hDto.setDelflg(true);
			this.kyaColumnItems.set(43, hDto);
			//保険者名
			hDto = (HanyouMastDto)this.kyaColumnItems.get(44);
			hDto.setDelflg(true);
			this.kyaColumnItems.set(44, hDto);
			//記号
			hDto = (HanyouMastDto)this.kyaColumnItems.get(45);
			hDto.setDelflg(true);
			this.kyaColumnItems.set(45, hDto);
			//番号
			hDto = (HanyouMastDto)this.kyaColumnItems.get(46);
			hDto.setDelflg(true);
			this.kyaColumnItems.set(46, hDto);
			//資格取得日
			hDto = (HanyouMastDto)this.kyaColumnItems.get(47);
			hDto.setDelflg(true);
			this.kyaColumnItems.set(47, hDto);
			//続柄
			hDto = (HanyouMastDto)this.kyaColumnItems.get(51);
			hDto.setDelflg(true);
			this.kyaColumnItems.set(51, hDto);
			//負担割合
			hDto = (HanyouMastDto)this.kyaColumnItems.get(52);
			hDto.setDelflg(true);
			this.kyaColumnItems.set(52, hDto);
			//被保険者・世帯主 名前（姓）
			hDto = (HanyouMastDto)this.kyaColumnItems.get(53);
			hDto.setDelflg(true);
			this.kyaColumnItems.set(53, hDto);
			//被保険者・世帯主 名前（名）
			hDto = (HanyouMastDto)this.kyaColumnItems.get(54);
			hDto.setDelflg(true);
			this.kyaColumnItems.set(54, hDto);
			//被保険者・世帯主 フリガナ
			hDto = (HanyouMastDto)this.kyaColumnItems.get(55);
			hDto.setDelflg(true);
			this.kyaColumnItems.set(55, hDto);
			//被保険者・世帯主 性別
			hDto = (HanyouMastDto)this.kyaColumnItems.get(56);
			hDto.setDelflg(true);
			this.kyaColumnItems.set(56, hDto);
			//被保険者・世帯主 都道府県
			hDto = (HanyouMastDto)this.kyaColumnItems.get(58);
			hDto.setDelflg(true);
			this.kyaColumnItems.set(58, hDto);
			//被保険者・世帯主 住所１
			hDto = (HanyouMastDto)this.kyaColumnItems.get(59);
			hDto.setDelflg(true);
			this.kyaColumnItems.set(59, hDto);
       	}

		//項目設定画面に遷移
		return Hmma01784Page.class;
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getKyaColrowStyleClass() {
		return (kyaColumnIndex + 1) % 2 == 0 ? "altCellNormal" : "";
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}


}
