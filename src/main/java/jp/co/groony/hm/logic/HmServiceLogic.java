/**
 *
 */
package jp.co.groony.hm.logic;

import java.util.ArrayList;
import java.util.List;

import jp.co.groony.hm.dao.KounyuServiceDao;
import jp.co.groony.hm.dao.ServiceDao;
import jp.co.groony.hm.dao.TodoListDao;
import jp.co.groony.hm.dto.FormListDto;
import jp.co.groony.hm.dto.KounyuServiceDto;
import jp.co.groony.hm.dto.ServiceDto;

/**
 * サービスに関する共通ロジック
 * @author ootsubo
 *
 */
public class HmServiceLogic {
	/**
	 * サービステーブル共通DAO
	 */
	public ServiceDao serviceDao;

	/**
	 * 購入サービス共通DAO
	 */
	public KounyuServiceDao kounyuServiceDao;

	/**
	 * ToDoリストDAO
	 */
	public TodoListDao todoListDao;

	/**
	 * サービス情報取得
	 */
	public ServiceDto selServiceById(final String serviceCd){

		return this.serviceDao.selectById(serviceCd);
	}

	/**
	 * サービスアプリケーションリスト取得
	 *
	 * @return アプリリスト
	 */
	public List<FormListDto> getServiceList() {

		List<ServiceDto> list = this.serviceDao.selectAll();

		//フォーム用リスト生成
		ArrayList<FormListDto> formList = new ArrayList<FormListDto>();

		for( ServiceDto dto : (List<ServiceDto>) list ) {

			final FormListDto fldto = new FormListDto(dto.getServiceName(), dto.getServiceCd());
			formList.add(fldto);
		}

		return formList;
	}

	/**
	 * 購入サービス情報取得（PKEY）
	 */
	public KounyuServiceDto selKonyuServiceById(final Integer companyCd, final String serviceCd){

		return this.kounyuServiceDao.selectById(companyCd, serviceCd);
	}

	/**
	 * ログインユーザー用ToDoリスト件数を取得する
	 *
	 */
	public Integer getToDoListCnt(Integer companyCd, String haUserId, Boolean dispHPBSyncErr){

		//ToDoリスト件数取得
		Integer toDoListCnt = this.todoListDao.getToDoListCount(companyCd, haUserId, false, dispHPBSyncErr);

		return toDoListCnt ;
	}

}
