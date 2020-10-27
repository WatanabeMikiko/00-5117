/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dto.GoodsStocktakingDetailsDto;
import jp.co.groony.hm.dto.GoodsStocktakingDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.logic.TenpoGroupLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;
import org.seasar.teeda.extension.annotation.scope.PageScope;
import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;
import org.seasar.teeda.extension.annotation.takeover.TakeOver;
import org.seasar.teeda.extension.annotation.takeover.TakeOverType;

import au.com.bytecode.opencsv.CSVWriter;

/**
 * 在庫管理（棚卸-棚卸リストの印刷）
 * @author shirokawa
 *
 */
public class Hmma02441Page extends Hmma024Page{

/*----------------------------------------------*/
/* 画面入力項目									*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* 画面表示項目									*/
/*----------------------------------------------*/

	/**
	 * 棚卸日時
	 */
	@PageScope
	@TimestampConverter(pattern="yyyy/M/d H:mm")
	public Timestamp goodsStocktakingDate;

/*----------------------------------------------*/
/* 画面保持項目									*/
/*----------------------------------------------*/

	/**
	 * 商品棚卸
	 */
	@SubapplicationScope
	public GoodsStocktakingDto goodsStocktakingDto;

/*----------------------------------------------*/
/* 画面制御項目									*/
/*----------------------------------------------*/

	/**
	 * 選択店舗グループ名
	 */
	@PageScope
	public String selectTenpoGroupName;
//	/**
//	 * 検索条件店舗グループコード　［詳細（会計）以外］
//	 */
//	@SubapplicationScope
//	public String schTenpoGroup;

	/**
	 * 商品原価閲覧権限
	 */
	@PageScope
	public boolean authBrowseCost;

/*----------------------------------------------*/
/*PDF印刷										*/
/*----------------------------------------------*/

	/**
	 * pdfのプリント時にtrue、画面のonroadでpdfを表示する（PDF印刷）
	 */
	@PageScope
	public boolean pdfPrintFlg = false;
	/**
	 * ユーザデータURL（PDF印刷）
	 */
	@PageScope
	public String hmDataUrl = "";
	/**
	 * チャートtempフォルダー(PDF印刷)
	 */
	@PageScope
	public String tmpFolder = "";

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma02441Logic hmma02441Logic;

	/**
	 * 画面ID
	 */
	private static final String PAGE_ID = "hmma_hmma024_hmma02441";

	/**
	 * 店舗グループ共通ロジック
	 */
	public TenpoGroupLogic tenpoGroupLogic;

	/**
	 * 売上区分タブ名「すべて」
	 */
	public static final String SALES_KBN_TAB_ALL = "salesKbnTabAll";

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 初期処理
	 * @return
	 */
	public Class<?> initialize() throws Exception {
		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//画面権限のチェック
		if(false == this.hmmaCommonLogic.isHaveAuthority(this.hansokuUserDto, PAGE_ID, PAGE_ID)){
			throw new Exception(this.labelHelper.getLabelValue("E0000002"));
		}

		if(!this.isTenpo()){
			throw new SRuntimeException("Wapp0015");
		}

		//店舗グループNOが設定されていない場合はエラーにする
		if(this.schTenpoGroup == null) throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		//店舗グループ取得
		TenpoGroupDto tgDto = this.tenpoGroupLogic.getTenpoGroupDto(Integer.valueOf(this.schTenpoGroup));
		//店舗グループが取得できなかった場合はエラーにする
		if(tgDto == null) throw new Exception(this.labelHelper.getLabelValue("E0000001"));
		//店舗名取得
		this.selectTenpoGroupName = tgDto.getTenpoGroupName();

		//選択中の単独店舗グループコードから店舗コード取得
		Integer officeCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));

		//棚卸取得
		this.goodsStocktakingDto = this.hmma02441Logic.getInputData(this.getHansokuUserDto(), officeCd);

		//棚卸開始日時設定
		this.goodsStocktakingDate = this.goodsStocktakingDto.getGoodsStocktakingDate();

		//チャートtempフォルダの作成（PDF印刷）
		if (GrStr.isBlank(this.tmpFolder)) {
			this.tmpFolder = "temp" + "/" +
				GrDate.getSysDateTimeStr("yyMMddHHmmssSSS") + "_" +
				this.getHansokuUserDto().getCompanyCd() + "_" +
				this.getHansokuUserDto().getHaUserId() + "_" +
				GrStr.getRandomStr();
		}

		return null;
	}

	/**
	 * 描画前処理
	 * @return
	 */
	public Class<?> prerender() {

		//たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();

		//レイアウト情報設定
		this.setInfoForLayout();
		
		//権限設定
		this.setAuthority();

		if(this.isTenpo()){

		}

		return null;
	}

	/**
	 * 在庫管理表（ＣＳＶ形式）の印刷
	 * @return
	 * @throws Exception
	 */
	public Class<?> doCsvPrint() throws Exception{
		try {
			List<String[]> csv = new ArrayList<String[]>();
			
			// 原価閲覧権限
			this.authBrowseCost = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_GOODS, HmConst.FUNC_CD_GOODS_BROWSE_COST);

			int cnt = 0 ;
			String[] array = new String[10];
			array[cnt++] = "商品区分";
			array[cnt++] = "商品コード";
			array[cnt++] = "商品名";
			array[cnt++] = "商品グループ";
			array[cnt++] = "システム在庫数";
			array[cnt++] = "システム在庫金額";
			if(this.authBrowseCost){
				array[cnt++] = "システム在庫原価";
			}
			array[cnt++] = "在庫数";
			array[cnt++] = "在庫金額";
			if(this.authBrowseCost){
				array[cnt++] = "在庫原価";
			}
			csv.add(array) ;

			//
			// DBよりデータを取得します
			//
			Integer officdCd = this.tenpoGroupLogic.getOfficeCdByOneTnpoGroupNo(Integer.valueOf(this.schTenpoGroup));
			GoodsStocktakingDto goodsStocktakingItem = this.hmma02441Logic.getLastGoodsStocktaking(this.getHansokuUserDto().getCompanyCd(), officdCd);
			//全データ取得
			List<GoodsStocktakingDetailsDto> goodsStocktakingDetailsAllItems = this.hmma02441Logic.selectList(goodsStocktakingItem, SALES_KBN_TAB_ALL, 0, 0);
			for (int i = 0 ; i < goodsStocktakingDetailsAllItems.size() ; i++) {
				GoodsStocktakingDetailsDto data = goodsStocktakingDetailsAllItems.get(i) ;
				array = new String[10];

				cnt = 0 ;
				String salesKbn = "";
				if(HmConst.GOODS_SALES_KBN_SELL.equals(data.getGoodsSalesKbn()))salesKbn		= "店販";
				else if(HmConst.GOODS_SALES_KBN_WORK.equals(data.getGoodsSalesKbn()))salesKbn	= "業務";
				array[cnt++] = salesKbn ;
				array[cnt++] = data.getGdsPublicGoodsCd() ;
				array[cnt++] = data.getGoodsName() ;
				array[cnt++] = data.getGoodsGroupName() ;
				array[cnt++] = String.valueOf(data.getGoodsStockCalcCnt()) ;
				if(HmConst.GOODS_SALES_KBN_WORK.equals(data.getGoodsSalesKbn())){
					array[cnt++] = "-" ;
				}else{
					array[cnt++] = String.valueOf(data.getGoodsStockMoney()) ;
				}
				if(this.authBrowseCost){
					array[cnt++] = String.valueOf(data.getGoodsStockCost()) ;
				}
				array[cnt++] = "";
				array[cnt++] = "" ;
				if(this.authBrowseCost){
					array[cnt++] = "" ;
				}

				csv.add(array) ;
			}

			//
			// CSVファイルをダウンロードします
			//
			OutputStream out		= response.getOutputStream();
			Writer writer			= new OutputStreamWriter(out,"Shift_JIS");
			CSVWriter csvWriter		= new CSVWriter(writer);

			// HTTPヘッダ設定
			this.response.setContentType( "binary/octet-stream" );
			this.response.setHeader("content-disposition", "attachment; filename=\"" + "goods_stock_table_" + GrDate.getSysDateTimeStr("yyyyMMddHms") + ".csv" + "\"");
			// CSVデータ出力
			csvWriter.writeAll(csv);
			facesContext.responseComplete();

			// クローズ
			csvWriter.close();
			writer.close();
			out.close();
		} catch (FileNotFoundException e) {
			// Fileオブジェクト生成時の例外捕捉
			e.printStackTrace();
		} catch (IOException e) {
			// BufferedWriterオブジェクトのクローズ時の例外捕捉
			e.printStackTrace();
		}

		return null;
	}

	/**
	 * 棚卸リスト印刷
	 * @return
	 * @throws Exception
	 */
	public Class<?> doPdfPrint() throws Exception{

		this.pdfPrintFlg = false;

		//tmpフォルダの削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
			HmConst.GOODS_LIST_CHART_FOLDER_NAME + File.separator + this.tmpFolder;
		GrFile.del(dir);

		this.pdfPrintFlg = true;
		
		// 原価閲覧権限
		this.authBrowseCost = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_GOODS, HmConst.FUNC_CD_GOODS_BROWSE_COST);

		this.hmma02441Logic.createGoodsStocktakingListPdf(this.goodsStocktakingDto, this.tmpFolder, false, false, this.authBrowseCost);

		this.pdfPrintFlg = true;

		this.hmDataUrl = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTURL_PROPKEY);

		return null;
	}

	/**
	 * 棚卸入力画面へ遷移
	 * @return
	 */
	public Class<?> doHmma02442(){
		return Hmma02442Page.class;
	}

	/**
	 * 商品一覧画面遷移
	 * @return
	 */
	@TakeOver(type=TakeOverType.INCLUDE, properties=TAKE_OVER_PROPERTIES_02400)
	public Class<?> doHmma02400() {

		return Hmma02400Page.class;
	}

	/**
	 * 権限設定
	 */
	private void setAuthority(){
		// 原価閲覧権限
		this.authBrowseCost = this.hmmaCommonLogic.isUserServicePart(this.hansokuUserDto.getHaUserId(), this.hansokuUserDto.getCompanyCd(), HmConst.SERVICE_CD_GOODS, HmConst.FUNC_CD_GOODS_BROWSE_COST);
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

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/

}
