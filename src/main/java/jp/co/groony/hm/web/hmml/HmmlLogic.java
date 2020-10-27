/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * 携帯用は HMMK
 */
package jp.co.groony.hm.web.hmml;

import java.net.URI;
import java.sql.Timestamp;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.HmLogic;
import jp.co.groony.hm.dao.AppFunctionCtrlDao;
import jp.co.groony.hm.dao.KokyakuLoginDao;
import jp.co.groony.hm.dao.KokyakuMemberRankDao;
import jp.co.groony.hm.dao.PosSystemManageDao;
import jp.co.groony.hm.dao.ReservationTextManagementDao;
import jp.co.groony.hm.dto.AppFunctionCtrlDto;
import jp.co.groony.hm.dto.KokyakuLoginDto;
import jp.co.groony.hm.dto.KokyakuMemberRankDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.hm.logic.HmServiceLogic;
import jp.co.groony.util.GrDate;

/**
 * ロジッククラスの抽象クラス
 *
 * @author abe
 *
 */
public abstract class HmmlLogic extends HmLogic {

	/*----------------------------------------------*/
	/* 定数											*/
	/*----------------------------------------------*/
	public static final String UNDECIDED_NAME = "未定";
	public static final int UNDECIDED_TIME = 1;	// 未定は1時間

	public static final String NONE_STAFF_NAME = "指名なし";	// 担当スタッフ選択 希望なし
	public static final String NONE_STAFF_NAME2 = "希望なし";	// 担当スタッフ選択 希望なし

	public static final String RESERV_MARGIN_VALUE = "hmml.reserv.margin.value";	// 予約マージン数 パラメータマスタ 検索キー

	/**
	 * 機能コード。汎用マスタ（"0000000099"）を参照
	 *    hanyou_mastテーブルの「ホームページ連動予約」汎用マスタ("0000000099";"9")
	 */
	private static final String APP_FUNCTION_CD = "9";

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * サービス共通ロジック
	 */
	public transient HmServiceLogic hmServiceLogic;

	/**
	 * 顧客マスタ Dao
	 */
	public transient KokyakuLoginDao kokyakuLoginDao;

	/**
	 * POS管理Dao
	 */
	public PosSystemManageDao posSystemManageDao;

	/**
	 * 有効機能 Dao
	 */
	public transient AppFunctionCtrlDao appFunctionCtrlDao;

	/**
	 * 予約ページ設定Dao
	 */
	public transient ReservationTextManagementDao reservationTextManagementDao;

	/**
	 * 会員ランクと顧客の紐付けDao
	 */
	public KokyakuMemberRankDao kokyakuMemberRankDao;


	/**
	 * DEBUG用 メールアドレスチェック機能(trueでチェックしない)
	 */
	protected boolean isNotDuplicateMailAddressCheck = false;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * メールアドレス重複チェック
	 *
	 * @param 会社コード
	 * @param メールアドレス
	 * @return false:一意 true:重複 もしくは エラー
	 */
	public boolean isNotUniqueMailAddress(Integer companyCd, String mailAddress) {

		if(isNotDuplicateMailAddressCheck) {
			return false;	// メールアドレス重複チェックなし
		}

		// 会社コード チェック
		if(null == companyCd){
			return true;
		}

		// パスワード入力必須チェック
		if(null == mailAddress){
			return true;
		}

		// 会社コード、メールアドレスで該当件数取得
		int count = this.kokyakuLoginDao.selectByCompanyCdMailAddressCount(companyCd, mailAddress);
		if(0 < count) {
			// 既に登録されているためエラー
			return true;
		}

		return false;
	}

	/**
	 * 会社コード、メールアドレスで最新の顧客マスタデータ取得
	 *
	 * @param 会社コード
	 * @param メールアドレス
	 * @return KokyakuLoginDto
	 */
	public KokyakuLoginDto getByCompanyCdMailAddressOrderUpd(Integer companyCd, String mailAddress) {

		// 会社コード チェック
		if(null == companyCd){
			return null;
		}

		// パスワード入力必須チェック
		if(null == mailAddress){
			return null;
		}

		List<KokyakuLoginDto> kokyakuList = this.kokyakuLoginDao.selectByCompanyCdMailAddressOrderUpd(companyCd, mailAddress);
		if(0 == kokyakuList.size())
			return null;

		// 最新データのみ取得する
		KokyakuLoginDto kyaDto = kokyakuList.get(0);

		return kyaDto;
	}

	/**
	 * 予約機能使用可能判定
	 * @return 判定結果(true 利用可能)
	 */
	public boolean isAvailableReservation(Integer companyCd, Integer officeCd) {

		// 会員ページ予約受付フラグ
		if(0 >= this.reservationTextManagementDao.selectCountByKaiinPageReservationFlag(companyCd, officeCd))
			return false;

		// 機能が使用可能か判定
		AppFunctionCtrlDto appFunctionCtrlDto = appFunctionCtrlDao.selectById(companyCd, APP_FUNCTION_CD);
		if(null == appFunctionCtrlDto)
			return false;

		return true;
	}

	/**
	 * ログイン処理
	 * ※ログインに失敗した場合はメッセージ例外を返却します。
	 *  SRuntimeException("Wapp0005") : ログインID未登録
	 *  SRuntimeException("Wapp0006") : パスワードが異なる
	 *  @param 会社コード
	 *  @param メールアドレス
	 *  @param パスワード
	 * @return ログインユーザ情報
	 * @throws SRuntimeException
	 */
	public KokyakuLoginDto loginProc(Integer companyCd, String mailAddress, String password) throws SRuntimeException {

		//会社コード チェック
		if(null == companyCd){
			throw new SRuntimeException("Wapp0009");
		}
		//パスワード入力必須チェック
		if(null == mailAddress || null == password){
			throw new SRuntimeException("Wapp0009");
		}

		// 会社コード、メールアドレスでユーザ取得
		List<KokyakuLoginDto> kyaList = this.kokyakuLoginDao.selectByCompanyCdMailAddressOrderUpd(companyCd, mailAddress);

		KokyakuLoginDto kyaDto;
		if(null == kyaList || 0 == kyaList.size()) {
			// メールアドレス未登録
    		throw new SRuntimeException("Wapp0005");
		} else {
			// 更新日付が最新のデータのみ処理対象とする。（同一メールアドレスが複数存在する場合は最新を対象とする）
			kyaDto = kyaList.get(0);
			if(true != password.equals(kyaDto.getKyaPass())) {
				// ログイン失敗
	    		throw new SRuntimeException("Wapp0006");
			}
		}
		return kyaDto;
	}
	/**
	 * ポイントシステム利用フラグ取得
	 * @author kakuta
	 *
	 * @param companyCd 会社コード
	 * @return
	 */
	public boolean getPointActiveFlg(Integer companyCd) {

		int cnt = posSystemManageDao.selectPointActiveCount(companyCd);

		if (cnt > 0) return true;

		return false;
	}

	/**
	 * 予約ページ設定の取得
	 *
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public ReservationTextManagementDto getReservationTextManagementDto(Integer companyCd, Integer officeCd) {
		return this.reservationTextManagementDao.selectById(companyCd, officeCd);
	}

	/**
	 * 予約の取り消し締切期限
	 *
	 * @param reservationStartTime
	 * @param cancelLimitTimeHour
	 * @return
	 */
	public Timestamp cancelLimitTime(Timestamp reservationStartTime, Integer cancelLimitTimeHour) {

		if (reservationStartTime == null || cancelLimitTimeHour == null) {
			return null;
		} else {
			return GrDate.addHourTimestamp(reservationStartTime, -cancelLimitTimeHour);
		}
	}

	/**
	 * LiveMembersId取得
	 * @param kokyakuCd
	 * @return
	 */
	public String getLiveMembersId(Integer kokyakuCd){
		String environment = "";
		try {
			environment = new URI(this.hmProp.rPropStr( HmConst.HM_LOGIN_ROOT_PROPKEY )).getHost();
			environment = environment.replaceAll(".power-k.jp", "");
		}catch (Exception e){
		}

		if (kokyakuCd != null) {
			return environment + "-" + kokyakuCd.toString();
		} else {
			return "";
		}
	}

	/**
	 * 店舗ID取得
	 * @param companyCd
	 * @param officeCd
	 * @param kokyakuCd
	 * @return
	 */
	public String getTenpoId(Integer companyCd, Integer officeCd, Integer kokyakuCd) {
		if (companyCd != null && officeCd != null && kokyakuCd != null) {
			String environment = "";
			try {
				environment = this.hmProp.rPropStr(HmConst.HM_FQDN_NAME);
				environment = environment.replaceAll(".power-k.jp", "");
			}catch (Exception e){
				return "";
			}
			return environment + "-" + companyCd.toString() + "-" + officeCd.toString() + "-" + kokyakuCd.toString();
		} else {
			return "";
		}
	}

	/**
	 * 顧客の会員ランク取得
	 *
	 * @param companyCd
	 * @param kokyakuCd
	 * @return
	 */
	public LoginKokyakuMemberRankDto getLoginKokyakuMemberRankDto(Integer companyCd, Integer kokyakuCd) {

		LoginKokyakuMemberRankDto loginKokyakuMemberRankDto = null;

		//顧客会員ランク
		KokyakuMemberRankDto kokyakuMemberRankDto = kokyakuMemberRankDao.selectByKeyNoDelete(companyCd, kokyakuCd);
		if (kokyakuMemberRankDto != null) {

			loginKokyakuMemberRankDto = new LoginKokyakuMemberRankDto();

			//会員ランクコード
			loginKokyakuMemberRankDto.setMemberRankCd(kokyakuMemberRankDto.getMemberRankCd());
			//会員ランク名
			loginKokyakuMemberRankDto.setMemberRankName(kokyakuMemberRankDto.getMemberRankName());
			//有効期間の設定有
			loginKokyakuMemberRankDto.setMemberRankLimitFlg(kokyakuMemberRankDto.isMemberRankLimitFlg());
			//会員ランク 期間開始日
			loginKokyakuMemberRankDto.setRankLimitStartDate(kokyakuMemberRankDto.getRankLimitStartDate());
			//会員ランク 期間終了日
			loginKokyakuMemberRankDto.setRankLimitEndDate(kokyakuMemberRankDto.getRankLimitEndDate());
			//LiveMembersからの予約を許可（true:予約を許可）
			loginKokyakuMemberRankDto.setMemberRankReservationFlg(kokyakuMemberRankDto.isMemberRankReservationFlg());


			//有効期間の設定有
			if (kokyakuMemberRankDto.isMemberRankLimitFlg() && kokyakuMemberRankDto.getRankLimitEndDate() != null) {

				Timestamp sysDate = GrDate.rdownTimestamp(GrDate.getSysTimestamp(), "HOUR");

				//会員ランク 期限切れまでの日数
				int memberRankLimitDay = GrDate.differenceDays(GrDate.rdownTimestamp(kokyakuMemberRankDto.getRankLimitEndDate(), "HOUR"), sysDate);
				memberRankLimitDay++;
				//期間切れならランク無し
				if (memberRankLimitDay <= 0) {
					return null;
				}
				//当日が期間外ならランク無し
				if (!GrDate.checkLimit( kokyakuMemberRankDto.getRankLimitStartDate(), kokyakuMemberRankDto.getRankLimitEndDate())) {
					return null;
				}

				loginKokyakuMemberRankDto.setMemberRankLimitDay(memberRankLimitDay);

				//お知らせ日数有
				if (kokyakuMemberRankDto.getMemberRankNoticeDay() != null) {

					//会員ランク 有効期間終了間近フラグ
					//"and to_char(cast(kmr.rank_limit_end_date as date)-mr.member_rank_notice_day, 'yyyymmdd') <= to_char(current_timestamp, 'yyyymmdd') " +
					if (GrDate.compareToTimestamp(
							GrDate.rdownTimestamp(GrDate.addDate(kokyakuMemberRankDto.getRankLimitEndDate(), kokyakuMemberRankDto.getMemberRankNoticeDay()*-1), "HOUR"),
							sysDate) <= 0) {

						loginKokyakuMemberRankDto.setMemberRankLimitNoticeFlg(true);
					} else {
						loginKokyakuMemberRankDto.setMemberRankLimitNoticeFlg(false);
					}
				} else {
					loginKokyakuMemberRankDto.setMemberRankLimitNoticeFlg(false);
				}

			}

		}

		return loginKokyakuMemberRankDto;
	}


}

