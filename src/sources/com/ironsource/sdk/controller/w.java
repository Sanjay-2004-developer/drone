package com.ironsource.sdk.controller;

import android.app.Activity;
import android.content.Context;
import com.ironsource.sdk.controller.l;
import com.ironsource.sdk.controller.r;
import com.ironsource.sdk.data.d;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class w implements r {

    /* renamed from: a, reason: collision with root package name */
    private final com.ironsource.environment.thread.b f11635a;

    /* renamed from: b, reason: collision with root package name */
    private final String f11636b;

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ r.c f11637a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.ironsource.sdk.data.c f11638b;

        a(r.c cVar, com.ironsource.sdk.data.c cVar2) {
            this.f11637a = cVar;
            this.f11638b = cVar2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f11637a.b(this.f11638b.h(), w.this.f11636b);
        }
    }

    class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ r.b f11640a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Map f11641b;

        b(r.b bVar, Map map) {
            this.f11640a = bVar;
            this.f11641b = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f11640a.a((String) this.f11641b.get("demandSourceName"), w.this.f11636b);
        }
    }

    class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ r.b f11643a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ JSONObject f11644b;

        c(r.b bVar, JSONObject jSONObject) {
            this.f11643a = bVar;
            this.f11644b = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f11643a.a(this.f11644b.optString("demandSourceName"), w.this.f11636b);
        }
    }

    class d implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ r.a f11646a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ l.c f11647b;

        d(r.a aVar, l.c cVar) {
            this.f11646a = aVar;
            this.f11647b = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (this.f11646a == null) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("success", false);
                jSONObject.put("reason", w.this.f11636b);
                this.f11646a.a(new l.a(this.f11647b.getCom.ironsource.sdk.controller.l.b.b java.lang.String(), jSONObject));
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
    }

    class e implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ q.e f11649a;

        e(q.e eVar) {
            this.f11649a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f11649a.onOfferwallInitFail(w.this.f11636b);
        }
    }

    class f implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ q.e f11651a;

        f(q.e eVar) {
            this.f11651a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f11651a.onOWShowFail(w.this.f11636b);
            this.f11651a.onOfferwallInitFail(w.this.f11636b);
        }
    }

    class g implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ q.e f11653a;

        g(q.e eVar) {
            this.f11653a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f11653a.onGetOWCreditsFailed(w.this.f11636b);
        }
    }

    class h implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ r.d f11655a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.ironsource.sdk.data.c f11656b;

        h(r.d dVar, com.ironsource.sdk.data.c cVar) {
            this.f11655a = dVar;
            this.f11656b = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f11655a.a(d.e.RewardedVideo, this.f11656b.h(), w.this.f11636b);
        }
    }

    class i implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ r.d f11658a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ JSONObject f11659b;

        i(r.d dVar, JSONObject jSONObject) {
            this.f11658a = dVar;
            this.f11659b = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f11658a.d(this.f11659b.optString("demandSourceName"), w.this.f11636b);
        }
    }

    class j implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ r.c f11661a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.ironsource.sdk.data.c f11662b;

        j(r.c cVar, com.ironsource.sdk.data.c cVar2) {
            this.f11661a = cVar;
            this.f11662b = cVar2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f11661a.a(d.e.Interstitial, this.f11662b.h(), w.this.f11636b);
        }
    }

    class k implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ r.c f11664a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f11665b;

        k(r.c cVar, String str) {
            this.f11664a = cVar;
            this.f11665b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f11664a.c(this.f11665b, w.this.f11636b);
        }
    }

    class l implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ r.c f11667a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.ironsource.sdk.data.c f11668b;

        l(r.c cVar, com.ironsource.sdk.data.c cVar2) {
            this.f11667a = cVar;
            this.f11668b = cVar2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f11667a.c(this.f11668b.h(), w.this.f11636b);
        }
    }

    class m implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ r.c f11670a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ JSONObject f11671b;

        m(r.c cVar, JSONObject jSONObject) {
            this.f11670a = cVar;
            this.f11671b = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f11670a.b(this.f11671b.optString("demandSourceName"), w.this.f11636b);
        }
    }

    w(String str, com.ironsource.environment.thread.b bVar) {
        this.f11635a = bVar;
        this.f11636b = str;
    }

    @Override // com.ironsource.sdk.controller.r
    public void a(Activity activity) {
    }

    @Override // com.ironsource.sdk.controller.r
    public void a(Context context) {
    }

    @Override // com.ironsource.sdk.controller.r
    public void a(l.c cVar, r.a aVar) {
        a(new d(aVar, cVar));
    }

    @Override // com.ironsource.sdk.controller.r
    public void a(com.ironsource.sdk.data.c cVar) {
    }

    @Override // com.ironsource.sdk.controller.r
    public void a(com.ironsource.sdk.data.c cVar, Map<String, String> map, r.b bVar) {
        if (bVar != null) {
            a(new b(bVar, map));
        }
    }

    @Override // com.ironsource.sdk.controller.r
    public void a(com.ironsource.sdk.data.c cVar, Map<String, String> map, r.c cVar2) {
        if (cVar2 != null) {
            a(new a(cVar2, cVar));
        }
    }

    void a(Runnable runnable) {
        com.ironsource.environment.thread.b bVar = this.f11635a;
        if (bVar != null) {
            bVar.b(runnable);
        }
    }

    @Override // com.ironsource.sdk.controller.r
    public void a(String str, String str2, com.ironsource.sdk.data.c cVar, r.b bVar) {
        if (bVar != null) {
            bVar.a(d.e.Banner, cVar.h(), this.f11636b);
        }
    }

    @Override // com.ironsource.sdk.controller.r
    public void a(String str, String str2, com.ironsource.sdk.data.c cVar, r.c cVar2) {
        if (cVar2 != null) {
            a(new j(cVar2, cVar));
        }
    }

    @Override // com.ironsource.sdk.controller.r
    public void a(String str, String str2, com.ironsource.sdk.data.c cVar, r.d dVar) {
        if (dVar != null) {
            a(new h(dVar, cVar));
        }
    }

    @Override // com.ironsource.sdk.controller.r
    public void a(String str, String str2, Map<String, String> map, q.e eVar) {
        if (eVar != null) {
            a(new e(eVar));
        }
    }

    @Override // com.ironsource.sdk.controller.r
    public void a(String str, String str2, q.e eVar) {
        if (eVar != null) {
            a(new g(eVar));
        }
    }

    @Override // com.ironsource.sdk.controller.r
    public void a(String str, r.c cVar) {
        if (cVar != null) {
            a(new k(cVar, str));
        }
    }

    @Override // com.ironsource.sdk.controller.r
    public void a(Map<String, String> map, q.e eVar) {
        if (eVar != null) {
            a(new f(eVar));
        }
    }

    @Override // com.ironsource.sdk.controller.r
    public void a(JSONObject jSONObject) {
    }

    @Override // com.ironsource.sdk.controller.r
    public void a(JSONObject jSONObject, r.b bVar) {
        if (bVar != null) {
            a(new c(bVar, jSONObject));
        }
    }

    @Override // com.ironsource.sdk.controller.r
    public void a(JSONObject jSONObject, r.c cVar) {
        if (cVar != null) {
            a(new m(cVar, jSONObject));
        }
    }

    @Override // com.ironsource.sdk.controller.r
    public void a(JSONObject jSONObject, r.d dVar) {
        if (dVar != null) {
            a(new i(dVar, jSONObject));
        }
    }

    @Override // com.ironsource.sdk.controller.r
    public boolean a(String str) {
        return false;
    }

    @Override // com.ironsource.sdk.controller.r
    public void b() {
    }

    @Override // com.ironsource.sdk.controller.r
    public void b(Context context) {
    }

    @Override // com.ironsource.sdk.controller.r
    public void b(com.ironsource.sdk.data.c cVar, Map<String, String> map, r.c cVar2) {
        if (cVar2 != null) {
            a(new l(cVar2, cVar));
        }
    }

    @Override // com.ironsource.sdk.controller.r
    public void b(JSONObject jSONObject) {
    }

    @Override // com.ironsource.sdk.controller.r
    public void c() {
    }

    @Override // com.ironsource.sdk.controller.r
    public void d() {
    }

    @Override // com.ironsource.sdk.controller.r
    public void destroy() {
    }

    @Override // com.ironsource.sdk.controller.r
    public void e() {
    }

    @Override // com.ironsource.sdk.controller.r
    public d.c getType() {
        return d.c.Native;
    }
}
