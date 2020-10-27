/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HaUserHolidayTimeDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsStocktakingDetailsDto;
import jp.co.groony.hm.dto.HaUserHolidayTimeDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.web.hmma.HmmaPage;
import jp.co.groony.util.GrFile;

import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * シフトパターン追加・更新確認ダイアログ
 * @author kubota
 */
public class Hmma09086Dialog05Page extends Hmma090Page {
	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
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
		 * 販促ユーザID
		 */
		@SubapplicationScope
		public String haUserId;

		/**
		 * シフト表の担当者名
		 */
		@SubapplicationScope
		public String staffName;
		/**
		 * シフト表の担当者名
		 */
		@SubapplicationScope
		public String staffId;

		/**
		 * システム日付
		 */
		@SubapplicationScope
		public Timestamp nowDate;

		/**
		 * 編集対象データ日付
		 */
		@SubapplicationScope
		public Timestamp targetDay;

		/**
		 * 日付フォーマット文字列
		 */
		private static final String FORMAT_YYYYMMDD = "yyyyMMdd";
	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/
		/**
		 * シフト表データ全行
		 */
		@SubapplicationScope
		public List<ShiftTableRowDto> shiftTableRowItems;
		/**
		 * シフト表データインデックス
		 */
		@SubapplicationScope
		public int shiftTableRowIndex;
		/**
		 * シフト表データ行
		 */
		@SubapplicationScope
		public ShiftTableRowDto shiftTableRow;
		/**
		 * シフト表データ行の日付と担当者5名分のセットリスト
		 */
		@SubapplicationScope
		public List<DaySetDto> daySetItems;
		/**
		 * シフト表データ行の日付と担当者5名分のセットリストインデックス
		 */
		@SubapplicationScope
		public int daySetIndex;
		/**
		 * 日別担当者別のセルリスト
		 */
		@SubapplicationScope
		public List<StaffCellDto> staffCellItems;
		/**
		 * 日別担当者別のセルリストインデックス
		 */
		@SubapplicationScope
		public int staffCellIndex;

		/**
		 * 未シフトチェックフラグ
		 */
		@PageScope
		public boolean checkBoxFlg1;

		/**
		 * 休日シフトチェックフラグ
		 */
		@PageScope
		public boolean checkBoxFlg2;

		/**
		 * シフトパターン有り　済シフトチェックフラグ
		 */
		@PageScope
		public boolean checkBoxFlg3;

		/**
		 * シフトパターン無　済シフトチェックフラグ
		 */
		@PageScope
		public boolean checkBoxFlg4;

		/**
		 * 日付指定追加フラグ
		 */
		@PageScope
		public boolean workDayFlg;

		/**
		 * 特定曜日追加フラグ
		 */
		@PageScope
		public boolean weekDayFlg;

		/**
		 * 削除ボタンフラグ
		 * true:済　false:未
		 */
		@PageScope
		public boolean deleteFlg;

		/**
		 * ダイアログウィンドウ閉じるフラグ（削除後）
		 */
		@SubapplicationScope
		public boolean windowCloseFlgDelete;
	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/
		/**
		 * 定員休日時間dao
		 */
		public transient HaUserHolidayTimeDao holidayTimeDao;

		/**
		 * 店員休日時間dto
		 */
		@SubapplicationScope
		public HaUserHolidayTimeDto targetDto;
	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

		/**
		 * @return
		 */
		public Class<?> initialize() throws IOException, Exception {

			//たまに取れないときがあるのでセッションオブジェクトの再設定
			this.setSessionObjects();

			this.windowCloseFlgDelete = false;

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
			this.setInfoForLayout();

			return null;
		}
	/*----------------------------------------------*/
	/* プロパティ									*/
	/*----------------------------------------------*/
	}
