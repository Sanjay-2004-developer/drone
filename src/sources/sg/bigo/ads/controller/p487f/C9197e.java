package sg.bigo.ads.controller.p487f;

import android.os.SystemClock;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.BigoAdSdk;
import sg.bigo.ads.C8923a;
import sg.bigo.ads.common.InterfaceC9053e;
import sg.bigo.ads.common.p456b.C9025a;
import sg.bigo.ads.common.p456b.C9027c;
import sg.bigo.ads.common.p465f.C9060c;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.utils.C9132q;
import sg.bigo.ads.controller.InterfaceC9185d;
import sg.bigo.ads.controller.p481a.C9148b;
import sg.bigo.ads.controller.p483b.C9160c;
import sg.bigo.ads.controller.p483b.C9163f;
import sg.bigo.ads.controller.p490i.C9213h;
import sg.bigo.ads.core.p498d.C9252a;

/* renamed from: sg.bigo.ads.controller.f.e */
/* loaded from: classes4.dex */
public final class C9197e implements InterfaceC9185d<String, Object> {

    /* renamed from: a */
    final InterfaceC9053e f26995a;

    /* renamed from: b */
    final C9160c f26996b;

    /* renamed from: c */
    final C9163f f26997c;

    /* renamed from: g */
    int f27001g;

    /* renamed from: h */
    private final C9148b f27002h;

    /* renamed from: k */
    private int f27005k;

    /* renamed from: d */
    long f26998d = -1;

    /* renamed from: e */
    boolean f26999e = false;

    /* renamed from: i */
    private final List<b> f27003i = new ArrayList();

    /* renamed from: j */
    private final AtomicReference<C9213h> f27004j = new AtomicReference<>();

    /* renamed from: f */
    final AtomicInteger f27000f = new AtomicInteger(0);

    /* renamed from: sg.bigo.ads.controller.f.e$a */
    public interface a {
        /* renamed from: a */
        void mo30911a(int i2);

        /* renamed from: a */
        void mo30912a(int i2, int i3, String str);
    }

    /* renamed from: sg.bigo.ads.controller.f.e$b */
    static class b implements a {

        /* renamed from: a */
        private final String f27014a;

        /* renamed from: b */
        private final a f27015b;

        public b(String str, a aVar) {
            this.f27014a = str;
            this.f27015b = aVar;
            if (C9195c.m30916a().f26974b.compareAndSet(-1, 0)) {
                C9080a.m30531a(0, 3, "ConfigInitProcessor", "reinit config and set status.");
            }
        }

        @Override // sg.bigo.ads.controller.p487f.C9197e.a
        /* renamed from: a */
        public final void mo30911a(int i2) {
            C9195c.m30916a().m30919b();
            a aVar = this.f27015b;
            if (aVar != null) {
                aVar.mo30911a(i2);
            }
        }

        @Override // sg.bigo.ads.controller.p487f.C9197e.a
        /* renamed from: a */
        public final void mo30912a(int i2, int i3, String str) {
            C9195c m30916a = C9195c.m30916a();
            String str2 = this.f27014a;
            if (1101 == i3 || 1105 == i3) {
                Map map = m30916a.f26973a;
                if (map == null) {
                    map = new ConcurrentHashMap();
                    m30916a.f26973a = map;
                }
                if (str2 != null && C9195c.m30917a(map, str2)) {
                    map.put(str2, Long.valueOf(SystemClock.elapsedRealtime()));
                }
                if (m30916a.f26974b.compareAndSet(0, -1)) {
                    C9080a.m30532a(0, "ConfigInitProcessor", "Failed to init config and set status.");
                }
            }
            a aVar = this.f27015b;
            if (aVar != null) {
                aVar.mo30912a(i2, i3, str);
            }
        }
    }

    public C9197e(C9160c c9160c, C9163f c9163f, InterfaceC9053e interfaceC9053e, C9148b c9148b) {
        this.f26995a = interfaceC9053e;
        this.f26996b = c9160c;
        this.f26997c = c9163f;
        this.f27002h = c9148b;
    }

    /* renamed from: a */
    private void m30920a(int i2, int i3) {
        if (this.f27004j.get() != null) {
            return;
        }
        this.f27004j.set(new C9213h(this.f26995a, this.f27002h, C9160c.m30875u(), this));
        this.f27001g = i2;
        this.f26998d = SystemClock.elapsedRealtime();
        this.f26999e = C9027c.m30256c();
        this.f27000f.incrementAndGet();
        this.f27005k = i3;
        String mo30402a = this.f26995a.mo30402a();
        if (C9132q.m30789a((CharSequence) mo30402a)) {
            a2(IronSourceConstants.RV_API_SHOW_CALLED, "App Id cannot be null.");
        } else if (C9195c.m30916a().m30918a(mo30402a)) {
            this.f27004j.get().m30976b();
        } else {
            a2(IronSourceConstants.RV_API_HAS_AVAILABILITY_TRUE, "App id unmatched before.");
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m30921a(C9197e c9197e) {
        c9197e.f27004j.set(null);
        Iterator<b> it = c9197e.f27003i.iterator();
        while (it.hasNext()) {
            it.next().mo30911a(c9197e.f27005k);
        }
        c9197e.f27003i.clear();
    }

    @Override // sg.bigo.ads.controller.InterfaceC9185d
    /* renamed from: a */
    public final void mo29674a(final int i2, final int i3, final int i4, final String str, Object obj) {
        C9060c.m30439a(3, new Runnable() { // from class: sg.bigo.ads.controller.f.e.2
            @Override // java.lang.Runnable
            public final void run() {
                C9197e c9197e;
                int i5;
                C9080a.m30532a(0, "GlobalConfig", "request error, seq=" + i2 + ", error=" + i3 + ", message=" + str);
                StringBuilder sb = new StringBuilder("Error from server: ");
                sb.append(str);
                String sb2 = sb.toString();
                if (i4 == -9) {
                    c9197e = C9197e.this;
                    i5 = 1105;
                } else {
                    c9197e = C9197e.this;
                    i5 = 1104;
                }
                c9197e.a2(i5, sb2);
                C9252a.m31119a(SystemClock.elapsedRealtime() - C9197e.this.f26998d, i3, i4, str, C9197e.this.f27001g, C9197e.this.f26999e, C9197e.this.f27000f.get(), C9197e.this.f26995a == null ? null : C9197e.this.f26995a.mo30401Z());
            }
        });
    }

    @Override // sg.bigo.ads.controller.InterfaceC9185d
    /* renamed from: a */
    public final /* synthetic */ void mo29675a(final int i2, String str) {
        final String str2 = str;
        C9060c.m30439a(3, new Runnable() { // from class: sg.bigo.ads.controller.f.e.1
            @Override // java.lang.Runnable
            public final void run() {
                C9080a.m30531a(0, 3, "GlobalConfig", "request success, seq=" + i2 + ", result=" + str2);
                try {
                    boolean D = C9197e.this.f26996b.m30879D();
                    JSONObject jSONObject = new JSONObject(str2);
                    JSONObject optJSONObject = jSONObject.optJSONObject("global");
                    JSONArray optJSONArray = jSONObject.optJSONArray("slots");
                    if (optJSONObject != null && optJSONArray != null) {
                        C9197e.this.f26996b.m30880g(optJSONObject);
                        C9197e.this.f26996b.m30263q();
                        C9197e.this.f26997c.m30890a(optJSONArray);
                        C9197e.this.f26997c.m30263q();
                        if (C9025a.f26104a != null) {
                            C8923a m29430a = BigoAdSdk.m29430a(C9025a.f26104a);
                            m29430a.f25153a = C9197e.this.f26995a.mo30402a();
                            m29430a.m30263q();
                        }
                        C9197e.m30921a(C9197e.this);
                        C9252a.m31121a(C9197e.this.f26996b.mo29989c(), SystemClock.elapsedRealtime() - C9197e.this.f26998d, D, C9197e.this.f27001g, C9197e.this.f26999e, C9197e.this.f27000f.getAndSet(0), C9197e.this.f26995a == null ? null : C9197e.this.f26995a.mo30401Z());
                        C9200h.m30930a().m30931a(C9197e.this.f26996b.m30887y());
                        return;
                    }
                    C9197e.this.a2(IronSourceConstants.RV_API_HAS_AVAILABILITY_FALSE, "Missing `global` or `slots` params.");
                    C9252a.m31119a(SystemClock.elapsedRealtime() - C9197e.this.f26998d, IronSourceConstants.RV_API_HAS_AVAILABILITY_FALSE, 10002, "Missing `global` or `slots` params.", C9197e.this.f27001g, C9197e.this.f26999e, C9197e.this.f27000f.get(), C9197e.this.f26995a == null ? null : C9197e.this.f26995a.mo30401Z());
                } catch (JSONException unused) {
                    C9197e.this.a2(1103, "Failed to parse global config.");
                    C9252a.m31119a(SystemClock.elapsedRealtime() - C9197e.this.f26998d, 1103, 10002, "Failed to parse global config.", C9197e.this.f27001g, C9197e.this.f26999e, C9197e.this.f27000f.get(), C9197e.this.f26995a != null ? C9197e.this.f26995a.mo30401Z() : null);
                }
            }
        });
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    final void a2(int i2, String str) {
        this.f27004j.set(null);
        if (this.f27003i.isEmpty()) {
            return;
        }
        this.f27003i.remove(0).mo30912a(this.f27005k, i2, str);
        if (this.f27003i.isEmpty()) {
            return;
        }
        m30920a(this.f27001g, this.f27005k);
    }

    /* renamed from: a */
    public final void m30922a(a aVar, int i2) {
        b bVar = new b(this.f26995a.mo30402a(), aVar);
        int s2 = this.f26996b.m30882s();
        if (s2 != 2) {
            if (s2 == 3) {
                this.f27003i.add(bVar);
                m30920a(i2, s2);
                return;
            } else if (s2 == 4) {
                bVar.mo30911a(s2);
                m30920a(i2, s2);
                return;
            } else if (s2 != 5) {
                return;
            }
        }
        bVar.mo30911a(s2);
    }
}
