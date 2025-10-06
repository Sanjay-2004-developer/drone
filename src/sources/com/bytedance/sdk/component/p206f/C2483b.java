package com.bytedance.sdk.component.p206f;

import com.bytedance.sdk.component.p173b.p174a.C2339j;
import java.io.File;
import java.util.Map;

/* compiled from: NetResponse.java */
/* renamed from: com.bytedance.sdk.component.f.b */
/* loaded from: classes2.dex */
public class C2483b {

    /* renamed from: a */
    final int f8543a;

    /* renamed from: b */
    final String f8544b;

    /* renamed from: c */
    final Map<String, String> f8545c;

    /* renamed from: d */
    final String f8546d;

    /* renamed from: e */
    final long f8547e;

    /* renamed from: f */
    final long f8548f;

    /* renamed from: g */
    C2339j f8549g;

    /* renamed from: i */
    private final boolean f8551i;

    /* renamed from: h */
    private File f8550h = null;

    /* renamed from: j */
    private byte[] f8552j = null;

    public C2483b(boolean z, int i2, String str, Map<String, String> map, String str2, long j2, long j3) {
        this.f8551i = z;
        this.f8543a = i2;
        this.f8544b = str;
        this.f8545c = map;
        this.f8546d = str2;
        this.f8547e = j2;
        this.f8548f = j3;
    }

    /* renamed from: a */
    public int m13221a() {
        return this.f8543a;
    }

    /* renamed from: b */
    public String m13225b() {
        return this.f8544b;
    }

    /* renamed from: c */
    public Map<String, String> m13226c() {
        return this.f8545c;
    }

    /* renamed from: d */
    public String m13227d() {
        return this.f8546d;
    }

    /* renamed from: e */
    public File m13228e() {
        return this.f8550h;
    }

    /* renamed from: a */
    public void m13223a(File file) {
        this.f8550h = file;
    }

    /* renamed from: f */
    public boolean m13229f() {
        return this.f8551i;
    }

    /* renamed from: g */
    public long m13230g() {
        return this.f8547e - this.f8548f;
    }

    /* renamed from: a */
    public void m13224a(byte[] bArr) {
        this.f8552j = bArr;
    }

    /* renamed from: a */
    public void m13222a(C2339j c2339j) {
        this.f8549g = c2339j;
    }
}
