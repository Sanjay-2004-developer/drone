package com.bytedance.sdk.openadsdk.utils;

import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import java.lang.ref.SoftReference;

/* compiled from: AdUtils.java */
/* renamed from: com.bytedance.sdk.openadsdk.utils.b */
/* loaded from: classes2.dex */
public class C3167b {

    /* renamed from: a */
    public static SoftReference<AbstractC2944q> f13074a;

    /* renamed from: a */
    public static AbstractC2944q m18407a() {
        SoftReference<AbstractC2944q> softReference = f13074a;
        if (softReference != null) {
            return softReference.get();
        }
        return null;
    }

    /* renamed from: a */
    public static void m18408a(AbstractC2944q abstractC2944q) {
        if (abstractC2944q == null) {
            return;
        }
        f13074a = new SoftReference<>(abstractC2944q);
    }
}
