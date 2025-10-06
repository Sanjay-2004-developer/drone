package com.bytedance.sdk.openadsdk;

import android.text.TextUtils;
import com.bykv.p106vk.openvk.component.video.api.p121a.InterfaceC1921b;
import com.bykv.p106vk.openvk.component.video.p107a.p108a.p109a.C1875a;
import com.bytedance.sdk.component.utils.C2522f;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.multipro.C3136b;
import com.cooingdv.rcufo.tools.IConstants;
import java.io.File;

/* loaded from: classes2.dex */
public class CacheDirFactory {
    public static volatile InterfaceC1921b MEDIA_CACHE_DIR = null;
    public static String ROOT_DIR = null;
    public static final int SPLASH_USE_INTERNAL_STORAGE = 1;

    /* renamed from: a */
    private static String f8851a;

    public static int getCacheType() {
        return 1;
    }

    /* renamed from: a */
    private static InterfaceC1921b m13663a() {
        if (MEDIA_CACHE_DIR == null) {
            synchronized (CacheDirFactory.class) {
                if (MEDIA_CACHE_DIR == null) {
                    MEDIA_CACHE_DIR = new C1875a();
                    MEDIA_CACHE_DIR.mo10120a(getRootDir());
                    MEDIA_CACHE_DIR.mo10125d();
                }
            }
        }
        return MEDIA_CACHE_DIR;
    }

    public static String getRootDir() {
        if (!TextUtils.isEmpty(ROOT_DIR)) {
            return ROOT_DIR;
        }
        File m13446a = C2522f.m13446a(C2985o.m16723a(), C3136b.m18071c(), "tt_ad");
        if (m13446a.isFile()) {
            m13446a.delete();
        }
        if (!m13446a.exists()) {
            m13446a.mkdirs();
        }
        String absolutePath = m13446a.getAbsolutePath();
        ROOT_DIR = absolutePath;
        return absolutePath;
    }

    public static InterfaceC1921b getICacheDir(int i2) {
        return m13663a();
    }

    public static String getImageCacheDir() {
        if (f8851a == null) {
            f8851a = getDiskCacheDirPath(IConstants.IMAGE);
        }
        return f8851a;
    }

    public static String getDiskCacheDirPath(String str) {
        return getRootDir() + File.separator + str;
    }
}
