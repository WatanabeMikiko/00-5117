package jp.co.groony.hm.web.hmml.hmml030;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.zip.ZipException;

import org.seasar.framework.aop.annotation.RemoveSession;
import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.RedirectScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.hm.web.hmml.LoginKokyakuMemberRankDto;
import jp.co.groony.hm.web.hmml.hmml010.Hmml01071Page;
import jp.co.groony.hm.web.hmml.hmml020.Hmml02004Page;
import jp.co.groony.util.GrStr;

/**
*  LMアプリ用会員ページ － 会員情報画面
*
*
*/
public class Hmml03071Page extends Hmml01071Page{

	/**
	 * 店舗DTO
	 */
	@PageScope
	public OfficeDto officeDto;

	/**
	 * LiveMembersID
	 */
	@PageScope
	public String liveMembersId;

	/**
	 * 店舗ID
	 */
	@PageScope
	public String tenpoId;

	/**
	 * 公開会員番号
	 */
	@PageScope
	public String kyaPublicKaiinNo;

	/**
	 * パスワード変更フラグ
	 */
	@RedirectScope
	public boolean passChangeFlg;

	/**
	 * 比較用
	 */
	@PageScope
	public String hikakukyaMailAddress;

	@PageScope
	public String hikakukyaPass;

	@PageScope
	public String hikakukyaNameSei;

	@PageScope
	public String hikakukyaNameMei;

	@PageScope
	public String hikakukyaFurigana;

	@PageScope
	public String hikakukyaSex;

	@PageScope
	public String hikakukyaNendai;

	@PageScope
	public Integer hikakukyaBirthdayYear;

	@PageScope
	public Integer hikakukyaBirthdayMonth;

	@PageScope
	public Integer hikakukyaBirthdayDay;

	@PageScope
	public String hikakukyaTel1;

	@PageScope
	public String hikakukyaMTel1;

	@PageScope
	public String hikakukyaPostNo1;

	@PageScope
	public String hikakukyaAddCd;

	@PageScope
	public String hikakukyaAddress1;

	@PageScope
	public String hikakukyaAddress2;

	@PageScope
	public String hikakukyaAddress3;

	@PageScope
	public boolean hikakumgFlg;
	@PageScope
	public boolean hikakuafmailFlg;
	@PageScope
	public boolean hikakunlmailFlg;

	@PageScope
	public boolean hikakuenqFlg;

	@PageScope
	public Integer hikakukyaReservationMailDays;

	/**
	 * 会員ランク機能フラグ
	 */
	@PageScope
	public boolean customizeMemberRankFlg;

	/**
	 * 会員ランク 有効期間終了間近フラグ
	 */
	@PageScope
	public boolean memberRankLimitNoticeFlg;
	/**
	 * 会員ランク名
	 */
	@PageScope
	public String memberRankName;
	/**
	 * 会員ランク 期限切れまでの日数
	 */
	@PageScope
	public int memberRankLimitDay;
	/**
	 * 会員ランク 期間開始日
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Timestamp rankLimitStartDate;
	/**
	 * 会員ランク 期間終了日
	 */
	@PageScope
	@TimestampConverter(pattern = "yyyy/MM/dd")
	public Timestamp rankLimitEndDate;

	/**
	 * 有効期間の設定有
	 */
	@PageScope
	public boolean memberRankLimitFlg;


	/**
	 * 画面ロジック
	 */
	public transient Hmml03071Logic hmml03071Logic;

	/**
	 * 初期化メソッド
	 * @return Class
	 */
	@Override
	public Class<? extends HmmlPage> initialize() {

		this.liveMembersId = this.hmml03071Logic.getLiveMembersId(this.kokyakuLoginDto.getKokyakuCd());
		this.tenpoId = this.hmml03071Logic.getTenpoId(this.kokyakuLoginDto.getCompanyCd(), this.kokyakuLoginDto.getOfficeCd(), this.kokyakuLoginDto.getKokyakuCd());

		//公開会員番号
		this.kyaPublicKaiinNo = this.kokyakuLoginDto.getKyaPublicKaiinNo();

		super.initialize();

		this.hikakukyaMailAddress = this.kyaMailAddress;
		this.hikakukyaPass = this.kyaPass;
		this.hikakukyaNameSei = this.kyaNameSei;
		this.hikakukyaNameMei = this.kyaNameMei;
		this.hikakukyaFurigana = this.kyaFurigana;
		this.hikakukyaSex = this.kyaSex;
		this.hikakukyaNendai = this.kyaNendai;
		this.hikakukyaBirthdayYear = this.kyaBirthdayYear;
		this.hikakukyaBirthdayMonth = this.kyaBirthdayMonth;
		this.hikakukyaBirthdayDay = this.kyaBirthdayDay;
		this.hikakukyaTel1 = this.kyaTel1;
		this.hikakukyaMTel1 = this.kyaMTel1;
		this.hikakukyaPostNo1 = this.kyaPostNo1;
		this.hikakukyaAddCd = this.kyaAddCd;
		this.hikakukyaAddress1 = this.kyaAddress1;
		this.hikakukyaAddress2 = this.kyaAddress2;
		this.hikakukyaAddress3 = this.kyaAddress3;
		this.hikakumgFlg = this.mgFlg;
		this.hikakuafmailFlg = this.afmailFlg;
		this.hikakunlmailFlg = this.nlmailFlg;
		this.hikakuenqFlg = this.enqFlg;
		this.hikakukyaReservationMailDays = this.kyaReservationMailDays;

		return null;
	}

	/**
	 * 描画前メソッド
	 * @return Class
	 * @throws IOException
	 */
	@Override
	public Class<? extends HmmlPage> prerender() throws IOException {

		//必要項目の設定等を行う
		this.lmappSetSessionStatus(true, hmml03071Logic);

		if(this.sCompanyCd == null){
			this.sCompanyCd = (Integer)this.session.getAttribute(SESSION_COMPANY_CD_NAME);
		}

		if(this.sOfficeCd == null){
			this.sOfficeCd = (Integer)this.session.getAttribute(SESSION_OFFICE_CD_NAME);
		}

        //会員ランク
        this.customizeMemberRankFlg = this.isCustomizeMemberRank();

		//会員ランク 有効期間間近のメッセージ
		if (this.customizeMemberRankFlg) {

			LoginKokyakuMemberRankDto loginKokyakuMemberRankDto = this.hmml03071Logic.getLoginKokyakuMemberRankDto(this.sCompanyCd, this.kokyakuLoginDto.getKokyakuCd());
			if (loginKokyakuMemberRankDto != null) {
				//会員ランク 有効期間終了間近フラグ
				this.memberRankLimitNoticeFlg = loginKokyakuMemberRankDto.isMemberRankLimitNoticeFlg();
				//会員ランク名
				this.memberRankName = loginKokyakuMemberRankDto.getMemberRankName();
				//会員ランク 期限切れまでの日数
				this.memberRankLimitDay = loginKokyakuMemberRankDto.getMemberRankLimitDay();
				//会員ランク 期間開始日
				this.rankLimitStartDate = loginKokyakuMemberRankDto.getRankLimitStartDate();
				//会員ランク 期間終了日
				this.rankLimitEndDate = loginKokyakuMemberRankDto.getRankLimitEndDate();
				//有効期間の設定有
				this.memberRankLimitFlg = loginKokyakuMemberRankDto.isMemberRankLimitFlg();
			} else {
				this.memberRankLimitNoticeFlg = false;
				this.memberRankName = null;
				this.memberRankLimitDay = 0;
				this.rankLimitStartDate = null;
				this.rankLimitEndDate = null;
				this.memberRankLimitFlg = false;
			}
		}

		super.prerender();

		return null;
	}

	/**
	 * 変更処理
	 * @return Class
	 * @throws SRuntimeException
	 * @throws IOException
	 * @throws ZipException
	 */
	@Override
	public Class<? extends HmmlPage> doUpdate()  throws SRuntimeException, ZipException, IOException {
		this.lmappSessionStatusRecovery();

		/*
		// 生年月日入力チェック
		if (null != this.kyaBirthdayYear && null != this.kyaBirthdayMonth && null != this.kyaBirthdayDay) {
			// 生年月日整合性チェック
			String kyaBirthday = this.kyaBirthdayYear.toString() + "/" + this.kyaBirthdayMonth.toString() + "/" + this.kyaBirthdayDay.toString();
			if(!GrDate.isParseDate(kyaBirthday, HmConst.FORMAT_YYYYMMDD)){
				String[] args = {kyaBirthday};
				FacesMessageUtil.addInfoComponentMessage(FacesContext.getCurrentInstance(), "includeChildBody:hmml03071Form:kyaBirthdayYear", "Eapp5026", args);
				return null;
			}
		} else if (null != this.kyaBirthdayYear || null != this.kyaBirthdayMonth || null != this.kyaBirthdayDay) {
			FacesMessageUtil.addInfoComponentMessage(FacesContext.getCurrentInstance(),"includeChildBody:hmml03071Form:kyaBirthdayYear","Eapp5025");
			return null;
		}

		//電話番号か携帯電話番号のどちらかを必ず入力してください。
		if (GrStr.isBlank(this.kyaTel1) && GrStr.isBlank(this.kyaMTel1)) {
			throw new SRuntimeException("Wapp5018");
		}

		this.hmml03071Logic.updKokyaku(this);

		*/

		super.doUpdate();

		if(kyaPass != hikakukyaPass){
				passChangeFlg=true;
		}

		return Hmml02004Page.class;
	}


	/**
	 * 戻る処理
	 * @return Class
	 */
	@Override
	public Class<? extends HmmlPage> doPrevious() {
		this.lmappSessionStatusRecovery();
		return Hmml02004Page.class;
	}

	/**
	 * ログアウト
	 * @return
	 */
	public Class<? extends HmmlPage> doLogout() {
		this.lmappSessionStatusRecovery();
		//Firebase Cloud Messaging トークン削除
		this.hmml03071Logic.deleteFcmToken(this.sKokyakuCd);
		// ログアウト処理
		this.session.setAttribute( HmConst.LOGOUT_STATUS, true );
		this.logoutStatus = true;
		clearKokyakuLoginDto();
		clearHmmlDataDto();
		return Hmml02004Page.class;
	}
	/**
	 * Sessinの顧客ログイン情報をクリア
	 */
	@RemoveSession(name="HMML_LOGIN_USER_SESSION_KEY")
	public void clearKokyakuLoginDto() {
		this.kokyakuLoginDto = null;
	}
	/**
	 * SessinのHMML共通データをクリア
	 */
	@RemoveSession(name="HMML_COMMON_DATA_SESSION_KEY")
	public void clearHmmlDataDto() {
		this.hmmlDataDto = null;
	}

	@Override
	public String getLayout() {
		return HmConst.HMML_APP_LAYOUT_HTML;
	}

	/**
	 * liveMembersIdの有無
	 *
	 * @return
	 */
	public boolean isExist_liveMembersId() {
		return !GrStr.isBlank(this.liveMembersId);
	}

	/**
	 * tenpoIdの有無
	 *
	 * @return
	 */
	public boolean isExist_tenpoId() {
		return !GrStr.isBlank(this.tenpoId);
	}

}
