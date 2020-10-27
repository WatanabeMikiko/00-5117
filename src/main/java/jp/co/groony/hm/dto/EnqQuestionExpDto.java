/**
 *
 */
package jp.co.groony.hm.dto;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * アンケート設問TBL 拡張DTO
 * @author T.Anzawa
 *
 */
public class EnqQuestionExpDto extends EnqQuestionDto implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -5262348369128159871L;

	/**
	 * 質問種類（変更用）
	 */
	private String enqqKbnTmp;

	/**
	 * 択一回答設問の回答項目リスト
	 */
	private List<EnqOneqAnsitemDto> enqOneAnsItems;

	/**
	 * 択一回答設問の回答項目リスト（回答用ラジオボタンフォーム）
	 */
	private List<FormListDto> enqOneAnsResultItems;

	/**
	 * 択一回答設問の回答結果（回答番号）
	 */
	private String enqOneAnsResult;

	/**
	 * フリー回答設問の回答結果
	 */
	private String freeqAns;

	/**
	 * クローン
	 * @param 引数のリストがNULLでなければそちらを優先します。
	 */
	public EnqQuestionExpDto clone(final List<EnqOneqAnsitemDto> enqoaList) {

		EnqQuestionExpDto enqQuestionExpDto = new EnqQuestionExpDto();

		enqQuestionExpDto.setEnqqNo(this.getEnqqNo());
		enqQuestionExpDto.setCompanyCd(this.getCompanyCd());
		enqQuestionExpDto.setEnqNo(this.getEnqNo());
		enqQuestionExpDto.setEnqqText(this.getEnqqText());
		enqQuestionExpDto.setEnqqKbn(this.getEnqqKbn());
		enqQuestionExpDto.setEnqqDispOrder(this.getEnqqDispOrder());
		enqQuestionExpDto.setEnqqRequiredFlg(this.isEnqqRequiredFlg());
		enqQuestionExpDto.setRegUser(this.getRegUser());
		enqQuestionExpDto.setRegDate(this.getRegDate());
		enqQuestionExpDto.setUpdUser(this.getUpdUser());
		enqQuestionExpDto.setTimestamp(this.getTimestamp());
		enqQuestionExpDto.setEnqqKbnName(this.getEnqqKbnName());
		enqQuestionExpDto.setFreeqAns(this.getFreeqAns());

		//択一回答設問の回答項目リスト
		if(null != enqoaList){
			enqQuestionExpDto.enqOneAnsItems = new ArrayList<EnqOneqAnsitemDto>();
			enqQuestionExpDto.enqOneAnsResultItems = new ArrayList<FormListDto>();
	        for(EnqOneqAnsitemDto enqoaDto : (List<EnqOneqAnsitemDto>) enqoaList){
	        	enqQuestionExpDto.enqOneAnsItems.add(enqoaDto.clone());
	        	//フォーム用
	        	FormListDto flDto = new FormListDto(enqoaDto.getAitemText(), enqoaDto.getAitemNo().toString());
	        	enqQuestionExpDto.enqOneAnsResultItems.add(flDto);
	        }
		}else if(null != this.getEnqOneAnsItems()){
			enqQuestionExpDto.enqOneAnsItems = new ArrayList<EnqOneqAnsitemDto>();
			enqQuestionExpDto.enqOneAnsResultItems = new ArrayList<FormListDto>();
	        for(EnqOneqAnsitemDto enqoaDto : (List<EnqOneqAnsitemDto>) this.enqOneAnsItems){
	        	enqQuestionExpDto.enqOneAnsItems.add(enqoaDto.clone());
	        	//フォーム用
	        	FormListDto flDto = new FormListDto(enqoaDto.getAitemText(), enqoaDto.getAitemNo().toString());
	        	enqQuestionExpDto.enqOneAnsResultItems.add(flDto);
	        }
		}

		return enqQuestionExpDto;
	}


	public List<EnqOneqAnsitemDto> getEnqOneAnsItems() {
		return enqOneAnsItems;
	}

	public void setEnqOneAnsItems(List<EnqOneqAnsitemDto> enqOneAnsItems) {
		this.enqOneAnsItems = enqOneAnsItems;
	}


	public List<FormListDto> getEnqOneAnsResultItems() {
		return enqOneAnsResultItems;
	}


	public void setEnqOneAnsResultItems(List<FormListDto> enqOneAnsFlItems) {
		this.enqOneAnsResultItems = enqOneAnsFlItems;
	}


	public String getFreeqAns() {
		return freeqAns;
	}


	public void setFreeqAns(String freeqAns) {
		this.freeqAns = freeqAns;
	}


	public String getEnqOneAnsResult() {
		return enqOneAnsResult;
	}


	public void setEnqOneAnsResult(String enqOneAnsFl) {
		this.enqOneAnsResult = enqOneAnsFl;
	}


	/**
	 * @return enqqKbnTmp
	 */
	public String getEnqqKbnTmp() {
		return enqqKbnTmp;
	}


	/**
	 * @param enqqKbnTmp 設定する enqqKbnTmp
	 */
	public void setEnqqKbnTmp(String enqqKbnTmp) {
		this.enqqKbnTmp = enqqKbnTmp;
	}


}
