package jp.co.groony.hm.web.hmma.hmma060;

import java.io.IOException;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;
import javax.mail.MessagingException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.HaUserAttendanceDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

/**
 * 日別勤怠簿
 * @author m.kayahara
 *
 */
public class Hmma06002Page extends Hmma060Page {


	/**
	 * 日別勤怠データリスト
	 */
	@SubapplicationScope
	public List<HaUserAttendanceDto> objItems;
	/**
	 * 日付リストインデックス
	 */
	@PageScope
	public Integer objIndex;

	/**
	 * 曜日コード
	 */
	@PageScope
	public String weekCd;

	/**
	 * タイトル
	 */
	@PageScope
	public String titleValue;

	/**
	 * 編集可・不可
	 */
	@PageScope
	public boolean isEditable;

/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/
	/**
	 * スタッフ 性別 スタイル 男性
	 */
	private static final String ICO_SEX_EP_MAN_NAME = "bis_man";
	/**
	 * スタッフ 性別 スタイル 女性
	 */
	private static final String ICO_SEX_EP_WOMAN_NAME = "bis_women";
	/**
	 * スタッフ 性別 スタイル その他
	 */
	private static final String ICO_SEX_EP_OTHER_NAME = "bis_other";

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma06002Logic hmma06002Logic;

/*----------------------------------------------*/
/* 表示項目 									*/
/*----------------------------------------------*/
	/**
	 * 日付
	 */
	@PageScope
	public String openDateDisp;

	/**
	 * ユーザ名
	 */
	@PageScope
	public String haUserName;

	/**
	 * 性別
	 */
	@PageScope
	public String haUserSex;

/*----------------------------------------------*/
/* 一覧表示項目 								*/
/*----------------------------------------------*/
	/**
	 * 出勤時間(時)
	 */
	@PageScope
	public Integer workStartTimeHour;

	/**
	 * 出勤時間(分)
	 */
	@PageScope
	public Integer workStartTimeMinitus;

	/**
	 * 退勤時間(時)
	 */
	@PageScope
	public Integer workEndTimeHour;

	/**
	 * 退勤時間(分)
	 */
	@PageScope
	public Integer workEndTimeMinitus;

	/**
	 * 休憩開始時間(時)
	 */
	@PageScope
	public Integer restStartTimeHour;

	/**
	 * 休憩開始時間(分)
	 */
	@PageScope
	public Integer restStartTimeMinitus;

	/**
	 * 休憩終了時間(時)
	 */
	@PageScope
	public Integer restEndTimeHour;

	/**
	 * 休憩終了時間(分)
	 */
	@PageScope
	public Integer restEndTimeMinitus;

	/**
	 * 残業時間(時)
	 */
	@PageScope
	public Integer overTimeWorkHour;

	/**
	 * 残業時間(分)
	 */
	@PageScope
	public Integer overTimeWorkMinitus;

	/**
	 * 折衝・その他開始時間(時)
	 */
	@PageScope
	public Integer otherStartTimeHour;

	/**
	 * 折衝・その他開始時間(分)
	 */
	@PageScope
	public Integer otherStartTimeMinitus;

	/**
	 * 折衝・その他終了時間(時)
	 */
	@PageScope
	public Integer otherEndTimeHour;

	/**
	 * 折衝・その他終了時間(分)
	 */
	@PageScope
	public Integer otherEndTimeMinitus;

/*----------------------------------------------*/
/* 制御項目 									*/
/*----------------------------------------------*/

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma060_hmma06002";


/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 保持項目										*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() throws Exception, IOException, MessagingException {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		this.titleValue="日別勤怠簿編集";

		//初期年取得(現年)
		if( null == this.year )this.year = Integer.valueOf(GrDate.timestampToStr( GrDate.getSysTimestamp(), "yyyy"));
		//初期月取得(現月)
		if( null == this.month )this.month = Integer.valueOf(GrDate.timestampToStr( GrDate.getSysTimestamp(), "MM"));

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() throws Exception {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		// 検索
		search();

		return null;
	}

	/**
	 * 検索処理
	 * @throws Exception
	 */
	public void search() throws Exception{

		// 勤怠対象ユーザを取得する
		HansokuUserDto hansokuUserDto = this.hmma06002Logic.selectHansokuUserDto( this.hansokuUserDto.getCompanyCd() , this.haUserId , this.year , this.month );
		this.haUserName = hansokuUserDto.getHaUserName();
		this.haUserSex = hansokuUserDto.getHaUserSex();

		// 勤怠情報を取得する
		this.objItems = this.hmma06002Logic.selectDailyUserAttendanceDtoExp( this.hansokuUserDto.getCompanyCd() , this.haUserId , this.year, this.month);
	}

	/**
	 * 保存処理
	 * @return
	 */
	public Class doSave() {

		//更新メソッドへ
		this.hmma06002Logic.doSave(objItems , this.hansokuUserDto.getCompanyCd() , this.haUserId , this.getHansokuUserDto() );

		//メッセージ設定
		FacesMessageUtil.addInfoMessage("Iapp1601");

		try {
			// データを再読込み
			search();
		} catch (Exception e) {
			e.printStackTrace();
		}

		return null;
	}


	/**
	 * 日別勤怠簿一覧ページへ画面遷移
	 * @return
	 */
	@TakeOver(type =  TakeOverType.INCLUDE , properties="year,month,haUserId,tenpoGroup")
	public Class<?> doHmma06001() {
		return Hmma06001Page.class;
	}


/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 *
	 * @return cssのクラス名
	 */
	public String getsrRowStyleClass() {
		//土曜日
		if( HmConst.WEEK_SATURDAY.equals(this.weekCd) )return HmConst.CLASS_TABLE_SAT;

		//日曜日
		if( HmConst.WEEK_SUNDAY.equals(this.weekCd) )return HmConst.CLASS_TABLE_SUN;

		//奇数行
		if((this.objIndex) % 2 == 0) return HmConst.CLASS_TABLE_ALT;

		return null;
	}

	/**
	 * 性別 ICON 切替 ダイナミックプロパティ
	 * @return cssクラス名
	 */
	public String getIcoSexImgSrc() throws IOException {

		String iconName = ICO_SEX_EP_OTHER_NAME;
		if(GrStr.isBlank(this.haUserSex)) {
			iconName = ICO_SEX_EP_OTHER_NAME;
		} else if(HmConst.SEX_MAN.equals(this.haUserSex)) {
			iconName =  ICO_SEX_EP_MAN_NAME;
		} else if(HmConst.SEX_WOMAN.equals(this.haUserSex)) {
			iconName = ICO_SEX_EP_WOMAN_NAME;
		} else {
			iconName = ICO_SEX_EP_OTHER_NAME;
		}
		return this.hmCommonLogic.getImageUrl(HmConst.RERATIVE_PATH) + "/hmma/icon/" + iconName + ".png";
	}

	/**
	 * 時間入力可能かチェックする
	 * @return
	 *   true  : 入力可能
	 *   false : 入力不可能
	 */
	public boolean isRowEditable() throws IOException {
		return hmma06002Logic.isEditable(objItems.get(objIndex));
	}

	/**
	 * 残業時間が編集済みかチェックする
	 */
	public boolean isOverTimeWorkEdited() throws IOException {
		return objItems.get(objIndex).isOvertimeWorkEditFlg();
	}

/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

	/**
	 * 画面上部メッセージの表示・非表示
	 * 共通ではjavascriptを使用しているがteedaのエラーチェックを検地できないためサーバー側で判断
	 * @return
	 */
	public String getMessageDispStyle() {

		if( FacesMessageUtil.hasMessages() ) {
			return "display:inline;";
		} else {
			return "display:none;";
		}

	}

}
