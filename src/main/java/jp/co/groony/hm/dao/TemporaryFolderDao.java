/**
 * 
 */
package jp.co.groony.hm.dao;

import java.util.List;

import jp.co.groony.hm.dto.TemporaryFolderDto;

import org.seasar.dao.annotation.tiger.Arguments;
import org.seasar.dao.annotation.tiger.S2Dao;

/**
 * 一時フォルダDao
 * @author shirokawa
 *
 */
@S2Dao(bean=TemporaryFolderDto.class)
public interface TemporaryFolderDao {

	/**
	 * @return
	 */
	public List<TemporaryFolderDto> selectAll();

	/**
	 * @param folderPath
	 * @return
	 */
	@Arguments("folder_path")
	public TemporaryFolderDto selectById(String folderPath);

	/**
	 * @param temporaryFolderDto
	 * @return
	 */
	public int insert(TemporaryFolderDto temporaryFolderDto);

	/**
	 * @param temporaryFolderDto
	 * @return
	 */
	public int update(TemporaryFolderDto temporaryFolderDto);

	/**
	 * @param temporaryFolderDto
	 * @return
	 */
	public int delete(TemporaryFolderDto temporaryFolderDto);

}
