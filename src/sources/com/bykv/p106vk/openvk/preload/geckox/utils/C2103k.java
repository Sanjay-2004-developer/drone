package com.bykv.p106vk.openvk.preload.geckox.utils;

/* compiled from: UnZipUtils.java */
/* renamed from: com.bykv.vk.openvk.preload.geckox.utils.k */
/* loaded from: classes.dex */
public final class C2103k {

    /* renamed from: a */
    private static byte[] f6785a = {80, 75, 3, 4};

    /* renamed from: b */
    private static byte[] f6786b = {80, 75, 5, 6};

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003a A[Catch: all -> 0x0107, TryCatch #1 {all -> 0x0107, blocks: (B:6:0x0011, B:8:0x0017, B:10:0x0024, B:12:0x002c, B:17:0x003a, B:19:0x0051, B:21:0x0057, B:23:0x0066, B:27:0x006a, B:28:0x0085, B:30:0x0086, B:32:0x0095, B:38:0x00a9, B:43:0x00b1, B:44:0x00b4, B:47:0x00b5, B:48:0x00c4, B:50:0x00c5, B:51:0x00d4, B:56:0x00da, B:58:0x00e3, B:59:0x00f2, B:60:0x00f3, B:61:0x0102), top: B:5:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d5 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.io.Closeable, java.io.FileOutputStream, java.io.OutputStream] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m11071a(java.io.InputStream r8, java.lang.String r9, java.lang.String r10) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.p106vk.openvk.preload.geckox.utils.C2103k.m11071a(java.io.InputStream, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        if (java.util.Arrays.equals(com.bykv.p106vk.openvk.preload.geckox.utils.C2103k.f6786b, r1) != false) goto L9;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean m11072a(java.io.InputStream r4) throws java.lang.Exception {
        /*
            r0 = 4
            byte[] r1 = new byte[r0]     // Catch: java.lang.Throwable -> L23
            r2 = 0
            int r3 = r4.read(r1, r2, r0)     // Catch: java.lang.Throwable -> L23
            if (r3 != r0) goto L1f
            byte[] r0 = com.bykv.p106vk.openvk.preload.geckox.utils.C2103k.f6785a     // Catch: java.lang.Throwable -> L23
            boolean r0 = java.util.Arrays.equals(r0, r1)     // Catch: java.lang.Throwable -> L23
            if (r0 != 0) goto L1a
            byte[] r0 = com.bykv.p106vk.openvk.preload.geckox.utils.C2103k.f6786b     // Catch: java.lang.Throwable -> L23
            boolean r0 = java.util.Arrays.equals(r0, r1)     // Catch: java.lang.Throwable -> L23
            if (r0 == 0) goto L1b
        L1a:
            r2 = 1
        L1b:
            com.bykv.p106vk.openvk.preload.geckox.utils.CloseableUtils.close(r4)
            return r2
        L1f:
            com.bykv.p106vk.openvk.preload.geckox.utils.CloseableUtils.close(r4)
            return r2
        L23:
            r0 = move-exception
            com.bykv.p106vk.openvk.preload.geckox.utils.CloseableUtils.close(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.p106vk.openvk.preload.geckox.utils.C2103k.m11072a(java.io.InputStream):boolean");
    }
}
