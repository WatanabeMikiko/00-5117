package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.GyousyaDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;
import org.seasar.dao.annotation.tiger.Sql;
import org.seasar.dao.annotation.tiger.SqlFile;

@S2Dao(bean=GyousyaDto.class)
public interface GyousyaDao {

	/**
	 * @return
	 */
	public List<GyousyaDto> selectAll();

	@Arguments("gyousya_cd")
	public GyousyaDto selectById(String gyousyaCd);
	
//	/**
//	 * 業者名検索数
//	 * @param gySyaMai
//	 * @return
//	 */
//	@SqlFile
//	@Arguments( "gySyaMei" )
//	public int cntByGySyaMei( String gySyaMei );
//	
//	/**
//	 * 業者名による検索
//	 * @param sortType
//	 * @param GrSyaMei
//	 * @param dispCntFrom
//	 * @param dispCnt
//	 * @return
//	 */
//	 @Sql(
//				"SELECT " +
//					"gy.gy_post_no1 AS gy_post_no, " +
//					"GET_ADDRESS( gy.gy_add_cd, gy.gy_address1, gy.gy_address2, gy.gy_address3 ) AS gy_address ," +
//					"gy.gy_tel1 AS gy_tel, " +
//					"* " +
//				"FROM " + 
//					"gyousya gy " +
//				"WHERE " +
//					"gy.gy_sya_mei LIKE '%' || /*grSyaMei*/'' || '%' " +
//					"OR " +
//					"gy.gy_furigana LIKE '%' || /*grSyaMei*/'' || '%' " +
//				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GY_SYAMEI_ASC */ ORDER BY gy.gy_sya_mei ASC, gy.gyousya_cd ASC/*END*/" +
//				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GY_SYAMEI_DESC*/ ORDER BY gy.gy_sya_mei DESC, gy.gyousya_cd DESC/*END*/" +
//				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GY_ADDRESS_ASC */ ORDER BY gy_address ASC, gy.gyousya_cd ASC/*END*/" +
//				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GY_ADDRESS_DESC*/ ORDER BY gy_address DESC, gy.gyousya_cd DESC/*END*/" +
//				"/*IF sortType==null*/ ORDER BY gy.gy_kashira ASC, gy.gy_furigana ASC, gy.gyousya_cd ASC/*END*/" +
//				" OFFSET /*dispCntFrom*/ LIMIT /*dispCnt*/ "
//				)
//	@Arguments( { "sortType", "grSyaMei", "dispCntFrom", "dispCnt"} )
//	public List<GyousyaDto> selectByGySyaMei( String sortType, String grSyaMei, int dispCntFrom, int dispCnt );
//	
//		/**
//		 * 複数条件による検索（データ件数取得）
//		 * @param gyAddCd
//		 * @param gyGyousyuCd
//		 * @return
//		 */
//		@SqlFile
//		@Arguments( {"gyAddCd","gyGyousyuCd"} )
//		public int selectCntByMultiple( String gyAddCd, String gyGyousyuCd );
//		
//		/**
//		 * 複数条件による検索
//		 * @param sortType
//		 * @param gyAddCd
//		 * @param gyGyousyuCd
//		 * @param dispCntFrom
//		 * @param dispCnt
//		 * @return
//		 */
//		@Sql (
//				"SELECT " +
//					"gy.gy_post_no1 AS gy_post_no, " +
//					"GET_ADDRESS( gy.gy_add_cd, gy.gy_address1, gy.gy_address2, gy.gy_address3 ) AS gy_address ," +
//					"gy.gy_tel1 AS gy_tel, " +
//					"* " +
//				"FROM " + 
//					"gyousya gy " +
//				"/*BEGIN*/ " +
//				"WHERE " +
//					"/*IF gyAddCd!=null*/AND gy.gy_add_cd = /*gyAddCd*/1/*END*/ " +
//					"/*IF gyGyousyuCd!=null*/AND gy.gy_gyousyu_cd = /*gyGyousyuCd*/1/*END*/ " +
//				"/*END*/ " +
//				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GY_SYAMEI_ASC */ ORDER BY gy.gy_sya_mei ASC, gy.gyousya_cd ASC/*END*/" +
//				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GY_SYAMEI_DESC*/ ORDER BY gy.gy_sya_mei DESC, gy.gyousya_cd DESC/*END*/" +
//				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GY_ADDRESS_ASC */ ORDER BY gy_address ASC, gy.gyousya_cd ASC/*END*/" +
//				"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GY_ADDRESS_DESC*/ ORDER BY gy_address DESC, gy.gyousya_cd DESC/*END*/" +
//				"/*IF sortType==null*/ ORDER BY gy.gy_kashira ASC, gy.gy_furigana ASC, gy.gyousya_cd ASC/*END*/" +
//				" OFFSET /*dispCntFrom*/ LIMIT /*dispCnt*/ "
//				)
//		@Arguments( { "sortType", "gyAddCd","gyGyousyuCd", "dispCntFrom", "dispCnt"} )
//		public List<GyousyaDto> selectByMultiple( String sortType, String gyAddCd, String gyGyousyuCd, int dispCntFrom, int dispCnt );
//		
//		/**
//		 * 頭文字による検索（データ件数取得）
//		 * @param kashiraMoji
//		 * @return
//		 */
//		@SqlFile
//		@Arguments("kashiraMoji")
//		public int selectCntByKashiraMoji( String kashiraMoji );
//		
//		/**
//		 * 頭文字による検索
//		 * @param sortType
//		 * @param kashiraMoji
//		 * @param dispCntFrom
//		 * @param dispCnt
//		 * @return
//		 */
//		@Sql (
//				"SELECT " +
//					"gy.gy_post_no1 AS gy_post_no, " +
//					"GET_ADDRESS( gy.gy_add_cd, gy.gy_address1, gy.gy_address2, gy.gy_address3 ) AS gy_address ," +
//					"gy.gy_tel1 AS gy_tel, " +
//					"* " +
//				"FROM " + 
//					"gyousya gy " +
//				"WHERE " +
//					"gy.gy_kashira ~ /*kashiraMoji*/'お' " +
//					"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GY_SYAMEI_ASC */ ORDER BY gy.gy_sya_mei ASC, gy.gyousya_cd ASC/*END*/" +
//					"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GY_SYAMEI_DESC*/ ORDER BY gy.gy_sya_mei DESC, gy.gyousya_cd DESC/*END*/" +
//					"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GY_ADDRESS_ASC */ ORDER BY gy_address ASC, gy.gyousya_cd ASC/*END*/" +
//					"/*IF sortType==@jp.co.groony.hm.HmConst@SORT_GY_ADDRESS_DESC*/ ORDER BY gy_address DESC, gy.gyousya_cd DESC/*END*/" +
//					"/*IF sortType==null*/ ORDER BY gy.gy_kashira ASC, gy.gy_furigana ASC, gy.gyousya_cd ASC/*END*/" +
//					" OFFSET /*dispCntFrom*/ LIMIT /*dispCnt*/ "
//				)
//		@Arguments( { "sortType", "kashiraMoji", "dispCntFrom", "dispCnt"} )
//		public List<GyousyaDto> selectByKashiraMoji( String sortType, String kashiraMoji, int dispCntFrom, int dispCnt );

		
	/**
	 * 検索キー項目によるデータ件数取得
	 * @return
	 */
	@SqlFile
	@Arguments( {"skey"})
	public int selCntBySchKey(GyousyaSKey skey);
	
	/**
	 * 検索キー項目によるページデータ検索
	 * @author matuda
	 * @return
	 */
	@SqlFile
	@Arguments( { "skey", "sortType", "dispCntFrom", "dispCnt" })
	public List<GyousyaDto> selPageBySchKey(GyousyaSKey skey, String sortType, int dispCntFrom, int dispCnt);

		
		
	/**
	 * 業者名での検索(業者名チェック)
	 * @param gySyaMei
	 * @return
	 */
	@Arguments("gy_sya_mei")
	public List<GyousyaDto> chkGySyaMei(String gySyaMei);
	
	/**
	 * 主キーによる業者情報表示用データ取得
	 * @param gyousyaCd
	 * @return
	 */
	@SqlFile
	@Arguments( "gyousyaCd")
	public GyousyaDto dispGyousyaById( String gyousyaCd );
		
		
	/**
	 * @param dto
	 * @return
	 */
	public int insert(GyousyaDto dto);
	
	/**
	 * @param dto
	 * @return
	 */
	public int update(GyousyaDto dto);
	
	/**
	 * @param dto
	 * @return
	 */
	public int delete(GyousyaDto dto);

	/**
	 * 業者コードシーケンスを取得する
	 * @return gyousya_cd
	 */
	@Sql( "SELECT NEXTVAL('gyousya_gyousya_cd_seq') AS seq")
	public Integer getNextvalCompanyCdSeq();
	
	
}
