package com.bytedance.sdk.openadsdk.core.nativeexpress.a;

import android.text.TextUtils;
import com.amazon.device.ads.DtbConstants;
import com.bytedance.sdk.openadsdk.core.model.a;
import com.bytedance.sdk.openadsdk.core.model.n;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.r;
import com.cooingdv.rcufo.tools.IConstants;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: TemplateUtils.java */
/* loaded from: classes2.dex */
public class b {
    public static boolean a() {
        return true;
    }

    public static JSONObject a(float f2, float f3, boolean z, q qVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("platform", DtbConstants.NATIVE_OS_NAME);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("width", f2);
            jSONObject2.put("height", f3);
            if (z) {
                jSONObject2.put("isLandscape", true);
            }
            jSONObject.put("AdSize", jSONObject2);
            if ((qVar instanceof r) && ((r) qVar).bw()) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject.put("choose_ui_data", jSONObject3);
                a.C0143a bx = ((r) qVar).bx();
                JSONObject b2 = bx.b();
                if (TextUtils.isEmpty(bx.h())) {
                    b2.put("data", b(bx));
                }
                jSONObject3.put("tpl_info", b2);
                JSONArray jSONArray = new JSONArray();
                jSONObject.put("creatives", jSONArray);
                for (q qVar2 : ((r) qVar).by()) {
                    JSONObject a2 = a(false, qVar2);
                    if (a2 != null) {
                        a2.put("template_Plugin", b(qVar2.I()));
                        a2.put("diff_template_Plugin", a(qVar2.I()));
                        jSONArray.put(a2);
                    }
                }
                return jSONObject;
            }
            jSONObject.put("creative", a(false, qVar));
            jSONObject.put("template_Plugin", b(qVar.I()));
            jSONObject.put("diff_template_Plugin", a(qVar.I()));
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    private static String a(q.a aVar) {
        return aVar != null ? aVar.i() : "";
    }

    private static String b(q.a aVar) {
        if (aVar == null) {
            return "";
        }
        String h2 = aVar.h();
        return (!TextUtils.isEmpty(h2) || com.bytedance.sdk.component.adexpress.a.b.a.c(aVar.e()) == null) ? h2 : com.bytedance.sdk.component.adexpress.a.b.a.c(aVar.e()).e();
    }

    public static JSONObject a(boolean z, q qVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("button_text", qVar.X());
            if (qVar.N() != null) {
                if (qVar.N() != null && !TextUtils.isEmpty(qVar.N().a())) {
                    jSONObject.put("icon", qVar.N().a());
                } else {
                    jSONObject.put("icon", "");
                }
            }
            JSONArray jSONArray = new JSONArray();
            if (qVar.Q() != null) {
                for (int i2 = 0; i2 < qVar.Q().size(); i2++) {
                    n nVar = qVar.Q().get(i2);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("height", nVar.c());
                    jSONObject2.put("width", nVar.b());
                    jSONObject2.put("url", nVar.a());
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.put(IConstants.IMAGE, jSONArray);
            jSONObject.put("image_mode", qVar.ad());
            jSONObject.put("interaction_type", qVar.M());
            jSONObject.put("interaction_method", qVar.p());
            jSONObject.put("is_compliance_template", a());
            jSONObject.put("title", qVar.V());
            jSONObject.put("description", qVar.W());
            jSONObject.put("source", qVar.L());
            if (qVar.aa() != null) {
                jSONObject.put("comment_num", qVar.aa().e());
                jSONObject.put("score", qVar.aa().d());
                jSONObject.put(CampaignEx.JSON_KEY_APP_SIZE, qVar.aa().f());
                jSONObject.put(MBridgeConstans.DYNAMIC_VIEW_WX_APP, qVar.aa().g());
            }
            com.bykv.vk.openvk.component.video.api.c.b K = qVar.K();
            if (K != null) {
                JSONObject r2 = K.r();
                r2.put("video_duration", K.f() * K.w());
                jSONObject.put("video", r2);
            }
            if (qVar.I() != null) {
                jSONObject.put("dynamic_creative", qVar.I().j());
            }
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String a(q qVar, String str) {
        List<n> Q;
        if (qVar != null && (Q = qVar.Q()) != null && Q.size() > 0) {
            for (n nVar : Q) {
                if (nVar != null && TextUtils.equals(str, nVar.a())) {
                    return nVar.g();
                }
            }
        }
        return null;
    }

    public static Map<String, String> a(q qVar) {
        HashMap hashMap = null;
        if (qVar == null) {
            return null;
        }
        List<n> Q = qVar.Q();
        if (Q != null && Q.size() > 0) {
            hashMap = new HashMap();
            for (n nVar : Q) {
                if (nVar != null) {
                    hashMap.put(nVar.a(), nVar.g());
                }
            }
        }
        return hashMap;
    }
}
