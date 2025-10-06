package com.bykv.p106vk.openvk.preload.p127a.p129b.p130a;

import com.bykv.p106vk.openvk.preload.p127a.C1988i;
import com.bykv.p106vk.openvk.preload.p127a.C1992m;
import com.bykv.p106vk.openvk.preload.p127a.C1993n;
import com.bykv.p106vk.openvk.preload.p127a.C1995p;
import com.bykv.p106vk.openvk.preload.p127a.p134d.C1980a;
import com.bykv.p106vk.openvk.preload.p127a.p134d.EnumC1981b;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* compiled from: JsonTreeReader.java */
/* renamed from: com.bykv.vk.openvk.preload.a.b.a.e */
/* loaded from: classes.dex */
public final class C1953e extends C1980a {

    /* renamed from: c */
    private static final Reader f6218c = new Reader() { // from class: com.bykv.vk.openvk.preload.a.b.a.e.1
        @Override // java.io.Reader
        public final int read(char[] cArr, int i2, int i3) throws IOException {
            throw new AssertionError();
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            throw new AssertionError();
        }
    };

    /* renamed from: d */
    private static final Object f6219d = new Object();

    /* renamed from: e */
    private Object[] f6220e;

    /* renamed from: f */
    private int f6221f;

    /* renamed from: g */
    private String[] f6222g;

    /* renamed from: h */
    private int[] f6223h;

    @Override // com.bykv.p106vk.openvk.preload.p127a.p134d.C1980a
    /* renamed from: a */
    public final void mo10739a() throws IOException {
        m10740a(EnumC1981b.BEGIN_ARRAY);
        m10741a(((C1988i) m10747g()).iterator());
        this.f6223h[this.f6221f - 1] = 0;
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.p134d.C1980a
    /* renamed from: b */
    public final void mo10742b() throws IOException {
        m10740a(EnumC1981b.END_ARRAY);
        m10737s();
        m10737s();
        int i2 = this.f6221f;
        if (i2 > 0) {
            int[] iArr = this.f6223h;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
        }
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.p134d.C1980a
    /* renamed from: c */
    public final void mo10743c() throws IOException {
        m10740a(EnumC1981b.BEGIN_OBJECT);
        m10741a(((C1993n) m10747g()).f6519a.entrySet().iterator());
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.p134d.C1980a
    /* renamed from: d */
    public final void mo10744d() throws IOException {
        m10740a(EnumC1981b.END_OBJECT);
        m10737s();
        m10737s();
        int i2 = this.f6221f;
        if (i2 > 0) {
            int[] iArr = this.f6223h;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
        }
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.p134d.C1980a
    /* renamed from: e */
    public final boolean mo10745e() throws IOException {
        EnumC1981b mo10746f = mo10746f();
        return (mo10746f == EnumC1981b.END_OBJECT || mo10746f == EnumC1981b.END_ARRAY) ? false : true;
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.p134d.C1980a
    /* renamed from: f */
    public final EnumC1981b mo10746f() throws IOException {
        while (this.f6221f != 0) {
            Object m10747g = m10747g();
            if (m10747g instanceof Iterator) {
                boolean z = this.f6220e[this.f6221f - 2] instanceof C1993n;
                Iterator it = (Iterator) m10747g;
                if (!it.hasNext()) {
                    return z ? EnumC1981b.END_OBJECT : EnumC1981b.END_ARRAY;
                }
                if (z) {
                    return EnumC1981b.NAME;
                }
                m10741a(it.next());
            } else {
                if (m10747g instanceof C1993n) {
                    return EnumC1981b.BEGIN_OBJECT;
                }
                if (m10747g instanceof C1988i) {
                    return EnumC1981b.BEGIN_ARRAY;
                }
                if (m10747g instanceof C1995p) {
                    C1995p c1995p = (C1995p) m10747g;
                    if (c1995p.f6520a instanceof String) {
                        return EnumC1981b.STRING;
                    }
                    if (c1995p.f6520a instanceof Boolean) {
                        return EnumC1981b.BOOLEAN;
                    }
                    if (c1995p.f6520a instanceof Number) {
                        return EnumC1981b.NUMBER;
                    }
                    throw new AssertionError();
                }
                if (m10747g instanceof C1992m) {
                    return EnumC1981b.NULL;
                }
                if (m10747g == f6219d) {
                    throw new IllegalStateException("JsonReader is closed");
                }
                throw new AssertionError();
            }
        }
        return EnumC1981b.END_DOCUMENT;
    }

    /* renamed from: g */
    public final Object m10747g() {
        return this.f6220e[this.f6221f - 1];
    }

    /* renamed from: s */
    private Object m10737s() {
        Object[] objArr = this.f6220e;
        int i2 = this.f6221f - 1;
        this.f6221f = i2;
        Object obj = objArr[i2];
        objArr[i2] = null;
        return obj;
    }

    /* renamed from: a */
    public final void m10740a(EnumC1981b enumC1981b) throws IOException {
        if (mo10746f() == enumC1981b) {
            return;
        }
        throw new IllegalStateException("Expected " + enumC1981b + " but was " + mo10746f() + m10738t());
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.p134d.C1980a
    /* renamed from: h */
    public final String mo10748h() throws IOException {
        m10740a(EnumC1981b.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) m10747g()).next();
        String str = (String) entry.getKey();
        this.f6222g[this.f6221f - 1] = str;
        m10741a(entry.getValue());
        return str;
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.p134d.C1980a
    /* renamed from: i */
    public final String mo10749i() throws IOException {
        EnumC1981b mo10746f = mo10746f();
        if (mo10746f != EnumC1981b.STRING && mo10746f != EnumC1981b.NUMBER) {
            throw new IllegalStateException("Expected " + EnumC1981b.STRING + " but was " + mo10746f + m10738t());
        }
        String mo10901b = ((C1995p) m10737s()).mo10901b();
        int i2 = this.f6221f;
        if (i2 > 0) {
            int[] iArr = this.f6223h;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
        }
        return mo10901b;
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.p134d.C1980a
    /* renamed from: j */
    public final boolean mo10750j() throws IOException {
        m10740a(EnumC1981b.BOOLEAN);
        boolean mo10905f = ((C1995p) m10737s()).mo10905f();
        int i2 = this.f6221f;
        if (i2 > 0) {
            int[] iArr = this.f6223h;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
        }
        return mo10905f;
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.p134d.C1980a
    /* renamed from: k */
    public final void mo10751k() throws IOException {
        m10740a(EnumC1981b.NULL);
        m10737s();
        int i2 = this.f6221f;
        if (i2 > 0) {
            int[] iArr = this.f6223h;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
        }
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.p134d.C1980a
    /* renamed from: l */
    public final double mo10752l() throws IOException {
        EnumC1981b mo10746f = mo10746f();
        if (mo10746f != EnumC1981b.NUMBER && mo10746f != EnumC1981b.STRING) {
            throw new IllegalStateException("Expected " + EnumC1981b.NUMBER + " but was " + mo10746f + m10738t());
        }
        double mo10902c = ((C1995p) m10747g()).mo10902c();
        if (!this.f6437a && (Double.isNaN(mo10902c) || Double.isInfinite(mo10902c))) {
            throw new NumberFormatException("JSON forbids NaN and infinities: ".concat(String.valueOf(mo10902c)));
        }
        m10737s();
        int i2 = this.f6221f;
        if (i2 > 0) {
            int[] iArr = this.f6223h;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
        }
        return mo10902c;
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.p134d.C1980a
    /* renamed from: m */
    public final long mo10753m() throws IOException {
        EnumC1981b mo10746f = mo10746f();
        if (mo10746f != EnumC1981b.NUMBER && mo10746f != EnumC1981b.STRING) {
            throw new IllegalStateException("Expected " + EnumC1981b.NUMBER + " but was " + mo10746f + m10738t());
        }
        long mo10903d = ((C1995p) m10747g()).mo10903d();
        m10737s();
        int i2 = this.f6221f;
        if (i2 > 0) {
            int[] iArr = this.f6223h;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
        }
        return mo10903d;
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.p134d.C1980a
    /* renamed from: n */
    public final int mo10754n() throws IOException {
        EnumC1981b mo10746f = mo10746f();
        if (mo10746f != EnumC1981b.NUMBER && mo10746f != EnumC1981b.STRING) {
            throw new IllegalStateException("Expected " + EnumC1981b.NUMBER + " but was " + mo10746f + m10738t());
        }
        int mo10904e = ((C1995p) m10747g()).mo10904e();
        m10737s();
        int i2 = this.f6221f;
        if (i2 > 0) {
            int[] iArr = this.f6223h;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
        }
        return mo10904e;
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.p134d.C1980a, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f6220e = new Object[]{f6219d};
        this.f6221f = 1;
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.p134d.C1980a
    /* renamed from: o */
    public final void mo10755o() throws IOException {
        if (mo10746f() == EnumC1981b.NAME) {
            mo10748h();
            this.f6222g[this.f6221f - 2] = "null";
        } else {
            m10737s();
            int i2 = this.f6221f;
            if (i2 > 0) {
                this.f6222g[i2 - 1] = "null";
            }
        }
        int i3 = this.f6221f;
        if (i3 > 0) {
            int[] iArr = this.f6223h;
            int i4 = i3 - 1;
            iArr[i4] = iArr[i4] + 1;
        }
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.p134d.C1980a
    public final String toString() {
        return getClass().getSimpleName();
    }

    /* renamed from: a */
    public final void m10741a(Object obj) {
        int i2 = this.f6221f;
        Object[] objArr = this.f6220e;
        if (i2 == objArr.length) {
            int i3 = i2 * 2;
            this.f6220e = Arrays.copyOf(objArr, i3);
            this.f6223h = Arrays.copyOf(this.f6223h, i3);
            this.f6222g = (String[]) Arrays.copyOf(this.f6222g, i3);
        }
        Object[] objArr2 = this.f6220e;
        int i4 = this.f6221f;
        this.f6221f = i4 + 1;
        objArr2[i4] = obj;
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.p134d.C1980a
    /* renamed from: p */
    public final String mo10756p() {
        StringBuilder sb = new StringBuilder("$");
        int i2 = 0;
        while (i2 < this.f6221f) {
            Object[] objArr = this.f6220e;
            Object obj = objArr[i2];
            if (obj instanceof C1988i) {
                i2++;
                if (objArr[i2] instanceof Iterator) {
                    sb.append(AbstractJsonLexerKt.BEGIN_LIST);
                    sb.append(this.f6223h[i2]);
                    sb.append(AbstractJsonLexerKt.END_LIST);
                }
            } else if (obj instanceof C1993n) {
                i2++;
                if (objArr[i2] instanceof Iterator) {
                    sb.append('.');
                    String str = this.f6222g[i2];
                    if (str != null) {
                        sb.append(str);
                    }
                }
            }
            i2++;
        }
        return sb.toString();
    }

    /* renamed from: t */
    private String m10738t() {
        return " at path " + mo10756p();
    }
}
