package com.apm.insight.p020l;

import com.apm.insight.C0790i;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.runtime.C0845a;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/* renamed from: com.apm.insight.l.f */
/* loaded from: classes.dex */
public class C0817f {
    /* renamed from: a */
    public static File m1654a(String str, int i2, int i3) {
        File file = new File(C0826o.m1733a(C0790i.m1486g(), str), "logcat.txt");
        if (file.exists() && file.length() > 0) {
            return file;
        }
        file.getParentFile().mkdirs();
        try {
            file.createNewFile();
        } catch (IOException unused) {
        }
        NativeImpl.m1845a(file.getAbsolutePath(), String.valueOf(i2), String.valueOf(i3));
        return file;
    }

    /* renamed from: a */
    public static void m1655a() {
        try {
            m1654a(C0790i.m1485f(), C0790i.m1488i().getLogcatDumpCount(), C0790i.m1488i().getLogcatLevel());
            if (C0790i.m1500u()) {
                m1656b();
                m1658d();
                m1657c();
                m1659e();
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public static File m1656b() {
        File file = new File(C0826o.m1748e(C0790i.m1486g()), "maps.txt");
        if (file.exists()) {
            return file;
        }
        file.getParentFile().mkdirs();
        try {
            file.createNewFile();
        } catch (IOException unused) {
        }
        NativeImpl.m1862f(file.getAbsolutePath());
        return file;
    }

    /* renamed from: c */
    public static File m1657c() {
        File file = new File(C0826o.m1748e(C0790i.m1486g()), "meminfo.txt");
        if (file.exists()) {
            return file;
        }
        file.getParentFile().mkdirs();
        try {
            file.createNewFile();
        } catch (IOException unused) {
        }
        NativeImpl.m1857d(file.getAbsolutePath());
        return file;
    }

    /* renamed from: d */
    public static File m1658d() {
        File file = new File(C0826o.m1748e(C0790i.m1486g()), "fds.txt");
        if (file.exists()) {
            return file;
        }
        file.getParentFile().mkdirs();
        try {
            file.createNewFile();
        } catch (IOException unused) {
        }
        NativeImpl.m1859e(file.getAbsolutePath());
        return file;
    }

    /* renamed from: e */
    public static File m1659e() {
        File file = new File(C0826o.m1748e(C0790i.m1486g()), "threads.txt");
        if (file.exists()) {
            return file;
        }
        file.getParentFile().mkdirs();
        try {
            file.createNewFile();
        } catch (IOException unused) {
        }
        NativeImpl.m1863g(file.getAbsolutePath());
        return file;
    }

    /* renamed from: f */
    public static File m1660f() {
        BufferedWriter bufferedWriter;
        File file = new File(C0826o.m1748e(C0790i.m1486g()), "anr_trace.txt");
        if (file.exists() || !C0845a.m1948f()) {
            return file;
        }
        File file2 = new File("/data/anr/traces.txt");
        if (!file2.exists()) {
            return file;
        }
        BufferedReader bufferedReader = null;
        try {
            file.getParentFile().mkdirs();
            BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file2));
            try {
                bufferedWriter = new BufferedWriter(new FileWriter(file));
                int i2 = 0;
                do {
                    try {
                        String readLine = bufferedReader2.readLine();
                        if (readLine == null) {
                            break;
                        }
                        bufferedWriter.write(readLine);
                        bufferedWriter.write(10);
                        i2 += readLine.length();
                    } catch (IOException unused) {
                        bufferedReader = bufferedReader2;
                        C0822k.m1698a(bufferedReader);
                        C0822k.m1698a(bufferedWriter);
                        return file;
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader2;
                        C0822k.m1698a(bufferedReader);
                        C0822k.m1698a(bufferedWriter);
                        throw th;
                    }
                } while (i2 < 1048576);
                C0822k.m1698a(bufferedReader2);
            } catch (IOException unused2) {
                bufferedWriter = null;
            } catch (Throwable th2) {
                th = th2;
                bufferedWriter = null;
            }
        } catch (IOException unused3) {
            bufferedWriter = null;
        } catch (Throwable th3) {
            th = th3;
            bufferedWriter = null;
        }
        C0822k.m1698a(bufferedWriter);
        return file;
    }
}
