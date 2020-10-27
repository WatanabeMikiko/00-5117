/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma040;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.EcSalesTemporaryDataTransition;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.logic.EcSalesTemporaryLogic;
import jp.co.groony.hm.web.hmma.HmmaPage;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * 商品エクスポート
 * @author ootsubo
 *
 */
public class Hmma04004Page extends HmmaPage {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 購入日付from【検索キー】
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd", target="doSearch")
	public Timestamp schEcstSalesDateFrom;

	/**
	 * 購入日付to【検索キー】
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd", target="doSearch")
	public Timestamp schEcstSalesDateTo;

	/**
	 * 検索条件（購入店舗）
	 */
	@SubapplicationScope
	public Integer schOfficeCd;

	/**
	 * 顧客グループ一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType04000;

	/**
	 * エクスポート項目フラグ（購入者名）
	 */
	@PageScope
	public boolean ofNameChk;

	/**
	 * エクスポート項目フラグ（購入者住所）
	 */
	@PageScope
	public boolean ofAddressChk;

	/**
	 * エクスポート項目フラグ（購入者連絡先）
	 */
	@PageScope
	public boolean ofPhoneChk;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/	
	/**
	 * 店舗グループリスト
	 */
	@PageScope
	public List<FormListDto> schTenpoGroupItems;
	/**
	 * エクスポート日時
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy年MM月dd日 HH時mm分")
	public Timestamp exportDatetime;
	/**
	 * 処理ステータス名称
	 */
	@PageScope
	public String exportStatusName;
	/**
	 * エクスポート処理結果
	 */
	@PageScope
	public String exportResult;
	
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/	
	/**
	 * プログレスバー表示フラグ
	 */
	public boolean expProgressDspFlg;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	/**
	 * 画面ロジック
	 */
	public transient Hmma04004Logic hmma04004Logic;
	public transient EcSalesTemporaryLogic ecSalesTemporaryLogic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	/**
	 * @return
	 * @throws Exception 
	 */
	public Class<?> initialize() throws Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		//画面権限のチェック
		if(false == isHaveAuthority()){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}
		
		return null;
	}

	/**
	 * 画面権限のチェック
	 * @return
	 */
	private boolean isHaveAuthority() {
		return true;
	}
	/**
	 * @return
	 * @throws IOException 
	 */
	public Class<?> prerender() throws IOException {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		//レイアウト情報設定
		this.setInfoForLayout();

		//画面表示項目を設定
		EcSalesTemporaryDataTransition ecstDto = hmma04004Logic.selEcSalesTemporaryDataTransitionById(this.getHansokuUserDto().getCompanyCd());
		
		exportStatusName = ImportOrExportStatus.getValueName(ecstDto.getEcstExportStatus());
		exportDatetime = ecstDto.getEcstExportDatetime();
		exportResult = ecstDto.getEcstExportResult();
		
		//プログレスバー表示フラグ設定
		expProgressDspFlg = false;
		if ((EcSalesTemporaryLogic.IMPEXP_STS_IN.equals(ecstDto.getEcstExportStatus()) ||
			EcSalesTemporaryLogic.IMPEXP_STS_INDICATE.equals(ecstDto.getEcstExportStatus()))) {
			//ステータスが「処理中」または「処理指示」の場合に表示する。
			expProgressDspFlg = true;
		}
		return null;
	}
	
	/**
	 * エクスポート
	 * @throws IOException 
	 */
	public Class<?> doExport() throws IOException{
		
		this.hmma04004Logic.ecSalesTemporaryExport(this);
		
		return null;
	}
	
	/**
	 * EC購入履歴へ遷移
	 * @return
	 * @throws Exception
	 */
	public Class<?> doHmma04000() throws Exception {
		// 検索条件を初期設定
		schOfficeCd = null;
		schEcstSalesDateFrom = null;
		schEcstSalesDateTo = null;
		return Hmma04000Page.class;
	}
	/**
	 * エクスポートファイルのダウンロード
	 * @throws IOException 
	 * @throws IOException 
	 */
	public Class<?> doDownload() throws IOException{
		
		//物理パスの生成
		String filePath = 
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			this.getHansokuUserDto().getCompanyCd() + File.separator +
			EcSalesTemporaryLogic.ECST_FOLDER_NAME + File.separator +
			EcSalesTemporaryLogic.ECST_EXPORT_FOLDER_NAME + File.separator +
			EcSalesTemporaryLogic.ECST_EXPORT_FNAME;

		this.hmmaCommonLogic.refDownloadFile( this.response, this.facesContext, filePath );

		return null;
	}
	
	/**
	 * エクスポートボタン(リンク)のdisabledによるクラス指定
	 * @return
	 * @throws IOException 
	 */
	public String getDoExportLinkStyleClass(){
		if(!this.expProgressDspFlg) {
			return "btn btn_7c";
		} else {
			return "btn btn_7c_disabled";
		}
	}	
	
	/**
	 * エクスポートボタンのdisabledダイナミックプロパティ
	 * @return
	 * @throws IOException 
	 */
	public boolean getDoExportDisabled(){
		if(!this.expProgressDspFlg) {
			return false;
		} else {
			return true;
		}
	}
	
	/**
	 * ダウンロードボタン(リンク)のdisabledによるクラス指定
	 * @return
	 * @throws IOException 
	 */
	public String getDoDownloadLinkStyleClass() throws IOException {

		if(!this.expProgressDspFlg && this.ecSalesTemporaryLogic.isExistGoodsExportFile(this.getHansokuUserDto().getCompanyCd())) {
			// エクスポートファイルが存在する場合に有効。
			return "btn btn_8c";
		} else {
			return "btn btn_8c_disabled";
		}
	}	
	
	/**
	 * ダウンロードボタンのdisabledダイナミックプロパティ
	 * @return
	 * @throws IOException 
	 */
	public boolean getDoDownloadDisabled() throws IOException{

		if(!this.expProgressDspFlg && this.ecSalesTemporaryLogic.isExistGoodsExportFile(this.getHansokuUserDto().getCompanyCd())){
			//エクスポートファイルが存在する場合に有効。
			return false;
		}else{
			return true;
		}
	}
	
	/**
	 * 一覧画面遷移
	 * @return
	 */
	public Class<?> doHmma04003() {

		//一覧画面に遷移
		return Hmma04003Page.class;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * インポート／エクスポート進捗状況取得
	 * ※Ajax関数
	 * @throws IOException
	 */
	public EcSalesTemporaryDataTransition ajaxGetProgress()  throws IOException {

		EcSalesTemporaryDataTransition dto = hmma04004Logic.selEcSalesTemporaryDataTransitionById(this.getHansokuUserDto().getCompanyCd());

		exportStatusName = ImportOrExportStatus.getValueName(dto.getEcstExportStatus());
		dto.setEcstExportStatusName(exportStatusName);
		exportDatetime = dto.getEcstExportDatetime();
		exportResult = dto.getEcstExportResult();
		
		
		return dto;
	}

	enum ImportOrExportStatus {
		YET("0", "未処理"),
		IN("1", "処理中"),
		END("2", "処理済み"),
		CANCEL("3", "処理キャンセル"),
		INDICATE("4", "処理指示"),
		ERREND("9", "処理エラー"),
		DEFAULT(null, ""),
		;
		private String value;
		private String valueName;
		private ImportOrExportStatus(String value, String valueName) {
			this.value = value;
			this.valueName = valueName;
		}
		static public String getValueName(String value) {
			for(ImportOrExportStatus m : values()) {
				if(value == null) return DEFAULT.valueName;
				if(m.value.equals(value)) return m.valueName;
			}
			return DEFAULT.valueName;
		}
	}
}
