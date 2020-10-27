/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma017;

import java.sql.Date;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.util.GrStr;

import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Email;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;


/**
 * 顧客管理－担当登録ウインドウ（インライン） ページ
 * @author matuda
 *
 */
public class Hmma01751Page extends Hmma017Page {

	/*----------------------------------------------*/
	/* 親画面からの入力パラメータ					*/
	/*----------------------------------------------*/
		/**
		 * サブウインドウの戻り先
		 */
		@SubapplicationScope
		public Class windowRetPage;
	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/
		/**
		 * 担当者名
		 */
		@SubapplicationScope
		@Required(target="doInsert")
		@Length(maximum=100, target="doInsert")
		@RegularExpression( messageId="Eapp0009",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doInsert")
		public String kyaTanName;
		/**
		 * 担当者メールアドレス
		 */
		@SubapplicationScope
		@Email(target="doInsert", pattern=HmConst.EMAIL_VALIDATOR_PATTERN)
		@Length(maximum=100, target="doInsert")
		public String kyaTanMail;
		/**
		 * 担当者電話番号(市外局番)
		 */
		@SubapplicationScope
		@Length(maximum=30, target="doInsert")
		@RegularExpression(messageId="Eapp0007",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU , target="doInsert")
		public String kyaTanTel1;
//		/**
//		 * 担当者電話番号(市内局番)
//		 */
//		@SubapplicationScope
//		@Length(maximum=4, target="doInsert")
//		@RegularExpression(messageId="Eapp0007",pattern = "[0-9]+" , target="doInsert")
//		public String kyaTanTel2;
//		/**
//		 * 担当者電話番号(加入者番号)
//		 */
//		@SubapplicationScope
//		@Length(maximum=4, target="doInsert")
//		@RegularExpression(messageId="Eapp0007",pattern = "[0-9]+" , target="doInsert")
//		public String kyaTanTel3;
		/**
		 * 担当者携帯電話番号(0から3桁)
		 */
		@SubapplicationScope
		@Length(maximum=30, target="doInsert")
		@RegularExpression(messageId="Eapp0008",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU  , target="doInsert")
		public String kyaTanMTel1;
//		/**
//		 * 担当者携帯電話番号(4から7桁)
//		 */
//		@SubapplicationScope
//		@Length(maximum=4, target="doInsert")
//		@RegularExpression(messageId="Eapp0008",pattern = "[0-9]+" , target="doInsert")
//		public String kyaTanMTel2;
//		/**
//		 * 担当者携帯電話番号(8から11桁)
//		 */
//		@SubapplicationScope
//		@Length(maximum=4, target="doInsert")
//		@RegularExpression(messageId="Eapp0008",pattern = "[0-9]+" , target="doInsert")
//		public String kyaTanMTel3;
		/**
		 * 担当者年齢
		 */
		@SubapplicationScope
		@NumberLength(integralMax=3, target="doInsert")
		public Integer kyaTanAge;
		/**
		 * 担当者性別コード
		 */
		@SubapplicationScope
		public String kyaTanSex;
		/**
		 * 担当者部署名
		 */
		@SubapplicationScope
		@Length(maximum=100, target="doInsert")
		public String kyaTanBsyo;
		/**
		 * 担当者部課名
		 */
		@SubapplicationScope
		@Length(maximum=100, target="doInsert")
		public String kyaTanBuka;
		/**
		 * 担当者役職
		 */
		@SubapplicationScope
		@Length(maximum=100, target="doInsert")
		public String kyaTanYaku;
		/**
		 * 備考(担当者)
		 */
		@SubapplicationScope
		@Length(maximum=1000, target="doInsert")
		public String kyaTanBikou;

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
		/**
		 * 社名
		 */
		@PageScope
		public String kyaName;
		/**
		 * 性別リスト
		 */
		@PageScope
		public List kyaTanSexItems;
		/**
		 * 担当者編集画面保持：担当者登録日付
		 */
		@SubapplicationScope
		@TimestampConverter(pattern="yyyy/MM/dd")
		public Date kyaTanRegDate;

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/
		/**
		 * 顧客情報（担当者・決裁者・代表者）
		 */
		@SubapplicationScope
		public KokyakuDto kyaDtoFor;

		/**
		 * 顧客コード
		 */
		@PageScope
		public Integer kokyakuCd;

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/
		/**
		 * 更新フラグ
		 */
		@PageScope
		public boolean upDateFlg;

		/**
		 * POSを使用しているかどうかフラグ
		 */
		@PageScope
		public boolean doPosUseFlg;

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
		/**
		 * 画面ロジック
		 */
		public transient Hmma01751Logic hmma01751Logic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/


		/**
		 * @return
		 */
		public Class initialize() {

			//たまに取れないときがあるのでセッションオブジェクトの再設定
			this.setSessionObjects();

			//性別リストを取得
			this.kyaTanSexItems =
				this.hmCommonLogic.getFormList(null, HmConst.HCD_SEX_CD);

			//担当項目セット
			this.setPageInfo(this.kyaDtoFor);

			// POSを契約しているかどうか
			this.doPosUseFlg = this.hmma01751Logic.isPosUse(this.hansokuUserDto.getCompanyCd());

            //顧客の一括操作、インポート、エクスポート機能の表示切替フラグ
            this.customersDataImportEnableFlg = this.isCustomersDataImportEnable();

			//他社レセコン連携の有無
			this.outsideRezeptCd = this.getOutsideRezeptCd();
			if (!GrStr.isBlank(this.outsideRezeptCd)) {
				this.outsideRezeptLinkFlg = true;
			}

			return null;
		}

		/**
		 * @return
		 */
		public Class prerender() {

			//たまに取れないときがあるのでセッションオブジェクトの再設定
			this.setSessionObjects();

			//レイアウト情報設定
			this.setInfoForLayout();

			return null;
		}

		/**
		 * テーブルDTOからページ情報を設定する(顧客詳細画面から)
		 */
		public void setPageInfo(KokyakuDto kyaDto){

			if( null == kyaDto )kyaDto = new KokyakuDto();

			this.kyaTanName = kyaDto.getKyaTanName();		//担当者ユーザー名
			this.kyaTanMail = kyaDto.getKyaTanMail();		//担当者メールアドレス
			this.kyaTanTel1 = kyaDto.getKyaTanTel1();		//担当者電話番号(市外局番)
//			this.kyaTanTel2 = kyaDto.getKyaTanTel2();		//担当者電話番号(市内局番)
//			this.kyaTanTel3 = kyaDto.getKyaTanTel3();		//担当者電話番号(加入者番号)
			this.kyaTanMTel1 = kyaDto.getKyaTanMTel1();		//担当者携帯電話番号(0から3桁)
//			this.kyaTanMTel2 = kyaDto.getKyaTanMTel2();		//担当者携帯電話番号(4から7桁)
//			this.kyaTanMTel3 = kyaDto.getKyaTanMTel3();		//担当者携帯電話番号(8から11桁)
			this.kyaTanAge = kyaDto.getKyaTanAge();			//担当者年齢
			this.kyaTanBsyo = kyaDto.getKyaTanBsyo();		//担当者部署
			this.kyaTanBuka = kyaDto.getKyaTanBuka();		//担当者部課
			this.kyaTanYaku = kyaDto.getKyaTanYaku();		//担当者役職
			this.kyaTanBikou = kyaDto.getKyaTanBikou();		//担当者備考
			this.kyaTanSex = kyaDto.getKyaTanSex();			//担当者性別コード
			this.kyaTanRegDate = kyaDto.getKyaTanRegDate();//担当者登録日付

		}

		/**
		 * ページ情報をテーブルDTOに設定する()
		 */
		public void setDto(){

			if( null == this.kyaDtoFor )this.kyaDtoFor = new KokyakuDto();

			this.kyaDtoFor.setKyaTanName(this.kyaTanName);			//担当者ユーザー名
			this.kyaDtoFor.setKyaTanMail(this.kyaTanMail);			//担当者メールアドレス
			this.kyaDtoFor.setKyaTanTel1(this.kyaTanTel1);			//担当者電話番号(市外局番)
//			this.kyaDtoFor.setKyaTanTel2(this.kyaTanTel2);			//担当者電話番号(市内局番)
//			this.kyaDtoFor.setKyaTanTel3(this.kyaTanTel3);			//担当者電話番号(加入者番号)
			this.kyaDtoFor.setKyaTanMTel1(this.kyaTanMTel1);		//担当者携帯電話番号(0から3桁)
//			this.kyaDtoFor.setKyaTanMTel2(this.kyaTanMTel2);		//担当者携帯電話番号(4から7桁)
//			this.kyaDtoFor.setKyaTanMTel3(this.kyaTanMTel3);		//担当者携帯電話番号(8から11桁)
			this.kyaDtoFor.setKyaTanAge(this.kyaTanAge);			//担当者年齢
			this.kyaDtoFor.setKyaTanBsyo(this.kyaTanBsyo);			//担当者部署
			this.kyaDtoFor.setKyaTanBuka(this.kyaTanBuka);			//担当者部課
			this.kyaDtoFor.setKyaTanYaku(this.kyaTanYaku);			//担当者役職
			this.kyaDtoFor.setKyaTanBikou(this.kyaTanBikou);		//担当者備考
			this.kyaDtoFor.setKyaTanSex(this.kyaTanSex);			//担当者性別コード
			this.kyaDtoFor.setKyaTanRegDate(this.kyaTanRegDate);	//担当者登録日付

		}

		/**
		 * 編集前ボタン
		 * @return
		 */
		public Class doFarst(){

			//顧客データ取得
			KokyakuDto kyaDto = this.hmma01751Logic.getKokyakuData(this.getHansokuUserDto().getCompanyCd(), this.kokyakuCd, this.upDateFlg);
			//担当項目セット
			this.setPageInfo( kyaDto );

			return null;

		}

		/**
		 * 担当者の削除
		 * @return
		 */
		public Class doDelete() {

			//担当項目セット(新規顧客Dto)
			this.setPageInfo( new KokyakuDto() );
			this.setDto();

			//呼び出し画面に遷移
			return windowRetPage;
		}

		/**
		 * データ登録ボタン
		 * @return
		 */
		public Class doInsert() {

			this.setDto();

			//呼び出し画面に遷移
			return windowRetPage;
		}

		/**
		 * HMMA用のレイアウトHTML指定
		 * @return
		 */
		public String getLayout(){

			return HmConst.HMMA_LAYOUT_HTML;
		}

		/**
		 * 登録ボタンのダイナミックプロパティ
		 * @return
		 */
		public boolean getDoInsertDisabled(){

			if(GrStr.isBlank(this.kyaTanName)){
				return true;
			}else{
				return false;
			}
		}

		/**
		 * 登録ボタンのダイナミックプロパティ
		 * @return
		 */
		public boolean getDoInsertLinkDisabled(){
			if(GrStr.isBlank(this.kyaTanName)){
				return true;
			}else{
				return false;
			}
		}

}


