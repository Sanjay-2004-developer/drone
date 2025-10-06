package com.pgl.ssdk;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;

/* renamed from: com.pgl.ssdk.A */
/* loaded from: classes4.dex */
public class HandlerThreadC8572A extends HandlerThread {

    /* renamed from: a */
    private int f24608a;

    /* renamed from: b */
    public int f24609b;

    /* renamed from: c */
    private int f24610c;

    /* renamed from: d */
    private Context f24611d;

    /* renamed from: e */
    private String f24612e;

    /* renamed from: f */
    private byte[] f24613f;

    /* renamed from: g */
    public Handler f24614g;

    /* renamed from: h */
    public Handler.Callback f24615h;

    public HandlerThreadC8572A(String str, Context context, String str2, byte[] bArr) {
        super(str);
        this.f24608a = 2;
        this.f24609b = 0;
        this.f24610c = 10000;
        this.f24615h = new C8609z(this);
        this.f24611d = context;
        this.f24612e = str2;
        this.f24613f = bArr;
    }
}
