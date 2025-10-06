package com.mbridge.msdk.p304a;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebView;
import com.iab.omid.library.mmadbridge.Omid;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.iab.omid.library.mmadbridge.adsession.AdSessionConfiguration;
import com.iab.omid.library.mmadbridge.adsession.AdSessionContext;
import com.iab.omid.library.mmadbridge.adsession.CreativeType;
import com.iab.omid.library.mmadbridge.adsession.ImpressionType;
import com.iab.omid.library.mmadbridge.adsession.Owner;
import com.iab.omid.library.mmadbridge.adsession.Partner;
import com.iab.omid.library.mmadbridge.adsession.VerificationScriptResource;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.DomainNameUtils;
import com.mbridge.msdk.foundation.same.net.p347c.AbstractC7639a;
import com.mbridge.msdk.foundation.same.p340b.C7614e;
import com.mbridge.msdk.foundation.same.p340b.EnumC7612c;
import com.mbridge.msdk.foundation.same.report.C7700p;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7750y;
import com.mbridge.msdk.out.MBConfiguration;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: OmsdkUtils.java */
/* renamed from: com.mbridge.msdk.a.b */
/* loaded from: classes3.dex */
public final class C7312b {

    /* renamed from: a */
    public static final String f18653a = DomainNameUtils.VERIFICATION_URL;

    /* renamed from: a */
    public static void m23965a(final Context context) {
        if (TextUtils.isEmpty(MBridgeConstans.OMID_JS_SERVICE_URL)) {
            MBridgeConstans.OMID_JS_SERVICE_CONTENT = "";
            new C7700p(context).m26120a("", "", "", "", "fetch OM failed, OMID_JS_SERVICE_URL null");
        } else {
            if (context == null) {
                return;
            }
            try {
                new C7311a(context.getApplicationContext()).get(0, MBridgeConstans.OMID_JS_SERVICE_URL, null, new AbstractC7639a() { // from class: com.mbridge.msdk.a.b.1
                    @Override // com.mbridge.msdk.foundation.same.net.p347c.AbstractC7639a
                    /* renamed from: a */
                    public final void mo23972a(String str) {
                        MBridgeConstans.OMID_JS_SERVICE_CONTENT = str;
                        C7712aa.m26192a("OMSDK", "fetch OMJSContent success, content = " + str);
                        C7312b.m23966a(str);
                    }

                    @Override // com.mbridge.msdk.foundation.same.net.p347c.AbstractC7639a
                    /* renamed from: b */
                    public final void mo23973b(String str) {
                        C7712aa.m26192a("OMSDK", "fetch OMJSContent failed, errorCode = " + str);
                        new C7700p(context).m26120a("", "", "", "", "fetch OM failed, request failed");
                    }
                });
            } catch (Exception e2) {
                C7712aa.m26198d("OMSDK", e2.getMessage());
            }
        }
    }

    /* renamed from: b */
    public static void m23968b(final Context context) {
        if (TextUtils.isEmpty(MBridgeConstans.OMID_JS_H5_URL)) {
            MBridgeConstans.OMID_JS_H5_CONTENT = "";
            new C7700p(context).m26120a("", "", "", "", "fetch OM failed, OMID_JS_H5_URL null");
        } else {
            if (context == null) {
                return;
            }
            try {
                new C7311a(context.getApplicationContext()).get(0, MBridgeConstans.OMID_JS_H5_URL, null, new AbstractC7639a() { // from class: com.mbridge.msdk.a.b.2
                    @Override // com.mbridge.msdk.foundation.same.net.p347c.AbstractC7639a
                    /* renamed from: a */
                    public final void mo23972a(String str) {
                        MBridgeConstans.OMID_JS_H5_CONTENT = str;
                        C7712aa.m26192a("OMSDK", "fetch OMJSH5Content success, content = " + str);
                        C7312b.m23969b(str);
                    }

                    @Override // com.mbridge.msdk.foundation.same.net.p347c.AbstractC7639a
                    /* renamed from: b */
                    public final void mo23973b(String str) {
                        C7712aa.m26192a("OMSDK", "fetch OMJSH5Content failed, errorCode = " + str);
                        new C7700p(context).m26120a("", "", "", "", "fetch OM H5 failed, request failed");
                    }
                });
            } catch (Exception e2) {
                C7712aa.m26198d("OMSDK", e2.getMessage());
            }
        }
    }

    /* renamed from: c */
    private static void m23971c(Context context) {
        if (Omid.isActive()) {
            return;
        }
        Omid.activate(context);
    }

    /* renamed from: a */
    private static List<VerificationScriptResource> m23964a(String str, Context context, String str2, String str3, String str4, String str5) {
        VerificationScriptResource createVerificationScriptResourceWithParameters;
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (str != null) {
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONObject optJSONObject = jSONArray.optJSONObject(i2);
                    String optString = optJSONObject.optString("vkey", "");
                    URL url = new URL(optJSONObject.optString("et_url", ""));
                    String optString2 = optJSONObject.optString("verification_p", "");
                    if (TextUtils.isEmpty(optString2)) {
                        if (TextUtils.isEmpty(optString)) {
                            createVerificationScriptResourceWithParameters = VerificationScriptResource.createVerificationScriptResourceWithoutParameters(url);
                        } else {
                            createVerificationScriptResourceWithParameters = VerificationScriptResource.createVerificationScriptResourceWithoutParameters(url);
                        }
                    } else {
                        createVerificationScriptResourceWithParameters = VerificationScriptResource.createVerificationScriptResourceWithParameters(optString, url, optString2);
                    }
                    arrayList.add(createVerificationScriptResourceWithParameters);
                }
            }
        } catch (IllegalArgumentException e2) {
            C7712aa.m26198d("OMSDK", e2.getMessage());
            new C7700p(context).m26120a(str2, str5, str3, str4, "failed, exception " + e2.getMessage());
        } catch (MalformedURLException e3) {
            C7712aa.m26198d("OMSDK", e3.getMessage());
            new C7700p(context).m26120a(str2, str5, str3, str4, "failed, exception " + e3.getMessage());
        } catch (JSONException e4) {
            C7712aa.m26198d("OMSDK", e4.getMessage());
            new C7700p(context).m26120a(str2, str5, str3, str4, "failed, exception " + e4.getMessage());
        }
        return arrayList;
    }

    /* renamed from: a */
    public static AdSession m23961a(Context context, WebView webView, String str, CampaignEx campaignEx) {
        if (TextUtils.isEmpty(MBridgeConstans.OMID_JS_SERVICE_CONTENT)) {
            MBridgeConstans.OMID_JS_SERVICE_CONTENT = m23963a();
        }
        if (TextUtils.isEmpty(MBridgeConstans.OMID_JS_H5_CONTENT)) {
            MBridgeConstans.OMID_JS_H5_CONTENT = m23967b();
        }
        if (TextUtils.isEmpty(MBridgeConstans.OMID_JS_SERVICE_CONTENT) || TextUtils.isEmpty(campaignEx.getOmid())) {
            C7712aa.m26192a("OMSDK", "createNativeAdSession: TextUtils.isEmpty(omid) = " + TextUtils.isEmpty(campaignEx.getOmid()) + " TextUtils.isEmpty(MIntegralConstans.OMID_JS_SERVICE_CONTENT) = " + TextUtils.isEmpty(MBridgeConstans.OMID_JS_SERVICE_CONTENT));
            new C7700p(context).m26120a(campaignEx.getRequestId(), campaignEx.getRequestIdNotice(), campaignEx.getId(), campaignEx.getCampaignUnitId(), "failed, OMID_JS_SERVICE_CONTENT null or omid null");
            return null;
        }
        CreativeType creativeType = CreativeType.DEFINED_BY_JAVASCRIPT;
        m23971c(context);
        AdSession createAdSession = AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(creativeType, ImpressionType.BEGIN_TO_RENDER, Owner.JAVASCRIPT, (creativeType == CreativeType.HTML_DISPLAY || creativeType == CreativeType.DEFINED_BY_JAVASCRIPT) ? Owner.NONE : Owner.NATIVE, false), AdSessionContext.createHtmlAdSessionContext(Partner.createPartner("Mintegral", MBConfiguration.SDK_VERSION), webView, null, null));
        createAdSession.registerAdView(webView);
        return createAdSession;
    }

    /* renamed from: a */
    public static AdSession m23962a(Context context, boolean z, String str, String str2, String str3, String str4, String str5, String str6) {
        if (TextUtils.isEmpty(MBridgeConstans.OMID_JS_SERVICE_CONTENT)) {
            MBridgeConstans.OMID_JS_SERVICE_CONTENT = m23963a();
        }
        AdSession adSession = null;
        if (TextUtils.isEmpty(MBridgeConstans.OMID_JS_SERVICE_CONTENT) || TextUtils.isEmpty(str)) {
            C7712aa.m26192a("OMSDK", "createNativeAdSession: TextUtils.isEmpty(omid) = " + TextUtils.isEmpty(str) + " TextUtils.isEmpty(MIntegralConstans.OMID_JS_SERVICE_CONTENT) = " + TextUtils.isEmpty(MBridgeConstans.OMID_JS_SERVICE_CONTENT));
            new C7700p(context).m26120a(str2, str6, str3, str4, "failed, OMID_JS_SERVICE_CONTENT null or omid null");
            return null;
        }
        try {
            m23971c(context);
        } catch (IllegalArgumentException e2) {
            e = e2;
        } catch (Exception e3) {
            e = e3;
        }
        try {
            adSession = AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(CreativeType.NATIVE_DISPLAY, ImpressionType.LOADED, Owner.NATIVE, z ? Owner.NONE : Owner.NATIVE, false), AdSessionContext.createNativeAdSessionContext(Partner.createPartner("Mintegral", MBConfiguration.SDK_VERSION), MBridgeConstans.OMID_JS_SERVICE_CONTENT, m23964a(str, context, str2, str3, str4, str6), str5, str2));
            C7712aa.m26192a("OMSDK", "adSession create success");
            return adSession;
        } catch (IllegalArgumentException e4) {
            e = e4;
            C7712aa.m26198d("OMSDK", e.getMessage());
            new C7700p(context).m26120a(str2, str6, str3, str4, "failed, exception " + e.getMessage());
            return adSession;
        } catch (Exception e5) {
            e = e5;
            C7712aa.m26198d("OMSDK", e.getMessage());
            new C7700p(context).m26120a(str2, str6, str3, str4, "failed, exception " + e.getMessage());
            return adSession;
        }
    }

    /* renamed from: a */
    public static void m23966a(final String str) {
        new Thread(new Runnable() { // from class: com.mbridge.msdk.a.b.3
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    File file = new File(C7614e.m25687b(EnumC7612c.MBRIDGE_OTHER), "/omsdk/om_js_content.txt");
                    if (file.exists()) {
                        file.delete();
                    }
                    C7750y.m26481a(str.getBytes(), file);
                } catch (Exception e2) {
                    C7712aa.m26192a("OMSDK", e2.getMessage());
                }
            }
        }).start();
    }

    /* renamed from: a */
    private static String m23963a() {
        try {
            return C7750y.m26475a(new File(C7614e.m25687b(EnumC7612c.MBRIDGE_OTHER), "/omsdk/om_js_content.txt"));
        } catch (Exception e2) {
            C7712aa.m26192a("OMSDK", e2.getMessage());
            return "";
        }
    }

    /* renamed from: b */
    public static void m23969b(final String str) {
        new Thread(new Runnable() { // from class: com.mbridge.msdk.a.b.4
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    File file = new File(C7614e.m25687b(EnumC7612c.MBRIDGE_OTHER), "/omsdk/om_js_h5_content.txt");
                    if (file.exists()) {
                        file.delete();
                    }
                    C7750y.m26481a(str.getBytes(), file);
                } catch (Exception e2) {
                    C7712aa.m26192a("OMSDK", e2.getMessage());
                }
            }
        }).start();
    }

    /* renamed from: b */
    private static String m23967b() {
        try {
            File file = new File(C7614e.m25687b(EnumC7612c.MBRIDGE_OTHER), "/omsdk/om_js_h5_content.txt");
            return file.exists() ? C7750y.m26475a(file) : "";
        } catch (Exception e2) {
            C7712aa.m26192a("OMSDK", e2.getMessage());
            return "";
        }
    }

    /* renamed from: c */
    public static String m23970c(String str) {
        if (TextUtils.isEmpty(MBridgeConstans.OMID_JS_H5_CONTENT)) {
            MBridgeConstans.OMID_JS_H5_CONTENT = m23967b();
        }
        return TextUtils.isEmpty(str) ? str : str.replace("/*OMSDK_INSERT_HERE*/", MBridgeConstans.OMID_JS_H5_CONTENT).replace("[INSERT RESOURCE URL]", f18653a);
    }
}
