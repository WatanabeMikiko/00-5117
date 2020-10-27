/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma004;



import java.io.File;
import java.io.IOException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.MgsmSendCountDto;
import jp.co.groony.hm.logic.HmKokyakuDataIOLogic;
import jp.co.groony.hm.logic.HmKokyakuKanriGroupLogic;
import jp.co.groony.hm.logic.MailMagazineLogic;
import jp.co.groony.hm.web.hmma.HmmaPage;
import jp.co.groony.hm.web.hmma.hmma005.Hmma00500Page;
import jp.co.groony.hm.web.hmma.hmma005.Hmma00523Page;
import jp.co.groony.hm.web.hmma.hmma005.Hmma00554IfPage;
import jp.co.groony.hm.web.hmma.hmma005.Hmma00557Page;
import jp.co.groony.hm.web.hmma.hmma007.Hmma00700Page;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * メルマガ管理機能　スーパークラス
 * @author T.Anzawa
 *
 */
public abstract class Hmma004Page extends HmmaPage{

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 現在までの総配信数
	 */
	@PageScope
	public int allSendCnt;
	/**
	 * 最大配信可能件数
	 */
	@PageScope
	public int maxSendCnt;

	/**
	 * 今月配信可能件数
	 */
	@PageScope
	public int monthsendAbleCnt;

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/
	/**
	 * 存在チェック用のメルマガ名（ajaxパラメータ）
	 */
	@PageScope
	public String chkMgName;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * メルマガ一覧画面のメルマガ名【検索キー】
	 */
	@SubapplicationScope
	public String schMgName;
	/**
	 * メルマガ一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum00400;
	/**
	 * メルマガ一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType00400;
	/**
	 * メルマガ一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit00400;

	/**
	 * クーポンテンプレート一覧画面のテンプレート名【検索キー】
	 */
	@SubapplicationScope
	public String schCtName;
	/**
	 * クーポンテンプレート一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum00412;
	/**
	 * クーポンテンプレート一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType00412;
	/**
	 * クーポンテンプレート一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit00412;


	/**
	 * メルマガ一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum00402;
	/**
	 * メルマガ一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType00402;
	/**
	 * メルマガ一覧画面の１ページのデータ表示件数
	 */
	@SubapplicationScope
	@Required
	public String pageLimit00402;


/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * サブメニューのメルマガ配信リンクの権限フラグ
	 */
	@PageScope
	public boolean doHmma00500999AuthFlg;
	/**
	 * サブメニューの購読フォーム管理リンクの権限フラグ
	 */
	@PageScope
	public boolean doHmma00600999AuthFlg;
	/**
	 * サブメニューのメルマガテンプレリンクの権限フラグ
	 */
	@PageScope
	public boolean doHmma00700999AuthFlg;

	/**
	 * サブメニューのメルマガ作成リンクの権限フラグ
	 */
	@PageScope
	public boolean doHmma00507999AuthFlg;

	/**
	 * サブメニューの読者グループ作成リンクの権限フラグ
	 */
	@PageScope
	public boolean doHmma00405999AuthFlg;

	/**
	 * ステップメール作成リンクの権限フラグ
	 */
	@PageScope
	public boolean doHmma00557999AuthFlg;
/*----------------------------------------------*/
/* ロジック										*/
/*----------------------------------------------*/
	/**
	 * メルマガ共通ロジック
	 */
	public transient MailMagazineLogic mailMagazineLogic;

	/**
	 * 顧客グループテーブル共通ロジック
	 */
	public transient HmKokyakuKanriGroupLogic hmKokyakuKanriGroupLogic;

	/**
	 * 顧客移行処理共通ロジック
	 */
	public transient HmKokyakuDataIOLogic hmKokyakuDataIOLogic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * QRコードファイルの存在チェック
	 * @param companyCd
	 * @param mgNo
	 * @return 存在すればtrue
	 * @throws IOException
	 */
	protected boolean existQrCode(Integer companyCd, Integer mgNo )throws IOException{

		String rootDir = hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY);
		String mgQrPath =rootDir + File.separator + HmConst.COMPANY_FOLDER_NAME + File.separator
				+ companyCd + File.separator + HmConst.MG_FOLDER_NAME + File.separator + mgNo;


       	String moMgQrPath = mgQrPath + File.separator + "mo_" + HmConst.MG_QR_FILE_NAME;
       	//フォルダ生成
       	if (GrFile.isExistFile(moMgQrPath)) {
       		return true;
       	} else {
       		return false;
       	}

	}

	/**
	 * QRコードファイルの生成
	 * @param companyCd
	 * @param mgNo
	 * @throws IOException
	 */
	protected void createQrCode(Integer companyCd, Integer mgNo )throws IOException{

		//QRコードの作成
		String hmmaSvurl = this.hmProp.rPropStr(HmConst.HM_LOGIN_ROOT_PROPKEY);

    	//PCテキストリンク
       	String pcMgUrl = hmmaSvurl + "melmaga/reader_link/pc/?companyCd=" + companyCd + "&mgNo=" + mgNo;

    	//モバイルテキストリンク
       	String moMgUrl = hmmaSvurl + "melmaga/reader_link/mobile/?companyCd=" + companyCd + "&mgNo=" + mgNo;

    	//空メール登録リンク
       	//String emptMgUrl = "mailto:" + this.hmCommonLogic.getStrParam(null, null, HmConst.HMMA006_EMP_REG_MAIL_RECIVER_ADDRESS) + "?subject=" + this.getHansokuUserDto().getCompanyCd() + "-" + this.mgNoPd00460;
       	String emptMgUrlAuSoft = "MAILTO:" + this.hmCommonLogic.getStrParam(null, null, HmConst.HMMA006_EMP_REG_MAIL_RECIVER_ADDRESS) + "\nSUBJECT:" + companyCd + "-" + mgNo + "\nBODY:";
       	String emptMgUrlDocomo = "MATMSG:TO:" + this.hmCommonLogic.getStrParam(null, null, HmConst.HMMA006_EMP_REG_MAIL_RECIVER_ADDRESS) + ";SUB:" + companyCd + "-" + mgNo + ";BODY:;;";

    	//空メール解約リンク
       	String emptDelMgUrl = "mailto:" + this.hmCommonLogic.getStrParam(null, null, HmConst.HMMA006_EMP_QUIT_MAIL_RECIVER_ADDRESS) + "?subject=" + companyCd + "-" + mgNo;

		String rootDir = hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY);
		String mgQrPath =rootDir + File.separator + HmConst.COMPANY_FOLDER_NAME + File.separator
				+ companyCd + File.separator + HmConst.MG_FOLDER_NAME + File.separator + mgNo;

       	//フォルダ生成
       	if (!GrFile.isExistFile(mgQrPath)) {
       		GrFile.makeDirectory(mgQrPath);
       	}
       	//ファイルの削除
       	String pcMgQrPath = mgQrPath + File.separator + "pc_" + HmConst.MG_QR_FILE_NAME;
       	if (GrFile.isExistFile(pcMgQrPath)) {
       		GrFile.del(pcMgQrPath);
       	}
		//GrStr.createQRCode(pcMgUrl, pcMgQrPath);

       	String moMgQrPath = mgQrPath + File.separator + "mo_" + HmConst.MG_QR_FILE_NAME;
       	if (GrFile.isExistFile(moMgQrPath)) {
       		GrFile.del(moMgQrPath);
       	}
		GrStr.createQRCode(moMgUrl, moMgQrPath);

       	String emptMgQrPathAuSoft = mgQrPath + File.separator + "emptausoft_" + HmConst.MG_QR_FILE_NAME;
       	if (GrFile.isExistFile(emptMgQrPathAuSoft)) {
       		GrFile.del(emptMgQrPathAuSoft);
       	}
		GrStr.createQRCode(emptMgUrlAuSoft, emptMgQrPathAuSoft);

       	String emptMgQrPathDocomo = mgQrPath + File.separator + "emptdocomo_" + HmConst.MG_QR_FILE_NAME;
       	if (GrFile.isExistFile(emptMgQrPathDocomo)) {
       		GrFile.del(emptMgQrPathDocomo);
       	}
		GrStr.createQRCode(emptMgUrlDocomo, emptMgQrPathDocomo);

       	String emptDelMgQrPath = mgQrPath + File.separator + "empt_del_" + HmConst.MG_QR_FILE_NAME;
       	if (GrFile.isExistFile(emptDelMgQrPath)) {
       		GrFile.del(emptDelMgQrPath);
       	}
		//GrStr.createQRCode(emptDelMgUrl, emptDelMgQrPath);

	}


	/**
	 * メルマガ名存在チェック
	 * @return
	 * 		true  : 同一のメルマガ名あり
	 * 		false : 同一のメルマガ名なし
	 */
	public boolean ajaxChkMgName(){

		if(null == this.chkMgName) throw new SRuntimeException("Eapp0001");

		//存在チェック
		boolean ret = this.mailMagazineLogic.chkMgName(this.hansokuUserDto.getCompanyCd(), GrStr.cnvZenkaku(this.chkMgName));
		return ret;
	}

	/**
	 * 配信メルマガ一覧画面遷移処理（サブメニュー）
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doFinishHmma00500() {

		return Hmma00500Page.class;
	}

	/**
	 * ステップメール一覧画面遷移処理（サブメニュー）
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doFinishHmma00557() {

		return Hmma00557Page.class;
	}
	/**
	 * 購読フォーム作成画面遷移処理（サブメニュー）
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma00600() {

		return Hmma00460Page.class;
	}
	/**
	 * テンプレート一覧画面遷移処理（サブメニュー）
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doFinishHmma00700() {

		return Hmma00700Page.class;
	}

	/**
	 * 読者登録フォーム画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doHmma00405() throws SRuntimeException, IOException {

		return Hmma00405Page.class;
	}

	/**
	 * 読者一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.NEVER)
	public Class<?> doFinishHmma00400() throws SRuntimeException, IOException {

		return Hmma00400Page.class;
	}

	/**
	 * クーポンテンプレート管理画面遷移
	 * @return
	 */
	public Class<?> doHmma00402() {

		return Hmma00402Page.class;
	}


	/**
	 * クーポンテンプレート管理画面遷移
	 * @return
	 */
	public Class<?> doFinishHmma00412() {

		return Hmma00412Page.class;
	}

	/**
	 * クーポンテンプレート作成画面遷移
	 * @return
	 */
	public Class<?> doHmma00413() {

		return Hmma00413Page.class;
	}


	/**
	 * 新規登録画面遷移（ウイザード版）
	 * @return
	 */
	public Class<?> doFinishHmma00554If() throws IOException {

		//メルマガ登録画面の共通初期処理
		mailMagazineLogic.regMailMagazineInit(hansokuUserDto.getCompanyCd(), hansokuUserDto.getHaUserId(), this.request.getRequestedSessionId(), this.hmProp);

		return Hmma00554IfPage.class;
	}

	/**
	 * 今月送信可能メルマガ件数
	 *
	 */
	public void getMailSendAbleCnt() throws IOException {

		CompanyDto coDto = this.mailMagazineLogic.getCompanyDto(hansokuUserDto.getCompanyCd());

		//現在までのメルマガ総配信数の設定
		this.allSendCnt = this.mailMagazineLogic.getAllSendCnt(this.hansokuUserDto.getCompanyCd());
		//メルマガ最大配信可能件数
		this.maxSendCnt = this.mailMagazineLogic.getMaxSendCnt(this.hansokuUserDto.getCompanyCd());

		//月間配信可能数
		Integer monthlyCnt = this.hmCommonLogic.getIntegerParam(hansokuUserDto.getCompanyCd(), null, "mg.init.purchase.cnt");
		//オプションで毎月の配信件数を追加している場合
		//毎月の配信数を加える
		if (coDto.getCoMgMonthlyAddCnt() != null && coDto.getCoMgMonthlyAddCnt() > 0) {
			monthlyCnt += (this.hmCommonLogic.getIntegerParam(null, null, "mg.add.monthly.purchase.cnt") * coDto.getCoMgMonthlyAddCnt());
		}

		//配信月のメルマガ総配信数を取得
		int allMgSendCnt = 0;
		MgsmSendCountDto mgsmSendCountDto = this.mailMagazineLogic.getMonthlyMailSendedCnt(hansokuUserDto.getCompanyCd(),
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
			this.monthsendAbleCnt = monthlyCnt - allMgSendCnt - kokyakuCnt2 + kaisuuZan;

		//超えている場合は回数券の残数
		} else {
			this.monthsendAbleCnt = kaisuuZan;
		}
		if (this.monthsendAbleCnt < 0) {
			this.monthsendAbleCnt = 0;
		}

	}

	/**
	 * 署名一覧画面遷移
	 * @return
	 */
	public Class<?> doFinishHmma00523() {

		return Hmma00523Page.class;
	}

	/**
	 * POS契約有り
	 *
	 * @return
	 */
	public boolean isContractPos() {

		return mailMagazineLogic.isPosUse(hansokuUserDto.getCompanyCd());
	}

	/**
	 * 指定された販促ユーザーが全店所属かどうかを確認する
	 * @param companyCd 会社コード
	 * @param haUserId 販促ユーザＩＤ
	 * @return 指定された販促ユーザーが全店所属であれば true
	 */
	protected boolean isAllTenpoUser(Integer companyCd, String haUserId) {return "0".equals(this.tenpoGroupDao.selectSyozokuTenpoGroup(companyCd, haUserId).getTenpoGroupKbn());}
}
