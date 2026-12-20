/* App-only launch screen (the owner's design). Added to the app's copy of index.html by
   scripts/sync-web.sh; the game file itself is not changed. */
(function(){
  var d=document.createElement('div');
  d.setAttribute('style','position:fixed;inset:0;z-index:99999;display:flex;align-items:center;justify-content:center;overflow:hidden;background:linear-gradient(#111930,#0e1426);transition:opacity .5s ease');
  var s=document.createElement('div');
  s.setAttribute('role','img'); s.setAttribute('aria-label','Suite Sequence');
  s.setAttribute('style','flex:none;width:min(115vw,calc(100vh*1125/1864));aspect-ratio:1125/1864;background:url(img/intro.jpg) center/100% 100%;-webkit-mask-image:linear-gradient(transparent,#000 4%,#000 96%,transparent);mask-image:linear-gradient(transparent,#000 4%,#000 96%,transparent)');
  d.appendChild(s);
  function show(){ document.body.appendChild(d);
    setTimeout(function(){ d.style.opacity='0'; d.style.pointerEvents='none'; setTimeout(function(){ d.remove(); },550); },1800); }
  if(document.body) show(); else document.addEventListener('DOMContentLoaded',show);
})();
