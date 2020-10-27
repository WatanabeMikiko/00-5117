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
 * クーポン別利用率 ロジック
 * @author shirokawa
 *
 */
public class Hmma02213Logic extends Hmma022Logic {

	/**
	 * クーポン分析共通ロジック
	 */
	public CouponAnalyzeLogic couponAnalyzeLogic;

	/**
	 * 発行クーポン一覧　区分別値 DAO
	 */
	public CouponListValueDao couponListValueDao;

	/**
	 * 発行なし、利用ありの時のフラグ
	 */
	private boolean infinityFlg = false;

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
	 * クーポン・消費者種別別　クーポン発行数・使用数取得
	 */
	public List<CouponListValueDto> selectConsumerKbnCount(final Integer companyCd, final Timestamp staTime, final Timestamp endTime, final Integer schTenpoGroupNo){

		return this.couponListValueDao.selectConsumerKbnCount(companyCd, staTime, endTime, schTenpoGroupNo, false, null, null);

	}

	/**
	 * 発行クーポン一覧データフラグ設定
	 */
	public List<CouponListDto> setClDataFlg(List<CouponListDto> clItems, final List<CouponListValueDto> clvList){

		for(CouponListDto clDto : (List<CouponListDto>) clItems){
			clDto.setClDataFlg(false);
			for(CouponListValueDto clvDto : (List<CouponListValueDto>) clvList){
				if(this.couponAnalyzeLogic.compareCoupon(clvDto, clDto)){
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

		this.infinityFlg = false;

		//横方向テーブル
		List<WidthTableDto> wtList = new ArrayList<WidthTableDto>();

		//クーポン別発行数合計値（縦・列）
		int pCouponSumAll[] = new int[clItems.size()];

		//クーポン別利用数合計値（縦・列）
		int uCouponSumAll[] = new int[clItems.size()];

		//縦のループ（消費者種別）
		for(ConsumerKbnDto hmDto : (List<ConsumerKbnDto>) hmList){

			//1行分のデータ
			WidthTableDto wtDto = new WidthTableDto();

			//1行分の内容リスト
			List<String> wtDataItems = new ArrayList<String>();

			//この1行にデータの存在フラグ
			boolean wtDataFlg = false;

			//消費者種別別発行数合計値（横・行）
			int pConsumerKbnSum = 0;

			//消費者種別別利用数合計値（横・行）
			int uConsumerKbnSum = 0;

			//横のループ（クーポン別）
			for(int i = 0 ; i < clItems.size(); i++ ){

				//一項目の値
				int pCoupon = 0;
				int uCoupon = 0;

				//該当する消費者種別・クーポンの使用回数を内容の値に加算する
				for(CouponListValueDto clvDto : (List<CouponListValueDto>) clvList){

					if(this.couponAnalyzeLogic.compareCoupon(clvDto,clItems.get(i)) &&
						this.couponAnalyzeLogic.compareString(clvDto.getClvKbn(),hmDto.getItemCd()))
					{
						pCoupon += clvDto.getClvValue1();
						uCoupon += clvDto.getClvValue2();
					}
				}

				//消費者種別別合計値加算（1行分の値）
				pConsumerKbnSum += pCoupon;
				uConsumerKbnSum += uCoupon;

				//クーポン別合計値加算（i列の値）
				pCouponSumAll[i] += pCoupon;
				uCouponSumAll[i] += uCoupon;

				//内容の値を設定
				wtDataItems.add(Integer.toString(pCoupon));
				wtDataItems.add(Integer.toString(uCoupon));
				if(pCoupon == 0){
					if(uCoupon == 0){
						//発行無し、利用無し
						wtDataItems.add("<div align='center'>-</div>");//発行無し、利用無し
					}else{
						//発行無し、利用有り
						wtDataItems.add("<div align='center' style='color:red'>-</div>");//発行無し、利用有り
						this.infinityFlg = true;
						wtDataFlg = true;//データ有り（利用有り）
					}

				}else{
					//発行有り
					wtDataItems.add(GrStr.fractionSpace(String.valueOf(Integer.valueOf(uCoupon).floatValue()/Integer.valueOf(pCoupon).floatValue()*100),this.fraction,this.space,this.comma) + "%");
					wtDataFlg = true;//データ有り（発行有り）
				}

			}

			//1行分のデータを設定
			wtDataItems.add(Integer.toString(pConsumerKbnSum));//最後の列に合計値を設定
			wtDataItems.add(Integer.toString(uConsumerKbnSum));
			if(pConsumerKbnSum == 0){
				if(uConsumerKbnSum == 0){
					//発行無し、利用無し
					wtDataItems.add("<div align='center'>-</div>");//発行なし、利用なし
				}else{
					//発行無し、利用有り
					wtDataItems.add("<div align='center' style='color:red'>-</div>");//発行なし、利用あり
					this.infinityFlg = true;
				}

			}else{
				//発行有り
				wtDataItems.add(GrStr.fractionSpace(String.valueOf(Integer.valueOf(uConsumerKbnSum).floatValue()/Integer.valueOf(pConsumerKbnSum).floatValue()*100),this.fraction,this.space,this.comma) + "%");
			}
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
		int pAllSum = 0;
		int uAllSum = 0;

		//合計の行にデータの存在フラグ
		boolean wtDataFlg = false;

		//クーポン別合計値を各内容に設定
		for(int i = 0 ; i < clItems.size() ; i++){
			pAllSum += pCouponSumAll[i];
			uAllSum += uCouponSumAll[i];
			wtDataItems.add(Integer.toString(pCouponSumAll[i]));
			wtDataItems.add(Integer.toString(uCouponSumAll[i]));
			if(pCouponSumAll[i] == 0){
				if(uCouponSumAll[i] == 0){
					//発行無し、利用無し
					wtDataItems.add("<div align='center'>-</div>");//発行なし、利用なし
				}else{
					//発行無し、利用有り
					wtDataItems.add("<div align='center' style='color:red'>-</div>");//発行なし、利用あり
					this.infinityFlg = true;
					wtDataFlg = true;
				}
			}else{
				wtDataItems.add(GrStr.fractionSpace(String.valueOf(Integer.valueOf(uCouponSumAll[i]).floatValue()/Integer.valueOf(pCouponSumAll[i]).floatValue()*100),this.fraction,this.space,this.comma) + "%");
				wtDataFlg = true;
			}
		}

		//1行分のデータを設定
		wtDataItems.add(Integer.toString(pAllSum));//最後の列に全合計値を設定
		wtDataItems.add(Integer.toString(uAllSum));
		if(pAllSum == 0){
			if(uAllSum == 0){
				//発行無し、利用無し
				wtDataItems.add("<div align='center'>-</div>");//発行なし、利用なし
			}else{
				//発行無し、利用有り
				wtDataItems.add("<div align='center' style='color:red'>-</div>");//発行なし、利用あり
			}
		}else{
			wtDataItems.add(GrStr.fractionSpace(String.valueOf(Integer.valueOf(uAllSum).floatValue()/Integer.valueOf(pAllSum).floatValue()*100),this.fraction,this.space,this.comma) + "%");
		}
		wtDto.setWtTitle("合計");//タイトル設定
		wtDto.setWtTitleKbn("99");//合計用区分（Hmma02213内で使用）
		wtDto.setWtDataItems(wtDataItems);//各内容を設定
		wtDto.setWtDataFlg(wtDataFlg);
		wtList.add(wtDto);//リストに追加

		return wtList;

	}


	public boolean isInfinityFlg() {
		return infinityFlg;
	}

	public void setInfinityFlg(boolean infinityFlg) {
		this.infinityFlg = infinityFlg;
	}
}