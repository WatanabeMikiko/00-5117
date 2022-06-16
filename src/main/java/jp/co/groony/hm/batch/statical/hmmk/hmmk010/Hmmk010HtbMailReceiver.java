/**
 *
 */
package jp.co.groony.hm.batch.statical.hmmk.hmmk010;

import java.io.IOException;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.mail.AuthenticationFailedException;
import javax.mail.Message;
import javax.mail.MessagingException;

import org.apache.log4j.Logger;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmMailSender;
import jp.co.groony.hm.dao.GoodsDao;
import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.TentativeReservationDao;
import jp.co.groony.hm.dao.TentativeReservationDetailsDao;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.TentativeReservationDetailsDto;
import jp.co.groony.hm.dto.TentativeReservationDto;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.hm.util.HmProp;
import jp.co.groony.mail.GrMailReceiver;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrNumeric;

/**
 * HTB予約取込ロジック
 * @author mcea-yamada
 *
 */
public class Hmmk010HtbMailReceiver extends GrMailReceiver {

	private static Logger clog = Logger.getLogger(Hmmk010HtbMailReceiver.class);

	/**
	 * システム共通ロジック
	 */
	public transient HmCommonLogic hmCommonLogic;

	/**
	 * システム共通プロパティファイルのインスタンス
	 */
	public HmProp hmProp;

	/**
	 * メール送信クラス(S2コンポーネント)
	 */
	public HmMailSender hmMailSender;

	/**
	 * 販促ユーザDao
	 */
	public HansokuUserDao hansokuUserDao;

	/**
	 * 商品Dao
	 */
	public GoodsDao goodsDao;

	/**
	 * 商品詳細Dao
	 */
	public GoodsDetailsDao goodsDetailsDao;

	/**
	 * 仮予約Dao
	 */
	public TentativeReservationDao tentativeReservationDao;

	/**
	 * 仮予約詳細Dao
	 */
	public TentativeReservationDetailsDao tentativeReservationDetailsDao;

	/**
	 * 会社コード
	 */
	private Integer companyCd;

	/**
	 * 店舗コード
	 */
	private Integer officeCd;

	/**
	 * 端末ID
	 */
	private String termId;

	/**
	 * コンストラクタ
	 */
	public Hmmk010HtbMailReceiver() {
		super();

		// システム共通プロパティファイルのインスタンス生成
		this.hmProp = new HmProp();
	}

	/**
	 * 初期処理
	 *
	 */
	public void init() {
		this.smtpHost = this.hmCommonLogic.getStrParam( null, null, "smtp.address" );		// SMTPサーバアドレス
		this.pop3Host = this.hmCommonLogic.getStrParam( null, null, "pop3.address" );		// POP3サーバアドレス
		this.pop3Port = this.hmCommonLogic.getStrParam( null, null, "pop3.port" );		// POP3ポート
		this.pop3ConnectionTimeout =
			this.hmCommonLogic.getStrParam( null, null, "pop3.connection.timeout" );		// POP3コネクションタイムアウト
		this.pop3Timeout = this.hmCommonLogic.getStrParam( null, null, "pop3.timeout" );	// POP3タイムアウト
		this.authFlg = "true";																// 認証必要の有無
		this.rcvFolderName =
			this.hmCommonLogic.getStrParam( null, null, "pop3.rcv.folder.name" );			// POP3受信フォルダ名
		this.mailEncode = this.hmCommonLogic.getStrParam( null, null, "mail.encode" );	// 文字エンコード

		this.pop3sFlg = HmConst.PARAM_ON.equals(this.hmCommonLogic.getStrParam( null, null, "pop3.using.pop3s"));	// POP3Sフラグ
		this.debugFlg = HmConst.PARAM_ON.equals(this.hmCommonLogic.getStrParam( null, null, "Hmmk010HtbMailReceiver.debugflg" )) ? "true" : "false";	// デバッグの有無

		//本システムのSMTPサーバ情報を設定
		this.hmMailSender.setSmtpSvrInfo();
	}

	/**
	 *　メッセージ処理
	 *  ※業務子クラスで実装する。
	 *  (メッセージコンテンツ処理メソッド事足りるので必要ないと思われるメソッド)
	 */
	protected void messageProc( Message message )
		throws MessagingException, IOException {

		// 本文を取得
		this.bodyInfo(message);
		String bodyText = this.getBodyText();
		// 件名を取得
		this.subjectInfo(message);
		String subject = this.getSubject();

		Timestamp sysDate = GrDate.getSysTimestamp();

		// 本文解析
		Hmmk010HtbMailDto dtoMailBody = convertMailBodyText(subject, bodyText);
		if(null == dtoMailBody) {
			clog.info("[messageProc] 取り込み対象のメールではありません。");
			clog.info(bodyText);
			return;
		}
		if(null == dtoMailBody.getReservationDate()
				|| null == dtoMailBody.getReservationStartTime()) {
			clog.info("[messageProc] 日時の取得に失敗しました。");
			clog.info(bodyText);
			return;
		}

		if(dtoMailBody.isCancelFlag()) {
			// キャンセル ///////////////////////////////////////////////////////
			TentativeReservationDto rDto = tentativeReservationDao.selectByReservationNo(dtoMailBody.getReserveNo());
			if(null == rDto) {
				clog.info("[messageProc] キャンセルメールに対応する予約がありません。");
				clog.info(bodyText);
				return;
			}
			rDto.setCancelFlag(true);
			rDto.setCancelMailText(bodyText);
			rDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
			rDto.setUpdDate(sysDate);
			tentativeReservationDao.update(rDto);
		} else {
			insTentativeReservation(bodyText, sysDate, dtoMailBody);
		}
	}

	/**
	 * @author kakuta
	 *
	 * @param bodyText		メール本文
	 * @param sysDate		システム日時
	 * @param dtoMailBody	受信メール内容DTO
	 */
	public void insTentativeReservation(String bodyText, Timestamp sysDate, Hmmk010HtbMailDto dtoMailBody) {

		// 通常 ////////////////////////////////////////////////////////

		// 登録 ////////////////////////////////////////////////
		TentativeReservationDto rDto = new TentativeReservationDto();
		// 会社コード
		rDto.setCompanyCd(this.companyCd);
		// 店舗コード
		rDto.setOfficeCd(this.officeCd);
		// 端末ID
		rDto.setTermId(this.termId);
		// メール内容
		rDto.setMailText(bodyText);
		// 顧客名
		rDto.setKokyakuName(dtoMailBody.getKokyakuName());
		// 顧客名(姓)
		rDto.setKokyakuLastName(dtoMailBody.getKyaSei());
		// 顧客名(名)
		rDto.setKokyakuFirstName(dtoMailBody.getKyaMei());
		// 顧客ふりがな
		rDto.setKokyakuFurigana(dtoMailBody.getKyaFurigana());
		// 予約日
		rDto.setReservationDate(dtoMailBody.getReservationDate());
		// 予約開始時間
		rDto.setReservationStartTime(dtoMailBody.getReservationStartTime());
		// 削除フラグ
		rDto.setDeleteFlag(false);
		// データ区分
		rDto.setDataKbn("1");
		// キャンセルか否か
		rDto.setCancelFlag(false);
		// 予約番号
		rDto.settReservationNo(dtoMailBody.getReserveNo());
		// 登録・更新
		rDto.setRegUser(HmConst.BATCH_SYSTEM_USERID);
		rDto.setRegDate(sysDate);
		rDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
		rDto.setUpdDate(sysDate);

		// 担当ID
		if(null != dtoMailBody.getTantouName()) {
			HansokuUserDto hansokuUserDto = hansokuUserDao.selectByHaUserName2(this.companyCd, this.officeCd, dtoMailBody.getTantouName());
			// 所属しているスタッフにいない場合はヘルプスタッフを探す
			if(null == hansokuUserDto && dtoMailBody.getReservationDate() != null) {
				try {
					hansokuUserDto = hansokuUserDao.selectByHelpHaUserName(
							this.companyCd, GrDate.timestampToDate(dtoMailBody.getReservationDate()), this.officeCd, dtoMailBody.getTantouName());
				} catch (ParseException e) {
					//予約年月日でParseExceptionが発生した場合は担当ID未設定で抜ける
					exceptionPrint(e);
				}
			}
			if(null != hansokuUserDto) {
				rDto.setTantouId(hansokuUserDto.getHaUserId());
			}
		}

		// 商品ID
		Timestamp tmEndTime = rDto.getReservationStartTime();
		GoodsDto goodsDto = null;
		GoodsDetailsDto goodsDetailsDto = null;
		Integer hh = null;
		Integer mm = null;
		// メニュー
		String goodsId = null;
		if(null != dtoMailBody.getGoodName()) {
			goodsDto = goodsDao.selByGoodsName2(this.companyCd, dtoMailBody.getGoodName());
			if(null != goodsDto) {
				goodsId = goodsDto.getGdsGoodsId();
				// 作業時間を取得する
				goodsDetailsDto = goodsDetailsDao.selectById(this.companyCd, goodsId, this.officeCd);
				if(null != goodsDetailsDto) {
					if(null != goodsDetailsDto.getWorkingHours()) {
						hh = Integer.parseInt(GrDate.timestampToStr(goodsDetailsDto.getWorkingHours(), "HH"));
						mm = Integer.parseInt(GrDate.timestampToStr(goodsDetailsDto.getWorkingHours(), "mm"));
						tmEndTime = GrDate.addHourTimestamp(tmEndTime, hh);
						tmEndTime = GrDate.addMinuteTimestamp(tmEndTime, mm);
					}
				}
			}
		}
		// ご利用クーポン
		String goodsId2 = null;
		if(null != dtoMailBody.getCouponName()) {
			goodsDto = goodsDao.selByHpbCouponName(this.companyCd, dtoMailBody.getCouponName());
			if(null != goodsDto) {
				goodsId2 = goodsDto.getGdsGoodsId();
				// 作業時間を取得する
				goodsDetailsDto = goodsDetailsDao.selectById(this.companyCd, goodsId2, this.officeCd);
				if(null != goodsDetailsDto) {
					if(null != goodsDetailsDto.getWorkingHours()) {
						hh = Integer.parseInt(GrDate.timestampToStr(goodsDetailsDto.getWorkingHours(), "HH"));
						mm = Integer.parseInt(GrDate.timestampToStr(goodsDetailsDto.getWorkingHours(), "mm"));
						tmEndTime = GrDate.addHourTimestamp(tmEndTime, hh);
						tmEndTime = GrDate.addMinuteTimestamp(tmEndTime, mm);
					}
				}
			}
		}
		if (tmEndTime != null && tmEndTime.compareTo(rDto.getReservationStartTime()) > 0) {
			rDto.setReservationEndTime(tmEndTime);
		} else {
			// 商品名がない場合は予約終了時間を+作業時間で設定する
			rDto.setReservationEndTime(getDefaultEndTime(rDto.getReservationStartTime(), dtoMailBody.getWorkTime()));
		}
		// 登録
		tentativeReservationDao.insert(rDto);

		int rdCd = 0;
		// メニューがあるとき詳細を登録する
		if(null != goodsId) {
			// シーケンスから最新IDを取得する
			rDto.settReservationCd(this.tentativeReservationDao.getCurrvalTentativeReservationCdSeq());

			TentativeReservationDetailsDto rdDto = new TentativeReservationDetailsDto();
			// 会社コード
			rdDto.setCompanyCd(this.companyCd);
			// 店舗コード
			rdDto.setOfficeCd(this.officeCd);
			// 仮予約コード
			rdDto.settReservationCd(rDto.gettReservationCd());
			// 仮予約詳細コード
			rdDto.settReservationDetailsCd(++rdCd);
			// 商品ID
			rdDto.setGoodsId(goodsId);
			// 登録・更新
			rdDto.setRegUser(HmConst.BATCH_SYSTEM_USERID);
			rdDto.setRegDate(sysDate);
			rdDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
			rdDto.setUpdDate(sysDate);

			// 登録
			tentativeReservationDetailsDao.insert(rdDto);
		}
		// ご利用クーポンがあるとき詳細を登録する
		if(null != goodsId2) {
			// シーケンスから最新IDを取得する
			rDto.settReservationCd(this.tentativeReservationDao.getCurrvalTentativeReservationCdSeq());

			TentativeReservationDetailsDto rdDto = new TentativeReservationDetailsDto();
			// 会社コード
			rdDto.setCompanyCd(this.companyCd);
			// 店舗コード
			rdDto.setOfficeCd(this.officeCd);
			// 仮予約コード
			rdDto.settReservationCd(rDto.gettReservationCd());
			// 仮予約詳細コード
			rdDto.settReservationDetailsCd(++rdCd);
			// 商品ID
			rdDto.setGoodsId(goodsId2);
			// 登録・更新
			rdDto.setRegUser(HmConst.BATCH_SYSTEM_USERID);
			rdDto.setRegDate(sysDate);
			rdDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
			rdDto.setUpdDate(sysDate);

			// 登録
			tentativeReservationDetailsDao.insert(rdDto);
		}
	}

	/**
	 * 終了時間デフォルト値を取得する
	 * @param startTime
	 * @param workTime
	 * @return
	 */
	private Timestamp getDefaultEndTime(Timestamp startTime, Timestamp workTime) {
		Timestamp tmEndTime = null;
		if(workTime != null) {
			Calendar cal = Calendar.getInstance();
			cal.setTime(workTime);
			int hh = cal.get(Calendar.HOUR_OF_DAY);
			tmEndTime = GrDate.addHourTimestamp(startTime, hh);
			int mm = cal.get(Calendar.MINUTE);
			tmEndTime = GrDate.addMinuteTimestamp(tmEndTime, mm);
		} else {
			tmEndTime = GrDate.addMinuteTimestamp(startTime, 30);
		}
		return tmEndTime;
	}

	/**
	 * メールの内容を解析してDTOを生成する
	 * @return
	 */
	public Hmmk010HtbMailDto convertMailBodyText(String subject, String bodyText) {
		Hmmk010HtbMailDto dtoMailBody = new Hmmk010HtbMailDto();

		if(null == bodyText) return null;

		//予約番号
		String reserveNo = null;
		//顧客名
		String kya_name = null ;
		//顧客名（姓）
		String kya_name_sei = null ;
		//顧客名（名）
		String kya_name_mei = null ;
		//ふりがな
		String kya_name_kana = null ;
		//予約年月日
		Date reservation_date = null;
		//開始時間
		Date reservation_start_time = null;
		//担当スタッフ
		String tantou_staff = null;
		//商品
		String goods = null;
		//クーポン
		String coupon = null;
		//施術時間
		Date work_time = null;

		String keyword = null;

		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy年MM月dd日");
		dateFormat.setLenient(false);
		SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm");
		timeFormat.setLenient(false);
		SimpleDateFormat workFormat = new SimpleDateFormat("HH時間mm分");
		workFormat.setLenient(false);

		String KEY_RESERVE_NO = this.hmCommonLogic.getStrParam( null, null, "tentative.resevation.htb.no" );
		String KEY_NAME = this.hmCommonLogic.getStrParam( null, null, "tentative.resevation.htb.name" );
		String KEY_DATETIME = this.hmCommonLogic.getStrParam( null, null, "tentative.resevation.htb.datetime" );
		String KEY_TANTOU = this.hmCommonLogic.getStrParam( null, null, "tentative.resevation.htb.tantou" );
		String KEY_GOODS = this.hmCommonLogic.getStrParam( null, null, "tentative.resevation.htb.goods" );
		String KEY_COUPON = this.hmCommonLogic.getStrParam( null, null, "tentative.resevation.htb.coupon" );
		String KEY_PRIFIX = this.hmCommonLogic.getStrParam( null, null, "tentative.resevation.htb.prifix" );
		String KEY_WORK_TIME = this.hmCommonLogic.getStrParam( null, null, "tentative.resevation.htb.worktime" );

		List<String> lstKeyTantou = Arrays.asList(KEY_TANTOU.split(","));

		// CRを除去
		bodyText = bodyText.replace("\r", "");
	    // LFで分割
	    String[] aryMailLf = bodyText.split("\n");

	    // 対象メールか判定する
	    if(!isTargetMail(aryMailLf)) {
	    	return null;
	    }

	    // キャンセルメールか判断する
	    dtoMailBody.setCancelFlag(false);
	    if(isCancelMail(subject)) {
	    	dtoMailBody.setCancelFlag(true);
	    }

	    for(String str : aryMailLf) {
			//接頭記号の取り出し
			if (str.indexOf(KEY_PRIFIX) != -1){
				try {
					keyword = str.substring(str.indexOf(KEY_PRIFIX)+1, str.length()-str.indexOf(KEY_PRIFIX));
					//System.out.println(keyword);
					continue;
				} catch(StringIndexOutOfBoundsException e) {
					this.exceptionPrint( e );
					//取込対象外にしない。
					//return null;
				}
				//System.out.println(keyword);
				//continue;
			} else if(str.indexOf(KEY_WORK_TIME) != -1) {
				// 施術時間のキーワードを検索する
				keyword = KEY_WORK_TIME;
			}

			//データ部の取り出し
			if(keyword != null){
				keyword = keyword.trim();
				// 予約番号の場合
				if(keyword.equals(KEY_RESERVE_NO)){
					reserveNo = str.trim();
				}
				//氏名の場合
				else if(keyword.equals(KEY_NAME)){

					//「（」で分割
					String[] strAry = str.replaceAll("^[\\s　]*", "").replaceAll("[\\s　]*$", "").split("（");

					kya_name = strAry[0].toString();
					String[] nameAry = kya_name.split(" ");
					kya_name_sei = nameAry[0].toString();
					if(nameAry.length > 1) {
						kya_name_mei = nameAry[1].toString();
						if(strAry.length > 1) kya_name_kana = strAry[1].split("）")[0].toString();
					}
				}else if(keyword.equals(KEY_DATETIME)){
					try {
						reservation_date = dateFormat.parse(str.replaceAll("^[\\s　]*", "").replaceAll("[\\s　]*$", "").split("（")[0].toString());
						reservation_start_time = timeFormat.parse(str.replaceAll("^[\\s　]*", "").replaceAll("[\\s　]*$", "").split("）")[1].toString());
					}catch ( ParseException e ) {
						this.exceptionPrint( e );
						//System.out.println(e);
					} finally {
						keyword = null;
					}
				}else if(lstKeyTantou.contains(keyword)){
					tantou_staff = str.replaceAll("^[\\s　]*", "").replaceAll("[\\s　]*$", "");
				}else if(keyword.equals(KEY_GOODS)){
					goods = str.replaceAll("^[\\s　]*", "").replaceAll("[\\s　]*$", "");
				}else if(keyword.equals(KEY_COUPON)){
					if (coupon == null) {
						coupon = str.replaceAll("^[\\s　]*", "").replaceAll("[\\s　]*$", "");
					} else {
						coupon = coupon + str.replaceAll("^[\\s　]*", "").replaceAll("[\\s　]*$", "");
					}
				}else if(keyword.equals(KEY_WORK_TIME)) {
					try {
						String sWorkTime = str.substring(str.indexOf(keyword) + keyword.length() + 1);
						sWorkTime = sWorkTime.substring(0, sWorkTime.length() - 1);
						if(sWorkTime.indexOf("時間") < 0) {
							sWorkTime = "00時間" + sWorkTime;
						}
						if(sWorkTime.indexOf("分") < 0) {
							sWorkTime += "00分";
						}
						// System.out.println("[施術時間]work_time=" + sWorkTime);
						work_time = workFormat.parse(sWorkTime);
					}catch ( ParseException e ) {
						this.exceptionPrint( e );
						//System.out.println(e);
					}
				}
				if (keyword != null && !keyword.equals(KEY_COUPON)) {
					keyword = null;
				}
			}
		}

	    dtoMailBody.setCompanyCd(this.companyCd);
	    dtoMailBody.setOfficeCd(this.officeCd);
	    dtoMailBody.setTermId(this.termId);
	    dtoMailBody.setReserveNo(reserveNo);
	    dtoMailBody.setKokyakuName(kya_name);
	    dtoMailBody.setKyaSei(kya_name_sei);
	    dtoMailBody.setKyaMei(kya_name_mei);
	    dtoMailBody.setKyaFurigana(kya_name_kana);
	    if(null != reservation_date) {
	    	dtoMailBody.setReservationDate(GrDate.dateToTimestamp(reservation_date));
	    }
	    if(null != reservation_start_time && null != reservation_date) {
	    	String dateStr = GrDate.dateToStr(reservation_date, "yyyy/MM/dd");
	    	String timeStr = timeFormat.format(reservation_start_time);
	    	Timestamp tmStart = GrDate.strToTimestamp(dateStr + " " + timeStr, "yyyy/MM/dd HH:mm");
	    	dtoMailBody.setReservationStartTime(tmStart);
	    }
	    dtoMailBody.setTantouName(tantou_staff);
	    dtoMailBody.setGoodName(goods);
	    dtoMailBody.setCouponName(coupon);
	    if(null == work_time) {
	    	try {
		    	work_time = GrDate.addMinute(workFormat.parse("00時間00分"), GrNumeric.convNull(this.hmCommonLogic.getIntegerParam(this.companyCd, null, HmConst.RESEVATION_DEFAULT_MINUTE), 30));
	    	} catch (ParseException e) {
				this.exceptionPrint( e );
			}
	    }
    	dtoMailBody.setWorkTime(GrDate.dateToTimestamp(work_time));

		return dtoMailBody;
	}

	/**
	 * 対象メールか判定する
	 * @param aryMailLf
	 * @return
	 */
	private boolean isTargetMail(String[] aryMailLf) {
		String KEY_JUDGE = this.hmCommonLogic.getStrParam( null, null, "tentative.resevation.htb.judge" );

		for(String str : aryMailLf) {

			//メール判定文字列の検索
			//存在する場合（対象メールの場合）
			if (str.indexOf(KEY_JUDGE)!=-1){
				return true;
			}
		}
		return false;
	}

	/**
	 * キャンセルメールか判断する
	 * @param subject
	 * @return
	 */
	private boolean isCancelMail(String subject) {
		String KEY_CANCEL = this.hmCommonLogic.getStrParam( null, null, "tentative.resevation.htb.cancel" );

		//メール判定文字列の検索
		//存在する場合（対象メールの場合）
		if (subject.indexOf(KEY_CANCEL)!=-1){
			return true;
		}
		return false;
	}

	/**
	 * 指定コードのリソースプロパティを取得する
	 * @param cd
	 * @return
	 */
	public String getResProp(String cd) throws IOException {
		return this.hmProp.rPropStr(cd);
	}

	/**
	 * メールのパスワードを取得する
	 * @return
	 */
	public String getMailPassword() {
		return this.hmCommonLogic.getStrParam( null, null, "hmtl.reservation.mail.password" );
	}

	/**
	 * メールアカウントを設定する
	 * @param pop3Account
	 */
	public void setPop3Account(String pop3Account) {
		this.pop3Account = pop3Account;
	}

	/**
	 * パスワードを設定する
	 * @param pop3Password
	 */
	public void setPop3Password(String pop3Password) {
		this.pop3Password = pop3Password;
	}

	/**
	 * @param companyCd セットする companyCd
	 */
	public void setCompanyCd(Integer companyCd) {
		this.companyCd = companyCd;
	}

	/**
	 * @param officeCd セットする officeCd
	 */
	public void setOfficeCd(Integer officeCd) {
		this.officeCd = officeCd;
	}

	/**
	 * @param termId セットする termId
	 */
	public void setTermId(String termId) {
		this.termId = termId;
	}

	/**
	 * 例外ログ出力
	 */
	protected void exceptionPrint( Exception e ){
		// メール受信失敗のときはエラーをださない
		if(e instanceof AuthenticationFailedException) return;
		clog.error("############################################################");
		clog.error(e);
		StackTraceElement elements[] = e.getStackTrace();
		for (int i=0, n=elements.length; i<n; i++) {
			clog.error(elements[i].getFileName() + ":" + elements[i].getLineNumber() + " ==> " +
				elements[i].getMethodName()+"()");
		}
		clog.error("############################################################");
	}
}
