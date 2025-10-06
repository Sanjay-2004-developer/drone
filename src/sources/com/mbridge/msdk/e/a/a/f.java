package com.mbridge.msdk.e.a.a;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;

/* compiled from: HttpResponse.java */
/* loaded from: classes3.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    private final int f13052a;

    /* renamed from: b, reason: collision with root package name */
    private final List<com.mbridge.msdk.e.a.g> f13053b;

    /* renamed from: c, reason: collision with root package name */
    private final int f13054c;

    /* renamed from: d, reason: collision with root package name */
    private final InputStream f13055d;

    /* renamed from: e, reason: collision with root package name */
    private final byte[] f13056e;

    public f(int i2, List<com.mbridge.msdk.e.a.g> list) {
        this(i2, list, -1, null);
    }

    public f(int i2, List<com.mbridge.msdk.e.a.g> list, int i3, InputStream inputStream) {
        this.f13052a = i2;
        this.f13053b = list;
        this.f13054c = i3;
        this.f13055d = inputStream;
        this.f13056e = null;
    }

    public final int a() {
        return this.f13052a;
    }

    public final List<com.mbridge.msdk.e.a.g> b() {
        return Collections.unmodifiableList(this.f13053b);
    }

    public final int c() {
        return this.f13054c;
    }

    public final InputStream d() {
        InputStream inputStream = this.f13055d;
        if (inputStream != null) {
            return inputStream;
        }
        if (this.f13056e != null) {
            return new ByteArrayInputStream(this.f13056e);
        }
        return null;
    }
}
