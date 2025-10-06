package sg.bigo.ads.controller.p487f;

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
import sg.bigo.ads.api.AbstractC9003b;
import sg.bigo.ads.api.AdConfig;
import sg.bigo.ads.api.core.C9006b;
import sg.bigo.ads.api.core.C9011g;
import sg.bigo.ads.api.core.InterfaceC9007c;
import sg.bigo.ads.api.p454a.C8996f;
import sg.bigo.ads.api.p454a.InterfaceC8999i;
import sg.bigo.ads.common.p456b.C9027c;
import sg.bigo.ads.common.p457c.p458a.C9029a;
import sg.bigo.ads.common.p465f.C9060c;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.p471l.C9100g;
import sg.bigo.ads.common.p471l.p472a.C9082a;
import sg.bigo.ads.common.p471l.p472a.RunnableC9086e;
import sg.bigo.ads.common.p477o.C9108a;
import sg.bigo.ads.common.p479q.C9113b;
import sg.bigo.ads.common.utils.C9132q;
import sg.bigo.ads.common.utils.C9135t;
import sg.bigo.ads.controller.InterfaceC9157b;
import sg.bigo.ads.controller.InterfaceC9166c;
import sg.bigo.ads.controller.InterfaceC9185d;
import sg.bigo.ads.controller.p481a.C9148b;
import sg.bigo.ads.controller.p483b.C9160c;
import sg.bigo.ads.controller.p483b.C9163f;
import sg.bigo.ads.controller.p484c.C9167a;
import sg.bigo.ads.controller.p487f.C9197e;
import sg.bigo.ads.controller.p489h.C9205a;
import sg.bigo.ads.controller.p490i.C9207b;
import sg.bigo.ads.controller.p490i.C9208c;
import sg.bigo.ads.controller.p490i.InterfaceC9214i;
import sg.bigo.ads.core.p492a.C9222c;
import sg.bigo.ads.core.p493b.C9242a;
import sg.bigo.ads.core.p493b.C9244b;
import sg.bigo.ads.core.p498d.C9252a;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: sg.bigo.ads.controller.f.a */
/* loaded from: classes4.dex */
public final class C9193a implements InterfaceC9185d<InterfaceC9007c, InterfaceC8999i>, C9205a.a {

    /* renamed from: a */
    final Context f26924a;

    /* renamed from: b */
    final C9160c f26925b;

    /* renamed from: c */
    final C9163f f26926c;

    /* renamed from: d */
    final C9148b f26927d;

    /* renamed from: e */
    public final C9196d f26928e;

    /* renamed from: f */
    final C9197e f26929f;

    /* renamed from: g */
    public C9198f f26930g;

    /* renamed from: h */
    final LinkedList<a<? extends AbstractC9003b>> f26931h;

    /* renamed from: i */
    final SparseArray<a<InterfaceC9214i>> f26932i;

    /* renamed from: j */
    public long f26933j;

    /* renamed from: l */
    final b f26935l;

    /* renamed from: n */
    private final InterfaceC9166c f26937n;

    /* renamed from: m */
    private final AtomicBoolean f26936m = new AtomicBoolean(false);

    /* renamed from: k */
    boolean f26934k = true;

    /* renamed from: sg.bigo.ads.controller.f.a$a */
    public static class a<T> {

        /* renamed from: a */
        final T f26965a;

        /* renamed from: b */
        final InterfaceC9157b f26966b;

        private a(T t, InterfaceC9157b interfaceC9157b) {
            this.f26965a = t;
            this.f26966b = interfaceC9157b;
        }

        /* synthetic */ a(Object obj, InterfaceC9157b interfaceC9157b, byte b2) {
            this(obj, interfaceC9157b);
        }
    }

    /* renamed from: sg.bigo.ads.controller.f.a$b */
    public class b implements Runnable {

        /* renamed from: b */
        private volatile int f26968b = 0;

        /* renamed from: c */
        private boolean f26969c = true;

        public b() {
        }

        /* renamed from: a */
        static /* synthetic */ void m30913a(b bVar) {
            if (bVar.f26968b == 2) {
                C9080a.m30531a(0, 3, "PrefetchConfigTask", "Task resumed.");
                bVar.m30914a();
            }
        }

        /* renamed from: a */
        final void m30914a() {
            if (this.f26968b == 0 || this.f26968b == 2) {
                C9080a.m30531a(0, 3, "PrefetchConfigTask", "Task set.");
                C9060c.m30440a(3, this, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                this.f26968b = 1;
            }
        }

        /* renamed from: b */
        final void m30915b() {
            if (this.f26968b == 1 || this.f26968b == 2) {
                if (this.f26968b == 1) {
                    C9060c.m30441a(this);
                }
                C9080a.m30531a(0, 3, "PrefetchConfigTask", "Task canceled.");
                this.f26968b = 3;
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (!C9027c.m30257d()) {
                m30915b();
                return;
            }
            if (!this.f26969c || C9193a.this.f26934k) {
                C9080a.m30531a(0, 3, "PrefetchConfigTask", "Start to execute task.");
                this.f26968b = 4;
                C9193a.this.f26929f.m30922a(new C9197e.a() { // from class: sg.bigo.ads.controller.f.a.b.1
                    @Override // sg.bigo.ads.controller.p487f.C9197e.a
                    /* renamed from: a */
                    public final void mo30911a(int i2) {
                        C9222c c9222c;
                        C9222c c9222c2;
                        C9193a.m30905a(C9193a.this, 1);
                        c9222c = C9222c.a.f27162a;
                        c9222c.m31003b();
                        c9222c2 = C9222c.a.f27162a;
                        c9222c2.m31000a();
                    }

                    @Override // sg.bigo.ads.controller.p487f.C9197e.a
                    /* renamed from: a */
                    public final void mo30912a(int i2, int i3, String str) {
                        C9222c c9222c;
                        C9222c c9222c2;
                        if (C9193a.this.f26925b.m30879D()) {
                            c9222c = C9222c.a.f27162a;
                            c9222c.m31003b();
                            c9222c2 = C9222c.a.f27162a;
                            c9222c2.m31000a();
                        }
                    }
                }, 0);
            } else {
                this.f26969c = false;
                C9080a.m30535b("PrefetchConfigTask", "The network is unavailable now. Task paused.");
                this.f26968b = 2;
            }
        }
    }

    public C9193a(Context context, AdConfig adConfig) {
        InterfaceC9166c interfaceC9166c = new InterfaceC9166c() { // from class: sg.bigo.ads.controller.f.a.1
            @Override // sg.bigo.ads.controller.InterfaceC9185d
            /* renamed from: a */
            public final void mo29674a(int i2, int i3, int i4, String str, Object obj) {
                C9080a.m30532a(0, "AdController", "sdk config fetch error, seq=" + i2 + ", code=" + i3 + ", subCode=" + i4 + ", message=" + str);
            }

            @Override // sg.bigo.ads.controller.InterfaceC9185d
            /* renamed from: a */
            public final /* synthetic */ void mo29675a(int i2, String str) {
                C9080a.m30531a(0, 3, "AdController", "sdk config fetch success, seqId=" + i2 + ", data=" + str);
            }
        };
        this.f26937n = interfaceC9166c;
        this.f26924a = context;
        C9160c c9160c = new C9160c(context);
        this.f26925b = c9160c;
        C8996f.f26026a = c9160c;
        C9163f c9163f = new C9163f(context);
        this.f26926c = c9163f;
        C9196d c9196d = new C9196d(context, adConfig, c9160c);
        this.f26928e = c9196d;
        C9148b c9148b = new C9148b(context, c9196d, c9160c);
        this.f26927d = c9148b;
        c9148b.f26619g = interfaceC9166c;
        RunnableC9086e.m30560a(c9148b.f26613a.f26551m);
        C9100g.f26426a = new C9082a(c9196d);
        this.f26929f = new C9197e(c9160c, c9163f, c9196d, c9148b);
        this.f26931h = new LinkedList<>();
        this.f26932i = new SparseArray<>();
        this.f26935l = new b();
    }

    /* renamed from: a */
    static /* synthetic */ void m30905a(C9193a c9193a, int i2) {
        if (C9132q.m30789a((CharSequence) c9193a.f26928e.f26977c.m30884v()) || c9193a.f26936m.getAndSet(true)) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long m30647k = C9108a.m30647k();
        long elapsedRealtime = c9193a.f26933j == 0 ? -1L : SystemClock.elapsedRealtime() - c9193a.f26933j;
        if (currentTimeMillis - m30647k >= PeriodicWorkRequest.MIN_PERIODIC_FLEX_MILLIS) {
            C9252a.m31120a(elapsedRealtime, i2, C9108a.m30653q());
            C9108a.m30639e(currentTimeMillis);
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m30906a(C9193a c9193a, final a aVar) {
        C9222c c9222c;
        if (!c9193a.f26925b.mo29992f()) {
            c9193a.m30909a(aVar, 1005, 10004, "The ad is disable.");
            return;
        }
        C9060c.m30439a(3, new Runnable() { // from class: sg.bigo.ads.controller.f.a.8
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC8999i m30889a = C9193a.this.f26926c.m30889a(((AbstractC9003b) aVar.f26965a).f26027a);
                if (m30889a != null ? m30889a.mo30026v() : false) {
                    C9193a.this.f26931h.addFirst(aVar);
                } else {
                    C9193a.this.f26931h.offer(aVar);
                }
                C9193a.this.m30907a();
            }
        });
        c9222c = C9222c.a.f27162a;
        c9222c.m31004c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    final void m30907a() {
        a<? extends AbstractC9003b> poll;
        int i2;
        String str;
        boolean z;
        InterfaceC9007c m30894a;
        while (this.f26932i.size() < this.f26925b.m30883t() && (poll = this.f26931h.poll()) != null) {
            InterfaceC8999i m30889a = this.f26926c.m30889a(((AbstractC9003b) poll.f26965a).f26027a);
            String str2 = ((AbstractC9003b) poll.f26965a).f26028b;
            byte b2 = 0;
            if (m30889a == null) {
                C9080a.m30532a(0, "AdController", "scheduleRequest error, slot is empty, slot id=" + ((AbstractC9003b) poll.f26965a).f26027a);
                i2 = 10006;
                str = "Invalid ad slot id.";
            } else if (!m30889a.mo30016l()) {
                C9080a.m30532a(0, "AdController", "schedule next request, slot is disable, slot id=" + ((AbstractC9003b) poll.f26965a).f26027a);
                i2 = 10005;
                str = "The ad is disable.";
            } else {
                if (m30889a.mo30006b() == ((AbstractC9003b) poll.f26965a).mo29969c()) {
                    boolean mo30026v = m30889a.mo30026v();
                    if (!mo30026v && !TextUtils.isEmpty(str2)) {
                        C9080a.m30532a(0, "AdController", "requsting an ordinary ad with server bidding payload.");
                    }
                    if (C9006b.m30068d(m30889a.mo30006b())) {
                        C9108a.m30642f(m30889a.mo30015k());
                        int mo30028a = m30889a.mo30020p().mo30028a("splash_impression_limit");
                        if (mo30028a <= 0) {
                            z = true;
                        } else {
                            z = C9108a.m30637e(m30889a.mo30015k()) < mo30028a;
                            if (!z) {
                                C9080a.m30535b("AdController", "The maximum number of ad impressions for the day (" + mo30028a + ") has been reached.");
                            }
                        }
                        if (!z) {
                            i2 = 10008;
                            str = "The maximum number of ad impressions for the day has been reached.";
                        } else if (!mo30026v && (m30894a = C9167a.m30894a(m30889a, ((AbstractC9003b) poll.f26965a).f26033g)) != null) {
                            if (m30894a.mo30076G()) {
                                C9167a.m30895a(m30889a.mo30015k());
                            } else {
                                C9080a.m30533a("AdController", "Succeed to load splash ads from local db.");
                                C9011g.a aVar = new C9011g.a(m30894a, m30889a, (AbstractC9003b) poll.f26965a);
                                aVar.f26074a = this.f26928e;
                                poll.f26966b.mo29675a(-1, aVar.m30157a());
                            }
                        }
                    }
                    C9160c c9160c = this.f26925b;
                    C9196d c9196d = this.f26928e;
                    C9148b c9148b = this.f26927d;
                    AbstractC9003b abstractC9003b = (AbstractC9003b) poll.f26965a;
                    InterfaceC9214i c9208c = m30889a.mo30026v() ? new C9208c(c9160c, c9196d, abstractC9003b, m30889a, this) : new C9207b(c9160c, c9196d, c9148b, abstractC9003b, m30889a, this);
                    this.f26932i.put(c9208c.mo30987a(), new a<>(c9208c, poll.f26966b, b2));
                    ((AbstractC9003b) poll.f26965a).f26033g.f26044k = System.currentTimeMillis();
                    c9208c.mo30988b();
                    Map<String, Object> m31069a = C9242a.m31069a("load", m30889a, (AbstractC9003b) poll.f26965a, (InterfaceC9007c) null, Integer.valueOf(m30889a.mo30025u()));
                    m31069a.put("is_server_request", 1);
                    C9244b.m31074a().m31075a("load", m31069a);
                    return;
                }
                C9080a.m30532a(0, "AdController", "schedule next request, this slot id is ad type " + m30889a.mo30006b() + ", request as type " + ((AbstractC9003b) poll.f26965a).mo29969c());
                i2 = IjkMediaPlayer.FFP_PROP_FLOAT_DROP_FRAME_RATE;
                str = "Unmatched ad type.";
            }
            m30909a(poll, 1001, i2, str);
        }
    }

    @Override // sg.bigo.ads.controller.InterfaceC9185d
    /* renamed from: a */
    public final /* synthetic */ void mo29674a(final int i2, final int i3, final int i4, final String str, InterfaceC8999i interfaceC8999i) {
        final InterfaceC8999i interfaceC8999i2 = interfaceC8999i;
        C9060c.m30439a(3, new Runnable() { // from class: sg.bigo.ads.controller.f.a.2
            @Override // java.lang.Runnable
            public final void run() {
                int i5;
                String str2;
                a<InterfaceC9214i> aVar = C9193a.this.f26932i.get(i2);
                if (aVar != null) {
                    AbstractC9003b mo30984i = aVar.f26965a.mo30984i();
                    C9193a.this.f26932i.remove(i2);
                    int i6 = i3;
                    String str3 = str;
                    if (i6 == 1005) {
                        if (i4 == -6) {
                            str2 = "No fill. Please try again later.";
                            i5 = 1004;
                            aVar.f26966b.mo29674a(i2, i5, i4, str2, Pair.create(mo30984i, interfaceC8999i2));
                        } else {
                            str3 = "Error from server: " + str;
                        }
                    }
                    i5 = i6;
                    str2 = str3;
                    aVar.f26966b.mo29674a(i2, i5, i4, str2, Pair.create(mo30984i, interfaceC8999i2));
                }
                C9193a.this.m30907a();
            }
        });
    }

    @Override // sg.bigo.ads.controller.InterfaceC9185d
    /* renamed from: a */
    public final /* synthetic */ void mo29675a(final int i2, InterfaceC9007c interfaceC9007c) {
        final InterfaceC9007c interfaceC9007c2 = interfaceC9007c;
        C9060c.m30439a(3, new Runnable() { // from class: sg.bigo.ads.controller.f.a.10
            @Override // java.lang.Runnable
            public final void run() {
                a<InterfaceC9214i> aVar = C9193a.this.f26932i.get(i2);
                if (aVar != null) {
                    C9193a.this.f26932i.remove(i2);
                    C9011g.a aVar2 = new C9011g.a(interfaceC9007c2, aVar.f26965a.mo30985j(), aVar.f26965a.mo30984i());
                    aVar2.f26074a = C9193a.this.f26928e;
                    aVar.f26966b.mo29675a(i2, aVar2.m30157a());
                    if (C9006b.m30068d(interfaceC9007c2.mo30123u())) {
                        InterfaceC9007c interfaceC9007c3 = interfaceC9007c2;
                        C9135t.m30806a();
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("slot", interfaceC9007c3.mo30096a());
                        contentValues.put("log_id", Long.valueOf(interfaceC9007c3.mo30083N()));
                        long currentTimeMillis = System.currentTimeMillis();
                        contentValues.put("start_time", Long.valueOf(currentTimeMillis));
                        contentValues.put("end_time", Long.valueOf((interfaceC9007c3.mo30078I() * 1000) + currentTimeMillis));
                        JSONObject mo30090U = interfaceC9007c3.mo30090U();
                        contentValues.put("ad_data", mo30090U == null ? "" : mo30090U.toString());
                        contentValues.put("mtime", Long.valueOf(currentTimeMillis));
                        C9029a.m30271b("tb_addata", contentValues);
                    }
                }
                C9193a.this.m30907a();
            }
        });
    }

    /* renamed from: a */
    public final void m30908a(String str, String str2) {
        this.f26927d.m30856a(str, str2);
    }

    /* renamed from: a */
    final void m30909a(final a<? extends AbstractC9003b> aVar, final int i2, final int i3, final String str) {
        C9060c.m30439a(2, new Runnable() { // from class: sg.bigo.ads.controller.f.a.9
            @Override // java.lang.Runnable
            public final void run() {
                aVar.f26966b.mo29674a(0, i2, i3, str, new Pair(aVar.f26965a, null));
            }
        });
    }

    @Override // sg.bigo.ads.controller.p489h.C9205a.a
    /* renamed from: a */
    public final void mo30910a(boolean z) {
        this.f26934k = z;
        if (z) {
            C9113b.m30676b();
            b.m30913a(this.f26935l);
        }
    }
}
