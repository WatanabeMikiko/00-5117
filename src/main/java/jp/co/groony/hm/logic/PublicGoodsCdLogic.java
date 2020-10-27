package jp.co.groony.hm.logic;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.CompanyDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.PublicGoodsCdNumberingPartsDao;
import jp.co.groony.hm.dao.PublicGoodsCdNumberingPartsDetailsDao;
import jp.co.groony.hm.dao.PublicGoodsCdNumberingSettingDao;
import jp.co.groony.hm.dao.SequenceDao;
import jp.co.groony.hm.dto.CompanyDto;
import jp.co.groony.hm.dto.PublicGoodsCdNumberingPartsDetailsDto;
import jp.co.groony.hm.dto.PublicGoodsCdNumberingPartsDto;
import jp.co.groony.hm.dto.PublicGoodsCdNumberingSettingDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * 公開会員番号ロジック
 * @author shirokawa
 */
public class PublicGoodsCdLogic {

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
	 * 公開商品コード発番部品DAO
	 */
	public PublicGoodsCdNumberingPartsDao publicGoodsCdNumberingPartsDao;
	
	/**
	 * 公開商品コード発番部品明細DAO
	 */
	public PublicGoodsCdNumberingPartsDetailsDao publicGoodsCdNumberingPartsDetailsDao;
	
	/**
	 * 公開商品コード発番設定DAO
	 */
	public PublicGoodsCdNumberingSettingDao publicGoodsCdNumberingSettingDao;
	
	/**
	 * 部品区分 一括連番("1")
	 */
	public static final String PARTS_KBN_COMPANY_NUMBER = "1";
	/**
	 * 部品区分 一括固定値("2")
	 */
	public static final String PARTS_KBN_COMPANY_FIXED_VALUE = "2";
	/**
	 * 部品区分 商品グループ連番("3")
	 */
	public static final String PARTS_KBN_GOODS_GROUP_NUMBER = "3";
	/**
	 * 部品区分 商品グループ固定値("4")
	 */
	public static final String PARTS_KBN_GOODS_GROUP_FIXED_VALUE = "4";
	
	/**
	 * シーケンス名（一括連番）
	 */
	public static final String SEQUENCE_NAME_COMPANY = "public_goods_cd_numbering_parts_c{company_cd}_seq";
	/**
	 * シーケンス名（店舗毎連番）
	 */
	public static final String SEQUENCE_NAME_GOODS_GROUP = "public_goods_cd_numbering_parts_details_c{company_cd}_gg{goods_group}_seq";
	
	/**
	 * Exceptionコード シーケンスが連番の桁数を超えた
	 */
	public static final int EXCEPTION_CODE_SEQUENCE_DIGIT_OVER = 1;
	/**
	 * Exceptionコード その他エラー
	 */
	public static final int EXCEPTION_CODE_OTHER_ERROR = 2;
	
	/**
	 * 商品グループ固定値が設定されている状態で、指定商品グループの商品グループ固定値が入っているか
	 *  商品グループ固定値設定なし:true
	 *  商品グループ固定値設定有りかつ入力有り:true
	 *  商品グループ固定値設定有りかつ入力なし:false
	 * @param companyCd
	 * @param officeCd
	 * @return
	 */
	public boolean isGoodsGroupFixedValue(Integer companyCd, String goodsGroup){
		
		//設定されている商品グループ固定値を取得する
		List<PublicGoodsCdNumberingPartsDto> pgnpList = this.publicGoodsCdNumberingPartsDao.selectSettingByCompanyCdPartsKbn(companyCd, PARTS_KBN_GOODS_GROUP_FIXED_VALUE);
		//設定されていなかった場合はtrue
		if(pgnpList == null || pgnpList.size() == 0){
			return true;
		}
		PublicGoodsCdNumberingPartsDto pgnp = pgnpList.get(0);
		//指定商品グループの部品明細を取得する
		PublicGoodsCdNumberingPartsDetailsDto pgnpd = this.publicGoodsCdNumberingPartsDetailsDao.selectById(pgnp.getCompanyCd(), pgnp.getPgnpPartsCd(), goodsGroup);
		//商品グループ固定値が入っていた場合はtrue
		if(pgnpd != null && !GrStr.isBlank(pgnpd.getPgnpdFixedValue())){
			return true;
		}
		//店舗毎固定値が設定されていて、指定店舗の店舗毎固定値が入っていない場合はfalse
		return false;
		
	}
	
	/**
	 * 新しい公開商品コードを発行する
	 * @param companyCd
	 * @param goodsGroup
	 * @param haUserId
	 * @param goodsGroupWorkFlg
	 * @return
	 * @throws PublicGoodsCdLogicException
	 */
	public String getNewPublicGoodsCd(Integer companyCd, String goodsGroup, String haUserId, boolean goodsGroupWorkFlg) throws PublicGoodsCdLogicException{
		
		//部品が存在しないか
		if(!this.publicGoodsCdNumberingPartsDao.selectIsExistsByCompanyCd(companyCd)){
			//部品が存在しない＝初期設定されていない なので初期設定させるために公開会員番号発番部品取得のロジックを動かす。
			this.getPublicGoodsCdNumberingPartsList(companyCd, haUserId);
		}
		
		List<PublicGoodsCdNumberingPartsDto> pgnpList = this.publicGoodsCdNumberingPartsDao.selectSettingByCompanyCd(companyCd);
		
		if(pgnpList == null || pgnpList.size() == 0){
			//設定なし（任意で設定していないだけなのでエラーじゃない）
			return "";
		}
		
		String publicGoodsCd = "";
		
		for(PublicGoodsCdNumberingPartsDto pgnpDto : pgnpList){
			
			if(PARTS_KBN_COMPANY_NUMBER.equals(pgnpDto.getPgnpPartsKbn())){
				//一括連番
				//10の桁数乗-1が最大値
				int maxSequenceValue = Double.valueOf(Math.pow(10,pgnpDto.getPgnpDigit())).intValue() - 1;
				//次のシーケンスを取得した場合、最大値を超えないかチェックを行う（超えてしまう場合、シーケンスの値を取得しない）
				Integer lastVal = this.sequenceDao.getLastValue(pgnpDto.getPgnpSequenceName()) + 1;
				if(lastVal > maxSequenceValue){
					throw new PublicGoodsCdLogicException(EXCEPTION_CODE_SEQUENCE_DIGIT_OVER);
				}
				//シーケンスの値取得
				Integer sequenceValue = this.sequenceDao.getNextval(pgnpDto.getPgnpSequenceName());
				//シーケンスの最大値チェックを行う
				if(sequenceValue > maxSequenceValue){
					throw new PublicGoodsCdLogicException(EXCEPTION_CODE_SEQUENCE_DIGIT_OVER);
				}
				//0埋めする
				String sequenceValueStr = "000000000" + sequenceValue.toString();
				sequenceValueStr = sequenceValueStr.substring(sequenceValueStr.length() - pgnpDto.getPgnpDigit(),sequenceValueStr.length());
				//公開商品コードに0埋めしたシーケンスの値を設定する
				publicGoodsCd += sequenceValueStr;
			}else if(PARTS_KBN_COMPANY_FIXED_VALUE.equals(pgnpDto.getPgnpPartsKbn())){
				//一括固定値
				//公開商品コードに固定値を設定する
				if(!GrStr.isBlank(pgnpDto.getPgnpFixedValue())){
					publicGoodsCd += pgnpDto.getPgnpFixedValue();
				}
			}else if(PARTS_KBN_GOODS_GROUP_NUMBER.equals(pgnpDto.getPgnpPartsKbn())){
				//商品グループ連番
				//公開商品コード発番部品明細を取得する
				PublicGoodsCdNumberingPartsDetailsDto pgnpdDto = this.publicGoodsCdNumberingPartsDetailsDao.selectById(pgnpDto.getCompanyCd(), pgnpDto.getPgnpPartsCd(), goodsGroup);
				//取得できないとき作成して再取得する
				if(pgnpdDto == null){
					//公開商品コード部品明細（商品グループ連番）作成
					this.createPgnpdGoodsGroupNumber(pgnpDto, goodsGroup, haUserId, goodsGroupWorkFlg);
					//公開商品コード発番部品明細を取得する
					pgnpdDto = this.publicGoodsCdNumberingPartsDetailsDao.selectById(pgnpDto.getCompanyCd(), pgnpDto.getPgnpPartsCd(), goodsGroup);
				}
				//10の桁数乗-1が最大値
				int maxSequenceValue = Double.valueOf(Math.pow(10,pgnpDto.getPgnpDigit())).intValue() - 1;
				//次のシーケンスを取得した場合、最大値を超えないかチェックを行う（超えてしまう場合、シーケンスの値を取得しない）
				Integer lastVal = this.sequenceDao.getLastValue(pgnpdDto.getPgnpdSequenceName()) + 1;
				if(lastVal > maxSequenceValue){
					throw new PublicGoodsCdLogicException(EXCEPTION_CODE_SEQUENCE_DIGIT_OVER);
				}
				//シーケンスの値取得
				Integer sequenceValue = this.sequenceDao.getNextval(pgnpdDto.getPgnpdSequenceName());
				//シーケンスの最大値チェックを行う
				if(sequenceValue > maxSequenceValue){
					throw new PublicGoodsCdLogicException(EXCEPTION_CODE_SEQUENCE_DIGIT_OVER);
				}
				//0埋めする
				String sequenceValueStr = "000000000" + sequenceValue.toString();
				sequenceValueStr = sequenceValueStr.substring(sequenceValueStr.length() - pgnpDto.getPgnpDigit(),sequenceValueStr.length());
				//公開商品コードに0埋めしたシーケンスの値を設定する
				publicGoodsCd += sequenceValueStr;
			}else if(PARTS_KBN_GOODS_GROUP_FIXED_VALUE.equals(pgnpDto.getPgnpPartsKbn())){
				//商品グループ固定値
				//公開商品コード発番部品明細を取得する
				PublicGoodsCdNumberingPartsDetailsDto pgnpdDto = this.publicGoodsCdNumberingPartsDetailsDao.selectById(pgnpDto.getCompanyCd(), pgnpDto.getPgnpPartsCd(), goodsGroup);
				//取得できないとき作成して再取得する
				if(pgnpdDto == null){
					//公開商品コード部品明細（商品グループ固定値）作成
					this.createPgnpdGoodsGroupFixedValue(pgnpDto, goodsGroup, haUserId, goodsGroupWorkFlg);
					//公開商品コード発番部品明細を取得する
					pgnpdDto = this.publicGoodsCdNumberingPartsDetailsDao.selectById(pgnpDto.getCompanyCd(), pgnpDto.getPgnpPartsCd(), goodsGroup);
				}
				//公開商品コードに固定値を設定する
				if(!GrStr.isBlank(pgnpdDto.getPgnpdFixedValue())){
					publicGoodsCd += pgnpdDto.getPgnpdFixedValue();
				}
			}
			
		}
		
		return publicGoodsCd;
		
	}
	
	/**
	 * 公開商品コード発番部品取得
	 * @param companyCd
	 * @param haUserId
	 * @return
	 */
	public List<PublicGoodsCdNumberingPartsDto> getPublicGoodsCdNumberingPartsList(Integer companyCd, String haUserId){
		
		List<PublicGoodsCdNumberingPartsDto> pgnpList = new ArrayList<PublicGoodsCdNumberingPartsDto>();
		
		//初期設定フラグ
		boolean initializeFlg = false;
		
		//会社内の公開商品コード発番部品を全て取得する
		List<PublicGoodsCdNumberingPartsDto> selectPgnpList = this.publicGoodsCdNumberingPartsDao.selectByCompanyCd(companyCd);
		
		//公開商品コード発番部品が取得できないときは初期設定するため初期設定フラグをtrueにする
		if(selectPgnpList == null || selectPgnpList.size() == 0){
			initializeFlg = true;
			selectPgnpList = new ArrayList<PublicGoodsCdNumberingPartsDto>();
		}
		
		//一括連番・商品グループ連番の処理
		PublicGoodsCdNumberingPartsDto pgnpNumberDto = null;
		for(PublicGoodsCdNumberingPartsDto selectPgnpDto : selectPgnpList){
			//一括連番または商品グループ連番の場合処理を行う
			if(PARTS_KBN_COMPANY_NUMBER.equals(selectPgnpDto.getPgnpPartsKbn()) || PARTS_KBN_GOODS_GROUP_NUMBER.equals(selectPgnpDto.getPgnpPartsKbn())){
				if(pgnpNumberDto != null){
					//複数見つかったときは削除する
					this.publicGoodsCdNumberingPartsDao.delete(pgnpNumberDto);
				}
				//作業用DTOに設定
				pgnpNumberDto = selectPgnpDto;
			}
		}
		if(pgnpNumberDto == null){
			//一括連番または商品グループ連番が見つからなかった場合（作業用DTOがnull）、連番部品を作成する
			pgnpNumberDto = this.createPgnpNumber(companyCd, haUserId);
		}else{
			//シーケンスから連番を取得するcreateSequence
			Integer seqVal = this.sequenceDao.getLastValue(pgnpNumberDto.getPgnpSequenceName()) + 1;
			pgnpNumberDto.setPgnpSequenceValueOld(seqVal);
			pgnpNumberDto.setPgnpSequenceValue(seqVal);
			//一括連番または商品グループ連番が見つかった場合（作業用DTOがnull以外）、部品明細を設定する
			pgnpNumberDto.setPgnpDetailsList(this.getPublicGoodsCdNumberingPartsDetails(pgnpNumberDto, haUserId));
		}
		pgnpList.add(pgnpNumberDto);
		
		//商品グループ固定値の処理
		PublicGoodsCdNumberingPartsDto pgnpGoodsGroupFixedValueDto = null;
		for(PublicGoodsCdNumberingPartsDto selectPgnpDto : selectPgnpList){
			//商品グループ固定値の場合処理を行う
			if(PARTS_KBN_GOODS_GROUP_FIXED_VALUE.equals(selectPgnpDto.getPgnpPartsKbn())){
				//商品グループ固定値の場合処理を行う
				if(pgnpGoodsGroupFixedValueDto != null){
					//複数見つかったときは削除する
					this.publicGoodsCdNumberingPartsDao.delete(pgnpGoodsGroupFixedValueDto);
				}
				//作業用DTOに設定
				pgnpGoodsGroupFixedValueDto = selectPgnpDto;
			}
		}
		if(pgnpGoodsGroupFixedValueDto == null){
			//商品グループ固定値が見つからなかった場合（作業用DTOがnull）、商品グループ固定値部品を作成する
			pgnpGoodsGroupFixedValueDto = this.createPgnpGoodsGroupFixedValue(companyCd, haUserId);
		}else{
			//商品グループ固定値が見つかった場合（作業用DTOがnull以外）、部品明細を設定する
			pgnpGoodsGroupFixedValueDto.setPgnpDetailsList(this.getPublicGoodsCdNumberingPartsDetails(pgnpGoodsGroupFixedValueDto, haUserId));
		}
		pgnpList.add(pgnpGoodsGroupFixedValueDto);
		
		//一括固定値の処理
		for(PublicGoodsCdNumberingPartsDto selectPgnpDto : selectPgnpList){
			//一括固定値の場合処理を行う
			if(PARTS_KBN_COMPANY_FIXED_VALUE.equals(selectPgnpDto.getPgnpPartsKbn())){
				pgnpList.add(selectPgnpDto);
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
			PublicGoodsCdNumberingPartsDto pgnpCompanyFixedValueDto = this.createPgnpCompanyFixedValue(companyCd, haUserId, ckeyInitialChar);
			pgnpList.add(pgnpCompanyFixedValueDto);
			
			//初期設定作成
			this.insertDefaultSetting(companyCd, pgnpCompanyFixedValueDto.getPgnpPartsCd(), pgnpNumberDto.getPgnpPartsCd(), haUserId);
			
		}
		
		return pgnpList;
	}
	
	/**
	 * 公開会員番号発番設定取得
	 * @param companyCd
	 * @return
	 */
	public List<PublicGoodsCdNumberingSettingDto> getPublicGoodsCdNumberingSettingList(Integer companyCd){
		return this.publicGoodsCdNumberingSettingDao.selectByCompanyCd(companyCd);
	}
	
	/**
	 * 一括固定値部品の作成
	 * @param companyCd
	 * @param haUserId
	 * @param companyFixedValue
	 * @return
	 */
	public PublicGoodsCdNumberingPartsDto createPgnpCompanyFixedValue(Integer companyCd, String haUserId, String companyFixedValue){
		
		//一括固定値の部品作成
		PublicGoodsCdNumberingPartsDto pgnpCompanyFixedValue = new PublicGoodsCdNumberingPartsDto();
		pgnpCompanyFixedValue.setCompanyCd(companyCd);
		pgnpCompanyFixedValue.setPgnpPartsKbn(PARTS_KBN_COMPANY_FIXED_VALUE);
		pgnpCompanyFixedValue.setPgnpDigit(companyFixedValue.length());
		pgnpCompanyFixedValue.setPgnpSequenceName(null);
		pgnpCompanyFixedValue.setPgnpFixedValue(companyFixedValue);
		pgnpCompanyFixedValue.setRegUser(haUserId);
		pgnpCompanyFixedValue.setRegDate(GrDate.getSysTimestamp());
		pgnpCompanyFixedValue.setUpdUser(haUserId);
		pgnpCompanyFixedValue.setTimestamp(GrDate.getSysTimestamp());
		//insert
		this.publicGoodsCdNumberingPartsDao.insert(pgnpCompanyFixedValue);
		//insertした部品コードを取得して設定
		pgnpCompanyFixedValue.setPgnpPartsCd(this.publicGoodsCdNumberingPartsDao.getCurrvalPgnpPartsCdSeq());
		
		return pgnpCompanyFixedValue;
	}
	
	/**
	 * 一時一括固定値部品の作成（インサートせず使用する用）
	 * @param companyCd
	 * @param haUserId
	 * @param companyFixedValue
	 * @param tempPartsCd
	 * @return
	 */
	public PublicGoodsCdNumberingPartsDto tempCreatePgnpCompanyFixedValue(Integer companyCd, Integer tempPartsCd, String companyFixedValue){
		
		//一括固定値の部品作成
		PublicGoodsCdNumberingPartsDto pgnpCompanyFixedValue = new PublicGoodsCdNumberingPartsDto();
		pgnpCompanyFixedValue.setCompanyCd(companyCd);
		pgnpCompanyFixedValue.setPgnpPartsCd(tempPartsCd);
		pgnpCompanyFixedValue.setPgnpPartsKbn(PARTS_KBN_COMPANY_FIXED_VALUE);
		pgnpCompanyFixedValue.setPgnpDigit(companyFixedValue.length());
		pgnpCompanyFixedValue.setPgnpSequenceName(null);
		pgnpCompanyFixedValue.setPgnpFixedValue(companyFixedValue);
		
		return pgnpCompanyFixedValue;
		
	}
	
	/**
	 * 連番部品のアップデートを行う
	 * @param pgnpNumber
	 * @param haUserId
	 */
	public void updatePgnpNumber(PublicGoodsCdNumberingPartsDto pgnpNumber, String haUserId){
		//連番部品のアップデート
		pgnpNumber.setUpdUser(haUserId);
		//update
		this.publicGoodsCdNumberingPartsDao.update(pgnpNumber);
		//現在値に変更がある場合はシーケンスをアップデートする
		if(!pgnpNumber.getPgnpSequenceValue().equals(pgnpNumber.getPgnpSequenceValueOld())){
			this.sequenceDao.setVal(pgnpNumber.getPgnpSequenceName(), pgnpNumber.getPgnpSequenceValue() - 1);
		}
		//連番部品明細のアップデート
		for(PublicGoodsCdNumberingPartsDetailsDto pgnpdNumber : pgnpNumber.getPgnpDetailsList()){
			//連番部品明細のアップデート
			pgnpdNumber.setUpdUser(haUserId);
			//update
			this.publicGoodsCdNumberingPartsDetailsDao.update(pgnpdNumber);
			//現在値に変更がある場合はシーケンスをアップデートする
			if(!pgnpdNumber.getPgnpdSequenceValue().equals(pgnpdNumber.getPgnpdSequenceValueOld())){
				this.sequenceDao.setVal(pgnpdNumber.getPgnpdSequenceName(), pgnpdNumber.getPgnpdSequenceValue() - 1);
			}
		}
	}
	
	/**
	 * 商品グループ固定値部品のアップデート
	 * @param pgnpGoodsGroupFixedValue
	 * @param haUserId
	 */
	public void updatePgnpGoodsGroupFixedValue(PublicGoodsCdNumberingPartsDto pgnpGoodsGroupFixedValue, String haUserId){
		//商品グループ固定値部品のアップデート
		pgnpGoodsGroupFixedValue.setUpdUser(haUserId);
		//update
		this.publicGoodsCdNumberingPartsDao.update(pgnpGoodsGroupFixedValue);
		//連番部品明細のアップデート
		for(PublicGoodsCdNumberingPartsDetailsDto pgnpdGoodsGroupFixedValue : pgnpGoodsGroupFixedValue.getPgnpDetailsList()){
			//連番部品明細のアップデート
			pgnpdGoodsGroupFixedValue.setUpdUser(haUserId);
			//update
			this.publicGoodsCdNumberingPartsDetailsDao.update(pgnpdGoodsGroupFixedValue);
		}
	}
	
	/**
	 * 公開会員番号発番設定をインサートする
	 * @param companyCd
	 * @param pgnsList
	 * @param haUserId
	 */
	public void insertPublicGoodsCdNumberingSettingList(Integer companyCd, List<PublicGoodsCdNumberingPartsDto> pgnpUsedList, String haUserId){
		
		//会社コードで一度削除する
		this.publicGoodsCdNumberingSettingDao.deleteByCompanyCd(companyCd);
		
		//順番設定用の値
		int order = 1;
		
		//使用部品リストから公開会員番号発番設定を作成しインサートする
		for(PublicGoodsCdNumberingPartsDto pgnpUsedDto : pgnpUsedList){
			PublicGoodsCdNumberingSettingDto pgnsDto = new PublicGoodsCdNumberingSettingDto();
			pgnsDto.setCompanyCd(companyCd);
			pgnsDto.setPgnsOrder(order);
			pgnsDto.setPgnsPartsCd(pgnpUsedDto.getPgnpPartsCd());
			pgnsDto.setRegUser(haUserId);
			pgnsDto.setRegDate(GrDate.getSysTimestamp());
			pgnsDto.setUpdUser(haUserId);
			pgnsDto.setTimestamp(GrDate.getSysTimestamp());
			//insert
			this.publicGoodsCdNumberingSettingDao.insert(pgnsDto);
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
	private PublicGoodsCdNumberingPartsDto createPgnpNumber(Integer companyCd, String haUserId){
		
		//連番の部品作成
		PublicGoodsCdNumberingPartsDto pgnpNumber = new PublicGoodsCdNumberingPartsDto();
		pgnpNumber.setCompanyCd(companyCd);
		pgnpNumber.setPgnpPartsKbn(PARTS_KBN_COMPANY_NUMBER);
		pgnpNumber.setPgnpDigit(9);
		pgnpNumber.setPgnpSequenceName(SEQUENCE_NAME_COMPANY.replace("{company_cd}", companyCd.toString()));
		pgnpNumber.setPgnpFixedValue(null);
		pgnpNumber.setRegUser(haUserId);
		pgnpNumber.setRegDate(GrDate.getSysTimestamp());
		pgnpNumber.setUpdUser(haUserId);
		pgnpNumber.setTimestamp(GrDate.getSysTimestamp());
		//insert
		this.publicGoodsCdNumberingPartsDao.insert(pgnpNumber);
		//insertした部品コードを取得して設定
		pgnpNumber.setPgnpPartsCd(this.publicGoodsCdNumberingPartsDao.getCurrvalPgnpPartsCdSeq());
		
		//シーケンス作成
		this.sequenceDao.createSequence(pgnpNumber.getPgnpSequenceName());
		this.sequenceDao.setVal(pgnpNumber.getPgnpSequenceName(), 0);
		//シーケンスの現在値設定
		pgnpNumber.setPgnpSequenceValue(this.sequenceDao.getLastValue(pgnpNumber.getPgnpSequenceName()) + 1);
		
		pgnpNumber.setPgnpDetailsList(this.getPublicGoodsCdNumberingPartsDetails(pgnpNumber, haUserId));
		
		return pgnpNumber;
	}
	
	/**
	 * 商品グループ固定値部品の作成（初期値設定）
	 * @param companyCd
	 * @param haUserId
	 * @return
	 */
	private PublicGoodsCdNumberingPartsDto createPgnpGoodsGroupFixedValue(Integer companyCd, String haUserId){
		
		//商品グループ固定値の部品作成
		PublicGoodsCdNumberingPartsDto pgnpGoodsGroupFixedValue = new PublicGoodsCdNumberingPartsDto();
		pgnpGoodsGroupFixedValue.setCompanyCd(companyCd);
		pgnpGoodsGroupFixedValue.setPgnpPartsKbn(PARTS_KBN_GOODS_GROUP_FIXED_VALUE);
		pgnpGoodsGroupFixedValue.setPgnpDigit(0);
		pgnpGoodsGroupFixedValue.setPgnpSequenceName(null);
		pgnpGoodsGroupFixedValue.setPgnpFixedValue(null);
		pgnpGoodsGroupFixedValue.setRegUser(haUserId);
		pgnpGoodsGroupFixedValue.setRegDate(GrDate.getSysTimestamp());
		pgnpGoodsGroupFixedValue.setUpdUser(haUserId);
		pgnpGoodsGroupFixedValue.setTimestamp(GrDate.getSysTimestamp());
		//insert
		this.publicGoodsCdNumberingPartsDao.insert(pgnpGoodsGroupFixedValue);
		//insertした部品コードを取得して設定
		pgnpGoodsGroupFixedValue.setPgnpPartsCd(this.publicGoodsCdNumberingPartsDao.getCurrvalPgnpPartsCdSeq());
		
		pgnpGoodsGroupFixedValue.setPgnpDetailsList(this.getPublicGoodsCdNumberingPartsDetails(pgnpGoodsGroupFixedValue, haUserId));
		
		return pgnpGoodsGroupFixedValue;
	}
	
	/**
	 * 公開商品コード発番部品明細取得
	 * @param pgnpDto
	 * @return
	 */
	private List<PublicGoodsCdNumberingPartsDetailsDto> getPublicGoodsCdNumberingPartsDetails(PublicGoodsCdNumberingPartsDto pgnpDto, String haUserId){
		
		Integer companyCd = pgnpDto.getCompanyCd();
		Integer partsCd = pgnpDto.getPgnpPartsCd();
		
		//商品グループが追加される等で部品明細に存在しない商品グループ分を追加する
		List<String> notExistsGoodsGroupList = this.publicGoodsCdNumberingPartsDetailsDao.selectNotExistsGoodsGroup(companyCd, partsCd);
		for(String notExistsGoodsGroup : notExistsGoodsGroupList){
			if(PARTS_KBN_COMPANY_NUMBER.equals(pgnpDto.getPgnpPartsKbn()) || PARTS_KBN_GOODS_GROUP_NUMBER.equals(pgnpDto.getPgnpPartsKbn())){
				//公開商品コード部品明細（商品グループ連番）作成
				this.createPgnpdGoodsGroupNumber(pgnpDto, notExistsGoodsGroup, haUserId, false);
			}else if(PARTS_KBN_GOODS_GROUP_FIXED_VALUE.equals(pgnpDto.getPgnpPartsKbn())){
				//公開商品コード部品明細（商品グループ固定値）作成
				this.createPgnpdGoodsGroupFixedValue(pgnpDto, notExistsGoodsGroup, haUserId, false);
			}
		}
		
		//業務商品グループが追加される等で部品明細に存在しない業務商品グループ分を追加する
		List<String> notExistsGoodsGroupWorkList = this.publicGoodsCdNumberingPartsDetailsDao.selectNotExistsGoodsGroupWork(companyCd, partsCd);
		for(String notExistsGoodsGroupWork : notExistsGoodsGroupWorkList){
			if(PARTS_KBN_COMPANY_NUMBER.equals(pgnpDto.getPgnpPartsKbn()) || PARTS_KBN_GOODS_GROUP_NUMBER.equals(pgnpDto.getPgnpPartsKbn())){
				//公開商品コード部品明細（商品グループ連番）作成
				this.createPgnpdGoodsGroupNumber(pgnpDto, notExistsGoodsGroupWork, haUserId, true);
			}else if(PARTS_KBN_GOODS_GROUP_FIXED_VALUE.equals(pgnpDto.getPgnpPartsKbn())){
				//公開商品コード部品明細（商品グループ固定値）作成
				this.createPgnpdGoodsGroupFixedValue(pgnpDto, notExistsGoodsGroupWork, haUserId, true);
			}
		}
		
		//部品明細取得する
		List<PublicGoodsCdNumberingPartsDetailsDto> pgnpdList = this.publicGoodsCdNumberingPartsDetailsDao.selectByPgnpdPartsCd(companyCd, partsCd);
		//連番の場合シーケンスの現在値を設定する
		if(PARTS_KBN_COMPANY_NUMBER.equals(pgnpDto.getPgnpPartsKbn()) || PARTS_KBN_GOODS_GROUP_NUMBER.equals(pgnpDto.getPgnpPartsKbn())){
			//シーケンスの現在値を設定する
			for(PublicGoodsCdNumberingPartsDetailsDto pgnpdDto : pgnpdList){
				//シーケンスの現在値を取得し設定する
				if(!GrStr.isBlank(pgnpdDto.getPgnpdSequenceName())){
					Integer seqVal = this.sequenceDao.getLastValue(pgnpdDto.getPgnpdSequenceName()) + 1;
					pgnpdDto.setPgnpdSequenceValueOld(seqVal);
					pgnpdDto.setPgnpdSequenceValue(seqVal);
				}
			}
		}
		
		return pgnpdList;
	}
	
	/**
	 * 公開商品コード部品明細（商品グループ連番）作成
	 * @param pgnpDto
	 * @param goodsGroup
	 * @param haUserId
	 * @param goodsGroupWorkFlg
	 */
	private void createPgnpdGoodsGroupNumber(PublicGoodsCdNumberingPartsDto pgnpDto, String goodsGroup, String haUserId, boolean goodsGroupWorkFlg){
		Integer companyCd = pgnpDto.getCompanyCd();
		//連番
		PublicGoodsCdNumberingPartsDetailsDto pgnpdNumber = new PublicGoodsCdNumberingPartsDetailsDto();
		pgnpdNumber.setCompanyCd(companyCd);
		pgnpdNumber.setPgnpdPartsCd(pgnpDto.getPgnpPartsCd());
		pgnpdNumber.setGoodsGroup(goodsGroup);
		pgnpdNumber.setPgnpdGoodsGroupWorkFlg(goodsGroupWorkFlg);
		pgnpdNumber.setPgnpdSequenceName(SEQUENCE_NAME_GOODS_GROUP.replace("{company_cd}", companyCd.toString()).replace("{goods_group}", goodsGroup.toString()));
		pgnpdNumber.setPgnpdFixedValue(null);
		pgnpdNumber.setRegUser(haUserId);
		pgnpdNumber.setRegDate(GrDate.getSysTimestamp());
		pgnpdNumber.setUpdUser(haUserId);
		pgnpdNumber.setTimestamp(GrDate.getSysTimestamp());
		pgnpdNumber.setPgnpdSequenceName(pgnpdNumber.getPgnpdSequenceName().replace("-", ""));	//シーケンス名にハイフンが使えないので除く
		//insert
		this.publicGoodsCdNumberingPartsDetailsDao.insert(pgnpdNumber);
		//シーケンス作成
		this.sequenceDao.createSequence(pgnpdNumber.getPgnpdSequenceName());
		this.sequenceDao.setVal(pgnpdNumber.getPgnpdSequenceName(), 0);
	}
	
	/**
	 * 公開商品コード部品明細（商品グループ固定値）作成
	 * @param pgnpDto
	 * @param goodsGroup
	 * @param haUserId
	 * @param goodsGroupWorkFlg
	 */
	private void createPgnpdGoodsGroupFixedValue(PublicGoodsCdNumberingPartsDto pgnpDto, String goodsGroup, String haUserId, boolean goodsGroupWorkFlg){
		Integer companyCd = pgnpDto.getCompanyCd();
		//商品グループ固定値
		PublicGoodsCdNumberingPartsDetailsDto pgnpdGoodsGroupFixedValue = new PublicGoodsCdNumberingPartsDetailsDto();
		pgnpdGoodsGroupFixedValue.setCompanyCd(companyCd);
		pgnpdGoodsGroupFixedValue.setPgnpdPartsCd(pgnpDto.getPgnpPartsCd());
		pgnpdGoodsGroupFixedValue.setGoodsGroup(goodsGroup);
		pgnpdGoodsGroupFixedValue.setPgnpdGoodsGroupWorkFlg(goodsGroupWorkFlg);
		pgnpdGoodsGroupFixedValue.setPgnpdSequenceName(null);
		pgnpdGoodsGroupFixedValue.setPgnpdFixedValue("");
		pgnpdGoodsGroupFixedValue.setRegUser(haUserId);
		pgnpdGoodsGroupFixedValue.setRegDate(GrDate.getSysTimestamp());
		pgnpdGoodsGroupFixedValue.setUpdUser(haUserId);
		pgnpdGoodsGroupFixedValue.setTimestamp(GrDate.getSysTimestamp());
		//insert
		this.publicGoodsCdNumberingPartsDetailsDao.insert(pgnpdGoodsGroupFixedValue);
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
		PublicGoodsCdNumberingSettingDto pgnsCompanyFixedValueDto = new PublicGoodsCdNumberingSettingDto();
		pgnsCompanyFixedValueDto.setCompanyCd(companyCd);
		pgnsCompanyFixedValueDto.setPgnsOrder(1);
		pgnsCompanyFixedValueDto.setPgnsPartsCd(companyFixedValuePartsCd);
		pgnsCompanyFixedValueDto.setRegUser(haUserId);
		pgnsCompanyFixedValueDto.setRegDate(GrDate.getSysTimestamp());
		pgnsCompanyFixedValueDto.setUpdUser(haUserId);
		pgnsCompanyFixedValueDto.setTimestamp(GrDate.getSysTimestamp());
		
		this.publicGoodsCdNumberingSettingDao.insert(pgnsCompanyFixedValueDto);
		
		//連番の設定作成（順番2）
		PublicGoodsCdNumberingSettingDto pgnsNumberDto = new PublicGoodsCdNumberingSettingDto();
		pgnsNumberDto.setCompanyCd(companyCd);
		pgnsNumberDto.setPgnsOrder(2);
		pgnsNumberDto.setPgnsPartsCd(numberPartsCd);
		pgnsNumberDto.setRegUser(haUserId);
		pgnsNumberDto.setRegDate(GrDate.getSysTimestamp());
		pgnsNumberDto.setUpdUser(haUserId);
		pgnsNumberDto.setTimestamp(GrDate.getSysTimestamp());
		
		this.publicGoodsCdNumberingSettingDao.insert(pgnsNumberDto);
		
	}
	
	/**
	 * 公開商品コードロジックException
	 * @author shirokawa
	 */
	public class PublicGoodsCdLogicException extends Exception{
		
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
		public PublicGoodsCdLogicException(int exceptionCode){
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
