package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.core.C2922h;
import com.bytedance.sdk.openadsdk.core.model.C2933f;
import com.ironsource.sdk.constants.C7198a;
import java.util.Iterator;

/* compiled from: AutoTestUtils.java */
/* renamed from: com.bytedance.sdk.openadsdk.utils.d */
/* loaded from: classes2.dex */
public class C3169d {
    /* renamed from: a */
    public static String m18412a(String str) {
        if (!C2528l.m13488d() || TextUtils.isEmpty(str)) {
            return str;
        }
        C2933f c2933f = new C2933f(C2922h.m15900b().m15936l());
        StringBuilder sb = new StringBuilder(str);
        Iterator<String> it = c2933f.m16034b().iterator();
        while (it.hasNext()) {
            if (sb.toString().contains(it.next())) {
                if (sb.toString().contains("?")) {
                    sb.append(C7198a.i.f17665c);
                    sb.append(c2933f.m16033a());
                } else {
                    sb.append("?");
                    sb.append(c2933f.m16033a());
                }
            }
        }
        return sb.toString();
    }
}
