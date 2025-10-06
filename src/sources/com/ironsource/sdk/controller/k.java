package com.ironsource.sdk.controller;

import android.app.Activity;
import android.content.Context;
import android.os.CountDownTimer;
import android.util.Log;
import com.ironsource.sdk.IronSourceNetwork;
import com.ironsource.sdk.constants.a;
import com.ironsource.sdk.controller.l;
import com.ironsource.sdk.controller.r;
import com.ironsource.sdk.data.d;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.Logger;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class k implements com.ironsource.sdk.controller.i, com.ironsource.sdk.controller.r {

    /* renamed from: b, reason: collision with root package name */
    private com.ironsource.sdk.controller.r f11492b;

    /* renamed from: d, reason: collision with root package name */
    private CountDownTimer f11494d;

    /* renamed from: g, reason: collision with root package name */
    private final com.ironsource.environment.thread.b f11497g;

    /* renamed from: h, reason: collision with root package name */
    private final g0 f11498h;

    /* renamed from: k, reason: collision with root package name */
    private final com.ironsource.sdk.service.d f11501k;

    /* renamed from: a, reason: collision with root package name */
    private final String f11491a = CampaignEx.JSON_KEY_AD_K;

    /* renamed from: c, reason: collision with root package name */
    private d.b f11493c = d.b.None;

    /* renamed from: e, reason: collision with root package name */
    private final com.ironsource.sdk.controller.d f11495e = new com.ironsource.sdk.controller.d("NativeCommandExecutor");

    /* renamed from: f, reason: collision with root package name */
    private final com.ironsource.sdk.controller.d f11496f = new com.ironsource.sdk.controller.d("ControllerCommandsExecutor");

    /* renamed from: i, reason: collision with root package name */
    private final Map<String, r.a> f11499i = new HashMap();

    /* renamed from: j, reason: collision with root package name */
    private final Map<String, r.b> f11500j = new HashMap();

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f11502a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f11503b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ q.e f11504c;

        a(String str, String str2, q.e eVar) {
            this.f11502a = str;
            this.f11503b = str2;
            this.f11504c = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (k.this.f11492b != null) {
                k.this.f11492b.a(this.f11502a, this.f11503b, this.f11504c);
            }
        }
    }

    class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f11506a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f11507b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.ironsource.sdk.data.c f11508c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ r.d f11509d;

        b(String str, String str2, com.ironsource.sdk.data.c cVar, r.d dVar) {
            this.f11506a = str;
            this.f11507b = str2;
            this.f11508c = cVar;
            this.f11509d = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (k.this.f11492b != null) {
                k.this.f11492b.a(this.f11506a, this.f11507b, this.f11508c, this.f11509d);
            }
        }
    }

    class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ JSONObject f11511a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ r.d f11512b;

        c(JSONObject jSONObject, r.d dVar) {
            this.f11511a = jSONObject;
            this.f11512b = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (k.this.f11492b != null) {
                k.this.f11492b.a(this.f11511a, this.f11512b);
            }
        }
    }

    class d implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f11514a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f11515b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.ironsource.sdk.data.c f11516c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ r.c f11517d;

        d(String str, String str2, com.ironsource.sdk.data.c cVar, r.c cVar2) {
            this.f11514a = str;
            this.f11515b = str2;
            this.f11516c = cVar;
            this.f11517d = cVar2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (k.this.f11492b != null) {
                k.this.f11492b.a(this.f11514a, this.f11515b, this.f11516c, this.f11517d);
            }
        }
    }

    class e implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f11519a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ r.c f11520b;

        e(String str, r.c cVar) {
            this.f11519a = str;
            this.f11520b = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (k.this.f11492b != null) {
                k.this.f11492b.a(this.f11519a, this.f11520b);
            }
        }
    }

    class f implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.ironsource.sdk.data.c f11522a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Map f11523b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ r.c f11524c;

        f(com.ironsource.sdk.data.c cVar, Map map, r.c cVar2) {
            this.f11522a = cVar;
            this.f11523b = map;
            this.f11524c = cVar2;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.ironsource.sdk.Events.f.a(com.ironsource.sdk.Events.h.f10858j, new com.ironsource.sdk.Events.a().a(com.ironsource.sdk.constants.b.u, this.f11522a.f()).a(com.ironsource.sdk.constants.b.v, com.ironsource.sdk.Events.g.a(this.f11522a, d.e.Interstitial)).a(com.ironsource.sdk.constants.b.w, Boolean.valueOf(com.ironsource.sdk.Events.g.a(this.f11522a))).a(com.ironsource.sdk.constants.b.G, Long.valueOf(com.ironsource.sdk.service.a.f11943a.b(this.f11522a.h()))).a());
            if (k.this.f11492b != null) {
                k.this.f11492b.b(this.f11522a, this.f11523b, this.f11524c);
            }
        }
    }

    class g implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ JSONObject f11526a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ r.c f11527b;

        g(JSONObject jSONObject, r.c cVar) {
            this.f11526a = jSONObject;
            this.f11527b = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (k.this.f11492b != null) {
                k.this.f11492b.a(this.f11526a, this.f11527b);
            }
        }
    }

    class h implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.ironsource.sdk.data.c f11529a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Map f11530b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ r.c f11531c;

        h(com.ironsource.sdk.data.c cVar, Map map, r.c cVar2) {
            this.f11529a = cVar;
            this.f11530b = map;
            this.f11531c = cVar2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (k.this.f11492b != null) {
                k.this.f11492b.a(this.f11529a, this.f11530b, this.f11531c);
            }
        }
    }

    class i implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f11533a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f11534b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.ironsource.sdk.data.c f11535c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ r.b f11536d;

        i(String str, String str2, com.ironsource.sdk.data.c cVar, r.b bVar) {
            this.f11533a = str;
            this.f11534b = str2;
            this.f11535c = cVar;
            this.f11536d = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (k.this.f11492b != null) {
                k.this.f11492b.a(this.f11533a, this.f11534b, this.f11535c, this.f11536d);
            }
        }
    }

    class j implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ JSONObject f11538a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ r.b f11539b;

        j(JSONObject jSONObject, r.b bVar) {
            this.f11538a = jSONObject;
            this.f11539b = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (k.this.f11492b != null) {
                k.this.f11492b.a(this.f11538a, this.f11539b);
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.k$k, reason: collision with other inner class name */
    class C0242k implements r.a {
        C0242k() {
        }

        @Override // com.ironsource.sdk.controller.r.a
        public void a(l.a aVar) {
            r.a aVar2 = (r.a) k.this.f11499i.remove(aVar.c());
            if (aVar2 != null) {
                aVar2.a(aVar);
            }
        }
    }

    class l implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.ironsource.sdk.data.c f11542a;

        l(com.ironsource.sdk.data.c cVar) {
            this.f11542a = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (k.this.f11492b != null) {
                k.this.f11492b.a(this.f11542a);
            }
        }
    }

    class m implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.ironsource.sdk.data.c f11544a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Map f11545b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ r.b f11546c;

        m(com.ironsource.sdk.data.c cVar, Map map, r.b bVar) {
            this.f11544a = cVar;
            this.f11545b = map;
            this.f11546c = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (k.this.f11492b != null) {
                k.this.f11492b.a(this.f11544a, this.f11545b, this.f11546c);
            }
        }
    }

    class n implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ r.a f11548a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ l.c f11549b;

        n(r.a aVar, l.c cVar) {
            this.f11548a = aVar;
            this.f11549b = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (k.this.f11492b != null) {
                if (this.f11548a != null) {
                    k.this.f11499i.put(this.f11549b.getCom.ironsource.sdk.controller.l.b.b java.lang.String(), this.f11548a);
                }
                k.this.f11492b.a(this.f11549b, this.f11548a);
            }
        }
    }

    class o implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ JSONObject f11551a;

        o(JSONObject jSONObject) {
            this.f11551a = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (k.this.f11492b != null) {
                k.this.f11492b.a(this.f11551a);
            }
        }
    }

    class p implements Runnable {
        p() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (k.this.f11492b != null) {
                k.this.f11492b.destroy();
                k.this.f11492b = null;
            }
        }
    }

    class q implements r.b {
        q() {
        }

        @Override // com.ironsource.sdk.controller.r.b
        public void a(com.ironsource.sdk.controller.v vVar) {
            r.b bVar = (r.b) k.this.f11500j.get(vVar.d());
            if (bVar != null) {
                bVar.a(vVar);
            }
        }
    }

    class r implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f11555a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.ironsource.sdk.controller.e f11556b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.ironsource.sdk.service.e f11557c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.ironsource.sdk.controller.o f11558d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f11559e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ com.ironsource.sdk.precache.e f11560f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ String f11561g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ String f11562h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ String f11563i;

        r(Context context, com.ironsource.sdk.controller.e eVar, com.ironsource.sdk.service.e eVar2, com.ironsource.sdk.controller.o oVar, int i2, com.ironsource.sdk.precache.e eVar3, String str, String str2, String str3) {
            this.f11555a = context;
            this.f11556b = eVar;
            this.f11557c = eVar2;
            this.f11558d = oVar;
            this.f11559e = i2;
            this.f11560f = eVar3;
            this.f11561g = str;
            this.f11562h = str2;
            this.f11563i = str3;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                k kVar = k.this;
                kVar.f11492b = kVar.b(this.f11555a, this.f11556b, this.f11557c, this.f11558d, this.f11559e, this.f11560f, this.f11561g, this.f11562h, this.f11563i);
                k.this.f11492b.e();
            } catch (Throwable th) {
                k.this.d(Log.getStackTraceString(th));
            }
        }
    }

    class s extends CountDownTimer {
        s(long j2, long j3) {
            super(j2, j3);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            Logger.i(k.this.f11491a, "Global Controller Timer Finish");
            k.this.d(a.c.f11100k);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j2) {
            Logger.i(k.this.f11491a, "Global Controller Timer Tick " + j2);
        }
    }

    class t implements Runnable {
        t() {
        }

        @Override // java.lang.Runnable
        public void run() {
            k.this.f();
        }
    }

    class u implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f11567a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f11568b;

        u(String str, String str2) {
            this.f11567a = str;
            this.f11568b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                k kVar = k.this;
                kVar.f11492b = kVar.b(kVar.f11498h.b(), k.this.f11498h.d(), k.this.f11498h.j(), k.this.f11498h.f(), k.this.f11498h.e(), k.this.f11498h.g(), k.this.f11498h.c(), this.f11567a, this.f11568b);
                k.this.f11492b.e();
            } catch (Throwable th) {
                k.this.d(Log.getStackTraceString(th));
            }
        }
    }

    class v extends CountDownTimer {
        v(long j2, long j3) {
            super(j2, j3);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            Logger.i(k.this.f11491a, "Recovered Controller | Global Controller Timer Finish");
            k.this.d(a.c.f11100k);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j2) {
            Logger.i(k.this.f11491a, "Recovered Controller | Global Controller Timer Tick " + j2);
        }
    }

    class w implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f11571a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f11572b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Map f11573c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ q.e f11574d;

        w(String str, String str2, Map map, q.e eVar) {
            this.f11571a = str;
            this.f11572b = str2;
            this.f11573c = map;
            this.f11574d = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (k.this.f11492b != null) {
                k.this.f11492b.a(this.f11571a, this.f11572b, this.f11573c, this.f11574d);
            }
        }
    }

    class x implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Map f11576a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ q.e f11577b;

        x(Map map, q.e eVar) {
            this.f11576a = map;
            this.f11577b = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (k.this.f11492b != null) {
                k.this.f11492b.a(this.f11576a, this.f11577b);
            }
        }
    }

    public k(Context context, com.ironsource.sdk.controller.e eVar, com.ironsource.sdk.service.e eVar2, com.ironsource.sdk.controller.o oVar, com.ironsource.environment.thread.b bVar, int i2, JSONObject jSONObject, String str, String str2, com.ironsource.sdk.service.d dVar) {
        this.f11501k = dVar;
        this.f11497g = bVar;
        String networkStorageDir = IronSourceStorageUtils.getNetworkStorageDir(context);
        com.ironsource.sdk.precache.e a2 = com.ironsource.sdk.precache.e.a(networkStorageDir, bVar, jSONObject);
        this.f11498h = new g0(context, eVar, eVar2, oVar, i2, a2, networkStorageDir);
        a(context, eVar, eVar2, oVar, i2, a2, networkStorageDir, str, str2);
    }

    private void a(Context context, com.ironsource.sdk.controller.e eVar, com.ironsource.sdk.service.e eVar2, com.ironsource.sdk.controller.o oVar, int i2, com.ironsource.sdk.precache.e eVar3, String str, String str2, String str3) {
        b(new r(context, eVar, eVar2, oVar, i2, eVar3, str, str2, str3));
        this.f11494d = new s(200000L, 1000L).start();
    }

    private void a(d.e eVar, com.ironsource.sdk.data.c cVar, String str, String str2) {
        Logger.i(this.f11491a, "recoverWebController for product: " + eVar.toString());
        com.ironsource.sdk.Events.a aVar = new com.ironsource.sdk.Events.a();
        aVar.a(com.ironsource.sdk.constants.b.v, eVar.toString());
        aVar.a(com.ironsource.sdk.constants.b.u, cVar.f());
        com.ironsource.sdk.Events.f.a(com.ironsource.sdk.Events.h.f10850b, aVar.a());
        this.f11498h.o();
        destroy();
        b(new u(str, str2));
        this.f11494d = new v(200000L, 1000L).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public f0 b(Context context, com.ironsource.sdk.controller.e eVar, com.ironsource.sdk.service.e eVar2, com.ironsource.sdk.controller.o oVar, int i2, com.ironsource.sdk.precache.e eVar3, String str, String str2, String str3) throws Throwable {
        com.ironsource.sdk.Events.f.a(com.ironsource.sdk.Events.h.f10851c);
        f0 f0Var = new f0(context, oVar, eVar, this, this.f11497g, i2, eVar3, str, g(), h(), str2, str3);
        com.ironsource.sdk.fileSystem.c cVar = new com.ironsource.sdk.fileSystem.c(context, eVar3, new com.ironsource.sdk.fileSystem.b(this.f11497g.a()), new com.ironsource.sdk.fileSystem.f(eVar3.a()));
        f0Var.a(new c0(context, eVar2));
        f0Var.a(new com.ironsource.sdk.controller.x(context));
        f0Var.a(new y(context));
        f0Var.a(new com.ironsource.sdk.controller.p(context));
        f0Var.a(new com.ironsource.sdk.controller.c(context));
        f0Var.a(new com.ironsource.sdk.controller.q(eVar3.a(), cVar));
        return f0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(String str) {
        com.ironsource.sdk.Events.f.a(com.ironsource.sdk.Events.h.f10852d, new com.ironsource.sdk.Events.a().a(com.ironsource.sdk.constants.b.z, str).a());
        this.f11493c = d.b.Loading;
        this.f11492b = new com.ironsource.sdk.controller.w(str, this.f11497g);
        this.f11495e.c();
        this.f11495e.a();
        com.ironsource.environment.thread.b bVar = this.f11497g;
        if (bVar != null) {
            bVar.b(new t());
        }
    }

    private void e(String str) {
        q.d initListener = IronSourceNetwork.getInitListener();
        if (initListener != null) {
            initListener.onFail(new com.ironsource.sdk.data.e(1001, str));
            IronSourceNetwork.setInitListener(null);
        }
    }

    private r.a g() {
        return new C0242k();
    }

    private r.b h() {
        return new q();
    }

    private void j() {
        Logger.i(this.f11491a, "handleReadyState");
        this.f11493c = d.b.Ready;
        CountDownTimer countDownTimer = this.f11494d;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        l();
        this.f11496f.c();
        this.f11496f.a();
        com.ironsource.sdk.controller.r rVar = this.f11492b;
        if (rVar != null) {
            rVar.c();
        }
    }

    private boolean k() {
        return d.b.Ready.equals(this.f11493c);
    }

    private void l() {
        this.f11498h.a(true);
        com.ironsource.sdk.controller.r rVar = this.f11492b;
        if (rVar != null) {
            rVar.b(this.f11498h.i());
        }
    }

    private void m() {
        q.d initListener = IronSourceNetwork.getInitListener();
        if (initListener != null) {
            initListener.onSuccess();
            IronSourceNetwork.setInitListener(null);
        }
    }

    @Override // com.ironsource.sdk.controller.i
    public void a() {
        Logger.i(this.f11491a, "handleControllerLoaded");
        this.f11493c = d.b.Loaded;
        this.f11495e.c();
        this.f11495e.a();
    }

    @Override // com.ironsource.sdk.controller.r
    public void a(Activity activity) {
        this.f11492b.a(activity);
    }

    @Override // com.ironsource.sdk.controller.r
    public void a(Context context) {
        com.ironsource.sdk.controller.r rVar;
        if (!k() || (rVar = this.f11492b) == null) {
            return;
        }
        rVar.a(context);
    }

    @Override // com.ironsource.sdk.controller.r
    public void a(l.c cVar, r.a aVar) {
        this.f11496f.a(new n(aVar, cVar));
    }

    @Override // com.ironsource.sdk.controller.r
    public void a(com.ironsource.sdk.data.c cVar) {
        this.f11496f.a(new l(cVar));
    }

    @Override // com.ironsource.sdk.controller.r
    public void a(com.ironsource.sdk.data.c cVar, Map<String, String> map, r.b bVar) {
        this.f11496f.a(new m(cVar, map, bVar));
    }

    @Override // com.ironsource.sdk.controller.r
    public void a(com.ironsource.sdk.data.c cVar, Map<String, String> map, r.c cVar2) {
        this.f11496f.a(new h(cVar, map, cVar2));
    }

    public void a(Runnable runnable) {
        this.f11495e.a(runnable);
    }

    public void a(String str, r.b bVar) {
        this.f11500j.put(str, bVar);
    }

    @Override // com.ironsource.sdk.controller.r
    public void a(String str, String str2, com.ironsource.sdk.data.c cVar, r.b bVar) {
        if (this.f11498h.a(getType(), this.f11493c)) {
            a(d.e.Banner, cVar, str, str2);
        }
        this.f11496f.a(new i(str, str2, cVar, bVar));
    }

    @Override // com.ironsource.sdk.controller.r
    public void a(String str, String str2, com.ironsource.sdk.data.c cVar, r.c cVar2) {
        if (this.f11498h.a(getType(), this.f11493c)) {
            a(d.e.Interstitial, cVar, str, str2);
        }
        this.f11496f.a(new d(str, str2, cVar, cVar2));
    }

    @Override // com.ironsource.sdk.controller.r
    public void a(String str, String str2, com.ironsource.sdk.data.c cVar, r.d dVar) {
        if (this.f11498h.a(getType(), this.f11493c)) {
            a(d.e.RewardedVideo, cVar, str, str2);
        }
        this.f11496f.a(new b(str, str2, cVar, dVar));
    }

    @Override // com.ironsource.sdk.controller.r
    public void a(String str, String str2, Map<String, String> map, q.e eVar) {
        this.f11496f.a(new w(str, str2, map, eVar));
    }

    @Override // com.ironsource.sdk.controller.r
    public void a(String str, String str2, q.e eVar) {
        this.f11496f.a(new a(str, str2, eVar));
    }

    @Override // com.ironsource.sdk.controller.r
    public void a(String str, r.c cVar) {
        Logger.i(this.f11491a, "load interstitial");
        this.f11496f.a(new e(str, cVar));
    }

    @Override // com.ironsource.sdk.controller.r
    public void a(Map<String, String> map, q.e eVar) {
        this.f11496f.a(new x(map, eVar));
    }

    @Override // com.ironsource.sdk.controller.r
    public void a(JSONObject jSONObject) {
        this.f11496f.a(new o(jSONObject));
    }

    @Override // com.ironsource.sdk.controller.r
    public void a(JSONObject jSONObject, r.b bVar) {
        this.f11496f.a(new j(jSONObject, bVar));
    }

    @Override // com.ironsource.sdk.controller.r
    public void a(JSONObject jSONObject, r.c cVar) {
        this.f11496f.a(new g(jSONObject, cVar));
    }

    @Override // com.ironsource.sdk.controller.r
    public void a(JSONObject jSONObject, r.d dVar) {
        this.f11496f.a(new c(jSONObject, dVar));
    }

    @Override // com.ironsource.sdk.controller.r
    public boolean a(String str) {
        if (this.f11492b == null || !k()) {
            return false;
        }
        return this.f11492b.a(str);
    }

    @Override // com.ironsource.sdk.controller.r
    public void b() {
        com.ironsource.sdk.controller.r rVar;
        if (!k() || (rVar = this.f11492b) == null) {
            return;
        }
        rVar.b();
    }

    @Override // com.ironsource.sdk.controller.r
    public void b(Context context) {
        com.ironsource.sdk.controller.r rVar;
        if (!k() || (rVar = this.f11492b) == null) {
            return;
        }
        rVar.b(context);
    }

    @Override // com.ironsource.sdk.controller.r
    public void b(com.ironsource.sdk.data.c cVar, Map<String, String> map, r.c cVar2) {
        this.f11496f.a(new f(cVar, map, cVar2));
    }

    void b(Runnable runnable) {
        com.ironsource.environment.thread.b bVar = this.f11497g;
        if (bVar != null) {
            bVar.c(runnable);
        } else {
            Logger.e(this.f11491a, "mThreadManager = null");
        }
    }

    @Override // com.ironsource.sdk.controller.i
    public void b(String str) {
        Logger.i(this.f11491a, "handleControllerFailed ");
        com.ironsource.sdk.Events.a aVar = new com.ironsource.sdk.Events.a();
        aVar.a(com.ironsource.sdk.constants.b.z, str);
        aVar.a(com.ironsource.sdk.constants.b.x, String.valueOf(this.f11498h.m()));
        com.ironsource.sdk.Events.f.a(com.ironsource.sdk.Events.h.f10863o, aVar.a());
        this.f11498h.a(false);
        e(str);
        if (this.f11494d != null) {
            Logger.i(this.f11491a, "cancel timer mControllerReadyTimer");
            this.f11494d.cancel();
        }
        d(str);
    }

    @Override // com.ironsource.sdk.controller.r
    public void b(JSONObject jSONObject) {
    }

    @Override // com.ironsource.sdk.controller.r
    @Deprecated
    public void c() {
    }

    @Override // com.ironsource.sdk.controller.i
    public void c(String str) {
        com.ironsource.sdk.Events.f.a(com.ironsource.sdk.Events.h.y, new com.ironsource.sdk.Events.a().a(com.ironsource.sdk.constants.b.x, str).a());
        CountDownTimer countDownTimer = this.f11494d;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        d(str);
    }

    @Override // com.ironsource.sdk.controller.r
    public void d() {
        com.ironsource.sdk.controller.r rVar;
        if (!k() || (rVar = this.f11492b) == null) {
            return;
        }
        rVar.d();
    }

    @Override // com.ironsource.sdk.controller.r
    public void destroy() {
        Logger.i(this.f11491a, "destroy controller");
        CountDownTimer countDownTimer = this.f11494d;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        com.ironsource.sdk.controller.d dVar = this.f11496f;
        if (dVar != null) {
            dVar.b();
        }
        this.f11494d = null;
        b(new p());
    }

    @Override // com.ironsource.sdk.controller.r
    public void e() {
    }

    @Override // com.ironsource.sdk.controller.i
    public void f() {
        Logger.i(this.f11491a, "handleControllerReady ");
        this.f11501k.a(getType());
        if (d.c.Web.equals(getType())) {
            com.ironsource.sdk.Events.f.a(com.ironsource.sdk.Events.h.f10853e, new com.ironsource.sdk.Events.a().a(com.ironsource.sdk.constants.b.x, String.valueOf(this.f11498h.m())).a());
            m();
        }
        j();
    }

    @Override // com.ironsource.sdk.controller.r
    public d.c getType() {
        com.ironsource.sdk.controller.r rVar = this.f11492b;
        return rVar != null ? rVar.getType() : d.c.None;
    }

    public com.ironsource.sdk.controller.r i() {
        return this.f11492b;
    }
}
