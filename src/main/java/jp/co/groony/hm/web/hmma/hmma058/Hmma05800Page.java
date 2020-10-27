/**
 * 
 */
package jp.co.groony.hm.web.hmma.hmma058;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.faces.internal.FacesMessageUtil;
import javax.mail.MessagingException;

import jp.co.groony.hm.dto.TodoInfoDto;

import org.seasar.teeda.extension.annotation.scope.SubapplicationScope;

/**
 * ToDoガジェット
 * @author ootsubo
 *
 */
public class Hmma05800Page extends Hmma058Page {

/*----------------------------------------------*/
/* 定数		    								*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* メンバ変数									*/
/*----------------------------------------------*/
	/**
	 * 画面ロジック
	 */
	public transient Hmma05800Logic hmma05800Logic;
	
/*----------------------------------------------*/
/* 表示項目 									*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* 一覧表示項目 								*/
/*----------------------------------------------*/
	/**
	 * ToDo情報リスト インデックス
	 */
	public int todoInfoIndex;
	
	/**
	 * ToDo情報リスト
	 */
	@SubapplicationScope
	public List<TodoInfoDto> todoInfoItems;
	
	/**
	 * 選択フラグ
	 */
	public boolean selectedFlg;
	
	/**
	 * 処理区分（名称）
	 */
	public String tiDisposeKbnStr;
	
	/**
	 * 本文
	 */
	public String tiTextLimitcut;
	
/*----------------------------------------------*/
/* 制御項目 									*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* ページ遷移操作情報							*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* 保持項目										*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* メソッド 									*/
/*----------------------------------------------*/
	/**
	 * 初期処理
	 * @return
	 */
	public Class initialize() throws Exception, IOException, MessagingException {
		
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		return null;
	}
	
	/**
	 * 描画前処理
	 * @return
	 */
	public Class prerender() throws Exception {
		
		// たまに取れないときがあるのでセッションオブジェクトの再設定
		this.setSessionObjects();
		
		// 不要なメッセージを消去
		this.clearMessages();
		
		// 画面に表示する情報を取得
		this.settingDispData();
		
		return null;
	}
	
	/**
	 * 画面に表示する情報を取得
	 *
	 */
	private void settingDispData() {
		
		// ToDo情報一覧取得
		this.todoInfoItems = 
			this.hmma05800Logic.getToDoInfoList( this );
	}
	
	/**
	 * [未処理に変更する]ボタン押下時処理
	 *
	 */
	public void doUpdDisposeYet() {
		
		this.doUpdDispose( false );
	}
	
	/**
	 * [処理済みに変更する]ボタン押下時処理
	 *
	 */
	public void doUpdDisposeAlready() {
		
		this.doUpdDispose( true );
	}
	
	/**
	 * 処理区分変更処理
	 *
	 */
	public void doUpdDispose( final boolean disposeKbn ) {
		
		int cnt = this.hmma05800Logic.updateDisposeKbn( this.todoInfoItems, disposeKbn );
		List<Object> olist = new ArrayList<Object>();
		olist.add(cnt);
		FacesMessageUtil.addInfoMessage( "Iapp0002", olist.toArray() );
	}
	
	/**
	 * 削除ボタン押下時処理
	 *
	 */
	public void doDelTodo() {
		
		int cnt = this.hmma05800Logic.deleteToDoInfo( this.todoInfoItems );
		List<Object> olist = new ArrayList<Object>();
		olist.add(cnt);
		FacesMessageUtil.addInfoMessage( "Iapp0001", olist.toArray() );
	}

/*----------------------------------------------*/
/* ページ遷移メソッド							*/
/*----------------------------------------------*/

/*----------------------------------------------*/
/* ダイナミックプロパティ						*/
/*----------------------------------------------*/
	
/*----------------------------------------------*/
/* プロパティ								　　*/
/*----------------------------------------------*/	
	/**
	 * HMMA用のレイアウトHTML指定
	 * @return
	 */
	public String getLayout(){
		
		return null;
	}
}
