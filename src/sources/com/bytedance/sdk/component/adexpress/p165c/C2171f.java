package com.bytedance.sdk.component.adexpress.p165c;

import android.net.Uri;
import android.text.TextUtils;

/* compiled from: UrlUtils.java */
/* renamed from: com.bytedance.sdk.component.adexpress.c.f */
/* loaded from: classes2.dex */
public class C2171f {
    /* renamed from: a */
    public static a m11566a(String str) {
        a aVar;
        a aVar2 = a.IMAGE;
        if (TextUtils.isEmpty(str)) {
            return aVar2;
        }
        try {
            String path = Uri.parse(str).getPath();
            if (path == null) {
                return aVar2;
            }
            if (path.endsWith(".css")) {
                aVar = a.CSS;
            } else if (path.endsWith(".js")) {
                aVar = a.JS;
            } else {
                if (!path.endsWith(".jpg") && !path.endsWith(".gif") && !path.endsWith(".png") && !path.endsWith(".jpeg") && !path.endsWith(".webp") && !path.endsWith(".bmp") && !path.endsWith(".ico")) {
                    if (!path.endsWith(".html")) {
                        return aVar2;
                    }
                    aVar = a.HTML;
                }
                aVar = a.IMAGE;
            }
            return aVar;
        } catch (Throwable unused) {
            return aVar2;
        }
    }

    /* compiled from: UrlUtils.java */
    /* renamed from: com.bytedance.sdk.component.adexpress.c.f$a */
    public enum a {
        HTML("text/html"),
        CSS("text/css"),
        JS("application/x-javascript"),
        IMAGE("image/*");


        /* renamed from: e */
        private String f7072e;

        a(String str) {
            this.f7072e = str;
        }

        /* renamed from: a */
        public String m11567a() {
            return this.f7072e;
        }
    }
}
