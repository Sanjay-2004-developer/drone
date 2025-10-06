package com.iab.omid.library.bigosg.g;

import android.webkit.WebView;
import com.iab.omid.library.bigosg.b.d;
import com.iab.omid.library.bigosg.b.k;
import com.iab.omid.library.bigosg.b.l;
import com.iab.omid.library.bigosg.c.e;
import com.mbridge.msdk.MBridgeConstans;
import java.util.Collections;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public com.iab.omid.library.bigosg.f.b f8293a;

    /* renamed from: b, reason: collision with root package name */
    public com.iab.omid.library.bigosg.b.a f8294b;

    /* renamed from: c, reason: collision with root package name */
    public com.iab.omid.library.bigosg.b.a.b f8295c;

    /* renamed from: d, reason: collision with root package name */
    public int f8296d;

    /* renamed from: e, reason: collision with root package name */
    public long f8297e;

    /* JADX WARN: $VALUES field not found */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* renamed from: com.iab.omid.library.bigosg.g.a$a, reason: collision with other inner class name */
    public static final class EnumC0197a {

        /* renamed from: a, reason: collision with root package name */
        public static final int f8298a = 1;

        /* renamed from: b, reason: collision with root package name */
        public static final int f8299b = 2;

        /* renamed from: c, reason: collision with root package name */
        public static final int f8300c = 3;

        /* renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ int[] f8301d = {1, 2, 3};
    }

    public a() {
        d();
        this.f8293a = new com.iab.omid.library.bigosg.f.b(null);
    }

    public void a() {
    }

    public final void a(float f2) {
        e.a().a(c(), f2);
    }

    final void a(WebView webView) {
        this.f8293a = new com.iab.omid.library.bigosg.f.b(webView);
    }

    public void a(l lVar, d dVar) {
        a(lVar, dVar, null);
    }

    protected final void a(l lVar, d dVar, JSONObject jSONObject) {
        String str = lVar.f8246f;
        JSONObject jSONObject2 = new JSONObject();
        com.iab.omid.library.bigosg.e.b.a(jSONObject2, "environment", MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        com.iab.omid.library.bigosg.e.b.a(jSONObject2, "adSessionType", dVar.f8202h);
        com.iab.omid.library.bigosg.e.b.a(jSONObject2, "deviceInfo", com.iab.omid.library.bigosg.e.a.a());
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("clid");
        jSONArray.put("vlid");
        com.iab.omid.library.bigosg.e.b.a(jSONObject2, "supports", jSONArray);
        JSONObject jSONObject3 = new JSONObject();
        com.iab.omid.library.bigosg.e.b.a(jSONObject3, "partnerName", dVar.f8195a.f8235a);
        com.iab.omid.library.bigosg.e.b.a(jSONObject3, "partnerVersion", dVar.f8195a.f8236b);
        com.iab.omid.library.bigosg.e.b.a(jSONObject2, "omidNativeInfo", jSONObject3);
        JSONObject jSONObject4 = new JSONObject();
        com.iab.omid.library.bigosg.e.b.a(jSONObject4, "libraryVersion", "1.3.0-Bigosg");
        com.iab.omid.library.bigosg.e.b.a(jSONObject4, "appId", com.iab.omid.library.bigosg.c.d.a().f8273a.getApplicationContext().getPackageName());
        com.iab.omid.library.bigosg.e.b.a(jSONObject2, MBridgeConstans.DYNAMIC_VIEW_WX_APP, jSONObject4);
        if (dVar.f8201g != null) {
            com.iab.omid.library.bigosg.e.b.a(jSONObject2, "contentUrl", dVar.f8201g);
        }
        if (dVar.f8200f != null) {
            com.iab.omid.library.bigosg.e.b.a(jSONObject2, "customReferenceData", dVar.f8200f);
        }
        JSONObject jSONObject5 = new JSONObject();
        for (k kVar : Collections.unmodifiableList(dVar.f8197c)) {
            com.iab.omid.library.bigosg.e.b.a(jSONObject5, kVar.f8237a, kVar.f8239c);
        }
        e.a().a(c(), str, jSONObject2, jSONObject5, jSONObject);
    }

    public final void a(String str) {
        e.a().a(c(), str, (JSONObject) null);
    }

    public final void a(String str, JSONObject jSONObject) {
        e.a().a(c(), str, jSONObject);
    }

    public void b() {
        this.f8293a.clear();
    }

    public final WebView c() {
        return (WebView) this.f8293a.get();
    }

    public final void d() {
        this.f8297e = System.nanoTime();
        this.f8296d = EnumC0197a.f8298a;
    }
}
