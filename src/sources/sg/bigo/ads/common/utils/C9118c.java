package sg.bigo.ads.common.utils;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import sg.bigo.ads.common.p476n.C9107a;

/* renamed from: sg.bigo.ads.common.utils.c */
/* loaded from: classes4.dex */
public final class C9118c {

    /* renamed from: a */
    private static byte f26491a;

    /* renamed from: b */
    private static C9107a f26492b;

    /* renamed from: a */
    public static String m30706a() {
        try {
            return TimeZone.getDefault().getDisplayName(false, 0, Locale.ENGLISH);
        } catch (AssertionError unused) {
            return "";
        }
    }

    /* renamed from: a */
    public static synchronized String m30707a(Context context) {
        synchronized (C9118c.class) {
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                if (TextUtils.isEmpty(packageInfo.versionName)) {
                    return "";
                }
                return packageInfo.versionName;
            } catch (Exception unused) {
                return "";
            }
        }
    }

    /* renamed from: a */
    public static boolean m30708a(Context context, String str) {
        if (f26491a == 0) {
            if (Build.VERSION.SDK_INT < 30 || (!C9132q.m30789a((CharSequence) str) && context.checkSelfPermission(str) == 0)) {
                f26491a = (byte) 1;
            } else {
                f26491a = (byte) -1;
            }
        }
        return f26491a == 1;
    }

    /* renamed from: b */
    public static synchronized int m30709b(Context context) {
        int i2;
        synchronized (C9118c.class) {
            try {
                i2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
            } catch (Exception unused) {
                return 0;
            }
        }
        return i2;
    }

    /* renamed from: b */
    public static void m30710b(Context context, String str) {
        if (m30708a(context, str)) {
            return;
        }
        f26492b = new C9107a(context);
    }

    /* renamed from: c */
    public static boolean m30711c(Context context, String str) {
        return context.checkPermission(str, Process.myPid(), Process.myUid()) == 0;
    }

    /* renamed from: d */
    public static int m30712d(Context context, String str) {
        if (context == null || str == null) {
            return -1;
        }
        C9107a c9107a = f26492b;
        if (c9107a != null && !c9107a.f26471b.contains(str)) {
            if (!f26492b.f26470a.contains("android.intent.action.MAIN")) {
                return -1;
            }
            List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(new Intent("android.intent.action.MAIN"), 0);
            if (queryIntentActivities != null) {
                Iterator<ResolveInfo> it = queryIntentActivities.iterator();
                while (it.hasNext()) {
                    if (str.equalsIgnoreCase(it.next().activityInfo.packageName)) {
                        return 1;
                    }
                }
            }
        }
        try {
            return context.getPackageManager().getPackageInfo(str, 256) != null ? 1 : -1;
        } catch (PackageManager.NameNotFoundException | Exception unused) {
            return 0;
        }
    }

    /* renamed from: e */
    public static long m30713e(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        try {
            return context.getPackageManager().getPackageInfo(str, 0).firstInstallTime;
        } catch (PackageManager.NameNotFoundException unused) {
            return 0L;
        }
    }

    /* renamed from: f */
    public static long m30714f(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        try {
            return context.getPackageManager().getPackageInfo(str, 0).lastUpdateTime;
        } catch (PackageManager.NameNotFoundException unused) {
            return 0L;
        }
    }

    /* renamed from: g */
    public static PackageInfo m30715g(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 128);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: h */
    public static String m30716h(Context context, String str) {
        String str2;
        if (context == null || TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            str2 = Build.VERSION.SDK_INT >= 30 ? context.getPackageManager().getInstallSourceInfo(str).getInstallingPackageName() : context.getPackageManager().getInstallerPackageName(str);
        } catch (Exception unused) {
            str2 = "";
        }
        return str2 == null ? "" : str2;
    }

    /* renamed from: i */
    public static boolean m30717i(Context context, String str) {
        try {
            ((ClipboardManager) context.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("Label", str));
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
