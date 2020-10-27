package jp.co.groony.hm.dao;

import jp.co.groony.hm.dto.DeviceInfoDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;

/**
* デバイス情報dao
* @author sekihara
*/
@S2Dao(bean = DeviceInfoDto.class)
public interface DeviceInfoDao {

	/**
	 * 全件検索
	 * @return
	 */
	public DeviceInfoDto[] selectAll();

	/**
	 * 主キーによる検索
	 * @param companyCd
	 * @param infoType
	 * @param idString
	 * @param idNumber
	 * @param deviceUuid
	 * @return
	 */
	@Arguments({ "company_cd", "info_type", "id_string", "id_number", "device_uuid" })
	public DeviceInfoDto selectById(Integer companyCd, String infoType, String idString, Integer idNumber,
			String deviceUuid);

	/**
	 * 登録
	 * @param dto
	 * @return
	 */
	public int insert(DeviceInfoDto deviceInfoDto);

	/**
	 * 更新
	 * @param dto
	 * @return
	 */
	public int update(DeviceInfoDto deviceInfoDto);

	/**
	 * 削除
	 * @param dto
	 * @return
	 */
	public int delete(DeviceInfoDto deviceInfoDto);

	/**
	 * デバイス情報取得<BR/>
	 * <BR/>
	 *
	 * @param companyCd		会社コード
	 * @param token	トークン
	 * @return
	 *
	 */
	@Sql("select * from device_info where company_cd = /*companyCd*/ AND device_token = /*token*/")
	@Arguments({ "companyCd", "token" })
	public DeviceInfoDto selectByCompanyCdToken(Integer companyCd, String token);
	
	/**
	 * デバイス情報取得<BR/>
	 * <BR/>
	 *
	 * @param companyCd		会社コード
	 * @param userId	　　識別子(文字)
	 * @param deviceuuid　 デバイスUUID	
	 * @return
	 *
	 */
	@Sql("select * from device_info where company_cd = /*companyCd*/ AND id_string = /*userId*/ AND device_uuid = /*deviceuuid*/")
	@Arguments({ "companyCd","userId", "deviceuuid" })
	public DeviceInfoDto selectByCompanyCdDeviceuuid(Integer companyCd, String userId, String deviceuuid);
	
	/**
	 * デバイス情報件数取得
	 * @param companyCd
	 * @param deviceUuid
	 * @return
	 */
	@Sql(
			"SELECT " +
				"count(1) " +
			"FROM " +
				"device_info " +
			"WHERE " +
				"company_cd = /*companyCd*/ AND device_uuid = /*deviceUuid*/ AND id_string = /*userId*/"
			)
	@Arguments( {"companyCd","deviceUuid","userId"})
	public int selectCntByid(Integer companyCd, String deviceUuid, String userId);

	/**
	 * デバイス情報の更新
	 * @param companyCd
	 * @param deviceUuid
	 * @param deviceOsType
	 * @param deviceOsVersion
	 * @param deviceName
	 * @param appVersion
	 * @param pushObjectIdn
	 * @param updUser
	 * @return
	 */
	@Sql("UPDATE device_info SET device_os_type=/*deviceOsType*/, " +
			"device_os_version = /*deviceOsVersion*/, " +
			"device_name = /*deviceName*/ , " +
			"app_version = /*appVersion*/ , " +
			"push_object_id  =/*pushObjectId*/, " +
			"upd_user = /*updUser*/, " +
			"upd_date = CURRENT_TIMESTAMP " +
			"WHERE device_uuid = /*deviceUuid*/ AND company_cd = /*companyCd*/"
			)
	@Arguments({ "companyCd", "deviceUuid", "deviceOsType", "deviceOsVersion", "deviceName", "appVersion",
					"pushObjectId", "updUser" })
	public int updateDeviceInfo(Integer companyCd, String deviceUuid, String deviceOsType,
					String deviceOsVersion, String deviceName, String appVersion, String pushObjectId, String updUser);

	/**
	 * デバイストークンの更新(メンバーログイン)
	 * @param companyCd
	 * @param deviceUuid
	 * @param userId
	 * @param updUser
	 * @param deviceToken
	 * @return
	 */
	@Sql("UPDATE device_info SET device_token=/*deviceToken*/, " +
			"upd_user = /*updUser*/, " +
			"upd_date = CURRENT_TIMESTAMP " +
			"WHERE company_cd = /*companyCd*/ AND device_uuid = /*deviceUuid*/ AND id_string = /*userId*/ ")
	@Arguments({ "companyCd","deviceUuid", "userId", "updUser", "deviceToken" })
	public int updateMembarLoginDeviceToken(Integer companyCd, String deviceUuid, String userId, String updUser, String deviceToken);

	/**
	 * ユーザIDをキーにデバイス情報を削除
	 * @param companyCd
	 * @param haUserId
	 */
	@Sql(
		"DELETE FROM device_info \r\n" + 
		"WHERE company_cd = /*companyCd*/327 \r\n" + 
		"AND info_type = '1' --社内アプリ \r\n" + 
		"AND id_string = /*haUserId*/'kakuta3'"
		)
	@Arguments({ "companyCd","haUserId" })
	public void deleteByHaUserId(Integer companyCd, String haUserId);

}
