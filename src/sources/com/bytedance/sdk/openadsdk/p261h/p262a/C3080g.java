package com.bytedance.sdk.openadsdk.p261h.p262a;

import com.bytedance.sdk.component.p159a.AbstractC2112e;
import com.bytedance.sdk.component.p159a.C2113f;
import com.bytedance.sdk.component.p159a.C2125r;
import com.bytedance.sdk.component.widget.SSWebView;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* compiled from: PreventTouchEventMethod.java */
/* renamed from: com.bytedance.sdk.openadsdk.h.a.g */
/* loaded from: classes2.dex */
public class C3080g extends AbstractC2112e<JSONObject, JSONObject> {

    /* renamed from: a */
    private WeakReference<SSWebView> f12578a;

    /* renamed from: a */
    public static void m17742a(C2125r c2125r, SSWebView sSWebView) {
        c2125r.m11174a("preventTouchEvent", new C3080g(sSWebView));
    }

    public C3080g(SSWebView sSWebView) {
        this.f12578a = new WeakReference<>(sSWebView);
    }

    @Override // com.bytedance.sdk.component.p159a.AbstractC2112e
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public JSONObject mo11106a(JSONObject jSONObject, C2113f c2113f) throws Exception {
        JSONObject jSONObject2 = new JSONObject();
        try {
            boolean optBoolean = jSONObject.optBoolean("isPrevent", false);
            SSWebView sSWebView = this.f12578a.get();
            if (sSWebView != null) {
                sSWebView.setIsPreventTouchEvent(optBoolean);
                jSONObject2.put("success", true);
            } else {
                jSONObject2.put("success", false);
            }
        } catch (Throwable unused) {
            jSONObject2.put("success", false);
        }
        return jSONObject2;
    }
}
