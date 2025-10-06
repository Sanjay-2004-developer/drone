package com.bytedance.sdk.openadsdk.utils;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.core.C2922h;

/* compiled from: TestHelperUtils.java */
/* renamed from: com.bytedance.sdk.openadsdk.utils.z */
/* loaded from: classes2.dex */
public class C3191z {

    /* renamed from: a */
    private static String f13244a;

    /* renamed from: c */
    public static boolean m18501c() {
        return false;
    }

    /* renamed from: a */
    public static boolean m18499a() {
        return C2528l.m13488d() && C2922h.m15900b().m15941q() && C2922h.m15900b().m15942r();
    }

    /* renamed from: a */
    public static String m18498a(String str) {
        try {
            if (!m18499a()) {
                return str;
            }
            String m15943s = C2922h.m15900b().m15943s();
            if (TextUtils.isEmpty(m15943s)) {
                return str;
            }
            Log.d("TestHelperUtils", "AnyDoorId=" + m15943s);
            return Uri.parse(str).buildUpon().appendQueryParameter(m18500b(), m15943s).appendQueryParameter("aid", "5001121").toString();
        } catch (Throwable unused) {
            return str;
        }
    }

    /* renamed from: b */
    public static String m18500b() {
        if (TextUtils.isEmpty(f13244a)) {
            f13244a = new String(Base64.decode("ZGV2aWNlX2lk", 0));
        }
        return f13244a;
    }
}
