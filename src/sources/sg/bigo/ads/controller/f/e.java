package sg.bigo.ads.controller.f;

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
import sg.bigo.ads.common.utils.q;

/* loaded from: classes4.dex */
public final class e implements sg.bigo.ads.controller.d<String, Object> {

    /* renamed from: a, reason: collision with root package name */
    final sg.bigo.ads.common.e f19131a;

    /* renamed from: b, reason: collision with root package name */
    final sg.bigo.ads.controller.b.c f19132b;

    /* renamed from: c, reason: collision with root package name */
    final sg.bigo.ads.controller.b.f f19133c;

    /* renamed from: g, reason: collision with root package name */
    int f19137g;

    /* renamed from: h, reason: collision with root package name */
    private final sg.bigo.ads.controller.a.b f19138h;

    /* renamed from: k, reason: collision with root package name */
    private int f19141k;

    /* renamed from: d, reason: collision with root package name */
    long f19134d = -1;

    /* renamed from: e, reason: collision with root package name */
    boolean f19135e = false;

    /* renamed from: i, reason: collision with root package name */
    private final List<b> f19139i = new ArrayList();

    /* renamed from: j, reason: collision with root package name */
    private final AtomicReference<sg.bigo.ads.controller.i.h> f19140j = new AtomicReference<>();

    /* renamed from: f, reason: collision with root package name */
    final AtomicInteger f19136f = new AtomicInteger(0);

    public interface a {
        void a(int i2);

        void a(int i2, int i3, String str);
    }

    static class b implements a {

        /* renamed from: a, reason: collision with root package name */
        private final String f19150a;

        /* renamed from: b, reason: collision with root package name */
        private final a f19151b;

        public b(String str, a aVar) {
            this.f19150a = str;
            this.f19151b = aVar;
            if (c.a().f19111b.compareAndSet(-1, 0)) {
                sg.bigo.ads.common.k.a.a(0, 3, "ConfigInitProcessor", "reinit config and set status.");
            }
        }

        @Override // sg.bigo.ads.controller.f.e.a
        public final void a(int i2) {
            c.a().b();
            a aVar = this.f19151b;
            if (aVar != null) {
                aVar.a(i2);
            }
        }

        @Override // sg.bigo.ads.controller.f.e.a
        public final void a(int i2, int i3, String str) {
            c a2 = c.a();
            String str2 = this.f19150a;
            if (1101 == i3 || 1105 == i3) {
                Map map = a2.f19110a;
                if (map == null) {
                    map = new ConcurrentHashMap();
                    a2.f19110a = map;
                }
                if (str2 != null && c.a(map, str2)) {
                    map.put(str2, Long.valueOf(SystemClock.elapsedRealtime()));
                }
                if (a2.f19111b.compareAndSet(0, -1)) {
                    sg.bigo.ads.common.k.a.a(0, "ConfigInitProcessor", "Failed to init config and set status.");
                }
            }
            a aVar = this.f19151b;
            if (aVar != null) {
                aVar.a(i2, i3, str);
            }
        }
    }

    public e(sg.bigo.ads.controller.b.c cVar, sg.bigo.ads.controller.b.f fVar, sg.bigo.ads.common.e eVar, sg.bigo.ads.controller.a.b bVar) {
        this.f19131a = eVar;
        this.f19132b = cVar;
        this.f19133c = fVar;
        this.f19138h = bVar;
    }

    private void a(int i2, int i3) {
        if (this.f19140j.get() != null) {
            return;
        }
        this.f19140j.set(new sg.bigo.ads.controller.i.h(this.f19131a, this.f19138h, sg.bigo.ads.controller.b.c.u(), this));
        this.f19137g = i2;
        this.f19134d = SystemClock.elapsedRealtime();
        this.f19135e = sg.bigo.ads.common.b.c.c();
        this.f19136f.incrementAndGet();
        this.f19141k = i3;
        String a2 = this.f19131a.a();
        if (q.a((CharSequence) a2)) {
            a2(IronSourceConstants.RV_API_SHOW_CALLED, "App Id cannot be null.");
        } else if (c.a().a(a2)) {
            this.f19140j.get().b();
        } else {
            a2(IronSourceConstants.RV_API_HAS_AVAILABILITY_TRUE, "App id unmatched before.");
        }
    }

    static /* synthetic */ void a(e eVar) {
        eVar.f19140j.set(null);
        Iterator<b> it = eVar.f19139i.iterator();
        while (it.hasNext()) {
            it.next().a(eVar.f19141k);
        }
        eVar.f19139i.clear();
    }

    @Override // sg.bigo.ads.controller.d
    public final void a(final int i2, final int i3, final int i4, final String str, Object obj) {
        sg.bigo.ads.common.f.c.a(3, new Runnable() { // from class: sg.bigo.ads.controller.f.e.2
            @Override // java.lang.Runnable
            public final void run() {
                e eVar;
                int i5;
                sg.bigo.ads.common.k.a.a(0, "GlobalConfig", "request error, seq=" + i2 + ", error=" + i3 + ", message=" + str);
                StringBuilder sb = new StringBuilder("Error from server: ");
                sb.append(str);
                String sb2 = sb.toString();
                if (i4 == -9) {
                    eVar = e.this;
                    i5 = 1105;
                } else {
                    eVar = e.this;
                    i5 = 1104;
                }
                eVar.a2(i5, sb2);
                sg.bigo.ads.core.d.a.a(SystemClock.elapsedRealtime() - e.this.f19134d, i3, i4, str, e.this.f19137g, e.this.f19135e, e.this.f19136f.get(), e.this.f19131a == null ? null : e.this.f19131a.Z());
            }
        });
    }

    @Override // sg.bigo.ads.controller.d
    public final /* synthetic */ void a(final int i2, String str) {
        final String str2 = str;
        sg.bigo.ads.common.f.c.a(3, new Runnable() { // from class: sg.bigo.ads.controller.f.e.1
            @Override // java.lang.Runnable
            public final void run() {
                sg.bigo.ads.common.k.a.a(0, 3, "GlobalConfig", "request success, seq=" + i2 + ", result=" + str2);
                try {
                    boolean D = e.this.f19132b.D();
                    JSONObject jSONObject = new JSONObject(str2);
                    JSONObject optJSONObject = jSONObject.optJSONObject("global");
                    JSONArray optJSONArray = jSONObject.optJSONArray("slots");
                    if (optJSONObject != null && optJSONArray != null) {
                        e.this.f19132b.g(optJSONObject);
                        e.this.f19132b.q();
                        e.this.f19133c.a(optJSONArray);
                        e.this.f19133c.q();
                        if (sg.bigo.ads.common.b.a.f18332a != null) {
                            sg.bigo.ads.a a2 = BigoAdSdk.a(sg.bigo.ads.common.b.a.f18332a);
                            a2.f17453a = e.this.f19131a.a();
                            a2.q();
                        }
                        e.a(e.this);
                        sg.bigo.ads.core.d.a.a(e.this.f19132b.c(), SystemClock.elapsedRealtime() - e.this.f19134d, D, e.this.f19137g, e.this.f19135e, e.this.f19136f.getAndSet(0), e.this.f19131a == null ? null : e.this.f19131a.Z());
                        h.a().a(e.this.f19132b.y());
                        return;
                    }
                    e.this.a2(IronSourceConstants.RV_API_HAS_AVAILABILITY_FALSE, "Missing `global` or `slots` params.");
                    sg.bigo.ads.core.d.a.a(SystemClock.elapsedRealtime() - e.this.f19134d, IronSourceConstants.RV_API_HAS_AVAILABILITY_FALSE, 10002, "Missing `global` or `slots` params.", e.this.f19137g, e.this.f19135e, e.this.f19136f.get(), e.this.f19131a == null ? null : e.this.f19131a.Z());
                } catch (JSONException unused) {
                    e.this.a2(1103, "Failed to parse global config.");
                    sg.bigo.ads.core.d.a.a(SystemClock.elapsedRealtime() - e.this.f19134d, 1103, 10002, "Failed to parse global config.", e.this.f19137g, e.this.f19135e, e.this.f19136f.get(), e.this.f19131a != null ? e.this.f19131a.Z() : null);
                }
            }
        });
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    final void a2(int i2, String str) {
        this.f19140j.set(null);
        if (this.f19139i.isEmpty()) {
            return;
        }
        this.f19139i.remove(0).a(this.f19141k, i2, str);
        if (this.f19139i.isEmpty()) {
            return;
        }
        a(this.f19137g, this.f19141k);
    }

    public final void a(a aVar, int i2) {
        b bVar = new b(this.f19131a.a(), aVar);
        int s2 = this.f19132b.s();
        if (s2 != 2) {
            if (s2 == 3) {
                this.f19139i.add(bVar);
                a(i2, s2);
                return;
            } else if (s2 == 4) {
                bVar.a(s2);
                a(i2, s2);
                return;
            } else if (s2 != 5) {
                return;
            }
        }
        bVar.a(s2);
    }
}
