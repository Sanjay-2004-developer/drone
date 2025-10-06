package com.iab.omid.library.applovin.publisher;

import android.webkit.WebView;
import com.iab.omid.library.applovin.adsession.AdEvents;
import com.iab.omid.library.applovin.adsession.AdSessionConfiguration;
import com.iab.omid.library.applovin.adsession.AdSessionContext;
import com.iab.omid.library.applovin.adsession.C6548a;
import com.iab.omid.library.applovin.adsession.ErrorType;
import com.iab.omid.library.applovin.adsession.VerificationScriptResource;
import com.iab.omid.library.applovin.adsession.media.MediaEvents;
import com.iab.omid.library.applovin.internal.C6561f;
import com.iab.omid.library.applovin.internal.C6562g;
import com.iab.omid.library.applovin.utils.C6571a;
import com.iab.omid.library.applovin.utils.C6572b;
import com.iab.omid.library.applovin.utils.C6573c;
import com.iab.omid.library.applovin.utils.C6576f;
import com.iab.omid.library.applovin.weakreference.C6592b;
import com.mbridge.msdk.MBridgeConstans;
import java.util.Date;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class AdSessionStatePublisher {

    /* renamed from: a */
    private String f13793a;

    /* renamed from: b */
    private C6592b f13794b;

    /* renamed from: c */
    private AdEvents f13795c;

    /* renamed from: d */
    private MediaEvents f13796d;

    /* renamed from: e */
    private EnumC6568a f13797e;

    /* renamed from: f */
    private long f13798f;

    /* renamed from: com.iab.omid.library.applovin.publisher.AdSessionStatePublisher$a */
    enum EnumC6568a {
        AD_STATE_IDLE,
        AD_STATE_VISIBLE,
        AD_STATE_NOTVISIBLE
    }

    public AdSessionStatePublisher(String str) {
        m19314a();
        this.f13793a = str;
        this.f13794b = new C6592b(null);
    }

    /* renamed from: a */
    public void m19314a() {
        this.f13798f = C6576f.m19372b();
        this.f13797e = EnumC6568a.AD_STATE_IDLE;
    }

    /* renamed from: a */
    public void m19315a(float f2) {
        C6562g.m19283a().m19285a(getWebView(), this.f13793a, f2);
    }

    /* renamed from: a */
    void m19316a(WebView webView) {
        this.f13794b = new C6592b(webView);
    }

    /* renamed from: a */
    public void m19317a(AdEvents adEvents) {
        this.f13795c = adEvents;
    }

    /* renamed from: a */
    public void m19318a(AdSessionConfiguration adSessionConfiguration) {
        C6562g.m19283a().m19289a(getWebView(), this.f13793a, adSessionConfiguration.toJsonObject());
    }

    /* renamed from: a */
    public void m19319a(ErrorType errorType, String str) {
        C6562g.m19283a().m19286a(getWebView(), this.f13793a, errorType, str);
    }

    /* renamed from: a */
    public void mo19320a(C6548a c6548a, AdSessionContext adSessionContext) {
        m19321a(c6548a, adSessionContext, null);
    }

    /* renamed from: a */
    protected void m19321a(C6548a c6548a, AdSessionContext adSessionContext, JSONObject jSONObject) {
        String adSessionId = c6548a.getAdSessionId();
        JSONObject jSONObject2 = new JSONObject();
        C6573c.m19354a(jSONObject2, "environment", MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        C6573c.m19354a(jSONObject2, "adSessionType", adSessionContext.getAdSessionContextType());
        C6573c.m19354a(jSONObject2, "deviceInfo", C6572b.m19345d());
        C6573c.m19354a(jSONObject2, "deviceCategory", C6571a.m19340a().toString());
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("clid");
        jSONArray.put("vlid");
        C6573c.m19354a(jSONObject2, "supports", jSONArray);
        JSONObject jSONObject3 = new JSONObject();
        C6573c.m19354a(jSONObject3, "partnerName", adSessionContext.getPartner().getName());
        C6573c.m19354a(jSONObject3, "partnerVersion", adSessionContext.getPartner().getVersion());
        C6573c.m19354a(jSONObject2, "omidNativeInfo", jSONObject3);
        JSONObject jSONObject4 = new JSONObject();
        C6573c.m19354a(jSONObject4, "libraryVersion", "1.4.9-Applovin");
        C6573c.m19354a(jSONObject4, "appId", C6561f.m19280b().m19281a().getApplicationContext().getPackageName());
        C6573c.m19354a(jSONObject2, MBridgeConstans.DYNAMIC_VIEW_WX_APP, jSONObject4);
        if (adSessionContext.getContentUrl() != null) {
            C6573c.m19354a(jSONObject2, "contentUrl", adSessionContext.getContentUrl());
        }
        if (adSessionContext.getCustomReferenceData() != null) {
            C6573c.m19354a(jSONObject2, "customReferenceData", adSessionContext.getCustomReferenceData());
        }
        JSONObject jSONObject5 = new JSONObject();
        for (VerificationScriptResource verificationScriptResource : adSessionContext.getVerificationScriptResources()) {
            C6573c.m19354a(jSONObject5, verificationScriptResource.getVendorKey(), verificationScriptResource.getVerificationParameters());
        }
        C6562g.m19283a().m19290a(getWebView(), adSessionId, jSONObject2, jSONObject5, jSONObject);
    }

    /* renamed from: a */
    public void m19322a(MediaEvents mediaEvents) {
        this.f13796d = mediaEvents;
    }

    /* renamed from: a */
    public void m19323a(String str) {
        m19325a(str, (JSONObject) null);
    }

    /* renamed from: a */
    public void m19324a(String str, long j2) {
        if (j2 >= this.f13798f) {
            EnumC6568a enumC6568a = this.f13797e;
            EnumC6568a enumC6568a2 = EnumC6568a.AD_STATE_NOTVISIBLE;
            if (enumC6568a != enumC6568a2) {
                this.f13797e = enumC6568a2;
                C6562g.m19283a().m19287a(getWebView(), this.f13793a, str);
            }
        }
    }

    /* renamed from: a */
    public void m19325a(String str, JSONObject jSONObject) {
        C6562g.m19283a().m19288a(getWebView(), this.f13793a, str, jSONObject);
    }

    /* renamed from: a */
    public void m19326a(Date date) {
        if (date == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        C6573c.m19354a(jSONObject, "timestamp", Long.valueOf(date.getTime()));
        C6562g.m19283a().m19293a(getWebView(), jSONObject);
    }

    /* renamed from: a */
    public void m19327a(JSONObject jSONObject) {
        C6562g.m19283a().m19297b(getWebView(), this.f13793a, jSONObject);
    }

    /* renamed from: a */
    public void m19328a(boolean z) {
        if (m19333e()) {
            C6562g.m19283a().m19296b(getWebView(), this.f13793a, z ? "foregrounded" : "backgrounded");
        }
    }

    /* renamed from: b */
    public void mo19329b() {
        this.f13794b.clear();
    }

    /* renamed from: b */
    public void m19330b(String str, long j2) {
        if (j2 >= this.f13798f) {
            this.f13797e = EnumC6568a.AD_STATE_VISIBLE;
            C6562g.m19283a().m19287a(getWebView(), this.f13793a, str);
        }
    }

    /* renamed from: c */
    public AdEvents m19331c() {
        return this.f13795c;
    }

    /* renamed from: d */
    public MediaEvents m19332d() {
        return this.f13796d;
    }

    /* renamed from: e */
    public boolean m19333e() {
        return this.f13794b.get() != null;
    }

    /* renamed from: f */
    public void m19334f() {
        C6562g.m19283a().m19284a(getWebView(), this.f13793a);
    }

    /* renamed from: g */
    public void m19335g() {
        C6562g.m19283a().m19295b(getWebView(), this.f13793a);
    }

    public WebView getWebView() {
        return this.f13794b.get();
    }

    /* renamed from: h */
    public void m19336h() {
        m19327a((JSONObject) null);
    }

    /* renamed from: i */
    public void mo19337i() {
    }
}
