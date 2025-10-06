package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import com.ironsource.sdk.constants.a;
import java.util.Iterator;

/* compiled from: AutoTestUtils.java */
/* loaded from: classes2.dex */
public class d {
    public static String a(String str) {
        if (!com.bytedance.sdk.component.utils.l.d() || TextUtils.isEmpty(str)) {
            return str;
        }
        com.bytedance.sdk.openadsdk.core.model.f fVar = new com.bytedance.sdk.openadsdk.core.model.f(com.bytedance.sdk.openadsdk.core.h.b().l());
        StringBuilder sb = new StringBuilder(str);
        Iterator<String> it = fVar.b().iterator();
        while (it.hasNext()) {
            if (sb.toString().contains(it.next())) {
                if (sb.toString().contains("?")) {
                    sb.append(a.i.f11174c);
                    sb.append(fVar.a());
                } else {
                    sb.append("?");
                    sb.append(fVar.a());
                }
            }
        }
        return sb.toString();
    }
}
