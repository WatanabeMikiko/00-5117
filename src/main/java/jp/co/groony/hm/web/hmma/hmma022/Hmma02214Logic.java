/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dto.ConsumerKbnDto;
import jp.co.groony.hm.dto.CouponListDto;
import jp.co.groony.util.GrStr;

/**
 * クーポン別客単価 ロジック
 * @author shirokawa
 *
 */
public class Hmma02214Logic extends Hmma022Logic {

	/**
	 * クーポン分析共通ロジック
	 */
	public CouponAnalyzeLogic couponAnalyzeLogic;

	/**
	 * 発行クーポン一覧　区分別値 DAO
	 */
	public CouponListValueDao couponListValueDao;

	/**
	 * 消費者種別別売上 DAO
	 */
	public ConsumerSalesDao consumerSalesDao;

	/**
	 * 表示する小数点以下桁数
	 */
	final private int fraction = 1;

	/**
	 * 割り切れた場合の小数点以下桁数まで埋めるスペース文字
	 */
	final private String space = "&nbsp;";

	/**
	 * カンマ付き表示可否
	 */
	final private boolean comma = true;

	/**
	 * 消費者種別・クーポン別　平均売上小計取得
	 */
	public List<CouponListValueDto> selectConsumerKbnAvg(final Integer companyCd, final Timestamp staTime, final Timestamp endTime, final Integer schTenpoGroupNo){

		return this.couponListValueDao.selectConsumerKbnSalTotal(companyCd,staTime,endTime,schTenpoGroupNo);

	}

	/**
	 * 消費者種別別売上取得
	 */
	public List<ConsumerSalesDto> selectConsumerSales(final Integer companyCd, final Timestamp staTime, final Timestamp endTime, final Integer schTenpoGroupNo){

		return this.consumerSalesDao.selectConsumerSales(companyCd, staTime, endTime,schTenpoGroupNo);

	}

	/**
	 * クーポン使用会計の消費者種別別売上取得
	 */
	public List<ConsumerSalesDto> selectCouponConsumerSales(final Integer companyCd, final Timestamp staTime, final Timestamp endTime, final Integer schTenpoGroupNo){

		return this.consumerSalesDao.selectCouponConsumerSales(companyCd, staTime, endTime,schTenpoGroupNo);

	}

	/**
	 * 横方向テーブル作成
	 */
	public List<WidthTableDto> selectCouponUseWtDto(final List<CouponListDto> clItems, final List<ConsumerKbnDto> hmList, final List<CouponListValueDto> clvList, final List<ConsumerSalesDto> csList, final List<ConsumerSalesDto> couponCsList){

		//横方向テーブル
		List<WidthTableDto> wtList = new ArrayList<WidthTableDto>();

		//クーポン別合計値（縦・列）
		int couponSumAll[] = new int[clItems.size()];

		//クーポン別件数（縦・列）
		int couponCntAll[] = new int[clItems.size()];

		//縦のループ（消費者種別）
		for(ConsumerKbnDto hmDto : (List<ConsumerKbnDto>) hmList){

			//消費者種別別売上
			Integer csCount = 0;
			Integer csTotal = 0;
			for(ConsumerSalesDto csDto : csList){
				if(this.couponAnalyzeLogic.compareString(csDto.getSalConsumerKbn(), hmDto.getItemCd())){
					csCount = csDto.getCsCount();
					csTotal = csDto.getCsTotal();
				}
			}

			//クーポン使用会計の消費者種別別売上
			Integer couponCsCount = 0;
			Integer couponCsTotal = 0;
			for(ConsumerSalesDto couponCsDto : couponCsList){
				if(this.couponAnalyzeLogic.compareString(couponCsDto.getSalConsumerKbn(), hmDto.getItemCd())){
					couponCsCount = couponCsDto.getCsCount();
					couponCsTotal = couponCsDto.getCsTotal();
				}
			}

			//1行分のデータ
			WidthTableDto wtDto = new WidthTableDto();

			//1行分の内容リスト
			List<String> wtDataItems = new ArrayList<String>();

			//横のループ（クーポン別）
			for(int i = 0 ; i < clItems.size(); i++ ){

				//一項目の合計値
				int sum = 0;
				//一項目の件数
				int cnt = 0;

				//該当する消費者種別・クーポンの使用回数を内容の値に加算する
				for(CouponListValueDto clvDto : (List<CouponListValueDto>) clvList){

					if(this.couponAnalyzeLogic.compareCoupon(clvDto, clItems.get(i)) &&
							this.couponAnalyzeLogic.compareString(clvDto.getClvKbn(),hmDto.getItemCd()))
					{
						cnt += clvDto.getClvValue1();
						sum += clvDto.getClvValue2();
					}
				}

				//クーポン別合計値と件数加算（i列の値）
				couponCntAll[i] += cnt;
				couponSumAll[i] += sum;

				//内容の値を設定（クーポン使用）
				if(cnt == 0){
					wtDataItems.add("<div align='center'>-</div>");
				}else{
					wtDataItems.add(GrStr.fractionSpace(String.valueOf(Integer.valueOf(sum).floatValue() / Integer.valueOf(cnt).floatValue()), this.fraction, this.space, this.comma) + "円");
				}

				//内容の値を設定（クーポン未使用）
				if(csCount - cnt == 0){
					wtDataItems.add("<div align='center'>-</div>");
				}else{
					wtDataItems.add(GrStr.fractionSpace(String.valueOf(Integer.valueOf(csTotal - sum).floatValue() / Integer.valueOf(csCount - cnt).floatValue()), this.fraction, this.space, this.comma) + "円");
				}

			}


			//最後の列に合計値を設定（クーポン使用）
			if(couponCsCount == 0){
				wtDataItems.add("<div align='center'>-</div>");
			}else{
				wtDataItems.add(GrStr.fractionSpace(String.valueOf(Integer.valueOf(couponCsTotal).floatValue() / Integer.valueOf(couponCsCount).floatValue()), this.fraction, this.space, this.comma) + "円");
			}

			//最後の列に合計値を設定（クーポン未使用）
			if(csCount - couponCsCount == 0){
				wtDataItems.add("<div align='center'>-</div>");
			}else{
				wtDataItems.add(GrStr.fractionSpace(String.valueOf(Integer.valueOf(csTotal - couponCsTotal).floatValue() / Integer.valueOf(csCount - couponCsCount).floatValue()), this.fraction, this.space, this.comma) + "円");
			}

			//最後の列に合計値を設定（通常単価）
			if(csCount == 0){
				wtDataItems.add("<div align='center'>-</div>");
			}else{
				wtDataItems.add(GrStr.fractionSpace(String.valueOf(Integer.valueOf(csTotal).floatValue() / Integer.valueOf(csCount).floatValue()), this.fraction, this.space, this.comma) + "円");
			}

			//1行分のデータを設定
			wtDto.setWtTitle(hmDto.getItemName());//タイトル名（消費者種別名を設定）
			wtDto.setWtDataItems(wtDataItems);//各内容を設定
			wtList.add(wtDto);//リストに追加

		}


		//最下行の列ごとの合計値の行を作成
		//1行分のデータ
		WidthTableDto wtDto = new WidthTableDto();

		//1行分の内容リスト
		List<String> wtDataItems = new ArrayList<String>();

		//売上の合計
		Integer csCount = 0;
		Integer csTotal = 0;
		for(ConsumerSalesDto csDto : csList){
			csCount += csDto.getCsCount();
			csTotal += csDto.getCsTotal();
		}

		//クーポン使用会計の売上の合計
		Integer couponCsCount = 0;
		Integer couponCsTotal = 0;
		for(ConsumerSalesDto couponCsDto : couponCsList){
			couponCsCount += couponCsDto.getCsCount();
			couponCsTotal += couponCsDto.getCsTotal();
		}

		//クーポン別合計値を各内容に設定
		for(int i = 0 ; i < clItems.size() ; i++ ){

			//クーポン使用
			if(couponCntAll[i] == 0){
				wtDataItems.add("<div align='center'>-</div>");
			}else{
				wtDataItems.add(GrStr.fractionSpace(String.valueOf(Integer.valueOf(couponSumAll[i]).floatValue() / Integer.valueOf(couponCntAll[i]).floatValue()), this.fraction, this.space, this.comma) + "円");
			}
			//クーポン未使用
			if(csCount - couponCntAll[i] == 0){
				wtDataItems.add("<div align='center'>-</div>");
			}else{
				wtDataItems.add(GrStr.fractionSpace(String.valueOf(Integer.valueOf(csTotal - couponSumAll[i]).floatValue() / Integer.valueOf(csCount - couponCntAll[i]).floatValue()), this.fraction, this.space, this.comma) + "円");
			}
		}


		//クーポン使用
		if(couponCsCount == 0){
			wtDataItems.add("<div align='center'>-</div>");
		}else{
			wtDataItems.add(GrStr.fractionSpace(String.valueOf(Integer.valueOf(couponCsTotal).floatValue() / Integer.valueOf(couponCsCount).floatValue()), this.fraction, this.space, this.comma) + "円");
		}

		//クーポン未使用
		if(csCount - couponCsCount == 0){
			wtDataItems.add("<div align='center'>-</div>");
		}else{
			wtDataItems.add(GrStr.fractionSpace(String.valueOf(Integer.valueOf(csTotal - couponCsTotal).floatValue() / Integer.valueOf(csCount - couponCsCount).floatValue()), this.fraction, this.space, this.comma) + "円");
		}

		//通常単価
		if(csCount == 0){
			wtDataItems.add("<div align='center'>-</div>");
		}else{
			wtDataItems.add(GrStr.fractionSpace(String.valueOf(Integer.valueOf(csTotal).floatValue() / Integer.valueOf(csCount).floatValue()), this.fraction, this.space, this.comma) + "円");
		}

		//1行分のデータを設定
		wtDto.setWtTitle("クーポン別単価");//タイトル設定
		wtDto.setWtDataItems(wtDataItems);//各内容を設定
		wtList.add(wtDto);//リストに追加

		return wtList;

	}
}