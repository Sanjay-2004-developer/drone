package com.bytedance.sdk.component.p173b.p174a.p175a.p176a;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;

/* compiled from: NetInputStram.java */
/* renamed from: com.bytedance.sdk.component.b.a.a.a.e */
/* loaded from: classes2.dex */
public class C2319e extends InputStream {

    /* renamed from: a */
    InputStream f7928a;

    /* renamed from: b */
    HttpURLConnection f7929b;

    public C2319e(InputStream inputStream, HttpURLConnection httpURLConnection) {
        this.f7928a = inputStream;
        this.f7929b = httpURLConnection;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        InputStream inputStream = this.f7928a;
        if (inputStream != null) {
            return inputStream.read();
        }
        return 0;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        InputStream inputStream = this.f7928a;
        if (inputStream != null) {
            return inputStream.read(bArr);
        }
        return 0;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i2, int i3) throws IOException {
        InputStream inputStream = this.f7928a;
        if (inputStream != null) {
            return inputStream.read(bArr, i2, i3);
        }
        return 0;
    }

    @Override // java.io.InputStream
    public long skip(long j2) throws IOException {
        InputStream inputStream = this.f7928a;
        if (inputStream != null) {
            return inputStream.skip(j2);
        }
        return 0L;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        InputStream inputStream = this.f7928a;
        if (inputStream != null) {
            return inputStream.available();
        }
        return 0;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        InputStream inputStream = this.f7928a;
        if (inputStream != null) {
            inputStream.close();
            this.f7928a = null;
        }
        HttpURLConnection httpURLConnection = this.f7929b;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
            this.f7929b = null;
        }
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i2) {
        InputStream inputStream = this.f7928a;
        if (inputStream != null) {
            inputStream.mark(i2);
        }
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        InputStream inputStream = this.f7928a;
        if (inputStream != null) {
            inputStream.reset();
        }
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        InputStream inputStream = this.f7928a;
        if (inputStream != null) {
            return inputStream.markSupported();
        }
        return false;
    }
}
