package com.bytedance.sdk.component.d.c.a.a;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* compiled from: StrictLineReader.java */
/* loaded from: classes2.dex */
class c implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    private final InputStream f3454a;

    /* renamed from: b, reason: collision with root package name */
    private final Charset f3455b;

    /* renamed from: c, reason: collision with root package name */
    private byte[] f3456c;

    /* renamed from: d, reason: collision with root package name */
    private int f3457d;

    /* renamed from: e, reason: collision with root package name */
    private int f3458e;

    public c(InputStream inputStream, Charset charset) {
        this(inputStream, 8192, charset);
    }

    public c(InputStream inputStream, int i2, Charset charset) {
        if (inputStream == null || charset == null) {
            throw null;
        }
        if (i2 < 0) {
            throw new IllegalArgumentException("capacity <= 0");
        }
        if (!charset.equals(d.f3460a)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.f3454a = inputStream;
        this.f3455b = charset;
        this.f3456c = new byte[i2];
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        synchronized (this.f3454a) {
            if (this.f3456c != null) {
                this.f3456c = null;
                this.f3454a.close();
            }
        }
    }

    public String a() throws IOException {
        int i2;
        byte[] bArr;
        int i3;
        synchronized (this.f3454a) {
            if (this.f3456c == null) {
                throw new IOException("LineReader is closed");
            }
            if (this.f3457d >= this.f3458e) {
                c();
            }
            for (int i4 = this.f3457d; i4 != this.f3458e; i4++) {
                byte[] bArr2 = this.f3456c;
                if (bArr2[i4] == 10) {
                    int i5 = this.f3457d;
                    if (i4 != i5) {
                        i3 = i4 - 1;
                        if (bArr2[i3] == 13) {
                            String str = new String(bArr2, i5, i3 - i5, this.f3455b.name());
                            this.f3457d = i4 + 1;
                            return str;
                        }
                    }
                    i3 = i4;
                    String str2 = new String(bArr2, i5, i3 - i5, this.f3455b.name());
                    this.f3457d = i4 + 1;
                    return str2;
                }
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((this.f3458e - this.f3457d) + 80) { // from class: com.bytedance.sdk.component.d.c.a.a.c.1
                @Override // java.io.ByteArrayOutputStream
                public String toString() {
                    try {
                        return new String(this.buf, 0, (this.count <= 0 || this.buf[this.count + (-1)] != 13) ? this.count : this.count - 1, c.this.f3455b.name());
                    } catch (UnsupportedEncodingException e2) {
                        throw new AssertionError(e2);
                    }
                }
            };
            loop1: while (true) {
                byte[] bArr3 = this.f3456c;
                int i6 = this.f3457d;
                byteArrayOutputStream.write(bArr3, i6, this.f3458e - i6);
                this.f3458e = -1;
                c();
                i2 = this.f3457d;
                while (i2 != this.f3458e) {
                    bArr = this.f3456c;
                    if (bArr[i2] == 10) {
                        break loop1;
                    }
                    i2++;
                }
            }
            int i7 = this.f3457d;
            if (i2 != i7) {
                byteArrayOutputStream.write(bArr, i7, i2 - i7);
            }
            this.f3457d = i2 + 1;
            return byteArrayOutputStream.toString();
        }
    }

    public boolean b() {
        return this.f3458e == -1;
    }

    private void c() throws IOException {
        InputStream inputStream = this.f3454a;
        byte[] bArr = this.f3456c;
        int read = inputStream.read(bArr, 0, bArr.length);
        if (read == -1) {
            throw new EOFException();
        }
        this.f3457d = 0;
        this.f3458e = read;
    }
}
