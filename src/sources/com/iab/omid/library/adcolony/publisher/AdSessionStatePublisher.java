package com.iab.omid.library.adcolony.publisher;

import android.webkit.WebView;
import com.iab.omid.library.adcolony.adsession.AdEvents;
import com.iab.omid.library.adcolony.adsession.AdSessionConfiguration;
import com.iab.omid.library.adcolony.adsession.AdSessionContext;
import com.iab.omid.library.adcolony.adsession.C6465a;
import com.iab.omid.library.adcolony.adsession.ErrorType;
import com.iab.omid.library.adcolony.adsession.VerificationScriptResource;
import com.iab.omid.library.adcolony.adsession.media.MediaEvents;
import com.iab.omid.library.adcolony.p288b.C6470d;
import com.iab.omid.library.adcolony.p288b.C6471e;
import com.iab.omid.library.adcolony.p290d.C6478a;
import com.iab.omid.library.adcolony.p290d.C6479b;
import com.iab.omid.library.adcolony.p290d.C6481d;
import com.iab.omid.library.adcolony.p291e.C6485b;
import com.mbridge.msdk.MBridgeConstans;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class AdSessionStatePublisher {

    /* renamed from: a */
    private C6485b f13549a;

    /* renamed from: b */
    private AdEvents f13550b;

    /* renamed from: c */
    private MediaEvents f13551c;

    /* renamed from: d */
    private EnumC6486a f13552d;

    /* renamed from: e */
    private long f13553e;

    /* renamed from: com.iab.omid.library.adcolony.publisher.AdSessionStatePublisher$a */
    enum EnumC6486a {
        AD_STATE_IDLE,
        AD_STATE_VISIBLE,
        AD_STATE_NOTVISIBLE
    }

    public AdSessionStatePublisher() {
        m18920i();
        this.f13549a = new C6485b(null);
    }

    /* renamed from: a */
    public void mo18898a() {
    }

    /* renamed from: a */
    public void m18899a(float f2) {
        C6471e.m18818a().m18820a(getWebView(), f2);
    }

    /* renamed from: a */
    void m18900a(WebView webView) {
        this.f13549a = new C6485b(webView);
    }

    /* renamed from: a */
    public void m18901a(AdEvents adEvents) {
        this.f13550b = adEvents;
    }

    /* renamed from: a */
    public void m18902a(AdSessionConfiguration adSessionConfiguration) {
        C6471e.m18818a().m18827a(getWebView(), adSessionConfiguration.toJsonObject());
    }

    /* renamed from: a */
    public void m18903a(ErrorType errorType, String str) {
        C6471e.m18818a().m18821a(getWebView(), errorType, str);
    }

    /* renamed from: a */
    public void mo18904a(C6465a c6465a, AdSessionContext adSessionContext) {
        m18905a(c6465a, adSessionContext, null);
    }

    /* renamed from: a */
    protected void m18905a(C6465a c6465a, AdSessionContext adSessionContext, JSONObject jSONObject) {
        String adSessionId = c6465a.getAdSessionId();
        JSONObject jSONObject2 = new JSONObject();
        C6479b.m18866a(jSONObject2, "environment", MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        C6479b.m18866a(jSONObject2, "adSessionType", adSessionContext.getAdSessionContextType());
        C6479b.m18866a(jSONObject2, "deviceInfo", C6478a.m18858d());
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("clid");
        jSONArray.put("vlid");
        C6479b.m18866a(jSONObject2, "supports", jSONArray);
        JSONObject jSONObject3 = new JSONObject();
        C6479b.m18866a(jSONObject3, "partnerName", adSessionContext.getPartner().getName());
        C6479b.m18866a(jSONObject3, "partnerVersion", adSessionContext.getPartner().getVersion());
        C6479b.m18866a(jSONObject2, "omidNativeInfo", jSONObject3);
        JSONObject jSONObject4 = new JSONObject();
        C6479b.m18866a(jSONObject4, "libraryVersion", "1.3.30-Adcolony");
        C6479b.m18866a(jSONObject4, "appId", C6470d.m18815a().m18817b().getApplicationContext().getPackageName());
        C6479b.m18866a(jSONObject2, MBridgeConstans.DYNAMIC_VIEW_WX_APP, jSONObject4);
        if (adSessionContext.getContentUrl() != null) {
            C6479b.m18866a(jSONObject2, "contentUrl", adSessionContext.getContentUrl());
        }
        if (adSessionContext.getCustomReferenceData() != null) {
            C6479b.m18866a(jSONObject2, "customReferenceData", adSessionContext.getCustomReferenceData());
        }
        JSONObject jSONObject5 = new JSONObject();
        for (VerificationScriptResource verificationScriptResource : adSessionContext.getVerificationScriptResources()) {
            C6479b.m18866a(jSONObject5, verificationScriptResource.getVendorKey(), verificationScriptResource.getVerificationParameters());
        }
        C6471e.m18818a().m18824a(getWebView(), adSessionId, jSONObject2, jSONObject5, jSONObject);
    }

    /* renamed from: a */
    public void m18906a(MediaEvents mediaEvents) {
        this.f13551c = mediaEvents;
    }

    /* renamed from: a */
    public void m18907a(String str) {
        C6471e.m18818a().m18823a(getWebView(), str, (JSONObject) null);
    }

    /* renamed from: a */
    public void m18908a(String str, long j2) {
        if (j2 >= this.f13553e) {
            this.f13552d = EnumC6486a.AD_STATE_VISIBLE;
            C6471e.m18818a().m18831b(getWebView(), str);
        }
    }

    /* renamed from: a */
    public void m18909a(String str, JSONObject jSONObject) {
        C6471e.m18818a().m18823a(getWebView(), str, jSONObject);
    }

    /* renamed from: a */
    public void m18910a(JSONObject jSONObject) {
        C6471e.m18818a().m18832b(getWebView(), jSONObject);
    }

    /* renamed from: a */
    public void m18911a(boolean z) {
        if (m18916e()) {
            C6471e.m18818a().m18834c(getWebView(), z ? "foregrounded" : "backgrounded");
        }
    }

    /* renamed from: b */
    public void mo18912b() {
        this.f13549a.clear();
    }

    /* renamed from: b */
    public void m18913b(String str, long j2) {
        if (j2 >= this.f13553e) {
            EnumC6486a enumC6486a = this.f13552d;
            EnumC6486a enumC6486a2 = EnumC6486a.AD_STATE_NOTVISIBLE;
            if (enumC6486a != enumC6486a2) {
                this.f13552d = enumC6486a2;
                C6471e.m18818a().m18831b(getWebView(), str);
            }
        }
    }

    /* renamed from: c */
    public AdEvents m18914c() {
        return this.f13550b;
    }

    /* renamed from: d */
    public MediaEvents m18915d() {
        return this.f13551c;
    }

    /* renamed from: e */
    public boolean m18916e() {
        return this.f13549a.get() != null;
    }

    /* renamed from: f */
    public void m18917f() {
        C6471e.m18818a().m18819a(getWebView());
    }

    /* renamed from: g */
    public void m18918g() {
        C6471e.m18818a().m18830b(getWebView());
    }

    public WebView getWebView() {
        return this.f13549a.get();
    }

    /* renamed from: h */
    public void m18919h() {
        C6471e.m18818a().m18833c(getWebView());
    }

    /* renamed from: i */
    public void m18920i() {
        this.f13553e = C6481d.m18879a();
        this.f13552d = EnumC6486a.AD_STATE_IDLE;
    }
}
