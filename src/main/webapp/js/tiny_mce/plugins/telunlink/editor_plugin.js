(function(){
	tinymce.create("tinymce.plugins.TelunlinkPlugin",{
		init:function(ed, url){
	
	    ed.onInit.add(function(ed) {
	        ed.controlManager.setDisabled("telunlink", true);
	    });
	
	    ed.onNodeChange.add(function(ed) {
	
	        var selection = ed.selection.getContent();
	        var disable = true;
	        if (selection) {
	            disable = false;
	        }
	        ed.controlManager.setDisabled("telunlink", disable);
		    	});
		
					ed.addCommand("mceTelunlink",function(){
		
						var se = ed.selection;
		
							// No selection and not in link
						if (se.isCollapsed() && ed.dom.getParent(se.getNode(), 'A')){
							return;
						}
						
						if(se.getNode().toString().match(/tel:/)){
							ed.getDoc().execCommand('unlink', false, null);
						}
	
					});
	
   			ed.addButton("telunlink",{title:"電話番号の削除",cmd:"mceTelunlink",image : url + '/img/tellink_no.gif'});

			},
		getInfo:function(){
						return{longname:"telunlink",author:"",authorurl:"",infourl:"",version:tinymce.majorVersion+"."+tinymce.minorVersion}}});
						tinymce.PluginManager.add("telunlink",tinymce.plugins.TelunlinkPlugin)})();
