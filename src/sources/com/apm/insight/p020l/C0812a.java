package com.apm.insight.p020l;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Debug;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import com.apm.insight.entity.C0772a;
import com.apm.insight.p008b.C0755f;
import com.apm.insight.runtime.p021a.C0847b;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.util.List;
import org.json.JSONObject;

/* renamed from: com.apm.insight.l.a */
/* loaded from: classes.dex */
public final class C0812a {

    /* renamed from: a */
    private static String f1319a = null;

    /* renamed from: b */
    private static Class<?> f1320b = null;

    /* renamed from: c */
    private static Field f1321c = null;

    /* renamed from: d */
    private static Field f1322d = null;

    /* renamed from: e */
    private static boolean f1323e = false;

    /* renamed from: a */
    private static long m1622a(int i2) {
        if (i2 < 0) {
            return 0L;
        }
        return i2 * 1024;
    }

    /* renamed from: a */
    public static ActivityManager.ProcessErrorStateInfo m1623a(Context context, int i2) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null) {
            return null;
        }
        int myPid = Process.myPid();
        int i3 = 0;
        while (i3 < i2) {
            List<ActivityManager.ProcessErrorStateInfo> processesInErrorState = activityManager.getProcessesInErrorState();
            if (processesInErrorState != null) {
                for (ActivityManager.ProcessErrorStateInfo processErrorStateInfo : processesInErrorState) {
                    if (processErrorStateInfo.pid == myPid && processErrorStateInfo.condition == 2) {
                        return processErrorStateInfo;
                    }
                }
            }
            i3++;
            if (i2 == i3 || C0755f.m1206a()) {
                break;
            }
            SystemClock.sleep(200L);
        }
        return null;
    }

    /* renamed from: a */
    private static String m1624a() {
        BufferedReader bufferedReader;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream("/proc/" + Process.myPid() + "/cmdline"), "iso-8859-1"));
        } catch (Throwable unused) {
            bufferedReader = null;
        }
        try {
            StringBuilder sb = new StringBuilder();
            while (true) {
                int read = bufferedReader.read();
                if (read <= 0) {
                    String sb2 = sb.toString();
                    C0822k.m1698a(bufferedReader);
                    return sb2;
                }
                sb.append((char) read);
            }
        } catch (Throwable unused2) {
            C0822k.m1698a(bufferedReader);
            return null;
        }
    }

    /* renamed from: a */
    public static void m1625a(Context context, JSONObject jSONObject) {
        try {
            m1627a(jSONObject);
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null) {
                m1630b(jSONObject, activityManager);
            }
            m1628a(jSONObject, activityManager);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static void m1626a(String str) {
        f1319a = str;
    }

    /* renamed from: a */
    private static void m1627a(JSONObject jSONObject) {
        Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
        Debug.getMemoryInfo(memoryInfo);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("dalvikPrivateDirty", m1622a(memoryInfo.dalvikPrivateDirty));
        jSONObject2.put("dalvikPss", m1622a(memoryInfo.dalvikPss));
        jSONObject2.put("dalvikSharedDirty", m1622a(memoryInfo.dalvikSharedDirty));
        jSONObject2.put("nativePrivateDirty", m1622a(memoryInfo.nativePrivateDirty));
        jSONObject2.put("nativePss", m1622a(memoryInfo.nativePss));
        jSONObject2.put("nativeSharedDirty", m1622a(memoryInfo.nativeSharedDirty));
        jSONObject2.put("otherPrivateDirty", m1622a(memoryInfo.otherPrivateDirty));
        jSONObject2.put("otherPss", m1622a(memoryInfo.otherPss));
        jSONObject2.put("otherSharedDirty", memoryInfo.otherSharedDirty);
        if (Build.VERSION.SDK_INT >= 23) {
            try {
                String memoryStat = memoryInfo.getMemoryStat("summary.graphics");
                if (!TextUtils.isEmpty(memoryStat)) {
                    jSONObject2.put("summary.graphics", m1622a(Integer.parseInt(memoryStat)));
                }
            } catch (Throwable unused) {
            }
        }
        jSONObject2.put("totalPrivateClean", C0814c.m1638a(memoryInfo));
        jSONObject2.put("totalPrivateDirty", memoryInfo.getTotalPrivateDirty());
        jSONObject2.put("totalPss", m1622a(memoryInfo.getTotalPss()));
        jSONObject2.put("totalSharedClean", C0814c.m1639b(memoryInfo));
        jSONObject2.put("totalSharedDirty", m1622a(memoryInfo.getTotalSharedDirty()));
        jSONObject2.put("totalSwappablePss", m1622a(C0814c.m1640c(memoryInfo)));
        jSONObject.put("memory_info", jSONObject2);
    }

    /* renamed from: a */
    private static void m1628a(JSONObject jSONObject, ActivityManager activityManager) {
        JSONObject jSONObject2 = new JSONObject();
        C0772a.m1311a(jSONObject, "filters", "native_heap_leak", String.valueOf(Debug.getNativeHeapAllocatedSize() > 209715200));
        jSONObject2.put("native_heap_size", Debug.getNativeHeapSize());
        jSONObject2.put("native_heap_alloc_size", Debug.getNativeHeapAllocatedSize());
        jSONObject2.put("native_heap_free_size", Debug.getNativeHeapFreeSize());
        Runtime runtime = Runtime.getRuntime();
        long maxMemory = runtime.maxMemory();
        long freeMemory = runtime.freeMemory();
        long j2 = runtime.totalMemory();
        jSONObject2.put("max_memory", maxMemory);
        jSONObject2.put("free_memory", freeMemory);
        jSONObject2.put("total_memory", j2);
        C0772a.m1311a(jSONObject, "filters", "java_heap_leak", String.valueOf(((float) (j2 - freeMemory)) > ((float) maxMemory) * 0.95f));
        if (activityManager != null) {
            jSONObject2.put("memory_class", activityManager.getMemoryClass());
            jSONObject2.put("large_memory_class", activityManager.getLargeMemoryClass());
        }
        jSONObject.put("app_memory_info", jSONObject2);
    }

    /* renamed from: a */
    public static boolean m1629a(Context context) {
        return context == null ? C0847b.m1979d().m2006f() : C0847b.m1979d().m2006f() || m1635f(context);
    }

    /* renamed from: b */
    private static void m1630b(JSONObject jSONObject, ActivityManager activityManager) {
        JSONObject jSONObject2 = new JSONObject();
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        jSONObject2.put("availMem", memoryInfo.availMem);
        jSONObject2.put("lowMemory", memoryInfo.lowMemory);
        jSONObject2.put("threshold", memoryInfo.threshold);
        jSONObject2.put("totalMem", C0825n.m1729a(memoryInfo));
        jSONObject.put("sys_memory_info", jSONObject2);
    }

    /* renamed from: b */
    public static boolean m1631b(Context context) {
        String m1632c = m1632c(context);
        if (m1632c != null && m1632c.contains(":")) {
            return false;
        }
        if (m1632c == null || !m1632c.equals(context.getPackageName())) {
            return m1632c != null && m1632c.equals(context.getApplicationInfo().processName);
        }
        return true;
    }

    /* renamed from: c */
    public static String m1632c(Context context) {
        if (!TextUtils.isEmpty(f1319a)) {
            return f1319a;
        }
        try {
            int myPid = Process.myPid();
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null) {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : activityManager.getRunningAppProcesses()) {
                    if (runningAppProcessInfo.pid == myPid) {
                        String str = runningAppProcessInfo.processName;
                        f1319a = str;
                        return str;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        String m1624a = m1624a();
        f1319a = m1624a;
        return m1624a == null ? "" : m1624a;
    }

    /* renamed from: d */
    public static String m1633d(Context context) {
        Class<?> m1636g = m1636g(context);
        if (f1321c == null && m1636g != null) {
            try {
                f1321c = m1636g.getDeclaredField("VERSION_NAME");
            } catch (NoSuchFieldException unused) {
            }
        }
        Field field = f1321c;
        if (field == null) {
            return "";
        }
        try {
            return String.valueOf(field.get(null));
        } catch (Throwable unused2) {
            return "";
        }
    }

    /* renamed from: e */
    public static int m1634e(Context context) {
        Class<?> m1636g = m1636g(context);
        if (f1322d == null && m1636g != null) {
            try {
                f1322d = m1636g.getDeclaredField("VERSION_CODE");
            } catch (NoSuchFieldException unused) {
            }
        }
        Field field = f1322d;
        if (field == null) {
            return -1;
        }
        try {
            return ((Integer) field.get(null)).intValue();
        } catch (Throwable unused2) {
            return -1;
        }
    }

    /* renamed from: f */
    private static boolean m1635f(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        String packageName = context.getPackageName();
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                    if (runningAppProcessInfo.importance == 100) {
                        return packageName.equals(runningAppProcessInfo.pkgList[0]);
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* renamed from: g */
    private static Class<?> m1636g(Context context) {
        if (f1320b == null && !f1323e) {
            try {
                f1320b = Class.forName(context.getPackageName() + ".BuildConfig");
            } catch (ClassNotFoundException unused) {
            }
            f1323e = true;
        }
        return f1320b;
    }
}
