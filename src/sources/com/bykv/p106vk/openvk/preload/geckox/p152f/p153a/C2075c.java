package com.bykv.p106vk.openvk.preload.geckox.p152f.p153a;

import com.bykv.p106vk.openvk.preload.geckox.p155h.C2081b;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: NormalFileLoader.java */
/* renamed from: com.bykv.vk.openvk.preload.geckox.f.a.c */
/* loaded from: classes.dex */
public final class C2075c extends AbstractC2073a {
    public C2075c(File file) {
        super(file);
    }

    @Override // com.bykv.p106vk.openvk.preload.geckox.p152f.p153a.AbstractC2073a
    /* renamed from: a */
    protected final InputStream mo11005a(File file, String str) throws IOException {
        File file2 = new File(file, "res" + File.separator + str);
        if (!file2.getCanonicalPath().startsWith(file.getCanonicalPath())) {
            throw new IOException("file not found");
        }
        C2081b.m11022a("gecko-debug-tag", "NormalFileLoader, file:", file2.getAbsolutePath());
        return new FileInputStream(file2.getCanonicalFile());
    }

    @Override // com.bykv.p106vk.openvk.preload.geckox.p152f.p153a.AbstractC2073a
    /* renamed from: b */
    protected final boolean mo11007b(File file, String str) throws IOException {
        return new File(file, "res" + File.separator + str).exists();
    }
}
