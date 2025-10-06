package com.bytedance.sdk.component.f;

import com.bytedance.sdk.component.b.a.j;
import java.io.File;
import java.util.Map;

/* compiled from: NetResponse.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    final int f3845a;

    /* renamed from: b, reason: collision with root package name */
    final String f3846b;

    /* renamed from: c, reason: collision with root package name */
    final Map<String, String> f3847c;

    /* renamed from: d, reason: collision with root package name */
    final String f3848d;

    /* renamed from: e, reason: collision with root package name */
    final long f3849e;

    /* renamed from: f, reason: collision with root package name */
    final long f3850f;

    /* renamed from: g, reason: collision with root package name */
    j f3851g;

    /* renamed from: i, reason: collision with root package name */
    private final boolean f3853i;

    /* renamed from: h, reason: collision with root package name */
    private File f3852h = null;

    /* renamed from: j, reason: collision with root package name */
    private byte[] f3854j = null;

    public b(boolean z, int i2, String str, Map<String, String> map, String str2, long j2, long j3) {
        this.f3853i = z;
        this.f3845a = i2;
        this.f3846b = str;
        this.f3847c = map;
        this.f3848d = str2;
        this.f3849e = j2;
        this.f3850f = j3;
    }

    public int a() {
        return this.f3845a;
    }

    public String b() {
        return this.f3846b;
    }

    public Map<String, String> c() {
        return this.f3847c;
    }

    public String d() {
        return this.f3848d;
    }

    public File e() {
        return this.f3852h;
    }

    public void a(File file) {
        this.f3852h = file;
    }

    public boolean f() {
        return this.f3853i;
    }

    public long g() {
        return this.f3849e - this.f3850f;
    }

    public void a(byte[] bArr) {
        this.f3854j = bArr;
    }

    public void a(j jVar) {
        this.f3851g = jVar;
    }
}
