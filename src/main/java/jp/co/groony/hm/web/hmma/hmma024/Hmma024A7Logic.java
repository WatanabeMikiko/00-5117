package jp.co.groony.hm.web.hmma.hmma024;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.GoodsDetailsDao;
import jp.co.groony.hm.dao.OfficeDao;
import jp.co.groony.hm.dao.ProcessDetailsDao;
import jp.co.groony.hm.dto.GoodsDetailsDto;
import jp.co.groony.hm.dto.OfficeDto;
import jp.co.groony.hm.dto.ProcessDetails4DspDto;
import jp.co.groony.hm.dto.ProcessDetailsDto;

public class Hmma024A7Logic extends Hmma024Logic {

public GoodsDetailsDao goodsDetailsDao;
public ProcessDetailsDao processDetailsDao;
public OfficeDao officeDao;
	/**
	 * 工程一覧取得
	 * @param
	 * @return
	 */
	public List<ProcessDetails4DspDto> selectList(final Hmma024A7Page page){

		List<ProcessDetails4DspDto> retList = new ArrayList<ProcessDetails4DspDto>();

		//商品明細から店舗と金額を取得
		List<GoodsDetailsDto> gdList = goodsDetailsDao.getOfficeAndPriceList(page.getHansokuUserDto().getCompanyCd(), page.goodsId);

		for( GoodsDetailsDto tmpDto : gdList ) {
			ProcessDetails4DspDto dspDto = new ProcessDetails4DspDto();
			//OfficeCd,GoodsPriceを設定
			dspDto.setOfficeCd(tmpDto.getOfficeCd());
			dspDto.setGoodsPrice(tmpDto.getGddGoodsPrice());
			dspDto.setGddPriceInputFlg(tmpDto.isGddPriceInputFlg());

			//工程詳細
			List<ProcessDetailsDto> pdList = processDetailsDao.getProcessListByGoodsIdAndOfficeCd(page.getHansokuUserDto().getCompanyCd(), tmpDto.getOfficeCd(), page.goodsId);
			dspDto.setProcessDetailsItems(pdList);

			//店舗名
			OfficeDto officeDto = officeDao.selectByofficeCd(tmpDto.getOfficeCd());
			dspDto.setOfName(officeDto.getOfName());
			dspDto.setOfNameDisp(officeDto.getOfNameDisp());
			retList.add(dspDto);
		}

		return retList;
	}


}
