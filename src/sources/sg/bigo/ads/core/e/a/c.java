package sg.bigo.ads.core.e.a;

import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import sg.bigo.ads.api.core.o;
import sg.bigo.ads.common.utils.p;
import sg.bigo.ads.core.e.a.f;

/* loaded from: classes4.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    private static boolean f19556d = false;

    /* renamed from: e, reason: collision with root package name */
    private static final c f19557e = new c();

    /* renamed from: c, reason: collision with root package name */
    public o f19560c;

    /* renamed from: a, reason: collision with root package name */
    public final Set<e> f19558a = p.a(50);

    /* renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f19559b = new AtomicBoolean(false);

    /* renamed from: f, reason: collision with root package name */
    private final Runnable f19561f = new Runnable() { // from class: sg.bigo.ads.core.e.a.c.2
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
            throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.core.e.a.c.AnonymousClass2.run():void");
        }
    };

    public static c a() {
        return f19557e;
    }

    static /* synthetic */ boolean c() {
        f19556d = false;
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        f19556d = true;
        b();
        sg.bigo.ads.common.k.a.a(0, 3, "RetryTrackerManager", "startCheckRetryTrack");
        sg.bigo.ads.common.f.c.a(1, this.f19561f, 20000L);
    }

    public final void a(e eVar) {
        if (!f19556d) {
            d();
        }
        this.f19558a.add(eVar);
        f fVar = f.a.f19591a;
        f.a(eVar);
    }

    public final void b() {
        sg.bigo.ads.common.k.a.a(0, 3, "RetryTrackerManager", "stopCheckRetryTrack");
        sg.bigo.ads.common.f.c.a(this.f19561f);
    }

    public final void b(final e eVar) {
        sg.bigo.ads.common.f.c.a(1, new Runnable() { // from class: sg.bigo.ads.core.e.a.c.1
            @Override // java.lang.Runnable
            public final void run() {
                f fVar = f.a.f19591a;
                f.b(eVar);
            }
        });
    }
}
