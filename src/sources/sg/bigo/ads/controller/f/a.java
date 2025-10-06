package sg.bigo.ads.controller.f;

import android.content.ContentValues;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import androidx.work.PeriodicWorkRequest;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import sg.bigo.ads.api.AdConfig;
import sg.bigo.ads.api.a.i;
import sg.bigo.ads.api.core.g;
import sg.bigo.ads.common.utils.q;
import sg.bigo.ads.common.utils.t;
import sg.bigo.ads.controller.f.e;
import sg.bigo.ads.controller.h.a;
import sg.bigo.ads.core.a.c;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* loaded from: classes4.dex */
public final class a implements sg.bigo.ads.controller.d<sg.bigo.ads.api.core.c, i>, a.InterfaceC0358a {

    /* renamed from: a, reason: collision with root package name */
    final Context f19062a;

    /* renamed from: b, reason: collision with root package name */
    final sg.bigo.ads.controller.b.c f19063b;

    /* renamed from: c, reason: collision with root package name */
    final sg.bigo.ads.controller.b.f f19064c;

    /* renamed from: d, reason: collision with root package name */
    final sg.bigo.ads.controller.a.b f19065d;

    /* renamed from: e, reason: collision with root package name */
    public final d f19066e;

    /* renamed from: f, reason: collision with root package name */
    final e f19067f;

    /* renamed from: g, reason: collision with root package name */
    public f f19068g;

    /* renamed from: h, reason: collision with root package name */
    final LinkedList<C0355a<? extends sg.bigo.ads.api.b>> f19069h;

    /* renamed from: i, reason: collision with root package name */
    final SparseArray<C0355a<sg.bigo.ads.controller.i.i>> f19070i;

    /* renamed from: j, reason: collision with root package name */
    public long f19071j;

    /* renamed from: l, reason: collision with root package name */
    final b f19073l;

    /* renamed from: n, reason: collision with root package name */
    private final sg.bigo.ads.controller.c f19075n;

    /* renamed from: m, reason: collision with root package name */
    private final AtomicBoolean f19074m = new AtomicBoolean(false);

    /* renamed from: k, reason: collision with root package name */
    boolean f19072k = true;

    /* renamed from: sg.bigo.ads.controller.f.a$a, reason: collision with other inner class name */
    public static class C0355a<T> {

        /* renamed from: a, reason: collision with root package name */
        final T f19103a;

        /* renamed from: b, reason: collision with root package name */
        final sg.bigo.ads.controller.b f19104b;

        private C0355a(T t, sg.bigo.ads.controller.b bVar) {
            this.f19103a = t;
            this.f19104b = bVar;
        }

        /* synthetic */ C0355a(Object obj, sg.bigo.ads.controller.b bVar, byte b2) {
            this(obj, bVar);
        }
    }

    public class b implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        private volatile int f19106b = 0;

        /* renamed from: c, reason: collision with root package name */
        private boolean f19107c = true;

        public b() {
        }

        static /* synthetic */ void a(b bVar) {
            if (bVar.f19106b == 2) {
                sg.bigo.ads.common.k.a.a(0, 3, "PrefetchConfigTask", "Task resumed.");
                bVar.a();
            }
        }

        final void a() {
            if (this.f19106b == 0 || this.f19106b == 2) {
                sg.bigo.ads.common.k.a.a(0, 3, "PrefetchConfigTask", "Task set.");
                sg.bigo.ads.common.f.c.a(3, this, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                this.f19106b = 1;
            }
        }

        final void b() {
            if (this.f19106b == 1 || this.f19106b == 2) {
                if (this.f19106b == 1) {
                    sg.bigo.ads.common.f.c.a(this);
                }
                sg.bigo.ads.common.k.a.a(0, 3, "PrefetchConfigTask", "Task canceled.");
                this.f19106b = 3;
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (!sg.bigo.ads.common.b.c.d()) {
                b();
                return;
            }
            if (!this.f19107c || a.this.f19072k) {
                sg.bigo.ads.common.k.a.a(0, 3, "PrefetchConfigTask", "Start to execute task.");
                this.f19106b = 4;
                a.this.f19067f.a(new e.a() { // from class: sg.bigo.ads.controller.f.a.b.1
                    @Override // sg.bigo.ads.controller.f.e.a
                    public final void a(int i2) {
                        sg.bigo.ads.core.a.c cVar;
                        sg.bigo.ads.core.a.c cVar2;
                        a.a(a.this, 1);
                        cVar = c.a.f19298a;
                        cVar.b();
                        cVar2 = c.a.f19298a;
                        cVar2.a();
                    }

                    @Override // sg.bigo.ads.controller.f.e.a
                    public final void a(int i2, int i3, String str) {
                        sg.bigo.ads.core.a.c cVar;
                        sg.bigo.ads.core.a.c cVar2;
                        if (a.this.f19063b.D()) {
                            cVar = c.a.f19298a;
                            cVar.b();
                            cVar2 = c.a.f19298a;
                            cVar2.a();
                        }
                    }
                }, 0);
            } else {
                this.f19107c = false;
                sg.bigo.ads.common.k.a.b("PrefetchConfigTask", "The network is unavailable now. Task paused.");
                this.f19106b = 2;
            }
        }
    }

    public a(Context context, AdConfig adConfig) {
        sg.bigo.ads.controller.c cVar = new sg.bigo.ads.controller.c() { // from class: sg.bigo.ads.controller.f.a.1
            @Override // sg.bigo.ads.controller.d
            public final void a(int i2, int i3, int i4, String str, Object obj) {
                sg.bigo.ads.common.k.a.a(0, "AdController", "sdk config fetch error, seq=" + i2 + ", code=" + i3 + ", subCode=" + i4 + ", message=" + str);
            }

            @Override // sg.bigo.ads.controller.d
            public final /* synthetic */ void a(int i2, String str) {
                sg.bigo.ads.common.k.a.a(0, 3, "AdController", "sdk config fetch success, seqId=" + i2 + ", data=" + str);
            }
        };
        this.f19075n = cVar;
        this.f19062a = context;
        sg.bigo.ads.controller.b.c cVar2 = new sg.bigo.ads.controller.b.c(context);
        this.f19063b = cVar2;
        sg.bigo.ads.api.a.f.f18255a = cVar2;
        sg.bigo.ads.controller.b.f fVar = new sg.bigo.ads.controller.b.f(context);
        this.f19064c = fVar;
        d dVar = new d(context, adConfig, cVar2);
        this.f19066e = dVar;
        sg.bigo.ads.controller.a.b bVar = new sg.bigo.ads.controller.a.b(context, dVar, cVar2);
        this.f19065d = bVar;
        bVar.f18847g = cVar;
        sg.bigo.ads.common.l.a.e.a(bVar.f18841a.f18779m);
        sg.bigo.ads.common.l.g.f18654a = new sg.bigo.ads.common.l.a.a(dVar);
        this.f19067f = new e(cVar2, fVar, dVar, bVar);
        this.f19069h = new LinkedList<>();
        this.f19070i = new SparseArray<>();
        this.f19073l = new b();
    }

    static /* synthetic */ void a(a aVar, int i2) {
        if (q.a((CharSequence) aVar.f19066e.f19114c.v()) || aVar.f19074m.getAndSet(true)) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long k2 = sg.bigo.ads.common.o.a.k();
        long elapsedRealtime = aVar.f19071j == 0 ? -1L : SystemClock.elapsedRealtime() - aVar.f19071j;
        if (currentTimeMillis - k2 >= PeriodicWorkRequest.MIN_PERIODIC_FLEX_MILLIS) {
            sg.bigo.ads.core.d.a.a(elapsedRealtime, i2, sg.bigo.ads.common.o.a.q());
            sg.bigo.ads.common.o.a.e(currentTimeMillis);
        }
    }

    static /* synthetic */ void a(a aVar, final C0355a c0355a) {
        sg.bigo.ads.core.a.c cVar;
        if (!aVar.f19063b.f()) {
            aVar.a(c0355a, 1005, 10004, "The ad is disable.");
            return;
        }
        sg.bigo.ads.common.f.c.a(3, new Runnable() { // from class: sg.bigo.ads.controller.f.a.8
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                i a2 = a.this.f19064c.a(((sg.bigo.ads.api.b) c0355a.f19103a).f18256a);
                if (a2 != null ? a2.v() : false) {
                    a.this.f19069h.addFirst(c0355a);
                } else {
                    a.this.f19069h.offer(c0355a);
                }
                a.this.a();
            }
        });
        cVar = c.a.f19298a;
        cVar.c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    final void a() {
        C0355a<? extends sg.bigo.ads.api.b> poll;
        int i2;
        String str;
        boolean z;
        sg.bigo.ads.api.core.c a2;
        while (this.f19070i.size() < this.f19063b.t() && (poll = this.f19069h.poll()) != null) {
            i a3 = this.f19064c.a(((sg.bigo.ads.api.b) poll.f19103a).f18256a);
            String str2 = ((sg.bigo.ads.api.b) poll.f19103a).f18257b;
            byte b2 = 0;
            if (a3 == null) {
                sg.bigo.ads.common.k.a.a(0, "AdController", "scheduleRequest error, slot is empty, slot id=" + ((sg.bigo.ads.api.b) poll.f19103a).f18256a);
                i2 = 10006;
                str = "Invalid ad slot id.";
            } else if (!a3.l()) {
                sg.bigo.ads.common.k.a.a(0, "AdController", "schedule next request, slot is disable, slot id=" + ((sg.bigo.ads.api.b) poll.f19103a).f18256a);
                i2 = 10005;
                str = "The ad is disable.";
            } else {
                if (a3.b() == ((sg.bigo.ads.api.b) poll.f19103a).c()) {
                    boolean v = a3.v();
                    if (!v && !TextUtils.isEmpty(str2)) {
                        sg.bigo.ads.common.k.a.a(0, "AdController", "requsting an ordinary ad with server bidding payload.");
                    }
                    if (sg.bigo.ads.api.core.b.d(a3.b())) {
                        sg.bigo.ads.common.o.a.f(a3.k());
                        int a4 = a3.p().a("splash_impression_limit");
                        if (a4 <= 0) {
                            z = true;
                        } else {
                            z = sg.bigo.ads.common.o.a.e(a3.k()) < a4;
                            if (!z) {
                                sg.bigo.ads.common.k.a.b("AdController", "The maximum number of ad impressions for the day (" + a4 + ") has been reached.");
                            }
                        }
                        if (!z) {
                            i2 = 10008;
                            str = "The maximum number of ad impressions for the day has been reached.";
                        } else if (!v && (a2 = sg.bigo.ads.controller.c.a.a(a3, ((sg.bigo.ads.api.b) poll.f19103a).f18262g)) != null) {
                            if (a2.G()) {
                                sg.bigo.ads.controller.c.a.a(a3.k());
                            } else {
                                sg.bigo.ads.common.k.a.a("AdController", "Succeed to load splash ads from local db.");
                                g.a aVar = new g.a(a2, a3, (sg.bigo.ads.api.b) poll.f19103a);
                                aVar.f18302a = this.f19066e;
                                poll.f19104b.a(-1, aVar.a());
                            }
                        }
                    }
                    sg.bigo.ads.controller.b.c cVar = this.f19063b;
                    d dVar = this.f19066e;
                    sg.bigo.ads.controller.a.b bVar = this.f19065d;
                    sg.bigo.ads.api.b bVar2 = (sg.bigo.ads.api.b) poll.f19103a;
                    sg.bigo.ads.controller.i.i cVar2 = a3.v() ? new sg.bigo.ads.controller.i.c(cVar, dVar, bVar2, a3, this) : new sg.bigo.ads.controller.i.b(cVar, dVar, bVar, bVar2, a3, this);
                    this.f19070i.put(cVar2.a(), new C0355a<>(cVar2, poll.f19104b, b2));
                    ((sg.bigo.ads.api.b) poll.f19103a).f18262g.f18273k = System.currentTimeMillis();
                    cVar2.b();
                    Map<String, Object> a5 = sg.bigo.ads.core.b.a.a("load", a3, (sg.bigo.ads.api.b) poll.f19103a, (sg.bigo.ads.api.core.c) null, Integer.valueOf(a3.u()));
                    a5.put("is_server_request", 1);
                    sg.bigo.ads.core.b.b.a().a("load", a5);
                    return;
                }
                sg.bigo.ads.common.k.a.a(0, "AdController", "schedule next request, this slot id is ad type " + a3.b() + ", request as type " + ((sg.bigo.ads.api.b) poll.f19103a).c());
                i2 = IjkMediaPlayer.FFP_PROP_FLOAT_DROP_FRAME_RATE;
                str = "Unmatched ad type.";
            }
            a(poll, 1001, i2, str);
        }
    }

    @Override // sg.bigo.ads.controller.d
    public final /* synthetic */ void a(final int i2, final int i3, final int i4, final String str, i iVar) {
        final i iVar2 = iVar;
        sg.bigo.ads.common.f.c.a(3, new Runnable() { // from class: sg.bigo.ads.controller.f.a.2
            @Override // java.lang.Runnable
            public final void run() {
                int i5;
                String str2;
                C0355a<sg.bigo.ads.controller.i.i> c0355a = a.this.f19070i.get(i2);
                if (c0355a != null) {
                    sg.bigo.ads.api.b i6 = c0355a.f19103a.i();
                    a.this.f19070i.remove(i2);
                    int i7 = i3;
                    String str3 = str;
                    if (i7 == 1005) {
                        if (i4 == -6) {
                            str2 = "No fill. Please try again later.";
                            i5 = 1004;
                            c0355a.f19104b.a(i2, i5, i4, str2, Pair.create(i6, iVar2));
                        } else {
                            str3 = "Error from server: " + str;
                        }
                    }
                    i5 = i7;
                    str2 = str3;
                    c0355a.f19104b.a(i2, i5, i4, str2, Pair.create(i6, iVar2));
                }
                a.this.a();
            }
        });
    }

    @Override // sg.bigo.ads.controller.d
    public final /* synthetic */ void a(final int i2, sg.bigo.ads.api.core.c cVar) {
        final sg.bigo.ads.api.core.c cVar2 = cVar;
        sg.bigo.ads.common.f.c.a(3, new Runnable() { // from class: sg.bigo.ads.controller.f.a.10
            @Override // java.lang.Runnable
            public final void run() {
                C0355a<sg.bigo.ads.controller.i.i> c0355a = a.this.f19070i.get(i2);
                if (c0355a != null) {
                    a.this.f19070i.remove(i2);
                    g.a aVar = new g.a(cVar2, c0355a.f19103a.j(), c0355a.f19103a.i());
                    aVar.f18302a = a.this.f19066e;
                    c0355a.f19104b.a(i2, aVar.a());
                    if (sg.bigo.ads.api.core.b.d(cVar2.u())) {
                        sg.bigo.ads.api.core.c cVar3 = cVar2;
                        t.a();
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("slot", cVar3.a());
                        contentValues.put("log_id", Long.valueOf(cVar3.N()));
                        long currentTimeMillis = System.currentTimeMillis();
                        contentValues.put("start_time", Long.valueOf(currentTimeMillis));
                        contentValues.put("end_time", Long.valueOf((cVar3.I() * 1000) + currentTimeMillis));
                        JSONObject U = cVar3.U();
                        contentValues.put("ad_data", U == null ? "" : U.toString());
                        contentValues.put("mtime", Long.valueOf(currentTimeMillis));
                        sg.bigo.ads.common.c.a.a.b("tb_addata", contentValues);
                    }
                }
                a.this.a();
            }
        });
    }

    public final void a(String str, String str2) {
        this.f19065d.a(str, str2);
    }

    final void a(final C0355a<? extends sg.bigo.ads.api.b> c0355a, final int i2, final int i3, final String str) {
        sg.bigo.ads.common.f.c.a(2, new Runnable() { // from class: sg.bigo.ads.controller.f.a.9
            @Override // java.lang.Runnable
            public final void run() {
                c0355a.f19104b.a(0, i2, i3, str, new Pair(c0355a.f19103a, null));
            }
        });
    }

    @Override // sg.bigo.ads.controller.h.a.InterfaceC0358a
    public final void a(boolean z) {
        this.f19072k = z;
        if (z) {
            sg.bigo.ads.common.q.b.b();
            b.a(this.f19073l);
        }
    }
}
