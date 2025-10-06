package com.bykv.p106vk.openvk.preload.p127a.p129b.p130a;

import com.bykv.p106vk.openvk.preload.p127a.AbstractC1990k;
import com.bykv.p106vk.openvk.preload.p127a.C1988i;
import com.bykv.p106vk.openvk.preload.p127a.C1992m;
import com.bykv.p106vk.openvk.preload.p127a.C1993n;
import com.bykv.p106vk.openvk.preload.p127a.C1995p;
import com.bykv.p106vk.openvk.preload.p127a.p134d.C1982c;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;

/* compiled from: JsonTreeWriter.java */
/* renamed from: com.bykv.vk.openvk.preload.a.b.a.f */
/* loaded from: classes.dex */
public final class C1954f extends C1982c {

    /* renamed from: f */
    private static final Writer f6224f = new Writer() { // from class: com.bykv.vk.openvk.preload.a.b.a.f.1
        @Override // java.io.Writer
        public final void write(char[] cArr, int i2, int i3) {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Flushable
        public final void flush() throws IOException {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            throw new AssertionError();
        }
    };

    /* renamed from: g */
    private static final C1995p f6225g = new C1995p("closed");

    /* renamed from: a */
    public final List<AbstractC1990k> f6226a;

    /* renamed from: b */
    public AbstractC1990k f6227b;

    /* renamed from: h */
    private String f6228h;

    @Override // com.bykv.p106vk.openvk.preload.p127a.p134d.C1982c, java.io.Flushable
    public final void flush() throws IOException {
    }

    public C1954f() {
        super(f6224f);
        this.f6226a = new ArrayList();
        this.f6227b = C1992m.f6518a;
    }

    /* renamed from: f */
    private AbstractC1990k m10758f() {
        return this.f6226a.get(r0.size() - 1);
    }

    /* renamed from: a */
    private void m10757a(AbstractC1990k abstractC1990k) {
        if (this.f6228h == null) {
            if (this.f6226a.isEmpty()) {
                this.f6227b = abstractC1990k;
                return;
            }
            AbstractC1990k m10758f = m10758f();
            if (m10758f instanceof C1988i) {
                ((C1988i) m10758f).m10900a(abstractC1990k);
                return;
            }
            throw new IllegalStateException();
        }
        if (!(abstractC1990k instanceof C1992m) || this.f6467e) {
            ((C1993n) m10758f()).m10908a(this.f6228h, abstractC1990k);
        }
        this.f6228h = null;
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.p134d.C1982c
    /* renamed from: a */
    public final C1982c mo10759a() throws IOException {
        C1988i c1988i = new C1988i();
        m10757a(c1988i);
        this.f6226a.add(c1988i);
        return this;
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.p134d.C1982c
    /* renamed from: b */
    public final C1982c mo10765b() throws IOException {
        if (this.f6226a.isEmpty() || this.f6228h != null) {
            throw new IllegalStateException();
        }
        if (m10758f() instanceof C1988i) {
            this.f6226a.remove(r0.size() - 1);
            return this;
        }
        throw new IllegalStateException();
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.p134d.C1982c
    /* renamed from: c */
    public final C1982c mo10767c() throws IOException {
        C1993n c1993n = new C1993n();
        m10757a(c1993n);
        this.f6226a.add(c1993n);
        return this;
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.p134d.C1982c
    /* renamed from: d */
    public final C1982c mo10768d() throws IOException {
        if (this.f6226a.isEmpty() || this.f6228h != null) {
            throw new IllegalStateException();
        }
        if (m10758f() instanceof C1993n) {
            this.f6226a.remove(r0.size() - 1);
            return this;
        }
        throw new IllegalStateException();
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.p134d.C1982c
    /* renamed from: a */
    public final C1982c mo10763a(String str) throws IOException {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (this.f6226a.isEmpty() || this.f6228h != null) {
            throw new IllegalStateException();
        }
        if (m10758f() instanceof C1993n) {
            this.f6228h = str;
            return this;
        }
        throw new IllegalStateException();
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.p134d.C1982c
    /* renamed from: b */
    public final C1982c mo10766b(String str) throws IOException {
        if (str == null) {
            return mo10769e();
        }
        m10757a(new C1995p(str));
        return this;
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.p134d.C1982c
    /* renamed from: e */
    public final C1982c mo10769e() throws IOException {
        m10757a(C1992m.f6518a);
        return this;
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.p134d.C1982c
    /* renamed from: a */
    public final C1982c mo10764a(boolean z) throws IOException {
        m10757a(new C1995p(Boolean.valueOf(z)));
        return this;
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.p134d.C1982c
    /* renamed from: a */
    public final C1982c mo10761a(Boolean bool) throws IOException {
        if (bool == null) {
            return mo10769e();
        }
        m10757a(new C1995p(bool));
        return this;
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.p134d.C1982c
    /* renamed from: a */
    public final C1982c mo10760a(long j2) throws IOException {
        m10757a(new C1995p(Long.valueOf(j2)));
        return this;
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.p134d.C1982c
    /* renamed from: a */
    public final C1982c mo10762a(Number number) throws IOException {
        if (number == null) {
            return mo10769e();
        }
        if (!this.f6465c) {
            double doubleValue = number.doubleValue();
            if (Double.isNaN(doubleValue) || Double.isInfinite(doubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: ".concat(String.valueOf(number)));
            }
        }
        m10757a(new C1995p(number));
        return this;
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.p134d.C1982c, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (!this.f6226a.isEmpty()) {
            throw new IOException("Incomplete document");
        }
        this.f6226a.add(f6225g);
    }
}
