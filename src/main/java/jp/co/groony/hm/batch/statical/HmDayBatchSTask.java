package jp.co.groony.hm.batch.statical;


import java.io.File;
import java.io.IOException;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;

import org.apache.log4j.Logger;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.dao.AutoMarketingDao;
import jp.co.groony.hm.dao.BarCodeRelationDao;
import jp.co.groony.hm.dao.ChangeDateTimeDao;
import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.DynamicTaskDao;
import jp.co.groony.hm.dao.EcSalesTemporaryDao;
import jp.co.groony.hm.dao.EnqTemplateDao;
import jp.co.groony.hm.dao.EnqueteDao;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.GoodsDataTransitionDao;
import jp.co.groony.hm.dao.HaUserDataTransitionDao;
import jp.co.groony.hm.dao.HolidayDao;
import jp.co.groony.hm.dao.KeiyakuHoukokuDao;
import jp.co.groony.hm.dao.KokyakuLmappPushResultsDao;
import jp.co.groony.hm.dao.MailDataTransitionDao;
import jp.co.groony.hm.dao.MailMagazineDao;
import jp.co.groony.hm.dao.MailProAppDao;
import jp.co.groony.hm.dao.MailProFolderDao;
import jp.co.groony.hm.dao.MailTemplateDataTransitionDao;
import jp.co.groony.hm.dao.MgKariKokyakuDao;
import jp.co.groony.hm.dao.MgTemplateDao;
import jp.co.groony.hm.dao.NewsLetterDao;
import jp.co.groony.hm.dao.NewsLetterPeriodDao;
import jp.co.groony.hm.dao.OcrKokyakuEditTermDao;
import jp.co.groony.hm.dao.OcrTmpCdToKokyakuCdDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.PosSystemManageDao;
import jp.co.groony.hm.dao.PosTermDao;
import jp.co.groony.hm.dao.ReceiptMailDao;
import jp.co.groony.hm.dao.ReceiptMailDataDao;
import jp.co.groony.hm.dao.ReservationOshiraseDao;
import jp.co.groony.hm.dao.RezeptImportKokyakuCsvDao;
import jp.co.groony.hm.dao.RezeptLinkCsvErrDao;
import jp.co.groony.hm.dao.RinxEventTeamDao;
import jp.co.groony.hm.dao.SalesDailySummaryTaskDao;
import jp.co.groony.hm.dao.SalesDao;
import jp.co.groony.hm.dao.SalesRinxOfficeSummaryDao;
import jp.co.groony.hm.dao.SalesRinxStaffSummaryDao;
import jp.co.groony.hm.dao.SaveSendMailDao;
import jp.co.groony.hm.dao.SendMailDataDao;
import jp.co.groony.hm.dao.SendMailMagazineDao;
import jp.co.groony.hm.dao.StepOshiraseDeliveryDao;
import jp.co.groony.hm.dao.StepSendMailMagazineDao;
import jp.co.groony.hm.dao.StepSendMailMagazineHistoryDao;
import jp.co.groony.hm.dao.TemporaryFolderDao;
import jp.co.groony.hm.dao.UserConnectionDao;
import jp.co.groony.hm.dto.AutoMarketingDto;
import jp.co.groony.hm.dto.ChangeDateTimeDto;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.DynamicTaskDto;
import jp.co.groony.hm.dto.EnqTemplateDto;
import jp.co.groony.hm.dto.EnqueteDto;
import jp.co.groony.hm.dto.GoodsDataTransitionDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.HaUserDataTransitionDto;
import jp.co.groony.hm.dto.HolidayDto;
import jp.co.groony.hm.dto.KeiyakuHoukokuDto;
import jp.co.groony.hm.dto.MailDataTransitionDto;
import jp.co.groony.hm.dto.MailMagazineDto;
import jp.co.groony.hm.dto.MailProAppDto;
import jp.co.groony.hm.dto.MailProFolderDto;
import jp.co.groony.hm.dto.MailTemplateDataTransitionDto;
import jp.co.groony.hm.dto.MgTemplateDto;
import jp.co.groony.hm.dto.NewsLetterDto;
import jp.co.groony.hm.dto.NewsLetterPeriodDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.PosTermDto;
import jp.co.groony.hm.dto.ReservationOshiraseDto;
import jp.co.groony.hm.dto.SalesRinxOfficeSummaryDto;
import jp.co.groony.hm.dto.SalesRinxStaffSummaryDto;
import jp.co.groony.hm.dto.SendMailMagazineDto;
import jp.co.groony.hm.dto.StepSendMailMagazineDto;
import jp.co.groony.hm.dto.TemporaryFolderDto;
import jp.co.groony.hm.dto.UserConnectionDto;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.hm.logic.HmDynamicTaskLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrNumeric;
import jp.co.groony.util.GrStr;


/**
 * 販売促進マスタの日次バッチ処理
 *
 * ※各日次バッチ処理は、起動制御パラメータにより起動制御を行ってください。
 *
 * @author T.Anzawa
 *
 */
public class HmDayBatchSTask extends HmSTask{

    private static Logger clog = Logger.getLogger(HmDayBatchSTask.class);

    public static final String PROC_END = "0";	//各日次バッチ処理の起動制御（起動しない）
    public static final String PROC_START = "1";	//各日次バッチ処理の起動制御（起動する）

	/**
	 * システム共通ロジック
	 */
	private HmCommonLogic hmCommonLogic;
	/**
	 * メルマガDAO
	 */
	private MailMagazineDao mailMagazineDao;
	/**
	 * 配信メルマガDAO
	 */
	private SendMailMagazineDao sendMailMagazineDao;
	/**
	 * メルマガテンプレートDAO
	 */
	private MgTemplateDao mgTemplateDao;
	/**
	 * アンケートメールテンプレートDAO
	 */
	private EnqTemplateDao enqTemplateDao;
	/**
	 * ダイナミックタスクDAO
	 */
	private DynamicTaskDao dynamicTaskDao;
	/**
	 * メルマガ購読フォーム仮顧客DAO
	 */
	private MgKariKokyakuDao mgKariKokyakuDao;
	/**
	 * アンケートTBL DAO
	 */
	private EnqueteDao enqueteDao;
	/**
	 * 商品TBL DAO
	 */
	private GoodsDao goodsDao;
	/**
	 * 商品データ移行管理TBL DAO
	 */
	private GoodsDataTransitionDao goodsDataTransitionDao;
	/**
	 * ジョイントメールアプリTBL DAO
	 */
	private MailProAppDao mailProAppDao;
	/**
	 * ジョイントメールフォルダTBL DAO
	 */
	private MailProFolderDao mailProFolderDao;
	/**
	 * ジョイントメール下書きメールTBL DAO
	 */
	private SaveSendMailDao saveSendMailDao;

	/**
	 * 受信メールデータTBL DAO
	 */
	private ReceiptMailDataDao receiptMailDataDao;
	/**
	 * 送信メールデータTBL DAO
	 */
	private SendMailDataDao sendMailDataDao;
	/**
	 * メールデータ移行管理TBL DAO
	 */
	private MailDataTransitionDao mailDataTransitionDao;
	/**
	 * メールテンプレートデータ移行管理TBL DAO
	 */
	private MailTemplateDataTransitionDao mailTemplateDataTransitionDao;
	/**
	 * 販促ユーザデータ移行管理TBL DAO
	 */
	private HaUserDataTransitionDao haUserDataTransitionDao;
//	/**
//	 * 顧客TBL DAO
//	 */
//	private KokyakuDao kokyakuDao;
	/**
	 * ニュースレターTBL DAO
	 */
	private NewsLetterDao newsLetterDao;
	/**
	 * 自動マーケティング
	 */
	private AutoMarketingDao autoMarketingDao;
	/**
	 * 休日TBL DAO
	 */
	private HolidayDao holidayDao;
	/**
	 * 営業時間TBL DAO
	 */
	private ChangeDateTimeDao changeDateTimeDao;
	/**
	 * ニュースレター配信期間TBL DAO
	 */
	private NewsLetterPeriodDao newsLetterPeriodDao;
	/**
	 * 一時フォルダDao
	 */
	private TemporaryFolderDao temporaryFolderDao;
	/**
	 * 会社TBL DAO
	 */
	public CompanyDao companyDao;
	/**
	 * ログイン情報TBL DAO
	 */
	public UserConnectionDao userConnectionDao;
	/**
	 * 契約報告テーブルDAO
	 */
	public KeiyakuHoukokuDao keiyakuHoukokuDao;
	/**
	 * 契約情報受信者TBL DAO
	 */
	public ReceiptMailDao receiptMailDao;
	/**
	 * 売上データTBL DAO
	 */
	public SalesDao salesDao;

	/**
	 * ECサイトでの仮売上TBL DAO
	 */
	public EcSalesTemporaryDao ecSalesTemporaryDao;

	/**
	 * オフィスTBL DAO
	 */
	public OfficeDao officeDao;

	/**
	 * POS管理TBL DAO
	 */
	public PosSystemManageDao posSystemManageDao;

	/**
	 * ステップメールDAO
	 */
	private StepSendMailMagazineDao stepSendMailMagazineDao;

	/**
	 * ステップメール履歴DAO
	 */
	private StepSendMailMagazineHistoryDao stepSendMailMagazineHistoryDao;

	/**
	 * POS端末DAO
	 */
	private PosTermDao posTermDao;

	/**
	 * LiveMembers お知らせDAO
	 */
	public ReservationOshiraseDao reservationOshiraseDao;

	/**
	 * システム共通プロパティファイルのインスタンス
	 */
	private transient HmProp hmProp;
	/**
	 * ダイナミックタスク制御用共通ロジック（API）
	 */
	private transient HmDynamicTaskLogic hmDynamicTaskLogic;
	/**
	 * メール送信ロジック
	 */
	public HmMailSender hmMailSender;
	/**
	 * ニュースレター配信タスク機能ID
	 */
	private static final String DTASK_NL_FID = "hmma02690";
	/**
	 * 自動マーケティング期間終了通知メール配信タスク機能ID
	 */
	private static final String DTASK_AUTO_MARKETING_FID = "hmma02691";

	/**
	 * 売上集計(店舗／RINX様専用)
	 */
	private SalesRinxOfficeSummaryDao salesRinxOfficeSummaryDao;

	/**
	 * 売上集計(担当者／RINX様専用)
	 */
	private SalesRinxStaffSummaryDao salesRinxStaffSummaryDao;

	/**
	 * イベントに参加するチームDAO
	 */
	private RinxEventTeamDao rinxEventTeamDao;

	/**
	 * ステップメール LiveMembersお知らせ配信DAO
	 */
	private StepOshiraseDeliveryDao stepOshiraseDeliveryDao;

	/**
	 * 売上集計バッチ制御DAO
	 */
	private SalesDailySummaryTaskDao salesDailySummaryTaskDao;

	/**
	 * 他社レセコン連携 顧客 CSVファイル取り込み
	 */
    public RezeptImportKokyakuCsvDao rezeptImportKokyakuCsvDao;
    /**
     * 他社レセコン連携 CSV連携エラー
     */
    public RezeptLinkCsvErrDao rezeptLinkCsvErrDao;

    /**
     * 他社レセコン OCR顧客編集中テーブル
     */
    public OcrKokyakuEditTermDao ocrKokyakuEditTermDao;
    /**
     * 他社レセコン OCR仮顧客紐付けコードテーブル
     */
    public OcrTmpCdToKokyakuCdDao ocrTmpCdToKokyakuCdDao;

	/**
	 * 顧客LiveMembersアプリプッシュ通知処理結果DAO
	 */
	private KokyakuLmappPushResultsDao kokyakuLmappPushResultsDao;

	/**
	 * バーコード関連付けテーブルDao
	 */
	private BarCodeRelationDao barCodeRelationDao;

	/**
     * 日次バッチバッチ処理の実行
     * @throws Exception
     */
    public void executeTask() throws Exception {

		clog.info("********************[executeTask]日次バッチ処理を開始します。******************** ");

		//日次バッチ初期処理
		initProc();

		//************************************************
		//ダイナミックタスククリーンバッチ
		//************************************************
		try{
			hmDTaskCleanProc();
		}catch(Exception e){
			//ログ出力して処理継続する
			exceptionPrint(e);
    		clog.info("[hmma00090Proc]--------------------ダイナミックタスククリーンバッチ処理を終了します（予期しない例外発生）。 ");
		}

		//************************************************
		//メルマガ削除バッチ
		//************************************************
		try{
			hmma00490Proc();
		}catch(Exception e){
			//ログ出力して処理継続する
			exceptionPrint(e);
    		clog.info("[hmma00490Proc]--------------------メルマガ削除バッチ処理を終了します（予期しない例外発生）。 ");
		}

		//************************************************
		//配信メルマガ削除バッチ
		//************************************************
		try{
			hmma00591Proc();
		}catch(Exception e){
			//ログ出力して処理継続する
			exceptionPrint(e);
    		clog.info("[hmma00591Proc]--------------------配信メルマガ削除バッチ処理を終了します（予期しない例外発生）。 ");
		}

		//************************************************
		//ステップメール削除バッチ
		//************************************************
		try{
			hmma00557Proc();
		}catch(Exception e){
			//ログ出力して処理継続する
			exceptionPrint(e);
    		clog.info("[hmma00557Proc]--------------------ステップメール削除バッチ処理を終了します（予期しない例外発生）。 ");
		}

		//************************************************
		//ステップメール配信履歴削除バッチ
		//************************************************
		try{
			hmma00558Proc();
		}catch(Exception e){
			//ログ出力して処理継続する
			exceptionPrint(e);
    		clog.info("[hmma00558Proc]--------------------ステップメール配信履歴削除バッチ処理を終了します（予期しない例外発生）。 ");
		}

		//************************************************
		//ステップメール LiveMembersお知らせ 公開期限切れ削除バッチ
		//************************************************
		try{
			hmma00570Proc();
		}catch(Exception e){
			//ログ出力して処理継続する
			exceptionPrint(e);
			clog.info("[hmma00570Proc]--------------------ステップメール LiveMembersお知らせ 公開期限切れ削除バッチ処理を終了します（予期しない例外発生）。 ");
		}

		//************************************************
		//メルマガテンプレート添付画像削除バッチ
		//************************************************
		try{
			hmma00790Proc();
		}catch(Exception e){
			//ログ出力して処理継続する
			exceptionPrint(e);
    		clog.info("[hmma00790Proc]--------------------メルマガテンプレート添付画像削除バッチ処理を終了します（予期しない例外発生）。 ");
		}

		//************************************************
		//メルマガ購読フォーム仮顧客クリーンバッチ
		//************************************************
		try{
			hmma00690Proc();
		}catch(Exception e){
			//ログ出力して処理継続する
			exceptionPrint(e);
    		clog.info("[hmma00690Proc]--------------------メルマガテンプレート添付画像削除バッチ処理を終了します（予期しない例外発生）。 ");
		}

		//************************************************
		//アンケート削除バッチ
		//************************************************
		try{
			hmma01392Proc();
		}catch(Exception e){
			//ログ出力して処理継続する
			exceptionPrint(e);
    		clog.info("[hmma01392Proc]--------------------アンケート削除バッチ処理を終了します（予期しない例外発生）。 ");
		}

		//************************************************
		//POP一時ファイル削除バッチ
		//************************************************
		try{
			hmma01103Proc();
		}catch(Exception e){
			//ログ出力して処理継続する
			exceptionPrint(e);
    		clog.info("[hmma01103Proc]--------------------POP一時ファイル削除バッチ処理を終了します（予期しない例外発生）。 ");
		}

		//************************************************
		//アンケート集計一時ファイル削除バッチ
		//************************************************
		try{
			hmma01393Proc();
		}catch(Exception e){
			//ログ出力して処理継続する
			exceptionPrint(e);
    		clog.info("[hmma01393Proc]--------------------アンケート集計一時ファイル削除バッチ処理を終了します（予期しない例外発生）。 ");
		}

		//************************************************
		//ジョイントメールフォルダ削除バッチ
		//************************************************
		try{
			hmma01690Proc();
		}catch(Exception e){
			//ログ出力して処理継続する
			exceptionPrint(e);
    		clog.info("[hmma01690Proc]--------------------ジョイントメールフォルダ削除バッチ処理を終了します（予期しない例外発生）。 ");
		}

		//************************************************
		//ジョイントメールインポートファイル削除バッチ
		//************************************************
		try{
			hmma01696Proc();
		}catch(Exception e){
			//ログ出力して処理継続する
			exceptionPrint(e);
    		clog.info("[hmma01696Proc]--------------------ジョイントメールインポートファイル削除バッチ処理を終了します（予期しない例外発生）。 ");
		}

		//************************************************
		//ジョイントメールhtmlメール一時ファイル削除バッチ
		//************************************************
		try{
			hmma01697Proc();
		}catch(Exception e){
			//ログ出力して処理継続する
			exceptionPrint(e);
    		clog.info("[hmma01697Proc]--------------------ジョイントメールhtmlメール一時ファイル削除バッチ処理を終了します（予期しない例外発生）。 ");
		}

		//************************************************
		//ジョイントメールテンプレートインポートファイル削除バッチ
		//************************************************
		try{
			hmma01681Proc();
		}catch(Exception e){
			//ログ出力して処理継続する
			exceptionPrint(e);
    		clog.info("[hmma01681Proc]--------------------ジョイントメールテンプレートインポートファイル削除バッチ処理を終了します（予期しない例外発生）。 ");
		}

		//************************************************
		//販促ユーザインポートファイル削除バッチ
		//************************************************
		try{
			hmma00192Proc();
		}catch(Exception e){
			//ログ出力して処理継続する
			exceptionPrint(e);
    		clog.info("[hmma01696Proc]--------------------ジョイントメールインポートファイル削除バッチ処理を終了します（予期しない例外発生）。 ");
		}

		//************************************************
		//商品画像一時ファイルクリーンバッチ
		//************************************************
		try{
			hmma02400Proc();
		}catch(Exception e){
			//ログ出力して処理継続する
			exceptionPrint(e);
    		clog.info("[hmma02400Proc]--------------------商品画像一時ファイルクリーンバッチ処理を終了します（予期しない例外発生）。 ");
		}

		//************************************************
		//商品管理関連ファイルクリーンバッチ
		//************************************************
		try{
			hmma02492Proc();
		}catch(Exception e){
			//ログ出力して処理継続する
			exceptionPrint(e);
    		clog.info("[hmma02492Proc]--------------------商品管理関連ファイルクリーンバッチ処理を終了します（予期しない例外発生）。 ");
		}

		//************************************************
		//営業分析 グラフ一時ファイルクリーンバッチ
		//************************************************
		try{
			hmma02290Proc();
		}catch(Exception e){
			//ログ出力して処理継続する
			exceptionPrint(e);
    		clog.info("[hmma02290Proc]--------------------営業分析 グラフ一時ファイルクリーンバッチ処理を終了します（予期しない例外発生）。 ");
		}

		//************************************************
		//顧客年代設定バッチ
		//************************************************
//		try{
//			hmma01710Proc();
//		}catch(Exception e){
//			//ログ出力して処理継続する
//			exceptionPrint(e);
//    		clog.info("[hmma02290Proc]--------------------顧客年代設定バッチ処理を終了します（予期しない例外発生）。 ");
//		}

		//************************************************
		//アンケート回答クーポン一時ファイル削除バッチ
		//************************************************
		/*
		try{
			hmma01381Proc();
		}catch(Exception e){
			//ログ出力して処理継続する
			exceptionPrint(e);
    		clog.info("[hmma01381Proc]--------------------アンケート回答クーポン一時ファイル削除バッチ処理を終了します（予期しない例外発生）。 ");
		}
		*/
		//************************************************
		//クーポン一時ファイル削除バッチ
		//************************************************
		try{
			hmma00471Proc();
		}catch(Exception e){
			//ログ出力して処理継続する
			exceptionPrint(e);
    		clog.info("[hmma00471Proc]--------------------クーポン一時ファイル削除バッチ処理を終了します（予期しない例外発生）。 ");
		}

		//************************************************
		//メルマガ配信htmlメール一時ファイル削除バッチ
		//************************************************
		try{
			hmma00500Proc();
		}catch(Exception e){
			//ログ出力して処理継続する
			exceptionPrint(e);
    		clog.info("[hmma00500Proc]--------------------メルマガ配信htmlメール一時ファイル削除バッチ処理を終了します（予期しない例外発生）。 ");
		}

		//************************************************
		//ステップメールhtmlメール一時ファイル削除バッチ
		//************************************************
		try{
			hmma00501Proc();
		}catch(Exception e){
			//ログ出力して処理継続する
			exceptionPrint(e);
    		clog.info("[hmma00501Proc]--------------------ステップメールhtmlメール一時ファイル削除バッチ処理を終了します（予期しない例外発生）。 ");
		}

		//************************************************
		//メルマガテンプレートhtmlメール一時ファイル削除バッチ
		//************************************************
		try{
			hmma00700Proc();
		}catch(Exception e){
			//ログ出力して処理継続する
			exceptionPrint(e);
    		clog.info("[hmma00700Proc]--------------------メルマガテンプレートhtmlメール一時ファイル削除バッチ処理を終了します（予期しない例外発生）。 ");
		}

		//************************************************
		//レシート設定ショップロゴ一時ファイル削除バッチ
		//************************************************
		try{
			hmma09001Proc();
		}catch(Exception e){
			//ログ出力して処理継続する
			exceptionPrint(e);
    		clog.info("[hmma09001Proc]--------------------レシート設定ショップロゴ一時ファイル削除バッチ処理を終了します（予期しない例外発生）。 ");
		}

		//************************************************
		//ニュースレターhtmlメール一時ファイル削除バッチ
		//************************************************
		try{
			hmma02601Proc();
		}catch(Exception e){
			//ログ出力して処理継続する
			exceptionPrint(e);
    		clog.info("[hmma02601Proc]--------------------ニュースレターhtmlメール一時ファイル削除バッチ処理を終了します（予期しない例外発生）。 ");
		}

		//************************************************
		//ニュースレターダイナミックタスク登録バッチ
		//************************************************
		try{
			hmma02602Proc();
		}catch(Exception e){
			//ログ出力して処理継続する
			exceptionPrint(e);
    		clog.info("[hmma02602Proc]--------------------ニュースレターダイナミックタスク登録バッチ処理を終了します（予期しない例外発生）。 ");
		}

		//************************************************
		//自動マーケティング期間終了通知メールダイナミックタスク登録バッチ
		//************************************************
		try{
			hmma02603Proc();
		}catch(Exception e){
			//ログ出力して処理継続する
			exceptionPrint(e);
    		clog.info("[hmma02603Proc]--------------------自動マーケティング期間終了通知メールダイナミックタスク登録バッチ処理を終了します（予期しない例外発生）。 ");
		}

		//************************************************
		//ニュースレターテンプレート一時ファイル削除バッチ
		//************************************************
		try{
			hmma02604Proc();
		}catch(Exception e){
			//ログ出力して処理継続する
			exceptionPrint(e);
    		clog.info("[hmma02604Proc]--------------------ニュースレターテンプレート一時ファイル削除バッチ処理を終了します（予期しない例外発生）。 ");
		}

		//************************************************
		//自動休日設定バッチ
		//************************************************
		try{
			hmma09030Proc();
		}catch(Exception e){
			//ログ出力して処理継続する
			exceptionPrint(e);
    		clog.info("[hmma09030Proc]--------------------自動休日設定バッチ処理を終了します（予期しない例外発生）。 ");
		}

		//************************************************
		//アンケートメールテンプレート添付画像削除バッチ
		//************************************************
		try{
			hmma01394Proc();
		}catch(Exception e){
			//ログ出力して処理継続する
			exceptionPrint(e);
    		clog.info("[hmma01394Proc]--------------------アンケートメールテンプレート添付画像削除バッチ処理を終了します（予期しない例外発生）。 ");
		}

		//************************************************
		//アンケートメールテンプレートhtmlメール一時ファイル削除バッチ
		//************************************************
		try{
			hmma01395Proc();
		}catch(Exception e){
			//ログ出力して処理継続する
			exceptionPrint(e);
    		clog.info("[hmma01395Proc]--------------------アンケートメールテンプレートhtmlメール一時ファイル削除バッチ処理を終了します（予期しない例外発生）。 ");
		}

		//************************************************
		//ログイン情報削除バッチ
		//************************************************
		try{
			hmma00000Proc();
		}catch(Exception e){
			//ログ出力して処理継続する
			exceptionPrint(e);
    		clog.info("[hmma01395Proc]--------------------ログイン情報削除バッチ処理を終了します（予期しない例外発生）。 ");
		}

		//************************************************
		//未処理の契約報告通知メール送信バッチ
		//************************************************
		try{
			hmmn00217Proc();
		}catch(Exception e){
			//ログ出力して処理継続する
			exceptionPrint(e);
    		clog.info("[hmmn00217Proc]--------------------未処理の契約報告通知メール送信バッチ処理を終了します（予期しない例外発生）。 ");
		}

		//************************************************
		//一時ファイル削除バッチ
		//************************************************
		try{
			hmma09070Proc();
		}catch(Exception e){
			//ログ出力して処理継続する
			exceptionPrint(e);
			clog.info("[hmmn09070Proc]--------------------一時ファイル削除バッチ処理を終了します（予期しない例外発生）。 ");
		}

		//************************************************
		//DM一時ファイル削除バッチ
		//************************************************
		try{
			hmma00808Proc();
		}catch(Exception e){
			//ログ出力して処理継続する
			exceptionPrint(e);
			clog.info("[hmmn00808Proc]--------------------DM一時ファイル削除バッチ処理を終了します（予期しない例外発生）。 ");
		}

		//************************************************
		//EC非アクティブ仮売上の削除バッチ
		//************************************************
		try{
			hmme00100Proc();
		}catch(Exception e){
			//ログ出力して処理継続する
			exceptionPrint(e);
			clog.info("[hmme00100Proc]--------------------EC非アクティブ仮売上の削除バッチを終了します（予期しない例外発生）。 ");
		}


		//************************************************
		//ECテンポラリ画像削除バッチ
		//************************************************
		try{
			hmme00101Proc();
		}catch(Exception e){
			//ログ出力して処理継続する
			exceptionPrint(e);
			clog.info("[hmme00101Proc]--------------------ECテンポラリ画像削除バッチを終了します（予期しない例外発生）。 ");
		}


		//************************************************
		//担当者更新バッチ処理
		//************************************************
//		try{
//			hmma02901Proc();
//		}catch(Exception e){
//			//ログ出力して処理継続する
//			exceptionPrint(e);
//			clog.info("[hmmn02901Proc]--------------------担当者更新バッチ処理を終了します（予期しない例外発生）。 ");
//		}

		//************************************************
		//顧客カルテ画像削除バッチ
		//************************************************
		try{
			hmma01703Proc();
		}catch(Exception e){
			//ログ出力して処理継続する
			exceptionPrint(e);
    		clog.info("[hmma01703Proc]--------------------顧客カルテ画像削除バッチ処理を終了します（予期しない例外発生）。 ");
		}

		//************************************************
		//顧客エクスポート 検索条件ファイル削除バッチ
		//************************************************
		try{
			hmma01790Proc();
		}catch(Exception e){
			//ログ出力して処理継続する
			exceptionPrint(e);
    		clog.info("[hmma01790Proc]--------------------顧客エクスポート 検索条件ファイル削除バッチ処理を終了します（予期しない例外発生）。 ");
		}

		//************************************************
		//POSレジ状態確認バッチ
		//************************************************
		try{
			hmma09071Proc();
		}catch(Exception e){
			//ログ出力して処理継続する
			exceptionPrint(e);
    		clog.info("[hmma09071Proc]--------------------POSレジ状態確認バッチ処理を終了します（予期しない例外発生）。 ");
		}

		//************************************************
		//LiveMembers お知らせ削除
		//************************************************
		try{
			hmma090M6Proc();
		}catch(Exception e){
			//ログ出力して処理継続する
			exceptionPrint(e);
    		clog.info("[hmma090M6Proc]--------------------LiveMembers お知らせ削除処理を終了します（予期しない例外発生）。 ");
		}

		//************************************************
		//RINX様向け店舗別月別計数
		//************************************************
		try {
			hmma090N1Proc();
		} catch (Exception e) {
			//ログ出力して処理継続する
			exceptionPrint(e);
    		clog.info("[hmma090N1Proc]--------------------RINX様向け店舗別月別計数集計バッチ処理を終了します（予期しない例外発生）。 ");
		}

		//************************************************
		//RINX様向け担当者別月別計数
		//************************************************
		try {
			hmma090N2Proc();
		} catch (Exception e) {
			//ログ出力して処理継続する
			exceptionPrint(e);
    		clog.info("[hmma090N2Proc]--------------------RINX様向け担当者月別計数集計バッチ処理を終了します（予期しない例外発生）。 ");
		}

		//************************************************
		//売上集計バッチ処理ステータス処理中更新
		//************************************************
		try {
			hmma021CBProc();
		} catch (Exception e) {
			//ログ出力して処理継続する
			exceptionPrint(e);
    		clog.info("[hmma021CBProc]--------------------売上集計バッチ処理ステータス処理中更新処理を終了します（予期しない例外発生）。 ");
		}

		//************************************************
		//他社レセコン連携 csv連携データの削除（1ヶ月経過で削除）
		//************************************************
		try {
			Hmma01700Proc();
		} catch (Exception e) {
			//ログ出力して処理継続する
			exceptionPrint(e);
    		clog.info("[Hmma01700Proc]--------------------他社レセコン連携 csv連携データの削除処理中更新処理を終了します（予期しない例外発生）。 ");
		}

		//************************************************
		//顧客LiveMembersアプリプッシュ通知処理結果 90日経過したデータ削除
		//************************************************
		try {
			hmma090M7Proc();
		} catch (Exception e) {
			//ログ出力して処理継続する
			exceptionPrint(e);
			clog.info("[hmma090M7Proc]--------------------顧客LiveMembersアプリプッシュ通知処理結果 90日経過したデータ削除処理を終了します（予期しない例外発生）。 ");
		}

		//************************************************
		//顧顧客の存在しないバーコード番号連携テーブル削除
		//************************************************
		try {
			hmma0170AProc();
		} catch (Exception e) {
			//ログ出力して処理継続する
			exceptionPrint(e);
			clog.info("[hmma090M7Proc]--------------------顧顧客の存在しないバーコード番号連携テーブル削除処理を終了します（予期しない例外発生）。 ");
		}

		clog.info("********************[executeTask]日次バッチ処理を終了します。 ********************");
    }

//************************************************************
//	日時バッチ共通関数　ここから
//************************************************************
    /**
     * 日次バッチ初期処理
     * @throws Exception
     */
    public void initProc() throws Exception{

		//システム共通プロパティファイルのインスタンス生成
		this.hmProp = new HmProp();

    }

    /**
     * 例外ログ出力
     */
    private static void exceptionPrint( Exception e ){
        clog.error("############################################################");
        clog.error(e);
        StackTraceElement elements[] = e.getStackTrace();
        for (int i=0, n=elements.length; i<n; i++) {
            clog.error(elements[i].getFileName() + ":" + elements[i].getLineNumber() + " ==> " +
                elements[i].getMethodName()+"()");
        }
        clog.error("############################################################");
    }

//************************************************************
//	日時バッチ共通関数　ここまで
//************************************************************


//************************************************************
//	ダイナミックタスククリーンバッチ　ここから　T.Anzawa
//************************************************************
    /**
     * ダイナミックタスククリーンバッチ
     * タスクステータスが[終了(正常)][終了(停止指示)][終了(エラー)]で
     * 指定日時が登録されているものは指定日時が保存期間を超えているデータ、
     * 指定日時が登録されていないものは登録日時が保存期間を超えているデータ
     * を削除する
     * ※トランザクション
     */
    public void hmDTaskCleanProc(){

		clog.info("[hmma00090Proc]--------------------ダイナミックタスククリーンバッチ処理を開始します。 ");

    	//起動制御パラメータ取得
    	final String procFlg = this.hmCommonLogic.getStrParam(null, null, "hmma00090.proc.flg");
    	if(PROC_END.equals(procFlg)){
    		//起動指示がない場合は処理終了
    		clog.info("[hmma00090Proc]--------------------ダイナミックタスククリーンバッチ処理を終了します（起動指示なし）。 ");
    		return;
    	}

    	//ダイナミックタスク保持期間の取得
    	final String maintainPeriod = this.hmCommonLogic.getStrParam(null, null, "dtask.maintain.period");

    	//クリーン
    	int delCnt = this.dynamicTaskDao.deleteClean(maintainPeriod);

   		clog.info("[hmma00090Proc]ダイナミックタスク削除完了[" + delCnt + "件削除]");
   		clog.info("[hmma00090Proc]--------------------ダイナミックタスククリーンバッチ処理を終了します（正常）。 ");

   		return;
    }
//************************************************************
//	ダイナミックタスククリーンバッチ　ここまで　T.Anzawa
//************************************************************

//************************************************************
//	メルマガ削除バッチ　ここから　T.Anzawa
//************************************************************
    /**
     * メルマガ削除バッチ
     */
    public void hmma00490Proc(){

		clog.info("[hmma00490Proc]--------------------メルマガ削除バッチ処理を開始します。 ");

		boolean warnFlg = false;	//警告発生フラグ

    	//起動制御パラメータ取得
    	final String procFlg = this.hmCommonLogic.getStrParam(null, null, "hmma00490.proc.flg");
    	if(PROC_END.equals(procFlg)){
    		//起動指示がない場合は処理終了
    		clog.info("[hmma00490Proc]--------------------メルマガ削除バッチ処理を終了します（起動指示なし）。 ");
    		return;
    	}

		//削除フラグが立っているメルマガ一覧を取得
    	final List<MailMagazineDto> mgDtoDelList = this.mailMagazineDao.selectByDelFlg(true);
    	//１メルマガずつ削除
    	int delCnt = 0;
    	for(MailMagazineDto mgDto : (List<MailMagazineDto>) mgDtoDelList){
    		//削除トランザクションをコール
        	try{
        		this.txMgDelete(mgDto);

    		}catch(Exception e){
    			exceptionPrint(e);
    			clog.warn("[hmma00490Proc]例外発生[メルマガCD=" + mgDto.getMgNo() + "]");
    			warnFlg = true;
    			continue;
    		}
    		delCnt++;
			clog.info("[hmma00490Proc]メルマガ情報を削除しました[メルマガCD=" + mgDto.getMgNo() + "]");
    	}

   		clog.info("[hmma00490Proc]メルマガ削除完了[" + delCnt + "件削除]");

		if(warnFlg){
    		clog.info("[hmma00490Proc]--------------------メルマガ削除バッチ処理を終了します（ワーニングあり）。 ");
    	}else{
    		clog.info("[hmma00490Proc]--------------------メルマガ削除バッチ処理を終了します（正常）。 ");
    	}
    	return;

    }

    /**
     * メルマガ削除トランザクション
     */
    public void txMgDelete(MailMagazineDto mgDto){

    	//削除　※関連データはCASCADEで自動削除
    	this.mailMagazineDao.delete(mgDto);

    }

//************************************************************
//	メルマガ削除バッチ　ここまで　T.Anzawa
//************************************************************

//************************************************************
//	配信メルマガ削除バッチ　ここから　T.Anzawa
//************************************************************
    /**
     * 配信メルマガ削除バッチ
     */
    public void hmma00591Proc(){

		clog.info("[hmma00591Proc]--------------------配信メルマガ削除バッチ処理を開始します。 ");

		boolean warnFlg = false;	//警告発生フラグ

    	//起動制御パラメータ取得
    	final String procFlg = this.hmCommonLogic.getStrParam(null, null, "hmma00591.proc.flg");
    	if(PROC_END.equals(procFlg)){
    		//起動指示がない場合は処理終了
    		clog.info("[hmma00591Proc]--------------------配信メルマガ削除バッチ処理を終了します（起動指示なし）。 ");
    		return;
    	}

    	//配信メルマガ保持期間の取得
    	final String maintainPeriod = this.hmCommonLogic.getStrParam(null, null, "smg.maintain.period");

		//削除フラグ=trueまたは、履歴保持期間を過ぎた「配信済み」の配信メルマガ一覧を取得
    	final List<SendMailMagazineDto> smgDtoDelList = this.sendMailMagazineDao.selectByDelTarget(maintainPeriod);
    	//１配信メルマガずつ削除
    	int delCnt = 0;
    	for(SendMailMagazineDto smgDto : (List<SendMailMagazineDto>) smgDtoDelList){
    		//削除トランザクションをコール
        	try{
        		this.txSmgDelete(smgDto);
    		}catch(Exception e){
    			exceptionPrint(e);
    			clog.warn("[hmma00591Proc]例外発生[配信メルマガCD=" + smgDto.getSmgNo() + "]");
    			warnFlg = true;
    			continue;
    		}
    		delCnt++;
			clog.info("[hmma00591Proc]配信メルマガ情報を削除しました[配信メルマガCD=" + smgDto.getSmgNo() + "]");
    	}

   		clog.info("[hmma00591Proc]配信メルマガ削除完了[" + delCnt + "件削除]");

    	//会社フォルダ一覧の取得
		String companyDirPath;
		try {
			companyDirPath = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator + HmConst.COMPANY_FOLDER_NAME;
		} catch (IOException e1) {
    		clog.error("[hmma00591Proc]--------------------配信メルマガ削除バッチ処理を終了します（致命的エラー1）。 ");
    		return;
		}
		final File companydir = new File(companyDirPath);
		if(!companydir.exists()){
    		clog.error("[hmma00591Proc]--------------------配信メルマガ削除バッチ処理を終了します（致命的エラー2）。 ");
    		return;
		}
		final File[] companydirs = companydir.listFiles();

    	//会社フォルダでループ
		int delFolderCnt = 0;
    	for(int k=0; k<companydirs.length; k++){

        	//配信メルマガフォルダ一覧を取得
    		String smgDirPath = companyDirPath + File.separator + companydirs[k].getName() + File.separator + HmConst.SMG_FOLDER_NAME;
			final File smgdir = new File(smgDirPath);
			if(!smgdir.exists()){
				//ディレクトリが無ければcontinue;
				continue;
			}
			final File[] smgdirs = smgdir.listFiles();

			Integer companyCd = null;
			try{
				companyCd = Integer.valueOf(companydirs[k].getName());
			}catch(NumberFormatException e){
				//会社コードに変換できないフォルダはスキップ
				continue;
			}


    		//配信メルマガフォルダでループ
			for(int i=0; i<smgdirs.length; i++){
				if(!smgdirs[i].isDirectory()){
					continue;//フォルダでない場合はcontinue
				}

				Integer smgNo = null;
				try{
					smgNo = Integer.valueOf(smgdirs[i].getName());
				}catch(NumberFormatException e){
					//配信メルマガ番号に変換できないフォルダはスキップ
					continue;
				}

				//各配信メルマガフォルダパスの取得
				String smgOneDirPath = smgDirPath + File.separator + smgNo.toString();

				//配信メルマガフォルダに対応するDBレコードの取得
				final SendMailMagazineDto smgDto = this.sendMailMagazineDao.selectById(companyCd, smgNo, null);
				if(null == smgDto){
					//対応するDBレコードが無ければフォルダを削除
					try {
						GrFile.del(smgOneDirPath);
					} catch (IOException e) {
						//ログ出力して処理継続
						exceptionPrint(e);
						clog.warn("[hmma00591Proc]配信メルマガフォルダ削除で例外発生[" + smgOneDirPath + "]");
						warnFlg = true;
						continue;
					}
					delFolderCnt++;
					clog.info("[hmma00591Proc]配信メルマガフォルダ削除成功[" + smgOneDirPath + "]");
					continue;
				}
			}
    	}

   		clog.info("[hmma00591Proc]配信メルマガフォルダクリーン完了[" + delFolderCnt + "フォルダ削除]");

		if(warnFlg){
    		clog.info("[hmma00591Proc]--------------------配信メルマガ削除バッチ処理を終了します（ワーニングあり）。 ");
    	}else{
    		clog.info("[hmma00591Proc]--------------------配信メルマガ削除バッチ処理を終了します（正常）。 ");
    	}
    	return;

    }

    /**
     * 配信メルマガ削除トランザクション
     */
    public void txSmgDelete(SendMailMagazineDto smgDto){

    	//削除　※関連データはCASCADEで自動削除
    	this.sendMailMagazineDao.delete(smgDto);

    }

//************************************************************
//	配信メルマガ削除バッチ　ここまで　T.Anzawa
//************************************************************

//************************************************************
//	ステップメール削除バッチ　ここから ikemoto
//************************************************************
    /**
     * ステップメール削除バッチ
     */
    public void hmma00557Proc(){

		clog.info("[hmma00557Proc]--------------------ステップメール削除バッチ処理を開始します。 ");

		boolean warnFlg = false;	//警告発生フラグ

    	//起動制御パラメータ取得
    	final String procFlg = this.hmCommonLogic.getStrParam(null, null, "hmma00557.proc.flg");
    	if(PROC_END.equals(procFlg)){
    		//起動指示がない場合は処理終了
    		clog.info("[hmma00557Proc]--------------------ステップメール削除バッチ処理を終了します（起動指示なし）。 ");
    		return;
    	}

		//削除フラグ=trueのステップメール一覧を取得
    	final List<StepSendMailMagazineDto> smgDtoDelList = this.stepSendMailMagazineDao.selectByDelTarget();
    	//１配信メルマガずつ削除
    	int delCnt = 0;
    	for(StepSendMailMagazineDto smgDto : (List<StepSendMailMagazineDto>) smgDtoDelList){
    		//削除トランザクションをコール
        	try{
        		this.txStmgDelete(smgDto);
    		}catch(Exception e){
    			exceptionPrint(e);
    			clog.warn("[hmma00557Proc]例外発生[ステップメールCD=" + smgDto.getStmgNo() + "]");
    			warnFlg = true;
    			continue;
    		}
    		delCnt++;
			clog.info("[hmma00557Proc]ステップメール情報を削除しました[ステップメールCD=" + smgDto.getStmgNo() + "]");
    	}

   		clog.info("[hmma00557Proc]ステップメール削除完了[" + delCnt + "件削除]");

    	//会社フォルダ一覧の取得
		String companyDirPath;
		try {
			companyDirPath = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator + HmConst.COMPANY_FOLDER_NAME;
		} catch (IOException e1) {
    		clog.error("[hmma00557Proc]--------------------ステップメール削除バッチ処理を終了します（致命的エラー1）。 ");
    		return;
		}
		final File companydir = new File(companyDirPath);
		if(!companydir.exists()){
    		clog.error("[hmma00557Proc]--------------------ステップメール削除バッチ処理を終了します（致命的エラー2）。 ");
    		return;
		}
		final File[] companydirs = companydir.listFiles();

    	//会社フォルダでループ
		int delFolderCnt = 0;
    	for(int k=0; k<companydirs.length; k++){

        	//配信メルマガフォルダ一覧を取得
    		String smgDirPath = companyDirPath + File.separator + companydirs[k].getName() + File.separator + HmConst.SMG_STEP_FOLDER_NAME;
			final File smgdir = new File(smgDirPath);
			if(!smgdir.exists()){
				//ディレクトリが無ければcontinue;
				continue;
			}
			final File[] smgdirs = smgdir.listFiles();

			Integer companyCd = null;
			try{
				companyCd = Integer.valueOf(companydirs[k].getName());
			}catch(NumberFormatException e){
				//会社コードに変換できないフォルダはスキップ
				continue;
			}


    		//配信メルマガフォルダでループ
			for(int i=0; i<smgdirs.length; i++){
				if(!smgdirs[i].isDirectory()){
					continue;//フォルダでない場合はcontinue
				}

				Integer smgNo = null;
				try{
					smgNo = Integer.valueOf(smgdirs[i].getName());
				}catch(NumberFormatException e){
					//配信メルマガ番号に変換できないフォルダはスキップ
					continue;
				}

				//各配信メルマガフォルダパスの取得
				String smgOneDirPath = smgDirPath + File.separator + smgNo.toString();

				//配信メルマガフォルダに対応するDBレコードの取得
				final StepSendMailMagazineDto smgDto = this.stepSendMailMagazineDao.selectById(companyCd, smgNo);
				if(null == smgDto){
					//対応するDBレコードが無ければフォルダを削除
					try {
						GrFile.del(smgOneDirPath);
					} catch (IOException e) {
						//ログ出力して処理継続
						exceptionPrint(e);
						clog.warn("[hmma00557Proc]ステップメールフォルダ削除で例外発生[" + smgOneDirPath + "]");
						warnFlg = true;
						continue;
					}
					delFolderCnt++;
					clog.info("[hmma00557Proc]ステップメールフォルダ削除成功[" + smgOneDirPath + "]");
					continue;
				}
			}
    	}

   		clog.info("[hmma00557Proc]ステップメールフォルダクリーン完了[" + delFolderCnt + "フォルダ削除]");

		if(warnFlg){
    		clog.info("[hmma00557Proc]--------------------ステップメール削除バッチ処理を終了します（ワーニングあり）。 ");
    	}else{
    		clog.info("[hmma00557Proc]--------------------ステップメール削除バッチ処理を終了します（正常）。 ");
    	}
    	return;

    }

	/**
     * 配信メルマガ削除トランザクション
     */
    public void txStmgDelete(StepSendMailMagazineDto stmgDto){

    	//削除　※関連データはCASCADEで自動削除
    	this.stepSendMailMagazineDao.delete(stmgDto);

    }

//************************************************************
//	ステップメール削除バッチ　ここまで　ikemoto
//************************************************************

//************************************************************
//	ステップメール配信履歴削除バッチ　ここから ikemoto
//************************************************************
    /**
     * ステップメール配信履歴削除バッチ
     */
    public void hmma00558Proc(){

		clog.info("[hmma00558Proc]--------------------ステップメール配信履歴削除バッチ処理を開始します。 ");

    	//起動制御パラメータ取得
    	final String procFlg = this.hmCommonLogic.getStrParam(null, null, "hmma00558.proc.flg");
    	if(PROC_END.equals(procFlg)){
    		//起動指示がない場合は処理終了
    		clog.info("[hmma00558Proc]--------------------ステップメール配信履歴削除バッチ処理を終了します（起動指示なし）。 ");
    		return;
    	}

    	//誕生月メール以外を削除
    	//誕生月は月ごとに実行されるので配信時に前回履歴を消し、最新の履歴のみ残す
    	int cnt = 0;
    	cnt = this.stepSendMailMagazineHistoryDao.deleteAfter2weeksExceptBirthdayMail();
   		clog.info("[hmma00558Proc]step_send_mail_magazine_historyテーブル[" + cnt + "件削除]");

		clog.info("[hmma00558Proc]--------------------ステップメール配信履歴削除バッチ処理を終了します（正常）。 ");
    	return;

    }

//************************************************************
//	ステップメール配信履歴削除バッチ　ここまで　ikemoto
//************************************************************

//************************************************************
// ステップメール LiveMembersお知らせ 公開期限切れ削除バッチ　ここから shirokawa
//************************************************************
	/**
	 * ステップメール配信履歴削除バッチ
	 */
	public void hmma00570Proc(){

		clog.info("[hmma00570Proc]--------------------ステップメール LiveMembersお知らせ 公開期限切れ削除バッチ処理を開始します。 ");

		//起動制御パラメータ取得
		final String procFlg = this.hmCommonLogic.getStrParam(null, null, "hmma00570.proc.flg");
		if(PROC_END.equals(procFlg)){
			//起動指示がない場合は処理終了
			clog.info("[hmma00570Proc]--------------------ステップメール LiveMembersお知らせ 公開期限切れ削除バッチ処理を終了します（起動指示なし）。 ");
			return;
		}

		//誕生月メール以外を削除
		//誕生月は月ごとに実行されるので配信時に前回履歴を消し、最新の履歴のみ残す
		int cnt = 0;
		cnt = this.stepOshiraseDeliveryDao.delete30DaySelapsed();
		clog.info("[hmma00570Proc]step_oshirase_deliveryテーブル[" + cnt + "件削除]");

		clog.info("[hmma00570Proc]--------------------ステップメール LiveMembersお知らせ 公開期限切れ削除バッチ処理を終了します（正常）。 ");
		return;

	}

//************************************************************
// ステップメール LiveMembersお知らせ 公開期限切れ削除バッチ　ここまで shirokawa
//************************************************************

//************************************************************
//	メルマガテンプレート添付画像削除バッチ　ここから　T.Anzawa
//************************************************************
    /**
     * メルマガテンプレート添付画像削除バッチ
     */
    public void hmma00790Proc(){

		clog.info("[hmma00790Proc]--------------------メルマガテンプレート添付画像削除バッチ処理を開始します。 ");

		boolean warnFlg = false;	//警告発生フラグ

    	//起動制御パラメータ取得
    	final String procFlg = this.hmCommonLogic.getStrParam(null, null, "hmma00790.proc.flg");
    	if(PROC_END.equals(procFlg)){
    		//起動指示がない場合は処理終了
    		clog.info("[hmma00790Proc]--------------------メルマガテンプレート添付画像削除バッチ処理を終了します（起動指示なし）。 ");
    		return;
    	}

    	//会社フォルダ一覧の取得
		String companyDirPath;
		try {
			companyDirPath = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator + HmConst.COMPANY_FOLDER_NAME;
		} catch (IOException e1) {
    		clog.error("[hmma00790Proc]--------------------メルマガテンプレート添付画像削除バッチ処理を終了します（致命的エラー1）。 ");
    		return;
		}
		final File companydir = new File(companyDirPath);
		if(!companydir.exists()){
    		clog.error("[hmma00790Proc]--------------------メルマガテンプレート添付画像削除バッチ処理を終了します（致命的エラー2）。 ");
    		return;
		}
		final File[] companydirs = companydir.listFiles();

    	//会社フォルダでループ
    	for(int k=0; k<companydirs.length; k++){

        	//メルマガテンプレートフォルダ一覧を取得
    		String mgtDirPath = companyDirPath + File.separator + companydirs[k].getName() + File.separator + HmConst.MGT_FOLDER_NAME;
			final File mgtdir = new File(mgtDirPath);
			if(!mgtdir.exists()){
				//ディレクトリが無ければcontinue;
				continue;
			}
			final File[] mgtdirs = mgtdir.listFiles();

    		//メルマガテンプレートフォルダでループ
			for(int i=0; i<mgtdirs.length; i++){
				if(!mgtdirs[i].isDirectory()){
					continue;//フォルダでない場合はcontinue
				}

				Integer mgtNo = null;
				try{
					mgtNo = Integer.valueOf(mgtdirs[i].getName());
				}catch(NumberFormatException e){
					//メルマガテンプレート番号に変換できないフォルダ（無いはずだけど）はスキップ
					continue;
				}

				//メルマガテンプレート画像フォルダパスの取得
				String mgtImgDirPath = companyDirPath + File.separator + companydirs[k].getName() + File.separator + HmConst.MGT_FOLDER_NAME + File.separator + mgtNo.toString();

				//メルマガテンプレート画像フォルダに対応するDBレコードの取得
				final MgTemplateDto mgtDto = this.mgTemplateDao.selectById(mgtNo, null);
				if(null == mgtDto){
					//画像フォルダに対応するDBレコードが無ければ画像フォルダを削除
					try {
						GrFile.del(mgtImgDirPath);
					} catch (IOException e) {
						//ログ出力して処理継続
						exceptionPrint(e);
						clog.warn("[hmma00790Proc]テンプレート画像フォルダ削除で例外発生[" + mgtImgDirPath + "]");
						warnFlg = true;
						continue;
					}
					clog.info("[hmma00790Proc]テンプレート画像フォルダ削除成功[" + mgtImgDirPath + "]");
					continue;
				}

	    		//画像フォルダ内の画像一覧の取得
				final File dir = new File(mgtImgDirPath);
				final File[] imgfiles = dir.listFiles();
	    		//画像一覧でループ
				for(int j=0; j<imgfiles.length; j++){
	    			//DBのファイル名と違えば削除
					if(!GrFile.getFileName(imgfiles[j].getName()).equals(mgtDto.getMgtImage())){
						//2010/01/21 ikemoto 削除対象がフォルダになっていた場合にエラーがログにはかれていた。
						//削除対象はすべてテンプレートの画像フォルダ
						//しかし、削除対象とされているテンプレート自体は削除されていないので
						//削除対象がフォルダの場合は削除しないように変更。
						if (!imgfiles[j].isDirectory()) {
    						final boolean ret = imgfiles[j].delete();
    						if(ret){
    							clog.debug("[hmma00790Proc]画像ファイルを削除しました。(" + imgfiles[j].getAbsolutePath() + ")");
    						}else{
    							clog.warn("[hmma00790Proc]画像ファイルを削除失敗。(" + imgfiles[j].getAbsolutePath() + ")");	//処理は継続
    							warnFlg = true;
    						}
						}
					}
	    		}


			}
    	}

    	if(warnFlg){
    		clog.info("[hmma00790Proc]--------------------メルマガテンプレート添付画像削除バッチ処理を終了します（ワーニングあり）。 ");
    	}else{
    		clog.info("[hmma00790Proc]--------------------メルマガテンプレート添付画像削除バッチ処理を終了します（正常）。 ");
    	}
    	return;
    }


//************************************************************
//  メルマガテンプレート添付画像削除バッチ　ここまで T.Anzawa
//************************************************************

//************************************************************
//	メルマガ購読フォーム仮顧客クリーンバッチ　ここから　T.Anzawa
//************************************************************
    /**
     * メルマガ購読フォーム仮顧客クリーンバッチ
     * 仮登録から5日を経過したデータを削除する。
     * ※トランザクション
     */
    public void hmma00690Proc(){

		clog.info("[hmma00690Proc]--------------------メルマガ購読フォーム仮顧客クリーンバッチ処理を開始します。 ");

    	//起動制御パラメータ取得
    	final String procFlg = this.hmCommonLogic.getStrParam(null, null, "hmma00690.proc.flg");
    	if(PROC_END.equals(procFlg)){
    		//起動指示がない場合は処理終了
    		clog.info("[hmma00690Proc]--------------------メルマガ購読フォーム仮顧客クリーンバッチ処理を終了します（起動指示なし）。 ");
    		return;
    	}

    	//クリーン
    	int delCnt = this.mgKariKokyakuDao.deleteClean();

   		clog.info("[hmma00690Proc]メルマガ購読フォーム仮顧客削除完了[" + delCnt + "件削除]");
   		clog.info("[hmma00690Proc]--------------------メルマガ購読フォーム仮顧客クリーンバッチ処理を終了します（正常）。 ");

   		return;
    }
//************************************************************
//	メルマガ購読フォーム仮顧客クリーンバッチ　ここまで　T.Anzawa
//************************************************************

//************************************************************
//	アンケート削除バッチ　ここから　T.Anzawa
//************************************************************
    /**
     * アンケート削除バッチ
     * 削除フラグの立っているアンケートデータを削除する。
     */
    public void hmma01392Proc(){

		clog.info("[hmma01392Proc]--------------------アンケート削除バッチ処理を開始します。 ");

		boolean warnFlg = false;	//警告発生フラグ

    	//起動制御パラメータ取得
    	final String procFlg = this.hmCommonLogic.getStrParam(null, null, "hmma01392.proc.flg");
    	if(PROC_END.equals(procFlg)){
    		//起動指示がない場合は処理終了
    		clog.info("[hmma01392Proc]--------------------アンケート削除バッチ処理を終了します（起動指示なし）。 ");
    		return;
    	}

		//削除フラグが立っているアンケート一覧を取得
    	final List<EnqueteDto> enqDtoDelList = this.enqueteDao.selectByDelFlg(true);
    	//１アンケートずつ削除
    	int delCnt = 0;
    	for(EnqueteDto enqDto : (List<EnqueteDto>) enqDtoDelList){
    		//削除トランザクションをコール
        	try{
        		this.txEnqDelete(enqDto);
    		}catch(Exception e){
    			exceptionPrint(e);
    			clog.warn("[hmma01392Proc]例外発生[アンケート番号=" + enqDto.getEnqNo() + "]");
    			warnFlg = true;
    			continue;
    		}
    		delCnt++;
			clog.info("[hmma01392Proc]アンケート情報を削除しました[アンケート番号=" + enqDto.getEnqNo() + "]");
    	}

   		clog.info("[hmma01392Proc]アンケート削除完了[" + delCnt + "件削除]");

		if(warnFlg){
    		clog.info("[hmma01392Proc]--------------------アンケート削除バッチ処理を終了します（ワーニングあり）。 ");
    	}else{
    		clog.info("[hmma01392Proc]--------------------アンケート削除バッチ処理を終了します（正常）。 ");
    	}
    	return;

    }

    /**
     * アンケート削除トランザクション
     */
    public void txEnqDelete(EnqueteDto enqDto) throws IOException {

    	//削除　※関連データはCASCADEで自動削除
    	this.enqueteDao.delete(enqDto);
    	// アンケートデータフォルダー削除 09-07-11matuda
    	String path = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
		HmConst.COMPANY_FOLDER_NAME + File.separator +
		enqDto.getCompanyCd() + File.separator + HmConst.ENQ_FOLDER_NAME + File.separator +
		enqDto.getEnqNo() + File.separator;
    	GrFile.del(path);

    }

//************************************************************
//	アンケート削除バッチ　ここまで　T.Anzawa
//************************************************************

//************************************************************
//	POP一時ファイル削除バッチ　ここから　ikemoto
//************************************************************
    /**
     * POP一時ファイル削除バッチ
     */
    private void hmma01103Proc(){

		clog.info("[hmma01103Proc]--------------------POP一時ファイル削除バッチ処理を開始します。 ");

		boolean warnFlg = false;	//警告発生フラグ

    	//起動制御パラメータ取得
    	final String procFlg = this.hmCommonLogic.getStrParam(null, null, "hmma01103.proc.flg");
    	if(PROC_END.equals(procFlg)){
    		//起動指示がない場合は処理終了
    		clog.info("[hmma01103Proc]--------------------POP一時ファイル削除バッチ処理を終了します（起動指示なし）。 ");
    		return;
    	}

		//2日前日付の取得
		Date sysDate = GrDate.getSysDate();
		sysDate = GrDate.addDate(sysDate, -2);
		String dir;
		try {
			dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.POP_IMG_FOLDER_NAME + File.separator + "temp";
		} catch (IOException e1) {
    		clog.error("[hmma01103Proc]--------------------POP一時ファイル削除バッチ処理を終了します（致命的エラー1）。 ");
    		return;
		}
		//一時ファイルの削除
		List<File> tempDirList = GrFile.getFileListInDir(dir);
		if (tempDirList != null) {
    		for(File tempDir : (List<File>) tempDirList){
            	try{
        			String dirName = "20" + tempDir.getName().substring(0, 2);
        			dirName += "-" + tempDir.getName().substring(2, 4);
        			dirName += "-" + tempDir.getName().substring(4, 6);
        			Date dirDate = GrDate.strToDate(dirName);
        			//2日前に作成されたファイルならば削除
        			if (dirDate.compareTo(sysDate) < 0) {
        				GrFile.del(tempDir.getAbsolutePath());
        			}
        		}catch(Exception e){
        			exceptionPrint(e);
        			clog.warn("[hmma01103Proc]例外発生");
        			warnFlg = true;
        			continue;
        		}
    		}
		}
   		clog.info("[hmma01103Proc]POP一時ファイル削除バッチ完了");

		if(warnFlg){
    		clog.info("[hmma01103Proc]--------------------POP一時ファイル削除バッチ処理を終了します（ワーニングあり）。 ");
    	}else{
    		clog.info("[hmma01103Proc]--------------------POP一時ファイル削除バッチ処理を終了します（正常）。 ");
    	}
    	return;

    }

//************************************************************
//	POP一時ファイル削除バッチ　ここまで　ikemoto
//************************************************************

//************************************************************
//	アンケート集計一時ファイル削除バッチ　ここから　ikemoto
//************************************************************
    /**
     * アンケート集計一時ファイル削除バッチ
     */
    public void hmma01393Proc(){

		clog.info("[hmma01393Proc]--------------------アンケート集計一時ファイル削除バッチ処理を開始します。 ");

		boolean warnFlg = false;	//警告発生フラグ

    	//起動制御パラメータ取得
    	final String procFlg = this.hmCommonLogic.getStrParam(null, null, "hmma01393.proc.flg");
    	if(PROC_END.equals(procFlg)){
    		//起動指示がない場合は処理終了
    		clog.info("[hmma01393Proc]--------------------アンケート集計一時ファイル削除バッチ処理を終了します（起動指示なし）。 ");
    		return;
    	}

		//2日前日付の取得
		Date sysDate = GrDate.getSysDate();
		sysDate = GrDate.addDate(sysDate, -2);
		String dir;
		try {
			dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.ENQ_TOTAL_CHART_FOLDER_NAME + File.separator + "temp";
		} catch (IOException e1) {
    		clog.error("[hmma01393Proc]--------------------アンケート集計一時ファイル削除バッチ処理を終了します（致命的エラー1）。 ");
    		return;
		}
		//一時ファイルの削除
		List<File> tempDirList = GrFile.getFileListInDir(dir);
		if (tempDirList != null) {
    		for(File tempDir : (List<File>) tempDirList){
            	try{
        			String dirName = "20" + tempDir.getName().substring(0, 2);
        			dirName += "-" + tempDir.getName().substring(2, 4);
        			dirName += "-" + tempDir.getName().substring(4, 6);
        			Date dirDate = GrDate.strToDate(dirName);
        			//2日前に作成されたファイルならば削除
        			if (dirDate.compareTo(sysDate) < 0) {
        				GrFile.del(tempDir.getAbsolutePath());
        			}
        		}catch(Exception e){
        			exceptionPrint(e);
        			clog.warn("[hmma01393Proc]例外発生");
        			warnFlg = true;
        			continue;
        		}
    		}
		}
   		clog.info("[hmma01393Proc]アンケート集計一時ファイル削除バッチ完了");

		if(warnFlg){
    		clog.info("[hmma01393Proc]--------------------アンケート集計一時ファイル削除バッチ処理を終了します（ワーニングあり）。 ");
    	}else{
    		clog.info("[hmma01393Proc]--------------------アンケート集計一時ファイル削除バッチ処理を終了します（正常）。 ");
    	}
    	return;

    }

//************************************************************
//	アンケート集計一時ファイル削除バッチ　ここまで　ikemoto
//************************************************************


//************************************************************
//	ジョイントメールフォルダ削除バッチ　ここから　ootsubo
//************************************************************
    /**
     * ジョイントメールフォルダ削除バッチ
     */
	public void hmma01690Proc() throws Exception {

		clog.info("[hmma01690Proc]--------------------ジョイントメールフォルダ削除バッチ処理を開始します。 ");

		boolean warnFlg = false;	//警告発生フラグ

    	//起動制御パラメータ取得
    	final String procFlg = this.hmCommonLogic.getStrParam(null, null, "hmma01690.proc.flg");
    	if(PROC_END.equals(procFlg)){
    		//起動指示がない場合は処理終了
    		clog.info("[hmma01690Proc]--------------------ジョイントメールフォルダ削除バッチ処理を終了します（起動指示なし）。 ");
    		return;
    	}

    	//会社フォルダ一覧の取得
		String companyDirPath;
		try {
			companyDirPath = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator + HmConst.COMPANY_FOLDER_NAME;
		} catch (IOException e1) {
    		clog.error("[hmma01690Proc]--------------------ジョイントメールフォルダ削除バッチ処理を終了します（致命的エラー1）。 ");
    		return;
		}
		final File companydir = new File(companyDirPath);
		if(!companydir.exists()){
    		clog.error("[hmma01690Proc]--------------------ジョイントメールフォルダ削除バッチ処理を終了します（致命的エラー2）。 ");
    		return;
		}
		final File[] companydirs = companydir.listFiles();

    	//会社フォルダでループ
    	for(int k=0; k<companydirs.length; k++){

    		Integer companyCd = null;
			try{
				companyCd = Integer.valueOf(companydirs[k].getName());
			}catch(NumberFormatException e){
				//会社番号に変換できないフォルダはスキップ
				continue;
			}

        	//メールアプリフォルダ一覧を取得
    		String mpaDirPath = companyDirPath + File.separator + companyCd + File.separator + HmConst.MAIL_FOLDER_NAME;
			final File mpadir = new File(mpaDirPath);
			if(!mpadir.exists()){
				//ディレクトリが無ければcontinue;
				continue;
			}
			final File[] mpadirs = mpadir.listFiles();

    		//メールアプリフォルダでループ
			for(int i=0; i<mpadirs.length; i++){
				if(!mpadirs[i].isDirectory()){
					continue;//フォルダでない場合はcontinue
				}

				Integer mpaNo = null;
				try{
					mpaNo = Integer.valueOf(mpadirs[i].getName());
				}catch(NumberFormatException e){
					//メールアプリ番号に変換できないフォルダはスキップ
					//(同ディレクトリ内にメールテンプレート[mpt]フォルダが存在する)
					continue;
				}

				//ジョイントメールアプリフォルダパスの取得
				String mpaPath = mpaDirPath + File.separator + mpaNo;

				//メールアプリフォルダに対応するDBレコードの取得
				final MailProAppDto mpaDto = this.mailProAppDao.selectById( companyCd, mpaNo );
				// 10/12/22 ootsubo
				int rmdMpaDelCnt = this.receiptMailDataDao.selectCalcDelTargetCnt( companyCd, mpaNo, null );
				int smdMpaDelCnt = this.sendMailDataDao.selectCalcDelTargetCnt( companyCd, mpaNo, null );
				// 未計算の削除データがある場合はディレクトリ削除はしない。
				if( null == mpaDto || ( true == mpaDto.isMpaCompDelFlg() && 0 == rmdMpaDelCnt && 0 == smdMpaDelCnt ) ) {

					if( null != mpaDto && true == mpaDto.isMpaCompDelFlg() ) {
						this.mailProAppDao.delete( mpaDto );
					}

					//メールアプリに対応するDBレコードが無ければアプリフォルダを削除
					try {
						GrFile.del( mpaPath );
					} catch (IOException e) {
						//ログ出力して処理継続
						exceptionPrint(e);
						clog.warn("[hmma01690Proc]ジョイントメールアプリフォルダ削除で例外発生[" + mpaPath + "]");
						warnFlg = true;
						continue;
					}
					clog.info("[hmma01690Proc]ジョイントメールアプリフォルダ削除成功[" + mpaPath + "]");
					continue;
				}

		      	//メール保管フォルダ一覧を取得
				final File mpfdir = new File(mpaPath);
				if(!mpfdir.exists()){
					//ディレクトリが無ければcontinue;
					continue;
				}
				final File[] mpfdirs = mpfdir.listFiles();

	    		//メール保管フォルダでループ
				for(int j=0; j<mpfdirs.length; j++){
					if(!mpfdirs[j].isDirectory()){
						continue;//フォルダでない場合はcontinue
					}

					Integer mpfNo = null;
					try{
						mpfNo = Integer.valueOf(mpfdirs[j].getName());
					}catch(NumberFormatException e){
						//メールフォルダ番号に変換できないフォルダはスキップ
						continue;
					}

					//メール保管フォルダパスの取得
					String mpfPath = mpaPath + File.separator + mpfNo;

					//メール保管フォルダに対応するDBレコードの取得
					final MailProFolderDto mpfDto = this.mailProFolderDao.selectById( companyCd, mpaNo, mpfNo );
					// 10/12/22 ootsubo
					int rmdMpfDelCnt = this.receiptMailDataDao.selectCalcDelTargetCnt( companyCd, mpaNo, mpfNo );
					int smdMpfDelCnt = this.sendMailDataDao.selectCalcDelTargetCnt( companyCd, mpaNo, mpfNo );
					if( null == mpfDto || ( true == mpfDto.isMpfCompDelFlg() && 0 == rmdMpfDelCnt && 0 == smdMpfDelCnt ) ) {

						if( null != mpfDto && true == mpfDto.isMpfCompDelFlg() ) {
							this.mailProFolderDao.delete( mpfDto );
						}

						//メール保管フォルダに対応するDBレコードが無ければアプリフォルダを削除
						try {
							GrFile.del( mpfPath );
						} catch (IOException e) {
							//ログ出力して処理継続
							exceptionPrint(e);
							clog.warn("[hmma01690Proc]メール保管フォルダ削除で例外発生[" + mpfPath + "]");
							warnFlg = true;
							continue;
						}
						clog.info("[hmma01690Proc]メール保管フォルダ削除成功[" + mpfPath + "]");
						continue;
					}
				}
			}
    	}

    	if(warnFlg){
    		clog.info("[hmma01690Proc]--------------------ジョイントメールフォルダ削除バッチ処理を終了します（ワーニングあり）。 ");
    	}else{
    		clog.info("[hmma01690Proc]--------------------ジョイントメールフォルダ削除バッチ処理を終了します（正常）。 ");
    	}
    	return;
    }


//************************************************************
//  ジョイントメールフォルダ削除バッチ　ここまで ootsubo
//************************************************************

//************************************************************
//	ジョイントメールインポートファイル削除バッチ　ここから　ootsubo
//************************************************************
    /**
     * ジョイントメールインポートファイル削除バッチ
     */
	public void hmma01696Proc(){

		clog.info("[hmma01696Proc]--------------------ジョイントメールインポートファイル削除バッチ処理を開始します。 ");

		boolean warnFlg = false;	//警告発生フラグ

    	//起動制御パラメータ取得
    	final String procFlg = this.hmCommonLogic.getStrParam(null, null, "hmma01696.proc.flg");
    	if(PROC_END.equals(procFlg)){
    		//起動指示がない場合は処理終了
    		clog.info("[hmma01696Proc]--------------------ジョイントメールインポートファイル削除バッチ処理を終了します（起動指示なし）。 ");
    		return;
    	}

       	//会社フォルダ一覧の取得
		String companyDirPath;
		try {
			companyDirPath = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator + HmConst.COMPANY_FOLDER_NAME;
		} catch (IOException e1) {
    		clog.error("[hmma01696Proc]--------------------ジョイントメールインポートファイル削除バッチ処理を終了します（致命的エラー1）。 ");
    		return;
		}
		final File companydir = new File(companyDirPath);
		if(!companydir.exists()){
    		clog.error("[hmma01696Proc]--------------------ジョイントメールインポートファイル削除バッチ処理を終了します（致命的エラー2）。 ");
    		return;
		}
		final File[] companydirs = companydir.listFiles();

    	//会社フォルダでループ
    	for(int k=0; k<companydirs.length; k++){

			//メールデータ移行管理TBLを取得
    		MailDataTransitionDto mailDataTransitionDto = this.mailDataTransitionDao.selectById(Integer.valueOf(companydirs[k].getName()));
			if(null != mailDataTransitionDto && !GrStr.isBlank(mailDataTransitionDto.getMailImportFile())){
				//メールデータインポートフォルダパスの取得
				String mailImportDirPath = companyDirPath + File.separator + companydirs[k].getName() + File.separator + HmConst.MAIL_FOLDER_NAME + File.separator + HmConst.MAIL_IMPORT_FOLDER_NAME;
				//メールデータインポートフォルダ内のファイル一覧の取得
				final File mailImportDir = new File(mailImportDirPath);
				final File[] impcsvfiles = mailImportDir.listFiles();
	    		//ファイル一覧でループ
				for(int j=0; j<impcsvfiles.length; j++){
					//拡張子がCSVでなければcontinue
					if(false == GrFile.isCSVFile( impcsvfiles[j].getName() )) continue;

	    			//DBのCSVファイル名と違えば削除
					if(!GrFile.getFileName(impcsvfiles[j].getName()).equals(mailDataTransitionDto.getMailImportFile())){
						final boolean ret = impcsvfiles[j].delete();
						if(ret){
							clog.debug("[hmma01696Proc]インポートCSVファイルを削除しました。(" + impcsvfiles[j].getAbsolutePath() + ")");
						}else{
							clog.warn("[hmma01696Proc]インポートCSVファイルの削除失敗。(" + impcsvfiles[j].getAbsolutePath() + ")");	//処理は継続
							warnFlg = true;
						}
					}
	    		}
    		}
    	}


    	if(warnFlg){
    		clog.info("[hmma01696Proc]--------------------ジョイントメールインポートファイル削除バッチ処理を終了します（ワーニングあり）。 ");
    	}else{
    		clog.info("[hmma01696Proc]--------------------ジョイントメールインポートファイル削除バッチ処理を終了します（正常）。 ");
    	}
    	return;
    }
//************************************************************
//  ジョイントメールインポートファイル削除バッチ　ここまで ootsubo
//************************************************************


//************************************************************
//  ジョイントメールhtmlメール一時ファイル削除バッチ　ここから　ootsubo
//************************************************************
      /**
       * ジョイントメールhtmlメール一時ファイル削除バッチ
       */
      public void hmma01697Proc(){

  		clog.info("[hmma01697Proc]--------------------ジョイントメールhtmlメール一時ファイル削除バッチ処理を開始します。 ");

  		boolean warnFlg = false;	//警告発生フラグ

      	//起動制御パラメータ取得
      	final String procFlg = this.hmCommonLogic.getStrParam(null, null, "hmma01697.proc.flg");
      	if(PROC_END.equals(procFlg)){
      		//起動指示がない場合は処理終了
      		clog.info("[hmma01697Proc]--------------------ジョイントメールhtmlメール一時ファイル削除バッチ処理を終了します（起動指示なし）。 ");
      		return;
      	}

  		//2日前日付の取得
  		Date sysDate = GrDate.getSysDate();
  		sysDate = GrDate.addDate(sysDate, -2);
  		String coDir;
  		try {
  			//companyフォルダセット
  			coDir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
  				HmConst.COMPANY_FOLDER_NAME ;
  		} catch (IOException e1) {
      		clog.error("[hmma01697Proc]--------------------ジョイントメールhtmlメール一時ファイル削除バッチ処理を終了します（致命的エラー1）。 ");
      		return;
  		}
  		//一時ファイルの削除
  		List<File> coDirList = GrFile.getFileListInDir(coDir);
  		if (coDirList != null) {
  			for(File coCdDir : (List<File>) coDirList){

  				/******************** htmlメール内画像 一時保存ディレクトリ削除 ********************/
  				//会社フォルダー内ジョイントメール一時ファイルディレクトリ
  		  		String coMailTempDir= coDir+ File.separator + coCdDir.getName() + File.separator + HmConst.MAIL_FOLDER_NAME + File.separator + HmConst.TEMP_FOLDER_NAME ;
          		// 会社内ジョイントメールhtml添付フォルダー取得
          		List<File> coCdMailTempList = GrFile.getFileListInDir( coMailTempDir );
          		if( coCdMailTempList != null ){
              		for(File coCdMailTempDir : (List<File>) coCdMailTempList){
                      	try{
			          			String dirName = coCdMailTempDir.getName().substring(0, 4);
			          			dirName += "-" + coCdMailTempDir.getName().substring(4, 6);
			          			dirName += "-" + coCdMailTempDir.getName().substring(6, 8);
			          			Date dirDate = GrDate.strToDate(dirName);
			          			// 2日前に作成されたファイルならば削除
			          			if (dirDate.compareTo(sysDate) < 0) {
			          				GrFile.del(coCdMailTempDir.getAbsolutePath());
			          			}
			          		}catch(Exception e){
			          			exceptionPrint(e);
			          			clog.warn("[hmma01697Proc]例外発生");
			          			warnFlg = true;
			          			continue;
			          			}
                      		}
                      	}

          		/******************** htmlメール内画像 一時保存ディレクトリ削除（テンプレ） ********************/
 				//会社フォルダー内ジョイントメール一時ファイルディレクトリ
  		  		String coMailMptTempDir= coDir+ File.separator + coCdDir.getName() + File.separator + HmConst.MAIL_FOLDER_NAME + File.separator + HmConst.MPT_FOLDER_NAME+ File.separator + HmConst.TEMP_FOLDER_NAME ;
          		// 会社内ジョイントメールhtml添付フォルダー取得
          		List<File> coCdMailMptTempDirList = GrFile.getFileListInDir( coMailMptTempDir );
          		if( coCdMailMptTempDirList != null ){
              		for(File coCdEnqDir : (List<File>) coCdMailMptTempDirList){
                      	try{
			          			String dirName = coCdEnqDir.getName().substring(0, 4);
			          			dirName += "-" + coCdEnqDir.getName().substring(4, 6);
			          			dirName += "-" + coCdEnqDir.getName().substring(6, 8);
			          			Date dirDate = GrDate.strToDate(dirName);
			          			// 2日前に作成されたファイルならば削除
			          			if (dirDate.compareTo(sysDate) < 0) {
			          				GrFile.del(coCdEnqDir.getAbsolutePath());
			          			}
			          		}catch(Exception e){
			          			exceptionPrint(e);
			          			clog.warn("[hmma01697Proc]例外発生");
			          			warnFlg = true;
			          			continue;
			          			}
                      		}
                      	}
          		}
  		}

     	clog.info("[hmma01697Proc]ジョイントメールhtmlメール一時ファイル削除バッチ完了");

  		if(warnFlg){
      		clog.info("[hmma01697Proc]--------------------ジョイントメールhtmlメール一時ファイル削除バッチ処理を終了します（ワーニングあり）。 ");
      	}else{
      		clog.info("[hmma01697Proc]--------------------ジョイントメールhtmlメール一時ファイル削除バッチ処理を終了します（正常）。 ");
      	}
      	return;

      }
//************************************************************
//  ジョイントメールhtmlメール一時ファイル削除バッチ　ここまで　ootsubo
//************************************************************



//************************************************************
//	ジョイントメールテンプレートインポートファイル削除バッチ　ここから　ootsubo
//************************************************************
    /**
     * ジョイントメールテンプレートインポートファイル削除バッチ
     */
	public void hmma01681Proc(){

		clog.info("[hmma01681Proc]--------------------ジョイントメールテンプレートインポートファイル削除バッチ処理を開始します。 ");

		boolean warnFlg = false;	//警告発生フラグ

    	//起動制御パラメータ取得
    	final String procFlg = this.hmCommonLogic.getStrParam(null, null, "hmma01681.proc.flg");
    	if(PROC_END.equals(procFlg)){
    		//起動指示がない場合は処理終了
    		clog.info("[hmma01681Proc]--------------------ジョイントメールテンプレートインポートファイル削除バッチ処理を終了します（起動指示なし）。 ");
    		return;
    	}

       	//会社フォルダ一覧の取得
		String companyDirPath;
		try {
			companyDirPath = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator + HmConst.COMPANY_FOLDER_NAME;
		} catch (IOException e1) {
    		clog.error("[hmma01681Proc]--------------------ジョイントメールテンプレートインポートファイル削除バッチ処理を終了します（致命的エラー1）。 ");
    		return;
		}
		final File companydir = new File(companyDirPath);
		if(!companydir.exists()){
    		clog.error("[hmma01681Proc]--------------------ジョイントメールテンプレートインポートファイル削除バッチ処理を終了します（致命的エラー2）。 ");
    		return;
		}
		final File[] companydirs = companydir.listFiles();

    	//会社フォルダでループ
    	for(int k=0; k<companydirs.length; k++){

			//メールテンプレートデータ移行管理TBLを取得
    		MailTemplateDataTransitionDto mailTemplateDataTransitionDto = this.mailTemplateDataTransitionDao.selectById(Integer.valueOf(companydirs[k].getName()));
			if(null != mailTemplateDataTransitionDto && !GrStr.isBlank(mailTemplateDataTransitionDto.getMailTmpImportFile())){
				//メールテンプレートデータインポートフォルダパスの取得
				String mailImportDirPath =
					companyDirPath +
					File.separator +
					companydirs[k].getName() +
					File.separator +
					HmConst.MAIL_FOLDER_NAME +
					File.separator +
					HmConst.MPT_FOLDER_NAME +
					File.separator +
					HmConst.MAIL_TEMPLATE_IMPORT_FOLDER_NAME;
				//メールテンプレートデータインポートフォルダ内のファイル一覧の取得
				final File mailImportDir = new File(mailImportDirPath);
				final File[] impcsvfiles = mailImportDir.listFiles();
				if( null != impcsvfiles ) {
		    		//ファイル一覧でループ
					for(int j=0; j<impcsvfiles.length; j++){
						//拡張子がCSVでなければcontinue
						if(false == GrFile.isCSVFile( impcsvfiles[j].getName() )) continue;

		    			//DBのCSVファイル名と違えば削除
						if(!GrFile.getFileName(impcsvfiles[j].getName()).equals(mailTemplateDataTransitionDto.getMailTmpImportFile())){
							final boolean ret = impcsvfiles[j].delete();
							if(ret){
								clog.debug("[hmma01681Proc]インポートCSVファイルを削除しました。(" + impcsvfiles[j].getAbsolutePath() + ")");
							}else{
								clog.warn("[hmma01681Proc]インポートCSVファイルの削除失敗。(" + impcsvfiles[j].getAbsolutePath() + ")");	//処理は継続
								warnFlg = true;
							}
						}
		    		}
				}
    		}
    	}


    	if(warnFlg){
    		clog.info("[hmma01681Proc]--------------------ジョイントメールテンプレートインポートファイル削除バッチ処理を終了します（ワーニングあり）。 ");
    	}else{
    		clog.info("[hmma01681Proc]--------------------ジョイントメールテンプレートインポートファイル削除バッチ処理を終了します（正常）。 ");
    	}
    	return;
    }
//************************************************************
//  ジョイントメールテンプレートインポートファイル削除バッチ　ここまで ootsubo
//************************************************************


//************************************************************
//	販促ユーザインポートファイル削除バッチ　ここから　ootsubo
//************************************************************
    /**
     * 販促ユーザインポートファイル削除バッチ
     */
	public void hmma00192Proc(){

		clog.info("[hmma00192Proc]--------------------販促ユーザインポートファイル削除バッチ処理を開始します。 ");

		boolean warnFlg = false;	//警告発生フラグ

    	//起動制御パラメータ取得
    	final String procFlg = this.hmCommonLogic.getStrParam(null, null, "hmma00192.proc.flg");
    	if(PROC_END.equals(procFlg)){
    		//起動指示がない場合は処理終了
    		clog.info("[hmma00192Proc]--------------------販促ユーザインポートファイル削除バッチ処理を終了します（起動指示なし）。 ");
    		return;
    	}

       	//会社フォルダ一覧の取得
		String companyDirPath;
		try {
			companyDirPath = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator + HmConst.COMPANY_FOLDER_NAME;
		} catch (IOException e1) {
    		clog.error("[hmma00192Proc]--------------------販促ユーザインポートファイル削除バッチ処理を終了します（致命的エラー1）。 ");
    		return;
		}
		final File companydir = new File(companyDirPath);
		if(!companydir.exists()){
    		clog.error("[hmma00192Proc]--------------------販促ユーザインポートファイル削除バッチ処理を終了します（致命的エラー2）。 ");
    		return;
		}
		final File[] companydirs = companydir.listFiles();

    	//会社フォルダでループ
    	for(int k=0; k<companydirs.length; k++){

			//販促ユーザデータ移行管理TBLを取得
    		HaUserDataTransitionDto haUserDataTransitionDto = this.haUserDataTransitionDao.selectById(Integer.valueOf(companydirs[k].getName()));
			if(null != haUserDataTransitionDto && !GrStr.isBlank(haUserDataTransitionDto.getHaImportFile())){
				//販促ユーザデータインポートフォルダパスの取得
				String userImportDirPath = companyDirPath + File.separator + companydirs[k].getName() + File.separator + HmConst.USER_FOLDER_NAME + File.separator + HmConst.HAUSER_IMPORT_FOLDER_NAME;
				//販促ユーザデータインポートフォルダ内のファイル一覧の取得
				final File mailImportDir = new File(userImportDirPath);
				if( null == mailImportDir || null == mailImportDir.listFiles() ) {
					continue;
				}
				final File[] impcsvfiles = mailImportDir.listFiles();
	    		//ファイル一覧でループ
				for(int j=0; j<impcsvfiles.length; j++){
					//拡張子がCSVでなければcontinue
					if(false == GrFile.isCSVFile( impcsvfiles[j].getName() )) continue;

	    			//DBのCSVファイル名と違えば削除
					if(!GrFile.getFileName(impcsvfiles[j].getName()).equals(haUserDataTransitionDto.getHaImportFile())){
						final boolean ret = impcsvfiles[j].delete();
						if(ret){
							clog.debug("[hmma00192Proc]インポートCSVファイルを削除しました。(" + impcsvfiles[j].getAbsolutePath() + ")");
						}else{
							clog.warn("[hmma00192Proc]インポートCSVファイルを削除失敗。(" + impcsvfiles[j].getAbsolutePath() + ")");	//処理は継続
							warnFlg = true;
						}
					}
	    		}
    		}
    	}


    	if(warnFlg){
    		clog.info("[hmma00192Proc]--------------------販促ユーザインポートファイル削除バッチ処理を終了します（ワーニングあり）。 ");
    	}else{
    		clog.info("[hmma00192Proc]--------------------販促ユーザインポートファイル削除バッチ処理を終了します（正常）。 ");
    	}
    	return;
    }
//************************************************************
//  販促ユーザインポートファイル削除バッチ　ここまで ootsubo
//************************************************************

//************************************************************
//	商品管理関連ファイルクリーンバッチ　ここから　T.Anzawa
//************************************************************
    /**
     * 商品管理関連ファイルクリーンバッチ
     */
	public void hmma02492Proc(){

		clog.info("[hmma02492Proc]--------------------商品管理関連ファイルクリーンバッチ処理を開始します。 ");

		boolean warnFlg = false;	//警告発生フラグ

    	//起動制御パラメータ取得
    	final String procFlg = this.hmCommonLogic.getStrParam(null, null, "hmma02492.proc.flg");
    	if(PROC_END.equals(procFlg)){
    		//起動指示がない場合は処理終了
    		clog.info("[hmma02492Proc]--------------------商品管理関連ファイルクリーンバッチ処理を終了します（起動指示なし）。 ");
    		return;
    	}

    	//会社フォルダ一覧の取得
		String companyDirPath;
		try {
			companyDirPath = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator + HmConst.COMPANY_FOLDER_NAME;
		} catch (IOException e1) {
    		clog.error("[hmma02492Proc]--------------------商品管理関連ファイルクリーンバッチ処理を終了します（致命的エラー1）。 ");
    		return;
		}
		final File companydir = new File(companyDirPath);
		if(!companydir.exists()){
    		clog.error("[hmma02492Proc]--------------------商品管理関連ファイルクリーンバッチ処理を終了します（致命的エラー2）。 ");
    		return;
		}
		final File[] companydirs = companydir.listFiles();

    	//会社フォルダでループ
    	for(int k=0; k<companydirs.length; k++){

			//------------------------------------------------
			//　①商品情報インポートフォルダのクリーン
			//------------------------------------------------
			//商品情報移行管理TBLを取得
			GoodsDataTransitionDto gdtDto = this.goodsDataTransitionDao.selectById(Integer.valueOf(companydirs[k].getName()));
			if(null != gdtDto && !GrStr.isBlank(gdtDto.getGdtImportFile())){
				//商品情報インポートフォルダパスの取得
				String goodsImportDirPath = companyDirPath + File.separator + companydirs[k].getName() + File.separator + HmConst.GOODS_FOLDER_NAME + File.separator + HmConst.GOODS_IMPORT_FOLDER_NAME;
				//商品情報インポートフォルダ内のファイル一覧の取得
				final File gidir = new File(goodsImportDirPath);
				final File[] impcsvfiles = gidir.listFiles();
	    		//ファイル一覧でループ
				for(int j=0; j<impcsvfiles.length; j++){
					//拡張子がCSVでなければcontinue
					if(false == GrFile.isCSVFile( impcsvfiles[j].getName() )) continue;

	    			//DBのCSVファイル名と違えば削除
					if(!GrFile.getFileName(impcsvfiles[j].getName()).equals(gdtDto.getGdtImportFile())){
						final boolean ret = impcsvfiles[j].delete();
						if(ret){
							clog.debug("[hmma02492Proc]インポートCSVファイルを削除しました。(" + impcsvfiles[j].getAbsolutePath() + ")");
						}else{
							clog.warn("[hmma02492Proc]インポートCSVファイルを削除失敗。(" + impcsvfiles[j].getAbsolutePath() + ")");	//処理は継続
							warnFlg = true;
						}
					}
	    		}
    		}

        	//商品フォルダ一覧を取得
    		String goodsDirPath = companyDirPath + File.separator + companydirs[k].getName() + File.separator + HmConst.GOODS_FOLDER_NAME;
			final File goodsdir = new File(goodsDirPath);
			if(!goodsdir.exists()){
				//ディレクトリが無ければcontinue;
				continue;
			}
			final File[] goodsdirs = goodsdir.listFiles();

    		//商品フォルダでループ
			for(int i=0; i<goodsdirs.length; i++){
				if(!goodsdirs[i].isDirectory()){
					continue;//フォルダでない場合はcontinue
				}

				String goodsId = goodsdirs[i].getName();

				//商品IDにマッチしないフォルダはスキップ 09-09-03 商品ID：Integer→Stringに変更の為商品ホルダーの判断を正規表現に変更
				if( false == GrStr.isMatchRegularExpression( goodsId, HmConst.PATTERN_GOODS_ID) )continue;
//				try{
//					goodsId = goodsdirs[i].getName();
//				}catch(NumberFormatException e){
//					//商品IDに変換できないフォルダはスキップ
//					continue;
//				}

				//------------------------------------------------
				//　②商品IDフォルダのクリーン
				//------------------------------------------------
				//商品IDフォルダパスの取得
				String goodsIdDirPath = companyDirPath + File.separator + companydirs[k].getName() + File.separator + HmConst.GOODS_FOLDER_NAME + File.separator + goodsId;

				//商品IDフォルダに対応するDBレコードの取得
				final GoodsDto goodsDto = this.goodsDao.selectById(Integer.valueOf(companydirs[k].getName()), goodsId);
				if(null == goodsDto){
					//商品IDフォルダに対応するDBレコードが無ければフォルダを削除
					try {
						GrFile.del(goodsIdDirPath);
					} catch (IOException e) {
						//ログ出力して処理継続
						exceptionPrint(e);
						clog.warn("[hmma02492Proc]商品IDフォルダ削除で例外発生[" + goodsIdDirPath + "]");
						warnFlg = true;
						continue;
					}
					clog.info("[hmma02492Proc]商品IDフォルダ削除成功[" + goodsIdDirPath + "]");
					continue;
				}

				//------------------------------------------------
				//　③商品画像ファイルのクリーン
				//------------------------------------------------
				//商品ID画像フォルダパスの取得
				String goodsIdImgDirPath = companyDirPath + File.separator + companydirs[k].getName() + File.separator + HmConst.GOODS_FOLDER_NAME + File.separator + goodsId + File.separator + HmConst.GOODS_IMG_FOLDER_NAME;

				//商品ID画像フォルダ内の画像一覧の取得
				final File dir = new File(goodsIdImgDirPath);
				final File[] imgfiles = dir.listFiles();
	    		//商品画像一覧でループ
				for(int j=0; j<imgfiles.length; j++){
	    			//DBの画像ファイル名と違えば削除
					if(!GrFile.getFileName(imgfiles[j].getName()).equals(goodsDto.getGdsGoodsImage())){
						final boolean ret = imgfiles[j].delete();
						if(ret){
							clog.debug("[hmma02492Proc]商品ID画像ファイルを削除しました。(" + imgfiles[j].getAbsolutePath() + ")");
						}else{
							clog.warn("[hmma02492Proc]商品ID画像ファイルを削除失敗。(" + imgfiles[j].getAbsolutePath() + ")");	//処理は継続
							warnFlg = true;
						}
					}
	    		}


			}
    	}

    	if(warnFlg){
    		clog.info("[hmma02492Proc]--------------------商品管理関連ファイルクリーンバッチ処理を終了します（ワーニングあり）。 ");
    	}else{
    		clog.info("[hmma02492Proc]--------------------商品管理関連ファイルクリーンバッチ処理を終了します（正常）。 ");
    	}
    	return;
    }


//************************************************************
//  商品管理関連ファイルクリーンバッチ　ここまで T.Anzawa
//************************************************************

//  ************************************************************
//	営業分析 グラフ一時ファイル削除バッチ　ここから　ootsubo
//************************************************************
    /**
     * 営業分析 グラフ一時ファイル削除バッチ
     */
	public void hmma02290Proc(){

		clog.info("[hmma02290Proc]--------------------営業分析 グラフ一時ファイル削除バッチ処理を開始します。 ");

		boolean warnFlg = false;	//警告発生フラグ

    	//起動制御パラメータ取得
    	final String procFlg = this.hmCommonLogic.getStrParam(null, null, "hmma02290.proc.flg");
    	if(PROC_END.equals(procFlg)){
    		//起動指示がない場合は処理終了
    		clog.info("[hmma02290Proc]--------------------営業分析 グラフ一時ファイル削除バッチ処理を終了します（起動指示なし）。 ");
    		return;
    	}

		//2日前日付の取得
		Date sysDate = GrDate.getSysDate();
		sysDate = GrDate.addDate(sysDate, -2);
		String dir;
		try {
			dir =
				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
				File.separator +
				HmConst.ANALYZE_CHART_FOLDER_NAME +
				File.separator +
				"temp";
		} catch (IOException e1) {
    		clog.error("[hmma02290Proc]--------------------営業分析 グラフ一時ファイル削除バッチ処理を終了します（致命的エラー1）。 ");
    		return;
		}
		//一時ファイルの削除
		List<File> tempDirList = GrFile.getFileListInDir(dir);
		if (tempDirList != null) {
    		for(File tempDir : (List<File>) tempDirList){
            	try{
        			String dirName = "20" + tempDir.getName().substring(0, 2);
        			dirName += "-" + tempDir.getName().substring(2, 4);
        			dirName += "-" + tempDir.getName().substring(4, 6);
        			Date dirDate = GrDate.strToDate(dirName);
        			//2日前に作成されたファイルならば削除
        			if (dirDate.compareTo(sysDate) < 0) {
        				GrFile.del(tempDir.getAbsolutePath());
        			}
        		}catch(Exception e){
        			exceptionPrint(e);
        			clog.warn("[hmma02290Proc]例外発生");
        			warnFlg = true;
        			continue;
        		}
    		}
		}
   		clog.info("[hmma02290Proc]営業分析 グラフ一時ファイル削除バッチ完了");

		if(warnFlg){
    		clog.info("[hmma02290Proc]--------------------営業分析 グラフ一時ファイル削除バッチ処理を終了します（ワーニングあり）。 ");
    	}else{
    		clog.info("[hmma02290Proc]--------------------営業分析 グラフ一時ファイル削除バッチ処理を終了します（正常）。 ");
    	}
    	return;

    }

//************************************************************
//	営業分析 グラフ一時ファイル削除バッチ　ここまで　ootsubo
//************************************************************

//************************************************************
//	顧客年代設定バッチ　ここから　kakuta
//************************************************************
//    /**
//     * 顧客年代設定バッチ
//     */
//	public void hmma01710Proc(){
//
//		clog.info("[hmma01710Proc]--------------------顧客年代設定バッチ処理を開始します。 ");
//
//		boolean warnFlg = false;	//警告発生フラグ
//
//    	//起動制御パラメータ取得
//    	final String procFlg = this.hmCommonLogic.getStrParam(null, null, "hmma01710.proc.flg");
//    	if(PROC_END.equals(procFlg)){
//    		//起動指示がない場合は処理終了
//    		clog.info("[hmma01710Proc]--------------------営業分析 グラフ一時ファイル削除バッチ処理を終了します（起動指示なし）。 ");
//    		return;
//    	}
//
//		//顧客一覧を取得
//    	final List<KokyakuDto> kokyakuList = this.kokyakuDao.selectAll();
//    	int totalCount = 0;
//    	int updateCount = 0;
//    	for(KokyakuDto kokyakuDto : (List<KokyakuDto>) kokyakuList){
//        	try{
//        		String kyaNendai = this.getKyaNendai(kokyakuDto);
//        		if (kyaNendai != null) {
//	        		this.kokyakuDao.updateKyaNendai(kokyakuDto.getCompanyCd(), kokyakuDto.getKokyakuCd(), kyaNendai);
//	        		updateCount++;
////	    			clog.info("[hmma01710Proc]顧客を更新しました[顧客コード=" + kokyakuDto.getKokyakuCd() + "]");
//        		}
//    		}catch(Exception e){
//    			exceptionPrint(e);
//    			clog.warn("[hmma01710Proc]例外発生[顧客コード=" + kokyakuDto.getKokyakuCd() + "]");
//    			warnFlg = true;
//    			continue;
//    		}
//    		totalCount++;
//    	}
//
//   		clog.info("[hmma01710Proc]顧客年代設定完了[" + totalCount + "件中 " + updateCount + "件更新]");
//		if(warnFlg){
//    		clog.info("[hmma01710Proc]--------------------顧客年代設定バッチ処理を終了します（ワーニングあり）。 ");
//    	}else{
//    		clog.info("[hmma01710Proc]--------------------顧客年代設定バッチ処理を終了します（正常）。 ");
//    	}
//
//    	return;
//    }
//    /**
//     * 年代コード取得
//	 * @param 顧客データ
//	 * @return 年代コード
//	 */
//    private String getKyaNendai(KokyakuDto kokyakuDto){
//
//    	String kyaNendai = null;
//
//    	if ( kokyakuDto.getKyaBirthday() != null ) {
//
//        	//システム日付取得
//    		Date sysDate = GrDate.getSysDate();
//    		//年齢
//    		int nenrei = GrDate.getAgeFromBirthDay(kokyakuDto.getKyaBirthday(), sysDate);
//
//
//        	if (nenrei <= 14) {
//
//        		kyaNendai = "1";
//
//        	} else if (nenrei >= 15 & nenrei <= 19) {
//
//        		kyaNendai = "2";
//
//        	} else if (nenrei >= 20 & nenrei <= 29) {
//
//        		kyaNendai = "3";
//
//        	} else if (nenrei >= 30 & nenrei <= 45) {
//
//        		kyaNendai = "4";
//
//        	} else if (nenrei >= 46 & nenrei <= 65) {
//
//        		kyaNendai = "5";
//
//        	} else if (nenrei >= 66) {
//
//        		kyaNendai = "6";
//
//        	}
//    	}
//
//    	return kyaNendai;
//    }
//************************************************************
//	顧客年代設定バッチ　ここまで　kakuta
//************************************************************

//************************************************************
//	アンケート回答クーポン一時ファイル削除バッチ　ここから　matuda
//************************************************************
      /**
       * アンケート回答クーポン一時ファイル削除バッチ
       */
/*
      public void hmma01381Proc(){

  		clog.info("[hmma01381Proc]--------------------アンケート回答クーポン一時ファイル削除バッチ処理を開始します。 ");

  		boolean warnFlg = false;	//警告発生フラグ

      	//起動制御パラメータ取得
      	final String procFlg = this.hmCommonLogic.getStrParam(null, null, "hmma01381.proc.flg");
      	if(PROC_END.equals(procFlg)){
      		//起動指示がない場合は処理終了
      		clog.info("[hmma01381Proc]--------------------アンケート回答クーポン一時ファイル削除バッチ処理を終了します（起動指示なし）。 ");
      		return;
      	}

  		//2日前日付の取得
  		Date sysDate = GrDate.getSysDate();
  		sysDate = GrDate.addDate(sysDate, -2);
  		String coDir;
  		try {
  			//companyフォルダーセット
  			coDir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
  				HmConst.COMPANY_FOLDER_NAME ;
  		} catch (IOException e1) {
      		clog.error("[hmma01381Proc]--------------------アンケート回答クーポン一時ファイル削除バッチ処理を終了します（致命的エラー1）。 ");
      		return;
  		}
  		//一時ファイルの削除
  		List<File> coDirList = GrFile.getFileListInDir(coDir);
  		if (coDirList != null) {
  			for(File coCdDir : (List<File>) coDirList){
  				//会社フォルダー内アンケート一時ファイルディレクトリー
  		  		String coEnqDir= coDir+ File.separator + coCdDir.getName() + File.separator + HmConst.ENQ_FOLDER_NAME + File.separator + HmConst.TEMP_FOLDER_NAME ;

          		// 会社内のアンケート添付フォルダー取得
          		List<File> coCdEnqDirList = GrFile.getFileListInDir( coEnqDir );
          		if( coCdEnqDirList != null ){
              		for(File coCdEnqDir : (List<File>) coCdEnqDirList){
                      	try{
			          			String dirName = coCdEnqDir.getName().substring(0, 4);
			          			dirName += "-" + coCdEnqDir.getName().substring(4, 6);
			          			dirName += "-" + coCdEnqDir.getName().substring(6, 8);
			          			Date dirDate = GrDate.strToDate(dirName);
			          			// 2日前に作成されたファイルならば削除
			          			if (dirDate.compareTo(sysDate) < 0) {
			          				GrFile.del(coCdEnqDir.getAbsolutePath());
			          			}
			          		}catch(Exception e){
			          			exceptionPrint(e);
			          			clog.warn("[hmma01381Proc]例外発生");
			          			warnFlg = true;
			          			continue;
			          			}
                      		}
                      	}
          		}
  		}

     		clog.info("[hmma01381Proc]アンケート回答クーポン一時ファイル削除バッチ完了");

  		if(warnFlg){
      		clog.info("[hmma01381Proc]--------------------アンケート回答クーポン一時ファイル削除バッチ処理を終了します（ワーニングあり）。 ");
      	}else{
      		clog.info("[hmma01381Proc]--------------------アンケート回答クーポン一時ファイル削除バッチ処理を終了します（正常）。 ");
      	}
      	return;

      }
*/
//************************************************************
//	アンケート回答クーポン一時ファイル削除バッチ　ここまで　matuda
//************************************************************


//************************************************************
// クーポン一時ファイル削除バッチ　ここから　matuda
//************************************************************
          /**
           * クーポン一時ファイル削除バッチ
           */
          public void hmma00471Proc(){

      		clog.info("[hmma00471Proc]--------------------クーポン一時ファイル削除バッチ処理を開始します。 ");

      		boolean warnFlg = false;	//警告発生フラグ

          	//起動制御パラメータ取得
          	final String procFlg = this.hmCommonLogic.getStrParam(null, null, "hmma00471.proc.flg");
          	if(PROC_END.equals(procFlg)){
          		//起動指示がない場合は処理終了
          		clog.info("[hmma00471Proc]--------------------クーポン一時ファイル削除バッチ処理を終了します（起動指示なし）。 ");
          		return;
          	}

      		//2日前日付の取得
      		Date sysDate = GrDate.getSysDate();
      		sysDate = GrDate.addDate(sysDate, -2);
      		String coDir;
      		try {
      			//companyフォルダーセット
      			coDir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
      				HmConst.COMPANY_FOLDER_NAME ;
      		} catch (IOException e1) {
          		clog.error("[hmma00471Proc]--------------------クーポン一時ファイル削除バッチ処理を終了します（致命的エラー1）。 ");
          		return;
      		}
      		//一時ファイルの削除
      		List<File> coDirList = GrFile.getFileListInDir(coDir);
      		if (coDirList != null) {
      			for(File coCdDir : (List<File>) coDirList){
      				//会社フォルダー内一時ファイルディレクトリー
      		  		String coEnqDir= coDir+ File.separator + coCdDir.getName() + File.separator + HmConst.CT_FOLDER_NAME + File.separator + HmConst.TEMP_FOLDER_NAME ;

              		// 会社内フォルダー取得
              		List<File> coCdEnqDirList = GrFile.getFileListInDir( coEnqDir );
              		if( coCdEnqDirList != null ){
                  		for(File coCdEnqDir : (List<File>) coCdEnqDirList){
                          	try{
    			          			String dirName = coCdEnqDir.getName().substring(0, 4);
    			          			dirName += "-" + coCdEnqDir.getName().substring(4, 6);
    			          			dirName += "-" + coCdEnqDir.getName().substring(6, 8);
    			          			Date dirDate = GrDate.strToDate(dirName);
    			          			// 2日前に作成されたファイルならば削除
    			          			if (dirDate.compareTo(sysDate) < 0) {
    			          				GrFile.del(coCdEnqDir.getAbsolutePath());
    			          			}
    			          		}catch(Exception e){
    			          			exceptionPrint(e);
    			          			clog.warn("[hmma00471Proc]例外発生");
    			          			warnFlg = true;
    			          			continue;
    			          			}
                          		}
                          	}
              		}
      		}

         		clog.info("[hmma00471Proc]クーポン一時ファイル削除バッチ完了");

      		if(warnFlg){
          		clog.info("[hmma00471Proc]--------------------クーポン一時ファイル削除バッチ処理を終了します（ワーニングあり）。 ");
          	}else{
          		clog.info("[hmma00471Proc]--------------------クーポン一時ファイル削除バッチ処理を終了します（正常）。 ");
          	}
          	return;

          }

//************************************************************
//  クーポン画像一時ファイル削除バッチ　ここまで　matuda
//************************************************************

//************************************************************
// メルマガ配信htmlメール一時ファイル削除バッチ　ここから　ikemoto
//************************************************************
          /**
           * メルマガ配信htmlメール一時ファイル削除バッチ
           */
          public void hmma00500Proc(){

      		clog.info("[hmma00500Proc]--------------------メルマガ配信htmlメール一時ファイル削除バッチ処理を開始します。 ");

      		boolean warnFlg = false;	//警告発生フラグ

          	//起動制御パラメータ取得
          	final String procFlg = this.hmCommonLogic.getStrParam(null, null, "hmma00500.proc.flg");
          	if(PROC_END.equals(procFlg)){
          		//起動指示がない場合は処理終了
          		clog.info("[hmma00500Proc]--------------------メルマガ配信htmlメール一時ファイル削除バッチ処理を終了します（起動指示なし）。 ");
          		return;
          	}

      		//2日前日付の取得
      		Date sysDate = GrDate.getSysDate();
      		sysDate = GrDate.addDate(sysDate, -2);
      		String coDir;
      		try {
      			//companyフォルダーセット
      			coDir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
      				HmConst.COMPANY_FOLDER_NAME ;
      		} catch (IOException e1) {
          		clog.error("[hmma00500Proc]--------------------メルマガ配信htmlメール一時ファイル削除バッチ処理を終了します（致命的エラー1）。 ");
          		return;
      		}
      		//一時ファイルの削除
      		List<File> coDirList = GrFile.getFileListInDir(coDir);
      		if (coDirList != null) {
      			for(File coCdDir : (List<File>) coDirList){
      				//会社フォルダー内メルマガ一時ファイルディレクトリー
      		  		String coEnqDir= coDir+ File.separator + coCdDir.getName() + File.separator + HmConst.SMG_FOLDER_NAME + File.separator + HmConst.TEMP_FOLDER_NAME ;

              		// 会社内メルマガ添付フォルダー取得
              		List<File> coCdEnqDirList = GrFile.getFileListInDir( coEnqDir );
              		if( coCdEnqDirList != null ){
                  		for(File coCdEnqDir : (List<File>) coCdEnqDirList){
                          	try{
    			          			String dirName = coCdEnqDir.getName().substring(0, 4);
    			          			dirName += "-" + coCdEnqDir.getName().substring(4, 6);
    			          			dirName += "-" + coCdEnqDir.getName().substring(6, 8);
    			          			Date dirDate = GrDate.strToDate(dirName);
    			          			// 2日前に作成されたファイルならば削除
    			          			if (dirDate.compareTo(sysDate) < 0) {
    			          				GrFile.del(coCdEnqDir.getAbsolutePath());
    			          			}
    			          		}catch(Exception e){
    			          			exceptionPrint(e);
    			          			clog.warn("[hmma00500Proc]例外発生");
    			          			warnFlg = true;
    			          			continue;
    			          			}
                          		}
                          	}
              		}
      		}

         		clog.info("[hmma00500Proc]メルマガ配信htmlメール一時ファイル削除バッチ完了");

      		if(warnFlg){
          		clog.info("[hmma00500Proc]--------------------メルマガ配信htmlメール一時ファイル削除バッチ処理を終了します（ワーニングあり）。 ");
          	}else{
          		clog.info("[hmma00500Proc]--------------------メルマガ配信htmlメール一時ファイル削除バッチ処理を終了します（正常）。 ");
          	}
          	return;

          }

//************************************************************
//  メルマガ配信htmlメール一時ファイル削除バッチ　ここまで　ikemoto
//************************************************************

//************************************************************
// ステップメールhtmlメール一時ファイル削除バッチ　ここから　ikemoto
//************************************************************
          /**
           * ステップメールhtmlメール一時ファイル削除バッチ
           */
          public void hmma00501Proc(){

      		clog.info("[hmma00501Proc]--------------------ステップメールhtmlメール一時ファイル削除バッチ処理を開始します。 ");

      		boolean warnFlg = false;	//警告発生フラグ

          	//起動制御パラメータ取得
          	final String procFlg = this.hmCommonLogic.getStrParam(null, null, "hmma00501.proc.flg");
          	if(PROC_END.equals(procFlg)){
          		//起動指示がない場合は処理終了
          		clog.info("[hmma00501Proc]--------------------ステップメールhtmlメール一時ファイル削除バッチ処理を終了します（起動指示なし）。 ");
          		return;
          	}

      		//2日前日付の取得
      		Date sysDate = GrDate.getSysDate();
      		sysDate = GrDate.addDate(sysDate, -2);
      		String coDir;
      		try {
      			//companyフォルダーセット
      			coDir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
      				HmConst.COMPANY_FOLDER_NAME ;
      		} catch (IOException e1) {
          		clog.error("[hmma00501Proc]--------------------ステップメールhtmlメール一時ファイル削除バッチ処理を終了します（致命的エラー1）。 ");
          		return;
      		}
      		//一時ファイルの削除
      		List<File> coDirList = GrFile.getFileListInDir(coDir);
      		if (coDirList != null) {
      			for(File coCdDir : (List<File>) coDirList){
      				//会社フォルダー内メルマガ一時ファイルディレクトリー
      		  		String coEnqDir= coDir+ File.separator + coCdDir.getName() + File.separator + HmConst.SMG_STEP_FOLDER_NAME + File.separator + HmConst.TEMP_FOLDER_NAME ;

              		// 会社内メルマガ添付フォルダー取得
              		List<File> coCdEnqDirList = GrFile.getFileListInDir( coEnqDir );
              		if( coCdEnqDirList != null ){
                  		for(File coCdEnqDir : (List<File>) coCdEnqDirList){
                          	try{
    			          			String dirName = coCdEnqDir.getName().substring(0, 4);
    			          			dirName += "-" + coCdEnqDir.getName().substring(4, 6);
    			          			dirName += "-" + coCdEnqDir.getName().substring(6, 8);
    			          			Date dirDate = GrDate.strToDate(dirName);
    			          			// 2日前に作成されたファイルならば削除
    			          			if (dirDate.compareTo(sysDate) < 0) {
    			          				GrFile.del(coCdEnqDir.getAbsolutePath());
    			          			}
    			          		}catch(Exception e){
    			          			exceptionPrint(e);
    			          			clog.warn("[hmma00501Proc]例外発生");
    			          			warnFlg = true;
    			          			continue;
    			          			}
                          		}
                          	}
              		}
      		}

         		clog.info("[hmma00501Proc]ステップメールhtmlメール一時ファイル削除バッチ完了");

      		if(warnFlg){
          		clog.info("[hmma00501Proc]--------------------ステップメールhtmlメール一時ファイル削除バッチ処理を終了します（ワーニングあり）。 ");
          	}else{
          		clog.info("[hmma00501Proc]--------------------ステップメールhtmlメール一時ファイル削除バッチ処理を終了します（正常）。 ");
          	}
          	return;

          }

//************************************************************
//  ステップメールhtmlメール一時ファイル削除バッチ　ここまで　ikemoto
//************************************************************

//************************************************************
// メルマガテンプレートhtmlメール一時ファイル削除バッチ　ここから　ikemoto
//************************************************************
          /**
           * メルマガテンプレートhtmlメール一時ファイル削除バッチ
           */
          public void hmma00700Proc(){

      		clog.info("[hmma00700Proc]--------------------メルマガテンプレートhtmlメール一時ファイル削除バッチ処理を開始します。 ");

      		boolean warnFlg = false;	//警告発生フラグ

          	//起動制御パラメータ取得
          	final String procFlg = this.hmCommonLogic.getStrParam(null, null, "hmma00700.proc.flg");
          	if(PROC_END.equals(procFlg)){
          		//起動指示がない場合は処理終了
          		clog.info("[hmma00700Proc]--------------------メルマガテンプレートhtmlメール一時ファイル削除バッチ処理を終了します（起動指示なし）。 ");
          		return;
          	}

      		//2日前日付の取得
      		Date sysDate = GrDate.getSysDate();
      		sysDate = GrDate.addDate(sysDate, -2);
      		String coDir;
      		try {
      			//companyフォルダーセット
      			coDir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
      				HmConst.COMPANY_FOLDER_NAME ;
      		} catch (IOException e1) {
          		clog.error("[hmma00700Proc]--------------------メルマガテンプレートhtmlメール一時ファイル削除バッチ処理を終了します（致命的エラー1）。 ");
          		return;
      		}
      		//一時ファイルの削除
      		List<File> coDirList = GrFile.getFileListInDir(coDir);
      		if (coDirList != null) {
      			for(File coCdDir : (List<File>) coDirList){
      				//会社フォルダー内メルマガ一時ファイルディレクトリー
      		  		String coEnqDir= coDir+ File.separator + coCdDir.getName() + File.separator + HmConst.MGT_FOLDER_NAME + File.separator + HmConst.TEMP_FOLDER_NAME ;

              		// 会社内メルマガ添付フォルダー取得
              		List<File> coCdEnqDirList = GrFile.getFileListInDir( coEnqDir );
              		if( coCdEnqDirList != null ){
                  		for(File coCdEnqDir : (List<File>) coCdEnqDirList){
                          	try{
    			          			String dirName = coCdEnqDir.getName().substring(0, 4);
    			          			dirName += "-" + coCdEnqDir.getName().substring(4, 6);
    			          			dirName += "-" + coCdEnqDir.getName().substring(6, 8);
    			          			Date dirDate = GrDate.strToDate(dirName);
    			          			// 2日前に作成されたファイルならば削除
    			          			if (dirDate.compareTo(sysDate) < 0) {
    			          				GrFile.del(coCdEnqDir.getAbsolutePath());
    			          			}
    			          		}catch(Exception e){
    			          			exceptionPrint(e);
    			          			clog.warn("[hmma00700Proc]例外発生");
    			          			warnFlg = true;
    			          			continue;
    			          			}
                          		}
                          	}
              		}
      		}

         		clog.info("[hmma00700Proc]メルマガテンプレートhtmlメール一時ファイル削除バッチ完了");

      		if(warnFlg){
          		clog.info("[hmma00700Proc]--------------------メルマガテンプレートhtmlメール一時ファイル削除バッチ処理を終了します（ワーニングあり）。 ");
          	}else{
          		clog.info("[hmma00700Proc]--------------------メルマガテンプレートhtmlメール一時ファイル削除バッチ処理を終了します（正常）。 ");
          	}
          	return;

          }

//************************************************************
//  メルマガテンプレートhtmlメール一時ファイル削除バッチ　ここまで　ikemoto
//************************************************************

//************************************************************
//  レシート設定ショップロゴ一時ファイル削除バッチ　ここから　shirokawa
//************************************************************
          /**
           * レシート設定ショップロゴ一時ファイル削除バッチ
           */
          public void hmma09001Proc(){

        	  clog.info("[hmma09001Proc]--------------------レシート設定ショップロゴ一時ファイル削除バッチ処理を開始します。 ");

        	  boolean warnFlg = false;	//警告発生フラグ

        	  //起動制御パラメータ取得
        	  final String procFlg = this.hmCommonLogic.getStrParam(null, null, "hmma09001.proc.flg");
        	  if(PROC_END.equals(procFlg)){
        		  //起動指示がない場合は処理終了
        		  clog.info("[hmma09001Proc]--------------------レシート設定ショップロゴ一時ファイル削除バッチ処理を終了します（起動指示なし）。 ");
        		  return;
        	  }

        	  //2日前日付の取得
        	  Date sysDate = GrDate.getSysDate();
        	  sysDate = GrDate.addDate(sysDate, -2);
        	  String coDir;
        	  try {
        		  //companyフォルダーセット
        		  coDir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
        		  HmConst.COMPANY_FOLDER_NAME ;
        	  } catch (IOException e1) {
        		  clog.error("[hmma09001Proc]--------------------レシート設定ショップロゴ一時ファイル削除バッチ処理を終了します（致命的エラー1）。 ");
        		  return;
        	  }
        	  //一時ファイルの削除
        	  List<File> coDirList = GrFile.getFileListInDir(coDir);
        	  if (coDirList != null) {
        		  for(File coCdDir : (List<File>) coDirList){
        			  //レシート設定ショップロゴ一時ファイルディレクトリー
        			  String coEnqDir= coDir+ File.separator + coCdDir.getName() + File.separator + HmConst.POS_FOLDER_NAME + File.separator + HmConst.POS_RECEIPT_FOLDER_NAME + File.separator + HmConst.TEMP_FOLDER_NAME ;

        			  //レシート設定ショップロゴ一時ファイルフォルダー取得
        			  List<File> coCdEnqDirList = GrFile.getFileListInDir( coEnqDir );
        			  if( coCdEnqDirList != null ){
        				  for(File coCdEnqDir : (List<File>) coCdEnqDirList){
        					  try{
        						  Date dirDate = new Date(coCdEnqDir.lastModified());
        						  // 2日前に作成されたファイルならば削除
        						  if (dirDate.compareTo(sysDate) < 0) {
        							  GrFile.del(coCdEnqDir.getAbsolutePath());
        						  }
        					  }catch(Exception e){
        						  exceptionPrint(e);
        						  clog.warn("[hmma09001Proc]例外発生");
        						  warnFlg = true;
        						  continue;
        					  }
        				  }
        			  }
        		  }
        	  }

        	  clog.info("[hmma09001Proc]レシート設定ショップロゴ一時ファイル削除バッチ完了");

        	  if(warnFlg){
        		  clog.info("[hmma09001Proc]--------------------レシート設定ショップロゴ一時ファイル削除バッチ処理を終了します（ワーニングあり）。 ");
        	  }else{
        		  clog.info("[hmma09001Proc]--------------------レシート設定ショップロゴ一時ファイル削除バッチ処理を終了します（正常）。 ");
        	  }
        	  return;

          }

//************************************************************
//  レシート設定ショップロゴ一時ファイル削除バッチ　ここまで　shirokawa
//************************************************************

//************************************************************
//  ニュースレターhtmlメール一時ファイル削除バッチ　ここから　shirokawa
//************************************************************
	/**
	 * ニュースレターhtmlメール一時ファイル削除バッチ
	 */
	public void hmma02601Proc(){

		clog.info("[hmma02601Proc]--------------------ニュースレターhtmlメール一時ファイル削除バッチ処理を開始します。 ");

		boolean warnFlg = false;	//警告発生フラグ

		//起動制御パラメータ取得
		final String procFlg = this.hmCommonLogic.getStrParam(null, null, "hmma02601.proc.flg");
		if(PROC_END.equals(procFlg)){
			//起動指示がない場合は処理終了
			clog.info("[hmma02601Proc]--------------------ニュースレターhtmlメール一時ファイル削除バッチ処理を終了します（起動指示なし）。 ");
			return;
		}

		//2日前日付の取得
		Date sysDate = GrDate.getSysDate();
		sysDate = GrDate.addDate(sysDate, -2);
		String coDir;
		try {
			//companyフォルダーセット
			coDir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
					HmConst.COMPANY_FOLDER_NAME ;
		} catch (IOException e1) {
			clog.error("[hmma02601Proc]--------------------ニュースレターhtmlメール一時ファイル削除バッチ処理を終了します（致命的エラー1）。 ");
			return;
		}
		//一時ファイルの削除
		List<File> coDirList = GrFile.getFileListInDir(coDir);
		if (coDirList != null) {
			for(File coCdDir : (List<File>) coDirList){
				//会社フォルダー内ニュースレター一時ファイルディレクトリー
				String coEnqDir = coDir+ File.separator + coCdDir.getName() + File.separator + HmConst.NL_FOLDER_NAME + File.separator + HmConst.TEMP_FOLDER_NAME ;

				//会社内ニュースレター添付フォルダー取得
				List<File> coCdEnqDirList = GrFile.getFileListInDir( coEnqDir );
				if( coCdEnqDirList != null ){
					for(File coCdEnqDir : (List<File>) coCdEnqDirList){
						try{
							String dirName = coCdEnqDir.getName().substring(0, 4);
							dirName += "-" + coCdEnqDir.getName().substring(4, 6);
							dirName += "-" + coCdEnqDir.getName().substring(6, 8);
							Date dirDate = GrDate.strToDate(dirName);
							// 2日前に作成されたファイルならば削除
							if (dirDate.compareTo(sysDate) < 0) {
								GrFile.del(coCdEnqDir.getAbsolutePath());
							}
						}catch(Exception e){
							exceptionPrint(e);
							clog.warn("[hmma02601Proc]例外発生");
							warnFlg = true;
							continue;
						}
					}
				}
			}
		}
		clog.info("[hmma02601Proc]ニュースレターhtmlメール一時ファイル削除バッチ完了");
		if(warnFlg){
			clog.info("[hmma02601Proc]--------------------ニュースレターhtmlメール一時ファイル削除バッチ処理を終了します（ワーニングあり）。 ");
		}else{
			clog.info("[hmma02601Proc]--------------------ニュースレターhtmlメール一時ファイル削除バッチ処理を終了します（正常）。 ");
		}
		return;
	}

//************************************************************
//  ニュースレターhtmlメール一時ファイル削除バッチ　ここまで　shirokawa
//************************************************************

//************************************************************
//  ニュースレターダイナミックタスク登録バッチ　ここから　shirokawa
//************************************************************
	/**
	 * ニュースレターダイナミックタスク登録バッチ
	 */
	public void hmma02602Proc(){
		clog.info("[hmma02602Proc]--------------------ニュースレターダイナミックタスク登録バッチ処理を開始します。 ");
		boolean warnFlg = false;	//警告発生フラグ
		//起動制御パラメータ取得
		final String procFlg = this.hmCommonLogic.getStrParam(null, null, "hmma02602.proc.flg");
		if(PROC_END.equals(procFlg)){
			//起動指示がない場合は処理終了
			clog.info("[hmma02602Proc]--------------------ニュースレターダイナミックタスク登録バッチ処理を終了します（起動指示なし）。 ");
			return;
		}

		//ダイナミックタスク情報の取得
		List<DynamicTaskDto> dtList = this.dynamicTaskDao.selectByFunctionId(DTASK_NL_FID);

		//ニュースレターTBLの１件ごと処理を行う
		final List<NewsLetterDto> nlList = this.newsLetterDao.selectAllNotDemo();
		for(NewsLetterDto nlDto : (List<NewsLetterDto>) nlList){
			//有効になっていないニュースレターは送信しない
			if(!nlDto.isNlActive()) continue;

			//配信フラグ
			boolean sendFlg = false;

			try{
				//明日の日付を取得
				Date tomorrowDate = GrDate.addDate(GrDate.getSysDate(), 1);
				//自動マーケティング取得
				NewsLetterPeriodDto amDto = this.newsLetterPeriodDao.selectById(nlDto.getTenpoGroupNo());

				//自動マーケティング期間が設定されていない場合は、ニュースレターを送信しない
				if(amDto == null || amDto.getPsmNewsLetterStart() == null || amDto.getPsmNewsLetterEnd() == null)continue;

				//自動マーケティング期間でない場合、ニュースレターは送信しない
				Integer tDay = new Integer(GrDate.timestampToStr(GrDate.dateToTimestamp(tomorrowDate), "yyyyMMdd"));
				Integer fromDay = new Integer(GrDate.timestampToStr(amDto.getPsmNewsLetterStart(), "yyyyMMdd"));
				Integer toDay = new Integer(GrDate.timestampToStr(amDto.getPsmNewsLetterEnd(), "yyyyMMdd"));
				if(!(fromDay <= tDay && tDay <= toDay)) continue;

				//明日の年を取得
				Integer tomorrowYear = Integer.parseInt(tomorrowDate.toString().substring(0, 4));
				//明日の月を取得
				Integer tomorrowMonth = Integer.parseInt(tomorrowDate.toString().substring(5, 7));
				//明日の日を取得
				Integer tomorrowDay = Integer.parseInt(tomorrowDate.toString().substring(8, 10));

				//明日の月に対する月末日を取得
				Integer monthEndDay = GrDate.monthEndDayByDate(tomorrowDate);

				//月末フラグ
				boolean monthEndDayFlg;
				//明日が月末かどうかでフラグを設定する
				if(tomorrowDay == monthEndDay){
					monthEndDayFlg = true;
				}else{
					monthEndDayFlg = false;
				}

				//配信日を取得
				Integer nlSendDay = Integer.parseInt(nlDto.getNlSendDay());
				//配信区分から配信間隔を設定
				Integer nlSendInterval;
				if(nlDto.getNlSendKbn().equals("1")){
					//毎月
					nlSendInterval = 1;
				}else if(nlDto.getNlSendKbn().equals("2")){
					//3ヵ月毎
					nlSendInterval = 3;
				}else if(nlDto.getNlSendKbn().equals("3")){
					//半年毎
					nlSendInterval = 6;
				}else{
					//不正値
					clog.warn("[hmma02602Proc]ニュースレターダイナミックタスク登録バッチでデータエラー発生[ニュースレターNo=" + nlDto.getNlNo() + " , 配信日時-区分=" + nlDto.getNlSendKbn() + "]");
					warnFlg = true;
					continue;
				}

				//基準日から月を取り出す
				Integer nlSendBasicMonth = Integer.parseInt(nlDto.getNlSendBasicDate().toString().substring(5, 7));
				//年の一番初め配信月に基準月を調整する
				for(; nlSendInterval < nlSendBasicMonth ; nlSendBasicMonth -= nlSendInterval);
				//基準月に配信間隔を足していき今月が配信月か調べる
				for(; tomorrowMonth >= nlSendBasicMonth ; nlSendBasicMonth += nlSendInterval){
					//今月配信の場合
					if(tomorrowMonth == nlSendBasicMonth){
						//明日配信の場合（月末の場合、明日以降の日も含める）
						if((nlSendDay == tomorrowDay && !monthEndDayFlg) || (nlSendDay >= tomorrowDay && monthEndDayFlg)){
							//配信フラグ
							sendFlg = true;

							//配信日時の設定
							Calendar nlSendDateCal = Calendar.getInstance();
							nlSendDateCal.set(tomorrowYear, tomorrowMonth-1, tomorrowDay, Integer.parseInt(nlDto.getNlSendHour()), Integer.parseInt(nlDto.getNlSendMin()));

							//２重登録防止チェック
							for(DynamicTaskDto dtDto : (List<DynamicTaskDto>) dtList) {
								if(nlDto.getCompanyCd().toString().equals(dtDto.getDtParam1()) &&
										nlDto.getRfgCd().toString().equals(dtDto.getDtParam2()) &&
										nlDto.getNlNo().toString().equals(dtDto.getDtParam3()) &&
										nlDto.getTenpoGroupNo().toString().equals(dtDto.getDtParam4()) &&
										GrDate.dateToStr(nlSendDateCal.getTime(), "yyyy/MM/dd HH:mm").equals(dtDto.getDtSpecifiedTime())){
									//同じデータが存在するので配信フラグをfalseにする
									sendFlg = false;
								}
							}

							if(sendFlg){
								//ニュースレター配信タスクの登録
								List<String> dtParamList = new ArrayList<String>();
								dtParamList.add(nlDto.getCompanyCd().toString());	//会社コード
								dtParamList.add(nlDto.getRfgCd().toString());	//RFMグループ番号
								dtParamList.add(nlDto.getNlNo().toString());	//ニュースレター番号
								dtParamList.add(nlDto.getTenpoGroupNo().toString());//店舗グループNO

								//日時指定起動
								this.hmDynamicTaskLogic.registTimerBootDTask(
										DTASK_NL_FID, nlDto.getCompanyCd(),
										GrDate.dateToStr(nlSendDateCal.getTime(), "yyyy/MM/dd HH:mm"),
										null, dtParamList, HmConst.BATCH_SYSTEM_USERID);
							}
						}
					}
				}
			}catch(Exception e){
				exceptionPrint(e);
				clog.warn("[hmma02602Proc]ニュースレターダイナミックタスク登録バッチで例外発生[ニュースレターNo=" + nlDto.getNlNo() + "]");
				warnFlg = true;
				continue;
			}

		}
		if(warnFlg){
			clog.info("[hmma02602Proc]--------------------ニュースレターダイナミックタスク登録バッチ処理を終了します（ワーニングあり）。 ");
		}else{
			clog.info("[hmma02602Proc]--------------------ニュースレターダイナミックタスク登録バッチ処理を終了します（正常）。 ");
		}
		return;
	}
//************************************************************
//  ニュースレターダイナミックタスク登録バッチ　ここまで　shirokawa
//************************************************************

//************************************************************
//  自動マーケティング期間終了通知メールダイナミックタスク登録バッチ　ここから　shirokawa
//************************************************************
	/**
	 * 自動マーケティング期間終了通知メールダイナミックタスク登録バッチ
	 */
	public void hmma02603Proc(){
		clog.info("[hmma02603Proc]--------------------自動マーケティング期間終了通知メールダイナミックタスク登録バッチ処理を開始します。 ");
		boolean warnFlg = false;	//警告発生フラグ
		//起動制御パラメータ取得
		final String procFlg = this.hmCommonLogic.getStrParam(null, null, "hmma02603.proc.flg");
		if(PROC_END.equals(procFlg)){
			//起動指示がない場合は処理終了
			clog.info("[hmma02603Proc]--------------------自動マーケティング期間終了通知メールダイナミックタスク登録バッチ処理を終了します（起動指示なし）。 ");
			return;
		}

		//POS管理TBLの１件ごと処理を行う
		final List<AutoMarketingDto> amList = this.autoMarketingDao.selectAll();

		for(AutoMarketingDto amDto : (List<AutoMarketingDto>) amList){
			if(amDto.getPsmAutoMarketingPTo() != null){
				//自動マーケティング期間(to)が本日（本日で終了）
				if(GrDate.timestampToStr(amDto.getPsmAutoMarketingPTo(), "yyyyMMdd").equals(GrDate.timestampToStr(GrDate.getSysTimestamp(), "yyyyMMdd"))){
					//自動マーケティング期間終了通知メール配信タスクの登録
					List<String> dtParamList = new ArrayList<String>();
					dtParamList.add(amDto.getCompanyCd().toString());	//会社コード
					dtParamList.add(amDto.getTenpoGroupNo().toString());//店舗グループNO

					//即時起動
					this.hmDynamicTaskLogic.registNonDelayDTask(
							DTASK_AUTO_MARKETING_FID, amDto.getCompanyCd(),
							null, dtParamList, HmConst.BATCH_SYSTEM_USERID);
				}
			}
		}

		if(warnFlg){
			clog.info("[hmma02603Proc]--------------------自動マーケティング期間終了通知メールダイナミックタスク登録バッチ処理を終了します（ワーニングあり）。 ");
		}else{
			clog.info("[hmma02603Proc]--------------------自動マーケティング期間終了通知メールダイナミックタスク登録バッチ処理を終了します（正常）。 ");
		}
		return;
	}
//************************************************************
//  自動マーケティング期間終了通知メールダイナミックタスク登録バッチ　ここまで　shirokawa
//************************************************************

//************************************************************
//  ニュースレターテンプレート一時ファイル削除バッチ　ここから　shirokawa
//************************************************************
	/**
	 * ニュースレターテンプレート一時ファイル削除バッチ
	 */
	public void hmma02604Proc(){

		clog.info("[hmma02604Proc]--------------------ニュースレターテンプレート一時ファイル削除バッチ処理を開始します。 ");

		boolean warnFlg = false;	//警告発生フラグ

		//起動制御パラメータ取得
		final String procFlg = this.hmCommonLogic.getStrParam(null, null, "hmma02604.proc.flg");
		if(PROC_END.equals(procFlg)){
			//起動指示がない場合は処理終了
			clog.info("[hmma02604Proc]--------------------ニュースレターテンプレート一時ファイル削除バッチ処理を終了します（起動指示なし）。 ");
			return;
		}

		//2日前日付の取得
		Date sysDate = GrDate.getSysDate();
		sysDate = GrDate.addDate(sysDate, -2);
		String coDir;
		try {
			//companyフォルダーセット
			coDir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.COMPANY_FOLDER_NAME ;
		} catch (IOException e1) {
			clog.error("[hmma02604Proc]--------------------ニュースレターテンプレート一時ファイル削除バッチ処理を終了します（致命的エラー1）。 ");
			return;
		}
		//一時ファイルの削除
		List<File> coDirList = GrFile.getFileListInDir(coDir);
		if (coDirList != null) {
			for(File coCdDir : (List<File>) coDirList){
				//会社フォルダー内ニュースレター一時ファイルディレクトリー
				String coEnqDir = coDir+ File.separator + coCdDir.getName() + File.separator + HmConst.NLT_FOLDER_NAME + File.separator + HmConst.TEMP_FOLDER_NAME ;
				//会社内ニュースレター添付フォルダー取得
				List<File> coCdEnqDirList = GrFile.getFileListInDir( coEnqDir );
				if( coCdEnqDirList != null ){
					for(File coCdEnqDir : (List<File>) coCdEnqDirList){
						try{
							String dirName = coCdEnqDir.getName().substring(0, 4);
							dirName += "-" + coCdEnqDir.getName().substring(4, 6);
							dirName += "-" + coCdEnqDir.getName().substring(6, 8);
							Date dirDate = GrDate.strToDate(dirName);
							// 2日前に作成されたファイルならば削除
							if (dirDate.compareTo(sysDate) < 0) {
								GrFile.del(coCdEnqDir.getAbsolutePath());
							}
						}catch(Exception e){
							exceptionPrint(e);
							clog.warn("[hmma02604Proc]例外発生");
							warnFlg = true;
							continue;
						}
					}
				}
			}
		}
		clog.info("[hmma02604Proc]ニュースレターテンプレート一時ファイル削除バッチ完了");

		if(warnFlg){
			clog.info("[hmma02604Proc]--------------------ニュースレターテンプレート一時ファイル削除バッチ処理を終了します（ワーニングあり）。 ");
		}else{
			clog.info("[hmma02604Proc]--------------------ニュースレターテンプレート一時ファイル削除バッチ処理を終了します（正常）。 ");
		}

		return;
	}

//************************************************************
//  ニュースレターテンプレート一時ファイル削除バッチ　ここまで　shirokawa
//************************************************************

//************************************************************
//  自動休日設定バッチ　ここから　shimajiri
//************************************************************
	/**
	 * 自動休日設定バッチ
	 */
	public void hmma09030Proc(){

		clog.info("[hmma09030Proc]--------------------自動休日設定バッチ処理を開始します。 ");

		boolean warnFlg = false;	//警告発生フラグ

		//起動制御パラメータ取得
    	final String procFlg = this.hmCommonLogic.getStrParam(null, null, "hmma09030.proc.flg");
    	if(PROC_END.equals(procFlg)){
			//起動指示がない場合は処理終了
    		clog.info("[hmma09030Proc]--------------------自動休日設定バッチ処理を終了します（起動指示なし）。 ");
    		return;
    	  }

    	// 全オフィスデータを取得
    	List<OfficeDto> officeDtoList = this.officeDao.selectAll();
    	// オフィス単位でループ
    	for( OfficeDto officeDto : officeDtoList ) {

    		// 休日設定期間を取得
    		int daysAfter = this.posSystemManageDao.selectPsmAvailableReserveTermById( officeDto.getCompanyCd(), officeDto.getOfficeCd() );
    		if( daysAfter == 0 ) {
    			daysAfter = HmConst.PSM_AVAILABLE_RESERVE_TERM_DEFAULT;
    		}

			//定休日設定のある営業時間を日曜日～土曜日の分全て取得する
    		HashMap<String, ChangeDateTimeDto> changeDateTimeDtoHashMap = new HashMap<String, ChangeDateTimeDto>();
    		List<ChangeDateTimeDto> changeDateTimeDtoList = this.changeDateTimeDao.selectByCompanyCdOfficeCd( officeDto.getCompanyCd(), officeDto.getOfficeCd() );
    		if( changeDateTimeDtoList == null || changeDateTimeDtoList.size() == 0 ) {
    			continue;
    		}
    		for( ChangeDateTimeDto changeDateTimeDto : changeDateTimeDtoList ) {
    			if(HmConst.WEEK_SUNDAY.equals( changeDateTimeDto.getCdtWeekCd() )){
    				changeDateTimeDtoHashMap.put( HmConst.WEEK_SUNDAY, changeDateTimeDto );
    			}else if(HmConst.WEEK_MONDAY.equals( changeDateTimeDto.getCdtWeekCd() )){
    				changeDateTimeDtoHashMap.put( HmConst.WEEK_MONDAY, changeDateTimeDto );
    			}else if(HmConst.WEEK_TUESDAY.equals( changeDateTimeDto.getCdtWeekCd() )){
    				changeDateTimeDtoHashMap.put( HmConst.WEEK_TUESDAY, changeDateTimeDto );
    			}else if(HmConst.WEEK_WEDNESDAY.equals( changeDateTimeDto.getCdtWeekCd() )){
    				changeDateTimeDtoHashMap.put( HmConst.WEEK_WEDNESDAY, changeDateTimeDto );
    			}else if(HmConst.WEEK_THURSDAY.equals( changeDateTimeDto.getCdtWeekCd() )){
    				changeDateTimeDtoHashMap.put( HmConst.WEEK_THURSDAY, changeDateTimeDto );
    			}else if(HmConst.WEEK_FRIDAY.equals( changeDateTimeDto.getCdtWeekCd() )){
    				changeDateTimeDtoHashMap.put( HmConst.WEEK_FRIDAY, changeDateTimeDto );
    			}else if(HmConst.WEEK_SATURDAY.equals( changeDateTimeDto.getCdtWeekCd() )){
    				changeDateTimeDtoHashMap.put( HmConst.WEEK_SATURDAY, changeDateTimeDto );
    			}else{
    				continue;
    			}
    		}

			//翌日からdaysAfter日後まで繰り返す
			for(int i = 1 ; i <= daysAfter ; i++ ){

				//i日後の日付を取得
				Timestamp day = GrDate.addDate(GrDate.rdownTimestamp(GrDate.getSysTimestamp(),"HOUR"), i);

				//曜日コード取得
				String weekCd = GrDate.getDayOfWeekNumber(day);

				//曜日コードから対象の営業時間リストを取得する
				ChangeDateTimeDto changeDateTimeDto = changeDateTimeDtoHashMap.get( weekCd );
				if( changeDateTimeDto == null ) {
					continue;
				}

				//定休日の判定を行う
				boolean teikyuFlg;
				if(changeDateTimeDto.getTeikyuFlg()){
					//毎週の場合は定休日とする
					teikyuFlg = true;
				}else{
					//特定曜日の判定を行う
					teikyuFlg = GrDate.isSpecificWeek(day, changeDateTimeDto.isTeikyuFirstFlg(), changeDateTimeDto.isTeikyuSecondFlg(), changeDateTimeDto.isTeikyuThirdFlg(), changeDateTimeDto.isTeikyuFourthFlg(), changeDateTimeDto.isTeikyuFifthFlg());
				}

				//定休日の場合
				if(teikyuFlg){

					//休日を取得
					HolidayDto holidayDto = this.holidayDao.selectById(changeDateTimeDto.getCompanyCd(), changeDateTimeDto.getOfficeCd(), day);

					//休日がない場合は休日データを追加する
					if(null == holidayDto){
						try{
							holidayDto = new HolidayDto();
							//リスト内に検索された日付がなかったのでテーブル更新
							holidayDto.setCompanyCd(changeDateTimeDto.getCompanyCd());	//会社コード
							holidayDto.setOfficeCd(changeDateTimeDto.getOfficeCd());	//オフィスコード
							holidayDto.setHolHoliday(day);					//休日
							holidayDto.setAutoRegFlg(true);					//自動登録フラグ(定休日)
							holidayDto.setSysInfo(HmConst.BATCH_SYSTEM_USERID, GrDate.getSysTimestamp(), HmConst.BATCH_SYSTEM_USERID, GrDate.getSysTimestamp());
							this.holidayDao.insert(holidayDto);
						}catch(NullPointerException e){
							warnFlg = true;
						}
					}

				}

			}

		}

    	  clog.info("[hmma09030Proc]自動休日設定バッチ完了");

    	  if(warnFlg){
    		  clog.info("[hmma09030Proc]--------------------自動休日設定バッチ処理を終了します（ワーニングあり）。 ");
    	  }else{
    		  clog.info("[hmma09030Proc]--------------------自動休日設定バッチ処理を終了します（正常）。 ");
    	  }
    	  return;

      }

//************************************************************
//  自動休日設定バッチ　ここまで　shimajiri
//************************************************************


//************************************************************
//	アンケートメールテンプレート添付画像削除バッチ　ここから　ikemoto
//************************************************************
    /**
     * アンケートメールテンプレート添付画像削除バッチ
     */
    public void hmma01394Proc(){

		clog.info("[hmma01394Proc]--------------------アンケートメールテンプレート添付画像削除バッチ処理を開始します。 ");

		boolean warnFlg = false;	//警告発生フラグ

    	//起動制御パラメータ取得
    	final String procFlg = this.hmCommonLogic.getStrParam(null, null, "hmma01394.proc.flg");
    	if(PROC_END.equals(procFlg)){
    		//起動指示がない場合は処理終了
    		clog.info("[hmma01394Proc]--------------------アンケートメールテンプレート添付画像削除バッチ処理を終了します（起動指示なし）。 ");
    		return;
    	}

    	//会社フォルダ一覧の取得
		String companyDirPath;
		try {
			companyDirPath = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator + HmConst.COMPANY_FOLDER_NAME;
		} catch (IOException e1) {
    		clog.error("[hmma01394Proc]--------------------アンケートメールテンプレート添付画像削除バッチ処理を終了します（致命的エラー1）。 ");
    		return;
		}
		final File companydir = new File(companyDirPath);
		if(!companydir.exists()){
    		clog.error("[hmma01394Proc]--------------------アンケートメールテンプレート添付画像削除バッチ処理を終了します（致命的エラー2）。 ");
    		return;
		}
		final File[] companydirs = companydir.listFiles();

    	//会社フォルダでループ
    	for(int k=0; k<companydirs.length; k++){

        	//アンケートメールテンプレートフォルダ一覧を取得
    		String enqtDirPath = companyDirPath + File.separator + companydirs[k].getName() + File.separator + HmConst.ENQT_FOLDER_NAME;
			final File enqtdir = new File(enqtDirPath);
			if(!enqtdir.exists()){
				//ディレクトリが無ければcontinue;
				continue;
			}
			final File[] enqtdirs = enqtdir.listFiles();

    		//アンケートメールテンプレートフォルダでループ
			for(int i=0; i<enqtdirs.length; i++){
				if(!enqtdirs[i].isDirectory()){
					continue;//フォルダでない場合はcontinue
				}

				Integer enqtNo = null;
				try{
					enqtNo = Integer.valueOf(enqtdirs[i].getName());
				}catch(NumberFormatException e){
					//アンケートメールテンプレート番号に変換できないフォルダ（無いはずだけど）はスキップ
					continue;
				}

				//アンケートメールテンプレート画像フォルダパスの取得
				String enqtImgDirPath = companyDirPath + File.separator + companydirs[k].getName() + File.separator + HmConst.ENQT_FOLDER_NAME + File.separator + enqtNo.toString();

				//アンケートメールテンプレート画像フォルダに対応するDBレコードの取得
				final EnqTemplateDto enqtDto = this.enqTemplateDao.selectById(enqtNo, null);
				if(null == enqtDto){
					//画像フォルダに対応するDBレコードが無ければ画像フォルダを削除
					try {
						GrFile.del(enqtImgDirPath);
					} catch (IOException e) {
						//ログ出力して処理継続
						exceptionPrint(e);
						clog.warn("[hmma01394Proc]テンプレート画像フォルダ削除で例外発生[" + enqtImgDirPath + "]");
						warnFlg = true;
						continue;
					}
					clog.info("[hmma01394Proc]テンプレート画像フォルダ削除成功[" + enqtImgDirPath + "]");
					continue;
				}

	    		//画像フォルダ内の画像一覧の取得
				final File dir = new File(enqtImgDirPath);
				final File[] imgfiles = dir.listFiles();
	    		//画像一覧でループ
				for(int j=0; j<imgfiles.length; j++){
	    			//DBのファイル名と違えば削除
					if(!GrFile.getFileName(imgfiles[j].getName()).equals(enqtDto.getEnqtImage())){
						//2010/01/21 ikemoto 削除対象がフォルダになっていた場合にエラーがログにはかれていた。
						//削除対象はすべてテンプレートの画像フォルダ
						//しかし、削除対象とされているテンプレート自体は削除されていないので
						//削除対象がフォルダの場合は削除しないように変更。
						if (!imgfiles[j].isDirectory()) {
    						final boolean ret = imgfiles[j].delete();
    						if(ret){
    							clog.debug("[hmma01394Proc]画像ファイルを削除しました。(" + imgfiles[j].getAbsolutePath() + ")");
    						}else{
    							clog.warn("[hmma01394Proc]画像ファイルを削除失敗。(" + imgfiles[j].getAbsolutePath() + ")");	//処理は継続
    							warnFlg = true;
    						}
						}
					}
	    		}


			}
    	}

    	if(warnFlg){
    		clog.info("[hmma01394Proc]--------------------アンケートメールテンプレート添付画像削除バッチ処理を終了します（ワーニングあり）。 ");
    	}else{
    		clog.info("[hmma01394Proc]--------------------アンケートメールテンプレート添付画像削除バッチ処理を終了します（正常）。 ");
    	}
    	return;
    }
//************************************************************
//	アンケートメールテンプレート添付画像削除バッチ　ここまで　ikemoto
//************************************************************

//************************************************************
// アンケートメールテンプレートhtmlメール一時ファイル削除バッチ　ここから　ikemoto
//************************************************************
          /**
           * アンケートメールテンプレートhtmlメール一時ファイル削除バッチ
           */
          public void hmma01395Proc(){

      		clog.info("[hmma01395Proc]--------------------アンケートメールテンプレートhtmlメール一時ファイル削除バッチ処理を開始します。 ");

      		boolean warnFlg = false;	//警告発生フラグ

          	//起動制御パラメータ取得
          	final String procFlg = this.hmCommonLogic.getStrParam(null, null, "hmma01395.proc.flg");
          	if(PROC_END.equals(procFlg)){
          		//起動指示がない場合は処理終了
          		clog.info("[hmma01395Proc]--------------------アンケートメールテンプレートhtmlメール一時ファイル削除バッチ処理を終了します（起動指示なし）。 ");
          		return;
          	}

      		//2日前日付の取得
      		Date sysDate = GrDate.getSysDate();
      		sysDate = GrDate.addDate(sysDate, -2);
      		String coDir;
      		try {
      			//companyフォルダーセット
      			coDir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
      				HmConst.COMPANY_FOLDER_NAME ;
      		} catch (IOException e1) {
          		clog.error("[hmma01395Proc]--------------------アンケートメールテンプレートhtmlメール一時ファイル削除バッチ処理を終了します（致命的エラー1）。 ");
          		return;
      		}
      		//一時ファイルの削除
      		List<File> coDirList = GrFile.getFileListInDir(coDir);
      		if (coDirList != null) {
      			for(File coCdDir : (List<File>) coDirList){
      				//会社フォルダー内メルマガ一時ファイルディレクトリー
      		  		String coEnqDir= coDir+ File.separator + coCdDir.getName() + File.separator + HmConst.ENQT_FOLDER_NAME + File.separator + HmConst.TEMP_FOLDER_NAME ;

              		// 会社内メルマガ添付フォルダー取得
              		List<File> coCdEnqDirList = GrFile.getFileListInDir( coEnqDir );
              		if( coCdEnqDirList != null ){
                  		for(File coCdEnqDir : (List<File>) coCdEnqDirList){
                          	try{
    			          			String dirName = coCdEnqDir.getName().substring(0, 4);
    			          			dirName += "-" + coCdEnqDir.getName().substring(4, 6);
    			          			dirName += "-" + coCdEnqDir.getName().substring(6, 8);
    			          			Date dirDate = GrDate.strToDate(dirName);
    			          			// 2日前に作成されたファイルならば削除
    			          			if (dirDate.compareTo(sysDate) < 0) {
    			          				GrFile.del(coCdEnqDir.getAbsolutePath());
    			          			}
    			          		}catch(Exception e){
    			          			exceptionPrint(e);
    			          			clog.warn("[hmma01395Proc]例外発生");
    			          			warnFlg = true;
    			          			continue;
    			          			}
                          		}
                          	}
              		}
      		}

         		clog.info("[hmma01395Proc]アンケートメールテンプレートhtmlメール一時ファイル削除バッチ完了");

      		if(warnFlg){
          		clog.info("[hmma01395Proc]--------------------アンケートメールテンプレートhtmlメール一時ファイル削除バッチ処理を終了します（ワーニングあり）。 ");
          	}else{
          		clog.info("[hmma01395Proc]--------------------アンケートメールテンプレートhtmlメール一時ファイル削除バッチ処理を終了します（正常）。 ");
          	}
          	return;

          }

//************************************************************
//  アンケートメールテンプレートhtmlメール一時ファイル削除バッチ　ここまで　ikemoto
//************************************************************

//************************************************************
// ログイン情報削除バッチ　ここから　ootsubo
//************************************************************
     /**
      * ログイン情報削除バッチ
      */
     public void hmma00000Proc(){

 		clog.info("[hmma00000Proc]--------------------ログイン情報削除バッチ処理を開始します。 ");

 		boolean warnFlg = false;	//警告発生フラグ

     	//起動制御パラメータ取得
     	final String procFlg = this.hmCommonLogic.getStrParam(null, null, "hmma00000.proc.flg");
     	if(PROC_END.equals(procFlg)){
     		//起動指示がない場合は処理終了
     		clog.info("[hmma00000Proc]--------------------ログイン情報削除バッチ処理を終了します（起動指示なし）。 ");
     		return;
     	}

     	List<CompanyDto> companyDtoList = this.companyDao.selectAll();
     	for( CompanyDto companyDto : companyDtoList ) {

     		List<UserConnectionDto> userConnectionList =
     			this.userConnectionDao.selectOldLogByCompanyCd( companyDto.getCompanyCd() );

     		for( UserConnectionDto userConnectionDto : userConnectionList ) {
     			this.userConnectionDao.delete( userConnectionDto );
     		}
     	}


   		clog.info("[hmma00000Proc]ログイン情報削除バッチ完了");

 		if(warnFlg){
     		clog.info("[hmma00000Proc]--------------------ログイン情報削除バッチ処理を終了します（ワーニングあり）。 ");
     	}else{
     		clog.info("[hmma00000Proc]--------------------ログイン情報削除バッチ処理を終了します（正常）。 ");
     	}
     	return;

     }

//************************************************************
//  ログイン情報削除バッチ　ここまで　ootsubo
//************************************************************


//************************************************************
// 未処理の契約報告通知メール送信バッチ　ここから　ootsubo
//************************************************************
       /**
        * 未処理の契約報告通知メール送信バッチ
        */
       public void hmmn00217Proc(){

   		clog.info("[hmmn00217Proc]--------------------未処理の契約報告通知メール送信バッチ処理を開始します。 ");

   		boolean warnFlg = false;	//警告発生フラグ

       	//起動制御パラメータ取得
       	final String procFlg = this.hmCommonLogic.getStrParam(null, null, "hmmn00217.proc.flg");
       	if(PROC_END.equals(procFlg)){
       		//起動指示がない場合は処理終了
       		clog.info("[hmmn00217Proc]--------------------未処理の契約報告通知メール送信バッチ処理を終了します（起動指示なし）。 ");
       		return;
       	}


		// 確認が行われていない契約データを取得
       	int days = this.hmCommonLogic.getIntegerParam( null, null, "keiyaku.not.check.announce.day" );
       	Timestamp timestamp = GrDate.addDate( GrDate.getSysTimestamp(), days );
		List<KeiyakuHoukokuDto> khDtoList =	this.keiyakuHoukokuDao.selectNotCheckYet( timestamp );

		if( null != khDtoList && 0 < khDtoList.size() ) {

			StringBuilder sb = new StringBuilder();
			for( KeiyakuHoukokuDto keiyakuHoukokuDto : khDtoList ) {

				CompanyDto companyDto = this.companyDao.selectById( keiyakuHoukokuDto.getCompanyCd() );
				if( null == companyDto ) {
					continue;
				}

				sb.append( "利用者名：" + companyDto.getCoSyaMei() + "\n" );
				sb.append( "契約報告日：" + GrDate.timestampToStr( keiyakuHoukokuDto.getRegDate(), "yyyy年MM月dd日" ) + "\n" );
				sb.append( "利用開始・停止日：" + GrDate.timestampToStr( keiyakuHoukokuDto.getKhRiyouDate(), "yyyy年MM月dd日" ) +  "\n" );
				sb.append( "作業種別：" + keiyakuHoukokuDto.getKhSyubetuName() + "\n" );
				sb.append( "\n\n" );
			}

			// メール送信
			// サーバ情報設定
			this.hmMailSender.setSmtpSvrInfo();

			// 本文設定
			String text =
				String.format(
						this.hmCommonLogic.getStrParam( null, null, "keiyaku.not.check.announce.mail.body" ),
						sb.toString()
						 );

			// 宛先となるアドレスを取得
			List<String> mailRecGroonyList =
				this.receiptMailDao.selectByRecMailApp( HmConst.TA_MAIL_KBN_KEIYAKU );

			//契約報告先が設定されていないときはメール送信しない。
			if (mailRecGroonyList == null || mailRecGroonyList.size() == 0) return;

			// 送信情報を設定
			this.hmMailSender.setSendMailInfo(
					this.hmCommonLogic.getStrParam( null, null, "keiyaku.not.check.announce.mail.subject" ),		// 件名
					text,																				// 内容
					mailRecGroonyList, 																		// 宛先(TO)
					null,																				// 宛先(CC)
					null,																				// 宛先(BCC)
					this.hmMailSender.hmCommonLogic.getStrParam(null, null, "webmaster.address"), 					// 送信者アドレス
					this.hmMailSender.hmCommonLogic.getStrParam(null, null, "webmaster.address"), 					// 送信者名
					null,																				// 添付ファイル
					null,
					false,
					null,
					null
					);

			// 送信
			this.hmMailSender.send();
		}


 		clog.info("[hmmn00217Proc]未処理の契約報告通知メール送信バッチ完了");

   		if(warnFlg){
       		clog.info("[hmmn00217Proc]--------------------未処理の契約報告通知メール送信バッチ処理を終了します（ワーニングあり）。 ");
       	}else{
       		clog.info("[hmmn00217Proc]--------------------未処理の契約報告通知メール送信バッチ処理を終了します（正常）。 ");
       	}
       	return;

       }

//************************************************************
//  未処理の契約報告通知メール送信バッチ　ここまで　ootsubo
//************************************************************


//************************************************************
//  一時ファイル削除バッチ　ここから　shirokawa
//************************************************************
	/**
	 * 一時ファイル削除バッチ
	 */
	public void hmma09070Proc(){

		clog.info("[hmma09070Proc]--------------------一時ファイル削除バッチ処理を開始します。 ");

		boolean warnFlg = false;	//警告発生フラグ

		//起動制御パラメータ取得
		final String procFlg = this.hmCommonLogic.getStrParam(null, null, "hmma09070.proc.flg");
		if(PROC_END.equals(procFlg)){
			//起動指示がない場合は処理終了
			clog.info("[hmma09070Proc]--------------------一時ファイル削除バッチ処理を終了します（起動指示なし）。 ");
			return;
		}

		//ルートディレクトリ取得
		String rootdir;
		try{
			rootdir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY);
		}catch(Exception e){
			clog.error("[hmma09070Proc]--------------------一時ファイル削除バッチ処理を終了します（致命的エラー1）。 ");
			return;
		}

		//削除処理を行う一時フォルダを取得
		List<TemporaryFolderDto> tfList = this.temporaryFolderDao.selectAll();

		for(TemporaryFolderDto tfDto : tfList){

			//削除日数が0の場合処理を行わない
			if(tfDto.getDeleteDays() == 0)continue;

			//設定されている一時フォルダ名から実際のフォルダリストを取得する
			List<String> tempFolderPathList = this.getTempFolderList(rootdir,tfDto.getFolderPath().replace("/",File.separator));

			//削除基準日を設定する（この日付未満のファイルが削除される）
			Timestamp delTs = GrDate.addDate(GrDate.getSysTimestamp(), 0 - tfDto.getDeleteDays());

			//実際のフォルダリストごとに削除を行う
			for(String tempFolderPath : tempFolderPathList){
				clog.debug("［" + tempFolderPath + "］の" + tfDto.getDeleteDays() + "日前までのファイルを削除します。");
				//一時フォルダ内のファイルを取得する
				List<File> tempFileList = GrFile.getFileListInDir(rootdir + File.separator + tempFolderPath);
				if(tempFileList != null){
					for(File tempFile : tempFileList){
						try{
							//削除基準日より前のファイルであれば削除
							if(delTs.compareTo(new Timestamp(tempFile.lastModified())) >= 0){
								Timestamp tempFileUpdDate = new Timestamp(tempFile.lastModified());
								GrFile.del(rootdir + File.separator + tempFolderPath + File.separator + tempFile.getName());
								clog.debug("［" + tempFile.getName() + "］を削除しました。更新日時［" + tempFileUpdDate.toString() + "］");
							}
//							else{
//								clog.debug("［" + tempFile.getName() + "］を削除しませんでした。更新日時［" + new Timestamp(tempFile.lastModified()).toString() + "］");
//							}
						}catch(Exception e){
							exceptionPrint(e);
							clog.warn("[hmma09070Proc]例外発生");
							warnFlg = true;
							continue;
						}
					}
				}
			}
		}
		clog.info("[hmma09070Proc]一時ファイル削除バッチ完了");
		if(warnFlg){
			clog.info("[hmma09070Proc]--------------------一時ファイル削除バッチ処理を終了します（ワーニングあり）。 ");
		}else{
			clog.info("[hmma09070Proc]--------------------一時ファイル削除バッチ処理を終了します（正常）。 ");
		}
		return;
	}
	/**
	 * 一時フォルダ一覧を取得する
	 * @param folderPath
	 * @return
	 */
	private List<String> getTempFolderList(String rootdir,String folderPath){

		//全フォルダ名
		final String folderAll = "$all$";

		//全フォルダ名が含まれている位置
		int allIndex = folderPath.indexOf(folderAll);

		List<String> tempFolderPathList = new ArrayList<String>();

		if(allIndex >= 0){

			//全フォルダ名がある前後を切り出す
			String firstFolderPath = folderPath.substring(0,allIndex);
			String lastFolderPath = folderPath.substring(allIndex + folderAll.length(),folderPath.length());

			//全ファイル名の場所の実際のフォルダ一覧を取得する
			List<File> firstFolderFileList = GrFile.getFileListInDir( rootdir + File.separator + firstFolderPath);

			if(firstFolderFileList != null){
				for(File firstFolderFile : firstFolderFileList){
					if(firstFolderFile.isDirectory()){
						//全フォルダ名を実際のフォルダ名に置換して再帰的に処理する（子フォルダにも全フォルダが指定されている可能性があるため）
						tempFolderPathList.addAll(this.getTempFolderList(rootdir,firstFolderPath + firstFolderFile.getName() + lastFolderPath));
					}
				}
			}
		}else{
			//-1の場合、全フォルダは無いので対象のみ処理する
			tempFolderPathList.add(folderPath);
		}

		return tempFolderPathList;
	}
//************************************************************
//  一時ファイル削除バッチ　ここまで　shirokawa
//************************************************************

//************************************************************
// 担当者更新バッチ　ここから　hamada
//************************************************************
//	public void hmma02901Proc(){
// 		clog.info("[hmma02901Proc]--------------------担当者更新バッチ処理を開始します。 ");
// 		// POSを利用している会社の顧客データ取得
// 		List<KokyakuDto> kokyakuDtoList = this.kokyakuDao.selectPosKokyaku();
// 		for( KokyakuDto kokyakuDto : kokyakuDtoList ) {
// 			// 会員Noがないと売上データを取得できないので会員Noがないものははじく
// 			if (GrStr.isBlank(kokyakuDto.getKyaKaiinNo()) == false) {
// 				// 顧客の最後の売上データを取得
//	 			SalesDto salesDto = this.salesDao.selectTantouToSale(kokyakuDto.getCompanyCd(), kokyakuDto.getKyaKaiinNo());
//	 			if (salesDto != null) {
//		 			if (GrStr.isBlank(salesDto.getSalKaiinNo()) == false) {
//		 				// 顧客データと売上データの担当者コードを比較、違う場合のみ更新
//		 				if (salesDto.getSalKyaTantouCd().equals(kokyakuDto.getKyaTantouCd()) == false) {
//			 				this.kokyakuDao.updateKyaTantouCdBatch(kokyakuDto.getCompanyCd(), kokyakuDto.getKokyakuCd(), salesDto.getSalKyaTantouCd());
//							clog.info("［" + kokyakuDto.getKokyakuCd() + "］を更新しました。");
//		 				}
//		 			}
//	 			}
// 			}
// 		}
//   		clog.info("[hmma02901Proc]--------------------担当者更新バッチ処理を終了します（正常）。 ");
//	}

//************************************************************
// 担当者取得バッチ　ここまで　hamada
//************************************************************

//************************************************************
//	DM一時ファイル削除バッチ　ここから　ikemoto
//************************************************************
    /**
     * DM一時ファイル削除バッチ
     */
    private void hmma00808Proc(){

		clog.info("[hmma00808Proc]--------------------DM一時ファイル削除バッチ処理を開始します。 ");

		boolean warnFlg = false;	//警告発生フラグ

    	//起動制御パラメータ取得
    	final String procFlg = this.hmCommonLogic.getStrParam(null, null, "hmma00808.proc.flg");
    	if(PROC_END.equals(procFlg)){
    		//起動指示がない場合は処理終了
    		clog.info("[hmma00808Proc]--------------------DM一時ファイル削除バッチ処理を終了します（起動指示なし）。 ");
    		return;
    	}

		//2日前日付の取得
		Date sysDate = GrDate.getSysDate();
		sysDate = GrDate.addDate(sysDate, -2);
		String dir;
		try {
			dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.DM_IMAGE_FOLDER_NAME + File.separator + "temp";
		} catch (IOException e1) {
    		clog.error("[hmma00808Proc]--------------------DM一時ファイル削除バッチ処理を終了します（致命的エラー1）。 ");
    		return;
		}
		//一時ファイルの削除
		List<File> tempDirList = GrFile.getFileListInDir(dir);
		if (tempDirList != null) {
    		for(File tempDir : (List<File>) tempDirList){
            	try{
        			String dirName = "20" + tempDir.getName().substring(0, 2);
        			dirName += "-" + tempDir.getName().substring(2, 4);
        			dirName += "-" + tempDir.getName().substring(4, 6);
        			Date dirDate = GrDate.strToDate(dirName);
        			//2日前に作成されたファイルならば削除
        			if (dirDate.compareTo(sysDate) < 0) {
        				GrFile.del(tempDir.getAbsolutePath());
        			}
        		}catch(Exception e){
        			exceptionPrint(e);
        			clog.warn("[hmma00808Proc]例外発生");
        			warnFlg = true;
        			continue;
        		}
    		}
		}
   		clog.info("[hmma00808Proc]DM一時ファイル削除バッチ完了");

		if(warnFlg){
    		clog.info("[hmma00808Proc]--------------------DM一時ファイル削除バッチ処理を終了します（ワーニングあり）。 ");
    	}else{
    		clog.info("[hmma00808Proc]--------------------DM一時ファイル削除バッチ処理を終了します（正常）。 ");
    	}
    	return;

    }

//************************************************************
//	DM一時ファイル削除バッチ　ここまで　ikemoto
//************************************************************

//************************************************************
//	商品画像一時ファイル削除バッチ　ここから　ikemoto
//************************************************************
    /**
     * 商品画像一時ファイル削除バッチ
     */
    private void hmma02400Proc(){

		clog.info("[hmma02400Proc]--------------------商品画像一時ファイル削除バッチ処理を開始します。 ");

		boolean warnFlg = false;	//警告発生フラグ

    	//起動制御パラメータ取得
    	final String procFlg = this.hmCommonLogic.getStrParam(null, null, "hmma02400.proc.flg");
    	if(PROC_END.equals(procFlg)){
    		//起動指示がない場合は処理終了
    		clog.info("[hmma02400Proc]--------------------商品画像一時ファイル削除バッチ処理を終了します（起動指示なし）。 ");
    		return;
    	}

		//2日前日付の取得
		Date sysDate = GrDate.getSysDate();
		sysDate = GrDate.addDate(sysDate, -2);
		String dir;
		try {
			dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.COMPANY_FOLDER_NAME;
		} catch (IOException e1) {
    		clog.error("[hmma02400Proc]--------------------商品画像一時ファイル削除バッチ処理を終了します（致命的エラー1）。 ");
    		return;
		}
		List<File> companyDirList = GrFile.getFileListInDir(dir);
		for (File comDir : companyDirList) {
			//会社フォルダ
			if (comDir.isDirectory() && GrStr.isNumeric(comDir.getName())) {
				String goodsDir = dir + File.separator + comDir.getName() + File.separator + HmConst.GOODS_FOLDER_NAME + File.separator + HmConst.TEMP_FOLDER_NAME;

        		//一時ファイルの削除
        		List<File> tempDirList = GrFile.getFileListInDir(goodsDir);
        		if (tempDirList != null) {
            		for(File tempDir : (List<File>) tempDirList){
                    	try{
                			String dirName = "20" + tempDir.getName().substring(0, 2);
                			dirName += "-" + tempDir.getName().substring(2, 4);
                			dirName += "-" + tempDir.getName().substring(4, 6);
                			Date dirDate = GrDate.strToDate(dirName);
                			//2日前に作成されたファイルならば削除
                			if (dirDate.compareTo(sysDate) < 0) {
                				GrFile.del(tempDir.getAbsolutePath());
                			}
                		}catch(Exception e){
                			exceptionPrint(e);
                			clog.warn("[hmma02400Proc]例外発生");
                			warnFlg = true;
                			continue;
                		}
            		}
        		}
			}
		}

   		clog.info("[hmma02400Proc]商品画像一時ファイル削除バッチ完了");

		if(warnFlg){
    		clog.info("[hmma02400Proc]--------------------商品画像一時ファイル削除バッチ処理を終了します（ワーニングあり）。 ");
    	}else{
    		clog.info("[hmma02400Proc]--------------------商品画像一時ファイル削除バッチ処理を終了します（正常）。 ");
    	}
    	return;

    }

//************************************************************
//	商品管理一時ファイル削除バッチ　ここまで　ikemoto
//************************************************************


//************************************************************
//  EC非アクティブ仮売上の削除バッチ　ここから　ikemoto
//************************************************************
	/**
	 * 一時ファイル削除バッチ
	 */
	public void hmme00100Proc(){

		clog.info("[hmme00100Proc]--------------------EC非アクティブ仮売上の削除バッチ処理を開始します。 ");

		//起動制御パラメータ取得
		final String procFlg = this.hmCommonLogic.getStrParam(null, null, "hmme00100.proc.flg");
		if(PROC_END.equals(procFlg)){
			//起動指示がない場合は処理終了
			clog.info("[hmme00100Proc]--------------------EC非アクティブ仮売上の削除バッチ処理を終了します（起動指示なし）。 ");
			return;
		}

		//3ヶ月経過した非アクティブを削除
		ecSalesTemporaryDao.deleteNotActiveBefore3Months();

		clog.info("[hmme00100Proc]EC非アクティブ仮売上の削除バッチ完了");

		return;
	}

//************************************************************
//	EC非アクティブ仮売上の削除バッチ　ここまで　ikemoto
//************************************************************


//************************************************************
//	ECテンポラリ画像削除バッチ　ここから　ikemoto
//************************************************************
    /**
     * ECテンポラリ画像削除バッチ
     */
    private void hmme00101Proc(){

		clog.info("[hmme00101Proc]--------------------ECテンポラリ画像削除バッチ処理を開始します。 ");

		boolean warnFlg = false;	//警告発生フラグ

    	//起動制御パラメータ取得
    	final String procFlg = this.hmCommonLogic.getStrParam(null, null, "hmme00101.proc.flg");
    	if(PROC_END.equals(procFlg)){
    		//起動指示がない場合は処理終了
    		clog.info("[hmme00101Proc]--------------------ECテンポラリ画像削除バッチ処理を終了します（起動指示なし）。 ");
    		return;
    	}

		//2日前日付の取得
		Date sysDate = GrDate.getSysDate();
		sysDate = GrDate.addDate(sysDate, -2);
		String dir;
		try {
			dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
				HmConst.EC_SITE_DIR + File.separator + "temp";

		} catch (IOException e1) {
    		clog.error("[hmme00101Proc]--------------------ECテンポラリ画像削除バッチ処理を終了します（致命的エラー1）。 ");
    		return;
		}
		//一時ファイルの削除
		List<File> tempDirList = GrFile.getFileListInDir(dir);
		if (tempDirList != null) {
    		for(File tempDir : (List<File>) tempDirList){
            	try{
        			String dirName = "20" + tempDir.getName().substring(0, 2);
        			dirName += "-" + tempDir.getName().substring(2, 4);
        			dirName += "-" + tempDir.getName().substring(4, 6);
        			Date dirDate = GrDate.strToDate(dirName);
        			//2日前に作成されたファイルならば削除
        			if (dirDate.compareTo(sysDate) < 0) {
        				GrFile.del(tempDir.getAbsolutePath());
        			}
        		}catch(Exception e){
        			exceptionPrint(e);
        			clog.warn("[hmme00101Proc]例外発生");
        			warnFlg = true;
        			continue;
        		}
    		}
		}
   		clog.info("[hmme00101Proc]ECテンポラリ画像削除バッチ完了");

		if(warnFlg){
    		clog.info("[hmme00101Proc]--------------------ECテンポラリ画像削除バッチ処理を終了します（ワーニングあり）。 ");
    	}else{
    		clog.info("[hmme00101Proc]--------------------ECテンポラリ画像削除バッチ処理を終了します（正常）。 ");
    	}
    	return;

    }

//************************************************************
//	ECテンポラリ画像削除バッチ　ここまで　ikemoto
//************************************************************

//************************************************************
// 顧客エクスポート 検索条件ファイル削除バッチ　ここから　ikemoto
//************************************************************
          /**
           * 顧客エクスポート 検索条件ファイル削除バッチ
           */
          public void hmma01790Proc(){

      		clog.info("[hmma01790Proc]--------------------顧客エクスポート 検索条件ファイル削除バッチ処理を開始します。 ");

      		boolean warnFlg = false;	//警告発生フラグ

          	//起動制御パラメータ取得
          	final String procFlg = this.hmCommonLogic.getStrParam(null, null, "hmma01790.proc.flg");
          	if(PROC_END.equals(procFlg)){
          		//起動指示がない場合は処理終了
          		clog.info("[hmma01790Proc]--------------------顧客エクスポート 検索条件ファイル削除バッチ処理を終了します（起動指示なし）。 ");
          		return;
          	}

      		//2日前日付の取得
      		Date sysDate = GrDate.getSysDate();
      		sysDate = GrDate.addDate(sysDate, -2);
      		String coDir;
      		try {
      			//companyフォルダーセット
      			coDir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
      				HmConst.COMPANY_FOLDER_NAME ;
      		} catch (IOException e1) {
          		clog.error("[hmma01790Proc]--------------------顧客エクスポート 検索条件ファイル削除バッチ処理を終了します（致命的エラー1）。 ");
          		return;
      		}
      		//一時ファイルの削除
      		List<File> coDirList = GrFile.getFileListInDir(coDir);
      		if (coDirList != null) {
      			for(File coCdDir : (List<File>) coDirList){
      				//顧客検索条件ファイルディレクトリー
      		  		String coEnqDir= coDir+ File.separator + coCdDir.getName() + File.separator + HmConst.KKANRI_SEARCH_CRITERIA_FOLDER_NAME;

              		List<File> coCdEnqDirList = GrFile.getFileListInDir( coEnqDir );
              		if( coCdEnqDirList != null ){
                  		for(File coCdEnqDir : (List<File>) coCdEnqDirList){
                          	try{

                          		Date dirDate = new Date(coCdEnqDir.lastModified());
			          			// 2日前に作成されたファイルならば削除
			          			if (dirDate.compareTo(sysDate) < 0) {
			          				GrFile.del(coCdEnqDir.getAbsolutePath());
			          			}
			          		}catch(Exception e){
			          			exceptionPrint(e);
			          			clog.warn("[hmma01790Proc]例外発生");
			          			warnFlg = true;
			          			continue;
			          			}
                      		}
              			}
              		}
      		}

         	clog.info("[hmma01790Proc]顧客エクスポート 検索条件ファイル削除バッチ完了");

      		if(warnFlg){
          		clog.info("[hmma01790Proc]--------------------顧客エクスポート 検索条件ファイル削除バッチ処理を終了します（ワーニングあり）。 ");
          	}else{
          		clog.info("[hmma01790Proc]--------------------顧客エクスポート 検索条件ファイル削除バッチ処理を終了します（正常）。 ");
          	}
          	return;

          }

//************************************************************
//  顧客エクスポート 検索条件ファイル削除バッチ　ここまで　ikemoto
//************************************************************




//************************************************************
//	顧客カルテ画像削除バッチ　ここから　T.Anzawa
//************************************************************
    /**
     * 顧客カルテ画像削除バッチ
     */
    public void hmma01703Proc(){

		clog.info("[hmma01703Proc]--------------------顧客カルテ画像削除バッチ処理を開始します。 ");

		boolean warnFlg = false;	//警告発生フラグ

    	//起動制御パラメータ取得
    	final String procFlg = this.hmCommonLogic.getStrParam(null, null, "hmma01703.proc.flg");
    	if(PROC_END.equals(procFlg)){
    		//起動指示がない場合は処理終了
    		clog.info("[hmma01703Proc]--------------------顧客カルテ画像削除バッチ処理を終了します（起動指示なし）。 ");
    		return;
    	}

    	//会社フォルダ一覧の取得
		String companyDirPath;
		try {
			companyDirPath = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator + HmConst.COMPANY_FOLDER_NAME;
		} catch (IOException e1) {
    		clog.error("[hmma01703Proc]--------------------顧客カルテ画像削除バッチ処理を終了します（致命的エラー1）。 ");
    		return;
		}
		final File companydir = new File(companyDirPath);
		if(!companydir.exists()){
    		clog.error("[hmma01703Proc]--------------------顧客カルテ画像削除バッチ処理を終了します（致命的エラー2）。 ");
    		return;
		}
		final File[] companydirs = companydir.listFiles();

    	//会社フォルダでループ
    	for(int k=0; k<companydirs.length; k++){

        	// 顧客カルテフォルダ一覧を取得
    		String mgtDirPath = companyDirPath + File.separator + companydirs[k].getName()
    			+ File.separator + HmConst.KKANRI_FOLDER_NAME + File.separator + HmConst.KOKYAKU_KARTE_FOLDER_NAME;
			final File mgtdir = new File(mgtDirPath);
			if(!mgtdir.exists()){
				//ディレクトリが無ければcontinue;
				continue;
			}
			final File[] mgtdirs = mgtdir.listFiles();

    		//顧客カルテフォルダでループ
			for(int i=0; i < mgtdirs.length; i++){
				if(!mgtdirs[i].isDirectory()){
					continue;//フォルダでない場合はcontinue
				}
				// カルテ分割フォルダ
				String splitDirPath = mgtDirPath + File.separator + mgtdirs[i].getName();
				File splitDir = new File(splitDirPath);
				File[] splitDirs = splitDir.listFiles();
				for(File splitFile : splitDirs) {
					if(!splitFile.isDirectory()) continue;

					// 顧客コードフォルダ
					String kokyakuDirPath = splitDirPath + File.separator + splitFile.getName();
					String tempFolderPath = kokyakuDirPath + File.separator + HmConst.TEMP_FOLDER_NAME;
					try {
						GrFile.del(tempFolderPath);
					} catch (IOException e) {
						exceptionPrint(e);
	        			clog.warn("[hmme01703Proc]例外発生");
	        			warnFlg = true;
	        			continue;
					}
				}
			}
    	}

    	if(warnFlg){
    		clog.info("[hmma01703Proc]--------------------顧客カルテ画像削除バッチ処理を終了します（ワーニングあり）。 ");
    	}else{
    		clog.info("[hmma01703Proc]--------------------顧客カルテ画像削除バッチ処理を終了します（正常）。 ");
    	}
    	return;
    }

	/**
	 * POSレジ状態確認バッチ
	 *
	 * 以下を確認する
	 * ・しばらく同期していない
	 * ・最新にバージョンアップしていない
	 * ・最新OSバージョンにしていない
	 * @author kakuta
	 * @throws IOException
	 *
	 */
	public void hmma09071Proc() throws IOException {
		clog.info("[hmma09071Proc]--------------------POSレジ状態確認バッチ処理を開始します。 ");

		boolean warnFlg = false;	//警告発生フラグ

		//起動制御パラメータ取得
		final String procFlg = this.hmCommonLogic.getStrParam(null, null, "hmma09071.proc.flg");
		if(PROC_END.equals(procFlg)){
			//起動指示がない場合は処理終了
			clog.info("[hmma09071Proc]--------------------POSレジ状態確認バッチ処理を終了します（起動指示なし）。 ");
			return;
		}

		List<PosTermDto> posTermList = null;

		//しばらく同期していない端末を取得
		String notSyncTerm = "";
		Integer beforeDays = this.hmCommonLogic.getIntegerParam(null, null, "hmma09071.syncdate.beforedays");
		posTermList = this.posTermDao.selectSyncDateBefore(beforeDays);
		for (PosTermDto ptDto: posTermList) {
			notSyncTerm += ptDto.getCompanyCd() + "," + ptDto.getCoSyaMei() + "," + ptDto.getOfficeCd() + "," + ptDto.getOfName()
					+ "," + ptDto.getPotTermId() + "," + GrDate.timestampToStr(ptDto.getSyncDate(), "yyyy/MM/dd HH:mm:ss") + "\n";
		}
		//最新にバージョンアップしていない端末を取得（SG-Lite）
		//バージョン情報テキスト取得
		String notLatestVersion = "";
		String posversion = GrFile.getTextFile(
				hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
				File.separator +
				HmConst.ANDROID_POS_FOLDER_NAME +
				File.separator +
				HmConst.APPLICATION_UPDATE_FOLDER__NAME +
				File.separator +
				HmConst.POS_VERSION_FNAME, "utf-8");
		String[] posversionArray = posversion.split(",");
		Integer versionCd = Integer.parseInt(posversionArray[0]);
		posTermList = this.posTermDao.selectNotTermVersion(versionCd, HmConst.POS_TERM_POS_APP_KBN_SGLITE);
		for (PosTermDto ptDto: posTermList) {
			notLatestVersion += ptDto.getCompanyCd() + "," + ptDto.getCoSyaMei() + "," + ptDto.getOfficeCd() + "," + ptDto.getOfName()
				+ "," + ptDto.getPotTermId() + "," + ptDto.getTermVersion() + "\n";
		}
		//最新OSバージョンにしていない端末を取得（SG-Lite）
		String notLatestOSVersion = "";
		String osVersion = this.hmCommonLogic.getStrParam(null, null, "hmma09071.os.version");
		posTermList = this.posTermDao.selectNotOSVersion(osVersion, HmConst.POS_TERM_POS_APP_KBN_SGLITE);
		for (PosTermDto ptDto: posTermList) {
			notLatestOSVersion += ptDto.getCompanyCd() + "," + ptDto.getCoSyaMei() + "," + ptDto.getOfficeCd() + "," + ptDto.getOfName()
				+ "," + ptDto.getPotTermId() + "," + ptDto.getTermOsVersion() + "\n";
		}

		//最新にバージョンアップしていない端末を取得（PX-1000）
		//バージョン情報テキスト取得
		String notLatestVersionPx1000 = "";
		String posversionPx1000 = GrFile.getTextFile(
				hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) +
				File.separator +
				HmConst.ANDROID_POS_PX1000_FOLDER_NAME +
				File.separator +
				HmConst.APPLICATION_UPDATE_FOLDER__NAME +
				File.separator +
				HmConst.POS_VERSION_FNAME, "utf-8");
		String[] posversionArrayPx1000 = posversionPx1000.split(",");
		Integer versionCdPx1000 = Integer.parseInt(posversionArrayPx1000[0]);
		posTermList = this.posTermDao.selectNotTermVersion(versionCdPx1000, HmConst.POS_TERM_POS_APP_KBN_PX1000);
		for (PosTermDto ptDto: posTermList) {
			notLatestVersionPx1000 += ptDto.getCompanyCd() + "," + ptDto.getCoSyaMei() + "," + ptDto.getOfficeCd() + "," + ptDto.getOfName()
				+ "," + ptDto.getPotTermId() + "," + ptDto.getTermVersion() + "\n";
		}
		//最新OSバージョンにしていない端末を取得（PX-1000）
		String notLatestOSVersionPx1000 = "";
		String osVersionPx1000 = this.hmCommonLogic.getStrParam(null, null, "hmma09071.os.version.px1000");
		posTermList = this.posTermDao.selectNotOSVersion(osVersionPx1000, HmConst.POS_TERM_POS_APP_KBN_PX1000);
		for (PosTermDto ptDto: posTermList) {
			notLatestOSVersionPx1000 += ptDto.getCompanyCd() + "," + ptDto.getCoSyaMei() + "," + ptDto.getOfficeCd() + "," + ptDto.getOfName()
				+ "," + ptDto.getPotTermId() + "," + ptDto.getTermOsVersion() + "\n";
		}

		//--------------------
		//メール送信
		//--------------------

		//本システムのSMTPサーバ情報を設定
		this.hmMailSender.setSmtpSvrInfo();

		String rootUrl = hmProp.rPropStr("hm.webapp.root");
		String kankyou = "開発";
		try {
			kankyou = rootUrl.substring(rootUrl.indexOf("//") + 2, rootUrl.indexOf("."));
		} catch( Exception e ) {
			//Exceptionが発生した場合はスルーする。
		}

		//件名
		String subject = this.hmCommonLogic.getStrParam(null, null, "hmma09071.mail.subject") + "(" + kankyou + ")";
		//本文
		String body = this.hmCommonLogic.getStrParam(null, null, "hmma09071.mail.body");

		body = body.replace("[systemDateTime]", GrDate.getSysDateTimeStr("yyyy/MM/dd HH:mm:ss"));
		body = body.replace("[beforeDays]", GrDate.dateToStr(GrDate.addDate(GrDate.getSysDate(), -beforeDays), "yyyy/MM/dd"));
		body = body.replace("[notSyncTerm]", notSyncTerm);
		body = body.replace("[notLatestVersion]", notLatestVersion);
		body = body.replace("[notLatestOSVersion]", notLatestOSVersion);
		body = body.replace("[notLatestVersionPx1000]", notLatestVersionPx1000);
		body = body.replace("[notLatestOSVersionPx1000]", notLatestOSVersionPx1000);

		//送信者アドレス
		String fromMadd = this.hmCommonLogic.getStrParam(null, null, "hmma09071.mail.from.address");
		//送信者表示名
		String fromName = this.hmCommonLogic.getStrParam(null, null, "hmma09071.mail.from.name");
		//送信先
		List<String> sendToList = Arrays.asList(this.hmCommonLogic.getStrParam(null, null, "hmma09071.mail.to.address").split(","));

		//送信情報設定
		this.hmMailSender.setSendMailInfo(subject, body, sendToList, fromMadd, fromName, null, null, null);
		//送信
		this.hmMailSender.sendSimpleMail();

		if(warnFlg){
			clog.info("[hmma09071Proc]--------------------POSレジ状態確認バッチ処理を終了します（ワーニングあり）。 ");
		}else{
			clog.info("[hmma09071Proc]--------------------POSレジ状態確認バッチ処理を終了します（正常）。 ");
		}
		return;
	}

//************************************************************
//	LiveMembers お知らせ削除　ここから ikemoto
//************************************************************
    /**
     * LiveMembers お知らせ削除
     */
    @SuppressWarnings("unused")
	public void hmma090M6Proc(){

		clog.info("[hmma090M6Proc]--------------------LiveMembers お知らせ削除処理を開始します。 ");

		boolean warnFlg = false;	//警告発生フラグ

    	//起動制御パラメータ取得
    	final String procFlg = this.hmCommonLogic.getStrParam(null, null, "hmma090M6.proc.flg");
    	if(PROC_END.equals(procFlg)){
    		//起動指示がない場合は処理終了
    		clog.info("[hmma090M6Proc]--------------------LiveMembers お知らせ削除処理を終了します（起動指示なし）。 ");
    		return;
    	}

    	int delCnt = 0;
    	int limitCnt = 100;
    	List<ReservationOshiraseDto> reservationOshiraseDtoList = null;

        //公開済と公開予定のお知らせが合わせて100件を超えた場合、公開日の古いものから削除
    	boolean warnFlg_koukai = false;
    	List<ReservationOshiraseDto> companyCdDtoList = this.reservationOshiraseDao.selectCompanyKoukaiLimitOver(limitCnt);
    	if (companyCdDtoList != null) {
    		for (ReservationOshiraseDto companyCdDto : companyCdDtoList) {

    			//対象のお知らせ
    			reservationOshiraseDtoList = this.reservationOshiraseDao.selectKoukaiLimitOverByCompanyCd(companyCdDto.getCompanyCd(), limitCnt);
    			if (reservationOshiraseDtoList != null && reservationOshiraseDtoList.size() > 0) {

        			//削除
        			delCnt = this.reservationOshiraseDao.deleteKoukaiLimitOverByCompanyCd(companyCdDto.getCompanyCd(), limitCnt);

        			//画像フォルダ削除
        			warnFlg_koukai = delOshiraseImg(reservationOshiraseDtoList);

        			clog.info("[hmma090M6Proc]会社コード：" + companyCdDto.getCompanyCd() + " 公開済と公開予定のお知らせ削除：" + delCnt + "件]");

    			}
    			if (reservationOshiraseDtoList != null) {
    				reservationOshiraseDtoList.clear();
    			}
    			reservationOshiraseDtoList = null;

		        try{
                    Thread.sleep(500);
                }catch(InterruptedException e){}
    		}
    	}
    	if (reservationOshiraseDtoList != null) {
    		reservationOshiraseDtoList.clear();
    	}
		reservationOshiraseDtoList = null;

		if (warnFlg_koukai) {
			warnFlg = true;
		}

        //非公開のお知らせは編集日から6ヶ月経過すると削除
    	boolean warnFlg_hikoukai = false;
    	reservationOshiraseDtoList = this.reservationOshiraseDao.selectHikoukaiOver6Month();
		if (reservationOshiraseDtoList != null && reservationOshiraseDtoList.size() > 0) {

			//削除
			delCnt = this.reservationOshiraseDao.deleteHikoukaiOver6Month();

			//画像フォルダ削除
			warnFlg_hikoukai = delOshiraseImg(reservationOshiraseDtoList);

			clog.info("[hmma090M6Proc]非公開のお知らせ削除：" + delCnt + "件]");
    	}

    	if (reservationOshiraseDtoList != null) {
    		reservationOshiraseDtoList.clear();
    	}
		reservationOshiraseDtoList = null;

		if (warnFlg_hikoukai) {
			warnFlg = true;
		}

		if(warnFlg){
    		clog.info("[hmma090M6Proc]--------------------LiveMembers お知らせ削除処理を終了します（ワーニングあり）。 ");
    	}else{
    		clog.info("[hmma090M6Proc]--------------------LiveMembers お知らせ削除処理を終了します（正常）。 ");
    	}
    	return;

    }

    /**
     * お知らせ画像フォルダ削除
     *
     * @param reservationOshiraseDtoList
     * @return
     */
    private boolean delOshiraseImg(List<ReservationOshiraseDto> reservationOshiraseDtoList) {

    	String destDir = "";
    	boolean warnFlg = false;

		//画像フォルダ削除
		for (ReservationOshiraseDto reservationOshiraseDto : reservationOshiraseDtoList) {
			try {
        		//本番フォルダ
        		destDir =
        			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
        			HmConst.COMPANY_FOLDER_NAME + File.separator +
        			reservationOshiraseDto.getCompanyCd() + File.separator + HmConst.LM_FOLDER_NAME + File.separator + HmConst.LM_OSHIRASE_FOLDER_NAME + File.separator +
        			reservationOshiraseDto.getReservationOshiraseId() + File.separator;

        		//フォルダの削除
        		GrFile.del(destDir);

			} catch (Exception e) {

				exceptionPrint(e);
				clog.warn("[hmma090M6Proc]LiveMembers お知らせ フォルダ削除で例外発生[会社コード：" + reservationOshiraseDto.getCompanyCd() + "お知らせID：" + reservationOshiraseDto.getReservationOshiraseId() + "]");
				warnFlg = true;
			}

	        try{
                Thread.sleep(100);
            }catch(InterruptedException e){}
		}

		return warnFlg;
    }

//************************************************************
//	LiveMembers お知らせ削除　ここまで　ikemoto
//************************************************************

	/**
	 * RINX様向け店舗別日次集計バッチ
	 */
	public void hmma090N1Proc() {
		// 集計対象とする会社・店舗を取得する
		// （集計対象期間中の売上が１件も存在しない場合でも、当月売上０円の集計結果を作成するため、集計を行う会社の全店舗を取得する）
		List<SalesRinxOfficeSummaryDto> latestSummaryList = salesRinxOfficeSummaryDao.getSummaryTargetList();

		// 集計対象の会社・店舗が１件も存在しない場合は処理を抜ける
		if (latestSummaryList == null || latestSummaryList.size() == 0) return;

		clog.info("[hmma090N1Proc]--------------------RINX様向け店舗別日次集計バッチ処理を開始します。 ");

		// バッチ処理日の前日を取得する
		// （バッチ起動時刻が午前３時のためバッチ処理当日を集計期間に含める意味は無く、さらにバッチ処理日の月初～バッチ処理当日で集計をすると月末の売上が抜けてしまう為）
		Calendar procDate = Calendar.getInstance();
		procDate.setTime(GrDate.getSysDate());
		procDate.add(Calendar.DATE, -1);

		// 売上集計の期間（開始～終了）を取得する
		int yyyy = procDate.get(Calendar.YEAR);
		int mm = procDate.get(Calendar.MONTH) + 1;
		int dd = procDate.get(Calendar.DAY_OF_MONTH);
		Date startDate = GrDate.changeDate(yyyy, mm,  1);
		Date endDate = GrDate.changeDate(yyyy, mm, dd);
		String summaryStartDate = GrDate.dateToStr(startDate, "yyyyMMdd");
		String summaryEndDate   = GrDate.dateToStr(endDate, "yyyyMMdd");

		// 集計期間終了日が月末かどうかを確認する
		boolean isEndMonth = (dd == GrDate.getManthEnd(yyyy, mm));

		// 取得した会社・店舗の集計を行う
		for (SalesRinxOfficeSummaryDto latestSummary : latestSummaryList) {
			Integer companyCd = latestSummary.getCompanyCd();
			Integer officeCd = latestSummary.getOfficeCd();

			// 当月売上を集計する
			Integer currentMonthSales = salesRinxOfficeSummaryDao.getCurrentMonthSales(companyCd, officeCd,
					summaryStartDate, summaryEndDate);
			// 当日の初回来店後の初回売上（但し初回来店月内）の最高客単価を取得する
			Float currentNewUnitPrice = salesRinxOfficeSummaryDao.getCurrentMaxAdditionalAmount(companyCd, officeCd,
					summaryStartDate, summaryEndDate, true);
			// 当日の初回来店後の初回売上（但し初回来店月内）以外の最高客単価を取得する
			Float currentAdditionalAmount = salesRinxOfficeSummaryDao.getCurrentMaxAdditionalAmount(companyCd,
					officeCd, summaryStartDate, summaryEndDate, false);
			// 当月の紹介人数を取得する
			Integer currentIntroductionNumber = salesRinxOfficeSummaryDao.getCurrentIntroductionNumber(companyCd,
					officeCd, summaryStartDate, summaryEndDate);

			// 当月のサロンレジェンドを取得する
			Integer currentSalonLegend = salesRinxOfficeSummaryDao.getSalonLegend(companyCd, officeCd);
			String douki = hmCommonLogic.getStrParam(companyCd, null, "rinx.douki.jitenpo");
			// 当月のアビリティレジェンドを集計する
			Integer currentAbilityLegend = salesRinxOfficeSummaryDao.getAbilityLegend(companyCd, officeCd, douki);

			// 当月のイベントランキングを取得する
			Integer currentEventRanking = GrNumeric.convNull(rinxEventTeamDao.getRank(companyCd, officeCd), 0);

			//今月サロン総お役立ち
			Integer totalUsefulness = 0;
			//売上金額(入金ベース)取得
			totalUsefulness += salesRinxOfficeSummaryDao.getSalesDepositBase(companyCd, officeCd, startDate, endDate, null);
			//売掛支払金額取得
			totalUsefulness += salesRinxOfficeSummaryDao.getAccountsPayable(companyCd, officeCd, startDate, endDate, null);
			//インポート売掛支払金額取得 ※インポート売掛は追加しかない。
			totalUsefulness += salesRinxOfficeSummaryDao.getImportAccountsPayable(companyCd, officeCd, startDate, endDate, null);
			//チケット解約返金額取得
			totalUsefulness += salesRinxOfficeSummaryDao.getTicketCancellationRefund(companyCd, officeCd, startDate, endDate, null);

			//今月サロン平均新規単価
			Float newUnitPrice = 0.0F;
			//新規客契約高取得
			Integer newCustomerContractAmount = salesRinxOfficeSummaryDao.getNewUnitPricenewUnitPrice(companyCd, officeCd, startDate, endDate, null);
			//新規客数取得
			Integer newCustomers = salesRinxOfficeSummaryDao.getNewCustomers(companyCd, officeCd, startDate, endDate, null);
			if (newCustomers != 0) {
				newUnitPrice = newCustomerContractAmount.floatValue() / newCustomers.floatValue();
			}

			//今月サロン追加総お役立ち
			Integer additionalHelpful = 0;
			//追加売上金額(入金ベース)取得
			additionalHelpful += salesRinxOfficeSummaryDao.getAdditionalSalesDepositBase(companyCd, officeCd, startDate, endDate, null);
			//追加売掛支払金額取得
			additionalHelpful += salesRinxOfficeSummaryDao.getAdditionalAccountsPayable(companyCd, officeCd, startDate, endDate, null);
			//インポート売掛支払金額取得 ※インポート売掛は追加しかない。
			additionalHelpful += salesRinxOfficeSummaryDao.getImportAccountsPayable(companyCd, officeCd, startDate, endDate, null);

			//今月アビリティ単価
			Float abilityUnitPrice = 0.0F;
			//アビリティ実来店数取得
			Integer abilityVisits = salesRinxOfficeSummaryDao.getAbilityVisits(companyCd, officeCd, startDate, endDate);
			if (abilityVisits != 0) {
				abilityUnitPrice = totalUsefulness.floatValue() / abilityVisits.floatValue();
			}

			// 前日までの前月売上・月間売上最高額・新規単価・追加額・紹介人数を初期化する
			Integer lastMonthSales = 0;
			Integer beforeMaxSales = 0;
			Float beforeNewUnitPrice = (float) 0.0;
			Float beforeAdditionalAmount = (float) 0.0;
			Integer beforeIntroductionNumber = 0;

			//先月分新規単価・追加額・紹介人数を初期化する
			Float beforeLmMaxNewUnitPrice = (float) 0.0;
			Float beforeLmAdditionalAmount = (float) 0.0;
			Integer beforeLmMaxIntroductionNumber = 0;

			//過去最高新規単価・追加額・紹介人数を初期化する
			Float beforeRhMaxNewUnitPrice = (float) 0.0;
			Float beforeRhMaxAdditionalAmount = (float) 0.0;
			Integer beforeRhMaxIntroductionNumber = 0;

			//以前の過去最高新規単価・追加額・紹介人数を初期化する
			Float beforePrRhMaxNewUnitPrice = (float) 0.0;
			Float beforePrRhMaxAdditionalAmount = (float) 0.0;
			Integer beforePrRhMaxIntroductionNumber = 0;

			// 前日集計のサロンレジェンド
			Integer beforeSalonLegend = 0;
			// 前日集計のアビリティレジェンド
			Integer beforeAbilityLegend = 0;
			// 以前のサロンレジェンド
			Integer beforeLmSalonLegend = 0;
			// 以前のアビリティレジェンド
			Integer beforeLmAbilityLegend = 0;
			// 以前の先月のイベントランキング
			Integer beforeLmEventRanking = 0;

			Integer lmTotalUsefulness = 0;			//先月総お役立ち
			Float lmNewUnitPrice = 0.0F;			//先月新規単価
			Integer lmAdditionalHelpful = 0;		//先月追加お役立ち
			Float lmAbilityUnitPrice = 0.0F;		//先月アビリティ単価

			Integer rhTotalUsefulness = 0;			//最高総お役立ち
			Integer prRhTotalUsefulness = 0;		//以前の最高総お役立ち
			Float rhNewUnitPrice = 0.0F;			//最高新規単価
			Float prRhNewUnitPrice = 0.0F;			//以前の最高新規単価
			Integer rhAdditionalHelpful = 0;		//最高追加お役立ち
			Integer prRhAdditionalHelpful = 0;		//以前の最高追加お役立ち
			Float rhAbilityUnitPrice = 0.0F;		//最高アビリティ単価
			Float prRhAbilityUnitPrice = 0.0F;		//以前の最高アビリティ単価

			// 前日までの集計結果を取得する
			SalesRinxOfficeSummaryDto beforeSummary = salesRinxOfficeSummaryDao.selectById(companyCd, officeCd);
			if (beforeSummary != null) {
				// 前日までの前月売上・月間売上最高額・新規単価・追加額・紹介人数(当月、先月、過去最高、以前の過去最高)を取得する
				lastMonthSales = beforeSummary.getLastMonthSales();
				beforeMaxSales = beforeSummary.getMaxSales();
				beforeNewUnitPrice = beforeSummary.getMaxNewUnitPrice();
				beforeAdditionalAmount = beforeSummary.getMaxAdditionalAmount();
				beforeIntroductionNumber = beforeSummary.getMaxIntroductionNumber();
				beforeLmMaxNewUnitPrice = beforeSummary.getLmMaxNewUnitPrice();
				beforeLmAdditionalAmount = beforeSummary.getLmMaxAdditionalAmount();
				beforeLmMaxIntroductionNumber = beforeSummary.getLmMaxIntroductionNumber();
				beforeRhMaxNewUnitPrice = beforeSummary.getRhMaxNewUnitPrice();
				beforeRhMaxAdditionalAmount = beforeSummary.getRhMaxAdditionalAmount();
				beforeRhMaxIntroductionNumber = beforeSummary.getRhMaxIntroductionNumber();
				beforePrRhMaxNewUnitPrice = beforeSummary.getPrRhMaxNewUnitPrice();
				beforePrRhMaxAdditionalAmount = beforeSummary.getPrRhMaxAdditionalAmount();
				beforePrRhMaxIntroductionNumber = beforeSummary.getPrRhMaxIntroductionNumber();

				beforeSalonLegend = beforeSummary.getSalonLegend();
				beforeAbilityLegend = beforeSummary.getAbilityLegend();
				beforeLmSalonLegend = beforeSummary.getLmSalonLegend();
				beforeLmAbilityLegend = beforeSummary.getLmAbilityLegend();
				beforeLmEventRanking = beforeSummary.getLmEventRanking();

				lmTotalUsefulness = beforeSummary.getLmTotalUsefulness();		//先月総お役立ち
				lmNewUnitPrice = beforeSummary.getLmNewUnitPrice();				//先月新規単価
				lmAdditionalHelpful = beforeSummary.getLmAdditionalHelpful();	//先月追加お役立ち
				lmAbilityUnitPrice = beforeSummary.getLmAbilityUnitPrice();		//先月追加お役立ち

				rhTotalUsefulness = beforeSummary.getRhTotalUsefulness();			//最高総お役立ち
				prRhTotalUsefulness = beforeSummary.getPrRhTotalUsefulness();		//以前の最高総お役立ち
				rhNewUnitPrice = beforeSummary.getRhNewUnitPrice();					//最高新規単価
				prRhNewUnitPrice = beforeSummary.getPrRhNewUnitPrice();				//以前の最高新規単価
				rhAdditionalHelpful = beforeSummary.getRhAdditionalHelpful();		//最高追加お役立ち
				prRhAdditionalHelpful = beforeSummary.getPrRhAdditionalHelpful();	//以前の最高追加お役立ち
				rhAbilityUnitPrice = beforeSummary.getRhAbilityUnitPrice();			//最高アビリティ単価
				prRhAbilityUnitPrice = beforeSummary.getPrRhAbilityUnitPrice();		//以前の最高アビリティ単価
			}

			// 過去最高額の新規単価・追加額・紹介人数を当日の集計結果と比較して大きい値を設定する
			latestSummary.setRhMaxNewUnitPrice(Math.max(currentNewUnitPrice, beforeRhMaxNewUnitPrice));
			latestSummary.setRhMaxAdditionalAmount(Math.max(currentAdditionalAmount, beforeRhMaxAdditionalAmount));
			latestSummary
					.setRhMaxIntroductionNumber(Math.max(currentIntroductionNumber, beforeRhMaxIntroductionNumber));

			//以前の過去最高額新規単価・追加額・紹介人数を設定
			if (currentNewUnitPrice.compareTo(beforeRhMaxNewUnitPrice) > 0) {
				latestSummary.setPrRhMaxNewUnitPrice(beforeRhMaxNewUnitPrice);
			} else if (currentNewUnitPrice.compareTo(beforeRhMaxNewUnitPrice) == 0) {
				latestSummary.setPrRhMaxNewUnitPrice(beforePrRhMaxNewUnitPrice);
			} else if (currentNewUnitPrice.compareTo(beforePrRhMaxNewUnitPrice) > 0) {
				latestSummary.setPrRhMaxNewUnitPrice(currentNewUnitPrice);
			} else {
				latestSummary.setPrRhMaxNewUnitPrice(beforePrRhMaxNewUnitPrice);
			}

			if (currentAdditionalAmount.compareTo(beforeRhMaxAdditionalAmount) > 0) {
				latestSummary.setPrRhMaxAdditionalAmount(beforeRhMaxAdditionalAmount);
			} else if (currentAdditionalAmount.compareTo(beforeRhMaxAdditionalAmount) == 0) {
				latestSummary.setPrRhMaxAdditionalAmount(beforePrRhMaxAdditionalAmount);
			} else if (currentAdditionalAmount.compareTo(beforePrRhMaxAdditionalAmount) > 0) {
				latestSummary.setPrRhMaxAdditionalAmount(currentAdditionalAmount);
			} else {
				latestSummary.setPrRhMaxAdditionalAmount(beforePrRhMaxAdditionalAmount);
			}

			if (currentIntroductionNumber.compareTo(beforeRhMaxIntroductionNumber) > 0) {
				latestSummary.setPrRhMaxIntroductionNumber(beforeRhMaxIntroductionNumber);
			} else if (currentIntroductionNumber.compareTo(beforeRhMaxIntroductionNumber) == 0) {
				latestSummary.setPrRhMaxIntroductionNumber(beforePrRhMaxIntroductionNumber);
			} else if (currentIntroductionNumber.compareTo(beforePrRhMaxIntroductionNumber) > 0) {
				latestSummary.setPrRhMaxIntroductionNumber(currentIntroductionNumber);
			} else {
				latestSummary.setPrRhMaxIntroductionNumber(beforePrRhMaxIntroductionNumber);
			}

			// サロンレジェンドを設定
			if (beforeSalonLegend == 0 || currentSalonLegend == null) {
				//順位が0の場合必ず更新を行う。
				if (currentSalonLegend == null) {
					latestSummary.setSalonLegend(beforeSalonLegend);
				} else {
					latestSummary.setSalonLegend(currentSalonLegend);
				}
				latestSummary.setLmSalonLegend(beforeLmSalonLegend);
			} else {
				latestSummary.setSalonLegend(Math.min(currentSalonLegend, beforeSalonLegend));
				if (currentSalonLegend.compareTo(beforeSalonLegend) < 0) {
					latestSummary.setLmSalonLegend(beforeSalonLegend);
				} else if (currentSalonLegend.compareTo(beforeSalonLegend) == 0) {
					if (currentAbilityLegend.compareTo(beforeAbilityLegend) > 0) {
						//前回と今回のサロンレジェンドが変わらず、アビリティレジェンドが変わった場合、今回の順位を設定する
						latestSummary.setLmSalonLegend(currentSalonLegend);
					} else {
						latestSummary.setLmSalonLegend(beforeLmSalonLegend);
					}
				} else {
					if (beforeLmSalonLegend == 0 || currentSalonLegend.compareTo(beforeLmSalonLegend) <= 0) {
						//以前のサロンレジェンドが0もしくは今回のサロンレジェンド(2番目に大きいサロンレジェンド)が以前のサロンレジェンドを上回っていた場合
						latestSummary.setLmSalonLegend(currentSalonLegend);
					} else {
						latestSummary.setLmSalonLegend(beforeLmSalonLegend);
					}
				}
			}

			// アビリティレジェンドを設定
			latestSummary.setAbilityLegend(Math.max(currentAbilityLegend, beforeAbilityLegend));
			if (currentAbilityLegend.compareTo(beforeAbilityLegend) > 0) {
				latestSummary.setLmAbilityLegend(beforeAbilityLegend);
			} else if (currentAbilityLegend.compareTo(beforeAbilityLegend) == 0) {
				latestSummary.setLmAbilityLegend(beforeLmAbilityLegend);
			} else if (currentAbilityLegend.compareTo(beforeLmAbilityLegend) > 0) {
				latestSummary.setLmAbilityLegend(currentAbilityLegend);
			} else {
				latestSummary.setLmAbilityLegend(beforeLmAbilityLegend);
			}

			if (isEndMonth) {
				// バッチ処理日が月末の場合
				// 最新の集計結果の「当月売上」に０を設定する
				latestSummary.setCurrentMonthSales(0);
				// 最新の集計結果の「前月売上」に当月売上を設定する
				latestSummary.setLastMonthSales(currentMonthSales);
				// 月間最高売上に前日までの集計結果の月間最高売上と当月売上のうち大きいほうを設定する
				latestSummary.setMaxSales(Math.max(currentMonthSales, beforeMaxSales));
				// 当月の新規単価・追加額・紹介人数を0に設定する
				latestSummary.setMaxNewUnitPrice((float) 0.0);
				latestSummary.setMaxAdditionalAmount((float) 0.0);
				latestSummary.setMaxIntroductionNumber(0);
				// 先月の新規単価・追加額・紹介人数を当日と前日までの集計結果と比較して大きい値を設定する
				latestSummary.setLmMaxNewUnitPrice(Math.max(currentNewUnitPrice, beforeNewUnitPrice));
				latestSummary.setLmMaxAdditionalAmount(Math.max(currentAdditionalAmount, beforeAdditionalAmount));
				latestSummary.setLmMaxIntroductionNumber(Math.max(currentIntroductionNumber, beforeIntroductionNumber));
				latestSummary.setEventRanking(0);						//今月のイベントランキング
				latestSummary.setLmEventRanking(currentEventRanking);	//先月のイベントランキング

				latestSummary.setTotalUsefulness(0);							//今月総お役立ち
				latestSummary.setLmTotalUsefulness(totalUsefulness);			//先月総お役立ち
				latestSummary.setNewUnitPrice(0.0F);							//今月新規単価
				latestSummary.setLmNewUnitPrice(newUnitPrice);					//先月新規単価
				latestSummary.setAdditionalHelpful(0);							//今月追加お役立ち
				latestSummary.setLmAdditionalHelpful(additionalHelpful);		//先月追加お役立ち
				latestSummary.setAbilityUnitPrice(0.0F);						//今月アビリティ単価
				latestSummary.setLmAbilityUnitPrice(abilityUnitPrice);			//先月アビリティ単価
				if(totalUsefulness.compareTo(rhTotalUsefulness) > 0 ) {
					latestSummary.setRhTotalUsefulness(totalUsefulness);		//最高総お役立ち
					latestSummary.setPrRhTotalUsefulness(rhTotalUsefulness);	//以前の最高総お役立ち
				} else {
					latestSummary.setRhTotalUsefulness(rhTotalUsefulness);		//最高総お役立ち
					latestSummary.setPrRhTotalUsefulness(prRhTotalUsefulness);	//以前の最高総お役立ち
				}
				if(newUnitPrice.compareTo(rhNewUnitPrice) > 0 ) {
					latestSummary.setRhNewUnitPrice(newUnitPrice);				//最高新規単価
					latestSummary.setPrRhNewUnitPrice(rhNewUnitPrice);			//以前の最高新規単価
				} else {
					latestSummary.setRhNewUnitPrice(rhNewUnitPrice);			//最高新規単価
					latestSummary.setPrRhNewUnitPrice(prRhNewUnitPrice);		//以前の最高新規単価
				}
				if(additionalHelpful.compareTo(rhAdditionalHelpful) > 0 ) {
					latestSummary.setRhAdditionalHelpful(additionalHelpful);		//最高追加お役立ち
					latestSummary.setPrRhAdditionalHelpful(rhAdditionalHelpful);	//以前の最高追加お役立ち
				} else {
					latestSummary.setRhAdditionalHelpful(rhAdditionalHelpful);		//最高追加お役立ち
					latestSummary.setPrRhAdditionalHelpful(prRhAdditionalHelpful);	//以前の最高追加お役立ち
				}
				if(abilityUnitPrice.compareTo(rhAbilityUnitPrice) > 0 ) {
					latestSummary.setRhAbilityUnitPrice(abilityUnitPrice);		//最高アビリティ単価
					latestSummary.setPrRhAbilityUnitPrice(rhAbilityUnitPrice);	//以前の最高アビリティ単価
				} else {
					latestSummary.setRhAbilityUnitPrice(rhAbilityUnitPrice);		//最高アビリティ単価
					latestSummary.setPrRhAbilityUnitPrice(prRhAbilityUnitPrice);	//以前の最高アビリティ単価
				}
			} else {
				// バッチ処理日が月末以外の場合
				// 最新の集計結果の「当月売上」に当月売上を設定する
				latestSummary.setCurrentMonthSales(currentMonthSales);
				// 最新の集計結果の「前月売上」に前日までの集計結果の「前月売上」を設定する
				latestSummary.setLastMonthSales(lastMonthSales);
				// 最新の集計結果の「月間最高売上」に前日までの集計結果の月間最高売上を設定する
				latestSummary.setMaxSales(beforeMaxSales);
				// 当月の新規単価・追加額・紹介人数を前日までの集計結果と比較して大きい値を設定する
				latestSummary.setMaxNewUnitPrice(Math.max(currentNewUnitPrice, beforeNewUnitPrice));
				latestSummary.setMaxAdditionalAmount(Math.max(currentAdditionalAmount, beforeAdditionalAmount));
				latestSummary.setMaxIntroductionNumber(Math.max(currentIntroductionNumber, beforeIntroductionNumber));
				// 先月の新規単価・追加額・紹介人数を前日までの集計結果の新規単価・追加額・紹介人数
				latestSummary.setLmMaxNewUnitPrice(beforeLmMaxNewUnitPrice);
				latestSummary.setLmMaxAdditionalAmount(beforeLmAdditionalAmount);
				latestSummary.setLmMaxIntroductionNumber(beforeLmMaxIntroductionNumber);
				latestSummary.setEventRanking(currentEventRanking);		//今月のイベントランキング
				latestSummary.setLmEventRanking(beforeLmEventRanking);	//先月のイベントランキング

				latestSummary.setTotalUsefulness(totalUsefulness);				//今月総お役立ち
				latestSummary.setLmTotalUsefulness(lmTotalUsefulness);			//先月総お役立ち
				latestSummary.setNewUnitPrice(newUnitPrice);					//今月新規単価
				latestSummary.setLmNewUnitPrice(lmNewUnitPrice);				//先月新規単価
				latestSummary.setAdditionalHelpful(additionalHelpful);			//今月追加お役立ち
				latestSummary.setLmAdditionalHelpful(lmAdditionalHelpful);		//先月追加お役立ち
				latestSummary.setAbilityUnitPrice(abilityUnitPrice);			//今月アビリティ単価
				latestSummary.setLmAbilityUnitPrice(lmAbilityUnitPrice);		//先月アビリティ単価

				latestSummary.setRhTotalUsefulness(rhTotalUsefulness);			//最高総お役立ち
				latestSummary.setPrRhTotalUsefulness(prRhTotalUsefulness);	//以前の最高総お役立ち
				latestSummary.setRhNewUnitPrice(rhNewUnitPrice);				//最高新規単価
				latestSummary.setPrRhNewUnitPrice(prRhNewUnitPrice);			//以前の最高新規単価
				latestSummary.setRhAdditionalHelpful(rhAdditionalHelpful);		//最高追加お役立ち
				latestSummary.setPrRhAdditionalHelpful(prRhAdditionalHelpful);	//以前の最高追加お役立ち
				latestSummary.setRhAbilityUnitPrice(rhAbilityUnitPrice);		//最高アビリティ単価
				latestSummary.setPrRhAbilityUnitPrice(prRhAbilityUnitPrice);	//以前の最高アビリティ単価
			}

			if (beforeSummary != null) {
				// 前日までの集計結果が存在する場合は集計結果を更新する
				salesRinxOfficeSummaryDao.update(latestSummary);
			} else {
				// 前日までの集計結果が存在しない場合は集計結果を新規登録する
				salesRinxOfficeSummaryDao.insert(latestSummary);
			}
		}

		clog.info("[hmma090N1Proc]--------------------RINX様向け店舗別日次集計バッチ処理を終了します。 ");

		return;
	}

	/**
	 * RINX様向け担当者別日次集計バッチ
	 */
	public void hmma090N2Proc() {
		// 集計対象とする会社・担当者を取得する
		// （集計対象期間中の売上が１件も存在しない場合でも、当月売上０円の集計結果を作成するため、集計を行う会社の全担当者を取得する）
		List<SalesRinxStaffSummaryDto> latestSummaryList = salesRinxStaffSummaryDao.getSummaryTargetList();

		// 集計対象の会社・担当者が１件も存在しない場合は処理を抜ける
		if (latestSummaryList == null || latestSummaryList.size() == 0) return;

		clog.info("[hmma090N2Proc]--------------------RINX様向け担当者別日次集計バッチ処理を開始します。 ");

		// バッチ処理日の前日を取得する
		// （バッチ起動時刻が午前３時のためバッチ処理当日を集計期間に含める意味は無く、さらにバッチ処理日の月初～バッチ処理当日で集計をすると月末の売上が抜けてしまう為）
		Calendar procDate = Calendar.getInstance();
		procDate.setTime(GrDate.getSysDate());
		procDate.add(Calendar.DATE, -1);

		// 売上集計の期間（開始～終了）を取得する
		int yyyy = procDate.get(Calendar.YEAR);
		int mm = procDate.get(Calendar.MONTH) + 1;
		int dd = procDate.get(Calendar.DAY_OF_MONTH);
		Date startDate = GrDate.changeDate(yyyy, mm,  1);
		Date endDate = GrDate.changeDate(yyyy, mm, dd);
		String summaryStartDate = GrDate.dateToStr(startDate, "yyyyMMdd");
		String summaryEndDate = GrDate.dateToStr(endDate, "yyyyMMdd");

		// 集計期間終了日が月末かどうかを確認する
		boolean isEndMonth = (dd == GrDate.getManthEnd(yyyy, mm));

		// 取得した会社・担当者の集計を行う
		for (SalesRinxStaffSummaryDto latestSummary : latestSummaryList) {
			Integer companyCd = latestSummary.getCompanyCd();
			String haUserId = latestSummary.getHaUserId();

			// 当月売上を集計する
			Integer currentMonthSales = salesRinxStaffSummaryDao.getCurrentMonthSales(companyCd, haUserId,
					summaryStartDate, summaryEndDate);
			// 当日の初回来店後の初回売上（但し初回来店月内）の最高客単価を取得する
			Float currentNewUnitPrice = salesRinxStaffSummaryDao.getCurrentMaxAdditionalAmount(companyCd, haUserId,
					summaryStartDate, summaryEndDate, true);
			// 当日の初回来店後の初回売上（但し初回来店月内）以外の最高客単価を取得する
			Float currentAdditionalAmount = salesRinxStaffSummaryDao.getCurrentMaxAdditionalAmount(companyCd, haUserId,
					summaryStartDate, summaryEndDate, false);
			// 当月の紹介人数を取得する
			Integer currentIntroductionNumber = salesRinxStaffSummaryDao.getCurrentIntroductionNumber(companyCd,
					haUserId, summaryStartDate, summaryEndDate);

			//当月のサロンレジェンドを取得する
			Integer currentSalonLegend = salesRinxStaffSummaryDao.getSalonLegend(companyCd, haUserId);
			String douki = hmCommonLogic.getStrParam(companyCd, null, "rinx.douki.jitenpo");
			//当月のアビリティレジェンドを集計する
			Integer currentAbilityLegend = salesRinxStaffSummaryDao.getAbilityLegend(companyCd, haUserId, douki);

			//今月サロン総お役立ち
			Integer totalUsefulness = 0;
			//売上金額(入金ベース)取得
			totalUsefulness += salesRinxOfficeSummaryDao.getSalesDepositBase(companyCd, null, startDate, endDate, haUserId);
			//売掛支払金額取得
			totalUsefulness += salesRinxOfficeSummaryDao.getAccountsPayable(companyCd, null, startDate, endDate, haUserId);
			//インポート売掛支払金額取得 ※インポート売掛は追加しかない。
			totalUsefulness += salesRinxOfficeSummaryDao.getImportAccountsPayable(companyCd, null, startDate, endDate, haUserId);
			//チケット解約返金額取得
			totalUsefulness += salesRinxOfficeSummaryDao.getTicketCancellationRefund(companyCd, null, startDate, endDate, haUserId);

			//今月サロン平均新規単価
			Float newUnitPrice = 0.0F;
			//新規客契約高取得
			Integer newCustomerContractAmount = salesRinxOfficeSummaryDao.getNewUnitPricenewUnitPrice(companyCd, null, startDate, endDate, haUserId);
			//新規客数取得
			Integer newCustomers = salesRinxOfficeSummaryDao.getNewCustomers(companyCd, null, startDate, endDate, haUserId);
			if (newCustomers != 0) {
				newUnitPrice = newCustomerContractAmount.floatValue() / newCustomers.floatValue();
			}

			//今月サロン追加総お役立ち
			Integer additionalHelpful = 0;
			//追加売上金額(入金ベース)取得
			additionalHelpful += salesRinxOfficeSummaryDao.getAdditionalSalesDepositBase(companyCd, null, startDate, endDate, haUserId);
			//追加売掛支払金額取得
			additionalHelpful += salesRinxOfficeSummaryDao.getAdditionalAccountsPayable(companyCd, null, startDate, endDate, haUserId);
			//インポート売掛支払金額取得 ※インポート売掛は追加しかない。
			additionalHelpful += salesRinxOfficeSummaryDao.getImportAccountsPayable(companyCd, null, startDate, endDate, haUserId);

			//今月個人追加件数
			Integer additionalNumber = salesRinxStaffSummaryDao.getAdditionalNumber(companyCd, startDate, endDate, haUserId);

			// 前日までの前月売上・月間売上最高額・新規単価・追加額・紹介人数を初期化する
			Integer lastMonthSales = 0;
			Integer beforeMaxSales = 0;
			Float beforeNewUnitPrice = (float) 0.0;
			Float beforeAdditionalAmount = (float) 0.0;
			Integer beforeIntroductionNumber = 0;

			//先月分新規単価・追加額・紹介人数を初期化する
			Float beforeLmMaxNewUnitPrice = (float) 0.0;
			Float beforeLmAdditionalAmount = (float) 0.0;
			Integer beforeLmMaxIntroductionNumber = 0;

			//過去最高新規単価・追加額・紹介人数を初期化する
			Float beforeRhMaxNewUnitPrice = (float) 0.0;
			Float beforeRhMaxAdditionalAmount = (float) 0.0;
			Integer beforeRhMaxIntroductionNumber = 0;

			//以前の過去最高新規単価・追加額・紹介人数を初期化する
			Float beforePrRhMaxNewUnitPrice = (float) 0.0;
			Float beforePrRhMaxAdditionalAmount = (float) 0.0;
			Integer beforePrRhMaxIntroductionNumber = 0;

			// 前日集計のサロンレジェンド
			Integer beforeSalonLegend = 0;
			// 前日集計のアビリティレジェンド
			Integer beforeAbilityLegend = 0;
			// 以前のサロンレジェンド
			Integer beforeLmSalonLegend = 0;
			// 以前のアビリティレジェンド
			Integer beforeLmAbilityLegend = 0;

			Integer lmTotalUsefulness = 0;			//先月総お役立ち
			Float lmNewUnitPrice = 0.0F;			//先月新規単価
			Integer lmAdditionalHelpful = 0;		//先月追加お役立ち
			Integer lmAdditionalNumber = 0;			//先月追加件数

			Integer rhTotalUsefulness = 0;			//最高総お役立ち
			Integer prRhTotalUsefulness = 0;		//以前の最高総お役立ち
			Float rhNewUnitPrice = 0.0F;			//最高新規単価
			Float prRhNewUnitPrice = 0.0F;			//以前の最高新規単価
			Integer rhAdditionalHelpful = 0;		//最高追加お役立ち
			Integer prRhAdditionalHelpful = 0;		//以前の最高追加お役立ち
			Integer rhAdditionalNumber = 0;			//最高追加件数
			Integer prRhAdditionalNumber = 0;		//以前の最高追加件数

			// 前日までの集計結果を取得する
			SalesRinxStaffSummaryDto beforeSummary = salesRinxStaffSummaryDao.selectById(companyCd, haUserId);
			if (beforeSummary != null) {

				// 前日までの前月売上・月間売上最高額・新規単価・追加額・紹介人数(当月、先月、過去最高、以前の過去最高)を取得する
				lastMonthSales = beforeSummary.getLastMonthSales();
				beforeMaxSales = beforeSummary.getMaxSales();
				beforeNewUnitPrice = beforeSummary.getMaxNewUnitPrice();
				beforeAdditionalAmount = beforeSummary.getMaxAdditionalAmount();
				beforeIntroductionNumber = beforeSummary.getMaxIntroductionNumber();
				beforeLmMaxNewUnitPrice = beforeSummary.getLmMaxNewUnitPrice();
				beforeLmAdditionalAmount = beforeSummary.getLmMaxAdditionalAmount();
				beforeLmMaxIntroductionNumber = beforeSummary.getLmMaxIntroductionNumber();
				beforeRhMaxNewUnitPrice = beforeSummary.getRhMaxNewUnitPrice();
				beforeRhMaxAdditionalAmount = beforeSummary.getRhMaxAdditionalAmount();
				beforeRhMaxIntroductionNumber = beforeSummary.getRhMaxIntroductionNumber();
				beforePrRhMaxNewUnitPrice = beforeSummary.getPrRhMaxNewUnitPrice();
				beforePrRhMaxAdditionalAmount = beforeSummary.getPrRhMaxAdditionalAmount();
				beforePrRhMaxIntroductionNumber = beforeSummary.getPrRhMaxIntroductionNumber();

				beforeSalonLegend = beforeSummary.getSalonLegend();
				beforeAbilityLegend = beforeSummary.getAbilityLegend();
				beforeLmSalonLegend = beforeSummary.getLmSalonLegend();
				beforeLmAbilityLegend = beforeSummary.getLmAbilityLegend();

				lmTotalUsefulness = beforeSummary.getLmTotalUsefulness();		//先月総お役立ち
				lmNewUnitPrice = beforeSummary.getLmNewUnitPrice();				//先月新規単価
				lmAdditionalHelpful = beforeSummary.getLmAdditionalHelpful();	//先月追加お役立ち
				lmAdditionalNumber = beforeSummary.getLmAdditionalNumber();		//先月追加お役立ち

				rhTotalUsefulness = beforeSummary.getRhTotalUsefulness();			//最高総お役立ち
				prRhTotalUsefulness = beforeSummary.getPrRhTotalUsefulness();		//以前の最高総お役立ち
				rhNewUnitPrice = beforeSummary.getRhNewUnitPrice();					//最高新規単価
				prRhNewUnitPrice = beforeSummary.getPrRhNewUnitPrice();				//以前の最高新規単価
				rhAdditionalHelpful = beforeSummary.getRhAdditionalHelpful();		//最高追加お役立ち
				prRhAdditionalHelpful = beforeSummary.getPrRhAdditionalHelpful();	//以前の最高追加お役立ち
				rhAdditionalNumber = beforeSummary.getRhAdditionalNumber();			//最高追加件数
				prRhAdditionalNumber = beforeSummary.getPrRhAdditionalNumber();		//以前の最高追加件数
			}

			// 当月の追加額を前日までの集計結果と比較して大きい値を設定する
			latestSummary.setMaxAdditionalAmount(Math.max(currentAdditionalAmount, beforeAdditionalAmount));

			// 過去最高額の新規単価・追加額・紹介人数を当日の集計結果と比較して大きい値を設定する
			latestSummary.setRhMaxNewUnitPrice(Math.max(currentNewUnitPrice, beforeRhMaxNewUnitPrice));
			latestSummary.setRhMaxAdditionalAmount(Math.max(currentAdditionalAmount, beforeRhMaxAdditionalAmount));
			latestSummary
					.setRhMaxIntroductionNumber(Math.max(currentIntroductionNumber, beforeRhMaxIntroductionNumber));

			//以前の過去最高額新規単価・追加額・紹介人数を設定
			if (currentNewUnitPrice.compareTo(beforeRhMaxNewUnitPrice) > 0) {
				latestSummary.setPrRhMaxNewUnitPrice(beforeRhMaxNewUnitPrice);
			} else if (currentNewUnitPrice.compareTo(beforeRhMaxNewUnitPrice) == 0) {
				latestSummary.setPrRhMaxNewUnitPrice(beforePrRhMaxNewUnitPrice);
			} else if (currentNewUnitPrice.compareTo(beforePrRhMaxNewUnitPrice) > 0) {
				latestSummary.setPrRhMaxNewUnitPrice(currentNewUnitPrice);
			} else {
				latestSummary.setPrRhMaxNewUnitPrice(beforePrRhMaxNewUnitPrice);
			}

			if (currentAdditionalAmount.compareTo(beforeRhMaxAdditionalAmount) > 0) {
				latestSummary.setPrRhMaxAdditionalAmount(beforeRhMaxAdditionalAmount);
			} else if (currentAdditionalAmount.compareTo(beforeRhMaxAdditionalAmount) == 0) {
				latestSummary.setPrRhMaxAdditionalAmount(beforePrRhMaxAdditionalAmount);
			} else if (currentAdditionalAmount.compareTo(beforePrRhMaxAdditionalAmount) > 0) {
				latestSummary.setPrRhMaxAdditionalAmount(currentAdditionalAmount);
			} else {
				latestSummary.setPrRhMaxAdditionalAmount(beforePrRhMaxAdditionalAmount);
			}

			if (currentIntroductionNumber.compareTo(beforeRhMaxIntroductionNumber) > 0) {
				latestSummary.setPrRhMaxIntroductionNumber(beforeRhMaxIntroductionNumber);
			} else if (currentIntroductionNumber.compareTo(beforeRhMaxIntroductionNumber) == 0) {
				latestSummary.setPrRhMaxIntroductionNumber(beforePrRhMaxIntroductionNumber);
			} else if (currentIntroductionNumber.compareTo(beforePrRhMaxIntroductionNumber) > 0) {
				latestSummary.setPrRhMaxIntroductionNumber(currentIntroductionNumber);
			} else {
				latestSummary.setPrRhMaxIntroductionNumber(beforePrRhMaxIntroductionNumber);
			}

			// サロンレジェンドを設定
			if (beforeSalonLegend == 0 || currentSalonLegend == null) {
				//順位が0の場合必ず更新を行う。
				if (currentSalonLegend == null) {
					latestSummary.setSalonLegend(beforeSalonLegend);
				} else {
					latestSummary.setSalonLegend(currentSalonLegend);
				}
				latestSummary.setLmSalonLegend(beforeLmSalonLegend);
			} else {
				latestSummary.setSalonLegend(Math.min(currentSalonLegend, beforeSalonLegend));
				if (currentSalonLegend.compareTo(beforeSalonLegend) < 0) {
					latestSummary.setLmSalonLegend(beforeSalonLegend);
				} else if (currentSalonLegend.compareTo(beforeSalonLegend) == 0) {
					if (currentAbilityLegend.compareTo(beforeAbilityLegend) > 0) {
						//前回と今回のサロンレジェンドが変わらず、アビリティレジェンドが変わった場合、今回の順位を設定する
						latestSummary.setLmSalonLegend(currentSalonLegend);
					} else {
						latestSummary.setLmSalonLegend(beforeLmSalonLegend);
					}
				} else {
					if (beforeLmSalonLegend == 0 || currentSalonLegend.compareTo(beforeLmSalonLegend) <= 0) {
						//以前のサロンレジェンドが0もしくは今回のサロンレジェンド(2番目に大きいサロンレジェンド)が以前のサロンレジェンドを上回っていた場合
						latestSummary.setLmSalonLegend(currentSalonLegend);
					} else {
						latestSummary.setLmSalonLegend(beforeLmSalonLegend);
					}
				}
			}

			// アビリティレジェンドを設定
			latestSummary.setAbilityLegend(Math.max(currentAbilityLegend, beforeAbilityLegend));
			if (currentAbilityLegend.compareTo(beforeAbilityLegend) > 0) {
				latestSummary.setLmAbilityLegend(beforeAbilityLegend);
			} else if (currentAbilityLegend.compareTo(beforeAbilityLegend) == 0) {
				latestSummary.setLmAbilityLegend(beforeLmAbilityLegend);
			} else if (currentAbilityLegend.compareTo(beforeLmAbilityLegend) > 0) {
				latestSummary.setLmAbilityLegend(currentAbilityLegend);
			} else {
				latestSummary.setLmAbilityLegend(beforeLmAbilityLegend);
			}

			if (isEndMonth) {
				// バッチ処理日が月末の場合
				// 最新の集計結果の「当月売上」に０を設定する
				latestSummary.setCurrentMonthSales(0);
				// 最新の集計結果の「前月売上」に当月売上を設定する
				latestSummary.setLastMonthSales(currentMonthSales);
				// 月間最高売上に前日までの集計結果の月間最高売上と当月売上のうち大きいほうを設定する
				latestSummary.setMaxSales(Math.max(currentMonthSales, beforeMaxSales));
				// 当月の新規単価・追加額・紹介人数を0に設定する
				latestSummary.setMaxNewUnitPrice((float) 0.0);
				latestSummary.setMaxAdditionalAmount((float) 0.0);
				latestSummary.setMaxIntroductionNumber(0);
				// 先月の新規単価・追加額・紹介人数を当日と前日までの集計結果と比較して大きい値を設定する
				latestSummary.setLmMaxNewUnitPrice(Math.max(currentNewUnitPrice, beforeNewUnitPrice));
				latestSummary.setLmMaxAdditionalAmount(Math.max(currentAdditionalAmount, beforeAdditionalAmount));
				latestSummary.setLmMaxIntroductionNumber(Math.max(currentIntroductionNumber, beforeIntroductionNumber));

				latestSummary.setTotalUsefulness(0);							//今月総お役立ち
				latestSummary.setLmTotalUsefulness(totalUsefulness);			//先月総お役立ち
				latestSummary.setNewUnitPrice(0.0F);							//今月新規単価
				latestSummary.setLmNewUnitPrice(newUnitPrice);					//先月新規単価
				latestSummary.setAdditionalHelpful(0);							//今月追加お役立ち
				latestSummary.setLmAdditionalHelpful(additionalHelpful);		//先月追加お役立ち
				latestSummary.setAdditionalNumber(0);							//今月個人追加件数
				latestSummary.setLmAdditionalNumber(additionalNumber);			//先月個人追加件数
				if(totalUsefulness.compareTo(rhTotalUsefulness) > 0 ) {
					latestSummary.setRhTotalUsefulness(totalUsefulness);		//最高総お役立ち
					latestSummary.setPrRhTotalUsefulness(rhTotalUsefulness);	//以前の最高総お役立ち
				} else {
					latestSummary.setRhTotalUsefulness(rhTotalUsefulness);		//最高総お役立ち
					latestSummary.setPrRhTotalUsefulness(prRhTotalUsefulness);	//以前の最高総お役立ち
				}
				if(newUnitPrice.compareTo(rhNewUnitPrice) > 0 ) {
					latestSummary.setRhNewUnitPrice(newUnitPrice);				//最高新規単価
					latestSummary.setPrRhNewUnitPrice(rhNewUnitPrice);			//以前の最高新規単価
				} else {
					latestSummary.setRhNewUnitPrice(rhNewUnitPrice);			//最高新規単価
					latestSummary.setPrRhNewUnitPrice(prRhNewUnitPrice);		//以前の最高新規単価
				}
				if(additionalHelpful.compareTo(rhAdditionalHelpful) > 0 ) {
					latestSummary.setRhAdditionalHelpful(additionalHelpful);		//最高追加お役立ち
					latestSummary.setPrRhAdditionalHelpful(rhAdditionalHelpful);	//以前の最高追加お役立ち
				} else {
					latestSummary.setRhAdditionalHelpful(rhAdditionalHelpful);		//最高追加お役立ち
					latestSummary.setPrRhAdditionalHelpful(prRhAdditionalHelpful);	//以前の最高追加お役立ち
				}
				if(additionalNumber.compareTo(rhAdditionalNumber) > 0 ) {
					latestSummary.setRhAdditionalNumber(additionalNumber);			//最高追加件数
					latestSummary.setPrRhAdditionalNumber(rhAdditionalNumber);		//以前の最高追加件数
				} else {
					latestSummary.setRhAdditionalNumber(rhAdditionalNumber);		//最高追加件数
					latestSummary.setPrRhAdditionalNumber(prRhAdditionalNumber);	//以前の最高追加件数
				}
			} else {
				// バッチ処理日が月末以外の場合
				// 最新の集計結果の「当月売上」に当月売上を設定する
				latestSummary.setCurrentMonthSales(currentMonthSales);
				// 最新の集計結果の「前月売上」に前日までの集計結果の「前月売上」を設定する
				latestSummary.setLastMonthSales(lastMonthSales);
				// 最新の集計結果の「月間最高売上」に前日までの集計結果の月間最高売上を設定する
				latestSummary.setMaxSales(beforeMaxSales);
				// 当月の新規単価・追加額・紹介人数を前日までの集計結果と比較して大きい値を設定する
				latestSummary.setMaxNewUnitPrice(Math.max(currentNewUnitPrice, beforeNewUnitPrice));
				latestSummary.setMaxAdditionalAmount(Math.max(currentAdditionalAmount, beforeAdditionalAmount));
				latestSummary.setMaxIntroductionNumber(Math.max(currentIntroductionNumber, beforeIntroductionNumber));
				// 先月の新規単価・追加額・紹介人数を前日までの集計結果の新規単価・追加額・紹介人数
				latestSummary.setLmMaxNewUnitPrice(beforeLmMaxNewUnitPrice);
				latestSummary.setLmMaxAdditionalAmount(beforeLmAdditionalAmount);
				latestSummary.setLmMaxIntroductionNumber(beforeLmMaxIntroductionNumber);

				latestSummary.setTotalUsefulness(totalUsefulness);				//今月総お役立ち
				latestSummary.setLmTotalUsefulness(lmTotalUsefulness);			//先月総お役立ち
				latestSummary.setNewUnitPrice(newUnitPrice);					//今月新規単価
				latestSummary.setLmNewUnitPrice(lmNewUnitPrice);				//先月新規単価
				latestSummary.setAdditionalHelpful(additionalHelpful);			//今月追加お役立ち
				latestSummary.setLmAdditionalHelpful(lmAdditionalHelpful);		//先月追加お役立ち
				latestSummary.setAdditionalNumber(additionalNumber);			//今月個人追加件数
				latestSummary.setLmAdditionalNumber(lmAdditionalNumber);		//先月個人追加件数

				latestSummary.setRhTotalUsefulness(rhTotalUsefulness);			//最高総お役立ち
				latestSummary.setPrRhTotalUsefulness(prRhTotalUsefulness);		//以前の最高総お役立ち
				latestSummary.setRhNewUnitPrice(rhNewUnitPrice);				//最高新規単価
				latestSummary.setPrRhNewUnitPrice(prRhNewUnitPrice);			//以前の最高新規単価
				latestSummary.setRhAdditionalHelpful(rhAdditionalHelpful);		//最高追加お役立ち
				latestSummary.setPrRhAdditionalHelpful(prRhAdditionalHelpful);	//以前の最高追加お役立ち
				latestSummary.setRhAdditionalNumber(rhAdditionalNumber);		//最高追加件数
				latestSummary.setPrRhAdditionalNumber(prRhAdditionalNumber);	//以前の最高追加件数
			}

			if (beforeSummary != null) {
				// 前日までの集計結果が存在する場合は集計結果を更新する
				salesRinxStaffSummaryDao.update(latestSummary);
			} else {
				// 前日までの集計結果が存在しない場合は集計結果を新規登録する
				salesRinxStaffSummaryDao.insert(latestSummary);
			}
		}

		clog.info("[hmma090N2Proc]--------------------RINX様向け担当者別日次集計バッチ処理を終了します。 ");

		return;
	}

	/**
	 * 売上集計バッチ処理ステータス処理中更新
	 */
	public void hmma021CBProc() {

		clog.info("[hmma021CBProc]--------------------売上集計バッチ処理ステータス処理中更新処理を開始します。 ");

		String procDateStr = GrDate.dateToStr(GrDate.getSysDate(), "yyyyMMdd");

		salesDailySummaryTaskDao.updateProcStatCancelProcessing(procDateStr);

		clog.info("[hmma021CBProc]--------------------売上集計バッチ処理ステータス処理中更新処理を終了します。 ");

		return;
	}

	/**
	 * 他社レセコン連携 csv連携データの削除（1ヶ月経過で削除）
	 */
	public void Hmma01700Proc() {

		clog.info("[Hmma01700Proc]--------------------他社レセコン連携 csv連携データの削除処理中更新処理を開始します。 ");

    	//他社レセコン連携 顧客 CSVファイル取り込み
    	this.rezeptImportKokyakuCsvDao.delete1Month();
    	//他社レセコン連携 CSV連携エラー
    	this.rezeptLinkCsvErrDao.delete1Month();

		//他社レセコン OCR顧客編集中テーブル
		this.ocrKokyakuEditTermDao.delete1Day();
		//他社レセコン OCR仮顧客紐付けコードテーブル
		this.ocrTmpCdToKokyakuCdDao.delete1Month();

		clog.info("[Hmma01700Proc]--------------------他社レセコン連携 csv連携データの削除処理中更新処理を終了します。 ");

		return;
	}

	/**
	 * 顧客LiveMembersアプリプッシュ通知処理結果 90日経過したデータ削除
	 */
	public void hmma090M7Proc() {

		clog.info("[hmma090M7Proc]--------------------顧客LiveMembersアプリプッシュ通知処理結果 90日経過したデータ削除処理を開始します。 ");

		this.kokyakuLmappPushResultsDao.delete90Day();

		clog.info("[hmma090M7Proc]--------------------顧客LiveMembersアプリプッシュ通知処理結果 90日経過したデータ削除処理を終了します。 ");

		return;
	}

	/**
	 * 顧顧客の存在しないバーコード番号連携テーブル削除
	 */
	public void hmma0170AProc() {

		clog.info("[hmma0170AProc]--------------------顧顧客の存在しないバーコード番号連携テーブル削除処理を開始します。 ");

		int cnt = this.barCodeRelationDao.deleteByNotExistsKokyaku();
		if(cnt > 0) {
			clog.info("barcode_relation:" + Integer.valueOf(cnt).toString() + "件削除しました。");
		}

		clog.info("[hmma0170AProc]--------------------顧顧客の存在しないバーコード番号連携テーブル削除処理を終了します。 ");

		return;
	}

	public void setMgKariKokyakuDao(MgKariKokyakuDao mgKariKokyakuDao) {
		this.mgKariKokyakuDao = mgKariKokyakuDao;
	}
	public void setHmCommonLogic(HmCommonLogic hmCommonLogic) {
		this.hmCommonLogic = hmCommonLogic;
	}
	public void setMailMagazineDao(MailMagazineDao mailMagazineDao) {
		this.mailMagazineDao = mailMagazineDao;
	}
	public void setMgTemplateDao(MgTemplateDao mgTemplateDao) {
		this.mgTemplateDao = mgTemplateDao;
	}
	public void setSendMailMagazineDao(SendMailMagazineDao sendMailMagazineDao) {
		this.sendMailMagazineDao = sendMailMagazineDao;
	}
	public void setDynamicTaskDao(DynamicTaskDao dynamicTaskDao) {
		this.dynamicTaskDao = dynamicTaskDao;
	}
	public void setEnqueteDao(EnqueteDao enqueteDao) {
		this.enqueteDao = enqueteDao;
	}
	public void setMailProAppDao(MailProAppDao mailProAppDao) {
		this.mailProAppDao = mailProAppDao;
	}
	public void setMailProFolderDao(MailProFolderDao mailProFolderDao) {
		this.mailProFolderDao = mailProFolderDao;
	}


	public void setGoodsDao(GoodsDao goodsDao) {
		this.goodsDao = goodsDao;
	}


	public void setGoodsDataTransitionDao(
			GoodsDataTransitionDao goodsDataTransitionDao) {
		this.goodsDataTransitionDao = goodsDataTransitionDao;
	}


	/**
	 * @return saveSendMailDao
	 */
	public SaveSendMailDao getSaveSendMailDao() {
		return saveSendMailDao;
	}


	/**
	 * @param saveSendMailDao 設定する saveSendMailDao
	 */
	public void setSaveSendMailDao(SaveSendMailDao saveSendMailDao) {
		this.saveSendMailDao = saveSendMailDao;
	}


	/**
	 * @param mailDataTransitionDao 設定する mailDataTransitionDao
	 */
	public void setMailDataTransitionDao(MailDataTransitionDao mailDataTransitionDao) {
		this.mailDataTransitionDao = mailDataTransitionDao;
	}


	/**
	 * @param haUserDataTransitionDao 設定する haUserDataTransitionDao
	 */
	public void setHaUserDataTransitionDao(
			HaUserDataTransitionDao haUserDataTransitionDao) {
		this.haUserDataTransitionDao = haUserDataTransitionDao;
	}


//	public void setKokyakuDao(KokyakuDao kokyakuDao) {
//		this.kokyakuDao = kokyakuDao;
//	}


	/**
	 * @param receiptMailDataDao 設定する receiptMailDataDao
	 */
	public void setReceiptMailDataDao(ReceiptMailDataDao receiptMailDataDao) {
		this.receiptMailDataDao = receiptMailDataDao;
	}


	/**
	 * @param sendMailDataDao 設定する sendMailDataDao
	 */
	public void setSendMailDataDao(SendMailDataDao sendMailDataDao) {
		this.sendMailDataDao = sendMailDataDao;
	}


	/**
	 * @param mailTemplateDataTransitionDao 設定する mailTemplateDataTransitionDao
	 */
	public void setMailTemplateDataTransitionDao(
			MailTemplateDataTransitionDao mailTemplateDataTransitionDao) {
		this.mailTemplateDataTransitionDao = mailTemplateDataTransitionDao;
	}


	/**
	 * @param changeDateTimeDao 設定する changeDateTimeDao
	 */
	public void setChangeDateTimeDao(ChangeDateTimeDao changeDateTimeDao) {
		this.changeDateTimeDao = changeDateTimeDao;
	}


	/**
	 * @param holidayDao 設定する holidayDao
	 */
	public void setHolidayDao(HolidayDao holidayDao) {
		this.holidayDao = holidayDao;
	}

	/**
	 * @param newsLetterDao 設定する newsLetterDao
	 */
	public void setNewsLetterDao(NewsLetterDao newsLetterDao) {
		this.newsLetterDao = newsLetterDao;
	}

	/**
	 * @param autoMarketingDao 設定する autoMarketingDao
	 */
	public void setAutoMarketingDao(AutoMarketingDao autoMarketingDao) {
		this.autoMarketingDao = autoMarketingDao;
	}

	/**
	 * @param autoMarketingDao 設定する autoMarketingDao
	 */
	public void setNewsLetterPeriodDao(NewsLetterPeriodDao newsLetterPeriodDao) {
		this.newsLetterPeriodDao = newsLetterPeriodDao;
	}

	public void setHmDynamicTaskLogic(HmDynamicTaskLogic hmDynamicTaskLogic) {
		this.hmDynamicTaskLogic = hmDynamicTaskLogic;
	}


	/**
	 * @param enqTemplateDao 設定する enqTemplateDao
	 */
	public void setEnqTemplateDao(EnqTemplateDao enqTemplateDao) {
		this.enqTemplateDao = enqTemplateDao;
	}

	/**
	 * @param temporaryFolderDao セットする temporaryFolderDao
	 */
	public void setTemporaryFolderDao(TemporaryFolderDao temporaryFolderDao) {
		this.temporaryFolderDao = temporaryFolderDao;
	}

    /**
	 * @param stepSendMailMagazineDao セットする stepSendMailMagazineDao
	 */
	public void setStepSendMailMagazineDao(
			StepSendMailMagazineDao stepSendMailMagazineDao) {
		this.stepSendMailMagazineDao = stepSendMailMagazineDao;
	}


	/**
	 * @param stepSendMailMagazineHistoryDao セットする stepSendMailMagazineHistoryDao
	 */
	public void setStepSendMailMagazineHistoryDao(
			StepSendMailMagazineHistoryDao stepSendMailMagazineHistoryDao) {
		this.stepSendMailMagazineHistoryDao = stepSendMailMagazineHistoryDao;
	}

	/**
	 * @param posTermDao セットする posTermDao
	 */
	public void setPosTermDao(PosTermDao posTermDao) {
		this.posTermDao = posTermDao;
	}

	/**
	 * 売上集計(店舗／RINX様専用)DAOを設定する
	 * @param salesRinxOfficeSummaryDao 売上集計(店舗／RINX様専用)DAO
	 */
	public void setSalesRinxOfficeSummaryDao(SalesRinxOfficeSummaryDao salesRinxOfficeSummaryDao) {
		this.salesRinxOfficeSummaryDao = salesRinxOfficeSummaryDao;
	}

	/**
	 * 売上集計(担当者／RINX様専用)DAOを設定する
	 * @param salesRinxStaffSummaryDao 売上集計(担当者／RINX様専用)DAO
	 */
	public void setSalesRinxStaffSummaryDao(SalesRinxStaffSummaryDao salesRinxStaffSummaryDao) {
		this.salesRinxStaffSummaryDao = salesRinxStaffSummaryDao;
	}

    /**
	 * @param rinxEventTeamDao セットする rinxEventTeamDao
	 */
	public void setRinxEventTeamDao(RinxEventTeamDao rinxEventTeamDao) {
		this.rinxEventTeamDao = rinxEventTeamDao;
	}

	/**
	 * @param stepOshiraseDeliveryDao セットする stepOshiraseDeliveryDao
	 */
	public void setStepOshiraseDeliveryDao(StepOshiraseDeliveryDao stepOshiraseDeliveryDao) {
		this.stepOshiraseDeliveryDao = stepOshiraseDeliveryDao;
	}

	/**
	 * @param salesDailySummaryTaskDao セットする salesDailySummaryTaskDao
	 */
	public void setSalesDailySummaryTaskDao(SalesDailySummaryTaskDao salesDailySummaryTaskDao) {
		this.salesDailySummaryTaskDao = salesDailySummaryTaskDao;
	}

	/**
	 * @param kokyakuLmappPushResultsDao セットする kokyakuLmappPushResultsDao
	 */
	public void setKokyakuLmappPushResultsDao(KokyakuLmappPushResultsDao kokyakuLmappPushResultsDao) {
		this.kokyakuLmappPushResultsDao = kokyakuLmappPushResultsDao;
	}

	/**
	 * @return barCodeRelationDao
	 */
	public BarCodeRelationDao getBarCodeRelationDao() {
		return barCodeRelationDao;
	}

	/**
	 * @param barCodeRelationDao セットする barCodeRelationDao
	 */
	public void setBarCodeRelationDao(BarCodeRelationDao barCodeRelationDao) {
		this.barCodeRelationDao = barCodeRelationDao;
	}

}
