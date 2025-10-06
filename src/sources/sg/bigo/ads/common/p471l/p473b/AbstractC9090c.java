package sg.bigo.ads.common.p471l.p473b;

import android.text.TextUtils;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import sg.bigo.ads.common.p456b.C9025a;
import sg.bigo.ads.common.p471l.C9099f;
import sg.bigo.ads.common.p471l.InterfaceC9081a;
import sg.bigo.ads.common.p479q.C9114c;

/* renamed from: sg.bigo.ads.common.l.b.c */
/* loaded from: classes4.dex */
public abstract class AbstractC9090c<T extends InterfaceC9081a> {

    /* renamed from: e */
    public final int f26401e;

    /* renamed from: f */
    public final T f26402f;

    /* renamed from: g */
    public ExecutorService f26403g;

    /* renamed from: h */
    public long f26404h = MBInterstitialActivity.WEB_LOAD_TIME;

    /* renamed from: i */
    public final Map<String, Set<String>> f26405i = new HashMap();

    /* renamed from: j */
    public final boolean f26406j;

    public AbstractC9090c(int i2, T t, boolean z) {
        this.f26401e = i2;
        this.f26402f = t;
        this.f26406j = z;
        m30581a("BIGO-Ad-Request-Id", String.valueOf(i2));
        m30581a("User-Agent", C9114c.m30689c(C9025a.f26104a));
    }

    /* renamed from: b */
    private Set<String> m30579b(String str) {
        Set<String> set = this.f26405i.get(str);
        if (set != null) {
            return set;
        }
        HashSet hashSet = new HashSet();
        this.f26405i.put(str, hashSet);
        return hashSet;
    }

    /* renamed from: a */
    public String mo30573a() {
        return "GET";
    }

    /* renamed from: a */
    public final void m30580a(String str) {
        m30579b(str).clear();
    }

    /* renamed from: a */
    public final void m30581a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        m30579b(str).add(str2);
    }

    /* renamed from: b */
    public C9099f mo30575b() {
        return null;
    }

    /* renamed from: c */
    public byte[] mo30576c() {
        return null;
    }

    /* renamed from: d */
    public String mo30577d() {
        return null;
    }

    /* renamed from: e */
    public int mo30578e() {
        return -1;
    }

    /* renamed from: f */
    public final String m30582f() {
        return this.f26402f.mo30536a();
    }

    /* renamed from: g */
    public void mo30583g() {
    }
}
