package com.bytedance.sdk.component.utils;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import java.lang.reflect.Method;
import java.util.List;

/* compiled from: ProcessUtil.java */
/* renamed from: com.bytedance.sdk.component.utils.q */
/* loaded from: classes2.dex */
public class C2533q {

    /* renamed from: a */
    private static String f8726a;

    /* renamed from: a */
    public static boolean m13517a(Context context) {
        if (context == null || context.getApplicationContext() == null) {
            return false;
        }
        return TextUtils.equals(context.getApplicationContext().getPackageName(), m13519b(context));
    }

    /* renamed from: b */
    public static String m13519b(Context context) {
        if (!TextUtils.isEmpty(f8726a)) {
            return f8726a;
        }
        String m13516a = m13516a();
        f8726a = m13516a;
        if (!TextUtils.isEmpty(m13516a)) {
            return f8726a;
        }
        String m13518b = m13518b();
        f8726a = m13518b;
        if (!TextUtils.isEmpty(m13518b)) {
            return f8726a;
        }
        String m13520c = m13520c(context);
        f8726a = m13520c;
        return m13520c;
    }

    /* renamed from: a */
    private static String m13516a() {
        if (Build.VERSION.SDK_INT < 28) {
            return null;
        }
        try {
            return Application.getProcessName();
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    private static String m13518b() {
        try {
            Method declaredMethod = Class.forName("android.app.ActivityThread", false, Application.class.getClassLoader()).getDeclaredMethod("currentProcessName", new Class[0]);
            declaredMethod.setAccessible(true);
            Object invoke = declaredMethod.invoke(null, new Object[0]);
            if (invoke instanceof String) {
                return (String) invoke;
            }
            return null;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* renamed from: c */
    private static String m13520c(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        if (context == null) {
            return null;
        }
        int myPid = Process.myPid();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.pid == myPid) {
                    return runningAppProcessInfo.processName;
                }
            }
        }
        return null;
    }
}
