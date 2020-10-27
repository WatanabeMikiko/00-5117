package jp.co.groony.hm.web.hmma.hmma090;

import java.util.List;
import java.util.Map;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.BeautyContractDetailsDto;
import jp.co.groony.hm.dto.BeautyContractTitleDto;
import jp.co.groony.hm.dto.FormListDto;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Length;
import org.seasar.teeda.extension.annotation.validator.NumberLength;
import org.seasar.teeda.extension.annotation.validator.RegularExpression;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 条項　設定
 * @author T.Ohuchi
 */
public class Hmma090G6Page extends Hmma090Page{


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
	 * 条項名（追加用）
	 */
	@Required(target="doInsert")
	@Length(maximum=1000, target="doInsert")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doInsert")
	@PageScope
	public String detailsNameForIns;

	/**
	 * 条項項番（追加用）
	 */
	@Required(target="doInsert")
	@Length(maximum=30, target="doInsert")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doInsert")
	@PageScope
	public String detailsCategoryDspNoForIns;

	/**
	 * 条項コード（追加用）
	 */
	@Required(target="doInsert")
	@PageScope
	public Integer detailsCategoryCd;

	/**
	 * 条項表示区分　表示する/表示しない（追加用）
	 */
	@Required(target="doInsert")
	@PageScope
	public String detailsNameUseKbnForIns;

	/**
	 * 条項 表示する/表示しない（追加用）
	 */
	@PageScope
	public boolean kobetuDetailsDspKbnForIns;

	/**
	 *  条項リストインデックス
	 */
	@PageScope
	public int beautyContractDetailsDtoIndex;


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
	 * 条項（順序:一覧）
	 */
	@Required(target="doUpdate")
	@NumberLength(integralMax=9, target="doUpdate")
	@PageScope
	public Integer detailsDspOrder;

	/**
	 * 条項（項目名:一覧）
	 */
	@Required(target="doUpdate")
	@Length(maximum=1000, target="doUpdate")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doUpdate")
	@PageScope
	public String detailsCategoryName;

	/**
	 * 条項項番（項目名:一覧）
	 */
	@Required(target="doUpdate")
	@Length(maximum=100, target="doUpdate")
	@RegularExpression( messageId="Wapp0008",pattern = "[^｡-ﾟ]*", target="doUpdate")
	@PageScope
	public String detailsCategoryDspNo;

	/**
	 *  条項 表示する/表示しない（一覧用）
	 */
	@Required(target="doUpdate")
	@PageScope
	public String detailsDspKbn;

	@PageScope
	public boolean detailsNameUseKbn;

	/**
	 * 条項リスト
	 */
	@PageScope
	public List<BeautyContractDetailsDto> beautyContractDetailsDtoItems;

	public String[] beautyContractDetailsDto;


	/**
	 * Beauty診断タイトルリスト
	 */
	@SubapplicationScope
	public List<BeautyContractTitleDto> beautyContractTitleDtoItems;

	/**
	 * Beauty診断タイトルリスト インデックス
	 */
	@SubapplicationScope
	public int beautyContractTitleDtoIndex;

/*-----------------------------------------------*/
/*-画面メンバ									-*/
/*-----------------------------------------------*/
	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma090_hmma090G6";

	/**
	 * 画面ロジック
	 */
	public  Hmma090G6Logic hmma090G6Logic;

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
			this.hmma090G6Logic.getTenpoGroupName(this.getHansokuUserDto().getTenpoGroupNo());

		//店舗の設定
		if (this.tenpoGroupItems == null) {
			this.tenpoGroupItems = this.tenpoGroupLogic.getTenpoGroupLis(
					this.hansokuUserDto.getCompanyCd(),
					this.hansokuUserDto.getHaUserId(), false, false, true);
		}

		//編集対象のBeauty診断タイトルリストから条項情報を取得する
		if( null != this.beautyContractTitleDtoItems && 0 < this.beautyContractTitleDtoItems.size()){
			int idx = this.beautyContractTitleDtoIndex;
			if(0 <= idx){
				this.officeCd = this.beautyContractTitleDtoItems.get(idx).getOfficeCd();
				this.titleCategoryCd = this.beautyContractTitleDtoItems.get(idx).getTitleCategoryCd();
				Integer datcnt = this.hmma090G6Logic.getSelectBydetailsCount(this.getHansokuUserDto().getCompanyCd(),this.officeCd, this.titleCategoryCd);

				if(0 < datcnt){
					this.beautyContractDetailsDtoItems = this.hmma090G6Logic.getBeautyContractDetailsDtoList(this.getHansokuUserDto().getCompanyCd(),this.officeCd, this.titleCategoryCd );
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

		//条項リストの取得
		//編集対象のBeauty診断タイトルリストから条項情報を取得する
		if( null != this.beautyContractTitleDtoItems && 0 < this.beautyContractTitleDtoItems.size()){
			int idx = this.beautyContractTitleDtoIndex;
			this.detailsNameForIns = "";
			this.detailsCategoryDspNoForIns = "";
			this.detailsNameUseKbnForIns = "0";
			if(0 <= idx){
				// 追加項目初期値
				this.ofNameForDsp =  this.beautyContractTitleDtoItems.get(idx).getOfName();
				this.titleNameForDsp =  this.beautyContractTitleDtoItems.get(idx).getTitleCategoryName();

				// 一覧項目初期値
				this.officeCd = this.beautyContractTitleDtoItems.get(idx).getOfficeCd();
				this.titleCategoryCd = this.beautyContractTitleDtoItems.get(idx).getTitleCategoryCd();
				Integer datcnt = this.hmma090G6Logic.getSelectBydetailsCount(this.getHansokuUserDto().getCompanyCd(),this.officeCd, this.titleCategoryCd );

				if(0 < datcnt){
					this.beautyContractDetailsDtoItems = this.hmma090G6Logic.getBeautyContractDetailsDtoList(this.getHansokuUserDto().getCompanyCd(),this.officeCd , this.titleCategoryCd );
				}else{
					this.beautyContractDetailsDtoItems = null;
				}
			}else{
				//データがない場合初期値を設定
				this.ofNameForDsp = null;
				this.titleNameForDsp = null;
			}
		}

		if( null != this.beautyContractDetailsDtoItems && 0 < this.beautyContractDetailsDtoItems.size()){
			for(BeautyContractDetailsDto wkbeautyContractDetailsDto : this.beautyContractDetailsDtoItems){
				this.ofName =  wkbeautyContractDetailsDto.getOfName();
				this.titleCategoryName = wkbeautyContractDetailsDto.getTitleCategoryName();
				this.detailsDspOrder = wkbeautyContractDetailsDto.getDetailsDspOrder();
				this.detailsCategoryName = wkbeautyContractDetailsDto.getDetailsCategoryName();
				this.detailsNameUseKbnForIns = "0";

				//項目表示区分
				if(wkbeautyContractDetailsDto.isDetailsNameUseKbn()){
					// 項目表示区分 表示する：1
					wkbeautyContractDetailsDto.setDetailsDspKbn(Hmma090G6Logic.BEAUTY_DETAILS_USEKBN_01);
				}else{
					// 項目表示区分 表示しない:0
					wkbeautyContractDetailsDto.setDetailsDspKbn(Hmma090G6Logic.BEAUTY_DETAILS_USEKBN_00);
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
				this.detailsNameUseKbnForIns = Hmma090G6Logic.BEAUTY_DETAILS_USEKBN_01 ;
			}else{
				// 項目表示区分 表示しない:0
				this.detailsNameUseKbnForIns = Hmma090G6Logic.BEAUTY_DETAILS_USEKBN_00 ;
			}

//			for(BeautyContractDetailsDto beautyContractDetailsDto : this.beautyContractDetailsDtoItems){
//
//				// データ　チェック
//				Integer countData = this.hmma090G6Logic.getSelectBydetailsUpdateCount(beautyContractDetailsDto.getCompanyCd(), beautyContractDetailsDto.getOfficeCd(),
//						                                                              beautyContractDetailsDto.getTitleCategoryCd(), beautyContractDetailsDto.getDetailsCategoryCd(),
//						                                                              this.dispOrderForIns );
//				if(0 < countData){
//					Object[] args = { "重複した表示順の条項情報は追加"};
//					throw new SRuntimeException( "Wapp1916", args );
//				}
//			}

			this.hmma090G6Logic.insBeautyContractDetails(this);

			FacesMessageUtil.addInfoMessage("Iapp1961"); // [契約書　条項情報を追加しました]
		}

		//入力領域のクリア
		this.dispOrderForIns = null;
		this.detailsNameForIns = null;
		this.detailsCategoryDspNoForIns = null;

		return null;
	}

	/**
	 * 更新
	 * @return
	 */
	public Class doUpdate() {


		//既存Beauty診断タイトル情報を取得
		List<BeautyContractDetailsDto> wkBeautyContractDetailsItems = this.hmma090G6Logic.getBeautyContractDetailsDtoList(this.getHansokuUserDto().getCompanyCd(),this.officeCd, this.titleCategoryCd);

		//変更されている場合のみ更新
		if(null != wkBeautyContractDetailsItems){
			for(BeautyContractDetailsDto wkBeautyContractDetailsDto : wkBeautyContractDetailsItems){
				for(BeautyContractDetailsDto beautyContractDetailsDto : this.beautyContractDetailsDtoItems){

					if( wkBeautyContractDetailsDto.getCompanyCd().equals(beautyContractDetailsDto.getCompanyCd()) &&
						wkBeautyContractDetailsDto.getOfficeCd().equals(beautyContractDetailsDto.getOfficeCd()) &&
						wkBeautyContractDetailsDto.getTitleCategoryCd().equals(beautyContractDetailsDto.getTitleCategoryCd()) &&
						wkBeautyContractDetailsDto.getDetailsCategoryCd().equals(beautyContractDetailsDto.getDetailsCategoryCd()) &&
						(!wkBeautyContractDetailsDto.getDetailsCategoryName().equals(beautyContractDetailsDto.getDetailsCategoryName()) ||
						 !wkBeautyContractDetailsDto.getDetailsDspOrder().equals(beautyContractDetailsDto.getDetailsDspOrder()) ||
						 !wkBeautyContractDetailsDto.getDetailsCategoryDspNo().equals(beautyContractDetailsDto.getDetailsCategoryDspNo()) ||
						  wkBeautyContractDetailsDto.isDetailsNameUseKbn()!=beautyContractDetailsDto.isDetailsNameUseKbn()
						)
					){

						if( !wkBeautyContractDetailsDto.getDetailsDspOrder().equals(beautyContractDetailsDto.getDetailsDspOrder()) ) {
							//同一表示順存在チェック
							Integer countData = this.hmma090G6Logic.beautyContractDetailsDao.selectBydetailsUpCount(beautyContractDetailsDto.getCompanyCd(), beautyContractDetailsDto.getOfficeCd(),
									                                                                                     beautyContractDetailsDto.getTitleCategoryCd(), beautyContractDetailsDto.getDetailsDspOrder() );
							if(0 < countData){
								Object[] args = { "重複した表示順の条項情報は変更"};
								throw new SRuntimeException( "Wapp1916", args );
							}
						}

						//項目表示区分
						if(beautyContractDetailsDto.isDetailsNameUseKbn()){
							// 項目表示区分 表示する：1
							beautyContractDetailsDto.setDetailsDspKbn(Hmma090G6Logic.BEAUTY_DETAILS_USEKBN_01);
						}else{
							// 項目表示区分 表示しない:0
							beautyContractDetailsDto.setDetailsDspKbn(Hmma090G6Logic.BEAUTY_DETAILS_USEKBN_00);
						}

						//更新
						this.hmma090G6Logic.updBeautyContractDetails(beautyContractDetailsDto,this.getHansokuUserDto().getHaUserId());
					}
				}
			}
		}

		FacesMessageUtil.addInfoMessage("Iapp1960"); // [契約書　条項情報を保存しました]

		return null;

	}

	/**
	 * 削除
	 * @return
	 */
	public Class doDelete() {

		//削除
		this.hmma090G6Logic.delBeautyContractDetails(this.beautyContractDetailsDtoItems.get(this.beautyContractDetailsDtoIndex));
		FacesMessageUtil.addInfoMessage("Iapp1962"); // [契約書　条項情報を削除しました]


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
		return "linkdetailsTypeDelRow('"+ this.beautyContractDetailsDtoIndex +"');";
	}


	/**
	 * 偶数行と奇数行の色を変えるダイナミックプロパティ
	 * @return　cssのクラス名
	 */
	public String getSgrowStyleClass() {

		String ret = HmConst.CLASS_CELL_RIGHT;

		//奇数行
		if((beautyContractDetailsDtoIndex + 1) % 2 == 0)ret += HmConst.CLASS_TABLE_ALT;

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
