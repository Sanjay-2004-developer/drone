package com.apm.insight.p019k;

import java.io.DataOutputStream;
import java.io.OutputStream;

/* renamed from: com.apm.insight.k.f */
/* loaded from: classes.dex */
public class C0804f extends DataOutputStream {
    public C0804f(OutputStream outputStream) {
        super(outputStream);
    }

    /* renamed from: a */
    public void m1585a() {
        super.close();
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
