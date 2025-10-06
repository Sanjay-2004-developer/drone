package com.pgl.ssdk;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;

/* loaded from: classes4.dex */
public class A extends HandlerThread {

    /* renamed from: a, reason: collision with root package name */
    private int f17038a;

    /* renamed from: b, reason: collision with root package name */
    public int f17039b;

    /* renamed from: c, reason: collision with root package name */
    private int f17040c;

    /* renamed from: d, reason: collision with root package name */
    private Context f17041d;

    /* renamed from: e, reason: collision with root package name */
    private String f17042e;

    /* renamed from: f, reason: collision with root package name */
    private byte[] f17043f;

    /* renamed from: g, reason: collision with root package name */
    public Handler f17044g;

    /* renamed from: h, reason: collision with root package name */
    public Handler.Callback f17045h;

    public A(String str, Context context, String str2, byte[] bArr) {
        super(str);
        this.f17038a = 2;
        this.f17039b = 0;
        this.f17040c = 10000;
        this.f17045h = new z(this);
        this.f17041d = context;
        this.f17042e = str2;
        this.f17043f = bArr;
    }
}
