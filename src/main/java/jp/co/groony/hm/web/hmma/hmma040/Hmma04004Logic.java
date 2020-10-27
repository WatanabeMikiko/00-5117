/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma040;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.EcSalesTemporaryDataTransitionDao;
import jp.co.groony.hm.dto.EcSalesTemporaryDataTransition;
import jp.co.groony.hm.logic.EcSalesTemporaryLogic;
import jp.co.groony.hm.logic.HmDynamicTaskLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;


/**
 * 購入者一覧エクスポート　ロジック
 * @author ootsubo
 *
 */
public class Hmma04004Logic {
	
	/**
	 * 購入者一覧データ移行管理TBL DAO
	 */
	public EcSalesTemporaryDataTransitionDao ecSalesTemporaryDataTransitionDao;
	/**
	 * ダイナミックタスク制御用共通ロジック（API）
	 */
	public transient HmDynamicTaskLogic hmDynamicTaskLogic;
	
	/**
	 * 購入者一覧ロジック
	 */
	public transient EcSalesTemporaryLogic ecSalesTemporaryLogic;
	/**
	 * 購入者一覧情報エクスポートタスク機能ID
	 */
	private static final String DTASK_ECST_EXPORT_FID = "hmma04004";

	/**
	 * エクスポート処理
	 * @throws IOException 
	 */
	public void ecSalesTemporaryExport(final Hmma04004Page page) throws IOException{
		
		//購入者一覧情報移行管理TBLの更新
		EcSalesTemporaryDataTransition ecsTransitionDto = ecSalesTemporaryDataTransitionDao.selectById(page.getHansokuUserDto().getCompanyCd()); 
		if(null == ecsTransitionDto){
			//はじめてのデータ移行処理の場合は登録
			ecsTransitionDto = new EcSalesTemporaryDataTransition();
			ecsTransitionDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
			ecsTransitionDto.setEcstExportStatus(EcSalesTemporaryLogic.IMPEXP_STS_INDICATE);	//処理指示
			ecsTransitionDto.setEcstExportDatetime(null);
			ecsTransitionDto.setEcstExportAllcnt(0);
			ecsTransitionDto.setEcstExportCnt(0);
			ecsTransitionDto.setEcstExportErrcnt(0);
			ecsTransitionDto.setEcstExportPercent(0);
			ecsTransitionDto.setSysInfo(page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp(), page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp());
			insEcSalesTemporaryDataTransition(ecsTransitionDto);
		}else{
			//更新
			ecsTransitionDto.setEcstExportStatus(EcSalesTemporaryLogic.IMPEXP_STS_INDICATE);	//処理指示
			ecsTransitionDto.setEcstExportDatetime(null);
			ecsTransitionDto.setEcstExportAllcnt(0);
			ecsTransitionDto.setEcstExportCnt(0);
			ecsTransitionDto.setEcstExportErrcnt(0);
			ecsTransitionDto.setEcstExportPercent(0);
			ecsTransitionDto.setSysInfo(ecsTransitionDto.getRegUser(), ecsTransitionDto.getRegDate(), page.getHansokuUserDto().getHaUserId(), ecsTransitionDto.getTimestamp());
			updEcSalesTemporaryDataTransition(ecsTransitionDto);
		}
		
		//購入者一覧情報エクスポートタスク登録
		List<String> dtParamList = new ArrayList<String>();
		
		//パラメータ１：会社コード
		dtParamList.add(page.getHansokuUserDto().getCompanyCd().toString());
		
		/*
		 * パラメータ２→1文字をフラグに見立てる。
		 * 1.購入者名
		 * 2.購入者住所
		 * 3.購入者連絡先
		 */
		String param2 = "";	//
		if(page.ofNameChk) param2 = param2 + "1"; else	param2 = param2 + "0";
		if(page.ofAddressChk) param2 = param2 + "1"; else	param2 = param2 + "0";
		if(page.ofPhoneChk) param2 = param2 + "1"; else	param2 = param2 + "0";
		dtParamList.add(param2);
		
		//パラメータ３：店舗コード
		dtParamList.add(page.schOfficeCd == null ? null : page.schOfficeCd.toString());
		
		//パラメータ４：購入日（FROM）
		dtParamList.add(page.schEcstSalesDateFrom == null ? null : page.schEcstSalesDateFrom.toString());
		
		//パラメータ５：購入日（TO）
		dtParamList.add(page.schEcstSalesDateTo == null ? null : page.schEcstSalesDateTo.toString());

		//パラメータ６：ソートタイプ
		dtParamList.add(page.sortType04000);

		this.hmDynamicTaskLogic.registNonDelayDTask(
				DTASK_ECST_EXPORT_FID, page.getHansokuUserDto().getCompanyCd(), 
				null, dtParamList, page.getHansokuUserDto().getHaUserId());

		//エクスポート処理結果ファイルの削除
		GrFile.del(ecSalesTemporaryLogic.getExportResultFilePath(page.getHansokuUserDto().getCompanyCd()));
	}

	/**
	 * EcSalesTemporaryDataTransitionのデータを更新する
	 * @param ecstDto
	 */
	private void updEcSalesTemporaryDataTransition(EcSalesTemporaryDataTransition ecstDto) {
		this.ecSalesTemporaryDataTransitionDao.update(ecstDto);
	}

	/**
	 * EcSalesTemporaryDataTransitionにデータを登録する
	 * @param ecstDto
	 */
	private void insEcSalesTemporaryDataTransition(EcSalesTemporaryDataTransition ecstDto) {
		this.ecSalesTemporaryDataTransitionDao.insert(ecstDto);
	}
	
	/**
	 * EcSalesTemporaryDataTransitionからパラメータに対応するデータを取得する
	 * @param companyCd 会社コード
	 * @return
	 * @throws IOException 
	 */
	protected EcSalesTemporaryDataTransition selEcSalesTemporaryDataTransitionById(final Integer companyCd) throws IOException {

		EcSalesTemporaryDataTransition ecsTransitionDto = this.ecSalesTemporaryDataTransitionDao.selectById(companyCd);

		if(ecsTransitionDto == null) {
			ecsTransitionDto = new EcSalesTemporaryDataTransition();
		}
		ecsTransitionDto.setEcstExportResult(GrFile.readTextFile(ecSalesTemporaryLogic.getExportResultFilePath(companyCd), "UTF-8", true, 1000));
		
		//エクスポートファイル有無の設定
		ecsTransitionDto.setEcstExportExist(isExistExportFile(companyCd));

		return ecsTransitionDto;
	}

	/**
	 * 購入者一覧情報エクスポートファイルの有無
	 * @throws IOException
	 */
	public boolean isExistExportFile(final Integer companyCd) throws IOException{

		return GrFile.isExistFile(ecSalesTemporaryLogic.getExportFilePath(companyCd));

	}
}
