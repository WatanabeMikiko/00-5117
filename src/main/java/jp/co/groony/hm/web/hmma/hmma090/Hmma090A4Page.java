package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.ProcessDto;
import jp.co.groony.hm.web.hmma.hmma024.Hmma02400Page;
import jp.co.groony.hm.web.hmma.hmma024.Hmma02404Page;
import jp.co.groony.hm.web.hmma.hmma024.Hmma02405Page;
import jp.co.groony.hm.web.hmma.hmma024.Hmma02420Page;
import jp.co.groony.hm.web.hmma.hmma024.Hmma02421Page;
import jp.co.groony.hm.web.hmma.hmma024.Hmma02422Page;
import jp.co.groony.hm.web.hmma.hmma024.Hmma02440Page;
import jp.co.groony.hm.web.hmma.hmma024.Hmma02474Page;
import jp.co.groony.hm.web.hmma.hmma024.Hmma02495Page;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 商品工程設定
 * @author shirokawa
 */
public class Hmma090A4Page extends Hmma090Page {

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 工程名称（新規追加用）
	 */
	@PageScope
	@Required(target="doInsert")
	@Length(maximum=30, target="doInsert")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doInsert")
	public String processNameForIns;

	/**
	 * 工程名称カナ（新規追加用）
	 */
	@PageScope
	@Length(maximum=30, target="doInsert")
	@RegularExpression( messageId="Eapp0014",pattern = "^[ァ-ヶー 　０-９]*$", target="doInsert")
	public String processNameKanaForIns;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 選択中の店舗名 又は 「一括設定」
	 */
	@PageScope
	public String selectOfficeName;

	/**
	 * 工程一覧
	 */
	@PageScope
	public List<ProcessDto> processItems;
	/**
	 * 工程一覧 インデックス
	 */
	@PageScope
	public Integer processIndex;
	/**
	 * 工程名称
	 */
	@PageScope
	@Required(target="doUpdate")
	@Length(maximum=30, target="doUpdate")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doUpdate")
	public String processName;
	/**
	 * 工程名称カナ
	 */
	@PageScope
	@Length(maximum=30, target="doUpdate")
	@RegularExpression( messageId="Eapp0014",pattern = "^[ァ-ヶー 　０-９]*$", target="doUpdate")
	public String processNameKana;
	/**
	 * 一括設定フラグ
	 */
	@PageScope
	public boolean allTenpoProcessFlg;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 一括設定フラグ（hmmma090A3→hmmma090A4遷移用）
	 */
	@SubapplicationScope
	public boolean allTenpoFlg;

	/**
	 * 選択オフィスコード（hmmma090A3→hmmma090A4遷移用）
	 */
	@SubapplicationScope
	public Integer selectOfficeCd;

	/**
	 * 単独店舗フラグ（hmmma090A3→hmmma090A4遷移用）
	 */
	@SubapplicationScope
	public boolean singleOfficeFlg;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma090A4Logic hmma090A4Logic;
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma090A4";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class initialize() throws Exception{

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		if(this.allTenpoFlg){
			this.selectOfficeName = "一括設定";
		}else{
			this.selectOfficeName = this.hmma090A4Logic.selectOfficeName(this.getHansokuUserDto().getCompanyCd(), this.selectOfficeCd);
		}

		//一覧取得
		this.serch();

		//有効機能の取得
		if (appFunctionCds == null) {
			appFunctionCds = hmma090A4Logic.getAppFunctionCdArray(this.getHansokuUserDto().getCompanyCd());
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
	 * 一覧取得
	 */
	private void serch(){

		if(this.allTenpoFlg){
			this.processItems = this.hmma090A4Logic.selectAllTenpoProcess(this.getHansokuUserDto().getCompanyCd());
		}else{
			this.processItems = this.hmma090A4Logic.selectOfficeProcess(this.getHansokuUserDto().getCompanyCd() , this.selectOfficeCd, this.singleOfficeFlg);
		}

	}

	/**
	 * 新しく工程を追加ボタンクリック
	 * @return
	 */
	public Class doInsert(){

		if(this.allTenpoFlg){
			this.hmma090A4Logic.insertAllTenpoProcess(this.getHansokuUserDto().getCompanyCd(), this.processNameForIns, this.processNameKanaForIns, this.getHansokuUserDto().getHaUserId());
		}else{
			this.hmma090A4Logic.insertOfficeProcess(this.getHansokuUserDto().getCompanyCd(), this.selectOfficeCd, this.processNameForIns, this.processNameKanaForIns, this.getHansokuUserDto().getHaUserId());
		}

		this.processNameForIns = null;
		this.processNameKanaForIns = null;

		FacesMessageUtil.addInfoMessage("Iapp1931");

		this.serch();

		return null;
	}

	/**
	 * 保存ボタンクリック
	 * @return
	 */
	public Class doUpdate(){

		if(this.allTenpoFlg){
			this.hmma090A4Logic.updateAllTenpoProcess(this.getHansokuUserDto().getCompanyCd(), this.processItems, this.getHansokuUserDto().getHaUserId());
		}else{
			this.hmma090A4Logic.updateOfficeProcess(this.processItems, this.getHansokuUserDto().getHaUserId());
		}

		FacesMessageUtil.addInfoMessage("Iapp1932");

		this.serch();

		return null;
	}

	/**
	 * 削除ボタンクリック
	 * @return
	 */
	public Class doDelete(){

		if(this.processItems.get(this.processIndex).getItemNum() > 0){
			FacesMessageUtil.addErrorMessage("Eapp1924");
			return null;
		}

		if(this.allTenpoFlg){
			this.hmma090A4Logic.deleteAllTenpoProcess(this.getHansokuUserDto().getCompanyCd(), this.processItems.get(this.processIndex), this.getHansokuUserDto().getHaUserId());
		}else{
			this.hmma090A4Logic.deleteOfficeProcess(this.processItems.get(this.processIndex), this.getHansokuUserDto().getHaUserId());
		}

		FacesMessageUtil.addInfoMessage("Iapp1933");

		this.serch();

		return null;
	}

	/**
	 * 商品一覧
	 * @return
	 */
	public Class<?> doHmma02400(){
		return Hmma02400Page.class;
	}

	/**
	 * 商品グループ
	 * @return
	 */
	public Class<?> doHmma02420(){
		return Hmma02420Page.class;
	}
	/**
	 * 原材料グループ
	 * @return
	 */
	public Class<?> doHmma02421(){
		return Hmma02421Page.class;
	}

	/**
	 * 原材料
	 * @return
	 */
	public Class<?> doHmma02422(){
		return Hmma02422Page.class;
	}

	/**
	 * 在庫管理
	 * @return
	 */
	public Class<?> doHmma02440(){
		return Hmma02440Page.class;
	}

	/**
	 * チケット管理
	 * @return
	 */
	public Class<?> doHmma02474(){
		return Hmma02474Page.class;
	}

	/**
	 * 特定機材管理
	 * @return
	 */
	public Class<?> doHmma02495(){
		return Hmma02495Page.class;
	}

	/**
	 * 商品工程設定画面 遷移
	 * @return
	 */
	public Class<?> doHmma090A3(){
		return Hmma090A3Page.class;
	}

	/**
	 * 商品インポート画面遷移
	 * @return
	 */
	public Class<?> doHmma02404(){
		return Hmma02404Page.class;
	}

	/**
	 * 商品エクスポート画面遷移
	 * @return
	 */
	public Class<?> doHmma02405() {
		return Hmma02405Page.class;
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

	/**
	 * 編集、削除できるか
	 * @return
	 */
	public boolean isProcessEdit(){
		if(this.allTenpoFlg){
			//一括のとき無条件で編集、削除可能
			return true;
		}else{
			//店舗毎のとき
			if(this.processItems.get(this.processIndex).isAllTenpoProcessFlg()){
				//一括設定の工程は編集、削除不可
				return false;
			}else{
				//店舗毎の工程は編集、削除可能
				return true;
			}
		}
	}

	/**
	 * 工程名
	 * @return
	 */
	public String getProcessNameDisp(){
		return this.processItems.get(this.processIndex).getProcessName();
	}

	/**
	 * 工程名フリガナ
	 * @return
	 */
	public String getProcessNameKanaDisp(){
		return this.processItems.get(this.processIndex).getProcessNameKana();
	}

	/**
	 * 商品関連数表示
	 * @return
	 */
	public String getItemNumDisp(){

		Integer itemNum = this.processItems.get(this.processIndex).getItemNum();
		if(itemNum == null || itemNum == 0){
			return "-";
		}else{
			return itemNum.toString();
		}
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getProcessrowStyleClass() {
		return (this.processIndex + 1) % 2 == 0 ? HmConst.CLASS_TABLE_ALT : null;
	}

	/**
	 * 削除ボタンのオンクリック
	 */
	public String getDeleteLinkOnclick(){
		return "linkSubmit('includeChildBody:hmma090A4Form:processItems:" + this.processIndex + ":doDelete')";
	}

	/**
	 * 商品グループの権限フラグ
	 */
	public boolean isHmma02420AuthFlg(){
		return this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, "hmma_hmma024_hmma02420", "hmma_hmma024_hmma02420");
	}

	/**
	 * 在庫管理の権限フラグ
	 */
	public boolean isHmma02440AuthFlg(){
		return this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, "hmma_hmma024_hmma02440", "hmma_hmma024_hmma02440");
	}

	/**
	 * 商品のインポートの権限フラグ
	 */
	public boolean isHmma02404AuthFlg(){
		return this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, "hmma_hmma024_hmma02404", "hmma_hmma024_hmma02404");
	}

	/**
	 * 商品のエクスポートの権限フラグ
	 */
	public boolean isHmma02405AuthFlg(){
		return this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, "hmma_hmma024_hmma02405", "hmma_hmma024_hmma02405");
	}

}
