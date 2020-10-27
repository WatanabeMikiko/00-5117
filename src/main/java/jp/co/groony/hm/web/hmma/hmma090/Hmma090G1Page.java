package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;
import java.util.Map;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.BeautyDiagnosisDetailsDto;
import jp.co.groony.hm.dto.BeautyDiagnosisTitleDto;
import jp.co.groony.hm.dto.FormListDto;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * Beauty診断項目　設定
 * @author T.Ohuchi
 */
public class Hmma090G1Page extends Hmma090Page{


/*-----------------------------------------------*/
/*-画面入力項目									-*/
/*-----------------------------------------------*/

	/**
	 * 選択肢
	 */
	@PageScope
	public List<FormListDto> tenpoGroupItems;
	/**
	 * 店舗コード
	 */
	@PageScope
	public Integer tenpoGroup;

	/**
	 * 店舗名
	 */
	@PageScope
	public String ofNameForDsp;

	/**
	 * Beauty診断タイトル名
	 */
	@PageScope
	public String titleNameForDsp;

	/**
	 * Beauty診断タイトルリスト項目（タイトル（大項目）コード）
	 */
	@PageScope
	public Integer titleCategoryCd;


	/**
	 * 順序（追加用）
	 */
	@Required(target="doInsert")
	@NumberLength(integralMax=9, target="doInsert")
	@PageScope
	public Integer dispOrderForIns;

	/**
	 * Beauty診断項目名（追加用）
	 */
	@Required(target="doInsert")
	@Length(maximum=100, target="doInsert")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doInsert")
	@PageScope

	public String detailsNameForIns;

	/**
	 * Beauty診断項目コード（追加用）
	 */
	@Required(target="doInsert")
	@PageScope
	public Integer detailsCategoryCd;

	/**
	 * Beauty診断項目表示区分　表示する/表示しない（追加用）
	 */
	@Required(target="doInsert")
	@PageScope
	public String detailsNameUseKbnForIns;

	/**
	 * Beauty診断項目 表示する/表示しない（追加用）
	 */
	@PageScope
	public boolean kobetuDetailsDspKbnForIns;

	/**
	 *  Beauty診断項目リストインデックス
	 */
	@PageScope
	public int beautyDiagnosisDetailsDtoIndex;


	/**
	 *  サムネイル画像　カテゴリ
	 */
//	@PageScope
	public String[] optionCategory;
	public List<Map> optionCategoryItems;
	/**
	 *  サムネイル画像　カテゴリインデックス
	 */
	@PageScope
	public int optionCategoryIndex;


////一覧/////
	/**
	 * 店舗名:一覧
	 */
	@PageScope
	public String ofName;

	/**
	 * 店舗コード
	 */
	@PageScope
	public Integer officeCd;

	/**
	 * Beauty診断タイトルリスト項目（タイトル名:一覧）
	 */
	@PageScope
	public String titleCategoryName;

	/**
	 * Beauty診断項目（順序:一覧）
	 */
	@Required(target="doUpdate")
	@NumberLength(integralMax=9, target="doUpdate")
	@PageScope
	public Integer detailsDspOrder;

	/**
	 * Beauty診断項目（項目名:一覧）
	 */
	@Required(target="doUpdate")
	@Length(maximum=100, target="doUpdate")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doUpdate")
	@PageScope
	public String detailsCategoryName;

	/**
	 *  Beauty診断項目 表示する/表示しない（一覧用）
	 */
	@Required(target="doUpdate")
	@PageScope
	public String detailsDspKbn;

	@PageScope
	public boolean detailsNameUseKbn;

	/**
	 * Beauty診断項目リスト
	 */
	@PageScope
	public List<BeautyDiagnosisDetailsDto> beautyDiagnosisDetailsDtoItems;

	public String[] beautyDiagnosisDetailsDto;


	/**
	 * Beauty診断タイトルリスト
	 */
	@SubapplicationScope
	public List<BeautyDiagnosisTitleDto> beautyDiagnosisTitleDtoItems;

	/**
	 * Beauty診断タイトルリスト インデックス
	 */
	@SubapplicationScope
	public int beautyDiagnosisTitleDtoIndex;

/*-----------------------------------------------*/
/*-画面メンバ									-*/
/*-----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma090G1";

	/**
	 * 画面ロジック
	 */
	public  Hmma090G1Logic hmma090G1Logic;

/*-----------------------------------------------*/
/*-メソッド										-*/
/*-----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() throws Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		//所属店舗グループ設定
		this.syozokuTenpoGroupName =
			this.hmma090G1Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		//店舗の設定
		if (this.tenpoGroupItems == null) {
			this.tenpoGroupItems = this.tenpoGroupLogic.getTenpoGroupLis(
					this.hansokuUserDto.getCompanyCd(),
					this.hansokuUserDto.getHaUserId(), false, false, true);
		}

		//編集対象のBeauty診断タイトルリストからBeauty診断項目情報を取得する
		if( null != this.beautyDiagnosisTitleDtoItems && 0 < this.beautyDiagnosisTitleDtoItems.size()){
			int idx = this.beautyDiagnosisTitleDtoIndex;
			if(0 <= idx){
				this.officeCd = this.beautyDiagnosisTitleDtoItems.get(idx).getOfficeCd();
				this.titleCategoryCd = this.beautyDiagnosisTitleDtoItems.get(idx).getTitleCategoryCd();
				Integer datcnt = this.hmma090G1Logic.getSelectBydetailsCount(this.getHansokuUserDto().getCompanyCd(),this.officeCd, this.titleCategoryCd);

				if(0 < datcnt){
					this.beautyDiagnosisDetailsDtoItems = this.hmma090G1Logic.getBeautyDiagnosisDetailsDtoList(this.getHansokuUserDto().getCompanyCd(),this.officeCd, this.titleCategoryCd );
				}
			}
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
		//権限設定
		this.setAuthority();

		//Beauty診断項目リストの取得
		//編集対象のBeauty診断タイトルリストからBeauty診断項目情報を取得する
		if( null != this.beautyDiagnosisTitleDtoItems && 0 < this.beautyDiagnosisTitleDtoItems.size()){
			int idx = this.beautyDiagnosisTitleDtoIndex;
			this.detailsNameForIns = "";
			this.detailsNameUseKbnForIns = "0";
			if(0 <= idx){
				// 追加項目初期値
				this.ofNameForDsp =  this.beautyDiagnosisTitleDtoItems.get(idx).getOfName();
				this.titleNameForDsp =  this.beautyDiagnosisTitleDtoItems.get(idx).getTitleCategoryName();

				// 一覧項目初期値
				this.officeCd = this.beautyDiagnosisTitleDtoItems.get(idx).getOfficeCd();
				this.titleCategoryCd = this.beautyDiagnosisTitleDtoItems.get(idx).getTitleCategoryCd();
				Integer datcnt = this.hmma090G1Logic.getSelectBydetailsCount(this.getHansokuUserDto().getCompanyCd(),this.officeCd, this.titleCategoryCd );

				if(0 < datcnt){
					this.beautyDiagnosisDetailsDtoItems = this.hmma090G1Logic.getBeautyDiagnosisDetailsDtoList(this.getHansokuUserDto().getCompanyCd(),this.officeCd , this.titleCategoryCd );
				}else{
					this.beautyDiagnosisDetailsDtoItems = null;
				}
			}else{
				//データがない場合初期値を設定
				this.ofNameForDsp = null;
				this.titleNameForDsp = null;
			}
		}

		if( null != this.beautyDiagnosisDetailsDtoItems && 0 < this.beautyDiagnosisDetailsDtoItems.size()){
			for(BeautyDiagnosisDetailsDto wkbeautyDiagnosisDetailsDto : this.beautyDiagnosisDetailsDtoItems){
				this.ofName =  wkbeautyDiagnosisDetailsDto.getOfName();
				this.titleCategoryName = wkbeautyDiagnosisDetailsDto.getTitleCategoryName();
				this.detailsDspOrder = wkbeautyDiagnosisDetailsDto.getDetailsDspOrder();
				this.detailsCategoryName = wkbeautyDiagnosisDetailsDto.getDetailsCategoryName();
				this.detailsNameUseKbnForIns = "0";

				//項目表示区分
				if(wkbeautyDiagnosisDetailsDto.isDetailsNameUseKbn()){
					// 項目表示区分 表示する：1
					wkbeautyDiagnosisDetailsDto.setDetailsDspKbn(HmConst.BEAUTY_DETAILS_USEKBN_01);
				}else{
					// 項目表示区分 表示しない:0
					wkbeautyDiagnosisDetailsDto.setDetailsDspKbn(HmConst.BEAUTY_DETAILS_USEKBN_00);
				}
			}
		}

		return null;
	}

	/**
	 * 追加
	 */
	public Class doInsert(){

		//登録
		if(null != this.titleCategoryCd ){
			//項目表示区分
			if(this.kobetuDetailsDspKbnForIns){
				// 項目表示区分 表示する：1
				this.detailsNameUseKbnForIns = HmConst.BEAUTY_DETAILS_USEKBN_01 ;
			}else{
				// 項目表示区分 表示しない:0
				this.detailsNameUseKbnForIns = HmConst.BEAUTY_DETAILS_USEKBN_00 ;
			}

			for(BeautyDiagnosisDetailsDto beautyDiagnosisDetailsDto : this.beautyDiagnosisDetailsDtoItems){

				// データ　チェック
				Integer countData = this.hmma090G1Logic.getSelectBydetailsUpdateCount(beautyDiagnosisDetailsDto.getCompanyCd(), beautyDiagnosisDetailsDto.getOfficeCd(),
						                                                              beautyDiagnosisDetailsDto.getTitleCategoryCd(), beautyDiagnosisDetailsDto.getDetailsCategoryCd(),
						                                                              this.dispOrderForIns );
				if(0 < countData){
					Object[] args = { "重複した表示順のBeauty診断項目情報は追加"};
					throw new SRuntimeException( "Wapp1916", args );
				}
			}

			this.hmma090G1Logic.insBeautyDiagnosisDetails(this);

			FacesMessageUtil.addInfoMessage("Iapp1946"); // [Beauty診断項目情報を追加しました]
		}

		//入力領域のクリア
		this.dispOrderForIns = null;
		this.detailsNameForIns = null;

		return null;
	}

	/**
	 * 更新
	 * @return
	 */
	public Class doUpdate() {


		//既存Beauty診断タイトル情報を取得
		List<BeautyDiagnosisDetailsDto> wkBeautyDiagnosisDetailsItems = this.hmma090G1Logic.getBeautyDiagnosisDetailsDtoList(this.getHansokuUserDto().getCompanyCd(),this.officeCd, this.titleCategoryCd);

		//変更されている場合のみ更新
		if(null != wkBeautyDiagnosisDetailsItems){
			for(BeautyDiagnosisDetailsDto wkBeautyDiagnosisDetailsDto : wkBeautyDiagnosisDetailsItems){
				for(BeautyDiagnosisDetailsDto beautyDiagnosisDetailsDto : this.beautyDiagnosisDetailsDtoItems){

					if( wkBeautyDiagnosisDetailsDto.getCompanyCd().equals(beautyDiagnosisDetailsDto.getCompanyCd()) &&
						wkBeautyDiagnosisDetailsDto.getOfficeCd().equals(beautyDiagnosisDetailsDto.getOfficeCd()) &&
						wkBeautyDiagnosisDetailsDto.getTitleCategoryCd().equals(beautyDiagnosisDetailsDto.getTitleCategoryCd()) &&
						wkBeautyDiagnosisDetailsDto.getDetailsCategoryCd().equals(beautyDiagnosisDetailsDto.getDetailsCategoryCd()) &&
						(!wkBeautyDiagnosisDetailsDto.getDetailsCategoryName().equals(beautyDiagnosisDetailsDto.getDetailsCategoryName()) ||
						 !wkBeautyDiagnosisDetailsDto.getDetailsDspOrder().equals(beautyDiagnosisDetailsDto.getDetailsDspOrder()) ||
						  wkBeautyDiagnosisDetailsDto.isDetailsNameUseKbn()!=beautyDiagnosisDetailsDto.isDetailsNameUseKbn()
						)
					){

						if( !wkBeautyDiagnosisDetailsDto.getDetailsDspOrder().equals(beautyDiagnosisDetailsDto.getDetailsDspOrder()) ) {
							//同一表示順存在チェック
							Integer countData = this.hmma090G1Logic.beautyDiagnosisDetailsDao.selectBydetailsUpCount(beautyDiagnosisDetailsDto.getCompanyCd(), beautyDiagnosisDetailsDto.getOfficeCd(),
									                                                                                     beautyDiagnosisDetailsDto.getTitleCategoryCd(), beautyDiagnosisDetailsDto.getDetailsDspOrder() );
							if(0 < countData){
								Object[] args = { "重複した表示順のBeauty診断項目情報は変更"};
								throw new SRuntimeException( "Wapp1916", args );
							}
						}

						//項目表示区分
						if(beautyDiagnosisDetailsDto.isDetailsNameUseKbn()){
							// 項目表示区分 表示する：1
							beautyDiagnosisDetailsDto.setDetailsDspKbn(HmConst.BEAUTY_DETAILS_USEKBN_01);
						}else{
							// 項目表示区分 表示しない:0
							beautyDiagnosisDetailsDto.setDetailsDspKbn(HmConst.BEAUTY_DETAILS_USEKBN_00);
						}

						//更新
						this.hmma090G1Logic.updBeautyDiagnosisDetails(beautyDiagnosisDetailsDto,this.getHansokuUserDto().getHaUserId());
					}
				}
			}
		}

		FacesMessageUtil.addInfoMessage("Iapp1945"); // [Beauty診断項目情報を保存しました]

		return null;

	}

	/**
	 * 削除
	 * @return
	 */
	public Class doDelete() {

		//削除
		this.hmma090G1Logic.delBeautyDiagnosisDetails(this.beautyDiagnosisDetailsDtoItems.get(this.beautyDiagnosisDetailsDtoIndex));
		FacesMessageUtil.addInfoMessage("Iapp1947"); // [Beauty診断項目情報を削除しました]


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
	public String getDetailsTypeDelLinkOnclick(){
		return "linkdetailsTypeDelRow('"+ this.beautyDiagnosisDetailsDtoIndex +"');";
	}

	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getSgrowStyleClass() {

		String ret = HmConst.CLASS_CELL_RIGHT;

		//奇数行
		if((beautyDiagnosisDetailsDtoIndex + 1) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

		return ret;
	}

	/**
	 * 空サブミット用のダミー
	 * @return
	 */
	public Class<?> doReflesh() {
		return null;
	}

	/*-----------------------------------------------*/
	/*-画面遷移										-*/
	/*-----------------------------------------------*/

	/**
	 * 戻る処理
	 */
	public Class<?> doHmma090G0() {

		return Hmma090G0Page.class;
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

}
