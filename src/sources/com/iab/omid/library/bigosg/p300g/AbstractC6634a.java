package com.iab.omid.library.bigosg.p300g;

import android.webkit.WebView;
import com.iab.omid.library.bigosg.p294b.C6600a;
import com.iab.omid.library.bigosg.p294b.C6607d;
import com.iab.omid.library.bigosg.p294b.C6614k;
import com.iab.omid.library.bigosg.p294b.C6615l;
import com.iab.omid.library.bigosg.p294b.p295a.C6602b;
import com.iab.omid.library.bigosg.p296c.C6620d;
import com.iab.omid.library.bigosg.p296c.C6621e;
import com.iab.omid.library.bigosg.p298e.C6627a;
import com.iab.omid.library.bigosg.p298e.C6628b;
import com.iab.omid.library.bigosg.p299f.C6633b;
import com.mbridge.msdk.MBridgeConstans;
import java.util.Collections;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.bigosg.g.a */
/* loaded from: classes3.dex */
public abstract class AbstractC6634a {

    /* renamed from: a */
    public C6633b f13985a;

    /* renamed from: b */
    public C6600a f13986b;

    /* renamed from: c */
    public C6602b f13987c;

    /* renamed from: d */
    public int f13988d;

    /* renamed from: e */
    public long f13989e;

    /* JADX WARN: $VALUES field not found */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* renamed from: com.iab.omid.library.bigosg.g.a$a */
    public static final class a {

        /* renamed from: a */
        public static final int f13990a = 1;

        /* renamed from: b */
        public static final int f13991b = 2;

        /* renamed from: c */
        public static final int f13992c = 3;

        /* renamed from: d */
        private static final /* synthetic */ int[] f13993d = {1, 2, 3};
    }

    public AbstractC6634a() {
        m19538d();
        this.f13985a = new C6633b(null);
    }

    /* renamed from: a */
    public void mo19529a() {
    }

    /* renamed from: a */
    public final void m19530a(float f2) {
        C6621e.m19493a().m19497a(m19537c(), f2);
    }

    /* renamed from: a */
    final void m19531a(WebView webView) {
        this.f13985a = new C6633b(webView);
    }

    /* renamed from: a */
    public void mo19532a(C6615l c6615l, C6607d c6607d) {
        m19533a(c6615l, c6607d, null);
    }

    /* renamed from: a */
    protected final void m19533a(C6615l c6615l, C6607d c6607d, JSONObject jSONObject) {
        String str = c6615l.f13938f;
        JSONObject jSONObject2 = new JSONObject();
        C6628b.m19513a(jSONObject2, "environment", MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        C6628b.m19513a(jSONObject2, "adSessionType", c6607d.f13894h);
        C6628b.m19513a(jSONObject2, "deviceInfo", C6627a.m19507a());
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("clid");
        jSONArray.put("vlid");
        C6628b.m19513a(jSONObject2, "supports", jSONArray);
        JSONObject jSONObject3 = new JSONObject();
        C6628b.m19513a(jSONObject3, "partnerName", c6607d.f13887a.f13927a);
        C6628b.m19513a(jSONObject3, "partnerVersion", c6607d.f13887a.f13928b);
        C6628b.m19513a(jSONObject2, "omidNativeInfo", jSONObject3);
        JSONObject jSONObject4 = new JSONObject();
        C6628b.m19513a(jSONObject4, "libraryVersion", "1.3.0-Bigosg");
        C6628b.m19513a(jSONObject4, "appId", C6620d.m19492a().f13965a.getApplicationContext().getPackageName());
        C6628b.m19513a(jSONObject2, MBridgeConstans.DYNAMIC_VIEW_WX_APP, jSONObject4);
        if (c6607d.f13893g != null) {
            C6628b.m19513a(jSONObject2, "contentUrl", c6607d.f13893g);
        }
        if (c6607d.f13892f != null) {
            C6628b.m19513a(jSONObject2, "customReferenceData", c6607d.f13892f);
        }
        JSONObject jSONObject5 = new JSONObject();
        for (C6614k c6614k : Collections.unmodifiableList(c6607d.f13889c)) {
            C6628b.m19513a(jSONObject5, c6614k.f13929a, c6614k.f13931c);
        }
        C6621e.m19493a().m19499a(m19537c(), str, jSONObject2, jSONObject5, jSONObject);
    }

    /* renamed from: a */
    public final void m19534a(String str) {
        C6621e.m19493a().m19498a(m19537c(), str, (JSONObject) null);
    }

    /* renamed from: a */
    public final void m19535a(String str, JSONObject jSONObject) {
        C6621e.m19493a().m19498a(m19537c(), str, jSONObject);
    }

    /* renamed from: b */
    public void mo19536b() {
        this.f13985a.clear();
    }

    /* renamed from: c */
    public final WebView m19537c() {
        return (WebView) this.f13985a.get();
    }

    /* renamed from: d */
    public final void m19538d() {
        this.f13989e = System.nanoTime();
        this.f13988d = a.f13990a;
    }
}
