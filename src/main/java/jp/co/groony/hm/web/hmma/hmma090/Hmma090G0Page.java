/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;



import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.BeautyDiagnosisTitleDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.web.hmma.logic.KarteLogic;

/**
 * Beauty診断タイトルのメンテナンス
 * @author T.Ohuchi
 *
 */
public class Hmma090G0Page extends Hmma090Page {

	/*----------------------------------------------*/
	/* 画面入力項目									*/
	/*----------------------------------------------*/

	/**
	 * 選択肢
	 */
	@PageScope
	public List<FormListDto> tenpoGroupItems;
	/**
	 * 店舗コード
	 */
	@Required(target="doInsert")
	@PageScope
	public Integer tenpoGroup;

	/**
	 * 所属店舗
	 */
	@PageScope
	public String tenpoGroupName;

	/**
	 * 順序（追加用）
	 */
	@Required(target="doInsert")
	@NumberLength(integralMax=9, target="doInsert")
	@PageScope
	public Integer dispOrderForIns;
	/**
	 * Beauty診断タイトル名（追加用）
	 */
	@Required(target="doInsert")
	@Length(maximum=30, target="doInsert")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doInsert")
	@PageScope
	public String titleNameForIns;

	/**
	 * Beauty診断タイトルリスト項目コード（追加用）
	 */
	@Required(target="doInsert")
	@PageScope
	public Integer titleCategoryCd;

	/**
	 * Beauty診断タイトル表示区分　表示する/表示しない（追加用）
	 */
	@Required(target="doInsert")
	@PageScope
	public String titleNameUseKbnForIns;

	/**
	 * Beauty診断タイトル 表示する/表示しない（追加用）
	 */
	@PageScope
	public boolean kobetuTitleDspKbnForIns;

	/**
	 * Beauty診断タイトル カタログ使用する/使用しない（追加用）
	 */
	@Required(target="doInsert")
	@PageScope
	public String titleCatalogKbnForIns;

	/**
	 * Beauty診断タイトル カタログ使用する/使用しない（追加用）
	 */
	@PageScope
	public boolean kobetuTitleCatalogKbnForIns;

	/**
	 * Beauty診断回答区分、0:単一回答、1:複数回答、2:自由回答（追加用）
	 */
	@Required(target="doInsert")
	@PageScope
	public String titleKbnForIns;

	/**
	 *  Beauty診断タイトルリストインデックス
	 */
	@SubapplicationScope
	public int beautyDiagnosisTitleDtoIndex;

////一覧/////
	/**
	 * 店舗名
	 */
	@PageScope
	public String ofName;

	/**
	 * 店舗コード
	 */
	@PageScope
	public Integer officeCd;

	/**
	 * Beauty診断タイトルリスト項目（タイトル名）
	 */
	@Required(target="doUpdate")
	@Length(maximum=30, target="doUpdate")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doUpdate")
	@PageScope
	public String titleCategoryName;
	/**
	 * Beauty診断タイトルリスト項目（順序）
	 */
	@Required(target="doUpdate")
	@NumberLength(integralMax=9, target="doUpdate")
	@PageScope
	public Integer titleDspOrder;

	/**
	 *  Beauty診断タイトル 表示する/表示しない（一覧用）
	 */
	@Required(target="doUpdate")
	@PageScope
	public boolean dspUseKbn;

	/**
	 * Beauty診断タイトルリスト項目（回答区分、0:単一回答、1:複数回答、2:自由回答）
	 */
	@Required(target="doUpdate")
	@PageScope
	public String titleKbn;

	/**
	 *  カタログ 使用する/使用しない（一覧用）
	 */
	@Required(target="doUpdate")
	@PageScope
	public String titleCatalogKbn;

	@PageScope
	public boolean catalogNameUseKbn;

	/**
	 * Beauty診断タイトルリスト
	 */
	@SubapplicationScope
	public List<BeautyDiagnosisTitleDto> beautyDiagnosisTitleDtoItems;

	public String[]  beautyDiagnosisTitleDto;


	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面保持項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* 画面制御項目									*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma090G0Logic hmma090G0Logic;

	/**
	 * 電子カルテ用共通ロジック
	 */
	public transient KarteLogic karteLogic;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/
	/**
	 * @return
	 * @throws Exception
	 */
	public Class<?> initialize() throws Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//所属店舗グループ設定
		this.syozokuTenpoGroupName =
			this.hmma090G0Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		//有効機能の取得
		if (appFunctionCds == null) {
			appFunctionCds = hmma090G0Logic.getAppFunctionCdArray(this.getHansokuUserDto().getCompanyCd());
		}

		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		//所属店舗グループ設定
		this.syozokuTenpoGroupName =
			this.hmma090G0Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		//店舗の設定
		if (this.tenpoGroupItems == null) {
			this.tenpoGroupItems = this.karteLogic.getServiceTenpoGroupLis(
					this.hansokuUserDto.getCompanyCd(),
					this.hansokuUserDto.getTenpoGroupNo(), HmConst.SERVICE_CD_TABLET);
		}

		this.titleKbnForIns = HmConst.BEAUTY_DETAILS_TITLEKBN_SINGLE;

		//Beauty診断タイトルリストの取得
		this.beautyDiagnosisTitleDtoItems = this.hmma090G0Logic.getBeautyDiagnosisTitleDtoList(this.getHansokuUserDto().getCompanyCd());

		return null;
	}

	/**
	 * @return
	 */
	public Class<?> prerender() {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		//権限設定
		this.setAuthority();

		//Beauty診断タイトルリストの取得
		this.beautyDiagnosisTitleDtoItems = this.hmma090G0Logic.getBeautyDiagnosisTitleDtoList(this.getHansokuUserDto().getCompanyCd());

		if( null != this.beautyDiagnosisTitleDtoItems && 0 < this.beautyDiagnosisTitleDtoItems.size()){
			for(BeautyDiagnosisTitleDto beautyDiagnosisTitleDto : this.beautyDiagnosisTitleDtoItems){
				//項目表示区分
				if(beautyDiagnosisTitleDto.isDspUseKbn()){
					// 項目表示区分 表示する：1
					beautyDiagnosisTitleDto.setDspKbn(HmConst.BEAUTY_TITLE_USEKBN_01);
				}else{
					// 項目表示区分 表示しない:0
					beautyDiagnosisTitleDto.setDspKbn(HmConst.BEAUTY_TITLE_USEKBN_00);
				}
				//カタログ使用区分
				if(beautyDiagnosisTitleDto.isCatalogNameUseKbn()){
					// 使用する：1
					beautyDiagnosisTitleDto.setTitleCatalogKbn(HmConst.BEAUTY_TITLE_USEKBN_01) ;
				}else{
					// 使用しない:0
					beautyDiagnosisTitleDto.setTitleCatalogKbn(HmConst.BEAUTY_TITLE_USEKBN_00) ;
				}
			}
		}

		return null;
	}

	/**
	 * 設定
	 *
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties="")
	public Class<?> doHmma090G1() {

		if( null == this.beautyDiagnosisTitleDtoItems.get( beautyDiagnosisTitleDtoIndex ) ) {
			return null;
		}
		BeautyDiagnosisTitleDto beautyDiagnosisTitle =
			this.beautyDiagnosisTitleDtoItems.get( beautyDiagnosisTitleDtoIndex );

		this.officeCd = beautyDiagnosisTitle.getOfficeCd();
		this.ofName = beautyDiagnosisTitle.getOfName();
		this.titleNameUseKbnForIns = "0";

		return Hmma090G1Page.class;
	}

	/**
	 * 編集ボタンのオンクリックイベント
	 * @return
	 */
	public String getdoHmma090G1LinkOnclick() {

		return 	"linkSubmit('includeChildBody:hmma090G0Form:beautyDiagnosisTitleDtoItems:" + this.beautyDiagnosisTitleDtoIndex + ":doHmma090G1');";

	}

	/**
	 * 追加
	 */
	public Class<?> doInsert(){

		// 最大件数チェック(カタログ使用有りデータは、４タイトルまで)
		Integer titleCnt =  this.hmma090G0Logic.beautyDiagnosisTitleDao.selectByCount(this.getHansokuUserDto().getCompanyCd(),this.officeCd );

		//カタログ使用区分
		if(this.kobetuTitleCatalogKbnForIns){
			if( 4 <= titleCnt){
				Object[] args = { "４件"};
				throw new SRuntimeException( "Iapp1956", args );
			}
		}

		//項目表示区分
		if(this.kobetuTitleDspKbnForIns){
			// 項目表示区分 表示する：1
			this.titleNameUseKbnForIns = HmConst.BEAUTY_TITLE_USEKBN_01 ;
		}else{
			// 項目表示区分 表示しない:0
			this.titleNameUseKbnForIns = HmConst.BEAUTY_TITLE_USEKBN_00 ;
		}

		//カタログ使用区分
		if(this.kobetuTitleCatalogKbnForIns){
			// 使用する：1
			this.titleCatalogKbnForIns = HmConst.BEAUTY_TITLE_USEKBN_01 ;
		}else{
			// 使用しない:0
			this.titleCatalogKbnForIns = HmConst.BEAUTY_TITLE_USEKBN_00 ;
		}


		for(BeautyDiagnosisTitleDto beautyDiagnosisTitleDto : this.beautyDiagnosisTitleDtoItems){

			// データ　チェック
			Integer countData = this.hmma090G0Logic.beautyDiagnosisTitleDao.selectByTitleCount(
					beautyDiagnosisTitleDto.getCompanyCd(), beautyDiagnosisTitleDto.getOfficeCd(),
					this.dispOrderForIns );

			if(0 < countData){
				Object[] args = { "重複した表示順のBeauty診断タイトル情報は追加"};
				throw new SRuntimeException( "Wapp1916", args );
			}
		}

		//登録
		this.hmma090G0Logic.insBeautyDiagnosisTitle(this);

		FacesMessageUtil.addInfoMessage("Iapp1943"); // [Beauty診断タイトル情報を追加しました]

		//入力領域のクリア
		this.dispOrderForIns = null;
		this.titleNameForIns = null;
		this.titleKbnForIns = HmConst.BEAUTY_DETAILS_TITLEKBN_SINGLE;

		return null;
	}

	/**
	 * 更新
	 * @return
	 */
	public Class<?> doUpdate() {


		//既存Beauty診断タイトル情報を取得
		List<BeautyDiagnosisTitleDto> wkBeautyDiagnosisTitleItems = this.hmma090G0Logic.getBeautyDiagnosisTitleDtoList(this.getHansokuUserDto().getCompanyCd());

		//変更されている場合のみ更新
		if(null != wkBeautyDiagnosisTitleItems){
			for(BeautyDiagnosisTitleDto wkBeautyDiagnosisTitleDto : wkBeautyDiagnosisTitleItems){

				for(BeautyDiagnosisTitleDto beautyDiagnosisTitleDto : this.beautyDiagnosisTitleDtoItems){

					if( wkBeautyDiagnosisTitleDto.getCompanyCd().equals(beautyDiagnosisTitleDto.getCompanyCd()) &&
						wkBeautyDiagnosisTitleDto.getOfficeCd().equals(beautyDiagnosisTitleDto.getOfficeCd()) &&
						wkBeautyDiagnosisTitleDto.getTitleCategoryCd().equals(beautyDiagnosisTitleDto.getTitleCategoryCd()) &&
						(!wkBeautyDiagnosisTitleDto.getTitleCategoryName().equals(beautyDiagnosisTitleDto.getTitleCategoryName()) ||
						 !wkBeautyDiagnosisTitleDto.getTitleDspOrder().equals(beautyDiagnosisTitleDto.getTitleDspOrder()) ||
						  wkBeautyDiagnosisTitleDto.isDspUseKbn() != beautyDiagnosisTitleDto.isDspUseKbn()||
						  wkBeautyDiagnosisTitleDto.isCatalogNameUseKbn() != beautyDiagnosisTitleDto.isCatalogNameUseKbn() ||
						  !wkBeautyDiagnosisTitleDto.getTitleKbn().equals(beautyDiagnosisTitleDto.getTitleKbn()))
					){

						// 同一表示順データ　チェック
						if( !wkBeautyDiagnosisTitleDto.getTitleDspOrder().equals(beautyDiagnosisTitleDto.getTitleDspOrder()) ){
							Integer countData = this.hmma090G0Logic.beautyDiagnosisTitleDao.selectByTitleCount(
									beautyDiagnosisTitleDto.getCompanyCd(), beautyDiagnosisTitleDto.getOfficeCd(),
									beautyDiagnosisTitleDto.getTitleDspOrder() );
							if(0 < countData){
								Object[] args = { "重複した表示順のBeauty診断タイトル情報は変更"};
								throw new SRuntimeException( "Wapp1916", args );
							}
						}

						//カタログ使用区分
						if(beautyDiagnosisTitleDto.isCatalogNameUseKbn()){
							// 最大件数チェック(カタログ使用有りデータは、４タイトルまで)
							Integer titleCnt =  this.hmma090G0Logic.beautyDiagnosisTitleDao.selectByCount(this.getHansokuUserDto().getCompanyCd(),this.officeCd );

							//カタログ使用区分
							if( 4 <= titleCnt){
								Object[] args = { "４件"};
								throw new SRuntimeException( "Iapp1956", args );
							}
						}

						//項目表示区分
						if(beautyDiagnosisTitleDto.isDspUseKbn()){
							// 項目表示区分 表示する：1
							beautyDiagnosisTitleDto.setDspKbn(HmConst.BEAUTY_TITLE_USEKBN_01);
						}else{
							// 項目表示区分 表示しない:0
							beautyDiagnosisTitleDto.setDspKbn(HmConst.BEAUTY_TITLE_USEKBN_00);
						}
						//カタログ使用区分
						if(beautyDiagnosisTitleDto.isCatalogNameUseKbn()){
							// 使用する：1
							beautyDiagnosisTitleDto.setTitleCatalogKbn(HmConst.BEAUTY_TITLE_USEKBN_01) ;
						}else{
							// 使用しない:0
							beautyDiagnosisTitleDto.setTitleCatalogKbn(HmConst.BEAUTY_TITLE_USEKBN_00) ;
						}

						//更新
						this.hmma090G0Logic.updBeautyDiagnosisTitle(beautyDiagnosisTitleDto,this.getHansokuUserDto().getHaUserId());
					}
				}
			}
		}

		FacesMessageUtil.addInfoMessage("Iapp1948"); // [Beauty診断タイトル情報を保存しました]

		return null;

	}

	/**
	 * 削除
	 * @return
	 */
	public Class<?> doDelete() {

		//Beauty診断タイトル情報削除時、Beauty診断項目情報存在チェック
		// データ　チェック
		Integer countData = this.hmma090G0Logic.beautyDiagnosisTitleDao.selectBydetailsCount(
				this.beautyDiagnosisTitleDtoItems.get(this.beautyDiagnosisTitleDtoIndex).getCompanyCd(),
				this.beautyDiagnosisTitleDtoItems.get(this.beautyDiagnosisTitleDtoIndex).getOfficeCd(),
				this.beautyDiagnosisTitleDtoItems.get(this.beautyDiagnosisTitleDtoIndex).getTitleCategoryCd() );

		if(0 < countData){
			Object[] args = { ""};
			throw new SRuntimeException( "Wapp1917", args ); //[削除できません。Beauty診断項目情報が登録されています。]
		}

		//削除
		this.hmma090G0Logic.delBeautyDiagnosisTitle(this.beautyDiagnosisTitleDtoItems.get(this.beautyDiagnosisTitleDtoIndex));
		FacesMessageUtil.addInfoMessage("Iapp1944"); // [Beauty診断タイトル情報を削除しました]

		return null;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){

	}

	/*----------------------------------------------*/
	/* ページ遷移メソッド							*/
	/*----------------------------------------------*/

	/*----------------------------------------------*/
	/* ダイナミックプロパティ						*/
	/*----------------------------------------------*/

	/**
	 * Itemsの削除ボタンのonclickイベント
	 * @return
	 */
	public String getTitleTypeDelLinkOnclick(){
		return "linktitleTypeDelRow('"+ this.beautyDiagnosisTitleDtoIndex +"');";
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getSgrowStyleClass() {

		String ret = HmConst.CLASS_CELL_RIGHT;

		//奇数行
		if((beautyDiagnosisTitleDtoIndex + 1) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

		ret += "sgrow ";

		return ret;
	}

	/**
	 * 空サブミット用のダミー
	 * @return
	 */
	public Class<?> doReflesh() {
		return null;
	}

	/*----------------------------------------------*/
	/* プロパティ									*/
	/*----------------------------------------------*/
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){

		return HmConst.HMMA_LAYOUT_HTML;
	}

}
