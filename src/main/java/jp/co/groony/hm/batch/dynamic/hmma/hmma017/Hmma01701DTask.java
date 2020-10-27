package jp.co.groony.hm.batch.dynamic.hmma.hmma017;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.dynamic.HmDTask;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.DynamicTaskDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.KokyakuRezeptDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.DynamicTaskDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuRezeptDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.logic.OutsideKokyakuRezeptLinkLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrPasswordZip;
import jp.co.groony.util.GrStr;

import org.apache.log4j.Logger;

import au.com.bytecode.opencsv.CSVWriter;

/**
 * 他社レセコン連携 未連携顧客をレセコンへ出力
 *
 */
public class Hmma01701DTask extends HmDTask {

	// 子クラス用のロガー
	private static Logger clog = Logger.getLogger(Hmma01701DTask.class);

	private static String ENC = "UTF-8";

	/**
	 * システム共通プロパティファイルのインスタンス
	 */
	public HmProp hmProp;

	// 会社コード（パラメータ）
	private Integer companyCd;
	// 店舗コード（パラメータ）
	private Integer officeCd;

	// 対象件数
	private int allCnt = 0;
	//処理済件数
	private int commit_cnt = 0;

	// キャンセル有無
	private boolean cancelFlg;

	// 予期しない例外有無
	private boolean exceptionFlg;

	/**
	 * 他社連携レセコン 会社識別子
	 */
	private String outsideRezeptLinkKey;

	/**
	 * 他社レセコン連携 会社、店舗の識別子（csv格納フォルダ名）
	 */
	private String outsideRezeptCsvDir;

	/**
	 * 他社レセコン連携 csvZIPパスワード
	 */
	private String outsideRezeptCsvPass;

	/**
	 * 作業フォルダ
	 */
	private String OUTSIDE_REZEPT_DATA_ROOTDIR;


	/**
	 * 会社DAO(S2コンポーネント)
	 */
	public CompanyDao companyDao;
	/**
	 * 店舗DAO(S2コンポーネント)
	 */
	public OfficeDao officeDao;

	/**
	 * 顧客 DAO
	 */
	public KokyakuDao kokyakuDao;

	/**
	 * 顧客 他社レセコン連携 保険情報DAO
	 */
	public KokyakuRezeptDao kokyakuRezeptDao;

	/**
	 * ダイナミックタスクDAO
	 */
	public DynamicTaskDao dynamicTaskDao;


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
	public Hmma01701DTask(String name) {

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

		clog.info("[executeTask]他社レセコン連携 未連携顧客をレセコンへ出力 タスクを開始します。---------------------------------------------");

		// 初期化
		this.cancelFlg = false;
		this.exceptionFlg = false;

		try {

			if (this.initProc()) { // パラメータから会社、店舗コードを取得。zipパスワード取得

				List<KokyakuDto> kokyakuDtoList = null;

				List<Object> ol;
				String zipPath = "";
				List<KokyakuDto> updKokyakuDtoList = null;
				List<KokyakuRezeptDto> insKokyakuRezeptDtoList = null;
				//1000件ごとにファイル出力
				int lpc = (allCnt/1000)+1;
				for (int i = 0; i < lpc; i++) {

					//1000件取得
					kokyakuDtoList = this.kokyakuRezeptDao.selectNoLinkKokyakuDtoList1000(this.companyCd, this.officeCd);
					if (kokyakuDtoList.size() == 0) {
						break;
					}

					try {
						//顧客リストからcsvファイルを作る（パスワード付きzipする）
						ol = this.createKokyakuZipFile(kokyakuDtoList);
						zipPath = (String)ol.get(0);
						updKokyakuDtoList = (List<KokyakuDto>)ol.get(1);
						insKokyakuRezeptDtoList = (List<KokyakuRezeptDto>)ol.get(2);

						kokyakuDtoList.clear();
						kokyakuDtoList = null;

						//顧客連携キーをデータに反映
						this.updateKokyaku(updKokyakuDtoList, insKokyakuRezeptDtoList);
						updKokyakuDtoList.clear();
						updKokyakuDtoList = null;
						insKokyakuRezeptDtoList.clear();
						insKokyakuRezeptDtoList = null;
						ol = null;

					} catch (Exception e) {

						this.exceptionPrint(e);

						//エラー時はzipファイル削除
						if (!GrStr.isBlank(zipPath)) {
							GrFile.del(zipPath);
						}
					}

					try{
						Thread.sleep(100);
					}catch(InterruptedException e){}

				}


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
				clog.error("[executeTask]他社レセコン連携 未連携顧客をレセコンへ出力 タスクを終了します。（予期しない例外）--------------------------");
			} else if (this.cancelFlg) {
				clog.warn("[executeTask]他社レセコン連携 未連携顧客をレセコンへ出力 タスクを終了します。（キャンセル）-------------------------------");
			} else {
				clog.info("[executeTask]他社レセコン連携 未連携顧客をレセコンへ出力 タスクを終了します。（正常）-------------------------------------");
			}

		}

		return true;
	}

	/**
	 * 顧客リストからcsvファイルを作る（パスワード付きzipする）
	 *
	 * @param kokyakuDtoList
	 * @return zipファイルのパス、顧客DTOリスト、顧客保険者情報DTOリスト
	 * @throws IOException
	 */
	public List<Object> createKokyakuZipFile(List<KokyakuDto> kokyakuDtoList) throws IOException {

		String tmpDirName = this.OUTSIDE_REZEPT_DATA_ROOTDIR + File.separator + this.outsideRezeptCsvDir + File.separator + "pk"+ File.separator + "tmp";

		// エクスポートCSVファイルライターの生成
		CSVWriter csvWriter = null;
		List<String> oneLineData = null;
		String linkId = "";

		List<KokyakuRezeptDto> insKokyakuRezeptDtoList = new ArrayList<KokyakuRezeptDto>();
		KokyakuRezeptDto kokyakuRezeptDto = null;
		List<KokyakuDto> updKokyakuDtoList = new ArrayList<KokyakuDto>();

		//連携csvファイル名
		String timestamp = GrDate.timestampToStr(GrDate.getSysTimestamp(), "yyyyMMddHHmmssSSS");
		String fileName = timestamp + "-" + GrStr.makeRandomString(4);
		try {

			csvWriter = new CSVWriter(new OutputStreamWriter(new FileOutputStream(tmpDirName + File.separator + fileName+".csv"), ENC ), ',');

			//csvファイル作成
			int idx = 0;
			for (KokyakuDto kokyakuDto : kokyakuDtoList) {

				kokyakuRezeptDto = new KokyakuRezeptDto();
				kokyakuRezeptDto.setCompanyCd(this.companyCd);
				kokyakuRezeptDto.setKokyakuCd(kokyakuDto.getKokyakuCd());
				//連携ID
				linkId = "P-" + timestamp + "-" + String.format("%04d", idx);
				//顧客連携キー
				kokyakuRezeptDto.setRezeptLinkKey(this.outsideRezeptLinkKey+"-"+kokyakuDto.getKokyakuCd());
				//保険証の切替
				kokyakuRezeptDto.setInsuranceSwitchFlg(false);

				boolean updFlg = false;
				//患者氏名が無い場合
				if (GrStr.isBlank(kokyakuDto.getKyaNameSei())) {
					kokyakuDto.setKyaNameSei("新規フリー");
					updFlg = true;
				}
				if (GrStr.isBlank(kokyakuDto.getKyaName())) {
					kokyakuDto.setKyaName("新規フリー");
					updFlg = true;
				}
				if (GrStr.isBlank(kokyakuDto.getKyaFurigana())) {
					kokyakuDto.setKyaFurigana("シンキフリー");
					updFlg = true;
				}
				//患者性別が無い場合
				if (GrStr.isBlank(kokyakuDto.getKyaSex())) {
					//デフォルト男性
					kokyakuDto.setKyaSex(HmConst.SEX_MAN);
					updFlg = true;
				}
				if (updFlg) {
					updKokyakuDtoList.add(kokyakuDto);
				}

				//csv1行データ
				oneLineData = this.outsideKokyakuRezeptLinkLogic.dtoToOneLineData("N", linkId, kokyakuDto, kokyakuRezeptDto);

				// CSV出力
				csvWriter.writeNext( (String[])oneLineData.toArray( new String[0] ) );
				oneLineData.clear();
				idx++;

				insKokyakuRezeptDtoList.add(kokyakuRezeptDto);

			}

		} finally {

			if( null != csvWriter ) {
				csvWriter.close();	//エクスポートCSVファイルのクローズ
			}
		}

		csvWriter = null;
		oneLineData = null;

		//パスワード付きzip
		ArrayList<String> srcFileNames = new ArrayList<String>();
		String csvPath = tmpDirName + File.separator + fileName+".csv";
		srcFileNames.add(csvPath);
		String zipPath = csvPath.replace("tmp", "customers");
		zipPath = zipPath.replace("csv", "zip");

		GrPasswordZip.zip(zipPath, srcFileNames, outsideRezeptCsvPass);

		//tmpファイルを削除
		GrFile.del(csvPath);

		List<Object> ol = new ArrayList<Object>();
		ol.add(zipPath);
		ol.add(updKokyakuDtoList);
		ol.add(insKokyakuRezeptDtoList);

		return ol;

	}

	/**
	 * 顧客連携キーをデータに反映
	 *
	 * @param kokyakuDtoList
	 * @param insKokyakuRezeptDtoList
	 */
	public void updateKokyaku(List<KokyakuDto> kokyakuDtoList, List<KokyakuRezeptDto> insKokyakuRezeptDtoList) {

		//顧客連携キーをデータに反映
		for (KokyakuDto kokyakuDto : kokyakuDtoList) {

			kokyakuDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
			kokyakuDto.setTimestamp(GrDate.getSysTimestamp());
			this.kokyakuDao.updateRezeptColumn(kokyakuDto);

			try{
				Thread.sleep(30);
			}catch(InterruptedException e){}
		}
		int idx = 0;
		DynamicTaskDto dynamicTaskDto = null;
		for (KokyakuRezeptDto insKokyakuRezeptDto : insKokyakuRezeptDtoList) {
			insKokyakuRezeptDto.setRegUser(HmConst.BATCH_SYSTEM_USERID);
			insKokyakuRezeptDto.setRegDate(GrDate.getSysTimestamp());
			insKokyakuRezeptDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
			insKokyakuRezeptDto.setTimestamp(GrDate.getSysTimestamp());
			this.kokyakuRezeptDao.insert(insKokyakuRezeptDto);

			try{
				Thread.sleep(30);
			}catch(InterruptedException e){}

			idx++;

			this.commit_cnt++;
			//10件ごとに処理件数更新
			if ((idx%10) == 0) {
				dynamicTaskDto = this.dynamicTaskDao.selectById(this.dtaskId);
				dynamicTaskDto.setDtParam4(String.valueOf(this.commit_cnt));
				this.dynamicTaskDao.update(dynamicTaskDto);
			}

		}

		//処理件数更新
		dynamicTaskDto = this.dynamicTaskDao.selectById(this.dtaskId);
		dynamicTaskDto.setDtParam4(String.valueOf(this.commit_cnt));
		this.dynamicTaskDao.update(dynamicTaskDto);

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
			clog.info("[initProc]他社レセコン連携 未連携顧客をレセコンへ出力 対象店舗無し[会社コード=" + this.companyCd + " 店舗コード=" + this.officeCd + "]");
			return false;
		}

		//作業フォルダ
		if (companyDto != null && !GrStr.isBlank(companyDto.getOutsideRezeptCd())) {
			this.OUTSIDE_REZEPT_DATA_ROOTDIR = this.outsideKokyakuRezeptLinkLogic.getOutsideRezeptCsvFolder(companyDto.getOutsideRezeptCd());
		}

		//他社連携レセコン 会社識別子
		this.outsideRezeptLinkKey = companyDto.getOutsideRezeptLinkKey();

		//他社レセコン連携 会社、店舗の識別子（csv格納フォルダ名）
		this.outsideRezeptCsvDir = officeDto.getOutsideRezeptCsvDir();

		//他社レセコン連携 csvZIPパスワード
		this.outsideRezeptCsvPass = officeDto.getOutsideRezeptCsvPass();

		//対象件数
		this.allCnt = this.kokyakuRezeptDao.selectNoLinkKokyakuCnt(this.companyCd, this.officeCd);
		DynamicTaskDto dynamicTaskDto = this.dynamicTaskDao.selectById(this.dtaskId);
		dynamicTaskDto.setDtParam3(String.valueOf(this.allCnt));
		this.dynamicTaskDao.update(dynamicTaskDto);

		clog.info("[initProc]他社レセコン連携 未連携顧客をレセコンへ出力 タスク初期処理完了[会社コード=" + this.companyCd + " 店舗コード=" + this.officeCd + "]");

		return true;
	}

	/**
	 * タスク終了処理 ※トランザクション
	 */
	public void endProc() {

	}

}