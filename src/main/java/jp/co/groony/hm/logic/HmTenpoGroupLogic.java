/**
 *
 */
package jp.co.groony.hm.logic;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.TenpoGroupDao;
import jp.co.groony.hm.dao.TenpoGroupMappingDao;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.dto.TenpoGroupMappingDto;

import org.seasar.framework.exception.SRuntimeException;



/**
 * 店舗グループテキスト共通ロジック
 * @author shirokawa
 *
 */
public class HmTenpoGroupLogic{

	/**
	 * 店舗グループDAO
	 */
	public TenpoGroupDao tenpoGroupDao;

	/**
	 * 店舗グループマッピングDAO
	 */
	public TenpoGroupMappingDao tenpoGroupMappingDao;

/*----------------------------------------------*/
/* メソッド											*/
/*----------------------------------------------*/
	/**
	 * 単独店舗グループから店舗コード（支店コード）取得
	 * @param tenpoGroupNo
	 * @return　
	 */
	public Integer getOfficeCdByOneTnpoGroupNo( Integer tenpoGroupNo ){

		//店舗グループＮＯ（単独店舗）からマッピングデータ取得
		List<TenpoGroupMappingDto> lis = this.tenpoGroupMappingDao.selectByTenpoGroupNo(tenpoGroupNo);

		//店舗グループＮＯ（単独店舗）マッピングデータ１件のみなので、1レコード目の店舗コードを返す
		return lis.size() == 0 ? null : lis.get(0).getOfficeCd();

	}

	/**
	 * 店舗グループデータ取得
	 * @param tenpoGroupNo
	 * @return
	 */
	public TenpoGroupDto getTenpoGroupDto( Integer tenpoGroupNo ){

		TenpoGroupDto dto = this.tenpoGroupDao.selectById(tenpoGroupNo);

		return dto == null ? new TenpoGroupDto() : dto;

	}
	
	/**
	 * 店舗グループNOから上位権限の店舗グループ一覧取得（引数の店舗グループNOの店舗を含む）
	 * @param tenpoGroupNo			店舗グループNO
	 * @return　List<TenpoGroupDto>店舗グループリスト
	 */
	public List<TenpoGroupDto> getUpTenpoGroupList( Integer tenpoGroupNo ) {

		//引き渡された店舗グループNOから店舗グループ情報を取得
		TenpoGroupDto tgDto = this.tenpoGroupDao.selectById(tenpoGroupNo);

		//返り値用店舗グループリスト
		List<TenpoGroupDto> tgList = new ArrayList<TenpoGroupDto>();

		//全店舗の場合、引き渡された店舗グループを返す
		if(HmConst.TENPO_GROUP_KBN_ALL.equals(tgDto.getTenpoGroupKbn())){
			tgList.add(tgDto);
			return tgList;
		}

		//単独店舗の場合、その単独店舗のオフィスコードが含まれる店舗グループ全てを返す
		if(HmConst.TENPO_GROUP_KBN_ONE.equals(tgDto.getTenpoGroupKbn())){
			tgList.addAll(this.tenpoGroupDao.selectByOfficeCd(this.getOfficeCdByOneTnpoGroupNo(tgDto.getTenpoGroupNo())));
			return tgList;
		}

		//全店舗でも単独店舗でもない場合は店舗グループなので
		//親店舗グループを全店舗までたどりそこまでの店舗グループを返す

		//引き渡された店舗グループを追加
		tgList.add(tgDto);

		//親店舗グループがなくなるか、全店舗の店舗グループになるまで親店舗グループを追加する
		while(tgDto.getOyaTenpoGroupNo() != null && !HmConst.TENPO_GROUP_KBN_ALL.equals(tgDto.getTenpoGroupKbn()) ){
			tgDto = this.tenpoGroupDao.selectById(tgDto.getOyaTenpoGroupNo());
			//無限ループ防止策（同じ店舗グループNOが出現した場合終了　通常はありえないはず）
			for(TenpoGroupDto dto:tgList){
				if(dto.getTenpoGroupNo().equals( tgDto.getTenpoGroupNo() ) ) throw new SRuntimeException("Eapp0015");
			}
			tgList.add(tgDto);
		}

		return tgList;
	}

	/**
	 * 店舗グループNOから上位下位権限の店舗グループ一覧取得（引数の店舗グループNOの店舗を含む）
	 * @param 会社コード
	 * @param 店舗グループNO
	 * @return 店舗グループリスト
	 */
	public List<TenpoGroupDto> getUpDownTenpoGroupList( Integer companyCd, Integer tenpoGroupNo ) {

		//引き渡された店舗グループNOから店舗グループ情報を取得
		TenpoGroupDto tgDto = this.tenpoGroupDao.selectById(tenpoGroupNo);

		//返り値用店舗グループリスト
		List<TenpoGroupDto> tgList = null;

		//単独店舗の場合
		if(HmConst.TENPO_GROUP_KBN_ONE.equals(tgDto.getTenpoGroupKbn())){
			Integer officeCd = getOfficeCdByOneTnpoGroupNo(tenpoGroupNo);
			tgList = tenpoGroupDao.selectListByOfficeCd(companyCd, officeCd);
			return tgList;
		}

		tgList = new ArrayList<TenpoGroupDto>();
		
		//店舗グループに含まれる単独店舗グループ追加
		tgList.addAll(tenpoGroupDao.selectTenpoGroupKbnOne(companyCd, tenpoGroupNo));

		//下位の店舗グループを取得
		tgList.addAll(getDownTenpoGroupList(companyCd, tenpoGroupNo));

		//上位の店舗グループを取得

		//引き渡された店舗グループを追加
		tgList.add(tgDto);

		//親店舗グループがなくなるか、全店舗の店舗グループになるまで親店舗グループを追加する
		while(tgDto.getOyaTenpoGroupNo() != null && !HmConst.TENPO_GROUP_KBN_ALL.equals(tgDto.getTenpoGroupKbn()) ){
			tgDto = this.tenpoGroupDao.selectById(tgDto.getOyaTenpoGroupNo());
			//無限ループ防止策（同じ店舗グループNOが出現した場合終了　通常はありえないはず）
			for(TenpoGroupDto dto:tgList){
				if(dto.getTenpoGroupNo().equals( tgDto.getTenpoGroupNo() ) ) throw new SRuntimeException("Eapp0015");
			}
			tgList.add(tgDto);
		}

		return tgList;
	}

	/**
	 * 下位の店舗グループを取得
	 * @param 会社コード
	 * @param 店舗グループNO
	 * @return 店舗グループリスト
	 */
	public List<TenpoGroupDto> getDownTenpoGroupList(Integer companyCd, Integer tenpoGroupNo) {

		//返り値用店舗グループリスト
		List<TenpoGroupDto> tgList = new ArrayList<TenpoGroupDto>();

		for(TenpoGroupDto tg:  tenpoGroupDao.selectGroupOnCompanyCd(companyCd, tenpoGroupNo, null, null)) {
			//無限ループ防止策（同じ店舗グループNOが出現した場合終了　通常はありえないはず）
			for(TenpoGroupDto dto: tgList){
				if(dto.getTenpoGroupNo().equals( tenpoGroupNo ) ) throw new SRuntimeException("Eapp0015");
			}
			tgList.add(tg);
			tgList.addAll(getDownTenpoGroupList(tg.getCompanyCd(), tg.getTenpoGroupNo()));
		}

		return tgList;
	}
}
