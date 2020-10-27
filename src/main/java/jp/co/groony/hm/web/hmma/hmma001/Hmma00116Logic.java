/*
 * FILE      : $Header: /var/cvs/hansoku/hm/src/main/java/jp/co/groony/hm/web/hmma/hmma001/Hmma00116Logic.java,v 1.5 2010/08/10 02:22:46 shimajiri Exp $
 * VERSION   : $Revision: 1.5 $
 * DATE      : $Date: 2010/08/10 02:22:46 $
 * HISTORY   :
 * COPYRIGHT : Copyright 2009 Groony Co.,Ltd. All Rights Reserved.
 */
package jp.co.groony.hm.web.hmma.hmma001;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.dto.TenpoGroupMappingDto;
import jp.co.groony.util.GrDate;
import jp.co.groony.util.GrStr;

/**
 * 店舗グループ編集
 * @author kakuta
 *
 */
public class Hmma00116Logic extends Hmma001Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 店舗
	 * @author shimajiri;2010/08/06
	 */
	public OfficeDao officeDao;

	/**
	 * 商品明細DAO
	 */
	public GoodsDetailsDao goodsDetailsDao;

/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/

	/**
	 * 店舗グループ登録
	 *
	 * @param	Hmma00115Page
	 *
	 * @author kakuta
	 */
	public void update(final Hmma00116Page page,final HansokuUserDto haUserDto) {

//		List<TenpoGroupMappingDto> dto = new ArrayList<TenpoGroupMappingDto>();
//		String[] delOfCd = page.delOfficeCdList.split(",");
//
//		for(String ofCd :delOfCd){
//
//			if(GrStr.isBlank(ofCd)){
//				continue;
//			}
//			Integer officeCd = Integer.parseInt(ofCd);
//			dto = this.tenpoGroupMappingDao.selectByTeGNoOfCd(page.getHansokuUserDto().getCompanyCd(), page.tenpoGroupNo,officeCd);
//			if(dto != null && dto.size() != 0){
//				Object[] object = {dto.get(0).getOfName()};
//				throw new SRuntimeException("Eapp1014",object);
//			}
//		}


		page.tenpoGroupDto.setTenpoGroupName(page.tenpoGroupName);	//店舗グループ名
		page.tenpoGroupDto.setNote(page.note);						//説明
		page.tenpoGroupDto.setUpdUser(haUserDto.getHaUserId());		//更新ユーザ

		this.tenpoGroupDao.update(page.tenpoGroupDto);

		Integer tenpoGroupNo = page.tenpoGroupDto.getTenpoGroupNo();


		//店舗グループマッピング処理

		//現リスト作成
		List<TenpoGroupMappingDto> oldTgmList = this.tenpoGroupMappingDao.selectByTenpoGroupNo(tenpoGroupNo);
		List<Integer> oldOfficeCdList = new ArrayList<Integer>();
		for(TenpoGroupMappingDto oldTgmDto:oldTgmList)oldOfficeCdList.add(oldTgmDto.getOfficeCd());

		//新リスト作成
		String[] newOfficeStrList = (!GrStr.isBlank(page.regOfficeCdList) ? page.regOfficeCdList : "").split(",");
		List<Integer> newOfficeCdList = new ArrayList<Integer>();
		for (String newOfficeCd : newOfficeStrList)if(!GrStr.isBlank(newOfficeCd))newOfficeCdList.add(Integer.valueOf(newOfficeCd));


		//現リストと新リストから追加オフィスリストを取得
		List<OfficeDto> insOfficeList = this.officeDao.selectOfficeDiff(page.getHansokuUserDto().getCompanyCd(),newOfficeCdList,oldOfficeCdList);
		//追加オフィスリストから編集中の店舗グループマッピングへ追加を行う
		for(OfficeDto insOfficdDto : insOfficeList){
			TenpoGroupMappingDto insTgmDto = new TenpoGroupMappingDto();

			insTgmDto.setTenpoGroupNo(tenpoGroupNo);					//店舗グループNO
			insTgmDto.setOfficeCd(Integer.valueOf(insOfficdDto.getOfficeCd()));			//オフィスコード
			insTgmDto.setCompanyCd(haUserDto.getCompanyCd());			//会社コード
			insTgmDto.setRegUser(haUserDto.getHaUserId());				//登録ユーザ
			insTgmDto.setRegDate(GrDate.getSysTimestamp());				//登録日付
			insTgmDto.setUpdUser(haUserDto.getHaUserId());				//更新ユーザ
			insTgmDto.setTimestamp(GrDate.getSysTimestamp());			//更新日付

			this.tenpoGroupMappingDao.insert(insTgmDto);

			//一括設定されている商品を登録
			if( this.addGoodsDetails(insOfficdDto.getOfficeCd(), tenpoGroupNo, page.getHansokuUserDto()) > 0 ) {
				page.addTenpoFlag = true;
			}
		}


		//現リストと新リストから削除リストを作成
		List<OfficeDto> delOfficeList = this.officeDao.selectOfficeDiff(page.getHansokuUserDto().getCompanyCd(),oldOfficeCdList,newOfficeCdList);
		List<Integer> delOfficeCdList = new ArrayList<Integer>();
		for(OfficeDto delOfficdDto : delOfficeList)delOfficeCdList.add(delOfficdDto.getOfficeCd());

		//削除リストの店舗の商品明細を編集中の店舗グループから削除する（子の店舗グループからも削除する）
		this.deleteGoodsDetails(tenpoGroupNo, delOfficeCdList, haUserDto);

		//削除リストの内容を編集中の店舗グループマッピングから削除する（子の店舗グループに所属する店舗が無くなる場合は店舗グループも削除される）
		List<TenpoGroupDto> deletedList = page.tenpoGroupLogic.tenpoExclusion(tenpoGroupNo,delOfficeCdList);

		//削除済み店舗グループをメッセージに設定
		String deletedTenpoGroup = "";
		for(int index = deletedList.size() - 1 ; index >= 0 ; index--){
			if(!(index == deletedList.size() - 1))deletedTenpoGroup += ",";
			deletedTenpoGroup += "［" + deletedList.get(index).getTenpoGroupName() + "］";
		}
		page.deletedTenpoGroup = deletedTenpoGroup;

	}
	
	/**
	 * 削除対象オフィスコードリストの店舗に対して店舗グループに所属する商品の明細を削除する。
	 * （再帰的子店舗グループからも削除する。）
	 * @param tenpoGroupNo		店舗グループNO
	 * @param delOfficeCdList	削除対象オフィスコードリスト
	 * @param haUserDto			販促ユーザDTO
	 */
	private void deleteGoodsDetails(Integer tenpoGroupNo, List<Integer> delOfficeCdList, HansokuUserDto haUserDto) {
		List<TenpoGroupDto> tenpoGroupList =  this.tenpoGroupDao.selectGroupOnCompanyCd(haUserDto.getCompanyCd(), tenpoGroupNo, null, null);
		if (tenpoGroupList != null && tenpoGroupList.size() > 0) {
			for (TenpoGroupDto tenpoGroupDto : tenpoGroupList) {
				this.deleteGoodsDetails(tenpoGroupDto.getTenpoGroupNo(), delOfficeCdList, haUserDto);
			}
		}
		for (Integer officeCd : delOfficeCdList) {
			List<GoodsDetailsDto> goodsDetailsList = goodsDetailsDao.selectListByTenpoGroupNo(haUserDto.getCompanyCd(), officeCd, tenpoGroupNo);
			goodsDetailsDao.deleteList(goodsDetailsList);
		}
		return;
	}

	/**
	 * 店舗情報（DTO形式）取得
	 * @author kakuta
	 * @param officeCd
	 * @return
	 */
	public OfficeDto getOffice(Integer officeCd){
		OfficeDto dto = new OfficeDto();
		dto = this.officeDao.selectById(officeCd);
		return dto;
	}

	/**
	 * 一括設定されている商品を登録する
	 * @param officeCd			オフィスコード
	 * @param tenpoGroupNo		店舗グループNO
	 * @param hansokuUserDto	販売促進ユーザDTO
	 * @return
	 * @author kakuta
	 */
	private int addGoodsDetails(Integer officeCd, Integer tenpoGroupNo, HansokuUserDto hansokuUserDto) {

		List<GoodsDetailsDto> gdList =
			this.goodsDetailsDao.selectAddGoodsDetails(hansokuUserDto.getCompanyCd(), officeCd, hansokuUserDto.getHaUserId());

		if (gdList != null && gdList.size() > 0) {
			return this.goodsDetailsDao.insertList(gdList);
		}

		return 0;

	}
}
