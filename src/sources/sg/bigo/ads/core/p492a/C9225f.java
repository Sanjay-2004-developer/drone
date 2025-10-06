package sg.bigo.ads.core.p492a;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import sg.bigo.ads.common.p456b.C9025a;
import sg.bigo.ads.common.p465f.C9060c;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.core.p492a.C9230k;

/* renamed from: sg.bigo.ads.core.a.f */
/* loaded from: classes4.dex */
public final class C9225f implements C9230k.a {

    /* renamed from: a */
    final Map<C9232m, b> f27169a;

    /* renamed from: b */
    public C9229j f27170b;

    /* renamed from: c */
    public C9220a f27171c;

    /* renamed from: d */
    private volatile boolean f27172d;

    /* renamed from: sg.bigo.ads.core.a.f$a */
    public static class a {

        /* renamed from: a */
        private static final C9225f f27177a = new C9225f(0);
    }

    /* renamed from: sg.bigo.ads.core.a.f$b */
    class b implements Runnable {

        /* renamed from: b */
        private final C9232m f27179b;

        b(C9232m c9232m) {
            this.f27179b = c9232m;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f27179b.f27227d = 5;
            C9224e.m31008a(this.f27179b);
            C9225f.this.f27169a.remove(this.f27179b);
            C9225f.m31010a((List<C9232m>) Collections.singletonList(this.f27179b));
        }
    }

    private C9225f() {
        this.f27169a = new ConcurrentHashMap();
        this.f27172d = false;
    }

    /* synthetic */ C9225f(byte b2) {
        this();
    }

    /* renamed from: a */
    private void m31009a() {
        if (this.f27172d) {
            return;
        }
        this.f27172d = true;
        C9230k.m31033a(C9025a.f26104a, this, this.f27171c);
    }

    /* renamed from: a */
    static void m31010a(List<C9232m> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        RunnableC9233n.m31048a().m31053a(list);
    }

    /* renamed from: a */
    static /* synthetic */ void m31011a(C9225f c9225f, C9232m c9232m, long j2) {
        c9225f.m31009a();
        if (c9225f.f27169a.containsKey(c9232m)) {
            return;
        }
        c9232m.f27231h = System.currentTimeMillis() + j2;
        b bVar = c9225f.new b(c9232m);
        c9225f.f27169a.put(c9232m, bVar);
        if (!c9232m.m31047a()) {
            C9231l.m31044a(c9232m);
        }
        C9060c.m30440a(1, bVar, j2);
    }

    /* renamed from: a */
    public final void m31012a(int i2) {
        C9229j c9229j = this.f27170b;
        if (c9229j == null || i2 == c9229j.f27195a) {
            return;
        }
        this.f27170b.f27195a = i2;
        if (this.f27170b.m31031a()) {
            m31009a();
        }
    }

    @Override // sg.bigo.ads.core.p492a.C9230k.a
    /* renamed from: a */
    public final void mo31013a(String str, long j2) {
        C9080a.m30531a(0, 3, "AppCheckReport", "Received app installation: " + str + ", firstInstallTime=" + j2);
        C9229j c9229j = this.f27170b;
        if (c9229j != null) {
            c9229j.m31030a(0, str, j2);
        }
        ArrayList<C9232m> arrayList = new ArrayList();
        for (C9232m c9232m : this.f27169a.keySet()) {
            if (TextUtils.equals(str, c9232m.f27225b)) {
                c9232m.f27227d = 4;
                c9232m.f27228e = System.currentTimeMillis();
                c9232m.f27229f = 1;
                c9232m.f27230g = j2;
                arrayList.add(c9232m);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        for (C9232m c9232m2 : arrayList) {
            C9060c.m30441a(this.f27169a.get(c9232m2));
            this.f27169a.remove(c9232m2);
        }
        m31010a(arrayList);
    }

    @Override // sg.bigo.ads.core.p492a.C9230k.a
    /* renamed from: a */
    public final void mo31014a(String str, long j2, long j3) {
        C9080a.m30531a(0, 3, "AppCheckReport", "Received app replace: " + str + ", firstInstallTime=" + j2 + ", lastUpdateTime=" + j3);
        C9229j c9229j = this.f27170b;
        if (c9229j != null) {
            c9229j.m31030a(2, str, j3);
        }
    }

    /* renamed from: a */
    public final void m31015a(final C9232m c9232m, final long j2) {
        C9060c.m30439a(1, new Runnable() { // from class: sg.bigo.ads.core.a.f.2
            @Override // java.lang.Runnable
            public final void run() {
                C9225f.m31011a(C9225f.this, c9232m, j2);
            }
        });
    }

    @Override // sg.bigo.ads.core.p492a.C9230k.a
    /* renamed from: b */
    public final void mo31016b(String str, long j2) {
        C9080a.m30531a(0, 3, "AppCheckReport", "Received app remove: " + str + ", uninstallTime=" + j2);
        C9229j c9229j = this.f27170b;
        if (c9229j != null) {
            c9229j.m31030a(1, str, j2);
        }
    }
}
