package jp.co.groony.hm.batch.dynamic.hmma.hmma017;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.dynamic.HmDTask;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.DynamicTaskDao;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.HirePurchaseImportDao;
import jp.co.groony.hm.dao.HirePurchaseImportDataTransitionDao;
import jp.co.groony.hm.dao.HirePurchaseImportDetailsDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.DynamicTaskDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.dto.HirePurchaseImportDataTransitionDto;
import jp.co.groony.hm.dto.HirePurchaseImportDetailsDto;
import jp.co.groony.hm.dto.HirePurchaseImportDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.logic.HmHirePurchaseImportDataLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.apache.log4j.Logger;
import org.seasar.dao.NotSingleRowUpdatedRuntimeException;

import au.com.bytecode.opencsv.CSVReader;

/**
 * 売掛金データインポートタスク
 *
 * ※HmTaskを継承する。 ※タスククラスはスレッドです。スレッドセーフな設計にする必要があります。
 *
 * @author k.watabe
 */
public class Hmma017C4DTask extends HmDTask {

	/**
	 * 子クラス用のロガー
	 */
	private static Logger clog = Logger.getLogger(Hmma017C4DTask.class);

	/**
	 * システム共通プロパティファイルのインスタンス
	 */
	public HmProp hmProp;

	/**
	 * ダイナミックタスク制御テーブルDAO
	 */
	public DynamicTaskDao dtDao;

	/**
	 * 汎用マスタテーブルDAO
	 */
	public HanyouMastDao hanyouMastDao;

	/**
	 * 会社テーブルDAO
	 */
	public CompanyDao companyDao;

	/**
	 * 店舗テーブルDAO
	 */
	public OfficeDao officeDao;

	/**
	 * 売掛金データ移行管理DAO
	 */
	public HirePurchaseImportDataTransitionDao hirePurchaseImportDataTransitionDao;

	/**
	 * 顧客テーブルDAO
	 */
	public KokyakuDao kokyakuDao;

	/**
	 * インポート売掛金DAO
	 */
	public HirePurchaseImportDao hirePurchaseImportDao;

	/**
	 * インポート売掛金支払履歴DAO
	 */
	public HirePurchaseImportDetailsDao hirePurchaseImportDetailsDao;

	/**
	 * 商品マスタテーブルDAO
	 */
	public GoodsDao goodsDao;

	/**
	 * 販促ユーザDAO
	 */
	public HansokuUserDao hansokuUserDao;

	/**
	 * 予期しない例外有無
	 */
	private boolean exceptionFlg;

    /**
     * インポートエラー有無
     */
	private boolean importErrFlg;

    /**
     * キャンセル有無
     */
	private boolean cancelFlg;

    /**
     * 処理結果ファイルのライター
     */
	private BufferedWriter resultWriter;

	/**
	 * エラーメッセージ
	 */
	private String valiMessage;

	/**
	 * 売掛金インポート情報共通ロジック
	 */
	public HmHirePurchaseImportDataLogic hmHirePurchaseImportDataLogic;

	/**
	 * コンストラクタ ※S2コンテナからタスクコンポーネントを取得する際にコールされます。自分でコールしないで下さい。
	 * 引数はdiconに設定したダミー値がとりあえず設定されます。
	 *
	 * @param name：スレッド名称
	 * @param companyCd：会社コード
	 */
	public Hmma017C4DTask(String name) {

		// スレッド名称を設定
		super(name);
	}

	/**
	 * 売掛金データインポートタスク処理
	 *
	 * @return 本タスクではtrue（正常終了）のみ
	 * @throws 本タスクでは例外はすべて内部でキャッチします。
	 */
	public boolean executeTask() throws Exception {

		clog.info("[executeTask]売掛金データインポートタスクを開始します。---------------------------------------------");

		try {

			// 初期処理
			this.cancelFlg = this.initProc();

			if( false == this.cancelFlg ) {
				// 売掛金データインポート
				this.importHirePurchase();
			}
		} catch (Exception e) {
			this.exceptionPrint(e);
			this.exceptionFlg = true;
		} finally {
			// 終了処理
			this.endProc();

			if( null != this.resultWriter ) {
				// 処理結果ファイルのクローズ
				this.resultWriter.close();
			}
		}

		clog.info("[executeTask]タスクのメイン処理を終了します。 ");

		return true;
	}

	/**
	 * 売掛金データインポート
	 *
	 */
	@SuppressWarnings("unchecked")
	public void importHirePurchase() throws IOException {

		final DynamicTaskDto dtDto =
			this.dtDao.selectById(this.dtaskId);
		// パラメータ取得
		final Integer companyCd = Integer.valueOf( dtDto.getDtParam1() );	// 会社コード
		final String encodeKbn = dtDto.getDtParam4();						// エンコード区分
		final String colRefStr = dtDto.getDtParam7();						// 売掛金項目との関連付け

		// 売掛金データインポートファイルパス
		String hirePurchaseImpTmpFilePath =
			hmHirePurchaseImportDataLogic.getUploadHirePurchaseImpTmpDir(companyCd, dtDto.getDtParam2()) +
			File.separator +
			dtDto.getDtParam3();

		FileInputStream is = new FileInputStream( hirePurchaseImpTmpFilePath );
		InputStreamReader in;

		// エンコードの設定
		HanyouMastDto hanyouMastDto =
			this.hanyouMastDao.selectById( HmConst.HCD_KOKYKU_IMPORT_ENCODE, encodeKbn );
		String encode = null;
		if( null != hanyouMastDto ) {
			encode = hanyouMastDto.getItemName();
		}
		if( null != encode ) {
			in = new InputStreamReader( is, encode );
		} else {
			// 文字コード指定なしの場合、プラットフォームに依存したデフォルト文字コードで読み出される。
			in = new InputStreamReader( is );
		}

		// 初期化
		this.cancelFlg = false;
		this.exceptionFlg = false;
		this.importErrFlg = false;
		// カウンタ
		int allCnt = 0;		//売掛金データインポート予定件数（CSVファイル行数）
		int allReceivable = 0;	//売掛金額
		int errcnt = 0;		//処理エラー件数
		CSVReader csvReader = new CSVReader( in );
		List<String[]> csvLines = null;

		try {
			csvLines = csvReader.readAll();

			// 売掛金データインポートCSVファイルの行数を取得
			allCnt = csvLines == null ? 0 : csvLines.size();

			writeResultFile( "インポート予定件数 = " + String.valueOf( allCnt ) + "件" );

            clog.info("[initProc]売掛金データ登録開始[会社コード=" + companyCd + "]");

			int idx = 1;
			for( String[] line : csvLines ) {
				try {
					this.valiMessage = "";

	            	// 1レコードのカラム単位でリスト作成。
	            	List<String> receivableColumns = this.reOrderColumns(Arrays.asList( line ), colRefStr);

	            	// 登録処理
	            	try {
	            		allReceivable += this.insertHirePurchaseImport(receivableColumns, companyCd);
	            	} catch (Exception e) {
	            		allReceivable += 0;
	            	}
	            	if( false == GrStr.isBlank( this.valiMessage )  ) {
	            		this.importErrFlg = true;
						errcnt += 1;
	            		writeResultFile( "データエラーのためインポートしません[行番号=" + String.valueOf(idx) + "]" + this.valiMessage );
	            	}
				} catch( NotSingleRowUpdatedRuntimeException e ) {
					this.exceptionPrint( e );
					this.importErrFlg = true;
					errcnt += 1;
					clog.error("[executeTask]インポート処理で排他制御エラー[行番号=" + String.valueOf(idx) + "]");
					writeResultFile("インポート処理で排他制御エラー[行番号=" + String.valueOf(idx) + "]");
	        		continue;
	        	} catch( Exception e ) {
					this.exceptionPrint( e );
					this.importErrFlg = true;
					errcnt += 1;
					clog.error("[executeTask]インポート処理で予期しない例外発生[行番号=" + String.valueOf(idx) + "]");
					writeResultFile("インポート処理で予期しない例外発生[行番号=" + String.valueOf(idx) + "]");
	        		continue;

				} finally {
					if( ( 0 != idx && 0 == idx%100 ) || ( allCnt == idx ) ) {
			        	// 進捗を更新
						this.hirePurchaseImportDataTransitionDao.updateImportPercent(companyCd, idx * 100 / allCnt, HmConst.BATCH_SYSTEM_USERID);
		        		writeResultFile("売掛金データインポート中 ： " + String.valueOf(idx) + "件完了（内" + String.valueOf(errcnt) + "件エラー）");
		        	}
					idx++;
	        	}
            }
			writeResultFile( "インポート売掛金総額 = " + String.valueOf(allReceivable) + "円" );
			this.updLastImpFileName(companyCd);
            clog.info("[initProc]売掛金データ登録完了[会社コード=" + companyCd + "]");
        } catch( IOException e ) {
        	this.exceptionPrint(e);
        	csvReader.close();
            in.close();
        	is.close();
            this.exceptionFlg = true;
        } finally {
        	csvReader.close();
            in.close();
            is.close();
        }
	}

	/**
	 * インポート項目の関連付けにより項目の並び順を変える
	 *
	 * @param hirePurchaseColumns
	 * @param colRefStr
	 * @return
	 */
	private List<String> reOrderColumns(List<String> hirePurchaseColumns, String colRefStr) {

		List<String> bufList = new ArrayList<String>();

		String[] colNum = colRefStr.split(",");
		Integer idx = null;

        //店舗コード
		if (!GrStr.isBlank(colNum[0])) {
			idx = new Integer(colNum[0]);
			bufList.add(GrStr.zenkakuToHankaku(hirePurchaseColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //顧客コード
		if (!GrStr.isBlank(colNum[1])) {
			idx = new Integer(colNum[1]);
			bufList.add(GrStr.zenkakuToHankaku(hirePurchaseColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //商品コード
		if (!GrStr.isBlank(colNum[2])) {
			idx = new Integer(colNum[2]);
			bufList.add(GrStr.zenkakuToHankaku(hirePurchaseColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //購入金額
		if (!GrStr.isBlank(colNum[3])) {
			idx = new Integer(colNum[3]);
			bufList.add(GrStr.zenkakuToHankaku(hirePurchaseColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //売掛残金
		if (!GrStr.isBlank(colNum[4])) {
			idx = new Integer(colNum[4]);
			bufList.add(GrStr.zenkakuToHankaku(hirePurchaseColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //購入日
		if (!GrStr.isBlank(colNum[5])) {
			idx = new Integer(colNum[5]);
			bufList.add(GrStr.zenkakuToHankaku(hirePurchaseColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //契約担当コード 
		if (!GrStr.isBlank(colNum[6])) {
			idx = new Integer(colNum[6]);
			bufList.add(GrStr.zenkakuToHankaku(hirePurchaseColumns.get(idx)));
		} else {
			bufList.add("");
		}

		return bufList;
	}

	/**
	 * 売掛金データ登録
	 * @param hirePurchaseColumns
	 * @param companyCd
	 * @throws Exception 
	 */
	public int insertHirePurchaseImport(final List<String> hirePurchaseColumns, final Integer companyCd) throws Exception {
		// validation
		HirePurchaseImportDto hpiDto = this.validateData(companyCd, hirePurchaseColumns);
		int receivable = 0;
		try {
			// エラー
			if(true == hpiDto.isImportError()) {
				return receivable;
			}
			// インポート売掛金データ登録
			this.hirePurchaseImportDao.insertNoProperty(hpiDto);
			// インポート売掛金支払い履歴データ登録
			HirePurchaseImportDetailsDto hpidDto = this.getHirePurchaseImportDetailsData(hpiDto);
			this.hirePurchaseImportDetailsDao.insert(hpidDto);
			receivable = hpiDto.getReceivable();
		} catch(Exception e) {
			this.exceptionPrint(e);
			hpiDto.setImportError(true);
			this.valiMessage += "{データ登録エラー}";
			this.exceptionFlg = true;
			throw e;
		}
		return receivable;
	}

	/**
	 * データチェック
	 * @param companyCd
	 * @param hirePurchaseColumns
	 *
	 */
	private HirePurchaseImportDto validateData(final Integer companyCd, final List<String> hirePurchaseColumns) {

		HirePurchaseImportDto hpiDto = new HirePurchaseImportDto();

		final int allColumnCnt = 7;
		if(allColumnCnt < hirePurchaseColumns.size()) {
			hpiDto.setImportError(true);
			this.valiMessage += "{項目数超過}";
		}

		int idx = 1;

		try {
			for(String columnData : hirePurchaseColumns) {
				// 書式チェック(半角数字)
				boolean isHankakuSuji = GrStr.isMatchRegularExpression(columnData, HmConst.PATTERN_HNKAKU_SUJI);

				columnData = false == GrStr.isBlank(columnData) ? columnData : null;

				switch(idx) {
				// 1.店舗コード
				case 1:
					// 必須チェック
					if (null == columnData) {
						// エラー
						hpiDto.setImportError(true);
						this.valiMessage += "{店舗コード：必須項目}";
					}
					// 存在チェック(店舗コード)
					else if(false == this.isRealizeOffice(companyCd, Integer.parseInt(columnData))) {
						// エラー
						hpiDto.setImportError(true);
						this.valiMessage += "{店舗コード：データ不正}";
					}
					hpiDto.setCompanyCd(companyCd);
					hpiDto.setOfficeCd(Integer.parseInt(columnData));
					break;

				// 2.顧客コード
				case 2:
					// 必須チェック
					if (null == columnData) {
						// エラー
						hpiDto.setImportError(true);
						this.valiMessage += "{顧客コード：必須項目}";
					} else {
						// 存在チェック(顧客コード)
						KokyakuDto kokyakuDto = this.getKokyakuData(companyCd, Integer.parseInt(columnData));
						if(kokyakuDto == null) {
							// エラー
							hpiDto.setImportError(true);
							this.valiMessage += "{顧客コード：データ不正}";
						} else {
							hpiDto.setKaiinNo(kokyakuDto.getKyaKaiinNo());
						}
					}
					break;

				// 3.商品ID
				case 3:
					// 必須チェック
					if (null == columnData) {
						// エラー
						hpiDto.setImportError(true);
						this.valiMessage += "{商品ID：必須項目}";
					} else {
						// 存在チェック(商品ID)
						List<GoodsDto> goodsDtoList = this.getGoodsData(companyCd, columnData);
						if (goodsDtoList.size() == 0) {
							// エラー
							hpiDto.setImportError(true);
							this.valiMessage += "{商品ID：未登録}";
						} else if (goodsDtoList.size() > 1) {
							// エラー
							hpiDto.setImportError(true);
							this.valiMessage += "{商品ID：複数の該当商品有り}";
						} else {
							hpiDto.setGoodsId(goodsDtoList.get(0).getGdsGoodsId());
							// 商品名
							hpiDto.setGoodsName(goodsDtoList.get(0).getGdsGoodsName());
							// 売上区分
							hpiDto.setSalesKbn(goodsDtoList.get(0).getGdsSalesKbn());
							// チケット区分
							hpiDto.setTicketKbn(goodsDtoList.get(0).getGdsTicketKbn());
						}
					}
					break;

				// 4.合計金額
				case 4:
					// 必須チェック
					if (null == columnData) {
						// エラー
						hpiDto.setImportError(true);
						this.valiMessage += "{合計金額：必須項目}";
					}
					// 合計金額
					else if(false == isHankakuSuji) {
						// エラー
						hpiDto.setImportError( true );
						this.valiMessage += "{合計金額：データ不正}";
					} else {
						hpiDto.setTotal(Integer.parseInt(columnData));
					}
					break;

				// 5.売掛残金
				case 5:
					// 必須チェック
					if (null == columnData) {
						// エラー
						hpiDto.setImportError(true);
						this.valiMessage += "{売掛残金：必須項目}";
					}
					// 消費者種別
					else if (false == isHankakuSuji || Integer.parseInt(columnData) > hpiDto.getTotal()) {
						// エラー
						hpiDto.setImportError( true );
						this.valiMessage += "{売掛残金：データ不正}";
					} else {
						// 売掛金
						hpiDto.setReceivable(Integer.parseInt(columnData));
					}
					break;
				// 6.購入日
				case 6:
					// 書式チェック(日付)
					if( null != columnData ) {
						columnData = columnData.replaceAll("-", "/");
					}
					if( !GrDate.isParseDate( columnData, "yyyy/MM/dd" ) && null != columnData ) {
						// エラー
						hpiDto.setImportError( true );
						this.valiMessage += "{購入日：書式エラー}";
						break;
					} else if( null != columnData ) {
						// 頭金支払日
						hpiDto.setHandselDate(GrDate.strToTimestamp(columnData, "yyyy/MM/dd"));
					} else {
						// 頭金支払日
						hpiDto.setHandselDate(GrDate.getSysTimestamp());
					}
					break;
				// 7.契約担当コード 
				case 7:
					// 存在チェック(販促ユーザ)
					HansokuUserDto hansokuUserDto =
						this.hansokuUserDao.selectById( companyCd, columnData );
					if( null == hansokuUserDto && null != columnData ) {
						// エラー
						hpiDto.setImportError( true );
						this.valiMessage += "{契約担当コード：データ不正}";
					} else if( null != hansokuUserDto && null != columnData ) {
						// 契約担当ID
						hpiDto.setSalesGoodsTantouId(hansokuUserDto.getHaUserId());
						// 契約担当名
						hpiDto.setSalesGoodsTantouName(hansokuUserDto.getHaUserName());
					} else {
						// 契約担当ID
						hpiDto.setSalesGoodsTantouId(null);
						// 契約担当名
						hpiDto.setSalesGoodsTantouName(null);
					}
					break;
				}
				idx++;
			}
		} catch(Exception e) {
			this.exceptionPrint(e);
			hpiDto.setImportError(true);
			this.valiMessage += "{データ登録エラー}";
			return hpiDto;
		}

		// 数量の設定（１固定）
		hpiDto.setAmount(1);
		// 頭金
		hpiDto.setHandsel(hpiDto.getTotal().intValue() - hpiDto.getReceivable().intValue());
		// 頭金支払[現金]
		hpiDto.setHandselCash(hpiDto.getHandsel());
		// 頭金支払[クレジット]
		hpiDto.setHandselCredit(0);
		// 頭金支払[金券]
		hpiDto.setHandselTicket(0);
		// 頭金支払[利用ポイント]
		hpiDto.setHandselPoint(0);
//		// 頭金支払日
//		hpiDto.setHandselDate(GrDate.getSysTimestamp());
		// 支払済回数(頭金含まず)
		hpiDto.setPaidCount(0);
		// 支払済金額(頭金含む)
		hpiDto.setPaidTotal(hpiDto.getHandsel());
		// 売掛金支払[現金]
		hpiDto.setReceivableCash(hpiDto.getHandsel());
		// 売掛金支払[クレジット]
		hpiDto.setReceivableCredit(0);
		// 売掛金支払[金券]
		hpiDto.setReceivableTicket(0);
		// 最新支払日
		hpiDto.setReceivableLastUpdate(null);
		// 売掛金支払完了日
		hpiDto.setReceivableCompletedDate(null);
		// 売掛金支払完了フラグ
		hpiDto.setReceivableCompletedFlg(null);
		// 削除フラグ
		hpiDto.setDeleteFlg(false);
		// 登録ユーザ
		hpiDto.setRegUser(HmConst.BATCH_SYSTEM_USERID);
		// 登録日付
		hpiDto.setRegDate(GrDate.getSysTimestamp());
		// 更新ユーザ
		hpiDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
		// 更新日付
		hpiDto.setUpdDate(GrDate.getSysTimestamp());

		return hpiDto;
	}

	/**
	 * インポート売掛金支払履歴データ設定
	 * @param companyCd
	 * @param hirePurchaseColumns
	 *
	 */
	private HirePurchaseImportDetailsDto getHirePurchaseImportDetailsData(final HirePurchaseImportDto hpiDto) {

		HirePurchaseImportDetailsDto hpidDto = new HirePurchaseImportDetailsDto();

		// 会社コード
		hpidDto.setCompanyCd(hpiDto.getCompanyCd());
		// 店舗コード
		hpidDto.setOfficeCd(hpiDto.getOfficeCd());
		// 売掛インポートNO
		hpidDto.setHirePurchaseImportNo(this.hirePurchaseImportDao.getCurrvalGoodsIdSeq());
		// 売掛金支払回
		hpidDto.setHpRoundNo(1);
		// 担当コード
		hpidDto.setUserId(null);
		// 売掛金支払店舗コード
		hpidDto.setReceivableOfficeCd(0);
		// 売掛金支払端末ID
		hpidDto.setReceivableTermId(null);
		// 売掛金支払レシート番号
		hpidDto.setReceivableSalesNo(0);
		// 売掛金支払レシート順序
		hpidDto.setReceivableReceiptOrder(0);
		// レシートフォーマット
		hpidDto.setReceivableReceiptFormat(1);
		// 売掛金
		hpidDto.setReceivable(hpiDto.getReceivable());
		// 売掛金支払[現金]
		hpidDto.setReceivableCash(0);
		// 売掛金支払[クレジット]
		hpidDto.setReceivableCredit(0);
		// 売掛金支払[金券]
		hpidDto.setReceivableTicket(0);
		// 売掛金支払日
		hpidDto.setReceivableDate(null);
		// 削除フラグ
		hpidDto.setDeleteFlg(false);
		// 登録ユーザ
		hpidDto.setRegUser(HmConst.BATCH_SYSTEM_USERID);
		// 登録日付
		hpidDto.setRegDate(GrDate.getSysTimestamp());
		// 更新ユーザ
		hpidDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
		// 更新日付
		hpidDto.setTimestamp(GrDate.getSysTimestamp());
		// 同期日時
		hpidDto.setSyncKeyDate(GrDate.getSysTimestamp());
		// 同期区分
		hpidDto.setSyncKbn("0");

		return hpidDto;
	}

	/**
	 * 店舗コードの存在チェック
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	private boolean isRealizeOffice(Integer companyCd, Integer officeCd) {

		OfficeDto officeDto =
			this.officeDao.selectByCompanyCdOfficeCd(companyCd, officeCd);
		if ( null != officeDto ) {
			// 存在する場合
			return true;
		}

		return false;
	}

	/**
	 * 顧客データ取得処理
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	private KokyakuDto getKokyakuData(Integer companyCd, Integer kokyakuCd) {
		return this.kokyakuDao.selectById(companyCd, kokyakuCd);
	}

	/**
	 * 商品データ取得処理
	 * @param companyCd
	 * @param goodsCd
	 * @return
	 */
	private List<GoodsDto> getGoodsData(Integer companyCd, String goodsCd) {
		return this.goodsDao.selByGdsPublicGoodsCd(companyCd, goodsCd);
	}

	/**
	 * タスク初期処理 ※トランザクション
	 *
	 * @return true : 正常 false :
	 *         タスクキャンセル（配信データなしまたは削除フラグ=trueまたは配信ステータス論理エラーのため）
	 */
	private boolean initProc() throws IOException {

		writeResultFile("売掛金データインポート処理開始");

		final DynamicTaskDto dtDto = this.dtDao.selectById(this.dtaskId);
		// パラメータ取得
		final Integer companyCd = Integer.valueOf(dtDto.getDtParam1());	// 会社コード

		// アプリ利用会社情報の取得
		CompanyDto companyDto = this.companyDao.selectById( companyCd );

		// アプリ利用会社情報のチェック
		if( null == companyDto ) {
			clog.warn("[initProc]会社情報なし");
			return true;
		}

		// 売掛金データ移行情報取得
		HirePurchaseImportDataTransitionDto hpiDto = this.hirePurchaseImportDataTransitionDao.selectById(companyCd);

		// 売掛金データインポートステータスの更新
		if(HmConst.IMPORT_STATUS_INPECTED.equals(hpiDto.getHdtImportStatus())) {
			// [処理待ち] → [処理中]に更新
			this.hirePurchaseImportDataTransitionDao.updateImportStatus( companyCd, HmConst.IMPORT_STATUS_IN, HmConst.BATCH_SYSTEM_USERID);
		} else {
			// [処理待ち]でなければタスク終了（データ論理エラー）
			clog.error( "[initProc]売掛金データステータス不正[" + hpiDto.getHdtImportStatus() + "]");
			return true;
		}

		// 売掛金データインポート日時の更新
		this.hirePurchaseImportDataTransitionDao.updateImportDatetime(companyCd, GrDate.getSysTimestamp(), HmConst.BATCH_SYSTEM_USERID);

		// 売掛金データインポートエラー件数を初期化
		this.hirePurchaseImportDataTransitionDao.updateImportErrCnt(companyCd, 0, HmConst.BATCH_SYSTEM_USERID);

		clog.info("[initProc]売掛金データインポートタスク初期処理完了[会社コード=" + companyCd + "]");

		return false;
	}

	/**
	 * タスク終了処理 ※トランザクション
	 */
	private void endProc() throws IOException {

		final DynamicTaskDto dtDto = this.dtDao.selectById(this.dtaskId);
		// パラメータ取得
		final Integer companyCd = Integer.valueOf( dtDto.getDtParam1() );	// 会社コード

		// ステータスを更新
		if( true == this.exceptionFlg ) {
			// [処理完了（エラー有り）]に更新
			this.hirePurchaseImportDataTransitionDao.updateImportStatus(companyCd,	HmConst.IMPORT_STATUS_ERREND, HmConst.BATCH_SYSTEM_USERID);
			writeResultFile("売掛金データインポート処理完了（予期しない例外）");
		} else if( true == this.cancelFlg ) {
			// [キャンセル]に更新
			this.hirePurchaseImportDataTransitionDao.updateImportStatus(companyCd, HmConst.IMPORT_STATUS_CANCEL, HmConst.BATCH_SYSTEM_USERID);
			writeResultFile("売掛金データインポート処理完了（キャンセル）");
		} else if( this.importErrFlg ) {
			this.hirePurchaseImportDataTransitionDao.updateImportStatus(companyCd, HmConst.IMPORT_STATUS_ERREND, HmConst.BATCH_SYSTEM_USERID);
			writeResultFile("売掛金データインポート処理完了（エラーあり）");
			clog.warn("[executeTask]売掛金データインポートタスクを終了します。（エラーあり）---------------------------");
		} else {
			// [処理完了]に更新
			this.hirePurchaseImportDataTransitionDao.updateImportStatus( companyCd, HmConst.IMPORT_STATUS_END, HmConst.BATCH_SYSTEM_USERID );
			writeResultFile("売掛金データインポート処理完了（正常）");
		}
		clog.info("[initProc]売掛金データインポートタスク終了処理完了[会社コード=" + companyCd + "]");
	}

	/**
	 * インポートファイル名を更新
	 * @paam companyCd
	 *
	 */
	private void updLastImpFileName(final Integer companyCd) {
		final DynamicTaskDto dtDto = this.dtDao.selectById(this.dtaskId);
		// パラメータ取得
		final String fileName = dtDto.getDtParam3();	// インポートファイル名
		this.hirePurchaseImportDataTransitionDao.updateImportFile( companyCd, fileName, HmConst.BATCH_SYSTEM_USERID );
	}

	/**
	 * 処理結果ファイルの書き込み
	 * @param text
	 * @throws IOException
	 */
	private void writeResultFile(final String text) throws IOException{

		final DynamicTaskDto dtDto = this.dtDao.selectById(this.dtaskId);
		// パラメータ取得
		final Integer companyCd = Integer.valueOf( dtDto.getDtParam1() );	// 会社コード

		String retFilePath =
			hmHirePurchaseImportDataLogic.getImportResultFilePath(companyCd, HmConst.RESULT_TXT_PATH);

		if(null == this.resultWriter){
			if(!GrFile.isExistFile(retFilePath)){
				//ディレクトリ生成
				GrFile.makeDirectory(hmHirePurchaseImportDataLogic.getImportResultFilePath(companyCd, null));
				//空ファイル生成
				GrFile.createFile(retFilePath);
			}
			this.resultWriter = GrFile.getBufferedWriter(retFilePath, "UTF-8", true );
		}

		String now = GrDate.timestampToStr(GrDate.getSysTimestamp(), "yyyy/MM/dd HH:mm:ss");

		this.resultWriter.write("[" + now + "]" + text);
		this.resultWriter.newLine();
		this.resultWriter.flush();
	}
}