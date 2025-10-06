package com.ironsource.mediationsdk.adunit.events;

import java.util.Map;

/* loaded from: classes3.dex */
abstract class f {

    /* renamed from: a, reason: collision with root package name */
    private final d f9219a;

    public f(d dVar) {
        this.f9219a = dVar;
    }

    protected void a(b bVar) {
        a(bVar, null);
    }

    protected void a(b bVar, Map<String, Object> map) {
        this.f9219a.a(bVar, map);
    }

    protected void a(b bVar, Map<String, Object> map, long j2) {
        this.f9219a.a(bVar, map, j2);
    }
}
