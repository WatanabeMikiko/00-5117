package jp.co.groony.hm.web.hmma.hmma090;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;

import org.seasar.dao.NotSingleRowUpdatedRuntimeException;
import org.seasar.framework.exception.SRuntimeException;

import jp.co.groony.hm.HmConst;
import jp.co.groony.hm.dao.KarteSettingDao;
import jp.co.groony.hm.dto.KarteSettingDto;
import jp.co.groony.util.GrDate;

/**
 * 電子カルテ設定
 * @author shirokawa
 */
public class Hmma090F4Logic extends Hmma090Logic {

	/**
	 * カルテ設定DAO
	 */
	public KarteSettingDao karteSettingDao;

	/**
	 * カルテ設定取得
	 */
	public KarteSettingDto selectKarteSetting(Integer companyCd,Integer officeCd){

		return this.karteSettingDao.selectKarteSetting(companyCd, officeCd);

	}

	/**
	 * カルテ種別リスト(select用データ)作成
	 * @return
	 */
	public List<HashMap<String, String>> createListBoxData(Integer companyCd) {

		List<HashMap<String, String>> tmpListBoxItems = new ArrayList<HashMap<String, String>>();

		HashMap<String, String> hashMap;

		hashMap = new HashMap<String, String>();
		hashMap.put("label", "未設定");
		hashMap.put("value", Integer.valueOf(HmConst.KARTE_TYPE_NONE).toString());
		tmpListBoxItems.add(hashMap);

		hashMap = new HashMap<String, String>();
		hashMap.put("label", "理容室／美容室");
		hashMap.put("value", Integer.valueOf(HmConst.KARTE_TYPE_SALON).toString());
		tmpListBoxItems.add(hashMap);

		hashMap = new HashMap<String, String>();
		hashMap.put("label", "エステティックサロン");
		hashMap.put("value", Integer.valueOf(HmConst.KARTE_TYPE_ESTE).toString());
		tmpListBoxItems.add(hashMap);

		hashMap = new HashMap<String, String>();
		hashMap.put("label", "整体・整骨");
		hashMap.put("value", Integer.valueOf(HmConst.KARTE_TYPE_REZEPT).toString());
		tmpListBoxItems.add(hashMap);

		hashMap = new HashMap<String, String>();
		hashMap.put("label", "リラクゼーション");
		hashMap.put("value", Integer.valueOf(HmConst.KARTE_TYPE_RELAX).toString());
		tmpListBoxItems.add(hashMap);

		hashMap = new HashMap<String, String>();
		hashMap.put("label", "ネイル");
		hashMap.put("value", Integer.valueOf(HmConst.KARTE_TYPE_NAIL).toString());
		tmpListBoxItems.add(hashMap);

		hashMap = new HashMap<String, String>();
		hashMap.put("label", "脱毛サロン");
		hashMap.put("value", Integer.valueOf(HmConst.KARTE_TYPE_DATSUMOU).toString());
		tmpListBoxItems.add(hashMap);

		if(HmConst.PARAM_ON.equals(this.hmCommonLogic.getStrParam(companyCd, null, HmConst.PARAM_KARTE_OZAKICLINIC_IMAGE))) {
			hashMap = new HashMap<String, String>();
			hashMap.put("label", "オザキクリニック（※Android版のみ対応）");
			hashMap.put("value", Integer.valueOf(HmConst.KARTE_TYPE_OZAKI_CLINIC).toString());
			tmpListBoxItems.add(hashMap);
		}

		if(HmConst.PARAM_ON.equals(this.hmCommonLogic.getStrParam(companyCd, null, HmConst.PARAM_KARTE_SPRED_IMAGE))) {
			hashMap = new HashMap<String, String>();
			hashMap.put("label", "スプレッド（※Android版のみ対応）");
			hashMap.put("value", Integer.valueOf(HmConst.KARTE_TYPE_SPRED).toString());
			tmpListBoxItems.add(hashMap);
		}

		return tmpListBoxItems;
	}

	/**
	 * カルテ設定設定
	 */
	public int setKarteSetting(final Hmma090F4Page page) throws Exception{

		int cnt;

		//元データが存在しない場合は追加、存在する場合は更新。
		if(page.karteSettingDto.getRegUser() == null){

			KarteSettingDto karteSettingDto = page.karteSettingDto;

			//データ設定
			karteSettingDto.setKarteType(page.karteType);

			karteSettingDto.setRegUser(page.getHansokuUserDto().getHaUserId());
			karteSettingDto.setRegDate(GrDate.getSysTimestamp());
			karteSettingDto.setUpdUser(page.getHansokuUserDto().getHaUserId());
			karteSettingDto.setTimestamp(GrDate.getSysTimestamp());

			//追加
			cnt = this.karteSettingDao.insert(karteSettingDto);
			FacesMessageUtil.addInfoMessage("Iapp1973");

		}else{

			KarteSettingDto karteSettingDto = page.karteSettingDto;

			//データ設定
			karteSettingDto.setKarteType(page.karteType);

			karteSettingDto.setUpdUser(page.getHansokuUserDto().getHaUserId());

			//更新
			try{
				cnt = this.karteSettingDao.update(karteSettingDto);
				FacesMessageUtil.addInfoMessage("Iapp1973");
			}catch (NotSingleRowUpdatedRuntimeException e){
				//排他エラー
				throw new SRuntimeException("Wapp0001");
			}
		}

		return cnt;

	}

}
