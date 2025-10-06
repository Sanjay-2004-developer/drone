package com.mbridge.msdk.foundation.same.report;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: CommonReportEventGroup.java */
/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private final String f14034a;

    /* renamed from: b, reason: collision with root package name */
    private final Map<String, b> f14035b;

    private c(String str) {
        this.f14034a = str;
        this.f14035b = new ConcurrentHashMap();
    }

    public c() {
        this(null);
    }

    public final b a(b bVar, String str, boolean z, boolean z2) {
        b bVar2;
        if (bVar == null) {
            return null;
        }
        if (z) {
            bVar2 = this.f14035b.remove(str);
        } else {
            bVar2 = this.f14035b.get(str);
        }
        if (bVar2 != null) {
            bVar = bVar.a().a(bVar.q() - bVar2.q()).a();
        }
        if (!z2) {
            this.f14035b.put(bVar.i(), bVar);
        }
        return bVar;
    }

    public final b a(b bVar) {
        if (bVar == null) {
            return null;
        }
        this.f14035b.put(bVar.i(), bVar);
        return bVar;
    }
}
