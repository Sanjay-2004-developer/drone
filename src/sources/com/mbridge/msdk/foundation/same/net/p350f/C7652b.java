package com.mbridge.msdk.foundation.same.net.p350f;

import com.mbridge.msdk.foundation.same.net.p348d.C7642b;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;

/* compiled from: HttpResponse.java */
/* renamed from: com.mbridge.msdk.foundation.same.net.f.b */
/* loaded from: classes3.dex */
public final class C7652b {

    /* renamed from: a */
    private final int f20712a;

    /* renamed from: b */
    private final List<C7642b> f20713b;

    /* renamed from: c */
    private final InputStream f20714c;

    public C7652b(int i2, List<C7642b> list, InputStream inputStream) {
        this.f20712a = i2;
        this.f20713b = list;
        this.f20714c = inputStream;
    }

    /* renamed from: a */
    public final int m25811a() {
        return this.f20712a;
    }

    /* renamed from: b */
    public final List<C7642b> m25812b() {
        return Collections.unmodifiableList(this.f20713b);
    }

    /* renamed from: c */
    public final InputStream m25813c() {
        return this.f20714c;
    }
}
