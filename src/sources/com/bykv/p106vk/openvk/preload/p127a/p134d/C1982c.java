package com.bykv.p106vk.openvk.preload.p127a.p134d;

import com.ironsource.mediationsdk.metadata.C7069a;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.util.Arrays;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* compiled from: JsonWriter.java */
/* renamed from: com.bykv.vk.openvk.preload.a.d.c */
/* loaded from: classes.dex */
public class C1982c implements Closeable, Flushable {

    /* renamed from: a */
    private static final String[] f6463a = new String[128];

    /* renamed from: b */
    private static final String[] f6464b;

    /* renamed from: c */
    public boolean f6465c;

    /* renamed from: d */
    public boolean f6466d;

    /* renamed from: e */
    public boolean f6467e;

    /* renamed from: f */
    private final Writer f6468f;

    /* renamed from: g */
    private int[] f6469g = new int[32];

    /* renamed from: h */
    private int f6470h = 0;

    /* renamed from: i */
    private String f6471i;

    /* renamed from: j */
    private String f6472j;

    /* renamed from: k */
    private String f6473k;

    static {
        for (int i2 = 0; i2 <= 31; i2++) {
            f6463a[i2] = String.format("\\u%04x", Integer.valueOf(i2));
        }
        String[] strArr = f6463a;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        f6464b = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public C1982c(Writer writer) {
        m10874a(6);
        this.f6472j = ":";
        this.f6467e = true;
        if (writer == null) {
            throw new NullPointerException("out == null");
        }
        this.f6468f = writer;
    }

    /* renamed from: c */
    public final void m10882c(String str) {
        if (str.length() == 0) {
            this.f6471i = null;
            this.f6472j = ":";
        } else {
            this.f6471i = str;
            this.f6472j = ": ";
        }
    }

    /* renamed from: a */
    public C1982c mo10759a() throws IOException {
        m10878g();
        return m10872a(1, AbstractJsonLexerKt.BEGIN_LIST);
    }

    /* renamed from: b */
    public C1982c mo10765b() throws IOException {
        return m10873a(1, 2, AbstractJsonLexerKt.END_LIST);
    }

    /* renamed from: c */
    public C1982c mo10767c() throws IOException {
        m10878g();
        return m10872a(3, AbstractJsonLexerKt.BEGIN_OBJ);
    }

    /* renamed from: d */
    public C1982c mo10768d() throws IOException {
        return m10873a(3, 5, AbstractJsonLexerKt.END_OBJ);
    }

    /* renamed from: a */
    private C1982c m10872a(int i2, char c2) throws IOException {
        m10881j();
        m10874a(i2);
        this.f6468f.write(c2);
        return this;
    }

    /* renamed from: a */
    private C1982c m10873a(int i2, int i3, char c2) throws IOException {
        int m10877f = m10877f();
        if (m10877f != i3 && m10877f != i2) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.f6473k != null) {
            throw new IllegalStateException("Dangling name: " + this.f6473k);
        }
        this.f6470h--;
        if (m10877f == i3) {
            m10879h();
        }
        this.f6468f.write(c2);
        return this;
    }

    /* renamed from: a */
    private void m10874a(int i2) {
        int i3 = this.f6470h;
        int[] iArr = this.f6469g;
        if (i3 == iArr.length) {
            this.f6469g = Arrays.copyOf(iArr, i3 * 2);
        }
        int[] iArr2 = this.f6469g;
        int i4 = this.f6470h;
        this.f6470h = i4 + 1;
        iArr2[i4] = i2;
    }

    /* renamed from: f */
    private int m10877f() {
        int i2 = this.f6470h;
        if (i2 == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        return this.f6469g[i2 - 1];
    }

    /* renamed from: b */
    private void m10875b(int i2) {
        this.f6469g[this.f6470h - 1] = i2;
    }

    /* renamed from: a */
    public C1982c mo10763a(String str) throws IOException {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (this.f6473k != null) {
            throw new IllegalStateException();
        }
        if (this.f6470h == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f6473k = str;
        return this;
    }

    /* renamed from: g */
    private void m10878g() throws IOException {
        if (this.f6473k != null) {
            m10880i();
            m10876d(this.f6473k);
            this.f6473k = null;
        }
    }

    /* renamed from: b */
    public C1982c mo10766b(String str) throws IOException {
        if (str == null) {
            return mo10769e();
        }
        m10878g();
        m10881j();
        m10876d(str);
        return this;
    }

    /* renamed from: e */
    public C1982c mo10769e() throws IOException {
        if (this.f6473k != null) {
            if (this.f6467e) {
                m10878g();
            } else {
                this.f6473k = null;
                return this;
            }
        }
        m10881j();
        this.f6468f.write("null");
        return this;
    }

    /* renamed from: a */
    public C1982c mo10764a(boolean z) throws IOException {
        m10878g();
        m10881j();
        this.f6468f.write(z ? C7069a.f16126e : "false");
        return this;
    }

    /* renamed from: a */
    public C1982c mo10761a(Boolean bool) throws IOException {
        if (bool == null) {
            return mo10769e();
        }
        m10878g();
        m10881j();
        this.f6468f.write(bool.booleanValue() ? C7069a.f16126e : "false");
        return this;
    }

    /* renamed from: a */
    public C1982c mo10760a(long j2) throws IOException {
        m10878g();
        m10881j();
        this.f6468f.write(Long.toString(j2));
        return this;
    }

    /* renamed from: a */
    public C1982c mo10762a(Number number) throws IOException {
        if (number == null) {
            return mo10769e();
        }
        m10878g();
        String obj = number.toString();
        if (!this.f6465c && (obj.equals("-Infinity") || obj.equals("Infinity") || obj.equals("NaN"))) {
            throw new IllegalArgumentException("Numeric values must be finite, but was ".concat(String.valueOf(number)));
        }
        m10881j();
        this.f6468f.append((CharSequence) obj);
        return this;
    }

    public void flush() throws IOException {
        if (this.f6470h == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f6468f.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f6468f.close();
        int i2 = this.f6470h;
        if (i2 > 1 || (i2 == 1 && this.f6469g[i2 - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f6470h = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m10876d(java.lang.String r9) throws java.io.IOException {
        /*
            r8 = this;
            boolean r0 = r8.f6466d
            if (r0 == 0) goto L7
            java.lang.String[] r0 = com.bykv.p106vk.openvk.preload.p127a.p134d.C1982c.f6464b
            goto L9
        L7:
            java.lang.String[] r0 = com.bykv.p106vk.openvk.preload.p127a.p134d.C1982c.f6463a
        L9:
            java.io.Writer r1 = r8.f6468f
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
            java.io.Writer r6 = r8.f6468f
            int r7 = r3 - r4
            r6.write(r9, r4, r7)
        L3b:
            java.io.Writer r4 = r8.f6468f
            r4.write(r5)
            int r4 = r3 + 1
        L42:
            int r3 = r3 + 1
            goto L16
        L45:
            if (r4 >= r1) goto L4d
            java.io.Writer r0 = r8.f6468f
            int r1 = r1 - r4
            r0.write(r9, r4, r1)
        L4d:
            java.io.Writer r9 = r8.f6468f
            r9.write(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.p106vk.openvk.preload.p127a.p134d.C1982c.m10876d(java.lang.String):void");
    }

    /* renamed from: h */
    private void m10879h() throws IOException {
        if (this.f6471i == null) {
            return;
        }
        this.f6468f.write(10);
        int i2 = this.f6470h;
        for (int i3 = 1; i3 < i2; i3++) {
            this.f6468f.write(this.f6471i);
        }
    }

    /* renamed from: i */
    private void m10880i() throws IOException {
        int m10877f = m10877f();
        if (m10877f == 5) {
            this.f6468f.write(44);
        } else if (m10877f != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        m10879h();
        m10875b(4);
    }

    /* renamed from: j */
    private void m10881j() throws IOException {
        int m10877f = m10877f();
        if (m10877f == 1) {
            m10875b(2);
            m10879h();
            return;
        }
        if (m10877f == 2) {
            this.f6468f.append(AbstractJsonLexerKt.COMMA);
            m10879h();
        } else {
            if (m10877f != 4) {
                if (m10877f != 6) {
                    if (m10877f == 7) {
                        if (!this.f6465c) {
                            throw new IllegalStateException("JSON must have only one top-level value.");
                        }
                    } else {
                        throw new IllegalStateException("Nesting problem.");
                    }
                }
                m10875b(7);
                return;
            }
            this.f6468f.append((CharSequence) this.f6472j);
            m10875b(5);
        }
    }
}
