/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.io.File;
import java.io.IOException;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.dao.AfterFollowMailSendTempDao;
import jp.co.groony.hm.dao.AfterFollowMailTemplateDao;
import jp.co.groony.hm.dao.AfterFollowMailTestReciverDao;
import jp.co.groony.hm.dao.ChangeDateTimeDao;
import jp.co.groony.hm.dao.ConsumerKbnDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.HolidayDao;
import jp.co.groony.hm.dao.KounyuServiceDao;
import jp.co.groony.hm.dao.SalesDao;
import jp.co.groony.hm.dao.SalesDetailsDao;
import jp.co.groony.hm.dao.SalesSKey;
import jp.co.groony.hm.dao.TenpoGroupDao;
import jp.co.groony.hm.dto.AfterFollowMailTemplateDto;
import jp.co.groony.hm.dto.AfterFollowMailTestReciverDto;
import jp.co.groony.hm.dto.ConsumerKbnDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.util.UploadedFile;

import com.lowagie.text.Font;

/**
 * 営業分析　スーパークラスロジック
 * @author ootsubo
 *
 */
public class Hmma022Logic extends HmmaLogic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 販促DAO
	 */
	public HansokuUserDao hansokuUserDao;

	/**
	 * 購入サービスTBL DAO
	 */
	public KounyuServiceDao kounyuServiceDao;

	/**
	 * 営業時間TBL DAO
	 */
	public ChangeDateTimeDao changeDateTimeDao;

	/**
	 * 休日TBL DAO
	 */
	public HolidayDao holidayDao;

	/**
	 * 売上TBL DAO
	 */
	public SalesDao salesDao;

	/**
	 * 売上明細TBL DAO
	 */
	public SalesDetailsDao salesDetailsDao;

	/**
	 * 店舗グループ用Dao
	 */
	public TenpoGroupDao tenpoGroupDao;

	/**
	 * アフターフォローメール配信リストの一時テーブルDAO
	 */
	public transient AfterFollowMailSendTempDao afterFollowMailSendTempDao;

	/**
	 *  アフターフォローメールテンプレートDAO
	 */
	public transient AfterFollowMailTemplateDao afterFollowMailTemplateDao;

	/**
	 * アフターフォローメールテスト送信先L DAO
	 */
	public transient AfterFollowMailTestReciverDao afterFollowMailTestReciverDao;

	/**
	 * 年代種別マスタDAO
	 */
	public ConsumerKbnDao consumerKbnDao;
	/**
	 * メール送信処理クラス(DI対象)
	 */
	public transient HmMailSender hmMailSender;

	/**
	 * ツールチップタグ
	 */
	private String chartMapTag;
	/**
	 * ゴシック25pt(太字)
	 */
    protected Font font_title;
	/**
	 * ゴシック15pt(太字)
	 */
    protected Font font_header;
	/**
	 * ゴシック8pt
	 */
    protected Font font_g8;
	/**
	 * 明朝8pt
	 */
    protected Font font_m8;

	/**
	 * ゴシック15pt
	 */
    protected Font font_g15;
	/**
	 * 明朝15pt
	 */
    protected Font font_m15;
	/**
	 * ゴシック8pt赤
	 */
    protected Font font_g8_red;
	/**
	 * ゴシック8pt青
	 */
    protected Font font_g8_blue;
	/**
	 * ゴシック8ptグレイ
	 */
    protected Font font_g8_gray;
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

//	/**
//	 * 指定期間分の日付をリストに格納
//	 * @return
//	 */
//	protected List<AnalyzeDataDto> setAnalyzeTermDate( final Integer companyCd, final Timestamp analyzeSta, final Timestamp analyzeEnd ) {
//
//		final List <AnalyzeDataDto> unitPriceList = new ArrayList<AnalyzeDataDto>();
//		this.validata(analyzeSta,analyzeEnd);
//		// 開始日付・終了日付をlongにキャスト
//		final String staStr = GrDate.timestampToStr( analyzeSta, "yyyyMMdd" );
//		final long staLong = Long.valueOf( staStr );
//		final String endStr = GrDate.timestampToStr( analyzeEnd, "yyyyMMdd" );
//		final long endLong = Long.valueOf( endStr );
//
//		// 期間分の日付をリストに格納
//		Timestamp ts = analyzeSta;
//		String weekCd = this.getWeekCd( ts );
//		String weekText = GrDate.getDayOfWeek( ts );
//		boolean holidayFlg = this.isHoliday( companyCd, ts );
//		unitPriceList.add( new AnalyzeDataDto( ts, weekCd, "(" + weekText + ")", holidayFlg ) );	// 最初の1日を格納
//		for( long i=staLong; i<endLong; ) {
//
//			final Calendar cal = Calendar.getInstance();
//			cal.setTime( ts );
//			cal.add( Calendar.DATE, 1 );
//			final java.util.Date date = cal.getTime();
//			ts = GrDate.dateToTimestamp( date );
//			weekCd = this.getWeekCd( ts );
//			weekText = "(" + GrDate.getDayOfWeek( ts ) + ")";
//			holidayFlg = this.isHoliday( companyCd, ts );
//			unitPriceList.add( new AnalyzeDataDto( ts, weekCd, weekText, holidayFlg ) );
//
//			final String dateStr = GrDate.dateToStr( date, "yyyyMMdd");
//			i = Long.valueOf( dateStr );
//		}
//
//		return unitPriceList;
//	}

	/**
	 * 曜日コードを取得
	 * @param ts
	 * @return
	 */
	protected String getWeekCd( final Timestamp ts ) {

		if( null == ts ) {
			return null;
		}

		Calendar cal = Calendar.getInstance();
        cal.setTime( ts );

		switch( cal.get( Calendar.DAY_OF_WEEK ) ) {
			case Calendar.SUNDAY:
				return HmConst.WEEK_SUNDAY;
			case Calendar.MONDAY:
				return HmConst.WEEK_MONDAY;
			case Calendar.TUESDAY:
				return HmConst.WEEK_TUESDAY;
			case Calendar.WEDNESDAY:
				return HmConst.WEEK_WEDNESDAY;
			case Calendar.THURSDAY:
				return HmConst.WEEK_THURSDAY;
			case Calendar.FRIDAY:
				return HmConst.WEEK_FRIDAY;
			case Calendar.SATURDAY:
				return HmConst.WEEK_SATURDAY;
			default:
				return null;
	    }
	}

//	/**
//	 * 休日かどうかを判断する
//	 * @param companyCd
//	 * @param ts
//	 * @return true：休日 false：営業日
//	 */
//	protected boolean isHoliday( final Integer companyCd, final Timestamp ts ) {
//
//		HolidayDto holidayDto =
//			this.holidayDao.selectById( companyCd, ts );
//
//		if( null != holidayDto ) {
//			return true;
//		}
//
//		return false;
//	}

//	/**
//	 * 次の営業日を取得する
//	 *
//	 */
//	protected Timestamp getNextOpenDate( final Integer companyCd, final Timestamp upSalesDate ) {
//
//		final Timestamp ret;
//		Timestamp tempTs = upSalesDate;
//		final String nowtimeStr = GrDate.timestampToStr( GrDate.getSysTimestamp(), "yyyyMMdd" );
//		final long nowtimeLong = Long.valueOf( nowtimeStr );
//
//		while( true ) {
//
//			final Calendar cal = Calendar.getInstance();
//			cal.setTime( tempTs );
//			cal.add( Calendar.DATE, 1 );
//			final java.util.Date date = cal.getTime();
//			tempTs = GrDate.dateToTimestamp( date );
//			// 未来日になったらnullを返す
//			final String timeStr = GrDate.timestampToStr( tempTs, "yyyyMMdd" );
//			final long timeLong = Long.valueOf( timeStr );
//			if( timeLong > nowtimeLong ) {
//				return null;
//			}
//
//			boolean holidayFlg = this.isHoliday( companyCd, tempTs );
//			if( true == holidayFlg ) {
//				continue;
//			}
//			final String weekCd = this.getWeekCd( tempTs );
//			ChangeDateTimeDto cdtDto = this.changeDateTimeDao.selectById( companyCd, weekCd );
//			if( null == cdtDto || null == cdtDto.getCdtStartTime() ) {
//				continue;
//			}
//			final Time openTime = cdtDto.getCdtStartTime();
//			// 年月日 + 時分でサーチ用Timestampを生成する
//			ret = this.makeTimestamp( tempTs, openTime );
//
//			break;
//		}
//
//		return ret;
//	}
	/**
	 *
	 */
	public void validata(Timestamp anaSta,Timestamp anaEnd){
		if(anaSta == null){
			throw new SRuntimeException("Eapp1221");
		}
		if(anaEnd == null){
			throw new SRuntimeException("Eapp1222");
		}
		if(GrDate.checkTime(anaSta, anaEnd)){
			throw new SRuntimeException("Eapp1226");
		}

	}

//	/**
//	 * 年月日 + 時分でサーチ用Timestampを生成する
//	 * @return
//	 */
//	protected Timestamp makeTimestamp( final Timestamp ymd, final Time hm ) {
//
//		if( null == ymd ) {
//			return null;
//		}
//
//		final String ymdStr = GrDate.timestampToStr( ymd, "yyyy/MM/dd" );
//		String hmStr;
//		if(  null == hm ) {
//			hmStr = "00:00";
//		} else {
//			hmStr = hm.toString();
//		}
//
//		final Timestamp ts = GrDate.strToTimestamp( ymdStr + " " + hmStr, "yyyy/MM/dd HH:mm" );
//
//		return ts;
//	}

	/**
	 *
	 * @param companyCd
	 * @param officeCd
	 * @param timely（任意：nullの場合設定しない）
	 * @param kijyunDateStart
	 * @param kijyunDateEnd
	 * @return
	 */
	public SalesSKey setSkey(
			Integer companyCd,
			Integer officeCd,
//			Integer timely,
			Date kijyunDateStart,
			Date kijyunDateEnd) {

		//検索キーセット
		SalesSKey skey = new SalesSKey();
		//会社コードセット
		skey.setSchCompanyCd(companyCd);
		//オフィスコードセット
		skey.setSchOfficeCd(officeCd);

//		//時間帯セット
//		if(timely != null){
//			skey.setTimely(new DecimalFormat("00").format(timely));
//		}

		//検索開始営業日セット
		skey.setStartOpenDate(kijyunDateStart);
		//検索最終営業日セット
		skey.setEndOpenDate(kijyunDateEnd);

		return skey;
	}


//	/**
//	 * ユーザリストをフォーム用リストで作成
//	 * @author matuda
//	 * @param companyCd ：会社コード(必須）
//	 * @return フォーム用リスト
//	 */
//	public List<FormListDto> getHaUserNameFormList(final Integer companyCd) throws ParseException {
//
//		if( null == companyCd ){
//			return null;
//		}
//
//		//フォーム用リスト生成
//		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();
//
//		//ユーザリスト取得
//		List<HansokuUserDto> materialList = this.hansokuUserDao.selectByCompanyCd(companyCd,null);
//		for( int material = 0 ; material < materialList.size(); material ++ ){
//			TenpoGroupDto tenpoGroupDto = tenpoGroupDao.selectById(materialList.get(material).getTenpoGroupNo());
//			if(tenpoGroupDto != null && tenpoGroupDto.getOyaTenpoGroupNo() == null) {
//				//ユーザリストをフォーム用リストに追加
//				final FormListDto fldto = new FormListDto(materialList.get(material).getHaUserName(), materialList.get(material).getHaUserId().toString());
//				formList.add(fldto);
//			}
//		}
//
//		return formList;
//	}

	/**
	 * ユーザリストをフォーム用リストで作成
	 * @author kakuta
	 * @param companyCd 会社コード
	 * @param tenpoGroupNo オフィスコード
	 * @return フォーム用リスト
	 */
	public List<FormListDto> getHaUserNameFormList(final Integer companyCd, final Integer tenpoGroupNo) throws ParseException {

		if( null == companyCd || null == tenpoGroupNo){
			return null;
		}

		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		//ユーザリスト取得
		List<HansokuUserDto> materialList = this.hansokuUserDao.selectTenpoGroupHaUser(companyCd, tenpoGroupNo);
		for( int material = 0 ; material < materialList.size(); material ++ ){
			TenpoGroupDto tenpoGroupDto = tenpoGroupDao.selectById(materialList.get(material).getTenpoGroupNo());
			if(tenpoGroupDto != null && tenpoGroupDto.getOyaTenpoGroupNo() == null) {
				//ユーザリストをフォーム用リストに追加
				final FormListDto fldto = new FormListDto(materialList.get(material).getHaUserName(), materialList.get(material).getHaUserId().toString());
				formList.add(fldto);
			}
		}

		return formList;
	}

	/**
	 * アフターフォローメールテンプレートの取得
	 *
	 * @param companyCd	会社コード
	 * @return
	 */
	public AfterFollowMailTemplateDto getAfmt(Integer afmtNo) {

		return afterFollowMailTemplateDao.selectById(afmtNo);
	}

	/**
	 * アフターフォローメール添付ファイルをテンポラリフォルダにアップロードする
	 * @param uploadedFile	アップロードファイル
	 * @param huDto			販売促進アプリユーザDTO
	 * @param idx			フォルダ番号
	 * @throws IOException
	 */
	public void uploadImage2Afmtmp(final UploadedFile uploadedFile, final HansokuUserDto huDto, final Integer idx ) throws IOException{

		//配信メルマガ添付画像テンポラリフォルダ再作成
		String afmtmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator + HmConst.AFM_FOLDER_NAME + File.separator +
			HmConst.AFM_IMGTEMP_FOLDER_NAME + "_" + huDto.getHaUserId() + File.separator + idx;

		GrFile.del(afmtmpDir);
		GrFile.makeDirectory(afmtmpDir);

		//アップロード先パス（書き込み先）
		String wFilePath = afmtmpDir + File.separator + GrFile.getFileName(uploadedFile.getName());
		//アップロード
		this.hmCommonLogic.uploadFile(uploadedFile, wFilePath);

	}

	/**
	 * テンポラリフォルダに画像をアップロードする
	 * @throws IOException、SRuntimeException
	 */
	public void uploadImage2Afmttmp(final UploadedFile uploadedFile, final HansokuUserDto huDto, final Integer idx ) throws IOException{

		//添付ファイルのテンポラリフォルダ再作成
		String afmttmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator + HmConst.AFMT_FOLDER_NAME + File.separator +
			HmConst.AFM_IMGTEMP_FOLDER_NAME + "_" + huDto.getHaUserId() + File.separator + idx;

		GrFile.del(afmttmpDir);
		GrFile.makeDirectory(afmttmpDir);

		//アップロード先パス（書き込み先）
		String wFilePath = afmttmpDir + File.separator + GrFile.getFileName(uploadedFile.getName());
		//アップロード
		this.hmCommonLogic.uploadFile(uploadedFile, wFilePath);

	}

	/**
	 * アフターフォローメールのフォルダを削除する
	 * @param companyCd
	 * @param afmNo
	 * @throws IOException
	 */
	public void delAfmDir(final Integer companyCd, final Integer afmNo) throws IOException{

		//アフターフォローメールフォルダ削除
		String afmtmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd.toString() + File.separator + HmConst.AFM_FOLDER_NAME + File.separator +
			afmNo.toString();
		GrFile.del(afmtmpDir);
	}

	/**
	 * アフターフォローメール添付ファイルのテンポラリフォルダを削除する
	 * @param huDto			販売促進アプリユーザDTO
	 * @throws IOException
	 */
	public void delAfmTmpDir(final HansokuUserDto huDto) throws IOException{

		//アフターフォローメールテンポラリフォルダ削除
		String afmtmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator + HmConst.AFM_FOLDER_NAME + File.separator +
			HmConst.AFM_IMGTEMP_FOLDER_NAME + "_" + huDto.getHaUserId();
		GrFile.del(afmtmpDir);
	}

	/**
	 * アフターフォローメールテンプレートのフォルダを削除する
	 * @param companyCd
	 * @param afmtNo
	 * @throws IOException
	 */
	public void delAfmtDir(final Integer companyCd, final Integer afmtNo) throws IOException{

		//アフターフォローメールフォルダ削除
		String afmtmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			companyCd.toString() + File.separator + HmConst.AFMT_FOLDER_NAME + File.separator +
			afmtNo.toString();
		GrFile.del(afmtmpDir);
	}

	/**
	 * アフターフォローメールテンプレートのテンポラリフォルダを削除する
	 * @throws IOException
	 */
	public void delAfmtTmpDir(final HansokuUserDto huDto) throws IOException{

		//アフターフォローメールテンポラリフォルダ削除
		String smgtmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator + HmConst.AFMT_FOLDER_NAME + File.separator +
			HmConst.AFM_IMGTEMP_FOLDER_NAME + "_" + huDto.getHaUserId();
		GrFile.del(smgtmpDir);

	}

	/**
	 * アフターフォローメール画像テンポラリフォルダに画像をアップロードする
	 * @param uploadedFile	アップロードファイル
	 * @param tempDir		テンポラリフォルダ名
	 * @param huDto			販売促進アプリユーザDTO
	 * @param expandRate	伸縮率
	 * @throws IOException, InterruptedException
	 */
	public String uploadHtmlImage2Afmtmp(final UploadedFile uploadedFile, final String tempDir,
			final HansokuUserDto huDto, Integer expandRate) throws IOException, InterruptedException{

		//配信メルマガ添付画像テンポラリフォルダ再作成
		String afmtmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator + HmConst.AFM_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + tempDir + File.separator +
			HmConst.AFM_HTML_IMG_FOLDER_NAME + File.separator ;

		GrFile.makeDirectory(afmtmpDir);

		String randomFileName = GrStr.getRandomStr(5,5);

		randomFileName = randomFileName + "." + GrFile.getExtention(uploadedFile.getName());

		//アップロード先パス（書き込み先）
		String wFilePath = afmtmpDir + randomFileName;
		//アップロード
		this.hmCommonLogic.uploadFile(uploadedFile, wFilePath);

		//伸縮率
    	if (expandRate != null) {
    		this.hmCommonLogic.RescalerByDrawImage(wFilePath, expandRate, HmConst.RESCALER_JPG);
    	}

		return this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator + HmConst.AFM_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + tempDir + File.separator +
			HmConst.AFM_HTML_IMG_FOLDER_NAME + File.separator + randomFileName;
	}

	/**
	 * アフターフォローメール画像テンポラリフォルダに画像をアップロードする
	 * @param uploadedFile	アップロードファイル
	 * @param tempDir		テンポラリフォルダ名
	 * @param huDto			販売促進アプリユーザDTO
	 * @param expandRate	伸縮率
	 * @throws IOException, InterruptedException
	 */
	public String uploadHtmlImage2Afmttmp(final UploadedFile uploadedFile, final String tempDir,
			final HansokuUserDto huDto, Integer expandRate) throws IOException, InterruptedException{

		//配信メルマガ添付画像テンポラリフォルダ再作成
		String afmtmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator + HmConst.AFMT_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + tempDir + File.separator +
			HmConst.AFM_HTML_IMG_FOLDER_NAME + File.separator ;

		GrFile.makeDirectory(afmtmpDir);

		String randomFileName = GrStr.getRandomStr(5,5);

		randomFileName = randomFileName + "." + GrFile.getExtention(uploadedFile.getName());

		//アップロード先パス（書き込み先）
		String wFilePath = afmtmpDir + randomFileName;
		//アップロード
		this.hmCommonLogic.uploadFile(uploadedFile, wFilePath);

		//伸縮率
    	if (expandRate != null) {
    		this.hmCommonLogic.RescalerByDrawImage(wFilePath, expandRate, HmConst.RESCALER_JPG);
    	}

		return this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY) +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator + HmConst.AFMT_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + tempDir + File.separator +
			HmConst.AFM_HTML_IMG_FOLDER_NAME + File.separator + randomFileName;
	}

	/**
	 * アフターフォローメールの一時フォルダを正規フォルダに移動する
	 * @param tempDir	テンポラリフォルダ名
	 * @param huDto		販売促進アプリユーザDTO
	 * @param afmNo		アフターフォローメール番号
	 * @throws IOException
	 */
	public void moveAfmtmp(final String tempDir, final HansokuUserDto huDto, final Integer afmNo) throws IOException{

		//テンポラリフォルダ再作成
		String srcDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator + HmConst.AFM_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + tempDir + File.separator +
			HmConst.AFM_HTML_IMG_FOLDER_NAME + File.separator;

		//アフターフォローメールフォルダ
		String destDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator + HmConst.AFM_FOLDER_NAME + File.separator +
			afmNo + File.separator +
			HmConst.AFM_HTML_IMG_FOLDER_NAME + File.separator;

		//移動前に移動先を削除
		GrFile.del(destDir);
		//フォルダ移動
		GrFile.moveDirectory(srcDir, destDir);
		//一時フォルダの削除
		GrFile.del(srcDir);
	}

	/**
	 * アフターフォローメールの一時フォルダを正規フォルダに移動する
	 * @param tempDir	テンポラリフォルダ名
	 * @param huDto		販売促進アプリユーザDTO
	 * @param afmtNo	アフターフォローメール番号
	 * @throws IOException
	 */
	public void moveAfmttmp(final String tempDir, final HansokuUserDto huDto, final Integer afmtNo) throws IOException{

		//テンポラリフォルダ再作成
		String srcDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator + HmConst.AFMT_FOLDER_NAME + File.separator +
			HmConst.TEMP_FOLDER_NAME + File.separator + tempDir + File.separator +
			HmConst.AFM_HTML_IMG_FOLDER_NAME + File.separator;

		//アフターフォローメールフォルダ
		String destDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator + HmConst.AFMT_FOLDER_NAME + File.separator +
			afmtNo + File.separator +
			HmConst.AFM_HTML_IMG_FOLDER_NAME + File.separator;

		//フォルダ移動
		GrFile.moveDirectory(srcDir, destDir);
		//一時フォルダの削除
		GrFile.del(srcDir);
	}

	/**
	 * 添付ファイルテンポラリフォルダにテンプレートの登録画像をコピーする
	 * @param afmtNo	メルマガテンプレート番号
	 * @param huDto		販売促進ユーザDTO
	 * @throws IOException
	 */
	public void copyAfmtImage2Afmtmp(final Integer afmtNo, final HansokuUserDto huDto) throws IOException{

		//テンプレート情報取得
		AfterFollowMailTemplateDto afmtDto = this.afterFollowMailTemplateDao.selectById(afmtNo);

		//添付ファイルテンポラリフォルダ再作成
		String tmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.AFM_FOLDER_NAME + File.separator +
			HmConst.AFM_IMGTEMP_FOLDER_NAME + "_" + huDto.getHaUserId();
		GrFile.del(tmpDir);
		GrFile.makeDirectory(tmpDir);

		//コピー元（テンプレートの登録画像パス）
		String imagePath =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			afmtDto.getCompanyCd() + File.separator +
			HmConst.AFMT_FOLDER_NAME + File.separator +
			afmtDto.getAfmtNo().toString() + File.separator +
			HmConst.AFM_IMGTEMP_FOLDER_NAME;

		//コピー
		GrFile.copyDirectory(imagePath, tmpDir);
	}

	/**
	 * テンプレートの添付ファイルテンポラリフォルダにテンプレートの登録画像をコピーする
	 * @param afmtNo	メルマガテンプレート番号
	 * @param huDto		販売促進ユーザDTO
	 * @throws IOException
	 */
	public void copyAfmtImage2Afmttmp(final Integer afmtNo, final HansokuUserDto huDto) throws IOException{

		//テンプレート情報取得
		AfterFollowMailTemplateDto afmtDto = this.afterFollowMailTemplateDao.selectById(afmtNo);

		//添付ファイルテンポラリフォルダ再作成
		String tmpDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.AFMT_FOLDER_NAME + File.separator +
			HmConst.AFM_IMGTEMP_FOLDER_NAME + "_" + huDto.getHaUserId();
		GrFile.del(tmpDir);
		GrFile.makeDirectory(tmpDir);

		//コピー元（テンプレートの登録画像パス）
		String imagePath =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			afmtDto.getCompanyCd() + File.separator +
			HmConst.AFMT_FOLDER_NAME + File.separator +
			afmtDto.getAfmtNo().toString() + File.separator +
			HmConst.AFM_IMGTEMP_FOLDER_NAME;

		//コピー
		GrFile.copyDirectory(imagePath, tmpDir);
	}

	/**
	 * 添付ファイルテンポラリフォルダから添付ファイルフォルダにファイルをコピーする
	 * ※配信メルマガ添付画像フォルダは再作成されます。
	 *
	 * @throws IOException,SRuntimeException
	 */
	public void copyAfmTmpImage2Afm(final Integer afmNo, final HansokuUserDto huDto) throws IOException{

		//添付ファイルフォルダ再作成
		String afmImageDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.AFM_FOLDER_NAME + File.separator +
			afmNo.toString() + File.separator +
			HmConst.AFM_IMGTEMP_FOLDER_NAME;
		GrFile.del(afmImageDir);
		GrFile.makeDirectory(afmImageDir);

		//コピー元（添付ファイルテンポラリフォルダ）
		String afmtmpImage =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.AFM_FOLDER_NAME + File.separator +
			HmConst.AFM_IMGTEMP_FOLDER_NAME + "_" + huDto.getHaUserId();

		//コピー
		GrFile.copyDirectory(afmtmpImage, afmImageDir);

	}

	/**
	 * 添付ファイルテンポラリフォルダからテンプレートの添付ファイルフォルダにファイルをコピーする
	 * @param afmtNo	メルマガテンプレート番号
	 * @param huDto
	 * @throws IOException,SRuntimeException
	 */
	public void copyAfmtTmpImage2Afmt(final Integer afmtNo, final HansokuUserDto huDto) throws IOException{

		//添付ファイルフォルダ再作成
		String afmImageDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.AFMT_FOLDER_NAME + File.separator +
			afmtNo.toString() + File.separator +
			HmConst.AFM_IMGTEMP_FOLDER_NAME;
		GrFile.del(afmImageDir);
		GrFile.makeDirectory(afmImageDir);

		//コピー元（添付ファイルテンポラリフォルダ）
		String afmtmpImage =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.AFMT_FOLDER_NAME + File.separator +
			HmConst.AFM_IMGTEMP_FOLDER_NAME + "_" + huDto.getHaUserId();

		//コピー
		GrFile.copyDirectory(afmtmpImage, afmImageDir);
	}


	/**
	 * 添付ファイルテンポラリフォルダからテンプレートの添付ファイルフォルダにファイルをコピーする
	 * @param afmtNo	メルマガテンプレート番号
	 * @param huDto
	 * @throws IOException,SRuntimeException
	 */
	public void copyAfmTmpImage2Afmt(final Integer afmtNo, final HansokuUserDto huDto) throws IOException{

		//添付ファイルフォルダ再作成
		String afmImageDir =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.AFMT_FOLDER_NAME + File.separator +
			afmtNo.toString() + File.separator +
			HmConst.AFM_IMGTEMP_FOLDER_NAME;
		GrFile.del(afmImageDir);
		GrFile.makeDirectory(afmImageDir);

		//コピー元（添付ファイルテンポラリフォルダ）
		String afmtmpImage =
			this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.COMPANY_FOLDER_NAME + File.separator +
			huDto.getCompanyCd() + File.separator +
			HmConst.AFM_FOLDER_NAME + File.separator +
			HmConst.AFM_IMGTEMP_FOLDER_NAME + "_" + huDto.getHaUserId();

		//コピー
		GrFile.copyDirectory(afmtmpImage, afmImageDir);
	}

	/*---------------------*/
	/*-ゲッター・セッター -*/
	/*---------------------*/
	/**
	 * @return chartMapTag
	 */
	public String getChartMapTag() {
		return chartMapTag;
	}

	public void setChartMapTag(String chartMapTag) {
		this.chartMapTag = chartMapTag;
	}

	public String[] getList(String costomerKbn, Integer companyCd){
		if(costomerKbn == null){
			return null;
		}

		// 顧客区分リストの作成
		List<String> res = new ArrayList<String>();
		// DBから取得
/* Change start n.shinki 年代マスタの設定 */
//		List<FormListDto> hanyouList = this.hmCommonLogic.getFormList(null, HmConst.HCD_CONSUMER_KBN);
//		for(FormListDto dto: hanyouList){
//			if(costomerKbn.equals("1")){
//				if(dto.getLabel().indexOf("男性") > -1){
//					res.add(dto.getValue());
//				}
//			}
//			if(costomerKbn.equals("2")){
//				if(dto.getLabel().indexOf("女性") > -1){
//					res.add(dto.getValue());
//				}
//			}
//			if(costomerKbn.equals("9")){
//				if(dto.getLabel().indexOf("男性") > -1 || dto.getLabel().indexOf("女性") > -1){
//					res.add(dto.getValue());
//				}
//			}
//		}
		List<ConsumerKbnDto> consumerKbnList = this.getConsumerKbnList(companyCd);
		for(ConsumerKbnDto dto: consumerKbnList){
			if(costomerKbn.equals("1") && dto.getSex().equals("1")){
				res.add(dto.getConsumerKbnName());
			} else if(costomerKbn.equals("2") && dto.getSex().equals("2")){
				res.add(dto.getConsumerKbnName());
			} else if(costomerKbn.equals("9")){
				if(dto.getSex().equals("1") || dto.getSex().equals("2")){
					res.add(dto.getConsumerKbnName());
				}
			}
		}
		/* Change end n.shinki 年代マスタの設定 */
		// 変換
		return (String[])res.toArray(new String[0]);

	}

	/**
	 * テスト送信
	 * @param afmNo
	 * @param sendTestMadd
	 * @param afmFromMadd
	 * @param afmFromName
	 * @param afmTitle
	 * @param afmTextFormat
	 * @param afmText
	 * @param afmSign
	 * @param htmlImgFileList
	 * @param attachFileNameItems
	 * @param huDto
	 * @throws IOException
	 */
	public void sendTestNewsLetter(
			final Integer afmNo,
			final String sendTestMadd,
			final String afmFromMadd,
			final String afmFromName,
			final String afmTitle,
			final String afmTextFormat,
			final String afmText,
			final String afmSign,
			final List<String> htmlImgFileList,
			final List<String> attachFileNameItems,
			final HansokuUserDto huDto) throws IOException{

		//引数チェック
		if(GrStr.isBlank(sendTestMadd)){
			throw new SRuntimeException("Eapp0003");
		}

		//本システムのSMTPサーバ情報を設定
		if (HmConst.AFM_FORMAT_TEXT.equals(afmTextFormat)) {
			//テキストメール
			this.hmMailSender.setSmtpSvrInfo();
		} else {
			//HTMLメール
			this.hmMailSender.setSmtpSvrInfo(
				this.hmMailSender.hmCommonLogic.getStrParam(null, null, "smtp.address"),	// SMTPサーバアドレス
				this.hmMailSender.hmCommonLogic.getStrParam(null, null, "smtp.id"),			// サーバ認証ID
				this.hmMailSender.hmCommonLogic.getStrParam(null, null, "smtp.pass"),		// サーバ認証パスワード
				this.hmMailSender.hmCommonLogic.getStrParam(null, null, "mail.encode"),		// 文字エンコード
				this.hmCommonLogic.getStrParam(null, null, "smtp.auth"),					// 認証必要の有無
				"false",																	// デバッグの有無
				HmConst.CONTENT_TYPE_HTML, this.hmMailSender.hmCommonLogic.getStrParam(null, null, "smtp.port"), true);
		}

		//送信先
		List<String> sendToList = new ArrayList<String>();
		sendToList.add(sendTestMadd);

		//本文にテスト顧客名埋め込み
		String afmBody = afmText.replace( HmConst.AFM_REPLACE_NAME, "テスト顧客名" );
		afmBody = afmBody.replace( HmConst.AFM_REPLACE_MLM_URL, "LiveMembers 携帯版 ログインURL" );
		if(null != afmSign){
			if (HmConst.AFM_FORMAT_TEXT.equals(afmTextFormat)) {
				afmBody = afmBody + HmConst.NEW_LINE + afmSign;
			} else {
				afmBody = afmBody + HmConst.HTML_BR_TAG + afmSign;
			}
		}

		//添付画像ファイルのパス（添付画像テンポラリフォルダの画像ファイル）
		List<String> attachFileList = null;
		if(null != attachFileNameItems && attachFileNameItems.size() > 0){
			String attachFile = "";
			//登録なしのばあい
			if (afmNo == null) {
    			attachFile =
    				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
    				HmConst.COMPANY_FOLDER_NAME + File.separator +
    				huDto.getCompanyCd() + File.separator +
    				HmConst.AFM_FOLDER_NAME + File.separator +
    				HmConst.AFM_IMGTEMP_FOLDER_NAME + "_" + huDto.getHaUserId();
			} else {
    			attachFile =
    				this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
    				HmConst.COMPANY_FOLDER_NAME + File.separator +
    				huDto.getCompanyCd() + File.separator +
    				HmConst.AFM_FOLDER_NAME + File.separator +
    				afmNo + File.separator + HmConst.AFM_IMGTEMP_FOLDER_NAME;
			}

			//添付ファイルリスト設定
			attachFileList = new ArrayList<String>();

			// ファイル名
			String fileName = "";

			List<File> dList = GrFile.getFileListInDir( attachFile );
			for(File nlDir : (List<File>) dList){
				//フォルダ内のファイルを取得
				List<File> fList = GrFile.getFileListInDir( attachFile + File.separator + nlDir.getName());
				for(File nlFile : (List<File>) fList){
					fileName = nlFile.getName();
					attachFileList.add(attachFile + File.separator + nlDir.getName() + File.separator + fileName);
				}
			}
		}

		//HTMLメールの場合に画像URLを絶対パスに変更
		if (HmConst.AFM_FORMAT_HTML.equals(afmTextFormat)) {
			afmBody = afmBody.replace("../../../../hm_data/", this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY));
			//font sizeタグがstyleで出力される
			//携帯でstyleが使えないのでstyleをfontタグに置換
			afmBody = afmBody.replace("<span style=\"font-size: ", "<font size=\"");
			afmBody = afmBody.replace("</span>", "</font>");
		}

		//本文に返信不可の文章を追加
		if (HmConst.AFM_FORMAT_TEXT.equals(afmTextFormat)) {
			afmBody = afmBody + HmConst.NEW_LINE + this.hmMailSender.hmCommonLogic.getStrParam(null, null, HmConst.MAIL_NOT_REPLY_TEXT_BODY);
		} else {
			afmBody = afmBody + HmConst.HTML_BR_TAG + this.hmMailSender.hmCommonLogic.getStrParam(null, null, HmConst.MAIL_NOT_REPLY_HTML_BODY);
		}

		//送信情報設定
		this.hmMailSender.setSendMailInfo(
				afmTitle, afmBody, sendToList, afmFromMadd, afmFromName, attachFileList, htmlImgFileList, null);

		//送信
		this.hmMailSender.send();

		//送信先アドレスを履歴に保存
		AfterFollowMailTestReciverDto afmtrDto =
			afterFollowMailTestReciverDao.selectById(huDto.getCompanyCd(), sendTestMadd);
		if (afmtrDto == null) {
			afmtrDto = new AfterFollowMailTestReciverDto();
			afmtrDto.setCompanyCd(huDto.getCompanyCd());
			afmtrDto.setAfmtrMailAddress(sendTestMadd);
			afmtrDto.setRegDate(GrDate.getSysTimestamp());
			afmtrDto.setRegUser(huDto.getHaUserId());
			afmtrDto.setTimestamp(GrDate.getSysTimestamp());
			afmtrDto.setUpdUser(huDto.getHaUserId());
			afterFollowMailTestReciverDao.insert(afmtrDto);
		}
	}

	/**
	 * チェックをすべてはずす
	 * @param sessionId		セッションID
	 */
	public void allSelectOff(String sessionId) {

		this.afterFollowMailSendTempDao.deleteAllSelect(sessionId);
	}

	/**
	 * 年代種別マスタからフォーム用リストへ
	 * @author n.shinki
	 * @param companyCd ：会社コード
	 * @return フォーム用リスト
	 */
	protected List<ConsumerKbnDto> getConsumerKbnList(final Integer companyCd) {

		List<ConsumerKbnDto> consumerKbnList = this.consumerKbnDao.selectListByCompanyCd(companyCd);

		return consumerKbnList;
	}

}
