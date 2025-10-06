package com.iab.omid.library.amazon.publisher;

import android.webkit.WebView;
import com.iab.omid.library.amazon.adsession.AdEvents;
import com.iab.omid.library.amazon.adsession.AdSessionConfiguration;
import com.iab.omid.library.amazon.adsession.AdSessionContext;
import com.iab.omid.library.amazon.adsession.C6502a;
import com.iab.omid.library.amazon.adsession.ErrorType;
import com.iab.omid.library.amazon.adsession.VerificationScriptResource;
import com.iab.omid.library.amazon.adsession.media.MediaEvents;
import com.iab.omid.library.amazon.internal.C6515f;
import com.iab.omid.library.amazon.internal.C6516g;
import com.iab.omid.library.amazon.utils.C6525a;
import com.iab.omid.library.amazon.utils.C6526b;
import com.iab.omid.library.amazon.utils.C6527c;
import com.iab.omid.library.amazon.utils.C6530f;
import com.iab.omid.library.amazon.weakreference.C6546b;
import com.mbridge.msdk.MBridgeConstans;
import java.util.Date;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class AdSessionStatePublisher {

    /* renamed from: a */
    private C6546b f13667a;

    /* renamed from: b */
    private AdEvents f13668b;

    /* renamed from: c */
    private MediaEvents f13669c;

    /* renamed from: d */
    private EnumC6522a f13670d;

    /* renamed from: e */
    private long f13671e;

    /* renamed from: com.iab.omid.library.amazon.publisher.AdSessionStatePublisher$a */
    enum EnumC6522a {
        AD_STATE_IDLE,
        AD_STATE_VISIBLE,
        AD_STATE_NOTVISIBLE
    }

    public AdSessionStatePublisher() {
        m19080a();
        this.f13667a = new C6546b(null);
    }

    /* renamed from: a */
    public void m19080a() {
        this.f13671e = C6530f.m19138b();
        this.f13670d = EnumC6522a.AD_STATE_IDLE;
    }

    /* renamed from: a */
    public void m19081a(float f2) {
        C6516g.m19048a().m19050a(getWebView(), f2);
    }

    /* renamed from: a */
    void m19082a(WebView webView) {
        this.f13667a = new C6546b(webView);
    }

    /* renamed from: a */
    public void m19083a(AdEvents adEvents) {
        this.f13668b = adEvents;
    }

    /* renamed from: a */
    public void m19084a(AdSessionConfiguration adSessionConfiguration) {
        C6516g.m19048a().m19058a(getWebView(), adSessionConfiguration.toJsonObject());
    }

    /* renamed from: a */
    public void m19085a(ErrorType errorType, String str) {
        C6516g.m19048a().m19051a(getWebView(), errorType, str);
    }

    /* renamed from: a */
    public void mo19086a(C6502a c6502a, AdSessionContext adSessionContext) {
        m19087a(c6502a, adSessionContext, null);
    }

    /* renamed from: a */
    protected void m19087a(C6502a c6502a, AdSessionContext adSessionContext, JSONObject jSONObject) {
        String adSessionId = c6502a.getAdSessionId();
        JSONObject jSONObject2 = new JSONObject();
        C6527c.m19120a(jSONObject2, "environment", MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        C6527c.m19120a(jSONObject2, "adSessionType", adSessionContext.getAdSessionContextType());
        C6527c.m19120a(jSONObject2, "deviceInfo", C6526b.m19111d());
        C6527c.m19120a(jSONObject2, "deviceCategory", C6525a.m19106a().toString());
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("clid");
        jSONArray.put("vlid");
        C6527c.m19120a(jSONObject2, "supports", jSONArray);
        JSONObject jSONObject3 = new JSONObject();
        C6527c.m19120a(jSONObject3, "partnerName", adSessionContext.getPartner().getName());
        C6527c.m19120a(jSONObject3, "partnerVersion", adSessionContext.getPartner().getVersion());
        C6527c.m19120a(jSONObject2, "omidNativeInfo", jSONObject3);
        JSONObject jSONObject4 = new JSONObject();
        C6527c.m19120a(jSONObject4, "libraryVersion", "1.4.3-Amazon");
        C6527c.m19120a(jSONObject4, "appId", C6515f.m19045b().m19046a().getApplicationContext().getPackageName());
        C6527c.m19120a(jSONObject2, MBridgeConstans.DYNAMIC_VIEW_WX_APP, jSONObject4);
        if (adSessionContext.getContentUrl() != null) {
            C6527c.m19120a(jSONObject2, "contentUrl", adSessionContext.getContentUrl());
        }
        if (adSessionContext.getCustomReferenceData() != null) {
            C6527c.m19120a(jSONObject2, "customReferenceData", adSessionContext.getCustomReferenceData());
        }
        JSONObject jSONObject5 = new JSONObject();
        for (VerificationScriptResource verificationScriptResource : adSessionContext.getVerificationScriptResources()) {
            C6527c.m19120a(jSONObject5, verificationScriptResource.getVendorKey(), verificationScriptResource.getVerificationParameters());
        }
        C6516g.m19048a().m19055a(getWebView(), adSessionId, jSONObject2, jSONObject5, jSONObject);
    }

    /* renamed from: a */
    public void m19088a(MediaEvents mediaEvents) {
        this.f13669c = mediaEvents;
    }

    /* renamed from: a */
    public void m19089a(String str) {
        C6516g.m19048a().m19054a(getWebView(), str, (JSONObject) null);
    }

    /* renamed from: a */
    public void m19090a(String str, long j2) {
        if (j2 >= this.f13671e) {
            EnumC6522a enumC6522a = this.f13670d;
            EnumC6522a enumC6522a2 = EnumC6522a.AD_STATE_NOTVISIBLE;
            if (enumC6522a != enumC6522a2) {
                this.f13670d = enumC6522a2;
                C6516g.m19048a().m19052a(getWebView(), str);
            }
        }
    }

    /* renamed from: a */
    public void m19091a(String str, JSONObject jSONObject) {
        C6516g.m19048a().m19054a(getWebView(), str, jSONObject);
    }

    /* renamed from: a */
    public void m19092a(Date date) {
        if (date == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        C6527c.m19120a(jSONObject, "timestamp", Long.valueOf(date.getTime()));
        C6516g.m19048a().m19064c(getWebView(), jSONObject);
    }

    /* renamed from: a */
    public void m19093a(JSONObject jSONObject) {
        C6516g.m19048a().m19062b(getWebView(), jSONObject);
    }

    /* renamed from: a */
    public void m19094a(boolean z) {
        if (m19099e()) {
            C6516g.m19048a().m19061b(getWebView(), z ? "foregrounded" : "backgrounded");
        }
    }

    /* renamed from: b */
    public void mo19095b() {
        this.f13667a.clear();
    }

    /* renamed from: b */
    public void m19096b(String str, long j2) {
        if (j2 >= this.f13671e) {
            this.f13670d = EnumC6522a.AD_STATE_VISIBLE;
            C6516g.m19048a().m19052a(getWebView(), str);
        }
    }

    /* renamed from: c */
    public AdEvents m19097c() {
        return this.f13668b;
    }

    /* renamed from: d */
    public MediaEvents m19098d() {
        return this.f13669c;
    }

    /* renamed from: e */
    public boolean m19099e() {
        return this.f13667a.get() != null;
    }

    /* renamed from: f */
    public void m19100f() {
        C6516g.m19048a().m19049a(getWebView());
    }

    /* renamed from: g */
    public void m19101g() {
        C6516g.m19048a().m19060b(getWebView());
    }

    public WebView getWebView() {
        return this.f13667a.get();
    }

    /* renamed from: h */
    public void m19102h() {
        C6516g.m19048a().m19063c(getWebView());
    }

    /* renamed from: i */
    public void mo19103i() {
    }
}
