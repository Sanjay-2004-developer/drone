package com.bytedance.sdk.openadsdk.core.nativeexpress.p251a;

import android.text.TextUtils;
import com.amazon.device.ads.DtbConstants;
import com.bykv.p106vk.openvk.component.video.api.p123c.C1926b;
import com.bytedance.sdk.component.adexpress.p160a.p162b.C2139a;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2928a;
import com.bytedance.sdk.openadsdk.core.model.C2941n;
import com.bytedance.sdk.openadsdk.core.model.C2945r;
import com.cooingdv.rcufo.tools.IConstants;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: TemplateUtils.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.nativeexpress.a.b */
/* loaded from: classes2.dex */
public class C2969b {
    /* renamed from: a */
    public static boolean m16616a() {
        return true;
    }

    /* renamed from: a */
    public static JSONObject m16614a(float f2, float f3, boolean z, AbstractC2944q abstractC2944q) {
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
            if ((abstractC2944q instanceof C2945r) && ((C2945r) abstractC2944q).m16455bw()) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject.put("choose_ui_data", jSONObject3);
                C2928a.a m16456bx = ((C2945r) abstractC2944q).m16456bx();
                JSONObject m16000b = m16456bx.m16000b();
                if (TextUtils.isEmpty(m16456bx.m16448h())) {
                    m16000b.put("data", m16617b(m16456bx));
                }
                jSONObject3.put("tpl_info", m16000b);
                JSONArray jSONArray = new JSONArray();
                jSONObject.put("creatives", jSONArray);
                for (AbstractC2944q abstractC2944q2 : ((C2945r) abstractC2944q).m16457by()) {
                    JSONObject m16615a = m16615a(false, abstractC2944q2);
                    if (m16615a != null) {
                        m16615a.put("template_Plugin", m16617b(abstractC2944q2.mo16232I()));
                        m16615a.put("diff_template_Plugin", m16611a(abstractC2944q2.mo16232I()));
                        jSONArray.put(m16615a);
                    }
                }
                return jSONObject;
            }
            jSONObject.put("creative", m16615a(false, abstractC2944q));
            jSONObject.put("template_Plugin", m16617b(abstractC2944q.mo16232I()));
            jSONObject.put("diff_template_Plugin", m16611a(abstractC2944q.mo16232I()));
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    private static String m16611a(AbstractC2944q.a aVar) {
        return aVar != null ? aVar.m16450i() : "";
    }

    /* renamed from: b */
    private static String m16617b(AbstractC2944q.a aVar) {
        if (aVar == null) {
            return "";
        }
        String m16448h = aVar.m16448h();
        return (!TextUtils.isEmpty(m16448h) || C2139a.m11240c(aVar.m16442e()) == null) ? m16448h : C2139a.m11240c(aVar.m16442e()).m11336e();
    }

    /* renamed from: a */
    public static JSONObject m16615a(boolean z, AbstractC2944q abstractC2944q) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("button_text", abstractC2944q.mo16249X());
            if (abstractC2944q.mo16239N() != null) {
                if (abstractC2944q.mo16239N() != null && !TextUtils.isEmpty(abstractC2944q.mo16239N().m16133a())) {
                    jSONObject.put("icon", abstractC2944q.mo16239N().m16133a());
                } else {
                    jSONObject.put("icon", "");
                }
            }
            JSONArray jSONArray = new JSONArray();
            if (abstractC2944q.mo16242Q() != null) {
                for (int i2 = 0; i2 < abstractC2944q.mo16242Q().size(); i2++) {
                    C2941n c2941n = abstractC2944q.mo16242Q().get(i2);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("height", c2941n.m16140c());
                    jSONObject2.put("width", c2941n.m16137b());
                    jSONObject2.put("url", c2941n.m16133a());
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.put(IConstants.IMAGE, jSONArray);
            jSONObject.put("image_mode", abstractC2944q.mo16304ad());
            jSONObject.put("interaction_type", abstractC2944q.mo16238M());
            jSONObject.put("interaction_method", abstractC2944q.mo16401p());
            jSONObject.put("is_compliance_template", m16616a());
            jSONObject.put("title", abstractC2944q.mo16247V());
            jSONObject.put("description", abstractC2944q.mo16248W());
            jSONObject.put("source", abstractC2944q.mo16237L());
            if (abstractC2944q.mo16301aa() != null) {
                jSONObject.put("comment_num", abstractC2944q.mo16301aa().m16022e());
                jSONObject.put("score", abstractC2944q.mo16301aa().m16021d());
                jSONObject.put(CampaignEx.JSON_KEY_APP_SIZE, abstractC2944q.mo16301aa().m16023f());
                jSONObject.put(MBridgeConstans.DYNAMIC_VIEW_WX_APP, abstractC2944q.mo16301aa().m16024g());
            }
            C1926b mo16236K = abstractC2944q.mo16236K();
            if (mo16236K != null) {
                JSONObject m10572r = mo16236K.m10572r();
                m10572r.put("video_duration", mo16236K.m10554f() * mo16236K.m10577w());
                jSONObject.put("video", m10572r);
            }
            if (abstractC2944q.mo16232I() != null) {
                jSONObject.put("dynamic_creative", abstractC2944q.mo16232I().m16451j());
            }
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static String m16612a(AbstractC2944q abstractC2944q, String str) {
        List<C2941n> mo16242Q;
        if (abstractC2944q != null && (mo16242Q = abstractC2944q.mo16242Q()) != null && mo16242Q.size() > 0) {
            for (C2941n c2941n : mo16242Q) {
                if (c2941n != null && TextUtils.equals(str, c2941n.m16133a())) {
                    return c2941n.m16144g();
                }
            }
        }
        return null;
    }

    /* renamed from: a */
    public static Map<String, String> m16613a(AbstractC2944q abstractC2944q) {
        HashMap hashMap = null;
        if (abstractC2944q == null) {
            return null;
        }
        List<C2941n> mo16242Q = abstractC2944q.mo16242Q();
        if (mo16242Q != null && mo16242Q.size() > 0) {
            hashMap = new HashMap();
            for (C2941n c2941n : mo16242Q) {
                if (c2941n != null) {
                    hashMap.put(c2941n.m16133a(), c2941n.m16144g());
                }
            }
        }
        return hashMap;
    }
}
