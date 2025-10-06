package com.mbridge.msdk.mbsignalcommon.communication;

import android.text.TextUtils;
import android.util.Base64;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.C7594g;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p337db.C7546h;
import com.mbridge.msdk.foundation.p337db.C7549k;
import com.mbridge.msdk.foundation.same.C7604a;
import com.mbridge.msdk.foundation.same.p339a.C7608d;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.mbsignalcommon.windvane.C7883g;
import org.json.JSONObject;

/* compiled from: CommonSignalCommunicatioImpUtils.java */
/* renamed from: com.mbridge.msdk.mbsignalcommon.communication.b */
/* loaded from: classes3.dex */
public class C7868b {

    /* renamed from: a */
    public static final String f21880a = "b";

    /* renamed from: b */
    public static int f21881b = 0;

    /* renamed from: c */
    public static int f21882c = 1;

    /* renamed from: a */
    public static void m27037a(Object obj, JSONObject jSONObject) {
        try {
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            if (optJSONObject == null) {
                m27036a(obj, "data is empty");
                return;
            }
            final CampaignEx parseCampaignWithBackData = CampaignEx.parseCampaignWithBackData(optJSONObject);
            if (parseCampaignWithBackData == null) {
                m27036a(obj, "data camapign is empty");
                return;
            }
            new Thread(new Runnable() { // from class: com.mbridge.msdk.mbsignalcommon.communication.b.1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        C7549k m25353a = C7549k.m25353a(C7546h.m25341a(C7535b.m25216d().m25238g()));
                        if (m25353a != null) {
                            if (!m25353a.m25356a(CampaignEx.this.getId())) {
                                C7594g c7594g = new C7594g();
                                c7594g.m25485a(CampaignEx.this.getId());
                                c7594g.m25483a(CampaignEx.this.getFca());
                                c7594g.m25487b(CampaignEx.this.getFcb());
                                c7594g.m25491d(0);
                                c7594g.m25489c(1);
                                c7594g.m25484a(System.currentTimeMillis());
                                m25353a.m25355a(c7594g);
                            } else {
                                m25353a.m25359b(CampaignEx.this.getId());
                            }
                        }
                        C7868b.m27038a(CampaignEx.this.getCampaignUnitId(), CampaignEx.this);
                    } catch (Throwable th) {
                        C7712aa.m26196b(C7868b.f21880a, th.getMessage(), th);
                    }
                }
            }).start();
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", f21881b);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("id", "");
                jSONObject2.put("data", jSONObject3);
                C7883g.m27078a().m27081a(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
            } catch (Exception e2) {
                m27036a(obj, e2.getMessage());
                C7712aa.m26192a(f21880a, e2.getMessage());
            }
        } catch (Throwable th) {
            m27036a(obj, th.getMessage());
        }
    }

    /* renamed from: a */
    public static String m27034a(float f2, float f3) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(C7604a.f20482f, C7717af.m26244a(C7535b.m25216d().m25238g(), f2));
            jSONObject2.put(C7604a.f20483g, C7717af.m26244a(C7535b.m25216d().m25238g(), f3));
            jSONObject2.put(C7604a.f20485i, 0);
            jSONObject2.put(C7604a.f20486j, C7535b.m25216d().m25238g().getResources().getConfiguration().orientation);
            jSONObject2.put(C7604a.f20487k, C7717af.m26287e(C7535b.m25216d().m25238g()));
            jSONObject.put(C7604a.f20484h, jSONObject2);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: a */
    public static String m27035a(int i2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i2);
            String jSONObject2 = jSONObject.toString();
            return !TextUtils.isEmpty(jSONObject2) ? Base64.encodeToString(jSONObject2.getBytes(), 2) : "";
        } catch (Throwable unused) {
            C7712aa.m26198d(f21880a, "code to string is error");
            return "";
        }
    }

    /* renamed from: a */
    public static void m27036a(Object obj, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", f21882c);
            jSONObject.put("message", str);
            jSONObject.put("data", new JSONObject());
            C7883g.m27078a().m27081a(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e2) {
            C7712aa.m26192a(f21880a, e2.getMessage());
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m27038a(String str, CampaignEx campaignEx) {
        if (C7608d.f20515g == null || TextUtils.isEmpty(campaignEx.getId())) {
            return;
        }
        C7608d.m25660a(str, campaignEx, "banner");
    }
}
