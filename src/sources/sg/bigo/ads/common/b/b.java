package sg.bigo.ads.common.b;

import android.os.SystemClock;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: e, reason: collision with root package name */
    private static final b f18333e = new b();

    /* renamed from: a, reason: collision with root package name */
    boolean f18334a = true;

    /* renamed from: b, reason: collision with root package name */
    long f18335b;

    /* renamed from: c, reason: collision with root package name */
    long f18336c;

    /* renamed from: d, reason: collision with root package name */
    public a f18337d;

    public interface a {
        void a(long j2, long j3);

        void a(boolean z, long j2, long j3, long j4);
    }

    private b() {
        b();
    }

    public static b a() {
        return f18333e;
    }

    final void b() {
        this.f18335b = SystemClock.elapsedRealtime();
        this.f18336c = System.currentTimeMillis();
    }

    final boolean c() {
        return this.f18335b > 0;
    }
}
