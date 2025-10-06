package com.mbridge.msdk.out;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.p341c.C7617b;
import com.mbridge.msdk.foundation.same.report.C7697m;
import com.mbridge.msdk.foundation.same.report.C7702r;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7750y;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.reward.p384b.C8099a;
import com.mbridge.msdk.video.p396bt.module.p399b.C8258a;
import com.mbridge.msdk.video.p396bt.module.p399b.InterfaceC8264g;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class MBRewardVideoHandler implements BaseExtraInterfaceForHandler {
    private static final String AD_TYPE = "rv";
    private static final String TAG = "MBRewardVideoHandler";
    private C8099a controller;
    private String unitId;

    public MBRewardVideoHandler(Context context, String str, String str2) {
        if (C7535b.m25216d().m25238g() == null && context != null) {
            C7535b.m25216d().m25229b(context);
        }
        String m26295g = C7717af.m26295g(str2);
        if (!TextUtils.isEmpty(m26295g)) {
            C7717af.m26261a(str2, m26295g);
        }
        initMBRewardVideoHandler(str, str2);
    }

    public MBRewardVideoHandler(String str, String str2) {
        String m26295g = C7717af.m26295g(str2);
        if (!TextUtils.isEmpty(m26295g)) {
            C7717af.m26261a(str2, m26295g);
        }
        initMBRewardVideoHandler(str, str2);
    }

    private void initMBRewardVideoHandler(String str, String str2) {
        this.unitId = str2;
        try {
            if (this.controller == null) {
                C8099a c8099a = new C8099a();
                this.controller = c8099a;
                c8099a.m27457a(false);
            }
            this.controller.m27461b(str, str2);
        } catch (Throwable th) {
            C7712aa.m26196b(TAG, th.getMessage(), th);
        }
    }

    public void load() {
        HashMap hashMap = new HashMap();
        try {
            String md5 = SameMD5.getMD5(C7717af.m26279c());
            C7702r.m26157a("2000123", this.unitId, md5, "reward_load", 94);
            hashMap.put(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID, md5);
        } catch (Exception unused) {
        }
        C7702r.m26155a().m26163a(this.unitId, "rv", false);
        C8099a c8099a = this.controller;
        if (c8099a != null) {
            c8099a.m27459a(true, (Map<String, String>) hashMap);
        }
    }

    public void loadFormSelfFilling() {
        HashMap hashMap = new HashMap();
        try {
            String md5 = SameMD5.getMD5(C7717af.m26279c());
            hashMap.put(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID, md5);
            C7702r.m26157a("2000123", this.unitId, md5, "self_load", 94);
        } catch (Exception unused) {
        }
        C7702r.m26155a().m26163a(this.unitId, "rv", false);
        C8099a c8099a = this.controller;
        if (c8099a != null) {
            c8099a.m27459a(false, (Map<String, String>) hashMap);
        }
    }

    public boolean isReady() {
        C8099a c8099a = this.controller;
        if (c8099a == null) {
            return false;
        }
        boolean m27465d = c8099a.m27465d(false);
        if (m27465d) {
            C7702r.m26155a().m26167d(this.unitId, "rv", false);
        } else {
            C7702r.m26155a().m26168e(this.unitId, "rv", false);
        }
        C7702r.m26155a().m26168e(this.unitId, "rv", false);
        return m27465d;
    }

    public String getRequestId() {
        C8099a c8099a = this.controller;
        return c8099a != null ? c8099a.m27451a() : "";
    }

    public String getCreativeIdWithUnitId() {
        C8099a c8099a = this.controller;
        return c8099a != null ? c8099a.m27460b() : "";
    }

    public void show() {
        try {
            HashMap hashMap = new HashMap();
            hashMap.put(CampaignEx.JSON_KEY_HB, "0");
            C7697m.m26065a().m26095b("2000128", "reward_show", this.unitId, "94", hashMap);
        } catch (Exception unused) {
        }
        C7702r.m26155a().m26169f(this.unitId, "rv", false);
        C8099a c8099a = this.controller;
        if (c8099a != null) {
            c8099a.m27455a((String) null, (String) null, (String) null);
        }
    }

    public void show(String str) {
        try {
            HashMap hashMap = new HashMap();
            hashMap.put(CampaignEx.JSON_KEY_HB, "0");
            C7697m.m26065a().m26095b("2000128", "reward_show", this.unitId, "94", hashMap);
        } catch (Exception unused) {
        }
        C7702r.m26155a().m26169f(this.unitId, "rv", false);
        C8099a c8099a = this.controller;
        if (c8099a != null) {
            c8099a.m27455a((String) null, str, (String) null);
        }
    }

    public void show(String str, String str2) {
        try {
            HashMap hashMap = new HashMap();
            hashMap.put(CampaignEx.JSON_KEY_HB, "0");
            C7697m.m26065a().m26095b("2000128", "reward_show", this.unitId, "94", hashMap);
        } catch (Exception unused) {
        }
        C7702r.m26155a().m26169f(this.unitId, "rv", false);
        C8099a c8099a = this.controller;
        if (c8099a != null) {
            c8099a.m27455a((String) null, str, str2);
        }
    }

    public void setRewardVideoListener(InterfaceC8264g interfaceC8264g) {
        C8099a c8099a = this.controller;
        if (c8099a != null) {
            c8099a.m27454a(new C8258a(interfaceC8264g));
        }
    }

    public void clearVideoCache() {
        try {
            if (this.controller != null) {
                C7750y.m26477a();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void playVideoMute(int i2) {
        C8099a c8099a = this.controller;
        if (c8099a != null) {
            c8099a.m27452a(i2);
        }
    }

    public void setAlertDialogText(String str, String str2, String str3, String str4) {
        C8099a c8099a = this.controller;
        if (c8099a != null) {
            c8099a.m27456a(str, str2, str3, str4);
        }
    }

    public void setRewardPlus(boolean z) {
        C8099a c8099a = this.controller;
        if (c8099a != null) {
            c8099a.m27464c(z);
        }
    }

    public void clearBitmapCache() {
        try {
            C7617b.m25692a(C7535b.m25216d().m25238g()).m25703a();
        } catch (Throwable th) {
            C7712aa.m26198d(TAG, th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.out.BaseExtraInterfaceForHandler
    public void setExtraInfo(JSONObject jSONObject) {
        C7535b.m25216d().m25224a(this.unitId, jSONObject);
    }
}
