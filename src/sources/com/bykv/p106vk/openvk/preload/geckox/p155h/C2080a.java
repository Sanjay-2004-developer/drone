package com.bykv.p106vk.openvk.preload.geckox.p155h;

import android.util.Log;
import com.bykv.p106vk.openvk.preload.geckox.p143c.C2042b;

/* compiled from: DefaultLogger.java */
/* renamed from: com.bykv.vk.openvk.preload.geckox.h.a */
/* loaded from: classes.dex */
final class C2080a implements InterfaceC2082c {
    C2080a() {
    }

    @Override // com.bykv.p106vk.openvk.preload.geckox.p155h.InterfaceC2082c
    /* renamed from: a */
    public final void mo11019a(String str, Object... objArr) {
        if (objArr == null) {
            Log.d(str, "null");
        } else {
            try {
                Log.d(str, C2042b.m10991a().f6653a.m10896a(objArr));
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.bykv.p106vk.openvk.preload.geckox.p155h.InterfaceC2082c
    /* renamed from: a */
    public final void mo11018a(String str, String str2, Throwable th) {
        Log.w(str, str2, th);
    }

    @Override // com.bykv.p106vk.openvk.preload.geckox.p155h.InterfaceC2082c
    /* renamed from: b */
    public final void mo11020b(String str, String str2, Throwable th) {
        Log.e(str, str2, th);
    }
}
