package com.elmarsinley.app;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.*;
import java.util.Collections;
import java.io.ByteArrayInputStream;
public class MainActivity extends Activity{
 WebView w;
 protected void onCreate(Bundle b){
  super.onCreate(b);
  w=new WebView(this);
  WebSettings s=w.getSettings();
  s.setJavaScriptEnabled(true); s.setDomStorageEnabled(true); s.setMediaPlaybackRequiresUserGesture(false);
  w.setWebChromeClient(new WebChromeClient());
  w.setWebViewClient(new WebViewClient(){
   public WebResourceResponse shouldInterceptRequest(WebView v,WebResourceRequest r){
    if(!"app.local".equals(r.getUrl().getHost())) return null;
    String p=r.getUrl().getPath().substring(1);
    if(p.isEmpty()||p.endsWith("/")) p+="index.html";
    String ext=p.substring(p.lastIndexOf('.')+1).toLowerCase();
    String m=MimeTypeMap.getSingleton().getMimeTypeFromExtension(ext);
    if(ext.equals("js")||ext.equals("mjs")) m="text/javascript";
    if(ext.equals("json")) m="application/json";
    if(ext.equals("wasm")) m="application/wasm";
    try{return new WebResourceResponse(m,null,getAssets().open("www/"+p));}
    catch(Exception e){return new WebResourceResponse("text/plain",null,404,"Not Found",Collections.<String,String>emptyMap(),new ByteArrayInputStream(new byte[0]));}
   }
  });
  setContentView(w);
  w.loadUrl("https://app.local/index.html");
 }
 public void onBackPressed(){ if(w.canGoBack()) w.goBack(); else super.onBackPressed(); }
}