package com.bytedance.sdk.openadsdk.p268k.p269a;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.utils.C2520d;
import com.bytedance.sdk.component.utils.C2528l;
import java.util.List;
import java.util.Map;

/* compiled from: GifRequestResult.java */
/* renamed from: com.bytedance.sdk.openadsdk.k.a.b */
/* loaded from: classes2.dex */
public class C3102b {

    /* renamed from: a */
    int f12652a;

    /* renamed from: b */
    private byte[] f12653b;

    /* renamed from: c */
    private Bitmap f12654c;

    /* renamed from: d */
    private Bitmap f12655d;

    /* renamed from: e */
    private List<Object> f12656e;

    /* renamed from: f */
    private Map<String, String> f12657f;

    public C3102b(byte[] bArr, int i2) {
        this.f12654c = null;
        this.f12655d = null;
        this.f12656e = null;
        this.f12657f = null;
        this.f12653b = bArr;
        this.f12652a = i2;
    }

    public C3102b(Bitmap bitmap, Bitmap bitmap2, int i2) {
        this.f12653b = null;
        this.f12656e = null;
        this.f12657f = null;
        this.f12655d = bitmap2;
        this.f12654c = bitmap;
        this.f12652a = i2;
    }

    /* renamed from: a */
    public Bitmap m17815a() {
        return this.f12654c;
    }

    /* renamed from: b */
    public Bitmap m17816b() {
        return this.f12655d;
    }

    /* renamed from: c */
    public byte[] m17817c() {
        try {
            if (this.f12653b == null) {
                this.f12653b = C2520d.m13441a(this.f12654c);
            }
        } catch (OutOfMemoryError e2) {
            C2528l.m13490e("GifRequestResult", e2.getMessage());
        }
        return this.f12653b;
    }

    /* renamed from: d */
    public boolean m17818d() {
        if (this.f12654c != null) {
            return true;
        }
        byte[] bArr = this.f12653b;
        return bArr != null && bArr.length > 0;
    }
}
