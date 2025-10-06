package com.mbridge.msdk.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.mbridge.msdk.foundation.same.p341c.C7617b;
import com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c;

/* loaded from: classes4.dex */
public class MBImageView extends ImageView {

    /* renamed from: a */
    private Bitmap f24577a;

    /* renamed from: b */
    private String f24578b;

    public MBImageView(Context context) {
        super(context);
        this.f24577a = null;
    }

    public MBImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f24577a = null;
    }

    public MBImageView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f24577a = null;
    }

    public void setImageUrl(String str) {
        this.f24578b = str;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        Bitmap bitmap = this.f24577a;
        if (bitmap == null || !bitmap.isRecycled()) {
            super.onDraw(canvas);
        } else if (getContext() != null) {
            C7617b.m25692a(getContext()).m25705a(this.f24578b, new InterfaceC7618c() { // from class: com.mbridge.msdk.widget.MBImageView.1
                @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
                public final void onFailedLoad(String str, String str2) {
                }

                @Override // com.mbridge.msdk.foundation.same.p341c.InterfaceC7618c
                public final void onSuccessLoad(Bitmap bitmap2, String str) {
                    MBImageView.this.setImageBitmap(bitmap2);
                }
            });
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.f24577a = bitmap;
        if (bitmap != null && bitmap.isRecycled()) {
            this.f24577a = null;
            super.setImageBitmap(null);
        } else {
            super.setImageBitmap(bitmap);
        }
    }
}
