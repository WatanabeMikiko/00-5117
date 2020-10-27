/**
 *
 */

package jp.co.groony.hm.web.hmma.hmma090;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.SalesDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HolidayDto;
import jp.co.groony.hm.dto.TenpoGroupMappingDto;
import jp.co.groony.util.GrDate;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;
import org.seasar.teeda.extension.annotation.convert.TimestampConverter;


/**
 * 営業設定(一括)　ロジック
 * @author shimajiri
 *
 */
public class Hmma09029Logic extends Hmma090Logic {

	/*----------------------------------------------*/
	/* 画面表示項目									*/
	/*----------------------------------------------*/
	@TimestampConverter(pattern="yyyy/MM/dd")
	public	Timestamp day;

	/**
	 * 売上テーブルDao
	 */
	public SalesDao salesDao;

	/**
	 * 休日をselect
	 * @param companyCd
	 * @return
	 */
	public List<HolidayDto> selectAllHol(Integer companyCd ,Integer amountOffice,Integer tenpoGroupNo){
		List<HolidayDto> res = new ArrayList<HolidayDto>();
		res = this.holidayDao.selectComAllHolidayList(companyCd,  tenpoGroupNo);
		
		return res;
	}

	/**
	 * 休日
	 * @param page
	 */
	public void updateToHoliday(final Hmma09029Page page){

		//所属店舗グループから店舗リスト作成
		Integer tenpoGroupNo = page.getHansokuUserDto().getTenpoGroupNo();
		List<TenpoGroupMappingDto> tenpoList= this.tenpoGroupMappingDao.selectByTenpoGroupNo(tenpoGroupNo);
		//店舗ごとに休日設定
		for(int i=0;i<tenpoList.size();i++){
			Integer officeCd = tenpoList.get(i).getOfficeCd();

			/*----------------*/
			/*-休日の削除    -*/
			/*----------------*/
			if(page.delHolidayList != null){
				try{
					for(HolidayDto dto : page.delHolidayList){
						// 休日が登録されていないかチェック
						dto = this.holidayDao.selectById(page.getHansokuUserDto().getCompanyCd(), officeCd, dto.getHolHoliday());
						dto.setCancelFlg(true);
						this.holidayDao.update(dto);	//定休日・店休日どちらも削除する。
					}
				}catch(NotSingleRowUpdatedRuntimeException e){
					throw new SRuntimeException("Wapp0001");
				}
			}

			/*--------------*/
			/*-休日の更新  -*/
			/*--------------*/
			if(page.holHolidayItems != null){
				for(HolidayDto hldDto:page.holHolidayItems){
					
					boolean insertFlg = true;
					// 休日が登録されていないかチェック
					if(page.holidayList != null){
						
						for(HolidayDto holidayDto : page.holidayList){
							if( !officeCd.equals(holidayDto.getOfficeCd()) ){
								continue;
							}

							if(hldDto.getHolHoliday().equals(holidayDto.getHolHoliday()) ){

								insertFlg = false;
								// update
								if(holidayDto.isCancelFlg()){
									// キャンセルフラグをtrue
									holidayDto.setAutoRegFlg(false);
									holidayDto.setCancelFlg(false);
									try{
										// 休日復活
										this.holidayDao.update(holidayDto);
										break;
									}catch(NotSingleRowUpdatedRuntimeException e){
										// 排他エラー
										throw new SRuntimeException("Wapp0001");
									}
								}
							}
						}
					}
					// 登録処理
					if(insertFlg){
						hldDto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
						hldDto.setOfficeCd(officeCd);
						hldDto.setSysInfo(
								page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp(), page.getHansokuUserDto().getHaUserId(), GrDate.getSysTimestamp());
						// 定休日フラグセット
						hldDto.setAutoRegFlg(false);
						//休日登録
						try{
							this.holidayDao.insert(hldDto);
						}catch(NotSingleRowUpdatedRuntimeException e){
							// 排他エラー
							throw new SRuntimeException("Wapp0001");
						}
						
						continue;
					}
				}
			}
		}
	}

	/**
	 * 年リストをフォーム用リストで作成
	 * @author matuda
	 * @param companyCd ：会社コード(必須）
	 * @return フォーム用リスト
	 */
	public List<FormListDto> getYearFormList(final Integer companyCd,Integer tenpoGroupNo) {

		if( null == companyCd ){
			return null;
		}

		
		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		//初回売上データ取得
//		HolidayDto holDto = this.holidayDao.selByFast(companyCd,null);
		
		
		
		List<TenpoGroupMappingDto> list = new ArrayList<TenpoGroupMappingDto>();
		list = this.tenpoGroupMappingDao.selectByTenpoGroupNo(tenpoGroupNo);
		List<Integer> teList = new ArrayList<Integer>();
		for(TenpoGroupMappingDto dto : list){
			teList.add(dto.getOfficeCd());
		}
		Integer[] officeList = (Integer[])teList.toArray(new Integer[]{});
		
		
		HolidayDto holDto = this.holidayDao.selByAllFast(companyCd,officeList,officeList.length);
		//初回売上データの1日を取得
		int fastYear;
		if( null == holDto ){
			//売上ない場合現在のデータ
			fastYear = Integer.parseInt(GrDate.getSysDateTimeStr("yyyy"));
		}else{
			fastYear = Integer.parseInt(GrDate.timestampToStr( holDto.getHolHoliday(), "yyyy"));
		}

//		HolidayDto holDto2 = this.holidayDao.selByEnd(companyCd ,null);
		
		
		HolidayDto holDto2 = this.holidayDao.selByAllEnd(companyCd,officeList,officeList.length);
		//現月の1日を取得
		int thisYear =0;
		try{
			thisYear= Integer.parseInt(GrDate.timestampToStr( holDto2.getHolHoliday(), "yyyy"));
		}catch(Exception e){
			thisYear = Integer.parseInt(GrDate.timestampToStr( GrDate.getSysTimestamp(), "yyyy"));
		}


		for( int year = fastYear ; year <= thisYear ; year ++ ){
			//初回～現年までの年リスト取得
			final FormListDto fldto = new FormListDto(Integer.toString(year), Integer.toString(year));
			formList.add(fldto);

		}

		return formList;
	}

	/**
	 * 指定日の売上があるかチェックする
	 * true :売上が有る
	 * false:売上が無い
	 * @param companyCd
	 * @param officeCd
	 * @param openDate
	 * @return
	 */
	public boolean isSalesOpenDateCheck(Integer companyCd,Timestamp openDate)throws ParseException{
		Integer salCnt = this.salesDao.selectHolidaySales(companyCd,GrDate.timestampToDate(openDate),null,isDbVerUnder9());
		return !salCnt.equals(0);

	}

	/**
	 * リスト内に選択年が存在するかチェック
	 * @return
	 */
	public boolean isInFormYear(String year ,List<FormListDto> list){
		boolean res = true;
		for(FormListDto dto:list){
			// ある
			if(dto.getValue().equals(year) == true){
				res = false;
				break;
			}
		}
		return res;
	}
	/**
	 * 
	 * @param delList
	 * @param holiday
	 * @return
	 */
	public List<HolidayDto> deleteList(List<HolidayDto> delList ,Timestamp holiday){
		if(delList == null){
			return null;
		}
		if(holiday == null){
			return null;
		}
		List<HolidayDto> list = new ArrayList<HolidayDto>();
		for(HolidayDto dto :delList){
			if(!dto.getHolHoliday().equals(holiday)){
				
				list.add(dto);
			}
		}
		
		return list;
	}
}
