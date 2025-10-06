package com.bykv.vk.openvk.preload.a.d;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.util.Arrays;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* compiled from: JsonWriter.java */
/* loaded from: classes.dex */
public class c implements Closeable, Flushable {

    /* renamed from: a, reason: collision with root package name */
    private static final String[] f1963a = new String[128];

    /* renamed from: b, reason: collision with root package name */
    private static final String[] f1964b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f1965c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f1966d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f1967e;

    /* renamed from: f, reason: collision with root package name */
    private final Writer f1968f;

    /* renamed from: g, reason: collision with root package name */
    private int[] f1969g = new int[32];

    /* renamed from: h, reason: collision with root package name */
    private int f1970h = 0;

    /* renamed from: i, reason: collision with root package name */
    private String f1971i;

    /* renamed from: j, reason: collision with root package name */
    private String f1972j;

    /* renamed from: k, reason: collision with root package name */
    private String f1973k;

    static {
        for (int i2 = 0; i2 <= 31; i2++) {
            f1963a[i2] = String.format("\\u%04x", Integer.valueOf(i2));
        }
        String[] strArr = f1963a;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        f1964b = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public c(Writer writer) {
        a(6);
        this.f1972j = ":";
        this.f1967e = true;
        if (writer == null) {
            throw new NullPointerException("out == null");
        }
        this.f1968f = writer;
    }

    public final void c(String str) {
        if (str.length() == 0) {
            this.f1971i = null;
            this.f1972j = ":";
        } else {
            this.f1971i = str;
            this.f1972j = ": ";
        }
    }

    public c a() throws IOException {
        g();
        return a(1, AbstractJsonLexerKt.BEGIN_LIST);
    }

    public c b() throws IOException {
        return a(1, 2, AbstractJsonLexerKt.END_LIST);
    }

    public c c() throws IOException {
        g();
        return a(3, AbstractJsonLexerKt.BEGIN_OBJ);
    }

    public c d() throws IOException {
        return a(3, 5, AbstractJsonLexerKt.END_OBJ);
    }

    private c a(int i2, char c2) throws IOException {
        j();
        a(i2);
        this.f1968f.write(c2);
        return this;
    }

    private c a(int i2, int i3, char c2) throws IOException {
        int f2 = f();
        if (f2 != i3 && f2 != i2) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.f1973k != null) {
            throw new IllegalStateException("Dangling name: " + this.f1973k);
        }
        this.f1970h--;
        if (f2 == i3) {
            h();
        }
        this.f1968f.write(c2);
        return this;
    }

    private void a(int i2) {
        int i3 = this.f1970h;
        int[] iArr = this.f1969g;
        if (i3 == iArr.length) {
            this.f1969g = Arrays.copyOf(iArr, i3 * 2);
        }
        int[] iArr2 = this.f1969g;
        int i4 = this.f1970h;
        this.f1970h = i4 + 1;
        iArr2[i4] = i2;
    }

    private int f() {
        int i2 = this.f1970h;
        if (i2 == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        return this.f1969g[i2 - 1];
    }

    private void b(int i2) {
        this.f1969g[this.f1970h - 1] = i2;
    }

    public c a(String str) throws IOException {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (this.f1973k != null) {
            throw new IllegalStateException();
        }
        if (this.f1970h == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f1973k = str;
        return this;
    }

    private void g() throws IOException {
        if (this.f1973k != null) {
            i();
            d(this.f1973k);
            this.f1973k = null;
        }
    }

    public c b(String str) throws IOException {
        if (str == null) {
            return e();
        }
        g();
        j();
        d(str);
        return this;
    }

    public c e() throws IOException {
        if (this.f1973k != null) {
            if (this.f1967e) {
                g();
            } else {
                this.f1973k = null;
                return this;
            }
        }
        j();
        this.f1968f.write("null");
        return this;
    }

    public c a(boolean z) throws IOException {
        g();
        j();
        this.f1968f.write(z ? com.ironsource.mediationsdk.metadata.a.f10009e : "false");
        return this;
    }

    public c a(Boolean bool) throws IOException {
        if (bool == null) {
            return e();
        }
        g();
        j();
        this.f1968f.write(bool.booleanValue() ? com.ironsource.mediationsdk.metadata.a.f10009e : "false");
        return this;
    }

    public c a(long j2) throws IOException {
        g();
        j();
        this.f1968f.write(Long.toString(j2));
        return this;
    }

    public c a(Number number) throws IOException {
        if (number == null) {
            return e();
        }
        g();
        String obj = number.toString();
        if (!this.f1965c && (obj.equals("-Infinity") || obj.equals("Infinity") || obj.equals("NaN"))) {
            throw new IllegalArgumentException("Numeric values must be finite, but was ".concat(String.valueOf(number)));
        }
        j();
        this.f1968f.append((CharSequence) obj);
        return this;
    }

    public void flush() throws IOException {
        if (this.f1970h == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f1968f.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f1968f.close();
        int i2 = this.f1970h;
        if (i2 > 1 || (i2 == 1 && this.f1969g[i2 - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f1970h = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void d(java.lang.String r9) throws java.io.IOException {
        /*
            r8 = this;
            boolean r0 = r8.f1966d
            if (r0 == 0) goto L7
            java.lang.String[] r0 = com.bykv.vk.openvk.preload.a.d.c.f1964b
            goto L9
        L7:
            java.lang.String[] r0 = com.bykv.vk.openvk.preload.a.d.c.f1963a
        L9:
            java.io.Writer r1 = r8.f1968f
            r2 = 34
            r1.write(r2)
            int r1 = r9.length()
            r3 = 0
            r4 = 0
        L16:
            if (r3 >= r1) goto L45
            char r5 = r9.charAt(r3)
            r6 = 128(0x80, float:1.794E-43)
            if (r5 >= r6) goto L25
            r5 = r0[r5]
            if (r5 != 0) goto L32
            goto L42
        L25:
            r6 = 8232(0x2028, float:1.1535E-41)
            if (r5 != r6) goto L2c
            java.lang.String r5 = "\\u2028"
            goto L32
        L2c:
            r6 = 8233(0x2029, float:1.1537E-41)
            if (r5 != r6) goto L42
            java.lang.String r5 = "\\u2029"
        L32:
            if (r4 >= r3) goto L3b
            java.io.Writer r6 = r8.f1968f
            int r7 = r3 - r4
            r6.write(r9, r4, r7)
        L3b:
            java.io.Writer r4 = r8.f1968f
            r4.write(r5)
            int r4 = r3 + 1
        L42:
            int r3 = r3 + 1
            goto L16
        L45:
            if (r4 >= r1) goto L4d
            java.io.Writer r0 = r8.f1968f
            int r1 = r1 - r4
            r0.write(r9, r4, r1)
        L4d:
            java.io.Writer r9 = r8.f1968f
            r9.write(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.openvk.preload.a.d.c.d(java.lang.String):void");
    }

    private void h() throws IOException {
        if (this.f1971i == null) {
            return;
        }
        this.f1968f.write(10);
        int i2 = this.f1970h;
        for (int i3 = 1; i3 < i2; i3++) {
            this.f1968f.write(this.f1971i);
        }
    }

    private void i() throws IOException {
        int f2 = f();
        if (f2 == 5) {
            this.f1968f.write(44);
        } else if (f2 != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        h();
        b(4);
    }

    private void j() throws IOException {
        int f2 = f();
        if (f2 == 1) {
            b(2);
            h();
            return;
        }
        if (f2 == 2) {
            this.f1968f.append(AbstractJsonLexerKt.COMMA);
            h();
        } else {
            if (f2 != 4) {
                if (f2 != 6) {
                    if (f2 == 7) {
                        if (!this.f1965c) {
                            throw new IllegalStateException("JSON must have only one top-level value.");
                        }
                    } else {
                        throw new IllegalStateException("Nesting problem.");
                    }
                }
                b(7);
                return;
            }
            this.f1968f.append((CharSequence) this.f1972j);
            b(5);
        }
    }
}
