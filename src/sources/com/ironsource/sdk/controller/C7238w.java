package com.ironsource.sdk.controller;

import android.app.Activity;
import android.content.Context;
import com.ironsource.environment.thread.C6911b;
import com.ironsource.sdk.controller.InterfaceC7227l;
import com.ironsource.sdk.controller.InterfaceC7233r;
import com.ironsource.sdk.data.C7245c;
import com.ironsource.sdk.data.C7246d;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p442q.InterfaceC8909e;
import p443r.InterfaceC8913b;
import p443r.InterfaceC8914c;
import p443r.InterfaceC8915d;

/* renamed from: com.ironsource.sdk.controller.w */
/* loaded from: classes3.dex */
public class C7238w implements InterfaceC7233r {

    /* renamed from: a */
    private final C6911b f18211a;

    /* renamed from: b */
    private final String f18212b;

    /* renamed from: com.ironsource.sdk.controller.w$a */
    class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ InterfaceC8914c f18213a;

        /* renamed from: b */
        final /* synthetic */ C7245c f18214b;

        a(InterfaceC8914c interfaceC8914c, C7245c c7245c) {
            this.f18213a = interfaceC8914c;
            this.f18214b = c7245c;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f18213a.mo23026b(this.f18214b.m23519h(), C7238w.this.f18212b);
        }
    }

    /* renamed from: com.ironsource.sdk.controller.w$b */
    class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ InterfaceC8913b f18216a;

        /* renamed from: b */
        final /* synthetic */ Map f18217b;

        b(InterfaceC8913b interfaceC8913b, Map map) {
            this.f18216a = interfaceC8913b;
            this.f18217b = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f18216a.mo23012a((String) this.f18217b.get("demandSourceName"), C7238w.this.f18212b);
        }
    }

    /* renamed from: com.ironsource.sdk.controller.w$c */
    class c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ InterfaceC8913b f18219a;

        /* renamed from: b */
        final /* synthetic */ JSONObject f18220b;

        c(InterfaceC8913b interfaceC8913b, JSONObject jSONObject) {
            this.f18219a = interfaceC8913b;
            this.f18220b = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f18219a.mo23012a(this.f18220b.optString("demandSourceName"), C7238w.this.f18212b);
        }
    }

    /* renamed from: com.ironsource.sdk.controller.w$d */
    class d implements Runnable {

        /* renamed from: a */
        final /* synthetic */ InterfaceC7233r.a f18222a;

        /* renamed from: b */
        final /* synthetic */ InterfaceC7227l.c f18223b;

        d(InterfaceC7233r.a aVar, InterfaceC7227l.c cVar) {
            this.f18222a = aVar;
            this.f18223b = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (this.f18222a == null) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("success", false);
                jSONObject.put("reason", C7238w.this.f18212b);
                this.f18222a.mo23386a(new InterfaceC7227l.a(this.f18223b.getCom.ironsource.sdk.controller.l.b.b java.lang.String(), jSONObject));
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.w$e */
    class e implements Runnable {

        /* renamed from: a */
        final /* synthetic */ InterfaceC8909e f18225a;

        e(InterfaceC8909e interfaceC8909e) {
            this.f18225a = interfaceC8909e;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f18225a.onOfferwallInitFail(C7238w.this.f18212b);
        }
    }

    /* renamed from: com.ironsource.sdk.controller.w$f */
    class f implements Runnable {

        /* renamed from: a */
        final /* synthetic */ InterfaceC8909e f18227a;

        f(InterfaceC8909e interfaceC8909e) {
            this.f18227a = interfaceC8909e;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f18227a.onOWShowFail(C7238w.this.f18212b);
            this.f18227a.onOfferwallInitFail(C7238w.this.f18212b);
        }
    }

    /* renamed from: com.ironsource.sdk.controller.w$g */
    class g implements Runnable {

        /* renamed from: a */
        final /* synthetic */ InterfaceC8909e f18229a;

        g(InterfaceC8909e interfaceC8909e) {
            this.f18229a = interfaceC8909e;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f18229a.onGetOWCreditsFailed(C7238w.this.f18212b);
        }
    }

    /* renamed from: com.ironsource.sdk.controller.w$h */
    class h implements Runnable {

        /* renamed from: a */
        final /* synthetic */ InterfaceC8915d f18231a;

        /* renamed from: b */
        final /* synthetic */ C7245c f18232b;

        h(InterfaceC8915d interfaceC8915d, C7245c c7245c) {
            this.f18231a = interfaceC8915d;
            this.f18232b = c7245c;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f18231a.mo23008a(C7246d.e.RewardedVideo, this.f18232b.m23519h(), C7238w.this.f18212b);
        }
    }

    /* renamed from: com.ironsource.sdk.controller.w$i */
    class i implements Runnable {

        /* renamed from: a */
        final /* synthetic */ InterfaceC8915d f18234a;

        /* renamed from: b */
        final /* synthetic */ JSONObject f18235b;

        i(InterfaceC8915d interfaceC8915d, JSONObject jSONObject) {
            this.f18234a = interfaceC8915d;
            this.f18235b = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f18234a.mo23035d(this.f18235b.optString("demandSourceName"), C7238w.this.f18212b);
        }
    }

    /* renamed from: com.ironsource.sdk.controller.w$j */
    class j implements Runnable {

        /* renamed from: a */
        final /* synthetic */ InterfaceC8914c f18237a;

        /* renamed from: b */
        final /* synthetic */ C7245c f18238b;

        j(InterfaceC8914c interfaceC8914c, C7245c c7245c) {
            this.f18237a = interfaceC8914c;
            this.f18238b = c7245c;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f18237a.mo23008a(C7246d.e.Interstitial, this.f18238b.m23519h(), C7238w.this.f18212b);
        }
    }

    /* renamed from: com.ironsource.sdk.controller.w$k */
    class k implements Runnable {

        /* renamed from: a */
        final /* synthetic */ InterfaceC8914c f18240a;

        /* renamed from: b */
        final /* synthetic */ String f18241b;

        k(InterfaceC8914c interfaceC8914c, String str) {
            this.f18240a = interfaceC8914c;
            this.f18241b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f18240a.mo23032c(this.f18241b, C7238w.this.f18212b);
        }
    }

    /* renamed from: com.ironsource.sdk.controller.w$l */
    class l implements Runnable {

        /* renamed from: a */
        final /* synthetic */ InterfaceC8914c f18243a;

        /* renamed from: b */
        final /* synthetic */ C7245c f18244b;

        l(InterfaceC8914c interfaceC8914c, C7245c c7245c) {
            this.f18243a = interfaceC8914c;
            this.f18244b = c7245c;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f18243a.mo23032c(this.f18244b.m23519h(), C7238w.this.f18212b);
        }
    }

    /* renamed from: com.ironsource.sdk.controller.w$m */
    class m implements Runnable {

        /* renamed from: a */
        final /* synthetic */ InterfaceC8914c f18246a;

        /* renamed from: b */
        final /* synthetic */ JSONObject f18247b;

        m(InterfaceC8914c interfaceC8914c, JSONObject jSONObject) {
            this.f18246a = interfaceC8914c;
            this.f18247b = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f18246a.mo23026b(this.f18247b.optString("demandSourceName"), C7238w.this.f18212b);
        }
    }

    C7238w(String str, C6911b c6911b) {
        this.f18211a = c6911b;
        this.f18212b = str;
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public void mo23236a(Activity activity) {
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public void mo23237a(Context context) {
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public void mo23240a(InterfaceC7227l.c cVar, InterfaceC7233r.a aVar) {
        m23454a(new d(aVar, cVar));
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public void mo23246a(C7245c c7245c) {
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public void mo23247a(C7245c c7245c, Map<String, String> map, InterfaceC8913b interfaceC8913b) {
        if (interfaceC8913b != null) {
            m23454a(new b(interfaceC8913b, map));
        }
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public void mo23248a(C7245c c7245c, Map<String, String> map, InterfaceC8914c interfaceC8914c) {
        if (interfaceC8914c != null) {
            m23454a(new a(interfaceC8914c, c7245c));
        }
    }

    /* renamed from: a */
    void m23454a(Runnable runnable) {
        C6911b c6911b = this.f18211a;
        if (c6911b != null) {
            c6911b.m20639b(runnable);
        }
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public void mo23254a(String str, String str2, C7245c c7245c, InterfaceC8913b interfaceC8913b) {
        if (interfaceC8913b != null) {
            interfaceC8913b.mo23008a(C7246d.e.Banner, c7245c.m23519h(), this.f18212b);
        }
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public void mo23255a(String str, String str2, C7245c c7245c, InterfaceC8914c interfaceC8914c) {
        if (interfaceC8914c != null) {
            m23454a(new j(interfaceC8914c, c7245c));
        }
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public void mo23256a(String str, String str2, C7245c c7245c, InterfaceC8915d interfaceC8915d) {
        if (interfaceC8915d != null) {
            m23454a(new h(interfaceC8915d, c7245c));
        }
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public void mo23258a(String str, String str2, Map<String, String> map, InterfaceC8909e interfaceC8909e) {
        if (interfaceC8909e != null) {
            m23454a(new e(interfaceC8909e));
        }
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public void mo23259a(String str, String str2, InterfaceC8909e interfaceC8909e) {
        if (interfaceC8909e != null) {
            m23454a(new g(interfaceC8909e));
        }
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public void mo23260a(String str, InterfaceC8914c interfaceC8914c) {
        if (interfaceC8914c != null) {
            m23454a(new k(interfaceC8914c, str));
        }
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public void mo23261a(Map<String, String> map, InterfaceC8909e interfaceC8909e) {
        if (interfaceC8909e != null) {
            m23454a(new f(interfaceC8909e));
        }
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public void mo23262a(JSONObject jSONObject) {
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public void mo23263a(JSONObject jSONObject, InterfaceC8913b interfaceC8913b) {
        if (interfaceC8913b != null) {
            m23454a(new c(interfaceC8913b, jSONObject));
        }
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public void mo23264a(JSONObject jSONObject, InterfaceC8914c interfaceC8914c) {
        if (interfaceC8914c != null) {
            m23454a(new m(interfaceC8914c, jSONObject));
        }
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public void mo23265a(JSONObject jSONObject, InterfaceC8915d interfaceC8915d) {
        if (interfaceC8915d != null) {
            m23454a(new i(interfaceC8915d, jSONObject));
        }
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: a */
    public boolean mo23267a(String str) {
        return false;
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: b */
    public void mo23269b() {
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: b */
    public void mo23271b(Context context) {
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: b */
    public void mo23272b(C7245c c7245c, Map<String, String> map, InterfaceC8914c interfaceC8914c) {
        if (interfaceC8914c != null) {
            m23454a(new l(interfaceC8914c, c7245c));
        }
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: b */
    public void mo23275b(JSONObject jSONObject) {
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: c */
    public void mo23276c() {
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: d */
    public void mo23279d() {
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    public void destroy() {
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    /* renamed from: e */
    public void mo23280e() {
    }

    @Override // com.ironsource.sdk.controller.InterfaceC7233r
    public C7246d.c getType() {
        return C7246d.c.Native;
    }
}
