function aaa () { 
                       
       var calObj = new YAHOO.widget.Calendar("calObj","calendarContainer");  
       calObj.cfg.setProperty("MONTHS_SHORT", ["1月", "2月", "3月", "4月", "5月", "6月", "7月", "8月", "9月", "10月", "11月", "12月"]); 
       calObj.cfg.setProperty("MONTHS_LONG", ["1月", "2月", "3月", "4月", "5月", "6月", "7月", "8月", "9月", "10月", "11月", "12月"]); 
       calObj.cfg.setProperty("WEEKDAYS_1CHAR", ["日", "月", "火", "水", "木", "金", "土"]); 
       calObj.cfg.setProperty("WEEKDAYS_SHORT", ["日", "月", "火", "水", "木", "金", "土"]); 
       calObj.cfg.setProperty("WEEKDAYS_MEDIUM",["日", "月", "火", "水", "木", "金", "土"]); 
       calObj.cfg.setProperty("WEEKDAYS_LONG", ["日曜日", "月曜日", "火曜日", "水曜日", "木曜日", "金曜日", "土曜日"]); 
       calObj.cfg.setProperty("MY_YEAR_POSITION", 1);
       calObj.cfg.setProperty("MY_MONTH_POSITION", 2);
       calObj.cfg.setProperty("MDY_YEAR_POSITION", 1);
       calObj.cfg.setProperty("MDY_MONTH_POSITION", 2);
       calObj.cfg.setProperty("MDY_DAY_POSITION", 3);
       calObj.selectEvent.subscribe(checkDate, calObj, true);
       calObj.render(); 
}
                
function checkDate(type,args,obj,inputId){
       var d = args.toString().split(",");
       YAHOO.util.Dom.get(inputId).value = d[0]+"/"+d[1]+"/"+d[2];
}