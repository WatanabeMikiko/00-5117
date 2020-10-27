/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma024;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.GoodsDataTransitionDao;
import jp.co.groony.hm.dto.GoodsDataTransitionDto;
import jp.co.groony.hm.logic.GoodsLogic;
import jp.co.groony.hm.logic.HmDynamicTaskLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;


/**
 * 商品エクスポート　ロジック
 * @author ootsubo
 *
 */
public class Hmma02494Logic extends Hmma024Logic {

	/**
	 * 商品データ移行管理TBL DAO
	 */
	public GoodsDataTransitionDao goodsDataTransitionDao;
	/**
	 * ダイナミックタスク制御用共通ロジック（API）
	 */
	public transient HmDynamicTaskLogic hmDynamicTaskLogic;
	/**
	 * 商品情報共通ロジック
	 */
	public GoodsLogic goodsLogic;
	/**
	 * 商品情報エクスポートタスク機能ID
	 */
	public static final String DTASK_GOODS_EXPORT_FID = "hmma02491";

	/**
	 * エクスポート処理
	 * @throws IOException
	 */
	public void goodsExport(final Hmma02494Page page) throws IOException{

		//商品情報移行管理TBLの更新
		GoodsDataTransitionDto gdtDto = this.goodsDataTransitionDao.selectById(page.getHansokuUserDto().getCompanyCd());
		if(null == gdtDto){
			//はじめてのデータ移行処理の場合は登録
			gdtDto = new GoodsDataTransitionDto();
			gdtDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
			gdtDto.setGdtExportStatus(HmConst.GOODS_IMPEXP_STS_INDICATE);	//処理指示
			gdtDto.setGdtExportDatetime(null);
			gdtDto.setGdtExportAllcnt(0);
			gdtDto.setGdtExportCnt(0);
			gdtDto.setGdtExportErrcnt(0);
			gdtDto.setGdtExportPercent(0);
			gdtDto.setSysInfo(
    				page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp(), page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp());
			this.goodsDataTransitionDao.insert(gdtDto);
		}else{
			//更新
			gdtDto.setGdtExportStatus(HmConst.GOODS_IMPEXP_STS_INDICATE);	//処理指示
			gdtDto.setGdtExportDatetime(null);
			gdtDto.setGdtExportAllcnt(0);
			gdtDto.setGdtExportCnt(0);
			gdtDto.setGdtExportErrcnt(0);
			gdtDto.setGdtExportPercent(0);
			gdtDto.setSysInfo(
					gdtDto.getRegUser(), gdtDto.getRegDate(), page.getHansokuUserDto().getHaUserId(), gdtDto.getTimestamp());
			this.goodsDataTransitionDao.update(gdtDto);
		}

		//商品情報エクスポートタスク登録
		List<String> dtParamList = new ArrayList<String>();
		dtParamList.add(page.getHansokuUserDto().getCompanyCd().toString());			//パラメータ１：会社コード
		String param2 = "";	//パラメータ→1文字をフラグに見立てる。
		if(page.goodsGroupChk) param2 = param2 + "1"; else	param2 = param2 + "0";		//1.商品グループID
		if(page.goodsGroupNameChk) param2 = param2 + "1"; else	param2 = param2 + "0";	//2.商品グループ名称
		if(page.goodsNameKanaChk) param2 = param2 + "1"; else	param2 = param2 + "0";	//3.商品名フリガナ
		if(page.goodsPriceChk) param2 = param2 + "1"; else	param2 = param2 + "0";		//4.商品金額
		if(page.ofNameChk) param2 = param2 + "1"; else	param2 = param2 + "0";			//5.オフィス名
		if(page.goodsTaxCdChk) param2 = param2 + "1"; else	param2 = param2 + "0";		//6.消費税率
		if(page.goodsCostChk) param2 = param2 + "1"; else	param2 = param2 + "0";		//7.商品原価
		if(page.gdsSalesKbnChk) param2 = param2 + "1"; else	param2 = param2 + "0";		//8.商品区分
		if(page.liveMembersDispChk) param2 = param2 + "1"; else	 param2 = param2 + "0";		//9.LiveMenbersへの表示/非表示
		dtParamList.add(param2);
		dtParamList.add(page.schTenpoGroup);											//パラメータ３：店舗グループNO

		this.hmDynamicTaskLogic.registNonDelayDTask(
				DTASK_GOODS_EXPORT_FID, page.getHansokuUserDto().getCompanyCd(),
				null, dtParamList, page.getHansokuUserDto().getHaUserId());

		//エクスポート処理結果ファイルの削除
		GrFile.del(this.goodsLogic.getExportResultFilePath(page.getHansokuUserDto().getCompanyCd()));

	}

}
