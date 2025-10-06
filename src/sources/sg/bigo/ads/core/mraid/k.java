package sg.bigo.ads.core.mraid;

import android.net.Uri;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.ByteArrayInputStream;
import java.util.Locale;

/* loaded from: classes4.dex */
public class k extends sg.bigo.ads.core.h.d {

    /* renamed from: a, reason: collision with root package name */
    private static final String f19872a = "javascript:" + f.f19826a;

    @Override // sg.bigo.ads.core.h.d
    public void a(RenderProcessGoneDetail renderProcessGoneDetail) {
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        return "mraid.js".equals(Uri.parse(str.toLowerCase(Locale.US)).getLastPathSegment()) ? new WebResourceResponse("text/javascript", C.UTF8_NAME, new ByteArrayInputStream(f19872a.getBytes())) : super.shouldInterceptRequest(webView, str);
    }
}
