/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma016;

import java.io.IOException;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.Hashtable;
import java.util.List;

import jp.co.groony.hm.dto.KokyakuDto;

import org.seasar.teeda.extension.annotation.convert.TextareaSeparatorCharacterConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;



/**
 * 顧客詳細
 * @author ootsubo
 *
 */
public class Hmma016KokyakuDetailPage extends Hmma016Page {

/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/
	/**
	 * メールグループ未設定の呼称
	 */
	private static final String GRP_NO_SETTING = "未設定";

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma016KokyakuDetailLogic hmma016KokyakuDetailLogic;

/*----------------------------------------------*/
/* 表示項目										*/
/*----------------------------------------------*/
	/**
	 * 顧客区分
	 */
	@PageScope
	public String kyaKbnDsp;

	/**
	 * メールグループ名
	 */
	@PageScope
	public String mailGrpMaiDsp;

	/**
	 * 顧客名
	 */
	@PageScope
	public String kyaName;

	/**
	 * フリガナ
	 */
	@PageScope
	public String kyaFurigana;

	/**
	 * メールアドレス
	 */
	@PageScope
	public String kyaMailAddress;

	/**
	 * メールアドレス区分名
	 */
	@PageScope
	public String makKbnDsp;

	/**
	 * 電話番号
	 */
	@PageScope
	public String kyaTelDsp;

	/**
	 * 携帯電話番号
	 */
	@PageScope
	public String kyaMTelDsp;

	/**
	 * 生年月日
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy年MM月dd日")
	public Date kyaBirthday;

	/**
	 * 年代
	 */
	@PageScope
	public String kyaNendaiDsp;

	/**
	 * 性別
	 */
	@PageScope
	public String kyaSexDsp;

	/**
	 * 郵便番号
	 */
	@PageScope
	public String kyaPostNo;
	/**
	 * 都道府県名
	 */
	@PageScope
	public String kyaAddDsp;
	/**
	 * 住所
	 */
	@PageScope
	public String kyaAddressDsp;

	/**
	 * 会員番号
	 */
	@PageScope
	public String kyaKaiinNo;

	/**
	 * 職業
	 */
	@PageScope
	public String kyaSyokugyoDsp;

	/**
	 * 業種
	 */
	@PageScope
	public String kyaGyosyuDsp;

	/**
	 * 登録日付
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy年MM月dd日 HH時mm分ss秒")
	public Timestamp regDate;

	/**
	 * 備考
	 */
	@PageScope
	@TextareaSeparatorCharacterConverter
	public String kyaBikou;


/*----------------------------------------------*/
/* 保持・画面制御項目							*/
/*----------------------------------------------*/
	/**
	 * メールグループコード
	 */
	@SubapplicationScope
	public Integer selMailGrpCd;

	/**
	 * 顧客コード
	 * アドレス一覧画面からGETで受け取る
	 */
	@PageScope
	public Integer selKokyakuCd;

	/**
	 * 顧客詳細画面に遷移する前のページID
	 */
	@PageScope
	public String prevKyaDetailPageId;

	/**
	 * 顧客一覧(グループ除外対象)リスト
	 * ※グループに顧客追加画面のメンバ
	 */
	@SubapplicationScope
	public List<KokyakuDto> kokyakuExceptItems;

	/**
	 * 顧客一覧(グループ追加対象)リスト
	 * ※グループに顧客追加画面のメンバ
	 */
	@SubapplicationScope
	public List<KokyakuDto> kokyakuAddItems;

	/**
	 * グループ除外対象リスト(更新用)
	 * ※グループに顧客追加画面のメンバ
	 */
	@SubapplicationScope
	public List<KokyakuDto> kokyakuExceptTarItems;

	/**
	 * グループ追加対象リスト(更新用)
	 * ※グループに顧客追加画面のメンバ
	 */
	@SubapplicationScope
	public List<KokyakuDto> kokyakuAddTarItems;

	/**
	 * グループ除外対象HT
	 */
	@SubapplicationScope
	public Hashtable<Integer, String> kokyakuExceptTarHt;

	/**
	 * グループ追加対象HT
	 */
	@SubapplicationScope
	public Hashtable<Integer, String> kokyakuAddTarHt;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() throws Exception {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		super.prerender();

		return null;
	}

	/**
	 * 顧客情報取得処理
	 * @return
	 */
	protected void searchKokyaku() {

		KokyakuDto kyaDto =
			this.hmma016KokyakuDetailLogic.selectKoyakuInfo( this.getHansokuUserDto().getCompanyCd(), this.selKokyakuCd );

		this.setDispInfo( kyaDto );
	}

	/**
	 * 画面表示のためページメンバに顧客情報を設定する
	 *
	 */
	protected void setDispInfo( KokyakuDto kyaDto ) {

		this.kyaKbnDsp = kyaDto.getKyaKbnDsp();
		this.mailGrpMaiDsp = kyaDto.getMailGrpMaiDsp() != null ? kyaDto.getMailGrpMaiDsp() : GRP_NO_SETTING;
		this.kyaName = kyaDto.getKyaName();
		this.kyaFurigana = kyaDto.getKyaFurigana();
		this.kyaMailAddress = kyaDto.getKyaMailAddress();
		this.makKbnDsp = kyaDto.getMakKbnDsp();
		this.kyaTelDsp = kyaDto.getKyaTelDsp();
		this.kyaMTelDsp = kyaDto.getKyaMTelDsp();
		this.kyaBirthday = kyaDto.getKyaBirthday();
		this.kyaNendaiDsp = kyaDto.getKyaNendaiDsp();
		this.kyaSexDsp = kyaDto.getKyaSexDsp();
		this.kyaPostNo = kyaDto.getKyaPostNo();
		this.kyaAddDsp = kyaDto.getKyaAddDsp();
		this.kyaAddressDsp = kyaDto.getKyaAddressDsp();
		this.kyaKaiinNo = kyaDto.getKyaKaiinNo();
		this.kyaSyokugyoDsp = kyaDto.getKyaSyokugyoDsp();
		this.kyaGyosyuDsp = kyaDto.getKyaGyosyuDsp();
		this.regDate = kyaDto.getRegDate();
		this.kyaBikou = kyaDto.getKyaBikou();
	}

/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/
	/**
	 * 戻るボタン
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE,
			properties=
				"prevNoSideMenuFlg," +											// サイドメニューからの遷移かどうかの判断フラグ
				"mpsNo,haUserId," +												// メール一覧検索条件
				"mpfRowItems,mpfColItems," +									// フォルダ一覧
				"selListMpaNoItems,selListMpaNo,selMpfRowIdx,selMpfColIdx," +	// 選択されているアプリ・フォルダ情報
				"selMpaNo,selMpfNo,selMpfName," +
				"pageNum01600,pageLimit01600,sortType01600,searchOpendFlg," +	// 一覧画面のページ情報
//				"pageNum01604,pageLimit01604,sortType01604," +					// 送信履歴のページ情報
//				"pageNum01605,pageLimit01605,sortType01605," +					// 受信履歴のページ情報
				"pageNum01615,pageLimit01615,sortType01615," +					// メールグループ一覧のページ情報
				"pageNum01618,pageLimit01618,sortType01618," +					// メールアドレス一覧のページ情報
//				"smdFlg,mailNo,mdDto,mailAddressDisp," +						// 内容表示メール情報
//				"mdNo,selMailDataIndex," +
//				"rmdNo,selRmdHistIndex," +
//				"smdNo,selSmdHistIndex," +
//				"prevMailGrpPageId," +
				"selMailGrpCd," +
				"kokyakuExceptItems,kokyakuAddItems,kokyakuExceptTarItems,kokyakuAddTarItems,kokyakuExceptTarHt,kokyakuAddTarHt," +	// [グループに顧客追加]画面での制御変数
				"searchFromInfo,searchToInfo,searchSubject,searchComment,searchBody,searchTermSta,searchTermEnd,searchAppend,searchAppendItems," +
				"searchHanyouCond,searchHanyouText")
	public Class doHmma01618() throws IOException {

		// ↓ 09/05/14 現メールグループを顧客グループとして若干異なるデータとして扱うためジョイメからのメンテ機能は削除
//		if( true == GrFile.getFnameFromUrl( this.prevKyaDetailPageId ).equals( HMMA01618_VIEWID ) ) {
//			return Hmma01618Page.class;
//		} else {
//			return Hmma01619Page.class;
//		}
		return Hmma01618Page.class;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
//	/**
//	 * アプリ一覧のボタン 活性・不活性化
//	 * オーバーライド
//	 * @return
//	 */
//	public boolean getDoSelMpaDisabled() {
//
//		return false;
//	}
//
//	/**
//	 * フォルダ一覧のボタン 活性・不活性化
//	 * オーバーライド
//	 * @return
//	 */
//	public boolean getDoSelMpfDisabled() {
//
//		return false;
//	}
}
