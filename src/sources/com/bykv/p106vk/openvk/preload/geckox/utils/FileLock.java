package com.bykv.p106vk.openvk.preload.geckox.utils;

import android.os.Process;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class FileLock {

    /* renamed from: a */
    private static final Map<String, Integer> f6774a = new HashMap();

    /* renamed from: b */
    private final int f6775b;

    /* renamed from: c */
    private final String f6776c;

    private static native int nGetFD(String str) throws Exception;

    private static native void nLockFile(int i2) throws Exception;

    private static native void nLockFileSegment(int i2, int i3) throws Exception;

    private static native void nRelease(int i2) throws Exception;

    private static native boolean nTryLock(int i2) throws Exception;

    private static native void nUnlockFile(int i2) throws Exception;

    static {
        System.loadLibrary("file_lock_pg");
    }

    private FileLock(String str, int i2) {
        this.f6776c = str;
        this.f6775b = i2;
    }

    /* renamed from: a */
    public static FileLock m11045a(String str) {
        try {
            int m11049d = m11049d(str);
            nLockFile(m11049d);
            return new FileLock(str, m11049d);
        } catch (Exception e2) {
            throw new RuntimeException("lock failed, file:" + str + ", pid:" + Process.myPid() + " caused by:" + e2.getMessage());
        }
    }

    /* renamed from: b */
    public static FileLock m11047b(String str) {
        try {
            int m11049d = m11049d(str);
            if (nTryLock(m11049d)) {
                return new FileLock(str, m11049d);
            }
            return null;
        } catch (Exception e2) {
            throw new RuntimeException("try lock failed, file:" + str + " caused by:" + e2.getMessage());
        }
    }

    /* renamed from: c */
    public static FileLock m11048c(String str) throws Exception {
        try {
            int m11049d = m11049d(str);
            if (!nTryLock(m11049d)) {
                new FileLock(str, m11049d).m11051b();
                return null;
            }
            return new FileLock(str, m11049d);
        } catch (Exception e2) {
            throw new RuntimeException("try lock failed, file:" + str + " caused by:" + e2.getMessage());
        }
    }

    /* renamed from: a */
    public static FileLock m11046a(String str, int i2) {
        try {
            int m11049d = m11049d(str);
            nLockFileSegment(m11049d, i2);
            return new FileLock(str, m11049d);
        } catch (Exception e2) {
            throw new RuntimeException("lock segment failed, file:" + str + " caused by:" + e2.getMessage());
        }
    }

    /* renamed from: d */
    private static int m11049d(String str) throws Exception {
        Integer num;
        Map<String, Integer> map = f6774a;
        synchronized (map) {
            num = map.get(str);
            if (num == null) {
                new File(str).getParentFile().mkdirs();
                num = Integer.valueOf(nGetFD(str));
                map.put(str, num);
            }
        }
        return num.intValue();
    }

    /* renamed from: a */
    public final void m11050a() {
        try {
            nUnlockFile(this.f6775b);
        } catch (Exception unused) {
            throw new RuntimeException("release lock failed，path:" + this.f6776c);
        }
    }

    /* renamed from: b */
    public final void m11051b() {
        Integer remove;
        Map<String, Integer> map = f6774a;
        synchronized (map) {
            remove = map.remove(this.f6776c);
        }
        try {
            nRelease(remove.intValue());
        } catch (Exception e2) {
            throw new RuntimeException("release lock failed, file:" + this.f6776c + " caused by:" + e2.getMessage());
        }
    }
}
