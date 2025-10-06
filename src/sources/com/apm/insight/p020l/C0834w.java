package com.apm.insight.p020l;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import com.apm.insight.C0790i;
import java.io.File;
import org.json.JSONObject;

/* renamed from: com.apm.insight.l.w */
/* loaded from: classes.dex */
public class C0834w {
    /* renamed from: a */
    public static long m1829a(File file) {
        try {
            return new StatFs(file.getPath()).getTotalBytes();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    /* renamed from: a */
    public static JSONObject m1830a(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("inner_free", m1832b());
            jSONObject.put("inner_total", m1834c());
            jSONObject.put("sdcard_free", m1837f());
            jSONObject.put("sdcard_total", m1838g());
            jSONObject.put("inner_free_real", m1835d());
            jSONObject.put("inner_total_real", m1836e());
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    /* renamed from: a */
    public static boolean m1831a() {
        return "mounted".equals(Environment.getExternalStorageState());
    }

    /* renamed from: b */
    private static long m1832b() {
        try {
            return m1833b(Environment.getRootDirectory());
        } catch (Throwable unused) {
            return 0L;
        }
    }

    /* renamed from: b */
    public static long m1833b(File file) {
        try {
            return new StatFs(file.getPath()).getFreeBytes();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    /* renamed from: c */
    private static long m1834c() {
        try {
            return m1829a(Environment.getRootDirectory());
        } catch (Throwable unused) {
            return 0L;
        }
    }

    /* renamed from: d */
    private static long m1835d() {
        try {
            return m1833b(C0790i.m1486g().getFilesDir());
        } catch (Throwable unused) {
            return 0L;
        }
    }

    /* renamed from: e */
    private static long m1836e() {
        try {
            return m1829a(C0790i.m1486g().getFilesDir());
        } catch (Throwable unused) {
            return 0L;
        }
    }

    /* renamed from: f */
    private static long m1837f() {
        try {
            if (m1831a()) {
                return Environment.getExternalStorageDirectory().getFreeSpace();
            }
            return 0L;
        } catch (Throwable unused) {
            return 0L;
        }
    }

    /* renamed from: g */
    private static long m1838g() {
        try {
            if (m1831a()) {
                return Environment.getExternalStorageDirectory().getTotalSpace();
            }
            return 0L;
        } catch (Throwable unused) {
            return 0L;
        }
    }
}
