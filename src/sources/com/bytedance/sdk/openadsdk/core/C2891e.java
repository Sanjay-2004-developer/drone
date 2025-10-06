package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import com.bytedance.sdk.openadsdk.core.C2895f;

/* compiled from: DBAdapter.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.e */
/* loaded from: classes2.dex */
public class C2891e extends C2895f {

    /* renamed from: a */
    private static volatile C2891e f10960a;

    @Override // com.bytedance.sdk.openadsdk.core.C2895f
    /* renamed from: a */
    public /* bridge */ /* synthetic */ C2895f.c mo15629a() {
        return super.mo15629a();
    }

    /* renamed from: a */
    public static C2891e m15628a(Context context) {
        if (f10960a == null) {
            synchronized (C2891e.class) {
                if (f10960a == null) {
                    f10960a = new C2891e(context);
                }
            }
        }
        return f10960a;
    }

    private C2891e(Context context) {
        super(context);
    }
}
