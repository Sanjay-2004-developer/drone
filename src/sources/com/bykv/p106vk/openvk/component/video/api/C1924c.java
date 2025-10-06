package com.bykv.p106vk.openvk.component.video.api;

import android.content.Context;
import android.text.TextUtils;
import androidx.work.WorkRequest;
import com.bytedance.sdk.component.p173b.p174a.AbstractC2340k;
import java.io.File;
import java.util.concurrent.TimeUnit;

/* compiled from: VideoConfig.java */
/* renamed from: com.bykv.vk.openvk.component.video.api.c */
/* loaded from: classes.dex */
public class C1924c {

    /* renamed from: a */
    public static boolean f6140a = false;

    /* renamed from: b */
    private static Context f6141b = null;

    /* renamed from: c */
    private static String f6142c = null;

    /* renamed from: d */
    private static boolean f6143d = false;

    /* renamed from: e */
    private static AbstractC2340k f6144e = null;

    /* renamed from: f */
    private static int f6145f = 1;

    /* renamed from: a */
    public static Context m10523a() {
        return f6141b;
    }

    /* renamed from: b */
    public static String m10528b() {
        if (TextUtils.isEmpty(f6142c)) {
            try {
                File file = new File(m10523a().getFilesDir(), "ttad_dir");
                if (!file.exists()) {
                    file.mkdirs();
                }
                f6142c = file.getAbsolutePath();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return f6142c;
    }

    /* renamed from: a */
    public static void m10525a(Context context, String str) {
        f6141b = context;
        f6142c = str;
    }

    /* renamed from: c */
    public static boolean m10529c() {
        return f6143d;
    }

    /* renamed from: a */
    public static void m10527a(boolean z) {
        f6143d = z;
    }

    /* renamed from: d */
    public static AbstractC2340k m10530d() {
        if (f6144e == null) {
            f6144e = new AbstractC2340k.a("v_config").m12433a(WorkRequest.MIN_BACKOFF_MILLIS, TimeUnit.MILLISECONDS).m12438b(WorkRequest.MIN_BACKOFF_MILLIS, TimeUnit.MILLISECONDS).m12439c(WorkRequest.MIN_BACKOFF_MILLIS, TimeUnit.MILLISECONDS).m12437a();
        }
        return f6144e;
    }

    /* renamed from: a */
    public static void m10526a(AbstractC2340k abstractC2340k) {
        f6144e = abstractC2340k;
    }

    /* renamed from: e */
    public static boolean m10531e() {
        return f6140a;
    }

    /* renamed from: a */
    public static void m10524a(int i2) {
        f6145f = i2;
    }

    /* renamed from: f */
    public static int m10532f() {
        return f6145f;
    }
}
