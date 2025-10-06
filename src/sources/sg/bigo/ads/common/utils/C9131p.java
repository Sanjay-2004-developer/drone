package sg.bigo.ads.common.utils;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.io.File;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import sg.bigo.ads.common.p470k.C9080a;

/* renamed from: sg.bigo.ads.common.utils.p */
/* loaded from: classes4.dex */
public final class C9131p {

    /* renamed from: a */
    private static long f26507a;

    /* renamed from: b */
    private static long f26508b;

    /* renamed from: c */
    private static long f26509c;

    /* renamed from: d */
    private static long f26510d;

    /* renamed from: a */
    public static long m30770a() {
        if (System.currentTimeMillis() - f26508b > ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS) {
            f26507a = m30779e();
            f26508b = System.currentTimeMillis();
        }
        return f26507a;
    }

    /* renamed from: a */
    public static long m30771a(Context context) {
        ActivityManager.MemoryInfo m30777d = m30777d(context);
        if (m30777d == null) {
            return 0L;
        }
        return C9121f.m30726a(m30777d.availMem, 3);
    }

    /* renamed from: a */
    public static <T> Set<T> m30772a(final int i2) {
        return Collections.newSetFromMap(new LinkedHashMap<T, Boolean>() { // from class: sg.bigo.ads.common.utils.p.1
            @Override // java.util.LinkedHashMap
            protected final boolean removeEldestEntry(Map.Entry<T, Boolean> entry) {
                return size() > i2;
            }
        });
    }

    /* renamed from: b */
    public static long m30773b(Context context) {
        ActivityManager.MemoryInfo m30777d = m30777d(context);
        if (m30777d == null) {
            return 0L;
        }
        return C9121f.m30726a(m30777d.totalMem, 3);
    }

    /* renamed from: b */
    public static boolean m30774b() {
        return m30780f() > 20971520;
    }

    /* renamed from: c */
    public static int m30775c(Context context) {
        try {
            return (int) Math.min(15728640L, (((ActivityManager) context.getSystemService("activity")).getLargeMemoryClass() / 8) * 1024 * 1024);
        } catch (Exception unused) {
            return 15728640;
        }
    }

    /* renamed from: c */
    public static long m30776c() {
        if (System.currentTimeMillis() - f26510d > ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS) {
            try {
                f26509c = m30780f();
            } catch (Throwable th) {
                C9080a.m30532a(0, "StorageUtils", th.toString());
            }
            f26510d = System.currentTimeMillis();
        }
        return f26509c;
    }

    /* renamed from: d */
    private static ActivityManager.MemoryInfo m30777d(Context context) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            return memoryInfo;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: d */
    public static File m30778d() {
        return new File(Environment.getExternalStorageDirectory(), "Pictures");
    }

    /* renamed from: e */
    private static long m30779e() {
        try {
            StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
            return statFs.getBlockSizeLong() * statFs.getAvailableBlocksLong();
        } catch (Throwable th) {
            C9080a.m30532a(0, "StorageUtils", "getExternalStorageRemainSpace" + th.getMessage());
            return 0L;
        }
    }

    /* renamed from: f */
    private static long m30780f() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return statFs.getBlockSizeLong() * statFs.getAvailableBlocksLong();
    }
}
