package com.bykv.vk.openvk.preload.geckox.a.a;

import java.io.File;
import java.util.List;

/* compiled from: CachePolicy.java */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f2082a = new d();

    /* renamed from: b, reason: collision with root package name */
    public static final b f2083b = new f();

    /* renamed from: c, reason: collision with root package name */
    public static final b f2084c = new e();

    /* renamed from: d, reason: collision with root package name */
    protected a f2085d;

    /* renamed from: e, reason: collision with root package name */
    protected File f2086e;

    /* renamed from: f, reason: collision with root package name */
    protected List<String> f2087f;

    public abstract void a();

    public void a(a aVar, File file, List<String> list) {
        this.f2085d = aVar;
        this.f2086e = file;
        this.f2087f = list;
    }
}
