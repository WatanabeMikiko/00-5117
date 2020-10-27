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
 * 顧客管理－決裁登録ウインドウ（インライン） ページ
 * @author matuda
 *
 */
public class Hmma01754Page extends Hmma017Page {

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
		 * 決裁者名
		 */
		@SubapplicationScope
		@Required(target="doInsert")
		@Length(maximum=100, target="doInsert")
		@RegularExpression( messageId="Eapp0009",pattern = "^[ 　]*[^ -~｡-ﾟ]*[ 　]*$", target="doInsert")
		public String kyaKetName;
		/**
		 * 決裁者メールアドレス
		 */
		@SubapplicationScope
		@Email(target="doInsert", pattern=HmConst.EMAIL_VALIDATOR_PATTERN)
		@Length(maximum=100, target="doInsert")
		public String kyaKetMail;
		/**
		 * 決裁者電話番号(市外局番)
		 */
		@SubapplicationScope
		@Length(maximum=30, target="doInsert")
		@RegularExpression(messageId="Eapp0007",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU  , target="doInsert")
		public String kyaKetTel1;
//		/**
//		 * 決裁者電話番号(市内局番)
//		 */
//		@SubapplicationScope
//		@Length(maximum=4, target="doInsert")
//		@RegularExpression(messageId="Eapp0007",pattern = "[0-9]+" , target="doInsert")
//		public String kyaKetTel2;
//		/**
//		 * 決裁者電話番号(加入者番号)
//		 */
//		@SubapplicationScope
//		@Length(maximum=4, target="doInsert")
//		@RegularExpression(messageId="Eapp0007",pattern = "[0-9]+" , target="doInsert")
//		public String kyaKetTel3;
		/**
		 * 決裁者携帯電話番号(0から3桁)
		 */
		@SubapplicationScope
		@Length(maximum=30, target="doInsert")
		@RegularExpression(messageId="Eapp0008",pattern = HmConst.PATTERN_HANKAKU_EISUJI_KIGOU  , target="doInsert")
		public String kyaKetMTel1;
//		/**
//		 * 決裁者携帯電話番号(4から7桁)
//		 */
//		@SubapplicationScope
//		@Length(maximum=4, target="doInsert")
//		@RegularExpression(messageId="Eapp0008",pattern = "[0-9]+" , target="doInsert")
//		public String kyaKetMTel2;
//		/**
//		 * 決裁者携帯電話番号(8から11桁)
//		 */
//		@SubapplicationScope
//		@Length(maximum=4, target="doInsert")
//		@RegularExpression(messageId="Eapp0008",pattern = "[0-9]+" , target="doInsert")
//		public String kyaKetMTel3;
		/**
		 * 決裁者年齢
		 */
		@SubapplicationScope
		@NumberLength(integralMax=3, target="doInsert")
		public Integer kyaKetAge;
		/**
		 * 決裁者性別コード
		 */
		@SubapplicationScope
		public String kyaKetSex;
		/**
		 * 決裁者部署名
		 */
		@SubapplicationScope
		@Length(maximum=100, target="doInsert")
		public String kyaKetBsyo;
		/**
		 * 決裁者部課名
		 */
		@SubapplicationScope
		@Length(maximum=100, target="doInsert")
		public String kyaKetBuka;
		/**
		 * 決裁者役職
		 */
		@SubapplicationScope
		@Length(maximum=100, target="doInsert")
		public String kyaKetYaku;
		/**
		 * 備考(決裁者)
		 */
		@SubapplicationScope
		@Length(maximum=1000, target="doInsert")
		public String kyaKetBikou;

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
		public List kyaKetSexItems;
		/**
		 * 決裁者編集画面保持：決裁者登録日付
		 */
		@SubapplicationScope
		@TimestampConverter(pattern="yyyy/MM/dd")
		public Date kyaKetRegDate;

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
				this.kyaKetSexItems =
					this.hmCommonLogic.getFormList(null, HmConst.HCD_SEX_CD);

				//決裁項目セット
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

				this.kyaKetName = kyaDto.getKyaKetName();		//決裁者ユーザー名
				this.kyaKetMail = kyaDto.getKyaKetMail();		//決裁者メールアドレス
				this.kyaKetTel1 = kyaDto.getKyaKetTel1();		//決裁者電話番号(市外局番)
//				this.kyaKetTel2 = kyaDto.getKyaKetTel2();		//決裁者電話番号(市内局番)
//				this.kyaKetTel3 = kyaDto.getKyaKetTel3();		//決裁者電話番号(加入者番号)
				this.kyaKetMTel1 = kyaDto.getKyaKetMTel1();		//決裁者携帯電話番号(0から3桁)
//				this.kyaKetMTel2 = kyaDto.getKyaKetMTel2();		//決裁者携帯電話番号(4から7桁)
//				this.kyaKetMTel3 = kyaDto.getKyaKetMTel3();		//決裁者携帯電話番号(8から11桁)
				this.kyaKetAge = kyaDto.getKyaKetAge();			//決裁者年齢
				this.kyaKetBsyo = kyaDto.getKyaKetBsyo();		//決裁者部署
				this.kyaKetBuka = kyaDto.getKyaKetBuka();		//決裁者部課
				this.kyaKetYaku = kyaDto.getKyaKetYaku();		//決裁者役職
				this.kyaKetBikou = kyaDto.getKyaKetBikou();		//決裁者備考
				this.kyaKetSex = kyaDto.getKyaKetSex();			//決裁者性別コード
				this.kyaKetRegDate = kyaDto.getKyaKetRegDate();//決裁者登録日付

			}

			/**
			 * ページ情報をテーブルDTOに設定する()
			 */
			public void setDto(){

				if( null == this.kyaDtoFor )this.kyaDtoFor = new KokyakuDto();

				this.kyaDtoFor.setKyaKetName(this.kyaKetName);			//決裁者ユーザー名
				this.kyaDtoFor.setKyaKetMail(this.kyaKetMail);			//決裁者メールアドレス
				this.kyaDtoFor.setKyaKetTel1(this.kyaKetTel1);			//決裁者電話番号(市外局番)
//				this.kyaDtoFor.setKyaKetTel2(this.kyaKetTel2);			//決裁者電話番号(市内局番)
//				this.kyaDtoFor.setKyaKetTel3(this.kyaKetTel3);			//決裁者電話番号(加入者番号)
				this.kyaDtoFor.setKyaKetMTel1(this.kyaKetMTel1);		//決裁者携帯電話番号(0から3桁)
//				this.kyaDtoFor.setKyaKetMTel2(this.kyaKetMTel2);		//決裁者携帯電話番号(4から7桁)
//				this.kyaDtoFor.setKyaKetMTel3(this.kyaKetMTel3);		//決裁者携帯電話番号(8から11桁)
				this.kyaDtoFor.setKyaKetAge(this.kyaKetAge);			//決裁者年齢
				this.kyaDtoFor.setKyaKetBsyo(this.kyaKetBsyo);			//決裁者部署
				this.kyaDtoFor.setKyaKetBuka(this.kyaKetBuka);			//決裁者部課
				this.kyaDtoFor.setKyaKetYaku(this.kyaKetYaku);			//決裁者役職
				this.kyaDtoFor.setKyaKetBikou(this.kyaKetBikou);		//決裁者備考
				this.kyaDtoFor.setKyaKetSex(this.kyaKetSex);			//決裁者性別コード
				this.kyaDtoFor.setKyaKetRegDate(this.kyaKetRegDate);	//決裁者登録日付

			}

			/**
			 * 編集前ボタン
			 * @return
			 */
			public Class doFarst(){

				//顧客データ取得
				KokyakuDto kyaDto = this.hmma01751Logic.getKokyakuData(this.getHansokuUserDto().getCompanyCd(), this.kokyakuCd, this.upDateFlg);
				//決裁項目セット
				this.setPageInfo( kyaDto );

				return null;

			}

			/**
			 * 決裁者の削除
			 * @return
			 */
			public Class doDelete() {

				//決裁項目セット(新規顧客Dto)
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

				if(GrStr.isBlank(this.kyaKetName)){
					return true;
				}else{
					return false;
				}
			}

			/**
			 * 登録ボタンのダイナミックプロパティ
			 * @return
			 */
			public boolean getDoInsertDisabledLink(){

				if(GrStr.isBlank(this.kyaKetName)){
					return true;
				}else{
					return false;
				}
			}

	}


