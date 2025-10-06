package com.cooingdv.rcufo.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import android.util.Log;
import com.cooingdv.rcufo.libs.verticalseekbar.VerticalSeekBar;
import com.cooingdv.rcufo.tools.BufChangeHex;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLEncoder;
import org.objectweb.asm.Opcodes;

/* loaded from: classes2.dex */
public class BitmapUtil {
    public static final String DIR = "/sdcard/hypers";
    private static int FREE_SD_SPACE_NEEDED_TO_CACHE = 1;

    /* renamed from: MB */
    private static int f13310MB = 1048576;

    public static Bitmap ReadBitmapById(Context context, int i2) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        options.inPurgeable = true;
        options.inInputShareable = true;
        return BitmapFactory.decodeStream(context.getResources().openRawResource(i2), null, options);
    }

    public static Bitmap ReadBitmapById(Context context, int i2, int i3, int i4) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        options.inInputShareable = true;
        options.inPurgeable = true;
        return getBitmap(BitmapFactory.decodeStream(context.getResources().openRawResource(i2), null, options), i3, i4);
    }

    public static Bitmap getBitmap(Bitmap bitmap, int i2, int i3) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Log.e("jj", "图片宽度" + width + ",screenWidth=" + i2);
        Matrix matrix = new Matrix();
        float f2 = ((float) i2) / ((float) width);
        matrix.postScale(f2, f2);
        return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
    }

    public static void saveBitmap(String str, Bitmap bitmap) {
        if (BufChangeHex.byte2File(BufChangeHex.Bitmap2Bytes(bitmap), str, null)) {
            Log.i("bitmapUtil", "已经保存：width:" + bitmap.getWidth() + "height:" + bitmap.getHeight());
        }
    }

    public static void saveBmpToSd(Bitmap bitmap, String str, int i2) {
        if (FREE_SD_SPACE_NEEDED_TO_CACHE <= freeSpaceOnSd() && "mounted".equals(Environment.getExternalStorageState())) {
            File file = new File(DIR);
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File("/sdcard/hypers/" + str);
            try {
                file2.createNewFile();
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                bitmap.compress(Bitmap.CompressFormat.PNG, i2, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
                Log.e("bitmapUtil", "图片保存成功");
            } catch (FileNotFoundException e2) {
                e2.printStackTrace();
            } catch (IOException e3) {
                e3.printStackTrace();
            }
        }
    }

    public static Bitmap GetBitmap(String str, int i2) {
        if (str == null) {
            return null;
        }
        String encode = URLEncoder.encode(str);
        if (Exist("/sdcard/hypers/" + encode)) {
            return BitmapFactory.decodeFile("/sdcard/hypers/" + encode);
        }
        try {
            InputStream openStream = new URL(str).openStream();
            Bitmap decodeStream = BitmapFactory.decodeStream(openStream);
            if (decodeStream != null) {
                saveBmpToSd(decodeStream, encode, i2);
            }
            openStream.close();
            return decodeStream;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static boolean Exist(String str) {
        return new File(DIR + str).exists();
    }

    private static int freeSpaceOnSd() {
        StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
        return (int) ((statFs.getAvailableBlocks() * statFs.getBlockSize()) / f13310MB);
    }

    public static Bitmap rotateBitmap(Bitmap bitmap, float f2) {
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.setRotate(f2);
        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, false);
        if (createBitmap.equals(bitmap)) {
            return createBitmap;
        }
        bitmap.recycle();
        return createBitmap;
    }

    public static Bitmap compressImage(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i2 = 100;
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        while (byteArrayOutputStream.toByteArray().length / 1024 > 1000) {
            byteArrayOutputStream.reset();
            bitmap.compress(Bitmap.CompressFormat.JPEG, i2, byteArrayOutputStream);
            i2 -= 10;
        }
        return BitmapFactory.decodeStream(new ByteArrayInputStream(byteArrayOutputStream.toByteArray()), null, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        if (r4 > r3) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0055, code lost:
    
        r0 = r0 / r3;
        r0 = r9 / r4;
        r9 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x005c, code lost:
    
        r5.postScale(r9, r0);
        r9 = android.graphics.Bitmap.createBitmap(r8, 0, 0, r3, r4, r5, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0067, code lost:
    
        if (r10 == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0069, code lost:
    
        r8.recycle();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0050, code lost:
    
        r9 = r9 / r3;
        r0 = r0 / r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x002a, code lost:
    
        if (r4 > r3) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0036, code lost:
    
        if (r4 > r3) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0042, code lost:
    
        if (r4 > r3) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x004e, code lost:
    
        if (r4 > r3) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap fakeBitmap(android.graphics.Bitmap r8, int r9, boolean r10) {
        /*
            if (r8 != 0) goto L4
            r8 = 0
            return r8
        L4:
            int r3 = r8.getWidth()
            int r4 = r8.getHeight()
            android.graphics.Matrix r5 = new android.graphics.Matrix
            r5.<init>()
            switch(r9) {
                case 1: goto L45;
                case 2: goto L39;
                case 3: goto L39;
                case 4: goto L2d;
                case 5: goto L21;
                case 6: goto L15;
                default: goto L14;
            }
        L14:
            return r8
        L15:
            r9 = 7680(0x1e00, float:1.0762E-41)
            if (r3 != r9) goto L1a
            return r8
        L1a:
            r9 = 1166475264(0x45870000, float:4320.0)
            r0 = 1173356544(0x45f00000, float:7680.0)
            if (r4 <= r3) goto L55
            goto L50
        L21:
            r9 = 4096(0x1000, float:5.74E-42)
            if (r3 != r9) goto L26
            return r8
        L26:
            r9 = 1158086656(0x45070000, float:2160.0)
            r0 = 1166016512(0x45800000, float:4096.0)
            if (r4 <= r3) goto L55
            goto L50
        L2d:
            r9 = 1920(0x780, float:2.69E-42)
            if (r3 != r9) goto L32
            return r8
        L32:
            r9 = 1149698048(0x44870000, float:1080.0)
            r0 = 1156579328(0x44f00000, float:1920.0)
            if (r4 <= r3) goto L55
            goto L50
        L39:
            r9 = 1280(0x500, float:1.794E-42)
            if (r3 != r9) goto L3e
            return r8
        L3e:
            r9 = 1144258560(0x44340000, float:720.0)
            r0 = 1151336448(0x44a00000, float:1280.0)
            if (r4 <= r3) goto L55
            goto L50
        L45:
            r9 = 480(0x1e0, float:6.73E-43)
            if (r4 != r9) goto L4a
            return r8
        L4a:
            r9 = 1139802112(0x43f00000, float:480.0)
            r0 = 1142947840(0x44200000, float:640.0)
            if (r4 <= r3) goto L55
        L50:
            float r1 = (float) r3
            float r9 = r9 / r1
            float r1 = (float) r4
            float r0 = r0 / r1
            goto L5c
        L55:
            float r1 = (float) r3
            float r0 = r0 / r1
            float r1 = (float) r4
            float r9 = r9 / r1
            r7 = r0
            r0 = r9
            r9 = r7
        L5c:
            r5.postScale(r9, r0)
            r1 = 0
            r2 = 0
            r6 = 0
            r0 = r8
            android.graphics.Bitmap r9 = android.graphics.Bitmap.createBitmap(r0, r1, r2, r3, r4, r5, r6)
            if (r10 == 0) goto L6c
            r8.recycle()
        L6c:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cooingdv.rcufo.utils.BitmapUtil.fakeBitmap(android.graphics.Bitmap, int, boolean):android.graphics.Bitmap");
    }

    public static Bitmap getImage(String str, boolean z) {
        int exifOrientation = getExifOrientation(str);
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        options.inJustDecodeBounds = false;
        int i2 = options.outWidth;
        int i3 = options.outHeight;
        options.inSampleSize = 1;
        Bitmap decodeFile = BitmapFactory.decodeFile(str, options);
        if (exifOrientation == 90 || exifOrientation == 180 || exifOrientation == 270) {
            decodeFile = rotateBitmap(decodeFile, exifOrientation);
        }
        return z ? decodeFile : compressImage(decodeFile);
    }

    public static int getExifOrientation(String str) {
        ExifInterface exifInterface;
        int attributeInt;
        try {
            exifInterface = new ExifInterface(str);
        } catch (IOException unused) {
            exifInterface = null;
        }
        if (exifInterface != null && (attributeInt = exifInterface.getAttributeInt("Orientation", -1)) != -1) {
            if (attributeInt == 3) {
                return Opcodes.GETFIELD;
            }
            if (attributeInt == 6) {
                return 90;
            }
            if (attributeInt == 8) {
                return VerticalSeekBar.ROTATION_ANGLE_CW_270;
            }
        }
        return 0;
    }
}
