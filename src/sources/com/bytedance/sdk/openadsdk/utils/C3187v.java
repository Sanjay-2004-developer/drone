package com.bytedance.sdk.openadsdk.utils;

import android.os.Build;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;

/* compiled from: SlotUtils.java */
/* renamed from: com.bytedance.sdk.openadsdk.utils.v */
/* loaded from: classes2.dex */
public class C3187v {
    /* renamed from: a */
    public static boolean m18488a(AbstractC2944q abstractC2944q) {
        int mo16293aS;
        return (abstractC2944q == null || (mo16293aS = abstractC2944q.mo16293aS()) == 8 || mo16293aS == 7 || abstractC2944q.mo16232I() == null || Build.VERSION.SDK_INT > 27) ? false : true;
    }
}
