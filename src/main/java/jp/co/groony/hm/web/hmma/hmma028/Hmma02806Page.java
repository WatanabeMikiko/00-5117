package jp.co.groony.hm.web.hmma.hmma028;

import java.sql.Timestamp;
import java.util.List;

import javax.faces.context.FacesContext;
import javax.faces.internal.FacesMessageUtil;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KarteDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.ReservationDetailsDto;
import jp.co.groony.hm.dto.ReservationDto;
import jp.co.groony.hm.dto.SalesDto;

/**
 * 予約メモ編集、施術メモ編集
 * @author shirokawa
 */
public class Hmma02806Page extends Hmma028Page {

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/
	/**
	 * 会員番号
	 */
	@SubapplicationScope
	public String kaiinNo;

	/**
	 * 顧客名
	 */
	@SubapplicationScope
	public String kyaName;

	/**
	 * 性別（表示用）
	 */
	@SubapplicationScope
	public String kyaSexDisp;

	/**
	 * 電話番号
	 */
	@SubapplicationScope
	public String kyaTel;

	/**
	 * 性別
	 */
	@SubapplicationScope
	public String kyaSex;

	/**
	 * 担当スタッフ 性別
	 */
	@SubapplicationScope
	public String haUserSex;

	/**
	 * 指名フラグ
	 */
	@SubapplicationScope
	public boolean nominateFlg;

	/**
	 * 予約詳細リスト（商品工程担当者が入ってる）
	 */
	@SubapplicationScope
	public List<ReservationDetailsDto> goodsTantouReservationDetailsDtoItems;

	/**
	 * メモ
	 */
	@PageScope
	public String memo;

	/**
	 * 予約（カルテ情報の親になる予約）
	 */
	@PageScope
	public ReservationDto reservationDto;

	/**
	 * カルテ情報（予約メモの参照、更新用）
	 */
	@PageScope
	public KarteDto karteDto;

	/**
	 * 売上（施術メモの参照、更新用）
	 */
	@PageScope
	public SalesDto salesDto;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/
	/**
	 * メモ編集画面のモード区分
	 */
	@SubapplicationScope
	public String hmma02806ModeKbn;

	/**
	 * 編集するメモの予約又は売上のオフィスコード
	 */
	@SubapplicationScope
	public Integer hmma02806OfficeCd;
	/**
	 * 編集するメモの予約又は売上の端末ID
	 */
	@SubapplicationScope
	public String hmma02806TermId;
	/**
	 * 編集するメモの予約の予約コード
	 */
	@SubapplicationScope
	public Long hmma02806ReservationCd;
	/**
	 * 編集するメモの売上の売上番号
	 */
	@SubapplicationScope
	public Integer hmma02806SalesNo;
	/**
	 * 編集するメモの顧客の顧客コード
	 */
	@SubapplicationScope
	public Integer hmma02806KokyakuCd;

	/**
	 * 戻り先
	 */
	@SubapplicationScope
	public Class<?> hmma02806BackPage;

	/**
	 * カルテ編集の権限フラグ
	 */
	@PageScope
	public boolean doKarteEditFlg;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/
	/**
	 * 商品ID
	 */
	@SubapplicationScope
	public List<String> goodsIdItems;

	@SubapplicationScope
	public Integer goodsIdItemsCnt;

	/**
	 * 商品グループ
	 */
	@SubapplicationScope
	public List<String> groupIdItems;

	/**
	 * 商品名
	 */
	@SubapplicationScope
	public List<String> goodsNameItems;

	/**
	 * 会計済みフラグ
	 */
	@SubapplicationScope
	public boolean completedFlag;

	/**
	 * 予約年月日
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp reservationDate;

	/**
	 * 開始時間
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp reservationStartTime;

	/**
	 * 終了時間
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="HH:mm")
	public Timestamp reservationEndTime;

	/**
	 * 担当者リスト
	 */
	@SubapplicationScope
	public List<HansokuUserExpReservationDto> tantouIdItems;

	/**
	 * チケットID
	 */
	@SubapplicationScope
	public String schTicketsNoRemarks;

	/**
	 * カルテメモ(新しい予約)
	 */
	@SubapplicationScope
	public String newRsvKarteMemo;
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 画面ロジック
	 */
	public transient Hmma02806Logic hmma02806Logic;

	/**
	 * モード区分 予約メモ（電子カルテのメモ）
	 */
	public static final String MODE_KBN_RESERVATION_KARTE_MEMO = "1";

	/**
	 * モード区分 施術メモ（売上のメモ）
	 */
	public static final String MODE_KBN_SALES_SAL_MEMO = "2";

	/**
	 * モード区分 カルテ（顧客のメモ）
	 */
	public static final String MODE_KBN_KOKYAKU_KYA_KARTE = "3";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * @return
	 */
	public Class<?> initialize() {

		//戻り先が設定されていない場合、予約管理トップを指定する
		if(this.hmma02806BackPage == null)this.hmma02806BackPage = Hmma02800Page.class;

		if(MODE_KBN_RESERVATION_KARTE_MEMO.equals(this.hmma02806ModeKbn)){
			//Ｍリハ予約メモカスタマイズがONなら新規予約でも予約メモ編集を利用可能
			if(this.hmCommonLogic.isMrihaRsvMemoCustomize(this.getHansokuUserDto().getCompanyCd())) {
				//必須項目ある場合はデータを取得
				if(this.hmma02806OfficeCd != null && this.hmma02806TermId != null && this.hmma02806ReservationCd != null){
					//親の予約を取得
					this.reservationDto = this.hmma02806Logic.selectReservation(this.getHansokuUserDto().getCompanyCd(), this.hmma02806OfficeCd, this.hmma02806TermId, this.hmma02806ReservationCd);
					//カルテ情報取得
					this.karteDto = this.hmma02806Logic.getKarte(this.getHansokuUserDto().getCompanyCd(), this.reservationDto.getOfficeCd(), this.reservationDto.getTermId(), this.reservationDto.getReservationCd());
				}
				//メモ設定
	 			if(this.newRsvKarteMemo != null) {
	 				this.memo = this.newRsvKarteMemo;
	 			}else if (this.karteDto != null){
	 				this.memo = this.karteDto.getMemoText();
	 			}
			}else{
				//予約メモ（電子カルテのメモ）
				if(this.hmma02806OfficeCd == null
					|| this.hmma02806TermId == null
					|| this.hmma02806ReservationCd == null){
					//必須項目無いとき時戻る
					return this.hmma02806BackPage;
				}
				//親の予約を取得
				this.reservationDto = this.hmma02806Logic.selectReservation(this.getHansokuUserDto().getCompanyCd(), this.hmma02806OfficeCd, this.hmma02806TermId, this.hmma02806ReservationCd);
				//予約無いとき戻る
				if(this.reservationDto == null)return this.hmma02806BackPage;
				//カルテ情報取得
				this.karteDto = this.hmma02806Logic.getKarte(this.getHansokuUserDto().getCompanyCd(), this.reservationDto.getOfficeCd(), this.reservationDto.getTermId(), this.reservationDto.getReservationCd());
				//メモ設定
				if(this.karteDto != null)this.memo = this.karteDto.getMemoText();
			}
		}else if(MODE_KBN_SALES_SAL_MEMO.equals(this.hmma02806ModeKbn)){
			//施術メモ（売上のメモ）
			if(this.hmma02806OfficeCd == null
				|| this.hmma02806TermId == null
				|| this.hmma02806SalesNo == null){
				//必須項目無いとき時戻る
				return this.hmma02806BackPage;
			}
			//売上取得
			this.salesDto = this.hmma02806Logic.getSales(this.getHansokuUserDto().getCompanyCd(), this.hmma02806OfficeCd, this.hmma02806TermId, this.hmma02806SalesNo);
			//売上無いとき戻る
			if(this.salesDto == null)return this.hmma02806BackPage;
			//メモ設定
			this.memo = this.salesDto.getSalMemo();
		}else if(MODE_KBN_KOKYAKU_KYA_KARTE.equals(this.hmma02806ModeKbn)){
			//カルテ（顧客のメモ）
			if(this.hmma02806KokyakuCd == null){
				//必須項目無いとき時戻る
				return this.hmma02806BackPage;
			}
			//カルテ編集権限があるか
			this.doKarteEditFlg = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_POS, HmConst.FUNC_CD_KARTE_EDIT);
			//顧客取得
			KokyakuDto kokyakuDto = this.hmma02806Logic.selectKokyaku(this.getHansokuUserDto().getCompanyCd(), this.kokyakuCd);
			//顧客取得できなかった場合（基本的にありえないはず）
			if(kokyakuDto == null){
				//戻る
				return this.hmma02806BackPage;
			}
			//カルテ設定
			this.memo = kokyakuDto.getKyaKarte();
		}else{
			//画面モード区分不正時戻る
			return this.hmma02806BackPage;
		}

		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() {

		return null;
	}

	/**
	 * 保存
	 *
	 * @return
	 */
	public Class<?> doUpdate() {
		if(MODE_KBN_KOKYAKU_KYA_KARTE.equals(this.hmma02806ModeKbn)){
			//カルテ編集権限があるか
			this.doKarteEditFlg = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_POS, HmConst.FUNC_CD_KARTE_EDIT);
		}
		if(this.memo != null){
			if(MODE_KBN_RESERVATION_KARTE_MEMO.equals(this.hmma02806ModeKbn)){
				//Androidで入力するため改行コードを\nに統一させる
				this.memo = this.memo.replace("\r\n", "\n").replace("\r", "\n");
				if(this.memo.length() > 1000){
					Object[] args = {this.memo.length(), "予約メモ", 1000};
					FacesMessageUtil.addWarnComponentMessage(FacesContext.getCurrentInstance(), "hmma02806Form:memo", "Wapp0023", args);
					return null;
				}
			}else if(MODE_KBN_SALES_SAL_MEMO.equals(this.hmma02806ModeKbn)){
				//Androidで入力するため改行コードを\nに統一させる
				this.memo = this.memo.replace("\r\n", "\n").replace("\r", "\n");
				if(this.memo.length() > 1000){
					Object[] args = {this.memo.length(), "施術メモ", 1000};
					FacesMessageUtil.addWarnComponentMessage(FacesContext.getCurrentInstance(), "hmma02806Form:memo", "Wapp0023", args);
					return null;
				}
			}else if(MODE_KBN_KOKYAKU_KYA_KARTE.equals(this.hmma02806ModeKbn)){
				if(this.doKarteEditFlg){
					//Androidで入力するため改行コードを\nに統一させる
					this.memo = this.memo.replace("\r\n", "\n").replace("\r", "\n");
					if(this.memo.length() > 3000){
						Object[] args = {this.memo.length(), "カルテ", 3000};
						FacesMessageUtil.addWarnComponentMessage(FacesContext.getCurrentInstance(), "hmma02806Form:memo", "Wapp0023", args);
						return null;
					}
				}
			}
		}
		if(MODE_KBN_RESERVATION_KARTE_MEMO.equals(this.hmma02806ModeKbn)){
			//Mリハ予約メモ拡張カスタマイズがonのときnewRsvKarteMemoへmemoの値を渡す
			if(this.hmCommonLogic.isMrihaRsvMemoCustomize(this.getHansokuUserDto().getCompanyCd()) && (this.hmma02806OfficeCd == null || this.hmma02806TermId == null || this.hmma02806ReservationCd == null)) {
				if(this.memo != null)	this.newRsvKarteMemo = this.memo;
			}else{
				this.hmma02806Logic.saveKarteMemo(this.reservationDto, this.karteDto, this.memo, this.getHansokuUserDto().getHaUserId());
			}
		}else if(MODE_KBN_SALES_SAL_MEMO.equals(this.hmma02806ModeKbn)){
			this.hmma02806Logic.saveSalesMemo(this.salesDto, this.memo, this.getHansokuUserDto().getHaUserId());
		}else if(MODE_KBN_KOKYAKU_KYA_KARTE.equals(this.hmma02806ModeKbn)){
			if(this.doKarteEditFlg){
				this.hmma02806Logic.updateKyaKarte(this.getHansokuUserDto().getCompanyCd(),this.hmma02806KokyakuCd,this.memo,this.getHansokuUserDto());
			}
		}
		return this.hmma02806BackPage;
	}

	/**
	 * 戻る
	 *
	 * @return
	 */
	public Class<?> doBack() {

		return this.hmma02806BackPage;
	}

/*----------------------------------------------*/
/* プロパティ									*/
/*----------------------------------------------*/

	/**
	 * モード区分 予約メモ（電子カルテのメモ）
	 * @return
	 */
	public boolean isReservationKarteMemo(){
		return MODE_KBN_RESERVATION_KARTE_MEMO.equals(this.hmma02806ModeKbn);
	}

	/**
	 * モード区分 施術メモ（売上のメモ）
	 * @return
	 */
	public boolean isSalesSalMemo(){
		return MODE_KBN_SALES_SAL_MEMO.equals(this.hmma02806ModeKbn);
	}

	/**
	 * モード区分 施術メモ（売上のメモ）
	 * @return
	 */
	public boolean isKokyakuKyaKarte(){
		return MODE_KBN_KOKYAKU_KYA_KARTE.equals(this.hmma02806ModeKbn);
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

	/**
	 * テキストエリアのタイトル
	 * @return
	 */
	public String getMemoTitle(){
		if(MODE_KBN_RESERVATION_KARTE_MEMO.equals(this.hmma02806ModeKbn)){
			return "予約メモ";
		}else if(MODE_KBN_SALES_SAL_MEMO.equals(this.hmma02806ModeKbn)){
			return "施術メモ";
		}else if(MODE_KBN_KOKYAKU_KYA_KARTE.equals(this.hmma02806ModeKbn)){
			return "カルテ";
		}else{
			return "メモ";
		}
	}

	/**
	 * リードオンリーの可否（権限が無いときリードオンリーにする）
	 * @return
	 */
	public boolean getMemoReadonly(){
		if(MODE_KBN_RESERVATION_KARTE_MEMO.equals(this.hmma02806ModeKbn)){
			return false;
		}else if(MODE_KBN_SALES_SAL_MEMO.equals(this.hmma02806ModeKbn)){
			return false;
		}else if(MODE_KBN_KOKYAKU_KYA_KARTE.equals(this.hmma02806ModeKbn)){
			return !this.doKarteEditFlg;
		}else{
			return false;
		}
	}

}
