package sg.bigo.ads.common.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import androidx.core.view.ViewCompat;
import sg.bigo.ads.common.C9024b;
import sg.bigo.ads.common.p470k.C9080a;

/* renamed from: sg.bigo.ads.common.utils.d */
/* loaded from: classes4.dex */
public final class C9119d {

    /* renamed from: a */
    private static int f26493a = 40;

    /* renamed from: a */
    public static Bitmap m30718a(Context context, Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, Math.round(bitmap.getWidth() * 0.25f), Math.round(bitmap.getHeight() * 0.25f), false);
        if (createScaledBitmap.getConfig() != Bitmap.Config.ARGB_8888) {
            createScaledBitmap = bitmap.copy(Bitmap.Config.ARGB_8888, true);
        }
        Bitmap createBitmap = Bitmap.createBitmap(createScaledBitmap);
        RenderScript create = RenderScript.create(context);
        ScriptIntrinsicBlur create2 = ScriptIntrinsicBlur.create(create, Element.U8_4(create));
        Allocation createFromBitmap = Allocation.createFromBitmap(create, createScaledBitmap);
        Allocation createFromBitmap2 = Allocation.createFromBitmap(create, createBitmap);
        create2.setRadius(10.0f);
        create2.setInput(createFromBitmap);
        create2.forEach(createFromBitmap2);
        createFromBitmap2.copyTo(createBitmap);
        create.destroy();
        createScaledBitmap.recycle();
        createFromBitmap.destroy();
        createFromBitmap2.destroy();
        return createBitmap;
    }

    /* renamed from: a */
    public static Bitmap m30719a(Bitmap bitmap) {
        LinearGradient linearGradient;
        float f2;
        float f3;
        float f4;
        float f5;
        if (bitmap.isRecycled()) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        Paint paint = new Paint();
        Paint paint2 = new Paint();
        if (width >= height) {
            linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, f26493a, ViewCompat.MEASURED_SIZE_MASK, -1, Shader.TileMode.CLAMP);
            paint.setShader(linearGradient);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            f4 = width;
            canvas.drawRect(0.0f, 0.0f, f4, f26493a, paint);
            f3 = height;
            paint2.setShader(new LinearGradient(0.0f, height - f26493a, 0.0f, f3, -1, ViewCompat.MEASURED_SIZE_MASK, Shader.TileMode.CLAMP));
            paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            f5 = 0.0f;
            f2 = height - f26493a;
        } else {
            linearGradient = new LinearGradient(0.0f, 0.0f, f26493a, 0.0f, ViewCompat.MEASURED_SIZE_MASK, -1, Shader.TileMode.CLAMP);
            paint.setShader(linearGradient);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            f2 = 0.0f;
            f3 = height;
            canvas.drawRect(0.0f, 0.0f, f26493a, f3, paint);
            f4 = width;
            paint2.setShader(new LinearGradient(width - f26493a, 0.0f, f4, 0.0f, -1, ViewCompat.MEASURED_SIZE_MASK, Shader.TileMode.CLAMP));
            paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            f5 = width - f26493a;
        }
        canvas.drawRect(f5, f2, f4, f3, paint2);
        return createBitmap;
    }

    /* renamed from: a */
    public static Bitmap m30720a(String str) {
        C9024b m30721b = m30721b(str);
        if (m30721b != null) {
            return m30721b.f26101a;
        }
        return null;
    }

    /* renamed from: b */
    public static C9024b m30721b(String str) {
        C9024b c9024b;
        BitmapFactory.Options options = new BitmapFactory.Options();
        int i2 = 1;
        while (true) {
            c9024b = null;
            if (i2 >= 8) {
                break;
            }
            try {
                options.inSampleSize = i2;
                Bitmap decodeFile = BitmapFactory.decodeFile(str, options);
                if (decodeFile == null) {
                    break;
                }
                c9024b = new C9024b(decodeFile, options.outMimeType, str);
                break;
            } catch (OutOfMemoryError unused) {
                i2 *= 2;
                C9080a.m30532a(0, "BitmapUtils", "OutOfMemoryError:size = " + i2 + ",filePath=" + str);
            }
        }
        return c9024b;
    }
}
