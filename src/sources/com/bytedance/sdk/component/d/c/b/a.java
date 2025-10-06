package com.bytedance.sdk.component.d.c.b;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.ImageView;

/* compiled from: DefaultDecoder.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public static final ImageView.ScaleType f3483a = ImageView.ScaleType.CENTER_INSIDE;

    /* renamed from: b, reason: collision with root package name */
    public static final Bitmap.Config f3484b = Bitmap.Config.ARGB_4444;

    /* renamed from: c, reason: collision with root package name */
    private final Bitmap.Config f3485c;

    /* renamed from: d, reason: collision with root package name */
    private int f3486d;

    /* renamed from: e, reason: collision with root package name */
    private int f3487e;

    /* renamed from: f, reason: collision with root package name */
    private final int f3488f;

    /* renamed from: g, reason: collision with root package name */
    private final int f3489g;

    /* renamed from: h, reason: collision with root package name */
    private final ImageView.ScaleType f3490h;

    /* renamed from: i, reason: collision with root package name */
    private final int f3491i = 3840;

    /* renamed from: j, reason: collision with root package name */
    private final int f3492j = 104857600;

    public a(int i2, int i3, ImageView.ScaleType scaleType, Bitmap.Config config, int i4, int i5) {
        this.f3485c = config;
        this.f3486d = i2;
        this.f3487e = i3;
        this.f3490h = scaleType;
        this.f3488f = i4;
        this.f3489g = i5;
        a(i2, i3);
    }

    static int a(int i2, int i3, int i4, int i5, int i6, int i7) {
        double min = Math.min(i2 / i4, i3 / i5);
        if (i6 > 0 && i7 > 0) {
            min = Math.max(min, Math.min(Math.max(i2, i3) / Math.max(i6, i7), Math.min(i2, i3) / Math.min(i6, i7)));
        }
        float f2 = 1.0f;
        while (true) {
            float f3 = 2.0f * f2;
            if (f3 > min) {
                return (int) f2;
            }
            f2 = f3;
        }
    }

    private static int a(int i2, int i3, int i4, int i5, ImageView.ScaleType scaleType) {
        if (i2 == 0 && i3 == 0) {
            return i4;
        }
        if (scaleType == ImageView.ScaleType.FIT_XY) {
            return i2 == 0 ? i4 : i2;
        }
        if (i2 == 0) {
            return (int) (i4 * (i3 / i5));
        }
        if (i3 == 0) {
            return i2;
        }
        double d2 = i5 / i4;
        if (scaleType == ImageView.ScaleType.CENTER_CROP) {
            double d3 = i3;
            return ((double) i2) * d2 < d3 ? (int) (d3 / d2) : i2;
        }
        double d4 = i3;
        return ((double) i2) * d2 > d4 ? (int) (d4 / d2) : i2;
    }

    public Bitmap a(byte[] bArr) {
        Bitmap decodeByteArray;
        BitmapFactory.Options options = new BitmapFactory.Options();
        if (this.f3486d == 0 && this.f3487e == 0) {
            options.inPreferredConfig = this.f3485c;
            decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        } else {
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
            int i2 = options.outWidth;
            int i3 = options.outHeight;
            int a2 = a(this.f3486d, this.f3487e, i2, i3, this.f3490h);
            int a3 = a(this.f3487e, this.f3486d, i3, i2, this.f3490h);
            options.inJustDecodeBounds = false;
            options.inSampleSize = a(i2, i3, a2, a3, this.f3488f, this.f3489g);
            decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
            if (decodeByteArray != null && (decodeByteArray.getWidth() > a2 || decodeByteArray.getHeight() > a3)) {
                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(decodeByteArray, a2, a3, true);
                if (createScaledBitmap != decodeByteArray) {
                    decodeByteArray.recycle();
                }
                decodeByteArray = createScaledBitmap;
            }
        }
        if (decodeByteArray != null && decodeByteArray.getByteCount() > 104857600) {
            int width = decodeByteArray.getWidth() / 2;
            int height = decodeByteArray.getHeight() / 2;
            if (width > 0 && height > 0) {
                Bitmap createScaledBitmap2 = Bitmap.createScaledBitmap(decodeByteArray, width, height, true);
                if (createScaledBitmap2 != decodeByteArray) {
                    decodeByteArray.recycle();
                }
                return createScaledBitmap2;
            }
        }
        return decodeByteArray;
    }

    private void a(int i2, int i3) {
        if (i2 > 3840 && i3 > 3840) {
            if (i2 > i3) {
                this.f3486d = 3840;
                this.f3487e = (i3 * 3840) / i2;
                return;
            } else {
                this.f3486d = (i2 * 3840) / i3;
                this.f3487e = 3840;
                return;
            }
        }
        if (i2 > 3840) {
            this.f3486d = 3840;
            this.f3487e = (i3 * 3840) / i2;
        } else if (i3 > 3840) {
            this.f3486d = (i2 * 3840) / i3;
            this.f3487e = 3840;
        }
    }
}
