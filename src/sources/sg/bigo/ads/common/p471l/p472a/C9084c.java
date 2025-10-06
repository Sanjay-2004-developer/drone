package sg.bigo.ads.common.p471l.p472a;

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
import sg.bigo.ads.common.InterfaceC9053e;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.p471l.C9099f;
import sg.bigo.ads.common.p471l.p473b.AbstractC9090c;
import sg.bigo.ads.common.utils.C9126k;

/* renamed from: sg.bigo.ads.common.l.a.c */
/* loaded from: classes4.dex */
public final class C9084c {

    /* renamed from: a */
    final AbstractC9090c f26368a;

    /* renamed from: b */
    URL f26369b;

    /* renamed from: c */
    boolean f26370c;

    /* renamed from: d */
    private final C9083b f26371d;

    /* renamed from: e */
    private final InterfaceC9053e f26372e;

    /* renamed from: f */
    private final URL f26373f;

    /* renamed from: g */
    private int f26374g;

    /* renamed from: h */
    private HttpURLConnection f26375h;

    private C9084c(AbstractC9090c abstractC9090c, URL url, URL url2, C9083b c9083b, InterfaceC9053e interfaceC9053e) {
        this.f26370c = false;
        this.f26368a = abstractC9090c;
        this.f26369b = url;
        this.f26373f = url2;
        this.f26371d = c9083b;
        this.f26372e = interfaceC9053e;
        C9080a.m30531a(0, 3, "HttpRequest", "request, " + abstractC9090c + ", redirectURL= " + url2 + ", content=" + abstractC9090c.mo30577d());
    }

    public C9084c(AbstractC9090c abstractC9090c, C9083b c9083b, InterfaceC9053e interfaceC9053e) {
        this(abstractC9090c, null, null, c9083b, interfaceC9053e);
    }

    /* renamed from: a */
    private URL m30550a(Uri uri) {
        if (uri == null) {
            return null;
        }
        if (this.f26372e == null || !this.f26368a.f26406j) {
            return new URL(uri.toString());
        }
        Uri.Builder buildUpon = Uri.parse(uri.toString()).buildUpon();
        m30551a(buildUpon, "sdk_ver", this.f26372e.mo30376A());
        m30551a(buildUpon, "sdk_vc", "40102");
        m30551a(buildUpon, ImpressionData.IMPRESSION_DATA_KEY_COUNTRY, this.f26372e.mo30398W());
        m30551a(buildUpon, MBridgeConstans.APP_KEY, this.f26372e.mo30402a());
        m30551a(buildUpon, "pkg_ver", this.f26372e.mo30407c());
        StringBuilder sb = new StringBuilder();
        sb.append(this.f26372e.mo30408d());
        m30551a(buildUpon, "pkg_vc", sb.toString());
        m30551a(buildUpon, "os", this.f26372e.mo30413i());
        m30551a(buildUpon, "os_ver", this.f26372e.mo30414j());
        m30551a(buildUpon, "os_lang", this.f26372e.mo30415k());
        m30551a(buildUpon, "vendor", this.f26372e.mo30416l());
        m30551a(buildUpon, "model", this.f26372e.mo30417m());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f26372e.mo30420p());
        m30551a(buildUpon, "dpi", sb2.toString());
        m30551a(buildUpon, "resolution", this.f26372e.mo30419o());
        m30551a(buildUpon, "net", this.f26372e.mo30421q());
        m30551a(buildUpon, "tz", this.f26372e.mo30422r());
        return new URL(buildUpon.build().toString());
    }

    /* renamed from: a */
    private static void m30551a(Uri.Builder builder, String str, String str2) {
        if (builder == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        builder.appendQueryParameter(str, str2);
    }

    /* renamed from: a */
    public final HttpURLConnection m30552a() {
        String str;
        URL url = this.f26373f;
        if (url == null) {
            this.f26368a.m30580a("PreHost");
            T t = this.f26368a.f26402f;
            String mo30536a = t.mo30536a();
            String mo30540e = t.mo30540e();
            String mo30539d = t.mo30539d();
            if (!TextUtils.isEmpty(mo30540e) && !TextUtils.isEmpty(mo30539d) && !TextUtils.equals(mo30540e, mo30539d)) {
                this.f26368a.m30581a("PreHost", mo30540e);
            }
            this.f26368a.mo30583g();
            url = m30550a(Uri.parse(mo30536a));
            this.f26369b = url;
        } else if (url != null && this.f26372e != null && this.f26368a.f26406j) {
            url = m30550a(Uri.parse(url.toString()));
        }
        boolean equalsIgnoreCase = "HTTPS".equalsIgnoreCase(url.getProtocol());
        URLConnection openConnection = url.openConnection();
        this.f26375h = equalsIgnoreCase ? (HttpsURLConnection) openConnection : (HttpURLConnection) openConnection;
        this.f26375h.setInstanceFollowRedirects(false);
        this.f26375h.setDoInput(true);
        this.f26375h.setUseCaches(false);
        this.f26375h.setConnectTimeout((int) this.f26368a.f26404h);
        this.f26375h.setReadTimeout((int) this.f26368a.f26404h);
        this.f26375h.setRequestMethod(this.f26368a.mo30573a());
        Map<String, Set<String>> map = this.f26368a.f26405i;
        if (!map.containsKey(HttpHeaders.CONNECTION)) {
            map.put(HttpHeaders.CONNECTION, new HashSet(Arrays.asList(HttpHeaders.KEEP_ALIVE)));
        }
        Set<String> set = map.get("Range");
        Set<String> set2 = map.get(HttpHeaders.ACCEPT_ENCODING);
        if (C9126k.m30750a(set) && C9126k.m30750a(set2)) {
            this.f26370c = true;
            map.put(HttpHeaders.ACCEPT_ENCODING, new HashSet(Arrays.asList("gzip")));
        }
        try {
            C9083b c9083b = this.f26371d;
            String host = this.f26375h.getURL().getHost();
            str = TextUtils.isEmpty(host) ? "" : c9083b.f26367a.get(host);
        } catch (Exception unused) {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            map.put(HttpHeaders.HOST, new HashSet(Arrays.asList(str)));
        }
        for (Map.Entry<String, Set<String>> entry : map.entrySet()) {
            String key = entry.getKey();
            Set<String> value = entry.getValue();
            if (!TextUtils.isEmpty(key) && !C9126k.m30750a(value)) {
                for (String str2 : value) {
                    if (!TextUtils.isEmpty(str2)) {
                        this.f26375h.addRequestProperty(key, str2);
                    }
                }
            }
        }
        byte[] mo30576c = this.f26368a.mo30576c();
        if (mo30576c != null && mo30576c.length > 0) {
            C9099f mo30575b = this.f26368a.mo30575b();
            if (mo30575b != null) {
                this.f26375h.setRequestProperty("Content-Type", mo30575b.toString());
            }
            this.f26375h.setDoOutput(true);
            this.f26375h.setRequestProperty(HttpHeaders.CONTENT_LENGTH, Long.toString(this.f26368a.mo30578e()));
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(this.f26375h.getOutputStream());
            bufferedOutputStream.write(mo30576c);
            bufferedOutputStream.flush();
            bufferedOutputStream.close();
        }
        return this.f26375h;
    }

    /* renamed from: a */
    public final C9084c m30553a(URL url) {
        C9084c c9084c = new C9084c(this.f26368a, this.f26369b, url, this.f26371d, this.f26372e);
        c9084c.f26374g = this.f26374g + 1;
        return c9084c;
    }

    /* renamed from: b */
    public final boolean m30554b() {
        return this.f26373f != null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.f26373f != null) {
            sb.append("originUrl=");
            sb.append(this.f26368a.m30582f());
            sb.append(", redirectURL=");
            sb.append(this.f26373f);
            sb.append(", redirectCount=");
            sb.append(this.f26374g);
        } else {
            sb.append("requestUrl=");
            sb.append(this.f26368a.m30582f());
        }
        return sb.toString();
    }
}
