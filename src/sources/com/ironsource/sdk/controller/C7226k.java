package com.ironsource.sdk.controller;

import android.app.Activity;
import android.content.Context;
import android.os.CountDownTimer;
import android.util.Log;
import com.ironsource.environment.thread.C6911b;
import com.ironsource.sdk.Events.C7172a;
import com.ironsource.sdk.Events.C7177f;
import com.ironsource.sdk.Events.C7178g;
import com.ironsource.sdk.Events.C7179h;
import com.ironsource.sdk.IronSourceNetwork;
import com.ironsource.sdk.constants.C7198a;
import com.ironsource.sdk.constants.C7199b;
import com.ironsource.sdk.controller.InterfaceC7227l;
import com.ironsource.sdk.controller.InterfaceC7233r;
import com.ironsource.sdk.data.C7245c;
import com.ironsource.sdk.data.C7246d;
import com.ironsource.sdk.data.C7247e;
import com.ironsource.sdk.fileSystem.C7254c;
import com.ironsource.sdk.fileSystem.C7257f;
import com.ironsource.sdk.fileSystem.HandlerC7253b;
import com.ironsource.sdk.precache.C7275e;
import com.ironsource.sdk.service.C7285a;
import com.ironsource.sdk.service.C7288d;
import com.ironsource.sdk.service.C7289e;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.Logger;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import p442q.InterfaceC8908d;
import p442q.InterfaceC8909e;
import p443r.InterfaceC8913b;
import p443r.InterfaceC8914c;
import p443r.InterfaceC8915d;

/* renamed from: com.ironsource.sdk.controller.k */
/* loaded from: classes3.dex */
public class C7226k implements InterfaceC7224i, InterfaceC7233r {

    /* renamed from: b */
    private InterfaceC7233r f18068b;

    /* renamed from: d */
    private CountDownTimer f18070d;

    /* renamed from: g */
    private final C6911b f18073g;

    /* renamed from: h */
    private final C7221g0 f18074h;

    /* renamed from: k */
    private final C7288d f18077k;

    /* renamed from: a */
    private final String f18067a = CampaignEx.JSON_KEY_AD_K;

    /* renamed from: c */
    private C7246d.b f18069c = C7246d.b.None;

    /* renamed from: e */
    private final C7214d f18071e = new C7214d("NativeCommandExecutor");

    /* renamed from: f */
    private final C7214d f18072f = new C7214d("ControllerCommandsExecutor");

    /* renamed from: i */
    private final Map<String, InterfaceC7233r.a> f18075i = new HashMap();

    /* renamed from: j */
    private final Map<String, InterfaceC7233r.b> f18076j = new HashMap();

    /* renamed from: com.ironsource.sdk.controller.k$a */
    class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f18078a;

        /* renamed from: b */
        final /* synthetic */ String f18079b;

        /* renamed from: c */
        final /* synthetic */ InterfaceC8909e f18080c;

        a(String str, String str2, InterfaceC8909e interfaceC8909e) {
            this.f18078a = str;
            this.f18079b = str2;
            this.f18080c = interfaceC8909e;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7226k.this.f18068b != null) {
                C7226k.this.f18068b.mo23259a(this.f18078a, this.f18079b, this.f18080c);
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.k$b */
    class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f18082a;

        /* renamed from: b */
        final /* synthetic */ String f18083b;

        /* renamed from: c */
        final /* synthetic */ C7245c f18084c;

        /* renamed from: d */
        final /* synthetic */ InterfaceC8915d f18085d;

        b(String str, String str2, C7245c c7245c, InterfaceC8915d interfaceC8915d) {
            this.f18082a = str;
            this.f18083b = str2;
            this.f18084c = c7245c;
            this.f18085d = interfaceC8915d;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7226k.this.f18068b != null) {
                C7226k.this.f18068b.mo23256a(this.f18082a, this.f18083b, this.f18084c, this.f18085d);
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.k$c */
    class c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ JSONObject f18087a;

        /* renamed from: b */
        final /* synthetic */ InterfaceC8915d f18088b;

        c(JSONObject jSONObject, InterfaceC8915d interfaceC8915d) {
            this.f18087a = jSONObject;
            this.f18088b = interfaceC8915d;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7226k.this.f18068b != null) {
                C7226k.this.f18068b.mo23265a(this.f18087a, this.f18088b);
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.k$d */
    class d implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f18090a;

        /* renamed from: b */
        final /* synthetic */ String f18091b;

        /* renamed from: c */
        final /* synthetic */ C7245c f18092c;

        /* renamed from: d */
        final /* synthetic */ InterfaceC8914c f18093d;

        d(String str, String str2, C7245c c7245c, InterfaceC8914c interfaceC8914c) {
            this.f18090a = str;
            this.f18091b = str2;
            this.f18092c = c7245c;
            this.f18093d = interfaceC8914c;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7226k.this.f18068b != null) {
                C7226k.this.f18068b.mo23255a(this.f18090a, this.f18091b, this.f18092c, this.f18093d);
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.k$e */
    class e implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f18095a;

        /* renamed from: b */
        final /* synthetic */ InterfaceC8914c f18096b;

        e(String str, InterfaceC8914c interfaceC8914c) {
            this.f18095a = str;
            this.f18096b = interfaceC8914c;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7226k.this.f18068b != null) {
                C7226k.this.f18068b.mo23260a(this.f18095a, this.f18096b);
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.k$f */
    class f implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C7245c f18098a;

        /* renamed from: b */
        final /* synthetic */ Map f18099b;

        /* renamed from: c */
        final /* synthetic */ InterfaceC8914c f18100c;

        f(C7245c c7245c, Map map, InterfaceC8914c interfaceC8914c) {
            this.f18098a = c7245c;
            this.f18099b = map;
            this.f18100c = interfaceC8914c;
        }

        @Override // java.lang.Runnable
        public void run() {
            C7177f.m22891a(C7179h.f17174j, new C7172a().m22876a(C7199b.f17744u, this.f18098a.m23517f()).m22876a(C7199b.f17745v, C7178g.m22894a(this.f18098a, C7246d.e.Interstitial)).m22876a(C7199b.f17746w, Boolean.valueOf(C7178g.m22896a(this.f18098a))).m22876a(C7199b.f17711G, Long.valueOf(C7285a.f18556a.m23751b(this.f18098a.m23519h()))).m22877a());
            if (C7226k.this.f18068b != null) {
                C7226k.this.f18068b.mo23272b(this.f18098a, this.f18099b, this.f18100c);
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.k$g */
    class g implements Runnable {

        /* renamed from: a */
        final /* synthetic */ JSONObject f18102a;

        /* renamed from: b */
        final /* synthetic */ InterfaceC8914c f18103b;

        g(JSONObject jSONObject, InterfaceC8914c interfaceC8914c) {
            this.f18102a = jSONObject;
            this.f18103b = interfaceC8914c;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7226k.this.f18068b != null) {
                C7226k.this.f18068b.mo23264a(this.f18102a, this.f18103b);
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.k$h */
    class h implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C7245c f18105a;

        /* renamed from: b */
        final /* synthetic */ Map f18106b;

        /* renamed from: c */
        final /* synthetic */ InterfaceC8914c f18107c;

        h(C7245c c7245c, Map map, InterfaceC8914c interfaceC8914c) {
            this.f18105a = c7245c;
            this.f18106b = map;
            this.f18107c = interfaceC8914c;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7226k.this.f18068b != null) {
                C7226k.this.f18068b.mo23248a(this.f18105a, this.f18106b, this.f18107c);
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.k$i */
    class i implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f18109a;

        /* renamed from: b */
        final /* synthetic */ String f18110b;

        /* renamed from: c */
        final /* synthetic */ C7245c f18111c;

        /* renamed from: d */
        final /* synthetic */ InterfaceC8913b f18112d;

        i(String str, String str2, C7245c c7245c, InterfaceC8913b interfaceC8913b) {
            this.f18109a = str;
            this.f18110b = str2;
            this.f18111c = c7245c;
            this.f18112d = interfaceC8913b;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7226k.this.f18068b != null) {
                C7226k.this.f18068b.mo23254a(this.f18109a, this.f18110b, this.f18111c, this.f18112d);
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.k$j */
    class j implements Runnable {

        /* renamed from: a */
        final /* synthetic */ JSONObject f18114a;

        /* renamed from: b */
        final /* synthetic */ InterfaceC8913b f18115b;

        j(JSONObject jSONObject, InterfaceC8913b interfaceC8913b) {
            this.f18114a = jSONObject;
            this.f18115b = interfaceC8913b;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7226k.this.f18068b != null) {
                C7226k.this.f18068b.mo23263a(this.f18114a, this.f18115b);
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.k$k */
    class k implements InterfaceC7233r.a {
        k() {
        }

        @Override // com.ironsource.sdk.controller.InterfaceC7233r.a
        /* renamed from: a */
        public void mo23386a(InterfaceC7227l.a aVar) {
            InterfaceC7233r.a aVar2 = (InterfaceC7233r.a) C7226k.this.f18075i.remove(aVar.m23393c());
            if (aVar2 != null) {
                aVar2.mo23386a(aVar);
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.k$l */
    class l implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C7245c f18118a;

        l(C7245c c7245c) {
            this.f18118a = c7245c;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7226k.this.f18068b != null) {
                C7226k.this.f18068b.mo23246a(this.f18118a);
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.k$m */
    class m implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C7245c f18120a;

        /* renamed from: b */
        final /* synthetic */ Map f18121b;

        /* renamed from: c */
        final /* synthetic */ InterfaceC8913b f18122c;

        m(C7245c c7245c, Map map, InterfaceC8913b interfaceC8913b) {
            this.f18120a = c7245c;
            this.f18121b = map;
            this.f18122c = interfaceC8913b;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7226k.this.f18068b != null) {
                C7226k.this.f18068b.mo23247a(this.f18120a, this.f18121b, this.f18122c);
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.k$n */
    class n implements Runnable {

        /* renamed from: a */
        final /* synthetic */ InterfaceC7233r.a f18124a;

        /* renamed from: b */
        final /* synthetic */ InterfaceC7227l.c f18125b;

        n(InterfaceC7233r.a aVar, InterfaceC7227l.c cVar) {
            this.f18124a = aVar;
            this.f18125b = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7226k.this.f18068b != null) {
                if (this.f18124a != null) {
                    C7226k.this.f18075i.put(this.f18125b.getCom.ironsource.sdk.controller.l.b.b java.lang.String(), this.f18124a);
                }
                C7226k.this.f18068b.mo23240a(this.f18125b, this.f18124a);
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.k$o */
    class o implements Runnable {

        /* renamed from: a */
        final /* synthetic */ JSONObject f18127a;

        o(JSONObject jSONObject) {
            this.f18127a = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7226k.this.f18068b != null) {
                C7226k.this.f18068b.mo23262a(this.f18127a);
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.k$p */
    class p implements Runnable {
        p() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7226k.this.f18068b != null) {
                C7226k.this.f18068b.destroy();
                C7226k.this.f18068b = null;
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.k$q */
    class q implements InterfaceC7233r.b {
        q() {
        }

        @Override // com.ironsource.sdk.controller.InterfaceC7233r.b
        /* renamed from: a */
        public void mo23387a(C7237v c7237v) {
            InterfaceC7233r.b bVar = (InterfaceC7233r.b) C7226k.this.f18076j.get(c7237v.m23449d());
            if (bVar != null) {
                bVar.mo23387a(c7237v);
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.k$r */
    class r implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f18131a;

        /* renamed from: b */
        final /* synthetic */ C7216e f18132b;

        /* renamed from: c */
        final /* synthetic */ C7289e f18133c;

        /* renamed from: d */
        final /* synthetic */ C7230o f18134d;

        /* renamed from: e */
        final /* synthetic */ int f18135e;

        /* renamed from: f */
        final /* synthetic */ C7275e f18136f;

        /* renamed from: g */
        final /* synthetic */ String f18137g;

        /* renamed from: h */
        final /* synthetic */ String f18138h;

        /* renamed from: i */
        final /* synthetic */ String f18139i;

        r(Context context, C7216e c7216e, C7289e c7289e, C7230o c7230o, int i2, C7275e c7275e, String str, String str2, String str3) {
            this.f18131a = context;
            this.f18132b = c7216e;
            this.f18133c = c7289e;
            this.f18134d = c7230o;
            this.f18135e = i2;
            this.f18136f = c7275e;
            this.f18137g = str;
            this.f18138h = str2;
            this.f18139i = str3;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C7226k c7226k = C7226k.this;
                c7226k.f18068b = c7226k.m23369b(this.f18131a, this.f18132b, this.f18133c, this.f18134d, this.f18135e, this.f18136f, this.f18137g, this.f18138h, this.f18139i);
                C7226k.this.f18068b.mo23280e();
            } catch (Throwable th) {
                C7226k.this.m23373d(Log.getStackTraceString(th));
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.k$s */
    class s extends CountDownTimer {
        s(long j2, long j3) {
            super(j2, j3);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            Logger.m23808i(C7226k.this.f18067a, "Global Controller Timer Finish");
            C7226k.this.m23373d(C7198a.c.f17443k);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j2) {
            Logger.m23808i(C7226k.this.f18067a, "Global Controller Timer Tick " + j2);
        }
    }

    /* renamed from: com.ironsource.sdk.controller.k$t */
    class t implements Runnable {
        t() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C7226k.this.mo23340f();
        }
    }

    /* renamed from: com.ironsource.sdk.controller.k$u */
    class u implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f18143a;

        /* renamed from: b */
        final /* synthetic */ String f18144b;

        u(String str, String str2) {
            this.f18143a = str;
            this.f18144b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C7226k c7226k = C7226k.this;
                c7226k.f18068b = c7226k.m23369b(c7226k.f18074h.m23324b(), C7226k.this.f18074h.m23326d(), C7226k.this.f18074h.m23331j(), C7226k.this.f18074h.m23328f(), C7226k.this.f18074h.m23327e(), C7226k.this.f18074h.m23329g(), C7226k.this.f18074h.m23325c(), this.f18143a, this.f18144b);
                C7226k.this.f18068b.mo23280e();
            } catch (Throwable th) {
                C7226k.this.m23373d(Log.getStackTraceString(th));
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.k$v */
    class v extends CountDownTimer {
        v(long j2, long j3) {
            super(j2, j3);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            Logger.m23808i(C7226k.this.f18067a, "Recovered Controller | Global Controller Timer Finish");
            C7226k.this.m23373d(C7198a.c.f17443k);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j2) {
            Logger.m23808i(C7226k.this.f18067a, "Recovered Controller | Global Controller Timer Tick " + j2);
        }
    }

    /* renamed from: com.ironsource.sdk.controller.k$w */
    class w implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f18147a;

        /* renamed from: b */
        final /* synthetic */ String f18148b;

        /* renamed from: c */
        final /* synthetic */ Map f18149c;

        /* renamed from: d */
        final /* synthetic */ InterfaceC8909e f18150d;

        w(String str, String str2, Map map, InterfaceC8909e interfaceC8909e) {
            this.f18147a = str;
            this.f18148b = str2;
            this.f18149c = map;
            this.f18150d = interfaceC8909e;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7226k.this.f18068b != null) {
                C7226k.this.f18068b.mo23258a(this.f18147a, this.f18148b, this.f18149c, this.f18150d);
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.k$x */
    class x implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Map f18152a;

        /* renamed from: b */
        final /* synthetic */ InterfaceC8909e f18153b;

        x(Map map, InterfaceC8909e interfaceC8909e) {
            this.f18152a = map;
            this.f18153b = interfaceC8909e;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C7226k.this.f18068b != null) {
                C7226k.this.f18068b.mo23261a(this.f18152a, this.f18153b);
            }
        }
    }

    public C7226k(Context context, C7216e c7216e, C7289e c7289e, C7230o c7230o, C6911b c6911b, int i2, JSONObject jSONObject, String str, String str2, C7288d c7288d) {
        this.f18077k = c7288d;
        this.f18073g = c6911b;
        String networkStorageDir = IronSourceStorageUtils.getNetworkStorageDir(context);
        C7275e m23717a = C7275e.m23717a(networkStorageDir, c6911b, jSONObject);
        this.f18074h = new C7221g0(context, c7216e, c7289e, c7230o, i2, m23717a, networkStorageDir);
        m23366a(context, c7216e, c7289e, c7230o, i2, m23717a, networkStorageDir, str, str2);
    }

    /* renamed from: a */
    private void m23366a(Context context, C7216e c7216e, C7289e c7289e, C7230o c7230o, int i2, C7275e c7275e, String str, String str2, String str3) {
        m23384b(new r(context, c7216e, c7289e, c7230o, i2, c7275e, str, str2, str3));
        this.f18070d = new s(200000L, 1000L).start();
    }

    /* renamed from: a */
    private void m23368a(C7246d.e eVar, C7245c c7245c, String str, String str2) {
        Logger.m23808i(this.f18067a, "recoverWebController for product: " + eVar.toString());
        C7172a c7172a = new C7172a();
        c7172a.m22876a(C7199b.f17745v, eVar.toString());
        c7172a.m22876a(C7199b.f17744u, c7245c.m23517f());
        C7177f.m22891a(C7179h.f17166b, c7172a.m22877a());
        this.f18074h.m23334o();
        destroy();
        m23384b(new u(str, str2));
        this.f18070d = new v(200000L, 1000L).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public C7219f0 m23369b(Context context, C7216e c7216e, C7289e c7289e, C7230o c7230o, int i2, C7275e c7275e, String str, String str2, String str3) throws Throwable {
        C7177f.m22890a(C7179h.f17167c);
        C7219f0 c7219f0 = new C7219f0(context, c7230o, c7216e, this, this.f18073g, i2, c7275e, str, m23376g(), m23377h(), str2, str3);
        C7254c c7254c = new C7254c(context, c7275e, new HandlerC7253b(this.f18073g.m20636a()), new C7257f(c7275e.m23721a()));
        c7219f0.m23238a(new C7213c0(context, c7289e));
        c7219f0.m23243a(new C7239x(context));
        c7219f0.m23244a(new C7240y(context));
        c7219f0.m23241a(new C7231p(context));
        c7219f0.m23239a(new C7212c(context));
        c7219f0.m23242a(new C7232q(c7275e.m23721a(), c7254c));
        return c7219f0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m23373d(String str) {
        C7177f.m22891a(C7179h.f17168d, new C7172a().m22876a(C7199b.f17749z, str).m22877a());
        this.f18069c = C7246d.b.Loading;
        this.f18068b = new C7238w(str, this.f18073g);
        this.f18071e.m23121c();
        this.f18071e.m23118a();
        C6911b c6911b = this.f18073g;
        if (c6911b != null) {
            c6911b.m20639b(new t());
        }
    }

    /* renamed from: e */
    private void m23375e(String str) {
        InterfaceC8908d initListener = IronSourceNetwork.getInitListener();
        if (initListener != null) {
            initListener.onFail(new C7247e(1001, str));
            IronSourceNetwork.setInitListener(null);
        }
    }

    /* renamed from: g */
    private InterfaceC7233r.a m23376g() {
        return new k();
    }

    /* renamed from: h */
    private InterfaceC7233r.b m23377h() {
        return new q();
    }

    /* renamed from: j */
    private void m23378j() {
        Logger.m23808i(this.f18067a, "handleReadyState");
        this.f18069c = C7246d.b.Ready;
        CountDownTimer countDownTimer = this.f18070d;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        m23380l();
        this.f18072f.m23121c();
        this.f18072f.m23118a();
        InterfaceC7233r interfaceC7233r = this.f18068b;
        if (interfaceC7233r != null) {
            interfaceC7233r.mo23276c();
        }
    }

    /* renamed from: k */
    private boolean m23379k() {
        return C7246d.b.Ready.equals(this.f18069c);
    }

    /* renamed from: l */
    private void m23380l() {
        this.f18074h.m23322a(true);
        InterfaceC7233r interfaceC7233r = this.f18068b;
        if (interfaceC7233r != null) {
            interfaceC7233r.mo23275b(this.f18074h.m23330i());
        }
    }

    /* renamed from: m */
    private void m23381m() {
        InterfaceC8908d initListener = IronSourceNetwork.getInitListener();
        if (initListener != null) {
            initListener.onSuccess();
            IronSourceNetwork.setInitListener(null);
        }
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7224i
    /* renamed from: a */
    public void mo23337a() {
        Logger.m23808i(this.f18067a, "handleControllerLoaded");
        this.f18069c = C7246d.b.Loaded;
        this.f18071e.m23121c();
        this.f18071e.m23118a();
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public void mo23236a(Activity activity) {
        this.f18068b.mo23236a(activity);
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public void mo23237a(Context context) {
        InterfaceC7233r interfaceC7233r;
        if (!m23379k() || (interfaceC7233r = this.f18068b) == null) {
            return;
        }
        interfaceC7233r.mo23237a(context);
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public void mo23240a(InterfaceC7227l.c cVar, InterfaceC7233r.a aVar) {
        this.f18072f.m23119a(new n(aVar, cVar));
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public void mo23246a(C7245c c7245c) {
        this.f18072f.m23119a(new l(c7245c));
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public void mo23247a(C7245c c7245c, Map<String, String> map, InterfaceC8913b interfaceC8913b) {
        this.f18072f.m23119a(new m(c7245c, map, interfaceC8913b));
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public void mo23248a(C7245c c7245c, Map<String, String> map, InterfaceC8914c interfaceC8914c) {
        this.f18072f.m23119a(new h(c7245c, map, interfaceC8914c));
    }

    /* renamed from: a */
    public void m23382a(Runnable runnable) {
        this.f18071e.m23119a(runnable);
    }

    /* renamed from: a */
    public void m23383a(String str, InterfaceC7233r.b bVar) {
        this.f18076j.put(str, bVar);
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public void mo23254a(String str, String str2, C7245c c7245c, InterfaceC8913b interfaceC8913b) {
        if (this.f18074h.m23323a(getType(), this.f18069c)) {
            m23368a(C7246d.e.Banner, c7245c, str, str2);
        }
        this.f18072f.m23119a(new i(str, str2, c7245c, interfaceC8913b));
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public void mo23255a(String str, String str2, C7245c c7245c, InterfaceC8914c interfaceC8914c) {
        if (this.f18074h.m23323a(getType(), this.f18069c)) {
            m23368a(C7246d.e.Interstitial, c7245c, str, str2);
        }
        this.f18072f.m23119a(new d(str, str2, c7245c, interfaceC8914c));
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public void mo23256a(String str, String str2, C7245c c7245c, InterfaceC8915d interfaceC8915d) {
        if (this.f18074h.m23323a(getType(), this.f18069c)) {
            m23368a(C7246d.e.RewardedVideo, c7245c, str, str2);
        }
        this.f18072f.m23119a(new b(str, str2, c7245c, interfaceC8915d));
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public void mo23258a(String str, String str2, Map<String, String> map, InterfaceC8909e interfaceC8909e) {
        this.f18072f.m23119a(new w(str, str2, map, interfaceC8909e));
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public void mo23259a(String str, String str2, InterfaceC8909e interfaceC8909e) {
        this.f18072f.m23119a(new a(str, str2, interfaceC8909e));
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public void mo23260a(String str, InterfaceC8914c interfaceC8914c) {
        Logger.m23808i(this.f18067a, "load interstitial");
        this.f18072f.m23119a(new e(str, interfaceC8914c));
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public void mo23261a(Map<String, String> map, InterfaceC8909e interfaceC8909e) {
        this.f18072f.m23119a(new x(map, interfaceC8909e));
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public void mo23262a(JSONObject jSONObject) {
        this.f18072f.m23119a(new o(jSONObject));
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public void mo23263a(JSONObject jSONObject, InterfaceC8913b interfaceC8913b) {
        this.f18072f.m23119a(new j(jSONObject, interfaceC8913b));
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public void mo23264a(JSONObject jSONObject, InterfaceC8914c interfaceC8914c) {
        this.f18072f.m23119a(new g(jSONObject, interfaceC8914c));
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public void mo23265a(JSONObject jSONObject, InterfaceC8915d interfaceC8915d) {
        this.f18072f.m23119a(new c(jSONObject, interfaceC8915d));
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public boolean mo23267a(String str) {
        if (this.f18068b == null || !m23379k()) {
            return false;
        }
        return this.f18068b.mo23267a(str);
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: b */
    public void mo23269b() {
        InterfaceC7233r interfaceC7233r;
        if (!m23379k() || (interfaceC7233r = this.f18068b) == null) {
            return;
        }
        interfaceC7233r.mo23269b();
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: b */
    public void mo23271b(Context context) {
        InterfaceC7233r interfaceC7233r;
        if (!m23379k() || (interfaceC7233r = this.f18068b) == null) {
            return;
        }
        interfaceC7233r.mo23271b(context);
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: b */
    public void mo23272b(C7245c c7245c, Map<String, String> map, InterfaceC8914c interfaceC8914c) {
        this.f18072f.m23119a(new f(c7245c, map, interfaceC8914c));
    }

    /* renamed from: b */
    void m23384b(Runnable runnable) {
        C6911b c6911b = this.f18073g;
        if (c6911b != null) {
            c6911b.m20641c(runnable);
        } else {
            Logger.m23806e(this.f18067a, "mThreadManager = null");
        }
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7224i
    /* renamed from: b */
    public void mo23338b(String str) {
        Logger.m23808i(this.f18067a, "handleControllerFailed ");
        C7172a c7172a = new C7172a();
        c7172a.m22876a(C7199b.f17749z, str);
        c7172a.m22876a(C7199b.f17747x, String.valueOf(this.f18074h.m23332m()));
        C7177f.m22891a(C7179h.f17179o, c7172a.m22877a());
        this.f18074h.m23322a(false);
        m23375e(str);
        if (this.f18070d != null) {
            Logger.m23808i(this.f18067a, "cancel timer mControllerReadyTimer");
            this.f18070d.cancel();
        }
        m23373d(str);
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: b */
    public void mo23275b(JSONObject jSONObject) {
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    @Deprecated
    /* renamed from: c */
    public void mo23276c() {
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7224i
    /* renamed from: c */
    public void mo23339c(String str) {
        C7177f.m22891a(C7179h.f17189y, new C7172a().m22876a(C7199b.f17747x, str).m22877a());
        CountDownTimer countDownTimer = this.f18070d;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        m23373d(str);
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: d */
    public void mo23279d() {
        InterfaceC7233r interfaceC7233r;
        if (!m23379k() || (interfaceC7233r = this.f18068b) == null) {
            return;
        }
        interfaceC7233r.mo23279d();
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    public void destroy() {
        Logger.m23808i(this.f18067a, "destroy controller");
        CountDownTimer countDownTimer = this.f18070d;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        C7214d c7214d = this.f18072f;
        if (c7214d != null) {
            c7214d.m23120b();
        }
        this.f18070d = null;
        m23384b(new p());
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: e */
    public void mo23280e() {
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7224i
    /* renamed from: f */
    public void mo23340f() {
        Logger.m23808i(this.f18067a, "handleControllerReady ");
        this.f18077k.m23773a(getType());
        if (C7246d.c.Web.equals(getType())) {
            C7177f.m22891a(C7179h.f17169e, new C7172a().m22876a(C7199b.f17747x, String.valueOf(this.f18074h.m23332m())).m22877a());
            m23381m();
        }
        m23378j();
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    public C7246d.c getType() {
        InterfaceC7233r interfaceC7233r = this.f18068b;
        return interfaceC7233r != null ? interfaceC7233r.getType() : C7246d.c.None;
    }

    /* renamed from: i */
    public InterfaceC7233r m23385i() {
        return this.f18068b;
    }
}
