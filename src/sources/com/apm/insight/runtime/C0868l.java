package com.apm.insight.runtime;

import android.os.SystemClock;
import android.util.Printer;
import com.apm.insight.p008b.C0755f;
import com.apm.insight.p020l.C0828q;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.apm.insight.runtime.l */
/* loaded from: classes.dex */
public class C0868l {

    /* renamed from: a */
    private static Printer f1478a;

    /* renamed from: b */
    private static C0868l f1479b;

    /* renamed from: f */
    private static final Printer f1480f = new Printer() { // from class: com.apm.insight.runtime.l.1
        @Override // android.util.Printer
        public void println(String str) {
            if (str == null) {
                return;
            }
            if (str.charAt(0) == '>') {
                C0868l.m2080a().m2084a(str);
            } else if (str.charAt(0) == '<') {
                C0868l.m2080a().m2085b(str);
            }
            if (C0868l.f1478a == null || C0868l.f1478a == C0868l.f1480f) {
                return;
            }
            C0868l.f1478a.println(str);
        }
    };

    /* renamed from: c */
    private long f1481c = -1;

    /* renamed from: d */
    private final List<Printer> f1482d = new ArrayList();

    /* renamed from: e */
    private final List<Printer> f1483e = new ArrayList();

    /* renamed from: g */
    private boolean f1484g = false;

    private C0868l() {
    }

    /* renamed from: a */
    public static C0868l m2080a() {
        if (f1479b == null) {
            synchronized (C0868l.class) {
                if (f1479b == null) {
                    f1479b = new C0868l();
                }
            }
        }
        return f1479b;
    }

    /* renamed from: a */
    private static void m2081a(List<? extends Printer> list, String str) {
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
            C0828q.m1777a(th);
        }
    }

    /* renamed from: a */
    void m2084a(String str) {
        C0755f.m1205a(false);
        this.f1481c = -1L;
        try {
            m2081a(this.f1482d, str);
        } catch (Exception e2) {
            C0828q.m1777a((Throwable) e2);
        }
    }

    /* renamed from: b */
    void m2085b(String str) {
        this.f1481c = SystemClock.uptimeMillis();
        try {
            m2081a(this.f1483e, str);
        } catch (Exception e2) {
            C0828q.m1779b((Throwable) e2);
        }
    }

    /* renamed from: b */
    public boolean m2086b() {
        return this.f1481c != -1 && SystemClock.uptimeMillis() - this.f1481c > DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
    }
}
