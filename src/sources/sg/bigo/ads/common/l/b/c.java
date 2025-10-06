package sg.bigo.ads.common.l.b;

import android.text.TextUtils;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import sg.bigo.ads.common.l.a;
import sg.bigo.ads.common.l.f;

/* loaded from: classes4.dex */
public abstract class c<T extends sg.bigo.ads.common.l.a> {

    /* renamed from: e, reason: collision with root package name */
    public final int f18629e;

    /* renamed from: f, reason: collision with root package name */
    public final T f18630f;

    /* renamed from: g, reason: collision with root package name */
    public ExecutorService f18631g;

    /* renamed from: h, reason: collision with root package name */
    public long f18632h = MBInterstitialActivity.WEB_LOAD_TIME;

    /* renamed from: i, reason: collision with root package name */
    public final Map<String, Set<String>> f18633i = new HashMap();

    /* renamed from: j, reason: collision with root package name */
    public final boolean f18634j;

    public c(int i2, T t, boolean z) {
        this.f18629e = i2;
        this.f18630f = t;
        this.f18634j = z;
        a("BIGO-Ad-Request-Id", String.valueOf(i2));
        a("User-Agent", sg.bigo.ads.common.q.c.c(sg.bigo.ads.common.b.a.f18332a));
    }

    private Set<String> b(String str) {
        Set<String> set = this.f18633i.get(str);
        if (set != null) {
            return set;
        }
        HashSet hashSet = new HashSet();
        this.f18633i.put(str, hashSet);
        return hashSet;
    }

    public String a() {
        return "GET";
    }

    public final void a(String str) {
        b(str).clear();
    }

    public final void a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        b(str).add(str2);
    }

    public f b() {
        return null;
    }

    public byte[] c() {
        return null;
    }

    public String d() {
        return null;
    }

    public int e() {
        return -1;
    }

    public final String f() {
        return this.f18630f.a();
    }

    public void g() {
    }
}
