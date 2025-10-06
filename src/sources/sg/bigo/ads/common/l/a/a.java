package sg.bigo.ads.common.l.a;

import android.net.TrafficStats;
import android.text.TextUtils;
import com.google.common.net.HttpHeaders;
import java.io.Closeable;
import java.io.InputStream;
import java.net.SocketTimeoutException;
import org.apache.http.conn.ConnectTimeoutException;
import sg.bigo.ads.common.l.a.d;
import sg.bigo.ads.common.l.h;
import sg.bigo.ads.common.l.i;
import sg.bigo.ads.common.utils.g;

/* loaded from: classes4.dex */
public final class a implements sg.bigo.ads.common.l.d {

    /* renamed from: a, reason: collision with root package name */
    private final b f18590a = new b();

    /* renamed from: b, reason: collision with root package name */
    private final sg.bigo.ads.common.e f18591b;

    /* renamed from: sg.bigo.ads.common.l.a.a$a, reason: collision with other inner class name */
    static class C0348a implements Closeable {

        /* renamed from: a, reason: collision with root package name */
        private final d f18594a;

        public C0348a(d dVar) {
            this.f18594a = dVar;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            d dVar = this.f18594a;
            if (dVar != null) {
                dVar.f18604a.disconnect();
            }
        }
    }

    public a(sg.bigo.ads.common.e eVar) {
        this.f18591b = eVar;
        e.i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void a(c cVar, sg.bigo.ads.common.l.b<sg.bigo.ads.common.l.b.c, sg.bigo.ads.common.l.c.c> bVar, boolean z) {
        d dVar;
        InputStream inputStream;
        TrafficStats.setThreadStatsTag(9999000);
        boolean z2 = false;
        try {
            try {
                dVar = new d(cVar);
                try {
                    d.a b2 = dVar.b();
                    if (b2 != null) {
                        bVar.a(cVar.f18596a, b2.f18611b, b2.f18614e);
                        if (b2.f18612c == 0 && b2.f18610a != null) {
                            this.f18590a.a(cVar.f18597b, b2.f18610a);
                            try {
                                c a2 = cVar.a(b2.f18610a);
                                sg.bigo.ads.common.k.a.a(0, 3, "AndroidNetClient", "process redirect, " + b2.f18610a);
                                if (cVar.f18598c) {
                                    cVar.f18596a.a(HttpHeaders.ACCEPT_ENCODING);
                                }
                                a(a2, bVar, z);
                                g.a((Closeable) null);
                                dVar.f18604a.disconnect();
                                TrafficStats.clearThreadStatsTag();
                                return;
                            } catch (i unused) {
                            }
                        }
                    }
                    if (bVar.a((sg.bigo.ads.common.l.b<sg.bigo.ads.common.l.b.c, sg.bigo.ads.common.l.c.c>) cVar.f18596a, dVar.f18605b)) {
                        sg.bigo.ads.common.k.a.a(0, 3, "AndroidNetClient", cVar + ", responseCode = " + dVar.f18605b + ", is valid.");
                        InputStream a3 = dVar.a();
                        try {
                            a(bVar, cVar, bVar.a(new sg.bigo.ads.common.l.c.a(cVar.f18596a.f18629e, dVar.f18605b, a3, dVar.f18606c, z ? null : new C0348a(dVar))));
                            inputStream = a3;
                        } catch (Exception e2) {
                            e = e2;
                            r6 = a3;
                            a(bVar, cVar, new h(e instanceof SocketTimeoutException ? 702 : e instanceof ConnectTimeoutException ? 701 : 700, e));
                            sg.bigo.ads.common.k.a.a(0, "AndroidNetClient", cVar + ", error = " + e.getMessage());
                            g.a(r6);
                            if (dVar != null) {
                                dVar.f18604a.disconnect();
                            }
                            TrafficStats.clearThreadStatsTag();
                            return;
                        } catch (Throwable th) {
                            th = th;
                            r6 = a3;
                            if (z) {
                                g.a(r6);
                                if (dVar != null) {
                                    dVar.f18604a.disconnect();
                                }
                            }
                            TrafficStats.clearThreadStatsTag();
                            throw th;
                        }
                    } else {
                        String str = b2 != null ? b2.f18613d : null;
                        InputStream errorStream = dVar.f18604a.getErrorStream();
                        if (TextUtils.isEmpty(str)) {
                            str = g.a(errorStream);
                        }
                        StringBuilder sb = new StringBuilder();
                        if (!TextUtils.isEmpty(str)) {
                            sb.append(str);
                            sb.append(", ");
                        }
                        sb.append("responseCode is ");
                        sb.append(dVar.f18605b);
                        sb.append(", validate fail.");
                        sg.bigo.ads.common.k.a.a(0, "AndroidNetClient", cVar + ", responseCode = " + dVar.f18605b + ", is invalid.");
                        a(bVar, cVar, new sg.bigo.ads.common.l.e(dVar.f18605b, sb.toString()));
                        z2 = true;
                        inputStream = errorStream;
                    }
                    if (z || z2) {
                        g.a((Closeable) inputStream);
                        dVar.f18604a.disconnect();
                    }
                    TrafficStats.clearThreadStatsTag();
                } catch (Exception e3) {
                    e = e3;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e4) {
            e = e4;
            dVar = null;
        } catch (Throwable th3) {
            th = th3;
            dVar = null;
        }
    }

    private static void a(sg.bigo.ads.common.l.b<sg.bigo.ads.common.l.b.c, sg.bigo.ads.common.l.c.c> bVar, c cVar, sg.bigo.ads.common.l.c.c cVar2) {
        if (!cVar.b()) {
            cVar.f18596a.f18630f.c();
        }
        bVar.a((sg.bigo.ads.common.l.b<sg.bigo.ads.common.l.b.c, sg.bigo.ads.common.l.c.c>) cVar.f18596a, (sg.bigo.ads.common.l.b.c) cVar2);
    }

    private static void a(sg.bigo.ads.common.l.b<sg.bigo.ads.common.l.b.c, sg.bigo.ads.common.l.c.c> bVar, c cVar, h hVar) {
        if (!cVar.b()) {
            T t = cVar.f18596a.f18630f;
            if (hVar.getClass() == h.class) {
                t.b();
            } else if (hVar.getClass() == sg.bigo.ads.common.l.e.class) {
                t.c();
            }
        }
        bVar.a((sg.bigo.ads.common.l.b<sg.bigo.ads.common.l.b.c, sg.bigo.ads.common.l.c.c>) cVar.f18596a, hVar);
    }

    @Override // sg.bigo.ads.common.l.d
    public final void a(sg.bigo.ads.common.l.b.c cVar, sg.bigo.ads.common.l.b bVar) {
        new e(cVar.f18631g, cVar, bVar) { // from class: sg.bigo.ads.common.l.a.a.1
            @Override // sg.bigo.ads.common.l.a.e
            protected final void a(sg.bigo.ads.common.l.b.c cVar2, sg.bigo.ads.common.l.b bVar2) {
                a.this.a(cVar2, (sg.bigo.ads.common.l.b<sg.bigo.ads.common.l.b.c, sg.bigo.ads.common.l.c.c>) bVar2, true);
            }
        }.j();
    }

    final void a(sg.bigo.ads.common.l.b.c cVar, sg.bigo.ads.common.l.b<sg.bigo.ads.common.l.b.c, sg.bigo.ads.common.l.c.c> bVar, boolean z) {
        a(new c(cVar, this.f18590a, this.f18591b), bVar, z);
    }

    @Override // sg.bigo.ads.common.l.d
    public final void b(sg.bigo.ads.common.l.b.c cVar, sg.bigo.ads.common.l.b bVar) {
        new e(cVar.f18631g, cVar, bVar) { // from class: sg.bigo.ads.common.l.a.a.2
            @Override // sg.bigo.ads.common.l.a.e
            protected final void a(sg.bigo.ads.common.l.b.c cVar2, sg.bigo.ads.common.l.b bVar2) {
                a.this.a(cVar2, (sg.bigo.ads.common.l.b<sg.bigo.ads.common.l.b.c, sg.bigo.ads.common.l.c.c>) bVar2, true);
            }
        }.j();
    }

    @Override // sg.bigo.ads.common.l.d
    public final void c(sg.bigo.ads.common.l.b.c cVar, sg.bigo.ads.common.l.b bVar) {
        a(cVar, (sg.bigo.ads.common.l.b<sg.bigo.ads.common.l.b.c, sg.bigo.ads.common.l.c.c>) bVar, false);
    }
}
