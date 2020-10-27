package jp.co.groony.hm.web.hmml.hmml020;

import java.sql.Timestamp;

import org.apache.log4j.Logger;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.RedirectScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.dto.KokyakuLoginDto;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.hm.web.hmml.hmml025.Hmml02500Page;
import jp.co.groony.util.GrStr;

/**
 * LiveMembersアプリ スタートページ
 * @author shirokawa
 */
public class Hmml02012Page extends HmmlPage {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/

	/**
	 * 会社コード
	 */
	@PageScope
	public Integer companyCd;

	/**
	 * 店舗コード
	 */
	@PageScope
	public Integer officeCd;

	/**
	 * 顧客コード
	 */
	@PageScope
	public Integer kokyakuCd;

	/**
	 * プッシュ通知から開くパラメータ
	 */
	@PageScope
	public String openParam;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 選択お知らせID
	 */
	@SubapplicationScope
	public Integer reservationOshiraseId;

	/**
	 * ステップメール番号
	 */
	@SubapplicationScope
	public Integer stmgNo;
	/**
	 * 配信日時
	 */
	@SubapplicationScope
	public Timestamp stmgSendDatetime;

	/**
	 * 直接開く予約の店舗コード
	 */
	@RedirectScope
	public Integer openOfficeCd;
	/**
	 * 直接開く予約の端末ID
	 */
	@RedirectScope
	public String openTermId;
	/**
	 * 直接開く予約の予約コード
	 */
	@RedirectScope
	public Long openReservationCd;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmml02012Logic hmml02012Logic;

	/**
	 * logger
	 */
	private static Logger clog = Logger.getLogger(Hmml02012Page.class);

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期化メソッド
	 * @return Class
	 */
	public Class<?> initialize() {

		//マルチログイン未対応時はエラーにする
		if(!this.isLmappMultiLogin()) {
			clog.info("マルチログイン未対応");
			return Hmml02000Page.class;
		}

		//ログインされていること
		if(this.logoutStatus == null || this.logoutStatus) {
			clog.info("未ログイン logoutStatus:" + this.logoutStatus + " companyCd:" + this.companyCd + " officeCd:" + this.officeCd + " kokyakuCd:" + this.kokyakuCd);
			return Hmml02000Page.class;
		}

		//会社コード、店舗コード、顧客コードが送られてきていない場合はエラーにする
		if(this.companyCd == null || this.officeCd == null || this.kokyakuCd == null) {
			clog.info("必須パラメータなし companyCd:" + this.companyCd + " officeCd:" + this.officeCd + " kokyakuCd:" + this.kokyakuCd);
			return Hmml02000Page.class;
		}

		//ログイン中の情報と会社コード、店舗コード、顧客コードが一致しない場合はエラーにする
		KokyakuLoginDto kyaDto = this.getKokyakuLoginDto();
		if(kyaDto == null) {
			clog.info("ログイン中の情報なし companyCd:" + this.companyCd + " officeCd:" + this.officeCd + " kokyakuCd:" + this.kokyakuCd);
			return Hmml02000Page.class;
		}else if(!this.companyCd.equals(kyaDto.getCompanyCd()) || !this.officeCd.equals(kyaDto.getOfficeCd()) || !this.kokyakuCd.equals(kyaDto.getKokyakuCd())) {
			clog.info("ログイン中の情報と不一致 companyCd:" + this.companyCd + " officeCd:" + this.officeCd + " kokyakuCd:" + this.kokyakuCd
					+ " kyaDto.companyCd:" + kyaDto.getCompanyCd() + " kyaDto.officeCd:" + kyaDto.getOfficeCd() + " kyaDto.kokyakuCd:" + kyaDto.getKokyakuCd());
			return Hmml02000Page.class;
		}

		if(!GrStr.isBlank(this.openParam)){
			//プッシュ通知からの画面を開く
			Class<? extends HmmlPage> nextPage = this.checkOpenParam(kyaDto.getKyaKaiinNo());
			if(nextPage != null){
				return nextPage;
			}
		}

		//店舗トップ
		return Hmml02004Page.class;

	}

	/**
	 * 描画前メソッド
	 * @return Class
	 */
	public Class<? extends HmmlPage> prerender() {

		return null;
	}

	/**
	 * プッシュ通知から開くパラメータをチェックして遷移に必要なデータを設定し遷移先クラスを返す
	 * @param kyaKaiinNo
	 * @return
	 */
	private Class<? extends HmmlPage> checkOpenParam(String kyaKaiinNo){

		if(GrStr.isBlank(this.openParam)){
			return null;
		}
		String[] opemParamArray = this.openParam.split("-");
		if(opemParamArray.length < 1){
			return null;
		}
		if("reservation".equals(opemParamArray[0])){
			if(opemParamArray.length != 5){
				return null;
			}
			try{
				Integer companyCd = Integer.parseInt(opemParamArray[1]);
				Integer officeCd = Integer.parseInt(opemParamArray[2]);
				String termId = opemParamArray[3];
				Long reservationCd = Long.parseLong(opemParamArray[4]);
				if(!this.sCompanyCd.equals(companyCd)){
					return null;
				}
				if(!this.sOfficeCd.equals(officeCd)){
					return null;
				}
				if(this.hmml02012Logic.checkPushReservation(companyCd, officeCd, termId, reservationCd, kyaKaiinNo)){
					this.openOfficeCd = officeCd;
					this.openTermId = termId;
					this.openReservationCd = reservationCd;
					return Hmml02500Page.class;
				}
				return null;
			}catch(Exception e){
				return null;
			}
		}else if("oshirase".equals(opemParamArray[0])){
			if(opemParamArray.length != 3){
				return null;
			}
			try{
				Integer companyCd = Integer.parseInt(opemParamArray[1]);
				Integer reservationOshiraseId = Integer.parseInt(opemParamArray[2]);
				if(!this.sCompanyCd.equals(companyCd)){
					return null;
				}
				if(this.hmml02012Logic.checkPushOshirase(companyCd, reservationOshiraseId, this.sKokyakuCd)){
					this.reservationOshiraseId = reservationOshiraseId;
					return Hmml02007Page.class;
				}
				return null;
			}catch(Exception e){
				return null;
			}
		}else if("steposhirase".equals(opemParamArray[0])){
			if(opemParamArray.length != 4){
				return null;
			}
			try{
				Integer companyCd = Integer.parseInt(opemParamArray[1]);
				Integer stmgNo = Integer.parseInt(opemParamArray[2]);
				Timestamp stmgSendDatetime = new Timestamp(Long.parseLong(opemParamArray[3]));
				if(!this.sCompanyCd.equals(companyCd)){
					return null;
				}
				if(this.hmml02012Logic.checkPushStepOshirase(companyCd, stmgNo, stmgSendDatetime,this.sKokyakuCd)){
					this.stmgNo = stmgNo;
					this.stmgSendDatetime = stmgSendDatetime;
					return Hmml02007Page.class;
				}
				return null;
			}catch(Exception e){
				return null;
			}
		}else if("baner".equals(opemParamArray[0])){
			if(opemParamArray.length != 3){
				return null;
			}
			try{
				Integer companyCd = Integer.parseInt(opemParamArray[1]);
				Integer officeCd = Integer.parseInt(opemParamArray[2]);
				if(!this.sCompanyCd.equals(companyCd)){
					return null;
				}
				if(!this.sOfficeCd.equals(officeCd)){
					return null;
				}
				if(this.hmml02012Logic.checkPushBaner(companyCd, officeCd, this.sKokyakuCd)){
					return Hmml02004Page.class;
				}
				return null;
			}catch(Exception e){
				return null;
			}
		}

		return null;
	}

}
