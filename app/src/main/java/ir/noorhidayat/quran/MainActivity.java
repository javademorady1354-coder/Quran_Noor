package ir.noorhidayat.quran;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class MainActivity extends Activity {
    private WebView webView;
    public class AppBridge {
        @JavascriptInterface
        public int getVersionCode() {
            try { return getPackageManager().getPackageInfo(getPackageName(), 0).versionCode; }
            catch (Exception e) { return 4; }
        }
        @JavascriptInterface
        public void openUpdatePage(String url) {
            try {
                Uri uri = Uri.parse(url);
                if ("https".equals(uri.getScheme())) runOnUiThread(() -> startActivity(new Intent(Intent.ACTION_VIEW, uri)));
            } catch (Exception ignored) { }
        }
    }
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        webView = new WebView(this);
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(true);
        settings.setAllowContentAccess(true);
        webView.addJavascriptInterface(new AppBridge(), "AndroidApp");
        webView.setWebViewClient(new WebViewClient());
        webView.setBackgroundColor(0xFF101820);
        webView.loadUrl("file:///android_asset/index.html");
        setContentView(webView);
    }
    @Override
    public void onBackPressed() {
        if (webView != null && webView.canGoBack()) webView.goBack();
        else super.onBackPressed();
    }
}
