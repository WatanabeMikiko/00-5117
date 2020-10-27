(function(){
	tinymce.create("tinymce.plugins.TellinkPlugin",{
		init:function(ed, url){

    ed.onInit.add(function(ed) {
        ed.controlManager.setDisabled("tellink", true);
    });

    ed.onNodeChange.add(function(ed) {

        var selection = ed.selection.getContent();
        var disable = true;
        if (selection) {
            disable = false;
        }
        ed.controlManager.setDisabled("tellink", disable);
    });

			ed.addCommand("mceTellink",function(){

				var se = ed.selection;

				// No selection and not in link
				if (se.isCollapsed() && !ed.dom.getParent(se.getNode(), 'A')){
					return;
				}

				ed.windowManager.open({
					file:url+"/tellink.htm",
					width:300+parseInt(ed.getLang("tellink.delta_width",0)),
					height:150+parseInt(ed.getLang("tellink.delta_height",0)),inline:1},
					{plugin_url:url})

				});

   			ed.addButton("tellink",{title:"電話番号の挿入",cmd:"mceTellink",image : url + '/img/tellink_link.gif'})

				},
		getInfo:function(){
						return{longname:"Tellink",author:"",authorurl:"",infourl:"",version:tinymce.majorVersion+"."+tinymce.minorVersion}}});
						tinymce.PluginManager.add("tellink",tinymce.plugins.TellinkPlugin)})();
