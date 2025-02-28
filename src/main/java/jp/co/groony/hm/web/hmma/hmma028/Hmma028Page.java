/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma028;

import java.sql.Timestamp;
import java.util.List;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.ReservationAccompanyDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.logic.TenpoGroupLogic;
import jp.co.groony.hm.web.hmma.HmmaPage;
import jp.co.groony.util.GrNumeric;
import jp.co.groony.util.GrStr;

/**
 * 予約管理　スーパークラス
 * @author shirokawa
 *
 */
public abstract class Hmma028Page extends HmmaPage{

	/**
	 * 予約ダイアログ区分
	 */
	@SubapplicationScope
	public String reservationDialogKbn;

	/**
	 * レシート番号
	 */
	@SubapplicationScope
	public String receiptNoDisp;

	/**
	 * 会社コード
	 */
	@SubapplicationScope
	public Integer companyCd;

	/**
	 * オフィスコード
	 */
	@SubapplicationScope
	public Integer officeCd;

	/**
	 * smmfgNo
	 */
	@SubapplicationScope
	public Integer smmfgNo;

	/**
	 * 選択した担当者のID
	 */
	@SubapplicationScope
	public String haUserId;

	/**
	 * 選択した担当者の表示名
	 */
	@SubapplicationScope
	public String haUserName;

	/**
	 * 選択した日付
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp openDate;

	/**
	 * スタッフ別VIEWの表示開始日
	 * カレンダーで選択した日付(Hmma02800 openDateと同じだが、openDateは予約を開くと上書きされる)
	 */
	@SubapplicationScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp staffViewStartDate;

	/**
	 * 選択した時間
	 */
	@SubapplicationScope
	public String selectTime;

	/**
	 * 顧客コード
	 */
	@SubapplicationScope
	public Integer kokyakuCd;

	/**
	 * 選択した予約の端末ID
	 */
	@SubapplicationScope
	public String termId;

	/**
	 * 選択した予約の予約コード
	 */
	@SubapplicationScope
	public Long reservationCd;

	/**
	 * 仮予約フラグ
	 */
	@SubapplicationScope
	public boolean tentativeFlg;

	/**
	 * 予約枠区分
	 * 0:WEB予約
	 * 1:WEB予約以外(POS、予約管理で登録した予約)
	 */
	@SubapplicationScope
	public String reservationFrameKbn;

	/**
	 * タイムチャート上の予約枠
	 * true:WEB予約
	 * false:WEB予約以外(POS、予約管理で登録した予約)
	 *
	 */
	@SubapplicationScope
	public boolean frameWebRegFlg;

	/**
	 * 枠不一致
	 * 登録時の枠とタイムチャートの枠が一致していない、または枠が設定されていない
	 */
	@SubapplicationScope
	public boolean frameMissMatch;

	/**
	 * 保険区分リスト
	 */
	@SubapplicationScope
	public List<FormListDto> insuranceKbnItems;

	/**
	 * 保険区分
	 */
	@SubapplicationScope
	@Required(target="doInsert")
	public String insuranceKbn;

	/**
	 * レセコン連携用保険区分表示フラグ
	 */
	@SubapplicationScope
	public boolean insuranceKbnDisp;

	/**
	 * 新規顧客登録し予約登録し顧客情報へリンクフラグ
	 */
	@SubapplicationScope
	public boolean kokyakuRegistLinkFlag;

	/**
	 * 予約0分の時のデフォルト値
	 */
	@SubapplicationScope
	public int defaultMinute;

/*----------------------------------------------*/
/* 店舗グループ									*/
/*----------------------------------------------*/

	/**
	 * 検索条件店舗グループコード　［詳細（会計）以外］
	 */
	@SubapplicationScope
	@Required
	public String schTenpoGroup;
	/**
	 * 検索条件項目（店舗グループリスト）
	 */
	@PageScope
	public List<FormListDto> schTenpoGroupItems;

	/**
	 * 権限店舗グループ区分
	 */
	@PageScope
	public String kengenTenpoGroupKbn;

	/**
	 * 選択店舗グループ名
	 */
	@PageScope
	public String selectTenpoGroupName;

	/**
	 * 選択店舗グループ区分
	 */
	@PageScope
	public String selectTenpoGroupKbn;

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/

	/**
	 * 店舗グループ共通ロジック
	 */
	public TenpoGroupLogic tenpoGroupLogic;

	/**
	 * 予約ダイアログ区分 新規予約
	 */
	public static final String RESERVATION_DIALOG_KBN_NEW = "0";
	/**
	 * 予約ダイアログ区分 予約編集
	 */
	public static final String RESERVATION_DIALOG_KBN_EDIT = "1";

	/**
	 * 予約枠区分 WEB予約
	 */
	public static final String RESERVATION_FRAME_KBN_WEB = "0";

	/**
	 * 予約枠区分 WEB予約以外(POS、予約管理で登録した予約)
	 */
	public static final String RESERVATION_FRAME_KBN_MANAGER = "1";

	/**
	 * ダイアログウィンドウ閉じるフラグ
	 */
	@PageScope
	public boolean windowCloseFlg;

	/**
	 * レセコン連携モード
	 */
	@SubapplicationScope
	public boolean rezeptLinkMode;

	/**
	 * レセコン連携URL
	 */
	@SubapplicationScope
	public String rezeptLinkUrl;

	/**
	 * レセコン編集フラグ
	 */
	@SubapplicationScope
	public boolean rezeptEditFlg;

    /**
     * 予約表の表示形式
     * 0:通常VIEW/ 1:商品部門別VIEW/ 2:スタッフ別VIEW
     * マスタメンテで設定された値
     */
	@SubapplicationScope
    public String masterViewKbn = Hmma028Logic.NORMAL_VIEW;

    /**
     * 予約表の表示形式
     * 0:通常VIEW/ 1:商品部門別VIEW/ 2:スタッフ別VIEW
     * 商品部門別VIEW、スタッフ別VIEWであっても「全体」が選択されたときには通常VIEWになる
     */
	@SubapplicationScope
    public String viewKbn = Hmma028Logic.NORMAL_VIEW;

	/**
	 * 担当者ID
	 */
	@SubapplicationScope
	public String rsvTantouId;

	/**
	 * 担当者名（メイン担当）
	 */
	@SubapplicationScope
	public String rsvTantouName;

	/**
	 * 同行者リスト
	 */
	@SubapplicationScope
	public List<ReservationAccompanyDto> reservationAccompanyItems;

/*----------------------------------------------*/
/* ロジック										*/
/*----------------------------------------------*/

	/**
	 * パラメータ初期化
	 */
	protected void initParam(){
		//予約ダイアログ区分
		this.reservationDialogKbn = null;
		//選択した担当者のID
		this.haUserId = null;
		//選択した担当者の表示名
		this.haUserName = null;
		//選択した時間
		this.selectTime = null;
		//顧客コード
		this.kokyakuCd = null;
		//選択した予約の端末ID
		this.termId = null;
		//選択した予約の予約コード
		this.reservationCd = null;
	}

	/**
	 * 店舗グループ初期処理
	 * groupFlg:true=グループ単位　false=単独店舗単位
	 */
	protected void initTenpoGroup(boolean groupFlg){

		//店舗グループリスト取得
		List<TenpoGroupDto> tenpoGroupItems =
			this.tenpoGroupLogic.getTenpoGroup(
					this.getHansokuUserDto().getCompanyCd(),	//会社コード
					this.getHansokuUserDto().getHaUserId(),		//販促ユーザＩＤ
					groupFlg,										//所属権限グループ表示
					groupFlg, 										//権限内店舗グループ表示
					true);										//権限内単独店舗表示

		//リストが存在しなかった場合NULLを設定してリターン
		if(tenpoGroupItems.size() == 0){
			this.schTenpoGroup = null;
			this.selectTenpoGroupName = null;
			this.kengenTenpoGroupKbn = null;
			return;
		}

		//権限店舗グループ区分セット
		this.kengenTenpoGroupKbn = this.tenpoGroupLogic.kengenTnpoGroupDto.getTenpoGroupKbn();

		//初期店舗グループセット
		TenpoGroupDto selTenpoGroupDto = null;
		if( GrStr.isBlank(this.schTenpoGroup)  ){
			//選択店舗グループがNULLの場合、リストの先頭を設定
			selTenpoGroupDto = tenpoGroupItems.get(0);
		}else{
			//選択店舗グループが設定済みの場合、リスト内に選択店舗グループがあるか検索
			for(TenpoGroupDto tenpoGroupDto : tenpoGroupItems){
				if(this.schTenpoGroup.equals(tenpoGroupDto.getTenpoGroupNo().toString())){
					//リスト内に選択店舗グループがある場合、その店舗を設定
					selTenpoGroupDto = tenpoGroupDto;
					break;
				}
			}
			//リスト内に選択店舗グループがない場合、その店舗グループは選択できないため、リストの先頭を設定
			if(selTenpoGroupDto == null)selTenpoGroupDto = tenpoGroupItems.get(0);
		}

		//選択店舗グループNO設定
		this.schTenpoGroup = selTenpoGroupDto.getTenpoGroupNo().toString();

		//選択店舗グループ名設定
		this.selectTenpoGroupName = selTenpoGroupDto.getTenpoGroupName();

		//選択店舗グループ区分設定
		this.selectTenpoGroupKbn = selTenpoGroupDto.getTenpoGroupKbn();

	}

	/**
	 * 店舗グループ名・区分設定処理
	 */
	protected void setTenpoGroupName(){
		//選択店舗グループ名・区分取得
		if( !GrStr.isBlank(this.schTenpoGroup) ){
			TenpoGroupDto selTenpoGroupDto = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup));
			//選択店舗グループ名設定
			this.selectTenpoGroupName = selTenpoGroupDto.getTenpoGroupName();
			//選択店舗グループ区分設定
			this.selectTenpoGroupKbn = selTenpoGroupDto.getTenpoGroupKbn();
		}
	}

	/**
	 * 予約0分の時のデフォルト値を取得
	 * @return
	 */
	protected int getResevationDefaultMinute(){

		return GrNumeric.n2z(this.hmCommonLogic.getIntegerParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.RESEVATION_DEFAULT_MINUTE));

	}

	/**
	 * 対応可能人数越えのエラーメッセージ
	 *
	 * @return
	 */
	protected String overlapErrMessage(HansokuUserDto hansokuUserDto) {

		String message = "この時間帯の予約数が対応可能人数に達しているため、\nこれ以上の予約は登録できません。\n";

		String staffName = null;
		Integer reservationCapacity = null;
		Integer reservationCapacityWeb = null;
		if (hansokuUserDto != null) {
			staffName = hansokuUserDto.getHaUserName();
			reservationCapacity = hansokuUserDto.getReservationCapacity();
			reservationCapacityWeb = hansokuUserDto.getReservationCapacityWeb();
		}
		String staffMsg = "";
		if (!GrStr.isBlank(staffName)) {
			staffMsg = "スタッフ名：" + staffName + "\n";
		}
		if (reservationCapacity != null) {
			staffMsg += "対応可能人数：" + reservationCapacity + "人";
		}
		if (reservationCapacityWeb != null && reservationCapacityWeb > 0) {
			staffMsg += " (LiveMembers予約可能人数：" + reservationCapacityWeb + "人)";
		}
		if (!GrStr.isBlank(staffMsg)) {
			message += "\n" + staffMsg;
		}
		return message;
	}

	/**
	 * 顧客HPアドレスを表示するビューティーラッシュカスタマイズか否か
	 * @return カスタマイズ設定有無
	 */
	public boolean isDispCustomerHpLink() {
		String param_value = this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.CUSTOMIZE_DISP_CUSTOMERS_HP_LINK);
		if (null == param_value || ! HmConst.PARAM_ON.equals(param_value) ) {
			return false;
		}
		return true;
	}

	/**
	 *予約画面の HPB 同期エラー ボタンを有効または無効にします。
	 * @return カスタマイズ設定有無
	 */
	public boolean isHmma02808EnableFlg() {
		String param_value = this.hmCommonLogic.getStrParam(this.getHansokuUserDto().getCompanyCd(), null, HmConst.HPB_SYNC_ENANBLE_FLAG);
		if (null == param_value || ! HmConst.PARAM_ON.equals(param_value) ) {
			return false;
		}
		return true;
	}

}
