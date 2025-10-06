package com.applovin.impl.sdk.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.ImageView;
import com.amazon.aps.shared.util.APSSharedUtil;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.sdk.AppLovinSdkUtils;
import java.io.InputStream;
import java.net.URL;

/* renamed from: com.applovin.impl.sdk.utils.l */
/* loaded from: classes.dex */
public class C1803l {
    /* renamed from: a */
    public static void m9703a(final ImageView imageView, final String str, final C1760n c1760n) {
        if (TextUtils.isEmpty(str) || imageView == null) {
            return;
        }
        c1760n.m9105BN();
        if (C1820x.m10022Fn()) {
            c1760n.m9105BN().m10033f("ImageViewUtils", "Fetching image: " + str + APSSharedUtil.TRUNCATE_SEPARATOR);
        }
        c1760n.m9106BO().m8924KJ().execute(new Runnable() { // from class: com.applovin.impl.sdk.utils.l$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                C1803l.m9705a(str, c1760n, imageView);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m9705a(String str, final C1760n c1760n, final ImageView imageView) {
        InputStream inputStream = null;
        try {
            inputStream = new URL(str).openStream();
            final Bitmap decodeStream = BitmapFactory.decodeStream(inputStream);
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.utils.l$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    C1803l.m9704a(C1760n.this, decodeStream, imageView);
                }
            });
        } finally {
            try {
            } finally {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m9704a(C1760n c1760n, Bitmap bitmap, ImageView imageView) {
        c1760n.m9105BN();
        if (C1820x.m10022Fn()) {
            c1760n.m9105BN().m10033f("ImageViewUtils", "Image fetched");
        }
        imageView.setImageDrawable(new BitmapDrawable(C1760n.getApplicationContext().getResources(), bitmap));
    }

    /* renamed from: a */
    public static void m9702a(final ImageView imageView, final Uri uri) {
        if (uri == null || imageView == null) {
            return;
        }
        if (imageView.getHeight() > 0 && imageView.getWidth() > 0) {
            m9706b(imageView, uri);
        } else {
            imageView.post(new Runnable() { // from class: com.applovin.impl.sdk.utils.l$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    C1803l.m9706b(imageView, uri);
                }
            });
        }
    }

    /* renamed from: b */
    public static void m9706b(final ImageView imageView, final Uri uri) {
        if (uri == null || imageView == null) {
            return;
        }
        if (C1760n.aAC == null) {
            C1820x.m10024H("ImageViewUtils", "SDK has not been initialized");
        } else {
            C1760n.aAC.m9106BO().m8924KJ().execute(new Runnable() { // from class: com.applovin.impl.sdk.utils.l$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    C1803l.m9700a(uri, imageView);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m9700a(Uri uri, final ImageView imageView) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        int i2 = 1;
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(uri.getPath(), options);
        int height = imageView.getHeight();
        int width = imageView.getWidth();
        if (height <= 0 || width <= 0) {
            Point m9661Y = C1799h.m9661Y(imageView.getContext());
            height = Math.min(m9661Y.x, m9661Y.y);
            width = height;
        }
        int i3 = options.outHeight;
        int i4 = options.outWidth;
        if (i3 > height || i4 > width) {
            while (true) {
                int i5 = i2 * 2;
                if (i3 / i5 < height && i4 / i5 < width) {
                    break;
                } else {
                    i2 = i5;
                }
            }
        }
        options.inSampleSize = i2;
        options.inJustDecodeBounds = false;
        C1760n.aAC.m9105BN();
        if (C1820x.m10022Fn()) {
            C1760n.aAC.m9105BN().m10033f("ImageViewUtils", "Loading image: " + uri.getLastPathSegment() + APSSharedUtil.TRUNCATE_SEPARATOR);
        }
        final Bitmap decodeFile = BitmapFactory.decodeFile(uri.getPath(), options);
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.utils.l$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                imageView.setImageBitmap(decodeFile);
            }
        });
    }
}
