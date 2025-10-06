package sg.bigo.ads.controller.f;

import android.os.SystemClock;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.api.a.k;
import sg.bigo.ads.common.b.b;

/* loaded from: classes4.dex */
public final class h implements b.a {

    /* renamed from: f, reason: collision with root package name */
    private static final h f19160f = new h();

    /* renamed from: h, reason: collision with root package name */
    private boolean f19167h;

    /* renamed from: i, reason: collision with root package name */
    private long f19168i;

    /* renamed from: j, reason: collision with root package name */
    private long f19169j;

    /* renamed from: a, reason: collision with root package name */
    public boolean f19161a = false;

    /* renamed from: b, reason: collision with root package name */
    long f19162b = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;

    /* renamed from: g, reason: collision with root package name */
    private long f19166g = 21600000;

    /* renamed from: c, reason: collision with root package name */
    long f19163c = 0;

    /* renamed from: d, reason: collision with root package name */
    long f19164d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final a f19165e = new a();

    public class a {

        /* renamed from: a, reason: collision with root package name */
        final long f19170a = System.currentTimeMillis();

        /* renamed from: b, reason: collision with root package name */
        long f19171b = System.currentTimeMillis();

        /* renamed from: c, reason: collision with root package name */
        long f19172c = System.currentTimeMillis();

        public a() {
        }

        public final String a(String str) {
            boolean z;
            boolean z2;
            boolean z3;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("start_ts", Long.valueOf(this.f19172c));
                h hVar = h.this;
                jSONObject.putOpt("total_duration", Long.valueOf(hVar.f19163c + hVar.b()));
                h hVar2 = h.this;
                long b2 = hVar2.b();
                if (b2 > hVar2.f19162b) {
                    hVar2.f19164d = b2;
                } else {
                    b2 = hVar2.f19164d;
                }
                jSONObject.putOpt("close_duration", Long.valueOf(b2));
                z = g.this.f19155c;
                jSONObject.putOpt("front_total_req_times", Long.valueOf(z ? r2.f19156a.getAndAdd(1) : r2.f19156a.get()));
                z2 = g.this.f19155c;
                jSONObject.putOpt("back_total_req_times", Long.valueOf(!z2 ? r2.f19157b.getAndAdd(1) : r2.f19157b.get()));
                z3 = g.this.f19155c;
                jSONObject.putOpt("close_front_req_times", Long.valueOf(z3 ? r9.f19158c.getAndAdd(1) : r9.f19158c.get()));
                jSONObject.putOpt("req_status", Long.valueOf(h.a(h.this)));
            } catch (JSONException unused) {
            }
            return jSONObject.toString();
        }
    }

    private h() {
        sg.bigo.ads.common.b.b.a().f18337d = this;
    }

    static /* synthetic */ int a(h hVar) {
        return hVar.f19167h ? 1 : 2;
    }

    public static h a() {
        return f19160f;
    }

    @Override // sg.bigo.ads.common.b.b.a
    public final void a(long j2, long j3) {
        this.f19167h = true;
        this.f19168i = j2;
        this.f19165e.f19171b = j3;
        long j4 = this.f19166g;
        if (j4 > 0) {
            long j5 = this.f19169j;
            if (j5 > 0 && j2 - j5 >= j4) {
                this.f19163c = 0L;
                this.f19164d = 0L;
                this.f19165e.f19172c = System.currentTimeMillis();
                g.a().f19154a.clear();
            }
        }
        if (this.f19165e.f19172c == 0) {
            this.f19165e.f19172c = System.currentTimeMillis();
        }
        g.a().a(true);
    }

    public final void a(k kVar) {
        this.f19161a = kVar.a();
        this.f19162b = kVar.b();
        this.f19166g = kVar.c();
    }

    @Override // sg.bigo.ads.common.b.b.a
    public final void a(boolean z, long j2, long j3, long j4) {
        this.f19167h = false;
        this.f19169j = j3;
        this.f19168i = 0L;
        long j5 = j3 - j2;
        if (j5 > 0 && j5 > this.f19162b) {
            this.f19163c += j5;
            this.f19164d = j5;
            if (this.f19161a) {
                sg.bigo.ads.core.d.a.a(z ? 1 : 2, j4, j5);
            }
        }
        g.a().a(false);
    }

    final long b() {
        long j2 = this.f19168i;
        if (j2 <= 0) {
            return 0L;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime() - j2;
        if (elapsedRealtime <= 0 || elapsedRealtime <= this.f19162b) {
            return 0L;
        }
        return elapsedRealtime;
    }
}
