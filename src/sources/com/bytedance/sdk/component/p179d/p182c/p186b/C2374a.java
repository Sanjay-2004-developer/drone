package com.bytedance.sdk.component.p179d.p182c.p186b;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.ImageView;

/* compiled from: DefaultDecoder.java */
/* renamed from: com.bytedance.sdk.component.d.c.b.a */
/* loaded from: classes2.dex */
public class C2374a {

    /* renamed from: a */
    public static final ImageView.ScaleType f8125a = ImageView.ScaleType.CENTER_INSIDE;

    /* renamed from: b */
    public static final Bitmap.Config f8126b = Bitmap.Config.ARGB_4444;

    /* renamed from: c */
    private final Bitmap.Config f8127c;

    /* renamed from: d */
    private int f8128d;

    /* renamed from: e */
    private int f8129e;

    /* renamed from: f */
    private final int f8130f;

    /* renamed from: g */
    private final int f8131g;

    /* renamed from: h */
    private final ImageView.ScaleType f8132h;

    /* renamed from: i */
    private final int f8133i = 3840;

    /* renamed from: j */
    private final int f8134j = 104857600;

    public C2374a(int i2, int i3, ImageView.ScaleType scaleType, Bitmap.Config config, int i4, int i5) {
        this.f8127c = config;
        this.f8128d = i2;
        this.f8129e = i3;
        this.f8132h = scaleType;
        this.f8130f = i4;
        this.f8131g = i5;
        m12595a(i2, i3);
    }

    /* renamed from: a */
    static int m12593a(int i2, int i3, int i4, int i5, int i6, int i7) {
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

    /* renamed from: a */
    private static int m12594a(int i2, int i3, int i4, int i5, ImageView.ScaleType scaleType) {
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

    /* renamed from: a */
    public Bitmap m12596a(byte[] bArr) {
        Bitmap decodeByteArray;
        BitmapFactory.Options options = new BitmapFactory.Options();
        if (this.f8128d == 0 && this.f8129e == 0) {
            options.inPreferredConfig = this.f8127c;
            decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        } else {
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
            int i2 = options.outWidth;
            int i3 = options.outHeight;
            int m12594a = m12594a(this.f8128d, this.f8129e, i2, i3, this.f8132h);
            int m12594a2 = m12594a(this.f8129e, this.f8128d, i3, i2, this.f8132h);
            options.inJustDecodeBounds = false;
            options.inSampleSize = m12593a(i2, i3, m12594a, m12594a2, this.f8130f, this.f8131g);
            decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
            if (decodeByteArray != null && (decodeByteArray.getWidth() > m12594a || decodeByteArray.getHeight() > m12594a2)) {
                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(decodeByteArray, m12594a, m12594a2, true);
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

    /* renamed from: a */
    private void m12595a(int i2, int i3) {
        if (i2 > 3840 && i3 > 3840) {
            if (i2 > i3) {
                this.f8128d = 3840;
                this.f8129e = (i3 * 3840) / i2;
                return;
            } else {
                this.f8128d = (i2 * 3840) / i3;
                this.f8129e = 3840;
                return;
            }
        }
        if (i2 > 3840) {
            this.f8128d = 3840;
            this.f8129e = (i3 * 3840) / i2;
        } else if (i3 > 3840) {
            this.f8128d = (i2 * 3840) / i3;
            this.f8129e = 3840;
        }
    }
}
