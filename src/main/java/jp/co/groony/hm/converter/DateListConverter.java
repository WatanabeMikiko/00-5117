package jp.co.groony.hm.converter;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import org.seasar.teeda.extension.annotation.convert.Converter;

/**
 * 日付のリスト3つからデータを回収して設定するコンバーターのアノテーション
 *  コンバーターはTDateListConverter
 * ※リストに値は設定しません
 * yearId,monthId,dayIdは必須です
 * @author shirokawa
 */
@Retention(RetentionPolicy.RUNTIME)
@Target( { ElementType.FIELD, ElementType.METHOD })
@Converter("TDateListConverter")
public @interface DateListConverter {
	int threshold() default 71;
	String type() default "";
	String dateStyle() default "";
	String localeAsString() default "";
	String pattern() default "";
	String timeStyle() default "";
	String target() default "";
	String objectMessageId() default "";
	String stringMessageId() default "";
	String yearId();
	String monthId();
	String dayId();
}
