package com.mbridge.msdk.foundation.same.net.f;

import java.io.InputStream;
import java.util.Collections;
import java.util.List;

/* compiled from: HttpResponse.java */
/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private final int f13849a;

    /* renamed from: b, reason: collision with root package name */
    private final List<com.mbridge.msdk.foundation.same.net.d.b> f13850b;

    /* renamed from: c, reason: collision with root package name */
    private final InputStream f13851c;

    public b(int i2, List<com.mbridge.msdk.foundation.same.net.d.b> list, InputStream inputStream) {
        this.f13849a = i2;
        this.f13850b = list;
        this.f13851c = inputStream;
    }

    public final int a() {
        return this.f13849a;
    }

    public final List<com.mbridge.msdk.foundation.same.net.d.b> b() {
        return Collections.unmodifiableList(this.f13850b);
    }

    public final InputStream c() {
        return this.f13851c;
    }
}
