package com.mbridge.msdk.video.module.p415a.p416a;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.C7751z;

/* compiled from: RoundedImageLoaderListener.java */
/* renamed from: com.mbridge.msdk.video.module.a.a.j */
/* loaded from: classes4.dex */
public final class C8385j extends C8380e {

    /* renamed from: a */
    private int f23930a;

    public C8385j(ImageView imageView, int i2) {
        super(imageView);
        this.f23930a = i2;
    }

    @Override // com.mbridge.msdk.video.module.p415a.p416a.C8380e, com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
    public final void onSuccessLoad(Bitmap bitmap, String str) {
        Bitmap m26493a;
        if (bitmap == null) {
            return;
        }
        try {
            if (this.f23924b == null || bitmap.isRecycled() || (m26493a = C7751z.m26493a(bitmap, 1, this.f23930a)) == null) {
                return;
            }
            this.f23924b.setImageBitmap(m26493a);
        } catch (Throwable th) {
            if (MBridgeConstans.DEBUG) {
                th.printStackTrace();
            }
        }
    }
}
