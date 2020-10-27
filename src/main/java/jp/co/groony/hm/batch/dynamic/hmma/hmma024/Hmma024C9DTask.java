package jp.co.groony.hm.batch.dynamic.hmma.hmma024;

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
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.SalesChargeTicketsDao;
import jp.co.groony.hm.dao.SalesChargeTicketsHistoryDao;
import jp.co.groony.hm.dao.SalesDao;
import jp.co.groony.hm.dao.SalesDetailsDao;
import jp.co.groony.hm.dao.SalesTicketsImportDataTransitionDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.DynamicTaskDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.SalesChargeTicketsDto;
import jp.co.groony.hm.dto.SalesChargeTicketsHistoryDto;
import jp.co.groony.hm.dto.SalesTicketsImportDataTransitionDto;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.apache.log4j.Logger;
import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.util.StringUtil;

import au.com.bytecode.opencsv.CSVReader;

/**
 * 販売済みチャージチケットデータインポートタスク
 *
 * ※HmTaskを継承する。 ※タスククラスはスレッドです。スレッドセーフな設計にする必要があります。
 *
 * @author ikemoto
 */
public class Hmma024C9DTask extends HmDTask {

	/**
	 * 子クラス用のロガー
	 */
	private static Logger clog = Logger.getLogger(Hmma024C9DTask.class);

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
	 * 販売済みチケットインポート情報移行管理
	 */
	public SalesTicketsImportDataTransitionDao salesTicketsImportDataTransitionDao;

	/**
	 * 顧客テーブルDAO
	 */
	public KokyakuDao kokyakuDao;

	/**
	 * 商品マスタテーブルDAO
	 */
	public GoodsDao goodsDao;

	/**
	 * 販売済チャージチケットTBL DAO
	 */
	public SalesChargeTicketsDao salesChargeTicketsDao;

	/**
	 * 販売済みチャージチケット履歴TBL DAO
	 */
	public SalesChargeTicketsHistoryDao salesChargeTicketsHistoryDao;

	/**
	 * 売上TBL DAO
	 */
	public SalesDao salesDao;

	/**
	 * 売上明細TBL DAO
	 */
	public SalesDetailsDao salesDetailsDao;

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
	 * コンストラクタ ※S2コンテナからタスクコンポーネントを取得する際にコールされます。自分でコールしないで下さい。
	 * 引数はdiconに設定したダミー値がとりあえず設定されます。
	 *
	 * @param name：スレッド名称
	 * @param companyCd：会社コード
	 */
	public Hmma024C9DTask(String name) {

		// スレッド名称を設定
		super(name);
	}

	/**
	 * データインポートタスク処理
	 *
	 * @return 本タスクではtrue（正常終了）のみ
	 * @throws 本タスクでは例外はすべて内部でキャッチします。
	 */
	public boolean executeTask() throws Exception {

		clog.info("[executeTask]販売済チャージチケットデータインポートタスクを開始します。---------------------------------------------");

		try {

			// 初期処理
			this.cancelFlg = this.initProc();

			if( false == this.cancelFlg ) {
				// チャージチケットデータインポート
				this.importSalesChargeTickets();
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
	 * データインポート
	 *
	 */
	@SuppressWarnings("unchecked")
	public void importSalesChargeTickets() throws IOException {

		final DynamicTaskDto dtDto =
			this.dtDao.selectById(this.dtaskId);
		// パラメータ取得
		final Integer companyCd = Integer.valueOf( dtDto.getDtParam1() );	// 会社コード
		final String encodeKbn = dtDto.getDtParam4();						// エンコード区分
		final String colRefStr = dtDto.getDtParam7();						// 項目との関連付け

		// データインポートファイルパス
		String hirePurchaseImpTmpFilePath =
			this.getUploadHirePurchaseImpTmpDir(companyCd, dtDto.getDtParam2()) +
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
		int allCnt = 0;		//データインポート予定件数（CSVファイル行数）
		int errcnt = 0;		//処理エラー件数
		CSVReader csvReader = new CSVReader( in );
		List<String[]> csvLines = null;

		try {
			csvLines = csvReader.readAll();

			// データインポートCSVファイルの行数を取得
			allCnt = csvLines == null ? 0 : csvLines.size();

			writeResultFile( "インポート予定件数 = " + String.valueOf( allCnt ) + "件" );

            clog.info("[initProc]販売済チャージチケットデータ登録開始[会社コード=" + companyCd + "]");

			int idx = 1;
			for( String[] line : csvLines ) {
				try {
					this.valiMessage = "";

	            	// 1レコードのカラム単位でリスト作成。
	            	List<String> receivableColumns = this.reOrderColumns(Arrays.asList( line ), colRefStr);

	            	// 登録処理
	            	insertSalesCourseTickets(receivableColumns, companyCd);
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
						this.salesTicketsImportDataTransitionDao.updateImportPercent(companyCd, idx * 100 / allCnt, HmConst.BATCH_SYSTEM_USERID, HmConst.GDS_TICKET_KBN_CHARGE_TICKET);
		        		writeResultFile("販売済チャージチケットデータインポート中 ： " + String.valueOf(idx) + "件完了（内" + String.valueOf(errcnt) + "件エラー）");
		        	}
					idx++;
	        	}
            }
			this.updLastImpFileName(companyCd);
            clog.info("[initProc]販売済チャージチケットデータ登録完了[会社コード=" + companyCd + "]");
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
	 * インポートデータテンポラリフォルダパスを取得
	 * @param companyCd
	 * @param loginUserId
	 * @param fileName
	 * @return アップロード先パス
	 * @throws IOException
	 */
	private String getUploadHirePurchaseImpTmpDir(final Integer companyCd, final String loginUserId) throws IOException {

		HmProp hmProp = new HmProp();
		// インポートデータファイルテンポラリフォルダ
		String salesImpTmpDir =
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
			File.separator +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			companyCd +
			File.separator +
			HmConst.USER_FOLDER_NAME +
			File.separator +
			loginUserId +
			File.separator +
			HmConst.IMPORT_SALES_CHARGE_TICKETS_DATA_TEMP_FOLDER_NAME;

		return salesImpTmpDir;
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

        //顧客コード
		if (!GrStr.isBlank(colNum[0])) {
			idx = new Integer(colNum[0]);
			bufList.add(GrStr.zenkakuToHankaku(hirePurchaseColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //商品コード
		if (!GrStr.isBlank(colNum[1])) {
			idx = new Integer(colNum[1]);
			bufList.add(GrStr.zenkakuToHankaku(hirePurchaseColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //店舗コード
		if (!GrStr.isBlank(colNum[2])) {
			idx = new Integer(colNum[2]);
			bufList.add(GrStr.zenkakuToHankaku(hirePurchaseColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //利用期限
		if (!GrStr.isBlank(colNum[3])) {
			idx = new Integer(colNum[3]);
			bufList.add(GrStr.zenkakuToHankaku(hirePurchaseColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //消化額
		if (!GrStr.isBlank(colNum[4])) {
			idx = new Integer(colNum[4]);
			bufList.add(GrStr.zenkakuToHankaku(hirePurchaseColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //未消化額
		if (!GrStr.isBlank(colNum[5])) {
			idx = new Integer(colNum[5]);
			bufList.add(GrStr.zenkakuToHankaku(hirePurchaseColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //担当コード
		if (!GrStr.isBlank(colNum[6])) {
			idx = new Integer(colNum[6]);
			bufList.add(GrStr.zenkakuToHankaku(hirePurchaseColumns.get(idx)));
		} else {
			bufList.add("");
		}

		return bufList;
	}

	/**
	 * 販売済チャージチケットデータ登録
	 * @param hirePurchaseColumns
	 * @param companyCd
	 */
	private void insertSalesCourseTickets(final List<String> hirePurchaseColumns, final Integer companyCd) {
		// validation
		SalesChargeTicketsDto salesChargeTicketsDto = this.validateData(companyCd, hirePurchaseColumns);
		try {
			// エラー
			if(true == salesChargeTicketsDto.isImportError()) {
				return;
			}

			// 販売済みチャージチケット番号を採番
			salesChargeTicketsDto.setSalesChargeTicketsNo(this.salesChargeTicketsDao.getSalesChargeTicketsNo());

			// インポートデータ登録
			this.salesChargeTicketsDao.insert(salesChargeTicketsDto);

			SalesChargeTicketsHistoryDto historyDto = createHistory(salesChargeTicketsDto);
			this.salesChargeTicketsHistoryDao.insert(historyDto);

		} catch(Exception e) {
			this.exceptionPrint(e);
			this.valiMessage += "{データ登録エラー}";
			this.exceptionFlg = true;
		}
	}


	/**
	 * インポートを行うチャージチケットに紐付く履歴情報を作成する
	 * @param ticket チャージチケット
	 * @return チャージチケット履歴情報
	 */
	private SalesChargeTicketsHistoryDto createHistory(SalesChargeTicketsDto ticket) {
		SalesChargeTicketsHistoryDto history = new SalesChargeTicketsHistoryDto();

		// 会社コード
		history.setCompanyCd(ticket.getCompanyCd());
		// 店舗コード
		history.setOfficeCd(ticket.getOfficeCd());
		// 端末ＩＤ
		history.setTermId(ticket.getTermId());

		// ↓レシート番号と売上明細番号については売上を登録していないため意味のない番号となるが、
		//   この２項目も販売済みチャージチケット履歴テーブルのＰＫに含まれているため、ＰＫ違反を回避する目的で採番を行う
		//   ここで新規採番を行わないと、チャージチケットを１件インポートした顧客に２件目以降のインポートが行えなくなる
		// レシート番号
		history.setSalesNo(this.salesDao.getNextvalSalesNoSeq());
		// 売上明細番号
		history.setSalesDetailsNo(this.salesDetailsDao.getNextvalSalesDetailsNoSeq());

		// 販売済チャージチケット店舗コード
		history.setSctOfficeCd(ticket.getOfficeCd());
		// 販売済チャージチケット端末ID
		history.setSctTermId(ticket.getTermId());
		// 販売済チャージチケット番号
		history.setSalesChargeTicketsNo(ticket.getSalesChargeTicketsNo());
		// 会員番号
		history.setKaiinNo(ticket.getKaiinNo());
		// 商品グループ
		history.setGoodsGroup(ticket.getGoodsGroup());
		// 商品ID
		history.setGoodsId(ticket.getGoodsId());
		// 商品名
		history.setGoodsName(ticket.getGoodsName());
		// チャージ年月日
		history.setChargeDate(ticket.getLastestChargeDate());
		// 購入金額
		history.setPurchasePrice(ticket.getTotalPurchasePrice());
		// 購入金額[現金]
		history.setPurchasePriceCash(ticket.getTotalPurchasePriceCash());
		// 購入金額[クレジット]
		history.setPurchasePriceCredit(ticket.getTotalPurchasePriceCredit());
		// 購入金額[金券]
		history.setPurchasePriceTicket(ticket.getTotalPurchasePriceTicket());
		// 購入金額[売掛金]
		history.setPurchasePriceReceivable(ticket.getTotalPurchasePriceReceivable());
		// 利用可能金額
		history.setAvailablePrice(ticket.getTotalAvailablePrice());

		// 登録ユーザ
		history.setRegUser(ticket.getRegUser());
		// 登録日付
		history.setRegDate(ticket.getRegDate());
		// 更新ユーザ
		history.setUpdUser(ticket.getUpdUser());
		// 更新日付
		history.setTimestamp(ticket.getTimestamp());

		//処理済フラグ
		history.setProcessedFlg(true);

		return history;
	}

	/**
	 * データチェック
	 * @param companyCd
	 * @param hirePurchaseColumns
	 *
	 */
	private SalesChargeTicketsDto validateData(final Integer companyCd, final List<String> hirePurchaseColumns) {

		SalesChargeTicketsDto salesChargeTicketsDto = new SalesChargeTicketsDto();

		final int allColumnCnt = 7;
		if(allColumnCnt < hirePurchaseColumns.size()) {
			salesChargeTicketsDto.setImportError(true);
			this.valiMessage += "{項目数超過}";
		}

		int idx = 1;

		try {
			for(String columnData : hirePurchaseColumns) {

				columnData = false == GrStr.isBlank(columnData) ? columnData : null;

				switch(idx) {

				// 1.顧客コード
				case 1:
					// 必須チェック
					if (null == columnData) {
						// エラー
						salesChargeTicketsDto.setImportError(true);
						this.valiMessage += "{顧客コード：必須項目}";
					} else {
						//半角数字
						if (!GrStr.isMatchRegularExpression(columnData, HmConst.PATTERN_HNKAKU_SUJI)) {
							salesChargeTicketsDto.setImportError(true);
							this.valiMessage += "{顧客コード：データ半角数字以外}";
						} else {
    						// 存在チェック(顧客コード)

							KokyakuDto kokyakuDto = this.kokyakuDao.selectSimpleById(companyCd, Integer.parseInt(columnData));
    						if(kokyakuDto == null) {
    							// エラー
    							salesChargeTicketsDto.setImportError(true);
    							this.valiMessage += "{顧客コード：未登録}";
    						} else {
    							salesChargeTicketsDto.setKaiinNo(kokyakuDto.getKyaKaiinNo());
                        		//顧客名
                        		salesChargeTicketsDto.setKyaName(kokyakuDto.getKyaName());
    						}
    						kokyakuDto = null;
						}
					}
					break;

				// 2.商品コード
				case 2:
					// 必須チェック
					if (null == columnData) {
						// エラー
						salesChargeTicketsDto.setImportError(true);
						this.valiMessage += "{商品コード：必須項目}";
					} else {

						//半角
						if (!GrStr.isMatchRegularExpression(columnData, HmConst.PATTERN_HANKAKU_EISUJI_KIGOU)) {
							salesChargeTicketsDto.setImportError(true);
							this.valiMessage += "{商品コード：データ半角以外}";
						} else {

    						// 存在チェック(商品ID)
    						List<GoodsDto> goodsDtoList = this.goodsDao.selectSimpleByGdsPublicGoodsCd(companyCd, columnData);
    						if (goodsDtoList.size() == 0) {
    							// エラー
    							salesChargeTicketsDto.setImportError(true);
    							this.valiMessage += "{商品コード：未登録}";
    						} else if (goodsDtoList.size() > 1) {
    							// エラー
    							salesChargeTicketsDto.setImportError(true);
    							this.valiMessage += "{商品コード：複数の該当商品有り}";
    						//チャージチケット以外
    						} else if (!HmConst.GDS_TICKET_KBN_CHARGE_TICKET.equals(goodsDtoList.get(0).getGdsTicketKbn())) {
    							// エラー
    							salesChargeTicketsDto.setImportError(true);
    							this.valiMessage += "{商品コード：チャージチケット以外の商品}";
    						} else {
    							salesChargeTicketsDto.setGoodsId(goodsDtoList.get(0).getGdsGoodsId());
    							// 商品名
    							salesChargeTicketsDto.setGoodsName(goodsDtoList.get(0).getGdsGoodsName());
    							// 商品グループ
    							salesChargeTicketsDto.setGoodsGroup(goodsDtoList.get(0).getGdsGoodsGroup());
    						}
						}
					}
					break;

				// 3.店舗コード
				case 3:
					// 必須チェック
					if (null == columnData) {
						// エラー
						salesChargeTicketsDto.setImportError(true);
						this.valiMessage += "{店舗コード：必須項目}";
					} else {

						//半角数字
						if (!GrStr.isMatchRegularExpression(columnData, HmConst.PATTERN_HNKAKU_SUJI)) {
							salesChargeTicketsDto.setImportError(true);
							this.valiMessage += "{店舗コード：データ半角数字以外}";
						} else {

        					// 存在チェック(店舗コード)
							OfficeDto officeDto = this.officeDao.selectSimpleById(companyCd, Integer.parseInt(columnData));
        					if(officeDto == null) {
        						// エラー
        						salesChargeTicketsDto.setImportError(true);
        						this.valiMessage += "{店舗コード：未登録}";
        					}
        					salesChargeTicketsDto.setCompanyCd(companyCd);
        					salesChargeTicketsDto.setOfficeCd(Integer.parseInt(columnData));
                    		officeDto = null;
						}
					}
					break;

				// 4.利用期限
				case 4:
					// 空欄なら無期限
					if (null == columnData) {
						salesChargeTicketsDto.setLimitDate(null);
					} else {

						//半角
						if (!GrStr.isMatchRegularExpression(columnData, HmConst.PATTERN_HANKAKU_EISUJI_KIGOU)) {
							salesChargeTicketsDto.setImportError(true);
							this.valiMessage += "{利用期限：データ半角以外}";
						} else {
        					// 日付フォーマット
        					if (!GrDate.isParseDate( columnData, "yyyy/MM/dd" )) {
        						// エラー
        						salesChargeTicketsDto.setImportError( true );
        						this.valiMessage += "{利用期限：書式エラー（年/月/日）}";
        					} else {
        						// 利用期限
        						salesChargeTicketsDto.setLimitDate(GrDate.strToTimestamp( columnData, "yyyy/MM/dd"  ));
        					}
						}
					}
					break;

				// 5.消化額
				case 5:
					// 空欄
					if (null == columnData) {
						salesChargeTicketsDto.setTotalUsedPrice(0);
					}
					// 半角数字
					else if(!GrStr.isMatchRegularExpression(columnData, HmConst.PATTERN_HNKAKU_SUJI)) {
						// エラー
						salesChargeTicketsDto.setImportError( true );
						this.valiMessage += "{消化額：データ半角数字以外}";
					} else {
						salesChargeTicketsDto.setTotalUsedPrice(Integer.parseInt(columnData));
					}
					break;

				// 6.未消化額
				case 6:
					// 空欄
					if (null == columnData) {
						salesChargeTicketsDto.setTotalAvailablePrice(0+salesChargeTicketsDto.getTotalUsedPrice());
					}
					// 半角数字
					else if(!GrStr.isMatchRegularExpression(columnData, HmConst.PATTERN_HNKAKU_SUJI)) {
						// エラー
						salesChargeTicketsDto.setImportError( true );
						this.valiMessage += "{未消化額：データ半角数字以外}";
					} else {
						salesChargeTicketsDto.setTotalAvailablePrice(Integer.parseInt(columnData)+salesChargeTicketsDto.getTotalUsedPrice());
					}
				break;
				// 7.担当コード
				case 7:
					// 存在チェック(販促ユーザ)
					HansokuUserDto hansokuUserDto =
						this.hansokuUserDao.selectById( companyCd, columnData );
					if( null == hansokuUserDto && null != columnData ) {
						// エラー
						salesChargeTicketsDto.setImportError(true);
						this.valiMessage += "{担当コード：データ不正}";
					} else if( null != hansokuUserDto && null != columnData ) {
						// 担当ID
						salesChargeTicketsDto.setTantouId(hansokuUserDto.getHaUserId());
						// 担当名
						salesChargeTicketsDto.setTantouName(hansokuUserDto.getHaUserName());
					} else {
						// 担当ID
						salesChargeTicketsDto.setTantouId(null);
						// 担当名
						salesChargeTicketsDto.setTantouName(null);
					}
					break;
				}
				idx++;
			}
		} catch(Exception e) {
			this.exceptionPrint(e);
			salesChargeTicketsDto.setImportError(true);
			this.valiMessage += "{データ登録エラー}";
			return salesChargeTicketsDto;
		}

		if (!salesChargeTicketsDto.isImportError()) {

    		//端末ID
    		salesChargeTicketsDto.setTermId("0");
    		//チケットID
    		salesChargeTicketsDto.setTicketsNoRemarks(null);
    		//最新チャージ年月日
    		salesChargeTicketsDto.setLastestChargeDate(GrDate.getSysTimestamp());
    		//購入金額累計
    		salesChargeTicketsDto.setTotalPurchasePrice(salesChargeTicketsDto.getTotalAvailablePrice());
    		//購入金額累計[現金]
    		salesChargeTicketsDto.setTotalPurchasePriceCash(salesChargeTicketsDto.getTotalAvailablePrice());
    		//購入金額累計[クレジット]
    		salesChargeTicketsDto.setTotalPurchasePriceCredit(0);
    		//購入金額累計[金券]
    		salesChargeTicketsDto.setTotalPurchasePriceTicket(0);
    		//購入金額累計[売掛金]
    		salesChargeTicketsDto.setTotalPurchasePriceReceivable(0);
    		//登録ユーザ
    		salesChargeTicketsDto.setRegUser(HmConst.BATCH_SYSTEM_USERID);
    		//登録日付
    		salesChargeTicketsDto.setRegDate(GrDate.getSysTimestamp());
    		//更新ユーザ
    		salesChargeTicketsDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
    		//更新日付
    		salesChargeTicketsDto.setTimestamp(GrDate.getSysTimestamp());

		}

		return salesChargeTicketsDto;
	}

	/**
	 * タスク初期処理 ※トランザクション
	 *
	 * @return true : 正常 false :
	 *         タスクキャンセル（配信データなしまたは削除フラグ=trueまたは配信ステータス論理エラーのため）
	 */
	private boolean initProc() throws IOException {

		writeResultFile("販売済チャージチケットデータインポート処理開始");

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

		// データ移行情報取得
		SalesTicketsImportDataTransitionDto salesTicketsImportDataTransitionDto = this.salesTicketsImportDataTransitionDao.selectById(companyCd, HmConst.GDS_TICKET_KBN_CHARGE_TICKET);

		// データインポートステータスの更新
		if(HmConst.IMPORT_STATUS_INPECTED.equals(salesTicketsImportDataTransitionDto.getTdtImportStatus())) {
			// [処理待ち] → [処理中]に更新
			this.salesTicketsImportDataTransitionDao.updateImportStatus( companyCd, HmConst.IMPORT_STATUS_IN, HmConst.BATCH_SYSTEM_USERID, HmConst.GDS_TICKET_KBN_CHARGE_TICKET);
		} else {
			// [処理待ち]でなければタスク終了（データ論理エラー）
			clog.error( "[initProc]販売済チャージチケットデータステータス不正[" + salesTicketsImportDataTransitionDto.getTdtImportStatus() + "]");
			return true;
		}

		// データインポート日時の更新
		this.salesTicketsImportDataTransitionDao.updateImportDatetime(companyCd, GrDate.getSysTimestamp(), HmConst.BATCH_SYSTEM_USERID, HmConst.GDS_TICKET_KBN_CHARGE_TICKET);

		// データインポートエラー件数を初期化
		this.salesTicketsImportDataTransitionDao.updateImportErrCnt(companyCd, 0, HmConst.BATCH_SYSTEM_USERID, HmConst.GDS_TICKET_KBN_CHARGE_TICKET);

		clog.info("[initProc]販売済チャージチケットデータインポートタスク初期処理完了[会社コード=" + companyCd + "]");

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
			this.salesTicketsImportDataTransitionDao.updateImportStatus(companyCd,	HmConst.IMPORT_STATUS_ERREND, HmConst.BATCH_SYSTEM_USERID, HmConst.GDS_TICKET_KBN_CHARGE_TICKET);
			writeResultFile("販売済チャージチケットデータインポート処理完了（予期しない例外）");
		} else if( true == this.cancelFlg ) {
			// [キャンセル]に更新
			this.salesTicketsImportDataTransitionDao.updateImportStatus(companyCd, HmConst.IMPORT_STATUS_CANCEL, HmConst.BATCH_SYSTEM_USERID, HmConst.GDS_TICKET_KBN_CHARGE_TICKET);
			writeResultFile("販売済チャージチケットデータインポート処理完了（キャンセル）");
		} else if( this.importErrFlg ) {
			this.salesTicketsImportDataTransitionDao.updateImportStatus(companyCd, HmConst.IMPORT_STATUS_ERREND, HmConst.BATCH_SYSTEM_USERID, HmConst.GDS_TICKET_KBN_CHARGE_TICKET);
			writeResultFile("販売済チャージチケットデータインポート処理完了（エラーあり）");
			clog.warn("[executeTask]販売済チャージチケットデータインポートタスクを終了します。（エラーあり）---------------------------");
		} else {
			// [処理完了]に更新
			this.salesTicketsImportDataTransitionDao.updateImportStatus( companyCd, HmConst.IMPORT_STATUS_END, HmConst.BATCH_SYSTEM_USERID, HmConst.GDS_TICKET_KBN_CHARGE_TICKET);
			writeResultFile("販売済チャージチケットデータインポート処理完了（正常）");
		}
		clog.info("[initProc]販売済チャージチケットデータインポートタスク終了処理完了[会社コード=" + companyCd + "]");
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
		this.salesTicketsImportDataTransitionDao.updateImportFile( companyCd, fileName, HmConst.BATCH_SYSTEM_USERID, HmConst.GDS_TICKET_KBN_CHARGE_TICKET);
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
			this.getImportResultFilePath(companyCd, HmConst.RESULT_TXT_PATH);

		if(null == this.resultWriter){
			if(!GrFile.isExistFile(retFilePath)){
				//ディレクトリ生成
				GrFile.makeDirectory(this.getImportResultFilePath(companyCd, null));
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

	/**
	 * インポート処理結果ファイルパスの取得
	 * @param companyCd
	 * @param fileName
	 * @throws IOException
	 */
	private String getImportResultFilePath(final Integer companyCd, final String fileName) throws IOException{

		HmProp hmProp = new HmProp();
		String ret =
			hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
			File.separator +
			HmConst.COMPANY_FOLDER_NAME +
			File.separator +
			companyCd +
			File.separator +
			HmConst.SALES_CHARGE_TICKETS_KANRI_FOLDER_NAME +
			File.separator +
			HmConst.IMPORT_DATA_FOLDER_NAME;
		if (StringUtil.isNotEmpty(fileName)) ret += File.separator + HmConst.RESULT_TXT_PATH;

		return ret;
	}
}