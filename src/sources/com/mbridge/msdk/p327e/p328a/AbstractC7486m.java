package com.mbridge.msdk.p327e.p328a;

import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.p327e.p328a.C7488o;
import com.mbridge.msdk.p327e.p328a.C7495v;
import com.mbridge.msdk.p327e.p328a.InterfaceC7463a;
import com.mbridge.msdk.p327e.p328a.p329a.C7467d;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Collections;
import java.util.Map;
import kotlin.text.Typography;

/* compiled from: Request.java */
/* renamed from: com.mbridge.msdk.e.a.m */
/* loaded from: classes3.dex */
public abstract class AbstractC7486m<T> implements Comparable<AbstractC7486m<T>> {

    /* renamed from: a */
    private InterfaceC7476c f19902a;

    /* renamed from: b */
    private String f19903b;

    /* renamed from: c */
    private InterfaceC7489p f19904c;

    /* renamed from: d */
    private final C7495v.a f19905d;

    /* renamed from: e */
    private final int f19906e;

    /* renamed from: f */
    private final String f19907f;

    /* renamed from: g */
    private final int f19908g;

    /* renamed from: h */
    private final int f19909h;

    /* renamed from: i */
    private final Object f19910i;

    /* renamed from: j */
    private C7488o.a f19911j;

    /* renamed from: k */
    private Integer f19912k;

    /* renamed from: l */
    private C7487n f19913l;

    /* renamed from: m */
    private boolean f19914m;

    /* renamed from: n */
    private boolean f19915n;

    /* renamed from: o */
    private boolean f19916o;

    /* renamed from: p */
    private boolean f19917p;

    /* renamed from: q */
    private boolean f19918q;

    /* renamed from: r */
    private InterfaceC7491r f19919r;

    /* renamed from: s */
    private InterfaceC7463a.a f19920s;

    /* renamed from: t */
    private a f19921t;

    /* compiled from: Request.java */
    /* renamed from: com.mbridge.msdk.e.a.m$a */
    interface a {
        /* renamed from: a */
        void mo24872a(AbstractC7486m<?> abstractC7486m);

        /* renamed from: a */
        void mo24873a(AbstractC7486m<?> abstractC7486m, C7488o<?> c7488o);
    }

    /* compiled from: Request.java */
    /* renamed from: com.mbridge.msdk.e.a.m$b */
    public enum b {
        LOW,
        NORMAL,
        HIGH,
        IMMEDIATE
    }

    /* renamed from: a */
    protected abstract C7488o<T> mo24840a(C7484k c7484k);

    /* renamed from: a */
    protected abstract void mo24847a(T t);

    /* renamed from: b */
    protected Map<String, String> mo24851b() {
        return null;
    }

    /* renamed from: m */
    public final String m24863m() {
        return "application/x-www-form-urlencoded; charset=UTF-8";
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(Object obj) {
        AbstractC7486m abstractC7486m = (AbstractC7486m) obj;
        b mo24854d = mo24854d();
        b mo24854d2 = abstractC7486m.mo24854d();
        return mo24854d == mo24854d2 ? this.f19912k.intValue() - abstractC7486m.f19912k.intValue() : mo24854d2.ordinal() - mo24854d.ordinal();
    }

    public AbstractC7486m(int i2, String str) {
        this(i2, str, 0);
    }

    public AbstractC7486m(int i2, String str, int i3) {
        Uri parse;
        String host;
        this.f19905d = null;
        this.f19910i = new Object();
        int i4 = 0;
        this.f19914m = false;
        this.f19915n = false;
        this.f19916o = false;
        this.f19917p = false;
        this.f19918q = false;
        this.f19920s = null;
        this.f19906e = i2;
        this.f19907f = str;
        this.f19908g = i3;
        this.f19919r = new C7478e();
        if (!TextUtils.isEmpty(str) && (parse = Uri.parse(str)) != null && (host = parse.getHost()) != null) {
            i4 = host.hashCode();
        }
        this.f19909h = i4;
    }

    /* renamed from: a */
    public final void m24844a(C7488o.a aVar) {
        this.f19911j = aVar;
    }

    /* renamed from: e */
    public final int m24855e() {
        return this.f19908g;
    }

    /* renamed from: f */
    public final int m24856f() {
        return this.f19906e;
    }

    /* renamed from: g */
    public final int m24857g() {
        return this.f19909h;
    }

    /* renamed from: a */
    final void m24848a(String str) {
        C7487n c7487n = this.f19913l;
        if (c7487n != null) {
            c7487n.m24877b(this);
        }
    }

    /* renamed from: a */
    final void m24842a(int i2) {
        C7487n c7487n = this.f19913l;
        if (c7487n != null) {
            c7487n.m24876a(this, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final AbstractC7486m<?> m24838a(C7487n c7487n) {
        this.f19913l = c7487n;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public final AbstractC7486m<?> m24849b(int i2) {
        this.f19912k = Integer.valueOf(i2);
        return this;
    }

    /* renamed from: h */
    public final String m24858h() {
        return this.f19907f;
    }

    /* renamed from: i */
    public final String m24859i() {
        if (!TextUtils.isEmpty(this.f19903b)) {
            return this.f19903b;
        }
        if (this.f19902a == null) {
            this.f19902a = new C7467d();
        }
        String mo24803a = this.f19902a.mo24803a(this);
        this.f19903b = mo24803a;
        return mo24803a;
    }

    /* renamed from: j */
    public final InterfaceC7489p m24860j() {
        return this.f19904c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final AbstractC7486m<?> m24837a(InterfaceC7463a.a aVar) {
        this.f19920s = aVar;
        return this;
    }

    /* renamed from: k */
    public final InterfaceC7463a.a m24861k() {
        return this.f19920s;
    }

    /* renamed from: l */
    public final boolean m24862l() {
        boolean z;
        synchronized (this.f19910i) {
            z = this.f19915n;
        }
        return z;
    }

    /* renamed from: c */
    public Map<String, String> mo24853c() {
        return Collections.emptyMap();
    }

    /* renamed from: n */
    public final byte[] m24864n() {
        Map<String, String> mo24851b = mo24851b();
        if (mo24851b == null || mo24851b.size() <= 0) {
            return null;
        }
        return m24836a(mo24851b, C7963C.UTF8_NAME);
    }

    /* renamed from: a */
    private byte[] m24836a(Map<String, String> map, String str) {
        StringBuilder sb = new StringBuilder();
        try {
            int i2 = 0;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                i2++;
                if (entry.getKey() == null || entry.getValue() == null) {
                    throw new IllegalArgumentException(String.format("Request#getParams() or Request#getPostParams() returned a map containing a null key or value: (%s, %s). All keys and values must be non-null.", entry.getKey(), entry.getValue()));
                }
                sb.append(URLEncoder.encode(entry.getKey(), str));
                sb.append('=');
                sb.append(URLEncoder.encode(entry.getValue(), str));
                if (i2 <= map.size() - 1) {
                    sb.append(Typography.amp);
                }
            }
            return sb.toString().getBytes(str);
        } catch (UnsupportedEncodingException e2) {
            throw new RuntimeException("Encoding not supported: " + str, e2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final AbstractC7486m<?> m24839a(boolean z) {
        this.f19914m = z;
        return this;
    }

    /* renamed from: o */
    public final boolean m24865o() {
        return this.f19914m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public final AbstractC7486m<?> m24850b(boolean z) {
        this.f19917p = z;
        return this;
    }

    /* renamed from: p */
    public final boolean m24866p() {
        return this.f19917p;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public final AbstractC7486m<?> m24852c(boolean z) {
        this.f19918q = z;
        return this;
    }

    /* renamed from: q */
    public final boolean m24867q() {
        return this.f19918q;
    }

    /* renamed from: d */
    public b mo24854d() {
        return b.NORMAL;
    }

    /* renamed from: r */
    public final int m24868r() {
        return mo24841a().mo24826a();
    }

    /* renamed from: a */
    public InterfaceC7491r mo24841a() {
        return this.f19919r;
    }

    /* renamed from: s */
    public final void m24869s() {
        synchronized (this.f19910i) {
            this.f19916o = true;
        }
    }

    /* renamed from: t */
    public final boolean m24870t() {
        boolean z;
        synchronized (this.f19910i) {
            z = this.f19916o;
        }
        return z;
    }

    /* renamed from: a */
    public final void m24846a(C7494u c7494u) {
        C7488o.a aVar;
        synchronized (this.f19910i) {
            aVar = this.f19911j;
        }
        if (aVar != null) {
            aVar.mo24883a(c7494u);
        }
    }

    /* renamed from: a */
    final void m24843a(a aVar) {
        synchronized (this.f19910i) {
            this.f19921t = aVar;
        }
    }

    /* renamed from: a */
    final void m24845a(C7488o<?> c7488o) {
        a aVar;
        synchronized (this.f19910i) {
            aVar = this.f19921t;
        }
        if (aVar != null) {
            aVar.mo24873a(this, c7488o);
        }
    }

    /* renamed from: u */
    final void m24871u() {
        a aVar;
        synchronized (this.f19910i) {
            aVar = this.f19921t;
        }
        if (aVar != null) {
            aVar.mo24872a(this);
        }
    }

    public String toString() {
        String str = "0x" + Integer.toHexString(this.f19909h);
        StringBuilder sb = new StringBuilder();
        sb.append(m24862l() ? "[X] " : "[ ] ");
        sb.append(this.f19907f);
        sb.append(" ");
        sb.append(str);
        sb.append(" ");
        sb.append(mo24854d());
        sb.append(" ");
        sb.append(this.f19912k);
        return sb.toString();
    }
}
