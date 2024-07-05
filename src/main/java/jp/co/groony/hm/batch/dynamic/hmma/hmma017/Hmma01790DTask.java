package jp.co.groony.hm.batch.dynamic.hmma.hmma017;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.crypto.NoSuchPaddingException;

import org.apache.log4j.Logger;

import au.com.bytecode.opencsv.CSVWriter;
import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.dynamic.HmDTask;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.KokyakuSKey;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.ExportKokyakuDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrCipher;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 顧客データエクスポートタスク
 *
 * ※HmTaskを継承する。 ※タスククラスはスレッドです。スレッドセーフな設計にする必要があります。
 * ※sleep/wait/joinを使いたい場合は、T.Anzawaまで。
 *
 * @author matuda
 */
public class Hmma01790DTask extends HmDTask {

	// 子クラス用のロガー
	private static Logger clog = Logger.getLogger(Hmma01790DTask.class);

	/**
	 * システム共通プロパティファイルのインスタンス
	 */
	public HmProp hmProp;

	// 会社コード（パラメータ）
	private Integer companyCd;

	/**
	 * 顧客TBL 検索キー
	 */
	public KokyakuSKey skey;

	// アプリ利用会社情報（タスク開始時の情報）
	private CompanyDto coDto;

	// キャンセル有無
	private boolean cancelFlg;

	// 予期しない例外有無
	private boolean exceptionFlg;

	/**
	 * 会社DAO(S2コンポーネント)
	 */
	private CompanyDao companyDao;

	/**
	 * 顧客DAO(S2コンポーネント)
	 */
	private KokyakuDao kokyakuDao;

	/**
	 * 汎用マスタテーブルDAO
	 */
	public HanyouMastDao hanyouMastDao;

	/**
	 * 個人
	 */
	public boolean kojinFlg;

	/**
	 * 企業
	 */
	private boolean kigyouFlg;

	/**
	 * 表示型
	 */
	private boolean dispFlg;

	/**
	 * コード型
	 */
	private boolean codeFlg;

	/**
	 * 結合型
	 */
	private boolean ketugouFlg;

	/**
	 * 分割型
	 */
	private boolean bunkatuFlg;

	/**
	 * 姓・名
	 */
	private boolean seimeiFlg;

	/**
	 * 敬称
	 */
	private boolean keisyouFlg;

	/**
	 * ホームページ
	 */
	private boolean hpFlg;

	/**
	 * メール
	 */
	private boolean mailFlg;

	/**
	 * 電話番号フラグ
	 */
	private boolean telFlg;

	/**
	 * 携帯番号フラグ
	 */
	private boolean mTelFlg;

	/**
	 * FAXフラグ
	 */
	private boolean faxFlg;

	/**
	 * カルテ
	 */
	private boolean karteFlg;

	/**
	 * 最新来店日
	 */
	private boolean lastPurchaseDateFlg;

	/**
	 * 会員番号
	 */
	private boolean kaiinNoFlg;

	/**
	 * 個人詳細
	 */
	private boolean kojinSyousaiFlg;

	/**
	 * 勤務先名フラグ
	 */
	private boolean kinmuSakiMeiFlg;

	/**
	 * 勤務先基本フラグ
	 */
	private boolean kinmuSakiKihonFlg;

	/**
	 * 勤務先詳細フラグ
	 */
	private boolean kinmuSakiSyousaiFlg;

	/**
	 * 連名フラグ
	 */
	private boolean renmeiFlg;

	/**
	 * 企業詳細エクスポートフラグ
	 */
	private boolean kigyouSyousaiFlg;

	/**
	 * 担当者・決裁者・代表者氏名
	 */
	private boolean tanNameFlg;

	/**
	 * 担当者・決裁者・代表者連絡先
	 */
	private boolean tanRenrakuFlg;

	/**
	 * 担当者・決裁者・代表者詳細
	 */
	private boolean tanSyousaiFlg;

	/**
	 * 住所閲覧権限
	 */
	private boolean authAddrRefFlg;

	/**
	 * メール閲覧権限
	 */
	private boolean authMailRefFlg;

	/**
	 * デジタル診察券カスタマイズ
	 */
	private boolean customizePatientRegistrationCard;

	/**
	 * 顧客データ
	 */
	private List<ExportKokyakuDto> kokyakuLis;

    /**
     * 処理結果ファイルのライター
     */
	private BufferedWriter resultWriter;

	/**
	 * 他社レセコン連携の種別
	 */
	public String outsideRezeptCd;
	/**
	 * 他社レセコン連携の有無
	 */
	private boolean outsideRezeptLinkFlg;

	/**
	 * 記号・番号の暗号化キー
	 */
	private GrCipher grCipher;

	/**
	 * コンストラクタ ※S2コンテナからタスクコンポーネントを取得する際にコールされます。自分でコールしないで下さい。
	 * 引数はdiconに設定したダミー値がとりあえず設定されます。
	 *
	 * @param name
	 *            ：スレッド名称
	 * @param companyCd ：
	 *            会社コード
	 */
	public Hmma01790DTask(String name) {

		// スレッド名称を設定
		super(name);
	}

	/**
	 * 顧客データエクスポートタスク処理
	 *
	 * @return 本タスクではtrue（正常終了）のみ
	 * @throws 本タスクでは例外はすべて内部でキャッチします。（漏れがなければ・・）
	 */
	public boolean executeTask() throws Exception {

		clog.info("[executeTask]顧客データエクスポートタスクを開始します。---------------------------------------------");

		// 初期化
		this.cancelFlg = false;
		this.exceptionFlg = false;

		try {
			if (this.initProc()) { // タスク初期処理

				writeResultFile("顧客データエクスポート処理開始");

				// エクスポート項目設定
				exColomun();

				clog.info("顧客データ取得");

				int allCnt = this.kokyakuDao.selCntBySchKeyAndKokyakuGrpItem(skey, null, null, null);

				writeResultFile("エクスポート予定件数 = " + allCnt + "件");

				clog.info("[csvFileControl]csvファイル作成開始");
				this.csvFileControl(allCnt);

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
				this.exceptionFlg = true;
			}

			if (this.exceptionFlg) {
				writeResultFile("顧客データエクスポート処理完了（予期しない例外）");
				clog.error("[executeTask]顧客データエクスポートタスクを終了します。（予期しない例外）--------------------------");
			} else if (this.cancelFlg) {
				writeResultFile("顧客データエクスポート処理完了（キャンセル）");
				clog.warn("[executeTask]顧客データエクスポートタスクを終了します。（キャンセル）-------------------------------");
			} else {
				writeResultFile("顧客データエクスポート処理完了（正常）");
				clog.info("[executeTask]顧客データエクスポートタスクを終了します。（正常）-------------------------------------");
			}

		}

		return true;
	}

	/**
	 * タスク初期処理 ※トランザクション
	 *
	 * @return true : 正常 false :
	 *         タスクキャンセル（配信データなしまたは削除フラグ=trueまたは配信ステータス論理エラーのため）
	 * @throws NoSuchPaddingException
	 * @throws NoSuchAlgorithmException
	 */
	public boolean initProc() throws NoSuchAlgorithmException, NoSuchPaddingException {

		// タスクパラメータの会社コードを設定
		this.companyCd = this.getDtParamInteger(1);

		try {
			this.skey = (KokyakuSKey)GrFile.deserialize(this.getDtParamString(3));
		} catch (FileNotFoundException e) {
			// 検索条件の取得エラー
			clog.error("[initProc]顧客検索条件の取得に失敗しました。");
			return false;
		}

		// アプリ利用会社情報の取得
		this.coDto = this.companyDao.selectById(this.companyCd);

		// アプリ利用会社情報のチェック
		if (null == this.coDto) {
			clog.warn("[initProc]会社情報なし");
			return false;
		}

		// 顧客データエクスポートステータスの更新
		if (HmConst.EXPORT_STATUS_EXPECTED.equals(this.coDto.getExportStatus())) {
			// [処理予定] → [処理中]に更新
			this.companyDao.updateExportStatus(this.companyCd,
					HmConst.EXPORT_STATUS_IN, HmConst.BATCH_SYSTEM_USERID);
		} else {
			// [処理予定]でなければタスク終了（データ論理エラー）
			clog.error("[initProc]顧客データステータス不正[" + this.coDto.getExportStatus()
					+ "]");
			return false;
		}

		// 顧客データエクスポート日時の更新
		this.companyDao.updateExportDatetime(this.companyCd, GrDate
				.getSysTimestamp(), HmConst.BATCH_SYSTEM_USERID);

		// 顧客データエクスポートエラー件数を初期化
		this.companyDao.updateExportErrCnt(this.companyCd, 0,
				HmConst.BATCH_SYSTEM_USERID);

        //他社レセコン連携の有無
		this.outsideRezeptCd = coDto.getOutsideRezeptCd();
        if (!GrStr.isBlank(this.outsideRezeptCd)) {
        	this.outsideRezeptLinkFlg = true;

			//記号・番号の暗号化キー
			HanyouMastDto hanyouMastDto = this.hanyouMastDao.selectByPKey(HmConst.HCD_OUTSIDE_REZEPT_ENCRYPT_KEY, this.outsideRezeptCd);
			if (hanyouMastDto != null && !GrStr.isBlank(hanyouMastDto.getItemName())) {
				this.grCipher = new GrCipher(hanyouMastDto.getItemName());
			}
        }


		clog.info("[initProc]顧客データエクスポートタスク初期処理完了[会社コード=" + this.companyCd
				+ "]");

		return true;
	}

	/**
	 * エクスポート項目セット
	 */
	public void exColomun() {

		// タスクパラメータエクスポート項目取得
		String exColumnStr = this.getDtParamString(2);
		// エクスポート項目リスト化
		List<String> exColumnLis = Arrays.asList(exColumnStr.split(","));

		for (String str : (List<String>) exColumnLis) {
			if ("100".equals(str))
				this.kojinFlg = true;
			if ("200".equals(str))
				this.kigyouFlg = true;
			if ("301".equals(str))
				this.dispFlg = true;
			if ("302".equals(str))
				this.codeFlg = true;
			if ("303".equals(str))
				this.ketugouFlg = true;
			if ("304".equals(str))
				this.bunkatuFlg = true;

			if ("101".equals(str))
				this.seimeiFlg = true;
			if ("102".equals(str))
				this.keisyouFlg = true;
			if ("305".equals(str))
				this.hpFlg = true;
			if ("306".equals(str))
				this.mailFlg = true;
			if ("307".equals(str))
				this.telFlg = true;
			if ("103".equals(str))
				this.mTelFlg = true;
			if ("309".equals(str))
				this.faxFlg = true;
			if ("310".equals(str))
				this.karteFlg = true;
			if ("311".equals(str))
				this.lastPurchaseDateFlg = true;
			if ("104".equals(str))
				this.kaiinNoFlg = true;
			if ("105".equals(str))
				this.kojinSyousaiFlg = true;
			if ("106".equals(str))
				this.kinmuSakiMeiFlg = true;
			if ("107".equals(str))
				this.kinmuSakiKihonFlg = true;
			if ("108".equals(str))
				this.kinmuSakiSyousaiFlg = true;
			if ("109".equals(str))
				this.renmeiFlg = true;
			if ("201".equals(str))
				this.kigyouSyousaiFlg = true;
			if ("202".equals(str))
				this.tanNameFlg = true;
			if ("203".equals(str))
				this.tanRenrakuFlg = true;
			if ("204".equals(str))
				this.tanSyousaiFlg = true;
			if ("501".equals(str))
				this.authAddrRefFlg = true;
			if ("502".equals(str))
				this.authMailRefFlg = true;
			if("601".equals(str))
				this.customizePatientRegistrationCard = true;

		}

	}

	/**
	 * 出力選択チェック(String)
	 * @param str
	 * @param selectFlg 出力項目選択[false]でnull返す
	 * @return String
	 */
	private String selectChek(String str ,boolean selectFlg ) {

		if(selectFlg){
			return str;
		}else{
			return null;
		}


	}

	/**
	 * 出力選択チェック(Integer)
	 * @param i
	 * @param selectFlg 出力項目選択[false]でnull返す
	 * @return String
	 */
	private String selectChek(Integer i ,boolean selectFlg ) {
		if ( null != i && selectFlg ) {
			return i.toString();
		} else {
			return null;
		}

	}

	/**
	 * 出力選択チェック(Date)
	 * @param time
	 * @param selectFlg 出力項目選択[false]でnull返す
	 * @return String
	 */
	private String selectChek(Date da ,boolean selectFlg ) {

		if (null != da && selectFlg) {
			return da.toString();
		} else {
			return null;
		}

	}

	/**
	 * 出力選択チェック(timestamp)
	 * @param timestamp
	 * @param selectFlg 出力項目選択[false]でnull返す
	 * @return String
	 */
	private String selectChek(Timestamp timestamp ,boolean selectFlg ) {

		if (null != timestamp && selectFlg) {
			return GrDate.timestampToStr( timestamp, "yyyy/MM/dd HH:mm" );
		} else {
			return null;
		}

	}



	/**
	 * csvファイル出力
	 *
	 * @param args
	 */
	public void csvFileControl(int allCnt) {
		FileOutputStream fos = null;
		OutputStreamWriter osw = null;
		CSVWriter writer = null;

		FileOutputStream sFos = null;
		OutputStreamWriter sOsw = null;
		BufferedWriter sBw = null;

		// CVSファイル作成
		clog.info("[csvFileControl]csvファイル作成開始");

		try {
			int syoriCnt = 1;

			String path = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY)
					+ File.separator + HmConst.COMPANY_FOLDER_NAME
					+ File.separator + this.companyCd + File.separator
					+ HmConst.KKANRI_FOLDER_NAME + File.separator
					+ HmConst.EXPORT_DATA_FOLDER_NAME;

			if (!GrFile.isExistFile(path)) {
				GrFile.makeDirectory(path);
			}

			path = path + File.separator + HmConst.EXPDATA_CSV_PATH;
			//前回のファイル削除09-07-12matuad
			GrFile.del(path);


			fos = new FileOutputStream(path, true);
			osw = new OutputStreamWriter(fos, "windows-31J");
			writer = new CSVWriter(osw, ',');


			String sPath = this.hmProp
			.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY)
			+ File.separator
			+ HmConst.COMPANY_FOLDER_NAME
			+ File.separator
			+ this.companyCd
			+ File.separator
			+ HmConst.KKANRI_FOLDER_NAME
			+ File.separator
			+ HmConst.EXPORT_DATA_FOLDER_NAME
			+ File.separator
			+ HmConst.RESULT_TXT_PATH;

			sFos = new FileOutputStream(sPath, true);
			sOsw = new OutputStreamWriter(sFos, "UTF-8");
			sBw = new BufferedWriter(sOsw);

			//2010/07/21 ikemoto 項目名の出力
			List<String> tcolumn = new ArrayList<String>();
			tcolumn.add(selectChek("顧客コード",true));// 顧客コード
			tcolumn.add(selectChek("顧客区分（個人：1/企業：2）",true)); // 顧客区分（個人：1/企業：2）
			tcolumn.add(selectChek("当社担当コード",true));//担当コード
			tcolumn.add(selectChek("顧客グループ",true));//顧客グループ
			tcolumn.add(selectChek("姓",true));// 姓
			tcolumn.add(selectChek("名",true));// 名
			tcolumn.add(selectChek("フリガナ",true));// フリガナ
			tcolumn.add(selectChek("性別コード",(true))); // 性別コード
			tcolumn.add(selectChek("血液型コード",(true)));// 血液型コード
			tcolumn.add(selectChek("郵便番号", this.authAddrRefFlg));// 結合郵便番号
			tcolumn.add(selectChek("都道府県",( this.authAddrRefFlg )));// 都道府県
			tcolumn.add(selectChek("住所１",this.authAddrRefFlg));// 住所１
			tcolumn.add(selectChek("住所２",this.authAddrRefFlg));// 住所２
			tcolumn.add(selectChek("住所３",this.authAddrRefFlg));// 住所３
			tcolumn.add(selectChek("年代コード",true)); // 年代コード
			tcolumn.add(selectChek("生年月日・設立日",true));// 生年月日・設立日
			tcolumn.add(selectChek("電話番号",(true))); // 結合電話番号
			tcolumn.add(selectChek("携帯番号",(true )));// 結合携帯番号
			tcolumn.add(selectChek("FAX番号",(true )));// 結合FAX番号
			tcolumn.add(selectChek("ホームページ",true));// ホームページ
			tcolumn.add(selectChek("メールアドレス",this.authMailRefFlg));// メールアドレス
			tcolumn.add(selectChek("メールアドレス区分コード",this.authMailRefFlg));// メールアドレス区分コード
			tcolumn.add(selectChek("会員番号",true));// 会員番号
			if(this.customizePatientRegistrationCard) {
				tcolumn.add(selectChek("診察券番号",this.customizePatientRegistrationCard));//診察券番号
			}
			tcolumn.add(selectChek("職業コード",true));// 職業コード
			tcolumn.add(selectChek("勤務先名",true));// 勤務先名
			tcolumn.add(selectChek("部署",true));// 部署
			tcolumn.add(selectChek("役職",true));// 役職
			tcolumn.add(selectChek("勤務先郵便番号",this.authAddrRefFlg ));// 勤務先郵便番号
			tcolumn.add(selectChek("勤務先都道府県",this.authAddrRefFlg)); // 勤務先都道府県コード
			tcolumn.add(selectChek("勤務先住所1",this.authAddrRefFlg ));// 勤務先住所1
			tcolumn.add(selectChek("勤務先住所2",this.authAddrRefFlg ));// 勤務先住所2
			tcolumn.add(selectChek("勤務先住所3",this.authAddrRefFlg ));// 勤務先住所3
			tcolumn.add(selectChek("勤務先電話番号",true ));// 勤務先電話番号
			tcolumn.add(selectChek("カルテ",true));// カルテ
			tcolumn.add(selectChek("ポイント残高",true));// ポイント残高
			tcolumn.add(selectChek("最新来店日",true));// 最新来店日
			tcolumn.add(selectChek("ログインパスワード",true));// ログインパスワード
			tcolumn.add(selectChek("DM配信有無",true));//DM配信有無
			tcolumn.add(selectChek("メルマガ・ステップメール配信有無",true));//メルマガ/ステップメール配信有無
			tcolumn.add(selectChek("アフターフォローメール配信有無",true));//アフターフォローメール配信有無
			tcolumn.add(selectChek("ニュースレター配信有無",true));//ニュースレター配信有無

			//他社レセコン連携
			if (this.outsideRezeptLinkFlg) {
				//施術開始日
				tcolumn.add(selectChek("施術開始日",true));
				//保険者情報の有無
				tcolumn.add(selectChek("保険者情報の有無（有：1/無：0）",true));
				//保険者番号
				tcolumn.add(selectChek("保険者番号",true));
				//保険者種別
				tcolumn.add(selectChek("保険者種別",true));
				//保険者名
				tcolumn.add(selectChek("保険者名",true));
				//記号
				tcolumn.add(selectChek("記号",true));
				//番号
				tcolumn.add(selectChek("番号",true));
				//資格取得日
				tcolumn.add(selectChek("資格取得日",true));
				//期限
				tcolumn.add(selectChek("期限",true));
				//事業所名
				tcolumn.add(selectChek("事業所名",true));
				//事業所住所
				tcolumn.add(selectChek("事業所住所",true));
				//続柄
				tcolumn.add(selectChek("続柄",true));
				//負担割合
				tcolumn.add(selectChek("負担割合",true));
				//被保険者・世帯主 名前（姓）
				tcolumn.add(selectChek("被保険者・世帯主 名前（姓）",true));
				//被保険者・世帯主 名前（名）
				tcolumn.add(selectChek("被保険者・世帯主 名前（名）",true));
				//被保険者・世帯主 フリガナ
				tcolumn.add(selectChek("被保険者・世帯主 フリガナ",true));
				//被保険者・世帯主 性別
				tcolumn.add(selectChek("被保険者・世帯主 性別",true));
				//被保険者・世帯主 郵便番号
				tcolumn.add(selectChek("被保険者・世帯主 郵便番号",this.authAddrRefFlg));
				//被保険者・世帯主 都道府県
				tcolumn.add(selectChek("被保険者・世帯主 都道府県",this.authAddrRefFlg));
				//被保険者・世帯主 住所１
				tcolumn.add(selectChek("被保険者・世帯主 住所１",this.authAddrRefFlg));
				//被保険者・世帯主 住所２
				tcolumn.add(selectChek("被保険者・世帯主 住所２",this.authAddrRefFlg));
				//被保険者・世帯主 住所３
				tcolumn.add(selectChek("被保険者・世帯主 住所３",this.authAddrRefFlg));
				//被保険者・世帯主 電話番号
				tcolumn.add(selectChek("被保険者・世帯主 電話番号",true));
				//医療助成の有無
				tcolumn.add(selectChek("医療助成の有無（有：1/無：0）",true));
			}


			tcolumn.add(selectChek("名前",this.kojinSyousaiFlg && this.seimeiFlg )); // 名前
			tcolumn.add(selectChek("性別",(this.kojinSyousaiFlg && this.dispFlg))); // 性別
			tcolumn.add(selectChek("血液型",(this.kojinSyousaiFlg && this.dispFlg)));// 血液型
			tcolumn.add(selectChek("都道府県コード",( this.kojinSyousaiFlg && this.authAddrRefFlg && this.codeFlg )));// 都道府県コード
			tcolumn.add(selectChek("住所",this.kojinSyousaiFlg && this.authAddrRefFlg)); // 結合住所
			tcolumn.add(selectChek("職業",this.kojinSyousaiFlg));// 職業
			tcolumn.add(selectChek("年代",(this.kojinSyousaiFlg && this.codeFlg)));// 年代コード
			tcolumn.add(selectChek("メールアドレス区分",(this.kojinSyousaiFlg && this.mailFlg && this.dispFlg & this.authMailRefFlg)));// メールアドレス区分
			tcolumn.add(selectChek("勤務先都道府県コード",(this.kinmuSakiKihonFlg && this.bunkatuFlg && this.codeFlg & this.authAddrRefFlg)));// 勤務先都道府県コード
			tcolumn.add(selectChek("勤務先住所",(this.kinmuSakiKihonFlg && this.ketugouFlg & this.authAddrRefFlg )));// 勤務先住所
			tcolumn.add(selectChek("連名1姓",this.renmeiFlg));// 連名1姓
			tcolumn.add(selectChek("連名1名",this.renmeiFlg));// 連名1名
			tcolumn.add(selectChek("連名2姓",this.renmeiFlg));// 連名2姓
			tcolumn.add(selectChek("連名2名",this.renmeiFlg));// 連名2名
			tcolumn.add(selectChek("連名3姓",this.renmeiFlg));// 連名3姓
			tcolumn.add(selectChek("連名3名",this.renmeiFlg));// 連名3名
			tcolumn.add(selectChek("連名4姓",this.renmeiFlg));// 連名4姓
			tcolumn.add(selectChek("連名4名",this.renmeiFlg));// 連名4名
			tcolumn.add(selectChek("業種",(this.kigyouSyousaiFlg && this.dispFlg)));// 業種
			tcolumn.add(selectChek("業種コード",(this.kigyouSyousaiFlg && this.codeFlg)));// 業種コード
			tcolumn.add(selectChek("資本",this.kigyouSyousaiFlg)); // 資本
			tcolumn.add(selectChek("従業数",this.kigyouSyousaiFlg));// 従業数
			tcolumn.add(selectChek("年商",this.kigyouSyousaiFlg));// 年商
			tcolumn.add(selectChek("担当者名",this.tanNameFlg));// 担当者名
			tcolumn.add(selectChek("決裁者名",this.tanNameFlg));// 決裁者名
			tcolumn.add(selectChek("代表者名",this.tanNameFlg));// 代表者名
			tcolumn.add(selectChek("担当者電話番号",(this.tanRenrakuFlg)));// 担当者電話番号
			tcolumn.add(selectChek("決裁者電話番号",(this.tanRenrakuFlg)));// 決裁者電話番号
			tcolumn.add(selectChek("代表者電話番号",(this.tanRenrakuFlg)));// 代表者電話番号
			tcolumn.add(selectChek("担当者携帯番号",(this.tanRenrakuFlg)));// 担当者携帯番号
			tcolumn.add(selectChek("決裁者携帯番号",(this.tanRenrakuFlg)));// 決裁者携帯番号
			tcolumn.add(selectChek("代表者携帯番号",(this.tanRenrakuFlg)));// 代表者携帯番号
			tcolumn.add(selectChek("担当者メール",this.tanRenrakuFlg));// 担当者メール
			tcolumn.add(selectChek("決裁者メール",this.tanRenrakuFlg));// 決裁者メール
			tcolumn.add(selectChek("代表者メール",this.tanRenrakuFlg));// 代表者メール
			tcolumn.add(selectChek("担当者性別",(this.tanSyousaiFlg && this.dispFlg)));// 担当者性別
			tcolumn.add(selectChek("決裁者性別",(this.tanSyousaiFlg && this.dispFlg)));// 決裁者性別
			tcolumn.add(selectChek("代表者性別",(this.tanSyousaiFlg && this.dispFlg)));// 代表者性別
			tcolumn.add(selectChek("担当者性別コード",(this.tanSyousaiFlg && this.codeFlg)));// 担当者性別コード
			tcolumn.add(selectChek("決裁者性別コード",(this.tanSyousaiFlg && this.codeFlg)));// 決裁者性別コード
			tcolumn.add(selectChek("代表者性別コード",(this.tanSyousaiFlg && this.codeFlg)));// 代表者性別コード
			tcolumn.add(selectChek("担当者年齢",this.tanSyousaiFlg));// 担当者年齢
			tcolumn.add(selectChek("担当者部署",this.tanSyousaiFlg));// 担当者部署
			tcolumn.add(selectChek("担当者部課",this.tanSyousaiFlg));// 担当者部課
			tcolumn.add(selectChek("担当者役職",this.tanSyousaiFlg));// 担当者役職
			tcolumn.add(selectChek("担当者備考",this.tanSyousaiFlg));// 担当者備考
			tcolumn.add(selectChek("決裁者年齢",this.tanSyousaiFlg));// 決裁者年齢
			tcolumn.add(selectChek("決裁者部署",this.tanSyousaiFlg));// 決裁者部署
			tcolumn.add(selectChek("決裁者部課",this.tanSyousaiFlg));// 決裁者部課
			tcolumn.add(selectChek("決裁者役職",this.tanSyousaiFlg));// 決裁者役職
			tcolumn.add(selectChek("決裁者備考",this.tanSyousaiFlg));// 決裁者備考
			tcolumn.add(selectChek("代表者年齢",this.tanSyousaiFlg));// 代表者年齢
			tcolumn.add(selectChek("代表役職",this.tanSyousaiFlg));// 代表役職
			tcolumn.add(selectChek("代表備考",this.tanSyousaiFlg));// 代表備考
			String[] tentries=(String[])tcolumn.toArray(new String[0]);
			writer.writeNext(tentries );

			int currentCnt = 0;
			int dispCntFrom = 0;
			int dispCnt = 1000;
			int loopCnt = 0;
			do {

				//他社レセコン連携
				if (this.outsideRezeptLinkFlg) {
					this.kokyakuLis = this.kokyakuDao.selByExport_outside_rezept(skey, dispCntFrom, dispCnt, null, null, null);
				} else {
					this.kokyakuLis = this.kokyakuDao.selByExport(skey, dispCntFrom, dispCnt, null, null, null);
				}
    			for (ExportKokyakuDto kyaDto : this.kokyakuLis) {

    				List<String> column = new ArrayList<String>();

    				column.add(selectChek(kyaDto.getKokyakuCd(),true));// 顧客コード
    				column.add(selectChek(kyaDto.getKyaKbn(),true)); // 顧客区分（個人：1/企業：2）
    				column.add(selectChek(kyaDto.getKyaTantouCd(),true));//当社担当コード
    				column.add(selectChek(kyaDto.getKokyakuGroupCode(),true));//顧客グループ
    				column.add(selectChek(kyaDto.getKyaNameSei(),true));// 姓
    				column.add(selectChek(kyaDto.getKyaNameMei(),true));// 名
    				column.add(selectChek(kyaDto.getKyaFurigana(),true));// フリガナ
    				column.add(selectChek(kyaDto.getKyaSex(),true)); // 性別コード
    				column.add(selectChek(kyaDto.getKyaBType(),true));// 血液型コード
    				column.add(selectChek(kyaDto.getKyaPostNo(), this.authAddrRefFlg));// 結合郵便番号
    				column.add(selectChek(kyaDto.getKyaAddDsp(),this.authAddrRefFlg ));// 都道府県
    				column.add(selectChek(kyaDto.getKyaAddress1(),this.authAddrRefFlg));// 住所１
    				column.add(selectChek(kyaDto.getKyaAddress2(),this.authAddrRefFlg));// 住所２
    				column.add(selectChek(kyaDto.getKyaAddress3(),this.authAddrRefFlg));// 住所３
    				column.add(selectChek(kyaDto.getKyaNendai(),true));// 年代コード
    				column.add(selectChek(kyaDto.getKyaBirthday(),true));// 生年月日・設立日
    				column.add(selectChek(kyaDto.getKyaTelDsp(),true)); // 結合電話番号
    				column.add(selectChek(kyaDto.getKyaMTelDsp(),true));// 結合携帯番号
    				column.add(selectChek(kyaDto.getKyaFaxDsp(),true));// 結合FAX番号
    				column.add(selectChek(kyaDto.getKyaHpUrl(),true));// ホームページ
    				column.add(selectChek(kyaDto.getKyaMailAddress(),this.authMailRefFlg));// メールアドレス
    				column.add(selectChek(kyaDto.getMakKbn(),(this.authMailRefFlg)));// メールアドレス区分コード
    				column.add(selectChek(kyaDto.getKyaPublicKaiinNo(),true));// 公開会員番号
    				if(this.customizePatientRegistrationCard) {
    					column.add(selectChek(kyaDto.getPatientRegistrationCardNumber(),this.customizePatientRegistrationCard));//診察券番号
    				}
    				column.add(selectChek(kyaDto.getKyaSyokugyoCd(),(true)));// 職業コード
    				column.add(selectChek(kyaDto.getKyaKinmuSakiMei(),true));// 勤務先名
    				column.add(selectChek(kyaDto.getKyaBsyo(),true));// 部署
    				column.add(selectChek(kyaDto.getKyaYakusyoku(),true));// 役職
    				column.add(selectChek(kyaDto.getKyaKinmuSakiPostDsp(),(this.authAddrRefFlg  )));// 勤務先郵便番号
    				column.add(selectChek(kyaDto.getKyakinmuSakiAddCdDsp(),(this.authAddrRefFlg ))); // 勤務先都道府県
    				column.add(selectChek(kyaDto.getKyaKinmuSakiAdd1(),(this.authAddrRefFlg  )));// 勤務先住所1
    				column.add(selectChek(kyaDto.getKyaKinmuSakiAdd2(),(this.authAddrRefFlg  )));// 勤務先住所2
    				column.add(selectChek(kyaDto.getKyaKinmuSakiAdd3(),(this.authAddrRefFlg  )));// 勤務先住所3
    				column.add(selectChek(kyaDto.getKyaKinmuSakiTelDsp(),(true)));// 勤務先電話番号
    				column.add(selectChek(kyaDto.getKyaKarte(),true));// カルテ
    				column.add(selectChek(kyaDto.getKyaPoint(),true));// ポイント
    				column.add(selectChek(kyaDto.getKyaLastPurchaseDate(),true));// 最新来店日
    				column.add(selectChek(kyaDto.getKyaPass(),true));// ログインパスワード
    				column.add(selectChek(GrStr.boolToStr(kyaDto.isKyaDmFlg()),true));//DM配信有無
    				column.add(selectChek(GrStr.boolToStr(kyaDto.isMgFlg()),true));//メルマガ/ステップメール配信有無
    				column.add(selectChek(GrStr.boolToStr(kyaDto.isAfmailFlg()),true));//アフターフォローメール配信有無
    				column.add(selectChek(GrStr.boolToStr(kyaDto.isNlmailFlg()),true));//ニュースレター配信有無

					//他社レセコン連携
					if (this.outsideRezeptLinkFlg) {
						//施術開始日
						if (kyaDto.getMedicalDate() != null) {
							column.add(selectChek(GrDate.timestampToStr(kyaDto.getMedicalDate(), "yyyy/MM/dd"),true));
						} else {
							column.add(selectChek("",true));
						}
						column.add(selectChek(GrStr.boolToStr(kyaDto.isInsuranceFlg()),true));//保険者情報の有無
						column.add(selectChek(kyaDto.getInsuranceNumber(),true));//保険者番号
						column.add(selectChek(kyaDto.getInsuranceType(),true));//保険者種別
						column.add(selectChek(kyaDto.getInsuranceName(),true));//保険者名
						//記号
						if (!GrStr.isBlank(kyaDto.getInsSymbol()) && this.grCipher != null) {
							column.add(selectChek(this.grCipher.decryptHexString(kyaDto.getInsSymbol()),true));
						} else {
							column.add(selectChek(kyaDto.getInsSymbol(),true));
						}
						//番号
						if (!GrStr.isBlank(kyaDto.getInsNumber()) && this.grCipher != null) {
							column.add(selectChek(this.grCipher.decryptHexString(kyaDto.getInsNumber()),true));
						} else {
							column.add(selectChek(kyaDto.getInsNumber(),true));
						}
						//資格取得日
						if (kyaDto.getLicenseDate() != null) {
							column.add(selectChek(GrDate.timestampToStr(kyaDto.getLicenseDate(), "yyyy/MM/dd"),true));
						} else {
							column.add(selectChek("",true));
						}
						//期限
						if (kyaDto.getLicenseLimitDate() != null) {
							column.add(selectChek(GrDate.timestampToStr(kyaDto.getLicenseLimitDate(), "yyyy/MM/dd"),true));
						} else {
							column.add(selectChek("",true));
						}
						column.add(selectChek(kyaDto.getInsOfficeName(),true));//事業所名
						column.add(selectChek(kyaDto.getInsOfficeAddress(),true));//事業所住所
						column.add(selectChek(kyaDto.getRelationshipKbnDsp(),true));//続柄
						column.add(selectChek(kyaDto.getBurdenRatioKbnDsp(),true));//負担割合
						column.add(selectChek(kyaDto.getInsuredNameSei(),true));//被保険者・世帯主 名前（姓）
						column.add(selectChek(kyaDto.getInsuredNameMei(),true));//被保険者・世帯主 名前（名）
						column.add(selectChek(kyaDto.getInsuredNameKana(),true));//被保険者・世帯主 フリガナ
						column.add(selectChek(kyaDto.getInsuredGenderKbnDsp(),true));//被保険者・世帯主 性別
						column.add(selectChek(kyaDto.getInsuredPostNo(),this.authAddrRefFlg));//被保険者・世帯主 郵便番号
						column.add(selectChek(kyaDto.getInsuredAddCdDsp(),this.authAddrRefFlg));//被保険者・世帯主 都道府県
						column.add(selectChek(kyaDto.getInsuredAddress1(),this.authAddrRefFlg));//被保険者・世帯主 住所１
						column.add(selectChek(kyaDto.getInsuredAddress2(),this.authAddrRefFlg));//被保険者・世帯主 住所２
						column.add(selectChek(kyaDto.getInsuredAddress3(),this.authAddrRefFlg));//被保険者・世帯主 住所３
						column.add(selectChek(kyaDto.getInsuredTel(),true));//被保険者・世帯主 電話番号
						column.add(selectChek(GrStr.boolToStr(kyaDto.isAssistFlg()),true));//医療助成の有無
					}

    				column.add(selectChek(kyaDto.getKyaName(),this.seimeiFlg)); // 名前
    				column.add(selectChek(kyaDto.getKyaSexDsp(),(this.kojinSyousaiFlg && this.dispFlg))); // 性別
    				column.add(selectChek(kyaDto.getKyaBtypeDsp(),(this.kojinSyousaiFlg && this.dispFlg)));// 血液型
    				column.add(selectChek(kyaDto.getKyaAddCd(),( this.kojinSyousaiFlg && this.bunkatuFlg && this.codeFlg & this.authAddrRefFlg )));// 都道府県コード
    				column.add(selectChek(kyaDto.getKyaAddressDsp(),this.kojinSyousaiFlg && this.ketugouFlg & this.authAddrRefFlg)); // 結合住所
    				column.add(selectChek(kyaDto.getKyaSyokugyoDsp(),(this.kojinSyousaiFlg && this.dispFlg)));// 職業
    				column.add(selectChek(kyaDto.getKyaNendaiDsp(),(this.kojinSyousaiFlg && this.dispFlg))); // 年代
    				column.add(selectChek(kyaDto.getMakKbnDsp(),(this.kojinSyousaiFlg && this.mailFlg && this.dispFlg & this.authMailRefFlg)));// メールアドレス区分
    				column.add(selectChek(kyaDto.getKyaKinmuSakiAddCd(),(this.kinmuSakiKihonFlg && this.bunkatuFlg && this.codeFlg & this.authAddrRefFlg )));// 勤務先都道府県コード
    				column.add(selectChek(kyaDto.getKyaKinmuSakiAddDsp(),(this.kinmuSakiKihonFlg && this.ketugouFlg & this.authAddrRefFlg  )));// 勤務先住所
    				column.add(selectChek(kyaDto.getKyaRenmei1Sei(),this.renmeiFlg));// 連名1姓
    				column.add(selectChek(kyaDto.getKyaRenmei1Mei(),this.renmeiFlg));// 連名1名
    				column.add(selectChek(kyaDto.getKyaRenmei2Sei(),this.renmeiFlg));// 連名2姓
    				column.add(selectChek(kyaDto.getKyaRenmei2Mei(),this.renmeiFlg));// 連名2名
    				column.add(selectChek(kyaDto.getKyaRenmei3Sei(),this.renmeiFlg));// 連名3姓
    				column.add(selectChek(kyaDto.getKyaRenmei3Mei(),this.renmeiFlg));// 連名3名
    				column.add(selectChek(kyaDto.getKyaRenmei4Sei(),this.renmeiFlg));// 連名4姓
    				column.add(selectChek(kyaDto.getKyaRenmei4Mei(),this.renmeiFlg));// 連名4名
    				column.add(selectChek(kyaDto.getKyaGyosyuDsp(),(this.kigyouSyousaiFlg && this.dispFlg)));// 業種
    				column.add(selectChek(kyaDto.getKyaGyosyuCd(),(this.kigyouSyousaiFlg && this.codeFlg)));// 業種コード
    				column.add(selectChek(kyaDto.getKyaShohon(),this.kigyouSyousaiFlg)); // 資本
    				column.add(selectChek(kyaDto.getKyaEmp(),this.kigyouSyousaiFlg));// 従業数
    				column.add(selectChek(kyaDto.getKyaNensyou(),this.kigyouSyousaiFlg));// 年商
    				column.add(selectChek(kyaDto.getKyaTanName(),this.tanNameFlg));// 担当者名
    				column.add(selectChek(kyaDto.getKyaKetName(),this.tanNameFlg));// 決裁者名
    				column.add(selectChek(kyaDto.getKyaDaiName(),this.tanNameFlg));// 代表者名
    				column.add(selectChek(kyaDto.getKyaTanTelDsp(),(this.tanRenrakuFlg)));// 担当者電話番号
    				column.add(selectChek(kyaDto.getKyaKetTelDsp(),(this.tanRenrakuFlg)));// 決裁者電話番号
    				column.add(selectChek(kyaDto.getKyaDaiTelDsp(),(this.tanRenrakuFlg)));// 代表者電話番号
    				column.add(selectChek(kyaDto.getKyaTanMTelDsp(),(this.tanRenrakuFlg)));// 担当者携帯番号
    				column.add(selectChek(kyaDto.getKyaKetMTelDsp(),(this.tanRenrakuFlg)));// 決裁者携帯番号
    				column.add(selectChek(kyaDto.getKyaDaiMTelDsp(),(this.tanRenrakuFlg)));// 代表者携帯番号
    				column.add(selectChek(kyaDto.getKyaTanMail(),this.tanRenrakuFlg));// 担当者メール
    				column.add(selectChek(kyaDto.getKyaKetMail(),this.tanRenrakuFlg));// 決裁者メール
    				column.add(selectChek(kyaDto.getKyaDaiMail(),this.tanRenrakuFlg));// 代表者メール
    				column.add(selectChek(kyaDto.getKyaTanSexDsp(),(this.tanSyousaiFlg && this.dispFlg)));// 担当者性別
    				column.add(selectChek(kyaDto.getKyaKetSexDsp(),(this.tanSyousaiFlg && this.dispFlg)));// 決裁者性別
    				column.add(selectChek(kyaDto.getKyaDaiSexDsp(),(this.tanSyousaiFlg && this.dispFlg)));// 代表者性別
    				column.add(selectChek(kyaDto.getKyaTanSex(),(this.tanSyousaiFlg && this.codeFlg)));// 担当者性別コード
    				column.add(selectChek(kyaDto.getKyaKetSex(),(this.tanSyousaiFlg && this.codeFlg)));// 決裁者性別コード
    				column.add(selectChek(kyaDto.getKyaDaiSex(),(this.tanSyousaiFlg && this.codeFlg)));// 代表者性別コード
    				column.add(selectChek(kyaDto.getKyaTanAge(),this.tanSyousaiFlg));// 担当者年齢
    				column.add(selectChek(kyaDto.getKyaTanBsyo(),this.tanSyousaiFlg));// 担当者部署
    				column.add(selectChek(kyaDto.getKyaTanBuka(),this.tanSyousaiFlg));// 担当者部課
    				column.add(selectChek(kyaDto.getKyaTanYaku(),this.tanSyousaiFlg));// 担当者役職
    				column.add(selectChek(kyaDto.getKyaTanBikou(),this.tanSyousaiFlg));// 担当者備考
    				column.add(selectChek(kyaDto.getKyaKetAge(),this.tanSyousaiFlg));// 決裁者年齢
    				column.add(selectChek(kyaDto.getKyaKetBsyo(),this.tanSyousaiFlg));// 決裁者部署
    				column.add(selectChek(kyaDto.getKyaKetBuka(),this.tanSyousaiFlg));// 決裁者部課
    				column.add(selectChek(kyaDto.getKyaKetYaku(),this.tanSyousaiFlg));// 決裁者役職
    				column.add(selectChek(kyaDto.getKyaKetBikou(),this.tanSyousaiFlg));// 決裁者備考
    				column.add(selectChek(kyaDto.getKyaDaiAge(),this.tanSyousaiFlg));// 代表者年齢
    				column.add(selectChek(kyaDto.getKyaDaiYaku(),this.tanSyousaiFlg));// 代表役職
    				column.add(selectChek(kyaDto.getKyaDaiBikou(),this.tanSyousaiFlg));// 代表備考

    				String[] entries=(String[])column.toArray(new String[0]);

    				writer.writeNext(entries );

    	        	if((0 != syoriCnt && 0 == syoriCnt%100) || (allCnt == syoriCnt) ){
    					// 処理パーセントセット
    					this.companyDao.updateExPercent(this.companyCd, syoriCnt * 100
    							/ allCnt, HmConst.BATCH_SYSTEM_USERID);
    					writeResultFile("エクスポート中 ： " + syoriCnt + "件完了");
    				}
    				++syoriCnt;
    			}

				currentCnt += this.kokyakuLis.size();
				loopCnt++;
				dispCntFrom = dispCnt*loopCnt;

				this.kokyakuLis.clear();
				this.kokyakuLis = null;

				try{
					Thread.sleep(100);
                }catch(InterruptedException e){}

			} while (currentCnt < allCnt);

			//2010/07/21 ikemoto 顧客が0件の場合
			if (allCnt == 0) {
				// 処理パーセントセット
				this.companyDao.updateExPercent(this.companyCd, 100
						, HmConst.BATCH_SYSTEM_USERID);
				writeResultFile("エクスポート中 ： " + 0 + "件完了");
			}

			// CSVファイル閉じる
			osw.close();
			fos.close();
			writer.close();


			//処理結果ファイル
			sBw.write( "出力指示顧客件数：" + allCnt + "件　CSV出力済み顧客件数：" + ( syoriCnt - 1 ) + "件" );


			// 処理状況テキストファイル閉じる
			sBw.close();
			sOsw.close();
			sFos.close();

		} catch (Exception ex) {
			clog.info("[csvFileControl]***************エラー***************");
			clog.info(ex);
			clog.info("[csvFileControl]************************************");
		}

		finally {
			try {
				osw.close();
				fos.close();
				writer.close();

				sBw.close();
				sOsw.close();
				sFos.close();
			} catch (Exception e) {
				clog.info("[csvFileControl]***************エラー***************");
				clog.info(e);
				clog
						.info("[csvFileControl]************************************");
			}
		}
	}

	/**
	 * タスク終了処理 ※トランザクション
	 */
	public void endProc() {

		// 配信ステータスを更新
		if (this.exceptionFlg) {
			// [処理完了（エラー有り）]に更新
			this.companyDao.updateExportStatus(this.companyCd,
					HmConst.EXPORT_STATUS_ERREND, HmConst.BATCH_SYSTEM_USERID);
		} else if (this.cancelFlg) {
			// [キャンセル]に更新
			this.companyDao.updateExportStatus(this.companyCd,
					HmConst.EXPORT_STATUS_CANCEL, HmConst.BATCH_SYSTEM_USERID);
		} else {
			// [処理完了]に更新
			this.companyDao.updateExportStatus(this.companyCd,
					HmConst.EXPORT_STATUS_END, HmConst.BATCH_SYSTEM_USERID);
		}
	}

	/**
	 * 処理結果ファイルの書き込み
	 * @throws IOException
	 * @throws FileNotFoundException
	 * @throws UnsupportedEncodingException
	 */
	private void writeResultFile(final String text) throws IOException{

		if(null == this.resultWriter){
			if(!GrFile.isExistFile( this.getRetFilePath() + "result.txt")){
				//ディレクトリ生成
				GrFile.makeDirectory( this.getRetFilePath() );
				//空ファイル生成
				GrFile.createFile( this.getRetFilePath() + "result.txt");
			}
			// 11/03/18 ootsubo ファイル作成と同期を取るよう修正
//			this.resultWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream( this.getRetFilePath() + "result.txt" ), "UTF-8"));
			this.resultWriter = GrFile.getBufferedWriter( this.getRetFilePath() + "result.txt", "UTF-8", true );
		}

		String now = GrDate.timestampToStr(GrDate.getSysTimestamp(), "yyyy/MM/dd HH:mm:ss");

		this.resultWriter.write("[" + now + "]" + text);
		this.resultWriter.newLine();
		this.resultWriter.flush();
	}

	/**
	 * 処理結果ファイル格納フォルダパス取得
	 * @param companyCd
	 * @return
	 */
	private String getRetFilePath() throws IOException {


		String retFilePath =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
			File.separator +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			this.companyCd +
			File.separator +
			HmConst.KKANRI_FOLDER_NAME +
			File.separator +
			HmConst.EXPORT_DATA_FOLDER_NAME +
			File.separator ;

		return retFilePath;
	}

	public void setCompanyDao(CompanyDao companyDao) {
		this.companyDao = companyDao;
	}

	public void setKokyakuDao(KokyakuDao kokyakuDao) {
		this.kokyakuDao = kokyakuDao;
	}

}