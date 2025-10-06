package com.bykv.vk.openvk.preload.a.b;

import com.bykv.vk.openvk.preload.a.b.a.n;
import com.bykv.vk.openvk.preload.a.m;
import com.bykv.vk.openvk.preload.a.o;
import com.bykv.vk.openvk.preload.a.r;
import java.io.EOFException;
import java.io.IOException;
import java.io.Writer;

/* compiled from: Streams.java */
/* loaded from: classes.dex */
public final class k {
    public static com.bykv.vk.openvk.preload.a.k a(com.bykv.vk.openvk.preload.a.d.a aVar) throws o {
        boolean z;
        try {
            try {
                aVar.f();
                z = false;
            } catch (EOFException e2) {
                e = e2;
                z = true;
            }
            try {
                return n.X.a(aVar);
            } catch (EOFException e3) {
                e = e3;
                if (z) {
                    return m.f2015a;
                }
                throw new r(e);
            }
        } catch (com.bykv.vk.openvk.preload.a.d.d e4) {
            throw new r(e4);
        } catch (IOException e5) {
            throw new com.bykv.vk.openvk.preload.a.l(e5);
        } catch (NumberFormatException e6) {
            throw new r(e6);
        }
    }

    public static void a(com.bykv.vk.openvk.preload.a.k kVar, com.bykv.vk.openvk.preload.a.d.c cVar) throws IOException {
        n.X.a(cVar, kVar);
    }

    public static Writer a(Appendable appendable) {
        return appendable instanceof Writer ? (Writer) appendable : new a(appendable);
    }

    /* compiled from: Streams.java */
    static final class a extends Writer {

        /* renamed from: a, reason: collision with root package name */
        private final Appendable f1918a;

        /* renamed from: b, reason: collision with root package name */
        private final C0101a f1919b = new C0101a();

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public final void flush() {
        }

        a(Appendable appendable) {
            this.f1918a = appendable;
        }

        @Override // java.io.Writer
        public final void write(char[] cArr, int i2, int i3) throws IOException {
            this.f1919b.f1920a = cArr;
            this.f1918a.append(this.f1919b, i2, i3 + i2);
        }

        @Override // java.io.Writer
        public final void write(int i2) throws IOException {
            this.f1918a.append((char) i2);
        }

        /* compiled from: Streams.java */
        /* renamed from: com.bykv.vk.openvk.preload.a.b.k$a$a, reason: collision with other inner class name */
        static class C0101a implements CharSequence {

            /* renamed from: a, reason: collision with root package name */
            char[] f1920a;

            C0101a() {
            }

            @Override // java.lang.CharSequence
            public final int length() {
                return this.f1920a.length;
            }

            @Override // java.lang.CharSequence
            public final char charAt(int i2) {
                return this.f1920a[i2];
            }

            @Override // java.lang.CharSequence
            public final CharSequence subSequence(int i2, int i3) {
                return new String(this.f1920a, i2, i3 - i2);
            }
        }
    }
}
