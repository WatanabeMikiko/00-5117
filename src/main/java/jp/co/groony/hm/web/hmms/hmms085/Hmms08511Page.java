package jp.co.groony.hm.web.hmms.hmms085;

import java.util.HashMap;

import org.apache.log4j.Logger;

import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.ReservationTextManagementDto;
import jp.co.groony.util.GrStr;
import net.arnx.jsonic.JSON;

/**
 * LiveMembersログイン情報取得
 * @author shirokawa
 */
public class Hmms08511Page extends Hmms085Page {

/*----------------------------------------------*/
/* 変数		    								*/
/*----------------------------------------------*/
	/**
	 * logger
	 */
	private static Logger logger = Logger.getLogger(Hmms08511Page.class);

/*----------------------------------------------*/
/* ロジック	    								*/
/*----------------------------------------------*/
	/**
	 * ロジッククラス
	 */
	public transient Hmms08511Logic hmms08511Logic;

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * POSTによりリクエストされる為、initializeではなくprerenderを開始メソッドとする。
	 *
	 * @return
	 * @throws Exception
	 */
	public Class<Hmms08511Page> prerender() throws Exception {

		try{
			// ログイン情報取得
			this.loginInfo();
		}catch(Exception e){
			logger.error(this.getParameterLog(), e);
			throw e;
		}

		return null;
	}

	/**
	 * ログイン情報取得
	 */
	private void loginInfo() throws Exception {

		Integer retCd = RET_OK;

		String officeImgUrl = null;
		String officeName = null;
		String officeKana = null;
		String officeTel = null;
		Boolean liveMembersFlag = null;

		try {

			if(!this.isLmappMultiLogin()) {
				throw new Exception("LiveMembersアプリ リリース前");
			}

			// requestパラメータより、会社コードを取得。
			Integer companyCd = Integer.valueOf( this.request.getParameter( "companyCd" ) );
			// requestパラメータより、店舗コードを取得。
			Integer officeCd = Integer.valueOf( this.request.getParameter( "officeCd" ) );
			// requestパラメータより、顧客コードを取得。
			Integer kokyakuCd = Integer.valueOf( this.request.getParameter( "kokyakuCd" ) );

			//入力チェック
			OfficeDto office = this.hmms08511Logic.getOffice(companyCd, officeCd);
			if(office == null) {
				throw new NotExistException("該当店舗なし companyCd:" + companyCd + " officeCd:" + officeCd);
			}
			KokyakuDto kokyaku = this.hmms08511Logic.getKokyaku(companyCd, kokyakuCd);
			if(kokyaku == null) {
				throw new NotExistException("該当顧客なし companyCd:" + companyCd + " kokyakuCd:" + kokyakuCd);
			}

			if(!this.hmms08511Logic.isLmAppUseFlag(companyCd, kokyakuCd)) {
				throw new UnusableException("該当顧客利用不可 companyCd:" + companyCd + " kokyakuCd:" + kokyakuCd);
			}

			liveMembersFlag = !(kokyaku.getKyaPass() == null || "".equals(kokyaku.getKyaPass()));

			if(!GrStr.isBlank(office.getOfName())) {
				officeName = office.getOfName();
			}else {
				officeName = "";
			}

			if(!GrStr.isBlank(office.getOfKname())) {
				officeKana = office.getOfKname();
			}else {
				officeKana = "";
			}

			if (!GrStr.isBlank(office.getOfTel1())) {
				officeTel = office.getOfTel1().replaceAll("-", "");
			} else {
				officeTel = "";
			}

			ReservationTextManagementDto reservationTextManagement = this.hmms08511Logic.getReservationTextManagement(companyCd, officeCd);
			if(reservationTextManagement != null && reservationTextManagement.getSyoukaiEyeCatchingImgUrl() != null) {
				officeImgUrl = reservationTextManagement.getSyoukaiEyeCatchingImgUrl();
			}else {
				officeImgUrl = "";
			}

		}catch(UnusableException e) {
			//アプリ利用不可
			retCd = RET_WARN1;
			//サーバ側の処理としては正常なのでinfoでログ出力する
			logger.info(e.getMessage());
		}catch(NotExistException e) {
			//該当なし
			retCd = RET_WARN2;
			//サーバ側の処理としては正常なのでinfoでログ出力する
			logger.info(e.getMessage());
		}catch(Exception e) {
			//その他エラー
			retCd = RET_ERR;
			//サーバ側エラーとして返すためwarnでログ出力して処理続行
			logger.warn(this.getParameterLog(), e);
		}

		HashMap<String, Object> map = new HashMap<String, Object>();
		map.put("retCd", retCd);
		if(officeImgUrl != null)map.put("officeImgUrl", officeImgUrl);
		if(officeName != null)map.put("officeName", officeName);
		if(officeKana != null)map.put("officeKana", officeKana);
		if(officeTel != null)map.put("officeTel", officeTel);
		if(liveMembersFlag != null)map.put("liveMembersFlag", liveMembersFlag);

		// 処理結果出力。
		this.responseWrite(JSON.encode(map));

		// レスポンス出力が完了したことを通知する。
		this.responseComplete();
	}

}
