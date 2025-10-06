package com.mbridge.msdk.video.signal.a;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.ironsource.sdk.constants.a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ai;
import com.mbridge.msdk.video.module.MBridgeContainerView;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* compiled from: JSRewardVideoV1.java */
/* loaded from: classes4.dex */
public final class m extends f {

    /* renamed from: a, reason: collision with root package name */
    private Activity f16512a;

    /* renamed from: b, reason: collision with root package name */
    private MBridgeContainerView f16513b;

    public m(Activity activity, MBridgeContainerView mBridgeContainerView) {
        this.f16512a = activity;
        this.f16513b = mBridgeContainerView;
    }

    @Override // com.mbridge.msdk.video.signal.a.f, com.mbridge.msdk.video.signal.h
    public final String a() {
        if (this.f16513b == null) {
            super.a();
        } else {
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add(this.f16513b.getCampaign());
                String unitID = this.f16513b.getUnitID();
                com.mbridge.msdk.videocommon.d.c a2 = com.mbridge.msdk.videocommon.d.b.a() == null ? null : com.mbridge.msdk.videocommon.d.b.a().a(com.mbridge.msdk.foundation.controller.b.d().h(), unitID);
                JSONObject jSONObject = new JSONObject();
                if (a2 != null) {
                    jSONObject = a2.F();
                }
                aa.a("JSRewardVideoV1", "getEndScreenInfo success campaign = " + this.f16513b.getCampaign());
                return a(arrayList, unitID, "MAL_16.5.81,3.0.1", jSONObject);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return super.a();
    }

    @Override // com.mbridge.msdk.video.signal.a.f, com.mbridge.msdk.video.signal.g
    public final void toggleCloseBtn(int i2) {
        super.toggleCloseBtn(i2);
        MBridgeContainerView mBridgeContainerView = this.f16513b;
        if (mBridgeContainerView != null) {
            mBridgeContainerView.toggleCloseBtn(i2);
        }
    }

    @Override // com.mbridge.msdk.video.signal.a.f, com.mbridge.msdk.video.signal.h
    public final void a(String str) {
        MBridgeContainerView mBridgeContainerView;
        super.a(str);
        try {
            if (this.f16512a == null || TextUtils.isEmpty(str) || !str.equals(CampaignEx.JSON_NATIVE_VIDEO_CLICK) || (mBridgeContainerView = this.f16513b) == null) {
                return;
            }
            mBridgeContainerView.triggerCloseBtn(str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.mbridge.msdk.video.signal.a.f, com.mbridge.msdk.video.signal.g
    public final void notifyCloseBtn(int i2) {
        super.notifyCloseBtn(i2);
        MBridgeContainerView mBridgeContainerView = this.f16513b;
        if (mBridgeContainerView != null) {
            mBridgeContainerView.notifyCloseBtn(i2);
        }
    }

    @Override // com.mbridge.msdk.video.signal.a.f, com.mbridge.msdk.video.signal.h
    public final void c(String str) {
        MBridgeContainerView mBridgeContainerView;
        super.c(str);
        try {
            if (this.f16512a == null || TextUtils.isEmpty(str) || (mBridgeContainerView = this.f16513b) == null) {
                return;
            }
            mBridgeContainerView.handlerPlayableException(str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.mbridge.msdk.video.signal.a.f, com.mbridge.msdk.video.signal.h
    public final void b(String str) {
        super.b(str);
        try {
            if (this.f16512a != null && !TextUtils.isEmpty(str)) {
                if (str.equals("landscape")) {
                    this.f16512a.setRequestedOrientation(0);
                } else if (str.equals("portrait")) {
                    this.f16512a.setRequestedOrientation(1);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private String a(List<CampaignEx> list, String str, String str2, JSONObject jSONObject) {
        if (list == null) {
            return null;
        }
        try {
            if (list.size() <= 0) {
                return null;
            }
            com.mbridge.msdk.foundation.tools.e eVar = new com.mbridge.msdk.foundation.tools.e(com.mbridge.msdk.foundation.controller.b.d().g());
            Object parseCamplistToJson = CampaignEx.parseCamplistToJson(list);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("campaignList", parseCamplistToJson);
            jSONObject2.put(a.h.G, eVar.a());
            jSONObject2.put(MBridgeConstans.PROPERTIES_UNIT_ID, str);
            jSONObject2.put("sdk_info", str2);
            jSONObject2.put("unitSetting", jSONObject);
            if (com.mbridge.msdk.c.f.a() != null) {
                String c2 = com.mbridge.msdk.c.f.a().c(com.mbridge.msdk.foundation.controller.b.d().h());
                if (!TextUtils.isEmpty(c2)) {
                    JSONObject jSONObject3 = new JSONObject(c2);
                    try {
                        Context g2 = com.mbridge.msdk.foundation.controller.b.d().g();
                        String obj = ai.b(g2, "MBridge_ConfirmTitle" + str, "").toString();
                        String obj2 = ai.b(g2, "MBridge_ConfirmContent" + str, "").toString();
                        String obj3 = ai.b(g2, "MBridge_CancelText" + str, "").toString();
                        String obj4 = ai.b(g2, "MBridge_ConfirmText" + str, "").toString();
                        if (!TextUtils.isEmpty(obj)) {
                            jSONObject3.put("confirm_title", obj);
                        }
                        if (!TextUtils.isEmpty(obj2)) {
                            jSONObject3.put("confirm_description", obj2);
                        }
                        if (!TextUtils.isEmpty(obj3)) {
                            jSONObject3.put("confirm_t", obj3);
                        }
                        if (!TextUtils.isEmpty(obj4)) {
                            jSONObject3.put("confirm_c_play", obj4);
                        }
                        if (!TextUtils.isEmpty(obj4)) {
                            jSONObject3.put("confirm_c_rv", obj4);
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    String d2 = com.mbridge.msdk.c.f.a().d(str);
                    if (!TextUtils.isEmpty(d2)) {
                        jSONObject3.put("ivreward", new JSONObject(d2));
                    }
                    jSONObject2.put("appSetting", jSONObject3);
                }
            }
            return jSONObject2.toString();
        } catch (Exception e3) {
            e3.printStackTrace();
            return null;
        }
    }
}
