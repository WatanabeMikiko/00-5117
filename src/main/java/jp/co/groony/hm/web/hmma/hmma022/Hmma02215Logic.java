/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma022;

import java.sql.Time;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.ChangeDateTimeDao;
import jp.co.groony.hm.dto.CouponListDto;
import jp.co.groony.hm.dto.PCouponTicketDto;
import jp.co.groony.util.GrDate;

/**
 * クーポン別利用時間帯 ロジック
 * @author shirokawa
 *
 */
public class Hmma02215Logic extends Hmma022Logic {

	/**
	 * クーポン分析共通ロジック
	 */
	public CouponAnalyzeLogic couponAnalyzeLogic;

	/**
	 * 発行クーポン一覧　区分別値 DAO
	 */
	public CouponListValueDao couponListValueDao;

	/**
	 * 営業時間TBL DAO
	 */
	public ChangeDateTimeDao changeDateTimeDao;

	/**
	 * クーポン・利用時間帯別　利用回数取得
	 */
	public List<CouponListValueDto> selectTimeCount(final Integer companyCd, final Timestamp staTime, final Timestamp endTime, final Integer schTenpoGroupNo){

		return this.couponListValueDao.selectTimeCount(companyCd,staTime,endTime,schTenpoGroupNo);

	}

	/**
	 * 時間帯一覧取得
	 */
	public List<Integer> selectTimeList(final Integer companyCd, final Integer tenpoGroupNo){

		List<Integer> timeList = new ArrayList<Integer>();

		//営業開始時間帯を取得
		Time time = this.changeDateTimeDao.selFastOpenTimeByCompanyCdTenpoGroupNo(companyCd,tenpoGroupNo);
		Integer fastOpenTime;
		if(time == null){
			fastOpenTime = 0;
		}else{
			fastOpenTime = Integer.parseInt(GrDate.timeToStr(time, "hh"));
		}

		//営業開始時間帯が先頭に設定される
		for(Integer i = 0 ; i < 24 ; i++){
			if(i + fastOpenTime < 24){
				timeList.add(i + fastOpenTime);
			}else{
				timeList.add(i + fastOpenTime - 24);
			}
		}

		return timeList;

	}

	/**
	 * 横方向テーブル作成
	 */
	public List<WidthTableDto> selectCouponUseWtDto(final Integer companyCd, final List<CouponListDto> clItems, final List<Integer> timeList, final List<CouponListValueDto> clvList){

		//横方向テーブル
		List<WidthTableDto> wtList = new ArrayList<WidthTableDto>();

		//時間帯変換用フォーマット
		DecimalFormat df = new DecimalFormat("00");

		//クーポン別件数（縦・列）
		int couponCntAll[] = new int[clItems.size()];

		//縦のループ（消費者種別）
		for(Integer time : (List<Integer>) timeList){

			//1行分のデータ
			WidthTableDto wtDto = new WidthTableDto();

			//1行分の内容リスト
			List<String> wtDataItems = new ArrayList<String>();

			//時間帯別件数（横・行）
			int timeKbnCnt = 0;

			//横のループ（クーポン別）
			for(int i = 0 ; i < clItems.size(); i++ ){

				//一項目の件数
				int cnt = 0;

				//該当する消費者種別・クーポンの使用回数を内容の値に加算する
				for(CouponListValueDto clvDto : (List<CouponListValueDto>) clvList){

					if(this.couponAnalyzeLogic.compareInteger(clvDto.getPctCouponMastNo(),clItems.get(i).getPctCouponMastNo()) &&
							this.couponAnalyzeLogic.compareString(clvDto.getPctCouponKbn(),clItems.get(i).getPctCouponKbn()) &&
							clvDto.isPctLimitFlg() == clItems.get(i).isPctLimitFlg() &&
							this.couponAnalyzeLogic.compareTimestamp(clvDto.getPctLimitDate(),clItems.get(i).getPctLimitDate()) &&
							this.couponAnalyzeLogic.compareString(clvDto.getPctTitle(),clItems.get(i).getPctTitle()) &&
							this.couponAnalyzeLogic.compareString(clvDto.getPctWariSyu(),clItems.get(i).getPctWariSyu()) &&
							this.couponAnalyzeLogic.compareString(clvDto.getGdsGoodsName(),clItems.get(i).getGdsGoodsName()) &&
							this.couponAnalyzeLogic.compareString(clvDto.getPctDiscountKbn(),clItems.get(i).getPctDiscountKbn()) &&
							this.couponAnalyzeLogic.compareInteger(clvDto.getPctDiscountPrice(),clItems.get(i).getPctDiscountPrice()) &&
							this.couponAnalyzeLogic.compareInteger(clvDto.getPctDiscountPercent(),clItems.get(i).getPctDiscountPercent()) &&
							this.couponAnalyzeLogic.compareString(clvDto.getPctNote(), clItems.get(i).getPctNote()) &&
							this.couponAnalyzeLogic.compareString(clvDto.getClvKbn(),df.format(time)))
					{
						cnt += clvDto.getClvValue1();
					}
				}


				//時間帯別件数加算（1行分の値）
				timeKbnCnt += cnt;

				//クーポン別件数加算（i列の値）
				couponCntAll[i] += cnt;

				//内容の値を設定
				if(cnt == 0){
					wtDataItems.add("<div align='center'>-</div>");
				}else{
					//グラフ画面へクーポン情報（タイトルや割引内容等）を送る時、キーとなる情報がなく全ての情報をURLに張り付けることもできないため、
					//クーポン情報（タイトルや割引内容等）を元に発行クーポン券をサーチし、出てきた最初の一件の発行クーポン券の主キーをグラフ画面へ送る
					//→グラフ画面で発行クーポン券を主キーでサーチし、クーポン情報（タイトルや割引内容等）を取り出す
					PCouponTicketDto pctDto = this.couponAnalyzeLogic.selectPCouponTicket(companyCd,clItems.get(i));
					String couponNo = pctDto.getCompanyCd() + "-" + pctDto.getOfficeCd().toString() + "-" + pctDto.getTermId() + "-" + pctDto.getPctPrintCouponNo();
					wtDataItems.add("<a id=\"goHmma02215Graph2\" href=\"#\" onclick=\"callHmma02215Graph2('" + couponNo + "','" + df.format(time) + "','" + clItems.get(i).getPctTitleDisp() + "')\" >" + Integer.toString(cnt) + "</a>");
				}

			}


			//最後の列に合計値を設定
			if(timeKbnCnt == 0){
//				wtDataItems.add("<p class='goukeiText'>-</p>");
				wtDataItems.add("-");
			}else{
				String couponNo = companyCd + "-SUM-SUM-SUM";
//				wtDataItems.add("<p class='goukeiText'><a id=\"goHmma02215Graph2\" href=\"#\" onclick=\"callHmma02215Graph2('" + couponNo + "','" + df.format(time) + "','時間帯合計')\" >" + Integer.toString(timeKbnCnt) + "</a></p>");
				wtDataItems.add("<a id=\"goHmma02215Graph2\" href=\"#\" onclick=\"callHmma02215Graph2('" + couponNo + "','" + df.format(time) + "','時間帯合計')\" >" + Integer.toString(timeKbnCnt) + "</a>");
			}

			//1行分のデータを設定
			wtDto.setWtTitle(Integer.toString(time) + "時台");//タイトル名
			wtDto.setWtDataItems(wtDataItems);//各内容を設定
			wtList.add(wtDto);//リストに追加
		}


		//最下行の列ごとの合計値の行を作成
		//1行分のデータ
		WidthTableDto wtDto = new WidthTableDto();

		//1行分の内容リスト
		List<String> wtDataItems = new ArrayList<String>();

		//全合計値
		int allCnt = 0;

		//クーポン別合計値を各内容に設定
		for(int i = 0 ; i < clItems.size() ; i++ ){
			allCnt += couponCntAll[i];
			if(couponCntAll[i] == 0){
//				wtDataItems.add("<p class='goukeiText'>-</p>");
				wtDataItems.add("-");
			}else{
				PCouponTicketDto pctDto = this.couponAnalyzeLogic.selectPCouponTicket(companyCd,clItems.get(i));
				String couponNo = pctDto.getCompanyCd() + "-" + pctDto.getOfficeCd().toString() + "-" + pctDto.getTermId() + "-" + pctDto.getPctPrintCouponNo();
//				wtDataItems.add("<p class='goukeiText'><a id=\"goHmma02215Graph2\" href=\"#\" onclick=\"callHmma02215Graph2('" + couponNo + "','99','" + clItems.get(i).getPctTitleDisp() + "')\" >" + Integer.toString(couponCntAll[i]) + "</a></p>");
				wtDataItems.add("<a id=\"goHmma02215Graph2\" href=\"#\" onclick=\"callHmma02215Graph2('" + couponNo + "','99','" + clItems.get(i).getPctTitleDisp() + "')\" >" + Integer.toString(couponCntAll[i]) + "</a>");
			}
		}

		//1行分のデータを設定
		if(allCnt == 0){
			wtDataItems.add("<div align='center'>-</div>");
		}else{
			String couponNo = companyCd + "-SUM-SUM-SUM";
			wtDataItems.add("<a id=\"goHmma02215Graph2\" href=\"#\" onclick=\"callHmma02215Graph2('" + couponNo + "','99','合計')\" >" + Integer.toString(allCnt) + "</a>");
		}

		wtDto.setWtTitle("合計");//タイトル設定
		wtDto.setWtDataItems(wtDataItems);//各内容を設定
		wtList.add(wtDto);//リストに追加

		return wtList;

	}

}