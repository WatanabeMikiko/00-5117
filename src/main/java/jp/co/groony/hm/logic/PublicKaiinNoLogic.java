package jp.co.groony.hm.logic;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.PublicKaiinNoNumberingPartsDao;
import jp.co.groony.hm.dao.PublicKaiinNoNumberingPartsDetailsDao;
import jp.co.groony.hm.dao.PublicKaiinNoNumberingSettingDao;
import jp.co.groony.hm.dao.SequenceDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.PublicKaiinNoNumberingPartsDetailsDto;
import jp.co.groony.hm.dto.PublicKaiinNoNumberingPartsDto;
import jp.co.groony.hm.dto.PublicKaiinNoNumberingSettingDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * 公開会員番号ロジック
 * @author shirokawa
 */
public class PublicKaiinNoLogic {

	/**
	 * 会社DAO
	 */
	public CompanyDao companyDao;
	
	/**
	 * オフィスDAO
	 */
	public OfficeDao officeDao;
	
	/**
	 * シーケンスDAO
	 */
	public SequenceDao sequenceDao;
	
	/**
	 * 公開会員番号発番部品DAO
	 */
	public PublicKaiinNoNumberingPartsDao publicKaiinNoNumberingPartsDao;
	
	/**
	 * 公開会員番号発番部品明細DAO
	 */
	public PublicKaiinNoNumberingPartsDetailsDao publicKaiinNoNumberingPartsDetailsDao;
	
	/**
	 * 公開会員番号発番設定DAO
	 */
	public PublicKaiinNoNumberingSettingDao publicKaiinNoNumberingSettingDao;
	
	/**
	 * 部品区分 一括連番("1")
	 */
	public static final String PARTS_KBN_COMPANY_NUMBER = "1";
	/**
	 * 部品区分 一括固定値("2")
	 */
	public static final String PARTS_KBN_COMPANY_FIXED_VALUE = "2";
	/**
	 * 部品区分 店舗連番("3")
	 */
	public static final String PARTS_KBN_OFFICE_NUMBER = "3";
	/**
	 * 部品区分 店舗固定値("4")
	 */
	public static final String PARTS_KBN_OFFICE_FIXED_VALUE = "4";
	
	/**
	 * シーケンス名（一括連番）
	 */
	public static final String SEQUENCE_NAME_COMPANY = "public_kaiin_no_numbering_parts_c{company_cd}_seq";
	/**
	 * シーケンス名（店舗毎連番）
	 */
	public static final String SEQUENCE_NAME_OFFICE = "public_kaiin_no_numbering_parts_details_c{company_cd}_o{office_cd}_seq";
	
	/**
	 * Exceptionコード オフィスコードNULL(店舗毎設定がある場合)
	 */
	public static final int EXCEPTION_CODE_OFFICE_CD_NULL = 1;
	/**
	 * Exceptionコード シーケンスが連番の桁数を超えた
	 */
	public static final int EXCEPTION_CODE_SEQUENCE_DIGIT_OVER = 2;
	/**
	 * Exceptionコード その他エラー
	 */
	public static final int EXCEPTION_CODE_OTHER_ERROR = 3;
	
	/**
	 * 店舗毎の設定が存在するか判別する
	 * @param companyCd
	 * @return
	 */
	public boolean isOfficePublicKaiinNoSetting(Integer companyCd){
		
		return this.publicKaiinNoNumberingSettingDao.selectIsExistsOfficeSetting(companyCd);
		
	}
	
	/**
	 * 店舗毎固定値が設定されている状態で、指定店舗の店舗毎固定値が入っているか
	 *  店舗毎固定値設定なし:true
	 *  店舗毎固定値設定有りかつ入力有り:true
	 *  店舗毎固定値設定有りかつ入力なし:false
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public boolean isOfficeFixedValue(Integer companyCd, Integer officeCd){
		
		//設定されている店舗固定値を取得する
		List<PublicKaiinNoNumberingPartsDto> pknpList = this.publicKaiinNoNumberingPartsDao.selectSettingByCompanyCdPartsKbn(companyCd, PARTS_KBN_OFFICE_FIXED_VALUE);
		//設定されていなかった場合はtrue
		if(pknpList == null || pknpList.size() == 0){
			return true;
		}
		PublicKaiinNoNumberingPartsDto pknp = pknpList.get(0);
		//指定店舗の部品明細を取得する
		PublicKaiinNoNumberingPartsDetailsDto pknpd = this.publicKaiinNoNumberingPartsDetailsDao.selectById(pknp.getCompanyCd(), pknp.getPknpPartsCd(), officeCd);
		//店舗毎固定値が入っていた場合はtrue
		if(pknpd != null && !GrStr.isBlank(pknpd.getPknpdFixedValue())){
			return true;
		}
		//店舗毎固定値が設定されていて、指定店舗の店舗毎固定値が入っていない場合はfalse
		return false;
		
	}
	
	/**
	 * 新しい公開会員番号を発行する
	 * @param companyCd
	 * @param officeCd
	 * @param haUserId
	 * @return
	 * @throws PublicKaiinNoLogicException
	 */
	public String getNewPublicKaiinNo(Integer companyCd, Integer officeCd, String haUserId) throws PublicKaiinNoLogicException{
		
		//部品が存在しないか
		if(!this.publicKaiinNoNumberingPartsDao.selectIsExistsByCompanyCd(companyCd)){
			//部品が存在しない＝初期設定されていない なので初期設定させるために公開会員番号発番部品取得のロジックを動かす。
			this.getPublicKaiinNoNumberingPartsList(companyCd, haUserId);
		}
		
		//店舗毎の設定がある場合、オフィスコードが入っていないとだめ
		if(this.publicKaiinNoNumberingSettingDao.selectIsExistsOfficeSetting(companyCd)){
			if(officeCd == null){
				throw new PublicKaiinNoLogicException(EXCEPTION_CODE_OFFICE_CD_NULL);
			}
		}
		
		List<PublicKaiinNoNumberingPartsDto> pknpList = this.publicKaiinNoNumberingPartsDao.selectSettingByCompanyCd(companyCd);
		
		if(pknpList == null || pknpList.size() == 0){
			//設定なし（任意で設定していないだけなのでエラーじゃない）
			return "";
		}
		
		String publicKaiinNo = "";
		
		for(PublicKaiinNoNumberingPartsDto pknpDto : pknpList){
			
			if(PARTS_KBN_COMPANY_NUMBER.equals(pknpDto.getPknpPartsKbn())){
				//一括連番
				//10の桁数乗-1が最大値
				int maxSequenceValue = Double.valueOf(Math.pow(10,pknpDto.getPknpDigit())).intValue() - 1;
				//次のシーケンスを取得した場合、最大値を超えないかチェックを行う（超えてしまう場合、シーケンスの値を取得しない）
				Integer lastVal = this.sequenceDao.getLastValue(pknpDto.getPknpSequenceName()) + 1;
				if(lastVal > maxSequenceValue){
					throw new PublicKaiinNoLogicException(EXCEPTION_CODE_SEQUENCE_DIGIT_OVER);
				}
				//シーケンスの値取得
				Integer sequenceValue = this.sequenceDao.getNextval(pknpDto.getPknpSequenceName());
				//シーケンスの最大値チェックを行う
				if(sequenceValue > maxSequenceValue){
					throw new PublicKaiinNoLogicException(EXCEPTION_CODE_SEQUENCE_DIGIT_OVER);
				}
				//0埋めする
				String sequenceValueStr = "000000000" + sequenceValue.toString();
				sequenceValueStr = sequenceValueStr.substring(sequenceValueStr.length() - pknpDto.getPknpDigit(),sequenceValueStr.length());
				//公開会員番号に0埋めしたシーケンスの値を設定する
				publicKaiinNo += sequenceValueStr;
			}else if(PARTS_KBN_COMPANY_FIXED_VALUE.equals(pknpDto.getPknpPartsKbn())){
				//一括固定値
				//公開会員番号に固定値を設定する
				if(!GrStr.isBlank(pknpDto.getPknpFixedValue())){
					publicKaiinNo += pknpDto.getPknpFixedValue();
				}
			}else if(PARTS_KBN_OFFICE_NUMBER.equals(pknpDto.getPknpPartsKbn())){
				//店舗毎連番
				//公開会員番号発番部品明細を取得する
				PublicKaiinNoNumberingPartsDetailsDto pknpdDto = this.publicKaiinNoNumberingPartsDetailsDao.selectById(pknpDto.getCompanyCd(), pknpDto.getPknpPartsCd(), officeCd);
				//取得できないとき作成して再取得する
				if(pknpdDto == null){
					//公開会員番号明細（店舗毎連番）作成
					this.createPknpdOfficeNumber(pknpDto, officeCd, haUserId);
					//公開会員番号発番部品明細を取得する
					pknpdDto = this.publicKaiinNoNumberingPartsDetailsDao.selectById(pknpDto.getCompanyCd(), pknpDto.getPknpPartsCd(), officeCd);
				}
				//シーケンスの値取得
				Integer sequenceValue = this.sequenceDao.getNextval(pknpdDto.getPknpdSequenceName());
				//10の桁数乗-1が最大値
				int maxSequenceValue = Double.valueOf(Math.pow(10,pknpDto.getPknpDigit())).intValue() - 1;
				//シーケンスの最大値チェックを行う
				if(sequenceValue > maxSequenceValue){
					throw new PublicKaiinNoLogicException(EXCEPTION_CODE_SEQUENCE_DIGIT_OVER);
				}
				//0埋めする
				String sequenceValueStr = "000000000" + sequenceValue.toString();
				sequenceValueStr = sequenceValueStr.substring(sequenceValueStr.length() - pknpDto.getPknpDigit(),sequenceValueStr.length());
				//公開会員番号に0埋めしたシーケンスの値を設定する
				publicKaiinNo += sequenceValueStr;
			}else if(PARTS_KBN_OFFICE_FIXED_VALUE.equals(pknpDto.getPknpPartsKbn())){
				//店舗毎固定値
				//公開会員番号発番部品明細を取得する
				PublicKaiinNoNumberingPartsDetailsDto pknpdDto = this.publicKaiinNoNumberingPartsDetailsDao.selectById(pknpDto.getCompanyCd(), pknpDto.getPknpPartsCd(), officeCd);
				//取得できないとき作成して再取得する
				if(pknpdDto == null){
					//公開会員番号明細（店舗毎固定値）作成
					this.createPknpdOfficeFixedValue(pknpDto, officeCd, haUserId);
					//公開会員番号発番部品明細を取得する
					pknpdDto = this.publicKaiinNoNumberingPartsDetailsDao.selectById(pknpDto.getCompanyCd(), pknpDto.getPknpPartsCd(), officeCd);
				}
				//公開会員番号に固定値を設定する
				if(!GrStr.isBlank(pknpdDto.getPknpdFixedValue())){
					publicKaiinNo += pknpdDto.getPknpdFixedValue();
				}
			}
			
		}
		
		return publicKaiinNo;
		
	}
	
	/**
	 * 公開会員番号発番部品取得
	 * @param companyCd
	 * @param haUserId
	 * @return
	 */
	public List<PublicKaiinNoNumberingPartsDto> getPublicKaiinNoNumberingPartsList(Integer companyCd, String haUserId){
		
		List<PublicKaiinNoNumberingPartsDto> pknpList = new ArrayList<PublicKaiinNoNumberingPartsDto>();
		
		//初期設定フラグ
		boolean initializeFlg = false;
		
		//会社内の公開会員番号発番部品を全て取得する
		List<PublicKaiinNoNumberingPartsDto> selectPknpList = this.publicKaiinNoNumberingPartsDao.selectByCompanyCd(companyCd);
		
		//公開会員番号発番部品が取得できないときは初期設定するため初期設定フラグをtrueにする
		if(selectPknpList == null || selectPknpList.size() == 0){
			initializeFlg = true;
			selectPknpList = new ArrayList<PublicKaiinNoNumberingPartsDto>();
		}
		
		//一括連番・店舗毎連番の処理
		PublicKaiinNoNumberingPartsDto pknpNumberDto = null;
		for(PublicKaiinNoNumberingPartsDto selectPknpDto : selectPknpList){
			//一括連番または店舗毎連番の場合処理を行う
			if(PARTS_KBN_COMPANY_NUMBER.equals(selectPknpDto.getPknpPartsKbn()) || PARTS_KBN_OFFICE_NUMBER.equals(selectPknpDto.getPknpPartsKbn())){
				if(pknpNumberDto != null){
					//複数見つかったときは削除する
					this.publicKaiinNoNumberingPartsDao.delete(pknpNumberDto);
				}
				//作業用DTOに設定
				pknpNumberDto = selectPknpDto;
			}
		}
		if(pknpNumberDto == null){
			//一括連番または店舗毎連番が見つからなかった場合（作業用DTOがnull）、連番部品を作成する
			pknpNumberDto = this.createPknpNumber(companyCd, haUserId);
		}else{
			//シーケンスから連番を取得するcreateSequence
			Integer seqVal = this.sequenceDao.getLastValue(pknpNumberDto.getPknpSequenceName()) + 1;
			pknpNumberDto.setPknpSequenceValueOld(seqVal);
			pknpNumberDto.setPknpSequenceValue(seqVal);
			//一括連番または店舗毎連番が見つかった場合（作業用DTOがnull以外）、部品明細を設定する
			pknpNumberDto.setPknpDetailsList(this.getPublicKaiinNoNumberingPartsDetails(pknpNumberDto, haUserId));
		}
		pknpList.add(pknpNumberDto);
		
		//店舗毎固定値の処理
		PublicKaiinNoNumberingPartsDto pknpOfficeFixedValueDto = null;
		for(PublicKaiinNoNumberingPartsDto selectPknpDto : selectPknpList){
			//店舗毎固定値の場合処理を行う
			if(PARTS_KBN_OFFICE_FIXED_VALUE.equals(selectPknpDto.getPknpPartsKbn())){
				//店舗毎固定値の場合処理を行う
				if(pknpOfficeFixedValueDto != null){
					//複数見つかったときは削除する
					this.publicKaiinNoNumberingPartsDao.delete(pknpOfficeFixedValueDto);
				}
				//作業用DTOに設定
				pknpOfficeFixedValueDto = selectPknpDto;
			}
		}
		if(pknpOfficeFixedValueDto == null){
			//店舗毎固定値が見つからなかった場合（作業用DTOがnull）、店舗毎固定値部品を作成する
			pknpOfficeFixedValueDto = this.createPknpOfficeFixedValue(companyCd, haUserId);
		}else{
			//店舗毎固定値が見つかった場合（作業用DTOがnull以外）、部品明細を設定する
			pknpOfficeFixedValueDto.setPknpDetailsList(this.getPublicKaiinNoNumberingPartsDetails(pknpOfficeFixedValueDto, haUserId));
		}
		pknpList.add(pknpOfficeFixedValueDto);
		
		//一括固定値の処理
		for(PublicKaiinNoNumberingPartsDto selectPknpDto : selectPknpList){
			//一括固定値の場合処理を行う
			if(PARTS_KBN_COMPANY_FIXED_VALUE.equals(selectPknpDto.getPknpPartsKbn())){
				pknpList.add(selectPknpDto);
			}
		}
		
		if(initializeFlg){
			
			//会社キーの先頭1文字を取得する
			String ckeyInitialChar = "";
			CompanyDto companyDto = this.companyDao.selectById(companyCd);
			if(companyDto != null && !GrStr.isBlank(companyDto.getCoLoginUrl())){
				ckeyInitialChar = companyDto.getCoLoginUrl().substring(0, 1);
			}
			//一括固定値の部品作成
			PublicKaiinNoNumberingPartsDto pknpCompanyFixedValueDto = this.createPknpCompanyFixedValue(companyCd, haUserId, ckeyInitialChar);
			pknpList.add(pknpCompanyFixedValueDto);
			
			//初期設定作成
			this.insertDefaultSetting(companyCd, pknpCompanyFixedValueDto.getPknpPartsCd(), pknpNumberDto.getPknpPartsCd(), haUserId);
			
		}
		
		return pknpList;
	}
	
	/**
	 * 公開会員番号発番設定取得
	 * @param companyCd
	 * @return
	 */
	public List<PublicKaiinNoNumberingSettingDto> getPublicKaiinNoNumberingSettingList(Integer companyCd){
		return this.publicKaiinNoNumberingSettingDao.selectByCompanyCd(companyCd);
	}
	
	/**
	 * 一括固定値部品の作成
	 * @param companyCd
	 * @param haUserId
	 * @param companyFixedValue
	 * @return
	 */
	public PublicKaiinNoNumberingPartsDto createPknpCompanyFixedValue(Integer companyCd, String haUserId, String companyFixedValue){
		
		//一括固定値の部品作成
		PublicKaiinNoNumberingPartsDto pknpCompanyFixedValue = new PublicKaiinNoNumberingPartsDto();
		pknpCompanyFixedValue.setCompanyCd(companyCd);
		pknpCompanyFixedValue.setPknpPartsKbn(PARTS_KBN_COMPANY_FIXED_VALUE);
		pknpCompanyFixedValue.setPknpDigit(companyFixedValue.length());
		pknpCompanyFixedValue.setPknpSequenceName(null);
		pknpCompanyFixedValue.setPknpFixedValue(companyFixedValue);
		pknpCompanyFixedValue.setRegUser(haUserId);
		pknpCompanyFixedValue.setRegDate(GrDate.getSysTimestamp());
		pknpCompanyFixedValue.setUpdUser(haUserId);
		pknpCompanyFixedValue.setTimestamp(GrDate.getSysTimestamp());
		//insert
		this.publicKaiinNoNumberingPartsDao.insert(pknpCompanyFixedValue);
		//insertした部品コードを取得して設定
		pknpCompanyFixedValue.setPknpPartsCd(this.publicKaiinNoNumberingPartsDao.getCurrvalPknpPartsCdSeq());
		
		return pknpCompanyFixedValue;
	}
	
	/**
	 * 一時一括固定値部品の作成（インサートせず使用する用）
	 * @param companyCd
	 * @param haUserId
	 * @param companyFixedValue
	 * @param tempPartsCd
	 * @return
	 */
	public PublicKaiinNoNumberingPartsDto tempCreatePknpCompanyFixedValue(Integer companyCd, Integer tempPartsCd, String companyFixedValue){
		
		//一括固定値の部品作成
		PublicKaiinNoNumberingPartsDto pknpCompanyFixedValue = new PublicKaiinNoNumberingPartsDto();
		pknpCompanyFixedValue.setCompanyCd(companyCd);
		pknpCompanyFixedValue.setPknpPartsCd(tempPartsCd);
		pknpCompanyFixedValue.setPknpPartsKbn(PARTS_KBN_COMPANY_FIXED_VALUE);
		pknpCompanyFixedValue.setPknpDigit(companyFixedValue.length());
		pknpCompanyFixedValue.setPknpSequenceName(null);
		pknpCompanyFixedValue.setPknpFixedValue(companyFixedValue);
		
		return pknpCompanyFixedValue;
		
	}
	
	/**
	 * 連番部品のアップデートを行う
	 * @param pknpNumber
	 * @param haUserId
	 */
	public void updatePknpNumber(PublicKaiinNoNumberingPartsDto pknpNumber, String haUserId){
		//連番部品のアップデート
		pknpNumber.setUpdUser(haUserId);
		//update
		this.publicKaiinNoNumberingPartsDao.update(pknpNumber);
		//現在値に変更がある場合はシーケンスをアップデートする
		if(!pknpNumber.getPknpSequenceValue().equals(pknpNumber.getPknpSequenceValueOld())){
			this.sequenceDao.setVal(pknpNumber.getPknpSequenceName(), pknpNumber.getPknpSequenceValue() - 1);
		}
		//連番部品明細のアップデート
		for(PublicKaiinNoNumberingPartsDetailsDto pknpdNumber : pknpNumber.getPknpDetailsList()){
			//連番部品明細のアップデート
			pknpdNumber.setUpdUser(haUserId);
			//update
			this.publicKaiinNoNumberingPartsDetailsDao.update(pknpdNumber);
			//現在値に変更がある場合はシーケンスをアップデートする
			if(!pknpdNumber.getPknpdSequenceValue().equals(pknpdNumber.getPknpdSequenceValueOld())){
				this.sequenceDao.setVal(pknpdNumber.getPknpdSequenceName(), pknpdNumber.getPknpdSequenceValue() - 1);
			}
		}
	}
	
	/**
	 * 店舗毎固定値部品のアップデート
	 * @param pknpOfficeFixedValue
	 * @param haUserId
	 */
	public void updatePknpOfficeFixedValue(PublicKaiinNoNumberingPartsDto pknpOfficeFixedValue, String haUserId){
		//店舗毎固定値部品のアップデート
		pknpOfficeFixedValue.setUpdUser(haUserId);
		//update
		this.publicKaiinNoNumberingPartsDao.update(pknpOfficeFixedValue);
		//連番部品明細のアップデート
		for(PublicKaiinNoNumberingPartsDetailsDto pknpdOfficeFixedValue : pknpOfficeFixedValue.getPknpDetailsList()){
			//連番部品明細のアップデート
			pknpdOfficeFixedValue.setUpdUser(haUserId);
			//update
			this.publicKaiinNoNumberingPartsDetailsDao.update(pknpdOfficeFixedValue);
		}
	}
	
	/**
	 * 公開会員番号発番設定をインサートする
	 * @param companyCd
	 * @param pknsList
	 * @param haUserId
	 */
	public void insertPublicKaiinNoNumberingSettingList(Integer companyCd, List<PublicKaiinNoNumberingPartsDto> pknpUsedList, String haUserId){
		
		//会社コードで一度削除する
		this.publicKaiinNoNumberingSettingDao.deleteByCompanyCd(companyCd);
		
		//順番設定用の値
		int order = 1;
		
		//使用部品リストから公開会員番号発番設定を作成しインサートする
		for(PublicKaiinNoNumberingPartsDto pknpUsedDto : pknpUsedList){
			PublicKaiinNoNumberingSettingDto pknsDto = new PublicKaiinNoNumberingSettingDto();
			pknsDto.setCompanyCd(companyCd);
			pknsDto.setPknsOrder(order);
			pknsDto.setPknsPartsCd(pknpUsedDto.getPknpPartsCd());
			pknsDto.setRegUser(haUserId);
			pknsDto.setRegDate(GrDate.getSysTimestamp());
			pknsDto.setUpdUser(haUserId);
			pknsDto.setTimestamp(GrDate.getSysTimestamp());
			//insert
			this.publicKaiinNoNumberingSettingDao.insert(pknsDto);
			//順番設定用の値を1足す
			order++;
		}
		
	}
	
	/**
	 * 連番部品の作成（初期値設定）
	 * @param companyCd
	 * @param haUserId
	 * @return
	 */
	private PublicKaiinNoNumberingPartsDto createPknpNumber(Integer companyCd, String haUserId){
		
		//連番の部品作成
		PublicKaiinNoNumberingPartsDto pknpNumber = new PublicKaiinNoNumberingPartsDto();
		pknpNumber.setCompanyCd(companyCd);
		pknpNumber.setPknpPartsKbn(PARTS_KBN_COMPANY_NUMBER);
		pknpNumber.setPknpDigit(9);
		pknpNumber.setPknpSequenceName(SEQUENCE_NAME_COMPANY.replace("{company_cd}", companyCd.toString()));
		pknpNumber.setPknpFixedValue(null);
		pknpNumber.setRegUser(haUserId);
		pknpNumber.setRegDate(GrDate.getSysTimestamp());
		pknpNumber.setUpdUser(haUserId);
		pknpNumber.setTimestamp(GrDate.getSysTimestamp());
		//insert
		this.publicKaiinNoNumberingPartsDao.insert(pknpNumber);
		//insertした部品コードを取得して設定
		pknpNumber.setPknpPartsCd(this.publicKaiinNoNumberingPartsDao.getCurrvalPknpPartsCdSeq());
		
		//シーケンス作成
		this.sequenceDao.createSequence(pknpNumber.getPknpSequenceName());
		this.sequenceDao.setVal(pknpNumber.getPknpSequenceName(), 0);
		//シーケンスの現在値設定
		pknpNumber.setPknpSequenceValue(this.sequenceDao.getLastValue(pknpNumber.getPknpSequenceName()) + 1);
		
		pknpNumber.setPknpDetailsList(this.getPublicKaiinNoNumberingPartsDetails(pknpNumber, haUserId));
		
		return pknpNumber;
	}
	
	/**
	 * 店舗毎固定値部品の作成（初期値設定）
	 * @param companyCd
	 * @param haUserId
	 * @return
	 */
	private PublicKaiinNoNumberingPartsDto createPknpOfficeFixedValue(Integer companyCd, String haUserId){
		
		//店舗毎固定値の部品作成
		PublicKaiinNoNumberingPartsDto pknpOfficeFixedValue = new PublicKaiinNoNumberingPartsDto();
		pknpOfficeFixedValue.setCompanyCd(companyCd);
		pknpOfficeFixedValue.setPknpPartsKbn(PARTS_KBN_OFFICE_FIXED_VALUE);
		pknpOfficeFixedValue.setPknpDigit(0);
		pknpOfficeFixedValue.setPknpSequenceName(null);
		pknpOfficeFixedValue.setPknpFixedValue(null);
		pknpOfficeFixedValue.setRegUser(haUserId);
		pknpOfficeFixedValue.setRegDate(GrDate.getSysTimestamp());
		pknpOfficeFixedValue.setUpdUser(haUserId);
		pknpOfficeFixedValue.setTimestamp(GrDate.getSysTimestamp());
		//insert
		this.publicKaiinNoNumberingPartsDao.insert(pknpOfficeFixedValue);
		//insertした部品コードを取得して設定
		pknpOfficeFixedValue.setPknpPartsCd(this.publicKaiinNoNumberingPartsDao.getCurrvalPknpPartsCdSeq());
		
		pknpOfficeFixedValue.setPknpDetailsList(this.getPublicKaiinNoNumberingPartsDetails(pknpOfficeFixedValue, haUserId));
		
		return pknpOfficeFixedValue;
	}
	
	/**
	 * 公開会員番号発番部品明細取得
	 * @param pknpDto
	 * @return
	 */
	private List<PublicKaiinNoNumberingPartsDetailsDto> getPublicKaiinNoNumberingPartsDetails(PublicKaiinNoNumberingPartsDto pknpDto, String haUserId){
		
		Integer companyCd = pknpDto.getCompanyCd();
		Integer partsCd = pknpDto.getPknpPartsCd();
		
		//店舗が追加される等で部品明細に存在しないオフィスコード分を追加する
		List<Integer> notExistsOfficeCdList = this.publicKaiinNoNumberingPartsDetailsDao.selectNotExistsOfficeCd(companyCd, partsCd);
		for(Integer notExistsOfficeCd : notExistsOfficeCdList){
			if(PARTS_KBN_COMPANY_NUMBER.equals(pknpDto.getPknpPartsKbn()) || PARTS_KBN_OFFICE_NUMBER.equals(pknpDto.getPknpPartsKbn())){
				//公開会員番号部品明細（店舗毎連番）作成
				this.createPknpdOfficeNumber(pknpDto, notExistsOfficeCd, haUserId);
			}else if(PARTS_KBN_OFFICE_FIXED_VALUE.equals(pknpDto.getPknpPartsKbn())){
				//公開会員番号部品明細（店舗毎固定値）作成
				this.createPknpdOfficeFixedValue(pknpDto, notExistsOfficeCd, haUserId);
			}
		}
		
		//部品明細取得する
		List<PublicKaiinNoNumberingPartsDetailsDto> pknpdList = this.publicKaiinNoNumberingPartsDetailsDao.selectByPknpdPartsCd(companyCd, partsCd);
		//連番の場合シーケンスの現在値を設定する
		if(PARTS_KBN_COMPANY_NUMBER.equals(pknpDto.getPknpPartsKbn()) || PARTS_KBN_OFFICE_NUMBER.equals(pknpDto.getPknpPartsKbn())){
			//シーケンスの現在値を設定する
			for(PublicKaiinNoNumberingPartsDetailsDto pknpdDto : pknpdList){
				//シーケンスの現在値を取得し設定する
				if(!GrStr.isBlank(pknpdDto.getPknpdSequenceName())){
					Integer seqVal = this.sequenceDao.getLastValue(pknpdDto.getPknpdSequenceName()) + 1;
					pknpdDto.setPknpdSequenceValueOld(seqVal);
					pknpdDto.setPknpdSequenceValue(seqVal);
				}
			}
		}
		
		return pknpdList;
	}
	
	/**
	 * 公開会員番号部品明細（店舗毎連番）作成
	 * @param pknpDto
	 * @param officeCd
	 * @param haUserId
	 */
	private void createPknpdOfficeNumber(PublicKaiinNoNumberingPartsDto pknpDto, Integer officeCd, String haUserId){
		Integer companyCd = pknpDto.getCompanyCd();
		//連番
		PublicKaiinNoNumberingPartsDetailsDto pknpdNumber = new PublicKaiinNoNumberingPartsDetailsDto();
		pknpdNumber.setCompanyCd(companyCd);
		pknpdNumber.setPknpdPartsCd(pknpDto.getPknpPartsCd());
		pknpdNumber.setOfficeCd(officeCd);
		pknpdNumber.setPknpdSequenceName(SEQUENCE_NAME_OFFICE.replace("{company_cd}", companyCd.toString()).replace("{office_cd}", officeCd.toString()));
		pknpdNumber.setPknpdFixedValue(null);
		pknpdNumber.setRegUser(haUserId);
		pknpdNumber.setRegDate(GrDate.getSysTimestamp());
		pknpdNumber.setUpdUser(haUserId);
		pknpdNumber.setTimestamp(GrDate.getSysTimestamp());
		//insert
		this.publicKaiinNoNumberingPartsDetailsDao.insert(pknpdNumber);
		//シーケンス作成
		this.sequenceDao.createSequence(pknpdNumber.getPknpdSequenceName());
		this.sequenceDao.setVal(pknpdNumber.getPknpdSequenceName(), 0);
	}
	
	/**
	 * 公開会員番号部品明細（店舗毎固定値）作成
	 * @param pknpDto
	 * @param officeCd
	 * @param haUserId
	 */
	private void createPknpdOfficeFixedValue(PublicKaiinNoNumberingPartsDto pknpDto, Integer officeCd, String haUserId){
		Integer companyCd = pknpDto.getCompanyCd();
		//店舗毎固定値
		PublicKaiinNoNumberingPartsDetailsDto pknpdOfficeFixedValue = new PublicKaiinNoNumberingPartsDetailsDto();
		pknpdOfficeFixedValue.setCompanyCd(companyCd);
		pknpdOfficeFixedValue.setPknpdPartsCd(pknpDto.getPknpPartsCd());
		pknpdOfficeFixedValue.setOfficeCd(officeCd);
		pknpdOfficeFixedValue.setPknpdSequenceName(null);
		pknpdOfficeFixedValue.setPknpdFixedValue("");
		pknpdOfficeFixedValue.setRegUser(haUserId);
		pknpdOfficeFixedValue.setRegDate(GrDate.getSysTimestamp());
		pknpdOfficeFixedValue.setUpdUser(haUserId);
		pknpdOfficeFixedValue.setTimestamp(GrDate.getSysTimestamp());
		//insert
		this.publicKaiinNoNumberingPartsDetailsDao.insert(pknpdOfficeFixedValue);
	}
	
	/**
	 * 初期設定を作成しインサートする
	 * @param companyCd
	 * @param companyFixedValuePartsCd
	 * @param numberPartsCd
	 * @param haUserId
	 */
	private void insertDefaultSetting(Integer companyCd, Integer companyFixedValuePartsCd, Integer numberPartsCd, String haUserId){
		
		//会社固定値の設定作成（順番1）
		PublicKaiinNoNumberingSettingDto pknsCompanyFixedValueDto = new PublicKaiinNoNumberingSettingDto();
		pknsCompanyFixedValueDto.setCompanyCd(companyCd);
		pknsCompanyFixedValueDto.setPknsOrder(1);
		pknsCompanyFixedValueDto.setPknsPartsCd(companyFixedValuePartsCd);
		pknsCompanyFixedValueDto.setRegUser(haUserId);
		pknsCompanyFixedValueDto.setRegDate(GrDate.getSysTimestamp());
		pknsCompanyFixedValueDto.setUpdUser(haUserId);
		pknsCompanyFixedValueDto.setTimestamp(GrDate.getSysTimestamp());
		
		this.publicKaiinNoNumberingSettingDao.insert(pknsCompanyFixedValueDto);
		
		//連番の設定作成（順番2）
		PublicKaiinNoNumberingSettingDto pknsNumberDto = new PublicKaiinNoNumberingSettingDto();
		pknsNumberDto.setCompanyCd(companyCd);
		pknsNumberDto.setPknsOrder(2);
		pknsNumberDto.setPknsPartsCd(numberPartsCd);
		pknsNumberDto.setRegUser(haUserId);
		pknsNumberDto.setRegDate(GrDate.getSysTimestamp());
		pknsNumberDto.setUpdUser(haUserId);
		pknsNumberDto.setTimestamp(GrDate.getSysTimestamp());
		
		this.publicKaiinNoNumberingSettingDao.insert(pknsNumberDto);
		
	}
	
	/**
	 * 公開会員番号ロジックException
	 * @author shirokawa
	 */
	public class PublicKaiinNoLogicException extends Exception{
		
		/**
		 * serialVersionUID
		 */
		private static final long serialVersionUID = -7323951289250104191L;
		
		/**
		 * Exceptionコード
		 */
		private int exceptionCode = 0;
		
		/**
		 * コンストラクタ
		 * @param exceptionCode
		 */
		public PublicKaiinNoLogicException(int exceptionCode){
			super();
			this.exceptionCode = exceptionCode;
		}
		
		/**
		 * @return exceptionCode
		 */
		public int getExceptionCode() {
			return exceptionCode;
		}
		
	}
	
}
