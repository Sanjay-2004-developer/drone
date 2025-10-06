package com.iab.omid.library.vungle.publisher;

import android.webkit.WebView;
import com.iab.omid.library.vungle.adsession.AdEvents;
import com.iab.omid.library.vungle.adsession.AdSessionConfiguration;
import com.iab.omid.library.vungle.adsession.AdSessionContext;
import com.iab.omid.library.vungle.adsession.C6786a;
import com.iab.omid.library.vungle.adsession.ErrorType;
import com.iab.omid.library.vungle.adsession.VerificationScriptResource;
import com.iab.omid.library.vungle.adsession.media.MediaEvents;
import com.iab.omid.library.vungle.internal.C6799f;
import com.iab.omid.library.vungle.internal.C6800g;
import com.iab.omid.library.vungle.utils.C6809a;
import com.iab.omid.library.vungle.utils.C6810b;
import com.iab.omid.library.vungle.utils.C6811c;
import com.iab.omid.library.vungle.utils.C6814f;
import com.iab.omid.library.vungle.weakreference.C6830b;
import com.mbridge.msdk.MBridgeConstans;
import java.util.Date;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class AdSessionStatePublisher {

    /* renamed from: a */
    private C6830b f14476a;

    /* renamed from: b */
    private AdEvents f14477b;

    /* renamed from: c */
    private MediaEvents f14478c;

    /* renamed from: d */
    private EnumC6806a f14479d;

    /* renamed from: e */
    private long f14480e;

    /* renamed from: com.iab.omid.library.vungle.publisher.AdSessionStatePublisher$a */
    enum EnumC6806a {
        AD_STATE_IDLE,
        AD_STATE_VISIBLE,
        AD_STATE_NOTVISIBLE
    }

    public AdSessionStatePublisher() {
        m20368a();
        this.f14476a = new C6830b(null);
    }

    /* renamed from: a */
    public void m20368a() {
        this.f14480e = C6814f.m20426b();
        this.f14479d = EnumC6806a.AD_STATE_IDLE;
    }

    /* renamed from: a */
    public void m20369a(float f2) {
        C6800g.m20336a().m20338a(getWebView(), f2);
    }

    /* renamed from: a */
    void m20370a(WebView webView) {
        this.f14476a = new C6830b(webView);
    }

    /* renamed from: a */
    public void m20371a(AdEvents adEvents) {
        this.f14477b = adEvents;
    }

    /* renamed from: a */
    public void m20372a(AdSessionConfiguration adSessionConfiguration) {
        C6800g.m20336a().m20346a(getWebView(), adSessionConfiguration.toJsonObject());
    }

    /* renamed from: a */
    public void m20373a(ErrorType errorType, String str) {
        C6800g.m20336a().m20339a(getWebView(), errorType, str);
    }

    /* renamed from: a */
    public void mo20374a(C6786a c6786a, AdSessionContext adSessionContext) {
        m20375a(c6786a, adSessionContext, null);
    }

    /* renamed from: a */
    protected void m20375a(C6786a c6786a, AdSessionContext adSessionContext, JSONObject jSONObject) {
        String adSessionId = c6786a.getAdSessionId();
        JSONObject jSONObject2 = new JSONObject();
        C6811c.m20408a(jSONObject2, "environment", MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        C6811c.m20408a(jSONObject2, "adSessionType", adSessionContext.getAdSessionContextType());
        C6811c.m20408a(jSONObject2, "deviceInfo", C6810b.m20399d());
        C6811c.m20408a(jSONObject2, "deviceCategory", C6809a.m20394a().toString());
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("clid");
        jSONArray.put("vlid");
        C6811c.m20408a(jSONObject2, "supports", jSONArray);
        JSONObject jSONObject3 = new JSONObject();
        C6811c.m20408a(jSONObject3, "partnerName", adSessionContext.getPartner().getName());
        C6811c.m20408a(jSONObject3, "partnerVersion", adSessionContext.getPartner().getVersion());
        C6811c.m20408a(jSONObject2, "omidNativeInfo", jSONObject3);
        JSONObject jSONObject4 = new JSONObject();
        C6811c.m20408a(jSONObject4, "libraryVersion", "1.4.8-Vungle");
        C6811c.m20408a(jSONObject4, "appId", C6799f.m20333b().m20334a().getApplicationContext().getPackageName());
        C6811c.m20408a(jSONObject2, MBridgeConstans.DYNAMIC_VIEW_WX_APP, jSONObject4);
        if (adSessionContext.getContentUrl() != null) {
            C6811c.m20408a(jSONObject2, "contentUrl", adSessionContext.getContentUrl());
        }
        if (adSessionContext.getCustomReferenceData() != null) {
            C6811c.m20408a(jSONObject2, "customReferenceData", adSessionContext.getCustomReferenceData());
        }
        JSONObject jSONObject5 = new JSONObject();
        for (VerificationScriptResource verificationScriptResource : adSessionContext.getVerificationScriptResources()) {
            C6811c.m20408a(jSONObject5, verificationScriptResource.getVendorKey(), verificationScriptResource.getVerificationParameters());
        }
        C6800g.m20336a().m20343a(getWebView(), adSessionId, jSONObject2, jSONObject5, jSONObject);
    }

    /* renamed from: a */
    public void m20376a(MediaEvents mediaEvents) {
        this.f14478c = mediaEvents;
    }

    /* renamed from: a */
    public void m20377a(String str) {
        C6800g.m20336a().m20342a(getWebView(), str, (JSONObject) null);
    }

    /* renamed from: a */
    public void m20378a(String str, long j2) {
        if (j2 >= this.f14480e) {
            EnumC6806a enumC6806a = this.f14479d;
            EnumC6806a enumC6806a2 = EnumC6806a.AD_STATE_NOTVISIBLE;
            if (enumC6806a != enumC6806a2) {
                this.f14479d = enumC6806a2;
                C6800g.m20336a().m20340a(getWebView(), str);
            }
        }
    }

    /* renamed from: a */
    public void m20379a(String str, JSONObject jSONObject) {
        C6800g.m20336a().m20342a(getWebView(), str, jSONObject);
    }

    /* renamed from: a */
    public void m20380a(Date date) {
        if (date == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        C6811c.m20408a(jSONObject, "timestamp", Long.valueOf(date.getTime()));
        C6800g.m20336a().m20352c(getWebView(), jSONObject);
    }

    /* renamed from: a */
    public void m20381a(JSONObject jSONObject) {
        C6800g.m20336a().m20350b(getWebView(), jSONObject);
    }

    /* renamed from: a */
    public void m20382a(boolean z) {
        if (m20387e()) {
            C6800g.m20336a().m20349b(getWebView(), z ? "foregrounded" : "backgrounded");
        }
    }

    /* renamed from: b */
    public void mo20383b() {
        this.f14476a.clear();
    }

    /* renamed from: b */
    public void m20384b(String str, long j2) {
        if (j2 >= this.f14480e) {
            this.f14479d = EnumC6806a.AD_STATE_VISIBLE;
            C6800g.m20336a().m20340a(getWebView(), str);
        }
    }

    /* renamed from: c */
    public AdEvents m20385c() {
        return this.f14477b;
    }

    /* renamed from: d */
    public MediaEvents m20386d() {
        return this.f14478c;
    }

    /* renamed from: e */
    public boolean m20387e() {
        return this.f14476a.get() != null;
    }

    /* renamed from: f */
    public void m20388f() {
        C6800g.m20336a().m20337a(getWebView());
    }

    /* renamed from: g */
    public void m20389g() {
        C6800g.m20336a().m20348b(getWebView());
    }

    public WebView getWebView() {
        return this.f14476a.get();
    }

    /* renamed from: h */
    public void m20390h() {
        C6800g.m20336a().m20351c(getWebView());
    }

    /* renamed from: i */
    public void mo20391i() {
    }
}
