package com.apm.insight.p008b;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Printer;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: com.apm.insight.b.i */
/* loaded from: classes.dex */
public class C0758i {

    /* renamed from: a */
    private static volatile boolean f1078a;

    /* renamed from: b */
    private static Printer f1079b;

    /* renamed from: d */
    private static AbstractC0754e f1081d;

    /* renamed from: e */
    private static volatile a f1082e;

    /* renamed from: c */
    private static final CopyOnWriteArrayList<AbstractC0754e> f1080c = new CopyOnWriteArrayList<>();

    /* renamed from: f */
    private static volatile boolean f1083f = false;

    /* renamed from: g */
    private static long f1084g = 0;

    /* renamed from: h */
    private static int f1085h = 0;

    /* renamed from: com.apm.insight.b.i$a */
    public interface a {
        /* renamed from: a */
        void m1247a(long j2);
    }

    /* renamed from: a */
    public static void m1244a() {
        if (f1078a) {
            return;
        }
        f1078a = true;
        f1079b = new Printer() { // from class: com.apm.insight.b.i.1
            @Override // android.util.Printer
            public void println(String str) {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                boolean z = false;
                if (str.charAt(0) == '>') {
                    z = true;
                } else if (str.charAt(0) != '<') {
                    return;
                }
                C0758i.m1246a(z, str);
            }
        };
        C0759j.m1248a();
        C0759j.m1249a(f1079b);
    }

    /* renamed from: a */
    public static void m1245a(AbstractC0754e abstractC0754e) {
        CopyOnWriteArrayList<AbstractC0754e> copyOnWriteArrayList = f1080c;
        synchronized (copyOnWriteArrayList) {
            copyOnWriteArrayList.add(abstractC0754e);
        }
    }

    /* renamed from: a */
    public static void m1246a(boolean z, String str) {
        AbstractC0754e abstractC0754e;
        AbstractC0754e abstractC0754e2;
        long nanoTime = System.nanoTime();
        AbstractC0754e.f1010a = nanoTime / 1000000;
        AbstractC0754e.f1011b = SystemClock.currentThreadTimeMillis();
        if (z && (abstractC0754e2 = f1081d) != null && abstractC0754e2.mo1203a()) {
            f1081d.mo1202a(str);
        }
        CopyOnWriteArrayList<AbstractC0754e> copyOnWriteArrayList = f1080c;
        for (int i2 = 0; i2 < copyOnWriteArrayList.size(); i2++) {
            AbstractC0754e abstractC0754e3 = copyOnWriteArrayList.get(i2);
            if (abstractC0754e3 != null && abstractC0754e3.mo1203a()) {
                boolean z2 = abstractC0754e3.f1012c;
                if (z) {
                    if (!z2) {
                        abstractC0754e3.mo1202a(str);
                    }
                } else if (z2) {
                    abstractC0754e3.mo1204b(str);
                }
            } else if (!z && abstractC0754e3.f1012c) {
                abstractC0754e3.mo1204b("");
            }
        }
        if (!z && (abstractC0754e = f1081d) != null && abstractC0754e.mo1203a()) {
            f1081d.mo1204b("");
        }
        if (f1083f) {
            f1084g += System.nanoTime() - nanoTime;
            int i3 = f1085h;
            f1085h = i3 + 1;
            if (i3 >= 1000) {
                if (f1082e != null) {
                    f1082e.m1247a(f1084g);
                }
                f1085h = 0;
                f1084g = 0L;
                f1083f = false;
            }
        }
    }
}
