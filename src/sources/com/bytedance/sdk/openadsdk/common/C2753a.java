package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.C2519c;
import com.bytedance.sdk.component.utils.C2531o;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.C2922h;
import com.bytedance.sdk.openadsdk.core.C2924j;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.utils.C3164ac;

/* compiled from: AppInfo.java */
/* renamed from: com.bytedance.sdk.openadsdk.common.a */
/* loaded from: classes2.dex */
public class C2753a {

    /* renamed from: a */
    private static String f9844a;

    /* renamed from: a */
    public static String m14498a() {
        return "open_news";
    }

    /* renamed from: b */
    public static String m14501b() {
        return "1371";
    }

    /* renamed from: c */
    public static String m14502c() {
        return BuildConfig.VERSION_NAME;
    }

    /* renamed from: d */
    public static String m14503d() {
        return C3164ac.m18312g();
    }

    /* renamed from: e */
    public static String m14504e() {
        return C2922h.m15900b().m15927e();
    }

    /* renamed from: f */
    public static String m14505f() {
        return C2531o.m13513g(C2985o.m16723a());
    }

    /* renamed from: a */
    public static String m14499a(Context context) {
        return C2924j.m15949a(context);
    }

    /* renamed from: g */
    public static String m14506g() {
        if (!TextUtils.isEmpty(f9844a)) {
            return f9844a;
        }
        String m15895a = C2922h.m15895a("sdk_app_sha1", 259200000L);
        f9844a = m15895a;
        if (m14500a(m15895a)) {
            return f9844a;
        }
        String m13435a = C2519c.m13435a(C2985o.m16723a());
        f9844a = m13435a;
        if (m14500a(m13435a)) {
            String upperCase = f9844a.toUpperCase();
            f9844a = upperCase;
            C2922h.m15899a("sdk_app_sha1", upperCase);
            return f9844a;
        }
        return "";
    }

    /* renamed from: a */
    private static boolean m14500a(String str) {
        String[] split;
        if (TextUtils.isEmpty(str) || (split = str.split(":")) == null || split.length < 20) {
            return false;
        }
        for (String str2 : split) {
            if (!"00".equals(str2)) {
                return true;
            }
        }
        return false;
    }
}
