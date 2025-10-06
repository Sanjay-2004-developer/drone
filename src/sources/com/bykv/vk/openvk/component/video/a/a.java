package com.bykv.vk.openvk.component.video.a;

import android.content.Context;
import android.os.Build;
import com.bykv.vk.openvk.component.video.api.a.b;
import com.bykv.vk.openvk.component.video.api.f.c;
import org.json.JSONObject;

/* compiled from: MediaConfig.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public static int f1374a = 10;

    /* renamed from: b, reason: collision with root package name */
    public static int f1375b = 10;

    /* renamed from: c, reason: collision with root package name */
    public static int f1376c = 10;

    /* renamed from: d, reason: collision with root package name */
    public static int f1377d = 10;

    /* renamed from: e, reason: collision with root package name */
    private static b f1378e;

    public static void a(Context context) {
        com.bykv.vk.openvk.component.video.api.f.a.a(context);
        if (Build.VERSION.SDK_INT < 23) {
            com.bykv.vk.openvk.component.video.a.b.f.a.a();
        }
    }

    public static void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            f1374a = jSONObject.optInt("splash", 10);
            f1375b = jSONObject.optInt("reward", 10);
            f1376c = jSONObject.optInt("brand", 10);
            int optInt = jSONObject.optInt("other", 10);
            f1377d = optInt;
            if (f1374a < 0) {
                f1374a = 10;
            }
            if (f1375b < 0) {
                f1375b = 10;
            }
            if (f1376c < 0) {
                f1376c = 10;
            }
            if (optInt < 0) {
                f1377d = 10;
            }
            c.b("MediaConfig", "splash=", Integer.valueOf(f1374a), ",reward=", Integer.valueOf(f1375b), ",brand=", Integer.valueOf(f1376c), ",other=", Integer.valueOf(f1377d));
        } catch (Throwable th) {
            c.c("MediaConfig", th.getMessage());
        }
    }

    public static void a(b bVar) {
        f1378e = bVar;
    }

    public static void a() {
        b bVar = f1378e;
        if (bVar != null) {
            bVar.d();
        }
    }

    public static int b() {
        return f1374a;
    }

    public static int c() {
        return f1375b;
    }

    public static int d() {
        return f1376c;
    }

    public static int e() {
        return f1377d;
    }
}
