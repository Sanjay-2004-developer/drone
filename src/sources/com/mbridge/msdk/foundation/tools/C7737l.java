package com.mbridge.msdk.foundation.tools;

import android.graphics.Bitmap;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import java.lang.reflect.Array;

/* compiled from: FastBlurUtil.java */
/* renamed from: com.mbridge.msdk.foundation.tools.l */
/* loaded from: classes3.dex */
public final class C7737l {

    /* renamed from: a */
    public static int f21182a = 2048;

    /* renamed from: a */
    public static Bitmap m26368a(Bitmap bitmap, int i2) {
        int[] iArr;
        int i3 = i2 <= 0 ? 10 : i2;
        int width = bitmap.getWidth() / i3;
        int height = bitmap.getHeight() / i3;
        int i4 = 0;
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, width, height, false);
        int width2 = createScaledBitmap.getWidth();
        int height2 = createScaledBitmap.getHeight();
        int i5 = width2 * height2;
        int[] iArr2 = new int[i5];
        createScaledBitmap.getPixels(iArr2, 0, width2, 0, 0, width2, height2);
        int i6 = width2 - 1;
        int i7 = height2 - 1;
        int[] iArr3 = new int[i5];
        int[] iArr4 = new int[i5];
        int[] iArr5 = new int[i5];
        int[] iArr6 = new int[Math.max(width2, height2)];
        int[] iArr7 = new int[20736];
        for (int i8 = 0; i8 < 20736; i8++) {
            iArr7[i8] = i8 / 81;
        }
        int[][] iArr8 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 17, 3);
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (i9 >= height2) {
                break;
            }
            int i12 = -8;
            int i13 = 0;
            int i14 = 0;
            int i15 = 0;
            int i16 = 0;
            int i17 = 0;
            int i18 = 0;
            int i19 = 0;
            int i20 = 0;
            int i21 = 0;
            for (int i22 = 8; i12 <= i22; i22 = 8) {
                int i23 = iArr2[i10 + Math.min(i6, Math.max(i12, i4))];
                int[] iArr9 = iArr8[i12 + 8];
                iArr9[i4] = (i23 & 16711680) >> 16;
                iArr9[1] = (i23 & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
                iArr9[2] = i23 & 255;
                int abs = 9 - Math.abs(i12);
                int i24 = iArr9[i4];
                i13 += i24 * abs;
                int i25 = iArr9[1];
                i14 += i25 * abs;
                int i26 = iArr9[2];
                i15 += abs * i26;
                if (i12 > 0) {
                    i19 += i24;
                    i20 += i25;
                    i21 += i26;
                } else {
                    i16 += i24;
                    i17 += i25;
                    i18 += i26;
                }
                i12++;
            }
            int i27 = 8;
            int i28 = 0;
            while (i28 < width2) {
                iArr3[i10] = iArr7[i13];
                iArr4[i10] = iArr7[i14];
                iArr5[i10] = iArr7[i15];
                int i29 = i13 - i16;
                int i30 = i14 - i17;
                int i31 = i15 - i18;
                int[] iArr10 = iArr8[((i27 - 8) + 17) % 17];
                int i32 = i16 - iArr10[i4];
                int i33 = i17 - iArr10[1];
                int i34 = i18 - iArr10[2];
                if (i9 == 0) {
                    iArr6[i28] = Math.min(i28 + 8 + 1, i6);
                }
                int i35 = iArr2[i11 + iArr6[i28]];
                int i36 = (i35 & 16711680) >> 16;
                iArr10[0] = i36;
                int i37 = (i35 & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
                iArr10[1] = i37;
                int i38 = i35 & 255;
                iArr10[2] = i38;
                int i39 = i19 + i36;
                int i40 = i20 + i37;
                int i41 = i21 + i38;
                i13 = i29 + i39;
                i14 = i30 + i40;
                i15 = i31 + i41;
                i27 = (i27 + 1) % 17;
                int[] iArr11 = iArr8[i27 % 17];
                int i42 = iArr11[0];
                i16 = i32 + i42;
                int i43 = iArr11[1];
                i17 = i33 + i43;
                int i44 = iArr11[2];
                i18 = i34 + i44;
                i19 = i39 - i42;
                i20 = i40 - i43;
                i21 = i41 - i44;
                i10++;
                i28++;
                i4 = 0;
            }
            i11 += width2;
            i9++;
            i4 = 0;
        }
        int i45 = 0;
        while (i45 < width2) {
            int i46 = (-8) * width2;
            Bitmap bitmap2 = createScaledBitmap;
            int[] iArr12 = iArr6;
            int i47 = -8;
            int i48 = 0;
            int i49 = 0;
            int i50 = 0;
            int i51 = 0;
            int i52 = 0;
            int i53 = 0;
            int i54 = 0;
            int i55 = 0;
            int i56 = 0;
            for (int i57 = 8; i47 <= i57; i57 = 8) {
                int max = Math.max(0, i46) + i45;
                int[] iArr13 = iArr8[i47 + 8];
                iArr13[0] = iArr3[max];
                iArr13[1] = iArr4[max];
                iArr13[2] = iArr5[max];
                int abs2 = 9 - Math.abs(i47);
                i48 += iArr3[max] * abs2;
                i49 += iArr4[max] * abs2;
                i50 += iArr5[max] * abs2;
                if (i47 > 0) {
                    i54 += iArr13[0];
                    i55 += iArr13[1];
                    i56 += iArr13[2];
                } else {
                    i51 += iArr13[0];
                    i52 += iArr13[1];
                    i53 += iArr13[2];
                }
                if (i47 < i7) {
                    i46 += width2;
                }
                i47++;
            }
            int i58 = i45;
            int i59 = 0;
            int i60 = 8;
            while (i59 < height2) {
                iArr2[i58] = (iArr2[i58] & ViewCompat.MEASURED_STATE_MASK) | (iArr7[i48] << 16) | (iArr7[i49] << 8) | iArr7[i50];
                int i61 = i48 - i51;
                int i62 = i49 - i52;
                int i63 = i50 - i53;
                int[] iArr14 = iArr8[((i60 - 8) + 17) % 17];
                int i64 = i51 - iArr14[0];
                int i65 = i52 - iArr14[1];
                int i66 = i53 - iArr14[2];
                if (i45 == 0) {
                    iArr = iArr7;
                    iArr12[i59] = Math.min(i59 + 9, i7) * width2;
                } else {
                    iArr = iArr7;
                }
                int i67 = iArr12[i59] + i45;
                int i68 = iArr3[i67];
                iArr14[0] = i68;
                int i69 = iArr4[i67];
                iArr14[1] = i69;
                int i70 = iArr5[i67];
                iArr14[2] = i70;
                int i71 = i54 + i68;
                int i72 = i55 + i69;
                int i73 = i56 + i70;
                i48 = i61 + i71;
                i49 = i62 + i72;
                i50 = i63 + i73;
                i60 = (i60 + 1) % 17;
                int[] iArr15 = iArr8[i60];
                int i74 = iArr15[0];
                i51 = i64 + i74;
                int i75 = iArr15[1];
                i52 = i65 + i75;
                int i76 = iArr15[2];
                i53 = i66 + i76;
                i54 = i71 - i74;
                i55 = i72 - i75;
                i56 = i73 - i76;
                i58 += width2;
                i59++;
                iArr7 = iArr;
            }
            i45++;
            createScaledBitmap = bitmap2;
            iArr6 = iArr12;
        }
        Bitmap bitmap3 = createScaledBitmap;
        bitmap3.setPixels(iArr2, 0, width2, 0, 0, width2, height2);
        return bitmap3;
    }
}
