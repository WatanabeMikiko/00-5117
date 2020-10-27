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
import jp.co.groony.hm.dao.CourseTicketsDao;
import jp.co.groony.hm.dao.CourseTicketsDetailsDao;
import jp.co.groony.hm.dao.DynamicTaskDao;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.SalesCourseTicketsDao;
import jp.co.groony.hm.dao.SalesCourseTicketsDetailsDao;
import jp.co.groony.hm.dao.SalesTicketsImportDataTransitionDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.CourseTicketsDetailsDto;
import jp.co.groony.hm.dto.CourseTicketsDto;
import jp.co.groony.hm.dto.DynamicTaskDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDetailsDto;
import jp.co.groony.hm.dto.SalesCourseTicketsDto;
import jp.co.groony.hm.dto.SalesTicketsImportDataTransitionDto;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrNumeric;
import jp.co.groony.util.GrStr;

import org.apache.log4j.Logger;
import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.util.StringUtil;

import au.com.bytecode.opencsv.CSVReader;

/**
 * 販売済みコースチケットデータインポートタスク
 *
 * ※HmTaskを継承する。 ※タスククラスはスレッドです。スレッドセーフな設計にする必要があります。
 *
 * @author ikemoto
 */
public class Hmma024C4DTask extends HmDTask {

	/**
	 * 子クラス用のロガー
	 */
	private static Logger clog = Logger.getLogger(Hmma024C4DTask.class);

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
	 * コースチケットテーブルDAO
	 */
	public CourseTicketsDao courseTicketsDao;

	/**
	 * コースチケット明細TBL DAO
	 */
	public CourseTicketsDetailsDao courseTicketsDetailsDao;

	/**
	 * 販売済コースチケットTBL DAO
	 */
	public SalesCourseTicketsDao salesCourseTicketsDao;

	/**
	 * 販売済コースチケット明細TBL DAO
	 */
	public SalesCourseTicketsDetailsDao salesCourseTicketsDetailsDao;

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
	public Hmma024C4DTask(String name) {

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

		clog.info("[executeTask]販売済コースチケットデータインポートタスクを開始します。---------------------------------------------");

		try {

			// 初期処理
			this.cancelFlg = this.initProc();

			if( false == this.cancelFlg ) {
				// コースチケットデータインポート
				this.importSalesCourseTickets();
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
	public void importSalesCourseTickets() throws IOException {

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

            clog.info("[initProc]販売済コースチケットデータ登録開始[会社コード=" + companyCd + "]");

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
						this.salesTicketsImportDataTransitionDao.updateImportPercent(companyCd, idx * 100 / allCnt, HmConst.BATCH_SYSTEM_USERID, HmConst.GDS_TICKET_KBN_COURSE_TICKET);
		        		writeResultFile("販売済コースチケットデータインポート中 ： " + String.valueOf(idx) + "件完了（内" + String.valueOf(errcnt) + "件エラー）");
		        	}
					idx++;
	        	}
            }
			this.updLastImpFileName(companyCd);
            clog.info("[initProc]販売済コースチケットデータ登録完了[会社コード=" + companyCd + "]");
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
			HmConst.IMPORT_SALES_COURSE_TICKETS_DATA_TEMP_FOLDER_NAME;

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
        //契約日
		if (!GrStr.isBlank(colNum[3])) {
			idx = new Integer(colNum[3]);
			bufList.add(GrStr.zenkakuToHankaku(hirePurchaseColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //利用期限
		if (!GrStr.isBlank(colNum[4])) {
			idx = new Integer(colNum[4]);
			bufList.add(GrStr.zenkakuToHankaku(hirePurchaseColumns.get(idx)));
		} else {
			bufList.add("");
		}
        //消化済回数
		if (!GrStr.isBlank(colNum[5])) {
			idx = new Integer(colNum[5]);
			bufList.add(GrStr.zenkakuToHankaku(hirePurchaseColumns.get(idx)));
		} else {
			bufList.add("");
		}
		//総回数
		if (!GrStr.isBlank(colNum[6])) {
			idx = new Integer(colNum[6]);
			bufList.add(GrStr.zenkakuToHankaku(hirePurchaseColumns.get(idx)));
		} else {
			bufList.add("");
		}
		//合計金額
		if (!GrStr.isBlank(colNum[7])) {
			idx = new Integer(colNum[7]);
			bufList.add(GrStr.zenkakuToHankaku(hirePurchaseColumns.get(idx)));
		} else {
			bufList.add("");
		}
		//時間/1回(分)
		if (!GrStr.isBlank(colNum[8])) {
			idx = new Integer(colNum[8]);
			bufList.add(GrStr.zenkakuToHankaku(hirePurchaseColumns.get(idx)));
		} else {
			bufList.add("");
		}
		//担当コード
		if (!GrStr.isBlank(colNum[9])) {
			idx = new Integer(colNum[9]);
			bufList.add(GrStr.zenkakuToHankaku(hirePurchaseColumns.get(idx)));
		} else {
			bufList.add("");
		}

		return bufList;
	}

	/**
	 * 販売済コースチケットデータ登録
	 * @param hirePurchaseColumns
	 * @param companyCd
	 */
	private void insertSalesCourseTickets(final List<String> hirePurchaseColumns, final Integer companyCd) {
		// validation
		SalesCourseTicketsDto salesCourseTicketsDto = this.validateData(companyCd, hirePurchaseColumns);
		try {
			// エラー
			if(true == salesCourseTicketsDto.isImportError()) {
				return;
			}
			// インポートデータ登録
			this.salesCourseTicketsDao.insert(salesCourseTicketsDto);
    		//販売済コースチケット番号
    		salesCourseTicketsDto.setSalesCourseTicketsNo(salesCourseTicketsDao.getCurrvalSalesCourseTicketsNoSeq());

			// 明細データ登録
    		if(salesCourseTicketsDto.isFlexibleTicketFlag()) {
    			// フレキシブルチケット
    			this.insertSalesCourseFlexibleTicketsDetailsData(salesCourseTicketsDto);
    		} else {
    			this.insertSalesCourseTicketsDetailsData(salesCourseTicketsDto);
    		}
		} catch(Exception e) {
			this.exceptionPrint(e);
			this.valiMessage += "{データ登録エラー}";
			this.exceptionFlg = true;
		}
	}

	/**
	 * データチェック
	 * @param companyCd
	 * @param hirePurchaseColumns
	 *
	 */
	private SalesCourseTicketsDto validateData(final Integer companyCd, final List<String> hirePurchaseColumns) {

		SalesCourseTicketsDto salesCourseTicketsDto = new SalesCourseTicketsDto();

		final int allColumnCnt = 10;
		if(allColumnCnt < hirePurchaseColumns.size()) {
			salesCourseTicketsDto.setImportError(true);
			this.valiMessage += "{項目数超過}";
		}

		int idx = 1;

		// フレキシブルコースチケット総回数制限を取得する
		HanyouMastDto flexibleTicketUsedLimitDto =
			this.hanyouMastDao.selectById( HmConst.HCD_FLEXIBLE_COURSE_TICKET_SETTING, "0" );
		Integer useLimit = 200;
		if(null != flexibleTicketUsedLimitDto) {
			useLimit = Integer.parseInt(flexibleTicketUsedLimitDto.getItemName());
		}

		try {
			for(String columnData : hirePurchaseColumns) {

				columnData = false == GrStr.isBlank(columnData) ? columnData : null;

				switch(idx) {

				// 1.顧客コード
				case 1:
					// 必須チェック
					if (null == columnData) {
						// エラー
						salesCourseTicketsDto.setImportError(true);
						this.valiMessage += "{顧客コード：必須項目}";
					} else {
						//半角数字
						if (!GrStr.isMatchRegularExpression(columnData, HmConst.PATTERN_HNKAKU_SUJI)) {
							salesCourseTicketsDto.setImportError(true);
							this.valiMessage += "{顧客コード：データ半角数字以外}";
						} else {
    						// 存在チェック(顧客コード)

							KokyakuDto kokyakuDto = this.kokyakuDao.selectSimpleById(companyCd, Integer.parseInt(columnData));
    						if(kokyakuDto == null) {
    							// エラー
    							salesCourseTicketsDto.setImportError(true);
    							this.valiMessage += "{顧客コード：未登録}";
    						} else {
    							salesCourseTicketsDto.setKaiinNo(kokyakuDto.getKyaKaiinNo());
                        		//顧客名
                        		salesCourseTicketsDto.setKyaName(kokyakuDto.getKyaName());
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
						salesCourseTicketsDto.setImportError(true);
						this.valiMessage += "{商品コード：必須項目}";
					} else {

						//半角
						if (!GrStr.isMatchRegularExpression(columnData, HmConst.PATTERN_HANKAKU_EISUJI_KIGOU)) {
							salesCourseTicketsDto.setImportError(true);
							this.valiMessage += "{商品コード：データ半角以外}";
						} else {

    						// 存在チェック(商品ID)
    						List<GoodsDto> goodsDtoList = this.goodsDao.selectSimpleByGdsPublicGoodsCd(companyCd, columnData);
    						if (goodsDtoList.size() == 0) {
    							// エラー
    							salesCourseTicketsDto.setImportError(true);
    							this.valiMessage += "{商品コード：未登録}";
    						} else if (goodsDtoList.size() > 1) {
    							// エラー
    							salesCourseTicketsDto.setImportError(true);
    							this.valiMessage += "{商品コード：複数の該当商品有り}";
    						//コースチケット以外
    						} else if (!HmConst.GDS_TICKET_KBN_COURSE_TICKET.equals(goodsDtoList.get(0).getGdsTicketKbn())) {
    							// エラー
    							salesCourseTicketsDto.setImportError(true);
    							this.valiMessage += "{商品コード：コースチケット以外の商品}";
    						} else {
    							salesCourseTicketsDto.setGoodsId(goodsDtoList.get(0).getGdsGoodsId());
    							// 商品名
    							salesCourseTicketsDto.setGoodsName(goodsDtoList.get(0).getGdsGoodsName());
    							// 商品グループ
    							salesCourseTicketsDto.setGoodsGroup(goodsDtoList.get(0).getGdsGoodsGroup());

    							// コースチケットがあるかないかでフレキシブルチケットか判断する
    							CourseTicketsDto courseTicket = courseTicketsDao.selectById(companyCd, salesCourseTicketsDto.getGoodsId());
    							if(null == courseTicket) salesCourseTicketsDto.setFlexibleTicketFlag(true);
    						}
						}
					}
					break;

				// 3.店舗コード
				case 3:
					// 必須チェック
					if (null == columnData) {
						// エラー
						salesCourseTicketsDto.setImportError(true);
						this.valiMessage += "{店舗コード：必須項目}";
					} else {

						//半角数字
						if (!GrStr.isMatchRegularExpression(columnData, HmConst.PATTERN_HNKAKU_SUJI)) {
							salesCourseTicketsDto.setImportError(true);
							this.valiMessage += "{店舗コード：データ半角数字以外}";
						} else {

        					// 存在チェック(店舗コード)

							OfficeDto officeDto = this.officeDao.selectSimpleById(companyCd, Integer.parseInt(columnData));
        					if(officeDto == null) {
        						// エラー
        						salesCourseTicketsDto.setImportError(true);
        						this.valiMessage += "{店舗コード：未登録}";
        					}
        					salesCourseTicketsDto.setCompanyCd(companyCd);
        					salesCourseTicketsDto.setOfficeCd(Integer.parseInt(columnData));

                    		//販売した店舗コード
                    		salesCourseTicketsDto.setSalesOfficeCd(Integer.parseInt(columnData));

                    		officeDto = null;
						}
					}
					break;

				// 4.契約日（登録日付を契約日とする）
				case 4:
					// 空欄ならインポート当日
					if (null == columnData) {
						salesCourseTicketsDto.setRegDate(GrDate.getSysTimestamp());
					} else {

						//半角
						if (!GrStr.isMatchRegularExpression(columnData, HmConst.PATTERN_HANKAKU_EISUJI_KIGOU)) {
							salesCourseTicketsDto.setImportError(true);
							this.valiMessage += "{契約日：データ半角以外}";
						} else {
        					// 日付フォーマット
        					if (!GrDate.isParseDate( columnData, "yyyy/MM/dd" )) {
        						// エラー
        						salesCourseTicketsDto.setImportError( true );
        						this.valiMessage += "{契約日：書式エラー（年/月/日）}";
        					} else {
        						// 契約日
        						salesCourseTicketsDto.setRegDate(GrDate.strToTimestamp( columnData, "yyyy/MM/dd"  ));
        					}
						}
					}
					break;

				// 5.利用期限
				case 5:
					// 空欄なら無期限
					if (null == columnData) {
						salesCourseTicketsDto.setLimitDate(null);
					} else {

						//半角
						if (!GrStr.isMatchRegularExpression(columnData, HmConst.PATTERN_HANKAKU_EISUJI_KIGOU)) {
							salesCourseTicketsDto.setImportError(true);
							this.valiMessage += "{利用期限：データ半角以外}";
						} else {
        					// 日付フォーマット
        					if (!GrDate.isParseDate( columnData, "yyyy/MM/dd" )) {
        						// エラー
        						salesCourseTicketsDto.setImportError( true );
        						this.valiMessage += "{利用期限：書式エラー（年/月/日）}";
        					} else {
        						// 利用期限
        						salesCourseTicketsDto.setLimitDate(GrDate.strToTimestamp( columnData, "yyyy/MM/dd"  ));
        					}
						}
					}
					break;

				// 6.消化済回数
				case 6:
					// 空欄
					if (null == columnData) {
						salesCourseTicketsDto.setUsedCnt(0);
					}
					// 半角数字
					else if(!GrStr.isMatchRegularExpression(columnData, HmConst.PATTERN_HNKAKU_SUJI)) {
						// エラー
						salesCourseTicketsDto.setImportError( true );
						this.valiMessage += "{消化済回数：データ半角数字以外}";
					} else {
						salesCourseTicketsDto.setUsedCnt(Integer.parseInt(columnData));
					}
					break;

				// 7.総回数
				case 7:
					// 商品コードから商品IDが取れなかったときは以降のチェックを無視
					if(null == salesCourseTicketsDto.getGoodsId()) break;
					// フレキシブルチケットでない場合は以降のチェックは無視
					if(!salesCourseTicketsDto.isFlexibleTicketFlag()) break;
					if (null == columnData) {
						// エラー
						salesCourseTicketsDto.setImportError(true);
						this.valiMessage += "{総回数：必須項目}";
						break;
					} else {
						if (!GrStr.isMatchRegularExpression(columnData, HmConst.PATTERN_HNKAKU_SUJI)) {
							salesCourseTicketsDto.setImportError(true);
							this.valiMessage += "{総回数：データ半角数字以外}";
							break;
						}
						// 0以下
						if(0 >= Integer.parseInt(columnData)) {
							salesCourseTicketsDto.setImportError(true);
							this.valiMessage += "{総回数：0回以下}";
							break;
						}

						// 総回数200以上
						if(useLimit < Integer.parseInt(columnData)) {
							salesCourseTicketsDto.setImportError(true);
							this.valiMessage += "{総回数：" + useLimit + "回以上}";
							break;
						}
					}
					salesCourseTicketsDto.setTotalRound(Integer.parseInt(columnData));
					break;

				// 8.合計金額
				case 8:
					// 商品コードから商品IDが取れなかったときは以降のチェックを無視
					if(null == salesCourseTicketsDto.getGoodsId()) break;
					// フレキシブルチケットでない場合は以降のチェックは無視
					if(!salesCourseTicketsDto.isFlexibleTicketFlag()) break;
					if (null == columnData) {
						// エラー
						salesCourseTicketsDto.setImportError(true);
						this.valiMessage += "{合計金額：必須項目}";
						break;
					} else {
						if (!GrStr.isMatchRegularExpression(columnData, HmConst.PATTERN_HNKAKU_SUJI)) {
							salesCourseTicketsDto.setImportError(true);
							this.valiMessage += "{合計金額：データ半角数字以外}";
							break;
						}
					}
					salesCourseTicketsDto.setTotalAvailablePrice(Integer.parseInt(columnData));

					break;

				// 9.時間/1回(分)
				case 9:
					// 商品コードから商品IDが取れなかったときは以降のチェックを無視
					if(null == salesCourseTicketsDto.getGoodsId()) break;
					// フレキシブルチケットでない場合は以降のチェックは無視
					if(!salesCourseTicketsDto.isFlexibleTicketFlag()) break;
					if (null == columnData) {
						// エラー
						salesCourseTicketsDto.setImportError(true);
						this.valiMessage += "{時間/1回(分)：必須項目}";
						break;
					} else {
						if (!GrStr.isMatchRegularExpression(columnData, HmConst.PATTERN_HNKAKU_SUJI)) {
							salesCourseTicketsDto.setImportError(true);
							this.valiMessage += "{時間/1回(分)：データ半角数字以外}";
							break;
						}
					}
					salesCourseTicketsDto.setFlexibleTime(Integer.parseInt(columnData));

					salesCourseTicketsDto.setTotalWorkingMins(
							GrDate.minuteToTimestamp(salesCourseTicketsDto.getFlexibleTime() * salesCourseTicketsDto.getTotalRound()));
					break;
				// 10.担当コード
				case 10:
					// 存在チェック(販促ユーザ)
					HansokuUserDto hansokuUserDto =
						this.hansokuUserDao.selectById( companyCd, columnData );
					if( null == hansokuUserDto && null != columnData ) {
						// エラー
						salesCourseTicketsDto.setImportError(true);
						this.valiMessage += "{担当コード：データ不正}";
					} else if( null != hansokuUserDto && null != columnData ) {
						// 担当ID
						salesCourseTicketsDto.setTantouId(hansokuUserDto.getHaUserId());
						// 担当名
						salesCourseTicketsDto.setTantouName(hansokuUserDto.getHaUserName());
					} else {
						// 担当ID
						salesCourseTicketsDto.setTantouId(null);
						// 担当名
						salesCourseTicketsDto.setTantouName(null);
					}
					break;
				}

				idx++;
			}
		} catch(Exception e) {
			this.exceptionPrint(e);
			salesCourseTicketsDto.setImportError(true);
			this.valiMessage += "{データ登録エラー}";
			return salesCourseTicketsDto;
		}

		if (!salesCourseTicketsDto.isImportError()) {

			if(salesCourseTicketsDto.isFlexibleTicketFlag()) {
				// フレキシブルコースチケット

	    		//売上金額
	    		salesCourseTicketsDto.setSaleProceeds(salesCourseTicketsDto.getTotalAvailablePrice());
	    		//売上金額[現金]
	    		salesCourseTicketsDto.setSaleProceedsCash(salesCourseTicketsDto.getTotalAvailablePrice());
			} else {
				//コースチケット
	    		CourseTicketsDto courseTicketsDto = courseTicketsDao.selectById(salesCourseTicketsDto.getCompanyCd(), salesCourseTicketsDto.getGoodsId());
	    		if (courseTicketsDto == null) {
	    			salesCourseTicketsDto.setImportError(true);
	    			this.valiMessage += "{コースチケット未登録}";
	    			return salesCourseTicketsDto;
	    		}
	    		//販売時合計回数
	    		salesCourseTicketsDto.setTotalRound(courseTicketsDto.getTotalRound());
	    		//販売時合計施術時間
	    		salesCourseTicketsDto.setTotalWorkingMins(courseTicketsDto.getTotalWorkingMins());
	    		//販売時合計利用金額
	    		salesCourseTicketsDto.setTotalAvailablePrice(courseTicketsDto.getTotalAvailablePrice());
	    		//売上金額
	    		salesCourseTicketsDto.setSaleProceeds(courseTicketsDto.getTotalAvailablePrice());
	    		//売上金額[現金]
	    		salesCourseTicketsDto.setSaleProceedsCash(courseTicketsDto.getTotalAvailablePrice());

	    		courseTicketsDto = null;
			}

			//端末ID
    		salesCourseTicketsDto.setTermId("0");
    		//チケットID
    		salesCourseTicketsDto.setTicketsNoRemarks(null);
    		//レシート番号
    		salesCourseTicketsDto.setSalesNo(0);
    		//売上明細NO
    		salesCourseTicketsDto.setSalesDetailsNo(0);
			//売上金額[クレジット]
    		salesCourseTicketsDto.setSaleProceedsCredit(0);
    		//売上金額[金券]
    		salesCourseTicketsDto.setSaleProceedsTicket(0);
    		//売上金額[売掛金]
    		salesCourseTicketsDto.setSaleProceedsReceivable(0);
			//登録ユーザ
    		salesCourseTicketsDto.setRegUser(HmConst.BATCH_SYSTEM_USERID);
    		//更新ユーザ
    		salesCourseTicketsDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
    		//更新日付
    		salesCourseTicketsDto.setTimestamp(salesCourseTicketsDto.getRegDate());
    		 //販売した端末ID
    		salesCourseTicketsDto.setSalesTermId("0");
            //実日
            salesCourseTicketsDto.setActualDate(GrDate.getSysTimestamp());

		}

		return salesCourseTicketsDto;
	}

	/**
	 * 明細データ設定
	 * @param companyCd
	 * @param hirePurchaseColumns
	 *
	 */
	private void insertSalesCourseTicketsDetailsData(final SalesCourseTicketsDto salesCourseTicketsDto) {

		//コースチケット明細
		List<CourseTicketsDetailsDto> courseTicketsDetailsDtoList = this.courseTicketsDetailsDao.selectByGoodsId(salesCourseTicketsDto.getCompanyCd(), salesCourseTicketsDto.getGoodsId());

		SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto = null;
    	for (CourseTicketsDetailsDto courseTicketsDetailsDto : courseTicketsDetailsDtoList) {

			salesCourseTicketsDetailsDto = new SalesCourseTicketsDetailsDto();

			//会社コード
			salesCourseTicketsDetailsDto.setCompanyCd(courseTicketsDetailsDto.getCompanyCd());
			//回数
			salesCourseTicketsDetailsDto.setSalesRoundNo(courseTicketsDetailsDto.getRoundNo());
			//商品ID
			salesCourseTicketsDetailsDto.setGoodsId(courseTicketsDetailsDto.getGoodsId());
			//販売時施術名称
			salesCourseTicketsDetailsDto.setCtdName(courseTicketsDetailsDto.getCtdName());
			//販売時施術時間
			salesCourseTicketsDetailsDto.setWorkingMins(courseTicketsDetailsDto.getWorkingMins());
			//販売時利用金額
			salesCourseTicketsDetailsDto.setAvailablePrice(courseTicketsDetailsDto.getAvailablePrice());
			//店舗コード
			salesCourseTicketsDetailsDto.setOfficeCd(salesCourseTicketsDto.getOfficeCd());
			//端末ID
			salesCourseTicketsDetailsDto.setTermId(salesCourseTicketsDto.getTermId());
			//販売チケット番号
            salesCourseTicketsDetailsDto.setSalesCourseTicketsNo(salesCourseTicketsDto.getSalesCourseTicketsNo());
            //売上金額
            salesCourseTicketsDetailsDto.setSaleProceeds(salesCourseTicketsDetailsDto.getAvailablePrice());
            //売上金額[現金]
            salesCourseTicketsDetailsDto.setSaleProceedsCash(salesCourseTicketsDetailsDto.getAvailablePrice());
            //売上金額[クレジット]
            salesCourseTicketsDetailsDto.setSaleProceedsCredit(0);
            //売上金額[金券]
            salesCourseTicketsDetailsDto.setSaleProceedsTicket(0);
            //売上金額[売掛金]
            salesCourseTicketsDetailsDto.setSaleProceedsReceivable(0);
            //登録ユーザ
            salesCourseTicketsDetailsDto.setRegUser(HmConst.BATCH_SYSTEM_USERID);
            //登録日付
            salesCourseTicketsDetailsDto.setRegDate(salesCourseTicketsDto.getRegDate());
            //更新ユーザ
            salesCourseTicketsDetailsDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
            //更新日付
            salesCourseTicketsDetailsDto.setTimestamp(salesCourseTicketsDto.getRegDate());

			//利用済み
			if (salesCourseTicketsDetailsDto.getSalesRoundNo() <= salesCourseTicketsDto.getUsedCnt()) {
				//利用済み区分
				salesCourseTicketsDetailsDto.setUsedKbn(HmConst.USED_KBN_USED);
				//利用日
				salesCourseTicketsDetailsDto.setUsedDate(GrDate.getSysTimestamp());
				//利用した店舗コード
				salesCourseTicketsDetailsDto.setUsedOfficeCd(null);
				//利用した端末ID
				salesCourseTicketsDetailsDto.setUsedTermId(null);
				//利用したレシート番号
				salesCourseTicketsDetailsDto.setUsedSalesNo(0);
				//利用した会員ID
				salesCourseTicketsDetailsDto.setUsedKaiinNo(salesCourseTicketsDto.getKaiinNo());
				//実日
				salesCourseTicketsDetailsDto.setActualDate(GrDate.getSysTimestamp());
			//未利用
			} else {
				//利用済み区分
				salesCourseTicketsDetailsDto.setUsedKbn(HmConst.USED_KBN_UNUSED);
				//利用日
				salesCourseTicketsDetailsDto.setUsedDate(null);
				//利用した店舗コード
				salesCourseTicketsDetailsDto.setUsedOfficeCd(null);
				//利用した端末ID
				salesCourseTicketsDetailsDto.setUsedTermId(null);
				//利用したレシート番号
				salesCourseTicketsDetailsDto.setUsedSalesNo(null);
				//利用した会員ID
				salesCourseTicketsDetailsDto.setUsedKaiinNo(null);
				//実日
				salesCourseTicketsDetailsDto.setActualDate(null);
			}

			salesCourseTicketsDetailsDao.insert(salesCourseTicketsDetailsDto);
			salesCourseTicketsDetailsDto = null;

    	}

    	courseTicketsDetailsDtoList = null;

	}

	/**
	 * 明細データ設定(フレキシブルチケット）
	 * @param companyCd
	 * @param hirePurchaseColumns
	 *
	 */
	private void insertSalesCourseFlexibleTicketsDetailsData(final SalesCourseTicketsDto salesCourseTicketsDto) {

		// 個別の利用金額を算出する

		List<Integer> lstAvailablePrice = new ArrayList<Integer>();
        Integer sumPrice = 0;
        Integer ticketPrice = GrNumeric.roundDown(
        		salesCourseTicketsDto.getTotalAvailablePrice().doubleValue()
        		/ salesCourseTicketsDto.getTotalRound().doubleValue());
        for(int i = 0; i < salesCourseTicketsDto.getTotalRound(); i++) {
        	lstAvailablePrice.add(ticketPrice);
        	sumPrice += ticketPrice;
        }
        // 按分する
        int diff = salesCourseTicketsDto.getTotalAvailablePrice() - sumPrice;
        if(lstAvailablePrice.size() > 0 ) lstAvailablePrice.set(0, lstAvailablePrice.get(0) + diff);

		SalesCourseTicketsDetailsDto salesCourseTicketsDetailsDto = null;
    	for (int i = 0; i < salesCourseTicketsDto.getTotalRound(); i++) {

			salesCourseTicketsDetailsDto = new SalesCourseTicketsDetailsDto();

			//会社コード
			salesCourseTicketsDetailsDto.setCompanyCd(salesCourseTicketsDto.getCompanyCd());
			//回数
			salesCourseTicketsDetailsDto.setSalesRoundNo(i + 1);
			//商品ID
			salesCourseTicketsDetailsDto.setGoodsId(salesCourseTicketsDto.getGoodsId());
			//販売時施術名称
			salesCourseTicketsDetailsDto.setCtdName(salesCourseTicketsDto.getGoodsName() + String.valueOf(i + 1) + "回目");
			//販売時施術時間
			salesCourseTicketsDetailsDto.setWorkingMins(GrDate.minuteToTimestamp(salesCourseTicketsDto.getFlexibleTime()));
			//販売時利用金額
			salesCourseTicketsDetailsDto.setAvailablePrice(lstAvailablePrice.get(i));
			//店舗コード
			salesCourseTicketsDetailsDto.setOfficeCd(salesCourseTicketsDto.getOfficeCd());
			//端末ID
			salesCourseTicketsDetailsDto.setTermId(salesCourseTicketsDto.getTermId());
			//販売チケット番号
            salesCourseTicketsDetailsDto.setSalesCourseTicketsNo(salesCourseTicketsDto.getSalesCourseTicketsNo());
            //売上金額
            salesCourseTicketsDetailsDto.setSaleProceeds(salesCourseTicketsDetailsDto.getAvailablePrice());
            //売上金額[現金]
            salesCourseTicketsDetailsDto.setSaleProceedsCash(salesCourseTicketsDetailsDto.getAvailablePrice());
            //売上金額[クレジット]
            salesCourseTicketsDetailsDto.setSaleProceedsCredit(0);
            //売上金額[金券]
            salesCourseTicketsDetailsDto.setSaleProceedsTicket(0);
            //売上金額[売掛金]
            salesCourseTicketsDetailsDto.setSaleProceedsReceivable(0);
            //登録ユーザ
            salesCourseTicketsDetailsDto.setRegUser(HmConst.BATCH_SYSTEM_USERID);
            //登録日付
            salesCourseTicketsDetailsDto.setRegDate(salesCourseTicketsDto.getRegDate());
            //更新ユーザ
            salesCourseTicketsDetailsDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
            //更新日付
            salesCourseTicketsDetailsDto.setTimestamp(salesCourseTicketsDto.getRegDate());

			//利用済み
			if (salesCourseTicketsDetailsDto.getSalesRoundNo() <= salesCourseTicketsDto.getUsedCnt()) {
				//利用済み区分
				salesCourseTicketsDetailsDto.setUsedKbn(HmConst.USED_KBN_USED);
				//利用日
				salesCourseTicketsDetailsDto.setUsedDate(GrDate.getSysTimestamp());
				//利用した店舗コード
				salesCourseTicketsDetailsDto.setUsedOfficeCd(null);
				//利用した端末ID
				salesCourseTicketsDetailsDto.setUsedTermId(null);
				//利用したレシート番号
				salesCourseTicketsDetailsDto.setUsedSalesNo(0);
				//利用した会員ID
				salesCourseTicketsDetailsDto.setUsedKaiinNo(salesCourseTicketsDto.getKaiinNo());
				//実日
				salesCourseTicketsDetailsDto.setActualDate(GrDate.getSysTimestamp());
			//未利用
			} else {
				//利用済み区分
				salesCourseTicketsDetailsDto.setUsedKbn(HmConst.USED_KBN_UNUSED);
				//利用日
				salesCourseTicketsDetailsDto.setUsedDate(null);
				//利用した店舗コード
				salesCourseTicketsDetailsDto.setUsedOfficeCd(null);
				//利用した端末ID
				salesCourseTicketsDetailsDto.setUsedTermId(null);
				//利用したレシート番号
				salesCourseTicketsDetailsDto.setUsedSalesNo(null);
				//利用した会員ID
				salesCourseTicketsDetailsDto.setUsedKaiinNo(null);
				//実日
				salesCourseTicketsDetailsDto.setActualDate(null);
			}

			salesCourseTicketsDetailsDao.insert(salesCourseTicketsDetailsDto);
			salesCourseTicketsDetailsDto = null;
    	}
	}

	/**
	 * タスク初期処理 ※トランザクション
	 *
	 * @return true : 正常 false :
	 *         タスクキャンセル（配信データなしまたは削除フラグ=trueまたは配信ステータス論理エラーのため）
	 */
	private boolean initProc() throws IOException {

		writeResultFile("販売済コースチケットデータインポート処理開始");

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
		SalesTicketsImportDataTransitionDto salesTicketsImportDataTransitionDto = this.salesTicketsImportDataTransitionDao.selectById(companyCd, HmConst.GDS_TICKET_KBN_COURSE_TICKET);

		// データインポートステータスの更新
		if(HmConst.IMPORT_STATUS_INPECTED.equals(salesTicketsImportDataTransitionDto.getTdtImportStatus())) {
			// [処理待ち] → [処理中]に更新
			this.salesTicketsImportDataTransitionDao.updateImportStatus( companyCd, HmConst.IMPORT_STATUS_IN, HmConst.BATCH_SYSTEM_USERID, HmConst.GDS_TICKET_KBN_COURSE_TICKET);
		} else {
			// [処理待ち]でなければタスク終了（データ論理エラー）
			clog.error( "[initProc]販売済コースチケットデータステータス不正[" + salesTicketsImportDataTransitionDto.getTdtImportStatus() + "]");
			return true;
		}

		// データインポート日時の更新
		this.salesTicketsImportDataTransitionDao.updateImportDatetime(companyCd, GrDate.getSysTimestamp(), HmConst.BATCH_SYSTEM_USERID, HmConst.GDS_TICKET_KBN_COURSE_TICKET);

		// データインポートエラー件数を初期化
		this.salesTicketsImportDataTransitionDao.updateImportErrCnt(companyCd, 0, HmConst.BATCH_SYSTEM_USERID, HmConst.GDS_TICKET_KBN_COURSE_TICKET);

		clog.info("[initProc]販売済コースチケットデータインポートタスク初期処理完了[会社コード=" + companyCd + "]");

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
			this.salesTicketsImportDataTransitionDao.updateImportStatus(companyCd,	HmConst.IMPORT_STATUS_ERREND, HmConst.BATCH_SYSTEM_USERID, HmConst.GDS_TICKET_KBN_COURSE_TICKET);
			writeResultFile("販売済コースチケットデータインポート処理完了（予期しない例外）");
		} else if( true == this.cancelFlg ) {
			// [キャンセル]に更新
			this.salesTicketsImportDataTransitionDao.updateImportStatus(companyCd, HmConst.IMPORT_STATUS_CANCEL, HmConst.BATCH_SYSTEM_USERID, HmConst.GDS_TICKET_KBN_COURSE_TICKET);
			writeResultFile("販売済コースチケットデータインポート処理完了（キャンセル）");
		} else if( this.importErrFlg ) {
			this.salesTicketsImportDataTransitionDao.updateImportStatus(companyCd, HmConst.IMPORT_STATUS_ERREND, HmConst.BATCH_SYSTEM_USERID, HmConst.GDS_TICKET_KBN_COURSE_TICKET);
			writeResultFile("販売済コースチケットデータインポート処理完了（エラーあり）");
			clog.warn("[executeTask]販売済コースチケットデータインポートタスクを終了します。（エラーあり）---------------------------");
		} else {
			// [処理完了]に更新
			this.salesTicketsImportDataTransitionDao.updateImportStatus( companyCd, HmConst.IMPORT_STATUS_END, HmConst.BATCH_SYSTEM_USERID, HmConst.GDS_TICKET_KBN_COURSE_TICKET );
			writeResultFile("販売済コースチケットデータインポート処理完了（正常）");
		}
		clog.info("[initProc]販売済コースチケットデータインポートタスク終了処理完了[会社コード=" + companyCd + "]");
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
		this.salesTicketsImportDataTransitionDao.updateImportFile( companyCd, fileName, HmConst.BATCH_SYSTEM_USERID, HmConst.GDS_TICKET_KBN_COURSE_TICKET );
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
			HmConst.SALES_COURSE_TICKETS_KANRI_FOLDER_NAME +
			File.separator +
			HmConst.IMPORT_DATA_FOLDER_NAME;
		if (StringUtil.isNotEmpty(fileName)) ret += File.separator + HmConst.RESULT_TXT_PATH;

		return ret;
	}
}