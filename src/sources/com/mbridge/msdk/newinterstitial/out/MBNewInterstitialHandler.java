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
import com.mbridge.msdk.p312c.C7354f;
import com.mbridge.msdk.reward.p384b.C8099a;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class MBNewInterstitialHandler implements BaseExtraInterfaceForHandler {

    /* renamed from: a */
    private C8099a f22141a;

    /* renamed from: b */
    private String f22142b;

    public MBNewInterstitialHandler(Context context, String str, String str2) {
        if (C7535b.m25216d().m25238g() == null && context != null) {
            C7535b.m25216d().m25229b(context);
        }
        String m26295g = C7717af.m26295g(str2);
        if (!TextUtils.isEmpty(m26295g)) {
            C7717af.m26261a(str2, m26295g);
        }
        m27250a(str, str2);
    }

    public MBNewInterstitialHandler(String str, String str2) {
        m27250a(str, str2);
    }

    /* renamed from: a */
    private void m27250a(String str, String str2) {
        this.f22142b = str2;
        try {
            if (this.f22141a == null) {
                C8099a c8099a = new C8099a();
                this.f22141a = c8099a;
                c8099a.m27457a(true);
            }
            this.f22141a.m27461b(str, str2);
            C7354f.m24384a().m24400e(str2);
        } catch (Throwable th) {
            C7712aa.m26196b("MBRewardVideoHandler", th.getMessage(), th);
        }
    }

    public void load() {
        HashMap hashMap = new HashMap();
        try {
            String md5 = SameMD5.getMD5(C7717af.m26279c());
            hashMap.put(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID, md5);
            C7702r.m26157a("2000123", this.f22142b, md5, "new_Interstitial_load", 287);
        } catch (Exception unused) {
        }
        C7702r.m26155a().m26163a(this.f22142b, "niv", false);
        C8099a c8099a = this.f22141a;
        if (c8099a != null) {
            c8099a.m27459a(true, (Map<String, String>) hashMap);
        }
    }

    public void loadFormSelfFilling() {
        HashMap hashMap = new HashMap();
        try {
            String md5 = SameMD5.getMD5(C7717af.m26279c());
            hashMap.put(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID, md5);
            C7702r.m26157a("2000123", this.f22142b, md5, "self_load", 287);
        } catch (Exception unused) {
        }
        C7702r.m26155a().m26163a(this.f22142b, "niv", false);
        C8099a c8099a = this.f22141a;
        if (c8099a != null) {
            c8099a.m27459a(false, (Map<String, String>) hashMap);
        }
    }

    public boolean isReady() {
        C8099a c8099a = this.f22141a;
        if (c8099a != null) {
            boolean m27465d = c8099a.m27465d(true);
            if (m27465d) {
                C7702r.m26155a().m26167d(this.f22142b, "niv", false);
            } else {
                C7702r.m26155a().m26168e(this.f22142b, "niv", false);
            }
            return m27465d;
        }
        C7702r.m26155a().m26168e(this.f22142b, "niv", false);
        return false;
    }

    public String getRequestId() {
        C8099a c8099a = this.f22141a;
        return c8099a != null ? c8099a.m27451a() : "";
    }

    public String getCreativeIdWithUnitId() {
        C8099a c8099a = this.f22141a;
        return c8099a != null ? c8099a.m27460b() : "";
    }

    public void show() {
        try {
            HashMap hashMap = new HashMap();
            hashMap.put(CampaignEx.JSON_KEY_HB, "0");
            C7697m.m26065a().m26095b("2000128", "new_interstitial_show", this.f22142b, "287", hashMap);
        } catch (Exception unused) {
        }
        C7702r.m26155a().m26169f(this.f22142b, "niv", false);
        C8099a c8099a = this.f22141a;
        if (c8099a != null) {
            c8099a.m27455a((String) null, (String) null, (String) null);
        }
    }

    public void setRewardVideoListener(NewInterstitialListener newInterstitialListener) {
        C8099a c8099a = this.f22141a;
        if (c8099a != null) {
            c8099a.m27454a(new C7930a(newInterstitialListener, this.f22142b, false));
        }
    }

    public void setInterstitialVideoListener(NewInterstitialListener newInterstitialListener) {
        C8099a c8099a = this.f22141a;
        if (c8099a != null) {
            c8099a.m27454a(new C7930a(newInterstitialListener, this.f22142b, false));
        }
    }

    public void clearVideoCache() {
        try {
            if (this.f22141a != null) {
                C7750y.m26477a();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void playVideoMute(int i2) {
        C8099a c8099a = this.f22141a;
        if (c8099a != null) {
            c8099a.m27452a(i2);
        }
    }

    public void setIVRewardEnable(int i2, int i3) {
        C8099a c8099a = this.f22141a;
        if (c8099a != null) {
            c8099a.m27453a(i2, C7604a.f20494r, i3);
        }
    }

    public void setIVRewardEnable(int i2, double d2) {
        C8099a c8099a = this.f22141a;
        if (c8099a != null) {
            c8099a.m27453a(i2, C7604a.f20493q, (int) (d2 * 100.0d));
        }
    }

    public void setAlertDialogText(String str, String str2, String str3, String str4) {
        C8099a c8099a = this.f22141a;
        if (c8099a != null) {
            c8099a.m27456a(str, str2, str3, str4);
        }
    }

    @Override // com.mbridge.msdk.out.BaseExtraInterfaceForHandler
    public void setExtraInfo(JSONObject jSONObject) {
        C7535b.m25216d().m25224a(this.f22142b, jSONObject);
    }
}
