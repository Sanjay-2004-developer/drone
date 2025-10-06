package sg.bigo.ads.common.p471l.p472a;

import android.text.TextUtils;
import com.google.common.net.HttpHeaders;
import com.ironsource.mediationsdk.config.VersionInfo;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import sg.bigo.ads.common.utils.C9123h;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: sg.bigo.ads.common.l.a.d */
/* loaded from: classes4.dex */
public final class C9085d {

    /* renamed from: a */
    final HttpURLConnection f26376a;

    /* renamed from: b */
    final int f26377b;

    /* renamed from: c */
    final C9123h<List<String>> f26378c;

    /* renamed from: d */
    private final C9084c f26379d;

    /* renamed from: e */
    private final String f26380e;

    /* renamed from: f */
    private final boolean f26381f;

    /* renamed from: sg.bigo.ads.common.l.a.d$a */
    public static class a {

        /* renamed from: a */
        public final URL f26382a;

        /* renamed from: b */
        public final String f26383b;

        /* renamed from: c */
        public final int f26384c;

        /* renamed from: d */
        public final String f26385d;

        /* renamed from: e */
        public final int f26386e;

        private a(URL url, String str, int i2, String str2, int i3) {
            this.f26382a = url;
            this.f26383b = str;
            this.f26384c = i2;
            this.f26385d = str2;
            this.f26386e = i3;
        }

        /* synthetic */ a(URL url, String str, int i2, String str2, int i3, byte b2) {
            this(url, str, i2, str2, i3);
        }
    }

    public C9085d(C9084c c9084c) {
        this.f26379d = c9084c;
        HttpURLConnection m30552a = c9084c.m30552a();
        this.f26376a = m30552a;
        this.f26377b = m30552a.getResponseCode();
        this.f26380e = m30552a.getRequestMethod();
        C9123h<List<String>> c9123h = new C9123h<>();
        this.f26378c = c9123h;
        Map<String, List<String>> headerFields = m30552a.getHeaderFields();
        if (headerFields != null) {
            c9123h.m30743a(headerFields);
        }
        boolean equalsIgnoreCase = "gzip".equalsIgnoreCase(m30552a.getContentEncoding());
        this.f26381f = equalsIgnoreCase;
        if (equalsIgnoreCase && c9084c.f26370c) {
            c9123h.m30744b(HttpHeaders.CONTENT_ENCODING);
            c9123h.m30744b(HttpHeaders.CONTENT_LENGTH);
        }
    }

    /* renamed from: a */
    private String m30555a(String str) {
        List<String> m30742a = this.f26378c.m30742a(str);
        int size = m30742a != null ? m30742a.size() : 0;
        String str2 = "";
        while (TextUtils.isEmpty(str2) && size > 0) {
            str2 = m30742a.get(0);
        }
        return str2;
    }

    /* renamed from: a */
    public final InputStream m30556a() {
        InputStream inputStream = this.f26376a.getInputStream();
        return (this.f26381f && this.f26379d.f26370c) ? new GZIPInputStream(inputStream) : inputStream;
    }

    /* renamed from: b */
    public final a m30557b() {
        int i2 = this.f26377b;
        if (i2 == 307 || i2 == 308) {
            String m30555a = m30555a(HttpHeaders.LOCATION);
            if (this.f26380e.equalsIgnoreCase("GET") || this.f26380e.equalsIgnoreCase(VersionInfo.GIT_BRANCH)) {
                return new a(null, m30555a, 0, "", this.f26377b, (byte) 0);
            }
            return new a(null, m30555a, IronSourceError.ERROR_NT_LOAD_NO_FILL, "redirect code(" + this.f26377b + ") is only available for GET or HEAD method, current request method is " + this.f26380e, this.f26377b, (byte) 0);
        }
        switch (i2) {
            case IjkMediaCodecInfo.RANK_SECURE /* 300 */:
            case 301:
            case 302:
            case 303:
                String m30555a2 = m30555a(HttpHeaders.LOCATION);
                if (TextUtils.isEmpty(m30555a2)) {
                    return new a(null, m30555a2, IronSourceError.ERROR_NT_INSTANCE_INIT_TIMEOUT, "empty location.", this.f26377b, (byte) 0);
                }
                try {
                    URL url = new URL(this.f26376a.getURL(), m30555a2);
                    String url2 = url.toString();
                    if (TextUtils.equals(url2, this.f26376a.getURL().toString())) {
                        return new a(url, m30555a2, IronSourceError.ERROR_NT_LOAD_EXCEPTION, "redirect to the same url, location is " + m30555a2 + ", redirectURL is " + url2, this.f26377b, (byte) 0);
                    }
                    URL url3 = this.f26379d.f26369b;
                    if (url3 == null || !TextUtils.equals(url2, url3.toString())) {
                        return new a(url, m30555a2, 0, "", this.f26377b, (byte) 0);
                    }
                    return new a(url, m30555a2, IronSourceError.ERROR_NT_LOAD_PLACEMENT_CAPPED, "redirect to origin url, location is " + m30555a2 + ", redirectURL is " + url2, this.f26377b, (byte) 0);
                } catch (Exception unused) {
                    return new a(null, m30555a2, IronSourceError.ERROR_NT_INSTANCE_LOAD_TIMEOUT, "location->\"" + m30555a2 + "\" is not a network url.", this.f26377b, (byte) 0);
                }
            default:
                return null;
        }
    }
}
