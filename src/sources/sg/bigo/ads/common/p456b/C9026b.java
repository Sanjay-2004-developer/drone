package sg.bigo.ads.common.p456b;

import android.os.SystemClock;

/* renamed from: sg.bigo.ads.common.b.b */
/* loaded from: classes4.dex */
public final class C9026b {

    /* renamed from: e */
    private static final C9026b f26105e = new C9026b();

    /* renamed from: a */
    boolean f26106a = true;

    /* renamed from: b */
    long f26107b;

    /* renamed from: c */
    long f26108c;

    /* renamed from: d */
    public a f26109d;

    /* renamed from: sg.bigo.ads.common.b.b$a */
    public interface a {
        /* renamed from: a */
        void mo30248a(long j2, long j3);

        /* renamed from: a */
        void mo30249a(boolean z, long j2, long j3, long j4);
    }

    private C9026b() {
        m30246b();
    }

    /* renamed from: a */
    public static C9026b m30245a() {
        return f26105e;
    }

    /* renamed from: b */
    final void m30246b() {
        this.f26107b = SystemClock.elapsedRealtime();
        this.f26108c = System.currentTimeMillis();
    }

    /* renamed from: c */
    final boolean m30247c() {
        return this.f26107b > 0;
    }
}
