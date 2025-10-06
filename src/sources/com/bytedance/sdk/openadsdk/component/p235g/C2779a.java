package com.bytedance.sdk.openadsdk.component.p235g;

import android.content.Context;
import com.bytedance.sdk.component.utils.C2522f;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.component.C2775f;
import com.bytedance.sdk.openadsdk.core.C2922h;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.multipro.C3136b;
import com.bytedance.sdk.openadsdk.utils.C3173h;
import java.io.File;
import org.json.JSONObject;

/* compiled from: TTAppOpenUtils.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.g.a */
/* loaded from: classes2.dex */
public class C2779a {
    /* renamed from: a */
    public static File m14689a(String str) {
        return new File(CacheDirFactory.getICacheDir(0).mo10123b() + File.separator + str);
    }

    /* renamed from: a */
    public static String m14690a() {
        return C3173h.m18425a();
    }

    /* renamed from: b */
    public static File m14694b(String str) {
        return m14688a(C2985o.m16723a(), C2775f.m14628a(C2985o.m16723a()).m14648b(), str);
    }

    /* renamed from: a */
    public static File m14688a(Context context, String str, String str2) {
        return C2522f.m13447a(context, C3136b.m18071c(), str, str2);
    }

    /* renamed from: a */
    public static void m14692a(File file) {
        if (file == null) {
            return;
        }
        try {
            C2522f.m13451b(file);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static void m14691a(Context context) {
        try {
            C2775f.m14628a(context).m14640a();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public static String m14695b() {
        return C2522f.m13446a(C2985o.m16723a(), C3136b.m18071c(), C2775f.m14628a(C2985o.m16723a()).m14648b()).getAbsolutePath();
    }

    /* renamed from: a */
    public static void m14693a(JSONObject jSONObject, int i2) {
        try {
            String m15927e = C2922h.m15900b().m15927e();
            int m15929f = C2922h.m15900b().m15929f();
            JSONObject jSONObject2 = jSONObject.getJSONObject("creative");
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("app_name", m15927e);
            jSONObject3.put("app_icon_id", "@" + m15929f);
            jSONObject2.put("open_app_info", jSONObject3);
            if (jSONObject2.optJSONObject("video") == null) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("video_duration", C2985o.m16727d().mo16917u(String.valueOf(i2)));
                jSONObject2.put("video", jSONObject4);
            }
        } catch (Exception e2) {
            C2528l.m13490e("TTAppOpenUtils", e2.getMessage());
        }
    }

    /* renamed from: a */
    public static int m14687a(AbstractC2944q abstractC2944q, int i2) {
        return i2 - abstractC2944q.mo16277aC();
    }
}
