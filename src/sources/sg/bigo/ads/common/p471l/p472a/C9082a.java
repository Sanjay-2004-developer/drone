package sg.bigo.ads.common.p471l.p472a;

import android.net.TrafficStats;
import android.text.TextUtils;
import com.google.common.net.HttpHeaders;
import java.io.Closeable;
import java.io.InputStream;
import java.net.SocketTimeoutException;
import org.apache.http.conn.ConnectTimeoutException;
import sg.bigo.ads.common.InterfaceC9053e;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.p471l.AbstractC9087b;
import sg.bigo.ads.common.p471l.C9098e;
import sg.bigo.ads.common.p471l.C9101h;
import sg.bigo.ads.common.p471l.C9102i;
import sg.bigo.ads.common.p471l.InterfaceC9097d;
import sg.bigo.ads.common.p471l.p472a.C9085d;
import sg.bigo.ads.common.p471l.p473b.AbstractC9090c;
import sg.bigo.ads.common.p471l.p474c.C9093a;
import sg.bigo.ads.common.p471l.p474c.InterfaceC9095c;
import sg.bigo.ads.common.utils.C9122g;

/* renamed from: sg.bigo.ads.common.l.a.a */
/* loaded from: classes4.dex */
public final class C9082a implements InterfaceC9097d {

    /* renamed from: a */
    private final C9083b f26362a = new C9083b();

    /* renamed from: b */
    private final InterfaceC9053e f26363b;

    /* renamed from: sg.bigo.ads.common.l.a.a$a */
    static class a implements Closeable {

        /* renamed from: a */
        private final C9085d f26366a;

        public a(C9085d c9085d) {
            this.f26366a = c9085d;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            C9085d c9085d = this.f26366a;
            if (c9085d != null) {
                c9085d.f26376a.disconnect();
            }
        }
    }

    public C9082a(InterfaceC9053e interfaceC9053e) {
        this.f26363b = interfaceC9053e;
        RunnableC9086e.m30568i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private void m30541a(C9084c c9084c, AbstractC9087b<AbstractC9090c, InterfaceC9095c> abstractC9087b, boolean z) {
        C9085d c9085d;
        InputStream inputStream;
        TrafficStats.setThreadStatsTag(9999000);
        boolean z2 = false;
        try {
            try {
                c9085d = new C9085d(c9084c);
                try {
                    C9085d.a m30557b = c9085d.m30557b();
                    if (m30557b != null) {
                        abstractC9087b.mo30571a(c9084c.f26368a, m30557b.f26383b, m30557b.f26386e);
                        if (m30557b.f26384c == 0 && m30557b.f26382a != null) {
                            this.f26362a.m30549a(c9084c.f26369b, m30557b.f26382a);
                            try {
                                C9084c m30553a = c9084c.m30553a(m30557b.f26382a);
                                C9080a.m30531a(0, 3, "AndroidNetClient", "process redirect, " + m30557b.f26382a);
                                if (c9084c.f26370c) {
                                    c9084c.f26368a.m30580a(HttpHeaders.ACCEPT_ENCODING);
                                }
                                m30541a(m30553a, abstractC9087b, z);
                                C9122g.m30740a((Closeable) null);
                                c9085d.f26376a.disconnect();
                                TrafficStats.clearThreadStatsTag();
                                return;
                            } catch (C9102i unused) {
                            }
                        }
                    }
                    if (abstractC9087b.mo30572a((AbstractC9087b<AbstractC9090c, InterfaceC9095c>) c9084c.f26368a, c9085d.f26377b)) {
                        C9080a.m30531a(0, 3, "AndroidNetClient", c9084c + ", responseCode = " + c9085d.f26377b + ", is valid.");
                        InputStream m30556a = c9085d.m30556a();
                        try {
                            m30542a(abstractC9087b, c9084c, abstractC9087b.mo30373a(new C9093a(c9084c.f26368a.f26401e, c9085d.f26377b, m30556a, c9085d.f26378c, z ? null : new a(c9085d))));
                            inputStream = m30556a;
                        } catch (Exception e2) {
                            e = e2;
                            r6 = m30556a;
                            m30543a(abstractC9087b, c9084c, new C9101h(e instanceof SocketTimeoutException ? 702 : e instanceof ConnectTimeoutException ? 701 : 700, e));
                            C9080a.m30532a(0, "AndroidNetClient", c9084c + ", error = " + e.getMessage());
                            C9122g.m30740a(r6);
                            if (c9085d != null) {
                                c9085d.f26376a.disconnect();
                            }
                            TrafficStats.clearThreadStatsTag();
                            return;
                        } catch (Throwable th) {
                            th = th;
                            r6 = m30556a;
                            if (z) {
                                C9122g.m30740a(r6);
                                if (c9085d != null) {
                                    c9085d.f26376a.disconnect();
                                }
                            }
                            TrafficStats.clearThreadStatsTag();
                            throw th;
                        }
                    } else {
                        String str = m30557b != null ? m30557b.f26385d : null;
                        InputStream errorStream = c9085d.f26376a.getErrorStream();
                        if (TextUtils.isEmpty(str)) {
                            str = C9122g.m30739a(errorStream);
                        }
                        StringBuilder sb = new StringBuilder();
                        if (!TextUtils.isEmpty(str)) {
                            sb.append(str);
                            sb.append(", ");
                        }
                        sb.append("responseCode is ");
                        sb.append(c9085d.f26377b);
                        sb.append(", validate fail.");
                        C9080a.m30532a(0, "AndroidNetClient", c9084c + ", responseCode = " + c9085d.f26377b + ", is invalid.");
                        m30543a(abstractC9087b, c9084c, new C9098e(c9085d.f26377b, sb.toString()));
                        z2 = true;
                        inputStream = errorStream;
                    }
                    if (z || z2) {
                        C9122g.m30740a((Closeable) inputStream);
                        c9085d.f26376a.disconnect();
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
            c9085d = null;
        } catch (Throwable th3) {
            th = th3;
            c9085d = null;
        }
    }

    /* renamed from: a */
    private static void m30542a(AbstractC9087b<AbstractC9090c, InterfaceC9095c> abstractC9087b, C9084c c9084c, InterfaceC9095c interfaceC9095c) {
        if (!c9084c.m30554b()) {
            c9084c.f26368a.f26402f.mo30538c();
        }
        abstractC9087b.mo30374a((AbstractC9087b<AbstractC9090c, InterfaceC9095c>) c9084c.f26368a, (AbstractC9090c) interfaceC9095c);
    }

    /* renamed from: a */
    private static void m30543a(AbstractC9087b<AbstractC9090c, InterfaceC9095c> abstractC9087b, C9084c c9084c, C9101h c9101h) {
        if (!c9084c.m30554b()) {
            T t = c9084c.f26368a.f26402f;
            if (c9101h.getClass() == C9101h.class) {
                t.mo30537b();
            } else if (c9101h.getClass() == C9098e.class) {
                t.mo30538c();
            }
        }
        abstractC9087b.mo30375a((AbstractC9087b<AbstractC9090c, InterfaceC9095c>) c9084c.f26368a, c9101h);
    }

    @Override // sg.bigo.ads.common.p471l.InterfaceC9097d
    /* renamed from: a */
    public final void mo30544a(AbstractC9090c abstractC9090c, AbstractC9087b abstractC9087b) {
        new RunnableC9086e(abstractC9090c.f26403g, abstractC9090c, abstractC9087b) { // from class: sg.bigo.ads.common.l.a.a.1
            @Override // sg.bigo.ads.common.p471l.p472a.RunnableC9086e
            /* renamed from: a */
            protected final void mo30548a(AbstractC9090c abstractC9090c2, AbstractC9087b abstractC9087b2) {
                C9082a.this.m30545a(abstractC9090c2, (AbstractC9087b<AbstractC9090c, InterfaceC9095c>) abstractC9087b2, true);
            }
        }.m30569j();
    }

    /* renamed from: a */
    final void m30545a(AbstractC9090c abstractC9090c, AbstractC9087b<AbstractC9090c, InterfaceC9095c> abstractC9087b, boolean z) {
        m30541a(new C9084c(abstractC9090c, this.f26362a, this.f26363b), abstractC9087b, z);
    }

    @Override // sg.bigo.ads.common.p471l.InterfaceC9097d
    /* renamed from: b */
    public final void mo30546b(AbstractC9090c abstractC9090c, AbstractC9087b abstractC9087b) {
        new RunnableC9086e(abstractC9090c.f26403g, abstractC9090c, abstractC9087b) { // from class: sg.bigo.ads.common.l.a.a.2
            @Override // sg.bigo.ads.common.p471l.p472a.RunnableC9086e
            /* renamed from: a */
            protected final void mo30548a(AbstractC9090c abstractC9090c2, AbstractC9087b abstractC9087b2) {
                C9082a.this.m30545a(abstractC9090c2, (AbstractC9087b<AbstractC9090c, InterfaceC9095c>) abstractC9087b2, true);
            }
        }.m30569j();
    }

    @Override // sg.bigo.ads.common.p471l.InterfaceC9097d
    /* renamed from: c */
    public final void mo30547c(AbstractC9090c abstractC9090c, AbstractC9087b abstractC9087b) {
        m30545a(abstractC9090c, (AbstractC9087b<AbstractC9090c, InterfaceC9095c>) abstractC9087b, false);
    }
}
