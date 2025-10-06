package com.bykv.vk.openvk.preload.a.b.a;

import com.bykv.vk.openvk.preload.a.p;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* compiled from: JsonTreeReader.java */
/* loaded from: classes.dex */
public final class e extends com.bykv.vk.openvk.preload.a.d.a {

    /* renamed from: c, reason: collision with root package name */
    private static final Reader f1751c = new Reader() { // from class: com.bykv.vk.openvk.preload.a.b.a.e.1
        @Override // java.io.Reader
        public final int read(char[] cArr, int i2, int i3) throws IOException {
            throw new AssertionError();
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            throw new AssertionError();
        }
    };

    /* renamed from: d, reason: collision with root package name */
    private static final Object f1752d = new Object();

    /* renamed from: e, reason: collision with root package name */
    private Object[] f1753e;

    /* renamed from: f, reason: collision with root package name */
    private int f1754f;

    /* renamed from: g, reason: collision with root package name */
    private String[] f1755g;

    /* renamed from: h, reason: collision with root package name */
    private int[] f1756h;

    @Override // com.bykv.vk.openvk.preload.a.d.a
    public final void a() throws IOException {
        a(com.bykv.vk.openvk.preload.a.d.b.BEGIN_ARRAY);
        a(((com.bykv.vk.openvk.preload.a.i) g()).iterator());
        this.f1756h[this.f1754f - 1] = 0;
    }

    @Override // com.bykv.vk.openvk.preload.a.d.a
    public final void b() throws IOException {
        a(com.bykv.vk.openvk.preload.a.d.b.END_ARRAY);
        s();
        s();
        int i2 = this.f1754f;
        if (i2 > 0) {
            int[] iArr = this.f1756h;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
        }
    }

    @Override // com.bykv.vk.openvk.preload.a.d.a
    public final void c() throws IOException {
        a(com.bykv.vk.openvk.preload.a.d.b.BEGIN_OBJECT);
        a(((com.bykv.vk.openvk.preload.a.n) g()).f2016a.entrySet().iterator());
    }

    @Override // com.bykv.vk.openvk.preload.a.d.a
    public final void d() throws IOException {
        a(com.bykv.vk.openvk.preload.a.d.b.END_OBJECT);
        s();
        s();
        int i2 = this.f1754f;
        if (i2 > 0) {
            int[] iArr = this.f1756h;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
        }
    }

    @Override // com.bykv.vk.openvk.preload.a.d.a
    public final boolean e() throws IOException {
        com.bykv.vk.openvk.preload.a.d.b f2 = f();
        return (f2 == com.bykv.vk.openvk.preload.a.d.b.END_OBJECT || f2 == com.bykv.vk.openvk.preload.a.d.b.END_ARRAY) ? false : true;
    }

    @Override // com.bykv.vk.openvk.preload.a.d.a
    public final com.bykv.vk.openvk.preload.a.d.b f() throws IOException {
        while (this.f1754f != 0) {
            Object g2 = g();
            if (g2 instanceof Iterator) {
                boolean z = this.f1753e[this.f1754f - 2] instanceof com.bykv.vk.openvk.preload.a.n;
                Iterator it = (Iterator) g2;
                if (!it.hasNext()) {
                    return z ? com.bykv.vk.openvk.preload.a.d.b.END_OBJECT : com.bykv.vk.openvk.preload.a.d.b.END_ARRAY;
                }
                if (z) {
                    return com.bykv.vk.openvk.preload.a.d.b.NAME;
                }
                a(it.next());
            } else {
                if (g2 instanceof com.bykv.vk.openvk.preload.a.n) {
                    return com.bykv.vk.openvk.preload.a.d.b.BEGIN_OBJECT;
                }
                if (g2 instanceof com.bykv.vk.openvk.preload.a.i) {
                    return com.bykv.vk.openvk.preload.a.d.b.BEGIN_ARRAY;
                }
                if (g2 instanceof p) {
                    p pVar = (p) g2;
                    if (pVar.f2017a instanceof String) {
                        return com.bykv.vk.openvk.preload.a.d.b.STRING;
                    }
                    if (pVar.f2017a instanceof Boolean) {
                        return com.bykv.vk.openvk.preload.a.d.b.BOOLEAN;
                    }
                    if (pVar.f2017a instanceof Number) {
                        return com.bykv.vk.openvk.preload.a.d.b.NUMBER;
                    }
                    throw new AssertionError();
                }
                if (g2 instanceof com.bykv.vk.openvk.preload.a.m) {
                    return com.bykv.vk.openvk.preload.a.d.b.NULL;
                }
                if (g2 == f1752d) {
                    throw new IllegalStateException("JsonReader is closed");
                }
                throw new AssertionError();
            }
        }
        return com.bykv.vk.openvk.preload.a.d.b.END_DOCUMENT;
    }

    public final Object g() {
        return this.f1753e[this.f1754f - 1];
    }

    private Object s() {
        Object[] objArr = this.f1753e;
        int i2 = this.f1754f - 1;
        this.f1754f = i2;
        Object obj = objArr[i2];
        objArr[i2] = null;
        return obj;
    }

    public final void a(com.bykv.vk.openvk.preload.a.d.b bVar) throws IOException {
        if (f() == bVar) {
            return;
        }
        throw new IllegalStateException("Expected " + bVar + " but was " + f() + t());
    }

    @Override // com.bykv.vk.openvk.preload.a.d.a
    public final String h() throws IOException {
        a(com.bykv.vk.openvk.preload.a.d.b.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) g()).next();
        String str = (String) entry.getKey();
        this.f1755g[this.f1754f - 1] = str;
        a(entry.getValue());
        return str;
    }

    @Override // com.bykv.vk.openvk.preload.a.d.a
    public final String i() throws IOException {
        com.bykv.vk.openvk.preload.a.d.b f2 = f();
        if (f2 != com.bykv.vk.openvk.preload.a.d.b.STRING && f2 != com.bykv.vk.openvk.preload.a.d.b.NUMBER) {
            throw new IllegalStateException("Expected " + com.bykv.vk.openvk.preload.a.d.b.STRING + " but was " + f2 + t());
        }
        String b2 = ((p) s()).b();
        int i2 = this.f1754f;
        if (i2 > 0) {
            int[] iArr = this.f1756h;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
        }
        return b2;
    }

    @Override // com.bykv.vk.openvk.preload.a.d.a
    public final boolean j() throws IOException {
        a(com.bykv.vk.openvk.preload.a.d.b.BOOLEAN);
        boolean f2 = ((p) s()).f();
        int i2 = this.f1754f;
        if (i2 > 0) {
            int[] iArr = this.f1756h;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
        }
        return f2;
    }

    @Override // com.bykv.vk.openvk.preload.a.d.a
    public final void k() throws IOException {
        a(com.bykv.vk.openvk.preload.a.d.b.NULL);
        s();
        int i2 = this.f1754f;
        if (i2 > 0) {
            int[] iArr = this.f1756h;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
        }
    }

    @Override // com.bykv.vk.openvk.preload.a.d.a
    public final double l() throws IOException {
        com.bykv.vk.openvk.preload.a.d.b f2 = f();
        if (f2 != com.bykv.vk.openvk.preload.a.d.b.NUMBER && f2 != com.bykv.vk.openvk.preload.a.d.b.STRING) {
            throw new IllegalStateException("Expected " + com.bykv.vk.openvk.preload.a.d.b.NUMBER + " but was " + f2 + t());
        }
        double c2 = ((p) g()).c();
        if (!this.f1937a && (Double.isNaN(c2) || Double.isInfinite(c2))) {
            throw new NumberFormatException("JSON forbids NaN and infinities: ".concat(String.valueOf(c2)));
        }
        s();
        int i2 = this.f1754f;
        if (i2 > 0) {
            int[] iArr = this.f1756h;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
        }
        return c2;
    }

    @Override // com.bykv.vk.openvk.preload.a.d.a
    public final long m() throws IOException {
        com.bykv.vk.openvk.preload.a.d.b f2 = f();
        if (f2 != com.bykv.vk.openvk.preload.a.d.b.NUMBER && f2 != com.bykv.vk.openvk.preload.a.d.b.STRING) {
            throw new IllegalStateException("Expected " + com.bykv.vk.openvk.preload.a.d.b.NUMBER + " but was " + f2 + t());
        }
        long d2 = ((p) g()).d();
        s();
        int i2 = this.f1754f;
        if (i2 > 0) {
            int[] iArr = this.f1756h;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
        }
        return d2;
    }

    @Override // com.bykv.vk.openvk.preload.a.d.a
    public final int n() throws IOException {
        com.bykv.vk.openvk.preload.a.d.b f2 = f();
        if (f2 != com.bykv.vk.openvk.preload.a.d.b.NUMBER && f2 != com.bykv.vk.openvk.preload.a.d.b.STRING) {
            throw new IllegalStateException("Expected " + com.bykv.vk.openvk.preload.a.d.b.NUMBER + " but was " + f2 + t());
        }
        int e2 = ((p) g()).e();
        s();
        int i2 = this.f1754f;
        if (i2 > 0) {
            int[] iArr = this.f1756h;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
        }
        return e2;
    }

    @Override // com.bykv.vk.openvk.preload.a.d.a, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f1753e = new Object[]{f1752d};
        this.f1754f = 1;
    }

    @Override // com.bykv.vk.openvk.preload.a.d.a
    public final void o() throws IOException {
        if (f() == com.bykv.vk.openvk.preload.a.d.b.NAME) {
            h();
            this.f1755g[this.f1754f - 2] = "null";
        } else {
            s();
            int i2 = this.f1754f;
            if (i2 > 0) {
                this.f1755g[i2 - 1] = "null";
            }
        }
        int i3 = this.f1754f;
        if (i3 > 0) {
            int[] iArr = this.f1756h;
            int i4 = i3 - 1;
            iArr[i4] = iArr[i4] + 1;
        }
    }

    @Override // com.bykv.vk.openvk.preload.a.d.a
    public final String toString() {
        return getClass().getSimpleName();
    }

    public final void a(Object obj) {
        int i2 = this.f1754f;
        Object[] objArr = this.f1753e;
        if (i2 == objArr.length) {
            int i3 = i2 * 2;
            this.f1753e = Arrays.copyOf(objArr, i3);
            this.f1756h = Arrays.copyOf(this.f1756h, i3);
            this.f1755g = (String[]) Arrays.copyOf(this.f1755g, i3);
        }
        Object[] objArr2 = this.f1753e;
        int i4 = this.f1754f;
        this.f1754f = i4 + 1;
        objArr2[i4] = obj;
    }

    @Override // com.bykv.vk.openvk.preload.a.d.a
    public final String p() {
        StringBuilder sb = new StringBuilder("$");
        int i2 = 0;
        while (i2 < this.f1754f) {
            Object[] objArr = this.f1753e;
            Object obj = objArr[i2];
            if (obj instanceof com.bykv.vk.openvk.preload.a.i) {
                i2++;
                if (objArr[i2] instanceof Iterator) {
                    sb.append(AbstractJsonLexerKt.BEGIN_LIST);
                    sb.append(this.f1756h[i2]);
                    sb.append(AbstractJsonLexerKt.END_LIST);
                }
            } else if (obj instanceof com.bykv.vk.openvk.preload.a.n) {
                i2++;
                if (objArr[i2] instanceof Iterator) {
                    sb.append('.');
                    String str = this.f1755g[i2];
                    if (str != null) {
                        sb.append(str);
                    }
                }
            }
            i2++;
        }
        return sb.toString();
    }

    private String t() {
        return " at path " + p();
    }
}
