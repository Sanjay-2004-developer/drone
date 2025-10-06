package com.mbridge.msdk.newinterstitial.out;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.C7604a;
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
public class MBBidInterstitialVideoHandler implements BaseExtraInterfaceForHandler {

    /* renamed from: a */
    private C8099a f22137a;

    /* renamed from: b */
    private String f22138b;

    public MBBidInterstitialVideoHandler(Context context, String str, String str2) {
        if (C7535b.m25216d().m25238g() == null && context != null) {
            C7535b.m25216d().m25229b(context);
        }
        String m26295g = C7717af.m26295g(str2);
        if (!TextUtils.isEmpty(m26295g)) {
            C7717af.m26261a(str2, m26295g);
        }
        m27248a(str, str2);
    }

    public MBBidInterstitialVideoHandler(String str, String str2) {
        m27248a(str, str2);
    }

    /* renamed from: a */
    private void m27248a(String str, String str2) {
        try {
            this.f22138b = str2;
            if (this.f22137a == null) {
                C8099a c8099a = new C8099a();
                this.f22137a = c8099a;
                c8099a.m27457a(true);
                this.f22137a.m27462b(true);
            }
            this.f22137a.m27461b(str, str2);
        } catch (Throwable th) {
            C7712aa.m26196b("MBBidInterstitialVideoHandler", th.getMessage(), th);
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
            C7702r.m26158a(str, "2000123", "", str2, "hb_Interstitial_load", 287);
        } catch (Exception unused) {
        }
        C8099a c8099a = this.f22137a;
        if (c8099a != null) {
            c8099a.m27458a(true, str, (Map<String, String>) hashMap);
        }
    }

    public void loadFormSelfFilling() {
        HashMap hashMap = new HashMap();
        try {
            String md5 = SameMD5.getMD5(C7717af.m26279c());
            hashMap.put(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID, md5);
            C7702r.m26157a("2000123", "", md5, "self_load", 287);
        } catch (Exception unused) {
        }
        C8099a c8099a = this.f22137a;
        if (c8099a != null) {
            c8099a.m27459a(false, (Map<String, String>) hashMap);
        }
    }

    public boolean isBidReady() {
        C8099a c8099a = this.f22137a;
        if (c8099a != null) {
            return c8099a.m27465d(true);
        }
        return false;
    }

    public String getRequestId() {
        C8099a c8099a = this.f22137a;
        return c8099a != null ? c8099a.m27451a() : "";
    }

    public String getCreativeIdWithUnitId() {
        C8099a c8099a = this.f22137a;
        return c8099a != null ? c8099a.m27460b() : "";
    }

    public void showFromBid() {
        C8099a c8099a = this.f22137a;
        if (c8099a != null) {
            c8099a.m27455a((String) null, (String) null, (String) null);
        }
    }

    public void setRewardVideoListener(NewInterstitialListener newInterstitialListener) {
        C8099a c8099a = this.f22137a;
        if (c8099a != null) {
            c8099a.m27454a(new C7930a(newInterstitialListener));
        }
    }

    public void setInterstitialVideoListener(NewInterstitialListener newInterstitialListener) {
        C8099a c8099a = this.f22137a;
        if (c8099a != null) {
            c8099a.m27454a(new C7930a(newInterstitialListener));
        }
    }

    public void clearVideoCache() {
        try {
            if (this.f22137a != null) {
                C7750y.m26477a();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void playVideoMute(int i2) {
        C8099a c8099a = this.f22137a;
        if (c8099a != null) {
            c8099a.m27452a(i2);
        }
    }

    public void setIVRewardEnable(int i2, int i3) {
        C8099a c8099a = this.f22137a;
        if (c8099a != null) {
            c8099a.m27453a(i2, C7604a.f20494r, i3);
        }
    }

    public void setIVRewardEnable(int i2, double d2) {
        C8099a c8099a = this.f22137a;
        if (c8099a != null) {
            c8099a.m27453a(i2, C7604a.f20493q, (int) (d2 * 100.0d));
        }
    }

    public void setAlertDialogText(String str, String str2, String str3, String str4) {
        C8099a c8099a = this.f22137a;
        if (c8099a != null) {
            c8099a.m27456a(str, str2, str3, str4);
        }
    }

    @Override // com.mbridge.msdk.out.BaseExtraInterfaceForHandler
    public void setExtraInfo(JSONObject jSONObject) {
        C7535b.m25216d().m25224a(this.f22138b, jSONObject);
    }
}
