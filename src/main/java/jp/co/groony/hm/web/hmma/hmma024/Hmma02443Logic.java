/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

import au.com.bytecode.opencsv.CSVWriter;
import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsStocktakingDao;
import jp.co.groony.hm.dto.GoodsStocktakingDetailsDto;
import jp.co.groony.hm.dto.GoodsStocktakingDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;

/**
 * 在庫管理（過去の棚卸一覧） ロジック
 * @author shirokawa
 *
 */
public class Hmma02443Logic extends Hmma024Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 商品棚卸DAO
	 */
	public GoodsStocktakingDao goodsStocktakingDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 商品棚卸のリスト取得
	 * @param companyCd
	 * @param officeCd
	 * @param dispCntFrom
	 * @param dispCnt
	 * @return
	 */
	public List<GoodsStocktakingDto> selectList(Integer companyCd, Integer officeCd, int dispCntFrom, int dispCnt){
		//リスト取得
		List<GoodsStocktakingDto> goodsStocktakingList = this.goodsStocktakingDao.selectEndListByOfficeCd(companyCd, officeCd,dispCntFrom,dispCnt);

		//承認者名を設定する
		for(GoodsStocktakingDto goodsStocktakingItem : goodsStocktakingList){
			if (null != goodsStocktakingItem.getAuthUser()) {
				HansokuUserDto hansokuUser = this.hansokuUserDao.selectById2(companyCd, goodsStocktakingItem.getAuthUser()) ;
				if (null != hansokuUser) {
					String userName = hansokuUser.getHaUserName() ;
					goodsStocktakingItem.setAuthUserName(userName) ;
				} else {
					String userName=goodsStocktakingItem.getGoodsStocktakingTantouName();
					goodsStocktakingItem.setAuthUserName(userName) ;
				}
			}
		}

		return goodsStocktakingList ;
	}

	/**
	 * 商品棚卸の件数取得
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public int selectCntList(Integer companyCd, Integer officeCd){

		return this.goodsStocktakingDao.selectCntEndListByOfficeCd(companyCd, officeCd);

	}

	/**
	 * 商品削除
	 * @param
	 * @return
	 */
	public int deleteGoods(final List<GoodsStocktakingDto> goodsStocktakingItems){

		int delCnt = 0;
		for(GoodsStocktakingDto gdDto : (List<GoodsStocktakingDto>) goodsStocktakingItems){
			//削除チェックありなら削除
			if(true == gdDto.isDelflg()){
				try{
					//DB削除
					this.goodsStocktakingDao.delete(gdDto);
					delCnt++;
				} catch (NotSingleRowUpdatedRuntimeException e){
					//排他エラー
					delCnt = 0;	//初期化
					List<Object> olist = new ArrayList<Object>();
					olist.add("[棚折管理番号=" + gdDto.getGoodsStocktakingNo() + "]");
					throw new SRuntimeException("Wapp0007", olist.toArray());
				}
			}
		}

		return delCnt;
	}

	/**
	 * 棚卸リスト印刷用PDF作成
	 * @param gsDto
	 * @param tmpFolder
	 * @param endFlg
	 * @param completed
	 * @param authBrowseCost
	 * @return
	 * @throws IOException 
	 * @throws Exception
	 */
	public void createExportFile(GoodsStocktakingDto gsDto, String tmpFolder, boolean endFlg, boolean completed, boolean authBrowseCost) throws IOException {

		List<GoodsStocktakingDetailsDto> gsdList =
				this.goodsStocktakingDetailsDao.selectByGoodsStocktakingNo(
					gsDto.getCompanyCd(),
					gsDto.getOfficeCd(),
					gsDto.getGoodsStocktakingNo(),
					null, 0, 0
				);
		// ファイル削除
		String dir = this.hmProp.rPropStr(HmConst.HM_DATA_ROOTDIR_PROPKEY) + File.separator +
		HmConst.SALES_TOTAL_CHART_FOLDER_NAME + File.separator + tmpFolder;
		String filename = dir + File.separator + HmConst.EXPDATA_CSV_PATH;
		GrFile.del(filename);

		// ディレクトリの作成
		GrFile.makeDirectory(dir);

		// エクスポートCSVファイルライターの生成
		CSVWriter csvWriter = new CSVWriter(new OutputStreamWriter(new FileOutputStream(filename), "windows-31J" ), ',');

		// タイトル
		List<String> titleLine = new ArrayList<String>();
		String tenpoName = "";
		TenpoGroupDto tgDto = this.tenpoGroupDao.selectByGroupKbn(gsDto.getOfficeCd());
		if(!(tgDto == null)){
			tenpoName = "店舗名:" + tgDto.getTenpoGroupName() + "　　";
		}
		titleLine.add( "棚卸リスト　　" + tenpoName + "作成日:" + GrDate.getSysDateTimeStr("yyyy/M/d") +
			"　完了日:" + GrDate.timestampToStr(gsDto.getGoodsStocktakingDate(), "yyyy/M/d") +
			"　作業者:" + gsDto.getGoodsStocktakingTantouName() +
			"　承認日:" + GrDate.timestampToStr(gsDto.getAuthDate(), "yyyy/M/d") +
			"　承認者:" + gsDto.getAuthUserName());
		// タイトル出力
		csvWriter.writeNext( (String[])titleLine.toArray( new String[0] ) );

		// ヘッダ
		List<String> headerLine = new ArrayList<String>();
		headerLine.add( "商品コード" );
		headerLine.add( "商品名" );
		headerLine.add( "商品グループ" );
		headerLine.add( "システム在庫数" );
		headerLine.add( "システム在庫金額" );
		if(authBrowseCost){
			headerLine.add( "システム在庫原価" );
		}
		headerLine.add( "在庫数" );
		headerLine.add( "在庫金額" );
		if(authBrowseCost){
			headerLine.add( "在庫原価" );
		}
		headerLine.add( "備考" );

		// 会計ごとデータ
		List<String>  oneLineData = new ArrayList<String>();

		int cnt = 0;
		for( GoodsStocktakingDetailsDto gsdDto : gsdList ) {
			if(0 == cnt) {
				// ヘッダ出力
				csvWriter.writeNext( (String[])headerLine.toArray( new String[0] ) );
			}
			// 1.商品コード
			oneLineData.add( gsdDto.getGdsPublicGoodsCd() );
			// 2.商品名
			oneLineData.add( gsdDto.getGoodsName() );
			// 3.商品グループ
			oneLineData.add( gsdDto.getGoodsGroupName() );
			// 4.システム在庫数
			oneLineData.add( gsdDto.getGoodsStockCalcCnt().toString() );
			// 5.在庫金額
			// 6.在庫原価
			if(HmConst.GOODS_SALES_KBN_WORK.equals(gsdDto.getGoodsSalesKbn())){
				oneLineData.add( "-" );
				if(authBrowseCost){
					oneLineData.add( gsdDto.getGoodsStockCost().toString() );
				}
			}else{
				oneLineData.add( gsdDto.getGoodsStockMoney().toString() );
				if(authBrowseCost){
					oneLineData.add( gsdDto.getGoodsStockCost().toString() );
				}
			}
			// 7.在庫数
			if (true == completed) {
				oneLineData.add( gsdDto.getGoodsStockCnt().toString() );
			} else{
				oneLineData.add( "" );
			}
			
			Integer goodsStockMoney = 0;
			Integer goodsStockCost = 0;
			
			if (true == completed) {
				goodsStockMoney = gsdDto.getGoodsStockCnt() * gsdDto.getGoodsPrice();
				goodsStockCost = gsdDto.getGoodsStockCnt() * gsdDto.getGoodsCost();
			}else{
				goodsStockMoney = gsdDto.getGoodsStockMoney();
				goodsStockCost = gsdDto.getGoodsStockCost();
			}
			
			// 8.在庫金額
			// 9.在庫原価
			if(HmConst.GOODS_SALES_KBN_WORK.equals(gsdDto.getGoodsSalesKbn())){
				oneLineData.add( "-" );
				if(authBrowseCost){
					oneLineData.add( goodsStockCost.toString() );
				}
			}else{
				oneLineData.add( goodsStockMoney.toString() );
				if(authBrowseCost){
					oneLineData.add( goodsStockCost.toString() );
				}
			}
			// 10.備考
			oneLineData.add( gsdDto.getGoodsStockNote() );
			
			// CSV出力
			csvWriter.writeNext( (String[])oneLineData.toArray( new String[0] ) );
			oneLineData.clear();
			cnt++;
		}	// End of for
		if( null != csvWriter ) {
			csvWriter.close();	//エクスポートCSVファイルのクローズ
		}
	}

//	/**
//	 * 商品棚卸明細を更新する
//	 * @param gsdList
//	 * @param haUserId
//	 * @return
//	 */
//	public int updateList(List<GoodsStocktakingDetailsDto> gsdList, String haUserId){
//		int cnt = 0;
//
//		for(GoodsStocktakingDetailsDto gsdDto : gsdList){
//			gsdDto.setUpdUser(haUserId);
//			cnt += this.goodsStocktakingDetailsDao.update(gsdDto);
//		}
//
//		return cnt;
//	}

//	/**
//	 * 棚卸を完了する
//	 * @param hansokuUserDto
//	 * @param goodsStocktakingDto
//	 */
//	public int completeGoodsStocktaking(HansokuUserDto huDto, GoodsStocktakingDto gsDto){
//
//		//棚卸日時までの入出庫に対して今回の棚卸NOを設定する
//		this.goodsInOutDao.updateGoodsStocktakingNo(huDto.getCompanyCd(), gsDto.getOfficeCd(),
//				gsDto.getGoodsStocktakingNo(), gsDto.getGoodsStocktakingDate(), huDto.getHaUserId());
//
//		List<GoodsStocktakingDetailsDto> gsdList =
//			this.goodsStocktakingDetailsDao.selectByGoodsStocktakingNo(gsDto.getCompanyCd(),
//					gsDto.getOfficeCd(), gsDto.getGoodsStocktakingNo(),
//				null, 0, 0);
//
//		for(GoodsStocktakingDetailsDto gsdDto : gsdList){
//			//棚卸時在庫数と現在在庫数（計算値）が違う場合、調整入出庫データを作成する
//			if(!gsdDto.getGoodsStockCnt().equals(gsdDto.getGoodsStockCalcCnt())){
//
//				//入庫数
//				Integer inCnt = 0;
//				//出庫数
//				Integer outCnt = 0;
//				//棚卸時在庫数と現在在庫数（計算値）により入庫数又は出庫数を設定
//				if(gsdDto.getGoodsStockCnt() < gsdDto.getGoodsStockCalcCnt()){
//					//計算値より少なかった場合、調整出庫
//					outCnt = gsdDto.getGoodsStockCalcCnt() - gsdDto.getGoodsStockCnt();
//				}else{
//					//計算値より多かった場合、調整入庫
//					inCnt = gsdDto.getGoodsStockCnt() - gsdDto.getGoodsStockCalcCnt();
//				}
//
//				//入出庫データ作成
//				GoodsInOutDto gioDto = new GoodsInOutDto();
//
//				gioDto.setCompanyCd(huDto.getCompanyCd());						//会社コード
//				gioDto.setOfficeCd(gsDto.getOfficeCd());						//オフィスコード
//				gioDto.setTermId(HmConst.POS_SERVER_TERM_ID);					//端末ID
//				gioDto.setGoodsInOutKbn(HmConst.GOODS_IN_OUT_KBN_ADJUST);		//入出庫区分（3:棚卸調整）
//				gioDto.setGoodsId(gsdDto.getGoodsId());							//商品ID(オフィスコード+"-"+端末ID+"-"+シリアル)
//				gioDto.setGoodsSalesKbn(gsdDto.getGoodsSalesKbn());				//売上区分
//				gioDto.setGoodsName(gsdDto.getGoodsName());						//商品名
//				gioDto.setGoodsGroupName(gsdDto.getGoodsGroupName());			//商品グループ名
//				gioDto.setGoodsInOutDate(gsDto.getGoodsStocktakingDate());		//入出庫日時
//				gioDto.setGoodsInCnt(inCnt);									//入庫数
//				gioDto.setGoodsOutCnt(outCnt);									//出庫数
//				gioDto.setGoodsStocktakingNo(gsDto.getGoodsStocktakingNo());	//棚卸NO
//				gioDto.setRegUser(huDto.getHaUserId());							//登録ユーザ
//				gioDto.setRegDate(GrDate.getSysTimestamp());					//登録日付
//				gioDto.setUpdUser(huDto.getHaUserId());							//更新ユーザ
//				gioDto.setTimestamp(GrDate.getSysTimestamp());					//更新日付
//
//				//入出庫1件追加
//				this.goodsInOutDao.insert(gioDto);
//			}
//		}
//
//
//		//棚卸担当者IDを設定
//		gsDto.setGoodsStocktakingTantouCd(huDto.getHaUserId());
//		//棚卸担当者名を設定
//		gsDto.setGoodsStocktakingTantouName(huDto.getHaUserName());
//		//棚卸ステータス区分に完了を設定
//		gsDto.setGoodsStocktakingStatusKbn(HmConst.GOODS_STOCKTAKING_STATUS_KBN_END);
//		gsDto.setUpdUser(huDto.getHaUserId());
//
//		return this.goodsStocktakingDao.update(gsDto);
//	}

}
