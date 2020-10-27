/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.ShiftPatternTransitionDao;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dto.ShiftPatternTransitionDto;
import jp.co.groony.hm.dto.HanyouMastDto;
import jp.co.groony.hm.logic.HmDynamicTaskLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;



/**
 * シフトパターンインポート　ロジック
 * @author ube
 *
 */
public class Hmma090C7Logic extends Hmma090Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 汎用マスタ共通DAO
	 */
	public HanyouMastDao hanyouMastDao;

	/**
	 * ダイナミックタスク制御用共通ロジック（API）
	 */
	public transient HmDynamicTaskLogic hmDynamicTaskLogic;

	/**
	 * シフトパターンインポートタスク機能ID
	 */
	public static final String DTASK_SHIFT_IMPORT_FID = "hmma090C7";

	/**
	 * シフトパターン移行管理テーブルDAO
	 */
	public transient ShiftPatternTransitionDao shiftPatternTransitionDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	/**
	 * シフトインポート設定
	 */
	public void importShift( final Hmma090C7Page page ) throws IOException {

		// 会社コード
		Integer companyCd = page.getHansokuUserDto().getCompanyCd();

		// タスクに渡すパラメータ
		List<String> dtParamList = new ArrayList<String>();
		dtParamList.add( companyCd.toString() );								//パラメータ１：会社コード
		HanyouMastDto hanyouMastDto = this.hanyouMastDao.selectById( HmConst.HCD_GOODS_IMPORT_CHARSET, page.encode );
		dtParamList.add( hanyouMastDto.getItemName() );							//パラメータ２：エンコード
		dtParamList.add( page.importType );										//パラメータ３：インポートタイプ
		dtParamList.add( page.officeCd.toString() );							//パラメータ４：オフィスコード
		dtParamList.add( GrFile.getFileName( page.uploadedFile.getName() ) );	//パラメータ５：アップロードファイル名
		dtParamList.add( GrDate.getSysTimestamp().toString() );					//パラメータ６：インポート指示日時
		dtParamList.add( page.year );											//パラメータ７：年
		dtParamList.add( page.month );											//パラメータ８：月
		dtParamList.add( getRefData(page) );									//パラメータ９：項目の関連付け

		// シフトパターンインポートタスクの登録
		this.hmDynamicTaskLogic.registNonDelayDTask(
				DTASK_SHIFT_IMPORT_FID,
				companyCd,
				"シフトパターンインポート",
				dtParamList,
				page.getHansokuUserDto().getHaUserId() );

		//シフトパターン移行管理TBLの更新
		ShiftPatternTransitionDto gdtDto = this.shiftPatternTransitionDao.selectById(page.getHansokuUserDto().getCompanyCd());
		if(null == gdtDto){
			//はじめてのデータ移行処理の場合は登録
			gdtDto = new ShiftPatternTransitionDto();
			gdtDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
			gdtDto.setSptImportStatus(HmConst.GOODS_IMPEXP_STS_INDICATE);	//処理指示
			gdtDto.setSptImportDatetime(null);
			gdtDto.setSptImportAllcnt(0);
			gdtDto.setSptImportCnt(0);
			gdtDto.setSptImportErrcnt(0);
			gdtDto.setSptImportPercent(0);
			gdtDto.setSptImportFile(GrFile.getFileName(page.uploadedFile.getName()));
			gdtDto.setSysInfo(
					page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp(), page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp());
			this.shiftPatternTransitionDao.insert(gdtDto);
		}else{
			//更新
			gdtDto.setSptImportStatus(HmConst.GOODS_IMPEXP_STS_INDICATE);	//処理指示
			gdtDto.setSptImportDatetime(null);
			gdtDto.setSptImportAllcnt(0);
			gdtDto.setSptImportCnt(0);
			gdtDto.setSptImportErrcnt(0);
			gdtDto.setSptImportPercent(0);
			gdtDto.setSptImportFile(GrFile.getFileName(page.uploadedFile.getName()));
			gdtDto.setSysInfo(
					gdtDto.getRegUser(), gdtDto.getRegDate(), page.getHansokuUserDto().getHaUserId(), gdtDto.getTimestamp());
			this.shiftPatternTransitionDao.update(gdtDto);
		}

		return;
	}

	/**
	 * 顧客項目との関連付け文字列を返す
	 * @param colOrderList
	 * @return
	 */
	private String getRefData( final Hmma090C7Page page ) {

		String buf = "";
		Integer cnt = 0;

		while( cnt != page.targetStaffNames.size() ) {

			for( Integer i = 0; i < page.targetStaffNames.size(); i++ ) {
				//cnt番が入っているインデックスを探す
				if( cnt == page.colOrderList[i].intValue() ) {
					//販促ユーザIDを連結
					buf += page.targetStaffNames.get(i).getValue() + ",";
					break;
				}
			}

			cnt++;
		}

		//後の処理で文字列を,でsplitすると空白のカラムが無視されるので最後に適当な文字を入れる
		buf += "#";

		return buf;
	}
}
