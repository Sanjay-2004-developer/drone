package com.apm.insight.runtime;

import android.os.SystemClock;
import android.util.Printer;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    private static Printer f1306a;

    /* renamed from: b, reason: collision with root package name */
    private static l f1307b;

    /* renamed from: f, reason: collision with root package name */
    private static final Printer f1308f = new Printer() { // from class: com.apm.insight.runtime.l.1
        @Override // android.util.Printer
        public void println(String str) {
            if (str == null) {
                return;
            }
            if (str.charAt(0) == '>') {
                l.a().a(str);
            } else if (str.charAt(0) == '<') {
                l.a().b(str);
            }
            if (l.f1306a == null || l.f1306a == l.f1308f) {
                return;
            }
            l.f1306a.println(str);
        }
    };

    /* renamed from: c, reason: collision with root package name */
    private long f1309c = -1;

    /* renamed from: d, reason: collision with root package name */
    private final List<Printer> f1310d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    private final List<Printer> f1311e = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    private boolean f1312g = false;

    private l() {
    }

    public static l a() {
        if (f1307b == null) {
            synchronized (l.class) {
                if (f1307b == null) {
                    f1307b = new l();
                }
            }
        }
        return f1307b;
    }

    private static void a(List<? extends Printer> list, String str) {
        if (list == null || list.isEmpty()) {
            return;
        }
        try {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                Printer printer = list.get(i2);
                if (printer == null) {
                    return;
                }
                printer.println(str);
            }
        } catch (Throwable th) {
            com.apm.insight.l.q.a(th);
        }
    }

    void a(String str) {
        com.apm.insight.b.f.a(false);
        this.f1309c = -1L;
        try {
            a(this.f1310d, str);
        } catch (Exception e2) {
            com.apm.insight.l.q.a((Throwable) e2);
        }
    }

    void b(String str) {
        this.f1309c = SystemClock.uptimeMillis();
        try {
            a(this.f1311e, str);
        } catch (Exception e2) {
            com.apm.insight.l.q.b((Throwable) e2);
        }
    }

    public boolean b() {
        return this.f1309c != -1 && SystemClock.uptimeMillis() - this.f1309c > DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
    }
}
