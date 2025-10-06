package com.com.bytedance.overseas.sdk.p281b;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.C2883c;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.ironsource.environment.globaldata.C6894a;

/* compiled from: AdvertisingIdHelper.java */
/* renamed from: com.com.bytedance.overseas.sdk.b.a */
/* loaded from: classes2.dex */
public class C3196a {

    /* renamed from: b */
    private static volatile C3196a f13254b;

    /* renamed from: a */
    private String f13255a = "";

    /* renamed from: a */
    public static C3196a m18517a() {
        if (f13254b == null) {
            synchronized (C3196a.class) {
                if (f13254b == null) {
                    f13254b = new C3196a();
                }
            }
        }
        return f13254b;
    }

    private C3196a() {
    }

    /* renamed from: b */
    public String m18519b() {
        if (!C2985o.m16727d().mo16833A(C6894a.f14692v0)) {
            return "";
        }
        if (!TextUtils.isEmpty(this.f13255a)) {
            return this.f13255a;
        }
        String m15600b = C2883c.m15594a(C2985o.m16723a()).m15600b(C6894a.f14692v0, "");
        this.f13255a = m15600b;
        return m15600b;
    }

    /* renamed from: a */
    public static void m18518a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C2883c.m15594a(C2985o.m16723a()).m15597a(C6894a.f14692v0, str);
    }

    /* renamed from: b */
    public void m18520b(String str) {
        this.f13255a = str;
    }
}
