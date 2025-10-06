package sg.bigo.ads.common.l.a;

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
import sg.bigo.ads.common.utils.h;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes4.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    final HttpURLConnection f18604a;

    /* renamed from: b, reason: collision with root package name */
    final int f18605b;

    /* renamed from: c, reason: collision with root package name */
    final h<List<String>> f18606c;

    /* renamed from: d, reason: collision with root package name */
    private final c f18607d;

    /* renamed from: e, reason: collision with root package name */
    private final String f18608e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f18609f;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final URL f18610a;

        /* renamed from: b, reason: collision with root package name */
        public final String f18611b;

        /* renamed from: c, reason: collision with root package name */
        public final int f18612c;

        /* renamed from: d, reason: collision with root package name */
        public final String f18613d;

        /* renamed from: e, reason: collision with root package name */
        public final int f18614e;

        private a(URL url, String str, int i2, String str2, int i3) {
            this.f18610a = url;
            this.f18611b = str;
            this.f18612c = i2;
            this.f18613d = str2;
            this.f18614e = i3;
        }

        /* synthetic */ a(URL url, String str, int i2, String str2, int i3, byte b2) {
            this(url, str, i2, str2, i3);
        }
    }

    public d(c cVar) {
        this.f18607d = cVar;
        HttpURLConnection a2 = cVar.a();
        this.f18604a = a2;
        this.f18605b = a2.getResponseCode();
        this.f18608e = a2.getRequestMethod();
        h<List<String>> hVar = new h<>();
        this.f18606c = hVar;
        Map<String, List<String>> headerFields = a2.getHeaderFields();
        if (headerFields != null) {
            hVar.a(headerFields);
        }
        boolean equalsIgnoreCase = "gzip".equalsIgnoreCase(a2.getContentEncoding());
        this.f18609f = equalsIgnoreCase;
        if (equalsIgnoreCase && cVar.f18598c) {
            hVar.b(HttpHeaders.CONTENT_ENCODING);
            hVar.b(HttpHeaders.CONTENT_LENGTH);
        }
    }

    private String a(String str) {
        List<String> a2 = this.f18606c.a(str);
        int size = a2 != null ? a2.size() : 0;
        String str2 = "";
        while (TextUtils.isEmpty(str2) && size > 0) {
            str2 = a2.get(0);
        }
        return str2;
    }

    public final InputStream a() {
        InputStream inputStream = this.f18604a.getInputStream();
        return (this.f18609f && this.f18607d.f18598c) ? new GZIPInputStream(inputStream) : inputStream;
    }

    public final a b() {
        int i2 = this.f18605b;
        if (i2 == 307 || i2 == 308) {
            String a2 = a(HttpHeaders.LOCATION);
            if (this.f18608e.equalsIgnoreCase("GET") || this.f18608e.equalsIgnoreCase(VersionInfo.GIT_BRANCH)) {
                return new a(null, a2, 0, "", this.f18605b, (byte) 0);
            }
            return new a(null, a2, IronSourceError.ERROR_NT_LOAD_NO_FILL, "redirect code(" + this.f18605b + ") is only available for GET or HEAD method, current request method is " + this.f18608e, this.f18605b, (byte) 0);
        }
        switch (i2) {
            case IjkMediaCodecInfo.RANK_SECURE /* 300 */:
            case 301:
            case 302:
            case 303:
                String a3 = a(HttpHeaders.LOCATION);
                if (TextUtils.isEmpty(a3)) {
                    return new a(null, a3, IronSourceError.ERROR_NT_INSTANCE_INIT_TIMEOUT, "empty location.", this.f18605b, (byte) 0);
                }
                try {
                    URL url = new URL(this.f18604a.getURL(), a3);
                    String url2 = url.toString();
                    if (TextUtils.equals(url2, this.f18604a.getURL().toString())) {
                        return new a(url, a3, IronSourceError.ERROR_NT_LOAD_EXCEPTION, "redirect to the same url, location is " + a3 + ", redirectURL is " + url2, this.f18605b, (byte) 0);
                    }
                    URL url3 = this.f18607d.f18597b;
                    if (url3 == null || !TextUtils.equals(url2, url3.toString())) {
                        return new a(url, a3, 0, "", this.f18605b, (byte) 0);
                    }
                    return new a(url, a3, IronSourceError.ERROR_NT_LOAD_PLACEMENT_CAPPED, "redirect to origin url, location is " + a3 + ", redirectURL is " + url2, this.f18605b, (byte) 0);
                } catch (Exception unused) {
                    return new a(null, a3, IronSourceError.ERROR_NT_INSTANCE_LOAD_TIMEOUT, "location->\"" + a3 + "\" is not a network url.", this.f18605b, (byte) 0);
                }
            default:
                return null;
        }
    }
}
