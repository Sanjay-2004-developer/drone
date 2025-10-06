package com.apm.insight.p020l;

import android.os.Build;
import android.text.TextUtils;
import com.apm.insight.p019k.C0803e;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.apm.insight.l.d */
/* loaded from: classes.dex */
public class C0815d {

    /* renamed from: a */
    private static boolean f1326a = false;

    /* renamed from: b */
    private static int f1327b = -1;

    /* renamed from: c */
    private static final Pattern f1328c = Pattern.compile("^0-([\\d]+)$");

    /* renamed from: a */
    public static String m1644a() {
        return m1646b("ro.build.version.emui");
    }

    /* renamed from: a */
    public static boolean m1645a(String str) {
        if (TextUtils.isEmpty(str)) {
            str = m1644a();
        }
        if (TextUtils.isEmpty(str) || !str.toLowerCase(Locale.getDefault()).startsWith("emotionui")) {
            return m1647b();
        }
        return true;
    }

    /* renamed from: b */
    private static String m1646b(String str) {
        BufferedReader bufferedReader;
        String str2 = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop " + str).getInputStream()), 1024);
        } catch (Throwable unused) {
            bufferedReader = null;
        }
        try {
            str2 = bufferedReader.readLine();
            bufferedReader.close();
            C0822k.m1698a(bufferedReader);
            return str2;
        } catch (Throwable unused2) {
            C0822k.m1698a(bufferedReader);
            return str2;
        }
    }

    /* renamed from: b */
    public static boolean m1647b() {
        try {
            if (TextUtils.isEmpty(Build.BRAND) || !Build.BRAND.toLowerCase(Locale.getDefault()).startsWith("huawei")) {
                if (TextUtils.isEmpty(Build.MANUFACTURER)) {
                    return false;
                }
                if (!Build.MANUFACTURER.toLowerCase(Locale.getDefault()).startsWith("huawei")) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: c */
    private static int m1648c(String str) {
        BufferedReader bufferedReader;
        String readLine;
        BufferedReader bufferedReader2 = null;
        try {
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(str)));
                try {
                    readLine = bufferedReader.readLine();
                } catch (Throwable unused) {
                    bufferedReader2 = bufferedReader;
                    if (bufferedReader2 == null) {
                        return -1;
                    }
                    bufferedReader2.close();
                    return -1;
                }
            } catch (Throwable unused2) {
            }
            if (readLine == null) {
                bufferedReader.close();
                return -1;
            }
            int m1650d = m1650d(readLine);
            try {
                bufferedReader.close();
            } catch (IOException unused3) {
            }
            return m1650d;
        } catch (IOException unused4) {
            return -1;
        }
    }

    /* renamed from: c */
    public static boolean m1649c() {
        if (!f1326a) {
            try {
                if (Class.forName("miui.os.Build") != null) {
                    C0803e.f1273a = true;
                    f1326a = true;
                    return C0803e.f1273a;
                }
            } catch (Exception unused) {
            }
            f1326a = true;
        }
        return C0803e.f1273a;
    }

    /* renamed from: d */
    private static int m1650d(String str) {
        Matcher matcher = f1328c.matcher(str);
        if (matcher.matches()) {
            try {
                return Integer.parseInt(matcher.group(1)) + 1;
            } catch (NumberFormatException unused) {
            }
        }
        return -1;
    }

    /* renamed from: d */
    public static boolean m1651d() {
        return Build.DISPLAY.contains("Flyme") || Build.USER.equals("flyme");
    }

    /* renamed from: e */
    public static int m1652e() {
        int i2 = f1327b;
        if (i2 > 0) {
            return i2;
        }
        int m1648c = m1648c("/sys/devices/system/cpu/possible");
        if (m1648c <= 0) {
            m1648c = m1648c("/sys/devices/system/cpu/present");
        }
        if (m1648c <= 0) {
            m1648c = m1653e("/sys/devices/system/cpu/");
        }
        if (m1648c <= 0) {
            m1648c = Runtime.getRuntime().availableProcessors();
        }
        if (m1648c <= 0) {
            m1648c = 1;
        }
        f1327b = m1648c;
        return m1648c;
    }

    /* renamed from: e */
    private static int m1653e(String str) {
        try {
            File[] listFiles = new File(str).listFiles(new FilenameFilter() { // from class: com.apm.insight.l.d.1

                /* renamed from: a */
                private final Pattern f1329a = Pattern.compile("^cpu[\\d]+$");

                @Override // java.io.FilenameFilter
                public boolean accept(File file, String str2) {
                    return this.f1329a.matcher(str2).matches();
                }
            });
            if (listFiles == null || listFiles.length <= 0) {
                return -1;
            }
            return listFiles.length;
        } catch (Throwable unused) {
            return -1;
        }
    }
}
