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
 * 顧客管理－代表登録ウインドウ（インライン） ページ
 * @author matuda
 *
 */
public class Hmma01757Page extends Hmma017Page {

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
		 * 代表者名
		 */
		@SubapplicationScope
		@Required(target="doInsert")
		@Length(maximum=100, target="doInsert")
		@RegularExpression( messageId="Eapp0009",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doInsert")
		public String kyaDaiName;
		/**
		 * 代表者メールアドレス
		 */
		@SubapplicationScope
		@Email(target="doInsert", pattern=HmConst.EMAIL_VALIDATOR_PATTERN)
		@Length(maximum=100, target="doInsert")
		public String kyaDaiMail;
		/**
		 * 代表者電話番号(市外局番)
		 */
		@SubapplicationScope
		@Length(maximum=30, target="doInsert")
		@RegularExpression(messageId="Eapp0007",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU  , target="doInsert")
		public String kyaDaiTel1;
//		/**
//		 * 代表者電話番号(市内局番)
//		 */
//		@SubapplicationScope
//		@Length(maximum=4, target="doInsert")
//		@RegularExpression(messageId="Eapp0007",pattern = "[0-9]+" , target="doInsert")
//		public String kyaDaiTel2;
//		/**
//		 * 代表者電話番号(加入者番号)
//		 */
//		@SubapplicationScope
//		@Length(maximum=4, target="doInsert")
//		@RegularExpression(messageId="Eapp0007",pattern = "[0-9]+" , target="doInsert")
//		public String kyaDaiTel3;
		/**
		 * 代表者携帯電話番号(0から3桁)
		 */
		@SubapplicationScope
		@Length(maximum=30, target="doInsert")
		@RegularExpression(messageId="Eapp0008",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU  , target="doInsert")
		public String kyaDaiMTel1;
//		/**
//		 * 代表者携帯電話番号(4から7桁)
//		 */
//		@SubapplicationScope
//		@Length(maximum=4, target="doInsert")
//		@RegularExpression(messageId="Eapp0008",pattern = "[0-9]+" , target="doInsert")
//		public String kyaDaiMTel2;
//		/**
//		 * 代表者携帯電話番号(8から11桁)
//		 */
//		@SubapplicationScope
//		@Length(maximum=4, target="doInsert")
//		@RegularExpression(messageId="Eapp0008",pattern = "[0-9]+" , target="doInsert")
//		public String kyaDaiMTel3;
		/**
		 * 代表者年齢
		 */
		@SubapplicationScope
		@NumberLength(integralMax=3, target="doInsert")
		public Integer kyaDaiAge;
		/**
		 * 代表者性別コード
		 */
		@SubapplicationScope
		public String kyaDaiSex;
		/**
		 * 代表者役職
		 */
		@SubapplicationScope
		@Length(maximum=100, target="doInsert")
		public String kyaDaiYaku;
		/**
		 * 備考(代表者)
		 */
		@SubapplicationScope
		@Length(maximum=1000, target="doInsert")
		public String kyaDaiBikou;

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
		public List kyaDaiSexItems;
		/**
		 * 代表者編集画面保持：代表者登録日付
		 */
		@SubapplicationScope
		@TimestampConverter(pattern="yyyy/MM/dd")
		public Date kyaDaiRegDate;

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
				this.kyaDaiSexItems =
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

				this.kyaDaiName = kyaDto.getKyaDaiName();		//担当者ユーザー名
				this.kyaDaiMail = kyaDto.getKyaDaiMail();		//担当者メールアドレス
				this.kyaDaiTel1 = kyaDto.getKyaDaiTel1();		//担当者電話番号(市外局番)
//				this.kyaDaiTel2 = kyaDto.getKyaDaiTel2();		//担当者電話番号(市内局番)
//				this.kyaDaiTel3 = kyaDto.getKyaDaiTel3();		//担当者電話番号(加入者番号)
				this.kyaDaiMTel1 = kyaDto.getKyaDaiMTel1();		//担当者携帯電話番号(0から3桁)
//				this.kyaDaiMTel2 = kyaDto.getKyaDaiMTel2();		//担当者携帯電話番号(4から7桁)
//				this.kyaDaiMTel3 = kyaDto.getKyaDaiMTel3();		//担当者携帯電話番号(8から11桁)
				this.kyaDaiAge = kyaDto.getKyaDaiAge();			//担当者年齢
				this.kyaDaiYaku = kyaDto.getKyaDaiYaku();		//担当者役職
				this.kyaDaiBikou = kyaDto.getKyaDaiBikou();		//担当者備考
				this.kyaDaiSex = kyaDto.getKyaDaiSex();			//担当者性別コード
				this.kyaDaiRegDate = kyaDto.getKyaDaiRegDate();//担当者登録日付

			}

			/**
			 * ページ情報をテーブルDTOに設定する()
			 */
			public void setDto(){

				if( null == this.kyaDtoFor )this.kyaDtoFor = new KokyakuDto();

				this.kyaDtoFor.setKyaDaiName(this.kyaDaiName);			//担当者ユーザー名
				this.kyaDtoFor.setKyaDaiMail(this.kyaDaiMail);			//担当者メールアドレス
				this.kyaDtoFor.setKyaDaiTel1(this.kyaDaiTel1);			//担当者電話番号(市外局番)
//				this.kyaDtoFor.setKyaDaiTel2(this.kyaDaiTel2);			//担当者電話番号(市内局番)
//				this.kyaDtoFor.setKyaDaiTel3(this.kyaDaiTel3);			//担当者電話番号(加入者番号)
				this.kyaDtoFor.setKyaDaiMTel1(this.kyaDaiMTel1);		//担当者携帯電話番号(0から3桁)
//				this.kyaDtoFor.setKyaDaiMTel2(this.kyaDaiMTel2);		//担当者携帯電話番号(4から7桁)
//				this.kyaDtoFor.setKyaDaiMTel3(this.kyaDaiMTel3);		//担当者携帯電話番号(8から11桁)
				this.kyaDtoFor.setKyaDaiAge(this.kyaDaiAge);			//担当者年齢
				this.kyaDtoFor.setKyaDaiYaku(this.kyaDaiYaku);			//担当者役職
				this.kyaDtoFor.setKyaDaiBikou(this.kyaDaiBikou);		//担当者備考
				this.kyaDtoFor.setKyaDaiSex(this.kyaDaiSex);			//担当者性別コード
				this.kyaDtoFor.setKyaDaiRegDate(this.kyaDaiRegDate);	//担当者登録日付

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

				if(GrStr.isBlank(this.kyaDaiName)){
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

				if(GrStr.isBlank(this.kyaDaiName)){
					return true;
				}else{
					return false;
				}
			}

	}


