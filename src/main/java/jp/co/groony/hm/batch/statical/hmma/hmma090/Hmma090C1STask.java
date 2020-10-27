package jp.co.groony.hm.batch.statical.hmma.hmma090;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.batch.statical.HmSTask;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.KokyakuSimpleRegDelRirekiDao;
import jp.co.groony.hm.dao.PosSystemManageDao;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.KokyakuSimpleRegDelRirekiDto;
import jp.co.groony.hm.dto.PosSystemManageDto;
import jp.co.groony.util.GrDate;

import org.apache.log4j.Logger;

/**
 * 新規客簡易登録 削除バッチ
 * @author m.kayahara
 * 
 */
public abstract class Hmma090C1STask extends HmSTask {

    private static Logger clog = Logger.getLogger(Hmma090C1STask.class);
    
    /**
     * POS管理DAO
     */
    public PosSystemManageDao posSystemManageDao;
    
    /**
     * 顧客DAO
     */
    public KokyakuDao kokyakuDao;
    
    /**
     * 簡易登録顧客削除履歴DAO
     */
    public KokyakuSimpleRegDelRirekiDao kokyakuSimpleRegDelRirekiDao;
    
    /**
     * バッチ処理の実行
     * @throws Exception 
     */
    public void executeTask() {
    	
		clog.info("[executeTask]タスクのメイン処理を開始します。 ");
    	
		try {
			// DB更新
			this.executeTaskDetail();
		} catch (Exception e) {
			this.exceptionPrint(e);
		}
		
		clog.info("[executeTask]タスクのメイン処理を終了します。 ");
    }

    /**
	 * バッチ実行 処理
	 */
	private void executeTaskDetail() throws Exception {
		
		clog.info("■■■■■新規客簡易登録削除 処理START■■■■■");
		
		// 削除対象の顧客データの取得
		List<KokyakuDto> targetKokyakuList = null;
		targetKokyakuList = selectSimpleRegDeleteKokyaku();
		if( null != targetKokyakuList ) {
			// 削除対象の顧客データの履歴登録
			this.insertKokyakuSimpleRegDelRireki( targetKokyakuList );
		
			// 顧客テーブルから対象ユーザを削除
			this.deleteSimpleRegKokyaku( targetKokyakuList );
		}
		
		
		clog.info("■■■■■新規客簡易登録削除 END■■■■■");
	}

    /**
	 * 新規客簡易登録 削除対象顧客の検索
	 */
	private List<KokyakuDto> selectSimpleRegDeleteKokyaku() throws Exception {
		
		List<KokyakuDto> resultKokyakuDtoList = new ArrayList<KokyakuDto>();
		List<PosSystemManageDto>  posSystemManageDtoList = posSystemManageDao.selectAll();
		for( PosSystemManageDto posDto :  posSystemManageDtoList ) {
			
			List<KokyakuDto>  kokyakuList =  kokyakuDao.selectByKyaSimpleRegDeleteKokyakuList(
													posDto.getCompanyCd(), 
													posDto.getOfficeCd(), 
													posDto.getPsmSimpleKyaDelGracePeriodKbn() );
			if( null != kokyakuList )  {
				resultKokyakuDtoList.addAll(kokyakuList);
			}
		}
		return resultKokyakuDtoList;
	}
	
    /**
	 * 新規客簡易登録 削除対象顧客の履歴データ登録
	 */
	private void insertKokyakuSimpleRegDelRireki( List<KokyakuDto> kokyakuDtoList ) throws Exception {
		for( KokyakuDto dto :  kokyakuDtoList ) {
			
			// KokyakuDtoを簡易顧客削除用DTOへ変更する
			KokyakuSimpleRegDelRirekiDto insertData = toKokyakuSimpleRegDelRirekiDao(dto);
			if( null != insertData ) {
				kokyakuSimpleRegDelRirekiDao.insert(insertData);
				clog.info("顧客コード:" + insertData.getKokyakuCd() + "の顧客を履歴テーブルに保存しました");
			}
		}
	}

    /**
	 * 新規客簡易登録 削除対象顧客の削除
	 */
	private void deleteSimpleRegKokyaku( List<KokyakuDto> kokyakuDtoList ) throws Exception {
		for( KokyakuDto dto :  kokyakuDtoList ) {
			kokyakuDao.delete(dto);
			clog.info("顧客コード:" + dto.getKokyakuCd() + "をKokyakuテーブルから削除しました");
		}
	}
	
	
    /**
	 * 顧客削除履歴データを生成します。
	 */
	private KokyakuSimpleRegDelRirekiDto toKokyakuSimpleRegDelRirekiDao( KokyakuDto dto ) 
	{
		KokyakuSimpleRegDelRirekiDto resultDto = new KokyakuSimpleRegDelRirekiDto();
		if( null != dto ) {
			resultDto.setKokyakuCd(dto.getKokyakuCd());
			resultDto.setCompanyCd(dto.getCompanyCd());
			resultDto.setKyaKbn(dto.getKyaKbn());
			resultDto.setKyaTantouCd(dto.getKyaTantouCd());
			resultDto.setKyaName(dto.getKyaName());
			resultDto.setKyaFurigana(dto.getKyaFurigana());
			resultDto.setKyaKeisyo(dto.getKyaKeisyo());
			resultDto.setKyaSex(dto.getKyaSex());
			resultDto.setKyaBType(dto.getKyaBType());
			resultDto.setKyaPostNo1(dto.getKyaPostNo());
			resultDto.setKyaAddCd(dto.getKyaAddCd());
			resultDto.setKyaAddress1(dto.getKyaAddress1());
			resultDto.setKyaAddress2(dto.getKyaAddress2());
			resultDto.setKyaBirthday(dto.getKyaBirthday());
			resultDto.setKyaTel1(dto.getKyaTel1());
			resultDto.setKyaMTel1(dto.getKyaMTel1());
			resultDto.setKyaFax1(dto.getKyaFax1());
			resultDto.setKyaHpUrl(dto.getKyaHpUrl());
			resultDto.setKyaMailAddress(dto.getKyaMailAddress());
			resultDto.setKyaKaiinNo(dto.getKyaKaiinNo());
			resultDto.setKyaSyokugyoCd(dto.getKyaSyokugyoCd());
			resultDto.setKyaKinmuSakiMei(dto.getKyaKinmuSakiMei());
			resultDto.setKyaBsyo(dto.getKyaBsyo());
			resultDto.setKyaYakusyoku(dto.getKyaYakusyoku());
			resultDto.setKyaKinmuSakiAdd1(dto.getKyaKinmuSakiAdd1());
			resultDto.setKyaKinmuSakiTel1(dto.getKyaKinmuSakiTel1());
			resultDto.setKyaBikou(dto.getKyaBikou());
			resultDto.setKyaGyosyuCd(dto.getKyaGyosyuCd());
			resultDto.setKyaRenmei1Sei(dto.getKyaRenmei1Sei());
			resultDto.setKyaRenmei2Sei(dto.getKyaRenmei2Sei());
			resultDto.setKyaRenmei3Sei(dto.getKyaRenmei3Sei());
			resultDto.setKyaRenmei4Sei(dto.getKyaRenmei4Sei());
			resultDto.setKyaTanName(dto.getKyaTanName());
			resultDto.setKyaTanMail(dto.getKyaTanMail());
			resultDto.setKyaTanTel1(dto.getKyaTanTel1());
			resultDto.setKyaTanMTel1(dto.getKyaTanMTel1());
			resultDto.setKyaTanAge(dto.getKyaTanAge());
			resultDto.setKyaTanSex(dto.getKyaTanSex());
			resultDto.setKyaTanYaku(dto.getKyaTanYaku());
			resultDto.setKyaTanBikou(dto.getKyaTanBikou());
			resultDto.setKyaKetName(dto.getKyaKetName());
			resultDto.setKyaKetMail(dto.getKyaKetMail());
			resultDto.setKyaKetTel1(dto.getKyaKetTel1());
			resultDto.setKyaKetMTel1(dto.getKyaKetMTel1());
			resultDto.setKyaKetAge(dto.getKyaKetAge());
			resultDto.setKyaKetSex(dto.getKyaKetSex());
			resultDto.setKyaKetYaku(dto.getKyaKetYaku());
			resultDto.setKyaKetBikou(dto.getKyaKetBikou());
			resultDto.setKyaDaiName(dto.getKyaDaiName());
			resultDto.setKyaDaiMail(dto.getKyaDaiMail());
			resultDto.setKyaDaiTel1(dto.getKyaDaiTel1());
			resultDto.setKyaDaiMTel1(dto.getKyaDaiMTel1());
			resultDto.setKyaDaiSex(dto.getKyaDaiSex());
			resultDto.setKyaDaiYaku(dto.getKyaDaiYaku());
			resultDto.setKyaDaiBikou(dto.getKyaDaiBikou());
			resultDto.setKyaShohon(dto.getKyaShohon());
			resultDto.setKyaEmp(dto.getKyaEmp());
			resultDto.setKyaNensyou(dto.getKyaNensyou());
			resultDto.setKyaLastPurchaseDate(dto.getKyaLastPurchaseDate());
			resultDto.setMgFlg(dto.isMgFlg());
			resultDto.setEnqFlg(dto.isEnqFlg());
			resultDto.setRegUser(dto.getRegUser());
			resultDto.setRegDate(dto.getRegDate());
			resultDto.setUpdUser(dto.getUpdUser());
			resultDto.setUpdDate(dto.getTimestamp()); // 顧客DTOのI/F名と異なるので注意
			resultDto.setKyaTel2(dto.getKyaTel2());
			resultDto.setKyaTel3(dto.getKyaTel3());
			resultDto.setKyaMTel2(dto.getKyaMTel2());
			resultDto.setKyaMTel3(dto.getKyaMTel3());
			resultDto.setKyaBsyoDmFlg(dto.isKyaBsyoDmFlg());
			resultDto.setKyaYakusyokuDmFlg(dto.isKyaYakusyokuDmFlg());
			resultDto.setDmAddressKbn(dto.getDmAddressKbn());
			resultDto.setKyaKinmuSakiDmFlg(dto.isKyaKinmuSakiDmFlg());
			resultDto.setKyaRenmei1Mei(dto.getKyaRenmei1Mei());
			resultDto.setKyaRenmei2Mei(dto.getKyaRenmei2Mei());
			resultDto.setKyaRenmei3Mei(dto.getKyaRenmei3Mei());
			resultDto.setKyaRenmei4Mei(dto.getKyaRenmei4Mei());
			resultDto.setKyaNameSei(dto.getKyaNameSei());
			resultDto.setKyaNameMei(dto.getKyaNameMei());
			resultDto.setKyaNendai(dto.getKyaNendai());
			resultDto.setMakKbn(dto.getMakKbn());
			resultDto.setKyaAddress3(dto.getKyaAddress3());
			resultDto.setKyaKashira(dto.getKyaKashira());
			resultDto.setKyaFax2(dto.getKyaFax2());
			resultDto.setKyaFax3(dto.getKyaFax3());
			resultDto.setKyaPostNo2(dto.getKyaPostNo2());
			resultDto.setKyaKinmuSakiPost1(dto.getKyaKinmuSakiPost1());
			resultDto.setKyaKinmuSakiPost2(dto.getKyaKinmuSakiPost2());
			resultDto.setKyaKinmuSakiAddCd(dto.getKyaKinmuSakiAddCd());
			resultDto.setKyaKinmuSakiAdd2(dto.getKyaKinmuSakiAdd2());
			resultDto.setKyaKinmuSakiAdd3(dto.getKyaKinmuSakiAdd3());
			resultDto.setKyaKinmuSakiTel2(dto.getKyaKinmuSakiTel2());
			resultDto.setKyaKinmuSakiTel3(dto.getKyaKinmuSakiTel3());
			resultDto.setKyaTanTel2(dto.getKyaTanTel2());
			resultDto.setKyaTanTel3(dto.getKyaTanTel3());
			resultDto.setKyaTanMTel2(dto.getKyaTanMTel2());
			resultDto.setKyaTanMTel3(dto.getKyaTanMTel3());
			resultDto.setKyaTanBsyo(dto.getKyaTanBsyo());
			resultDto.setKyaTanBuka(dto.getKyaTanBuka());
			resultDto.setKyaTanRegDate(dto.getKyaTanRegDate());
			resultDto.setKyaKetTel2(dto.getKyaKetTel2());
			resultDto.setKyaKetTel3(dto.getKyaKetTel3());
			resultDto.setKyaKetMTel2(dto.getKyaKetMTel2());
			resultDto.setKyaKetMTel3(dto.getKyaKetMTel3());
			resultDto.setKyaKetBuka(dto.getKyaKetBuka());
			resultDto.setKyaDaiTel2(dto.getKyaDaiTel2());
			resultDto.setKyaDaiTel3(dto.getKyaDaiTel3());
			resultDto.setKyaDaiMTel2(dto.getKyaDaiMTel2());
			resultDto.setKyaDaiMTel3(dto.getKyaDaiMTel3());
			resultDto.setKyaDaiRegDate(dto.getKyaDaiRegDate());
			resultDto.setKyaMailGrpCd(dto.getKyaMailGrpCd());
			resultDto.setKyaKetBsyo(dto.getKyaKetBsyo());
			resultDto.setKyaKetRegDate(dto.getKyaKetRegDate());
			resultDto.setKyaDaiAge(dto.getKyaDaiAge());
			resultDto.setKyaVisitCount(dto.getKyaVisitCount());
			resultDto.setKirSearchKey(dto.getKirSearchKey());
			resultDto.setKyaMailSendErrorCount(dto.getKyaMailSendErrorCount());
			resultDto.setKyaTantouName("");  //顧客DTOになし
			// resultDto.setInitKounyuDay(); //顧客DTOになし
			resultDto.setKyaPoint(dto.getKyaPoint());
			// resultDto.setInitKounyuCnt(); //顧客DTOになし
			resultDto.setKyaPass(dto.getKyaPass());
			resultDto.setKyaStorageFolderName(dto.getKyaStorageFolderName());
			resultDto.setKyaReservationMailDays(dto.getKyaReservationMaildays());
			resultDto.setKyaMyTenpo(dto.getKyaMyTenpo());
			resultDto.setKyaVisitAvg(dto.getKyaVisitAvg());
			resultDto.setKyaKaiinFirstLoginFlg(dto.isKyaKaiinFirstLoginFlg());
			resultDto.setRegKbn(dto.getRegKbn());
			resultDto.setKyaKarte(dto.getKyaKarte());
			resultDto.setKyaKarteUpdUser("");  //顧客DTOになし
			// resultDto.setKyaKarteUpdDate(); //顧客DTOになし
			resultDto.setKyaAge(dto.getKyaAge());
			resultDto.setKyaTempBirthday(dto.getKyaTempBirthday());
			resultDto.setKyaTelSearch("");     //顧客DTOになし
			resultDto.setKyaPublicKaiinNo(dto.getKyaPublicKaiinNo());
			resultDto.setKyaRegOfficeCd(dto.getKyaRegOfficeCd());
			resultDto.setKyaDelDate(GrDate.getSysTimestamp());
			resultDto.setKyaDmFlg(dto.isKyaDmFlg());
		}
		return resultDto;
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
