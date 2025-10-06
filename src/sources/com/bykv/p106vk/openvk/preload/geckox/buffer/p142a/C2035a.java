package com.bykv.p106vk.openvk.preload.geckox.buffer.p142a;

import com.bykv.p106vk.openvk.preload.geckox.buffer.InterfaceC2034a;
import com.bykv.p106vk.openvk.preload.geckox.p155h.C2081b;
import java.io.File;
import java.io.IOException;

/* compiled from: BufferPolicy.java */
/* renamed from: com.bykv.vk.openvk.preload.geckox.buffer.a.a */
/* loaded from: classes.dex */
public final class C2035a {
    /* renamed from: a */
    public static InterfaceC2034a m10976a(File file, long j2) throws IOException {
        InterfaceC2034a m10977b = m10977b(file, j2);
        C2081b.m11022a("gecko-debug-tag", "buffer type:" + m10977b.getClass());
        return m10977b;
    }

    /* renamed from: b */
    private static InterfaceC2034a m10977b(File file, long j2) throws IOException {
        if (j2 <= 0) {
            try {
                return new C2036b(file);
            } catch (Exception e2) {
                throw new IOException("create FileBuffer failed! file:" + file.getAbsolutePath() + " caused by:" + e2.getMessage(), e2);
            }
        }
        try {
            return new C2037c(j2, file);
        } catch (Exception e3) {
            throw new RuntimeException("create random access file failed! file:" + file.getAbsolutePath() + " caused by:" + e3.getMessage(), e3);
        }
    }
}
