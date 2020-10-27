/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma090;

import jp.co.groony.hm.dao.SupplierDao;
import jp.co.groony.hm.dto.HansokuUserDto;
import jp.co.groony.hm.dto.SupplierDto;
import jp.co.groony.util.GrDate;

/**
 * 仕入先追加ロジック
 * @author shirokawa
 */
public class Hmma09091Logic extends Hmma090Logic {

/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	
	/**
	 * 仕入先Dao
	 */
	public SupplierDao supplierDao;
	
/*----------------------------------------------*/
/* メソッド										*/
/*----------------------------------------------*/
	
	/**
	 * 仕入先インサート
	 * @param hansokuUserDto
	 * @param supplierName
	 * @param supplierTel
	 * @param supplierFax
	 * @param supplierMailAddress
	 * @param supplierAddress
	 * @return
	 */
	public int insert(HansokuUserDto hansokuUserDto, String supplierName,String supplierNameKana,String supplierTel,String supplierFax,String supplierMailAddress,String supplierAddress){
		
		SupplierDto sDto = new SupplierDto();
		sDto.setCompanyCd(hansokuUserDto.getCompanyCd());
		sDto.setSupplierName(supplierName);
		sDto.setSupplierNameKana(supplierNameKana);
		sDto.setSupplierTel(supplierTel);
		sDto.setSupplierFax(supplierFax);
		sDto.setSupplierMailAddress(supplierMailAddress);
		sDto.setSupplierAddress(supplierAddress);
		sDto.setRegUser(hansokuUserDto.getHaUserId());
		sDto.setRegDate(GrDate.getSysTimestamp());
		sDto.setUpdUser(hansokuUserDto.getHaUserId());
		sDto.setTimestamp(GrDate.getSysTimestamp());
		
		return this.supplierDao.insert(sDto);
	}
	
}
