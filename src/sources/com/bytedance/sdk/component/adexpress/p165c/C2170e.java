package com.bytedance.sdk.component.adexpress.p165c;

import android.content.Context;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.bytedance.sdk.component.adexpress.p160a.p161a.C2135a;
import java.util.Locale;

/* compiled from: ScreenUtils.java */
/* renamed from: com.bytedance.sdk.component.adexpress.c.e */
/* loaded from: classes2.dex */
public class C2170e {

    /* renamed from: a */
    private static boolean f7066a;

    /* renamed from: a */
    public static int m11559a(float f2, float f3, float f4, float f5) {
        return (((int) ((f2 * 255.0f) + 0.5f)) << 24) | (((int) ((f3 * 255.0f) + 0.5f)) << 16) | (((int) ((f4 * 255.0f) + 0.5f)) << 8) | ((int) ((f5 * 255.0f) + 0.5f));
    }

    /* renamed from: a */
    public static float m11558a(Context context, float f2) {
        if (context == null) {
            context = C2135a.m11206a().m11212c().mo11220b();
        }
        return (f2 * m11565d(context)) + 0.5f;
    }

    /* renamed from: b */
    public static int m11562b(Context context, float f2) {
        if (context == null) {
            context = C2135a.m11206a().m11212c().mo11220b();
        }
        float m11565d = m11565d(context);
        if (m11565d <= 0.0f) {
            m11565d = 1.0f;
        }
        return (int) ((f2 / m11565d) + 0.5f);
    }

    /* renamed from: c */
    public static float m11563c(Context context, float f2) {
        if (context == null) {
            context = C2135a.m11206a().m11212c().mo11220b();
        }
        return f2 * m11565d(context);
    }

    /* renamed from: d */
    private static float m11565d(Context context) {
        try {
            if (f7066a) {
                context.getClassLoader().loadClass("android.util.DisplayMetrics").getDeclaredMethod("getDeviceDensity", new Class[0]).setAccessible(true);
                return ((Integer) r1.invoke(r0, new Object[0])).intValue() / 160.0f;
            }
        } catch (Exception unused) {
        }
        return context.getResources().getDisplayMetrics().density;
    }

    /* renamed from: a */
    public static int m11560a(Context context) {
        if (context == null) {
            context = C2135a.m11206a().m11212c().mo11220b();
        }
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    /* renamed from: b */
    public static int m11561b(Context context) {
        if (context == null) {
            context = C2135a.m11206a().m11212c().mo11220b();
        }
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getRealMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    /* renamed from: c */
    public static String m11564c(Context context) {
        Locale locale;
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                locale = context.getResources().getConfiguration().getLocales().get(0);
            } else {
                locale = Locale.getDefault();
            }
            return locale.getLanguage();
        } catch (Throwable unused) {
            return "";
        }
    }
}
