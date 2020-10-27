/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma005;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.MgsmSendCountDto;
import jp.co.groony.hm.logic.HmKokyakuDataIOLogic;
import jp.co.groony.hm.logic.HmKokyakuKanriGroupLogic;
import jp.co.groony.hm.logic.MailMagazineLogic;
import jp.co.groony.hm.web.hmma.HmmaPage;
import jp.co.groony.hm.web.hmma.hmma004.Hmma00400Page;
import jp.co.groony.hm.web.hmma.hmma004.Hmma00405Page;
import jp.co.groony.hm.web.hmma.hmma004.Hmma00412Page;
import jp.co.groony.hm.web.hmma.hmma004.Hmma00460Page;
import jp.co.groony.hm.web.hmma.hmma007.Hmma00700Page;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * ページクラスの機能階層スーパークラス
 * [配信メルマガ機能]
 * @author T.Anzawa
 *
 */
public abstract class Hmma005Page extends HmmaPage{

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
	 * メルマガプルダウンリストで選択されているメルマガ番号（ajaxパラメータ）
	 */
	@PageScope
	public Integer mgNoPdValue;
	/**
	 * 存在チェック用のメルマガ名（ajaxパラメータ）
	 */
	@PageScope
	public String chkSmgTitle;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 配信メルマガ一覧画面のメルマガ番号【検索キー】
	 */
	@SubapplicationScope
	public Integer mgNoPd00500;
	/**
	 * 配信メルマガ一覧画面の配信メルマガタイトル【検索キー】
	 */
	@SubapplicationScope
	public String schSmgTitle;
	/**
	 * 配信メルマガ一覧画面の配信ステータス【検索キー】
	 */
	@SubapplicationScope
	public String schSmgSendStatus;
	/**
	 * 配信メルマガ一覧画面の配信日FROM【検索キー】
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd", target="doSerch")
	public Timestamp schSmgSendDatetimeFrom;
	/**
	 * 配信メルマガ一覧画面の配信日TO【検索キー】
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd", target="doSerch")
	public Timestamp schSmgSendDatetimeTo;
	/**
	 * 配信メルマガ一覧画面のページ番号
	 */
	@SubapplicationScope
	public int pageNum00500;
	/**
	 * 配信メルマガ一覧画面のソートタイプ
	 */
	@SubapplicationScope
	public String sortType00500;
	/**
	 * 配信メルマガ一覧画面の１ページのデータ表示件数【検索キー】
	 */
	@SubapplicationScope
	@Required
	public String pageLimit00500;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * サブメニューのメルマガ配信リンクの権限フラグ
	 */
	@PageScope
	public boolean doHmma00500999AuthFlg;
	/**
	 * サブメニューのメルマガ管理リンクの権限フラグ
	 */
	@PageScope
	public boolean doHmma00400999AuthFlg;
	/**
	 * サブメニューのメルマガ作成リンクの権限フラグ
	 */
	@PageScope
	public boolean doHmma00507999AuthFlg;
	/**
	 * サブメニューの購読フォーム管理リンクの権限フラグ
	 */
	@PageScope
	public boolean doHmma00600999AuthFlg;
	/**
	 * サブメニューのテンプレート管理リンクの権限フラグ
	 */
	@PageScope
	public boolean doHmma00700999AuthFlg;
	/**
	 * 読者グループ作成リンクの権限フラグ
	 */
	@PageScope
	public boolean doHmma00405999AuthFlg;

	/**
	 * ステップメール作成リンクの権限フラグ
	 */
	@PageScope
	public boolean doHmma00557999AuthFlg;

/*----------------------------------------------*/
/* メンバ変数									*/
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

	/**
	 * 選択した顧客のセッションキー
	 */
	public static final String SELECTED_KOKYAKU_LIST_KEY = "hmma00554If_selected_kokyaku";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 配信メルマガタイトル存在チェック（Ajax）
	 * @return
	 * 		true  : 同一あり
	 * 		false : 同一なし
	 */
	public boolean ajaxChkSmgTitle(){

		if(null == this.chkSmgTitle) throw new SRuntimeException("Eapp0001");

		//存在チェック
		boolean ret = this.mailMagazineLogic.chkSmgTitle(this.hansokuUserDto.getCompanyCd(), this.chkSmgTitle);
		return ret;
	}

	/**
	 * メルマガ一覧画面遷移処理（サブメニュー）
	 * @return
	 */
	public Class<?> doFinishHmma00400() {

		return Hmma00400Page.class;
	}
	/**
	 * 購読フォーム作成画面遷移処理（サブメニュー）
	 * @return
	 */
	public Class<?> doHmma00600() {

		return Hmma00460Page.class;
	}
	/**
	 * テンプレート一覧画面遷移処理（サブメニュー）
	 * @return
	 */
	public Class<?> doFinishHmma00700() {

		return Hmma00700Page.class;
	}

	/**
	 * 読者登録フォーム画面遷移
	 * @return
	 */
	public Class<?> doHmma00405() {

		return Hmma00405Page.class;
	}

	/**
	 * 新規登録画面遷移（ウイザード版）
	 * @return
	 */
	public Class<?> doFinishHmma00554If() throws IOException {

		return Hmma00554IfPage.class;
	}

	/**
	 * メルマガ一覧画面遷移
	 * @return
	 */
	public Class<?> doFinishHmma00500() {

		return Hmma00500Page.class;
	}

	/**
	 * ステップメール一覧画面遷移
	 * @return
	 */
	public Class<?> doFinishHmma00557() {

		return Hmma00557Page.class;
	}

	/**
	 * クーポンテンプレート管理画面遷移
	 * @return
	 */
	public Class<?> doFinishHmma00412() {

		return Hmma00412Page.class;
	}

	/**
	 * 一意の添付ファイル名を返す
	 * ※ファイル名が重複した場合は末尾に連番を振る
	 * @param fileName
	 * @return
	 */
	protected String getAttachFileName( final String fileName, final List<String> attachFileNameList )
	throws IOException {

		String extNew = GrFile.getExtention( fileName );
		String noExtNameNew = GrFile.getNoExtencionFileName( fileName );

		Integer max = null;
		for( String oldFileName : attachFileNameList ) {

			String extOld = GrFile.getExtention( oldFileName );
			String noExtNameOld = GrFile.getNoExtencionFileName( oldFileName );

			if( -1 < noExtNameOld.indexOf( noExtNameNew )
					&& extNew.equals( extOld ) ) {

				String numStr =
					noExtNameOld.substring( noExtNameNew.length() );

				if( GrStr.isBlank( numStr ) ) {
					max = 0;
					continue;
				}

				// 末尾の文字が数値以外の場合は、無視する。
				// (マイナスや少数以下も無視)
				if( true == GrStr.isMatchRegularExpression( numStr, "^[0-9]+$" ) ) {

					if( null == max || max < Integer.valueOf( numStr ) ) {
						max = Integer.valueOf( numStr );
					}
				}
			}
		}

		if( null != max ) {
			max++;
			String retName = noExtNameNew + max.toString() + "." + extNew;
			return retName;
		} else {
			return fileName;
		}
	}

	/**
	 * 添付ファイルダウンロード処理
	 * @throws IOException
	 */
	protected void dlAttachFile( final String fileName, final String attachFilePath ) throws IOException {

		this.dlFile( fileName, attachFilePath );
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
