package ru.ooofirst.mystamp;
import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.content.ActivityNotFoundException;
import android.net.Uri;
import android.webkit.*;
import android.widget.Toast;
import android.view.View;
import android.view.WindowInsets;
public class MainActivity extends Activity {
 private WebView web;
 @Override public void onCreate(Bundle state) {
  super.onCreate(state);
  web = new WebView(this);
  web.setBackgroundColor(0xfff5fce9);
  setContentView(web);
  web.setOnApplyWindowInsetsListener((v,insets)-> { v.setPadding(insets.getSystemWindowInsetLeft(),insets.getSystemWindowInsetTop(),insets.getSystemWindowInsetRight(),insets.getSystemWindowInsetBottom()); return insets; });
  WebSettings s=web.getSettings(); s.setJavaScriptEnabled(true); s.setDomStorageEnabled(true); s.setAllowFileAccess(true); s.setAllowContentAccess(false); s.setAllowFileAccessFromFileURLs(false); s.setAllowUniversalAccessFromFileURLs(false); s.setSupportMultipleWindows(false); s.setMixedContentMode(WebSettings.MIXED_CONTENT_NEVER_ALLOW);
  web.setWebViewClient(new WebViewClient(){ @Override public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest r){ return navigate(r.getUrl()); } @Override public boolean shouldOverrideUrlLoading(WebView v,String url){return navigate(Uri.parse(url));} });
  if(state==null || web.restoreState(state)==null) web.loadUrl("file:///android_asset/index.html");
 }
 private boolean navigate(Uri uri){
  if("file".equals(uri.getScheme()) && "/android_asset/index.html".equals(uri.getPath())) return false;
  if("https".equals(uri.getScheme()) && ("t.me".equals(uri.getHost()) || "xn--80aaaaa2a9aikdxn.xn--p1ai".equals(uri.getHost()))) {
   try {startActivity(new Intent(Intent.ACTION_VIEW,uri));} catch(ActivityNotFoundException e){Toast.makeText(this,"Нет приложения для открытия ссылки",Toast.LENGTH_LONG).show();}
  } return true;
 }
 @Override protected void onSaveInstanceState(Bundle out){web.saveState(out);super.onSaveInstanceState(out);}
 @Override public void onBackPressed(){if(web.canGoBack())web.goBack();else super.onBackPressed();}
}
