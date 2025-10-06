package com.apm.insight.p008b;

import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.Printer;
import com.apm.insight.C0790i;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.apm.insight.b.j */
/* loaded from: classes.dex */
public final class C0759j {

    /* renamed from: a */
    private static int f1086a = 5;

    /* renamed from: b */
    private static b f1087b;

    /* renamed from: c */
    private static a f1088c;

    /* renamed from: d */
    private static boolean f1089d;

    /* renamed from: e */
    private static Printer f1090e;

    /* renamed from: com.apm.insight.b.j$a */
    public interface a {
        /* renamed from: a */
        void m1253a(long j2);
    }

    /* renamed from: com.apm.insight.b.j$b */
    static class b implements Printer {

        /* renamed from: a */
        List<Printer> f1091a = new ArrayList();

        /* renamed from: b */
        List<Printer> f1092b = new ArrayList();

        /* renamed from: c */
        List<Printer> f1093c = new ArrayList();

        /* renamed from: d */
        boolean f1094d = false;

        /* renamed from: e */
        boolean f1095e = false;

        b() {
        }

        @Override // android.util.Printer
        public void println(String str) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            long currentTimeMillis = C0759j.f1088c != null ? System.currentTimeMillis() : 0L;
            if (str.charAt(0) == '>' && this.f1095e) {
                for (Printer printer : this.f1093c) {
                    if (!this.f1091a.contains(printer)) {
                        this.f1091a.add(printer);
                    }
                }
                this.f1093c.clear();
                this.f1095e = false;
            }
            if (this.f1091a.size() > C0759j.f1086a) {
                Log.e("LooperPrinterUtils", "wrapper contains too many printer,please check if the useless printer have been removed");
            }
            for (Printer printer2 : this.f1091a) {
                if (printer2 != null) {
                    printer2.println(str);
                }
            }
            if (str.charAt(0) == '<' && this.f1094d) {
                for (Printer printer3 : this.f1092b) {
                    this.f1091a.remove(printer3);
                    this.f1093c.remove(printer3);
                }
                this.f1092b.clear();
                this.f1094d = false;
            }
            if (C0759j.f1088c == null || currentTimeMillis <= 0) {
                return;
            }
            C0759j.f1088c.m1253a(System.currentTimeMillis() - currentTimeMillis);
        }
    }

    /* renamed from: a */
    public static void m1248a() {
        if (f1089d) {
            return;
        }
        f1089d = true;
        f1087b = new b();
        Printer m1252d = m1252d();
        f1090e = m1252d;
        if (m1252d != null) {
            f1087b.f1091a.add(f1090e);
        }
        if (C0790i.m1497r()) {
            Looper.getMainLooper().setMessageLogging(f1087b);
        }
    }

    /* renamed from: a */
    public static void m1249a(Printer printer) {
        if (printer == null || f1087b.f1093c.contains(printer)) {
            return;
        }
        f1087b.f1093c.add(printer);
        f1087b.f1095e = true;
    }

    /* renamed from: d */
    private static Printer m1252d() {
        try {
            Field declaredField = Class.forName("android.os.Looper").getDeclaredField("mLogging");
            declaredField.setAccessible(true);
            return (Printer) declaredField.get(Looper.getMainLooper());
        } catch (Exception unused) {
            return null;
        }
    }
}
