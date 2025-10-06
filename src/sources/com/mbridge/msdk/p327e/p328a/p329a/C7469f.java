package com.mbridge.msdk.p327e.p328a.p329a;

import com.mbridge.msdk.p327e.p328a.C7480g;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;

/* compiled from: HttpResponse.java */
/* renamed from: com.mbridge.msdk.e.a.a.f */
/* loaded from: classes3.dex */
public final class C7469f {

    /* renamed from: a */
    private final int f19860a;

    /* renamed from: b */
    private final List<C7480g> f19861b;

    /* renamed from: c */
    private final int f19862c;

    /* renamed from: d */
    private final InputStream f19863d;

    /* renamed from: e */
    private final byte[] f19864e;

    public C7469f(int i2, List<C7480g> list) {
        this(i2, list, -1, null);
    }

    public C7469f(int i2, List<C7480g> list, int i3, InputStream inputStream) {
        this.f19860a = i2;
        this.f19861b = list;
        this.f19862c = i3;
        this.f19863d = inputStream;
        this.f19864e = null;
    }

    /* renamed from: a */
    public final int m24810a() {
        return this.f19860a;
    }

    /* renamed from: b */
    public final List<C7480g> m24811b() {
        return Collections.unmodifiableList(this.f19861b);
    }

    /* renamed from: c */
    public final int m24812c() {
        return this.f19862c;
    }

    /* renamed from: d */
    public final InputStream m24813d() {
        InputStream inputStream = this.f19863d;
        if (inputStream != null) {
            return inputStream;
        }
        if (this.f19864e != null) {
            return new ByteArrayInputStream(this.f19864e);
        }
        return null;
    }
}
