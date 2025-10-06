package sg.bigo.ads.core.mraid;

import android.net.Uri;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.ByteArrayInputStream;
import java.util.Locale;
import sg.bigo.ads.core.p509h.AbstractC9305d;

/* renamed from: sg.bigo.ads.core.mraid.k */
/* loaded from: classes4.dex */
public class C9323k extends AbstractC9305d {

    /* renamed from: a */
    private static final String f27758a = "javascript:" + C9318f.f27712a;

    @Override // sg.bigo.ads.core.p509h.AbstractC9305d
    /* renamed from: a */
    public void mo29866a(RenderProcessGoneDetail renderProcessGoneDetail) {
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        return "mraid.js".equals(Uri.parse(str.toLowerCase(Locale.US)).getLastPathSegment()) ? new WebResourceResponse("text/javascript", C7963C.UTF8_NAME, new ByteArrayInputStream(f27758a.getBytes())) : super.shouldInterceptRequest(webView, str);
    }
}
