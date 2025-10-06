package sg.bigo.ads.controller.p481a;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import sg.bigo.ads.api.p454a.InterfaceC8995e;
import sg.bigo.ads.common.InterfaceC9053e;
import sg.bigo.ads.common.p465f.C9060c;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.p471l.AbstractC9087b;
import sg.bigo.ads.common.p471l.C9100g;
import sg.bigo.ads.common.p471l.C9101h;
import sg.bigo.ads.common.p471l.p472a.RunnableC9086e;
import sg.bigo.ads.common.p471l.p473b.C9088a;
import sg.bigo.ads.common.p471l.p473b.C9091d;
import sg.bigo.ads.common.p471l.p474c.C9093a;
import sg.bigo.ads.common.p471l.p474c.C9096d;
import sg.bigo.ads.common.utils.C9127l;
import sg.bigo.ads.common.utils.C9132q;
import sg.bigo.ads.controller.InterfaceC9166c;
import sg.bigo.ads.controller.p481a.p482a.AbstractC9146g;
import sg.bigo.ads.controller.p481a.p482a.C9142c;
import sg.bigo.ads.controller.p481a.p482a.C9144e;
import sg.bigo.ads.controller.p481a.p482a.C9145f;
import sg.bigo.ads.controller.p490i.C9217l;
import sg.bigo.ads.core.p498d.C9252a;

/* renamed from: sg.bigo.ads.controller.a.b */
/* loaded from: classes4.dex */
public final class C9148b {

    /* renamed from: a */
    public final C9139a f26613a;

    /* renamed from: b */
    final InterfaceC9053e f26614b;

    /* renamed from: g */
    public InterfaceC9166c f26619g;

    /* renamed from: h */
    private final InterfaceC8995e f26620h;

    /* renamed from: c */
    final AtomicBoolean f26615c = new AtomicBoolean(false);

    /* renamed from: d */
    final AtomicBoolean f26616d = new AtomicBoolean(false);

    /* renamed from: e */
    final AtomicBoolean f26617e = new AtomicBoolean(false);

    /* renamed from: f */
    final AtomicBoolean f26618f = new AtomicBoolean(false);

    /* renamed from: j */
    private final InterfaceC9152f f26622j = new InterfaceC9152f() { // from class: sg.bigo.ads.controller.a.b.1
        @Override // sg.bigo.ads.controller.p481a.InterfaceC9152f
        /* renamed from: a */
        public final void mo30859a(String str) {
            C9148b.this.f26613a.m30260a(0L);
            C9080a.m30531a(0, 3, "AntiBan", "[saveAsync], reSave config, fromUrlPath=".concat(String.valueOf(str)));
        }

        @Override // sg.bigo.ads.controller.p481a.InterfaceC9152f
        /* renamed from: a */
        public final void mo30860a(String str, boolean z) {
            C9080a.m30531a(0, 3, "AntiBan", "fetchConfig, country=" + str + ", fromSDKConfigUrl=" + z);
            if (!z) {
                C9148b.m30852a(C9148b.this, (C9217l.a) null);
            }
            C9148b.m30851a(C9148b.this, str, true);
        }
    };

    /* renamed from: k */
    private final Runnable f26623k = new Runnable() { // from class: sg.bigo.ads.controller.a.b.2
        @Override // java.lang.Runnable
        public final void run() {
            if (C9148b.m30852a(C9148b.this, new C9217l.a() { // from class: sg.bigo.ads.controller.a.b.2.1
                @Override // sg.bigo.ads.controller.p490i.C9217l.a
                /* renamed from: a */
                public final void mo30861a(String str, int i2, int i3, int i4, String str2, Map<String, Object> map) {
                    C9148b.m30851a(C9148b.this, C9148b.this.f26614b.mo30428x(), false);
                }

                @Override // sg.bigo.ads.controller.p490i.C9217l.a
                /* renamed from: a */
                public final void mo30862a(String str, int i2, String str2, Map<String, Object> map) {
                }
            })) {
                return;
            }
            C9148b c9148b = C9148b.this;
            C9148b.m30851a(c9148b, c9148b.f26614b.mo30428x(), false);
        }
    };

    /* renamed from: i */
    private final Map<String, String> f26621i = new ConcurrentHashMap();

    /* renamed from: sg.bigo.ads.controller.a.b$a */
    static class a {

        /* renamed from: a */
        public final C9156j f26647a;

        /* renamed from: b */
        public final String f26648b;

        /* renamed from: c */
        public final long f26649c;

        private a(C9156j c9156j, String str, long j2) {
            this.f26647a = c9156j;
            this.f26648b = str;
            this.f26649c = j2;
        }

        /* synthetic */ a(C9156j c9156j, String str, long j2, byte b2) {
            this(c9156j, str, j2);
        }
    }

    public C9148b(Context context, InterfaceC9053e interfaceC9053e, InterfaceC8995e interfaceC8995e) {
        this.f26613a = new C9139a(context);
        this.f26614b = interfaceC9053e;
        this.f26620h = interfaceC8995e;
    }

    /* renamed from: a */
    static /* synthetic */ boolean m30851a(C9148b c9148b, final String str, boolean z) {
        c9148b.f26617e.compareAndSet(false, z);
        if (!c9148b.f26616d.compareAndSet(false, true)) {
            C9080a.m30531a(0, 3, "AntiBan", "[net disk] fetch pay svr config return because is fetching, fetch free svr config after fail -> ".concat(String.valueOf(z)));
            return false;
        }
        C9145f c9145f = c9148b.f26613a.f26548j;
        C9080a.m30531a(0, 3, "AntiBan", "[net disk] fetch pay svr config, canFetch=" + c9145f.m30846a() + ", fetch free svr config after fail -> " + z);
        final ValueCallback<a> valueCallback = new ValueCallback<a>() { // from class: sg.bigo.ads.controller.a.b.4
            @Override // android.webkit.ValueCallback
            public final /* synthetic */ void onReceiveValue(a aVar) {
                a aVar2 = aVar;
                C9148b.this.f26616d.set(false);
                C9148b.this.f26617e.set(false);
                C9148b.this.f26618f.set(false);
                if (aVar2 == null || aVar2.f26647a == null) {
                    return;
                }
                C9148b.this.m30854a(aVar2.f26648b, aVar2.f26647a.f26678a, aVar2.f26649c, true);
            }
        };
        final ValueCallback<String> valueCallback2 = new ValueCallback<String>() { // from class: sg.bigo.ads.controller.a.b.5
            @Override // android.webkit.ValueCallback
            public final /* synthetic */ void onReceiveValue(String str2) {
                C9080a.m30531a(0, 3, "AntiBan", "[net disk] all svr urls are fail");
                C9148b.this.f26617e.set(false);
                C9148b.this.f26618f.set(false);
            }
        };
        if (c9145f.m30846a()) {
            c9145f.m30847b();
            c9148b.m30857a(str, c9145f, valueCallback, new ValueCallback<String>() { // from class: sg.bigo.ads.controller.a.b.6
                @Override // android.webkit.ValueCallback
                public final /* synthetic */ void onReceiveValue(String str2) {
                    C9148b.this.f26616d.set(false);
                    if (C9148b.this.f26617e.compareAndSet(true, false) && C9148b.this.f26618f.compareAndSet(false, true)) {
                        C9148b.this.m30858a(str, valueCallback, valueCallback2);
                    } else {
                        C9080a.m30531a(0, 3, "AntiBan", "[net disk] all pay svr urls are fail");
                    }
                }
            });
            return true;
        }
        if (c9148b.f26617e.compareAndSet(true, false) && c9148b.f26618f.compareAndSet(false, true)) {
            c9148b.m30858a(str, valueCallback, valueCallback2);
        }
        c9148b.f26616d.set(false);
        return false;
    }

    /* renamed from: a */
    static /* synthetic */ boolean m30852a(C9148b c9148b, final C9217l.a aVar) {
        final C9142c c9142c = c9148b.f26613a.f26545g;
        C9080a.m30531a(0, 3, "AntiBan", "[sdk config] fetch sdk config, canFetch=" + c9142c.m30836a() + ", ignoreFetchInterval=false");
        if (!c9148b.f26615c.compareAndSet(false, true)) {
            C9080a.m30531a(0, 3, "AntiBan", "[sdk config] fetch sdk config return because it is fetching.");
            return false;
        }
        if (!c9142c.m30836a()) {
            c9148b.f26615c.set(false);
            return false;
        }
        c9142c.f26576g = System.currentTimeMillis();
        c9148b.f26613a.m30260a(0L);
        C9080a.m30531a(0, 3, "AntiBan", "[saveAsync], fetch sdk config");
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        new C9217l(c9148b.f26614b, c9148b, new C9217l.a() { // from class: sg.bigo.ads.controller.a.b.3
            @Override // sg.bigo.ads.controller.p490i.C9217l.a
            /* renamed from: a */
            public final void mo30861a(String str, int i2, int i3, int i4, String str2, Map<String, Object> map) {
                C9148b.this.f26615c.set(false);
                if (TextUtils.isEmpty(C9127l.m30753a(map, "host_cfg"))) {
                    C9252a.m31122a(elapsedRealtime > 0 ? SystemClock.elapsedRealtime() - elapsedRealtime : 0L, false, str, IronSourceConstants.NT_LOAD, "code=" + i3 + ",subCode=" + i4 + ",message=" + str2);
                }
                C9217l.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.mo30861a(str, i2, i3, i4, str2, map);
                }
                if (C9148b.this.f26619g != null) {
                    C9148b.this.f26619g.mo29674a(i2, i3, i4, str2, map);
                }
            }

            @Override // sg.bigo.ads.controller.p490i.C9217l.a
            /* renamed from: a */
            public final void mo30862a(String str, int i2, String str2, Map<String, Object> map) {
                C9148b.this.f26615c.set(false);
                c9142c.f26577h = System.currentTimeMillis();
                C9148b.this.f26613a.m30260a(0L);
                C9080a.m30531a(0, 3, "AntiBan", "[saveAsync], fetch sdk config, on sdk config fetch success");
                if (TextUtils.isEmpty(C9127l.m30753a(map, "host_cfg"))) {
                    C9252a.m31122a(elapsedRealtime > 0 ? SystemClock.elapsedRealtime() - elapsedRealtime : 0L, false, str, IronSourceConstants.NT_INSTANCE_LOAD, "host_cfg is empty.");
                }
                C9217l.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.mo30862a(str, i2, str2, map);
                }
                if (C9148b.this.f26619g != null) {
                    C9148b.this.f26619g.mo29675a(i2, str2);
                }
            }
        }).m30976b();
        return true;
    }

    /* renamed from: a */
    public final C9151e m30853a(String str) {
        C9151e c9151e = new C9151e(this.f26613a, this.f26614b, this.f26620h, str);
        c9151e.f26656d = this.f26622j;
        return c9151e;
    }

    /* renamed from: a */
    public final C9153g m30854a(String str, String str2, long j2, boolean z) {
        C9153g m30821a = this.f26613a.m30821a(str, str2, this.f26621i);
        long elapsedRealtime = j2 <= 0 ? 0L : SystemClock.elapsedRealtime() - j2;
        if (m30821a.f26671b) {
            this.f26613a.m30260a(0L);
            C9080a.m30531a(0, 3, "AntiBan", "[saveAsync], update host config, configSource=" + str2 + ", result=" + m30821a);
            if (z) {
                C9252a.m31123a(elapsedRealtime, m30821a.f26672c, str2, true);
            }
        } else if (m30821a.f26673d == 0) {
            if (z) {
                C9252a.m31123a(elapsedRealtime, m30821a.f26672c, str2, false);
            }
        } else if (z) {
            C9252a.m31122a(elapsedRealtime, m30821a.f26672c, str2, m30821a.f26673d, m30821a.f26674e);
        }
        C9080a.m30531a(0, 3, "AntiBan", "updateHostConfig, configSource=" + str2 + ", update result=" + m30821a);
        return m30821a;
    }

    /* renamed from: a */
    public final void m30855a(long j2, String str) {
        C9080a.m30531a(0, 3, "AntiBan", "fetchAntiBanConfig, delayMillis=" + j2 + ", from=" + str);
        C9060c.m30441a(this.f26623k);
        C9060c.m30440a(1, this.f26623k, Math.max(j2, 0L));
    }

    /* renamed from: a */
    public final void m30856a(String str, String str2) {
        C9080a.m30531a(0, 3, "AntiBan", "addExtraHost, country=" + str + ", host=" + str2);
        if (C9149c.m30863a(str2)) {
            if (C9132q.m30789a((CharSequence) str)) {
                str = "all";
            }
            this.f26621i.put(str, str2);
            if (this.f26613a.m30822a(str, str2)) {
                this.f26613a.m30260a(10L);
                C9080a.m30531a(0, 3, "AntiBan", "saveAsync, addExtraHost, delayMillis=10");
            }
        }
    }

    /* renamed from: a */
    final void m30857a(final String str, final AbstractC9146g abstractC9146g, final ValueCallback<a> valueCallback, final ValueCallback<String> valueCallback2) {
        final C9156j mo30838a = abstractC9146g.mo30838a(str);
        C9080a.m30531a(0, 3, "AntiBan", "[net disk] [saveAsync] fetch svr config, country=" + str + ", url=" + mo30838a);
        this.f26613a.m30260a(0L);
        if (mo30838a == null) {
            if (valueCallback2 != null) {
                valueCallback2.onReceiveValue("not available url.");
            }
        } else {
            C9088a c9088a = new C9088a(new C9091d(mo30838a.f26678a));
            c9088a.f26403g = RunnableC9086e.m30561b();
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            C9100g.m30590a(c9088a, new AbstractC9087b<C9088a, C9096d>() { // from class: sg.bigo.ads.controller.a.b.8
                @Override // sg.bigo.ads.common.p471l.AbstractC9087b
                /* renamed from: a */
                public final /* synthetic */ C9096d mo30373a(C9093a c9093a) {
                    return new C9096d(c9093a);
                }

                @Override // sg.bigo.ads.common.p471l.AbstractC9087b
                /* renamed from: a */
                public final /* synthetic */ void mo30374a(C9088a c9088a2, C9096d c9096d) {
                    C9080a.m30531a(0, 3, "AntiBan", "[net disk] succeed to fetch net disk url: " + mo30838a.f26678a);
                    String m30587a = c9096d.m30587a();
                    if (valueCallback != null) {
                        valueCallback.onReceiveValue(new a(mo30838a, m30587a, elapsedRealtime, (byte) 0));
                    }
                }

                @Override // sg.bigo.ads.common.p471l.AbstractC9087b
                /* renamed from: a */
                public final /* synthetic */ void mo30375a(C9088a c9088a2, C9101h c9101h) {
                    C9080a.m30531a(0, 3, "AntiBan", "[net disk] try another net disk url due to failed to fetch net disk url: " + mo30838a.f26678a);
                    C9252a.m31122a(elapsedRealtime > 0 ? SystemClock.elapsedRealtime() - elapsedRealtime : 0L, false, mo30838a.f26678a, 4000, "NetError:" + c9101h.f26427a + ", " + c9101h.getMessage());
                    C9148b.this.m30857a(str, abstractC9146g, valueCallback, valueCallback2);
                }
            });
        }
    }

    /* renamed from: a */
    final boolean m30858a(String str, final ValueCallback<a> valueCallback, ValueCallback<String> valueCallback2) {
        final C9144e c9144e = this.f26613a.f26549k;
        C9080a.m30531a(0, 3, "AntiBan", "[net disk] fetch free svr config, canFetch=" + c9144e.m30841a());
        if (!c9144e.m30841a()) {
            this.f26618f.set(false);
            return false;
        }
        c9144e.m30842b();
        m30857a(str, c9144e, new ValueCallback<a>() { // from class: sg.bigo.ads.controller.a.b.7
            @Override // android.webkit.ValueCallback
            public final /* synthetic */ void onReceiveValue(a aVar) {
                c9144e.mo30840a(true);
                C9148b.this.f26613a.m30260a(0L);
                C9080a.m30531a(0, 3, "AntiBan", "[net disk] [saveAsync], fetch third free svr config, onSuccess");
                valueCallback.onReceiveValue(aVar);
            }
        }, valueCallback2);
        return true;
    }
}
