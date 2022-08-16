/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma008;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.TimeUnit;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.DmSenderDao;
import jp.co.groony.hm.dao.KokyakuDao;
import jp.co.groony.hm.dao.KokyakuSKey;
import jp.co.groony.hm.dao.LetterTmpIndividualDao;
import jp.co.groony.hm.dao.PrintRegularType1Dao;
import jp.co.groony.hm.dao.PrintRegularType2Dao;
import jp.co.groony.hm.dao.PrintUserSealDao;
import jp.co.groony.hm.dao.PrintUserTypeDao;
import jp.co.groony.hm.dto.DmSenderDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KokyakuDto;
import jp.co.groony.hm.dto.PrintRegularType1Dto;
import jp.co.groony.hm.dto.PrintRegularType2Dto;
import jp.co.groony.hm.dto.PrintUserSealDto;
import jp.co.groony.hm.dto.PrintUserTypeDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;
import jp.co.groony.util.GrStr;

/**
 * DM用紙の設定共通ロジック
 * @author ikemoto
 *
 */
public class Hmma008Logic extends HmmaLogic {



	/**
	 * 顧客TBL DAO
	 */
	public KokyakuDao kokyakuDao;

	/**
	 * 印刷の種類１ DAO
	 */
	public PrintRegularType1Dao printRegularType1Dao;

	/**
	 * 印刷の種類２ DAO
	 */
	public PrintRegularType2Dao printRegularType2Dao;

	/**
	 * 差出人 DAO
	 */
	public DmSenderDao dmSenderDao;

	/**
	 * 差出人 DAO
	 */
	public PrintUserTypeDao printUserTypeDao;

	/**
	 * ユーザ定義シールDao
	 */
	public PrintUserSealDao printUserSealDao;

	/**
	 * テンポラリ配信リストのDAO
	 */
	public LetterTmpIndividualDao letterTmpIndividualDao;


	protected final int BUFFER_SIZE = 4096;
	/**
	 * 用紙種類１のリストを取得
	 *
	 * @param companyCd
	 * @return
	 */
	public List<FormListDto> getType1List(Integer companyCd, String putTypeKbn) {

		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		final List<PrintRegularType1Dto> t1List = printRegularType1Dao.selectAll();

		for(PrintRegularType1Dto t1Dto : (List<PrintRegularType1Dto>) t1List)
		{
			final FormListDto fldto = new FormListDto(t1Dto.getPrt1Name(), t1Dto.getPrt1No());
			formList.add(fldto);
		}

		//ユーザ定義用紙が登録されている場合はリストに追加
		List<FormListDto> putList = this.getUserPaperList(companyCd, putTypeKbn);
		if (putList != null && putList.size() > 0) {
			final FormListDto fldto = new FormListDto("ユーザ定義用紙", HmConst.DM_USER_PAPER);
			formList.add(fldto);
		}
		return formList;
	}

	/**
	 * 用紙種類１のリストを取得
	 * 宛名シール以外
	 * @param companyCd
	 * @return
	 */
	public List<FormListDto> getType1ListNotSheeru(Integer companyCd, String putTypeKbn) {

		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		final List<PrintRegularType1Dto> t1List = printRegularType1Dao.selectAll();

		for(PrintRegularType1Dto t1Dto : (List<PrintRegularType1Dto>) t1List)
		{
			if (!HmConst.DM_SHIIRU.equals(t1Dto.getPrt1No())) {
				final FormListDto fldto = new FormListDto(t1Dto.getPrt1Name(), t1Dto.getPrt1No());
				formList.add(fldto);
			}
		}

		//ユーザ定義用紙が登録されている場合はリストに追加
		List<FormListDto> putList = this.getUserPaperList(companyCd, putTypeKbn);
		if (putList != null && putList.size() > 0) {
			final FormListDto fldto = new FormListDto("ユーザ定義用紙", HmConst.DM_USER_PAPER);
			formList.add(fldto);
		}
		return formList;
	}

	/**
	 * 用紙種類２のリストを取得
	 *
	 * @param companyCd
	 * @param prt1No
	 * @return
	 */
	public List<FormListDto> getType2List(Integer companyCd, String prt1No, String putTypeKbn) {

		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		if (GrStr.isBlank(prt1No)) {
			return formList;
		}

		//ユーザ定義用紙
		if (HmConst.DM_USER_PAPER.equals(prt1No)) {
			return this.getUserPaperList(companyCd, putTypeKbn);
		} else {
			//定形用紙
			final List<PrintRegularType2Dto> t2List = printRegularType2Dao.selectByPrt1No(prt1No);

			for(PrintRegularType2Dto t2Dto : (List<PrintRegularType2Dto>) t2List)
			{
				final FormListDto fldto = new FormListDto(t2Dto.getPrt2Name(), t2Dto.getPrt2No());
				formList.add(fldto);
			}
			if(HmConst.DM_SHIIRU.equals(prt1No)){
				// 20110208 shimajiri ユーザ定義シール追加
				final List<PrintUserSealDto> sealList = this.printUserSealDao.selectByCompany(companyCd);
				for(PrintUserSealDto dto : sealList){
					final FormListDto fldto = new FormListDto(dto.getPusName(), "u_" + dto.getPusNo());
					formList.add(fldto);
				}
			}

		}

		return formList;
	}

	/**
	 * 差出人のリストを取得
	 *
	 * @param companyCd
	 * @return
	 */
	public List<FormListDto> getSenderList(Integer companyCd) {

		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		final List<DmSenderDto> dsList = dmSenderDao.selectByCompanyCd(companyCd);

		for(DmSenderDto dsDto : (List<DmSenderDto>) dsList)
		{
			final FormListDto fldto;
			//氏名があれば氏名を、氏名がなければ会社名をリストに表示する
			if (GrStr.isBlank(dsDto.getDmsName())) {
				fldto = new FormListDto(dsDto.getDmsCoName(), dsDto.getDmsNo().toString());
			} else {
				fldto = new FormListDto(dsDto.getDmsName(), dsDto.getDmsNo().toString());
			}
			formList.add(fldto);
		}

		return formList;
	}

	/**
	 * ユーザ定義用紙の取得
	 * @param companyCd
	 * @return
	 */
	private List<FormListDto> getUserPaperList(Integer companyCd, String putTypeKbn) {

		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		final List<PrintUserTypeDto> putList = printUserTypeDao.selectByCompanyCdPutTypeKbn(companyCd, putTypeKbn);

		for(PrintUserTypeDto putDto : (List<PrintUserTypeDto>) putList)
		{
			final FormListDto fldto = new FormListDto(putDto.getPutName(), putDto.getPutNo().toString());
			formList.add(fldto);
		}

		return formList;
	}

	/**
	 * 出力対象顧客件数
	 *
	 * @param mgTargetKbn
	 * @param kokyakuList
	 * @param mgExceptKokyakuItems
	 * @param mgIndividualKokyakuItems
	 * @return
	 */
	public int getKokyakuCnt(String mgTargetKbn, List<KokyakuDto> kokyakuList,
			List<KokyakuDto> mgExceptKokyakuItems, List<KokyakuDto> mgIndividualKokyakuItems) {

		//絞り込み指定
		if (HmConst.MG_TARGETKBN_KOKYAKU.equals(mgTargetKbn)) {

			//除外顧客なし
			if (mgExceptKokyakuItems == null || mgExceptKokyakuItems.size() == 0) {
				if (kokyakuList != null) {
					return kokyakuList.size();
				} else {
					return 0;
				}
			}
			int expCnt = 0;
			//絞り込み顧客数 - 除外顧客数
			for(KokyakuDto kokyakuDto : (List<KokyakuDto>) kokyakuList) {
				for(KokyakuDto expKokyakuDto : (List<KokyakuDto>) mgExceptKokyakuItems) {
					if (expKokyakuDto.getKokyakuCd().equals(kokyakuDto.getKokyakuCd())) {
						expCnt++;
						break;
					}
				}
			}
			if (kokyakuList != null) {
				return kokyakuList.size() - expCnt;
			} else {
				return 0;
			}

		} else {
			//個別指定顧客数
			if (mgIndividualKokyakuItems != null) {
				return mgIndividualKokyakuItems.size();
			} else {
				return 0;
			}
		}

	}
	/**
	 * 絞りお込条件による顧客の取得
	 * @param skey
	 * @return
	 */
	public List<KokyakuDto> getKokyakuList(KokyakuSKey skey, List<Integer> koList) {
		return kokyakuDao.selPageBySchKey(skey, HmConst.SORT_KYA_ADDRESS_ASC, 0, 2147483647, koList);
	}

	/**
	 * 差出人の取得
	 * @param companyCd
	 * @param dmsNo
	 * @return
	 */
	public DmSenderDto getDmSender(int companyCd, Integer dmsNo) {
		if (dmsNo == null) {
			return new DmSenderDto();
		}
		return dmSenderDao.selectById(companyCd, dmsNo);
	}

	/**
	 * 顧客検索
	 * @return
	 */
	public KokyakuDto selKokyaku(final Integer companyCd, final Integer kokyakuCd){

		return this.kokyakuDao.selectById(companyCd, kokyakuCd);
	}


	/**
	 * テンポラリ配信リストの削除
	 *
	 * @param sessionId
	 * @return
	 */
    public void delTmpIndividualBySessionId(String sessionId) {

		this.letterTmpIndividualDao.deleteBySessionId(sessionId);
    }

	/**
	 * テンポラリから顧客の取得(来店動機、累計売上高、累計来店回数あり)
	 * 画面で「担当者＋代表者(様)※2部印刷」が選択された場合
	 * 1件の顧客につき担当者用、代表者用の2レコード返す
	 *
	 * @param sessionId
	 * @param dispCntFrom
	 * @param dispCnt
	 * @param sortType
	 * @return
	 */
	public List<KokyakuDto> selTmpIndividualBy2RecordWithCompanyCd(String sessionId, int dispCntFrom, int dispCnt, String sortType, int companyCd ) {

		return this.kokyakuDao.selecBy2RecordLetterWithCompanyCd(sessionId, dispCntFrom, dispCnt, sortType, companyCd);
	}

	/**
	 * テンポラリから顧客の取得(来店動機、累計売上高、累計来店回数あり)
	 * 画面で「担当者＋代表者(様)※2部印刷」以外が選択された場合
	 * 1件の顧客につき１レコード返す
	 *
	 * @param sessionId
	 * @param dispCntFrom
	 * @param dispCnt
	 * @param sortType
	 * @return
	 */
	public List<KokyakuDto> selTmpIndividualBy1RecordWithCompanyCd(String sessionId, int dispCntFrom, int dispCnt, String sortType, int companyCd ) {

		return this.kokyakuDao.selectBy1RecordLetterWithCompanyCd(sessionId, dispCntFrom, dispCnt, sortType, companyCd);
	}

	/**
	 * ユーザ定義用紙の取得
	 * @param companyCd
	 * @param dmsNo
	 * @return
	 */
	public PrintUserTypeDto getPrintUserType(Integer companyCd, Integer putNo) {

		PrintUserTypeDto printUserTypeDto = this.printUserTypeDao.select(putNo, companyCd);

		return printUserTypeDto;
	}

	/**
	 * ユーザ定義用紙（シール）の取得
	 * @param companyCd
	 * @param pusNo
	 * @return
	 */
	public PrintUserSealDto getPrintUserSeal(Integer companyCd, Integer pusNo){

		PrintUserSealDto printUserSeal = this.printUserSealDao.selectById(pusNo, companyCd);

		return printUserSeal;
	}

	/**
	 * シェルコマンド実行完了待ち用タイマータスククラス
	 */
	class TimeOutTimerTask extends TimerTask {
		private Process process;
		public boolean isTimeout = false;

		public TimeOutTimerTask(Process process) {
			this.process = process;
		}

		@Override
		public void run() {
			isTimeout = true;
			process.destroy();
		}
	}

	/**
	 * APサーバでシェルコマンドを実行する
	 * 実行完了をタイマーで待つ
	 * @param cmdline
	 * @param timeoutSec
	 * @return コマンド実行結果値
	 */
    public Integer doProcOnApSvr(String cmdline, Integer timeoutSec) throws IOException, InterruptedException {
		Process process = Runtime.getRuntime().exec(cmdline);
		TimeOutTimerTask tott = new TimeOutTimerTask(process);
		Timer timer = new Timer();
		timer.schedule(tott, TimeUnit.SECONDS.toMillis(10));
		Integer result = 0;
		try {
			result = process.waitFor();
		} catch(InterruptedException e) {
			throw(e);
		} finally {
			timer.cancel();
		}
		return result;
    }
}
