/**
 *
 */
package jp.co.groony.hm.web.hmma.logic;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import jp.co.groony.hm.dao.KokyakuExpRfmAnalyzeDao;
import jp.co.groony.hm.dao.LetterTmpIndividualDao;
import jp.co.groony.hm.dao.MgTmpIndividualDao;
import jp.co.groony.hm.dao.RfValuesDao;
import jp.co.groony.hm.dao.RfmGroupDao;
import jp.co.groony.hm.dao.SendEnqTmpKokyakuDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.KokyakuExpRfmAnalyzeDto;
import jp.co.groony.hm.dto.RfValuesDto;
import jp.co.groony.hm.dto.RfmGroupDto;
import jp.co.groony.hm.web.hmma.HmmaLogic;
import jp.co.groony.util.GrDate;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * RFM分析　ロジック
 * @author shirokawa
 *
 */
public class RfmAnalyzeLogic extends HmmaLogic {

	/**
	 * RF値DAO
	 */
	public RfValuesDao rfValuesDao;

	/**
	 * RFMグループDAO
	 */
	public RfmGroupDao rfmGroupDao;

	/**
	 * 顧客マスタ拡張Dao(RFM分析用)
	 */
	public KokyakuExpRfmAnalyzeDao kokyakuExpRfmAnalyzeDao;

	/**
	 * 顧客マスタ拡張Dao(RFM分析用)
	 */
	public MgTmpIndividualDao mgTmpIndividualDao;

	/**
	 * 顧客マスタ拡張Dao(RFM分析用)
	 */
	public LetterTmpIndividualDao letterTmpIndividualDao;

	/**
	 * 顧客マスタ拡張Dao(RFM分析用)
	 */
	public SendEnqTmpKokyakuDao sendEnqTmpKokyakuDao;


	/**
	 * RFMグループ1名（優良顧客）
	 */
	private static final String RFG1_NAME = "優良顧客";

	/**
	 * RFMグループ2名（信頼顧客）
	 */
	private static final String RFG2_NAME = "信頼顧客";

	/**
	 * RFMグループ3名（お試し顧客）
	 */
	private static final String RFG3_NAME = "お試し顧客";

	/**
	 * RFMグループ4名（不満発生顧客）
	 */
	private static final String RFG4_NAME = "不満発生顧客";

	/**
	 * RFMグループ5名（事情発生顧客）
	 */
	private static final String RFG5_NAME = "事情発生顧客";

	/**
	 * RFMグループ6名（不信・不満顧客）
	 */
	private static final String RFG6_NAME = "不信・不満顧客";

	/**
	 * RFMグループ7名（他店顧客）
	 */
	private static final String RFG7_NAME = "他店顧客";

/*----------------------------------------------*/
/* メソッド（RF値）								*/
/*----------------------------------------------*/

	/**
	 * RF値取得
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @return
	 */
	public RfValuesDto selectRFValues(final Integer companyCd,final Integer tenpoGroupNo){
		return this.rfValuesDao.selectById(companyCd, tenpoGroupNo);
	}

	/**
	 * RF値設定
	 * @param rfMonthly
	 * @param paramRfvDto
	 * @param huDto
	 * @param tenpoGroupNo
	 * @param message
	 */
	public void setRfValues(final String rfMonthly, final RfValuesDto paramRfvDto, final HansokuUserDto huDto,final Integer tenpoGroupNo,final String message){

		RfValuesDto rfvDto;

		//元データが存在しない場合追加フラグを立てる
		boolean insrtFlg;
		if(paramRfvDto == null){
			rfvDto = new RfValuesDto();
			insrtFlg = true;
		}else{
			rfvDto = paramRfvDto;
			insrtFlg = false;
		}

		//RF値DTOの設定
		this.setRfvDtoData(rfMonthly, rfvDto);

		//追加フラグにより追加処理と更新処理に振り分ける
		if(insrtFlg){
			rfvDto.setCompanyCd(huDto.getCompanyCd());
			rfvDto.setRegUser(huDto.getHaUserId());
			rfvDto.setRegDate(GrDate.getSysTimestamp());
			rfvDto.setUpdUser(huDto.getHaUserId());
			rfvDto.setTimestamp(GrDate.getSysTimestamp());
			rfvDto.setTenpoGroupNo(tenpoGroupNo);
			//追加
			this.rfValuesDao.insert(rfvDto);
		}else{
			rfvDto.setUpdUser(huDto.getHaUserId());
			rfvDto.setTenpoGroupNo(tenpoGroupNo);
			try{
				//更新
				this.rfValuesDao.update(rfvDto);
			}catch (NotSingleRowUpdatedRuntimeException e){
				//排他エラー
				throw new SRuntimeException("Wapp0001");
			}
		}

		//RFMグループの設定
		RfmGroupDto rfgDto;

		//RFMグループ1の設定
		rfgDto = this.rfmGroupDao.selectByTenpoGroupNo(huDto.getCompanyCd(), 1,tenpoGroupNo);
		if(rfgDto == null){
			insrtFlg = true;
			rfgDto = new RfmGroupDto();
			rfgDto.setRfgCd(1);
			rfgDto.setCompanyCd(huDto.getCompanyCd());
			rfgDto.setRegUser(huDto.getHaUserId());
			rfgDto.setRegDate(GrDate.getSysTimestamp());
			rfgDto.setTimestamp(GrDate.getSysTimestamp());
		}else{
			insrtFlg = false;
		}
		//データ設定
		rfgDto = this.createRfmGroupDto(rfgDto,rfvDto,1);
		rfgDto.setUpdUser(huDto.getHaUserId());
		//既存の値がない場合は追加、ある場合は更新
		if(insrtFlg){
			rfgDto.setTenpoGroupNo(tenpoGroupNo);
			this.rfmGroupDao.insert(rfgDto);
		}else{
			this.rfmGroupDao.update(rfgDto);
		}

		//RFMグループ2の設定
		rfgDto = this.rfmGroupDao.selectByTenpoGroupNo(huDto.getCompanyCd(), 2,tenpoGroupNo);
		if(rfgDto == null){
			insrtFlg = true;
			rfgDto = new RfmGroupDto();
			rfgDto.setRfgCd(2);
			rfgDto.setCompanyCd(huDto.getCompanyCd());
			rfgDto.setRegUser(huDto.getHaUserId());
			rfgDto.setRegDate(GrDate.getSysTimestamp());
			rfgDto.setTimestamp(GrDate.getSysTimestamp());
		}else{
			insrtFlg = false;
		}
		//データ設定
		rfgDto = this.createRfmGroupDto(rfgDto,rfvDto,2);
		rfgDto.setUpdUser(huDto.getHaUserId());
		//既存の値がない場合は追加、ある場合は更新
		if(insrtFlg){
			rfgDto.setTenpoGroupNo(tenpoGroupNo);
			this.rfmGroupDao.insert(rfgDto);
		}else{
			this.rfmGroupDao.update(rfgDto);
		}

		//RFMグループ3の設定
		rfgDto = this.rfmGroupDao.selectByTenpoGroupNo(huDto.getCompanyCd(), 3,tenpoGroupNo);
		if(rfgDto == null){
			insrtFlg = true;
			rfgDto = new RfmGroupDto();
			rfgDto.setRfgCd(3);
			rfgDto.setCompanyCd(huDto.getCompanyCd());
			rfgDto.setRegUser(huDto.getHaUserId());
			rfgDto.setRegDate(GrDate.getSysTimestamp());
			rfgDto.setTimestamp(GrDate.getSysTimestamp());
		}else{
			insrtFlg = false;
		}
		//データ設定
		rfgDto = this.createRfmGroupDto(rfgDto,rfvDto,3);
		rfgDto.setUpdUser(huDto.getHaUserId());
		//既存の値がない場合は追加、ある場合は更新
		if(insrtFlg){
			rfgDto.setTenpoGroupNo(tenpoGroupNo);
			this.rfmGroupDao.insert(rfgDto);
		}else{
			this.rfmGroupDao.update(rfgDto);
		}

		//RFMグループ4の設定
		rfgDto = this.rfmGroupDao.selectByTenpoGroupNo(huDto.getCompanyCd(), 4,tenpoGroupNo);
		if(rfgDto == null){
			insrtFlg = true;
			rfgDto = new RfmGroupDto();
			rfgDto.setRfgCd(4);
			rfgDto.setCompanyCd(huDto.getCompanyCd());
			rfgDto.setRegUser(huDto.getHaUserId());
			rfgDto.setRegDate(GrDate.getSysTimestamp());
			rfgDto.setTimestamp(GrDate.getSysTimestamp());
		}else{
			insrtFlg = false;
		}
		//データ設定
		rfgDto = this.createRfmGroupDto(rfgDto,rfvDto,4);
		rfgDto.setUpdUser(huDto.getHaUserId());
		//既存の値がない場合は追加、ある場合は更新
		if(insrtFlg){
			rfgDto.setTenpoGroupNo(tenpoGroupNo);
			this.rfmGroupDao.insert(rfgDto);
		}else{
			this.rfmGroupDao.update(rfgDto);
		}

		//RFMグループ5の設定
		rfgDto = this.rfmGroupDao.selectByTenpoGroupNo(huDto.getCompanyCd(), 5,tenpoGroupNo);
		if(rfgDto == null){
			insrtFlg = true;
			rfgDto = new RfmGroupDto();
			rfgDto.setRfgCd(5);
			rfgDto.setCompanyCd(huDto.getCompanyCd());
			rfgDto.setRegUser(huDto.getHaUserId());
			rfgDto.setRegDate(GrDate.getSysTimestamp());
			rfgDto.setTimestamp(GrDate.getSysTimestamp());
		}else{
			insrtFlg = false;
		}
		//データ設定
		rfgDto = this.createRfmGroupDto(rfgDto,rfvDto,5);
		rfgDto.setUpdUser(huDto.getHaUserId());
		//既存の値がない場合は追加、ある場合は更新
		if(insrtFlg){
			rfgDto.setTenpoGroupNo(tenpoGroupNo);
			this.rfmGroupDao.insert(rfgDto);
		}else{
			this.rfmGroupDao.update(rfgDto);
		}

		//RFMグループ6の設定
		rfgDto = this.rfmGroupDao.selectByTenpoGroupNo(huDto.getCompanyCd(), 6,tenpoGroupNo);
		if(rfgDto == null){
			insrtFlg = true;
			rfgDto = new RfmGroupDto();
			rfgDto.setRfgCd(6);
			rfgDto.setCompanyCd(huDto.getCompanyCd());
			rfgDto.setRegUser(huDto.getHaUserId());
			rfgDto.setRegDate(GrDate.getSysTimestamp());
			rfgDto.setTimestamp(GrDate.getSysTimestamp());
		}else{
			insrtFlg = false;
		}
		//データ設定
		rfgDto = this.createRfmGroupDto(rfgDto,rfvDto,6);
		rfgDto.setUpdUser(huDto.getHaUserId());
		//既存の値がない場合は追加、ある場合は更新
		if(insrtFlg){
			rfgDto.setTenpoGroupNo(tenpoGroupNo);
			this.rfmGroupDao.insert(rfgDto);
		}else{
			this.rfmGroupDao.update(rfgDto);
		}

		//RFMグループ7の設定
		rfgDto = this.rfmGroupDao.selectByTenpoGroupNo(huDto.getCompanyCd(), 7,tenpoGroupNo);
		if(rfgDto == null){
			insrtFlg = true;
			rfgDto = new RfmGroupDto();
			rfgDto.setRfgCd(7);
			rfgDto.setCompanyCd(huDto.getCompanyCd());
			rfgDto.setRegUser(huDto.getHaUserId());
			rfgDto.setRegDate(GrDate.getSysTimestamp());
			rfgDto.setTimestamp(GrDate.getSysTimestamp());
		}else{
			insrtFlg = false;
		}
		//データ設定
		rfgDto = this.createRfmGroupDto(rfgDto,rfvDto,7);
		rfgDto.setUpdUser(huDto.getHaUserId());
		//既存の値がない場合は追加、ある場合は更新
		if(insrtFlg){
			rfgDto.setTenpoGroupNo(tenpoGroupNo);
			this.rfmGroupDao.insert(rfgDto);
		}else{
			this.rfmGroupDao.update(rfgDto);
		}

		//メッセージ表示
		FacesMessageUtil.addInfoMessage(message);

		return;

	}

	/**
	 * RF値設定
	 * @param rfMonthly
	 * @param paramRfvDto
	 * @return
	 */
	public RfValuesDto setTempRfValues(final String rfMonthly, final RfValuesDto rfvDto){
		return this.setRfvDtoData(rfMonthly,rfvDto);
	}

	/**
	 * RF値DTOの値設定
	 * @param rfMonthly
	 * @param rfvDto
	 * @return
	 */
	private RfValuesDto setRfvDtoData(String rfMonthly,RfValuesDto rfvDto){

		//選択された調査範囲により値を設定
		if(rfMonthly.equals("1")){
			//1ヵ月
			rfvDto.setRfvR3(10);
			rfvDto.setRfvR2(20);
			rfvDto.setRfvR1(30);
			rfvDto.setRfvF3From(15);
			rfvDto.setRfvF3To(999999999);
			rfvDto.setRfvF2From(3);
			rfvDto.setRfvF2To(14);
			rfvDto.setRfvF1From(1);
			rfvDto.setRfvF1To(2);
			rfvDto.setRfvFDays(30);
		}else if(rfMonthly.equals("3")){
			//3ヵ月
			rfvDto.setRfvR3(30);
			rfvDto.setRfvR2(60);
			rfvDto.setRfvR1(90);
			rfvDto.setRfvF3From(15);
			rfvDto.setRfvF3To(999999999);
			rfvDto.setRfvF2From(3);
			rfvDto.setRfvF2To(14);
			rfvDto.setRfvF1From(1);
			rfvDto.setRfvF1To(2);
			rfvDto.setRfvFDays(90);
		}else if(rfMonthly.equals("6")){
			//6ヵ月
			rfvDto.setRfvR3(60);
			rfvDto.setRfvR2(120);
			rfvDto.setRfvR1(180);
			rfvDto.setRfvF3From(15);
			rfvDto.setRfvF3To(999999999);
			rfvDto.setRfvF2From(3);
			rfvDto.setRfvF2To(14);
			rfvDto.setRfvF1From(1);
			rfvDto.setRfvF1To(2);
			rfvDto.setRfvFDays(180);
		}else if(rfMonthly.equals("12")){
			//1年
			rfvDto.setRfvR3(120);
			rfvDto.setRfvR2(240);
			rfvDto.setRfvR1(360);
			rfvDto.setRfvF3From(15);
			rfvDto.setRfvF3To(999999999);
			rfvDto.setRfvF2From(3);
			rfvDto.setRfvF2To(14);
			rfvDto.setRfvF1From(1);
			rfvDto.setRfvF1To(2);
			rfvDto.setRfvFDays(360);
		}else if(rfMonthly.equals("24")){
			//2年
			rfvDto.setRfvR3(240);
			rfvDto.setRfvR2(480);
			rfvDto.setRfvR1(720);
			rfvDto.setRfvF3From(15);
			rfvDto.setRfvF3To(999999999);
			rfvDto.setRfvF2From(3);
			rfvDto.setRfvF2To(14);
			rfvDto.setRfvF1From(1);
			rfvDto.setRfvF1To(2);
			rfvDto.setRfvFDays(720);
		}
		return rfvDto;
	}

/*----------------------------------------------*/
/* メソッド（RFM分析）							*/
/*----------------------------------------------*/

	/**
	 * RFM分析結果取得（RFMグループ設定無し、期間中全取得、RF値のみ（SQL軽量化のため累計やその他項目無し））
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param days
	 * @param mgTargetArea
	 * @param mgTargetSex
	 * @param mgTargetTantou
	 * @param mgTargetJob
	 * @param mgTargetGene
	 * @return
	 */
	public List<KokyakuExpRfmAnalyzeDto> selectRfmAnalyze(final Integer companyCd,final Integer tenpoGroupNo,final Integer days,final String mgTargetArea,final String mgTargetSex,final String mgTargetTantou,final String mgTargetJob,final String mgTargetGene){

		Timestamp staTime = GrDate.strToTimestamp( "1970-01-01", "yyyy-MM-dd" );
		Timestamp endTime = GrDate.getSysTimestamp();

		return this.kokyakuExpRfmAnalyzeDao.selectByDate(companyCd, tenpoGroupNo, staTime, endTime, mgTargetArea, mgTargetSex, mgTargetTantou, mgTargetJob, mgTargetGene);
	}

	/**
	 * RFMグループコードから顧客リスト取得
	 * ※件数取得はgetCntを使用してください
	 * @param companyCd			会社コード
	 * @param tenpoGroupNo		店舗グループNO
	 * @param rfgCd				RFMグループコード
	 * @param mgTargetArea		対象 エリア
	 * @param mgTargetSex		対象 性別
	 * @param mgTargetTantou	対象 担当スタッフID
	 * @param mgTargetJob		対象 職業
	 * @param mgTargetGene		対象 年代
	 * @param sortType
	 * @param dispCntFrom
	 * @param dispCnt
	 * @return 登録件数
	 * @throws Exception
	 */
	public List<KokyakuExpRfmAnalyzeDto> getKokyakuExp(Integer companyCd, Integer tenpoGroupNo, Integer rfgCd, String mgTargetArea, String mgTargetSex, String mgTargetTantou, String mgTargetJob, String mgTargetGene, String sortType, int dispCntFrom, int dispCnt ) throws Exception{

		//RFMグループ情報の取得
		RfmGroupDto rfgDto = this.rfmGroupDao.selectById(companyCd, tenpoGroupNo, rfgCd);

		//RF値により対象顧客情報取得
		List<Timestamp> termList = this.getRfTerm( rfgDto, rfgCd );
		Timestamp rDateFrom = termList.get(0);
		Timestamp rDateTo = termList.get(1);
		Timestamp fDateTo = termList.get(2);
		List<KokyakuExpRfmAnalyzeDto> kokyakuExpRfmAnalyzeItems = this.kokyakuExpRfmAnalyzeDao.selectByRfValue(companyCd, tenpoGroupNo, rDateFrom, rDateTo, rfgDto.getRfgFFrom(), rfgDto.getRfgFTo(), fDateTo, mgTargetArea, mgTargetSex, mgTargetTantou, mgTargetJob, mgTargetGene, sortType, dispCntFrom, dispCnt);

		return kokyakuExpRfmAnalyzeItems;
	}

	/**
	 * RFMグループコードから顧客件数取得
	 * ※リスト取得はgetKokyakuExpを使用してください
	 * @param companyCd			会社コード
	 * @param tenpoGroupNo		店舗グループNO
	 * @param rfgCd				RFMグループコード
	 * @param mgTargetArea		対象 エリア
	 * @param mgTargetSex		対象 性別
	 * @param mgTargetTantou	対象 担当スタッフID
	 * @param mgTargetJob		対象 職業
	 * @param mgTargetGene		対象 年代
	 * @return 登録件数
	 */
	public int getCnt(Integer companyCd, Integer tenpoGroupNo, Integer rfgCd, String mgTargetArea, String mgTargetSex, String mgTargetTantou, String mgTargetJob, String mgTargetGene){

		//RFMグループ情報の取得
		RfmGroupDto rfgDto = this.rfmGroupDao.selectById(companyCd, tenpoGroupNo, rfgCd);

		//RF値により対象顧客情報取得
		List<Timestamp> termList = this.getRfTerm( rfgDto, rfgCd );
		Timestamp rDateFrom = termList.get(0);
		Timestamp rDateTo = termList.get(1);
		Timestamp fDateTo = termList.get(2);
		return this.kokyakuExpRfmAnalyzeDao.selCntByRfValue(companyCd, tenpoGroupNo, rDateFrom, rDateTo, rfgDto.getRfgFFrom(), rfgDto.getRfgFTo(), fDateTo, mgTargetArea, mgTargetSex, mgTargetTantou, mgTargetJob, mgTargetGene);
	}

	/**
	 * RFMグループコードから顧客リスト取得2（RF値一時利用rfvDto・絞込条件付き）
	 * ※件数取得はgetCnt2を使用してください
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param rfgCd
	 * @param rfvDto
	 * @param mgTargetArea
	 * @param mgTargetSex
	 * @param mgTargetTantou
	 * @param mgTargetJob
	 * @param mgTargetGene
	 * @param sortType
	 * @param dispCntFrom
	 * @param dispCnt
	 * @return
	 */
	public List<KokyakuExpRfmAnalyzeDto> getKokyakuExp2(Integer companyCd, Integer tenpoGroupNo, Integer rfgCd, RfValuesDto rfvDto, String mgTargetArea, String mgTargetSex, String mgTargetTantou,	 String mgTargetJob, String mgTargetGene, String sortType, int dispCntFrom, int dispCnt ){

		//RFMグループを一時RF値から作成
		RfmGroupDto rfgDto = this.createRfmGroupDto(null,rfvDto,rfgCd);

		//RF値により対象顧客情報取得
		List<Timestamp> termList = this.getRfTerm( rfgDto, rfgCd );
		Timestamp rDateFrom = termList.get(0);
		Timestamp rDateTo = termList.get(1);
		Timestamp fDateTo = termList.get(2);
		List<KokyakuExpRfmAnalyzeDto> kokyakuExpRfmAnalyzeItems = this.kokyakuExpRfmAnalyzeDao.selectByRfValue(companyCd, tenpoGroupNo, rDateFrom, rDateTo, rfgDto.getRfgFFrom(), rfgDto.getRfgFTo(), fDateTo, mgTargetArea, mgTargetSex, mgTargetTantou, mgTargetJob, mgTargetGene, sortType, dispCntFrom, dispCnt);

		return kokyakuExpRfmAnalyzeItems;
	}

	/**
	 * RFMグループコードから顧客件数取得2（RF値一時利用rfvDto・絞込条件付き）
	 * ※リスト取得はgetKokyakuExp2を使用してください
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @param rfgCd
	 * @return
	 */
	public int getCnt2(Integer companyCd, Integer tenpoGroupNo, Integer rfgCd, RfValuesDto rfvDto, String mgTargetArea, String mgTargetSex, String mgTargetTantou, String mgTargetJob, String mgTargetGene){

		//RFMグループを一時RF値から作成
		RfmGroupDto rfgDto = this.createRfmGroupDto(null,rfvDto,rfgCd);

		//RF値により対象顧客情報取得
		List<Timestamp> termList = this.getRfTerm( rfgDto, rfgCd );
		Timestamp rDateFrom = termList.get(0);
		Timestamp rDateTo = termList.get(1);
		Timestamp fDateTo = termList.get(2);
		return this.kokyakuExpRfmAnalyzeDao.selCntByRfValue(companyCd, tenpoGroupNo, rDateFrom, rDateTo, rfgDto.getRfgFFrom(), rfgDto.getRfgFTo(), fDateTo, mgTargetArea, mgTargetSex, mgTargetTantou, mgTargetJob, mgTargetGene);
	}


/*----------------------------------------------*/
/* メソッド（その他）							*/
/*----------------------------------------------*/

	/**
	 * RF値とRFグループコードからRFグループを作成する
	 * @param rfgDto
	 * @param rfvDto
	 * @param rfgCd
	 * @return
	 */
	private RfmGroupDto createRfmGroupDto(RfmGroupDto rfgDto,RfValuesDto rfvDto,Integer rfgCd){
		if(rfgDto == null)rfgDto = new RfmGroupDto();
		switch(rfgCd){
		case 1:
			//R3F3
			rfgDto.setRfgRFrom(0);
			rfgDto.setRfgRTo(rfvDto.getRfvR3());
			rfgDto.setRfgFFrom(rfvDto.getRfvF3From());
			rfgDto.setRfgFTo(rfvDto.getRfvF3To());
			rfgDto.setRfvFDays(rfvDto.getRfvFDays());
			break;
		case 2:
			//R3F2
			rfgDto.setRfgRFrom(0);
			rfgDto.setRfgRTo(rfvDto.getRfvR3());
			rfgDto.setRfgFFrom(rfvDto.getRfvF2From());
			rfgDto.setRfgFTo(rfvDto.getRfvF2To());
			rfgDto.setRfvFDays(rfvDto.getRfvFDays());
			break;
		case 3:
			//R3F1
			rfgDto.setRfgRFrom(0);
			rfgDto.setRfgRTo(rfvDto.getRfvR3());
			rfgDto.setRfgFFrom(rfvDto.getRfvF1From());
			rfgDto.setRfgFTo(rfvDto.getRfvF1To());
			rfgDto.setRfvFDays(rfvDto.getRfvFDays());
			break;
		case 4:
			//R2F3
			rfgDto.setRfgRFrom(rfvDto.getRfvR3()+1);
			rfgDto.setRfgRTo(rfvDto.getRfvR2());
			rfgDto.setRfgFFrom(rfvDto.getRfvF3From());
			rfgDto.setRfgFTo(rfvDto.getRfvF3To());
			rfgDto.setRfvFDays(rfvDto.getRfvFDays());
			break;
		case 5:
			//R2F2 1
			rfgDto.setRfgRFrom(rfvDto.getRfvR3()+1);
			rfgDto.setRfgRTo(rfvDto.getRfvR2());
			rfgDto.setRfgFFrom(rfvDto.getRfvF1From());
			rfgDto.setRfgFTo(rfvDto.getRfvF2To());
			rfgDto.setRfvFDays(rfvDto.getRfvFDays());
			break;
		case 6:
			//R1F3
			rfgDto.setRfgRFrom(rfvDto.getRfvR2()+1);
			rfgDto.setRfgRTo(rfvDto.getRfvR1());
			rfgDto.setRfgFFrom(rfvDto.getRfvF3From());
			rfgDto.setRfgFTo(rfvDto.getRfvF3To());
			rfgDto.setRfvFDays(rfvDto.getRfvFDays());
			break;
		case 7:
			//R1F2 1
			rfgDto.setRfgRFrom(rfvDto.getRfvR2()+1);
			rfgDto.setRfgRTo(rfvDto.getRfvR1());
			rfgDto.setRfgFFrom(rfvDto.getRfvF1From());
			rfgDto.setRfgFTo(rfvDto.getRfvF2To());
			rfgDto.setRfvFDays(rfvDto.getRfvFDays());
			break;
		default:

		}
		return rfgDto;
	}


	/**
	 * RFMグループの顧客名
	 * @return
	 */
	public String getRfgKokyakuName(Integer rfgCd){
		//RFMグループコードがNULLの場合、何も入れずにリターン
		if(rfgCd == null)return "";

		//RFMグループコードごとの顧客名を設定する
		String ret;
		switch(rfgCd){
		case 1:
			ret = RFG1_NAME;
			break;
		case 2:
			ret = RFG2_NAME;
			break;
		case 3:
			ret = RFG3_NAME;
			break;
		case 4:
			ret = RFG4_NAME;
			break;
		case 5:
			ret = RFG5_NAME;
			break;
		case 6:
			ret = RFG6_NAME;
			break;
		case 7:
			ret = RFG7_NAME;
			break;
		default:
			ret = "";
		}
		return ret;
	}

	/**
	 * RFMグループコードから顧客をメルマガの顧客テンポラリに登録する
	 * @param companyCd		会社コード
	 * @param tenpoGroupNo		店舗グループNO
	 * @param rfgCd			RFMグループコード
	 * @param rfvDto			RF値DTO
	 * @param mgTargetArea		対象 エリア
	 * @param mgTargetSex		対象 性別
	 * @param mgTargetTantou	対象 担当スタッフID
	 * @param mgTargetJob		対象 職業
	 * @param mgTargetGene		対象 年代
	 * @param sessionId			セッションID
	 * @param userId			販促ユーザID
	 * @return 登録件数
	 */
	public int regKokyakuToMgTmp(Integer companyCd, Integer tenpoGroupNo, Integer rfgCd, RfValuesDto rfvDto,
			String mgTargetArea, String mgTargetSex, String mgTargetTantou, String mgTargetJob, String mgTargetGene,
			String sessionId, String userId){

		//RFMグループを一時RF値から作成
		RfmGroupDto rfgDto = this.createRfmGroupDto(null,rfvDto,rfgCd);

//		//RFMグループ情報の取得
//		RfmGroupDto rfgDto = this.rfmGroupDao.selectById(companyCd, tenpoGroupNo, rfgCd);

		//RF値により対象顧客情報取得
		List<Timestamp> termList = this.getRfTerm( rfgDto, rfgCd );
		Timestamp rDateFrom = termList.get(0);
		Timestamp rDateTo = termList.get(1);
		Timestamp fDateTo = termList.get(2);
		int cnt = this.kokyakuExpRfmAnalyzeDao.insertMgTmptByRfValue(companyCd, tenpoGroupNo, rDateFrom, rDateTo,
				rfgDto.getRfgFFrom(), rfgDto.getRfgFTo(), fDateTo, mgTargetArea, mgTargetSex, mgTargetTantou, mgTargetJob,
				mgTargetGene, sessionId, userId);

		return cnt;
	}

	/**
	 * RFMグループコードから顧客を簡単宛名の顧客テンポラリに登録する
	 * @param companyCd		会社コード
	 * @param tenpoGroupNo		店舗グループNO
	 * @param rfgCd			RFMグループコード
	 * @param rfvDto			RF値DTO
	 * @param mgTargetArea		対象 エリア
	 * @param mgTargetSex		対象 性別
	 * @param mgTargetTantou	対象 担当スタッフID
	 * @param mgTargetJob		対象 職業
	 * @param mgTargetGene		対象 年代
	 * @param sessionId		セッションID
	 * @param userId			販促ユーザID
	 * @return 登録件数
	 */
	public int regKokyakuToLetterTmp(Integer companyCd, Integer tenpoGroupNo, Integer rfgCd, RfValuesDto rfvDto,
			String mgTargetArea, String mgTargetSex, String mgTargetTantou, String mgTargetJob, String mgTargetGene,
			String sessionId, String userId){

		//RFMグループを一時RF値から作成
		RfmGroupDto rfgDto = this.createRfmGroupDto(null,rfvDto,rfgCd);

//		//RFMグループ情報の取得
//		RfmGroupDto rfgDto = this.rfmGroupDao.selectById(companyCd, tenpoGroupNo, rfgCd);

		//RF値により対象顧客情報取得
		List<Timestamp> termList = this.getRfTerm( rfgDto, rfgCd );
		Timestamp rDateFrom = termList.get(0);
		Timestamp rDateTo = termList.get(1);
		Timestamp fDateTo = termList.get(2);
		int cnt = this.kokyakuExpRfmAnalyzeDao.insertLetterTmptByRfValue(companyCd, tenpoGroupNo, rDateFrom, rDateTo,
				rfgDto.getRfgFFrom(), rfgDto.getRfgFTo(), fDateTo, mgTargetArea, mgTargetSex, mgTargetTantou, mgTargetJob,
				mgTargetGene, sessionId, userId);
		return cnt;
	}

	/**
	 * RFMグループコードから顧客をアンケートの顧客テンポラリに登録する
	 * @param companyCd		会社コード
	 * @param tenpoGroupNo		店舗グループNO
	 * @param rfgCd			RFMグループコード
	 * @param rfvDto			RF値DTO
	 * @param mgTargetArea		対象 エリア
	 * @param mgTargetSex		対象 性別
	 * @param mgTargetTantou	対象 担当スタッフID
	 * @param mgTargetJob		対象 職業
	 * @param mgTargetGene		象 年代
	 * @param sessionId			セッションID
	 * @param userId			販促ユーザID
	 * @return 登録件数
	 */
	public int regKokyakuToEnqTmp(Integer companyCd, Integer tenpoGroupNo, Integer rfgCd, RfValuesDto rfvDto,
			String mgTargetArea, String mgTargetSex, String mgTargetTantou, String mgTargetJob, String mgTargetGene,
			String sessionId, String userId){

		//RFMグループを一時RF値から作成
		RfmGroupDto rfgDto = this.createRfmGroupDto(null,rfvDto,rfgCd);

//		//RFMグループ情報の取得
//		RfmGroupDto rfgDto = this.rfmGroupDao.selectById(companyCd, tenpoGroupNo, rfgCd);

		//RF値により対象顧客情報取得
		List<Timestamp> termList = this.getRfTerm( rfgDto, rfgCd );
		Timestamp rDateFrom = termList.get(0);
		Timestamp rDateTo = termList.get(1);
		Timestamp fDateTo = termList.get(2);
		int cnt = this.kokyakuExpRfmAnalyzeDao.insertEnqTmptByRfValue(companyCd, tenpoGroupNo, rDateFrom, rDateTo,
				rfgDto.getRfgFFrom(), rfgDto.getRfgFTo(), fDateTo, mgTargetArea, mgTargetSex, mgTargetTantou, mgTargetJob,
				mgTargetGene, sessionId, userId);
		return cnt;
	}

	/**
	 * 顧客情報取得の範囲を設定。
	 * @param rfgDto
	 * @return
	 */
	private List<Timestamp> getRfTerm( final RfmGroupDto rfgDto, final Integer rfgCd ) {

		List<Timestamp> retList = new ArrayList<Timestamp>();

		//RF期間内の最新来店日（to）
		retList.add( GrDate.addDate(GrDate.getSysTimestamp(), 0-rfgDto.getRfgRFrom()) );

		//RF期間内の最新来店日（from）
		//「不信・不満顧客」(rfgCd = 6)、「他店顧客」(rfgCd = 7)の範囲について上限が無くなった
		if( rfgCd >= 6 ) {
			//過去全てを参照するために日付の最小値として1970-01-01を使う
			retList.add( GrDate.strToTimestamp( "1970-01-01", "yyyy-MM-dd" ) );
		} else {
			retList.add( GrDate.addDate(GrDate.getSysTimestamp(), 0-rfgDto.getRfgRTo()) );
		}
		retList.add( GrDate.getSysTimestamp() );

		return retList;
	}

	/**
	 * メルマガテンポラリ配信顧客の削除
	 * @param sessionId
	 */
	public void deleteMgTmpIndividual(String sessionId) {

		this.mgTmpIndividualDao.deleteBySessionId(sessionId);
	}

	/**
	 * 簡単宛名テンポラリ配信顧客の削除
	 * @param sessionId
	 */
	public void deleteLetterTmpIndividual(String sessionId) {

		this.letterTmpIndividualDao.deleteBySessionId(sessionId);
	}

	/**
	 * アンケートテンポラリ配信顧客の削除
	 * @param sessionId
	 */
	public void deleteEnqTmpKokyaku(String sessionId) {

		this.sendEnqTmpKokyakuDao.deleteBySessionId(sessionId);
	}

}
