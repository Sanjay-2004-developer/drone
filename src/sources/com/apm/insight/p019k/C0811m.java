package com.apm.insight.p019k;

import java.io.OutputStream;
import java.util.zip.GZIPOutputStream;

/* renamed from: com.apm.insight.k.m */
/* loaded from: classes.dex */
public class C0811m extends GZIPOutputStream {
    public C0811m(OutputStream outputStream) {
        super(outputStream);
    }

    /* renamed from: a */
    public void m1620a() {
        super.close();
    }

    /* renamed from: b */
    public void m1621b() {
        super.finish();
    }

    @Override // java.util.zip.DeflaterOutputStream, java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.util.zip.GZIPOutputStream, java.util.zip.DeflaterOutputStream
    public void finish() {
    }
}
