package com.bykv.p106vk.openvk.preload.geckox.utils;

import com.bykv.p106vk.openvk.preload.geckox.p155h.C2081b;

/* compiled from: ExceptionUtils.java */
/* renamed from: com.bykv.vk.openvk.preload.geckox.utils.b */
/* loaded from: classes.dex */
public final class C2094b {
    /* renamed from: a */
    public static void m11057a(Throwable th) {
        if (C2096d.m11063a()) {
            C2081b.m11023b("gecko-debug-tag", "throwIfDebug:", th);
            throw new RuntimeException(th);
        }
        C2081b.m11021a("gecko-debug-tag", "throwIfDebug:", th);
    }
}
