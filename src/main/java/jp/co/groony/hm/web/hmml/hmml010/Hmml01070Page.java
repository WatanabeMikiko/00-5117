/**
 * HMML PC用 POSレジ会員（顧客）用サービス
 * 会員情報画面
 */
package jp.co.groony.hm.web.hmml.hmml010;

import java.io.IOException;
import java.sql.Date;
import java.sql.Timestamp;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.teeda.extension.annotation.convert.DateTimeConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.web.hmml.HmmlPage;
import jp.co.groony.hm.web.hmml.LoginKokyakuMemberRankDto;
import jp.co.groony.util.GrStr;

/**
 *  PC用会員ページ － 会員情報画面
 *
 * @author abe
 *
 */
public class Hmml01070Page extends HmmlPage {

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	/**
	 * マイ店舗
	 */
	@PageScope
	public String kyaMyTenpoDisp;

	/**
	 * メールアドレス
	 */
	@PageScope
	public String kyaMailAddress;

	/**
	 * 客のパスワード
	 */
	@PageScope
	public String kyaPass;

	/**
	 * 会員番号
	 */
	@PageScope
	public String kyaKaiinNo;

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
	 * 累計ポイント
	 */
	@PageScope
	public Integer kyaPoint;

	/**
	 * 顧客　姓
	 */
	@PageScope
	public String kyaNameSei;

	/**
	 * 顧客　名
	 */
	@PageScope
	public String kyaNameMei;

	/**
	 * 顧客フリガナ
	 */
	@PageScope
	public String kyaFurigana;

	/**
	 * 顧客名
	 */
	@PageScope
	public String kyaName;

	/**
	 * 性別（表示用）
	 */
	@PageScope
	public String kyaSexDsp;

	/**
	 * 年代（表示用）
	 */
	@PageScope
	public String kyaNendaiDsp;

	/**
	 * 生年月日
	 */
	@PageScope
	@DateTimeConverter(pattern="yyyy/MM/dd")
	public Date kyaBirthday;

	/**
	 * 電話番号1
	 */
	@PageScope
	public String kyaTel1;

	/**
	 * 携帯電話番号（1～3桁）
	 */
	@PageScope
	public String kyaMTel1;

	/**
	 * 郵便番号
	 */
	@PageScope
	public String kyaPostNo1;

	/**
	 * 都道府県名
	 */
	@PageScope
	public String kyaAddDsp;

	/**
	 * 住所1(市町村)
	 */
	@PageScope
	public String kyaAddress1;

	/**
	 * 住所2(区番地建物)
	 */
	@PageScope
	public String kyaAddress2;

	/**
	 * 住所3(予備)
	 */
	@PageScope
	public String kyaAddress3;

	/**
	 * メルマガ/ステップメール購読フラグ
	 */
	@PageScope
	public boolean mgFlg;

	/**
	 * アフターフォローメール購読フラグ
	 */
	@PageScope
	public boolean afmailFlg;

	/**
	 * ニュースレター購読フラグ
	 */
	@PageScope
	public boolean nlmailFlg;

	/**
	 * アンケート対象フラグ
	 */
	@PageScope
	public boolean enqFlg;

	/**
	 * 予約メール事前通知
	 */
	@PageScope
	public String kyaReservationMailDaysDisp;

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

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmml01070Logic hmml01070Logic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * 初期化メソッド
	 * @return Class
	 */
	public Class<? extends HmmlPage> initialize() {

		// スタイル指定
		this.hmmlDataDto.setStyleColor("profile");
		this.hmmlDataDto.setStyleName("white");

		this.hmmlDataDto.setDisplayReservation(false);	// レイアウト予約 非表示

		this.kokyakuLoginDto = this.hmml01070Logic.getKokyakuData(this.kokyakuLoginDto.getKokyakuCd());

		this.kyaKaiinNo = this.kokyakuLoginDto.getKyaKaiinNo();
		this.liveMembersId = this.hmml01070Logic.getLiveMembersId(this.kokyakuLoginDto.getKokyakuCd());
		this.tenpoId = this.hmml01070Logic.getTenpoId(this.sCompanyCd, this.sOfficeCd, this.kokyakuLoginDto.getKokyakuCd());
		this.kyaPublicKaiinNo = this.kokyakuLoginDto.getKyaPublicKaiinNo();
		this.kyaName = this.kokyakuLoginDto.getKyaName();
		this.kyaNameSei= this.kokyakuLoginDto.getKyaNameSei();
		this.kyaNameMei = this.kokyakuLoginDto.getKyaNameMei();
		this.kyaFurigana = this.kokyakuLoginDto.getKyaFurigana();
		this.kyaMailAddress = this.kokyakuLoginDto.getKyaMailAddress();
		this.kyaPostNo1 = this.kokyakuLoginDto.getKyaPostNo1();
		this.kyaAddDsp = GrStr.isBlank(this.kokyakuLoginDto.getKyaAddCd()) ? "" : this.hmml01070Logic.hanyouGetItemName(HmConst.HCD_AREA_CD, this.kokyakuLoginDto.getKyaAddCd());
		this.kyaAddress1 = this.kokyakuLoginDto.getKyaAddress1();
		this.kyaAddress2 = this.kokyakuLoginDto.getKyaAddress2();
		this.kyaAddress3 = this.kokyakuLoginDto.getKyaAddress3();
		this.kyaPass = this.kokyakuLoginDto.getKyaPass();
		this.kyaSexDsp = this.kokyakuLoginDto.getKyaSexDsp();
		this.kyaTel1 = this.kokyakuLoginDto.getKyaTel1();
		this.kyaMTel1 = this.kokyakuLoginDto.getKyaMTel1();
		this.kyaPoint = this.kokyakuLoginDto.getKyaPoint();

		kyaBirthday = this.kokyakuLoginDto.getKyaBirthday();

		this.kyaNendaiDsp = this.hmml01070Logic.getKyaNendaiDsp(this.kokyakuLoginDto.getCompanyCd(), this.kokyakuLoginDto.getKyaNendai());	// 年代
		this.kyaMyTenpoDisp =this.hmml01070Logic.getKyaMyTenpoDsp(this.kokyakuLoginDto.getCompanyCd(), this.kokyakuLoginDto.getKyaMyTenpo());

		this.mgFlg = this.kokyakuLoginDto.isMgFlg();
		this.afmailFlg = this.kokyakuLoginDto.isAfmailFlg();
		this.nlmailFlg = this.kokyakuLoginDto.isNlmailFlg();
		this.enqFlg = this.kokyakuLoginDto.isEnqFlg();
		this.kyaReservationMailDaysDisp = this.hmml01070Logic.getKyaReservationMailDaysDsp(this.kokyakuLoginDto.getKyaReservationMaildays());

		this.pointActiveFlg = this.hmml01070Logic
				.getPointActiveFlg(this.kokyakuLoginDto.getCompanyCd());


        //会員ランク
        this.customizeMemberRankFlg = this.isCustomizeMemberRank();

		//会員ランク 有効期間間近のメッセージ
		if (this.customizeMemberRankFlg) {

			LoginKokyakuMemberRankDto loginKokyakuMemberRankDto = this.hmml01070Logic.getLoginKokyakuMemberRankDto(this.kokyakuLoginDto.getCompanyCd(), this.kokyakuLoginDto.getKokyakuCd());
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


		return null;
	}

	/**
	 * 描画前メソッド
	 * @return Class
	 */
	public Class<? extends HmmlPage> prerender() {

		this.hasMessages = FacesMessageUtil.hasMessages();

		return null;
	}

	/**
	 * 戻る処理
	 * @return Class
	 * @throws IOException
	 */
	public Class<?> doBack() throws IOException {


		//会員ランクなら来店履歴へ遷移
		if (customizeMemberRankFlg) {

			response.sendRedirect("../../hmml/hmml008/hmml00800.html" + this.getUrlParam());
			this.facesContext.responseComplete();

			return null;

		} else {

			return Hmml01000Page.class;
		}


	}

	/**
	 * 編集処理
	 * @return Class
	 */
	public Class<?> doEdit() {
		return Hmml01071Page.class;
	}

	/**
	 * HMML用のレイアウトHTML指定
	 * @return String
	 */
	public String getLayout(){

		return HmConst.HMML_LAYOUT_HTML;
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

	/**
	 * 会員ランク名無し
	 * @return
	 */
	public boolean isNullMemberRankName() {
		return GrStr.isBlank(this.memberRankName);
	}

	/**
	 * 会員ランク 期間終了日無し
	 * @return
	 */
	public boolean isNullRankLimitEndDate() {
		return this.rankLimitEndDate == null;
	}
}
