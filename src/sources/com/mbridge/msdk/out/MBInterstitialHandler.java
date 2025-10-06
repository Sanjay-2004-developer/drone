package com.mbridge.msdk.out;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.interstitial.p359c.C7765a;
import java.util.Map;

/* loaded from: classes3.dex */
public class MBInterstitialHandler {
    private C7765a mController;
    private String unitId;

    public MBInterstitialHandler(Context context, Map<String, Object> map) {
        if (this.mController == null) {
            this.mController = new C7765a();
        }
        if (map != null && map.containsKey(MBridgeConstans.PROPERTIES_UNIT_ID)) {
            String str = (String) map.get(MBridgeConstans.PROPERTIES_UNIT_ID);
            this.unitId = str;
            if (!TextUtils.isEmpty(str)) {
                String m26295g = C7717af.m26295g(str);
                if (!TextUtils.isEmpty(m26295g)) {
                    C7717af.m26261a(str, m26295g);
                }
            }
        }
        this.mController.m26576a(context, map);
        if (C7535b.m25216d().m25238g() != null || context == null) {
            return;
        }
        C7535b.m25216d().m25229b(context);
    }

    public void preload() {
        try {
            C7765a c7765a = this.mController;
            if (c7765a != null) {
                c7765a.m26574a();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public String getRequestId() {
        C7765a c7765a = this.mController;
        return c7765a != null ? c7765a.m26577b() : "";
    }

    public String getCreativeIdWithUnitId() {
        C7765a c7765a = this.mController;
        return c7765a != null ? c7765a.m26578c() : "";
    }

    public void show() {
        try {
            this.mController.m26579d();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void setInterstitialListener(InterstitialListener interstitialListener) {
        try {
            C7765a c7765a = this.mController;
            if (c7765a != null) {
                c7765a.m26575a(interstitialListener);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
