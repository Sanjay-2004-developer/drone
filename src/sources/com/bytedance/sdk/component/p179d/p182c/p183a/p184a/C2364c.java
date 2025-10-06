package com.bytedance.sdk.component.p179d.p182c.p183a.p184a;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* compiled from: StrictLineReader.java */
/* renamed from: com.bytedance.sdk.component.d.c.a.a.c */
/* loaded from: classes2.dex */
class C2364c implements Closeable {

    /* renamed from: a */
    private final InputStream f8096a;

    /* renamed from: b */
    private final Charset f8097b;

    /* renamed from: c */
    private byte[] f8098c;

    /* renamed from: d */
    private int f8099d;

    /* renamed from: e */
    private int f8100e;

    public C2364c(InputStream inputStream, Charset charset) {
        this(inputStream, 8192, charset);
    }

    public C2364c(InputStream inputStream, int i2, Charset charset) {
        if (inputStream == null || charset == null) {
            throw null;
        }
        if (i2 < 0) {
            throw new IllegalArgumentException("capacity <= 0");
        }
        if (!charset.equals(C2365d.f8102a)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.f8096a = inputStream;
        this.f8097b = charset;
        this.f8098c = new byte[i2];
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        synchronized (this.f8096a) {
            if (this.f8098c != null) {
                this.f8098c = null;
                this.f8096a.close();
            }
        }
    }

    /* renamed from: a */
    public String m12570a() throws IOException {
        int i2;
        byte[] bArr;
        int i3;
        synchronized (this.f8096a) {
            if (this.f8098c == null) {
                throw new IOException("LineReader is closed");
            }
            if (this.f8099d >= this.f8100e) {
                m12569c();
            }
            for (int i4 = this.f8099d; i4 != this.f8100e; i4++) {
                byte[] bArr2 = this.f8098c;
                if (bArr2[i4] == 10) {
                    int i5 = this.f8099d;
                    if (i4 != i5) {
                        i3 = i4 - 1;
                        if (bArr2[i3] == 13) {
                            String str = new String(bArr2, i5, i3 - i5, this.f8097b.name());
                            this.f8099d = i4 + 1;
                            return str;
                        }
                    }
                    i3 = i4;
                    String str2 = new String(bArr2, i5, i3 - i5, this.f8097b.name());
                    this.f8099d = i4 + 1;
                    return str2;
                }
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((this.f8100e - this.f8099d) + 80) { // from class: com.bytedance.sdk.component.d.c.a.a.c.1
                @Override // java.io.ByteArrayOutputStream
                public String toString() {
                    try {
                        return new String(this.buf, 0, (this.count <= 0 || this.buf[this.count + (-1)] != 13) ? this.count : this.count - 1, C2364c.this.f8097b.name());
                    } catch (UnsupportedEncodingException e2) {
                        throw new AssertionError(e2);
                    }
                }
            };
            loop1: while (true) {
                byte[] bArr3 = this.f8098c;
                int i6 = this.f8099d;
                byteArrayOutputStream.write(bArr3, i6, this.f8100e - i6);
                this.f8100e = -1;
                m12569c();
                i2 = this.f8099d;
                while (i2 != this.f8100e) {
                    bArr = this.f8098c;
                    if (bArr[i2] == 10) {
                        break loop1;
                    }
                    i2++;
                }
            }
            int i7 = this.f8099d;
            if (i2 != i7) {
                byteArrayOutputStream.write(bArr, i7, i2 - i7);
            }
            this.f8099d = i2 + 1;
            return byteArrayOutputStream.toString();
        }
    }

    /* renamed from: b */
    public boolean m12571b() {
        return this.f8100e == -1;
    }

    /* renamed from: c */
    private void m12569c() throws IOException {
        InputStream inputStream = this.f8096a;
        byte[] bArr = this.f8098c;
        int read = inputStream.read(bArr, 0, bArr.length);
        if (read == -1) {
            throw new EOFException();
        }
        this.f8099d = 0;
        this.f8100e = read;
    }
}
