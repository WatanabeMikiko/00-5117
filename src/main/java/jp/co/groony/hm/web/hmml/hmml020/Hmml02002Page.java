package jp.co.groony.hm.web.hmml.hmml020;

import java.sql.Timestamp;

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
public class Hmml02002Page extends HmmlPage {

/*----------------------------------------------*/
/* 画面入力パラメータ							*/
/*----------------------------------------------*/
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
	public transient Hmml02002Logic hmml02002Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期化メソッド
	 * @return Class
	 */
	public Class<?> initialize() {

		KokyakuLoginDto kyaDto = this.getKokyakuLoginDto();

		if(kyaDto == null || kyaDto.getCompanyCd() == null || kyaDto.getKokyakuCd() == null){
			kyaDto = this.hmml02002Logic.getKokyakuByKokyakuCd(this.kokyakuCd);
		}

		if(kyaDto == null){
			return Hmml02000Page.class;
		}

		this.sKokyakuCd = kyaDto.getKokyakuCd();
		this.session.setAttribute(SESSION_KOKYAKU_CD_NAME, this.sKokyakuCd);

		this.sCompanyCd = kyaDto.getCompanyCd();
		this.session.setAttribute(SESSION_COMPANY_CD_NAME, this.sCompanyCd);

		this.sOfficeCd = null;
		this.session.removeAttribute(SESSION_OFFICE_CD_NAME);

		//マルチログイン対応後はプッシュ通知の仕様が変わるため遷移させない
		if(!this.isLmappMultiLogin()) {
			if(!GrStr.isBlank(this.openParam)){
				//プッシュ通知からの画面を開く
				Class<? extends HmmlPage> nextPage = this.checkOpenParam(kyaDto.getKyaKaiinNo());
				if(nextPage != null){
					return nextPage;
				}
			}
		}

		//店舗選択
		return Hmml02003Page.class;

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
			if(this.logoutStatus){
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
				if(this.hmml02002Logic.checkPushReservation(companyCd, officeCd, termId, reservationCd, kyaKaiinNo)){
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
				if(this.hmml02002Logic.checkPushOshirase(companyCd, reservationOshiraseId, this.sKokyakuCd)){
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
				if(this.hmml02002Logic.checkPushStepOshirase(companyCd, stmgNo, stmgSendDatetime,this.sKokyakuCd)){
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
				if(this.hmml02002Logic.checkPushBaner(companyCd, officeCd, this.sKokyakuCd)){
					this.sOfficeCd = officeCd;
					this.session.setAttribute(SESSION_OFFICE_CD_NAME, this.sOfficeCd);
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
