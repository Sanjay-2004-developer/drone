package sg.bigo.ads.controller.p487f;

import android.os.SystemClock;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.api.p454a.InterfaceC9001k;
import sg.bigo.ads.common.p456b.C9026b;
import sg.bigo.ads.core.p498d.C9252a;

/* renamed from: sg.bigo.ads.controller.f.h */
/* loaded from: classes4.dex */
public final class C9200h implements C9026b.a {

    /* renamed from: f */
    private static final C9200h f27024f = new C9200h();

    /* renamed from: h */
    private boolean f27031h;

    /* renamed from: i */
    private long f27032i;

    /* renamed from: j */
    private long f27033j;

    /* renamed from: a */
    public boolean f27025a = false;

    /* renamed from: b */
    long f27026b = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;

    /* renamed from: g */
    private long f27030g = 21600000;

    /* renamed from: c */
    long f27027c = 0;

    /* renamed from: d */
    long f27028d = 0;

    /* renamed from: e */
    public final a f27029e = new a();

    /* renamed from: sg.bigo.ads.controller.f.h$a */
    public class a {

        /* renamed from: a */
        final long f27034a = System.currentTimeMillis();

        /* renamed from: b */
        long f27035b = System.currentTimeMillis();

        /* renamed from: c */
        long f27036c = System.currentTimeMillis();

        public a() {
        }

        /* renamed from: a */
        public final String m30933a(String str) {
            boolean z;
            boolean z2;
            boolean z3;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("start_ts", Long.valueOf(this.f27036c));
                C9200h c9200h = C9200h.this;
                jSONObject.putOpt("total_duration", Long.valueOf(c9200h.f27027c + c9200h.m30932b()));
                C9200h c9200h2 = C9200h.this;
                long m30932b = c9200h2.m30932b();
                if (m30932b > c9200h2.f27026b) {
                    c9200h2.f27028d = m30932b;
                } else {
                    m30932b = c9200h2.f27028d;
                }
                jSONObject.putOpt("close_duration", Long.valueOf(m30932b));
                z = C9199g.this.f27019c;
                jSONObject.putOpt("front_total_req_times", Long.valueOf(z ? r2.f27020a.getAndAdd(1) : r2.f27020a.get()));
                z2 = C9199g.this.f27019c;
                jSONObject.putOpt("back_total_req_times", Long.valueOf(!z2 ? r2.f27021b.getAndAdd(1) : r2.f27021b.get()));
                z3 = C9199g.this.f27019c;
                jSONObject.putOpt("close_front_req_times", Long.valueOf(z3 ? r9.f27022c.getAndAdd(1) : r9.f27022c.get()));
                jSONObject.putOpt("req_status", Long.valueOf(C9200h.m30929a(C9200h.this)));
            } catch (JSONException unused) {
            }
            return jSONObject.toString();
        }
    }

    private C9200h() {
        C9026b.m30245a().f26109d = this;
    }

    /* renamed from: a */
    static /* synthetic */ int m30929a(C9200h c9200h) {
        return c9200h.f27031h ? 1 : 2;
    }

    /* renamed from: a */
    public static C9200h m30930a() {
        return f27024f;
    }

    @Override // sg.bigo.ads.common.p456b.C9026b.a
    /* renamed from: a */
    public final void mo30248a(long j2, long j3) {
        this.f27031h = true;
        this.f27032i = j2;
        this.f27029e.f27035b = j3;
        long j4 = this.f27030g;
        if (j4 > 0) {
            long j5 = this.f27033j;
            if (j5 > 0 && j2 - j5 >= j4) {
                this.f27027c = 0L;
                this.f27028d = 0L;
                this.f27029e.f27036c = System.currentTimeMillis();
                C9199g.m30925a().f27018a.clear();
            }
        }
        if (this.f27029e.f27036c == 0) {
            this.f27029e.f27036c = System.currentTimeMillis();
        }
        C9199g.m30925a().m30928a(true);
    }

    /* renamed from: a */
    public final void m30931a(InterfaceC9001k interfaceC9001k) {
        this.f27025a = interfaceC9001k.mo30032a();
        this.f27026b = interfaceC9001k.mo30033b();
        this.f27030g = interfaceC9001k.mo30034c();
    }

    @Override // sg.bigo.ads.common.p456b.C9026b.a
    /* renamed from: a */
    public final void mo30249a(boolean z, long j2, long j3, long j4) {
        this.f27031h = false;
        this.f27033j = j3;
        this.f27032i = 0L;
        long j5 = j3 - j2;
        if (j5 > 0 && j5 > this.f27026b) {
            this.f27027c += j5;
            this.f27028d = j5;
            if (this.f27025a) {
                C9252a.m31117a(z ? 1 : 2, j4, j5);
            }
        }
        C9199g.m30925a().m30928a(false);
    }

    /* renamed from: b */
    final long m30932b() {
        long j2 = this.f27032i;
        if (j2 <= 0) {
            return 0L;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime() - j2;
        if (elapsedRealtime <= 0 || elapsedRealtime <= this.f27026b) {
            return 0L;
        }
        return elapsedRealtime;
    }
}
