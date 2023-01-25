if [ $HOSTNAME = "rh111.power-k.jp" ]; then
    $JAVA_HOME/bin/java -verbose:gc -XX:+PrintClassHistogram -Xloggc:/data/www/default/pk_logs/hm-hmtl-log/gc.log -XX:MaxPermSize=2048M -Xmx1024M -Xms1024M -Xmn512M -classpath $HM_CLASS_ROOT:$HM_COMMON_CLASSPATH jp.co.groony.hm.batch.dynamic.HmDTaskControler jp/co/groony/hm/batch/dynamic/dTaskApp.dicon
elif [ $HOSTNAME = "pa3111.power-k.jp" ]; then
    $JAVA_HOME/bin/java -verbose:gc -XX:+PrintClassHistogram -Xloggc:/data/www/default/pk_logs/hm-hmtl-log/gc.log -XX:MaxPermSize=2048M -Xmx1024M -Xms1024M -Xmn512M -classpath $HM_CLASS_ROOT:$HM_COMMON_CLASSPATH jp.co.groony.hm.batch.dynamic.HmDTaskControler jp/co/groony/hm/batch/dynamic/dTaskApp.dicon
elif [ $HOSTNAME = "padev1011.develop.groony.jp" ]; then
    $JAVA_HOME/bin/java -verbose:gc -XX:+PrintClassHistogram -Xloggc:/data/www/default/pk_logs/hm-hmtl-log/gc.log -XX:MaxPermSize=2048M -Xmx1024M -Xms1024M -Xmn512M -classpath $HM_CLASS_ROOT:$HM_COMMON_CLASSPATH jp.co.groony.hm.batch.dynamic.HmDTaskControler jp/co/groony/hm/batch/dynamic/dTaskApp.dicon
else
    $JAVA_HOME/bin/java -verbose:gc -XX:+PrintClassHistogram -Xloggc:/data/www/default/pk_logs/hm-hmtl-log/gc.log -XX:MaxPermSize=768M -Xmx512M -Xms512M -Xmn334M -classpath $HM_CLASS_ROOT:$HM_COMMON_CLASSPATH jp.co.groony.hm.batch.dynamic.HmDTaskControler jp/co/groony/hm/batch/dynamic/dTaskApp.dicon
fi
