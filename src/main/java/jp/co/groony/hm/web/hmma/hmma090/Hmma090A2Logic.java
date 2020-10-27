package jp.co.groony.hm.web.hmma.hmma090;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dto.PublicGoodsCdNumberingPartsDetailsDto;
import jp.co.groony.hm.dto.PublicGoodsCdNumberingPartsDto;
import jp.co.groony.hm.dto.PublicGoodsCdNumberingSettingDto;
import jp.co.groony.hm.logic.PublicGoodsCdLogic;
import jp.co.groony.util.GrStr;

/**
 * 商品コード設定 ロジック
 * @author shirokawa
 */
public class Hmma090A2Logic extends Hmma090Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	
	/**
	 * 公開商品コード発番ロジック
	 */
	public PublicGoodsCdLogic publicGoodsCdLogic;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	
	/**
	 * 公開商品コード部品を取得して画面に設定する
	 */
	public void setPublicGoodsCdNumberingParts(Hmma090A2Page page){
		
		//仮部品コード初期化
		page.tempPartsCd = 0;
		//連番初期化
		page.pgnpNumber = null;
		page.pgnpdNumberItems = new ArrayList<PublicGoodsCdNumberingPartsDetailsDto>();
		//商品グループ固定値初期化
		page.pgnpGoodsGroupFixedValue = null;
		page.pgnpdGoodsGroupFixedValueItems = new ArrayList<PublicGoodsCdNumberingPartsDetailsDto>();
		//一括固定値初期化
		page.pgnpCompanyFixedValueItems = new ArrayList<PublicGoodsCdNumberingPartsDto>();
		//一括固定値（削除）初期化
		page.pgnpCompanyFixedValueDeleteItems = new ArrayList<PublicGoodsCdNumberingPartsDto>();
		
		//公開商品コード発番部品取得
		List<PublicGoodsCdNumberingPartsDto> pgnpList = this.publicGoodsCdLogic.getPublicGoodsCdNumberingPartsList(page.getHansokuUserDto().getCompanyCd(), page.getHansokuUserDto().getHaUserId());
		
		//取得した公開商品コード発番部品をページに設定する
		for(PublicGoodsCdNumberingPartsDto pgnpDto : pgnpList){
			if(PublicGoodsCdLogic.PARTS_KBN_COMPANY_FIXED_VALUE.equals(pgnpDto.getPgnpPartsKbn())){
				//一括固定値
				page.pgnpCompanyFixedValueItems.add(pgnpDto);
			}else if(PublicGoodsCdLogic.PARTS_KBN_COMPANY_NUMBER.equals(pgnpDto.getPgnpPartsKbn()) || PublicGoodsCdLogic.PARTS_KBN_GOODS_GROUP_NUMBER.equals(pgnpDto.getPgnpPartsKbn())){
				//一括連番、商品グループ連番
				page.pgnpNumber = pgnpDto;
				page.pgnpdNumberItems = pgnpDto.getPgnpDetailsList();
			}else if(PublicGoodsCdLogic.PARTS_KBN_GOODS_GROUP_FIXED_VALUE.equals(pgnpDto.getPgnpPartsKbn())){
				//商品グループ固定値
				page.pgnpGoodsGroupFixedValue = pgnpDto;
				page.pgnpdGoodsGroupFixedValueItems = pgnpDto.getPgnpDetailsList();
			}
		}
		
		//プレビュー用商品グループを取得する（商品グループ固定値が最大文字数の商品グループ）
		String previewGoodsGroup = this.getMaxGoodsGroupFixedValue(page.pgnpdGoodsGroupFixedValueItems);
		//表示名とプレビュー用値を設定する
		pgnpList = this.setPgnpPartsDispAndPreview(pgnpList, previewGoodsGroup);
		
		//とりあえず全て未使用に入れる
		page.pgnpUnusedItems = pgnpList;
		
		//使用リスト初期化
		page.pgnpUsedItems = new ArrayList<PublicGoodsCdNumberingPartsDto>();
		
		//公開商品コード発番設定取得
		List<PublicGoodsCdNumberingSettingDto> settingList = this.publicGoodsCdLogic.getPublicGoodsCdNumberingSettingList(page.getHansokuUserDto().getCompanyCd());
		
		//設定されている部品を未使用から使用に入れ替える
		for(PublicGoodsCdNumberingSettingDto settingDto : settingList){
			//未使用リストから探し出して使用リストに入れ替える
			for(PublicGoodsCdNumberingPartsDto pgnpDto : page.pgnpUnusedItems){
				if(settingDto.getPgnsPartsCd().equals(pgnpDto.getPgnpPartsCd())){
					page.pgnpUnusedItems.remove(pgnpDto);
					page.pgnpUsedItems.add(pgnpDto);
					break;
				}
			}
		}
		
	}
	
	/**
	 * 未使用リストと使用リストを再作成する
	 * @param page
	 */
	public void setUnusedAndUsedItems(Hmma090A2Page page){
		
		//画面の部品を集める
		List<PublicGoodsCdNumberingPartsDto> pgnpList = new ArrayList<PublicGoodsCdNumberingPartsDto>();
		//連番
		pgnpList.add(page.pgnpNumber);
		//商品グループ固定値
		pgnpList.add(page.pgnpGoodsGroupFixedValue);
		//一括固定値
		pgnpList.addAll(page.pgnpCompanyFixedValueItems);
		
		//プレビュー用オフィスコードを取得する（商品グループ固定値が最大文字数の商品グループ）
		String previewGoodsGroup = this.getMaxGoodsGroupFixedValue(page.pgnpdGoodsGroupFixedValueItems);
		//表示名とプレビュー用値を設定する
		pgnpList = this.setPgnpPartsDispAndPreview(pgnpList, previewGoodsGroup);
		
		//未使用リスト初期化
		page.pgnpUnusedItems = new ArrayList<PublicGoodsCdNumberingPartsDto>();
		//未使用部品の部品コードの画面からの並び順を使用して未使用リストを再作成する
		if(!GrStr.isBlank(page.unusedPartsCdOrder)){
			//,で分割する
			String[] unusedPartsCdOrderSplit = page.unusedPartsCdOrder.split(",");
			//分割した部品コード毎に処理を行う
			for(String unusedPartsCdStr : unusedPartsCdOrderSplit){
				//部品コードをIntegerにする
				Integer unusedPartsCd = Integer.parseInt(unusedPartsCdStr);
				//部品リストから探し出して未使用リストに入れる
				for(PublicGoodsCdNumberingPartsDto pgnpDto : pgnpList){
					if(unusedPartsCd.equals(pgnpDto.getPgnpPartsCd())){
						page.pgnpUnusedItems.add(pgnpDto);
						break;
					}
				}
			}
		}
		
		//使用リスト初期化
		page.pgnpUsedItems = new ArrayList<PublicGoodsCdNumberingPartsDto>();
		//使用部品の部品コードの画面からの並び順を使用して使用リストを再作成する
		if(!GrStr.isBlank(page.usedPartsCdOrder)){
			//,で分割する
			String[] usedPartsCdOrderSplit = page.usedPartsCdOrder.split(",");
			//分割した部品コード毎に処理を行う
			for(String usedPartsCdStr : usedPartsCdOrderSplit){
				//部品コードをIntegerにする
				Integer usedPartsCd = Integer.parseInt(usedPartsCdStr);
				//部品リストから探し出して使用リストに入れる
				for(PublicGoodsCdNumberingPartsDto pgnpDto : pgnpList){
					if(usedPartsCd.equals(pgnpDto.getPgnpPartsCd())){
						page.pgnpUsedItems.add(pgnpDto);
						break;
					}
				}
			}
		}
		
	}
	
	/**
	 * 一括固定値の部品追加
	 * @param page
	 */
	public void addPgnpCompanyFixedValue(Hmma090A2Page page){
		
		page.tempPartsCd--;
		PublicGoodsCdNumberingPartsDto pgnpCompanyFixedValueDto = this.publicGoodsCdLogic.tempCreatePgnpCompanyFixedValue(page.getHansokuUserDto().getCompanyCd(), page.tempPartsCd, page.insCompanyFixedValue);
		
		//表示名を設定する
		pgnpCompanyFixedValueDto.setPgnpPartsDisp(pgnpCompanyFixedValueDto.getPgnpFixedValue());
		
		//プレビュー用の値を設定する
		pgnpCompanyFixedValueDto.setPgnpPartsPreview(pgnpCompanyFixedValueDto.getPgnpFixedValue());
		
		//ページの一括固定値のリストに追加する
		page.pgnpCompanyFixedValueItems.add(pgnpCompanyFixedValueDto);
		
		//ページの未使用部品のリストに追加する
		page.pgnpUnusedItems.add(pgnpCompanyFixedValueDto);
		
	}
	
	/**
	 * 一括固定値の部品消す
	 * @param page
	 */
	public void removePgnpCompanyFixedValue(Hmma090A2Page page){
		
		//削除するDTOを取り出す
		PublicGoodsCdNumberingPartsDto pgnpCompanyFixedValueDto = page.pgnpCompanyFixedValueItems.get(page.pgnpCompanyFixedValueIndex);
		
		//ページの一括固定値（削除）のリストに追加する
		page.pgnpCompanyFixedValueDeleteItems.add(pgnpCompanyFixedValueDto);
		
		//ページの一括固定値のリストから消す
		page.pgnpCompanyFixedValueItems.remove(pgnpCompanyFixedValueDto);
		
		//ページの未使用部品のリストから消す
		page.pgnpUnusedItems.remove(pgnpCompanyFixedValueDto);
		
		//ページの使用部品のリストから消す
		page.pgnpUsedItems.remove(pgnpCompanyFixedValueDto);
		
	}
	
	/**
	 * 画面のデータをDBに設定する
	 * @param page
	 */
	public void update(Hmma090A2Page page){
		
		/*
		 * 一括固定値のインサートとデリートを行う
		 */
		
		//ページの一括固定値（削除）のリストの内容を削除する
		for(PublicGoodsCdNumberingPartsDto pgnpDto : page.pgnpCompanyFixedValueDeleteItems){
			//部品コードがマイナスのデータは対象外（DBにインサートされてない）
			if(pgnpDto.getPgnpPartsCd() < 0){
				break;
			}
			this.publicGoodsCdLogic.publicGoodsCdNumberingPartsDao.delete(pgnpDto);
		}
		page.pgnpCompanyFixedValueDeleteItems.clear();
		
		//ページの一括固定値のリスト
		for(PublicGoodsCdNumberingPartsDto pgnpDto : page.pgnpCompanyFixedValueItems){
			//部品コードがマイナスのデータがインサート対象
			if(pgnpDto.getPgnpPartsCd() < 0){
				//一括固定値部品を作成しインサートする
				PublicGoodsCdNumberingPartsDto newPgnpDto = this.publicGoodsCdLogic.createPgnpCompanyFixedValue(page.getHansokuUserDto().getCompanyCd(), page.getHansokuUserDto().getHaUserId(), pgnpDto.getPgnpFixedValue());
				
				//未使用リストから探して差し替える
				for(PublicGoodsCdNumberingPartsDto unusedDto : page.pgnpUnusedItems){
					if(pgnpDto.getPgnpPartsCd().equals(unusedDto.getPgnpPartsCd())){
						page.pgnpUnusedItems.set(page.pgnpUnusedItems.indexOf(unusedDto), newPgnpDto);
					}
				}
				//使用リストから探して差し替える
				for(PublicGoodsCdNumberingPartsDto usedDto : page.pgnpUsedItems){
					if(pgnpDto.getPgnpPartsCd().equals(usedDto.getPgnpPartsCd())){
						page.pgnpUsedItems.set(page.pgnpUsedItems.indexOf(usedDto), newPgnpDto);
					}
				}
				//一括固定値のリストも差し替える
				page.pgnpCompanyFixedValueItems.set(page.pgnpCompanyFixedValueItems.indexOf(pgnpDto), newPgnpDto);
			}
		}
		
		
		/*
		 * 連番のアップデートを行う
		 */
		
		//連番のアップデートを行う
		this.publicGoodsCdLogic.updatePgnpNumber(page.pgnpNumber, page.getHansokuUserDto().getHaUserId());
		
		
		/*
		 * 商品グループ固定値のアップデートを行う
		 */
		
		//商品グループ固定値のアップデートを行う
		this.publicGoodsCdLogic.updatePgnpGoodsGroupFixedValue(page.pgnpGoodsGroupFixedValue, page.getHansokuUserDto().getHaUserId());
		
		
		/*
		 * 使用部品リストを元に公開商品コード発番設定を再作成する
		 */
		
		//使用部品リストを元に公開商品コード発番設定を再作成する
		this.publicGoodsCdLogic.insertPublicGoodsCdNumberingSettingList(page.getHansokuUserDto().getCompanyCd(), page.pgnpUsedItems, page.getHansokuUserDto().getHaUserId());
		
	}
	
	/**
	 * 商品グループ固定値明細リストから固定値が最大文字数の商品グループを取得する
	 * @param pgnpdGoodsGroupFixedValueList
	 * @return
	 */
	private String getMaxGoodsGroupFixedValue(List<PublicGoodsCdNumberingPartsDetailsDto> pgnpdGoodsGroupFixedValueList){
		
		String goodsGroup = null;
		String maxFixedValue = null;
		
		for(PublicGoodsCdNumberingPartsDetailsDto pgnpdDto : pgnpdGoodsGroupFixedValueList){
			
			String fixedValue = pgnpdDto.getPgnpdFixedValue();
			if(GrStr.isBlank(fixedValue))fixedValue = "";
			
			if(maxFixedValue == null || maxFixedValue.length() < fixedValue.length()){
				goodsGroup = pgnpdDto.getGoodsGroup();
				maxFixedValue = fixedValue;
			}
			
		}
		
		return goodsGroup;
	}
	
	/**
	 * 公開商品コード部品の表示名とプレビュー用値を設定する
	 * @param pgnpList
	 * @param goodsGroup
	 * @return
	 */
	private List<PublicGoodsCdNumberingPartsDto> setPgnpPartsDispAndPreview(List<PublicGoodsCdNumberingPartsDto> pgnpList, String goodsGroup){
		
		//リスト全部に対して行う
		for(PublicGoodsCdNumberingPartsDto pgnpDto : pgnpList){
			if(PublicGoodsCdLogic.PARTS_KBN_COMPANY_FIXED_VALUE.equals(pgnpDto.getPgnpPartsKbn())){
				//一括固定値
				//表示名を設定する
				pgnpDto.setPgnpPartsDisp(pgnpDto.getPgnpFixedValue());
				//プレビュー用の値を設定する
				pgnpDto.setPgnpPartsPreview(pgnpDto.getPgnpFixedValue());
				//桁数を設定する
				pgnpDto.setPgnpDigit(pgnpDto.getPgnpFixedValue() == null ? 0 : pgnpDto.getPgnpFixedValue().length());
			}else if(PublicGoodsCdLogic.PARTS_KBN_COMPANY_NUMBER.equals(pgnpDto.getPgnpPartsKbn()) || PublicGoodsCdLogic.PARTS_KBN_GOODS_GROUP_NUMBER.equals(pgnpDto.getPgnpPartsKbn())){
				//一括連番 商品グループ連番
				//表示名を設定する
				pgnpDto.setPgnpPartsDisp("連番");
				//プレビューに使用するために現在値を取得する
				Integer sequenceValue = 0;
				//一括と商品グループで処理を分ける
				if(PublicGoodsCdLogic.PARTS_KBN_COMPANY_NUMBER.equals(pgnpDto.getPgnpPartsKbn())){
					sequenceValue = pgnpDto.getPgnpSequenceValue();
				}else{
					for(PublicGoodsCdNumberingPartsDetailsDto pgnpdDto : pgnpDto.getPgnpDetailsList()){
						if(pgnpdDto.getGoodsGroup().equals(goodsGroup)){
							//プレビュー用の値を設定する
							sequenceValue = pgnpdDto.getPgnpdSequenceValue();
						}
					}
				}
				//0埋めする
				String sequenceValueStr = "000000000" + sequenceValue.toString();
				sequenceValueStr = sequenceValueStr.substring(sequenceValueStr.length() - pgnpDto.getPgnpDigit(),sequenceValueStr.length());
				//プレビュー用の値を設定する
				pgnpDto.setPgnpPartsPreview(sequenceValueStr);
			}else if(PublicGoodsCdLogic.PARTS_KBN_GOODS_GROUP_FIXED_VALUE.equals(pgnpDto.getPgnpPartsKbn())){
				//商品グループ固定値
				//表示名を設定する
				pgnpDto.setPgnpPartsDisp("商品グループ固定値");
				//プレビュー用の値と桁数を設定する
				for(PublicGoodsCdNumberingPartsDetailsDto pgnpdDto : pgnpDto.getPgnpDetailsList()){
					if(pgnpdDto.getGoodsGroup().equals(goodsGroup)){
						//プレビュー用の値を設定する
						pgnpDto.setPgnpPartsPreview(pgnpdDto.getPgnpdFixedValue());
						//桁数を設定する
						pgnpDto.setPgnpDigit(pgnpdDto.getPgnpdFixedValue() == null ? 0 : pgnpdDto.getPgnpdFixedValue().length());
					}
				}
			}
		}
		
		return pgnpList;
	}
	
}
