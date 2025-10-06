package com.mbridge.msdk.video.signal.p419a;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7720ai;
import com.mbridge.msdk.foundation.tools.C7730e;
import com.mbridge.msdk.p312c.C7354f;
import com.mbridge.msdk.video.module.MBridgeContainerView;
import com.mbridge.msdk.videocommon.p423d.C8520b;
import com.mbridge.msdk.videocommon.p423d.C8521c;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* compiled from: JSRewardVideoV1.java */
/* renamed from: com.mbridge.msdk.video.signal.a.m */
/* loaded from: classes4.dex */
public final class C8407m extends C8400f {

    /* renamed from: a */
    private Activity f24013a;

    /* renamed from: b */
    private MBridgeContainerView f24014b;

    public C8407m(Activity activity, MBridgeContainerView mBridgeContainerView) {
        this.f24013a = activity;
        this.f24014b = mBridgeContainerView;
    }

    @Override // com.mbridge.msdk.video.signal.p419a.C8400f, com.mbridge.msdk.video.signal.InterfaceC8508h
    /* renamed from: a */
    public final String mo28541a() {
        if (this.f24014b == null) {
            super.mo28541a();
        } else {
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add(this.f24014b.getCampaign());
                String unitID = this.f24014b.getUnitID();
                C8521c m28762a = C8520b.m28756a() == null ? null : C8520b.m28756a().m28762a(C7535b.m25216d().m25239h(), unitID);
                JSONObject jSONObject = new JSONObject();
                if (m28762a != null) {
                    jSONObject = m28762a.m28783F();
                }
                C7712aa.m26192a("JSRewardVideoV1", "getEndScreenInfo success campaign = " + this.f24014b.getCampaign());
                return m28572a(arrayList, unitID, "MAL_16.5.81,3.0.1", jSONObject);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return super.mo28541a();
    }

    @Override // com.mbridge.msdk.video.signal.p419a.C8400f, com.mbridge.msdk.video.signal.InterfaceC8507g
    public final void toggleCloseBtn(int i2) {
        super.toggleCloseBtn(i2);
        MBridgeContainerView mBridgeContainerView = this.f24014b;
        if (mBridgeContainerView != null) {
            mBridgeContainerView.toggleCloseBtn(i2);
        }
    }

    @Override // com.mbridge.msdk.video.signal.p419a.C8400f, com.mbridge.msdk.video.signal.InterfaceC8508h
    /* renamed from: a */
    public final void mo28542a(String str) {
        MBridgeContainerView mBridgeContainerView;
        super.mo28542a(str);
        try {
            if (this.f24013a == null || TextUtils.isEmpty(str) || !str.equals(CampaignEx.JSON_NATIVE_VIDEO_CLICK) || (mBridgeContainerView = this.f24014b) == null) {
                return;
            }
            mBridgeContainerView.triggerCloseBtn(str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.mbridge.msdk.video.signal.p419a.C8400f, com.mbridge.msdk.video.signal.InterfaceC8507g
    public final void notifyCloseBtn(int i2) {
        super.notifyCloseBtn(i2);
        MBridgeContainerView mBridgeContainerView = this.f24014b;
        if (mBridgeContainerView != null) {
            mBridgeContainerView.notifyCloseBtn(i2);
        }
    }

    @Override // com.mbridge.msdk.video.signal.p419a.C8400f, com.mbridge.msdk.video.signal.InterfaceC8508h
    /* renamed from: c */
    public final void mo28544c(String str) {
        MBridgeContainerView mBridgeContainerView;
        super.mo28544c(str);
        try {
            if (this.f24013a == null || TextUtils.isEmpty(str) || (mBridgeContainerView = this.f24014b) == null) {
                return;
            }
            mBridgeContainerView.handlerPlayableException(str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.mbridge.msdk.video.signal.p419a.C8400f, com.mbridge.msdk.video.signal.InterfaceC8508h
    /* renamed from: b */
    public final void mo28543b(String str) {
        super.mo28543b(str);
        try {
            if (this.f24013a != null && !TextUtils.isEmpty(str)) {
                if (str.equals("landscape")) {
                    this.f24013a.setRequestedOrientation(0);
                } else if (str.equals("portrait")) {
                    this.f24013a.setRequestedOrientation(1);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    private String m28572a(List<CampaignEx> list, String str, String str2, JSONObject jSONObject) {
        if (list == null) {
            return null;
        }
        try {
            if (list.size() <= 0) {
                return null;
            }
            C7730e c7730e = new C7730e(C7535b.m25216d().m25238g());
            Object parseCamplistToJson = CampaignEx.parseCamplistToJson(list);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("campaignList", parseCamplistToJson);
            jSONObject2.put(C7198a.h.f17559G, c7730e.mo26347a());
            jSONObject2.put(MBridgeConstans.PROPERTIES_UNIT_ID, str);
            jSONObject2.put("sdk_info", str2);
            jSONObject2.put("unitSetting", jSONObject);
            if (C7354f.m24384a() != null) {
                String m24396c = C7354f.m24384a().m24396c(C7535b.m25216d().m25239h());
                if (!TextUtils.isEmpty(m24396c)) {
                    JSONObject jSONObject3 = new JSONObject(m24396c);
                    try {
                        Context m25238g = C7535b.m25216d().m25238g();
                        String obj = C7720ai.m26316b(m25238g, "MBridge_ConfirmTitle" + str, "").toString();
                        String obj2 = C7720ai.m26316b(m25238g, "MBridge_ConfirmContent" + str, "").toString();
                        String obj3 = C7720ai.m26316b(m25238g, "MBridge_CancelText" + str, "").toString();
                        String obj4 = C7720ai.m26316b(m25238g, "MBridge_ConfirmText" + str, "").toString();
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
                    String m24398d = C7354f.m24384a().m24398d(str);
                    if (!TextUtils.isEmpty(m24398d)) {
                        jSONObject3.put("ivreward", new JSONObject(m24398d));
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
