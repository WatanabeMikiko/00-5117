/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma002;

import java.io.IOException;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.MgsmSendCountDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KounyuOfficeFileSizeLimitDto;
import jp.co.groony.hm.dto.MgsmSendCountDto;
import jp.co.groony.hm.logic.MailMagazineLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.LongRange;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * オプションの変更
 *
 * @author h.ikemoto
 *
 */
public class Hmma00218Page extends Hmma002Page{

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * アプリケーション利用アカウント数
	 */
	@SubapplicationScope
	public String coAppAccunt;

	/**
	 * アプリケーション利用アカウント数リスト
	 */
	@PageScope
	public List<FormListDto> coAppAccuntItems;

	/**
	 * アプリケーション利用アカウント数（１０人以上）
	 */
	@SubapplicationScope
	@NumberLength(integralMax=9, target="doNext")
	@LongRange(minimum = 10 ,target="doNext")
	public Integer coAppAccuntOver;

	/**
	 * メールBOXサイズ
	 */
	@SubapplicationScope
	@Required(target="doNext")
	public Integer coMailBoxSize;

	/**
	 * メールBOXサイズリスト
	 */
	@PageScope
	public List<FormListDto> coMailBoxSizeItems;

	/**
	 * メールアプリケーション数
	 */
	@SubapplicationScope
	@Required(target="doNext")
	public Integer coMailAppCnt;

	/**
	 * メールアプリケーション数リスト
	 */
	@PageScope
	public List<FormListDto> coMailAppCntItems;

	/**
	 * メールフォルダ数
	 */
	@SubapplicationScope
	@Required(target="doNext")
	public Integer coMailFolderCnt;

	/**
	 * メールフォルダ数リスト
	 */
	@PageScope
	public List<FormListDto> coMailFolderCntItems;

	/**
	 * メルマガ契約時に与えられる初期配信可能件数
	 */
	@SubapplicationScope
	public Integer mgInitPurchaseCnt;

	/**
	 * メルマガ配信数追加購入の1購入あたりの追加配信数
	 */
	@SubapplicationScope
	public Integer mgAddaPurchaseCnt;

	/**
	 * メルマガ配信数追加購入数
	 */
	@SubapplicationScope
	@NumberLength(integralMax=9, target="doNext")
	public Integer coMgKounyuCnt;

	/**
	 * メルマガ追加配信数数リスト
	 */
	@SubapplicationScope
	public List<FormListDto> coMgAddMonthlyCntItems;

	/**
	 * メルマガ毎月追加配信数
	 */
	@SubapplicationScope
	public Integer coMgAddMonthlyCnt;

	/**
	 * メルマガ毎月追加単位数
	 */
	@SubapplicationScope
	public Integer mgAddMonthlyPurchaseCnt;

	/**
	 * 顧客管理レコード数
	 */
	@SubapplicationScope
	@Required(target="doNext")
	public Integer coKokyakuRecordCnt;

	/**
	 * 顧客管理レコード数リスト
	 */
	@PageScope
	public List<FormListDto> coKokyakuRecordCntItems;

	/**
	 * グループ企業用統合アプリケーション
	 */
	@SubapplicationScope
	public Boolean coAppGroup;

	/**
	 * 最強管理者フラグメニュー有効用
	 */
	@PageScope
	public boolean haAdminUserFlgMenu;

	/**
	 * 店舗ごとのファイル容量制限サイズ
	 */
	@SubapplicationScope
	public List<KounyuOfficeFileSizeLimitDto> kounyuOfficeFileSizeLimitDtoItems;
	public int kounyuOfficeFileSizeLimitDtoIndex;

	/**
	 * 店舗コード
	 */
	@PageScope
	public Integer officeCd;

	/**
	 * 店舗名
	 */
	@PageScope
	public String ofName;

	/**
	 * ファイル容量制限サイズ
	 */
	@PageScope
	@Required(target="doNext")
	public Long sizeLimit;

	/**
	 * 編集前ファイル容量制限サイズ
	 */
	@PageScope
	public Long preSizeLimit;
	/**
	 * ファイル容量制限サイズリスト
	 */
	@PageScope
	public List<FormListDto> sizeLimitItems;


/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public Hmma00218Logic hmma00218Logic;

	/**
	 * メルマガ共通ロジック
	 */
	public transient MailMagazineLogic mailMagazineLogic;

	/**
	 * 月別配信総数(DI対象)
	 */
	public MgsmSendCountDao mgsmSendCountDao;

	/**
	 * 会社TBL DAO
	 */
	public CompanyDao companyDao;

	/**
	 * 次画面ID
	 */
	protected static final String NEXT_PAGE_ID = "/view/hmma/hmma002/hmma00219.html";
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> initialize() throws IOException {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

    	//最強管理者フラグ
    	this.haAdminUserFlgMenu = this.getHansokuUserDto().isHaAdminUserFlg();

		//会社データの取得
		CompanyDto cDto = this.hmma00218Logic.getCompanyInfo(this.getHansokuUserDto().getCompanyCd());

		// ユーザアカウント数リスト取得
		this.coAppAccuntItems =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_APP_ACCUNT );
		if (!Hmma00218Page.NEXT_PAGE_ID.equals(this.previousViewId)) {
			this.coAppAccuntOver = null;
			//9人以下
			if (cDto.getCoAppAccunt() <= 9) {
				this.coAppAccunt = cDto.getCoAppAccunt().toString();
			} else {
    			this.coAppAccunt = null;
    			this.coAppAccuntOver = cDto.getCoAppAccunt();
    		}
		}

		// メールBOXサイズリスト取得
		this.coMailBoxSizeItems =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_MAIL_BOX_SIZE );
		if (!Hmma00218Page.NEXT_PAGE_ID.equals(this.previousViewId)) {
			this.coMailBoxSize = cDto.getCoMailBoxSize();
		}

		// メールアプリケーション数リスト取得
		this.coMailAppCntItems =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_MAIL_APP_CNT );
		if (!Hmma00218Page.NEXT_PAGE_ID.equals(this.previousViewId)) {
			this.coMailAppCnt = cDto.getCoMailAppCnt();
		}

		// メールフォルダ数リスト取得
		//2010/09/02 ikemoto メールフォルダー数の削除
		/*
		this.coMailFolderCntItems =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_MAIL_FOLDER_CNT );
		if (!this.NEXT_PAGE_ID.equals(this.previousViewId)) {
			this.coMailFolderCnt = cDto.getCoMailFolderCnt();
		}
		*/

		// 顧客管理レコード数リスト取得
		this.coKokyakuRecordCntItems =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_KOKYAKU_RECORD_CNT );
		if (!Hmma00218Page.NEXT_PAGE_ID.equals(this.previousViewId)) {
			this.coKokyakuRecordCnt = cDto.getCoKokyakuRecordCnt();
		}

		//メルマガ配信数追加購入の1購入あたりの追加配信数
		if (!Hmma00218Page.NEXT_PAGE_ID.equals(this.previousViewId)) {
			this.mgAddaPurchaseCnt = this.hmCommonLogic.getIntegerParam(null, null, "mg.adda.purchase.cnt");
		}

		// メルマガ配信追加数リスト取得
		this.coMgAddMonthlyCntItems =
			this.hmCommonLogic.getFormList( null, HmConst.HCD_MAILMAGA_ADD_CNT );
		if (!Hmma00218Page.NEXT_PAGE_ID.equals(this.previousViewId)) {
			this.coMgAddMonthlyCnt = cDto.getCoMgMonthlyAddCnt();
		}

    	//メルマガ追加月単位数
		if (!Hmma00218Page.NEXT_PAGE_ID.equals(this.previousViewId)) {
			this.mgAddMonthlyPurchaseCnt = this.hmCommonLogic.getIntegerParam( null, null, "mg.add.monthly.purchase.cnt" );
		}

		/*
		//メルマガ契約時に与えられる初期配信可能件数
		if (this.mgInitPurchaseCnt == null) {
    		this.mgInitPurchaseCnt = this.hmCommonLogic.getIntegerParam(null, null, "mg.init.purchase.cnt");
    		//現在までの追加購入数を加える
    		if (cDto.getCoMgKounyuCnt() != null && cDto.getCoMgKounyuCnt() > 0) {
    			this.mgInitPurchaseCnt += this.mgAddaPurchaseCnt*cDto.getCoMgKounyuCnt();
    		}
    		//現在までの送信件数を引く
    		if (cDto.getCoMgTotalSendcnt() != null && cDto.getCoMgTotalSendcnt() > 0) {
    			this.mgInitPurchaseCnt -= cDto.getCoMgTotalSendcnt();
    		}
		}
		*/

		CompanyDto coDto = this.companyDao.selectById(hansokuUserDto.getCompanyCd());

		//月間配信可能数
		Integer monthlyCnt = this.hmCommonLogic.getIntegerParam(hansokuUserDto.getCompanyCd(), null, "mg.init.purchase.cnt");
		//毎月の配信数を加える
		if (coDto.getCoMgMonthlyAddCnt() != null && coDto.getCoMgMonthlyAddCnt() > 0) {
			monthlyCnt += (this.hmCommonLogic.getIntegerParam(null, null, "mg.add.monthly.purchase.cnt") * coDto.getCoMgMonthlyAddCnt());
		}

		//配信月のメルマガ総配信数を取得
		int allMgSendCnt = 0;
		MgsmSendCountDto mgsmSendCountDto = mgsmSendCountDao.selectById(hansokuUserDto.getCompanyCd(),
				mailMagazineLogic.getSendMonth(hansokuUserDto.getCompanyCd(), GrDate.getSysTimestamp()));
		if (mgsmSendCountDto != null) {
			allMgSendCnt = mgsmSendCountDto.getMgsmCount();
		}

		// 限定検索設定の取得
		boolean isLimitedDisplayKokyaku1 = super.isLimitedDisplayKokyaku1() & !isAllTenpoUser(hansokuUserDto.getCompanyCd(), hansokuUserDto.getHaUserId());

		//配信月に配信予定の配信対象顧客数の合計を取得
		int kokyakuCnt2 = this.mailMagazineLogic.getTotalCntForSendExpectedMg(
				hansokuUserDto.getCompanyCd(), GrDate.getSysTimestamp(), isLimitedDisplayKokyaku1, hansokuUserDto.getHaUserId());


		//回数券の利用回数から回数券の残数を取得
		Integer addCnt = this.hmCommonLogic.getIntegerParam(hansokuUserDto.getCompanyCd(), null, "mg.adda.purchase.cnt");
		addCnt = coDto.getCoMgKounyuCnt().intValue() * addCnt.intValue();
		if (coDto.getCoMgKounyuCntUse() == null) {
			coDto.setCoMgKounyuCntUse(0);
		}
		Integer kaisuuZan = addCnt - coDto.getCoMgKounyuCntUse();
		//今月配信可能件数（３００-今月配信数-今月配信予定数＋回数件の残数)
		//配信済み、予定が３００以内ならば（３００-今月配信数-今月配信予定数＋回数券の残数)
		if ((monthlyCnt - allMgSendCnt - kokyakuCnt2) > 0) {
			this.mgInitPurchaseCnt = monthlyCnt - allMgSendCnt - kokyakuCnt2 + kaisuuZan;

		//超えている場合は回数券の残数
		} else {
			this.mgInitPurchaseCnt = kaisuuZan;
		}

		//グループ企業用統合アプリケーション
		if (this.coAppGroup == null) {
			this.coAppGroup = cDto.isCoAppGroup();
		}

		//ファイル容量制限サイズリスト
		if (this.sizeLimitItems == null) {
			this.sizeLimitItems = this.hmCommonLogic.getFormList( null, HmConst.HCD_SIZE_LIMIT );
		}
		if (this.kounyuOfficeFileSizeLimitDtoItems == null) {
			this.kounyuOfficeFileSizeLimitDtoItems = this.hmma00218Logic.getOfficeFileSizeLimit(this.getHansokuUserDto().getCompanyCd(), this.getHansokuUserDto().getTenpoGroupNo());
		}

		return null;
	}

	/**
	 * ジョイントメールの契約あり
	 * @return
	 */
	public boolean isMailProOwn() {
    	return hmma00218Logic.isOwn(this.getHansokuUserDto().getCompanyCd(), HmConst.SERVICE_CD_PRO);
	}

	/**
	 * メールマガジンの契約あり
	 * @return
	 */
	public boolean isMailMagazineOwn() {
    	return hmma00218Logic.isOwn(this.getHansokuUserDto().getCompanyCd(), HmConst.SERVICE_CD_MM);
	}

	/**
	 * 確認画面へ遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="coAppAccunt,coAppAccuntOver,coMailBoxSize,coMailAppCnt,coMailFolderCnt,mgInitPurchaseCnt,mgAddaPurchaseCnt,coMgKounyuCnt,coKokyakuRecordCnt,coAppGroup,coMgAddMonthlyCnt,mgAddMonthlyPurchaseCnt,kounyuOfficeFileSizeLimitDtoItems")
	public Class<?> doNext() throws Exception {

		//アカウント未入力の場合はエラー
		if (GrStr.isBlank(this.coAppAccunt) && this.coAppAccuntOver == null) {
    		throw new SRuntimeException("Eapp1024");
		}

		//変更なしならばエラー
		if (!hmma00218Logic.isChanged(this)) {
    		throw new SRuntimeException("Eapp1025");
		}

		//一覧画面に遷移
		return Hmma00219Page.class;
	}


	/**
	 * @return
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

        //レイアウト情報設定
        this.setInfoForLayout();

		return null;
	}

	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 指定された販促ユーザーが全店所属かどうかを確認する
	 * @param companyCd 会社コード
	 * @param haUserId 販促ユーザＩＤ
	 * @return 指定された販促ユーザーが全店所属であれば true
	 */
	protected boolean isAllTenpoUser(Integer companyCd, String haUserId) {return "0".equals(this.tenpoGroupDao.selectSyozokuTenpoGroup(companyCd, haUserId).getTenpoGroupKbn());}
}
