/**
 *
 */
package jp.co.groony.hm.web.hmma.hmma090;

import java.util.ArrayList;
import java.util.List;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.ConsumerKbnDao;
import jp.co.groony.hm.dao.GenerationDao;
import jp.co.groony.hm.dto.ConsumerKbnDto;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.GenerationDto;

/**
 * 年代種別メンテナンス　ロジック
 * @author mcea-yamada
 *
 */
public class Hmma090C3Logic extends Hmma090Logic {

	/**
	 * 年代Dao
	 */
	public GenerationDao generationDao;

	/**
	 * 年代種別Dao
	 */
	public ConsumerKbnDao consumerKbnDao;

	/**
	 * 年代リストを取得する
	 * @param companyCd
	 * @return
	 */
	public List<FormListDto> selectListGeneration(Integer companyCd) {
		List<FormListDto> lstFormDto = new ArrayList<FormListDto>();
		List<GenerationDto> lstGen = this.generationDao.selectListByCompanyCd(companyCd);

		FormListDto formDto = null;
		for(GenerationDto generation : lstGen) {
			formDto = new FormListDto(generation.getGenName(), generation.getGenerationCd());
			lstFormDto.add(formDto);
		}
		return lstFormDto;
	}

	/**
	 * 性別リストを取得する
	 */
	public List<FormListDto> selectListSex() {

		return this.hmCommonLogic.getFormList(null, HmConst.HCD_SEX_CD);
	}

	/**
	 * 年代種別リストを取得する
	 * @param companyCd
	 * @return
	 */
	public List<ConsumerKbnDto> selectListConsumerKbn(Integer companyCd) {
		return this.consumerKbnDao.selectListByCompanyCd(companyCd);
	}

	/**
	 * シーケンス番号を取得する
	 * @return
	 */
	public int getSeqConsumerKbn() {
		return consumerKbnDao.getNextvalConsumerKbnNoSeq();
	}

	/**
	 * 年代種別を追加する
	 * @param dtoConsumerKbn
	 * @return
	 */
	public int insertConsumerKbn(ConsumerKbnDto dtoConsumerKbn) {
		int cnt = 0;
		cnt = consumerKbnDao.insert(dtoConsumerKbn);
		return cnt;
	}

	/**
	 * 年代種別を更新する
	 * @param dtoConsumerKbn
	 * @return
	 */
	public int updateConsumerKbn(ConsumerKbnDto dtoConsumerKbn) {
		int cnt = 0;
		try {
			cnt = consumerKbnDao.update(dtoConsumerKbn);
		}catch (NotSingleRowUpdatedRuntimeException e){
			//排他エラー
			throw new SRuntimeException("Wapp0001");
		}

		return cnt;
	}

	/**
	 * 年代区分を削除する
	 * @param dtoConsumerKbn
	 * @return
	 */
	public int deleteConsumerKbn(ConsumerKbnDto dtoConsumerKbn) {
		int cnt = 0;
		cnt = consumerKbnDao.delete(dtoConsumerKbn);
		return cnt;
	}
}
