/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma025;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.AfterFollowMailSendTempDao;
import jp.co.groony.hm.dao.ConsumerKbnDao;
import jp.co.groony.hm.dao.HanyouMastDao;
import jp.co.groony.hm.dto.ConsumerKbnDto;
import jp.co.groony.hm.dto.KokyakuExpRfmAnalyzeDto;
import jp.co.groony.hm.dto.RfValuesDto;

/**
 * RFM分析TOP ロジック
 * @author shirokawa
 *
 */
public class Hmma02500Logic extends Hmma025Logic {

	/**
	 * 汎用マスタTBL DAO
	 */
	public HanyouMastDao hanyouMastDao;

	/**
	 * アフターフォローメール配信リストの一時テーブルDAO
	 */
	public transient AfterFollowMailSendTempDao afterFollowMailSendTempDao;

	/**
	 * F1開始値
	 */
	private Double f1From;

	/**
	 * F1終了値
	 */
	private Double f1To;

	/**
	 * F2開始値
	 */
	private Double f2From;

	/**
	 * F2終了値
	 */
	private Double f2To;

	/**
	 * F3開始値
	 */
	private Double f3From;

	/**
	 * F3終了値
	 */
	private Double f3To;

	/**
	 * F3限界値
	 */
	private Double f3Limit;

	/**
	 * 各F値の幅
	 */
	private Double fWidth;

	/**
	 * F1表示倍率
	 */
	private Double f1Rate;

	/**
	 * F2表示倍率
	 */
	private Double f2Rate;

	/**
	 * F3表示倍率
	 */
	private Double f3Rate;

	/**
	 * R1開始値
	 */
	private Double r1From;

	/**
	 * R1終了値
	 */
	private Double r1To;

	/**
	 * R2開始値
	 */
	private Double r2From;

	/**
	 * R2終了値
	 */
	private Double r2To;

	/**
	 * R3開始値
	 */
	private Double r3From;

	/**
	 * R3終了値
	 */
	private Double r3To;

	/**
	 * 各F値の幅
	 */
	private Double rWidth;

	/**
	 * R1表示倍率
	 */
	private Double r1Rate;

	/**
	 * R2表示倍率
	 */
	private Double r2Rate;

	/**
	 * R3表示倍率
	 */
	private Double r3Rate;

	/* Add start n.shinki 年代マスタの設定 */
	/**
	 * 年代種別マスタ DAO
	 */
	public ConsumerKbnDao consumerKbnDao;
	/* Add end n.shinki 年代マスタの設定 */

	/**
	 * R値設定
	 * @param rfvDto
	 */
	public void setRValue(RfValuesDto rfvDto,Integer rWidth){

		//R値設定
		this.r3From = 0d;
		this.r3To = rfvDto.getRfvR3().doubleValue();
		this.r2From = rfvDto.getRfvR3().doubleValue() + 1d;
		this.r2To = rfvDto.getRfvR2().doubleValue();
		this.r1From = rfvDto.getRfvR2().doubleValue() + 1d;
		this.r1To = rfvDto.getRfvR1().doubleValue();

		//R3の範囲
		Double r3Range = this.r3To - this.r3From + 1d;
		//R2の範囲
		Double r2Range = this.r2To - this.r2From + 1d;
		//R1の範囲
		Double r1Range = this.r1To - this.r1From + 1d;

		this.rWidth = rWidth.doubleValue();

		//R3表示倍率
		this.r3Rate = this.rWidth / r3Range;
		//R2表示倍率
		this.r2Rate = this.rWidth / r2Range;
		//R1表示倍率
		this.r1Rate = this.rWidth / r1Range;

	}

	/**
	 * R値調整
	 * @param fval
	 * @return
	 */
	public Integer adjustRValue(Integer rval){

		if(rval == null)return null;

		//R3,R2,R1により処理を振り分ける
		if(rval >= this.r3From && rval <= this.r3To){
			//(R値-R3From) * R3倍率 + (R3倍率/2) + R幅*0
			Double r3 = (rval - this.r3From) * this.r3Rate + (this.r3Rate / 2);
			return r3.intValue();
		}
		else if(rval >= this.r2From && rval <= this.r2To){
			//(R値-R2From) * R2倍率 + (R2倍率/2) + R幅*1
			Double r2 = (rval - this.r2From) * this.r2Rate + (this.r2Rate / 2) + this.rWidth;
			return r2.intValue();
		}
		else if(rval >= this.r1From && rval <= this.r1To){
			//(R値-R1From) * R1倍率 + (R1倍率/2) + R幅*2
			Double r1 = (rval - this.r1From) * this.r1Rate + (this.r1Rate / 2) + this.rWidth * 2;
			return r1.intValue();
		}
		else if( rval > this.r1To ) {

			Double r0 = (this.r1To - this.r1From) * this.r1Rate + (this.r1Rate / 2) + this.rWidth * 2;
			return r0.intValue() + 25;
		}

		return null;
	}

	/**
	 * F値設定
	 * @param rfvDto
	 */
	public void setFValue(RfValuesDto rfvDto,Integer fWidth,Integer f3Limit){

		//F値設定
		this.f1From = rfvDto.getRfvF1From().doubleValue();
		this.f1To = rfvDto.getRfvF1To().doubleValue();
		this.f2From = rfvDto.getRfvF2From().doubleValue();
		this.f2To = rfvDto.getRfvF2To().doubleValue();
		this.f3From = rfvDto.getRfvF3From().doubleValue();
		this.f3To = rfvDto.getRfvF3To().doubleValue();

		//F3限界値
		this.f3Limit = f3Limit.doubleValue();

		//F1の範囲
		Double f1Range = this.f1To - this.f1From + 1d;
		//F2の範囲
		Double f2Range = this.f2To - this.f2From + 1d;
		//F3の範囲
		Double f3Range = this.f3Limit - this.f3From + 1d;

		this.fWidth = fWidth.doubleValue();

		//F1表示倍率
		this.f1Rate = this.fWidth / f1Range;
		//F2表示倍率
		this.f2Rate = this.fWidth / f2Range;
		//F3表示倍率
		this.f3Rate = this.fWidth / f3Range;
	}

	/**
	 * F値調整
	 * @param fval
	 * @return
	 */
	public Integer adjustFValue(Integer fval){

		if(fval == null)return null;

		//F1,F2,F3により処理を振り分ける
		if(fval >= this.f1From && fval <= this.f1To){
			//(F値-F1From) * F1倍率 + (F1倍率/2) + F幅*0
			Double f1 = this.fWidth*3 - ((fval - this.f1From) * this.f1Rate + (this.f1Rate / 2));
			return f1.intValue();
		}
		else if(fval >= this.f2From && fval <= this.f2To){
			//(F値-F2From) * F2倍率 + (F2倍率/2) + F幅*1
			Double f2 = this.fWidth*3 - ((fval - this.f2From) * this.f2Rate + (this.f2Rate / 2) + this.fWidth);
			return f2.intValue();
		}
		else if(fval >= this.f3From && fval <= this.f3To){
			//F3限界値を超えている場合、限界値に丸める
			if(fval > this.f3Limit)fval = this.f3Limit.intValue();
			//(F値-F3From) * F3倍率 + (F3倍率/2) + F幅*2
			Double f1 = this.fWidth*3 -  ((fval - this.f3From) * this.f3Rate + (this.f3Rate / 2) + this.fWidth * 2);
			return f1.intValue();
		}

		return null;
	}

	/**
	 *
	 * @param fval
	 * @return
	 */
	public List<RfmAnalyzeMatrixDto> createMatrix(Integer companyCd,Integer tenpoGroupNo,List<KokyakuExpRfmAnalyzeDto> keraItems,RfValuesDto rfvDto){

		/* Change start n.shinki 年代マスタの設定 */
//		List<HanyouMastDto> hanList = this.hanyouMastDao.selectByHanyouCd(HmConst.HCD_CONSUMER_KBN);
//
//		//消費者種別未登録項目生成
//		HanyouMastDto haDto = new HanyouMastDto();
		List<ConsumerKbnDto> hanList = this.consumerKbnDao.selectListByCompanyCd(companyCd);

		//消費者種別未登録項目生成
		ConsumerKbnDto haDto = new ConsumerKbnDto();
		/* Change end n.shinki 年代マスタの設定 */

		haDto.setItemName(this.hmCommonLogic.getStrParam( null, null, "hmma022.null.consumerKbn"));
		//生成した消費者種別未登録項目をセット
		hanList.add(haDto);

		//小計項目生成
//		haDto = new HanyouMastDto();
		haDto = new ConsumerKbnDto();
		haDto.setItemCd("小計");
		haDto.setItemName("小計");
		//生成した小計項目をセット
		hanList.add(haDto);
		List<RfmAnalyzeMatrixDto> matrixItems = new ArrayList<RfmAnalyzeMatrixDto>();

//		for(HanyouMastDto hmDto:hanList){
		for(ConsumerKbnDto hmDto:hanList){
			RfmAnalyzeMatrixDto matrixDto = new RfmAnalyzeMatrixDto();
			matrixDto.setConsumerKbn(hmDto.getItemCd());
			matrixDto.setConsumerKbnName(hmDto.getItemName());
			matrixDto.setRfg1Count(0);
			matrixDto.setRfg2Count(0);
			matrixDto.setRfg3Count(0);
			matrixDto.setRfg4Count(0);
			matrixDto.setRfg5Count(0);
			matrixDto.setRfg6Count(0);
			matrixDto.setRfg7Count(0);
			matrixItems.add(matrixDto);
		}

		//RFMグループにより処理を分ける
		for(KokyakuExpRfmAnalyzeDto keraDto:keraItems){
			if(0 <= keraDto.getKyaexrfmaRValue() && keraDto.getKyaexrfmaRValue() <= rfvDto.getRfvR3()){
				//R3
				if(rfvDto.getRfvF1From() <= keraDto.getKyaexrfmaPurchaseFrequency() && keraDto.getKyaexrfmaPurchaseFrequency() <= rfvDto.getRfvF1To()){
					//R3F1 RFMグループ3
					for(RfmAnalyzeMatrixDto matrixDto:matrixItems){
//						if(compareString(matrixDto.getConsumerKbn(),this.getConsumerKbn(companyCd, keraDto.getKyaSex(),keraDto.getKyaNendai())) || "小計".equals(matrixDto.getConsumerKbn()))matrixDto.addRfg3Count();
						if(compareString(matrixDto.getConsumerKbn(),keraDto.getConsumerKbnCd()) || "小計".equals(matrixDto.getConsumerKbn()))matrixDto.addRfg3Count();
					}
				}else if(rfvDto.getRfvF2From() <= keraDto.getKyaexrfmaPurchaseFrequency() && keraDto.getKyaexrfmaPurchaseFrequency() <= rfvDto.getRfvF2To()){
					//R3F2 RFMグループ2
					for(RfmAnalyzeMatrixDto matrixDto:matrixItems){
//						if(compareString(matrixDto.getConsumerKbn(),this.getConsumerKbn(companyCd, keraDto.getKyaSex(),keraDto.getKyaNendai())) || "小計".equals(matrixDto.getConsumerKbn()))matrixDto.addRfg2Count();
						if(compareString(matrixDto.getConsumerKbn(),keraDto.getConsumerKbnCd()) || "小計".equals(matrixDto.getConsumerKbn()))matrixDto.addRfg2Count();
					}
				}else if(rfvDto.getRfvF3From() <= keraDto.getKyaexrfmaPurchaseFrequency() && keraDto.getKyaexrfmaPurchaseFrequency() <= rfvDto.getRfvF3To()){
					//R3F3 RFMグループ1
					for(RfmAnalyzeMatrixDto matrixDto:matrixItems){
//						if(compareString(matrixDto.getConsumerKbn(),this.getConsumerKbn(companyCd, keraDto.getKyaSex(),keraDto.getKyaNendai())) || "小計".equals(matrixDto.getConsumerKbn()))matrixDto.addRfg1Count();
						if(compareString(matrixDto.getConsumerKbn(),keraDto.getConsumerKbnCd()) || "小計".equals(matrixDto.getConsumerKbn()))matrixDto.addRfg1Count();
					}
				}
			}
			else if(rfvDto.getRfvR3()+1 <= keraDto.getKyaexrfmaRValue() && keraDto.getKyaexrfmaRValue() <= rfvDto.getRfvR2()){
				//R2
				if(rfvDto.getRfvF1From() <= keraDto.getKyaexrfmaPurchaseFrequency() && keraDto.getKyaexrfmaPurchaseFrequency() <= rfvDto.getRfvF2To()){
					//R2F1-2 RFMグループ5
					for(RfmAnalyzeMatrixDto matrixDto:matrixItems){
//						if(compareString(matrixDto.getConsumerKbn(),this.getConsumerKbn(companyCd, keraDto.getKyaSex(),keraDto.getKyaNendai())) || "小計".equals(matrixDto.getConsumerKbn()))matrixDto.addRfg5Count();
						if(compareString(matrixDto.getConsumerKbn(),keraDto.getConsumerKbnCd()) || "小計".equals(matrixDto.getConsumerKbn()))matrixDto.addRfg5Count();
					}
				}else if(rfvDto.getRfvF3From() <= keraDto.getKyaexrfmaPurchaseFrequency() && keraDto.getKyaexrfmaPurchaseFrequency() <= rfvDto.getRfvF3To()){
					//R2F3 RFMグループ4
					for(RfmAnalyzeMatrixDto matrixDto:matrixItems){
//						if(compareString(matrixDto.getConsumerKbn(),this.getConsumerKbn(companyCd, keraDto.getKyaSex(),keraDto.getKyaNendai())) || "小計".equals(matrixDto.getConsumerKbn()))matrixDto.addRfg4Count();
						if(compareString(matrixDto.getConsumerKbn(),keraDto.getConsumerKbnCd()) || "小計".equals(matrixDto.getConsumerKbn()))matrixDto.addRfg4Count();
					}
				}
			}
			else if(rfvDto.getRfvR2()+1 <= keraDto.getKyaexrfmaRValue()){
				//R1
				if(rfvDto.getRfvF1From() <= keraDto.getKyaexrfmaPurchaseFrequency() && keraDto.getKyaexrfmaPurchaseFrequency() <= rfvDto.getRfvF2To()){
					//R1F1-2 RFMグループ7
					for(RfmAnalyzeMatrixDto matrixDto:matrixItems){
//						if(compareString(matrixDto.getConsumerKbn(),this.getConsumerKbn(companyCd, keraDto.getKyaSex(),keraDto.getKyaNendai())) || "小計".equals(matrixDto.getConsumerKbn()))matrixDto.addRfg7Count();
						if(compareString(matrixDto.getConsumerKbn(),keraDto.getConsumerKbnCd()) || "小計".equals(matrixDto.getConsumerKbn()))matrixDto.addRfg7Count();
					}
				}else if(rfvDto.getRfvF3From() <= keraDto.getKyaexrfmaPurchaseFrequency() && keraDto.getKyaexrfmaPurchaseFrequency() <= rfvDto.getRfvF3To()){
					//R1F3 RFMグループ6
					for(RfmAnalyzeMatrixDto matrixDto:matrixItems){
//						if(compareString(matrixDto.getConsumerKbn(),this.getConsumerKbn(companyCd, keraDto.getKyaSex(),keraDto.getKyaNendai())) || "小計".equals(matrixDto.getConsumerKbn()))matrixDto.addRfg6Count();
						if(compareString(matrixDto.getConsumerKbn(),keraDto.getConsumerKbnCd()) || "小計".equals(matrixDto.getConsumerKbn()))matrixDto.addRfg6Count();
					}
				}
			}
		}

		return matrixItems;
	}

	/**
	 * 文字列比較
	 */
	private boolean compareString (String val1, String val2){

		try{
			if(val1.equals(val2)){
				return true;
			}else{
				return false;
			}
		}catch(NullPointerException e){
			//NULL同士の場合、同じ値とする
			if(val1 == null && val2 == null){
				return true;
			}else{
				return false;
			}
		}
	}

//	/**
//	 * 消費者種別を求める
//	 * @param kyaSex
//	 * @param kyaNendai
//	 * @return
//	 */
//	private String getConsumerKbn(Integer companyCd, String kyaSex,String kyaNendai){
//
//		if(kyaSex == null || kyaNendai == null)return null;
//
//		ConsumerKbnDto dtoConsumerKbn = this.consumerKbnDao.selectByNendaiSex(companyCd, kyaNendai, kyaSex);
//		if(null != dtoConsumerKbn) {
//			return dtoConsumerKbn.getConsumerKbnCd();
//		}
//
//		return null;
//	}

	/**
	 * アフターフォロー分析で選択した顧客をクリア
	 * @param sessionId		セッションID
	 */
	public void allSelectOff(String sessionId) {

		this.afterFollowMailSendTempDao.deleteAllSelect(sessionId);
	}

}
