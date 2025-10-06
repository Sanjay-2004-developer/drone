package sg.bigo.ads.common.l.a;

import android.net.Uri;
import android.text.TextUtils;
import com.google.common.net.HttpHeaders;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.mbridge.msdk.MBridgeConstans;
import java.io.BufferedOutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javax.net.ssl.HttpsURLConnection;
import sg.bigo.ads.common.l.f;
import sg.bigo.ads.common.utils.k;

/* loaded from: classes4.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    final sg.bigo.ads.common.l.b.c f18596a;

    /* renamed from: b, reason: collision with root package name */
    URL f18597b;

    /* renamed from: c, reason: collision with root package name */
    boolean f18598c;

    /* renamed from: d, reason: collision with root package name */
    private final b f18599d;

    /* renamed from: e, reason: collision with root package name */
    private final sg.bigo.ads.common.e f18600e;

    /* renamed from: f, reason: collision with root package name */
    private final URL f18601f;

    /* renamed from: g, reason: collision with root package name */
    private int f18602g;

    /* renamed from: h, reason: collision with root package name */
    private HttpURLConnection f18603h;

    private c(sg.bigo.ads.common.l.b.c cVar, URL url, URL url2, b bVar, sg.bigo.ads.common.e eVar) {
        this.f18598c = false;
        this.f18596a = cVar;
        this.f18597b = url;
        this.f18601f = url2;
        this.f18599d = bVar;
        this.f18600e = eVar;
        sg.bigo.ads.common.k.a.a(0, 3, "HttpRequest", "request, " + cVar + ", redirectURL= " + url2 + ", content=" + cVar.d());
    }

    public c(sg.bigo.ads.common.l.b.c cVar, b bVar, sg.bigo.ads.common.e eVar) {
        this(cVar, null, null, bVar, eVar);
    }

    private URL a(Uri uri) {
        if (uri == null) {
            return null;
        }
        if (this.f18600e == null || !this.f18596a.f18634j) {
            return new URL(uri.toString());
        }
        Uri.Builder buildUpon = Uri.parse(uri.toString()).buildUpon();
        a(buildUpon, "sdk_ver", this.f18600e.A());
        a(buildUpon, "sdk_vc", "40102");
        a(buildUpon, ImpressionData.IMPRESSION_DATA_KEY_COUNTRY, this.f18600e.W());
        a(buildUpon, MBridgeConstans.APP_KEY, this.f18600e.a());
        a(buildUpon, "pkg_ver", this.f18600e.c());
        StringBuilder sb = new StringBuilder();
        sb.append(this.f18600e.d());
        a(buildUpon, "pkg_vc", sb.toString());
        a(buildUpon, "os", this.f18600e.i());
        a(buildUpon, "os_ver", this.f18600e.j());
        a(buildUpon, "os_lang", this.f18600e.k());
        a(buildUpon, "vendor", this.f18600e.l());
        a(buildUpon, "model", this.f18600e.m());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f18600e.p());
        a(buildUpon, "dpi", sb2.toString());
        a(buildUpon, "resolution", this.f18600e.o());
        a(buildUpon, "net", this.f18600e.q());
        a(buildUpon, "tz", this.f18600e.r());
        return new URL(buildUpon.build().toString());
    }

    private static void a(Uri.Builder builder, String str, String str2) {
        if (builder == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        builder.appendQueryParameter(str, str2);
    }

    public final HttpURLConnection a() {
        String str;
        URL url = this.f18601f;
        if (url == null) {
            this.f18596a.a("PreHost");
            T t = this.f18596a.f18630f;
            String a2 = t.a();
            String e2 = t.e();
            String d2 = t.d();
            if (!TextUtils.isEmpty(e2) && !TextUtils.isEmpty(d2) && !TextUtils.equals(e2, d2)) {
                this.f18596a.a("PreHost", e2);
            }
            this.f18596a.g();
            url = a(Uri.parse(a2));
            this.f18597b = url;
        } else if (url != null && this.f18600e != null && this.f18596a.f18634j) {
            url = a(Uri.parse(url.toString()));
        }
        boolean equalsIgnoreCase = "HTTPS".equalsIgnoreCase(url.getProtocol());
        URLConnection openConnection = url.openConnection();
        this.f18603h = equalsIgnoreCase ? (HttpsURLConnection) openConnection : (HttpURLConnection) openConnection;
        this.f18603h.setInstanceFollowRedirects(false);
        this.f18603h.setDoInput(true);
        this.f18603h.setUseCaches(false);
        this.f18603h.setConnectTimeout((int) this.f18596a.f18632h);
        this.f18603h.setReadTimeout((int) this.f18596a.f18632h);
        this.f18603h.setRequestMethod(this.f18596a.a());
        Map<String, Set<String>> map = this.f18596a.f18633i;
        if (!map.containsKey(HttpHeaders.CONNECTION)) {
            map.put(HttpHeaders.CONNECTION, new HashSet(Arrays.asList(HttpHeaders.KEEP_ALIVE)));
        }
        Set<String> set = map.get("Range");
        Set<String> set2 = map.get(HttpHeaders.ACCEPT_ENCODING);
        if (k.a(set) && k.a(set2)) {
            this.f18598c = true;
            map.put(HttpHeaders.ACCEPT_ENCODING, new HashSet(Arrays.asList("gzip")));
        }
        try {
            b bVar = this.f18599d;
            String host = this.f18603h.getURL().getHost();
            str = TextUtils.isEmpty(host) ? "" : bVar.f18595a.get(host);
        } catch (Exception unused) {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            map.put(HttpHeaders.HOST, new HashSet(Arrays.asList(str)));
        }
        for (Map.Entry<String, Set<String>> entry : map.entrySet()) {
            String key = entry.getKey();
            Set<String> value = entry.getValue();
            if (!TextUtils.isEmpty(key) && !k.a(value)) {
                for (String str2 : value) {
                    if (!TextUtils.isEmpty(str2)) {
                        this.f18603h.addRequestProperty(key, str2);
                    }
                }
            }
        }
        byte[] c2 = this.f18596a.c();
        if (c2 != null && c2.length > 0) {
            f b2 = this.f18596a.b();
            if (b2 != null) {
                this.f18603h.setRequestProperty("Content-Type", b2.toString());
            }
            this.f18603h.setDoOutput(true);
            this.f18603h.setRequestProperty(HttpHeaders.CONTENT_LENGTH, Long.toString(this.f18596a.e()));
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(this.f18603h.getOutputStream());
            bufferedOutputStream.write(c2);
            bufferedOutputStream.flush();
            bufferedOutputStream.close();
        }
        return this.f18603h;
    }

    public final c a(URL url) {
        c cVar = new c(this.f18596a, this.f18597b, url, this.f18599d, this.f18600e);
        cVar.f18602g = this.f18602g + 1;
        return cVar;
    }

    public final boolean b() {
        return this.f18601f != null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.f18601f != null) {
            sb.append("originUrl=");
            sb.append(this.f18596a.f());
            sb.append(", redirectURL=");
            sb.append(this.f18601f);
            sb.append(", redirectCount=");
            sb.append(this.f18602g);
        } else {
            sb.append("requestUrl=");
            sb.append(this.f18596a.f());
        }
        return sb.toString();
    }
}
