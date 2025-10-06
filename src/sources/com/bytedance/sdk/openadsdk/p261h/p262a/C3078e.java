package com.bytedance.sdk.openadsdk.p261h.p262a;

import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.p159a.AbstractC2112e;
import com.bytedance.sdk.component.p159a.C2113f;
import com.bytedance.sdk.component.p159a.C2125r;
import com.bytedance.sdk.openadsdk.core.C3046x;
import com.ironsource.sdk.constants.C7198a;
import org.json.JSONObject;

/* compiled from: OldBridgeSyncMethod.java */
/* renamed from: com.bytedance.sdk.openadsdk.h.a.e */
/* loaded from: classes2.dex */
public class C3078e extends AbstractC2112e<JSONObject, JSONObject> {

    /* renamed from: a */
    private final String f12575a;

    /* renamed from: b */
    private final C3046x f12576b;

    public C3078e(String str, C3046x c3046x) {
        this.f12576b = c3046x;
        this.f12575a = str;
    }

    /* renamed from: a */
    public static void m17740a(C2125r c2125r, C3046x c3046x) {
        c2125r.m11174a("appInfo", new C3078e("appInfo", c3046x));
        c2125r.m11174a("adInfo", new C3078e("adInfo", c3046x));
        c2125r.m11174a("sendLog", new C3078e("sendLog", c3046x));
        c2125r.m11174a("playable_style", new C3078e("playable_style", c3046x));
        c2125r.m11174a("getTemplateInfo", new C3078e("getTemplateInfo", c3046x));
        c2125r.m11174a("getTeMaiAds", new C3078e("getTeMaiAds", c3046x));
        c2125r.m11174a(C7198a.h.f17611o, new C3078e(C7198a.h.f17611o, c3046x));
        c2125r.m11174a("getScreenSize", new C3078e("getScreenSize", c3046x));
        c2125r.m11174a("getCloseButtonInfo", new C3078e("getCloseButtonInfo", c3046x));
        c2125r.m11174a("getVolume", new C3078e("getVolume", c3046x));
        c2125r.m11174a("removeLoading", new C3078e("removeLoading", c3046x));
        c2125r.m11174a("sendReward", new C3078e("sendReward", c3046x));
        c2125r.m11174a("subscribe_app_ad", new C3078e("subscribe_app_ad", c3046x));
        c2125r.m11174a("download_app_ad", new C3078e("download_app_ad", c3046x));
        c2125r.m11174a("cancel_download_app_ad", new C3078e("cancel_download_app_ad", c3046x));
        c2125r.m11174a("unsubscribe_app_ad", new C3078e("unsubscribe_app_ad", c3046x));
        c2125r.m11174a("landscape_click", new C3078e("landscape_click", c3046x));
        c2125r.m11174a("clickEvent", new C3078e("clickEvent", c3046x));
        c2125r.m11174a("renderDidFinish", new C3078e("renderDidFinish", c3046x));
        c2125r.m11174a("dynamicTrack", new C3078e("dynamicTrack", c3046x));
        c2125r.m11174a("skipVideo", new C3078e("skipVideo", c3046x));
        c2125r.m11174a("muteVideo", new C3078e("muteVideo", c3046x));
        c2125r.m11174a("changeVideoState", new C3078e("changeVideoState", c3046x));
        c2125r.m11174a("getCurrentVideoState", new C3078e("getCurrentVideoState", c3046x));
        c2125r.m11174a("send_temai_product_ids", new C3078e("send_temai_product_ids", c3046x));
        c2125r.m11174a("getMaterialMeta", new C3078e("getMaterialMeta", c3046x));
        c2125r.m11174a("endcard_load", new C3078e("endcard_load", c3046x));
        c2125r.m11174a("pauseWebView", new C3078e("pauseWebView", c3046x));
        c2125r.m11174a("pauseWebViewTimers", new C3078e("pauseWebViewTimers", c3046x));
        c2125r.m11174a("webview_time_track", new C3078e("webview_time_track", c3046x));
        c2125r.m11174a("openPrivacy", new C3078e("openPrivacy", c3046x));
        c2125r.m11174a("openAdLandPageLinks", new C3078e("openAdLandPageLinks", c3046x));
        c2125r.m11174a("getNativeSiteCustomData", new C3078e("getNativeSiteCustomData", c3046x));
        c2125r.m11174a("close", new C3078e("close", c3046x));
    }

    @Override // com.bytedance.sdk.component.p159a.AbstractC2112e
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public JSONObject mo11106a(JSONObject jSONObject, C2113f c2113f) throws Exception {
        C3046x.b bVar = new C3046x.b();
        bVar.f12468a = NotificationCompat.CATEGORY_CALL;
        bVar.f12470c = this.f12575a;
        bVar.f12471d = jSONObject;
        return this.f12576b.m17574a(bVar, 3);
    }
}
