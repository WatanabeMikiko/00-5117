/*----------------------------------------------*/
/* 入力内容評価												　				*/
/*----------------------------------------------*/
/**
 * 必須入力チェック
 * requiredValidation　→　hm_validator_required
 */
var hm_validator_required = function( val ) {
	
	if( val == null || val == '' ) {
			return false;
	}
	
	return true;
}

/**
 * 文字列のサイズチェック
 * lengthValidation　→　hm_validator_length
 */
var hm_validator_length = function( val, size ) {
	
	if( val != null || val != '' ) {
		if( val.length > size ) {
			return false;
		}
	}
	
	return true;
}

/**
 * 数値のチェック
 * isNumeric　→　hm_validator_isNumeric
 */
function hm_validator_isNumeric( num ) {
  if( num.match(/[^0-9]/g) ) {
      return false;
  }
  return true;
}

/**
 * 数値の範囲チェック
 * isNumericSize　→　hm_validator_isNumericSize
 */
function hm_validator_isNumericSize( num, min, max ) {
  if( num < min || num >= max ) {
      return false;
  }
  return true;
}
