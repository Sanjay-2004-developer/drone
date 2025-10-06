package sg.bigo.ads.core.p502e.p503a;

import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import sg.bigo.ads.api.core.C9019o;
import sg.bigo.ads.common.p465f.C9060c;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.utils.C9131p;
import sg.bigo.ads.core.p502e.p503a.C9266f;

/* renamed from: sg.bigo.ads.core.e.a.c */
/* loaded from: classes4.dex */
public final class C9263c {

    /* renamed from: d */
    private static boolean f27420d = false;

    /* renamed from: e */
    private static final C9263c f27421e = new C9263c();

    /* renamed from: c */
    public C9019o f27424c;

    /* renamed from: a */
    public final Set<C9265e> f27422a = C9131p.m30772a(50);

    /* renamed from: b */
    public final AtomicBoolean f27423b = new AtomicBoolean(false);

    /* renamed from: f */
    private final Runnable f27425f = new Runnable() { // from class: sg.bigo.ads.core.e.a.c.2
        /* JADX WARN: Removed duplicated region for block: B:10:0x00af  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0135  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x01bb  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0251  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x0274  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x0298  */
        /* JADX WARN: Removed duplicated region for block: B:52:0x01c2  */
        /* JADX WARN: Removed duplicated region for block: B:66:0x013d  */
        /* JADX WARN: Removed duplicated region for block: B:80:0x00b7  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void run() {
            /*
                Method dump skipped, instructions count: 829
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.core.p502e.p503a.C9263c.AnonymousClass2.run():void");
        }
    };

    /* renamed from: a */
    public static C9263c m31218a() {
        return f27421e;
    }

    /* renamed from: c */
    static /* synthetic */ boolean m31221c() {
        f27420d = false;
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m31222d() {
        f27420d = true;
        m31225b();
        C9080a.m30531a(0, 3, "RetryTrackerManager", "startCheckRetryTrack");
        C9060c.m30440a(1, this.f27425f, 20000L);
    }

    /* renamed from: a */
    public final void m31224a(C9265e c9265e) {
        if (!f27420d) {
            m31222d();
        }
        this.f27422a.add(c9265e);
        C9266f c9266f = C9266f.a.f27457a;
        C9266f.m31247a(c9265e);
    }

    /* renamed from: b */
    public final void m31225b() {
        C9080a.m30531a(0, 3, "RetryTrackerManager", "stopCheckRetryTrack");
        C9060c.m30441a(this.f27425f);
    }

    /* renamed from: b */
    public final void m31226b(final C9265e c9265e) {
        C9060c.m30439a(1, new Runnable() { // from class: sg.bigo.ads.core.e.a.c.1
            @Override // java.lang.Runnable
            public final void run() {
                C9266f c9266f = C9266f.a.f27457a;
                C9266f.m31248b(c9265e);
            }
        });
    }
}
