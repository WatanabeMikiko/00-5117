/**
 * 
 */
package jp.co.groony.hm.web.hmmn.hmmn001;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.FormListDto;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;


/**
 * 顧客管理－グループ企業追加ウインドウ（インライン） ページ
 * @author matuda
 *
 */
public class Hmmn00150IfPage extends Hmmn001Page {

/*----------------------------------------------*/
/* 親画面との連携項目							*/
/*----------------------------------------------*/	
	/**
	 * 企業グループリスト
	 */
	@SubapplicationScope
	public List<CompanyDto> companyGroupItems;
	/**
	 * 企業グループリストIndex
	 * （連携項目ではない）
	 */
	@PageScope
	public int companyGroupIndex;
	/**
	 * 会社コード(選択中の会社コード)
	 */
	@PageScope
	public Integer companyCd;
	
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/	
	/**
	 * 会社一覧Index
	 */
	@PageScope
	public int companyIndex;
	/**
	 * 会社一覧
	 */
	@PageScope
	public List<CompanyDto> companyItems;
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
	public String coCutSyaMeiDsp;
	/**
	 * 一覧表示項目（住所表示用）
	 */
	@PageScope
	public String coCutAddDsp;
	/**
	 * 一覧表示項目(電話番号)
	 */
	@PageScope
	public String coTel;
	/**
	 * 一覧表示項目(当社担当名)
	 */
	@PageScope
	public String coCutTaNameDsp;
	/**
	 * 都道府県リスト
	 */
	@SubapplicationScope
	public List<FormListDto> schCoAddCdItems;
	/**
	 * 担当営業リスト
	 */
	@PageScope
	public List<FormListDto> schCoTaEigyoCdItems;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	
	/**
	 * 社名（検索キー）
	 */
	@PageScope
	public String schCoSyaMei;
	/**
	 * 都道府県コード（検索キー）
	 */
	@PageScope
	public String schCoAddCd;
	/**
	 * 担当営業コード（検索キー）
	 */
	@PageScope
	public String schCoTaEigyoCd;
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	/**
	 * 画面ロジック
	 */
	public transient Hmmn00150IfLogic hmmn00150IfLogic;
	/**
	 * 顧客グループリスト（グループ企業）
	 * （バックアップ）
	 */
	@PageScope
	public List<CompanyDto> backCompanyGroupItems;
			
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() {
		
		//会社グループリストのバックアップ
		if( 0 < this.companyGroupItems.size()){
			this.backupList();
		}
		
		//都道府県リストの設定
		this.schCoAddCdItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_AREA_CD);
		//当社担当リストの設定
		this.schCoTaEigyoCdItems = this.hmTantouEigyouLogic.getTaEigyouList(null);
		
		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() {
		
		return null;
	}

	/**
	 * 会社検索処理
	 * @return
	 */
	public Class doSerch() {
		
		//検索結果リミットの取得
		Integer dispCnt = this.hmCommonLogic.getIntegerParam(null, null, "default.win.result.limit");
		if(null == dispCnt){
    		throw new SRuntimeException("Eapp0013");
		}

		//該当件数取得
		int cnt = this.hmmn00150IfLogic.selCompanyCnt(this);
		if(dispCnt.intValue() < cnt){
			//メッセージをセット
			List<Object> olist = new ArrayList<Object>();
			olist.add(dispCnt);
			FacesMessageUtil.addInfoMessage("Iapp0006",olist.toArray());
		}else if(0 == cnt){
			//メッセージをセット
			FacesMessageUtil.addInfoMessage("Iapp0007");
		}

		//会社検索
		this.companyItems = this.hmmn00150IfLogic.selCompanyPage( this, dispCnt.intValue());
		
		return null;
	}

	/**
	 * 会社検索結果のクリア(企業)
	 * @return
	 */
	public Class doClear() {
		
		this.companyItems.clear();
		
		return null;
	}
	
	/**
	 * 会社グループリスト（グループ企業）編集内容を初期状態に戻す
	 * @return
	 */
	public Class doEditClear() {

		//バックアップからリストア
		if(null != this.backCompanyGroupItems){
			this.restoreList();
		}else{
			this.companyGroupItems.clear();
		}
		return null;
	}
	/**
	 * 会社グループリスト（グループ企業）からの除外処理
	 * @return
	 */
	public Class doException() {
		
		//会社グループリスト（グループ企業）から除外
		this.companyGroupItems.remove(this.companyGroupIndex);
		
		return null;
	}

	/**
	 * 顧客グループリスト（グループ企業）への追加処理
	 * @return
	 */
	public Class doAdd() {
		
		//顧客グループリスト（グループ企業）にいるかチェック
		if(this.hmmn00150IfLogic.isExistExceptCompany(this.companyGroupItems, this.companyItems.get(this.companyIndex).getCompanyCd())){
			//メッセージ
			List<Object> olist = new ArrayList<Object>();
			olist.add(this.companyItems.get(this.companyIndex).getCoSyaMei());
			FacesMessageUtil.addInfoMessage("Wapp1171",olist.toArray());
			return null;
		}

		//顧客グループリスト（グループ企業）に追加
		this.companyGroupItems.add(this.companyItems.get(this.companyIndex));
		
		return null;
	}
		
	
	/**
	 * 社名onclickのダイナミックプロパティ（検索検索結果会社）
	 * @return
	 */
	public String getCoSyaMeiLinkOnclick(){

		String ret = null;
		
		//顧客詳細（企業）ウインドウの呼び出しJavaScript関数を指定
		ret = HmConst.JS_CALL_COMPANY + "(" + this.companyItems.get(this.companyIndex).getCompanyCd() + ")";
		
		return ret;
	}
	
	/**
	 * 社名onclickのダイナミックプロパティ（グループ企業会社）
	 * @return
	 */
	public String getGkCoSyaMeiLinkOnclick(){

		String ret = null;
		
		//顧客詳細（企業）ウインドウの呼び出しJavaScript関数を指定
		ret = HmConst.JS_CALL_COMPANY + "(" + this.companyGroupItems.get(this.companyGroupIndex).getCompanyCd() + ")";
		
		return ret;
	}
	
	
	/**
	 *  会社（社名）ツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getCoSyaMeiTp1Title() {
		return this.companyItems.get(this.companyIndex).getCoSyaMei();
	}
	
	/**
	 *  会社（住所）ツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getCoAddTp1Title() {
		return this.companyItems.get(this.companyIndex).getCoAddress();
	}

	/**
	 *  会社（営業担当者名)ツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getCoTaNameTpTitle() {
		return this.companyItems.get(this.companyIndex).getCoTaName();
	}
	
	/**
	 *  グループ企業（社名）ツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getCoSyaMeiTp2Title() {
		return this.companyGroupItems.get(this.companyGroupIndex).getCoSyaMei();
	}
	
	/**
	 *  グループ企業（住所）ツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getCoAddTp2Title() {
		return this.companyGroupItems.get(this.companyGroupIndex).getCoAddress();
	}


	/**
	 *  グループ企業（営業担当者名)ツールチップのダイナミックプロパティ
	 * @return
	 */
	public String getCoTaNameTp2Title() {
		return this.companyGroupItems.get(this.companyGroupIndex).getCoTaName();
	}
		
	/**
	 * 顧客一覧の偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getCompanyrowStyleClass() {
		return (this.companyIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 *  配信除外顧客リストの偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getCompanyGrouprowStyleClass() {
		return (this.companyGroupIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}
	
	/**
	 * グループ企業リストのバックアップ
	 * @return　
	 */
	private void backupList() {
		
		//バックアップリストのクリア
		this.backCompanyGroupItems = new ArrayList<CompanyDto>();
		
        for(CompanyDto coDto : (List<CompanyDto>) this.companyGroupItems){
        	//クローンしてバックアップリストにADD
        	CompanyDto backCoDto = coDto.clone();
        	this.backCompanyGroupItems.add(backCoDto);
        }
	}

	/**
	 * グループ企業リストのリストア
	 * @return　
	 */
	private void restoreList() {
		
		//顧客グループリストのクリア
		this.companyGroupItems.clear();
		
        for(CompanyDto backcoDto : (List<CompanyDto>) this.backCompanyGroupItems){
        	//クローンして顧客グループリストリストにADD
        	CompanyDto coDto = backcoDto.clone();
        	this.companyGroupItems.add(coDto);
        }
	}
		
}
