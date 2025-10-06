package com.bytedance.sdk.component.adexpress.p165c;

import android.content.Context;
import android.text.TextUtils;

/* compiled from: DeviceUtil.java */
/* renamed from: com.bytedance.sdk.component.adexpress.c.b */
/* loaded from: classes2.dex */
public class C2167b {
    /* renamed from: a */
    public static boolean m11554a(Context context) {
        if (context == null) {
            return false;
        }
        return (TextUtils.getLayoutDirectionFromLocale(context.getResources().getConfiguration().locale) == 1) && (context.getApplicationInfo().flags & 4194304) == 4194304;
    }
}
