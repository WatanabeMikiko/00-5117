/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.PCouponTicketDao;
import jp.co.groony.hm.dto.ConsumerKbnDto;
import jp.co.groony.hm.dto.CouponListDto;
import jp.co.groony.util.GrStr;

/**
 * クーポン別返信期間 ロジック
 * @author shirokawa
 *
 */
public class Hmma02216Logic extends Hmma022Logic {

	/**
	 * クーポン分析共通ロジック
	 */
	public CouponAnalyzeLogic couponAnalyzeLogic;

	/**
	 * 発行クーポン一覧　区分別値 DAO
	 */
	public CouponListValueDao couponListValueDao;

	/**
	 * 発行クーポン券 DAO
	 */
	public PCouponTicketDao pCouponTicketDao;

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
	final private boolean comma = false;


	/**
	 * 消費者種別・クーポン別　返信期間取得
	 */
	public List<CouponListValueDto> selectConsumerKbnReturn(final Integer companyCd, final Timestamp staTime, final Timestamp endTime, final Integer schTenpoGroupNo){

		return this.couponListValueDao.selectConsumerKbnReturn(companyCd,staTime,endTime,schTenpoGroupNo, false, null, null);

	}

	/**
	 * 発行クーポン一覧データフラグ設定
	 */
	public List<CouponListDto> setClDataFlg(List<CouponListDto> clItems, final List<CouponListValueDto> clvList){

		for(CouponListDto clDto : (List<CouponListDto>) clItems){
			clDto.setClDataFlg(false);
			for(CouponListValueDto clvDto : (List<CouponListValueDto>) clvList){
				if(this.couponAnalyzeLogic.compareCoupon(clvDto, clDto))
				{
					clDto.setClDataFlg(true);
				}
			}
		}

		return clItems;

	}

	/**
	 * 横方向テーブル作成
	 */
	public List<WidthTableDto> selectCouponUseWtDto(final List<CouponListDto> clItems, final List<ConsumerKbnDto> hmList, final List<CouponListValueDto> clvList){

		//最大値として色をつける項目リスト
		List<CouponListValueDto> maxClvList = new ArrayList<CouponListValueDto>();

		//最小値として色をつける項目リスト
		List<CouponListValueDto> minClvList = new ArrayList<CouponListValueDto>();


		DecimalFormat df = new DecimalFormat("0.#");
		for(CouponListDto clDto : (List<CouponListDto>) clItems){
			Double max = null;
			Double min = null;

			//最大値、最小値検出
			for(CouponListValueDto clvDto : (List<CouponListValueDto>) clvList){
				if(this.couponAnalyzeLogic.compareCoupon(clvDto, clDto))
				{
					double avg = Double.valueOf(df.format(Integer.valueOf(clvDto.getClvValue2()).floatValue() / Integer.valueOf(clvDto.getClvValue1()).floatValue()));
					if(max == null || (double)max <= avg)max = avg;
					if(min == null || (double)min >= avg)min = avg;
				}
			}

			//最大値、最小値設定（最大値、最小値は複数あることがあるため、検出された最大値、最小値と同じ値の項目全てを設定する）
			if(max != null && min != null && (double)max != (double)min){
				for(CouponListValueDto clvDto : (List<CouponListValueDto>) clvList){
					if(this.couponAnalyzeLogic.compareCoupon(clvDto, clDto))
					{
						double avg = Double.valueOf(df.format(Integer.valueOf(clvDto.getClvValue2()).floatValue() / Integer.valueOf(clvDto.getClvValue1()).floatValue()));
						if((double)max == avg)maxClvList.add(clvDto);
						if((double)min == avg)minClvList.add(clvDto);
					}
				}
			}
		}

		//消費者種別別最大値
		Double consumerKbnMax = null;
		//消費者種別別最小値
		Double consumerKbnMin = null;

		//消費者種別別最大値、最小値検出
		for(ConsumerKbnDto hmDto : (List<ConsumerKbnDto>) hmList){

			int consumerKbnSum = 0;
			int consumerKbnCnt = 0;
			for(CouponListValueDto clvDto : (List<CouponListValueDto>) clvList){
				if(this.couponAnalyzeLogic.compareString(hmDto.getItemCd(), clvDto.getClvKbn())){
					consumerKbnCnt += clvDto.getClvValue1();
					consumerKbnSum += clvDto.getClvValue2();
				}
			}
			if(consumerKbnCnt != 0){
				double avg = Double.valueOf(df.format(Integer.valueOf(consumerKbnSum).floatValue() / Integer.valueOf(consumerKbnCnt).floatValue()));

				if(consumerKbnMax == null || (double)consumerKbnMax <= avg)consumerKbnMax = avg;
				if(consumerKbnMin == null || (double)consumerKbnMin >= avg)consumerKbnMin = avg;
			}

		}


		//横方向テーブル
		List<WidthTableDto> wtList = new ArrayList<WidthTableDto>();

		//クーポン別合計値（縦・列）
		int couponSumAll[] = new int[clItems.size()];

		//クーポン別件数（縦・列）
		int couponCntAll[] = new int[clItems.size()];

		//縦のループ（消費者種別）
		for(ConsumerKbnDto hmDto : (List<ConsumerKbnDto>) hmList){

			//1行分のデータ
			WidthTableDto wtDto = new WidthTableDto();

			//1行分の内容リスト
			List<String> wtDataItems = new ArrayList<String>();

			//この1行にデータの存在フラグ
			boolean wtDataFlg = false;

			//消費者種別別合計値（横・行）
			int consumerKbnSum = 0;

			//消費者種別別件数（横・行）
			int consumerKbnCnt = 0;

			//横のループ（クーポン別）
			for(int i = 0 ; i < clItems.size(); i++ ){

				//一項目の合計値
				int sum = 0;
				//一項目の件数
				int cnt = 0;

				CouponListValueDto bkClvDto = null;

				//該当する消費者種別・クーポンの使用回数を内容の値に加算する
				for(CouponListValueDto clvDto : (List<CouponListValueDto>) clvList){

					if(this.couponAnalyzeLogic.compareCoupon(clvDto, clItems.get(i)) &&
							this.couponAnalyzeLogic.compareString(clvDto.getClvKbn(),hmDto.getItemCd()))
					{
						cnt += clvDto.getClvValue1();
						sum += clvDto.getClvValue2();

						bkClvDto = clvDto;
					}
				}

				//消費者種別別合計値と件数加算（1行分の値）
				consumerKbnCnt += cnt;
				consumerKbnSum += sum;

				//クーポン別合計値と件数加算（i列の値）
				couponCntAll[i] += cnt;
				couponSumAll[i] += sum;

				//内容の値を設定
				if(cnt == 0){
					wtDataItems.add("<div align='center'>-</div>");
				}else{
					String header = "";
					String footer = "";

					//最大値（返信期間が長い（最長））に最小値の色を設定
					for(CouponListValueDto maxClvDto : (List<CouponListValueDto>) maxClvList){
						if(bkClvDto.equals(maxClvDto)){
							header = "<div class=\"min\">";
							footer = "</div>";
						}
					}

					//最小値（返信期間が短い（最短））に最大値の色を設定
					for(CouponListValueDto minClvDto : (List<CouponListValueDto>) minClvList){
						if(bkClvDto.equals(minClvDto)){
							header = "<div class=\"" + HmConst.CLASS_MAX + "\">";
							footer = "</div>";
						}
					}

					wtDataItems.add(header + GrStr.fractionSpace(String.valueOf(Integer.valueOf(sum).floatValue() / Integer.valueOf(cnt).floatValue()), this.fraction, this.space, this.comma) + "日" + footer);
					wtDataFlg = true;//データ有り（利用有り）
				}

			}

			//最後の列に合計値を設定
			if(consumerKbnCnt == 0){
				wtDataItems.add("<div align='center'>-</div>");
			}else{
				double avg = Double.valueOf(df.format(Integer.valueOf(consumerKbnSum).floatValue() / Integer.valueOf(consumerKbnCnt).floatValue()));
				String header = "";
				String footer = "";

				//最大値（返信期間が長い（最長））に最小値の色を設定
				if(consumerKbnMax == avg && (double)consumerKbnMax != (double)consumerKbnMin){
					header = "<div class=\"min\">";
					footer = "</div>";
				}

				//最小値（返信期間が短い（最短））に最大値の色を設定
				if(consumerKbnMin == avg && (double)consumerKbnMax != (double)consumerKbnMin){
					header = "<div class=\"" + HmConst.CLASS_MAX + "\">";
					footer = "</div>";
				}
				wtDataItems.add(header + GrStr.fractionSpace(String.valueOf(avg), this.fraction, this.space, this.comma) + "日" + footer);
				wtDataFlg = true;//データ有り（利用有り）
			}

			//1行分のデータを設定
			wtDto.setWtTitle(hmDto.getItemName());//タイトル名（消費者種別名を設定）
			wtDto.setWtTitleKbn(hmDto.getItemCd());//タイトルの区分（消費者種別の区分を設定）
			wtDto.setWtDataItems(wtDataItems);//各内容を設定
			wtDto.setWtDataFlg(wtDataFlg);
			wtList.add(wtDto);//リストに追加

		}


		//最下行の列ごとの合計値の行を作成
		//1行分のデータ
		WidthTableDto wtDto = new WidthTableDto();

		//1行分の内容リスト
		List<String> wtDataItems = new ArrayList<String>();

		//全合計値
		int allCnt = 0;
		int allSum = 0;

		//合計の行にデータの存在フラグ
		boolean wtDataFlg = false;

		//クーポン別合計値を各内容に設定
		for(int i = 0 ; i < clItems.size() ; i++ ){
			allCnt += couponCntAll[i];
			allSum += couponSumAll[i];
			if(couponCntAll[i] == 0){
				wtDataItems.add("<div align='center'>-</div>");
			}else{
				wtDataItems.add(GrStr.fractionSpace(String.valueOf(Integer.valueOf(couponSumAll[i]).floatValue() / Integer.valueOf(couponCntAll[i]).floatValue()), this.fraction, this.space, this.comma) + "日");
				wtDataFlg = true;
			}
		}

		//1行分のデータを設定
		if(allCnt == 0){
			wtDataItems.add("<div align='center'>-</div>");
		}else{
			wtDataItems.add(GrStr.fractionSpace(String.valueOf(Integer.valueOf(allSum).floatValue() / Integer.valueOf(allCnt).floatValue()), this.fraction, this.space, this.comma) + "日");
			wtDataFlg = true;
		}

		wtDto.setWtTitle("返信期間平均");//タイトル設定
		wtDto.setWtTitleKbn("99");//平均用区分（Hmma02216内で使用）
		wtDto.setWtDataItems(wtDataItems);//各内容を設定
		wtDto.setWtDataFlg(wtDataFlg);
		wtList.add(wtDto);//リストに追加

		return wtList;

	}

}