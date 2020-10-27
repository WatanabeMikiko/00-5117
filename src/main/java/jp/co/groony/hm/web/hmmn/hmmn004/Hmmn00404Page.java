/**
 * 
 */
package jp.co.groony.hm.web.hmmn.hmmn004;

import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CParamMastDto;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.web.hmmn.HmmnPage;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * レセコン連携設定
 * @author h.takahashi
 */
public class Hmmn00404Page extends HmmnPage{

	
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/	

	/**
	 * 会社コード
	 */
	@PageScope
	@Required(target="doSearch")
	public Integer schCompanyCd;
	
	/**
	 * 会社コード
	 */
	@PageScope
	public Integer companyCd;
	/**
	 * 会社名
	 */
	@PageScope
	public String companyNm;
	/**
	 * 暗号化キー
	 */
	@PageScope
	public String encryptKey;
	/**
	 * 本番フラグ
	 */
	@PageScope
	public boolean honbanFlg;

	/**
	 * 店舗Index
	 */
	@PageScope
	public int officeExpIndex;
	/**
	 * 店舗リスト
	 */
	@PageScope
	public List<OfficeExpDto> officeExpItems;	
	/**
	 * 営業所名
	 */
	@PageScope
	public String officeNm;
	/**
	 * 使用有無
	 */
	@PageScope
	public boolean useRezeptLink;
	/**
	 * アラート表示有無
	 */
	@PageScope
	public boolean useAlertDisp;
	/**
	 * レセコンログインID
	 */
	@PageScope
	public String loginId;
	/**
	 * レセコンログインパスワード
	 */
	@PageScope
	public String loginPassword;
	
/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/	
/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/	
/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/	
	/**
	 * 画面ロジック
	 */
	public transient Hmmn00404Logic hmmn00404Logic;
		
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/	
	/**
	 * @return
	 */
	public Class<?> initialize() {
		
		this.schCompanyCd = null;
		
		this.companyCd = null;
		this.companyNm = null;
		this.encryptKey = null;
		this.honbanFlg = false;
		
		this.officeExpItems = null;
		
		return null;
	}
	
	/**
	 * @return
	 */
	public Class<?> prerender() {

		//レイアウト情報設定
		this.setInfoForLayout();
		  
		return null;
	}

	/**
	 * データの更新
	 * @return
	 */
	public Class<?> doSearch() {
		
		if(this.schCompanyCd == null){
			return null;
		}
		
		CompanyDto dto = this.hmmn00404Logic.searchCompany(this.schCompanyCd);
		
		if(dto == null){
			FacesMessageUtil.addInfoMessage("Iapp0007");
			return null;
		}
		
		this.companyCd = dto.getCompanyCd();
		this.companyNm = dto.getCoSyaMei();
		
		this.encryptKey = this.hmmn00404Logic.getParamValue(this.schCompanyCd, HmConst.HMMS_ENCRYPT_KEY_REZEPT_LINK_SENDDATA);
		
		String urlRoot = this.hmmn00404Logic.getParamValue(this.schCompanyCd, HmConst.HMMA_REZEPT_LINK_URL_ROOT);
		if(urlRoot.equals("http://192.168.20.88/ajax")){
			this.honbanFlg = false;
		}else{
			this.honbanFlg = true;
		}
		
		this.officeExpItems = this.hmmn00404Logic.selectOffice(this.schCompanyCd);
		
		this.schCompanyCd = null;
		
		return null;
	}

	/**
	 * データの更新
	 * @return
	 */
	public Class<?> doPostBack() {
		return null;
	}
	
	/**
	 * データの更新
	 * @return
	 */
	public Class<?> doUpdate() {
		
		if(this.companyCd == null){
			FacesMessageUtil.addInfoMessage("Iapp0009");
			return null;
		}
		
		CParamMastDto cpmDto = new CParamMastDto();
		
		this.hmmn00404Logic.deleteCpmList(this.companyCd);
		
		// 暗号化キー
		cpmDto.setCompanyCd(this.companyCd);
		cpmDto.setParamCd(HmConst.HMMS_ENCRYPT_KEY_REZEPT_LINK_SENDDATA);
		cpmDto.setParamValue(this.encryptKey);
		cpmDto.setNote("レセコン送信データ暗号化キー(レセコン側と共通キーのため、変更する場合はレセコン側も同時変更すること)");
		cpmDto.setRegUser(this.tantouEigyouDto.getTaEigyoCd());
		cpmDto.setRegDate(GrDate.getSysTimestamp());
		cpmDto.setUpdUser(this.tantouEigyouDto.getTaEigyoCd());
		cpmDto.setTimestamp(GrDate.getSysTimestamp());
		
		this.hmmn00404Logic.doInsert(cpmDto);
		
		// レセコン連携モード
		cpmDto.setCompanyCd(this.companyCd);
		cpmDto.setParamCd(HmConst.HMMA_REZEPT_LINK_MODE);
		String linkMode = null;
		for(OfficeExpDto office : this.officeExpItems){
			if(office.getUseRezeptLink()){
				if(linkMode == null){
					linkMode = office.getOfficeCd().toString();
				}else{
					linkMode += "," + office.getOfficeCd().toString();
				}
			}
		}
		cpmDto.setParamValue(linkMode);
		cpmDto.setNote("レセコン連携モード(店舗コード設定)※店舗コードの羅列は「,」「 」「:」「;」「.」の５種類で区切ることが出来ます。");
		cpmDto.setRegUser(this.tantouEigyouDto.getTaEigyoCd());
		cpmDto.setRegDate(GrDate.getSysTimestamp());
		cpmDto.setUpdUser(this.tantouEigyouDto.getTaEigyoCd());
		cpmDto.setTimestamp(GrDate.getSysTimestamp());
		
		this.hmmn00404Logic.doInsert(cpmDto);
		
		// アラート表示
		cpmDto.setCompanyCd(this.companyCd);
		cpmDto.setParamCd(HmConst.HMMA_REZEPT_LINK_ALERT);
		String alertDisp = null;
		for(OfficeExpDto office : this.officeExpItems){
			if(office.getUseAlertDisp()){
				if(alertDisp == null){
					alertDisp = office.getOfficeCd().toString();
				}else{
					alertDisp += "," + office.getOfficeCd().toString();
				}
			}
		}
		cpmDto.setParamValue(alertDisp);
		cpmDto.setNote("レセコン連携の確認メッセージに保険区分を表示するか否かド(店舗コード設定)※店舗コードの羅列は「,」「 」「:」「;」「.」の５種類で区切ることが出来ます。");
		cpmDto.setRegUser(this.tantouEigyouDto.getTaEigyoCd());
		cpmDto.setRegDate(GrDate.getSysTimestamp());
		cpmDto.setUpdUser(this.tantouEigyouDto.getTaEigyoCd());
		cpmDto.setTimestamp(GrDate.getSysTimestamp());
		
		this.hmmn00404Logic.doInsert(cpmDto);
		
		// レセコン連携モード
		cpmDto.setCompanyCd(this.companyCd);
		cpmDto.setParamCd(HmConst.HMMA_REZEPT_LINK_ADDNEW_URL);
		cpmDto.setParamValue("/newregistration.php");
		cpmDto.setNote("レセコン連携新規患者入力URL");
		cpmDto.setRegUser(this.tantouEigyouDto.getTaEigyoCd());
		cpmDto.setRegDate(GrDate.getSysTimestamp());
		cpmDto.setUpdUser(this.tantouEigyouDto.getTaEigyoCd());
		cpmDto.setTimestamp(GrDate.getSysTimestamp());
		
		this.hmmn00404Logic.doInsert(cpmDto);
		
		// レセコン連携モード
		cpmDto.setCompanyCd(this.companyCd);
		cpmDto.setParamCd(HmConst.HMMA_REZEPT_LINK_CASHRECEIPT_URL);
		cpmDto.setParamValue("/cashreceiptaj.php");
		cpmDto.setNote("レセコン連携支払額取得URL");
		cpmDto.setRegUser(this.tantouEigyouDto.getTaEigyoCd());
		cpmDto.setRegDate(GrDate.getSysTimestamp());
		cpmDto.setUpdUser(this.tantouEigyouDto.getTaEigyoCd());
		cpmDto.setTimestamp(GrDate.getSysTimestamp());
		
		this.hmmn00404Logic.doInsert(cpmDto);
		
		// レセコン連携モード
		cpmDto.setCompanyCd(this.companyCd);
		cpmDto.setParamCd(HmConst.HMMA_REZEPT_LINK_ECALIDCHECK_URL);
		cpmDto.setParamValue("/ecalidcheck.php");
		cpmDto.setNote("レセコン連携患者ID存在チェックURL");
		cpmDto.setRegUser(this.tantouEigyouDto.getTaEigyoCd());
		cpmDto.setRegDate(GrDate.getSysTimestamp());
		cpmDto.setUpdUser(this.tantouEigyouDto.getTaEigyoCd());
		cpmDto.setTimestamp(GrDate.getSysTimestamp());
		
		this.hmmn00404Logic.doInsert(cpmDto);
		
		// レセコン連携モード
		cpmDto.setCompanyCd(this.companyCd);
		cpmDto.setParamCd(HmConst.HMMA_REZEPT_LINK_ECALLOGIN_URL);
		cpmDto.setParamValue("/ecallogin.php");
		cpmDto.setNote("レセコン連携来院入力URL");
		cpmDto.setRegUser(this.tantouEigyouDto.getTaEigyoCd());
		cpmDto.setRegDate(GrDate.getSysTimestamp());
		cpmDto.setUpdUser(this.tantouEigyouDto.getTaEigyoCd());
		cpmDto.setTimestamp(GrDate.getSysTimestamp());
		
		this.hmmn00404Logic.doInsert(cpmDto);
		
		// レセコン連携モード
		cpmDto.setCompanyCd(this.companyCd);
		cpmDto.setParamCd(HmConst.HMMA_REZEPT_LINK_KAIINNOSETTER_URL);
		cpmDto.setParamValue("/kaiinnosetter.php");
		cpmDto.setNote("レセコン連携公開会員番号更新URL");
		cpmDto.setRegUser(this.tantouEigyouDto.getTaEigyoCd());
		cpmDto.setRegDate(GrDate.getSysTimestamp());
		cpmDto.setUpdUser(this.tantouEigyouDto.getTaEigyoCd());
		cpmDto.setTimestamp(GrDate.getSysTimestamp());
		
		this.hmmn00404Logic.doInsert(cpmDto);
		
		// レセコン連携モード
		cpmDto.setCompanyCd(this.companyCd);
		cpmDto.setParamCd(HmConst.HMMA_REZEPT_LINK_URL_ROOT);
		if(this.honbanFlg){
			cpmDto.setParamValue("https://rezept01.power-k.jp/ajax");
		}else{
			cpmDto.setParamValue("http://192.168.20.88/ajax");
		}
		cpmDto.setNote("レセコン連携URLのrootパス");
		cpmDto.setRegUser(this.tantouEigyouDto.getTaEigyoCd());
		cpmDto.setRegDate(GrDate.getSysTimestamp());
		cpmDto.setUpdUser(this.tantouEigyouDto.getTaEigyoCd());
		cpmDto.setTimestamp(GrDate.getSysTimestamp());
		
		this.hmmn00404Logic.doInsert(cpmDto);
	
		// レセコン連携モード
		cpmDto.setCompanyCd(this.companyCd);
		cpmDto.setParamCd(HmConst.HMMA_REZEPT_LINK_USER_NAME);
		String loginId = "";
		for(OfficeExpDto office : this.officeExpItems){
			if(!GrStr.isBlank(office.getLoginId())){
				if(loginId == null){
					loginId = office.getOfficeCd().toString() + "|" + office.getLoginId();
				}else{
					loginId += "," + office.getOfficeCd().toString() + "|" + office.getLoginId();
				}
			}
		}
		cpmDto.setParamValue(loginId);
		cpmDto.setNote("レセコン連携用ユーザー名(店舗コード|ユーザー名)※[店舗コード|ユーザー名]の羅列は「,」「 」「:」「;」「.」の５種類で区切ることが出来ます。");
		cpmDto.setRegUser(this.tantouEigyouDto.getTaEigyoCd());
		cpmDto.setRegDate(GrDate.getSysTimestamp());
		cpmDto.setUpdUser(this.tantouEigyouDto.getTaEigyoCd());
		cpmDto.setTimestamp(GrDate.getSysTimestamp());
		
		this.hmmn00404Logic.doInsert(cpmDto);
		
		// レセコン連携モード
		cpmDto.setCompanyCd(this.companyCd);
		cpmDto.setParamCd(HmConst.HMMA_REZEPT_LINK_USER_PASS);
		String loginPassword = "";
		for(OfficeExpDto office : this.officeExpItems){
			if(!GrStr.isBlank(office.getLoginPassword())){
				if(loginPassword == null){
					loginPassword = office.getOfficeCd().toString() + "|" + office.getLoginPassword();
				}else{
					loginPassword += "," + office.getOfficeCd().toString() + "|" + office.getLoginPassword();
				}
			}
		}
		cpmDto.setParamValue(loginPassword);
		cpmDto.setNote("レセコン連携用パスワード(店舗コード|パスワード)※[店舗コード|パスワード]の羅列は「,」「 」「:」「;」「.」の５種類で区切ることが出来ます。");
		cpmDto.setRegUser(this.tantouEigyouDto.getTaEigyoCd());
		cpmDto.setRegDate(GrDate.getSysTimestamp());
		cpmDto.setUpdUser(this.tantouEigyouDto.getTaEigyoCd());
		cpmDto.setTimestamp(GrDate.getSysTimestamp());
		
		this.hmmn00404Logic.doInsert(cpmDto);
		
		// 画面初期化
		this.initialize();
		
		FacesMessageUtil.addInfoMessage("Iapp000a");
		
		return null;
	}
	

    /**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getOfficeExpRowStyleClass() {
		return (officeExpIndex + 1) % 2 == 0 ? HmConst.CLASS_EVEN : HmConst.CLASS_ODD;
	}

	/**
	 * HMMN用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return HmConst.HMMN_LAYOUT_HTML;
	}
}
