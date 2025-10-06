package com.bykv.p106vk.openvk.component.video.p107a;

import android.content.Context;
import android.os.Build;
import com.bykv.p106vk.openvk.component.video.api.p121a.InterfaceC1921b;
import com.bykv.p106vk.openvk.component.video.api.p126f.C1933a;
import com.bykv.p106vk.openvk.component.video.api.p126f.C1935c;
import com.bykv.p106vk.openvk.component.video.p107a.p111b.p117f.C1905a;
import org.json.JSONObject;

/* compiled from: MediaConfig.java */
/* renamed from: com.bykv.vk.openvk.component.video.a.a */
/* loaded from: classes.dex */
public class C1873a {

    /* renamed from: a */
    public static int f5817a = 10;

    /* renamed from: b */
    public static int f5818b = 10;

    /* renamed from: c */
    public static int f5819c = 10;

    /* renamed from: d */
    public static int f5820d = 10;

    /* renamed from: e */
    private static InterfaceC1921b f5821e;

    /* renamed from: a */
    public static void m10107a(Context context) {
        C1933a.m10682a(context);
        if (Build.VERSION.SDK_INT < 23) {
            C1905a.m10301a();
        }
    }

    /* renamed from: a */
    public static void m10109a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            f5817a = jSONObject.optInt("splash", 10);
            f5818b = jSONObject.optInt("reward", 10);
            f5819c = jSONObject.optInt("brand", 10);
            int optInt = jSONObject.optInt("other", 10);
            f5820d = optInt;
            if (f5817a < 0) {
                f5817a = 10;
            }
            if (f5818b < 0) {
                f5818b = 10;
            }
            if (f5819c < 0) {
                f5819c = 10;
            }
            if (optInt < 0) {
                f5820d = 10;
            }
            C1935c.m10697b("MediaConfig", "splash=", Integer.valueOf(f5817a), ",reward=", Integer.valueOf(f5818b), ",brand=", Integer.valueOf(f5819c), ",other=", Integer.valueOf(f5820d));
        } catch (Throwable th) {
            C1935c.m10699c("MediaConfig", th.getMessage());
        }
    }

    /* renamed from: a */
    public static void m10108a(InterfaceC1921b interfaceC1921b) {
        f5821e = interfaceC1921b;
    }

    /* renamed from: a */
    public static void m10106a() {
        InterfaceC1921b interfaceC1921b = f5821e;
        if (interfaceC1921b != null) {
            interfaceC1921b.mo10125d();
        }
    }

    /* renamed from: b */
    public static int m10110b() {
        return f5817a;
    }

    /* renamed from: c */
    public static int m10111c() {
        return f5818b;
    }

    /* renamed from: d */
    public static int m10112d() {
        return f5819c;
    }

    /* renamed from: e */
    public static int m10113e() {
        return f5820d;
    }
}
