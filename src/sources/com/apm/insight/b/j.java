package com.apm.insight.b;

import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.Printer;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    private static int f923a = 5;

    /* renamed from: b, reason: collision with root package name */
    private static b f924b;

    /* renamed from: c, reason: collision with root package name */
    private static a f925c;

    /* renamed from: d, reason: collision with root package name */
    private static boolean f926d;

    /* renamed from: e, reason: collision with root package name */
    private static Printer f927e;

    public interface a {
        void a(long j2);
    }

    static class b implements Printer {

        /* renamed from: a, reason: collision with root package name */
        List<Printer> f928a = new ArrayList();

        /* renamed from: b, reason: collision with root package name */
        List<Printer> f929b = new ArrayList();

        /* renamed from: c, reason: collision with root package name */
        List<Printer> f930c = new ArrayList();

        /* renamed from: d, reason: collision with root package name */
        boolean f931d = false;

        /* renamed from: e, reason: collision with root package name */
        boolean f932e = false;

        b() {
        }

        @Override // android.util.Printer
        public void println(String str) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            long currentTimeMillis = j.f925c != null ? System.currentTimeMillis() : 0L;
            if (str.charAt(0) == '>' && this.f932e) {
                for (Printer printer : this.f930c) {
                    if (!this.f928a.contains(printer)) {
                        this.f928a.add(printer);
                    }
                }
                this.f930c.clear();
                this.f932e = false;
            }
            if (this.f928a.size() > j.f923a) {
                Log.e("LooperPrinterUtils", "wrapper contains too many printer,please check if the useless printer have been removed");
            }
            for (Printer printer2 : this.f928a) {
                if (printer2 != null) {
                    printer2.println(str);
                }
            }
            if (str.charAt(0) == '<' && this.f931d) {
                for (Printer printer3 : this.f929b) {
                    this.f928a.remove(printer3);
                    this.f930c.remove(printer3);
                }
                this.f929b.clear();
                this.f931d = false;
            }
            if (j.f925c == null || currentTimeMillis <= 0) {
                return;
            }
            j.f925c.a(System.currentTimeMillis() - currentTimeMillis);
        }
    }

    public static void a() {
        if (f926d) {
            return;
        }
        f926d = true;
        f924b = new b();
        Printer d2 = d();
        f927e = d2;
        if (d2 != null) {
            f924b.f928a.add(f927e);
        }
        if (com.apm.insight.i.r()) {
            Looper.getMainLooper().setMessageLogging(f924b);
        }
    }

    public static void a(Printer printer) {
        if (printer == null || f924b.f930c.contains(printer)) {
            return;
        }
        f924b.f930c.add(printer);
        f924b.f932e = true;
    }

    private static Printer d() {
        try {
            Field declaredField = Class.forName("android.os.Looper").getDeclaredField("mLogging");
            declaredField.setAccessible(true);
            return (Printer) declaredField.get(Looper.getMainLooper());
        } catch (Exception unused) {
            return null;
        }
    }
}
