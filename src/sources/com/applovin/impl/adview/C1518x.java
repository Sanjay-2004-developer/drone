package com.applovin.impl.adview;

import android.net.Uri;
import android.os.Bundle;
import android.webkit.WebView;
import com.applovin.impl.sdk.C1687ab;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.utils.C1810s;
import java.lang.ref.WeakReference;

/* renamed from: com.applovin.impl.adview.x */
/* loaded from: classes.dex */
public class C1518x extends C1687ab {
    private WeakReference<a> aip;
    private final C1820x logger;

    /* renamed from: com.applovin.impl.adview.x$a */
    public interface a {
        /* renamed from: a */
        void mo6883a(Uri uri, C1517w c1517w);

        /* renamed from: a */
        void mo6884a(C1517w c1517w);

        /* renamed from: a */
        void mo6885a(C1517w c1517w, Bundle bundle);

        /* renamed from: b */
        void mo6886b(Uri uri, C1517w c1517w);

        /* renamed from: b */
        void mo6887b(C1517w c1517w);

        /* renamed from: c */
        void mo6888c(C1517w c1517w);
    }

    public C1518x(C1760n c1760n) {
        this.logger = c1760n.m9105BN();
    }

    /* renamed from: a */
    public void m7095a(WeakReference<a> weakReference) {
        this.aip = weakReference;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        m7094f(webView, str);
        return true;
    }

    /* renamed from: f */
    private void m7094f(WebView webView, String str) {
        if (C1820x.m10022Fn()) {
            this.logger.m10034g("WebViewButtonClient", "Processing click on ad URL \"" + str + "\"");
        }
        if (str == null || !(webView instanceof C1517w)) {
            return;
        }
        C1517w c1517w = (C1517w) webView;
        Uri parse = Uri.parse(str);
        String scheme = parse.getScheme();
        String host = parse.getHost();
        String path = parse.getPath();
        a aVar = this.aip.get();
        if ("applovin".equalsIgnoreCase(scheme) && "com.applovin.sdk".equalsIgnoreCase(host) && aVar != null) {
            if ("/track_click".equals(path)) {
                aVar.mo6884a(c1517w);
                return;
            }
            if ("/close_ad".equals(path)) {
                aVar.mo6887b(c1517w);
                return;
            }
            if ("/skip_ad".equals(path)) {
                aVar.mo6888c(c1517w);
                return;
            }
            if ("/direct_download".equals(path)) {
                aVar.mo6885a(c1517w, C1810s.m9861t(parse));
                return;
            }
            if ("/load_url".equals(path)) {
                aVar.mo6883a(parse, c1517w);
                return;
            }
            if ("/template_error".equals(path)) {
                aVar.mo6886b(parse, c1517w);
                return;
            }
            if (C1820x.m10022Fn()) {
                this.logger.m10035h("WebViewButtonClient", "Unknown URL: " + str);
            }
            if (C1820x.m10022Fn()) {
                this.logger.m10035h("WebViewButtonClient", "Path: " + path);
            }
        }
    }
}
