package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import com.bytedance.sdk.openadsdk.core.f;

/* compiled from: DBAdapter.java */
/* loaded from: classes2.dex */
public class e extends f {

    /* renamed from: a, reason: collision with root package name */
    private static volatile e f6006a;

    @Override // com.bytedance.sdk.openadsdk.core.f
    public /* bridge */ /* synthetic */ f.c a() {
        return super.a();
    }

    public static e a(Context context) {
        if (f6006a == null) {
            synchronized (e.class) {
                if (f6006a == null) {
                    f6006a = new e(context);
                }
            }
        }
        return f6006a;
    }

    private e(Context context) {
        super(context);
    }
}
