package com.mbridge.msdk.newinterstitial.out;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.C7604a;
import com.mbridge.msdk.foundation.same.report.C7697m;
import com.mbridge.msdk.foundation.same.report.C7702r;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7750y;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.newinterstitial.p381a.C7930a;
import com.mbridge.msdk.out.BaseExtraInterfaceForHandler;
import com.mbridge.msdk.reward.p384b.C8099a;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class MBBidNewInterstitialHandler implements BaseExtraInterfaceForHandler {

    /* renamed from: a */
    private C8099a f22139a;

    /* renamed from: b */
    private String f22140b;

    public MBBidNewInterstitialHandler(Context context, String str, String str2) {
        if (C7535b.m25216d().m25238g() == null && context != null) {
            C7535b.m25216d().m25229b(context);
        }
        String m26295g = C7717af.m26295g(str2);
        if (!TextUtils.isEmpty(m26295g)) {
            C7717af.m26261a(str2, m26295g);
        }
        m27249a(str, str2);
    }

    public MBBidNewInterstitialHandler(String str, String str2) {
        m27249a(str, str2);
    }

    /* renamed from: a */
    private void m27249a(String str, String str2) {
        this.f22140b = str2;
        try {
            if (this.f22139a == null) {
                C8099a c8099a = new C8099a();
                this.f22139a = c8099a;
                c8099a.m27457a(true);
                this.f22139a.m27462b(true);
            }
            this.f22139a.m27461b(str, str2);
        } catch (Throwable th) {
            C7712aa.m26196b("MBBidNewInterstitialHandler", th.getMessage(), th);
        }
    }

    public void loadFromBid(String str) {
        String md5;
        HashMap hashMap = new HashMap();
        try {
            if (!TextUtils.isEmpty(str)) {
                String[] split = str.split("_");
                md5 = (split == null || split.length < 3) ? str : split[2];
            } else {
                md5 = SameMD5.getMD5(C7717af.m26279c());
            }
            String str2 = md5;
            hashMap.put(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID, str2);
            C7702r.m26158a(str, "2000123", this.f22140b, str2, "hb_new_Interstitial_load", 287);
        } catch (Exception unused) {
        }
        C7702r.m26155a().m26163a(this.f22140b, "niv", true);
        C8099a c8099a = this.f22139a;
        if (c8099a != null) {
            c8099a.m27458a(true, str, (Map<String, String>) hashMap);
        }
    }

    public void loadFormSelfFilling() {
        HashMap hashMap = new HashMap();
        try {
            String md5 = SameMD5.getMD5(C7717af.m26279c());
            hashMap.put(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID, md5);
            C7702r.m26157a("2000123", this.f22140b, md5, "self_load", 287);
        } catch (Exception unused) {
        }
        C7702r.m26155a().m26163a(this.f22140b, "niv", true);
        C8099a c8099a = this.f22139a;
        if (c8099a != null) {
            c8099a.m27459a(false, (Map<String, String>) hashMap);
        }
    }

    public boolean isBidReady() {
        C8099a c8099a = this.f22139a;
        if (c8099a != null) {
            boolean m27465d = c8099a.m27465d(true);
            if (m27465d) {
                C7702r.m26155a().m26167d(this.f22140b, "niv", true);
            } else {
                C7702r.m26155a().m26168e(this.f22140b, "niv", true);
            }
            return m27465d;
        }
        C7702r.m26155a().m26168e(this.f22140b, "niv", true);
        return false;
    }

    public String getRequestId() {
        C8099a c8099a = this.f22139a;
        return c8099a != null ? c8099a.m27451a() : "";
    }

    public String getCreativeIdWithUnitId() {
        C8099a c8099a = this.f22139a;
        return c8099a != null ? c8099a.m27460b() : "";
    }

    public void showFromBid() {
        try {
            HashMap hashMap = new HashMap();
            hashMap.put(CampaignEx.JSON_KEY_HB, "1");
            C7697m.m26065a().m26095b("2000128", "hb_new_interstitial_show", this.f22140b, "287", hashMap);
        } catch (Exception unused) {
        }
        C7702r.m26155a().m26169f(this.f22140b, "niv", true);
        C8099a c8099a = this.f22139a;
        if (c8099a != null) {
            c8099a.m27455a((String) null, (String) null, (String) null);
        }
    }

    public void setRewardVideoListener(NewInterstitialListener newInterstitialListener) {
        C8099a c8099a = this.f22139a;
        if (c8099a != null) {
            c8099a.m27454a(new C7930a(newInterstitialListener, this.f22140b, true));
        }
    }

    public void setInterstitialVideoListener(NewInterstitialListener newInterstitialListener) {
        C8099a c8099a = this.f22139a;
        if (c8099a != null) {
            c8099a.m27454a(new C7930a(newInterstitialListener, this.f22140b, true));
        }
    }

    public void clearVideoCache() {
        try {
            if (this.f22139a != null) {
                C7750y.m26477a();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void playVideoMute(int i2) {
        C8099a c8099a = this.f22139a;
        if (c8099a != null) {
            c8099a.m27452a(i2);
        }
    }

    public void setIVRewardEnable(int i2, int i3) {
        C8099a c8099a = this.f22139a;
        if (c8099a != null) {
            c8099a.m27453a(i2, C7604a.f20494r, i3);
        }
    }

    public void setIVRewardEnable(int i2, double d2) {
        C8099a c8099a = this.f22139a;
        if (c8099a != null) {
            c8099a.m27453a(i2, C7604a.f20493q, (int) (d2 * 100.0d));
        }
    }

    public void setAlertDialogText(String str, String str2, String str3, String str4) {
        C8099a c8099a = this.f22139a;
        if (c8099a != null) {
            c8099a.m27456a(str, str2, str3, str4);
        }
    }

    @Override // com.mbridge.msdk.out.BaseExtraInterfaceForHandler
    public void setExtraInfo(JSONObject jSONObject) {
        C7535b.m25216d().m25224a(this.f22140b, jSONObject);
    }
}
