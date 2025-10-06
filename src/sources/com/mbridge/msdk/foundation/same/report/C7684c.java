package com.mbridge.msdk.foundation.same.report;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: CommonReportEventGroup.java */
/* renamed from: com.mbridge.msdk.foundation.same.report.c */
/* loaded from: classes3.dex */
public final class C7684c {

    /* renamed from: a */
    private final String f20943a;

    /* renamed from: b */
    private final Map<String, C7679b> f20944b;

    private C7684c(String str) {
        this.f20943a = str;
        this.f20944b = new ConcurrentHashMap();
    }

    public C7684c() {
        this(null);
    }

    /* renamed from: a */
    public final C7679b m26018a(C7679b c7679b, String str, boolean z, boolean z2) {
        C7679b c7679b2;
        if (c7679b == null) {
            return null;
        }
        if (z) {
            c7679b2 = this.f20944b.remove(str);
        } else {
            c7679b2 = this.f20944b.get(str);
        }
        if (c7679b2 != null) {
            c7679b = c7679b.m25927a().m25966a(c7679b.m25944q() - c7679b2.m25944q()).m25972a();
        }
        if (!z2) {
            this.f20944b.put(c7679b.m25936i(), c7679b);
        }
        return c7679b;
    }

    /* renamed from: a */
    public final C7679b m26017a(C7679b c7679b) {
        if (c7679b == null) {
            return null;
        }
        this.f20944b.put(c7679b.m25936i(), c7679b);
        return c7679b;
    }
}
