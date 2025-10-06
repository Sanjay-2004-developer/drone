package com.bytedance.sdk.openadsdk.core.p244e;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: SecSdkHelper.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.e.b */
/* loaded from: classes2.dex */
class C2893b {

    /* renamed from: a */
    private static C2892a f10966a;

    /* renamed from: b */
    private String f10967b;

    private C2893b() {
        this.f10967b = null;
        f10966a = new C2892a();
    }

    /* renamed from: a */
    public void m15643a(String str) {
        C2892a c2892a;
        if (TextUtils.isEmpty(str) || (c2892a = f10966a) == null) {
            return;
        }
        c2892a.m15636a(str);
    }

    /* renamed from: b */
    public void m15644b(String str) {
        C2892a c2892a;
        if (TextUtils.isEmpty(str) || (c2892a = f10966a) == null) {
            return;
        }
        c2892a.m15637b(str);
    }

    /* renamed from: a */
    public static C2893b m15641a() {
        return a.f10968a;
    }

    /* renamed from: c */
    public void m15647c(String str) {
        C2892a c2892a = f10966a;
        if (c2892a != null) {
            c2892a.m15640c(str);
        }
    }

    /* renamed from: b */
    public boolean m15645b() {
        C2892a c2892a = f10966a;
        if (c2892a == null) {
            return false;
        }
        return c2892a.m15638b();
    }

    /* renamed from: c */
    public String m15646c() {
        String m15639c;
        C2892a c2892a = f10966a;
        return (c2892a == null || (m15639c = c2892a.m15639c()) == null) ? "" : m15639c;
    }

    /* renamed from: a */
    public Map<String, String> m15642a(String str, byte[] bArr) {
        C2892a c2892a = f10966a;
        if (c2892a != null) {
            return c2892a.m15634a(str, bArr);
        }
        return new HashMap();
    }

    /* compiled from: SecSdkHelper.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.e.b$a */
    private static class a {

        /* renamed from: a */
        private static final C2893b f10968a = new C2893b();
    }
}
