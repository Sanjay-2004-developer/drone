package sg.bigo.ads.controller.a;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import sg.bigo.ads.common.utils.q;
import sg.bigo.ads.controller.i.l;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final sg.bigo.ads.controller.a.a f18841a;

    /* renamed from: b, reason: collision with root package name */
    final sg.bigo.ads.common.e f18842b;

    /* renamed from: g, reason: collision with root package name */
    public sg.bigo.ads.controller.c f18847g;

    /* renamed from: h, reason: collision with root package name */
    private final sg.bigo.ads.api.a.e f18848h;

    /* renamed from: c, reason: collision with root package name */
    final AtomicBoolean f18843c = new AtomicBoolean(false);

    /* renamed from: d, reason: collision with root package name */
    final AtomicBoolean f18844d = new AtomicBoolean(false);

    /* renamed from: e, reason: collision with root package name */
    final AtomicBoolean f18845e = new AtomicBoolean(false);

    /* renamed from: f, reason: collision with root package name */
    final AtomicBoolean f18846f = new AtomicBoolean(false);

    /* renamed from: j, reason: collision with root package name */
    private final f f18850j = new f() { // from class: sg.bigo.ads.controller.a.b.1
        @Override // sg.bigo.ads.controller.a.f
        public final void a(String str) {
            b.this.f18841a.a(0L);
            sg.bigo.ads.common.k.a.a(0, 3, "AntiBan", "[saveAsync], reSave config, fromUrlPath=".concat(String.valueOf(str)));
        }

        @Override // sg.bigo.ads.controller.a.f
        public final void a(String str, boolean z) {
            sg.bigo.ads.common.k.a.a(0, 3, "AntiBan", "fetchConfig, country=" + str + ", fromSDKConfigUrl=" + z);
            if (!z) {
                b.a(b.this, (l.a) null);
            }
            b.a(b.this, str, true);
        }
    };

    /* renamed from: k, reason: collision with root package name */
    private final Runnable f18851k = new Runnable() { // from class: sg.bigo.ads.controller.a.b.2
        @Override // java.lang.Runnable
        public final void run() {
            if (b.a(b.this, new l.a() { // from class: sg.bigo.ads.controller.a.b.2.1
                @Override // sg.bigo.ads.controller.i.l.a
                public final void a(String str, int i2, int i3, int i4, String str2, Map<String, Object> map) {
                    b.a(b.this, b.this.f18842b.x(), false);
                }

                @Override // sg.bigo.ads.controller.i.l.a
                public final void a(String str, int i2, String str2, Map<String, Object> map) {
                }
            })) {
                return;
            }
            b bVar = b.this;
            b.a(bVar, bVar.f18842b.x(), false);
        }
    };

    /* renamed from: i, reason: collision with root package name */
    private final Map<String, String> f18849i = new ConcurrentHashMap();

    static class a {

        /* renamed from: a, reason: collision with root package name */
        public final j f18875a;

        /* renamed from: b, reason: collision with root package name */
        public final String f18876b;

        /* renamed from: c, reason: collision with root package name */
        public final long f18877c;

        private a(j jVar, String str, long j2) {
            this.f18875a = jVar;
            this.f18876b = str;
            this.f18877c = j2;
        }

        /* synthetic */ a(j jVar, String str, long j2, byte b2) {
            this(jVar, str, j2);
        }
    }

    public b(Context context, sg.bigo.ads.common.e eVar, sg.bigo.ads.api.a.e eVar2) {
        this.f18841a = new sg.bigo.ads.controller.a.a(context);
        this.f18842b = eVar;
        this.f18848h = eVar2;
    }

    static /* synthetic */ boolean a(b bVar, final String str, boolean z) {
        bVar.f18845e.compareAndSet(false, z);
        if (!bVar.f18844d.compareAndSet(false, true)) {
            sg.bigo.ads.common.k.a.a(0, 3, "AntiBan", "[net disk] fetch pay svr config return because is fetching, fetch free svr config after fail -> ".concat(String.valueOf(z)));
            return false;
        }
        sg.bigo.ads.controller.a.a.f fVar = bVar.f18841a.f18776j;
        sg.bigo.ads.common.k.a.a(0, 3, "AntiBan", "[net disk] fetch pay svr config, canFetch=" + fVar.a() + ", fetch free svr config after fail -> " + z);
        final ValueCallback<a> valueCallback = new ValueCallback<a>() { // from class: sg.bigo.ads.controller.a.b.4
            @Override // android.webkit.ValueCallback
            public final /* synthetic */ void onReceiveValue(a aVar) {
                a aVar2 = aVar;
                b.this.f18844d.set(false);
                b.this.f18845e.set(false);
                b.this.f18846f.set(false);
                if (aVar2 == null || aVar2.f18875a == null) {
                    return;
                }
                b.this.a(aVar2.f18876b, aVar2.f18875a.f18906a, aVar2.f18877c, true);
            }
        };
        final ValueCallback<String> valueCallback2 = new ValueCallback<String>() { // from class: sg.bigo.ads.controller.a.b.5
            @Override // android.webkit.ValueCallback
            public final /* synthetic */ void onReceiveValue(String str2) {
                sg.bigo.ads.common.k.a.a(0, 3, "AntiBan", "[net disk] all svr urls are fail");
                b.this.f18845e.set(false);
                b.this.f18846f.set(false);
            }
        };
        if (fVar.a()) {
            fVar.b();
            bVar.a(str, fVar, valueCallback, new ValueCallback<String>() { // from class: sg.bigo.ads.controller.a.b.6
                @Override // android.webkit.ValueCallback
                public final /* synthetic */ void onReceiveValue(String str2) {
                    b.this.f18844d.set(false);
                    if (b.this.f18845e.compareAndSet(true, false) && b.this.f18846f.compareAndSet(false, true)) {
                        b.this.a(str, valueCallback, valueCallback2);
                    } else {
                        sg.bigo.ads.common.k.a.a(0, 3, "AntiBan", "[net disk] all pay svr urls are fail");
                    }
                }
            });
            return true;
        }
        if (bVar.f18845e.compareAndSet(true, false) && bVar.f18846f.compareAndSet(false, true)) {
            bVar.a(str, valueCallback, valueCallback2);
        }
        bVar.f18844d.set(false);
        return false;
    }

    static /* synthetic */ boolean a(b bVar, final l.a aVar) {
        final sg.bigo.ads.controller.a.a.c cVar = bVar.f18841a.f18773g;
        sg.bigo.ads.common.k.a.a(0, 3, "AntiBan", "[sdk config] fetch sdk config, canFetch=" + cVar.a() + ", ignoreFetchInterval=false");
        if (!bVar.f18843c.compareAndSet(false, true)) {
            sg.bigo.ads.common.k.a.a(0, 3, "AntiBan", "[sdk config] fetch sdk config return because it is fetching.");
            return false;
        }
        if (!cVar.a()) {
            bVar.f18843c.set(false);
            return false;
        }
        cVar.f18804g = System.currentTimeMillis();
        bVar.f18841a.a(0L);
        sg.bigo.ads.common.k.a.a(0, 3, "AntiBan", "[saveAsync], fetch sdk config");
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        new l(bVar.f18842b, bVar, new l.a() { // from class: sg.bigo.ads.controller.a.b.3
            @Override // sg.bigo.ads.controller.i.l.a
            public final void a(String str, int i2, int i3, int i4, String str2, Map<String, Object> map) {
                b.this.f18843c.set(false);
                if (TextUtils.isEmpty(sg.bigo.ads.common.utils.l.a(map, "host_cfg"))) {
                    sg.bigo.ads.core.d.a.a(elapsedRealtime > 0 ? SystemClock.elapsedRealtime() - elapsedRealtime : 0L, false, str, IronSourceConstants.NT_LOAD, "code=" + i3 + ",subCode=" + i4 + ",message=" + str2);
                }
                l.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.a(str, i2, i3, i4, str2, map);
                }
                if (b.this.f18847g != null) {
                    b.this.f18847g.a(i2, i3, i4, str2, map);
                }
            }

            @Override // sg.bigo.ads.controller.i.l.a
            public final void a(String str, int i2, String str2, Map<String, Object> map) {
                b.this.f18843c.set(false);
                cVar.f18805h = System.currentTimeMillis();
                b.this.f18841a.a(0L);
                sg.bigo.ads.common.k.a.a(0, 3, "AntiBan", "[saveAsync], fetch sdk config, on sdk config fetch success");
                if (TextUtils.isEmpty(sg.bigo.ads.common.utils.l.a(map, "host_cfg"))) {
                    sg.bigo.ads.core.d.a.a(elapsedRealtime > 0 ? SystemClock.elapsedRealtime() - elapsedRealtime : 0L, false, str, IronSourceConstants.NT_INSTANCE_LOAD, "host_cfg is empty.");
                }
                l.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.a(str, i2, str2, map);
                }
                if (b.this.f18847g != null) {
                    b.this.f18847g.a(i2, str2);
                }
            }
        }).b();
        return true;
    }

    public final e a(String str) {
        e eVar = new e(this.f18841a, this.f18842b, this.f18848h, str);
        eVar.f18884d = this.f18850j;
        return eVar;
    }

    public final g a(String str, String str2, long j2, boolean z) {
        g a2 = this.f18841a.a(str, str2, this.f18849i);
        long elapsedRealtime = j2 <= 0 ? 0L : SystemClock.elapsedRealtime() - j2;
        if (a2.f18899b) {
            this.f18841a.a(0L);
            sg.bigo.ads.common.k.a.a(0, 3, "AntiBan", "[saveAsync], update host config, configSource=" + str2 + ", result=" + a2);
            if (z) {
                sg.bigo.ads.core.d.a.a(elapsedRealtime, a2.f18900c, str2, true);
            }
        } else if (a2.f18901d == 0) {
            if (z) {
                sg.bigo.ads.core.d.a.a(elapsedRealtime, a2.f18900c, str2, false);
            }
        } else if (z) {
            sg.bigo.ads.core.d.a.a(elapsedRealtime, a2.f18900c, str2, a2.f18901d, a2.f18902e);
        }
        sg.bigo.ads.common.k.a.a(0, 3, "AntiBan", "updateHostConfig, configSource=" + str2 + ", update result=" + a2);
        return a2;
    }

    public final void a(long j2, String str) {
        sg.bigo.ads.common.k.a.a(0, 3, "AntiBan", "fetchAntiBanConfig, delayMillis=" + j2 + ", from=" + str);
        sg.bigo.ads.common.f.c.a(this.f18851k);
        sg.bigo.ads.common.f.c.a(1, this.f18851k, Math.max(j2, 0L));
    }

    public final void a(String str, String str2) {
        sg.bigo.ads.common.k.a.a(0, 3, "AntiBan", "addExtraHost, country=" + str + ", host=" + str2);
        if (c.a(str2)) {
            if (q.a((CharSequence) str)) {
                str = "all";
            }
            this.f18849i.put(str, str2);
            if (this.f18841a.a(str, str2)) {
                this.f18841a.a(10L);
                sg.bigo.ads.common.k.a.a(0, 3, "AntiBan", "saveAsync, addExtraHost, delayMillis=10");
            }
        }
    }

    final void a(final String str, final sg.bigo.ads.controller.a.a.g gVar, final ValueCallback<a> valueCallback, final ValueCallback<String> valueCallback2) {
        final j a2 = gVar.a(str);
        sg.bigo.ads.common.k.a.a(0, 3, "AntiBan", "[net disk] [saveAsync] fetch svr config, country=" + str + ", url=" + a2);
        this.f18841a.a(0L);
        if (a2 == null) {
            if (valueCallback2 != null) {
                valueCallback2.onReceiveValue("not available url.");
            }
        } else {
            sg.bigo.ads.common.l.b.a aVar = new sg.bigo.ads.common.l.b.a(new sg.bigo.ads.common.l.b.d(a2.f18906a));
            aVar.f18631g = sg.bigo.ads.common.l.a.e.b();
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            sg.bigo.ads.common.l.g.a(aVar, new sg.bigo.ads.common.l.b<sg.bigo.ads.common.l.b.a, sg.bigo.ads.common.l.c.d>() { // from class: sg.bigo.ads.controller.a.b.8
                @Override // sg.bigo.ads.common.l.b
                public final /* synthetic */ sg.bigo.ads.common.l.c.d a(sg.bigo.ads.common.l.c.a aVar2) {
                    return new sg.bigo.ads.common.l.c.d(aVar2);
                }

                @Override // sg.bigo.ads.common.l.b
                public final /* synthetic */ void a(sg.bigo.ads.common.l.b.a aVar2, sg.bigo.ads.common.l.c.d dVar) {
                    sg.bigo.ads.common.k.a.a(0, 3, "AntiBan", "[net disk] succeed to fetch net disk url: " + a2.f18906a);
                    String a3 = dVar.a();
                    if (valueCallback != null) {
                        valueCallback.onReceiveValue(new a(a2, a3, elapsedRealtime, (byte) 0));
                    }
                }

                @Override // sg.bigo.ads.common.l.b
                public final /* synthetic */ void a(sg.bigo.ads.common.l.b.a aVar2, sg.bigo.ads.common.l.h hVar) {
                    sg.bigo.ads.common.k.a.a(0, 3, "AntiBan", "[net disk] try another net disk url due to failed to fetch net disk url: " + a2.f18906a);
                    sg.bigo.ads.core.d.a.a(elapsedRealtime > 0 ? SystemClock.elapsedRealtime() - elapsedRealtime : 0L, false, a2.f18906a, 4000, "NetError:" + hVar.f18655a + ", " + hVar.getMessage());
                    b.this.a(str, gVar, valueCallback, valueCallback2);
                }
            });
        }
    }

    final boolean a(String str, final ValueCallback<a> valueCallback, ValueCallback<String> valueCallback2) {
        final sg.bigo.ads.controller.a.a.e eVar = this.f18841a.f18777k;
        sg.bigo.ads.common.k.a.a(0, 3, "AntiBan", "[net disk] fetch free svr config, canFetch=" + eVar.a());
        if (!eVar.a()) {
            this.f18846f.set(false);
            return false;
        }
        eVar.b();
        a(str, eVar, new ValueCallback<a>() { // from class: sg.bigo.ads.controller.a.b.7
            @Override // android.webkit.ValueCallback
            public final /* synthetic */ void onReceiveValue(a aVar) {
                eVar.a(true);
                b.this.f18841a.a(0L);
                sg.bigo.ads.common.k.a.a(0, 3, "AntiBan", "[net disk] [saveAsync], fetch third free svr config, onSuccess");
                valueCallback.onReceiveValue(aVar);
            }
        }, valueCallback2);
        return true;
    }
}
