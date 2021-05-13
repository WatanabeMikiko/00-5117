/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma028;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.List;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.TentativeReservationDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * 予約管理-会員選択ダイアログ
 * @author shirokawa
 */
public class Hmma02802Page extends Hmma028Page {
/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

	/**
	 * 検索条件項目
	 */
	@PageScope
	public String schKyaName;

	/**
	 * 性別リスト
	 */
	@PageScope
	public List<FormListDto> schKyaSexItems;
	/**
	 * 性別
	 */
	@PageScope
	public String schKyaSex;

	/**
	 * 会員番号（検索キー）
	 */
	@PageScope
	public String schKyaKaiinNo;

	/**
	 * 電話番号
	 */
	@PageScope
	public String schKyaTel;

	/**
	 * 検索条件項目（担当者リスト）
	 */
	@PageScope
	public List<FormListDto> schKyaTantouCdItems;
	/**
	 * 検索条件項目（担当営業コード）
	 */
	@PageScope
	public String schKyaTantouCd;

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 顧客一覧のIndex
	 */
	@PageScope
	public Integer kokyakuIndex;

	/**
	 * 顧客一覧
	 */
	@PageScope
	public List<KokyakuDto> kokyakuItems;

	/**
	 * 会員番号
	 */
	@PageScope
	public String kyaKaiinNo;

	/**
	 * 公開会員番号
	 */
	@PageScope
	public String kyaPublicKaiinNo;

	/**
	 * 顧客名
	 */
	@PageScope
	public String kyaName;

	/**
	 * 性別
	 */
	@PageScope
	public String kyaSex;

	/**
	 * 開始時間
	 */
	@PageScope
	@TimestampConverter(pattern="H:mm")
	public Timestamp reservationStartTime;

	/**
	 * メールテキスト
	 */
	@PageScope
	public String mailText;

	/**
	 * キャンセルフラグ
	 */
	@PageScope
	public Boolean cancelFlag;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 他社レセコン連携の有無
	 */
	@PageScope
	public boolean outsideRezeptLinkFlg;
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ID
	 */
	@PageScope
	private static final String PAGE_ID = "hmma_hmma028_hmma02802";

	/**
	 * 画面ロジック
	 */
	public transient Hmma02802Logic hmma02802Logic;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> initialize() throws IOException, Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

//		// 画面権限のチェック
//		if (false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto,PAGE_ID, PAGE_ID)) {
////			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
//		}

		if (this.haUserId != null && !"".equals(this.haUserId)) {
			//文字化けすることがあるので再取得する。
			HansokuUserDto huDto = hansokuUserDao.selectById(this.hansokuUserDto.getCompanyCd(), this.haUserId);
			//過去のスタッフのとき、ユーザが取得できないので再設定しない。
			if (huDto != null) {
				this.haUserName = huDto.getHaUserName();
			}
		}

		//性別リストの設定
		this.schKyaSexItems = this.hmCommonLogic.getFormList(null, HmConst.HCD_SEX_CD);

		//担当者リストの取得
		this.schKyaTantouCdItems = this.hmma02802Logic.getTantouLis(this.hansokuUserDto.getCompanyCd(),this.officeCd);

		// 仮予約の時、顧客名称で絞り込み
		if(this.tentativeFlg) {
			TentativeReservationDto reservationDto = this.hmma02802Logic.selectTentativeReservation(this.reservationCd);
			//予約取得できなかった場合
			if(reservationDto == null){
				//ダイアログウィンドウを閉じる
				this.windowCloseFlg = true;
				return null;
			}
			this.schKyaName = GrStr.nullChanged(reservationDto.getKokyakuFurigana(),"").trim();
			this.cancelFlag = reservationDto.getCancelFlag();
			// メール
			if(reservationDto.getCancelFlag()) {
				this.mailText = reservationDto.getCancelMailText();
			} else {
				this.mailText = reservationDto.getMailText();
			}
		}

		//顧客リストの取得
		this.kokyakuItems = this.hmma02802Logic.selectKokyaku(this.hansokuUserDto.getCompanyCd(), this.schKyaName, this.schKyaSex, this.schKyaKaiinNo, this.schKyaTel, this.schKyaTantouCd);

        //他社レセコン連携の有無
        if (!GrStr.isBlank(this.getOutsideRezeptCd())) {
        	this.outsideRezeptLinkFlg = true;
        }

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
//		this.setInfoForLayout();

		//表示用の開始時間設定
		this.reservationStartTime = GrDate.strToTimestamp(this.selectTime, "HH:mm");

		return null;
	}

	/**
	 * 検索ボタン
	 * @return
	 */
	public Class<?> doKyaSearch(){
		//顧客リストの取得
		this.kokyakuItems = this.hmma02802Logic.selectKokyaku(this.hansokuUserDto.getCompanyCd(), this.schKyaName, this.schKyaSex, this.schKyaKaiinNo, this.schKyaTel, this.schKyaTantouCd);
		return null;
	}

	/**
	 * 会員選択
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,properties="reservationDialogKbn,officeCd,termId,haUserId,haUserName,openDate,selectTime,kokyakuCd,tentativeFlg,reservationCd,reservationFrameKbn,viewKbn,staffViewStartDate")
	public Class<?> doKyaSelect(){
		//選択された会員を設定
		KokyakuDto kya = this.kokyakuItems.get(this.kokyakuIndex);
		//選択された会員の顧客コードを設定
		this.kokyakuCd = kya.getKokyakuCd();
		if(this.tentativeFlg) {
			// 仮予約
			return Hmma02817Page.class;
		} else {
			return Hmma02804Page.class;
		}
	}

	/**
	 * 会員選択ダイアログへ
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,properties="reservationDialogKbn,officeCd,termId,haUserId,haUserName,openDate,selectTime,tentativeFlg,reservationCd,reservationFrameKbn,viewKbn,staffViewStartDate")
	public Class<?> doHmma02802(){
		return Hmma02802Page.class;
	}

	/**
	 * 新規会員ダイアログへ
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,properties="reservationDialogKbn,officeCd,termId,haUserId,haUserName,openDate,selectTime,tentativeFlg,reservationCd,reservationFrameKbn,viewKbn,staffViewStartDate")
	public Class<?> doHmma02803(){
		if(this.tentativeFlg) {
			return Hmma02818Page.class;
		} else {
			return Hmma02803Page.class;
		}
	}

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/

//	/**
//	 * HMMA用のレイアウトHTML指定
//	 * @return
//	 */
//	public String getLayout(){
//
//		return HmConst.HMMA_LAYOUT_HTML;
//	}

	/**
	 * 電話番号
	 * @return
	 */
	public String getkyaTel(){
		if(!GrStr.isBlank(this.kokyakuItems.get(this.kokyakuIndex).getKyaMTel1())){
			return this.kokyakuItems.get(this.kokyakuIndex).getKyaMTel1();
		}else{
			return this.kokyakuItems.get(this.kokyakuIndex).getKyaTel1();
		}
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

	/**
	 * 会員の偶数行に色をつける
	 * @return
	 */
	public String getdoKyaSelectLinkStyleClass() {
		String ret = "btnTr ";
		if(( this.kokyakuIndex + 1) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;
		return ret;
	}

	/**
	 * 会員のオンクリックイベント
	 * @return
	 */
	public String getdoKyaSelectLinkOnclick() {
		//会員番号が設定されている場合のみ予約編集へ遷移できる
		if(!GrStr.isBlank(this.kokyakuItems.get(this.kokyakuIndex).getKyaKaiinNo())){
			return "linkSubmit('hmma02802Form:kokyakuItems:" + this.kokyakuIndex + ":doKyaSelect');";
		}else{
			return "window.alert('会員番号が登録されていません。顧客管理から登録してください。');";
		}
	}

	/**
	 * 顧客によってアイコンを変えるダイナミックプロパティ
	 * @return　srcのアイコンパス
	 */
	public String getKyaSexImgSrc() {
		if( HmConst.SEX_MAN.equals(this.kyaSex) ) return "../../../img/hmma/icon/personal.png";
		if( HmConst.SEX_WOMAN.equals(this.kyaSex) ) return "../../../img/hmma/icon/woman.png";
		return "../../../img/hmma/icon/othersex.png";
	}

	/**
	 * 予約削除
	 * @return
	 */
	public Class<?> doDelete(){
		// 予約削除
		this.hmma02802Logic.deleteTentativeReservation(this.reservationCd, this.getHansokuUserDto());
		//ダイアログウィンドウを閉じる
		this.windowCloseFlg = true;
		return null;
	}
}
