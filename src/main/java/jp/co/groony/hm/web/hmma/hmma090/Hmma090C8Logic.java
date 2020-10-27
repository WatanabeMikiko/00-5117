/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.ShiftPatternTransitionDao;
import jp.co.groony.hm.dto.ShiftPatternTransitionDto;
import jp.co.groony.hm.logic.HmDynamicTaskLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;


/**
 * シフトパターンエクスポート　ロジック
 * @author ube
 *
 */
public class Hmma090C8Logic extends Hmma090Logic {

	/**
	 * シフトパターン移行管理TBL DAO
	 */
	public ShiftPatternTransitionDao shiftPatternTransitionDao;
	/**
	 * ダイナミックタスク制御用共通ロジック（API）
	 */
	public transient HmDynamicTaskLogic hmDynamicTaskLogic;
	/**
	 * シフトパターンエクスポートタスク機能ID
	 */
	public static final String DTASK_SHIFT_EXPORT_FID = "hmma090C8";

	/**
	 * エクスポート処理
	 * @throws IOException
	 */
	public void shiftExport(final Hmma090C8Page page) throws IOException{

		//シフトパターン移行管理TBLの更新
		ShiftPatternTransitionDto sptDto = this.shiftPatternTransitionDao.selectById(page.getHansokuUserDto().getCompanyCd());
		if(null == sptDto){
			//はじめてのデータ移行処理の場合は登録
			sptDto = new ShiftPatternTransitionDto();
			sptDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
			sptDto.setSptExportStatus(HmConst.GOODS_IMPEXP_STS_INDICATE);	//処理指示
			sptDto.setSptExportDatetime(null);
			sptDto.setSptExportAllcnt(0);
			sptDto.setSptExportCnt(0);
			sptDto.setSptExportErrcnt(0);
			sptDto.setSptExportPercent(0);
			sptDto.setSysInfo(
    				page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp(), page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp());
			this.shiftPatternTransitionDao.insert(sptDto);
		}else{
			//更新
			sptDto.setSptExportStatus(HmConst.GOODS_IMPEXP_STS_INDICATE);	//処理指示
			sptDto.setSptExportDatetime(null);
			sptDto.setSptExportAllcnt(0);
			sptDto.setSptExportCnt(0);
			sptDto.setSptExportErrcnt(0);
			sptDto.setSptExportPercent(0);
			sptDto.setSysInfo(
					sptDto.getRegUser(), sptDto.getRegDate(), page.getHansokuUserDto().getHaUserId(), sptDto.getTimestamp());
			this.shiftPatternTransitionDao.update(sptDto);
		}

		//シフトパターンエクスポートタスク登録
		List<String> dtParamList = new ArrayList<String>();
		dtParamList.add(page.getHansokuUserDto().getCompanyCd().toString());	//パラメータ１：会社コード
		dtParamList.add(page.officeCd.toString());								//パラメータ２：オフィスコード
		dtParamList.add(page.year);												//パラメータ３：年
		dtParamList.add(page.month);											//パラメータ４：月

		this.hmDynamicTaskLogic.registNonDelayDTask(
				DTASK_SHIFT_EXPORT_FID, page.getHansokuUserDto().getCompanyCd(),
				null, dtParamList, page.getHansokuUserDto().getHaUserId());

		//エクスポート処理結果ファイルの削除
		GrFile.del(this.shiftPatternLogic.getExportResultFilePath(page.getHansokuUserDto().getCompanyCd()));
	}

}
