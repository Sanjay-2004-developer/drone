package com.bytedance.sdk.openadsdk.component.g;

import android.content.Context;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.component.f;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.multipro.b;
import com.bytedance.sdk.openadsdk.utils.h;
import java.io.File;
import org.json.JSONObject;

/* compiled from: TTAppOpenUtils.java */
/* loaded from: classes2.dex */
public class a {
    public static File a(String str) {
        return new File(CacheDirFactory.getICacheDir(0).b() + File.separator + str);
    }

    public static String a() {
        return h.a();
    }

    public static File b(String str) {
        return a(o.a(), f.a(o.a()).b(), str);
    }

    public static File a(Context context, String str, String str2) {
        return com.bytedance.sdk.component.utils.f.a(context, b.c(), str, str2);
    }

    public static void a(File file) {
        if (file == null) {
            return;
        }
        try {
            com.bytedance.sdk.component.utils.f.b(file);
        } catch (Throwable unused) {
        }
    }

    public static void a(Context context) {
        try {
            f.a(context).a();
        } catch (Throwable unused) {
        }
    }

    public static String b() {
        return com.bytedance.sdk.component.utils.f.a(o.a(), b.c(), f.a(o.a()).b()).getAbsolutePath();
    }

    public static void a(JSONObject jSONObject, int i2) {
        try {
            String e2 = com.bytedance.sdk.openadsdk.core.h.b().e();
            int f2 = com.bytedance.sdk.openadsdk.core.h.b().f();
            JSONObject jSONObject2 = jSONObject.getJSONObject("creative");
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("app_name", e2);
            jSONObject3.put("app_icon_id", "@" + f2);
            jSONObject2.put("open_app_info", jSONObject3);
            if (jSONObject2.optJSONObject("video") == null) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("video_duration", o.d().u(String.valueOf(i2)));
                jSONObject2.put("video", jSONObject4);
            }
        } catch (Exception e3) {
            l.e("TTAppOpenUtils", e3.getMessage());
        }
    }

    public static int a(q qVar, int i2) {
        return i2 - qVar.aC();
    }
}
