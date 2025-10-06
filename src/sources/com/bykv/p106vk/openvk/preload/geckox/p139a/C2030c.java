package com.bykv.p106vk.openvk.preload.geckox.p139a;

import com.bykv.p106vk.openvk.preload.geckox.p154g.C2077a;
import com.bykv.p106vk.openvk.preload.geckox.p154g.C2078b;
import com.bykv.p106vk.openvk.preload.geckox.utils.C2094b;
import com.bykv.p106vk.openvk.preload.geckox.utils.C2095c;
import com.bykv.p106vk.openvk.preload.geckox.utils.ExecutorC2097e;
import com.bykv.p106vk.openvk.preload.geckox.utils.ExecutorC2101i;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ChannelCleanHelper.java */
/* renamed from: com.bykv.vk.openvk.preload.geckox.a.c */
/* loaded from: classes.dex */
public final class C2030c {
    /* renamed from: a */
    public static void m10958a(final String str) {
        ExecutorC2101i.m11068a().execute(new Runnable() { // from class: com.bykv.vk.openvk.preload.geckox.a.c.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C2030c.m10960c(str);
                } catch (Throwable th) {
                    C2094b.m11057a(new RuntimeException("delete old channel version failed，path：" + str, th));
                }
            }
        });
    }

    /* renamed from: b */
    public static boolean m10959b(String str) {
        try {
            C2077a m11011a = C2077a.m11011a(str + File.separator + "update.lock");
            if (m11011a == null) {
                return true;
            }
            try {
                C2078b m11013a = C2078b.m11013a(str + File.separator + "select.lock");
                try {
                    C2095c.m11061b(new File(str));
                } catch (Throwable unused) {
                }
                m11013a.m11014a();
                return true;
            } finally {
                m11011a.m11012a();
            }
        } catch (Throwable unused2) {
            return false;
        }
    }

    /* renamed from: a */
    private static List<File> m10956a(File[] fileArr) {
        long j2;
        ArrayList<File> arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        File file = null;
        long j3 = -1;
        for (File file2 : fileArr) {
            String name = file2.getName();
            if (name.endsWith("--updating")) {
                arrayList.add(file2);
            } else if (name.endsWith("--pending-delete")) {
                m10957a(file2);
            } else {
                try {
                    long parseLong = Long.parseLong(name);
                    if (parseLong > j3) {
                        if (file != null) {
                            try {
                                arrayList2.add(file);
                            } catch (Exception unused) {
                                j3 = parseLong;
                                m10957a(file2);
                            }
                        }
                        file = file2;
                        j3 = parseLong;
                    } else {
                        arrayList2.add(file2);
                    }
                } catch (Exception unused2) {
                }
            }
        }
        for (File file3 : arrayList) {
            String name2 = file3.getName();
            int indexOf = name2.indexOf("--updating");
            if (indexOf == -1) {
                m10957a(file3);
            } else {
                try {
                    j2 = Long.parseLong(name2.substring(0, indexOf));
                } catch (NumberFormatException e2) {
                    e2.printStackTrace();
                    j2 = -1;
                }
                if (j2 <= j3) {
                    m10957a(file3);
                }
            }
        }
        return arrayList2;
    }

    /* renamed from: a */
    private static void m10957a(final File file) {
        ExecutorC2097e.m11064a().execute(new Runnable() { // from class: com.bykv.vk.openvk.preload.geckox.a.c.3
            @Override // java.lang.Runnable
            public final void run() {
                C2095c.m11060a(file);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0067 A[Catch: all -> 0x0099, LOOP:0: B:21:0x0061->B:23:0x0067, LOOP_END, TRY_LEAVE, TryCatch #0 {all -> 0x0099, blocks: (B:8:0x0036, B:10:0x0046, B:12:0x0049, B:15:0x004e, B:17:0x0056, B:20:0x005d, B:21:0x0061, B:23:0x0067), top: B:7:0x0036, outer: #1 }] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static /* synthetic */ void m10960c(java.lang.String r4) throws java.lang.Exception {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r4)
            java.lang.String r1 = java.io.File.separator
            r0.append(r1)
            java.lang.String r1 = "update.lock"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            com.bykv.vk.openvk.preload.geckox.g.a r0 = com.bykv.p106vk.openvk.preload.geckox.p154g.C2077a.m11011a(r0)
            if (r0 == 0) goto La3
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L9e
            r1.<init>()     // Catch: java.lang.Throwable -> L9e
            r1.append(r4)     // Catch: java.lang.Throwable -> L9e
            java.lang.String r2 = java.io.File.separator     // Catch: java.lang.Throwable -> L9e
            r1.append(r2)     // Catch: java.lang.Throwable -> L9e
            java.lang.String r2 = "select.lock"
            r1.append(r2)     // Catch: java.lang.Throwable -> L9e
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L9e
            com.bykv.vk.openvk.preload.geckox.g.b r1 = com.bykv.p106vk.openvk.preload.geckox.p154g.C2078b.m11013a(r1)     // Catch: java.lang.Throwable -> L9e
            java.io.File r2 = new java.io.File     // Catch: java.lang.Throwable -> L99
            r2.<init>(r4)     // Catch: java.lang.Throwable -> L99
            com.bykv.vk.openvk.preload.geckox.a.c$2 r4 = new com.bykv.vk.openvk.preload.geckox.a.c$2     // Catch: java.lang.Throwable -> L99
            r4.<init>()     // Catch: java.lang.Throwable -> L99
            java.io.File[] r4 = r2.listFiles(r4)     // Catch: java.lang.Throwable -> L99
            if (r4 == 0) goto L53
            int r2 = r4.length     // Catch: java.lang.Throwable -> L99
            if (r2 == 0) goto L53
            int r2 = r4.length     // Catch: java.lang.Throwable -> L99
            r3 = 1
            if (r2 != r3) goto L4e
            goto L53
        L4e:
            java.util.List r4 = m10956a(r4)     // Catch: java.lang.Throwable -> L99
            goto L54
        L53:
            r4 = 0
        L54:
            if (r4 == 0) goto L92
            boolean r2 = r4.isEmpty()     // Catch: java.lang.Throwable -> L99
            if (r2 == 0) goto L5d
            goto L92
        L5d:
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Throwable -> L99
        L61:
            boolean r2 = r4.hasNext()     // Catch: java.lang.Throwable -> L99
            if (r2 == 0) goto L8b
            java.lang.Object r2 = r4.next()     // Catch: java.lang.Throwable -> L99
            java.io.File r2 = (java.io.File) r2     // Catch: java.lang.Throwable -> L99
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L99
            r3.<init>()     // Catch: java.lang.Throwable -> L99
            java.lang.String r2 = r2.getAbsolutePath()     // Catch: java.lang.Throwable -> L99
            r3.append(r2)     // Catch: java.lang.Throwable -> L99
            java.lang.String r2 = java.io.File.separator     // Catch: java.lang.Throwable -> L99
            r3.append(r2)     // Catch: java.lang.Throwable -> L99
            java.lang.String r2 = "using.lock"
            r3.append(r2)     // Catch: java.lang.Throwable -> L99
            java.lang.String r2 = r3.toString()     // Catch: java.lang.Throwable -> L99
            com.bykv.p106vk.openvk.preload.geckox.p154g.C2079c.m11017c(r2)     // Catch: java.lang.Throwable -> L99
            goto L61
        L8b:
            r1.m11014a()     // Catch: java.lang.Throwable -> L9e
            r0.m11012a()
            return
        L92:
            r1.m11014a()     // Catch: java.lang.Throwable -> L9e
            r0.m11012a()
            return
        L99:
            r4 = move-exception
            r1.m11014a()     // Catch: java.lang.Throwable -> L9e
            throw r4     // Catch: java.lang.Throwable -> L9e
        L9e:
            r4 = move-exception
            r0.m11012a()
            throw r4
        La3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.p106vk.openvk.preload.geckox.p139a.C2030c.m10960c(java.lang.String):void");
    }
}
