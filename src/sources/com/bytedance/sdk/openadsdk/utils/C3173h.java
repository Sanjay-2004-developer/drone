package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import com.bykv.p106vk.openvk.component.video.api.C1924c;
import com.bytedance.sdk.component.utils.C2528l;
import java.io.Closeable;
import java.io.File;

/* compiled from: FileCacheUtils.java */
/* renamed from: com.bytedance.sdk.openadsdk.utils.h */
/* loaded from: classes2.dex */
public class C3173h {

    /* renamed from: a */
    private static String f13084a;

    /* renamed from: a */
    public static String m18425a() {
        if (TextUtils.isEmpty(f13084a)) {
            f13084a = C1924c.m10523a().getCacheDir() + File.separator + "proxy_cache";
        }
        return f13084a;
    }

    /* renamed from: a */
    public static void m18426a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th) {
                C2528l.m13481c(th.getMessage());
            }
        }
    }
}
