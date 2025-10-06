package com.bytedance.sdk.openadsdk.core.p246g.p250c;

import android.content.Context;
import android.graphics.Point;
import android.view.Display;
import android.view.WindowManager;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import java.util.HashSet;
import java.util.Set;

/* compiled from: ResourceHelper.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.g.c.a */
/* loaded from: classes2.dex */
public class C2911a {

    /* renamed from: a */
    public static final Set<String> f11070a = new HashSet<String>() { // from class: com.bytedance.sdk.openadsdk.core.g.c.a.1
        {
            add("image/jpeg");
            add("image/png");
            add("image/bmp");
            add("image/gif");
            add("image/jpg");
        }
    };

    /* renamed from: b */
    public static Set<String> f11071b = new HashSet<String>() { // from class: com.bytedance.sdk.openadsdk.core.g.c.a.2
        {
            add("application/x-javascript");
        }
    };

    /* compiled from: ResourceHelper.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.g.c.a$a */
    public enum a {
        NONE,
        IMAGE,
        JAVASCRIPT
    }

    /* compiled from: ResourceHelper.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.g.c.a$b */
    public enum b {
        HTML_RESOURCE,
        STATIC_RESOURCE,
        IFRAME_RESOURCE
    }

    /* renamed from: a */
    public static Point m15783a(Context context, int i2, int i3, b bVar) {
        if (context == null) {
            context = C2985o.m16723a();
        }
        Point point = new Point(i2, i3);
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        int width = defaultDisplay.getWidth();
        int height = defaultDisplay.getHeight();
        int m18372b = C3165ad.m18372b(context, i2);
        int m18372b2 = C3165ad.m18372b(context, i3);
        if (m18372b <= width && m18372b2 <= height) {
            return point;
        }
        Point point2 = new Point();
        if (b.HTML_RESOURCE == bVar) {
            point2.x = Math.min(width, m18372b);
            point2.y = Math.min(height, m18372b2);
        } else {
            float f2 = m18372b;
            float f3 = f2 / width;
            float f4 = m18372b2;
            float f5 = f4 / height;
            if (f3 >= f5) {
                point2.x = width;
                point2.y = (int) (f4 / f3);
            } else {
                point2.x = (int) (f2 / f5);
                point2.y = height;
            }
        }
        if (point2.x < 0 || point2.y < 0) {
            return point;
        }
        point2.x = C3165ad.m18383c(context, point2.x);
        point2.y = C3165ad.m18383c(context, point2.y);
        return point2;
    }
}
