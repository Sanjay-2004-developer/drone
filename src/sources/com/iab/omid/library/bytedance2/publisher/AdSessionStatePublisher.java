package com.iab.omid.library.bytedance2.publisher;

import android.webkit.WebView;
import com.iab.omid.library.bytedance2.adsession.AdEvents;
import com.iab.omid.library.bytedance2.adsession.AdSessionConfiguration;
import com.iab.omid.library.bytedance2.adsession.AdSessionContext;
import com.iab.omid.library.bytedance2.adsession.C6648a;
import com.iab.omid.library.bytedance2.adsession.ErrorType;
import com.iab.omid.library.bytedance2.adsession.VerificationScriptResource;
import com.iab.omid.library.bytedance2.adsession.media.MediaEvents;
import com.iab.omid.library.bytedance2.internal.C6661f;
import com.iab.omid.library.bytedance2.internal.C6662g;
import com.iab.omid.library.bytedance2.utils.C6671a;
import com.iab.omid.library.bytedance2.utils.C6672b;
import com.iab.omid.library.bytedance2.utils.C6673c;
import com.iab.omid.library.bytedance2.utils.C6676f;
import com.iab.omid.library.bytedance2.weakreference.C6692b;
import com.mbridge.msdk.MBridgeConstans;
import java.util.Date;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class AdSessionStatePublisher {

    /* renamed from: a */
    private C6692b f14100a;

    /* renamed from: b */
    private AdEvents f14101b;

    /* renamed from: c */
    private MediaEvents f14102c;

    /* renamed from: d */
    private EnumC6668a f14103d;

    /* renamed from: e */
    private long f14104e;

    /* renamed from: com.iab.omid.library.bytedance2.publisher.AdSessionStatePublisher$a */
    enum EnumC6668a {
        AD_STATE_IDLE,
        AD_STATE_VISIBLE,
        AD_STATE_NOTVISIBLE
    }

    public AdSessionStatePublisher() {
        m19663a();
        this.f14100a = new C6692b(null);
    }

    /* renamed from: a */
    public void m19663a() {
        this.f14104e = C6676f.m19721b();
        this.f14103d = EnumC6668a.AD_STATE_IDLE;
    }

    /* renamed from: a */
    public void m19664a(float f2) {
        C6662g.m19631a().m19633a(getWebView(), f2);
    }

    /* renamed from: a */
    void m19665a(WebView webView) {
        this.f14100a = new C6692b(webView);
    }

    /* renamed from: a */
    public void m19666a(AdEvents adEvents) {
        this.f14101b = adEvents;
    }

    /* renamed from: a */
    public void m19667a(AdSessionConfiguration adSessionConfiguration) {
        C6662g.m19631a().m19641a(getWebView(), adSessionConfiguration.toJsonObject());
    }

    /* renamed from: a */
    public void m19668a(ErrorType errorType, String str) {
        C6662g.m19631a().m19634a(getWebView(), errorType, str);
    }

    /* renamed from: a */
    public void mo19669a(C6648a c6648a, AdSessionContext adSessionContext) {
        m19670a(c6648a, adSessionContext, null);
    }

    /* renamed from: a */
    protected void m19670a(C6648a c6648a, AdSessionContext adSessionContext, JSONObject jSONObject) {
        String adSessionId = c6648a.getAdSessionId();
        JSONObject jSONObject2 = new JSONObject();
        C6673c.m19703a(jSONObject2, "environment", MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        C6673c.m19703a(jSONObject2, "adSessionType", adSessionContext.getAdSessionContextType());
        C6673c.m19703a(jSONObject2, "deviceInfo", C6672b.m19694d());
        C6673c.m19703a(jSONObject2, "deviceCategory", C6671a.m19689a().toString());
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("clid");
        jSONArray.put("vlid");
        C6673c.m19703a(jSONObject2, "supports", jSONArray);
        JSONObject jSONObject3 = new JSONObject();
        C6673c.m19703a(jSONObject3, "partnerName", adSessionContext.getPartner().getName());
        C6673c.m19703a(jSONObject3, "partnerVersion", adSessionContext.getPartner().getVersion());
        C6673c.m19703a(jSONObject2, "omidNativeInfo", jSONObject3);
        JSONObject jSONObject4 = new JSONObject();
        C6673c.m19703a(jSONObject4, "libraryVersion", "1.4.4-Bytedance2");
        C6673c.m19703a(jSONObject4, "appId", C6661f.m19628b().m19629a().getApplicationContext().getPackageName());
        C6673c.m19703a(jSONObject2, MBridgeConstans.DYNAMIC_VIEW_WX_APP, jSONObject4);
        if (adSessionContext.getContentUrl() != null) {
            C6673c.m19703a(jSONObject2, "contentUrl", adSessionContext.getContentUrl());
        }
        if (adSessionContext.getCustomReferenceData() != null) {
            C6673c.m19703a(jSONObject2, "customReferenceData", adSessionContext.getCustomReferenceData());
        }
        JSONObject jSONObject5 = new JSONObject();
        for (VerificationScriptResource verificationScriptResource : adSessionContext.getVerificationScriptResources()) {
            C6673c.m19703a(jSONObject5, verificationScriptResource.getVendorKey(), verificationScriptResource.getVerificationParameters());
        }
        C6662g.m19631a().m19638a(getWebView(), adSessionId, jSONObject2, jSONObject5, jSONObject);
    }

    /* renamed from: a */
    public void m19671a(MediaEvents mediaEvents) {
        this.f14102c = mediaEvents;
    }

    /* renamed from: a */
    public void m19672a(String str) {
        C6662g.m19631a().m19637a(getWebView(), str, (JSONObject) null);
    }

    /* renamed from: a */
    public void m19673a(String str, long j2) {
        if (j2 >= this.f14104e) {
            EnumC6668a enumC6668a = this.f14103d;
            EnumC6668a enumC6668a2 = EnumC6668a.AD_STATE_NOTVISIBLE;
            if (enumC6668a != enumC6668a2) {
                this.f14103d = enumC6668a2;
                C6662g.m19631a().m19635a(getWebView(), str);
            }
        }
    }

    /* renamed from: a */
    public void m19674a(String str, JSONObject jSONObject) {
        C6662g.m19631a().m19637a(getWebView(), str, jSONObject);
    }

    /* renamed from: a */
    public void m19675a(Date date) {
        if (date == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        C6673c.m19703a(jSONObject, "timestamp", Long.valueOf(date.getTime()));
        C6662g.m19631a().m19647c(getWebView(), jSONObject);
    }

    /* renamed from: a */
    public void m19676a(JSONObject jSONObject) {
        C6662g.m19631a().m19645b(getWebView(), jSONObject);
    }

    /* renamed from: a */
    public void m19677a(boolean z) {
        if (m19682e()) {
            C6662g.m19631a().m19644b(getWebView(), z ? "foregrounded" : "backgrounded");
        }
    }

    /* renamed from: b */
    public void mo19678b() {
        this.f14100a.clear();
    }

    /* renamed from: b */
    public void m19679b(String str, long j2) {
        if (j2 >= this.f14104e) {
            this.f14103d = EnumC6668a.AD_STATE_VISIBLE;
            C6662g.m19631a().m19635a(getWebView(), str);
        }
    }

    /* renamed from: c */
    public AdEvents m19680c() {
        return this.f14101b;
    }

    /* renamed from: d */
    public MediaEvents m19681d() {
        return this.f14102c;
    }

    /* renamed from: e */
    public boolean m19682e() {
        return this.f14100a.get() != null;
    }

    /* renamed from: f */
    public void m19683f() {
        C6662g.m19631a().m19632a(getWebView());
    }

    /* renamed from: g */
    public void m19684g() {
        C6662g.m19631a().m19643b(getWebView());
    }

    public WebView getWebView() {
        return this.f14100a.get();
    }

    /* renamed from: h */
    public void m19685h() {
        C6662g.m19631a().m19646c(getWebView());
    }

    /* renamed from: i */
    public void mo19686i() {
    }
}
