package com.athargames.suitesequence;

import android.content.res.AssetManager;
import android.net.Uri;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.getcapacitor.Bridge;
import com.getcapacitor.BridgeWebViewClient;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

/**
 * The game loads PeerJS from unpkg. Inside the app this request is answered from a bundled
 * copy in assets/public, so the game starts without internet. The game HTML itself is not modified.
 * Every other request goes through Capacitor's normal handling.
 */
public class OfflineAssetsWebViewClient extends BridgeWebViewClient {

    private final AssetManager assets;

    public OfflineAssetsWebViewClient(Bridge bridge, AssetManager assets) {
        super(bridge);
        this.assets = assets;
    }

    @Override
    public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
        Uri url = request.getUrl();
        String host = url.getHost();
        String path = url.getPath() == null ? "" : url.getPath();

        if ("unpkg.com".equals(host) && path.startsWith("/peerjs@") && path.endsWith("/peerjs.min.js")) {
            WebResourceResponse r = asset("public/vendor/peerjs.min.js", "application/javascript");
            if (r != null) return r;
        }
        return super.shouldInterceptRequest(view, request);
    }

    private WebResourceResponse asset(String name, String mime) {
        try {
            InputStream in = assets.open(name);
            Map<String, String> headers = new HashMap<>();
            headers.put("Access-Control-Allow-Origin", "*");
            headers.put("Cache-Control", "no-cache");
            return new WebResourceResponse(mime, "utf-8", 200, "OK", headers, in);
        } catch (IOException e) {
            return null; // fall back to the network
        }
    }
}
