package com.bykv.vk.openvk.component.video.api;

import android.content.Context;
import android.text.TextUtils;
import androidx.work.WorkRequest;
import com.bytedance.sdk.component.b.a.k;
import java.io.File;
import java.util.concurrent.TimeUnit;

/* compiled from: VideoConfig.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f1679a = false;

    /* renamed from: b, reason: collision with root package name */
    private static Context f1680b = null;

    /* renamed from: c, reason: collision with root package name */
    private static String f1681c = null;

    /* renamed from: d, reason: collision with root package name */
    private static boolean f1682d = false;

    /* renamed from: e, reason: collision with root package name */
    private static k f1683e = null;

    /* renamed from: f, reason: collision with root package name */
    private static int f1684f = 1;

    public static Context a() {
        return f1680b;
    }

    public static String b() {
        if (TextUtils.isEmpty(f1681c)) {
            try {
                File file = new File(a().getFilesDir(), "ttad_dir");
                if (!file.exists()) {
                    file.mkdirs();
                }
                f1681c = file.getAbsolutePath();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return f1681c;
    }

    public static void a(Context context, String str) {
        f1680b = context;
        f1681c = str;
    }

    public static boolean c() {
        return f1682d;
    }

    public static void a(boolean z) {
        f1682d = z;
    }

    public static k d() {
        if (f1683e == null) {
            f1683e = new k.a("v_config").a(WorkRequest.MIN_BACKOFF_MILLIS, TimeUnit.MILLISECONDS).b(WorkRequest.MIN_BACKOFF_MILLIS, TimeUnit.MILLISECONDS).c(WorkRequest.MIN_BACKOFF_MILLIS, TimeUnit.MILLISECONDS).a();
        }
        return f1683e;
    }

    public static void a(k kVar) {
        f1683e = kVar;
    }

    public static boolean e() {
        return f1679a;
    }

    public static void a(int i2) {
        f1684f = i2;
    }

    public static int f() {
        return f1684f;
    }
}
