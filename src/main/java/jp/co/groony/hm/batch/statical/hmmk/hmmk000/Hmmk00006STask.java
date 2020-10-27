package jp.co.groony.hm.batch.statical.hmmk.hmmk000;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.List;

import org.apache.log4j.Logger;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.PointAddAddDao;
import jp.co.groony.hm.dao.SalesDao;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.PointAddAddDto;
import jp.co.groony.hm.dto.SalesDto;
import jp.co.groony.hm.logic.HmCommonLogic;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrFile;
import jp.co.groony.util.GrStr;

/**
 * 新ポイント加算バッチ
 *
 * @author kakuta
 *
 */
public abstract class Hmmk00006STask extends HmSTask {

    private static Logger clog = Logger.getLogger(Hmmk00006STask.class);

    /**
     * ポイント付与テーブルＤＡＯ
     */
    public PointAddAddDao pointAddAddDao;

    /**
     * 顧客テーブルDAO
     */
    public KokyakuDao kokyakuDao;

    /**
     * 売上テーブルDAO
     */
    public SalesDao salesDao;

	/**
	 * hmCommonLogic
	 */
    public HmCommonLogic hmCommonLogic;

    /**
     * バッチ処理の実行
     * @throws Exception
     */
    public void executeTask() throws IOException {

		clog.info("■■■■■新ポイント加算バッチSTART■■■■■");

		boolean wBootFlg = false;

		String wbootFilePath = "/var/www/default/hm-batch/hm-hmtl/stask/Hmmk00006STaskWBoot.ctl";

   		// 新ポイント加算バッチの２重起動制御ファイルの確認
		if( true == GrFile.isExistFile( wbootFilePath ) ) {
			clog.error( "新ポイント加算バッチの２重起動制御ファイル[" + wbootFilePath + "]が存在します。⇒プロセス終了" );
			wBootFlg = true;
			clog.info("■■■■■新ポイント加算バッチEND■■■■■");
			return;		//プロセス終了
		} else {
			//２重起動制御ファイルの生成
				Writer fw = new OutputStreamWriter( new FileOutputStream( wbootFilePath ), "UTF-8" );
				fw.write( GrDate.getSysDateTimeStr( "yyyy/MM/dd HH:mm" ) );
				fw.close();
				clog.info( "２重起動制御ファイル[" + wbootFilePath + "]を生成しました。" );
		}

		clog.info("[executeTask]タスクのメイン処理を開始します。 ");

		try {

			this.kokyakuPointAdd();

		} catch (Exception e) {
			this.exceptionPrint(e);

		} finally {

	        //２重起動制御ファイルの削除
	        if(false == wBootFlg){
				try {
		    		GrFile.del(wbootFilePath);
		    		clog.info("２重起動制御ファイルを削除しました。");
				} catch (IOException e) {
					exceptionPrint(e);
				}
	        }

		}

		clog.info("[executeTask]タスクのメイン処理を終了します。 ");
    }

    /**
     * ダミーメソッド
     * DBのトランザクションをautocommitにさせるため
     *
     */
    public void dummyProc(){

    }

	/**
	 * 更新処理
	 *
	 */
	public void kokyakuPointAdd() throws IOException {
		clog.info("■■■■■新ポイント付与処理START■■■■■");

		List<PointAddAddDto> pointAddList;

		pointAddList = this.pointAddAddDao.selectByAddFlagFalse();

		for(PointAddAddDto paaDto:pointAddList){

			SalesDto salDto = null;
			if(paaDto.getSalesNo() != 0){
				salDto = this.salesDao.selectById(paaDto.getCompanyCd(), paaDto.getOfficeCd(), paaDto.getTermId(), paaDto.getSalesNo());
			}else{
				salDto = this.salesDao.selectById(paaDto.getCompanyCd(), paaDto.getSubSalOfficeCd(), paaDto.getSubSalTermId(), paaDto.getSubSalesNo());
			}

			//売上が無い（同期処理前）の場合ポイント付与しない（できないから）
			if(salDto == null)continue;

			//売上の会員番号が未入力の場合は新規会員のため売上に会員番号を入れ更新
			if(GrStr.isBlank(salDto.getSalKaiinNo())){
				salDto.setSalKaiinNo(paaDto.getKyaKaiinNo());

				int cnt = this.salesDao.update(salDto);

				//更新できなかった場合はログを残す
				if(cnt == 0){
					clog.warn("売上テーブル更新失敗：会社コード［" + salDto.getCompanyCd() + "］店舗コード［" + salDto.getOfficeCd() + "］端末ID［" + salDto.getSalTermId() + "］レシート番号［" + salDto.getSalesNo() + "］会員番号（売上）［" + salDto.getSalKaiinNo() + "］会員番号（付与）［" + paaDto.getKyaKaiinNo() + "］");
					continue;
				}
			}

			//売上の会員番号とポイント付与の会員番号が一致しない場合はログを残す
			if(!paaDto.getKyaKaiinNo().equals(salDto.getSalKaiinNo())){
				clog.warn("会員番号不一致：会社コード［" + salDto.getCompanyCd() + "］店舗コード［" + salDto.getOfficeCd() + "］端末ID［" + salDto.getSalTermId() + "］レシート番号［" + salDto.getSalesNo() + "］会員番号（売上）［" + salDto.getSalKaiinNo() + "］会員番号（付与）［" + paaDto.getKyaKaiinNo() + "］");
				continue;
			}

			// 「会員登録空メールバッチ」での登録ポイント
			if (paaDto.isKaiinMailRegisterFlg()) {
				//売上の今回発生ポイントを付与ポイントとする（後処理でpoint_add_add.accrual_pointを売上「今回発生ポイント」で更新）
				paaDto.setAccrualPoint(salDto.getSalAccrualPoint());
			}

			//付与ポイント数計算
			Integer addPoint = (paaDto.getAccrualPoint() != null ? paaDto.getAccrualPoint() : 0 ) - (paaDto.getUsePoint() != null ? paaDto.getUsePoint() : 0 );

			// イーサロン専用カスタマイズ★100以下切捨て
//			// POSで対応を行うので解除
//			String posCustomizeEsalon = this.hmCommonLogic.getStrParam(salDto.getCompanyCd(), null, HmConst.POS_CUSTOMIZE_ESALON);
//			if(posCustomizeEsalon != null && posCustomizeEsalon.equals(HmConst.HM_CUSTOMIZE_ON)){
//				addPoint = (int)((double)(Math.floor((double)addPoint / 100)) * 100);
//			}

			//顧客取得
			KokyakuDto kyaDto = this.kokyakuDao.selectById(paaDto.getCompanyCd(), paaDto.getKokyakuCd());

			//顧客が無い場合ポイント付与しない（できないから）
			if(kyaDto == null) {
				clog.warn("顧客取得不可：会社コード［" + paaDto.getCompanyCd() + "］店舗コード［" + paaDto.getOfficeCd() + "］端末ID［" + paaDto.getTermId() + "］レシート番号［" + paaDto.getSalesNo() + "］会員番号［" + paaDto.getKyaKaiinNo() + "］");
				continue;
			}

			//元ポイント取得
			Integer oldPoint = kyaDto.getKyaPoint();
			if(oldPoint == null)oldPoint = 0;

			//付与後ポイント数計算
			Integer newPoint = oldPoint + addPoint;

			//ポイントの更新ログを残す
			clog.info("ポイント付与：会社コード［" + kyaDto.getCompanyCd() + "］顧客コード［" + kyaDto.getKokyakuCd() + "］元ポイント［" + oldPoint + "］付与ポイント［" + addPoint + "］付与後ポイント［" + newPoint + "］オフィスコード［" + salDto.getOfficeCd() + "］端末ID［" + salDto.getSalTermId() + "］レシート番号［" + salDto.getSalesNo() + "］");

			if (addPoint != 0) {
				//付与後ポイント設定
				kyaDto.setKyaPoint(newPoint);
				//更新ユーザー設定
				kyaDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
				//顧客更新
				this.kokyakuDao.update(kyaDto);
			} else {
				clog.debug("ポイント付与：0、顧客更新しない");
			}

			//ポイント付与
			//this.kokyakuDao.updateKyaPointAdd(pointAddDto.getCompanyCd(), pointAddDto.getKokyakuCd(), point, HmConst.BATCH_SYSTEM_USERID);

			//ポイント付与済みとして更新
			paaDto.setAddFlag(true);
			paaDto.setUpdUser(HmConst.BATCH_SYSTEM_USERID);
			this.pointAddAddDao.update(paaDto);

		}

		clog.info("■■■■■新ポイント付与処理END■■■■■");
	}

    /**
     * 例外ログ出力
     */
    protected void exceptionPrint( Exception e ){
    	clog.error("############################################################");
    	clog.error(e);
        StackTraceElement elements[] = e.getStackTrace();
        for (int i=0, n=elements.length; i<n; i++) {
        	clog.error(elements[i].getFileName() + ":" + elements[i].getLineNumber() + " ==> " +
                elements[i].getMethodName()+"()");
        }
        clog.error("############################################################");
    }
}
