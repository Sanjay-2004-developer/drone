package com.apm.insight.b;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Printer;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    private static volatile boolean f915a;

    /* renamed from: b, reason: collision with root package name */
    private static Printer f916b;

    /* renamed from: d, reason: collision with root package name */
    private static e f918d;

    /* renamed from: e, reason: collision with root package name */
    private static volatile a f919e;

    /* renamed from: c, reason: collision with root package name */
    private static final CopyOnWriteArrayList<e> f917c = new CopyOnWriteArrayList<>();

    /* renamed from: f, reason: collision with root package name */
    private static volatile boolean f920f = false;

    /* renamed from: g, reason: collision with root package name */
    private static long f921g = 0;

    /* renamed from: h, reason: collision with root package name */
    private static int f922h = 0;

    public interface a {
        void a(long j2);
    }

    public static void a() {
        if (f915a) {
            return;
        }
        f915a = true;
        f916b = new Printer() { // from class: com.apm.insight.b.i.1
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
                i.a(z, str);
            }
        };
        j.a();
        j.a(f916b);
    }

    public static void a(e eVar) {
        CopyOnWriteArrayList<e> copyOnWriteArrayList = f917c;
        synchronized (copyOnWriteArrayList) {
            copyOnWriteArrayList.add(eVar);
        }
    }

    public static void a(boolean z, String str) {
        e eVar;
        e eVar2;
        long nanoTime = System.nanoTime();
        e.f849a = nanoTime / 1000000;
        e.f850b = SystemClock.currentThreadTimeMillis();
        if (z && (eVar2 = f918d) != null && eVar2.a()) {
            f918d.a(str);
        }
        CopyOnWriteArrayList<e> copyOnWriteArrayList = f917c;
        for (int i2 = 0; i2 < copyOnWriteArrayList.size(); i2++) {
            e eVar3 = copyOnWriteArrayList.get(i2);
            if (eVar3 != null && eVar3.a()) {
                boolean z2 = eVar3.f851c;
                if (z) {
                    if (!z2) {
                        eVar3.a(str);
                    }
                } else if (z2) {
                    eVar3.b(str);
                }
            } else if (!z && eVar3.f851c) {
                eVar3.b("");
            }
        }
        if (!z && (eVar = f918d) != null && eVar.a()) {
            f918d.b("");
        }
        if (f920f) {
            f921g += System.nanoTime() - nanoTime;
            int i3 = f922h;
            f922h = i3 + 1;
            if (i3 >= 1000) {
                if (f919e != null) {
                    f919e.a(f921g);
                }
                f922h = 0;
                f921g = 0L;
                f920f = false;
            }
        }
    }
}
