package com.com.bytedance.overseas.sdk.b;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.c;
import com.bytedance.sdk.openadsdk.core.o;

/* compiled from: AdvertisingIdHelper.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: b, reason: collision with root package name */
    private static volatile a f7775b;

    /* renamed from: a, reason: collision with root package name */
    private String f7776a = "";

    public static a a() {
        if (f7775b == null) {
            synchronized (a.class) {
                if (f7775b == null) {
                    f7775b = new a();
                }
            }
        }
        return f7775b;
    }

    private a() {
    }

    public String b() {
        if (!o.d().A(com.ironsource.environment.globaldata.a.v0)) {
            return "";
        }
        if (!TextUtils.isEmpty(this.f7776a)) {
            return this.f7776a;
        }
        String b2 = c.a(o.a()).b(com.ironsource.environment.globaldata.a.v0, "");
        this.f7776a = b2;
        return b2;
    }

    public static void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        c.a(o.a()).a(com.ironsource.environment.globaldata.a.v0, str);
    }

    public void b(String str) {
        this.f7776a = str;
    }
}
