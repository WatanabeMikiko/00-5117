package jp.co.groony.hm.web.hmma.hmma090;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.ConsumerKbnDao;
import jp.co.groony.hm.dao.GenerationDao;
import jp.co.groony.hm.dto.GenerationDto;
import jp.co.groony.util.GrDate;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

/**
 * 年代設定 ロジック
 *
 * @author kyoya
 */
public class Hmma090C2Logic extends Hmma090Logic {

	/*----------------------------------------------*/
	/* メンバ変数									*/
	/*----------------------------------------------*/
	/**
	 * 年代マスタDAO
	 */
	public GenerationDao generationDao;

	/**
	 * 年代種別マスタDAO
	 */
	public ConsumerKbnDao consumerKbnDao;

	/*----------------------------------------------*/
	/* メソッド										*/
	/*----------------------------------------------*/

	public List<GenerationDto> getGenerationItems(final Hmma090C2Page page) {

		return generationDao.selectListByCompanyCd(page.getHansokuUserDto()
				.getCompanyCd());
	}

	/**
	 * 年代の登録
	 */
	public int insGeneration(final Hmma090C2Page page) {

		List<GenerationDto> genList = getGenerationItems(page);

		for (GenerationDto dto : genList) {

			// 未満の場合
			if (HmConst.OPERATOR_KBN_LESS.equals(dto.getOperatorKbn())) {

				// 年齢幅が未満に設定されている年齢幅未満の場合
				if (page.insGenHaba < dto.getGenHaba()) {
					throw new SRuntimeException("Eapp1936");
				}
			}
			// 以上の場合
			else {

				// 以上の行に同じ年齢幅が設定されている場合
				if (page.insGenHaba.equals(dto.getGenHaba())) {
					throw new SRuntimeException("Eapp1937");
				}
			}
		}

		// 同一キーの年代番号の最大値を取得
		String maxGenerationCd = generationDao.selectMaxGenerationCd(page
				.getHansokuUserDto().getCompanyCd());

		// 登録
		GenerationDto dto = new GenerationDto();
		dto.setCompanyCd(page.getHansokuUserDto().getCompanyCd());
		dto.setGenerationCd(String.valueOf(Integer.parseInt(maxGenerationCd) + 1));
		dto.setGenName(page.insGenName);
		dto.setGenHaba(page.insGenHaba);
		dto.setDspOrder(page.insDspOrder);
		dto.setOperatorKbn(HmConst.OPERATOR_KBN_NOT_LESS);
		dto.setSyncKeyDate(new Timestamp(System.currentTimeMillis()));
		dto.setSyncKbn("0");
		dto.setRegUser(page.getHansokuUserDto().getHaUserId());
		dto.setRegDate(GrDate.getSysTimestamp());
		dto.setUpdUser(page.getHansokuUserDto().getHaUserId());
		dto.setTimestamp(GrDate.getSysTimestamp());

		int cnt;

		try {
			cnt = generationDao.insert(dto);
		} catch (NotSingleRowUpdatedRuntimeException e) {
			// 排他エラー
			throw new SRuntimeException("Wapp0001");
		}

		return cnt;
	}

	/**
	 * 年代の更新
	 */
	public int updGeneration(final Hmma090C2Page page) {

		Integer genHabaLess = null; // 未満に設定されている年齢幅
		List<Integer> genHabaNotLessList = new ArrayList<Integer>(); // 以上に設定されている年齢幅のリスト

		for (GenerationDto dto : page.generationItems) {

			// 未満の場合
			if (HmConst.OPERATOR_KBN_LESS.equals(dto.getOperatorKbn())) {

				genHabaLess = dto.getGenHaba();
			}
			// 以上の場合
			else {

				// 以上の行に同じ年齢幅が設定されている場合
				if (genHabaNotLessList.contains(dto.getGenHaba())) {
					throw new SRuntimeException("Eapp1937");
				}

				genHabaNotLessList.add(dto.getGenHaba());
			}

		}

		for (GenerationDto dto : page.generationItems) {

			// 年齢幅が未満に設定されている年齢幅未満の場合
			if (dto.getGenHaba() < genHabaLess) {
				throw new SRuntimeException("Eapp1936");
			}
		}

		int cnt = 0;

		for (GenerationDto dto : page.generationItems) {

			GenerationDto oldDto = generationDao.selectById(dto.getCompanyCd(),
					dto.getGenerationCd());
			if (oldDto == null) {
				// 排他エラー
				throw new SRuntimeException("Wapp0001");
			}

			if (isModify(dto, oldDto)) {

				// 更新
				dto.setUpdUser(page.getHansokuUserDto().getHaUserId());

				try {
					cnt += generationDao.update(dto);
				} catch (NotSingleRowUpdatedRuntimeException e) {
					// 排他エラー
					throw new SRuntimeException("Wapp0001");
				}
			}
		}

		return cnt;
	}

	/**
	 * 修正されたか判断する
	 *
	 * @param newDto
	 * @param oldDto
	 * @return
	 */
	private boolean isModify(GenerationDto newDto, GenerationDto oldDto) {
		if (!newDto.getGenName().equals(oldDto.getGenName()))
			return true;
		if (!newDto.getGenHaba().equals(oldDto.getGenHaba()))
			return true;
		if (newDto.getDspOrder() == null) {
			if (oldDto.getDspOrder() != null)
				return true;
		} else {
			if (!newDto.getDspOrder().equals(oldDto.getDspOrder()))
				return true;
		}
		return false;
	}

	/**
	 * 年代の削除
	 */
	public int delGeneration(final GenerationDto dto) {

		int cnt;

		try {

			// 年代マスタ削除
			cnt = generationDao.delete(dto);

			// 年代種別マスタ削除
			consumerKbnDao.deleteByGenerationCd(dto.getCompanyCd(),
					dto.getGenerationCd());

		} catch (NotSingleRowUpdatedRuntimeException e) {
			throw new SRuntimeException("Wapp0001");
		}

		return cnt;

	}

	/**
	 * 店舗グループ名取得
	 *
	 * @param tenpoGroupNo
	 *            店舗グループNO
	 * @return 店舗グループ名
	 */
	public String getTenpoGroupName(Integer tenpoGroupNo) {
		if (tenpoGroupNo == null)
			return null;
		return this.tenpoGroupDao.selectById(tenpoGroupNo).getTenpoGroupName();
	}

}
