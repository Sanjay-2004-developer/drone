package com.bytedance.sdk.openadsdk.k.a;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.utils.d;
import com.bytedance.sdk.component.utils.l;
import java.util.List;
import java.util.Map;

/* compiled from: GifRequestResult.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    int f7373a;

    /* renamed from: b, reason: collision with root package name */
    private byte[] f7374b;

    /* renamed from: c, reason: collision with root package name */
    private Bitmap f7375c;

    /* renamed from: d, reason: collision with root package name */
    private Bitmap f7376d;

    /* renamed from: e, reason: collision with root package name */
    private List<Object> f7377e;

    /* renamed from: f, reason: collision with root package name */
    private Map<String, String> f7378f;

    public b(byte[] bArr, int i2) {
        this.f7375c = null;
        this.f7376d = null;
        this.f7377e = null;
        this.f7378f = null;
        this.f7374b = bArr;
        this.f7373a = i2;
    }

    public b(Bitmap bitmap, Bitmap bitmap2, int i2) {
        this.f7374b = null;
        this.f7377e = null;
        this.f7378f = null;
        this.f7376d = bitmap2;
        this.f7375c = bitmap;
        this.f7373a = i2;
    }

    public Bitmap a() {
        return this.f7375c;
    }

    public Bitmap b() {
        return this.f7376d;
    }

    public byte[] c() {
        try {
            if (this.f7374b == null) {
                this.f7374b = d.a(this.f7375c);
            }
        } catch (OutOfMemoryError e2) {
            l.e("GifRequestResult", e2.getMessage());
        }
        return this.f7374b;
    }

    public boolean d() {
        if (this.f7375c != null) {
            return true;
        }
        byte[] bArr = this.f7374b;
        return bArr != null && bArr.length > 0;
    }
}
