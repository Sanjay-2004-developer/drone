package com.bytedance.sdk.openadsdk.core.e;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: SecSdkHelper.java */
/* loaded from: classes2.dex */
class b {

    /* renamed from: a, reason: collision with root package name */
    private static com.bytedance.sdk.openadsdk.core.e.a f6012a;

    /* renamed from: b, reason: collision with root package name */
    private String f6013b;

    private b() {
        this.f6013b = null;
        f6012a = new com.bytedance.sdk.openadsdk.core.e.a();
    }

    public void a(String str) {
        com.bytedance.sdk.openadsdk.core.e.a aVar;
        if (TextUtils.isEmpty(str) || (aVar = f6012a) == null) {
            return;
        }
        aVar.a(str);
    }

    public void b(String str) {
        com.bytedance.sdk.openadsdk.core.e.a aVar;
        if (TextUtils.isEmpty(str) || (aVar = f6012a) == null) {
            return;
        }
        aVar.b(str);
    }

    public static b a() {
        return a.f6014a;
    }

    public void c(String str) {
        com.bytedance.sdk.openadsdk.core.e.a aVar = f6012a;
        if (aVar != null) {
            aVar.c(str);
        }
    }

    public boolean b() {
        com.bytedance.sdk.openadsdk.core.e.a aVar = f6012a;
        if (aVar == null) {
            return false;
        }
        return aVar.b();
    }

    public String c() {
        String c2;
        com.bytedance.sdk.openadsdk.core.e.a aVar = f6012a;
        return (aVar == null || (c2 = aVar.c()) == null) ? "" : c2;
    }

    public Map<String, String> a(String str, byte[] bArr) {
        com.bytedance.sdk.openadsdk.core.e.a aVar = f6012a;
        if (aVar != null) {
            return aVar.a(str, bArr);
        }
        return new HashMap();
    }

    /* compiled from: SecSdkHelper.java */
    private static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final b f6014a = new b();
    }
}
