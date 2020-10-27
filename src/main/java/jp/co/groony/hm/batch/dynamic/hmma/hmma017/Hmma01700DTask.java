package jp.co.groony.hm.batch.dynamic.hmma.hmma017;

import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.dynamic.HmDTask;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.logic.CsvLogic;
import jp.co.groony.hm.logic.OutsideKokyakuRezeptLinkLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.apache.log4j.Logger;

/**
 * 他社レセコン連携 未連携顧客をレセコンから取込
 *
 */
public class Hmma01700DTask extends HmDTask {

	// 子クラス用のロガー
	private static Logger clog = Logger.getLogger(Hmma01700DTask.class);

	/**
	 * システム共通プロパティファイルのインスタンス
	 */
	public HmProp hmProp;

	// 会社コード（パラメータ）
	private Integer companyCd;
	// 店舗コード（パラメータ）
	private Integer officeCd;

	// キャンセル有無
	private boolean cancelFlg;

	// 予期しない例外有無
	private boolean exceptionFlg;

	/**
	 * zipファイル名リスト
	 */
	private List<String> zipFileNameList;

	/**
	 * 会社DAO(S2コンポーネント)
	 */
	public CompanyDao companyDao;
	/**
	 * 店舗DAO(S2コンポーネント)
	 */
	public OfficeDao officeDao;

	/**
	 * 汎用マスタ共通DAO
	 */
	public HanyouMastDao hanyouMastDao;

	/**
	 * CSV出力共通ロジック
	 */
	public CsvLogic csvLogic;

	/**
	 * 他社レセコン csv顧客連携ロジック
	 */
	public OutsideKokyakuRezeptLinkLogic outsideKokyakuRezeptLinkLogic;

	/**
	 * コンストラクタ ※S2コンテナからタスクコンポーネントを取得する際にコールされます。自分でコールしないで下さい。
	 * 引数はdiconに設定したダミー値がとりあえず設定されます。
	 *
	 * @param name
	 *            ：スレッド名称
	 * @param companyCd ：
	 *            会社コード
	 */
	public Hmma01700DTask(String name) {

		// スレッド名称を設定
		super(name);
	}

	/**
	 * 他社レセコン連携 レセコン顧客取り込み タスク処理
	 *
	 * @return 本タスクではtrue（正常終了）のみ
	 * @throws 本タスクでは例外はすべて内部でキャッチします。（漏れがなければ・・）
	 */
	public boolean executeTask() throws Exception {

		clog.info("[executeTask]他社レセコン連携 未連携顧客をレセコンから取込 タスクを開始します。---------------------------------------------");

		// 初期化
		this.cancelFlg = false;
		this.exceptionFlg = false;

		try {

			if (this.initProc()) { // パラメータから会社、店舗コードを取得。zipパスワード、zipファイルリストの取得

				clog.info("[executeTask]他社レセコン連携 未連携顧客をレセコンから取込 zipファイル ループ開始" + " [会社コード=" + this.companyCd + " 店舗コード=" + this.officeCd + "]");
				for (String zipFileName : this.zipFileNameList) {

					//zip1ファイル処理
					boolean ret = this.outsideKokyakuRezeptLinkLogic.regKokyakuByZIP(zipFileName, 1);
					if (!ret) {
						this.exceptionFlg = true;
					}
				}
				clog.info("[executeTask]他社レセコン連携 未連携顧客をレセコンから取込 zipファイル ループ終了" + " [会社コード=" + this.companyCd + " 店舗コード=" + this.officeCd + "]");

			} else {
				// タスク初期化でfalse
				this.cancelFlg = true;
			}

		} catch (Exception e) {

			this.exceptionPrint(e);
			clog.error("[executeTask]予期しない例外発生");
			this.exceptionFlg = true;

		} finally {
			try {
				// タスク終了処理
				this.endProc();
			} catch (Exception e) {
				this.exceptionPrint(e);
				clog.error("[executeTask]タスク終了処理で例外発生");
			}

			if (this.exceptionFlg) {
				clog.error("[executeTask]他社レセコン連携 未連携顧客をレセコンから取込 タスクを終了します。（予期しない例外）--------------------------");
			} else if (this.cancelFlg) {
				clog.warn("[executeTask]他社レセコン連携 未連携顧客をレセコンから取込 タスクを終了します。（キャンセル）-------------------------------");
			} else {
				clog.info("[executeTask]他社レセコン連携 未連携顧客をレセコンから取込 タスクを終了します。（正常）-------------------------------------");
			}

		}

		return true;
	}


	/**
	 * タスク初期処理 ※トランザクション
	 *
	 * @return true : 正常 false :
	 *         タスクキャンセル（配信データなしまたは削除フラグ=trueまたは配信ステータス論理エラーのため）
	 * @throws IOException
	 */
	public boolean initProc() throws IOException {

		// タスクパラメータの会社コードを設定
		this.companyCd = this.getDtParamInteger(1);
		// タスクパラメータの店舗コードを設定
		this.officeCd = this.getDtParamInteger(2);

		CompanyDto companyDto = this.companyDao.selectById(this.companyCd);
		OfficeDto officeDto = this.officeDao.selectByCompanyCdOfficeCd(this.companyCd, this.officeCd);
		if (officeDto == null) {
			clog.info("[initProc]他社レセコン連携 未連携顧客をレセコンから取込 対象店舗無し[会社コード=" + this.companyCd + " 店舗コード=" + this.officeCd + "]");
			return false;
		}

		//作業フォルダ
		String OUTSIDE_REZEPT_DATA_ROOTDIR = null;
		if (companyDto != null && !GrStr.isBlank(companyDto.getOutsideRezeptCd())) {
			OUTSIDE_REZEPT_DATA_ROOTDIR = this.outsideKokyakuRezeptLinkLogic.getOutsideRezeptCsvFolder(companyDto.getOutsideRezeptCd());
		}

		//タスクパラメータの会社コードを設定
		this.outsideKokyakuRezeptLinkLogic.setCompanyCd(this.companyCd);

		//タスクパラメータの店舗コードを設定
		this.outsideKokyakuRezeptLinkLogic.setOfficeCd(this.officeCd);

		//他社連携レセコン 会社識別子
		this.outsideKokyakuRezeptLinkLogic.setOutsideRezeptLinkKey(companyDto.getOutsideRezeptLinkKey());

		//他社レセコン連携 会社、店舗の識別子（csv格納フォルダ名）
		this.outsideKokyakuRezeptLinkLogic.setOutsideRezeptCsvDir(officeDto.getOutsideRezeptCsvDir());

		//他社レセコン連携 csvZIPパスワード
		this.outsideKokyakuRezeptLinkLogic.setOutsideRezeptCsvPass(officeDto.getOutsideRezeptCsvPass());

		//作業フォルダ
		this.outsideKokyakuRezeptLinkLogic.setOUTSIDE_REZEPT_DATA_ROOTDIR(OUTSIDE_REZEPT_DATA_ROOTDIR);

		//ダミーのタスクID
		this.outsideKokyakuRezeptLinkLogic.setDtaskId(this.dtaskId);

		//携帯メールドメイン メールアドレス区分の取得用
		this.outsideKokyakuRezeptLinkLogic.setMailDomainList(this.hanyouMastDao.selectByHanyouCd(HmConst.HCD_MOBILE_MAIL));

		//顧客連携zipファイル数
		this.zipFileNameList = GrFile.getFileNameListInDir(OUTSIDE_REZEPT_DATA_ROOTDIR + File.separator + officeDto.getOutsideRezeptCsvDir() + File.separator + "rezept"+ File.separator + "customers");
		if (this.zipFileNameList == null || this.zipFileNameList.size() == 0) {
			clog.info("[initProc]他社レセコン連携 未連携顧客をレセコンから取込 対象ファイル無し[会社コード=" + this.companyCd + " 店舗コード=" + this.officeCd + "]");
			return false;
		}
		//zip以外のファイルを除く
		Iterator<String> itr = this.zipFileNameList.iterator();
		String fileName = null;
		while(itr.hasNext()){
			fileName = (String)itr.next();
			if(!GrFile.isParamExtensionFile(fileName, "[zZ][iI][pP]")) {
				itr.remove();
			}
		}

		//ファイル名（ファイル作成時間）の昇順でソート
		Collections.sort(this.zipFileNameList);

		//管理レコード登録
		for (String zipFileName : this.zipFileNameList) {
			boolean ret = this.outsideKokyakuRezeptLinkLogic.regRezeptImportKokyakuCsv(zipFileName);
			if (!ret) {
				clog.info("[executeTask]他社レセコン連携 未連携顧客をレセコンから取込 管理レコード登録済み 初期化（通常はありえない。サーバが落ちて処理が中断したとか？）" + zipFileName + " [会社コード=" + this.companyCd + " 店舗コード=" + this.officeCd + "]");
				this.outsideKokyakuRezeptLinkLogic.updRezeptImportKokyakuCsv(zipFileName, 0, 0, 0, "", "", 0, this.dtaskId, null, null);
			}
		}

		clog.info("[initProc]他社レセコン連携 未連携顧客をレセコンから取込 タスク初期処理完了[会社コード=" + this.companyCd + " 店舗コード=" + this.officeCd + "]");

		return true;
	}

	/**
	 * タスク終了処理 ※トランザクション
	 */
	public void endProc() {

	}

}