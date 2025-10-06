package com.iab.omid.library.mmadbridge.publisher;

import android.webkit.WebView;
import com.iab.omid.library.mmadbridge.adsession.AdEvents;
import com.iab.omid.library.mmadbridge.adsession.AdSessionConfiguration;
import com.iab.omid.library.mmadbridge.adsession.AdSessionContext;
import com.iab.omid.library.mmadbridge.adsession.C6740a;
import com.iab.omid.library.mmadbridge.adsession.ErrorType;
import com.iab.omid.library.mmadbridge.adsession.VerificationScriptResource;
import com.iab.omid.library.mmadbridge.adsession.media.MediaEvents;
import com.iab.omid.library.mmadbridge.internal.C6753f;
import com.iab.omid.library.mmadbridge.internal.C6754g;
import com.iab.omid.library.mmadbridge.utils.C6763a;
import com.iab.omid.library.mmadbridge.utils.C6764b;
import com.iab.omid.library.mmadbridge.utils.C6765c;
import com.iab.omid.library.mmadbridge.utils.C6768f;
import com.iab.omid.library.mmadbridge.weakreference.C6784b;
import com.mbridge.msdk.MBridgeConstans;
import java.util.Date;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class AdSessionStatePublisher {

    /* renamed from: a */
    private C6784b f14350a;

    /* renamed from: b */
    private AdEvents f14351b;

    /* renamed from: c */
    private MediaEvents f14352c;

    /* renamed from: d */
    private EnumC6760a f14353d;

    /* renamed from: e */
    private long f14354e;

    /* renamed from: com.iab.omid.library.mmadbridge.publisher.AdSessionStatePublisher$a */
    enum EnumC6760a {
        AD_STATE_IDLE,
        AD_STATE_VISIBLE,
        AD_STATE_NOTVISIBLE
    }

    public AdSessionStatePublisher() {
        m20133a();
        this.f14350a = new C6784b(null);
    }

    /* renamed from: a */
    public void m20133a() {
        this.f14354e = C6768f.m20191b();
        this.f14353d = EnumC6760a.AD_STATE_IDLE;
    }

    /* renamed from: a */
    public void m20134a(float f2) {
        C6754g.m20101a().m20103a(getWebView(), f2);
    }

    /* renamed from: a */
    void m20135a(WebView webView) {
        this.f14350a = new C6784b(webView);
    }

    /* renamed from: a */
    public void m20136a(AdEvents adEvents) {
        this.f14351b = adEvents;
    }

    /* renamed from: a */
    public void m20137a(AdSessionConfiguration adSessionConfiguration) {
        C6754g.m20101a().m20111a(getWebView(), adSessionConfiguration.toJsonObject());
    }

    /* renamed from: a */
    public void m20138a(ErrorType errorType, String str) {
        C6754g.m20101a().m20104a(getWebView(), errorType, str);
    }

    /* renamed from: a */
    public void mo20139a(C6740a c6740a, AdSessionContext adSessionContext) {
        m20140a(c6740a, adSessionContext, null);
    }

    /* renamed from: a */
    protected void m20140a(C6740a c6740a, AdSessionContext adSessionContext, JSONObject jSONObject) {
        String adSessionId = c6740a.getAdSessionId();
        JSONObject jSONObject2 = new JSONObject();
        C6765c.m20173a(jSONObject2, "environment", MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        C6765c.m20173a(jSONObject2, "adSessionType", adSessionContext.getAdSessionContextType());
        C6765c.m20173a(jSONObject2, "deviceInfo", C6764b.m20164d());
        C6765c.m20173a(jSONObject2, "deviceCategory", C6763a.m20159a().toString());
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("clid");
        jSONArray.put("vlid");
        C6765c.m20173a(jSONObject2, "supports", jSONArray);
        JSONObject jSONObject3 = new JSONObject();
        C6765c.m20173a(jSONObject3, "partnerName", adSessionContext.getPartner().getName());
        C6765c.m20173a(jSONObject3, "partnerVersion", adSessionContext.getPartner().getVersion());
        C6765c.m20173a(jSONObject2, "omidNativeInfo", jSONObject3);
        JSONObject jSONObject4 = new JSONObject();
        C6765c.m20173a(jSONObject4, "libraryVersion", "1.4.2-Mmadbridge");
        C6765c.m20173a(jSONObject4, "appId", C6753f.m20098b().m20099a().getApplicationContext().getPackageName());
        C6765c.m20173a(jSONObject2, MBridgeConstans.DYNAMIC_VIEW_WX_APP, jSONObject4);
        if (adSessionContext.getContentUrl() != null) {
            C6765c.m20173a(jSONObject2, "contentUrl", adSessionContext.getContentUrl());
        }
        if (adSessionContext.getCustomReferenceData() != null) {
            C6765c.m20173a(jSONObject2, "customReferenceData", adSessionContext.getCustomReferenceData());
        }
        JSONObject jSONObject5 = new JSONObject();
        for (VerificationScriptResource verificationScriptResource : adSessionContext.getVerificationScriptResources()) {
            C6765c.m20173a(jSONObject5, verificationScriptResource.getVendorKey(), verificationScriptResource.getVerificationParameters());
        }
        C6754g.m20101a().m20108a(getWebView(), adSessionId, jSONObject2, jSONObject5, jSONObject);
    }

    /* renamed from: a */
    public void m20141a(MediaEvents mediaEvents) {
        this.f14352c = mediaEvents;
    }

    /* renamed from: a */
    public void m20142a(String str) {
        C6754g.m20101a().m20107a(getWebView(), str, (JSONObject) null);
    }

    /* renamed from: a */
    public void m20143a(String str, long j2) {
        if (j2 >= this.f14354e) {
            EnumC6760a enumC6760a = this.f14353d;
            EnumC6760a enumC6760a2 = EnumC6760a.AD_STATE_NOTVISIBLE;
            if (enumC6760a != enumC6760a2) {
                this.f14353d = enumC6760a2;
                C6754g.m20101a().m20105a(getWebView(), str);
            }
        }
    }

    /* renamed from: a */
    public void m20144a(String str, JSONObject jSONObject) {
        C6754g.m20101a().m20107a(getWebView(), str, jSONObject);
    }

    /* renamed from: a */
    public void m20145a(Date date) {
        if (date == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        C6765c.m20173a(jSONObject, "timestamp", Long.valueOf(date.getTime()));
        C6754g.m20101a().m20117c(getWebView(), jSONObject);
    }

    /* renamed from: a */
    public void m20146a(JSONObject jSONObject) {
        C6754g.m20101a().m20115b(getWebView(), jSONObject);
    }

    /* renamed from: a */
    public void m20147a(boolean z) {
        if (m20152e()) {
            C6754g.m20101a().m20114b(getWebView(), z ? "foregrounded" : "backgrounded");
        }
    }

    /* renamed from: b */
    public void mo20148b() {
        this.f14350a.clear();
    }

    /* renamed from: b */
    public void m20149b(String str, long j2) {
        if (j2 >= this.f14354e) {
            this.f14353d = EnumC6760a.AD_STATE_VISIBLE;
            C6754g.m20101a().m20105a(getWebView(), str);
        }
    }

    /* renamed from: c */
    public AdEvents m20150c() {
        return this.f14351b;
    }

    /* renamed from: d */
    public MediaEvents m20151d() {
        return this.f14352c;
    }

    /* renamed from: e */
    public boolean m20152e() {
        return this.f14350a.get() != null;
    }

    /* renamed from: f */
    public void m20153f() {
        C6754g.m20101a().m20102a(getWebView());
    }

    /* renamed from: g */
    public void m20154g() {
        C6754g.m20101a().m20113b(getWebView());
    }

    public WebView getWebView() {
        return this.f14350a.get();
    }

    /* renamed from: h */
    public void m20155h() {
        C6754g.m20101a().m20116c(getWebView());
    }

    /* renamed from: i */
    public void mo20156i() {
    }
}
