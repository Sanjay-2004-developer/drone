package com.iab.omid.library.ironsrc.publisher;

import android.webkit.WebView;
import com.iab.omid.library.ironsrc.adsession.AdEvents;
import com.iab.omid.library.ironsrc.adsession.AdSessionConfiguration;
import com.iab.omid.library.ironsrc.adsession.AdSessionContext;
import com.iab.omid.library.ironsrc.adsession.C6694a;
import com.iab.omid.library.ironsrc.adsession.ErrorType;
import com.iab.omid.library.ironsrc.adsession.VerificationScriptResource;
import com.iab.omid.library.ironsrc.adsession.media.MediaEvents;
import com.iab.omid.library.ironsrc.internal.C6707f;
import com.iab.omid.library.ironsrc.internal.C6708g;
import com.iab.omid.library.ironsrc.utils.C6717a;
import com.iab.omid.library.ironsrc.utils.C6718b;
import com.iab.omid.library.ironsrc.utils.C6719c;
import com.iab.omid.library.ironsrc.utils.C6722f;
import com.iab.omid.library.ironsrc.weakreference.C6738b;
import com.mbridge.msdk.MBridgeConstans;
import java.util.Date;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class AdSessionStatePublisher {

    /* renamed from: a */
    private C6738b f14225a;

    /* renamed from: b */
    private AdEvents f14226b;

    /* renamed from: c */
    private MediaEvents f14227c;

    /* renamed from: d */
    private EnumC6714a f14228d;

    /* renamed from: e */
    private long f14229e;

    /* renamed from: com.iab.omid.library.ironsrc.publisher.AdSessionStatePublisher$a */
    enum EnumC6714a {
        AD_STATE_IDLE,
        AD_STATE_VISIBLE,
        AD_STATE_NOTVISIBLE
    }

    public AdSessionStatePublisher() {
        m19898a();
        this.f14225a = new C6738b(null);
    }

    /* renamed from: a */
    public void m19898a() {
        this.f14229e = C6722f.m19956b();
        this.f14228d = EnumC6714a.AD_STATE_IDLE;
    }

    /* renamed from: a */
    public void m19899a(float f2) {
        C6708g.m19866a().m19868a(getWebView(), f2);
    }

    /* renamed from: a */
    void m19900a(WebView webView) {
        this.f14225a = new C6738b(webView);
    }

    /* renamed from: a */
    public void m19901a(AdEvents adEvents) {
        this.f14226b = adEvents;
    }

    /* renamed from: a */
    public void m19902a(AdSessionConfiguration adSessionConfiguration) {
        C6708g.m19866a().m19876a(getWebView(), adSessionConfiguration.toJsonObject());
    }

    /* renamed from: a */
    public void m19903a(ErrorType errorType, String str) {
        C6708g.m19866a().m19869a(getWebView(), errorType, str);
    }

    /* renamed from: a */
    public void mo19904a(C6694a c6694a, AdSessionContext adSessionContext) {
        m19905a(c6694a, adSessionContext, null);
    }

    /* renamed from: a */
    protected void m19905a(C6694a c6694a, AdSessionContext adSessionContext, JSONObject jSONObject) {
        String adSessionId = c6694a.getAdSessionId();
        JSONObject jSONObject2 = new JSONObject();
        C6719c.m19938a(jSONObject2, "environment", MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        C6719c.m19938a(jSONObject2, "adSessionType", adSessionContext.getAdSessionContextType());
        C6719c.m19938a(jSONObject2, "deviceInfo", C6718b.m19929d());
        C6719c.m19938a(jSONObject2, "deviceCategory", C6717a.m19924a().toString());
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("clid");
        jSONArray.put("vlid");
        C6719c.m19938a(jSONObject2, "supports", jSONArray);
        JSONObject jSONObject3 = new JSONObject();
        C6719c.m19938a(jSONObject3, "partnerName", adSessionContext.getPartner().getName());
        C6719c.m19938a(jSONObject3, "partnerVersion", adSessionContext.getPartner().getVersion());
        C6719c.m19938a(jSONObject2, "omidNativeInfo", jSONObject3);
        JSONObject jSONObject4 = new JSONObject();
        C6719c.m19938a(jSONObject4, "libraryVersion", "1.4.2-Ironsrc");
        C6719c.m19938a(jSONObject4, "appId", C6707f.m19863b().m19864a().getApplicationContext().getPackageName());
        C6719c.m19938a(jSONObject2, MBridgeConstans.DYNAMIC_VIEW_WX_APP, jSONObject4);
        if (adSessionContext.getContentUrl() != null) {
            C6719c.m19938a(jSONObject2, "contentUrl", adSessionContext.getContentUrl());
        }
        if (adSessionContext.getCustomReferenceData() != null) {
            C6719c.m19938a(jSONObject2, "customReferenceData", adSessionContext.getCustomReferenceData());
        }
        JSONObject jSONObject5 = new JSONObject();
        for (VerificationScriptResource verificationScriptResource : adSessionContext.getVerificationScriptResources()) {
            C6719c.m19938a(jSONObject5, verificationScriptResource.getVendorKey(), verificationScriptResource.getVerificationParameters());
        }
        C6708g.m19866a().m19873a(getWebView(), adSessionId, jSONObject2, jSONObject5, jSONObject);
    }

    /* renamed from: a */
    public void m19906a(MediaEvents mediaEvents) {
        this.f14227c = mediaEvents;
    }

    /* renamed from: a */
    public void m19907a(String str) {
        C6708g.m19866a().m19872a(getWebView(), str, (JSONObject) null);
    }

    /* renamed from: a */
    public void m19908a(String str, long j2) {
        if (j2 >= this.f14229e) {
            EnumC6714a enumC6714a = this.f14228d;
            EnumC6714a enumC6714a2 = EnumC6714a.AD_STATE_NOTVISIBLE;
            if (enumC6714a != enumC6714a2) {
                this.f14228d = enumC6714a2;
                C6708g.m19866a().m19870a(getWebView(), str);
            }
        }
    }

    /* renamed from: a */
    public void m19909a(String str, JSONObject jSONObject) {
        C6708g.m19866a().m19872a(getWebView(), str, jSONObject);
    }

    /* renamed from: a */
    public void m19910a(Date date) {
        if (date == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        C6719c.m19938a(jSONObject, "timestamp", Long.valueOf(date.getTime()));
        C6708g.m19866a().m19882c(getWebView(), jSONObject);
    }

    /* renamed from: a */
    public void m19911a(JSONObject jSONObject) {
        C6708g.m19866a().m19880b(getWebView(), jSONObject);
    }

    /* renamed from: a */
    public void m19912a(boolean z) {
        if (m19917e()) {
            C6708g.m19866a().m19879b(getWebView(), z ? "foregrounded" : "backgrounded");
        }
    }

    /* renamed from: b */
    public void mo19913b() {
        this.f14225a.clear();
    }

    /* renamed from: b */
    public void m19914b(String str, long j2) {
        if (j2 >= this.f14229e) {
            this.f14228d = EnumC6714a.AD_STATE_VISIBLE;
            C6708g.m19866a().m19870a(getWebView(), str);
        }
    }

    /* renamed from: c */
    public AdEvents m19915c() {
        return this.f14226b;
    }

    /* renamed from: d */
    public MediaEvents m19916d() {
        return this.f14227c;
    }

    /* renamed from: e */
    public boolean m19917e() {
        return this.f14225a.get() != null;
    }

    /* renamed from: f */
    public void m19918f() {
        C6708g.m19866a().m19867a(getWebView());
    }

    /* renamed from: g */
    public void m19919g() {
        C6708g.m19866a().m19878b(getWebView());
    }

    public WebView getWebView() {
        return this.f14225a.get();
    }

    /* renamed from: h */
    public void m19920h() {
        C6708g.m19866a().m19881c(getWebView());
    }

    /* renamed from: i */
    public void mo19921i() {
    }
}
