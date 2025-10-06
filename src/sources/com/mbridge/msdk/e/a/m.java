package com.mbridge.msdk.e.a;

import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.e.a.a;
import com.mbridge.msdk.e.a.o;
import com.mbridge.msdk.e.a.v;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Collections;
import java.util.Map;
import kotlin.text.Typography;

/* compiled from: Request.java */
/* loaded from: classes3.dex */
public abstract class m<T> implements Comparable<m<T>> {

    /* renamed from: a, reason: collision with root package name */
    private c f13094a;

    /* renamed from: b, reason: collision with root package name */
    private String f13095b;

    /* renamed from: c, reason: collision with root package name */
    private p f13096c;

    /* renamed from: d, reason: collision with root package name */
    private final v.a f13097d;

    /* renamed from: e, reason: collision with root package name */
    private final int f13098e;

    /* renamed from: f, reason: collision with root package name */
    private final String f13099f;

    /* renamed from: g, reason: collision with root package name */
    private final int f13100g;

    /* renamed from: h, reason: collision with root package name */
    private final int f13101h;

    /* renamed from: i, reason: collision with root package name */
    private final Object f13102i;

    /* renamed from: j, reason: collision with root package name */
    private o.a f13103j;

    /* renamed from: k, reason: collision with root package name */
    private Integer f13104k;

    /* renamed from: l, reason: collision with root package name */
    private n f13105l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f13106m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f13107n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f13108o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f13109p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f13110q;

    /* renamed from: r, reason: collision with root package name */
    private r f13111r;

    /* renamed from: s, reason: collision with root package name */
    private a.C0257a f13112s;
    private a t;

    /* compiled from: Request.java */
    interface a {
        void a(m<?> mVar);

        void a(m<?> mVar, o<?> oVar);
    }

    /* compiled from: Request.java */
    public enum b {
        LOW,
        NORMAL,
        HIGH,
        IMMEDIATE
    }

    protected abstract o<T> a(k kVar);

    protected abstract void a(T t);

    protected Map<String, String> b() {
        return null;
    }

    public final String m() {
        return "application/x-www-form-urlencoded; charset=UTF-8";
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(Object obj) {
        m mVar = (m) obj;
        b d2 = d();
        b d3 = mVar.d();
        return d2 == d3 ? this.f13104k.intValue() - mVar.f13104k.intValue() : d3.ordinal() - d2.ordinal();
    }

    public m(int i2, String str) {
        this(i2, str, 0);
    }

    public m(int i2, String str, int i3) {
        Uri parse;
        String host;
        this.f13097d = null;
        this.f13102i = new Object();
        int i4 = 0;
        this.f13106m = false;
        this.f13107n = false;
        this.f13108o = false;
        this.f13109p = false;
        this.f13110q = false;
        this.f13112s = null;
        this.f13098e = i2;
        this.f13099f = str;
        this.f13100g = i3;
        this.f13111r = new e();
        if (!TextUtils.isEmpty(str) && (parse = Uri.parse(str)) != null && (host = parse.getHost()) != null) {
            i4 = host.hashCode();
        }
        this.f13101h = i4;
    }

    public final void a(o.a aVar) {
        this.f13103j = aVar;
    }

    public final int e() {
        return this.f13100g;
    }

    public final int f() {
        return this.f13098e;
    }

    public final int g() {
        return this.f13101h;
    }

    final void a(String str) {
        n nVar = this.f13105l;
        if (nVar != null) {
            nVar.b(this);
        }
    }

    final void a(int i2) {
        n nVar = this.f13105l;
        if (nVar != null) {
            nVar.a(this, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final m<?> a(n nVar) {
        this.f13105l = nVar;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final m<?> b(int i2) {
        this.f13104k = Integer.valueOf(i2);
        return this;
    }

    public final String h() {
        return this.f13099f;
    }

    public final String i() {
        if (!TextUtils.isEmpty(this.f13095b)) {
            return this.f13095b;
        }
        if (this.f13094a == null) {
            this.f13094a = new com.mbridge.msdk.e.a.a.d();
        }
        String a2 = this.f13094a.a(this);
        this.f13095b = a2;
        return a2;
    }

    public final p j() {
        return this.f13096c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final m<?> a(a.C0257a c0257a) {
        this.f13112s = c0257a;
        return this;
    }

    public final a.C0257a k() {
        return this.f13112s;
    }

    public final boolean l() {
        boolean z;
        synchronized (this.f13102i) {
            z = this.f13107n;
        }
        return z;
    }

    public Map<String, String> c() {
        return Collections.emptyMap();
    }

    public final byte[] n() {
        Map<String, String> b2 = b();
        if (b2 == null || b2.size() <= 0) {
            return null;
        }
        return a(b2, C.UTF8_NAME);
    }

    private byte[] a(Map<String, String> map, String str) {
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
    public final m<?> a(boolean z) {
        this.f13106m = z;
        return this;
    }

    public final boolean o() {
        return this.f13106m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final m<?> b(boolean z) {
        this.f13109p = z;
        return this;
    }

    public final boolean p() {
        return this.f13109p;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final m<?> c(boolean z) {
        this.f13110q = z;
        return this;
    }

    public final boolean q() {
        return this.f13110q;
    }

    public b d() {
        return b.NORMAL;
    }

    public final int r() {
        return a().a();
    }

    public r a() {
        return this.f13111r;
    }

    public final void s() {
        synchronized (this.f13102i) {
            this.f13108o = true;
        }
    }

    public final boolean t() {
        boolean z;
        synchronized (this.f13102i) {
            z = this.f13108o;
        }
        return z;
    }

    public final void a(u uVar) {
        o.a aVar;
        synchronized (this.f13102i) {
            aVar = this.f13103j;
        }
        if (aVar != null) {
            aVar.a(uVar);
        }
    }

    final void a(a aVar) {
        synchronized (this.f13102i) {
            this.t = aVar;
        }
    }

    final void a(o<?> oVar) {
        a aVar;
        synchronized (this.f13102i) {
            aVar = this.t;
        }
        if (aVar != null) {
            aVar.a(this, oVar);
        }
    }

    final void u() {
        a aVar;
        synchronized (this.f13102i) {
            aVar = this.t;
        }
        if (aVar != null) {
            aVar.a(this);
        }
    }

    public String toString() {
        String str = "0x" + Integer.toHexString(this.f13101h);
        StringBuilder sb = new StringBuilder();
        sb.append(l() ? "[X] " : "[ ] ");
        sb.append(this.f13099f);
        sb.append(" ");
        sb.append(str);
        sb.append(" ");
        sb.append(d());
        sb.append(" ");
        sb.append(this.f13104k);
        return sb.toString();
    }
}
