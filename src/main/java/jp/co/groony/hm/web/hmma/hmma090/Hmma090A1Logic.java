package jp.co.groony.hm.web.hmma.hmma090;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dto.PublicKaiinNoNumberingPartsDetailsDto;
import jp.co.groony.hm.dto.PublicKaiinNoNumberingPartsDto;
import jp.co.groony.hm.dto.PublicKaiinNoNumberingSettingDto;
import jp.co.groony.hm.logic.PublicKaiinNoLogic;
import jp.co.groony.util.GrStr;

/**
 * 会員番号設定 ロジック
 * @author shirokawa
 */
public class Hmma090A1Logic extends Hmma090Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	
	/**
	 * 公開会員番号発番ロジック
	 */
	public PublicKaiinNoLogic publicKaiinNoLogic;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	
	/**
	 * 公開会員番号部品を取得して画面に設定する
	 */
	public void setPublicKaiinNoNumberingParts(Hmma090A1Page page){
		
		//仮部品コード初期化
		page.tempPartsCd = 0;
		//連番初期化
		page.pknpNumber = null;
		page.pknpdNumberItems = new ArrayList<PublicKaiinNoNumberingPartsDetailsDto>();
		//店舗固定値初期化
		page.pknpOfficeFixedValue = null;
		page.pknpdOfficeFixedValueItems = new ArrayList<PublicKaiinNoNumberingPartsDetailsDto>();
		//一括固定値初期化
		page.pknpCompanyFixedValueItems = new ArrayList<PublicKaiinNoNumberingPartsDto>();
		//一括固定値（削除）初期化
		page.pknpCompanyFixedValueDeleteItems = new ArrayList<PublicKaiinNoNumberingPartsDto>();
		
		//公開会員番号発番部品取得
		List<PublicKaiinNoNumberingPartsDto> pknpList = this.publicKaiinNoLogic.getPublicKaiinNoNumberingPartsList(page.getHansokuUserDto().getCompanyCd(), page.getHansokuUserDto().getHaUserId());
		
		//取得した公開会員番号発番部品をページに設定する
		for(PublicKaiinNoNumberingPartsDto pknpDto : pknpList){
			if(PublicKaiinNoLogic.PARTS_KBN_COMPANY_FIXED_VALUE.equals(pknpDto.getPknpPartsKbn())){
				//一括固定値
				page.pknpCompanyFixedValueItems.add(pknpDto);
			}else if(PublicKaiinNoLogic.PARTS_KBN_COMPANY_NUMBER.equals(pknpDto.getPknpPartsKbn()) || PublicKaiinNoLogic.PARTS_KBN_OFFICE_NUMBER.equals(pknpDto.getPknpPartsKbn())){
				//一括連番、店舗連番
				page.pknpNumber = pknpDto;
				page.pknpdNumberItems = pknpDto.getPknpDetailsList();
			}else if(PublicKaiinNoLogic.PARTS_KBN_OFFICE_FIXED_VALUE.equals(pknpDto.getPknpPartsKbn())){
				//店舗固定値
				page.pknpOfficeFixedValue = pknpDto;
				page.pknpdOfficeFixedValueItems = pknpDto.getPknpDetailsList();
			}
		}
		
		//プレビュー用オフィスコードを取得する（店舗毎固定値が最大文字数の店舗）
		Integer previewOfficeCd = this.getMaxOfficeFixedValue(page.pknpdOfficeFixedValueItems);
		//表示名とプレビュー用値を設定する
		pknpList = this.setPknpPartsDispAndPreview(pknpList, previewOfficeCd);
		
		//とりあえず全て未使用に入れる
		page.pknpUnusedItems = pknpList;
		
		//使用リスト初期化
		page.pknpUsedItems = new ArrayList<PublicKaiinNoNumberingPartsDto>();
		
		//公開会員番号発番設定取得
		List<PublicKaiinNoNumberingSettingDto> settingList = this.publicKaiinNoLogic.getPublicKaiinNoNumberingSettingList(page.getHansokuUserDto().getCompanyCd());
		
		//設定されている部品を未使用から使用に入れ替える
		for(PublicKaiinNoNumberingSettingDto settingDto : settingList){
			//未使用リストから探し出して使用リストに入れ替える
			for(PublicKaiinNoNumberingPartsDto pknpDto : page.pknpUnusedItems){
				if(settingDto.getPknsPartsCd().equals(pknpDto.getPknpPartsCd())){
					page.pknpUnusedItems.remove(pknpDto);
					page.pknpUsedItems.add(pknpDto);
					break;
				}
			}
		}
		
	}
	
	/**
	 * 未使用リストと使用リストを再作成する
	 * @param page
	 */
	public void setUnusedAndUsedItems(Hmma090A1Page page){
		
		//画面の部品を集める
		List<PublicKaiinNoNumberingPartsDto> pknpList = new ArrayList<PublicKaiinNoNumberingPartsDto>();
		//連番
		pknpList.add(page.pknpNumber);
		//店舗毎固定値
		pknpList.add(page.pknpOfficeFixedValue);
		//一括固定値
		pknpList.addAll(page.pknpCompanyFixedValueItems);
		
		//プレビュー用オフィスコードを取得する（店舗毎固定値が最大文字数の店舗）
		Integer previewOfficeCd = this.getMaxOfficeFixedValue(page.pknpdOfficeFixedValueItems);
		//表示名とプレビュー用値を設定する
		pknpList = this.setPknpPartsDispAndPreview(pknpList, previewOfficeCd);
		
		//未使用リスト初期化
		page.pknpUnusedItems = new ArrayList<PublicKaiinNoNumberingPartsDto>();
		//未使用部品の部品コードの画面からの並び順を使用して未使用リストを再作成する
		if(!GrStr.isBlank(page.unusedPartsCdOrder)){
			//,で分割する
			String[] unusedPartsCdOrderSplit = page.unusedPartsCdOrder.split(",");
			//分割した部品コード毎に処理を行う
			for(String unusedPartsCdStr : unusedPartsCdOrderSplit){
				//部品コードをIntegerにする
				Integer unusedPartsCd = Integer.parseInt(unusedPartsCdStr);
				//部品リストから探し出して未使用リストに入れる
				for(PublicKaiinNoNumberingPartsDto pknpDto : pknpList){
					if(unusedPartsCd.equals(pknpDto.getPknpPartsCd())){
						page.pknpUnusedItems.add(pknpDto);
						break;
					}
				}
			}
		}
		
		//使用リスト初期化
		page.pknpUsedItems = new ArrayList<PublicKaiinNoNumberingPartsDto>();
		//使用部品の部品コードの画面からの並び順を使用して使用リストを再作成する
		if(!GrStr.isBlank(page.usedPartsCdOrder)){
			//,で分割する
			String[] usedPartsCdOrderSplit = page.usedPartsCdOrder.split(",");
			//分割した部品コード毎に処理を行う
			for(String usedPartsCdStr : usedPartsCdOrderSplit){
				//部品コードをIntegerにする
				Integer usedPartsCd = Integer.parseInt(usedPartsCdStr);
				//部品リストから探し出して使用リストに入れる
				for(PublicKaiinNoNumberingPartsDto pknpDto : pknpList){
					if(usedPartsCd.equals(pknpDto.getPknpPartsCd())){
						page.pknpUsedItems.add(pknpDto);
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
	public void addPknpCompanyFixedValue(Hmma090A1Page page){
		
		page.tempPartsCd--;
		PublicKaiinNoNumberingPartsDto pknpCompanyFixedValueDto = this.publicKaiinNoLogic.tempCreatePknpCompanyFixedValue(page.getHansokuUserDto().getCompanyCd(), page.tempPartsCd, page.insCompanyFixedValue);
		
		//表示名を設定する
		pknpCompanyFixedValueDto.setPknpPartsDisp(pknpCompanyFixedValueDto.getPknpFixedValue());
		
		//プレビュー用の値を設定する
		pknpCompanyFixedValueDto.setPknpPartsPreview(pknpCompanyFixedValueDto.getPknpFixedValue());
		
		//ページの一括固定値のリストに追加する
		page.pknpCompanyFixedValueItems.add(pknpCompanyFixedValueDto);
		
		//ページの未使用部品のリストに追加する
		page.pknpUnusedItems.add(pknpCompanyFixedValueDto);
		
	}
	
	/**
	 * 一括固定値の部品消す
	 * @param page
	 */
	public void removePknpCompanyFixedValue(Hmma090A1Page page){
		
		//削除するDTOを取り出す
		PublicKaiinNoNumberingPartsDto pknpCompanyFixedValueDto = page.pknpCompanyFixedValueItems.get(page.pknpCompanyFixedValueIndex);
		
		//ページの一括固定値（削除）のリストに追加する
		page.pknpCompanyFixedValueDeleteItems.add(pknpCompanyFixedValueDto);
		
		//ページの一括固定値のリストから消す
		page.pknpCompanyFixedValueItems.remove(pknpCompanyFixedValueDto);
		
		//ページの未使用部品のリストから消す
		page.pknpUnusedItems.remove(pknpCompanyFixedValueDto);
		
		//ページの使用部品のリストから消す
		page.pknpUsedItems.remove(pknpCompanyFixedValueDto);
		
	}
	
	/**
	 * 画面のデータをDBに設定する
	 * @param page
	 */
	public void update(Hmma090A1Page page){
		
		/*
		 * 一括固定値のインサートとデリートを行う
		 */
		
		//ページの一括固定値（削除）のリストの内容を削除する
		for(PublicKaiinNoNumberingPartsDto pknpDto : page.pknpCompanyFixedValueDeleteItems){
			//部品コードがマイナスのデータは対象外（DBにインサートされてない）
			if(pknpDto.getPknpPartsCd() < 0){
				break;
			}
			this.publicKaiinNoLogic.publicKaiinNoNumberingPartsDao.delete(pknpDto);
		}
		page.pknpCompanyFixedValueDeleteItems.clear();
		
		//ページの一括固定値のリスト
		for(PublicKaiinNoNumberingPartsDto pknpDto : page.pknpCompanyFixedValueItems){
			//部品コードがマイナスのデータがインサート対象
			if(pknpDto.getPknpPartsCd() < 0){
				//一括固定値部品を作成しインサートする
				PublicKaiinNoNumberingPartsDto newPknpDto = this.publicKaiinNoLogic.createPknpCompanyFixedValue(page.getHansokuUserDto().getCompanyCd(), page.getHansokuUserDto().getHaUserId(), pknpDto.getPknpFixedValue());
				
				//未使用リストから探して差し替える
				for(PublicKaiinNoNumberingPartsDto unusedDto : page.pknpUnusedItems){
					if(pknpDto.getPknpPartsCd().equals(unusedDto.getPknpPartsCd())){
						page.pknpUnusedItems.set(page.pknpUnusedItems.indexOf(unusedDto), newPknpDto);
					}
				}
				//使用リストから探して差し替える
				for(PublicKaiinNoNumberingPartsDto usedDto : page.pknpUsedItems){
					if(pknpDto.getPknpPartsCd().equals(usedDto.getPknpPartsCd())){
						page.pknpUsedItems.set(page.pknpUsedItems.indexOf(usedDto), newPknpDto);
					}
				}
				//一括固定値のリストも差し替える
				page.pknpCompanyFixedValueItems.set(page.pknpCompanyFixedValueItems.indexOf(pknpDto), newPknpDto);
			}
		}
		
		
		/*
		 * 連番のアップデートを行う
		 */
		
		//連番のアップデートを行う
		this.publicKaiinNoLogic.updatePknpNumber(page.pknpNumber, page.getHansokuUserDto().getHaUserId());
		
		
		/*
		 * 店舗毎固定値のアップデートを行う
		 */
		
		//店舗毎固定値のアップデートを行う
		this.publicKaiinNoLogic.updatePknpOfficeFixedValue(page.pknpOfficeFixedValue, page.getHansokuUserDto().getHaUserId());
		
		
		/*
		 * 使用部品リストを元に公開会員番号発番設定を再作成する
		 */
		
		//使用部品リストを元に公開会員番号発番設定を再作成する
		this.publicKaiinNoLogic.insertPublicKaiinNoNumberingSettingList(page.getHansokuUserDto().getCompanyCd(), page.pknpUsedItems, page.getHansokuUserDto().getHaUserId());
		
	}
	
	/**
	 * 店舗固定値明細リストから固定値が最大文字数の店舗のオフィスコードを取得する
	 * @param pknpdOfficeFixedValueList
	 * @return
	 */
	private Integer getMaxOfficeFixedValue(List<PublicKaiinNoNumberingPartsDetailsDto> pknpdOfficeFixedValueList){
		
		Integer officeCd = null;
		String maxFixedValue = null;
		
		for(PublicKaiinNoNumberingPartsDetailsDto pknpdDto : pknpdOfficeFixedValueList){
			
			String fixedValue = pknpdDto.getPknpdFixedValue();
			if(GrStr.isBlank(fixedValue))fixedValue = "";
			
			if(maxFixedValue == null || maxFixedValue.length() < fixedValue.length()){
				officeCd = pknpdDto.getOfficeCd();
				maxFixedValue = fixedValue;
			}
			
		}
		
		return officeCd;
	}
	
	/**
	 * 公開会員番号部品の表示名とプレビュー用値を設定する
	 * @param pknpList
	 * @param officeCd
	 * @return
	 */
	private List<PublicKaiinNoNumberingPartsDto> setPknpPartsDispAndPreview(List<PublicKaiinNoNumberingPartsDto> pknpList, Integer officeCd){
		
		//リスト全部に対して行う
		for(PublicKaiinNoNumberingPartsDto pknpDto : pknpList){
			if(PublicKaiinNoLogic.PARTS_KBN_COMPANY_FIXED_VALUE.equals(pknpDto.getPknpPartsKbn())){
				//一括固定値
				//表示名を設定する
				pknpDto.setPknpPartsDisp(pknpDto.getPknpFixedValue());
				//プレビュー用の値を設定する
				pknpDto.setPknpPartsPreview(pknpDto.getPknpFixedValue());
				//桁数を設定する
				pknpDto.setPknpDigit(pknpDto.getPknpFixedValue() == null ? 0 : pknpDto.getPknpFixedValue().length());
			}else if(PublicKaiinNoLogic.PARTS_KBN_COMPANY_NUMBER.equals(pknpDto.getPknpPartsKbn()) || PublicKaiinNoLogic.PARTS_KBN_OFFICE_NUMBER.equals(pknpDto.getPknpPartsKbn())){
				//一括連番 店舗連番
				//表示名を設定する
				pknpDto.setPknpPartsDisp("連番");
				//プレビューに使用するために現在値を取得する
				Integer sequenceValue = 0;
				//一括と店舗毎で処理を分ける
				if(PublicKaiinNoLogic.PARTS_KBN_COMPANY_NUMBER.equals(pknpDto.getPknpPartsKbn())){
					sequenceValue = pknpDto.getPknpSequenceValue();
				}else{
					for(PublicKaiinNoNumberingPartsDetailsDto pknpdDto : pknpDto.getPknpDetailsList()){
						if(pknpdDto.getOfficeCd().equals(officeCd)){
							//プレビュー用の値を設定する
							sequenceValue = pknpdDto.getPknpdSequenceValue();
						}
					}
				}
				//0埋めする
				String sequenceValueStr = "000000000" + sequenceValue.toString();
				sequenceValueStr = sequenceValueStr.substring(sequenceValueStr.length() - pknpDto.getPknpDigit(),sequenceValueStr.length());
				//プレビュー用の値を設定する
				pknpDto.setPknpPartsPreview(sequenceValueStr);
			}else if(PublicKaiinNoLogic.PARTS_KBN_OFFICE_FIXED_VALUE.equals(pknpDto.getPknpPartsKbn())){
				//店舗固定値
				//表示名を設定する
				pknpDto.setPknpPartsDisp("店舗毎固定値");
				//プレビュー用の値と桁数を設定する
				for(PublicKaiinNoNumberingPartsDetailsDto pknpdDto : pknpDto.getPknpDetailsList()){
					if(pknpdDto.getOfficeCd().equals(officeCd)){
						//プレビュー用の値を設定する
						pknpDto.setPknpPartsPreview(pknpdDto.getPknpdFixedValue());
						//桁数を設定する
						pknpDto.setPknpDigit(pknpdDto.getPknpdFixedValue() == null ? 0 : pknpdDto.getPknpdFixedValue().length());
					}
				}
			}
		}
		
		return pknpList;
	}
	
}
