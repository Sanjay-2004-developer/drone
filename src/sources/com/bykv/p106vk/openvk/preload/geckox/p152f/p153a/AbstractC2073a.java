package com.bykv.p106vk.openvk.preload.geckox.p152f.p153a;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: FileLoader.java */
/* renamed from: com.bykv.vk.openvk.preload.geckox.f.a.a */
/* loaded from: classes.dex */
public abstract class AbstractC2073a {

    /* renamed from: a */
    private File f6687a;

    /* renamed from: a */
    protected abstract InputStream mo11005a(File file, String str) throws IOException;

    /* renamed from: b */
    protected abstract boolean mo11007b(File file, String str) throws IOException;

    public AbstractC2073a(File file) {
        this.f6687a = file;
    }

    /* renamed from: a */
    public final InputStream m11006a(String str) throws IOException {
        return mo11005a(this.f6687a, str);
    }

    /* renamed from: b */
    public final boolean m11008b(String str) throws IOException {
        return mo11007b(this.f6687a, str);
    }
}
