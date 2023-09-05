/**
 *
 */
package jp.co.groony.hm.logic;

import java.util.ArrayList;
import java.util.List;

import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.HansokuUserDao;
import jp.co.groony.hm.dao.TenpoGroupDao;
import jp.co.groony.hm.dao.TenpoGroupMappingDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.TenpoGroupDto;
import jp.co.groony.hm.dto.TenpoGroupMappingDto;
import jp.co.groony.util.GrStr;



/**
 * 店舗グループテキスト共通ロジック
 * @author matuda
 *
 */
public class TenpoGroupLogic{

	/**
	 * 店舗グループDAO
	 */
	public TenpoGroupDao tenpoGroupDao;

	/**
	 * 店舗グループマッピングDAO
	 */
	public TenpoGroupMappingDao tenpoGroupMappingDao;

	/**
	 * 権限店舗グループ
	 */
	public TenpoGroupDto kengenTnpoGroupDto;

	/**
	 * 販促ユーザ共通DAO
	 */
	public HansokuUserDao hansokuUserDao;

/*----------------------------------------------*/
/* メソッド											*/
/*----------------------------------------------*/


	/**
	 * 店舗グループリスト取得（フォームリストタイプ）
	 * @param companyCd			会社コード
	 * @param haUserId			販促ユーザＩＤ
	 * @param kengenGroupFlg	所属権限グループ表示
	 * @param groupTenpoFlg		権限内店舗グループ表示
	 * @param oneTenpoFlg		権限内単独店舗表示
	 * @return　List<FormListDto>店舗グループリスト
	 */
	public List<FormListDto> getTenpoGroupLis(
			Integer companyCd,
			String haUserId,
			boolean kengenGroupFlg,
			boolean groupTenpoFlg,
			boolean oneTenpoFlg ) {

		//店舗グループリスト生成
		List<TenpoGroupDto> tenpoGroupLis = new ArrayList<TenpoGroupDto>();
		//ユーザーの権限用店舗グループを取得
		this.kengenTnpoGroupDto = this.tenpoGroupDao.selectSyozokuTenpoGroup(companyCd, haUserId);
		//店舗グループ権限が未登録または表示店舗タイプの選択無い場合NULLリストを返す。
		if( this.kengenTnpoGroupDto == null
				&& !kengenGroupFlg
				&& !groupTenpoFlg
				&& !oneTenpoFlg ) return new ArrayList<FormListDto>();

		//権限全店舗（利用会社代表） or 権限複数店舗（店舗グループ所属ユーザー）
		if(GrStr.isBlank(this.kengenTnpoGroupDto.getTenpoGroupKbn()) ||
				HmConst.TENPO_GROUP_KBN_ALL.endsWith(this.kengenTnpoGroupDto.getTenpoGroupKbn()) ){
			//所属店舗グループセット
			if(kengenGroupFlg)tenpoGroupLis.add(this.kengenTnpoGroupDto);
			//グループ店舗追加
			if(groupTenpoFlg)tenpoGroupLis.addAll(this.getGroupTenpoByTenpoGroup(this.kengenTnpoGroupDto.getTenpoGroupNo()));
			//単独店舗追加
			if(oneTenpoFlg)tenpoGroupLis.addAll(this.tenpoGroupDao.selectOneTenpoByTenpoGroup(this.kengenTnpoGroupDto.getTenpoGroupNo()));
		}
		//権限単独店舗（店舗所属ユーザー）
		if(!GrStr.isBlank(this.kengenTnpoGroupDto.getTenpoGroupKbn()) &&
				HmConst.TENPO_GROUP_KBN_ONE.endsWith(this.kengenTnpoGroupDto.getTenpoGroupKbn()) ){
			//所属店舗グループセット
			tenpoGroupLis.add(this.kengenTnpoGroupDto);
		}

		//フォームリスト生成
		List <FormListDto> tgFormLis = new ArrayList<FormListDto>();
		//店舗リストをフォームリスト型に変換
		for( TenpoGroupDto dto : (List<TenpoGroupDto>) tenpoGroupLis ){
			tgFormLis.add(new FormListDto(dto.getTenpoGroupName(),dto.getTenpoGroupNo().toString()));
		}
		//フォーム型店舗リストを返す。
		return tgFormLis;
	}

	/**
	 * 店舗グループリスト取得（フォームリストタイプ：店舗略称表示）
	 * @param companyCd			会社コード
	 * @param haUserId			販促ユーザＩＤ
	 * @param kengenGroupFlg	所属権限グループ表示
	 * @param groupTenpoFlg		権限内店舗グループ表示
	 * @param oneTenpoFlg		権限内単独店舗表示
	 * @return　List<FormListDto>店舗グループリスト（店舗略称表示）
	 */
	public List<FormListDto> getTenpoGroupShortNameLis(
			Integer companyCd,
			String haUserId,
			boolean kengenGroupFlg,
			boolean groupTenpoFlg,
			boolean oneTenpoFlg ) {

		//店舗グループリスト生成
		List<TenpoGroupDto> tenpoGroupLis = new ArrayList<TenpoGroupDto>();
		//ユーザーの権限用店舗グループを取得
		this.kengenTnpoGroupDto = this.tenpoGroupDao.selectSyozokuTenpoGroup(companyCd, haUserId);
		//店舗グループ権限が未登録または表示店舗タイプの選択無い場合NULLリストを返す。
		if( this.kengenTnpoGroupDto == null
				&& !kengenGroupFlg
				&& !groupTenpoFlg
				&& !oneTenpoFlg ) return new ArrayList<FormListDto>();

		//権限全店舗（利用会社代表） or 権限複数店舗（店舗グループ所属ユーザー）
		if(GrStr.isBlank(this.kengenTnpoGroupDto.getTenpoGroupKbn()) ||
				HmConst.TENPO_GROUP_KBN_ALL.endsWith(this.kengenTnpoGroupDto.getTenpoGroupKbn()) ){
			//所属店舗グループセット
			if(kengenGroupFlg)tenpoGroupLis.add(this.kengenTnpoGroupDto);
			//グループ店舗追加
			if(groupTenpoFlg)tenpoGroupLis.addAll(this.getGroupTenpoByTenpoGroup(this.kengenTnpoGroupDto.getTenpoGroupNo()));
			//単独店舗追加
			if(oneTenpoFlg)tenpoGroupLis.addAll(this.tenpoGroupDao.selectOneTenpoByTenpoGroup(this.kengenTnpoGroupDto.getTenpoGroupNo()));
		}
		//権限単独店舗（店舗所属ユーザー）
		if(!GrStr.isBlank(this.kengenTnpoGroupDto.getTenpoGroupKbn()) &&
				HmConst.TENPO_GROUP_KBN_ONE.endsWith(this.kengenTnpoGroupDto.getTenpoGroupKbn()) ){
			//所属店舗グループセット
			tenpoGroupLis.add(this.kengenTnpoGroupDto);
		}

		//フォームリスト生成
		List <FormListDto> tgFormLis = new ArrayList<FormListDto>();
		//店舗リストをフォームリスト型に変換
		for( TenpoGroupDto dto : (List<TenpoGroupDto>) tenpoGroupLis ){
			tgFormLis.add(new FormListDto(dto.getTenpoGroupNameDisp(),dto.getTenpoGroupNo().toString()));
		}
		//フォーム型店舗リストを返す。
		return tgFormLis;
	}

	/**
	 * 店舗グループリスト取得（フォームリストタイプ）
	 * @param companyCd			会社コード
	 * @param haUserId			販促ユーザＩＤ
	 * @param kengenGroupFlg	所属権限グループ表示
	 * @param groupTenpoFlg		権限内店舗グループ表示
	 * @param oneTenpoFlg		権限内単独店舗表示
	 * @return　List<TenpoGroupDto>店舗グループリスト
	 */
	public List<TenpoGroupDto> getTenpoGroup(
			Integer companyCd,
			String haUserId,
			boolean kengenGroupFlg,
			boolean groupTenpoFlg,
			boolean oneTenpoFlg ) {

		//店舗グループリスト生成
		List<TenpoGroupDto> tenpoGroupLis = new ArrayList<TenpoGroupDto>();
		//ユーザーの権限用店舗グループを取得
		this.kengenTnpoGroupDto = this.tenpoGroupDao.selectSyozokuTenpoGroup(companyCd, haUserId);
		//店舗グループ権限が未登録または表示店舗タイプの選択無い場合NULLリストを返す。
		if( this.kengenTnpoGroupDto == null
				&& !kengenGroupFlg
				&& !groupTenpoFlg
				&& !oneTenpoFlg ) return new ArrayList<TenpoGroupDto>();

		//権限全店舗（利用会社代表） or 権限複数店舗（店舗グループ所属ユーザー）
		if(GrStr.isBlank(this.kengenTnpoGroupDto.getTenpoGroupKbn()) ||
				HmConst.TENPO_GROUP_KBN_ALL.endsWith(this.kengenTnpoGroupDto.getTenpoGroupKbn()) ){
			//所属店舗グループセット
			if(kengenGroupFlg)tenpoGroupLis.add(this.kengenTnpoGroupDto);
			//グループ店舗追加
			if(groupTenpoFlg)tenpoGroupLis.addAll(this.getGroupTenpoByTenpoGroup(this.kengenTnpoGroupDto.getTenpoGroupNo()));
			//単独店舗追加
			if(oneTenpoFlg)tenpoGroupLis.addAll(this.tenpoGroupDao.selectOneTenpoByTenpoGroup(this.kengenTnpoGroupDto.getTenpoGroupNo()));
		}
		//権限単独店舗（店舗所属ユーザー）
		if(!GrStr.isBlank(this.kengenTnpoGroupDto.getTenpoGroupKbn()) &&
				HmConst.TENPO_GROUP_KBN_ONE.endsWith(this.kengenTnpoGroupDto.getTenpoGroupKbn()) ){
			//所属店舗グループセット
			tenpoGroupLis.add(this.kengenTnpoGroupDto);
		}
		//フォーム型店舗リストを返す。
		return tenpoGroupLis;
	}

	/**
	 * グループ店舗の取得（再帰で呼び出す）
	 * @param tenpoGroupNo
	 * @return
	 */
	public List<TenpoGroupDto> getGroupTenpoByTenpoGroup( Integer tenpoGroupNo ){

		List<TenpoGroupDto> tgList1 = new ArrayList<TenpoGroupDto>();

		List<TenpoGroupDto> tgList2 = this.tenpoGroupDao.selectGroupTenpoByTenpoGroup(tenpoGroupNo);

		for (TenpoGroupDto tgDto : tgList2) {

			tgList1.add(tgDto);
			tgList1.addAll(getGroupTenpoByTenpoGroup(tgDto.getTenpoGroupNo()));
		}

		return tgList1;
	}

	/**
	 * 単独店舗グループから店舗コード（支店コード）取得
	 * @param tenpoGroupNo
	 * @return　
	 */
	public Integer getOfficeCdByOneTnpoGroupNo( Integer tenpoGroupNo ){

		//店舗グループＮＯ（単独店舗）からマッピングデータ取得
		List<TenpoGroupMappingDto> lis = this.tenpoGroupMappingDao.selectByTenpoGroupNo(tenpoGroupNo);

		//店舗グループＮＯ（単独店舗）マッピングデータ１件のみなので、1レコード目の店舗コードを返す

		Integer ret = null ;
		switch(lis.size()) {
		case 0:	// 店舗グループに店舗が存在しない場合（異常）
			ret = null ;
			break ;
		case 1:	// 店舗グループに店舗が一つ存在する場合（個別店舗）
			ret = lis.get(0).getOfficeCd() ;
			break ;
		default :	// 店舗グループに店舗が複数存在する場合（全店）
			ret = 0 ;
			break ;
		}

		return ret ;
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
	 * 会社コードから全店の店舗グループ番号取得
	 * @param companyCd
	 * @return
	 */
	public Integer getAllTenpoGroupNo( Integer companyCd ){

		return this.tenpoGroupDao.getAllTenpoGroupNo(companyCd);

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
	 * 店舗グループリスト取得（フォームリストタイプ）
	 * @param companyCd			会社コード
	 * @param haUserId			販促ユーザＩＤ
	 * @param kengenGroupFlg	所属権限グループ表示
	 * @param groupTenpoFlg		権限内店舗グループ表示
	 * @param oneTenpoFlg		権限内単独店舗表示
	 * @return　List<TenpoGroupDto>店舗グループリスト
	 */
	public List<TenpoGroupDto> getTenpoGroupLimit(
			Integer companyCd,
			String haUserId,
			boolean kengenGroupFlg,
			boolean groupTenpoFlg,
			boolean oneTenpoFlg,
			Integer dispCntFrom,
			Integer dispCntTo) {

		//店舗グループリスト生成
		List<TenpoGroupDto> tenpoGroupLis = new ArrayList<TenpoGroupDto>();
		List<TenpoGroupDto> tenpoGroupLisLimit = new ArrayList<TenpoGroupDto>();

		//ユーザーの権限用店舗グループを取得
		this.kengenTnpoGroupDto = this.tenpoGroupDao.selectSyozokuTenpoGroup(companyCd, haUserId);
		//店舗グループ権限が未登録または表示店舗タイプの選択無い場合NULLリストを返す。
		if( this.kengenTnpoGroupDto == null
				&& !kengenGroupFlg
				&& !groupTenpoFlg
				&& !oneTenpoFlg ) return new ArrayList<TenpoGroupDto>();

		//権限全店舗（利用会社代表） or 権限複数店舗（店舗グループ所属ユーザー）
		if(GrStr.isBlank(this.kengenTnpoGroupDto.getTenpoGroupKbn()) ||
				HmConst.TENPO_GROUP_KBN_ALL.endsWith(this.kengenTnpoGroupDto.getTenpoGroupKbn()) ){
			//所属店舗グループセット
			if(kengenGroupFlg)tenpoGroupLis.add(this.kengenTnpoGroupDto);
			//グループ店舗追加
			if(groupTenpoFlg)tenpoGroupLis.addAll(this.getGroupTenpoByTenpoGroup(this.kengenTnpoGroupDto.getTenpoGroupNo()));
			//単独店舗追加
			if(oneTenpoFlg)tenpoGroupLis.addAll(this.tenpoGroupDao.selectOneTenpoByTenpoGroup(this.kengenTnpoGroupDto.getTenpoGroupNo()));
		}
		//権限単独店舗（店舗所属ユーザー）
		if(!GrStr.isBlank(this.kengenTnpoGroupDto.getTenpoGroupKbn()) &&
				HmConst.TENPO_GROUP_KBN_ONE.endsWith(this.kengenTnpoGroupDto.getTenpoGroupKbn()) ){
			//所属店舗グループセット
			tenpoGroupLis.add(this.kengenTnpoGroupDto);
		}
		// 一度全権を取得してから表示する配列を構築
		Integer intLoop = 0;
		Integer intLoop2 = 0;
		for (intLoop=0; tenpoGroupLis.size() > intLoop; intLoop++) {
			if (intLoop >= dispCntFrom-1 && (dispCntTo -1) >= intLoop ) {
				tenpoGroupLisLimit.add(intLoop2, tenpoGroupLis.get(intLoop));
				intLoop2++;
			}
		}

		//フォーム型店舗リストを返す。
		return tenpoGroupLisLimit;
	}


	/**
	 * 店舗グループから店舗を外す
	 * @param tenpoGroupNo
	 * @param officeList
	 * @return 削除した店舗グループリスト
	 */
	public List<TenpoGroupDto> tenpoExclusion(Integer tenpoGroupNo,List<Integer> officeList){

		//店舗グループDTO取得
		TenpoGroupDto tgDto = this.tenpoGroupDao.selectById(tenpoGroupNo);
		//店舗グループから店舗を外す（再帰的に呼ばれ子の店舗グループからも削除され、所属の無くなった店舗グループは削除される）
		return this.tenpoExclusionLogic(tgDto,officeList,new ArrayList<TenpoGroupDto>());
	}

	/**
	 * 店舗グループ削除
	 * @param tgDto
	 * @return 削除した店舗グループリスト
	 */
	public List<TenpoGroupDto> tenpoGroupDelete(Integer tenpoGroupNo){
		//店舗グループDTO取得
		TenpoGroupDto tgDto = this.tenpoGroupDao.selectById(tenpoGroupNo);
		//店舗グループ削除ロジックで再帰的に削除
		return this.tenpoGroupDeleteLogic(tgDto,new ArrayList<TenpoGroupDto>());
	}

	/**
	 * 店舗グループから店舗を外すロジック
	 * @param tgDto
	 * @param officeCd
	 * @return 削除済み店舗グループリスト
	 */
	private List<TenpoGroupDto> tenpoExclusionLogic(TenpoGroupDto tgDto,List<Integer> officeCdList,List<TenpoGroupDto> deletedList){
		//削除対象店舗グループマッピング取得
		List<TenpoGroupMappingDto> delTgmList = this.tenpoGroupMappingDao.selectByTenpoGroupNoOfficeCdList(tgDto.getTenpoGroupNo(), officeCdList);
		//削除対象が存在しなければリターン
		if(delTgmList == null || delTgmList.size() == 0) return deletedList;
		//削除対象店舗グループマッピング削除
		for(TenpoGroupMappingDto delTgmDto : delTgmList)this.tenpoGroupMappingDao.delete(delTgmDto);

		//所属店舗が無くなった場合、店舗グループも削除
		if(this.tenpoGroupMappingDao.selectCntByTenpoGroupNo(tgDto.getTenpoGroupNo()) == 0){
			deletedList = this.tenpoGroupDeleteLogic(tgDto,deletedList);
			//子の店舗グループも削除されるため、処理の続行が不要
			return deletedList;
		}

		//子の店舗グループにも同様の処理を行う
		List<TenpoGroupDto> childList = this.tenpoGroupDao.selectGroupTenpoByTenpoGroup(tgDto.getTenpoGroupNo());
		for(TenpoGroupDto childDto : childList){
			deletedList = this.tenpoExclusionLogic(childDto,officeCdList,deletedList);
		}

		return deletedList;
	}

	/**
	 * 店舗グループ削除ロジック（再帰的に呼び出して子の店舗グループも削除）
	 * @param tgDto
	 * @param cnt
	 * @return 削除済み店舗グループリスト
	 */
	private List<TenpoGroupDto> tenpoGroupDeleteLogic(TenpoGroupDto deleteDto,List<TenpoGroupDto> deletedList){

		//子の店舗グループを取得
		List<TenpoGroupDto> childList = this.tenpoGroupDao.selectGroupTenpoByTenpoGroup(deleteDto.getTenpoGroupNo());

		//子の店舗グループを削除
		for(TenpoGroupDto childDto : childList){
			deletedList = this.tenpoGroupDeleteLogic(childDto,deletedList);
		}

		//削除する店舗に所属しているユーザがいる場合は削除しない
		List<HansokuUserDto> delTenpoUserItems = this.hansokuUserDao.selectTenpoGroupUser(deleteDto.getCompanyCd(),deleteDto.getTenpoGroupNo());
		if(delTenpoUserItems != null && delTenpoUserItems.size() > 0){

			String userNameList = "";
			for(HansokuUserDto dto:delTenpoUserItems){
				userNameList += ("［" + dto.getHaUserName() + "］");
			}
			List<Object> olist = new ArrayList<Object>();
			olist.add(deleteDto.getTenpoGroupName());
			olist.add(userNameList);
			throw new SRuntimeException( "Wapp0016", olist.toArray());
		}

		//削除済みリストに削除する店舗グループを追加
		deletedList.add(deleteDto);
		//店舗グループ削除
		this.tenpoGroupDao.delete(deleteDto);

		return deletedList;

	}

	/**
	 * 単独店舗グループコード取得
	 * @author shimajiri;2010/10/29
	 * @param officeCd
	 * @return
	 */
	public Integer tenpoGroupNo(Integer officeCd,Integer companyCd){
		return this.tenpoGroupMappingDao.selectByOfficeCdTenpoGKbn(officeCd, HmConst.TENPO_GROUP_KBN_ONE ,companyCd);
	}

	/**
	 * 引数の店舗グループで参照できる商品の店舗グループリストを返す
	 * @param companyCd
	 * @param tenpoGroupNo
	 * @return
	 */
	public List<TenpoGroupDto> getFollowers(Integer companyCd, Integer tenpoGroupNo) {

		TenpoGroupDto tgDto = this.tenpoGroupDao.selectById(tenpoGroupNo);

		if (tgDto == null) {
			return null;
		}

		//返り値用店舗グループリスト
		List<TenpoGroupDto> tgList = new ArrayList<TenpoGroupDto>();

		//全店の場合、その店舗グループだけ
		if(HmConst.TENPO_GROUP_KBN_ALL.equals(tgDto.getTenpoGroupKbn())){
			tgList.add(tgDto);
			return tgList;
		}

		//単独店舗の場合、マッピングから
		if(HmConst.TENPO_GROUP_KBN_ONE.equals(tgDto.getTenpoGroupKbn())){
			Integer officeCd = this.getOfficeCdByOneTnpoGroupNo(tenpoGroupNo);
    		tgList = this.tenpoGroupDao.selectByOfficeCd(officeCd);
			return tgList;
		}

		//グループの場合は自分、上位のグループ
		tgList = this.getParentTenpoGroupDtoList(tgDto);

		return tgList;
	}

	/**
	 * 自分、上位の店舗グループリストを取得
	 * @param tenpoGroupDto
	 * @return　
	 */
	public List<TenpoGroupDto> getParentTenpoGroupDtoList( TenpoGroupDto tenpoGroupDto){

		List<TenpoGroupDto> tgList1 = new ArrayList<TenpoGroupDto>();
		tgList1.add(tenpoGroupDto);

		Integer oyaTenpoGroupNo = tenpoGroupDto.getOyaTenpoGroupNo();
		TenpoGroupDto parentTenpoGroupDto = null;

		do {
			parentTenpoGroupDto = this.tenpoGroupDao.selectById(oyaTenpoGroupNo);
			if (parentTenpoGroupDto != null) {
				tgList1.add(parentTenpoGroupDto);
				oyaTenpoGroupNo = parentTenpoGroupDto.getOyaTenpoGroupNo();
			}

		} while(parentTenpoGroupDto != null && parentTenpoGroupDto.getOyaTenpoGroupNo() != null);

		return tgList1;

	}

	/**
	 * 除外店舗名一覧取得処理
	 * @param companyCd 会社コード
	 * @param goodsId 商品ID
	 * @param goodsKbn 商品区分
	 * @return 除外店舗名一覧
	 */
	public List<FormListDto> getExcludeShopNameList(Integer companyCd, String goodsId, String goodsKbn) {
		List<TenpoGroupDto> tgList = this.tenpoGroupDao.selectExcludeShopName(companyCd, goodsId, goodsKbn);
		//フォームリスト生成
		List <FormListDto> tgFormLis = new ArrayList<FormListDto>();
		//店舗リストをフォームリスト型に変換
		for(TenpoGroupDto dto : tgList){
			tgFormLis.add(new FormListDto(dto.getTenpoGroupNameDisp(), dto.getTenpoGroupNo().toString()));
		}
		//フォーム型店舗リストを返す。
		return tgFormLis;
	}


	/**
	 * 店舗グループに所属している店舗の単独店舗グループNOリストを取得する。
	 * @param companyCd 会社コード
	 * @param tenpoGroupNo 店舗グループNO
	 * @return 単独店舗グループNOリスト
	 */
	public List<Integer> getOneTenpoNoList(Integer companyCd, Integer tenpoGroupNo) {
		List<Integer> oneTenpoNoList = this.tenpoGroupDao.selectOneTenpoNoList(companyCd, tenpoGroupNo);
		return oneTenpoNoList;
	}
}
