/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.CHanyouMastDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GoodsDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.NumberConverter;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.validator.Required;

/**
 * 来店動機分析
 * @author ootsubo
 *
 */
public class Hmma02252Page extends Hmma022Page {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02252Logic hmma02252Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma022_hmma02252";

/*----------------------------------------------*/
/* 入力項目										*/
/*----------------------------------------------*/
	/**
	 * 分析開始年月日
	 */
	@SubapplicationScope
	@Required(target="doCreate")
	@TimestampConverter(pattern="yyyy/MM/dd",target="doCreate")
	public Timestamp analyzeSta;

	/**
	 * 分析終了年月日
	 */
	@SubapplicationScope
	@Required(target="doCreate")
	@TimestampConverter(pattern="yyyy/MM/dd",target="doCreate")
	public Timestamp analyzeEnd;

	/**
	 * 分析開始年月日
	 * メニュー画面での入力値を保持する
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp analyzeStaPara;

	/**
	 * 分析終了年月日
	 * メニュー画面での入力値を保持する
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/MM/dd")
	public Timestamp analyzeEndPara;

	/**
	 * 年代種別リスト
	 */
	@SubapplicationScope
	public List<FormListDto> generationKbnItems;

	/**
	 * 年代種別コード
	 */
	@SubapplicationScope
	public String generationKbn;

	/**
	 * 商品ID（保持用）
	 */
	@SubapplicationScope
	public String mcGoodsId;

	/**
	 * 店舗グループか否か判定する
	 */
	@SubapplicationScope
	public boolean tenpoGroupFlg;

	/**
	 * 表示来店動機（初回、会計時）
	 *
	 * 0:会計時来店動機のみ
	 * 1:初回来店動機のみ
	 * 2:初回と会計時の来店動機
	 */
	@PageScope
	public List<FormListDto> doukiSelectKbnItems;
	@PageScope
	@Required(target="doCreate")
	public String doukiSelectKbn;

/*----------------------------------------------*/
/* 選択商品情報項目								*/
/*----------------------------------------------*/
	/**
	 * 商品ID
	 */
	@PageScope
	public String gdsGoodsId;

	/**
	 * 公開商品コード
	 */
	@PageScope
	public String gdsPublicGoodsCd;

	/**
	 * 商品名
	 */
	@PageScope
	public String gdsGoodsName;

	/**
	 * 商品グループ名称
	 */
	@PageScope
	public String gdsGoodsGroupName;

	/**
	 * 商品金額フラグ
	 */
	@PageScope
	public boolean goodsPriceFlg;

	/**
	 * 商品金額
	 */
	@NumberConverter(pattern="#,##0円")
	@PageScope
	public Integer gddGoodsPrice;

	/**
	 * 金額手動入力フラグ
	 */
	@PageScope
	public boolean gddPriceInputFlg;

/*----------------------------------------------*/
/* 分析表項目									*/
/*----------------------------------------------*/
	/**
	 * 来店動機リスト
	 */
	public List<CHanyouMastDto> doukiItems;

	/**
	 * 来店動機名
	 */
	public String itemName;

	/**
	 * 来店動機集計データリスト
	 */
	public List<RaitenDoukiAnalyzeDto> raitenDoukiAnalyzeDtoItems;

	/**
	 * 店舗名
	 */
	public String ofName;

	/**
	 * 日付
	 */
	public String salesDate;

	/**
	 * 曜日 文字列
	 */
	public String weekText;

	/**
	 * 休日フラグ
	 */
	public boolean holidayFlg;

	/**
	 * 該当日に売上がある事を示すフラグ
	 */
	public boolean salFlg;

	/**
	 * 来店動機ごとの件数リスト 男性
	 */
	public List<CHanyouMastDto> mensDataItems;

	/**
	 * 来店動機ごとの件数リスト 女性
	 */
	public List<CHanyouMastDto> womensDataItems;

	/**
	 * 来店動機ごとの件数リスト その他
	 */
	public List<CHanyouMastDto> othersDataItems;

	/**
	 * 全体の件数リスト その他
	 */
	public List<CHanyouMastDto> allDataItems;

	/**
	 * 来店動機ごとの件数
	 */
	public int count;

	/**
	 * 期間合計 男性
	 */
	public List<CHanyouMastDto> mensDataTotalItems;

	/**
	 * 期間合計 女性
	 */
	public List<CHanyouMastDto> womensDataTotalItems;

	/**
	 * 期間合計 その他
	 */
	public List<CHanyouMastDto> othersDataTotalItems;

	/**
	 * 期間合計 全体
	 */
	public List<CHanyouMastDto> allDataTotalItems;

	/**
	 * 期間平均 男性
	 */
	public List<BigDecimal> mensDataAvgItems;
	public BigDecimal mensDataAvg;

	/**
	 * 期間平均 女性
	 */
	public List<BigDecimal> womensDataAvgItems;
	public BigDecimal womensDataAvg;

	/**
	 * 期間平均 その他
	 */
	public List<BigDecimal> othersDataAvgItems;
	public BigDecimal othersDataAvg;

	/**
	 * 期間平均 全体
	 */
	public List<BigDecimal> allDataAvgItems;
	public BigDecimal allDataAvg;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class<Hmma02252Page> initialize() throws Exception {

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// 画面権限のチェック
		this.checkAuthority();

		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);

		// 店舗登録なしの時対応
		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		// 店舗グループセット
		this.initTenpoGroup(false);

		// 店舗グループフラグ初期化
		this.tenpoGroupFlg = false;

		if (this.isRaitenDokiVisible()) {
			this.doukiSelectKbn = "0";	//会計時来店動機のみ
		} else {
			this.doukiSelectKbn = "1";	//初回来店動機のみ
		}

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 * @throws Exception
	 */
	public Class<Hmma02252Page> prerender() throws Exception {

		// 集計データ取得
		this.create();

		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		// レイアウト情報設定
		this.setInfoForLayout();

		// 店舗グループ名セット
		this.setTenpoGroupName();

		// 年代リスト取得
		this.generationKbnItems = this.hmma02252Logic.getGenerationKbnList( this.hansokuUserDto.getCompanyCd() );

		// 来店動機リスト取得
		if(this.tenpoGroupFlg) {
			this.doukiItems = this.hmma02252Logic.getDoukiList( this.hansokuUserDto.getCompanyCd());
		} else {
			// 選択中の単独店舗グループコードから店舗コード取得
			Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo( Integer.valueOf( this.schTenpoGroup ) );

			this.doukiItems = this.hmma02252Logic.getOfficeDoukiList( this.hansokuUserDto.getCompanyCd(), officeCd);
		}
		CHanyouMastDto cHanyouMastDto = new CHanyouMastDto();
		cHanyouMastDto.setItemName( "未設定" );
		this.doukiItems.add( cHanyouMastDto );

		// 分析期間を保持変数に格納する
		this.analyzeStaPara = this.analyzeSta;
		this.analyzeEndPara = this.analyzeEnd;

		this.doukiSelectKbnItems = new ArrayList<FormListDto>();
		this.doukiSelectKbnItems.add(new FormListDto("会計時来店動機のみ", "0"));
		this.doukiSelectKbnItems.add(new FormListDto("初回来店動機のみ", "1"));
		this.doukiSelectKbnItems.add(new FormListDto("初回と会計時の来店動機", "2"));

		return null;
	}

	/**
	 * 画面権限チェック
	 */
	private void checkAuthority() throws Exception {

		if( false == this.hmmaCommonLogic.isHaveAuthority( this.hansokuUserDto, PAGE_ID, null ) ) {
			throw new Exception( this.labelHelper.getLabelValue( "E0000002" ) );
		}
	}

/*----------------------------------------------*/
/* 画面操作イベントメソッド						*/
/*----------------------------------------------*/
	/**
	 * 表の作成メソッド
	 * @return
	 */
	public Class<Hmma02252Page> doCreate() throws Exception {

		//prerender()で実行する
		return null;
	}

	@SuppressWarnings("unchecked")
	private Class<Hmma02252Page> create() throws Exception {

		// 入力値チェック
		this.analyzeValidation(this.analyzeSta,this.analyzeEnd);

		// 店舗グループ区分を取得する
		TenpoGroupDto dtoTenpoGroup = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf( this.schTenpoGroup ));

		// 選択された商品情報を取得
		if( GrStr.isBlank( this.mcGoodsId ) == true ) {
			this.mcGoodsId = null;
		} else {
			if( this.mcGoodsId != null ) {
				GoodsDto goodsDto = this.hmma02252Logic.getGoods( this.getHansokuUserDto().getCompanyCd(), this.mcGoodsId );
				if( goodsDto != null ) {
					this.gdsGoodsId = goodsDto.getGdsGoodsId();
					this.gdsPublicGoodsCd = goodsDto.getGdsPublicGoodsCd();
					this.gdsGoodsGroupName = goodsDto.getGdsGoodsGroupName();
					this.gdsGoodsName = goodsDto.getGdsGoodsName();

					if( HmConst.REGISTER_ALL.equals( goodsDto.getGdsGoodsPriceFlg() ) ) {
						this.goodsPriceFlg = true;
						this.gddGoodsPrice = goodsDto.getGddGoodsPrice();
						this.gddPriceInputFlg = goodsDto.isGddPriceInputFlg();
					} else {
						this.goodsPriceFlg = false;
					}
				}
			}
		}

		// 店舗グループまたは全店
		if(null == dtoTenpoGroup.getTenpoGroupKbn()
				|| HmConst.TENPO_GROUP_KBN_ALL.equals(dtoTenpoGroup.getTenpoGroupKbn())) {
			this.tenpoGroupFlg = true;

			// 来店動機集計取得
			List<Object> ret = this.hmma02252Logic.getDoukiDataTenpoGroupList( this );

			this.raitenDoukiAnalyzeDtoItems = (List<RaitenDoukiAnalyzeDto>)ret.get(0);
			this.mensDataTotalItems = (List<CHanyouMastDto>)ret.get(1);
			this.womensDataTotalItems = (List<CHanyouMastDto>)ret.get(2);
			this.othersDataTotalItems = (List<CHanyouMastDto>)ret.get(3);
			this.allDataTotalItems = (List<CHanyouMastDto>)ret.get(4);
			this.mensDataAvgItems = (List<BigDecimal>)ret.get(5);
			this.womensDataAvgItems = (List<BigDecimal>)ret.get(6);
			this.othersDataAvgItems = (List<BigDecimal>)ret.get(7);
			this.allDataAvgItems = (List<BigDecimal>)ret.get(8);

		} else {

			this.tenpoGroupFlg = false;

			// 選択中の単独店舗グループコードから店舗コード取得
			Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo( Integer.valueOf( this.schTenpoGroup ) );

			// 来店動機集計取得
			List<Object> ret = this.hmma02252Logic.getDoukiDataList( this, officeCd );

			this.raitenDoukiAnalyzeDtoItems = (List<RaitenDoukiAnalyzeDto>)ret.get(0);
			this.mensDataTotalItems = (List<CHanyouMastDto>)ret.get(1);
			this.womensDataTotalItems = (List<CHanyouMastDto>)ret.get(2);
			this.othersDataTotalItems = (List<CHanyouMastDto>)ret.get(3);
			this.allDataTotalItems = (List<CHanyouMastDto>)ret.get(4);
			this.mensDataAvgItems = (List<BigDecimal>)ret.get(5);
			this.womensDataAvgItems = (List<BigDecimal>)ret.get(6);
			this.othersDataAvgItems = (List<BigDecimal>)ret.get(7);
			this.allDataAvgItems = (List<BigDecimal>)ret.get(8);
		}
		return null;
	}


	/**
	 * 店舗選択時の表の作成メソッド
	 * @return
	 * @throws ParseException
	 */
	public Class<Hmma02252Page> doSelectTenpoGroup() throws Exception {

		this.analyzeSta = this.analyzeStaPara;
		this.analyzeEnd = this.analyzeEndPara;

		//this.doCreate();

		return null;
	}

	/**
	 * クーポン分析への遷移
	 * @return
	 */
	public Class<Hmma02212Page> doHmma02212() {

		this.analyzeSta = this.analyzeStaPara;
		this.analyzeEnd = this.analyzeEndPara;

		return Hmma02212Page.class;
	}

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	/**
	 * 来店動機ヘッダ colspan
	 * @return
	 */
	public int getDoukiHeaderColspan(){

		return this.doukiItems.size();
	}

	/**
	 * グラフボタン表示TD colspan
	 * @return
	 */
	public int getGraphTdColspan(){

		return this.doukiItems.size();
	}

	/**
	 * 商品金額詳細にonclickイベントを設定
	 * @return
	 */
	public String getDoHmma02616Onclick() {

		return "callHmma02616('" + this.gdsGoodsId + "'," + this.schTenpoGroup + ");";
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

	/**
	 * 商品情報表示フラグ
	 * @return
	 */
	public boolean isGoodsSelected() {

		if( GrStr.isBlank( this.mcGoodsId ) == true ) {
			return false;
		} else {
			return true;
		}
	}
}
