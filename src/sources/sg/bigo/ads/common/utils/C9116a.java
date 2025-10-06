package sg.bigo.ads.common.utils;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.play.core.splitcompat.SplitCompat;
import sg.bigo.ads.common.p470k.C9080a;

/* renamed from: sg.bigo.ads.common.utils.a */
/* loaded from: classes4.dex */
public final class C9116a {

    /* renamed from: a */
    private static Context f26489a = null;

    /* renamed from: b */
    private static boolean f26490b = true;

    /* renamed from: a */
    public static Drawable m30691a(Context context, int i2) {
        if (context != null) {
            try {
                return m30702d(context, i2);
            } catch (Exception unused) {
                m30695a("Activity context getDrawable failed. the resId is " + Integer.toHexString(i2));
                try {
                    return m30702d(m30697b(context), i2);
                } catch (Exception unused2) {
                    m30695a("Application context getDrawable failed. the resId is " + Integer.toHexString(i2));
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:4:0x001f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.view.View m30692a(android.content.Context r2, int r3, android.view.ViewGroup r4, boolean r5) {
        /*
            if (r2 == 0) goto L1c
            android.view.View r0 = m30698b(r2, r3, r4, r5)     // Catch: java.lang.Exception -> L7
            goto L1d
        L7:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Self context inflateView failed. the resId is "
            r0.<init>(r1)
            java.lang.String r1 = java.lang.Integer.toHexString(r3)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            m30695a(r0)
        L1c:
            r0 = 0
        L1d:
            if (r0 != 0) goto L3d
            android.content.Context r2 = m30697b(r2)     // Catch: java.lang.Exception -> L28
            android.view.View r0 = m30698b(r2, r3, r4, r5)     // Catch: java.lang.Exception -> L28
            goto L3d
        L28:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "Application context inflateView failed. the resId is "
            r2.<init>(r4)
            java.lang.String r3 = java.lang.Integer.toHexString(r3)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            m30695a(r2)
        L3d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.common.utils.C9116a.m30692a(android.content.Context, int, android.view.ViewGroup, boolean):android.view.View");
    }

    /* renamed from: a */
    public static String m30693a(Context context, int i2, Object... objArr) {
        try {
            return m30699b(context, i2, objArr);
        } catch (Exception unused) {
            m30695a("Activity context getString failed. the resId is " + Integer.toHexString(i2));
            try {
                return m30699b(m30697b(context), i2, objArr);
            } catch (Exception unused2) {
                m30695a("Application context getString failed. the resId is " + Integer.toHexString(i2));
                return "";
            }
        }
    }

    /* renamed from: a */
    private static void m30694a(Context context) {
        if (f26490b) {
            f26490b = false;
            try {
                Context applicationContext = context.getApplicationContext();
                f26489a = applicationContext.createPackageContext(applicationContext.getPackageName(), 0);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
    }

    /* renamed from: a */
    private static void m30695a(String str) {
        C9080a.m30532a(0, "BigoAAB", String.valueOf(str));
    }

    /* renamed from: b */
    public static int m30696b(Context context, int i2) {
        try {
            return m30703e(context, i2);
        } catch (Exception unused) {
            m30695a("Activity context getDimensionPixelSize failed. the resId is " + Integer.toHexString(i2));
            try {
                return m30703e(m30697b(context), i2);
            } catch (Exception unused2) {
                m30695a("Application context getDimensionPixelSize failed. the resId is " + Integer.toHexString(i2));
                return 0;
            }
        }
    }

    /* renamed from: b */
    private static Context m30697b(Context context) {
        m30694a(context);
        Context context2 = f26489a;
        return context2 != null ? context2 : context.getApplicationContext();
    }

    /* renamed from: b */
    private static View m30698b(Context context, int i2, ViewGroup viewGroup, boolean z) {
        try {
            return LayoutInflater.from(context).inflate(i2, viewGroup, z);
        } catch (Exception unused) {
            m30701c(context);
            return LayoutInflater.from(context).inflate(i2, viewGroup, z);
        }
    }

    /* renamed from: b */
    private static String m30699b(Context context, int i2, Object... objArr) {
        if (objArr != null) {
            try {
                if (objArr.length > 0) {
                    return context.getString(i2, objArr);
                }
            } catch (Exception unused) {
                m30701c(context);
                return (objArr == null || objArr.length <= 0) ? context.getString(i2) : context.getString(i2, objArr);
            }
        }
        return context.getString(i2);
    }

    /* renamed from: c */
    public static int m30700c(Context context, int i2) {
        try {
            return m30704f(context, i2);
        } catch (Exception unused) {
            m30695a("Activity context getColor failed. the resId is " + Integer.toHexString(i2));
            try {
                return m30704f(m30697b(context), i2);
            } catch (Exception unused2) {
                m30695a("Application context getColor failed. the resId is " + Integer.toHexString(i2));
                return 0;
            }
        }
    }

    /* renamed from: c */
    private static void m30701c(Context context) {
        try {
            SplitCompat.install(context);
        } catch (Throwable unused) {
            m30695a("SplitCompact not found.");
        }
    }

    /* renamed from: d */
    private static Drawable m30702d(Context context, int i2) {
        try {
            return context.getResources().getDrawable(i2);
        } catch (Exception unused) {
            m30701c(context);
            return context.getResources().getDrawable(i2);
        }
    }

    /* renamed from: e */
    private static int m30703e(Context context, int i2) {
        try {
            return context.getResources().getDimensionPixelSize(i2);
        } catch (Exception unused) {
            m30701c(context);
            return context.getResources().getDimensionPixelSize(i2);
        }
    }

    /* renamed from: f */
    private static int m30704f(Context context, int i2) {
        try {
            return context.getResources().getColor(i2);
        } catch (Exception unused) {
            m30701c(context);
            return context.getResources().getColor(i2);
        }
    }
}
