package com.bykv.p106vk.openvk.preload.p127a.p129b;

import com.bykv.p106vk.openvk.preload.p127a.AbstractC1990k;
import com.bykv.p106vk.openvk.preload.p127a.C1991l;
import com.bykv.p106vk.openvk.preload.p127a.C1992m;
import com.bykv.p106vk.openvk.preload.p127a.C1994o;
import com.bykv.p106vk.openvk.preload.p127a.C1997r;
import com.bykv.p106vk.openvk.preload.p127a.p129b.p130a.C1962n;
import com.bykv.p106vk.openvk.preload.p127a.p134d.C1980a;
import com.bykv.p106vk.openvk.preload.p127a.p134d.C1982c;
import com.bykv.p106vk.openvk.preload.p127a.p134d.C1983d;
import java.io.EOFException;
import java.io.IOException;
import java.io.Writer;

/* compiled from: Streams.java */
/* renamed from: com.bykv.vk.openvk.preload.a.b.k */
/* loaded from: classes.dex */
public final class C1975k {
    /* renamed from: a */
    public static AbstractC1990k m10844a(C1980a c1980a) throws C1994o {
        boolean z;
        try {
            try {
                c1980a.mo10746f();
                z = false;
            } catch (EOFException e2) {
                e = e2;
                z = true;
            }
            try {
                return C1962n.f6293X.mo10716a(c1980a);
            } catch (EOFException e3) {
                e = e3;
                if (z) {
                    return C1992m.f6518a;
                }
                throw new C1997r(e);
            }
        } catch (C1983d e4) {
            throw new C1997r(e4);
        } catch (IOException e5) {
            throw new C1991l(e5);
        } catch (NumberFormatException e6) {
            throw new C1997r(e6);
        }
    }

    /* renamed from: a */
    public static void m10846a(AbstractC1990k abstractC1990k, C1982c c1982c) throws IOException {
        C1962n.f6293X.mo10717a(c1982c, abstractC1990k);
    }

    /* renamed from: a */
    public static Writer m10845a(Appendable appendable) {
        return appendable instanceof Writer ? (Writer) appendable : new a(appendable);
    }

    /* compiled from: Streams.java */
    /* renamed from: com.bykv.vk.openvk.preload.a.b.k$a */
    static final class a extends Writer {

        /* renamed from: a */
        private final Appendable f6418a;

        /* renamed from: b */
        private final C9430a f6419b = new C9430a();

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public final void flush() {
        }

        a(Appendable appendable) {
            this.f6418a = appendable;
        }

        @Override // java.io.Writer
        public final void write(char[] cArr, int i2, int i3) throws IOException {
            this.f6419b.f6420a = cArr;
            this.f6418a.append(this.f6419b, i2, i3 + i2);
        }

        @Override // java.io.Writer
        public final void write(int i2) throws IOException {
            this.f6418a.append((char) i2);
        }

        /* compiled from: Streams.java */
        /* renamed from: com.bykv.vk.openvk.preload.a.b.k$a$a, reason: collision with other inner class name */
        static class C9430a implements CharSequence {

            /* renamed from: a */
            char[] f6420a;

            C9430a() {
            }

            @Override // java.lang.CharSequence
            public final int length() {
                return this.f6420a.length;
            }

            @Override // java.lang.CharSequence
            public final char charAt(int i2) {
                return this.f6420a[i2];
            }

            @Override // java.lang.CharSequence
            public final CharSequence subSequence(int i2, int i3) {
                return new String(this.f6420a, i2, i3 - i2);
            }
        }
    }
}
