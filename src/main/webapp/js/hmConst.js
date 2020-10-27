// サービスコード（メルマガ）
var SERVICE_CD_MM = "1";
// サービスコード（DM作成）
var SERVICE_CD_DM = "2";
// サービスコード（POP作成）
var SERVICE_CD_POP = "3";
// サービスコード（アンケート）
var SERVICE_CD_ENQ = "4";
// サービスコード（ジョイントメール）
var SERVICE_CD_PRO = "5";
// サービスコード（顧客管理）
var SERVICE_CD_KOKYAKU = "6";
//サービスコード（POS）
var SERVICE_CD_POS = "11";
// サービスコード（商品管理）
var SERVICE_CD_GOODS = "14";
//サービスコード（在庫管理）2018/9/24 追加
var SERVICE_CD_INVENTORY = "15";
// サービスコード（POSポータル）
var SERVICE_CD_PORTAL = "17";
// サービスコード（ECサイト）
var SERVICE_CD_EC = "22";
// 勤怠管理
var SERVICE_CD_USER_ATTENDANCE = "30";
//サービスコード（電子カルテ）
var SERVICE_CD_TABLET = "31";
//サービスコード（営業分析）
var SERVICE_CD_ANALYZE = "13";
//サービスコード（出納管理）
var SERVICE_CD_CASHBOOK = "28";
//サービスコード（売上管理）
var SERVICE_CD_SALES = "12";

// 以下コメント部分のサービスは廃案となった 09/03/11 ootsubo
//// サービスコード（商品・サービス管理）
//var SERVICE_CD_SHOUHIN = "7";
//// サービスコード（取引先管理）
//var SERVICE_CD_TORIHIKISAKI = "8";
//// サービスコード（売上管理）
//var SERVICE_CD_URIAGE = "9";
//// サービスコード（分析）
//var SERVICE_CD_BUNSEKI = "10";
//// サービスコード（商品・サービス管理、取引先管理、売上管理を一つにまとめた架空のサービスコード）
//var SERVICE_CD_MARKETING = "marketing";

/**権限設定画面(hmma0010,hmma00105)での処理に必要な値のみ定義**/
// 機能コード（メルマガ-読者グループ）
var FUNC_CD_MM_DOKUSYA = "1";
// 機能コード（ジョイントメール-ジョイントメールの使用）
var FUNC_CD_PRO_USE = "11";
// 機能コード（ジョイントメール-メールグループの追加・編集・削除）
var FUNC_CD_PRO_MG_EDIT = "12";
// 機能コード（顧客管理-基本情報の閲覧）
var FUNC_CD_CSTM_REF = "14";
// 機能コード（顧客管理-削除）
var FUNC_CD_CSTM_DEL = "16";
// 機能コード（顧客管理-顧客データのインポート・エクスポート）
var FUNC_CD_CSTM_INP_EXP = "17";
// 機能コード（顧客管理-住所情報の閲覧）
var FUNC_CD_CSTM_ADDR_REF = "18";
// 機能コード（顧客管理-住所情報の追加）
var FUNC_CD_CSTM_ADDR_ADD = "19";
// 機能コード（顧客管理-住所情報の編集）
var FUNC_CD_CSTM_ADDR_MOD = "20";
// 機能コード（顧客管理-メールアドレスの閲覧）
var FUNC_CD_CSTM_MAIL_REF = "21";
// 機能コード（顧客管理-メールアドレスの追加）
var FUNC_CD_CSTM_MAIL_ADD = "22";
// 機能コード（顧客管理-メールアドレスの編集）
var FUNC_CD_CSTM_MAIL_MOD = "23";
// 機能コード（顧客管理-ポイント項目の編集）
var FUNC_CD_CSTM_POINT = "24";
// 機能コード（顧客管理-ログインパスワード閲覧・編集）
var FUNC_CD_CSTM_LM_PW = "25";
//機能コード（POS-端末利用）
var FUNC_CD_TERMINAL_USE = "24";
// 機能コード（商品管理-閲覧）
var FUNC_CD_GDS_REF = "29";
// 機能コード（商品管理-追加・編集・削除）
var FUNC_CD_GDS_EDIT = "30";
// 機能コード（商品管理-在庫の出入力）
var FUNC_CD_GDS_ZAIKO_INOUT = "31";
// 機能コード（商品管理-棚卸）
var FUNC_CD_GDS_INV = "32";
// 機能コード（商品管理-棚卸承認）
var FUNC_CD_GDS_APR_INV = "33";
// 機能コード（商品管理-入庫承認）
var FUNC_CD_GDS_APR_STK = "34";
// 機能コード (勤怠管理-閲覧)
var FUNC_CD_ATTENDANCE_REF="1";
//機能コード (勤怠管理-編集)
var FUNC_CD_ATTENDANCE_EDIT="2";
//サービス権限コード（営業分析-閲覧）
var FUNC_CD_ANALYZE_READ="28";
//サービス権限コード（営業分析-編集）
var FUNC_CD_ANALYZE_EDIT="29";
//サービス権限コード（出納管理-閲覧）
var FUNC_CD_CASHBOOK_BROWSE="55";
//サービス権限コード（出納管理-編集）
var FUNC_CD_CASHBOOK_EDIT="56";
//サービス権限コード（売上管理--閲覧）
var FUNC_CD_SALES_READ = "27";
//サービス権限コード（売上管理--追加・編集・削除）
var FUNC_CD_SALES_EDIT = "49";
//サービス権限コード（売上管理--売掛入金）
var FUNC_CD_SALES_HP = "50";

// 以下コメント部分のサービスは廃案となった 09/03/11 ootsubo
//// 機能コード（商品・サービス管理-閲覧）
//var FUNC_CD_SHO_REF = "15";
//// 機能コード（商品・サービス管理-追加・編集・削除）
//var FUNC_CD_SHO_EDIT = "16";
//// 機能コード（取引先管理-閲覧）
//var FUNC_CD_TORI_REF = "17";
//// 機能コード（取引先管理-追加・編集・削除）
//var FUNC_CD_TORI_EDIT = "18";
//// 機能コード（売上管理管理-閲覧）
//var FUNC_CD_URI_REF = "20";
//// 機能コード（売上管理管理-追加・編集・削除）
//var FUNC_CD_URI_EDIT = "21";
