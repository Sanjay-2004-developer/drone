package sg.bigo.ads.controller.a;

import android.text.TextUtils;
import com.amazon.device.ads.DtbConstants;
import java.util.concurrent.atomic.AtomicBoolean;
import sg.bigo.ads.common.utils.q;
import sg.bigo.ads.common.utils.t;

/* loaded from: classes4.dex */
public final class e implements sg.bigo.ads.common.l.a {

    /* renamed from: a, reason: collision with root package name */
    public i f18881a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f18882b;

    /* renamed from: c, reason: collision with root package name */
    public String f18883c;

    /* renamed from: d, reason: collision with root package name */
    f f18884d;

    /* renamed from: g, reason: collision with root package name */
    private final a f18887g;

    /* renamed from: h, reason: collision with root package name */
    private final sg.bigo.ads.controller.a.a.b f18888h;

    /* renamed from: i, reason: collision with root package name */
    private final sg.bigo.ads.common.e f18889i;

    /* renamed from: j, reason: collision with root package name */
    private final sg.bigo.ads.api.a.e f18890j;

    /* renamed from: k, reason: collision with root package name */
    private final String f18891k;

    /* renamed from: l, reason: collision with root package name */
    private String f18892l;

    /* renamed from: m, reason: collision with root package name */
    private i f18893m;

    /* renamed from: n, reason: collision with root package name */
    private final boolean f18894n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f18895o;

    /* renamed from: p, reason: collision with root package name */
    private final AtomicBoolean f18896p = new AtomicBoolean(false);

    /* renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f18885e = new AtomicBoolean(false);

    /* renamed from: f, reason: collision with root package name */
    public final Runnable f18886f = new Runnable() { // from class: sg.bigo.ads.controller.a.e.1
        @Override // java.lang.Runnable
        public final void run() {
            sg.bigo.ads.common.k.a.a(0, 3, "AntiBan", "[bigo url] run timeout task");
            e.this.b();
        }
    };

    public e(a aVar, sg.bigo.ads.common.e eVar, sg.bigo.ads.api.a.e eVar2, String str) {
        boolean z = false;
        this.f18887g = aVar;
        this.f18889i = eVar;
        this.f18890j = eVar2;
        this.f18891k = str;
        str.hashCode();
        if (str.equals("/Ad/GetSDKConfig")) {
            this.f18888h = aVar.f18773g;
            z = true;
        } else {
            this.f18888h = !str.equals("/Ad/ReportUniBaina") ? aVar.f18775i : aVar.f18774h;
        }
        this.f18894n = z;
    }

    @Override // sg.bigo.ads.common.l.a
    public final String a() {
        f fVar;
        f fVar2;
        if (q.a((CharSequence) this.f18892l)) {
            String x = this.f18889i.x();
            d a2 = this.f18888h.a(x, this.f18890j.n());
            this.f18895o = this.f18887g.f18770a;
            this.f18882b = this.f18887g.f18771e;
            this.f18883c = this.f18887g.f18772f;
            this.f18881a = a2.f18878a;
            this.f18893m = this.f18888h.f18785a;
            String a3 = this.f18881a.a();
            String str = this.f18891k;
            t.a();
            this.f18892l = DtbConstants.HTTPS + a3 + str;
            if (a2.f18880c && (fVar2 = this.f18884d) != null) {
                fVar2.a(this.f18891k);
            }
            if (a2.f18879b && (fVar = this.f18884d) != null) {
                fVar.a(x, this.f18894n);
            }
        }
        return this.f18892l;
    }

    @Override // sg.bigo.ads.common.l.a
    public final void b() {
        f fVar;
        boolean z = false;
        if (!this.f18896p.compareAndSet(false, true)) {
            sg.bigo.ads.common.k.a.a(0, 3, "AntiBan", "[bigo url] mark fail do nth, it has marked.");
            return;
        }
        sg.bigo.ads.common.f.c.a(this.f18886f);
        String d2 = d();
        sg.bigo.ads.common.k.a.a(0, 3, "AntiBan", "[bigo url] mark fail, url is " + this.f18892l);
        sg.bigo.ads.controller.a.a.b bVar = this.f18888h;
        if (bVar.f18786b != null && (z = TextUtils.equals(d2, bVar.f18786b.a()))) {
            bVar.f18787c++;
        }
        if (z && (fVar = this.f18884d) != null) {
            fVar.a(this.f18891k);
        }
    }

    @Override // sg.bigo.ads.common.l.a
    public final void c() {
        f fVar;
        boolean z = false;
        if (!this.f18896p.compareAndSet(false, true)) {
            sg.bigo.ads.common.k.a.a(0, 3, "AntiBan", "[bigo url] mark success do nth, it has marked.");
            return;
        }
        sg.bigo.ads.common.f.c.a(this.f18886f);
        String d2 = d();
        sg.bigo.ads.common.k.a.a(0, 3, "AntiBan", "[bigo url] mark success, url is " + this.f18892l);
        sg.bigo.ads.controller.a.a.b bVar = this.f18888h;
        if (bVar.f18786b != null) {
            boolean z2 = TextUtils.equals(d2, bVar.f18786b.a()) && bVar.f18787c > 0;
            if (z2) {
                bVar.f18787c = 0;
            }
            z = z2;
        }
        if (z && (fVar = this.f18884d) != null) {
            fVar.a(this.f18891k);
        }
    }

    @Override // sg.bigo.ads.common.l.a
    public final String d() {
        i iVar = this.f18881a;
        return iVar != null ? iVar.a() : "";
    }

    @Override // sg.bigo.ads.common.l.a
    public final String e() {
        i iVar = this.f18893m;
        return iVar != null ? iVar.a() : "";
    }
}
