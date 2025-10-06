package com.bykv.p106vk.openvk.preload.geckox.p152f.p153a;

import com.bykv.p106vk.openvk.preload.geckox.p155h.C2081b;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: MyArchiveFileLoader.java */
/* renamed from: com.bykv.vk.openvk.preload.geckox.f.a.b */
/* loaded from: classes.dex */
public final class C2074b extends AbstractC2073a {
    public C2074b(File file) {
        super(file);
    }

    @Override // com.bykv.p106vk.openvk.preload.geckox.p152f.p153a.AbstractC2073a
    /* renamed from: a */
    protected final InputStream mo11005a(File file, String str) throws IOException {
        C2081b.m11022a("gecko-debug-tag", "MyArchiveFileLoader, file:", new File(str).getCanonicalPath());
        return null;
    }

    @Override // com.bykv.p106vk.openvk.preload.geckox.p152f.p153a.AbstractC2073a
    /* renamed from: b */
    protected final boolean mo11007b(File file, String str) throws IOException {
        new File(str).getCanonicalPath();
        return false;
    }
}
